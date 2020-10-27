/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 会員ランクマスタ
 *
 * @author h.ikemoto
 *
 */
@Bean(table="member_rank")
public class MemberRankDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2710640293227554523L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer memberRankNumber;
	/**
	 *
	 */
	private String memberRankName;
	/**
	 *
	 */
	private boolean memberRankLimitFlg;
	/**
	 *
	 */
	private Integer memberRankNoticeDay;
	/**
	 *
	 */
	private boolean memberRankReservationFlg;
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
	 *
	 */
	private Integer memberRankCd;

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
	 * @return memberRankNumber
	 */
	@Column("member_rank_number")
	public Integer getMemberRankNumber() {
		return memberRankNumber;
	}

	/**
	 * @param memberRankNumber セットする memberRankNumber
	 */
	public void setMemberRankNumber(Integer memberRankNumber) {
		this.memberRankNumber = memberRankNumber;
	}

	/**
	 * @return memberRankName
	 */
	@Column("member_rank_name")
	public String getMemberRankName() {
		return memberRankName;
	}

	/**
	 * @param memberRankName セットする memberRankName
	 */
	public void setMemberRankName(String memberRankName) {
		this.memberRankName = memberRankName;
	}

	/**
	 * @return memberRankLimitFlg
	 */
	@Column("member_rank_limit_flg")
	public boolean isMemberRankLimitFlg() {
		return memberRankLimitFlg;
	}

	/**
	 * @param memberRankLimitFlg セットする memberRankLimitFlg
	 */
	public void setMemberRankLimitFlg(boolean memberRankLimitFlg) {
		this.memberRankLimitFlg = memberRankLimitFlg;
	}

	/**
	 * @return memberRankNoticeDay
	 */
	@Column("member_rank_notice_day")
	public Integer getMemberRankNoticeDay() {
		return memberRankNoticeDay;
	}

	/**
	 * @param memberRankNoticeDay セットする memberRankNoticeDay
	 */
	public void setMemberRankNoticeDay(Integer memberRankNoticeDay) {
		this.memberRankNoticeDay = memberRankNoticeDay;
	}

	/**
	 * @return memberRankReservationFlg
	 */
	@Column("member_rank_reservation_flg")
	public boolean isMemberRankReservationFlg() {
		return memberRankReservationFlg;
	}

	/**
	 * @param memberRankReservationFlg セットする memberRankReservationFlg
	 */
	public void setMemberRankReservationFlg(boolean memberRankReservationFlg) {
		this.memberRankReservationFlg = memberRankReservationFlg;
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

	public Integer getMemberRankCd() {
		return memberRankCd;
	}

	public void setMemberRankCd(Integer memberRankCd) {
		this.memberRankCd = memberRankCd;
	}

}
