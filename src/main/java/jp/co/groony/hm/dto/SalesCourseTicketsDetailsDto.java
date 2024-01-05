/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 販売済コースチケット明細
 * @author h.ikemoto
 */
@Bean(table="sales_course_tickets_details")
public class SalesCourseTicketsDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1874996682859264368L;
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
	 * 販売チケット番号
	 */
	private Integer salesCourseTicketsNo;
	/**
	 * 回目
	 */
	private Integer salesRoundNo;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 販売時施術時間
	 */
	private Timestamp workingMins;
	/**
	 * 販売時利用金額
	 */
	private Integer availablePrice;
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
	 * 利用済み区分
	 */
	private String usedKbn;
	/**
	 * 利用した店舗コード
	 */
	private Integer usedOfficeCd;
	/**
	 * 利用した端末ID
	 */
	private String usedTermId;
	/**
	 * 利用したレシート番号
	 */
	private Integer usedSalesNo;
	/**
	 * 利用した会員ID
	 */
	private String usedKaiinNo;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日時
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日時
	 */
	private Timestamp timestamp;
	/**
	 * 予約した店舗コード
	 */
	private Integer reserveOfficeCd;
	/**
	 * 予約した端末ID
	 */
	private String reserveTermId;
	/**
	 * 予約コード
	 */
	private Long reservationCd;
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
	 * 利用日
	 */
	private Timestamp usedDate;
	/**
	 * 施術名称
	 */
	private String ctdName;
	/**
	 * 施術略称
	 */
	private String abbreviateCtdName;
	/**
	 * マイレージ割引
	 */
	private Integer discountKm;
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
	 * 販売時最低施術間隔（日数）
	 */
	private Integer medicalIntervalDays;


//以下、DB以外の項目

	/**
	 * コース名（商品名）
	 */
	private String goodsName;

	/**
	 * 利用店舗名
	 */
	private String usedOfficeName;

	/**
	 * 表示用利用店舗名
	 */
	private String usedOfficeNameDisp;

	/**
	 * 商品グループ
	 */
	private String goodsGroup;

	/**
	 * 商品グループ名
	 */
	private String goodsGroupName;

	/**
	 * 表示順
	 */
	private Integer dspOrder;

	/**
	 * 商品略称
	 */
	private String abbreviateGoodsName;

	/**
	 * 利用レシート番号
	 */
	private String usedReceiptNo;

	/**
	 * 予約開始時刻
	 */
	private Timestamp ReservationStartTime;

	/**
	 * 予約特定機材リスト
	 */
	private List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;

	/**
	 * 予約特定機材リスト バックアップ（設定画面の戻る用）
	 */
	private List<ReservationSpecificEquipmentDto> backReservationSpecificEquipmentDtoItems;

	/**
	 * 会計済みフラグ（済:true、false:未）
	 */
	private boolean completedFlag;

	/**
	 * レシート番号
	 */
	private Integer salesNo;

	/**
	 * 売上明細NO
	 */
	private Integer salesDetailsNo;

	/**
	 * チケットID
	 */
	public String ticketsNoRemarks;

	/**
	 * 販売時合計施術時間
	 */
	private Timestamp totalWorkingMins;

	/**
	 * 売上営業日
	 */
	private Date openDate;

	/**
	 * 解約日
	 */
	private Timestamp cancelDate;

	/**
	 * 解約日（表示用）
	 */
	private Timestamp cancelDateDisp;

	/**
     * サービスごとのインデックス
     */
    private Integer serviceIdx;

    /**
	 * 消費金額
	 */
	private Integer usedAvailablePrice;

	/**
	 * 残
	 */
	private Integer restCnt;

	/**
	 * 売上日時
	 */
	private Timestamp salSalesDate;

	/**
	 * 初回消化日
	 */
	private Timestamp firstDigestionDate;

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
	 * 返品営業日
	 */
	private Date salReturnedOpenDate;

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
	private String changeTermId;

	/**
	 * 切替売上明細No
	 */
	private Integer changeSalesDetailsNo;

	/**
	 * 切替後コースチケット名
	 */
	private String changeGoodsName;

	/**
	 * 切替時購入金額
	 */
	private Integer changeSaleProceeds;

	/**
	 * プラス売上切替区分（切替前：0、切替先：1）
	 */
	private String changeSalesKbn;

	/**
	 * マイナス売上切替区分（切替前：0、切替先：1）
	 */
	private String changeTicketsKbn;

	/**
	 * 返品金額
	 */
	private Integer returnSaPrice;

	/**
	 * マイナス会計時にtrue
	 */
	private boolean minusSalesflg;

	/**
	 * マイナス会計金額
	 */
	private Integer minusPrice;

	/**
	 * チケット履歴コース名（商品名）
	 */
	private String sadGoodsName;

	/**
	 * 商品ID
	 */
	private String sadGoodsId;

	/**
	 * 画像
	 */
	private String goodsImage;

	/**
	 * チケット解約フラグ(true:解約済み false:所持)
	 */
	private boolean cancelFlg;

	/**
	 * 販売時合計回数
	 */
	private Integer totalRound;

	/**
	 * チケット状況区分
	 */
	private Integer salesTicketsKbn;

	/**
	 * チケット履歴表示用区分
	 */
	private Integer recKbn;

	/**
	 * チケット履歴明細リスト
	 */
	private List<SalesCourseTicketsDetailsDto> ticketsItems;

	/**
	 * 有効期限
	 */
	private Timestamp limitDate;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 役務残金額
	 */
	private Integer servicesRemainder;

	/**
	 * 実日
	 */
	private Timestamp actualDate;

	/**
	 * 利用済み区分(バックアップ)
	 */
	private String usedKbnBackup;
	/**
	 * 利用日(バックアップ)
	 */
	private Timestamp usedDateBackup;
	/**
	 * 施術バナー
	 */
	private String roundBanner;

	/**
	 * 施術担当者 ID
	 */
    private String salesGoodsTantouId;

	/**
	 * 施術担当者名
	 */
	private String salesGoodsTantouName;

	/**
	 * 施術担当者 性別
	 */
	private String salesGoodsTantouSex;

	/**
	 * 施術履歴用 画面表示 施術スタッフリスト
	 * キー
	 * tantouSex;
	 * tantouName;
	 * tantouId;
	 */
	private List<HashMap<String, String>> staffList;

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 * Main staff incharge
	 */
	private String staffIncharge;
	//ビューティーラッシュ add 2020/12/21 end

	/**
	 * 商品工程リスト
	 */
	private List<ProcessRoundDto> processRoundDtoItems;

    /**
     * 測定施術時間Dto
     */
    private TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto;

    /**
     * 表示用施術時間
     * 非DB項目
     */
	private String dispTreatmentTime;

	/**
	 * 工程の担当者が一人でも設定されていればtrue
     * DBの項目ではない
	 */
	private boolean existsProcessTantouFlg;

	/**
	 * 施術目安時間調整
	 */
	private Integer adjustmentTime;

	/**
	 * 作業時間
	 */
	private Timestamp workingHours;

	/**
	 * クローン
	 */
	public SalesCourseTicketsDetailsDto clone() {

		SalesCourseTicketsDetailsDto cloneDto = new SalesCourseTicketsDetailsDto();

		cloneDto.companyCd = this.companyCd;
    	cloneDto.officeCd = this.officeCd;
    	cloneDto.termId = this.termId;
    	cloneDto.salesCourseTicketsNo = this.salesCourseTicketsNo;
    	cloneDto.salesRoundNo = this.salesRoundNo;
    	cloneDto.goodsId = this.goodsId;
    	cloneDto.workingMins = this.workingMins;
    	cloneDto.availablePrice = this.availablePrice;
    	cloneDto.saleProceeds = this.saleProceeds;
    	cloneDto.saleProceedsCash = this.saleProceedsCash;
    	cloneDto.saleProceedsCredit = this.saleProceedsCredit;
    	cloneDto.saleProceedsTicket = this.saleProceedsTicket;
    	cloneDto.saleProceedsReceivable = this.saleProceedsReceivable;
    	cloneDto.usedKbn = this.usedKbn;
    	cloneDto.usedOfficeCd = this.usedOfficeCd;
    	cloneDto.usedTermId = this.usedTermId;
    	cloneDto.usedSalesNo = this.usedSalesNo;
    	cloneDto.usedKaiinNo = this.usedKaiinNo;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;
    	cloneDto.reserveOfficeCd = this.reserveOfficeCd;
    	cloneDto.reserveTermId = this.reserveTermId;
    	cloneDto.reservationCd = this.reservationCd;
    	cloneDto.usePoint = this.usePoint;
    	cloneDto.discount = this.discount;
    	cloneDto.discountSales = this.discountSales;
    	cloneDto.discountGoods = this.discountGoods;
    	cloneDto.discountCouponSales = this.discountCouponSales;
    	cloneDto.discountCouponGoods = this.discountCouponGoods;
    	cloneDto.specialDiscountSales = this.specialDiscountSales;
    	cloneDto.specialDiscountGoods = this.specialDiscountGoods;
    	cloneDto.discountTicketSales = this.discountTicketSales;
    	cloneDto.discountTicketGoods = this.discountTicketGoods;
    	cloneDto.usedDate = this.usedDate;
    	cloneDto.ctdName = this.ctdName;
    	cloneDto.goodsName = this.goodsName;
    	cloneDto.usedOfficeName = this.usedOfficeName;
    	cloneDto.usedOfficeNameDisp = this.usedOfficeNameDisp;
    	cloneDto.goodsGroup = this.goodsGroup;
    	cloneDto.abbreviateGoodsName = this.abbreviateGoodsName;
    	cloneDto.abbreviateCtdName = this.abbreviateCtdName;
    	cloneDto.discountKm = this.discountKm;
    	cloneDto.saleProceedsRemittance = this.saleProceedsRemittance;
    	cloneDto.saleProceedsTransfer = this.saleProceedsTransfer;
    	cloneDto.saleProceedsChange = this.saleProceedsChange;
    	cloneDto.goodsImage = this.goodsImage;
    	cloneDto.roundBanner = this.roundBanner;

		cloneDto.salesGoodsTantouId = this.salesGoodsTantouId;
		cloneDto.salesGoodsTantouName = this.salesGoodsTantouName;
		cloneDto.salesGoodsTantouSex = this.salesGoodsTantouSex;
		cloneDto.medicalIntervalDays = this.medicalIntervalDays;
		cloneDto.treatmentTimeSalesCourseTicketDto = this.treatmentTimeSalesCourseTicketDto;

    	if (this.reservationSpecificEquipmentDtoItems != null) {
    		List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : this.reservationSpecificEquipmentDtoItems) {
    			reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    		}
    		cloneDto.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    	}

		if (this.processRoundDtoItems != null) {
			List<ProcessRoundDto> processRoundDtoList = new ArrayList<ProcessRoundDto>();
			for (ProcessRoundDto processRoundDto : this.processRoundDtoItems) {
				processRoundDtoList.add(processRoundDto.clone());
			}
			cloneDto.setProcessRoundDtoItems(processRoundDtoList);
		}
    	//ビューティーラッシュ add 2020/12/21 start
    	cloneDto.setStaffIncharge(this.staffIncharge);
    	//ビューティーラッシュ add 2020/12/21 end
		return cloneDto;
	}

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
	 * @return goodsImage
	 */
	public String getGoodsImage() {
		return goodsImage;
	}

	/**
	 * @param goodsImage セットする goodsImage
	 */
	public void setGoodsImage(String goodsImage) {
		this.goodsImage = goodsImage;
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
	 * @return usedKbn
	 */
	@Column("used_kbn")
	public String getUsedKbn() {
		return usedKbn;
	}

	/**
	 * @param usedKbn セットする usedKbn
	 */
	public void setUsedKbn(String usedKbn) {
		this.usedKbn = usedKbn;
	}

	/**
	 * @return usedOfficeCd
	 */
	@Column("used_office_cd")
	public Integer getUsedOfficeCd() {
		return usedOfficeCd;
	}

	/**
	 * @param usedOfficeCd セットする usedOfficeCd
	 */
	public void setUsedOfficeCd(Integer usedOfficeCd) {
		this.usedOfficeCd = usedOfficeCd;
	}

	/**
	 * @return usedTermId
	 */
	@Column("used_term_id")
	public String getUsedTermId() {
		return usedTermId;
	}

	/**
	 * @param usedTermId セットする usedTermId
	 */
	public void setUsedTermId(String usedTermId) {
		this.usedTermId = usedTermId;
	}

	/**
	 * @return usedSalesNo
	 */
	@Column("used_sales_no")
	public Integer getUsedSalesNo() {
		return usedSalesNo;
	}

	/**
	 * @param usedSalesNo セットする usedSalesNo
	 */
	public void setUsedSalesNo(Integer usedSalesNo) {
		this.usedSalesNo = usedSalesNo;
	}

	/**
	 * @return usedKaiinNo
	 */
	@Column("used_kaiin_no")
	public String getUsedKaiinNo() {
		return usedKaiinNo;
	}

	/**
	 * @param usedKaiinNo セットする usedKaiinNo
	 */
	public void setUsedKaiinNo(String usedKaiinNo) {
		this.usedKaiinNo = usedKaiinNo;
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
	 * @return reserveOfficeCd
	 */
	@Column("reserve_office_cd")
	public Integer getReserveOfficeCd() {
		return reserveOfficeCd;
	}

	/**
	 * @param reserveOfficeCd セットする reserveOfficeCd
	 */
	public void setReserveOfficeCd(Integer reserveOfficeCd) {
		this.reserveOfficeCd = reserveOfficeCd;
	}

	/**
	 * @return reserveTermId
	 */
	@Column("reserve_term_id")
	public String getReserveTermId() {
		return reserveTermId;
	}

	/**
	 * @param reserveTermId セットする reserveTermId
	 */
	public void setReserveTermId(String reserveTermId) {
		this.reserveTermId = reserveTermId;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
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
	 * @return usedDate
	 */
	@Column("used_date")
	public Timestamp getUsedDate() {
		return usedDate;
	}

	/**
	 * @param usedDate セットする usedDate
	 */
	public void setUsedDate(Timestamp usedDate) {
		this.usedDate = usedDate;
	}

	/**
	 * @return usedOfficeName
	 */
	public String getUsedOfficeName() {
		return usedOfficeName;
	}

	/**
	 * @param usedOfficeName セットする usedOfficeName
	 */
	public void setUsedOfficeName(String usedOfficeName) {
		this.usedOfficeName = usedOfficeName;
	}

	/**
	 * @return usedOfficeNameDisp
	 */
	public String getUsedOfficeNameDisp() {
		return usedOfficeNameDisp;
	}

	/**
	 * @param usedOfficeNameDisp セットする usedOfficeNameDisp
	 */
	public void setUsedOfficeNameDisp(String usedOfficeNameDisp) {
		this.usedOfficeNameDisp = usedOfficeNameDisp;
	}

	/**
	 * @return ctdName
	 */
	public String getCtdName() {
		return ctdName;
	}

	/**
	 * @param ctdName セットする ctdName
	 */
	public void setCtdName(String ctdName) {
		this.ctdName = ctdName;
	}

	/**
	 * @return goodsName
	 */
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
	 * @return goodsGroup
	 */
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
	 * @return goodsGroupName
	 */
	public String getGoodsGroupName() {
		return goodsGroupName;
	}

	/**
	 * @param goodsGroupName セットする goodsGroupName
	 */
	public void setGoodsGroupName(String goodsGroupName) {
		this.goodsGroupName = goodsGroupName;
	}

	/**
	 * @return dspOrder
	 */
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

	/**
	 * @return abbreviateGoodsName
	 */
	public String getAbbreviateGoodsName() {
		return abbreviateGoodsName;
	}

	/**
	 * @param abbreviateGoodsName セットする abbreviateGoodsName
	 */
	public void setAbbreviateGoodsName(String abbreviateGoodsName) {
		this.abbreviateGoodsName = abbreviateGoodsName;
	}

	/**
	 * @return abbreviateCtdName
	 */
	public String getAbbreviateCtdName() {
		return abbreviateCtdName;
	}

	/**
	 * @param abbreviateCtdName セットする abbreviateCtdName
	 */
	public void setAbbreviateCtdName(String abbreviateCtdName) {
		this.abbreviateCtdName = abbreviateCtdName;
	}

	/**
	 * コース名＋回数＋施術名
	 * @return
	 */
	public String getTicketName() {
		if (this.ctdName != null) {

    		return this.goodsName + " " + this.salesRoundNo + "." + this.ctdName;
		} else {

    		return this.goodsName + " " + this.salesRoundNo;
		}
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

	/**
	 * @return medicalIntervalDays
	 */
	public Integer getMedicalIntervalDays() {
		return medicalIntervalDays;
	}

	/**
	 * @param medicalIntervalDays セットする medicalIntervalDays
	 */
	public void setMedicalIntervalDays(Integer medicalIntervalDays) {
		this.medicalIntervalDays = medicalIntervalDays;
	}

	/**
	 * @return usedReceiptNo
	 */
	public String getUsedReceiptNo() {
		return usedReceiptNo;
	}

	/**
	 * @param usedReceiptNo セットする usedReceiptNo
	 */
	public void setUsedReceiptNo(String usedReceiptNo) {
		this.usedReceiptNo = usedReceiptNo;
	}

	/**
	 * @return reservationStartTime
	 */
	public Timestamp getReservationStartTime() {
		return ReservationStartTime;
	}

	/**
	 * @param reservationStartTime セットする reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		ReservationStartTime = reservationStartTime;
	}

	/**
	 * @return reservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getReservationSpecificEquipmentDtoItems() {
		return reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param reservationSpecificEquipmentDtoItems セットする reservationSpecificEquipmentDtoItems
	 */
	public void setReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems) {
		this.reservationSpecificEquipmentDtoItems = reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @return backReservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getBackReservationSpecificEquipmentDtoItems() {
		return backReservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param backReservationSpecificEquipmentDtoItems セットする backReservationSpecificEquipmentDtoItems
	 */
	public void setBackReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> backReservationSpecificEquipmentDtoItems) {
		this.backReservationSpecificEquipmentDtoItems = backReservationSpecificEquipmentDtoItems;
	}

	/**
	 * @return completedFlag
	 */
	public boolean isCompletedFlag() {
		return completedFlag;
	}

	/**
	 * @param completedFlag セットする completedFlag
	 */
	public void setCompletedFlag(boolean completedFlag) {
		this.completedFlag = completedFlag;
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
	 * @return openDate
	 */
	public Date getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate セットする openDate
	 */
	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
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
	 * @return serviceIdx
	 */
	public Integer getServiceIdx() {
		return serviceIdx;
	}

	/**
	 * @param serviceIdx セットする serviceIdx
	 */
	public void setServiceIdx(Integer serviceIdx) {
		this.serviceIdx = serviceIdx;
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
	 * @return changeCompanyCd
	 */
	public Integer getChangeCompanyCd() {
		return changeCompanyCd;
	}
	/**
	 * @param changeCompnyCd セットする changeCompanyCd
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
	 * @return changeSalesDetailsNo
	 */
	public Integer getChangeSalesDetailsNo() {
		return changeSalesDetailsNo;
	}
	/**
	 * @param changeSalesDetailsNo セットする changeSalesDetailsNo
	 */
	public void setChangeSalesDetailsNo(Integer changeSalesDetailsNo) {
		this.changeSalesDetailsNo = changeSalesDetailsNo;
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
	 *
	 * @return changeSalesKbn
	 */
	@Column("change_sales_kbn")
	public String getChangeSalesKbn() {
		return changeSalesKbn;
	}
	/**
	 *
	 * @param changeSalesKbn 設定する changeSalesKbn
	 */
	public void setChangeSalesKbn(String changeSalesKbn) {
		this.changeSalesKbn = changeSalesKbn;
	}

	/**
	 *
	 * @return changeTicketsKbn
	 */
	public String getChangeTicketsKbn() {
		return changeTicketsKbn;
	}
	/**
	 *
	 * @param changeTicketsKbn 設定する changeTicketsKbn
	 */
	public void setChangeTicketsKbn(String changeTicketsKbn) {
		this.changeTicketsKbn = changeTicketsKbn;
	}

	/**
	 * @return returnSaPrice
	 */
	public Integer getReturnSaPrice() {
		return returnSaPrice;
	}
	/**
	 * @param returnSaPrice セットする returnSaPrice
	 */
	public void setReturnSaPrice(Integer returnSaPrice) {
		this.returnSaPrice = returnSaPrice;
	}

	/**
	 *
	 * @return getMinusSalesFlg
	 */
	@Column("minus_sales_flg")
	public boolean getMinusSalesFlg() {
		return minusSalesflg;
	}
	/**
	 *
	 * @param minusSalesflg 設定する minusSalesflg
	 */
	public void setMinusSalesFlg(boolean minusSalesflg) {
		this.minusSalesflg = minusSalesflg;
	}

	/**
	 * @return minusPrice
	 */
	public Integer getMinusPrice() {
		return minusPrice;
	}
	/**
	 * @param minusPrice セットする minusPrice
	 */
	public void setMinusPrice(Integer minusPrice) {
		this.minusPrice = minusPrice;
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
	 *
	 * @return getCancelFlg
	 */
	@Column("cancel_flg")
	public boolean getCancelFlg() {
		return cancelFlg;
	}
	/**
	 *
	 * @param cancelFlg 設定する cancelFlg
	 */
	public void setCancelFlg(boolean cancelFlg) {
		this.cancelFlg = cancelFlg;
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
	 * @return salesTicketsKbn
	 */
	@Column("sales_tickets_kbn")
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
	 * @return recKbn
	 */
	public Integer getRecKbn() {
		return recKbn;
	}

	/**
	 * @param recKbn セットする recKbn
	 */
	public void setRecKbn(Integer recKbn) {
		this.recKbn = recKbn;
	}

	/**
	 * @return ticketsItems
	 */
	public List<SalesCourseTicketsDetailsDto> getTicketsItems() {
		return ticketsItems;
	}

	/**
	 * @param ticketsItems セットする ticketsItems
	 */
	public void setTicketsItems(
			List<SalesCourseTicketsDetailsDto> ticketsItems) {
		this.ticketsItems = ticketsItems;
	}

	/**
	 * @return limitDate
	 */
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
	 * @return servicesRemainder
	 */
	public Integer getServicesRemainder() {
		return servicesRemainder;
	}

	/**
	 * @param servicesRemainder セットする servicesRemainder
	 */
	public void setServicesRemainder(Integer servicesRemainder) {
		this.servicesRemainder = servicesRemainder;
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
	 * @return usedKbnBackup
	 */
	public String getUsedKbnBackup() {
		return usedKbnBackup;
	}

	/**
	 * @param usedKbnBackup セットする usedKbnBackup
	 */
	public void setUsedKbnBackup(String usedKbnBackup) {
		this.usedKbnBackup = usedKbnBackup;
	}

	/**
	 * @return usedDateBackup
	 */
	public Timestamp getUsedDateBackup() {
		return usedDateBackup;
	}

	/**
	 * @param usedDateBackup セットする usedDateBackup
	 */
	public void setUsedDateBackup(Timestamp usedDateBackup) {
		this.usedDateBackup = usedDateBackup;
	}

	/**
	 * @return roundBanner
	 */
	@Column("round_banner")
	public String getRoundBanner() {
		return roundBanner;
	}

	/**
	 * @param roundBanner セットする roundBanner
	 */
	public void setRoundBanner(String roundBanner) {
		this.roundBanner = roundBanner;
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

	/**
	 * @return salesGoodsTantouSex
	 */
	public String getSalesGoodsTantouSex() {
		return salesGoodsTantouSex;
	}

	/**
	 * @param salesGoodsTantouSex セットする salesGoodsTantouSex
	 */
	public void setSalesGoodsTantouSex(String salesGoodsTantouSex) {
		this.salesGoodsTantouSex = salesGoodsTantouSex;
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

	//ビューティーラッシュ add 2020/12/21 start
	/**
	 * get main staff
	 * @return
	 */
	public String getStaffIncharge() {
		return staffIncharge;
	}

	/**
	 * set main staff
	 * @param staffIncharge
	 */
	public void setStaffIncharge(String staffIncharge) {
		this.staffIncharge = staffIncharge;
	}
	//ビューティーラッシュ add 2020/12/21 end

	/**
	 * @return processRoundDtoItems
	 */
	public List<ProcessRoundDto> getProcessRoundDtoItems() {
		return processRoundDtoItems;
	}

	/**
	 * @param processRoundDtoItems セットする processRoundDtoItems
	 */
	public void setProcessRoundDtoItems(List<ProcessRoundDto> processRoundDtoItems) {
		this.processRoundDtoItems = processRoundDtoItems;
	}

	/**
	 * @return the treatmentTimeSalesCourseTicketDto
	 */
	public TreatmentTimeSalesCourseTicketDto getTreatmentTimeSalesCourseTicketDto() {
		return treatmentTimeSalesCourseTicketDto;
	}

	/**
	 * @param treatmentTimeSalesCourseTicketDto the treatmentTimeSalesCourseTicketDto to set
	 */
	public void setTreatmentTimeSalesCourseTicketDto(TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto) {
		this.treatmentTimeSalesCourseTicketDto = treatmentTimeSalesCourseTicketDto;
	}

	/**
	 *
	 * @return dispTreatmentTime
	 */
	public String getDispTreatmentTime() {
		return dispTreatmentTime;
	}

	/**
	 * dispTreatmentTime セットする dispTreatmentTime
	 * @param dispTreatmentTime
	 */
	public void setDispTreatmentTime(String dispTreatmentTime) {
		this.dispTreatmentTime = dispTreatmentTime;
	}

	/**
	 * @return existsProcessTantouFlg
	 */
	public boolean isExistsProcessTantouFlg() {
		return existsProcessTantouFlg;
	}

	/**
	 * @param existsProcessTantouFlg セットする existsProcessTantouFlg
	 */
	public void setExistsProcessTantouFlg(boolean existsProcessTantouFlg) {
		this.existsProcessTantouFlg = existsProcessTantouFlg;
	}

	/**
	 * @return adjustmentTime
	 */
	public Integer getAdjustmentTime() {
		return adjustmentTime;
	}

	/**
	 * @param adjustmentTime セットする adjustmentTime
	 */
	public void setAdjustmentTime(Integer adjustmentTime) {
		this.adjustmentTime = adjustmentTime;
	}

	/**
	 * @return workingHours
	 */
	public Timestamp getWorkingHours() {
		return workingHours;
	}

	/**
	 * @param workingHours セットする workingHours
	 */
	public void setWorkingHours(Timestamp workingHours) {
		this.workingHours = workingHours;
	}
}