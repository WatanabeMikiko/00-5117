package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * チケット購入時の支払金種の情報を保持するDTO
 * @author t.kitagawa
 */
public class TicketPaymentDetailsDto implements Serializable, Comparable<TicketPaymentDetailsDto> {

	/** 支払金種の列挙体 */
	public enum PaymentType {
		  CASH    // 現金
		, CREDIT  // クレジット
		, TICKET  // 商品券
		, CHARGE  // チャージチケット
		, POINT   // ポイント
		// **** 2018/6/29 追加 **** (start)
		, REMITTANCE	// 送金
		, TRANSFER		// 振込
		, CHANGE		// 振替
		// **** 2018/6/29 追加 **** (end)
	}

	/** 支払金種 */
	private PaymentType paymentType;
	/** カード種類コード */
	private Integer cardTypeCd;
	/** カード名 */
	private String cardName;
	/** カード表示順序 */
	private Integer cardDispOrder;
	/** 支払金額 */
	private Integer payment;

	/**
	 * @return paymentType
	 */
	public PaymentType getPaymentType() {
		return paymentType;
	}

	/**
	 * @param paymentType セットする paymentType
	 */
	public void setPaymentType(PaymentType paymentType) {
		this.paymentType = paymentType;
	}

	/**
	 * @return cardTypeCd
	 */
	public Integer getCardTypeCd() {
		return cardTypeCd;
	}

	/**
	 * @param cardTypeCd セットする cardTypeCd
	 */
	public void setCardTypeCd(Integer cardTypeCd) {
		this.cardTypeCd = cardTypeCd;
	}

	/**
	 * @return cardName
	 */
	public String getCardName() {
		return cardName;
	}

	/**
	 * @param cardName セットする cardName
	 */
	public void setCardName(String cardName) {
		this.cardName = cardName;
	}

	/**
	 * @return cardDispOrder
	 */
	public Integer getCardDispOrder() {
		return cardDispOrder;
	}

	/**
	 * @param cardDispOrder セットする cardDispOrder
	 */
	public void setCardDispOrder(Integer cardDispOrder) {
		this.cardDispOrder = cardDispOrder;
	}

	/**
	 * @return payment
	 */
	public Integer getPayment() {
		return payment;
	}

	/**
	 * @param payment セットする payment
	 */
	public void setPayment(Integer payment) {
		this.payment = payment;
	}

	/**
	 * 支払金種の名称を取得
	 * @return
	 */
	public String getPaymentName() {
		String result = null;
		switch (this.paymentType) {
			case CASH   : result = "現金"; break;
			case CREDIT : result = cardName; break;
			case TICKET : result = "商品券"; break;
			case CHARGE : result = "チャージ"; break;
			case POINT  : result = "ポイント"; break;
			// **** 2018/6/29 追加 **** (start)
			case REMITTANCE : result = "送金"; break;
			case TRANSFER   : result = "振込"; break;
			case CHANGE     : result = "振替"; break;
			// **** 2018/6/29 追加 **** (end)
			default     : break;
		}
		return result;
	}

	public void setPaymentName(String paymentName) {return;}

	public int compareTo(TicketPaymentDetailsDto o) {
		if (!this.paymentType.equals(o.paymentType)) return this.paymentType.compareTo(o.paymentType);
		if (this.cardDispOrder != null && o.cardDispOrder != null && !this.cardDispOrder.equals(o.cardDispOrder)) return this.cardDispOrder.compareTo(o.cardDispOrder);
		if (this.cardTypeCd != null && o.cardTypeCd != null && !this.cardTypeCd.equals(o.cardTypeCd)) return this.cardTypeCd.compareTo(o.cardTypeCd);
		return 0;
	}
}
