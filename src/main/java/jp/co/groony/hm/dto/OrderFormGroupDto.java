/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 注文グループ
 * 
 * @author kakuta
 */
@Bean(table="order_form_group")
public class OrderFormGroupDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4821462894327253433L;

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
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 商品グループ合計金額
	 */
	private Integer goodsGroupTotal;

	/**
	 * 商品グループ合計金額（商品グループ割引後）
	 */
	private Integer goodsGroupTotalDiscounted;

	/**
	 * 数量
	 */
	private Integer amount;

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
	 * 商品グループ割引
	 */
	private Integer discount;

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
	 * @return goodsGroupTotal
	 */
	@Column("goods_group_total")
	public Integer getGoodsGroupTotal() {
		return goodsGroupTotal;
	}

	/**
	 * @param goodsGroupTotal 設定する goodsGroupTotal
	 */
	public void setGoodsGroupTotal(Integer goodsGroupTotal) {
		this.goodsGroupTotal = goodsGroupTotal;
	}

	/**
	 * @return goodsGroupTotalDiscounted
	 */
	@Column("goods_group_total_discounted")
	public Integer getGoodsGroupTotalDiscounted() {
		return goodsGroupTotalDiscounted;
	}

	/**
	 * @param goodsGroupTotalDiscounted 設定する goodsGroupTotalDiscounted
	 */
	public void setGoodsGroupTotalDiscounted(
			Integer goodsGroupTotalDiscounted) {
		this.goodsGroupTotalDiscounted = goodsGroupTotalDiscounted;
	}

	/**
	 * @return amount
	 */
	@Column("amount")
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
	@Column("discount")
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
	 * @return preOrderFlag
	 */
	public Boolean getPreOrderFlag() {
		return preOrderFlag;
	}

	/**
	 * @param preOrderFlag 設定する preOrderGroupFlag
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

}
