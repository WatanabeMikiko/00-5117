package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 入出庫原価DTO
 * @author kakuta
 *
 */
@Bean(table="goods_in_out_cost")
public class GoodsInOutCostDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7315951566895769204L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 入出庫NO
	 */
	private Integer goodsInOutNo;

	/**
	 * 入出庫原価NO
	 */
	private Integer goodsCostNo;

	/**
	 * 商品ID
	 */
	private String goodsId;

	/**
	 * 入庫数
	 */
	private Integer goodsInCnt;

	/**
	 * 出庫数
	 */
	private Integer goodsOutCnt;

	/**
	 * 商品原価
	 */
	private Double goodsCost;

	/**
	 * 在庫NO
	 */
	private Integer stockNo;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日時
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日時
	 */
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
