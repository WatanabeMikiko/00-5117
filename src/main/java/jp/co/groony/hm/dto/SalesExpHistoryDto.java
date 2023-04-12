/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;



/**
 * 売上 拡張DTO（施術履歴）
 * @author shirokawa
 *
 */
public class SalesExpHistoryDto extends SalesDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7511920423652550940L;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 売上営業日の年
	 */
	private Integer salOpenDateYear;

	/**
	 * 売上営業日の月
	 */
	private Integer salOpenDateMonth;

	/**
	 * 売上営業日の日
	 */
	private Integer salOpenDateDay;

	/**
	 * 売上明細
	 */
	private List<SalesDetailsDto> salesDetailsItems;

	/**
	 * 利用コースチケット
	 */
	private List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;

	/**
	 * 利用月会費
	 */
	private List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems;
	
	/**
	 * 予約の会社コード
	 */
	private Integer reservationCompanyCd;
	/**
	 * 予約のオフィスコード
	 */
	private Integer reservationOfficeCd;
	/**
	 * 予約の端末ID
	 */
	private String reservationTermId;
	/**
	 * 予約の予約コード
	 */
	private Long reservationReservationCd;
	/**
	 * 予約のカルテメモ
	 */
	private String reservationKarteMemo;
	/**
	 * 予約開始時刻（時）
	 */
	private Integer rsvStartTimeHour;
	/**
	 * 予約開始時刻（分）
	 */
	private Integer rsvStartTimeMinute;
	/**
	 * 予約終了時刻（時）
	 */
	private Integer rsvEndTimeHour;
	/**
	 * 予約終了時刻（分）
	 */
	private Integer rsvEndTimeMinute;
	/**
	 * メイン施術担当者名
	 */
	private String mainTherapistName;

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return salOpenDateYear
	 */
	public Integer getSalOpenDateYear() {
		return salOpenDateYear;
	}

	/**
	 * @param salOpenDateYear セットする salOpenDateYear
	 */
	public void setSalOpenDateYear(Integer salOpenDateYear) {
		this.salOpenDateYear = salOpenDateYear;
	}

	/**
	 * @return salOpenDateMonth
	 */
	public Integer getSalOpenDateMonth() {
		return salOpenDateMonth;
	}

	/**
	 * @param salOpenDateMonth セットする salOpenDateMonth
	 */
	public void setSalOpenDateMonth(Integer salOpenDateMonth) {
		this.salOpenDateMonth = salOpenDateMonth;
	}

	/**
	 * @return salOpenDateDay
	 */
	public Integer getSalOpenDateDay() {
		return salOpenDateDay;
	}

	/**
	 * @param salOpenDateDay セットする salOpenDateDay
	 */
	public void setSalOpenDateDay(Integer salOpenDateDay) {
		this.salOpenDateDay = salOpenDateDay;
	}

	/**
	 * @return salesDetailsItems
	 */
	public List<SalesDetailsDto> getSalesDetailsItems() {
		return salesDetailsItems;
	}

	/**
	 * @param salesDetailsItems セットする salesDetailsItems
	 */
	public void setSalesDetailsItems(List<SalesDetailsDto> salesDetailsItems) {
		this.salesDetailsItems = salesDetailsItems;
	}

	/**
	 * @return salesCourseTicketsDetailsDtoItems
	 */
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoItems() {
		return salesCourseTicketsDetailsDtoItems;
	}

	/**
	 * @param salesCourseTicketsDetailsDtoItems セットする salesCourseTicketsDetailsDtoItems
	 */
	public void setSalesCourseTicketsDetailsDtoItems(
			List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems) {
		this.salesCourseTicketsDetailsDtoItems = salesCourseTicketsDetailsDtoItems;
	}
	
	/**
	 * @return salesMonthlyMembershipFeeTicketsDtoItems
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> getSalesMonthlyMembershipFeeTicketsDtoItems() {
		return salesMonthlyMembershipFeeTicketsDtoItems;
	}

	/**
	 * @param salesMonthlyMembershipFeeTicketsDtoItems セットする salesMonthlyMembershipFeeTicketsDtoItems
	 */
	public void setSalesMonthlyMembershipFeeTicketsDtoItems(
			List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoItems) {
		this.salesMonthlyMembershipFeeTicketsDtoItems = salesMonthlyMembershipFeeTicketsDtoItems;
	}

	/**
	 * @return reservationCompanyCd
	 */
	public Integer getReservationCompanyCd() {
		return reservationCompanyCd;
	}

	/**
	 * @param reservationCompanyCd セットする reservationCompanyCd
	 */
	public void setReservationCompanyCd(Integer reservationCompanyCd) {
		this.reservationCompanyCd = reservationCompanyCd;
	}

	/**
	 * @return reservationOfficeCd
	 */
	public Integer getReservationOfficeCd() {
		return reservationOfficeCd;
	}

	/**
	 * @param reservationOfficeCd セットする reservationOfficeCd
	 */
	public void setReservationOfficeCd(Integer reservationOfficeCd) {
		this.reservationOfficeCd = reservationOfficeCd;
	}

	/**
	 * @return reservationTermId
	 */
	public String getReservationTermId() {
		return reservationTermId;
	}

	/**
	 * @param reservationTermId セットする reservationTermId
	 */
	public void setReservationTermId(String reservationTermId) {
		this.reservationTermId = reservationTermId;
	}

	/**
	 * @return reservationReservationCd
	 */
	public Long getReservationReservationCd() {
		return reservationReservationCd;
	}

	/**
	 * @param reservationReservationCd セットする reservationReservationCd
	 */
	public void setReservationReservationCd(Long reservationReservationCd) {
		this.reservationReservationCd = reservationReservationCd;
	}

	/**
	 * @return reservationKarteMemo
	 */
	public String getReservationKarteMemo() {
		return reservationKarteMemo;
	}

	/**
	 * @param reservationKarteMemo セットする reservationKarteMemo
	 */
	public void setReservationKarteMemo(String reservationKarteMemo) {
		this.reservationKarteMemo = reservationKarteMemo;
	}

	/**
	 * @return mainTherapistName
	 */
	public String getMainTherapistName() {
		return mainTherapistName;
	}

	/**
	 * @param mainTherapistName セットする mainTherapistName
	 */
	public void setMainTherapistName(String mainTherapistName) {
		this.mainTherapistName = mainTherapistName;
	}

	/**
	 * @return rsvStartTimeHour
	 */
	public Integer getRsvStartTimeHour() {
		return rsvStartTimeHour;
	}

	/**
	 * @param rsvStartTimeHour セットする rsvStartTimeHour
	 */
	public void setRsvStartTimeHour(Integer rsvStartTimeHour) {
		this.rsvStartTimeHour = rsvStartTimeHour;
	}

	/**
	 * @return rsvStartTimeMinute
	 */
	public Integer getRsvStartTimeMinute() {
		return rsvStartTimeMinute;
	}

	/**
	 * @param rsvStartTimeMinute セットする rsvStartTimeMinute
	 */
	public void setRsvStartTimeMinute(Integer rsvStartTimeMinute) {
		this.rsvStartTimeMinute = rsvStartTimeMinute;
	}

	/**
	 * @return rsvEndTimeHour
	 */
	public Integer getRsvEndTimeHour() {
		return rsvEndTimeHour;
	}

	/**
	 * @param rsvEndTimeHour セットする rsvEndTimeHour
	 */
	public void setRsvEndTimeHour(Integer rsvEndTimeHour) {
		this.rsvEndTimeHour = rsvEndTimeHour;
	}

	/**
	 * @return rsvEndTimeMinute
	 */
	public Integer getRsvEndTimeMinute() {
		return rsvEndTimeMinute;
	}

	/**
	 * @param rsvEndTimeMinute セットする rsvEndTimeMinute
	 */
	public void setRsvEndTimeMinute(Integer rsvEndTimeMinute) {
		this.rsvEndTimeMinute = rsvEndTimeMinute;
	}


}