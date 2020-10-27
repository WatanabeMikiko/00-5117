/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 原材料グループ（会社汎用マスタ） 拡張DTO
 * @author T.Anzawa
 *
 */
public class ChmMaterialGroupExpDto extends CHanyouMastDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8022876038590262398L;
	/**
	 * 原材料リスト
	 */
	private List<MaterialExpDto> materialItems;



	/**
	 * クローン
	 */
	public ChmMaterialGroupExpDto clone() {

		ChmMaterialGroupExpDto retCmgDto = new ChmMaterialGroupExpDto();

		retCmgDto.setCompanyCd(this.getCompanyCd());
		retCmgDto.setHanyouCd(this.getHanyouCd());
		retCmgDto.setItemCd(this.getItemCd());
		retCmgDto.setItemName(this.getItemName());
		retCmgDto.setDspOrder(this.getDspOrder());
		retCmgDto.setRegUser(this.getRegUser());
		retCmgDto.setRegDate(this.getRegDate());
		retCmgDto.setUpdUser(this.getUpdUser());
		retCmgDto.setTimestamp(this.getTimestamp());

		//原材料リストのコピー
		retCmgDto.materialItems =  new ArrayList<MaterialExpDto>();
        for(MaterialExpDto matDto : (List<MaterialExpDto>) this.materialItems){
        	retCmgDto.materialItems.add(matDto.clone());
        }

		return retCmgDto;
	}

	public List<MaterialExpDto> getMaterialItems() {
		return materialItems;
	}


	public void setMaterialItems(List<MaterialExpDto> materialItems) {
		this.materialItems = materialItems;
	}



}
