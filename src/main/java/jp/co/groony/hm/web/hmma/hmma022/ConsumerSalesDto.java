
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;

/**
 * @author shirokawa
 * 消費者種別別売上DTO
 */
public class ConsumerSalesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7520156254786339468L;

	/**
	 * 消費者種別
	 */
	private String salConsumerKbn;
	
	/**
	 * 人数
	 */
	private Integer csCount;
	
	/**
	 * 売上合計
	 */
	private Integer csTotal;
	
	
	
	public Integer getCsCount() {
		return csCount;
	}

	public void setCsCount(Integer csCount) {
		this.csCount = csCount;
	}

	public Integer getCsTotal() {
		return csTotal;
	}

	public void setCsTotal(Integer csTotal) {
		this.csTotal = csTotal;
	}

	public String getSalConsumerKbn() {
		return salConsumerKbn;
	}

	public void setSalConsumerKbn(String salConsumerKbn) {
		this.salConsumerKbn = salConsumerKbn;
	}
	
}
