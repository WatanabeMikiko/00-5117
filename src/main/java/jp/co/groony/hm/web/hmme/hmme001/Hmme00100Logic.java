package jp.co.groony.hm.web.hmme.hmme001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 *  ECサイト － パスワード忘れ ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00100Logic extends HmmeLogic {

	/**
	 * パスワードメール送信
	 *
	 * @param 会社コード
	 * @param 顧客コード
	 */
	public void sendMail(Integer companyCd, Integer officeCd, String toMailAddress) {

		// パスワード取得
		// 会社コード、メールアドレスでユーザ取得
		List<KokyakuLoginDto> kyaList = this.kokyakuLoginDao.selectByCompanyCdMailAddressOrderUpd(companyCd, toMailAddress);

		if(null == kyaList || 0 == kyaList.size()) {
			// メールアドレス未登録
    		throw new SRuntimeException("Eapp5012");
		}

		// 更新日付が最新のデータのみ処理対象とする。（同一メールアドレスが複数存在する場合は最新を対象とする）
		KokyakuLoginDto kyaDto = kyaList.get(0);

		String kyaPass = kyaDto.getKyaPass();

		if(null == kyaPass || 0 == kyaPass.length()) {
			// メールアドレス未登録
			throw new SRuntimeException("Eapp5012");
		}

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmme00100.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmme00100.mail.body");

		if (officeDto != null) {
			body = body.replace("{contact}", GrStr.nullChanged(officeDto.getOfMail(), ""));
		}

		body = body.replace("{name}", GrStr.nullChanged(kyaDto.getKyaName(), ""));
		body = body.replace("{password}", GrStr.nullChanged(kyaDto.getKyaPass(), ""));
		body = body.replace("{shop}", officeDto.getOfName());

		// 本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");

		// 送信者表示名
		String fromName = officeDto.getOfName();

		// 送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(toMailAddress);

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);
		// 送信
        this.sendMail();

	}
}
