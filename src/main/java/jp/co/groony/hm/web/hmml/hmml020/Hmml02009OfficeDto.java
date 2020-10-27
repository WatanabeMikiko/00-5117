package jp.co.groony.hm.web.hmml.hmml020;

import java.io.Serializable;

/**
 * LiveMembersアプリ 系列店追加 店舗一覧用DTO
 * @author shirokawa
 */
public class Hmml02009OfficeDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6739641774569656827L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 表示順序
	 */
	private Integer dispOrder;

	/**
	 * 元々存在するフラグ
	 */
	private boolean existFlag;

	/**
	 * チェックフラグ
	 */
	private boolean checkFlag;

	/**
	 * オフィス名
	 */
	private String ofName;

	/**
	 * 住所
	 */
	private String ofAddress;

	/**
	 * 店舗紹介 最寄り駅
	 */
	private String syoukaiMoyoriEkiText;

	/**
	 * 店舗紹介 営業時間
	 */
	private String syoukaiEigiyouJikanText;

	/**
	 * 店舗紹介 定休日
	 */
	private String syoukaiTeikilyuubiText;

	/**
	 * 店舗紹介 アイキャッチ画像 絶対URL
	 */
	private String syoukaiEyeCatchingImgUrl;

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
	 * @return officeCd
	 */
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return dispOrder
	 */
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return existFlag
	 */
	public boolean isExistFlag() {
		return existFlag;
	}

	/**
	 * @param existFlag セットする existFlag
	 */
	public void setExistFlag(boolean existFlag) {
		this.existFlag = existFlag;
	}

	/**
	 * @return checkFlag
	 */
	public boolean isCheckFlag() {
		return checkFlag;
	}

	/**
	 * @param checkFlag セットする checkFlag
	 */
	public void setCheckFlag(boolean checkFlag) {
		this.checkFlag = checkFlag;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofAddress
	 */
	public String getOfAddress() {
		return ofAddress;
	}

	/**
	 * @param ofAddress セットする ofAddress
	 */
	public void setOfAddress(String ofAddress) {
		this.ofAddress = ofAddress;
	}

	/**
	 * @return syoukaiMoyoriEkiText
	 */
	public String getSyoukaiMoyoriEkiText() {
		return syoukaiMoyoriEkiText;
	}

	/**
	 * @param syoukaiMoyoriEkiText セットする syoukaiMoyoriEkiText
	 */
	public void setSyoukaiMoyoriEkiText(String syoukaiMoyoriEkiText) {
		this.syoukaiMoyoriEkiText = syoukaiMoyoriEkiText;
	}

	/**
	 * @return syoukaiEigiyouJikanText
	 */
	public String getSyoukaiEigiyouJikanText() {
		return syoukaiEigiyouJikanText;
	}

	/**
	 * @param syoukaiEigiyouJikanText セットする syoukaiEigiyouJikanText
	 */
	public void setSyoukaiEigiyouJikanText(String syoukaiEigiyouJikanText) {
		this.syoukaiEigiyouJikanText = syoukaiEigiyouJikanText;
	}

	/**
	 * @return syoukaiTeikilyuubiText
	 */
	public String getSyoukaiTeikilyuubiText() {
		return syoukaiTeikilyuubiText;
	}

	/**
	 * @param syoukaiTeikilyuubiText セットする syoukaiTeikilyuubiText
	 */
	public void setSyoukaiTeikilyuubiText(String syoukaiTeikilyuubiText) {
		this.syoukaiTeikilyuubiText = syoukaiTeikilyuubiText;
	}

	/**
	 * @return syoukaiEyeCatchingImgUrl
	 */
	public String getSyoukaiEyeCatchingImgUrl() {
		return syoukaiEyeCatchingImgUrl;
	}

	/**
	 * @param syoukaiEyeCatchingImgUrl セットする syoukaiEyeCatchingImgUrl
	 */
	public void setSyoukaiEyeCatchingImgUrl(String syoukaiEyeCatchingImgUrl) {
		this.syoukaiEyeCatchingImgUrl = syoukaiEyeCatchingImgUrl;
	}

}
