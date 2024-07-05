package jp.co.groony.hm.batch.common;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SendMailHistoryDao;
import jp.co.groony.hm.dao.StepSendMgControlHistoryDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ListUnsubscribeParameterDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.StepSendMgControlHistoryDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrAes;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;


/**
 * ステップメール配信タスク
 *
 * @author ikemoto
*/
public class SendStepMailTask implements Runnable{

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(SendStepMailTask.class);

	/**
	 * S2コンテナ(Singleton) ※DI可能なため実はいらなかった
	 */
	private S2Container container;
	/**
	 * diconパス　※ダイナミックタスクコントローラから設定される
	 */
	private String diconPath;

    //配信メルマガ情報（タスク開始時の情報）
    private StepSendMailMagazineDto stepSendMailMagazineDto;

    //配信対象ドメイン名
    private String domainName;

	// 添付ファイル名のエンコーディング
    private boolean encflg = false;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;

    //配信日時（パラメータ）
    private String pStmgSendDatetime;

	//配信メルマガ送信管理TBLより送信対象(送信ステータスが送信済み以外)を取得
	private List<StepSendMgControlHistoryDto> smcEDtoList;

	//カウンタ
	private int wSendEndCnt = 0;		//正常送信件数（ワーク）
	private int wSendErrCnt = 0;		//送信エラー件数（ワーク）

	private Integer dtaskId;
	/**
	 * 呼び出し元親クラス
	 */
	private StepMailSync stepMailTask;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	public HmProp hmProp;

	/**
	 * 配信メルマガ送信管理DAO(S2コンポーネント)
	 */
	private StepSendMgControlHistoryDao stepSendMgControlHistoryDao;

	/**
	 * 顧客テーブルDAO
	 */
	private KokyakuDao kokyakuDao;

	/**
	 * メール送信履歴DAO
	 */
	private SendMailHistoryDao sendMailHistoryDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param dtaskId
	 * @param domainName
	 * @param pSmgNo
	 * @param smgDto
	 * @param hmma00590DTask
	 * @param diconPath
	 * @param pCompanyCd
	 */
	public SendStepMailTask(String domainName, StepSendMailMagazineDto stepSendMailMagazineDto, String pStmgSendDatetime,
			StepMailSync stepMailTask, S2Container container, Integer dtaskId, String diconPath, boolean pEncflg) {

		this.diconPath = diconPath;
		this.dtaskId = dtaskId;

		this.domainName = domainName;
		this.stepSendMailMagazineDto = stepSendMailMagazineDto;
		this.pStmgSendDatetime = pStmgSendDatetime;

//		this.smcEDtoList = smcEDtoList;
		this.stepMailTask = stepMailTask;

		this.encflg = pEncflg;

		//スレッドの追加を親に知らせる
		this.stepMailTask.addSync(this.domainName);

		//ダイナミックタスクから呼ばれた場合はdiconPathからcontainerを作る
		//スタテックタスクから呼ばれた場合は直接containerが渡される
		if (this.diconPath != null) {
			this.container = S2ContainerFactory.create(this.diconPath);

        	this.hmMailSender = (HmMailSender)this.container.getComponent("hmMailSender");
        	this.hmCommonLogic = (HmCommonLogic)this.container.getComponent("hmCommonLogic");
        	this.hmProp = (HmProp)this.container.getComponent("hmProp");
        	this.stepSendMgControlHistoryDao = (StepSendMgControlHistoryDao)this.container.getComponent("StepSendMgControlHistoryDao");
        	this.kokyakuDao = (KokyakuDao)this.container.getComponent("KokyakuDao");
        	this.sendMailHistoryDao = (SendMailHistoryDao)this.container.getComponent("SendMailHistoryDao");
		} else {

        	this.hmMailSender = (HmMailSender)container.getComponent("hmMailSender");
        	this.hmCommonLogic = (HmCommonLogic)container.getComponent("hmCommonLogic");
        	this.hmProp = (HmProp)container.getComponent("hmProp");
        	this.stepSendMgControlHistoryDao = (StepSendMgControlHistoryDao)container.getComponent("StepSendMgControlHistoryDao");
        	this.kokyakuDao = (KokyakuDao)container.getComponent("KokyakuDao");
        	this.sendMailHistoryDao = (SendMailHistoryDao)container.getComponent("SendMailHistoryDao");
		}


		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.stepSendMailMagazineDto.getStmgTextFormat())) {

			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();
		} else {
			//HTMLメール
    		this.hmMailSender.setSmtpSvrInfo(
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.address"),	// SMTPサーバアドレス
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.id"),				// サーバ認証ID
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.pass"),			// サーバ認証パスワード
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "mail.encode"),		// 文字エンコード
        		// 10/01/28 ootsubo ↓変更
        		this.hmCommonLogic.getStrParam(null, null, "smtp.auth"),			// 認証必要の有無
        		"false",															// デバッグの有無
        		HmConst.CONTENT_TYPE_HTML, this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.port"), true);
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
	public void run() {

		try{
    		//添付ファイルリスト設定
    		List<String> attachFileList = null;

    		//添付画像ファイルのフルパス（配信メルマガフォルダの画像ファイル）
			String attachFile = null;
    		if(this.stepSendMailMagazineDto.isStmgImage()){
				HmProp hmProp = new HmProp();
        		attachFile =
    				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.COMPANY_FOLDER_NAME + File.separator +
        			this.stepSendMailMagazineDto.getCompanyCd() + File.separator +
        			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
        			stepSendMailMagazineDto.getStmgNo().toString() + File.separator;

        		//添付ファイル名のエンコーディング
        		if (this.encflg) {
        			attachFile += HmConst.SMG_IMG_FOLDER_NAME_UTF8;
        		} else {
        			attachFile += HmConst.SMG_IMG_FOLDER_NAME;
        		}

    			// ファイル名
    			String fileName = "";
    			attachFileList = new ArrayList<String>();

    			List<File> dList = GrFile.getFileListSortByTime( attachFile, false );
    			for(File mgDir : (List<File>) dList){
    				//フォルダ内のファイルを取得
    				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
    				for(File mgFile : (List<File>) fList){
    					fileName = mgFile.getName();
    					//2010/08/25 ikemoto [tmuninst.ini]というファイルが勝手に送られるのではじく。（ローカル環境では起きない）
    					if (!"tmuninst.ini".equals(fileName)) {
    						attachFileList.add(attachFile + File.separator + mgDir.getName() + File.separator + fileName);
    					}
    				}
    			}
    		}

    		//HTML内のファイルパスを取得
    		List<String> htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.stepSendMailMagazineDto.getStmgText() + this.stepSendMailMagazineDto.getStmgFooter());

    	   	//配信エラーの許容数（この回数を超えた場合はメールを配信しない）
    	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );
    		//////////////////////////////////////////////////////////////
    		// 送信ループ
    		//////////////////////////////////////////////////////////////
    	   	String pause = "0";
			//待ちドメインがなければ待機処理は無し
			if (!GrStr.isBlank(this.domainName)) {
				pause = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_WAIT_SEC, this.domainName);
			}

			// 何秒待つかを取得
			Integer intSleepMillis = this.hmCommonLogic.getIntegerParam( null, null, "mg.sendsleep.millis" );
			// 何件毎にsleepしレコードを取得するかを取得
			Integer intSleepCount = this.hmCommonLogic.getIntegerParam( null, null, "mg.sendsleep.count" );
			// 処理カウント
			Integer intLoopCount = 0;
			// ループ回数
			Integer intTotalLoop = 0;


			if (GrStr.isBlank(this.domainName)) {
				intTotalLoop = this.stepSendMgControlHistoryDao.selSendTargetNoWaitCareerCount(
						this.stepSendMailMagazineDto.getCompanyCd(), this.stepSendMailMagazineDto.getStmgNo(), this.pStmgSendDatetime);
			} else {
				intTotalLoop = this.stepSendMgControlHistoryDao.selSendTargetWaitCareerCount(
						this.stepSendMailMagazineDto.getCompanyCd(), this.stepSendMailMagazineDto.getStmgNo(), this.domainName, this.pStmgSendDatetime);
			}
			if (intSleepCount > 0 ) {
				intTotalLoop = (int) Math.ceil(intTotalLoop.doubleValue() / intSleepCount.doubleValue());
			} else {
				intSleepCount = intTotalLoop;
				intTotalLoop = 1;
			}

			//エラー受信メールアドレス
			String errMailReciverAddress = this.hmCommonLogic.getStrParam( null, null, HmConst.HMMA006_ERR_MAIL_RECIVER_ADDRESS );

			//返信不可文章
			String mailNotReplyBody;
			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.stepSendMailMagazineDto.getStmgTextFormat())) {
				mailNotReplyBody = HmConst.HTML_BR_TAG + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
			} else {
				mailNotReplyBody = HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
			}

			String aesKey = GrAes.createKey(this.hmCommonLogic.getStrParam(null, null, HmConst.LIST_UNSUBSCRIBE_URI_ENCODE_KEY));

			do {

				// 取得した秒数でsleep
				if (intLoopCount > 0) Thread.sleep(intSleepMillis);

				if (GrStr.isBlank(this.domainName)) {
					smcEDtoList = this.stepSendMgControlHistoryDao.selSendTargetNoWaitCareer(
							this.stepSendMailMagazineDto.getCompanyCd(), this.stepSendMailMagazineDto.getStmgNo(), this.pStmgSendDatetime, 0, intSleepCount);
				} else {
					smcEDtoList = this.stepSendMgControlHistoryDao.selSendTargetWaitCareer(
							this.stepSendMailMagazineDto.getCompanyCd(), this.stepSendMailMagazineDto.getStmgNo(), this.domainName, this.pStmgSendDatetime, 0, intSleepCount);
				}

				if (smcEDtoList.size() <= 0 || intLoopCount > 10000 ) break;

	       		String sendTo = null;
		        for(StepSendMgControlHistoryDto smcEDto : (List<StepSendMgControlHistoryDto>) smcEDtoList){

		        	try{
		        		//送信先設定
		        		sendTo = smcEDto.getKyaMailAddress();

		        		//送信情報設定
		        		this.hmMailSender.setSendMailInfoWithListUnsubscribe(
		        				this.stepSendMailMagazineDto.getStmgTitle(),
		        				this.editBody(this.stepSendMailMagazineDto, smcEDto, mailNotReplyBody),
		        				sendTo,
		        				smcEDto.getMgFromMadd(),
		        				smcEDto.getMgFromName(),
		        				attachFileList, htmlImgFileList, errMailReciverAddress,
		        				smcEDto.getCompanyCd(), smcEDto.getKokyakuCd(), HmConst.LIST_UNSUBSCRIBE_MAILTYPE_MG, aesKey);

                		// 送信
                		int execCnt = 0;
                		Exception sendException = null;

                		do {
                    		try {
                    			this.hmMailSender.send();
                    			if (sendException != null) {
                    				clog.info("◆ステップメール送信のリトライに成功【子スレッド：" + this.domainName + 	"】[ステップメール番号=" + this.stepSendMailMagazineDto.getStmgNo() + ", 顧客メルアド=" + smcEDto.getKyaMailAddress() + "]");
                    			}
                    			Integer companyCd = null;
                    			Integer officeCd = null;
                        		try {
                        			companyCd = this.stepSendMailMagazineDto.getCompanyCd();
                        			officeCd = this.stepSendMailMagazineDto.getOfficeCd();
                        		} catch (Exception e) {
                    				clog.warn("会社コード・店舗コード取得失敗", e);
                        		}
								this.hmMailSender.addHistory(
										this.getClass().getName(),
										companyCd,
										officeCd,
										HmConst.BATCH_SYSTEM_USERID,
										this.sendMailHistoryDao);
                    			sendException = null;
                    		} catch (Exception e) {
                    			sendException = e;
                    			execCnt++;

                    			try {
                    				Thread.sleep(300);
                    			} catch (Exception ee) {
                				}
                    		}
                		} while (sendException != null && execCnt < 3);

                		if (sendException != null) {

                			clog.error("◆ステップメール送信のリトライに失敗【子スレッド：" + this.domainName + 	"】[ステップメール番号=" + this.stepSendMailMagazineDto.getStmgNo() + ", 顧客メルアド=" + smcEDto.getKyaMailAddress() + "]");
                			throw sendException;
                		}

		        		stepMailTask.addTotalSendEndCnt(this.domainName);
		        		this.wSendEndCnt += 1;
			        	//配信メルマガ送信管理TBLレコードの送信ステータスを「送信済み」に設定
		        		this.updSmcSendStatus(smcEDto, HmConst.SMC_SEND_STATUS_FIN, this.hmMailSender.getMessageId(), this.pStmgSendDatetime);

		        		sendTo = null;

	        			//待ちドメインがなければ待機処理は無し
	        			if (!GrStr.isBlank(this.domainName)) {
	    	        		//設定された期間待機
	    	        		Thread.sleep(new Long(pause));
	        			}

		        	}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("◆[run]送信処理で例外発生【子スレッド：" + this.domainName + 	"】[ステップメール番号=" + this.stepSendMailMagazineDto.getStmgNo() + ", 顧客メルアド=" + smcEDto.getKyaMailAddress() + "]");
						stepMailTask.setSendErrFlg(this.domainName);
		        		stepMailTask.addTotalSendErrCnt(this.domainName);

	            		//メールアドレスごとにメール配信エラー回数を更新
	            		kokyakuDao.updateErrCount(this.stepSendMailMagazineDto.getCompanyCd(), smcEDto.getKyaMailAddress());

	        			//メールの配信希望を無効にする。
	            		/*
	            		List<KokyakuDto> kList = kokyakuDao.selectByMailAdress(smcEDto.getKyaMailAddress());
	            		for(KokyakuDto kDto: (List<KokyakuDto>) kList){
	            			//配信エラー回数が許容数を超えている
	            			if (kDto.getKyaMailSendErrorCount() > limitErrCnt) {
	            				kokyakuDao.updateMailFlg(kDto.getKokyakuCd());
	            			}
	            		}
						*/
	            		KokyakuDto kDto = kokyakuDao.selByMailAddress(smcEDto.getCompanyCd(), smcEDto.getKyaMailAddress());
	        			//配信エラー回数が許容数を超えている
	        			if (kDto.getKyaMailSendErrorCount() > limitErrCnt) {
	        				kokyakuDao.updateMailFlg(this.stepSendMailMagazineDto.getCompanyCd(), kDto.getKokyakuCd());
	        			}
	        			kDto = null;

		        		//配信メルマガ送信管理TBLレコードの送信ステータスを「送信エラー」に設定
		        		this.updSmcSendStatus(smcEDto, HmConst.SMC_SEND_STATUS_ERROR, this.hmMailSender.getMessageId(), this.pStmgSendDatetime);
		        		this.wSendErrCnt += 1;
		        		continue;
		        	} finally {
		        		//配信メルマガ送信管理TBLレコードの処理ステータスをtrueに設定
		        		this.stepSendMgControlHistoryDao.updateSmcSendProc(
		        				this.stepSendMailMagazineDto.getStmgNo(), smcEDto.getKokyakuCd(), this.stepSendMailMagazineDto.getCompanyCd(), true, this.pStmgSendDatetime);
		        	}
		        }//送信ループエンド
		        smcEDtoList = null;
		        intLoopCount++;
	        } while (intLoopCount < intTotalLoop);
		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆[run]予期しない例外発生【子スレッド：" + this.domainName + 	"】[ステップメール番号=" + this.stepSendMailMagazineDto.getStmgNo() + "]");
			stepMailTask.setExceptionFlg(this.domainName);

		}finally{

	        clog.info("◆[run]【子スレッド：" + this.domainName + 	"】[run]更新OK[送信済み件数:" + this.wSendEndCnt + ",送信エラー件数:" + this.wSendErrCnt + "]");

			// containerで生成したインスタンスを破棄
	    	this.hmMailSender = null;
	    	this.hmCommonLogic = null;
	    	this.hmProp = null;
	    	this.stepSendMgControlHistoryDao = null;
	    	this.kokyakuDao = null;

	    	if (container != null) {
        		// コネクションプールを閉じる。
        		HmSTaskCommonLogic.closeConnectionPool( container );
        		// コンテナインスタンス破棄
        		this.container.destroy();
        		this.container = null;
	    	}
    		//スレッドの終了を親に知らせる
    		this.stepMailTask.delSync(this.domainName);

    		this.domainName = null;
    		this.smcEDtoList = null;
    		this.stepMailTask = null;
		}

	}

	/**
	 * 配信メルマガ送信管理TBLレコードの送信ステータスと送信メールアドレスと送信日時の更新
	 * ※トランザクション
	 */
	public void updSmcSendStatus(final StepSendMgControlHistoryDto smcEDto, final String smcSendStatus, final String messageId, final String schStmgSendDatetime) {

		this.stepSendMgControlHistoryDao.updateSmcSendStatus(
				this.stepSendMailMagazineDto.getCompanyCd(), smcEDto.getStmgNo(), smcEDto.getKokyakuCd(),
				smcSendStatus, smcEDto.getKyaMailAddress(), messageId, HmConst.BATCH_SYSTEM_USERID, schStmgSendDatetime);

		return;
	}

	/**
	 * BODY編集
	 * 置換、本文とフッターの結合
	 */
	private String editBody(final StepSendMailMagazineDto smgDto, final StepSendMgControlHistoryDto smcEDto, final String mailNotReplyBody)
		throws IOException {

		String outStr = null;

		//本文置換
		String smgTextRep = null;
		if(!GrStr.isBlank(smcEDto.getKyaName())){
			smgTextRep = smgDto.getStmgText().replace( HmConst.MG_REPLACE_NAME, smcEDto.getKyaName() );
		}else{
			//顧客名が登録されていない場合はメールアドレスを設定
			smgTextRep = smgDto.getStmgText().replace( HmConst.MG_REPLACE_NAME, smcEDto.getKyaMailAddress());
		}

		String liveMembersLoginUrl = this.hmCommonLogic.getLiveMembersLoginUrl(smcEDto.getCompanyCd(), smcEDto.getKokyakuCd());
		if(!GrStr.isBlank(liveMembersLoginUrl) && !GrStr.isBlank(smcEDto.getKyaPass())){
			smgTextRep = smgTextRep.replace( HmConst.MG_REPLACE_MLM_URL, liveMembersLoginUrl );
		}else{
			smgTextRep = smgTextRep.replace( HmConst.MG_REPLACE_MLM_URL, "" );
		}

		if(null != smgDto.getStmgFooter()){
			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.stepSendMailMagazineDto.getStmgTextFormat())) {
				outStr = smgTextRep + HmConst.HTML_BR_TAG + this.stepSendMailMagazineDto.getStmgFooter();
			} else {
				outStr = smgTextRep + HmConst.NEW_LINE + this.stepSendMailMagazineDto.getStmgFooter();
			}
		}else{
			outStr = smgTextRep;
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.stepSendMailMagazineDto.getStmgTextFormat())) {
			String dataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
			dataUrl = dataUrl.replace("https", "http");
			outStr = outStr.replace("../../../../hm_data/", dataUrl);
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		outStr = outStr.replace("<span style=\"font-size: ", "<font size=\"");
    		outStr = outStr.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		outStr += mailNotReplyBody;

		return outStr;
	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
        clog.error("◆【子スレッド：" + this.domainName + 	"】#################");
        clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }

	/**
	 * @param kokyakuDao セットする kokyakuDao
	 */
	public void setKokyakuDao(KokyakuDao kokyakuDao) {
		this.kokyakuDao = kokyakuDao;
	}


}
