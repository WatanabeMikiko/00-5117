package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Calendar;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * キャンセル待ち予約DTO
 * @author t.kitagawa
 */
@Bean(table="waiting_cancel_reservation")
public class WaitingCancelReservationDto implements Serializable, Comparable<WaitingCancelReservationDto> {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8689056963616428059L;

	/*-------------------------------------------------------*/
	/*-	ＤＢ項目											-*/
	/*-------------------------------------------------------*/

	/**
	 * キャンセル待ち予約番号
	 */
	private Long wReservationCd;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ＩＤ
	 */
	private String termId;

	/**
	 * 会員番号
	 */
	private String kaiinNo;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品ＩＤ
	 */
	private String goodsId;

	/**
	 * 販売済みコースチケット番号
	 */
	private Integer salesCourseTicketsNo;

	/**
	 * 回目
	 */
	private Integer salesRoundNo;

	/**
	 * サービスの略称
	 */
	private String abbreviateName;

	/**
	 * 予約希望曜日(0:なし、1:日、2:月、3:火、4:水、5:木、6:金、7:土)
	 */
	private Integer requestWeekDay;

	/**
	 * 予約希望時間帯区分(0:なし、1:～午前、2:12時～15時、3:15時～18時、4:18時～)
	 */
	private Integer requestTimeKbn;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * 予約完了フラグ
	 */
	private Boolean completeFlag;

	/**
	 * キャンセルフラグ
	 */
	private Boolean cancelFlag;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp updDate;

	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlag;

	/*-------------------------------------------------------*/
	/*-	画面表示項目										-*/
	/*-------------------------------------------------------*/

	/**
	 * 順番
	 */
	private Integer seqNo;

	/**
	 * 順番（画面表示用）
	 */
	private String seqNoDisp;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 予約希望曜日（画面表示用）
	 */
	private String requestWeekDayDisp;

	/**
	 * 予約希望時間帯区分（画面表示用）
	 */
	private String requestTimeKbnDisp;

	/**
	 * 施術時間（画面表示用）
	 */
	private String workingHoursDisp;

	/**
	 * 施術時間（分換算）
	 */
	private Integer workingMins;

	/*-------------------------------------------------------*/
	/*-	データ保持項目										-*/
	/*-------------------------------------------------------*/

	/**
	 * 顧客名（姓）
	 */
	private String kyaNameSei;

	/**
	 * 顧客名（名）
	 */
	private String kyaNameMei;

	/**
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 電話番号
	 */
	private String kyaTel;

	/*-------------------------------------------------------*/
	/*-	getter/setter										-*/
	/*-------------------------------------------------------*/

	/**
	 * @return wReservationCd
	 */
	@Column("w_reservation_cd")
	public Long getwReservationCd() {
		return wReservationCd;
	}

	/**
	 * @param wReservationCd セットする wReservationCd
	 */
	public void setwReservationCd(Long wReservationCd) {
		this.wReservationCd = wReservationCd;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return salesCourseTicketsNo
	 */
	@Column("sales_course_tickets_no")
	public Integer getSalesCourseTicketsNo() {
		return salesCourseTicketsNo;
	}

	/**
	 * @param salesCourseTicketsNo セットする salesCourseTicketsNo
	 */
	public void setSalesCourseTicketsNo(Integer salesCourseTicketsNo) {
		this.salesCourseTicketsNo = salesCourseTicketsNo;
	}

	/**
	 * @return salesRoundNo
	 */
	@Column("sales_round_no")
	public Integer getSalesRoundNo() {
		return salesRoundNo;
	}

	/**
	 * @param salesRoundNo セットする salesRoundNo
	 */
	public void setSalesRoundNo(Integer salesRoundNo) {
		this.salesRoundNo = salesRoundNo;
	}

	/**
	 * @return abbreviateName
	 */
	@Column("abbreviate_name")
	public String getAbbreviateName() {
		return abbreviateName;
	}

	/**
	 * @param abbreviateName セットする abbreviateName
	 */
	public void setAbbreviateName(String abbreviateName) {
		this.abbreviateName = abbreviateName;
	}

	/**
	 * @return requestWeekDay
	 */
	@Column("request_week_day")
	public Integer getRequestWeekDay() {
		return requestWeekDay;
	}

	/**
	 * @param requestWeekDay セットする requestWeekDay
	 */
	public void setRequestWeekDay(Integer requestWeekDay) {
		this.requestWeekDay = requestWeekDay;
		switch (requestWeekDay) {
			case 0 : setRequestWeekDayDisp("なし");   break;
			case 1 : setRequestWeekDayDisp("日曜日"); break;
			case 2 : setRequestWeekDayDisp("月曜日"); break;
			case 3 : setRequestWeekDayDisp("火曜日"); break;
			case 4 : setRequestWeekDayDisp("水曜日"); break;
			case 5 : setRequestWeekDayDisp("木曜日"); break;
			case 6 : setRequestWeekDayDisp("金曜日"); break;
			case 7 : setRequestWeekDayDisp("土曜日"); break;
		}
	}

	/**
	 * @return requestTimeKbn
	 */
	@Column("request_time_kbn")
	public Integer getRequestTimeKbn() {
		return requestTimeKbn;
	}

	/**
	 * @param requestTimeKbn セットする requestTimeKbn
	 */
	public void setRequestTimeKbn(Integer requestTimeKbn) {
		this.requestTimeKbn = requestTimeKbn;
		switch (requestTimeKbn) {
			case 0 : setRequestTimeKbnDisp("なし");       break;
			case 1 : setRequestTimeKbnDisp("～午前");     break;
			case 2 : setRequestTimeKbnDisp("12時～15時"); break;
			case 3 : setRequestTimeKbnDisp("15時～18時"); break;
			case 4 : setRequestTimeKbnDisp("18時～");     break;
		}
	}

	/**
	 * @return workingHours
	 */
	@Column("working_hours")
	public Timestamp getWorkingHours() {
		return workingHours;
	}

	/**
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Timestamp workingHours) {
		this.workingHours = workingHours;
		if (workingHours != null) {
			Calendar cal = Calendar.getInstance();
			cal.setTimeInMillis(workingHours.getTime());
			setWorkingMins(cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE));
			setWorkingHoursDisp(String.format("%d分", getWorkingMins()));
		}
	}

	/**
	 * @return completeFlag
	 */
	public Boolean getCompleteFlag() {
		return completeFlag;
	}

	/**
	 * @param completeFlag セットする completeFlag
	 */
	public void setCompleteFlag(Boolean completeFlag) {
		this.completeFlag = completeFlag;
	}

	/**
	 * @return cancelFlag
	 */
	@Column("cancel_flag")
	public Boolean getCancelFlag() {
		return cancelFlag;
	}

	/**
	 * @param cancelFlag セットする cancelFlag
	 */
	public void setCancelFlag(Boolean cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public Boolean getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag セットする deleteFlag
	 */
	public void setDeleteFlag(Boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	/**
	 * @return seqNo
	 */
	public Integer getSeqNo() {
		return seqNo;
	}

	/**
	 * @param seqNo セットする seqNo
	 */
	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
		setSeqNoDisp(convertSeqNoForDisp(seqNo));
	}

	/**
	 * @return seqNoDisp
	 */
	public String getSeqNoDisp() {
		return seqNoDisp;
	}

	/**
	 * @param seqNoDisp セットする seqNoDisp
	 */
	public void setSeqNoDisp(String seqNoDisp) {
		this.seqNoDisp = seqNoDisp;
	}

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return requestWeekDayDisp
	 */
	public String getRequestWeekDayDisp() {
		return requestWeekDayDisp;
	}

	/**
	 * @param requestWeekDayDisp セットする requestWeekDayDisp
	 */
	public void setRequestWeekDayDisp(String requestWeekDayDisp) {
		this.requestWeekDayDisp = requestWeekDayDisp;
	}

	/**
	 * @return requestTimeKbnDisp
	 */
	public String getRequestTimeKbnDisp() {
		return requestTimeKbnDisp;
	}

	/**
	 * @param requestTimeKbnDisp セットする requestTimeKbnDisp
	 */
	public void setRequestTimeKbnDisp(String requestTimeKbnDisp) {
		this.requestTimeKbnDisp = requestTimeKbnDisp;
	}

	/**
	 * @return workingHoursDisp
	 */
	public String getWorkingHoursDisp() {
		return workingHoursDisp;
	}

	/**
	 * @param workingHoursDisp セットする workingHoursDisp
	 */
	public void setWorkingHoursDisp(String workingHoursDisp) {
		this.workingHoursDisp = workingHoursDisp;
	}

	/**
	 * @return workingMins
	 */
	public Integer getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
	}

	/*-------------------------------------------------------*/
	/*-	その他メソッド										-*/
	/*-------------------------------------------------------*/

	/**
	 * @return kyaNameSei
	 */
	public String getKyaNameSei() {
		return kyaNameSei;
	}

	/**
	 * @param kyaNameSei セットする kyaNameSei
	 */
	public void setKyaNameSei(String kyaNameSei) {
		this.kyaNameSei = kyaNameSei;
	}

	/**
	 * @return kyaNameMei
	 */
	public String getKyaNameMei() {
		return kyaNameMei;
	}

	/**
	 * @param kyaNameMei セットする kyaNameMei
	 */
	public void setKyaNameMei(String kyaNameMei) {
		this.kyaNameMei = kyaNameMei;
	}

	/**
	 * @return kyaSex
	 */
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex セットする kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return kyaTel
	 */
	public String getKyaTel() {
		return kyaTel;
	}

	/**
	 * @param kyaTel セットする kyaTel
	 */
	public void setKyaTel(String kyaTel) {
		this.kyaTel = kyaTel;
	}

	/**
	 * ソート時の順序比較用メソッド
	 */
	public int compareTo(WaitingCancelReservationDto o) {
		if (!this.getRegDate().equals(o.getRegDate())) return this.getRegDate().compareTo(o.getRegDate());
		return this.getwReservationCd().compareTo(o.getwReservationCd());
	}

	/**
	 * 画面に表示する順番を半角数字から全角数字に変換する
	 * @param seqNo 順番（半角）
	 * @return 順番（全角）
	 */
	private String convertSeqNoForDisp(Integer seqNo) {
		char[] seqNoArray = seqNo.toString().toCharArray();
		StringBuilder result = new StringBuilder();
		for (char c : seqNoArray) {
			switch (c) {
				case '0' : result.append("０");break;
				case '1' : result.append("１");break;
				case '2' : result.append("２");break;
				case '3' : result.append("３");break;
				case '4' : result.append("４");break;
				case '5' : result.append("５");break;
				case '6' : result.append("６");break;
				case '7' : result.append("７");break;
				case '8' : result.append("８");break;
				case '9' : result.append("９");break;
			}
		}
		return result.toString();
	}
}
