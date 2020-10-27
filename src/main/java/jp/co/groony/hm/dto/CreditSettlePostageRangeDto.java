/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット：商品金額別の送料
 *
 * @author h.ikemoto
 *
 */
@Bean(table="credit_settle_postage_range")
public class CreditSettlePostageRangeDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4106626870999614317L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer csprPostageCd;
	/**
	 *
	 */
	private Integer csprFromMoney;
	/**
	 *
	 */
	private Integer csprToMoney;
	/**
	 *
	 */
	private Integer csprPostage;
	/**
	 *
	 */
	private String csprPostageKbn;

	/**
	 * 都道府県別送料
	 */
	private List<CreditSettlePostageAreaDto> creditSettlePostageAreaDtoList;

	/**
	 * @param csprPostageKbn
	 */
	public CreditSettlePostageRangeDto() {
		super();
		this.csprPostageKbn = "0";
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
	 * @return csprPostageCd
	 */
	@Column("cspr_postage_cd")
	public Integer getCsprPostageCd() {
		return csprPostageCd;
	}

	/**
	 * @param csprPostageCd セットする csprPostageCd
	 */
	public void setCsprPostageCd(Integer csprPostageCd) {
		this.csprPostageCd = csprPostageCd;
	}

	/**
	 * @return csprFromMoney
	 */
	@Column("cspr_from_money")
	public Integer getCsprFromMoney() {
		return csprFromMoney;
	}

	/**
	 * @param csprFromMoney セットする csprFromMoney
	 */
	public void setCsprFromMoney(Integer csprFromMoney) {
		this.csprFromMoney = csprFromMoney;
	}

	/**
	 * @return csprToMoney
	 */
	@Column("cspr_to_money")
	public Integer getCsprToMoney() {
		return csprToMoney;
	}

	/**
	 * @param csprToMoney セットする csprToMoney
	 */
	public void setCsprToMoney(Integer csprToMoney) {
		this.csprToMoney = csprToMoney;
	}

	/**
	 * @return csprPostage
	 */
	@Column("cspr_postage")
	public Integer getCsprPostage() {
		return csprPostage;
	}

	/**
	 * @param csprPostage セットする csprPostage
	 */
	public void setCsprPostage(Integer csprPostage) {
		this.csprPostage = csprPostage;
	}

	/**
	 * @return csprPostageKbn
	 */
	public String getCsprPostageKbn() {
		return csprPostageKbn;
	}

	/**
	 * @param csprPostageKbn セットする csprPostageKbn
	 */
	public void setCsprPostageKbn(String csprPostageKbn) {
		this.csprPostageKbn = csprPostageKbn;
	}

	/**
	 * @return creditSettlePostageAreaDtoList
	 */
	public List<CreditSettlePostageAreaDto> getCreditSettlePostageAreaDtoList() {
		return creditSettlePostageAreaDtoList;
	}

	/**
	 * @param creditSettlePostageAreaDtoList セットする creditSettlePostageAreaDtoList
	 */
	public void setCreditSettlePostageAreaDtoList(
			List<CreditSettlePostageAreaDto> creditSettlePostageAreaDtoList) {
		this.creditSettlePostageAreaDtoList = creditSettlePostageAreaDtoList;
	}


}
