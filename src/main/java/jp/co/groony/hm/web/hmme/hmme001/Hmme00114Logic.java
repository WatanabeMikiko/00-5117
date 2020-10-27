package jp.co.groony.hm.web.hmme.hmme001;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrStr;

/**
 *  ECサイト － ユーザ登録画面 ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00114Logic extends HmmeLogic {

	/**
	 * 会員登録 URL をメール送信
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 送信先メールアドレス
	 * @retrun boolean
	 */
	protected boolean sendKaiinMail(Integer companyCd, Integer officeCd, String kyaMailAddress, String makKbn) {

		// メール送信

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);

		//会社-店舗-メールアドレス 暗号化
		String srcString = companyCd + "-" + officeCd + "-" + makKbn + "-" + kyaMailAddress;
		String encodeStr;
		try {
			// SEEDキー生成
			String seedKey = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
			// 暗号化して Base64 Encode
			String base64Str = GrBase64.encryptBASE64(GrDes.encrypt(srcString.getBytes(), seedKey));
			// URLEncoder
			encodeStr = URLEncoder.encode( base64Str, "utf-8" );
		} catch(Exception e) {
			FacesMessageUtil.addInfoMessage("Eapp0001");
			return false;
		}

		// 会員登録 URL 生成
		String registUrlStr;
		try {
			//registUrlStr = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "ecreg?p1=" + encodeStr;
			registUrlStr = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "ecreg?p1=" + encodeStr;
		} catch(Exception e) {
			FacesMessageUtil.addInfoMessage("Eapp0001");
			return false;
		}

		// SMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信先
		String toAddress = kyaMailAddress;

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmme00114.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmme00114.mail.body");

		if (null != officeDto) {
			body = body.replace(HmConst.EC_MAIL_BODY_LABEL_CONTACT, GrStr.nullChanged(officeDto.getOfMail(), ""));
			body = body.replace(HmConst.EC_MAIL_BODY_LABEL_OFFICE_NAME, GrStr.nullChanged(officeDto.getOfName(), ""));
		}
		body = body.replace("{registUrl}", GrStr.nullChanged(registUrlStr, ""));

		// 送信者アドレス
		String fromAddress = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス

		// 送信者表示名
		String fromName = "";

		if (null != officeDto) {
			fromName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		// 送信先
		List<String> toAddressList = new ArrayList<String>();
		toAddressList.add(toAddress);

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, toAddressList, fromAddress, fromName, null, null, null);

		// 送信
		return this.sendMail();
	}


}
