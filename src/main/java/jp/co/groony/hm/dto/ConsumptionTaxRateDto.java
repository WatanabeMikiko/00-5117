/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.GregorianCalendar;

import jp.co.groony.util.GrDate;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 消費税率DTO
 * @author shirokawa
 */
@Bean(table="consumption_tax_rate")
public class ConsumptionTaxRateDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5361248124555444717L;

	/**
	 * 消費税率ID
	 */
	private Integer ctrId;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 税率開始日
	 */
	private Timestamp ctrStartDate;

	/**
	 * 税率終了日
	 */
	private Timestamp ctrEndDate;

	/**
	 * 税率
	 */
	private Float ctrRate;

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
	 * @return ctrId
	 */
	@Column("ctr_id")
	public Integer getCtrId() {
		return ctrId;
	}

	/**
	 * @param ctrId 設定する ctrId
	 */
	public void setCtrId(Integer ctrId) {
		this.ctrId = ctrId;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return ctrStartDate
	 */
	@Column("ctr_start_date")
	public Timestamp getCtrStartDate() {
		return ctrStartDate;
	}

	/**
	 * @param ctrStartDate 設定する ctrStartDate
	 */
	public void setCtrStartDate(Timestamp ctrStartDate) {
		Timestamp t = null;
		if (ctrStartDate != null) {
			// 00:00:00 を追加してあげる
			Calendar cal = new GregorianCalendar();
			cal.setTimeInMillis(ctrStartDate.getTime());
			cal.set(Calendar.HOUR_OF_DAY, 0);
			cal.set(Calendar.MINUTE, 0);
			cal.set(Calendar.SECOND, 0);
			t = new Timestamp(cal.getTimeInMillis());
		}

		this.ctrStartDate = t;
	}

	/**
	 * @return ctrEndDate
	 */
	@Column("ctr_end_date")
	public Timestamp getCtrEndDate() {
		return ctrEndDate;
	}

	/**
	 * @param ctrEndDate 設定する ctrEndDate
	 */
	public void setCtrEndDate(Timestamp ctrEndDate) {
		Timestamp t = null;
		if (ctrEndDate != null) {
			// 23:59:59 を追加してあげる
			Calendar cal = new GregorianCalendar();
			cal.setTimeInMillis(ctrEndDate.getTime());
			cal.set(Calendar.HOUR_OF_DAY, 23);
			cal.set(Calendar.MINUTE, 59);
			cal.set(Calendar.SECOND, 59);
			t = new Timestamp(cal.getTimeInMillis());
		} else {
			try {
				t = GrDate.cnvStr2Timestamp("9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:ss");
			} catch (Exception e) {
				// 例外をもみ消す
			}
		}

		this.ctrEndDate = t;
	}

	/**
	 * @return ctrRate
	 */
	@Column("ctr_rate")
	public Float getCtrRate() {
		return ctrRate;
	}

	/**
	 * @param ctrRate 設定する ctrRate
	 */
	public void setCtrRate(Float ctrRate) {
		this.ctrRate = ctrRate;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
