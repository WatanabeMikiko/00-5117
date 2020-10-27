/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * 売上明細テーブル拡張DTO
 * @author matuda
 * 
 */
public class SalesDetailsExpDto extends SalesDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1257877312159660619L;
	
	/**
	 * 売上時商品価格セール適用後
	 */
	private Integer salDataPrice;
	/**
	 * 売上明細売上小計(売上時商品価格セール適用後×数量)
	 */
	private Integer salDataSubtotal;
	

	/*----------------------------------------------*/
	/* 表示制限										*/
	/*----------------------------------------------*/
	
	/**
	 * 文字数カット商品名
	 */
	private String sadCutGoodsNameDsp;

	/**
	 * @return sadCutGoodsNameDsp
	 */
	public String getSadCutGoodsNameDsp() {
		return sadCutGoodsNameDsp;
	}

	/**
	 * @param sadCutGoodsNameDsp 設定する sadCutGoodsNameDsp
	 */
	public void setSadCutGoodsNameDsp(String sadCutGoodsNameDsp) {
		this.sadCutGoodsNameDsp = sadCutGoodsNameDsp;
	}

	/**
	 * @return salDataSubtotal
	 */
	public Integer getSalDataSubtotal() {
		return salDataSubtotal;
	}

	/**
	 * @param salDataSubtotal 設定する salDataSubtotal
	 */
	public void setSalDataSubtotal(Integer salDataSubtotal) {
		this.salDataSubtotal = salDataSubtotal;
	}

	/**
	 * @return salDataPrice
	 */
	public Integer getSalDataPrice() {
		return salDataPrice;
	}

	/**
	 * @param salDataPrice 設定する salDataPrice
	 */
	public void setSalDataPrice(Integer salDataPrice) {
		this.salDataPrice = salDataPrice;
	}
	
	


}
