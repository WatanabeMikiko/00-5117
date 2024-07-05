package jp.co.groony.hm.batch.dynamic.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTaskCommonLogic;
import jp.co.groony.hm.dao.AfterFollowMailSendDao;
import jp.co.groony.hm.dto.AfterFollowMailDto;
import jp.co.groony.hm.dto.AfterFollowMailSendDto;
import jp.co.groony.hm.dto.ListUnsubscribeParameterDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrAes;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.framework.container.S2Container;
import org.seasar.framework.container.factory.S2ContainerFactory;


/**
 * アフターフォローメール送信タスク（子スレッド）
 *
 * @author kakuta
*/
public class Hmma02253DTask implements Runnable{

	/**
	 * S2コンテナ(Singleton) ※DI可能なため実はいらなかった
	 */
	private S2Container container;
	/**
	 * diconパス　※ダイナミックタスクコントローラから設定される
	 */
	private String diconPath;

	//子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma02253DTask.class);

	//アフターフォローメール番号（パラメータ）
	private Integer pAfmNo;

	//会社コード（パラメータ）
	private Integer pCompanyCd;

	//アフターフォローメールDTO
	private AfterFollowMailDto afmDto;

	//対象ドメイン名
	private String domainName;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	private HmMailSender hmMailSender;

	//アフターフォローメール送信リスト
	private List<AfterFollowMailSendDto> afmsList;

	//カウンタ
	private int wSendEndCnt = 0;		//正常送信件数（ワーク）
	private int wSendErrCnt = 0;		//送信エラー件数（ワーク）

	/**
	 * ダイナミックタスクID
	 */
	private Integer dtaskId;

	/**
	 * 呼び出し元親クラス
	 */
	private Hmma02252DTask hmma02252DTask;

	/**
	 * Hmサブシステム共通ロジック
	 */
	private transient HmCommonLogic hmCommonLogic;

	/**
	 * プロパティファイルクラス
	 */
	private transient HmProp hmProp;

	/**
	 * アフターフォローメール配信リストDAO(S2コンポーネント)
	 */
	private AfterFollowMailSendDao afterFollowMailSendDao;

	/**
	 * コンストラクタ
	 * ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 　引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param dtaskId
	 * @param domainName
	 * @param pAfmNo
	 * @param afmDto
	 * @param hmma02252DTask
	 * @param diconPath
	 * @param pCompanyCd
	 */
	public Hmma02253DTask(Integer dtaskId, String domainName, Integer pAfmNo, AfterFollowMailDto afmDto,
			Hmma02252DTask hmma02252DTask, String diconPath, Integer pCompanyCd) {


		this.dtaskId = dtaskId;
		this.domainName = domainName;
		this.pAfmNo = pAfmNo;
		this.afmDto = afmDto;
		this.hmma02252DTask = hmma02252DTask;
		this.diconPath = diconPath;
		this.pCompanyCd = pCompanyCd;

		//スレッドの追加を親に知らせる
		this.hmma02252DTask.addSync(this.domainName);

		container = S2ContainerFactory.create(this.diconPath);

		this.hmMailSender = (HmMailSender)container.getComponent("hmMailSender");
		this.hmCommonLogic = (HmCommonLogic)container.getComponent("hmCommonLogic");
		this.hmProp = (HmProp)container.getComponent("hmProp");
		this.afterFollowMailSendDao = (AfterFollowMailSendDao)container.getComponent("AfterFollowMailSendDao");

		//本システムのSMTPサーバ情報を設定
		if (HmConst.AFM_FORMAT_TEXT.equals(this.afmDto.getAfmTextFormat())) {

			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();
		} else {
			//HTMLメール
			this.hmMailSender.setSmtpSvrInfo(
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.address"),	// SMTPサーバアドレス
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.id"),			// サーバ認証ID
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.pass"),		// サーバ認証パスワード
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "mail.encode"),		// 文字エンコード
				this.hmCommonLogic.getStrParam(null, null, "smtp.auth"),					// 認証必要の有無
				"false",																	// デバッグの有無
				HmConst.CONTENT_TYPE_HTML, this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.port"), true);
		}


	}

	/**
	 * アフターフォローメール送信タスク処理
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
			if(this.afmDto.isAfmFileFlag()){
				HmProp hmProp = new HmProp();
				attachFile =
					hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					this.afmDto.getCompanyCd() + File.separator +
					HmConst.AFM_FOLDER_NAME + File.separator +
					this.pAfmNo.toString() + File.separator +
					HmConst.AFM_IMGTEMP_FOLDER_NAME;

				// ファイル名
				String fileName = "";
				attachFileList = new ArrayList<String>();

				List<File> dList = GrFile.getFileListSortByTime( attachFile, false );
				for(File mgDir : (List<File>) dList){
					//フォルダ内のファイルを取得
					List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
					for(File mgFile : (List<File>) fList){
						fileName = mgFile.getName();
						if (!"tmuninst.ini".equals(fileName)) {
							attachFileList.add(attachFile + File.separator + mgDir.getName() + File.separator + fileName);
						}
					}
				}
			}

			//HTML内のファイルパスを取得
			List<String> htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.afmDto.getAfmText() + this.afmDto.getAfmSign());

			//////////////////////////////////////////////////////////////
			// 送信ループ
			//////////////////////////////////////////////////////////////
		   	String pause = "0";
			//待ちドメインがなければ待機処理は無し
			if (!GrStr.isBlank(this.domainName)) {
				pause = this.hmCommonLogic.getItemName(HmConst.HCD_MAIL_WAIT_SEC, this.domainName);
			}

			// 何秒待つかを取得
			Integer intSleepMillis = this.hmCommonLogic.getIntegerParam( null, null, "afm.sendsleep.millis" );
			// 何件毎にsleepしレコードを取得するかを取得
			Integer intSleepCount = this.hmCommonLogic.getIntegerParam( null, null, "afm.sendsleep.count" );
			// 処理カウント
			Integer intLoopCount = 0;
			// ループ回数
			Integer intTotalLoop = 0;

			if (GrStr.isBlank(domainName)) {
				intTotalLoop = this.afterFollowMailSendDao.selSendTargetNoWaitCareerCount(this.pCompanyCd, this.pAfmNo);
			} else {
				intTotalLoop = this.afterFollowMailSendDao.selSendTargetWaitCareerCount(this.pCompanyCd, this.pAfmNo, domainName);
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
			if (HmConst.AFM_FORMAT_HTML.equals(this.afmDto.getAfmTextFormat())) {
				mailNotReplyBody = HmConst.HTML_BR_TAG + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
			} else {
				mailNotReplyBody = HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
			}

			String aesKey = GrAes.createKey(this.hmCommonLogic.getStrParam(null, null, HmConst.LIST_UNSUBSCRIBE_URI_ENCODE_KEY));

			do {

				// 取得した秒数でsleep
				if (intLoopCount > 0) Thread.sleep(intSleepMillis);

				if (GrStr.isBlank(domainName)) {
					afmsList = this.afterFollowMailSendDao.selSendTargetNoWaitCareer(this.pCompanyCd, this.pAfmNo, 0, intSleepCount);
				} else {
					afmsList = this.afterFollowMailSendDao.selSendTargetWaitCareer(this.pCompanyCd, this.pAfmNo, domainName, 0, intSleepCount);
				}

				if (afmsList.size() <= 0 || intLoopCount > 10000 ) break;

		   		String sendTo = null;
				for(AfterFollowMailSendDto afmsDto : (List<AfterFollowMailSendDto>) afmsList){

					try{
						//送信先設定
						sendTo = afmsDto.getMailAddress();

						//送信情報設定(List-Unsubscribeヘッダー追加)
						this.hmMailSender.setSendMailInfoWithListUnsubscribe(
								this.afmDto.getAfmTitle(),
								this.editBody(this.afmDto, afmsDto, mailNotReplyBody),
								sendTo,
								afmDto.getAfmFromMadd(),
								afmDto.getAfmFromName(),
								attachFileList, htmlImgFileList,
								errMailReciverAddress,
								afmsDto.getCompanyCd(), afmsDto.getKokyakuCd(), HmConst.LIST_UNSUBSCRIBE_MAILTYPE_AF, aesKey);

						//送信命令
						this.hmMailSender.send();

						hmma02252DTask.addTotalSendEndCnt(this.domainName);
						this.wSendEndCnt += 1;
						//配信メルマガ送信管理TBLレコードの送信ステータスを「送信済み」に設定
						this.updSmcSendStatus(afmsDto, HmConst.AFMS_SEND_STATUS_FIN, this.hmMailSender.getMessageId());

						sendTo = null;

						//待ちドメインがなければ待機処理は無し
						if (!GrStr.isBlank(this.domainName)) {
							//設定された期間待機
							Thread.sleep(new Long(pause));
						}

					}catch(Exception e){
						this.exceptionPrint(e);
						clog.error("◆" + this.dtaskId + "◆[run]送信処理で例外発生【子スレッド：" + this.domainName + 	"】" +
								"[アフターフォローメール番号=" + this.pAfmNo + ", 顧客メルアド=" + afmsDto.getMailAddress() + "]");
						hmma02252DTask.setSendErrFlg(this.domainName);
						hmma02252DTask.addTotalSendErrCnt(this.domainName);

						//アフターフォローメール送信ステータスを「送信エラー」に設定
						this.updSmcSendStatus(afmsDto, HmConst.AFMS_SEND_STATUS_ERROR, this.hmMailSender.getMessageId());
						this.wSendErrCnt += 1;
						continue;
					} finally {
						//アフターフォローメール送信処理フラグをtrueに設定
						this.afterFollowMailSendDao.updateSendProc(this.pAfmNo, afmsDto.getKokyakuCd(), this.pCompanyCd, true);
					}
				}//送信ループエンド
				afmsList = null;
				intLoopCount++;
			} while (intLoopCount < intTotalLoop);
		}catch(Exception e){
			this.exceptionPrint(e);
			clog.error("◆" + this.dtaskId + "◆[run]予期しない例外発生【子スレッド：" + this.domainName + 	"】[配信メルマガ番号=" + this.pAfmNo + "]");
			hmma02252DTask.setExceptionFlg(this.domainName);

		}finally{

			clog.info("◆" + this.dtaskId + "◆[run]【子スレッド：" + this.domainName + 	"】[run]更新OK[送信済み件数:" + this.wSendEndCnt + ",送信エラー件数:" + this.wSendErrCnt + "]");

			// containerで生成したインスタンスを破棄
			this.hmMailSender = null;
			this.hmCommonLogic = null;
			this.hmProp = null;
			this.afterFollowMailSendDao = null;

			// コネクションプールを閉じる。
			HmSTaskCommonLogic.closeConnectionPool( container );

			// コンテナインスタンス破棄
			this.container.destroy();
			this.container = null;

			//スレッドの終了を親に知らせる
			this.hmma02252DTask.delSync(this.domainName);

			this.dtaskId = null;
			this.domainName = null;
			this.pAfmNo = null;
			this.afmDto = null;
			this.afmsList = null;
			this.hmma02252DTask = null;
			this.diconPath = null;
			this.pCompanyCd = null;
		}

	}

	/**
	 * 配信メルマガ送信管理TBLレコードの送信ステータスと送信メールアドレスと送信日時の更新
	 * @param afmsDto
	 * @param sendStatus
	 * @param messageId
	 * ※トランザクション
	 */
	public void updSmcSendStatus(final AfterFollowMailSendDto afmsDto, final String sendStatus, final String messageId) {

		this.afterFollowMailSendDao.updateSendStatus(
				this.pCompanyCd, afmsDto.getAfmNo(), afmsDto.getKokyakuCd(),
				sendStatus, messageId, HmConst.BATCH_SYSTEM_USERID);

		return;
	}

	/**
	 * BODY編集
	 * @param afmDto
	 * @param afmsDto
	 * 置換、本文とフッターの結合
	 */
	private String editBody(final AfterFollowMailDto afmDto, final AfterFollowMailSendDto afmsDto, final String mailNotReplyBody)
		throws IOException {

		String outStr = null;

		//本文置換
		String smgTextRep = null;
		if(!GrStr.isBlank(afmsDto.getKyaName())){
			smgTextRep = afmDto.getAfmText().replace( HmConst.AFM_REPLACE_NAME, afmsDto.getKyaName() );
		}else{
			//顧客名が登録されていない場合はメールアドレスを設定
			smgTextRep = afmDto.getAfmText().replace( HmConst.AFM_REPLACE_NAME, afmsDto.getMailAddress());
		}

		String liveMembersLoginUrl = this.hmCommonLogic.getLiveMembersLoginUrl(afmsDto.getCompanyCd(), afmsDto.getKokyakuCd());
		if(!GrStr.isBlank(liveMembersLoginUrl) && !GrStr.isBlank(afmsDto.getKyaPass())){
			smgTextRep = smgTextRep.replace( HmConst.AFM_REPLACE_MLM_URL, liveMembersLoginUrl );
		}else{
			smgTextRep = smgTextRep.replace( HmConst.AFM_REPLACE_MLM_URL, "" );
		}

		if(null != afmDto.getAfmSign()){
			if (HmConst.AFM_FORMAT_HTML.equals(this.afmDto.getAfmTextFormat())) {
				outStr = smgTextRep + HmConst.HTML_BR_TAG + this.afmDto.getAfmSign();
			} else {
				outStr = smgTextRep + HmConst.NEW_LINE + this.afmDto.getAfmSign();
			}
		}else{
			outStr = smgTextRep;
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.AFM_FORMAT_HTML.equals(this.afmDto.getAfmTextFormat())) {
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
