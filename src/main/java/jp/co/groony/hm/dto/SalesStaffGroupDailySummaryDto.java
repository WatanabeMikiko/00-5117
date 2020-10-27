package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別商品グループ売上集計DTO
 * @author kakuta
 */
@Bean(table="sales_staff_group_daily_summary")
public class SalesStaffGroupDailySummaryDto {

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 営業日
	 */
	private String openDate;
	/**
	 * 施術担当者ID
	 */
	private String haUserId;
	/**
	 * 商品グループID
	 */
	private String goodsGroup;
	/**
	 * 商品グループ名
	 */
	private String sellGroupName;
	/**
	 * 商品グループ金額
	 */
	private Long sellGroupSales;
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
	private Timestamp timestamp;

	/**
	 * 商品グループ客数
	 */
	private Long sellGroupCount;

	/**
	 * 商品グループ組数
	 */
	private Long sellGroupKumiCount;

	/**
	 * 商品グループ金額消費税
	 */
	private Long sellGroupSalesTax;

	/**
	 * 商品グループチャージチケット利用額
	 */
	private Long sellGroupChargeTicketsUsed;

	/**
	 * 商品グループコースチケット利用額
	 */
	private Long sellGroupCourseTicketsUsed;

	//--------------------------------------------------
	// 表示用
	//--------------------------------------------------
	/**
	 * 部門名
	 */
	private String sectionName;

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
	 * @return openDate
	 */
	@Column("open_date")
	public String getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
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
	 * @return sellGroupName
	 */
	@Column("sell_group_name")
	public String getSellGroupName() {
		return sellGroupName;
	}

	/**
	 * @param sellGroupName セットする sellGroupName
	 */
	public void setSellGroupName(String sellGroupName) {
		this.sellGroupName = sellGroupName;
	}

	/**
	 * @return sellGroupSales
	 */
	@Column("sell_group_sales")
	public Long getSellGroupSales() {
		return sellGroupSales;
	}

	/**
	 * @param sellGroupSales セットする sellGroupSales
	 */
	public void setSellGroupSales(Long sellGroupSales) {
		this.sellGroupSales = sellGroupSales;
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
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return sellGroupCount
	 */
	@Column("sell_group_count")
	public Long getSellGroupCount() {
		return sellGroupCount;
	}

	/**
	 * @param sellGroupCount セットする sellGroupCount
	 */
	public void setSellGroupCount(Long sellGroupCount) {
		this.sellGroupCount = sellGroupCount;
	}

	/**
	 * @return sellGroupSalesTax
	 */
	@Column("sell_group_sales_tax")
	public Long getSellGroupSalesTax() {
		return sellGroupSalesTax;
	}

	/**
	 * @param sellGroupSalesTax セットする sellGroupSalesTax
	 */
	public void setSellGroupSalesTax(Long sellGroupSalesTax) {
		this.sellGroupSalesTax = sellGroupSalesTax;
	}

	/**
	 * @return sectionName
	 */
	@Column("section_name")
	public String getSectionName() {
		return sectionName;
	}

	/**
	 * @param sectionName セットする sectionName
	 */
	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
	}

	/**
	 * @return sellGroupChargeTicketsUsed
	 */
	@Column("sell_group_charge_tickets_used")
	public Long getSellGroupChargeTicketsUsed() {
		return sellGroupChargeTicketsUsed;
	}

	/**
	 * @param sellGroupChargeTicketsUsed セットする sellGroupChargeTicketsUsed
	 */
	public void setSellGroupChargeTicketsUsed(Long sellGroupChargeTicketsUsed) {
		this.sellGroupChargeTicketsUsed = sellGroupChargeTicketsUsed;
	}

	/**
	 * @return sellGroupCourseTicketsUsed
	 */
	@Column("sell_group_course_tickets_used")
	public Long getSellGroupCourseTicketsUsed() {
		return sellGroupCourseTicketsUsed;
	}

	/**
	 * @param sellGroupCourseTicketsUsed セットする sellGroupCourseTicketsUsed
	 */
	public void setSellGroupCourseTicketsUsed(Long sellGroupCourseTicketsUsed) {
		this.sellGroupCourseTicketsUsed = sellGroupCourseTicketsUsed;
	}

	/**
	 * @return sellGroupKumiCount
	 */
	public Long getSellGroupKumiCount() {
		return sellGroupKumiCount;
	}

	/**
	 * @param sellGroupKumiCount セットする sellGroupKumiCount
	 */
	public void setSellGroupKumiCount(Long sellGroupKumiCount) {
		this.sellGroupKumiCount = sellGroupKumiCount;
	}

}
