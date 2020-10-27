/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 顧客 他社レセコン連携 保険情報
 *
 * @author h.ikemoto
 *
 */
@Bean(table="kokyaku_rezept")
public class KokyakuRezeptDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8647416136543051518L;
	/**
	 *会社コード
	 */
	private Integer companyCd;
	/**
	 *顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 *顧客連携キー（PK、レセコンで共通の顧客識別子）
	 */
	private String rezeptLinkKey;
	/**
	 *レセコン側患者識別コード
	 */
	private String outsideRezeptKokyakuCd;
	/**
	 *保険者情報の有無
	 */
	private boolean insuranceFlg;
	/**
	 *保険開始日
	 */
	private Timestamp medicalDate;
	/**
	 *保険者番号
	 */
	private String insuranceNumber;
	/**
	 *記号（暗号化した値で保存される）
	 */
	private String insSymbol;
	/**
	 *番号（暗号化した値で保存される）
	 */
	private String insNumber;
	/**
	 *保険 資格取得日
	 */
	private Timestamp licenseDate;
	/**
	 *保険 期限
	 */
	private Timestamp licenseLimitDate;
	/**
	 *保険 事業所名
	 */
	private String insOfficeName;
	/**
	 *保険 事業所住所
	 */
	private String insOfficeAddress;
	/**
	 *保険 続柄（本人：1、家族：2、退職世帯主別/準世帯主：3）
	 */
	private String relationshipKbn;
	/**
	 *保険 負担割合（3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、...
	 */
	private String burdenRatioKbn;
	/**
	 *被保険者・世帯主 名前（姓）
	 */
	private String insuredNameSei;
	/**
	 *被保険者・世帯主 名前（名）
	 */
	private String insuredNameMei;
	/**
	 *被保険者・世帯主 フリガナ
	 */
	private String insuredNameKana;
	/**
	 *被保険者・世帯主 性別（男：1、女：2）
	 */
	private String insuredGenderKbn;
	/**
	 *被保険者・世帯主 郵便番号
	 */
	private String insuredPostNo;
	/**
	 *被保険者・世帯主 都道府県コード
	 */
	private String insuredAddCd;
	/**
	 *被保険者・世帯主 住所１
	 */
	private String insuredAddress1;
	/**
	 *被保険者・世帯主 住所２
	 */
	private String insuredAddress2;
	/**
	 *被保険者・世帯主 住所３
	 */
	private String insuredAddress3;
	/**
	 *被保険者・世帯主 電話番号
	 */
	private String insuredTel;
	/**
	 *医療助成の有無
	 */
	private boolean assistFlg;
	/**
	 *医療助成種別
	 */
	private String assistType;
	/**
	 *医療助成 患者負担
	 */
	private String assistBurdenRatio;
	/**
	 *医療助成 公費番号
	 */
	private String assistPublicNumber;
	/**
	 *医療助成 受給者番号
	 */
	private String assistRecipientNumber;
	/**
	 *医療助成 開始日
	 */
	private Timestamp assistLicenseDate;
	/**
	 *医療助成 期限
	 */
	private Timestamp assistLimitDate;
	/**
	 *登録ユーザ
	 */
	private String regUser;
	/**
	 *登録日付
	 */
	private Timestamp regDate;
	/**
	 *更新ユーザ
	 */
	private String updUser;
	/**
	 *更新日付
	 */
	private Timestamp timestamp;

	/**
	 *保険者名
	 */
	private String insuranceName;

	/**
	 * 保険者種別
	 */
	private String insuranceType;

	/**
	 *前回保険証切替指示日
	 */
	private Timestamp insuranceSwitchLastTime;

	/**
	 *OCRでの更新日付
	 */
	private Timestamp ocrUpdDate;
//以下、DB以外

	/**
	 * 連携ID(csvファイル内で使用)
	 */
	private String linkId;

	/**
	 * 保険 続柄（表示）
	 */
	private String relationshipKbnDsp;

	/**
	 * 保険 負担割合（表示）
	 */
	private String burdenRatioKbnDsp;

	/**
	 * 被保険者・世帯主 性別（表示）
	 */
	private String insuredGenderKbnDsp;

	/**
	 * 被保険者・世帯主 都道府県（表示）
	 */
	private String insuredAddCdDsp;

	/**
	 * 顧客情報インポート時のエラーを示すフラグ
	 */
	private boolean importError;

	/**
	 * CSV連携 操作区分
	 * 登録：I、更新：U、削除：D、初回連携：N（PKまたはレセコンからのデータ移行時はIではなくNとする）
	 */
	private String csvOpeKbn;

	/**
	 *保険証の切替
	 */
	private boolean insuranceSwitchFlg;


	public KokyakuRezeptDto() {
		super();
	}

	public KokyakuRezeptDto(Integer companyCd, Integer kokyakuCd, String rezeptLinkKey, String csvOpeKbn) {
		super();
		this.companyCd = companyCd;
		this.kokyakuCd = kokyakuCd;
		this.rezeptLinkKey = rezeptLinkKey;
		this.csvOpeKbn = csvOpeKbn;
	}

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
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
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
	 * @return rezeptLinkKey
	 */
	@Column("rezept_link_key")
	public String getRezeptLinkKey() {
		return rezeptLinkKey;
	}

	/**
	 * @param rezeptLinkKey セットする rezeptLinkKey
	 */
	public void setRezeptLinkKey(String rezeptLinkKey) {
		this.rezeptLinkKey = rezeptLinkKey;
	}

	/**
	 * @return outsideRezeptKokyakuCd
	 */
	@Column("outside_rezept_kokyaku_cd")
	public String getOutsideRezeptKokyakuCd() {
		return outsideRezeptKokyakuCd;
	}

	/**
	 * @param outsideRezeptKokyakuCd セットする outsideRezeptKokyakuCd
	 */
	public void setOutsideRezeptKokyakuCd(String outsideRezeptKokyakuCd) {
		this.outsideRezeptKokyakuCd = outsideRezeptKokyakuCd;
	}

	/**
	 * @return insuranceFlg
	 */
	@Column("insurance_flg")
	public boolean isInsuranceFlg() {
		return insuranceFlg;
	}

	/**
	 * @param insuranceFlg セットする insuranceFlg
	 */
	public void setInsuranceFlg(boolean insuranceFlg) {
		this.insuranceFlg = insuranceFlg;
	}

	/**
	 * @return medicalDate
	 */
	@Column("medical_date")
	public Timestamp getMedicalDate() {
		return medicalDate;
	}

	/**
	 * @param medicalDate セットする medicalDate
	 */
	public void setMedicalDate(Timestamp medicalDate) {
		this.medicalDate = medicalDate;
	}

	/**
	 * @return insuranceNumber
	 */
	@Column("insurance_number")
	public String getInsuranceNumber() {
		return insuranceNumber;
	}

	/**
	 * @param insuranceNumber セットする insuranceNumber
	 */
	public void setInsuranceNumber(String insuranceNumber) {
		this.insuranceNumber = insuranceNumber;
	}

	/**
	 * @return insSymbol
	 */
	@Column("ins_symbol")
	public String getInsSymbol() {
		return insSymbol;
	}

	/**
	 * @param insSymbol セットする insSymbol
	 */
	public void setInsSymbol(String insSymbol) {
		this.insSymbol = insSymbol;
	}

	/**
	 * @return insNumber
	 */
	@Column("ins_number")
	public String getInsNumber() {
		return insNumber;
	}

	/**
	 * @param insNumber セットする insNumber
	 */
	public void setInsNumber(String insNumber) {
		this.insNumber = insNumber;
	}

	/**
	 * @return licenseDate
	 */
	@Column("license_date")
	public Timestamp getLicenseDate() {
		return licenseDate;
	}

	/**
	 * @param licenseDate セットする licenseDate
	 */
	public void setLicenseDate(Timestamp licenseDate) {
		this.licenseDate = licenseDate;
	}

	/**
	 * @return insOfficeName
	 */
	@Column("license_limit_date")
	public Timestamp getLicenseLimitDate() {
		return licenseLimitDate;
	}

	public void setLicenseLimitDate(Timestamp licenseLimitDate) {
		this.licenseLimitDate = licenseLimitDate;
	}

	/**
	 * @return insOfficeName
	 */
	@Column("ins_office_name")
	public String getInsOfficeName() {
		return insOfficeName;
	}

	/**
	 * @param insOfficeName セットする insOfficeName
	 */
	public void setInsOfficeName(String insOfficeName) {
		this.insOfficeName = insOfficeName;
	}

	/**
	 * @return insOfficeAddress
	 */
	@Column("ins_office_address")
	public String getInsOfficeAddress() {
		return insOfficeAddress;
	}

	/**
	 * @param insOfficeAddress セットする insOfficeAddress
	 */
	public void setInsOfficeAddress(String insOfficeAddress) {
		this.insOfficeAddress = insOfficeAddress;
	}

	/**
	 * @return relationshipKbn
	 */
	@Column("relationship_kbn")
	public String getRelationshipKbn() {
		return relationshipKbn;
	}

	/**
	 * @param relationshipKbn セットする relationshipKbn
	 */
	public void setRelationshipKbn(String relationshipKbn) {
		this.relationshipKbn = relationshipKbn;
	}

	/**
	 * @return burdenRatioKbn
	 */
	@Column("burden_ratio_kbn")
	public String getBurdenRatioKbn() {
		return burdenRatioKbn;
	}

	/**
	 * @param burdenRatioKbn セットする burdenRatioKbn
	 */
	public void setBurdenRatioKbn(String burdenRatioKbn) {
		this.burdenRatioKbn = burdenRatioKbn;
	}

	/**
	 * @return insuredNameSei
	 */
	@Column("insured_name_sei")
	public String getInsuredNameSei() {
		return insuredNameSei;
	}

	/**
	 * @param insuredNameSei セットする insuredNameSei
	 */
	public void setInsuredNameSei(String insuredNameSei) {
		this.insuredNameSei = insuredNameSei;
	}

	/**
	 * @return insuredNameMei
	 */
	@Column("insured_name_mei")
	public String getInsuredNameMei() {
		return insuredNameMei;
	}

	/**
	 * @param insuredNameMei セットする insuredNameMei
	 */
	public void setInsuredNameMei(String insuredNameMei) {
		this.insuredNameMei = insuredNameMei;
	}

	/**
	 * @return insuredNameKana
	 */
	@Column("insured_name_kana")
	public String getInsuredNameKana() {
		return insuredNameKana;
	}

	/**
	 * @param insuredNameKana セットする insuredNameKana
	 */
	public void setInsuredNameKana(String insuredNameKana) {
		this.insuredNameKana = insuredNameKana;
	}

	/**
	 * @return insuredGenderKbn
	 */
	@Column("insured_gender_kbn")
	public String getInsuredGenderKbn() {
		return insuredGenderKbn;
	}

	/**
	 * @param insuredGenderKbn セットする insuredGenderKbn
	 */
	public void setInsuredGenderKbn(String insuredGenderKbn) {
		this.insuredGenderKbn = insuredGenderKbn;
	}

	/**
	 * @return insuredPostNo
	 */
	@Column("insured_post_no")
	public String getInsuredPostNo() {
		return insuredPostNo;
	}

	/**
	 * @param insuredPostNo セットする insuredPostNo
	 */
	public void setInsuredPostNo(String insuredPostNo) {
		this.insuredPostNo = insuredPostNo;
	}

	/**
	 * @return insuredAddCd
	 */
	@Column("insured_add_cd")
	public String getInsuredAddCd() {
		return insuredAddCd;
	}

	/**
	 * @param insuredAddCd セットする insuredAddCd
	 */
	public void setInsuredAddCd(String insuredAddCd) {
		this.insuredAddCd = insuredAddCd;
	}

	/**
	 * @return insuredAddress1
	 */
	@Column("insured_address1")
	public String getInsuredAddress1() {
		return insuredAddress1;
	}

	/**
	 * @param insuredAddress1 セットする insuredAddress1
	 */
	public void setInsuredAddress1(String insuredAddress1) {
		this.insuredAddress1 = insuredAddress1;
	}

	/**
	 * @return insuredAddress2
	 */
	@Column("insured_address2")
	public String getInsuredAddress2() {
		return insuredAddress2;
	}

	/**
	 * @param insuredAddress2 セットする insuredAddress2
	 */
	public void setInsuredAddress2(String insuredAddress2) {
		this.insuredAddress2 = insuredAddress2;
	}

	/**
	 * @return insuredAddress3
	 */
	@Column("insured_address3")
	public String getInsuredAddress3() {
		return insuredAddress3;
	}

	/**
	 * @param insuredAddress3 セットする insuredAddress3
	 */
	public void setInsuredAddress3(String insuredAddress3) {
		this.insuredAddress3 = insuredAddress3;
	}

	/**
	 * @return insuredTel
	 */
	@Column("insured_tel")
	public String getInsuredTel() {
		return insuredTel;
	}

	/**
	 * @param insuredTel セットする insuredTel
	 */
	public void setInsuredTel(String insuredTel) {
		this.insuredTel = insuredTel;
	}

	/**
	 * @return assistFlg
	 */
	@Column("assist_flg")
	public boolean isAssistFlg() {
		return assistFlg;
	}

	/**
	 * @param assistFlg セットする assistFlg
	 */
	public void setAssistFlg(boolean assistFlg) {
		this.assistFlg = assistFlg;
	}

	/**
	 * @return assistType
	 */
	@Column("assist_type")
	public String getAssistType() {
		return assistType;
	}

	/**
	 * @param assistType セットする assistType
	 */
	public void setAssistType(String assistType) {
		this.assistType = assistType;
	}

	/**
	 * @return assistBurdenRatio
	 */
	@Column("assist_burden_ratio")
	public String getAssistBurdenRatio() {
		return assistBurdenRatio;
	}

	/**
	 * @param assistBurdenRatio セットする assistBurdenRatio
	 */
	public void setAssistBurdenRatio(String assistBurdenRatio) {
		this.assistBurdenRatio = assistBurdenRatio;
	}

	/**
	 * @return assistPublicNumber
	 */
	@Column("assist_public_number")
	public String getAssistPublicNumber() {
		return assistPublicNumber;
	}

	/**
	 * @param assistPublicNumber セットする assistPublicNumber
	 */
	public void setAssistPublicNumber(String assistPublicNumber) {
		this.assistPublicNumber = assistPublicNumber;
	}

	/**
	 * @return assistRecipientNumber
	 */
	@Column("assist_recipient_number")
	public String getAssistRecipientNumber() {
		return assistRecipientNumber;
	}

	/**
	 * @param assistRecipientNumber セットする assistRecipientNumber
	 */
	public void setAssistRecipientNumber(String assistRecipientNumber) {
		this.assistRecipientNumber = assistRecipientNumber;
	}

	/**
	 * @return assistLicenseDate
	 */
	@Column("assist_license_date")
	public Timestamp getAssistLicenseDate() {
		return assistLicenseDate;
	}

	/**
	 * @param assistLicenseDate セットする assistLicenseDate
	 */
	public void setAssistLicenseDate(Timestamp assistLicenseDate) {
		this.assistLicenseDate = assistLicenseDate;
	}

	/**
	 * @return assistLimitDate
	 */
	@Column("assist_limit_date")
	public Timestamp getAssistLimitDate() {
		return assistLimitDate;
	}

	/**
	 * @param assistLimitDate セットする assistLimitDate
	 */
	public void setAssistLimitDate(Timestamp assistLimitDate) {
		this.assistLimitDate = assistLimitDate;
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

	public String getInsuranceName() {
		return insuranceName;
	}

	public void setInsuranceName(String insuranceName) {
		this.insuranceName = insuranceName;
	}

	public String getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}

	public String getLinkId() {
		return linkId;
	}

	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}

	public String getRelationshipKbnDsp() {
		return relationshipKbnDsp;
	}

	public void setRelationshipKbnDsp(String relationshipKbnDsp) {
		this.relationshipKbnDsp = relationshipKbnDsp;
	}

	public String getBurdenRatioKbnDsp() {
		return burdenRatioKbnDsp;
	}

	public void setBurdenRatioKbnDsp(String burdenRatioKbnDsp) {
		this.burdenRatioKbnDsp = burdenRatioKbnDsp;
	}

	public String getInsuredGenderKbnDsp() {
		return insuredGenderKbnDsp;
	}

	public void setInsuredGenderKbnDsp(String insuredGenderKbnDsp) {
		this.insuredGenderKbnDsp = insuredGenderKbnDsp;
	}

	public String getInsuredAddCdDsp() {
		return insuredAddCdDsp;
	}

	public void setInsuredAddCdDsp(String insuredAddCdDsp) {
		this.insuredAddCdDsp = insuredAddCdDsp;
	}

	public boolean isImportError() {
		return importError;
	}

	public void setImportError(boolean importError) {
		this.importError = importError;
	}

	public String getCsvOpeKbn() {
		return csvOpeKbn;
	}

	public void setCsvOpeKbn(String csvOpeKbn) {
		this.csvOpeKbn = csvOpeKbn;
	}

	public Timestamp getInsuranceSwitchLastTime() {
		return insuranceSwitchLastTime;
	}

	public void setInsuranceSwitchLastTime(Timestamp insuranceSwitchLastTime) {
		this.insuranceSwitchLastTime = insuranceSwitchLastTime;
	}

	public boolean isInsuranceSwitchFlg() {
		return insuranceSwitchFlg;
	}

	public void setInsuranceSwitchFlg(boolean insuranceSwitchFlg) {
		this.insuranceSwitchFlg = insuranceSwitchFlg;
	}

	public Timestamp getOcrUpdDate() {
		return ocrUpdDate;
	}

	public void setOcrUpdDate(Timestamp ocrUpdDate) {
		this.ocrUpdDate = ocrUpdDate;
	}


}
