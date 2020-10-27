/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * @author shimajiri
 *
 */
public class MonthReceivedDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6594310040538542627L;

	/**
	 * 
	 */
	private String monthly;
	
	/**
	 * 
	 */
	private Integer monthReceived;

	/**
	 * @return monthly
	 */
	public String getMonthly() {
		return monthly;
	}

	/**
	 * @param monthly 設定する monthly
	 */
	public void setMonthly(String monthly) {
		this.monthly = monthly;
	}

	/**
	 * @return monthReceived
	 */
	public Integer getMonthReceived() {
		return monthReceived;
	}

	/**
	 * @param monthReceived 設定する monthReceived
	 */
	public void setMonthReceived(Integer monthReceived) {
		this.monthReceived = monthReceived;
	}
	
	
}
