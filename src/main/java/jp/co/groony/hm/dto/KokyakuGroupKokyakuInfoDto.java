/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="kokyaku_group_kokyaku_info")
public class KokyakuGroupKokyakuInfoDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4185176624271616490L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer kokyakuGroupCode;
	/**
	 *
	 */
	private Integer kokyakuCd;
	/**
	 *
	 */
	private String itemValue;

	/**
	 *
	 */
	private Integer kgiItemCd;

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
	 * @return kokyakuGroupCode
	 */
	@Column("kokyaku_group_code")
	public Integer getKokyakuGroupCode() {
		return kokyakuGroupCode;
	}

	/**
	 * @param kokyakuGroupCode セットする kokyakuGroupCode
	 */
	public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
		this.kokyakuGroupCode = kokyakuGroupCode;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return itemValue
	 */
	@Column("item_value")
	public String getItemValue() {
		return itemValue;
	}

	/**
	 * @param itemValue セットする itemValue
	 */
	public void setItemValue(String itemValue) {
		this.itemValue = itemValue;
	}

	/**
	 * @return kgiItemCd
	 */
	public Integer getKgiItemCd() {
		return kgiItemCd;
	}

	/**
	 * @param kgiItemCd セットする kgiItemCd
	 */
	public void setKgiItemCd(Integer kgiItemCd) {
		this.kgiItemCd = kgiItemCd;
	}

}
