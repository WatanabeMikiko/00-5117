/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma02104;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * 店舗売上来店総括表DTO (KEIZカスタマイズ)
 * @author s.takahashi
 *
 */
public class TenpoSummaryDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8180326605232774148L;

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
	 * 合計行フラグ
	 */
	private Boolean totalLineFlg;


	//今月

	// 営業日数
	private Long thisMonth_OperatingDays;
	// 売上目標
	private Long thisMonth_SalesTarget;
	// 売上速報
	private Long thisMonth_PromptSalesReport;
	// 目標差異
	private Long thisMonth_SalesTargetDiff;
	// 目標達成率
	private Float thisMonth_TargetGrowthRate;
	//残り休日数
	private Integer thisMonth_RestHolidayCnt;
	// 月末着地予測
	private Long thisMonth_ExpectedLanding;
	// 当日窓口金額
	private Long thisMonth_SalesProceedsToday;
	// 累計窓口金額
	private Long thisMonth_CumulativeSalesProceeds;
	// 窓口金額平均
	private Long thisMonth_AverageSalesProceeds;
	// 当日総来院数
	private Long thisMonth_VisitorsCountToday;
	// 当日総来院数の選択店舗平均（選択合計のみで使用）
	private Float thisMonth_VisitorsCountTodayOfficeAvg;
	// 累計総来院数
	private Long thisMonth_CumulativeVisitorsCount;
	// 累計総来院数の選択店舗平均（選択合計のみで使用）
	private Float thisMonth_CumulativeVisitorsCountOfficeAvg;
	// 総来院数平均
	private Float thisMonth_AverageVisitorsCount;
	// 総来院数平均の選択店舗平均（選択合計のみで使用）
	private Float thisMonth_AverageVisitorsCountOfficeAvg;
	// 当日新患数
	private Long thisMonth_ShinkanCountToday;
	// 累計新患数
	private Long thisMonth_CumulativeShinkanCount;
	// 新患数平均
	private Float thisMonth_AverageShinkanCount;
	// 当日再診数
	private Long thisMonth_SaishinCountToday;
	// 累計再診数
	private Long thisMonth_CumulativeSaishinCount;
	// 再診数平均
	private Float thisMonth_AverageSaishinCount;
	// 当日再来数
	private Long thisMonth_SairaiCountToday;
	// 累計再来数
	private Long thisMonth_CumulativeSairaiCount;
	// 再来数平均
	private Float thisMonth_AverageSairaiCount;
	// 当日鍼灸保険数
	private Long thisMonth_ShinkyuCountToday;
	// 累計鍼灸保険数
	private Long thisMonth_CumulativeShinkyuCount;
	// 鍼灸保険数平均
	private Float thisMonth_AverageShinkyuCount;
	// お試し新患戻り率
	private Float thisMonth_FirstRecurringRate;
	// 新患２回目戻り率
	private Float thisMonth_SecondRecurringRate;
	// 新患５回目戻り率
	private Float thisMonth_FifthRecurringRate;
	// フリーパス購入本数
	private Long thisMonth_FreePassCount;
	// 月中来院数
	private Float thisMonth_AverageVisitCount;
	// 交通事故患者様数
	private Long thisMonth_TrafficPatientCount;
	// 交通事故月中来院数
	private Float thisMonth_AverageTrafficPatientVisitCount;
	// 新患戻り人数
	private Float thisMonth_RecurringAllCount;
	// 新患２回目戻り人数
	private Float thisMonth_SecondRecurringCount;
	// 新患５回目戻り人数
	private Float thisMonth_FifthRecurringCount;
	// お試し人数
	private Float thisMonth_OtameshiCount;
	// お試し新患人数
	private Float thisMonth_OtameshiFirstRecurringCount;

	//前日時点

	// 売上目標
	private Long current_SalesTarget;
	// 目標差異
	private Long current_SalesTargetDiff;
	// 目標達成率
	private Float current_TargetGrowthRate;

	//先々週（月～日曜日）

	// 営業日数
	private Long beforeLastWeek_OperatingDays;
	// 売上目標
	private Long beforeLastWeek_SalesTarget;
	// 売上速報
	private Long beforeLastWeek_PromptSalesReport;
	// 目標差異
	private Long beforeLastWeek_SalesTargetDiff;
	// 目標達成率
	private Float beforeLastWeek_TargetGrowthRate;
	// 当日窓口金額
	private Long beforeLastWeek_SalesProceedsToday;
	// 累計窓口金額
	private Long beforeLastWeek_CumulativeSalesProceeds;
	// 窓口金額平均
	private Long beforeLastWeek_AverageSalesProceeds;
	// 当日総来院数
	private Long beforeLastWeek_VisitorsCountToday;
	// 累計総来院数
	private Long beforeLastWeek_CumulativeVisitorsCount;
	// 総来院数平均
	private Float beforeLastWeek_AverageVisitorsCount;
	// 当日新患数
	private Long beforeLastWeek_ShinkanCountToday;
	// 累計新患数
	private Long beforeLastWeek_CumulativeShinkanCount;
	// 新患数平均
	private Float beforeLastWeek_AverageShinkanCount;
	// 当日再診数
	private Long beforeLastWeek_SaishinCountToday;
	// 累計再診数
	private Long beforeLastWeek_CumulativeSaishinCount;
	// 再診数平均
	private Float beforeLastWeek_AverageSaishinCount;
	// 当日再来数
	private Long beforeLastWeek_SairaiCountToday;
	// 累計再来数
	private Long beforeLastWeek_CumulativeSairaiCount;
	// 再来数平均
	private Float beforeLastWeek_AverageSairaiCount;
	// 当日鍼灸保険数
	private Long beforeLastWeek_ShinkyuCountToday;
	// 累計鍼灸保険数
	private Long beforeLastWeek_CumulativeShinkyuCount;
	// 鍼灸保険数平均
	private Float beforeLastWeek_AverageShinkyuCount;
	// お試し新患戻り率
	private Float beforeLastWeek_FirstRecurringRate;
	// 新患２回目戻り率
	private Float beforeLastWeek_SecondRecurringRate;
	// 新患５回目戻り率
	private Float beforeLastWeek_FifthRecurringRate;
	// フリーパス購入本数
	private Long beforeLastWeek_FreePassCount;
	// 月中来院数
	private Float beforeLastWeek_AverageVisitCount;
	// 交通事故患者様数
	private Long beforeLastWeek_TrafficPatientCount;
	// 交通事故月中来院数
	private Float beforeLastWeek_AverageTrafficPatientVisitCount;
	// 新患戻り人数
	private Float beforeLastWeek_RecurringAllCount;
	// 新患２回目戻り人数
	private Float beforeLastWeek_SecondRecurringCount;
	// 新患５回目戻り人数
	private Float beforeLastWeek_FifthRecurringCount;
	// お試し人数
	private Float beforeLastWeek_OtameshiCount;
	// お試し新患人数
	private Float beforeLastWeek_OtameshiFirstRecurringCount;

	//先週（月～日曜日）

	// 営業日数
	private Long lastWeek_OperatingDays;
	// 売上目標
	private Long lastWeek_SalesTarget;
	// 売上速報
	private Long lastWeek_PromptSalesReport;
	// 目標差異
	private Long lastWeek_SalesTargetDiff;
	// 目標達成率
	private Float lastWeek_TargetGrowthRate;
	// 当日窓口金額
	private Long lastWeek_SalesProceedsToday;
	// 累計窓口金額
	private Long lastWeek_CumulativeSalesProceeds;
	// 窓口金額平均
	private Long lastWeek_AverageSalesProceeds;
	// 当日総来院数
	private Long lastWeek_VisitorsCountToday;
	// 累計総来院数
	private Long lastWeek_CumulativeVisitorsCount;
	// 総来院数平均
	private Float lastWeek_AverageVisitorsCount;
	// 当日新患数
	private Long lastWeek_ShinkanCountToday;
	// 累計新患数
	private Long lastWeek_CumulativeShinkanCount;
	// 新患数平均
	private Float lastWeek_AverageShinkanCount;
	// 当日再診数
	private Long lastWeek_SaishinCountToday;
	// 累計再診数
	private Long lastWeek_CumulativeSaishinCount;
	// 再診数平均
	private Float lastWeek_AverageSaishinCount;
	// 当日再来数
	private Long lastWeek_SairaiCountToday;
	// 累計再来数
	private Long lastWeek_CumulativeSairaiCount;
	// 再来数平均
	private Float lastWeek_AverageSairaiCount;
	// 当日鍼灸保険数
	private Long lastWeek_ShinkyuCountToday;
	// 累計鍼灸保険数
	private Long lastWeek_CumulativeShinkyuCount;
	// 鍼灸保険数平均
	private Float lastWeek_AverageShinkyuCount;
	// お試し新患戻り率
	private Float lastWeek_FirstRecurringRate;
	// 新患２回目戻り率
	private Float lastWeek_SecondRecurringRate;
	// 新患５回目戻り率
	private Float lastWeek_FifthRecurringRate;
	// フリーパス購入本数
	private Long lastWeek_FreePassCount;
	// 月中来院数
	private Float lastWeek_AverageVisitCount;
	// 交通事故患者様数
	private Long lastWeek_TrafficPatientCount;
	// 交通事故月中来院数
	private Float lastWeek_AverageTrafficPatientVisitCount;
	// 新患戻り人数
	private Float lastWeek_RecurringAllCount;
	// 新患２回目戻り人数
	private Float lastWeek_SecondRecurringCount;
	// 新患５回目戻り人数
	private Float lastWeek_FifthRecurringCount;
	// お試し人数
	private Float lastWeek_OtameshiCount;
	// お試し新患人数
	private Float lastWeek_OtameshiFirstRecurringCount;

	//前月

	// 営業日数
	private Long lastMonth_OperatingDays;
	// 売上目標
	private Long lastMonth_SalesTarget;
	// 売上速報
	private Long lastMonth_PromptSalesReport;
	// 目標差異
	private Long lastMonth_SalesTargetDiff;
	// 目標達成率
	private Float lastMonth_TargetGrowthRate;
	// 当日窓口金額
	private Long lastMonth_SalesProceedsToday;
	// 累計窓口金額
	private Long lastMonth_CumulativeSalesProceeds;
	// 窓口金額平均
	private Long lastMonth_AverageSalesProceeds;
	// 当日総来院数
	private Long lastMonth_VisitorsCountToday;
	// 累計総来院数
	private Long lastMonth_CumulativeVisitorsCount;
	// 総来院数平均
	private Float lastMonth_AverageVisitorsCount;
	// 当日新患数
	private Long lastMonth_ShinkanCountToday;
	// 累計新患数
	private Long lastMonth_CumulativeShinkanCount;
	// 新患数平均
	private Float lastMonth_AverageShinkanCount;
	// 当日再診数
	private Long lastMonth_SaishinCountToday;
	// 累計再診数
	private Long lastMonth_CumulativeSaishinCount;
	// 再診数平均
	private Float lastMonth_AverageSaishinCount;
	// 当日再来数
	private Long lastMonth_SairaiCountToday;
	// 累計再来数
	private Long lastMonth_CumulativeSairaiCount;
	// 再来数平均
	private Float lastMonth_AverageSairaiCount;
	// 当日鍼灸保険数
	private Long lastMonth_ShinkyuCountToday;
	// 累計鍼灸保険数
	private Long lastMonth_CumulativeShinkyuCount;
	// 鍼灸保険数平均
	private Float lastMonth_AverageShinkyuCount;
	// お試し新患戻り率
	private Float lastMonth_FirstRecurringRate;
	// 新患２回目戻り率
	private Float lastMonth_SecondRecurringRate;
	// 新患５回目戻り率
	private Float lastMonth_FifthRecurringRate;
	// フリーパス購入本数
	private Long lastMonth_FreePassCount;
	// 月中来院数
	private Float lastMonth_AverageVisitCount;
	// 交通事故患者様数
	private Long lastMonth_TrafficPatientCount;
	// 交通事故月中来院数
	private Float lastMonth_AverageTrafficPatientVisitCount;
	// 新患戻り人数
	private Float lastMonth_RecurringAllCount;
	// 新患２回目戻り人数
	private Float lastMonth_SecondRecurringCount;
	// 新患５回目戻り人数
	private Float lastMonth_FifthRecurringCount;
	// お試し人数
	private Float lastMonth_OtameshiCount;
	// お試し新患人数
	private Float lastMonth_OtameshiFirstRecurringCount;

	//前月同日

	// 売上速報
	private Long lastMonthSame_PromptSalesReport;

	//前月比（Month Over Month）

	// 売上目標（比）
	private Float mom_SalesTarget;
	// 売上速報（比）
	private Float mom_PromptSalesReport;
	// 目標差異
	private Float mom_SalesTargetDiff;
	// 目標達成率
	private Float mom_TargetGrowthRate;
	// 当日窓口金額（比）
	private Float mom_SalesProceedsToday;
	// 累計窓口金額（比）
	private Float mom_CumulativeSalesProceeds;
	// 窓口金額平均（比）
	private Float mom_AverageSalesProceeds;
	// 当日総来院数（比）
	private Float mom_VisitorsCountToday;
	// 累計総来院数（比）
	private Float mom_CumulativeVisitorsCount;
	// 総来院数平均（比）
	private Float mom_AverageVisitorsCount;
	// 当日新患数（比）
	private Float mom_ShinkanCountToday;
	// 累計新患数（比）
	private Float mom_CumulativeShinkanCount;
	// 新患数平均（比）
	private Float mom_AverageShinkanCount;
	// 当日再診数（比）
	private Float mom_SaishinCountToday;
	// 累計再診数（比）
	private Float mom_CumulativeSaishinCount;
	// 再診数平均（比）
	private Float mom_AverageSaishinCount;
	// 当日再来数（比）
	private Float mom_SairaiCountToday;
	// 累計再来数（比）
	private Float mom_CumulativeSairaiCount;
	// 再来数平均（比）
	private Float mom_AverageSairaiCount;
	// 当日鍼灸保険数（比）
	private Float mom_ShinkyuCountToday;
	// 累計鍼灸保険数（比）
	private Float mom_CumulativeShinkyuCount;
	// 鍼灸保険数平均（比）
	private Float mom_AverageShinkyuCount;
	// お試し新患戻り率
	private Float mom_FirstRecurringRate;
	// 新患２回目戻り率（比）
	private Float mom_SecondRecurringRate;
	// 新患５回目戻り率（比）
	private Float mom_FifthRecurringRate;
	// フリーパス購入本数（比）
	private Float mom_FreePassCount;
	// 月中来院数（比）
	private Float mom_AverageVisitCount;
	// 交通事故患者様数（比）
	private Float mom_TrafficPatientCount;
	// 交通事故月中来院数（比）
	private Float mom_AverageTrafficPatientVisitCount;

	//前月前日比

	// 売上速報（比）
	private Float momSame_PromptSalesReport;

	//前年同月

	// 営業日数
	private Long yearAgoMonth_OperatingDays;
	// 売上目標
	private Long yearAgoMonth_SalesTarget;
	// 売上速報
	private Long yearAgoMonth_PromptSalesReport;
	// 目標差異
	private Long yearAgoMonth_SalesTargetDiff;
	// 目標達成率
	private Float yearAgoMonth_TargetGrowthRate;
	// 当日窓口金額
	private Long yearAgoMonth_SalesProceedsToday;
	// 累計窓口金額
	private Long yearAgoMonth_CumulativeSalesProceeds;
	// 窓口金額平均
	private Long yearAgoMonth_AverageSalesProceeds;
	// 当日総来院数
	private Long yearAgoMonth_VisitorsCountToday;
	// 累計総来院数
	private Long yearAgoMonth_CumulativeVisitorsCount;
	// 総来院数平均
	private Float yearAgoMonth_AverageVisitorsCount;
	// 当日新患数
	private Long yearAgoMonth_ShinkanCountToday;
	// 累計新患数
	private Long yearAgoMonth_CumulativeShinkanCount;
	// 新患数平均
	private Float yearAgoMonth_AverageShinkanCount;
	// 当日再診数
	private Long yearAgoMonth_SaishinCountToday;
	// 累計再診数
	private Long yearAgoMonth_CumulativeSaishinCount;
	// 再診数平均
	private Float yearAgoMonth_AverageSaishinCount;
	// 当日再来数
	private Long yearAgoMonth_SairaiCountToday;
	// 累計再来数
	private Long yearAgoMonth_CumulativeSairaiCount;
	// 再来数平均
	private Float yearAgoMonth_AverageSairaiCount;
	// 当日鍼灸保険数
	private Long yearAgoMonth_ShinkyuCountToday;
	// 累計鍼灸保険数
	private Long yearAgoMonth_CumulativeShinkyuCount;
	// 鍼灸保険数平均
	private Float yearAgoMonth_AverageShinkyuCount;
	// お試し新患戻り率
	private Float yearAgoMonth_FirstRecurringRate;
	// 新患２回目戻り率
	private Float yearAgoMonth_SecondRecurringRate;
	// 新患５回目戻り率
	private Float yearAgoMonth_FifthRecurringRate;
	// フリーパス購入本数
	private Long yearAgoMonth_FreePassCount;
	// 月中来院数
	private Float yearAgoMonth_AverageVisitCount;
	// 交通事故患者様数
	private Long yearAgoMonth_TrafficPatientCount;
	// 交通事故月中来院数
	private Float yearAgoMonth_AverageTrafficPatientVisitCount;
	// 新患戻り人数
	private Float yearAgoMonth_RecurringAllCount;
	// 新患２回目戻り人数
	private Float yearAgoMonth_SecondRecurringCount;
	// 新患５回目戻り人数
	private Float yearAgoMonth_FifthRecurringCount;
	// お試し人数
	private Float yearAgoMonth_OtameshiCount;
	// お試し新患人数
	private Float yearAgoMonth_OtameshiFirstRecurringCount;

	//前年同月比（Year Earlier Month）

	// 売上目標（比）
	private Float yem_SalesTarget;
	// 売上速報（比）
	private Float yem_PromptSalesReport;
	// 目標差異
	private Float yem_SalesTargetDiff;
	// 目標達成率
	private Float yem_TargetGrowthRate;
	// 当日窓口金額（比）
	private Float yem_SalesProceedsToday;
	// 累計窓口金額（比）
	private Float yem_CumulativeSalesProceeds;
	// 窓口金額平均（比）
	private Float yem_AverageSalesProceeds;
	// 当日総来院数（比）
	private Float yem_VisitorsCountToday;
	// 累計総来院数（比）
	private Float yem_CumulativeVisitorsCount;
	// 総来院数平均（比）
	private Float yem_AverageVisitorsCount;
	// 当日新患数（比）
	private Float yem_ShinkanCountToday;
	// 累計新患数（比）
	private Float yem_CumulativeShinkanCount;
	// 新患数平均（比）
	private Float yem_AverageShinkanCount;
	// 当日再診数（比）
	private Float yem_SaishinCountToday;
	// 累計再診数（比）
	private Float yem_CumulativeSaishinCount;
	// 再診数平均（比）
	private Float yem_AverageSaishinCount;
	// 当日再来数（比）
	private Float yem_SairaiCountToday;
	// 累計再来数（比）
	private Float yem_CumulativeSairaiCount;
	// 再来数平均（比）
	private Float yem_AverageSairaiCount;
	// 当日鍼灸保険数（比）
	private Float yem_ShinkyuCountToday;
	// 累計鍼灸保険数（比）
	private Float yem_CumulativeShinkyuCount;
	// 鍼灸保険数平均（比）
	private Float yem_AverageShinkyuCount;
	// お試し新患戻り率
	private Float yem_FirstRecurringRate;
	// 新患２回目戻り率（比）
	private Float yem_SecondRecurringRate;
	// 新患５回目戻り率（比）
	private Float yem_FifthRecurringRate;
	// フリーパス購入本数（比）
	private Float yem_FreePassCount;
	// 月中来院数（比）
	private Float yem_AverageVisitCount;
	// 交通事故患者様数（比）
	private Float yem_TrafficPatientCount;
	// 交通事故月中来院数（比）
	private Float yem_AverageTrafficPatientVisitCount;

	/**
	 * 売上実績開始日
	 */
	//private Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	//private Timestamp uriageEndDate;

	/**
	 * 店舗開始日
	 */
	private Timestamp thOfficeStartDate;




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
	 * @return totalLineFlg
	 */
	//@Column("holiday_flg")
	public Boolean isTotalLineFlg() {
		return totalLineFlg;
	}

	/**
	 * @param totalLineFlg セットする totalLineFlg
	 */
	public void setTotalLineFlg(Boolean totalLineFlg) {
		this.totalLineFlg = totalLineFlg;
	}





	//今月

	/**
	 * @param thisMonth_OperatingDays
	 */
	public Long getThisMonth_OperatingDays() {
		return this.thisMonth_OperatingDays;
	}

	/**
	 * @param thisMonth_OperatingDays セットする thisMonth_OperatingDays
	 */
	public void setThisMonth_OperatingDays(Long thisMonth_OperatingDays) {
		this.thisMonth_OperatingDays = thisMonth_OperatingDays;
	}

	/**
	 * @return thisMonth_SalesTarget
	 */
	public Long getThisMonth_SalesTarget() {
		return thisMonth_SalesTarget;
	}

	/**
	 * @param thisMonth_SalesTarget 設定する thisMonth_SalesTarget
	 */
	public void setThisMonth_SalesTarget(Long thisMonth_SalesTarget) {
		this.thisMonth_SalesTarget = thisMonth_SalesTarget;
	}

	/**
	 * @return thisMonth_PromptSalesReport
	 */
	public Long getThisMonth_PromptSalesReport() {
		return thisMonth_PromptSalesReport;
	}

	/**
	 * @param thisMonth_PromptSalesReport 設定する thisMonth_PromptSalesReport
	 */
	public void setThisMonth_PromptSalesReport(Long thisMonth_PromptSalesReport) {
		this.thisMonth_PromptSalesReport = thisMonth_PromptSalesReport;
	}

	/**
	 * @return thisMonth_SalesTargetDiff
	 */
	public Long getThisMonth_SalesTargetDiff() {
		return thisMonth_SalesTargetDiff;
	}

	/**
	 * @param thisMonth_SalesTargetDiff 設定する thisMonth_SalesTargetDiff
	 */
	public void setThisMonth_SalesTargetDiff(Long thisMonth_SalesTargetDiff) {
		this.thisMonth_SalesTargetDiff = thisMonth_SalesTargetDiff;
	}

	/**
	 * @return thisMonth_TargetGrowthRate
	 */
	public Float getThisMonth_TargetGrowthRate() {
		return thisMonth_TargetGrowthRate;
	}

	/**
	 * @param thisMonth_TargetGrowthRate 設定する thisMonth_TargetGrowthRate
	 */
	public void setThisMonth_TargetGrowthRate(Float thisMonth_TargetGrowthRate) {
		this.thisMonth_TargetGrowthRate = thisMonth_TargetGrowthRate;
	}

	/**
	 * @return thisMonth_SalesProceedsToday
	 */
	public Long getThisMonth_SalesProceedsToday() {
		return thisMonth_SalesProceedsToday;
	}

	/**
	 * @param thisMonth_SalesProceedsToday 設定する thisMonth_SalesProceedsToday
	 */
	public void setThisMonth_SalesProceedsToday(Long thisMonth_SalesProceedsToday) {
		this.thisMonth_SalesProceedsToday = thisMonth_SalesProceedsToday;
	}

	/**
	 * @return thisMonth_CumulativeSalesProceeds
	 */
	public Long getThisMonth_CumulativeSalesProceeds() {
		return thisMonth_CumulativeSalesProceeds;
	}

	/**
	 * @param thisMonth_CumulativeSalesProceeds 設定する thisMonth_CumulativeSalesProceeds
	 */
	public void setThisMonth_CumulativeSalesProceeds(Long thisMonth_CumulativeSalesProceeds) {
		this.thisMonth_CumulativeSalesProceeds = thisMonth_CumulativeSalesProceeds;
	}

	/**
	 * @return thisMonth_AverageSalesProceeds
	 */
	public Long getThisMonth_AverageSalesProceeds() {
		return thisMonth_AverageSalesProceeds;
	}

	/**
	 * @param thisMonth_AverageSalesProceeds 設定する thisMonth_AverageSalesProceeds
	 */
	public void setThisMonth_AverageSalesProceeds(Long thisMonth_AverageSalesProceeds) {
		this.thisMonth_AverageSalesProceeds = thisMonth_AverageSalesProceeds;
	}

	/**
	 * @return thisMonth_VisitorsCountToday
	 */
	public Long getThisMonth_VisitorsCountToday() {
		return thisMonth_VisitorsCountToday;
	}

	/**
	 * @param thisMonth_VisitorsCountToday 設定する thisMonth_VisitorsCountToday
	 */
	public void setThisMonth_VisitorsCountToday(Long thisMonth_VisitorsCountToday) {
		this.thisMonth_VisitorsCountToday = thisMonth_VisitorsCountToday;
	}

	/**
	 * @return thisMonth_CumulativeVisitorsCount
	 */
	public Long getThisMonth_CumulativeVisitorsCount() {
		return thisMonth_CumulativeVisitorsCount;
	}

	/**
	 * @param thisMonth_CumulativeVisitorsCount 設定する thisMonth_CumulativeVisitorsCount
	 */
	public void setThisMonth_CumulativeVisitorsCount(Long thisMonth_CumulativeVisitorsCount) {
		this.thisMonth_CumulativeVisitorsCount = thisMonth_CumulativeVisitorsCount;
	}

	/**
	 * @return thisMonth_AverageVisitorsCount
	 */
	public Float getThisMonth_AverageVisitorsCount() {
		return thisMonth_AverageVisitorsCount;
	}

	/**
	 * @param thisMonth_AverageVisitorsCount 設定する thisMonth_AverageVisitorsCount
	 */
	public void setThisMonth_AverageVisitorsCount(Float thisMonth_AverageVisitorsCount) {
		this.thisMonth_AverageVisitorsCount = thisMonth_AverageVisitorsCount;
	}

	/**
	 * @return thisMonth_ShinkanCountToday
	 */
	public Long getThisMonth_ShinkanCountToday() {
		return thisMonth_ShinkanCountToday;
	}

	/**
	 * @param thisMonth_ShinkanCountToday 設定する thisMonth_ShinkanCountToday
	 */
	public void setThisMonth_ShinkanCountToday(Long thisMonth_ShinkanCountToday) {
		this.thisMonth_ShinkanCountToday = thisMonth_ShinkanCountToday;
	}

	/**
	 * @return thisMonth_CumulativeShinkanCount
	 */
	public Long getThisMonth_CumulativeShinkanCount() {
		return thisMonth_CumulativeShinkanCount;
	}

	/**
	 * @param thisMonth_CumulativeShinkanCount 設定する thisMonth_CumulativeShinkanCount
	 */
	public void setThisMonth_CumulativeShinkanCount(Long thisMonth_CumulativeShinkanCount) {
		this.thisMonth_CumulativeShinkanCount = thisMonth_CumulativeShinkanCount;
	}

	/**
	 * @return thisMonth_AverageShinkanCount
	 */
	public Float getThisMonth_AverageShinkanCount() {
		return thisMonth_AverageShinkanCount;
	}

	/**
	 * @param thisMonth_AverageShinkanCount 設定する thisMonth_AverageShinkanCount
	 */
	public void setThisMonth_AverageShinkanCount(Float thisMonth_AverageShinkanCount) {
		this.thisMonth_AverageShinkanCount = thisMonth_AverageShinkanCount;
	}

	/**
	 * @return thisMonth_SaishinCountToday
	 */
	public Long getThisMonth_SaishinCountToday() {
		return thisMonth_SaishinCountToday;
	}

	/**
	 * @param thisMonth_SaishinCountToday 設定する thisMonth_SaishinCountToday
	 */
	public void setThisMonth_SaishinCountToday(Long thisMonth_SaishinCountToday) {
		this.thisMonth_SaishinCountToday = thisMonth_SaishinCountToday;
	}

	/**
	 * @return thisMonth_CumulativeSaishinCount
	 */
	public Long getThisMonth_CumulativeSaishinCount() {
		return thisMonth_CumulativeSaishinCount;
	}

	/**
	 * @param thisMonth_CumulativeSaishinCount 設定する thisMonth_CumulativeSaishinCount
	 */
	public void setThisMonth_CumulativeSaishinCount(Long thisMonth_CumulativeSaishinCount) {
		this.thisMonth_CumulativeSaishinCount = thisMonth_CumulativeSaishinCount;
	}

	/**
	 * @return thisMonth_AverageSaishinCount
	 */
	public Float getThisMonth_AverageSaishinCount() {
		return thisMonth_AverageSaishinCount;
	}

	/**
	 * @param thisMonth_AverageSaishinCount 設定する thisMonth_AverageSaishinCount
	 */
	public void setThisMonth_AverageSaishinCount(Float thisMonth_AverageSaishinCount) {
		this.thisMonth_AverageSaishinCount = thisMonth_AverageSaishinCount;
	}

	/**
	 * @return thisMonth_SairaiCountToday
	 */
	public Long getThisMonth_SairaiCountToday() {
		return thisMonth_SairaiCountToday;
	}

	/**
	 * @param thisMonth_SairaiCountToday 設定する thisMonth_SairaiCountToday
	 */
	public void setThisMonth_SairaiCountToday(Long thisMonth_SairaiCountToday) {
		this.thisMonth_SairaiCountToday = thisMonth_SairaiCountToday;
	}

	/**
	 * @return thisMonth_CumulativeSairaiCount
	 */
	public Long getThisMonth_CumulativeSairaiCount() {
		return thisMonth_CumulativeSairaiCount;
	}

	/**
	 * @param thisMonth_CumulativeSairaiCount 設定する thisMonth_CumulativeSairaiCount
	 */
	public void setThisMonth_CumulativeSairaiCount(Long thisMonth_CumulativeSairaiCount) {
		this.thisMonth_CumulativeSairaiCount = thisMonth_CumulativeSairaiCount;
	}

	/**
	 * @return thisMonth_AverageSairaiCount
	 */
	public Float getThisMonth_AverageSairaiCount() {
		return thisMonth_AverageSairaiCount;
	}

	/**
	 * @param thisMonth_AverageSairaiCount 設定する thisMonth_AverageSairaiCount
	 */
	public void setThisMonth_AverageSairaiCount(Float thisMonth_AverageSairaiCount) {
		this.thisMonth_AverageSairaiCount = thisMonth_AverageSairaiCount;
	}

	/**
	 * @return thisMonth_ShinkyuCountToday
	 */
	public Long getThisMonth_ShinkyuCountToday() {
		return thisMonth_ShinkyuCountToday;
	}

	/**
	 * @param thisMonth_ShinkyuCountToday 設定する thisMonth_ShinkyuCountToday
	 */
	public void setThisMonth_ShinkyuCountToday(Long thisMonth_ShinkyuCountToday) {
		this.thisMonth_ShinkyuCountToday = thisMonth_ShinkyuCountToday;
	}

	/**
	 * @return thisMonth_CumulativeShinkyuCount
	 */
	public Long getThisMonth_CumulativeShinkyuCount() {
		return thisMonth_CumulativeShinkyuCount;
	}

	/**
	 * @param thisMonth_CumulativeShinkyuCount 設定する thisMonth_CumulativeShinkyuCount
	 */
	public void setThisMonth_CumulativeShinkyuCount(Long thisMonth_CumulativeShinkyuCount) {
		this.thisMonth_CumulativeShinkyuCount = thisMonth_CumulativeShinkyuCount;
	}

	/**
	 * @return thisMonth_AverageShinkyuCount
	 */
	public Float getThisMonth_AverageShinkyuCount() {
		return thisMonth_AverageShinkyuCount;
	}

	/**
	 * @param thisMonth_AverageShinkyuCount 設定する thisMonth_AverageShinkyuCount
	 */
	public void setThisMonth_AverageShinkyuCount(Float thisMonth_AverageShinkyuCount) {
		this.thisMonth_AverageShinkyuCount = thisMonth_AverageShinkyuCount;
	}

	/**
	 * @return thisMonth_SecondRecurringRate
	 */
	public Float getThisMonth_SecondRecurringRate() {
		return thisMonth_SecondRecurringRate;
	}

	/**
	 * @param thisMonth_SecondRecurringRate 設定する thisMonth_SecondRecurringRate
	 */
	public void setThisMonth_SecondRecurringRate(Float thisMonth_SecondRecurringRate) {
		this.thisMonth_SecondRecurringRate = thisMonth_SecondRecurringRate;
	}

	/**
	 * @return thisMonth_FifthRecurringRate
	 */
	public Float getThisMonth_FifthRecurringRate() {
		return thisMonth_FifthRecurringRate;
	}

	/**
	 * @param thisMonth_FifthRecurringRate 設定する thisMonth_FifthRecurringRate
	 */
	public void setThisMonth_FifthRecurringRate(Float thisMonth_FifthRecurringRate) {
		this.thisMonth_FifthRecurringRate = thisMonth_FifthRecurringRate;
	}

	/**
	 * @return thisMonth_FreePassCount
	 */
	public Long getThisMonth_FreePassCount() {
		return thisMonth_FreePassCount;
	}

	/**
	 * @param thisMonth_FreePassCount 設定する thisMonth_FreePassCount
	 */
	public void setThisMonth_FreePassCount(Long thisMonth_FreePassCount) {
		this.thisMonth_FreePassCount = thisMonth_FreePassCount;
	}

	/**
	 * @return thisMonth_AverageVisitCount
	 */
	public Float getThisMonth_AverageVisitCount() {
		return thisMonth_AverageVisitCount;
	}

	/**
	 * @param thisMonth_AverageVisitCount 設定する thisMonth_AverageVisitCount
	 */
	public void setThisMonth_AverageVisitCount(Float thisMonth_AverageVisitCount) {
		this.thisMonth_AverageVisitCount = thisMonth_AverageVisitCount;
	}

	/**
	 * @return thisMonth_TrafficPatientCount
	 */
	public Long getThisMonth_TrafficPatientCount() {
		return thisMonth_TrafficPatientCount;
	}

	/**
	 * @param thisMonth_TrafficPatientCount 設定する thisMonth_TrafficPatientCount
	 */
	public void setThisMonth_TrafficPatientCount(Long thisMonth_TrafficPatientCount) {
		this.thisMonth_TrafficPatientCount = thisMonth_TrafficPatientCount;
	}

	/**
	 * @return thisMonth_AverageTrafficPatientVisitCount
	 */
	public Float getThisMonth_AverageTrafficPatientVisitCount() {
		return thisMonth_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param thisMonth_AverageTrafficPatientVisitCount 設定する thisMonth_AverageTrafficPatientVisitCount
	 */
	public void setThisMonth_AverageTrafficPatientVisitCount(Float thisMonth_AverageTrafficPatientVisitCount) {
		this.thisMonth_AverageTrafficPatientVisitCount = thisMonth_AverageTrafficPatientVisitCount;
	}


	//先々週

	/**
	 * @param beforeLastWeek_OperatingDays
	 */
	public Long getBeforeLastWeek_OperatingDays() {
		return this.beforeLastWeek_OperatingDays;
	}

	/**
	 * @param beforeLastWeek_OperatingDays セットする beforeLastWeek_OperatingDays
	 */
	public void setBeforeLastWeek_OperatingDays(Long beforeLastWeek_OperatingDays) {
		this.beforeLastWeek_OperatingDays = beforeLastWeek_OperatingDays;
	}

	/**
	 * @return beforeLastWeek_SalesTarget
	 */
	public Long getBeforeLastWeek_SalesTarget() {
		return beforeLastWeek_SalesTarget;
	}

	/**
	 * @param beforeLastWeek_SalesTarget 設定する beforeLastWeek_SalesTarget
	 */
	public void setBeforeLastWeek_SalesTarget(Long beforeLastWeek_SalesTarget) {
		this.beforeLastWeek_SalesTarget = beforeLastWeek_SalesTarget;
	}

	/**
	 * @return beforeLastWeek_PromptSalesReport
	 */
	public Long getBeforeLastWeek_PromptSalesReport() {
		return beforeLastWeek_PromptSalesReport;
	}

	/**
	 * @param beforeLastWeek_PromptSalesReport 設定する beforeLastWeek_PromptSalesReport
	 */
	public void setBeforeLastWeek_PromptSalesReport(Long beforeLastWeek_PromptSalesReport) {
		this.beforeLastWeek_PromptSalesReport = beforeLastWeek_PromptSalesReport;
	}

	/**
	 * @return beforeLastWeek_SalesTargetDiff
	 */
	public Long getBeforeLastWeek_SalesTargetDiff() {
		return beforeLastWeek_SalesTargetDiff;
	}

	/**
	 * @param beforeLastWeek_SalesTargetDiff 設定する beforeLastWeek_SalesTargetDiff
	 */
	public void setBeforeLastWeek_SalesTargetDiff(Long beforeLastWeek_SalesTargetDiff) {
		this.beforeLastWeek_SalesTargetDiff = beforeLastWeek_SalesTargetDiff;
	}

	/**
	 * @return beforeLastWeek_TargetGrowthRate
	 */
	public Float getBeforeLastWeek_TargetGrowthRate() {
		return beforeLastWeek_TargetGrowthRate;
	}

	/**
	 * @param beforeLastWeek_TargetGrowthRate 設定する beforeLastWeek_TargetGrowthRate
	 */
	public void setBeforeLastWeek_TargetGrowthRate(Float beforeLastWeek_TargetGrowthRate) {
		this.beforeLastWeek_TargetGrowthRate = beforeLastWeek_TargetGrowthRate;
	}

	/**
	 * @return beforeLastWeek_SalesProceedsToday
	 */
	public Long getBeforeLastWeek_SalesProceedsToday() {
		return beforeLastWeek_SalesProceedsToday;
	}

	/**
	 * @param beforeLastWeek_SalesProceedsToday 設定する beforeLastWeek_SalesProceedsToday
	 */
	public void setBeforeLastWeek_SalesProceedsToday(Long beforeLastWeek_SalesProceedsToday) {
		this.beforeLastWeek_SalesProceedsToday = beforeLastWeek_SalesProceedsToday;
	}

	/**
	 * @return beforeLastWeek_CumulativeSalesProceeds
	 */
	public Long getBeforeLastWeek_CumulativeSalesProceeds() {
		return beforeLastWeek_CumulativeSalesProceeds;
	}

	/**
	 * @param beforeLastWeek_CumulativeSalesProceeds 設定する beforeLastWeek_CumulativeSalesProceeds
	 */
	public void setBeforeLastWeek_CumulativeSalesProceeds(Long beforeLastWeek_CumulativeSalesProceeds) {
		this.beforeLastWeek_CumulativeSalesProceeds = beforeLastWeek_CumulativeSalesProceeds;
	}

	/**
	 * @return beforeLastWeek_AverageSalesProceeds
	 */
	public Long getBeforeLastWeek_AverageSalesProceeds() {
		return beforeLastWeek_AverageSalesProceeds;
	}

	/**
	 * @param beforeLastWeek_AverageSalesProceeds 設定する beforeLastWeek_AverageSalesProceeds
	 */
	public void setBeforeLastWeek_AverageSalesProceeds(Long beforeLastWeek_AverageSalesProceeds) {
		this.beforeLastWeek_AverageSalesProceeds = beforeLastWeek_AverageSalesProceeds;
	}

	/**
	 * @return beforeLastWeek_VisitorsCountToday
	 */
	public Long getBeforeLastWeek_VisitorsCountToday() {
		return beforeLastWeek_VisitorsCountToday;
	}

	/**
	 * @param beforeLastWeek_VisitorsCountToday 設定する beforeLastWeek_VisitorsCountToday
	 */
	public void setBeforeLastWeek_VisitorsCountToday(Long beforeLastWeek_VisitorsCountToday) {
		this.beforeLastWeek_VisitorsCountToday = beforeLastWeek_VisitorsCountToday;
	}

	/**
	 * @return beforeLastWeek_CumulativeVisitorsCount
	 */
	public Long getBeforeLastWeek_CumulativeVisitorsCount() {
		return beforeLastWeek_CumulativeVisitorsCount;
	}

	/**
	 * @param beforeLastWeek_CumulativeVisitorsCount 設定する beforeLastWeek_CumulativeVisitorsCount
	 */
	public void setBeforeLastWeek_CumulativeVisitorsCount(Long beforeLastWeek_CumulativeVisitorsCount) {
		this.beforeLastWeek_CumulativeVisitorsCount = beforeLastWeek_CumulativeVisitorsCount;
	}

	/**
	 * @return beforeLastWeek_AverageVisitorsCount
	 */
	public Float getBeforeLastWeek_AverageVisitorsCount() {
		return beforeLastWeek_AverageVisitorsCount;
	}

	/**
	 * @param beforeLastWeek_AverageVisitorsCount 設定する beforeLastWeek_AverageVisitorsCount
	 */
	public void setBeforeLastWeek_AverageVisitorsCount(Float beforeLastWeek_AverageVisitorsCount) {
		this.beforeLastWeek_AverageVisitorsCount = beforeLastWeek_AverageVisitorsCount;
	}

	/**
	 * @return beforeLastWeek_ShinkanCountToday
	 */
	public Long getBeforeLastWeek_ShinkanCountToday() {
		return beforeLastWeek_ShinkanCountToday;
	}

	/**
	 * @param beforeLastWeek_ShinkanCountToday 設定する beforeLastWeek_ShinkanCountToday
	 */
	public void setBeforeLastWeek_ShinkanCountToday(Long beforeLastWeek_ShinkanCountToday) {
		this.beforeLastWeek_ShinkanCountToday = beforeLastWeek_ShinkanCountToday;
	}

	/**
	 * @return beforeLastWeek_CumulativeShinkanCount
	 */
	public Long getBeforeLastWeek_CumulativeShinkanCount() {
		return beforeLastWeek_CumulativeShinkanCount;
	}

	/**
	 * @param beforeLastWeek_CumulativeShinkanCount 設定する beforeLastWeek_CumulativeShinkanCount
	 */
	public void setBeforeLastWeek_CumulativeShinkanCount(Long beforeLastWeek_CumulativeShinkanCount) {
		this.beforeLastWeek_CumulativeShinkanCount = beforeLastWeek_CumulativeShinkanCount;
	}

	/**
	 * @return beforeLastWeek_AverageShinkanCount
	 */
	public Float getBeforeLastWeek_AverageShinkanCount() {
		return beforeLastWeek_AverageShinkanCount;
	}

	/**
	 * @param beforeLastWeek_AverageShinkanCount 設定する beforeLastWeek_AverageShinkanCount
	 */
	public void setBeforeLastWeek_AverageShinkanCount(Float beforeLastWeek_AverageShinkanCount) {
		this.beforeLastWeek_AverageShinkanCount = beforeLastWeek_AverageShinkanCount;
	}

	/**
	 * @return beforeLastWeek_SaishinCountToday
	 */
	public Long getBeforeLastWeek_SaishinCountToday() {
		return beforeLastWeek_SaishinCountToday;
	}

	/**
	 * @param beforeLastWeek_SaishinCountToday 設定する beforeLastWeek_SaishinCountToday
	 */
	public void setBeforeLastWeek_SaishinCountToday(Long beforeLastWeek_SaishinCountToday) {
		this.beforeLastWeek_SaishinCountToday = beforeLastWeek_SaishinCountToday;
	}

	/**
	 * @return beforeLastWeek_CumulativeSaishinCount
	 */
	public Long getBeforeLastWeek_CumulativeSaishinCount() {
		return beforeLastWeek_CumulativeSaishinCount;
	}

	/**
	 * @param beforeLastWeek_CumulativeSaishinCount 設定する beforeLastWeek_CumulativeSaishinCount
	 */
	public void setBeforeLastWeek_CumulativeSaishinCount(Long beforeLastWeek_CumulativeSaishinCount) {
		this.beforeLastWeek_CumulativeSaishinCount = beforeLastWeek_CumulativeSaishinCount;
	}

	/**
	 * @return beforeLastWeek_AverageSaishinCount
	 */
	public Float getBeforeLastWeek_AverageSaishinCount() {
		return beforeLastWeek_AverageSaishinCount;
	}

	/**
	 * @param beforeLastWeek_AverageSaishinCount 設定する beforeLastWeek_AverageSaishinCount
	 */
	public void setBeforeLastWeek_AverageSaishinCount(Float beforeLastWeek_AverageSaishinCount) {
		this.beforeLastWeek_AverageSaishinCount = beforeLastWeek_AverageSaishinCount;
	}

	/**
	 * @return beforeLastWeek_SairaiCountToday
	 */
	public Long getBeforeLastWeek_SairaiCountToday() {
		return beforeLastWeek_SairaiCountToday;
	}

	/**
	 * @param beforeLastWeek_SairaiCountToday 設定する beforeLastWeek_SairaiCountToday
	 */
	public void setBeforeLastWeek_SairaiCountToday(Long beforeLastWeek_SairaiCountToday) {
		this.beforeLastWeek_SairaiCountToday = beforeLastWeek_SairaiCountToday;
	}

	/**
	 * @return beforeLastWeek_CumulativeSairaiCount
	 */
	public Long getBeforeLastWeek_CumulativeSairaiCount() {
		return beforeLastWeek_CumulativeSairaiCount;
	}

	/**
	 * @param beforeLastWeek_CumulativeSairaiCount 設定する beforeLastWeek_CumulativeSairaiCount
	 */
	public void setBeforeLastWeek_CumulativeSairaiCount(Long beforeLastWeek_CumulativeSairaiCount) {
		this.beforeLastWeek_CumulativeSairaiCount = beforeLastWeek_CumulativeSairaiCount;
	}

	/**
	 * @return beforeLastWeek_AverageSairaiCount
	 */
	public Float getBeforeLastWeek_AverageSairaiCount() {
		return beforeLastWeek_AverageSairaiCount;
	}

	/**
	 * @param beforeLastWeek_AverageSairaiCount 設定する beforeLastWeek_AverageSairaiCount
	 */
	public void setBeforeLastWeek_AverageSairaiCount(Float beforeLastWeek_AverageSairaiCount) {
		this.beforeLastWeek_AverageSairaiCount =beforeLastWeek_AverageSairaiCount;
	}

	/**
	 * @return beforeLastWeek_hinkyuCountToday
	 */
	public Long getBeforeLastWeek_ShinkyuCountToday() {
		return beforeLastWeek_ShinkyuCountToday;
	}

	/**
	 * @param beforeLastWeek_ShinkyuCountToday 設定する beforeLastWeek_ShinkyuCountToday
	 */
	public void setBeforeLastWeek_ShinkyuCountToday(Long beforeLastWeek_ShinkyuCountToday) {
		this.beforeLastWeek_ShinkyuCountToday = beforeLastWeek_ShinkyuCountToday;
	}

	/**
	 * @return beforeLastWeek_CumulativeShinkyuCount
	 */
	public Long getBeforeLastWeek_CumulativeShinkyuCount() {
		return beforeLastWeek_CumulativeShinkyuCount;
	}

	/**
	 * @param beforeLastWeek_CumulativeShinkyuCount 設定するbeforeLastWeek_CumulativeShinkyuCount
	 */
	public void setBeforeLastWeek_CumulativeShinkyuCount(Long beforeLastWeek_CumulativeShinkyuCount) {
		this.beforeLastWeek_CumulativeShinkyuCount = beforeLastWeek_CumulativeShinkyuCount;
	}

	/**
	 * @return beforeLastWeek_AverageShinkyuCount
	 */
	public Float getBeforeLastWeek_AverageShinkyuCount() {
		return beforeLastWeek_AverageShinkyuCount;
	}

	/**
	 * @param beforeLastWeek_AverageShinkyuCount 設定する beforeLastWeek_AverageShinkyuCount
	 */
	public void setBeforeLastWeek_AverageShinkyuCount(Float beforeLastWeek_AverageShinkyuCount) {
		this.beforeLastWeek_AverageShinkyuCount = beforeLastWeek_AverageShinkyuCount;
	}

	/**
	 * @return beforeLastWeek_SecondRecurringRate
	 */
	public Float getBeforeLastWeek_SecondRecurringRate() {
		return beforeLastWeek_SecondRecurringRate;
	}

	/**
	 * @param beforeLastWeek_SecondRecurringRate 設定する beforeLastWeek_SecondRecurringRate
	 */
	public void setBeforeLastWeek_SecondRecurringRate(Float beforeLastWeek_SecondRecurringRate) {
		this.beforeLastWeek_SecondRecurringRate = beforeLastWeek_SecondRecurringRate;
	}

	/**
	 * @return beforeLastWeek_FifthRecurringRate
	 */
	public Float getBeforeLastWeek_FifthRecurringRate() {
		return beforeLastWeek_FifthRecurringRate;
	}

	/**
	 * @param beforeLastWeek_FifthRecurringRate 設定する beforeLastWeek_FifthRecurringRate
	 */
	public void setBeforeLastWeek_FifthRecurringRate(Float beforeLastWeek_FifthRecurringRate) {
		this.beforeLastWeek_FifthRecurringRate = beforeLastWeek_FifthRecurringRate;
	}

	/**
	 * @return beforeLastWeek_FreePassCount
	 */
	public Long getBeforeLastWeek_FreePassCount() {
		return beforeLastWeek_FreePassCount;
	}

	/**
	 * @param beforeLastWeek_FreePassCount 設定する beforeLastWeek_FreePassCount
	 */
	public void setBeforeLastWeek_FreePassCount(Long beforeLastWeek_FreePassCount) {
		this.beforeLastWeek_FreePassCount = beforeLastWeek_FreePassCount;
	}

	/**
	 * @return beforeLastWeek_AverageVisitCount
	 */
	public Float getBeforeLastWeek_AverageVisitCount() {
		return beforeLastWeek_AverageVisitCount;
	}

	/**
	 * @param beforeLastWeek_AverageVisitCount 設定する beforeLastWeek_AverageVisitCount
	 */
	public void setBeforeLastWeek_AverageVisitCount(Float beforeLastWeek_AverageVisitCount) {
		this.beforeLastWeek_AverageVisitCount = beforeLastWeek_AverageVisitCount;
	}

	/**
	 * @return beforeLastWeek_TrafficPatientCount
	 */
	public Long getBeforeLastWeek_TrafficPatientCount() {
		return beforeLastWeek_TrafficPatientCount;
	}

	/**
	 * @param beforeLastWeek_TrafficPatientCount 設定する beforeLastWeek_TrafficPatientCount
	 */
	public void setBeforeLastWeek_TrafficPatientCount(Long beforeLastWeek_TrafficPatientCount) {
		this.beforeLastWeek_TrafficPatientCount = beforeLastWeek_TrafficPatientCount;
	}

	/**
	 * @return beforeLastWeek_AverageTrafficPatientVisitCount
	 */
	public Float getBeforeLastWeek_AverageTrafficPatientVisitCount() {
		return beforeLastWeek_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param beforeLastWeek_AverageTrafficPatientVisitCount 設定する beforeLastWeek_AverageTrafficPatientVisitCount
	 */
	public void setBeforeLastWeek_AverageTrafficPatientVisitCount(Float beforeLastWeek_AverageTrafficPatientVisitCount) {
		this.beforeLastWeek_AverageTrafficPatientVisitCount = beforeLastWeek_AverageTrafficPatientVisitCount;
	}


	//先週

	/**
	 * @param lastWeek_OperatingDays
	 */
	public Long getLastWeek_OperatingDays() {
		return this.lastWeek_OperatingDays;
	}

	/**
	 * @param lastWeek_OperatingDays セットする lastWeek_OperatingDays
	 */
	public void setLastWeek_OperatingDays(Long lastWeek_OperatingDays) {
		this.lastWeek_OperatingDays = lastWeek_OperatingDays;
	}

	/**
	 * @return lastWeek_SalesTarget
	 */
	public Long getLastWeek_SalesTarget() {
		return lastWeek_SalesTarget;
	}

	/**
	 * @param lastWeek_SalesTarget 設定する lastWeek_SalesTarget
	 */
	public void setLastWeek_SalesTarget(Long lastWeek_SalesTarget) {
		this.lastWeek_SalesTarget = lastWeek_SalesTarget;
	}

	/**
	 * @return lastWeek_PromptSalesReport
	 */
	public Long getLastWeek_PromptSalesReport() {
		return lastWeek_PromptSalesReport;
	}

	/**
	 * @param lastWeek_PromptSalesReport 設定する lastWeek_PromptSalesReport
	 */
	public void setLastWeek_PromptSalesReport(Long lastWeek_PromptSalesReport) {
		this.lastWeek_PromptSalesReport = lastWeek_PromptSalesReport;
	}

	/**
	 * @return lastWeek_SalesTargetDiff
	 */
	public Long getLastWeek_SalesTargetDiff() {
		return lastWeek_SalesTargetDiff;
	}

	/**
	 * @param lastWeek_SalesTargetDiff 設定する lastWeek_SalesTargetDiff
	 */
	public void setLastWeek_SalesTargetDiff(Long lastWeek_SalesTargetDiff) {
		this.lastWeek_SalesTargetDiff = lastWeek_SalesTargetDiff;
	}

	/**
	 * @return lastWeek_TargetGrowthRate
	 */
	public Float getLastWeek_TargetGrowthRate() {
		return lastWeek_TargetGrowthRate;
	}

	/**
	 * @param lastWeek_TargetGrowthRate 設定する lastWeek_TargetGrowthRate
	 */
	public void setLastWeek_TargetGrowthRate(Float lastWeek_TargetGrowthRate) {
		this.lastWeek_TargetGrowthRate = lastWeek_TargetGrowthRate;
	}

	/**
	 * @return lastWeek_SalesProceedsToday
	 */
	public Long getLastWeek_SalesProceedsToday() {
		return lastWeek_SalesProceedsToday;
	}

	/**
	 * @param lastWeek_SalesProceedsToday 設定する lastWeek_SalesProceedsToday
	 */
	public void setLastWeek_SalesProceedsToday(Long lastWeek_SalesProceedsToday) {
		this.lastWeek_SalesProceedsToday = lastWeek_SalesProceedsToday;
	}

	/**
	 * @return lastWeek_CumulativeSalesProceeds
	 */
	public Long getLastWeek_CumulativeSalesProceeds() {
		return lastWeek_CumulativeSalesProceeds;
	}

	/**
	 * @param lastWeek_CumulativeSalesProceeds 設定する lastWeek_CumulativeSalesProceeds
	 */
	public void setLastWeek_CumulativeSalesProceeds(Long lastWeek_CumulativeSalesProceeds) {
		this.lastWeek_CumulativeSalesProceeds = lastWeek_CumulativeSalesProceeds;
	}

	/**
	 * @return lastWeek_AverageSalesProceeds
	 */
	public Long getLastWeek_AverageSalesProceeds() {
		return lastWeek_AverageSalesProceeds;
	}

	/**
	 * @param lastWeek_AverageSalesProceeds 設定する lastWeek_AverageSalesProceeds
	 */
	public void setLastWeek_AverageSalesProceeds(Long lastWeek_AverageSalesProceeds) {
		this.lastWeek_AverageSalesProceeds = lastWeek_AverageSalesProceeds;
	}

	/**
	 * @return lastWeek_VisitorsCountToday
	 */
	public Long getLastWeek_VisitorsCountToday() {
		return lastWeek_VisitorsCountToday;
	}

	/**
	 * @param lastWeek_VisitorsCountToday 設定する lastWeek_VisitorsCountToday
	 */
	public void setLastWeek_VisitorsCountToday(Long lastWeek_VisitorsCountToday) {
		this.lastWeek_VisitorsCountToday = lastWeek_VisitorsCountToday;
	}

	/**
	 * @return lastWeek_CumulativeVisitorsCount
	 */
	public Long getLastWeek_CumulativeVisitorsCount() {
		return lastWeek_CumulativeVisitorsCount;
	}

	/**
	 * @param lastWeek_CumulativeVisitorsCount 設定する lastWeek_CumulativeVisitorsCount
	 */
	public void setLastWeek_CumulativeVisitorsCount(Long lastWeek_CumulativeVisitorsCount) {
		this.lastWeek_CumulativeVisitorsCount = lastWeek_CumulativeVisitorsCount;
	}

	/**
	 * @return lastWeek_AverageVisitorsCount
	 */
	public Float getLastWeek_AverageVisitorsCount() {
		return lastWeek_AverageVisitorsCount;
	}

	/**
	 * @param lastWeek_AverageVisitorsCount 設定する lastWeek_AverageVisitorsCount
	 */
	public void setLastWeek_AverageVisitorsCount(Float lastWeek_AverageVisitorsCount) {
		this.lastWeek_AverageVisitorsCount = lastWeek_AverageVisitorsCount;
	}

	/**
	 * @return lastWeek_ShinkanCountToday
	 */
	public Long getLastWeek_ShinkanCountToday() {
		return lastWeek_ShinkanCountToday;
	}

	/**
	 * @param lastWeek_ShinkanCountToday 設定する lastWeek_ShinkanCountToday
	 */
	public void setLastWeek_ShinkanCountToday(Long lastWeek_ShinkanCountToday) {
		this.lastWeek_ShinkanCountToday = lastWeek_ShinkanCountToday;
	}

	/**
	 * @return lastWeek_CumulativeShinkanCount
	 */
	public Long getLastWeek_CumulativeShinkanCount() {
		return lastWeek_CumulativeShinkanCount;
	}

	/**
	 * @param lastWeek_CumulativeShinkanCount 設定する lastWeek_CumulativeShinkanCount
	 */
	public void setLastWeek_CumulativeShinkanCount(Long lastWeek_CumulativeShinkanCount) {
		this.lastWeek_CumulativeShinkanCount = lastWeek_CumulativeShinkanCount;
	}

	/**
	 * @return lastWeek_AverageShinkanCount
	 */
	public Float getLastWeek_AverageShinkanCount() {
		return lastWeek_AverageShinkanCount;
	}

	/**
	 * @param lastWeek_AverageShinkanCount 設定する lastWeek_AverageShinkanCount
	 */
	public void setLastWeek_AverageShinkanCount(Float lastWeek_AverageShinkanCount) {
		this.lastWeek_AverageShinkanCount = lastWeek_AverageShinkanCount;
	}

	/**
	 * @return lastWeek_SaishinCountToday
	 */
	public Long getLastWeek_SaishinCountToday() {
		return lastWeek_SaishinCountToday;
	}

	/**
	 * @param lastWeek_SaishinCountToday 設定する lastWeek_SaishinCountToday
	 */
	public void setLastWeek_SaishinCountToday(Long lastWeek_SaishinCountToday) {
		this.lastWeek_SaishinCountToday = lastWeek_SaishinCountToday;
	}

	/**
	 * @return lastWeek_CumulativeSaishinCount
	 */
	public Long getLastWeek_CumulativeSaishinCount() {
		return lastWeek_CumulativeSaishinCount;
	}

	/**
	 * @param lastWeek_CumulativeSaishinCount 設定する lastWeek_CumulativeSaishinCount
	 */
	public void setLastWeek_CumulativeSaishinCount(Long lastWeek_CumulativeSaishinCount) {
		this.lastWeek_CumulativeSaishinCount = lastWeek_CumulativeSaishinCount;
	}

	/**
	 * @return lastWeek_AverageSaishinCount
	 */
	public Float getLastWeek_AverageSaishinCount() {
		return lastWeek_AverageSaishinCount;
	}

	/**
	 * @param lastWeek_AverageSaishinCount 設定する lastWeek_AverageSaishinCount
	 */
	public void setLastWeek_AverageSaishinCount(Float lastWeek_AverageSaishinCount) {
		this.lastWeek_AverageSaishinCount = lastWeek_AverageSaishinCount;
	}

	/**
	 * @return lastWeek_SairaiCountToday
	 */
	public Long getLastWeek_SairaiCountToday() {
		return lastWeek_SairaiCountToday;
	}

	/**
	 * @param lastWeek_SairaiCountToday 設定する lastWeek_SairaiCountToday
	 */
	public void setLastWeek_SairaiCountToday(Long lastWeek_SairaiCountToday) {
		this.lastWeek_SairaiCountToday = lastWeek_SairaiCountToday;
	}

	/**
	 * @return lastWeek_CumulativeSairaiCount
	 */
	public Long getLastWeek_CumulativeSairaiCount() {
		return lastWeek_CumulativeSairaiCount;
	}

	/**
	 * @param lastWeek_CumulativeSairaiCount 設定する lastWeek_CumulativeSairaiCount
	 */
	public void setLastWeek_CumulativeSairaiCount(Long lastWeek_CumulativeSairaiCount) {
		this.lastWeek_CumulativeSairaiCount = lastWeek_CumulativeSairaiCount;
	}

	/**
	 * @return lastWeek_AverageSairaiCount
	 */
	public Float getLastWeek_AverageSairaiCount() {
		return lastWeek_AverageSairaiCount;
	}

	/**
	 * @param lastWeek_AverageSairaiCount 設定する lastWeek_AverageSairaiCount
	 */
	public void setLastWeek_AverageSairaiCount(Float lastWeek_AverageSairaiCount) {
		this.lastWeek_AverageSairaiCount = lastWeek_AverageSairaiCount;
	}

	/**
	 * @return lastWeek_ShinkyuCountToday
	 */
	public Long getLastWeek_ShinkyuCountToday() {
		return lastWeek_ShinkyuCountToday;
	}

	/**
	 * @param lastWeek_ShinkyuCountToday 設定する lastWeek_ShinkyuCountToday
	 */
	public void setLastWeek_ShinkyuCountToday(Long lastWeek_ShinkyuCountToday) {
		this.lastWeek_ShinkyuCountToday = lastWeek_ShinkyuCountToday;
	}

	/**
	 * @return lastWeek_CumulativeShinkyuCount
	 */
	public Long getLastWeek_CumulativeShinkyuCount() {
		return lastWeek_CumulativeShinkyuCount;
	}

	/**
	 * @param lastWeek_CumulativeShinkyuCount 設定する lastWeek_CumulativeShinkyuCount
	 */
	public void setLastWeek_CumulativeShinkyuCount(Long lastWeek_CumulativeShinkyuCount) {
		this.lastWeek_CumulativeShinkyuCount = lastWeek_CumulativeShinkyuCount;
	}

	/**
	 * @return lastWeek_AverageShinkyuCount
	 */
	public Float getLastWeek_AverageShinkyuCount() {
		return lastWeek_AverageShinkyuCount;
	}

	/**
	 * @param lastWeek_AverageShinkyuCount 設定する lastWeek_AverageShinkyuCount
	 */
	public void setLastWeek_AverageShinkyuCount(Float lastWeek_AverageShinkyuCount) {
		this.lastWeek_AverageShinkyuCount = lastWeek_AverageShinkyuCount;
	}

	/**
	 * @return lastWeek_SecondRecurringRate
	 */
	public Float getLastWeek_SecondRecurringRate() {
		return lastWeek_SecondRecurringRate;
	}

	/**
	 * @param lastWeek_SecondRecurringRate 設定する lastWeek_SecondRecurringRate
	 */
	public void setLastWeek_SecondRecurringRate(Float lastWeek_SecondRecurringRate) {
		this.lastWeek_SecondRecurringRate = lastWeek_SecondRecurringRate;
	}

	/**
	 * @return lastWeek_FifthRecurringRate
	 */
	public Float getLastWeek_FifthRecurringRate() {
		return lastWeek_FifthRecurringRate;
	}

	/**
	 * @param lastWeek_FifthRecurringRate 設定する lastWeek_FifthRecurringRate
	 */
	public void setLastWeek_FifthRecurringRate(Float lastWeek_FifthRecurringRate) {
		this.lastWeek_FifthRecurringRate = lastWeek_FifthRecurringRate;
	}

	/**
	 * @return lastWeek_FreePassCount
	 */
	public Long getLastWeek_FreePassCount() {
		return lastWeek_FreePassCount;
	}

	/**
	 * @param lastWeek_FreePassCount 設定する lastWeek_FreePassCount
	 */
	public void setLastWeek_FreePassCount(Long lastWeek_FreePassCount) {
		this.lastWeek_FreePassCount = lastWeek_FreePassCount;
	}

	/**
	 * @return lastWeek_AverageVisitCount
	 */
	public Float getLastWeek_AverageVisitCount() {
		return lastWeek_AverageVisitCount;
	}

	/**
	 * @param lastWeek_AverageVisitCount 設定する lastWeek_AverageVisitCount
	 */
	public void setLastWeek_AverageVisitCount(Float lastWeek_AverageVisitCount) {
		this.lastWeek_AverageVisitCount = lastWeek_AverageVisitCount;
	}

	/**
	 * @return lastWeek_TrafficPatientCount
	 */
	public Long getLastWeek_TrafficPatientCount() {
		return lastWeek_TrafficPatientCount;
	}

	/**
	 * @param lastWeek_TrafficPatientCount 設定する lastWeek_TrafficPatientCount
	 */
	public void setLastWeek_TrafficPatientCount(Long lastWeek_TrafficPatientCount) {
		this.lastWeek_TrafficPatientCount = lastWeek_TrafficPatientCount;
	}

	/**
	 * @return lastWeek_AverageTrafficPatientVisitCount
	 */
	public Float getLastWeek_AverageTrafficPatientVisitCount() {
		return lastWeek_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param lastWeek_AverageTrafficPatientVisitCount 設定する lastWeek_AverageTrafficPatientVisitCount
	 */
	public void setLastWeek_AverageTrafficPatientVisitCount(Float lastWeek_AverageTrafficPatientVisitCount) {
		this.lastWeek_AverageTrafficPatientVisitCount = lastWeek_AverageTrafficPatientVisitCount;
	}


	//前月

	/**
	 * @param lastMonth_OperatingDays
	 */
	public Long getLastMonth_OperatingDays() {
		return this.lastMonth_OperatingDays;
	}

	/**
	 * @param lastMonth_OperatingDays セットする lastMonth_OperatingDays
	 */
	public void setLastMonth_OperatingDays(Long lastMonth_OperatingDays) {
		this.lastMonth_OperatingDays = lastMonth_OperatingDays;
	}

	/**
	 * @return lastMonth_SalesTarget
	 */
	public Long getLastMonth_SalesTarget() {
		return lastMonth_SalesTarget;
	}

	/**
	 * @param lastMonth_SalesTarget 設定する lastMonth_SalesTarget
	 */
	public void setLastMonth_SalesTarget(Long lastMonth_SalesTarget) {
		this.lastMonth_SalesTarget = lastMonth_SalesTarget;
	}

	/**
	 * @return lastMonth_PromptSalesReport
	 */
	public Long getLastMonth_PromptSalesReport() {
		return lastMonth_PromptSalesReport;
	}

	/**
	 * @param lastMonth_PromptSalesReport 設定する lastMonth_PromptSalesReport
	 */
	public void setLastMonth_PromptSalesReport(Long lastMonth_PromptSalesReport) {
		this.lastMonth_PromptSalesReport = lastMonth_PromptSalesReport;
	}

	/**
	 * @return lastMonth_SalesTargetDiff
	 */
	public Long getLastMonth_SalesTargetDiff() {
		return lastMonth_SalesTargetDiff;
	}

	/**
	 * @param lastMonth_SalesTargetDiff 設定する lastMonth_SalesTargetDiff
	 */
	public void setLastMonth_SalesTargetDiff(Long lastMonth_SalesTargetDiff) {
		this.lastMonth_SalesTargetDiff = lastMonth_SalesTargetDiff;
	}

	/**
	 * @return lastMonth_TargetGrowthRate
	 */
	public Float getLastMonth_TargetGrowthRate() {
		return lastMonth_TargetGrowthRate;
	}

	/**
	 * @param lastMonth_TargetGrowthRate 設定する lastMonth_TargetGrowthRate
	 */
	public void setLastMonth_TargetGrowthRate(Float lastMonth_TargetGrowthRate) {
		this.lastMonth_TargetGrowthRate = lastMonth_TargetGrowthRate;
	}

	/**
	 * @return lastMonth_SalesProceedsToday
	 */
	public Long getLastMonth_SalesProceedsToday() {
		return lastMonth_SalesProceedsToday;
	}

	/**
	 * @param lastMonth_SalesProceedsToday 設定する lastMonth_SalesProceedsToday
	 */
	public void setLastMonth_SalesProceedsToday(Long lastMonth_SalesProceedsToday) {
		this.lastMonth_SalesProceedsToday = lastMonth_SalesProceedsToday;
	}

	/**
	 * @return lastMonth_CumulativeSalesProceeds
	 */
	public Long getLastMonth_CumulativeSalesProceeds() {
		return lastMonth_CumulativeSalesProceeds;
	}

	/**
	 * @param lastMonth_CumulativeSalesProceeds 設定する lastMonth_CumulativeSalesProceeds
	 */
	public void setLastMonth_CumulativeSalesProceeds(Long lastMonth_CumulativeSalesProceeds) {
		this.lastMonth_CumulativeSalesProceeds = lastMonth_CumulativeSalesProceeds;
	}

	/**
	 * @return lastMonth_AverageSalesProceeds
	 */
	public Long getLastMonth_AverageSalesProceeds() {
		return lastMonth_AverageSalesProceeds;
	}

	/**
	 * @param lastMonth_AverageSalesProceeds 設定する lastMonth_AverageSalesProceeds
	 */
	public void setLastMonth_AverageSalesProceeds(Long lastMonth_AverageSalesProceeds) {
		this.lastMonth_AverageSalesProceeds = lastMonth_AverageSalesProceeds;
	}

	/**
	 * @return lastMonth_VisitorsCountToday
	 */
	public Long getLastMonth_VisitorsCountToday() {
		return lastMonth_VisitorsCountToday;
	}

	/**
	 * @param lastMonth_VisitorsCountToday 設定する lastMonth_VisitorsCountToday
	 */
	public void setLastMonth_VisitorsCountToday(Long lastMonth_VisitorsCountToday) {
		this.lastMonth_VisitorsCountToday = lastMonth_VisitorsCountToday;
	}

	/**
	 * @return lastMonth_CumulativeVisitorsCount
	 */
	public Long getLastMonth_CumulativeVisitorsCount() {
		return lastMonth_CumulativeVisitorsCount;
	}

	/**
	 * @param lastMonth_CumulativeVisitorsCount 設定する lastMonth_CumulativeVisitorsCount
	 */
	public void setLastMonth_CumulativeVisitorsCount(Long lastMonth_CumulativeVisitorsCount) {
		this.lastMonth_CumulativeVisitorsCount = lastMonth_CumulativeVisitorsCount;
	}

	/**
	 * @return lastMonth_AverageVisitorsCount
	 */
	public Float getLastMonth_AverageVisitorsCount() {
		return lastMonth_AverageVisitorsCount;
	}

	/**
	 * @param lastMonth_AverageVisitorsCount 設定する lastMonth_AverageVisitorsCount
	 */
	public void setLastMonth_AverageVisitorsCount(Float lastMonth_AverageVisitorsCount) {
		this.lastMonth_AverageVisitorsCount = lastMonth_AverageVisitorsCount;
	}

	/**
	 * @return lastMonth_ShinkanCountToday
	 */
	public Long getLastMonth_ShinkanCountToday() {
		return lastMonth_ShinkanCountToday;
	}

	/**
	 * @param lastMonth_ShinkanCountToday 設定する lastMonth_ShinkanCountToday
	 */
	public void setLastMonth_ShinkanCountToday(Long lastMonth_ShinkanCountToday) {
		this.lastMonth_ShinkanCountToday = lastMonth_ShinkanCountToday;
	}

	/**
	 * @return lastMonth_CumulativeShinkanCount
	 */
	public Long getLastMonth_CumulativeShinkanCount() {
		return lastMonth_CumulativeShinkanCount;
	}

	/**
	 * @param lastMonth_CumulativeShinkanCount 設定する lastMonth_CumulativeShinkanCount
	 */
	public void setLastMonth_CumulativeShinkanCount(Long lastMonth_CumulativeShinkanCount) {
		this.lastMonth_CumulativeShinkanCount = lastMonth_CumulativeShinkanCount;
	}

	/**
	 * @return lastMonth_AverageShinkanCount
	 */
	public Float getLastMonth_AverageShinkanCount() {
		return lastMonth_AverageShinkanCount;
	}

	/**
	 * @param lastMonth_AverageShinkanCount 設定する lastMonth_AverageShinkanCount
	 */
	public void setLastMonth_AverageShinkanCount(Float lastMonth_AverageShinkanCount) {
		this.lastMonth_AverageShinkanCount = lastMonth_AverageShinkanCount;
	}

	/**
	 * @return lastMonth_SaishinCountToday
	 */
	public Long getLastMonth_SaishinCountToday() {
		return lastMonth_SaishinCountToday;
	}

	/**
	 * @param lastMonth_SaishinCountToday 設定する lastMonth_SaishinCountToday
	 */
	public void setLastMonth_SaishinCountToday(Long lastMonth_SaishinCountToday) {
		this.lastMonth_SaishinCountToday = lastMonth_SaishinCountToday;
	}

	/**
	 * @return lastMonth_CumulativeSaishinCount
	 */
	public Long getLastMonth_CumulativeSaishinCount() {
		return lastMonth_CumulativeSaishinCount;
	}

	/**
	 * @param lastMonth_CumulativeSaishinCount 設定する lastMonth_CumulativeSaishinCount
	 */
	public void setLastMonth_CumulativeSaishinCount(Long lastMonth_CumulativeSaishinCount) {
		this.lastMonth_CumulativeSaishinCount = lastMonth_CumulativeSaishinCount;
	}

	/**
	 * @return lastMonth_AverageSaishinCount
	 */
	public Float getLastMonth_AverageSaishinCount() {
		return lastMonth_AverageSaishinCount;
	}

	/**
	 * @param lastMonth_AverageSaishinCount 設定する lastMonth_AverageSaishinCount
	 */
	public void setLastMonth_AverageSaishinCount(Float lastMonth_AverageSaishinCount) {
		this.lastMonth_AverageSaishinCount = lastMonth_AverageSaishinCount;
	}

	/**
	 * @return lastMonth_SairaiCountToday
	 */
	public Long getLastMonth_SairaiCountToday() {
		return lastMonth_SairaiCountToday;
	}

	/**
	 * @param lastMonth_SairaiCountToday 設定する lastMonth_SairaiCountToday
	 */
	public void setLastMonth_SairaiCountToday(Long lastMonth_SairaiCountToday) {
		this.lastMonth_SairaiCountToday = lastMonth_SairaiCountToday;
	}

	/**
	 * @return lastMonth_CumulativeSairaiCount
	 */
	public Long getLastMonth_CumulativeSairaiCount() {
		return lastMonth_CumulativeSairaiCount;
	}

	/**
	 * @param lastMonth_CumulativeSairaiCount 設定する lastMonth_CumulativeSairaiCount
	 */
	public void setLastMonth_CumulativeSairaiCount(Long lastMonth_CumulativeSairaiCount) {
		this.lastMonth_CumulativeSairaiCount = lastMonth_CumulativeSairaiCount;
	}

	/**
	 * @return lastMonth_AverageSairaiCount
	 */
	public Float getLastMonth_AverageSairaiCount() {
		return lastMonth_AverageSairaiCount;
	}

	/**
	 * @param lastMonth_AverageSairaiCount 設定する lastMonth_AverageSairaiCount
	 */
	public void setLastMonth_AverageSairaiCount(Float lastMonth_AverageSairaiCount) {
		this.lastMonth_AverageSairaiCount = lastMonth_AverageSairaiCount;
	}

	/**
	 * @return lastMonth_ShinkyuCountToday
	 */
	public Long getLastMonth_ShinkyuCountToday() {
		return lastMonth_ShinkyuCountToday;
	}

	/**
	 * @param lastMonth_ShinkyuCountToday 設定する lastMonth_ShinkyuCountToday
	 */
	public void setLastMonth_ShinkyuCountToday(Long lastMonth_ShinkyuCountToday) {
		this.lastMonth_ShinkyuCountToday = lastMonth_ShinkyuCountToday;
	}

	/**
	 * @return lastMonth_CumulativeShinkyuCount
	 */
	public Long getLastMonth_CumulativeShinkyuCount() {
		return lastMonth_CumulativeShinkyuCount;
	}

	/**
	 * @param lastMonth_CumulativeShinkyuCount 設定する lastMonth_CumulativeShinkyuCount
	 */
	public void setLastMonth_CumulativeShinkyuCount(Long lastMonth_CumulativeShinkyuCount) {
		this.lastMonth_CumulativeShinkyuCount = lastMonth_CumulativeShinkyuCount;
	}

	/**
	 * @return lastMonth_AverageShinkyuCount
	 */
	public Float getLastMonth_AverageShinkyuCount() {
		return lastMonth_AverageShinkyuCount;
	}

	/**
	 * @param lastMonth_AverageShinkyuCount 設定する lastMonth_AverageShinkyuCount
	 */
	public void setLastMonth_AverageShinkyuCount(Float lastMonth_AverageShinkyuCount) {
		this.lastMonth_AverageShinkyuCount = lastMonth_AverageShinkyuCount;
	}

	/**
	 * @return lastMonth_SecondRecurringRate
	 */
	public Float getLastMonth_SecondRecurringRate() {
		return lastMonth_SecondRecurringRate;
	}

	/**
	 * @param lastMonth_SecondRecurringRate 設定する lastMonth_SecondRecurringRate
	 */
	public void setLastMonth_SecondRecurringRate(Float lastMonth_SecondRecurringRate) {
		this.lastMonth_SecondRecurringRate = lastMonth_SecondRecurringRate;
	}

	/**
	 * @return lastMonth_FifthRecurringRate
	 */
	public Float getLastMonth_FifthRecurringRate() {
		return lastMonth_FifthRecurringRate;
	}

	/**
	 * @param lastMonth_FifthRecurringRate 設定する lastMonth_FifthRecurringRate
	 */
	public void setLastMonth_FifthRecurringRate(Float lastMonth_FifthRecurringRate) {
		this.lastMonth_FifthRecurringRate = lastMonth_FifthRecurringRate;
	}

	/**
	 * @return lastMonth_FreePassCount
	 */
	public Long getLastMonth_FreePassCount() {
		return lastMonth_FreePassCount;
	}

	/**
	 * @param lastMonth_FreePassCount 設定する lastMonth_FreePassCount
	 */
	public void setLastMonth_FreePassCount(Long lastMonth_FreePassCount) {
		this.lastMonth_FreePassCount = lastMonth_FreePassCount;
	}

	/**
	 * @return lastMonth_AverageVisitCount
	 */
	public Float getLastMonth_AverageVisitCount() {
		return lastMonth_AverageVisitCount;
	}

	/**
	 * @param lastMonth_AverageVisitCount 設定する lastMonth_AverageVisitCount
	 */
	public void setLastMonth_AverageVisitCount(Float lastMonth_AverageVisitCount) {
		this.lastMonth_AverageVisitCount = lastMonth_AverageVisitCount;
	}

	/**
	 * @return lastMonth_TrafficPatientCount
	 */
	public Long getLastMonth_TrafficPatientCount() {
		return lastMonth_TrafficPatientCount;
	}

	/**
	 * @param lastMonth_TrafficPatientCount 設定する lastMonth_TrafficPatientCount
	 */
	public void setLastMonth_TrafficPatientCount(Long lastMonth_TrafficPatientCount) {
		this.lastMonth_TrafficPatientCount = lastMonth_TrafficPatientCount;
	}

	/**
	 * @return lastMonth_AverageTrafficPatientVisitCount
	 */
	public Float getLastMonth_AverageTrafficPatientVisitCount() {
		return lastMonth_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param lastMonth_AverageTrafficPatientVisitCount 設定する lastMonth_AverageTrafficPatientVisitCount
	 */
	public void setLastMonth_AverageTrafficPatientVisitCount(Float lastMonth_AverageTrafficPatientVisitCount) {
		this.lastMonth_AverageTrafficPatientVisitCount = lastMonth_AverageTrafficPatientVisitCount;
	}


	//前月比

	/**
	 * @return mom_SalesTarget
	 */
	public Float getMom_SalesTarget() {
		return mom_SalesTarget;
	}

	/**
	 * @param mom_SalesTarget 設定する mom_SalesTarget
	 */
	public void setMom_SalesTarget(Float mom_SalesTarget) {
		this.mom_SalesTarget = mom_SalesTarget;
	}

	/**
	 * @return mom_PromptSalesReport
	 */
	public Float getMom_PromptSalesReport() {
		return mom_PromptSalesReport;
	}

	/**
	 * @param mom_PromptSalesReport 設定する mom_PromptSalesReport
	 */
	public void setMom_PromptSalesReport(Float mom_PromptSalesReport) {
		this.mom_PromptSalesReport = mom_PromptSalesReport;
	}

	/**
	 * @return mom_SalesTargetDiff
	 */
	public Float getMom_SalesTargetDiff() {
		return mom_SalesTargetDiff;
	}

	/**
	 * @param mom_SalesTargetDiff 設定する mom_SalesTargetDiff
	 */
	public void setMom_SalesTargetDiff(Float mom_SalesTargetDiff) {
		this.mom_SalesTargetDiff = mom_SalesTargetDiff;
	}

	/**
	 * @return mom_TargetGrowthRate
	 */
	public Float getMom_TargetGrowthRate() {
		return mom_TargetGrowthRate;
	}

	/**
	 * @param mom_TargetGrowthRate 設定する mom_TargetGrowthRate
	 */
	public void setMom_TargetGrowthRate(Float mom_TargetGrowthRate) {
		this.mom_TargetGrowthRate = mom_TargetGrowthRate;
	}

	/**
	 * @return mom_SalesProceedsToday
	 */
	public Float getMom_SalesProceedsToday() {
		return mom_SalesProceedsToday;
	}

	/**
	 * @param mom_SalesProceedsToday 設定する mom_SalesProceedsToday
	 */
	public void setMom_SalesProceedsToday(Float mom_SalesProceedsToday) {
		this.mom_SalesProceedsToday = mom_SalesProceedsToday;
	}

	/**
	 * @return mom_CumulativeSalesProceeds
	 */
	public Float getMom_CumulativeSalesProceeds() {
		return mom_CumulativeSalesProceeds;
	}

	/**
	 * @param mom_CumulativeSalesProceeds 設定する mom_CumulativeSalesProceeds
	 */
	public void setMom_CumulativeSalesProceeds(Float mom_CumulativeSalesProceeds) {
		this.mom_CumulativeSalesProceeds = mom_CumulativeSalesProceeds;
	}

	/**
	 * @return mom_AverageSalesProceeds
	 */
	public Float getMom_AverageSalesProceeds() {
		return mom_AverageSalesProceeds;
	}

	/**
	 * @param mom_AverageSalesProceeds 設定する mom_AverageSalesProceeds
	 */
	public void setMom_AverageSalesProceeds(Float mom_AverageSalesProceeds) {
		this.mom_AverageSalesProceeds = mom_AverageSalesProceeds;
	}

	/**
	 * @return mom_VisitorsCountToday
	 */
	public Float getMom_VisitorsCountToday() {
		return mom_VisitorsCountToday;
	}

	/**
	 * @param mom_VisitorsCountToday 設定する mom_VisitorsCountToday
	 */
	public void setMom_VisitorsCountToday(Float mom_VisitorsCountToday) {
		this.mom_VisitorsCountToday = mom_VisitorsCountToday;
	}

	/**
	 * @return mom_CumulativeVisitorsCount
	 */
	public Float getMom_CumulativeVisitorsCount() {
		return mom_CumulativeVisitorsCount;
	}

	/**
	 * @param mom_CumulativeVisitorsCount 設定する mom_CumulativeVisitorsCount
	 */
	public void setMom_CumulativeVisitorsCount(Float mom_CumulativeVisitorsCount) {
		this.mom_CumulativeVisitorsCount = mom_CumulativeVisitorsCount;
	}

	/**
	 * @return mom_AverageVisitorsCount
	 */
	public Float getMom_AverageVisitorsCount() {
		return mom_AverageVisitorsCount;
	}

	/**
	 * @param mom_AverageVisitorsCount 設定する mom_AverageVisitorsCount
	 */
	public void setMom_AverageVisitorsCount(Float mom_AverageVisitorsCount) {
		this.mom_AverageVisitorsCount = mom_AverageVisitorsCount;
	}

	/**
	 * @return mom_ShinkanCountToday
	 */
	public Float getMom_ShinkanCountToday() {
		return mom_ShinkanCountToday;
	}

	/**
	 * @param mom_ShinkanCountToday 設定する mom_ShinkanCountToday
	 */
	public void setMom_ShinkanCountToday(Float mom_ShinkanCountToday) {
		this.mom_ShinkanCountToday = mom_ShinkanCountToday;
	}

	/**
	 * @return mom_CumulativeShinkanCount
	 */
	public Float getMom_CumulativeShinkanCount() {
		return mom_CumulativeShinkanCount;
	}

	/**
	 * @param mom_CumulativeShinkanCount 設定する mom_CumulativeShinkanCount
	 */
	public void setMom_CumulativeShinkanCount(Float mom_CumulativeShinkanCount) {
		this.mom_CumulativeShinkanCount = mom_CumulativeShinkanCount;
	}

	/**
	 * @return mom_AverageShinkanCount
	 */
	public Float getMom_AverageShinkanCount() {
		return mom_AverageShinkanCount;
	}

	/**
	 * @param mom_AverageShinkanCount 設定する mom_AverageShinkanCount
	 */
	public void setMom_AverageShinkanCount(Float mom_AverageShinkanCount) {
		this.mom_AverageShinkanCount = mom_AverageShinkanCount;
	}

	/**
	 * @return mom_SaishinCountToday
	 */
	public Float getMom_SaishinCountToday() {
		return mom_SaishinCountToday;
	}

	/**
	 * @param mom_SaishinCountToday 設定する mom_SaishinCountToday
	 */
	public void setMom_SaishinCountToday(Float mom_SaishinCountToday) {
		this.mom_SaishinCountToday = mom_SaishinCountToday;
	}

	/**
	 * @return mom_CumulativeSaishinCount
	 */
	public Float getMom_CumulativeSaishinCount() {
		return mom_CumulativeSaishinCount;
	}

	/**
	 * @param mom_CumulativeSaishinCount 設定する mom_CumulativeSaishinCount
	 */
	public void setMom_CumulativeSaishinCount(Float mom_CumulativeSaishinCount) {
		this.mom_CumulativeSaishinCount = mom_CumulativeSaishinCount;
	}

	/**
	 * @return mom_AverageSaishinCount
	 */
	public Float getMom_AverageSaishinCount() {
		return mom_AverageSaishinCount;
	}

	/**
	 * @param mom_AverageSaishinCount 設定する mom_AverageSaishinCount
	 */
	public void setMom_AverageSaishinCount(Float mom_AverageSaishinCount) {
		this.mom_AverageSaishinCount = mom_AverageSaishinCount;
	}

	/**
	 * @return mom_SairaiCountToday
	 */
	public Float getMom_SairaiCountToday() {
		return mom_SairaiCountToday;
	}

	/**
	 * @param mom_SairaiCountToday 設定する mom_SairaiCountToday
	 */
	public void setMom_SairaiCountToday(Float mom_SairaiCountToday) {
		this.mom_SairaiCountToday = mom_SairaiCountToday;
	}

	/**
	 * @return mom_CumulativeSairaiCount
	 */
	public Float getMom_CumulativeSairaiCount() {
		return mom_CumulativeSairaiCount;
	}

	/**
	 * @param mom_CumulativeSairaiCount 設定する mom_CumulativeSairaiCount
	 */
	public void setMom_CumulativeSairaiCount(Float mom_CumulativeSairaiCount) {
		this.mom_CumulativeSairaiCount = mom_CumulativeSairaiCount;
	}

	/**
	 * @return mom_AverageSairaiCount
	 */
	public Float getMom_AverageSairaiCount() {
		return mom_AverageSairaiCount;
	}

	/**
	 * @param mom_AverageSairaiCount 設定する mom_AverageSairaiCount
	 */
	public void setMom_AverageSairaiCount(Float mom_AverageSairaiCount) {
		this.mom_AverageSairaiCount = mom_AverageSairaiCount;
	}

	/**
	 * @return mom_ShinkyuCountToday
	 */
	public Float getMom_ShinkyuCountToday() {
		return mom_ShinkyuCountToday;
	}

	/**
	 * @param mom_ShinkyuCountToday 設定する mom_ShinkyuCountToday
	 */
	public void setMom_ShinkyuCountToday(Float mom_ShinkyuCountToday) {
		this.mom_ShinkyuCountToday = mom_ShinkyuCountToday;
	}

	/**
	 * @return mom_CumulativeShinkyuCount
	 */
	public Float getMom_CumulativeShinkyuCount() {
		return mom_CumulativeShinkyuCount;
	}

	/**
	 * @param mom_CumulativeShinkyuCount 設定する mom_CumulativeShinkyuCount
	 */
	public void setMom_CumulativeShinkyuCount(Float mom_CumulativeShinkyuCount) {
		this.mom_CumulativeShinkyuCount = mom_CumulativeShinkyuCount;
	}

	/**
	 * @return mom_AverageShinkyuCount
	 */
	public Float getMom_AverageShinkyuCount() {
		return mom_AverageShinkyuCount;
	}

	/**
	 * @param mom_AverageShinkyuCount 設定する mom_AverageShinkyuCount
	 */
	public void setMom_AverageShinkyuCount(Float mom_AverageShinkyuCount) {
		this.mom_AverageShinkyuCount = mom_AverageShinkyuCount;
	}

	/**
	 * @return mom_SecondRecurringRate
	 */
	public Float getMom_SecondRecurringRate() {
		return mom_SecondRecurringRate;
	}

	/**
	 * @param mom_SecondRecurringRate 設定する mem_SecondRecurringRate
	 */
	public void setMom_SecondRecurringRate(Float mom_SecondRecurringRate) {
		this.mom_SecondRecurringRate = mom_SecondRecurringRate;
	}

	/**
	 * @return mom_FifthRecurringRate
	 */
	public Float getMom_FifthRecurringRate() {
		return mom_FifthRecurringRate;
	}

	/**
	 * @param mom_FifthRecurringRate 設定する mom_FifthRecurringRate
	 */
	public void setMom_FifthRecurringRate(Float mom_FifthRecurringRate) {
		this.mom_FifthRecurringRate = mom_FifthRecurringRate;
	}

	/**
	 * @return mom_FreePassCount
	 */
	public Float getMom_FreePassCount() {
		return mom_FreePassCount;
	}

	/**
	 * @param mom_FreePassCount 設定する mom_FreePassCount
	 */
	public void setMom_FreePassCount(Float mom_FreePassCount) {
		this.mom_FreePassCount = mom_FreePassCount;
	}

	/**
	 * @return mom_AverageVisitCount
	 */
	public Float getMom_AverageVisitCount() {
		return mom_AverageVisitCount;
	}

	/**
	 * @param mom_AverageVisitCount 設定する mom_AverageVisitCount
	 */
	public void setMom_AverageVisitCount(Float mom_AverageVisitCount) {
		this.mom_AverageVisitCount = mom_AverageVisitCount;
	}

	/**
	 * @return mom_TrafficPatientCount
	 */
	public Float getMom_TrafficPatientCount() {
		return mom_TrafficPatientCount;
	}

	/**
	 * @param mom_TrafficPatientCount 設定する mom_TrafficPatientCount
	 */
	public void setMom_TrafficPatientCount(Float mom_TrafficPatientCount) {
		this.mom_TrafficPatientCount = mom_TrafficPatientCount;
	}

	/**
	 * @return mom_AverageTrafficPatientVisitCount
	 */
	public Float getMom_AverageTrafficPatientVisitCount() {
		return mom_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param mom_AverageTrafficPatientVisitCount 設定する mom_AverageTrafficPatientVisitCount
	 */
	public void setMom_AverageTrafficPatientVisitCount(Float mom_AverageTrafficPatientVisitCount) {
		this.mom_AverageTrafficPatientVisitCount = mom_AverageTrafficPatientVisitCount;
	}


	//前年同月

	/**
	 * @param yearAgoMonth_OperatingDays
	 */
	public Long getYearAgoMonth_OperatingDays() {
		return this.yearAgoMonth_OperatingDays;
	}

	/**
	 * @param yearAgoMonth_OperatingDays セットする yearAgoMonth_OperatingDays
	 */
	public void setYearAgoMonth_OperatingDays(Long yearAgoMonth_OperatingDays) {
		this.yearAgoMonth_OperatingDays = yearAgoMonth_OperatingDays;
	}

	/**
	 * @return yearAgoMonth_SalesTarget
	 */
	public Long getYearAgoMonth_SalesTarget() {
		return yearAgoMonth_SalesTarget;
	}

	/**
	 * @param yearAgoMonth_SalesTarget 設定する yearAgoMonth_SalesTarget
	 */
	public void setYearAgoMonth_SalesTarget(Long yearAgoMonth_SalesTarget) {
		this.yearAgoMonth_SalesTarget = yearAgoMonth_SalesTarget;
	}

	/**
	 * @return yearAgoMonth_PromptSalesReport
	 */
	public Long getYearAgoMonth_PromptSalesReport() {
		return yearAgoMonth_PromptSalesReport;
	}

	/**
	 * @param yearAgoMonth_PromptSalesReport 設定する yearAgoMonth_PromptSalesReport
	 */
	public void setYearAgoMonth_PromptSalesReport(Long yearAgoMonth_PromptSalesReport) {
		this.yearAgoMonth_PromptSalesReport = yearAgoMonth_PromptSalesReport;
	}

	/**
	 * @return yearAgoMonth_SalesTargetDiff
	 */
	public Long getYearAgoMonth_SalesTargetDiff() {
		return yearAgoMonth_SalesTargetDiff;
	}

	/**
	 * @param yearAgoMonth_SalesTargetDiff 設定する yearAgoMonth_SalesTargetDiff
	 */
	public void setYearAgoMonth_SalesTargetDiff(Long yearAgoMonth_SalesTargetDiff) {
		this.yearAgoMonth_SalesTargetDiff = yearAgoMonth_SalesTargetDiff;
	}

	/**
	 * @return yearAgoMonth_TargetGrowthRate
	 */
	public Float getYearAgoMonth_TargetGrowthRate() {
		return yearAgoMonth_TargetGrowthRate;
	}

	/**
	 * @param yearAgoMonth_TargetGrowthRate 設定する yearAgoMonth_TargetGrowthRate
	 */
	public void setYearAgoMonth_TargetGrowthRate(Float yearAgoMonth_TargetGrowthRate) {
		this.yearAgoMonth_TargetGrowthRate = yearAgoMonth_TargetGrowthRate;
	}

	/**
	 * @return yearAgoMonth_SalesProceedsToday
	 */
	public Long getYearAgoMonth_SalesProceedsToday() {
		return yearAgoMonth_SalesProceedsToday;
	}

	/**
	 * @param yearAgoMonth_SalesProceedsToday 設定する yearAgoMonth_SalesProceedsToday
	 */
	public void setYearAgoMonth_SalesProceedsToday(Long yearAgoMonth_SalesProceedsToday) {
		this.yearAgoMonth_SalesProceedsToday = yearAgoMonth_SalesProceedsToday;
	}

	/**
	 * @return yearAgoMonth_CumulativeSalesProceeds
	 */
	public Long getYearAgoMonth_CumulativeSalesProceeds() {
		return yearAgoMonth_CumulativeSalesProceeds;
	}

	/**
	 * @param yearAgoMonth_CumulativeSalesProceeds 設定する yearAgoMonth_CumulativeSalesProceeds
	 */
	public void setYearAgoMonth_CumulativeSalesProceeds(Long yearAgoMonth_CumulativeSalesProceeds) {
		this.yearAgoMonth_CumulativeSalesProceeds = yearAgoMonth_CumulativeSalesProceeds;
	}

	/**
	 * @return yearAgoMonth_AverageSalesProceeds
	 */
	public Long getYearAgoMonth_AverageSalesProceeds() {
		return yearAgoMonth_AverageSalesProceeds;
	}

	/**
	 * @param yearAgoMonth_AverageSalesProceeds 設定する yearAgoMonth_AverageSalesProceeds
	 */
	public void setYearAgoMonth_AverageSalesProceeds(Long yearAgoMonth_AverageSalesProceeds) {
		this.yearAgoMonth_AverageSalesProceeds = yearAgoMonth_AverageSalesProceeds;
	}

	/**
	 * @return yearAgoMonth_VisitorsCountToday
	 */
	public Long getYearAgoMonth_VisitorsCountToday() {
		return yearAgoMonth_VisitorsCountToday;
	}

	/**
	 * @param yearAgoMonth_VisitorsCountToday 設定する yearAgoMonth_VisitorsCountToday
	 */
	public void setYearAgoMonth_VisitorsCountToday(Long yearAgoMonth_VisitorsCountToday) {
		this.yearAgoMonth_VisitorsCountToday = yearAgoMonth_VisitorsCountToday;
	}

	/**
	 * @return yearAgoMonth_CumulativeVisitorsCount
	 */
	public Long getYearAgoMonth_CumulativeVisitorsCount() {
		return yearAgoMonth_CumulativeVisitorsCount;
	}

	/**
	 * @param yearAgoMonth_CumulativeVisitorsCount 設定する yearAgoMonth_CumulativeVisitorsCount
	 */
	public void setYearAgoMonth_CumulativeVisitorsCount(Long yearAgoMonth_CumulativeVisitorsCount) {
		this.yearAgoMonth_CumulativeVisitorsCount = yearAgoMonth_CumulativeVisitorsCount;
	}

	/**
	 * @return yearAgoMonth_AverageVisitorsCount
	 */
	public Float getYearAgoMonth_AverageVisitorsCount() {
		return yearAgoMonth_AverageVisitorsCount;
	}

	/**
	 * @param yearAgoMonth_AverageVisitorsCount 設定する yearAgoMonth_AverageVisitorsCount
	 */
	public void setYearAgoMonth_AverageVisitorsCount(Float yearAgoMonth_AverageVisitorsCount) {
		this.yearAgoMonth_AverageVisitorsCount = yearAgoMonth_AverageVisitorsCount;
	}

	/**
	 * @return yearAgoMonth_ShinkanCountToday
	 */
	public Long getYearAgoMonth_ShinkanCountToday() {
		return yearAgoMonth_ShinkanCountToday;
	}

	/**
	 * @param yearAgoMonth_ShinkanCountToday 設定する yearAgoMonth_ShinkanCountToday
	 */
	public void setYearAgoMonth_ShinkanCountToday(Long yearAgoMonth_ShinkanCountToday) {
		this.yearAgoMonth_ShinkanCountToday = yearAgoMonth_ShinkanCountToday;
	}

	/**
	 * @return yearAgoMonth_CumulativeShinkanCount
	 */
	public Long getYearAgoMonth_CumulativeShinkanCount() {
		return yearAgoMonth_CumulativeShinkanCount;
	}

	/**
	 * @param yearAgoMonth_CumulativeShinkanCount 設定する yearAgoMonth_CumulativeShinkanCount
	 */
	public void setYearAgoMonth_CumulativeShinkanCount(Long yearAgoMonth_CumulativeShinkanCount) {
		this.yearAgoMonth_CumulativeShinkanCount = yearAgoMonth_CumulativeShinkanCount;
	}

	/**
	 * @return yearAgoMonth_AverageShinkanCount
	 */
	public Float getYearAgoMonth_AverageShinkanCount() {
		return yearAgoMonth_AverageShinkanCount;
	}

	/**
	 * @param yearAgoMonth_AverageShinkanCount 設定する yearAgoMonth_AverageShinkanCount
	 */
	public void setYearAgoMonth_AverageShinkanCount(Float yearAgoMonth_AverageShinkanCount) {
		this.yearAgoMonth_AverageShinkanCount = yearAgoMonth_AverageShinkanCount;
	}

	/**
	 * @return yearAgoMonth_SaishinCountToday
	 */
	public Long getYearAgoMonth_SaishinCountToday() {
		return yearAgoMonth_SaishinCountToday;
	}

	/**
	 * @param yearAgoMonth_SaishinCountToday 設定する yearAgoMonth_SaishinCountToday
	 */
	public void setYearAgoMonth_SaishinCountToday(Long yearAgoMonth_SaishinCountToday) {
		this.lastMonth_SaishinCountToday = yearAgoMonth_SaishinCountToday;
	}

	/**
	 * @return yearAgoMonth_CumulativeSaishinCount
	 */
	public Long getYearAgoMonth_CumulativeSaishinCount() {
		return yearAgoMonth_CumulativeSaishinCount;
	}

	/**
	 * @param yearAgoMonth_CumulativeSaishinCount 設定する yearAgoMonth_CumulativeSaishinCount
	 */
	public void setYearAgoMonth_CumulativeSaishinCount(Long yearAgoMonth_CumulativeSaishinCount) {
		this.yearAgoMonth_CumulativeSaishinCount = yearAgoMonth_CumulativeSaishinCount;
	}

	/**
	 * @return yearAgoMonth_AverageSaishinCount
	 */
	public Float getYearAgoMonth_AverageSaishinCount() {
		return yearAgoMonth_AverageSaishinCount;
	}

	/**
	 * @param yearAgoMonth_AverageSaishinCount 設定する yearAgoMonth_AverageSaishinCount
	 */
	public void setYearAgoMonth_AverageSaishinCount(Float yearAgoMonth_AverageSaishinCount) {
		this.yearAgoMonth_AverageSaishinCount = yearAgoMonth_AverageSaishinCount;
	}

	/**
	 * @return yearAgoMonth_SairaiCountToday
	 */
	public Long getYearAgoMonth_SairaiCountToday() {
		return yearAgoMonth_SairaiCountToday;
	}

	/**
	 * @param yearAgoMonth_SairaiCountToday 設定する yearAgoMonth_SairaiCountToday
	 */
	public void setYearAgoMonth_SairaiCountToday(Long yearAgoMonth_SairaiCountToday) {
		this.yearAgoMonth_SairaiCountToday = yearAgoMonth_SairaiCountToday;
	}

	/**
	 * @return yearAgoMonth_CumulativeSairaiCount
	 */
	public Long getYearAgoMonth_CumulativeSairaiCount() {
		return yearAgoMonth_CumulativeSairaiCount;
	}

	/**
	 * @param yearAgoMonth_CumulativeSairaiCount 設定する yearAgoMonth_CumulativeSairaiCount
	 */
	public void setYearAgoMonth_CumulativeSairaiCount(Long yearAgoMonth_CumulativeSairaiCount) {
		this.yearAgoMonth_CumulativeSairaiCount = yearAgoMonth_CumulativeSairaiCount;
	}

	/**
	 * @return yearAgoMonth_AverageSairaiCount
	 */
	public Float getYearAgoMonth_AverageSairaiCount() {
		return yearAgoMonth_AverageSairaiCount;
	}

	/**
	 * @param yearAgoMonth_AverageSairaiCount 設定する yearAgoMonth_AverageSairaiCount
	 */
	public void setYearAgoMonth_AverageSairaiCount(Float yearAgoMonth_AverageSairaiCount) {
		this.yearAgoMonth_AverageSairaiCount = yearAgoMonth_AverageSairaiCount;
	}

	/**
	 * @return yearAgoMonth_ShinkyuCountToday
	 */
	public Long getYearAgoMonth_ShinkyuCountToday() {
		return yearAgoMonth_ShinkyuCountToday;
	}

	/**
	 * @param yearAgoMonth_ShinkyuCountToday 設定する yearAgoMonth_ShinkyuCountToday
	 */
	public void setYearAgoMonth_ShinkyuCountToday(Long yearAgoMonth_ShinkyuCountToday) {
		this.yearAgoMonth_ShinkyuCountToday = yearAgoMonth_ShinkyuCountToday;
	}

	/**
	 * @return yearAgoMonth_CumulativeShinkyuCount
	 */
	public Long getYearAgoMonth_CumulativeShinkyuCount() {
		return yearAgoMonth_CumulativeShinkyuCount;
	}

	/**
	 * @param yearAgoMonth_CumulativeShinkyuCount 設定する yearAgoMonth_CumulativeShinkyuCount
	 */
	public void setYearAgoMonth_CumulativeShinkyuCount(Long yearAgoMonth_CumulativeShinkyuCount) {
		this.yearAgoMonth_CumulativeShinkyuCount = yearAgoMonth_CumulativeShinkyuCount;
	}

	/**
	 * @return yearAgoMonth_AverageShinkyuCount
	 */
	public Float getYearAgoMonth_AverageShinkyuCount() {
		return yearAgoMonth_AverageShinkyuCount;
	}

	/**
	 * @param yearAgoMonth_AverageShinkyuCount 設定する yearAgoMonth_AverageShinkyuCount
	 */
	public void setYearAgoMonth_AverageShinkyuCount(Float yearAgoMonth_AverageShinkyuCount) {
		this.yearAgoMonth_AverageShinkyuCount = yearAgoMonth_AverageShinkyuCount;
	}

	/**
	 * @return yearAgoMonth_SecondRecurringRate
	 */
	public Float getYearAgoMonth_SecondRecurringRate() {
		return yearAgoMonth_SecondRecurringRate;
	}

	/**
	 * @param yearAgoMonth_SecondRecurringRate 設定する yearAgoMonth_SecondRecurringRate
	 */
	public void setYearAgoMonth_SecondRecurringRate(Float yearAgoMonth_SecondRecurringRate) {
		this.yearAgoMonth_SecondRecurringRate = yearAgoMonth_SecondRecurringRate;
	}

	/**
	 * @return yearAgoMonth_FifthRecurringRate
	 */
	public Float getYearAgoMonth_FifthRecurringRate() {
		return yearAgoMonth_FifthRecurringRate;
	}

	/**
	 * @param yearAgoMonth_FifthRecurringRate 設定する yearAgoMonth_FifthRecurringRate
	 */
	public void setYearAgoMonth_FifthRecurringRate(Float yearAgoMonth_FifthRecurringRate) {
		this.yearAgoMonth_FifthRecurringRate = yearAgoMonth_FifthRecurringRate;
	}

	/**
	 * @return yearAgoMonth_FreePassCount
	 */
	public Long getYearAgoMonth_FreePassCount() {
		return yearAgoMonth_FreePassCount;
	}

	/**
	 * @param yearAgoMonth_FreePassCount 設定する yearAgoMonth_FreePassCount
	 */
	public void setYearAgoMonth_FreePassCount(Long yearAgoMonth_FreePassCount) {
		this.yearAgoMonth_FreePassCount = yearAgoMonth_FreePassCount;
	}

	/**
	 * @return yearAgoMonth_AverageVisitCount
	 */
	public Float getYearAgoMonth_AverageVisitCount() {
		return yearAgoMonth_AverageVisitCount;
	}

	/**
	 * @param yearAgoMonth_AverageVisitCount 設定する yearAgoMonth_AverageVisitCount
	 */
	public void setYearAgoMonth_AverageVisitCount(Float yearAgoMonth_AverageVisitCount) {
		this.yearAgoMonth_AverageVisitCount = yearAgoMonth_AverageVisitCount;
	}

	/**
	 * @return yearAgoMonth_TrafficPatientCount
	 */
	public Long getYearAgoMonth_TrafficPatientCount() {
		return yearAgoMonth_TrafficPatientCount;
	}

	/**
	 * @param yearAgoMonth_TrafficPatientCount 設定する yearAgoMonth_TrafficPatientCount
	 */
	public void setYearAgoMonth_TrafficPatientCount(Long yearAgoMonth_TrafficPatientCount) {
		this.yearAgoMonth_TrafficPatientCount = yearAgoMonth_TrafficPatientCount;
	}

	/**
	 * @return yearAgoMonth_AverageTrafficPatientVisitCount
	 */
	public Float getYearAgoMonth_AverageTrafficPatientVisitCount() {
		return yearAgoMonth_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param yearAgoMonth_AverageTrafficPatientVisitCount 設定する yearAgoMonth_AverageTrafficPatientVisitCount
	 */
	public void setYearAgoMonth_AverageTrafficPatientVisitCount(Float yearAgoMonth_AverageTrafficPatientVisitCount) {
		this.yearAgoMonth_AverageTrafficPatientVisitCount = yearAgoMonth_AverageTrafficPatientVisitCount;
	}


	//前年同月比

	/**
	 * @return yem_SalesTarget
	 */
	public Float getYem_SalesTarget() {
		return yem_SalesTarget;
	}

	/**
	 * @param yem_SalesTarget 設定する yem_SalesTarget
	 */
	public void setYem_SalesTarget(Float yem_SalesTarget) {
		this.yem_SalesTarget = yem_SalesTarget;
	}

	/**
	 * @return yem_PromptSalesReport
	 */
	public Float getYem_PromptSalesReport() {
		return yem_PromptSalesReport;
	}

	/**
	 * @param yem_PromptSalesReport 設定する yem_PromptSalesReport
	 */
	public void setYem_PromptSalesReport(Float yem_PromptSalesReport) {
		this.yem_PromptSalesReport = yem_PromptSalesReport;
	}

	/**
	 * @return yem_SalesTargetDiff
	 */
	public Float getYem_SalesTargetDiff() {
		return yem_SalesTargetDiff;
	}

	/**
	 * @param yem_SalesTargetDiff 設定する yem_SalesTargetDiff
	 */
	public void setYem_SalesTargetDiff(Float yem_SalesTargetDiff) {
		this.yem_SalesTargetDiff = yem_SalesTargetDiff;
	}

	/**
	 * @return yem_TargetGrowthRate
	 */
	public Float getYem_TargetGrowthRate() {
		return yem_TargetGrowthRate;
	}

	/**
	 * @param yem_TargetGrowthRate 設定する yem_TargetGrowthRate
	 */
	public void setYem_TargetGrowthRate(Float yem_TargetGrowthRate) {
		this.yem_TargetGrowthRate = yem_TargetGrowthRate;
	}

	/**
	 * @return yem_SalesProceedsToday
	 */
	public Float getYem_SalesProceedsToday() {
		return yem_SalesProceedsToday;
	}

	/**
	 * @param yem_SalesProceedsToday 設定する yem_SalesProceedsToday
	 */
	public void setYem_SalesProceedsToday(Float yem_SalesProceedsToday) {
		this.yem_SalesProceedsToday = yem_SalesProceedsToday;
	}

	/**
	 * @return yem_CumulativeSalesProceeds
	 */
	public Float getYem_CumulativeSalesProceeds() {
		return yem_CumulativeSalesProceeds;
	}

	/**
	 * @param yem_CumulativeSalesProceeds 設定する yem_CumulativeSalesProceeds
	 */
	public void setYem_CumulativeSalesProceeds(Float yem_CumulativeSalesProceeds) {
		this.yem_CumulativeSalesProceeds = yem_CumulativeSalesProceeds;
	}

	/**
	 * @return yem_AverageSalesProceeds
	 */
	public Float getYem_AverageSalesProceeds() {
		return yem_AverageSalesProceeds;
	}

	/**
	 * @param yem_AverageSalesProceeds 設定する yem_AverageSalesProceeds
	 */
	public void setYem_AverageSalesProceeds(Float yem_AverageSalesProceeds) {
		this.yem_AverageSalesProceeds = yem_AverageSalesProceeds;
	}

	/**
	 * @return yem_VisitorsCountToday
	 */
	public Float getYem_VisitorsCountToday() {
		return yem_VisitorsCountToday;
	}

	/**
	 * @param yem_VisitorsCountToday 設定する yem_VisitorsCountToday
	 */
	public void setYem_isitorsCountToday(Float yem_VisitorsCountToday) {
		this.yem_VisitorsCountToday = yem_VisitorsCountToday;
	}

	/**
	 * @return yem_CumulativeVisitorsCount
	 */
	public Float getYem_CumulativeVisitorsCount() {
		return yem_CumulativeVisitorsCount;
	}

	/**
	 * @param yem_CumulativeVisitorsCount 設定する yem_CumulativeVisitorsCount
	 */
	public void setYem_CumulativeVisitorsCount(Float yem_CumulativeVisitorsCount) {
		this.yem_CumulativeVisitorsCount = yem_CumulativeVisitorsCount;
	}

	/**
	 * @return yem_AverageVisitorsCount
	 */
	public Float getYem_AverageVisitorsCount() {
		return yem_AverageVisitorsCount;
	}

	/**
	 * @param yem_AverageVisitorsCount 設定する yem_AverageVisitorsCount
	 */
	public void setYem_AverageVisitorsCount(Float yem_AverageVisitorsCount) {
		this.yem_AverageVisitorsCount = yem_AverageVisitorsCount;
	}

	/**
	 * @return yem_ShinkanCountToday
	 */
	public Float getYem_ShinkanCountToday() {
		return yem_ShinkanCountToday;
	}

	/**
	 * @param yem_ShinkanCountToday 設定する yem_ShinkanCountToday
	 */
	public void setYem_ShinkanCountToday(Float yem_ShinkanCountToday) {
		this.yem_ShinkanCountToday = yem_ShinkanCountToday;
	}

	/**
	 * @return yem_CumulativeShinkanCount
	 */
	public Float getYem_CumulativeShinkanCount() {
		return yem_CumulativeShinkanCount;
	}

	/**
	 * @param yem_CumulativeShinkanCount 設定する yem_CumulativeShinkanCount
	 */
	public void setYem_CumulativeShinkanCount(Float yem_CumulativeShinkanCount) {
		this.yem_CumulativeShinkanCount = yem_CumulativeShinkanCount;
	}

	/**
	 * @return yem_AverageShinkanCount
	 */
	public Float getYem_AverageShinkanCount() {
		return yem_AverageShinkanCount;
	}

	/**
	 * @param yem_AverageShinkanCount 設定する yem_AverageShinkanCount
	 */
	public void setYem_AverageShinkanCount(Float yem_AverageShinkanCount) {
		this.yem_AverageShinkanCount = yem_AverageShinkanCount;
	}

	/**
	 * @return yem_SaishinCountToday
	 */
	public Float getYem_SaishinCountToday() {
		return yem_SaishinCountToday;
	}

	/**
	 * @param yem_SaishinCountToday 設定する yem_SaishinCountToday
	 */
	public void setYem_SaishinCountToday(Float yem_SaishinCountToday) {
		this.yem_SaishinCountToday = yem_SaishinCountToday;
	}

	/**
	 * @return yem_CumulativeSaishinCount
	 */
	public Float getYem_CumulativeSaishinCount() {
		return yem_CumulativeSaishinCount;
	}

	/**
	 * @param yem_CumulativeSaishinCount 設定する yem_CumulativeSaishinCount
	 */
	public void setYem_CumulativeSaishinCount(Float yem_CumulativeSaishinCount) {
		this.yem_CumulativeSaishinCount = yem_CumulativeSaishinCount;
	}

	/**
	 * @return yem_AverageSaishinCount
	 */
	public Float getYem_AverageSaishinCount() {
		return yem_AverageSaishinCount;
	}

	/**
	 * @param yem_AverageSaishinCount 設定する yem_AverageSaishinCount
	 */
	public void setYem_AverageSaishinCount(Float yem_AverageSaishinCount) {
		this.yem_AverageSaishinCount = yem_AverageSaishinCount;
	}

	/**
	 * @return yem_SairaiCountToday
	 */
	public Float getYem_SairaiCountToday() {
		return yem_SairaiCountToday;
	}

	/**
	 * @param yem_SairaiCountToday 設定する yem_SairaiCountToday
	 */
	public void setYem_SairaiCountToday(Float yem_SairaiCountToday) {
		this.yem_SairaiCountToday = yem_SairaiCountToday;
	}

	/**
	 * @return yem_CumulativeSairaiCount
	 */
	public Float getYem_CumulativeSairaiCount() {
		return yem_CumulativeSairaiCount;
	}

	/**
	 * @param yem_CumulativeSairaiCount 設定する yem_CumulativeSairaiCount
	 */
	public void setYem_CumulativeSairaiCount(Float yem_CumulativeSairaiCount) {
		this.yem_CumulativeSairaiCount = yem_CumulativeSairaiCount;
	}

	/**
	 * @return yem_AverageSairaiCount
	 */
	public Float getYem_AverageSairaiCount() {
		return yem_AverageSairaiCount;
	}

	/**
	 * @param yem_AverageSairaiCount 設定する yem_AverageSairaiCount
	 */
	public void setYem_AverageSairaiCount(Float yem_AverageSairaiCount) {
		this.yem_AverageSairaiCount = yem_AverageSairaiCount;
	}

	/**
	 * @return yem_ShinkyuCountToday
	 */
	public Float getYem_ShinkyuCountToday() {
		return yem_ShinkyuCountToday;
	}

	/**
	 * @param yem_ShinkyuCountToday 設定する yem_ShinkyuCountToday
	 */
	public void setYem_ShinkyuCountToday(Float yem_ShinkyuCountToday) {
		this.yem_ShinkyuCountToday = yem_ShinkyuCountToday;
	}

	/**
	 * @return yem_CumulativeShinkyuCount
	 */
	public Float getYem_CumulativeShinkyuCount() {
		return yem_CumulativeShinkyuCount;
	}

	/**
	 * @param yem_CumulativeShinkyuCount 設定する yem_CumulativeShinkyuCount
	 */
	public void setYem_CumulativeShinkyuCount(Float yem_CumulativeShinkyuCount) {
		this.yem_CumulativeShinkyuCount = yem_CumulativeShinkyuCount;
	}

	/**
	 * @return yem_AverageShinkyuCount
	 */
	public Float getYem_AverageShinkyuCount() {
		return yem_AverageShinkyuCount;
	}

	/**
	 * @param yem_AverageShinkyuCount 設定する yem_AverageShinkyuCount
	 */
	public void setYem_AverageShinkyuCount(Float yem_AverageShinkyuCount) {
		this.yem_AverageShinkyuCount = yem_AverageShinkyuCount;
	}

	/**
	 * @return yem_SecondRecurringRate
	 */
	public Float getYem_SecondRecurringRate() {
		return yem_SecondRecurringRate;
	}

	/**
	 * @param yem_SecondRecurringRate 設定する yem_SecondRecurringRate
	 */
	public void setYem_SecondRecurringRate(Float yem_SecondRecurringRate) {
		this.yem_SecondRecurringRate = yem_SecondRecurringRate;
	}

	/**
	 * @return yem_FifthRecurringRate
	 */
	public Float getYem_FifthRecurringRate() {
		return yem_FifthRecurringRate;
	}

	/**
	 * @param yem_FifthRecurringRate 設定する yem_FifthRecurringRate
	 */
	public void setYem_FifthRecurringRate(Float yem_FifthRecurringRate) {
		this.yem_FifthRecurringRate = yem_FifthRecurringRate;
	}

	/**
	 * @return yem_FreePassCount
	 */
	public Float getYem_FreePassCount() {
		return yem_FreePassCount;
	}

	/**
	 * @param yem_FreePassCount 設定する yem_FreePassCount
	 */
	public void setYem_FreePassCount(Float yem_FreePassCount) {
		this.yem_FreePassCount = yem_FreePassCount;
	}

	/**
	 * @return yem_AverageVisitCount
	 */
	public Float getYem_AverageVisitCount() {
		return yem_AverageVisitCount;
	}

	/**
	 * @param yem_AverageVisitCount 設定する yem_AverageVisitCount
	 */
	public void setYem_AverageVisitCount(Float yem_AverageVisitCount) {
		this.yem_AverageVisitCount = yem_AverageVisitCount;
	}

	/**
	 * @return yem_TrafficPatientCount
	 */
	public Float getYem_TrafficPatientCount() {
		return yem_TrafficPatientCount;
	}

	/**
	 * @param yem_TrafficPatientCount 設定する yem_TrafficPatientCount
	 */
	public void setYem_TrafficPatientCount(Float yem_TrafficPatientCount) {
		this.yem_TrafficPatientCount = yem_TrafficPatientCount;
	}

	/**
	 * @return yem_AverageTrafficPatientVisitCount
	 */
	public Float getYem_AverageTrafficPatientVisitCount() {
		return yem_AverageTrafficPatientVisitCount;
	}

	/**
	 * @param yem_AverageTrafficPatientVisitCount 設定する yem_AverageTrafficPatientVisitCount
	 */
	public void setYem_AverageTrafficPatientVisitCount(Float yem_AverageTrafficPatientVisitCount) {
		this.yem_AverageTrafficPatientVisitCount = yem_AverageTrafficPatientVisitCount;
	}



	/**
	 * @return uriageStartDate
	 */
	//public Timestamp getUriageStartDate() {
	//	return uriageStartDate;
	//}

	/**
	 * @param uriageStartDate セットする uriageStartDate
	 */
	//public void setUriageStartDate(Timestamp uriageStartDate) {
	//	this.uriageStartDate = uriageStartDate;
	//}

	/**
	 * @return uriageEndDate
	 */
	//public Timestamp getUriageEndDate() {
	//	return uriageEndDate;
	//}

	/**
	 * @param uriageEndDate セットする uriageEndDate
	 */
	//public void setUriageEndDate(Timestamp uriageEndDate) {
	//	this.uriageEndDate = uriageEndDate;
	//}





	/**
	 * @param thOfficeStartDate セットする thOfficeStartDate
	 */
	public void setThOfficeStartDate(Timestamp thOfficeStartDate) {
		this.thOfficeStartDate = thOfficeStartDate;
	}

	/**
	 * @return thOfficeStartDate
	 */
	public Timestamp getThOfficeStartDate() {
		return thOfficeStartDate;
	}

	/**
	 * @return thisMonth_RecurringAllCount
	 */
	public Float getThisMonth_RecurringAllCount() {
		return thisMonth_RecurringAllCount;
	}

	/**
	 * @param thisMonth_RecurringAllCount セットする thisMonth_RecurringAllCount
	 */
	public void setThisMonth_RecurringAllCount(Float thisMonth_RecurringAllCount) {
		this.thisMonth_RecurringAllCount = thisMonth_RecurringAllCount;
	}

	/**
	 * @return thisMonth_SecondRecurringCount
	 */
	public Float getThisMonth_SecondRecurringCount() {
		return thisMonth_SecondRecurringCount;
	}

	/**
	 * @param thisMonth_SecondRecurringCount セットする thisMonth_SecondRecurringCount
	 */
	public void setThisMonth_SecondRecurringCount(
			Float thisMonth_SecondRecurringCount) {
		this.thisMonth_SecondRecurringCount = thisMonth_SecondRecurringCount;
	}

	/**
	 * @return thisMonth_FifthRecurringCount
	 */
	public Float getThisMonth_FifthRecurringCount() {
		return thisMonth_FifthRecurringCount;
	}

	/**
	 * @param thisMonth_FifthRecurringCount セットする thisMonth_FifthRecurringCount
	 */
	public void setThisMonth_FifthRecurringCount(Float thisMonth_FifthRecurringCount) {
		this.thisMonth_FifthRecurringCount = thisMonth_FifthRecurringCount;
	}

	/**
	 * @return beforeLastWeek_RecurringAllCount
	 */
	public Float getBeforeLastWeek_RecurringAllCount() {
		return beforeLastWeek_RecurringAllCount;
	}

	/**
	 * @param beforeLastWeek_RecurringAllCount セットする beforeLastWeek_RecurringAllCount
	 */
	public void setBeforeLastWeek_RecurringAllCount(
			Float beforeLastWeek_RecurringAllCount) {
		this.beforeLastWeek_RecurringAllCount = beforeLastWeek_RecurringAllCount;
	}

	/**
	 * @return beforeLastWeek_SecondRecurringCount
	 */
	public Float getBeforeLastWeek_SecondRecurringCount() {
		return beforeLastWeek_SecondRecurringCount;
	}

	/**
	 * @param beforeLastWeek_SecondRecurringCount セットする beforeLastWeek_SecondRecurringCount
	 */
	public void setBeforeLastWeek_SecondRecurringCount(
			Float beforeLastWeek_SecondRecurringCount) {
		this.beforeLastWeek_SecondRecurringCount = beforeLastWeek_SecondRecurringCount;
	}

	/**
	 * @return beforeLastWeek_FifthRecurringCount
	 */
	public Float getBeforeLastWeek_FifthRecurringCount() {
		return beforeLastWeek_FifthRecurringCount;
	}

	/**
	 * @param beforeLastWeek_FifthRecurringCount セットする beforeLastWeek_FifthRecurringCount
	 */
	public void setBeforeLastWeek_FifthRecurringCount(
			Float beforeLastWeek_FifthRecurringCount) {
		this.beforeLastWeek_FifthRecurringCount = beforeLastWeek_FifthRecurringCount;
	}

	/**
	 * @return lastWeek_RecurringAllCount
	 */
	public Float getLastWeek_RecurringAllCount() {
		return lastWeek_RecurringAllCount;
	}

	/**
	 * @param lastWeek_RecurringAllCount セットする lastWeek_RecurringAllCount
	 */
	public void setLastWeek_RecurringAllCount(Float lastWeek_RecurringAllCount) {
		this.lastWeek_RecurringAllCount = lastWeek_RecurringAllCount;
	}

	/**
	 * @return lastWeek_SecondRecurringCount
	 */
	public Float getLastWeek_SecondRecurringCount() {
		return lastWeek_SecondRecurringCount;
	}

	/**
	 * @param lastWeek_SecondRecurringCount セットする lastWeek_SecondRecurringCount
	 */
	public void setLastWeek_SecondRecurringCount(Float lastWeek_SecondRecurringCount) {
		this.lastWeek_SecondRecurringCount = lastWeek_SecondRecurringCount;
	}

	/**
	 * @return lastWeek_FifthRecurringCount
	 */
	public Float getLastWeek_FifthRecurringCount() {
		return lastWeek_FifthRecurringCount;
	}

	/**
	 * @param lastWeek_FifthRecurringCount セットする lastWeek_FifthRecurringCount
	 */
	public void setLastWeek_FifthRecurringCount(Float lastWeek_FifthRecurringCount) {
		this.lastWeek_FifthRecurringCount = lastWeek_FifthRecurringCount;
	}

	/**
	 * @return lastMonth_RecurringAllCount
	 */
	public Float getLastMonth_RecurringAllCount() {
		return lastMonth_RecurringAllCount;
	}

	/**
	 * @param lastMonth_RecurringAllCount セットする lastMonth_RecurringAllCount
	 */
	public void setLastMonth_RecurringAllCount(Float lastMonth_RecurringAllCount) {
		this.lastMonth_RecurringAllCount = lastMonth_RecurringAllCount;
	}

	/**
	 * @return lastMonth_SecondRecurringCount
	 */
	public Float getLastMonth_SecondRecurringCount() {
		return lastMonth_SecondRecurringCount;
	}

	/**
	 * @param lastMonth_SecondRecurringCount セットする lastMonth_SecondRecurringCount
	 */
	public void setLastMonth_SecondRecurringCount(
			Float lastMonth_SecondRecurringCount) {
		this.lastMonth_SecondRecurringCount = lastMonth_SecondRecurringCount;
	}

	/**
	 * @return lastMonth_FifthRecurringCount
	 */
	public Float getLastMonth_FifthRecurringCount() {
		return lastMonth_FifthRecurringCount;
	}

	/**
	 * @param lastMonth_FifthRecurringCount セットする lastMonth_FifthRecurringCount
	 */
	public void setLastMonth_FifthRecurringCount(Float lastMonth_FifthRecurringCount) {
		this.lastMonth_FifthRecurringCount = lastMonth_FifthRecurringCount;
	}

	/**
	 * @return yearAgoMonth_RecurringAllCount
	 */
	public Float getYearAgoMonth_RecurringAllCount() {
		return yearAgoMonth_RecurringAllCount;
	}

	/**
	 * @param yearAgoMonth_RecurringAllCount セットする yearAgoMonth_RecurringAllCount
	 */
	public void setYearAgoMonth_RecurringAllCount(
			Float yearAgoMonth_RecurringAllCount) {
		this.yearAgoMonth_RecurringAllCount = yearAgoMonth_RecurringAllCount;
	}

	/**
	 * @return yearAgoMonth_SecondRecurringCount
	 */
	public Float getYearAgoMonth_SecondRecurringCount() {
		return yearAgoMonth_SecondRecurringCount;
	}

	/**
	 * @param yearAgoMonth_SecondRecurringCount セットする yearAgoMonth_SecondRecurringCount
	 */
	public void setYearAgoMonth_SecondRecurringCount(
			Float yearAgoMonth_SecondRecurringCount) {
		this.yearAgoMonth_SecondRecurringCount = yearAgoMonth_SecondRecurringCount;
	}

	/**
	 * @return yearAgoMonth_FifthRecurringCount
	 */
	public Float getYearAgoMonth_FifthRecurringCount() {
		return yearAgoMonth_FifthRecurringCount;
	}

	/**
	 * @param yearAgoMonth_FifthRecurringCount セットする yearAgoMonth_FifthRecurringCount
	 */
	public void setYearAgoMonth_FifthRecurringCount(
			Float yearAgoMonth_FifthRecurringCount) {
		this.yearAgoMonth_FifthRecurringCount = yearAgoMonth_FifthRecurringCount;
	}

	/**
	 * @return totalLineFlg
	 */
	public Boolean getTotalLineFlg() {
		return totalLineFlg;
	}

	/**
	 * @param yem_VisitorsCountToday セットする yem_VisitorsCountToday
	 */
	public void setYem_VisitorsCountToday(Float yem_VisitorsCountToday) {
		this.yem_VisitorsCountToday = yem_VisitorsCountToday;
	}

	/**
	 * @return thisMonth_FirstRecurringRate
	 */
	public Float getThisMonth_FirstRecurringRate() {
		return thisMonth_FirstRecurringRate;
	}

	/**
	 * @param thisMonth_FirstRecurringRate セットする thisMonth_FirstRecurringRate
	 */
	public void setThisMonth_FirstRecurringRate(Float thisMonth_FirstRecurringRate) {
		this.thisMonth_FirstRecurringRate = thisMonth_FirstRecurringRate;
	}

	/**
	 * @return beforeLastWeek_FirstRecurringRate
	 */
	public Float getBeforeLastWeek_FirstRecurringRate() {
		return beforeLastWeek_FirstRecurringRate;
	}

	/**
	 * @param beforeLastWeek_FirstRecurringRate セットする beforeLastWeek_FirstRecurringRate
	 */
	public void setBeforeLastWeek_FirstRecurringRate(
			Float beforeLastWeek_FirstRecurringRate) {
		this.beforeLastWeek_FirstRecurringRate = beforeLastWeek_FirstRecurringRate;
	}

	/**
	 * @return lastWeek_FirstRecurringRate
	 */
	public Float getLastWeek_FirstRecurringRate() {
		return lastWeek_FirstRecurringRate;
	}

	/**
	 * @param lastWeek_FirstRecurringRate セットする lastWeek_FirstRecurringRate
	 */
	public void setLastWeek_FirstRecurringRate(Float lastWeek_FirstRecurringRate) {
		this.lastWeek_FirstRecurringRate = lastWeek_FirstRecurringRate;
	}

	/**
	 * @return lastMonth_FirstRecurringRate
	 */
	public Float getLastMonth_FirstRecurringRate() {
		return lastMonth_FirstRecurringRate;
	}

	/**
	 * @param lastMonth_FirstRecurringRate セットする lastMonth_FirstRecurringRate
	 */
	public void setLastMonth_FirstRecurringRate(Float lastMonth_FirstRecurringRate) {
		this.lastMonth_FirstRecurringRate = lastMonth_FirstRecurringRate;
	}

	/**
	 * @return mom_FirstRecurringRate
	 */
	public Float getMom_FirstRecurringRate() {
		return mom_FirstRecurringRate;
	}

	/**
	 * @param mom_FirstRecurringRate セットする mom_FirstRecurringRate
	 */
	public void setMom_FirstRecurringRate(Float mom_FirstRecurringRate) {
		this.mom_FirstRecurringRate = mom_FirstRecurringRate;
	}

	/**
	 * @return yearAgoMonth_FirstRecurringRate
	 */
	public Float getYearAgoMonth_FirstRecurringRate() {
		return yearAgoMonth_FirstRecurringRate;
	}

	/**
	 * @param yearAgoMonth_FirstRecurringRate セットする yearAgoMonth_FirstRecurringRate
	 */
	public void setYearAgoMonth_FirstRecurringRate(
			Float yearAgoMonth_FirstRecurringRate) {
		this.yearAgoMonth_FirstRecurringRate = yearAgoMonth_FirstRecurringRate;
	}

	/**
	 * @return yem_FirstRecurringRate
	 */
	public Float getYem_FirstRecurringRate() {
		return yem_FirstRecurringRate;
	}

	/**
	 * @param yem_FirstRecurringRate セットする yem_FirstRecurringRate
	 */
	public void setYem_FirstRecurringRate(Float yem_FirstRecurringRate) {
		this.yem_FirstRecurringRate = yem_FirstRecurringRate;
	}

	/**
	 * @return thisMonth_OtameshiCount
	 */
	public Float getThisMonth_OtameshiCount() {
		return thisMonth_OtameshiCount;
	}

	/**
	 * @param thisMonth_OtameshiCount セットする thisMonth_OtameshiCount
	 */
	public void setThisMonth_OtameshiCount(Float thisMonth_OtameshiCount) {
		this.thisMonth_OtameshiCount = thisMonth_OtameshiCount;
	}

	/**
	 * @return thisMonth_OtameshiFirstRecurringCount
	 */
	public Float getThisMonth_OtameshiFirstRecurringCount() {
		return thisMonth_OtameshiFirstRecurringCount;
	}

	/**
	 * @param thisMonth_OtameshiFirstRecurringCount セットする thisMonth_OtameshiFirstRecurringCount
	 */
	public void setThisMonth_OtameshiFirstRecurringCount(
			Float thisMonth_OtameshiFirstRecurringCount) {
		this.thisMonth_OtameshiFirstRecurringCount = thisMonth_OtameshiFirstRecurringCount;
	}

	/**
	 * @return beforeLastWeek_OtameshiCount
	 */
	public Float getBeforeLastWeek_OtameshiCount() {
		return beforeLastWeek_OtameshiCount;
	}

	/**
	 * @param beforeLastWeek_OtameshiCount セットする beforeLastWeek_OtameshiCount
	 */
	public void setBeforeLastWeek_OtameshiCount(Float beforeLastWeek_OtameshiCount) {
		this.beforeLastWeek_OtameshiCount = beforeLastWeek_OtameshiCount;
	}

	/**
	 * @return beforeLastWeek_OtameshiFirstRecurringCount
	 */
	public Float getBeforeLastWeek_OtameshiFirstRecurringCount() {
		return beforeLastWeek_OtameshiFirstRecurringCount;
	}

	/**
	 * @param beforeLastWeek_OtameshiFirstRecurringCount セットする beforeLastWeek_OtameshiFirstRecurringCount
	 */
	public void setBeforeLastWeek_OtameshiFirstRecurringCount(
			Float beforeLastWeek_OtameshiFirstRecurringCount) {
		this.beforeLastWeek_OtameshiFirstRecurringCount = beforeLastWeek_OtameshiFirstRecurringCount;
	}

	/**
	 * @return lastWeek_OtameshiCount
	 */
	public Float getLastWeek_OtameshiCount() {
		return lastWeek_OtameshiCount;
	}

	/**
	 * @param lastWeek_OtameshiCount セットする lastWeek_OtameshiCount
	 */
	public void setLastWeek_OtameshiCount(Float lastWeek_OtameshiCount) {
		this.lastWeek_OtameshiCount = lastWeek_OtameshiCount;
	}

	/**
	 * @return lastWeek_OtameshiFirstRecurringCount
	 */
	public Float getLastWeek_OtameshiFirstRecurringCount() {
		return lastWeek_OtameshiFirstRecurringCount;
	}

	/**
	 * @param lastWeek_OtameshiFirstRecurringCount セットする lastWeek_OtameshiFirstRecurringCount
	 */
	public void setLastWeek_OtameshiFirstRecurringCount(
			Float lastWeek_OtameshiFirstRecurringCount) {
		this.lastWeek_OtameshiFirstRecurringCount = lastWeek_OtameshiFirstRecurringCount;
	}

	/**
	 * @return lastMonth_OtameshiCount
	 */
	public Float getLastMonth_OtameshiCount() {
		return lastMonth_OtameshiCount;
	}

	/**
	 * @param lastMonth_OtameshiCount セットする lastMonth_OtameshiCount
	 */
	public void setLastMonth_OtameshiCount(Float lastMonth_OtameshiCount) {
		this.lastMonth_OtameshiCount = lastMonth_OtameshiCount;
	}

	/**
	 * @return lastMonth_OtameshiFirstRecurringCount
	 */
	public Float getLastMonth_OtameshiFirstRecurringCount() {
		return lastMonth_OtameshiFirstRecurringCount;
	}

	/**
	 * @param lastMonth_OtameshiFirstRecurringCount セットする lastMonth_OtameshiFirstRecurringCount
	 */
	public void setLastMonth_OtameshiFirstRecurringCount(
			Float lastMonth_OtameshiFirstRecurringCount) {
		this.lastMonth_OtameshiFirstRecurringCount = lastMonth_OtameshiFirstRecurringCount;
	}

	/**
	 * @return yearAgoMonth_OtameshiCount
	 */
	public Float getYearAgoMonth_OtameshiCount() {
		return yearAgoMonth_OtameshiCount;
	}

	/**
	 * @param yearAgoMonth_OtameshiCount セットする yearAgoMonth_OtameshiCount
	 */
	public void setYearAgoMonth_OtameshiCount(Float yearAgoMonth_OtameshiCount) {
		this.yearAgoMonth_OtameshiCount = yearAgoMonth_OtameshiCount;
	}

	/**
	 * @return yearAgoMonth_OtameshiFirstRecurringCount
	 */
	public Float getYearAgoMonth_OtameshiFirstRecurringCount() {
		return yearAgoMonth_OtameshiFirstRecurringCount;
	}

	/**
	 * @param yearAgoMonth_OtameshiFirstRecurringCount セットする yearAgoMonth_OtameshiFirstRecurringCount
	 */
	public void setYearAgoMonth_OtameshiFirstRecurringCount(
			Float yearAgoMonth_OtameshiFirstRecurringCount) {
		this.yearAgoMonth_OtameshiFirstRecurringCount = yearAgoMonth_OtameshiFirstRecurringCount;
	}

	/**
	 * @return current_SalesTarget
	 */
	public Long getCurrent_SalesTarget() {
		return current_SalesTarget;
	}

	/**
	 * @param current_SalesTarget セットする current_SalesTarget
	 */
	public void setCurrent_SalesTarget(Long current_SalesTarget) {
		this.current_SalesTarget = current_SalesTarget;
	}

	/**
	 * @return current_SalesTargetDiff
	 */
	public Long getCurrent_SalesTargetDiff() {
		return current_SalesTargetDiff;
	}

	/**
	 * @param current_SalesTargetDiff セットする current_SalesTargetDiff
	 */
	public void setCurrent_SalesTargetDiff(Long current_SalesTargetDiff) {
		this.current_SalesTargetDiff = current_SalesTargetDiff;
	}

	/**
	 * @return current_TargetGrowthRate
	 */
	public Float getCurrent_TargetGrowthRate() {
		return current_TargetGrowthRate;
	}

	/**
	 * @param current_TargetGrowthRate セットする current_TargetGrowthRate
	 */
	public void setCurrent_TargetGrowthRate(Float current_TargetGrowthRate) {
		this.current_TargetGrowthRate = current_TargetGrowthRate;
	}

	/**
	 * @return lastMonthSame_PromptSalesReport
	 */
	public Long getLastMonthSame_PromptSalesReport() {
		return lastMonthSame_PromptSalesReport;
	}

	/**
	 * @param lastMonthSame_PromptSalesReport セットする lastMonthSame_PromptSalesReport
	 */
	public void setLastMonthSame_PromptSalesReport(
			Long lastMonthSame_PromptSalesReport) {
		this.lastMonthSame_PromptSalesReport = lastMonthSame_PromptSalesReport;
	}

	/**
	 * @return momSame_PromptSalesReport
	 */
	public Float getMomSame_PromptSalesReport() {
		return momSame_PromptSalesReport;
	}

	/**
	 * @param momSame_PromptSalesReport セットする momSame_PromptSalesReport
	 */
	public void setMomSame_PromptSalesReport(Float momSame_PromptSalesReport) {
		this.momSame_PromptSalesReport = momSame_PromptSalesReport;
	}

	/**
	 * @return thisMonth_VisitorsCountTodayOfficeAvg
	 */
	public Float getThisMonth_VisitorsCountTodayOfficeAvg() {
		return thisMonth_VisitorsCountTodayOfficeAvg;
	}

	/**
	 * @param thisMonth_VisitorsCountTodayOfficeAvg セットする thisMonth_VisitorsCountTodayOfficeAvg
	 */
	public void setThisMonth_VisitorsCountTodayOfficeAvg(
			Float thisMonth_VisitorsCountTodayOfficeAvg) {
		this.thisMonth_VisitorsCountTodayOfficeAvg = thisMonth_VisitorsCountTodayOfficeAvg;
	}

	/**
	 * @return thisMonth_CumulativeVisitorsCountOfficeAvg
	 */
	public Float getThisMonth_CumulativeVisitorsCountOfficeAvg() {
		return thisMonth_CumulativeVisitorsCountOfficeAvg;
	}

	/**
	 * @param thisMonth_CumulativeVisitorsCountOfficeAvg セットする thisMonth_CumulativeVisitorsCountOfficeAvg
	 */
	public void setThisMonth_CumulativeVisitorsCountOfficeAvg(
			Float thisMonth_CumulativeVisitorsCountOfficeAvg) {
		this.thisMonth_CumulativeVisitorsCountOfficeAvg = thisMonth_CumulativeVisitorsCountOfficeAvg;
	}

	/**
	 * @return thisMonth_AverageVisitorsCountOfficeAvg
	 */
	public Float getThisMonth_AverageVisitorsCountOfficeAvg() {
		return thisMonth_AverageVisitorsCountOfficeAvg;
	}

	/**
	 * @param thisMonth_AverageVisitorsCountOfficeAvg セットする thisMonth_AverageVisitorsCountOfficeAvg
	 */
	public void setThisMonth_AverageVisitorsCountOfficeAvg(
			Float thisMonth_AverageVisitorsCountOfficeAvg) {
		this.thisMonth_AverageVisitorsCountOfficeAvg = thisMonth_AverageVisitorsCountOfficeAvg;
	}

	/**
	 * @return thisMonth_ExpectedLanding
	 */
	public Long getThisMonth_ExpectedLanding() {
		return thisMonth_ExpectedLanding;
	}

	/**
	 * @param thisMonth_ExpectedLanding セットする thisMonth_ExpectedLanding
	 */
	public void setThisMonth_ExpectedLanding(Long thisMonth_ExpectedLanding) {
		this.thisMonth_ExpectedLanding = thisMonth_ExpectedLanding;
	}

	/**
	 * @return thisMonth_RestHolidayCnt
	 */
	public Integer getThisMonth_RestHolidayCnt() {
		return thisMonth_RestHolidayCnt;
	}

	/**
	 * @param thisMonth_RestHolidayCnt セットする thisMonth_RestHolidayCnt
	 */
	public void setThisMonth_RestHolidayCnt(Integer thisMonth_RestHolidayCnt) {
		this.thisMonth_RestHolidayCnt = thisMonth_RestHolidayCnt;
	}


}