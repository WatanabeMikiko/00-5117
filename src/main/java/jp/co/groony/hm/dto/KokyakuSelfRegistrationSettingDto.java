package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客セルフ属性登録設定DTO
 * @author shirokawa
 */
@Bean(table="kokyaku_self_registration_setting")
public class KokyakuSelfRegistrationSettingDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2967649303069827518L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 名前（名）必須
	 */
	private boolean ksrsKyaNameMeiRequired;
	/**
	 * 性別必須
	 */
	private boolean ksrsKyaSexRequired;
	/**
	 * 生年月日必須
	 */
	private boolean ksrsKyaBirthdayRequired;
	/**
	 * 郵便番号必須
	 */
	private boolean ksrsKyaPostNo1Required;
	/**
	 * 都道府県必須
	 */
	private boolean ksrsKyaAddCdRequired;
	/**
	 * 市・区必須
	 */
	private boolean ksrsKyaAddress1Required;
	/**
	 * 番地必須
	 */
	private boolean ksrsKyaAddress2Required;
	/**
	 * アパート・マンション必須
	 */
	private boolean ksrsKyaAddress3Required;
	/**
	 * 電話番号必須
	 */
	private boolean ksrsKyaTel1Required;
	/**
	 * 携帯番号必須
	 */
	private boolean ksrsKyaMTel1Required;
	/**
	 * 来店動機表示
	 */
	private boolean ksrsKyaDoukiVisibled;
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
	 * @return ksrsKyaNameMeiRequired
	 */
	@Column("ksrs_kya_name_mei_required")
	public boolean isKsrsKyaNameMeiRequired() {
		return ksrsKyaNameMeiRequired;
	}

	/**
	 * @param ksrsKyaNameMeiRequired セットする ksrsKyaNameMeiRequired
	 */
	public void setKsrsKyaNameMeiRequired(boolean ksrsKyaNameMeiRequired) {
		this.ksrsKyaNameMeiRequired = ksrsKyaNameMeiRequired;
	}

	/**
	 * @return ksrsKyaSexRequired
	 */
	@Column("ksrs_kya_sex_required")
	public boolean isKsrsKyaSexRequired() {
		return ksrsKyaSexRequired;
	}

	/**
	 * @param ksrsKyaSexRequired セットする ksrsKyaSexRequired
	 */
	public void setKsrsKyaSexRequired(boolean ksrsKyaSexRequired) {
		this.ksrsKyaSexRequired = ksrsKyaSexRequired;
	}

	/**
	 * @return ksrsKyaBirthdayRequired
	 */
	@Column("ksrs_kya_birthday_required")
	public boolean isKsrsKyaBirthdayRequired() {
		return ksrsKyaBirthdayRequired;
	}

	/**
	 * @param ksrsKyaBirthdayRequired セットする ksrsKyaBirthdayRequired
	 */
	public void setKsrsKyaBirthdayRequired(boolean ksrsKyaBirthdayRequired) {
		this.ksrsKyaBirthdayRequired = ksrsKyaBirthdayRequired;
	}

	/**
	 * @return ksrsKyaPostNo1Required
	 */
	@Column("ksrs_kya_post_no1_required")
	public boolean isKsrsKyaPostNo1Required() {
		return ksrsKyaPostNo1Required;
	}

	/**
	 * @param ksrsKyaPostNo1Required セットする ksrsKyaPostNo1Required
	 */
	public void setKsrsKyaPostNo1Required(boolean ksrsKyaPostNo1Required) {
		this.ksrsKyaPostNo1Required = ksrsKyaPostNo1Required;
	}

	/**
	 * @return ksrsKyaAddCdRequired
	 */
	@Column("ksrs_kya_add_cd_required")
	public boolean isKsrsKyaAddCdRequired() {
		return ksrsKyaAddCdRequired;
	}

	/**
	 * @param ksrsKyaAddCdRequired セットする ksrsKyaAddCdRequired
	 */
	public void setKsrsKyaAddCdRequired(boolean ksrsKyaAddCdRequired) {
		this.ksrsKyaAddCdRequired = ksrsKyaAddCdRequired;
	}

	/**
	 * @return ksrsKyaAddress1Required
	 */
	@Column("ksrs_kya_address1_required")
	public boolean isKsrsKyaAddress1Required() {
		return ksrsKyaAddress1Required;
	}

	/**
	 * @param ksrsKyaAddress1Required セットする ksrsKyaAddress1Required
	 */
	public void setKsrsKyaAddress1Required(boolean ksrsKyaAddress1Required) {
		this.ksrsKyaAddress1Required = ksrsKyaAddress1Required;
	}

	/**
	 * @return ksrsKyaAddress2Required
	 */
	@Column("ksrs_kya_address2_required")
	public boolean isKsrsKyaAddress2Required() {
		return ksrsKyaAddress2Required;
	}

	/**
	 * @param ksrsKyaAddress2Required セットする ksrsKyaAddress2Required
	 */
	public void setKsrsKyaAddress2Required(boolean ksrsKyaAddress2Required) {
		this.ksrsKyaAddress2Required = ksrsKyaAddress2Required;
	}

	/**
	 * @return ksrsKyaAddress3Required
	 */
	@Column("ksrs_kya_address3_required")
	public boolean isKsrsKyaAddress3Required() {
		return ksrsKyaAddress3Required;
	}

	/**
	 * @param ksrsKyaAddress3Required セットする ksrsKyaAddress3Required
	 */
	public void setKsrsKyaAddress3Required(boolean ksrsKyaAddress3Required) {
		this.ksrsKyaAddress3Required = ksrsKyaAddress3Required;
	}

	/**
	 * @return ksrsKyaTel1Required
	 */
	@Column("ksrs_kya_tel1_required")
	public boolean isKsrsKyaTel1Required() {
		return ksrsKyaTel1Required;
	}

	/**
	 * @param ksrsKyaTel1Required セットする ksrsKyaTel1Required
	 */
	public void setKsrsKyaTel1Required(boolean ksrsKyaTel1Required) {
		this.ksrsKyaTel1Required = ksrsKyaTel1Required;
	}

	/**
	 * @return ksrsKyaMTel1Required
	 */
	@Column("ksrs_kya_m_tel1_required")
	public boolean isKsrsKyaMTel1Required() {
		return ksrsKyaMTel1Required;
	}

	/**
	 * @param ksrsKyaMTel1Required セットする ksrsKyaMTel1Required
	 */
	public void setKsrsKyaMTel1Required(boolean ksrsKyaMTel1Required) {
		this.ksrsKyaMTel1Required = ksrsKyaMTel1Required;
	}

	/**
	 * @param ksrskyadoukivisibled セットする ksrskyadoukivisibled
	 */
	public void setKsrsKyaDoukiVisibled(boolean ksrsKyaDoukiVisibled) {
		this.ksrsKyaDoukiVisibled = ksrsKyaDoukiVisibled;
	}

	/**
	 * @return ksrskyadoukivisibled
	 */
	@Column("ksrs_kya_douki_visibled")
	public boolean isKsrsKyaDoukiVisibled() {
		return ksrsKyaDoukiVisibled;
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

}
