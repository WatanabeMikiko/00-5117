/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

import jp.co.groony.util.GrStr;


/**
 * 分析データ情報DTO
 * (営業日単位)
 * @author matuda
 *
 */
public class SalesAddDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4872174948191927809L;

	/**
	 * 売上日時
	 */
	private Timestamp upSalesDate;

	/**
	 * 売上営業日
	 */
	private Date openDate;
	/**
	 * 売上月
	 */
	private String openMonthly;
	/**
	 * その日の売上とする期間日付(開始)
	 */
	private Timestamp openDateTime;
	
	/**
	 * その日の売上とする期間日付(終了)
	 */
	private Timestamp closeDateTime;
	
	/**
	 * 曜日コード
	 */
	private String weekCd;
	
	/**
	 * 曜日テキスト
	 */
	private String weekText;
	
	/**
	 * 休日フラグ
	 */
	private boolean holidayFlg;

	/**
	 * 販売数(小計)
	 */
	private Long sumSadAmount;

	/**
	 * 来店組数(小計)
	 */
	private Long sumSalGroupCount;

	/**
	 * 来店人数(小計)
	 */
	private Long sumSalHeadCount;

	/**
	 * 新規(小計)
	 */
	private Long sumSalFirstHeadCount;
	
	/**
	 * リピート(小計)
	 */
	private Long sumSalRepeaterHeadCount;
	
	/**
	 * 指名数(小計)
	 */
	private Long sumSalNominateCount;

	/**
	 * 客単価(小計)
	 */
	private BigDecimal sumSalTotalPerHeadCnt;

	/**
	 * 購入金額(小計)
	 */
	private Long sumSalTotal;

	/**
	 * 販売数(平均)
	 */
	private float aveSadAmount;

	/**
	 * 来店組数(平均)
	 */
	private float aveSalGroupCount;

	/**
	 * 来店人数(平均)
	 */
	private float aveSalHeadCount;

	/**
	 * 購入金額(平均)
	 */
	private float aveSalTotal;
	
	/**
	 * 時間帯
	 */
	private Integer timely;
	
	/**
	 * 曜日数
	 */
	private Integer weekCount;

	/**
	 * 売上件数
	 */
	private int salCnt;

	public float getAveSadAmount() {
		return aveSadAmount;
	}

	public void setAveSadAmount(float aveSadAmount) {
		this.aveSadAmount = aveSadAmount;
	}

	public float getAveSalGroupCount() {
		return aveSalGroupCount;
	}

	public void setAveSalGroupCount(float aveSalGroupCount) {
		this.aveSalGroupCount = aveSalGroupCount;
	}

	public float getAveSalHeadCount() {
		return aveSalHeadCount;
	}

	public void setAveSalHeadCount(float aveSalHeadCount) {
		this.aveSalHeadCount = aveSalHeadCount;
	}

	public float getAveSalTotal() {
		return aveSalTotal;
	}

	public void setAveSalTotal(float aveSalTotal) {
		this.aveSalTotal = aveSalTotal;
	}

	public Timestamp getCloseDateTime() {
		return closeDateTime;
	}

	public void setCloseDateTime(Timestamp closeDateTime) {
		this.closeDateTime = closeDateTime;
	}

	public boolean isHolidayFlg() {
		return holidayFlg;
	}

	public void setHolidayFlg(boolean holidayFlg) {
		this.holidayFlg = holidayFlg;
	}

	public Date getOpenDate() {
		return openDate;
	}

	public void setOpenDate(Date openDate) {
		this.openDate = openDate;
	}

	public Timestamp getOpenDateTime() {
		return openDateTime;
	}

	public void setOpenDateTime(Timestamp openDateTime) {
		this.openDateTime = openDateTime;
	}

	public Long getSumSadAmount() {
		return sumSadAmount;
	}

	public void setSumSadAmount(Long sumSadAmount) {
		this.sumSadAmount = sumSadAmount;
	}

	public Long getSumSalGroupCount() {
		return sumSalGroupCount;
	}

	public void setSumSalGroupCount(Long sumSalGroupCount) {
		this.sumSalGroupCount = sumSalGroupCount;
	}

	public Long getSumSalHeadCount() {
		return sumSalHeadCount;
	}

	public void setSumSalHeadCount(Long sumSalHeadCount) {
		this.sumSalHeadCount = sumSalHeadCount;
	}

	public Long getSumSalTotal() {
		return sumSalTotal;
	}

	public void setSumSalTotal(Long sumSalTotal) {
		this.sumSalTotal = sumSalTotal;
	}

	public Integer getTimely() {
		return timely;
	}

	public void setTimely(Integer timely) {
		this.timely = timely;
	}

	public Timestamp getUpSalesDate() {
		return upSalesDate;
	}

	public void setUpSalesDate(Timestamp upSalesDate) {
		this.upSalesDate = upSalesDate;
	}

	public String getWeekCd() {
		return weekCd;
	}

	public void setWeekCd(String weekCd) {
		this.weekCd = weekCd;
	}

	public Integer getWeekCount() {
		return weekCount;
	}

	public void setWeekCount(Integer weekCount) {
		this.weekCount = weekCount;
	}

	public String getWeekText() {
		return weekText;
	}

	public void setWeekText(String weekText) {
		this.weekText = weekText;
	}

	public String getOpenMonthly() {
		return openMonthly;
	}

	public void setOpenMonthly(String openMonthly) {
		this.openMonthly = openMonthly;
	}
	
	/**
	 * @return sumSalFirstHeadCount
	 */
	public Long getSumSalFirstHeadCount() {
		return sumSalFirstHeadCount;
	}

	/**
	 * @param sumSalFirstHeadCount セットする sumSalFirstHeadCount
	 */
	public void setSumSalFirstHeadCount(Long sumSalFirstHeadCount) {
		this.sumSalFirstHeadCount = sumSalFirstHeadCount;
	}

	/**
	 * @return sumSalRepeaterHeadCount
	 */
	public Long getSumSalRepeaterHeadCount() {
		return sumSalRepeaterHeadCount;
	}

	/**
	 * @param sumSalRepeaterHeadCount セットする sumSalRepeaterHeadCount
	 */
	public void setSumSalRepeaterHeadCount(Long sumSalRepeaterHeadCount) {
		this.sumSalRepeaterHeadCount = sumSalRepeaterHeadCount;
	}

	/**
	 * @return sumSalTotalPerHeadCnt
	 */
	public BigDecimal getSumSalTotalPerHeadCnt() {
		return sumSalTotalPerHeadCnt;
	}

	/**
	 * @param sumSalTotalPerHeadCnt セットする sumSalTotalPerHeadCnt
	 */
	public void setSumSalTotalPerHeadCnt(BigDecimal sumSalTotalPerHeadCnt) {
		this.sumSalTotalPerHeadCnt = sumSalTotalPerHeadCnt;
	}

	/**
	 * 客単価を桁合わせして返す
	 * @return sumSalTotalPerHeadCntDisp
	 */
	public String getSumSalTotalPerHeadCntDisp(){
		if(this.sumSalTotalPerHeadCnt != null){
			return GrStr.fractionSpace(this.sumSalTotalPerHeadCnt.toString(), 1, "&nbsp;", true);
		}else{
			return null;
		}
		
	}

	/**
	 * @return sumSalNominateCount
	 */
	public Long getSumSalNominateCount() {
		return sumSalNominateCount;
	}

	/**
	 * @param sumSalNominateCount セットする sumSalNominateCount
	 */
	public void setSumSalNominateCount(Long sumSalNominateCount) {
		this.sumSalNominateCount = sumSalNominateCount;
	}

	/**
	 * @return salCnt
	 */
	public int getSalCnt() {
		return salCnt;
	}

	/**
	 * @param salCnt セットする salCnt
	 */
	public void setSalCnt(int salCnt) {
		this.salCnt = salCnt;
	}


	/**
	 * 詳細表示フラグ
	 * @return detailDispFlg
	 */
	public boolean isDetailDispFlg() {
		if (this.salCnt != 0) {
			return true;
		}
		return false;
	}
}
