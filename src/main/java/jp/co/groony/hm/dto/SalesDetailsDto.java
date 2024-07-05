/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import java.util.HashMap;
import java.util.List;
/**
 * 売上明細テーブルDTO
 * @author ootsubo
 *
 */
@Bean(table="sales_details")
public class SalesDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6903853493270831721L;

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
	private String sadTermId;

	/**
	 * 売上No
	 */
	private Integer salesNo;

	/**
	 * 売上明細No
	 */
	private Integer salesDetailsNo;

	/**
	 * 商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
	 */
	private String sadGoodsId;

	/**
	 * 商品名
	 */
	private String sadGoodsName;

	/**
	 * 数量
	 */
	private Integer sadAmount;

	/**
	 * 売上時商品価格(セール・タイムセール適用後）
	 */
	private Integer sadGoodsPrice;

	/**
	 * 割引区分
	 */
	private String sadDiscountKbn;

	/**
	 * 円割引
	 */
	private Integer sadDiscountPrice;

	/**
	 * 売上時商品合計金額(セール・タイムセール適用後、商品割引適用後)
	 */
	private Integer sadGoodsTotal;

	/**
	 * ％割引
	 */
	private Integer sadDiscountPercent;

	/**
	 * 割引額
	 */
	private Integer sadDiscount;

	/**
	 * 売上時セール価格
	 */
	private Integer sadSalePrice;

	/**
	 * 売上時セール％引き
	 */
	private Integer sadSalePercent;

	/**
	 * 売上時ポイント区分（無、自動、手動）
	 */
	private String sadPointKbn;

	/**
	 * 売上時手動設定ポイント
	 */
	private Integer sadManualPoint;

	/**
	 * 売上時手動ポイント付与単価
	 */
	private String sadPointPrice;

	/**
	 * 売上時タイムセール価格
	 */
	private Integer sadTimeSalePrice;

	/**
	 * 売上時タイムセール％引き
	 */
	private Integer sadTimeSalePercent;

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
	 * 会計割引用(表示だけ)
	 */
	private Integer salDiscount;

	/**
	 * 会計用（表示だけ）
	 */
	private Integer salTotal;

	/**
	 * 売上明細情報インポート時のエラーを示すフラグ
	 */
	private boolean importError;
	
	/**
	 * 価格入力フラグ
	 */
	private boolean salesPriceInputFlg;
	
	/**
	 * 院内回数券ＭＡＸフラグ
	 */
	private boolean ticketsMaxFlag;

	/**
	 * クーポン割引額
	 */
	private Integer sadDiscountCoupon;
	
	/**
	 * 予約時前回会計時商品金額
	 */
	private Integer reservationSalesGoodsPrice;

	/**
	 * クーポン割引数量
	 */
	private Integer sadDiscountCouponAmount;

	/**
	 * 商品グループ
	 */
	private String sadGoodsGroup;

	/**
	 * その他商品番号
	 */
	private Integer sadOtherGoodsNo;

	/**
	 * 売上営業日
	 */
	private Date sadOpenDate;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 売上区分
	 */
	private String sadSalesKbn;

	/**
	 * 売掛金
	 */
    private Integer sadReceivable;

    /**
     * [廃止]特別割引名目ID
     */
    private Integer sadSpecialDiscountId;

    /**
     * [廃止]特定割引種別区分
     */
    private String sadSpecialDiscountKbn;

    /**
     * [廃止]特定名目金額割引
     */
    private Integer sadSpecialDiscountPrice;

    /**
     * [廃止]特定名目比率割引
     */
    private Integer sadSpecialDiscountPercent;

    /**
     * [廃止]特定名目会計割引金額
     */
    private Integer sadSpecialDiscountSales;

    /**
     * [廃止]特定名目商品割引金額
     */
    private Integer sadSpecialDiscountGoods;

    /**
     * 販売時チケット（回数券）区分
     */
    private String sadTicketKbn;

    /**
     * 売上金額
     */
    private Integer sadSaleProceeds;

    /**
     * 売上金額[現金]
     */
    private Integer sadSaleProceedsCash;

    /**
     * 売上金額[クレジット]
     */
    private Integer sadSaleProceedsCredit;

    /**
     * 売上金額[金券]
     */
    private Integer sadSaleProceedsTicket;

    /**
     * 売上金額[売掛金]
     */
    private Integer sadSaleProceedsReceivable;

    /**
     * 利用ポイント
     */
    private Integer sadUsePoint;

    /**
     * 総割引額
     */
    private Integer sadDiscountAll;

    /**
     * 会計割引額
     */
    private Integer sadDiscountSales;

    /**
     * 会計クーポン割引額
     */
    private Integer sadDiscountCouponSales;

    /**
     * 施術時間
     */
    private Timestamp sadWorkingMins;

    /**
     * 利用チャージ
     */
    private Integer sadUseCharge;

    /**
     * 商品担当者ID
     */
    private String salesGoodsTantouId;

    /**
     * 商品担当者名
     */
    private String salesGoodsTantouName;

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 売上消費税
	 */
	private Integer salConsumptionTax;

	/**
	 * 商品別消費税
	 */
	private Integer detailTax;
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * マイレージ割引額
	 */
	private Integer sadDiscountKm;

    /**
     * 利用プレミア
     */
    private Integer sadUsePremium;

    /**
     * 利用プレミア控除
     */
    private Integer sadDeductPremium;

    /**
     * 利用プレミア控除（うち）消費税
     */
    private Integer sadDeductTaxPremium;

    /**
     * 保険診療区分
     */
    private String healthInsuranceTreatmentKbn;

    /**
     * 割引券合計割引金額
     */
    private Integer sadDiscountTicketSales;

    /**
     * 割引券商品割引金額
     */
    private Integer sadDiscountTicketGoods;


    /**
     * 項目区分
     */
    private String koumokuKbn;
    
    /**
     * 施術履歴用 画面表示 施術スタッフリスト
     * キー
     * tantouSex;
     * tantouName;
     * tantouId;
     */
    private List<HashMap<String, String>> staffList;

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
	 * @return salesDetailsNo
	 */
	@Column("sales_details_no")
	public Integer getSalesDetailsNo() {
		return salesDetailsNo;
	}

	/**
	 * @param salesDetailsNo 設定する salesDetailsNo
	 */
	public void setSalesDetailsNo(Integer salesDetailsNo) {
		this.salesDetailsNo = salesDetailsNo;
	}

	@Column("sad_goods_id")
	public String getSadGoodsId() {
		return sadGoodsId;
	}

	public void setSadGoodsId(String sadGoodsId) {
		this.sadGoodsId = sadGoodsId;
	}

	/**
	 * @return sadAmount
	 */
	@Column("sad_amount")
	public Integer getSadAmount() {
		return sadAmount;
	}

	/**
	 * @param sadAmount 設定する sadAmount
	 */
	public void setSadAmount(Integer sadAmount) {
		this.sadAmount = sadAmount;
	}

	/**
	 * @return sadDiscountKbn
	 */
	@Column("sad_discount_kbn")
	public String getSadDiscountKbn() {
		return sadDiscountKbn;
	}

	/**
	 * @param sadDiscountKbn 設定する sadDiscountKbn
	 */
	public void setSadDiscountKbn(String sadDiscountKbn) {
		this.sadDiscountKbn = sadDiscountKbn;
	}

	/**
	 * @return sadDiscountPrice
	 */
	@Column("sad_discount_price")
	public Integer getSadDiscountPrice() {
		return sadDiscountPrice;
	}

	/**
	 * @param sadDiscountPrice 設定する sadDiscountPrice
	 */
	public void setSadDiscountPrice(Integer sadDiscountPrice) {
		this.sadDiscountPrice = sadDiscountPrice;
	}

	/**
	 * @return sadDiscountPercent
	 */
	@Column("sad_discount_percent")
	public Integer getSadDiscountPercent() {
		return sadDiscountPercent;
	}

	/**
	 * @param sadDiscountPercent 設定する sadDiscountPercent
	 */
	public void setSadDiscountPercent(Integer sadDiscountPercent) {
		this.sadDiscountPercent = sadDiscountPercent;
	}

	/**
	 * @return sadSalePrice
	 */
	@Column("sad_sale_price")
	public Integer getSadSalePrice() {
		return sadSalePrice;
	}

	/**
	 * @param sadSalePrice 設定する sadSalePrice
	 */
	public void setSadSalePrice(Integer sadSalePrice) {
		this.sadSalePrice = sadSalePrice;
	}

	/**
	 * @return sadSalePercent
	 */
	@Column("sad_sale_percent")
	public Integer getSadSalePercent() {
		return sadSalePercent;
	}

	/**
	 * @param sadSalePercent 設定する sadSalePercent
	 */
	public void setSadSalePercent(Integer sadSalePercent) {
		this.sadSalePercent = sadSalePercent;
	}

	/**
	 * @return sadPointKbn
	 */
	@Column("sad_point_kbn")
	public String getSadPointKbn() {
		return sadPointKbn;
	}

	/**
	 * @param sadPointKbn 設定する sadPointKbn
	 */
	public void setSadPointKbn(String sadPointKbn) {
		this.sadPointKbn = sadPointKbn;
	}

	/**
	 * @return sadPointPrice
	 */
	@Column("sad_point_price")
	public String getSadPointPrice() {
		return sadPointPrice;
	}

	/**
	 * @param sadPointPrice 設定する sadPointPrice
	 */
	public void setSadPointPrice(String sadPointPrice) {
		this.sadPointPrice = sadPointPrice;
	}

	/**
	 * @return sadTimeSalePrice
	 */
	@Column("sad_time_sale_price")
	public Integer getSadTimeSalePrice() {
		return sadTimeSalePrice;
	}

	/**
	 * @param sadTimeSalePrice 設定する sadTimeSalePrice
	 */
	public void setSadTimeSalePrice(Integer sadTimeSalePrice) {
		this.sadTimeSalePrice = sadTimeSalePrice;
	}

	/**
	 * @return sadTimeSalePercent
	 */
	@Column("sad_time_sale_percent")
	public Integer getSadTimeSalePercent() {
		return sadTimeSalePercent;
	}

	/**
	 * @param sadTimeSalePercent 設定する sadTimeSalePercent
	 */
	public void setSadTimeSalePercent(Integer sadTimeSalePercent) {
		this.sadTimeSalePercent = sadTimeSalePercent;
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

	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	@Column("sad_term_id")
	public String getSadTermId() {
		return sadTermId;
	}

	public void setSadTermId(String sadTermId) {
		this.sadTermId = sadTermId;
	}

	@Column("sad_manual_point")
	public Integer getSadManualPoint() {
		return sadManualPoint;
	}

	public void setSadManualPoint(Integer sadManualPoint) {
		this.sadManualPoint = sadManualPoint;
	}

	@Column("sad_goods_price")
	public Integer getSadGoodsPrice() {
		return sadGoodsPrice;
	}

	public void setSadGoodsPrice(Integer sadGoodsPrice) {
		this.sadGoodsPrice = sadGoodsPrice;
	}

	@Column("sad_goods_total")
	public Integer getSadGoodsTotal() {
		return sadGoodsTotal;
	}

	public void setSadGoodsTotal(Integer sadGoodsTotal) {
		this.sadGoodsTotal = sadGoodsTotal;
	}

	@Column("sad_discount")
	public Integer getSadDiscount() {
		return sadDiscount;
	}

	public void setSadDiscount(Integer sadDiscount) {
		this.sadDiscount = sadDiscount;
	}

	@Column("sad_goods_name")
	public String getSadGoodsName() {
		return sadGoodsName;
	}

	public void setSadGoodsName(String sadGoodsName) {
		this.sadGoodsName = sadGoodsName;
	}

	public Integer getSalDiscount() {
		return salDiscount;
	}

	public void setSalDiscount(Integer salDiscount) {
		this.salDiscount = salDiscount;
	}

	public Integer getSalTotal() {
		return salTotal;
	}

	public void setSalTotal(Integer salTotal) {
		this.salTotal = salTotal;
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
	 * @return salesPriceInputFlg
	 */
	@Column("sales_price_input_flg")
	public boolean isSalesPriceInputFlg() {
		return salesPriceInputFlg;
	}

	/**
	 * @param salesPriceInputFlg 設定する salesPriceInputFlg
	 */
	public void setSalesPriceInputFlg(boolean salesPriceInputFlg) {
		this.salesPriceInputFlg = salesPriceInputFlg;
	}
	
	/**
	 * @return ticketsMaxFlag
	 */
	@Column("tickets_max_flag")
	public boolean isTicketsMaxFlag() {
		return ticketsMaxFlag;
	}

	/**
	 * @param ticketsMaxFlag 設定する ticketsMaxFlag
	 */
	public void setTicketsMaxFlag(boolean ticketsMaxFlag) {
		this.ticketsMaxFlag = ticketsMaxFlag;
	}

	@Column("sad_discount_coupon")
	public Integer getSadDiscountCoupon() {
		return sadDiscountCoupon;
	}

	public void setSadDiscountCoupon(Integer sadDiscountCoupon) {
		this.sadDiscountCoupon = sadDiscountCoupon;
	}
	
	@Column("reservation_sales_goods_price")
	public Integer getReservationSalesGoodsPrice() {
		return reservationSalesGoodsPrice;
	}

	public void setReservationSalesGoodsPrice(Integer reservationSalesGoodsPrice) {
		this.reservationSalesGoodsPrice = reservationSalesGoodsPrice;
	}

	@Column("sad_discount_coupon_amount")
	public Integer getSadDiscountCouponAmount() {
		return sadDiscountCouponAmount;
	}

	public void setSadDiscountCouponAmount(Integer sadDiscountCouponAmount) {
		this.sadDiscountCouponAmount = sadDiscountCouponAmount;
	}

	@Column("sad_goods_group")
	public String getSadGoodsGroup() {
		return sadGoodsGroup;
	}

	public void setSadGoodsGroup(String sadGoodsGroup) {
		this.sadGoodsGroup = sadGoodsGroup;
	}

	@Column("sad_other_goods_no")
	public Integer getSadOtherGoodsNo() {
		return sadOtherGoodsNo;
	}

	public void setSadOtherGoodsNo(Integer sadOtherGoodsNo) {
		this.sadOtherGoodsNo = sadOtherGoodsNo;
	}

	@Column("sad_open_date")
	public Date getSadOpenDate() {
		return sadOpenDate;
	}

	public void setSadOpenDate(Date sadOpenDate) {
		this.sadOpenDate = sadOpenDate;
	}

	@Column("goods_group_name")
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return sadSalesKbn
	 */
	public String getSadSalesKbn() {
		return sadSalesKbn;
	}

	/**
	 * @param sadSalesKbn セットする sadSalesKbn
	 */
	public void setSadSalesKbn(String sadSalesKbn) {
		this.sadSalesKbn = sadSalesKbn;
	}

	/**
	 * @return sadReceivable
	 */
	public Integer getSadReceivable() {
		return sadReceivable;
	}

	/**
	 * @param sadReceivable セットする sadReceivable
	 */
	public void setSadReceivable(Integer sadReceivable) {
		this.sadReceivable = sadReceivable;
	}

	/**
	 * @return sadSpecialDiscountId
	 */
	public Integer getSadSpecialDiscountId() {
		return sadSpecialDiscountId;
	}

	/**
	 * @param sadSpecialDiscountId セットする sadSpecialDiscountId
	 */
	public void setSadSpecialDiscountId(Integer sadSpecialDiscountId) {
		this.sadSpecialDiscountId = sadSpecialDiscountId;
	}

	/**
	 * @return sadSpecialDiscountKbn
	 */
	public String getSadSpecialDiscountKbn() {
		return sadSpecialDiscountKbn;
	}

	/**
	 * @param sadSpecialDiscountKbn セットする sadSpecialDiscountKbn
	 */
	public void setSadSpecialDiscountKbn(String sadSpecialDiscountKbn) {
		this.sadSpecialDiscountKbn = sadSpecialDiscountKbn;
	}

	/**
	 * @return sadSpecialDiscountPrice
	 */
	public Integer getSadSpecialDiscountPrice() {
		return sadSpecialDiscountPrice;
	}

	/**
	 * @param sadSpecialDiscountPrice セットする sadSpecialDiscountPrice
	 */
	public void setSadSpecialDiscountPrice(Integer sadSpecialDiscountPrice) {
		this.sadSpecialDiscountPrice = sadSpecialDiscountPrice;
	}

	/**
	 * @return sadSpecialDiscountPercent
	 */
	public Integer getSadSpecialDiscountPercent() {
		return sadSpecialDiscountPercent;
	}

	/**
	 * @param sadSpecialDiscountPercent セットする sadSpecialDiscountPercent
	 */
	public void setSadSpecialDiscountPercent(Integer sadSpecialDiscountPercent) {
		this.sadSpecialDiscountPercent = sadSpecialDiscountPercent;
	}

	/**
	 * @return sadTicketKbn
	 */
	public String getSadTicketKbn() {
		return sadTicketKbn;
	}

	/**
	 * @param sadTicketKbn セットする sadTicketKbn
	 */
	public void setSadTicketKbn(String sadTicketKbn) {
		this.sadTicketKbn = sadTicketKbn;
	}

	/**
	 * @return sadSaleProceeds
	 */
	public Integer getSadSaleProceeds() {
		return sadSaleProceeds;
	}

	/**
	 * @param sadSaleProceeds セットする sadSaleProceeds
	 */
	public void setSadSaleProceeds(Integer sadSaleProceeds) {
		this.sadSaleProceeds = sadSaleProceeds;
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
	 * @return sadSaleProceedsReceivable
	 */
	public Integer getSadSaleProceedsReceivable() {
		return sadSaleProceedsReceivable;
	}

	/**
	 * @param sadSaleProceedsReceivable セットする sadSaleProceedsReceivable
	 */
	public void setSadSaleProceedsReceivable(Integer sadSaleProceedsReceivable) {
		this.sadSaleProceedsReceivable = sadSaleProceedsReceivable;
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
	 * @return sadDiscountAll
	 */
	public Integer getSadDiscountAll() {
		return sadDiscountAll;
	}

	/**
	 * @param sadDiscountAll セットする sadDiscountAll
	 */
	public void setSadDiscountAll(Integer sadDiscountAll) {
		this.sadDiscountAll = sadDiscountAll;
	}

	/**
	 * @return sadDiscountSales
	 */
	public Integer getSadDiscountSales() {
		return sadDiscountSales;
	}

	/**
	 * @param sadDiscountSales セットする sadDiscountSales
	 */
	public void setSadDiscountSales(Integer sadDiscountSales) {
		this.sadDiscountSales = sadDiscountSales;
	}

	/**
	 * @return sadDiscountCouponSales
	 */
	public Integer getSadDiscountCouponSales() {
		return sadDiscountCouponSales;
	}

	/**
	 * @param sadDiscountCouponSales セットする sadDiscountCouponSales
	 */
	public void setSadDiscountCouponSales(Integer sadDiscountCouponSales) {
		this.sadDiscountCouponSales = sadDiscountCouponSales;
	}

	/**
	 * @return sadWorkingMins
	 */
	public Timestamp getSadWorkingMins() {
		return sadWorkingMins;
	}

	/**
	 * @param sadWorkingMins セットする sadWorkingMins
	 */
	public void setSadWorkingMins(Timestamp sadWorkingMins) {
		this.sadWorkingMins = sadWorkingMins;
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
	 * @return sadSpecialDiscountSales
	 */
	public Integer getSadSpecialDiscountSales() {
		return sadSpecialDiscountSales;
	}

	/**
	 * @param sadSpecialDiscountSales セットする sadSpecialDiscountSales
	 */
	public void setSadSpecialDiscountSales(Integer sadSpecialDiscountSales) {
		this.sadSpecialDiscountSales = sadSpecialDiscountSales;
	}

	/**
	 * @return sadSpecialDiscountGoods
	 */
	public Integer getSadSpecialDiscountGoods() {
		return sadSpecialDiscountGoods;
	}

	/**
	 * @param sadSpecialDiscountGoods セットする sadSpecialDiscountGoods
	 */
	public void setSadSpecialDiscountGoods(Integer sadSpecialDiscountGoods) {
		this.sadSpecialDiscountGoods = sadSpecialDiscountGoods;
	}

	/**
	 * @return salesGoodsTantouId
	 */
	public String getSalesGoodsTantouId() {
		return salesGoodsTantouId;
	}

	/**
	 * @param salesGoodsTantouId セットする salesGoodsTantouId
	 */
	public void setSalesGoodsTantouId(String salesGoodsTantouId) {
		this.salesGoodsTantouId = salesGoodsTantouId;
	}

	/**
	 * @return salesGoodsTantouName
	 */
	public String getSalesGoodsTantouName() {
		return salesGoodsTantouName;
	}

	/**
	 * @param salesGoodsTantouName セットする salesGoodsTantouName
	 */
	public void setSalesGoodsTantouName(String salesGoodsTantouName) {
		this.salesGoodsTantouName = salesGoodsTantouName;
	}

	/* Add start n.shinki 日本ビューティ対応 */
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
	 * @return detailTax
	 */
	public Integer getDetailTax() {
		return detailTax;
	}

	/**
	 * @param detailTax セットする detailTax
	 */
	public void setDetailTax(Integer detailTax) {
		this.detailTax = detailTax;
	}
	/* Add end n.shinki 日本ビューティ対応 */

	@Column("sad_use_premium")
	public void setSadUsePremium(Integer sadUsePremium) {
		this.sadUsePremium = sadUsePremium;
	}

	public Integer getSadUsePremium() {
		return sadUsePremium;
	}

	@Column("sad_deduct_premium")
	public void setSadDeductPremium(Integer sadDeductPremium) {
		this.sadDeductPremium = sadDeductPremium;
	}

	public Integer getSadDeductPremium() {
		return sadDeductPremium;
	}

	@Column("sad_deduct_tax_premium")
	public void setSadDeductTaxPremium(Integer sadDeductTaxPremium) {
		this.sadDeductTaxPremium = sadDeductTaxPremium;
	}

	public Integer getSadDeductTaxPremium() {
		return sadDeductTaxPremium;
	}

	/**
	 * @return sadDiscountKm
	 */
	@Column("sad_discount_km")
	public Integer getSadDiscountKm() {
		return sadDiscountKm;
	}

	/**
	 * @param sadDiscountKm セットする sadDiscountKm
	 */
	public void setSadDiscountKm(Integer sadDiscountKm) {
		this.sadDiscountKm = sadDiscountKm;
	}

	/**
	 * @return healthInsuranceTreatmentKbn
	 */
	@Column("health_insurance_treatment_kbn")
	public String getHealthInsuranceTreatmentKbn() {
		return healthInsuranceTreatmentKbn;
	}

	/**
	 * @param healthInsuranceTreatmentKbn セットする healthInsuranceTreatmentKbn
	 */
	public void setHealthInsuranceTreatmentKbn(
			String healthInsuranceTreatmentKbn) {
		this.healthInsuranceTreatmentKbn = healthInsuranceTreatmentKbn;
	}

	/**
	 * @return sadDiscountTicketSales
	 */
	public Integer getSadDiscountTicketSales() {
		return sadDiscountTicketSales;
	}

	/**
	 * @param sadDiscountTicketSales セットする sadDiscountTicketSales
	 */
	public void setSadDiscountTicketSales(Integer sadDiscountTicketSales) {
		this.sadDiscountTicketSales = sadDiscountTicketSales;
	}

	/**
	 * @return sadDiscountTicketGoods
	 */
	public Integer getSadDiscountTicketGoods() {
		return sadDiscountTicketGoods;
	}

	/**
	 * @param sadDiscountTicketGoods セットする sadDiscountTicketGoods
	 */
	public void setSadDiscountTicketGoods(Integer sadDiscountTicketGoods) {
		this.sadDiscountTicketGoods = sadDiscountTicketGoods;
	}

	@Column("koumoku_kbn")
	public String getKoumokuKbn() {
		return koumokuKbn;
	}

	public void setKoumokuKbn(String koumokuKbn) {
		this.koumokuKbn = koumokuKbn;
	}
	
	/**
	 * @return staffList
	 */
	public List<HashMap<String, String>> getStaffList() {
		return staffList;
	}

	/**
	 * @param staffList セットする staffList
	 */
	public void setStaffList(List<HashMap<String, String>> staffList) {
		this.staffList = staffList;
	}
}
