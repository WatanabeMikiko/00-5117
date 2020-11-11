/**
 * ���i��o�ɕύX�����e�[�u��
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 商品入出庫変更履歴DTO
 * @author kubota
 *
 */
@Bean(table="goods_in_out_history")
public class GoodsInOutHistoryDto implements Serializable {
	/**

	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2515537020415282186L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/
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
	 * 入出庫区分
	 */
	private String goodsInOutKbn;
	/**
	 * 商品CD
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 商品グループCD
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;
	/**
	 * 商品区分
	 */
	private String goodsSalesKbn;
	/**
	 * 入出庫事象コード
	 */
	private Integer goodsInOutOpe;
	/**
	 * 入出庫事象テキスト
	 */
	private String 	goodsInOutOpeText;
	/**
	 * 備考
	 */
	private String 	goodsInOutOpeNote;
	/**
	 * 移動元店舗名
	 */
	private String 	fromShopName;
	/**
	 * 移動先店舗名
	 */
	private String 	toShopName;
	/**
	 * 入出庫日時
	 */
	private Timestamp goodsInOutDate;
	/**
	 * 入出庫数
	 */
	private Integer goodsInOutCnt;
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
	 * 公開商品コード
	 */
	private String publicGoodsCd;

	private Integer goodsRate;

	private Integer goodsPrice;

	private int goodsOutCnt;

	private String fromOfficeName;

	private String toOfficeName;

	private String shop;

	/**
	 * 仕入先CD
	 */
	private Integer supplierCd;

	/**
	 * 仕入先名
	 */
	private String supplierName;

	/**
	 * 注文商品原価
	 */
	private Double orderGoodsCost;

	/**
	 * 注文商品原価合計
	 */
	private Double totalOrderGoodsCost;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	@Column("shop")
	public String getShop() {
		return shop;
	}

	public void setShop(String shop) {
		this.shop = shop;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return TermId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param TermId 設定する TermId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return goodsInOutKbn
	 */
	@Column("goods_in_out_kbn")
	public String getGoodsInOutKbn() {
		return goodsInOutKbn;
	}

	/**
	 * @param goodsInOutKbn 設定する goodsInOutKbn
	 */
	public void setGoodsInOutKbn(String goodsInOutKbn) {
		this.goodsInOutKbn = goodsInOutKbn;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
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
	 * @param goodsName 設定する goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup 設定する goodsGroup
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
	 * @param goodsGroupName 設定する goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return goodsSalesKbn
	 */
	@Column("goods_sales_kbn")
	public String getGoodsSalesKbn() {
		return goodsSalesKbn;
	}

	/**
	 * @param goodsSalesKbn 設定する goodsSalesKbn
	 */
	public void setGoodsSalesKbn(String goodsSalesKbn) {
		this.goodsSalesKbn = goodsSalesKbn;
	}

	/**
	 * @return goodsInOutOpe
	 */
	@Column("goods_in_out_ope")
	public Integer getGoodsInOutOpe() {
		return goodsInOutOpe;
	}

	/**
	 * @param goodsInOutOpe 設定する goodsInOutOpe
	 */
	public void setGoodsInOutOpe(Integer goodsInOutOpe) {
		this.goodsInOutOpe = goodsInOutOpe;
	}

	public String getGoodsInOutOpeText() {
		return goodsInOutOpeText;
	}

	public void setGoodsInOutOpeText(String goodsInOutOpeText) {
		this.goodsInOutOpeText = goodsInOutOpeText;
	}

	public String getGoodsInOutOpeNote() {
		return goodsInOutOpeNote;
	}

	public void setGoodsInOutOpeNote(String goodsInOutOpeNote) {
		this.goodsInOutOpeNote = goodsInOutOpeNote;
	}

	@Column("from_shop_name")
	public String getFromShopName() {
		return fromShopName;
	}

	public void setFromShopName(String fromShopName) {
		this.fromShopName = fromShopName;
	}

	@Column("to_shop_name")
	public String getToShopName() {
		return toShopName;
	}

	public void setToShopName(String toShopName) {
		this.toShopName = toShopName;
	}

	/**
	 * @return goodsInOutDate
	 */
	@Column("goods_in_out_date")
	public Timestamp getGoodsInOutDate() {
		return goodsInOutDate;
	}

	/**
	 * @param goodsInOutDate 設定する goodsInOutDate
	 */
	public void setGoodsInOutDate(Timestamp goodsInOutDate) {
		this.goodsInOutDate = goodsInOutDate;
	}

	/**
	 * @return goodsInOutCnt
	 */
	@Column("goods_in_out_cnt")
	public Integer getGoodsInOutCnt() {
		return goodsInOutCnt;
	}

	/**
	 * @param goodsInOutCnt 設定する goodsInOutCnt
	 */
	public void setGoodsInOutCnt(Integer goodsInOutCnt) {
		this.goodsInOutCnt = goodsInOutCnt;
	}

	/**
	 * @return getGoodsInOutNo
	 */
	@Column("goods_in_out_no")
	public Integer getGoodsInOutNo() {
		return goodsInOutNo;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param updDate 設定する updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return publicGoodsCd
	 */
	public String getPublicGoodsCd() {
		return publicGoodsCd;
	}

	/**
	 * @param publicGoodsCd セットする publicGoodsCd
	 */
	public void setPublicGoodsCd(String publicGoodsCd) {
		this.publicGoodsCd = publicGoodsCd;
	}

	/**
	 * 今回入庫数又は今回出庫数が変更されている場合はtrue、変更されていないときfalse
	 * @return
	 */
	public boolean isNowGoodsInOutEdit(){
		return true;
	}

	public void copy(GoodsInOutDto goodsInOutDto, String publicGoodsCd){
		this.companyCd		= goodsInOutDto.getCompanyCd() ;
		this.officeCd		= goodsInOutDto.getOfficeCd() ;
		this.termId			= goodsInOutDto.getTermId() ;
		this.goodsInOutKbn	= goodsInOutDto.getGoodsInOutKbn() ;
		this.goodsId			= goodsInOutDto.getGoodsId() ;
		this.goodsName		= goodsInOutDto.getGoodsName() ;
		this.goodsGroup		= goodsInOutDto.getGoodsGroup() ;
		this.goodsInOutNo	= goodsInOutDto.getGoodsInOutNo() ;
		this.goodsGroupName	= goodsInOutDto.getGoodsGroupName() ;
		this.goodsSalesKbn	= goodsInOutDto.getGoodsSalesKbn() ;
		this.goodsInOutOpe	= goodsInOutDto.getGoodsInOutOpe() ;
		this.goodsInOutDate	= goodsInOutDto.getGoodsInOutDate() ;
		this.goodsInOutCnt	= goodsInOutDto.getGoodsInCnt() + goodsInOutDto.getGoodsOutCnt();
		this.regUser			= goodsInOutDto.getRegUser() ;
		this.regDate			= goodsInOutDto.getRegDate() ;
		this.updUser			= goodsInOutDto.getUpdUser() ;
		this.updDate			= goodsInOutDto.getTimestamp() ;
		this.publicGoodsCd = publicGoodsCd;
		this.supplierCd = goodsInOutDto.getSupplierCd();
		this.orderGoodsCost = goodsInOutDto.getOrderGoodsCost();

	}

	@Column("gdd_goods_price")
	public Integer getGoodsRate() {
		return goodsRate;
	}

	public void setGoodsRate(Integer goodsRate) {
		this.goodsRate = goodsRate;
	}

	@Column("goods_price")
	public Integer getGoodsPrice() {
		return goodsPrice;
	}

	public void setGoodsPrice(Integer goodsPrice) {
		this.goodsPrice = goodsPrice;
	}

	@Column("goods_out_cnt")
	public int getGoodsOutCnt() {
		return goodsOutCnt;
	}

	public void setGoodsOutCnt(int goodsOutCnt) {
		this.goodsOutCnt = goodsOutCnt;
	}

	@Column("from_office_names")
	public String getFromOfficeName() {
		return fromOfficeName;
	}

	public void setFromOfficeName(String fromOfficeName) {
		this.fromOfficeName = fromOfficeName;
	}

	@Column("to_office_names")
	public String getToOfficeName() {
		return toOfficeName;
	}

	public void setToOfficeName(String toOfficeName) {
		this.toOfficeName = toOfficeName;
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

	/**
	 * @return supplierName
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * @param supplierName セットする supplierName
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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

	@Column("total_order_goods_cost")
	public Double getTotalOrderGoodsCost() {
		return totalOrderGoodsCost;
	}

	/**
	 * @param totalOrderGoodsCost セットする totalOrderGoodsCost
	 */
	public void setTotalOrderGoodsCost(Double totalOrderGoodsCost) {
		this.totalOrderGoodsCost = totalOrderGoodsCost;
	}



}
