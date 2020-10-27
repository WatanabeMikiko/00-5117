/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;

import jp.co.groony.hm.dto.GoodsDto;


/**
 * 商品 拡張DTO
 * @author shirokawa
 *
 */
public class GoodsExpDto extends GoodsDto implements Serializable  {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 839594541185218668L;

	/**
	 * 消費者種別
	 */
	private String geConsumerKbn;

	/**
	 * 売上
	 */
	private Integer geSalTotal;

	// 2018/7/19 追加
	/**
	 * 売上数量
	 */
	private Integer geSalAmountTotal;
	
	/**
	 * @return geConsumerKbn
	 */
	public String getGeConsumerKbn() {
		return geConsumerKbn;
	}

	/**
	 * @param geConsumerKbn 設定する geConsumerKbn
	 */
	public void setGeConsumerKbn(String geConsumerKbn) {
		this.geConsumerKbn = geConsumerKbn;
	}

	/**
	 * @return geSalTotal
	 */
	public Integer getGeSalTotal() {
		return geSalTotal;
	}

	/**
	 * @param geSalTotal 設定する geSalTotal
	 */
	public void setGeSalTotal(Integer geSalTotal) {
		this.geSalTotal = geSalTotal;
	}

	// 2018/7/19 追加
	/**
	 * @return geSalAmountTotal
	 */
	public Integer getGeSalAmountTotal() {
		return geSalAmountTotal;
	}

	// 2018/7/19 追加
	/**
	 * @param geSalAmountTotal 設定する geSalAmountTotal
	 */
	public void setGeSalAmountTotal(Integer geSalAmountTotal) {
		this.geSalAmountTotal = geSalAmountTotal;
	}

}