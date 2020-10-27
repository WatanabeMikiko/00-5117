package jp.co.groony.hm.web.hmmk.hmmk010;
import java.io.Serializable;

public class SelectBoxDto implements Serializable {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -81687433618392341L;


	/**
	 * 名前
	 */
	private String name;
	/**
	 * 選択
	 */
	//private Boolean checked;
	public Boolean checked;

	/**
	 * コンストラクタ
	 * @param name
	 * @param value
	 */
	public SelectBoxDto(String lavel, Boolean value) {
		super();
		name = lavel;
		checked = true;
	}

	public SelectBoxDto() {
		// 自動生成されたコンストラクター・スタブ
	}

	/**
	 * @return checked
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param checked 設定する
	 */
	public void setNeme(String name) {
		this.name = name;
	}

	/**
	 * @return checked
	 */
	public boolean isChecked() {
		return checked;
	}
	/**
	 * @param checked 設定する
	 */
	public void setChecked(boolean checked) {
		this.checked = checked;
	}
}
