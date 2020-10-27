/**
 * 
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;


/**
 * 業者TBL 検索キー
 * @author matuda
 *
 */
public class GyousyaSKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1373681701992358738L;
	
	/**
	 * 業者名（検索キー）
	 */
	private String schGySyamei;
	/**
	 * 都道府県コード（検索キー）
	 */
	private String schGyAddCd;
	/**
	 * 業種コード（検索キー）
	 */
	private String schGyGyousyuCd;
	/**
	 * 頭文字（検索キー）
	 */
	private String schGyKashira;
	
	/**
	 * 住所（検索キー）
	 */
	private String schAddress;
	
	public String getSchGyAddCd() {
		return schGyAddCd;
	}
	public void setSchGyAddCd(String schGyAddCd) {
		this.schGyAddCd = schGyAddCd;
	}
	public String getSchGyKashira() {
		return schGyKashira;
	}
	public void setSchGyKashira(String schGyKashira) {
		this.schGyKashira = schGyKashira;
	}
	public String getSchGySyamei() {
		return schGySyamei;
	}
	public void setSchGySyamei(String schGySyamei) {
		this.schGySyamei = schGySyamei;
	}
	public String getSchGyGyousyuCd() {
		return schGyGyousyuCd;
	}
	public void setSchGyGyousyuCd(String schGyGyousyuCd) {
		this.schGyGyousyuCd = schGyGyousyuCd;
	}
	/**
	 * @return schAddress
	 */
	public String getSchAddress() {
		return schAddress;
	}
	/**
	 * @param schAddress 設定する schAddress
	 */
	public void setSchAddress(String schAddress) {
		this.schAddress = schAddress;
	}

	
}
