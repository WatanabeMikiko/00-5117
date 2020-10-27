/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 仮予約DTO
 * @author mcea-yamada
 *
 */
@Bean(table="tentative_reservation")
public class TentativeReservationDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 7491153535629603041L;

	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/

	/**
	 * 仮予約番号
	 */
	private Long tReservationCd;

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
	private String termId;

	/**
	 * メール内容
	 */
	private String mailText;

	/**
	 * 顧客名称
	 */
	private String kokyakuName;

	/**
	 * 顧客名称（姓）
	 */
	private String kokyakuLastName;

	/**
	 * 顧客名称（名）
	 */
	private String kokyakuFirstName;

	/**
	 * 顧客名称ふりがな
	 */
	private String kokyakuFurigana;

	/**
	 * 予約年月日
	 */
	private Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	private Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	private Timestamp reservationEndTime;

	/**
	 * 担当者ID
	 */
	private String tantouId;

	/**
	 * 削除フラグ
	 */
	private Boolean deleteFlag;

	/**
	 * データ区分
	 */
	private String dataKbn;

	/**
	 * キャンセルフラグ
	 */
	private Boolean cancelFlag;

	/**
	 * キャンセルメール内容
	 */
	private String cancelMailText;

	/**
	 * 予約番号
	 */
	private String tReservationNo;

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
	private Timestamp updDate;

	/*-------------------------------------------------------*/
	/*-	メソッド											-*/
	/*-------------------------------------------------------*/
	/**
	 * @return tReservationCd
	 */
	@Column("t_reservation_cd")
	public Long gettReservationCd() {
		return tReservationCd;
	}

	/**
	 * @param tReservationCd セットする tReservationCd
	 */
	public void settReservationCd(Long tReservationCd) {
		this.tReservationCd = tReservationCd;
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
	 * @return mailText
	 */
	@Column("mail_text")
	public String getMailText() {
		return mailText;
	}

	/**
	 * @param mailText セットする mailText
	 */
	public void setMailText(String mailText) {
		this.mailText = mailText;
	}

	/**
	 * @return kokyakuName
	 */
	@Column("kokyaku_name")
	public String getKokyakuName() {
		return kokyakuName;
	}

	/**
	 * @param kokyakuName セットする kokyakuName
	 */
	public void setKokyakuName(String kokyakuName) {
		this.kokyakuName = kokyakuName;
	}

	/**
	 * @return reservationDate
	 */
	@Column("reservation_date")
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return reservationStartTime
	 */
	@Column("reservation_start_time")
	public Timestamp getReservationStartTime() {
		return reservationStartTime;
	}

	/**
	 * @param reservationStartTime セットする reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	/**
	 * @return reservationEndTime
	 */
	@Column("reservation_end_time")
	public Timestamp getReservationEndTime() {
		return reservationEndTime;
	}

	/**
	 * @param reservationEndTime セットする reservationEndTime
	 */
	public void setReservationEndTime(Timestamp reservationEndTime) {
		this.reservationEndTime = reservationEndTime;
	}

	/**
	 * @return tantouId
	 */
	@Column("tantou_id")
	public String getTantouId() {
		return tantouId;
	}

	/**
	 * @param tantouId セットする tantouId
	 */
	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	/**
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public Boolean getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag セットする deleteFlag
	 */
	public void setDeleteFlag(Boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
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
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return dataKbn
	 */
	@Column("data_kbn")
	public String getDataKbn() {
		return dataKbn;
	}

	/**
	 * @param dataKbn セットする dataKbn
	 */
	public void setDataKbn(String dataKbn) {
		this.dataKbn = dataKbn;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return kokyakuLastName
	 */
	@Column("kya_last_name")
	public String getKokyakuLastName() {
		return kokyakuLastName;
	}

	/**
	 * @param kokyakuLastName セットする kokyakuLastName
	 */
	public void setKokyakuLastName(String kokyakuLastName) {
		this.kokyakuLastName = kokyakuLastName;
	}

	/**
	 * @return kokyakuFirstName
	 */
	@Column("kya_first_name")
	public String getKokyakuFirstName() {
		return kokyakuFirstName;
	}

	/**
	 * @param kokyakuFirstName セットする kokyakuFirstName
	 */
	public void setKokyakuFirstName(String kokyakuFirstName) {
		this.kokyakuFirstName = kokyakuFirstName;
	}

	/**
	 * @return kokyakuFurigana
	 */
	@Column("kya_furigana")
	public String getKokyakuFurigana() {
		return kokyakuFurigana;
	}

	/**
	 * @param kokyakuFurigana セットする kokyakuFurigana
	 */
	public void setKokyakuFurigana(String kokyakuFurigana) {
		this.kokyakuFurigana = kokyakuFurigana;
	}

	/**
	 * @return cancelFlag
	 */
	@Column("cancel_flag")
	public Boolean getCancelFlag() {
		return cancelFlag;
	}

	/**
	 * @param cancelFlag セットする cancelFlag
	 */
	public void setCancelFlag(Boolean cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	/**
	 * @return cancelMailText
	 */
	@Column("cancel_mail_text")
	public String getCancelMailText() {
		return cancelMailText;
	}

	/**
	 * @param cancelMailText セットする cancelMailText
	 */
	public void setCancelMailText(String cancelMailText) {
		this.cancelMailText = cancelMailText;
	}

	/**
	 * @return tReservationNo
	 */
	@Column("t_reservation_no")
	public String gettReservationNo() {
		return tReservationNo;
	}

	/**
	 * @param tReservationNo セットする tReservationNo
	 */
	public void settReservationNo(String tReservationNo) {
		this.tReservationNo = tReservationNo;
	}
}
