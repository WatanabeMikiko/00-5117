package jp.co.groony.hm.dto;

import java.io.Serializable;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * クレジット決済画面への遷移情報(ROBOTPAYMENT）
 *
 * @author h.watanabe
 *
 */
@Bean(table="credit_settle_acting_info_robot_payment")
public class CreditSettleActingInfoRobotPaymentDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1041533513175397625L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 決済URL
	 */
	private String csairpSettleUrl;
	/**
	 * 契約時の店舗ID
	 */
	private String csairpContractCode;
	/**
	 * 決済金額上限(契約時指定なければ100000円)
	 */
	private Integer upperLimitTotalAmount;
	/**
	 * 決済金額下限(契約時指定なければ1000円)
	 */
	private Integer LowerLimitTotalAmount;
	/**
	 * 3Dセキュア利用（ROBOTPAYMENT）
	 */
	private Boolean csairpUse3dsecure;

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
	 * @return csairpSettleUrl
	 */
	@Column("csairp_settle_url")
	public String getCsairpSettleUrl() {
		return csairpSettleUrl;
	}

	/**
	 * @param csairpSettleUrl セットする csairpSettleUrl
	 */
	public void setCsairpSettleUrl(String csairpSettleUrl) {
		this.csairpSettleUrl = csairpSettleUrl;
	}

	/**
	 * @return csairpContractCode
	 */
	@Column("csairp_contract_code")
	public String getCsairpContractCode() {
		return csairpContractCode;
	}

	/**
	 * @param csairpContractCode セットする csairpContractCode
	 */
	public void setCsairpContractCode(String csairpContractCode) {
		this.csairpContractCode = csairpContractCode;
	}

	/**
	 * @return upperLimitTotalAmount
	 */
	@Column("upper_limit_total_amount")
	public Integer getUpperLimitTotalAmount() {
		return upperLimitTotalAmount;
	}

	/**
	 * @param upperLimitTotalAmount セットする upperLimitTotalAmount
	 */
	public void setUpperLimitTotalAmount(Integer upperLimitTotalAmount) {
		this.upperLimitTotalAmount = upperLimitTotalAmount;
	}

	/**
	 * @return lowerLimitTotalAmount
	 */
	@Column("lower_limit_total_amount")
	public Integer getLowerLimitTotalAmount() {
		return LowerLimitTotalAmount;
	}

	/**
	 * @param lowerLimitTotalAmount セットする lowerLimitTotalAmount
	 */
	public void setLowerLimitTotalAmount(Integer lowerLimitTotalAmount) {
		LowerLimitTotalAmount = lowerLimitTotalAmount;
	}

	/**
	 * @return csairpUse3dsecure
	 */
	public Boolean getCsairpUse3dsecure() {
		return csairpUse3dsecure;
	}

	/**
	 * @param csairpUse3dsecure セットする csairpUse3dsecure
	 */
	public void setCsairpUse3dsecure(Boolean csairpUse3dsecure) {
		this.csairpUse3dsecure = csairpUse3dsecure;
	}
}
