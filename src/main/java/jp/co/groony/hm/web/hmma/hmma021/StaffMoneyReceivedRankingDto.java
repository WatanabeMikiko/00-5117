/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.util.List;


/**
 * スタッフ別入金ランキングDTO
 *
 * @author ikemoto
 *
 */
public class StaffMoneyReceivedRankingDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -3462911925650241005L;

	/**
	 * 会社コード
	 */
    private Integer companyCd;
    /**
     * ユーザID
     */
    private String haUserId;
    /**
     * ユーザ名
     */
    private String haUserName;
    /**
     * 店舗グループNO
     */
    private Integer tenpoGroupNo;
    /**
     * 店舗グループ名
     */
    private String tenpoGroupName;
    /**
     * 入金額
     */
    private Integer totalSaleProceedsReceiveSummary;
    /**
     * 順位
     */
    private Integer saleProceedsRanking;
    /**
     * 当月入金額
     */
    private Integer totalSaleProceedsReceive;
    /**
     * 入金率
     */
    private Integer saleProceedsRatio;
    /**
     * 当月売上
     * （契約）
     */
    private Integer totalSaleProceeds;
    /**
     * 当月コースチケット消化金額
     * （施術）
     */
    private Integer usedCourseTicketsSales;

    /**
     * 商品別契約高
     * （契約金額の内訳）
     */
    private List<Integer> sellGroupSalesItems;

    /**
     * 施術合計 時間
     */
    private Integer sectionWorkingMinsSumally;

    /**
     * 施術合計 金額
     */
    private Integer sectionSaleProceedsSumally;

    /**
     * 施術合計 人数
     */
    private Float sectionHeadCountSumally;

    /**
     * 施術
     */
    private List<StaffMoneySectionUsedCourseTicketsDto> sectionUsedCourseTicketsItems;

    /**
     * 商品グループごと人数
     */
    private List<StaffMoneyGoodsGroupHeadCountDto> goodsGroupHeadCountItems;

	/**
	 * @return haUserName
	 */
	public String getHaUserName() {
		return haUserName;
	}
	/**
	 * @param haUserName セットする haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}
	/**
	 * @return tenpoGroupName
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}
	/**
	 * @param tenpoGroupName セットする tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}
	/**
	 * @return totalSaleProceedsReceiveSummary
	 */
	public Integer getTotalSaleProceedsReceiveSummary() {
		return totalSaleProceedsReceiveSummary;
	}
	/**
	 * @param totalSaleProceedsReceiveSummary セットする totalSaleProceedsReceiveSummary
	 */
	public void setTotalSaleProceedsReceiveSummary(
			Integer totalSaleProceedsReceiveSummary) {
		this.totalSaleProceedsReceiveSummary = totalSaleProceedsReceiveSummary;
	}
	/**
	 * @return saleProceedsRanking
	 */
	public Integer getSaleProceedsRanking() {
		return saleProceedsRanking;
	}
	/**
	 * @param saleProceedsRanking セットする saleProceedsRanking
	 */
	public void setSaleProceedsRanking(Integer saleProceedsRanking) {
		this.saleProceedsRanking = saleProceedsRanking;
	}
	/**
	 * @return totalSaleProceedsReceive
	 */
	public Integer getTotalSaleProceedsReceive() {
		return totalSaleProceedsReceive;
	}
	/**
	 * @param totalSaleProceedsReceive セットする totalSaleProceedsReceive
	 */
	public void setTotalSaleProceedsReceive(Integer totalSaleProceedsReceive) {
		this.totalSaleProceedsReceive = totalSaleProceedsReceive;
	}
	/**
	 * @return saleProceedsRatio
	 */
	public Integer getSaleProceedsRatio() {
		return saleProceedsRatio;
	}
	/**
	 * @param saleProceedsRatio セットする saleProceedsRatio
	 */
	public void setSaleProceedsRatio(Integer saleProceedsRatio) {
		this.saleProceedsRatio = saleProceedsRatio;
	}
	/**
	 * @return totalSaleProceeds
	 */
	public Integer getTotalSaleProceeds() {
		return totalSaleProceeds;
	}
	/**
	 * @param totalSaleProceeds セットする totalSaleProceeds
	 */
	public void setTotalSaleProceeds(Integer totalSaleProceeds) {
		this.totalSaleProceeds = totalSaleProceeds;
	}
	/**
	 * @return usedCourseTicketsSales
	 */
	public Integer getUsedCourseTicketsSales() {
		return usedCourseTicketsSales;
	}
	/**
	 * @param usedCourseTicketsSales セットする usedCourseTicketsSales
	 */
	public void setUsedCourseTicketsSales(Integer usedCourseTicketsSales) {
		this.usedCourseTicketsSales = usedCourseTicketsSales;
	}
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
	 * @return sellGroupSalesItems
	 */
	public List<Integer> getSellGroupSalesItems() {
		return sellGroupSalesItems;
	}
	/**
	 * @param sellGroupSalesItems セットする sellGroupSalesItems
	 */
	public void setSellGroupSalesItems(List<Integer> sellGroupSalesItems) {
		this.sellGroupSalesItems = sellGroupSalesItems;
	}
	/**
	 * @return tenpoGroupNo
	 */
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}
	/**
	 * @param tenpoGroupNo セットする tenpoGroupNo
	 */
	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}
	/**
	 * @return sectionWorkingMinsSumally
	 */
	public Integer getSectionWorkingMinsSumally() {
		return sectionWorkingMinsSumally;
	}
	/**
	 * @param sectionWorkingMinsSumally セットする sectionWorkingMinsSumally
	 */
	public void setSectionWorkingMinsSumally(Integer sectionWorkingMinsSumally) {
		this.sectionWorkingMinsSumally = sectionWorkingMinsSumally;
	}
	/**
	 * @return sectionSaleProceedsSumally
	 */
	public Integer getSectionSaleProceedsSumally() {
		return sectionSaleProceedsSumally;
	}
	/**
	 * @param sectionSaleProceedsSumally セットする sectionSaleProceedsSumally
	 */
	public void setSectionSaleProceedsSumally(Integer sectionSaleProceedsSumally) {
		this.sectionSaleProceedsSumally = sectionSaleProceedsSumally;
	}
	/**
	 * @return sectionHeadCountSumally
	 */
	public Float getSectionHeadCountSumally() {
		return sectionHeadCountSumally;
	}
	/**
	 * @param sectionHeadCountSumally セットする sectionHeadCountSumally
	 */
	public void setSectionHeadCountSumally(Float sectionHeadCountSumally) {
		this.sectionHeadCountSumally = sectionHeadCountSumally;
	}
	/**
	 * @return sectionUsedCourseTicketsItems
	 */
	public List<StaffMoneySectionUsedCourseTicketsDto> getSectionUsedCourseTicketsItems() {
		return sectionUsedCourseTicketsItems;
	}
	/**
	 * @param sectionUsedCourseTicketsItems セットする sectionUsedCourseTicketsItems
	 */
	public void setSectionUsedCourseTicketsItems(
			List<StaffMoneySectionUsedCourseTicketsDto> sectionUsedCourseTicketsItems) {
		this.sectionUsedCourseTicketsItems = sectionUsedCourseTicketsItems;
	}
	/**
	 * @return goodsGroupHeadCountItems
	 */
	public List<StaffMoneyGoodsGroupHeadCountDto> getGoodsGroupHeadCountItems() {
		return goodsGroupHeadCountItems;
	}
	/**
	 * @param goodsGroupHeadCountItems セットする goodsGroupHeadCountItems
	 */
	public void setGoodsGroupHeadCountItems(
			List<StaffMoneyGoodsGroupHeadCountDto> goodsGroupHeadCountItems) {
		this.goodsGroupHeadCountItems = goodsGroupHeadCountItems;
	}

}