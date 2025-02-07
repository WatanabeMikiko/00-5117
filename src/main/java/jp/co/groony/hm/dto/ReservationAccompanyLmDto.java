package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 予約同行者LM DTO
 * @author shirokawa
 */
@Bean(table="reservation_accompany_lm")
public class ReservationAccompanyLmDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1037255068245436752L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * 予約コード
	 */
	private Long reservationCd;

	/**
	 * 予約同行者LM NO
	 */
	private Integer reservationAccompanyLmNo;

	/**
	 * 同行者名（姓）
	 */
	private String ralNameSei;

	/**
	 * 同行者名（名）
	 */
	private String ralNameMei;

	/**
	 * 同行者名フリガナ
	 */
	private String ralFurigana;

	/**
	 * 性別
	 */
	private String ralSex;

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
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return reservationAccompanyLmNo
	 */
	@Column("reservation_accompany_lm_no")
	public Integer getReservationAccompanyLmNo() {
		return reservationAccompanyLmNo;
	}

	/**
	 * @param reservationAccompanyLmNo セットする reservationAccompanyLmNo
	 */
	public void setReservationAccompanyLmNo(Integer reservationAccompanyLmNo) {
		this.reservationAccompanyLmNo = reservationAccompanyLmNo;
	}

	/**
	 * @return ralNameSei
	 */
	@Column("ral_name_sei")
	public String getRalNameSei() {
		return ralNameSei;
	}

	/**
	 * @param ralNameSei セットする ralNameSei
	 */
	public void setRalNameSei(String ralNameSei) {
		this.ralNameSei = ralNameSei;
	}

	/**
	 * @return ralNameMei
	 */
	@Column("ral_name_mei")
	public String getRalNameMei() {
		return ralNameMei;
	}

	/**
	 * @param ralNameMei セットする ralNameMei
	 */
	public void setRalNameMei(String ralNameMei) {
		this.ralNameMei = ralNameMei;
	}

	/**
	 * @return ralFurigana
	 */
	@Column("ral_furigana")
	public String getRalFurigana() {
		return ralFurigana;
	}

	/**
	 * @param ralFurigana セットする ralFurigana
	 */
	public void setRalFurigana(String ralFurigana) {
		this.ralFurigana = ralFurigana;
	}

	/**
	 * @return ralSex
	 */
	@Column("ral_sex")
	public String getRalSex() {
		return ralSex;
	}

	/**
	 * @param ralSex セットする ralSex
	 */
	public void setRalSex(String ralSex) {
		this.ralSex = ralSex;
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
