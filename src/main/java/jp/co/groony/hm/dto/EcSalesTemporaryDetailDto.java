/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="ec_sales_temporary_detail")
public class EcSalesTemporaryDetailDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -6275616745216123254L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private BigDecimal ecstNo;
	/**
	 *
	 */
	private BigDecimal ecstNoSeq;
	/**
	 *
	 */
	private String ecstdGoodsId;
	/**
	 *
	 */
	private String ecstdGoodsName;
	/**
	 *
	 */
	private String ecstdGoodsGroup;
	/**
	 *
	 */
	private String ecstdGoodsGroupName;
	/**
	 *
	 */
	private Integer ecstdAmount;
	/**
	 *
	 */
	private Integer ecstdGoodsPrice;
	/**
	 *
	 */
	private Integer ecstdGoodsTotal;

	/**
	 * 送料無料
	 */
	private boolean ecstdPostageFreeFlg;

	/**
	 *
	 */
	private String ecstdNotes;

	/**
	 * 公開商品コード
	 */
	private String ecstdPublicGoodsCd;

	/**
	 * 消費税率
	 */
	private Double ecstdConsumptionTaxRate;

	/**
	 * 消費税対象額
	 */
	private Integer ecstdConsumptionTaxPrice;

	/**
	 * 消費税額
	 */
	private Integer ecstdConsumptionTax;

	/**
	 * 税区分
	 */
	private String ecstdConsumptionTaxKbn;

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
	 * @return ecstNo
	 */
	@Column("ecst_no")
	public BigDecimal getEcstNo() {
		return ecstNo;
	}

	/**
	 * @param ecstNo セットする ecstNo
	 */
	public void setEcstNo(BigDecimal ecstNo) {
		this.ecstNo = ecstNo;
	}

	/**
	 * @return ecstNoSeq
	 */
	@Column("ecst_no_seq")
	public BigDecimal getEcstNoSeq() {
		return ecstNoSeq;
	}

	/**
	 * @param ecstNoSeq セットする ecstNoSeq
	 */
	public void setEcstNoSeq(BigDecimal ecstNoSeq) {
		this.ecstNoSeq = ecstNoSeq;
	}

	/**
	 * @return ecstdGoodsId
	 */
	@Column("ecstd_goods_id")
	public String getEcstdGoodsId() {
		return ecstdGoodsId;
	}

	/**
	 * @param ecstdGoodsId セットする ecstdGoodsId
	 */
	public void setEcstdGoodsId(String ecstdGoodsId) {
		this.ecstdGoodsId = ecstdGoodsId;
	}

	/**
	 * @return ecstdGoodsName
	 */
	@Column("ecstd_goods_name")
	public String getEcstdGoodsName() {
		return ecstdGoodsName;
	}

	/**
	 * @param ecstdGoodsName セットする ecstdGoodsName
	 */
	public void setEcstdGoodsName(String ecstdGoodsName) {
		this.ecstdGoodsName = ecstdGoodsName;
	}

	/**
	 * @return ecstdGoodsGroup
	 */
	@Column("ecstd_goods_group")
	public String getEcstdGoodsGroup() {
		return ecstdGoodsGroup;
	}

	/**
	 * @param ecstdGoodsGroup セットする ecstdGoodsGroup
	 */
	public void setEcstdGoodsGroup(String ecstdGoodsGroup) {
		this.ecstdGoodsGroup = ecstdGoodsGroup;
	}

	/**
	 * @return ecstdGoodsGroupName
	 */
	@Column("ecstd_goods_group_name")
	public String getEcstdGoodsGroupName() {
		return ecstdGoodsGroupName;
	}

	/**
	 * @param ecstdGoodsGroupName セットする ecstdGoodsGroupName
	 */
	public void setEcstdGoodsGroupName(String ecstdGoodsGroupName) {
		this.ecstdGoodsGroupName = ecstdGoodsGroupName;
	}

	/**
	 * @return ecstdAmount
	 */
	@Column("ecstd_amount")
	public Integer getEcstdAmount() {
		return ecstdAmount;
	}

	/**
	 * @param ecstdAmount セットする ecstdAmount
	 */
	public void setEcstdAmount(Integer ecstdAmount) {
		this.ecstdAmount = ecstdAmount;
	}

	/**
	 * @return ecstdGoodsPrice
	 */
	@Column("ecstd_goods_price")
	public Integer getEcstdGoodsPrice() {
		return ecstdGoodsPrice;
	}

	/**
	 * @param ecstdGoodsPrice セットする ecstdGoodsPrice
	 */
	public void setEcstdGoodsPrice(Integer ecstdGoodsPrice) {
		this.ecstdGoodsPrice = ecstdGoodsPrice;
	}

	/**
	 * @return ecstdGoodsTotal
	 */
	@Column("ecstd_goods_total")
	public Integer getEcstdGoodsTotal() {
		return ecstdGoodsTotal;
	}

	/**
	 * @param ecstdGoodsTotal セットする ecstdGoodsTotal
	 */
	public void setEcstdGoodsTotal(Integer ecstdGoodsTotal) {
		this.ecstdGoodsTotal = ecstdGoodsTotal;
	}

	/**
	 * @return ecstdPostageFreeFlg
	 */
	public boolean isEcstdPostageFreeFlg() {
		return ecstdPostageFreeFlg;
	}

	/**
	 * @param ecstdPostageFreeFlg セットする ecstdPostageFreeFlg
	 */
	public void setEcstdPostageFreeFlg(boolean ecstdPostageFreeFlg) {
		this.ecstdPostageFreeFlg = ecstdPostageFreeFlg;
	}

	/**
	 * @return ecstdNotes
	 */
	@Column("ecstd_notes")
	public String getEcstdNotes() {
		return ecstdNotes;
	}

	/**
	 * @param ecstdNotes セットする ecstdNotes
	 */
	public void setEcstdNotes(String ecstdNotes) {
		this.ecstdNotes = ecstdNotes;
	}

	/**
	 * @return ecstdPublicGoodsCd
	 */
	public String getEcstdPublicGoodsCd() {
		return ecstdPublicGoodsCd;
	}

	/**
	 * @param ecstdPublicGoodsCd セットする ecstdPublicGoodsCd
	 */
	public void setEcstdPublicGoodsCd(String ecstdPublicGoodsCd) {
		this.ecstdPublicGoodsCd = ecstdPublicGoodsCd;
	}

	/**
	 * @return ecstdConsumptionTaxRate
	 */
	@Column("ecstd_consumption_tax_rate")
	public Double getEcstdConsumptionTaxRate() {
		return ecstdConsumptionTaxRate;
	}

	/**
	 * @param ecstdConsumptionTaxRate セットする ecstdConsumptionTaxRate
	 */
	public void setEcstdConsumptionTaxRate(Double ecstdConsumptionTaxRate) {
		this.ecstdConsumptionTaxRate = ecstdConsumptionTaxRate;
	}

	/**
	 * @return ecstdConsumptionTaxPrice
	 */
	@Column("ecstd_consumption_tax_price")
	public Integer getEcstdConsumptionTaxPrice() {
		return ecstdConsumptionTaxPrice;
	}

	/**
	 * @param ecstdConsumptionTaxPrice セットする ecstdConsumptionTaxPrice
	 */
	public void setEcstdConsumptionTaxPrice(Integer ecstdConsumptionTaxPrice) {
		this.ecstdConsumptionTaxPrice = ecstdConsumptionTaxPrice;
	}

	/**
	 * @return ecstdConsumptionTax
	 */
	@Column("ecstd_consumption_tax")
	public Integer getEcstdConsumptionTax() {
		return ecstdConsumptionTax;
	}

	/**
	 * @param ecstdConsumptionTax セットする ecstdConsumptionTax
	 */
	public void setEcstdConsumptionTax(Integer ecstdConsumptionTax) {
		this.ecstdConsumptionTax = ecstdConsumptionTax;
	}

	/**
	 * @return ecstdConsumptionTaxKbn
	 */
	@Column("ecstd_consumption_tax_kbn")
	public String getEcstdConsumptionTaxKbn() {
		return ecstdConsumptionTaxKbn;
	}

	/**
	 * @param ecstdConsumptionTaxKbn セットする ecstdConsumptionTaxKbn
	 */
	public void setEcstdConsumptionTaxKbn(String ecstdConsumptionTaxKbn) {
		this.ecstdConsumptionTaxKbn = ecstdConsumptionTaxKbn;
	}

}
