/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約登録確認 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ChangeDateTimeOpenDateDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.ReservationAccompanyLmDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.ReservationStaffDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.TemporaryReservationDao;
import jp.co.groony.hm.dao.TemporaryReservationDetailsDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.ChangeDateTimeOpenDateDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.ReservationAccompanyLmDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.ReservationStaffDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SpecificEquipmentQuantityDto;
import jp.co.groony.hm.dto.TemporaryReservationDetailsDto;
import jp.co.groony.hm.dto.TemporaryReservationDto;
import jp.co.groony.hm.logic.MedicalIntervalManageLogic;
import jp.co.groony.hm.logic.ReservationComparator;
import jp.co.groony.hm.logic.ReservationLogic;
import jp.co.groony.hm.logic.Visiter;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.hmml005.Hmml00501Logic;
import jp.co.groony.hm.web.hmml.hmml010.ReservationTimeDto.ReservStatus;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 予約登録確認 ロジック
 *
 * @author abe
 *
 */
public class Hmml01003Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public transient HmMailSender hmMailSender;

	/**
	 * 営業時間 Dao
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 営業時間[日付指定]DAO
	 */
	public transient ChangeDateTimeOpenDateDao changeDateTimeOpenDateDao;

	/**
	 * 一時会員予約 Dao
	 */
	public transient TemporaryReservationDao tempReservDao;

	/**
	 * 一時会員予約詳細 Dao
	 */
	public transient TemporaryReservationDetailsDao tempReservDetailDao;

	/**
	 * 売上Dao
	 */
	public transient SalesDao salesDao;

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
	 * POS管理(会社単位) DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 予約施術担当者 DAO
	 */
	public ReservationStaffDao reservationStaffDao;

	/**
	 * 予約同行者LM DAO
	 */
	public ReservationAccompanyLmDao reservationAccompanyLmDao;

	/**
	 * 予約ロジック
	 */
	public ReservationLogic reservationLogic;

	/**
	 * 売上明細Logic
	 */
	public MedicalIntervalManageLogic medicalIntervalManageLogic;

	/**
	 * OMGカスタマイズフラグ
	 */
	private boolean omgFlg;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	// /**
	// * 予約取消し
	// *
	// * @param companyCd 会社コード
	// * @param officeCd オフィスコード
	// * @param termId 端末ID
	// * @param reservationCd 予約コード
	// */
	// public void cancelReservation(Integer companyCd, Integer officeCd, String
	// termId, Long reservationCd) {
	//
	// if (companyCd == null || officeCd == null || termId == null ||
	// reservationCd== null) {
	// // エラーメッセージ見直し必須
	// throw new SRuntimeException("Eapp4105");
	// }
	//
	// ReservationDto reservationDto = this.reservationDao.selectById(companyCd,
	// officeCd, termId, reservationCd);
	//
	// this.cancelReservation(reservationDto);
	// }

	/**
	 * 引数の商品リストの中で金額が「会計時に入力」の商品があればtrue
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @return
	 */
	public boolean isCountPriceInputFlg(Integer companyCd, Integer officeCd, List<String> goodsIdList) {
		int cnt = goodsDetailsDao.selectCountPriceInputFlg(companyCd, officeCd, goodsIdList);
		if (cnt == 0) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 予約登録処理
	 *
	 * @param page
	 *            Hmml01003Page
	 * @param kokyakuLoginDto
	 *            ログイン顧客 Dto
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 *            選択した販売コースチケット明細 Dto
	 */
	public void registReservation(Hmml01003Page page, KokyakuLoginDto kokyakuLoginDto,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems,
			boolean nominateFlg,
			List<HansokuUserDto> multipleHansokuUserList) throws Exception {

		this.omgFlg = page.isCustomizeOMG();

		KokyakuDto kokyakuDto = this.kokyakuDao.selectByCompanyKokyaku(kokyakuLoginDto.getCompanyCd(),
				kokyakuLoginDto.getKokyakuCd());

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
		if (!GrStr.isBlank(kokyakuLoginDto.getKyaTel1())) {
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
		reservationLogic.setAbbreviateName(reservationDto, lstGds, selectedSalesCourseTicketsDetailsDtoItems, selectedSalesMonthlyMembershipFeeTicketsDtoItems);

		// 要望
		reservationDto.setReservBikou(GrStr.nullChanged(page.rsvBikou, ""));

		this.reservationDao.insert(reservationDto);

		// 予約コード
		reservationDto.setReservationCd(this.reservationDao.getCurrvalReservationCdSeq());

		page.registReservationOfficeCd = reservationDto.getOfficeCd();
		page.registReservationTermId = reservationDto.getTermId();
		page.registReservationReservationCd = reservationDto.getReservationCd();

		// 販売済みコースチケット
		if (selectedSalesCourseTicketsDetailsDtoItems != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoItems) {

				// 予約した店舗コード
				salesCourseTicketsDetailsDto.setReserveOfficeCd(reservationDto.getOfficeCd());
				// 予約した端末ID
				salesCourseTicketsDetailsDto.setReserveTermId(reservationDto.getTermId());
				// 予約コード
				salesCourseTicketsDetailsDto.setReservationCd(reservationDto.getReservationCd());

				salesCourseTicketsDetailsDao.update(salesCourseTicketsDetailsDto);

				this.insertCourseTicketsReservationSpecificEquipment(reservationDto, salesCourseTicketsDetailsDto,
						kokyakuDto.getKokyakuCd());
			}
		}

		// 月間チケット販売
		if (selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {

				// 予約した店舗コード
				salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(reservationDto.getOfficeCd());
				// 予約した端末ID
				salesMonthlyMembershipFeeTicketsDto.setReserveTermId(reservationDto.getTermId());
				// 予約コード
				salesMonthlyMembershipFeeTicketsDto.setReservationCd(reservationDto.getReservationCd());

				salesMonthlyMembershipFeeTicketsDao.update(salesMonthlyMembershipFeeTicketsDto);

				this.insertMonthlyTicketsReservationSpecificEquipment(reservationDto, salesMonthlyMembershipFeeTicketsDto,
						kokyakuDto.getKokyakuCd());
			}
		}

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

		if (0 == reservationDetailsList.size() && true == page.groupReservation) {
			// 商品グループによる予約（古いデータ）
			List<String> goodsGroupList = page.hmmlDataDto.getGoodsGroupList(); // 商品グループリスト
			List<String> goodsNameList = page.hmmlDataDto.getGoodsNameList(); // 商品グループ名リスト
			int i = 0;
			for (String goodsGroup : goodsGroupList) {
				String goodsName = goodsNameList.get(i);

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
				reservationDetailsDto.setGoodsGroup(goodsGroup);
				// 商品ID
				reservationDetailsDto.setGoodsId(null);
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

				if (true != UNDECIDED_NAME.equals(goodsName)) {
					// 「未定」以外はデータベースへ登録する。
					this.reservationDetailsDao.insert(reservationDetailsDto);

					Long reservationDetailsCd = this.reservationDetailsDao.getCurrvalReservationCdSeq();
					reservationDetailsDto.setReservationDetailsCd(reservationDetailsCd);
				}

				// 商品名(拡張項目)
				reservationDetailsDto.setGoodsGroupName(goodsName);

				reservationDetailsList.add(reservationDetailsDto);

				i++;
			}
		}

		//複数担当者の場合reservation_staffを作成する
		if(multipleHansokuUserList != null) {
			for(HansokuUserDto hansokuUser : multipleHansokuUserList) {
				ReservationStaffDto reservationStaffDto = new ReservationStaffDto();
				//会社コード
				reservationStaffDto.setCompanyCd(reservationDto.getCompanyCd());
				//店舗コード
				reservationStaffDto.setOfficeCd(reservationDto.getOfficeCd());
				//端末ID
				reservationStaffDto.setTermId(reservationDto.getTermId());
				//予約コード
				reservationStaffDto.setReservationCd(reservationDto.getReservationCd());
				//施術担当者ID
				reservationStaffDto.setHaUserId(hansokuUser.getHaUserId());
				//開始時間
				reservationStaffDto.setReservationStartTime(page.reservationStartTime);
				//終了時間
				reservationStaffDto.setReservationEndTime(page.reservationEndTime);
				//指名フラグ
				reservationStaffDto.setNominateFlg(true);
				//削除フラグ
				reservationStaffDto.setDeleteFlg(false);
				//登録ユーザ
				reservationStaffDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
				//登録日付
				reservationStaffDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				reservationStaffDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
				//更新日付
				reservationStaffDto.setTimestamp(GrDate.getSysTimestamp());

				this.reservationStaffDao.insert(reservationStaffDto);

			}
		}

		//同行者のデータを作成する
		if(page.accompanyFlag && page.reservationAccompanyLmItems != null) {
			int reservationAccompanyLmNo = 1;
			for(ReservationAccompanyLmDto reservationAccompanyLmDto : page.reservationAccompanyLmItems) {
				//会社コード
				reservationAccompanyLmDto.setCompanyCd(reservationDto.getCompanyCd());
				//店舗コード
				reservationAccompanyLmDto.setOfficeCd(reservationDto.getOfficeCd());
				//端末ID
				reservationAccompanyLmDto.setTermId(reservationDto.getTermId());
				//予約コード
				reservationAccompanyLmDto.setReservationCd(reservationDto.getReservationCd());
				//予約同行者LM NO
				reservationAccompanyLmDto.setReservationAccompanyLmNo(reservationAccompanyLmNo);
				reservationAccompanyLmNo++;
				//登録ユーザ
				reservationAccompanyLmDto.setRegUser(kokyakuDto.getKokyakuCd().toString());
				//登録日付
				reservationAccompanyLmDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				reservationAccompanyLmDto.setUpdUser(kokyakuDto.getKokyakuCd().toString());
				//更新日付
				reservationAccompanyLmDto.setTimestamp(GrDate.getSysTimestamp());

				this.reservationAccompanyLmDao.insert(reservationAccompanyLmDto);
			}
		}

		//予約変更履歴
		this.insertReservationChangeLog(reservationDto, reservationDetailsList, selectedSalesCourseTicketsDetailsDtoItems, kokyakuDto);

		// 予約登録を明示的にコミットする。
		page.userTransaction.commit();
		page.userTransaction.begin();

		try {
			Hmml01003Page.clog.info("予約登録：" + " 会社コード = " + reservationDto.getCompanyCd() + " 店舗コード = "
					+ reservationDto.getOfficeCd() + " 端末ID = " + reservationDto.getTermId() + " 予約コード = "
					+ reservationDto.getReservationCd() + " 開始時間 = "
					+ GrDate.timestampToStr(reservationDto.getReservationStartTime(), "yyyy/MM/dd HH:mm") + " 顧客コード = "
					+ kokyakuDto.getKokyakuCd() + " 会員番号 = " + kokyakuDto.getKyaKaiinNo());
		} catch (Exception ex) {
			Hmml01003Page.clog.error("予約登録ログ出力でException発生", ex);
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

		boolean shopMessageConvertFlg = page.isShopMessageConvert();

		// 予約確認メールを送信（顧客）
		this.sendMailKaiin(officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems,
				selectedSalesMonthlyMembershipFeeTicketsDtoItems,page.displayServiceTimeFlg, page.displayServicePriceFlg,
				page.hmmlDataDto, page.priceInputFlg, page.customizeCompany, shopName, page.lmGoodsDispTaxKbn,
				shopMessageConvertFlg);

		try {
			// 予約確認メールを送信（店舗）
			this.sendMailTenpo(officeDto, kokyakuDto, reservationDto, reservationDetailsList,
					selectedSalesCourseTicketsDetailsDtoItems, selectedSalesMonthlyMembershipFeeTicketsDtoItems, page.displayServicePriceFlg, page.hmmlDataDto,
					page.priceInputFlg, page.customizeCompany, shopName, shopMessageConvertFlg);
		} catch (Exception ex) {
			Hmml01003Page.clog.error("店舗への予約確認メール送信でException発生", ex);
		}
	}

	/**
	 * 商品ID（チケット以外）のリストを取得する
	 *
	 * @param page
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 * @return
	 */
	// private List<String> getListGoodsId(Hmml01003Page page,
	// List<SalesCourseTicketsDetailsDto>
	// selectedSalesCourseTicketsDetailsDtoItems) {
	// List<String> lstGds = new ArrayList<String>();
	// for(ReservationDetailsDto reservationDetailsDto : page.serviceItems) {
	// if (null == reservationDetailsDto.getGoodsId()) continue;
	//
	// boolean isTicket = false;
	// if(null != selectedSalesCourseTicketsDetailsDtoItems) {
	// for(SalesCourseTicketsDetailsDto sctd :
	// selectedSalesCourseTicketsDetailsDtoItems) {
	// if(reservationDetailsDto.getGoodsId().equals(sctd.getGoodsId())) {
	// isTicket = true;
	// break;
	// }
	// }
	// }
	// if(!isTicket) lstGds.add(reservationDetailsDto.getGoodsId());
	// }
	//
	// return lstGds;
	// }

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
	 * @return
	 */
	protected String replaceKaiinMessage(String message, OfficeDto officeDto, KokyakuDto kokyakuDto,
			ReservationDto reservationDto, List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> courseItem,List<SalesMonthlyMembershipFeeTicketsDto> monthlyItem, boolean displayServiceTimeFlg,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, String shopName,
			String lmGoodsDispTaxKbn, boolean shopMessageConvertFlg) {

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

				if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
					reservationStartTime += "\n" + "(税込 " + nfNum.format(hmmlDataDto.getServiceTotalPriceIncludeTax()) + " 円)";
				}

				// 会計時金額入力の商品有り
				if (priceInputFlg) {
					reservationStartTime += "\n※別途追加料金が発生します";
				}

			}

			message = message.replace("{reservationStartTime}", reservationStartTime);
			// message = message.replace("{reservationEndTime}",
			// GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(),
			// "H:mm"),""));
			if(shopMessageConvertFlg) {
				//カスタマイズ：担当名の削除
				message = message.replace("■担当：\n{tantouName}\n\n", "");
			} else if(reservationDto.isNominateFlg()) {
				//指名の場合従来と同じ
				message = message.replace("{tantouName}",
						GrStr.nullChanged(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME));
			}else {
				//指名なしの場合、担当者を無視して指名なしに置換する
				message = message.replace("{tantouName}", Hmml010Logic.NONE_STAFF_NAME);
			}

			// 備考
			message = message.replace("{serviceBikou}", GrStr.nullChanged(reservationDto.getReservBikou(), ""));
		}

		if (reservationDetailsList != null) {
			String serviceList = "";
			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
				serviceList += GrStr.nullChanged(reservationDetailsDto.getGoodsGroupName(), "") + "\n";
			}
			if (courseItem != null) {
				for (SalesCourseTicketsDetailsDto ticket : courseItem) {
					serviceList += GrStr.nullChanged(ticket.getCtdName(), "") + "\n";
				}
			}
			if (monthlyItem != null) {
				for (SalesMonthlyMembershipFeeTicketsDto ticket : monthlyItem) {
					serviceList += GrStr.nullChanged(ticket.getSmmfgName(), "") + "\n";
				}
			}
			if (GrStr.isBlank(serviceList))
				serviceList = Hmml00501Logic.UNDECIDED_NAME; // 未定
			message = message.replace("{serviceList}", serviceList);
		}

		// 予約している対象店舗の会社コードと店舗コードでメール置き換え用データを取得して置き換える
		ReservationTextManagementDto reservationTextManagementDto = reservationTextManagementDao
				.selectById(officeDto.getCompanyCd(), officeDto.getOfficeCd());
		if (reservationTextManagementDto == null)
			reservationTextManagementDto = new ReservationTextManagementDto();
		String reservationCompleteMailTextForCustomer = reservationTextManagementDto
				.getReservationCompleteMailTextForCustomer();

		// 「{kyaNameSei}」に対してはマスタメンテナンスで設定した文言を表示する仕様とする
		message = message.replace("{kyaNameSei}", GrStr.nullChanged(reservationCompleteMailTextForCustomer, ""));

		// // 備考
		// message = message.replace("{serviceBikou}",
		// GrStr.nullChanged(reservationDto.getReservBikou(),""));

		return message;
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
	 * @param selectedSalesMonthlyMembershipFeeTicketsDtoItems
	 *            厳選販売月間チケット詳細 Dto
	 * @param displayServiceTimeFlg
	 *            true:Livemembers予約画面に施術目安時間を表示
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 *
	 * @param shopName メールに表示する店舗名
	 */
	public void sendMailKaiin(OfficeDto officeDto, KokyakuDto kokyakuDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems,boolean displayServiceTimeFlg,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, boolean customizeCompany, String shopName,
			String lmGoodsDispTaxKbn, boolean shopMessageConvertFlg) {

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
		if (this.omgFlg) { // OMG版 備考有り
			body = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_BODY_OMG);
		} else {
			body = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_BODY);
		}
		if (customizeCompany) {
			body = body.replace("■担当：", "■選択マシン：");
		}
		subject = this.replaceKaiinMessage(subject, officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems,
				 selectedSalesMonthlyMembershipFeeTicketsDtoItems,displayServicePriceFlg, false, hmmlDataDto,
				priceInputFlg, shopName,lmGoodsDispTaxKbn,shopMessageConvertFlg);
		body = this.replaceKaiinMessage(body, officeDto, kokyakuDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems,
				selectedSalesMonthlyMembershipFeeTicketsDtoItems,displayServicePriceFlg, false, hmmlDataDto,
				priceInputFlg, shopName,lmGoodsDispTaxKbn,shopMessageConvertFlg);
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
	 * 店舗向け予約受付メール本文の置換
	 *
	 * @param text
	 * @param officeDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param selectedSalesCourseTicketsDetailsDtoItems
	 *            選択した販売コースチケット明細 Dto
	 * @param selectedSalesMonthlyMembershipFeePaymentDtoItems
	 * 			  厳選販売月間チケット詳細 Dto
	 * @param kokyakuDto
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 * @param shopName メールに表示する店舗名
	 * @return
	 */
	protected String replaceTenpoMessage(String text, OfficeDto officeDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems, KokyakuDto kokyakuDto,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, String shopName,
			boolean shopMessageConvertFlg) {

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
		if(shopMessageConvertFlg) {
			//カスタマイズ：担当名の削除
			text = text.replace("担当者：\n{tantouName}\n", "");
		}else if(!reservationDto.isNominateFlg() && reservationDto.getTantouName() != null) {
			//指名なしかつ担当者名が設定されている場合「指名なし（担当者名）」にする
			text = text.replace("{tantouName}",
					(Hmml010Logic.NONE_STAFF_NAME + "（" + reservationDto.getTantouName() + "）"));
		}else {
			//指名ありまたは担当者名が設定されていない場合は従来と同じ
			text = text.replace("{tantouName}",
					GrStr.nullChanged(reservationDto.getTantouName(), Hmml010Logic.NONE_STAFF_NAME));
		}

		// 会員番号
		text = text.replace("{kaiinNo}", GrStr.n2b(kokyakuDto.getKyaPublicKaiinNo()));
		// 顧客名
		text = text.replace("{kyaName}", reservationDto.getKyaName());
		// サービス
		String serviceList = "";
		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
			serviceList += reservationDetailsDto.getGoodsGroupName() + "\n";
		}
		if (null != selectedSalesCourseTicketsDetailsDtoItems) {
			for (SalesCourseTicketsDetailsDto ticket : selectedSalesCourseTicketsDetailsDtoItems) {
				serviceList += ticket.getCtdName() + "\n";
			}
		}
		if (null != selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
			for (SalesMonthlyMembershipFeeTicketsDto monthlyticket : selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				serviceList += monthlyticket.getSmmfgName() + "\n";
			}
		}
		if (GrStr.isBlank(serviceList))
			serviceList = Hmml00501Logic.UNDECIDED_NAME; // 未定
		text = text.replace("{serviceList}", serviceList);

		// 備考
		text = text.replace("{serviceBikou}", GrStr.n2b(reservationDto.getReservBikou()));

		// 仕様：該当お客様に対して、一度も売上データが存在しない場合「新規客」、それ以外は「常連客」に置き換える
		Visiter visitor = Visiter.getVisiter(isNewVisitor(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaKaiinNo()));
		text = text.replace("{newVisiter}", visitor.ofString());

		return text;
	}

	private boolean isNewVisitor(Integer companyCd, String kaiinNo) {
		return salesDao.selectCntByCoKaiinNo(companyCd, kaiinNo, isDbVerUnder9()) == 0 ? true : false;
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
	 * @param selectedSalesMonthlyMembershipFeePaymentDtoItems
	 * 			  厳選販売月間チケット詳細 Dto
	 * @param displayServicePriceFlg
	 *            true:Livemembers予約画面に料金を表示
	 * @param hmmlDataDto
	 * @param priceInputFlg
	 *
	 * @param shopName メールに表示する店舗名
	 */
	public void sendMailTenpo(OfficeDto officeDto, KokyakuDto kokyakuDto, ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems,
			boolean displayServicePriceFlg, HmmlDataDto hmmlDataDto, boolean priceInputFlg, boolean customizeCompany, String shopName
			,boolean shopMessageConvertFlg) {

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
		if (this.omgFlg) { // OMG版 備考有り
			body = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_TENPO_BODY_OMG); // hmml01003.mail.tenpo.body.omg
		} else {
			body = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01003_MAIL_TENPO_BODY); // hmml01003.mail.tenpo.body
		}
		if (customizeCompany) {
			body = body.replace("担当者：", "選択マシン：");
		}
		body = this.replaceTenpoMessage(body, officeDto, reservationDto, reservationDetailsList,
				selectedSalesCourseTicketsDetailsDtoItems,
				selectedSalesMonthlyMembershipFeeTicketsDtoItems,kokyakuDto, displayServicePriceFlg, hmmlDataDto,
				priceInputFlg, shopName, shopMessageConvertFlg);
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
	 * 最大予約可能数取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param tantouId
	 *            担当ID
	 * @return cnt 予約可能数
	 */
	public int getReservationCapacity(Integer companyCd, String tantouId) {

		HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById2(companyCd, tantouId);
		if (null == hansokuUserDto)
			return 0;

		int resrvCapacity = hansokuUserDto.getReservationCapacity();

		return resrvCapacity;
	}

	/**
	 * 予約可能判定処理(予約登録を行う前に使用することを前提)
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            オフィスコード
	 * @param tantouId
	 *            担当ID
	 * @param reservationDate
	 *            予約年月日
	 * @param reservationTime
	 *            予約開始時間
	 * @param calWorkingTime
	 *            施術時間
	 * @param calFastOpenTime
	 *            一週間で一番早い営業開始時刻
	 * @param calLateCloseTime
	 *            一週間で一番遅い営業終了時刻
	 * @param rsvGdsGroupList
	 * @param goodsIdList
	 *            選択商品リスト
	 * @param rsvMinVal 予約時間単位
	 * @param errorMessage エラーメッセージ返却用（予約可能判定結果がfalseの場合にエラーメッセージを入れる）
	 * @return boolean 予約可能判定結果 true:可
	 */
	public boolean isReservationCheck(Integer companyCd, Integer officeCd, String tantouId, Timestamp reservDate,
			Timestamp reservTime, Calendar calWorkingTime, Calendar calFastOpenTime, Calendar calLateCloseTime,
			List<RsvGoodsGroupDto> rsvGdsGroupList, List<String> goodsIdList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoList,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoList, String kaiinNo, Integer rsvMinVal, ErrorMessageDto errorMessage) throws ParseException {

		// 予約マージン数を取得
		Integer reservMarginValue = Integer
				.parseInt(this.hmCommonLogic.getStrParam(companyCd, null, RESERV_MARGIN_VALUE));

		// オンタイムから予約不可時間を取得
		int psmReservationImpossibleOnTime = this.getPsmReservationImpossibleOnTime(companyCd, officeCd);

		// 休日判定 お店の休業日
		if (isHoliday(companyCd, officeCd, reservDate)) {
			errorMessage.setMessageId("Eapp5003");
			return false;
		}

		// 休日判定 担当スタッフの休み
		if (null != tantouId && isStaffHoliday(companyCd, officeCd, tantouId, reservDate)) {
			errorMessage.setMessageId("Eapp5004");
			return false;
		}

		// 指名なしの対応可能人数
		int notNominateCapacity = 0;
		// 担当者を取得
		HansokuUserDto hansokuUserDto = null;
		if (null != tantouId) {
			hansokuUserDto = this.hansokuUserDao.selectById2(companyCd, tantouId);
		} else {
			notNominateCapacity = this.getScNotNominateCapacity(companyCd, officeCd);
		}

		List<HaUserHelpDto> lstOtherHelpUser = new ArrayList<HaUserHelpDto>();
		List<HaUserHelpDto> lstHelpUser = new ArrayList<HaUserHelpDto>();
		int nExistOffice = 0;
		if (hansokuUserDto != null) {
			// 他店舗ヘルプ状況を取得する
			lstOtherHelpUser = this.haUserHelpDao.selectListByOtherOfficeHelp(companyCd, officeCd,
					hansokuUserDto.getHaUserId(), reservDate);
			// 自店舗ヘルプ担当者を取得する
			lstHelpUser = this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd, hansokuUserDto.getHaUserId(),
					reservDate);
			// 他店舗所属はヘルプユーザとみなす
			nExistOffice = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd,
					hansokuUserDto.getHaUserId());
		}
		boolean isHelpUser = nExistOffice == 0 ? true : false;

		// 営業時間の取得
		ChangeDateTimeDto changeDateTimeDto = this.changeDateTimeDao.selectByCompanyCdOfficeCdCdtWeekCd(companyCd,
				officeCd, String.valueOf(GrDate.getDayOfWeekInt(reservDate)));

		// 営業時間[日付指定]DTO取得
		ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto = this.changeDateTimeOpenDateDao.selectById(companyCd,
				officeCd, GrDate.timestampToDate(reservDate));

		// 営業時間[日付指定]DTOがあるときはそちらを使う
		if (changeDateTimeOpenDateDto != null) {
			changeDateTimeDto.setCdtStartTime(changeDateTimeOpenDateDto.getCdtodStartTime());
			changeDateTimeDto.setCdtEndTime(changeDateTimeOpenDateDto.getCdtodEndTime());
			changeDateTimeDto.setCdtReservationPossibleStartTime(
					changeDateTimeOpenDateDto.getCdtodReservationPossibleStartTime());
			changeDateTimeDto
					.setCdtReservationPossibleEndTime(changeDateTimeOpenDateDto.getCdtodReservationPossibleEndTime());
			changeDateTimeDto.setCdtSwitchingTime(changeDateTimeOpenDateDto.getCdtodSwitchingTime());
		}

		if (null == changeDateTimeDto.getCdtStartTime()) {
			errorMessage.setMessageId("Eapp5005");
			return false; // 営業開始時間設定なし
		}
		if (null == changeDateTimeDto.getCdtEndTime()) {
			errorMessage.setMessageId("Eapp5005");
			return false; // 営業終了時間設定なし
		}

		// 営業開始時間
		Calendar calStTime = GrDate.cnvTimestampTime2Calendar(reservDate, changeDateTimeDto.getCdtStartTime());

		// 営業終了時間
		Calendar calEdTime = GrDate.cnvTimestampTime2Calendar(reservDate, changeDateTimeDto.getCdtEndTime());

		// 終了時間が開始時間より前の場合は翌日にする
		if (calStTime.after(calEdTime))
			calEdTime.add(Calendar.DATE, 1);

		Calendar workTime = (Calendar) calEdTime.clone(); // 営業終了時刻までにサービスを完了させるための作業開始時刻
		if(calWorkingTime != null) {
			workTime.add(Calendar.HOUR_OF_DAY, -1 * calWorkingTime.get(Calendar.HOUR_OF_DAY));
			workTime.add(Calendar.MINUTE, -1 * calWorkingTime.get(Calendar.MINUTE));
			workTime.add(Calendar.SECOND, -1 * calWorkingTime.get(Calendar.SECOND));
		}

		Timestamp currentTs = GrDate.getSysTimestamp();
		boolean todayFlag = reservDate.equals(GrDate.rdownTimestamp(currentTs, "HOUR"));
		Calendar currentTime = GrDate.cnvTimestamp2Calendar(currentTs);
		Calendar rioTime = (Calendar) currentTime.clone();
		rioTime.add(Calendar.HOUR, psmReservationImpossibleOnTime);

		// 登録する予約の開始時間
		Calendar calRegistStTime = GrDate.cnvTimestamp2Calendar(reservTime);
		// 登録する予約の終了時間
		Calendar calRegistEdTime = (Calendar) calRegistStTime.clone();
		if(calWorkingTime != null) {
			calRegistEdTime.add(Calendar.HOUR_OF_DAY, calWorkingTime.get(Calendar.HOUR_OF_DAY));
			calRegistEdTime.add(Calendar.MINUTE, calWorkingTime.get(Calendar.MINUTE));
			calRegistEdTime.add(Calendar.SECOND, calWorkingTime.get(Calendar.SECOND));
		}

		// 当日 かつ 過去時間
		if (todayFlag && currentTime.after(calRegistStTime)) {
			errorMessage.setMessageId("Eapp5002");
			return false; // 過去時刻は予約不可能
		}

		// 営業時間が変更された形跡は無いが、ここでエラーチェックにヒットした。予約時間の選択で営業時間を参照してるので、ここでのチェックは外す
		/*
		 * // 予約開始時間 < 営業開始時間 if(calStTime.after(calRegistStTime)) {
		 * FacesMessageUtil.addErrorMessage("Eapp5006"); return false; }
		 */

		// 予約開始時間 ＋ サービス作業時間 ＞ 営業終了時間
		if (workTime.before(calRegistStTime)) {
			errorMessage.setMessageId("Eapp5007");
			return false;
		}

		// 当日 かつ 予約開始時間 < オンタイムから予約不可時間 <
		if (todayFlag && rioTime.after(calRegistStTime)) {
			String[] olist = new String[1];
			olist[0] = String.valueOf(psmReservationImpossibleOnTime);
			errorMessage.setMessageId("Eapp5027");
			errorMessage.setArgs(olist);
			return false; // オンタイムから予約不可時間
		}

		// 当日分の出勤レコード
		HaUserHolidayTimeDto[] workdayList = null;
		// 前日分の出勤レコード
		HaUserHolidayTimeDto[] beforeDateWorkdayList = null;

		// 勤怠管理が有効か判断
		boolean haUserAttendanceEnable = this.haUserHolidayLogic.isHaUserAttendanceEnable(companyCd);

		if (tantouId != null) {

			// 予約日「当日」分のシフト
			Date dtDate = null;
			try {
				dtDate = GrDate.timestampToDate(reservDate);
			} catch (ParseException e) {
			}
			workdayList = null;
			workdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd,
					hansokuUserDto.getHaUserId(), dtDate, dtDate);

			// 予約日「前日」分のシフト
			// （時間が翌日（24時以降）になる予約のため）
			Timestamp beforeDate = GrDate.addDate(reservDate, -1);
			try {
				dtDate = GrDate.timestampToDate(beforeDate);
			} catch (ParseException e) {
			}
			beforeDateWorkdayList = null;
			beforeDateWorkdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd,
					hansokuUserDto.getHaUserId(), dtDate, dtDate);

			if (!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(companyCd, officeCd, tantouId, reservDate,
					new Timestamp(calRegistStTime.getTimeInMillis()), new Timestamp(calRegistEdTime.getTimeInMillis()),
					workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {
				// 担当者の予約不可時間に該当する
				errorMessage.setMessageId("Eapp5009");
				return false;
			} else {

				// 担当者が他店へヘルプ中、またはヘルプユーザで予約不可
				if (!this.haUserHolidayLogic.helpStaffCheck(lstOtherHelpUser,
						new Timestamp(calRegistStTime.getTimeInMillis()),
						new Timestamp(calRegistEdTime.getTimeInMillis()), isHelpUser, lstHelpUser, reservDate)) {
					// 担当者の予約不可時間に該当する
					errorMessage.setMessageId("Eapp5009");
					return false;
				}
			}
		}
		// 値が0の場合は座席数指定なしと見なす(座席数による制限なし)
		int seatCount = this.getScSeatCount(companyCd, officeCd);
		if (reservMarginValue < seatCount) {
			seatCount -= reservMarginValue; // マージン数を減算
		}

		// 予約時間内の予約タイムリストを作成する
		Calendar startTime = (Calendar) calFastOpenTime.clone(); // 一週間で一番早い営業開始時刻
		Calendar endTime = (Calendar) calLateCloseTime.clone(); // 一週間で一番遅い営業終了時刻

		// 予約時間単位を取得
		if (rsvMinVal == null) {
			rsvMinVal = this.getResrvMinuteValue(companyCd, officeCd);
		}

		// 営業開始時刻の調整(分を予約時間単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / rsvMinVal) * rsvMinVal;
		if (0 < (stMm % rsvMinVal)) {
			diffMm += rsvMinVal;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		// 予約タイムリスト作成
		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();
		while (startTime.before(endTime)) {
			ReservationTimeDto timeTable = new ReservationTimeDto();

			timeTable.setDate(reservDate);
			timeTable.setStartTime(new Timestamp(startTime.getTimeInMillis()));

			startTime.add(Calendar.MINUTE, rsvMinVal); // 予約時間単位加算

			// 営業終了時刻は超えるかチェック
			if (startTime.after(endTime)) {
				timeTable.setEndTime(new Timestamp(endTime.getTimeInMillis())); // 営業終了時刻が終了時刻
			} else {
				timeTable.setEndTime(new Timestamp(startTime.getTimeInMillis()));
			}

			rsvTimeList.add(timeTable);
		}

		// バグ・障害 #3861 対応
		// 全スタッフの対応可能人数を算出。ただし、当日お休みのスタッフは除外
		List<HansokuUserDto> hansokuUserList = null;
		List<HansokuUserDto> hansokuUserList2 = null; //商品対応可能スタッフリスト
//		Integer attendanceStaff = 0;
		// 当日対応可能スタッフ
		// スタッフ取得の条件に対応可能商品を含めない（全予約と商品対応可能スタッフの対応可能人数を比較していたため、空きがあるのに予約が取れない）
		//doc\3.詳細設計\LiveMembers\スタッフ取得の条件に対応可能商品を含めない.xlsx
		// 指名無しの場合は商品対応できるスタッフが居るか確認
		if (hansokuUserDto == null) {

    		//利用コースチケットの商品IDリスト
    		List<String> courseTicketsGoodsIdList = new ArrayList<String>();
    		if (selectedSalesCourseTicketsDetailsDtoList != null) {
    			for(SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoList) {
    				courseTicketsGoodsIdList.add(salesCourseTicketsDetailsDto.getGoodsId());
    			}
    		}
    		//月額チケットのプロダクトID一覧
    		List<String> monthlyTicketsGoodsIdList = new ArrayList<String>();
        	if (selectedSalesMonthlyMembershipFeeTicketsDtoList != null) {
        			for(SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoList) {
        				monthlyTicketsGoodsIdList.add(salesMonthlyMembershipFeeTicketsDto.getGoodsId());
        		}
    		}


    		//予約商品（利用コースチケット含む）の商品IDリスト
    		List<String> reserveGoodsIdList = new ArrayList<String>();
    		if (goodsIdList != null) {
    			reserveGoodsIdList.addAll(goodsIdList);
    		}
    		if (courseTicketsGoodsIdList != null) {
    			reserveGoodsIdList.addAll(courseTicketsGoodsIdList);
    		}
    		if (monthlyTicketsGoodsIdList != null) {
    			reserveGoodsIdList.addAll(monthlyTicketsGoodsIdList);
    		}

			hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, reserveGoodsIdList, calStTime, calEdTime, true);
			hansokuUserList2 = hansokuUserList;
			if (hansokuUserList2 == null) hansokuUserList2 = new ArrayList<HansokuUserDto>();
			if (hansokuUserList == null || hansokuUserList.size() == 0) {
				hansokuUserList = new ArrayList<HansokuUserDto>();
			} else {
				hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calStTime, calEdTime, true);
			}
		} else {
			hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calStTime, calEdTime, true);
		}

		List<String> lmStaff = new ArrayList<String>();

		if (hansokuUserList != null) {

			for (HansokuUserDto haUserDto : hansokuUserList) {

				// 店員の予約不可チェックフラグ
				haUserDto.setNotImpossibleReserveDay(this.haUserHolidayLogic.isNotImpossibleReserveDate(companyCd,
						officeCd, haUserDto.getHaUserId(), reservDate));

				Date dtDate = null;
				try {
					dtDate = GrDate.timestampToDate(reservDate);
				} catch (ParseException e) {
				}

				// 予約日「当日」分のシフト
				haUserDto.setWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd,
						haUserDto.getHaUserId(), dtDate, dtDate));

				// 予約日「前日」分のシフトでチェックする
				// （時間が翌日（24時以降）になる予約のため）
				Timestamp beforeDate = GrDate.addDate(reservDate, -1);
				try {
					dtDate = GrDate.timestampToDate(beforeDate);
				} catch (ParseException e) {
				}

				// 前日分の出勤レコード
				haUserDto.setBeforeDateWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd,
						officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

				// 他店舗ヘルプ状況を取得する
				haUserDto.setLstOtherHelpUser(this.haUserHelpDao.selectListByOtherOfficeHelp(companyCd, officeCd,
						haUserDto.getHaUserId(), reservDate));

				// 自店舗ヘルプ担当者を取得する
				haUserDto.setLstHelpUser(this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd,
						haUserDto.getHaUserId(), reservDate));

				// 他店舗所属はヘルプユーザとみなす
				int eo = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, haUserDto.getHaUserId());
				haUserDto.setHelpUser(eo == 0 ? true : false);
			}

			int allStaffCapacity = 0; // 全スタッフ対応可能人数合計値
			int resrvCapacity = 0; // 担当者、指名なし 対応可能人数
			int attendanceStaff = 0; // 出勤スタッフ数

			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

				allStaffCapacity = 0;
				resrvCapacity = 0;
				attendanceStaff = 0;
				for (HansokuUserDto haUserDto : hansokuUserList) {
					// 店員の予約不可チェック
					if (haUserDto.isNotImpossibleReserveDay()) {

						if ((haUserDto.getReservationCapacity() > 0 && haUserDto.getReservationCapacityWeb() == null)
								|| haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0) {
							lmStaff.add(haUserDto.getHaUserId());
						}

						if (this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(companyCd, officeCd,
								haUserDto.getHaUserId(), reservDate, rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
								haUserDto.getWorkdayList(), haUserDto.getBeforeDateWorkdayList(),
								haUserAttendanceEnable)
								&& this.haUserHolidayLogic.helpStaffCheck(haUserDto.getLstOtherHelpUser(),
										rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(), haUserDto.isHelpUser(),
										haUserDto.getLstHelpUser(), reservDate)) {

							Integer tmpCapacity = 0;
							if (haUserDto.getReservationCapacityWeb() != null
									&& haUserDto.getReservationCapacityWeb() > 0) {
								tmpCapacity = haUserDto.getReservationCapacityWeb();
							} else {
								tmpCapacity = haUserDto.getReservationCapacity();
							}
							if (null != tmpCapacity && 0 < tmpCapacity) {
								resrvCapacity += tmpCapacity; // スタッフ 指名なし用
								// WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
								if (!(haUserDto.getReservationCapacityWeb() != null
										&& haUserDto.getReservationCapacityWeb() > 0)) {
									tmpCapacity -= reservMarginValue; // 予約マージン数を減算
								}
								if (1 > tmpCapacity) {
									tmpCapacity = 1; // マージン減算で0以下の場合は1とする
								}
								allStaffCapacity += tmpCapacity;

								//出勤スタッフ数インクリメント
								attendanceStaff++;
							}
							// 担当者休日の場合は除外
						}
					}

				}

				rsvTimeTbl.setAllStaffCapacity(allStaffCapacity);
				rsvTimeTbl.setResrvCapacity(resrvCapacity);
				rsvTimeTbl.setAttendanceStaff(attendanceStaff);
			}
//			hansokuUserList.clear();
//			hansokuUserList = null;

		}

		int allStaffCapacity = 0; // 全スタッフ対応可能人数合計値
		int resrvCapacity = 0; // 担当者、指名なし 対応可能人数

		// 予約年月日で開始時間以降の予約Dtoを取得 担当者は指定せず全予約を取得する
		List<ReservationDto> rsvDtoList = this.reservationDao.selectReservationByPeriod(companyCd, officeCd, null,
				reservDate, GrDate.calendarToTimestamp(calStTime), GrDate.calendarToTimestamp(calEdTime));
		rsvDtoList.addAll(this.tentativeReservationDao.selectReservationByPeriod(companyCd, officeCd, null, reservDate,
				GrDate.calendarToTimestamp(calStTime), GrDate.calendarToTimestamp(calEdTime)));
		Collections.sort(rsvDtoList, new ReservationComparator());

		//担当者自動振り分けフラグ取得
		boolean autoStaffAssignFlg = false;
		ReservationTextManagementDto reservationTextManagementDto = this.reservationTextManagementDao.selectById(companyCd, officeCd);
		if(reservationTextManagementDto != null) {
			autoStaffAssignFlg = reservationTextManagementDto.isAutoStaffAssignFlg();
		}
		// 担当者自動振分設定フラグ
		if (!HmConst.PARAM_ON
				.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING))) {
			autoStaffAssignFlg = false;
		}

		// 予約数カウント および 予約可否判定処理
		for (ReservationDto rsvDto : rsvDtoList) {

			// 予約スタッフ毎チェック処理
			Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
			Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

				allStaffCapacity = rsvTimeTbl.getAllStaffCapacity();
				resrvCapacity = rsvTimeTbl.getResrvCapacity();

				if (null != hansokuUserDto) {
					// 指名されたスタッフの対応可能人数
					// 指名された場合は全体の予約に対して対応可能人数でチェックするので、ここではWEB予約可能人数をセットしない
					resrvCapacity = hansokuUserDto.getReservationCapacity();
				} else {
					// 指名なしの対応可能人数
					if (resrvCapacity > notNominateCapacity && !(notNominateCapacity == 0 && autoStaffAssignFlg))
						resrvCapacity = notNominateCapacity; // 全スタッフの対応人数が指名無し枠数以上の場合（未設定枠数が0かつ担当者自動振分オンの場合は未設定枠数を使用しない）

					// 受付可能数の基準が席数でなく出勤スタッフ数に指定されてる場合
					if (hmCommonLogic.isStandardValueNotNominateCapcityStaff(companyCd)) {
						allStaffCapacity = rsvTimeTbl.getAttendanceStaff();
					}
				}
				if (1 > resrvCapacity) {
					// 対応可能人数が1未満の場合は予約不可
					allStaffCapacity = 0; // 全スタッフ対応可能人数合計値
					resrvCapacity = 0; // 担当者、指名なし 対応可能人数
				} else {

					// WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
					if (!(hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null
							&& hansokuUserDto.getReservationCapacityWeb() > 0)) {
						resrvCapacity -= reservMarginValue; // 予約マージン数を減算
					}

					if (1 > resrvCapacity) {
						resrvCapacity = 1; // マージン減算で0以下の場合は1とする
					}
				}
				// 予約タイムリストのチェック
				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

				// 予約数と座席数のチェック
				// 予約のリスト(rsvDtoList)は複数担当分のリストなので
				// メイン担当の予約だけチェックする（指名無しも）
				if (rsvDto.isMainReservationFlg()) {

					// 新規登録する予約開始から終了時間内だけチェックを行う。
					// (POSレジから予約登録すると制限数を超える場合がありえるため新規登録予約の時間以外のチェックは行わない)
					if ((calStart.equals(calRegistStTime)
							|| (calStart.before(calRegistStTime) && calEnd.after(calRegistStTime))
							|| (calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime))
							|| (calStart.after(calRegistStTime) && calStart.before(calRegistEdTime)
									&& calEnd.after(calRegistEdTime))
							|| (calEnd.equals(calRegistEdTime)))) {

						// 予約時間
						Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
						Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());

						// 登録済み予約時間内の予約タイムリストについてチェックする
						// (予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
						// (判定開始時刻 = 予約開始時刻 OR
						// (判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
						// (判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
						// (判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
						// (判定終了時刻 = 予約終了時刻))
						//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
						if ((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff())
								&& (calStart.equals(calRsvStTime)
										|| (calStart.before(calRsvStTime) && calEnd.after(calRsvStTime))
										|| (calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime))
								|| (calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime))
										|| (calEnd.equals(calRsvEdTime)))) {

							// 予約数加算
							rsvTimeTbl.addAllCount();

							//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
							if (rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) {

								if (0 < seatCount && seatCount <= rsvTimeTbl.getAllCount()) {
									// 座席数オーバー seatCount=0
									// は座席数制限なしと見なす(設定されることが前提)
									errorMessage.setMessageId("Eapp5010");
									return false;
								}
							}
						}
					}
				}

				// 新規登録する予約開始から終了時間内だけチェックを行う。
				// (POSレジから予約登録すると制限数を超える場合がありえるため新規登録予約の時間以外のチェックは行わない)
				if ((calStart.equals(calRegistStTime)
						|| (calStart.before(calRegistStTime) && calEnd.after(calRegistStTime))
						|| (calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime))
						|| (calStart.after(calRegistStTime) && calStart.before(calRegistEdTime)
								&& calEnd.after(calRegistEdTime))
						|| (calEnd.equals(calRegistEdTime)))) {

					// 登録済み予約時間内の予約タイムリストについてチェックする
					// (予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
					// (判定開始時刻 = 予約開始時刻 OR
					// (判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
					// (判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
					// (判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻)
					// OR
					// (判定終了時刻 = 予約終了時刻))
					//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
					if ((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff())
							&& (calStart.equals(calStaffStTime)
									|| (calStart.before(calStaffStTime) && calEnd.after(calStaffStTime))
									|| (calStart.after(calStaffStTime) && calEnd.before(calStaffEdTime))
									|| (calStart.after(calStaffStTime) && calStart.before(calStaffEdTime) && calEnd.after(calStaffEdTime))
									|| (calEnd.equals(calStaffEdTime)))) {

						rsvTimeTbl.addAllStaffCount(); // 予約スタッフ数加算

						if (rsvDto.getTantouId() == null || lmStaff.contains(rsvDto.getTantouId())) {
							rsvTimeTbl.addLmStaffCount();	// LiveMembers予約可能スタッフ予約数
						}

						if (null == tantouId) {
							if (null == rsvDto.getTantouId())
								rsvTimeTbl.addStaffCount(); // 担当スタッフ(スタッフ未定)予約数加算
						} else if (tantouId.equals(rsvDto.getTantouId())) {
							rsvTimeTbl.addStaffCount(); // 担当スタッフ予約数加算

							// WEB予約もしくはイーサロンの場合（WEB予約に分別せず全予約数で可否判断）
							if (rsvDto.isWebRegFlg() || hmCommonLogic.isCustomizeESALON(companyCd)) {
								rsvTimeTbl.addStaffCountWeb(); // 担当スタッフ予約数（WEB予約件数の確認用）加算
							}
						}

						//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
						if (rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) {
							if (resrvCapacity <= rsvTimeTbl.getStaffCount()) {
								// 対応可能人数制限オーバー
								errorMessage.setMessageId("Eapp5009");
								return false;

							} else if (hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null
									&& hansokuUserDto.getReservationCapacityWeb() > 0
									&& hansokuUserDto.getReservationCapacityWeb() <= rsvTimeTbl.getStaffCountWeb()) {
								// WEB予約可能人数を超えた
								errorMessage.setMessageId("Eapp5009");
								return false;

							} else if (allStaffCapacity <= rsvTimeTbl.getLmStaffCount()) {

								// WEB予約可能人数が設定されていれば、全スタッフの対応可能人数（マージ引いた分）を超えていても予約可
								if (!(hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null
										&& hansokuUserDto.getReservationCapacityWeb() > 0)) {
									// 指名なしを含む全予約数が全スタッフ対応可能人数を越えた
									errorMessage.setMessageId("Eapp5009");
									return false;
								}
							}
						}
					}

				}

				if (calStart.after(calStaffEdTime)) {
					break; // 次の予約チェックへ
				}
			} // End of for 予約タイムリスト
		} // End of for 予約毎のチェック

		//指名あり 予約が埋まっているのに予約が入った(#2183)
		//時間ごとに予約スタッフ数合計と対応可能人数合計のチェック
		if (hansokuUserDto != null ) {

			Calendar calStart = null;
			Calendar calEnd = null;
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

				// 予約タイムリストのチェック
				calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

				// 新規登録する予約開始から終了時間内だけチェックを行う。
				if ((calStart.equals(calRegistStTime)
						|| (calStart.before(calRegistStTime) && calEnd.after(calRegistStTime))
						|| (calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime))
						|| (calStart.after(calRegistStTime) && calStart.before(calRegistEdTime) && calEnd.after(calRegistEdTime))
						|| (calEnd.equals(calRegistEdTime)))) {

					if (rsvTimeTbl.isReservation() && rsvTimeTbl.getAllStaffCapacity() <= rsvTimeTbl.getLmStaffCount()) {
						errorMessage.setMessageId("Eapp5009");
						return false;
					}
				}
			}
		}

		//対応不可能商品のチェック
		//チケット#2258の対応
		ReservationTimeDto reservationTimeDto = new ReservationTimeDto();
		reservationTimeDto.setReservStatus(ReservStatus.OK);
		reservationTimeDto.setStartTime(reservTime);
		List<ReservationTimeDto> targetTimeList = new ArrayList<ReservationTimeDto>();
		targetTimeList.add(reservationTimeDto);
		this.checkNoHandleGoods(companyCd, officeCd, reservDate
				,calStTime, calEdTime
				,calWorkingTime, goodsIdList
				,targetTimeList);
		for (ReservationTimeDto dto : targetTimeList) {
			if (!dto.isReservation()) {
				errorMessage.setMessageId("Eapp5009");
				return false;
			}
		}

		if (this.hmCommonLogic.isCustomizeFiNCFit(companyCd)) {
			if (tantouId == null) {
				Calendar st = null;
				int rclm = 0;	//LiveMember予約可能数
				int cnt1 = 0;	//スタッフ毎5分毎予約件数
				int cnt2 = 0;	//スタッフ毎予約時間内予約件数
				int cnt3 = 0;	//予約時間内予約可能残数
				//スタッフ毎に予約時間内の予約可能数の残りを出して合計するループ
				for (HansokuUserDto haUserDto : hansokuUserList2) {
					rclm = 0;
					cnt1 = 0;
					if (haUserDto.getReservationCapacityWeb() != null) {
						rclm = haUserDto.getReservationCapacityWeb();
					} else if (haUserDto.getReservationCapacity() != null) {
						rclm = haUserDto.getReservationCapacity();
					}
					if (rclm == 0) {
						continue;
					}
					st = (Calendar)calRegistStTime.clone();
					//スタッフ毎に予約時間内の予約件数出すをループ
					while (st.compareTo(calRegistEdTime) < 0) {
						cnt2 = 0;
						//スタッフ毎に5分毎の予約数を出すループ
						for (ReservationDto rsvDto : rsvDtoList) {
							if (rsvDto.getTantouId() == null) {
								continue;
							}
							if (haUserDto.getHaUserId().equals(rsvDto.getTantouId()) && rsvDto.isWebRegFlg()) {	//対象はLM枠（オレンジ）の予約のみ
								Calendar calRST = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
								Calendar calRET = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());
								if (st.compareTo(calRST) > 0 && st.compareTo(calRET) < 0) {
									cnt2++;
								}
							}
						}
						if (cnt1 < cnt2) {
							cnt1 = cnt2;
						}
						st.add(Calendar.MINUTE, 5);
					}
					//スタッフ毎に予約時間内の予約可能残数を足す
					cnt3 += rclm - cnt1;
				}
				st = (Calendar)calRegistStTime.clone();
				cnt1 = 0;
				//担当者未設定を対象に予約時間内の予約件数を出すループ
				while (st.compareTo(calRegistEdTime) < 0) {
					cnt2 = 0;
					//スタッフ毎に5分毎の予約数を出すループ
					for (ReservationDto rsvDto : rsvDtoList) {
						if (rsvDto.getTantouId() != null) {
							continue;
						}
						Calendar calRST = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
						Calendar calRET = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());
						if (st.compareTo(calRST) >= 0 && st.compareTo(calRET) < 0) {
							cnt2++;
						}
					}
					if (cnt1 < cnt2) {
						cnt1 = cnt2;
					}
					st.add(Calendar.MINUTE, 5);
				}
				//担当者未設定の予約数が予約可能残数を超えている場合エラーにする。
				if (cnt3 <= cnt1) {
					errorMessage.setMessageId("Eapp5009");
					return false;
				}
			}
		}

		// 特定機材により予約状況を可否を判定する
		if (!this.isSpecificEquipmentCheck(rsvTimeList, companyCd, officeCd, reservDate, calStTime, calEdTime,
				calRegistStTime, calRegistEdTime, rsvGdsGroupList, selectedSalesCourseTicketsDetailsDtoList, selectedSalesMonthlyMembershipFeeTicketsDtoList)) {
			// 特定機材数超過
			errorMessage.setMessageId("Eapp5010");
			return false;
		}

		// 最低施術間隔のチェック
		String limitDate = this.medicalIntervalManageLogic.checkMedicalInterval(companyCd, kaiinNo, goodsIdList, selectedSalesCourseTicketsDetailsDtoList, selectedSalesMonthlyMembershipFeeTicketsDtoList, GrDate.timestampToStr(reservDate, "yyyyMMdd"));
		if (limitDate != null) {
			errorMessage.setMessageId("Eapp5034");
			errorMessage.setArgs(new Object[]{GrDate.dateToStr(GrDate.strToDate3(limitDate, "yyyyMMdd"), "M月d日")});
			return false;
		}

		//コースチケット有効期限チェック
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		//コースチケット有効期限処理フラグを取得
		boolean courseTicketsTreatExpirationFlg = posSystemManageCompanyDto.isCourseTicketsTreatExpirationFlg();
		if(courseTicketsTreatExpirationFlg == true && selectedSalesCourseTicketsDetailsDtoList != null) {
			//有効期限切れチェック用フラグ
			boolean expiredFlag = false;
			//有効期限切れのコースチケットがあればexpiredFlagをtrue
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoList) {
				//予約日 < 有効期限日なら正数、予約日 > 有効期限日なら負数を返す
				int limitDateDiff = GrDate.compareToTimestamp(salesCourseTicketsDetailsDto.getLimitDate(),reservDate);
				if (salesCourseTicketsDetailsDto.getLimitDate() != null && limitDateDiff < 0 ) {
					expiredFlag = true;
				}
			}
			if(expiredFlag == true){
				//有効期限が切れている
				errorMessage.setMessageId("Eapp5010");
				return false;
			}
		}

		return true;
	}

	/**
	 * 一時会員予約番号から一時予約件数取得
	 *
	 * @param 一時会員予約番号
	 * @return 件数
	 */
	public Integer selectTempReservCount(Integer tempRegistNum) {
		return this.tempReservDao.selectCountById(tempRegistNum);
	}

	/**
	 * 一時会員予約番号から一時予約取得
	 *
	 * @param 一時会員予約番号
	 * @return 顧客一時会員予約Dto
	 */
	public TemporaryReservationDto selectTempReserv(Integer tempRegistNum) {
		return this.tempReservDao.selectById(tempRegistNum);
	}

	/**
	 * 一時予約データ削除
	 *
	 * @param 顧客一時会員予約Dto
	 */
	public void deleteTempReserv(TemporaryReservationDto temporaryReservationDto) {
		this.tempReservDao.delete(temporaryReservationDto);
	}

	/**
	 * 指定日より前の一時予約データ削除
	 *
	 * @param 顧客一時会員予約Dto
	 */
	public void deleteOldTempReserv(Timestamp timestamp) {
		this.tempReservDao.deleteByTimestamp(timestamp);
	}

	/**
	 * 一時会員予約番号から一時予約詳細取得
	 *
	 * @param 一時会員予約番号
	 * @return 顧客一時会員予約Dtoリスト
	 */
	public List<TemporaryReservationDetailsDto> selectTempReservDetails(Integer tempRegistNum) {
		return this.tempReservDetailDao.selectByTemporaryNo(tempRegistNum);
	}

	/**
	 * 一時会員予約番号から一時予約詳細データ削除
	 *
	 * @param 顧客一時会員予約Dto
	 */
	public void deleteTempReservDetails(Integer tempRegistNum) {
		this.tempReservDetailDao.deleteById(tempRegistNum);
	}

	/**
	 * 一時会員予約番号から一時予約詳細取得
	 *
	 * @param 一時会員予約番号
	 * @return 顧客一時会員予約Dtoリスト
	 */
	public void deleteOldTempReservDetails(Timestamp timestamp) {
		this.tempReservDetailDao.deleteByTimestamp(timestamp);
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
	 * 予約特定機材インサート（コースチケット）
	 *
	 * @param reservationDto
	 * @param reservationDetailsDto
	 * @param reservationDetailsCd
	 * @param kokyakuCd
	 */
	private void insertCourseTicketsReservationSpecificEquipment(ReservationDto reservationDto,
			SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto, Integer kokyakuCd) {

		// 最大予約特定機材コードを取得
		Integer reservationSpecificEquipmentCd = this.reservationSpecificEquipmentDao
				.selectMaxReservationSpecificEquipmentCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(),
						reservationDto.getTermId(), reservationDto.getReservationCd());

		// 使用する特定機材を取得する
		List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsIdRoundNo(
				salesCourseTicketsDetailsDto.getCompanyCd(), salesCourseTicketsDetailsDto.getOfficeCd(),
				salesCourseTicketsDetailsDto.getGoodsId(), salesCourseTicketsDetailsDto.getSalesRoundNo());

		// 使用する特定機材ごとにデータを作成してインサートする
		for (GoodsSpecificEquipmentDto gse : gseList) {

			ReservationSpecificEquipmentDto rse = new ReservationSpecificEquipmentDto();

			reservationSpecificEquipmentCd++;

			// 会社コード
			rse.setCompanyCd(reservationDto.getCompanyCd());
			// 店舗コード
			rse.setOfficeCd(reservationDto.getOfficeCd());
			// 端末ID
			rse.setTermId(reservationDto.getTermId());
			// 予約コード
			rse.setReservationCd(reservationDto.getReservationCd());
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
			rse.setReservationDetailsCd(null);
			// 販売チケット番号
			rse.setSalesCourseTicketsNo(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo());
			// コースチケット施術回数
			rse.setRoundNo(salesCourseTicketsDetailsDto.getSalesRoundNo());

			this.reservationSpecificEquipmentDao.insert(rse);

		}

	}

	/**
	 * 予約専用装備インサート（月間チケット）
	 *
	 * @param reservationDto
	 * @param reservationDetailsDto
	 * @param reservationDetailsCd
	 * @param kokyakuCd
	 */
	private void insertMonthlyTicketsReservationSpecificEquipment(ReservationDto reservationDto,
			SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto, Integer kokyakuCd) {

		// 最大予約特定機材コードを取得
		Integer reservationSpecificEquipmentCd = this.reservationSpecificEquipmentDao
				.selectMaxReservationSpecificEquipmentCd(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(),
						reservationDto.getTermId(), reservationDto.getReservationCd());

		// 使用する特定機材を取得する
		List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsIdMmfgdRoundNo(
				salesMonthlyMembershipFeeTicketsDto.getCompanyCd(), salesMonthlyMembershipFeeTicketsDto.getOfficeCd(),
				salesMonthlyMembershipFeeTicketsDto.getGoodsId(), salesMonthlyMembershipFeeTicketsDto.getOrgRoundNo());

		// 使用する特定機材ごとにデータを作成してインサートする
		for (GoodsSpecificEquipmentDto gse : gseList) {

			ReservationSpecificEquipmentDto rse = new ReservationSpecificEquipmentDto();

			reservationSpecificEquipmentCd++;

			// 会社コード
			rse.setCompanyCd(reservationDto.getCompanyCd());
			// 店舗コード
			rse.setOfficeCd(reservationDto.getOfficeCd());
			// 端末ID
			rse.setTermId(reservationDto.getTermId());
			// 予約コード
			rse.setReservationCd(reservationDto.getReservationCd());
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
			rse.setReservationDetailsCd(null);
			// 販売チケット番号（null固定）
			rse.setSalesCourseTicketsNo(null);
			// コースチケット施術回数（0固定）
			rse.setRoundNo(0);

			rse.setSmmftOfficeCd(salesMonthlyMembershipFeeTicketsDto.getOfficeCd());
			rse.setSmmftTermId(salesMonthlyMembershipFeeTicketsDto.getTermId());
			rse.setSmmftSmmfgNo(salesMonthlyMembershipFeeTicketsDto.getSmmfgNo());
			rse.setSmmftRegistKbn(salesMonthlyMembershipFeeTicketsDto.getRegistKbn());
			rse.setSmmftSmmfpNo(salesMonthlyMembershipFeeTicketsDto.getSmmfpNo());
			rse.setSmmftSmmftNo(salesMonthlyMembershipFeeTicketsDto.getSmmftNo());
			rse.setSmmftOrgRoundNo(salesMonthlyMembershipFeeTicketsDto.getOrgRoundNo());

			this.reservationSpecificEquipmentDao.insert(rse);

		}

	}

	/**
	 * 特定機材により予約状況を可否を判定する
	 *
	 * @param rsvTimeList
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param calCdtStTime
	 * @param calCdtEdTime
	 * @param rsvGdsGroupList
	 * @return
	 */
	private boolean isSpecificEquipmentCheck(List<ReservationTimeDto> rsvTimeList, Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Calendar calCdtStTime, Calendar calCdtEdTime, Calendar calRegistStTime,
			Calendar calRegistEdTime, List<RsvGoodsGroupDto> rsvGdsGroupList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoList,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoList) {

		// 店舗の特定機材数量を取得する
		List<SpecificEquipmentQuantityDto> seqList = this.specificEquipmentQuantityDao.selectByOfficeCd(companyCd,
				officeCd);

		// 店舗の特定機材数量を超えたフラグ
		boolean limitFlg = false;

		// 今回予約で使用する特定機材の機材ID
		Set<Integer> equipmentIdSet = new HashSet<Integer>();

		// 店舗の特定機材数量から今回予約する分を引く
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGdsGroupList) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				// ｺｰｽﾁｹｯﾄ/ﾁｬｰｼﾞﾁｹｯﾄ/月会費チケットはﾁｪｯｸしない
				if (rsvGdsDto.getGoodsCheck() != null && rsvGdsDto.getGoodsCheck().booleanValue()
						&& !HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(rsvGdsDto.getGdsTicketKbn())
						&& !HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(rsvGdsDto.getGdsTicketKbn())
						&& !HmConst.GDS_TICKET_KBN_MONTHLY_SUBSCRIPTION_TICKET.equals(rsvGdsDto.getGdsTicketKbn())) {

					// 選択商品から使用する特定機材を取得する
					List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao
							.selectByOfficeCdGoodsId(companyCd, officeCd, rsvGdsDto.getGoodsId());

					for (GoodsSpecificEquipmentDto gse : gseList) {
						for (SpecificEquipmentQuantityDto seq : seqList) {
							if (gse.getEquipmentId().equals(seq.getEquipmentId())) {
								// 店舗の特定機材に登録されている特定機材だけを使用対象にする
								equipmentIdSet.add(gse.getEquipmentId());
								// 店舗の特定機材数量を-1する
								seq.setSeqEquipmentQuantity(seq.getSeqEquipmentQuantity() - 1);
								if (seq.getSeqEquipmentQuantity() < 0) {
									// 今回の予約のみで店舗の特定機材数量を超える
									limitFlg = true;
								}
								break;
							}
						}
						if (limitFlg)
							break;
					}

				}
				if (limitFlg)
					break;
			}
			if (limitFlg)
				break;
		}

		// コースチケット
		// 店舗の特定機材数量から今回予約する分を引く
		if (selectedSalesCourseTicketsDetailsDtoList != null) {
			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : selectedSalesCourseTicketsDetailsDtoList) {

				// 選択施術から使用する特定機材を取得する
				List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsIdRoundNo(
						companyCd, officeCd, salesCourseTicketsDetailsDto.getGoodsId(),
						salesCourseTicketsDetailsDto.getSalesRoundNo());

				for (GoodsSpecificEquipmentDto gse : gseList) {
					for (SpecificEquipmentQuantityDto seq : seqList) {
						if (gse.getEquipmentId().equals(seq.getEquipmentId())) {
							// 店舗の特定機材に登録されている特定機材だけを使用対象にする
							equipmentIdSet.add(gse.getEquipmentId());
							// 店舗の特定機材数量を-1する
							seq.setSeqEquipmentQuantity(seq.getSeqEquipmentQuantity() - 1);
							if (seq.getSeqEquipmentQuantity() < 0) {
								// 今回の予約のみで店舗の特定機材数量を超える
								limitFlg = true;
							}
							break;
						}
					}
					if (limitFlg)
						break;
				}

			}
		}

		// 毎月のチケット
		// 店舗の特定機材数量から今回予約する分を引く
		if (selectedSalesMonthlyMembershipFeeTicketsDtoList != null) {
			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : selectedSalesMonthlyMembershipFeeTicketsDtoList) {

				// 選択施術から使用する特定機材を取得する
				List<GoodsSpecificEquipmentDto> gseList = this.goodsSpecificEquipmentDao.selectByOfficeCdGoodsIdMmfgdRoundNo(
						companyCd, officeCd, salesMonthlyMembershipFeeTicketsDto.getGoodsId(),
						salesMonthlyMembershipFeeTicketsDto.getOrgRoundNo());

				for (GoodsSpecificEquipmentDto gse : gseList) {
					for (SpecificEquipmentQuantityDto seq : seqList) {
						if (gse.getEquipmentId().equals(seq.getEquipmentId())) {
							// 店舗の特定機材に登録されている特定機材だけを使用対象にする
							equipmentIdSet.add(gse.getEquipmentId());
							// 店舗の特定機材数量を-1する
							seq.setSeqEquipmentQuantity(seq.getSeqEquipmentQuantity() - 1);
							if (seq.getSeqEquipmentQuantity() < 0) {
								// 今回の予約のみで店舗の特定機材数量を超える
								limitFlg = true;
							}
							break;
						}
					}
					if (limitFlg)
						break;
				}

			}
		}

		// 今回の予約のみで店舗の特定機材数量を超える場合
		if (limitFlg) {

			// 特定機材数超過
			return false;

		}

		List<Integer> equipmentIdList = new ArrayList<Integer>(Arrays.asList(equipmentIdSet.toArray(new Integer[0])));
		// 特定機材を使用しない場合は抜ける
		if (equipmentIdList == null || equipmentIdList.size() == 0) {
			return true;
		}

		// 予約年月日で開始時間以降の予約特定機材Dtoを取得 担当者は指定せず全予約を取得する（今回の予約で使用する特定機材に関連するデータのみ）
		List<ReservationSpecificEquipmentDto> rseDtoList = this.reservationSpecificEquipmentDao
				.selectReservationSpecificEquipmentByPeriod(companyCd, officeCd, null, reservationDate,
						GrDate.calendarToTimestamp(calCdtStTime), GrDate.calendarToTimestamp(calCdtEdTime), null, null,
						null, equipmentIdList);

		// 予約数カウント および 予約可否判定処理
		for (ReservationSpecificEquipmentDto rseDto : rseDtoList) {
			// 予約毎チェック処理
			Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rseDto.getRseStartTime());
			Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rseDto.getRseEndTime());

			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
				// 予約タイムリストのチェック
				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

				// 新規登録する予約開始から終了時間内だけチェックを行う。
				// (POSレジから予約登録すると制限数を超える場合がありえるため新規登録予約の時間以外のチェックは行わない)
				if ((calStart.equals(calRegistStTime)
						|| (calStart.before(calRegistStTime) && calEnd.after(calRegistStTime))
						|| (calStart.after(calRegistStTime) && calEnd.before(calRegistEdTime))
						|| (calStart.after(calRegistStTime) && calStart.before(calRegistEdTime)
								&& calEnd.after(calRegistEdTime))
						|| (calEnd.equals(calRegistEdTime)))) {

					// 登録済み予約時間内の予約タイムリストについてチェックする
					if (rsvTimeTbl.isReservation() && (calStart.equals(calRsvStTime)
							|| (calStart.before(calRsvStTime) && calEnd.after(calRsvStTime))
							|| (calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime))
							|| (calStart.after(calRsvStTime) && calStart.before(calRsvEdTime)
									&& calEnd.after(calRsvEdTime))
							|| (calEnd.equals(calRsvEdTime)))) {

						Integer cnt = 0;
						if (rsvTimeTbl.getSpecificEquipmentCount().containsKey(rseDto.getEquipmentId())) {
							// すでに機材IDのデータが存在する場合は-1する
							cnt = rsvTimeTbl.getSpecificEquipmentCount().get(rseDto.getEquipmentId());
							cnt--;
							rsvTimeTbl.getSpecificEquipmentCount().put(rseDto.getEquipmentId(), cnt);
						} else {
							// まだ機材IDのデータがない場合、店舗の特定機材数量から取得し-1する
							for (SpecificEquipmentQuantityDto seq : seqList) {
								if (rseDto.getEquipmentId().equals(seq.getEquipmentId())) {
									cnt = seq.getSeqEquipmentQuantity();
									break;
								}
							}
							cnt--;
							rsvTimeTbl.getSpecificEquipmentCount().put(rseDto.getEquipmentId(), cnt);
						}

						// 特定機材数量がマイナスになったら特定機材数超過にする
						if (cnt < 0) {
							if (rsvTimeTbl.isReservation()) {
								// 特定機材数超過
								return false;
							}
						}

					}

				}

				if (calStart.after(calRsvEdTime)) {
					break; // 次の予約チェックへ
				}
			} // End of for 予約タイムリスト
		} // End of for 予約毎のチェック

		return true;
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

	/***
	 * 販促ユーザ情報を取得する。
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return List 販促ユーザリスト
	 */
	public List<HansokuUserDto> getHansokuUserDtoList(Integer companyCd, Integer officeCd, List<String> goodsIdList) {

		/*
		 * Hmml01001Logic.getHansokuUserDataListにもほぼ同じ処理があるので修正する場合は確認してください。
		 */

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdOrderDsp(companyCd, officeCd, goodsIdList, null, null);

		// ヘルプ担当スタッフを取得する
		// 予約可能期間を取得する
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
		Date startDate = GrDate.getSysDate();
		Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);
		List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUser(
				companyCd, officeCd, goodsIdList, startDate, endDate, true);
		for (HansokuUserDto helpStaff : lstHelpStaff) {
			String userId = helpStaff.getHaUserId();

			// 重複する場合は追加しない
			if (isSameStaff(userId, hansokuUserDtoList)) continue;

			// 追加
			hansokuUserDtoList.add(helpStaff);
		}

		List<HansokuUserDto> returnHansokuUserDtoList = new ArrayList<HansokuUserDto>();

		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
			// 予約対応可能人数が1以上の店員のみ設定する
			Integer reservationCapacity = hansokuUserDto.getReservationCapacity();
			if(null != reservationCapacity && 0 < reservationCapacity) {
				returnHansokuUserDtoList.add(hansokuUserDto);
			}
		}

		Collections.sort(
				returnHansokuUserDtoList,
				new Comparator<HansokuUserDto>() {
					@Override
					public int compare(HansokuUserDto dto1, HansokuUserDto dto2) {
						Integer priority1 = dto1.getReservationWebPriority();
						if(priority1 == null)priority1 = 1000;
						Integer priority2 = dto2.getReservationWebPriority();
						if(priority2 == null)priority1 = 1000;
						int compare = priority1.compareTo(priority2);
						if(compare == 0) {
							compare = dto1.getHaUserId().compareTo(dto2.getHaUserId());
						}
						return compare;
					}
				}
			);

		return returnHansokuUserDtoList;
	}

	/**
	 * リストの中に同じユーザIDのスタッフがいるか判断する
	 * @param haUserId 販促ユーザID
	 * @param lstHansokuUser 販促ユーザリスト
	 * @return
	 */
	private boolean isSameStaff(String haUserId, List<HansokuUserDto> lstHansokuUser) {
		if(null == haUserId || "".equals(haUserId)) return true;
		for(HansokuUserDto dtoHansokuUser : lstHansokuUser) {
			if(dtoHansokuUser.getHaUserId().equals(haUserId)) return true;
		}
		return false;
	}

	/**
	 * 指名無しでの予約で
	 * 作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
	 * @param companyCd
	 * @param officeCd
	 * @param reservDate
	 * @param reservTime
	 * @param calWorkingTime
	 * @param calFastOpenTime
	 * @param calLateCloseTime
	 * @param rsvGdsGroupList
	 * @param goodsIdList
	 * @param selectedSalesCourseTicketsDetailsDtoList
	 * @param selectedSalesMonthlyMembershipFeeTicketsDtoList
	 * @param kaiinNo
	 * @param calCdtStTime
	 * @param calCdtEdTime
	 * @return
	 * @throws ParseException
	 */
	public boolean isHansokuUserReservationCheck(
			Integer companyCd, Integer officeCd, Timestamp reservDate,
			Timestamp reservTime, Calendar calWorkingTime, Calendar calFastOpenTime, Calendar calLateCloseTime,
			List<RsvGoodsGroupDto> rsvGdsGroupList, List<String> goodsIdList,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoList,
			List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoList, String kaiinNo,
			Calendar calCdtStTime, Calendar calCdtEdTime) throws ParseException {

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);

		//スタッフごとに予約可能かチェックする
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

			//エラーメッセージ
			ErrorMessageDto errorMessage = new ErrorMessageDto();

			// 予約可能判定処理
			if(this.isReservationCheck(companyCd, officeCd, hansokuUserDto.getHaUserId(), reservDate,
							reservTime, calWorkingTime, calFastOpenTime, calLateCloseTime, rsvGdsGroupList,
							goodsIdList, selectedSalesCourseTicketsDetailsDtoList,
							selectedSalesMonthlyMembershipFeeTicketsDtoList, kaiinNo, null, errorMessage)) {
				//予約可能
				return true;
			}

		}

		//誰も対応できない
		return false;
	}

	/**
	 * 選択された商品のリストを取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemList(List<RsvGoodsGroupDto> rsvCourseTicketItems, List<RsvGoodsGroupDto> rsvMMTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		if(null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemList.add(reservationDetailsDto);
					}
				}
			}
		}

		if(null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemList.add(reservationDetailsDto);
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		return serviceItemList;
	}
}
