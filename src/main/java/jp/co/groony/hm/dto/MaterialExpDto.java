/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * 原材料TBL　拡張DTO
 * @author T.Anzawa
 *
 */
public class MaterialExpDto extends MaterialDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3492257437941198458L;
	
	/**
	 * 指定商品がこの原材料を使用しているかフラグ
	 */
	private boolean goodsUseFlg;

	
	/**
	 * クローン
	 * @return
	 */
	public MaterialExpDto clone(){
		
		MaterialExpDto retDto = new MaterialExpDto();
		
		retDto.setCompanyCd(this.getCompanyCd());
		retDto.setMatMaterialCd(this.getMatMaterialCd());
		retDto.setMatMaterialGroup(this.getMatMaterialGroup());
		retDto.setMatMaterialName(this.getMatMaterialName());
		retDto.setMatDispOrder(this.getMatDispOrder());
		retDto.setRegUser(this.getRegUser());
		retDto.setRegDate(this.getRegDate());
		retDto.setUpdUser(this.getUpdUser());
		retDto.setTimestamp(this.getTimestamp());
		retDto.setMatMaterialGroupName(this.getMatMaterialGroupName());
		
		retDto.goodsUseFlg = this.goodsUseFlg;
		
		return retDto;
	}
	
	public boolean isGoodsUseFlg() {
		return goodsUseFlg;
	}

	public void setGoodsUseFlg(boolean goodsUseFlg) {
		this.goodsUseFlg = goodsUseFlg;
	}
	
}
