/**
 * 一時会員用予約 Dto
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 一時会員用予約 Dto
 *
 * @author abe
 *
 */
@Bean(table="temporary_reservation")
public class TemporaryReservationDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -7617828230752044033L;
	/**
	 * 一時会員予約番号
	 */
	private Integer temporaryNo;
	/**
	 * 一時会員区分
	 */
	private String temporaryKbn;
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * オフィスコード
	 */
	private Integer officeCd;
	/**
	 * 会員メールアドレス
	 */
	private String kyaMailAddress;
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
	 * 作業時間
	 */
	private Timestamp reservationWorkTime;
	/**
	 * 担当者ID
	 */
	private String tantouId;
	/**
	 * 担当者名
	 */
	private String tantouName;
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
	 * @return temporaryNo
	 */
	@Column("temporary_no")
	public Integer getTemporaryNo() {
		return temporaryNo;
	}

	/**
	 * @param temporaryNo セットする temporaryNo
	 */
	public void setTemporaryNo(Integer temporaryNo) {
		this.temporaryNo = temporaryNo;
	}

	/**
	 * @return temporaryKbn
	 */
	@Column("temporary_kbn")
	public String getTemporaryKbn() {
		return temporaryKbn;
	}

	/**
	 * @param temporaryKbn セットする temporaryKbn
	 */
	public void setTemporaryKbn(String temporaryKbn) {
		this.temporaryKbn = temporaryKbn;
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
	 * @return reservationWorkTime
	 */
	@Column("reservation_work_time")
	public Timestamp getReservationWorkTime() {
		return reservationWorkTime;
	}

	/**
	 * @param reservationWorkTime セットする reservationWorkTime
	 */
	public void setReservationWorkTime(Timestamp reservationWorkTime) {
		this.reservationWorkTime = reservationWorkTime;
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
	 * @return tantouName
	 */
	@Column("tantou_name")
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName セットする tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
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
