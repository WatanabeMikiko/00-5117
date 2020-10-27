
/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * レセコン連携 DTO
 * @author s.takahashi
 */
public class RezeptLinkDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8544055173757164723L;

	/**
	 * 保険区分
	 */
	//private Integer insuranceKbn;
	private String insuranceKbn;

	/**
	 * 顧客コード(DBはserial)
	 */
	private String kokyakuCd;

	/**
	 * レセコン連携用顧客コード
	 */
	private String kyaPrimaryKokyakuCd;

	/**
	 * 患者ID (会員番号)
	 */
	private String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	private String kyaPublicKaiinNo;

	/**
	 * 患者氏名 (顧客名)
	 */
	private String kyaName;

	/**
	 * フリガナ
	 */
	private String kyaFurigana;

	/**
	 * 患者性別 (性別)
	 */
	private String kyaSex;

	/**
	 * 患者生年月日 (誕生日)
	 */
	//private Date kyaBirthday;
	private String kyaBirthday;

	/**
	 * 患者郵便番号 (郵便番号１)
	 */
	private String kyaPostNo1;

	/**
	 * 都道府県コード
	 */
	private String kyaAddCd;

	/**
	 * 住所１
	 */
	private String kyaAddress1;

	/**
	 * 住所２
	 */
	private String kyaAddress2;

	/**
	 * 住所３
	 */
	private String kyaAddress3;

	/**
	 * 患者電話番号 (検索用電話番号)
	 */
	private String kyaTelSearch;


	//public Integer getInsuranceKbn() {
	//	return insuranceKbn;
	//}

	public String getInsuranceKbn() {
		return insuranceKbn;
	}

	//public void setInsuranceKbn(Integer insuranceKbn) {
	//	this.insuranceKbn = insuranceKbn;
	//}

	public void setInsuranceKbn(String insuranceKbn) {
		this.insuranceKbn = insuranceKbn;
	}

	public String getKokyakuCd() {
		return kokyakuCd;
	}

	public void setKokyakuCd(String kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
	}

	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	}

	public String getKyaName() {
		return kyaName;
	}

	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	public String getKyaFurigana() {
		return kyaFurigana;
	}

	public void setKyaFurigana(String kyaFurigana) {
		this.kyaFurigana = kyaFurigana;
	}

	public String getKyaSex() {
		return kyaSex;
	}

	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	//public Date getKyaBirthday() {
	//	return kyaBirthday;
	//}

	public String getKyaBirthday() {
		return kyaBirthday;
	}

	//public void setKyaBirthday(Date kyaBirthday) {
	//	this.kyaBirthday = kyaBirthday;
	//}

	public void setKyaBirthday(String kyaBirthday) {
		this.kyaBirthday = kyaBirthday;
	}

	public String getKyaPostNo1() {
		return kyaPostNo1;
	}

	public void setKyaPostNo1(String kyaPostNo1) {
		this.kyaPostNo1 = kyaPostNo1;
	}

	public String getKyaAddCd() {
		return kyaAddCd;
	}

	public void setKyaAddCd(String kyaAddCd) {
		this.kyaAddCd = kyaAddCd;
	}

	public String getKyaAddress1() {
		return kyaAddress1;
	}

	public void setKyaAddress1(String kyaAddress1) {
		this.kyaAddress1 = kyaAddress1;
	}

	public String getKyaAddress2() {
		return kyaAddress2;
	}

	public void setKyaAddress2(String kyaAddress2) {
		this.kyaAddress2 = kyaAddress2;
	}

	public String getKyaAddress3() {
		return kyaAddress3;
	}

	public void setKyaAddress3(String kyaAddress3) {
		this.kyaAddress3 = kyaAddress3;
	}

	public String getKyaTelSearch() {
		return kyaTelSearch;
	}

	public void setKyaTelSearch(String kyaTelSearch) {
		this.kyaTelSearch = kyaTelSearch;
	}

	/**
	 * @return kyaPrimaryKokyakuCd
	 */
	public String getKyaPrimaryKokyakuCd() {
		return kyaPrimaryKokyakuCd;
	}

	/**
	 * @param kyaPrimaryKokyakuCd セットする kyaPrimaryKokyakuCd
	 */
	public void setKyaPrimaryKokyakuCd(String kyaPrimaryKokyakuCd) {
		this.kyaPrimaryKokyakuCd = kyaPrimaryKokyakuCd;
	}

}
