/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;

/**
 * クロス集計結果表 
 * 
 * @author ikemoto
 *
 */
public class EnqCrossTotalTableDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 102289140280044031L;
	
	/**
	 * クロス集計データ
	 */
	public List<FormListDto> enqCrossTotalItems;

	/**
	 * @return enqCrossTotalItems
	 */
	public List<FormListDto> getEnqCrossTotalItems() {
		return enqCrossTotalItems;
	}

	/**
	 * @param enqCrossTotalItems 設定する enqCrossTotalItems
	 */
	public void setEnqCrossTotalItems(List<FormListDto> enqCrossTotalItems) {
		this.enqCrossTotalItems = enqCrossTotalItems;
	}


}
