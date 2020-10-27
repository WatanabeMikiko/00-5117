/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;


/**
 * @author shimajiri
 *
 */
public class MaterialAnalyzeDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -949959296756275281L;

	/**
	 * 
	 */
	private String materialCd;
	
	/**
	 * 
	 */
	private String goodsId;
	/**
	 * 
	 */
	private String goodsName;
	
	/**
	 * 
	 */
	private BigDecimal materialAmount;

	/**
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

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
	 * @return materialAmount
	 */
	public BigDecimal getMaterialAmount() {
		return materialAmount;
	}

	/**
	 * @param materialAmount 設定する materialAmount
	 */
	public void setMaterialAmount(BigDecimal materialAmount) {
		this.materialAmount = materialAmount;
	}

	/**
	 * @return materialCd
	 */
	public String getMaterialCd() {
		return materialCd;
	}

	/**
	 * @param materialCd 設定する materialCd
	 */
	public void setMaterialCd(String materialCd) {
		this.materialCd = materialCd;
	}

	

}
