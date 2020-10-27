/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.EnqTestReciverDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.SendEnqKokyakuDao;
import jp.co.groony.hm.dao.SendEnqueteDao;
import jp.co.groony.hm.dao.SenqExceptionDao;
import jp.co.groony.hm.dto.EnqTestReciverDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;


/**
 * アンケート－通知メール配信（入力確定）
 * @author T.Anzawa
 *
 */
public class Hmma013116Logic extends Hmma013Logic {

	/**
	 * アンケートTBL DAO
	 */
	public EnqueteDao enqueteDao;
	/**
	 * アンケート通知メール配信TBL DAO
	 */
	public SendEnqueteDao sendEnqueteDao;
	/**
	 * アンケート通知メール配信除外顧客 DAO
	 */
	public SenqExceptionDao senqExceptionDao;
	/**
	 * アンケート通知メール個別指定配信先 DAO
	 */
	public SendEnqKokyakuDao sendEnqKokyakuDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * アンケートテスト配信TBL DAO
	 */
	public EnqTestReciverDao enqTestReciverDao;

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public void sendTestMail(final Hmma013116Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.senqTextFormat)) {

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

		//置換
		String senqText = "";
		if( false == GrStr.isBlank( page.senqText ) ) {
			senqText = page.senqText.replace( HmConst.SENQ_REPLACE_NAME, "テスト顧客名" );
			senqText = senqText.replace( HmConst.SENQ_REPLACE_REPKEY, GrStr.getRandomStr() );
		}
		if(null != page.senqFooter){
			if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.senqTextFormat)) {
				senqText = senqText + HmConst.NEW_LINE + page.senqFooter;
			} else {
				senqText = senqText + HmConst.HTML_BR_TAG + page.senqFooter;
			}
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SENQ_SEND_FORMAT_HTML.equals(page.senqTextFormat)) {
			senqText = senqText.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
			senqText = senqText.replace("<span style=\"font-size: ", "<font size=\"");
			senqText = senqText.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.senqTextFormat)) {
			senqText = senqText + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			senqText = senqText + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.senqSubject, senqText, sendToList, page.senqFromMadd, page.senqFromName, null, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();

		//送信先アドレスを履歴に保存
		EnqTestReciverDto sTestDto = enqTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.sendTestMadd);
		if (sTestDto == null) {
			sTestDto = new EnqTestReciverDto();
			sTestDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sTestDto.setEnqtrMailAddress(page.sendTestMadd);
			sTestDto.setRegDate(GrDate.getSysTimestamp());
			sTestDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sTestDto.setTimestamp(GrDate.getSysTimestamp());
			sTestDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			enqTestReciverDao.insert(sTestDto);
		}
	}
}
