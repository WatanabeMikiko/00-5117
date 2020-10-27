/**
 * 
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.takahashi
 *
 */
@Bean(table="p_discount_ticket_tmp")
public class PDiscountTicketTmpDto {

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
	private Integer salSaveNo;
	/**
	 * 
	 */
	private Integer salesDetailsNo;
	/**
	 * 
	 */
	private Integer discountTicketId;
	/**
	 * 
	 */
	private String discountTicketTitle;
	/**
	 * 
	 */
	private String discountTicketSyu;
	/**
	 * 
	 */
	private Integer discountTicketNo;
	/**
	 * 
	 */
	private String discountTicketKbn;
	/**
	 * 
	 */
	private Integer discountTicketPrice;
	/**
	 * 
	 */
	private Integer discountTicketPercent;
	/**
	 * 
	 */
	private Integer discountTicketAll;
	/**
	 * 
	 */
	private Timestamp discountTicketUseDate;
	/**
	 * 
	 */
	private Integer dispOrder;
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
	private Integer otherGoodsNo;
	/**
	 * 
	 */
	private Integer kumikyakuSalesId;
	/**
	 * 
	 */
	private Boolean deleteFlg;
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
	private Timestamp updDate;
	/**
	 * 
	 */
	private Timestamp syncKeyDate;
	/**
	 * 
	 */
	private String syncKbn;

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
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo セットする salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}

	/**
	 * @return discountTicketId
	 */
	@Column("discount_ticket_id")
	public Integer getDiscountTicketId() {
		return discountTicketId;
	}

	/**
	 * @param discountTicketId セットする discountTicketId
	 */
	public void setDiscountTicketId(Integer discountTicketId) {
		this.discountTicketId = discountTicketId;
	}

	/**
	 * @return discountTicketTitle
	 */
	@Column("discount_ticket_title")
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}

	/**
	 * @param discountTicketTitle セットする discountTicketTitle
	 */
	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}

	/**
	 * @return discountTicketSyu
	 */
	@Column("discount_ticket_syu")
	public String getDiscountTicketSyu() {
		return discountTicketSyu;
	}

	/**
	 * @param discountTicketSyu セットする discountTicketSyu
	 */
	public void setDiscountTicketSyu(String discountTicketSyu) {
		this.discountTicketSyu = discountTicketSyu;
	}

	/**
	 * @return discountTicketNo
	 */
	@Column("discount_ticket_no")
	public Integer getDiscountTicketNo() {
		return discountTicketNo;
	}

	/**
	 * @param discountTicketNo セットする discountTicketNo
	 */
	public void setDiscountTicketNo(Integer discountTicketNo) {
		this.discountTicketNo = discountTicketNo;
	}

	/**
	 * @return discountTicketKbn
	 */
	@Column("discount_ticket_kbn")
	public String getDiscountTicketKbn() {
		return discountTicketKbn;
	}

	/**
	 * @param discountTicketKbn セットする discountTicketKbn
	 */
	public void setDiscountTicketKbn(String discountTicketKbn) {
		this.discountTicketKbn = discountTicketKbn;
	}

	/**
	 * @return discountTicketPrice
	 */
	@Column("discount_ticket_price")
	public Integer getDiscountTicketPrice() {
		return discountTicketPrice;
	}

	/**
	 * @param discountTicketPrice セットする discountTicketPrice
	 */
	public void setDiscountTicketPrice(Integer discountTicketPrice) {
		this.discountTicketPrice = discountTicketPrice;
	}

	/**
	 * @return discountTicketPercent
	 */
	@Column("discount_ticket_percent")
	public Integer getDiscountTicketPercent() {
		return discountTicketPercent;
	}

	/**
	 * @param discountTicketPercent セットする discountTicketPercent
	 */
	public void setDiscountTicketPercent(Integer discountTicketPercent) {
		this.discountTicketPercent = discountTicketPercent;
	}

	/**
	 * @return discountTicketAll
	 */
	@Column("discount_ticket_all")
	public Integer getDiscountTicketAll() {
		return discountTicketAll;
	}

	/**
	 * @param discountTicketAll セットする discountTicketAll
	 */
	public void setDiscountTicketAll(Integer discountTicketAll) {
		this.discountTicketAll = discountTicketAll;
	}

	/**
	 * @return discountTicketUseDate
	 */
	@Column("discount_ticket_use_date")
	public Timestamp getDiscountTicketUseDate() {
		return discountTicketUseDate;
	}

	/**
	 * @param discountTicketUseDate セットする discountTicketUseDate
	 */
	public void setDiscountTicketUseDate(Timestamp discountTicketUseDate) {
		this.discountTicketUseDate = discountTicketUseDate;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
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
	 * @return otherGoodsNo
	 */
	@Column("other_goods_no")
	public Integer getOtherGoodsNo() {
		return otherGoodsNo;
	}

	/**
	 * @param otherGoodsNo セットする otherGoodsNo
	 */
	public void setOtherGoodsNo(Integer otherGoodsNo) {
		this.otherGoodsNo = otherGoodsNo;
	}

	/**
	 * @return kumikyakuSalesId
	 */
	@Column("kumikyaku_sales_id")
	public Integer getKumikyakuSalesId() {
		return kumikyakuSalesId;
	}

	/**
	 * @param kumikyakuSalesId セットする kumikyakuSalesId
	 */
	public void setKumikyakuSalesId(Integer kumikyakuSalesId) {
		this.kumikyakuSalesId = kumikyakuSalesId;
	}

	/**
	 * @return deleteFlg
	 */
	@Column("delete_flg")
	public Boolean getDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg セットする deleteFlg
	 */
	public void setDeleteFlg(Boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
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
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

}
