/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品入出庫DTO
 * @author shirokawa
 *
 */
@Bean(table="goods_in_out")
public class GoodsInOutDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1896454801670887652L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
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
	 * 入出庫区分（1:手動,2:会計時自動,3:棚卸調整）
	 */
	private String goodsInOutKbn;
	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String goodsId;
	/**
	 * 売上区分
	 */
	private String goodsSalesKbn;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	/**
	 * 入出庫日時
	 */
	private Timestamp goodsInOutDate;
	/**
	 * 入庫数
	 */
	private Integer goodsInCnt;
	/**
	 * 出庫数
	 */
	private Integer goodsOutCnt;
	/**
	 * 棚卸NO
	 */
	private Integer goodsStocktakingNo;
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
	private Timestamp timestamp;

	/**
	 * 入出庫事象
	 */
	private Integer goodsInOutOpe;

	/**
	 * 仕入先CD
	 */
	private Integer supplierCd;

	/**
	 * 注文商品原価
	 */
	private Double orderGoodsCost;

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
	 * @return goodsInOutNo
	 */
	@Column("goods_in_out_no")
	public Integer getGoodsInOutNo() {
		return goodsInOutNo;
	}

	/**
	 * @param goodsInOutNo セットする goodsInOutNo
	 */
	public void setGoodsInOutNo(Integer goodsInOutNo) {
		this.goodsInOutNo = goodsInOutNo;
	}

	/**
	 * @return goodsInOutKbn
	 */
	@Column("goods_in_out_kbn")
	public String getGoodsInOutKbn() {
		return goodsInOutKbn;
	}

	/**
	 * @param goodsInOutKbn セットする goodsInOutKbn
	 */
	public void setGoodsInOutKbn(String goodsInOutKbn) {
		this.goodsInOutKbn = goodsInOutKbn;
	}

	/**
	 * @return goodsInOutOpe
	 */
	@Column("goods_in_out_ope")
	public Integer getGoodsInOutOpe() {
		return goodsInOutOpe;
	}

	/**
	 * @param goodsInOutOpe セットする goodsInOutOpe
	 */
	public void setGoodsInOutOpe(Integer goodsInOutOpe) {
		this.goodsInOutOpe = goodsInOutOpe;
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
	 * @return goodsSalesKbn
	 */
	@Column("goods_sales_kbn")
	public String getGoodsSalesKbn() {
		return goodsSalesKbn;
	}

	/**
	 * @param goodsSalesKbn セットする goodsSalesKbn
	 */
	public void setGoodsSalesKbn(String goodsSalesKbn) {
		this.goodsSalesKbn = goodsSalesKbn;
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
	 * @return goodsGroupName
	 */
	@Column("goods_group_name")
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsInOutDate
	 */
	@Column("goods_in_out_date")
	public Timestamp getGoodsInOutDate() {
		return goodsInOutDate;
	}

	/**
	 * @param goodsInOutDate セットする goodsInOutDate
	 */
	public void setGoodsInOutDate(Timestamp goodsInOutDate) {
		this.goodsInOutDate = goodsInOutDate;
	}

	/**
	 * @return goodsInCnt
	 */
	@Column("goods_in_cnt")
	public Integer getGoodsInCnt() {
		return goodsInCnt;
	}

	/**
	 * @param goodsInCnt セットする goodsInCnt
	 */
	public void setGoodsInCnt(Integer goodsInCnt) {
		this.goodsInCnt = goodsInCnt;
	}

	/**
	 * @return goodsOutCnt
	 */
	@Column("goods_out_cnt")
	public Integer getGoodsOutCnt() {
		return goodsOutCnt;
	}

	/**
	 * @param goodsOutCnt セットする goodsOutCnt
	 */
	public void setGoodsOutCnt(Integer goodsOutCnt) {
		this.goodsOutCnt = goodsOutCnt;
	}

	/**
	 * @return goodsStocktakingNo
	 */
	@Column("goods_stocktaking_no")
	public Integer getGoodsStocktakingNo() {
		return goodsStocktakingNo;
	}

	/**
	 * @param goodsStocktakingNo セットする goodsStocktakingNo
	 */
	public void setGoodsStocktakingNo(Integer goodsStocktakingNo) {
		this.goodsStocktakingNo = goodsStocktakingNo;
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
	 * @return supplierCd
	 */
	@Column("supplier_cd")
	public Integer getSupplierCd() {
		return supplierCd;
	}

	/**
	 * @param supplierCd セットする supplierCd
	 */
	public void setSupplierCd(Integer supplierCd) {
		this.supplierCd = supplierCd;
	}

	@Column("order_goods_cost")
	public Double getOrderGoodsCost() {
		return orderGoodsCost;
	}

	/**
	 * @param orderGoodsCost セットする orderGoodsCost
	 */
	public void setOrderGoodsCost(Double orderGoodsCost) {
		this.orderGoodsCost = orderGoodsCost;
	}
}
