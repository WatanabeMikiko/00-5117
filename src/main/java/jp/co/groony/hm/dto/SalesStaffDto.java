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
 * スタッフ売上DTO
 * @author h.ikemoto
 *
 */
@Bean(table="sales_staff")
public class SalesStaffDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2446183313674891674L;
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
	 * 施術担当者ID
	 */
	private String haUserId;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 配分率
	 */
	private Double allotmentRate;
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
	 * [廃止]特定名目会計割引金額
	 */
	private Integer specialDiscountSales;
	/**
	 * [廃止]特定名目商品割引金額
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
	 * 施術時間
	 */
	private Timestamp workingMins;
	/**
	 * スタッフ売上No
	 */
	private Integer salesStaffNo;
	/**
	 * 販売チケット番号
	 */
	private Integer salesCourseTicketsNo;
	/**
	 * 回目
	 */
	private Integer salesRoundNo;

	/**
	 * 分配済みフラグ
	 */
	private Boolean allotmentFlg;

	/**
	 * 売上金額[利用チャージ]
	 */
	private Integer saleProceedsCharge;

	/**
	 * コースチケット利用区分
	 */
	private String useKbn;

	/**
	 * 登録区分（サーバー:0、POSレジ:1）
	 */
	private String registKbn;

	/**
	 * 作業ポイント
	 */
	private Float workPoint;

	/**
	 * 販売済コースチケット店舗コード
	 */
	private Integer sctOfficeCd;

	/**
	 * 販売済コースチケット端末ID
	 */
	private String sctTermId;

	/**
	 * マイレージ割引
	 */
	private Integer discountKm;

/**
 * 以下表示項目
 */

	/**
	 * 売上のレシート番号
	 */
	private Integer salSalesNo;

	/**
	 * 売上の売上営業日
	 */
	private Timestamp salOpenDate;

	/**
	 * 売上の端末ID
	 */
	private String salTermId;

	/**
	 * 売上の顧客名
	 */
	private String salKyaName;

	/**
	 * 売上明細の売上明細NO
	 */
	private Integer sadSalesDetailsNo;

	/**
	 * 販売済みコースチケット明細の販売チケット番号
	 */
	private Integer sctSalesCourseTicketsNo;

	/**
	 * 販売済みコースチケット明細の回目
	 */
	private Integer sctSalesRoundNo;

	/**
	 * 売上明細の商品ID
	 */
	private String sadGoodsId;

	/**
	 * 売上明細の商品名
	 */
	private String sadGoodsName;

	/**
	 * 売上明細の施術時間
	 */
	private Timestamp sadWorkingMins;

	/**
	 * 売上明細の売上金額
	 */
	private Integer sadSaleProceeds;

	/**
	 * スタッフ売上スタッフ名
	 */
	private String haUserName;

	/**
	 * スタッフ売上スタッフ職種
	 */
	private String userRoleName;

	/**
	 * 予約開始時間
	 */
	private Timestamp reservationStartTime;

	/**
	 * 予約終了時間
	 */
	private Timestamp reservationEndTime;

	/**
	 * 画面からのテキスト入力値（hidden）
	 * 担当変更ボタン押下のタイミングで入力値を保持するためtextからhiddenに保持する
	 */
	private Integer inputValHidden;

	/**
	 * 画面からのテキスト入力で算出された配分金額（hidden）
	 * 担当変更ボタン押下のタイミングで入力値を保持するためtextからhiddenに保持する
	 */
	private Integer proceedsHidden;

	/**
	 * 画面からのテキスト入力値（hidden）
	 * 担当変更ボタン押下のタイミングで入力値を保持するためtextからhiddenに保持する
	 */
	private Float inputWorkPointValHidden;

	/**
	 * スタッフ性別
	 */
	private String haUserSex;

	/**
	 * 工程詳細リスト
	 * 売上分配で使用
	 * 売上ごとに先頭の商品で取得するようにした
	 */
	private List<ProcessDetailsDto> processDetailsDtoItems;

	/**
	 * 商品担当者
	 */
	private String salesGoodsTantouName;
	
	/**
	 * 月会費支払No
	 */
	private Integer smmfpNo;
	
	/**
	 * 月会費チケットNo
	 */
	private Integer smmftNo;
	
	/**
	 * 月会費チケット店舗コード
	 */
	private Integer smmftOfficeCd;
	
	/**
	 * 月会費チケット端末ID
	 */
	private String smmftTermId;
	
	/**
	 * 月会費No
	 */
	private Integer smmfgNo;
	
	/**
	 * 月会費チケット登録区分
	 */
	private String  smmftRegistKbn;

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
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
	 * @return allotmentRate
	 */
	@Column("allotment_rate")
	public Double getAllotmentRate() {
		return allotmentRate;
	}

	/**
	 * @param allotmentRate セットする allotmentRate
	 */
	public void setAllotmentRate(Double allotmentRate) {
		this.allotmentRate = allotmentRate;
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
	 * @return specialDiscountSales
	 */
	@Column("special_discount_sales")
	public Integer getSpecialDiscountSales() {
		return specialDiscountSales;
	}

	/**
	 * @param specialDiscountSales セットする specialDiscountSales
	 */
	public void setSpecialDiscountSales(Integer specialDiscountSales) {
		this.specialDiscountSales = specialDiscountSales;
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
	 * @return discountTicketSales
	 */
	@Column("discount_ticket_sales")
	public Integer getDiscountTicketSales() {
		return discountTicketSales;
	}

	/**
	 * @param discountTicketSales セットする discountTicketSales
	 */
	public void setDiscountTicketSales(Integer discountTicketSales) {
		this.discountTicketSales = discountTicketSales;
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
	 * @return workingMins
	 */
	@Column("working_mins")
	public Timestamp getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Timestamp workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 * @return salesStaffNo
	 */
	@Column("sales_staff_no")
	public Integer getSalesStaffNo() {
		return salesStaffNo;
	}

	/**
	 * @param salesStaffNo セットする salesStaffNo
	 */
	public void setSalesStaffNo(Integer salesStaffNo) {
		this.salesStaffNo = salesStaffNo;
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
	 * @return salesRoundNo
	 */
	@Column("sales_round_no")
	public Integer getSalesRoundNo() {
		return salesRoundNo;
	}

	/**
	 * @param salesRoundNo セットする salesRoundNo
	 */
	public void setSalesRoundNo(Integer salesRoundNo) {
		this.salesRoundNo = salesRoundNo;
	}

	/**
	 * @return salSalesNo
	 */
	public Integer getSalSalesNo() {
		return salSalesNo;
	}

	/**
	 * @param salSalesNo セットする salSalesNo
	 */
	public void setSalSalesNo(Integer salSalesNo) {
		this.salSalesNo = salSalesNo;
	}

	/**
	 * @return salOpenDate
	 */
	public Timestamp getSalOpenDate() {
		return salOpenDate;
	}

	/**
	 * @param salOpenDate セットする salOpenDate
	 */
	public void setSalOpenDate(Timestamp salOpenDate) {
		this.salOpenDate = salOpenDate;
	}

	/**
	 * @return salTermId
	 */
	public String getSalTermId() {
		return salTermId;
	}

	/**
	 * @param salTermId セットする salTermId
	 */
	public void setSalTermId(String salTermId) {
		this.salTermId = salTermId;
	}

	/**
	 * @return salKyaName
	 */
	public String getSalKyaName() {
		return salKyaName;
	}

	/**
	 * @param salKyaName セットする salKyaName
	 */
	public void setSalKyaName(String salKyaName) {
		this.salKyaName = salKyaName;
	}

	/**
	 * @return sadSalesDetailsNo
	 */
	public Integer getSadSalesDetailsNo() {
		return sadSalesDetailsNo;
	}

	/**
	 * @param sadSalesDetailsNo セットする sadSalesDetailsNo
	 */
	public void setSadSalesDetailsNo(Integer sadSalesDetailsNo) {
		this.sadSalesDetailsNo = sadSalesDetailsNo;
	}

	/**
	 * @return sctSalesCourseTicketsNo
	 */
	public Integer getSctSalesCourseTicketsNo() {
		return sctSalesCourseTicketsNo;
	}

	/**
	 * @param sctSalesCourseTicketsNo セットする sctSalesCourseTicketsNo
	 */
	public void setSctSalesCourseTicketsNo(Integer sctSalesCourseTicketsNo) {
		this.sctSalesCourseTicketsNo = sctSalesCourseTicketsNo;
	}

	/**
	 * @return sctSalesRoundNo
	 */
	public Integer getSctSalesRoundNo() {
		return sctSalesRoundNo;
	}

	/**
	 * @param sctSalesRoundNo セットする sctSalesRoundNo
	 */
	public void setSctSalesRoundNo(Integer sctSalesRoundNo) {
		this.sctSalesRoundNo = sctSalesRoundNo;
	}

	/**
	 * @return sadGoodsId
	 */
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
	 * @return sadGoodsName
	 */
	public String getSadGoodsName() {
		return sadGoodsName;
	}

	/**
	 * @param sadGoodsName セットする sadGoodsName
	 */
	public void setSadGoodsName(String sadGoodsName) {
		this.sadGoodsName = sadGoodsName;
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
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return userRoleName
	 */
	public String getUserRoleName() {
		return userRoleName;
	}

	/**
	 * @param userRoleName セットする userRoleName
	 */
	public void setUserRoleName(String userRoleName) {
		this.userRoleName = userRoleName;
	}

	/**
	 * @return allotmentFlg
	 */
	public Boolean isAllotmentFlg() {
		return allotmentFlg;
	}

	/**
	 * @param allotmentFlg セットする allotmentFlg
	 */
	public void setAllotmentFlg(Boolean allotmentFlg) {
		this.allotmentFlg = allotmentFlg;
	}

	/**
	 * @return saleProceedsCharge
	 */
	public Integer getSaleProceedsCharge() {
		return saleProceedsCharge;
	}

	/**
	 * @param saleProceedsCharge セットする saleProceedsCharge
	 */
	public void setSaleProceedsCharge(Integer saleProceedsCharge) {
		this.saleProceedsCharge = saleProceedsCharge;
	}

	/**
	 * @return useKbn
	 */
	public String getUseKbn() {
		return useKbn;
	}

	/**
	 * @param useKbn セットする useKbn
	 */
	public void setUseKbn(String useKbn) {
		this.useKbn = useKbn;
	}

	/**
	 * @return inputValHidden
	 */
	public Integer getInputValHidden() {
		return inputValHidden;
	}

	/**
	 * @param inputValHidden セットする inputValHidden
	 */
	public void setInputValHidden(Integer inputValHidden) {
		this.inputValHidden = inputValHidden;
	}

	/**
	 * @return proceedsHidden
	 */
	public Integer getProceedsHidden() {
		return proceedsHidden;
	}

	/**
	 * @param proceedsHidden セットする proceedsHidden
	 */
	public void setProceedsHidden(Integer proceedsHidden) {
		this.proceedsHidden = proceedsHidden;
	}

	/**
	 * @return reservationStartTime
	 */
	public Timestamp getReservationStartTime() {
		return reservationStartTime;
	}

	/**
	 * @param reservationStartTime セットする reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	/**
	 * @return reservationEndTime
	 */
	public Timestamp getReservationEndTime() {
		return reservationEndTime;
	}

	/**
	 * @param reservationEndTime セットする reservationEndTime
	 */
	public void setReservationEndTime(Timestamp reservationEndTime) {
		this.reservationEndTime = reservationEndTime;
	}

	/**
	 * @return haUserSex
	 */
	public String getHaUserSex() {
		return haUserSex;
	}

	/**
	 * @param haUserSex セットする haUserSex
	 */
	public void setHaUserSex(String haUserSex) {
		this.haUserSex = haUserSex;
	}

	/**
	 * @return registKbn
	 */
	public String getRegistKbn() {
		return registKbn;
	}

	/**
	 * @param registKbn セットする registKbn
	 */
	public void setRegistKbn(String registKbn) {
		this.registKbn = registKbn;
	}

	/**
	 * @return processDetailsDtoItems
	 */
	public List<ProcessDetailsDto> getProcessDetailsDtoItems() {
		return processDetailsDtoItems;
	}

	/**
	 * @param processDetailsDtoItems セットする processDetailsDtoItems
	 */
	public void setProcessDetailsDtoItems(
			List<ProcessDetailsDto> processDetailsDtoItems) {
		this.processDetailsDtoItems = processDetailsDtoItems;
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

	/**
	 * @return workPoint
	 */
	public Float getWorkPoint() {
		return workPoint;
	}

	/**
	 * @param workPoint セットする workPoint
	 */
	public void setWorkPoint(Float workPoint) {
		this.workPoint = workPoint;
	}

	/**
	 * @return inputWorkPointValHidden
	 */
	public Float getInputWorkPointValHidden() {
		return inputWorkPointValHidden;
	}

	/**
	 * @param inputWorkPointValHidden セットする inputWorkPointValHidden
	 */
	public void setInputWorkPointValHidden(Float inputWorkPointValHidden) {
		this.inputWorkPointValHidden = inputWorkPointValHidden;
	}

	/**
	 * @return sctOfficeCd
	 */
	@Column("sct_office_cd")
	public Integer getSctOfficeCd() {
		return sctOfficeCd;
	}

	/**
	 * @param sctOfficeCd セットする sctOfficeCd
	 */
	public void setSctOfficeCd(Integer sctOfficeCd) {
		this.sctOfficeCd = sctOfficeCd;
	}

	/**
	 * @return sctTermId
	 */
	@Column("sct_term_id")
	public String getSctTermId() {
		return sctTermId;
	}

	/**
	 * @param sctTermId セットする sctTermId
	 */
	public void setSctTermId(String sctTermId) {
		this.sctTermId = sctTermId;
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
	 * @return the smmfpNo
	 */
	@Column("smmfp_no")
	public Integer getSmmfpNo() {
		return smmfpNo;
	}

	/**
	 * @param smmfpNo the smmfpNo to set
	 */
	public void setSmmfpNo(Integer smmfpNo) {
		this.smmfpNo = smmfpNo;
	}

	/**
	 * @return the smmftNo
	 */
	@Column("smmft_no")
	public Integer getSmmftNo() {
		return smmftNo;
	}

	/**
	 * @param smmftNo the smmftNo to set
	 */
	public void setSmmftNo(Integer smmftNo) {
		this.smmftNo = smmftNo;
	}

	/**
	 * @return the smmftOfficeCd
	 */
	@Column("smmft_office_cd")
	public Integer getSmmftOfficeCd() {
		return smmftOfficeCd;
	}

	/**
	 * @param smmftOfficeCd the smmftOfficeCd to set
	 */
	public void setSmmftOfficeCd(Integer smmftOfficeCd) {
		this.smmftOfficeCd = smmftOfficeCd;
	}

	/**
	 * @return the smmftTermId
	 */
	@Column("smmft_term_id")
	public String getSmmftTermId() {
		return smmftTermId;
	}

	/**
	 * @param smmftTermId the smmftTermId to set
	 */
	public void setSmmftTermId(String smmftTermId) {
		this.smmftTermId = smmftTermId;
	}

	/**
	 * @return the smmfgNo
	 */
	@Column("smmfg_no")
	public Integer getSmmfgNo() {
		return smmfgNo;
	}

	/**
	 * @param smmfgNo the smmfgNo to set
	 */
	public void setSmmfgNo(Integer smmfgNo) {
		this.smmfgNo = smmfgNo;
	}

	/**
	 * @return the smmftRegistKbn
	 */
	@Column("smmft_regist_kbn")
	public String getSmmftRegistKbn() {
		return smmftRegistKbn;
	}

	/**
	 * @param smmftRegistKbn the smmftRegistKbn to set
	 */
	public void setSmmftRegistKbn(String smmftRegistKbn) {
		this.smmftRegistKbn = smmftRegistKbn;
	}	

}
