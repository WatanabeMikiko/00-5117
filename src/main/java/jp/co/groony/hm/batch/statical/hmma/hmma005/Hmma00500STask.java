package jp.co.groony.hm.batch.statical.hmma.hmma005;

import java.io.File;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.common.SendStepMailTask;
import jp.co.groony.hm.batch.common.StepMailSync;
import jp.co.groony.hm.batch.statical.HmSTask;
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

/**
 * ステップメール共通
 *
 * @author ikemoto
 *
 */
public abstract class Hmma00500STask extends HmSTask implements StepMailSync {

    protected static Logger clog = Logger.getLogger(Hmma00500STask.class);

    private String[] stepItemNameArray = {"誕生月メール", "特定商品購入後メール", "新規来店後メール", "2回目来店後メール", "3回目来店後メール", "4回目以降来店後メール"};
    private Integer stepItemCd;

    /**
	 * システム共通プロパティファイルのインスタンス
	 */
	public static HmProp hmProp = new HmProp();

    //キャンセル有無
	protected boolean cancelFlg;

    //送信エラー有無
	protected boolean sendErrFlg;

	//予期しない例外有無
	protected boolean exceptionFlg;

	//トータル正常送信済み件数
	protected int totalSendEndCnt = 0;

	//トータル送信エラー件数
	protected int totalSendErrCnt = 0;

	// アクティブスレッド数
    protected int threadCnt = 0;

	// 添付ファイル名のエンコーディング
    private boolean encflg = false;

	/**
	 * ステップメールTBL DAO
	 */
	protected StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * ステップメール履歴TBL DAO
	 */
	protected StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;

	/**
	 * ステップメール配信先履歴TBL DAO
	 */
	protected StepSendMgControlHistoryDao stepSendMgControlHistoryDao;

	/**
	 * Hmサブシステム共通ロジック
	 */
	protected HmCommonLogic hmCommonLogic;

	/**
	 * メール一件ごとの送信エラー時に子スレッドから実行される
	 */
	public synchronized void setSendErrFlg(String domainName) {
		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[setSendErrFlg]【子スレッド：" + domainName + 	"】からの通知【送信エラー】");
		this.sendErrFlg = true;
	}

	/**
	 * メール一件ごとの例外発生時に子スレッドから実行される
	 */
	public synchronized void setExceptionFlg(String domainName) {
		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[setExceptionFlg]【子スレッド：" + domainName + 	"】からの通知【例外発生】");
		this.exceptionFlg = true;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendEndCnt(String domainName) {
		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[addTotalSendEndCnt]【子スレッド：" + domainName + 	"】からの通知【送信完了。送信数のカウントアップ】");
		this.totalSendEndCnt++;
	}

	/**
	 * メール一件送信ごとに子スレッドから実行される
	 */
	public synchronized void addTotalSendErrCnt(String domainName) {
		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[addTotalSendErrCnt]【子スレッド：" + domainName + 	"】からの通知【送信エラー。送信エラー数のカウントアップ】");
		this.totalSendErrCnt++;
	}

	/**
	 * 子スレッドの生成時に実行される
	 *
	 */
	public synchronized void addSync(String domainName) {
		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[addSync]【子スレッド：" + domainName + 	"】からの通知【処理開始】");
        // 同期オブジェクトの追加
        this.threadCnt++;
	}

	/**
	 * 子スレッドの処理終了時に実行される
	 *
	 */
	public synchronized void delSync(String domainName) {
		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[delSync]【子スレッド：" + domainName + 	"】からの通知【処理終了】");
        // 同期オブジェクトの削除
        this.threadCnt--;
        try {
          notify();
        } catch (Exception e) {
          clog.error("####################◆ delSync()  ######################");
          this.exceptionPrint(e);
        }
	}

	/**
	 * 子スレッドの終了まで待機する
	 *
	 */
	public synchronized void waitSync() {

		clog.debug("◆" + stepItemNameArray[stepItemCd] + "◆[waitSync]全子スレッドの終了まで待機。");
        // 同期オブジェクトの待ち合わせ（子がすべて終了するまで待つ）
        while (this.threadCnt > 0) {
          try {
            wait();
          } catch (Exception e) {
        	  clog.error("####################◆ waitSync()  ######################");
        	  this.exceptionPrint(e);
          }
        }
	}

    /**
     * バッチ処理の実行
     * ※子クラスで実装する
     */
    public void executeTask() throws Exception {}


	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	protected void startSendMail(List<StepSendMailMagazineDto> stepSendMailMagazineDtoList){

		try {

			//添付ファイル名のエンコーディング
			String noExecUploadFileConvmv = "";
			ParamMastDto paramMastDto = hmCommonLogic.paramMastDao.selectById("no.exec.uploadFile.convmv");
			if (paramMastDto != null) {
				noExecUploadFileConvmv = paramMastDto.getParamValue();
			}

			int cnt = 0;
    		//子スレッド
    		Thread sendStepMailTask = null;

    	   	//待ちドメイン取得
			List<FormListDto> carrDomainList = hmCommonLogic.getFormList(null, HmConst.HCD_MAIL_WAIT_SEC);

	        for(StepSendMailMagazineDto stepSendMailMagazineDto : (List<StepSendMailMagazineDto>) stepSendMailMagazineDtoList){

	        	stepItemCd = stepSendMailMagazineDto.getStmgStepItemCd()-1;

	        	if(stepSendMailMagazineDto.isStmgMailFlag()) {

		        	//対象顧客件数
		        	cnt = this.getTargetKokyakuCount(stepSendMailMagazineDto);

		        	clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[startSendMail]対象顧客件数：" + cnt + " [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + "]" );
		        	if (cnt == 0) {
		        		continue;
		        	}

	            	//ステップメール配信先作成
	            	if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

	            		//履歴の削除（誕生月は月ごとに配信されるので履歴削除バッチでは削除せず、ここで削除。履歴は前回分のみ残る）
	            		this.stepSendMailMagazineHistoryDao.deleteByStmgNo(stepSendMailMagazineDto.getStmgNo());
	            	}

		        	//配信ステータス更新
		        	this.startStatus(stepSendMailMagazineDto, noExecUploadFileConvmv);

		        	//今回宛先登録
		        	this.insertStepSendMgControl(stepSendMailMagazineDto);

	    			//ステップメール配信日時
	    			String schStmgSendDatetime = GrDate.timestampToStr(stepSendMailMagazineDto.getStmgSendDatetime(), "yyyy/MM/dd HH:mm:ss");

	            	clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[executeTask]子スレッドの実行開始（待ちドメイン以外の顧客が対象）");
	            	sendStepMailTask = new Thread(new SendStepMailTask("", stepSendMailMagazineDto, schStmgSendDatetime, this, this.getContainer(), null, null, this.encflg));
	            	sendStepMailTask.start();
	            	clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[executeTask]子スレッドの実行終了（待ちドメイン以外の顧客が対象）");

	    	        // 子スレッドの終了を待つ
	    	        this.waitSync();
	    	        sendStepMailTask = null;

	        		//////////////////////////////////////////////////////////////
	        		// 待ちドメインループ
	    			//　同じドメインに対してメールを連続して送らないようにするため
	        		//////////////////////////////////////////////////////////////
			        for(FormListDto carrDomainDto : (List<FormListDto>) carrDomainList){

			        	clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[executeTask]子スレッドの実行開始（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
			        	sendStepMailTask = null;
			        	sendStepMailTask = new Thread(new SendStepMailTask(carrDomainDto.getValue(), stepSendMailMagazineDto, schStmgSendDatetime, this, this.getContainer(), null, null, this.encflg));
			        	sendStepMailTask.start();
			        	clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[executeTask]子スレッドの実行終了（ドメイン【" + carrDomainDto.getValue() + "】の顧客が対象）");
			        }

			        // 子スレッドの終了を待つ
			        this.waitSync();

			        //配信ステータス更新
			        this.endStatus(stepSendMailMagazineDto);

	                //キャンセル有無
	            	this.cancelFlg = false;
	                //送信エラー有無
	            	this.sendErrFlg = false;
	            	//予期しない例外有無
	            	this.exceptionFlg = false;
	            	//トータル正常送信済み件数
	            	this.totalSendEndCnt = 0;
	            	//トータル送信エラー件数
	            	this.totalSendErrCnt = 0;
	            	// アクティブスレッド数
	                this.threadCnt = 0;

			        try{
	                    Thread.sleep(500);
	                }catch(InterruptedException e){}

	        	}else {
	        		clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[startSendMail]メール送信無効によりスキップ [ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + "]" );
	        	}

	        }

		} catch (Exception e) {
			this.exceptionPrint(e);
		}
	}

	/**
	 * タスク初期処理
	 * ※トランザクション
	 * @return
	 * 		true : 正常
	 * 		false : タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	private void startStatus(StepSendMailMagazineDto stepSendMailMagazineDto, String noExecUploadFileConvmv){

		//配信ステータス
		stepSendMailMagazineDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_IN);
		//配信日時
		stepSendMailMagazineDto.setStmgSendDatetime(GrDate.getSysTimestamp());

		this.stepSendMailMagazineDao.update(stepSendMailMagazineDto);

		//ステップメール履歴の追加
		StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto = new StepSendMailMagazineHistoryDto();
		//ステップメール番号
		stepSendMailMagazineHistoryDto.setStmgNo(stepSendMailMagazineDto.getStmgNo());
		//会社コード
        stepSendMailMagazineHistoryDto.setCompanyCd(stepSendMailMagazineDto.getCompanyCd());
        //店舗コード
        stepSendMailMagazineHistoryDto.setOfficeCd(stepSendMailMagazineDto.getOfficeCd());
        //ステップ項目
        stepSendMailMagazineHistoryDto.setStmgStepItemCd(stepSendMailMagazineDto.getStmgStepItemCd());
        //配信メルマガタイトル（Subject）
        stepSendMailMagazineHistoryDto.setStmgTitle(stepSendMailMagazineDto.getStmgTitle());
        //配信条件日数（何日後）
        stepSendMailMagazineHistoryDto.setStmgStepDay(stepSendMailMagazineDto.getStmgStepDay());
        //配信日時
        stepSendMailMagazineHistoryDto.setStmgSendDatetime(stepSendMailMagazineDto.getStmgSendDatetime());
        //配信ステータス
        stepSendMailMagazineHistoryDto.setStmgSendStatus(stepSendMailMagazineDto.getStmgSendStatus());
        //配信済み件数
        stepSendMailMagazineHistoryDto.setStmgSendCnt(stepSendMailMagazineDto.getStmgSendCnt());
        //配信エラー件数
        stepSendMailMagazineHistoryDto.setStmgSendErrcnt(stepSendMailMagazineDto.getStmgSendErrcnt());
        //登録ユーザ
        stepSendMailMagazineHistoryDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
        //登録日付
        stepSendMailMagazineHistoryDto.setRegDate(GrDate.getSysTimestamp());
        //更新ユーザ
        stepSendMailMagazineHistoryDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
        //更新日付
        stepSendMailMagazineHistoryDto.setTimestamp(GrDate.getSysTimestamp());
        //特定商品コード
        stepSendMailMagazineHistoryDto.setStmgGoodsId(stepSendMailMagazineDto.getStmgGoodsId());
        //ダイナミックタスクID（エラー再送バッチ）
        stepSendMailMagazineHistoryDto.setStmgReSendingDtaskId(null);
        this.stepSendMailMagazineHistoryDao.insert(stepSendMailMagazineHistoryDto);
        stepSendMailMagazineHistoryDto = null;


		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();


		//添付ファイル名のエンコーディング
    	if(stepSendMailMagazineDto.isStmgImage()){
			this.encflg = true;
			if (noExecUploadFileConvmv.equals("ON")) {
				this.encflg = false;
			}
			if (this.encflg) {
				Process process = null;
				try {
					String attachFile =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						stepSendMailMagazineDto.getCompanyCd() + File.separator +
						HmConst.SMG_STEP_FOLDER_NAME + File.separator +
						stepSendMailMagazineDto.getStmgNo().toString() + File.separator;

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
					clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[startStatus]添付ファイル名のエンコーディングエラー");
				}
			}
		}

		clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[startStatus]ステップメール配信タスク初期処理完了[ステップメール番号=" + stepSendMailMagazineDto.getStmgNo() + "]" );

	}

	/**
	 * タスク終了処理
	 * ※トランザクション
	 */
	private void endStatus(StepSendMailMagazineDto stepSendMailMagazineDto){

		//送信済み件数
		stepSendMailMagazineDto.setStmgSendCnt(this.totalSendEndCnt);
		//送信エラー件数
		stepSendMailMagazineDto.setStmgSendErrcnt(this.totalSendErrCnt);

		//配信ステータスを更新
		if(this.exceptionFlg || this.sendErrFlg){
			//[配信済み（エラーあり）]に更新
			stepSendMailMagazineDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_ERREND);
		}else if(this.cancelFlg){
			//[配信キャンセル]に更新
			stepSendMailMagazineDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_CANCEL);
		}else{
			//[配信済み]に更新
			stepSendMailMagazineDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_END);
		}

		this.stepSendMailMagazineDao.update(stepSendMailMagazineDto);

		//履歴の更新
		StepSendMailMagazineHistoryDto stepSendMailMagazineHistoryDto = this.stepSendMailMagazineHistoryDao.selectByStmgNoStmgSendDatetime(
				stepSendMailMagazineDto.getStmgNo(), GrDate.timestampToStr(stepSendMailMagazineDto.getStmgSendDatetime(), "yyyy/MM/dd HH:mm:ss"));
		//送信済み件数
		stepSendMailMagazineHistoryDto.setStmgSendCnt(stepSendMailMagazineDto.getStmgSendCnt());
		//送信エラー件数
		stepSendMailMagazineHistoryDto.setStmgSendErrcnt(stepSendMailMagazineDto.getStmgSendErrcnt());
		//配信ステータス
		stepSendMailMagazineHistoryDto.setStmgSendStatus(stepSendMailMagazineDto.getStmgSendStatus());
		this.stepSendMailMagazineHistoryDao.update(stepSendMailMagazineHistoryDto);
		stepSendMailMagazineHistoryDto = null;


		//添付ファイル名のエンコーディング
    	if(stepSendMailMagazineDto.isStmgImage()){
			if (this.encflg) {
				try {
					String attachFile =
						hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						stepSendMailMagazineDto.getCompanyCd() + File.separator +
						HmConst.SMG_STEP_FOLDER_NAME + File.separator +
						stepSendMailMagazineDto.getStmgNo().toString() + File.separator;

					//GrFile.delUnderDirectory(attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8, null);
					Process process = Runtime.getRuntime().exec("rm -rf " + attachFile + HmConst.SMG_IMG_FOLDER_NAME_UTF8);
					process.waitFor();

				} catch (Exception e) {
					this.exceptionPrint(e);
					clog.warn("◆" + stepItemNameArray[stepItemCd] + "◆[endProc]添付ファイル名のエンコーディングエラー");
				}
			}
		}

		clog.info("◆" + stepItemNameArray[stepItemCd] + "◆[endProc]ステップメール配信タスク終了処理完了[ステップメール番号:" + stepSendMailMagazineDto.getStmgNo());

		this.hmProp = null;

		return;
	}


	/**
	 * 対象顧客件数の取得
	 *
	 */
	private int getTargetKokyakuCount(StepSendMailMagazineDto stepSendMailMagazineDto){

		int cnt = 0;

    	//ステップメール配信先作成
    	if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//誕生月ステップメール
    		cnt = this.stepSendMgControlHistoryDao.selectCntStepMailBirthday(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgStepDay());

    	} else if (HmConst.STEP_MAIL_GOODS.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//特定商品ステップメール
    		cnt = this.stepSendMgControlHistoryDao.selectCntStepMailGoods(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgGoodsId());

    	} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//新規来店ステップメール
    		cnt = this.stepSendMgControlHistoryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgStepDay(), 1);

    	} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//2回目来店ステップメール
    		cnt = this.stepSendMgControlHistoryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgStepDay(), 2);

    	} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//3回目来店ステップメール
    		cnt = this.stepSendMgControlHistoryDao.selectCntStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgStepDay(), 3);

    	} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//4回目以降来店ステップメール
    		cnt = this.stepSendMgControlHistoryDao.selectCntStepMailSalesRepeat(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgStepDay(), 4);

    	}

    	return cnt;
	}

	/**
	 * ステップメール配信先の登録
	 *
	 * ※トランザクション
	 */
	private void insertStepSendMgControl(StepSendMailMagazineDto stepSendMailMagazineDto){

    	//ステップメール配信先作成
    	if (HmConst.STEP_MAIL_BIRTHDAY.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//誕生月ステップメール
        	this.stepSendMgControlHistoryDao.insertStepMailBirthday(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgNo(), HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID,
        			stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgSendDatetime());

    	} else if (HmConst.STEP_MAIL_GOODS.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//特定商品ステップメール
    		this.stepSendMgControlHistoryDao.insertStepMailGoods(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgNo(), HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID,
        			stepSendMailMagazineDto.getStmgStepDay(), stepSendMailMagazineDto.getStmgGoodsId(), stepSendMailMagazineDto.getStmgSendDatetime());

    	} else if (HmConst.STEP_MAIL_FIRST_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//新規来店ステップメール
        	this.stepSendMgControlHistoryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgNo(), HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID,
        			stepSendMailMagazineDto.getStmgStepDay(), 1, stepSendMailMagazineDto.getStmgSendDatetime());

    	} else if (HmConst.STEP_MAIL_SECOND_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//2回目来店ステップメール
        	this.stepSendMgControlHistoryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgNo(), HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID,
        			stepSendMailMagazineDto.getStmgStepDay(), 2, stepSendMailMagazineDto.getStmgSendDatetime());

    	} else if (HmConst.STEP_MAIL_THIRD_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//3回目来店ステップメール
        	this.stepSendMgControlHistoryDao.insertStepMailSalesComing(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgNo(), HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID,
        			stepSendMailMagazineDto.getStmgStepDay(), 3, stepSendMailMagazineDto.getStmgSendDatetime());

    	} else if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stepSendMailMagazineDto.getStmgStepItemCd())) {

    		//4回目以降来店ステップメール
        	this.stepSendMgControlHistoryDao.insertStepMailSalesRepeat(stepSendMailMagazineDto.getCompanyCd(), stepSendMailMagazineDto.getOfficeCd(),
        			stepSendMailMagazineDto.getStmgNo(), HmConst.SMC_SEND_STATUS_YET, HmConst.BATCH_SYSTEM_USERID,
        			stepSendMailMagazineDto.getStmgStepDay(), 4, stepSendMailMagazineDto.getStmgSendDatetime());
    	}

	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }

	/**
	 * @param stepSendMailMagazineDao セットする stepSendMailMagazineDao
	 */
	public void setStepSendMailMagazineDao(
			StepSendMailMagazineDao stepSendMailMagazineDao) {
		this.stepSendMailMagazineDao = stepSendMailMagazineDao;
	}

	/**
	 * @param hmCommonLogic セットする hmCommonLogic
	 */
	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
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
