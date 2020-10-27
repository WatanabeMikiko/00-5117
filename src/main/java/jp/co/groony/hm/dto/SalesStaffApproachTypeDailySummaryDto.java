package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別アプローチ集計DTO
 * @author kakuta
 */
@Bean(table="sales_staff_approach_type_daily_summary")
public class SalesStaffApproachTypeDailySummaryDto {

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
	 * アプローチ商品ID
	 */
	private String approachGoodsId;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * アプローチ件数
	 */
	private Long approachCount;
	/**
	 * 成約件数
	 */
	private Long contractsCount;
	/**
	 * 未成約件数
	 */
	private Long notContractsCount;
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
	 * @return approachGoodsId
	 */
	@Column("approach_goods_id")
	public String getApproachGoodsId() {
		return approachGoodsId;
	}

	/**
	 * @param approachGoodsId セットする approachGoodsId
	 */
	public void setApproachGoodsId(String approachGoodsId) {
		this.approachGoodsId = approachGoodsId;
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
	 * @return approachCount
	 */
	@Column("approach_count")
	public Long getApproachCount() {
		return approachCount;
	}

	/**
	 * @param approachCount セットする approachCount
	 */
	public void setApproachCount(Long approachCount) {
		this.approachCount = approachCount;
	}

	/**
	 * @return contractsCount
	 */
	@Column("contracts_count")
	public Long getContractsCount() {
		return contractsCount;
	}

	/**
	 * @param contractsCount セットする contractsCount
	 */
	public void setContractsCount(Long contractsCount) {
		this.contractsCount = contractsCount;
	}

	/**
	 * @return notContractsCount
	 */
	@Column("not_contracts_count")
	public Long getNotContractsCount() {
		return notContractsCount;
	}

	/**
	 * @param notContractsCount セットする notContractsCount
	 */
	public void setNotContractsCount(Long notContractsCount) {
		this.notContractsCount = notContractsCount;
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

}
