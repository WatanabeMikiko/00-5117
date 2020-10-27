/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="mail_rejection_kokyaku")
public class MailRejectionKokyakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -2330635025505784058L;

	/**
	 *
	 */
	private int companyCd;

	/**
	 *
	 */
	private int mgNo;

	/**
	 *
	 */
	private int kokyakuCd;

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
	 * 電話番号
	 */
	private String kyaMTelDsp;

	/**
	 * 住所
	 */
	private String kyaAddressDsp;

	/**
	 * メールアドレス
	 */
	private String kyaMailAddress;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 解除日
	 */
	private Timestamp mgRegDate;

	/**
	 * 顧客区分
	 */
	private String kyaKbn;


	/**
	 * @return mgNo
	 */
	@Column("mg_no")
	public int getMgNo() {
		return mgNo;
	}

	/**
	 * @param mgNo 設定する mgNo
	 */
	public void setMgNo(int mgNo) {
		this.mgNo = mgNo;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public int getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(int kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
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
	 * @param regDate 設定する regDate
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
	 * @param updUser 設定する updUser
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return companyCd
	 */
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return kyaMTelDsp
	 */
	public String getKyaMTelDsp() {
		return kyaMTelDsp;
	}

	/**
	 * @param kyaMTelDsp セットする kyaMTelDsp
	 */
	public void setKyaMTelDsp(String kyaMTelDsp) {
		this.kyaMTelDsp = kyaMTelDsp;
	}

	/**
	 * @return kyaAddressDsp
	 */
	public String getKyaAddressDsp() {
		return kyaAddressDsp;
	}

	/**
	 * @param kyaAddressDsp セットする kyaAddressDsp
	 */
	public void setKyaAddressDsp(String kyaAddressDsp) {
		this.kyaAddressDsp = kyaAddressDsp;
	}

	/**
	 * @return kyaMailAddress
	 */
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
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return mgRegDate
	 */
	public Timestamp getMgRegDate() {
		return mgRegDate;
	}

	/**
	 * @param mgRegDate セットする mgRegDate
	 */
	public void setMgRegDate(Timestamp mgRegDate) {
		this.mgRegDate = mgRegDate;
	}

	/**
	 * @return kyaKbn
	 */
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

}
