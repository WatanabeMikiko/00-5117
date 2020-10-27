/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.Serializable;

import jp.co.groony.hm.dto.FormListDto;



/**
 * クレジット決済方法の選択
 *
 * @author ikemoto
 *
 */
public class CreditSettleMethodCheckDto extends FormListDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4159789144038925674L;

	/**
	 * 選択
	 */
	private boolean checked;


	/**
	 * コンストラクタ
	 * @param label
	 * @param value
	 */
	public CreditSettleMethodCheckDto(String label, String value) {
		super(label, value);
	}


	/**
	 * @return checked
	 */
	public boolean isChecked() {
		return checked;
	}


	/**
	 * @param checked セットする checked
	 */
	public void setChecked(boolean checked) {
		this.checked = checked;
	}


}
