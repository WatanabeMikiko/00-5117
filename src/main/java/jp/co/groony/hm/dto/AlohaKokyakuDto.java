package jp.co.groony.hm.dto;

/**
 * ALOHAとの通信用顧客DTO
 *
 * @author m.utaka
 *
 */
public class AlohaKokyakuDto {

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 顧客名
	 */
	private String kyaName;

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
	 * @return companyCd
	 */
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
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
}
