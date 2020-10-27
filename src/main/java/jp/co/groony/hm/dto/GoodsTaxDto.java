/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 *	商品個別消費税DTO
 *
 * @author kyoya
 */
@Bean(table="goods_tax")
public class GoodsTaxDto implements Serializable {


	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1459847418226020836L;

	/**
	 * 商品個別消費税コード
	 */
	private Integer goodsTaxCd;

	/**
	 * 商品個別消費税名称
	 */
	private String goodsTaxName;

	/**
	 * 商品個別消費税率
	 */
	private Float goodsTaxRate;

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
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 軽減税率フラグ
	 */
	private boolean vatReliefFlag;

	/**
	 * @return goodsTaxCd
	 */
	@Column("goods_tax_cd")
	public Integer getGoodsTaxCd() {
		return goodsTaxCd;
	}

	/**
	 * @param goodsTaxCd セットする goodsTaxCd
	 */
	public void setGoodsTaxCd(Integer goodsTaxCd) {
		this.goodsTaxCd = goodsTaxCd;
	}

	/**
	 * @return goodsTaxName
	 */
	@Column("goods_tax_name")
	public String getGoodsTaxName() {
		return goodsTaxName;
	}

	/**
	 * @param goodsTaxName セットする goodsTaxName
	 */
	public void setGoodsTaxName(String goodsTaxName) {
		this.goodsTaxName = goodsTaxName;
	}

	/**
	 * @return goodsTax
	 */
	@Column("goods_tax_rate")
	public Float getGoodsTaxRate() {
		return goodsTaxRate;
	}

	/**
	 * @param goodsTax セットする goodsTax
	 */
	public void setGoodsTaxRate(Float goodsTaxRate) {
		this.goodsTaxRate = goodsTaxRate;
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
	 * @return vatReliefFlag
	 */
	@Column("vat_relief_flag")
	public boolean isVatReliefFlag() {
		return vatReliefFlag;
	}

	/**
	 * @param vatReliefFlag セットする vatReliefFlag
	 */
	public void setVatReliefFlag(boolean vatReliefFlag) {
		this.vatReliefFlag = vatReliefFlag;
	}
}