/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販売済チャージチケットDTO
 * @author kakuta
 *
 */
@Bean(table="sales_charge_tickets")
public class SalesChargeTicketsDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7085285110038720011L;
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
	 * 販売済チャージチケット番号
	 */
	private Integer salesChargeTicketsNo;
	/**
	 * チケットID
	 */
	private String ticketsNoRemarks;
	/**
	 * 会員番号
	 */
	private String kaiinNo;
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 商品名
	 */
	private String goodsName;
	/**
	 * 最新チャージ年月日
	 */
	private Timestamp lastestChargeDate;
	/**
	 * 利用期限
	 */
	private Timestamp limitDate;
	/**
	 * 購入金額累計
	 */
	private Integer totalPurchasePrice;
	/**
	 * 購入金額累計[現金]
	 */
	private Integer totalPurchasePriceCash;
	/**
	 * 購入金額累計[クレジット]
	 */
	private Integer totalPurchasePriceCredit;
	/**
	 * 購入金額累計[金券]
	 */
	private Integer totalPurchasePriceTicket;
	/**
	 * 購入金額累計[売掛金]
	 */
	private Integer totalPurchasePriceReceivable;
	/**
	 * 利用ポイント累計
	 */
	private Integer totalUsePoint;
	/**
	 * 割引額累計
	 */
	private Integer totalDiscount;
	/**
	 * 会計割引額累計
	 */
	private Integer totalDiscountSales;
	/**
	 * 商品割引額累計
	 */
	private Integer totalDiscountGoods;
	/**
	 * 会計クーポン割引額累計
	 */
	private Integer totalDiscountCouponSales;
	/**
	 * 商品クーポン割引額累計
	 */
	private Integer totalDiscountCouponGoods;
	/**
	 * 特定名目会計割引金額累計
	 */
	private Integer totalSpecialDiscountSales;
	/**
	 * 特定名目商品割引金額累計
	 */
	private Integer totalSpecialDiscountGoods;
	/**
	 * 割引券会計割引金額累計
	 */
	private Integer totalDiscountTicketSales;
	/**
	 * 割引券商品割引金額累計
	 */
	private Integer totalDiscountTicketGoods;
	/**
	 * 利用可能金額累計
	 */
	private Integer totalAvailablePrice;
	/**
	 * 利用済み金額累計
	 */
	private Integer totalUsedPrice;
	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlag;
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
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 利用可能プレミア
	 */
	private Integer premiumTotal;

	/**
	 * 利用済みプレミア
	 */
	private Integer premiumUse;

	/**
	 * マイレージ割引額累計
	 */
	private Integer totalDiscountKm;

	/**
	 * 解約店舗コード
	 */
	private Integer cancelOfficeCd;
	/**
	 * 解約端末ID
	 */
	private String cancelTermId;
	/**
	 * 解約レシート番号
	 */
	private Integer cancelSalesNo;
	/**
	 * 解約したレジ担当者
	 */
	private String retHaUserName;
	/**
	 * 解約日
	 */
	private Timestamp cancelDate;
	/**
	 * 担当ID(インポートのみ、通常は売上明細にある)
	 */
	private String tantouId;
	/**
	 * 担当名(インポートのみ、通常は売上明細にある)
	 */
	private String tantouName;
	/**
	 * 備考
	 */
	private String remarks;
	/**
	 * 削除日時
	 */
	private Timestamp deleteDate;

	/**
	 * 切替会社コード
	 */
	private Integer changeCompanyCd;

	/**
	 * 切替店舗コード
	 */
	private Integer changeOfficeCd;

	/**
	 * 切替端末ID
	 */
	private String  changeTermId;

	/**
	 * 切替チャージチケット番号
	 */
	private Integer changeChargeTicketsNo;

	/**
	 * 切替後コースチケット名
	 */
	private String  changeGoodsName;

	/**
	 * 切替時購入金額
	 */
	private Integer changeSaleProceeds;

	/**
	 * チケット状況区分（購入：null,解約：1,返品：2）
	 */
	private Integer salesCancelTicketsKbn;

	/**
	 * 切替区分（切替前：0、切替先：1）
	 */
	private String  changeSalesKbn;

//以下、DB以外の項目

	/**
	 * 購入店名
	 */
	private String ofName;

	/**
	 * 販売した担当者ID
	 */
	private String salesGoodsTantouId;

	/**
	 * 販売した担当者名
	 */
	private String salesGoodsTantouName;

	/**
	 * 表示用購入店名
	 */
	private String ofNameDisp;

	/**
	 * 削除可能フラグ
	 */
	private boolean deleteableFlg;

	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;

	/**
	 * 現在の利用可能金額
	 */
	private Integer useablePrice;

	/**
	 * インポート時のエラーを示すフラグ
	 */
	private boolean importError;

	/**
	 * 購入金額累計
	 */
	private Integer totalPurchaseRestPrice;

	/**
	 * 売掛残
	 */
	private Integer receivable;

	/**
	 * 解約金額
	 */
	private Integer cancelPrice;

	/**
	 * 解約料
	 */
	private Integer cancelPriceSum;

	/**
	 * 返金金額
	 */
	private Integer returnPrice;

	/**
	 * 返金時売掛相殺分
	 */
	private Integer returnOffset;

	/**
	 * 解約日（表示用）
	 */
	private Timestamp cancelDateDisp;

	/**
	 * 利用可能金額
	 */
	private Integer availableAmount;

	/**
	 * 購入金額利用分
	 */
	private Integer purchaseAmountAvailableMinutes;

	/**
	 * 購入金額残高
	 */
	private Integer purchasePriceBalance;

	/**
	 * 最終来店日
	 */
	private Timestamp lastVisitDate;

	/**
	 * 初回購入日
	 */
	private Timestamp minChargeDate;

	/**
	 * 支払金種のリスト
	 */
	private List<TicketPaymentDetailsDto> paymentDetailsItems;

	/**
	 * 支払金額（現金）
	 */
	private Integer sadSaleProceedsCash;

	/**
	 * 支払金額（クレジット）
	 */
	private Integer sadSaleProceedsCredit;

	/**
	 * 支払金額（商品券）
	 */
	private Integer sadSaleProceedsTicket;

	/**
	 * 支払金額（チャージ）
	 */
	private Integer sadUseCharge;

	/**
	 * 支払金額（ポイント）
	 */
	private Integer sadUsePoint;


	// 2018/6/29 追加 (start)
	// Hmma02477で使用
	/**
	 * 支払金額（送金）
	 */
	private Integer sadReceivableRemittance;

	/**
	 * 支払金額（振込）
	 */
	private Integer sadReceivableTransfer;

	/**
	 * 支払金額（振替）
	 */
	private Integer sadReceivableChange;

	// 2018/6/29 追加 (end)



	/**
	 * レシート番号
	 */
	private String receiptNo;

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
	 * @return salesChargeTicketsNo
	 */
	@Column("sales_charge_tickets_no")
	public Integer getSalesChargeTicketsNo() {
		return salesChargeTicketsNo;
	}

	/**
	 * @param salesChargeTicketsNo セットする salesChargeTicketsNo
	 */
	public void setSalesChargeTicketsNo(Integer salesChargeTicketsNo) {
		this.salesChargeTicketsNo = salesChargeTicketsNo;
	}

	/**
	 * @return ticketsNoRemarks
	 */
	@Column("tickets_no_remarks")
	public String getTicketsNoRemarks() {
		return ticketsNoRemarks;
	}

	/**
	 * @param ticketsNoRemarks セットする ticketsNoRemarks
	 */
	public void setTicketsNoRemarks(String ticketsNoRemarks) {
		this.ticketsNoRemarks = ticketsNoRemarks;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return goodsName
	 */
	@Column("goods_name")
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return lastestChargeDate
	 */
	@Column("lastest_charge_date")
	public Timestamp getLastestChargeDate() {
		return lastestChargeDate;
	}

	/**
	 * @param lastestChargeDate セットする lastestChargeDate
	 */
	public void setLastestChargeDate(Timestamp lastestChargeDate) {
		this.lastestChargeDate = lastestChargeDate;
	}

	/**
	 * @return totalPurchasePrice
	 */
	@Column("total_purchase_price")
	public Integer getTotalPurchasePrice() {
		return totalPurchasePrice;
	}

	/**
	 * @param totalPurchasePrice セットする totalPurchasePrice
	 */
	public void setTotalPurchasePrice(Integer totalPurchasePrice) {
		this.totalPurchasePrice = totalPurchasePrice;
	}

	/**
	 * @return totalPurchasePriceCash
	 */
	@Column("total_purchase_price_cash")
	public Integer getTotalPurchasePriceCash() {
		return totalPurchasePriceCash;
	}

	/**
	 * @param totalPurchasePriceCash セットする totalPurchasePriceCash
	 */
	public void setTotalPurchasePriceCash(Integer totalPurchasePriceCash) {
		this.totalPurchasePriceCash = totalPurchasePriceCash;
	}

	/**
	 * @return totalPurchasePriceCredit
	 */
	@Column("total_purchase_price_credit")
	public Integer getTotalPurchasePriceCredit() {
		return totalPurchasePriceCredit;
	}

	/**
	 * @param totalPurchasePriceCredit セットする totalPurchasePriceCredit
	 */
	public void setTotalPurchasePriceCredit(Integer totalPurchasePriceCredit) {
		this.totalPurchasePriceCredit = totalPurchasePriceCredit;
	}

	/**
	 * @return totalPurchasePriceTicket
	 */
	@Column("total_purchase_price_ticket")
	public Integer getTotalPurchasePriceTicket() {
		return totalPurchasePriceTicket;
	}

	/**
	 * @param totalPurchasePriceTicket セットする totalPurchasePriceTicket
	 */
	public void setTotalPurchasePriceTicket(Integer totalPurchasePriceTicket) {
		this.totalPurchasePriceTicket = totalPurchasePriceTicket;
	}

	/**
	 * @return totalPurchasePriceReceivable
	 */
	@Column("total_purchase_price_receivable")
	public Integer getTotalPurchasePriceReceivable() {
		return totalPurchasePriceReceivable;
	}

	/**
	 * @param totalPurchasePriceReceivable セットする totalPurchasePriceReceivable
	 */
	public void setTotalPurchasePriceReceivable(
			Integer totalPurchasePriceReceivable) {
		this.totalPurchasePriceReceivable = totalPurchasePriceReceivable;
	}

	/**
	 * @return totalAvailablePrice
	 */
	@Column("total_available_price")
	public Integer getTotalAvailablePrice() {
		return totalAvailablePrice;
	}

	/**
	 * @param totalAvailablePrice セットする totalAvailablePrice
	 */
	public void setTotalAvailablePrice(Integer totalAvailablePrice) {
		this.totalAvailablePrice = totalAvailablePrice;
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return totalUsePoint
	 */
	@Column("total_use_point")
	public Integer getTotalUsePoint() {
		return totalUsePoint;
	}

	/**
	 * @param totalUsePoint セットする totalUsePoint
	 */
	public void setTotalUsePoint(Integer totalUsePoint) {
		this.totalUsePoint = totalUsePoint;
	}

	/**
	 * @return totalDiscount
	 */
	@Column("total_discount")
	public Integer getTotalDiscount() {
		return totalDiscount;
	}

	/**
	 * @param totalDiscount セットする totalDiscount
	 */
	public void setTotalDiscount(Integer totalDiscount) {
		this.totalDiscount = totalDiscount;
	}

	/**
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public Boolean getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag セットする deleteFlag
	 */
	public void setDeleteFlag(Boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	/**
	 * @return limitDate
	 */
	@Column("limit_date")
	public Timestamp getLimitDate() {
		return limitDate;
	}

	/**
	 * @param limitDate セットする limitDate
	 */
	public void setLimitDate(Timestamp limitDate) {
		this.limitDate = limitDate;
	}

	/**
	 * @return totalUsedPrice
	 */
	@Column("total_used_price")
	public Integer getTotalUsedPrice() {
		return totalUsedPrice;
	}

	/**
	 * @param totalUsedPrice セットする totalUsedPrice
	 */
	public void setTotalUsedPrice(Integer totalUsedPrice) {
		this.totalUsedPrice = totalUsedPrice;
	}

	/**
	 * @return totalDiscountSales
	 */
	@Column("total_discount_sales")
	public Integer getTotalDiscountSales() {
		return totalDiscountSales;
	}

	/**
	 * @param totalDiscountSales セットする totalDiscountSales
	 */
	public void setTotalDiscountSales(Integer totalDiscountSales) {
		this.totalDiscountSales = totalDiscountSales;
	}

	/**
	 * @return totalDiscountGoods
	 */
	@Column("total_discount_goods")
	public Integer getTotalDiscountGoods() {
		return totalDiscountGoods;
	}

	/**
	 * @param totalDiscountGoods セットする totalDiscountGoods
	 */
	public void setTotalDiscountGoods(Integer totalDiscountGoods) {
		this.totalDiscountGoods = totalDiscountGoods;
	}

	/**
	 * @return totalDiscountCouponSales
	 */
	@Column("total_discount_coupon_sales")
	public Integer getTotalDiscountCouponSales() {
		return totalDiscountCouponSales;
	}

	/**
	 * @param totalDiscountCouponSales セットする totalDiscountCouponSales
	 */
	public void setTotalDiscountCouponSales(Integer totalDiscountCouponSales) {
		this.totalDiscountCouponSales = totalDiscountCouponSales;
	}

	/**
	 * @return totalDiscountCouponGoods
	 */
	@Column("total_discount_coupon_goods")
	public Integer getTotalDiscountCouponGoods() {
		return totalDiscountCouponGoods;
	}

	/**
	 * @param totalDiscountCouponGoods セットする totalDiscountCouponGoods
	 */
	public void setTotalDiscountCouponGoods(Integer totalDiscountCouponGoods) {
		this.totalDiscountCouponGoods = totalDiscountCouponGoods;
	}

	/**
	 * @return totalSpecialDiscountSalse
	 */
	@Column("total_special_discount_sales")
	public Integer getTotalSpecialDiscountSales() {
		return totalSpecialDiscountSales;
	}

	/**
	 * @param totalSpecialDiscountSalse セットする totalSpecialDiscountSalse
	 */
	public void setTotalSpecialDiscountSales(Integer totalSpecialDiscountSalse) {
		this.totalSpecialDiscountSales = totalSpecialDiscountSalse;
	}

	/**
	 * @return totalSpecialDiscountGoods
	 */
	@Column("total_special_discount_goods")
	public Integer getTotalSpecialDiscountGoods() {
		return totalSpecialDiscountGoods;
	}

	/**
	 * @param totalSpecialDiscountGoods セットする totalSpecialDiscountGoods
	 */
	public void setTotalSpecialDiscountGoods(Integer totalSpecialDiscountGoods) {
		this.totalSpecialDiscountGoods = totalSpecialDiscountGoods;
	}

	/**
	 * @return totalDiscountTicketSalse
	 */
	@Column("total_discount_ticket_sales")
	public Integer getTotalDiscountTicketSales() {
		return totalDiscountTicketSales;
	}

	/**
	 * @param totalDiscountTicketSalse セットする totalDiscountTicketSalse
	 */
	public void setTotalDiscountTicketSales(Integer totalDiscountTicketSalse) {
		this.totalDiscountTicketSales = totalDiscountTicketSalse;
	}

	/**
	 * @return totalDiscountTicketGoods
	 */
	@Column("total_discount_ticket_goods")
	public Integer getTotalDiscountTicketGoods() {
		return totalDiscountTicketGoods;
	}

	/**
	 * @param totalDiscountTicketGoods セットする totalDiscountTicketGoods
	 */
	public void setTotalDiscountTicketGoods(Integer totalDiscountTicketGoods) {
		this.totalDiscountTicketGoods = totalDiscountTicketGoods;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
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
	 * @param salesGoodsTantouId セットする salesGoodsTantouId
	 */
	public void setSalesGoodsTantouId(String salesGoodsTantouId) {
		this.salesGoodsTantouId = salesGoodsTantouId;
	}

	/**
	 * @return salesGoodsTantouId
	 */
	public String getSalesGoodsTantouId() {
		return salesGoodsTantouId;
	}

	/**
	 * @return ofNameDisp
	 */
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}


	/**
	 * @param salesGoodsTantouName セットする salesGoodsTantouName
	 */
	public void setSalesGoodsTantouName(String salesGoodsTantouName) {
		this.salesGoodsTantouName = salesGoodsTantouName;
	}

	/**
	 * @return salesGoodsTantouName
	 */
	public String getSalesGoodsTantouName() {
		return salesGoodsTantouName;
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
	 * @return deleteableFlg
	 */
	public boolean isDeleteableFlg() {
		return deleteableFlg;
	}

	/**
	 * @param deleteableFlg セットする deleteableFlg
	 */
	public void setDeleteableFlg(boolean deleteableFlg) {
		this.deleteableFlg = deleteableFlg;
	}

	/**
	 * @return useablePrice
	 */
	public Integer getUseablePrice() {
		return useablePrice;
	}

	/**
	 * @param useablePrice セットする useablePrice
	 */
	public void setUseablePrice(Integer useablePrice) {
		this.useablePrice = useablePrice;
	}

	public void setPremiumTotal(Integer premiumTotal) {
		this.premiumTotal = premiumTotal;
	}

	@Column("premium_total")
	public Integer getPremiumTotal() {
		return premiumTotal;
	}

	/**
	 * @return importError
	 */
	public boolean isImportError() {
		return importError;
	}

	/**
	 * @param importError セットする importError
	 */
	public void setImportError(boolean importError) {
		this.importError = importError;
	}

	public void setPremiumUse(Integer premiumUse) {
		this.premiumUse = premiumUse;
	}

	@Column("premium_use")
	public Integer getPremiumUse() {
		return premiumUse;
	}




	/**
	 * @return totalDiscountKm
	 */
	@Column("total_discount_km")
	public Integer getTotalDiscountKm() {
		return totalDiscountKm;
	}

	/**
	 * @param totalDiscountKm セットする totalDiscountKm
	 */
	public void setTotalDiscountKm(Integer totalDiscountKm) {
		this.totalDiscountKm = totalDiscountKm;
	}

	/**
	 * @return cancelOfficeCd
	 */
	public Integer getCancelOfficeCd() {
		return cancelOfficeCd;
	}

	/**
	 * @param cancelOfficeCd セットする cancelOfficeCd
	 */
	public void setCancelOfficeCd(Integer cancelOfficeCd) {
		this.cancelOfficeCd = cancelOfficeCd;
	}

	/**
	 * @return cancelTermId
	 */
	public String getCancelTermId() {
		return cancelTermId;
	}

	/**
	 * @param cancelTermId セットする cancelTermId
	 */
	public void setCancelTermId(String cancelTermId) {
		this.cancelTermId = cancelTermId;
	}

	/**
	 * @return cancelSalesNo
	 */
	public Integer getCancelSalesNo() {
		return cancelSalesNo;
	}

	/**
	 * @param cancelSalesNo セットする cancelSalesNo
	 */
	public void setCancelSalesNo(Integer cancelSalesNo) {
		this.cancelSalesNo = cancelSalesNo;
	}

	/**
	 * @return cancelDate
	 */
	public Timestamp getCancelDate() {
		return cancelDate;
	}

	/**
	 * @param cancelDate セットする cancelDate
	 */
	public void setCancelDate(Timestamp cancelDate) {
		this.cancelDate = cancelDate;
	}

	/**
	 * @return totalPurchaseRestPrice
	 */
	public Integer getTotalPurchaseRestPrice() {
		return totalPurchaseRestPrice;
	}

	/**
	 * @param totalPurchaseRestPrice セットする totalPurchaseRestPrice
	 */
	public void setTotalPurchaseRestPrice(Integer totalPurchaseRestPrice) {
		this.totalPurchaseRestPrice = totalPurchaseRestPrice;
	}

	/**
	 * @return receivable
	 */
	public Integer getReceivable() {
		return receivable;
	}

	/**
	 * @param receivable セットする receivable
	 */
	public void setReceivable(Integer receivable) {
		this.receivable = receivable;
	}

	/**
	 * @return cancelPrice
	 */
	public Integer getCancelPrice() {
		return cancelPrice;
	}

	/**
	 * @param cancelPrice セットする cancelPrice
	 */
	public void setCancelPrice(Integer cancelPrice) {
		this.cancelPrice = cancelPrice;
	}

	/**
	 * @return cancelPriceSum
	 */
	public Integer getCancelPriceSum() {
		return cancelPriceSum;
	}

	/**
	 * @param cancelPriceSum セットする cancelPriceSum
	 */
	public void setCancelPriceSum(Integer cancelPriceSum) {
		this.cancelPriceSum = cancelPriceSum;
	}

	/**
	 * @return returnPrice
	 */
	public Integer getReturnPrice() {
		return returnPrice;
	}

	/**
	 * @param returnPrice セットする returnPrice
	 */
	public void setReturnPrice(Integer returnPrice) {
		this.returnPrice = returnPrice;
	}

	/**
	 * @return returnOffset
	 */
	public Integer getReturnOffset() {
		return returnOffset;
	}

	/**
	 * @param returnOffset セットする returnOffset
	 */
	public void setReturnOffset(Integer returnOffset) {
		this.returnOffset = returnOffset;
	}

	/**
	 * @return cancelDateDisp
	 */
	public Timestamp getCancelDateDisp() {
		return cancelDateDisp;
	}

	/**
	 * @param cancelDateDisp セットする cancelDateDisp
	 */
	public void setCancelDateDisp(Timestamp cancelDateDisp) {
		this.cancelDateDisp = cancelDateDisp;
	}

	/**
	 * @return availableAmount
	 */
	public Integer getAvailableAmount() {
		return availableAmount;
	}

	/**
	 * @param availableAmount セットする availableAmount
	 */
	public void setAvailableAmount(Integer availableAmount) {
		this.availableAmount = availableAmount;
	}

	/**
	 * @return purchaseAmountAvailableMinutes
	 */
	public Integer getPurchaseAmountAvailableMinutes() {
		return purchaseAmountAvailableMinutes;
	}

	/**
	 * @param purchaseAmountAvailableMinutes セットする purchaseAmountAvailableMinutes
	 */
	public void setPurchaseAmountAvailableMinutes(
			Integer purchaseAmountAvailableMinutes) {
		this.purchaseAmountAvailableMinutes = purchaseAmountAvailableMinutes;
	}

	/**
	 * @return purchasePriceBalance
	 */
	public Integer getPurchasePriceBalance() {
		return purchasePriceBalance;
	}

	/**
	 * @param purchasePriceBalance セットする purchasePriceBalance
	 */
	public void setPurchasePriceBalance(Integer purchasePriceBalance) {
		this.purchasePriceBalance = purchasePriceBalance;
	}

	/**
	 * @return lastVisitDate
	 */
	public Timestamp getLastVisitDate() {
		return lastVisitDate;
	}

	/**
	 * @param lastVisitDate セットする lastVisitDate
	 */
	public void setLastVisitDate(Timestamp lastVisitDate) {
		this.lastVisitDate = lastVisitDate;
	}

	/**
	 * @return tantouId
	 */
	@Column("tantou_id")
	public String getTantouId() {
		return tantouId;
	}

	/**
	 * @param tantouId セットする tantouId
	 */
	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	/**
	 * @return tantouName
	 */
	@Column("tantou_name")
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName セットする tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	/**
	 * @return remarks
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @param remarks セットする remarks
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @return retHaUserName
	 */
	public String getRetHaUserName() {
		return retHaUserName;
	}

	/**
	 * @param retHaUserName セットする retHaUserName
	 */
	public void setRetHaUserName(String retHaUserName) {
		this.retHaUserName = retHaUserName;
	}

	/**
	 * @return deleteDate
	 */
	@Column("delete_date")
	public Timestamp getDeleteDate() {
		return deleteDate;
	}

	/**
	 * @param deleteDate セットする deleteDate
	 */
	public void setDeleteDate(Timestamp deleteDate) {
		this.deleteDate = deleteDate;
	}

	/**
	 * @return minChargeDate
	 */
	public Timestamp getMinChargeDate() {
		return minChargeDate;
	}

	/**
	 * @param minChargeDate セットする minChargeDate
	 */
	public void setMinChargeDate(Timestamp minChargeDate) {
		this.minChargeDate = minChargeDate;
	}

	/**
	 * @return changeCompanyCd
	 */
	public Integer getChangeCompanyCd() {
		return changeCompanyCd;
	}

	/**
	 * @param changeCompanyCd セットする changeCompanyCd
	 */
	public void setChangeCompanyCd(Integer changeCompanyCd) {
		this.changeCompanyCd = changeCompanyCd;
	}

	/**
	 * @return changeOfficeCd
	 */
	public Integer getChangeOfficeCd() {
		return changeOfficeCd;
	}

	/**
	 * @param changeOfficeCd セットする changeOfficeCd
	 */
	public void setChangeOfficeCd(Integer changeOfficeCd) {
		this.changeOfficeCd = changeOfficeCd;
	}

	/**
	 * @return changeTermId
	 */
	public String getChangeTermId() {
		return changeTermId;
	}

	/**
	 * @param changeTermId セットする changeTermId
	 */
	public void setChangeTermId(String changeTermId) {
		this.changeTermId = changeTermId;
	}

	/**
	 * @return changeChargeTicketsNo
	 */
	public Integer getChangeChargeTicketsNo() {
		return changeChargeTicketsNo;
	}

	/**
	 * @param changeChargeTicketsNo セットする changeChargeTicketsNo
	 */
	public void setChangeChargeTicketsNo(Integer changeChargeTicketsNo) {
		this.changeChargeTicketsNo = changeChargeTicketsNo;
	}

	/**
	 * @return changeGoodsName
	 */
	public String getChangeGoodsName() {
		return changeGoodsName;
	}

	/**
	 * @param changeGoodsName セットする changeGoodsName
	 */
	public void setChangeGoodsName(String changeGoodsName) {
		this.changeGoodsName = changeGoodsName;
	}

	/**
	 * @return changeSaleProceeds
	 */
	public Integer getChangeSaleProceeds() {
		return changeSaleProceeds;
	}

	/**
	 * @param changeSaleProceeds セットする changeSaleProceeds
	 */
	public void setChangeSaleProceeds(Integer changeSaleProceeds) {
		this.changeSaleProceeds = changeSaleProceeds;
	}

	/**
	 * @return salesCancelTicketsKbn
	 */
	public Integer getSalesCancelTicketsKbn() {
		return salesCancelTicketsKbn;
	}

	/**
	 * @param salesCancelTicketsKbn セットする salesCancelTicketsKbn
	 */
	public void setSalesCancelTicketsKbn(Integer salesCancelTicketsKbn) {
		this.salesCancelTicketsKbn = salesCancelTicketsKbn;
	}

	/**
	 * @return changeSalesKbn
	 */
	public String getChangeSalesKbn() {
		return changeSalesKbn;
	}

	/**
	 * @param changeSalesKbn セットする changeSalesKbn
	 */
	public void setChangeSalesKbn(String changeSalesKbn) {
		this.changeSalesKbn = changeSalesKbn;
	}
	/**
	 * @return paymentDetailsItems
	 */
	public List<TicketPaymentDetailsDto> getPaymentDetailsItems() {
		return paymentDetailsItems;
	}
	/**
	 * @param paymentDetailsItems セットする paymentDetailsItems
	 */
	public void setPaymentDetailsItems(List<TicketPaymentDetailsDto> paymentDetailsItems) {
		this.paymentDetailsItems = paymentDetailsItems;
	}
	/**
	 * @return sadSaleProceedsCash
	 */
	public Integer getSadSaleProceedsCash() {
		return sadSaleProceedsCash;
	}
	/**
	 * @param sadSaleProceedsCash セットする sadSaleProceedsCash
	 */
	public void setSadSaleProceedsCash(Integer sadSaleProceedsCash) {
		this.sadSaleProceedsCash = sadSaleProceedsCash;
	}
	/**
	 * @return sadSaleProceedsCredit
	 */
	public Integer getSadSaleProceedsCredit() {
		return sadSaleProceedsCredit;
	}
	/**
	 * @param sadSaleProceedsCredit セットする sadSaleProceedsCredit
	 */
	public void setSadSaleProceedsCredit(Integer sadSaleProceedsCredit) {
		this.sadSaleProceedsCredit = sadSaleProceedsCredit;
	}
	/**
	 * @return sadSaleProceedsTicket
	 */
	public Integer getSadSaleProceedsTicket() {
		return sadSaleProceedsTicket;
	}
	/**
	 * @param sadSaleProceedsTicket セットする sadSaleProceedsTicket
	 */
	public void setSadSaleProceedsTicket(Integer sadSaleProceedsTicket) {
		this.sadSaleProceedsTicket = sadSaleProceedsTicket;
	}
	/**
	 * @return sadUseCharge
	 */
	public Integer getSadUseCharge() {
		return sadUseCharge;
	}
	/**
	 * @param sadUseCharge セットする sadUseCharge
	 */
	public void setSadUseCharge(Integer sadUseCharge) {
		this.sadUseCharge = sadUseCharge;
	}
	/**
	 * @return sadUsePoint
	 */
	public Integer getSadUsePoint() {
		return sadUsePoint;
	}
	/**
	 * @param sadUsePoint セットする sadUsePoint
	 */
	public void setSadUsePoint(Integer sadUsePoint) {
		this.sadUsePoint = sadUsePoint;
	}

	/**
	 * @return receiptNo
	 */
	public String getReceiptNo() {
		return receiptNo;
	}

	/**
	 * @param receiptNo セットする receiptNo
	 */
	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}


	// 2018/6/29 追加 (start) ----------------------------------------------------
	// Hmma02477で使用

	/**
	 * @return sadReceivableRemittance
	 */
	@Column("sad_receivable_remittance")	// カラム名
	public Integer getSadReceivableRemittance() {
		return sadReceivableRemittance;
	}
	/**
	 * @param sadReceivableRemittance
	 */
	public void setSadReceivableRemittance(Integer sadReceivableRemittance) {
		this.sadReceivableRemittance = sadReceivableRemittance;
	}

	/**
	 * @return sadReceivableTransfer
	 */
	@Column("sad_receivable_transfer")	// カラム名
	public Integer getSadReceivableTransfer() {
		return sadReceivableTransfer;
	}
	/**
	 * @param sadReceivableTransfer
	 */
	public void setSadReceivableTransfer(Integer sadReceivableTransfer) {
		this.sadReceivableTransfer = sadReceivableTransfer;
	}


	/**
	 * @return sadReceivableChange
	 */
	@Column("sad_receivable_change")	// カラム名
	public Integer getSadReceivableChange() {
		return sadReceivableChange;
	}
	/**
	 * @param sadReceivableChange
	 */
	public void setSadReceivableChange(Integer sadReceivableChange) {
		this.sadReceivableChange = sadReceivableChange;
	}

	// 2018/6/29 追加 (end) ----------------------------------------------------


}
