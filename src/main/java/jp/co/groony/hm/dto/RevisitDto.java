package jp.co.groony.hm.dto;

import java.io.Serializable;

/**
 * 再来店Dto
 *
 * @author kakuta
 */
public class RevisitDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1112185597339041856L;

	/**
	 * 店舗コード
	 */
	private Long officeCd;
	/**
	 * 新規客数
	 */
	private Long shinki;
	/**
	 * 新規再来客数
	 */
	private Long sairai1;
	/**
	 * 2回目再来客数
	 */
	private Long sairai2;
	/**
	 * 3回目再来客数
	 */
	private Long sairai3;

	/**
	 * 客数
	 */
	private Long kyakusuu;
	/**
	 * 総再来客数
	 */
	private Long sousairai;
	/**
	 * @return officeCd
	 */
	public Long getOfficeCd() {
		return officeCd;
	}
	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Long officeCd) {
		this.officeCd = officeCd;
	}
	/**
	 * @return shinki
	 */
	public Long getShinki() {
		return shinki;
	}
	/**
	 * @param shinki セットする shinki
	 */
	public void setShinki(Long shinki) {
		this.shinki = shinki;
	}
	/**
	 * @return sairai1
	 */
	public Long getSairai1() {
		return sairai1;
	}
	/**
	 * @param sairai1 セットする sairai1
	 */
	public void setSairai1(Long sairai1) {
		this.sairai1 = sairai1;
	}
	/**
	 * @return sairai2
	 */
	public Long getSairai2() {
		return sairai2;
	}
	/**
	 * @param sairai2 セットする sairai2
	 */
	public void setSairai2(Long sairai2) {
		this.sairai2 = sairai2;
	}
	/**
	 * @return sairai3
	 */
	public Long getSairai3() {
		return sairai3;
	}
	/**
	 * @param sairai3 セットする sairai3
	 */
	public void setSairai3(Long sairai3) {
		this.sairai3 = sairai3;
	}
	/**
	 * @return kyakusuu
	 */
	public Long getKyakusuu() {
		return kyakusuu;
	}
	/**
	 * @param kyakusuu セットする kyakusuu
	 */
	public void setKyakusuu(Long kyakusuu) {
		this.kyakusuu = kyakusuu;
	}
	/**
	 * @return sousairai
	 */
	public Long getSousairai() {
		return sousairai;
	}
	/**
	 * @param sousairai セットする sousairai
	 */
	public void setSousairai(Long sousairai) {
		this.sousairai = sousairai;
	}
}
