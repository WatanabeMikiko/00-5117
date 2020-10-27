package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上集計バッチ制御DTO
 * @author shirokawa
 */
@Bean(table="sales_daily_summary_task")
public class SalesDailySummaryTaskDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8769413225534788480L;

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
	 * 対象営業日
	 */
	private String openDate;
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
	private Timestamp timestamp;
	/**
	 * 会社名
	 */
	private String coSyaMei;
	/**
	 * 営業所名
	 */
	private String ofName;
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
	 * @return coSyaMei
	 */
	public String getCoSyaMei() {
		return coSyaMei;
	}

	/**
	 * @param coSyaMei セットする coSyaMei
	 */
	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

}
