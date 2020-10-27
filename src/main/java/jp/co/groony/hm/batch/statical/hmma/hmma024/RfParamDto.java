/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma024;

/**
 * @author h.ikemoto
 *
 */
public class RfParamDto {

	/**
	 * RF区分
	 */
	private String rfKbn;

	/**
	 * 購入回数from
	 */
	private Integer countFrom;

	/**
	 * 購入回数to
	 */
	private Integer countTo;

	/**
	 * 最終購入日from
	 */
	private Integer dayFrom;

	/**
	 * 最終購入日to
	 */
	private Integer dayTo;

	/**
	 * @return rfKbn
	 */
	public String getRfKbn() {
		return rfKbn;
	}

	/**
	 * @param rfKbn セットする rfKbn
	 */
	public void setRfKbn(String rfKbn) {
		this.rfKbn = rfKbn;
	}

	/**
	 * @return countFrom
	 */
	public Integer getCountFrom() {
		return countFrom;
	}

	/**
	 * @param countFrom セットする countFrom
	 */
	public void setCountFrom(Integer countFrom) {
		this.countFrom = countFrom;
	}

	/**
	 * @return countTo
	 */
	public Integer getCountTo() {
		return countTo;
	}

	/**
	 * @param countTo セットする countTo
	 */
	public void setCountTo(Integer countTo) {
		this.countTo = countTo;
	}

	/**
	 * @return dayFrom
	 */
	public Integer getDayFrom() {
		return dayFrom;
	}

	/**
	 * @param dayFrom セットする dayFrom
	 */
	public void setDayFrom(Integer dayFrom) {
		this.dayFrom = dayFrom;
	}

	/**
	 * @return dayTo
	 */
	public Integer getDayTo() {
		return dayTo;
	}

	/**
	 * @param dayTo セットする dayTo
	 */
	public void setDayTo(Integer dayTo) {
		this.dayTo = dayTo;
	}


}
