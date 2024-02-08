package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table = "sales_monthly_membership_fee_goods_details")
public class SalesMonthlyMembershipFeeGoodsDetailsDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -8651053595001747491L;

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
	 * 回目 (無制限は初め1回目のみ、利用済するときにレコードを追加する。)
	 */
	private Integer roundNo;

	/**
	 * 施術名称
	 */
	private String smmfgName;

	/**
	 * 施術工程略称
	 */
	private String abbreviateSmmfgName;

	/**
	 * 施術時間 (分)
	 */
	private Integer workingMins;

	/**
	 * 売上金額 (0:未使用、1:利用済)
	 */
	private Integer saleProceeds;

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

	private Integer salResSalesFlg;
	
	/**
	 * 最低施術間隔（日数）
	 */
	private Integer medicalIntervalDays;

	/**
	 * クローン
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsDto clone() {

		SalesMonthlyMembershipFeeGoodsDetailsDto salesMonthlyMembershipFeeGoodsDetailsDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();

		salesMonthlyMembershipFeeGoodsDetailsDto.companyCd = this.companyCd;
		salesMonthlyMembershipFeeGoodsDetailsDto.officeCd = this.officeCd;
		salesMonthlyMembershipFeeGoodsDetailsDto.termId = this.termId;
		salesMonthlyMembershipFeeGoodsDetailsDto.smmfgNo = this.smmfgNo;
		salesMonthlyMembershipFeeGoodsDetailsDto.roundNo = this.roundNo;
		salesMonthlyMembershipFeeGoodsDetailsDto.smmfgName = this.smmfgName;
		salesMonthlyMembershipFeeGoodsDetailsDto.abbreviateSmmfgName = this.abbreviateSmmfgName;
		salesMonthlyMembershipFeeGoodsDetailsDto.workingMins = this.workingMins;
		salesMonthlyMembershipFeeGoodsDetailsDto.saleProceeds = this.saleProceeds;
		salesMonthlyMembershipFeeGoodsDetailsDto.regUser = this.regUser;
		salesMonthlyMembershipFeeGoodsDetailsDto.regDate = this.regDate;
		salesMonthlyMembershipFeeGoodsDetailsDto.updUser = this.updUser;
		salesMonthlyMembershipFeeGoodsDetailsDto.timestamp = this.timestamp;
		salesMonthlyMembershipFeeGoodsDetailsDto.salResSalesFlg = this.salResSalesFlg;
		salesMonthlyMembershipFeeGoodsDetailsDto.medicalIntervalDays = this.medicalIntervalDays;

		return salesMonthlyMembershipFeeGoodsDetailsDto;
	}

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
	 * @return salResSalesFlg
	 */
	@Column("sal_res_sales_flg")
	public Integer getSalResSalesFlg() {
		return salResSalesFlg;
	}

	/**
	 * @param salResSalesFlg 設定する salResSalesFlg
	 */
	public void setSalResSalesFlg(Integer salResSalesFlg) {
		this.salResSalesFlg = salResSalesFlg;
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
