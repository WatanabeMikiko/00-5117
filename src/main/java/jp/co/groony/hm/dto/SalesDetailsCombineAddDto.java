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
 * 別会計売上明細
 * @author kakuta
 */
@Bean(table="sales_details_combine_add")
public class SalesDetailsCombineAddDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3655958415565437492L;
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
	 * 別会計売上明細No
	 */
	private Integer sdcaNo;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;
	/**
	 * 数量
	 */
	private Integer sadAmount;
	/**
	 * 売上時商品価格
	 */
	private Integer sadGoodsPrice;
	/**
	 * 商品割引区分
	 */
	private String sadDiscountKbn;
	/**
	 * 円割引
	 */
	private Integer sadDiscountPrice;
	/**
	 * ％割引
	 */
	private Integer sadDiscountPercent;
	/**
	 * 売上時ポイント区分
	 */
	private String sadPointKbn;
	/**
	 * 商品割引額
	 */
	private Integer sadDiscount;
	/**
	 * クーポン割引数量クーポン割引数量
	 */
	private Integer sadDiscountCoupon;
	/**
	 * クーポン割引数量
	 */
	private Integer sadDiscountCouponAmount;
	/**
	 * 商品ID
	 */
	private String sadGoodsId;
	/**
	 * 売上時商品合計金額(セール・タイムセール適用後、商品割引適用後)
	 */
	private Integer sadGoodsTotal;
	/**
	 * 商品グループID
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
	 * 売上区分
	 */
	private String sadSalesKbn;
	/**
	 * 売掛金
	 */
	private Integer sadReceivable;
	/**
	 * 特別割引名目ID
	 */
	private Integer sadSpecialDiscountId;
	/**
	 * 特定割引種別区分
	 */
	private String sadSpecialDiscountKbn;
	/**
	 * 特定名目金額割引
	 */
	private Integer sadSpecialDiscountPrice;
	/**
	 * 特定名目比率割引
	 */
	private Integer sadSpecialDiscountPercent;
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
	 * 特定名目会計割引金額
	 */
	private Integer sadSpecialDiscountSales;
	/**
	 * 特定名目商品割引金額
	 */
	private Integer sadSpecialDiscountGoods;
	/**
	 * 割引券会計割引金額
	 */
	private Integer sadDiscountTicketSales;
	/**
	 * 割引券商品割引金額
	 */
	private Integer sadDiscountTicketGoods;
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
	 * @return sdcaNo
	 */
	@Column("sdca_no")
	public Integer getSdcaNo() {
		return sdcaNo;
	}

	/**
	 * @param sdcaNo セットする sdcaNo
	 */
	public void setSdcaNo(Integer sdcaNo) {
		this.sdcaNo = sdcaNo;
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
	 * @return sadAmount
	 */
	@Column("sad_amount")
	public Integer getSadAmount() {
		return sadAmount;
	}

	/**
	 * @param sadAmount セットする sadAmount
	 */
	public void setSadAmount(Integer sadAmount) {
		this.sadAmount = sadAmount;
	}

	/**
	 * @return sadGoodsPrice
	 */
	@Column("sad_goods_price")
	public Integer getSadGoodsPrice() {
		return sadGoodsPrice;
	}

	/**
	 * @param sadGoodsPrice セットする sadGoodsPrice
	 */
	public void setSadGoodsPrice(Integer sadGoodsPrice) {
		this.sadGoodsPrice = sadGoodsPrice;
	}

	/**
	 * @return sadDiscountKbn
	 */
	@Column("sad_discount_kbn")
	public String getSadDiscountKbn() {
		return sadDiscountKbn;
	}

	/**
	 * @param sadDiscountKbn セットする sadDiscountKbn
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
	 * @param sadDiscountPrice セットする sadDiscountPrice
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
	 * @param sadDiscountPercent セットする sadDiscountPercent
	 */
	public void setSadDiscountPercent(Integer sadDiscountPercent) {
		this.sadDiscountPercent = sadDiscountPercent;
	}

	/**
	 * @return sadPointKbn
	 */
	@Column("sad_point_kbn")
	public String getSadPointKbn() {
		return sadPointKbn;
	}

	/**
	 * @param sadPointKbn セットする sadPointKbn
	 */
	public void setSadPointKbn(String sadPointKbn) {
		this.sadPointKbn = sadPointKbn;
	}

	/**
	 * @return sadDiscount
	 */
	@Column("sad_discount")
	public Integer getSadDiscount() {
		return sadDiscount;
	}

	/**
	 * @param sadDiscount セットする sadDiscount
	 */
	public void setSadDiscount(Integer sadDiscount) {
		this.sadDiscount = sadDiscount;
	}

	/**
	 * @return sadDiscountCoupon
	 */
	@Column("sad_discount_coupon")
	public Integer getSadDiscountCoupon() {
		return sadDiscountCoupon;
	}

	/**
	 * @param sadDiscountCoupon セットする sadDiscountCoupon
	 */
	public void setSadDiscountCoupon(Integer sadDiscountCoupon) {
		this.sadDiscountCoupon = sadDiscountCoupon;
	}

	/**
	 * @return sadDiscountCouponAmount
	 */
	@Column("sad_discount_coupon_amount")
	public Integer getSadDiscountCouponAmount() {
		return sadDiscountCouponAmount;
	}

	/**
	 * @param sadDiscountCouponAmount セットする sadDiscountCouponAmount
	 */
	public void setSadDiscountCouponAmount(Integer sadDiscountCouponAmount) {
		this.sadDiscountCouponAmount = sadDiscountCouponAmount;
	}

	/**
	 * @return sadGoodsId
	 */
	@Column("sad_goods_id")
	public String getSadGoodsId() {
		return sadGoodsId;
	}

	/**
	 * @param sadGoodsId セットする sadGoodsId
	 */
	public void setSadGoodsId(String sadGoodsId) {
		this.sadGoodsId = sadGoodsId;
	}

	/**
	 * @return sadGoodsTotal
	 */
	@Column("sad_goods_total")
	public Integer getSadGoodsTotal() {
		return sadGoodsTotal;
	}

	/**
	 * @param sadGoodsTotal セットする sadGoodsTotal
	 */
	public void setSadGoodsTotal(Integer sadGoodsTotal) {
		this.sadGoodsTotal = sadGoodsTotal;
	}

	/**
	 * @return sadGoodsGroup
	 */
	@Column("sad_goods_group")
	public String getSadGoodsGroup() {
		return sadGoodsGroup;
	}

	/**
	 * @param sadGoodsGroup セットする sadGoodsGroup
	 */
	public void setSadGoodsGroup(String sadGoodsGroup) {
		this.sadGoodsGroup = sadGoodsGroup;
	}

	/**
	 * @return sadOtherGoodsNo
	 */
	@Column("sad_other_goods_no")
	public Integer getSadOtherGoodsNo() {
		return sadOtherGoodsNo;
	}

	/**
	 * @param sadOtherGoodsNo セットする sadOtherGoodsNo
	 */
	public void setSadOtherGoodsNo(Integer sadOtherGoodsNo) {
		this.sadOtherGoodsNo = sadOtherGoodsNo;
	}

	/**
	 * @return sadOpenDate
	 */
	@Column("sad_open_date")
	public Date getSadOpenDate() {
		return sadOpenDate;
	}

	/**
	 * @param sadOpenDate セットする sadOpenDate
	 */
	public void setSadOpenDate(Date sadOpenDate) {
		this.sadOpenDate = sadOpenDate;
	}

	/**
	 * @return sadSalesKbn
	 */
	@Column("sad_sales_kbn")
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
	@Column("sad_receivable")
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
	@Column("sad_special_discount_id")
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
	@Column("sad_special_discount_kbn")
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
	@Column("sad_special_discount_price")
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
	@Column("sad_special_discount_percent")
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
	@Column("sad_ticket_kbn")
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
	@Column("sad_sale_proceeds")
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
	@Column("sad_sale_proceeds_cash")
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
	@Column("sad_sale_proceeds_credit")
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
	@Column("sad_sale_proceeds_ticket")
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
	@Column("sad_sale_proceeds_receivable")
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
	@Column("sad_use_point")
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
	@Column("sad_discount_all")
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
	@Column("sad_discount_sales")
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
	@Column("sad_discount_coupon_sales")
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
	@Column("sad_working_mins")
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
	@Column("sad_use_charge")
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
	@Column("sad_special_discount_sales")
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
	@Column("sad_special_discount_goods")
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
	 * @return sadDiscountTicketSales
	 */
	@Column("sad_discount_ticket_sales")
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
	@Column("sad_discount_ticket_goods")
	public Integer getSadDiscountTicketGoods() {
		return sadDiscountTicketGoods;
	}

	/**
	 * @param sadDiscountTicketGoods セットする sadDiscountTicketGoods
	 */
	public void setSadDiscountTicketGoods(Integer sadDiscountTicketGoods) {
		this.sadDiscountTicketGoods = sadDiscountTicketGoods;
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
