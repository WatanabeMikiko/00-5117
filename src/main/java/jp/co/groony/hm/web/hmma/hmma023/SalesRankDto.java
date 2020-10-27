/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.io.Serializable;
import java.math.BigDecimal;


/**
 * @author shimajiri
 *
 */
public class SalesRankDto  implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -464311882296202205L;

	/**
	 * 
	 */
	private BigDecimal salesDwn;
	
	/**
	 * 
	 */
	private String salesDwnText;
	
	/**
	 * 
	 */
	private BigDecimal salesUp;
	
	/**
	 * 
	 */
	private String salesUpText;

	/**
	 * 
	 */
	private String openTime;
	
	/**
	 * @return time
	 */
	public String getOpenTime() {
		return openTime;
	}

	/**
	 * @param time 設定する time
	 */
	public void setOpenTime(String hTime) {
		this.openTime = hTime;
	}

	/**
	 * @return salesDwn
	 */
	public BigDecimal getSalesDwn() {
		return salesDwn;
	}

	/**
	 * @param salesDwn 設定する salesDwn
	 */
	public void setSalesDwn(BigDecimal salesDwn) {
		this.salesDwn = salesDwn;
	}

	/**
	 * @return salesUp
	 */
	public BigDecimal getSalesUp() {
		return salesUp;
	}

	/**
	 * @param salesUp 設定する salesUp
	 */
	public void setSalesUp(BigDecimal salesUp) {
		this.salesUp = salesUp;
	}

	public String getSalesDwnText() {
		return salesDwnText;
	}

	public void setSalesDwnText(String salesDwnText) {
		this.salesDwnText = salesDwnText;
	}

	public String getSalesUpText() {
		return salesUpText;
	}

	public void setSalesUpText(String salesUpText) {
		this.salesUpText = salesUpText;
	}
}
