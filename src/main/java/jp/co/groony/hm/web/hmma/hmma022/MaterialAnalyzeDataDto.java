/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;


/**
 * 分析データ情報DTO
 * (一人当たり単価・一人当たり注文商品数)
 * @author shimajiri
 *
 */
public class MaterialAnalyzeDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -5677800158517739589L;

	/**
	 * 売上日時
	 */
	private String month;
	
	/**
	 * 原材料使用量
	 * 02205
	 */
	private BigDecimal sumMaterialAmount;
	
	/**
	 * 商品名
	 */
	private String goodsName;

	/**
	 * @return goodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}


	/**
	 * @param goodsName 設定する goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}


	/**
	 * @return month
	 */
	public String getMonth() {
		return month;
	}


	/**
	 * @param month 設定する month
	 */
	public void setMonth(String month) {
		this.month = month;
	}


	/**
	 * @return sumMaterialAmount
	 */
	public BigDecimal getSumMaterialAmount() {
		return sumMaterialAmount;
	}


	/**
	 * @param sumMaterialAmount 設定する sumMaterialAmount
	 */
	public void setSumMaterialAmount(BigDecimal sumMaterialAmount) {
		this.sumMaterialAmount = sumMaterialAmount;
	}

}
