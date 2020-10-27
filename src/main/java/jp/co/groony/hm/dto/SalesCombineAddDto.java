/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 別会計売上
 * @author kakuta
 */
@Bean(table="sales_combine_add")
public class SalesCombineAddDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3563289019299206015L;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * 別会計売上No
	 */
	private Integer scaNo;
	/**
	 * 合算前売上No
	 */
	private Integer scbNo;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 売上日時
	 */
	private Timestamp salSalesDate;
	/**
	 * 消費者種別
	 */
	private String salConsumerKbn;
	/**
	 * 会員番号
	 */
	private String salKaiinNo;
	/**
	 * 来店人数
	 */
	private Integer salHeadCount;
	/**
	 * 来店動機
	 */
	private String salDouki;
	/**
	 * セール適応フラグ
	 */
	private Boolean salSaleFlg;
	/**
	 * 担当コード
	 */
	private String salHaUserId;
	/**
	 * 売上時消費税率
	 */
	private Float salConsumptionTaxRate;
	/**
	 * 売上小計（セール・タイムセール後）
	 */
	private Integer salSubtotal;
	/**
	 * 会計割引区分
	 */
	private String salDiscountKbn;
	/**
	 * 円割引
	 */
	private Integer salDiscountPrice;
	/**
	 * ％割引
	 */
	private Integer salDiscountPercent;
	/**
	 * 預かり金（現金）
	 */
	private Integer salDepositCash;
	/**
	 * 預かり金（クレジット）
	 */
	private Integer salDepositCredit;
	/**
	 * 預かり金（金券）
	 */
	private Integer salDepositTicket;
	/**
	 * 利用ポイント
	 */
	private Integer salUsePoint;
	/**
	 * 売上合計
	 */
	private Integer salTotal;
	/**
	 * おつり
	 */
	private Integer salChange;
	/**
	 * 今回発生ポイント
	 */
	private Integer salAccrualPoint;
	/**
	 * 売上時累計ポイント
	 */
	private Integer salTotalPoint;
	/**
	 * 返品伝票区分
	 */
	private String salReturnedFlg;
	/**
	 * 返品元レシート番号
	 */
	private Integer salReturnedResheetNo;
	/**
	 * 売上時ポイント付与方法
	 */
	private String salPointTarget;
	/**
	 * 売上時ポイント付与単価：金額
	 */
	private Integer salPointCreatePrice;
	/**
	 * 曜日コード
	 */
	private String salWeekCd;
	/**
	 * 売上時ポイント付与単価：率
	 */
	private Integer salPointCreatePercent;
	/**
	 * 売上時ポイント付与基準
	 */
	private String salPointCreateKbn;
	/**
	 * 売上時ポイントシステム
	 */
	private Boolean salPointActive;
	/**
	 * 売上時ポイント付与対象[現金]
	 */
	private Boolean salPointCashKbn;
	/**
	 * 売上時ポイント付与対象[クレジット]
	 */
	private Boolean salPointCreditKbn;
	/**
	 * 売上時ポイント付与対象[金券]
	 */
	private Boolean salPointTicketKbn;
	/**
	 * 売上時ポイント付与対象[ポイント]
	 */
	private Boolean salPointPointKbn;
	/**
	 * 売上時ポイント対象除外[割引]
	 */
	private Boolean salPointDiscountKbn;
	/**
	 * 売上時ポイント対象除外[クーポン]
	 */
	private Boolean salPointCouponKbn;
	/**
	 * 返品元オフィスコード
	 */
	private Integer salReturnedOfficeCd;
	/**
	 * 返品元端末ID
	 */
	private String salReturnedTermId;
	/**
	 * 会計割引額
	 */
	private Integer salDiscount;
	/**
	 * 会計クーポン割引額
	 */
	private Integer salDiscountCoupon;
	/**
	 * 売上小計（商品別割引後）
	 */
	private Integer salGoodsDiscountSubtotal;
	/**
	 * 顧客担当コード
	 */
	private String salKyaTantouCd;
	/**
	 * 売上営業日
	 */
	private Date salOpenDate;
	/**
	 * 組番号
	 */
	private Integer salGroupNo;
	/**
	 * 顧客店舗グループ
	 */
	private Integer salKyaTenpoGroupNo;
	/**
	 * 指名フラグ
	 */
	private Boolean salNominateFlg;
	/**
	 * 売上小計（セール・タイムセール・割引前）
	 */
	private Integer salGoodsSubtotal;
	/**
	 * 返品営業日
	 */
	private Date salReturnedOpenDate;
	/**
	 * 売上時金券お釣り区分
	 */
	private Boolean salTicketChangeKbn;
	/**
	 * オフィス来店回数
	 */
	private Integer salOfficeVisitCnt;
	/**
	 * 売上時来店ポイント
	 */
	private Boolean salSalesTrendTotalFlg;
	/**
	 * 売上時来店ポイント
	 */
	private Integer salPointVisit;
	/**
	 * 売上時消費税の扱い
	 */
	private Boolean salPointConsumptionTaxKbn;
	/**
	 * 社販フラグ
	 */
	private Boolean salCompanySalesFlag;
	/**
	 * 売掛金
	 */
	private Integer salReceivable;
	/**
	 * 売上時ポイント付与対象[売掛金]
	 */
	private Boolean salPointReceivableKbn;
	/**
	 * 特別割引名目ID
	 */
	private Integer salSpecialDiscountId;
	/**
	 * 特定割引種別区分
	 */
	private String salSpecialDiscountKbn;
	/**
	 * 特定名目金額割引
	 */
	private Integer salSpecialDiscountPrice;
	/**
	 * 特定名目比率割引
	 */
	private Integer salSpecialDiscountPercent;
	/**
	 * 売上金額
	 */
	private Integer salSaleProceeds;
	/**
	 * 売上金額[現金]
	 */
	private Integer salSaleProceedsCash;
	/**
	 * 売上金額[クレジット]
	 */
	private Integer salSaleProceedsCredit;
	/**
	 * 売上金額[金券]
	 */
	private Integer salSaleProceedsTicket;
	/**
	 * 売上金額[売掛金]
	 */
	private Integer salSaleProceedsReceivable;
	/**
	 * 総割引額
	 */
	private Integer salDiscountAll;
	/**
	 * 商品割引額
	 */
	private Integer salDiscountGoods;
	/**
	 * 商品クーポン割引額
	 */
	private Integer salDiscountCouponGoods;
	/**
	 * 消費税額
	 */
	private Integer salConsumptionTax;
	/**
	 * 利用チャージ
	 */
	private Integer salUseCharge;
	/**
	 * 特定名目会計割引金額
	 */
	private Integer salSpecialDiscountSales;
	/**
	 * 特定名目商品割引金額
	 */
	private Integer salSpecialDiscountGoods;
	/**
	 * 売上時ポイント対象除外[特定クーポン]
	 */
	private Boolean salPointSpecialDiscountKbn;
	/**
	 * 割引券会計割引金額
	 */
	private Integer salDiscountTicketSales;
	/**
	 * 割引券商品割引金額
	 */
	private Integer salDiscountTicketGoods;
	/**
	 * 売上時ポイント対象除外[割引券]
	 */
	private Boolean salPointDiscountTicketKbn;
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
	 * @return scaNo
	 */
	@Column("sca_no")
	public Integer getScaNo() {
		return scaNo;
	}

	/**
	 * @param scaNo セットする scaNo
	 */
	public void setScaNo(Integer scaNo) {
		this.scaNo = scaNo;
	}

	/**
	 * @return scbNo
	 */
	@Column("scb_no")
	public Integer getScbNo() {
		return scbNo;
	}

	/**
	 * @param scbNo セットする scbNo
	 */
	public void setScbNo(Integer scbNo) {
		this.scbNo = scbNo;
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
	 * @return salSalesDate
	 */
	@Column("sal_sales_date")
	public Timestamp getSalSalesDate() {
		return salSalesDate;
	}

	/**
	 * @param salSalesDate セットする salSalesDate
	 */
	public void setSalSalesDate(Timestamp salSalesDate) {
		this.salSalesDate = salSalesDate;
	}

	/**
	 * @return salConsumerKbn
	 */
	@Column("sal_consumer_kbn")
	public String getSalConsumerKbn() {
		return salConsumerKbn;
	}

	/**
	 * @param salConsumerKbn セットする salConsumerKbn
	 */
	public void setSalConsumerKbn(String salConsumerKbn) {
		this.salConsumerKbn = salConsumerKbn;
	}

	/**
	 * @return salKaiinNo
	 */
	@Column("sal_kaiin_no")
	public String getSalKaiinNo() {
		return salKaiinNo;
	}

	/**
	 * @param salKaiinNo セットする salKaiinNo
	 */
	public void setSalKaiinNo(String salKaiinNo) {
		this.salKaiinNo = salKaiinNo;
	}

	/**
	 * @return salHeadCount
	 */
	@Column("sal_head_count")
	public Integer getSalHeadCount() {
		return salHeadCount;
	}

	/**
	 * @param salHeadCount セットする salHeadCount
	 */
	public void setSalHeadCount(Integer salHeadCount) {
		this.salHeadCount = salHeadCount;
	}

	/**
	 * @return salDouki
	 */
	@Column("sal_douki")
	public String getSalDouki() {
		return salDouki;
	}

	/**
	 * @param salDouki セットする salDouki
	 */
	public void setSalDouki(String salDouki) {
		this.salDouki = salDouki;
	}

	/**
	 * @return salSaleFlg
	 */
	@Column("sal_sale_flg")
	public Boolean getSalSaleFlg() {
		return salSaleFlg;
	}

	/**
	 * @param salSaleFlg セットする salSaleFlg
	 */
	public void setSalSaleFlg(Boolean salSaleFlg) {
		this.salSaleFlg = salSaleFlg;
	}

	/**
	 * @return salHaUserId
	 */
	@Column("sal_ha_user_id")
	public String getSalHaUserId() {
		return salHaUserId;
	}

	/**
	 * @param salHaUserId セットする salHaUserId
	 */
	public void setSalHaUserId(String salHaUserId) {
		this.salHaUserId = salHaUserId;
	}

	/**
	 * @return salConsumptionTaxRate
	 */
	@Column("sal_consumption_tax_rate")
	public Float getSalConsumptionTaxRate() {
		return salConsumptionTaxRate;
	}

	/**
	 * @param salConsumptionTaxRate セットする salConsumptionTaxRate
	 */
	public void setSalConsumptionTaxRate(Float salConsumptionTaxRate) {
		this.salConsumptionTaxRate = salConsumptionTaxRate;
	}

	/**
	 * @return salSubtotal
	 */
	@Column("sal_subtotal")
	public Integer getSalSubtotal() {
		return salSubtotal;
	}

	/**
	 * @param salSubtotal セットする salSubtotal
	 */
	public void setSalSubtotal(Integer salSubtotal) {
		this.salSubtotal = salSubtotal;
	}

	/**
	 * @return salDiscountKbn
	 */
	@Column("sal_discount_kbn")
	public String getSalDiscountKbn() {
		return salDiscountKbn;
	}

	/**
	 * @param salDiscountKbn セットする salDiscountKbn
	 */
	public void setSalDiscountKbn(String salDiscountKbn) {
		this.salDiscountKbn = salDiscountKbn;
	}

	/**
	 * @return salDiscountPrice
	 */
	@Column("sal_discount_price")
	public Integer getSalDiscountPrice() {
		return salDiscountPrice;
	}

	/**
	 * @param salDiscountPrice セットする salDiscountPrice
	 */
	public void setSalDiscountPrice(Integer salDiscountPrice) {
		this.salDiscountPrice = salDiscountPrice;
	}

	/**
	 * @return salDiscountPercent
	 */
	@Column("sal_discount_percent")
	public Integer getSalDiscountPercent() {
		return salDiscountPercent;
	}

	/**
	 * @param salDiscountPercent セットする salDiscountPercent
	 */
	public void setSalDiscountPercent(Integer salDiscountPercent) {
		this.salDiscountPercent = salDiscountPercent;
	}

	/**
	 * @return salDepositCash
	 */
	@Column("sal_deposit_cash")
	public Integer getSalDepositCash() {
		return salDepositCash;
	}

	/**
	 * @param salDepositCash セットする salDepositCash
	 */
	public void setSalDepositCash(Integer salDepositCash) {
		this.salDepositCash = salDepositCash;
	}

	/**
	 * @return salDepositCredit
	 */
	@Column("sal_deposit_credit")
	public Integer getSalDepositCredit() {
		return salDepositCredit;
	}

	/**
	 * @param salDepositCredit セットする salDepositCredit
	 */
	public void setSalDepositCredit(Integer salDepositCredit) {
		this.salDepositCredit = salDepositCredit;
	}

	/**
	 * @return salDepositTicket
	 */
	@Column("sal_deposit_ticket")
	public Integer getSalDepositTicket() {
		return salDepositTicket;
	}

	/**
	 * @param salDepositTicket セットする salDepositTicket
	 */
	public void setSalDepositTicket(Integer salDepositTicket) {
		this.salDepositTicket = salDepositTicket;
	}

	/**
	 * @return salUsePoint
	 */
	@Column("sal_use_point")
	public Integer getSalUsePoint() {
		return salUsePoint;
	}

	/**
	 * @param salUsePoint セットする salUsePoint
	 */
	public void setSalUsePoint(Integer salUsePoint) {
		this.salUsePoint = salUsePoint;
	}

	/**
	 * @return salTotal
	 */
	@Column("sal_total")
	public Integer getSalTotal() {
		return salTotal;
	}

	/**
	 * @param salTotal セットする salTotal
	 */
	public void setSalTotal(Integer salTotal) {
		this.salTotal = salTotal;
	}

	/**
	 * @return salChange
	 */
	@Column("sal_change")
	public Integer getSalChange() {
		return salChange;
	}

	/**
	 * @param salChange セットする salChange
	 */
	public void setSalChange(Integer salChange) {
		this.salChange = salChange;
	}

	/**
	 * @return salAccrualPoint
	 */
	@Column("sal_accrual_point")
	public Integer getSalAccrualPoint() {
		return salAccrualPoint;
	}

	/**
	 * @param salAccrualPoint セットする salAccrualPoint
	 */
	public void setSalAccrualPoint(Integer salAccrualPoint) {
		this.salAccrualPoint = salAccrualPoint;
	}

	/**
	 * @return salTotalPoint
	 */
	@Column("sal_total_point")
	public Integer getSalTotalPoint() {
		return salTotalPoint;
	}

	/**
	 * @param salTotalPoint セットする salTotalPoint
	 */
	public void setSalTotalPoint(Integer salTotalPoint) {
		this.salTotalPoint = salTotalPoint;
	}

	/**
	 * @return salReturnedFlg
	 */
	@Column("sal_returned_flg")
	public String getSalReturnedFlg() {
		return salReturnedFlg;
	}

	/**
	 * @param salReturnedFlg セットする salReturnedFlg
	 */
	public void setSalReturnedFlg(String salReturnedFlg) {
		this.salReturnedFlg = salReturnedFlg;
	}

	/**
	 * @return salReturnedResheetNo
	 */
	@Column("sal_returned_resheet_no")
	public Integer getSalReturnedResheetNo() {
		return salReturnedResheetNo;
	}

	/**
	 * @param salReturnedResheetNo セットする salReturnedResheetNo
	 */
	public void setSalReturnedResheetNo(Integer salReturnedResheetNo) {
		this.salReturnedResheetNo = salReturnedResheetNo;
	}

	/**
	 * @return salPointTarget
	 */
	@Column("sal_point_target")
	public String getSalPointTarget() {
		return salPointTarget;
	}

	/**
	 * @param salPointTarget セットする salPointTarget
	 */
	public void setSalPointTarget(String salPointTarget) {
		this.salPointTarget = salPointTarget;
	}

	/**
	 * @return salPointCreatePrice
	 */
	@Column("sal_point_create_price")
	public Integer getSalPointCreatePrice() {
		return salPointCreatePrice;
	}

	/**
	 * @param salPointCreatePrice セットする salPointCreatePrice
	 */
	public void setSalPointCreatePrice(Integer salPointCreatePrice) {
		this.salPointCreatePrice = salPointCreatePrice;
	}

	/**
	 * @return salWeekCd
	 */
	@Column("sal_week_cd")
	public String getSalWeekCd() {
		return salWeekCd;
	}

	/**
	 * @param salWeekCd セットする salWeekCd
	 */
	public void setSalWeekCd(String salWeekCd) {
		this.salWeekCd = salWeekCd;
	}

	/**
	 * @return salPointCreatePercent
	 */
	@Column("sal_point_create_percent")
	public Integer getSalPointCreatePercent() {
		return salPointCreatePercent;
	}

	/**
	 * @param salPointCreatePercent セットする salPointCreatePercent
	 */
	public void setSalPointCreatePercent(Integer salPointCreatePercent) {
		this.salPointCreatePercent = salPointCreatePercent;
	}

	/**
	 * @return salPointCreateKbn
	 */
	@Column("sal_point_create_kbn")
	public String getSalPointCreateKbn() {
		return salPointCreateKbn;
	}

	/**
	 * @param salPointCreateKbn セットする salPointCreateKbn
	 */
	public void setSalPointCreateKbn(String salPointCreateKbn) {
		this.salPointCreateKbn = salPointCreateKbn;
	}

	/**
	 * @return salPointActive
	 */
	@Column("sal_point_active")
	public Boolean getSalPointActive() {
		return salPointActive;
	}

	/**
	 * @param salPointActive セットする salPointActive
	 */
	public void setSalPointActive(Boolean salPointActive) {
		this.salPointActive = salPointActive;
	}

	/**
	 * @return salPointCashKbn
	 */
	@Column("sal_point_cash_kbn")
	public Boolean getSalPointCashKbn() {
		return salPointCashKbn;
	}

	/**
	 * @param salPointCashKbn セットする salPointCashKbn
	 */
	public void setSalPointCashKbn(Boolean salPointCashKbn) {
		this.salPointCashKbn = salPointCashKbn;
	}

	/**
	 * @return salPointCreditKbn
	 */
	@Column("sal_point_credit_kbn")
	public Boolean getSalPointCreditKbn() {
		return salPointCreditKbn;
	}

	/**
	 * @param salPointCreditKbn セットする salPointCreditKbn
	 */
	public void setSalPointCreditKbn(Boolean salPointCreditKbn) {
		this.salPointCreditKbn = salPointCreditKbn;
	}

	/**
	 * @return salPointTicketKbn
	 */
	@Column("sal_point_ticket_kbn")
	public Boolean getSalPointTicketKbn() {
		return salPointTicketKbn;
	}

	/**
	 * @param salPointTicketKbn セットする salPointTicketKbn
	 */
	public void setSalPointTicketKbn(Boolean salPointTicketKbn) {
		this.salPointTicketKbn = salPointTicketKbn;
	}

	/**
	 * @return salPointPointKbn
	 */
	@Column("sal_point_point_kbn")
	public Boolean getSalPointPointKbn() {
		return salPointPointKbn;
	}

	/**
	 * @param salPointPointKbn セットする salPointPointKbn
	 */
	public void setSalPointPointKbn(Boolean salPointPointKbn) {
		this.salPointPointKbn = salPointPointKbn;
	}

	/**
	 * @return salPointDiscountKbn
	 */
	@Column("sal_point_discount_kbn")
	public Boolean getSalPointDiscountKbn() {
		return salPointDiscountKbn;
	}

	/**
	 * @param salPointDiscountKbn セットする salPointDiscountKbn
	 */
	public void setSalPointDiscountKbn(Boolean salPointDiscountKbn) {
		this.salPointDiscountKbn = salPointDiscountKbn;
	}

	/**
	 * @return salPointCouponKbn
	 */
	@Column("sal_point_coupon_kbn")
	public Boolean getSalPointCouponKbn() {
		return salPointCouponKbn;
	}

	/**
	 * @param salPointCouponKbn セットする salPointCouponKbn
	 */
	public void setSalPointCouponKbn(Boolean salPointCouponKbn) {
		this.salPointCouponKbn = salPointCouponKbn;
	}

	/**
	 * @return salReturnedOfficeCd
	 */
	@Column("sal_returned_office_cd")
	public Integer getSalReturnedOfficeCd() {
		return salReturnedOfficeCd;
	}

	/**
	 * @param salReturnedOfficeCd セットする salReturnedOfficeCd
	 */
	public void setSalReturnedOfficeCd(Integer salReturnedOfficeCd) {
		this.salReturnedOfficeCd = salReturnedOfficeCd;
	}

	/**
	 * @return salReturnedTermId
	 */
	@Column("sal_returned_term_id")
	public String getSalReturnedTermId() {
		return salReturnedTermId;
	}

	/**
	 * @param salReturnedTermId セットする salReturnedTermId
	 */
	public void setSalReturnedTermId(String salReturnedTermId) {
		this.salReturnedTermId = salReturnedTermId;
	}

	/**
	 * @return salDiscount
	 */
	@Column("sal_discount")
	public Integer getSalDiscount() {
		return salDiscount;
	}

	/**
	 * @param salDiscount セットする salDiscount
	 */
	public void setSalDiscount(Integer salDiscount) {
		this.salDiscount = salDiscount;
	}

	/**
	 * @return salDiscountCoupon
	 */
	@Column("sal_discount_coupon")
	public Integer getSalDiscountCoupon() {
		return salDiscountCoupon;
	}

	/**
	 * @param salDiscountCoupon セットする salDiscountCoupon
	 */
	public void setSalDiscountCoupon(Integer salDiscountCoupon) {
		this.salDiscountCoupon = salDiscountCoupon;
	}

	/**
	 * @return salGoodsDiscountSubtotal
	 */
	@Column("sal_goods_discount_subtotal")
	public Integer getSalGoodsDiscountSubtotal() {
		return salGoodsDiscountSubtotal;
	}

	/**
	 * @param salGoodsDiscountSubtotal セットする salGoodsDiscountSubtotal
	 */
	public void setSalGoodsDiscountSubtotal(Integer salGoodsDiscountSubtotal) {
		this.salGoodsDiscountSubtotal = salGoodsDiscountSubtotal;
	}

	/**
	 * @return salKyaTantouCd
	 */
	@Column("sal_kya_tantou_cd")
	public String getSalKyaTantouCd() {
		return salKyaTantouCd;
	}

	/**
	 * @param salKyaTantouCd セットする salKyaTantouCd
	 */
	public void setSalKyaTantouCd(String salKyaTantouCd) {
		this.salKyaTantouCd = salKyaTantouCd;
	}

	/**
	 * @return salOpenDate
	 */
	@Column("sal_open_date")
	public Date getSalOpenDate() {
		return salOpenDate;
	}

	/**
	 * @param salOpenDate セットする salOpenDate
	 */
	public void setSalOpenDate(Date salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return salGroupNo
	 */
	@Column("sal_group_no")
	public Integer getSalGroupNo() {
		return salGroupNo;
	}

	/**
	 * @param salGroupNo セットする salGroupNo
	 */
	public void setSalGroupNo(Integer salGroupNo) {
		this.salGroupNo = salGroupNo;
	}

	/**
	 * @return salKyaTenpoGroupNo
	 */
	@Column("sal_kya_tenpo_group_no")
	public Integer getSalKyaTenpoGroupNo() {
		return salKyaTenpoGroupNo;
	}

	/**
	 * @param salKyaTenpoGroupNo セットする salKyaTenpoGroupNo
	 */
	public void setSalKyaTenpoGroupNo(Integer salKyaTenpoGroupNo) {
		this.salKyaTenpoGroupNo = salKyaTenpoGroupNo;
	}

	/**
	 * @return salNominateFlg
	 */
	@Column("sal_nominate_flg")
	public Boolean getSalNominateFlg() {
		return salNominateFlg;
	}

	/**
	 * @param salNominateFlg セットする salNominateFlg
	 */
	public void setSalNominateFlg(Boolean salNominateFlg) {
		this.salNominateFlg = salNominateFlg;
	}

	/**
	 * @return salGoodsSubtotal
	 */
	@Column("sal_goods_subtotal")
	public Integer getSalGoodsSubtotal() {
		return salGoodsSubtotal;
	}

	/**
	 * @param salGoodsSubtotal セットする salGoodsSubtotal
	 */
	public void setSalGoodsSubtotal(Integer salGoodsSubtotal) {
		this.salGoodsSubtotal = salGoodsSubtotal;
	}

	/**
	 * @return salReturnedOpenDate
	 */
	@Column("sal_returned_open_date")
	public Date getSalReturnedOpenDate() {
		return salReturnedOpenDate;
	}

	/**
	 * @param salReturnedOpenDate セットする salReturnedOpenDate
	 */
	public void setSalReturnedOpenDate(Date salReturnedOpenDate) {
		this.salReturnedOpenDate = salReturnedOpenDate;
	}

	/**
	 * @return salTicketChangeKbn
	 */
	@Column("sal_ticket_change_kbn")
	public Boolean getSalTicketChangeKbn() {
		return salTicketChangeKbn;
	}

	/**
	 * @param salTicketChangeKbn セットする salTicketChangeKbn
	 */
	public void setSalTicketChangeKbn(Boolean salTicketChangeKbn) {
		this.salTicketChangeKbn = salTicketChangeKbn;
	}

	/**
	 * @return salOfficeVisitCnt
	 */
	@Column("sal_office_visit_cnt")
	public Integer getSalOfficeVisitCnt() {
		return salOfficeVisitCnt;
	}

	/**
	 * @param salOfficeVisitCnt セットする salOfficeVisitCnt
	 */
	public void setSalOfficeVisitCnt(Integer salOfficeVisitCnt) {
		this.salOfficeVisitCnt = salOfficeVisitCnt;
	}

	/**
	 * @return salSalesTrendTotalFlg
	 */
	@Column("sal_sales_trend_total_flg")
	public Boolean getSalSalesTrendTotalFlg() {
		return salSalesTrendTotalFlg;
	}

	/**
	 * @param salSalesTrendTotalFlg セットする salSalesTrendTotalFlg
	 */
	public void setSalSalesTrendTotalFlg(Boolean salSalesTrendTotalFlg) {
		this.salSalesTrendTotalFlg = salSalesTrendTotalFlg;
	}

	/**
	 * @return salPointVisit
	 */
	@Column("sal_point_visit")
	public Integer getSalPointVisit() {
		return salPointVisit;
	}

	/**
	 * @param salPointVisit セットする salPointVisit
	 */
	public void setSalPointVisit(Integer salPointVisit) {
		this.salPointVisit = salPointVisit;
	}

	/**
	 * @return salPointConsumptionTaxKbn
	 */
	@Column("sal_point_consumption_tax_kbn")
	public Boolean getSalPointConsumptionTaxKbn() {
		return salPointConsumptionTaxKbn;
	}

	/**
	 * @param salPointConsumptionTaxKbn セットする salPointConsumptionTaxKbn
	 */
	public void setSalPointConsumptionTaxKbn(Boolean salPointConsumptionTaxKbn) {
		this.salPointConsumptionTaxKbn = salPointConsumptionTaxKbn;
	}

	/**
	 * @return salCompanySalesFlag
	 */
	@Column("sal_company_sales_flag")
	public Boolean getSalCompanySalesFlag() {
		return salCompanySalesFlag;
	}

	/**
	 * @param salCompanySalesFlag セットする salCompanySalesFlag
	 */
	public void setSalCompanySalesFlag(Boolean salCompanySalesFlag) {
		this.salCompanySalesFlag = salCompanySalesFlag;
	}

	/**
	 * @return salReceivable
	 */
	@Column("sal_receivable")
	public Integer getSalReceivable() {
		return salReceivable;
	}

	/**
	 * @param salReceivable セットする salReceivable
	 */
	public void setSalReceivable(Integer salReceivable) {
		this.salReceivable = salReceivable;
	}

	/**
	 * @return salPointReceivableKbn
	 */
	@Column("sal_point_receivable_kbn")
	public Boolean getSalPointReceivableKbn() {
		return salPointReceivableKbn;
	}

	/**
	 * @param salPointReceivableKbn セットする salPointReceivableKbn
	 */
	public void setSalPointReceivableKbn(Boolean salPointReceivableKbn) {
		this.salPointReceivableKbn = salPointReceivableKbn;
	}

	/**
	 * @return salSpecialDiscountId
	 */
	@Column("sal_special_discount_id")
	public Integer getSalSpecialDiscountId() {
		return salSpecialDiscountId;
	}

	/**
	 * @param salSpecialDiscountId セットする salSpecialDiscountId
	 */
	public void setSalSpecialDiscountId(Integer salSpecialDiscountId) {
		this.salSpecialDiscountId = salSpecialDiscountId;
	}

	/**
	 * @return salSpecialDiscountKbn
	 */
	@Column("sal_special_discount_kbn")
	public String getSalSpecialDiscountKbn() {
		return salSpecialDiscountKbn;
	}

	/**
	 * @param salSpecialDiscountKbn セットする salSpecialDiscountKbn
	 */
	public void setSalSpecialDiscountKbn(String salSpecialDiscountKbn) {
		this.salSpecialDiscountKbn = salSpecialDiscountKbn;
	}

	/**
	 * @return salSpecialDiscountPrice
	 */
	@Column("sal_special_discount_price")
	public Integer getSalSpecialDiscountPrice() {
		return salSpecialDiscountPrice;
	}

	/**
	 * @param salSpecialDiscountPrice セットする salSpecialDiscountPrice
	 */
	public void setSalSpecialDiscountPrice(Integer salSpecialDiscountPrice) {
		this.salSpecialDiscountPrice = salSpecialDiscountPrice;
	}

	/**
	 * @return salSpecialDiscountPercent
	 */
	@Column("sal_special_discount_percent")
	public Integer getSalSpecialDiscountPercent() {
		return salSpecialDiscountPercent;
	}

	/**
	 * @param salSpecialDiscountPercent セットする salSpecialDiscountPercent
	 */
	public void setSalSpecialDiscountPercent(Integer salSpecialDiscountPercent) {
		this.salSpecialDiscountPercent = salSpecialDiscountPercent;
	}

	/**
	 * @return salSaleProceeds
	 */
	@Column("sal_sale_proceeds")
	public Integer getSalSaleProceeds() {
		return salSaleProceeds;
	}

	/**
	 * @param salSaleProceeds セットする salSaleProceeds
	 */
	public void setSalSaleProceeds(Integer salSaleProceeds) {
		this.salSaleProceeds = salSaleProceeds;
	}

	/**
	 * @return salSaleProceedsCash
	 */
	@Column("sal_sale_proceeds_cash")
	public Integer getSalSaleProceedsCash() {
		return salSaleProceedsCash;
	}

	/**
	 * @param salSaleProceedsCash セットする salSaleProceedsCash
	 */
	public void setSalSaleProceedsCash(Integer salSaleProceedsCash) {
		this.salSaleProceedsCash = salSaleProceedsCash;
	}

	/**
	 * @return salSaleProceedsCredit
	 */
	@Column("sal_sale_proceeds_credit")
	public Integer getSalSaleProceedsCredit() {
		return salSaleProceedsCredit;
	}

	/**
	 * @param salSaleProceedsCredit セットする salSaleProceedsCredit
	 */
	public void setSalSaleProceedsCredit(Integer salSaleProceedsCredit) {
		this.salSaleProceedsCredit = salSaleProceedsCredit;
	}

	/**
	 * @return salSaleProceedsTicket
	 */
	@Column("sal_sale_proceeds_ticket")
	public Integer getSalSaleProceedsTicket() {
		return salSaleProceedsTicket;
	}

	/**
	 * @param salSaleProceedsTicket セットする salSaleProceedsTicket
	 */
	public void setSalSaleProceedsTicket(Integer salSaleProceedsTicket) {
		this.salSaleProceedsTicket = salSaleProceedsTicket;
	}

	/**
	 * @return salSaleProceedsReceivable
	 */
	@Column("sal_sale_proceeds_receivable")
	public Integer getSalSaleProceedsReceivable() {
		return salSaleProceedsReceivable;
	}

	/**
	 * @param salSaleProceedsReceivable セットする salSaleProceedsReceivable
	 */
	public void setSalSaleProceedsReceivable(Integer salSaleProceedsReceivable) {
		this.salSaleProceedsReceivable = salSaleProceedsReceivable;
	}

	/**
	 * @return salDiscountAll
	 */
	@Column("sal_discount_all")
	public Integer getSalDiscountAll() {
		return salDiscountAll;
	}

	/**
	 * @param salDiscountAll セットする salDiscountAll
	 */
	public void setSalDiscountAll(Integer salDiscountAll) {
		this.salDiscountAll = salDiscountAll;
	}

	/**
	 * @return salDiscountGoods
	 */
	@Column("sal_discount_goods")
	public Integer getSalDiscountGoods() {
		return salDiscountGoods;
	}

	/**
	 * @param salDiscountGoods セットする salDiscountGoods
	 */
	public void setSalDiscountGoods(Integer salDiscountGoods) {
		this.salDiscountGoods = salDiscountGoods;
	}

	/**
	 * @return salDiscountCouponGoods
	 */
	@Column("sal_discount_coupon_goods")
	public Integer getSalDiscountCouponGoods() {
		return salDiscountCouponGoods;
	}

	/**
	 * @param salDiscountCouponGoods セットする salDiscountCouponGoods
	 */
	public void setSalDiscountCouponGoods(Integer salDiscountCouponGoods) {
		this.salDiscountCouponGoods = salDiscountCouponGoods;
	}

	/**
	 * @return salConsumptionTax
	 */
	@Column("sal_consumption_tax")
	public Integer getSalConsumptionTax() {
		return salConsumptionTax;
	}

	/**
	 * @param salConsumptionTax セットする salConsumptionTax
	 */
	public void setSalConsumptionTax(Integer salConsumptionTax) {
		this.salConsumptionTax = salConsumptionTax;
	}

	/**
	 * @return salUseCharge
	 */
	@Column("sal_use_charge")
	public Integer getSalUseCharge() {
		return salUseCharge;
	}

	/**
	 * @param salUseCharge セットする salUseCharge
	 */
	public void setSalUseCharge(Integer salUseCharge) {
		this.salUseCharge = salUseCharge;
	}

	/**
	 * @return salSpecialDiscountSales
	 */
	@Column("sal_special_discount_sales")
	public Integer getSalSpecialDiscountSales() {
		return salSpecialDiscountSales;
	}

	/**
	 * @param salSpecialDiscountSales セットする salSpecialDiscountSales
	 */
	public void setSalSpecialDiscountSales(Integer salSpecialDiscountSales) {
		this.salSpecialDiscountSales = salSpecialDiscountSales;
	}

	/**
	 * @return salSpecialDiscountGoods
	 */
	@Column("sal_special_discount_goods")
	public Integer getSalSpecialDiscountGoods() {
		return salSpecialDiscountGoods;
	}

	/**
	 * @param salSpecialDiscountGoods セットする salSpecialDiscountGoods
	 */
	public void setSalSpecialDiscountGoods(Integer salSpecialDiscountGoods) {
		this.salSpecialDiscountGoods = salSpecialDiscountGoods;
	}

	/**
	 * @return salPointSpecialDiscountKbn
	 */
	@Column("sal_point_special_discount_kbn")
	public Boolean getSalPointSpecialDiscountKbn() {
		return salPointSpecialDiscountKbn;
	}

	/**
	 * @param salPointSpecialDiscountKbn セットする salPointSpecialDiscountKbn
	 */
	public void setSalPointSpecialDiscountKbn(Boolean salPointSpecialDiscountKbn) {
		this.salPointSpecialDiscountKbn = salPointSpecialDiscountKbn;
	}

	/**
	 * @return salDiscountTicketSales
	 */
	@Column("sal_discount_ticket_sales")
	public Integer getSalDiscountTicketSales() {
		return salDiscountTicketSales;
	}

	/**
	 * @param salDiscountTicketSales セットする salDiscountTicketSales
	 */
	public void setSalDiscountTicketSales(Integer salDiscountTicketSales) {
		this.salDiscountTicketSales = salDiscountTicketSales;
	}

	/**
	 * @return salDiscountTicketGoods
	 */
	@Column("sal_discount_ticket_goods")
	public Integer getSalDiscountTicketGoods() {
		return salDiscountTicketGoods;
	}

	/**
	 * @param salDiscountTicketGoods セットする salDiscountTicketGoods
	 */
	public void setSalDiscountTicketGoods(Integer salDiscountTicketGoods) {
		this.salDiscountTicketGoods = salDiscountTicketGoods;
	}

	/**
	 * @return salPointDiscountTicketKbn
	 */
	@Column("sal_point_discount_ticket_kbn")
	public Boolean getSalPointDiscountTicketKbn() {
		return salPointDiscountTicketKbn;
	}

	/**
	 * @param salPointDiscountTicketKbn セットする salPointDiscountTicketKbn
	 */
	public void setSalPointDiscountTicketKbn(Boolean salPointDiscountTicketKbn) {
		this.salPointDiscountTicketKbn = salPointDiscountTicketKbn;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

}
