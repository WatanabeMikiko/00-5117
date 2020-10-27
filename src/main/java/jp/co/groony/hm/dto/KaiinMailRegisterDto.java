/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 会員メール登録Dto
 * @author shirokawa
 *
 */
@Bean(table="kaiin_mail_register")
public class KaiinMailRegisterDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7207448198525513231L;

	/**
	 * 会員メール登録番号
	 */
	private Integer kaiinMailRegisterNo;
	/**
	 * 会員メール登録区分
	 */
	private String kaiinMailRegisterKbn;
	/**
	 * メールアドレス
	 */
	private String kyaMailAddress;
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
	private String salTermId;
	/**
	 * レシート番号
	 */
	private Integer salesNo;
	/**
	 * 顧客名（姓）
	 */
	private String kyaNameSei;
	/**
	 * 顧客名（名）
	 */
	private String kyaNameMei;
	/**
	 * フリガナ
	 */
	private String kyaFurigana;
	/**
	 * パスワード
	 */
	private String kyaPass;
	/**
	 * 会員番号
	 */
	private String kyaKaiinNo;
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
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 生年月日
	 */
	private Date kyaBirthday;

	/**
	 * 電話番号
	 */
	private String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	private String kyaMTel1;

	/**
	 * 郵便番号
	 */
	private String kyaPostNo1;

	/**
	 * 都道府県
	 */
	private String kyaAddCd;

	/**
	 * 住所１(市・区)
	 */
	private String kyaAddress1;

	/**
	 * 住所２(番地)
	 */
	private String kyaAddress2;

	/**
	 * 住所３(アパート・マンション)
	 */
	private String kyaAddress3;

//	/**
//	 * メールアドレス区分
//	 */
//	private String makKbn;


	/**
	 * @return kaiinMailRegisterNo
	 */
	@Column("kaiin_mail_register_no")
	public Integer getKaiinMailRegisterNo() {
		return kaiinMailRegisterNo;
	}

	/**
	 * @param kaiinMailRegisterNo セットする kaiinMailRegisterNo
	 */
	public void setKaiinMailRegisterNo(Integer kaiinMailRegisterNo) {
		this.kaiinMailRegisterNo = kaiinMailRegisterNo;
	}

	/**
	 * @return kaiinMailRegisterKbn
	 */
	@Column("kaiin_mail_register_kbn")
	public String getKaiinMailRegisterKbn() {
		return kaiinMailRegisterKbn;
	}

	/**
	 * @param kaiinMailRegisterKbn セットする kaiinMailRegisterKbn
	 */
	public void setKaiinMailRegisterKbn(String kaiinMailRegisterKbn) {
		this.kaiinMailRegisterKbn = kaiinMailRegisterKbn;
	}

	/**
	 * @return kyaMailAddress
	 */
	@Column("kya_mail_address")
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress セットする kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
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
	 * @return salTermId
	 */
	@Column("sal_term_id")
	public String getSalTermId() {
		return salTermId;
	}

	/**
	 * @param salTermId セットする salTermId
	 */
	public void setSalTermId(String salTermId) {
		this.salTermId = salTermId;
	}

	/**
	 * @return salesNo
	 */
	@Column("sales_no")
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return kyaNameSei
	 */
	@Column("kya_name_sei")
	public String getKyaNameSei() {
		return kyaNameSei;
	}

	/**
	 * @param kyaNameSei セットする kyaNameSei
	 */
	public void setKyaNameSei(String kyaNameSei) {
		this.kyaNameSei = kyaNameSei;
	}

	/**
	 * @return kyaNameMei
	 */
	@Column("kya_name_mei")
	public String getKyaNameMei() {
		return kyaNameMei;
	}

	/**
	 * @param kyaNameMei セットする kyaNameMei
	 */
	public void setKyaNameMei(String kyaNameMei) {
		this.kyaNameMei = kyaNameMei;
	}

	/**
	 * @return kyaFurigana
	 */
	@Column("kya_furigana")
	public String getKyaFurigana() {
		return kyaFurigana;
	}

	/**
	 * @param kyaFurigana セットする kyaFurigana
	 */
	public void setKyaFurigana(String kyaFurigana) {
		this.kyaFurigana = kyaFurigana;
	}

	/**
	 * @return kyaPass
	 */
	@Column("kya_pass")
	public String getKyaPass() {
		return kyaPass;
	}

	/**
	 * @param kyaPass セットする kyaPass
	 */
	public void setKyaPass(String kyaPass) {
		this.kyaPass = kyaPass;
	}

	/**
	 * @return kyaKaiinNo
	 */
	@Column("kya_kaiin_no")
	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	/**
	 * @param kyaKaiinNo セットする kyaKaiinNo
	 */
	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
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

	@Column("kya_sex")
	public String getKyaSex() {
		return kyaSex;
	}

	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	@Column("kya_birthday")
	public Date getKyaBirthday() {
		return kyaBirthday;
	}

	public void setKyaBirthday(Date kyaBirthday) {
		this.kyaBirthday = kyaBirthday;
	}

	@Column("kya_tel1")
	public String getKyaTel1() {
		return kyaTel1;
	}

	public void setKyaTel1(String kyaTel1) {
		this.kyaTel1 = kyaTel1;
	}

	@Column("kya_m_tel1")
	public String getKyaMTel1() {
		return kyaMTel1;
	}

	public void setKyaMTel1(String kyaMTel1) {
		this.kyaMTel1 = kyaMTel1;
	}

	@Column("kya_post_no1")
	public String getKyaPostNo1() {
		return kyaPostNo1;
	}

	public void setKyaPostNo1(String kyaPostNo1) {
		this.kyaPostNo1 = kyaPostNo1;
	}

	@Column("kya_add_cd")
	public String getKyaAddCd() {
		return kyaAddCd;
	}

	public void setKyaAddCd(String kyaAddCd) {
		this.kyaAddCd = kyaAddCd;
	}

	@Column("kya_address1")
	public String getKyaAddress1() {
		return kyaAddress1;
	}

	public void setKyaAddress1(String kyaAddress1) {
		this.kyaAddress1 = kyaAddress1;
	}

	@Column("kya_address2")
	public String getKyaAddress2() {
		return kyaAddress2;
	}

	public void setKyaAddress2(String kyaAddress2) {
		this.kyaAddress2 = kyaAddress2;
	}

	@Column("kya_address3")
	public String getKyaAddress3() {
		return kyaAddress3;
	}

	public void setKyaAddress3(String kyaAddress3) {
		this.kyaAddress3 = kyaAddress3;
	}

//	@Column("mak_kbn")
//	public String getMakKbn() {
//		return makKbn;
//	}
//
//	public void setMakKbn(String makKbn) {
//		this.makKbn = makKbn;
//	}

}
