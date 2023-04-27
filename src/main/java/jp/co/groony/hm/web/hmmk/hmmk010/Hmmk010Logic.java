/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ChangeDateTimeOpenDateDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.GoodsReservationDatetimeDao;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.HaUserHelpDao;
import jp.co.groony.hm.dao.HaUserHolidayDao;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dao.HaUserNotGoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationChangeLogDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsChangeLogDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.ReservationPossibleCountDao;
import jp.co.groony.hm.dao.ReservationSpecificEquipmentDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsChangeLogDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SeatCountDao;
import jp.co.groony.hm.dao.SpecificEquipmentQuantityDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.TentativeReservationDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsReservationDatetimeDto;
import jp.co.groony.hm.dto.HaUserHelpDto;
import jp.co.groony.hm.dto.HaUserHolidayDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.ReservationChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationPossibleCountDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.hm.logic.HaUserHolidayLogic;
import jp.co.groony.hm.logic.Visiter;
import jp.co.groony.hm.web.hmmk.HmmkLogic;
import jp.co.groony.hm.web.hmmk.hmmk010.ReservationTimeDto.ReservStatus;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約受付ロジック スーパークラス
 *
 * @author kakuta
 *
 */
public class Hmmk010Logic extends HmmkLogic {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	public static final String UNDECIDED_NAME = "未定";
	/**
	 * 未定は1時間
	 */
	public static final int UNDECIDED_TIME = 1;

	/***
	 * 担当スタッフ選択 希望なし
	 */
	public static final String NONE_STAFF_NAME = "指名なし";

	/**
	 *  担当スタッフ選択 希望なし ※Mobile LiveMembers画面デザインを変更する会社対応
	 */
	public static final String NONE_STAFF_NAME_CUSTOMIZE = "希望なし";

	/**
	 * 予約マージン数 パラメータマスタ 検索キー
	 */
	public static final String RESERV_MARGIN_VALUE = "hmmk.reserv.margin.value";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 一番早い営業開始時刻
	 */
	public Time fastOpenTime;
	/**
	 * 一番遅い営業終了時刻(終了時刻が翌日であることを考慮していない)
	 */
	public Time lateCloseTime;
	/**
	 * 一番早い営業開始時刻(Calendar)
	 */
	public Calendar calFastOpenTime;
	/**
	 * 一番遅い営業終了時刻(Calendar)(終了時刻が翌日であることを考慮済み)
	 */
	public Calendar calLateCloseTime;
	/**
	 * 翌日営業終了フラグ
	 */
	public boolean nextDayCloseFlag = false;

	/**
	 * 販促ユーザーDAO
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * 顧客DAO
	 */
	public transient KokyakuDao kokyakuDao;

	/**
	 * 営業時間DAO
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 営業時間[日付指定]DAO
	 */
	public transient ChangeDateTimeOpenDateDao changeDateTimeOpenDateDao;

	/**
	 * 予約DAO
	 */
	public transient ReservationDao reservationDao;

	/**
	 * 予約詳細DAO
	 */
	public transient ReservationDetailsDao reservationDetailsDao;

	/**
	 * 商品グループDAO
	 */
	public transient GoodsGroupDao goodsGroupDao;

	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/**
	 * 店員休日DAO
	 */
	public transient HaUserHolidayDao haUserHolidayDao;

	/**
	 * オフィスDAO
	 */
	public transient OfficeDao officeDao;

	/**
	 * 休日DAO
	 */
	public transient HolidayDao holidayDao;

	/**
	 * 客席 Dao
	 */
	public transient SeatCountDao seatCountDao;

	/**
	 * 予約特定機材Dao
	 */
	public transient ReservationSpecificEquipmentDao reservationSpecificEquipmentDao;

	/**
	 * 特定機材利用商品Dao
	 */
	public transient GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;

	/**
	 * 特定機材数量Dao
	 */
	public transient SpecificEquipmentQuantityDao specificEquipmentQuantityDao;

	/**
	 * 店員休日 Dao
	 */
	public transient HaUserHolidayTimeDao haUserHolidayTimeDao;

	/**
	 * 商品予約可能日時 DAO
	 */
	public transient GoodsReservationDatetimeDao goodsReservationDatetimeDao;

	/**
	 * ヘルプユーザDao
	 */
	public transient HaUserHelpDao haUserHelpDao;

	/**
	 * 店舗グループマッピングDao
	 */
	public transient TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 売上Dao
	 */
	public transient SalesDao salesDao;

	/**
	 * 休日チェックロジック
	 */
	public transient HaUserHolidayLogic haUserHolidayLogic;

//	/**
//	 * 時刻フォーマット文字列
//	 */
//	private static final String FORMAT_HHMM = "HHmm";

	/**
	 * 販売済みコースチケット DAO
	 */
	public transient SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済みコースチケット明細 Dao
	 */
	public transient SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 購入済月会費商品チケット DAO
	 */
	public transient SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * 購入済月会費商品支払 Dao
	 */
	public transient SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * 予約可能数Dao
	 */
	public transient ReservationPossibleCountDao reservationPossibleCountDao;

	/**
	 * 予約可能数
	 */
	private Integer rsvPossibleCount;

	/**
	 * 仮予約Dao
	 */
	public transient TentativeReservationDao tentativeReservationDao;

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
	 * スタッフ対応不可能商品Dao
	 */
	public transient HaUserNotGoodsDao haUserNotGoodsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 会社コードから会員向け会社名
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	public String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

//	/***
//	 * 営業時間から希望時間をリスト形式で取得する。
//	 * @param companyCd       会社コード
//	 * @param officeCd        オフィスコード
//	 * @param reservationDate 予約年月日
//	 * @return 希望時間リスト
//	 * @throws ParseException
//	 */
//	public List<FormListDto> getHopeHourFormList(Integer companyCd, Integer officeCd, Timestamp reservationDate) throws ParseException {
//
//		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
//
//		ChangeDateTimeDto changeDateTimeDto =
//			this.changeDateTimeDao.selectByCompanyCdOfficeCdCdtWeekCd(companyCd, officeCd, String.valueOf(GrDate.getDayOfWeekInt(reservationDate)));
//
//		Calendar calStTime =  GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtStartTime());
//		Calendar calEdTime =  GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtEndTime());
//
//		if (calStTime == null) throw new SRuntimeException("Wapp4101");
//		if (calEdTime == null) throw new SRuntimeException("Wapp4101");
//
//		if (calStTime.after(calEdTime)) calEdTime.add(Calendar.DATE, 1);
//
//		while (calStTime.before(calEdTime)) {
//			String hour =  String.valueOf(calStTime.get(Calendar.HOUR_OF_DAY));
//			String value =  GrDate.timestampToStr(new Timestamp(calStTime.getTimeInMillis()), "yyyy/MM/dd HH:mm");
//			formListDtoList.add(new FormListDto(hour + "時から", value));
//			calStTime.add(Calendar.HOUR_OF_DAY, 1);
//		}
//
//		return formListDtoList;
//	}

//	/**
//	 * 予約をキャンセル
//	 *
//	 * @param companyCd
//	 * @param officeCd
//	 * @param termId
//	 * @param reservationCd
//	 */
//	public void cancelReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd) {
//
//		if (companyCd == null || officeCd == null || termId == null || reservationCd== null)
//			throw new SRuntimeException("Eapp4105");
//
//		ReservationDto reservationDto = this.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);
//
//		this.cancelReservation(reservationDto);
//	}

	/**
	 * 予約サービス(商品グループ)リストを取得する。
	 *
	 * @param goodsGroupList       商品グループリスト
	 * @return 予約サービス(商品グループ)リスト
	 */
	public List<ReservationDetailsDto> getServiceList(List<GoodsGroupDto> goodsGroupList) {

		List<ReservationDetailsDto> serviceList = new ArrayList<ReservationDetailsDto>();

		for (GoodsGroupDto goodsGroupDto : goodsGroupList) {

			if (goodsGroupDto.getGoodsGroupCheck() != null && goodsGroupDto.getGoodsGroupCheck().booleanValue()) {

				ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

				//商品グループ
				reservationDetailsDto.setGoodsGroup(goodsGroupDto.getGoodsGroup());

				//商品グループ名
				reservationDetailsDto.setGoodsGroupName(goodsGroupDto.getGoodsGroupName());

				serviceList.add(reservationDetailsDto);
			}
		}

		return serviceList;
	}

	/**
	 * 予約サービス(商品)リストを取得する。
	 *
	 * @param rsvGoodsGroupDtoItems       商品グループクラスリスト
	 * @return 予約サービス(商品)リスト
	 */
	public List<ReservationDetailsDto> getRsvServiceList(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> rsvServiceList = new ArrayList<ReservationDetailsDto>();

		for (RsvGoodsGroupDto rsvGoodsGroupDto : rsvGoodsGroupDtoItems) {

			List<RsvGoodsDto> rsvGoodsDtoItems = rsvGoodsGroupDto.getRsvGoodsDtoItems();

			for(RsvGoodsDto rsvGoodsDto : rsvGoodsDtoItems) {

				if (null != rsvGoodsDto.getGoodsCheck() && rsvGoodsDto.getGoodsCheck().booleanValue()) {

					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					//商品ID
					reservationDetailsDto.setGoodsId(rsvGoodsDto.getGoodsId());

					//商品名
					reservationDetailsDto.setGoodsGroupName(rsvGoodsDto.getGoodsName());

					rsvServiceList.add(reservationDetailsDto);
				}
			}
		}

		return rsvServiceList;
	}

//	/**
//	 * 空き時間リスト取得
//	 *
//	 * @param companyCd				会社コード
//	 * @param officeCd				オフィスコード
//	 * @param tantouId				担当ID
//	 * @param reservationDate		予約年月日
//	 * @param searchHopeHour		希望時間
//	 * @param beforeOfficeCd		変更前オフィスコード
//	 * @param beforeTermId  		変更前端末ID
//	 * @param beforeReservationCd	変更前予約コード
//	 * @return
//	 */
//	public List<ReservationDto> getFreeTimeList(
//			Integer companyCd, Integer officeCd, String tantouId,
//			Timestamp reservationDate, Timestamp searchHopeHour,
//			Integer beforeOfficeCd, String beforeTermId, Long beforeReservationCd) {
//
//		int addMinuteValue = hmCommonLogic.getIntegerParam(companyCd, null, HmConst.HMMK_RESERV_MINUTE_VALUE);
//
//		List<ReservationDto> freeTimeList = new ArrayList<ReservationDto>();
//
//		// 来店日の営業開始時間・営業終了時間を取得する。
//		ChangeDateTimeDto changeDateTimeDto =
//			this.changeDateTimeDao.selectByCompanyCdOfficeCdCdtWeekCd(
//					companyCd, officeCd, String.valueOf(GrDate.getDayOfWeekInt(reservationDate)));
//
//		if (changeDateTimeDto.getCdtStartTime() == null) {
//			FacesMessageUtil.addWarnMessage("Wapp4102");
//			return freeTimeList;
//		}
//		if (changeDateTimeDto.getCdtEndTime() == null) {
//			FacesMessageUtil.addWarnMessage("Wapp4102");
//			return freeTimeList;
//		}
//
//		//営業開始時間
//		Calendar calCdtStartTime =
//			GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtStartTime());
//
//		 //開始時間
//		Calendar calStTime =  (Calendar)calCdtStartTime.clone();
//
//		 //終了時間
//		Calendar calEdTime =  GrDate.cnvTimestampTime2Calendar(reservationDate, changeDateTimeDto.getCdtEndTime());
//
//		//希望時間が設定されていた場合は開始時間を希望時間にする
//
//		//終了時間が開始時間より前の場合は翌日にする
//		if (calStTime.after(calEdTime)) calEdTime.add(Calendar.DATE, 1);
//
//		if (searchHopeHour != null && searchHopeHour.after(new Timestamp(calStTime.getTimeInMillis()))) {
//			if (searchHopeHour.before(new Timestamp(calEdTime.getTimeInMillis()))) {
//				calStTime = GrDate.cnvTimestamp2Calendar(searchHopeHour);
//			} else {
//				return freeTimeList;
//			}
//		}
//
//		//開始時間を5分間隔にする。
//		int min = addMinuteValue - (calStTime.get(Calendar.MINUTE) % addMinuteValue);
//		if (min != 5) calStTime.add(Calendar.MINUTE, min);
//
//		//店舗に含まれる店員を取得
//		List<HansokuUserDto> hansokuUserList = this.hansokuUserDao.selectByCompanyCdOfficeCdHaUserId(companyCd, officeCd, tantouId, null, null);
//
////		while (freeTimeList == null || freeTimeList.size() == 0) {
////
//			freeTimeList =
//				this.getFreeTimeListChild(
//						companyCd, officeCd, tantouId, hansokuUserList,
//						reservationDate, calStTime, calEdTime,
//						beforeOfficeCd, beforeTermId, beforeReservationCd);
//
////			calStTime.add(Calendar.HOUR_OF_DAY, -1);
////			if (calCdtStartTime.after(calStTime))  break;
////		}
//
//		return freeTimeList;
//	}
//
//	/**
//	 * 空き時間リスト取得
//	 *
//	 * @param companyCd				会社コード
//	 * @param officeCd				オフィスコード
//	 * @param tantouId				担当ID
//	 * @param reservationDate		予約年月日
//	 * @param calStTime				開始時間
//	 * @param calEdTime				終了時間
//	 * @param beforeOfficeCd		変更前オフィスコード
//	 * @param beforeTermId  		変更前端末ID
//	 * @param beforeReservationCd	変更前予約コード
//	 * @return
//	 */
//	private List<ReservationDto> getFreeTimeListChild(
//			Integer companyCd, Integer officeCd, String tantouId, List<HansokuUserDto> hansokuUserList,
//			Timestamp reservationDate, Calendar calStTime, Calendar calEdTime,
//			Integer beforeOfficeCd, String beforeTermId, Long beforeReservationCd) {
//
//		List<ReservationDto> freeTimeList = new ArrayList<ReservationDto>();
//
//		//開始時間をバックアップ
//		Calendar calStTimeBackup = (Calendar)calStTime.clone();
//
//		List<ReservationDto> reservationList =
//			this.reservationDao.selectReservationByPeriod(
//				companyCd, officeCd, tantouId,
//				reservationDate, GrDate.calendarToTimestamp(calStTime), null,
//				beforeOfficeCd, beforeTermId, beforeReservationCd);
//
//		//予約を省く処理
//		for (HansokuUserDto hansokuUserDto : hansokuUserList) {
//
//			for (ReservationDto reservationDto : reservationList) {
//
//				if (calStTime.after(calEdTime)) break;
//
//				if (hansokuUserDto.getHaUserId().equals(reservationDto.getTantouId())) {
//
//					Calendar calResStTime =  GrDate.cnvTimestamp2Calendar(reservationDto.getReservationStartTime());
//					Calendar calResEdTime =  GrDate.cnvTimestamp2Calendar(reservationDto.getReservationEndTime());
//					if (calStTime.before(calResStTime)) {
//
//						while (calStTime.before(calResStTime)) {
//							ReservationDto freeTimeDto = new ReservationDto();
//							freeTimeDto.setTantouId(hansokuUserDto.getHaUserId());
//							freeTimeDto.setTantouName(hansokuUserDto.getHaUserName());
//							freeTimeDto.setReservationDate(reservationDate);
//							freeTimeDto.setReservationStartTime(new Timestamp(calStTime.getTimeInMillis()));
//							//最大空き時間
//							freeTimeDto.setMaxEndTime(reservationDto.getReservationStartTime());
//
//							calStTime.add(Calendar.HOUR_OF_DAY, 1);
//							calStTime.set(Calendar.MINUTE, 0);
//							Timestamp freeTimeEndTime = new Timestamp(calStTime.getTimeInMillis());
//
//							if (freeTimeEndTime.before(reservationDto.getReservationStartTime())) {
//								freeTimeDto.setReservationEndTime(freeTimeEndTime);
//							} else {
//								freeTimeDto.setReservationEndTime(reservationDto.getReservationStartTime());
//							}
//
//							if (!freeTimeDto.getReservationStartTime().equals(freeTimeDto.getReservationEndTime()))
//								freeTimeList.add(freeTimeDto);
//						}
//
//						calStTime = GrDate.cnvTimestamp2Calendar(reservationDto.getReservationEndTime());
//						continue;
//					} else {
//						calStTime = calResEdTime;
//						continue;
//					}
//				}
//			}
//
//			//予約がない場合の処理
//			if (!calStTime.equals(calEdTime)) {
//
//				Timestamp tsEndTime = new Timestamp(calEdTime.getTimeInMillis());
//				while (calStTime.before(calEdTime)) {
//					ReservationDto freeTimeDto = new ReservationDto();
//					freeTimeDto.setTantouId(hansokuUserDto.getHaUserId());
//					freeTimeDto.setTantouName(hansokuUserDto.getHaUserName());
//					freeTimeDto.setReservationDate(reservationDate);
//					freeTimeDto.setReservationStartTime(new Timestamp(calStTime.getTimeInMillis()));
//					//最大空き時間
//					freeTimeDto.setMaxEndTime(tsEndTime);
//
//					calStTime.add(Calendar.HOUR_OF_DAY, 1);
//					calStTime.set(Calendar.MINUTE, 0);
//					Timestamp freeTimeEndTime = new Timestamp(calStTime.getTimeInMillis());
//
//					if (freeTimeEndTime.before(tsEndTime)) {
//						freeTimeDto.setReservationEndTime(freeTimeEndTime);
//					} else {
//						freeTimeDto.setReservationEndTime(tsEndTime);
//					}
//
//					if (!freeTimeDto.getReservationStartTime().equals(freeTimeDto.getReservationEndTime()))
//						freeTimeList.add(freeTimeDto);
//				}
//			}
//
//			calStTime =  (Calendar)calStTimeBackup.clone();
//		}
//
//		return freeTimeList;
//	}

	/**
	 * 店舗名取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public String getOfficeName(Integer companyCd, Integer officeCd) {

		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);

		if (officeDto == null || GrStr.isBlank(officeDto.getOfName())) return null;

		return officeDto.getOfName();
	}

//	/**
//	 * 置換え文字を置き換える
//	 *
//	 * @param text
//	 * @param officeDto
//	 * @param reservationDto
//	 * @param reservationDetailsList
//	 * @return
//	 */
//	protected String replaceText(
//			String text, OfficeDto officeDto,
//			ReservationDto reservationDto,
//			List<ReservationDetailsDto> reservationDetailsList,
//			KokyakuDto kokyakuDto) {
//
//		//店舗名
//		text = text.replace("%ofName%", officeDto.getOfName());
//		//予約年月日
//		text = text.replace("%reservationDate%", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/MM/dd"));
//		//開始時間
//		text = text.replace("%reservationStartTime%", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "HH:mm"));
//		//終了時間
//		text = text.replace("%reservationEndTime%", GrDate.timestampToStr(reservationDto.getReservationEndTime(), "HH:mm"));
//		//担当者名
//		text = text.replace("%tantouName%", GrStr.nullChanged(reservationDto.getTantouName(), ""));
//		//会員番号
//		text = text.replace("%kaiinNo%", GrStr.n2b(kokyakuDto.getKyaPublicKaiinNo()));
//		//顧客名
//		text = text.replace("%kyaName%", reservationDto.getKyaName());
//		//サービス
//		String serviceList = "";
//		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
//			serviceList += reservationDetailsDto.getGoodsName() + "\n";
//		}
//		text = text.replace("%serviceList%", serviceList);
//		// 備考
//		text = text.replace("%serviceBikou%", GrStr.nullChanged(reservationDto.getReservBikou(), ""));
//
//		// TODO 新規お客様判定し文言置き換え
//		// 仕様：該当お客様に対して、一度も売上データが存在しない場合「新規客」、それ以外は「常連客」に置き換える
//		Visiter visitor = Visiter.getVisiter(isNewVisitor(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaKaiinNo()));
//		 text = text.replace("%newVisiter%", visitor.ofString());
//
//		return text;
//	}
//	public transient SalesDao salesDao;
//	private boolean isNewVisitor(Integer companyCd, String kaiinNo) {
//		return salesDao.selectCntByCoKaiinNo(companyCd, kaiinNo) == 0 ? true : false;
//	}

	/**
	 * 会員向け予約メール本文の置換
	 * @author shirokawa
	 *
	 * @param message
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 *
	 * @param shopName メールに表示する店舗名
	 * @return
	 */
	protected String replaceKaiinMessage(
			String message,
			OfficeDto officeDto,
			KokyakuDto kokyakuDto,
			ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> courseTicketList,
			boolean displayServiceTimeFlg,
			boolean displayServicePriceFlg,
			int serviceTotalPrice,
			boolean priceInputFlg,
			String shopName,
			String lmGoodsDispTaxKbn,
			int serviceTotalPriceIncludeTax
			) {

		if (message == null) {
			return null;
		}

		message = message.replace("{shopName}", shopName);

		if (officeDto != null) {
			//message = message.replace("{coKaiinSyaMei}", GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
			//message = message.replace("{ofName}", GrStr.nullChanged(officeDto.getOfName(), ""));
			message = message.replace("{ofTel1}", GrStr.nullChanged(officeDto.getOfTel1(), ""));
			message = message.replace("{ofAddName}",
					GrStr.nullChanged(hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), ""));
			message = message.replace("{ofAddress1}", GrStr.nullChanged(officeDto.getOfAddress1(), ""));
			message = message.replace("{ofAddress2}", GrStr.nullChanged(officeDto.getOfAddress2(), ""));
			message = message.replace("{ofAddress3}", GrStr.nullChanged(officeDto.getOfAddress3(), ""));
		}

		if (kokyakuDto != null) {
			message = message.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
			message = message.replace("{kaiinNo}", GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));
			String kloginUrl = null;
			try{
				if (kokyakuDto.getCompanyCd() != null && kokyakuDto.getKokyakuCd() != null)
					kloginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) +
						"klogin/" + kokyakuDto.getCompanyCd() + "/" + kokyakuDto.getKokyakuCd() + "/";
			}catch(IOException e){
			}
			message = message.replace("{kloginUrl}", GrStr.nullChanged(kloginUrl, ""));
		}

		if(reservationDto != null){
			message = message.replace("{reservationDate}", GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/M/d"),""));

			//予約開始時間
			String reservationStartTime = GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationStartTime(), "H:mm"),"");

			//施術時間、合計金額の表示
			//合計金額も{reservationStartTime}に表示する。（非表示の時に改行を出さないため）
			//施術時間の表示
			if (displayServiceTimeFlg) {
				reservationStartTime += "-" + GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"),"");
				reservationStartTime += "\n" + "※終了時間は目安となります";
			} else {
				reservationStartTime += "～";
			}

			//合計金額の表示
			if (displayServicePriceFlg) {

				NumberFormat nfNum = NumberFormat.getNumberInstance();
				reservationStartTime += "\n\n" + "■合計金額：\n" + nfNum.format(serviceTotalPrice) + " 円";

				if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
					reservationStartTime += "\n" + "(税込 " + nfNum.format(serviceTotalPriceIncludeTax) + " 円)";
				}

				//会計時金額入力の商品有り
				if (priceInputFlg) {
					reservationStartTime += "\n※別途追加料金が発生します";
				}

			}

			message = message.replace("{reservationStartTime}", reservationStartTime);
//			message = message.replace("{reservationEndTime}", GrStr.nullChanged(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "H:mm"),""));
			if(reservationDto.isNominateFlg()) {
				//指名の場合従来と同じ
				message = message.replace("{tantouName}", GrStr.nullChanged(reservationDto.getTantouName(), "") );
			}else {
				//指名なしの場合、担当者を無視して""に置換する
				message = message.replace("{tantouName}", "" );
			}
			// 備考
			message = message.replace("{serviceBikou}", GrStr.nullChanged(reservationDto.getReservBikou(), "") );
		}

		if(reservationDetailsList != null){
			String serviceList = "";
			for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
				serviceList += GrStr.nullChanged(reservationDetailsDto.getGoodsName(), "") + "\n";
			}
//チケットはreservationDetailsListに含まれているのでコメントアウト
//			if(courseTicketList != null) {
//				for(SalesCourseTicketsDetailsDto ticket : courseTicketList) {
//					serviceList += GrStr.nullChanged(ticket.getCtdName(), "") + "\n";
//				}
//			}
			if(GrStr.isBlank(serviceList))
				serviceList = Hmmk010Logic.UNDECIDED_NAME;	// 未定
			message = message.replace("{serviceList}", serviceList);
		}

		// 予約している対象店舗の会社コードと店舗コードでメール置き換え用データを取得して置き換える
		ReservationTextManagementDto reservationTextManagementDto = reservationTextManagementDao
				.selectById(officeDto.getCompanyCd(), officeDto.getOfficeCd());
		if(reservationTextManagementDto == null) reservationTextManagementDto = new ReservationTextManagementDto();
		String reservationCompleteMailTextForCustomer = reservationTextManagementDto.getReservationCompleteMailTextForStaff();

		// 「{kyaNameSei}」に対してはマスタメンテナンスで設定した文言を表示する仕様とする
		message = message.replace("{kyaNameSei}", GrStr.nullChanged(reservationCompleteMailTextForCustomer, ""));

		return message;
	}

	/**
	 * 店舗向け予約メール本文の置換
	 *
	 * @param text
	 * @param officeDto
	 * @param kokyakuDto
	 * @param reservationDto
	 * @param reservationDetailsList
	 * @param courseTicketList
	 * @param kokyakuDto
	 * @param displayServicePriceFlg true:Livemembers予約画面に料金を表示
	 * @param displayServicePriceFlg
	 * @param serviceTotalPrice
	 * @param priceInputFlg
	 * @param shopName メールに表示する店舗名
	 * @return
	 */
	protected String replaceTenpoMessage(
			String text,
			OfficeDto officeDto,
			KokyakuDto kokyakuDto,
			ReservationDto reservationDto,
			List<ReservationDetailsDto> reservationDetailsList,
			List<SalesCourseTicketsDetailsDto> courseTicketList,
			boolean displayServicePriceFlg,
			int serviceTotalPrice,
			boolean priceInputFlg,
			String shopName
			) {

		text = text.replace("{shopName}", shopName);
		//会社名
		//text = text.replace("{coKaiinSyaMei}", GrStr.nullChanged(this.getKaiinSyaMei(officeDto.getCompanyCd()), ""));
		//店舗名
		//text = text.replace("{ofName}", officeDto.getOfName());
		//予約年月日
		text = text.replace("{reservationDate}", GrDate.timestampToStr(reservationDto.getReservationDate(), "yyyy/MM/dd"));
		//開始時間
		text = text.replace("{reservationStartTime}", GrDate.timestampToStr(reservationDto.getReservationStartTime(), "HH:mm"));
		//終了時間
		String reservationEndTime = GrDate.timestampToStr(reservationDto.getReservationEndTime(), "HH:mm");

		//合計金額の表示
		//合計金額も{reservationEndTime}に表示する。（非表示の時に改行を出さないため）
		if (displayServicePriceFlg) {

			NumberFormat nfNum = NumberFormat.getNumberInstance();
			reservationEndTime += "\n" + "合計金額：\n" + nfNum.format(serviceTotalPrice) + " 円";

			//会計時金額入力の商品有り
			if (priceInputFlg) {
				reservationEndTime += "\n※別途追加料金が発生します";
			}
		}

		text = text.replace("{reservationEndTime}", reservationEndTime);

		//担当者名
		String tantouName = reservationDto.getTantouName();
		if(!reservationDto.isNominateFlg() && !GrStr.isBlank(tantouName)) {
			//指名なしかつ担当者名が設定されている場合「指名なし（担当者名）」にする
			text = text.replace("{tantouName}", (HmConst.NONE_STAFF_NAME + "（" + tantouName + "）"));
		}else {
			//指名ありまたは担当者名が設定されていない場合は従来と同じ
			if(GrStr.isBlank(tantouName))
				tantouName = HmConst.NONE_STAFF_NAME;	// 指名なし
			text = text.replace("{tantouName}", tantouName);
		}
		//会員番号
		text = text.replace("{kaiinNo}",  GrStr.nullChanged(kokyakuDto.getKyaPublicKaiinNo(), ""));
		//顧客名
		text = text.replace("{kyaName}", GrStr.nullChanged(kokyakuDto.getKyaName(), ""));
		//サービス
		String serviceList = "";
		for (ReservationDetailsDto reservationDetailsDto : reservationDetailsList) {
			serviceList += reservationDetailsDto.getGoodsName() + "\n";
		}
//チケットはreservationDetailsListに含まれているのでコメントアウト
//		if(null != courseTicketList) {
//			for(SalesCourseTicketsDetailsDto courseTicket : courseTicketList) {
//				serviceList += courseTicket.getCtdName() + "\n";
//			}
//		}
		if(GrStr.isBlank(serviceList))
			serviceList = Hmmk010Logic.UNDECIDED_NAME;	// 未定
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

	/***
	 * 担当者休日チェック
	 *
	 * @param tantouId        担当ID
	 * @param reservationDate 予約日
	 * @param kokyakuLoginDto 顧客ログインDTO
	 * @return true:OK false:NG
	 */
	public boolean validateHaUserHoliday(String tantouId, Timestamp reservationDate, KokyakuLoginDto kokyakuLoginDto) {

		//担当者休日チェック
		if (!GrStr.isBlank(tantouId)) {
			HaUserHolidayDto haUserHolidayDto =
				this.haUserHolidayDao.selectByCompanyCdHaUserIdHoliday(kokyakuLoginDto.getCompanyCd(), tantouId, reservationDate);
			if (haUserHolidayDto != null) {
				FacesMessageUtil.addErrorMessage("Eapp4102");
				return false;
			}
		}

		return true;
	}

	/**
	 * 休日判定
	 *
	 * @param companyCd				会社コード
	 * @param officeCd				オフィスコード
	 * @param checkDate				対象年月日
	 * @return boolean 判定結果(true:休日)
	 */
	protected boolean isHoliday(Integer companyCd, Integer officeCd, Timestamp checkDate) {

		String holiday = GrDate.timestampToStr(checkDate, "yyyy/MM/dd");
		HolidayDto holidayDto = this.holidayDao.selectByIdToOfficeCd(companyCd, holiday, officeCd);
		if(null == holidayDto)
			return false;
		if(holidayDto.isCancelFlg())
			return false;

		return true;
	}

	/**
	 * 指定された担当スタッフの休日か判定する
	 *
	 * @param companyCd				会社コード
	 * @param tantouId				担当スタッフID
	 * @param rsvDate				予約年月日
	 * @return List 予約可否判定結果を含む予約Dto(ReservationDto)リスト
	 */
	protected boolean isStaffHoliday(Integer companyCd, Integer officeCd, String tantouId, Timestamp rsvDate) {
		// 時間以下を切り捨て
		Timestamp holiday = GrDate.rdownTimestamp(rsvDate, "HOUR");
		if (this.haUserHolidayLogic.isNotImpossibleReserveDate(
				companyCd,
				officeCd,
				tantouId,
				holiday)) {
			// 担当者休日でない
			return false;
		}
		return true;
	}

	/**
	 * 予約マージン数を取得
	 *
	 * @return 予約マージン数
	 */
	public int getResrvMarginValue(Integer companyCd) {
		// 予約マージン数を取得
		Integer reservMarginValue = Integer.parseInt(this.hmCommonLogic.getStrParam(companyCd, null, RESERV_MARGIN_VALUE));
		return reservMarginValue;
	}

	/**
	 * 予約間隔を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 予約間隔(単位は分)
	 */
	public int getResrvMinuteValue(Integer companyCd, Integer officeCd) {

		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(companyCd, officeCd);

		// 予約間隔を取得
		Integer reservMinuteValue = psmDto.getPsmReservationUnitTime();
		return reservMinuteValue;
	}

	/**
	 * オンタイムから予約不可時間を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 予約マージン数
	 */
	public int getPsmReservationImpossibleOnTime(Integer companyCd, Integer officeCd) {
		// オンタイムから予約不可時間を取得
		PosSystemManageDto psmDto = this.posSystemManageDao.selectById2(companyCd, officeCd);
		if (psmDto != null && psmDto.getPsmReservationImpossibleOnTime() != null) {
			return psmDto.getPsmReservationImpossibleOnTime();
		}
		return 0;
	}

	/**
	 * 店舗座席数を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 店舗座席数
	 */
	public int getScSeatCount(Integer companyCd, Integer officeCd) {
		// 最新の座席数を取得
		SeatCountDto scDto = seatCountDao.selectSeat(companyCd, officeCd, GrDate.getSysDate());
		if(scDto != null && scDto.getScSeatCount() != null) {
			return scDto.getScSeatCount();
		}
		return 0;
	}

	/**
	 * 指名無し枠数を取得
	 *
	 * @param 会社コード
	 * @param 店舗コード
	 * @return 指名無し枠数
	 */
	public int getScNotNominateCapacity(Integer companyCd, Integer officeCd) {
		// 指名無し枠数を取得
		SeatCountDto scDto = this.seatCountDao.selectSeat(companyCd, officeCd, GrDate.getSysDate());
		if (scDto != null && scDto.getScNotNominateCapacity() != null) {
			return scDto.getScNotNominateCapacity();
		}
		return 0;
	}

	/**
	 * 予約可能期間日数
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getPsmAvailableReserveTerm( Integer companyCd, Integer officeCd ) {

		int ret = this.posSystemManageDao.selectPsmAvailableReserveTermById( companyCd, officeCd );
		if( ret > 0 ) {
			return ret;
		} else {
			return HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
		}

	}

	/**
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param rsvGdsGroupList
	 * @param resrvTimeList
	 * @return
	 */
	public List<ReservationTimeDto> createResvTimeList(
			Integer companyCd, Integer officeCd, List<RsvGoodsGroupDto> rsvGdsGroupList, List<ReservationTimeDto> resvTimeItems) {

		List<ReservationTimeDto> resvTimeList = new ArrayList<ReservationTimeDto>();
		ReservationTimeDto rtwDto = null;

		String goodsId = null;
		for (RsvGoodsGroupDto rggDto: rsvGdsGroupList) {
			for (RsvGoodsDto rgDto: rggDto.getRsvGoodsDtoItems()) {
				if (rgDto.getGoodsCheck()) {
					goodsId = rgDto.getGoodsId();
					break;
				}
			}
			if (goodsId != null) {
				break;
			}
		}
		Timestamp grdDate = resvTimeItems.get(0).getDate();

		List<GoodsReservationDatetimeDto> grdList = this.goodsReservationDatetimeDao.selectByGrdDate(companyCd, officeCd, goodsId, grdDate);

		for (GoodsReservationDatetimeDto grdDto: grdList) {
			for (ReservationTimeDto rtDto: resvTimeItems) {
				if (!rtDto.isReservation()) {
					continue;
				}
				if (grdDto.getGrdStartTime().compareTo(rtDto.getStartTime()) >= 0 && grdDto.getGrdStartTime().compareTo(rtDto.getEndTime()) < 0 ) {
					rtwDto = new ReservationTimeDto();
					rtwDto.setDate(rtDto.getDate());
					rtwDto.setStartTime(grdDto.getGrdStartTime());
					rtwDto.setEndTime(grdDto.getGrdEndTime());
					rtwDto.setStaffCount(rtDto.getStaffCount());
					rtwDto.setAllCount(rtDto.getAllCount());
					rtwDto.setReservStatus(rtDto.getReservStatus());
					rtwDto.setSpecificEquipmentCount(rtDto.getSpecificEquipmentCount());

					resvTimeList.add(rtwDto);
					break;
				}
			}
		}

		return resvTimeList;
	}

	/**
	 * 選択されたサービスの総料金を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 料金合計
	 */
	public int getServiceTotalPrice(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		int totalValue = 0;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					int value = rsvGdsDto.getGoodsPrice();
					totalValue += value;
				}
			}
		}
		return totalValue;
	}

	/***
	 * @return 選択中の商品IDを取得する
	 */
	public List<String> getSelectedGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		List<String> GoodsIdList = new ArrayList<String>();
		// 選択されている商品IDを取得する
		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rGdsDto : rGdsItems){
				// 商品選択でチェック済
				if(rGdsDto.getGoodsCheck())
					GoodsIdList.add(rGdsDto.getGoodsId());
			}
		}
		return GoodsIdList;
	}

	/***
	 * 未使用コースチケット・回数券 リンク 表示・非表示判定
	 * @return
	 */
	public boolean isDispCourseTickets(Integer companyCd, String kyaKaiinNo) {
		int cnt = this.salesCourseTicketsDao.selectCntAvailableByKaiinNo( companyCd, kyaKaiinNo );
		return cnt > 0 ? true : false;
	}

	/***
	 * Unused sales monthly membership fee ticket/ticket link Display/non-display judgment
	 * @return
	 */
	public boolean isDispMonthlyMembershipTickets(Integer companyCd, String kyaKaiinNo, int psmAvailableReserveTerm) {
		int cnt = this.salesMonthlyMembershipFeePaymentDao.selectCntAvailableByKaiinNo( companyCd, kyaKaiinNo, psmAvailableReserveTerm );
		return cnt > 0 ? true : false;
	}

	/**
	 * 顧客が所有する未使用コースチケットの取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public List<SalesCourseTicketsDto> getSalesCourseTicketsDtoListByKaiinNo(Integer companyCd, String kaiinNo) {

		return salesCourseTicketsDao.selectByKaiinNoNotUse(companyCd, kaiinNo);
	}

	/**
	 * 未使用コースチケット明細の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo) {

		return salesCourseTicketsDetailsDao.selectBySalesCourseTicketsNoNotUse(companyCd, officeCd, termId, salesCourseTicketsNo);
	}

	/**
	 * コースチケット単位の商品リストを取得する
	 * @param companyCd 会社コード
	 * @param goodsGroup  商品グループコード
	 * @param salesCourseTicketsDtoItems 販売済コースチケット
	 * @param salesCourseTicketsDetailsDtoItemsList  販売済コースチケット明細
	 * @return コースチケット単位の商品リスト
	 */
	public List<RsvGoodsGroupDto> getCourseTicketList(Integer companyCd, Integer officeCd,
			List<SalesCourseTicketsDto> salesCourseTicketsDtoItems,
			ArrayList<List<SalesCourseTicketsDetailsDto>> salesCourseTicketsDetailsDtoItemsList) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = null;

		if (salesCourseTicketsDtoItems == null) {
			return rsvGoodsGroupDtoList;
		}

		Integer dspOrder = 0;
		for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(sctDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(sctDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(sctDto.getGoodsName());
			rsvGdsGrpDto.setDspOrder(dspOrder);
			dspOrder = dspOrder + 1;
			//rsvGdsGrpDto.setWorkingHours(sctDto.getTotalWorkingMins());

			int calcMinute = 0;
			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

//			for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size() - 1; i++) {
			for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size(); i++) {
				List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems =
					salesCourseTicketsDetailsDtoItemsList.get(i);
				if(0 >= salesCourseTicketsDetailsDtoItems.size())
					continue;

				for(SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
					if (sctDto.getCompanyCd().equals(sctdDto.getCompanyCd())
							&& sctDto.getOfficeCd().equals(sctdDto.getOfficeCd())
							&& sctDto.getTermId().equals(sctdDto.getTermId())
							&& sctDto.getSalesCourseTicketsNo().equals(sctdDto.getSalesCourseTicketsNo())) {

						RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
						rsvGdsDto.setSalesRoundId(sctdDto.getSalesRoundNo());
						rsvGdsDto.setGoodsId(sctdDto.getGoodsId());
						rsvGdsDto.setGoodsName(sctdDto.getCtdName());
						rsvGdsDto.setSctTermId(sctDto.getTermId());
						rsvGdsDto.setSalesCourseTicketsNo(sctDto.getSalesCourseTicketsNo());
						if (sctdDto.getWorkingMins() != null) {
							calcMinute = calcMinute + GrDate.TimestampToMinute(sctdDto.getWorkingMins());
							rsvGdsDto.setWorkingHours(GrDate.TimestampToUTC(sctdDto.getWorkingMins()));
						} else {
							rsvGdsDto.setWorkingHours(new Timestamp(0));
						}
						// 料金の取得
						if(sctdDto.getAvailablePrice() != null) {
							rsvGdsDto.setGoodsPrice(sctdDto.getAvailablePrice());
						}else{
							rsvGdsDto.setGoodsPrice(0);
						}

						rsvGdsDto.setGoodsCheck(false);
						rsvGoodsDtoList.add(rsvGdsDto);
					}
				}
			}

			// 時間合計
			rsvGdsGrpDto.setWorkingHours(GrDate.TimestampToUTC(GrDate.minuteToTimestamp(calcMinute)));
			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}

	/**
	 * Get a product list for each monthly membership ticket
	 *
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param salesMonthlyMembershipFeePaymentDtoItems
	 * @param salesMonthlyMembershipFeeTicketsDtoItemsList
	 * @return Product list by monthly membership ticket
	 */
	public List<RsvGoodsGroupDto> getMonthlyMembershipFeeList(Integer companyCd, Integer officeCd,
			List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems,
			ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>> salesMonthlyMembershipFeeTicketsDtoItemsList) {

		List<RsvGoodsGroupDto> rsvGoodsGroupDtoList = new ArrayList<RsvGoodsGroupDto>();
		List<RsvGoodsDto> rsvGoodsDtoList = null;

		if (salesMonthlyMembershipFeePaymentDtoItems == null || salesMonthlyMembershipFeeTicketsDtoItemsList == null) {
			return rsvGoodsGroupDtoList;
		}

		Integer dspOrder = 0;
		for (SalesMonthlyMembershipFeePaymentDto smmfpDto : salesMonthlyMembershipFeePaymentDtoItems) {
			RsvGoodsGroupDto rsvGdsGrpDto = new RsvGoodsGroupDto();
			rsvGdsGrpDto.setCompanyCd(smmfpDto.getCompanyCd());
			rsvGdsGrpDto.setGoodsGroup(smmfpDto.getGoodsGroup());
			rsvGdsGrpDto.setGoodsGroupName(smmfpDto.getGoodsName());
			rsvGdsGrpDto.setEffectiveStartDate(smmfpDto.getEffectiveStartDate());
			rsvGdsGrpDto.setExpirationDate(smmfpDto.getExpirationDate());
			rsvGdsGrpDto.setDspOrder(dspOrder);
			dspOrder = dspOrder + 1;

			int calcMinute = 0;
			rsvGoodsDtoList = new ArrayList<RsvGoodsDto>();

			for (int i = 0; i < salesMonthlyMembershipFeeTicketsDtoItemsList.size(); i++) {
				List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems =
						salesMonthlyMembershipFeeTicketsDtoItemsList.get(i);

				for (SalesMonthlyMembershipFeeTicketsDto smmftDto : salesMonthlyMembershipFeeTicketsDtoItems) {
					if (smmfpDto.getCompanyCd().equals(smmftDto.getCompanyCd())
							&& smmfpDto.getOfficeCd().equals(smmftDto.getOfficeCd())
							&& smmfpDto.getTermId().equals(smmftDto.getTermId())
							&& smmfpDto.getSmmfgNo().equals(smmftDto.getSmmfgNo())
							&& smmfpDto.getSmmfpNo().equals(smmftDto.getSmmfpNo())
							&& smmfpDto.getRegistKbn().equals(smmftDto.getRegistKbn())) {

						RsvGoodsDto rsvGdsDto = new RsvGoodsDto();
						rsvGdsDto.setSalesRoundId(smmftDto.getRoundNo());
						rsvGdsDto.setGoodsId(smmftDto.getGoodsId());
						rsvGdsDto.setGoodsName(smmftDto.getSmmfgName());
						rsvGdsDto.setSalesCourseTicketsNo(smmftDto.getSmmftNo());
						if (smmftDto.getWorkingMins() != null) {
							calcMinute = calcMinute + smmftDto.getWorkingMins();

							rsvGdsDto.setWorkingHours(GrDate.TimestampToUTC(
									new Timestamp(TimeUnit.MINUTES.toMillis(smmftDto.getWorkingMins()))));
						} else {
							rsvGdsDto.setWorkingHours(new Timestamp(0));
						}
						// 料金の取得
						if (smmftDto.getSaleProceeds() != null) {
							rsvGdsDto.setGoodsPrice(smmftDto.getSaleProceeds());
						} else {
							rsvGdsDto.setGoodsPrice(0);
						}

						rsvGdsDto.setGoodsCheck(false);
						rsvGoodsDtoList.add(rsvGdsDto);
					}
				}
			}
			// }
			// 時間合計
			rsvGdsGrpDto.setWorkingHours(GrDate.TimestampToUTC(GrDate.minuteToTimestamp(calcMinute)));
			rsvGdsGrpDto.setRsvGoodsDtoItems(rsvGoodsDtoList);
			rsvGoodsGroupDtoList.add(rsvGdsGrpDto);
		}

		return rsvGoodsGroupDtoList;
	}

	/**
	 * 選択したチケット詳細を取得する
	 * @param rsvCourseTicketItems コースチケット単位の商品リスト
	 * @param salesCourseTicketsDtoItems  販売済コースチケット
	 * @param salesCourseTicketsDetailsDtoItemsList  販売済コースチケット明細
	 * @return サービス選択画面で選択した販売済コースチケット明細リスト
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoList(
			List<RsvGoodsGroupDto> rsvCourseTicketItems,
			List<SalesCourseTicketsDto> salesCourseTicketsDtoItems,
			ArrayList<List<SalesCourseTicketsDetailsDto>> salesCourseTicketsDetailsDtoItemsList) {

		List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems = new ArrayList<SalesCourseTicketsDetailsDto>();;

		Integer sctdCnt = 0;
		boolean selectCoursetickets = false;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					selectCoursetickets = false;
					for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
						if (rsvGdsGroupDto.getCompanyCd().equals(sctDto.getCompanyCd())
								&& rsvGdsGroupDto.getGoodsGroup().equals(sctDto.getGoodsGroup())) {
//							for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size() - 1; i++) {
							for (int i = 0; i < salesCourseTicketsDetailsDtoItemsList.size(); i++) {
								List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems =
									salesCourseTicketsDetailsDtoItemsList.get(i);
								if(0 >= salesCourseTicketsDetailsDtoItems.size())
									continue;

								for(SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
									if (sctDto.getCompanyCd().equals(sctdDto.getCompanyCd())
											&& sctDto.getOfficeCd().equals(sctdDto.getOfficeCd())
											&& sctDto.getTermId().equals(sctdDto.getTermId())
											&& sctDto.getSalesCourseTicketsNo().equals(sctdDto.getSalesCourseTicketsNo())
											&& sctdDto.getSalesRoundNo().equals(rsvGdsDto.getSalesRoundId())
											&& rsvGdsDto.getGoodsName() != null
											&& rsvGdsDto.getGoodsName().equals(sctdDto.getCtdName())
											&& rsvGdsDto.getSctTermId().equals(sctdDto.getTermId())
											&& rsvGdsDto.getSalesCourseTicketsNo().equals(sctdDto.getSalesCourseTicketsNo())) {
										sctdDto.setLimitDate(sctDto.getLimitDate());
										// セッションに格納
										selectedSalesCourseTicketsDetailsDtoItems.add(sctdDto);
										sctdCnt = sctdCnt + 1;
										selectCoursetickets = true;
									}
								}
								if (selectCoursetickets) {
									break;
								}
							}
						}
					}
				}
			}
		}
		return selectedSalesCourseTicketsDetailsDtoItems;
	}

	/**
	 * 選択された商品のリストを取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemListTickets(List<RsvGoodsGroupDto> rsvCourseTicketItems,
			List<RsvGoodsGroupDto> rsvMMTicketItems) {

		List<ReservationDetailsDto> serviceItemTicketsList = new ArrayList<ReservationDetailsDto>();

		if (null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDtoTickets = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDtoTickets.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDtoTickets.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDtoTickets.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDtoTickets.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemTicketsList.add(reservationDetailsDtoTickets);
					}
				}
			}
		}

		if (null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDtoTickets = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDtoTickets.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDtoTickets.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDtoTickets.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDtoTickets.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemTicketsList.add(reservationDetailsDtoTickets);
					}
				}
			}
		}

		return serviceItemTicketsList;
	}

	/**
	 * 選択されたサービスの総作業時間を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeTickets(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		if (null != rsvGoodsGroupDtoItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		return totalTime;
	}

	/**
	 * 未定のリストを取得する（コースチケット）。
	 *
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemListUndecidedTickets() {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();
		ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

		// 商品グループ
		reservationDetailsDto.setGoodsGroup(null);
		// 商品ID
		reservationDetailsDto.setGoodsId(null);
		// 商品グループ名
		reservationDetailsDto.setGoodsGroupName(null);
		// 商品名
		reservationDetailsDto.setGoodsName(null);

		serviceItemList.add(reservationDetailsDto);

		return serviceItemList;
	}

	/**
	 * 未定の作業時間を取得する（コースチケット）。
	 *
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeUndecidedTickets() {

		// 「未定」作業時間
		Calendar cal = Calendar.getInstance();
		cal.clear();
		cal.add(Calendar.HOUR_OF_DAY, 0);	// 作業時間は1時間

		return cal;
	}

	/**
	 * 予約詳細（コースチケット）を取得する
	 * @param reservationDto
	 * @return
	 */
	public List<SalesCourseTicketsDetailsDto> getReservationCourseTickets(ReservationDto reservationDto) {
		List<SalesCourseTicketsDetailsDto> lstCourseTicket =
			salesCourseTicketsDetailsDao.selectByreservationCd(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		return lstCourseTicket;
	}

	/* Add start n.shinki 予約の排他制御の修正 */
	/**
	 * 予約可能数の取得
	 * @return
	 */
	public Integer getReservationPossibleCount(){

		return this.rsvPossibleCount;
	}
	/**
	 * 予約可能か否かの判定処理
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @return
	 *
	 */
	public boolean isReservationOK(Integer companyCd, Integer officeCd, String kaiinNo){

		//予約可能数設定テーブルから該当店舗の予約可能数を取得する
		ReservationPossibleCountDto dto = reservationPossibleCountDao.selectById(companyCd,officeCd);

		//レコードが存在しない場合は無制限。trueを返却
		if (dto==null){
			return true;
		}

		this.rsvPossibleCount = dto.getPossibleCount();
		if (this.rsvPossibleCount == 0){
			return true;
		}

		//予約テーブル(reservation)を対象ユーザー且つ会計済みフラグが未会計で
		//且つ検索日(検索日も含む)以降の予約の件数を取得する。
		Integer count = reservationDao.selectCountReservation(companyCd, officeCd, kaiinNo, GrDate.getSysDateTimeStr("yyyyMMdd HHmmss"));

		//予約可能数より小さい場合はtrue
		if (count < this.rsvPossibleCount){
			return true;
		} else {
		//そうでない場合はfalse
			return false;
		}
	}
	/* Add end n.shinki 予約の排他制御の修正 */

	/**
	 * 選択されたサービスの総作業時間を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTime(List<RsvGoodsGroupDto> rsvCourseTicketItems,
			List<RsvGoodsGroupDto> rsvMMTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		if (null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		if (null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		return totalTime;
	}

	/**
	 * 未定の作業時間を取得する。
	 *
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeUndecided() {

		// 「未定」作業時間
		Calendar cal = Calendar.getInstance();
		cal.clear();
		cal.add(Calendar.HOUR_OF_DAY, Hmmk010Logic.UNDECIDED_TIME);	// 作業時間は1時間

		return cal;
	}

	/**
	 * 指名無しでの予約で
	 * 作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
	 *
	 * @param companyCd						会社コード
	 * @param officeCd							店舗コード
	 * @param reservationDate					予約年月日
	 * @param calCdtStTime						営業開始時間
	 * @param calCdtEdTime						営業終了時間
	 * @param reservMarginValue				予約マージン数
	 * @param reservMinuteValue				予約時間単位(単位は分)
	 * @param totalWorkTime					サービス作業時間
	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
	 * @param seatCount						店舗座席数
	 * @param goodsIdList						選択商品リスト（利用コースチケットリストも含む）
	 * @param rsvDtoList						当日の全予約
	 * @param rsvTimeList						予約枠
	 * @param tmLastReserveTime				最終予約可能時間
	 * @param notNominateCapacity				指名なしの対応可能人数
	 * @throws ParseException
	 *
	 */
	protected void hansokuUserReservationMap(Integer companyCd, Integer officeCd, Timestamp reservationDate
			,Calendar calCdtStTime, Calendar calCdtEdTime, int reservMarginValue, int reservMinuteValue, Calendar totalWorkTime
			,int psmReservationImpossibleOnTime, int seatCount, List<String> goodsIdList, List<ReservationDto> rsvDtoList
			,List<ReservationTimeDto> rsvTimeList, Timestamp tmLastReserveTime, int notNominateCapacity) throws ParseException {

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);

		//スタッフごとに予約枠のリストを作る
		HashMap<HansokuUserDto, List<ReservationTimeDto>> reservationMap = new HashMap<HansokuUserDto, List<ReservationTimeDto>>();
		List<ReservationTimeDto> reservationTimeDtoList = null;
		ReservationTimeDto reservationTimeDto = null;

		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

			reservationTimeDtoList = getJudgeResrvTimeList(
					companyCd, officeCd, hansokuUserDto, reservationDate, calCdtStTime, calCdtEdTime, reservMarginValue
					, reservMinuteValue, totalWorkTime, psmReservationImpossibleOnTime, seatCount, rsvDtoList
					, true, tmLastReserveTime, notNominateCapacity, false, goodsIdList);

			reservationMap.put(hansokuUserDto, reservationTimeDtoList);
		}

		//スタッフの予約枠ごとにスタッフが担当する予約数を入れる
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

			reservationTimeDtoList = reservationMap.get(hansokuUserDto);
			for(ReservationDto rsvDto : rsvDtoList) {

				if (!hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
					continue;
				}
				// 予約毎チェック処理
				Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
				Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());

				for (ReservationTimeDto rsvTimeTbl : reservationTimeDtoList) {
					// 予約タイムリストのチェック
					Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
					Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());
					if(
							(calStart.equals(calRsvStTime) ||
							(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
							(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
							(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
							(calEnd.equals(calRsvEdTime)))) {
						rsvTimeTbl.addSameTimeStaffCnt();	// 担当スタッフ予約数加算

					}
				}
			}
		}

		//作業開始から終了まで一人のスタッフが対応できるか予約枠ごとに確認
		ReservationTimeDto rsvTimeTbl = null;
		Timestamp endTime = null;
		for(int i=0; i < rsvTimeList.size(); i++) {
			rsvTimeTbl = rsvTimeList.get(i);

			if (!rsvTimeTbl.isReservation()) {
				continue;
			}
			//対応できるスタッフがいないフラグ
			boolean ReserveNGFlg = true;
			//スタッフごとに予約枠の開始時間から作業終了までの時間帯で予約可否を確認
			for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {

				reservationTimeDtoList = reservationMap.get(hansokuUserDto);
				//スタッフが休日ならば対象外
				if (reservationTimeDtoList == null || reservationTimeDtoList.size() != rsvTimeList.size()) {
					continue;
				}
				//作業終了時間
				endTime = reservationTimeDtoList.get(i).getStartTime();
				endTime = GrDate.addHourTimestamp(endTime, totalWorkTime.get(Calendar.HOUR_OF_DAY));
				endTime = GrDate.addMinuteTimestamp(endTime, totalWorkTime.get(Calendar.MINUTE));

				boolean userNGFlg = false;
				for (int n = i; n < reservationTimeDtoList.size(); n++) {
					reservationTimeDto = reservationTimeDtoList.get(n);
					//「予約可能」以外なら終了
					if (n == i && !ReservationTimeDto.ReservStatus.OK.equals(reservationTimeDto.getReservStatus())) {
						userNGFlg = true;
						break;
					}
					//作業時間終了まで
					if (GrDate.checkTime(reservationTimeDto.getEndTime(), endTime)) {
						break;
					}
					if (hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0) {
						//WEB予約可能人数分入っていれば終了
						if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacityWeb()) {
							userNGFlg = true;
							break;
						}
					} else {
						//予約が対応可能人数分入っていれば終了
						if (reservationTimeDto.getSameTimeStaffCnt() >= hansokuUserDto.getReservationCapacity()) {
							userNGFlg = true;
							break;
						}
					}
				}
				//対応できるスタッフが入れば終了
				if (!userNGFlg) {
					ReserveNGFlg = false;
					break;
				}
			}
			//誰も対応できない
			if (ReserveNGFlg) {
				rsvTimeTbl.setReservStatusNgOverLimitAll();
			}
		}
	}

	/**
	 * 対応不可能商品のチェック
	 * チケット#2258の対応
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @param calCdtStTime
	 * @param calCdtEdTime
	 * @param totalWorkTime
	 * @param goodsIdList
	 * @param rsvTimeList
	 * @throws ParseException
	 */
	public void checkNoHandleGoods(Integer companyCd, Integer officeCd, Timestamp reservationDate
			,Calendar calCdtStTime, Calendar calCdtEdTime
			,Calendar totalWorkTime, List<String> goodsIdList
			, List<ReservationTimeDto> rsvTimeList
			) throws ParseException {

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
		if (hansokuUserDtoList != null && hansokuUserDtoList.size() > 0) {

			//店舗内の全スタッフIDリスト
			List<String> userIdList = new ArrayList<String>();
			for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
				userIdList.add(hansokuUserDto.getHaUserId());
			}

			//今回予約内の対応不可能商品IDリスト
			List<String> noHandleGoodsIdList = null;
			if (userIdList != null && goodsIdList != null && userIdList.size() > 0 && goodsIdList.size() > 0) {
				noHandleGoodsIdList = this.haUserNotGoodsDao.selectNoHandleGoodsIdList(companyCd, userIdList, goodsIdList);
			}
			if (noHandleGoodsIdList != null && noHandleGoodsIdList.size() > 0) {

				//今回予約内の対応不可能商品を予約している他の予約
				List<ReservationDto> noHandleReservationDtoList = this.reservationDao.selectReservationByGoodsId(companyCd, officeCd,
						GrDate.timestampToStr(reservationDate, "yyyyMMdd"), noHandleGoodsIdList);
				if (noHandleReservationDtoList != null && noHandleReservationDtoList.size() > 0) {

					//対応不可商品を対応できるスタッフの対応可能人数の合計
					Integer sumReservationCapacity = this.hansokuUserDao.selectSumReservationCapacity(companyCd, officeCd, noHandleGoodsIdList, userIdList);

					//全時間対象
					for (ReservationTimeDto rsvTime : rsvTimeList) {
						if(rsvTime.getReservStatus().equals(ReservStatus.OK)) {
							Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTime.getStartTime());
							//Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTime.getEndTime());
							Timestamp rsvTime_end = GrDate.addHourTimestamp(rsvTime.getStartTime(), totalWorkTime.get(Calendar.HOUR_OF_DAY));
							rsvTime_end = GrDate.addMinuteTimestamp(rsvTime_end, totalWorkTime.get(Calendar.MINUTE));
							Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTime_end);

							//他の予約数
							int noHandleReservationCnt = 0;
							for (ReservationDto reservationDto : noHandleReservationDtoList) {

								//予約時間
								Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(reservationDto.getReservationStartTime());
								Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(reservationDto.getReservationEndTime());

								//(予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
								//(判定開始時刻 = 予約開始時刻 OR
								//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
								//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
								//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
								//(判定終了時刻 = 予約終了時刻))
								//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
								if((rsvTime.isReservation() || rsvTime.isOverTime() || rsvTime.isTimeStaff()) &&
										(calStart.equals(calRsvStTime) ||
										(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
										(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
										(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
										(calEnd.equals(calRsvEdTime)))) {

									noHandleReservationCnt++;
								}
							}

							//登録済みの予約数 >= 対応可能人数合計ならば、予約不可
							if (noHandleReservationCnt >= sumReservationCapacity) {
								rsvTime.setReservStatusNgOverLimitAll();
							}
						}
					}
				}
			}
		}
	}

	/**
	 * 指定された日付の営業時間を5分間隔で予約可能判定し予約タイムリストを返す
	 *
	 * @param companyCd						会社コード
	 * @param officeCd							店舗コード
	 * @param hansokuUserDto					販売促進ユーザDto
	 * @param reservationDate					予約年月日
	 * @param calStTime						営業開始時間
	 * @param calEdTime						営業終了時間
	 * @param reservMarginValue				予約マージン数
	 * @param reservMinuteValue				予約時間単位(単位は分)
	 * @param totalWorkTime					サービス作業時間
	 * @param psmReservationImpossibleOnTime	オンタイムから予約不可時間
	 * @param seatCount						店舗座席数
	 * @param rsvDtoList						当日の全予約
	 * @param errIgnoreFlg						trueでエラーを無視
	 * 											（作業開始から終了まで一人のスタッフが対応できるか判断する際に全スタッフに対して、
	 * 											このメソッドを呼び出すときはエラーを無視する）
	 * @param tmLastReserveTime				最終予約可能時間
	 * @param notNominateCapacity				指名なしの対応可能人数
	 * @param allStaffCapacityCheck			trueのとき、対象時間帯の予約数と全スタッフの対応可能人数の比較チェックをする(#3861)。
	 * 											hansokuUserReservationMap()から呼ばれた場合はfalse。
	 * @param goodsIdList						選択商品リスト（利用コースチケットリストも含む）
	 *
	 * @return List							予約可否判定結果を含む予約Dto(ReservationDto)リスト
	 * @throws ParseException
	 */
	protected List<ReservationTimeDto> getJudgeResrvTimeList(Integer companyCd, Integer officeCd, HansokuUserDto hansokuUserDto
			,Timestamp reservationDate, Calendar calCdtStTime, Calendar calCdtEdTime, int reservMarginValue, int reservMinuteValue
			,Calendar totalWorkTime, int psmReservationImpossibleOnTime, int seatCount, List<ReservationDto> rsvDtoList
			,boolean errIgnoreFlg, Timestamp tmLastReserveTime, int notNominateCapacity, boolean allStaffCapacityCheck
			, List<String> goodsIdList) throws ParseException {

		// 休日判定 お店の休業日
		if(isHoliday(companyCd, officeCd, reservationDate)) {
			// 休業日 データ設定
			return getHolidayData(reservationDate, false, reservMinuteValue);
		}
		// 休日判定 担当スタッフの休み
		if(null != hansokuUserDto && isStaffHoliday(companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate)) {
			if (!errIgnoreFlg) {
				FacesMessageUtil.addErrorMessage("Eapp4102");
			}
			// 担当スタッフ 休日データ設定
			return getHolidayData(reservationDate, true, reservMinuteValue);
		}

		List<HaUserHelpDto> lstOtherHelpUser = new ArrayList<HaUserHelpDto>();
		List<HaUserHelpDto> lstHelpUser = new ArrayList<HaUserHelpDto>();
		int nExistOffice = 0;
		if (hansokuUserDto != null) {
			// 他店舗ヘルプ状況を取得する
			lstOtherHelpUser = this.haUserHelpDao.selectListByOtherOfficeHelp(
					companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate);
			// 自店舗ヘルプ担当者を取得する
			lstHelpUser = this.haUserHelpDao.selectListByHelpUser(
					companyCd, officeCd, hansokuUserDto.getHaUserId(), reservationDate);
			// 他店舗所属はヘルプユーザとみなす
			nExistOffice = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, hansokuUserDto.getHaUserId());
		}
		boolean isHelpUser = nExistOffice == 0 ? true:false;

		Calendar workTime = (Calendar)calCdtEdTime.clone();				// 営業終了時刻までにサービスを完了させるための作業開始時刻
		if (totalWorkTime != null) {
			workTime.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
			workTime.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
			workTime.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
		}

		Timestamp currentTs = GrDate.getSysTimestamp();
		boolean todayFlag = reservationDate.equals(GrDate.rdownTimestamp(currentTs, "HOUR"));
		Calendar currentTime = GrDate.cnvTimestamp2Calendar(currentTs);
		Calendar rioTime = (Calendar)currentTime.clone();
		rioTime.add(Calendar.HOUR, psmReservationImpossibleOnTime);

		 // 一番早い営業開始時刻
		Calendar startTime = GrDate.cnvTimestampTime2Calendar(reservationDate, this.fastOpenTime);
		 // 一番遅い営業終了時刻 (翌日を考慮)
		Calendar endTime= GrDate.cnvTimestampTime2Calendar(reservationDate, this.lateCloseTime);
		// 終了時刻が開始時刻より前の場合は翌日にする
		if (true == this.nextDayCloseFlag)
			endTime.add(Calendar.DATE, 1);

		// 予約受付開始時間の調整(分を予約時間単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / reservMinuteValue) * reservMinuteValue;
		if(0 < (stMm % reservMinuteValue)) {
			diffMm += reservMinuteValue;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();

		// 当日分の出勤レコード
		HaUserHolidayTimeDto[] workdayList = null;
		// 前日分の出勤レコード
		HaUserHolidayTimeDto[] beforeDateWorkdayList = null;

		//勤怠管理が有効か判断
		boolean haUserAttendanceEnable = this.haUserHolidayLogic.isHaUserAttendanceEnable(companyCd);

		if (hansokuUserDto != null) {

			// 予約日「当日」分のシフト
			Date dtDate = null;
			try {
				dtDate = GrDate.timestampToDate(reservationDate);
			} catch(ParseException e) {}

			workdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, hansokuUserDto.getHaUserId(), dtDate, dtDate);

			// 予約日「前日」分のシフト
			// （時間が翌日（24時以降）になる予約のため）
			Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
			try {
				dtDate = GrDate.timestampToDate(beforeDate);
			} catch(ParseException e) {}

			beforeDateWorkdayList = this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, hansokuUserDto.getHaUserId(), dtDate, dtDate);
		}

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

		//１営業日分の予約タイムリストを作成する
		while( startTime.before(endTime) ) {
			ReservationTimeDto timeTable = new ReservationTimeDto();

			timeTable.setDate(reservationDate);
			timeTable.setStartTime(new Timestamp(startTime.getTimeInMillis()));

			// 予約可能判定フラグ設定
			if(todayFlag && startTime.before(currentTime)) {
				timeTable.setReservStatusNgPassed();	// 過去の時刻は予約不可能
			}

			// 営業開始時間外
			else if(startTime.before(calCdtStTime)) {
				timeTable.setReservStatusNgBefore();
			}

			// 営業終了時間外
			else if(startTime.equals(calCdtEdTime) || startTime.after(calCdtEdTime)) {
				timeTable.setReservStatusNgAfter();
			}
			else if (hansokuUserDto != null) {

				// 予約終了時刻
				Calendar rsvEndTime = (Calendar)startTime.clone();
				rsvEndTime.add(Calendar.HOUR_OF_DAY, totalWorkTime.get(Calendar.HOUR_OF_DAY));
				rsvEndTime.add(Calendar.MINUTE,  totalWorkTime.get(Calendar.MINUTE));
				rsvEndTime.add(Calendar.SECOND,  totalWorkTime.get(Calendar.SECOND));

				Timestamp tmStart = new Timestamp(startTime.getTimeInMillis());
				Timestamp tmEnd = new Timestamp(rsvEndTime.getTimeInMillis());

				if (!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
						companyCd,
						officeCd,
						hansokuUserDto.getHaUserId(),
						reservationDate,
						tmStart,
						tmEnd, workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {
//					//	担当者の予約不可時間に該当する場合
//					//	timeTable.setReservStatusNotTimeStaff();
//					//	既に予約が入ってる場合に担当者の予約不可時間に該当すると予約がカウントされなくなる
//					//	※一番最後に作業時間を加味した勤務時間外を不可時間に戻す
//					if (rsvDtoList != null && getMatchTantouIdCount(hansokuUserDto.getHaUserId(), rsvDtoList) > 0) {
//						Calendar calStart = GrDate.cnvTimestamp2Calendar(timeTable.getStartTime());
//						Calendar calEnd = GrDate.cnvTimestamp2Calendar(timeTable.getStartTime());
//						calEnd.add(Calendar.MINUTE, 5);
//						for (ReservationDto rsvDto : rsvDtoList) {
//							if (!hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
//								continue;
//							}
//							Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
//							calStaffStTime.add(Calendar.MINUTE, 5);
//							Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());
//							calStaffEdTime.add(Calendar.MINUTE, -5);
//							if (calEnd.before(calStaffStTime) || calStart.after(calStaffEdTime)) {
//								timeTable.setReservStatusNotTimeStaff();
//							}
//						}
//					} else {
						timeTable.setReservStatusNotTimeStaff();
//					}
				} else {

					//担当者が他店へヘルプ中、またはヘルプユーザで予約不可
					if (!this.haUserHolidayLogic.helpStaffCheck(lstOtherHelpUser, tmStart, tmEnd, isHelpUser, lstHelpUser, reservationDate)) {
						timeTable.setReservStatusNotTimeStaff();
					}
				}

			}

			if(timeTable.getReservStatus().equals(ReservStatus.OK)) {
				// 作業開始時刻チェック(営業時間内に作業が終了するか)
				if(timeTable.isReservation() && startTime.after(workTime)) {
					timeTable.setReservStatusNgOverTime();	//営業時間内に作業が終了しないため予約不可能
				}// オンタイムから予約不可時間
				else if(todayFlag && startTime.before(rioTime)) {
					timeTable.setReservStatusNgImpossibleOnTime();
				}
			}

//			startTime.add(Calendar.MINUTE, reservMinuteValue);	// 予約時間単位加算
			startTime.add(Calendar.MINUTE, 5);	// 5分加算

			// 営業終了時刻は超えるかチェック
			if(startTime.after(endTime)) {
				timeTable.setEndTime(new Timestamp(endTime.getTimeInMillis()));	// 営業終了時刻が終了時刻
			} else {
				timeTable.setEndTime(new Timestamp(startTime.getTimeInMillis()));
			}

			rsvTimeList.add(timeTable);
		}	// End of for

		// 値が0の場合は座席数指定なしと見なす(座席数による制限なし)
		if(reservMarginValue < seatCount) {
			seatCount -= reservMarginValue;	// マージン数を減算
		}

		// バグ・障害 #3861 対応
		// 全スタッフの対応可能人数を算出。ただし、当日お休みのスタッフは除外
		List<HansokuUserDto> hansokuUserList = null;
//		Integer attendanceStaff = 0;
		List<String> lmStaff = new ArrayList<String>();
		if (allStaffCapacityCheck) {

			//当日対応可能スタッフ
			//スタッフ取得の条件に対応可能商品を含めない（全予約と商品対応可能スタッフの対応可能人数を比較していたため、空きがあるのに予約が取れない）
			//doc\3.詳細設計\LiveMembers\スタッフ取得の条件に対応可能商品を含めない.xlsx
			//指名無しの場合は商品対応できるスタッフが居るか確認
			if (hansokuUserDto == null) {

				hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, goodsIdList, calCdtStTime, calCdtEdTime, true);
				if (hansokuUserList == null || hansokuUserList.size() == 0) {
					hansokuUserList = new ArrayList<HansokuUserDto>();
				} else {
					hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
				}
			} else {
				hansokuUserList = this.haUserHolidayLogic.getHansokuUserAndHelp(companyCd, officeCd, null, calCdtStTime, calCdtEdTime, true);
			}

			if (hansokuUserList != null) {

				for(HansokuUserDto haUserDto : hansokuUserList) {

					// 店員の予約不可チェックフラグ
					haUserDto.setNotImpossibleReserveDay(this.haUserHolidayLogic.isNotImpossibleReserveDate(
							companyCd,
							officeCd,
							haUserDto.getHaUserId(),
							reservationDate));

					Date dtDate = null;
					try {
						dtDate = GrDate.timestampToDate(reservationDate);
					} catch(ParseException e) {}

					// 予約日「当日」分のシフト
					haUserDto.setWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

					// 予約日「前日」分のシフトでチェックする
					// （時間が翌日（24時以降）になる予約のため）
					Timestamp beforeDate = GrDate.addDate(reservationDate, -1);
					try {
						dtDate = GrDate.timestampToDate(beforeDate);
					} catch(ParseException e) {}

					// 前日分の出勤レコード
					haUserDto.setBeforeDateWorkdayList(this.haUserHolidayTimeDao.selectHaUserWorkdayList(companyCd, officeCd, haUserDto.getHaUserId(), dtDate, dtDate));

					// 他店舗ヘルプ状況を取得する
					haUserDto.setLstOtherHelpUser(this.haUserHelpDao.selectListByOtherOfficeHelp(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));

					// 自店舗ヘルプ担当者を取得する
					haUserDto.setLstHelpUser(this.haUserHelpDao.selectListByHelpUser(companyCd, officeCd, haUserDto.getHaUserId(), reservationDate));

					// 他店舗所属はヘルプユーザとみなす
					int eo = tenpoGroupMappingDao.existByHaUserIdOfficeCd(companyCd, officeCd, haUserDto.getHaUserId());
					haUserDto.setHelpUser(eo == 0 ? true:false);

//					// WEB予約可能な出勤スタッフを数える
//					Integer reservationCapacity = 0;
//					if(haUserDto.getReservationCapacityWeb() != null) {
//						reservationCapacity = haUserDto.getReservationCapacityWeb();
//					}else if(haUserDto.getReservationCapacity() != null) {
//						reservationCapacity = haUserDto.getReservationCapacity();
//					}
//					if (haUserDto.isNotImpossibleReserveDay() && reservationCapacity > 0) {
//						attendanceStaff++;
//					}
				}

				int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
				int resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
				int attendanceStaff = 0;	// 出勤スタッフ数

				for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

					allStaffCapacity = 0;
					resrvCapacity = 0;
					attendanceStaff = 0;
					for(HansokuUserDto haUserDto : hansokuUserList) {
						// 店員の予約不可チェック
						if (haUserDto.isNotImpossibleReserveDay()) {

							if ((haUserDto.getReservationCapacity() > 0 && haUserDto.getReservationCapacityWeb() == null)
									|| haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0) {
								lmStaff.add(haUserDto.getHaUserId());
							}

							if (this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
									companyCd, officeCd, haUserDto.getHaUserId(), reservationDate,
									rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
									haUserDto.getWorkdayList(), haUserDto.getBeforeDateWorkdayList(), haUserAttendanceEnable) &&
									this.haUserHolidayLogic.helpStaffCheck(haUserDto.getLstOtherHelpUser(),
											rsvTimeTbl.getStartTime(), rsvTimeTbl.getEndTime(),
											haUserDto.isHelpUser(), haUserDto.getLstHelpUser(), reservationDate)) {

								Integer tmpCapacity = 0;
								if (haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0) {
									tmpCapacity = haUserDto.getReservationCapacityWeb();
								} else {
									tmpCapacity = haUserDto.getReservationCapacity();
								}
								if(null != tmpCapacity && 0 < tmpCapacity) {
									resrvCapacity += tmpCapacity;	// スタッフ 指名なし用
									//WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
									if (!(haUserDto.getReservationCapacityWeb() != null && haUserDto.getReservationCapacityWeb() > 0)) {
										tmpCapacity -= reservMarginValue;	// 予約マージン数を減算
									}
									if(1 > tmpCapacity) {
										tmpCapacity = 1;	// マージン減算で0以下の場合は1とする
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
				hansokuUserList.clear();
				hansokuUserList = null;

			}
		}

		int allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
		int resrvCapacity = 0;		// 担当者、指名なし 対応可能人数

		// 予約数カウント および 予約可否判定処理
		for(ReservationDto rsvDto : rsvDtoList) {

			// 予約スタッフ毎チェック処理
			Calendar calStaffStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffStartTime());
			Calendar calStaffEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getStaffEndTime());

			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {

				allStaffCapacity = rsvTimeTbl.getAllStaffCapacity();
				resrvCapacity = rsvTimeTbl.getResrvCapacity();

				if(null != hansokuUserDto) {
					// 指名されたスタッフの対応可能人数
					//指名された場合は全体の予約に対して対応可能人数でチェックするので、ここではWEB予約可能人数をセットしない
					resrvCapacity = hansokuUserDto.getReservationCapacity();
				} else {
					// 指名なしの対応可能人数
					if(resrvCapacity > notNominateCapacity && !(notNominateCapacity == 0 && autoStaffAssignFlg))
						resrvCapacity = notNominateCapacity;	// 全スタッフの対応人数が指名無し枠数以上の場合（未設定枠数が0かつ担当者自動振分オンの場合は未設定枠数を使用しない）

					// 受付可能数の基準が席数でなく出勤スタッフ数に指定されてる場合
					if (hmCommonLogic.isStandardValueNotNominateCapcityStaff(companyCd)) {
						allStaffCapacity = rsvTimeTbl.getAttendanceStaff();
					}
				}
				if(1 > resrvCapacity) {
					// 対応可能人数が1未満の場合は予約不可
					allStaffCapacity = 0;	// 全スタッフ対応可能人数合計値
					resrvCapacity = 0;		// 担当者、指名なし 対応可能人数
				} else {

					//WEB予約可能人数が設定されていない場合のみ予約マージン数を減算
					if (!(hansokuUserDto != null &&  hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0)) {
						resrvCapacity -= reservMarginValue;	// 予約マージン数を減算
					}

					if(1 > resrvCapacity) {
						resrvCapacity = 1;	// マージン減算で0以下の場合は1とする
					}
				}

				// 予約タイムリストのチェック
				Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
				Calendar calEnd = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getEndTime());

				//予約数と座席数のチェック
				//予約のリスト(rsvDtoList)は複数担当分のリストなので
				//メイン担当の予約だけチェックする（指名無しも）
				if (rsvDto.isMainReservationFlg()) {

					//予約時間
					Calendar calRsvStTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationStartTime());
					Calendar calRsvEdTime = GrDate.cnvTimestamp2Calendar(rsvDto.getReservationEndTime());

					//(予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
					//(判定開始時刻 = 予約開始時刻 OR
					//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
					//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
					//(判定終了時刻 = 予約終了時刻))
					//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
					if((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) &&
							(calStart.equals(calRsvStTime) ||
							(calStart.before(calRsvStTime) && calEnd.after(calRsvStTime)) ||
							(calStart.after(calRsvStTime) && calEnd.before(calRsvEdTime)) ||
							(calStart.after(calRsvStTime) && calStart.before(calRsvEdTime) && calEnd.after(calRsvEdTime)) ||
							(calEnd.equals(calRsvEdTime)))) {

						// 予約数加算
						rsvTimeTbl.addAllCount();

						//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
						if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) {

							if(0 < seatCount && seatCount <= rsvTimeTbl.getAllCount()) {
								// 座席数オーバー
								rsvTimeTbl.setReservStatusNgOverSeat();	// 店舗 座席数超過
							}
						}
					}
				}

				//(予約可能 OR 営業時間内に処理不可能 OR 指名スタッフ予約不可能時間帯) AND
				//(判定開始時刻 = 予約開始時刻 OR
				//(判定開始時刻 < 予約開始時刻 AND 判定終了時刻 > 予約開始時刻) OR
				//(判定開始時刻 > 予約開始時刻 AND 判定終了時刻 < 予約終了時刻) OR
				//(判定開始時刻 > 予約開始時刻 AND 判定開始時刻 < 予約終了時刻 AND 判定終了時刻 > 予約終了時刻) OR
				//(判定終了時刻 = 予約終了時刻))
				//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
				if((rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) &&
						(calStart.equals(calStaffStTime) ||
						(calStart.before(calStaffStTime) && calEnd.after(calStaffStTime)) ||
						(calStart.after(calStaffStTime) && calEnd.before(calStaffEdTime)) ||
						(calStart.after(calStaffStTime) && calStart.before(calStaffEdTime) && calEnd.after(calStaffEdTime)) ||
						(calEnd.equals(calStaffEdTime)))) {

					rsvTimeTbl.addAllStaffCount();	// 全スタッフ予約数加算

					if (rsvDto.getTantouId() == null || lmStaff.contains(rsvDto.getTantouId())) {
						rsvTimeTbl.addLmStaffCount();	// LiveMembers予約可能スタッフ予約数
					}

					if(null == hansokuUserDto) {
						if(null == rsvDto.getTantouId())
							rsvTimeTbl.addStaffCount();	// 担当スタッフ(指名なし)予約数加算
					} else if(hansokuUserDto.getHaUserId().equals(rsvDto.getTantouId())) {
						rsvTimeTbl.addStaffCount();	// 担当スタッフ予約数加算

						//WEB予約もしくはイーサロンの場合（WEB予約に分別せず全予約数で可否判断）
						if (rsvDto.isWebRegFlg() || hmCommonLogic.isCustomizeESALON(companyCd)) {
							rsvTimeTbl.addStaffCountWeb();	// 担当スタッフ予約数（WEB予約件数の確認用）加算
						}
					}

					//#4984 時間重複しているのにLMから予約が入ってきてしまう対応により条件に指名スタッフ予約不可能時間帯を追加
					if(rsvTimeTbl.isReservation() || rsvTimeTbl.isOverTime() || rsvTimeTbl.isTimeStaff()) {
						if(resrvCapacity <= rsvTimeTbl.getStaffCount()) {
							// 対応可能人数制限オーバー
							if(null == hansokuUserDto)
								rsvTimeTbl.setReservStatusNgOverLimit();	// スタッフ未定 予約数超過
							else
								rsvTimeTbl.setReservStatusNgOverLimit();	// 担当スタッフ 予約数超過

						} else if (hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0 && hansokuUserDto.getReservationCapacityWeb() <= rsvTimeTbl.getStaffCountWeb()) {
							//WEB予約可能人数を超えた
							rsvTimeTbl.setReservStatusNgOverLimit();	// 担当スタッフ WEB予約数超過

						} else if(allStaffCapacityCheck && allStaffCapacity <= rsvTimeTbl.getLmStaffCount()) {

							//WEB予約可能人数が設定されていれば、全スタッフの対応可能人数（マージ引いた分）を超えていても予約可
							if (!(hansokuUserDto != null && hansokuUserDto.getReservationCapacityWeb() != null && hansokuUserDto.getReservationCapacityWeb() > 0)) {
								// 指名なしを含む全予約数が全スタッフ対応可能人数を越えた
								rsvTimeTbl.setReservStatusNgOverLimitAll();	// 予約数超過
							}
						}
					}
				}
				if(calStart.after(calStaffEdTime)) {
					break;	// 次の予約チェックへ
				}
			}	// End of for 予約タイムリスト
		}	// End of for 予約毎のチェック

		//指名あり 予約が埋まっているのに予約が入った(#2183)
		//時間ごとに予約スタッフ数合計と対応可能人数合計のチェック
		if (allStaffCapacityCheck && hansokuUserDto != null ) {
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
				if (rsvTimeTbl.isReservation() && rsvTimeTbl.getAllStaffCapacity() <= rsvTimeTbl.getLmStaffCount()) {
					rsvTimeTbl.setReservStatusNgOverLimitAll();	// 予約数超過
				}
			}
		}

		// サービスに要する時間内の予約数チェック
		// 作業時間内に対応可能人数や座席数を超える時間帯が存在する場合は予約不可能とする
		Calendar workStart = null;
		for(int i=0; i < rsvTimeList.size(); i++) {
			ReservationTimeDto rsvTimeTbl = rsvTimeList.get(i);
			if(true != rsvTimeTbl.isReservation()) {
				// 予約不可能
				if(rsvTimeTbl.isReservationCheck()) {
					Calendar calStart = GrDate.cnvTimestamp2Calendar(rsvTimeTbl.getStartTime());
					// 予約NGとすべき開始時刻
					workStart = (Calendar)calStart.clone();
					if (totalWorkTime != null) {
						workStart.add(Calendar.HOUR_OF_DAY, -1 * totalWorkTime.get(Calendar.HOUR_OF_DAY));
						workStart.add(Calendar.MINUTE, -1 * totalWorkTime.get(Calendar.MINUTE));
						workStart.add(Calendar.SECOND, -1 * totalWorkTime.get(Calendar.SECOND));
					}
					for(int j = 0; j < i; j++) {
						ReservationTimeDto tmpTimeTable = rsvTimeList.get(j);
						if(tmpTimeTable.isReservation()) {
							Calendar tmpStart = GrDate.cnvTimestamp2Calendar(tmpTimeTable.getStartTime());
							if(workStart.before(tmpStart)) {
								tmpTimeTable.setReservStatus(rsvTimeTbl.getReservStatus());	// 同じ予約状態を設定する
							}
						}
					}
				}
			}
		}	// End of for

		// 作業時間を加味した勤務時間外を不可時間に戻す
		Calendar staffworkStCal = null;
		Calendar staffworkEdCal = null;
		int workTimeGap = 0;
		if (totalWorkTime != null) {
			workTimeGap = (totalWorkTime.get(Calendar.HOUR_OF_DAY) * 60 + totalWorkTime.get(Calendar.MINUTE)) * -1;
			if (workdayList != null) {
				for (HaUserHolidayTimeDto dto : workdayList) {
					if (dto.getHuhDay().equals(reservationDate)) {
						staffworkStCal = GrDate.cnvTimestamp2Calendar(GrDate.combineDateTime(reservationDate, dto.getHuhWorkStartTime(), "SECOND"));
						staffworkEdCal = GrDate.cnvTimestamp2Calendar(GrDate.combineDateTime(reservationDate, dto.getHuhWorkEndTime(), "SECOND"));
						break;
					}
				}
			}
		}

		if (staffworkStCal != null && staffworkEdCal != null) {
			staffworkEdCal.add(Calendar.MINUTE, workTimeGap);
			for (ReservationTimeDto rsvTime : rsvTimeList) {
				if (GrDate.calendarToTimestamp(staffworkEdCal).before(rsvTime.getStartTime())) {
					rsvTime.setReservStatusNotTimeStaff();
				} else if (hansokuUserDto != null) {
				//予約不可時間に既存予約が入っていた場合に再度チェックが必要なため。
					if (!this.haUserHolidayLogic.isNotImpossibleReserveTimeSpan(
							companyCd,
							officeCd,
							hansokuUserDto.getHaUserId(),
							reservationDate,
							rsvTime.getStartTime(), rsvTime.getEndTime(), workdayList, beforeDateWorkdayList, haUserAttendanceEnable)) {

						rsvTime.setReservStatusNotTimeStaff();
					}
				}
			}
		}

		//最終予約可能時間を超えている場合は予約不可
		if (null != tmLastReserveTime) {
			//最終予約可能時間
			int lastHHmm = Integer.parseInt(GrDate.timestampToStr(tmLastReserveTime, "HHmm"));
			for (ReservationTimeDto rsvTimeTbl : rsvTimeList) {
				//予約開始時間
				int startHHmm = Integer.parseInt(GrDate.timestampToStr(rsvTimeTbl.getStartTime(), "HHmm"));
				if (lastHHmm < startHHmm) {
					rsvTimeTbl.setReservStatusNgPassed();	// 予約不可
				}
			}
		}

		//5分単位で判定したのを単位時間にまとめる。
		List<ReservationTimeDto> rsvTimeList2 = new ArrayList<ReservationTimeDto>();
		ReservationTimeDto rsvTimeDto2 = null;
		for (ReservationTimeDto rsvTimeDto : rsvTimeList) {
			Calendar calSt = GrDate.cnvTimestamp2Calendar(rsvTimeDto.getStartTime());
			if (calSt.get(Calendar.MINUTE) % reservMinuteValue == 0) {
				rsvTimeDto2 = rsvTimeDto;
				rsvTimeDto2.setEndTime(GrDate.addMinuteTimestamp(rsvTimeDto2.getStartTime(), reservMinuteValue));
				rsvTimeList2.add(rsvTimeDto2);
			}
		}

		return rsvTimeList2;
	}

	/**
	 * 休業日/担当スタッフ 休日データを作成し返す
	 *
	 * @param reservationDate	予約年月日
	 * @param staff				担当スタッフ 休日
	 * @param addMinuteValue	予約開始時間を設定できる単位(分)
	 * @return List				予約タイムリスト
	 */
	protected List<ReservationTimeDto> getHolidayData(Timestamp reservationDate, boolean staff, int addMinuteValue) {

		List<ReservationTimeDto> rsvTimeList = new ArrayList<ReservationTimeDto>();
		Calendar startTime = (Calendar)this.calFastOpenTime.clone();
		// 営業開始時刻の調整(分を5分単位にまるめる)
		int stMm = startTime.get(Calendar.MINUTE);
		int diffMm = (stMm / addMinuteValue) * addMinuteValue;
		if(0 < (stMm % addMinuteValue)) {
			diffMm += addMinuteValue;
		}
		startTime.set(Calendar.MINUTE, diffMm);

		Calendar endTime = (Calendar)this.calLateCloseTime.clone();
		startTime.set(Calendar.SECOND, 0);
		endTime.set(Calendar.SECOND, 0);
		long diff = endTime.getTimeInMillis() - startTime.getTimeInMillis();
		diff = diff / 60000;	// 秒以下切捨て
		int cnt = (int)(diff / addMinuteValue);
		if(0 < (diff % addMinuteValue))
			cnt++;

		ReservationTimeDto timeTable = new ReservationTimeDto();
		timeTable.setDate(reservationDate);
		timeTable.setStartTime(new Timestamp(this.fastOpenTime.getTime()));
		timeTable.setEndTime(new Timestamp(this.lateCloseTime.getTime()));
		if(staff)
			timeTable.setReservStatusNgHolidayStaff();	// 担当スタッフ 休日
		else
			timeTable.setReservStatusNgHoliday();		// 休業日
		timeTable.setRowHeight(cnt);
		rsvTimeList.add(timeTable);
		return rsvTimeList;
	}

	/**
	 * 予約変更履歴
	 *
	 * @param operationKbn 1:新規、3：削除
	 * @param rDto 予約
	 * @param goodsTantouReservationDetailsDtoItems サービス
	 * @param selectedSalesCourseTicketsDetailsDtoItems コースチケット
	 * @param kokyakuDto 顧客
	 */
	protected void insertReservationChangeLog(int operationKbn,
			ReservationDto rDto,
			List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems,
			List<SalesCourseTicketsDetailsDto> selectedSalesCourseTicketsDetailsDtoItems,
			KokyakuDto kokyakuDto) {

		//予約変更履歴カスタマイズ判定
		if (!this.hmCommonLogic.isCustomizeReservationChangeLog(rDto.getCompanyCd())) {
			return;
		}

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

//	/**
//	 * 担当者がユーザIDに一致する予約をカウント
//	 * @author kakuta
//	 *
//	 * @param haUserId
//	 * @param rsvDtoList
//	 * @return
//	 */
//	private int getMatchTantouIdCount(String haUserId, List<ReservationDto> rsvDtoList) {
//		if (haUserId == null || rsvDtoList == null) return 0;
//		int cnt=0;
//		for (ReservationDto rsvDto : rsvDtoList) {
//			if (haUserId.equals(rsvDto.getTantouId())) cnt++;
//		}
//		return cnt;
//	}

	/**
	 * Retrieval of unused monthly membership fee goods tickets owned by a customer
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> getSalesMonthlyMembershipFeePaymentsDtoListByKaiinNo(Integer companyCd, String kaiinNo, int psmAvailableReserveTerm) {

		return salesMonthlyMembershipFeePaymentDao.selectByKaiinNoNotUse(companyCd, kaiinNo, psmAvailableReserveTerm);
	}

	/**
	 * Get Unused monthly membership fee goods Ticket Details
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @param registKbn
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoList(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo, Integer smmfpNo,String registKbn) {

		return salesMonthlyMembershipFeeTicketsDao.selectBySalesMonthlyMembershipFeeTicketsNoNotUse(companyCd, officeCd, termId, smmfgNo, smmfpNo, registKbn);
	}

	/**
	 * Get Selected Ticket Details
	 * @param rsvMonthlyMembershipFeeGoodsItems Product list by monthly membership ticket
	 * @param salesMonthlyMembershipFeeGoodsDtoItems SOLD monthly membership TICKETS
	 * @param salesMonthlyMembershipFeeGoodsDetailsDtoItemsList  Details of monthly membership fee goods tickets sold
	 * @return Sold monthly membership ticket detail list selected on the service selection screen
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketList(
			List<RsvGoodsGroupDto> rsvMonthlyMembershipFeePaymentItems,
			List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentDtoItems,
			ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>> salesMonthlyMembershipFeeTicketsDtoItemsList) {

		List<SalesMonthlyMembershipFeeTicketsDto> selectedSalesMonthlyMembershipFeeTicketsDtoItems = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();

		Integer sctdCnt = 0;
		boolean selectMonthlyMembershipFeePayment = false;
		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMonthlyMembershipFeePaymentItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for (RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if (null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					selectMonthlyMembershipFeePayment = false;
					for (SalesMonthlyMembershipFeePaymentDto smmfpDto : salesMonthlyMembershipFeePaymentDtoItems) {
						if (rsvGdsGroupDto.getCompanyCd().equals(smmfpDto.getCompanyCd())
								&& rsvGdsGroupDto.getGoodsGroup().equals(smmfpDto.getGoodsGroup())) {
							for (int i = 0; i < salesMonthlyMembershipFeeTicketsDtoItemsList.size(); i++) {
								List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems = salesMonthlyMembershipFeeTicketsDtoItemsList
										.get(i);
								if (0 >= salesMonthlyMembershipFeeTicketsDtoItemsList.size())
									continue;

								for (SalesMonthlyMembershipFeeTicketsDto smmftDto : salesMonthlyMembershipFeeTicketsDtoItems) {
									if (smmfpDto.getCompanyCd().equals(smmftDto.getCompanyCd())
											&& smmfpDto.getOfficeCd().equals(smmftDto.getOfficeCd())
											&& smmfpDto.getTermId().equals(smmftDto.getTermId())
											&& smmfpDto.getSmmfgNo().equals(smmftDto.getSmmfgNo())
											&& smmfpDto.getSmmfpNo().equals(smmftDto.getSmmfpNo())
											&& smmfpDto.getGoodsId().equals(rsvGdsDto.getGoodsId())
											&& smmftDto.getSmmftNo().equals(rsvGdsDto.getSalesCourseTicketsNo())
											&& smmfpDto.getRegistKbn().equals(smmftDto.getRegistKbn())
											&& rsvGdsDto.getSalesRoundId().equals(smmftDto.getRoundNo())

											&& rsvGdsDto.getGoodsName() != null
											&& rsvGdsDto.getGoodsName().equals(smmftDto.getSmmfgName())) {
										if (sctdCnt.equals(0)) {
											// インスタンス生成
											selectedSalesMonthlyMembershipFeeTicketsDtoItems = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
										}
										// セッションに格納
										selectedSalesMonthlyMembershipFeeTicketsDtoItems.add(smmftDto);
										sctdCnt = sctdCnt + 1;
										selectMonthlyMembershipFeePayment = true;
									}
								}
								if (selectMonthlyMembershipFeePayment) {
									break;
								}
							}
						}
					}
				}
			}
		}
		return selectedSalesMonthlyMembershipFeeTicketsDtoItems;
	}

	/**
	 * 予約詳細（コースチケット）を取得する
	 * @param reservationDto
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getReservationMonthlyMembershipFeeTickets(ReservationDto reservationDto) {
		List<SalesMonthlyMembershipFeeTicketsDto> lstMonthlyMembershipFeeTicket =
				salesMonthlyMembershipFeeTicketsDao.selectBySalesReservationCd(
					reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
		return lstMonthlyMembershipFeeTicket;
	}
}
