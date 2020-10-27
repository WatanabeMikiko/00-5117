/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.Serializable;



/**
 * 購入履歴DTO
 * @author matuda
 *
 */
public class MonthlyKounyuCatDto implements Serializable {
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5619651208173790806L;
	/**
	 * 項目名
	 */
	private String koumoku;
	/**
	 * 契約中のアプリケーション
	 */
	private String keiyakutyu;
	/**
	 * 当月追加
	 */
	private String tuika;
	/**
	 * 当月解約
	 */
	private String kaiyaku;
	/**
	 * 契約中課金フラグ
	 */
	private boolean keiyakutyuPrFlg;
	/**
	 * 追加課金フラグ
	 */
	private boolean tuikaPrFlg;
	/**
	 * 追加オプションマイナスフラグ
	 */
	private boolean tuikaPrDwnFlg;
	/**
	 * 解約課金フラグ
	 */
	private boolean kaiyakuPrFlg;
	
	public boolean isKeiyakutyuPrFlg() {
		return keiyakutyuPrFlg;
	}
	public void setKeiyakutyuPrFlg(boolean keiyakutyuPrFlg) {
		this.keiyakutyuPrFlg = keiyakutyuPrFlg;
	}
	public boolean isTuikaPrFlg() {
		return tuikaPrFlg;
	}
	public void setTuikaPrFlg(boolean tuikaPrFlg) {
		this.tuikaPrFlg = tuikaPrFlg;
	}
	public String getKaiyaku() {
		return kaiyaku;
	}
	public void setKaiyaku(String kaiyaku) {
		this.kaiyaku = kaiyaku;
	}
	public String getKeiyakutyu() {
		return keiyakutyu;
	}
	public void setKeiyakutyu(String keiyakutyu) {
		this.keiyakutyu = keiyakutyu;
	}
	public String getKoumoku() {
		return koumoku;
	}
	public void setKoumoku(String koumoku) {
		this.koumoku = koumoku;
	}
	public String getTuika() {
		return tuika;
	}
	public void setTuika(String tuika) {
		this.tuika = tuika;
	}
	public boolean isTuikaPrDwnFlg() {
		return tuikaPrDwnFlg;
	}
	public void setTuikaPrDwnFlg(boolean tuikaPrDwnFlg) {
		this.tuikaPrDwnFlg = tuikaPrDwnFlg;
	}
	public boolean isKaiyakuPrFlg() {
		return kaiyakuPrFlg;
	}
	public void setKaiyakuPrFlg(boolean kaiyakuPrFlg) {
		this.kaiyakuPrFlg = kaiyakuPrFlg;
	}
	

}