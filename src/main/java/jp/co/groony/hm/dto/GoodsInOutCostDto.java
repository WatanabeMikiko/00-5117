package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="goods_in_out_cost")
public class GoodsInOutCostDto {

	private Integer companyCd;
	private Integer officeCd;
	private String termId;
	private Integer goodsInOutNo;
	private Integer goodsCostNo;
	private String goodsId;
	private Integer goodsInCnt;
	private Integer goodsOutCnt;
	private Double goodsCost;
	private Integer stockNo;
	private String regUser;
	private Timestamp regDate;
	private String updUser;
	private Timestamp updDate;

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

	@Column("goods_in_out_no")
	public Integer getGoodsInOutNo() {
		return goodsInOutNo;
	}

	public void setGoodsInOutNo(Integer goodsInOutNo) {
		this.goodsInOutNo = goodsInOutNo;
	}

	@Column("goods_cost_no")
	public Integer getGoodsCostNo() {
		return goodsCostNo;
	}

	public void setGoodsCostNo(Integer goodsCostNo) {
		this.goodsCostNo = goodsCostNo;
	}

	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	@Column("goods_in_cnt")
	public Integer getGoodsInCnt() {
		return goodsInCnt;
	}

	public void setGoodsInCnt(Integer goodsInCnt) {
		this.goodsInCnt = goodsInCnt;
	}

	@Column("goods_out_cnt")
	public Integer getGoodsOutCnt() {
		return goodsOutCnt;
	}

	public void setGoodsOutCnt(Integer goodsOutCnt) {
		this.goodsOutCnt = goodsOutCnt;
	}

	@Column("goods_cost")
	public Double getGoodsCost() {
		return goodsCost;
	}

	public void setGoodsCost(Double goodsCost) {
		this.goodsCost = goodsCost;
	}

	@Column("stock_no")
	public Integer getStockNo() {
		return stockNo;
	}

	public void setStockNo(Integer stockNo) {
		this.stockNo = stockNo;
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

}
