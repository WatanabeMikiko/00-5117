/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 注文明細テーブル
 * 
 * @author kakuta
 */
@Bean(table="order_form_details")
public class OrderFormDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2840056088410474411L;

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
	 * 注文明細NO
	 */
	private Integer orderDetailsNo;

	/**
	 * 注文日時
	 */
	private Timestamp orderDate;

	/**
	 * 担当コード(販促ユーザーID)
	 */
	private String haUserId;

	/**
	 * 担当名（販促ユーザー名）
	 */
	private String haUserName;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 'オフィスコード+"-"+端末ID+"-"+シリアル'
	 */
	private String goodsId;

	/**
	 * その他商品番号
	 */
	private Integer otherGoodsNo;

	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * 数量
	 */
	private Integer amount;

	/**
	 * 注文時商品価格
	 */
	private Integer goodsPrice;

	/**
	 * 注文時商品合計金額(セール・タイムセール適用後、商品割引適用後)
	 */
	private Integer goodsTotal;

	/**
	 * 割引区分（1:円、2:％）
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
	 * 商品割引額
	 */
	private Integer discount;

	/**
	 * クーポン割引額
	 */
	private Integer discountCoupon;

	/**
	 * クーポン割引数量
	 */
	private Integer discountCouponAmount;

	/**
	 * 売上時セール価格
	 */
	private Integer salePrice;

	/**
	 * 売上時セール％引き
	 */
	private Integer salePercent;

	/**
	 * 注文時タイムセール価格
	 */
	private Integer timeSalePrice;

	/**
	 * 注文時タイムセール％引き
	 */
	private Integer timeSalePercent;

	/**
	 * 注文時ポイント区分（無、自動、手動）
	 */
	private String pointKbn;

	/**
	 * 注文時手動設定ポイント
	 */
	private Integer manualPoint;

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
	 * 注文済フラグ
	 */
	private Boolean preOrderFlag;
	
	/**
	 * 更新フラグ
	 */
	private Boolean updateFlag;
		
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

	/**
	 * @return updateFlag
	 */
	public Boolean getUpdateFlag() {
		return updateFlag;
	}

	/**
	 * @param updateFlag 設定する updateFlag
	 */
	public void setUpdateFlag(Boolean updateFlag) {
		this.updateFlag = updateFlag;
	}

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
	 * @return orderDetailsNo
	 */
	@Column("order_details_no")
	public Integer getOrderDetailsNo() {
		return orderDetailsNo;
	}

	/**
	 * @param orderDetailsNo 設定する orderDetailsNo
	 */
	public void setOrderDetailsNo(Integer orderDetailsNo) {
		this.orderDetailsNo = orderDetailsNo;
	}

	/**
	 * @return orderDate
	 */
	@Column("order_date")
	public Timestamp getOrderDate() {
		return orderDate;
	}

	/**
	 * @param orderDate 設定する orderDate
	 */
	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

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
	 * @return otherGoodsNo
	 */
	@Column("other_goods_no")
	public Integer getOtherGoodsNo() {
		return otherGoodsNo;
	}

	/**
	 * @param otherGoodsNo 設定する otherGoodsNo
	 */
	public void setOtherGoodsNo(Integer otherGoodsNo) {
		this.otherGoodsNo = otherGoodsNo;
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
	 * @return amount
	 */
	public Integer getAmount() {
		return amount;
	}

	/**
	 * @param amount 設定する amount
	 */
	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	/**
	 * @return goodsPrice
	 */
	@Column("goods_price")
	public Integer getGoodsPrice() {
		return goodsPrice;
	}

	/**
	 * @param goodsPrice 設定する goodsPrice
	 */
	public void setGoodsPrice(Integer goodsPrice) {
		this.goodsPrice = goodsPrice;
	}

	/**
	 * @return goodsTotal
	 */
	@Column("goods_total")
	public Integer getGoodsTotal() {
		return goodsTotal;
	}

	/**
	 * @param goodsTotal 設定する goodsTotal
	 */
	public void setGoodsTotal(Integer goodsTotal) {
		this.goodsTotal = goodsTotal;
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
	 * @return discountCouponAmount
	 */
	@Column("discount_coupon_amount")
	public Integer getDiscountCouponAmount() {
		return discountCouponAmount;
	}

	/**
	 * @param discountCouponAmount 設定する discountCouponAmount
	 */
	public void setDiscountCouponAmount(Integer discountCouponAmount) {
		this.discountCouponAmount = discountCouponAmount;
	}

	/**
	 * @return salePrice
	 */
	@Column("sale_price")
	public Integer getSalePrice() {
		return salePrice;
	}

	/**
	 * @param salePrice 設定する salePrice
	 */
	public void setSalePrice(Integer salePrice) {
		this.salePrice = salePrice;
	}

	/**
	 * @return salePercent
	 */
	@Column("sale_percent")
	public Integer getSalePercent() {
		return salePercent;
	}

	/**
	 * @param salePercent 設定する salePercent
	 */
	public void setSalePercent(Integer salePercent) {
		this.salePercent = salePercent;
	}

	/**
	 * @return timeSalePrice
	 */
	@Column("time_sale_price")
	public Integer getTimeSalePrice() {
		return timeSalePrice;
	}

	/**
	 * @param timeSalePrice 設定する timeSalePrice
	 */
	public void setTimeSalePrice(Integer timeSalePrice) {
		this.timeSalePrice = timeSalePrice;
	}

	/**
	 * @return timeSalePercent
	 */
	@Column("time_sale_percent")
	public Integer getTimeSalePercent() {
		return timeSalePercent;
	}

	/**
	 * @param timeSalePercent 設定する timeSalePercent
	 */
	public void setTimeSalePercent(Integer timeSalePercent) {
		this.timeSalePercent = timeSalePercent;
	}

	/**
	 * @return pointKbn
	 */
	@Column("point_kbn")
	public String getPointKbn() {
		return pointKbn;
	}

	/**
	 * @param pointKbn 設定する pointKbn
	 */
	public void setPointKbn(String pointKbn) {
		this.pointKbn = pointKbn;
	}

	/**
	 * @return manualPoint
	 */
	@Column("manual_point")
	public Integer getManualPoint() {
		return manualPoint;
	}

	/**
	 * @param manualPoint 設定する manualPoint
	 */
	public void setManualPoint(Integer manualPoint) {
		this.manualPoint = manualPoint;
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

}
