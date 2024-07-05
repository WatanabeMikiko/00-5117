package jp.co.groony.hm.batch.dynamic.hmma.hmma026;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuExpRfmAnalyzeDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ListUnsubscribeParameterDto;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.RfmGroupDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrAes;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;

/**
 * ニュースレター配信タスク
 *
 * ※HmTaskを継承する。
 * ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author hamada
*/
public class Hmma02692DTask extends Thread{

	/**
	 * S2コンテナ(Singleton) ※DI可能なため実はいらなかった
	 */
	private S2Container container;

	/**
	 * diconパス　※ダイナミックタスクコントローラから設定される
	 */
	private String diconPath;

	//子クラス用のロガー
    private static Logger clog = Logger.getLogger(Hmma02692DTask.class);

    //ニュースレターコード（パラメータ）
    private Integer pnlNo;

    //会社コード（パラメータ）
    private Integer pCompanyCd;

    //配信ニュースレター情報（タスク開始時の情報）
    private NewsLetterDto snlDto;

    //配信対象ドメイン名
    private String domainName;

    //RFMグループ情報（タスク開始時の情報）
    private RfmGroupDto rfgDto;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;

	/**
	 * 顧客マスタ拡張DAO(RFM分析用)
	 */
	private transient KokyakuExpRfmAnalyzeDao kokyakuExpRfmAnalyzeDao;

	private List<KokyakuDto> skoDtoList;

	//カウンタ
	private int wSendEndCnt = 0;		//正常送信件数（ワーク）
	private int wSendErrCnt = 0;		//送信エラー件数（ワーク）

	private Integer dtaskId;
	/**
	 * 呼び出し元親クラス
	 */
	private Hmma02690DTask hmma02690DTask;

	/**
	 * Hmサブシステム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	public HmProp hmProp;

	/**
	 * 顧客テーブルDAO
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param dtaskId
	 * @param domainName
	 * @param pnlNo
	 * @param snlDto
	 * @param rfgDto
	 * @param hmma02690DTask
	 * @param diconPath
	 * @param pCompanyCd
	 */
	public Hmma02692DTask(Integer dtaskId, String domainName, Integer pnlNo, NewsLetterDto snlDto, RfmGroupDto rfgDto,
			Hmma02690DTask hmma02690DTask, String diconPath, Integer pCompanyCd) {

		this.dtaskId = dtaskId;
		this.domainName = domainName;
		this.pnlNo = pnlNo;
		this.snlDto = snlDto;
		this.rfgDto = rfgDto;
//		this.skoDtoList = skoDtoList;
		this.hmma02690DTask = hmma02690DTask;
		this.diconPath = diconPath;
		this.pCompanyCd = pCompanyCd;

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
    	this.kokyakuDao = (KokyakuDao)container.getComponent("KokyakuDao");
    	this.kokyakuExpRfmAnalyzeDao = (KokyakuExpRfmAnalyzeDao)container.getComponent("KokyakuExpRfmAnalyzeDao");

		//本システムのSMTPサーバ情報を設定
		if (HmConst.NL_FORMAT_TEXT.equals(this.snlDto.getNlTextFormat())) {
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
		//スレッドの追加を親に知らせる
		this.hmma02690DTask.addSync(this.domainName);

	}

	/**
	 * ニュースレター配信タスク処理
	 * @return
	 * 　本タスクではtrue（正常終了）のみ
	 * @throws
	 * 　本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 *
	 */
	public void run() {

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
//		String sql = "";

		try{
    		//添付ファイルリスト設定
    		List<String> attachFileList = null;

    		//添付画像ファイルのフルパス（配信メルマガフォルダの画像ファイル）
			String attachFile = null;
    		if(!GrStr.isBlank(this.snlDto.getNlImage())){
				HmProp hmProp = new HmProp();
        		attachFile =
    				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.COMPANY_FOLDER_NAME + File.separator +
        			this.snlDto.getCompanyCd() + File.separator +
        			HmConst.NL_FOLDER_NAME + File.separator +
        			this.pnlNo.toString() + File.separator +
        			HmConst.NL_IMG_FOLDER_NAME;

    			// ファイル名
    			String fileName = "";
    			attachFileList = new ArrayList<String>();

    			//List<File> dList = GrFile.getFileListSortByTime( attachFile, false );
    			List<File> dList = GrFile.getFileListInDir( attachFile );
    			for(File nlDir : (List<File>) dList){
    				//フォルダ内のファイルを取得
    				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + nlDir.getName());
    				for(File nlFile : (List<File>) fList){
    					fileName = nlFile.getName();
    					attachFileList.add(attachFile + File.separator + nlDir.getName() + File.separator + fileName);
    				}
    			}
    		}

			//HTML内のファイルパスを取得
    		List<String> htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.snlDto.getNlText() + this.snlDto.getNlSign());

			//RF値により対象顧客情報取得
			Timestamp rDateFrom = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfgRFrom());
			Timestamp rDateTo = GrDate.addDate(GrDate.getSysTimestamp(), 0-this.rfgDto.getRfgRTo());
			Timestamp fDateTo = GrDate.getSysTimestamp();

    	   	//配信エラーの許容数（この回数を超えた場合はメールを配信しない）
    	   	int limitErrCnt = this.hmCommonLogic.getIntegerParam( null, null, "err.mail.limit.count" );

			// 何秒待つかを取得
			Integer intSleepMillis = this.hmCommonLogic.getIntegerParam( null, null, "nl.sendsleep.millis" );
			// 何件毎にsleepするかを取得
			Integer intSleepCount = this.hmCommonLogic.getIntegerParam( null, null, "nl.sendsleep.count" );
			// 処理カウント
			Integer intLoopCount = 0;
			// ループ回数
			Integer intTotalLoop = 0;

			if (GrStr.isBlank(this.domainName)) {
				intTotalLoop = this.kokyakuExpRfmAnalyzeDao.selSendTargetNoWaitCareerCount(
						this.pCompanyCd, this.snlDto.getTenpoGroupNo(), rDateFrom, rDateTo,
						this.rfgDto.getRfgFFrom(), this.rfgDto.getRfgFTo(), fDateTo);
			} else {
				intTotalLoop = this.kokyakuExpRfmAnalyzeDao.selSendTargetWaitCareerCount(
						this.pCompanyCd, this.snlDto.getTenpoGroupNo(), this.domainName, rDateFrom, rDateTo,
						this.rfgDto.getRfgFFrom(), this.rfgDto.getRfgFTo(), fDateTo);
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
			if (HmConst.SMG_SEND_FORMAT_HTML.equals(this.snlDto.getNlTextFormat())) {
				mailNotReplyBody = HmConst.HTML_BR_TAG + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
			} else {
				mailNotReplyBody = HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
			}

			String aesKey = GrAes.createKey(this.hmCommonLogic.getStrParam(null, null, HmConst.LIST_UNSUBSCRIBE_URI_ENCODE_KEY));

			do {

				// 取得した秒数でsleep
				if (intLoopCount > 0) Thread.sleep(intSleepMillis);

				if (GrStr.isBlank(this.domainName)) {
					this.skoDtoList = this.kokyakuExpRfmAnalyzeDao.selSendTargetNoWaitCareer(
							this.pCompanyCd, this.snlDto.getTenpoGroupNo(), rDateFrom, rDateTo,
							this.rfgDto.getRfgFFrom(), this.rfgDto.getRfgFTo(), fDateTo,
							intLoopCount * intSleepCount, intSleepCount);
				} else {
					this.skoDtoList = this.kokyakuExpRfmAnalyzeDao.selSendTargetWaitCareer(
							this.pCompanyCd, this.snlDto.getTenpoGroupNo(), this.domainName, rDateFrom, rDateTo,
							this.rfgDto.getRfgFFrom(), this.rfgDto.getRfgFTo(), fDateTo,
							intLoopCount * intSleepCount, intSleepCount);
				}

				if (skoDtoList.size() <= 0 || intLoopCount > 10000 ) break;

				String sendTo = null;
				//////////////////////////////////////////////////////////////
				// 送信ループ
				//////////////////////////////////////////////////////////////
				for(KokyakuDto kokyakuDto : (List<KokyakuDto>) this.skoDtoList){

		        	try{
		        		//送信先設定
		        		sendTo = kokyakuDto.getKyaMailAddress();

		        		//送信情報設定(List-Unsubscribeヘッダー追加)
		        		this.hmMailSender.setSendMailInfoWithListUnsubscribe(
		        				this.snlDto.getNlTitle(),
		        				this.editBody(this.snlDto, kokyakuDto, mailNotReplyBody),
		        				sendTo,
		        				snlDto.getNlFromMadd(),
		        				snlDto.getNlFromName(),
		        				attachFileList,
		        				htmlImgFileList,
		        				errMailReciverAddress,
		        				kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd(), HmConst.LIST_UNSUBSCRIBE_MAILTYPE_NL, aesKey);

		        		//送信命令
		        		this.hmMailSender.send();

		        		hmma02690DTask.addTotalSendEndCnt(this.domainName);
		        		this.wSendEndCnt += 1;

		        	}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("◆" + this.dtaskId + "◆[run]送信処理で例外発生【子スレッド：" + this.domainName + 	"】[配信ニュースレター番号=" + this.pnlNo + ", 顧客メルアド=" + kokyakuDto.getKyaMailAddress() + "]");
						hmma02690DTask.setSendErrFlg(this.domainName);
		        		hmma02690DTask.addTotalSendErrCnt(this.domainName);

	            		//メールアドレスごとにメール配信エラー回数を更新
	            		kokyakuDao.updateErrCount(this.pCompanyCd, kokyakuDto.getKyaMailAddress());

	            		KokyakuDto kDto = kokyakuDao.selByMailAddress(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaMailAddress());
	        			//配信エラー回数が許容数を超えている
	        			if (kDto.getKyaMailSendErrorCount() > limitErrCnt) {
	        				kokyakuDao.updateMailFlg(this.pCompanyCd, kDto.getKokyakuCd());
	        			}

		        		this.wSendErrCnt += 1;
		        		continue;
		        	}
		        }//送信ループエンド
				this.skoDtoList = null;
		        intLoopCount++;
	        } while (intLoopCount < intTotalLoop);

		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[run]予期しない例外発生【子スレッド：" + this.domainName + 	"】[配信ニュースレター番号=" + this.pnlNo + "]");
			hmma02690DTask.setExceptionFlg(this.domainName);

		}finally{
			try {
				if (rs != null) {
					rs.close();
				}
    			if (stmt != null) {
    				stmt.close();
    			}
    			if (con != null) {
    				con.close();
    			}
			} catch (SQLException e) {
				this.exceptionPrint(e);
    			clog.error("◆" + this.dtaskId + "◆[run]予期しない例外発生【子スレッド：" + this.domainName + 	"】[配信ニュースレター番号=" + this.pnlNo + "]");
    			hmma02690DTask.setExceptionFlg(this.domainName);
			}

	        clog.info("◆" + this.dtaskId + "◆[run]【子スレッド：" + this.domainName + 	"】[run]更新OK[送信済み件数:" + this.wSendEndCnt + ",送信エラー件数:" + this.wSendErrCnt + "]");

			// containerで生成したインスタンスを破棄
	    	this.hmMailSender = null;
	    	this.hmCommonLogic = null;
	    	this.hmProp = null;
	    	this.kokyakuDao = null;
    		// コネクションプールを閉じる。
    		HmSTaskCommonLogic.closeConnectionPool( this.container );
    		// コンテナインスタンス破棄
    		this.container.destroy();
    		this.container = null;

    		//スレッドの終了を親に知らせる
    		this.hmma02690DTask.delSync(this.domainName);
		}

	}

	/**
	 * BODY編集
	 * 置換、本文とフッターの結合
	 */
	private String editBody(final NewsLetterDto snlDto, final KokyakuDto kokyakuDto, final String mailNotReplyBody)
		throws IOException {

		String outStr = null;

		//本文置換
		String nlTextRep = null;
		if(!GrStr.isBlank(kokyakuDto.getKyaName())){
			nlTextRep = snlDto.getNlText().replace( HmConst.MG_REPLACE_NAME, kokyakuDto.getKyaName() );
		}else{
			//顧客名が登録されていない場合はメールアドレスを設定
			nlTextRep = snlDto.getNlText().replace( HmConst.MG_REPLACE_NAME, kokyakuDto.getKyaMailAddress());
		}

		String liveMembersLoginUrl = this.hmCommonLogic.getLiveMembersLoginUrl(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
		if(!GrStr.isBlank(liveMembersLoginUrl) && !GrStr.isBlank(kokyakuDto.getKyaPass())){
			nlTextRep = nlTextRep.replace( HmConst.MG_REPLACE_MLM_URL, liveMembersLoginUrl );
		}else{
			nlTextRep = nlTextRep.replace( HmConst.MG_REPLACE_MLM_URL, "" );
		}

		if(null != snlDto.getNlSign()){
			if (this.snlDto.getNlTextFormat().equals(HmConst.SMG_SEND_FORMAT_TEXT)) {
				outStr = nlTextRep + HmConst.NEW_LINE + this.snlDto.getNlSign();
			} else {
				outStr = nlTextRep + HmConst.HTML_BR_TAG + this.snlDto.getNlSign();
			}
		}else{
			outStr = nlTextRep;
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (this.snlDto.getNlTextFormat().equals(HmConst.SMG_SEND_FORMAT_HTML)) {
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