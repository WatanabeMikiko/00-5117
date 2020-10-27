/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 会員ランクと顧客の紐付け
 *
 * @author h.ikemoto
 *
 */
@Bean(table="kokyaku_member_rank")
public class KokyakuMemberRankDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -7665403872364575568L;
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
	private Integer memberRankCd;
	/**
	 *
	 */
	private Timestamp rankLimitStartDate;
	/**
	 *
	 */
	private Timestamp rankLimitEndDate;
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
	 * 削除フラグ
	 */
	private boolean deleteFlag;

//以下DB以外

	/**
	 * 会員ランク名
	 */
	private String memberRankName;

	/**
	 * 有効期間の設定有
	 */
	private boolean memberRankLimitFlg;

	/**
	 * 期限切れ間近のお知らせ日数
	 */
	private Integer memberRankNoticeDay;

	/**
	 * LiveMembersからの予約を許可（true:予約を許可）
	 */
	private boolean memberRankReservationFlg;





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
	 * @return memberRankCd
	 */
	@Column("member_rank_cd")
	public Integer getMemberRankCd() {
		return memberRankCd;
	}

	/**
	 * @param memberRankCd セットする memberRankCd
	 */
	public void setMemberRankCd(Integer memberRankCd) {
		this.memberRankCd = memberRankCd;
	}

	/**
	 * @return rankLimitStartDate
	 */
	@Column("rank_limit_start_date")
	public Timestamp getRankLimitStartDate() {
		return rankLimitStartDate;
	}

	/**
	 * @param rankLimitStartDate セットする rankLimitStartDate
	 */
	public void setRankLimitStartDate(Timestamp rankLimitStartDate) {
		this.rankLimitStartDate = rankLimitStartDate;
	}

	/**
	 * @return rankLimitEndDate
	 */
	@Column("rank_limit_end_date")
	public Timestamp getRankLimitEndDate() {
		return rankLimitEndDate;
	}

	/**
	 * @param rankLimitEndDate セットする rankLimitEndDate
	 */
	public void setRankLimitEndDate(Timestamp rankLimitEndDate) {
		this.rankLimitEndDate = rankLimitEndDate;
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

	public String getMemberRankName() {
		return memberRankName;
	}

	public void setMemberRankName(String memberRankName) {
		this.memberRankName = memberRankName;
	}

	public boolean isMemberRankLimitFlg() {
		return memberRankLimitFlg;
	}

	public void setMemberRankLimitFlg(boolean memberRankLimitFlg) {
		this.memberRankLimitFlg = memberRankLimitFlg;
	}

	public Integer getMemberRankNoticeDay() {
		return memberRankNoticeDay;
	}

	public void setMemberRankNoticeDay(Integer memberRankNoticeDay) {
		this.memberRankNoticeDay = memberRankNoticeDay;
	}

	public boolean isMemberRankReservationFlg() {
		return memberRankReservationFlg;
	}

	public void setMemberRankReservationFlg(boolean memberRankReservationFlg) {
		this.memberRankReservationFlg = memberRankReservationFlg;
	}

	public boolean isDeleteFlag() {
		return deleteFlag;
	}

	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

}
