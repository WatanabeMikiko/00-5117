/**
 * 
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 仕入先DTO
 * @author shirokawa
 */
@Bean(table="supplier")
public class SupplierDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7119232587158540997L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 仕入先コード
	 */
	private Integer supplierCd;
	/**
	 * 仕入先名
	 */
	private String supplierName;
	/**
	 * 仕入先名フリガナ
	 */
	private String supplierNameKana;
	/**
	 * 電話番号
	 */
	private String supplierTel;
	/**
	 * FAX番号
	 */
	private String supplierFax;
	/**
	 * メールアドレス
	 */
	private String supplierMailAddress;
	/**
	 * 住所
	 */
	private String supplierAddress;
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

	//表示項目等
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	/**
	 * 商品で使用されているフラグ
	 */
	private boolean goodsUseFlg;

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
	 * @return supplierCd
	 */
	@Column("supplier_cd")
	public Integer getSupplierCd() {
		return supplierCd;
	}

	/**
	 * @param supplierCd セットする supplierCd
	 */
	public void setSupplierCd(Integer supplierCd) {
		this.supplierCd = supplierCd;
	}

	/**
	 * @return supplierName
	 */
	@Column("supplier_name")
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * @param supplierName セットする supplierName
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * @return supplierNameKana
	 */
	@Column("supplier_name_kana")
	public String getSupplierNameKana() {
		return supplierNameKana;
	}

	/**
	 * @param supplierNameKana セットする supplierNameKana
	 */
	public void setSupplierNameKana(String supplierNameKana) {
		this.supplierNameKana = supplierNameKana;
	}

	/**
	 * @return supplierTel
	 */
	@Column("supplier_tel")
	public String getSupplierTel() {
		return supplierTel;
	}

	/**
	 * @param supplierTel セットする supplierTel
	 */
	public void setSupplierTel(String supplierTel) {
		this.supplierTel = supplierTel;
	}

	/**
	 * @return supplierFax
	 */
	@Column("supplier_fax")
	public String getSupplierFax() {
		return supplierFax;
	}

	/**
	 * @param supplierFax セットする supplierFax
	 */
	public void setSupplierFax(String supplierFax) {
		this.supplierFax = supplierFax;
	}

	/**
	 * @return supplierMailAddress
	 */
	@Column("supplier_mail_address")
	public String getSupplierMailAddress() {
		return supplierMailAddress;
	}

	/**
	 * @param supplierMailAddress セットする supplierMailAddress
	 */
	public void setSupplierMailAddress(String supplierMailAddress) {
		this.supplierMailAddress = supplierMailAddress;
	}

	/**
	 * @return supplierAddress
	 */
	@Column("supplier_address")
	public String getSupplierAddress() {
		return supplierAddress;
	}

	/**
	 * @param supplierAddress セットする supplierAddress
	 */
	public void setSupplierAddress(String supplierAddress) {
		this.supplierAddress = supplierAddress;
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
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return goodsUseFlg
	 */
	public boolean isGoodsUseFlg() {
		return goodsUseFlg;
	}

	/**
	 * @param goodsUseFlg セットする goodsUseFlg
	 */
	public void setGoodsUseFlg(boolean goodsUseFlg) {
		this.goodsUseFlg = goodsUseFlg;
	}

}
