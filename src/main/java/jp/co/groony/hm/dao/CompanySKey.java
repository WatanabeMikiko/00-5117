/**
 * 
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;


/**
 * システム利用会社 TBL 検索キー
 * @author matuda
 *
 */
public class CompanySKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5661790754562480470L;
	
	/**
	 * 社名名（検索キー）
	 */
	private String schCoSyaMei;
//	/**
//	 * 契約済み会社（検索キー）
//	 */
//	private boolean schKeiyakuCompany;
//	/**
//	 * 試用期間会社（検索キー）
//	 */
//	private boolean schTrialCompany;
//	/**
//	 * 解約済み会社（検索キー）
//	 */
//	private boolean schKaiyakuCompany;
	/**
	 * 都道府県コード（検索キー）
	 */
	private String schCoAddCd;
	/**
	 * 業種コード（検索キー）
	 */
	private String schCoGyousyuCd;
	/**
	 * 担当営業コード（検索キー）
	 */
	private String schCoTaEigyouCd;
	/**
	 * 頭文字（検索キー）
	 */
	private String schCoKashira;
	/**
	 * 契約区分（検索キー）
	 */
	private String khKbnCondition;
	/**
	 * 除外会社コード
	 */
	private Integer schOutCompanyCd;
	/**
	 * 社名（表示用）のカットサイズ
	 */
	private int cutCoSyaMeiSize;
	/**
	 * 住所（表示用）のカットサイズ
	 */
	private int cutCoAddSize;
	/**
	 * 担当営業名（表示用）のカットサイズ
	 */
	private int cutCoTaNameSize;
	/**
	 * 会社コード（検索キー）グループ企業検索で使用
	 */
	private Integer schCompanyCd;
	
	
	
	public String getKhKbnCondition() {
		return khKbnCondition;
	}
	public void setKhKbnCondition(String khKbnCondition) {
		this.khKbnCondition = khKbnCondition;
	}
	public String getSchCoAddCd() {
		return schCoAddCd;
	}
	public void setSchCoAddCd(String schCoAddCd) {
		this.schCoAddCd = schCoAddCd;
	}
	public String getSchCoGyousyuCd() {
		return schCoGyousyuCd;
	}
	public void setSchCoGyousyuCd(String schCoGyousyuCd) {
		this.schCoGyousyuCd = schCoGyousyuCd;
	}
	public String getSchCoKashira() {
		return schCoKashira;
	}
	public void setSchCoKashira(String schCoKashira) {
		this.schCoKashira = schCoKashira;
	}
	public String getSchCoSyaMei() {
		return schCoSyaMei;
	}
	public void setSchCoSyaMei(String schCoSyaMei) {
		this.schCoSyaMei = schCoSyaMei;
	}
	public String getSchCoTaEigyouCd() {
		return schCoTaEigyouCd;
	}
	public void setSchCoTaEigyouCd(String schCoTaEigyouCd) {
		this.schCoTaEigyouCd = schCoTaEigyouCd;
	}
	public int getCutCoAddSize() {
		return cutCoAddSize;
	}
	public void setCutCoAddSize(int cutCoAddSize) {
		this.cutCoAddSize = cutCoAddSize;
	}
	public int getCutCoSyaMeiSize() {
		return cutCoSyaMeiSize;
	}
	public void setCutCoSyaMeiSize(int cutCoSyaMeiSize) {
		this.cutCoSyaMeiSize = cutCoSyaMeiSize;
	}
	public int getCutCoTaNameSize() {
		return cutCoTaNameSize;
	}
	public void setCutCoTaNameSize(int cutCoTaNameSize) {
		this.cutCoTaNameSize = cutCoTaNameSize;
	}
	public Integer getSchOutCompanyCd() {
		return schOutCompanyCd;
	}
	public void setSchOutCompanyCd(Integer schOutCompanyCd) {
		this.schOutCompanyCd = schOutCompanyCd;
	}
	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}
	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}


	
	
}
