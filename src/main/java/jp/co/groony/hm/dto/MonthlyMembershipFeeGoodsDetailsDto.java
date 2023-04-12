package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.util.UploadedFile;

@Bean(table = "monthly_membership_fee_goods_details")
public class MonthlyMembershipFeeGoodsDetailsDto implements Serializable {

	/**
	 * Serial Version UID
	 */
	private static final long serialVersionUID = -3860958047538874929L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 商品ID
	 */
	private String goodsId;

	/**
	 * 回目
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
	 * 施術時間
	 */
	private Integer workingMins;

	/**
	 * 利用金額
	 */
	private Integer avalablePrice;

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
	 * 削除フラグ
	 */
	private boolean delflg;

	/**
	 * 画面からの入力用施術時間
	 */
	private Integer inputWorkingMins;

	/**
	 * サムネイルURL
	 */
	private String thumbnailImageUrl;

	/**
	 * サムネイルファイル
	 */
	private UploadedFile uploadThumbnailFile;

	/**
	 * 最小療期間
	 */
	private Integer minimumTreatmentInterval;

	/**
	 *
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 *
	 * @param companyCd 設定する CompanyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 *
	 * @return goodsId
	 */
	@Column("goods_id")
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 *
	 * @param goodsId 設定する GoodsId
	 */
	public void setGoodsId(String goodsId) {
		this.goodsId = goodsId;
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
	 * 
	 *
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
	 *
	 * @param smmfgName 設定する SmmfgName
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
	 *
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
	 *
	 * @param workingMins 設定する WorkingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 *
	 * @return avalablePrice
	 */
	@Column("available_price")
	public Integer getAvalablePrice() {
		return avalablePrice;
	}

	/**
	 *
	 * @param avalablePrice 設定する AvalablePrice
	 */
	public void setAvalablePrice(Integer avalablePrice) {
		this.avalablePrice = avalablePrice;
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
	 *
	 * @param regUser 設定する RegUser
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
	 *
	 * @param regDate 設定する RegDate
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
	 *
	 * @param updUser 設定する UpdUser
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
	 *
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 *
	 * @param delflg 設定する Delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 *
	 * @return thumbnailImageUrl
	 */
	public String getThumbnailImageUrl() {
		return thumbnailImageUrl;
	}

	/**
	 *
	 * @param thumbnailImageUrl 設定する ThumbnailImageUrl
	 */
	public void setThumbnailImageUrl(String thumbnailImageUrl) {
		this.thumbnailImageUrl = thumbnailImageUrl;
	}

	/**
	 *
	 * @return uploadThumbnailFile
	 */
	public UploadedFile getUploadThumbnailFile() {
		return uploadThumbnailFile;
	}

	/**
	 *
	 * @param uploadThumbnailFile 設定する UploadThumbnailFile
	 */
	public void setUploadThumbnailFile(UploadedFile uploadThumbnailFile) {
		this.uploadThumbnailFile = uploadThumbnailFile;
	}

	/**
	 *
	 * @return inputWorkingMins
	 */
	public Integer getInputWorkingMins() {
		return inputWorkingMins;
	}

	/**
	 *
	 * @param inputWorkingMins 設定する InputWorkingMins
	 */
	public void setInputWorkingMins(Integer inputWorkingMins) {
		this.inputWorkingMins = inputWorkingMins;
	}

	/**
	 *
	 * @return minimumTreatmentInterval
	 */
	@Column("minimum_treatment_interval")
	public Integer getMinimumTreatmentInterval() {
		return minimumTreatmentInterval;
	}

	/**
	 *
	 * @param minimumTreatmentInterval 設定する minimumTreatmentInterval
	 */
	public void setMinimumTreatmentInterval(Integer minimumTreatmentInterval) {
		this.minimumTreatmentInterval = minimumTreatmentInterval;
	}

	/**
	 * クローン
	 */
	public MonthlyMembershipFeeGoodsDetailsDto clone() {

		MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto = new MonthlyMembershipFeeGoodsDetailsDto();

		monthlyMembershipFeeGoodsDetailsDto.companyCd = this.companyCd;
		monthlyMembershipFeeGoodsDetailsDto.goodsId = this.goodsId;
		monthlyMembershipFeeGoodsDetailsDto.roundNo = this.roundNo;
		monthlyMembershipFeeGoodsDetailsDto.workingMins = this.workingMins;
		monthlyMembershipFeeGoodsDetailsDto.avalablePrice = this.avalablePrice;
		monthlyMembershipFeeGoodsDetailsDto.abbreviateSmmfgName = this.abbreviateSmmfgName;
		monthlyMembershipFeeGoodsDetailsDto.smmfgName = this.smmfgName;
		monthlyMembershipFeeGoodsDetailsDto.regUser = this.regUser;
		monthlyMembershipFeeGoodsDetailsDto.regDate = this.regDate;
		monthlyMembershipFeeGoodsDetailsDto.updUser = this.updUser;
		monthlyMembershipFeeGoodsDetailsDto.minimumTreatmentInterval = this.minimumTreatmentInterval;
		monthlyMembershipFeeGoodsDetailsDto.inputWorkingMins = this.inputWorkingMins;

		return monthlyMembershipFeeGoodsDetailsDto;
	}
}
