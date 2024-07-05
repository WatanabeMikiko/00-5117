/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員情報 表示画面 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanyLmSettingDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.KokyakuSelfRegistrationSettingDao;
import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.KokyakuSelfRegistrationSettingDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.TemporaryReservationDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 会員情報 表示画面 ロジック
 *
 * @author abe
 *
 */
public class Hmml00101Logic extends Hmml001Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 会社 Dao
	 */
	public CompanyDao companyDao;

	/**
	 * オフィス Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 発行クーポン券DAO
	 */
	public PCouponTicketDao pCouponTicketDao;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;

	/**
	 * メール送信クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * LiveMembers設定(会社単位) Dao
	 */
	public CompanyLmSettingDao companyLmSettingDao;

	/**
	 * 顧客セルフ属性登録設定DAO
	 */
	public KokyakuSelfRegistrationSettingDao kokyakuSelfRegistrationSettingDao;

	/**
	 * 顧客 他社レセコン連携DAO
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 顧客所属店舗マッピング DAO
	 */
	public transient KokyakuOfficeMappingDao kokyakuOfficeMappingDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 顧客会員番号取得
	 * @return 会員番号
	 */
	public String getKyaKaiinNo() {
		String kaiinNo = kokyakuDao.getNextvalKyaKaiinNoSeq();
		return kaiinNo;
	}


	/**
	 * 新規会員用クーポンが設定されている場合にはクーポンを発行する。
	 * @param companyDto
	 * @param officeDto
	 * @param kokyakuDto
	 * @throws IOException
	 */
	/*
	@SuppressWarnings("unused")
	private void createPCoupon(CompanyDto companyDto, OfficeDto officeDto, KokyakuDto kokyakuDto) throws IOException {

		Integer companyCd = kokyakuDto.getCompanyCd();	// 会社コード
		Integer officeCd = officeDto.getOfficeCd();		// オフィスコード
		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(companyCd, officeCd);

		if (psmDto == null || !psmDto.isPsmKaiinRecruitKbn() || psmDto.getPsmKaiinCouponMastNo() == 0)
			return;	// クーポンなし

		// 発行クーポン券追加
		MarketingCouponDto mcDto = this.marketingCouponDao.selectById(companyCd, psmDto.getPsmKaiinCouponMastNo());
		PCouponTicketDto pctDto = new PCouponTicketDto();
		pctDto.setCompanyCd(companyCd);								// 会社コード
		pctDto.setOfficeCd(officeCd);								// オフィスコード
		pctDto.setTermId(HmConst.POS_SERVER_TERM_ID);				// 端末ID
		pctDto.setPctCouponMastNo(mcDto.getMcCouponMastNo());		// クーポンマスタ番号
		pctDto.setTenpoGroupNo(mcDto.getTenpoGroupNo());			// 店舗グループNO
		pctDto.setGoodsId(mcDto.getMcGoodsId());					// 商品ID
		pctDto.setPctTitle(mcDto.getMcTitle());						// 発行時タイトル
		pctDto.setPctCouponKbn(mcDto.getMcCouponKbn());				// クーポン区分
		pctDto.setPctLimitFlg(mcDto.isMcLimitFlg());				// 発行時適応期限有無
		pctDto.setPctLimitDate(mcDto.getMcLimitDate());				// 発行時適応期限
		pctDto.setPctWariSyu(mcDto.getMcWariSyu());					// 発行時割引種別
		pctDto.setPctDiscountKbn(mcDto.getMcDiscountKbn());			// 発行時割引区分
		pctDto.setPctDiscountPrice(mcDto.getMcDiscountPrice());		// 発行時割引円
		pctDto.setPctDiscountPercent(mcDto.getMcDiscountPercent());	// 発行時割引％引き
		pctDto.setPctNote(mcDto.getMcNote());						// 発行時レシートに印字する備考
		pctDto.setPctIssueSalesNo(0);								// 発行売上No
		pctDto.setPctCouponKey(GrStr.getRandomStr(5, 5));			// クーポンアクセスキー（ランダムな文字列）
		pctDto.setRegUser(HmConst.WEB_SYSTEM_USERID);				// 登録ユーザ
		pctDto.setRegDate(GrDate.getSysTimestamp());				// 登録日付
		pctDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);				// 更新ユーザ
		pctDto.setTimestamp(GrDate.getSysTimestamp());				// 更新日付

		this.pCouponTicketDao.insert(pctDto);

		// 登録完了メール送信
		String toMailAdd = kokyakuDto.getKyaMailAddress();
		// 送信者アドレス
		String fromMailAdd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");
		// 送信者表示名
		String fromName = companyDto.getCoKaiinSyaMei();

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.coupon.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmmk00000.add.coupon.text");

		if (companyDto != null) {
			subject = subject.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
			body = body.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
		}

		if (officeDto != null) {
			subject = subject.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			body = body.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			body = body.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			body = body.replace("{ofAddName}", GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			body = body.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			body = body.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			body = body.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}

		body = body + HmConst.NEW_LINE + this.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);

		// クーポン進呈メール送信
		this.hmMailSender.setSmtpSvrInfo();
		List<String> toMailAddList = new ArrayList<String>();
		toMailAddList.add(toMailAdd);
		this.hmMailSender.setSendMailInfo(subject, body, toMailAddList, fromMailAdd, fromName, null, null, null);
		this.hmMailSender.sendSimpleMail();
	}
*/

	/**
	 * 会員登録 Live Members登録完了のお知らせメール送信
	 *
	 * @return 会員番号
	 */
	public KokyakuDto registKokyakuData(TemporaryReservationDto tmpRsvDto, Hmml00101Page page) throws IOException {

		// 会員番号を作成
		String kaiinNo = tmpRsvDto.getOfficeCd().toString() + "-0-" +  this.kokyakuDao.getNextvalKyaKaiinNoSeq();

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(tmpRsvDto.getCompanyCd());				// 会社コード
		kokyakuDto.setKyaKaiinNo(kaiinNo);								// 会員番号
		kokyakuDto.setKyaNameSei(page.kyaNameSei);
		kokyakuDto.setKyaNameMei(GrStr.isBlank(page.kyaNameMei) ? "" : page.kyaNameMei);
		if (GrStr.isBlank(page.kyaNameMei)) {
			kokyakuDto.setKyaName(page.kyaNameSei);	// 顧客名
		} else {
			kokyakuDto.setKyaName(page.kyaNameSei + " " + page.kyaNameMei);	// 顧客名
		}
		kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);					// 顧客区分
		kokyakuDto.setKyaFurigana(page.kyaFurigana);					// フリガナ
		kokyakuDto.setKyaSex(page.kyaSex);								// 性別
		kokyakuDto.setKyaMailAddress(tmpRsvDto.getKyaMailAddress());	// メールアドレス
		kokyakuDto.setMakKbn(HmConst.MAK_KBN_PC);						// メールアドレス区分(PC)
		kokyakuDto.setKyaNendai(page.kyaNendai);						// 年代
		kokyakuDto.setKyaTel1(page.kyaTel1);							// 電話番号1
		kokyakuDto.setKyaMTel1(page.kyaMTel1);							// 携帯電話番号1
		kokyakuDto.setMgFlg(true);										// メルマガ購読フラグ
		kokyakuDto.setAfmailFlg(true);									// アフターフォローメール購読フラグ
		kokyakuDto.setNlmailFlg(true);									// ニュースレター購読フラグ
		kokyakuDto.setEnqFlg(true);										// アンケート対象フラグ
		kokyakuDto.setKyaPoint(0);										// ポイント
		kokyakuDto.setKyaPass(page.kyaPass);							// パスワード
		kokyakuDto.setKyaMyTenpo(tmpRsvDto.getOfficeCd());				// マイ店舗
		kokyakuDto.setKyaKaiinFirstLoginFlg(false);						// 会員ページ初回ログインフラグ
		kokyakuDto.setRegUser(HmConst.WEB_SYSTEM_USERID);				// 登録ユーザ
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());				// 登録日付
		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);				// 更新ユーザ
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());				// 更新日付
		kokyakuDto.setRegKbn(HmConst.REG_KBN_LMPC);						// 登録元サービス（ライブメンバーPCサイト）

		kokyakuDto.setKyaSex(page.kyaSex);								// 性別
		kokyakuDto.setKyaBirthday(page.kyaBirthday);					// 生年月日
		kokyakuDto.setKyaTel1(page.kyaTel1);							// 電話番号
		kokyakuDto.setKyaMTel1(page.kyaMTel1);							// 携帯電話番号
		kokyakuDto.setKyaPostNo1(page.kyaPostNo1);						// 郵便番号
		kokyakuDto.setKyaAddCd(page.kyaAddCd);							// 都道府県
		kokyakuDto.setKyaAddress1(page.kyaAddress1);					// 住所１
		kokyakuDto.setKyaAddress2(page.kyaAddress2);					// 住所２
		kokyakuDto.setKyaAddress3(page.kyaAddress3);					// 住所３
		kokyakuDto.setLmRegistDate(GrDate.getSysTimestamp());			// LM登録日付

		this.kokyakuDao.insert(kokyakuDto);

		// 追加したデータを検索し、顧客コード(kokyaku_cd) 取得
		kokyakuDto = this.kokyakuDao.selectByCoKyaNo(tmpRsvDto.getCompanyCd(),kaiinNo);

		CompanyDto companyDto = this.companyDao.selectById(kokyakuDto.getCompanyCd());
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(kokyakuDto.getCompanyCd(), page.sOfficeCd);


		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(kokyakuDto.getCompanyCd(), page.sOfficeCd);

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


		String kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "klogin/" + companyDto.getCompanyCd().toString() + "/" + kokyakuDto.getKokyakuCd().toString() + "/";

		// 会員登録メール送信
		String toMailAdd = kokyakuDto.getKyaMailAddress();
		String fromMailAdddd = this.hmCommonLogic.getStrParam(null, null, "webmaster.address");	// 送信者アドレス
		String fromName = shopName;				// 送信者表示名

		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmml00101.mail.subject");

		// 本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmml00101.mail.body");

		subject = subject.replace("{shopName}", shopName);
		body = body.replace("{shopName}", shopName);
		/*
		if (companyDto != null) {
			subject = subject.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
			body = body.replace("{coKaiinSyaMei}", GrStr.nullChanged(companyDto.getCoKaiinSyaMei(), ""));
		}
		*/


		if (officeDto != null) {
			//subject = subject.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			//body = body.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			body = body.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			body = body.replace("{ofAddName}", GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			body = body.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			body = body.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			body = body.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}
		body = body.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
		body = body.replace("{kloginUrl}", GrStr.nullChanged(kloginUrl, ""));
		// メール送信
		this.hmMailSender.setSmtpSvrInfo();
		List<String> toMailAddList = new ArrayList<String>();
		toMailAddList.add(toMailAdd);
		this.hmMailSender.setSendMailInfo(subject, body, toMailAddList, fromMailAdddd, fromName, null, null, null);
		this.hmMailSender.sendSimpleMail();

		// 新規会員用クーポン発行
// 2012/03/28 クーポンは発行しない
//		createPCoupon(companyDto, officeDto, kokyakuDto);


		//他社レセコン連携
		//保険者情報無しで登録
		if (page.outsideRezeptLinkFlg) {

			//所属店舗
			if (tmpRsvDto != null && tmpRsvDto.getOfficeCd() != null) {

				KokyakuOfficeMappingDto kokyakuOfficeMappingDto = this.kokyakuOfficeMappingDao.selectByKey(kokyakuDto.getCompanyCd(), tmpRsvDto.getOfficeCd() , kokyakuDto.getKokyakuCd());
				if (kokyakuOfficeMappingDto == null) {

					kokyakuOfficeMappingDto = new KokyakuOfficeMappingDto();
					// 会社コード
					kokyakuOfficeMappingDto.setCompanyCd(kokyakuDto.getCompanyCd());
					// 店舗コード
					kokyakuOfficeMappingDto.setOfficeCd(tmpRsvDto.getOfficeCd());
					// 顧客コード
					kokyakuOfficeMappingDto.setKokyakuCd(kokyakuDto.getKokyakuCd());
					// 登録ユーザ
					kokyakuOfficeMappingDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
					// 登録日付
					kokyakuOfficeMappingDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					kokyakuOfficeMappingDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
					// 更新日付
					kokyakuOfficeMappingDto.setTimestamp(GrDate.getSysTimestamp());
					// 会員番号
					kokyakuOfficeMappingDto.setKaiinNo(kokyakuDto.getKyaKaiinNo());

					// 顧客所属店舗マッピング登録
					this.kokyakuOfficeMappingDao.insert(kokyakuOfficeMappingDto);
				}
			}

			KokyakuRezeptDto kokyakuRezeptDto = new KokyakuRezeptDto();

			//他社連携レセコン 会社識別子
			String outsideRezeptLinkKey = companyDto.getOutsideRezeptLinkKey();

			//会社コード
			kokyakuRezeptDto.setCompanyCd(kokyakuDto.getCompanyCd());
			//顧客コード
			kokyakuRezeptDto.setKokyakuCd(kokyakuDto.getKokyakuCd());
			//顧客連携キー（PK、レセコンで共通の顧客識別子）
			kokyakuRezeptDto.setRezeptLinkKey(outsideRezeptLinkKey+"-"+kokyakuDto.getKokyakuCd());
			//保険者情報の有無
			kokyakuRezeptDto.setInsuranceFlg(false);
			//保険開始日
			if (tmpRsvDto != null && tmpRsvDto.getReservationDate() != null) {
				kokyakuRezeptDto.setMedicalDate(GrDate.rdownTimestamp(tmpRsvDto.getReservationDate(), GrDate.HOUR));
			} else {
				kokyakuRezeptDto.setMedicalDate(GrDate.rdownTimestamp(GrDate.getSysTimestamp(), GrDate.HOUR));
			}
			//登録ユーザ
			kokyakuRezeptDto.setRegUser(HmConst.WEB_SYSTEM_USERID);
			//登録日付
			kokyakuRezeptDto.setRegDate(GrDate.getSysTimestamp());
			//更新ユーザ
			kokyakuRezeptDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);
			//更新日付
			kokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());

			this.kokyakuRezeptDao.insert(kokyakuRezeptDto);

			List<HashMap<String, Object>> kokyaku_data_list = new ArrayList<HashMap<String, Object>>();
			HashMap<String, Object> kokyaku_data = new HashMap<String, Object>();
			kokyaku_data.put("KokyakuDto", kokyakuDto);
			kokyakuRezeptDto.setCsvOpeKbn("I");
			kokyaku_data.put("KokyakuRezeptDto", kokyakuRezeptDto);
			kokyaku_data_list.add(kokyaku_data);
			//csvファイル出力(パスワード付きzip)
			this.outsideKokyakuRezeptLinkLogic.createKokyakuRezeptCsv(kokyakuDto.getCompanyCd(), kokyaku_data_list, HmConst.WEB_SYSTEM_USERID);

		}


		return kokyakuDto;
	}


	/**
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public KokyakuSelfRegistrationSettingDto getKokyakuSelfRegistrationSetting(Integer companyCd, Integer officeCd) {
		return kokyakuSelfRegistrationSettingDao.selectById(companyCd, officeCd);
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
}

