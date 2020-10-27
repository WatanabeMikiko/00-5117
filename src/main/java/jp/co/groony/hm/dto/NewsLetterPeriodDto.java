/**
 * @author shimajiri;2010/12/16
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * ニュースレター配信期間 Dto
 * @author shimajiri
 *
 */
@Bean(table="news_letter_period")
public class NewsLetterPeriodDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 2500438469074749862L;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private int tenpoGroupNo;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private Timestamp psmNewsLetterStart;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private Timestamp psmNewsLetterEnd;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private int companyCd;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private String regUser;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private Timestamp regDate;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private String updUser;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private Timestamp timestamp;
	/**
	 * 
	 * @author shimajiri;2010/12/16
	 */
	private Integer syncNo;

	/**
	 * @author shimajiri;2010/12/16
	 * @return tenpoGroupNo
	 */
	@Column("tenpo_group_no")
	public int getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(int tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return psmNewsLetterStart
	 */
	@Column("psm_news_letter_start")
	public Timestamp getPsmNewsLetterStart() {
		return psmNewsLetterStart;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param psmNewsLetterStart セットする psmNewsLetterStart
	 */
	public void setPsmNewsLetterStart(Timestamp psmNewsLetterStart) {
		this.psmNewsLetterStart = psmNewsLetterStart;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return psmNewsLetterEnd
	 */
	@Column("psm_news_letter_end")
	public Timestamp getPsmNewsLetterEnd() {
		return psmNewsLetterEnd;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param psmNewsLetterEnd セットする psmNewsLetterEnd
	 */
	public void setPsmNewsLetterEnd(Timestamp psmNewsLetterEnd) {
		this.psmNewsLetterEnd = psmNewsLetterEnd;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp updDate) {
		this.timestamp = updDate;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @return syncNo
	 */
	@Column("sync_no")
	public Integer getSyncNo() {
		return syncNo;
	}

	/**
	 * @author shimajiri;2010/12/16
	 * @param syncNo セットする syncNo
	 */
	public void setSyncNo(Integer syncNo) {
		this.syncNo = syncNo;
	}

}
