/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;


/**
 * 比較表DTO
 * @author T.Ohuchi
 */
public class HikakuJissekiSubDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -4065139569377898160L;

	/**
	 * ２列目（販売数）
	 */
	private Long salCnt2;

	/**
	 * ２列目（売上合計）
	 */
	private Long salTotal2;


	public Long getSalCnt2() {
		return salCnt2;
	}

	public void setSalCnt2(Long salCnt2) {
		this.salCnt2 = salCnt2;
	}


	public Long getSalTotal2() {
		return salTotal2;
	}

	public void setSalTotal2(Long salTotal2) {
		this.salTotal2 = salTotal2;
	}


}
