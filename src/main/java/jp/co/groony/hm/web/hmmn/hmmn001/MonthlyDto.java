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
public class MonthlyDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5377127176847420236L;

	/**
	 * 表示月
	 */
	private String dispMonth;

	/**
	 * 担当名
	 */
	private String taName;

	/**
	 * 合計金額
	 */
	private Integer goukeiPrice;

	public Integer getGoukeiPrice() {
		return goukeiPrice;
	}

	public void setGoukeiPrice(Integer goukeiPrice) {
		this.goukeiPrice = goukeiPrice;
	}

	public String getDispMonth() {
		return dispMonth;
	}

	public void setDispMonth(String month) {
		this.dispMonth = month;
	}

	public String getTaName() {
		return taName;
	}

	public void setTaName(String taName) {
		this.taName = taName;
	}


}