package jp.co.groony.hm.batch.dynamic.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dao.SendMgControlDao;
import jp.co.groony.hm.dao.SendMgControlExpDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;



/**
 * メルマガ配信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma00590DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma00590DTask.class);

    //配信メルマガコード（パラメータ）
    private Integer pSmgNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //配信メルマガ情報（タスク開始時の情報）
    private SendMailMagazineDto smgDto;

    //キャンセル有無
	private boolean cancelFlg;

    //送信エラー有無
	private boolean sendErrFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

	//トータル正常送信済み件数
	private int totalSendEndCnt = 0;

	//トータル送信エラー件数
	private int totalSendErrCnt = 0;

	// アクティブスレッド数
    private int threadCnt = 0;

	// 添付ファイル名のエンコーディング
    private boolean encflg = false;

	/**
	 * メルマガ共通ロジック(S2コンポーネント)
	 */
	private MailMagazineLogic mailMagazineLogic;
	/**
	 * メールマガジンDAO(S2コンポーネント)
	 */
	private MailMagazineDao mailMagazineDao;
	/**
	 * 配信メルマガDAO(S2コンポーネント)
	 */
	private SendMailMagazineDao sendMailMagazineDao;
	/**
	 * 配信メルマガ送信管理DAO(S2コンポーネント)
	 */
	private SendMgControlDao sendMgControlDao;
	/**
	 * 配信メルマガ送信管理拡張DAO(S2コンポーネント)
	 */
	private SendMgControlExpDao sendMgControlExpDao;
	/**
	 * 会社DAO(S2コンポーネント)
	 */
	private CompanyDao companyDao;
	/**
	 * 会社DAO(S2コンポーネント)
	 */
	private MgsmSendCountDao mgsmSendCountDao;

	public HmProp hmProp;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * メルマガ購読顧客
	 */
	public transient MgReaderByformDao mgReaderByformDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 * @param companyCd　：　会社コード
	 */
	public Hmma00590DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

	/**
	 * メール一件ごとの送信エラー時に子スレッドから実行される
	 */
	public synchronized void setSendErrFlg(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[setSendErrFlg]【子スレッド：" + domainName + 	"】からの通知【送信エラー】");
		this.sendErrFlg = true;
	}

	/**
	 * メール一件ごとの例外発生時に子スレッドから実行される
	 */
	public synchronized void setExceptionFlg(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[setExceptionFlg]【子スレッド：" + domainName + 	"】からの通知【例外発生】");
		this.exceptionFlg = true;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendEndCnt(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[addTotalSendEndCnt]【子スレッド：" + domainName + 	"】からの通知【送信完了。送信数のカウントアップ】");
		this.totalSendEndCnt++;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendErrCnt(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[addTotalSendErrCnt]【子スレッド：" + domainName + 	"】からの通知【送信エラー。送信エラー数のカウントアップ】");
		this.totalSendErrCnt++;
	}

	/**
	 * 子スレッドの生成時に実行される
	 *
	 */
	public synchronized void addSync(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[addSync]【子スレッド：" + domainName + 	"】からの通知【処理開始】");
        // 同期オブジェクトの追加
        this.threadCnt++;
	}

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync(String domainName) {
		clog.debug("◆" + this.dtaskId + "◆[delSync]【子スレッド：" + domainName + 	"】からの通知【処理終了】");
        // 同期オブジェクトの削除
        this.threadCnt--;
        try {
          notify();
        } catch (Exception e) {
          clog.error("####################◆" + this.dtaskId + "◆ delSync()  ######################");
          this.exceptionPrint(e);
        }
	}

	/**
	 * 子スレッドの終了まで待機する
	 *
	 */
	public synchronized void waitSync() {

		clog.debug("◆" + this.dtaskId + "◆[waitSync]全子スレッドの終了まで待機。");
        // 同期オブジェクトの待ち合わせ（子がすべて終了するまで待つ）
        while (this.threadCnt > 0) {
          try {
            wait();
          } catch (Exception e) {
        	  clog.error("####################◆" + this.dtaskId + "◆ waitSync()  ######################");
        	  this.exceptionPrint(e);
          }
        }
	}

	/**
	 * メルマガ配信タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

	/*
		hanyouMastDao.beginTran();
		hanyouMastDao.getRecordRock("", "");
		hanyouMastDao.commitTran();
	*/

		clog.info("◆" + this.dtaskId + "◆[executeTask]メルマガ配信タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		this.totalSendEndCnt = 0;	//トータル正常送信済み件数
		this.totalSendErrCnt = 0;	//トータル送信エラー件数


		//子スレッド
		Thread hmma00591DTask;

		try{
			if(this.initProc()){	//タスク初期処理

				//配信メルマガ送信管理TBLの登録
				this.registSendMailControl();

        		//////////////////////////////////////////////////////////////
        		// 送信ループ（待ちドメイン以外の顧客が対象）
        		//////////////////////////////////////////////////////////////

	        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
	        	hmma00591DTask = new Thread(new Hmma00591DTask(this.dtaskId, "", this.pSmgNo, this.smgDto, this, this.diconPath, this.pCompanyCd, this.encflg));
	        	hmma00591DTask.start();
	        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");

		        // 子スレッドの終了を待つ
		        this.waitSync();

        	   	//待ちドメイン取得
    			List<FormListDto> carrDomainList = hmCommonLogic.getFormList(null, HmConst.HCD_MAIL_WAIT_SEC);
        		//////////////////////////////////////////////////////////////
        		// 待ちドメインループ
    			//　同じドメインに対してメールを連続して送らないようにするため
        		//////////////////////////////////////////////////////////////
		        for(FormListDto carrDomainDto : (List<FormListDto>) carrDomainList){

//    				//配信メルマガ送信管理TBLより送信対象(送信ステータスが送信済み以外)を取得
//    				List<SendMgControlExpDto> smcEDtoList = this.sendMgControlExpDao.selSendTargetWaitCareer(this.pCompanyCd, this.pSmgNo, carrDomainDto.getValue());
//
//    		        //1ドメインごとのメール送信実行
//    		        if (smcEDtoList.size() > 0) {
//    		        	//Container.getComponentでやると例外が発生する場合があるのでNewした
//    		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
//    		        	hmma00591DTask = new Thread(new Hmma00591DTask(this.dtaskId, carrDomainDto.getValue(), this.pSmgNo, this.smgDto,
//    		        			smcEDtoList, this, this.diconPath, this.pCompanyCd));
//    		        	hmma00591DTask.start();
//    		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
//    		        }

		        	//Container.getComponentでやると例外が発生する場合があるのでNewした
		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        	hmma00591DTask = new Thread(new Hmma00591DTask(this.dtaskId, carrDomainDto.getValue(), this.pSmgNo, this.smgDto, this, this.diconPath, this.pCompanyCd, this.encflg));
		        	hmma00591DTask.start();
		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        }

		        // 子スレッドの終了を待つ
		        this.waitSync();

//        		//////////////////////////////////////////////////////////////
//        		// 送信ループ（待ちドメイン以外の顧客が対象）
//        		//////////////////////////////////////////////////////////////
//
////				//配信メルマガ送信管理TBLより送信対象(送信ステータスが送信済み以外)を取得
////				List<SendMgControlExpDto> smcEDtoList = this.sendMgControlExpDao.selSendTargetNoWaitCareer(this.pCompanyCd, this.pSmgNo);
//		        //待ちドメインメール送信実行
//		        if (smcEDtoList.size() > 0) {
//		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
//		        	hmma00591DTask = new Thread(new Hmma00591DTask(this.dtaskId, "", this.pSmgNo, this.smgDto,
//		        			smcEDtoList, this, this.diconPath, this.pCompanyCd));
//		        	hmma00591DTask.start();
//		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");
//		        }
//
//		        // 子スレッドの終了を待つ
//		        this.waitSync();

		        carrDomainList = null;
//		        smcEDtoList = null;

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[executeTask]予期しない例外発生【親スレッド】[配信メルマガ番号=" + this.pSmgNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("◆" + this.dtaskId + "◆[executeTask]タスク終了処理で例外発生[配信メルマガ番号=" + this.pSmgNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("◆" + this.dtaskId + "◆[executeTask]メルマガ配信タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]メルマガ配信タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]メルマガ配信タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("◆" + this.dtaskId + "◆[executeTask]メルマガ配信タスクを終了します。（正常）-------------------------------------");
			}
			hmma00591DTask = null;
		}

		return true;
	}



	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	public boolean initProc(){

		//タスクパラメータの配信メルマガコードを設定
		this.pSmgNo = this.getDtParamInteger(1);
		//タスクパラメータの会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(2);

		//配信メルマガ情報の取得
		this.smgDto = this.sendMailMagazineDao.selectById(this.pCompanyCd, this.pSmgNo, null);

		//配信メルマガ情報、削除フラグのチェック
		if(null == this.smgDto){
			clog.warn("◆" + this.dtaskId + "◆[initProc]配信メルマガ情報なし");
			return false;
		}else if(true == this.smgDto.isSmgDelflg()){
			clog.warn("◆" + this.dtaskId + "◆[initProc]配信メルマガ削除フラグ=true");
			return false;
		}

		//メルマガ削除フラグのチェック
		final MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(this.pCompanyCd, this.smgDto.getMgNo());
		if(true == mgDto.isMgDelflg()){
			clog.warn("◆" + this.dtaskId + "◆[initProc]メルマガ削除フラグ=true");
			return false;
		}

		//配信ステータスの更新
		if(HmConst.SMG_SEND_STATUS_EXPECTED.equals(this.smgDto.getSmgSendStatus())){
			//[配信予定]　→　[配信中]に更新
			this.sendMailMagazineDao.updateSmgSendStatus(this.pCompanyCd, this.pSmgNo, HmConst.SMG_SEND_STATUS_IN);

		}else if(HmConst.SMG_SEND_STATUS_ERREND.equals(this.smgDto.getSmgSendStatus())){
			//[配信済み（エラーあり）]　→　[エラー再配信中]に更新
			this.sendMailMagazineDao.updateSmgSendStatus(this.pCompanyCd, this.pSmgNo, HmConst.SMG_SEND_STATUS_INRE);

		}else{
			//[配信予定]or[配信済み（エラーあり）]でなければタスク終了（データ論理エラー）
			clog.error("◆" + this.dtaskId + "◆[initProc]配信ステータス不正[" + this.smgDto.getSmgSendStatus() + "]");
			return false;
		}

		//配信日時の更新(今すぐ配信で配信日時が未設定の場合、もしくはエラー再配信時)
		if(HmConst.SMG_SEND_DATETIME_NONDELAY.equals(this.smgDto.getSmgSendKbn()) || HmConst.SMG_SEND_STATUS_ERREND.equals(this.smgDto.getSmgSendStatus())){
			this.sendMailMagazineDao.updateSmgSendDatetime(this.pCompanyCd, this.pSmgNo, GrDate.getSysTimestamp());
			this.smgDto.setSmgSendDatetime(GrDate.getSysTimestamp());
		}

		//エラー再配信時は送信エラー件数を初期化
		if(HmConst.SMG_SEND_STATUS_ERREND.equals(this.smgDto.getSmgSendStatus())){
			this.sendMailMagazineDao.updateSmgSendErrCnt(this.pCompanyCd, this.pSmgNo, 0);
		}

		//配信メルマガ送信管理TBLレコードの処理ステータスをfalseに設定
		this.sendMgControlExpDao.updateSmcSendProc(this.pSmgNo, null, this.pCompanyCd, false);

		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

		//添付ファイル名のエンコーディング
		if(!GrStr.isBlank(this.smgDto.getSmgImage())){
			this.encflg = true;
			ParamMastDto paramMastDto = hmCommonLogic.paramMastDao.selectById("no.exec.uploadFile.convmv");
			if (paramMastDto != null && paramMastDto.getParamValue().equals("ON")) {
				this.encflg = false;
			}
			if (this.encflg) {
				Process process = null;
				try {
					String attachFile =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						this.smgDto.getCompanyCd() + File.separator +
						HmConst.SMG_FOLDER_NAME + File.separator +
						this.pSmgNo.toString() + File.separator;

					//GrFile.delUnderDirectory(attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8, null);
					process = Runtime.getRuntime().exec("rm -rf " + attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8);
					process.waitFor();
					//GrFile.copyDirectory(attachFile + HmConst.SMG_IMG_FOLDER_NAME, attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8);
					process = Runtime.getRuntime().exec("cp -a " + attachFile + HmConst.SMG_IMG_FOLDER_NAME + " " + attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8);
					process.waitFor();

					attachFile += HmConst.SMG_IMG_FOLDER_NAME_UTF8;

					String fileName = "";
					List<File> dList = GrFile.getFileListSortByTime( attachFile, false );
					for(File mgDir : (List<File>) dList){
						//フォルダ内のファイルを取得
						//List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
						process = Runtime.getRuntime().exec("convmv -r -f eucjp -t utf8 " + attachFile + File.separator + mgDir.getName() + " --notest");
						process.waitFor();
					}

				} catch (Exception e) {
					this.exceptionPrint(e);
					clog.warn("◆" + this.dtaskId + "◆[initProc]添付ファイル名のエンコーディングエラー");
					return false;
				}
			}
		}

		clog.info("◆" + this.dtaskId + "◆[initProc]メルマガ配信タスク初期処理完了[配信メルマガ番号=" + this.pSmgNo + "]" );

		return true;
	}

	/**
	 * 配信メルマガ送信管理TBLの登録
	 * ※トランザクション
	 */
	public void registSendMailControl() throws IOException {

		if(HmConst.SMG_SEND_STATUS_ERREND.equals(this.smgDto.getSmgSendStatus())){
			//配信ステータス(タスク開始時)が[配信済み（エラーあり）]ならば、登録済みなので何もしない。
	        clog.info("◆" + this.dtaskId + "◆[registSendMailControl]配信ステータス=配信済み（エラーあり）なので配信メルマガ送信管理TBLの登録は行いません。");
			return;
		}

		//配信メルマガ送信管理TBLに登録
		int smgKokyakuCnt = this.sendMgControlDao.insertByIndividualForm(this.smgDto.getCompanyCd(), this.pSmgNo, HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID, this.smgDto.getMgNo());


        //配信予定数の設定
        this.sendMailMagazineDao.updateSmgSendAllCnt(this.pCompanyCd, this.pSmgNo, smgKokyakuCnt);

        clog.info("◆" + this.dtaskId + "◆[registSendMailControl]配信メルマガ送信管理TBLの登録完了[" + smgKokyakuCnt + "件登録]");

        return;
	}

	/**
	 * 配信メルマガTBLの送信済み件数、送信エラー件数の更新
	 * ※トランザクション
	 */
	public void updSmgSendCntSendErrCnt(int sendEndCnt, int sendErrCnt){

		//現在値を取得
		SendMailMagazineDto smgDto = this.sendMailMagazineDao.selectById(this.pCompanyCd, this.pSmgNo, null);

		//現在値に加算して更新
		int uSendCnt = smgDto.getSmgSendCnt().intValue() + sendEndCnt;
		int uSendErrCnt = smgDto.getSmgSendErrcnt().intValue() + sendErrCnt;
		this.sendMailMagazineDao.updateSmgSendCnt(this.pCompanyCd, this.pSmgNo, uSendCnt);
		this.sendMailMagazineDao.updateSmgSendErrCnt(this.pCompanyCd, this.pSmgNo, uSendErrCnt);

		smgDto = null;

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		if(null == this.smgDto){
			//配信メルマガ情報またはメルマガ情報が無効の場合はなにもしない。
			clog.warn("◆" + this.dtaskId + "◆[endProc]配信メルマガ情報なし");
			return;
		}

		// 配信メルマガTBLの送信済み件数、送信エラー件数の更新
		this.updSmgSendCntSendErrCnt(this.totalSendEndCnt, this.totalSendErrCnt);

		//配信ステータスを更新
		if(this.exceptionFlg || this.sendErrFlg){
			//[配信済み（エラーあり）]に更新
			this.sendMailMagazineDao.updateSmgSendStatus(this.pCompanyCd, this.pSmgNo, HmConst.SMG_SEND_STATUS_ERREND);
		}else if(this.cancelFlg){
			//[配信キャンセル]に更新
			this.sendMailMagazineDao.updateSmgSendStatus(this.pCompanyCd, this.pSmgNo, HmConst.SMG_SEND_STATUS_CANCEL);
		}else{
			//[配信済み]に更新
			this.sendMailMagazineDao.updateSmgSendStatus(this.pCompanyCd, this.pSmgNo, HmConst.SMG_SEND_STATUS_END);
		}

		//メルマガTBLの「総配信数」を更新（メルマガ単位）
		final MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(this.pCompanyCd, this.smgDto.getMgNo());
		int mgAllSendCnt = mgDto.getMgAllSendCnt().intValue()+ this.totalSendEndCnt;	//現在値 + 今回正常送信分
		this.mailMagazineDao.updateMgAllSendCnt(this.pCompanyCd, mgDto.getMgNo(), mgAllSendCnt);

		//会社TBLの「メルマガ総配信数」を更新（会社単位）
		final CompanyDto cDto = this.companyDao.selectById(this.smgDto.getCompanyCd());
		int coMgTotalSendCnt = cDto.getCoMgTotalSendcnt().intValue() + this.totalSendEndCnt;	//現在値 + 今回正常送信分
		this.companyDao.updateCoMgTotalSendCnt(cDto.getCompanyCd(), coMgTotalSendCnt, HmConst.BATCH_SYSTEM_USERID);

		//月ごとの総配信数を更新
		//配信月
		String sendMon = this.mailMagazineLogic.getSendMonth(this.smgDto.getCompanyCd(), this.smgDto.getSmgSendDatetime());

		//レコードがあれば更新なければ登録
		MgsmSendCountDto mgsmDto = mgsmSendCountDao.selectById(this.smgDto.getCompanyCd(), sendMon);
		if (mgsmDto == null) {
			mgsmDto = new MgsmSendCountDto();
			mgsmDto.setCompanyCd(this.smgDto.getCompanyCd());
			mgsmDto.setMgsmMonth(sendMon);
			mgsmDto.setMgsmCount(this.totalSendEndCnt);
			mgsmDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			mgsmDto.setRegDate(GrDate.getSysTimestamp());
			mgsmDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			mgsmDto.setTimestamp(GrDate.getSysTimestamp());
			mgsmSendCountDao.insert(mgsmDto);
		}else {
			int cnt = 0;
			if (mgsmDto.getMgsmCount() != null) {
				cnt = mgsmDto.getMgsmCount();
			}
			mgsmDto.setMgsmCount( cnt + this.totalSendEndCnt);
			mgsmDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			mgsmDto.setTimestamp(GrDate.getSysTimestamp());
			mgsmSendCountDao.updateCount(mgsmDto.getCompanyCd(), mgsmDto.getMgsmMonth(), mgsmDto.getMgsmCount(), HmConst.BATCH_SYSTEM_USERID);
		}
		mgsmDto = null;

		//添付ファイル名のエンコーディング
		if(!GrStr.isBlank(this.smgDto.getSmgImage())){
			if (this.encflg) {
				try {
					String attachFile =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						this.smgDto.getCompanyCd() + File.separator +
						HmConst.SMG_FOLDER_NAME + File.separator +
						this.pSmgNo.toString() + File.separator;

					//GrFile.delUnderDirectory(attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8, null);
					Process process = Runtime.getRuntime().exec("rm -rf " + attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8);
					process.waitFor();

				} catch (Exception e) {
					this.exceptionPrint(e);
					clog.warn("◆" + this.dtaskId + "◆[endProc]添付ファイル名のエンコーディングエラー");
				}
			}
		}

		clog.info("◆" + this.dtaskId + "◆[endProc]メルマガ配信タスク終了処理完了[配信メルマガ番号:" + this.pSmgNo + "][会社TBL.メルマガ総配信数:" + cDto.getCoMgTotalSendcnt() + "→" + coMgTotalSendCnt + "]" );

		this.hmProp = null;

		return;
	}

	public void setMailMagazineLogic(MailMagazineLogic mailMagazineLogic) {
		this.mailMagazineLogic = mailMagazineLogic;
	}


	public void setSendMailMagazineDao(SendMailMagazineDao sendMailMagazineDao) {
		this.sendMailMagazineDao = sendMailMagazineDao;
	}


	public void setSendMgControlDao(SendMgControlDao sendMgControlDao) {
		this.sendMgControlDao = sendMgControlDao;
	}

	public void setSendMgControlExpDao(SendMgControlExpDao sendMgControlExpDao) {
		this.sendMgControlExpDao = sendMgControlExpDao;
	}


	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}


	public void setMailMagazineDao(MailMagazineDao mailMagazineDao) {
		this.mailMagazineDao = mailMagazineDao;
	}


	/**
	 * @param mgsmSendCountDao 設定する mgsmSendCountDao
	 */
	public void setMgsmSendCountDao(MgsmSendCountDao mgsmSendCountDao) {
		this.mgsmSendCountDao = mgsmSendCountDao;
	}

	/**
	 * @return mailMagazineDao
	 */
	public MailMagazineDao getMailMagazineDao() {
		return mailMagazineDao;
	}

}