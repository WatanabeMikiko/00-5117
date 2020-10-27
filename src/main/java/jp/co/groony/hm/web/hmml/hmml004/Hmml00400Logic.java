/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * パスワード送信画面 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml004;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * PC用会員ページ － パスワード送信画面 ロジック
 *
 * @author abe
 *
 */
public class Hmml00400Logic extends HmmlLogic {


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public transient HmMailSender hmMailSender;

	/**
	 * 会社 Dao
	 */
	public transient CompanyDao companyDao;

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 会員向け会社名 取得
	 *
	 * @param 会社コード
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	protected  String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

	/**
	 * パスワードメール(Live Members パスワードについてメール)送信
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

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(companyCd, officeCd);

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		String ofName = "";
		coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(companyCd), "");
		if (officeDto != null) {
			ofName = GrStr.nullChanged(officeDto.getOfName(), "");
		}

		shopName = ofName;
		switch (mailTenpoNameKbn) {
		//店舗名のみ
		case 1:
			break;
		//会社名 店舗名
		case 2:
			shopName = coKaiinSyaMei + " " + ofName;
			break;
		//会社名のみ
		case 3:
			shopName = coKaiinSyaMei;
			break;
		}

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmml00400.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmml00400.mail.body");
		/*
		CompanyDto companyDto = this.companyDao.selectById(companyCd);
		if (companyDto != null) {
			body = body.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
		}
		*/
		body = body.replace("{shopName}", shopName);

		if (officeDto != null) {
			//body = body.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			body = body.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			body = body.replace("{ofAddName}", GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			body = body.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			body = body.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			body = body.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}
		body = body.replace("{kyaName}", GrStr.nullChanged(kyaDto.getKyaName(), ""));
		body = body.replace("{password}", GrStr.nullChanged(kyaDto.getKyaPass(), ""));

		// 本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");

		// 送信者表示名
		String fromName = shopName;

		// 送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(toMailAddress);

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);
		// 送信
		this.hmMailSender.sendSimpleMail();


	}

}
