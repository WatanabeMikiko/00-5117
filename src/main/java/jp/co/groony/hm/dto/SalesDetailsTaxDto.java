/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上明細消費税
 * @author mcea-yamada
 *
 */
@Bean(table="sales_details_tax")
public class SalesDetailsTaxDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6356099980550446515L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * レシート番号
	 */
	private Integer salesNo;

	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;

	/**
	 * 売上時商品消費税率
	 */
	private Double consumptionTaxRate;

	/**
	 * 売上時税対象額
	 */
	private Integer consumptionTaxPrice;

	/**
	 * 売上時商品消費税額
	 */
	private Integer consumptionTax;

	/**
	 * 売上時税区分(0:税込 1:税抜 2:非課税)
	 */
	private String consumptionTaxKbn;

	/**
	 * 軽減税率フラグ 軽減税率:true、軽減税率以外:false
	 */
	private boolean vatReliefFlag;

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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo セットする salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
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

	/**
	 * @return consumptionTaxRate
	 */
	@Column("consumption_tax_rate")
	public Double getConsumptionTaxRate() {
		return consumptionTaxRate;
	}

	/**
	 * @param consumptionTaxRate セットする consumptionTaxRate
	 */
	public void setConsumptionTaxRate(Double consumptionTaxRate) {
		this.consumptionTaxRate = consumptionTaxRate;
	}

	/**
	 * @return consumptionTaxPrice
	 */
	@Column("consumption_tax_price")
	public Integer getConsumptionTaxPrice() {
		return consumptionTaxPrice;
	}

	/**
	 * @param consumptionTaxPrice セットする consumptionTaxPrice
	 */
	public void setConsumptionTaxPrice(Integer consumptionTaxPrice) {
		this.consumptionTaxPrice = consumptionTaxPrice;
	}

	/**
	 * @return consumptionTax
	 */
	@Column("consumption_tax")
	public Integer getConsumptionTax() {
		return consumptionTax;
	}

	/**
	 * @param consumptionTax セットする consumptionTax
	 */
	public void setConsumptionTax(Integer consumptionTax) {
		this.consumptionTax = consumptionTax;
	}

	/**
	 * @return consumptionTaxKbn
	 */
	@Column("consumption_tax_kbn")
	public String getConsumptionTaxKbn() {
		return consumptionTaxKbn;
	}

	/**
	 * @param consumptionTaxKbn セットする consumptionTaxKbn
	 */
	public void setConsumptionTaxKbn(String consumptionTaxKbn) {
		this.consumptionTaxKbn = consumptionTaxKbn;
	}

	/**
	 * @return vatReliefFlag
	 */
	public boolean isVatReliefFlag() {
		return vatReliefFlag;
	}

	/**
	 * @param vatReliefFlag セットする vatReliefFlag
	 */
	public void setVatReliefFlag(boolean vatReliefFlag) {
		this.vatReliefFlag = vatReliefFlag;
	}
}
