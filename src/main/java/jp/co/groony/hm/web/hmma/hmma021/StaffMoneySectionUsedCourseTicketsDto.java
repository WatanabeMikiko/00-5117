/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;


/**
 * スタッフ別入金ランキングDTO
 * 施術時間、金額、人数
 *
 * @author ikemoto
 *
 */
public class StaffMoneySectionUsedCourseTicketsDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 6751242437149572836L;

	/**
	 * 会社コード
	 */
    private Integer companyCd;

	/**
	 * 部門コード
	 */
    private Integer sectionCd;

	/**
	 * 部門名
	 */
    private String sectionName;

	/**
	 * 並び順
	 */
    private Integer dspOrder;

	/**
	 * ユーザID
	 */
    private String haUserId;

	/**
	 * 施術時間（分）
	 */
    private Integer workingMins;

	/**
	 * 施術金額
	 */
    private Integer saleProceeds;

	/**
	 * 施術人数
	 * 分配で割るので小数
	 */
    private Float headCount;

	/**
	 * @return companyCd
	 */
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
	 * @return sectionCd
	 */
	public Integer getSectionCd() {
		return sectionCd;
	}

	/**
	 * @param sectionCd セットする sectionCd
	 */
	public void setSectionCd(Integer sectionCd) {
		this.sectionCd = sectionCd;
	}

	/**
	 * @return sectionName
	 */
	public String getSectionName() {
		return sectionName;
	}

	/**
	 * @param sectionName セットする sectionName
	 */
	public void setSectionName(String sectionName) {
		this.sectionName = sectionName;
	}

	/**
	 * @return haUserId
	 */
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId セットする haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return workingMins
	 */
	public Integer getWorkingMins() {
		return workingMins;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
	}

	/**
	 * @return saleProceeds
	 */
	public Integer getSaleProceeds() {
		return saleProceeds;
	}

	/**
	 * @param saleProceeds セットする saleProceeds
	 */
	public void setSaleProceeds(Integer saleProceeds) {
		this.saleProceeds = saleProceeds;
	}

	/**
	 * @return headCount
	 */
	public Float getHeadCount() {
		return headCount;
	}

	/**
	 * @param headCount セットする headCount
	 */
	public void setHeadCount(Float headCount) {
		this.headCount = headCount;
	}

	/**
	 * @return dspOrder
	 */
	public Integer getDspOrder() {
		return dspOrder;
	}

	/**
	 * @param dspOrder セットする dspOrder
	 */
	public void setDspOrder(Integer dspOrder) {
		this.dspOrder = dspOrder;
	}

}