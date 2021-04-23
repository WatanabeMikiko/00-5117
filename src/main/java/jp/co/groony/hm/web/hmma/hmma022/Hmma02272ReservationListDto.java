package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Hmma02272予約一覧集計Dto
 * AMサロン様カスタマイズ
 * @author shirokawa
 */
public class Hmma02272ReservationListDto  implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5880150540091386154L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 予約コード
	 */
	private Long reservationCd;

	/**
	 * 予約年月日
	 */
	private Timestamp reservationDate;

	/**
	 * 会計済みフラグ（済:true、false:未）
	 */
	private boolean completedFlag;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 誕生日
	 */
	private Date kyaBirthday;

	/**
	 * 商品名
	 */
	private String gdsGoodsName;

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
	 * 売掛金支払[現金]
	 */
	private Integer receivableCash;

	/**
	 * 売掛金支払[クレジット]
	 */
	private Integer receivableCredit;

	/**
	 * 売掛金支払[金券]
	 */
	private Integer receivableTicket;

	/**
	 * 完済フラグ
	 */
	private boolean receivableCompletedFlg;

	/**
	 * 返金金額
	 */
	private Integer returnPrice;

	/**
	 * 表示用予約ID
	 */
	private String reservationIdDisp;

	/**
	 * 表示用年齢
	 */
	private String kyaAgeDisp;

	/**
	 * 表示用入金金額
	 */
	private Integer depositDisp;

	/**
	 * 表示用来店
	 */
	private String visitDisp;

	/**
	 * 表示用支払い状況
	 */
	private String paymentStatusDisp;

	/**
	 * 表示用支払い種別
	 */
	private String paymentTypeDisp;

	/**
	 * @return companyCd
	 */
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
	 * @return reservationCd
	 */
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
	 * @return reservationDate
	 */
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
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
	 * @return kyaBirthday
	 */
	public Date getKyaBirthday() {
		return kyaBirthday;
	}

	/**
	 * @param kyaBirthday セットする kyaBirthday
	 */
	public void setKyaBirthday(Date kyaBirthday) {
		this.kyaBirthday = kyaBirthday;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName セットする gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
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
	 * @return receivableCash
	 */
	public Integer getReceivableCash() {
		return receivableCash;
	}

	/**
	 * @param receivableCash セットする receivableCash
	 */
	public void setReceivableCash(Integer receivableCash) {
		this.receivableCash = receivableCash;
	}

	/**
	 * @return receivableCredit
	 */
	public Integer getReceivableCredit() {
		return receivableCredit;
	}

	/**
	 * @param receivableCredit セットする receivableCredit
	 */
	public void setReceivableCredit(Integer receivableCredit) {
		this.receivableCredit = receivableCredit;
	}

	/**
	 * @return receivableTicket
	 */
	public Integer getReceivableTicket() {
		return receivableTicket;
	}

	/**
	 * @param receivableTicket セットする receivableTicket
	 */
	public void setReceivableTicket(Integer receivableTicket) {
		this.receivableTicket = receivableTicket;
	}

	/**
	 * @return receivableCompletedFlg
	 */
	public boolean isReceivableCompletedFlg() {
		return receivableCompletedFlg;
	}

	/**
	 * @param receivableCompletedFlg セットする receivableCompletedFlg
	 */
	public void setReceivableCompletedFlg(boolean receivableCompletedFlg) {
		this.receivableCompletedFlg = receivableCompletedFlg;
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
	 * @return reservationIdDisp
	 */
	public String getReservationIdDisp() {
		return reservationIdDisp;
	}

	/**
	 * @param reservationIdDisp セットする reservationIdDisp
	 */
	public void setReservationIdDisp(String reservationIdDisp) {
		this.reservationIdDisp = reservationIdDisp;
	}

	/**
	 * @return kyaAgeDisp
	 */
	public String getKyaAgeDisp() {
		return kyaAgeDisp;
	}

	/**
	 * @param kyaAgeDisp セットする kyaAgeDisp
	 */
	public void setKyaAgeDisp(String kyaAgeDisp) {
		this.kyaAgeDisp = kyaAgeDisp;
	}

	/**
	 * @return depositDisp
	 */
	public Integer getDepositDisp() {
		return depositDisp;
	}

	/**
	 * @param depositDisp セットする depositDisp
	 */
	public void setDepositDisp(Integer depositDisp) {
		this.depositDisp = depositDisp;
	}

	/**
	 * @return visitDisp
	 */
	public String getVisitDisp() {
		return visitDisp;
	}

	/**
	 * @param visitDisp セットする visitDisp
	 */
	public void setVisitDisp(String visitDisp) {
		this.visitDisp = visitDisp;
	}

	/**
	 * @return paymentStatusDisp
	 */
	public String getPaymentStatusDisp() {
		return paymentStatusDisp;
	}

	/**
	 * @param paymentStatusDisp セットする paymentStatusDisp
	 */
	public void setPaymentStatusDisp(String paymentStatusDisp) {
		this.paymentStatusDisp = paymentStatusDisp;
	}

	/**
	 * @return paymentTypeDisp
	 */
	public String getPaymentTypeDisp() {
		return paymentTypeDisp;
	}

	/**
	 * @param paymentTypeDisp セットする paymentTypeDisp
	 */
	public void setPaymentTypeDisp(String paymentTypeDisp) {
		this.paymentTypeDisp = paymentTypeDisp;
	}

	/**
	 * @return serialversionuid
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
