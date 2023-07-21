/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="sales")
public class SalesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2389503134479465986L;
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
	private String salTermId;
	/**
	 * 売上No
	 */
	private Integer salesNo;
	/**
	 * 売上日時
	 */
	private Timestamp salSalesDate;
	/**
	 * 売上営業日
	 */
	private Date salOpenDate;
	/**
	 * 曜日コード
	 */
	private String salWeekCd;
	/**
	 * 消費者種別
	 */
	private String salConsumerKbn;
	/**
	 * 顧客名
	 */
	private String salKyaName;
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
	private boolean salSaleFlg;
	/**
	 * 担当コード（販促ユーザーID）
	 */
	private String salHaUserId;
	/**
	 * 担当名（販促ユーザー名）
	 */
	private String salHaUserName;
	/**
	 * 顧客担当コード（販促ユーザーID）
	 */
	private String salKyaTantouCd;
	/**
	 * 顧客担当名（販促ユーザー名）
	 */
	private String salKyaTantouName;
	/**
	 * 売上時消費者税率
	 */
	private Float salConsumptionTaxRate;
	/**
	 * 売上小計
	 */
	private Integer salSubtotal;
	/**
	 * 売上小計（商品別割引後）
	 */
	private Integer salGoodsDiscountSubtotal;
	/**
	 * 金種別ポイント付与単価：率[現金]
	 */
	private Integer	salPointCreateCashPercent;
	/**
	 * 金種別ポイント付与単価：率[クレジット]
	 */
	private Integer salPointCreateCreditPercent;
	/**
	 * 金種別ポイント付与単価：率[金券]
	 */
	private Integer salPointCreateTicketPercent;
	/**
	 * 金種別ポイント付与単価：率[ポイント]
	 */
	private Integer salPointCreatePointPercent;
	/**
	 * 金種別ポイント付与単価：率[売掛金]
	 */
	private Integer salPointCreateReceivablePercent;
	/**
	 * 金種別ポイント付与単価：金額[現金]
	 */
	private Integer salPointCreateCashPrice;
	/**
	 * 金種別ポイント付与単価：金額[クレジット]
	 */
	private Integer salPointCreateCreditPrice;
	/**
	 * 金種別ポイント付与単価：金額[金券]
	 */
	private Integer salPointCreateTicketPrice;
	/**
	 * 金種別ポイント付与単価：金額[ポイント]
	 */
	private Integer salPointCreatePointPrice;
	/**
	 * 金種別ポイント付与単価：金額[ポイント]
	 */
	private Integer salPointCreateReceivablePrice;
	/**
	 * 割引区分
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
	 * 割引額
	 */
	private Integer salDiscount;
	/**
	 * クーポン割引額
	 */
	private Integer salDiscountCoupon;
	/**
	 * 預かり金(現金)
	 */
	private Integer salDepositCash;
	/**
	 * 預かり金(クレジット)
	 */
	private Integer salDepositCredit;
	/**
	 * 預かり金(金券)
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
	 * お釣り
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
	 * 返品伝票フラグ
	 */
	private String salReturnedFlg;
	/**
	 * 返品元店舗コード
	 */
	private Integer salReturnedOfficeCd;
	/**
	 * 返品元端末ID
	 */
	private String salReturnedTermId;
	/**
	 * 返品レシート番号
	 */
	private Integer salReturnedResheetNo;
	/**
	 * 売上時ポイント対象
	 */
	private String salPointTarget;
	/**
	 * 売上時ポイント付与単価
	 */
	private Integer salPointCreatePrice;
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
	 * 売上時ポイントシステム有効
	 */
	private boolean salPointActive;
	/**
	 * 売上時ポイント付与単価％
	 */
	private Integer salPointCreatePercent;
	/**
	 * 売上時ポイント付与現金区分
	 */
	private boolean salPointCashKbn;
	/**
	 * 売上時ポイント付与クレジット区分
	 */
	private boolean salPointCreditKbn;
	/**
	 * 売上時ポイント付与金券区分
	 */
	private boolean salPointTicketKbn;
	/**
	 * 売上時ポイント付与ポイント区分
	 */
	private boolean salPointPointKbn;
	/**
	 * 売上時ポイント付与割引区分
	 */
	private boolean salPointDiscountKbn;
	/**
	 * 売上時ポイント付与クーポン区分
	 */
	private boolean salPointCouponKbn;
	/**
	 * 売上時ポイント付与区分
	 */
	private String salPointCreateKbn;
	/**
	 * 返品営業日
	 */
	private Date salReturnedOpenDate;
	/**
	 * 売上時金券お釣り区分
	 */
	private boolean salTticketChangeKbn;
	/**
	 * 組番号
	 */
	private Integer salGroupNo;
	/**
	 * 指名フラグ
	 */
	private boolean salNominateFlg;
	/**
	 * 売上動向集計済みフラグ
	 */
	private boolean salSalesTrendTotalFlg;
	/**
	 * 紹介フラグ
	 */
	private boolean introductionFlag;
	/**
	 * 売上小計（セール・タイムセール・割引前）
	 */
	private Integer salGoodsSubtotal;
	/**
	 * ECサイトでの売上：true
	 */
	private boolean ecSiteFlg;
    /**
     * 顧客コード（ECサイトで登録）
     */
    private Integer salKokyakuCd;
    /**
     * 顧客名（性）（ECサイトで登録）
     */
    private String salKyaNameSei;
    /**
     * 顧客名（名）（ECサイトで登録）
     */
    private String salKyaNameMei;
    /**
     * 顧客名フリガナ（ECサイトで登録）
     */
    private String salKyaFurigana;
    /**
     * 顧客メールアドレス（ECサイトで登録）
     */
    private String salKyaMailAddress;
    /**
     * 顧客電話番号（ECサイトで登録）
     */
    private String salKyaTel1;
    /**
     * 顧客携帯電話番号（ECサイトで登録）
     */
    private String salKyaMTel1;
    /**
     * 顧客都道府県コード（ECサイトで登録）
     */
    private String salKyaAddCd;
    /**
     * 顧客郵便番号（ECサイトで登録）
     */
    private String salKyaPostNo1;
    /**
     * 顧客住所１（ECサイトで登録）
     */
    private String salKyaAddress1;
    /**
     * 顧客住所２（ECサイトで登録）
     */
    private String salKyaAddress2;
    /**
     * 顧客住所３（ECサイトで登録）
     */
    private String salKyaAddress3;
    /**
     * 決済手数料（ECサイトで登録）
     */
    private Integer salSettlementFee;
    /**
     * 送料（ECサイトで登録）
     */
    private Integer salPostage;
    /**
     * 決済方法コード（ECサイトで登録）
     */
    private String salMethodCd;
    /**
     * 決済方法名（ECサイトで登録）
     */
    private String salMethodName;
    /**
     * 配送会社コード（ECサイトで登録）
     */
    private Integer salPostageCd;
    /**
     * 配送会社名（ECサイトで登録）
     */
    private String salDeliveryCompanyName;
    /**
     * 注文番号（ECサイトで登録）
     */
    private BigDecimal salEcOrderNo;
    /**
     * 決済手数料区分
     */
    private Integer salEcstFeeKbn;
    /**
     * 送料区分
     */
    private Integer salEcstPostageKbn;
    /**
     * 全ての商品が送料無料ならばtrue（ECサイトで登録）
     */
    private boolean salGdPostageFreeFlg;
	/**
	 * 社販フラグ
	 */
	private boolean salCompanySalesFlag;
	/**
	 * 売掛金
	 */
	private Integer salReceivable;
	/**
	 * 売上時ポイント付与対象[売掛金]
	 */
	private boolean salPointReceivableKbn;
	/**
	  * [廃止]特別割引名目ID
	 */
	private Integer salSpecialDiscountId;
	/**
	 * [廃止]特定割引種別区分
	 */
	private String salSpecialDiscountKbn;
	/**
	 * [廃止]特定名目金額割引
	 */
	private Integer salSpecialDiscountPrice;
	/**
	 * [廃止]特定名目比率割引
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
	 * [廃止]特定名目会計割引金額
	 */
	private Integer salSpecialDiscountSales;
	/**
	 * [廃止]特定名目商品割引金額
	 */
	private Integer salSpecialDiscountGoods;
	/**
	 * [廃止]特別割引名目
	 */
	private String salSpecialDiscountName;
	/**
	 * [廃止]売上時ポイント対象除外[特定クーポン]
	 */
	private boolean salPointSpecialDiscountKbn;
	/**
	 * 売上時ポイント対象除外[割引券]
	 */
	private boolean salPointDiscountTicketKbn;
	/**
	 * ポイント金種別設定フラグ
	 */
	private boolean salPointDenominationFlag;
	/**
	 * 売上メモ
	 */
	private String salMemo;
	/**
	 * オフィス来店回数
	 */
	private Integer salOfficeVisitCnt;
	/**
	 * 内税対象額
	 */
	private Integer salInConsumptionPrice;
	/**
	 * 内税額
	 */
	private Integer salInConsumptionTax;
	/**
	 * 外税対象額
	 */
	private Integer salExConsumptionPrice;
	/**
	 * 外税額
	 */
	private Integer salExConsumptionTax;
	/**
	 * 送金金額
	 */
	private Integer salDepositRemittance;
	/**
	 * 振込金額
	 */
	private Integer salDepositTransfer;
	/**
	 * 振替金額
	 */
	private Integer salDepositChange;
	/**
	 * 売上時来店ポイント
	 */
	private Integer salPointVisit;
	/**
	 * 売上時消費税の扱い(TRUE:税抜きで計算、FALSE:税込みで計算)
	 */
	private Boolean salPointConsumptionTaxKbn;
	/**
	 * 売上金額[非課税商品券売上]
	 */
	private Integer salSaleProceedsTaxfree;
	/**
	 * マイレージ円割引
	 */
	private Integer salKmDiscountPrice;
	/**
	 * マイレージ％割引
	 */
	private Integer salKmDiscountPercent;
	/**
	 * マイレージ割引額
	 */
	private Integer salDiscountKm;
	/**
	 * ポイント対象除外[マイレージ](TRUE:除外する、FALSE:除外しない)
	 */
	private Boolean salPointKmKbn;
    /**
     * 割引券合計割引金額
     */
    private Integer salDiscountTicketSales;
    /**
     * 割引券商品割引金額
     */
    private Integer salDiscountTicketGoods;
	/**
	 * チケット状況区分（購入：0,解約：1,返品：2,切替：3,追加）
	 */
	private Integer salesTicketsKbn;
	/**
	 * マイナス会計フラグ
	 */
	private Boolean minusSalesFlg;
	/**
	 * 組客支払者会員番号
	 */
	private String salKumikyakuPayerKaiinNo;

//以下DB以外の項目

	/**
	 * 割引合計用
	 */
	private Integer discountTotal;
	/**
	 * 担当スタイリスト（文字数カット）
	 */
	private String cutSalHaUserName;
	/**
	 * サービス
	 */
	private String service;
	/**
	 * 売上情報インポート時のエラーを示すフラグ
	 */
	private boolean importError;
	/**
     * 店舗名
     */
    private String ofName;
	/**
     * 店舗名カナ
     */
    private String ofKname;
    /**
     * 売上時チャージ利用料金（複数チャージチケット利用できるので合計値）
     */
    private Integer usedChargePrice;
    /**
     * 利用されたコースチケット名
     */
    private String courseTickets;
	/**
	 * 組客のレシート番号
	 */
	private Integer sal_group_sales_no;
	/**
	 * 電子カルテイメージフラグ（画像が登録されている場合true 登録されていない場合false）
	 */
	private boolean karteImageFlag;
	/**
	 * 割引券のリスト
	 */
	private List<PDiscountTicketDto> discountTicketDetails;
	/**
	 * レジ担当者名
	 */
	private String salRegUserName;
	/**
	 * 施術時間
	 */
	private Integer workingMins;
	/**
	 * 店舗紹介 アイキャッチ画像 絶対URL
	 */
	private String syoukaiEyeCatchingImgUrl;

	/**
	 * displayHistoryPriceFlg
	 */
	private boolean displayHistoryPriceFlg;
	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo 設定する salesNo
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
	 * @param salSalesDate 設定する salSalesDate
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
	 * @param salConsumerKbn 設定する salConsumerKbn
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
	 * @param salKaiinNo 設定する salKaiinNo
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
	 * @param salHeadCount 設定する salHeadCount
	 */
	public void setSalHeadCount(Integer salHeadCount) {
		this.salHeadCount = salHeadCount;
	}

	/**
	 * @return salSaleFlg
	 */
	@Column("sal_sale_flg")
	public boolean isSalSaleFlg() {
		return salSaleFlg;
	}

	/**
	 * @param salSaleFlg 設定する salSaleFlg
	 */
	public void setSalSaleFlg(boolean salSaleFlg) {
		this.salSaleFlg = salSaleFlg;
	}

	/**
	 * @return salTermId
	 */
	@Column("sal_term_id")
	public String getSalTermId() {
		return salTermId;
	}

	/**
	 * @param salTermId 設定する salTermId
	 */
	public void setSalTermId(String salTermId) {
		this.salTermId = salTermId;
	}

	/**
	 * @return salHaUserId
	 */
	@Column("sal_ha_user_id")
	public String getSalHaUserId() {
		return salHaUserId;
	}

	/**
	 * @param salHaUserId 設定する salHaUserId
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
	 * @param salConsumptionTaxRate 設定する salConsumptionTaxRate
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
	 * @param salSubtotal 設定する salSubtotal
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
	 * @param salDiscountKbn 設定する salDiscountKbn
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
	 * @param salDiscountPrice 設定する salDiscountPrice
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
	 * @param salDiscountPercent 設定する salDiscountPercent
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
	 * @param salDepositCash 設定する salDepositCash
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
	 * @param salDepositCredit 設定する salDepositCredit
	 */
	public void setSalDepositCredit(Integer salDepositCredit) {
		this.salDepositCredit = salDepositCredit;
	}

	/**
	 * @return salDepositTicket
	 */
	@Column("sal_deposit_ticket")
	//2011/06/23 Hamada add DBの型がIntegerなのにStringで定義されている
	// 他の預かり金はIntegrで定義されているのでIntegerに変更
	// ※角田さんに確認済み
//	public String getSalDepositTicket() {
	public Integer getSalDepositTicket() {
		return salDepositTicket;
	}

	/**
	 * @param salDepositTicket 設定する salDepositTicket
	 */
	//2011/06/23 Hamada add DBの型がIntegerなのにStringで定義されている
	// 他の預かり金はIntegrで定義されているのでIntegerに変更
	// ※角田さんに確認済み
//	public void setSalDepositTicket(String salDepositTicket) {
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
	 * @param salUsePoint 設定する salUsePoint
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
	 * @param salTotal 設定する salTotal
	 */
	public void setSalTotal(Integer salTotal) {
		this.salTotal = salTotal;
	}

	/**
	 * @return salAccrualPoint
	 */
	@Column("sal_accrual_point")
	public Integer getSalAccrualPoint() {
		return salAccrualPoint;
	}

	/**
	 * @param salAccrualPoint 設定する salAccrualPoint
	 */
	public void setSalAccrualPoint(Integer salAccrualPoint) {
		this.salAccrualPoint = salAccrualPoint;
	}

	/**
	 * @return salPointTarget
	 */
	@Column("sal_point_target")
	public String getSalPointTarget() {
		return salPointTarget;
	}

	/**
	 * @param salPointTarget 設定する salPointTarget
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
	 * @param salPointCreatePrice 設定する salPointCreatePrice
	 */
	public void setSalPointCreatePrice(Integer salPointCreatePrice) {
		this.salPointCreatePrice = salPointCreatePrice;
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
	 * @return salReturnedResheetNo
	 */
	 @Column("sal_returned_resheet_no")
	public Integer getSalReturnedResheetNo() {
		return salReturnedResheetNo;
	}

	/**
	 * @param salReturnedResheetNo 設定する salReturnedResheetNo
	 */
	public void setSalReturnedResheetNo(Integer salReturnedResheetNo) {
		this.salReturnedResheetNo = salReturnedResheetNo;
	}

	@Column("sal_total_point")
	public Integer getSalTotalPoint() {
		return salTotalPoint;
	}

	public void setSalTotalPoint(Integer salTotalPoint) {
		this.salTotalPoint = salTotalPoint;
	}

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("sal_change")
	public Integer getSalChange() {
		return salChange;
	}

	public void setSalChange(Integer salChange) {
		this.salChange = salChange;
	}
	@Column("sal_douki")
	public String getSalDouki() {
		return salDouki;
	}

	public void setSalDouki(String salDouki) {
		this.salDouki = salDouki;
	}

	@Column("sal_week_cd")
	public String getSalWeekCd() {
		return salWeekCd;
	}

	public void setSalWeekCd(String salWeekCd) {
		this.salWeekCd = salWeekCd;
	}

	@Column("sal_goods_discount_subtotal")
	public Integer getSalGoodsDiscountSubtotal() {
		return salGoodsDiscountSubtotal;
	}

	public void setSalGoodsDiscountSubtotal(Integer salGoodsDiscountSubtotal) {
		this.salGoodsDiscountSubtotal = salGoodsDiscountSubtotal;
	}
	
	@Column("sal_point_create_cash_percent")
	public Integer getSalPointCreateCashPercent() {
		return salPointCreateCashPercent;
	}

	public void setSalPointCreateCashPercent(Integer salPointCreateCashPercent) {
		this.salPointCreateCashPercent = salPointCreateCashPercent;
	}
	
	@Column("sal_point_create_credit_percent")
	public Integer getSalPointCreateCreditPercent() {
		return salPointCreateCreditPercent;
	}

	public void setSalPointCreateCreditPercent(Integer salPointCreateCreditPercent) {
		this.salPointCreateCreditPercent = salPointCreateCreditPercent;
	}
	
	@Column("sal_point_create_ticket_percent")
	public Integer getSalPointCreateTicketPercent() {
		return salPointCreateTicketPercent;
	}

	public void setSalPointCreateTicketPercent(Integer salPointCreateTicketPercent) {
		this.salPointCreateTicketPercent = salPointCreateTicketPercent;
	}
	
	@Column("sal_point_create_point_percent")
	public Integer getSalPointCreatePointPercent() {
		return salPointCreatePointPercent;
	}

	public void setSalPointCreatePointPercent(Integer salPointCreatePointPercent) {
		this.salPointCreatePointPercent = salPointCreatePointPercent;
	}

	@Column("sal_point_create_receivable_percent")
	public Integer getSalPointCreateReceivablePercent() {
		return salPointCreateReceivablePercent;
	}

	public void setSalPointCreateReceivablePercent(Integer salPointCreateReceivablePercent) {
		this.salPointCreateReceivablePercent = salPointCreateReceivablePercent;
	}
	
	@Column("sal_point_create_cash_price")
	public Integer getSalPointCreateCashPrice() {
		return salPointCreateCashPrice;
	}

	public void setSalPointCreateCashPrice(Integer salPointCreateCashPrice) {
		this.salPointCreateCashPrice = salPointCreateCashPrice;
	}

	@Column("sal_point_create_credit_price")
	public Integer getSalPointCreateCreditPrice() {
		return salPointCreateCreditPrice;
	}

	public void setSalPointCreateCreditPrice(Integer salPointCreateCreditPrice) {
		this.salPointCreateCreditPrice = salPointCreateCreditPrice;
	}

	@Column("sal_point_create_ticket_price")
	public Integer getSalPointCreateTicketPrice() {
		return salPointCreateTicketPrice;
	}

	public void setSalPointCreateTicketPrice(Integer salPointCreateTicketPrice) {
		this.salPointCreateTicketPrice = salPointCreateTicketPrice;
	}
	
	@Column("sal_point_create_point_price")
	public Integer getSalPointCreatePointPrice() {
		return salPointCreatePointPrice;
	}

	public void setSalPointCreatePointPrice(Integer salPointCreatePointPrice) {
		this.salPointCreatePointPrice = salPointCreatePointPrice;
	}
	
	@Column("sal_point_create_receivable_price")
	public Integer getSalPointCreateReceivablePrice() {
		return salPointCreateReceivablePrice;
	}

	public void setSalPointCreateReceivablePrice(Integer salPointCreateReceivablePrice) {
		this.salPointCreateReceivablePrice = salPointCreateReceivablePrice;
	}
	
	@Column("sal_open_date")
	public Date getSalOpenDate() {
		return salOpenDate;
	}

	public void setSalOpenDate(Date salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	@Column("sal_discount")
	public Integer getSalDiscount() {
		return salDiscount;
	}

	public void setSalDiscount(Integer salDiscount) {
		this.salDiscount = salDiscount;
	}

	@Column("sal_discount_coupon")
	public Integer getSalDiscountCoupon() {
		return salDiscountCoupon;
	}

	public void setSalDiscountCoupon(Integer salDiscountCoupon) {
		this.salDiscountCoupon = salDiscountCoupon;
	}


	@Column("sal_returned_flg")
	public String getSalReturnedFlg() {
		return salReturnedFlg;
	}

	public void setSalReturnedFlg(String salReturnedFlg) {
		this.salReturnedFlg = salReturnedFlg;
	}

	@Column("sal_ha_user_name")
	public String getSalHaUserName() {
		return salHaUserName;
	}

	public void setSalHaUserName(String salHaUserName) {
		this.salHaUserName = salHaUserName;
	}

	@Column("sal_kya_tantou_cd")
	public String getSalKyaTantouCd() {
		return salKyaTantouCd;
	}

	public void setSalKyaTantouCd(String salKyaTantouCd) {
		this.salKyaTantouCd = salKyaTantouCd;
	}
	@Column("sal_kya_tantou_name")
	public String getSalKyaTantouName() {
		return salKyaTantouName;
	}

	public void setSalKyaTantouName(String salKyaTantouName) {
		this.salKyaTantouName = salKyaTantouName;
	}

	@Column("sal_kya_name")
	public String getSalKyaName() {
		return salKyaName;
	}

	public void setSalKyaName(String salKyaName) {
		this.salKyaName = salKyaName;
	}

	public Integer getDiscountTotal() {
		return discountTotal;
	}

	public void setDiscountTotal(Integer discountTotal) {
		this.discountTotal = discountTotal;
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
	 * @return cutSalHaUserName
	 */
	public String getCutSalHaUserName() {
		return cutSalHaUserName;
	}

	/**
	 * @param cutSalHaUserName セットする cutSalHaUserName
	 */
	public void setCutSalHaUserName(String cutSalHaUserName) {
		this.cutSalHaUserName = cutSalHaUserName;
	}

	/**
	 * @return service
	 */
	public String getService() {
		return service;
	}

	/**
	 * @param service セットする service
	 */
	public void setService(String service) {
		this.service = service;
	}

	/**
	 * @return importError
	 */
	public boolean isImportError() {
		return importError;
	}

	/**
	 * @param importError 設定する importError
	 */
	public void setImportError(boolean importError) {
		this.importError = importError;
	}

	/**
	 *
	 * @return salPointActive
	 */
	@Column("sal_point_active")
	public boolean getSalPointActive() {
		return salPointActive;
	}

	/**
	 *
	 * @param salPointActive 設定する salPointActive
	 */
	public void setSalPointActive(boolean salPointActive) {
		this.salPointActive = salPointActive;
	}

	/**
	 *
	 * @return getSalPointCreatePercent
	 */
	@Column("sal_point_create_percent")
	public Integer getSalPointCreatePercent() {
		return salPointCreatePercent;
	}

	/**
	 *
	 * @param salPointCreatePercent 設定する salPointCreatePercent
	 */
	public void setSalPointCreatePercent(Integer salPointCreatePercent) {
		this.salPointCreatePercent = salPointCreatePercent;
	}

	/**
	 *
	 * @return getSalPointCashKbn
	 */
	@Column("sal_point_cash_kbn")
	public boolean getSalPointCashKbn() {
		return salPointCashKbn;
	}

	/**
	 *
	 * @param salPointCashKbn 設定する salPointCashKbn
	 */
	public void setSalPointCashKbn(boolean salPointCashKbn) {
		this.salPointCashKbn = salPointCashKbn;
	}

	/**
	 *
	 * @return getSalPointCashKbn
	 */
	@Column("sal_point_credit_kbn")
	public boolean getSalPointCreditKbn() {
		return salPointCreditKbn;
	}

	/**
	 *
	 * @param salPointCreditKbn 設定する salPointCreditKbn
	 */
	public void setSalPointCreditKbn(boolean salPointCreditKbn) {
		this.salPointCreditKbn = salPointCreditKbn;
	}

	/**
	 *
	 * @return getSalPointTicketKbn
	 */
	@Column("sal_point_ticket_kbn")
	public boolean getSalPointTicketKbn() {
		return salPointTicketKbn;
	}

	/**
	 *
	 * @param salPointTicketKbn 設定する salPointTicketKbn
	 */
	public void setSalPointTicketKbn(boolean salPointTicketKbn) {
		this.salPointTicketKbn = salPointTicketKbn;
	}

	/**
	 *
	 * @return getSalPointTicketKbn
	 */
	@Column("sal_point_point_kbn")
	public boolean getSalPointPointKbn() {
		return salPointPointKbn;
	}

	/**
	 *
	 * @param salPointTicketKbn 設定する salPointTicketKbn
	 */
	public void setSalPointPointKbn(boolean salPointPointKbn) {
		this.salPointPointKbn = salPointPointKbn;
	}

	/**
	 *
	 * @return salPointDiscountKbn
	 */
	@Column("sal_point_discount_kbn")
	public boolean getSalPointDiscountKbn() {
		return salPointDiscountKbn;
	}

	/**
	 *
	 * @param salPointDiscountKbn 設定する salPointDiscountKbn
	 */
	public void setSalPointDiscountKbn(boolean salPointDiscountKbn) {
		this.salPointDiscountKbn = salPointDiscountKbn;
	}

	/**
	 *
	 * @return salPointDiscountKbn
	 */
	@Column("sal_point_coupon_kbn")
	public boolean getSalPointCouponKbn() {
		return salPointCouponKbn;
	}

	/**
	 *
	 * @param salPointCouponKbn 設定する salPointCouponKbn
	 */
	public void setSalPointCouponKbn(boolean salPointCouponKbn) {
		this.salPointCouponKbn = salPointCouponKbn;
	}

	/**
	 *
	 * @return salPointDiscountKbn
	 */
	@Column("sal_point_create_kbn")
	public String getSalPointCreateKbn() {
		return salPointCreateKbn;
	}

	/**
	 *
	 * @param salPointCreateKbn 設定する salPointCreateKbn
	 */
	public void setSalPointCreateKbn(String salPointCreateKbn) {
		this.salPointCreateKbn = salPointCreateKbn;
	}

	/**
	 *
	 * @return salReturnedOpenDate
	 */
	@Column("sal_returned_open_date")
	public Date getSalReturnedOpenDate() {
		return salReturnedOpenDate;
	}

	/**
	 *
	 * @param salPointCreateKbn 設定する salPointCreateKbn
	 */
	public void setSalReturnedOpenDate(Date salReturnedOpenDate) {
		this.salReturnedOpenDate = salReturnedOpenDate;
	}

	/**
	 *
	 * @return salTticketChangeKbn
	 */
	@Column("sal_ticket_change_kbn")
	public boolean getSalTticketChangeKbn() {
		return salTticketChangeKbn;
	}

	/**
	 *
	 * @param salTticketChangeKbn 設定する salTticketChangeKbn
	 */
	public void setSalTticketChangeKbn(boolean salTticketChangeKbn) {
		this.salTticketChangeKbn = salTticketChangeKbn;
	}

	/**
	 *
	 * @return salGroupNo
	 */
	@Column("sal_group_no")
	public Integer getSalGroupNo() {
		return salGroupNo;
	}

	/**
	 *
	 * @param salGroupNo 設定する salGroupNo
	 */
	public void setSalGroupNo(Integer salGroupNo) {
		this.salGroupNo = salGroupNo;
	}

	/**
	 *
	 * @return salNominateFlg
	 */
	@Column("sal_nominate_flg")
	public boolean isSalNominateFlg() {
		return salNominateFlg;
	}

	/**
	 *
	 * @param salNominateFlg 設定する salNominateFlg
	 */
	public void setSalNominateFlg(boolean salNominateFlg) {
		this.salNominateFlg = salNominateFlg;
	}

	/**
	 *
	 * @return salSalesTrendTotalFlg
	 */
	@Column("sal_sales_trend_total_flg")
	public boolean isSalSalesTrendTotalFlg() {
		return salSalesTrendTotalFlg;
	}

	/**
	 *
	 * @param salSalesTrendTotalFlg 設定する salSalesTrendTotalFlg
	 */
	public void setSalSalesTrendTotalFlg(boolean salSalesTrendTotalFlg) {
		this.salSalesTrendTotalFlg = salSalesTrendTotalFlg;
	}
	
	/**
	 *
	 * @return introductionFlag
	 */
	@Column("introduction_flag")
	public boolean isIntroductionFlag() {
		return introductionFlag;
	}

	/**
	 *
	 * @param introductionFlag 設定する introductionFlag
	 */
	public void setIntroductionFlag(boolean introductionFlag) {
		this.introductionFlag = introductionFlag;
	}
	
	/**
	 * @return salPointDenominationFlag
	 */
	@Column("sal_point_denomination_flag")
	public boolean isSalPointDenominationFlag() {
		return salPointDenominationFlag;
	}

	/**
	 * @param salPointDenominationFlag セットする salPointDenominationFlag
	 */
	public void setSalPointDenominationFlag(boolean salPointDenominationFlag) {
		this.salPointDenominationFlag = salPointDenominationFlag;
	}
	
	/**
	 *
	 * @return salGroupNo
	 */
	@Column("sal_goods_subtotal")
	public Integer getSalGoodsSubtotal() {
		return salGoodsSubtotal;
	}

	/**
	 *
	 * @param salGoodsSubtotal 設定する salGoodsSubtotal
	 */
	public void setSalGoodsSubtotal(Integer salGoodsSubtotal) {
		this.salGoodsSubtotal = salGoodsSubtotal;
	}

	/**
	 * @return ecSiteFlg
	 */
	public boolean isEcSiteFlg() {
		return ecSiteFlg;
	}

	/**
	 * @param ecSiteFlg セットする ecSiteFlg
	 */
	public void setEcSiteFlg(boolean ecSiteFlg) {
		this.ecSiteFlg = ecSiteFlg;
	}

	/**
	 * @return salKokyakuCd
	 */
	public Integer getSalKokyakuCd() {
		return salKokyakuCd;
	}

	/**
	 * @param salKokyakuCd セットする salKokyakuCd
	 */
	public void setSalKokyakuCd(Integer salKokyakuCd) {
		this.salKokyakuCd = salKokyakuCd;
	}

	/**
	 * @return salKyaNameSei
	 */
	public String getSalKyaNameSei() {
		return salKyaNameSei;
	}

	/**
	 * @param salKyaNameSei セットする salKyaNameSei
	 */
	public void setSalKyaNameSei(String salKyaNameSei) {
		this.salKyaNameSei = salKyaNameSei;
	}

	/**
	 * @return salKyaNameMei
	 */
	public String getSalKyaNameMei() {
		return salKyaNameMei;
	}

	/**
	 * @param salKyaNameMei セットする salKyaNameMei
	 */
	public void setSalKyaNameMei(String salKyaNameMei) {
		this.salKyaNameMei = salKyaNameMei;
	}

	/**
	 * @return salKyaFurigana
	 */
	public String getSalKyaFurigana() {
		return salKyaFurigana;
	}

	/**
	 * @param salKyaFurigana セットする salKyaFurigana
	 */
	public void setSalKyaFurigana(String salKyaFurigana) {
		this.salKyaFurigana = salKyaFurigana;
	}

	/**
	 * @return salKyaMailAddress
	 */
	public String getSalKyaMailAddress() {
		return salKyaMailAddress;
	}

	/**
	 * @param salKyaMailAddress セットする salKyaMailAddress
	 */
	public void setSalKyaMailAddress(String salKyaMailAddress) {
		this.salKyaMailAddress = salKyaMailAddress;
	}

	/**
	 * @return salKyaTel1
	 */
	public String getSalKyaTel1() {
		return salKyaTel1;
	}

	/**
	 * @param salKyaTel1 セットする salKyaTel1
	 */
	public void setSalKyaTel1(String salKyaTel1) {
		this.salKyaTel1 = salKyaTel1;
	}

	/**
	 * @return salKyaMTel1
	 */
	public String getSalKyaMTel1() {
		return salKyaMTel1;
	}

	/**
	 * @param salKyaMTel1 セットする salKyaMTel1
	 */
	public void setSalKyaMTel1(String salKyaMTel1) {
		this.salKyaMTel1 = salKyaMTel1;
	}

	/**
	 * @return salKyaAddCd
	 */
	public String getSalKyaAddCd() {
		return salKyaAddCd;
	}

	/**
	 * @param salKyaAddCd セットする salKyaAddCd
	 */
	public void setSalKyaAddCd(String salKyaAddCd) {
		this.salKyaAddCd = salKyaAddCd;
	}

	/**
	 * @return salKyaPostNo1
	 */
	public String getSalKyaPostNo1() {
		return salKyaPostNo1;
	}

	/**
	 * @param salKyaPostNo1 セットする salKyaPostNo1
	 */
	public void setSalKyaPostNo1(String salKyaPostNo1) {
		this.salKyaPostNo1 = salKyaPostNo1;
	}

	/**
	 * @return salKyaAddress1
	 */
	public String getSalKyaAddress1() {
		return salKyaAddress1;
	}

	/**
	 * @param salKyaAddress1 セットする salKyaAddress1
	 */
	public void setSalKyaAddress1(String salKyaAddress1) {
		this.salKyaAddress1 = salKyaAddress1;
	}

	/**
	 * @return salKyaAddress2
	 */
	public String getSalKyaAddress2() {
		return salKyaAddress2;
	}

	/**
	 * @param salKyaAddress2 セットする salKyaAddress2
	 */
	public void setSalKyaAddress2(String salKyaAddress2) {
		this.salKyaAddress2 = salKyaAddress2;
	}

	/**
	 * @return salKyaAddress3
	 */
	public String getSalKyaAddress3() {
		return salKyaAddress3;
	}

	/**
	 * @param salKyaAddress3 セットする salKyaAddress3
	 */
	public void setSalKyaAddress3(String salKyaAddress3) {
		this.salKyaAddress3 = salKyaAddress3;
	}

	/**
	 * @return salSettlementFee
	 */
	public Integer getSalSettlementFee() {
		return salSettlementFee;
	}

	/**
	 * @param salSettlementFee セットする salSettlementFee
	 */
	public void setSalSettlementFee(Integer salSettlementFee) {
		this.salSettlementFee = salSettlementFee;
	}

	/**
	 * @return salPostage
	 */
	public Integer getSalPostage() {
		return salPostage;
	}

	/**
	 * @param salPostage セットする salPostage
	 */
	public void setSalPostage(Integer salPostage) {
		this.salPostage = salPostage;
	}

	/**
	 * @return salMethodCd
	 */
	public String getSalMethodCd() {
		return salMethodCd;
	}

	/**
	 * @param salMethodCd セットする salMethodCd
	 */
	public void setSalMethodCd(String salMethodCd) {
		this.salMethodCd = salMethodCd;
	}

	/**
	 * @return salMethodName
	 */
	public String getSalMethodName() {
		return salMethodName;
	}

	/**
	 * @param salMethodName セットする salMethodName
	 */
	public void setSalMethodName(String salMethodName) {
		this.salMethodName = salMethodName;
	}

	/**
	 * @return salPostageCd
	 */
	public Integer getSalPostageCd() {
		return salPostageCd;
	}

	/**
	 * @param salPostageCd セットする salPostageCd
	 */
	public void setSalPostageCd(Integer salPostageCd) {
		this.salPostageCd = salPostageCd;
	}

	/**
	 * @return salDeliveryCompanyName
	 */
	public String getSalDeliveryCompanyName() {
		return salDeliveryCompanyName;
	}

	/**
	 * @param salDeliveryCompanyName セットする salDeliveryCompanyName
	 */
	public void setSalDeliveryCompanyName(String salDeliveryCompanyName) {
		this.salDeliveryCompanyName = salDeliveryCompanyName;
	}

	/**
	 * @return salEcOrderNo
	 */
	public BigDecimal getSalEcOrderNo() {
		return salEcOrderNo;
	}

	/**
	 * @param salEcOrderNo セットする salEcOrderNo
	 */
	public void setSalEcOrderNo(BigDecimal salEcOrderNo) {
		this.salEcOrderNo = salEcOrderNo;
	}

	/**
	 * @return salEcstFeeKbn
	 */
	public Integer getSalEcstFeeKbn() {
		return salEcstFeeKbn;
	}

	/**
	 * @param salEcstFeeKbn セットする salEcstFeeKbn
	 */
	public void setSalEcstFeeKbn(Integer salEcstFeeKbn) {
		this.salEcstFeeKbn = salEcstFeeKbn;
	}

	/**
	 * @return salEcstPostageKbn
	 */
	public Integer getSalEcstPostageKbn() {
		return salEcstPostageKbn;
	}

	/**
	 * @param salEcstPostageKbn セットする salEcstPostageKbn
	 */
	public void setSalEcstPostageKbn(Integer salEcstPostageKbn) {
		this.salEcstPostageKbn = salEcstPostageKbn;
	}

	/**
	 * @return salGdPostageFreeFlg
	 */
	public boolean isSalGdPostageFreeFlg() {
		return salGdPostageFreeFlg;
	}

	/**
	 * @param salGdPostageFreeFlg セットする salGdPostageFreeFlg
	 */
	public void setSalGdPostageFreeFlg(boolean salGdPostageFreeFlg) {
		this.salGdPostageFreeFlg = salGdPostageFreeFlg;
	}

	/**
	 * @return salCompanySalesFlag
	 */
	public boolean isSalCompanySalesFlag() {
		return salCompanySalesFlag;
	}

	/**
	 * @param salCompanySalesFlag セットする salCompanySalesFlag
	 */
	public void setSalCompanySalesFlag(boolean salCompanySalesFlag) {
		this.salCompanySalesFlag = salCompanySalesFlag;
	}

	/**
	 * @return salReceivable
	 */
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
	public boolean isSalPointReceivableKbn() {
		return salPointReceivableKbn;
	}

	/**
	 * @param salPointReceivableKbn セットする salPointReceivableKbn
	 */
	public void setSalPointReceivableKbn(boolean salPointReceivableKbn) {
		this.salPointReceivableKbn = salPointReceivableKbn;
	}

	/**
	 * @return salSpecialDiscountId
	 */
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
	 * @return salSpecialDiscountName
	 */
	public String getSalSpecialDiscountName() {
		return salSpecialDiscountName;
	}

	/**
	 * @param salSpecialDiscountName セットする salSpecialDiscountName
	 */
	public void setSalSpecialDiscountName(String salSpecialDiscountName) {
		this.salSpecialDiscountName = salSpecialDiscountName;
	}

	/**
	 * @return salPointSpecialDiscountKbn
	 */
	public boolean isSalPointSpecialDiscountKbn() {
		return salPointSpecialDiscountKbn;
	}

	/**
	 * @param salPointSpecialDiscountKbn セットする salPointSpecialDiscountKbn
	 */
	public void setSalPointSpecialDiscountKbn(boolean salPointSpecialDiscountKbn) {
		this.salPointSpecialDiscountKbn = salPointSpecialDiscountKbn;
	}

	/**
	 * @return salPointDiscountTicketKbn
	 */
	public boolean isSalPointDiscountTicketKbn() {
		return salPointDiscountTicketKbn;
	}

	/**
	 * @param salPointDiscountTicketKbn セットする salPointDiscountTicketKbn
	 */
	public void setSalPointDiscountTicketKbn(boolean salPointDiscountTicketKbn) {
		this.salPointDiscountTicketKbn = salPointDiscountTicketKbn;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return usedChargePrice
	 */
	public Integer getUsedChargePrice() {
		return usedChargePrice;
	}

	/**
	 * @param usedChargePrice セットする usedChargePrice
	 */
	public void setUsedChargePrice(Integer usedChargePrice) {
		this.usedChargePrice = usedChargePrice;
	}

	/**
	 * @return courseTickets
	 */
	public String getCourseTickets() {
		return courseTickets;
	}

	/**
	 * @param courseTickets セットする courseTickets
	 */
	public void setCourseTickets(String courseTickets) {
		this.courseTickets = courseTickets;
	}

	/**
	 * @return salMemo
	 */
	public String getSalMemo() {
		return salMemo;
	}

	/**
	 * @param salMemo セットする salMemo
	 */
	public void setSalMemo(String salMemo) {
		this.salMemo = salMemo;
	}

	/**
	 * @return salOfficeVisitCnt
	 */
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
	 * @param sal_group_sales_no セットする sal_group_sales_no
	 */
	public void setSal_group_sales_no(Integer sal_group_sales_no) {
		this.sal_group_sales_no = sal_group_sales_no;
	}

	/**
	 * @return sal_group_sales_no
	 */
	public Integer getSal_group_sales_no() {
		return sal_group_sales_no;
	}

	/**
	 * @return salInConsumptionPrice
	 */
	@Column("sal_in_consumption_price")
	public Integer getSalInConsumptionPrice() {
		return salInConsumptionPrice;
	}

	/**
	 * @param salInConsumptionPrice セットする salInConsumptionPrice
	 */
	public void setSalInConsumptionPrice(Integer salInConsumptionPrice) {
		this.salInConsumptionPrice = salInConsumptionPrice;
	}

	/**
	 * @return salInConsumptionTax
	 */
	@Column("sal_in_consumption_tax")
	public Integer getSalInConsumptionTax() {
		return salInConsumptionTax;
	}

	/**
	 * @param salInConsumptionTax セットする salInConsumptionTax
	 */
	public void setSalInConsumptionTax(Integer salInConsumptionTax) {
		this.salInConsumptionTax = salInConsumptionTax;
	}

	/**
	 * @return salExConsumptionPrice
	 */
	@Column("sal_ex_consumption_price")
	public Integer getSalExConsumptionPrice() {
		return salExConsumptionPrice;
	}

	/**
	 * @param salExConsumptionPrice セットする salExConsumptionPrice
	 */
	public void setSalExConsumptionPrice(Integer salExConsumptionPrice) {
		this.salExConsumptionPrice = salExConsumptionPrice;
	}

	/**
	 * @return salExConsumptionTax
	 */
	@Column("sal_ex_consumption_tax")
	public Integer getSalExConsumptionTax() {
		return salExConsumptionTax;
	}

	/**
	 * @param salExConsumptionTax セットする salExConsumptionTax
	 */
	public void setSalExConsumptionTax(Integer salExConsumptionTax) {
		this.salExConsumptionTax = salExConsumptionTax;
	}

	/**
	 * @return salDepositRemittance
	 */
	public Integer getSalDepositRemittance() {
		return salDepositRemittance;
	}

	/**
	 * @param salDepositRemittance セットする salDepositRemittance
	 */
	public void setSalDepositRemittance(Integer salDepositRemittance) {
		this.salDepositRemittance = salDepositRemittance;
	}

	/**
	 * @return salDepositTransfer
	 */
	public Integer getSalDepositTransfer() {
		return salDepositTransfer;
	}

	/**
	 * @param salDepositTransfer セットする salDepositTransfer
	 */
	public void setSalDepositTransfer(Integer salDepositTransfer) {
		this.salDepositTransfer = salDepositTransfer;
	}

	/**
	 * @return salDepositChange
	 */
	public Integer getSalDepositChange() {
		return salDepositChange;
	}

	/**
	 * @param salDepositChange セットする salDepositChange
	 */
	public void setSalDepositChange(Integer salDepositChange) {
		this.salDepositChange = salDepositChange;
	}

    /**
	 * @return salPointVisit
	 */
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
	public Boolean isSalPointConsumptionTaxKbn() {
		return salPointConsumptionTaxKbn;
	}

	/**
	 * @param salPointConsumptionTaxKbn セットする salPointConsumptionTaxKbn
	 */
	public void setSalPointConsumptionTaxKbn(Boolean salPointConsumptionTaxKbn) {
		this.salPointConsumptionTaxKbn = salPointConsumptionTaxKbn;
	}

	/**
	 * @return salSaleProceedsTaxfree
	 */
	public Integer getSalSaleProceedsTaxfree() {
		return salSaleProceedsTaxfree;
	}

	/**
	 * @param salSaleProceedsTaxfree セットする salSaleProceedsTaxfree
	 */
	public void setSalSaleProceedsTaxfree(Integer salSaleProceedsTaxfree) {
		this.salSaleProceedsTaxfree = salSaleProceedsTaxfree;
	}

	/**
	 * @return salKmDiscountPrice
	 */
	public Integer getSalKmDiscountPrice() {
		return salKmDiscountPrice;
	}

	/**
	 * @param salKmDiscountPrice セットする salKmDiscountPrice
	 */
	public void setSalKmDiscountPrice(Integer salKmDiscountPrice) {
		this.salKmDiscountPrice = salKmDiscountPrice;
	}

	/**
	 * @return salKmDiscountPercent
	 */
	public Integer getSalKmDiscountPercent() {
		return salKmDiscountPercent;
	}

	/**
	 * @param salKmDiscountPercent セットする salKmDiscountPercent
	 */
	public void setSalKmDiscountPercent(Integer salKmDiscountPercent) {
		this.salKmDiscountPercent = salKmDiscountPercent;
	}

	/**
	 * @return salDiscountKm
	 */
	public Integer getSalDiscountKm() {
		return salDiscountKm;
	}

	/**
	 * @param salDiscountKm セットする salDiscountKm
	 */
	public void setSalDiscountKm(Integer salDiscountKm) {
		this.salDiscountKm = salDiscountKm;
	}

	/**
	 * @return salPointKmKbn
	 */
	public Boolean isSalPointKmKbn() {
		return salPointKmKbn;
	}

	/**
	 * @param salPointKmKbn セットする salPointKmKbn
	 */
	public void setSalPointKmKbn(Boolean salPointKmKbn) {
		this.salPointKmKbn = salPointKmKbn;
	}

	/**
	 * @return karteImageFlag
	 */
	public boolean isKarteImageFlag() {
		return karteImageFlag;
	}

	/**
	 * @param karteImageFlag セットする karteImageFlag
	 */
	public void setKarteImageFlag(boolean karteImageFlag) {
		this.karteImageFlag = karteImageFlag;
	}

	/**
	 * @return salDiscountTicketSales
	 */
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
	 * @param discountTicketDetails セットする discountTicketDetails
	 */
	public void setDiscountTicketDetails(List<PDiscountTicketDto> discountTicketDetails) {
		this.discountTicketDetails = discountTicketDetails;
	}

	/**
	 * @return discountTicketDetails
	 */
	public List<PDiscountTicketDto> getDiscountTicketDetails() {
		return discountTicketDetails;
	}

	/**
	 * @return salRegUserName
	 */
	public String getSalRegUserName() {
		return salRegUserName;
	}

	/**
	 * @param salRegUserName セットする salRegUserName
	 */
	public void setSalRegUserName(String salRegUserName) {
		this.salRegUserName = salRegUserName;
	}

	/**
	 * @return workingMins
	 */
	public Integer getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 * @return salesTicketsKbn
	 */
	public Integer getSalesTicketsKbn() {
		return salesTicketsKbn;
	}

	/**
	 * @param salesTicketsKbn セットする salesTicketsKbn
	 */
	public void setSalesTicketsKbn(Integer salesTicketsKbn) {
		this.salesTicketsKbn = salesTicketsKbn;
	}

	/**
	 * @return minusSalesFlg
	 */
	public Boolean getMinusSalesFlg() {
		return minusSalesFlg;
	}

	/**
	 * @param minusSalesFlg セットする minusSalesFlg
	 */
	public void setMinusSalesFlg(Boolean minusSalesFlg) {
		this.minusSalesFlg = minusSalesFlg;
	}

	/**
	 * @return syoukaiEyeCatchingImgUrl
	 */
	public String getSyoukaiEyeCatchingImgUrl() {
		return syoukaiEyeCatchingImgUrl;
	}

	/**
	 * @param syoukaiEyeCatchingImgUrl セットする syoukaiEyeCatchingImgUrl
	 */
	public void setSyoukaiEyeCatchingImgUrl(String syoukaiEyeCatchingImgUrl) {
		this.syoukaiEyeCatchingImgUrl = syoukaiEyeCatchingImgUrl;
	}

	/**
	 * @return displayHistoryPriceFlg
	 */
	@Column("display_history_price_flg")
	public boolean getDisplayHistoryPriceFlg() {
		return displayHistoryPriceFlg;
	}
	
	/**
	 * @param displayHistoryPriceFlg
	 */
	public void setDisplayHistoryPriceFlg(boolean displayHistoryPriceFlg) {
		this.displayHistoryPriceFlg = displayHistoryPriceFlg;
	}
	
	/**
	 * @return ofKname
	 */
	public String getOfKname() {
		return ofKname;
	}

	/**
	 * @param ofKname セットする ofKname
	 */
	public void setOfKname(String ofKname) {
		this.ofKname = ofKname;
	}

	/**
	 * @return sal_kumikyaku_payer_kaiin_no
	 */
	public String getSalKumikyakuPayerKaiinNo() {
		return this.salKumikyakuPayerKaiinNo;
	}

	/**
	 * @param salKumikyakuPayerKaiinNo セットする salKumikyakuPayerKaiinNo
	 */
	public void setSalKumikyakuPayerKaiinNo(String salKumikyakuPayerKaiinNo) {
		this.salKumikyakuPayerKaiinNo = salKumikyakuPayerKaiinNo;
	}

}
