/**
 * 
 */
package jp.co.groony.hm.web.hmma.dto;

import java.io.Serializable;
import java.util.List;

import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 販促ユーザを固定列数で出力するためのDTO
 * @author ootsubo
 *
 */
public class HansokuUserRowDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 625949572856992625L;
	
	/**
	 * 行のリスト 
	 */
	public List<HansokuUserDto> haUserColItems;

	/**
	 * @return haUserColItems
	 */
	public List<HansokuUserDto> getHaUserColItems() {
		return haUserColItems;
	}

	/**
	 * @param haUserColItems 設定する haUserColItems
	 */
	public void setHaUserColItems(List<HansokuUserDto> haUserColItems) {
		this.haUserColItems = haUserColItems;
	}


}
