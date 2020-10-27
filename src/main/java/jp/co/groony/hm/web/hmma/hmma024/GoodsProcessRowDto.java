/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import jp.co.groony.hm.dto.ProcessDto;

/**
 * 工程一覧行DTO
 *
 * @author t.yasojima
 */
public class GoodsProcessRowDto extends ProcessDto{

	/**
	 * 選択チェックボックス
	 */
	private Boolean selFlg;

	/**
	 * @return selFlg
	 */
	public Boolean getSelFlg() {
		return selFlg;
	}

	/**
	 * @param selFlg セットする selFlg
	 */
	public void setSelFlg(Boolean selFlg) {
		this.selFlg = selFlg;
	}

}
