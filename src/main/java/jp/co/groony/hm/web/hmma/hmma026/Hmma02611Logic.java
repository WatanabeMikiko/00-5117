package jp.co.groony.hm.web.hmma.hmma026;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.NewsLetterDao;
import jp.co.groony.hm.dao.NewsLetterSenderDao;
import jp.co.groony.hm.dao.NlTestReciverDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.NewsLetterSenderDto;
import jp.co.groony.hm.dto.NlTestReciverDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

public class Hmma02611Logic extends Hmma026Logic {

	/**
	 * ニュースレターDAO
	 */
	public NewsLetterDao newsLetterDao;

	/**
	 * 送信元履歴TBL DAO
	 */
	public NewsLetterSenderDao newsLetterSenderDao;

	/**
	 * ニュースレターテスト配信TBL DAO
	 */
	public NlTestReciverDao nlTestReciverDao;

	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * INSERTデータのニュースレターテンプレート番号
	 */
	private Integer insNlNo;





	public Integer getInsNlNo() {
		return insNlNo;
	}

	/**
	 * 送信元アドレス保存
	 * @param
	 * @return
	 */
	public void insertNlMailSender(String nlFromMadd, String nlFromName, HansokuUserDto hnDto){
		//送信元アドレスを履歴テーブルに保存する
		//入力項目と一致するデータがなければ登録
		List<NewsLetterSenderDto> senderList = newsLetterSenderDao.selectByAddressAndName(hnDto.getCompanyCd(), nlFromMadd, nlFromName);
		if (senderList == null || senderList.size() == 0) {
			NewsLetterSenderDto senderDto = new NewsLetterSenderDto();
			senderDto.setNlsId(insNlNo);
			senderDto.setCompanyCd(hnDto.getCompanyCd());
			senderDto.setNlsMailAddress(nlFromMadd);
			senderDto.setNlsSenderName(nlFromName);
			senderDto.setRegDate(GrDate.getSysTimestamp());
			senderDto.setRegUser(hnDto.getHaUserId());
			senderDto.setTimestamp(GrDate.getSysTimestamp());
			senderDto.setUpdUser(hnDto.getHaUserId());
			newsLetterSenderDao.insert(senderDto);
		}
	}


	/**
	 * ニュースレターテスト送信
	 * @throws IOException
	 */
	public void sendTestNewsLetter(final Hmma02611Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.nlTextFormat)) {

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

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(page.sendTestMadd);

		//本文にテスト顧客名埋め込み
		String nlText = page.nlText.replace( HmConst.MG_REPLACE_NAME, "テスト顧客名" );
		nlText = nlText.replace( HmConst.MG_REPLACE_MLM_URL, "LiveMembers 携帯版 ログインURL" );
		if(null != page.nlSign){
			if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.nlTextFormat)) {
				nlText = nlText + HmConst.NEW_LINE + page.nlSign;
			} else {
				nlText = nlText + HmConst.HTML_BR_TAG + page.nlSign;
			}
		}

		//添付画像ファイルのパス（ニュースレター添付画像テンポラリフォルダの画像ファイル）
		List<String> attachFileList = null;
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			String attachFile =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.NL_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator +
				page.nlTempDir + File.separator +
				HmConst.NL_IMG_FOLDER_NAME + File.separator;

    		//添付ファイルリスト設定
   			attachFileList = new ArrayList<String>();

			// ファイル名
			String fileName = "";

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

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(page.nlTextFormat)) {
			nlText = nlText.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		nlText = nlText.replace("<span style=\"font-size: ", "<font size=\"");
    		nlText = nlText.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.nlTextFormat)) {
			nlText = nlText + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			nlText = nlText + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.nlTitle, nlText, sendToList, page.nlFromMadd, page.nlFromName, attachFileList, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();


		//送信先アドレスを履歴に保存
		NlTestReciverDto sTestDto = nlTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.sendTestMadd);
		if (sTestDto == null) {
			sTestDto = new NlTestReciverDto();
			sTestDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sTestDto.setNltrMailAddress(page.sendTestMadd);
			sTestDto.setRegDate(GrDate.getSysTimestamp());
			sTestDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sTestDto.setTimestamp(GrDate.getSysTimestamp());
			sTestDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			nlTestReciverDao.insert(sTestDto);
		}
	}

}