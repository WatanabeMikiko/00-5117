/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約ログイン ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyLmSettingDao;
import jp.co.groony.hm.dao.TemporaryReservationDao;
import jp.co.groony.hm.dao.TemporaryReservationDetailsDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.TemporaryReservationDetailsDto;
import jp.co.groony.hm.dto.TemporaryReservationDto;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 予約ログイン ロジック
 *
 * @author abe
 *
 */
public class Hmml01030Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 一時会員用予約 Dao
	 */
	public transient TemporaryReservationDao tempReservDao;

	/**
	 * 一時会員用予約詳細 Dao
	 */
	public transient TemporaryReservationDetailsDao tempReservDetailDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * LiveMembers設定(会社単位) Dao
	 */
	public CompanyLmSettingDao companyLmSettingDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 顧客マスタの該当データ（携帯版会員登録データ）削除
	 * @param 顧客マスタ
	 */
	public void deleteMobileKokyakuData(KokyakuLoginDto kyaDto) {

		this.kokyakuLoginDao.delete(kyaDto);
	}

	/**
	 * 会員登録 URL をメール送信
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 送信先メールアドレス
	 * @param 一時会員予約番号
	 * @retrun boolean
	 */
	protected boolean sendKaiinMail(Integer companyCd, Integer officeCd, String kyaMailAddress, Integer tempResrvNo) {

		// メール送信

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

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
		if (companyDto != null) {
			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(companyDto), "");
		}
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


		// 一時会員予約番号 暗号化
		String srcString = tempResrvNo.toString();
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
			registUrlStr = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "lreg?p1=" + encodeStr;
		} catch(Exception e) {
			FacesMessageUtil.addInfoMessage("Eapp0001");
			return false;
		}

		// SMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信先
		String toAddress = kyaMailAddress;

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmml01030.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmml01030.mail.body");

		/*
		if (null != companyDto) {
			body = body.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
		}
		*/
		body = body.replace("{shopName}", shopName);

		if (null != officeDto) {
			//body = body.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			body = body.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			body = body.replace("{ofAddName}", GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			body = body.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			body = body.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			body = body.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}
		body = body.replace("{registUrl}", GrStr.nullChanged(registUrlStr, ""));

		// 送信者アドレス
		String fromAddress = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス

		// 送信者表示名
		String fromName = shopName;

		// 送信先
		List<String> toAddressList = new ArrayList<String>();
		toAddressList.add(toAddress);

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, toAddressList, fromAddress, fromName, null, null, null);

		// 送信
		this.hmMailSender.sendSimpleMail();

		return true;
	}


	/**
	 * 予約一時保存・会員登録メール(Live Members登録手続きのご案内メール)送信
	 *
	 * @param page            Hmml01003Page
	 * @retrun boolean
	 */
	public boolean tempRegistReservation(Hmml01030Page page) {

		TemporaryReservationDto tempReservDto = new TemporaryReservationDto();

		// 一時予約登録
		Integer tempReservNo = tempReservDao.getNextvalTemporaryNoSeq();	// 一時会員予約番号シーケンス取得

		// 一時会員予約番号
		tempReservDto.setTemporaryNo(tempReservNo);
		// 一時会員区分(新規：0)
		tempReservDto.setTemporaryKbn("0");
		// 会社コード
		tempReservDto.setCompanyCd(page.sCompanyCd);
		// オフィスコード
		tempReservDto.setOfficeCd(page.sOfficeCd);
		// 会員メールアドレス
		tempReservDto.setKyaMailAddress(page.kyaMailAddress);
		// 予約年月日
		tempReservDto.setReservationDate(page.reservationDate);
		// 開始時間
		tempReservDto.setReservationStartTime(page.reservationStartTime);
		// 終了時間
		tempReservDto.setReservationEndTime(page.reservationEndTime);
		// 作業時間
		tempReservDto.setReservationWorkTime(GrDate.calendarToTimestamp(page.serviceTotalTime));
		// 担当者ID
		tempReservDto.setTantouId(page.tantouId);
		// 担当者名
		tempReservDto.setTantouName(page.tantouName);
		// 登録ユーザ
		tempReservDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
		// 登録日付
		tempReservDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		tempReservDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		// 更新日付
		tempReservDto.setTimestamp(GrDate.getSysTimestamp());

		tempReservDao.insert(tempReservDto);	// INSERT

		// 一時予約明細 登録
		for (RsvGoodsGroupDto rsvGdsGroupDto : page.rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (rsvGdsDto.getGoodsCheck() != null && rsvGdsDto.getGoodsCheck().booleanValue()) {
					TemporaryReservationDetailsDto tempReservDetailDto = new TemporaryReservationDetailsDto();

					int tempReservDetailNo = tempReservDetailDao.getNextvalTemporaryDetailsNoSeq();	// 一時会員予約明細番号シーケンス取得

					// 一時会員予約番号
					tempReservDetailDto.setTemporaryNo(tempReservNo);
					// 一時会員予約明細番号
					tempReservDetailDto.setTemporaryDetailsNo(tempReservDetailNo);
					// 会社コード
					tempReservDetailDto.setCompanyCd(page.sCompanyCd);
					// 商品グループ
					tempReservDetailDto.setGoodsGroup(null);
					// 商品グループ名
					tempReservDetailDto.setGoodsGroupName(null);
					// 商品ID
					tempReservDetailDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品名
					tempReservDetailDto.setGoodsName(rsvGdsDto.getGoodsName());
					// 登録ユーザ
					tempReservDetailDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
					// 登録日付
					tempReservDetailDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					tempReservDetailDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					// 更新日付
					tempReservDetailDto.setTimestamp(GrDate.getSysTimestamp());

					tempReservDetailDao.insert(tempReservDetailDto);	// INSERT

				}
			}
		}

		// 会員登録URLメール送信
		return sendKaiinMail(page.sCompanyCd, page.sOfficeCd, page.kyaNewMailAddress, tempReservNo);
	}

	/**
	 * 携帯会員登録 URL をメール(携帯版Live Members登録のご案内メール)送信
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param メールアドレス
	 * @param 会員番号
	 * @retrun boolean
	 */
	protected boolean sendKaiinRegistMail(Integer companyCd, Integer officeCd, String kyaMailAddress, String kaiinNo) {
		// 携帯用会員登録 URL を生成しメール送信する
		String b64CompanyCd;
		String b64OfficeCd;
		String b64KaiinNo;
		try {
			String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));

			String lineSeparator = System.getProperty("line.separator");

			// 会社コード 暗号化
			String companyCdStr = companyCd.toString();
			byte[] cryptCompanyCd = GrDes.encrypt(companyCdStr.getBytes(), key);
			b64CompanyCd = GrBase64.encryptBASE64(cryptCompanyCd);
			b64CompanyCd = b64CompanyCd.replace(lineSeparator, "");
			b64CompanyCd = URLEncoder.encode(b64CompanyCd, "utf-8");

			// オフィスコード 暗号化
			String officeCdStr = officeCd.toString();
			byte[] cryptOfficeCd = GrDes.encrypt(officeCdStr.getBytes(), key);
			b64OfficeCd = GrBase64.encryptBASE64(cryptOfficeCd);
			b64OfficeCd = b64OfficeCd.replace(lineSeparator, "");
			b64OfficeCd = URLEncoder.encode(b64OfficeCd, "utf-8");

			// 会員番号 暗号化
			byte[] cryptkaiinNo = GrDes.encrypt(kaiinNo.getBytes(), key);
			b64KaiinNo = GrBase64.encryptBASE64(cryptkaiinNo);
			b64KaiinNo = b64KaiinNo.replace(lineSeparator, "");
			b64KaiinNo = URLEncoder.encode(b64KaiinNo, "utf-8");

		} catch(Exception e) {
			return false;
		}

		String kaiinUrl;
		try {
			kaiinUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "reg2?p1=" + b64CompanyCd + "&p2=" + b64OfficeCd + "&p3=" + b64KaiinNo;
		} catch (IOException e) {
			return false;
		}

		// メール送信
		CompanyDto companyDto = this.companyDao.selectById(companyCd);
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
		if (companyDto != null) {
			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(companyDto), "");
		}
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

		// SMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信先
		String toAddress = kyaMailAddress;

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmml01030.mail.hmmk.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmml01030.mail.hmmk.body");

		/*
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
		body = body.replace("{kloginUrl}", GrStr.nullChanged(kaiinUrl, ""));

		// 送信者アドレス
		String fromAddress = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス

		// 送信者表示名
		String fromName = shopName;

		// 送信先
		List<String> toAddressList = new ArrayList<String>();
		toAddressList.add(toAddress);

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, toAddressList, fromAddress, fromName, null, null, null);

		// 送信
		this.hmMailSender.sendSimpleMail();

		return true;
	}

	/**
	 * 携帯版会員登録データを作成し メール(携帯版Live Members登録のご案内メール)送信
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param メールアドレス
	 * @retrun boolean
	 */
	public boolean kaiinRegist(Integer companyCd, Integer officeCd, String kyaMailAddress) {
		//
		// 会員番号を生成
		String kaiinNo = officeCd.toString() + "-0-" +  this.kokyakuDao.getNextvalKyaKaiinNoSeq();

		// 顧客マスタ(kokyaku)登録
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(companyCd);					// 会社コード
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);		// 顧客区分
		kokyakuDto.setKyaKaiinNo(kaiinNo);					// 会員番号
		kokyakuDto.setMgFlg(false);							// メルマガ購読フラグ
		kokyakuDto.setAfmailFlg(false);						// アフターフォローメール購読フラグ
		kokyakuDto.setNlmailFlg(false);						// ニュースレター購読フラグ
		kokyakuDto.setEnqFlg(false);						// アンケート対象フラグ
		kokyakuDto.setKyaMailAddress(kyaMailAddress);		// メールアドレス
		kokyakuDto.setMakKbn(HmConst.MAK_KBN_MB);			// メールアドレス区分(モバイル)
		kokyakuDto.setRegUser(HmConst.WEB_SYSTEM_USERID);	// 登録ユーザ
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());	// 登録日付
		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);	// 更新ユーザ
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());	// 更新日付
		kokyakuDto.setKyaBsyoDmFlg(false);					// 部署DM
		kokyakuDto.setKyaYakusyokuDmFlg(false);				// 役職DM
		kokyakuDto.setKyaKinmuSakiDmFlg(false);				// 勤務先DM
		kokyakuDto.setKyaMyTenpo(officeCd);					// マイ店舗
		kokyakuDto.setKyaKaiinFirstLoginFlg(false);			// 会員ページ初回ログインフラグ
		kokyakuDto.setRegKbn(HmConst.REG_KBN_LMPC);			// 登録元サービス（ライブメンバーPCサイト）

		this.kokyakuDao.insert(kokyakuDto);

		try {
			return sendKaiinRegistMail(companyCd, officeCd, kyaMailAddress, kaiinNo);
		} catch(Exception e) {
			return false;
		}
	}

	/**
	 * 作成済み携帯版会員登録データから再度メール(携帯版Live Members登録のご案内メール)を作成し送信
	 *
	 * @param 顧客マスタ
	 * @return boolean
	 */
	public boolean kaiinRetryRegist(KokyakuLoginDto kyaDto) {
		//
		// 会員番号を取得
		String kaiinNo = kyaDto.getKyaKaiinNo();
		// 会社コード
		Integer companyCd = kyaDto.getCompanyCd();
		// マイ店舗 オフィスコード
		Integer officeCd = kyaDto.getKyaMyTenpo();
		// メールアドレス
		String kyaMailAddress = kyaDto.getKyaMailAddress();

		try {
			return sendKaiinRegistMail(companyCd, officeCd, kyaMailAddress, kaiinNo);
		} catch(Exception e) {
			return false;
		}
	}

	/**
	 * 会社コードから会員向け会社名
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	public String getKaiinSyaMei(CompanyDto companyDto) {

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

	/**
	 * 商品IDが入っていない物があるかチェック
	 * @param rsvGoodsGroupDtoItems
	 * @return true:商品IDが入っていない物がある false:商品IDが入っていない物がない
	 */
	public boolean isGoodsIdBlankCheck(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (rsvGdsDto.getGoodsCheck() != null && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if(GrStr.isBlank(rsvGdsDto.getGoodsId())) {
						return true;
					}
				}
			}
		}
		return false;
	}
}
