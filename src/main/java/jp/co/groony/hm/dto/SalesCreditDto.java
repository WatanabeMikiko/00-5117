/**
 * 支払い電子マネー・クレジットカード
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 支払い電子マネー・クレジットカード Dto
 *
 * @author abe
 *
 */
@Bean(table="sales_credit")
public class SalesCreditDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -9196560216236531542L;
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
	 * カード種類コード
	 */
	private Integer cardTypeCd;
	/**
	 * 預かり金
	 */
	private Integer deposit;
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
	private Timestamp timestamp;
	/**
	 * カード名
	 */
	private String cardName;

	// 	  20140701 ADD T.Ohuchi
	/**
	 * ブランド
	 */
	private String cardBrand;

	/**
	 * カード複数連番
	 */
	private Integer cardMultipleCd;

	/**
	 * 表示順
	 */
	private Integer dispOrder;

	/**
	 * 支払割合
	 */
	private Float paymentRate;

	/**
	 * 最大支払割合
	 */
	private Boolean maxPaymentRateFlg;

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
	 * @return cardTypeCd
	 */
	@Column("card_type_cd")
	public Integer getCardTypeCd() {
		return cardTypeCd;
	}

	/**
	 * @param cardTypeCd セットする cardTypeCd
	 */
	public void setCardTypeCd(Integer cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}

	/**
	 * @return deposit
	 */
	public Integer getDeposit() {
		return deposit;
	}

	/**
	 * @param deposit セットする deposit
	 */
	public void setDeposit(Integer deposit) {
		this.deposit = deposit;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return cardName
	 */
	@Column("card_name")
	public String getCardName() {
		return cardName;
	}

	/**
	 * @param cardName セットする cardName
	 */
	public void setCardName(String cardName) {
		this.cardName = cardName;
	}

	/**
	 * @return cardBrand
	 */
	@Column("card_brand")
	public String getCardBrand() {
		return cardBrand;
	}

	/**
	 * @param cardBrand セットする cardBrand
	 */
	public void setCardBrand(String cardBrand) {
		this.cardBrand = cardBrand;
	}
	/**
	 * @return cardMultipleCd
	 */
	@Column("card_multiple_cd")
	public Integer getCardMultipleCd() {
		return cardMultipleCd;
	}

	/**
	 * @param cardMultipleCd セットする cardMultipleCd
	 */
	public void setCardMultipleCd(Integer cardMultipleCd) {
		this.cardMultipleCd = cardMultipleCd;
	}

	/**
	 * @return dispOrder
	 */
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return paymentRate
	 */
	public Float getPaymentRate() {
		return paymentRate;
	}

	/**
	 * @param paymentRate セットする paymentRate
	 */
	public void setPaymentRate(Float paymentRate) {
		this.paymentRate = paymentRate;
	}

	/**
	 * @return maxPaymentRateFlg
	 */
	public Boolean isMaxPaymentRateFlg() {
		return maxPaymentRateFlg;
	}

	/**
	 * @param maxPaymentRateFlg セットする maxPaymentRateFlg
	 */
	public void setMaxPaymentRateFlg(Boolean maxPaymentRateFlg) {
		this.maxPaymentRateFlg = maxPaymentRateFlg;
	}
}
