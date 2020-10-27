/**
 *
 */
package jp.co.groony.hm.web.hmml;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 顧客の会員ランク
 *
 * @author h.ikemoto
 *
 */
public class LoginKokyakuMemberRankDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6788237748419474898L;


	/**
	 * 会員ランクコード
	 */
	private Integer memberRankCd;
	/**
	 * 会員ランク名
	 */
	private String memberRankName;
	/**
	 * 会員ランク 有効期間終了間近フラグ
	 */
	private boolean memberRankLimitNoticeFlg;
	/**
	 * 会員ランク 期限切れまでの日数
	 */
	private int memberRankLimitDay;
	/**
	 * 会員ランク 期間開始日
	 */
	private Timestamp rankLimitStartDate;
	/**
	 * 会員ランク 期間終了日
	 */
	private Timestamp rankLimitEndDate;
	/**
	 * LiveMembersからの予約を許可（true:予約を許可）
	 */
	private boolean memberRankReservationFlg;
	/**
	 * 有効期間の設定有
	 */
	private boolean memberRankLimitFlg;


	public Integer getMemberRankCd() {
		return memberRankCd;
	}

	public void setMemberRankCd(Integer memberRankCd) {
		this.memberRankCd = memberRankCd;
	}

	public boolean isMemberRankLimitNoticeFlg() {
		return memberRankLimitNoticeFlg;
	}

	public void setMemberRankLimitNoticeFlg(boolean memberRankLimitNoticeFlg) {
		this.memberRankLimitNoticeFlg = memberRankLimitNoticeFlg;
	}

	public String getMemberRankName() {
		return memberRankName;
	}

	public void setMemberRankName(String memberRankName) {
		this.memberRankName = memberRankName;
	}

	public int getMemberRankLimitDay() {
		return memberRankLimitDay;
	}

	public void setMemberRankLimitDay(int memberRankLimitDay) {
		this.memberRankLimitDay = memberRankLimitDay;
	}

	public Timestamp getRankLimitEndDate() {
		return rankLimitEndDate;
	}

	public void setRankLimitEndDate(Timestamp rankLimitEndDate) {
		this.rankLimitEndDate = rankLimitEndDate;
	}

	public boolean isMemberRankReservationFlg() {
		return memberRankReservationFlg;
	}

	public void setMemberRankReservationFlg(boolean memberRankReservationFlg) {
		this.memberRankReservationFlg = memberRankReservationFlg;
	}

	public Timestamp getRankLimitStartDate() {
		return rankLimitStartDate;
	}

	public void setRankLimitStartDate(Timestamp rankLimitStartDate) {
		this.rankLimitStartDate = rankLimitStartDate;
	}

	public boolean isMemberRankLimitFlg() {
		return memberRankLimitFlg;
	}

	public void setMemberRankLimitFlg(boolean memberRankLimitFlg) {
		this.memberRankLimitFlg = memberRankLimitFlg;
	}

}
