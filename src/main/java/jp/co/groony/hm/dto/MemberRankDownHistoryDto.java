/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 会員ランクダウン履歴
 *
 * @author h.ikemoto
 *
 */
@Bean(table="member_rank_down_history")
public class MemberRankDownHistoryDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4443769141835380290L;
	/**
	 *
	 */
	private Timestamp mrdhDownTimestamp;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer kokyakuCd;
	/**
	 *
	 */
	private Integer mrdhBeforeMemberRankCd;
	/**
	 *
	 */
	private String mrdhBeforeMemberRankName;
	/**
	 *
	 */
	private Integer mrdhBeforeMemberRankNumber;
	/**
	 *
	 */
	private Timestamp mrdhBeforeRankLimitStartDate;
	/**
	 *
	 */
	private Timestamp mrdhBeforeRankLimitEndDate;
	/**
	 *
	 */
	private Integer mrdhAfterMemberRankCd;
	/**
	 *
	 */
	private String mrdhAfterMemberRankName;
	/**
	 *
	 */
	private Integer mrdhAfterMemberRankNumber;
	/**
	 *
	 */
	private Timestamp mrdhAfterRankLimitStartDate;
	/**
	 *
	 */
	private Timestamp mrdhAfterRankLimitEndDate;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;

	/**
	 * @return mrdhDownTimestamp
	 */
	@Column("mrdh_down_timestamp")
	public Timestamp getMrdhDownTimestamp() {
		return mrdhDownTimestamp;
	}

	/**
	 * @param mrdhDownTimestamp セットする mrdhDownTimestamp
	 */
	public void setMrdhDownTimestamp(Timestamp mrdhDownTimestamp) {
		this.mrdhDownTimestamp = mrdhDownTimestamp;
	}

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
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return mrdhBeforeMemberRankCd
	 */
	@Column("mrdh_before_member_rank_cd")
	public Integer getMrdhBeforeMemberRankCd() {
		return mrdhBeforeMemberRankCd;
	}

	/**
	 * @param mrdhBeforeMemberRankCd セットする mrdhBeforeMemberRankCd
	 */
	public void setMrdhBeforeMemberRankCd(Integer mrdhBeforeMemberRankCd) {
		this.mrdhBeforeMemberRankCd = mrdhBeforeMemberRankCd;
	}

	/**
	 * @return mrdhBeforeMemberRankName
	 */
	@Column("mrdh_before_member_rank_name")
	public String getMrdhBeforeMemberRankName() {
		return mrdhBeforeMemberRankName;
	}

	/**
	 * @param mrdhBeforeMemberRankName セットする mrdhBeforeMemberRankName
	 */
	public void setMrdhBeforeMemberRankName(String mrdhBeforeMemberRankName) {
		this.mrdhBeforeMemberRankName = mrdhBeforeMemberRankName;
	}

	/**
	 * @return mrdhBeforeMemberRankNumber
	 */
	@Column("mrdh_before_member_rank_number")
	public Integer getMrdhBeforeMemberRankNumber() {
		return mrdhBeforeMemberRankNumber;
	}

	/**
	 * @param mrdhBeforeMemberRankNumber セットする mrdhBeforeMemberRankNumber
	 */
	public void setMrdhBeforeMemberRankNumber(Integer mrdhBeforeMemberRankNumber) {
		this.mrdhBeforeMemberRankNumber = mrdhBeforeMemberRankNumber;
	}

	/**
	 * @return mrdhBeforeRankLimitStartDate
	 */
	@Column("mrdh_before_rank_limit_start_date")
	public Timestamp getMrdhBeforeRankLimitStartDate() {
		return mrdhBeforeRankLimitStartDate;
	}

	/**
	 * @param mrdhBeforeRankLimitStartDate セットする mrdhBeforeRankLimitStartDate
	 */
	public void setMrdhBeforeRankLimitStartDate(
			Timestamp mrdhBeforeRankLimitStartDate) {
		this.mrdhBeforeRankLimitStartDate = mrdhBeforeRankLimitStartDate;
	}

	/**
	 * @return mrdhBeforeRankLimitEndDate
	 */
	@Column("mrdh_before_rank_limit_end_date")
	public Timestamp getMrdhBeforeRankLimitEndDate() {
		return mrdhBeforeRankLimitEndDate;
	}

	/**
	 * @param mrdhBeforeRankLimitEndDate セットする mrdhBeforeRankLimitEndDate
	 */
	public void setMrdhBeforeRankLimitEndDate(
			Timestamp mrdhBeforeRankLimitEndDate) {
		this.mrdhBeforeRankLimitEndDate = mrdhBeforeRankLimitEndDate;
	}

	/**
	 * @return mrdhAfterMemberRankCd
	 */
	@Column("mrdh_after_member_rank_cd")
	public Integer getMrdhAfterMemberRankCd() {
		return mrdhAfterMemberRankCd;
	}

	/**
	 * @param mrdhAfterMemberRankCd セットする mrdhAfterMemberRankCd
	 */
	public void setMrdhAfterMemberRankCd(Integer mrdhAfterMemberRankCd) {
		this.mrdhAfterMemberRankCd = mrdhAfterMemberRankCd;
	}

	/**
	 * @return mrdhAfterMemberRankName
	 */
	@Column("mrdh_after_member_rank_name")
	public String getMrdhAfterMemberRankName() {
		return mrdhAfterMemberRankName;
	}

	/**
	 * @param mrdhAfterMemberRankName セットする mrdhAfterMemberRankName
	 */
	public void setMrdhAfterMemberRankName(String mrdhAfterMemberRankName) {
		this.mrdhAfterMemberRankName = mrdhAfterMemberRankName;
	}

	/**
	 * @return mrdhAfterMemberRankNumber
	 */
	@Column("mrdh_after_member_rank_number")
	public Integer getMrdhAfterMemberRankNumber() {
		return mrdhAfterMemberRankNumber;
	}

	/**
	 * @param mrdhAfterMemberRankNumber セットする mrdhAfterMemberRankNumber
	 */
	public void setMrdhAfterMemberRankNumber(Integer mrdhAfterMemberRankNumber) {
		this.mrdhAfterMemberRankNumber = mrdhAfterMemberRankNumber;
	}

	/**
	 * @return mrdhAfterRankLimitStartDate
	 */
	@Column("mrdh_after_rank_limit_start_date")
	public Timestamp getMrdhAfterRankLimitStartDate() {
		return mrdhAfterRankLimitStartDate;
	}

	/**
	 * @param mrdhAfterRankLimitStartDate セットする mrdhAfterRankLimitStartDate
	 */
	public void setMrdhAfterRankLimitStartDate(
			Timestamp mrdhAfterRankLimitStartDate) {
		this.mrdhAfterRankLimitStartDate = mrdhAfterRankLimitStartDate;
	}

	/**
	 * @return mrdhAfterRankLimitEndDate
	 */
	@Column("mrdh_after_rank_limit_end_date")
	public Timestamp getMrdhAfterRankLimitEndDate() {
		return mrdhAfterRankLimitEndDate;
	}

	/**
	 * @param mrdhAfterRankLimitEndDate セットする mrdhAfterRankLimitEndDate
	 */
	public void setMrdhAfterRankLimitEndDate(Timestamp mrdhAfterRankLimitEndDate) {
		this.mrdhAfterRankLimitEndDate = mrdhAfterRankLimitEndDate;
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

}
