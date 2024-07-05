/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約日時選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Time;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dao.NewReservationFormOfficeDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.hm.dto.NewReservationFormOfficeDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.hm.logic.Visiter;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * 新規予約フォーム 顧客登録 確認 予約登録
 *
 * @author ikemoto
 *
 */
public class Hmml01012Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public transient HmMailSender hmMailSender;

	/**
	 * 新規予約フォームDao
	 */
	public transient NewReservationFormDao newReservationFormDao;

	/**
	 * 新規予約フォーム店舗Dao
	 */
	public transient NewReservationFormOfficeDao newReservationFormOfficeDao;

	/**
	 * 顧客所属店舗マッピング DAO
	 */
	public transient KokyakuOfficeMappingDao kokyakuOfficeMappingDao;

	/**
	 * 顧客 他社レセコン連携DAO
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * 営業時間 Dao
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 予約変更履歴 DAO
	 */
	public ReservationChangeLogDao reservationChangeLogDao;

	/**
	 * 予約変更履歴（明細） DAO
	 */
	public ReservationDetailsChangeLogDao reservationDetailsChangeLogDao;

	/**
	 * 予約変更履歴（販売済コースチケット明細） DAO
	 */
	public SalesCourseTicketsDetailsChangeLogDao salesCourseTicketsDetailsChangeLogDao;

	/**
	 * 売上Dao
	 */
	public SalesDao salesDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 予約ロジック
	 */
	public ReservationLogic reservationLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 店舗
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd2(companyCd, officeCd);
	}


	/**
	 * 新規予約フォーム
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	public NewReservationFormDto getNewReservationFormDto(Integer companyCd, Integer formNo) {
		return this.newReservationFormDao.selectById(companyCd, formNo);
	}

	/**
	 * 新規予約フォーム店舗
	 *
	 * @param companyCd
	 * @param formNo
	 * @param officeCd
	 * @return
	 */
	public NewReservationFormOfficeDto getNewReservationFormOfficeDto(Integer companyCd, Integer formNo, Integer officeCd) {
		return this.newReservationFormOfficeDao.selectById(companyCd, formNo, officeCd);
	}

	/**
	 * 会員登録、予約登録
	 *
	 * @param page
	 * @throws Exception
	 */
	public void insert(Hmml01012Page page, boolean nominateFlg) throws Exception {

		// 会員登録
		KokyakuDto kokyakuDto = this.registKokyakuData(page);

		// 予約登録・メール送信
		this.registReservation(page, kokyakuDto, nominateFlg);

	}

	/**
	 * 会員登録 Live Members登録完了のお知らせメール送信
	 *
	 * @return 会員番号
	 * @throws ParseException
	 */
	private KokyakuDto registKokyakuData(Hmml01012Page page) throws IOException, ParseException {

		// 会員番号を作成
		String kaiinNo = page.sOfficeCd.toString() + "-0-" +  this.kokyakuDao.getNextvalKyaKaiinNoSeq();

		//顧客テーブルに追加
		KokyakuDto kokyakuDto = new KokyakuDto();
		kokyakuDto.setCompanyCd(page.sCompanyCd);				// 会社コード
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
		kokyakuDto.setKyaMailAddress(page.kyaMailAddress);	// メールアドレス
		kokyakuDto.setMakKbn(HmConst.MAK_KBN_PC);						// メールアドレス区分(PC)
		//kokyakuDto.setKyaNendai(page.kyaNendai);						// 年代
		kokyakuDto.setKyaTel1(page.kyaTel1);							// 電話番号1
		kokyakuDto.setKyaMTel1(page.kyaMTel1);							// 携帯電話番号1
		kokyakuDto.setMgFlg(true);										// メルマガ購読フラグ
		kokyakuDto.setAfmailFlg(true);									// アフターフォローメール購読フラグ
		kokyakuDto.setNlmailFlg(true);									// ニュースレター購読フラグ
		kokyakuDto.setEnqFlg(true);										// アンケート対象フラグ
		kokyakuDto.setKyaPoint(0);										// ポイント
		kokyakuDto.setKyaPass(page.kyaPass);							// パスワード
		kokyakuDto.setKyaMyTenpo(page.sOfficeCd);				// マイ店舗
		kokyakuDto.setKyaKaiinFirstLoginFlg(false);						// 会員ページ初回ログインフラグ
		kokyakuDto.setRegUser(HmConst.WEB_SYSTEM_USERID);				// 登録ユーザ
		kokyakuDto.setRegDate(GrDate.getSysTimestamp());				// 登録日付
		kokyakuDto.setUpdUser(HmConst.WEB_SYSTEM_USERID);				// 更新ユーザ
		kokyakuDto.setTimestamp(GrDate.getSysTimestamp());				// 更新日付
		kokyakuDto.setRegKbn(HmConst.REG_KBN_LMPC);						// 登録元サービス（ライブメンバーPCサイト）

		kokyakuDto.setKyaSex(page.kyaSex);								// 性別

		if (page.kyaBirthdayYear != 0) {
			String birthdayStr = page.kyaBirthdayYear + String.format("%02d", page.kyaBirthdayMonth) + String.format("%02d", page.kyaBirthdayDay);
			kokyakuDto.setKyaBirthday(GrDate.strToDate3(birthdayStr, "yyyyMMdd"));					// 生年月日
		}
		kokyakuDto.setKyaTel1(page.kyaTel1);							// 電話番号
		kokyakuDto.setKyaMTel1(page.kyaMTel1);							// 携帯電話番号
		//kokyakuDto.setKyaPostNo1(page.kyaPostNo1);						// 郵便番号
		//kokyakuDto.setKyaAddCd(page.kyaAddCd);							// 都道府県
		//kokyakuDto.setKyaAddress1(page.kyaAddress1);					// 住所１
		//kokyakuDto.setKyaAddress2(page.kyaAddress2);					// 住所２
		//kokyakuDto.setKyaAddress3(page.kyaAddress3);					// 住所３
		kokyakuDto.setLmRegistDate(GrDate.getSysTimestamp());			// LM登録日付

		this.kokyakuDao.insert(kokyakuDto);

		// 追加したデータを検索し、顧客コード(kokyaku_cd) 取得
		kokyakuDto = this.kokyakuDao.selectByCoKyaNo(page.sCompanyCd,kaiinNo);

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

		boolean outsideRezeptLinkFlg = false;
		if (companyDto != null && !GrStr.isBlank(companyDto.getOutsideRezeptCd())) {
			outsideRezeptLinkFlg = true;
		}

		//他社レセコン連携
		//保険者情報無しで登録
		if (outsideRezeptLinkFlg) {

			//所属店舗
			if (page.sOfficeCd != null) {

				KokyakuOfficeMappingDto kokyakuOfficeMappingDto = this.kokyakuOfficeMappingDao.selectByKey(kokyakuDto.getCompanyCd(), page.sOfficeCd , kokyakuDto.getKokyakuCd());
				if (kokyakuOfficeMappingDto == null) {

					kokyakuOfficeMappingDto = new KokyakuOfficeMappingDto();
					// 会社コード
					kokyakuOfficeMappingDto.setCompanyCd(kokyakuDto.getCompanyCd());
					// 店舗コード
					kokyakuOfficeMappingDto.setOfficeCd(page.sOfficeCd);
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
			if (page.reservationDate != null) {
				kokyakuRezeptDto.setMedicalDate(GrDate.rdownTimestamp(page.reservationDate, GrDate.HOUR));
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
	 * 予約登録処理
	 *
	 * @param page
	 *            Hmml01012Page
	 * @param kokyakuDto
	 *            ログイン顧客 Dto
	 */
	private void registReservation(Hmml01012Page page, KokyakuDto kokyakuDto, boolean nominateFlg) throws Exception {

		// ----------
		// 予約
		// ----------
		ReservationDto reservationDto = new ReservationDto();

		// 会社コード
		reservationDto.setCompanyCd(kokyakuDto.getCompanyCd());
		// オフィスコード
		reservationDto.setOfficeCd(page.sOfficeCd);
		// 端末ID
		reservationDto.setTermId(HmConst.POS_SERVER_TERM_ID);
		// 担当者ID
		reservationDto.setTantouId(page.tantouId);
		// 担当者名
		reservationDto.setTantouName(page.tantouName);
		// 予約日
		reservationDto.setReservationDate(page.reservationDate);
		// 開始時間
		reservationDto.setReservationStartTime(page.reservationStartTime);
		// 終了時間
		reservationDto.setReservationEndTime(page.reservationEndTime);
		// 会員番号
		reservationDto.setKaiinNo(kokyakuDto.getKyaKaiinNo());
		// 顧客名
		reservationDto.setKyaName(kokyakuDto.getKyaName());
		// 顧客名（姓）
		reservationDto.setKyaNameSei(kokyakuDto.getKyaNameSei());
		// 顧客名（名）
		reservationDto.setKyaNameMei(kokyakuDto.getKyaNameMei());
		// 性別
		reservationDto.setKyaSex(kokyakuDto.getKyaSex());
		// 電話番号
		if (!GrStr.isBlank(kokyakuDto.getKyaTel1())) {
			reservationDto.setKyaTel(kokyakuDto.getKyaTel1());
		} else {
			reservationDto.setKyaTel(kokyakuDto.getKyaMTel1());
		}
		// 登録ユーザ
		reservationDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
		// 登録日付
		reservationDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		reservationDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
		// 更新日付
		reservationDto.setTimestamp(GrDate.getSysTimestamp());
		// 変更前の担当者ID
		reservationDto.setOriginalTantouId(reservationDto.getOriginalTantouId());

		// 指名フラグ
		reservationDto.setNominateFlg(nominateFlg);
		// 予約管理登録フラグ（false：LiveMembersからの登録）
		reservationDto.setManagerRegFlg(false);

		// LiveMembersからの登録でtrue
		reservationDto.setWebRegFlg(true);

		// LiveMembersからの登録なので外部予約フラグはtrue
		reservationDto.setGaibuResFlg(true);

		// 予約表商品表示
		List<String> lstGds = new ArrayList<String>();
		for (RsvGoodsGroupDto rsvGdsGroupDto : page.rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (rsvGdsDto.getGoodsCheck() != null && rsvGdsDto.getGoodsCheck().booleanValue()) {
					lstGds.add(rsvGdsDto.getGoodsId());
				}
			}
		}
		this.reservationLogic.setAbbreviateName(reservationDto, lstGds, null, null);

		// 要望
		reservationDto.setReservBikou(GrStr.nullChanged(page.reservBikou, ""));

		//新規予約フォームフラグ
		reservationDto.setNewReservationFormFlag(true);

		this.reservationDao.insert(reservationDto);

		// 予約コード
		reservationDto.setReservationCd(this.reservationDao.getCurrvalReservationCdSeq());

		//予約済み予約コード保持
		page.reservedReservationCd = reservationDto.getReservationCd();

		// ----------
		// 予約詳細
		// ----------
		List<ReservationDetailsDto> reservationDetailsList = new ArrayList<ReservationDetailsDto>();
		for (RsvGoodsGroupDto rsvGdsGroupDto : page.rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (rsvGdsDto.getGoodsCheck() != null && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
					// 会社コード
					reservationDetailsDto.setCompanyCd(reservationDto.getCompanyCd());
					// オフィスコード
					reservationDetailsDto.setOfficeCd(reservationDto.getOfficeCd());
					// 端末ID
					reservationDetailsDto.setTermId(reservationDto.getTermId());
					// 予約コード
					reservationDetailsDto.setReservationCd(reservationDto.getReservationCd());
					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					if (!GrStr.isBlank(page.tantouId)) {
						// 予約時商品担当者ID
						reservationDetailsDto.setReservationGoodsTantouId(page.tantouId);
						// 予約時商品担当者名
						reservationDetailsDto.setReservationGoodsTantouName(page.tantouName);
					}
					// 登録ユーザ
					reservationDetailsDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
					// 登録日付
					reservationDetailsDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					reservationDetailsDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
					// 更新日付
					reservationDetailsDto.setTimestamp(GrDate.getSysTimestamp());

					//予約時商品金額(税込)
					reservationDetailsDto.setReservationGoodsPrice(rsvGdsDto.getGoodsPrice());
					//価格入力フラグ（ture：価格を入力する。false：価格固定）
					reservationDetailsDto.setReservationPriceInputFlg(rsvGdsDto.isGddPriceInputFlg());

					if (true != UNDECIDED_NAME.equals(rsvGdsDto.getGoodsName())) {
						// 「未定」以外はデータベースへ登録する。
						this.reservationDetailsDao.insert(reservationDetailsDto);

						Long reservationDetailsCd = this.reservationDetailsDao.getCurrvalReservationCdSeq();
						this.insertReservationSpecificEquipment(reservationDto, reservationDetailsDto,
								reservationDetailsCd, kokyakuDto.getKokyakuCd());
						reservationDetailsDto.setReservationDetailsCd(reservationDetailsCd);

					}
					// 商品名(拡張項目)
					reservationDetailsDto.setGoodsGroupName(rsvGdsDto.getGoodsName());


					reservationDetailsList.add(reservationDetailsDto);
				}
			}
		}

		//予約変更履歴
		this.insertReservationChangeLog(reservationDto, reservationDetailsList, null, kokyakuDto);

		// 予約登録を明示的にコミットする。
		page.userTransaction.commit();
		page.userTransaction.begin();

		try {
			Hmml01012Page.clog.info("予約登録：" + " 会社コード = " + reservationDto.getCompanyCd() + " 店舗コード = "
					+ reservationDto.getOfficeCd() + " 端末ID = " + reservationDto.getTermId() + " 予約コード = "
					+ reservationDto.getReservationCd() + " 開始時間 = "
					+ GrDate.timestampToStr(reservationDto.getReservationStartTime(), "yyyy/MM/dd HH:mm") + " 顧客コード = "
					+ kokyakuDto.getKokyakuCd() + " 会員番号 = " + kokyakuDto.getKyaKaiinNo());
		} catch (Exception ex) {
			Hmml01012Page.clog.error("予約登録ログ出力でException発生", ex);
		}

		if (null == reservationDto.getCompanyCd() || null == reservationDto.getOfficeCd()) {
			throw new SRuntimeException("Eapp5001");
		}

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(reservationDto.getCompanyCd(),
				reservationDto.getOfficeCd());

		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(officeDto.getCompanyCd(), officeDto.getOfficeCd());

		//メールに表示する店舗名 1:店舗名のみ、2:会社名 店舗名、3:会社名のみ
		int mailTenpoNameKbn = 1;
		if (reservationTextManagementDto != null && reservationTextManagementDto.getMailTenpoNameKbn() != null) {
			mailTenpoNameKbn = reservationTextManagementDto.getMailTenpoNameKbn();
		}

		//店舗名
		String shopName = "";
		String coKaiinSyaMei = "";
		String ofName = "";
		if (officeDto != null) {
			coKaiinSyaMei = GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), "");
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


		// 予約確認メールを送信（顧客）
		this.sendMailKaiin(officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				null, page.displayServiceTimeFlg, page.displayServicePriceFlg,
				page.hmmlDataDto, page.priceInputFlg, page.customizeCompany, shopName, page.sFormNo);

		try {
			// 予約確認メールを送信（店舗）
			this.sendMailTenpo(officeDto, kokyakuDto, reservationDto, reservationDetailsList,
					null, page.displayServicePriceFlg, page.hmmlDataDto,
					page.priceInputFlg, page.customizeCompany, shopName, page.sFormNo);
		} catch (Exception ex) {
			Hmml01003Page.clog.error("店舗への予約確認メール送信でException発生", ex);
		}
	}

	/**
	 * 会員向け予約受付完了通知メール(ご予約完了のお知らせメール)送信
	 *
	 * @param officeDto
	 *            オフィス Dto
	 * @param kokyakuDto
	 *            顧客 Dto
	 * @param reservationDto
	 *            予約 Dto
	 * @param reservationDetailsList
	 *            予約詳細リスト
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 *            選択した販売コースチケット明細 Dto
	 * @param displayServiceTimeFlg
	 *            true:Livemembers予約画面に施術目安時間を表示
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 *
	 * @param shopName メールに表示する店舗名
	 * @param formNo フォーム番号
	 */
	public void sendMailKaiin(OfficeDto officeDto, KokyakuDto kokyakuDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems, boolean displayServiceTimeFlg,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, boolean customizeCompany, String shopName, Integer formNo) {

		if (GrStr.isBlank(kokyakuDto.getKyaMailAddress()))
			return;

		// --------------------
		// メール送信
		// --------------------
		// 本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信先
		String toMailAdd = kokyakuDto.getKyaMailAddress();
		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_SUBJECT); // hmml01003.mail.subject
		// 本文
		String body;
		body = this.hmCommonLogic.getStrParam(null, null, "hmml01012.mail.body");
		if (customizeCompany) {
			body = body.replace("■担当：", "■選択マシン：");
		}
		subject = this.replaceKaiinMessage(subject, officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems, displayServiceTimeFlg, displayServicePriceFlg, hmmlDataDto,
				priceInputFlg, shopName, formNo);
		body = this.replaceKaiinMessage(body, officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems, displayServiceTimeFlg, displayServicePriceFlg, hmmlDataDto,
				priceInputFlg, shopName, formNo);
		// 送信者アドレス
		String fromMailAdd = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_FROM_ADDRESS); // hmml01003.mail.from.address
		// 送信者表示名
		String fromName = shopName;

		// 送信先
		List<String> toMailAddList = new ArrayList<String>();
		toMailAddList.add(toMailAdd);

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, toMailAddList, fromMailAdd, fromName, null, null, null);
		// 送信
		this.hmMailSender.sendSimpleMail();
	}

	/**
	 * 会員向け予約完了メール本文の置換
	 *
	 * @param message
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param courseItem
	 * @param displayServiceTimeFlg
	 *            true:Livemembers予約画面に施術目安時間を表示
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 * @param shopName メールに表示する店舗名
	 * @param formNo フォーム番号
	 * @return
	 */
	protected String replaceKaiinMessage(String message, OfficeDto officeDto, KokyakuDto kokyakuDto,
			ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> courseItem, boolean displayServiceTimeFlg,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, String shopName, Integer formNo) {

		if (message == null) {
			return null;
		}

		message = message.replace("{shopName}", shopName);

		if (officeDto != null) {
			String topPageUrl;
			try {
				// Live Member URL
				topPageUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "llogin/" + officeDto.getCompanyCd()
						+ "/" + officeDto.getOfficeCd().toString() + "/";
			} catch (Exception e) {
				// データベースに登録されていない場合は例外が発生する。
				topPageUrl = "";
			}
			/*
			message = message.replace("{coKaiinSyaMei}",
					GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
			message = message.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			*/
			message = message.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			message = message.replace("{ofAddName}",
					GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			message = message.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			message = message.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			message = message.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
			// message = message.replace("{topPageUrl}",
			// GrStr.nullChanged(officeDto.getOfSiteUrl(), ""));
			message = message.replace("{topPageUrl}", GrStr.nullChanged(topPageUrl, ""));
		}

		if (kokyakuDto != null) {
			message = message.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
			message = message.replace("{kaiinNo}", GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));
		}

		if (reservationDto != null) {
			message = message.replace("{reservationDate}",
					GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"), ""));

			// 予約開始時間
			String reservationStartTime = GrStr
					.nullChanged(GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"), "");

			// 施術時間、合計金額の表示
			// 合計金額も{reservationStartTime}に表示する。（非表示の時に改行を出さないため）
			// 施術時間の表示
			if (displayServiceTimeFlg) {
				reservationStartTime += "-"
						+ GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"), "");
				reservationStartTime += "\n" + "※終了時間は目安となります";
			} else {
				reservationStartTime += "～";
			}

			// 合計金額の表示
			if (displayServicePriceFlg) {

				NumberFormat nfNum = NumberFormat.getNumberInstance();
				reservationStartTime += "\n\n" + "■合計金額：\n" + nfNum.format(hmmlDataDto.getServiceTotalPrice()) + " 円";

				// 会計時金額入力の商品有り
				if (priceInputFlg) {
					reservationStartTime += "\n※別途追加料金が発生します";
				}

			}

			message = message.replace("{reservationStartTime}", reservationStartTime);
			// message = message.replace("{reservationEndTime}",
			// GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(),
			// "H:mm"),""));
			message = message.replace("{tantouName}",
					GrStr.nullChanged(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME));
			// 備考
			message = message.replace("{serviceBikou}", GrStr.nullChanged(reservationDto.getReservBikou(), ""));
		}

		//予約商品 フォームタイトル
		NewReservationFormDto newReservationFormDto = this.getNewReservationFormDto(officeDto.getCompanyCd(), formNo);
		if (newReservationFormDto != null && !GrStr.isBlank(newReservationFormDto.getFormTitle())) {
			message = message.replace("{serviceList}", newReservationFormDto.getFormTitle());
		} else {
			message = message.replace("{serviceList}", "");
		}

		// 予約している対象店舗の会社コードと店舗コードでメール置き換え用データを取得して置き換える
		String completeMailText = "";
		NewReservationFormOfficeDto newReservationFormOfficeDto = this.getNewReservationFormOfficeDto(officeDto.getCompanyCd(), formNo, officeDto.getOfficeCd());
		if (newReservationFormOfficeDto != null) {
			completeMailText = newReservationFormOfficeDto.getCompleteMailText();
		}

		// 「{kyaNameSei}」に対してはマスタメンテナンスで設定した文言を表示する仕様とする
		message = message.replace("{kyaNameSei}", GrStr.nullChanged(completeMailText, ""));
		String reservBikou_Label = this.hmCommonLogic.getStrParam(officeDto.getCompanyCd(), null, HmConst.RESERVEBIKOU_LABEL);
		if (null == reservBikou_Label)
			reservBikou_Label = "その他ご要望など";
		message = message.replace("{serviceBikouLabel}", reservBikou_Label);

		// // 備考
		// message = message.replace("{serviceBikou}",
		// GrStr.nullChanged(reservationDto.getReservBikou(),""));

		return message;
	}

	/**
	 * 店舗向け予約受付完了通知メール送信
	 *
	 * @param officeDto
	 *            オフィス Dto
	 * @param kokyakuDto
	 *            顧客 Dto
	 * @param reservationDto
	 *            予約 Dto
	 * @param reservationDetailsList
	 *            予約詳細リスト
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 *            選択した販売コースチケット明細 Dto
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 *
	 * @param shopName メールに表示する店舗名
	 * @param formNo フォーム番号
	 */
	public void sendMailTenpo(OfficeDto officeDto, KokyakuDto kokyakuDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, boolean customizeCompany, String shopName, Integer formNo) {

		if (GrStr.isBlank(officeDto.getOfMail()))
			return;

		// --------------------
		// メール送信
		// --------------------
		// 本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		// 送信先
		String sendMadd = officeDto.getOfMail();
		// 件名
		String subject = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_TENPO_SUBJECT); // hmml01003.mail.tenpo.subject
		// 本文
		String body;
		body = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_TENPO_BODY); // hmml01003.mail.tenpo.body

		if (customizeCompany) {
			body = body.replace("担当者：", "選択マシン：");
		}
		body = this.replaceTenpoMessage(body, officeDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems, kokyakuDto, displayServicePriceFlg, hmmlDataDto,
				priceInputFlg, shopName, formNo);
		// 送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_TENPO_FROM_ADDRESS); // hmml01003.mail.tenpo.from.address
		// 送信者表示名
		String fromName = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_TENPO_FROM_NAME); // hmml01003.mail.tenpo.from.name

		// 送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendMadd);
		// 宛先に所属しているユーザのメールアドレスを含める
		List<HansokuUserDto> huList = this.hansokuUserDao.selectByOfficeCd(officeDto.getCompanyCd(),
				officeDto.getOfficeCd(), null, null);
		for (HansokuUserDto huDto : huList) {
			if (!GrStr.isBlank(huDto.getHaUserMail())) {
				sendToList.add(huDto.getHaUserMail());
			}
		}

		// 送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);
		// 送信
		this.hmMailSender.sendSimpleMail();
	}

	/**
	 * 店舗向け予約受付メール本文の置換
	 *
	 * @param text
	 * @param officeDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 *            選択した販売コースチケット明細 Dto
	 * @param kokyakuDto
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 * @param shopName メールに表示する店舗名
	 * @param formNo フォーム番号
	 * @return
	 */
	protected String replaceTenpoMessage(String text, OfficeDto officeDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems, KokyakuDto kokyakuDto,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, String shopName, Integer formNo) {

		// 店舗名
		//text = text.replace("{ofName}", officeDto.getOfName());
		text = text.replace("{shopName}", shopName);
		// 予約年月日
		text = text.replace("{reservationDate}",
				GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/MM/dd"));
		// 開始時間
		text = text.replace("{reservationStartTime}",
				GrDate.timestampToStr(reservationDto.getReservationStartTime(), "HH:mm"));
		// 終了時間
		String reservationEndTime = GrDate.timestampToStr(reservationDto.getReservationEndTime(), "HH:mm");

		// 合計金額の表示
		// 合計金額も{reservationEndTime}に表示する。（非表示の時に改行を出さないため）
		if (displayServicePriceFlg) {

			NumberFormat nfNum = NumberFormat.getNumberInstance();
			reservationEndTime += "\n" + "合計金額：\n" + nfNum.format(hmmlDataDto.getServiceTotalPrice()) + " 円";

			// 会計時金額入力の商品有り
			if (priceInputFlg) {
				reservationEndTime += "\n※別途追加料金が発生します";
			}
		}

		text = text.replace("{reservationEndTime}", reservationEndTime);
		// 担当者名
		text = text.replace("{tantouName}",
				GrStr.nullChanged(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME));
		// 会員番号
		text = text.replace("{kaiinNo}", GrStr.n2b(kokyakuDto.getKyaPublicKaiinNo()));
		// 顧客名
		text = text.replace("{kyaName}", reservationDto.getKyaName());
		// サービス

		//予約商品 フォームタイトル
		NewReservationFormDto newReservationFormDto = this.getNewReservationFormDto(officeDto.getCompanyCd(), formNo);
		if (newReservationFormDto != null && !GrStr.isBlank(newReservationFormDto.getFormTitle())) {
			text = text.replace("{serviceList}", newReservationFormDto.getFormTitle());
		} else {
			text = text.replace("{serviceList}", "");
		}

		// 備考
		text = text.replace("{serviceBikou}", GrStr.n2b(reservationDto.getReservBikou()));

		// 仕様：該当お客様に対して、一度も売上データが存在しない場合「新規客」、それ以外は「常連客」に置き換える
		Visiter visitor = Visiter.getVisiter(this.isNewVisitor(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaKaiinNo()));
		text = text.replace("{newVisiter}", visitor.ofString());

		return text;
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

	public Time getFastRsvTimeByCompanyCdOfficeCd(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selFastRsvTimeByCompanyCdOfficeCd(companyCd, officeCd);
	}
	public Time getEndRsvTimeByCompanyCdOfficeCd(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selEndRsvTimeByCompanyCdOfficeCd(companyCd, officeCd);
	}
	public Time getEndRsvTimeNextDayByCompanyCdOfficeCd(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selEndRsvTimeNextDayByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * 予約特定機材インサート
	 *
	 * @param reservationDto
	 * @param reservationDetailsDto
	 * @param reservationDetailsCd
	 * @param kokyakuCd
	 */
	private void insertReservationSpecificEquipment(ReservationDto reservationDto,
			ReservationDetailsDto reservationDetailsDto, Long reservationDetailsCd, Integer kokyakuCd) {

		// 最大予約特定機材コードを取得
		Integer reservationSpecificEquipmentCd = this.reservationSpecificEquipmentDao
				.selectMaxReservationSpecificEquipmentCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(),
						reservationDto.getTermId(), reservationDto.getReservationCd());

		// 使用する特定機材を取得する
		List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsId(
				reservationDetailsDto.getCompanyCd(), reservationDetailsDto.getOfficeCd(),
				reservationDetailsDto.getGoodsId());

		// 使用する特定機材ごとにデータを作成してインサートする
		for (GoodsSpecificEquipmentDto gse : gseList) {

			// コースチケットは予約特定機材を登録しない
			if (gse.getRoundNo() != null && gse.getRoundNo() != 0) {
				continue;
			}

			ReservationSpecificEquipmentDto rse = new ReservationSpecificEquipmentDto();

			reservationSpecificEquipmentCd++;

			// 会社コード
			rse.setCompanyCd(reservationDetailsDto.getCompanyCd());
			// 店舗コード
			rse.setOfficeCd(reservationDetailsDto.getOfficeCd());
			// 端末ID
			rse.setTermId(reservationDetailsDto.getTermId());
			// 予約コード
			rse.setReservationCd(reservationDetailsDto.getReservationCd());
			// 商品ID
			rse.setGdsGoodsId(gse.getGdsGoodsId());
			// 機材ID
			rse.setEquipmentId(gse.getEquipmentId());
			// 機材連番
			rse.setGseSerialNumber(gse.getGseSerialNumber());
			// 使用開始時間
			rse.setRseStartTime(reservationDto.getReservationStartTime());
			// 使用終了時間
			rse.setRseEndTime(reservationDto.getReservationEndTime());
			// 登録ユーザ
			rse.setRegUser(kokyakuCd.toString());
			// 登録日付
			rse.setRegDate(GrDate.getSysTimestamp());
			// 更新ユーザ
			rse.setUpdUser(kokyakuCd.toString());
			// 更新日付
			rse.setUpdDate(GrDate.getSysTimestamp());
			// 削除フラグ
			rse.setRseDeleteFlag(false);
			// 機材名
			rse.setRseEquipmentName(gse.getSeEquipmentName());
			// 機材名略称
			rse.setRseEquipmentNameShort(gse.getSeEquipmentNameShort());
			// 予約特定機材コード
			rse.setReservationSpecificEquipmentCd(reservationSpecificEquipmentCd);
			// 予約日付
			rse.setReservationDate(reservationDto.getReservationDate());
			// 予約明細コード
			rse.setReservationDetailsCd(reservationDetailsCd);
			// 販売チケット番号（null固定）
			rse.setSalesCourseTicketsNo(null);
			// コースチケット施術回数（0固定）
			rse.setRoundNo(0);

			this.reservationSpecificEquipmentDao.insert(rse);

		}

	}

	/**
	 * 予約変更履歴
	 *
	 * @param rDto 予約
	 * @param goodsTantouReservationDetailsDtoItems サービス
	 * @param selectedSalesCourseTicketsDetailsDtoItems コースチケット
	 * @param kokyakuDto 顧客
	 */
	private void insertReservationChangeLog(ReservationDto rDto,
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			KokyakuDto kokyakuDto) {

		//予約変更履歴カスタマイズ判定
		if (!this.hmCommonLogic.isCustomizeReservationChangeLog(rDto.getCompanyCd())) {
			return;
		}

		//操作区分 新規
		int operationKbn = 1;

		//次の履歴番号
		int changeLogNo = this.reservationChangeLogDao.selectNextChangeLogNo(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd());


		// 予約変更履歴
		ReservationChangeLogDto reservationChangeLogDto = new ReservationChangeLogDto();
		//会社コード
        reservationChangeLogDto.setCompanyCd(rDto.getCompanyCd());
        //店舗コード
        reservationChangeLogDto.setOfficeCd(rDto.getOfficeCd());
        //端末ID
        reservationChangeLogDto.setTermId(rDto.getTermId());
        //予約コード
        reservationChangeLogDto.setReservationCd(rDto.getReservationCd());
        //履歴番号
        reservationChangeLogDto.setReservationChangeLogNo(changeLogNo);
        //予約年月日
        reservationChangeLogDto.setReservationDate(rDto.getReservationDate());
        //開始時間
        reservationChangeLogDto.setReservationStartTime(rDto.getReservationStartTime());
        //終了時間
        reservationChangeLogDto.setReservationEndTime(rDto.getReservationEndTime());
        //会員番号
        reservationChangeLogDto.setKaiinNo(rDto.getKaiinNo());
        //顧客名（姓）
        reservationChangeLogDto.setKyaNameSei(rDto.getKyaNameSei());
        //顧客名（名）
        reservationChangeLogDto.setKyaNameMei(rDto.getKyaNameMei());
        //担当者ID
        reservationChangeLogDto.setTantouId(rDto.getTantouId());
        //担当者名
        HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(rDto.getCompanyCd(), rDto.getTantouId());
        if (hansokuUserDto != null && !GrStr.isBlank(hansokuUserDto.getHaUserName())) {
        	reservationChangeLogDto.setTantouName(hansokuUserDto.getHaUserName());
        }
        //登録ユーザ
        reservationChangeLogDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
        //登録日付
        reservationChangeLogDto.setRegDate(GrDate.getSysTimestamp());
        //更新ユーザ
        reservationChangeLogDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
        //更新日付
        reservationChangeLogDto.setTimestamp(GrDate.getSysTimestamp());

        //操作区分
        reservationChangeLogDto.setOperationKbn(operationKbn);
        //操作端末
        reservationChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

		this.reservationChangeLogDao.insert(reservationChangeLogDto);


		//予約変更履歴（明細）
		if (goodsTantouReservationDetailsDtoItems != null) {

    		for (ReservationDetailsDto reservationDetailsDto : goodsTantouReservationDetailsDtoItems) {

    			//削除なら登録しない
    			if (reservationDetailsDto.isDeleteFlag()) {
    				continue;
    			}

    			ReservationDetailsChangeLogDto reservationDetailsChangeLogDto = new ReservationDetailsChangeLogDto();

    			//会社コード
                reservationDetailsChangeLogDto.setCompanyCd(rDto.getCompanyCd());
                //店舗コード
                reservationDetailsChangeLogDto.setOfficeCd(rDto.getOfficeCd());
                //端末ID
                reservationDetailsChangeLogDto.setTermId(rDto.getTermId());
                //予約コード
                reservationDetailsChangeLogDto.setReservationCd(rDto.getReservationCd());
                //予約明細コード
                reservationDetailsChangeLogDto.setReservationDetailsCd(reservationDetailsDto.getReservationDetailsCd());
                //履歴番号
                reservationDetailsChangeLogDto.setReservationChangeLogNo(changeLogNo);
                //商品ID
                reservationDetailsChangeLogDto.setGoodsId(reservationDetailsDto.getGoodsId());

                GoodsDetailsDto goodsDetailsDto = this.goodsDetailsDao.selectByGoodsId(rDto.getCompanyCd(), rDto.getOfficeCd(), reservationDetailsDto.getGoodsId());
                if (goodsDetailsDto != null) {
                    //商品名
                    reservationDetailsChangeLogDto.setGoodsName(goodsDetailsDto.getGdsGoodsName());
                    //予約時商品金額(税込)
                    reservationDetailsChangeLogDto.setReservationGoodsPrice(goodsDetailsDto.getGddGoodsPrice());
                    //価格入力フラグ
                    reservationDetailsChangeLogDto.setReservationPriceInputFlg(goodsDetailsDto.isGddPriceInputFlg());
                }

                //その他商品番号
                reservationDetailsChangeLogDto.setReservationOtherGoodsNo(0);
                //数量
                reservationDetailsChangeLogDto.setReservationGoodsAmount(1);
                //登録ユーザ
                reservationDetailsChangeLogDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
                //登録日付
                reservationDetailsChangeLogDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                reservationDetailsChangeLogDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
                //更新日付
                reservationDetailsChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
                //操作端末
                reservationDetailsChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

                this.reservationDetailsChangeLogDao.insert(reservationDetailsChangeLogDto);
    		}
		}

		//予約変更履歴（販売済コースチケット明細）
		if (selectedSalesCourseTicketsDetailsDtoItems != null) {
    		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

    			SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto = new SalesCourseTicketsDetailsChangeLogDto();

    			//会社コード
                salesCourseTicketsDetailsChangeLogDto.setCompanyCd(rDto.getCompanyCd());
                //予約した店舗コード
                salesCourseTicketsDetailsChangeLogDto.setOfficeCd(rDto.getOfficeCd());
                //予約した端末ID
                salesCourseTicketsDetailsChangeLogDto.setTermId(rDto.getTermId());
                //予約コード
                salesCourseTicketsDetailsChangeLogDto.setReservationCd(rDto.getReservationCd());
                //販売チケット番号
                salesCourseTicketsDetailsChangeLogDto.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
                //回目
                salesCourseTicketsDetailsChangeLogDto.setSalesRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());
                //履歴番号
                salesCourseTicketsDetailsChangeLogDto.setReservationChangeLogNo(changeLogNo);
                //商品ID
                salesCourseTicketsDetailsChangeLogDto.setGoodsId(salesCourseTicketsDetailsDto.getGoodsId());
                //商品名
                salesCourseTicketsDetailsChangeLogDto.setGoodsName(salesCourseTicketsDetailsDto.getGoodsName());
                //販売時施術名称
                salesCourseTicketsDetailsChangeLogDto.setCtdName(salesCourseTicketsDetailsDto.getCtdName());
                //登録ユーザ
                salesCourseTicketsDetailsChangeLogDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
                //登録日付
                salesCourseTicketsDetailsChangeLogDto.setRegDate(GrDate.getSysTimestamp());
                //更新ユーザ
                salesCourseTicketsDetailsChangeLogDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
                //更新日付
                salesCourseTicketsDetailsChangeLogDto.setTimestamp(GrDate.getSysTimestamp());
                //操作端末
                salesCourseTicketsDetailsChangeLogDto.setOperationTermId(HmConst.POS_SERVER_TERM_ID);

                this.salesCourseTicketsDetailsChangeLogDao.insert(salesCourseTicketsDetailsChangeLogDto);

    		}
		}
	}

	private boolean isNewVisitor(Integer companyCd, String kaiinNo) {
		return salesDao.selectCntByCoKaiinNo(companyCd, kaiinNo, isDbVerUnder9()) == 0 ? true : false;
	}

	/**
	 * 会社コードから会員向け会社名(店舗名称)
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	protected String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei())) ? companyDto.getCoSyaMei()
				: companyDto.getCoKaiinSyaMei();
	}
}
