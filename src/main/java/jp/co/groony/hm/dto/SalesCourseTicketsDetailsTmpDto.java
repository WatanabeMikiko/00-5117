/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販売済コースチケット明細(会計前保存用)
 * @author y.tamura
 *
 */
@Bean(table="sales_course_tickets_details_tmp")
public class SalesCourseTicketsDetailsTmpDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1874996682859264368L;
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
	private Integer salesCourseTicketsNo;
	/**
	 *
	 */
	private Integer salesRoundNo;
	/**
	 * 売上一時保存No
	 */
	private Integer salSaveNo;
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
	private Integer reserveOfficeCd;
	/**
	 *
	 */
	private String reserveTermId;
	/**
	 *
	 */
	private Long reservationCd;

	/**
	 * 削除フラグ
	 */
	private boolean salDeleteFlg;

	/**
	 * 予約・会計判定Flg(1:予約・2:会計)
	 */
	private Integer salResSalesFlg;

//以下、DB以外の項目

	/**
	 * コース名（商品名）
	 */
	private String goodsName;

	/**
	 * 利用店舗名
	 */
	private String usedOfficeName;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品略称
	 */
	private String abbreviateGoodsName;

	/**
	 * クローン
	 */
	public SalesCourseTicketsDetailsTmpDto clone() {

		SalesCourseTicketsDetailsTmpDto cloneDto = new SalesCourseTicketsDetailsTmpDto();

		cloneDto.companyCd = this.companyCd;
    	cloneDto.officeCd = this.officeCd;
    	cloneDto.termId = this.termId;
    	cloneDto.salesCourseTicketsNo = this.salesCourseTicketsNo;
    	cloneDto.salesRoundNo = this.salesRoundNo;
    	cloneDto.salSaveNo = this.salSaveNo;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;
    	cloneDto.reserveOfficeCd = this.reserveOfficeCd;
    	cloneDto.reserveTermId = this.reserveTermId;
    	cloneDto.reservationCd = this.reservationCd;
    	cloneDto.goodsName = this.goodsName;
    	cloneDto.usedOfficeName = this.usedOfficeName;
    	cloneDto.goodsGroup = this.goodsGroup;
    	cloneDto.abbreviateGoodsName = this.abbreviateGoodsName;
    	cloneDto.salDeleteFlg = this.salDeleteFlg;

		return cloneDto;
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
	 * @return salSaveNo
	 */
	@Column("sal_save_no")
	public Integer getSalSaveNo() {
		return salSaveNo;
	}

	/**
	 * @param salSaveNo セットする salSaveNo
	 */
	public void setSalSaveNo(Integer salSaveNo) {
		this.salSaveNo = salSaveNo;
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return reserveOfficeCd
	 */
	@Column("reserve_office_cd")
	public Integer getReserveOfficeCd() {
		return reserveOfficeCd;
	}

	/**
	 * @param reserveOfficeCd セットする reserveOfficeCd
	 */
	public void setReserveOfficeCd(Integer reserveOfficeCd) {
		this.reserveOfficeCd = reserveOfficeCd;
	}

	/**
	 * @return reserveTermId
	 */
	@Column("reserve_term_id")
	public String getReserveTermId() {
		return reserveTermId;
	}

	/**
	 * @param reserveTermId セットする reserveTermId
	 */
	public void setReserveTermId(String reserveTermId) {
		this.reserveTermId = reserveTermId;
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
	 * @return salDeleteFlg
	 */
	@Column("sal_delete_flg")
	public boolean getSalDeleteFlg() {
		return salDeleteFlg;
	}

	/**
	 * @param salDeleteFlg セットする salDeleteFlg
	 */
	public void setSalDeleteFlg(boolean salDeleteFlg) {
		this.salDeleteFlg = salDeleteFlg;
	}

	/**
	 * @return salResSalesFlg
	 */
	@Column("sal_res_sales_flg")
	public Integer getSalResSalesFlg() {
		return salResSalesFlg;
	}

	/**
	 * @param salResSalesFlg セットする salResSalesFlg
	 */
	public void setSalResSalesFlg(Integer salResSalesFlg) {
		this.salResSalesFlg = salResSalesFlg;
	}

	/**
	 * @return usedOfficeName
	 */
	public String getUsedOfficeName() {
		return usedOfficeName;
	}

	/**
	 * @param usedOfficeName セットする usedOfficeName
	 */
	public void setUsedOfficeName(String usedOfficeName) {
		this.usedOfficeName = usedOfficeName;
	}

	/**
	 * @return goodsName
	 */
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
	 * @return goodsGroup
	 */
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
	 * @return abbreviateGoodsName
	 */
	public String getAbbreviateGoodsName() {
		return abbreviateGoodsName;
	}

	/**
	 * @param abbreviateGoodsName セットする abbreviateGoodsName
	 */
	public void setAbbreviateGoodsName(String abbreviateGoodsName) {
		this.abbreviateGoodsName = abbreviateGoodsName;
	}

}
