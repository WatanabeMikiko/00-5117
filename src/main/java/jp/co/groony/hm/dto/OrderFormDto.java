/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dto/OrderFormDto.java,v 1.1 2010/06/17 08:20:01 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/06/17 08:20:01 $
 * HISTORY   : 
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 注文テーブル
 * 
 * @author kakuta
 */
@Bean(table="order_form")
public class OrderFormDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8699758784342716450L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 注文番号
	 */
	private Integer orderNo;

	/**
	 * テーブルNO
	 */
	private String tableNo;

	/**
	 * 注文開始日時
	 */
	private Timestamp checkInDate;

	/**
	 * 会計済み日時
	 */
	private Timestamp checkOutDate;

	/**
	 * 会計済みフラグ（True：会計済み、False：未会計）
	 */
	private Boolean checkOutFlag;

	/**
	 * 消費者種別
	 */
	private String consumerKbn;

	/**
	 * 来店人数
	 */
	private Integer headCount;

	/**
	 * セール適応フラグ
	 */
	private Boolean saleFlg;

	/**
	 * 売上時消費税率
	 */
	private Float consumptionTaxRate;

	/**
	 * 売上小計
	 */
	private Integer subtotal;

	/**
	 * 売上小計（商品割引・商品クーポン割引・商品グループ割引後）
	 */
	private Integer goodsDiscountSubtotal;

	/**
	 * １：円、２：％
	 */
	private String discountKbn;

	/**
	 * 円割引
	 */
	private Integer discountPrice;

	/**
	 * ％割引
	 */
	private Integer discountPercent;

	/**
	 * 会計割引
	 */
	private Integer discount;

	/**
	 * クーポン割引額
	 */
	private Integer discountCoupon;

	/**
	 * 売上合計
	 */
	private Integer total;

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

	/*----------------------------------------------*/
	/* テーブル以外の項目								*/
	/*----------------------------------------------*/	
	
	/**
	 * 担当コード(販促ユーザーID)
	 */
	private String haUserId;

	/**
	 * 担当名（販促ユーザー名）
	 */
	private String haUserName;

	/**
	 * 注文グループリスト
	 */
	private List<OrderFormGroupDto> orderFormGroupList;
	
	/**
	 * 注文グループリスト
	 */
	private List<OrderFormDetailsDto> orderFormDetailsList;
	
	/**
	 * 注文済フラグ
	 */
	private Boolean preOrderFlag;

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
	 * @return orderNo
	 */
	@Column("order_no")
	public Integer getOrderNo() {
		return orderNo;
	}

	/**
	 * @param orderNo 設定する orderNo
	 */
	public void setOrderNo(Integer orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * @return tableNo
	 */
	@Column("table_no")
	public String getTableNo() {
		return tableNo;
	}

	/**
	 * @param tableNo 設定する tableNo
	 */
	public void setTableNo(String tableNo) {
		this.tableNo = tableNo;
	}

	/**
	 * @return checkInDate
	 */
	@Column("check_in_date")
	public Timestamp getCheckInDate() {
		return checkInDate;
	}

	/**
	 * @param checkInDate 設定する checkInDate
	 */
	public void setCheckInDate(Timestamp checkInDate) {
		this.checkInDate = checkInDate;
	}

	/**
	 * @return checkOutDate
	 */
	@Column("check_out_date")
	public Timestamp getCheckOutDate() {
		return checkOutDate;
	}

	/**
	 * @param checkOutDate 設定する checkOutDate
	 */
	public void setCheckOutDate(Timestamp checkOutDate) {
		this.checkOutDate = checkOutDate;
	}

	/**
	 * @return checkOutFlag
	 */
	@Column("check_out_flag")
	public Boolean getCheckOutFlag() {
		return checkOutFlag;
	}

	/**
	 * @param checkOutFlag 設定する checkOutFlag
	 */
	public void setCheckOutFlag(Boolean checkOutFlag) {
		this.checkOutFlag = checkOutFlag;
	}

	/**
	 * @return consumerKbn
	 */
	@Column("consumer_kbn")
	public String getConsumerKbn() {
		return consumerKbn;
	}

	/**
	 * @param consumerKbn 設定する consumerKbn
	 */
	public void setConsumerKbn(String consumerKbn) {
		this.consumerKbn = consumerKbn;
	}

	/**
	 * @return headCount
	 */
	@Column("head_count")
	public Integer getHeadCount() {
		return headCount;
	}

	/**
	 * @param headCount 設定する headCount
	 */
	public void setHeadCount(Integer headCount) {
		this.headCount = headCount;
	}

	/**
	 * @return saleFlg
	 */
	@Column("sale_flg")
	public Boolean getSaleFlg() {
		return saleFlg;
	}

	/**
	 * @param saleFlg 設定する saleFlg
	 */
	public void setSaleFlg(Boolean saleFlg) {
		this.saleFlg = saleFlg;
	}

	/**
	 * @return consumptionTaxRate
	 */
	@Column("consumption_tax_rate")
	public Float getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	/**
	 * @param consumptionTaxRate 設定する consumptionTaxRate
	 */
	public void setConsumptionTaxRate(Float consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}

	/**
	 * @return subtotal
	 */
	public Integer getSubtotal() {
		return subtotal;
	}

	/**
	 * @param subtotal 設定する subtotal
	 */
	public void setSubtotal(Integer subtotal) {
		this.subtotal = subtotal;
	}

	/**
	 * @return goodsDiscountSubtotal
	 */
	@Column("goods_discount_subtotal")
	public Integer getGoodsDiscountSubtotal() {
		return goodsDiscountSubtotal;
	}

	/**
	 * @param goodsDiscountSubtotal 設定する goodsDiscountSubtotal
	 */
	public void setGoodsDiscountSubtotal(Integer goodsDiscountSubtotal) {
		this.goodsDiscountSubtotal = goodsDiscountSubtotal;
	}

	/**
	 * @return discountKbn
	 */
	@Column("discount_kbn")
	public String getDiscountKbn() {
		return discountKbn;
	}

	/**
	 * @param discountKbn 設定する discountKbn
	 */
	public void setDiscountKbn(String discountKbn) {
		this.discountKbn = discountKbn;
	}

	/**
	 * @return discountPrice
	 */
	@Column("discount_price")
	public Integer getDiscountPrice() {
		return discountPrice;
	}

	/**
	 * @param discountPrice 設定する discountPrice
	 */
	public void setDiscountPrice(Integer discountPrice) {
		this.discountPrice = discountPrice;
	}

	/**
	 * @return discountPercent
	 */
	@Column("discount_percent")
	public Integer getDiscountPercent() {
		return discountPercent;
	}

	/**
	 * @param discountPercent 設定する discountPercent
	 */
	public void setDiscountPercent(Integer discountPercent) {
		this.discountPercent = discountPercent;
	}

	/**
	 * @return discount
	 */
	public Integer getDiscount() {
		return discount;
	}

	/**
	 * @param discount 設定する discount
	 */
	public void setDiscount(Integer discount) {
		this.discount = discount;
	}

	/**
	 * @return discountCoupon
	 */
	@Column("discount_coupon")
	public Integer getDiscountCoupon() {
		return discountCoupon;
	}

	/**
	 * @param discountCoupon 設定する discountCoupon
	 */
	public void setDiscountCoupon(Integer discountCoupon) {
		this.discountCoupon = discountCoupon;
	}

	/**
	 * @return total
	 */
	public Integer getTotal() {
		return total;
	}

	/**
	 * @param total 設定する total
	 */
	public void setTotal(Integer total) {
		this.total = total;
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
	
	/*----------------------------------------------*/
	/* テーブル以外の項目								*/
	/*----------------------------------------------*/	
	
	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return orderFormDetailsList
	 */
	public List<OrderFormDetailsDto> getOrderFormDetailsList() {
		return orderFormDetailsList;
	}

	/**
	 * @param orderFormDetailsList 設定する orderFormDetailsList
	 */
	public void setOrderFormDetailsList(
			List<OrderFormDetailsDto> orderFormDetailsList) {
		this.orderFormDetailsList = orderFormDetailsList;
	}

	/**
	 * @return orderFormGroupList
	 */
	public List<OrderFormGroupDto> getOrderFormGroupList() {
		return orderFormGroupList;
	}

	/**
	 * @param orderFormGroupList 設定する orderFormGroupList
	 */
	public void setOrderFormGroupList(List<OrderFormGroupDto> orderFormGroupList) {
		this.orderFormGroupList = orderFormGroupList;
	}

	/**
	 * @return preOrderFlag
	 */
	public Boolean getPreOrderFlag() {
		return preOrderFlag;
	}

	/**
	 * @param preOrderFlag 設定する preOrderFlag
	 */
	public void setPreOrderFlag(Boolean preOrderFlag) {
		this.preOrderFlag = preOrderFlag;
	}

}
