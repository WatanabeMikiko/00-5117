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
@Bean(table="reservation_specific_equipment")
public class ReservationSpecificEquipmentDto implements Serializable, Cloneable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8462490150889296155L;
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
	private String gdsGoodsId;
	/**
	 *
	 */
	private Integer equipmentId;
	/**
	 *
	 */
	private Integer gseSerialNumber;
	/**
	 *
	 */
	private Timestamp rseStartTime;
	/**
	 *
	 */
	private Timestamp rseEndTime;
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
	private Timestamp updDate;
	/**
	 *
	 */
	private Timestamp reservationDate;
	/**
	 *
	 */
	private Boolean rseDeleteFlag;
	/**
	 *
	 */
	private Boolean rseCompletedFlag;
	/**
	 *
	 */
	private Integer reservationSpecificEquipmentCd;

	/**
	 * 機材名
	 */
	private String rseEquipmentName;

	/**
	 * 機材名略称
	 */
	private String rseEquipmentNameShort;

	/**
	 * 予約明細コード
	 */
	private Long reservationDetailsCd;

	/**
	 * 販売チケット番号
	 */
	private Integer salesCourseTicketsNo;

	/**
	 * コースチケット施術回数
	 */
	private Integer roundNo;

	/**
	 * 店舗ごと機材数量
	 */
	private Integer seqEquipmentQuantity;


//以下DB以外の項目

	/**
	 * 同時使用数
	 */
	private Integer sameTime;

	/**
	 * 使用時間変更画面でアラートOKしたらtrue
	 */
	private boolean reserveAlertOKFlg;
	
	/**
	 * smmftOfficeCd
	 */
	private Integer smmftOfficeCd;
	
	/**
	 * smmftTermId
	 */
	private String smmftTermId;
	
	/**
	 * smmftSmmfgNo
	 */
	private Integer smmftSmmfgNo;
	
	/**
	 * smmftRegistKbn
	 */
	private String smmftRegistKbn;
	/**
	 * smmftSmmfpNo
	 */
	private Integer smmftSmmfpNo;
	/**
	 * smmftSmmftNo
	 */
	private Integer smmftSmmftNo;
	/**
	 * smmftOrgRoundNo
	 */
	private Integer smmftOrgRoundNo;

	/*-------------------------------------------------------*/
	/*-	予約表で使用する項目								-*/
	/*-------------------------------------------------------*/
	/**
	 * 表示ライン
	 */
	private Integer dispLine;

	/**
	 * 予約顧客名
	 */
	private String equipmentKyaName;

	/**
	 * 予約時間（開始から終了までの時間（分単位で設定））
	 */
	private Integer reservationMinute;

	/**
	 * 営業開始時間を基準にした相対予約開始時間（分単位で設定）
	 */
	private Integer relativeStartMinute;

	/**
	 * LiveMembers予約
	 */
	private boolean rseManagerRegFlg;

	/**
	 * 再来店
	 */
	private Integer rseKviVisitCount;

	/**
	 * 指名
	 */
	private boolean rseNominateFlg;



	@Override
	public ReservationSpecificEquipmentDto clone() {

		ReservationSpecificEquipmentDto result = null;

		try {
			result = (ReservationSpecificEquipmentDto) super.clone();
        } catch (CloneNotSupportedException cnse) {
        	//
        }
        return result;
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
	 * @return gdsGoodsId
	 */
	@Column("gds_goods_id")
	public String getGdsGoodsId() {
		return gdsGoodsId;
	}

	/**
	 * @param gdsGoodsId セットする gdsGoodsId
	 */
	public void setGdsGoodsId(String gdsGoodsId) {
		this.gdsGoodsId = gdsGoodsId;
	}

	/**
	 * @return equipmentId
	 */
	@Column("equipment_id")
	public Integer getEquipmentId() {
		return equipmentId;
	}

	/**
	 * @param equipmentId セットする equipmentId
	 */
	public void setEquipmentId(Integer equipmentId) {
		this.equipmentId = equipmentId;
	}

	/**
	 * @return gseSerialNumber
	 */
	@Column("gse_serial_number")
	public Integer getGseSerialNumber() {
		return gseSerialNumber;
	}

	/**
	 * @param gseSerialNumber セットする gseSerialNumber
	 */
	public void setGseSerialNumber(Integer gseSerialNumber) {
		this.gseSerialNumber = gseSerialNumber;
	}

	/**
	 * @return rseStartTime
	 */
	@Column("rse_start_time")
	public Timestamp getRseStartTime() {
		return rseStartTime;
	}

	/**
	 * @param rseStartTime セットする rseStartTime
	 */
	public void setRseStartTime(Timestamp rseStartTime) {
		this.rseStartTime = rseStartTime;
	}

	/**
	 * @return rseEndTime
	 */
	@Column("rse_end_time")
	public Timestamp getRseEndTime() {
		return rseEndTime;
	}

	/**
	 * @param rseEndTime セットする rseEndTime
	 */
	public void setRseEndTime(Timestamp rseEndTime) {
		this.rseEndTime = rseEndTime;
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
	 * @return rseDeleteFlag
	 */
	@Column("rse_delete_flag")
	public Boolean getRseDeleteFlag() {
		return rseDeleteFlag;
	}

	/**
	 * @param rseDeleteFlag セットする rseDeleteFlag
	 */
	public void setRseDeleteFlag(Boolean rseDeleteFlag) {
		this.rseDeleteFlag = rseDeleteFlag;
	}

	/**
	 * @return rseCompletedFlag
	 */
	@Column("rse_completed_flag")
	public Boolean getRseCompletedFlag() {
		return rseCompletedFlag;
	}

	/**
	 * @param rseCompletedFlag セットする rseCompletedFlag
	 */
	public void setRseCompletedFlag(Boolean rseCompletedFlag) {
		this.rseCompletedFlag = rseCompletedFlag;
	}

	/**
	 * @return reservationSpecificEquipmentCd
	 */
	@Column("reservation_specific_equipment_cd")
	public Integer getReservationSpecificEquipmentCd() {
		return reservationSpecificEquipmentCd;
	}

	/**
	 * @param reservationSpecificEquipmentCd セットする reservationSpecificEquipmentCd
	 */
	public void setReservationSpecificEquipmentCd(
			Integer reservationSpecificEquipmentCd) {
		this.reservationSpecificEquipmentCd = reservationSpecificEquipmentCd;
	}

	/**
	 * @return rseEquipmentName
	 */
	@Column("rse_equipment_name")
	public String getRseEquipmentName() {
		return rseEquipmentName;
	}

	/**
	 * @param rseEquipmentName セットする rseEquipmentName
	 */
	public void setRseEquipmentName(String rseEquipmentName) {
		this.rseEquipmentName = rseEquipmentName;
	}

	/**
	 * @return rseEquipmentNameShort
	 */
	@Column("rse_equipment_name_short")
	public String getRseEquipmentNameShort() {
		return rseEquipmentNameShort;
	}

	/**
	 * @param rseEquipmentNameShort セットする rseEquipmentNameShort
	 */
	public void setRseEquipmentNameShort(String rseEquipmentNameShort) {
		this.rseEquipmentNameShort = rseEquipmentNameShort;
	}

	/**
	 * @return reservationDetailsCd
	 */
	@Column("reservation_details_cd")
	public Long getReservationDetailsCd() {
		return reservationDetailsCd;
	}

	/**
	 * @param reservationDetailsCd セットする reservationDetailsCd
	 */
	public void setReservationDetailsCd(Long reservationDetailsCd) {
		this.reservationDetailsCd = reservationDetailsCd;
	}

	/**
	 * @return salesCourseTicketsNo
	 */
	@Column("sales_course_tickets_no")
	public Integer getSalesCourseTicketsNo() {
		return salesCourseTicketsNo;
	}

	/**
	 * @param salesCourseTicketsNo セットする salesCourseTicketsNo
	 */
	public void setSalesCourseTicketsNo(Integer salesCourseTicketsNo) {
		this.salesCourseTicketsNo = salesCourseTicketsNo;
	}

	/**
	 * @return roundNo
	 */
	@Column("round_no")
	public Integer getRoundNo() {
		return roundNo;
	}

	/**
	 * @param roundNo セットする roundNo
	 */
	public void setRoundNo(Integer roundNo) {
		this.roundNo = roundNo;
	}

	/**
	 * @return seqEquipmentQuantity
	 */
	public Integer getSeqEquipmentQuantity() {
		return seqEquipmentQuantity;
	}

	/**
	 * @param seqEquipmentQuantity セットする seqEquipmentQuantity
	 */
	public void setSeqEquipmentQuantity(Integer seqEquipmentQuantity) {
		this.seqEquipmentQuantity = seqEquipmentQuantity;
	}

	/**
	 * @return dispLine
	 */
	public Integer getDispLine() {
		return dispLine;
	}

	/**
	 * @param dispLine セットする dispLine
	 */
	public void setDispLine(Integer dispLine) {
		this.dispLine = dispLine;
	}

	/**
	 * @return equipmentKyaName
	 */
	public String getEquipmentKyaName() {
		return equipmentKyaName;
	}

	/**
	 * @param equipmentKyaName セットする equipmentKyaName
	 */
	public void setEquipmentKyaName(String equipmentKyaName) {
		this.equipmentKyaName = equipmentKyaName;
	}

	/**
	 * @return reservationMinute
	 */
	public Integer getReservationMinute() {
		return reservationMinute;
	}

	/**
	 * @param reservationMinute セットする reservationMinute
	 */
	public void setReservationMinute(Integer reservationMinute) {
		this.reservationMinute = reservationMinute;
	}

	/**
	 * @return relativeStartMinute
	 */
	public Integer getRelativeStartMinute() {
		return relativeStartMinute;
	}

	/**
	 * @param relativeStartMinute セットする relativeStartMinute
	 */
	public void setRelativeStartMinute(Integer relativeStartMinute) {
		this.relativeStartMinute = relativeStartMinute;
	}

	/**
	 * @return rseManagerRegFlg
	 */
	public boolean isRseManagerRegFlg() {
		return rseManagerRegFlg;
	}

	/**
	 * @param rseManagerRegFlg セットする rseManagerRegFlg
	 */
	public void setRseManagerRegFlg(boolean rseManagerRegFlg) {
		this.rseManagerRegFlg = rseManagerRegFlg;
	}

	/**
	 * @return rseKviVisitCount
	 */
	public Integer getRseKviVisitCount() {
		return rseKviVisitCount;
	}

	/**
	 * @param rseKviVisitCount セットする rseKviVisitCount
	 */
	public void setRseKviVisitCount(Integer rseKviVisitCount) {
		this.rseKviVisitCount = rseKviVisitCount;
	}

	/**
	 * @return rseNominateFlg
	 */
	public boolean isRseNominateFlg() {
		return rseNominateFlg;
	}

	/**
	 * @param rseNominateFlg セットする rseNominateFlg
	 */
	public void setRseNominateFlg(boolean rseNominateFlg) {
		this.rseNominateFlg = rseNominateFlg;
	}

	/**
	 * @return sameTime
	 */
	public Integer getSameTime() {
		return sameTime;
	}

	/**
	 * @param sameTime セットする sameTime
	 */
	public void setSameTime(Integer sameTime) {
		this.sameTime = sameTime;
	}

	/**
	 * @return reserveAlertOKFlg
	 */
	public boolean isReserveAlertOKFlg() {
		return reserveAlertOKFlg;
	}

	/**
	 * @param reserveAlertOKFlg セットする reserveAlertOKFlg
	 */
	public void setReserveAlertOKFlg(boolean reserveAlertOKFlg) {
		this.reserveAlertOKFlg = reserveAlertOKFlg;
	}

	/**
	 * @return the smmftOfficeCd
	 */
	@Column("smmft_office_cd")
	public Integer getSmmftOfficeCd() {
		return smmftOfficeCd;
	}

	/**
	 * @param smmftOfficeCd the smmftOfficeCd to set
	 */
	public void setSmmftOfficeCd(Integer smmftOfficeCd) {
		this.smmftOfficeCd = smmftOfficeCd;
	}

	/**
	 * @return the smmftTermId
	 */
	@Column("smmft_term_id")
	public String getSmmftTermId() {
		return smmftTermId;
	}

	/**
	 * @param smmftTermId the smmftTermId to set
	 */
	public void setSmmftTermId(String smmftTermId) {
		this.smmftTermId = smmftTermId;
	}

	/**
	 * @return the smmftSmmfgNo
	 */
	@Column("smmft_smmfg_no")
	public Integer getSmmftSmmfgNo() {
		return smmftSmmfgNo;
	}

	/**
	 * @param smmftSmmfgNo the smmftSmmfgNo to set
	 */
	public void setSmmftSmmfgNo(Integer smmftSmmfgNo) {
		this.smmftSmmfgNo = smmftSmmfgNo;
	}

	/**
	 * @return the smmftRegistKbn
	 */
	@Column("smmft_regist_kbn")
	public String getSmmftRegistKbn() {
		return smmftRegistKbn;
	}

	/**
	 * @param smmftRegistKbn the smmftRegistKbn to set
	 */
	public void setSmmftRegistKbn(String smmftRegistKbn) {
		this.smmftRegistKbn = smmftRegistKbn;
	}

	/**
	 * @return the smmftSmmfpNo
	 */
	@Column("smmft_smmfp_no")
	public Integer getSmmftSmmfpNo() {
		return smmftSmmfpNo;
	}

	/**
	 * @param smmftSmmfpNo the smmftSmmfpNo to set
	 */
	public void setSmmftSmmfpNo(Integer smmftSmmfpNo) {
		this.smmftSmmfpNo = smmftSmmfpNo;
	}

	/**
	 * @return the smmftSmmftNo
	 */
	@Column("smmft_smmft_no")
	public Integer getSmmftSmmftNo() {
		return smmftSmmftNo;
	}

	/**
	 * @param smmftSmmftNo the smmftSmmftNo to set
	 */
	public void setSmmftSmmftNo(Integer smmftSmmftNo) {
		this.smmftSmmftNo = smmftSmmftNo;
	}

	/**
	 * @return the smmftOrgRoundNo
	 */
	@Column("smmft_org_round_no")
	public Integer getSmmftOrgRoundNo() {
		return smmftOrgRoundNo;
	}

	/**
	 * @param smmftOrgRoundNo the smmftOrgRoundNo to set
	 */
	public void setSmmftOrgRoundNo(Integer smmftOrgRoundNo) {
		this.smmftOrgRoundNo = smmftOrgRoundNo;
	}
}
