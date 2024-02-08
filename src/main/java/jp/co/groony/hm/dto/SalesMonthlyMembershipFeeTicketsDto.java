package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_tickets")
public class SalesMonthlyMembershipFeeTicketsDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -4324211809577523086L;
	
	/**
	 * 会社コード
	 */
	private Integer companyCd;
	
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	
	/**
	 * 端末ID (0:サーバ登録)
	 */
	private String termId;
	
	/**
	 * 月会費No
	 */
	private Integer smmfgNo;
	
	/**
	 * 月会費支払No
	 */
	private Integer smmfpNo;
	
	/**
	 * 月会費チケットNo (初め1回目のみ、利用済するときにレコードを追加する。)
	 */
	private Integer smmftNo;
	
	/**
	 * 回目
	 */
	private Integer roundNo;

	/**
	 * 回目
	 */
	private Integer smmftRoundNo;

	/**
	 * 回目（オリジナル）
	 */
	private Integer orgRoundNo;
	
	/**
	 * 施術名称
	 */
	private String smmfgName;
	
	/**
	 * 施術時間 (分)
	 */
	private Integer workingMins;
	
	/**
	 * 売上金額
	 */
	private Integer saleProceeds;
	
	/**
	 * 最低施術間隔（日数）
	 */
	private Integer medicalIntervalDays;
	
	/**
	 * 利用済み区分
	 */
	private Integer usedKbn;
	
	/**
	 * 利用日
	 */
	private Timestamp usedDate;
	
	/**
	 * 利用した店舗コード
	 */
	private Integer usedOfficeCd;
	
	/**
	 * 利用した端末ID
	 */
	private String usedTermId;
	
	/**
	 * 利用したレシート番号
	 */
	private Integer usedSalesNo;
	
	/**
	 * 予約した店舗コード
	 */
	private Integer reserveOfficeCd;
	
	/**
	 * 予約した端末ID
	 */
	private String reserveTermId;
	/**
	 * 施術工程略称
	 */
	private String abbreviateSmmfgName;
	
	/**
	 * 予約コード
	 */
	private Long reservationCd;
	
	/**
	 * 計上時ステータス
	 */
	private Integer status;
	
	/**
	 * cancelProcDate
	 */
	private Timestamp cancelProcDate;
	
	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 予約特定機材リスト
	 */
	private List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;
	
	/**
	 * 予約特定機材リスト バックアップ（設定画面の戻る用）
	 */
	private List<ReservationSpecificEquipmentDto> backReservationSpecificEquipmentDtoItems;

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
	 * 予約年月日
	 */
	private Timestamp reservationDate;
	
	/**
	 * 使用店舗名
	 */
	private String storeName;
	
	/**
	 * レシート番号
	 */
	private String receiptNo;
	
	/**
	 * 商品グループ
	 */
	private String goodsGroup;
	
	/**
	 * 商品名
	 */
	private String goodsName;
	
	/**
	 * SD物販商品説明文
	 */
	private String gdsSdGoodsText;
	
	/**
	 * 商品画像
	 */
	private String gdsGoodsImage;
	
	/**
	 * 登録区分 0:サーバー、1:POSレジ
	 */
	private String registKbn;
	
	/**
	 * goodsId
	 */
	private String goodsId;
	
	/**
	 * 有効開始日
	 */
	private Date effectiveStartDate;
	
	/**
	 * 有効期限
	 */
	private Date expirationDate;
	/**
	 * 削除フラグ
	 */
	public boolean deleteFlag;
	
	/**
	 * 予約開始時刻
	 */
	private Timestamp ReservationStartTime;
	
	/**
	 * 会計済みフラグ（済:true、false:未）
	 */
	private boolean completedFlag;
	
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
	 * @return smmfpNo
	 */
	@Column("smmfp_no")
	public Integer getSmmfpNo() {
		return smmfpNo;
	}

	/**
	 * @param smmfpNo 設定する smmfpNo
	 */
	public void setSmmfpNo(Integer smmfpNo) {
		this.smmfpNo = smmfpNo;
	}

	/**
	 *
	 * @return smmftNo
	 */
	@Column("smmft_no")
	public Integer getSmmftNo() {
		return smmftNo;
	}

	/**
	 * @param smmftNo 設定する smmftNo
	 */
	public void setSmmftNo(Integer smmftNo) {
		this.smmftNo = smmftNo;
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
	 * @return smmftRoundNo
	 */
	public Integer getSmmftRoundNo() {
		return smmftRoundNo;
	}

	/**
	 * @param smmftRoundNo 設定する smmftRoundNo
	 */
	public void setSmmftRoundNo(Integer smmftRoundNo) {
		this.smmftRoundNo =smmftRoundNo;
	}

	/**
	 *
	 * @return orgRoundNo
	 */
	@Column("org_round_no")
	public Integer getOrgRoundNo() {
		return orgRoundNo;
	}

	/**
	 * @param orgRoundNo 設定する orgRoundNo
	 */
	public void setOrgRoundNo(Integer orgRoundNo) {
		this.orgRoundNo = orgRoundNo;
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
	
	/**
	 *
	 * @return usedDate
	 */
	@Column("used_date")
	public Timestamp getUsedDate() {
		return usedDate;
	}

	/**
	 * @param usedDate 設定する usedDate
	 */
	public void setUsedDate(Timestamp usedDate) {
		this.usedDate = usedDate;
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
	 * @return the usedSalesNo
	 */
	public Integer getUsedSalesNo() {
		return usedSalesNo;
	}

	/**
	 * @param usedSalesNo the usedSalesNo to set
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
	 * @return reservationDate
	 */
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
	 *
	 * @return storeName
	 */
	public String getStoreName() {
		return storeName;
	}

	/**
	 * @param storeName 設定する storeName
	 */
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	/**
	 *
	 * @return receiptNo
	 */
	public String getReceiptNo() {
		return receiptNo;
	}

	/**
	 * @param receiptNo 設定する receiptNo
	 */
	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}
	
	/**
	 *
	 * @return status
	 */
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
	public Timestamp getCancelProcDate() {
		return cancelProcDate;
	}

	/**
	 * @param cancelProcDate 設定する cancelProcDate
	 */
	public void setCancelProcDate(Timestamp cancelProcDate) {
		this.cancelProcDate = cancelProcDate;
	}
	
	/**
	 * @return goodsGroup
	 */
	public String getGoodsGroup() {
		return goodsGroup;
	}

	/**
	 * @param goodsGroup 設定する goodsGroup
	 */
	public void setGoodsGroup(String goodsGroup) {
		this.goodsGroup = goodsGroup;
	}
	
	/**
	 *
	 * @return goodsName
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * @param goodsName 設定する goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}
	
	/**
	 * コース名＋回数＋施術名
	 * @return
	 */
	public String getTicketName() {
		if (this.smmfgName != null) {

    		return this.goodsName + " " + this.roundNo + "." + this.smmfgName;
		} else {

    		return this.goodsName + " " + this.roundNo;
		}
	}

	/**
	 * @return gdsSdGoodsText
	 */
	public String getGdsSdGoodsText() {
		return gdsSdGoodsText;
	}
	
	/**
	 * @param gdsSdGoodsText セットする gdsSdGoodsText
	 */
	public void setGdsSdGoodsText(String gdsSdGoodsText) {
		this.gdsSdGoodsText = gdsSdGoodsText;
	}
	
	/**
	 * @return gdsGoodsImage
	 */
	public String getGdsGoodsImage() {
		return gdsGoodsImage;
	}
	
	/**
	 * @param gdsGoodsImage セットする gdsGoodsImage
	 */
	public void setGdsGoodsImage(String gdsGoodsImage) {
		this.gdsGoodsImage = gdsGoodsImage;
	}
	
	/**
	 * @return goodsId
	 */
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * @param goodsId 設定する goodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
	}
	
	/**
	 *
	 * @return registKbn
	 */
	@Column("regist_kbn")
	public String getRegistKbn() {
		return registKbn;
	}

	/**
	 * @param registKbn 設定する registKbn
	 */
	public void setRegistKbn(String registKbn) {
		this.registKbn = registKbn;
	}
	
	/**
	 *
	 * @return effectiveStartDate
	 */
	public Date getEffectiveStartDate() {
		return effectiveStartDate;
	}

	/**
	 * @param effectiveStartDate 設定する effectiveStartDate
	 */
	public void setEffectiveStartDate(Date effectiveStartDate) {
		this.effectiveStartDate = effectiveStartDate;
	}

	/**
	 *
	 * @return expirationDate
	 */
	public Date getExpirationDate() {
		return expirationDate;
	}

	/**
	 * @param expirationDate 設定する expirationDate
	 */
	public void setExpirationDate(Date expirationDate) {
		this.expirationDate = expirationDate;
	}
	
	/**
	 * @return reservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getReservationSpecificEquipmentDtoItems() {
		return reservationSpecificEquipmentDtoItems;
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
	 * @return deleteFlag
	 */
	@Column("delete_flag")
	public boolean getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * @param deleteFlag 設定する deleteFlag
	 */
	public void setDeleteFlag(boolean deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	
	/**
	 * @return reservationStartTime
	 */
	public Timestamp getReservationStartTime() {
		return ReservationStartTime;
	}

	/**
	 * @param reservationStartTime セットする reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		ReservationStartTime = reservationStartTime;
	}
	
	/**
	 * @return completedFlag
	 */
	public boolean isCompletedFlag() {
		return completedFlag;
	}

	/**
	 * @param completedFlag セットする completedFlag
	 */
	public void setCompletedFlag(boolean completedFlag) {
		this.completedFlag = completedFlag;
	}
	
	/**
	 * @param reservationSpecificEquipmentDtoItems セットする reservationSpecificEquipmentDtoItems
	 */
	public void setReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems) {
		this.reservationSpecificEquipmentDtoItems = reservationSpecificEquipmentDtoItems;
	}
	
	/**
	 * @return backReservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getBackReservationSpecificEquipmentDtoItems() {
		return backReservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param backReservationSpecificEquipmentDtoItems セットする backReservationSpecificEquipmentDtoItems
	 */
	public void setBackReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> backReservationSpecificEquipmentDtoItems) {
		this.backReservationSpecificEquipmentDtoItems = backReservationSpecificEquipmentDtoItems;
	}
	
	public SalesMonthlyMembershipFeeTicketsDto clone() {

		SalesMonthlyMembershipFeeTicketsDto cloneDto = new SalesMonthlyMembershipFeeTicketsDto();

		cloneDto.companyCd = this.companyCd;
    	cloneDto.officeCd = this.officeCd;
    	cloneDto.termId = this.termId;
    	cloneDto.smmfgNo = this.smmfgNo;
    	cloneDto.roundNo = this.roundNo;
    	cloneDto.smmfgName = this.smmfgName;
    	cloneDto.workingMins = this.workingMins;
    	cloneDto.saleProceeds = this.saleProceeds;
    	cloneDto.medicalIntervalDays = this.medicalIntervalDays;
    	cloneDto.usedKbn = this.usedKbn;
    	cloneDto.usedOfficeCd = this.usedOfficeCd;
    	cloneDto.usedTermId = this.usedTermId;
    	cloneDto.usedSalesNo = this.usedSalesNo;
    	cloneDto.reserveOfficeCd = this.reserveOfficeCd;
    	cloneDto.reserveTermId = this.reserveTermId;
    	cloneDto.reservationCd = this.reservationCd;
    	cloneDto.status = this.status;
    	cloneDto.cancelProcDate = this.cancelProcDate;
    	cloneDto.regUser = this.regUser;
    	cloneDto.goodsName = this.goodsName;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
      	cloneDto.abbreviateSmmfgName = this.abbreviateSmmfgName;
      	cloneDto.deleteFlag = this.deleteFlag;
      	cloneDto.orgRoundNo = this.orgRoundNo;
      	cloneDto.timestamp = this.timestamp;
      	cloneDto.goodsId = this.goodsId;
      	cloneDto.smmfpNo = this.smmfpNo;
      	cloneDto.smmftNo = this.smmftNo;
    	if (this.reservationSpecificEquipmentDtoItems != null) {
    		List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoList = new ArrayList<ReservationSpecificEquipmentDto>();
    		for (ReservationSpecificEquipmentDto reservationSpecificEquipmentDto : this.reservationSpecificEquipmentDtoItems) {
    			reservationSpecificEquipmentDtoList.add(reservationSpecificEquipmentDto.clone());
    		}
    		cloneDto.setReservationSpecificEquipmentDtoItems(reservationSpecificEquipmentDtoList);
    	}
    	
		return cloneDto;
	}

}
