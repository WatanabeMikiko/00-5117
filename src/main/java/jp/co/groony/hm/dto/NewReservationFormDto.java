/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 新規予約フォーム
 *
 * @author h.ikemoto
 *
 */
@Bean(table="new_reservation_form")
public class NewReservationFormDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2866715011825768912L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer formNo;
	/**
	 *
	 */
	private String formTitle;
	/**
	 *
	 */
	private String regUser;
	/**
	 *
	 */
	private Timestamp regDate;
	/**
	 *
	 */
	private String updUser;
	/**
	 *
	 */
	private Timestamp timestamp;


	/**
	 * 同意文タイトル
	 */
	private String agreementTitle;

	/**
	 * 同意文
	 */
	private String agreementText;

	/**
	 * 同意書ファイルURL
	 */
	private String agreementUrl;

	/**
	 * フォームタイトル画像（ファイル名）
	 */
	private String formTitleImage;


//以下DB以外

	/**
	 * 削除フラグ
	 */
	private boolean delflg;

	/**
	 * 商品名
	 */
	private String goodsNames;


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
	 * @return formNo
	 */
	@Column("form_no")
	public Integer getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo セットする formNo
	 */
	public void setFormNo(Integer formNo) {
		this.formNo = formNo;
	}

	/**
	 * @return formTitle
	 */
	@Column("form_title")
	public String getFormTitle() {
		return formTitle;
	}

	/**
	 * @param formTitle セットする formTitle
	 */
	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public boolean isDelflg() {
		return delflg;
	}

	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	public String getAgreementTitle() {
		return agreementTitle;
	}

	public void setAgreementTitle(String agreementTitle) {
		this.agreementTitle = agreementTitle;
	}

	public String getAgreementText() {
		return agreementText;
	}

	public void setAgreementText(String agreementText) {
		this.agreementText = agreementText;
	}

	public String getAgreementUrl() {
		return agreementUrl;
	}

	public void setAgreementUrl(String agreementUrl) {
		this.agreementUrl = agreementUrl;
	}

	public String getFormTitleImage() {
		return formTitleImage;
	}

	public void setFormTitleImage(String formTitleImage) {
		this.formTitleImage = formTitleImage;
	}

	public String getGoodsNames() {
		return goodsNames;
	}

	public void setGoodsNames(String goodsNames) {
		this.goodsNames = goodsNames;
	}

}
