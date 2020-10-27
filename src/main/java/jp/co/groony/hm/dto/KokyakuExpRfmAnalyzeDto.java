
/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 顧客マスタ拡張Dao(RFM分析用)
 * @author shirokawa
 * 
 */
public class KokyakuExpRfmAnalyzeDto extends KokyakuDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5542975757741654883L;

	/**
	 * RFMグループコード
	 */
	private Integer kyaexrfmaRfgCd;
	
	/**
	 * R値（本日と最新購入日の差）
	 */
	private Integer kyaexrfmaRValue;
	
	/**
	 * 最新購入日
	 */
	private Timestamp kyaexrfmaLastSalOpenDate;
	
	/**
	 * F値・購入回数（RFM分析期間中）
	 */
	private Integer kyaexrfmaPurchaseFrequency;
	
	/**
	 * 購入金額（RFM分析期間中）
	 */
	private Integer kyaexrfmaPurchasingPrice;
	
	/**
	 * 購入回数（累計）
	 */
	private Integer kyaexrfmaPurchaseFrequencyTotal;
	
	/**
	 * 購入金額（累計）
	 */
	private Integer kyaexrfmaPurchasingPriceTotal;

	/**
	 * 年代種別コード
	 */
	private String consumerKbnCd;

	/**
	 * @return kyaexrfmaLastSalOpenDate
	 */
	public Timestamp getKyaexrfmaLastSalOpenDate() {
		return kyaexrfmaLastSalOpenDate;
	}

	/**
	 * @param kyaexrfmaLastSalOpenDate 設定する kyaexrfmaLastSalOpenDate
	 */
	public void setKyaexrfmaLastSalOpenDate(Timestamp kyaexrfmaLastSalOpenDate) {
		this.kyaexrfmaLastSalOpenDate = kyaexrfmaLastSalOpenDate;
	}

	/**
	 * @return kyaexrfmaPurchaseFrequency
	 */
	public Integer getKyaexrfmaPurchaseFrequency() {
		return kyaexrfmaPurchaseFrequency;
	}

	/**
	 * @param kyaexrfmaPurchaseFrequency 設定する kyaexrfmaPurchaseFrequency
	 */
	public void setKyaexrfmaPurchaseFrequency(Integer kyaexrfmaPurchaseFrequency) {
		this.kyaexrfmaPurchaseFrequency = kyaexrfmaPurchaseFrequency;
	}

	/**
	 * @return kyaexrfmaPurchaseFrequencyTotal
	 */
	public Integer getKyaexrfmaPurchaseFrequencyTotal() {
		return kyaexrfmaPurchaseFrequencyTotal;
	}

	/**
	 * @param kyaexrfmaPurchaseFrequencyTotal 設定する kyaexrfmaPurchaseFrequencyTotal
	 */
	public void setKyaexrfmaPurchaseFrequencyTotal(
			Integer kyaexrfmaPurchaseFrequencyTotal) {
		this.kyaexrfmaPurchaseFrequencyTotal = kyaexrfmaPurchaseFrequencyTotal;
	}

	/**
	 * @return kyaexrfmaPurchasingPrice
	 */
	public Integer getKyaexrfmaPurchasingPrice() {
		return kyaexrfmaPurchasingPrice;
	}

	/**
	 * @param kyaexrfmaPurchasingPrice 設定する kyaexrfmaPurchasingPrice
	 */
	public void setKyaexrfmaPurchasingPrice(Integer kyaexrfmaPurchasingPrice) {
		this.kyaexrfmaPurchasingPrice = kyaexrfmaPurchasingPrice;
	}

	/**
	 * @return kyaexrfmaPurchasingPriceTotal
	 */
	public Integer getKyaexrfmaPurchasingPriceTotal() {
		return kyaexrfmaPurchasingPriceTotal;
	}

	/**
	 * @param kyaexrfmaPurchasingPriceTotal 設定する kyaexrfmaPurchasingPriceTotal
	 */
	public void setKyaexrfmaPurchasingPriceTotal(
			Integer kyaexrfmaPurchasingPriceTotal) {
		this.kyaexrfmaPurchasingPriceTotal = kyaexrfmaPurchasingPriceTotal;
	}

	/**
	 * @return kyaexrfmaRValue
	 */
	public Integer getKyaexrfmaRValue() {
		return kyaexrfmaRValue;
	}

	/**
	 * @param kyaexrfmaRValue 設定する kyaexrfmaRValue
	 */
	public void setKyaexrfmaRValue(Integer kyaexrfmaRValue) {
		this.kyaexrfmaRValue = kyaexrfmaRValue;
	}

	/**
	 * @return kyaexrfmaRfgCd
	 */
	public Integer getKyaexrfmaRfgCd() {
		return kyaexrfmaRfgCd;
	}

	/**
	 * @param kyaexrfmaRfgCd 設定する kyaexrfmaRfgCd
	 */
	public void setKyaexrfmaRfgCd(Integer kyaexrfmaRfgCd) {
		this.kyaexrfmaRfgCd = kyaexrfmaRfgCd;
	}

	/**
	 * @return consumerKbnCd
	 */
	public String getConsumerKbnCd() {
		return consumerKbnCd;
	}

	/**
	 * @param consumerKbnCd セットする consumerKbnCd
	 */
	public void setConsumerKbnCd(String consumerKbnCd) {
		this.consumerKbnCd = consumerKbnCd;
	}
	
}
