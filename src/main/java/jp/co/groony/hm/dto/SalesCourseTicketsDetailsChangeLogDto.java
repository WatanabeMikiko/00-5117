/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 予約変更履歴（販売済コースチケット明細）
 *
 * @author h.ikemoto
 *
 */
@Bean(table="sales_course_tickets_details_change_log")
public class SalesCourseTicketsDetailsChangeLogDto {

	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String termId;
	/**
	 *
	 */
	private Long reservationCd;
	/**
	 *
	 */
	private Integer salesCourseTicketsNo;
	/**
	 *
	 */
	private Integer salesRoundNo;
	/**
	 *
	 */
	private Integer reservationChangeLogNo;
	/**
	 *
	 */
	private String goodsId;
	/**
	 *
	 */
	private String goodsName;
	/**
	 *
	 */
	private String ctdName;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 *
	 */
	private String operationTermId;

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
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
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
	 * @return reservationChangeLogNo
	 */
	@Column("reservation_change_log_no")
	public Integer getReservationChangeLogNo() {
		return reservationChangeLogNo;
	}

	/**
	 * @param reservationChangeLogNo セットする reservationChangeLogNo
	 */
	public void setReservationChangeLogNo(Integer reservationChangeLogNo) {
		this.reservationChangeLogNo = reservationChangeLogNo;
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
	 * @return goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return ctdName
	 */
	@Column("ctd_name")
	public String getCtdName() {
		return ctdName;
	}

	/**
	 * @param ctdName セットする ctdName
	 */
	public void setCtdName(String ctdName) {
		this.ctdName = ctdName;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return operationTermId
	 */
	public String getOperationTermId() {
		return operationTermId;
	}

	/**
	 * @param operationTermId セットする operationTermId
	 */
	public void setOperationTermId(String operationTermId) {
		this.operationTermId = operationTermId;
	}

}
