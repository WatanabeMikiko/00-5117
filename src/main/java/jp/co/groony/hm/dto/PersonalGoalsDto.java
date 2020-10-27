package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="personal_goals")
public class PersonalGoalsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8945356217141490124L;
	
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * ユーザID
	 */
	private String haUserId;
	/**
	 * 目標ID
	 */
	private Integer goalId;
	/**
	 * 期限
	 */
	private String expirationDate;
	/**
	 * タイトル
	 */
	private String goalBody;
	/**
	 * memo
	 */
	private String memo;
	/**
	 * 表示順
	 */
	private Integer dispOrder;
	/**
	 * 達成フラグ
	 */
	private boolean completedFlag;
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
	 * @return goalId
	 */
	@Column("goal_id")
	public Integer getGoalId() {
		return goalId;
	}

	/**
	 * @param goalId セットする goalId
	 */
	public void setGoalId(Integer goalId) {
		this.goalId = goalId;
	}

	/**
	 * @return expirationDate
	 */
	@Column("expiration_date")
	public String getExpirationDate() {
		return expirationDate;
	}

	/**
	 * @param expirationDate セットする expirationDate
	 */
	public void setExpirationDate(String expirationDate) {
		this.expirationDate = expirationDate;
	}

	/**
	 * @return goalBody
	 */
	@Column("goal_body")
	public String getGoalBody() {
		return goalBody;
	}

	/**
	 * @param goalBody セットする goalBody
	 */
	public void setGoalBody(String goalBody) {
		this.goalBody = goalBody;
	}
	/**
	 * @return memo
	 */
	public String getMemo() {
		return memo;
	}
	/**
	 * @param memo セットする memo
	 */
	public void setMemo(String memo) {
		this.memo = memo;
	}

	/**
	 * @return dispOrder
	 */
	@Column("disp_order")
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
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

	/**
	 * @return completedFlag
	 */
	@Column("completed_flag")
	public boolean isCompletedFlag() {
		return completedFlag;
	}

	/**
	 * @param completedFlag セットする completedFlag
	 */
	public void setCompletedFlag(boolean completedFlag) {
		this.completedFlag = completedFlag;
	}

}
