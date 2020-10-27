
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * @author shimajiri
 *
 */
public class RekomentDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3642108317866055648L;

	/**
	 * 
	 */
	private Integer sadAmount;

	/**
	 * 
	 */
	private String sadGoodsId;

	/**
	 * 
	 */
	private String gdsGoodsName;
	
	/**
	 * 
	 */
	private String gdsGoodsNameDsp;

	/**
	 * @return gdsGoodsNameDsp
	 */
	public String getGdsGoodsNameDsp() {
		return gdsGoodsNameDsp;
	}

	/**
	 * @param gdsGoodsNameDsp 設定する gdsGoodsNameDsp
	 */
	public void setGdsGoodsNameDsp(String gdsGoodsNameDsp) {
		this.gdsGoodsNameDsp = gdsGoodsNameDsp;
	}

	/**
	 * @return sad_amount
	 */
	public Integer getSadAmount() {
		return sadAmount;
	}

	/**
	 * @param sad_amount 設定する sad_amount
	 */
	public void setSad_amount(Integer sadAmount) {
		this.sadAmount = sadAmount;
	}

	/**
	 * @return sadGoodsId
	 */
	public String getSadGoodsId() {
		return sadGoodsId;
	}

	/**
	 * @param sad_goods_id 設定する sad_goods_id
	 */
	public void setSadGoodsId(String sadGoodsId) {
		this.sadGoodsId = sadGoodsId;
	}

	/**
	 * @return gdsGoodsName
	 */
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	/**
	 * @param gdsGoodsName 設定する gdsGoodsName
	 */
	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}

}
