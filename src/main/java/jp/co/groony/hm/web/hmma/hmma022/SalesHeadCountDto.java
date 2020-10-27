/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * 入客数データ情報DTO
 * (時間帯別合計、最大)
 * @author shirokawa
 *
 */
public class SalesHeadCountDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8711934471114929379L;

	/**
	 * 時間帯
	 */
	private String timely;
	
	/**
	 * 	曜日コード
	 */
	private String weekCd;
	
	/**
	 * 入客数合計
	 */
	private Integer headCntSum;
	
	/**
	 * 入客数最大
	 */
	private Integer headCntMax;
	
	
	public Integer getHeadCntMax() {
		return headCntMax;
	}

	public void setHeadCntMax(Integer headCntMax) {
		this.headCntMax = headCntMax;
	}

	public Integer getHeadCntSum() {
		return headCntSum;
	}

	public void setHeadCntSum(Integer headCntSum) {
		this.headCntSum = headCntSum;
	}

	public String getTimely() {
		return timely;
	}

	public void setTimely(String timely) {
		this.timely = timely;
	}

	public String getWeekCd() {
		return weekCd;
	}

	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}
	
}
