
/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;


/**
 * 継続率表日別顧客DTO
 */
public class Hmma02263KokyakuDto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8062649187133911339L;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 来店客フラグ
	 */
	private boolean continueFlag;

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return continueFlag
	 */
	public boolean isContinueFlag() {
		return continueFlag;
	}

	/**
	 * @param continueFlag セットする continueFlag
	 */
	public void setContinueFlag(boolean continueFlag) {
		this.continueFlag = continueFlag;
	}
}
