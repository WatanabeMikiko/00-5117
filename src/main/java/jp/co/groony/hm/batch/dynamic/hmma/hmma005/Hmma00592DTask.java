package jp.co.groony.hm.batch.dynamic.hmma.hmma005;

import java.io.File;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.common.SendStepMailTask;
import jp.co.groony.hm.batch.common.StepMailSync;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.StepSendMailMagazineHistoryDao;
import jp.co.groony.hm.dao.StepSendMgControlHistoryDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.StepSendMailMagazineHistoryDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.apache.log4j.Logger;


/**
 * ステップメールのエラー再送タスク
 *
 * @author ikemoto
*/
public class Hmma00592DTask extends HmDTask implements StepMailSync {

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma00592DTask.class);

    //配信メルマガコード（パラメータ）
    private Integer pStmgNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //配信日時（パラメータ）
    private String pStmgSendDatetime;

    //配信メルマガ情報（タスク開始時の情報）
    private StepSendMailMagazineDto stmgDto;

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
	 * 配信メルマガDAO(S2コンポーネント)
	 */
	private StepSendMailMagazineDao stepSendMailMagazineDao;
	/**
	 * 配信メルマガDAO(S2コンポーネント)
	 */
	private StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;
	/**
	 * 配信メルマガ送信管理DAO(S2コンポーネント)
	 */
	private StepSendMgControlHistoryDao stepSendMgControlHistoryDao;

	public HmProp hmProp;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 * @param companyCd　：　会社コード
	 */
	public Hmma00592DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

	/**
	 * メール一件ごとの送信エラー時に子スレッドから実行される
	 */
	public synchronized void setSendErrFlg(String domainName) {
		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[setSendErrFlg]【子スレッド：" + domainName + 	"】からの通知【送信エラー】");
		this.sendErrFlg = true;
	}

	/**
	 * メール一件ごとの例外発生時に子スレッドから実行される
	 */
	public synchronized void setExceptionFlg(String domainName) {
		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[setExceptionFlg]【子スレッド：" + domainName + 	"】からの通知【例外発生】");
		this.exceptionFlg = true;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendEndCnt(String domainName) {
		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[addTotalSendEndCnt]【子スレッド：" + domainName + 	"】からの通知【送信完了。送信数のカウントアップ】");
		this.totalSendEndCnt++;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendErrCnt(String domainName) {
		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[addTotalSendErrCnt]【子スレッド：" + domainName + 	"】からの通知【送信エラー。送信エラー数のカウントアップ】");
		this.totalSendErrCnt++;
	}

	/**
	 * 子スレッドの生成時に実行される
	 *
	 */
	public synchronized void addSync(String domainName) {
		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[addSync]【子スレッド：" + domainName + 	"】からの通知【処理開始】");
        // 同期オブジェクトの追加
        this.threadCnt++;
	}

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync(String domainName) {
		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[delSync]【子スレッド：" + domainName + 	"】からの通知【処理終了】");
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

		clog.debug("◆ステップメール再送◆" + this.dtaskId + "◆[waitSync]全子スレッドの終了まで待機。");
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

		clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]ステップメール再送タスクを開始します。---------------------------------------------");

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		this.totalSendEndCnt = 0;	//トータル正常送信済み件数
		this.totalSendErrCnt = 0;	//トータル送信エラー件数


		//子スレッド
		Thread sendStepMailTask;

		try{
			if(this.initProc()){	//タスク初期処理

        		//////////////////////////////////////////////////////////////
        		// 送信ループ（待ちドメイン以外の顧客が対象）
        		//////////////////////////////////////////////////////////////

	        	clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
	        	sendStepMailTask = new Thread(new SendStepMailTask("", this.stmgDto, this.pStmgSendDatetime, this, null, this.dtaskId, this.diconPath, this.encflg));
	        	sendStepMailTask.start();
	        	clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");

		        // 子スレッドの終了を待つ
		        this.waitSync();

        	   	//待ちドメイン取得
    			List<FormListDto> carrDomainList = hmCommonLogic.getFormList(null, HmConst.HCD_MAIL_WAIT_SEC);
        		//////////////////////////////////////////////////////////////
        		// 待ちドメインループ
    			//　同じドメインに対してメールを連続して送らないようにするため
        		//////////////////////////////////////////////////////////////
		        for(FormListDto carrDomainDto : (List<FormListDto>) carrDomainList){

		        	//Container.getComponentでやると例外が発生する場合があるのでNewした
		        	clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        	sendStepMailTask = new Thread(new SendStepMailTask(carrDomainDto.getValue(), this.stmgDto, this.pStmgSendDatetime, this, null, this.dtaskId, this.diconPath, this.encflg));
		        	sendStepMailTask.start();
		        	clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        }

		        // 子スレッドの終了を待つ
		        this.waitSync();

		        carrDomainList = null;
//		        smcEDtoList = null;

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]予期しない例外発生【親スレッド】[ステップメール番号=" + this.pStmgNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]タスク終了処理で例外発生[ステップメール番号=" + this.pStmgNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]ステップメール再送タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]ステップメール再送タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]ステップメール再送タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[executeTask]ステップメール再送タスクを終了します。（正常）-------------------------------------");
			}
			sendStepMailTask = null;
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
		this.pStmgNo = this.getDtParamInteger(1);
		//タスクパラメータの会社コードを設定
		this.pCompanyCd = this.getDtParamInteger(2);
		//タスクパラメータの配信日時を設定
		this.pStmgSendDatetime = this.getDtParamString(3);

		//配信メルマガ情報の取得
		this.stmgDto = this.stepSendMailMagazineDao.selectById(this.pCompanyCd, this.pStmgNo);

		//配信メルマガ情報、削除フラグのチェック
		if(null == this.stmgDto){
			clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[initProc]ステップメール情報なし");
			return false;
		}else if(true == this.stmgDto.isStmgDelflg()){
			clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[initProc]ステップメール削除フラグ=true");
			return false;
		}

		//配信停止中以外で配信日時が最新のものならステップメールのステータスを更新
		if (!HmConst.SMG_SEND_STATUS_STOP.equals(this.stmgDto.getStmgSendStatus()) &&
				this.pStmgSendDatetime.equals(GrDate.timestampToStr(this.stmgDto.getStmgSendDatetime(), "yyyy/MM/dd HH:mm:ss"))) {

    		//配信ステータスの更新
    		if(HmConst.SMG_SEND_STATUS_EXPECTED.equals(this.stmgDto.getStmgSendStatus())){
    			//[配信予定]　→　[配信中]に更新
    			this.stepSendMailMagazineDao.updateStmgSendStatus(this.pCompanyCd, this.pStmgNo, HmConst.SMG_SEND_STATUS_IN);

    		}else if(HmConst.SMG_SEND_STATUS_ERREND.equals(this.stmgDto.getStmgSendStatus())){
    			//[配信済み（エラーあり）]　→　[エラー再配信中]に更新
    			this.stepSendMailMagazineDao.updateStmgSendStatus(this.pCompanyCd, this.pStmgNo, HmConst.SMG_SEND_STATUS_INRE);

    		}else{
    			//[配信予定]or[配信済み（エラーあり）]でなければタスク終了（データ論理エラー）
    			clog.error("◆ステップメール再送◆" + this.dtaskId + "◆[initProc]配信ステータス不正[" + this.stmgDto.getStmgSendStatus() + "]");
    			return false;
    		}
		}

		StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto = this.stepSendMailMagazineHistoryDao.selectByStmgNoStmgSendDatetime(this.pStmgNo, this.pStmgSendDatetime);

		//配信ステータスの更新
		if(HmConst.SMG_SEND_STATUS_EXPECTED.equals(stepSendMailMagazineHistoryDto.getStmgSendStatus())){
			//[配信予定]　→　[配信中]に更新
			this.stepSendMailMagazineHistoryDao.updateStmgSendStatus(this.pCompanyCd, this.pStmgNo, HmConst.SMG_SEND_STATUS_IN, this.pStmgSendDatetime);

		}else if(HmConst.SMG_SEND_STATUS_ERREND.equals(stepSendMailMagazineHistoryDto.getStmgSendStatus())){
			//[配信済み（エラーあり）]　→　[エラー再配信中]に更新
			this.stepSendMailMagazineHistoryDao.updateStmgSendStatus(this.pCompanyCd, this.pStmgNo, HmConst.SMG_SEND_STATUS_INRE, this.pStmgSendDatetime);

		}else{
			//[配信予定]or[配信済み（エラーあり）]でなければタスク終了（データ論理エラー）
			clog.error("◆ステップメール再送◆" + this.dtaskId + "◆[initProc]配信ステータス不正[" + stepSendMailMagazineHistoryDto.getStmgSendStatus() + "]");
			return false;
		}

		//エラー再配信時は送信エラー件数を初期化
		if(HmConst.SMG_SEND_STATUS_ERREND.equals(stepSendMailMagazineHistoryDto.getStmgSendStatus())){
			this.stepSendMailMagazineHistoryDao.updateSmgSendErrCnt(this.pCompanyCd, this.pStmgNo, 0, this.pStmgSendDatetime);
		}

		//配信メルマガ送信管理TBLレコードの処理ステータスをfalseに設定
		this.stepSendMgControlHistoryDao.updateSmcSendProc(this.pStmgNo, null, this.pCompanyCd, false, this.pStmgSendDatetime);

		stepSendMailMagazineHistoryDto = null;

		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

		//添付ファイル名のエンコーディング
		if(this.stmgDto.isStmgImage()){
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
						this.stmgDto.getCompanyCd() + File.separator +
						HmConst.SMG_STEP_FOLDER_NAME + File.separator +
						this.stmgDto.getStmgNo().toString() + File.separator;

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
					clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[initProc]添付ファイル名のエンコーディングエラー");
					return false;
				}
			}
		}

		clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[initProc]ステップメール再送タスク初期処理完了[ステップメール番号=" + this.pStmgNo + " " + this.pStmgSendDatetime + "]" );

		return true;
	}


	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		if(null == this.stmgDto){
			//配信メルマガ情報またはメルマガ情報が無効の場合はなにもしない。
			clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[endProc]ステップメール情報なし");
			return;
		}

		//配信停止中以外で配信日時が最新のものならステップメールのステータス、エラー件数を更新
		if (this.pStmgSendDatetime.equals(GrDate.timestampToStr(this.stmgDto.getStmgSendDatetime(), "yyyy/MM/dd HH:mm:ss"))) {

    		//送信エラー件数
    		this.stmgDto.setStmgSendErrcnt(this.totalSendErrCnt);

    		//配信停止中で無ければステータスの更新
    		if (!HmConst.SMG_SEND_STATUS_STOP.equals(this.stmgDto.getStmgSendStatus())) {

        		//配信ステータスを更新
        		if(this.exceptionFlg || this.sendErrFlg){
        			//[配信済み（エラーあり）]に更新
        			this.stmgDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_ERREND);
        		}else if(this.cancelFlg){
        			//[配信キャンセル]に更新
        			this.stmgDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_CANCEL);
        		}else{
        			//[配信済み]に更新
        			this.stmgDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_END);
        		}
    		}

    		this.stepSendMailMagazineDao.update(this.stmgDto);
		}

		//履歴の更新
		StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto = this.stepSendMailMagazineHistoryDao.selectByStmgNoStmgSendDatetime(
				this.pStmgNo, this.pStmgSendDatetime);
		//送信エラー件数
		stepSendMailMagazineHistoryDto.setStmgSendErrcnt(this.totalSendErrCnt);

		//配信ステータスを更新
		if(this.exceptionFlg || this.sendErrFlg){
			//[配信済み（エラーあり）]に更新
			stepSendMailMagazineHistoryDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_ERREND);
		}else if(this.cancelFlg){
			//[配信キャンセル]に更新
			stepSendMailMagazineHistoryDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_CANCEL);
		}else{
			//[配信済み]に更新
			stepSendMailMagazineHistoryDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_END);
		}

		this.stepSendMailMagazineHistoryDao.update(stepSendMailMagazineHistoryDto);
		stepSendMailMagazineHistoryDto = null;


		//添付ファイル名のエンコーディング
    	if(this.stmgDto.isStmgImage()){
			if (this.encflg) {
				try {
					String attachFile =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						this.stmgDto.getCompanyCd() + File.separator +
						HmConst.SMG_STEP_FOLDER_NAME + File.separator +
						this.stmgDto.getStmgNo().toString() + File.separator;

					//GrFile.delUnderDirectory(attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8, null);
					Process process = Runtime.getRuntime().exec("rm -rf " + attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8);
					process.waitFor();

				} catch (Exception e) {
					this.exceptionPrint(e);
					clog.warn("◆ステップメール再送◆" + this.dtaskId + "◆[endProc]添付ファイル名のエンコーディングエラー");
				}
			}
		}


		clog.info("◆ステップメール再送◆" + this.dtaskId + "◆[endProc]ステップメール再送タスク終了処理完了[配信メルマガ番号:" + this.pStmgNo + "]" );

		this.hmProp = null;

		return;
	}

	/**
	 * @param stepSendMailMagazineDao セットする stepSendMailMagazineDao
	 */
	public void setStepSendMailMagazineDao(
			StepSendMailMagazineDao stepSendMailMagazineDao) {
		this.stepSendMailMagazineDao = stepSendMailMagazineDao;
	}

	/**
	 * @param stepSendMailMagazineHistoryDao セットする stepSendMailMagazineHistoryDao
	 */
	public void setStepSendMailMagazineHistoryDao(
			StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao) {
		this.stepSendMailMagazineHistoryDao = stepSendMailMagazineHistoryDao;
	}

	/**
	 * @param stepSendMgControlHistoryDao セットする stepSendMgControlHistoryDao
	 */
	public void setStepSendMgControlHistoryDao(
			StepSendMgControlHistoryDao stepSendMgControlHistoryDao) {
		this.stepSendMgControlHistoryDao = stepSendMgControlHistoryDao;
	}


}