/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 月別売上集計バッチ制御
 * @author a.satou
 *
 */
@Bean(table="sales_monthly_summary_task")
public class SalesMonthlySummaryTaskDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2733923765363115136L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 処理NO
	 */
	private Integer procNo;
	/**
	 * 対象営業月
	 */
	private String openMonth;
	/**
	 * 処理ステータス
	 */
	private String procStat;
	/**
	 * 処理日時
	 */
	private Timestamp procDate;
	/**
	 * 処理結果メッセージ
	 */
	private String procResultMsg;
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
	private Timestamp timeStamp;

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
	 * @return procNo
	 */
	@Column("proc_no")
	public Integer getProcNo() {
		return procNo;
	}

	/**
	 * @param procNo セットする procNo
	 */
	public void setProcNo(Integer procNo) {
		this.procNo = procNo;
	}

	/**
	 * @return openMonth
	 */
	@Column("open_month")
	public String getOpenMonth() {
		return openMonth;
	}

	/**
	 * @param openMonth セットする openMonth
	 */
	public void setOpenMonth(String openMonth) {
		this.openMonth = openMonth;
	}

	/**
	 * @return procStat
	 */
	@Column("proc_stat")
	public String getProcStat() {
		return procStat;
	}

	/**
	 * @param procStat セットする procStat
	 */
	public void setProcStat(String procStat) {
		this.procStat = procStat;
	}

	/**
	 * @return procDate
	 */
	@Column("proc_date")
	public Timestamp getProcDate() {
		return procDate;
	}

	/**
	 * @param procDate セットする procDate
	 */
	public void setProcDate(Timestamp procDate) {
		this.procDate = procDate;
	}

	/**
	 * @return procResultMsg
	 */
	@Column("proc_result_msg")
	public String getProcResultMsg() {
		return procResultMsg;
	}

	/**
	 * @param procResultMsg セットする procResultMsg
	 */
	public void setProcResultMsg(String procResultMsg) {
		this.procResultMsg = procResultMsg;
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
	 * @return timeStamp
	 */
	@Column("upd_date")
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 * @param timeStamp セットする timeStamp
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

}
