/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;


/**
 * ジョイントメール状況を固定列数で出力するためのDTO
 * @author ootsubo
 *
 */
public class MailProStatRowDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 8320868785888179156L;
	
	/**
	 * 行のリスト 
	 */
	public List<MailProStatDto> mpsColItems;

	/**
	 * @return mpsColItems
	 */
	public List<MailProStatDto> getMpsColItems() {
		return mpsColItems;
	}

	/**
	 * @param mpsColItems 設定する mpsColItems
	 */
	public void setMpsColItems(List<MailProStatDto> mpsColItems) {
		this.mpsColItems = mpsColItems;
	}


}
