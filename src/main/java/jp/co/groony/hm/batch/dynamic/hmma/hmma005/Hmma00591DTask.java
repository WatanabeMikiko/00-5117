package jp.co.groony.hm.batch.dynamic.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.SendMgControlDao;
import jp.co.groony.hm.dao.SendMgControlExpDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ListUnsubscribeParameterDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.dto.SendMgControlExpDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrAes;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;


/**
 * メルマガ配信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author T.Anzawa
*/
public class Hmma00591DTask implements Runnable{

	/**
	 * S2コンテナ(Singleton) ※DI可能なため実はいらなかった
	 */
	private S2Container container;
	/**
	 * diconパス　※ダイナミックタスクコントローラから設定される
	 */
	private String diconPath;

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma00591DTask.class);

    //配信メルマガコード（パラメータ）
    private Integer pSmgNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //配信メルマガ情報（タスク開始時の情報）
    private SendMailMagazineDto smgDto;

    //配信対象ドメイン名
    private String domainName;

	// 添付ファイル名のエンコーディング
    private boolean encflg = false;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;

	//配信メルマガ送信管理TBLより送信対象(送信ステータスが送信済み以外)を取得
	private List<SendMgControlExpDto> smcEDtoList;

	//カウンタ
	private int wSendEndCnt = 0;		//正常送信件数（ワーク）
	private int wSendErrCnt = 0;		//送信エラー件数（ワーク）

	private Integer dtaskId;
	/**
	 * 呼び出し元親クラス
	 */
	private Hmma00590DTask hmma00590DTask;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	public HmProp hmProp;

	/**
	 * 配信メルマガ送信管理DAO(S2コンポーネント)
	 */
	private SendMgControlDao sendMgControlDao;

	/**
	 * 顧客テーブルDAO
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * 配信メルマガ送信管理拡張DAO(S2コンポーネント)
	 */
	public transient SendMgControlExpDao sendMgControlExpDao;

	/**
	 * メルマガ解除文字列（HTMLメール用）
	 */
	private String mailMagazineQuitLinkHtml;

	/**
	 * メルマガ解除文字列（テキストメール用）
	 */
	private String mailMagazineQuitLinkText;

	/**
	 * true イーサロン
	 */
	private boolean customizeEsalonFlg = false;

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
	public Hmma00591DTask(Integer dtaskId, String domainName, Integer pSmgNo, SendMailMagazineDto smgDto,
			Hmma00590DTask hmma00590DTask, String diconPath, Integer pCompanyCd, boolean pEncflg) {


		this.dtaskId = dtaskId;
		this.domainName = domainName;
		this.pSmgNo = pSmgNo;
		this.smgDto = smgDto;
//		this.smcEDtoList = smcEDtoList;
		this.hmma00590DTask = hmma00590DTask;
		this.diconPath = diconPath;
		this.pCompanyCd = pCompanyCd;
		this.encflg = pEncflg;

		//スレッドの追加を親に知らせる
		this.hmma00590DTask.addSync(this.domainName);

		//S2コンテナの作成と初期化
		//2010/05/20 ikemoto シングルトンやめる。具体的に何かあったわけではないが、ジョイントメールの受信バッチで
		//シングルトンだと不備があったので（受信オブジェクトのメンバが上書きされてる？）
		/*
		SingletonS2ContainerFactory.setConfigPath(this.diconPath);
		SingletonS2ContainerFactory.init();
		container = SingletonS2ContainerFactory.getContainer();
		*/
		container = S2ContainerFactory.create(this.diconPath);

    	this.hmMailSender = (HmMailSender)container.getComponent("hmMailSender");
    	this.hmCommonLogic = (HmCommonLogic)container.getComponent("hmCommonLogic");
    	this.hmProp = (HmProp)container.getComponent("hmProp");
    	this.sendMgControlDao = (SendMgControlDao)container.getComponent("SendMgControlDao");
    	this.kokyakuDao = (KokyakuDao)container.getComponent("KokyakuDao");
    	this.sendMgControlExpDao = (SendMgControlExpDao)container.getComponent("SendMgControlExpDao");

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgDto.getSmgTextFormat())) {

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

    	this.mailMagazineQuitLinkHtml = this.hmCommonLogic.getStrParam(null, null, "mail.magazine.quit.link.html");
    	this.mailMagazineQuitLinkText = this.hmCommonLogic.getStrParam(null, null, "mail.magazine.quit.link.text");

		//	true イーサロン
		this.customizeEsalonFlg = hmCommonLogic.isCustomizeESALON(this.pCompanyCd);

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
    		if(!GrStr.isBlank(this.smgDto.getSmgImage())){
				HmProp hmProp = new HmProp();
        		attachFile =
    				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.COMPANY_FOLDER_NAME + File.separator +
        			this.smgDto.getCompanyCd() + File.separator +
        			HmConst.SMG_FOLDER_NAME + File.separator +
        			this.pSmgNo.toString() + File.separator;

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
    		List<String> htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.smgDto.getSmgText() + this.smgDto.getSmgFooter());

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
				intTotalLoop = this.sendMgControlExpDao.selSendTargetNoWaitCareerCount(this.pCompanyCd, this.pSmgNo);
			} else {
				intTotalLoop = this.sendMgControlExpDao.selSendTargetWaitCareerCount(this.pCompanyCd, this.pSmgNo, this.domainName);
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
			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.smgDto.getSmgTextFormat())) {
				mailNotReplyBody = HmConst.HTML_BR_TAG + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
			} else {
				mailNotReplyBody = HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
			}

			String aesKey = GrAes.createKey(this.hmCommonLogic.getStrParam(null, null, HmConst.LIST_UNSUBSCRIBE_URI_ENCODE_KEY));

			do {

				// 取得した秒数でsleep
				if (intLoopCount > 0) Thread.sleep(intSleepMillis);

				if (GrStr.isBlank(this.domainName)) {
					smcEDtoList = this.sendMgControlExpDao.selSendTargetNoWaitCareer(this.pCompanyCd, this.pSmgNo, 0, intSleepCount);
				} else {
					smcEDtoList = this.sendMgControlExpDao.selSendTargetWaitCareer(this.pCompanyCd, this.pSmgNo, this.domainName, 0, intSleepCount);
				}

				if (smcEDtoList.size() <= 0 || intLoopCount > 10000 ) break;

	       		String sendTo = null;
		        for(SendMgControlExpDto smcEDto : (List<SendMgControlExpDto>) smcEDtoList){

		        	try{
		        		//送信先設定
		        		sendTo = smcEDto.getKyaMailAddress();

		        		//送信情報設定(List-Unsubscribeヘッダー追加)
		        		this.hmMailSender.setSendMailInfoWithListUnsubscribe(
		        				this.smgDto.getSmgTitle(),
		        				this.editBody(this.smgDto, smcEDto, mailNotReplyBody),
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
                    				clog.info("◆" + this.dtaskId + "◆メルマガ送信のリトライに成功【子スレッド：" + this.domainName + 	"】[配信メルマガ番号=" + this.pSmgNo + ", 顧客メルアド=" + smcEDto.getKyaMailAddress() + "]");
                    			}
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

                			clog.error("◆" + this.dtaskId + "◆メルマガ送信のリトライに失敗【子スレッド：" + this.domainName + 	"】[配信メルマガ番号=" + this.pSmgNo + ", 顧客メルアド=" + smcEDto.getKyaMailAddress() + "]");
                			throw sendException;
                		}

		        		hmma00590DTask.addTotalSendEndCnt(this.domainName);
		        		this.wSendEndCnt += 1;
			        	//配信メルマガ送信管理TBLレコードの送信ステータスを「送信済み」に設定
		        		this.updSmcSendStatus(smcEDto, HmConst.SMC_SEND_STATUS_FIN, this.hmMailSender.getMessageId());

		        		sendTo = null;

	        			//待ちドメインがなければ待機処理は無し
	        			if (!GrStr.isBlank(this.domainName)) {
	    	        		//設定された期間待機
	    	        		Thread.sleep(new Long(pause));
	        			}

		        	}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("◆" + this.dtaskId + "◆[run]送信処理で例外発生【子スレッド：" + this.domainName + 	"】[配信メルマガ番号=" + this.pSmgNo + ", 顧客メルアド=" + smcEDto.getKyaMailAddress() + "]");
						hmma00590DTask.setSendErrFlg(this.domainName);
		        		hmma00590DTask.addTotalSendErrCnt(this.domainName);

	            		//メールアドレスごとにメール配信エラー回数を更新
	            		kokyakuDao.updateErrCount(this.pCompanyCd, smcEDto.getKyaMailAddress());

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
	        				kokyakuDao.updateMailFlg(this.pCompanyCd, kDto.getKokyakuCd());
	        			}
	        			kDto = null;

		        		//配信メルマガ送信管理TBLレコードの送信ステータスを「送信エラー」に設定
		        		this.updSmcSendStatus(smcEDto, HmConst.SMC_SEND_STATUS_ERROR, this.hmMailSender.getMessageId());
		        		this.wSendErrCnt += 1;
		        		continue;
		        	} finally {
		        		//配信メルマガ送信管理TBLレコードの処理ステータスをtrueに設定
		        		this.sendMgControlExpDao.updateSmcSendProc(this.pSmgNo, smcEDto.getKokyakuCd(), this.pCompanyCd, true);
		        	}
		        }//送信ループエンド
		        smcEDtoList = null;
		        intLoopCount++;
	        } while (intLoopCount < intTotalLoop);
		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[run]予期しない例外発生【子スレッド：" + this.domainName + 	"】[配信メルマガ番号=" + this.pSmgNo + "]");
			hmma00590DTask.setExceptionFlg(this.domainName);

		}finally{

	        clog.info("◆" + this.dtaskId + "◆[run]【子スレッド：" + this.domainName + 	"】[run]更新OK[送信済み件数:" + this.wSendEndCnt + ",送信エラー件数:" + this.wSendErrCnt + "]");

			// containerで生成したインスタンスを破棄
	    	this.hmMailSender = null;
	    	this.hmCommonLogic = null;
	    	this.hmProp = null;
	    	this.sendMgControlDao = null;
	    	this.kokyakuDao = null;
    		// コネクションプールを閉じる。
    		HmSTaskCommonLogic.closeConnectionPool( container );
    		// コンテナインスタンス破棄
    		this.container.destroy();
    		this.container = null;

    		//スレッドの終了を親に知らせる
    		this.hmma00590DTask.delSync(this.domainName);

    		this.dtaskId = null;
    		this.domainName = null;
    		this.pSmgNo = null;
    		this.smgDto = null;
    		this.smcEDtoList = null;
    		this.hmma00590DTask = null;
    		this.diconPath = null;
    		this.pCompanyCd = null;
		}

	}

	/**
	 * 配信メルマガ送信管理TBLレコードの送信ステータスと送信メールアドレスと送信日時の更新
	 * ※トランザクション
	 */
	public void updSmcSendStatus(final SendMgControlExpDto smcEDto, final String smcSendStatus, final String messageId) {

		this.sendMgControlDao.updateSmcSendStatus(this.pCompanyCd, smcEDto.getSmgNo(), smcEDto.getKokyakuCd(), smcSendStatus, smcEDto.getKyaMailAddress(), messageId, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * BODY編集
	 * 置換、本文とフッターの結合
	 */
	private String editBody(final SendMailMagazineDto smgDto, final SendMgControlExpDto smcEDto, final String mailNotReplyBody)
		throws IOException {

		String outStr = null;

		//本文置換
		String smgTextRep = null;
		if(!GrStr.isBlank(smcEDto.getKyaName())){
			smgTextRep = smgDto.getSmgText().replace( HmConst.MG_REPLACE_NAME, smcEDto.getKyaName() );
		}else{
			//顧客名が登録されていない場合はメールアドレスを設定
			smgTextRep = smgDto.getSmgText().replace( HmConst.MG_REPLACE_NAME, smcEDto.getKyaMailAddress());
		}

		String liveMembersLoginUrl = this.hmCommonLogic.getLiveMembersLoginUrl(smcEDto.getCompanyCd(), smcEDto.getKokyakuCd());
		if(!GrStr.isBlank(liveMembersLoginUrl) && !GrStr.isBlank(smcEDto.getKyaPass())){
			smgTextRep = smgTextRep.replace( HmConst.MG_REPLACE_MLM_URL, liveMembersLoginUrl );
		}else{
			smgTextRep = smgTextRep.replace( HmConst.MG_REPLACE_MLM_URL, "" );
		}

		//2010/001/22 ikemoto メルマガと読者グループの紐付けがなくなったため顧客が登録している
		//読者グループすべての解除リンクを付ける
		//メルマガ解除リンクの有無
		//if (smgDto.isSmgQuitLink()) {
		//購読フォームからの登録者のみ本文にメルマガ解除リンクを付ける
		/*
		List<MailMagazineDto> readGrpList = hmma00590DTask.getMailMagazineDao().getReaderGrpByKokyakuCd(smcEDto.getCompanyCd(), smcEDto.getKokyakuCd());
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.smgDto.getSmgTextFormat())) {
			for(MailMagazineDto mgDto : (List<MailMagazineDto>) readGrpList){
    			String buf = String.format(this.hmCommonLogic.getStrParam(null, null, "mail.magazine.quit.link.html"),
    			mgDto.getMgName(), mgDto.getCompanyCd(), mgDto.getMgNo(), smcEDto.getKokyakuCd(), mgDto.getCompanyCd(), mgDto.getMgNo(), smcEDto.getKokyakuCd());
    			smgTextRep = smgTextRep + HmConst.HTML_BR_TAG + buf + HmConst.HTML_BR_TAG;
			}
		} else {
			for(MailMagazineDto mgDto : (List<MailMagazineDto>) readGrpList){
    			String buf = String.format(this.hmCommonLogic.getStrParam(null, null, "mail.magazine.quit.link.text"),
    			mgDto.getMgName(), mgDto.getCompanyCd(), mgDto.getMgNo(), smcEDto.getKokyakuCd());
    			smgTextRep = smgTextRep + HmConst.NEW_LINE + HmConst.NEW_LINE + buf + HmConst.NEW_LINE;
			}
		}
		*/

		//イーサロン
		if (this.customizeEsalonFlg) {

		//イーサロン以外
		} else {

			//2010/11/05 ikemoto 読者グループに登録されている顧客に解除リンクを付ける（登録フォームからの顧客のみはやめた）
			List<MailMagazineDto> readGrpList = new ArrayList<MailMagazineDto>();
			//個別登録した顧客
			List<MailMagazineDto> individualList = hmma00590DTask.getMailMagazineDao().getIndividualByKokyakuCd(smcEDto.getCompanyCd(), smcEDto.getKokyakuCd());
			if (individualList != null) {
				readGrpList.addAll(individualList);
			}
			//購読登録された顧客
			List<MailMagazineDto> regReadGrpList = hmma00590DTask.getMailMagazineDao().getReaderGrpByKokyakuCd(smcEDto.getCompanyCd(), smcEDto.getKokyakuCd());
			if (regReadGrpList != null) {
				//個別登録されていないもののみ追加する
				for (MailMagazineDto regReadGrp : regReadGrpList) {
					boolean hitFlg = false;
					for (MailMagazineDto readGrp : readGrpList) {
						if (readGrp.getMgNo().equals(regReadGrp.getMgNo())) {
							hitFlg = true;
							break;
						}
					}
					if (!hitFlg) {
						readGrpList.add(regReadGrp);
					}
				}
			}

			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.smgDto.getSmgTextFormat())) {
				for(MailMagazineDto mgDto : (List<MailMagazineDto>) readGrpList){
					String buf = String.format(this.mailMagazineQuitLinkHtml,
					mgDto.getMgName(), mgDto.getCompanyCd(), mgDto.getMgNo(), smcEDto.getKokyakuCd(), mgDto.getCompanyCd(), mgDto.getMgNo(), smcEDto.getKokyakuCd());
					smgTextRep = smgTextRep + HmConst.HTML_BR_TAG + buf + HmConst.HTML_BR_TAG;
				}
			} else {
				for(MailMagazineDto mgDto : (List<MailMagazineDto>) readGrpList){
					String buf = String.format(this.mailMagazineQuitLinkText,
					mgDto.getMgName(), mgDto.getCompanyCd(), mgDto.getMgNo(), smcEDto.getKokyakuCd());
					smgTextRep = smgTextRep + HmConst.NEW_LINE + HmConst.NEW_LINE + buf + HmConst.NEW_LINE;
				}
			}
			readGrpList = null;
		}

		//}

		if(null != smgDto.getSmgFooter()){
			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.smgDto.getSmgTextFormat())) {
				outStr = smgTextRep + HmConst.HTML_BR_TAG + this.smgDto.getSmgFooter();
			} else {
				outStr = smgTextRep + HmConst.NEW_LINE + this.smgDto.getSmgFooter();
			}
		}else{
			outStr = smgTextRep;
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.smgDto.getSmgTextFormat())) {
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
        clog.error("◆" + this.dtaskId + "◆【子スレッド：" + this.domainName + 	"】#################");
        clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }


}
