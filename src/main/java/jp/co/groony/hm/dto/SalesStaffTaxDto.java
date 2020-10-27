/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author t.obara
 *
 */
@Bean(table="sales_staff_tax")
public class SalesStaffTaxDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2446183313674891674L;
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
	 * スタッフ売上NO
	 */
	private Integer salesStaffNo;
	/**
	 * 登録区分
	 */
	private String registKbn;
	/**
	 * 売上時税対象額
	 */
	private Integer consumptionTaxPrice;
	/**
	 * 売上時商品消費税額
	 */
	private Integer consumptionTax;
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

	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}
	@Column("term_id")
	public String getTermId() {
		return termId;
	}
	public void setTermId(String termId) {
		this.termId = termId;
	}
	@Column("sales_staff_no")
	public Integer getSalesStaffNo() {
		return salesStaffNo;
	}
	public void setSalesStaffNo(Integer salesStaffNo) {
		this.salesStaffNo = salesStaffNo;
	}
	@Column("regist_kbn")
	public String getRegistKbn() {
		return registKbn;
	}
	public void setRegistKbn(String registKbn) {
		this.registKbn = registKbn;
	}
	@Column("consumption_tax_price")
	public Integer getConsumptionTaxPrice() {
		return consumptionTaxPrice;
	}
	public void setConsumptionTaxPrice(Integer consumptionTaxPrice) {
		this.consumptionTaxPrice = consumptionTaxPrice;
	}
	@Column("consumption_tax")
	public Integer getConsumptionTax() {
		return consumptionTax;
	}
	public void setConsumptionTax(Integer consumptionTax) {
		this.consumptionTax = consumptionTax;
	}
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

}
