/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット：都道府県別の送料
 *
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_postage_area")
public class CreditSettlePostageAreaDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6665035125367117406L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer cspaPostageCd;
	/**
	 *
	 */
	private String cspaAddCd;
	/**
	 *
	 */
	private Integer cspaPostage;

	/**
	 * 都道府県名
	 */
	private String cspaAddName;

	/**
	 * 東北、関東、信越などのエリアコード
	 */
	private Integer cspaLocalAreaCd;

	/**
	 * 東北、関東、信越などのエリア名
	 */
	private String cspaLocalAreaName;

	/**
	 *
	 */
	public CreditSettlePostageAreaDto clone() {

		CreditSettlePostageAreaDto dto = new CreditSettlePostageAreaDto();

		dto.setCompanyCd(this.companyCd);
		dto.setCspaPostageCd(this.cspaPostageCd);
		dto.setCspaAddCd(this.cspaAddCd);
		dto.setCspaPostage(this.cspaPostage);
		dto.setCspaAddName(this.cspaAddName);
		dto.setCspaLocalAreaCd(this.cspaLocalAreaCd);
		dto.setCspaLocalAreaName(this.cspaLocalAreaName);

		return dto;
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
	 * @return cspaPostageCd
	 */
	@Column("cspa_postage_cd")
	public Integer getCspaPostageCd() {
		return cspaPostageCd;
	}

	/**
	 * @param cspaPostageCd セットする cspaPostageCd
	 */
	public void setCspaPostageCd(Integer cspaPostageCd) {
		this.cspaPostageCd = cspaPostageCd;
	}

	/**
	 * @return cspaAddCd
	 */
	@Column("cspa_add_cd")
	public String getCspaAddCd() {
		return cspaAddCd;
	}

	/**
	 * @param cspaAddCd セットする cspaAddCd
	 */
	public void setCspaAddCd(String cspaAddCd) {
		this.cspaAddCd = cspaAddCd;
	}

	/**
	 * @return cspaPostage
	 */
	@Column("cspa_postage")
	public Integer getCspaPostage() {
		return cspaPostage;
	}

	/**
	 * @param cspaPostage セットする cspaPostage
	 */
	public void setCspaPostage(Integer cspaPostage) {
		this.cspaPostage = cspaPostage;
	}

	/**
	 * @return cspaAddName
	 */
	public String getCspaAddName() {
		return cspaAddName;
	}

	/**
	 * @param cspaAddName セットする cspaAddName
	 */
	public void setCspaAddName(String cspaAddName) {
		this.cspaAddName = cspaAddName;
	}

	/**
	 * @return cspaLocalAreaName
	 */
	public String getCspaLocalAreaName() {
		return cspaLocalAreaName;
	}

	/**
	 * @param cspaLocalAreaName セットする cspaLocalAreaName
	 */
	public void setCspaLocalAreaName(String cspaLocalAreaName) {
		this.cspaLocalAreaName = cspaLocalAreaName;
	}

	/**
	 * @return cspaLocalAreaCd
	 */
	public Integer getCspaLocalAreaCd() {
		return cspaLocalAreaCd;
	}

	/**
	 * @param cspaLocalAreaCd セットする cspaLocalAreaCd
	 */
	public void setCspaLocalAreaCd(Integer cspaLocalAreaCd) {
		this.cspaLocalAreaCd = cspaLocalAreaCd;
	}



}
