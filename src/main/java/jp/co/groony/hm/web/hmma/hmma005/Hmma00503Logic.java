/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.MgTestReciverDao;
import jp.co.groony.hm.dto.MgTestReciverDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * 配信メルマガ詳細画面
 * @author T.Anzawa
 *
 */
public class Hmma00503Logic extends Hmma005Logic {

	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * メルマガテスト配信TBL DAO
	 */
	public MgTestReciverDao mgTestReciverDao;

	/**
	 * メルマガテスト送信
	 * @throws IOException
	 */
	public void sendTestMailMagazine(final Hmma00503Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {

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
		String smgText = page.smgText.replace( HmConst.MG_REPLACE_NAME, "テスト顧客名" );
		smgText = smgText.replace( HmConst.MG_REPLACE_MLM_URL, "LiveMembers 携帯版 ログインURL" );
		if(null != page.smgFooter){
			if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {
				smgText = smgText + HmConst.NEW_LINE + page.smgFooter;
			} else {
				smgText = smgText + HmConst.HTML_BR_TAG + page.smgFooter;
			}
		}

		//添付画像ファイルのパス（配信メルマガ添付画像テンポラリフォルダの画像ファイル）
		List<String> attachFileList = null;
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			String attachFile =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					page.getHansokuUserDto().getCompanyCd() + File.separator +
					HmConst.SMG_FOLDER_NAME + File.separator +
					page.smgNo + File.separator + HmConst.SMG_IMG_FOLDER_NAME;

    		//添付ファイルリスト設定
   			attachFileList = new ArrayList<String>();

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListInDir( attachFile );
			if (dList != null) {
    			for(File mgDir : (List<File>) dList){
    				//フォルダ内のファイルを取得
    				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
    				for(File mgFile : (List<File>) fList){
    					fileName = mgFile.getName();
    					attachFileList.add(attachFile + File.separator + mgDir.getName() + File.separator + fileName);
    				}
    			}
			}
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(page.smgTxtFormat)) {
			smgText = smgText.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		smgText = smgText.replace("<span style=\"font-size: ", "<font size=\"");
    		smgText = smgText.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {
			smgText = smgText + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			smgText = smgText + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.smgTitle, smgText, sendToList, page.mgFromMadd, page.mgFromName, attachFileList, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();

		//送信先アドレスを履歴に保存
		MgTestReciverDto sTestDto = mgTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.sendTestMadd);
		if (sTestDto == null) {
			sTestDto = new MgTestReciverDto();
			sTestDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sTestDto.setMgtrMailAddress(page.sendTestMadd);
			sTestDto.setRegDate(GrDate.getSysTimestamp());
			sTestDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sTestDto.setTimestamp(GrDate.getSysTimestamp());
			sTestDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mgTestReciverDao.insert(sTestDto);
		}

	}


}
