/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * hpb 予約 dto
 * HPBサーバーと同期させる予約情報を保持するためのものです。
 * @author Amit
 *
 */
@Bean(table = "hpb_reservation")
public class HPBReservationDto implements Serializable {

	/**
	 * serialVersionUID 
	 */
	private static final long serialVersionUID = -4229575666883993432L;


	/**
	 * ID
	 */
	private Integer id;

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
	 * 予約コード
	 */
	private Long reservationCd;

	/**
	 * 端末ID
	 */
	private String hpbReservationId;
	
	/**
	 * sync status whether already synced or not
	 */
	private Integer hpbSyncKbn;

	/**
	 * update date time
	 */
	private Timestamp timestamp;

	/**
	 * sync date
	 */
	private Timestamp hpbSyncDate;

	/**
	 * reservation up date in their server
	 */
	private Timestamp hpbReservationUpDate;

	// reservation minutes time diference between the start time and end time of the
	// resercation
	private String reservationMinutes;

	/**
	 * reservation start time
	 */
	private Timestamp reservationStartTime;

	/**
	 * reservation start time
	 */
	private Timestamp reservationEndTime;

	/**
	 * error message
	 */
	private String errorMessage;

	/**
	 * whether reservation has been cancelled
	 */
	private boolean deleteFlg;

	/**
	 * error delete flag
	 */
	private boolean errorDeleteFlg;

	/**
	 * Retry cnt
	 */
	private Integer retryCnt;

	/**
	 * 営業所名
	 */
	private String ofName;
	
	/**
	 * 連携ID
	 */
	private String cooperationId;

	/**
	 * 予約年月日
	 */
	private Timestamp reservationDate;

	/**
	 * ユーザ名
	 */
	private String haUserName;

	/**
	 * ユーザ名
	 */
	private String haUserId;

	/**
	 * ユーザ名
	 */
	private String kyaName;

	/**
	 * 公開会員番号
	 */
	private String kyaPublicKaiinNo;

	private String hpbStaffId;

	private String goodsNames;

	// json string for reservation staff details
	private String reservationStaffDetails;
	
	//this is the error date when an error is saved, this date is updated
	private Timestamp hpbErrorDate;

	@Override
	public HPBReservationDto clone() {
		HPBReservationDto cloneDto = new HPBReservationDto();
		cloneDto.id = this.id;
		cloneDto.companyCd = this.companyCd;
		cloneDto.officeCd = this.officeCd;
		cloneDto.termId = this.termId;
		cloneDto.reservationCd = this.reservationCd;
		cloneDto.hpbReservationId = this.hpbReservationId;
		cloneDto.hpbSyncKbn = this.hpbSyncKbn;
		cloneDto.timestamp = this.timestamp;
		cloneDto.hpbSyncDate = this.hpbSyncDate;
		cloneDto.hpbReservationUpDate = this.hpbReservationUpDate;
		cloneDto.reservationMinutes = this.reservationMinutes;
		cloneDto.reservationStartTime = this.reservationStartTime;
		cloneDto.reservationEndTime = this.reservationEndTime;
		cloneDto.errorMessage = this.errorMessage;
		cloneDto.deleteFlg = this.deleteFlg;
		cloneDto.errorDeleteFlg = this.errorDeleteFlg;
		cloneDto.retryCnt = this.retryCnt;
		cloneDto.ofName = this.ofName;
		cloneDto.cooperationId = this.cooperationId;
		cloneDto.reservationDate = this.reservationDate;
		cloneDto.haUserName = this.haUserName;
		cloneDto.haUserId = this.haUserId;
		cloneDto.kyaName = this.kyaName;
		cloneDto.kyaPublicKaiinNo = this.kyaPublicKaiinNo;
		cloneDto.hpbStaffId = this.hpbStaffId;
		cloneDto.goodsNames = this.goodsNames;
		cloneDto.hpbErrorDate = this.hpbErrorDate;
		return cloneDto;
	}

	/**
	 * @return id
	 */
	@Column("id")
	public Integer getId() {
		return id;
	}

	/**
	 * @param id 設定する id
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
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
	 * @param officeCd 設定する officeCd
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
	 * @param termId 設定する termId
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
	 * @param reservationCd 設定する reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return hpbReservationId
	 */
	@Column("hpb_reservation_id")
	public String getHpbReservationId() {
		return hpbReservationId;
	}

	/**
	 * @param hpbReservationId 設定する hpbReservationId
	 */
	public void setHpbReservationId(String hpbReservationId) {
		this.hpbReservationId = hpbReservationId;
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
	 * @return hpbReservationUpDate
	 */
	@Column("hpb_reservation_up_date")
	public Timestamp getHpbReservationUpDate() {
		return hpbReservationUpDate;
	}

	/**
	 * @param hpbReservationUpDate 設定する hpbReservationUpDate
	 */
	public void setHpbReservationUpDate(Timestamp hpbReservationUpDate) {
		this.hpbReservationUpDate = hpbReservationUpDate;
	}

	/**
	 * @return hpbSyncDate
	 */
	@Column("hpb_sync_date")
	public Timestamp getHpbSyncDate() {
		return hpbSyncDate;
	}

	/**
	 * @param hpbSyncDate 設定する hpbSyncDate
	 */
	public void setHpbSyncDate(Timestamp hpbSyncDate) {
		this.hpbSyncDate = hpbSyncDate;
	}

	/**
	 * @return deleteFlg
	 */
	@Column("delete_flg")
	public boolean isDeleteFlg() {
		return deleteFlg;
	}

	/**
	 * @param deleteFlg セットする deleteFlg
	 */
	public void setDeleteFlg(boolean deleteFlg) {
		this.deleteFlg = deleteFlg;
	}

	/**
	 * @return errorDeleteFlg
	 */
	@Column("error_delete_flg")
	public boolean isErrorDeleteFlg() {
		return errorDeleteFlg;
	}

	/**
	 * @param errorDeleteFlg セットする errorDeleteFlg
	 */
	public void setErrorDeleteFlg(boolean errorDeleteFlg) {
		this.errorDeleteFlg = errorDeleteFlg;
	}

	/**
	 * @return errorMessage
	 */
	@Column("error_message")
	public String getErrorMessage() {
		return errorMessage;
	}

	/**
	 * @param errorMessage 設定する errorMessage
	 */
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	/**
	 * @return reservationMinutes
	 */
	public String getReservationMinutes() {
		return this.reservationMinutes;
	}

	/**
	 * @param reservationMinutes 設定する reservationMinutes
	 */
	public void setReservationMinutes(String reservationMinutes) {
		this.reservationMinutes = reservationMinutes;
	}

	/**
	 * @return reservationStartTime
	 */
	public Timestamp getReservationStartTime() {
		return reservationStartTime;
	}

	/**
	 * @param reservationStartTime 設定する reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	/**
	 * @return hpbSyncKbn
	 */
	@Column("hpb_sync_kbn")
	public Integer getHpbSyncKbn() {
		return hpbSyncKbn;
	}

	/**
	 * @param syncKbn 設定する syncKbn
	 */
	public void setHpbSyncKbn(Integer hpbSyncKbn) {
		this.hpbSyncKbn = hpbSyncKbn;
	}

	/**
	 * get reservation start time
	 */
	public Timestamp getReservationEndTime() {
		return reservationEndTime;
	}

	/**
	 * set reservation end time
	 */
	public void setReservationEndTime(Timestamp reservationEndTime) {
		this.reservationEndTime = reservationEndTime;
	}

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
	 * @return cooperationId
	 */
	@Column("cooperation_id")
	public String getCooperationId() {
		return cooperationId;
	}
	
	/**
	 * @param cooperationId 設定する cooperationId
	 */
	public void setCooperationId(String cooperationId) {
		this.cooperationId = cooperationId;
	}

	/**
	 * @return reservationDate
	 */
	@Column("reservation_date")
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate 設定する reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return hpb staff id
	 */
	@Column("hpb_staff_id")
	public String getHpbStaffId() {
		return hpbStaffId;
	}

	/**
	 * @param hpbStaffId 設定する hpbStaffId
	 */
	public void setHpbStaffId(String hpbStaffId) {
		this.hpbStaffId = hpbStaffId;
	}

	/**
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName 設定する kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return kyaPublicKaiinNo
	 */
	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	/**
	 * @param kyaPublicKaiinNo セットする kyaPublicKaiinNo
	 */
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	}

	/**
	 * @return retryCnt
	 */
	@Column("retry_cnt")
	public Integer getRetryCnt() {
		return retryCnt;
	}

	/**
	 * @param retryCnt 設定する retryCnt
	 */
	public void setRetryCnt(Integer retryCnt) {
		this.retryCnt = retryCnt;
	}

	// getter for the list of goods names for reservations
	@Column("goods_names")
	public String getGoodsNames() {
		return this.goodsNames;
	}

	public void setGoodsNames(String goodsNames) {
		this.goodsNames = goodsNames;
	}

	public String getReservationStaffDetails() {
		return this.reservationStaffDetails;
	}

	public void setReservationStaffDetails(String reservationStaffDetails) {
		this.reservationStaffDetails = reservationStaffDetails;
	}
	
	/**
	 * @return error date
	 */
	@Column("hpb_error_date")
	public Timestamp getHpbErrorDate()
	{
		return this.hpbErrorDate;
	}
	
	public void setHpbErrorDate(Timestamp hpbErrorDate)
	{
		this.hpbErrorDate = hpbErrorDate;
	}
	
}
