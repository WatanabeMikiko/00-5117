/**
 *
 */
package jp.co.groony.hm.dto;

/**
 * クレジットカード消込テーブル(エクスポート用)
 *
 * @author m.sano
 *
 */
public class CardReconciliationForExportDto extends CardReconciliationDto {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2923674332461439935L;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * カード会社名
	 */
	private String cardName;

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

}
