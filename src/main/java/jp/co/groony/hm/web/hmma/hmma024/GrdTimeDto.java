/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.Serializable;


/**
 * 開始時刻・終了時刻
 * @author kakuta
 *
 */
public class GrdTimeDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2771045114848537242L;
	/**
	 * 開始時刻(時)
	 */
	private String insStartHour;
	/**
	 * 開始時刻(分)
	 */
	private String insStartMinute;
	/**
	 * 終了時刻(時)
	 */
	private String insEndHour;
	/**
	 * 終了時刻(分)
	 */
	private String insEndMinute;
	/**
	 * @param insStartHour セットする insStartHour
	 */
	public void setInsStartHour(String insStartHour) {
		this.insStartHour = insStartHour;
	}
	/**
	 * @return insStartHour
	 */
	public String getInsStartHour() {
		return insStartHour;
	}
	/**
	 * @param insStartMinute セットする insStartMinute
	 */
	public void setInsStartMinute(String insStartMinute) {
		this.insStartMinute = insStartMinute;
	}
	/**
	 * @return insStartMinute
	 */
	public String getInsStartMinute() {
		return insStartMinute;
	}
	/**
	 * @param insEndHour セットする insEndHour
	 */
	public void setInsEndHour(String insEndHour) {
		this.insEndHour = insEndHour;
	}
	/**
	 * @return insEndHour
	 */
	public String getInsEndHour() {
		return insEndHour;
	}
	/**
	 * @param insEndMinute セットする insEndMinute
	 */
	public void setInsEndMinute(String insEndMinute) {
		this.insEndMinute = insEndMinute;
	}
	/**
	 * @return insEndMinute
	 */
	public String getInsEndMinute() {
		return insEndMinute;
	}
}
