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
 * 会計年度
 * @author shimajiri;2010/08/03
 */
@Bean(table="accounting_year")
public class AccountingYearDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5042227780277735226L;

	/**
	 * 会社コード
	 * @author shimajiri;2010/08/03
	 */
	private int companyCd;

	/**
	 * 開始期
	 * @author shimajiri;2010/08/03
	 */
	private Integer startPeriod;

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
	 * @return startPeriod
	 */
	@Column("start_period")
	public Integer getStartPeriod() {
		return startPeriod;
	}

	/**
	 * @author shimajiri;2010/08/03
	 * @param startPeriod 設定する startPeriod
	 */
	public void setStartPeriod(Integer startPeriod) {
		this.startPeriod = startPeriod;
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

}
