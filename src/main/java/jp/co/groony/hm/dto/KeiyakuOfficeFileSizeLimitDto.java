/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 店舗ファイル容量制限（契約報告）
 *
 * @author h.ikemoto
 *
 */
@Bean(table="keiyaku_office_file_size_limit")
public class KeiyakuOfficeFileSizeLimitDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -2841709549313672699L;
	/**
	 * 契約報告コード
	 */
	private Integer khCd;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * ファイル容量制限サイズ(byte)
	 */
	private Long sizeLimit;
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

	//以下、DB項目以外

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 編集前ファイル容量制限サイズ
	 */
	private Long preSizeLimit;

	/**
	 * @return khCd
	 */
	@Column("kh_cd")
	public Integer getKhCd() {
		return khCd;
	}

	/**
	 * @param khCd セットする khCd
	 */
	public void setKhCd(Integer khCd) {
		this.khCd = khCd;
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
	 * @return sizeLimit
	 */
	@Column("size_limit")
	public Long getSizeLimit() {
		return sizeLimit;
	}

	/**
	 * @param sizeLimit セットする sizeLimit
	 */
	public void setSizeLimit(Long sizeLimit) {
		this.sizeLimit = sizeLimit;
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

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return preSizeLimit
	 */
	public Long getPreSizeLimit() {
		return preSizeLimit;
	}

	/**
	 * @param preSizeLimit セットする preSizeLimit
	 */
	public void setPreSizeLimit(Long preSizeLimit) {
		this.preSizeLimit = preSizeLimit;
	}

}
