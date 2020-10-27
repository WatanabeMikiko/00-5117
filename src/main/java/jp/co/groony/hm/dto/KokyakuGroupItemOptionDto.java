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
@Bean(table="kokyaku_group_item_option")
public class KokyakuGroupItemOptionDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4174375300636724998L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer kokyakuGroupCode;

	/**
	 * 表示ラベル
	 */
	private String label;

	/**
	 * 値
	 */
	private String value;

	/**
	 *
	 */
	private Integer kgiItemCd;

	/**
	 * コンストラクタ
	 */
	public KokyakuGroupItemOptionDto() {
		super();
	}

	/**
	 * コンストラクタ
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param rowNo
	 * @param kokyakuGroupItemDtoItems
	 */
	public KokyakuGroupItemOptionDto(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd, String value, String label) {
		super();
		this.companyCd = companyCd;
		this.kokyakuGroupCode = kokyakuGroupCode;
		this.kgiItemCd = kgiItemCd;
		this.value = value;
		this.label = label;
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
	 * @return label
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * @param label セットする label
	 */
	public void setLabel(String label) {
		this.label = label;
	}

	/**
	 * @return value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * @param value セットする value
	 */
	public void setValue(String value) {
		this.value = value;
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
