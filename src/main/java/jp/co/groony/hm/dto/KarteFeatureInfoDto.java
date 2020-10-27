package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * カルテ特徴情報
 * @author y.tamura
 *
 */
@Bean(table="karte_feature_info")
public class KarteFeatureInfoDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -1926346435093337080L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String tabTermId;

	/**
	 * 予約コード
	 */
	private Integer reservationCd;

	/**
	 * カルテコード
	 */
	private Integer karteCd;

	/**
	 * 特徴コード
	 */
	private Integer karteFeatureCd;

	/**
	 * 大項目コード
	 */
	private Integer titleCategoryCd;

	/**
	 * 小項目コード
	 */
	private String ditailesCategoryCd;

	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlag;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日時
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日時
	 */
	private Timestamp updDate;

	/**
	 * コンストラクタ
	 */
	public KarteFeatureInfoDto() {
		this.companyCd = 0;
		this.officeCd = 0;
		this.tabTermId = null;
		this.reservationCd = 0;
		this.karteCd = 0;
		this.karteFeatureCd = 0;
		this.titleCategoryCd = 0;
		this.ditailesCategoryCd = null;
		this.deleteFlag = false;
		this.regUser = null;
		this.regDate = null;
		this.updUser = null;
		this.updDate = null;
	}

	/**
	 * クローン
	 */
	public KarteFeatureInfoDto clone() {
		KarteFeatureInfoDto dto = new KarteFeatureInfoDto();
		dto.companyCd = this.companyCd;
		dto.officeCd = this.officeCd;
		dto.tabTermId = this.tabTermId;
		dto.reservationCd = this.reservationCd;
		dto.karteCd = this.karteCd;
		dto.karteFeatureCd = this.karteFeatureCd;
		dto.titleCategoryCd = this.titleCategoryCd;
		dto.ditailesCategoryCd = this.ditailesCategoryCd;
		dto.deleteFlag = this.deleteFlag;
		dto.regUser = this.regUser;
		dto.regDate = this.regDate;
		dto.updUser = this.updUser;
		dto.updDate = this.updDate;
		return dto;
	}

	/**
	 * 会社コードを取得します。
	 * @return 会社コード
	 */
	public Integer getCompanyCd() {
	    return companyCd;
	}

	/**
	 * 会社コードを設定します。
	 * @param companyCd 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
	    this.companyCd = companyCd;
	}

	/**
	 * オフィスコードを取得します。
	 * @return オフィスコード
	 */
	public Integer getOfficeCd() {
	    return officeCd;
	}

	/**
	 * オフィスコードを設定します。
	 * @param officeCd オフィスコード
	 */
	public void setOfficeCd(Integer officeCd) {
	    this.officeCd = officeCd;
	}

	/**
	 * 端末IDを取得します。
	 * @return 端末ID
	 */
	public String getTabTermId() {
	    return tabTermId;
	}

	/**
	 * 端末IDを設定します。
	 * @param tabTermId 端末ID
	 */
	public void setTabTermId(String tabTermId) {
	    this.tabTermId = tabTermId;
	}

	/**
	 * 予約コードを取得します。
	 * @return 予約コード
	 */
	public Integer getReservationCd() {
	    return reservationCd;
	}

	/**
	 * 予約コードを設定します。
	 * @param reservationCd 予約コード
	 */
	public void setReservationCd(Integer reservationCd) {
	    this.reservationCd = reservationCd;
	}

	/**
	 * カルテコードを取得します。
	 * @return カルテコード
	 */
	public Integer getKarteCd() {
	    return karteCd;
	}

	/**
	 * カルテコードを設定します。
	 * @param karteCd カルテコード
	 */
	public void setKarteCd(Integer karteCd) {
	    this.karteCd = karteCd;
	}

	/**
	 * 特徴コードを取得します。
	 * @return 特徴コード
	 */
	public Integer getKarteFeatureCd() {
	    return karteFeatureCd;
	}

	/**
	 * 特徴コードを設定します。
	 * @param karteFeatureCd 特徴コード
	 */
	public void setKarteFeatureCd(Integer karteFeatureCd) {
	    this.karteFeatureCd = karteFeatureCd;
	}

	/**
	 * 大項目コードを取得します。
	 * @return 大項目コード
	 */
	public Integer getTitleCategoryCd() {
	    return titleCategoryCd;
	}

	/**
	 * 大項目コードを設定します。
	 * @param titleCategoryCd 大項目コード
	 */
	public void setTitleCategoryCd(Integer titleCategoryCd) {
	    this.titleCategoryCd = titleCategoryCd;
	}

	/**
	 * 小項目コードを取得します。
	 * @return 小項目コード
	 */
	public String getDitailesCategoryCd() {
	    return ditailesCategoryCd;
	}

	/**
	 * 小項目コードを設定します。
	 * @param ditailesCategoryCd 小項目コード
	 */
	public void setDitailesCategoryCd(String ditailesCategoryCd) {
	    this.ditailesCategoryCd = ditailesCategoryCd;
	}

	/**
	 * 削除フラグを取得します。
	 * @return 削除フラグ
	 */
	public Boolean getDeleteFlag() {
	    return deleteFlag;
	}

	/**
	 * 削除フラグを設定します。
	 * @param deleteFlag 削除フラグ
	 */
	public void setDeleteFlag(Boolean deleteFlag) {
	    this.deleteFlag = deleteFlag;
	}

	/**
	 * 登録ユーザを取得します。
	 * @return 登録ユーザ
	 */
	public String getRegUser() {
	    return regUser;
	}

	/**
	 * 登録ユーザを設定します。
	 * @param regUser 登録ユーザ
	 */
	public void setRegUser(String regUser) {
	    this.regUser = regUser;
	}

	/**
	 * 登録日時を取得します。
	 * @return 登録日時
	 */
	public Timestamp getRegDate() {
	    return regDate;
	}

	/**
	 * 登録日時を設定します。
	 * @param regDate 登録日時
	 */
	public void setRegDate(Timestamp regDate) {
	    this.regDate = regDate;
	}

	/**
	 * 更新ユーザを取得します。
	 * @return 更新ユーザ
	 */
	public String getUpdUser() {
	    return updUser;
	}

	/**
	 * 更新ユーザを設定します。
	 * @param updUser 更新ユーザ
	 */
	public void setUpdUser(String updUser) {
	    this.updUser = updUser;
	}

	/**
	 * 更新日時を取得します。
	 * @return 更新日時
	 */
	public Timestamp getUpdDate() {
	    return updDate;
	}

	/**
	 * 更新日時を設定します。
	 * @param updDate 更新日時
	 */
	public void setUpdDate(Timestamp updDate) {
	    this.updDate = updDate;
	}

}
