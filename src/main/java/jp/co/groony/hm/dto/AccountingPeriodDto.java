/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 会計期間
 * @author shimajiri;2010/08/03
 */
@Bean(table="accounting_period")
public class AccountingPeriodDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2363283372934942522L;

	/**
	 * 会社コード
	 * @author shimajiri;2010/08/03
	 */
	private int companyCd;

	/**
	 * 会計期間NO
	 * @author shimajiri;2010/08/03
	 */
	private Integer apNo;

	/**
	 * 期
	 * @author shimajiri;2010/08/03
	 */
	private Integer period;

	/**
	 * 期首
	 * @author shimajiri;2010/08/03
	 */
	private Date beginning;

	/**
	 * 期末
	 * @author shimajiri;2010/08/03
	 */
	private Date ending;

	/**
	 * 備考
	 * @author shimajiri;2010/08/03
	 */
	private String note;

	/**
	 * 登録ユーザ
	 * @author shimajiri;2010/08/03
	 */
	private String regUser;

	/**
	 * 登録日付
	 * @author shimajiri;2010/08/03
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 * @author shimajiri;2010/08/03
	 */
	private String updUser;

	/**
	 * 更新日付
	 * @author shimajiri;2010/08/03
	 */
	private Timestamp timestamp;

	/*-------------------------------------------*/
	/*-画面表示用								-*/
	/*-------------------------------------------*/
	/**
	 * 期首
	 * @author shimajiri;2010/08/04
	 */
	private String dispBeginning;

	/**
	 * 期末
	 * @author shimajiri;2010/08/04
	 */
	private String dispEnding;

	/**
	 * List Number
	 * @author shrinidhi;2021/12/20
	 */
	private Integer apListNo;

	/**
	 * Accounting Period Item Index
	 * @author shrinidhi;2021/12/20
	 */
	private Integer apItemIndex;

	/*-------------------------------------------*/
	/*-メソッド									-*/
	/*-------------------------------------------*/
	/**
	 * @author shimajiri;2010/08/03
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return apNo
	 */
	@Column("ap_no")
	public Integer getApNo() {
		return apNo;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param apNo 設定する apNo
	 */
	public void setApNo(Integer apNo) {
		this.apNo = apNo;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return period
	 */
	public Integer getPeriod() {
		return period;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param period 設定する period
	 */
	public void setPeriod(Integer period) {
		this.period = period;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return beginning
	 */
	public Date getBeginning() {
		return beginning;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param beginning 設定する beginning
	 */
	public void setBeginning(Date beginning) {
		this.beginning = beginning;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return ending
	 */
	public Date getEnding() {
		return ending;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param ending 設定する ending
	 */
	public void setEnding(Date ending) {
		this.ending = ending;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return note
	 */
	public String getNote() {
		return note;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param note 設定する note
	 */
	public void setNote(String note) {
		this.note = note;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param updDate 設定する updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @author shimajiri;2010/08/04
	 * @return dispBeginning
	 */
	public String getDispBeginning() {
		return dispBeginning;
	}

	/**
	 * @author shimajiri;2010/08/04
	 * @param dispBeginning 設定する dispBeginning
	 */
	public void setDispBeginning(String dispBeginning) {
		this.dispBeginning = dispBeginning;
	}

	/**
	 * @author shimajiri;2010/08/04
	 * @return dispEnding
	 */
	public String getDispEnding() {
		return dispEnding;
	}

	/**
	 * @author shimajiri;2010/08/04
	 * @param dispEnding 設定する dispEnding
	 */
	public void setDispEnding(String dispEnding) {
		this.dispEnding = dispEnding;
	}

	/**
	 * @author shrinidhi;2021/12/20
	 * @return apItemIndex
	 */
	public Integer getApItemIndex() {
		return apItemIndex;
	}

	/**
	 * @author shrinidhi;2021/12/20
	 * @param apItemIndex 設定する apItemIndex
	 */
	public void setApItemIndex(Integer apItemIndex) {
		this.apItemIndex = apItemIndex;
	}

	/**
	 * @author shrinidhi;2021/12/20
	 * @return apListNo
	 */
	public Integer getApListNo() {
		return apListNo;
	}

	/**
	 * @author shrinidhi;2021/12/20
	 * @param apListNo 設定する apListNo
	 */
	public void setApListNo(Integer apListNo) {
		this.apListNo = apListNo;
	}

}
