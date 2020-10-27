package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * カルテ情報
 * @author y.tamura
 *
 */
@Bean(table="karte_info")
public class KarteInfoDto implements Serializable {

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
	private Integer tabTermId;

	/**
	 * 予約コード
	 */
	private Integer reservationCd;

	/**
	 * カルテコード
	 */
	private Integer karteCd;

	/**
	 * 画像1
	 */
	private String imagePath1;

	/**
	 * メモ1
	 */
	private String memoPath1;

	/**
	 * 画像2
	 */
	private String imagePath2;

	/**
	 * メモ2
	 */
	private String memoPath2;

	/**
	 * 画像3
	 */
	private String imagePath3;

	/**
	 * メモ3
	 */
	private String memoPath3;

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
	 * カルテ特徴情報
	 */
	ArrayList<KarteFeatureInfoDto> karFueatInfoDto;

	/**
	 * コンストラクタ
	 */
	public KarteInfoDto() {
		this.companyCd = 0;
		this.officeCd = 0;
		this.tabTermId = null;
		this.reservationCd = 0;
		this.karteCd = 0;
		this.imagePath1 = null;
		this.memoPath1 = null;
		this.imagePath2 = null;
		this.memoPath2 = null;
		this.imagePath3 = null;
		this.memoPath3 = null;
		this.deleteFlag = false;
		this.regUser = null;
		this.regDate = null;
		this.updUser = null;
		this.updDate = null;
		this.karFueatInfoDto = new ArrayList<KarteFeatureInfoDto>();
	}

	/**
	 * クローン
	 */
	public KarteInfoDto clone() {
		KarteInfoDto dto = new KarteInfoDto();
		dto.companyCd = this.companyCd;
		dto.officeCd = this.officeCd;
		dto.tabTermId = this.tabTermId;
		dto.reservationCd = this.reservationCd;
		dto.karteCd = this.karteCd;
		dto.imagePath1 = this.imagePath1;
		dto.memoPath1 = this.memoPath1;
		dto.imagePath2 = this.imagePath2;
		dto.memoPath2 = this.memoPath2;
		dto.imagePath3 = this.imagePath3;
		dto.memoPath3 = this.memoPath3;
		dto.deleteFlag = this.deleteFlag;
		dto.regUser = this.regUser;
		dto.regDate = this.regDate;
		dto.updUser = this.updUser;
		dto.updDate = this.updDate;
		dto.karFueatInfoDto = cloneKarFueatInfoDto();

		return dto;
	}

	/**
	 * カルテ特徴情報のクローン
	 * @return
	 */
	public ArrayList<KarteFeatureInfoDto> cloneKarFueatInfoDto () {
		if (this.karFueatInfoDto == null) return new ArrayList<KarteFeatureInfoDto>();

		ArrayList<KarteFeatureInfoDto> list = new ArrayList<KarteFeatureInfoDto>();

		for (KarteFeatureInfoDto origin : this.karFueatInfoDto) {
			list.add(origin.clone());
		}

		return list;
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
	public Integer getTabTermId() {
	    return tabTermId;
	}

	/**
	 * 端末IDを設定します。
	 * @param ptTermId 端末ID
	 */
	public void setTabTermId(Integer tabTermId) {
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
	 * 画像1を取得します。
	 * @return 画像1
	 */
	public String getImagePath1() {
	    return imagePath1;
	}

	/**
	 * 画像1を設定します。
	 * @param imagePath1 画像1
	 */
	public void setImagePath1(String imagePath1) {
	    this.imagePath1 = imagePath1;
	}

	/**
	 * メモ1を取得します。
	 * @return メモ1
	 */
	public String getMemoPath1() {
	    return memoPath1;
	}

	/**
	 * メモ1を設定します。
	 * @param memoPath1 メモ1
	 */
	public void setMemoPath1(String memoPath1) {
	    this.memoPath1 = memoPath1;
	}

	/**
	 * 画像2を取得します。
	 * @return 画像2
	 */
	public String getImagePath2() {
	    return imagePath2;
	}

	/**
	 * 画像2を設定します。
	 * @param imagePath2 画像2
	 */
	public void setImagePath2(String imagePath2) {
	    this.imagePath2 = imagePath2;
	}

	/**
	 * メモ2を取得します。
	 * @return メモ2
	 */
	public String getMemoPath2() {
	    return memoPath2;
	}

	/**
	 * メモ2を設定します。
	 * @param memoPath2 メモ2
	 */
	public void setMemoPath2(String memoPath2) {
	    this.memoPath2 = memoPath2;
	}

	/**
	 * 画像3を取得します。
	 * @return 画像3
	 */
	public String getImagePath3() {
	    return imagePath3;
	}

	/**
	 * 画像3を設定します。
	 * @param imagePath3 画像3
	 */
	public void setImagePath3(String imagePath3) {
	    this.imagePath3 = imagePath3;
	}

	/**
	 * メモ3を取得します。
	 * @return メモ3
	 */
	public String getMemoPath3() {
	    return memoPath3;
	}

	/**
	 * メモ3を設定します。
	 * @param memoPath3 メモ3
	 */
	public void setMemoPath3(String memoPath3) {
	    this.memoPath3 = memoPath3;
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

	/**
	 * カルテ特徴情報を取得します。
	 * @return カルテ特徴情報
	 */
	public ArrayList<KarteFeatureInfoDto> getKarFueatInfoDto() {
	    return karFueatInfoDto;
	}

	/**
	 * カルテ特徴情報を設定します。
	 * @param karFueatInfoDto カルテ特徴情報
	 */
	public void setKarFueatInfoDto(ArrayList<KarteFeatureInfoDto> karFueatInfoDto) {
	    this.karFueatInfoDto = karFueatInfoDto;
	}

}
