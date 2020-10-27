package jp.co.groony.hm.dto;

import java.io.Serializable;

//import java.io.Serializable;

/**
 * フォームリスト（プルダウンメニュー等に表示するリスト）
 * @author T.Anzawa
 *
 */
public class FormListDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2674273855762295678L;

	/**
	 * 表示ラベル
	 */
	private String label;

	/**
	 * 値
	 */
	private String value;

	/**
	 * 	選択
	 */
	private boolean selectedFlg;

	/**
	 * コンストラクタ
	 * @param label
	 * @param value
	 */
	public FormListDto(String label, String value) {
		super();
		this.label = label;
		this.value = value;
	}

	public FormListDto clone() {

		FormListDto cloneDto = new FormListDto(null, null);

    	cloneDto.label = this.label;
    	cloneDto.value = this.value;

    	return cloneDto;
	}


	public String getLabel() {
		return label;
	}

	public String getValue() {
		return value;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public boolean isSelectedFlg() {
		return selectedFlg;
	}

	public void setSelectedFlg(boolean selectedFlg) {
		this.selectedFlg = selectedFlg;
	}

}
