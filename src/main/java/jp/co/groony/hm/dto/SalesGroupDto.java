/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DecimalFormat;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上グループDto
 * @author shirokawa
 *
 */
@Bean(table="sales_group")
public class SalesGroupDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5187677858040441580L;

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
	 * レシート番号
	 */
	private Integer salesNo;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品グループ合計金額（商品割引後）
	 */
	private Integer sagGoodsGroupTotal;

	/**
	 * 割引区分（1:円、2:％）
	 */
	private String sagDiscountKbn;

	/**
	 * 円割引
	 */
	private Integer sagDiscountPrice;

	/**
	 * ％割引
	 */
	private Integer sagDiscountPercent;

	/**
	 * 商品グループ割引
	 */
	private Integer sagDiscount;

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
	 * 同期No
	 */
	private Integer syncNo;

	/**
	 * 商品グループ名
	 */
	private String sagGoodsGroupName;

	/**
	 * 数量
	 */
	private Integer sagAmount;

	/**
	 * 商品グループ合計金額（商品グループ割引後）
	 */
	private Integer sagGoodsGroupTotalDiscounted;

	/**
	 * 商品グループ小計金額（セール・タイムセール・割引前）
	 */
	private Integer sagGoodsGroupSubtotal;
	
	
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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId 設定する termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo 設定する salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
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
	 * @return sagGoodsGroupTotal
	 */
	@Column("sag_goods_group_total")
	public Integer getSagGoodsGroupTotal() {
		return sagGoodsGroupTotal;
	}

	/**
	 * @param sagGoodsGroupTotal 設定する sagGoodsGroupTotal
	 */
	public void setSagGoodsGroupTotal(Integer sagGoodsGroupTotal) {
		this.sagGoodsGroupTotal = sagGoodsGroupTotal;
	}

	/**
	 * @return sagDiscountKbn
	 */
	@Column("sag_discount_kbn")
	public String getSagDiscountKbn() {
		return sagDiscountKbn;
	}

	/**
	 * @param sagDiscountKbn 設定する sagDiscountKbn
	 */
	public void setSagDiscountKbn(String sagDiscountKbn) {
		this.sagDiscountKbn = sagDiscountKbn;
	}

	/**
	 * @return sagDiscountPrice
	 */
	@Column("sag_discount_price")
	public Integer getSagDiscountPrice() {
		return sagDiscountPrice;
	}

	/**
	 * @param sagDiscountPrice 設定する sagDiscountPrice
	 */
	public void setSagDiscountPrice(Integer sagDiscountPrice) {
		this.sagDiscountPrice = sagDiscountPrice;
	}

	/**
	 * @return sagDiscountPercent
	 */
	@Column("sag_discount_percent")
	public Integer getSagDiscountPercent() {
		return sagDiscountPercent;
	}

	/**
	 * @param sagDiscountPercent 設定する sagDiscountPercent
	 */
	public void setSagDiscountPercent(Integer sagDiscountPercent) {
		this.sagDiscountPercent = sagDiscountPercent;
	}

	/**
	 * @return sagDiscount
	 */
	@Column("sag_discount")
	public Integer getSagDiscount() {
		return sagDiscount;
	}

	/**
	 * @param sagDiscount 設定する sagDiscount
	 */
	public void setSagDiscount(Integer sagDiscount) {
		this.sagDiscount = sagDiscount;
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
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @param syncNo 設定する syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

	/**
	 * @return sagGoodsGroupName
	 */
	@Column("sag_goods_group_name")
	public String getSagGoodsGroupName() {
		return sagGoodsGroupName;
	}

	/**
	 * @param sagGoodsGroupName 設定する sagGoodsGroupName
	 */
	public void setSagGoodsGroupName(String sagGoodsGroupName) {
		this.sagGoodsGroupName = sagGoodsGroupName;
	}

	/**
	 * @return sagAmount
	 */
	@Column("sag_amount")
	public Integer getSagAmount() {
		return sagAmount;
	}

	/**
	 * @param sagAmount 設定する sagAmount
	 */
	public void setSagAmount(Integer sagAmount) {
		this.sagAmount = sagAmount;
	}

	/**
	 * @return sagGoodsGroupTotalDiscounted
	 */
	@Column("sag_goods_group_total_discounted")
	public Integer getSagGoodsGroupTotalDiscounted() {
		return sagGoodsGroupTotalDiscounted;
	}

	/**
	 * @param sagGoodsGroupTotalDiscounted 設定する sagGoodsGroupTotalDiscounted
	 */
	public void setSagGoodsGroupTotalDiscounted(
			Integer sagGoodsGroupTotalDiscounted) {
		this.sagGoodsGroupTotalDiscounted = sagGoodsGroupTotalDiscounted;
	}

	/**
	 * @return sagGoodsGroupSubtotal
	 */
	@Column("sag_goods_group_subtotal")
	public Integer getSagGoodsGroupSubtotal() {
		return sagGoodsGroupSubtotal;
	}

	/**
	 * @param sagGoodsGroupSubtotal 設定する sagGoodsGroupSubtotal
	 */
	public void setSagGoodsGroupSubtotal(Integer sagGoodsGroupSubtotal) {
		this.sagGoodsGroupSubtotal = sagGoodsGroupSubtotal;
	}
	
	/**
	 * 商品グループ合計金額（商品グループ割引後）表示用
	 * @return sagGoodsGroupTotalDiscountedDisp
	 */
	public String getSagGoodsGroupTotalDiscountedDisp() {
		return new DecimalFormat("#,##0円").format(this.sagGoodsGroupTotalDiscounted);
	}

}
