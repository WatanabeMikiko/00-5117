/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * LiveMembers お知らせ 公開顧客
 *
 * @author h.ikemoto
 *
 */
@Bean(table="reservation_oshirase_kokyaku")
public class ReservationOshiraseKokyakuDto implements Serializable, Cloneable {

	/**
	 *
	 */
	private static final long serialVersionUID = 9029692863429625281L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer reservationOshiraseId;
	/**
	 *
	 */
	private Integer kokyakuCd;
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
	 * push通知結果
	 */
	private String pushResults;

	/**
	 * push通知日時
	 */
	private Timestamp pushDate;


//DB以外
	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 *
	 */
	private String kyaNameCut;

	/**
	 *
	 */
	private String kyaMailAddress;

	/**
	 *
	 */
	private String kyaCutAddressDsp;

	/**
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 電話番号
	 */
	private String kyaTel1;

	/**
	 * 携帯電話番号
	 */
	private String kyaMTel1;

	/**
	 * Firebase Cloud Messaging トークン
	 */
	private String fcmToken;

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
	 * @return reservationOshiraseId
	 */
	@Column("reservation_oshirase_id")
	public Integer getReservationOshiraseId() {
		return reservationOshiraseId;
	}

	/**
	 * @param reservationOshiraseId セットする reservationOshiraseId
	 */
	public void setReservationOshiraseId(Integer reservationOshiraseId) {
		this.reservationOshiraseId = reservationOshiraseId;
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
	 * @return kyaNameCut
	 */
	public String getKyaNameCut() {
		return kyaNameCut;
	}

	/**
	 * @param kyaNameCut セットする kyaNameCut
	 */
	public void setKyaNameCut(String kyaNameCut) {
		this.kyaNameCut = kyaNameCut;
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
	 * @return kyaCutAddressDsp
	 */
	public String getKyaCutAddressDsp() {
		return kyaCutAddressDsp;
	}

	/**
	 * @param kyaCutAddressDsp セットする kyaCutAddressDsp
	 */
	public void setKyaCutAddressDsp(String kyaCutAddressDsp) {
		this.kyaCutAddressDsp = kyaCutAddressDsp;
	}

	/**
	 * @return kyaSex
	 */
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex セットする kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return kyaTel1
	 */
	public String getKyaTel1() {
		return kyaTel1;
	}

	/**
	 * @param kyaTel1 セットする kyaTel1
	 */
	public void setKyaTel1(String kyaTel1) {
		this.kyaTel1 = kyaTel1;
	}

	/**
	 * @return kyaMTel1
	 */
	public String getKyaMTel1() {
		return kyaMTel1;
	}

	/**
	 * @param kyaMTel1 セットする kyaMTel1
	 */
	public void setKyaMTel1(String kyaMTel1) {
		this.kyaMTel1 = kyaMTel1;
	}

	/**
	 * @return pushResults
	 */
	public String getPushResults() {
		return pushResults;
	}

	/**
	 * @param pushResults セットする pushResults
	 */
	public void setPushResults(String pushResults) {
		this.pushResults = pushResults;
	}

	/**
	 * @return pushDate
	 */
	public Timestamp getPushDate() {
		return pushDate;
	}

	/**
	 * @param pushDate セットする pushDate
	 */
	public void setPushDate(Timestamp pushDate) {
		this.pushDate = pushDate;
	}

	/**
	 * @return fcmToken
	 */
	public String getFcmToken() {
		return fcmToken;
	}

	/**
	 * @param fcmToken セットする fcmToken
	 */
	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
	}

}
