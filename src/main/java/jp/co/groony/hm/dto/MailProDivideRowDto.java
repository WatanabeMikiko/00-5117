/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;


/**
 * ジョイントメール振分を固定列数で出力するためのDTO
 * @author ootsubo
 *
 */
public class MailProDivideRowDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4258979991235685003L;
	
	/**
	 * 行のリスト 
	 */
	public List<MailProDivideDto> mpdColItems;

	/**
	 * @return mpdColItems
	 */
	public List<MailProDivideDto> getMpdColItems() {
		return mpdColItems;
	}

	/**
	 * @param mpdColItems 設定する mpdColItems
	 */
	public void setMpdColItems(List<MailProDivideDto> mpdColItems) {
		this.mpdColItems = mpdColItems;
	}


}
