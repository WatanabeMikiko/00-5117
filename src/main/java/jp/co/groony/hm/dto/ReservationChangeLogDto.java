/**
 *
 */
package jp.co.groony.hm.dto;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 予約変更履歴
 *
 * @author h.ikemoto
 *
 */
@Bean(table="reservation_change_log")
public class ReservationChangeLogDto {

	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer officeCd;
	/**
	 *
	 */
	private String termId;
	/**
	 *
	 */
	private Long reservationCd;
	/**
	 *
	 */
	private Integer reservationChangeLogNo;
	/**
	 *
	 */
	private Timestamp reservationDate;
	/**
	 *
	 */
	private Timestamp reservationStartTime;
	/**
	 *
	 */
	private Timestamp reservationEndTime;
	/**
	 *
	 */
	private String kaiinNo;
	/**
	 *
	 */
	private String kyaNameSei;
	/**
	 *
	 */
	private String kyaNameMei;
	/**
	 *
	 */
	private String tantouId;
	/**
	 *
	 */
	private String tantouName;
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
	private String updUserGen;
	/**
	 *
	 */
	private Timestamp timestamp;
	/**
	 *
	 */
	private String regUserName;
	/**
	 *
	 */
	private Integer operationKbn;
	/**
	 *
	 */
	private String operationTermId;
	/** # 2825 ryu_noguchi add start	 */
	/**
	 * 予約変更履歴メール送信フラグ
	 */
	private Boolean mailSendFlg;
	/** # 2825 ryu_noguchi add end		 */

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
	 * @return reservationChangeLogNo
	 */
	@Column("reservation_change_log_no")
	public Integer getReservationChangeLogNo() {
		return reservationChangeLogNo;
	}

	/**
	 * @param reservationChangeLogNo セットする reservationChangeLogNo
	 */
	public void setReservationChangeLogNo(Integer reservationChangeLogNo) {
		this.reservationChangeLogNo = reservationChangeLogNo;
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
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return kyaNameSei
	 */
	@Column("kya_name_sei")
	public String getKyaNameSei() {
		return kyaNameSei;
	}

	/**
	 * @param kyaNameSei セットする kyaNameSei
	 */
	public void setKyaNameSei(String kyaNameSei) {
		this.kyaNameSei = kyaNameSei;
	}

	/**
	 * @return kyaNameMei
	 */
	@Column("kya_name_mei")
	public String getKyaNameMei() {
		return kyaNameMei;
	}

	/**
	 * @param kyaNameMei セットする kyaNameMei
	 */
	public void setKyaNameMei(String kyaNameMei) {
		this.kyaNameMei = kyaNameMei;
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

	/**
	 * @return regUserName
	 */
	@Column("reg_user_name")
	public String getRegUserName() {
		return regUserName;
	}

	/**
	 * @param regUserName セットする regUserName
	 */
	public void setRegUserName(String regUserName) {
		this.regUserName = regUserName;
	}

	/**
	 * @return operationKbn
	 */
	@Column("operation_kbn")
	public Integer getOperationKbn() {
		return operationKbn;
	}

	/**
	 * @param operationKbn セットする operationKbn
	 */
	public void setOperationKbn(Integer operationKbn) {
		this.operationKbn = operationKbn;
	}

	/**
	 * @return operationTermId
	 */
	public String getOperationTermId() {
		return operationTermId;
	}

	/**
	 * @param operationTermId セットする operationTermId
	 */
	public void setOperationTermId(String operationTermId) {
		this.operationTermId = operationTermId;
	}

	public String getUpdUserGen() {
		return updUserGen;
	}

	public void setUpdUserGen(String updUserGen) {
		this.updUserGen = updUserGen;
	}

	/** # 2825 ryu_noguchi add start	 */
	/**
	 * @return sendMailFlg
	 */
	@Column("mail_send_flg")
	public Boolean getMailSendFlg() {
		return mailSendFlg;
	}
	/**
	 * @param sendMailFlg
	 */
	public void setMailSendFlg(Boolean sendMailFlg) {
		this.mailSendFlg = sendMailFlg;
	}
	/** # 2825 ryu_noguchi add end		 */

}
