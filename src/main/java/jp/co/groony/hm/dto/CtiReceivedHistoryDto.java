/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 着信履歴DTO
 * @author shirokawa
 */
@Bean(table="cti_received_history")
public class CtiReceivedHistoryDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7364760588344792177L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * 着信日時
	 */
	private Timestamp crhRecieveTime;
	/**
	 * 発信元電話番号
	 */
	private String crhRecieveSrcTel;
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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return crhRecieveTime
	 */
	@Column("crh_recieve_time")
	public Timestamp getCrhRecieveTime() {
		return crhRecieveTime;
	}

	/**
	 * @param crhRecieveTime セットする crhRecieveTime
	 */
	public void setCrhRecieveTime(Timestamp crhRecieveTime) {
		this.crhRecieveTime = crhRecieveTime;
	}

	/**
	 * @return crhRecieveSrcTel
	 */
	@Column("crh_recieve_src_tel")
	public String getCrhRecieveSrcTel() {
		return crhRecieveSrcTel;
	}

	/**
	 * @param crhRecieveSrcTel セットする crhRecieveSrcTel
	 */
	public void setCrhRecieveSrcTel(String crhRecieveSrcTel) {
		this.crhRecieveSrcTel = crhRecieveSrcTel;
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

}
