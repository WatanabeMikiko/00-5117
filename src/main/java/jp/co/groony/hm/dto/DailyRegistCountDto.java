package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 日別登録数（LiveMembers登録数、メール登録数）DTO
 * @author shirokawa
 */
@Bean(table="daily_regist_count")
public class DailyRegistCountDto {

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
	 * LiveMembers登録数(当日分)
	 */
	private Integer kokyakuRegistCountOfLm;

	/**
	 * LiveMembers登録数(累計)
	 */
	private Integer kokyakuRegistSumOfLm;

	/**
	 * メール登録数(当日分)
	 */
	private Integer mailRegistCount;

	/**
	 * メール登録数(累計)
	 */
	private Integer mailRegistSummary;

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
	 * @return kokyakuRegistCountOfLm
	 */
	@Column("kokyaku_regist_count_of_lm")
	public Integer getKokyakuRegistCountOfLm() {
		return kokyakuRegistCountOfLm;
	}

	/**
	 * @param kokyakuRegistCountOfLm セットする kokyakuRegistCountOfLm
	 */
	public void setKokyakuRegistCountOfLm(Integer kokyakuRegistCountOfLm) {
		this.kokyakuRegistCountOfLm = kokyakuRegistCountOfLm;
	}

	/**
	 * @return kokyakuRegistSumOfLm
	 */
	@Column("kokyaku_regist_sum_of_lm")
	public Integer getKokyakuRegistSumOfLm() {
		return kokyakuRegistSumOfLm;
	}

	/**
	 * @param kokyakuRegistSumOfLm セットする kokyakuRegistSumOfLm
	 */
	public void setKokyakuRegistSumOfLm(Integer kokyakuRegistSumOfLm) {
		this.kokyakuRegistSumOfLm = kokyakuRegistSumOfLm;
	}

	/**
	 * @return mailRegistCount
	 */
	@Column("mail_regist_count")
	public Integer getMailRegistCount() {
		return mailRegistCount;
	}

	/**
	 * @param mailRegistCount セットする mailRegistCount
	 */
	public void setMailRegistCount(Integer mailRegistCount) {
		this.mailRegistCount = mailRegistCount;
	}

	/**
	 * @return mailRegistSummary
	 */
	@Column("mail_regist_summary")
	public Integer getMailRegistSummary() {
		return mailRegistSummary;
	}

	/**
	 * @param mailRegistSummary セットする mailRegistSummary
	 */
	public void setMailRegistSummary(Integer mailRegistSummary) {
		this.mailRegistSummary = mailRegistSummary;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
