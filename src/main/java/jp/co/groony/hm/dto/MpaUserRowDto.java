/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;


/**
 * メールアプリ操作権限設定ユーザを固定列数で出力するためのDTO
 * @author ootsubo
 *
 */
public class MpaUserRowDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 9194688184875014851L;
	
	/**
	 * 行のリスト 
	 */
	public List<MpaUserDto> mpaUserColItems;

	/**
	 * @return mpaUserColItems
	 */
	public List<MpaUserDto> getMpaUserColItems() {
		return mpaUserColItems;
	}

	/**
	 * @param mpaUserColItems 設定する mpaUserColItems
	 */
	public void setMpaUserColItems(List<MpaUserDto> mpaUserColItems) {
		this.mpaUserColItems = mpaUserColItems;
	}


}
