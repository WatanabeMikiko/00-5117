/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.PopCategoryDto;

/**
 * @author h.ikemoto
 *
 */
public class PopCategoryRowDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1754399473958459497L;
	
	/**
	 * 行のリスト 
	 */
	public List<PopCategoryDto> popCategoryColItems;

	/**
	 * @return popCategoryColItems
	 */
	public List<PopCategoryDto> getPopCategoryColItems() {
		return popCategoryColItems;
	}

	/**
	 * @param popCategoryColItems 設定する popCategoryColItems
	 */
	public void setPopCategoryColItems(List<PopCategoryDto> popCategoryColItems) {
		this.popCategoryColItems = popCategoryColItems;
	}


}
