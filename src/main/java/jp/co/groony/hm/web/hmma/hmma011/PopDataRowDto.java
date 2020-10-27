/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.PopDataDto;

/**
 * @author kakuta
 *
 */
public class PopDataRowDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 215939509474470276L;
	
	/**
	 * 行のリスト 
	 */
	public List<PopDataDto> popDataColItems;

	/**
	 * @return popDataColItems
	 */
	public List<PopDataDto> getPopDataColItems() {
		return popDataColItems;
	}

	/**
	 * @param popDataColItems 設定する popDataColItems
	 */
	public void setPopDataColItems(List<PopDataDto> popDataColItems) {
		this.popDataColItems = popDataColItems;
	}


}
