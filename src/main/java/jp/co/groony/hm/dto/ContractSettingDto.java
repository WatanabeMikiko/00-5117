package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 契約書設定DTO
 * @author shirokawa
 */
@Bean(table="contract_setting")
public class ContractSettingDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4330406248473529692L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 法人名
	 */
	private String csCorporateName;
	/**
	 * 代表者名
	 */
	private String csRepresentativeName;
	/**
	 * 郵便番号
	 */
	private String csPostNo;
	/**
	 * 住所
	 */
	private String csAddress;
	/**
	 * 電話
	 */
	private String csTel;
	/**
	 * 入会金の有無
	 */
	private boolean csEntranceFeeFlag;
	/**
	 * 前受金保全措置フラグ
	 */
	private boolean csAdvancesConservationFlag;
	/**
	 * 前受金保全措置の内容
	 */
	private String csAdvancesConservationContent;
	/**
	 * 概要書PDFアップロードフラグ
	 */
	private boolean csOutlinePdfUploadFlag;
	/**
	 * 約款のPDFアップロードフラグ
	 */
	private boolean csClausePdfUploadFlag;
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
	 * @return csCorporateName
	 */
	@Column("cs_corporate_name")
	public String getCsCorporateName() {
		return csCorporateName;
	}

	/**
	 * @param csCorporateName セットする csCorporateName
	 */
	public void setCsCorporateName(String csCorporateName) {
		this.csCorporateName = csCorporateName;
	}

	/**
	 * @return csRepresentativeName
	 */
	@Column("cs_representative_name")
	public String getCsRepresentativeName() {
		return csRepresentativeName;
	}

	/**
	 * @param csRepresentativeName セットする csRepresentativeName
	 */
	public void setCsRepresentativeName(String csRepresentativeName) {
		this.csRepresentativeName = csRepresentativeName;
	}

	/**
	 * @return csPostNo
	 */
	@Column("cs_post_no")
	public String getCsPostNo() {
		return csPostNo;
	}

	/**
	 * @param csPostNo セットする csPostNo
	 */
	public void setCsPostNo(String csPostNo) {
		this.csPostNo = csPostNo;
	}

	/**
	 * @return csAddress
	 */
	@Column("cs_address")
	public String getCsAddress() {
		return csAddress;
	}

	/**
	 * @param csAddress セットする csAddress
	 */
	public void setCsAddress(String csAddress) {
		this.csAddress = csAddress;
	}

	/**
	 * @return csTel
	 */
	@Column("cs_tel")
	public String getCsTel() {
		return csTel;
	}

	/**
	 * @param csTel セットする csTel
	 */
	public void setCsTel(String csTel) {
		this.csTel = csTel;
	}

	/**
	 * @return csEntranceFeeFlag
	 */
	@Column("cs_entrance_fee_flag")
	public boolean isCsEntranceFeeFlag() {
		return csEntranceFeeFlag;
	}

	/**
	 * @param csEntranceFeeFlag セットする csEntranceFeeFlag
	 */
	public void setCsEntranceFeeFlag(boolean csEntranceFeeFlag) {
		this.csEntranceFeeFlag = csEntranceFeeFlag;
	}

	/**
	 * @return csAdvancesConservationFlag
	 */
	@Column("cs_advances_conservation_flag")
	public boolean isCsAdvancesConservationFlag() {
		return csAdvancesConservationFlag;
	}

	/**
	 * @param csAdvancesConservationFlag セットする csAdvancesConservationFlag
	 */
	public void setCsAdvancesConservationFlag(boolean csAdvancesConservationFlag) {
		this.csAdvancesConservationFlag = csAdvancesConservationFlag;
	}

	/**
	 * @return csAdvancesConservationContent
	 */
	@Column("cs_advances_conservation_content")
	public String getCsAdvancesConservationContent() {
		return csAdvancesConservationContent;
	}

	/**
	 * @param csAdvancesConservationContent セットする csAdvancesConservationContent
	 */
	public void setCsAdvancesConservationContent(
			String csAdvancesConservationContent) {
		this.csAdvancesConservationContent = csAdvancesConservationContent;
	}

	/**
	 * @return csOutlinePdfUploadFlag
	 */
	@Column("cs_outline_pdf_upload_flag")
	public boolean isCsOutlinePdfUploadFlag() {
		return csOutlinePdfUploadFlag;
	}

	/**
	 * @param csOutlinePdfUploadFlag セットする csOutlinePdfUploadFlag
	 */
	public void setCsOutlinePdfUploadFlag(boolean csOutlinePdfUploadFlag) {
		this.csOutlinePdfUploadFlag = csOutlinePdfUploadFlag;
	}

	/**
	 * @return csClausePdfUploadFlag
	 */
	@Column("cs_clause_pdf_upload_flag")
	public boolean isCsClausePdfUploadFlag() {
		return csClausePdfUploadFlag;
	}

	/**
	 * @param csClausePdfUploadFlag セットする csClausePdfUploadFlag
	 */
	public void setCsClausePdfUploadFlag(boolean csClausePdfUploadFlag) {
		this.csClausePdfUploadFlag = csClausePdfUploadFlag;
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
