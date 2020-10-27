/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="step_send_mail_magazine_history")
public class StepSendMailMagazineHistoryDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 2824113077263943580L;
	/**
	 *
	 */
	private Integer stmgNo;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private Integer stmgStepItemCd;
	/**
	 *
	 */
	private String stmgTitle;
	/**
	 *
	 */
	private Integer stmgStepDay;
	/**
	 *
	 */
	private Timestamp stmgSendDatetime;
	/**
	 *
	 */
	private String stmgSendStatus;
	/**
	 *
	 */
	private Integer stmgSendCnt;
	/**
	 *
	 */
	private Integer stmgSendErrcnt;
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
	private String stmgGoodsId;
	/**
	 *
	 */
	private Integer stmgReSendingDtaskId;

	//以下、DB以外

	/**
	 * 配信ステータス名
	 */
	private String stmgSendStatusName;

	/**
	 * @return stmgNo
	 */
	@Column("stmg_no")
	public Integer getStmgNo() {
		return stmgNo;
	}

	/**
	 * @param stmgNo セットする stmgNo
	 */
	public void setStmgNo(Integer stmgNo) {
		this.stmgNo = stmgNo;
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
	 * @return stmgStepItemCd
	 */
	@Column("stmg_step_item_cd")
	public Integer getStmgStepItemCd() {
		return stmgStepItemCd;
	}

	/**
	 * @param stmgStepItemCd セットする stmgStepItemCd
	 */
	public void setStmgStepItemCd(Integer stmgStepItemCd) {
		this.stmgStepItemCd = stmgStepItemCd;
	}

	/**
	 * @return stmgTitle
	 */
	@Column("stmg_title")
	public String getStmgTitle() {
		return stmgTitle;
	}

	/**
	 * @param stmgTitle セットする stmgTitle
	 */
	public void setStmgTitle(String stmgTitle) {
		this.stmgTitle = stmgTitle;
	}

	/**
	 * @return stmgStepDay
	 */
	@Column("stmg_step_day")
	public Integer getStmgStepDay() {
		return stmgStepDay;
	}

	/**
	 * @param stmgStepDay セットする stmgStepDay
	 */
	public void setStmgStepDay(Integer stmgStepDay) {
		this.stmgStepDay = stmgStepDay;
	}

	/**
	 * @return stmgSendDatetime
	 */
	@Column("stmg_send_datetime")
	public Timestamp getStmgSendDatetime() {
		return stmgSendDatetime;
	}

	/**
	 * @param stmgSendDatetime セットする stmgSendDatetime
	 */
	public void setStmgSendDatetime(Timestamp stmgSendDatetime) {
		this.stmgSendDatetime = stmgSendDatetime;
	}

	/**
	 * @return stmgSendStatus
	 */
	@Column("stmg_send_status")
	public String getStmgSendStatus() {
		return stmgSendStatus;
	}

	/**
	 * @param stmgSendStatus セットする stmgSendStatus
	 */
	public void setStmgSendStatus(String stmgSendStatus) {
		this.stmgSendStatus = stmgSendStatus;
	}

	/**
	 * @return stmgSendCnt
	 */
	@Column("stmg_send_cnt")
	public Integer getStmgSendCnt() {
		return stmgSendCnt;
	}

	/**
	 * @param stmgSendCnt セットする stmgSendCnt
	 */
	public void setStmgSendCnt(Integer stmgSendCnt) {
		this.stmgSendCnt = stmgSendCnt;
	}

	/**
	 * @return stmgSendErrcnt
	 */
	@Column("stmg_send_errcnt")
	public Integer getStmgSendErrcnt() {
		return stmgSendErrcnt;
	}

	/**
	 * @param stmgSendErrcnt セットする stmgSendErrcnt
	 */
	public void setStmgSendErrcnt(Integer stmgSendErrcnt) {
		this.stmgSendErrcnt = stmgSendErrcnt;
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
	 * @return stmgGoodsId
	 */
	@Column("stmg_goods_id")
	public String getStmgGoodsId() {
		return stmgGoodsId;
	}

	/**
	 * @param stmgGoodsId セットする stmgGoodsId
	 */
	public void setStmgGoodsId(String stmgGoodsId) {
		this.stmgGoodsId = stmgGoodsId;
	}

	/**
	 * @return stmgReSendingDtaskId
	 */
	@Column("stmg_re_sending_dtask_id")
	public Integer getStmgReSendingDtaskId() {
		return stmgReSendingDtaskId;
	}

	/**
	 * @param stmgReSendingDtaskId セットする stmgReSendingDtaskId
	 */
	public void setStmgReSendingDtaskId(Integer stmgReSendingDtaskId) {
		this.stmgReSendingDtaskId = stmgReSendingDtaskId;
	}

	/**
	 * @return stmgSendStatusName
	 */
	public String getStmgSendStatusName() {
		return stmgSendStatusName;
	}

	/**
	 * @param stmgSendStatusName セットする stmgSendStatusName
	 */
	public void setStmgSendStatusName(String stmgSendStatusName) {
		this.stmgSendStatusName = stmgSendStatusName;
	}

}
