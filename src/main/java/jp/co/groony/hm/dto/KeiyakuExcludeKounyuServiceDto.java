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
@Bean(table="keiyaku_exclude_kounyu_service")
public class KeiyakuExcludeKounyuServiceDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4853634495729836206L;
	/**
	 *
	 */
	private Integer khCd;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private String serviceCd;

	/**
	 *
	 */
	private Timestamp regDate;

	/**
	 * @return khCd
	 */
	@Column("kh_cd")
	public Integer getKhCd() {
		return khCd;
	}

	/**
	 * @param khCd セットする khCd
	 */
	public void setKhCd(Integer khCd) {
		this.khCd = khCd;
	}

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
	 * @return serviceCd
	 */
	@Column("service_cd")
	public String getServiceCd() {
		return serviceCd;
	}

	/**
	 * @param serviceCd セットする serviceCd
	 */
	public void setServiceCd(String serviceCd) {
		this.serviceCd = serviceCd;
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

}
