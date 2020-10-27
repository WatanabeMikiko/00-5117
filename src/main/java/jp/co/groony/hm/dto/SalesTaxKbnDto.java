/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 売上税区分テーブルDTO
 *
 * @author kyoya
 *
 */
@Bean(table = "sales_tax_kbn")
public class SalesTaxKbnDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3608081352925538925L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 売上区分
	 */
	private String salesKbn;

	/**
	 * 税区分
	 */
	private String taxKbn;

	/**
	 * 同期日時
	 */
	private Timestamp syncKeyDate;

	/**
	 * 同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
	 */
	private String syncKbn;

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
	 * @return salesKbn
	 */
	@Column("sales_kbn")
	public String getSalesKbn() {
		return salesKbn;
	}

	/**
	 * @param salesKbn セットする salesKbn
	 */
	public void setSalesKbn(String salesKbn) {
		this.salesKbn = salesKbn;
	}

	/**
	 * @return taxKbn
	 */
	@Column("tax_kbn")
	public String getTaxKbn() {
		return taxKbn;
	}

	/**
	 * @param taxKbn セットする taxKbn
	 */
	public void setTaxKbn(String taxKbn) {
		this.taxKbn = taxKbn;
	}

	/**
	 * @return syncKeyDate
	 */
	@Column("sync_key_date")
	public Timestamp getSyncKeyDate() {
		return syncKeyDate;
	}

	/**
	 * @param syncKeyDate セットする syncKeyDate
	 */
	public void setSyncKeyDate(Timestamp syncKeyDate) {
		this.syncKeyDate = syncKeyDate;
	}

	/**
	 * @return syncKbn
	 */
	@Column("sync_kbn")
	public String getSyncKbn() {
		return syncKbn;
	}

	/**
	 * @param syncKbn セットする syncKbn
	 */
	public void setSyncKbn(String syncKbn) {
		this.syncKbn = syncKbn;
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

	/*----------------------------------------------*/
	/* 表示項目等									*/
	/*----------------------------------------------*/

	/**
	 * オフィス名
	 */
	private String ofName;

	/**
	 * @return ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * 税区分（技術）
	 */
	private String taxKbnTech;

	/**
	 * @return taxKbnTech
	 */
	@Column("tax_kbn_tech")
	public String getTaxKbnTech() {
		return taxKbnTech;
	}

	/**
	 * @param taxKbnTech 設定する taxKbnTech
	 */
	public void setTaxKbnTech(String taxKbnTech) {
		this.taxKbnTech = taxKbnTech;
	}

	/**
	 * 税区分（店販）
	 */
	private String taxKbnSell;

	/**
	 * @return taxKbnSell
	 */
	@Column("tax_kbn_sell")
	public String getTaxKbnSell() {
		return taxKbnSell;
	}

	/**
	 * @param taxKbnSell 設定する taxKbnSell
	 */
	public void setTaxKbnSell(String taxKbnSell) {
		this.taxKbnSell = taxKbnSell;
	}

}
