/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="ec_sales_temporary")
public class EcSalesTemporaryDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4200973490819583812L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private BigDecimal ecstNo;
	/**
	 *
	 */
	private Timestamp ecstSalesDate;
	/**
	 *
	 */
	private String ecstConsumerKbn;
	/**
	 *
	 */
	private Integer ecstKokyakuCd;
	/**
	 *
	 */
	private String ecstKyaNameSei;
	/**
	 *
	 */
	private String ecstKyaNameMei;
	/**
	 *
	 */
	private String ecstKyaFurigana;
	/**
	 *
	 */
	private String ecstKaiinNo;
	/**
	 *
	 */
	private String ecstKyaMailAddress;
	/**
	 *
	 */
	private String ecstKyaTel1;
	/**
	 *
	 */
	private String ecstKyaMTel1;
	/**
	 *
	 */
	private String ecstKyaAddCd;
	/**
	 *
	 */
	private String ecstKyaPostNo1;
	/**
	 *
	 */
	private String ecstKyaAddress1;
	/**
	 *
	 */
	private String ecstKyaAddress2;
	/**
	 *
	 */
	private String ecstKyaAddress3;
	/**
	 *
	 */
	private String ecstKyaTantouCd;
	/**
	 *
	 */
	private String ecstKyaTantouName;
	/**
	 *
	 */
	private Integer ecstSubtotal;
	/**
	 *
	 */
	private Integer ecstTotal;
	/**
	 *
	 */
	private Integer ecstFee;
	/**
	 *
	 */
	private Integer ecstPostage;
	/**
	 *
	 */
	private String ecstMethodCd;
	/**
	 *
	 */
	private String ecstMethodName;
	/**
	 *
	 */
	private Integer ecstPostageCd;
	/**
	 *
	 */
	private String cspDeliveryCompanyName;
	/**
	 *
	 */
	private Integer officeCd;

	/**
	 * 状態
	 */
	private String ecstStatus;

	/**
	 * 決済手数料区分
	 */
	private Integer ecstFeeKbn;

	/**
	 * 送料区分
	 */
	private Integer ecstPostageKbn;

	/**
	 * 全ての商品が送料無料ならばtrue
	 */
	private boolean ecstGdPostageFreeFlg;

	/**
	 * アクティブ
	 */
	private boolean ecstActiveFlg;

	/**
	 * 備考
	 */
	private String ecstNotes;

	/**
	 * 消費税額
	 */
	private Integer ecstConsumptionTax;

	/**
	 * 配送完了フラグ
	 */
	private boolean deliveryCompleteFlg;

	/**
	 * 売上計上フラグ
	 */
	private boolean salesAccountCompleteFlg;


/**
 * 以下、DB以外の項目
 */
	/**
	 * 顧客区分
	 */
	private String kyaKbn;

	/**
	 * 取消
	 */
	private boolean delflg;

	/**
	 * 顧客名
	 */
	private String ecstKyaNameCut;

	/**
	 * 配送会社名
	 */
	private String cspDeliveryCompanyNameCut;

	/**
	 * 販売店舗名
	 */
	private String ofNameCut;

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
	 * @return ecstSalesDate
	 */
	@Column("ecst_sales_date")
	public Timestamp getEcstSalesDate() {
		return ecstSalesDate;
	}

	/**
	 * @param ecstSalesDate セットする ecstSalesDate
	 */
	public void setEcstSalesDate(Timestamp ecstSalesDate) {
		this.ecstSalesDate = ecstSalesDate;
	}

	/**
	 * @return ecstConsumerKbn
	 */
	@Column("ecst_consumer_kbn")
	public String getEcstConsumerKbn() {
		return ecstConsumerKbn;
	}

	/**
	 * @param ecstConsumerKbn セットする ecstConsumerKbn
	 */
	public void setEcstConsumerKbn(String ecstConsumerKbn) {
		this.ecstConsumerKbn = ecstConsumerKbn;
	}

	/**
	 * @return ecstKokyakuCd
	 */
	@Column("ecst_kokyaku_cd")
	public Integer getEcstKokyakuCd() {
		return ecstKokyakuCd;
	}

	/**
	 * @param ecstKokyakuCd セットする ecstKokyakuCd
	 */
	public void setEcstKokyakuCd(Integer ecstKokyakuCd) {
		this.ecstKokyakuCd = ecstKokyakuCd;
	}

	/**
	 * @return ecstKyaNameSei
	 */
	@Column("ecst_kya_name_sei")
	public String getEcstKyaNameSei() {
		return ecstKyaNameSei;
	}

	/**
	 * @param ecstKyaNameSei セットする ecstKyaNameSei
	 */
	public void setEcstKyaNameSei(String ecstKyaNameSei) {
		this.ecstKyaNameSei = ecstKyaNameSei;
	}

	/**
	 * @return ecstKyaNameMei
	 */
	@Column("ecst_kya_name_mei")
	public String getEcstKyaNameMei() {
		return ecstKyaNameMei;
	}

	/**
	 * @param ecstKyaNameMei セットする ecstKyaNameMei
	 */
	public void setEcstKyaNameMei(String ecstKyaNameMei) {
		this.ecstKyaNameMei = ecstKyaNameMei;
	}

	/**
	 * @return ecstKyaFurigana
	 */
	@Column("ecst_kya_furigana")
	public String getEcstKyaFurigana() {
		return ecstKyaFurigana;
	}

	/**
	 * @param ecstKyaFurigana セットする ecstKyaFurigana
	 */
	public void setEcstKyaFurigana(String ecstKyaFurigana) {
		this.ecstKyaFurigana = ecstKyaFurigana;
	}

	/**
	 * @return ecstKaiinNo
	 */
	@Column("ecst_kaiin_no")
	public String getEcstKaiinNo() {
		return ecstKaiinNo;
	}

	/**
	 * @param ecstKaiinNo セットする ecstKaiinNo
	 */
	public void setEcstKaiinNo(String ecstKaiinNo) {
		this.ecstKaiinNo = ecstKaiinNo;
	}

	/**
	 * @return ecstKyaMailAddress
	 */
	@Column("ecst_kya_mail_address")
	public String getEcstKyaMailAddress() {
		return ecstKyaMailAddress;
	}

	/**
	 * @param ecstKyaMailAddress セットする ecstKyaMailAddress
	 */
	public void setEcstKyaMailAddress(String ecstKyaMailAddress) {
		this.ecstKyaMailAddress = ecstKyaMailAddress;
	}

	/**
	 * @return ecstKyaTel1
	 */
	@Column("ecst_kya_tel1")
	public String getEcstKyaTel1() {
		return ecstKyaTel1;
	}

	/**
	 * @param ecstKyaTel1 セットする ecstKyaTel1
	 */
	public void setEcstKyaTel1(String ecstKyaTel1) {
		this.ecstKyaTel1 = ecstKyaTel1;
	}

	/**
	 * @return ecstKyaMTel1
	 */
	@Column("ecst_kya_m_tel1")
	public String getEcstKyaMTel1() {
		return ecstKyaMTel1;
	}

	/**
	 * @param ecstKyaMTel1 セットする ecstKyaMTel1
	 */
	public void setEcstKyaMTel1(String ecstKyaMTel1) {
		this.ecstKyaMTel1 = ecstKyaMTel1;
	}

	/**
	 * @return ecstKyaAddCd
	 */
	@Column("ecst_kya_add_cd")
	public String getEcstKyaAddCd() {
		return ecstKyaAddCd;
	}

	/**
	 * @param ecstKyaAddCd セットする ecstKyaAddCd
	 */
	public void setEcstKyaAddCd(String ecstKyaAddCd) {
		this.ecstKyaAddCd = ecstKyaAddCd;
	}

	/**
	 * @return ecstKyaPostNo1
	 */
	@Column("ecst_kya_post_no1")
	public String getEcstKyaPostNo1() {
		return ecstKyaPostNo1;
	}

	/**
	 * @param ecstKyaPostNo1 セットする ecstKyaPostNo1
	 */
	public void setEcstKyaPostNo1(String ecstKyaPostNo1) {
		this.ecstKyaPostNo1 = ecstKyaPostNo1;
	}

	/**
	 * @return ecstKyaAddress1
	 */
	@Column("ecst_kya_address1")
	public String getEcstKyaAddress1() {
		return ecstKyaAddress1;
	}

	/**
	 * @param ecstKyaAddress1 セットする ecstKyaAddress1
	 */
	public void setEcstKyaAddress1(String ecstKyaAddress1) {
		this.ecstKyaAddress1 = ecstKyaAddress1;
	}

	/**
	 * @return ecstKyaAddress2
	 */
	@Column("ecst_kya_address2")
	public String getEcstKyaAddress2() {
		return ecstKyaAddress2;
	}

	/**
	 * @param ecstKyaAddress2 セットする ecstKyaAddress2
	 */
	public void setEcstKyaAddress2(String ecstKyaAddress2) {
		this.ecstKyaAddress2 = ecstKyaAddress2;
	}

	/**
	 * @return ecstKyaAddress3
	 */
	@Column("ecst_kya_address3")
	public String getEcstKyaAddress3() {
		return ecstKyaAddress3;
	}

	/**
	 * @param ecstKyaAddress3 セットする ecstKyaAddress3
	 */
	public void setEcstKyaAddress3(String ecstKyaAddress3) {
		this.ecstKyaAddress3 = ecstKyaAddress3;
	}

	/**
	 * @return ecstKyaTantouCd
	 */
	@Column("ecst_kya_tantou_cd")
	public String getEcstKyaTantouCd() {
		return ecstKyaTantouCd;
	}

	/**
	 * @param ecstKyaTantouCd セットする ecstKyaTantouCd
	 */
	public void setEcstKyaTantouCd(String ecstKyaTantouCd) {
		this.ecstKyaTantouCd = ecstKyaTantouCd;
	}

	/**
	 * @return ecstKyaTantouName
	 */
	@Column("ecst_kya_tantou_name")
	public String getEcstKyaTantouName() {
		return ecstKyaTantouName;
	}

	/**
	 * @param ecstKyaTantouName セットする ecstKyaTantouName
	 */
	public void setEcstKyaTantouName(String ecstKyaTantouName) {
		this.ecstKyaTantouName = ecstKyaTantouName;
	}

	/**
	 * @return ecstSubtotal
	 */
	@Column("ecst_subtotal")
	public Integer getEcstSubtotal() {
		return ecstSubtotal;
	}

	/**
	 * @param ecstSubtotal セットする ecstSubtotal
	 */
	public void setEcstSubtotal(Integer ecstSubtotal) {
		this.ecstSubtotal = ecstSubtotal;
	}

	/**
	 * @return ecstTotal
	 */
	@Column("ecst_total")
	public Integer getEcstTotal() {
		return ecstTotal;
	}

	/**
	 * @param ecstTotal セットする ecstTotal
	 */
	public void setEcstTotal(Integer ecstTotal) {
		this.ecstTotal = ecstTotal;
	}

	/**
	 * @return ecstFee
	 */
	@Column("ecst_fee")
	public Integer getEcstFee() {
		return ecstFee;
	}

	/**
	 * @param ecstFee セットする ecstFee
	 */
	public void setEcstFee(Integer ecstFee) {
		this.ecstFee = ecstFee;
	}

	/**
	 * @return ecstPostage
	 */
	@Column("ecst_postage")
	public Integer getEcstPostage() {
		return ecstPostage;
	}

	/**
	 * @param ecstPostage セットする ecstPostage
	 */
	public void setEcstPostage(Integer ecstPostage) {
		this.ecstPostage = ecstPostage;
	}

	/**
	 * @return ecstMethodCd
	 */
	@Column("ecst_method_cd")
	public String getEcstMethodCd() {
		return ecstMethodCd;
	}

	/**
	 * @param ecstMethodCd セットする ecstMethodCd
	 */
	public void setEcstMethodCd(String ecstMethodCd) {
		this.ecstMethodCd = ecstMethodCd;
	}

	/**
	 * @return ecstMethodName
	 */
	@Column("ecst_method_name")
	public String getEcstMethodName() {
		return ecstMethodName;
	}

	/**
	 * @param ecstMethodName セットする ecstMethodName
	 */
	public void setEcstMethodName(String ecstMethodName) {
		this.ecstMethodName = ecstMethodName;
	}

	/**
	 * @return ecstPostageCd
	 */
	@Column("ecst_postage_cd")
	public Integer getEcstPostageCd() {
		return ecstPostageCd;
	}

	/**
	 * @param ecstPostageCd セットする ecstPostageCd
	 */
	public void setEcstPostageCd(Integer ecstPostageCd) {
		this.ecstPostageCd = ecstPostageCd;
	}

	/**
	 * @return cspDeliveryCompanyName
	 */
	@Column("csp_delivery_company_name")
	public String getCspDeliveryCompanyName() {
		return cspDeliveryCompanyName;
	}

	/**
	 * @param cspDeliveryCompanyName セットする cspDeliveryCompanyName
	 */
	public void setCspDeliveryCompanyName(String cspDeliveryCompanyName) {
		this.cspDeliveryCompanyName = cspDeliveryCompanyName;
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
	 * @return kyaKbn
	 */
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @return ecstStatus
	 */
	public String getEcstStatus() {
		return ecstStatus;
	}

	/**
	 * @param ecstStatus セットする ecstStatus
	 */
	public void setEcstStatus(String ecstStatus) {
		this.ecstStatus = ecstStatus;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return ecstKyaNameCut
	 */
	public String getEcstKyaNameCut() {
		return ecstKyaNameCut;
	}

	/**
	 * @param ecstKyaNameCut セットする ecstKyaNameCut
	 */
	public void setEcstKyaNameCut(String ecstKyaNameCut) {
		this.ecstKyaNameCut = ecstKyaNameCut;
	}

	/**
	 * @return cspDeliveryCompanyNameCut
	 */
	public String getCspDeliveryCompanyNameCut() {
		return cspDeliveryCompanyNameCut;
	}

	/**
	 * @param cspDeliveryCompanyNameCut セットする cspDeliveryCompanyNameCut
	 */
	public void setCspDeliveryCompanyNameCut(String cspDeliveryCompanyNameCut) {
		this.cspDeliveryCompanyNameCut = cspDeliveryCompanyNameCut;
	}

	/**
	 * @return ecstFeeKbn
	 */
	public Integer getEcstFeeKbn() {
		return ecstFeeKbn;
	}

	/**
	 * @param ecstFeeKbn セットする ecstFeeKbn
	 */
	public void setEcstFeeKbn(Integer ecstFeeKbn) {
		this.ecstFeeKbn = ecstFeeKbn;
	}

	/**
	 * @return ecstPostageKbn
	 */
	public Integer getEcstPostageKbn() {
		return ecstPostageKbn;
	}

	/**
	 * @param ecstPostageKbn セットする ecstPostageKbn
	 */
	public void setEcstPostageKbn(Integer ecstPostageKbn) {
		this.ecstPostageKbn = ecstPostageKbn;
	}

	/**
	 * @return ecstGdPostageFreeFlg
	 */
	public boolean isEcstGdPostageFreeFlg() {
		return ecstGdPostageFreeFlg;
	}

	/**
	 * @param ecstGdPostageFreeFlg セットする ecstGdPostageFreeFlg
	 */
	public void setEcstGdPostageFreeFlg(boolean ecstGdPostageFreeFlg) {
		this.ecstGdPostageFreeFlg = ecstGdPostageFreeFlg;
	}

	/**
	 * @return ecstActiveFlg
	 */
	public boolean isEcstActiveFlg() {
		return ecstActiveFlg;
	}

	/**
	 * @param ecstActiveFlg セットする ecstActiveFlg
	 */
	public void setEcstActiveFlg(boolean ecstActiveFlg) {
		this.ecstActiveFlg = ecstActiveFlg;
	}

	/**
	 * @return ofNameCut
	 */
	public String getOfNameCut() {
		return ofNameCut;
	}

	/**
	 * @param ofNameCut セットする ofNameCut
	 */
	public void setOfNameCut(String ofNameCut) {
		this.ofNameCut = ofNameCut;
	}

	/**
	 * @return ecstNotes
	 */
	public String getEcstNotes() {
		return ecstNotes;
	}

	/**
	 * @param ecstNotes セットする ecstNotes
	 */
	public void setEcstNotes(String ecstNotes) {
		this.ecstNotes = ecstNotes;
	}

	/**
	 * @return ecstConsumptionTax
	 */
	@Column("ecst_consumption_tax")
	public Integer getEcstConsumptionTax() {
		return ecstConsumptionTax;
	}

	/**
	 * @param ecstConsumptionTax セットする ecstConsumptionTax
	 */
	public void setEcstConsumptionTax(Integer ecstConsumptionTax) {
		this.ecstConsumptionTax = ecstConsumptionTax;
	}

	/**
	 * @return deliveryCompleteFlg
	 */
	public boolean isDeliveryCompleteFlg() {
		return deliveryCompleteFlg;
	}

	/**
	 * @param deliveryCompleteFlg セットする deliveryCompleteFlg
	 */
	public void setDeliveryCompleteFlg(boolean deliveryCompleteFlg) {
		this.deliveryCompleteFlg = deliveryCompleteFlg;
	}

	/**
	 * @return salesAccountCompleteFlg
	 */
	public boolean isSalesAccountCompleteFlg() {
		return salesAccountCompleteFlg;
	}

	/**
	 * @param salesAccountCompleteFlg セットする salesAccountCompleteFlg
	 */
	public void setSalesAccountCompleteFlg(boolean salesAccountCompleteFlg) {
		this.salesAccountCompleteFlg = salesAccountCompleteFlg;
	}


}
