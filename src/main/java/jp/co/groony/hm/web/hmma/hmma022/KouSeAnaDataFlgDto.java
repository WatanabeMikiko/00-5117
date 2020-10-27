/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;



/**
 * @author shimajiri
 *
 */

public class KouSeAnaDataFlgDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3739117520976189457L;

	/**
	 * 
	 */
	private String kaiinNo;
	
	/**
	 * 
	 */
	private boolean countFlg;

	/**
	 * @return countFlg
	 */
	public boolean isCountFlg() {
		return countFlg;
	}

	/**
	 * @param countFlg 設定する countFlg
	 */
	public void setCountFlg(boolean countFlg) {
		this.countFlg = countFlg;
	}

	/**
	 * @return kaiinNo
	 */
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo 設定する kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}
			
}
