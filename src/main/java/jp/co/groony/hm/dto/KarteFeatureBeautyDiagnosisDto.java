package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 電子カルテビューティー診断情報Dto
 * @author shirokawa
 */
@Bean(table="karte_feature_beauty_diagnosis")
public class KarteFeatureBeautyDiagnosisDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3188732859851967403L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * 予約コード
	 */
	private Long reservationCd;
	/**
	 * 大項目コード
	 */
	private Integer titleCategoryCd;
	/**
	 * 小項目コード（フリー回答の場合は0）
	 */
	private Integer detailsCategoryCd;
	/**
	 * フリー回答
	 */
	private String detailsTextFreeAnswer;
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 大項目名称
	 */
	private String titleCategoryName;
	/**
	 * 大項目表示順序
	 */
	private Integer titleDspOrder;
	/**
	 * 大項目回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	private String titleKbn;
	/**
	 * 小項目名称
	 */
	private String detailsCategoryName;
	/**
	 * 小項目表示順序
	 */
	private Integer detailsDspOrder;
	/**
	 * 小項目選択フラグ
	 */
	private boolean detailsSelected;

	/**
	 * 小項目表示用
	 */
	private String detailsDisplay;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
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
	@Column("office_cd")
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
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return titleCategoryCd
	 */
	@Column("title_category_cd")
	public Integer getTitleCategoryCd() {
		return titleCategoryCd;
	}

	/**
	 * @param titleCategoryCd セットする titleCategoryCd
	 */
	public void setTitleCategoryCd(Integer titleCategoryCd) {
		this.titleCategoryCd = titleCategoryCd;
	}

	/**
	 * @return detailsCategoryCd
	 */
	@Column("details_category_cd")
	public Integer getDetailsCategoryCd() {
		return detailsCategoryCd;
	}

	/**
	 * @param detailsCategoryCd セットする detailsCategoryCd
	 */
	public void setDetailsCategoryCd(Integer detailsCategoryCd) {
		this.detailsCategoryCd = detailsCategoryCd;
	}

	/**
	 * @return detailsTextFreeAnswer
	 */
	@Column("details_text_free_answer")
	public String getDetailsTextFreeAnswer() {
		return detailsTextFreeAnswer;
	}

	/**
	 * @param detailsTextFreeAnswer セットする detailsTextFreeAnswer
	 */
	public void setDetailsTextFreeAnswer(String detailsTextFreeAnswer) {
		this.detailsTextFreeAnswer = detailsTextFreeAnswer;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return titleCategoryName
	 */
	public String getTitleCategoryName() {
		return titleCategoryName;
	}

	/**
	 * @param titleCategoryName セットする titleCategoryName
	 */
	public void setTitleCategoryName(String titleCategoryName) {
		this.titleCategoryName = titleCategoryName;
	}

	/**
	 * @return titleDspOrder
	 */
	public Integer getTitleDspOrder() {
		return titleDspOrder;
	}

	/**
	 * @param titleDspOrder セットする titleDspOrder
	 */
	public void setTitleDspOrder(Integer titleDspOrder) {
		this.titleDspOrder = titleDspOrder;
	}

	/**
	 * @return titleKbn
	 */
	public String getTitleKbn() {
		return titleKbn;
	}

	/**
	 * @param titleKbn セットする titleKbn
	 */
	public void setTitleKbn(String titleKbn) {
		this.titleKbn = titleKbn;
	}

	/**
	 * @return detailsCategoryName
	 */
	public String getDetailsCategoryName() {
		return detailsCategoryName;
	}

	/**
	 * @param detailsCategoryName セットする detailsCategoryName
	 */
	public void setDetailsCategoryName(String detailsCategoryName) {
		this.detailsCategoryName = detailsCategoryName;
	}

	/**
	 * @return detailsDspOrder
	 */
	public Integer getDetailsDspOrder() {
		return detailsDspOrder;
	}

	/**
	 * @param detailsDspOrder セットする detailsDspOrder
	 */
	public void setDetailsDspOrder(Integer detailsDspOrder) {
		this.detailsDspOrder = detailsDspOrder;
	}

	/**
	 * @return detailsSelected
	 */
	public boolean isDetailsSelected() {
		return detailsSelected;
	}

	/**
	 * @param detailsSelected セットする detailsSelected
	 */
	public void setDetailsSelected(boolean detailsSelected) {
		this.detailsSelected = detailsSelected;
	}

	/**
	 * @return detailsDisplay
	 */
	public String getDetailsDisplay() {
		return detailsDisplay;
	}

	/**
	 * @param detailsDisplay セットする detailsDisplay
	 */
	public void setDetailsDisplay(String detailsDisplay) {
		this.detailsDisplay = detailsDisplay;
	}

}
