/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.PDiscountTicketDao;
import jp.co.groony.hm.dao.PDiscountTicketTmpDao;
import jp.co.groony.hm.dao.ReservationMemoDao;
import jp.co.groony.hm.dao.SalesTmpDao;
import jp.co.groony.hm.dao.TentativeReservationDetailsDao;
import jp.co.groony.hm.dao.WaitingCancelReservationDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationMemoDto;
import jp.co.groony.hm.dto.ReservationSpecificEquipmentDto;
import jp.co.groony.hm.dto.ReservationStaffDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.hm.dto.WaitingCancelReservationDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約確認 ロジック
 *
 * @author shirokawa
 *
 */
public class Hmma02800Logic extends Hmma028RegistReservationLogic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 予約メモDAO
	 */
	public ReservationMemoDao reservationMemoDao;

	/**
	 * 一時売上DAO
	 */
	public SalesTmpDao salesTmpDao;

	/**
	 * 売上割引券DAO
	 */
	public PDiscountTicketDao pDiscountTicketDao;

	/**
	 * 一時売上割引券DAO
	 */
	public PDiscountTicketTmpDao pDiscountTicketTmpDao;

	/**
	 * 休日DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * キャンセル待ち予約DAO
	 */
	public WaitingCancelReservationDao waitingCancelReservationDao;

	/**
	 * 汎用マスタDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 仮予約Dao
	 */
	public TentativeReservationDetailsDao tentativeReservationDetailsDao;

	/**
	 * 過去の担当者名
	 */
	public static final String PAST_STAFF_NAME = "過去の担当者";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 予約日一覧取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<Integer> selectReservationDate(Integer companyCd, Integer officeCd, Integer year, Integer month) {
		return this.reservationDao.selectReservationDate(companyCd, officeCd, year, month);
	}

	/**
	 * 予約メモ登録日一覧取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<Integer> selectReservationMemoDate(Integer companyCd, Integer officeCd, Integer year, Integer month) {
		return this.reservationMemoDao.selectReservationMemoDate(companyCd, officeCd, year, month);
	}

	/**
	 * 予約メモ取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	public ReservationMemoDto selectReservationMemo(Integer companyCd, Integer officeCd, Timestamp reservationDate) {
		return this.reservationMemoDao.selectById(companyCd, officeCd, reservationDate);
	}

	/**
	 * 予約メモ設定
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param memoText
	 * @param haUserId
	 * @return
	 */
	public int setReservationMemo(Integer companyCd, Integer officeCd, Timestamp reservationDate, String memoText,
			String haUserId) {

		int cnt;

		ReservationMemoDto rMemo = this.reservationMemoDao.selectById(companyCd, officeCd, reservationDate);

		if (rMemo == null) {

			rMemo = new ReservationMemoDto();

			rMemo.setCompanyCd(companyCd);
			rMemo.setOfficeCd(officeCd);
			rMemo.setReservationDate(reservationDate);
			rMemo.setMemoText(memoText);
			rMemo.setRegUser(haUserId);
			rMemo.setRegDate(GrDate.getSysTimestamp());
			rMemo.setUpdUser(haUserId);
			rMemo.setTimestamp(GrDate.getSysTimestamp());

			cnt = this.reservationMemoDao.insert(rMemo);

		} else {

			rMemo.setMemoText(memoText);
			rMemo.setUpdUser(haUserId);

			cnt = this.reservationMemoDao.update(rMemo);

		}

		return cnt;

	}

	/**
	 * POS管理(会社単位)の契約書機能有効フラグを取得する
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isContractEnableFlg(Integer companyCd) {

		PosSystemManageCompanyDto psmc = this.posSystemManageCompanyDao.selectById(companyCd);
		return (psmc != null) ? psmc.isContractEnableFlg() : false;

	}

	/**
	 * 予約時間単位分毎に調整
	 *
	 * @return
	 */
	public Timestamp roundMin(Timestamp timestamp, int reservationUnitTime) {

		if (timestamp == null) {
			return null;
		}

		int minutes = Integer.valueOf(GrDate.timestampToStr(timestamp, "mm"));
		timestamp = GrDate.addMinuteTimestamp(timestamp, -minutes);

		minutes+=(reservationUnitTime/2);
		if (minutes % reservationUnitTime != 0) {
			minutes = minutes / reservationUnitTime;
			minutes = minutes * reservationUnitTime;
		}
		return GrDate.addMinuteTimestamp(timestamp, minutes);
	}

	/**
	 * 予約取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public ReservationDto getReservationDto(Integer companyCd, Integer officeCd, String termId, Long reservationCd) {
		return this.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 予約施術担当者のリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ReservationStaffDto> getReservationStaffDtoList(Integer companyCd, Integer officeCd, String termId,
			Long reservationCd) {
		return this.reservationStaffDao.selectByReservationCdWithDelete(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 予約詳細のリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ReservationDetailsDto> getReservationDetailsDtoList(Integer companyCd, Integer officeCd, String termId,
			Long reservationCd) {
		return this.reservationDetailsDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 予約コースチケットのリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd,
			String termId, Long reservationCd) {
		return this.salesCourseTicketsDetailsDao.selectByreservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 予約月会費のリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoList(Integer companyCd, Integer officeCd,
			String termId, Long reservationCd) {
		return this.salesMonthlyMembershipFeeTicketsDao.selectByreservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 予約特定機材のリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public List<ReservationSpecificEquipmentDto> getReservationSpecificEquipmentDtoList(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd) {
		return this.reservationSpecificEquipmentDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 予約施術担当者の登録
	 *
	 * @param reservationStaffDto
	 */
	public void insertReservationStaff(ReservationStaffDto reservationStaffDto) {
		this.reservationStaffDao.insert(reservationStaffDto);
	}

	/**
	 * 予約施術担当者の更新
	 *
	 * @param reservationStaffDto
	 */
	public void updateReservationStaff(ReservationStaffDto reservationStaffDto) {
		this.reservationStaffDao.update(reservationStaffDto);
	}

	/**
	 * 予約の更新
	 *
	 * @param reservationDto
	 */
	public void updateReservation(ReservationDto reservationDto) {
		this.reservationDao.update(reservationDto);
	}

	/**
	 * 予約詳細の更新
	 *
	 * @param reservationDetailsDto
	 */
	public void updateReservationDetails(ReservationDetailsDto reservationDetailsDto) {
		this.reservationDetailsDao.update(reservationDetailsDto);
	}

	/**
	 * 予約特定機材の更新
	 *
	 * @param reservationSpecificEquipmentDto
	 */
	public void updateReservationSpecificEquipment(ReservationSpecificEquipmentDto reservationSpecificEquipmentDto) {
		this.reservationSpecificEquipmentDao.update(reservationSpecificEquipmentDto);
	}

	/**
	 * 予約スタッフの件数取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public int getReservationStaffCount(Integer companyCd, Integer officeCd, String termId, Long reservationCd) {
		return this.reservationStaffDao.selectCountByReservationCd(companyCd, officeCd, termId, reservationCd);
	}

	/**
	 * 販促スタッフ、ヘルプスタッフの一覧を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param viewKbn
	 *            予約表の種類
	 * @return
	 * @throws Exception
	 */
	private List<HansokuUserExpReservationDto> selectHansokuHelpStaffList(Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Timestamp startTime, String viewKbn) throws Exception {

		boolean holidayFlg = true;
		Timestamp reservationDateTo = null;
		// スタッフ別VIEW
		if (this.isStaffView(viewKbn)) {
			// スタッフの休日を見ない（期間中全てが休日のスタッフを対象外としたいが、レアなのでやめた）
			holidayFlg = false;
			// 対象期間で検索。
			reservationDateTo = staffViewDispDateTo(reservationDate);
		}

		// 担当者一覧取得
		List<HansokuUserExpReservationDto> trList = this.hansokuUserExpReservationDao.selectPosTermTantou(companyCd,
				officeCd, reservationDate, holidayFlg);

		// ヘルプ担当者一覧取得
		List<HansokuUserExpReservationDto> trHelpList = this.hansokuUserExpReservationDao.selectHelpTantou(companyCd,
				officeCd, reservationDate, reservationDateTo);

		// Date targetDate;

		// try {
		// targetDate= GrDate.timestampToDate(reservationDate);

		for (HansokuUserExpReservationDto trhelpDto : trHelpList) {
			String userId = trhelpDto.getHaUserId();

			// ヘルプの場合は元店舗の休日・シフトは見ない。
			// // ヘルプ日が休日の場合は追加しない
			// //（スタッフ別VIEWでは、期間中全てが休日のスタッフを対象外としたいが、レアなのでやめた）
			// if (!this.isStaffView(viewKbn)) {
			// List<HaUserHelpDto> lstHelpUser =
			// this.haUserHelpDao.selectListByHelpDateTerm(
			// companyCd, officeCd, userId, targetDate, targetDate);
			// boolean blAllHoliday = true;
			// for(HaUserHelpDto helpDto : lstHelpUser) {
			// // 所属店舗を取得する
			// OfficeDto officeDto = officeDao.selectByUserId(companyCd,
			// userId);
			// if(null == officeDto) break;
			//
			// // 休日でない場合はループを抜ける
			// if(this.haUserHolidayLogic.isNotImpossibleReserveDate(
			// companyCd, officeDto.getOfficeCd(), userId,
			// helpDto.getHelpDate())) {
			// blAllHoliday = false;
			// break;
			// }
			// }
			// if(blAllHoliday) continue;
			// }

			// 重複する場合は追加しない
			if (isSameStaff(userId, trList))
				continue;

			trhelpDto.setHelpFlg(true);
			trList.add(trhelpDto);
		}
		// } catch (ParseException e) {
		// // Dateへの型変換に失敗した場合は担当者一覧へのHelp担当の追加は行わない
		// }

		// 担当者の予約一覧初期化
		for (HansokuUserExpReservationDto trDto : trList) {
			trDto.setReservationItems(new ArrayList<ReservationDto>());
			trDto.setTentativeCnt(0);
		}

		return trList;
	}

	/**
	 * 割引有無の判断 salesDto.isNonDiscount()のコピー
	 *
	 * @param rDiscountAll
	 * @param pDiscountTicketExistsFlg
	 * @return
	 */
	private boolean isSalesNonDiscount(Integer rDiscountAll, boolean pDiscountTicketExistsFlg) {

		if (rDiscountAll == null || (!pDiscountTicketExistsFlg && rDiscountAll == 0)) {
			return true;
		} else if (pDiscountTicketExistsFlg && rDiscountAll == 0) {
			return true;
		} else if (rDiscountAll != 0) {
			return false;
		} else {
			return false;
		}
	}

	/**
	 * 予約情報の追加取得、スタッフと予約の紐付け
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param viewKbn
	 * @param trList
	 * @param rList
	 * @param refDiscountFlg
	 *            true 売上で登録された割引を参照する（Eサロン用）
	 * @return
	 * @throws Exception
	 */
	public List<HansokuUserExpReservationDto> staffListSetting(Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Timestamp startTime, String viewKbn, List<HansokuUserExpReservationDto> trList,
			List<ReservationDto> rList, boolean refDiscountFlg) throws Exception {

		// 過去の担当者の番号
		Integer oldTantouCnt = 1;

		// 予約を担当者一覧に設定する
		for (ReservationDto rDto : rList) {

			// 表示ラインにはnullを入れておく
			rDto.setDispLine(null);

			// 予約詳細（商品名含む）リスト取得
			List<ReservationDetailsDto> reservationServiceList = null;
			if (rDto.isTentativeFlg()) {
				// 仮予約
				reservationServiceList = this.reservationDetailsDao.selectGoodsByTentativeReservation(
						rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(), false);
			} else {
				reservationServiceList = this.reservationDetailsDao.selectGoodsByReservation(rDto.getCompanyCd(),
						rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(), false);
			}

			// 商品名が存在したら商品グループ名にコピー
			for (ReservationDetailsDto rdDto : reservationServiceList) {
				if (true != GrStr.isBlank(rdDto.getGoodsName()))
					rdDto.setGoodsGroupName(rdDto.getGoodsName());
			}

			// 仮予約ではないときコースチケットを取得する
			if (!rDto.isTentativeFlg()) {
				// コースチケット
				reservationServiceList = addCourseTicketsDetails(reservationServiceList, rDto);
			}

			// 仮予約ではないとき月会費を取得する
			if (!rDto.isTentativeFlg()) {
				// 月会費
				reservationServiceList = addMonthlyMembershipFeeTickets(reservationServiceList, rDto);
			}

			rDto.setReservationDetailsItems(reservationServiceList);

			// 担当一覧に予約を設定
			boolean tantouFlg = false;
			for (HansokuUserExpReservationDto trDto : trList) {

				boolean idEquals = false;
				// 標準VIEW、商品部門別VIEW
				if (this.isNormalView(viewKbn) || this.isGoodsSectionView(viewKbn)) {
					idEquals = rDto.getTantouId().equals(trDto.getHaUserId());
				} else if (this.isStaffView(viewKbn)) {
					// スタッフ別VIEW
					int stat = GrDate.compareToTimestamp(GrDate.rdownTimestamp(rDto.getReservationDate(), "HOUR"),
							GrDate.rdownTimestamp(trDto.getReservationDate(), "HOUR"));
					if (stat == 0) {
						idEquals = true;
					}
				}

				if (idEquals) {

					// 仮予約の数を保持する
					if (rDto.isTentativeFlg()) {
						trDto.setTentativeCnt(trDto.getTentativeCnt() + 1);
					}
					//対応可能人数 = LiveMembers予約可能人数 の場合にWEB予約フラグをtrueにする。00-3920
					if (trDto.getReservationCapacity() != null && trDto.getReservationCapacity().equals(trDto.getReservationCapacityWeb())) {
						rDto.setWebRegFlg(true);
					}
					trDto.addReservation(rDto);
					tantouFlg = true;
					break;
				}
			}

			if (refDiscountFlg) {
				/*
				 * if(rDto.isCompletedFlag()){ SalesDto salesDto =
				 * salesDao.selectByIdForReservation(companyCd, officeCd,
				 * rDto.getSalTermId(), rDto.getSalesNo()); if(salesDto !=
				 * null){ salesDto.setDiscountTicketDetails(pDiscountTicketDao.
				 * selectByIdSalesNo(companyCd, officeCd, rDto.getSalTermId(),
				 * rDto.getSalesNo())); }
				 *
				 * if(salesDto == null ||
				 * (salesDto.getDiscountTicketDetails().size() == 0 &&
				 * salesDto.getSalDiscountAll() == 0)){
				 * rDto.setSettingDiscountFlg(false);
				 * rDto.setDiscountFlg(false); }else
				 * if(salesDto.getDiscountTicketDetails().size() > 0 &&
				 * salesDto.getSalDiscountAll() == 0){
				 * rDto.setSettingDiscountFlg(true); rDto.setDiscountFlg(false);
				 * }else{ rDto.setSettingDiscountFlg(true);
				 * rDto.setDiscountFlg(true); } }else{ SalesTmpDto salesTmpDto =
				 * salesTmpDao.selectById(companyCd, officeCd, rDto.getTermId(),
				 * rDto.getReservationCd()); if(salesTmpDto != null){
				 * salesTmpDto.setDiscountTicketDetails(pDiscountTicketTmpDao.
				 * selectByIdSalSaveNo(companyCd, officeCd,
				 * salesTmpDto.getSalTermId(), salesTmpDto.getSalSaveNo())); }
				 *
				 * if(salesTmpDto == null){// ||
				 * (salesTmpDto.getDiscountTicketDetails().size() == 0 &&
				 * salesTmpDto.getSalDiscountAll() == 0)){
				 * rDto.setSettingDiscountFlg(false);
				 * rDto.setDiscountFlg(false); }else
				 * if(salesTmpDto.getSalDiscountAll() ==
				 * 0){//salesTmpDto.getDiscountTicketDetails().size() > 0 &&
				 * salesTmpDto.getSalDiscountAll() == 0){
				 * rDto.setSettingDiscountFlg(true); rDto.setDiscountFlg(false);
				 * }else{ rDto.setSettingDiscountFlg(true);
				 * rDto.setDiscountFlg(true); } }
				 */

				// 割引未設定
				if (rDto.getrDiscountAll() == null
						|| (!rDto.ispDiscountTicketExistsFlg() && rDto.getrDiscountAll() == 0)) {
					rDto.setSettingDiscountFlg(false);
					rDto.setDiscountFlg(false);
				} else {

					rDto.setSettingDiscountFlg(true);

					// 割引なし
					if (isSalesNonDiscount(rDto.getrDiscountAll(), rDto.ispDiscountTicketExistsFlg())) {
						rDto.setDiscountFlg(false);
					} else {
						// 割引あり
						rDto.setDiscountFlg(true);
					}
				}
			}

			// 標準VIEW、商品部門別VIEW
			if (this.isNormalView(viewKbn) || this.isGoodsSectionView(viewKbn)) {
				// 予約の担当者が担当者一覧に無かった場合
				if (!tantouFlg) {
					// まず販促ユーザテーブルから検索
					HansokuUserExpReservationDto trDto = this.hansokuUserExpReservationDao.selectById(companyCd,
							rDto.getTantouId());

					if (trDto != null) {
						// 販促ユーザテーブルに存在していればその名前を一覧に追加し、予約にも設定する
						trDto.setKakoTantouFlg(true);
						trDto.addReservation(rDto);
						trDto.setTentativeCnt(0);
						trList.add(trDto);
					} else {
						// 販促ユーザテーブルに存在しなければ「過去の担当者x」として一覧に追加
						trDto = new HansokuUserExpReservationDto();
						trDto.setHaUserId(rDto.getTantouId());
						trDto.setHaUserName(PAST_STAFF_NAME + oldTantouCnt.toString());
						oldTantouCnt++;
						// 予約行しか表示しないように予約対応可能人数は「0」を設定する
						trDto.setReservationCapacity(0);
						trDto.setKakoTantouFlg(true);

						trDto.addReservation(rDto);
						trDto.setTentativeCnt(0);

						// 一覧に「過去の担当者x」を追加
						trList.add(trDto);

					}
				}
			}

		}

		// 予約の表示ライン設定
		for (HansokuUserExpReservationDto trDto : trList) {
			// int viewSize = trDto.getReservationCapacity() +
			// trDto.getTentativeCnt();
			int viewSize = trDto.getReservationCapacity();

			// WEB予約とWEB予約以外で登録した予約を分けて、別々に表示位置を設定する（WEB予約が上、WEB予約以外で登録した予約は下に表示）
			if (trDto.getReservationCapacityWeb() != null && trDto.getReservationCapacityWeb() > 0) {

				int reservationCapacityWeb = trDto.getReservationCapacityWeb();

				// WEB予約用
				List<ReservationDto> webList = new ArrayList<ReservationDto>();
				// WEB予約以外(POS、予約管理で登録した予約)
				List<ReservationDto> manageList = new ArrayList<ReservationDto>();

				// 予約全体の枠数
				List<ReservationDto> allLineList = new ArrayList<ReservationDto>();
				for (ReservationDto reservationDto : trDto.getReservationItems()) {
					allLineList.add(reservationDto.clone());
				}
				allLineList = this.setLine(allLineList, startTime, viewSize, 0);
				int maxAllLine = 0;
				for (ReservationDto reservationDto : allLineList) {
					if (reservationDto.getDispLine() != null && maxAllLine < reservationDto.getDispLine() + 1) {
						maxAllLine = reservationDto.getDispLine() + 1;
					}
				}
				allLineList = null;
				if (maxAllLine < viewSize) {
					maxAllLine = viewSize;
				}

				// 予約をWEB予約とWEB予約以外に分ける
				for (ReservationDto reservationDto : trDto.getReservationItems()) {
					if (reservationDto.isWebRegFlg()) {
						webList.add(reservationDto);
					} else {
						manageList.add(reservationDto);
					}
				}

				// WEB予約の同時刻最大数
				List<ReservationDto> webLineList = new ArrayList<ReservationDto>();
				for (ReservationDto reservationDto : webList) {
					webLineList.add(reservationDto.clone());
				}
				webLineList = this.setLine(webLineList, startTime, reservationCapacityWeb, 0);
				int maxWebLine = 0;
				for (ReservationDto reservationDto : webLineList) {
					if (reservationDto.getDispLine() != null && maxWebLine < reservationDto.getDispLine() + 1) {
						maxWebLine = reservationDto.getDispLine() + 1;
					}
				}

				// WEB予約以外の同時刻最大数
				List<ReservationDto> manageLineList = new ArrayList<ReservationDto>();
				for (ReservationDto reservationDto : manageList) {
					manageLineList.add(reservationDto.clone());
				}
				manageLineList = this.setLine(manageLineList, startTime, viewSize - reservationCapacityWeb, 0);
				int maxManageLine = 0;
				for (ReservationDto reservationDto : manageLineList) {
					if (reservationDto.getDispLine() != null && maxManageLine < reservationDto.getDispLine() + 1) {
						maxManageLine = reservationDto.getDispLine() + 1;
					}
				}
				manageLineList = null;

				// 予約表のWEB予約枠
				trDto.setWebFrameLimit(reservationCapacityWeb);

				trDto.setReservationItems(new ArrayList<ReservationDto>());

				// WEB予約以外の開始位置
				int manageStartLine = 0;
				// WEB予約の同時刻最大数がWEB予約可能人数を超えていなければ、WEB予約可能人数から開始
				if (maxWebLine <= reservationCapacityWeb) {
					manageStartLine = reservationCapacityWeb;
					// 超えていれば、予約全体の枠数-WEB予約以外の同時刻最大数
				} else {
					manageStartLine = maxWebLine;
				}

				// 予約表のWEB予約枠として保持
				trDto.setWebFrameLimit(manageStartLine);

				// WEB予約の場合は0行目から開始。
				trDto.getReservationItems().addAll(this.setLine(webList, startTime, manageStartLine, 0));

				// 通常枠のサイズ
				int nomalFrameLine = 0;
				if (maxManageLine <= viewSize - reservationCapacityWeb) {
					nomalFrameLine = viewSize - reservationCapacityWeb;
				} else {
					nomalFrameLine = maxManageLine;
				}

				// 通常予約はWEB予約の下に表示
				trDto.getReservationItems()
						.addAll(this.setLine(manageList, startTime, nomalFrameLine, manageStartLine));

				// 同時刻最大数が対応可能人数を超えている
				if ((maxManageLine > viewSize - reservationCapacityWeb) || (maxWebLine > reservationCapacityWeb)) {

					// 枠のサイズを変更
					viewSize = nomalFrameLine + manageStartLine;

					// 以下、WEB予約可能人数を超える予約が入った場合に枠を広げるように変更したので不要になったからコメント
					/*
					 * //WEB予約可能人数が設定されている場合ずらす if (reservationCapacityWeb > 0)
					 * { Map<ReservationDto, Integer> dispLineMap = new
					 * HashMap<ReservationDto, Integer>(); for (ReservationDto
					 * rDto1: trDto.getReservationItems()) { if
					 * (rDto1.isWebRegFlg()) { continue; } int cnt = 0; int
					 * webcnt = 0; int line = -1; for (ReservationDto rDto2:
					 * trDto.getReservationItems()) { if (( //開始1 >= 開始2 and 終了1
					 * <= 終了2 (rDto1.getReservationStartTime().compareTo(rDto2.
					 * getReservationStartTime()) >= 0 &&
					 * rDto1.getReservationEndTime().compareTo(rDto2.
					 * getReservationEndTime()) <= 0) || //開始1 <= 開始2 and 終了1 >=
					 * 終了2 (rDto1.getReservationStartTime().compareTo(rDto2.
					 * getReservationStartTime()) >= 0 &&
					 * rDto1.getReservationEndTime().compareTo(rDto2.
					 * getReservationEndTime()) <= 0) || //開始1 >= 開始2 and 開始1 <
					 * 終了2 (rDto1.getReservationStartTime().compareTo(rDto2.
					 * getReservationStartTime()) >= 0 &&
					 * rDto1.getReservationStartTime().compareTo(rDto2.
					 * getReservationEndTime()) < 0) || //終了1 > 開始2 and 終了1 <=
					 * 終了2 (rDto1.getReservationEndTime().compareTo(rDto2.
					 * getReservationStartTime()) > 0 &&
					 * rDto1.getReservationEndTime().compareTo(rDto2.
					 * getReservationEndTime()) <= 0) ) && rDto2.getDispLine()
					 * != line) { line = rDto2.getDispLine(); if
					 * (rDto2.isWebRegFlg()) { webcnt++; } else { cnt++; } } }
					 * if (cnt > viewSize - reservationCapacityWeb) {
					 * //通常予約が通常予約枠を超えているのでWEB予約枠に上げる dispLineMap.put(rDto1,
					 * rDto1.getDispLine() - (maxWebLine - webcnt)); } else if
					 * (cnt > viewSize - maxWebLine) {
					 * //WEB予約同時刻最大数がWEB予約可能人数を超えたので通常予約枠にはみ出している
					 * //はみ出して下がった分を上げる。 dispLineMap.put(rDto1,
					 * rDto1.getDispLine() - (maxWebLine -
					 * reservationCapacityWeb)); } else if (webcnt <=
					 * reservationCapacityWeb) {
					 * //WEB予約同時刻最大数がWEB予約可能人数を超えたので通常予約枠にはみ出している
					 * //はみ出して下がった分を上げる。 dispLineMap.put(rDto1,
					 * rDto1.getDispLine() - (maxWebLine -
					 * reservationCapacityWeb)); } } for(Object obj :
					 * dispLineMap.keySet()) { ReservationDto rDto =
					 * (ReservationDto)obj;
					 * rDto.setDispLine((Integer)dispLineMap.get(rDto)); }
					 * dispLineMap = null; }
					 */
					trDto.setFrameMissMatch(true);
				} else {

					trDto.setFrameMissMatch(false);
				}

			} else {

				trDto.setReservationItems(this.setLine(trDto.getReservationItems(), startTime, viewSize, 0));

				trDto.setFrameMissMatch(true);
			}

			// 行数設定
			int lines = 0;
			for (ReservationDto reDto : trDto.getReservationItems()) {
				if (reDto.getDispLine() != null && lines < reDto.getDispLine() + 1) {
					lines = reDto.getDispLine() + 1;
				}
			}
			if (lines < viewSize) {
				lines = viewSize;
			}
			trDto.setRsvDspLines(lines);

			Timestamp targetDate = null;
			// 標準VIEW、商品部門別VIEW
			if (this.isNormalView(viewKbn) || this.isGoodsSectionView(viewKbn)) {
				targetDate = reservationDate;
			} else if (this.isStaffView(viewKbn)) {
				// スタッフ別VIEW
				targetDate = trDto.getReservationDate();
			}
			// 休日予約不可フラグの設定
			trDto.setImpossibleReserveDate(this.haUserHolidayLogic.isNotImpossibleReserveDate(companyCd, officeCd,
					trDto.getHaUserId(), targetDate));

		}

		return trList;
	}

	/**
	 * 担当者一覧とその予約一覧を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param viewKbn
	 * @param startTime
	 * @param refDiscountFlg
	 *            true 売上で登録された割引を参照する（Eサロン用）
	 * @param opKarteDispFlag カルテ帯表示フラグ
	 * @return
	 * @throws Exception
	 */
	public List<HansokuUserExpReservationDto> selectTantouReservation(Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Timestamp startTime, String viewKbn, Integer sectionCd, boolean refDiscountFlg, boolean opKarteDispFlag, boolean mrihaRsvMemoCustomizeFlg)
			throws Exception {

		// 担当者一覧
		List<HansokuUserExpReservationDto> trList = this.selectHansokuHelpStaffList(companyCd, officeCd,
				reservationDate, startTime, viewKbn);

		// 予約一覧取得
		List<ReservationDto> rList = this.reservationDao.selectReservation(companyCd, officeCd, reservationDate,
				startTime, false, sectionCd, refDiscountFlg, opKarteDispFlag, mrihaRsvMemoCustomizeFlg);

		// 仮予約を取得する
		List<ReservationDto> rTentativeList = this.reservationDao.selectTentativeReservation(companyCd, officeCd,
				reservationDate, startTime, false, sectionCd);
		rTentativeList = this.setAbbreviateName(rTentativeList);

		// 仮予約を含める
		rList.addAll(rTentativeList);

		// 予約情報の追加取得、スタッフと予約の紐付け
		this.staffListSetting(companyCd, officeCd, reservationDate, startTime, viewKbn, trList, rList, refDiscountFlg);

		return trList;
	}

	/**
	 * サービスの略称を設定する。
	 * @param rTentativeList
	 * @return
	 */
	private List<ReservationDto> setAbbreviateName(List<ReservationDto> rTentativeList) {
		if (rTentativeList != null) {
			String abbreviateName = null;
			for (ReservationDto rDto: rTentativeList) {
				abbreviateName = "";
				List<String> goodsNameList = tentativeReservationDetailsDao.selectByTReservationCd(
						rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getReservationCd());
				if (goodsNameList != null) {
					for (String goodsName: goodsNameList) {
						if (!GrStr.isBlank(abbreviateName)) {
							abbreviateName = abbreviateName + "、";
						}
						abbreviateName = abbreviateName + goodsName;
					}
				}
				rDto.setAbbreviateName(abbreviateName);
			}
		}
		return rTentativeList;
	}

	/**
	 * 担当者未設定予約一覧の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param sectionCd
	 * @param refDiscountFlg
	 *            true 売上で登録された割引を参照する（Eサロン用）
	 * @param opKarteDispFlag カルテ帯表示フラグ
	 * @return
	 * @throws Exception
	 */
	public List<ReservationDto> selectNotSetReservation(Integer companyCd, Integer officeCd, Timestamp reservationDate,
			Timestamp startTime, Integer sectionCd, boolean refDiscountFlg, boolean opKarteDispFlag, boolean mrihaRsvMemoCustomizeFlg) throws Exception {

		// 予約一覧取得
		List<ReservationDto> rList = this.reservationDao.selectReservation(companyCd, officeCd, reservationDate,
				startTime, true, sectionCd, refDiscountFlg, opKarteDispFlag, mrihaRsvMemoCustomizeFlg);

		// 仮予約を取得する
		List<ReservationDto> rTentativeList = this.reservationDao.selectTentativeReservation(companyCd, officeCd,
				reservationDate, startTime, true, sectionCd);
		rTentativeList = this.setAbbreviateName(rTentativeList);

		// 仮予約を含める
		rList.addAll(rTentativeList);

		for (ReservationDto rDto : rList) {
			// 表示ラインにはnullを入れておく
			rDto.setDispLine(null);

			if (refDiscountFlg) {

				// 割引未設定
				if (rDto.getrDiscountAll() == null
						|| (!rDto.ispDiscountTicketExistsFlg() && rDto.getrDiscountAll() == 0)) {
					rDto.setSettingDiscountFlg(false);
					rDto.setDiscountFlg(false);
				} else {

					rDto.setSettingDiscountFlg(true);

					// 割引なし
					if (isSalesNonDiscount(rDto.getrDiscountAll(), rDto.ispDiscountTicketExistsFlg())) {
						rDto.setDiscountFlg(false);
					} else {
						// 割引あり
						rDto.setDiscountFlg(true);
					}
				}
			}

			// 予約詳細取得
			List<ReservationDetailsDto> reservationServiceList = null;
			if (rDto.isTentativeFlg()) {
				// 仮予約
				reservationServiceList = this.reservationDetailsDao.selectGoodsByTentativeReservation(
						rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(), false);
			} else {
				reservationServiceList = this.reservationDetailsDao.selectGoodsByReservation(rDto.getCompanyCd(),
						rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(), false);

				// コースチケット
				reservationServiceList = addCourseTicketsDetails(reservationServiceList, rDto);

				// 月会費
				reservationServiceList = addMonthlyMembershipFeeTickets(reservationServiceList, rDto);
			}
			rDto.setReservationDetailsItems(reservationServiceList);
		}

		// 予約の表示ライン設定（予約対応可能人数は5固定） + 仮予約
		rList = this.setLine(rList, startTime, 5 + rTentativeList.size(), 0);

		return rList;

	}

	/**
	 * reservationServiceListにrDtoで予約したコースチケット利用を追加
	 *
	 * @param reservationServiceList
	 * @param rDto
	 * @return
	 */
	private List<ReservationDetailsDto> addCourseTicketsDetails(List<ReservationDetailsDto> reservationServiceList,
			ReservationDto rDto) {

		List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = salesCourseTicketsDetailsDao
				.selectByreservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(),
						rDto.getReservationCd());
		if (salesCourseTicketsDetailsDtoList != null && salesCourseTicketsDetailsDtoList.size() > 0) {

			if (reservationServiceList == null) {
				reservationServiceList = new ArrayList<ReservationDetailsDto>();
			}

			SalesCourseTicketsDetailsDto preDto = salesCourseTicketsDetailsDtoList.get(0);
			// 施術名
			String ctdName = "";

			for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : salesCourseTicketsDetailsDtoList) {

				if (preDto.getOfficeCd().equals(salesCourseTicketsDetailsDto.getOfficeCd())
						&& preDto.getTermId().equals(salesCourseTicketsDetailsDto.getTermId())
						&& preDto.getSalesCourseTicketsNo()
								.equals(salesCourseTicketsDetailsDto.getSalesCourseTicketsNo())) {
					if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getCtdName())) {

						if (GrStr.isBlank(ctdName)) {

							ctdName += salesCourseTicketsDetailsDto.getCtdName();
						} else {

							ctdName += "、" + salesCourseTicketsDetailsDto.getCtdName();
						}
					}
				} else {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
					// 会社コード
					reservationDetailsDto.setCompanyCd(preDto.getCompanyCd());
					// オフィスコード
					reservationDetailsDto.setOfficeCd(preDto.getReserveOfficeCd());
					// 端末ID
					reservationDetailsDto.setTermId(preDto.getReserveTermId());
					// 予約コード
					reservationDetailsDto.setReservationCd(preDto.getReservationCd());
					// 商品グループ
					reservationDetailsDto.setGoodsGroup(preDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(preDto.getGoodsId());

					if (!GrStr.isBlank(ctdName)) {
						ctdName = "[" + ctdName + "]";
					}
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(preDto.getGoodsName() + ctdName);
					// 商品名
					reservationDetailsDto.setGoodsName(preDto.getGoodsName() + ctdName);

					reservationServiceList.add(reservationDetailsDto);

					ctdName = "";

					if (!GrStr.isBlank(salesCourseTicketsDetailsDto.getCtdName())) {

						if (GrStr.isBlank(ctdName)) {

							ctdName += salesCourseTicketsDetailsDto.getCtdName();
						} else {

							ctdName += "、" + salesCourseTicketsDetailsDto.getCtdName();
						}
					}
				}

				preDto = salesCourseTicketsDetailsDto;
			}

			ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
			// 会社コード
			reservationDetailsDto.setCompanyCd(preDto.getCompanyCd());
			// オフィスコード
			reservationDetailsDto.setOfficeCd(preDto.getReserveOfficeCd());
			// 端末ID
			reservationDetailsDto.setTermId(preDto.getReserveTermId());
			// 予約コード
			reservationDetailsDto.setReservationCd(preDto.getReservationCd());
			// 商品グループ
			reservationDetailsDto.setGoodsGroup(preDto.getGoodsGroup());
			// 商品ID
			reservationDetailsDto.setGoodsId(preDto.getGoodsId());

			if (!GrStr.isBlank(ctdName)) {
				ctdName = "[" + ctdName + "]";
			}
			// 商品グループ名
			reservationDetailsDto.setGoodsGroupName(preDto.getGoodsName() + ctdName);
			// 商品名
			reservationDetailsDto.setGoodsName(preDto.getGoodsName() + ctdName);

			reservationServiceList.add(reservationDetailsDto);

		}

		return reservationServiceList;
	}

	/**
	 * reservationServiceListにrDtoで予約した月会費利用を追加
	 *
	 * @param reservationServiceList
	 * @param rDto
	 * @return
	 */
	private List<ReservationDetailsDto> addMonthlyMembershipFeeTickets(List<ReservationDetailsDto> reservationServiceList,
			ReservationDto rDto) {

		List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList = salesMonthlyMembershipFeeTicketsDao
				.selectByreservationCd(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(),
						rDto.getReservationCd());
		if (salesMonthlyMembershipFeeTicketsDtoList != null && salesMonthlyMembershipFeeTicketsDtoList.size() > 0) {

			if (reservationServiceList == null) {
				reservationServiceList = new ArrayList<ReservationDetailsDto>();
			}

			SalesMonthlyMembershipFeeTicketsDto preDto = salesMonthlyMembershipFeeTicketsDtoList.get(0);
			// 施術名
			String smmfgName = "";

			for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : salesMonthlyMembershipFeeTicketsDtoList) {

				if (preDto.getOfficeCd().equals(salesMonthlyMembershipFeeTicketsDto.getOfficeCd())
						&& preDto.getTermId().equals(salesMonthlyMembershipFeeTicketsDto.getTermId())) {
					if (!GrStr.isBlank(salesMonthlyMembershipFeeTicketsDto.getSmmfgName())) {

						if (GrStr.isBlank(smmfgName)) {

							smmfgName += salesMonthlyMembershipFeeTicketsDto.getSmmfgName();
						} else {

							smmfgName += "、" + salesMonthlyMembershipFeeTicketsDto.getSmmfgName();
						}
					}
				} else {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
					// 会社コード
					reservationDetailsDto.setCompanyCd(preDto.getCompanyCd());
					// オフィスコード
					reservationDetailsDto.setOfficeCd(preDto.getReserveOfficeCd());
					// 端末ID
					reservationDetailsDto.setTermId(preDto.getReserveTermId());
					// 予約コード
					reservationDetailsDto.setReservationCd(preDto.getReservationCd());

					if (!GrStr.isBlank(smmfgName)) {
						smmfgName = "[" + smmfgName + "]";
					}
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(preDto.getGoodsName() + smmfgName);
					// 商品名
					reservationDetailsDto.setGoodsName(preDto.getGoodsName() + smmfgName);

					reservationServiceList.add(reservationDetailsDto);

					smmfgName = "";

					if (!GrStr.isBlank(salesMonthlyMembershipFeeTicketsDto.getSmmfgName())) {

						if (GrStr.isBlank(smmfgName)) {

							smmfgName += salesMonthlyMembershipFeeTicketsDto.getSmmfgName();
						} else {

							smmfgName += "、" + salesMonthlyMembershipFeeTicketsDto.getSmmfgName();
						}
					}
				}

				preDto = salesMonthlyMembershipFeeTicketsDto;
			}

			ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();
			// 会社コード
			reservationDetailsDto.setCompanyCd(preDto.getCompanyCd());
			// オフィスコード
			reservationDetailsDto.setOfficeCd(preDto.getReserveOfficeCd());
			// 端末ID
			reservationDetailsDto.setTermId(preDto.getReserveTermId());
			// 予約コード
			reservationDetailsDto.setReservationCd(preDto.getReservationCd());

			if (!GrStr.isBlank(smmfgName)) {
				smmfgName = "[" + smmfgName + "]";
			}
			// 商品グループ名
			reservationDetailsDto.setGoodsGroupName(preDto.getGoodsName() + smmfgName);
			// 商品名
			reservationDetailsDto.setGoodsName(preDto.getGoodsName() + smmfgName);

			reservationServiceList.add(reservationDetailsDto);

		}

		return reservationServiceList;
	}

	/**
	 * 対象期間で予約が登録されているスタッフのリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param userIdList
	 *            対象外のスタッフ
	 * @return
	 */
	private List<HansokuUserExpReservationDto> getReservationStaffList(Integer companyCd, Integer officeCd,
			String reservationDateFrom, String reservationDateTo, List<String> userIdList) {

		return this.hansokuUserExpReservationDao.selectReservationStaff(companyCd, officeCd, reservationDateFrom,
				reservationDateTo, userIdList);
	}

	/**
	 * 日ごと未設定の対応可能人数（スタッフ別VIEWで使用）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	public HashMap<Integer, Integer> getScNotNominateCapacityMap(Integer companyCd, Integer officeCd,
			Timestamp reservationDate) {

		// 日ごと未設定の対応可能人数（スタッフ別VIEWで使用）
		HashMap<Integer, Integer> scNotNominateCapacityMap = null;

		// 期間内で未設定枠が有る
		SeatCountDto seatCountDto = null;
		for (int i = 0; i < STAFF_VIEW_DISP_DAYS; i++) {
			seatCountDto = null;
			seatCountDto = this.seatCountDao.selectSeat(companyCd, officeCd,
					timestamp2Date(GrDate.addDate(reservationDate, i)));
			if (seatCountDto != null && seatCountDto.getScNotNominateCapacity() > 0) {
				if (scNotNominateCapacityMap == null) {
					scNotNominateCapacityMap = new HashMap<Integer, Integer>();
				}
				scNotNominateCapacityMap.put(i, seatCountDto.getScNotNominateCapacity());
			}
		}

		return scNotNominateCapacityMap;
	}

	/**
	 * 期間内で対象スタッフの予約件数を取得する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime
	 * @return
	 */
	private int getCountReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId,
			String reservationDateFrom, String reservationDateTo, Timestamp startTime) {
		return this.reservationDao.selectCountReservationPeriodOneStaff(companyCd, officeCd, tantouId,
				reservationDateFrom, reservationDateTo, startTime, false);
	}

	/**
	 * 期間内で対象スタッフの予約を取得する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime
	 * @param refDiscountFlg
	 *            true 売上で登録された割引を参照する（Eサロン用）
	 * @return
	 */
	private List<ReservationDto> getReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId,
			String reservationDateFrom, String reservationDateTo, Timestamp startTime, boolean refDiscountFlg) {
		return this.reservationDao.selectReservationPeriodOneStaff(companyCd, officeCd, tantouId, reservationDateFrom,
				reservationDateTo, startTime, refDiscountFlg);
	}

	/**
	 * 期間内で対象スタッフの仮予約件数を取得する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime
	 * @return
	 */
	private int getCountTentativeReservationPeriodOneStaff(Integer companyCd, Integer officeCd, String tantouId,
			String reservationDateFrom, String reservationDateTo, Timestamp startTime) {
		return this.reservationDao.selectCountTentativeReservationPeriodOneStaff(companyCd, officeCd, tantouId,
				reservationDateFrom, reservationDateTo, startTime);
	}

	/**
	 * 期間内で対象スタッフの仮予約を取得する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param tantouId
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param startTime
	 * @return
	 */
	private List<ReservationDto> getTentativeReservationPeriodOneStaff(Integer companyCd, Integer officeCd,
			String tantouId, String reservationDateFrom, String reservationDateTo, Timestamp startTime) {
		return this.reservationDao.selectTentativeReservationPeriodOneStaff(companyCd, officeCd, tantouId,
				reservationDateFrom, reservationDateTo, startTime);
	}

	/**
	 * 指定期間のヘルプ情報を取得する
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @param startDate
	 * @param endDate
	 * @return
	 * @throws ParseException
	 */
	private List<HaUserHelpDto> getListByHelpDateTerm(Integer companyCd, Integer officeCd, String haUserId,
			Timestamp startDate, Timestamp endDate) throws ParseException {
		return this.haUserHelpDao.selectListByHelpDateTerm(companyCd, officeCd, haUserId,
				GrDate.timestampToDate(startDate), GrDate.timestampToDate(endDate));
	}

	/**
	 * 販促スタッフ、ヘルプスタッフ、予約登録スタッフの一覧を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param viewKbn
	 * @param scNotNominateCapacityMapFlg
	 *            未設定枠が有効ならばtrue
	 * @return
	 * @throws Exception
	 */
	public List<HansokuUserExpReservationDto> selectHansokuHelpReservationStaffList(Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Timestamp startTime, String viewKbn, boolean scNotNominateCapacityMapFlg)
			throws Exception {

		// 選択リストに表示するスタッフ
		List<HansokuUserExpReservationDto> dtoLost = this.selectHansokuHelpStaffList(companyCd, officeCd,
				reservationDate, startTime, viewKbn);

		List<String> userIdList = new ArrayList<String>();
		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : dtoLost) {
			userIdList.add(hansokuUserExpReservationDto.getHaUserId());
		}

		// 予約期間
		String reservationDateFrom = null;
		String reservationDateTo = null;

		// スタッフ別VIEW
		if (this.isStaffView(viewKbn)) {
			reservationDateFrom = GrDate.timestampToStr(reservationDate, "yyyyMMdd");
			reservationDateTo = GrDate.timestampToStr(this.staffViewDispDateTo(reservationDate), "yyyyMMdd");
		} else {
			// 商品部門別VIEW
			reservationDateFrom = GrDate.timestampToStr(reservationDate, "yyyyMMdd");
			reservationDateTo = reservationDateFrom;
		}

		// 予約登録はあるが、リストに含まれて居ないスタッフを追加
		List<HansokuUserExpReservationDto> reservationStaffList = this.getReservationStaffList(companyCd, officeCd,
				reservationDateFrom, reservationDateTo, userIdList);
		Integer oldTantouCnt = 1;
		for (HansokuUserExpReservationDto hansokuUserExpReservationDto : reservationStaffList) {
			if (GrStr.isBlank(hansokuUserExpReservationDto.getHaUserName())) {
				hansokuUserExpReservationDto.setHaUserName(PAST_STAFF_NAME + oldTantouCnt.toString());
				oldTantouCnt++;
			}
		}
		dtoLost.addAll(reservationStaffList);

		// 未設定用に1レコード追加
		// 未設定枠があれば追加（対応可能人数は後で設定する）
		if (scNotNominateCapacityMapFlg) {

			HansokuUserExpReservationDto hansokuUserExpReservationDto = new HansokuUserExpReservationDto();
			hansokuUserExpReservationDto.setHaUserName("未設定");
			hansokuUserExpReservationDto.setReservationCapacity(null);
			hansokuUserExpReservationDto.setTentativeCnt(0);
			dtoLost.add(0, hansokuUserExpReservationDto);
		} else {

			// 期間内の予約があれば表示
			// 予約件数
			int cnt = this.getCountReservationPeriodOneStaff(companyCd, officeCd, null, reservationDateFrom,
					reservationDateTo, startTime);
			if (cnt > 0) {
				HansokuUserExpReservationDto hansokuUserExpReservationDto = new HansokuUserExpReservationDto();
				hansokuUserExpReservationDto.setHaUserName("未設定");
				hansokuUserExpReservationDto.setReservationCapacity(null);
				hansokuUserExpReservationDto.setTentativeCnt(0);
				dtoLost.add(0, hansokuUserExpReservationDto);
			} else {

				// 仮予約件数
				cnt = this.getCountTentativeReservationPeriodOneStaff(companyCd, officeCd, null, reservationDateFrom,
						reservationDateTo, startTime);
				if (cnt > 0) {
					HansokuUserExpReservationDto hansokuUserExpReservationDto = new HansokuUserExpReservationDto();
					hansokuUserExpReservationDto.setHaUserName("未設定");
					hansokuUserExpReservationDto.setReservationCapacity(null);
					hansokuUserExpReservationDto.setTentativeCnt(0);
					dtoLost.add(0, hansokuUserExpReservationDto);
				}
			}
		}

		return dtoLost;
	}

	/**
	 * スタッフ別VIEW 日付ごとの予約一覧を取得 HansokuUserExpReservationDtoのリストを日付のリストとして使う
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param startTime
	 * @param viewKbn
	 * @param scNotNominateCapacityMap
	 *            日ごと未設定の対応可能人数
	 * @param choiceHansokuUserDto
	 *            選択スタッフ
	 * @param refDiscountFlg
	 *            true 売上で登録された割引を参照する（Eサロン用）
	 * @return
	 * @throws Exception
	 */
	public List<HansokuUserExpReservationDto> selectStaffViewTantouReservation(Integer companyCd, Integer officeCd,
			Timestamp reservationDate, Timestamp startTime, String viewKbn,
			HashMap<Integer, Integer> scNotNominateCapacityMap, HansokuUserExpReservationDto choiceHansokuUserDto,
			boolean refDiscountFlg) throws Exception {

		// ヘルプスタッフならヘルプ日の取得
		List<HaUserHelpDto> haUserHelpDtoList = null;
		if (choiceHansokuUserDto.isHelpFlg()) {
			haUserHelpDtoList = this.getListByHelpDateTerm(companyCd, officeCd, choiceHansokuUserDto.getHaUserId(),
					reservationDate, this.staffViewDispDateTo(reservationDate));
		}

		// 表示日付（posUserDtoListを日付のリストとして使う）
		List<HansokuUserExpReservationDto> tantouReservationItems = new ArrayList<HansokuUserExpReservationDto>();
		HansokuUserExpReservationDto reservationDateUserDto = null;
		// String dispTimeSthhmmss =
		// DateUtil.dateToStrFormat(activity.get().dispTimeSt,
		// PosConst.JAVA_TIME_FORMAT);
		// String dispTimeEdhhmmss =
		// DateUtil.dateToStrFormat(activity.get().dispTimeEd,
		// PosConst.JAVA_TIME_FORMAT);
		// int diffdays =
		// DateUtil.differenceDays(DateUtil.rdownTimestamp(activity.get().dispTimeEd,
		// "HOUR"), DateUtil.rdownTimestamp(activity.get().dispTimeSt, "HOUR"));
		Timestamp listReservationDate = null;
		for (int i = 0; i < STAFF_VIEW_DISP_DAYS; i++) {
			reservationDateUserDto = new HansokuUserExpReservationDto();
			listReservationDate = GrDate.addDate(reservationDate, i);
			reservationDateUserDto.setReservationDate(GrDate.rdownTimestamp(listReservationDate, "HOUR"));
			reservationDateUserDto.setHaUserId(choiceHansokuUserDto.getHaUserId());
			reservationDateUserDto.setHaUserName(choiceHansokuUserDto.getHaUserName());
			// reservationDateUserDto.setUserSex(activity.get().choicePosUserDto.getUserSex());
			reservationDateUserDto.setReservationItems(new ArrayList<ReservationDto>());
			reservationDateUserDto.setTentativeCnt(choiceHansokuUserDto.getTentativeCnt());

			// 対応可能人数
			// スタッフ
			if (choiceHansokuUserDto.getHaUserId() != null) {
				reservationDateUserDto.setReservationCapacity(choiceHansokuUserDto.getReservationCapacity());
				reservationDateUserDto.setReservationCapacityWeb(choiceHansokuUserDto.getReservationCapacityWeb());
			} else {
				// 未設定
				int capa = 0;
				if (scNotNominateCapacityMap != null && scNotNominateCapacityMap.get(i) != null) {
					capa = scNotNominateCapacityMap.get(i);
				}
				reservationDateUserDto.setReservationCapacity(capa);
				reservationDateUserDto.setReservationCapacityWeb(0);
			}

			// ヘルプスタッフでヘルプ日で無いなら対応可能人数は0
			if (haUserHelpDtoList != null) {
				boolean existsFlg = false;
				for (HaUserHelpDto haUserHelpDto : haUserHelpDtoList) {
					if (0 == GrDate.compareToTimestamp(GrDate.rdownTimestamp(haUserHelpDto.getHelpDate(), "HOUR"),
							GrDate.rdownTimestamp(reservationDateUserDto.getReservationDate(), "HOUR"))) {
						existsFlg = true;
						break;
					}
				}
				if (!existsFlg) {
					reservationDateUserDto.setReservationCapacity(0);
					reservationDateUserDto.setReservationCapacityWeb(0);
				}
			} else if (choiceHansokuUserDto.getHaUserId() != null
					&& (choiceHansokuUserDto.getOfficeCd() == null || choiceHansokuUserDto.getOfficeCd() == 0)) {
				// 当店舗に所属していないスタッフならば対応可能人数は0
				reservationDateUserDto.setReservationCapacity(0);
				reservationDateUserDto.setReservationCapacityWeb(0);
			}

			// 開始日時、終了日時（予約ボタンを表示するときの位置決めで使用）
			// String rDtyyyymmdd =
			// DateUtil.dateToStrFormat(reservationDateUserDto.getReservationDate(),
			// PosConst.JAVA_DATE_FORMAT_NOT_CONTAIN_TIME);
			// reservationDateUserDto.setDispTimeSt(DateUtil.strFormatToDate(rDtyyyymmdd
			// + dispTimeSthhmmss, PosConst.JAVA_DATE_FORMAT_NOT_CONTAIN_TIME +
			// PosConst.JAVA_TIME_FORMAT));
			// reservationDateUserDto.setDispTimeEd(DateUtil.strFormatToDate(rDtyyyymmdd
			// + dispTimeEdhhmmss, PosConst.JAVA_DATE_FORMAT_NOT_CONTAIN_TIME +
			// PosConst.JAVA_TIME_FORMAT));
			// if (diffdays > 0) {
			// reservationDateUserDto.setDispTimeEd(DateUtil.addDate(reservationDateUserDto.getDispTimeEd(),
			// diffdays));
			// }
			// 各日付での営業開始、終了時間。予約表のグレー表示。空白クリック時の営業時間チェックで使用
			ChangeDateTimeDto dto = this.getChangeDateTime(companyCd, officeCd, listReservationDate);
			reservationDateUserDto.setpStartDate(dto.getpStartDate());
			reservationDateUserDto.setpEndDate(dto.getpEndDate());

			// 営業開始日時
			// 予約表のグレー表示は30分単位なので、30分未満なら00分、30分以上なら30分に変更
			String pStartDate = GrDate.timestampToStr(reservationDateUserDto.getpStartDate(), "yyyyMMdd HH:mm");
			String sdt = pStartDate.substring(pStartDate.lastIndexOf(":") + 1, pStartDate.length());
			if (sdt.compareTo("30") < 0) {
				pStartDate = pStartDate.substring(0, pStartDate.lastIndexOf(":") + 1) + "00";
			} else if (sdt.compareTo("30") > 0) {
				// 30分より大きければ30分
				pStartDate = pStartDate.substring(0, pStartDate.lastIndexOf(":") + 1) + "30";
			}
			reservationDateUserDto.setpStartDateRound30Min(GrDate.strToTimestamp(pStartDate, "yyyyMMdd HH:mm"));

			tantouReservationItems.add(reservationDateUserDto);
		}

		String reservationDateFrom = GrDate.timestampToStr(reservationDate, "yyyyMMdd");
		String reservationDateTo = GrDate.timestampToStr(this.staffViewDispDateTo(reservationDate), "yyyyMMdd");

		// 対象スタッフ、期間内の予約
		// 予約
		List<ReservationDto> reservationDtoList = this.getReservationPeriodOneStaff(companyCd, officeCd,
				choiceHansokuUserDto.getHaUserId(), reservationDateFrom, reservationDateTo, startTime, refDiscountFlg);
		// 仮予約
		List<ReservationDto> rTentativeList = this.getTentativeReservationPeriodOneStaff(companyCd, officeCd,
				choiceHansokuUserDto.getHaUserId(), reservationDateFrom, reservationDateTo, startTime);
        rTentativeList = this.setAbbreviateName(rTentativeList);
		reservationDtoList.addAll(rTentativeList);

		// 予約表表示位置に使用する分
		String startTimeHHmmss = GrDate.timestampToStr(startTime, "HH:mm:ss");
		Timestamp viewStartTime = null;
		for (ReservationDto reservationDto : reservationDtoList) {
			viewStartTime = GrDate.strToTimestamp(
					GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/MM/dd") + " " + startTimeHHmmss,
					"yyyy/MM/dd HH:mm:ss");
			int diff = GrDate.differenceMinutes(
					GrDate.rdownTimestamp(reservationDto.getReservationStartTime(), "SECOND"),
					GrDate.rdownTimestamp(viewStartTime, "SECOND"));

			reservationDto.setRelativeStartMinute(diff);
		}

		// 予約情報の追加取得、スタッフと予約の紐付け
		this.staffListSetting(companyCd, officeCd, reservationDate, startTime, viewKbn, tantouReservationItems,
				reservationDtoList, refDiscountFlg);

		return tantouReservationItems;
	}

	/**
	 * 商品部門とスタッフの紐付けで「部門全体」で設定されたスタッフ数
	 *
	 * @param companyCd
	 * @param userIdList
	 * @return
	 */
	public int getCountAllSectionAttache(Integer companyCd, List<String> userIdList) {
		return this.hansokuUserDao.selectCountAllSectionAttache(companyCd, userIdList);
	}

	/**
	 * 商品部門のFormListDtoリスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getGoodsSectionFormListDto(Integer companyCd) {

		List<FormListDto> FormListDtoList = new ArrayList<FormListDto>();
		List<GoodsSectionDto> goodsSectionDtoList = this.goodsSectionDao.selectGoodsSection(companyCd);
		for (GoodsSectionDto goodsSectionDto : goodsSectionDtoList) {
			FormListDtoList.add(new FormListDto(
					this.getNameShort(goodsSectionDto.getSectionName(), goodsSectionDto.getSectionNameShort()),
					goodsSectionDto.getSectionCd().toString()));
		}
		return FormListDtoList;
	}

	/**
	 * スタッフに紐付く商品部門のリスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getGoodsSectionByStaffFormListDto(Integer companyCd, List<String> userIdList) {

		List<FormListDto> FormListDtoList = new ArrayList<FormListDto>();
		List<GoodsSectionDto> goodsSectionDtoList = this.goodsSectionDao.selectGoodsSectionByStaff(companyCd,
				userIdList);
		for (GoodsSectionDto goodsSectionDto : goodsSectionDtoList) {
			FormListDtoList.add(new FormListDto(
					this.getNameShort(goodsSectionDto.getSectionName(), goodsSectionDto.getSectionNameShort()),
					goodsSectionDto.getSectionCd().toString()));
		}
		return FormListDtoList;
	}

	/**
	 * 商品部門に紐付くスタッフ
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param sectionCd
	 * @return
	 */
	public List<HansokuUserDto> getGoodsSectionStaff(Integer companyCd, Integer officeCd, Integer sectionCd) {
		return this.hansokuUserDao.selectGoodsSectionStaff(companyCd, officeCd, sectionCd);
	}

	/**
	 * 略称 略称が無ければ名称の先頭5文字
	 *
	 * @param defaultName
	 * @param shortName
	 * @return
	 */
	public String getNameShort(String defaultName, String shortName) {

		// 略称
		if (!GrStr.isBlank(shortName)) {
			return shortName;
		} else if (!GrStr.isBlank(defaultName)) {
			if (defaultName.length() > 5) {
				return defaultName.substring(0, 5);
			} else {
				return defaultName;
			}
		} else {
			return "";
		}
	}

	/**
	 * 休日の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @return
	 */
	public HolidayDto getHolidayDto(Integer companyCd, Integer officeCd, Timestamp date) {
		return this.holidayDao.existByHoliday(companyCd, officeCd, date);
	}

	// /**
	// * イーサロン向けカスタマイズ判定
	// *
	// * @param companyCd
	// * @return
	// */
	// public boolean isCustomizeESALON(Integer companyCd) {
	//
	// String posCustomizeEsalon = this.hmCommonLogic.getStrParam(companyCd,
	// null, HmConst.POS_CUSTOMIZE_ESALON);
	//
	// if(posCustomizeEsalon != null &&
	// posCustomizeEsalon.equals(HmConst.HM_CUSTOMIZE_ON)){
	// return true;
	// } else {
	// return false;
	// }
	// }

	/**
	 * シフトの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param userId
	 * @param huhDay
	 * @param huhWeekCd
	 * @param targetWeekOf
	 * @return
	 */
	public List<HaUserHolidayTimeDto> getWorkdayListDto(Integer companyCd, Integer officeCd, String userId, String huhDay, String huhWeekCd, Integer targetWeekOf) {
		return this.haUserHolidayTimeDao.selectShiftList(companyCd, officeCd, userId, huhDay, huhWeekCd, targetWeekOf);
	}

	/**
	 * 営業開始時間、営業終了時間取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param nowDt
	 * @param nowDtWeekCd
	 * @return
	 */
	public ChangeDateTimeDto getStartEndDto(Integer companyCd, Integer officeCd, String huhDay, String nowDtWeekCd) {
		ChangeDateTimeDto dto = changeDateTimeDao.selectChangeDateStartEndTime(companyCd, officeCd, huhDay, nowDtWeekCd);
		return dto;
	}

	/**
	 * キャンセル待ちリストを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return キャンセル待ち予約DTOのリスト
	 */
	public List<WaitingCancelReservationDto> selectWaitingCancelReservationList(Integer companyCd, Integer officeCd) {

		List<WaitingCancelReservationDto> result = this.waitingCancelReservationDao.selectByOfficeCd(companyCd, officeCd);

		int seqNo = 0;
		for (WaitingCancelReservationDto row : result) {
			row.setSeqNo(++seqNo);
			// 顧客情報を取得する
			KokyakuDto kokyaku = this.kokyakuDao.selectByCoKyaNo(row.getCompanyCd(), row.getKaiinNo());
			row.setKokyakuCd(kokyaku.getKokyakuCd());
			row.setKyaName(kokyaku.getKyaName());
			row.setKyaNameSei(kokyaku.getKyaNameSei());
			row.setKyaNameMei(kokyaku.getKyaNameMei());
			row.setKyaSex(kokyaku.getKyaSex());
			row.setKyaTel(kokyaku.getKyaTel1());
		}

		return result;
	}

	/**
	 * キャンセル待ち予約の確定を行う
	 * @param waitingCancelReservation 予約確定を行うキャンセル待ち予約
	 * @param reservation 新規登録する予約
	 * @param reservationDetailsList 新規登録する予約明細
	 * @param salesCourseTicketsDetailsList 利用予約を行うコースチケット明細
	 * @param reservationSpecificEquipmentList 新規登録する予約特定機材
	 * @param reservationStaffList 新規登録する予約施術担当
	 */
	public void registReservation(WaitingCancelReservationDto waitingCancelReservation, ReservationDto reservation, List<ReservationDetailsDto> reservationDetailsList, List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsList, List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList, List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentList, List<ReservationStaffDto> reservationStaffList) {
		// Reservation を登録する
		this.reservationDao.insert(reservation);
		Long reservationCd = this.reservationDao.getCurrvalReservationCdSeq();

		// ReservationDetails を登録する
		Long reservationDetailsCd = null;
		for (ReservationDetailsDto reservationDetails : reservationDetailsList) {
			reservationDetails.setReservationCd(reservationCd);
			this.reservationDetailsDao.insert(reservationDetails);
			reservationDetailsCd = this.reservationDetailsDao.getCurrvalReservationCdSeq();
		}

		// SalesCourseTicketsDetails を更新する
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetails : salesCourseTicketsDetailsList) {
			salesCourseTicketsDetails.setReserveOfficeCd(reservation.getOfficeCd());
			salesCourseTicketsDetails.setReserveTermId(reservation.getTermId());
			salesCourseTicketsDetails.setReservationCd(reservationCd);
			salesCourseTicketsDetails.setUpdUser(reservation.getUpdUser());
			salesCourseTicketsDetails.setTimestamp(reservation.getTimestamp());
			this.salesCourseTicketsDetailsDao.update(salesCourseTicketsDetails);
		}

		// SalesMonthlyMembershipFeeTickets を更新する
		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : salesMonthlyMembershipFeeTicketsDtoList) {
			salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(reservation.getOfficeCd());
			salesMonthlyMembershipFeeTicketsDto.setReserveTermId(reservation.getTermId());
			salesMonthlyMembershipFeeTicketsDto.setReservationCd(reservationCd);
			salesMonthlyMembershipFeeTicketsDto.setUpdUser(reservation.getUpdUser());
			salesMonthlyMembershipFeeTicketsDto.setTimestamp(reservation.getTimestamp());
			this.salesMonthlyMembershipFeeTicketsDao.update(salesMonthlyMembershipFeeTicketsDto);
		}

		// ReservationSpecificEquipment を登録する
		for (ReservationSpecificEquipmentDto reservationSpecificEquipment : reservationSpecificEquipmentList) {
			reservationSpecificEquipment.setReservationCd(reservationCd);
			if (reservationDetailsCd != null) {
				reservationSpecificEquipment.setReservationDetailsCd(reservationDetailsCd);
			} else {
				reservationSpecificEquipment.setSalesCourseTicketsNo(waitingCancelReservation.getSalesCourseTicketsNo());
				reservationSpecificEquipment.setRoundNo(waitingCancelReservation.getSalesRoundNo());
			}
			this.reservationSpecificEquipmentDao.insert(reservationSpecificEquipment);
		}

		// ReservationStaff を登録する
		for (ReservationStaffDto reservationStaff : reservationStaffList) {
			reservationStaff.setReservationCd(reservationCd);
			this.reservationStaffDao.insert(reservationStaff);
		}

		// WaitingCancelReservation を更新する
		waitingCancelReservation.setCompleteFlag(true);
		waitingCancelReservation.setUpdUser(reservation.getUpdUser());
		waitingCancelReservation.setUpdDate(reservation.getTimestamp());
		this.waitingCancelReservationDao.update(waitingCancelReservation);

		return;
	}

	/**
	 * 予約コードを新規採番する
	 * @return 予約コード
	 */
	public Long createNewReservationCd() {return this.reservationDao.getNextvalReservationCdSeq();}

	/**
	 * 予約明細コードを新規採番する
	 * @return 予約明細コード
	 */
	public Long createNewReservationDetailsCd() {return this.reservationDetailsDao.getNextReservationCdSeq();}

	/**
	 * 予約登録を行うための特定機材を取得する
	 * @param companyCd 会社コード
	 * @param goodsId 商品ＩＤ
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> selectGoodsSpecificEquipmentList(Integer companyCd, String goodsId) {return this.goodsSpecificEquipmentDao.selectByGoodsId(companyCd, goodsId);}

	/**
	 * キャンセル待ち予約を更新する
	 * @param dto キャンセル待ち予約DTO
	 */
	public void updateWaitingCancelReservation(WaitingCancelReservationDto dto) {this.waitingCancelReservationDao.update(dto);}

	/**
	 * 予約間隔を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 予約間隔(単位は分)
	 */
	public int getReservationUnitTime(Integer companyCd, Integer officeCd) {

		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(companyCd, officeCd);

		// 予約間隔を取得
		Integer reservationUnitTime = psmDto.getPsmReservationUnitTime();
		return reservationUnitTime;
	}

	/**
	 * 祝日一覧取得
	 * @author kakuta
	 *
	 * @param year
	 * @param month
	 * @return
	 */
	public List<Integer> selectPublicHoliday(Integer year, Integer month) {
		return this.hanyouMastDao.selectPublicHoliday(year, month);
	}

	/**
	 * 定休日・店休日一覧取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @param month
	 * @return
	 */
	public List<Integer> selectHoliday(Integer companyCd, Integer officeCd, Integer year, Integer month) {
		return this.holidayDao.selectHoliday(companyCd, officeCd, year, month);
	}
}
