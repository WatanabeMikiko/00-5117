package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="p_discount_ticket")
public class PDiscountTicketDto {

	private Integer companyCd;
	private Integer officeCd;
	private String termId;
	private Integer discountTicketId;
	private String discountTicketTitle;
	private String discountTicketSyu;
	private Integer discountTicketNo;
	private String discountTicketKbn;
	private Integer discountTicketPrice;
	private Integer discountTicketPercent;
	private Integer discountTicketAll;
	private Timestamp discountTicketUseDate;
	private Integer dispOrder;
	private String goodsId;
	private String goodsName;
	private Integer salesNo;
	private Integer salesDetailsNo;
	private Integer otherGoodsNo;
	private Integer kumikyakuSalesId;
	private String regUser;
	private Timestamp regDate;
	private String updUser;
	private Timestamp updDate;
	private Timestamp syncKeyDate;
	private String syncKbn;

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	public void setTermId(String termId) {
		this.termId = termId;
	}

	@Column("discount_ticket_id")
	public Integer getDiscountTicketId() {
		return discountTicketId;
	}

	public void setDiscountTicketId(Integer discountTicketId) {
		this.discountTicketId = discountTicketId;
	}

	@Column("discount_ticket_title")
	public String getDiscountTicketTitle() {
		return discountTicketTitle;
	}

	public void setDiscountTicketTitle(String discountTicketTitle) {
		this.discountTicketTitle = discountTicketTitle;
	}

	@Column("discount_ticket_syu")
	public String getDiscountTicketSyu() {
		return discountTicketSyu;
	}

	public void setDiscountTicketSyu(String discountTicketSyu) {
		this.discountTicketSyu = discountTicketSyu;
	}

	@Column("discount_ticket_no")
	public Integer getDiscountTicketNo() {
		return discountTicketNo;
	}

	public void setDiscountTicketNo(Integer discountTicketNo) {
		this.discountTicketNo = discountTicketNo;
	}

	@Column("discount_ticket_kbn")
	public String getDiscountTicketKbn() {
		return discountTicketKbn;
	}

	public void setDiscountTicketKbn(String discountTicketKbn) {
		this.discountTicketKbn = discountTicketKbn;
	}

	@Column("discount_ticket_price")
	public Integer getDiscountTicketPrice() {
		return discountTicketPrice;
	}

	public void setDiscountTicketPrice(Integer discountTicketPrice) {
		this.discountTicketPrice = discountTicketPrice;
	}

	@Column("discount_ticket_percent")
	public Integer getDiscountTicketPercent() {
		return discountTicketPercent;
	}

	public void setDiscountTicketPercent(Integer discountTicketPercent) {
		this.discountTicketPercent = discountTicketPercent;
	}

	@Column("discount_ticket_all")
	public Integer getDiscountTicketAll() {
		return discountTicketAll;
	}

	public void setDiscountTicketAll(Integer discountTicketAll) {
		this.discountTicketAll = discountTicketAll;
	}

	@Column("discount_ticket_use_date")
	public Timestamp getDiscountTicketUseDate() {
		return discountTicketUseDate;
	}

	public void setDiscountTicketUseDate(Timestamp discountTicketUseDate) {
		this.discountTicketUseDate = discountTicketUseDate;
	}

	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}

	@Column("other_goods_no")
	public Integer getOtherGoodsNo() {
		return otherGoodsNo;
	}

	public void setOtherGoodsNo(Integer otherGoodsNo) {
		this.otherGoodsNo = otherGoodsNo;
	}

	@Column("kumikyaku_sales_id")
	public Integer getKumikyakuSalesId() {
		return kumikyakuSalesId;
	}

	public void setKumikyakuSalesId(Integer kumikyakuSalesId) {
		this.kumikyakuSalesId = kumikyakuSalesId;
	}

	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
	}

}
