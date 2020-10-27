package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別担当別ヘルプ売上集計DTO
 * @author kakuta
 *
 */
@Bean(table="sales_staff_help_daily_summary")
public class SalesStaffHelpDailySummaryDto {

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
	 * ヘルプ日
	 */
	private String helpDate;
	/**
	 * ヘルプ店舗コード
	 */
	private Integer helpOfficeCd;
	/**
	 * ヘルプ店舗名
	 */
	private String helpOfficeName;
	/**
	 * ヘルプ売上
	 */
	private Long helpSales;
	/**
	 * 登録日時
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
	 * @return helpDate
	 */
	@Column("help_date")
	public String getHelpDate() {
		return helpDate;
	}

	/**
	 * @param helpDate セットする helpDate
	 */
	public void setHelpDate(String helpDate) {
		this.helpDate = helpDate;
	}

	/**
	 * @return helpOfficeCd
	 */
	@Column("help_office_cd")
	public Integer getHelpOfficeCd() {
		return helpOfficeCd;
	}

	/**
	 * @param helpOfficeCd セットする helpOfficeCd
	 */
	public void setHelpOfficeCd(Integer helpOfficeCd) {
		this.helpOfficeCd = helpOfficeCd;
	}

	/**
	 * @return helpOfficeName
	 */
	@Column("help_office_name")
	public String getHelpOfficeName() {
		return helpOfficeName;
	}

	/**
	 * @param helpOfficeName セットする helpOfficeName
	 */
	public void setHelpOfficeName(String helpOfficeName) {
		this.helpOfficeName = helpOfficeName;
	}

	/**
	 * @return helpSales
	 */
	@Column("help_sales")
	public Long getHelpSales() {
		return helpSales;
	}

	/**
	 * @param helpSales セットする helpSales
	 */
	public void setHelpSales(Long helpSales) {
		this.helpSales = helpSales;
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
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
