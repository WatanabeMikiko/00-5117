/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 職種別一人当たり客数 DTO
 * @author shirokawa
 *
 */
@Bean(table="customer_per_job")
public class CustomerPerJobDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 5662563628903301051L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 職種番号
	 */
	private Integer cpjJobNo;

	/**
	 * 職種名
	 */
	private String cpjJobName;

	/**
	 * 対応客限度数
	 */
	private Integer cpjLimit;

	/**
	 * 表示順序
	 */
	private Integer cpjDispOrder;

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
	 * オフィスコード
	 */
	private Integer officeCd;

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
	 * @return cpjJobNo
	 */
	@Column("cpj_job_no")
	public Integer getCpjJobNo() {
		return cpjJobNo;
	}

	/**
	 * @param cpjJobNo 設定する cpjJobNo
	 */
	public void setCpjJobNo(Integer cpjJobNo) {
		this.cpjJobNo = cpjJobNo;
	}

	/**
	 * @return cpjJobName
	 */
	@Column("cpj_job_name")
	public String getCpjJobName() {
		return cpjJobName;
	}

	/**
	 * @param cpjJobName 設定する cpjJobName
	 */
	public void setCpjJobName(String cpjJobName) {
		this.cpjJobName = cpjJobName;
	}

	/**
	 * @return cpjLimit
	 */
	@Column("cpj_limit")
	public Integer getCpjLimit() {
		return cpjLimit;
	}

	/**
	 * @param cpjLimit 設定する cpjLimit
	 */
	public void setCpjLimit(Integer cpjLimit) {
		this.cpjLimit = cpjLimit;
	}

	/**
	 * @return cpjDispOrder
	 */
	@Column("cpj_disp_order")
	public Integer getCpjDispOrder() {
		return cpjDispOrder;
	}

	/**
	 * @param cpjDispOrder 設定する cpjDispOrder
	 */
	public void setCpjDispOrder(Integer cpjDispOrder) {
		this.cpjDispOrder = cpjDispOrder;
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

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

}
