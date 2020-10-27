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
@Bean(table="print_regular_type1")
public class PrintRegularType1Dto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1255818174373187151L;

	/**
	 * 
	 */
	private String prt1No;

	/**
	 * 
	 */
	private String prt1Name;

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
	 * @return prt1No
	 */
	@Column("prt1_no")
	public String getPrt1No() {
		return prt1No;
	}

	/**
	 * @param prt1No 設定する prt1No
	 */
	public void setPrt1No(String prt1No) {
		this.prt1No = prt1No;
	}

	/**
	 * @return prt1Name
	 */
	@Column("prt1_name")
	public String getPrt1Name() {
		return prt1Name;
	}

	/**
	 * @param prt1Name 設定する prt1Name
	 */
	public void setPrt1Name(String prt1Name) {
		this.prt1Name = prt1Name;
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
	 * @param updDate 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
