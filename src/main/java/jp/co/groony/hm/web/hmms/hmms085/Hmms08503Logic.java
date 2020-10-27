package jp.co.groony.hm.web.hmms.hmms085;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersアプリ用 パスワードリマインダ ロジック
 *
 * @author ikemoto
 */
public class Hmms08503Logic extends Hmms085Logic {

	public static final String RETURN_CD = "returnCd";
	public static final String OF_NAME = "ofName";
	public static final String OF_K_NAME = "ofKname";
	public static final String OF_TEL = "ofTel";

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
//	/**
//	 * 顧客マスタDao
//	 */
//	public KokyakuDao kokyakuDao;

	/**
	 * 会社マスタDao
	 */
	public CompanyDao companyDao;

	/**
	 * 店舗マスタDao
	 */
	public OfficeDao officeDao;

	/**
	 * 予約ページ設定Dao
	 */
	public transient ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public transient HmMailSender hmMailSender;
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * パスワードリマインダ
	 *
	 * @param kokyakuCd
	 * @param officeCd
	 * @return
	 */
	public String reminde(Integer kokyakuCd, Integer officeCd){

		HashMap<String, Object> map = new HashMap<String, Object>();

		//顧客
		KokyakuDto kokyakuDto = this.kokyakuDao.selectMailaddressByKokyakuCd(kokyakuCd);

		//顧客無し
		if (kokyakuDto == null ) {
			map.put(RETURN_CD, "2");

		//パスワード無し
		} else if (GrStr.isBlank(kokyakuDto.getKyaPass())) {
			map.put(RETURN_CD, "2");

		} else {

			//店舗
			OfficeDto officeDto = null;
			if (officeCd != null) {
				officeDto = this.officeDao.selectByofficeCd(officeCd);
			} else {
				//マイ店舗から取得
				if (kokyakuDto.getKyaMyTenpo() != null) {
					officeDto = this.officeDao.selectByofficeCd(kokyakuDto.getKyaMyTenpo());
				}
			}

			//メールアドレス無し
			if (GrStr.isBlank(kokyakuDto.getKyaMailAddress())) {

				map.put(RETURN_CD, "2");
				//店舗有り
				if (officeDto != null) {
					map.put(OF_NAME, officeDto.getOfName());
					map.put(OF_K_NAME, officeDto.getOfKname());
					if (!GrStr.isBlank(officeDto.getOfTel1())) {
						map.put(OF_TEL, officeDto.getOfTel1().replaceAll("-", ""));
					} else {
						map.put(OF_TEL, "");
					}
				}
			} else {

				//パスワードメール送信
				this.sendMail(kokyakuDto.getCompanyCd(), officeDto, kokyakuDto.getKyaMailAddress(), kokyakuDto.getKyaName(), kokyakuDto.getKyaPass());

    			map.put(RETURN_CD, "1");
			}
		}

		return JSON.encode( map );
	}

	/**
	 * パスワードメール(Live Members パスワードについてメール)送信
	 *
	 * @param companyCd
	 * @param officeDto
	 * @param toMailAddress
	 */
	public void sendMail(Integer companyCd, OfficeDto officeDto, String toMailAddress, String kyaName, String kyaPass) {

		ReservationTextManagementDto reservationTextManagementDto = null;
		if (officeDto != null) {
			reservationTextManagementDto = this.reservationTextManagementDao.selectById(companyCd, officeDto.getOfficeCd());
		}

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
		} else {
			//body = body.replace("{ofName}", "");
			body = body.replace("{ofTel1}", "");
			body = body.replace("{ofAddName}", "");
			body = body.replace("{ofAddress1}", "");
			body = body.replace("{ofAddress2}", "");
			body = body.replace("{ofAddress3}", "");
		}

		body = body.replace("{kyaName}", GrStr.nullChanged(kyaName, ""));
		body = body.replace("{password}", GrStr.nullChanged(kyaPass, ""));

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


}
