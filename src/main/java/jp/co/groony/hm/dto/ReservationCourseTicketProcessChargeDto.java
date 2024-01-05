/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * コースチケット商品工程施術担当者（予約時）
 *
 * @author h.ikemoto
 *
 */
@Bean(table = "reservation_course_ticket_process_charge")
public class ReservationCourseTicketProcessChargeDto implements Serializable, Cloneable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3120074875225910403L;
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
	private Integer reservationCd;
	/**
	 * 販売済コースチケット番号
	 */
	private Integer salesCourseTicketsNo;
	/**
	 * 回目
	 */
	private Integer salesRoundNo;
	/**
	 * 販売済コースチケットオフィスコード
	 */
	private Integer salesCourseTicketsOfficeCd;
	/**
	 * 販売済コースチケット端末ID
	 */
	private String salesCourseTicketsTermId;
	/**
	 * 商品ID
	 */
	private String goodsId;
	/**
	 * 工程ID
	 */
	private Integer processId;
	/**
	 * 工程名称
	 */
	private String processName;
	/**
	 * 施術担当者ID
	 */
	private String processHaUserId;
	/**
	 * 施術担当者名
	 */
	private String processHaUserName;
	/**
	 * 分配余り付与フラグ
	 */
	private boolean rpcPowerFlg;
	/**
	 * 売上分配
	 */
	private Integer rpcSaleProceeds;
	/**
	 * 作業ポイント
	 */
	private Float rpcWorkPoint;
	/**
	 * 削除フラグ
	 */
	private boolean rpcDeleteFlg;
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
	 * 予約明細コード
	 */
	private Integer reservationDetailsCd;
	/**
	 * コースチケット商品工程施術担当者連番
	 */
	private Integer reservationCourseTicketProcessChargeNo;
	/**
	 * 予約登録時工程詳細の表示順序
	 */
	private Integer rpcMasterDispOrder;
	/**
	 * 予約登録時工程詳細の金額分配率
	 */
	private Integer rpcMasterMoneyDivision;
	/**
	 * 予約登録時工程詳細の作業ポイント
	 */
	private Integer rpcMasterWorkPoint;
	/**
	 * 予約登録時工程詳細の金額分配率区分（1:円、2:%）
	 */
	private Integer rpcMasterMoneyDivisionKbn;

	/**
	 * 施術時間リスト
	 */
	private TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto;

	/**
	 * 表示用施術時間 非DB項目
	 */
	private String dispTreatmentTime;

	@Override
	public ReservationCourseTicketProcessChargeDto clone() {

		ReservationCourseTicketProcessChargeDto result = null;

		try {
			result = (ReservationCourseTicketProcessChargeDto) super.clone();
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
	public Integer getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Integer reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return the salesCourseTicketsNo
	 */
	public Integer getSalesCourseTicketsNo() {
		return salesCourseTicketsNo;
	}

	/**
	 * @param salesCourseTicketsNo the salesCourseTicketsNo to set
	 */
	public void setSalesCourseTicketsNo(Integer salesCourseTicketsNo) {
		this.salesCourseTicketsNo = salesCourseTicketsNo;
	}

	/**
	 * @return the salesRoundNo
	 */
	public Integer getSalesRoundNo() {
		return salesRoundNo;
	}

	/**
	 * @param salesRoundNo the salesRoundNo to set
	 */
	public void setSalesRoundNo(Integer salesRoundNo) {
		this.salesRoundNo = salesRoundNo;
	}

	/**
	 * @return the salesCourseTicketsOfficeCd
	 */
	public Integer getSalesCourseTicketsOfficeCd() {
		return salesCourseTicketsOfficeCd;
	}

	/**
	 * @param salesCourseTicketsOfficeCd the salesCourseTicketsOfficeCd to set
	 */
	public void setSalesCourseTicketsOfficeCd(Integer salesCourseTicketsOfficeCd) {
		this.salesCourseTicketsOfficeCd = salesCourseTicketsOfficeCd;
	}

	/**
	 * @return the salesCourseTicketsTermId
	 */
	public String getSalesCourseTicketsTermId() {
		return salesCourseTicketsTermId;
	}

	/**
	 * @param salesCourseTicketsTermId the salesCourseTicketsTermId to set
	 */
	public void setSalesCourseTicketsTermId(String salesCourseTicketsTermId) {
		this.salesCourseTicketsTermId = salesCourseTicketsTermId;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId セットする goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * @return processId
	 */
	@Column("process_id")
	public Integer getProcessId() {
		return processId;
	}

	/**
	 * @param processId セットする processId
	 */
	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	/**
	 * @return processName
	 */
	@Column("process_name")
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param processName セットする processName
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getProcessHaUserId() {
		return processHaUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setProcessHaUserId(String processHaUserId) {
		this.processHaUserId = processHaUserId;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getProcessHaUserName() {
		return processHaUserName;
	}

	/**
	 * @param haUserName セットする haUserName
	 */
	public void setProcessHaUserName(String processHaUserName) {
		this.processHaUserName = processHaUserName;
	}

	/**
	 * @return rpcPowerFlg
	 */
	@Column("rpc_power_flg")
	public boolean isRpcPowerFlg() {
		return rpcPowerFlg;
	}

	/**
	 * @param rpcPowerFlg セットする rpcPowerFlg
	 */
	public void setRpcPowerFlg(boolean rpcPowerFlg) {
		this.rpcPowerFlg = rpcPowerFlg;
	}

	/**
	 * @return rpcSaleProceeds
	 */
	@Column("rpc_sale_proceeds")
	public Integer getRpcSaleProceeds() {
		return rpcSaleProceeds;
	}

	/**
	 * @param rpcSaleProceeds セットする rpcSaleProceeds
	 */
	public void setRpcSaleProceeds(Integer rpcSaleProceeds) {
		this.rpcSaleProceeds = rpcSaleProceeds;
	}

	/**
	 * @return rpcWorkPoint
	 */
	@Column("rpc_work_point")
	public Float getRpcWorkPoint() {
		return rpcWorkPoint;
	}

	/**
	 * @param rpcWorkPoint セットする rpcWorkPoint
	 */
	public void setRpcWorkPoint(Float rpcWorkPoint) {
		this.rpcWorkPoint = rpcWorkPoint;
	}

	/**
	 * @return rpcDeleteFlg
	 */
	@Column("rpc_delete_flg")
	public boolean isRpcDeleteFlg() {
		return rpcDeleteFlg;
	}

	/**
	 * @param rpcDeleteFlg セットする rpcDeleteFlg
	 */
	public void setRpcDeleteFlg(boolean rpcDeleteFlg) {
		this.rpcDeleteFlg = rpcDeleteFlg;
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
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return reservationDetailsCd
	 */
	@Column("reservation_details_cd")
	public Integer getReservationDetailsCd() {
		return reservationDetailsCd;
	}

	/**
	 * @param reservationDetailsCd セットする reservationDetailsCd
	 */
	public void setReservationDetailsCd(Integer reservationDetailsCd) {
		this.reservationDetailsCd = reservationDetailsCd;
	}

	/**
	 * @return reservationCourseTicketProcessChargeNo
	 */
	@Column("reservation_course_ticket_process_charge_no")
	public Integer getReservationCourseTicketProcessChargeNo() {
		return reservationCourseTicketProcessChargeNo;
	}

	/**
	 * @param reservationCourseTicketProcessChargeNo セットする
	 *                                               reservationCourseTicketProcessChargeNo
	 */
	public void setReservationCourseTicketProcessChargeNo(Integer reservationCourseTicketProcessChargeNo) {
		this.reservationCourseTicketProcessChargeNo = reservationCourseTicketProcessChargeNo;
	}

	/**
	 * @return rpcMasterDispOrder
	 */
	@Column("rpc_master_disp_order")
	public Integer getRpcMasterDispOrder() {
		return rpcMasterDispOrder;
	}

	/**
	 * @param rpcMasterDispOrder セットする rpcMasterDispOrder
	 */
	public void setRpcMasterDispOrder(Integer rpcMasterDispOrder) {
		this.rpcMasterDispOrder = rpcMasterDispOrder;
	}

	/**
	 * @return rpcMasterMoneyDivision
	 */
	@Column("rpc_master_money_division")
	public Integer getRpcMasterMoneyDivision() {
		return rpcMasterMoneyDivision;
	}

	/**
	 * @param rpcMasterMoneyDivision セットする rpcMasterMoneyDivision
	 */
	public void setRpcMasterMoneyDivision(Integer rpcMasterMoneyDivision) {
		this.rpcMasterMoneyDivision = rpcMasterMoneyDivision;
	}

	/**
	 * @return rpcMasterWorkPoint
	 */
	@Column("rpc_master_work_point")
	public Integer getRpcMasterWorkPoint() {
		return rpcMasterWorkPoint;
	}

	/**
	 * @param rpcMasterWorkPoint セットする rpcMasterWorkPoint
	 */
	public void setRpcMasterWorkPoint(Integer rpcMasterWorkPoint) {
		this.rpcMasterWorkPoint = rpcMasterWorkPoint;
	}

	/**
	 * @return rpcMasterMoneyDivisionKbn
	 */
	@Column("rpc_master_money_division_kbn")
	public Integer getRpcMasterMoneyDivisionKbn() {
		return rpcMasterMoneyDivisionKbn;
	}

	/**
	 * @param rpcMasterMoneyDivisionKbn セットする rpcMasterMoneyDivisionKbn
	 */
	public void setRpcMasterMoneyDivisionKbn(Integer rpcMasterMoneyDivisionKbn) {
		this.rpcMasterMoneyDivisionKbn = rpcMasterMoneyDivisionKbn;
	}

	/**
	 * @return treatmentTimeCourseTicketProcessDto
	 */
	public TreatmentTimeCourseTicketProcessDto getTreatmentTimeCourseTicketProcessDto() {
		return treatmentTimeCourseTicketProcessDto;
	}

	/**
	 * @param treatmentTimeCourseTicketProcessDto セットする
	 *                                            treatmentTimeCourseTicketProcessDto
	 */
	public void setTreatmentTimeCourseTicketProcessDto(
			TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto) {
		this.treatmentTimeCourseTicketProcessDto = treatmentTimeCourseTicketProcessDto;
	}

	/**
	 *
	 * @return dispTreatmentTime
	 */
	public String getDispTreatmentTime() {
		return dispTreatmentTime;
	}

	/**
	 * dispTreatmentTime セットする dispTreatmentTime
	 * 
	 * @param dispTreatmentTime
	 */
	public void setDispTreatmentTime(String dispTreatmentTime) {
		this.dispTreatmentTime = dispTreatmentTime;
	}
}
