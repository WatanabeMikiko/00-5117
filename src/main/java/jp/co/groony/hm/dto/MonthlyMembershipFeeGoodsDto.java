package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

@Bean(table="monthly_membership_fee_goods")
public class MonthlyMembershipFeeGoodsDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -1820193181827441191L;


	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 商品ID
	 */
	private String goodsId;

	/**
	 * 利用回数/月間
	 */
	private Integer usageFrequency;

	/**
	 * 期限日
	 */
	private Integer deadLine;

	/**
	 *売上計上日
	 */
	private Integer salesPostingDates;
	private String gdsGoodsName;
	private Integer workingMin;
	/**
	 * 合計回数
	 */
	private Integer totalRound;

	/**
	 * 合計利用金額
	 */
	private Integer totalAvailablePrice;

	/**
	 * 特定機材設定範囲
	 */
	private Integer goodsEquipmentSettingFlg;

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
	 *更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 合計施術時間(分)
	 */
	private Integer totalWorkingMins;
	
	/**
	 * @return totalWorkingMins
	 */
	@Column("total_working_mins")
	public Integer getTotalWorkingMins() {
		return totalWorkingMins;
	}

	/**
	 * @param totalWorkingMins 設定する totalWorkingMins
	 */
	public void setTotalWorkingMins(Integer totalWorkingMins) {
		this.totalWorkingMins = totalWorkingMins;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する CompanyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return goodsId
	 */
	@Column("goods_id")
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
	 * @return usageFrequency
	 */
	@Column("usage_frequency")
	public Integer getUsageFrequency() {
		return usageFrequency;
	}

	/**
	 * @param usageFrequency 設定する usageFrequency
	 */
	public void setUsageFrequency(Integer usageFrequency) {
		this.usageFrequency = usageFrequency;
	}

	/**
	 * @return deadLine
	 */
	@Column("deadline")
	public Integer getDeadLine() {
		return deadLine;
	}

	/**
	 * @param deadLine 設定する deadLine
	 */
	public void setDeadLine(Integer deadLine) {
		this.deadLine = deadLine;
	}

	/**
	 * @return salesPostingDates
	 */
	@Column("sales_posting_date")
	public Integer getSalesPostingDates() {
		return salesPostingDates;
	}

	/**
	 * @param salesPostingDates 設定する salesPostingDates
	 */
	public void setSalesPostingDates(Integer salesPostingDates) {
		this.salesPostingDates = salesPostingDates;
	}

	/**
	 * @return totalRound
	 */
	@Column("total_round")
	public Integer getTotalRound() {
		return totalRound;
	}

	/**
	 * @param totalRound 設定する totalRound
	 */
	public void setTotalRound(Integer totalRound) {
		this.totalRound = totalRound;
	}

	/**
	 * @return totalAvailablePrice
	 */
	@Column("total_available_price")
	public Integer getTotalAvailablePrice() {
		return totalAvailablePrice;
	}

	/**
	 * @param totalAvailablePrice 設定する totalAvailablePrice
	 */
	public void setTotalAvailablePrice(Integer totalAvailablePrice) {
		this.totalAvailablePrice = totalAvailablePrice;
	}

	/**
	 * @return goodsEquipmentSettingFlg
	 */
	@Column("goods_equipment_setting_flg")
	public Integer getGoodsEquipmentSettingFlg() {
		return goodsEquipmentSettingFlg;
	}

	/**
	 * @param goodsEquipmentSettingFlg 設定する goodsEquipmentSettingFlg
	 */
	public void setGoodsEquipmentSettingFlg(Integer goodsEquipmentSettingFlg) {
		this.goodsEquipmentSettingFlg = goodsEquipmentSettingFlg;
	}

	/**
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
	@Column("gds_goods_name")
	public String getGdsGoodsName() {
		return gdsGoodsName;
	}

	public void setGdsGoodsName(String gdsGoodsName) {
		this.gdsGoodsName = gdsGoodsName;
	}
	public Integer getWorkingmin() {
		return workingMin;
	}

	public void setWorkingmin(Integer workingMin) {
		this.workingMin = workingMin;
	}
}
