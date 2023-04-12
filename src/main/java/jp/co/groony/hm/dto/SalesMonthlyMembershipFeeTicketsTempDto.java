package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="sales_monthly_membership_fee_tickets_temp")

public class SalesMonthlyMembershipFeeTicketsTempDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -4324211809577523022L;
	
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
	 * 利用したレシート番号
	 */
	private Integer salSalesNo;

	/**
	 * 予約した店舗コード
	 */
	private Integer reserveOfficeCd;
	
	/**
	 * 予約した端末ID
	 */
	private String reserveTermId;
	
	/**
	 * 予約コード
	 */
	private Long reservationCd;
	
	/**
	 * 登録ユーザ
	 */
	private String regUser;
	
	/**
	 * 予約特定機材リスト
	 */
	private List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems;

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
	 * @return the salSalesNo
	 */
	public Integer getSalSalesNo() {
		return salSalesNo;
	}

	/**
	 * @param salSalesNo the salSalesNo to set
	 */
	public void setSalSalesNo(Integer salSalesNo) {
		this.salSalesNo = salSalesNo;
	}

	/**
	 *
	 * @return reservedOfficeCd
	 */
	@Column("reserve_office_cd")
	public Integer getReservedOfficeCd() {
		return reserveOfficeCd;
	}

	/**
	 * @param reservedOfficeCd 設定する reservedOfficeCd
	 */
	public void setReservedOfficeCd(Integer reserveOfficeCd) {
		this.reserveOfficeCd = reserveOfficeCd;
	}

	/**
	 *
	 * @return reservedTermId
	 */
	@Column("reserve_term_id")
	public String getReservedTermId() {
		return reserveTermId;
	}

	/**
	 * @param reservedTermId 設定する reservedTermId
	 */
	public void setReservedTermId(String reserveTermId) {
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
	 * @return reservationSpecificEquipmentDtoItems
	 */
	public List<ReservationSpecificEquipmentDto> getReservationSpecificEquipmentDtoItems() {
		return reservationSpecificEquipmentDtoItems;
	}

	/**
	 * @param reservationSpecificEquipmentDtoItems セットする reservationSpecificEquipmentDtoItems
	 */
	public void setReservationSpecificEquipmentDtoItems(
			List<ReservationSpecificEquipmentDto> reservationSpecificEquipmentDtoItems) {
		this.reservationSpecificEquipmentDtoItems = reservationSpecificEquipmentDtoItems;
	}
	
	public SalesMonthlyMembershipFeeTicketsTempDto clone() {

		SalesMonthlyMembershipFeeTicketsTempDto cloneDto = new SalesMonthlyMembershipFeeTicketsTempDto();

		cloneDto.companyCd = this.companyCd;
    	cloneDto.officeCd = this.officeCd;
    	cloneDto.termId = this.termId;
    	cloneDto.smmfgNo = this.smmfgNo;
    	cloneDto.smmfpNo = this.smmfpNo;
    	cloneDto.smmftNo = this.smmftNo;
    	cloneDto.salSalesNo = this.salSalesNo;
    	cloneDto.reserveOfficeCd = this.reserveOfficeCd;
    	cloneDto.reserveTermId = this.reserveTermId;
    	cloneDto.reservationCd = this.reservationCd;
    	cloneDto.regUser = this.regUser;
    	cloneDto.regDate = this.regDate;
    	cloneDto.updUser = this.updUser;
    	cloneDto.timestamp = this.timestamp;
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
