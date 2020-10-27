/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;


/**
 * 分析データ情報DTO
 * (一人当たり単価・一人当たり注文商品数)
 * @author ootsubo
 *
 */
public class AnalyzeDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 5068183633760923908L;

	/**
	 * 売上日時
	 */
	private Timestamp upSalesDate;
	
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
	 * 一人当たり平均単価
	 * 02207
	 */
	private BigDecimal upUnitPriceAvg;
	
	/**
	 * 一人当たり平均注文商品数
	 * 02208
	 */
	private BigDecimal orderCntAvg;
	
	/**
	 * 客席回転数
	 * 02209
	 */
	private BigDecimal salHeadCntPerSeat;	
	/**
	 * 入客数
	 * 02209
	 */
	private Integer salesHeadCount;	
//	/**
//	 * 客席数
//	 * 02209
//	 */
//	private Integer psmSeatCnt;

	/**
	 * 売上高
	 * 02211
	 */
	private BigDecimal salesTotal;	
	/**
	 * 一組当たり平均単価
	 * 02219
	 */
	private BigDecimal upGroupPriceAvg;
	
	/**
	 * 一組当たり平均注文商品数
	 * 02219
	 */
	private BigDecimal orderGrpAvg;
	/**
	 * 原材料使用量
	 * 02205
	 */
	private BigDecimal materialAmount;

	/**
	 * コンストラクタ
	 * @param upSalesDate
	 */
	public AnalyzeDataDto
	( final Timestamp upSalesDate, final String weekCd, final String weekText, final boolean holidayFlg ) {
		
		this.upSalesDate = upSalesDate;
		this.weekCd = weekCd;
		this.weekText = weekText;
		this.holidayFlg = holidayFlg;
	}


	/**
	 * @return upSalesDate
	 */
	public Timestamp getUpSalesDate() {
		return upSalesDate;
	}


	/**
	 * @param upSalesDate 設定する upSalesDate
	 */
	public void setUpSalesDate(Timestamp upSalesDate) {
		this.upSalesDate = upSalesDate;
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
	 * @return closeDateTime
	 */
	public Timestamp getCloseDateTime() {
		return closeDateTime;
	}


	/**
	 * @param closeDateTime 設定する closeDateTime
	 */
	public void setCloseDateTime(Timestamp closeDateTime) {
		this.closeDateTime = closeDateTime;
	}


	/**
	 * @return openDateTime
	 */
	public Timestamp getOpenDateTime() {
		return openDateTime;
	}


	/**
	 * @param openDateTime 設定する openDateTime
	 */
	public void setOpenDateTime(Timestamp openDateTime) {
		this.openDateTime = openDateTime;
	}


	/**
	 * @return orderCntAvg
	 */
	public BigDecimal getOrderCntAvg() {
		return orderCntAvg;
	}


	/**
	 * @param orderCntAvg 設定する orderCntAvg
	 */
	public void setOrderCntAvg(BigDecimal orderCntAvg) {
		this.orderCntAvg = orderCntAvg;
	}


	/**
	 * @return upUnitPriceAvg
	 */
	public BigDecimal getUpUnitPriceAvg() {
		return upUnitPriceAvg;
	}


	/**
	 * @param upUnitPriceAvg 設定する upUnitPriceAvg
	 */
	public void setUpUnitPriceAvg(BigDecimal upUnitPriceAvg) {
		this.upUnitPriceAvg = upUnitPriceAvg;
	}



	/**
	 * @return salHeadCntPerSeat
	 */
	public BigDecimal getSalHeadCntPerSeat() {
		return salHeadCntPerSeat;
	}


	/**
	 * @param salHeadCntPerSeat 設定する salHeadCntPerSeat
	 */
	public void setSalHeadCntPerSeat(BigDecimal salHeadCntPerSeat) {
		this.salHeadCntPerSeat = salHeadCntPerSeat;
	}


	/**
	 * @return salesTotal
	 */
	public BigDecimal getSalesTotal() {
		return salesTotal;
	}


	/**
	 * @param salesTotal 設定する salesTotal
	 */
	public void setSalesTotal(BigDecimal salesTotal) {
		this.salesTotal = salesTotal;
	}


//	/**
//	 * @return psmSeatCnt
//	 */
//	public Integer getPsmSeatCnt() {
//		return psmSeatCnt;
//	}
//
//
//	/**
//	 * @param psmSeatCnt 設定する psmSeatCnt
//	 */
//	public void setPsmSeatCnt(Integer psmSeatCnt) {
//		this.psmSeatCnt = psmSeatCnt;
//	}


	/**
	 * @return salesHeadCount
	 */
	public Integer getSalesHeadCount() {
		return salesHeadCount;
	}


	/**
	 * @param salesHeadCount 設定する salesHeadCount
	 */
	public void setSalesHeadCount(Integer salesHeadCount) {
		this.salesHeadCount = salesHeadCount;
	}


	/**
	 * @return orderGrpAvg
	 */
	public BigDecimal getOrderGrpAvg() {
		return orderGrpAvg;
	}


	/**
	 * @param orderGrpAvg 設定する orderGrpAvg
	 */
	public void setOrderGrpAvg(BigDecimal orderGrpAvg) {
		this.orderGrpAvg = orderGrpAvg;
	}


	/**
	 * @return upGroupPriceAvg
	 */
	public BigDecimal getUpGroupPriceAvg() {
		return upGroupPriceAvg;
	}


	/**
	 * @param upGroupPriceAvg 設定する upGroupPriceAvg
	 */
	public void setUpGroupPriceAvg(BigDecimal upGroupPriceAvg) {
		this.upGroupPriceAvg = upGroupPriceAvg;
	}


	/**
	 * @return materialAmount
	 */
	public BigDecimal getMaterialAmount() {
		return materialAmount;
	}


	/**
	 * @param materialAmount 設定する materialAmount
	 */
	public void setMaterialAmount(BigDecimal materialAmount) {
		this.materialAmount = materialAmount;
	}



}
