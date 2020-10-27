package jp.co.groony.hm.batch.dynamic.hmma.hmma013;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.SendEnqControlDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SendEnqueteDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;


/**
 * アンケート通知メール配信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma01390DTask extends HmDTask{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma01390DTask.class);

    //アンケート番号（パラメータ）
    private Integer pEnqNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //アンケート情報（タスク開始時の情報）
    private EnqueteDto enqDto;

    //アンケート通知メール配信情報（タスク開始時の情報）
    private SendEnqueteDto senqDto;

    //キャンセル有無
	private boolean cancelFlg;

    //送信エラー有無
	private boolean sendErrFlg;

	//予期しない例外有無
	private boolean exceptionFlg;

// 20100324 Hamada Add Start

	//トータル正常送信済み件数
	private int totalSendEndCnt = 0;

	//トータル送信エラー件数
	private int totalSendErrCnt = 0;

	// アクティブスレッド数
    private int threadCnt = 0;

// 20100324 Hamada Add End

	/**
	 * アンケートTBL DAO(S2コンポーネント)
	 */
	private EnqueteDao enqueteDao;
	/**
	 * アンケート通知メール配信TBL DAO(S2コンポーネント)
	 */
	private SendEnqueteDao sendEnqueteDao;
	/**
	 * アンケート通知メール送信管理TBL DAO(S2コンポーネント)
	 */
	private SendEnqControlDao sendEnqControlDao;
//	/**
//	 * アンケート通知メール送信管理TBL拡張 DAO(S2コンポーネント)
//	 */
//	private SendEnqControlExpDao sendEnqControlExpDao;
//	/**
//	 * 顧客TBL DAO(S2コンポーネント)
//	 */
//	private KokyakuDao kokyakuDao;

//	/**
//	 * メール送信クラス(S2コンポーネント)
//	 */
//	private HmMailSender hmMailSender;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name	：スレッド名称
	 */
	public Hmma01390DTask(String name) {

		//スレッド名称を設定
		super(name);
	}

// 20100324 Hamada Add Start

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

// 20100324 Hamada Add End

	/**
	 * アンケート通知メール配信タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public boolean executeTask() throws Exception{

		// 20100324 Hamada Add Start
//		clog.info("[executeTask]アンケート通知メール配信タスクを開始します。---------------------------------------------");
		clog.info("◆" + this.dtaskId + "◆[executeTask]アンケート通知メール配信タスクを開始します。---------------------------------------------");
		// 20100324 Hamda Add End

		//初期化
		this.cancelFlg = false;
		this.sendErrFlg = false;
		this.exceptionFlg = false;

		//カウンタ
		// 20100324 Hamada Add Start
		this.totalSendEndCnt = 0;	//トータル正常送信済み件数
		this.totalSendErrCnt = 0;	//トータル送信エラー件数

		//int totalCnt = 0;			//トータル処理件数
		//int totalSendEndCnt = 0;	//トータル正常送信済み件数 ※本タスクでは未使用だが一応残しておく。

		//int wSendEndCnt = 0;		//正常送信件数（ワーク）
		//int wSendErrCnt = 0;		//送信エラー件数（ワーク）
		//子スレッド
		Hmma01392DTask hmma01392DTask;

		// 20100324 Hamada Add End
		try{
			if(this.initProc()){	//タスク初期処理

				//アンケート通知メール配信送信管理TBLの登録
				this.registSendMailControl();

//				//アンケート通知メール送信管理TBLより送信対象(送信ステータスが送信済み以外)を取得
//				List<SendEnqControlExpDto> secEDtoList = this.sendEnqControlExpDao.selSendTarget(this.pCompanyCd, this.pEnqNo, 0, 999999);

				// 20100324 Hamada Add Start

				//////////////////////////////////////////////////////////////
				// 送信ループ（待ちドメイン以外の顧客が対象）
				//////////////////////////////////////////////////////////////
				clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
				hmma01392DTask = new Hmma01392DTask(this.dtaskId, "", this.pEnqNo, this.senqDto, this, this.diconPath, this.pCompanyCd);
				hmma01392DTask.start();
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

//		        	//1ドメインごとの顧客リスト生成
//		        	List<SendEnqControlExpDto> kokyakuList = new ArrayList<SendEnqControlExpDto>();
//    		        for(SendEnqControlExpDto secEDto : (List<SendEnqControlExpDto>) secEDtoList){
//
//    		        	//メールアドレスからドメインを取得
//        		        int doIdx = secEDto.getKyaMailAddress().indexOf("@");
//    		        	String domainName = secEDto.getKyaMailAddress().substring(doIdx+1, secEDto.getKyaMailAddress().length());
//    		        	//対象ドメインならば送信対象リストに追加し、送信フラグを立てる
//    		        	if (carrDomainDto.getValue().equals(domainName)) {
//    		        		secEDto.setWaitDomainFlg(true);
//    		        		kokyakuList.add(secEDto.clone());
//    		        	}
//    		        }
//    		        //1ドメインごとのメール送信実行
//    		        if (kokyakuList.size() > 0) {
//    		        	//Container.getComponentでやると例外が発生する場合があるのでNewした
//    		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
//
//    		        	hmma01392DTask = new Hmma01392DTask(this.dtaskId, carrDomainDto.getValue(), this.pEnqNo, this.senqDto,
//    		        			kokyakuList, this, this.diconPath, this.pCompanyCd);
//    		        	hmma01392DTask.start();
//    		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
//    		        }
		        	//Container.getComponentでやると例外が発生する場合があるのでNewした
		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        	hmma01392DTask = new Hmma01392DTask(this.dtaskId, carrDomainDto.getValue(), this.pEnqNo, this.senqDto, this, this.diconPath, this.pCompanyCd);
		        	hmma01392DTask.start();
		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
		        }

		        // 子スレッドの終了を待つ
		        this.waitSync();

		        //        		//////////////////////////////////////////////////////////////
//        		// 送信ループ（待ちドメイン以外の顧客が対象）
//        		//////////////////////////////////////////////////////////////
//	        	List<SendEnqControlExpDto> kokyakuList = new ArrayList<SendEnqControlExpDto>();
//		        for(SendEnqControlExpDto secEDto : (List<SendEnqControlExpDto>) secEDtoList){
//		        	//上の待ちドメインの顧客以外
//		        	if (!secEDto.isWaitDomainFlg()) {
//   		        		kokyakuList.add(secEDto.clone());
//		        	}
//		        }
//		        //待ちドメインメール送信実行
//		        if (kokyakuList.size() > 0) {
//		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
//		        	hmma01392DTask = new Hmma01392DTask(this.dtaskId, "", this.pEnqNo, this.senqDto,
//		        			kokyakuList, this, this.diconPath, this.pCompanyCd);
//		        	hmma01392DTask.start();
//		        	clog.info("◆" + this.dtaskId + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");
//		        }
		        carrDomainList = null;
//		        secEDtoList = null;

//		        // 子スレッドの終了を待つ
//		        this.waitSync();

			}else{
				this.cancelFlg = true;
			}

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[executeTask]予期しない例外発生【親スレッド】[配信アンケート番号=" + this.pEnqNo + "]");
			this.exceptionFlg = true;

		}finally{
			try{
				//タスク終了処理
				this.endProc();
			}catch(Exception e){
				this.exceptionPrint(e);
				clog.error("◆" + this.dtaskId + "◆[executeTask]タスク終了処理で例外発生[配信アンケート番号=" + this.pEnqNo + "]");
				this.exceptionFlg = true;
			}

			if(this.exceptionFlg){
				clog.error("◆" + this.dtaskId + "◆[executeTask]アンケート通知メール配信タスクを終了します。（予期しない例外）--------------------------");
			}else if(this.cancelFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]アンケート通知メール配信タスクを終了します。（キャンセル）-------------------------------");
			}else if(this.sendErrFlg){
				clog.warn("◆" + this.dtaskId + "◆[executeTask]アンケート通知メール配信タスクを終了します。（送信エラーあり）---------------------------");
			}else{
				clog.info("◆" + this.dtaskId + "◆[executeTask]アンケート通知メール配信タスクを終了します。（正常）-------------------------------------");
			}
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

		//タスクパラメータのアンケート番号を設定
		this.pEnqNo = this.getDtParamInteger(1);
		//タスクパラメータのアンケート番号を設定
		this.pCompanyCd = this.getDtParamInteger(2);

		//アンケート情報、アンケート通知メール配信情報の取得
		this.enqDto = this.enqueteDao.selectById(this.pCompanyCd, this.pEnqNo);
		this.senqDto = this.sendEnqueteDao.selectById(this.pCompanyCd, this.pEnqNo);

		//データ有無、削除フラグのチェック
		if(null == this.enqDto){
			clog.warn("[initProc]アンケート情報なし");
			return false;
		}else if(null == this.senqDto){
			clog.warn("[initProc]アンケート通知メール配信情報なし");
			return false;
		}else if(true == this.enqDto.isEnqDelflg()){
			clog.warn("[initProc]削除フラグ=true");
			return false;
		}

		//配信ステータスの更新
		if(HmConst.SENQ_SEND_STS_EXPECTED.equals(this.senqDto.getSenqSendStatus()) || HmConst.SENQ_SEND_STS_ADDEXPECTED.equals(this.senqDto.getSenqSendStatus())){
			//[配信予定]or[追加配信予定]　→　[配信中]に更新
			this.sendEnqueteDao.updateSenqSendStatus(this.pCompanyCd, this.pEnqNo, HmConst.SENQ_SEND_STS_IN);

		}else if(HmConst.SENQ_SEND_STS_ERREND.equals(this.senqDto.getSenqSendStatus())){
			//[配信済み（エラーあり）]　→　[エラー再配信中]に更新
			this.sendEnqueteDao.updateSenqSendStatus(this.pCompanyCd, this.pEnqNo, HmConst.SENQ_SEND_STS_INRE);

		}else{
			//[配信予定]or[追加配信予定]or[配信済み（エラーあり）]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]配信ステータス不正[" + this.senqDto.getSenqSendStatus() + "]");
			return false;
		}

		//配信日時の更新(今すぐ配信で配信日時が未設定の場合、もしくはエラー再配信時)
		if(null == this.senqDto.getSenqSendDatetime() || HmConst.SENQ_SEND_STS_ERREND.equals(this.senqDto.getSenqSendStatus())){
			this.sendEnqueteDao.updateSenqSendDatetime(this.pCompanyCd, this.pEnqNo, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);
		}

		//エラー再配信時は送信エラー件数を初期化
		if(HmConst.SENQ_SEND_STS_ERREND.equals(this.senqDto.getSenqSendStatus())){
			this.sendEnqueteDao.updateSenqSendErrCnt(this.pCompanyCd, this.pEnqNo, 0, HmConst.BATCH_SYSTEM_USERID);
		}

		//配信アンケート送信管理TBLレコードの処理ステータスをfalseに設定
		this.sendEnqControlDao.updateEnqSendProc(this.pEnqNo, null, this.pCompanyCd, false);

		clog.info("[initProc]アンケート通知メール配信タスク初期処理完了[アンケート番号=" + this.pEnqNo + "]" );

		return true;
	}

	/**
	 * アンケート通知メール送信管理TBLの登録
	 * ※トランザクション
	 */
	public void registSendMailControl() throws IOException {

		if(HmConst.SENQ_SEND_STS_ERREND.equals(this.senqDto.getSenqSendStatus())){
			//配信ステータス(タスク開始時)が[配信済み（エラーあり）]ならば、登録済みなので何もしない。
	        clog.info("[registSendMailControl]配信ステータス=配信済み（エラーあり）なのでアンケート通知メール送信管理TBLの登録は行いません。");
			return;
		}

		//配信先区分が[個別指定配信]の場合 ※送信管理TBLに登録済みのものは除外
		this.sendEnqControlDao.insertSenqIndividualKokyaku(pCompanyCd, this.pEnqNo, true, "true", null, true, null);

        //配信予定数の設定
        SendEnqueteDto senqDto = this.sendEnqueteDao.selectById(this.pCompanyCd, this.pEnqNo);
        int senqSendAllcnt = 0;

        Integer sendListCount = this.sendEnqControlDao.selectSendTargetCount(this.pCompanyCd, this.pEnqNo);
        if(null != senqDto.getSenqSendAllcnt()){
        	//現在値に加算
        	senqSendAllcnt = senqDto.getSenqSendAllcnt().intValue() + sendListCount;
        }else{
        	senqSendAllcnt = sendListCount;
        }
        this.sendEnqueteDao.updateSenqSendAllCnt(this.pCompanyCd, this.pEnqNo, senqSendAllcnt, HmConst.BATCH_SYSTEM_USERID);

        clog.info("[registSendMailControl]アンケート通知メール送信管理TBLの登録完了[" + sendListCount + "件登録]");

        return;

	}

	/**
	 * アンケート通知メール配信TBLの送信済み件数、送信エラー件数の更新
	 * ※トランザクション
	 */
	public void updSenqSendCntSendErrCnt(int sendEndCnt, int sendErrCnt){

		//現在値を取得
		SendEnqueteDto senqDto = this.sendEnqueteDao.selectById(this.pCompanyCd, this.pEnqNo);

		//現在値に加算して更新
		int uSendCnt = senqDto.getSenqSendCnt().intValue() + sendEndCnt;
		int uSendErrCnt = senqDto.getSenqSendErrcnt().intValue() + sendErrCnt;
		this.sendEnqueteDao.updateSenqSendCnt(this.pCompanyCd, this.pEnqNo, uSendCnt, HmConst.BATCH_SYSTEM_USERID);
		this.sendEnqueteDao.updateSenqSendErrCnt(this.pCompanyCd, this.pEnqNo, uSendErrCnt, HmConst.BATCH_SYSTEM_USERID);

		clog.debug("[updSenqSendCntSendErrCnt()]更新OK[送信済み件数:" + uSendCnt + ",送信エラー件数:" + uSendErrCnt + "]");

		return;
	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	public void endProc(){

		if(null == this.senqDto){
			//アンケート通知メール配信配信情報がなしの場合はなにもしない。
			clog.warn("[endProc]アンケート通知メール配信情報なし");
			return;
		}

		// 配信アンケートTBLの送信済み件数、送信エラー件数の更新
		this.updSenqSendCntSendErrCnt(this.totalSendEndCnt, this.totalSendErrCnt);

		//配信ステータスを更新
		if(this.exceptionFlg || this.sendErrFlg){
			//[配信済み（エラーあり）]に更新
			this.sendEnqueteDao.updateSenqSendStatus(this.pCompanyCd, this.pEnqNo, HmConst.SENQ_SEND_STS_ERREND);
		}else if(this.cancelFlg){
			//[配信キャンセル]に更新
			this.sendEnqueteDao.updateSenqSendStatus(this.pCompanyCd, this.pEnqNo, HmConst.SENQ_SEND_STS_CANCEL);
		}else{
			//[配信済み]に更新
			this.sendEnqueteDao.updateSenqSendStatus(this.pCompanyCd, this.pEnqNo, HmConst.SENQ_SEND_STS_END);
		}

		clog.info("[endProc]アンケート通知メール配信タスク終了処理完了[アンケート番号:" + this.pEnqNo + "]" );

		return;
	}

//	public void setHmMailSender(HmMailSender hmMailSender) {
//		this.hmMailSender = hmMailSender;
//	}
	public void setSendEnqueteDao(SendEnqueteDao sendEnqueteDao) {
		this.sendEnqueteDao = sendEnqueteDao;
	}
	public void setSendEnqControlDao(SendEnqControlDao sendEnqControlDao) {
		this.sendEnqControlDao = sendEnqControlDao;
	}
//	public void setSendEnqControlExpDao(SendEnqControlExpDao sendEnqControlExpDao) {
//		this.sendEnqControlExpDao = sendEnqControlExpDao;
//	}
	public void setEnqueteDao(EnqueteDao enqueteDao) {
		this.enqueteDao = enqueteDao;
	}
//	public void setKokyakuDao(KokyakuDao kokyakuDao) {
//		this.kokyakuDao = kokyakuDao;
//	}

}