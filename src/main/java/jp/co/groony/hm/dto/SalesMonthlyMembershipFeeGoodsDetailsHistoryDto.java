package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_goods_details_history")
public class SalesMonthlyMembershipFeeGoodsDetailsHistoryDto implements Serializable {

	/**
	 * serial id
	 */
	private static final long serialVersionUID = 3716904927873991870L;
	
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
	 * 月会費No (0:サーバ登録)
	 */
	private Integer smmfgNo;
	
	/**
	 * 回目
	 */
	private Integer roundNo;
	
	/**
	 * 履歴No
	 */
	public Integer smmfgdhNo;
	
	/**
	 * 施術名称
	 */
	public String smmfgName;
	
	/**
	 * 施術工程略称
	 */
	public String abbreviateSmmfgName;
	
	/**
	 * 施術時間 (分)
	 */
	public Integer workingMins;
	
	/**
	 * 売上金額 (0:未使用、1:利用済)
	 */
	public Integer saleProceeds;
	
	/**
	 * 利用済み区分
	 */
	public Integer usedKbn;
	
	/**
	 * 利用した店舗コード
	 */
	public Integer usedOfficeCd;
	
	/**
	 * 利用した端末ID
	 */
	public String usedTermId;
	
	/**
	 * 利用したレシート番号
	 */
	public Integer usedSalesNo;
	
	/**
	 * 予約した店舗コード
	 */
	public Integer reserveOfficeCd;
	
	/**
	 * 予約した端末ID
	 */
	public String reserveTermId;
	
	/**
	 * 予約コード
	 */
	public Long reservationCd;
	
	/**
	 * 計上時ステータス
	 */
	private Integer status;	
	
	/**
	 * 取消処理日
	 */
	public Date cancelProcDate;
	
	/**
	 * レコード区分
	 */
	private Integer recordKbn;	
	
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
	 * updUserName
	 */
	public String updUserName;
	
	/**
	 * 最低施術間隔（日数）
	 */
	private Integer medicalIntervalDays;
	
	/**
	 *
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
	 *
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
	 *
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
	 *
	 * @return smmfgNo
	 */
	@Column("smmfg_no")
	public Integer getSmmfgNo() {
		return smmfgNo;
	}

	/**
	 * @param smmfgNo 設定する smmfgNo
	 */
	public void setSmmfgNo(Integer smmfgNo) {
		this.smmfgNo = smmfgNo;
	}

	/**
	 *
	 * @return roundNo
	 */
	@Column("round_no")
	public Integer getRoundNo() {
		return roundNo;
	}

	/**
	 * @param roundNo 設定する roundNo
	 */
	public void setRoundNo(Integer roundNo) {
		this.roundNo = roundNo;
	}

	/**
	 *
	 * @return smmfgdhNo
	 */
	@Column("smmfgdh_no")
	public Integer getSmmfgdh_no() {
		return smmfgdhNo;
	}

	/**
	 * @param smmfgdhNo 設定する smmfgdhNo
	 */
	public void setSmmfgdh_no(Integer smmfgdhNo) {
		this.smmfgdhNo = smmfgdhNo;
	}

	/**
	 *
	 * @return smmfgName
	 */
	@Column("smmfg_name")
	public String getSmmfgName() {
		return smmfgName;
	}

	/**
	 * @param smmfgName 設定する smmfgName
	 */
	public void setSmmfgName(String smmfgName) {
		this.smmfgName = smmfgName;
	}

	/**
	 *
	 * @return abbreviateSmmfgName
	 */
	@Column("abbreviate_smmfg_name")
	public String getAbbreviateSmmfgName() {
		return abbreviateSmmfgName;
	}

	/**
	 * @param abbreviateSmmfgName 設定する abbreviateSmmfgName
	 */
	public void setAbbreviateSmmfgName(String abbreviateSmmfgName) {
		this.abbreviateSmmfgName = abbreviateSmmfgName;
	}
	
	/**
	 *
	 * @return smmfgdhNo
	 */
	@Column("smmfgdh_no")
	public Integer getSmmfgdhNo() {
		return smmfgdhNo;
	}

	/**
	 * @param smmfgdhNo 設定する smmfgdhNo
	 */
	public void setSmmfgdhNo(Integer smmfgdhNo) {
		this.smmfgdhNo = smmfgdhNo;
	}

	/**
	 *
	 * @return workingMins
	 */
	@Column("working_mins")
	public Integer getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins 設定する workingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
	}
	
	/**
	 *
	 * @return saleProceeds
	 */
	@Column("sale_proceeds")
	public Integer getSaleProceeds() {
		return saleProceeds;
	}

	/**
	 * @param saleProceeds 設定する saleProceeds
	 */
	public void setSaleProceeds(Integer saleProceeds) {
		this.saleProceeds = saleProceeds;
	}

	/**
	 *
	 * @return usedKbn
	 */
	@Column("used_kbn")
	public Integer getUsedKbn() {
		return usedKbn;
	}

	/**
	 * @param usedKbn 設定する usedKbn
	 */
	public void setUsedKbn(Integer usedKbn) {
		this.usedKbn = usedKbn;
	}
	
	/**
	 *
	 * @return usedOfficeCd
	 */
	@Column("usedOffice_cd")
	public Integer getUsedOfficeCd() {
		return usedOfficeCd;
	}

	/**
	 * @param usedOfficeCd 設定する usedOfficeCd
	 */
	public void setUsedOfficeCd(Integer usedOfficeCd) {
		this.usedOfficeCd = usedOfficeCd;
	}

	/**
	 *
	 * @return usedTermId
	 */
	@Column("used_term_id")
	public String getUsedTermId() {
		return usedTermId;
	}

	/**
	 * @param usedTermId 設定する usedTermId
	 */
	public void setUsedTermId(String usedTermId) {
		this.usedTermId = usedTermId;
	}

	/**
	 *
	 * @return usedSalesNo
	 */
	@Column("used_sales_no")
	public Integer getUsedSalesNo() {
		return usedSalesNo;
	}

	/**
	 * @param usedSalesNo 設定する usedSalesNo
	 */
	public void setUsedSalesNo(Integer usedSalesNo) {
		this.usedSalesNo = usedSalesNo;
	}

	/**
	 *
	 * @return reserveOfficeCd
	 */
	@Column("reserve_office_cd")
	public Integer getReserveOfficeCd() {
		return reserveOfficeCd;
	}

	
	/**
	 * @param reserveOfficeCd 設定する reserveOfficeCd
	 */
	public void setReserveOfficeCd(Integer reserveOfficeCd) {
		this.reserveOfficeCd = reserveOfficeCd;
	}

	/**
	 *
	 * @return reserveTermId
	 */
	@Column("reserve_term_id")
	public String getReserveTermId() {
		return reserveTermId;
	}

	/**
	 * @param reserveTermId 設定する reserveTermId
	 */
	public void setReserveTermId(String reserveTermId) {
		this.reserveTermId = reserveTermId;
	}

	/**
	 *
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
	 *
	 * @return status
	 */
	@Column("status")
	public Integer getStatus() {
		return status;
	}

	/**
	 * @param status 設定する status
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}
	
	/**
	 *
	 * @return cancelProcDate
	 */
	@Column("cancel_proc_date")
	public Date getCancelProcDate() {
		return cancelProcDate;
	}

	/**
	 * @param cancelProcDate 設定する cancelProcDate
	 */
	public void setCancelProcDate(Date cancelProcDate) {
		this.cancelProcDate = cancelProcDate;
	}

	/**
	 *
	 * @return recordKbn
	 */
	@Column("record_kbn")
	public Integer getRecordKbn() {
		return recordKbn;
	}

	/**
	 * @param recordKbn 設定する recordKbn
	 */
	public void setRecordKbn(Integer recordKbn) {
		this.recordKbn = recordKbn;
	}

	/**
	 *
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
	 *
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
	 *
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
	 *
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
	 *
	 * @return updUserName
	 */
	@Column("upd_user_name")
	public String getUpdUserName() {
		return updUserName;
	}

	public void setUpdUserName(String updUserName) {
		this.updUserName = updUserName;
	}
	
	/**
	 * @return medicalIntervalDays
	 */
	@Column("medical_interval_days")
	public Integer getMedicalIntervalDays() {
		return medicalIntervalDays;
	}

	/**
	 * @param medicalIntervalDays セットする medicalIntervalDays
	 */
	public void setMedicalIntervalDays(Integer medicalIntervalDays) {
		this.medicalIntervalDays = medicalIntervalDays;
	}

}
