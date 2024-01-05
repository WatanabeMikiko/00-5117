/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * コースチケット明細
 * @author h.ikemoto
 *
 */
@Bean(table="course_tickets_details")
public class CourseTicketsDetailsDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -1032869679147359787L;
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
	 * 施術時間
	 */
	private Timestamp workingMins;
	/**
	 * 利用金額
	 */
	private Integer availablePrice;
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
	 * 施術名称
	 */
	private String ctdName;

	/**
	 * 施術略称
	 */
	private String abbreviateCtdName;

	/**
	 * 施術バナー
	 */
	private String roundBanner;

	/**
	 * 最低施術間隔（日数）
	 */
	private Integer medicalIntervalDays;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 画面からの入力用施術時間
	 */
	private Integer inputWorkingMins;
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	/**
	 * サムネイルURL
	 */
	private String thumbnailImageUrl;

	/**
	 * サムネイルファイル
	 */	
	private UploadedFile uploadThumbnailFile;

	/**
	 * 工程回目リスト
	 */
	private List<ProcessRoundDto> processRoundItems;

	/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * クローン
	 */
	public CourseTicketsDetailsDto clone() {

		CourseTicketsDetailsDto courseTicketsDetailsDto = new CourseTicketsDetailsDto();

    	courseTicketsDetailsDto.companyCd = this.companyCd;
    	courseTicketsDetailsDto.goodsId = this.goodsId;
    	courseTicketsDetailsDto.roundNo = this.roundNo;
    	courseTicketsDetailsDto.workingMins = this.workingMins;
    	courseTicketsDetailsDto.availablePrice = this.availablePrice;
    	courseTicketsDetailsDto.regUser = this.regUser;
    	courseTicketsDetailsDto.regDate = this.regDate;
    	courseTicketsDetailsDto.updUser = this.updUser;
    	courseTicketsDetailsDto.timestamp = this.timestamp;
    	courseTicketsDetailsDto.inputWorkingMins = this.inputWorkingMins;
    	courseTicketsDetailsDto.ctdName = this.ctdName;
    	courseTicketsDetailsDto.abbreviateCtdName = this.abbreviateCtdName;
    	courseTicketsDetailsDto.medicalIntervalDays = this.medicalIntervalDays;
    	courseTicketsDetailsDto.uploadThumbnailFile = this.uploadThumbnailFile;
    	courseTicketsDetailsDto.thumbnailImageUrl = this.thumbnailImageUrl;

		if (this.processRoundItems != null) {
			List<ProcessRoundDto> processRoundDtoList = new ArrayList<ProcessRoundDto>();
			for (ProcessRoundDto processRoundDto : this.processRoundItems) {
				processRoundDtoList.add(processRoundDto.clone());
			}
			courseTicketsDetailsDto.setProcessRoundItems(processRoundDtoList);
		} else {
			courseTicketsDetailsDto.setProcessRoundItems(new ArrayList<ProcessRoundDto>());
		}

		return courseTicketsDetailsDto;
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
	 * @return workingMins
	 */
	@Column("working_mins")
	public Timestamp getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Timestamp workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 * @return availablePrice
	 */
	@Column("available_price")
	public Integer getAvailablePrice() {
		return availablePrice;
	}

	/**
	 * @param availablePrice セットする availablePrice
	 */
	public void setAvailablePrice(Integer availablePrice) {
		this.availablePrice = availablePrice;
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
	 * @return inputWorkingMins
	 */
	public Integer getInputWorkingMins() {
		return inputWorkingMins;
	}

	/**
	 * @param inputWorkingMins セットする inputWorkingMins
	 */
	public void setInputWorkingMins(Integer inputWorkingMins) {
		this.inputWorkingMins = inputWorkingMins;
	}

	/**
	 * @return ctdName
	 */
	public String getCtdName() {
		return ctdName;
	}

	/**
	 * @param ctdName セットする ctdName
	 */
	public void setCtdName(String ctdName) {
		this.ctdName = ctdName;
	}

	/**
	 * @return abbreviateCtdName
	 */
	public String getAbbreviateCtdName() {
		return abbreviateCtdName;
	}

	/**
	 * @param abbreviateCtdName セットする abbreviateCtdName
	 */
	public void setAbbreviateCtdName(String abbreviateCtdName) {
		this.abbreviateCtdName = abbreviateCtdName;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	@Column("round_banner")
	public String getRoundBanner() {
		return roundBanner;
	}

	public void setRoundBanner(String roundBanner) {
		this.roundBanner = roundBanner;
	}
	
	public UploadedFile getUploadThumbnailFile() {
		return uploadThumbnailFile;
	}

	public void setUploadThumbnailFile(UploadedFile uploadThumbnailFile) {
		this.uploadThumbnailFile = uploadThumbnailFile;
	}
	
	public String getThumbnailImageUrl() {
		return thumbnailImageUrl;
	}

	public void setThumbnailImageUrl(String thumbnailImageUrl) {
		this.thumbnailImageUrl = thumbnailImageUrl;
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
	 * @param processRoundItems セットする processRoundItems
	 */
	public void setProcessRoundItems(List<ProcessRoundDto> processRoundItems) {
		this.processRoundItems = processRoundItems;
	}

	/**
	 * @return processRoundItems
	 */
	public List<ProcessRoundDto> getProcessRoundItems() {
		return processRoundItems;
	}

}
