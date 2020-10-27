/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 予約変更履歴（明細）
 *
 * @author h.ikemoto
 *
 */
@Bean(table="reservation_details_change_log")
public class ReservationDetailsChangeLogDto {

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
	private Long reservationDetailsCd;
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
	private Integer reservationGoodsPrice;
	/**
	 *
	 */
	private Boolean reservationPriceInputFlg;
	/**
	 *
	 */
	private Integer reservationOtherGoodsNo;
	/**
	 *
	 */
	private Integer reservationGoodsAmount;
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
	 * @return reservationDetailsCd
	 */
	@Column("reservation_details_cd")
	public Long getReservationDetailsCd() {
		return reservationDetailsCd;
	}

	/**
	 * @param reservationDetailsCd セットする reservationDetailsCd
	 */
	public void setReservationDetailsCd(Long reservationDetailsCd) {
		this.reservationDetailsCd = reservationDetailsCd;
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
	 * @return reservationGoodsPrice
	 */
	@Column("reservation_goods_price")
	public Integer getReservationGoodsPrice() {
		return reservationGoodsPrice;
	}

	/**
	 * @param reservationGoodsPrice セットする reservationGoodsPrice
	 */
	public void setReservationGoodsPrice(Integer reservationGoodsPrice) {
		this.reservationGoodsPrice = reservationGoodsPrice;
	}

	/**
	 * @return reservationPriceInputFlg
	 */
	@Column("reservation_price_input_flg")
	public Boolean getReservationPriceInputFlg() {
		return reservationPriceInputFlg;
	}

	/**
	 * @param reservationPriceInputFlg セットする reservationPriceInputFlg
	 */
	public void setReservationPriceInputFlg(Boolean reservationPriceInputFlg) {
		this.reservationPriceInputFlg = reservationPriceInputFlg;
	}

	/**
	 * @return reservationOtherGoodsNo
	 */
	@Column("reservation_other_goods_no")
	public Integer getReservationOtherGoodsNo() {
		return reservationOtherGoodsNo;
	}

	/**
	 * @param reservationOtherGoodsNo セットする reservationOtherGoodsNo
	 */
	public void setReservationOtherGoodsNo(Integer reservationOtherGoodsNo) {
		this.reservationOtherGoodsNo = reservationOtherGoodsNo;
	}

	/**
	 * @return reservationGoodsAmount
	 */
	@Column("reservation_goods_amount")
	public Integer getReservationGoodsAmount() {
		return reservationGoodsAmount;
	}

	/**
	 * @param reservationGoodsAmount セットする reservationGoodsAmount
	 */
	public void setReservationGoodsAmount(Integer reservationGoodsAmount) {
		this.reservationGoodsAmount = reservationGoodsAmount;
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
