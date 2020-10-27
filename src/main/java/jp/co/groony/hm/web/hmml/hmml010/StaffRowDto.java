/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約担当選択画面で使用する担当スタッフの行データクラス
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.Serializable;
import java.util.List;

/**
 * 予約担当選択画面で使用する担当スタッフの行データクラス
 *
 * @author abe
 *
 */
public class StaffRowDto  implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 6890789473855115521L;

	/**
	 * １行あたりの列データリスト
	 */
	private List<StaffColDto> colItems;

	/**
	 * @return colItems
	 */
	public List<StaffColDto> getColItems() {
		return colItems;
	}

	/**
	 * @param colItems 設定する colItems
	 */
	public void setColItems(List<StaffColDto> colItems) {
		this.colItems = colItems;
	}

}
