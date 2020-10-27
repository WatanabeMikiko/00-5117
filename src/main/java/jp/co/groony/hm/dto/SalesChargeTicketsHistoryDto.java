/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販売済チャージチケット履歴DTO
 * @author kakuta
 *
 */
@Bean(table="sales_charge_tickets_history")
public class SalesChargeTicketsHistoryDto implements Serializable, SalesChargeTicketsHistoryCommonInterface {
	/**
	 * シリアル化バージョンＩＤ
	 */
	private static final long serialVersionUID = -261941676768077671L;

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
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;
	/**
	 * 販売済チャージチケット店舗コード
	 */
	private Integer sctOfficeCd;
	/**
	 * 販売済チャージチケット端末ID
	 */
	private String sctTermId;
	/**
	 * 販売済チャージチケット番号
	 */
	private Integer salesChargeTicketsNo;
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
	 * チャージ年月日
	 */
	private Timestamp chargeDate;
	/**
	 * 購入金額
	 */
	private Integer purchasePrice;
	/**
	 * 購入金額[現金]
	 */
	private Integer purchasePriceCash;
	/**
	 * 購入金額[クレジット]
	 */
	private Integer purchasePriceCredit;
	/**
	 * 購入金額[金券]
	 */
	private Integer purchasePriceTicket;
	/**
	 * 購入金額[売掛金]
	 */
	private Integer purchasePriceReceivable;
	/**
	 * 利用ポイント
	 */
	private Integer usePoint;
	/**
	 * 割引額
	 */
	private Integer discount;
	/**
	 * 会計割引額
	 */
	private Integer discountSales;
	/**
	 * 商品割引額
	 */
	private Integer discountGoods;
	/**
	 * 会計クーポン割引額
	 */
	private Integer discountCouponSales;
	/**
	 * 商品クーポン割引額
	 */
	private Integer discountCouponGoods;
	/**
	 * 特定名目会計割引金額
	 */
	private Integer specialDiscountSales;
	/**
	 * 特定名目商品割引金額
	 */
	private Integer specialDiscountGoods;
	/**
	 * 割引券会計割引金額
	 */
	private Integer discountTicketSales;
	/**
	 * 割引券商品割引金額
	 */
	private Integer discountTicketGoods;
	/**
	 * 利用可能金額
	 */
	private Integer availablePrice;
	/**
	 * 処理済フラグ
	 */
	private Boolean processedFlg;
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
	 * マイレージ割引
	 */
	private Integer discountKm;

	/**
	 * 送金金額
	 */
	private Integer purchasePriceRemittance;

	/**
	 * 振込金額
	 */
	private Integer purchasePriceTransfer;

	/**
	 * 振替金額
	 */
	private Integer purchasePriceChange;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	@Override
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	@Override
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	@Override
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	@Override
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	@Override
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	@Override
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	@Override
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	@Override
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
	 * @return sctOfficeCd
	 */
	@Column("sct_office_cd")
	@Override
	public Integer getSctOfficeCd() {
		return sctOfficeCd;
	}

	/**
	 * @param sctOfficeCd セットする sctOfficeCd
	 */
	@Override
	public void setSctOfficeCd(Integer sctOfficeCd) {
		this.sctOfficeCd = sctOfficeCd;
	}

	/**
	 * @return sctTermId
	 */
	@Column("sct_term_id")
	@Override
	public String getSctTermId() {
		return sctTermId;
	}

	/**
	 * @param sctTermId セットする sctTermId
	 */
	@Override
	public void setSctTermId(String sctTermId) {
		this.sctTermId = sctTermId;
	}

	/**
	 * @return salesChargeTicketsNo
	 */
	@Column("sales_charge_tickets_no")
	@Override
	public Integer getSalesChargeTicketsNo() {
		return salesChargeTicketsNo;
	}

	/**
	 * @param salesChargeTicketsNo セットする salesChargeTicketsNo
	 */
	@Override
	public void setSalesChargeTicketsNo(Integer salesChargeTicketsNo) {
		this.salesChargeTicketsNo = salesChargeTicketsNo;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	@Override
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	@Override
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return goodsGroup
	 */
	@Column("goods_group")
	@Override
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup セットする goodsGroup
	 */
	@Override
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	@Override
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	@Override
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return goodsName
	 */
	@Column("goods_name")
	@Override
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName セットする goodsName
	 */
	@Override
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * @return chargeDate
	 */
	@Column("charge_date")
	public Timestamp getChargeDate() {
		return chargeDate;
	}

	/**
	 * @param chargeDate セットする chargeDate
	 */
	public void setChargeDate(Timestamp chargeDate) {
		this.chargeDate = chargeDate;
	}

	/**
	 * @return purchasePrice
	 */
	@Column("purchase_price")
	public Integer getPurchasePrice() {
		return purchasePrice;
	}

	/**
	 * @param purchasePrice セットする purchasePrice
	 */
	public void setPurchasePrice(Integer purchasePrice) {
		this.purchasePrice = purchasePrice;
	}

	/**
	 * @return purchasePriceCash
	 */
	@Column("purchase_price_cash")
	public Integer getPurchasePriceCash() {
		return purchasePriceCash;
	}

	/**
	 * @param purchasePriceCash セットする purchasePriceCash
	 */
	public void setPurchasePriceCash(Integer purchasePriceCash) {
		this.purchasePriceCash = purchasePriceCash;
	}

	/**
	 * @return purchasePriceCredit
	 */
	@Column("purchase_price_credit")
	public Integer getPurchasePriceCredit() {
		return purchasePriceCredit;
	}

	/**
	 * @param purchasePriceCredit セットする purchasePriceCredit
	 */
	public void setPurchasePriceCredit(Integer purchasePriceCredit) {
		this.purchasePriceCredit = purchasePriceCredit;
	}

	/**
	 * @return purchasePriceTicket
	 */
	@Column("purchase_price_ticket")
	public Integer getPurchasePriceTicket() {
		return purchasePriceTicket;
	}

	/**
	 * @param purchasePriceTicket セットする purchasePriceTicket
	 */
	public void setPurchasePriceTicket(Integer purchasePriceTicket) {
		this.purchasePriceTicket = purchasePriceTicket;
	}

	/**
	 * @return purchasePriceReceivable
	 */
	@Column("purchase_price_receivable")
	public Integer getPurchasePriceReceivable() {
		return purchasePriceReceivable;
	}

	/**
	 * @param purchasePriceReceivable セットする purchasePriceReceivable
	 */
	public void setPurchasePriceReceivable(Integer purchasePriceReceivable) {
		this.purchasePriceReceivable = purchasePriceReceivable;
	}

	/**
	 * @return availablePrice
	 */
	@Column("available_price")
	public Integer getAvailablePrice() {
		return availablePrice;
	}

	/**
	 * @param availablePrice セットする availablePrice
	 */
	public void setAvailablePrice(Integer availablePrice) {
		this.availablePrice = availablePrice;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	@Override
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	@Override
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	@Override
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	@Override
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	@Override
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	@Override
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
	 * @return usePoint
	 */
	@Column("use_point")
	public Integer getUsePoint() {
		return usePoint;
	}

	/**
	 * @param usePoint セットする usePoint
	 */
	public void setUsePoint(Integer usePoint) {
		this.usePoint = usePoint;
	}

	/**
	 * @return discount
	 */
	public Integer getDiscount() {
		return discount;
	}

	/**
	 * @param discount セットする discount
	 */
	public void setDiscount(Integer discount) {
		this.discount = discount;
	}

	/**
	 * @return discountSales
	 */
	@Column("discount_sales")
	public Integer getDiscountSales() {
		return discountSales;
	}

	/**
	 * @param discountSales セットする discountSales
	 */
	public void setDiscountSales(Integer discountSales) {
		this.discountSales = discountSales;
	}

	/**
	 * @return discountGoods
	 */
	@Column("discount_goods")
	public Integer getDiscountGoods() {
		return discountGoods;
	}

	/**
	 * @param discountGoods セットする discountGoods
	 */
	public void setDiscountGoods(Integer discountGoods) {
		this.discountGoods = discountGoods;
	}

	/**
	 * @return discountCouponSales
	 */
	@Column("discount_coupon_sales")
	public Integer getDiscountCouponSales() {
		return discountCouponSales;
	}

	/**
	 * @param discountCouponSales セットする discountCouponSales
	 */
	public void setDiscountCouponSales(Integer discountCouponSales) {
		this.discountCouponSales = discountCouponSales;
	}

	/**
	 * @return discountCouponGoods
	 */
	@Column("discount_coupon_goods")
	public Integer getDiscountCouponGoods() {
		return discountCouponGoods;
	}

	/**
	 * @param discountCouponGoods セットする discountCouponGoods
	 */
	public void setDiscountCouponGoods(Integer discountCouponGoods) {
		this.discountCouponGoods = discountCouponGoods;
	}

	/**
	 * @return specialDiscountSalse
	 */
	@Column("special_discount_sales")
	public Integer getSpecialDiscountSales() {
		return specialDiscountSales;
	}

	/**
	 * @param specialDiscountSalse セットする specialDiscountSalse
	 */
	public void setSpecialDiscountSales(Integer specialDiscountSalse) {
		this.specialDiscountSales = specialDiscountSalse;
	}

	/**
	 * @return specialDiscountGoods
	 */
	@Column("special_discount_goods")
	public Integer getSpecialDiscountGoods() {
		return specialDiscountGoods;
	}

	/**
	 * @param specialDiscountGoods セットする specialDiscountGoods
	 */
	public void setSpecialDiscountGoods(Integer specialDiscountGoods) {
		this.specialDiscountGoods = specialDiscountGoods;
	}

	/**
	 * @return discountTicketSalse
	 */
	@Column("discount_ticket_sales")
	public Integer getDiscountTicketSales() {
		return discountTicketSales;
	}

	/**
	 * @param discountTicketSalse セットする discountTicketSalse
	 */
	public void setDiscountTicketSales(Integer discountTicketSalse) {
		this.discountTicketSales = discountTicketSalse;
	}

	/**
	 * @return discountTicketGoods
	 */
	@Column("discount_ticket_goods")
	public Integer getDiscountTicketGoods() {
		return discountTicketGoods;
	}

	/**
	 * @param discountTicketGoods セットする discountTicketGoods
	 */
	public void setDiscountTicketGoods(Integer discountTicketGoods) {
		this.discountTicketGoods = discountTicketGoods;
	}

	/**
	 * @return processedFlg
	 */
	@Column("processed_flg")
	@Override
	public Boolean getProcessedFlg() {
		return processedFlg;
	}

	/**
	 * @param processedFlg セットする processedFlg
	 */
	@Override
	public void setProcessedFlg(Boolean processedFlg) {
		this.processedFlg = processedFlg;
	}

	/**
	 * @return discountKm
	 */
	@Column("discount_km")
	public Integer getDiscountKm() {
		return discountKm;
	}

	/**
	 * @param discountKm セットする discountKm
	 */
	public void setDiscountKm(Integer discountKm) {
		this.discountKm = discountKm;
	}

	/**
	 * @return purchasePriceRemittance
	 */
	public Integer getPurchasePriceRemittance() {
		return purchasePriceRemittance;
	}

	/**
	 * @param purchasePriceRemittance セットする purchasePriceRemittance
	 */
	public void setPurchasePriceRemittance(Integer purchasePriceRemittance) {
		this.purchasePriceRemittance = purchasePriceRemittance;
	}

	/**
	 * @return purchasePriceTransfer
	 */
	public Integer getPurchasePriceTransfer() {
		return purchasePriceTransfer;
	}

	/**
	 * @param purchasePriceTransfer セットする purchasePriceTransfer
	 */
	public void setPurchasePriceTransfer(Integer purchasePriceTransfer) {
		this.purchasePriceTransfer = purchasePriceTransfer;
	}

	/**
	 * @return purchasePriceChange
	 */
	public Integer getPurchasePriceChange() {
		return purchasePriceChange;
	}

	/**
	 * @param purchasePriceChange セットする purchasePriceChange
	 */
	public void setPurchasePriceChange(Integer purchasePriceChange) {
		this.purchasePriceChange = purchasePriceChange;
	}
}
