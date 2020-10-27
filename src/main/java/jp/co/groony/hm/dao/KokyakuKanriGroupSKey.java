/**
 * 
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;


/**
 * 顧客TBL 検索キー
 * @author T.Anzawa
 *
 */
public class KokyakuKanriGroupSKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -9168933900353749649L;
	
	/**
	 * 会社コード
	 */
	private Integer schCompanyCd;
	/**
	 * 顧客グループコード（検索キー）
	 */
	private Integer schKokyakuGroupCode;
	/**
	 * 顧客グループ名（検索キー）
	 */
	private String schKokyakuGroupName;
	
	/**
	 * @return schKokyakuGroupCode
	 */
	public Integer getSchKokyakuGroupCode() {
		return schKokyakuGroupCode;
	}
	
	/**
	 * @param schKokyakuGroupCode 設定する schKokyakuGroupCode
	 */
	public void setSchKokyakuGroupCode(Integer schKokyakuGroupCode) {
		this.schKokyakuGroupCode = schKokyakuGroupCode;
	}
	
	/**
	 * @return schCompanyCd
	 */
	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}
	
	/**
	 * @param schCompanyCd 設定する schCompanyCd
	 */
	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}
	
	/**
	 * @return schKokyakuGroupName
	 */
	public String getSchKokyakuGroupName() {
		return schKokyakuGroupName;
	}
	
	/**
	 * @param schKokyakuGroupName 設定する schKokyakuGroupName
	 */
	public void setSchKokyakuGroupName(String schKokyakuGroupName) {
		this.schKokyakuGroupName = schKokyakuGroupName;
	}
}
