package jp.co.groony.hm.web.hmma.hmma090;

import java.io.Serializable;

public class SubImgDto implements Serializable {

	/**
	 * 店舗情報設定-店舗編集 サブ画像Dto
	 * @author a.satou
	 */

	/**
	 * シリアルNo
	 */
	private static final long serialVersionUID = 1L;

	private String subImgUrl;

	private Integer eyeCatchingImgUsedFlg;

	private String label;
	private String value;

	public String getSubImgUrl() {
		return subImgUrl;
	}

	public void setSubImgUrl(String subImgUrl) {
		this.subImgUrl = subImgUrl;
	}

	public Integer getEyeCatchingImgUsedFlg() {
		return eyeCatchingImgUsedFlg;
	}

	public void setEyeCatchingImgUsedFlg(Integer eyeCatchingImgUsedFlg) {
		this.eyeCatchingImgUsedFlg = eyeCatchingImgUsedFlg;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
}
