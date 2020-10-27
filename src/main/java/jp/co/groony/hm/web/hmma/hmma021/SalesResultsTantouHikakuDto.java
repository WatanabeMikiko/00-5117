/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.List;

import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.util.GrStr;


/**
 * 担当別売上実績DTO
 * @author t.yasojima
 *
 */
public class SalesResultsTantouHikakuDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 4012062499044630246L;

	/**
	 * 担当コード
	 */
	private String srthHaUserId;

	/**
	 * 担当名
	 */
	private String srthHaUserName;

	/**
	 * 担当名文字数カット
	 */
	private String srthHaUserCutNameDsp;

	/**
	/**
	 * 順位
	 */
	private Integer rankingNo;

	/**
	 * オフィスコード
	 */
	private Integer thOfficeCd;

	/**
	 * 店舗グループ番号
	 */
	private Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	private String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	private String thTenpoGroupKbn;
	/**
	 * 総売上
	 */
	private Long thSalTotal;

	/**
	 * 総客数
	 */
	private Long thHeadCount;

	/**
	 * 総客単価
	 */
	private Long thSalUnitPrice;

	/**
	 * 技術売上（チケット込み）
	 */
	private Long gijutsuUriage;

	/**
	 * 技術客数（チケット込み）
	 */
	private Long gijutsuKyakusu;

	/**
	 * 技術単価
	 */
	private BigDecimal gijutsuTanka;

	/**
	 * 店販売上(社販込み）
	 */
	private Long tenpanUriage;

	/**
	 * 店販客数（社販込み）
	 */
	private Long tenpanKyakusu;

	/**
	 * 店販単価
	 */
	private BigDecimal tenpanTanka;

	/**
	 * 主担当者数
	 */
	private Integer mainTantouCount;

	/**
	 * 指名客数
	 */
	private Integer nominateCount;

	/**
	 * 客単価(全体単価）
	 */
	private BigDecimal thSalTotalPerHeadCnt;

	/**
	 * 指名技術売上
	 */
	private Long shimeiGijutsuUriage;

	/**
	 * 指名技術客数
	 */
	private Long shimeiGijutsuKyakusu;

	/**
	 * 指名技術単価
	 */
	private Long shimeiGijutsuTanka;

	/**
	 * フリー技術売上
	 */
	private Long freeGijutsuUriage;

	/**
	 * フリー技術客数
	 */
	private Long freeGijutsuKyakusu;

	/**
	 * フリー技術単価
	 */
	private Long freeGijutsuTanka;

	/**
	 * 男性客売上
	 */
	private Long manUriage;

	/**
	 * 男性客客数
	 */
	private Long manKyakusu;

	/**
	 * 男性客単価
	 */
	private Long manTanka;

	/**
	 * 女性客売上
	 */
	private Long womanUriage;

	/**
	 * 女性客客数
	 */
	private Long womanKyakusu;

	/**
	 * 女性客単価
	 */
	private Long womanTanka;

	/**
	 * 性別不明客売上
	 */
	private Long otherManUriage;

	/**
	 * 性別不明客客数
	 */
	private Long otherManKyakusu;

	/**
	 * 性別不明客単価
	 */
	private Long otherManTanka;

	/**
	 * チャージチケット利用
	 */
	private Long chargeTicketsUsed;

	/**
	 * コースチケット利用
	 */
	private Long courseTicketsUsed;

	/**
	 * 新規客売上
	 */
	private Long visitFirstUriage;

	/**
	 * 新規客客数
	 */
	private Long visitFirstKyakusu;

	/**
	 * 新規客単価
	 */
	private Long visitFirstTanka;

	/**
	 * 再来客売上
	 */
	private Long visitSecondUriage;

	/**
	 * チケット販売売上
	 */
	private Long ticketUriage;

	/**
	 * チケット販売客数
	 */
	private Long ticketKyakusu;

	/**
	 * 店販売上(社販抜き）
	 */
	private Long tenpanSyahannukiUriage;

	/**
	 * 店販客数(社販抜き）
	 */
	private Long tenpanSyahannukiKyakusu;

	/**
	 * 社販売上
	 */
	private Long syahanUriage;

	/**
	 * 指名料金売上
	 */
	private Long shimeiryoukinUriage;

	/**
	 * 入会金売上
	 */
	private Long nyukaikinUriage;

	/**
	 * 解約料
	 */
	private Long cancellationFee;

	/**
	 * 社販購入者数
	 */
	private Long syahanKonyusyasu;

	/**
	 * 新規客再来数
	 */
	private Integer visitFirst3MonthKyakusu;

	/**
	 * 2回目客再来数
	 */
	private Integer visitSecond3MonthKyakusu;

	/**
	 * 3回目客再来数
	 */
	private Integer visitThird3MonthKyakusu;

	/**
	 * 固定客再来数
	 */
	private Integer visitFourth3MonthKyakusu;

	/**
	 * 総再来客数
	 */
	private Integer visitTotal3MonthKyakusu;

	/**
	 * 新規客再来率
	 */
	private BigDecimal visitFirst3Month;

	/**
	 * 2回目客再来率
	 */
	private BigDecimal visitSecond3Month;

	/**
	 * 3回目客再来率
	 */
	private BigDecimal visitThird3Month;

	/**
	 * 固定客再来率
	 */
	private BigDecimal visitFourth3Month;

	/**
	 * 総再来率
	 */
	private BigDecimal visitTotal3Month;

	/**
	 *  新規客再来率
	 */
	private String visitFirst3MonthDisp;

	/**
	 * 2回目客再来率
	 */
	private String visitSecond3MonthDisp;

	/**
	 * 3回目客再来率
	 */
	private String visitThird3MonthDisp;

	/**
	 * 固定客再来率
	 */
	private String visitFourth3MonthDisp;

	/**
	 * 総再来率
	 */
	private String visitTotal3MonthDisp;

	/**
	 * 再来客客数
	 */
	private Long visitSecondKyakusu;

	/**
	 * 再来客単価
	 */
	private Long visitSecondTanka;

	/**
	 * 固定客売上
	 */
	private Long visitKoteiUriage;

	/**
	 * 固定客客数
	 */
	private Long visitKoteiKyakusu;

	/**
	 * 固定客単価
	 */
	private Long visitKoteiTanka;

	/**
	 * ごぶさた客売上
	 */
	private Long visitSilenceUriage;

	/**
	 * ごぶさた客客数
	 */
	private Long visitSilenceKyakusu;

	/**
	 * ごぶさた客単価
	 */
	private Long visitSilenceTanka;

	/**
	 * スコア
	 */
	private Integer score;

	/**
	 * 勤怠管理：出勤時間(時)
	 */
	private String workStartTimeHourDisp;

	/**
	 * 勤怠管理：出勤時間(分)
	 */
	private String workStartTimeMinuteDisp;

	/**
	 * 勤怠管理：退勤時間(時)
	 */
	private String workEndTimeHourDisp;

	/**
	 * 勤怠管理：退勤時間(分)
	 */
	private String workEndTimeMinuteDisp;

	/**
	 * 勤怠管理：稼動時間(時)
	 */
	private String workTimeHourDisp;

	/**
	 * 勤怠管理：稼動時間(分)
	 */
	private String workTimeMinuteDisp;

	/**
	 * 勤怠管理：休憩時間(時)
	 */
	private String restTimeHourDisp;

	/**
	 * 勤怠管理：休憩時間(分)
	 */
	private String restTimeMinuteDisp;

	/**
	 * 勤怠管理：残業時間(時)
	 */
	private String overtimeWorkHourDisp;

	/**
	 * 勤怠管理：残業時間(分)
	 */
	private String overtimeWorkMinuteDisp;

	/**
	 * 勤怠管理：折衝・その他時間(時)
	 */
	private String otherTimeHourDisp;

	/**
	 * 勤怠管理：折衝・その他時間(分)
	 */
	private String otherTimeMinuteDisp;

	/**
	 * 店舗名称（表示用）
	 */
	private String tenpoGroupNameDisp;

	/**
	 * 売上実績開始日
	 */
	private Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	private Timestamp uriageEndDate;

	/**
	 * 技術売上(チケット抜き）
	 */
	private Long gijutsuTicketnukiUriage;

	/**
	 * 技術客数(チケット抜き）
	 */
	private Long gijutsuTicketnukiKyakusu;

	/**
	 * チケット利用額
	 */
	private Long ticketUsed;

	/**
	 * 新規 売上
	 */
	private Long shinkiUriage;

	/**
	 * 再来 売上
	 */
	private Long sairaiUriage;

	/**
	 * 固定 売上
	 */
	private Long koteiUriage;

	/**
	 * 再来+固定 売上
	 */
	private Long sairaiKoteiUriage;

	/**
	 * 人時生産性
	 */
	private BigDecimal saleTotalParWorkTime;

	/**
	 * 実働時間（分）
	 */
	private Integer workTime;

	/**
	 * 施術時間（分）
	 */
	private Integer workingMins;

	/**
	 * 画面表示用施術時間（時）
	 */
	private String workingMinsHourDisp;

	/**
	 * 画面表示用施術時間（分）
	 */
	private String workingMinsMinuteDisp;

	/**
	 * 施術回数
	 */
	private Integer workingCount;

	/**
	 * 画面表示用 施術回数
	 */
	private String workingCountDisp;

	/**
	 * 画面表示用 平均施術時間（時）
	 */
	private String averageWorkingMinsHourDisp;

	/**
	 * 画面表示用 平均施術時間（分）
	 */
	private String averageWorkingMinsMinuteDisp;

	/**
	 * スタッフ稼働率
	 */
	private String staffOccupancyRate;

	// ----- 割引券割引 -----
	/**
	 * 割引券(商品割引)割引
	 */
	private List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems;

	/**
	 * 割引券(合計割引)割引
	 */
	private List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems;

	/**
	 * 商品グループリスト
	 */
	private List<SrthScissorsGoodsGroupDto> goodsGroupJissekiItems;

	/**
	 * @return score
	 */
	public Integer getScore() {
		return score;
	}

	/**
	 * @param score セットする score
	 */
	public void setScore(Integer score) {
		this.score = score;
	}

	/**
	 * @return rankingNo
	 */
	public Integer getRankingNo() {
		return rankingNo;
	}

	/**
	 * @param rankingNo セットする rankingNo
	 */
	public void setRankingNo(Integer rankingNo) {
		this.rankingNo = rankingNo;
	}

	/**
	 * @return thHeadCount
	 */
	public Long getThHeadCount() {
		return thHeadCount;
	}

	/**
	 * @param thHeadCount 設定する thHeadCount
	 */
	public void setThHeadCount(Long thHeadCount) {
		this.thHeadCount = thHeadCount;
	}

	/**
	 * @return thSalTotal
	 */
	public Long getThSalTotal() {
		return thSalTotal;
	}

	/**
	 * @param thSalTotal 設定する thSalTotal
	 */
	public void setThSalTotal(Long thSalTotal) {
		this.thSalTotal = thSalTotal;
	}

	/**
	 * @return thSalTotalPerHeadCnt
	 */
	public BigDecimal getThSalTotalPerHeadCnt() {
		return thSalTotalPerHeadCnt;
	}

	/**
	 * @param thSalTotalPerHeadCnt 設定する thSalTotalPerHeadCnt
	 */
	public void setThSalTotalPerHeadCnt(BigDecimal thSalTotalPerHeadCnt) {
		this.thSalTotalPerHeadCnt = thSalTotalPerHeadCnt;
	}

	/**
	 * @return thTenpoGroupKbn
	 */
	public String getThTenpoGroupKbn() {
		return thTenpoGroupKbn;
	}

	/**
	 * @param thTenpoGroupKbn 設定する thTenpoGroupKbn
	 */
	public void setThTenpoGroupKbn(String thTenpoGroupKbn) {
		this.thTenpoGroupKbn = thTenpoGroupKbn;
	}

	/**
	 * @return thTenpoGroupName
	 */
	public String getThTenpoGroupName() {
		return thTenpoGroupName;
	}

	/**
	 * @param thTenpoGroupName 設定する thTenpoGroupName
	 */
	public void setThTenpoGroupName(String thTenpoGroupName) {
		this.thTenpoGroupName = thTenpoGroupName;
	}


	/**
	 * @return thSalTotalPerHeadCntDisp
	 */
	public String getThSalTotalPerHeadCntDisp() {
		if (thSalTotalPerHeadCnt != null) {
			return GrStr.fractionSpace(String.valueOf(this.thSalTotalPerHeadCnt.floatValue()), 1, "&nbsp;", true);
		}
		return null;
	}

	/**
	 * @return gijutsuTanka
	 */
	public String getGijutsuTankaDisp() {
		if (gijutsuTanka != null) {
			return GrStr.fractionSpace(String.valueOf(this.gijutsuTanka.floatValue()), 1, "&nbsp;", true);
		}
		return null;
	}

	/**
	 * @return tenpanTanka
	 */
	public String getTenpanTankaDisp() {
		if (tenpanTanka != null) {
			return GrStr.fractionSpace(String.valueOf(this.tenpanTanka.floatValue()), 1, "&nbsp;", true);
		}
		return null;
	}

	/**
	 * @return thOfficeCd
	 */
	public Integer getThOfficeCd() {
		return thOfficeCd;
	}

	/**
	 * @param thOfficeCd セットする thOfficeCd
	 */
	public void setThOfficeCd(Integer thOfficeCd) {
		this.thOfficeCd = thOfficeCd;
	}

	/**
	 * @return thTenpoGroupNo
	 */
	public Integer getThTenpoGroupNo() {
		return thTenpoGroupNo;
	}

	/**
	 * @param thTenpoGroupNo セットする thTenpoGroupNo
	 */
	public void setThTenpoGroupNo(Integer thTenpoGroupNo) {
		this.thTenpoGroupNo = thTenpoGroupNo;
	}

	/**
	 * @return gijutsuUriage
	 */
	public Long getGijutsuUriage() {
		return gijutsuUriage;
	}

	/**
	 * @param gijutsuUriage セットする gijutsuUriage
	 */
	public void setGijutsuUriage(Long gijutsuUriage) {
		this.gijutsuUriage = gijutsuUriage;
	}

	/**
	 * @return gijutsuKyakusu
	 */
	public Long getGijutsuKyakusu() {
		return gijutsuKyakusu;
	}

	/**
	 * @param gijutsuKyakusu セットする gijutsuKyakusu
	 */
	public void setGijutsuKyakusu(Long gijutsuKyakusu) {
		this.gijutsuKyakusu = gijutsuKyakusu;
	}

	/**
	 * @return tenpanUriage
	 */
	public Long getTenpanUriage() {
		return tenpanUriage;
	}

	/**
	 * @param tenpanUriage セットする tenpanUriage
	 */
	public void setTenpanUriage(Long tenpanUriage) {
		this.tenpanUriage = tenpanUriage;
	}

	/**
	 * @return tenpanKyakusu
	 */
	public Long getTenpanKyakusu() {
		return tenpanKyakusu;
	}

	/**
	 * @param tenpanKyakusu セットする tenpanKyakusu
	 */
	public void setTenpanKyakusu(Long tenpanKyakusu) {
		this.tenpanKyakusu = tenpanKyakusu;
	}

	/**
	 * @return shimeiGijutsuUriage
	 */
	public Long getShimeiGijutsuUriage() {
		return shimeiGijutsuUriage;
	}

	/**
	 * @param shimeiGijutsuUriage セットする shimeiGijutsuUriage
	 */
	public void setShimeiGijutsuUriage(Long shimeiGijutsuUriage) {
		this.shimeiGijutsuUriage = shimeiGijutsuUriage;
	}

	/**
	 * @return shimeiGijutsuKyakusu
	 */
	public Long getShimeiGijutsuKyakusu() {
		return shimeiGijutsuKyakusu;
	}

	/**
	 * @param shimeiGijutsuKyakusu セットする shimeiGijutsuKyakusu
	 */
	public void setShimeiGijutsuKyakusu(Long shimeiGijutsuKyakusu) {
		this.shimeiGijutsuKyakusu = shimeiGijutsuKyakusu;
	}

	/**
	 * @return freeGijutsuUriage
	 */
	public Long getFreeGijutsuUriage() {
		return freeGijutsuUriage;
	}

	/**
	 * @param freeGijutsuUriage セットする freeGijutsuUriage
	 */
	public void setFreeGijutsuUriage(Long freeGijutsuUriage) {
		this.freeGijutsuUriage = freeGijutsuUriage;
	}

	/**
	 * @return freeGijutsuKyakusu
	 */
	public Long getFreeGijutsuKyakusu() {
		return freeGijutsuKyakusu;
	}

	/**
	 * @param freeGijutsuKyakusu セットする freeGijutsuKyakusu
	 */
	public void setFreeGijutsuKyakusu(Long freeGijutsuKyakusu) {
		this.freeGijutsuKyakusu = freeGijutsuKyakusu;
	}

	/**
	 * @return srthHaUserId
	 */
	public String getSrthHaUserId() {
		return srthHaUserId;
	}

	/**
	 * @param srthHaUserId 設定する srthHaUserId
	 */
	public void setSrthHaUserId(String srthHaUserId) {
		this.srthHaUserId = srthHaUserId;
	}

	/**
	 * @return srthHaUserName
	 */
	public String getSrthHaUserName() {
		return srthHaUserName;
	}

	/**
	 * @param srthHaUserName 設定する srthHaUserName
	 */
	public void setSrthHaUserName(String srthHaUserName) {
		this.srthHaUserName = srthHaUserName;
	}

	/**
	 * @return thSalUnitPrice
	 */
	public Long getThSalUnitPrice() {
		return thSalUnitPrice;
	}

	/**
	 * @param thSalUnitPrice セットする thSalUnitPrice
	 */
	public void setThSalUnitPrice(Long thSalUnitPrice) {
		this.thSalUnitPrice = thSalUnitPrice;
	}

	/**
	 * @return ticketUriage
	 */
	public Long getTicketUriage() {
		return ticketUriage;
	}

	/**
	 * @param ticketUriage セットする ticketUriage
	 */
	public void setTicketUriage(Long ticketUriage) {
		this.ticketUriage = ticketUriage;
	}

	/**
	 * @return ticketKyakusu
	 */
	public Long getTicketKyakusu() {
		return ticketKyakusu;
	}

	/**
	 * @param ticketKyakusu セットする ticketKyakusu
	 */
	public void setTicketKyakusu(Long ticketKyakusu) {
		this.ticketKyakusu = ticketKyakusu;
	}

	/**
	 * @return tenpanSyahannukiUriage
	 */
	public Long getTenpanSyahannukiUriage() {
		return tenpanSyahannukiUriage;
	}

	/**
	 * @param tenpanSyahannukiUriage セットする tenpanSyahannukiUriage
	 */
	public void setTenpanSyahannukiUriage(Long tenpanSyahannukiUriage) {
		this.tenpanSyahannukiUriage = tenpanSyahannukiUriage;
	}

	/**
	 * @return tenpanSyahannukiKyakusu
	 */
	public Long getTenpanSyahannukiKyakusu() {
		return tenpanSyahannukiKyakusu;
	}

	/**
	 * @param tenpanSyahannukiKyakusu セットする tenpanSyahannukiKyakusu
	 */
	public void setTenpanSyahannukiKyakusu(Long tenpanSyahannukiKyakusu) {
		this.tenpanSyahannukiKyakusu = tenpanSyahannukiKyakusu;
	}

	/**
	 * @return syahanUriage
	 */
	public Long getSyahanUriage() {
		return syahanUriage;
	}

	/**
	 * @param syahanUriage セットする syahanUriage
	 */
	public void setSyahanUriage(Long syahanUriage) {
		this.syahanUriage = syahanUriage;
	}

	/**
	 * @return shimeiryoukinUriage
	 */
	public Long getShimeiryoukinUriage() {
		return shimeiryoukinUriage;
	}

	/**
	 * @param shimeiryoukinUriage セットする simeiryoukinUriage
	 */
	public void setShimeiryoukinUriage(Long shimeiryoukinUriage) {
		this.shimeiryoukinUriage = shimeiryoukinUriage;
	}

	/**
	 * @return nyukaikinUriage
	 */
	public Long getNyukaikinUriage() {
		return nyukaikinUriage;
	}

	/**
	 * @param nyukaikinUriage セットする nyukaikinUriage
	 */
	public void setNyukaikinUriage(Long nyukaikinUriage) {
		this.nyukaikinUriage = nyukaikinUriage;
	}

	/**
	 * @return syahanKonyusyasu
	 */
	public Long getSyahanKonyusyasu() {
		return syahanKonyusyasu;
	}

	/**
	 * @param syahanKonyusyasu セットする syahanKonyusyasu
	 */
	public void setSyahanKonyusyasu(Long syahanKonyusyasu) {
		this.syahanKonyusyasu = syahanKonyusyasu;
	}

	/**
	 * @return gijutsuTanka
	 */
	public BigDecimal getGijutsuTanka() {
		return gijutsuTanka;
	}

	/**
	 * @param gijutsuTanka セットする gijutsuTanka
	 */
	public void setGijutsuTanka(BigDecimal gijutsuTanka) {
		this.gijutsuTanka = gijutsuTanka;
	}

	/**
	 * @return tenpanTanka
	 */
	public BigDecimal getTenpanTanka() {
		return tenpanTanka;
	}

	/**
	 * @param tenpanTanka セットする tenpanTanka
	 */
	public void setTenpanTanka(BigDecimal tenpanTanka) {
		this.tenpanTanka = tenpanTanka;
	}

	/**
	 * @return srthHaUserCutNameDsp
	 */
	public String getSrthHaUserCutNameDsp() {
		return srthHaUserCutNameDsp;
	}
	/**
	 * @param srthHaUserCutNameDsp 設定する srthHaUserCutNameDsp
	 */
	public void setSrthHaUserCutNameDsp(String srthHaUserCutNameDsp) {
		this.srthHaUserCutNameDsp = srthHaUserCutNameDsp;
	}

	/**
	 * @return mainTantouCount
	 */
	public Integer getMainTantouCount() {
		return mainTantouCount;
	}

	/**
	 * @param mainTantouCount セットする mainTantouCount
	 */
	public void setMainTantouCount(Integer mainTantouCount) {
		this.mainTantouCount = mainTantouCount;
	}

	/**
	 * @return visitFirst3Month
	 */
	public BigDecimal getVisitFirst3Month() {
		return visitFirst3Month;
	}

	/**
	 * @param visitFirst3Month セットする visitFirst3Month
	 */
	public void setVisitFirst3Month(BigDecimal visitFirst3Month) {
		this.visitFirst3Month = visitFirst3Month;
	}

	/**
	 * @return visitSecond3Month
	 */
	public BigDecimal getVisitSecond3Month() {
		return visitSecond3Month;
	}

	/**
	 * @param visitSecond3Month セットする visitSecond3Month
	 */
	public void setVisitSecond3Month(BigDecimal visitSecond3Month) {
		this.visitSecond3Month = visitSecond3Month;
	}

	/**
	 * @return visitThird3Month
	 */
	public BigDecimal getVisitThird3Month() {
		return visitThird3Month;
	}

	/**
	 * @param visitThird3Month セットする visitThird3Month
	 */
	public void setVisitThird3Month(BigDecimal visitThird3Month) {
		this.visitThird3Month = visitThird3Month;
	}

	/**
	 * @return visitFourth3Month
	 */
	public BigDecimal getVisitFourth3Month() {
		return visitFourth3Month;
	}

	/**
	 * @param visitFourth3Month セットする visitFourth3Month
	 */
	public void setVisitFourth3Month(BigDecimal visitFourth3Month) {
		this.visitFourth3Month = visitFourth3Month;
	}

	/**
	 * @return visitFirst3MonthDisp
	 */
	public String getVisitFirst3MonthDisp() {
		return visitFirst3MonthDisp;
	}

	/**
	 * @param visitFirst3MonthDisp セットする visitFirst3MonthDisp
	 */
	public void setVisitFirst3MonthDisp(String visitFirst3MonthDisp) {
		this.visitFirst3MonthDisp = visitFirst3MonthDisp;
	}

	/**
	 * @return visitSecond3MonthDisp
	 */
	public String getVisitSecond3MonthDisp() {
		return visitSecond3MonthDisp;
	}

	/**
	 * @param visitSecond3MonthDisp セットする visitSecond3MonthDisp
	 */
	public void setVisitSecond3MonthDisp(String visitSecond3MonthDisp) {
		this.visitSecond3MonthDisp = visitSecond3MonthDisp;
	}

	/**
	 * @return visitThird3MonthDisp
	 */
	public String getVisitThird3MonthDisp() {
		return visitThird3MonthDisp;
	}

	/**
	 * @param visitThird3MonthDisp セットする visitThird3MonthDisp
	 */
	public void setVisitThird3MonthDisp(String visitThird3MonthDisp) {
		this.visitThird3MonthDisp = visitThird3MonthDisp;
	}

	/**
	 * @return visitFourth3MonthDisp
	 */
	public String getVisitFourth3MonthDisp() {
		return visitFourth3MonthDisp;
	}

	/**
	 * @param visitFourth3MonthDisp セットする visitFourth3MonthDisp
	 */
	public void setVisitFourth3MonthDisp(String visitFourth3MonthDisp) {
		this.visitFourth3MonthDisp = visitFourth3MonthDisp;
	}

	/**
	 * @return visitFirst3MonthKyakusu
	 */
	public Integer getVisitFirst3MonthKyakusu() {
		return visitFirst3MonthKyakusu;
	}

	/**
	 * @param visitFirst3MonthKyakusu セットする visitFirst3MonthKyakusu
	 */
	public void setVisitFirst3MonthKyakusu(Integer visitFirst3MonthKyakusu) {
		this.visitFirst3MonthKyakusu = visitFirst3MonthKyakusu;
	}

	/**
	 * @return visitSecond3MonthKyakusu
	 */
	public Integer getVisitSecond3MonthKyakusu() {
		return visitSecond3MonthKyakusu;
	}

	/**
	 * @param visitSecond3MonthKyakusu セットする visitSecond3MonthKyakusu
	 */
	public void setVisitSecond3MonthKyakusu(Integer visitSecond3MonthKyakusu) {
		this.visitSecond3MonthKyakusu = visitSecond3MonthKyakusu;
	}

	/**
	 * @return visitThird3MonthKyakusu
	 */
	public Integer getVisitThird3MonthKyakusu() {
		return visitThird3MonthKyakusu;
	}

	/**
	 * @param visitThird3MonthKyakusu セットする visitThird3MonthKyakusu
	 */
	public void setVisitThird3MonthKyakusu(Integer visitThird3MonthKyakusu) {
		this.visitThird3MonthKyakusu = visitThird3MonthKyakusu;
	}

	/**
	 * @return visitFourth3MonthKyakusu
	 */
	public Integer getVisitFourth3MonthKyakusu() {
		return visitFourth3MonthKyakusu;
	}

	/**
	 * @param visitFourth3MonthKyakusu セットする visitFourth3MonthKyakusu
	 */
	public void setVisitFourth3MonthKyakusu(Integer visitFourth3MonthKyakusu) {
		this.visitFourth3MonthKyakusu = visitFourth3MonthKyakusu;
	}

	/**
	 * @return visitTotal3MonthKyakusu
	 */
	public Integer getVisitTotal3MonthKyakusu() {
		return visitTotal3MonthKyakusu;
	}

	/**
	 * @param visitTotal3MonthKyakusu セットする visitTotal3MonthKyakusu
	 */
	public void setVisitTotal3MonthKyakusu(Integer visitTotal3MonthKyakusu) {
		this.visitTotal3MonthKyakusu = visitTotal3MonthKyakusu;
	}

	/**
	 * @return visitTotal3Month
	 */
	public BigDecimal getVisitTotal3Month() {
		return visitTotal3Month;
	}

	/**
	 * @param visitTotal3Month セットする visitTotal3Month
	 */
	public void setVisitTotal3Month(BigDecimal visitTotal3Month) {
		this.visitTotal3Month = visitTotal3Month;
	}

	/**
	 * @return visitTotal3MonthDisp
	 */
	public String getVisitTotal3MonthDisp() {
		return visitTotal3MonthDisp;
	}

	/**
	 * @param visitTotal3MonthDisp セットする visitTotal3MonthDisp
	 */
	public void setVisitTotal3MonthDisp(String visitTotal3MonthDisp) {
		this.visitTotal3MonthDisp = visitTotal3MonthDisp;
	}

	/**
	 * @return cancellationFee
	 */
	public Long getCancellationFee() {
		return cancellationFee;
	}

	/**
	 * @param cancellationFee セットする cancellationFee
	 */
	public void setCancellationFee(Long cancellationFee) {
		this.cancellationFee = cancellationFee;
	}

	/**
	 * @param workStartTimeHourDisp セットする workStartTimeHourDisp
	 */
	public void setWorkStartTimeHourDisp(String workStartTimeHourDisp) {
		this.workStartTimeHourDisp = workStartTimeHourDisp.trim();
	}

	/**
	 * @return workStartTimeHourDisp
	 */
	public String getWorkStartTimeHourDisp() {
		return workStartTimeHourDisp;
	}

	/**
	 * @param workStartTimeMinuteDisp セットする workStartTimeMinuteDisp
	 */
	public void setWorkStartTimeMinuteDisp(String workStartTimeMinuteDisp) {
		this.workStartTimeMinuteDisp = workStartTimeMinuteDisp.trim();
	}

	/**
	 * @return workStartTimeMinuteDisp
	 */
	public String getWorkStartTimeMinuteDisp() {
		return workStartTimeMinuteDisp;
	}

	/**
	 * @param workEndTimeHourDisp セットする workEndTimeHourDisp
	 */
	public void setWorkEndTimeHourDisp(String workEndTimeHourDisp) {
		this.workEndTimeHourDisp = workEndTimeHourDisp.trim();
	}

	/**
	 * @return workEndTimeHourDisp
	 */
	public String getWorkEndTimeHourDisp() {
		return workEndTimeHourDisp;
	}

	/**
	 * @param workEndTimeMinuteDisp セットする workEndTimeMinuteDisp
	 */
	public void setWorkEndTimeMinuteDisp(String workEndTimeMinuteDisp) {
		this.workEndTimeMinuteDisp = workEndTimeMinuteDisp.trim();
	}

	/**
	 * @return workEndTimeMinuteDisp
	 */
	public String getWorkEndTimeMinuteDisp() {
		return workEndTimeMinuteDisp;
	}

	/**
	 * @param workTimeHourDisp セットする workTimeHourDisp
	 */
	public void setWorkTimeHourDisp(String workTimeHourDisp) {
		this.workTimeHourDisp = workTimeHourDisp.trim();
	}

	/**
	 * @return workTimeHourDisp
	 */
	public String getWorkTimeHourDisp() {
		return workTimeHourDisp;
	}

	/**
	 * @param workTimeMinuteDisp セットする workTimeMinuteDisp
	 */
	public void setWorkTimeMinuteDisp(String workTimeMinuteDisp) {
		this.workTimeMinuteDisp = workTimeMinuteDisp.trim();
	}

	/**
	 * @return workTimeMinuteDisp
	 */
	public String getWorkTimeMinuteDisp() {
		return workTimeMinuteDisp;
	}

	/**
	 * @param restTimeHourDisp セットする restTimeHourDisp
	 */
	public void setRestTimeHourDisp(String restTimeHourDisp) {
		this.restTimeHourDisp = restTimeHourDisp.trim();
	}

	/**
	 * @return restTimeHourDisp
	 */
	public String getRestTimeHourDisp() {
		return restTimeHourDisp;
	}

	/**
	 * @param restTimeMinuteDisp セットする restTimeMinuteDisp
	 */
	public void setRestTimeMinuteDisp(String restTimeMinuteDisp) {
		this.restTimeMinuteDisp = restTimeMinuteDisp.trim();
	}

	/**
	 * @return restTimeMinuteDisp
	 */
	public String getRestTimeMinuteDisp() {
		return restTimeMinuteDisp;
	}

	/**
	 * @param overtimeWorkHourDisp セットする overtimeWorkHourDisp
	 */
	public void setOvertimeWorkHourDisp(String overtimeWorkHourDisp) {
		this.overtimeWorkHourDisp = overtimeWorkHourDisp.trim();
	}

	/**
	 * @return overtimeWorkHourDisp
	 */
	public String getOvertimeWorkHourDisp() {
		return overtimeWorkHourDisp;
	}

	/**
	 * @param overtimeWorkMinuteDisp セットする overtimeWorkMinuteDisp
	 */
	public void setOvertimeWorkMinuteDisp(String overtimeWorkMinuteDisp) {
		this.overtimeWorkMinuteDisp = overtimeWorkMinuteDisp.trim();
	}

	/**
	 * @return overtimeWorkMinuteDisp
	 */
	public String getOvertimeWorkMinuteDisp() {
		return overtimeWorkMinuteDisp;
	}

	/**
	 * @param otherTimeHourDisp セットする otherTimeHourDisp
	 */
	public void setOtherTimeHourDisp(String otherTimeHourDisp) {
		this.otherTimeHourDisp = otherTimeHourDisp.trim();
	}

	/**
	 * @return otherTimeHourDisp
	 */
	public String getOtherTimeHourDisp() {
		return otherTimeHourDisp;
	}

	/**
	 * @param otherTimeMinuteDisp セットする otherTimeMinuteDisp
	 */
	public void setOtherTimeMinuteDisp(String otherTimeMinuteDisp) {
		this.otherTimeMinuteDisp = otherTimeMinuteDisp.trim();
	}

	/**
	 * @return otherTimeMinuteDisp
	 */
	public String getOtherTimeMinuteDisp() {
		return otherTimeMinuteDisp;
	}

	/**
	 * @return nominateCount
	 */
	public Integer getNominateCount() {
		return nominateCount;
	}

	/**
	 * @param nominateCount セットする nominateCount
	 */
	public void setNominateCount(Integer nominateCount) {
		this.nominateCount = nominateCount;
	}

	/**
	 * @return gijutsuTicketnukiUriage
	 */
	public Long getGijutsuTicketnukiUriage() {
		return gijutsuTicketnukiUriage;
	}

	/**
	 * @param gijutsuTicketnukiUriage セットする gijutsuTicketnukiUriage
	 */
	public void setGijutsuTicketnukiUriage(Long gijutsuTicketnukiUriage) {
		this.gijutsuTicketnukiUriage = gijutsuTicketnukiUriage;
	}

	/**
	 * @return gijutsuTicketnukiKyakusu
	 */
	public Long getGijutsuTicketnukiKyakusu() {
		return gijutsuTicketnukiKyakusu;
	}

	/**
	 * @param gijutsuTicketnukiKyakusu セットする gijutsuTicketnukiKyakusu
	 */
	public void setGijutsuTicketnukiKyakusu(Long gijutsuTicketnukiKyakusu) {
		this.gijutsuTicketnukiKyakusu = gijutsuTicketnukiKyakusu;
	}

	/**
	 * @return ticketUsed
	 */
	public Long getTicketUsed() {
		return ticketUsed;
	}

	/**
	 * @param ticketUsed セットする ticketUsed
	 */
	public void setTicketUsed(Long ticketUsed) {
		this.ticketUsed = ticketUsed;
	}

	/**
	 * @return shinkiUriage
	 */
	public Long getShinkiUriage() {
		return shinkiUriage;
	}

	/**
	 * @param shinkiUriage セットする shinkiUriage
	 */
	public void setShinkiUriage(Long shinkiUriage) {
		this.shinkiUriage = shinkiUriage;
	}

	/**
	 * @return sairaiUriage
	 */
	public Long getSairaiUriage() {
		return sairaiUriage;
	}

	/**
	 * @param sairaiUriage セットする sairaiUriage
	 */
	public void setSairaiUriage(Long sairaiUriage) {
		this.sairaiUriage = sairaiUriage;
	}

	/**
	 * @return koteiUriage
	 */
	public Long getKoteiUriage() {
		return koteiUriage;
	}

	/**
	 * @param koteiUriage セットする koteiUriage
	 */
	public void setKoteiUriage(Long koteiUriage) {
		this.koteiUriage = koteiUriage;
	}

	/**
	 * @return sairaiKoteiUriage
	 */
	public Long getSairaiKoteiUriage() {
		return sairaiKoteiUriage;
	}

	/**
	 * @param sairaiKoteiUriage セットする sairaiKoteiUriage
	 */
	public void setSairaiKoteiUriage(Long sairaiKoteiUriage) {
		this.sairaiKoteiUriage = sairaiKoteiUriage;
	}

	/**
	 * @return saleTotalParWorkTime
	 */
	public BigDecimal getSaleTotalParWorkTime() {
		return saleTotalParWorkTime;
	}

	/**
	 * @param saleTotalParWorkTime セットする saleTotalParWorkTime
	 */
	public void setSaleTotalParWorkTime(BigDecimal saleTotalParWorkTime) {
		this.saleTotalParWorkTime = saleTotalParWorkTime;
	}

	// ----- 割引券割引 -----
	/**
	 * @return discountTicketGoodsItems
	 */
	public List<SalesReportDiscountTicketGoodsDto> getDiscountTicketGoodsItems() {
		return discountTicketGoodsItems;
	}
	/**
	 * @param discountTicketGoodsItems 設定する
	 */
	public void setDiscountTicketGoodsItems(List<SalesReportDiscountTicketGoodsDto> discountTicketGoodsItems) {
		this.discountTicketGoodsItems = discountTicketGoodsItems;
	}

	/**
	 * @return discountTicketTotalItems
	 */
	public List<SalesReportDiscountTicketTotalDto> getDiscountTicketTotalItems() {
		return discountTicketTotalItems;
	}
	/**
	 * @param discountTicketTotalItems 設定する
	 */
	public void setDiscountTicketTotalItems(List<SalesReportDiscountTicketTotalDto> discountTicketTotalItems) {
		this.discountTicketTotalItems = discountTicketTotalItems;
	}

	/**
	 * @return shimeiGijutsuTanka
	 */
	public Long getShimeiGijutsuTanka() {
		return shimeiGijutsuTanka;
	}

	/**
	 * @param shimeiGijutsuTanka セットする shimeiGijutsuTanka
	 */
	public void setShimeiGijutsuTanka(Long shimeiGijutsuTanka) {
		this.shimeiGijutsuTanka = shimeiGijutsuTanka;
	}

	/**
	 * @return freeGijutsuTanka
	 */
	public Long getFreeGijutsuTanka() {
		return freeGijutsuTanka;
	}

	/**
	 * @param freeGijutsuTanka セットする freeGijutsuTanka
	 */
	public void setFreeGijutsuTanka(Long freeGijutsuTanka) {
		this.freeGijutsuTanka = freeGijutsuTanka;
	}

	/**
	 * @return manUriage
	 */
	public Long getManUriage() {
		return manUriage;
	}

	/**
	 * @param manUriage セットする manUriage
	 */
	public void setManUriage(Long manUriage) {
		this.manUriage = manUriage;
	}

	/**
	 * @return manKyakusu
	 */
	public Long getManKyakusu() {
		return manKyakusu;
	}

	/**
	 * @param manKyakusu セットする manKyakusu
	 */
	public void setManKyakusu(Long manKyakusu) {
		this.manKyakusu = manKyakusu;
	}

	/**
	 * @return manTanka
	 */
	public Long getManTanka() {
		return manTanka;
	}

	/**
	 * @param manTanka セットする manTanka
	 */
	public void setManTanka(Long manTanka) {
		this.manTanka = manTanka;
	}

	/**
	 * @return womanUriage
	 */
	public Long getWomanUriage() {
		return womanUriage;
	}

	/**
	 * @param womanUriage セットする womanUriage
	 */
	public void setWomanUriage(Long womanUriage) {
		this.womanUriage = womanUriage;
	}

	/**
	 * @return womanKyakusu
	 */
	public Long getWomanKyakusu() {
		return womanKyakusu;
	}

	/**
	 * @param womanKyakusu セットする womanKyakusu
	 */
	public void setWomanKyakusu(Long womanKyakusu) {
		this.womanKyakusu = womanKyakusu;
	}

	/**
	 * @return womanTanka
	 */
	public Long getWomanTanka() {
		return womanTanka;
	}

	/**
	 * @param womanTanka セットする womanTanka
	 */
	public void setWomanTanka(Long womanTanka) {
		this.womanTanka = womanTanka;
	}

	/**
	 * @return otherManUriage
	 */
	public Long getOtherManUriage() {
		return otherManUriage;
	}

	/**
	 * @param otherManUriage セットする otherManUriage
	 */
	public void setOtherManUriage(Long otherManUriage) {
		this.otherManUriage = otherManUriage;
	}

	/**
	 * @return otherManKyakusu
	 */
	public Long getOtherManKyakusu() {
		return otherManKyakusu;
	}

	/**
	 * @param otherManKyakusu セットする otherManKyakusu
	 */
	public void setOtherManKyakusu(Long otherManKyakusu) {
		this.otherManKyakusu = otherManKyakusu;
	}

	/**
	 * @return otherManTanka
	 */
	public Long getOtherManTanka() {
		return otherManTanka;
	}

	/**
	 * @param otherManTanka セットする otherManTanka
	 */
	public void setOtherManTanka(Long otherManTanka) {
		this.otherManTanka = otherManTanka;
	}

	/**
	 * @return tenpoGroupNameDisp
	 */
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 * @param tenpoGroupNameDisp セットする tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * @return visitFirstUriage
	 */
	public Long getVisitFirstUriage() {
		return visitFirstUriage;
	}

	/**
	 * @param visitFirstUriage セットする visitFirstUriage
	 */
	public void setVisitFirstUriage(Long visitFirstUriage) {
		this.visitFirstUriage = visitFirstUriage;
	}

	/**
	 * @return visitFirstKyakusu
	 */
	public Long getVisitFirstKyakusu() {
		return visitFirstKyakusu;
	}

	/**
	 * @param visitFirstKyakusu セットする visitFirstKyakusu
	 */
	public void setVisitFirstKyakusu(Long visitFirstKyakusu) {
		this.visitFirstKyakusu = visitFirstKyakusu;
	}

	/**
	 * @return visitFirstTanka
	 */
	public Long getVisitFirstTanka() {
		return visitFirstTanka;
	}

	/**
	 * @param visitFirstTanka セットする visitFirstTanka
	 */
	public void setVisitFirstTanka(Long visitFirstTanka) {
		this.visitFirstTanka = visitFirstTanka;
	}

	/**
	 * @return visitSecondUriage
	 */
	public Long getVisitSecondUriage() {
		return visitSecondUriage;
	}

	/**
	 * @param visitSecondUriage セットする visitSecondUriage
	 */
	public void setVisitSecondUriage(Long visitSecondUriage) {
		this.visitSecondUriage = visitSecondUriage;
	}

	/**
	 * @return visitSecondKyakusu
	 */
	public Long getVisitSecondKyakusu() {
		return visitSecondKyakusu;
	}

	/**
	 * @param visitSecondKyakusu セットする visitSecondKyakusu
	 */
	public void setVisitSecondKyakusu(Long visitSecondKyakusu) {
		this.visitSecondKyakusu = visitSecondKyakusu;
	}

	/**
	 * @return visitSecondTanka
	 */
	public Long getVisitSecondTanka() {
		return visitSecondTanka;
	}

	/**
	 * @param visitSecondTanka セットする visitSecondTanka
	 */
	public void setVisitSecondTanka(Long visitSecondTanka) {
		this.visitSecondTanka = visitSecondTanka;
	}

	/**
	 * @return visitKoteiUriage
	 */
	public Long getVisitKoteiUriage() {
		return visitKoteiUriage;
	}

	/**
	 * @param visitKoteiUriage セットする visitKoteiUriage
	 */
	public void setVisitKoteiUriage(Long visitKoteiUriage) {
		this.visitKoteiUriage = visitKoteiUriage;
	}

	/**
	 * @return visitKoteiKyakusu
	 */
	public Long getVisitKoteiKyakusu() {
		return visitKoteiKyakusu;
	}

	/**
	 * @param visitKoteiKyakusu セットする visitKoteiKyakusu
	 */
	public void setVisitKoteiKyakusu(Long visitKoteiKyakusu) {
		this.visitKoteiKyakusu = visitKoteiKyakusu;
	}

	/**
	 * @return visitKoteiTanka
	 */
	public Long getVisitKoteiTanka() {
		return visitKoteiTanka;
	}

	/**
	 * @param visitKoteiTanka セットする visitKoteiTanka
	 */
	public void setVisitKoteiTanka(Long visitKoteiTanka) {
		this.visitKoteiTanka = visitKoteiTanka;
	}

	/**
	 * @return visitSilenceUriage
	 */
	public Long getVisitSilenceUriage() {
		return visitSilenceUriage;
	}

	/**
	 * @param visitSilenceUriage セットする visitSilenceUriage
	 */
	public void setVisitSilenceUriage(Long visitSilenceUriage) {
		this.visitSilenceUriage = visitSilenceUriage;
	}

	/**
	 * @return visitSilenceKyakusu
	 */
	public Long getVisitSilenceKyakusu() {
		return visitSilenceKyakusu;
	}

	/**
	 * @param visitSilenceKyakusu セットする visitSilenceKyakusu
	 */
	public void setVisitSilenceKyakusu(Long visitSilenceKyakusu) {
		this.visitSilenceKyakusu = visitSilenceKyakusu;
	}

	/**
	 * @return visitSilenceTanka
	 */
	public Long getVisitSilenceTanka() {
		return visitSilenceTanka;
	}

	/**
	 * @param visitSilenceTanka セットする visitSilenceTanka
	 */
	public void setVisitSilenceTanka(Long visitSilenceTanka) {
		this.visitSilenceTanka = visitSilenceTanka;
	}

	/**
	 * @return uriageStartDate
	 */
	public Timestamp getUriageStartDate() {
		return uriageStartDate;
	}

	/**
	 * @param uriageStartDate セットする uriageStartDate
	 */
	public void setUriageStartDate(Timestamp uriageStartDate) {
		this.uriageStartDate = uriageStartDate;
	}

	/**
	 * @return uriageEndDate
	 */
	public Timestamp getUriageEndDate() {
		return uriageEndDate;
	}

	/**
	 * @param uriageEndDate セットする uriageEndDate
	 */
	public void setUriageEndDate(Timestamp uriageEndDate) {
		this.uriageEndDate = uriageEndDate;
	}

	/**
	 * @return goodsGroupJissekiItems
	 */
	public List<SrthScissorsGoodsGroupDto> getGoodsGroupJissekiItems() {
		return goodsGroupJissekiItems;
	}

	/**
	 * @param goodsGroupJissekiItems セットする goodsGroupJissekiItems
	 */
	public void setGoodsGroupJissekiItems(
			List<SrthScissorsGoodsGroupDto> goodsGroupJissekiItems) {
		this.goodsGroupJissekiItems = goodsGroupJissekiItems;
	}

	/**
	 * @return chargeTicketsUsed
	 */
	public Long getChargeTicketsUsed() {
		return chargeTicketsUsed;
	}

	/**
	 * @param chargeTicketsUsed セットする chargeTicketsUsed
	 */
	public void setChargeTicketsUsed(Long chargeTicketsUsed) {
		this.chargeTicketsUsed = chargeTicketsUsed;
	}

	/**
	 * @return courseTicketsUsed
	 */
	public Long getCourseTicketsUsed() {
		return courseTicketsUsed;
	}

	/**
	 * @param courseTicketsUsed セットする courseTicketsUsed
	 */
	public void setCourseTicketsUsed(Long courseTicketsUsed) {
		this.courseTicketsUsed = courseTicketsUsed;
	}

	/**
	 * @return workTime
	 */
	public Integer getWorkTime() {
		return this.workTime;
	}

	/**
	 * @param workTime セットする workTime
	 */
	public void setWorkTime(Integer workTime) {
		this.workTime = workTime;
	}

	/**
	 * @return workingMins
	 */
	public Integer getWorkingMins() {
		return this.workingMins;
	}

	/**
	 * @param workingMinsHourDisp セットする workingMinsHourDisp
	 */
	private void setWorkingMinsHourDisp(String workingMinsHourDisp) {
		this.workingMinsHourDisp = workingMinsHourDisp;
	}

	/**
	 * @return workingMinsHourDisp
	 */
	public String getWorkingMinsHourDisp() {
		return this.workingMinsHourDisp;
	}

	/**
	 * @param workingMinsMinuteDisp セットする workingMinsMinuteDisp
	 */
	private void setWorkingMinsMinuteDisp(String workingMinsMinuteDisp) {
		this.workingMinsMinuteDisp = workingMinsMinuteDisp;
	}

	/**
	 * @return workingMinsMinuteDisp
	 */
	public String getWorkingMinsMinuteDisp() {
		return this.workingMinsMinuteDisp;
	}

	/**
	 * @param workingMins セットする workingMins
	 */
	public void setWorkingMins(Integer workingMins) {
		this.workingMins = workingMins;
		Integer hour   = workingMins / 60;
		Integer minute = workingMins % 60;
		setWorkingMinsHourDisp(hour.toString());
		setWorkingMinsMinuteDisp(String.format("%02d", minute));
	}

	/**
	 * @return staffOccupancyRate
	 */
	public String getStaffOccupancyRate() {
		return this.staffOccupancyRate;
	}

	/**
	 * @param staffOccupancyRate セットする staffOccupancyRate
	 */
	public void setStaffOccupancyRate(String staffOccupancyRate) {
		this.staffOccupancyRate = staffOccupancyRate;
	}

	/**
	 * 実働時間(workTime)および施術時間(workingMins)をもとにスタッフ稼働率を計算します.
	 * スタッフ稼働率 ＝ 施術時間 ／ 実働時間
	 */
	public void calculateStaffOccupancyRate(int fraction) {
		// スタッフ稼働率を初期化.
		setStaffOccupancyRate("0.0");
		if (this.workTime == null || this.workTime == 0) return;

		// 出力する文字列の書式を設定.
		String pattern = "0.0";
		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		setStaffOccupancyRate(df.format(new BigDecimal(this.workingMins.doubleValue() * 100 / this.workTime.doubleValue()).setScale(fraction, BigDecimal.ROUND_HALF_UP).doubleValue(), sb, fp).toString());
	}

	/**
	 *
	 * @return workingCount
	 */
	public Integer getWorkingCount() {
		return workingCount;
	}

	/**
	 * @return workingCount セットする workingCount
	 */
	public void setWorkingCount(Integer workingCount) {
		this.workingCount = workingCount;
	}

	/**
	 * @return averageWorkingMinsDisp
	 */
	public String getAverageWorkingMinsHourDisp() {
		return averageWorkingMinsHourDisp;
	}

	/**
	 * @return averageWorkingMinsHourDisp セットする averageWorkingMinsHourDisp
	 */
	public void setAverageWorkingMinsHourDisp(String averageWorkingMinsHourDisp) {
		this.averageWorkingMinsHourDisp = averageWorkingMinsHourDisp;
	}

	/**
	 * @return workingCountDisp
	 */
	public String getWorkingCountDisp() {
		return workingCountDisp;
	}

	/**
	 * @return workingCountDisp セットする workingCountDisp
	 */
	public void setWorkingCountDisp(String workingCountDisp) {
		this.workingCountDisp = workingCountDisp;
	}


	/**
	 * @return averageWorkingMinsMinuteDisp
	 */
	public String getAverageWorkingMinsMinuteDisp() {
		return averageWorkingMinsMinuteDisp;
	}

	/**
	 * @return averageWorkingMinsMinuteDisp セットする averageWorkingMinsMinuteDisp
	 */
	public void setAverageWorkingMinsMinuteDisp(String averageWorkingMinsMinuteDisp) {
		this.averageWorkingMinsMinuteDisp = averageWorkingMinsMinuteDisp;
	}

	/**
	 * 平均施術時間（時）（分）をセットする
	 * 平均施術時間 ＝ 施術時間 ／ 施術回数
	 */
	public void calculateAverageTime(){
		Integer hour   = 0;
		Integer minute = 0;
		if (this.workingCount == null || this.workingCount == 0) {
			//0分で設定
			setAverageWorkingMinsHourDisp(hour.toString());
			setAverageWorkingMinsMinuteDisp(String.format("%02d", minute));
		}else{
			//平均施術時間
			Integer averageTimeMinute =  this.workingMins / this.workingCount;
			hour   = averageTimeMinute / 60;
			minute = averageTimeMinute % 60;
			setAverageWorkingMinsHourDisp(hour.toString());
			setAverageWorkingMinsMinuteDisp(String.format("%02d", minute));
		}
	}




}