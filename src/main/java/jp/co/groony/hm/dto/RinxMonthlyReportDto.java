package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * RINX専用月報テーブルDTO
 * @author t.kitagawa
 *
 */
@Bean(table="rinx_monthly_report")
public class RinxMonthlyReportDto implements Serializable {

	/** serialVersionUID */
	private static final long serialVersionUID = -2389503134479465986L;

	/** 会社コード */
	private Integer companyCd;

	/** 店舗コード */
	private Integer officeCd;

	/** 営業月 */
	private String openMonth;

	/** 備考 */
	private String remarks;

	/** 登録ユーザ */
	private String regUser;

	/** 登録日付 */
	private Timestamp regDate;

	/** 更新ユーザ */
	private String updUser;

	/** 更新日付 */
	private Timestamp updDate;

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
	 * @return remarks
	 */
	@Column("remarks")
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @param remarks セットする remarks
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}
}
