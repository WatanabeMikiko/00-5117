
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;

/**
 * @author shirokawa
 * 消費者種別別　発行クーポン使用回数　 DTO
 */
public class CouponCountDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5644704728224865805L;

	/**
	 * 消費者種別
	 */
	private String consumerKbn;
	
	/**
	 * クーポン使用回数
	 */
	private Integer couponCount;
	

	public String getConsumerKbn() {
		return consumerKbn;
	}

	public void setConsumerKbn(String consumerKbn) {
		this.consumerKbn = consumerKbn;
	}

	public Integer getCouponCount() {
		return couponCount;
	}

	public void setCouponCount(Integer couponCount) {
		this.couponCount = couponCount;
	}


	
}
