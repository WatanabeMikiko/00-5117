/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.List;


/**
 * ジョイントメールフォルダを固定列数で出力するためのDTO
 * @author ootsubo
 *
 */
public class MailProFolderRowDto implements Serializable {
	
	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7687176786689304030L;
	
	/**
	 * 行のリスト 
	 */
	public List<MailProFolderDto> mpfColItems;

	/**
	 * @return mpfColItems
	 */
	public List<MailProFolderDto> getMpfColItems() {
		return mpfColItems;
	}

	/**
	 * @param mpfColItems 設定する mpfColItems
	 */
	public void setMpfColItems(List<MailProFolderDto> mpfColItems) {
		this.mpfColItems = mpfColItems;
	}

}
