/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/ObjectivesDto.java,v 1.4 2010/09/01 10:03:53 anzawa Exp $
 * VERSION   : $Revision: 1.4 $
 * DATE      : $Date: 2010/09/01 10:03:53 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.List;

import jp.co.groony.hm.dto.SalesObjectivesGoodsGroupDto;
import jp.co.groony.hm.dto.SalesObjectivesMonthlyStaffDto;
import jp.co.groony.util.GrDate;


/**
 * 目標設定DTO
 * @author fukuie
 *
 */
public class ObjectivesDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6431794765499918442L;

	/**
	 * 日付
	 */
	private Timestamp openDate;

	/**
	 * 曜日コード
	 */
	private String weekCd;

	/**
	 * 曜日テキスト
	 */
	private String weekText;

	/**
	 * 目標合計
	 */
	private Integer objectivesTotal;

	/**
	 * 休日フラグ
	 */
	private boolean holidayFlg;

	/**
	 * 商品の目標格納DTO
	 */
	private List<SalesObjectivesGoodsGroupDto> soggItems;

	/**
	 * 日別売上目標
	 */
	private Integer objectivesProceedsDaily;

	/**
	 * コースチケット売上目標合計
	 */
	private Integer courseTicketsObjectivesTotal;

	/**
	 * 日別コースチケット売上目標
	 */
	private Integer courseTicketsObjectivesProceedsDaily;
	
	/**
	 * スタッフ別売上目標
	 */
	private List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffItems;


	/**
	 * @return holidayFlg
	 */
	public boolean isHolidayFlg() {
		return holidayFlg;
	}

	/**
	 * @param holidayFlg 設定する holidayFlg
	 */
	public void setHolidayFlg(boolean holidayFlg) {
		this.holidayFlg = holidayFlg;
	}

	/**
	 * @return openDate
	 */
	public Timestamp getOpenDate() {
		return openDate;
	}

	/**
	 * @param openDate 設定する openDate
	 */
	public void setOpenDate(Timestamp openDate) {
		this.openDate = openDate;
	}

	/**
	 * @return soggItems
	 */
	public List<SalesObjectivesGoodsGroupDto> getSoggItems() {
		return soggItems;
	}

	/**
	 * @param soggItems 設定する soggItems
	 */
	public void setSoggItems(List<SalesObjectivesGoodsGroupDto> soggItems) {
		this.soggItems = soggItems;
	}

	/**
	 * @return weekCd
	 */
	public String getWeekCd() {
		return weekCd;
	}

	/**
	 * @param weekCd 設定する weekCd
	 */
	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}

	/**
	 * @return weekText
	 */
	public String getWeekText() {
		return weekText;
	}

	/**
	 * @param weekText 設定する weekText
	 */
	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}

	/**
	 * @return objectivesTotal
	 */
	public Integer getObjectivesTotal() {
		return objectivesTotal;
	}

	/**
	 * @param objectivesTotal 設定する objectivesTotal
	 */
	public void setObjectivesTotal(Integer objectivesTotal) {
		this.objectivesTotal = objectivesTotal;
	}

	/**
	 * @return OpenDateDisp
	 */
	public String getOpenDateDisp() {
			return new DecimalFormat("0").format(Integer.valueOf(GrDate.timestampToStr(this.openDate,"dd"))) + "日（" + this.weekText + "）";
	}

	/**
	 * @return OpenDateDisp
	 */
	public String getOpenMonthDisp() {
			return new DecimalFormat("0").format(Integer.valueOf(GrDate.timestampToStr(this.openDate,"yyyy"))) + "年" + Integer.valueOf(GrDate.timestampToStr(this.openDate,"MM")) + "月";
	}

	/**
	 * @return objectivesProceedsDaily
	 */
	public Integer getObjectivesProceedsDaily() {
		return objectivesProceedsDaily;
	}

	/**
	 * @param objectivesProceedsDaily 設定する objectivesProceedsDaily
	 */
	public void setObjectivesProceedsDaily(Integer objectivesProceedsDaily) {
		this.objectivesProceedsDaily = objectivesProceedsDaily;
	}

	/**
	 * @return courseTicketsObjectivesTotal
	 */
	public Integer getCourseTicketsObjectivesTotal() {
		return courseTicketsObjectivesTotal;
	}
	/**
	 * @param courseTicketsObjectivesTotal 設定する courseTicketsObjectivesTotal
	 */
	public void setCourseTicketsObjectivesTotal(Integer courseTicketsObjectivesTotal) {
		this.courseTicketsObjectivesTotal = courseTicketsObjectivesTotal;
	}

	/**
	 * @return courseTicketsObjectivesProceedsDaily
	 */
	public Integer getCourseTicketsObjectivesProceedsDaily() {
		return courseTicketsObjectivesProceedsDaily;
	}
	/**
	 * @param courseTicketsObjectivesProceedsDaily 設定する courseTicketsObjectivesProceedsDaily
	 */
	public void setCourseTicketsObjectivesProceedsDaily(Integer courseTicketsObjectivesProceedsDaily) {
		this.courseTicketsObjectivesProceedsDaily = courseTicketsObjectivesProceedsDaily;
	}

	
	/**
	 * 
	 * @return salesObjectivesMonthlyStaffItems
	 */
	public List<SalesObjectivesMonthlyStaffDto> getSalesObjectivesMonthlyStaffItems() {
		return salesObjectivesMonthlyStaffItems;
	}

	/**
	 * 
	 * @param salesObjectivesMonthlyStaffItems 設定する salesObjectivesMonthlyStaffItems
	 */
	public void setSalesObjectivesMonthlyStaffItems(List<SalesObjectivesMonthlyStaffDto> salesObjectivesMonthlyStaffItems) {
		this.salesObjectivesMonthlyStaffItems = salesObjectivesMonthlyStaffItems;
	}

}