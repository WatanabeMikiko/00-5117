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
 * 販売済コースチケットDTO
 * @author h.ikemoto
 *
 */
@Bean(table="sales_course_tickets")
public class SalesCourseTicketsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3189323948269903185L;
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
	 * 販売済コースチケット番号
	 */
	private Integer salesCourseTicketsNo;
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
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;
	/**
	 * 販売時合計回数
	 */
	private Integer totalRound;
	/**
	 * 販売時合計施術時間
	 */
	private Timestamp totalWorkingMins;
	/**
	 * 販売時合計利用金額
	 */
	private Integer totalAvailablePrice;
	/**
	 * 利用期限
	 */
	private Timestamp limitDate;
	/**
	 * 売上金額
	 */
	private Integer saleProceeds;
	/**
	 * 売上金額[現金]
	 */
	private Integer saleProceedsCash;
	/**
	 * 売上金額[クレジット]
	 */
	private Integer saleProceedsCredit;
	/**
	 * 売上金額[金券]
	 */
	private Integer saleProceedsTicket;
	/**
	 * 売上金額[売掛金]
	 */
	private Integer saleProceedsReceivable;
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
	 * 利用ポイント
	 */
	private Integer usePoint;
	/**
	 * 割引額
	 */
	private Integer discount;
	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlag;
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
	private Integer specialDiscountSalse;
	/**
	 * 特定名目商品割引金額
	 */
	private Integer specialDiscountGoods;
	/**
	 * 割引券会計割引金額
	 */
	private Integer discountTicketSalse;
	/**
	 * 割引券商品割引金額
	 */
	private Integer discountTicketGoods;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 販売した店舗コード
	 */
	private Integer salesOfficeCd;

	/**
	 * 販売した端末ID
	 */
	private String salesTermId;

	/**
	 * マイレージ割引
	 */
	private Integer discountKm;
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
	 * 返品店舗コード
	 */
	private Integer retOfficeCd;
	/**
	 * 返品端末ID
	 */
	private String retTermId;
	/**
	 * 返品レシート番号
	 */
	private Integer retSalesNo;
	/**
	 * 解約したレジ担当者
	 */
	private String canHaUserName;
	/**
	 * 返品したレジ担当者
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
	 * 支払金種のリスト
	 */
	private List<TicketPaymentDetailsDto> paymentDetailsItems;

//以下、DB以外の項目

	/**
	 * 販売した担当者コード
	 */
	private String salesGoodsTantouId;


	/**
	 * 販売した担当者名
	 */
	private String salesGoodsTantouName;


	/**
	 * 使用済
	 */
	private Integer usedCnt;

	/**
	 * 消費金額
	 */
	private Integer usedAvailablePrice;

	/**
	 * 残
	 */
	private Integer restCnt;

	/**
	 * 預かり残高
	 */
	private Integer unUsedAvailablePrice;

	/**
	 * 購入店名
	 */
	private String ofName;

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
	 * インポート時のエラーを示すフラグ
	 */
	private boolean importError;

	/**
	 * 送金金額
	 */
	private Integer saleProceedsRemittance;

	/**
	 * 振込金額
	 */
	private Integer saleProceedsTransfer;

	/**
	 * 振替金額
	 */
	private Integer saleProceedsChange;

	/**
	 * 入金済み
	 */
	private Integer paidTotal;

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
	 * 初回消化日
	 */
	private Timestamp firstDigestionDate;

	/**
	 * 最終消化日
	 */
	private Timestamp finalDigestionDate;

	/**
	 * 最終来店日
	 */
	private Timestamp lastVisitDate;

	/**
	 * フレキシブルチケットか否か
	 */
	private boolean flexibleTicketFlag;

	/**
	 * 時間/1回(分)
	 */
	private Integer flexibleTime;

	/**
	 * 契約日
	 */
	private Timestamp openDate;

	/**
	 * 最終入金日
	 */
	private Timestamp lastReceiptDate;

	/**
	 * SD物販商品説明文
	 */
	private String gdsSdGoodsText;

	/**
	 * 販売済みコースチケット詳細 DTOリスト
	 */
	private List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems;
	public List<SalesCourseTicketsDetailsDto> getSalesCourseTicketsDetailsDtoItems() {
		return salesCourseTicketsDetailsDtoItems;
	}
	public void setSalesCourseTicketsDetailsDtoItems( List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoItems) {
		this.salesCourseTicketsDetailsDtoItems = salesCourseTicketsDetailsDtoItems;
	}

	/**
	 * レシート番号
	 */
	private String receiptNo;

	/**
	 * 実日
	 */
	private Timestamp actualDate;

	/**
	 * 商品画像
	 */
	private String gdsGoodsImage;

	/**
	 * 商品ID
	 */
	private String gdsGoodsId;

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
	 * @return salesCourseTicketsNo
	 */
	@Column("sales_course_tickets_no")
	public Integer getSalesCourseTicketsNo() {
		return salesCourseTicketsNo;
	}

	/**
	 * @param salesCourseTicketsNo セットする salesCourseTicketsNo
	 */
	public void setSalesCourseTicketsNo(Integer salesCourseTicketsNo) {
		this.salesCourseTicketsNo = salesCourseTicketsNo;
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
	 * @return totalRound
	 */
	@Column("total_round")
	public Integer getTotalRound() {
		return totalRound;
	}

	/**
	 * @param totalRound セットする totalRound
	 */
	public void setTotalRound(Integer totalRound) {
		this.totalRound = totalRound;
	}

	/**
	 * @return totalWorkingMins
	 */
	@Column("total_working_mins")
	public Timestamp getTotalWorkingMins() {
		return totalWorkingMins;
	}

	/**
	 * @param totalWorkingMins セットする totalWorkingMins
	 */
	public void setTotalWorkingMins(Timestamp totalWorkingMins) {
		this.totalWorkingMins = totalWorkingMins;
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
	 * @return saleProceeds
	 */
	@Column("sale_proceeds")
	public Integer getSaleProceeds() {
		return saleProceeds;
	}

	/**
	 * @param saleProceeds セットする saleProceeds
	 */
	public void setSaleProceeds(Integer saleProceeds) {
		this.saleProceeds = saleProceeds;
	}

	/**
	 * @return saleProceedsCash
	 */
	@Column("sale_proceeds_cash")
	public Integer getSaleProceedsCash() {
		return saleProceedsCash;
	}

	/**
	 * @param saleProceedsCash セットする saleProceedsCash
	 */
	public void setSaleProceedsCash(Integer saleProceedsCash) {
		this.saleProceedsCash = saleProceedsCash;
	}

	/**
	 * @return saleProceedsCredit
	 */
	@Column("sale_proceeds_credit")
	public Integer getSaleProceedsCredit() {
		return saleProceedsCredit;
	}

	/**
	 * @param saleProceedsCredit セットする saleProceedsCredit
	 */
	public void setSaleProceedsCredit(Integer saleProceedsCredit) {
		this.saleProceedsCredit = saleProceedsCredit;
	}

	/**
	 * @return saleProceedsTicket
	 */
	@Column("sale_proceeds_ticket")
	public Integer getSaleProceedsTicket() {
		return saleProceedsTicket;
	}

	/**
	 * @param saleProceedsTicket セットする saleProceedsTicket
	 */
	public void setSaleProceedsTicket(Integer saleProceedsTicket) {
		this.saleProceedsTicket = saleProceedsTicket;
	}

	/**
	 * @return saleProceedsReceivable
	 */
	@Column("sale_proceeds_receivable")
	public Integer getSaleProceedsReceivable() {
		return saleProceedsReceivable;
	}

	/**
	 * @param saleProceedsReceivable セットする saleProceedsReceivable
	 */
	public void setSaleProceedsReceivable(Integer saleProceedsReceivable) {
		this.saleProceedsReceivable = saleProceedsReceivable;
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
	@Column("special_discount_salse")
	public Integer getSpecialDiscountSalse() {
		return specialDiscountSalse;
	}

	/**
	 * @param specialDiscountSalse セットする specialDiscountSalse
	 */
	public void setSpecialDiscountSalse(Integer specialDiscountSalse) {
		this.specialDiscountSalse = specialDiscountSalse;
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
	@Column("discount_ticket_salse")
	public Integer getDiscountTicketSalse() {
		return discountTicketSalse;
	}

	/**
	 * @param discountTicketSalse セットする discountTicketSalse
	 */
	public void setDiscountTicketSalse(Integer discountTicketSalse) {
		this.discountTicketSalse = discountTicketSalse;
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
	 * @return usedCnt
	 */
	public Integer getUsedCnt() {
		return usedCnt;
	}

	/**
	 * @param usedCnt セットする usedCnt
	 */
	public void setUsedCnt(Integer usedCnt) {
		this.usedCnt = usedCnt;
	}

	/**
	 * @param usedAvailablePrice セットする usedAvailablePrice
	 */
	public void setUsedAvailablePrice(Integer usedAvailablePrice) {
		this.usedAvailablePrice = usedAvailablePrice;
	}

	/**
	 * @return usedAvailablePrice
	 */
	public Integer getUsedAvailablePrice() {
		return usedAvailablePrice;
	}

	/**
	 * @return restCnt
	 */
	public Integer getRestCnt() {
		return restCnt;
	}

	/**
	 * @param restCnt セットする restCnt
	 */
	public void setRestCnt(Integer restCnt) {
		this.restCnt = restCnt;
	}

	/**
	 * @param unUsedAvailablePrice セットする unUsedAvailablePrice
	 */
	public void setUnUsedAvailablePrice(Integer unUsedAvailablePrice) {
		this.unUsedAvailablePrice = unUsedAvailablePrice;
	}
	/**
	 * @return unUsedAvailablePrice
	 */
	public Integer getUnUsedAvailablePrice() {
		return unUsedAvailablePrice;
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
	 * @return salesOfficeCd
	 */
	public Integer getSalesOfficeCd() {
		return salesOfficeCd;
	}

	/**
	 * @param salesOfficeCd セットする salesOfficeCd
	 */
	public void setSalesOfficeCd(Integer salesOfficeCd) {
		this.salesOfficeCd = salesOfficeCd;
	}

	/**
	 * @return salesTermId
	 */
	public String getSalesTermId() {
		return salesTermId;
	}

	/**
	 * @param salesTermId セットする salesTermId
	 */
	public void setSalesTermId(String salesTermId) {
		this.salesTermId = salesTermId;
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
	 * @return saleProceedsRemittance
	 */
	public Integer getSaleProceedsRemittance() {
		return saleProceedsRemittance;
	}
	/**
	 * @param saleProceedsRemittance セットする saleProceedsRemittance
	 */
	public void setSaleProceedsRemittance(Integer saleProceedsRemittance) {
		this.saleProceedsRemittance = saleProceedsRemittance;
	}
	/**
	 * @return saleProceedsTransfer
	 */
	public Integer getSaleProceedsTransfer() {
		return saleProceedsTransfer;
	}
	/**
	 * @param saleProceedsTransfer セットする saleProceedsTransfer
	 */
	public void setSaleProceedsTransfer(Integer saleProceedsTransfer) {
		this.saleProceedsTransfer = saleProceedsTransfer;
	}
	/**
	 * @return saleProceedsChange
	 */
	public Integer getSaleProceedsChange() {
		return saleProceedsChange;
	}
	/**
	 * @param saleProceedsChange セットする saleProceedsChange
	 */
	public void setSaleProceedsChange(Integer saleProceedsChange) {
		this.saleProceedsChange = saleProceedsChange;
	}

	// **** 2018/7/2 追加(start)
	// Hmma02474で使用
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

	// **** 2018/7/2 追加(end)

	/**
	 * @return cancelOfficeCd
	 */
	@Column("cancel_office_cd")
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
	@Column("cancel_term_id")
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
	@Column("cancel_sales_no")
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
	@Column("cancel_date")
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
	 * @return paidTotal
	 */
	public Integer getPaidTotal() {
		return paidTotal;
	}
	/**
	 * @param paidTotal セットする paidTotal
	 */
	public void setPaidTotal(Integer paidTotal) {
		this.paidTotal = paidTotal;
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
	 * @return firstDigestionDate
	 */
	public Timestamp getFirstDigestionDate() {
		return firstDigestionDate;
	}
	/**
	 * @param firstDigestionDate セットする firstDigestionDate
	 */
	public void setFirstDigestionDate(Timestamp firstDigestionDate) {
		this.firstDigestionDate = firstDigestionDate;
	}
	/**
	 * @return finalDigestionDate
	 */
	public Timestamp getFinalDigestionDate() {
		return finalDigestionDate;
	}
	/**
	 * @param finalDigestionDate セットする finalDigestionDate
	 */
	public void setFinalDigestionDate(Timestamp finalDigestionDate) {
		this.finalDigestionDate = finalDigestionDate;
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
	 * @return flexibleTicketFlag
	 */
	public boolean isFlexibleTicketFlag() {
		return flexibleTicketFlag;
	}
	/**
	 * @param flexibleTicketFlag セットする flexibleTicketFlag
	 */
	public void setFlexibleTicketFlag(boolean flexibleTicketFlag) {
		this.flexibleTicketFlag = flexibleTicketFlag;
	}
	/**
	 * @return flexibleTime
	 */
	public Integer getFlexibleTime() {
		return flexibleTime;
	}
	/**
	 * @param flexibleTime セットする flexibleTime
	 */
	public void setFlexibleTime(Integer flexibleTime) {
		this.flexibleTime = flexibleTime;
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
	 * @return retOfficeCd
	 */
	public Integer getRetOfficeCd() {
		return retOfficeCd;
	}
	/**
	 * @param retOfficeCd セットする retOfficeCd
	 */
	public void setRetOfficeCd(Integer retOfficeCd) {
		this.retOfficeCd = retOfficeCd;
	}
	/**
	 * @return retTermId
	 */
	public String getRetTermId() {
		return retTermId;
	}
	/**
	 * @param retTermId セットする retTermId
	 */
	public void setRetTermId(String retTermId) {
		this.retTermId = retTermId;
	}
	/**
	 * @return retSalesNo
	 */
	public Integer getRetSalesNo() {
		return retSalesNo;
	}
	/**
	 * @param retSalesNo セットする retSalesNo
	 */
	public void setRetSalesNo(Integer retSalesNo) {
		this.retSalesNo = retSalesNo;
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
	 * @return canHaUserName
	 */
	public String getCanHaUserName() {
		return canHaUserName;
	}
	/**
	 * @param canHaUserName セットする canHaUserName
	 */
	public void setCanHaUserName(String canHaUserName) {
		this.canHaUserName = canHaUserName;
	}
	/**
	 * @return openDate
	 */
	public Timestamp getOpenDate() {
		return openDate;
	}
	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Timestamp openDate) {
		this.openDate = openDate;
	}
	/**
	 * @return lastReceiptDate
	 */
	public Timestamp getLastReceiptDate() {
		return lastReceiptDate;
	}
	/**
	 * @param lastReceiptDate セットする lastReceiptDate
	 */
	public void setLastReceiptDate(Timestamp lastReceiptDate) {
		this.lastReceiptDate = lastReceiptDate;
	}

	/**
	 * @return actualDate
	 */
	public Timestamp getActualDate() {
		return actualDate;
	}
	/**
	 * @param actualDate セットする actualDate
	 */
	public void setActualDate(Timestamp actualDate) {
		this.actualDate = actualDate;
	}
	/**
	 * @return gdsSdGoodsText
	 */
	public String getGdsSdGoodsText() {
		return gdsSdGoodsText;
	}
	/**
	 * @param gdsSdGoodsText セットする gdsSdGoodsText
	 */
	public void setGdsSdGoodsText(String gdsSdGoodsText) {
		this.gdsSdGoodsText = gdsSdGoodsText;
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
	 * @return gdsGoodsImage
	 */
	public String getGdsGoodsImage() {
		return gdsGoodsImage;
	}
	/**
	 * @param gdsGoodsImage セットする gdsGoodsImage
	 */
	public void setGdsGoodsImage(String gdsGoodsImage) {
		this.gdsGoodsImage = gdsGoodsImage;
	}

	/**
	 * @return gdsGoodsId
	 */
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}
	/**
	 * @param gdsGoodsId セットする gdsGoodsId
	 */
	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	// 2018/7/2 追加 (start) ----------------------------------------------------
	// Hmma02474で使用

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

	// 2018/7/2 追加 (end) ----------------------------------------------------

}
