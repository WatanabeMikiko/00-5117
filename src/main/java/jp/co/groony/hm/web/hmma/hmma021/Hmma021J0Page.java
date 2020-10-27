/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.framework.util.FileUtil;
import org.seasar.teeda.core.exception.AppFacesException;
import org.seasar.teeda.core.util.CancelUtil;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗売上来店総括表
 * @author s.takahashi
 */
public class Hmma021J0Page extends Hmma021Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗売上来店総括表リスト
	 */
	@SubapplicationScope
	public List<TenpoSummaryDto> tsItems;

	/**
	 * 店舗売上来店総括表
	 */
	//@PageScope
	//public TenpoSummaryDto tsRow;

	/**
	 * 店舗売上来店リストインデックス
	 */
	@PageScope
	public Integer tsIndex;


	/**
	 * 順位
	 */
	//@PageScope
	//public Integer rankingNo;

	/**
	 * 店舗グループNO
	 */
	//@PageScope
	//public Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	//@PageScope
	//public String thTenpoGroupKbn;


	// 今月

	/**
	 * 売上目標
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_SalesTarget;

	/**
	 * 売上速報
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_PromptSalesReport;

	/**
	 * 目標差異
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_SalesTargetDiff;

	/**
	 * 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_TargetGrowthRate;

	/**
	 * 月末着地予測
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_ExpectedLanding;

	/**
	 * 当日窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_SalesProceedsToday;

	/**
	 * 累計窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_AverageSalesProceeds;

	/**
	 * 当日総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_VisitorsCountToday;

	/**
	 * 当日総来院数の選択店舗平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_VisitorsCountTodayOfficeAvg;

	/**
	 * 累計総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_CumulativeVisitorsCount;

	/**
	 * 累計総来院数の選択店舗平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_CumulativeVisitorsCountOfficeAvg;

	/**
	 * 総来院数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageVisitorsCount;

	/**
	 * 総来院数平均の選択店舗平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageVisitorsCountOfficeAvg;

	/**
	 * 当日新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_ShinkanCountToday;

	/**
	 * 累計新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_CumulativeShinkanCount;

	/**
	 * 新患数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageShinkanCount;

	/**
	 * 当日再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_SaishinCountToday;

	/**
	 * 累計再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_CumulativeSaishinCount;

	/**
	 * 再診数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageSaishinCount;

	/**
	 * 当日再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_SairaiCountToday;

	/**
	 * 累計再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_CumulativeSairaiCount;

	/**
	 * 再来数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_FirstRecurringRate;

	/**
	 * 新患２回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_SecondRecurringRate;

	/**
	 * 新患５回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_FifthRecurringRate;

	/**
	 * フリーパス購入本数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long thisMonth_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float thisMonth_AverageTrafficPatientVisitCount;

	// 前日時点

	/**
	 * 売上目標
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long current_SalesTarget;

	/**
	 * 目標差異
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long current_SalesTargetDiff;

	/**
	 * 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float current_TargetGrowthRate;



	// 先々週（月～日曜日）

	/**
	 * 売上目標
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_SalesTarget;

	/**
	 * 売上速報
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_PromptSalesReport;

	/**
	 * 目標差異
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_SalesTargetDiff;

	/**
	 * 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_TargetGrowthRate;

	/**
	 * 当日窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_SalesProceedsToday;

	/**
	 * 累計窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_AverageSalesProceeds;

	/**
	 * 当日総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_VisitorsCountToday;

	/**
	 * 累計総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_CumulativeVisitorsCount;

	/**
	 * 総来院数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageVisitorsCount;

	/**
	 * 当日新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_ShinkanCountToday;

	/**
	 * 累計新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_CumulativeShinkanCount;

	/**
	 * 新患数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageShinkanCount;

	/**
	 * 当日再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_SaishinCountToday;

	/**
	 * 累計再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_CumulativeSaishinCount;

	/**
	 * 再診数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageSaishinCount;

	/**
	 * 当日再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_SairaiCountToday;

	/**
	 * 累計再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_CumulativeSairaiCount;

	/**
	 * 再来数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_FirstRecurringRate;

	/**
	 * 新患２回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_SecondRecurringRate;

	/**
	 * 新患５回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_FifthRecurringRate;

	/**
	 * フリーパス購入本数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long beforeLastWeek_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float beforeLastWeek_AverageTrafficPatientVisitCount;


	// 先週（月～日曜日）

	/**
	 * 売上目標
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_SalesTarget;

	/**
	 * 売上速報
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_PromptSalesReport;

	/**
	 * 目標差異
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_SalesTargetDiff;

	/**
	 * 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_TargetGrowthRate;

	/**
	 * 当日窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_SalesProceedsToday;

	/**
	 * 累計窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_AverageSalesProceeds;

	/**
	 * 当日総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_VisitorsCountToday;

	/**
	 * 累計総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_CumulativeVisitorsCount;

	/**
	 * 総来院数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageVisitorsCount;

	/**
	 * 当日新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_ShinkanCountToday;

	/**
	 * 累計新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_CumulativeShinkanCount;

	/**
	 * 新患数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageShinkanCount;

	/**
	 * 当日再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_SaishinCountToday;

	/**
	 * 累計再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_CumulativeSaishinCount;

	/**
	 * 再診数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageSaishinCount;

	/**
	 * 当日再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_SairaiCountToday;

	/**
	 * 累計再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_CumulativeSairaiCount;

	/**
	 * 再来数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_FirstRecurringRate;

	/**
	 * 新患２回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_SecondRecurringRate;

	/**
	 * 新患５回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_FifthRecurringRate;

	/**
	 * フリーパス購入本数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastWeek_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastWeek_AverageTrafficPatientVisitCount;


	// 前月

	/**
	 * 売上目標
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_SalesTarget;

	/**
	 * 売上速報
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_PromptSalesReport;

	/**
	 * 目標差異
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_SalesTargetDiff;

	/**
	 * 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_TargetGrowthRate;

	/**
	 * 当日窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_SalesProceedsToday;

	/**
	 * 累計窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_AverageSalesProceeds;

	/**
	 * 当日総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_VisitorsCountToday;

	/**
	 * 累計総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_CumulativeVisitorsCount;

	/**
	 * 総来院数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageVisitorsCount;

	/**
	 * 当日新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_ShinkanCountToday;

	/**
	 * 累計新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_CumulativeShinkanCount;

	/**
	 * 新患数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageShinkanCount;

	/**
	 * 当日再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_SaishinCountToday;

	/**
	 * 累計再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_CumulativeSaishinCount;

	/**
	 * 再診数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageSaishinCount;

	/**
	 * 当日再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_SairaiCountToday;

	/**
	 * 累計再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_CumulativeSairaiCount;

	/**
	 * 再来数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_FirstRecurringRate;

	/**
	 * 新患２回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_SecondRecurringRate;

	/**
	 * 新患５回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_FifthRecurringRate;

	/**
	 * フリーパス購入本数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long lastMonth_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float lastMonth_AverageTrafficPatientVisitCount;


	// 前月比

	/**
	 * 売上目標（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_SalesTarget;

	/**
	 * 売上速報（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_PromptSalesReport;

	/**
	 * 目標差異（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_SalesTargetDiff;

	/**
	 * 目標達成率（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_TargetGrowthRate;

	/**
	 * 当日窓口金額（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_SalesProceedsToday;

	/**
	 * 累計窓口金額（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageSalesProceeds;

	/**
	 * 当日総来院数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_VisitorsCountToday;

	/**
	 * 累計総来院数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_CumulativeVisitorsCount;

	/**
	 * 総来院数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageVisitorsCount;

	/**
	 * 当日新患数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_ShinkanCountToday;

	/**
	 * 累計新患数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_CumulativeShinkanCount;

	/**
	 * 新患数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageShinkanCount;

	/**
	 * 当日再診数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_SaishinCountToday;

	/**
	 * 累計再診数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_CumulativeSaishinCount;

	/**
	 * 再診数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageSaishinCount;

	/**
	 * 当日再来数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_SairaiCountToday;

	/**
	 * 累計再来数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_CumulativeSairaiCount;

	/**
	 * 再来数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_FirstRecurringRate;

	/**
	 * 新患２回目戻り率（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_SecondRecurringRate;

	/**
	 * 新患５回目戻り率（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_FifthRecurringRate;

	/**
	 * フリーパス購入本数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float mom_AverageTrafficPatientVisitCount;

	// 前月前日比

	/**
	 * 売上速報（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float momSame_PromptSalesReport;


	// 前年同月

	/**
	 * 売上目標
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_SalesTarget;

	/**
	 * 売上速報
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_PromptSalesReport;

	/**
	 * 目標差異
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_SalesTargetDiff;

	/**
	 * 目標達成率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_TargetGrowthRate;

	/**
	 * 当日窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_SalesProceedsToday;

	/**
	 * 累計窓口金額
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_AverageSalesProceeds;

	/**
	 * 当日総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_VisitorsCountToday;

	/**
	 * 累計総来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_CumulativeVisitorsCount;

	/**
	 * 総来院数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageVisitorsCount;

	/**
	 * 当日新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_ShinkanCountToday;

	/**
	 * 累計新患数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_CumulativeShinkanCount;

	/**
	 * 新患数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageShinkanCount;

	/**
	 * 当日再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_SaishinCountToday;

	/**
	 * 累計再診数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_CumulativeSaishinCount;

	/**
	 * 再診数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageSaishinCount;

	/**
	 * 当日再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_SairaiCountToday;

	/**
	 * 累計再来数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_CumulativeSairaiCount;

	/**
	 * 再来数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_FirstRecurringRate;

	/**
	 * 新患２回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_SecondRecurringRate;

	/**
	 * 新患５回目戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_FifthRecurringRate;

	/**
	 * フリーパス購入本数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Long yearAgoMonth_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yearAgoMonth_AverageTrafficPatientVisitCount;


	// 前年同月比（year-earlier month）

	/**
	 * 売上目標（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_SalesTarget;

	/**
	 * 売上速報（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_PromptSalesReport;

	/**
	 * 目標差異（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_SalesTargetDiff;

	/**
	 * 目標達成率（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_TargetGrowthRate;

	/**
	 * 当日窓口金額（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_SalesProceedsToday;

	/**
	 * 累計窓口金額（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_CumulativeSalesProceeds;

	/**
	 * 窓口金額平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageSalesProceeds;

	/**
	 * 当日総来院数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_VisitorsCountToday;

	/**
	 * 累計総来院数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_CumulativeVisitorsCount;

	/**
	 * 総来院数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageVisitorsCount;

	/**
	 * 当日新患数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_ShinkanCountToday;

	/**
	 * 累計新患数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_CumulativeShinkanCount;

	/**
	 * 新患数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageShinkanCount;

	/**
	 * 当日再診数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_SaishinCountToday;

	/**
	 * 累計再診数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_CumulativeSaishinCount;

	/**
	 * 再診数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageSaishinCount;

	/**
	 * 当日再来数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_SairaiCountToday;

	/**
	 * 累計再来数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_CumulativeSairaiCount;

	/**
	 * 再来数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageSairaiCount;

	/**
	 * 当日鍼灸保険数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_ShinkyuCountToday;

	/**
	 * 累計鍼灸保険数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_CumulativeShinkyuCount;

	/**
	 * 鍼灸保険数平均（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageShinkyuCount;

	/**
	 * お試し新患戻り率
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_FirstRecurringRate;

	/**
	 * 新患２回目戻り率（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_SecondRecurringRate;

	/**
	 * 新患５回目戻り率（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_FifthRecurringRate;

	/**
	 * フリーパス購入本数（比）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_FreePassCount;

	/**
	 * 月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageVisitCount;

	/**
	 * 交通事故患者様数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_TrafficPatientCount;

	/**
	 * 交通事故月中来院数
	 */
	@PageScope
	@NumberConverter(pattern="#,##0.0;▲#,##0.0")
	public Float yem_AverageTrafficPatientVisitCount;

	/**
	 * 店舗CD
	 */
	@PageScope
	public Integer thOfficeCd;

	/**
	 * 売上実績開始日
	 */
	//@PageScope
	//public Timestamp uriageStartDate;

	/**
	 * 売上実績終了日
	 */
	//@PageScope
	//public Timestamp uriageEndDate;





	////@PageScope
	////public Long headCount;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;


	/**
	 * 合計行フラグ
	 */
	public boolean totalLineFlg;


	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page021J0;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg021J0;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum021J0;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg021J0;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg021J0;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum021J0;

	/**
	 １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit021J0;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit021J0Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit021J0Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021J0";

	/**
	 * 画面ロジック
	 */
	public transient Hmma021J0Logic hmma021J0Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//年リスト取得
		this.yearItems = this.hmma021J0Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.addDate(GrDate.getSysTimestamp(), -1), "MM"));

//    	//ECサイトの契約有無
//    	this.ecSiteAble = this.hmma021J0Logic.isEcSiteAble(this.hansokuUserDto.getCompanyCd());

		//店舗グループセット
		this.initTenpoGroup(true);

		//店舗売上来店総括表作成
		this.createJisseki(false);

		// 診療詳細区分設定
		this.hmCommonLogic.setMedicalDetailKbnList(this.hansokuUserDto.getCompanyCd());
		this.medicalDetailKbnLabel1 = this.hmCommonLogic.getMedicalDetailKbn1();
		this.medicalDetailKbnLabel2 = this.hmCommonLogic.getMedicalDetailKbn2();
		this.medicalDetailKbnLabel3 = this.hmCommonLogic.getMedicalDetailKbn3();

		//テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender()throws ParseException, IOException{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit021J0Items)
			this.pageLimit021J0Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//カレンダー日付選択時処理
		if( true == this.monthlySelected ) {
			this.doCreate();
		}
		//表示件数リスト選択時処理
		if( true == this.listSelected ){
			this.doCreate();
		}
		this.monthlySelected = false;
		this.listSelected = false;

		//カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	/**
	 * csvからリスト取得
	 * @return
	 * @throws IOException
	 */
	private List<TenpoSummaryDto> readCSVFile() throws IOException {

		//単独店舗の選択
		//(単独店舗なら全店のcsvから対象店舗のみ出力する)
		Integer targetTenpoGroupNo = null;
		TenpoGroupDto tenpoGroupDto = this.hmma021J0Logic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		String csvTenpoGroupNo = null;
		if ("1".equals(tenpoGroupDto.getTenpoGroupKbn())) {
			targetTenpoGroupNo = tenpoGroupDto.getTenpoGroupNo();

			//全店店舗グループ
			TenpoGroupDto wholeTenpoDto = this.hmma021J0Logic.getWholeTenpoGroup(this.hansokuUserDto.getCompanyCd());
			csvTenpoGroupNo = wholeTenpoDto.getTenpoGroupNo().toString();
		} else {
			csvTenpoGroupNo = this.schTenpoGroup;
		}

		//CSVから取得
		return this.hmma021J0Logic.readCSVFile(this.hansokuUserDto.getCompanyCd(), this.getBatchCsvFilePath(csvTenpoGroupNo), targetTenpoGroupNo);
	}

	/**
	 * 店舗売上来店総括表作成
	 * @throws IOException
	 */
	public void createJisseki(final boolean initPageFlg)throws ParseException, IOException{

		// ページ遷移操作情報セット
		//this.settingPageNumInfo();

		// 売上来店総括取得
		//バッチで作成されたCSVからデータを読み込む
		if (this.isHmma02104CSV()) {

			//csvからリスト取得
			this.tsItems = readCSVFile();
		} else {

    		// 全件数取得
    		this.allDataCnt = this.hmma021J0Logic.selectTenpoCnt(this, this.hansokuUserDto);
    		// ページ遷移情報を設定
    		//this.setPageMoveInfo(initPageFlg);
    		//DBから取得
			this.tsItems = this.hmma021J0Logic.selectJisseki(this, this.hansokuUserDto, false);
		}

	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePath(String tenpoGroupNo) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		//所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator + "Hmma02104STask" + File.separator + tenpoGroupNo;
		String filename = dir + File.separator + "expdata_" + String.format("%1$04d", this.year) + String.format("%1$02d", this.month) + ".csv";

		return filename;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page021J0 == null ? 0 : this.page021J0;
		this.clkPrevFlg = this.clkPrevFlg021J0 == null ? false : this.clkPrevFlg021J0;
		this.clkNextFlg = this.clkNextFlg021J0 == null ? false : this.clkNextFlg021J0;
		this.clkLastFlg = this.clkLastFlg021J0 == null ? false : this.clkLastFlg021J0;
		this.lastPageNum = this.lastPageNum021J0 == null ? 0 : this.lastPageNum021J0;

		this.page021J0 = null;
		this.clkPrevFlg021J0 = null;
		this.clkNextFlg021J0 = null;
		this.clkLastFlg021J0 = null;
		this.lastPageNum021J0 = null;
	}

	/**
	 * CSVエクスポート
	 * @throws IOException
	 * @throws ParseException
	 */
	public void doExport() throws IOException, ParseException {

		List<TenpoSummaryDto> tsItem = null;

		//バッチで作成されたCSVをダウンロード
		if (this.isHmma02104CSV()) {

			//csvからリスト取得
			tsItem = readCSVFile();
		} else {

    		tsItem = this.hmma021J0Logic.selectJisseki(this, this.hansokuUserDto, true);
		}

		this.exportTenpoSuikeiCSV(this.tmpFolder,tsItem);
	}

	/**
	 * 表作成ボタン（非表示、年・月変更時押される）
	 * @return
	 * @throws IOException
	 */
	public Class<?> doCreate()throws ParseException, IOException{

		//選択店舗グループ名取得
		this.setTenpoGroupName();

		//店舗売上来店総括表作成
		this.createJisseki(true);

		return null;

	}

	/**
	 * 店舗グループのリンク処理
	 * @return
	 */
	public Class<?> doSelectTenpoGroup(){

		this.schTenpoGroup = this.tsItems.get(this.tsIndex).getThTenpoGroupNo().toString();

		//選択合計行スキップ
		if ("-1".equals(this.schTenpoGroup)) return null;

		return Hmma02180Page.class;

	}


	/**
	 * カレンダーの初期表示位置
	 * @return
	 */
	private void setCalendarDispIndex() {
		if(this.yearItems.size() <= 5){
			this.calendarDispIndex = 0;
			return;
		}
		for(int index = 0 ; index < this.yearItems.size() ; index++){
			if(Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)){
				Integer retIndex = index -2;
				if(retIndex < 0){
					this.calendarDispIndex = 0;
					return;
				}else if(retIndex > this.yearItems.size() - 5){
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				}else{
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum021J0 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum021J0;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit021J0;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit021J0 = pageLimit;
	}

	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	@Override
	protected int getIniPageLimit(){
		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(null, null, "hmma021J.default.page.limit");
		return integerParam.intValue();
	}

	/**
	 * 店舗グループリンクのonclick設定
	 * @return
	 */
	public String gettenpoGroupLinkOnclick(){

		return "linkSubmitNewWindow('hmma021J0Form','includeChildBody:hmma021J0Form:tsItems:" + this.tsIndex + ":doSelectTenpoGroup');";

	}

	/**
	 * 店舗グループ表示⇔単独店舗表示　切替表示可否
	 */
//	public boolean getgroupFlgDisp(){
//
//		//単独店舗表示の場合は表示する
//		if(this.groupFlg == false){
//			return true;
//		}else{
//			for(TenpoSummaryDto thDto:this.tsItems){
//				if(!HmConst.TENPO_GROUP_KBN_ONE.equals(thDto.getThTenpoGroupKbn())){
//					//グループ単位の店舗グループが１つでもある場合は表示
//					return true;
//				}
//			}
//			//全て単独店舗の場合表示しない
//			return false;
//		}
//	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma021J0Page.class;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021J0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021J0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('021J0','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('021J0','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage021('021J0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage021('021J0','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ");";
	}


	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma021H0Form:pageLimit021J0Items:" + this.pageLimit021J0Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 * @throws ParseException
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException, ParseException {

		FormListDto formListDto =
			this.pageLimit021J0Items.get( this.pageLimit021J0Index );

		this.pageLimit021J0 = formListDto.getValue();

		//再検索
		this.createJisseki(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit021J0Items.get( this.pageLimit021J0Index );

		if( null == this.pageLimit021J0 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit021J0 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String gettsRowStyleClass() {

		String ret = "";

		//偶数行
		if(( this.tsIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		//右揃え
		ret += HmConst.CLASS_CELL_RIGHT;

		return ret;

	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 店舗グループアイコン設定
	 * @return
	 */
	public String gettenpoGroupIconStyleClass(){
		return HmConst.TENPO_GROUP_KBN_ONE.equals(this.selectTenpoGroupKbn) ? HmConst.CLASS_ICO_SHOP : HmConst.CLASS_ICO_GROUP;
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if(this.year.equals(Integer.valueOf(this.label))) return "titleNow";
		else return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month) );
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) ret += "calendarDisabled";
		else if(calMonth == nowMonth) ret += "nowday";
		else if(calMonth == selMonth) ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if(calMonth > yesterdayMonth) return "";
		return "selectMonthlyCalendar('hmma021J0Form'," + this.label + ",12)";
	}

	/**
	 * CSVエクスポート
	 * @author m.nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @return
	 * @throws IOException
	 */
	 protected void exportTenpoSuikeiCSV(String tmpFolder, List<TenpoSummaryDto> tsItem) throws IOException {

		if (tsItem == null || tsItem.size() <= 0) {
			return;
		}

		this.createExportFile(tmpFolder, tsItem);

		String filename = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder +
			File.separator + HmConst.EXPDATA_CSV_PATH;

		this.downLoadCsv(filename);

	}

	/**
	 * CSVファイルのダウンロード
	 *
	 * @param filename
	 */
	private void downLoadCsv(String filename) {

		final File file = new File(filename);
		this.response.setContentType( "binary/octet-stream" );

		String disHeader = "Attachment;Filename=\"" + file.getName();
		String ret = this.getEncodedStringByBrowser( file.getName() );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );
		OutputStream os = null;
		try {
			os = response.getOutputStream();
			os.write(FileUtil.getBytes(file));
		} catch (IOException e) {
			Throwable cause = e.getCause();
			if (!CancelUtil.isCancelled(cause)) {
				throw new AppFacesException("E0000002");
			}
		} finally {
			try {
				os.close();
			} catch (final IOException e) {
			}
		}
		this.facesContext.responseComplete();
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 * @author nishiki
	 *
	 * @param tmpFolder テンポラリフォルダ
	 * @param tsItem エクスポートするデータ
	 * @throws IOException
	 */
	private void createExportFile(String tmpFolder,  List<TenpoSummaryDto> tsItem) throws IOException {

		//ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter =
			new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		boolean isCustomizeNotKeizAndJyusei = this.isCustomizeNotKeizAndJyusei();

		//////////////////////////////////////////////////////////////
		// エクスポートループ
		//////////////////////////////////////////////////////////////

		List<String> ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計開始日");
		//ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageStartDate(), "yyyy/MM/dd"));
		String startDate = year+ "/" + month + "/01";
		ttmpLine.add(startDate);

		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add("集計終了日");
		//ttmpLine.add(GrDate.timestampToStr(tsItem.get(0).getUriageEndDate(), "yyyy/MM/dd"));
		//ttmpLine.add(GrDate.dateToStr(this.todayDate, "yyyy/MM/dd"));
		ttmpLine.add(this.getYesterdayStr());

		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		ttmpLine = new ArrayList<String>();	//1行
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TENPO_GROUP_NAME);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_ROW_TITLE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SALES_TARGET);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_PROMPT_SALES_REPORT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SALES_TARGET_DIFF);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_TARGET_GROWTH_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_EXPECTED_LANDING);

		//ttmpLine.add(HmConst.CSV_CELL_TITLE_WORK_TIME);
		//ttmpLine.add(HmConst.CSV_CELL_TITLE_MAN_TIME);
		//窓口金額
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SALES_PROCEEDS_TODAY.replace("当日", ""));
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SALES_PROCEEDS);
		//来院
		ttmpLine.add(HmConst.CSV_CELL_TITLE_VISITORS_COUNT_TODAY.replace("当日", ""));
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_VISITORS_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_VISITORS_COUNT);
		//新患
		/**
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SHINKAN_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SHINKAN_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SHINKAN_COUNT);
		**/
		ttmpLine.add(this.medicalDetailKbnLabel1 + "数");
		ttmpLine.add("累計" + this.medicalDetailKbnLabel1 + "数");
		ttmpLine.add(this.medicalDetailKbnLabel1 + "数平均");
		//再診
		/**
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SAISHIN_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SAISHIN_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SAISHIN_COUNT);
		**/
		ttmpLine.add(this.medicalDetailKbnLabel2 + "数");
		ttmpLine.add("累計" + this.medicalDetailKbnLabel2 + "数");
		ttmpLine.add(this.medicalDetailKbnLabel1 + "数平均");
		//再来
		/**
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SAIRAI_COUNT_TODAY);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SAIRAI_COUNT);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SAIRAI_COUNT);
		**/
		ttmpLine.add(this.medicalDetailKbnLabel3 + "数");
		ttmpLine.add("累計" + this.medicalDetailKbnLabel3 + "数");
		ttmpLine.add(this.medicalDetailKbnLabel3 + "数平均");
		if(!isCustomizeNotKeizAndJyusei){
			//鍼灸保険
			ttmpLine.add(HmConst.CSV_CELL_TITLE_SHINKYU_COUNT_TODAY.replace("当日", ""));
			ttmpLine.add(HmConst.CSV_CELL_TITLE_CUMULATIVE_SHINKYU_COUNT);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_SHINKYU_COUNT);
		}

		ttmpLine.add(HmConst.CSV_CELL_TITLE_FIRST_RECURRING_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_SECOND_RECURRING_RATE);
		ttmpLine.add(HmConst.CSV_CELL_TITLE_FIFTH_RECURRING_RATE);
		if(!isCustomizeNotKeizAndJyusei){
			ttmpLine.add(HmConst.CSV_CELL_TITLE_FREE_PASS_COUNT);
		}
		ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_VISIT_COUNT);
		if(!isCustomizeNotKeizAndJyusei){
			ttmpLine.add(HmConst.CSV_CELL_TITLE_TRAFFIC_PATIENT_COUNT);
			ttmpLine.add(HmConst.CSV_CELL_TITLE_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT);
		}

		// CSV出力
		csvWriter.writeNext( (String[])ttmpLine.toArray( new String[0] ) );

		for(TenpoSummaryDto ts : tsItem) {
			// CSVに出力する1行を作成（順番はエクスポートファイル仕様書に従う）
			List<String> tmpLine = new ArrayList<String>();	//1行

			tmpLine.add(String.valueOf(ts.getThTenpoGroupName() == null?"":ts.getThTenpoGroupName()));										// 院名
			tmpLine.add("今月");															// 比較月
			tmpLine.add(String.valueOf(ts.getThisMonth_SalesTarget() == null?"":ts.getThisMonth_SalesTarget()));							// 売上目標
			tmpLine.add(String.valueOf(ts.getThisMonth_PromptSalesReport() == null?"":ts.getThisMonth_PromptSalesReport()));				// 売上速報
			tmpLine.add(String.valueOf(ts.getThisMonth_SalesTargetDiff() == null?"":ts.getThisMonth_SalesTargetDiff()));					// 目標差異
			tmpLine.add(String.valueOf(ts.getThisMonth_TargetGrowthRate() == null?"":ts.getThisMonth_TargetGrowthRate()));					// 目標達成率
			tmpLine.add(String.valueOf(ts.getThisMonth_ExpectedLanding() == null?"":ts.getThisMonth_ExpectedLanding()));					// 月末着地予測

			//tmpLine.add("");																// 総労働時間
			//tmpLine.add("");																// 人時

			tmpLine.add(String.valueOf(ts.getThisMonth_SalesProceedsToday() == null?"":ts.getThisMonth_SalesProceedsToday()));				// 当日窓口金額
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeSalesProceeds() == null?"":ts.getThisMonth_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageSalesProceeds() == null?"":ts.getThisMonth_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine.add(String.valueOf(ts.getThisMonth_VisitorsCountToday() == null?"":ts.getThisMonth_VisitorsCountToday()));				// 当日総来院数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeVisitorsCount() == null?"":ts.getThisMonth_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageVisitorsCount() == null?"":ts.getThisMonth_AverageVisitorsCount()));			// 総来院数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_ShinkanCountToday() == null?"":ts.getThisMonth_ShinkanCountToday()));				// 当日新患数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeShinkanCount() == null?"":ts.getThisMonth_CumulativeShinkanCount()));		// 累計新患数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageShinkanCount() == null?"":ts.getThisMonth_AverageShinkanCount()));			// 新患数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_SaishinCountToday() == null?"":ts.getThisMonth_SaishinCountToday()));				// 当日再診数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeSaishinCount() == null?"":ts.getThisMonth_CumulativeSaishinCount()));		// 累計再診数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageSaishinCount() == null?"":ts.getThisMonth_AverageSaishinCount()));			// 再診数平均
			tmpLine.add(String.valueOf(ts.getThisMonth_SairaiCountToday() == null?"":ts.getThisMonth_SairaiCountToday()));					// 当日再来数
			tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeSairaiCount() == null?"":ts.getThisMonth_CumulativeSairaiCount()));		// 累計再来数
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageSairaiCount() == null?"":ts.getThisMonth_AverageSairaiCount()));				// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine.add(String.valueOf(ts.getThisMonth_ShinkyuCountToday() == null?"":ts.getThisMonth_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine.add(String.valueOf(ts.getThisMonth_CumulativeShinkyuCount() == null?"":ts.getThisMonth_CumulativeShinkyuCount()));		// 累計鍼灸保険数
				tmpLine.add(String.valueOf(ts.getThisMonth_AverageShinkyuCount() == null?"":ts.getThisMonth_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine.add(String.valueOf(ts.getThisMonth_FirstRecurringRate() == null?"":ts.getThisMonth_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine.add(String.valueOf(ts.getThisMonth_SecondRecurringRate() == null?"":ts.getThisMonth_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine.add(String.valueOf(ts.getThisMonth_FifthRecurringRate() == null?"":ts.getThisMonth_FifthRecurringRate()));				// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine.add(String.valueOf(ts.getThisMonth_FreePassCount() == null?"":ts.getThisMonth_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine.add(String.valueOf(ts.getThisMonth_AverageVisitCount() == null?"":ts.getThisMonth_AverageVisitCount()));				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine.add(String.valueOf(ts.getThisMonth_TrafficPatientCount() == null?"":ts.getThisMonth_TrafficPatientCount()));			// 交通事故患者様数
				tmpLine.add(String.valueOf(ts.getThisMonth_AverageTrafficPatientVisitCount() == null?"":ts.getThisMonth_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			//当日総来院数、累計総来院数、総来院数平均の選択店舗平均
			if (ts.isTotalLineFlg()) {

    			tmpLine.clear();
    			tmpLine.add("");										// 院名
    			tmpLine.add("");															// 比較月
    			tmpLine.add("");							// 売上目標
    			tmpLine.add("");				// 売上速報
    			tmpLine.add("");					// 目標差異
    			tmpLine.add("");					// 目標達成率
				tmpLine.add("");					// 月末着地予測

    			//tmpLine.add("");																// 総労働時間
    			//tmpLine.add("");																// 人時

    			tmpLine.add("");				// 当日窓口金額
    			tmpLine.add("");	// 累計窓口金額
    			tmpLine.add("");			// 窓口金額平均
    			tmpLine.add(this.hmma021J0Logic.avgFloatToString(ts.getThisMonth_VisitorsCountTodayOfficeAvg()));				// 当日総来院数
    			tmpLine.add(this.hmma021J0Logic.avgFloatToString(ts.getThisMonth_CumulativeVisitorsCountOfficeAvg()));	// 累計総来院数
    			tmpLine.add(this.hmma021J0Logic.avgFloatToString(ts.getThisMonth_AverageVisitorsCountOfficeAvg()));			// 総来院数平均
    			tmpLine.add("");				// 当日新患数
    			tmpLine.add("");		// 累計新患数
    			tmpLine.add("");			// 新患数平均
    			tmpLine.add("");				// 当日再診数
    			tmpLine.add("");		// 累計再診数
    			tmpLine.add("");			// 再診数平均
    			tmpLine.add("");					// 当日再来数
    			tmpLine.add("");		// 累計再来数
    			tmpLine.add("");				// 再来数平均
    			if(!isCustomizeNotKeizAndJyusei){
    				tmpLine.add("");				// 当日鍼灸保険数
    				tmpLine.add("");		// 累計鍼灸保険数
    				tmpLine.add("");			// 鍼灸保険数平均
    			}

    			tmpLine.add("");				// お試し新患戻り率
    			tmpLine.add("");			// 新患２回目戻り率
    			tmpLine.add("");				// 新患５回目戻り率
    			if(!isCustomizeNotKeizAndJyusei){
    				tmpLine.add("");						// フリーパス購入本数
    			}
    			tmpLine.add("");				// 月中来院数
    			if(!isCustomizeNotKeizAndJyusei){
    				tmpLine.add("");			// 交通事故患者様数
    				tmpLine.add("");	// 交通事故月中来院数
    			}

    			// CSV出力
    			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );
			}

			tmpLine.clear();
			tmpLine.add("");										// 院名
			tmpLine.add("前日時点");															// 比較月
			tmpLine.add(String.valueOf(ts.getCurrent_SalesTarget() == null?"":ts.getCurrent_SalesTarget()));							// 売上目標
			tmpLine.add(String.valueOf(ts.getThisMonth_PromptSalesReport() == null?"":ts.getThisMonth_PromptSalesReport()));				// 売上速報
			tmpLine.add(String.valueOf(ts.getCurrent_SalesTargetDiff() == null?"":ts.getCurrent_SalesTargetDiff()));					// 目標差異
			tmpLine.add(String.valueOf(ts.getCurrent_TargetGrowthRate() == null?"":ts.getCurrent_TargetGrowthRate()));					// 目標達成率
			tmpLine.add("");					// 月末着地予測

			//tmpLine.add("");																// 総労働時間
			//tmpLine.add("");																// 人時

			tmpLine.add("");				// 当日窓口金額
			tmpLine.add("");	// 累計窓口金額
			tmpLine.add("");			// 窓口金額平均
			tmpLine.add("");				// 当日総来院数
			tmpLine.add("");	// 累計総来院数
			tmpLine.add("");			// 総来院数平均
			tmpLine.add("");				// 当日新患数
			tmpLine.add("");		// 累計新患数
			tmpLine.add("");			// 新患数平均
			tmpLine.add("");				// 当日再診数
			tmpLine.add("");		// 累計再診数
			tmpLine.add("");			// 再診数平均
			tmpLine.add("");					// 当日再来数
			tmpLine.add("");		// 累計再来数
			tmpLine.add("");				// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine.add("");				// 当日鍼灸保険数
				tmpLine.add("");		// 累計鍼灸保険数
				tmpLine.add("");			// 鍼灸保険数平均
			}

			tmpLine.add("");				// お試し新患戻り率
			tmpLine.add("");			// 新患２回目戻り率
			tmpLine.add("");				// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine.add("");						// フリーパス購入本数
			}
			tmpLine.add("");				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine.add("");			// 交通事故患者様数
				tmpLine.add("");	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine.toArray( new String[0] ) );

			// 2行目
			List<String> tmpLine2 = new ArrayList<String>();

			tmpLine2.add("");																// 院名
			tmpLine2.add("先々週（月～日曜日）");											// 比較月
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SalesTarget() == null?"":ts.getBeforeLastWeek_SalesTarget()));							// 売上目標
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_PromptSalesReport() == null?"":ts.getBeforeLastWeek_PromptSalesReport()));				// 売上速報
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SalesTargetDiff() == null?"":ts.getBeforeLastWeek_SalesTargetDiff()));					// 目標差異
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_TargetGrowthRate() == null?"":ts.getBeforeLastWeek_TargetGrowthRate()));				// 目標達成率
			tmpLine2.add("");					// 月末着地予測

			//tmpLine2.add("");																// 総労働時間
			//tmpLine2.add("");																// 人時

			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SalesProceedsToday() == null?"":ts.getBeforeLastWeek_SalesProceedsToday()));			// 当日窓口金額
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeSalesProceeds() == null?"":ts.getBeforeLastWeek_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageSalesProceeds() == null?"":ts.getBeforeLastWeek_AverageSalesProceeds()));		// 窓口金額平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_VisitorsCountToday() == null?"":ts.getBeforeLastWeek_VisitorsCountToday()));			// 当日総来院数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeVisitorsCount() == null?"":ts.getBeforeLastWeek_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageVisitorsCount() == null?"":ts.getBeforeLastWeek_AverageVisitorsCount()));		// 総来院数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_ShinkanCountToday() == null?"":ts.getBeforeLastWeek_ShinkanCountToday()));				// 当日新患数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeShinkanCount() == null?"":ts.getBeforeLastWeek_CumulativeShinkanCount()));	// 累計新患数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageShinkanCount() == null?"":ts.getBeforeLastWeek_AverageShinkanCount()));			// 新患数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SaishinCountToday() == null?"":ts.getBeforeLastWeek_SaishinCountToday()));				// 当日再診数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeSaishinCount() == null?"":ts.getBeforeLastWeek_CumulativeSaishinCount()));	// 累計再診数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageSaishinCount() == null?"":ts.getBeforeLastWeek_AverageSaishinCount()));			// 再診数平均
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SairaiCountToday() == null?"":ts.getBeforeLastWeek_SairaiCountToday()));				// 当日再来数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeSairaiCount() == null?"":ts.getBeforeLastWeek_CumulativeSairaiCount()));		// 累計再来数
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageSairaiCount() == null?"":ts.getBeforeLastWeek_AverageSairaiCount()));			// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_ShinkyuCountToday() == null?"":ts.getBeforeLastWeek_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_CumulativeShinkyuCount() == null?"":ts.getBeforeLastWeek_CumulativeShinkyuCount()));	// 累計鍼灸保険数
				tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageShinkyuCount() == null?"":ts.getBeforeLastWeek_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_FirstRecurringRate() == null?"":ts.getBeforeLastWeek_FirstRecurringRate()));			// お試し新患戻り率
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_SecondRecurringRate() == null?"":ts.getBeforeLastWeek_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_FifthRecurringRate() == null?"":ts.getBeforeLastWeek_FifthRecurringRate()));			// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_FreePassCount() == null?"":ts.getBeforeLastWeek_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageVisitCount() == null?"":ts.getBeforeLastWeek_AverageVisitCount()));				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_TrafficPatientCount() == null?"":ts.getBeforeLastWeek_TrafficPatientCount()));			// 交通事故患者様数
				tmpLine2.add(String.valueOf(ts.getBeforeLastWeek_AverageTrafficPatientVisitCount() == null?"":ts.getBeforeLastWeek_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine2.toArray( new String[0] ) );


			// 3行目
			List<String> tmpLine3 = new ArrayList<String>();

			tmpLine3.add("");																// 院名
			tmpLine3.add("先週（月～日曜日）");												// 比較月
			tmpLine3.add(String.valueOf(ts.getLastWeek_SalesTarget() == null?"":ts.getLastWeek_SalesTarget()));							// 売上目標
			tmpLine3.add(String.valueOf(ts.getLastWeek_PromptSalesReport() == null?"":ts.getLastWeek_PromptSalesReport()));				// 売上速報
			tmpLine3.add(String.valueOf(ts.getLastWeek_SalesTargetDiff() == null?"":ts.getLastWeek_SalesTargetDiff()));					// 目標差異
			tmpLine3.add(String.valueOf(ts.getLastWeek_TargetGrowthRate() == null?"":ts.getLastWeek_TargetGrowthRate()));				// 目標達成率
			tmpLine3.add("");					// 月末着地予測

			//tmpLine3.add("");																// 総労働時間
			//tmpLine3.add("");																// 人時

			tmpLine3.add(String.valueOf(ts.getLastWeek_SalesProceedsToday() == null?"":ts.getLastWeek_SalesProceedsToday()));			// 当日窓口金額
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeSalesProceeds() == null?"":ts.getLastWeek_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageSalesProceeds() == null?"":ts.getLastWeek_AverageSalesProceeds()));		// 窓口金額平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_VisitorsCountToday() == null?"":ts.getLastWeek_VisitorsCountToday()));			// 当日総来院数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeVisitorsCount() == null?"":ts.getLastWeek_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageVisitorsCount() == null?"":ts.getLastWeek_AverageVisitorsCount()));		// 総来院数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_ShinkanCountToday() == null?"":ts.getLastWeek_ShinkanCountToday()));				// 当日新患数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeShinkanCount() == null?"":ts.getLastWeek_CumulativeShinkanCount()));	// 累計新患数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageShinkanCount() == null?"":ts.getLastWeek_AverageShinkanCount()));			// 新患数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_SaishinCountToday() == null?"":ts.getLastWeek_SaishinCountToday()));				// 当日再診数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeSaishinCount() == null?"":ts.getLastWeek_CumulativeSaishinCount()));	// 累計再診数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageSaishinCount() == null?"":ts.getLastWeek_AverageSaishinCount()));			// 再診数平均
			tmpLine3.add(String.valueOf(ts.getLastWeek_SairaiCountToday() == null?"":ts.getLastWeek_SairaiCountToday()));				// 当日再来数
			tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeSairaiCount() == null?"":ts.getLastWeek_CumulativeSairaiCount()));		// 累計再来数
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageSairaiCount() == null?"":ts.getLastWeek_AverageSairaiCount()));			// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine3.add(String.valueOf(ts.getLastWeek_ShinkyuCountToday() == null?"":ts.getLastWeek_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine3.add(String.valueOf(ts.getLastWeek_CumulativeShinkyuCount() == null?"":ts.getLastWeek_CumulativeShinkyuCount()));	// 累計鍼灸保険数
				tmpLine3.add(String.valueOf(ts.getLastWeek_AverageShinkyuCount() == null?"":ts.getLastWeek_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine3.add(String.valueOf(ts.getLastWeek_FirstRecurringRate() == null?"":ts.getLastWeek_FirstRecurringRate()));			// お試し新患戻り率
			tmpLine3.add(String.valueOf(ts.getLastWeek_SecondRecurringRate() == null?"":ts.getLastWeek_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine3.add(String.valueOf(ts.getLastWeek_FifthRecurringRate() == null?"":ts.getLastWeek_FifthRecurringRate()));			// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine3.add(String.valueOf(ts.getLastWeek_FreePassCount() == null?"":ts.getLastWeek_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine3.add(String.valueOf(ts.getLastWeek_AverageVisitCount() == null?"":ts.getLastWeek_AverageVisitCount()));				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine3.add(String.valueOf(ts.getLastWeek_TrafficPatientCount() == null?"":ts.getLastWeek_TrafficPatientCount()));			// 交通事故患者様数
				tmpLine3.add(String.valueOf(ts.getLastWeek_AverageTrafficPatientVisitCount() == null?"":ts.getLastWeek_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine3.toArray( new String[0] ) );


			// 4行目
			List<String> tmpLine4 = new ArrayList<String>();

			tmpLine4.add("");																// 院名
			tmpLine4.add("前月");															// 比較月
			tmpLine4.add(String.valueOf(ts.getLastMonth_SalesTarget() == null?"":ts.getLastMonth_SalesTarget()));							// 売上目標
			tmpLine4.add(String.valueOf(ts.getLastMonth_PromptSalesReport() == null?"":ts.getLastMonth_PromptSalesReport()));				// 売上速報
			tmpLine4.add(String.valueOf(ts.getLastMonth_SalesTargetDiff() == null?"":ts.getLastMonth_SalesTargetDiff()));					// 目標差異
			tmpLine4.add(String.valueOf(ts.getLastMonth_TargetGrowthRate() == null?"":ts.getLastMonth_TargetGrowthRate()));					// 目標達成率
			tmpLine4.add("");					// 月末着地予測

			//tmpLine4.add("");																// 総労働時間
			//tmpLine4.add("");																// 人時

			tmpLine4.add(String.valueOf(ts.getLastMonth_SalesProceedsToday() == null?"":ts.getLastMonth_SalesProceedsToday()));				// 当日窓口金額
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeSalesProceeds() == null?"":ts.getLastMonth_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageSalesProceeds() == null?"":ts.getLastMonth_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_VisitorsCountToday() == null?"":ts.getLastMonth_VisitorsCountToday()));				// 当日総来院数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeVisitorsCount() == null?"":ts.getLastMonth_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageVisitorsCount() == null?"":ts.getLastMonth_AverageVisitorsCount()));			// 総来院数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_ShinkanCountToday() == null?"":ts.getLastMonth_ShinkanCountToday()));				// 当日新患数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeShinkanCount() == null?"":ts.getLastMonth_CumulativeShinkanCount()));		// 累計新患数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageShinkanCount() == null?"":ts.getLastMonth_AverageShinkanCount()));			// 新患数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_SaishinCountToday() == null?"":ts.getLastMonth_SaishinCountToday()));				// 当日再診数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeSaishinCount() == null?"":ts.getLastMonth_CumulativeSaishinCount()));		// 累計再診数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageSaishinCount() == null?"":ts.getLastMonth_AverageSaishinCount()));			// 再診数平均
			tmpLine4.add(String.valueOf(ts.getLastMonth_SairaiCountToday() == null?"":ts.getLastMonth_SairaiCountToday()));					// 当日再来数
			tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeSairaiCount() == null?"":ts.getLastMonth_CumulativeSairaiCount()));		// 累計再来数
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageSairaiCount() == null?"":ts.getLastMonth_AverageSairaiCount()));				// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine4.add(String.valueOf(ts.getLastMonth_ShinkyuCountToday() == null?"":ts.getLastMonth_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine4.add(String.valueOf(ts.getLastMonth_CumulativeShinkyuCount() == null?"":ts.getLastMonth_CumulativeShinkyuCount()));		// 累計鍼灸保険数
				tmpLine4.add(String.valueOf(ts.getLastMonth_AverageShinkyuCount() == null?"":ts.getLastMonth_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine4.add(String.valueOf(ts.getLastMonth_FirstRecurringRate() == null?"":ts.getLastMonth_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine4.add(String.valueOf(ts.getLastMonth_SecondRecurringRate() == null?"":ts.getLastMonth_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine4.add(String.valueOf(ts.getLastMonth_FifthRecurringRate() == null?"":ts.getLastMonth_FifthRecurringRate()));				// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine4.add(String.valueOf(ts.getLastMonth_FreePassCount() == null?"":ts.getLastMonth_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine4.add(String.valueOf(ts.getLastMonth_AverageVisitCount() == null?"":ts.getLastMonth_AverageVisitCount()));				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine4.add(String.valueOf(ts.getLastMonth_TrafficPatientCount() == null?"":ts.getLastMonth_TrafficPatientCount()));			// 交通事故患者様数
				tmpLine4.add(String.valueOf(ts.getLastMonth_AverageTrafficPatientVisitCount() == null?"":ts.getLastMonth_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine4.toArray( new String[0] ) );


			// 5行目
			List<String> tmpLine5 = new ArrayList<String>();

			tmpLine5.add("");																// 院名
			tmpLine5.add("前月比");															// 比較月
			tmpLine5.add(String.valueOf(ts.getMom_SalesTarget() == null?"":ts.getMom_SalesTarget()));							// 売上目標
			tmpLine5.add(String.valueOf(ts.getMom_PromptSalesReport() == null?"":ts.getMom_PromptSalesReport()));				// 売上速報
			tmpLine5.add(String.valueOf(ts.getMom_SalesTargetDiff() == null?"":ts.getMom_SalesTargetDiff()));					// 目標差異
			tmpLine5.add(String.valueOf(ts.getMom_TargetGrowthRate() == null?"":ts.getMom_TargetGrowthRate()));					// 目標達成率
			tmpLine5.add("");					// 月末着地予測

			//tmpLine5.add("");																// 総労働時間
			//tmpLine5.add("");																// 人時

			tmpLine5.add(String.valueOf(ts.getMom_SalesProceedsToday() == null?"":ts.getMom_SalesProceedsToday()));				// 当日窓口金額
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeSalesProceeds() == null?"":ts.getMom_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine5.add(String.valueOf(ts.getMom_AverageSalesProceeds() == null?"":ts.getMom_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine5.add(String.valueOf(ts.getMom_VisitorsCountToday() == null?"":ts.getMom_VisitorsCountToday()));				// 当日総来院数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeVisitorsCount() == null?"":ts.getMom_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine5.add(String.valueOf(ts.getMom_AverageVisitorsCount() == null?"":ts.getMom_AverageVisitorsCount()));			// 総来院数平均
			tmpLine5.add(String.valueOf(ts.getMom_ShinkanCountToday() == null?"":ts.getMom_ShinkanCountToday()));				// 当日新患数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeShinkanCount() == null?"":ts.getMom_CumulativeShinkanCount()));		// 累計新患数
			tmpLine5.add(String.valueOf(ts.getMom_AverageShinkanCount() == null?"":ts.getMom_AverageShinkanCount()));			// 新患数平均
			tmpLine5.add(String.valueOf(ts.getMom_SaishinCountToday() == null?"":ts.getMom_SaishinCountToday()));				// 当日再診数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeSaishinCount() == null?"":ts.getMom_CumulativeSaishinCount()));		// 累計再診数
			tmpLine5.add(String.valueOf(ts.getMom_AverageSaishinCount() == null?"":ts.getMom_AverageSaishinCount()));			// 再診数平均
			tmpLine5.add(String.valueOf(ts.getMom_SairaiCountToday() == null?"":ts.getMom_SairaiCountToday()));					// 当日再来数
			tmpLine5.add(String.valueOf(ts.getMom_CumulativeSairaiCount() == null?"":ts.getMom_CumulativeSairaiCount()));		// 累計再来数
			tmpLine5.add(String.valueOf(ts.getMom_AverageSairaiCount() == null?"":ts.getMom_AverageSairaiCount()));				// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine5.add(String.valueOf(ts.getMom_ShinkyuCountToday() == null?"":ts.getMom_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine5.add(String.valueOf(ts.getMom_CumulativeShinkyuCount() == null?"":ts.getMom_CumulativeShinkyuCount()));		// 累計鍼灸保険数
				tmpLine5.add(String.valueOf(ts.getMom_AverageShinkyuCount() == null?"":ts.getMom_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine5.add(String.valueOf(ts.getMom_FirstRecurringRate() == null?"":ts.getMom_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine5.add(String.valueOf(ts.getMom_SecondRecurringRate() == null?"":ts.getMom_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine5.add(String.valueOf(ts.getMom_FifthRecurringRate() == null?"":ts.getMom_FifthRecurringRate()));				// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine5.add(String.valueOf(ts.getMom_FreePassCount() == null?"":ts.getMom_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine5.add(String.valueOf(ts.getMom_AverageVisitCount() == null?"":ts.getMom_AverageVisitCount()));				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine5.add(String.valueOf(ts.getMom_TrafficPatientCount() == null?"":ts.getMom_TrafficPatientCount()));			// 交通事故患者様数
				tmpLine5.add(String.valueOf(ts.getMom_AverageTrafficPatientVisitCount() == null?"":ts.getMom_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine5.toArray( new String[0] ) );

			tmpLine5.clear();

			tmpLine5.add("");																// 院名
			tmpLine5.add("前月営業日対比");															// 比較月
			tmpLine5.add("");							// 売上目標
			tmpLine5.add(String.valueOf(ts.getMomSame_PromptSalesReport() == null?"":ts.getMomSame_PromptSalesReport()));				// 売上速報
			tmpLine5.add("");					// 目標差異
			tmpLine5.add("");					// 目標達成率
			tmpLine5.add("");					// 月末着地予測

			//tmpLine5.add("");																// 総労働時間
			//tmpLine5.add("");																// 人時

			tmpLine5.add("");				// 当日窓口金額
			tmpLine5.add("");	// 累計窓口金額
			tmpLine5.add("");			// 窓口金額平均
			tmpLine5.add("");				// 当日総来院数
			tmpLine5.add("");	// 累計総来院数
			tmpLine5.add("");			// 総来院数平均
			tmpLine5.add("");				// 当日新患数
			tmpLine5.add("");		// 累計新患数
			tmpLine5.add("");			// 新患数平均
			tmpLine5.add("");				// 当日再診数
			tmpLine5.add("");		// 累計再診数
			tmpLine5.add("");			// 再診数平均
			tmpLine5.add("");					// 当日再来数
			tmpLine5.add("");		// 累計再来数
			tmpLine5.add("");				// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine5.add("");				// 当日鍼灸保険数
				tmpLine5.add("");		// 累計鍼灸保険数
				tmpLine5.add("");			// 鍼灸保険数平均
			}

			tmpLine5.add("");				// お試し新患戻り率
			tmpLine5.add("");			// 新患２回目戻り率
			tmpLine5.add("");				// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine5.add("");						// フリーパス購入本数
			}
			tmpLine5.add("");				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine5.add("");			// 交通事故患者様数
				tmpLine5.add("");	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine5.toArray( new String[0] ) );


			// 6行目
			List<String> tmpLine6 = new ArrayList<String>();

			tmpLine6.add("");																// 院名
			tmpLine6.add("前年同月");														// 比較月
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SalesTarget() == null?"":ts.getYearAgoMonth_SalesTarget()));							// 売上目標
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_PromptSalesReport() == null?"":ts.getYearAgoMonth_PromptSalesReport()));				// 売上速報
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SalesTargetDiff() == null?"":ts.getYearAgoMonth_SalesTargetDiff()));					// 目標差異
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_TargetGrowthRate() == null?"":ts.getYearAgoMonth_TargetGrowthRate()));				// 目標達成率
			tmpLine6.add("");					// 月末着地予測

			//tmpLine6.add("");																// 総労働時間
			//tmpLine6.add("");																// 人時

			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SalesProceedsToday() == null?"":ts.getYearAgoMonth_SalesProceedsToday()));			// 当日窓口金額
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeSalesProceeds() == null?"":ts.getYearAgoMonth_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageSalesProceeds() == null?"":ts.getYearAgoMonth_AverageSalesProceeds()));		// 窓口金額平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_VisitorsCountToday() == null?"":ts.getYearAgoMonth_VisitorsCountToday()));			// 当日総来院数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeVisitorsCount() == null?"":ts.getYearAgoMonth_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageVisitorsCount() == null?"":ts.getYearAgoMonth_AverageVisitorsCount()));		// 総来院数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_ShinkanCountToday() == null?"":ts.getYearAgoMonth_ShinkanCountToday()));				// 当日新患数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeShinkanCount() == null?"":ts.getYearAgoMonth_CumulativeShinkanCount()));	// 累計新患数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageShinkanCount() == null?"":ts.getYearAgoMonth_AverageShinkanCount()));			// 新患数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SaishinCountToday() == null?"":ts.getYearAgoMonth_SaishinCountToday()));				// 当日再診数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeSaishinCount() == null?"":ts.getYearAgoMonth_CumulativeSaishinCount()));	// 累計再診数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageSaishinCount() == null?"":ts.getYearAgoMonth_AverageSaishinCount()));			// 再診数平均
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SairaiCountToday() == null?"":ts.getYearAgoMonth_SairaiCountToday()));				// 当日再来数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeSairaiCount() == null?"":ts.getYearAgoMonth_CumulativeSairaiCount()));		// 累計再来数
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageSairaiCount() == null?"":ts.getYearAgoMonth_AverageSairaiCount()));			// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine6.add(String.valueOf(ts.getYearAgoMonth_ShinkyuCountToday() == null?"":ts.getYearAgoMonth_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine6.add(String.valueOf(ts.getYearAgoMonth_CumulativeShinkyuCount() == null?"":ts.getYearAgoMonth_CumulativeShinkyuCount()));	// 累計鍼灸保険数
				tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageShinkyuCount() == null?"":ts.getYearAgoMonth_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_FirstRecurringRate() == null?"":ts.getYearAgoMonth_FirstRecurringRate()));			// お試し新患戻り率
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_SecondRecurringRate() == null?"":ts.getYearAgoMonth_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_FifthRecurringRate() == null?"":ts.getYearAgoMonth_FifthRecurringRate()));			// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine6.add(String.valueOf(ts.getYearAgoMonth_FreePassCount() == null?"":ts.getYearAgoMonth_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageVisitCount() == null?"":ts.getYearAgoMonth_AverageVisitCount()));				// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine6.add(String.valueOf(ts.getYearAgoMonth_TrafficPatientCount() == null?"":ts.getYearAgoMonth_TrafficPatientCount()));			// 交通事故患者様数
				tmpLine6.add(String.valueOf(ts.getYearAgoMonth_AverageTrafficPatientVisitCount() == null?"":ts.getYearAgoMonth_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine6.toArray( new String[0] ) );


			// 7行目
			List<String> tmpLine7 = new ArrayList<String>();

			tmpLine7.add("");																// 院名
			tmpLine7.add("前年同月比");														// 比較月
			tmpLine7.add(String.valueOf(ts.getYem_SalesTarget() == null?"":ts.getYem_SalesTarget()));							// 売上目標
			tmpLine7.add(String.valueOf(ts.getYem_PromptSalesReport() == null?"":ts.getYem_PromptSalesReport()));				// 売上速報
			tmpLine7.add(String.valueOf(ts.getYem_SalesTargetDiff() == null?"":ts.getYem_SalesTargetDiff()));					// 目標差異
			tmpLine7.add(String.valueOf(ts.getYem_TargetGrowthRate() == null?"":ts.getYem_TargetGrowthRate()));					// 目標達成率
			tmpLine7.add("");					// 月末着地予測

			//tmpLine7.add("");																// 総労働時間
			//tmpLine7.add("");																// 人時

			tmpLine7.add(String.valueOf(ts.getYem_SalesProceedsToday() == null?"":ts.getYem_SalesProceedsToday()));				// 当日窓口金額
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeSalesProceeds() == null?"":ts.getYem_CumulativeSalesProceeds()));	// 累計窓口金額
			tmpLine7.add(String.valueOf(ts.getYem_AverageSalesProceeds() == null?"":ts.getYem_AverageSalesProceeds()));			// 窓口金額平均
			tmpLine7.add(String.valueOf(ts.getYem_VisitorsCountToday() == null?"":ts.getYem_VisitorsCountToday()));				// 当日総来院数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeVisitorsCount() == null?"":ts.getYem_CumulativeVisitorsCount()));	// 累計総来院数
			tmpLine7.add(String.valueOf(ts.getYem_AverageVisitorsCount() == null?"":ts.getYem_AverageVisitorsCount()));			// 総来院数平均
			tmpLine7.add(String.valueOf(ts.getYem_ShinkanCountToday() == null?"":ts.getYem_ShinkanCountToday()));				// 当日新患数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeShinkanCount() == null?"":ts.getYem_CumulativeShinkanCount()));		// 累計新患数
			tmpLine7.add(String.valueOf(ts.getYem_AverageShinkanCount() == null?"":ts.getYem_AverageShinkanCount()));			// 新患数平均
			tmpLine7.add(String.valueOf(ts.getYem_SaishinCountToday() == null?"":ts.getYem_SaishinCountToday()));				// 当日再診数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeSaishinCount() == null?"":ts.getYem_CumulativeSaishinCount()));		// 累計再診数
			tmpLine7.add(String.valueOf(ts.getYem_AverageSaishinCount() == null?"":ts.getYem_AverageSaishinCount()));			// 再診数平均
			tmpLine7.add(String.valueOf(ts.getYem_SairaiCountToday() == null?"":ts.getYem_SairaiCountToday()));					// 当日再来数
			tmpLine7.add(String.valueOf(ts.getYem_CumulativeSairaiCount() == null?"":ts.getYem_CumulativeSairaiCount()));		// 累計再来数
			tmpLine7.add(String.valueOf(ts.getYem_AverageSairaiCount() == null?"":ts.getYem_AverageSairaiCount()));				// 再来数平均
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine7.add(String.valueOf(ts.getYem_ShinkyuCountToday() == null?"":ts.getYem_ShinkyuCountToday()));				// 当日鍼灸保険数
				tmpLine7.add(String.valueOf(ts.getYem_CumulativeShinkyuCount() == null?"":ts.getYem_CumulativeShinkyuCount()));		// 累計鍼灸保険数
				tmpLine7.add(String.valueOf(ts.getYem_AverageShinkyuCount() == null?"":ts.getYem_AverageShinkyuCount()));			// 鍼灸保険数平均
			}

			tmpLine7.add(String.valueOf(ts.getYem_FirstRecurringRate() == null?"":ts.getYem_FirstRecurringRate()));				// お試し新患戻り率
			tmpLine7.add(String.valueOf(ts.getYem_SecondRecurringRate() == null?"":ts.getYem_SecondRecurringRate()));			// 新患２回目戻り率
			tmpLine7.add(String.valueOf(ts.getYem_FifthRecurringRate() == null?"":ts.getYem_FifthRecurringRate()));				// 新患５回目戻り率
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine7.add(String.valueOf(ts.getYem_FreePassCount() == null?"":ts.getYem_FreePassCount()));						// フリーパス購入本数
			}
			tmpLine7.add(String.valueOf(ts.getYem_AverageVisitCount() == null?"":ts.getYem_AverageVisitCount()));	// 月中来院数
			if(!isCustomizeNotKeizAndJyusei){
				tmpLine7.add(String.valueOf(ts.getYem_TrafficPatientCount() == null?"":ts.getYem_TrafficPatientCount()));// 交通事故患者様数
				tmpLine7.add(String.valueOf(ts.getYem_AverageTrafficPatientVisitCount() == null?"":ts.getYem_AverageTrafficPatientVisitCount()));	// 交通事故月中来院数
			}

			// CSV出力
			csvWriter.writeNext( (String[])tmpLine7.toArray( new String[0] ) );

		}

		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}


	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isPrevDate(){

//		Date workDate = GrDate.changeDate(this.year, this.month, 1);
//		if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate, HmConst.FORMAT_YYYYMM)) <= 0){
//			return false;
//		}else{
//			return true;
//		}

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 * @return 使用可否
	 */
	public boolean isNextDate(){

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}

	}
}
