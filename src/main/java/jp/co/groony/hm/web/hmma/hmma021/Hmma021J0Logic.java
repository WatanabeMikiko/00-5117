/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 店舗売上来店総括表 ロジック
 *
 * @author s.takahashi
 *
 */
public class Hmma021J0Logic extends Hmma021Logic {

	/**
	 * CSVカラムインデックス
	 */
	// 院名
	public Integer CSV_CELL_TENPO_GROUP_NAME;
	// 比較月
	public Integer CSV_CELL_ROW_TITLE;
	// 売上目標
	public Integer CSV_CELL_SALES_TARGET;
	// 売上速報
	public Integer CSV_CELL_PROMPT_SALES_REPORT;
	// 目標差異
	public Integer CSV_CELL_SALES_TARGET_DIFF;
	// 目標達成率
	public Integer CSV_CELL_TARGET_GROWTH_RATE;
	// 月末着地予測
	public Integer CSV_CELL_EXPECTED_LANDING;
	// 総労働時間数
	// public Integer CSV_CELL_WORK_TIME;
	// 人時
	// public Integer CSV_CELL_MAN_TIME;
	// 当日窓口金額
	public Integer CSV_CELL_SALES_PROCEEDS_TODAY;
	// 累計窓口金額
	public Integer CSV_CELL_CUMULATIVE_SALES_PROCEEDS;
	// 窓口金額平均
	public Integer CSV_CELL_AVERAGE_SALES_PROCEEDS;
	// 当日総来院数
	public Integer CSV_CELL_VISITORS_COUNT_TODAY;
	// 累計総来院数
	public Integer CSV_CELL_CUMULATIVE_VISITORS_COUNT;
	// 総来院数平均
	public Integer CSV_CELL_AVERAGE_VISITORS_COUNT;
	// 当日新患数
	public Integer CSV_CELL_SHINKAN_COUNT_TODAY;
	// 累計新患数
	public Integer CSV_CELL_CUMULATIVE_SHINKAN_COUNT;
	// 新患数平均
	public Integer CSV_CELL_AVERAGE_SHINKAN_COUNT;
	// 当日再診数
	public Integer CSV_CELL_SAISHIN_COUNT_TODAY;
	// 累計再診数
	public Integer CSV_CELL_CUMULATIVE_SAISHIN_COUNT;
	// 再診数平均
	public Integer CSV_CELL_AVERAGE_SAISHIN_COUNT;
	// 当日再来数
	public Integer CSV_CELL_SAIRAI_COUNT_TODAY;
	// 累計再来数
	public Integer CSV_CELL_CUMULATIVE_SAIRAI_COUNT;
	// 再来数平均
	public Integer CSV_CELL_AVERAGE_SAIRAI_COUNT;
	// 当日鍼灸保険数
	public Integer CSV_CELL_SHINKYU_COUNT_TODAY;
	// 累計鍼灸保険数
	public Integer CSV_CELL_CUMULATIVE_SHINKYU_COUNT;
	// 鍼灸保険数平均
	public Integer CSV_CELL_AVERAGE_SHINKYU_COUNT;
	// お試し新患戻り率
	public Integer CSV_CELL_FIRST_RECURRING_RATE;
	// 新患２回目戻り率
	public Integer CSV_CELL_SECOND_RECURRING_RATE;
	// 新患５回目戻り率
	public Integer CSV_CELL_FIFTH_RECURRING_RATE;
	// フリーパス購入本数
	public Integer CSV_CELL_FREE_PASS_COUNT;
	// 月中来院数
	public Integer CSV_CELL_AVERAGE_VISIT_COUNT;
	// 交通事故患者様数
	public Integer CSV_CELL_TRAFFIC_PATIENT_COUNT;
	// 交通事故月中来院数
	public Integer CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 店舗売上来店総括表Dao
	 */
	public TenpoSummaryDao tenpoSummaryDao;

	// /**
	// * 店舗売上来店総括表Dao
	// */
	// public TenpoGroupDao tenpoGroupDao;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 店舗売上来店総括取得
	 */
	public List<TenpoSummaryDto> selectJisseki(final Hmma021J0Page page, final HansokuUserDto huDto, boolean allFlg)
			throws ParseException {

		Date thisMonthStartDate; // 今月（昨日基準のため前の月になることもある）
		Date thisMonthEndDate;
		Date beforeLastWeekStartDate; // 先々週
		Date beforeLastWeekEndDate;
		Date lastWeekStartDate; // 先週
		Date lastWeekEndDate;
		Date lastMonthStartDate; // 前月
		Date lastMonthEndDate;
		Date lastYearMonthStartDate = null; // 前年同月
		Date lastYearMonthEndDate = null;
		Date currentDate; // 集計日（デフォルトは昨日）

		int last;
		Calendar cal = Calendar.getInstance();

		// 集計月の開始日（page.year/page.monthは昨日基準）
		thisMonthStartDate = GrDate.strToDate3(page.year + "/" + page.month + "/1", "yyyy/MM/dd");

		cal.set(page.year, page.month - 1, 1); // 今月（月は0～11）
		last = cal.getActualMaximum(Calendar.DATE); // 月末
		cal.set(page.year, page.month - 1, last);
		thisMonthEndDate = new Date(cal.getTimeInMillis());

		// 集計日（デフォルトは昨日）
		if (this.isThisMonth(page.year, page.month)) { // 昨日が今月の場合
			cal.set(page.year, page.month - 1, 1); // 今月（月は0～11）
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd")); // 昨日
			cal.set(page.year, page.month - 1, last);
			currentDate = new Date(cal.getTimeInMillis());
		} else { // 昨日が前の月の場合
			currentDate = thisMonthEndDate;// 月末
		}

		// 前月
		cal.set(page.year, page.month - 1, 1);
		cal.add(Calendar.MONTH, -1); // 今月1日の1ヶ月前
		lastMonthStartDate = new Date(cal.getTimeInMillis());

		cal.set(page.year, page.month - 1, 1);
		cal.add(Calendar.DAY_OF_MONTH, -1); // 今月1日の1日前
		lastMonthEndDate = new Date(cal.getTimeInMillis());

		// 前年同月
		cal.set(page.year - 1, page.month - 1, 1); // 今月1日の1年前
		lastYearMonthStartDate = new Date(cal.getTimeInMillis());

		cal.set(page.year - 1, page.month - 1, GrDate.getManthEnd(page.year - 1, page.month)); // 1年前の月末
		lastYearMonthEndDate = new Date(cal.getTimeInMillis());

		// 先週（月曜～日曜）
		cal = Calendar.getInstance();
		cal.setTime(currentDate);

		// 曜日
		int lastWeekStart = 0;
		switch (cal.get(Calendar.DAY_OF_WEEK)) {
		case Calendar.MONDAY:
			lastWeekStart = -7;
			break;
		case Calendar.TUESDAY:
			lastWeekStart = -8;
			break;
		case Calendar.WEDNESDAY:
			lastWeekStart = -9;
			break;
		case Calendar.THURSDAY:
			lastWeekStart = -10;
			break;
		case Calendar.FRIDAY:
			lastWeekStart = -11;
			break;
		case Calendar.SATURDAY:
			lastWeekStart = -12;
			break;
		case Calendar.SUNDAY:
			lastWeekStart = -13;
			break;

		}
		cal.add(Calendar.DAY_OF_MONTH, lastWeekStart);
		lastWeekStartDate = new Date(cal.getTimeInMillis());

		cal.add(Calendar.DAY_OF_MONTH, 6);
		lastWeekEndDate = new Date(cal.getTimeInMillis());

		// 先々週
		cal = Calendar.getInstance();
		cal.setTime(currentDate);
		cal.add(Calendar.DAY_OF_MONTH, lastWeekStart - 7);
		beforeLastWeekStartDate = new Date(cal.getTimeInMillis());

		cal.add(Calendar.DAY_OF_MONTH, 6);
		beforeLastWeekEndDate = new Date(cal.getTimeInMillis());

		// テンポラリテーブル削除
		this.tenpoSummaryDao.deleteShinkanTemp();
		this.tenpoSummaryDao.deleteShinkanReserveTemp();
		this.tenpoSummaryDao.deleteSalesDetailsTemp();
		this.tenpoSummaryDao.deleteSalRsvTemp();
		this.tenpoSummaryDao.deleteTenpoTemp999();

		// 店舗テンポラリ作成
		this.tenpoSummaryDao.createTenpoTemp999(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
		this.tenpoSummaryDao.createTenpoTempPkey999();

		// 売上予約テンポラリ作成
		// this.tenpoSummaryDao.createSalRsvTemp(huDto.getCompanyCd(),
		// lastMonthStartDate, page.todayDate);
		this.tenpoSummaryDao.createSalRsvTemp(huDto.getCompanyCd(), lastMonthStartDate, currentDate,
				lastYearMonthStartDate, lastYearMonthEndDate);
		this.tenpoSummaryDao.createSalRsvTempPkey();
		this.tenpoSummaryDao.createSalRsvTempIndex(); // 追加

		// 売上明細テンポラリ作成
		this.tenpoSummaryDao.createSalesDetailsTemp(huDto.getCompanyCd(), lastMonthStartDate, currentDate,
				lastYearMonthStartDate, lastYearMonthEndDate);
		this.tenpoSummaryDao.createSalesDetailsTempPkey();

		// 新患抽出テンポラリ作成
		this.tenpoSummaryDao.createShinkanReserveTemp(huDto.getCompanyCd());

		// 再来抽出テンポラリ刪除
		this.tenpoSummaryDao.deleteCompletedReservationTemp();
		this.tenpoSummaryDao.deleteSaraiThisMonthTemp();
		this.tenpoSummaryDao.deleteSaraiBeforeLastWeekTemp();
		this.tenpoSummaryDao.deleteSaraiLastWeekTemp();
		this.tenpoSummaryDao.deleteSaraiLastMonthTemp();
		this.tenpoSummaryDao.deleteSaraiLastYearMonthTemp();

		// 再来抽出テンポラリ作成
		this.tenpoSummaryDao.createCompletedReservationTemp(huDto.getCompanyCd());
		this.tenpoSummaryDao.createSaraiThisMonthTemp(thisMonthStartDate, thisMonthEndDate);
		this.tenpoSummaryDao.createSaraiBeforeLastWeekTemp(beforeLastWeekEndDate, lastWeekStartDate);
		this.tenpoSummaryDao.createSaraiLastWeekTemp(lastWeekStartDate, lastWeekEndDate);
		this.tenpoSummaryDao.createSaraiLastMonthTemp(lastMonthStartDate, lastMonthEndDate);
		this.tenpoSummaryDao.createSaraiLastYearMonthTemp(lastYearMonthStartDate, lastYearMonthEndDate);

		this.tenpoSummaryDao.createShinkanTemp(huDto.getCompanyCd(), thisMonthStartDate, thisMonthEndDate,
				beforeLastWeekStartDate, beforeLastWeekEndDate, lastWeekStartDate, lastWeekEndDate, lastMonthStartDate,
				lastMonthEndDate, lastYearMonthStartDate, lastYearMonthEndDate);

		// 再来抽出テンポラリ刪除
		this.tenpoSummaryDao.deleteCompletedReservationTemp();
		this.tenpoSummaryDao.deleteSaraiThisMonthTemp();
		this.tenpoSummaryDao.deleteSaraiBeforeLastWeekTemp();
		this.tenpoSummaryDao.deleteSaraiLastWeekTemp();
		this.tenpoSummaryDao.deleteSaraiLastMonthTemp();
		this.tenpoSummaryDao.deleteSaraiLastYearMonthTemp();

		this.tenpoSummaryDao.createShinkanTempPkey();

		// 前月同日
		Date lastMonthSameDate = GrDate.addMonth(currentDate, -1);

		// 店舗売上来店総括表取得
		// このとき売上のある実日数も取得
		// List<TenpoSummaryDto> tsItems =
		// this.tenpoSummaryDao.selectTenpoSummary(huDto.getCompanyCd(),
		// page.todayDate, thisMonthStartDate, thisMonthEndDate,
		// beforeLastWeekStartDate, beforeLastWeekEndDate, lastWeekStartDate,
		// lastWeekEndDate, lastMonthStartDate, lastMonthEndDate);
		List<TenpoSummaryDto> tsItems = this.tenpoSummaryDao.selectTenpoSummary(huDto.getCompanyCd(), currentDate,
				thisMonthStartDate, thisMonthEndDate, beforeLastWeekStartDate, beforeLastWeekEndDate, lastWeekStartDate,
				lastWeekEndDate, lastMonthStartDate, lastMonthEndDate, lastMonthSameDate, lastYearMonthStartDate,
				lastYearMonthEndDate);

		// テンポラリテーブル削除
		this.tenpoSummaryDao.deleteShinkanTemp();
		this.tenpoSummaryDao.deleteShinkanReserveTemp();
		this.tenpoSummaryDao.deleteSalesDetailsTemp();
		this.tenpoSummaryDao.deleteSalRsvTemp();
		this.tenpoSummaryDao.deleteTenpoTemp999();

		for (TenpoSummaryDto ts : tsItems) {

			ts.setTotalLineFlg(false);

			// 月末着地予測 合計行は対象外
			ts.setThisMonth_ExpectedLanding(0l);
			// 当月のみ算出
			if (GrDate.getSysDateTimeStr("yyyyMM").equals(GrDate.dateToStr(currentDate, "yyyyMM"))) {
				if (ts.getThisMonth_PromptSalesReport() != null && ts.getThisMonth_OperatingDays() != null
						&& ts.getThisMonth_OperatingDays() != 0) {

					// 残りの営業日数
					Integer restOperatingDays = GrDate.monthEndDayByDate(currentDate)
							- Integer.valueOf(GrDate.dateToStr(currentDate, "dd")) - ts.getThisMonth_RestHolidayCnt();

					// 月末着地予測
					Long thisMonth_ExpectedLanding = ts.getThisMonth_PromptSalesReport()
							/ ts.getThisMonth_OperatingDays();
					thisMonth_ExpectedLanding = thisMonth_ExpectedLanding * restOperatingDays;
					thisMonth_ExpectedLanding += ts.getThisMonth_PromptSalesReport();
					ts.setThisMonth_ExpectedLanding(thisMonth_ExpectedLanding);
				}
			} else {
				// 過去月は「売上速報」と同じ値
				ts.setThisMonth_ExpectedLanding(ts.getThisMonth_PromptSalesReport());
			}
		}

		// 期間内の総日数算出
		///// long dateTimeFrom = thisMonthStartDate.getTime();
		///// long dateTimeTo = page.todayDate.getTime();

		///// long dayDiff = ( dateTimeTo - dateTimeFrom ) / (1000 * 60 * 60 *
		///// 24 );

		// for (TenpoSummaryDto ts : tsItems) {

		// 営業日数格納

		// if(dateTimeFrom < ts.getThOfficeStartDate().getTime()){
		// dayDiff = dateTimeTo -ts.getThOfficeStartDate().getTime();
		// } else {
		// dayDiff = dateTimeTo - dateTimeFrom;
		// }

		// dayDiff /= 1000 * 60 * 60 * 24 ; // ms ⇒ DAY
		// ts.setOperatingDays(dayDiff - ts.getHolidayCount() + 1);

		// SQLで求めたアベレージと差異があるときは再計算
		// if(0 >= ts.getOperatingDays()){
		// ts.setOperatingDays(0L);
		// ts.setThSuikeiTotalAve(0L);
		// ts.setThHeadCountAve(0L);
		// }else{
		// // 売上推計平均
		// ts.setThSuikeiTotalAve(ts.getThSuikeiTotal() /
		// ts.getOperatingDays());
		// // 来院数平均
		// ts.setThHeadCountAve(ts.getThHeadCount() / ts.getOperatingDays());
		// }

		// 売上実績計上日
		// ts.setUriageStartDate(firstDate);
		// ts.setUriageEndDate(lastDate);
		// }

		// 1店舗のみ選択の場合は、選択合計行を付加しない
		if (page.allDataCnt == 1) {

			selectJissekiRatio(tsItems, currentDate);
			return tsItems;
		}

		// 店舗一覧集計（集計行を最上位に表示）
		TenpoSummaryDto tsSum = new TenpoSummaryDto();

		tsSum.setTotalLineFlg(true); // 合計行
		tsSum.setThTenpoGroupNo(-1); // ダミー店舗グループNO
		tsSum.setThTenpoGroupName("選択合計"); // 店舗名

		// 今月
		tsSum.setThisMonth_OperatingDays(0L); // 営業日数
		tsSum.setThisMonth_SalesTarget(0L); // 売上目標
		tsSum.setThisMonth_PromptSalesReport(0L); // 売上速報
		tsSum.setThisMonth_SalesTargetDiff(0L); // 目標差異
		tsSum.setThisMonth_RestHolidayCnt(null); // 残り休日数
		tsSum.setThisMonth_ExpectedLanding(0L); // 月末着地予測
		tsSum.setThisMonth_SalesProceedsToday(0L); // 当日窓口金額
		tsSum.setThisMonth_CumulativeSalesProceeds(0L); // 累計窓口金額
		tsSum.setThisMonth_VisitorsCountToday(0L); // 当日総来院数
		tsSum.setThisMonth_CumulativeVisitorsCount(0L); // 累計総来院数
		tsSum.setThisMonth_ShinkanCountToday(0L); // 当日新患数
		tsSum.setThisMonth_CumulativeShinkanCount(0L); // 累計新患数
		tsSum.setThisMonth_SaishinCountToday(0L); // 当日再診数
		tsSum.setThisMonth_CumulativeSaishinCount(0L); // 累計再診数
		tsSum.setThisMonth_SairaiCountToday(0L); // 当日再来数
		tsSum.setThisMonth_CumulativeSairaiCount(0L); // 累計再来数
		tsSum.setThisMonth_ShinkyuCountToday(0L); // 当日鍼灸保険数
		tsSum.setThisMonth_CumulativeShinkyuCount(0L); // 累計鍼灸保険数
		tsSum.setThisMonth_FreePassCount(0L); // フリーパス購入本数
		tsSum.setThisMonth_FirstRecurringRate(0f); // お試し新患戻り率
		tsSum.setThisMonth_SecondRecurringRate(0f); // 新患２回目戻り率
		tsSum.setThisMonth_FifthRecurringRate(0f); // 新患５回目戻り率
		tsSum.setThisMonth_AverageVisitCount(0f); // 月中来院数
		tsSum.setThisMonth_TrafficPatientCount(0L); // 交通事故患者様数
		tsSum.setThisMonth_AverageTrafficPatientVisitCount(0f); // 交通事故月中来院数
		tsSum.setThisMonth_RecurringAllCount(0f); // 新患戻り人数
		tsSum.setThisMonth_SecondRecurringCount(0f); // 新患２回目戻り人数
		tsSum.setThisMonth_FifthRecurringCount(0f); // 新患５回目戻り人数
		tsSum.setThisMonth_OtameshiCount(0f); // お試し人数
		tsSum.setThisMonth_OtameshiFirstRecurringCount(0f); // お試し->新患人数

		// 前日時点
		tsSum.setCurrent_SalesTarget(0L); // 売上目標
		tsSum.setCurrent_SalesTargetDiff(0L); // 目標差異

		// 先々週
		tsSum.setBeforeLastWeek_OperatingDays(0L); // 営業日数
		tsSum.setBeforeLastWeek_SalesTarget(0L); // 売上目標
		tsSum.setBeforeLastWeek_PromptSalesReport(0L); // 売上速報
		tsSum.setBeforeLastWeek_SalesTargetDiff(0L); // 目標差異
		// tsSum.setBeforeLastWeek_SalesProceedsToday(0L); //当日窓口金額
		tsSum.setBeforeLastWeek_CumulativeSalesProceeds(0L); // 累計窓口金額
		// tsSum.setBeforeLastWeek_VisitorsCountToday(0L); //当日総来院数
		tsSum.setBeforeLastWeek_CumulativeVisitorsCount(0L); // 累計総来院数
		// tsSum.setBeforeLastWeek_ShinkanCountToday(0L); //当日新患数
		tsSum.setBeforeLastWeek_CumulativeShinkanCount(0L); // 累計新患数
		// tsSum.setBeforeLastWeek_SaishinCountToday(0L); //当日再診数
		tsSum.setBeforeLastWeek_CumulativeSaishinCount(0L); // 累計再診数
		// tsSum.setBeforeLastWeek_SairaiCountToday(0L); //当日再来数
		tsSum.setBeforeLastWeek_CumulativeSairaiCount(0L); // 累計再来数
		// tsSum.setBeforeLastWeek_ShinkyuCountToday(0L); //当日鍼灸保険数
		tsSum.setBeforeLastWeek_CumulativeShinkyuCount(0L); // 累計鍼灸保険数
		tsSum.setBeforeLastWeek_FreePassCount(0L); // フリーパス購入本数
		tsSum.setBeforeLastWeek_FirstRecurringRate(0f); // お試し新患戻り率
		tsSum.setBeforeLastWeek_SecondRecurringRate(0f); // 新患２回目戻り率
		tsSum.setBeforeLastWeek_FifthRecurringRate(0f); // 新患５回目戻り率
		tsSum.setBeforeLastWeek_AverageVisitCount(0f); // 月中来院数
		tsSum.setBeforeLastWeek_TrafficPatientCount(0L); // 交通事故患者様数
		tsSum.setBeforeLastWeek_AverageTrafficPatientVisitCount(0f); // 交通事故月中来院数
		tsSum.setBeforeLastWeek_RecurringAllCount(0f); // 新患戻り人数
		tsSum.setBeforeLastWeek_SecondRecurringCount(0f); // 新患２回目戻り人数
		tsSum.setBeforeLastWeek_FifthRecurringCount(0f); // 新患５回目戻り人数
		tsSum.setBeforeLastWeek_OtameshiCount(0f); // お試し人数
		tsSum.setBeforeLastWeek_OtameshiFirstRecurringCount(0f);// お試し->新患人数

		// 先週
		tsSum.setLastWeek_OperatingDays(0L); // 営業日数
		tsSum.setLastWeek_SalesTarget(0L); // 売上目標
		tsSum.setLastWeek_PromptSalesReport(0L); // 売上速報
		tsSum.setLastWeek_SalesTargetDiff(0L); // 目標差異
		// tsSum.setLastWeek_SalesProceedsToday(0L); //当日窓口金額
		tsSum.setLastWeek_CumulativeSalesProceeds(0L); // 累計窓口金額
		// tsSum.setLastWeek_VisitorsCountToday(0L); //当日総来院数
		tsSum.setLastWeek_CumulativeVisitorsCount(0L); // 累計総来院数
		// tsSum.setLastWeek_ShinkanCountToday(0L); //当日新患数
		tsSum.setLastWeek_CumulativeShinkanCount(0L); // 累計新患数
		// tsSum.setLastWeek_SaishinCountToday(0L); //当日再診数
		tsSum.setLastWeek_CumulativeSaishinCount(0L); // 累計再診数
		// tsSum.setLastWeek_SairaiCountToday(0L); //当日再来数
		tsSum.setLastWeek_CumulativeSairaiCount(0L); // 累計再来数
		// tsSum.setLastWeek_ShinkyuCountToday(0L); //当日鍼灸保険数
		tsSum.setLastWeek_CumulativeShinkyuCount(0L); // 累計鍼灸保険数
		tsSum.setLastWeek_FreePassCount(0L); // フリーパス購入本数
		tsSum.setLastWeek_FirstRecurringRate(0f); // お試し新患戻り率
		tsSum.setLastWeek_SecondRecurringRate(0f); // 新患２回目戻り率
		tsSum.setLastWeek_FifthRecurringRate(0f); // 新患５回目戻り率
		tsSum.setLastWeek_AverageVisitCount(0f); // 月中来院数
		tsSum.setLastWeek_TrafficPatientCount(0L); // 交通事故患者様数
		tsSum.setLastWeek_AverageTrafficPatientVisitCount(0f); // 交通事故月中来院数
		tsSum.setLastWeek_RecurringAllCount(0f); // 新患戻り人数
		tsSum.setLastWeek_SecondRecurringCount(0f); // 新患２回目戻り人数
		tsSum.setLastWeek_FifthRecurringCount(0f); // 新患５回目戻り人数
		tsSum.setLastWeek_OtameshiCount(0f); // お試し人数
		tsSum.setLastWeek_OtameshiFirstRecurringCount(0f); // お試し->新患人数

		// 前月
		tsSum.setLastMonth_OperatingDays(0L); // 営業日数
		tsSum.setLastMonth_SalesTarget(0L); // 売上目標
		tsSum.setLastMonth_PromptSalesReport(0L); // 売上速報
		tsSum.setLastMonth_SalesTargetDiff(0L); // 目標差異
		// tsSum.setLastMonth_SalesProceedsToday(0L); //当日窓口金額
		tsSum.setLastMonth_CumulativeSalesProceeds(0L); // 累計窓口金額
		// tsSum.setLastMonth_VisitorsCountToday(0L); //当日総来院数
		tsSum.setLastMonth_CumulativeVisitorsCount(0L); // 累計総来院数
		// tsSum.setLastMonth_ShinkanCountToday(0L); //当日新患数
		tsSum.setLastMonth_CumulativeShinkanCount(0L); // 累計新患数
		// tsSum.setLastMonth_SaishinCountToday(0L); //当日再診数
		tsSum.setLastMonth_CumulativeSaishinCount(0L); // 累計再診数
		// tsSum.setLastMonth_SairaiCountToday(0L); //当日再来数
		tsSum.setLastMonth_CumulativeSairaiCount(0L); // 累計再来数
		// tsSum.setLastMonth_ShinkyuCountToday(0L); //当日鍼灸保険数
		tsSum.setLastMonth_CumulativeShinkyuCount(0L); // 累計鍼灸保険数
		tsSum.setLastMonth_FreePassCount(0L); // フリーパス購入本数
		tsSum.setLastMonth_FirstRecurringRate(0f); // お試し新患戻り率
		tsSum.setLastMonth_SecondRecurringRate(0f); // 新患２回目戻り率
		tsSum.setLastMonth_FifthRecurringRate(0f); // 新患５回目戻り率
		tsSum.setLastMonth_AverageVisitCount(0f); // 月中来院数
		tsSum.setLastMonth_TrafficPatientCount(0L); // 交通事故患者様数
		tsSum.setLastMonth_AverageTrafficPatientVisitCount(0f); // 交通事故月中来院数
		tsSum.setLastMonth_RecurringAllCount(0f); // 新患戻り人数
		tsSum.setLastMonth_SecondRecurringCount(0f); // 新患２回目戻り人数
		tsSum.setLastMonth_FifthRecurringCount(0f); // 新患５回目戻り人数
		tsSum.setLastMonth_OtameshiCount(0f); // お試し人数
		tsSum.setLastMonth_OtameshiFirstRecurringCount(0f); // お試し->新患人数

		// 前月同日

		tsSum.setLastMonthSame_PromptSalesReport(0L); // 売上速報

		// 前年同月
		tsSum.setYearAgoMonth_OperatingDays(0L); // 営業日数
		tsSum.setYearAgoMonth_SalesTarget(0L); // 売上目標
		tsSum.setYearAgoMonth_PromptSalesReport(0L); // 売上速報
		tsSum.setYearAgoMonth_SalesTargetDiff(0L); // 目標差異
		// tsSum.setYearAgoMonth_SalesProceedsToday(0L); //当日窓口金額
		tsSum.setYearAgoMonth_CumulativeSalesProceeds(0L); // 累計窓口金額
		// tsSum.setYearAgoMonth_VisitorsCountToday(0L); //当日総来院数
		tsSum.setYearAgoMonth_CumulativeVisitorsCount(0L); // 累計総来院数
		// tsSum.setYearAgoMonth_ShinkanCountToday(0L); //当日新患数
		tsSum.setYearAgoMonth_CumulativeShinkanCount(0L); // 累計新患数
		// tsSum.setYearAgoMonth_SaishinCountToday(0L); //当日再診数
		tsSum.setYearAgoMonth_CumulativeSaishinCount(0L); // 累計再診数
		// tsSum.setYearAgoMonth_SairaiCountToday(0L); //当日再来数
		tsSum.setYearAgoMonth_CumulativeSairaiCount(0L); // 累計再来数
		// tsSum.setYearAgoMonth_ShinkyuCountToday(0L); //当日鍼灸保険数
		tsSum.setYearAgoMonth_CumulativeShinkyuCount(0L); // 累計鍼灸保険数
		tsSum.setYearAgoMonth_FreePassCount(0L); // フリーパス購入本数
		tsSum.setYearAgoMonth_FirstRecurringRate(0f); // お試し新患戻り率
		tsSum.setYearAgoMonth_SecondRecurringRate(0f); // 新患２回目戻り率
		tsSum.setYearAgoMonth_FifthRecurringRate(0f); // 新患５回目戻り率
		tsSum.setYearAgoMonth_AverageVisitCount(0f); // 月中来院数
		tsSum.setYearAgoMonth_TrafficPatientCount(0L); // 交通事故患者様数
		tsSum.setYearAgoMonth_AverageTrafficPatientVisitCount(0f); // 交通事故月中来院数
		tsSum.setYearAgoMonth_RecurringAllCount(0f); // 新患戻り人数
		tsSum.setYearAgoMonth_SecondRecurringCount(0f); // 新患２回目戻り人数
		tsSum.setYearAgoMonth_FifthRecurringCount(0f); // 新患５回目戻り人数
		tsSum.setYearAgoMonth_OtameshiCount(0f); // お試し人数
		tsSum.setYearAgoMonth_OtameshiFirstRecurringCount(0f); // お試し->新患人数

		// 平均取得のための営業日数最大値
		Long thisMonth_OperatinDayMax = 0L;
		Long beforeLastWeek_OperatinDayMax = 0L;
		Long lastWeek_OperatinDayMax = 0L;
		Long lastMonth_OperatinDayMax = 0L;
		Long yearAgoMonth_OperatinDayMax = 0L;

		for (TenpoSummaryDto ts : tsItems) {

			// 今月

			// 営業日数
			if (ts.getThisMonth_OperatingDays() != null) {
				tsSum.setThisMonth_OperatingDays(tsSum.getThisMonth_OperatingDays() + ts.getThisMonth_OperatingDays());
				if (thisMonth_OperatinDayMax < ts.getThisMonth_OperatingDays()) {
					thisMonth_OperatinDayMax = ts.getThisMonth_OperatingDays();
				}
			}
			// 売上目標、売上速報、目標差異
			if (ts.getThisMonth_SalesTarget() != null) {
				tsSum.setThisMonth_SalesTarget(tsSum.getThisMonth_SalesTarget() + ts.getThisMonth_SalesTarget());
			}
			if (ts.getThisMonth_PromptSalesReport() != null) {
				tsSum.setThisMonth_PromptSalesReport(
						tsSum.getThisMonth_PromptSalesReport() + ts.getThisMonth_PromptSalesReport());
			}
			if (ts.getThisMonth_SalesTargetDiff() != null) {
				tsSum.setThisMonth_SalesTargetDiff(
						tsSum.getThisMonth_SalesTargetDiff() + ts.getThisMonth_SalesTargetDiff());
			}

			// 月末着地予測
			tsSum.setThisMonth_ExpectedLanding(
					tsSum.getThisMonth_ExpectedLanding() + ts.getThisMonth_ExpectedLanding());

			// 当日窓口金額、累計窓口金額
			tsSum.setThisMonth_SalesProceedsToday(
					tsSum.getThisMonth_SalesProceedsToday() + ts.getThisMonth_SalesProceedsToday());
			tsSum.setThisMonth_CumulativeSalesProceeds(
					tsSum.getThisMonth_CumulativeSalesProceeds() + ts.getThisMonth_CumulativeSalesProceeds());
			// 当日総来院数、累計総来院数
			tsSum.setThisMonth_VisitorsCountToday(
					tsSum.getThisMonth_VisitorsCountToday() + ts.getThisMonth_VisitorsCountToday());
			tsSum.setThisMonth_CumulativeVisitorsCount(
					tsSum.getThisMonth_CumulativeVisitorsCount() + ts.getThisMonth_CumulativeVisitorsCount());
			// 当日新患数、累計新患数
			tsSum.setThisMonth_ShinkanCountToday(
					tsSum.getThisMonth_ShinkanCountToday() + ts.getThisMonth_ShinkanCountToday());
			tsSum.setThisMonth_CumulativeShinkanCount(
					tsSum.getThisMonth_CumulativeShinkanCount() + ts.getThisMonth_CumulativeShinkanCount());
			// 当日再診数、累計再診数
			tsSum.setThisMonth_SaishinCountToday(
					tsSum.getThisMonth_SaishinCountToday() + ts.getThisMonth_SaishinCountToday());
			tsSum.setThisMonth_CumulativeSaishinCount(
					tsSum.getThisMonth_CumulativeSaishinCount() + ts.getThisMonth_CumulativeSaishinCount());
			// 当日再来数、累計再来数
			tsSum.setThisMonth_SairaiCountToday(
					tsSum.getThisMonth_SairaiCountToday() + ts.getThisMonth_SairaiCountToday());
			tsSum.setThisMonth_CumulativeSairaiCount(
					tsSum.getThisMonth_CumulativeSairaiCount() + ts.getThisMonth_CumulativeSairaiCount());
			// 当日鍼灸保険数、累計鍼灸保険数
			tsSum.setThisMonth_ShinkyuCountToday(
					tsSum.getThisMonth_ShinkyuCountToday() + ts.getThisMonth_ShinkyuCountToday());
			tsSum.setThisMonth_CumulativeShinkyuCount(
					tsSum.getThisMonth_CumulativeShinkyuCount() + ts.getThisMonth_CumulativeShinkyuCount());
			// フリーパス購入本数
			if (ts.getThisMonth_FreePassCount() != null) {
				tsSum.setThisMonth_FreePassCount(tsSum.getThisMonth_FreePassCount() + ts.getThisMonth_FreePassCount());
			}
			// 月中来院数
			if (ts.getThisMonth_AverageVisitCount() != null) {
				tsSum.setThisMonth_AverageVisitCount(
						tsSum.getThisMonth_AverageVisitCount() + ts.getThisMonth_AverageVisitCount());
			}
			// 交通事故患者様数
			if (ts.getThisMonth_TrafficPatientCount() != null) {
				tsSum.setThisMonth_TrafficPatientCount(
						tsSum.getThisMonth_TrafficPatientCount() + ts.getThisMonth_TrafficPatientCount());
			}
			// 交通事故月中来院数
			if (ts.getThisMonth_AverageTrafficPatientVisitCount() != null) {
				tsSum.setThisMonth_AverageTrafficPatientVisitCount(tsSum.getThisMonth_AverageTrafficPatientVisitCount()
						+ ts.getThisMonth_AverageTrafficPatientVisitCount());
			}
			// 新患戻り人数
			if (ts.getThisMonth_RecurringAllCount() != null) {
				tsSum.setThisMonth_RecurringAllCount(
						tsSum.getThisMonth_RecurringAllCount() + ts.getThisMonth_RecurringAllCount());
			}
			// 新患２回目戻り人数
			if (ts.getThisMonth_SecondRecurringCount() != null) {
				tsSum.setThisMonth_SecondRecurringCount(
						tsSum.getThisMonth_SecondRecurringCount() + ts.getThisMonth_SecondRecurringCount());
			}
			// 新患５回目戻り人数
			if (ts.getThisMonth_FifthRecurringCount() != null) {
				tsSum.setThisMonth_FifthRecurringCount(
						tsSum.getThisMonth_FifthRecurringCount() + ts.getThisMonth_FifthRecurringCount());
			}
			// お試し人数
			if (ts.getThisMonth_OtameshiCount() != null) {
				tsSum.setThisMonth_OtameshiCount(tsSum.getThisMonth_OtameshiCount() + ts.getThisMonth_OtameshiCount());
			}
			// お試し新患人数
			if (ts.getThisMonth_OtameshiFirstRecurringCount() != null) {
				tsSum.setThisMonth_OtameshiFirstRecurringCount(tsSum.getThisMonth_OtameshiFirstRecurringCount()
						+ ts.getThisMonth_OtameshiFirstRecurringCount());
			}

			// 前日時点

			// 売上目標、目標差異
			if (ts.getCurrent_SalesTarget() != null) {
				tsSum.setCurrent_SalesTarget(tsSum.getCurrent_SalesTarget() + ts.getCurrent_SalesTarget());
			}
			if (ts.getCurrent_SalesTargetDiff() != null) {
				tsSum.setCurrent_SalesTargetDiff(tsSum.getCurrent_SalesTargetDiff() + ts.getCurrent_SalesTargetDiff());
			}

			// 先々週

			// 営業日数
			if (ts.getBeforeLastWeek_OperatingDays() != null) {
				tsSum.setBeforeLastWeek_OperatingDays(
						tsSum.getBeforeLastWeek_OperatingDays() + ts.getBeforeLastWeek_OperatingDays());
				if (beforeLastWeek_OperatinDayMax < ts.getBeforeLastWeek_OperatingDays()) {
					beforeLastWeek_OperatinDayMax = ts.getBeforeLastWeek_OperatingDays();
				}
			}
			// 売上目標、売上速報、目標差異
			if (ts.getBeforeLastWeek_SalesTarget() != null) {
				tsSum.setBeforeLastWeek_SalesTarget(
						tsSum.getBeforeLastWeek_SalesTarget() + ts.getBeforeLastWeek_SalesTarget());
			}
			if (ts.getBeforeLastWeek_PromptSalesReport() != null) {
				tsSum.setBeforeLastWeek_PromptSalesReport(
						tsSum.getBeforeLastWeek_PromptSalesReport() + ts.getBeforeLastWeek_PromptSalesReport());
			}
			if (ts.getBeforeLastWeek_SalesTargetDiff() != null) {
				tsSum.setBeforeLastWeek_SalesTargetDiff(
						tsSum.getBeforeLastWeek_SalesTargetDiff() + ts.getBeforeLastWeek_SalesTargetDiff());
			}
			// 当日窓口金額、累計窓口金額
			// if (ts.getBeforeLastWeek_SalesProceedsToday() != null) {
			// tsSum.setBeforeLastWeek_SalesProceedsToday(tsSum.getBeforeLastWeek_SalesProceedsToday()
			// + ts.getBeforeLastWeek_SalesProceedsToday());
			// }
			if (ts.getBeforeLastWeek_CumulativeSalesProceeds() != null) {
				tsSum.setBeforeLastWeek_CumulativeSalesProceeds(tsSum.getBeforeLastWeek_CumulativeSalesProceeds()
						+ ts.getBeforeLastWeek_CumulativeSalesProceeds());
			}
			// 当日総来院数、累計総来院数
			// if (ts.getBeforeLastWeek_VisitorsCountToday() != null) {
			// tsSum.setBeforeLastWeek_VisitorsCountToday(tsSum.getBeforeLastWeek_VisitorsCountToday()
			// + ts.getBeforeLastWeek_VisitorsCountToday());
			// }
			if (ts.getBeforeLastWeek_CumulativeVisitorsCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeVisitorsCount(tsSum.getBeforeLastWeek_CumulativeVisitorsCount()
						+ ts.getBeforeLastWeek_CumulativeVisitorsCount());
			}
			// 当日新患数、累計新患数
			// if (ts.getBeforeLastWeek_ShinkanCountToday() != null) {
			// tsSum.setBeforeLastWeek_ShinkanCountToday(tsSum.getBeforeLastWeek_ShinkanCountToday()
			// + ts.getBeforeLastWeek_ShinkanCountToday());
			// }
			if (ts.getBeforeLastWeek_CumulativeShinkanCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeShinkanCount(tsSum.getBeforeLastWeek_CumulativeShinkanCount()
						+ ts.getBeforeLastWeek_CumulativeShinkanCount());
			}
			// 当日再診数、累計再診数
			// if (ts.getBeforeLastWeek_SaishinCountToday() != null) {
			// tsSum.setBeforeLastWeek_SaishinCountToday(tsSum.getBeforeLastWeek_SaishinCountToday()
			// + ts.getBeforeLastWeek_SaishinCountToday());
			// }
			if (ts.getBeforeLastWeek_CumulativeSaishinCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeSaishinCount(tsSum.getBeforeLastWeek_CumulativeSaishinCount()
						+ ts.getBeforeLastWeek_CumulativeSaishinCount());
			}
			// 当日再来数、累計再来数
			// if (ts.getBeforeLastWeek_SairaiCountToday() != null) {
			// tsSum.setBeforeLastWeek_SairaiCountToday(tsSum.getBeforeLastWeek_SairaiCountToday()
			// + ts.getBeforeLastWeek_SairaiCountToday());
			// }
			if (ts.getBeforeLastWeek_CumulativeSairaiCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeSairaiCount(
						tsSum.getBeforeLastWeek_CumulativeSairaiCount() + ts.getBeforeLastWeek_CumulativeSairaiCount());
			}
			// 当日鍼灸保険数、累計鍼灸保険数
			// if (ts.getBeforeLastWeek_ShinkyuCountToday() != null) {
			// tsSum.setBeforeLastWeek_ShinkyuCountToday(tsSum.getBeforeLastWeek_ShinkyuCountToday()
			// + ts.getBeforeLastWeek_ShinkyuCountToday());
			// }
			if (ts.getBeforeLastWeek_CumulativeShinkyuCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeShinkyuCount(tsSum.getBeforeLastWeek_CumulativeShinkyuCount()
						+ ts.getBeforeLastWeek_CumulativeShinkyuCount());
			}
			// フリーパス購入本数
			if (ts.getBeforeLastWeek_FreePassCount() != null) {
				tsSum.setBeforeLastWeek_FreePassCount(
						tsSum.getBeforeLastWeek_FreePassCount() + ts.getBeforeLastWeek_FreePassCount());
			}
			// 月中来院数
			if (ts.getBeforeLastWeek_AverageVisitCount() != null) {
				tsSum.setBeforeLastWeek_AverageVisitCount(
						tsSum.getBeforeLastWeek_AverageVisitCount() + ts.getBeforeLastWeek_AverageVisitCount());
			}
			// 交通事故患者様数
			if (ts.getBeforeLastWeek_TrafficPatientCount() != null) {
				tsSum.setBeforeLastWeek_TrafficPatientCount(
						tsSum.getBeforeLastWeek_TrafficPatientCount() + ts.getBeforeLastWeek_TrafficPatientCount());
			}
			// 交通事故月中来院数
			if (ts.getBeforeLastWeek_AverageTrafficPatientVisitCount() != null) {
				tsSum.setBeforeLastWeek_AverageTrafficPatientVisitCount(
						tsSum.getBeforeLastWeek_AverageTrafficPatientVisitCount()
								+ ts.getBeforeLastWeek_AverageTrafficPatientVisitCount());
			}
			// 新患戻り人数
			if (ts.getBeforeLastWeek_RecurringAllCount() != null) {
				tsSum.setBeforeLastWeek_RecurringAllCount(
						tsSum.getBeforeLastWeek_RecurringAllCount() + ts.getBeforeLastWeek_RecurringAllCount());
			}
			// 新患２回目戻り人数
			if (ts.getBeforeLastWeek_SecondRecurringCount() != null) {
				tsSum.setBeforeLastWeek_SecondRecurringCount(
						tsSum.getBeforeLastWeek_SecondRecurringCount() + ts.getBeforeLastWeek_SecondRecurringCount());
			}
			// 新患５回目戻り人数
			if (ts.getBeforeLastWeek_FifthRecurringCount() != null) {
				tsSum.setBeforeLastWeek_FifthRecurringCount(
						tsSum.getBeforeLastWeek_FifthRecurringCount() + ts.getBeforeLastWeek_FifthRecurringCount());
			}
			// お試し人数
			if (ts.getBeforeLastWeek_OtameshiCount() != null) {
				tsSum.setBeforeLastWeek_OtameshiCount(
						tsSum.getBeforeLastWeek_OtameshiCount() + ts.getBeforeLastWeek_OtameshiCount());
			}
			// お試し新患人数
			if (ts.getBeforeLastWeek_OtameshiFirstRecurringCount() != null) {
				tsSum.setBeforeLastWeek_OtameshiFirstRecurringCount(
						tsSum.getBeforeLastWeek_OtameshiFirstRecurringCount()
								+ ts.getBeforeLastWeek_OtameshiFirstRecurringCount());
			}

			// 先週

			// 営業日数
			if (ts.getLastWeek_OperatingDays() != null) {
				tsSum.setLastWeek_OperatingDays(tsSum.getLastWeek_OperatingDays() + ts.getLastWeek_OperatingDays());
				if (lastWeek_OperatinDayMax < ts.getLastWeek_OperatingDays()) {
					lastWeek_OperatinDayMax = ts.getLastWeek_OperatingDays();
				}
			}
			// 売上目標、売上速報、目標差異
			if (ts.getLastWeek_SalesTarget() != null) {
				tsSum.setLastWeek_SalesTarget(tsSum.getLastWeek_SalesTarget() + ts.getLastWeek_SalesTarget());
			}
			if (ts.getLastWeek_PromptSalesReport() != null) {
				tsSum.setLastWeek_PromptSalesReport(
						tsSum.getLastWeek_PromptSalesReport() + ts.getLastWeek_PromptSalesReport());
			}
			if (ts.getLastWeek_SalesTargetDiff() != null) {
				tsSum.setLastWeek_SalesTargetDiff(
						tsSum.getLastWeek_SalesTargetDiff() + ts.getLastWeek_SalesTargetDiff());
			}
			// 当日窓口金額、累計窓口金額
			// if (ts.getLastWeek_SalesProceedsToday() != null) {
			// tsSum.setLastWeek_SalesProceedsToday(tsSum.getLastWeek_SalesProceedsToday()
			// + ts.getLastWeek_SalesProceedsToday());
			// }
			if (ts.getLastWeek_CumulativeSalesProceeds() != null) {
				tsSum.setLastWeek_CumulativeSalesProceeds(
						tsSum.getLastWeek_CumulativeSalesProceeds() + ts.getLastWeek_CumulativeSalesProceeds());
			}
			// 当日総来院数、累計総来院数
			// if (ts.getLastWeek_VisitorsCountToday() != null) {
			// tsSum.setLastWeek_VisitorsCountToday(tsSum.getLastWeek_VisitorsCountToday()
			// + ts.getLastWeek_VisitorsCountToday());
			// }
			if (ts.getLastWeek_CumulativeVisitorsCount() != null) {
				tsSum.setLastWeek_CumulativeVisitorsCount(
						tsSum.getLastWeek_CumulativeVisitorsCount() + ts.getLastWeek_CumulativeVisitorsCount());
			}
			// 当日新患数、累計新患数
			// if (ts.getLastWeek_ShinkanCountToday() != null) {
			// tsSum.setLastWeek_ShinkanCountToday(tsSum.getLastWeek_ShinkanCountToday()
			// + ts.getLastWeek_ShinkanCountToday());
			// }
			if (ts.getLastWeek_CumulativeShinkanCount() != null) {
				tsSum.setLastWeek_CumulativeShinkanCount(
						tsSum.getLastWeek_CumulativeShinkanCount() + ts.getLastWeek_CumulativeShinkanCount());
			}
			// 当日再診数、累計再診数
			// if (ts.getLastWeek_SaishinCountToday() != null) {
			// tsSum.setLastWeek_SaishinCountToday(tsSum.getLastWeek_SaishinCountToday()
			// + ts.getLastWeek_SaishinCountToday());
			// }
			if (ts.getLastWeek_CumulativeSaishinCount() != null) {
				tsSum.setLastWeek_CumulativeSaishinCount(
						tsSum.getLastWeek_CumulativeSaishinCount() + ts.getLastWeek_CumulativeSaishinCount());
			}
			// 当日再来数、累計再来数
			// if (ts.getLastWeek_SairaiCountToday() != null) {
			// tsSum.setLastWeek_SairaiCountToday(tsSum.getLastWeek_SairaiCountToday()
			// + ts.getLastWeek_SairaiCountToday());
			// }
			if (ts.getLastWeek_CumulativeSairaiCount() != null) {
				tsSum.setLastWeek_CumulativeSairaiCount(
						tsSum.getLastWeek_CumulativeSairaiCount() + ts.getLastWeek_CumulativeSairaiCount());
			}
			// 当日鍼灸保険数、累計鍼灸保険数
			// if (ts.getLastWeek_ShinkyuCountToday() != null) {
			// tsSum.setLastWeek_ShinkyuCountToday(tsSum.getLastWeek_ShinkyuCountToday()
			// + ts.getLastWeek_ShinkyuCountToday());
			// }
			if (ts.getLastWeek_CumulativeShinkyuCount() != null) {
				tsSum.setLastWeek_CumulativeShinkyuCount(
						tsSum.getLastWeek_CumulativeShinkyuCount() + ts.getLastWeek_CumulativeShinkyuCount());
			}
			// フリーパス購入本数
			if (ts.getLastWeek_FreePassCount() != null) {
				tsSum.setLastWeek_FreePassCount(tsSum.getLastWeek_FreePassCount() + ts.getLastWeek_FreePassCount());
			}
			// 月中来院数
			if (ts.getLastWeek_AverageVisitCount() != null) {
				tsSum.setLastWeek_AverageVisitCount(
						tsSum.getLastWeek_AverageVisitCount() + ts.getLastWeek_AverageVisitCount());
			}
			// 交通事故患者様数
			if (ts.getLastWeek_TrafficPatientCount() != null) {
				tsSum.setLastWeek_TrafficPatientCount(
						tsSum.getLastWeek_TrafficPatientCount() + ts.getLastWeek_TrafficPatientCount());
			}
			// 交通事故月中来院数
			if (ts.getLastWeek_AverageTrafficPatientVisitCount() != null) {
				tsSum.setLastWeek_AverageTrafficPatientVisitCount(tsSum.getLastWeek_AverageTrafficPatientVisitCount()
						+ ts.getLastWeek_AverageTrafficPatientVisitCount());
			}
			// 新患戻り人数
			if (ts.getLastWeek_RecurringAllCount() != null) {
				tsSum.setLastWeek_RecurringAllCount(
						tsSum.getLastWeek_RecurringAllCount() + ts.getLastWeek_RecurringAllCount());
			}
			// 新患２回目戻り人数
			if (ts.getLastWeek_SecondRecurringCount() != null) {
				tsSum.setLastWeek_SecondRecurringCount(
						tsSum.getLastWeek_SecondRecurringCount() + ts.getLastWeek_SecondRecurringCount());
			}
			// 新患５回目戻り人数
			if (ts.getLastWeek_FifthRecurringCount() != null) {
				tsSum.setLastWeek_FifthRecurringCount(
						tsSum.getLastWeek_FifthRecurringCount() + ts.getLastWeek_FifthRecurringCount());
			}
			// お試し人数
			if (ts.getLastWeek_OtameshiCount() != null) {
				tsSum.setLastWeek_OtameshiCount(tsSum.getLastWeek_OtameshiCount() + ts.getLastWeek_OtameshiCount());
			}
			// お試し新患人数
			if (ts.getLastWeek_OtameshiFirstRecurringCount() != null) {
				tsSum.setLastWeek_OtameshiFirstRecurringCount(
						tsSum.getLastWeek_OtameshiFirstRecurringCount() + ts.getLastWeek_OtameshiFirstRecurringCount());
			}

			// 前月

			// 営業日数
			if (ts.getLastMonth_OperatingDays() != null) {
				tsSum.setLastMonth_OperatingDays(tsSum.getLastMonth_OperatingDays() + ts.getLastMonth_OperatingDays());
				if (lastMonth_OperatinDayMax < ts.getLastMonth_OperatingDays()) {
					lastMonth_OperatinDayMax = ts.getLastMonth_OperatingDays();
				}
			}
			// 売上目標、売上速報、目標差異
			if (ts.getLastMonth_SalesTarget() != null) {
				tsSum.setLastMonth_SalesTarget(tsSum.getLastMonth_SalesTarget() + ts.getLastMonth_SalesTarget());
			}
			if (ts.getLastMonth_PromptSalesReport() != null) {
				tsSum.setLastMonth_PromptSalesReport(
						tsSum.getLastMonth_PromptSalesReport() + ts.getLastMonth_PromptSalesReport());
			}
			if (ts.getLastMonth_SalesTargetDiff() != null) {
				tsSum.setLastMonth_SalesTargetDiff(
						tsSum.getLastMonth_SalesTargetDiff() + ts.getLastMonth_SalesTargetDiff());
			}
			// 当日窓口金額、累計窓口金額
			// if (ts.getLastMonth_SalesProceedsToday() != null) {
			// tsSum.setLastMonth_SalesProceedsToday(tsSum.getLastMonth_SalesProceedsToday()
			// + ts.getLastMonth_SalesProceedsToday());
			// }
			if (ts.getLastMonth_CumulativeSalesProceeds() != null) {
				tsSum.setLastMonth_CumulativeSalesProceeds(
						tsSum.getLastMonth_CumulativeSalesProceeds() + ts.getLastMonth_CumulativeSalesProceeds());
			}
			// 当日総来院数、累計総来院数
			// if (ts.getLastMonth_VisitorsCountToday() != null) {
			// tsSum.setLastMonth_VisitorsCountToday(tsSum.getLastMonth_VisitorsCountToday()
			// + ts.getLastMonth_VisitorsCountToday());
			// }
			if (ts.getLastMonth_CumulativeVisitorsCount() != null) {
				tsSum.setLastMonth_CumulativeVisitorsCount(
						tsSum.getLastMonth_CumulativeVisitorsCount() + ts.getLastMonth_CumulativeVisitorsCount());
			}
			// 当日新患数、累計新患数
			// if (ts.getLastMonth_ShinkanCountToday() != null) {
			// tsSum.setLastMonth_ShinkanCountToday(tsSum.getLastMonth_ShinkanCountToday()
			// + ts.getLastMonth_ShinkanCountToday());
			// }
			if (ts.getLastMonth_CumulativeShinkanCount() != null) {
				tsSum.setLastMonth_CumulativeShinkanCount(
						tsSum.getLastMonth_CumulativeShinkanCount() + ts.getLastMonth_CumulativeShinkanCount());
			}
			// 当日再診数、累計再診数
			// if (ts.getLastMonth_SaishinCountToday() != null) {
			// tsSum.setLastMonth_SaishinCountToday(tsSum.getLastMonth_SaishinCountToday()
			// + ts.getLastMonth_SaishinCountToday());
			// }
			if (ts.getLastMonth_CumulativeSaishinCount() != null) {
				tsSum.setLastMonth_CumulativeSaishinCount(
						tsSum.getLastMonth_CumulativeSaishinCount() + ts.getLastMonth_CumulativeSaishinCount());
			}
			// 当日再来数、累計再来数
			// if (ts.getLastMonth_SairaiCountToday() != null) {
			// tsSum.setLastMonth_SairaiCountToday(tsSum.getLastMonth_SairaiCountToday()
			// + ts.getLastMonth_SairaiCountToday());
			// }
			if (ts.getLastMonth_CumulativeSairaiCount() != null) {
				tsSum.setLastMonth_CumulativeSairaiCount(
						tsSum.getLastMonth_CumulativeSairaiCount() + ts.getLastMonth_CumulativeSairaiCount());
			}
			// 当日鍼灸保険数、累計鍼灸保険数
			// if (ts.getLastMonth_ShinkyuCountToday() != null) {
			// tsSum.setLastMonth_ShinkyuCountToday(tsSum.getLastMonth_ShinkyuCountToday()
			// + ts.getLastMonth_ShinkyuCountToday());
			/// }
			if (ts.getLastMonth_CumulativeShinkyuCount() != null) {
				tsSum.setLastMonth_CumulativeShinkyuCount(
						tsSum.getLastMonth_CumulativeShinkyuCount() + ts.getLastMonth_CumulativeShinkyuCount());
			}
			// フリーパス購入本数
			if (ts.getLastMonth_FreePassCount() != null) {
				tsSum.setLastMonth_FreePassCount(tsSum.getLastMonth_FreePassCount() + ts.getLastMonth_FreePassCount());
			}
			// 月中来院数
			if (ts.getLastMonth_AverageVisitCount() != null) {
				tsSum.setLastMonth_AverageVisitCount(
						tsSum.getLastMonth_AverageVisitCount() + ts.getLastMonth_AverageVisitCount());
			}
			// 交通事故患者様数
			if (ts.getLastMonth_TrafficPatientCount() != null) {
				tsSum.setLastMonth_TrafficPatientCount(
						tsSum.getLastMonth_TrafficPatientCount() + ts.getLastMonth_TrafficPatientCount());
			}
			// 交通事故月中来院数
			if (ts.getLastMonth_AverageTrafficPatientVisitCount() != null) {
				tsSum.setLastMonth_AverageTrafficPatientVisitCount(tsSum.getLastMonth_AverageTrafficPatientVisitCount()
						+ ts.getLastMonth_AverageTrafficPatientVisitCount());
			}
			// 新患戻り人数
			if (ts.getLastMonth_RecurringAllCount() != null) {
				tsSum.setLastMonth_RecurringAllCount(
						tsSum.getLastMonth_RecurringAllCount() + ts.getLastMonth_RecurringAllCount());
			}
			// 新患２回目戻り人数
			if (ts.getLastMonth_SecondRecurringCount() != null) {
				tsSum.setLastMonth_SecondRecurringCount(
						tsSum.getLastMonth_SecondRecurringCount() + ts.getLastMonth_SecondRecurringCount());
			}
			// 新患５回目戻り人数
			if (ts.getLastMonth_FifthRecurringCount() != null) {
				tsSum.setLastMonth_FifthRecurringCount(
						tsSum.getLastMonth_FifthRecurringCount() + ts.getLastMonth_FifthRecurringCount());
			}
			// お試し人数
			if (ts.getLastMonth_OtameshiCount() != null) {
				tsSum.setLastMonth_OtameshiCount(tsSum.getLastMonth_OtameshiCount() + ts.getLastMonth_OtameshiCount());
			}
			// お試し新患人数
			if (ts.getLastMonth_OtameshiFirstRecurringCount() != null) {
				tsSum.setLastMonth_OtameshiFirstRecurringCount(tsSum.getLastMonth_OtameshiFirstRecurringCount()
						+ ts.getLastMonth_OtameshiFirstRecurringCount());
			}

			// 前月同日

			// 売上速報
			if (ts.getLastMonthSame_PromptSalesReport() != null) {
				tsSum.setLastMonthSame_PromptSalesReport(
						tsSum.getLastMonthSame_PromptSalesReport() + ts.getLastMonthSame_PromptSalesReport());
			}

			// 前年同月

			// 営業日数
			if (ts.getYearAgoMonth_OperatingDays() != null) {
				tsSum.setYearAgoMonth_OperatingDays(
						tsSum.getYearAgoMonth_OperatingDays() + ts.getYearAgoMonth_OperatingDays());
				if (yearAgoMonth_OperatinDayMax < ts.getYearAgoMonth_OperatingDays()) {
					yearAgoMonth_OperatinDayMax = ts.getYearAgoMonth_OperatingDays();
				}
			}
			// 売上目標、売上速報、目標差異
			if (ts.getYearAgoMonth_SalesTarget() != null) {
				tsSum.setYearAgoMonth_SalesTarget(
						tsSum.getYearAgoMonth_SalesTarget() + ts.getYearAgoMonth_SalesTarget());
			}
			if (ts.getYearAgoMonth_PromptSalesReport() != null) {
				tsSum.setYearAgoMonth_PromptSalesReport(
						tsSum.getYearAgoMonth_PromptSalesReport() + ts.getYearAgoMonth_PromptSalesReport());
			}
			if (ts.getYearAgoMonth_SalesTargetDiff() != null) {
				tsSum.setYearAgoMonth_SalesTargetDiff(
						tsSum.getYearAgoMonth_SalesTargetDiff() + ts.getYearAgoMonth_SalesTargetDiff());
			}
			// 当日窓口金額、累計窓口金額
			// if (ts.getYearAgoMonth_SalesProceedsToday() != null) {
			// tsSum.setYearAgoMonth_SalesProceedsToday(tsSum.getYearAgoMonth_SalesProceedsToday()
			// + ts.getYearAgoMonth_SalesProceedsToday());
			// }
			if (ts.getYearAgoMonth_CumulativeSalesProceeds() != null) {
				tsSum.setYearAgoMonth_CumulativeSalesProceeds(
						tsSum.getYearAgoMonth_CumulativeSalesProceeds() + ts.getYearAgoMonth_CumulativeSalesProceeds());
			}
			// 当日総来院数、累計総来院数
			// if (ts.getYearAgoMonth_VisitorsCountToday() != null) {
			// tsSum.setYearAgoMonth_VisitorsCountToday(tsSum.getYearAgoMonth_VisitorsCountToday()
			// + ts.getYearAgoMonth_VisitorsCountToday());
			// }
			if (ts.getYearAgoMonth_CumulativeVisitorsCount() != null) {
				tsSum.setYearAgoMonth_CumulativeVisitorsCount(
						tsSum.getYearAgoMonth_CumulativeVisitorsCount() + ts.getYearAgoMonth_CumulativeVisitorsCount());
			}
			// 当日新患数、累計新患数
			// if (ts.getYearAgoMonth_ShinkanCountToday() != null) {
			// tsSum.setYearAgoMonth_ShinkanCountToday(tsSum.getYearAgoMonth_ShinkanCountToday()
			// + ts.getYearAgoMonth_ShinkanCountToday());
			// }
			if (ts.getYearAgoMonth_CumulativeShinkanCount() != null) {
				tsSum.setYearAgoMonth_CumulativeShinkanCount(
						tsSum.getYearAgoMonth_CumulativeShinkanCount() + ts.getYearAgoMonth_CumulativeShinkanCount());
			}
			// 当日再診数、累計再診数
			// if (ts.getYearAgoMonth_SaishinCountToday() != null) {
			// tsSum.setYearAgoMonth_SaishinCountToday(tsSum.getYearAgoMonth_SaishinCountToday()
			// + ts.getYearAgoMonth_SaishinCountToday());
			// }
			if (ts.getYearAgoMonth_CumulativeSaishinCount() != null) {
				tsSum.setYearAgoMonth_CumulativeSaishinCount(
						tsSum.getYearAgoMonth_CumulativeSaishinCount() + ts.getYearAgoMonth_CumulativeSaishinCount());
			}
			// 当日再来数、累計再来数
			// if (ts.getYearAgoMonth_SairaiCountToday() != null) {
			// tsSum.setYearAgoMonth_SairaiCountToday(tsSum.getYearAgoMonth_SairaiCountToday()
			// + ts.getYearAgoMonth_SairaiCountToday());
			// }
			if (ts.getYearAgoMonth_CumulativeSairaiCount() != null) {
				tsSum.setYearAgoMonth_CumulativeSairaiCount(
						tsSum.getYearAgoMonth_CumulativeSairaiCount() + ts.getYearAgoMonth_CumulativeSairaiCount());
			}
			// 当日鍼灸保険数、累計鍼灸保険数
			// if (ts.getYearAgoMonth_ShinkyuCountToday() != null) {
			// tsSum.setYearAgoMonth_ShinkyuCountToday(tsSum.getYearAgoMonth_ShinkyuCountToday()
			// + ts.getYearAgoMonth_ShinkyuCountToday());
			// }
			if (ts.getYearAgoMonth_CumulativeShinkyuCount() != null) {
				tsSum.setYearAgoMonth_CumulativeShinkyuCount(
						tsSum.getYearAgoMonth_CumulativeShinkyuCount() + ts.getYearAgoMonth_CumulativeShinkyuCount());
			}
			// フリーパス購入本数
			if (ts.getYearAgoMonth_FreePassCount() != null) {
				tsSum.setYearAgoMonth_FreePassCount(
						tsSum.getYearAgoMonth_FreePassCount() + ts.getYearAgoMonth_FreePassCount());
			}
			// 月中来院数
			if (ts.getYearAgoMonth_AverageVisitCount() != null) {
				tsSum.setYearAgoMonth_AverageVisitCount(
						tsSum.getYearAgoMonth_AverageVisitCount() + ts.getYearAgoMonth_AverageVisitCount());
			}
			// 交通事故患者様数
			if (ts.getYearAgoMonth_TrafficPatientCount() != null) {
				tsSum.setYearAgoMonth_TrafficPatientCount(
						tsSum.getYearAgoMonth_TrafficPatientCount() + ts.getYearAgoMonth_TrafficPatientCount());
			}
			// 交通事故月中来院数
			if (ts.getYearAgoMonth_AverageTrafficPatientVisitCount() != null) {
				tsSum.setYearAgoMonth_AverageTrafficPatientVisitCount(
						tsSum.getYearAgoMonth_AverageTrafficPatientVisitCount()
								+ ts.getYearAgoMonth_AverageTrafficPatientVisitCount());
			}
			// 新患戻り人数
			if (ts.getYearAgoMonth_RecurringAllCount() != null) {
				tsSum.setYearAgoMonth_RecurringAllCount(
						tsSum.getYearAgoMonth_RecurringAllCount() + ts.getYearAgoMonth_RecurringAllCount());
			}
			// 新患２回目戻り人数
			if (ts.getYearAgoMonth_SecondRecurringCount() != null) {
				tsSum.setYearAgoMonth_SecondRecurringCount(
						tsSum.getYearAgoMonth_SecondRecurringCount() + ts.getYearAgoMonth_SecondRecurringCount());
			}
			// 新患５回目戻り人数
			if (ts.getYearAgoMonth_FifthRecurringCount() != null) {
				tsSum.setYearAgoMonth_FifthRecurringCount(
						tsSum.getYearAgoMonth_FifthRecurringCount() + ts.getYearAgoMonth_FifthRecurringCount());
			}
			// お試し人数
			if (ts.getYearAgoMonth_OtameshiCount() != null) {
				tsSum.setYearAgoMonth_OtameshiCount(
						tsSum.getYearAgoMonth_OtameshiCount() + ts.getYearAgoMonth_OtameshiCount());
			}
			// お試し新患人数
			if (ts.getYearAgoMonth_OtameshiFirstRecurringCount() != null) {
				tsSum.setYearAgoMonth_OtameshiFirstRecurringCount(tsSum.getYearAgoMonth_OtameshiFirstRecurringCount()
						+ ts.getYearAgoMonth_OtameshiFirstRecurringCount());
			}
		}

		// 戻り率を計算
		// 今月
		// お試し新患戻り率
		if (0 != tsSum.getThisMonth_OtameshiCount())
			tsSum.setThisMonth_FirstRecurringRate(
					tsSum.getThisMonth_OtameshiFirstRecurringCount() * 100 / tsSum.getThisMonth_OtameshiCount());
		// 新患２回目戻り率
		if (0 != tsSum.getThisMonth_RecurringAllCount())
			tsSum.setThisMonth_SecondRecurringRate(
					tsSum.getThisMonth_SecondRecurringCount() * 100 / tsSum.getThisMonth_RecurringAllCount());
		// 新患５回目戻り率
		if (0 != tsSum.getThisMonth_RecurringAllCount())
			tsSum.setThisMonth_FifthRecurringRate(
					tsSum.getThisMonth_FifthRecurringCount() * 100 / tsSum.getThisMonth_RecurringAllCount());

		// 先先週
		// お試し新患戻り率
		if (0 != tsSum.getBeforeLastWeek_OtameshiCount())
			tsSum.setBeforeLastWeek_FirstRecurringRate(tsSum.getBeforeLastWeek_OtameshiFirstRecurringCount() * 100
					/ tsSum.getBeforeLastWeek_OtameshiCount());
		// 新患２回目戻り率
		if (0 != tsSum.getBeforeLastWeek_RecurringAllCount())
			tsSum.setBeforeLastWeek_SecondRecurringRate(
					tsSum.getBeforeLastWeek_SecondRecurringCount() * 100 / tsSum.getBeforeLastWeek_RecurringAllCount());
		// 新患５回目戻り率
		if (0 != tsSum.getBeforeLastWeek_RecurringAllCount())
			tsSum.setBeforeLastWeek_FifthRecurringRate(
					tsSum.getBeforeLastWeek_FifthRecurringCount() * 100 / tsSum.getBeforeLastWeek_RecurringAllCount());

		// 先週
		// お試し新患戻り率
		if (0 != tsSum.getLastWeek_OtameshiCount())
			tsSum.setLastWeek_FirstRecurringRate(
					tsSum.getLastWeek_OtameshiFirstRecurringCount() * 100 / tsSum.getLastWeek_OtameshiCount());
		// 新患２回目戻り率
		if (0 != tsSum.getLastWeek_RecurringAllCount())
			tsSum.setLastWeek_SecondRecurringRate(
					tsSum.getLastWeek_SecondRecurringCount() * 100 / tsSum.getLastWeek_RecurringAllCount());
		// 新患５回目戻り率
		if (0 != tsSum.getLastWeek_RecurringAllCount())
			tsSum.setLastWeek_FifthRecurringRate(
					tsSum.getLastWeek_FifthRecurringCount() * 100 / tsSum.getLastWeek_RecurringAllCount());

		// 先月
		// お試し新患戻り率
		if (0 != tsSum.getLastMonth_OtameshiCount())
			tsSum.setLastMonth_FirstRecurringRate(
					tsSum.getLastMonth_OtameshiFirstRecurringCount() * 100 / tsSum.getLastMonth_OtameshiCount());
		// 新患２回目戻り率
		if (0 != tsSum.getLastMonth_RecurringAllCount())
			tsSum.setLastMonth_SecondRecurringRate(
					tsSum.getLastMonth_SecondRecurringCount() * 100 / tsSum.getLastMonth_RecurringAllCount());
		// 新患５回目戻り率
		if (0 != tsSum.getLastMonth_RecurringAllCount())
			tsSum.setLastMonth_FifthRecurringRate(
					tsSum.getLastMonth_FifthRecurringCount() * 100 / tsSum.getLastMonth_RecurringAllCount());

		// 前年同月
		// お試し新患戻り率
		if (0 != tsSum.getYearAgoMonth_OtameshiCount())
			tsSum.setYearAgoMonth_FirstRecurringRate(
					tsSum.getYearAgoMonth_OtameshiFirstRecurringCount() * 100 / tsSum.getYearAgoMonth_OtameshiCount());
		// 新患２回目戻り率
		if (0 != tsSum.getYearAgoMonth_RecurringAllCount())
			tsSum.setYearAgoMonth_SecondRecurringRate(
					tsSum.getYearAgoMonth_SecondRecurringCount() * 100 / tsSum.getYearAgoMonth_RecurringAllCount());
		// 新患５回目戻り率
		if (0 != tsSum.getYearAgoMonth_RecurringAllCount())
			tsSum.setYearAgoMonth_FifthRecurringRate(
					tsSum.getYearAgoMonth_FifthRecurringCount() * 100 / tsSum.getYearAgoMonth_RecurringAllCount());

		// 選択合計の目標達成率
		// 今月
		if (tsSum.getThisMonth_SalesTarget() > 0) {
			tsSum.setThisMonth_TargetGrowthRate(
					tsSum.getThisMonth_PromptSalesReport() * 100F / tsSum.getThisMonth_SalesTarget());
		}
		// 前日時点
		if (tsSum.getCurrent_SalesTarget() > 0) {
			tsSum.setCurrent_TargetGrowthRate(
					tsSum.getThisMonth_PromptSalesReport() * 100F / tsSum.getCurrent_SalesTarget());
		}
		// 先々週
		if (tsSum.getBeforeLastWeek_SalesTarget() > 0) {
			tsSum.setBeforeLastWeek_TargetGrowthRate(
					tsSum.getBeforeLastWeek_PromptSalesReport() * 100F / tsSum.getBeforeLastWeek_SalesTarget());
		}
		// 先週
		if (tsSum.getLastWeek_SalesTarget() > 0) {
			tsSum.setLastWeek_TargetGrowthRate(
					tsSum.getLastWeek_PromptSalesReport() * 100F / tsSum.getLastWeek_SalesTarget());
		}
		// 前月
		if (tsSum.getLastMonth_SalesTarget() > 0) {
			tsSum.setLastMonth_TargetGrowthRate(
					tsSum.getLastMonth_PromptSalesReport() * 100F / tsSum.getLastMonth_SalesTarget());
		}
		// 前年同月
		if (tsSum.getYearAgoMonth_SalesTarget() > 0) {
			tsSum.setYearAgoMonth_TargetGrowthRate(
					tsSum.getYearAgoMonth_PromptSalesReport() * 100F / tsSum.getYearAgoMonth_SalesTarget());
		}

		// 選択店舗の最大営業日で平均を計算する

		// 今月
		if (thisMonth_OperatinDayMax > 0) {
			// 窓口金額平均
			tsSum.setThisMonth_AverageSalesProceeds(
					tsSum.getThisMonth_CumulativeSalesProceeds() / thisMonth_OperatinDayMax);
			// 総来院数平均
			tsSum.setThisMonth_AverageVisitorsCount(
					Float.valueOf(tsSum.getThisMonth_CumulativeVisitorsCount()) / thisMonth_OperatinDayMax);
			// 新患数平均
			tsSum.setThisMonth_AverageShinkanCount(
					Float.valueOf(tsSum.getThisMonth_CumulativeShinkanCount()) / thisMonth_OperatinDayMax);
			// 再診数平均
			tsSum.setThisMonth_AverageSaishinCount(
					Float.valueOf(tsSum.getThisMonth_CumulativeSaishinCount()) / thisMonth_OperatinDayMax);
			// 再来数平均
			tsSum.setThisMonth_AverageSairaiCount(
					Float.valueOf(tsSum.getThisMonth_CumulativeSairaiCount()) / thisMonth_OperatinDayMax);
			// 鍼灸保険数平均
			tsSum.setThisMonth_AverageShinkyuCount(
					Float.valueOf(tsSum.getThisMonth_CumulativeShinkyuCount()) / thisMonth_OperatinDayMax);
		} else {
			// 窓口金額平均
			tsSum.setThisMonth_AverageSalesProceeds(0L);
			// 総来院数平均
			tsSum.setThisMonth_AverageVisitorsCount(0.0F);
			// 新患数平均
			tsSum.setThisMonth_AverageShinkanCount(0.0F);
			// 再診数平均
			tsSum.setThisMonth_AverageSaishinCount(0.0F);
			// 再来数平均
			tsSum.setThisMonth_AverageSairaiCount(0.0F);
			// 鍼灸保険数平均
			tsSum.setThisMonth_AverageShinkyuCount(0.0F);
		}

		// 先々週
		if (beforeLastWeek_OperatinDayMax > 0) {
			// 窓口金額平均
			tsSum.setBeforeLastWeek_AverageSalesProceeds(
					tsSum.getBeforeLastWeek_CumulativeSalesProceeds() / beforeLastWeek_OperatinDayMax);
			// 総来院数平均
			tsSum.setBeforeLastWeek_AverageVisitorsCount(
					Float.valueOf(tsSum.getBeforeLastWeek_CumulativeVisitorsCount()) / beforeLastWeek_OperatinDayMax);
			// 新患数平均
			tsSum.setBeforeLastWeek_AverageShinkanCount(
					Float.valueOf(tsSum.getBeforeLastWeek_CumulativeShinkanCount()) / beforeLastWeek_OperatinDayMax);
			// 再診数平均
			tsSum.setBeforeLastWeek_AverageSaishinCount(
					Float.valueOf(tsSum.getBeforeLastWeek_CumulativeSaishinCount()) / beforeLastWeek_OperatinDayMax);
			// 再来数平均
			tsSum.setBeforeLastWeek_AverageSairaiCount(
					Float.valueOf(tsSum.getBeforeLastWeek_CumulativeSairaiCount()) / beforeLastWeek_OperatinDayMax);
			// 鍼灸保険数平均
			tsSum.setBeforeLastWeek_AverageShinkyuCount(
					Float.valueOf(tsSum.getBeforeLastWeek_CumulativeShinkyuCount()) / beforeLastWeek_OperatinDayMax);
		} else {
			// 窓口金額平均
			tsSum.setBeforeLastWeek_AverageSalesProceeds(0L);
			// 総来院数平均
			tsSum.setBeforeLastWeek_AverageVisitorsCount(0.0F);
			// 新患数平均
			tsSum.setBeforeLastWeek_AverageShinkanCount(0.0F);
			// 再診数平均
			tsSum.setBeforeLastWeek_AverageSaishinCount(0.0F);
			// 再来数平均
			tsSum.setBeforeLastWeek_AverageSairaiCount(0.0F);
			// 鍼灸保険数平均
			tsSum.setBeforeLastWeek_AverageShinkyuCount(0.0F);
		}

		// 先週
		if (lastWeek_OperatinDayMax > 0) {
			// 窓口金額平均
			tsSum.setLastWeek_AverageSalesProceeds(
					tsSum.getLastWeek_CumulativeSalesProceeds() / lastWeek_OperatinDayMax);
			// 総来院数平均
			tsSum.setLastWeek_AverageVisitorsCount(
					Float.valueOf(tsSum.getLastWeek_CumulativeVisitorsCount()) / lastWeek_OperatinDayMax);
			// 新患数平均
			tsSum.setLastWeek_AverageShinkanCount(
					Float.valueOf(tsSum.getLastWeek_CumulativeShinkanCount()) / lastWeek_OperatinDayMax);
			// 再診数平均
			tsSum.setLastWeek_AverageSaishinCount(
					Float.valueOf(tsSum.getLastWeek_CumulativeSaishinCount()) / lastWeek_OperatinDayMax);
			// 再来数平均
			tsSum.setLastWeek_AverageSairaiCount(
					Float.valueOf(tsSum.getLastWeek_CumulativeSairaiCount()) / lastWeek_OperatinDayMax);
			// 鍼灸保険数平均
			tsSum.setLastWeek_AverageShinkyuCount(
					Float.valueOf(tsSum.getLastWeek_CumulativeShinkyuCount()) / lastWeek_OperatinDayMax);
		} else {
			// 窓口金額平均
			tsSum.setLastWeek_AverageSalesProceeds(0L);
			// 総来院数平均
			tsSum.setLastWeek_AverageVisitorsCount(0.0F);
			// 新患数平均
			tsSum.setLastWeek_AverageShinkanCount(0.0F);
			// 再診数平均
			tsSum.setLastWeek_AverageSaishinCount(0.0F);
			// 再来数平均
			tsSum.setLastWeek_AverageSairaiCount(0.0F);
			// 鍼灸保険数平均
			tsSum.setLastWeek_AverageShinkyuCount(0.0F);
		}

		// 前月
		if (lastMonth_OperatinDayMax > 0) {
			// 窓口金額平均
			tsSum.setLastMonth_AverageSalesProceeds(
					tsSum.getLastMonth_CumulativeSalesProceeds() / lastMonth_OperatinDayMax);
			// 総来院数平均
			tsSum.setLastMonth_AverageVisitorsCount(
					Float.valueOf(tsSum.getLastMonth_CumulativeVisitorsCount()) / lastMonth_OperatinDayMax);
			// 新患数平均
			tsSum.setLastMonth_AverageShinkanCount(
					Float.valueOf(tsSum.getLastMonth_CumulativeShinkanCount()) / lastMonth_OperatinDayMax);
			// 再診数平均
			tsSum.setLastMonth_AverageSaishinCount(
					Float.valueOf(tsSum.getLastMonth_CumulativeSaishinCount()) / lastMonth_OperatinDayMax);
			// 再来数平均
			tsSum.setLastMonth_AverageSairaiCount(
					Float.valueOf(tsSum.getLastMonth_CumulativeSairaiCount()) / lastMonth_OperatinDayMax);
			// 鍼灸保険数平均
			tsSum.setLastMonth_AverageShinkyuCount(
					Float.valueOf(tsSum.getLastMonth_CumulativeShinkyuCount()) / lastMonth_OperatinDayMax);
		} else {
			// 窓口金額平均
			tsSum.setLastMonth_AverageSalesProceeds(0L);
			// 総来院数平均
			tsSum.setLastMonth_AverageVisitorsCount(0.0F);
			// 新患数平均
			tsSum.setLastMonth_AverageShinkanCount(0.0F);
			// 再診数平均
			tsSum.setLastMonth_AverageSaishinCount(0.0F);
			// 再来数平均
			tsSum.setLastMonth_AverageSairaiCount(0.0F);
			// 鍼灸保険数平均
			tsSum.setLastMonth_AverageShinkyuCount(0.0F);
		}

		// 前年同月
		if (yearAgoMonth_OperatinDayMax > 0) {
			// 窓口金額平均
			tsSum.setYearAgoMonth_AverageSalesProceeds(
					tsSum.getYearAgoMonth_CumulativeSalesProceeds() / yearAgoMonth_OperatinDayMax);
			// 総来院数平均
			tsSum.setYearAgoMonth_AverageVisitorsCount(
					Float.valueOf(tsSum.getYearAgoMonth_CumulativeVisitorsCount()) / yearAgoMonth_OperatinDayMax);
			// 新患数平均
			tsSum.setYearAgoMonth_AverageShinkanCount(
					Float.valueOf(tsSum.getYearAgoMonth_CumulativeShinkanCount()) / yearAgoMonth_OperatinDayMax);
			// 再診数平均
			tsSum.setYearAgoMonth_AverageSaishinCount(
					Float.valueOf(tsSum.getYearAgoMonth_CumulativeSaishinCount()) / yearAgoMonth_OperatinDayMax);
			// 再来数平均
			tsSum.setYearAgoMonth_AverageSairaiCount(
					Float.valueOf(tsSum.getYearAgoMonth_CumulativeSairaiCount()) / yearAgoMonth_OperatinDayMax);
			// 鍼灸保険数平均
			tsSum.setYearAgoMonth_AverageShinkyuCount(
					Float.valueOf(tsSum.getYearAgoMonth_CumulativeShinkyuCount()) / yearAgoMonth_OperatinDayMax);
		} else {
			// 窓口金額平均
			tsSum.setYearAgoMonth_AverageSalesProceeds(0L);
			// 総来院数平均
			tsSum.setYearAgoMonth_AverageVisitorsCount(0.0F);
			// 新患数平均
			tsSum.setYearAgoMonth_AverageShinkanCount(0.0F);
			// 再診数平均
			tsSum.setYearAgoMonth_AverageSaishinCount(0.0F);
			// 再来数平均
			tsSum.setYearAgoMonth_AverageSairaiCount(0.0F);
			// 鍼灸保険数平均
			tsSum.setYearAgoMonth_AverageShinkyuCount(0.0F);
		}

		// 当日総来院数、累計総来院数、総来院数平均の選択店舗平均
		int officeCnt = page.allDataCnt - 1;
		if (officeCnt > 0 && tsSum.getThisMonth_VisitorsCountToday() != null) {
			tsSum.setThisMonth_VisitorsCountTodayOfficeAvg(
					Float.valueOf(tsSum.getThisMonth_VisitorsCountToday()) / officeCnt);
		} else {
			tsSum.setThisMonth_VisitorsCountTodayOfficeAvg(0.0F);
		}
		if (officeCnt > 0 && tsSum.getThisMonth_CumulativeVisitorsCount() != null) {
			tsSum.setThisMonth_CumulativeVisitorsCountOfficeAvg(
					Float.valueOf(tsSum.getThisMonth_CumulativeVisitorsCount()) / officeCnt);
		} else {
			tsSum.setThisMonth_CumulativeVisitorsCountOfficeAvg(0.0F);
		}
		if (officeCnt > 0 && tsSum.getThisMonth_AverageVisitorsCount() != null) {
			tsSum.setThisMonth_AverageVisitorsCountOfficeAvg(
					Float.valueOf(tsSum.getThisMonth_AverageVisitorsCount()) / officeCnt);
		} else {
			tsSum.setThisMonth_AverageVisitorsCountOfficeAvg(0.0F);
		}

		List<TenpoSummaryDto> tsItemsPlus = new ArrayList<TenpoSummaryDto>();
		tsItemsPlus.add(tsSum);
		for (TenpoSummaryDto ts : tsItems) {
			tsItemsPlus.add(ts);
		}

		selectJissekiRatio(tsItemsPlus, currentDate);

		return tsItemsPlus;

		// return tsItems;
	}

	/**
	 * 合計行も含め前月比、前年同月比を計算
	 *
	 * @param tsItemsPlus
	 */
	private void selectJissekiRatio(List<TenpoSummaryDto> tsItemsPlus, Date currentDate) {

		// 合計行も含め前月比、前年同月比を計算
		for (TenpoSummaryDto ts : tsItemsPlus) {

			// 前月比

			// 売上目標、売上速報
			if (ts.getLastMonth_SalesTarget() != 0) {
				ts.setMom_SalesTarget(ts.getThisMonth_SalesTarget() * 100F / ts.getLastMonth_SalesTarget());
			} else if (ts.getThisMonth_SalesTarget() == 0) {
				ts.setMom_SalesTarget(0.0F);
			}
			if (ts.getLastMonth_PromptSalesReport() != 0) {
				ts.setMom_PromptSalesReport(
						ts.getThisMonth_PromptSalesReport() * 100F / ts.getLastMonth_PromptSalesReport());
			} else if (ts.getThisMonth_PromptSalesReport() == 0) {
				ts.setMom_PromptSalesReport(0.0F);
			}

			// 前月前日比
			// 売上速報
			if (ts.getLastMonthSame_PromptSalesReport() != 0) {
				ts.setMomSame_PromptSalesReport(
						ts.getThisMonth_PromptSalesReport() * 100F / ts.getLastMonthSame_PromptSalesReport());
			} else if (ts.getThisMonth_PromptSalesReport() == 0) {
				ts.setMomSame_PromptSalesReport(0.0F);
			}

			// 窓口金額
			if (ts.getLastMonth_CumulativeSalesProceeds() != 0) {
				ts.setMom_CumulativeSalesProceeds(
						ts.getThisMonth_CumulativeSalesProceeds() * 100F / ts.getLastMonth_CumulativeSalesProceeds());
			} else if (ts.getThisMonth_CumulativeSalesProceeds() == 0) {
				ts.setMom_CumulativeSalesProceeds(0.0F);
			}
			if (ts.getLastMonth_AverageSalesProceeds() != 0) {
				ts.setMom_AverageSalesProceeds(
						ts.getThisMonth_AverageSalesProceeds() * 100F / ts.getLastMonth_AverageSalesProceeds());
			} else if (ts.getThisMonth_AverageSalesProceeds() == 0) {
				ts.setMom_AverageSalesProceeds(0.0F);
			}

			// 総来院
			if (ts.getLastMonth_CumulativeVisitorsCount() != 0) {
				ts.setMom_CumulativeVisitorsCount(
						ts.getThisMonth_CumulativeVisitorsCount() * 100F / ts.getLastMonth_CumulativeVisitorsCount());
			} else if (ts.getThisMonth_CumulativeVisitorsCount() == 0) {
				ts.setMom_CumulativeVisitorsCount(0.0F);
			}
			if (ts.getLastMonth_AverageVisitorsCount() != 0) {
				ts.setMom_AverageVisitorsCount(
						ts.getThisMonth_AverageVisitorsCount() * 100F / ts.getLastMonth_AverageVisitorsCount());
			} else if (ts.getThisMonth_AverageVisitorsCount() == 0) {
				ts.setMom_AverageVisitorsCount(0.0F);
			}

			// 新患
			if (ts.getLastMonth_CumulativeShinkanCount() != 0) {
				ts.setMom_CumulativeShinkanCount(
						ts.getThisMonth_CumulativeShinkanCount() * 100F / ts.getLastMonth_CumulativeShinkanCount());
			} else if (ts.getThisMonth_CumulativeShinkanCount() == 0) {
				ts.setMom_CumulativeShinkanCount(0.0F);
			}
			if (ts.getLastMonth_AverageShinkanCount() != 0) {
				ts.setMom_AverageShinkanCount(
						ts.getThisMonth_AverageShinkanCount() * 100F / ts.getLastMonth_AverageShinkanCount());
			} else if (ts.getThisMonth_AverageShinkanCount() == 0) {
				ts.setMom_AverageShinkanCount(0.0F);
			}

			// 再診
			if (ts.getLastMonth_CumulativeSaishinCount() != 0) {
				ts.setMom_CumulativeSaishinCount(
						ts.getThisMonth_CumulativeSaishinCount() * 100F / ts.getLastMonth_CumulativeSaishinCount());
			} else if (ts.getThisMonth_CumulativeSaishinCount() == 0) {
				ts.setMom_CumulativeSaishinCount(0.0F);
			}
			if (ts.getLastMonth_AverageSaishinCount() != 0) {
				ts.setMom_AverageSaishinCount(
						ts.getThisMonth_AverageSaishinCount() * 100F / ts.getLastMonth_AverageSaishinCount());
			} else if (ts.getThisMonth_AverageSaishinCount() == 0) {
				ts.setMom_AverageSaishinCount(0.0F);
			}

			// 再来
			if (ts.getLastMonth_CumulativeSairaiCount() != 0) {
				ts.setMom_CumulativeSairaiCount(
						ts.getThisMonth_CumulativeSairaiCount() * 100F / ts.getLastMonth_CumulativeSairaiCount());
			} else if (ts.getThisMonth_CumulativeSairaiCount() == 0) {
				ts.setMom_CumulativeSairaiCount(0.0F);
			}
			if (ts.getLastMonth_AverageSairaiCount() != 0) {
				ts.setMom_AverageSairaiCount(
						ts.getThisMonth_AverageSairaiCount() * 100F / ts.getLastMonth_AverageSairaiCount());
			} else if (ts.getThisMonth_AverageSairaiCount() == 0) {
				ts.setMom_AverageSairaiCount(0.0F);
			}

			// 鍼灸保険
			if (ts.getLastMonth_CumulativeShinkyuCount() != 0) {
				ts.setMom_CumulativeShinkyuCount(
						ts.getThisMonth_CumulativeShinkyuCount() * 100F / ts.getLastMonth_CumulativeShinkyuCount());
			} else if (ts.getThisMonth_CumulativeShinkyuCount() == 0) {
				ts.setMom_CumulativeShinkyuCount(0.0F);
			}
			if (ts.getLastMonth_AverageShinkyuCount() != 0) {
				ts.setMom_AverageShinkyuCount(
						ts.getThisMonth_AverageShinkyuCount() * 100F / ts.getLastMonth_AverageShinkyuCount());
			} else if (ts.getThisMonth_AverageShinkyuCount() == 0) {
				ts.setMom_AverageShinkyuCount(0.0F);
			}
			// フリーパス購入本数
			if (ts.getLastMonth_FreePassCount() != 0) {
				ts.setMom_FreePassCount(ts.getThisMonth_FreePassCount() * 100F / ts.getLastMonth_FreePassCount());
			} else if (ts.getThisMonth_FreePassCount() == 0) {
				ts.setMom_FreePassCount(0.0F);
			}

			// お試し新患戻り率
			if (ts.getLastMonth_FirstRecurringRate() != 0) {
				ts.setMom_FirstRecurringRate(
						ts.getThisMonth_FirstRecurringRate() * 100F / ts.getLastMonth_FirstRecurringRate());
			} else if (ts.getThisMonth_FirstRecurringRate() == 0) {
				ts.setMom_FirstRecurringRate(0.0F);
			}

			// 新患２回目戻り率
			if (ts.getLastMonth_SecondRecurringRate() != 0) {
				ts.setMom_SecondRecurringRate(
						ts.getThisMonth_SecondRecurringRate() * 100F / ts.getLastMonth_SecondRecurringRate());
			} else if (ts.getThisMonth_SecondRecurringRate() == 0) {
				ts.setMom_SecondRecurringRate(0.0F);
			}

			// 新患５回目戻り率
			if (ts.getLastMonth_FifthRecurringRate() != 0) {
				ts.setMom_FifthRecurringRate(
						ts.getThisMonth_FifthRecurringRate() * 100F / ts.getLastMonth_FifthRecurringRate());
			} else if (ts.getThisMonth_FifthRecurringRate() == 0) {
				ts.setMom_FifthRecurringRate(0.0F);
			}

			// 月中来院数
			if (ts.getLastMonth_AverageVisitCount() != 0) {
				ts.setMom_AverageVisitCount(
						ts.getThisMonth_AverageVisitCount() * 100F / ts.getLastMonth_AverageVisitCount());
			} else if (ts.getThisMonth_AverageVisitCount() == 0) {
				ts.setMom_AverageVisitCount(0.0F);
			}
			// 交通事故患者様数
			if (ts.getLastMonth_TrafficPatientCount() != 0) {
				ts.setMom_TrafficPatientCount(
						ts.getThisMonth_TrafficPatientCount() * 100F / ts.getLastMonth_TrafficPatientCount());
			} else if (ts.getThisMonth_TrafficPatientCount() == 0) {
				ts.setMom_TrafficPatientCount(0.0F);
			}
			// 交通事故月中来院数
			if (ts.getLastMonth_AverageTrafficPatientVisitCount() != 0) {
				ts.setMom_AverageTrafficPatientVisitCount(ts.getThisMonth_AverageTrafficPatientVisitCount() * 100F
						/ ts.getLastMonth_AverageTrafficPatientVisitCount());
			} else if (ts.getThisMonth_AverageTrafficPatientVisitCount() == 0) {
				ts.setMom_AverageTrafficPatientVisitCount(0.0F);
			}

			// 前年同月比

			// 売上目標、売上速報
			if (ts.getYearAgoMonth_SalesTarget() != 0) {
				ts.setYem_SalesTarget(ts.getThisMonth_SalesTarget() * 100F / ts.getYearAgoMonth_SalesTarget());
			} else if (ts.getThisMonth_SalesTarget() == 0) {
				ts.setYem_SalesTarget(0.0F);
			}
			if (ts.getYearAgoMonth_PromptSalesReport() != 0) {
				ts.setYem_PromptSalesReport(
						ts.getThisMonth_PromptSalesReport() * 100F / ts.getYearAgoMonth_PromptSalesReport());
			} else if (ts.getThisMonth_PromptSalesReport() == 0) {
				ts.setYem_PromptSalesReport(0.0F);
			}

			// 窓口金額
			if (ts.getYearAgoMonth_CumulativeSalesProceeds() != 0) {
				ts.setYem_CumulativeSalesProceeds(ts.getThisMonth_CumulativeSalesProceeds() * 100F
						/ ts.getYearAgoMonth_CumulativeSalesProceeds());
			} else if (ts.getThisMonth_CumulativeSalesProceeds() == 0) {
				ts.setYem_CumulativeSalesProceeds(0.0F);
			}
			if (ts.getYearAgoMonth_AverageSalesProceeds() != 0) {
				ts.setYem_AverageSalesProceeds(
						ts.getThisMonth_AverageSalesProceeds() * 100F / ts.getYearAgoMonth_AverageSalesProceeds());
			} else if (ts.getThisMonth_AverageSalesProceeds() == 0) {
				ts.setYem_AverageSalesProceeds(0.0F);
			}

			// 総来院
			if (ts.getYearAgoMonth_CumulativeVisitorsCount() != 0) {
				ts.setYem_CumulativeVisitorsCount(ts.getThisMonth_CumulativeVisitorsCount() * 100F
						/ ts.getYearAgoMonth_CumulativeVisitorsCount());
			} else if (ts.getThisMonth_CumulativeVisitorsCount() == 0) {
				ts.setYem_CumulativeVisitorsCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageVisitorsCount() != 0) {
				ts.setYem_AverageVisitorsCount(
						ts.getThisMonth_AverageVisitorsCount() * 100F / ts.getYearAgoMonth_AverageVisitorsCount());
			} else if (ts.getThisMonth_AverageVisitorsCount() == 0) {
				ts.setYem_AverageVisitorsCount(0.0F);
			}

			// 新患
			if (ts.getYearAgoMonth_CumulativeShinkanCount() != 0) {
				ts.setYem_CumulativeShinkanCount(
						ts.getThisMonth_CumulativeShinkanCount() * 100F / ts.getYearAgoMonth_CumulativeShinkanCount());
			} else if (ts.getThisMonth_CumulativeShinkanCount() == 0) {
				ts.setYem_CumulativeShinkanCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageShinkanCount() != 0) {
				ts.setYem_AverageShinkanCount(
						ts.getThisMonth_AverageShinkanCount() * 100F / ts.getYearAgoMonth_AverageShinkanCount());
			} else if (ts.getThisMonth_AverageShinkanCount() == 0) {
				ts.setYem_AverageShinkanCount(0.0F);
			}

			// 再診
			if (ts.getYearAgoMonth_CumulativeSaishinCount() != 0) {
				ts.setYem_CumulativeSaishinCount(
						ts.getThisMonth_CumulativeSaishinCount() * 100F / ts.getYearAgoMonth_CumulativeSaishinCount());
			} else if (ts.getThisMonth_CumulativeSaishinCount() == 0) {
				ts.setYem_CumulativeSaishinCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageSaishinCount() != 0) {
				ts.setYem_AverageSaishinCount(
						ts.getThisMonth_AverageSaishinCount() * 100F / ts.getYearAgoMonth_AverageSaishinCount());
			} else if (ts.getThisMonth_AverageSaishinCount() == 0) {
				ts.setYem_AverageSaishinCount(0.0F);
			}

			// 再来
			if (ts.getYearAgoMonth_CumulativeSairaiCount() != 0) {
				ts.setYem_CumulativeSairaiCount(
						ts.getThisMonth_CumulativeSairaiCount() * 100F / ts.getYearAgoMonth_CumulativeSairaiCount());
			} else if (ts.getThisMonth_CumulativeSairaiCount() == 0) {
				ts.setYem_CumulativeSairaiCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageSairaiCount() != 0) {
				ts.setYem_AverageSairaiCount(
						ts.getThisMonth_AverageSairaiCount() * 100F / ts.getYearAgoMonth_AverageSairaiCount());
			} else if (ts.getThisMonth_AverageSairaiCount() == 0) {
				ts.setYem_AverageSairaiCount(0.0F);
			}

			// 鍼灸保険
			if (ts.getYearAgoMonth_CumulativeShinkyuCount() != 0) {
				ts.setYem_CumulativeShinkyuCount(
						ts.getThisMonth_CumulativeShinkyuCount() * 100F / ts.getYearAgoMonth_CumulativeShinkyuCount());
			} else if (ts.getThisMonth_CumulativeShinkyuCount() == 0) {
				ts.setYem_CumulativeShinkyuCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageShinkyuCount() != 0) {
				ts.setYem_AverageShinkyuCount(
						ts.getThisMonth_AverageShinkyuCount() * 100F / ts.getYearAgoMonth_AverageShinkyuCount());
			} else if (ts.getThisMonth_AverageShinkyuCount() == 0) {
				ts.setYem_AverageShinkyuCount(0.0F);
			}
			// フリーパス購入本数
			if (ts.getYearAgoMonth_FreePassCount() != 0) {
				ts.setYem_FreePassCount(ts.getThisMonth_FreePassCount() * 100F / ts.getYearAgoMonth_FreePassCount());
			} else if (ts.getThisMonth_FreePassCount() == 0) {
				ts.setYem_FreePassCount(0.0F);
			}

			// お試し新患戻り率
			if (ts.getYearAgoMonth_FirstRecurringRate() != 0) {
				ts.setYem_FirstRecurringRate(
						ts.getThisMonth_FirstRecurringRate() * 100F / ts.getYearAgoMonth_FirstRecurringRate());
			} else if (ts.getThisMonth_FirstRecurringRate() == 0) {
				ts.setYem_FirstRecurringRate(0.0F);
			}

			// 新患２回目戻り率
			if (ts.getYearAgoMonth_SecondRecurringRate() != 0) {
				ts.setYem_SecondRecurringRate(
						ts.getThisMonth_SecondRecurringRate() * 100F / ts.getYearAgoMonth_SecondRecurringRate());
			} else if (ts.getThisMonth_SecondRecurringRate() == 0) {
				ts.setYem_SecondRecurringRate(0.0F);
			}

			// 新患５回目戻り率
			if (ts.getYearAgoMonth_FifthRecurringRate() != 0) {
				ts.setYem_FifthRecurringRate(
						ts.getThisMonth_FifthRecurringRate() * 100F / ts.getYearAgoMonth_FifthRecurringRate());
			} else if (ts.getThisMonth_FifthRecurringRate() == 0) {
				ts.setYem_FifthRecurringRate(0.0F);
			}

			// 月中来院数
			if (ts.getYearAgoMonth_AverageVisitCount() != 0) {
				ts.setYem_AverageVisitCount(
						ts.getThisMonth_AverageVisitCount() * 100F / ts.getYearAgoMonth_AverageVisitCount());
			} else if (ts.getThisMonth_AverageVisitCount() == 0) {
				ts.setYem_AverageVisitCount(0.0F);
			}
			// 交通事故患者様数
			if (ts.getYearAgoMonth_TrafficPatientCount() != 0) {
				ts.setYem_TrafficPatientCount(
						ts.getThisMonth_TrafficPatientCount() * 100F / ts.getYearAgoMonth_TrafficPatientCount());
			} else if (ts.getThisMonth_TrafficPatientCount() == 0) {
				ts.setYem_TrafficPatientCount(0.0F);
			}
			// 交通事故月中来院数
			if (ts.getYearAgoMonth_AverageTrafficPatientVisitCount() != 0) {
				ts.setYem_AverageTrafficPatientVisitCount(ts.getThisMonth_AverageTrafficPatientVisitCount() * 100F
						/ ts.getYearAgoMonth_AverageTrafficPatientVisitCount());
			} else if (ts.getThisMonth_AverageTrafficPatientVisitCount() == 0) {
				ts.setYem_AverageTrafficPatientVisitCount(0.0F);
			}
		}

	}

	/***
	 * 店舗件数取得
	 *
	 * @param page
	 * @param huDto
	 * @return
	 */
	public int selectTenpoCnt(final Hmma021J0Page page, final HansokuUserDto huDto) {

		int cnt = this.tenpoSummaryDao.selectTenpoCnt(huDto.getCompanyCd(), Integer.valueOf(page.schTenpoGroup));
		if (cnt > 1)
			cnt++; // 合計行分をプラス
		return cnt;
	}

	/**
	 * csvを読み込んでリストに保存
	 * 合計行の項目にはcsvに出力されない値から算出するものが有り、csvから読み取った店舗データでは算出できないので合計行もcsvから取得する
	 *
	 * @param companyCd
	 * @param filePath
	 * @param targetTenpoGroupNo
	 *            単独店舗が選択された場合に単独店舗のグループNo。単独店舗以外が選択された場合はnull
	 * @return
	 * @throws IOException
	 */
	public List<TenpoSummaryDto> readCSVFile(Integer companyCd, String filePath, Integer targetTenpoGroupNo) {

		List<TenpoSummaryDto> tsItem = new ArrayList<TenpoSummaryDto>();
		TenpoSummaryDto ts = new TenpoSummaryDto();
		String preThTenpoGroupName = "";
		Integer preTenpoGroupNo = null;

		CSVReader csvReader = null;
		List<String[]> csvLines = null;
		try {
			csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), "windows-31J"));
			csvLines = csvReader.readAll();
			csvReader.close();
		} catch (IOException e) {
			return tsItem;
		}

		int rowCnt = 0;
		for (String[] csvline : csvLines) {

			rowCnt++;
			// 最初の3行は読み飛ばす
			if (rowCnt <= 3) {
				// タイトルからカラムのインデックスを設定
				if (rowCnt == 3) {
					this.csvColumnIndex(csvline);
				}
				continue;
			}

			// csvは1店舗のデータが複数行にまたがるので、店舗名が変わったタイミングでリストに保存
			if (!"".equals(preThTenpoGroupName) && !GrStr.isBlank(csvline[CSV_CELL_TENPO_GROUP_NAME])
					&& !preThTenpoGroupName.equals(csvline[CSV_CELL_TENPO_GROUP_NAME])) {

				// 単独店舗
				if (targetTenpoGroupNo != null) {
					// 対象店舗のみリストに追加して終了
					if (targetTenpoGroupNo.equals(preTenpoGroupNo)) {
						tsItem.add(ts);
						break;
					}
				} else {
					tsItem.add(ts);
				}

				ts = new TenpoSummaryDto();
			}

			if (!GrStr.isBlank(csvline[CSV_CELL_TENPO_GROUP_NAME])) {
				preThTenpoGroupName = csvline[CSV_CELL_TENPO_GROUP_NAME];

				if ("選択合計".equals(csvline[CSV_CELL_TENPO_GROUP_NAME])) {
					ts.setTotalLineFlg(true);
				} else {
					ts.setTotalLineFlg(false);

					// 店舗グループNOの取得
					TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectByTenpoGroupName(companyCd,
							csvline[CSV_CELL_TENPO_GROUP_NAME]);
					if (tenpoGroupDto != null) {
						ts.setThTenpoGroupNo(tenpoGroupDto.getTenpoGroupNo());
						preTenpoGroupNo = tenpoGroupDto.getTenpoGroupNo();
					}
				}
			}

			if ("今月".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 院名
				ts.setThTenpoGroupName(csvline[CSV_CELL_TENPO_GROUP_NAME]);

				// 売上目標
				ts.setThisMonth_SalesTarget(strToLong(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setThisMonth_PromptSalesReport(strToLong(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setThisMonth_SalesTargetDiff(strToLong(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setThisMonth_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));
				// 月末着地予測
				ts.setThisMonth_ExpectedLanding(strToLong(csvline[CSV_CELL_EXPECTED_LANDING]));
				// 総労働時間数
				// csvline[CSV_CELL_WORK_TIME]
				// 人時
				// csvline[CSV_CELL_MAN_TIME]
				// 当日窓口金額
				ts.setThisMonth_SalesProceedsToday(strToLong(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setThisMonth_CumulativeSalesProceeds(strToLong(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setThisMonth_AverageSalesProceeds(strToLong(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setThisMonth_VisitorsCountToday(strToLong(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setThisMonth_CumulativeVisitorsCount(strToLong(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setThisMonth_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setThisMonth_ShinkanCountToday(strToLong(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setThisMonth_CumulativeShinkanCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setThisMonth_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setThisMonth_SaishinCountToday(strToLong(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setThisMonth_CumulativeSaishinCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setThisMonth_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setThisMonth_SairaiCountToday(strToLong(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setThisMonth_CumulativeSairaiCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setThisMonth_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setThisMonth_ShinkyuCountToday(strToLong(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setThisMonth_CumulativeShinkyuCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setThisMonth_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));
				// お試し新患戻り率
				ts.setThisMonth_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setThisMonth_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setThisMonth_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setThisMonth_FreePassCount(strToLong(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setThisMonth_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setThisMonth_TrafficPatientCount(strToLong(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setThisMonth_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));

			} else if ("".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 当日総来院数
				ts.setThisMonth_VisitorsCountTodayOfficeAvg(
						this.avgStringToFloat(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setThisMonth_CumulativeVisitorsCountOfficeAvg(
						this.avgStringToFloat(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setThisMonth_AverageVisitorsCountOfficeAvg(
						this.avgStringToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));

			} else if ("前日時点".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setCurrent_SalesTarget(strToLong(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setThisMonth_PromptSalesReport(strToLong(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setCurrent_SalesTargetDiff(strToLong(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setCurrent_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

			} else if ("先々週（月～日曜日）".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setBeforeLastWeek_SalesTarget(strToLong(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setBeforeLastWeek_PromptSalesReport(strToLong(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setBeforeLastWeek_SalesTargetDiff(strToLong(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setBeforeLastWeek_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

				// 当日窓口金額
				ts.setBeforeLastWeek_SalesProceedsToday(strToLong(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setBeforeLastWeek_CumulativeSalesProceeds(strToLong(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setBeforeLastWeek_AverageSalesProceeds(strToLong(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setBeforeLastWeek_VisitorsCountToday(strToLong(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setBeforeLastWeek_CumulativeVisitorsCount(strToLong(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setBeforeLastWeek_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setBeforeLastWeek_ShinkanCountToday(strToLong(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setBeforeLastWeek_CumulativeShinkanCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setBeforeLastWeek_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setBeforeLastWeek_SaishinCountToday(strToLong(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setBeforeLastWeek_CumulativeSaishinCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setBeforeLastWeek_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setBeforeLastWeek_SairaiCountToday(strToLong(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setBeforeLastWeek_CumulativeSairaiCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setBeforeLastWeek_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setBeforeLastWeek_ShinkyuCountToday(strToLong(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setBeforeLastWeek_CumulativeShinkyuCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setBeforeLastWeek_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));

				// お試し新患戻り率
				ts.setBeforeLastWeek_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setBeforeLastWeek_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setBeforeLastWeek_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setBeforeLastWeek_FreePassCount(strToLong(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setBeforeLastWeek_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setBeforeLastWeek_TrafficPatientCount(strToLong(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setBeforeLastWeek_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));

			} else if ("先週（月～日曜日）".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setLastWeek_SalesTarget(strToLong(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setLastWeek_PromptSalesReport(strToLong(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setLastWeek_SalesTargetDiff(strToLong(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setLastWeek_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

				// 当日窓口金額
				ts.setLastWeek_SalesProceedsToday(strToLong(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setLastWeek_CumulativeSalesProceeds(strToLong(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setLastWeek_AverageSalesProceeds(strToLong(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setLastWeek_VisitorsCountToday(strToLong(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setLastWeek_CumulativeVisitorsCount(strToLong(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setLastWeek_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setLastWeek_ShinkanCountToday(strToLong(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setLastWeek_CumulativeShinkanCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setLastWeek_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setLastWeek_SaishinCountToday(strToLong(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setLastWeek_CumulativeSaishinCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setLastWeek_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setLastWeek_SairaiCountToday(strToLong(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setLastWeek_CumulativeSairaiCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setLastWeek_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setLastWeek_ShinkyuCountToday(strToLong(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setLastWeek_CumulativeShinkyuCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setLastWeek_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));

				// お試し新患戻り率
				ts.setLastWeek_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setLastWeek_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setLastWeek_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setLastWeek_FreePassCount(strToLong(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setLastWeek_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setLastWeek_TrafficPatientCount(strToLong(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setLastWeek_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));

			} else if ("前月".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setLastMonth_SalesTarget(strToLong(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setLastMonth_PromptSalesReport(strToLong(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setLastMonth_SalesTargetDiff(strToLong(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setLastMonth_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

				// 当日窓口金額
				ts.setLastMonth_SalesProceedsToday(strToLong(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setLastMonth_CumulativeSalesProceeds(strToLong(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setLastMonth_AverageSalesProceeds(strToLong(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setLastMonth_VisitorsCountToday(strToLong(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setLastMonth_CumulativeVisitorsCount(strToLong(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setLastMonth_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setLastMonth_ShinkanCountToday(strToLong(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setLastMonth_CumulativeShinkanCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setLastMonth_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setLastMonth_SaishinCountToday(strToLong(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setLastMonth_CumulativeSaishinCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setLastMonth_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setLastMonth_SairaiCountToday(strToLong(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setLastMonth_CumulativeSairaiCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setLastMonth_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setLastMonth_ShinkyuCountToday(strToLong(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setLastMonth_CumulativeShinkyuCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setLastMonth_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));

				// お試し新患戻り率
				ts.setLastMonth_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setLastMonth_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setLastMonth_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setLastMonth_FreePassCount(strToLong(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setLastMonth_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setLastMonth_TrafficPatientCount(strToLong(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setLastMonth_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));

			} else if ("前月比".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setMom_SalesTarget(strToFloat(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setMom_PromptSalesReport(strToFloat(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setMom_SalesTargetDiff(strToFloat(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setMom_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

				// 当日窓口金額
				ts.setMom_SalesProceedsToday(strToFloat(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setMom_CumulativeSalesProceeds(strToFloat(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setMom_AverageSalesProceeds(strToFloat(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setMom_VisitorsCountToday(strToFloat(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setMom_CumulativeVisitorsCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setMom_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setMom_ShinkanCountToday(strToFloat(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setMom_CumulativeShinkanCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setMom_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setMom_SaishinCountToday(strToFloat(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setMom_CumulativeSaishinCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setMom_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setMom_SairaiCountToday(strToFloat(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setMom_CumulativeSairaiCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setMom_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setMom_ShinkyuCountToday(strToFloat(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setMom_CumulativeShinkyuCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setMom_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));

				// お試し新患戻り率
				ts.setMom_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setMom_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setMom_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setMom_FreePassCount(strToFloat(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setMom_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setMom_TrafficPatientCount(strToFloat(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setMom_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));

			} else if ("前月営業日対比".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上速報
				ts.setMomSame_PromptSalesReport(strToFloat(csvline[CSV_CELL_PROMPT_SALES_REPORT]));

			} else if ("前年同月".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setYearAgoMonth_SalesTarget(strToLong(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setYearAgoMonth_PromptSalesReport(strToLong(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setYearAgoMonth_SalesTargetDiff(strToLong(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setYearAgoMonth_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

				// 当日窓口金額
				ts.setYearAgoMonth_SalesProceedsToday(strToLong(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setYearAgoMonth_CumulativeSalesProceeds(strToLong(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setYearAgoMonth_AverageSalesProceeds(strToLong(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setYearAgoMonth_VisitorsCountToday(strToLong(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setYearAgoMonth_CumulativeVisitorsCount(strToLong(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setYearAgoMonth_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setYearAgoMonth_ShinkanCountToday(strToLong(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setYearAgoMonth_CumulativeShinkanCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setYearAgoMonth_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setYearAgoMonth_SaishinCountToday(strToLong(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setYearAgoMonth_CumulativeSaishinCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setYearAgoMonth_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setYearAgoMonth_SairaiCountToday(strToLong(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setYearAgoMonth_CumulativeSairaiCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setYearAgoMonth_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setYearAgoMonth_ShinkyuCountToday(strToLong(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setYearAgoMonth_CumulativeShinkyuCount(strToLong(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setYearAgoMonth_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));

				// お試し新患戻り率
				ts.setYearAgoMonth_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setYearAgoMonth_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setYearAgoMonth_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setYearAgoMonth_FreePassCount(strToLong(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setYearAgoMonth_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setYearAgoMonth_TrafficPatientCount(strToLong(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setYearAgoMonth_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));

			} else if ("前年同月比".equals(csvline[CSV_CELL_ROW_TITLE])) {

				// 売上目標
				ts.setYem_SalesTarget(strToFloat(csvline[CSV_CELL_SALES_TARGET]));
				// 売上速報
				ts.setYem_PromptSalesReport(strToFloat(csvline[CSV_CELL_PROMPT_SALES_REPORT]));
				// 目標差異
				ts.setYem_SalesTargetDiff(strToFloat(csvline[CSV_CELL_SALES_TARGET_DIFF]));
				// 目標達成率
				ts.setYem_TargetGrowthRate(strToFloat(csvline[CSV_CELL_TARGET_GROWTH_RATE]));

				// 当日窓口金額
				ts.setYem_SalesProceedsToday(strToFloat(csvline[CSV_CELL_SALES_PROCEEDS_TODAY]));
				// 累計窓口金額
				ts.setYem_CumulativeSalesProceeds(strToFloat(csvline[CSV_CELL_CUMULATIVE_SALES_PROCEEDS]));
				// 窓口金額平均
				ts.setYem_AverageSalesProceeds(strToFloat(csvline[CSV_CELL_AVERAGE_SALES_PROCEEDS]));
				// 当日総来院数
				ts.setYem_VisitorsCountToday(strToFloat(csvline[CSV_CELL_VISITORS_COUNT_TODAY]));
				// 累計総来院数
				ts.setYem_CumulativeVisitorsCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_VISITORS_COUNT]));
				// 総来院数平均
				ts.setYem_AverageVisitorsCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISITORS_COUNT]));
				// 当日新患数
				ts.setYem_ShinkanCountToday(strToFloat(csvline[CSV_CELL_SHINKAN_COUNT_TODAY]));
				// 累計新患数
				ts.setYem_CumulativeShinkanCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SHINKAN_COUNT]));
				// 新患数平均
				ts.setYem_AverageShinkanCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKAN_COUNT]));
				// 当日再診数
				ts.setYem_SaishinCountToday(strToFloat(csvline[CSV_CELL_SAISHIN_COUNT_TODAY]));
				// 累計再診数
				ts.setYem_CumulativeSaishinCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SAISHIN_COUNT]));
				// 再診数平均
				ts.setYem_AverageSaishinCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAISHIN_COUNT]));
				// 当日再来数
				ts.setYem_SairaiCountToday(strToFloat(csvline[CSV_CELL_SAIRAI_COUNT_TODAY]));
				// 累計再来数
				ts.setYem_CumulativeSairaiCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SAIRAI_COUNT]));
				// 再来数平均
				ts.setYem_AverageSairaiCount(strToFloat(csvline[CSV_CELL_AVERAGE_SAIRAI_COUNT]));
				// 当日鍼灸保険数
				ts.setYem_ShinkyuCountToday(strToFloat(csvline[CSV_CELL_SHINKYU_COUNT_TODAY]));
				// 累計鍼灸保険数
				ts.setYem_CumulativeShinkyuCount(strToFloat(csvline[CSV_CELL_CUMULATIVE_SHINKYU_COUNT]));
				// 鍼灸保険数平均
				ts.setYem_AverageShinkyuCount(strToFloat(csvline[CSV_CELL_AVERAGE_SHINKYU_COUNT]));

				// お試し新患戻り率
				ts.setYem_FirstRecurringRate(strToFloat(csvline[CSV_CELL_FIRST_RECURRING_RATE]));
				// 新患２回目戻り率
				ts.setYem_SecondRecurringRate(strToFloat(csvline[CSV_CELL_SECOND_RECURRING_RATE]));
				// 新患５回目戻り率
				ts.setYem_FifthRecurringRate(strToFloat(csvline[CSV_CELL_FIFTH_RECURRING_RATE]));
				// フリーパス購入本数
				ts.setYem_FreePassCount(strToFloat(csvline[CSV_CELL_FREE_PASS_COUNT]));
				// 月中来院数
				ts.setYem_AverageVisitCount(strToFloat(csvline[CSV_CELL_AVERAGE_VISIT_COUNT]));
				// 交通事故患者様数
				ts.setYem_TrafficPatientCount(strToFloat(csvline[CSV_CELL_TRAFFIC_PATIENT_COUNT]));
				// 交通事故月中来院数
				ts.setYem_AverageTrafficPatientVisitCount(
						strToFloat(csvline[CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT]));
			}
		}

		// 単独店舗
		if (targetTenpoGroupNo != null) {
			// 対象店舗ならリストに追加
			if (targetTenpoGroupNo.equals(preTenpoGroupNo) && tsItem.size() == 0) {
				tsItem.add(ts);
			}
		} else {
			tsItem.add(ts);
		}

		csvLines = null;

		return tsItem;
	}

	// /**
	// *
	// * @param str
	// * @return
	// */
	// private Long strToLong(String str) {
	//
	// if (GrStr.isBlank(str)) {
	// return 0l;
	// } else {
	// return new Long(str);
	// }
	// }

	/**
	 *
	 * @param str
	 * @return
	 */
	private Float strToFloat(String str) {

		if (GrStr.isBlank(str)) {
			return 0f;
		} else {
			return new Float(str);
		}
	}

	/**
	 *
	 * @param val
	 * @return
	 */
	public String avgFloatToString(Float val) {

		return String.valueOf(val == null ? "" : "平均 " + val + "人");
	}

	/**
	 *
	 * @param val
	 * @return
	 */
	public Float avgStringToFloat(String val) {

		if (GrStr.isBlank(val)) {
			return 0F;
		}

		try {

			val = val.replace("平均 ", "");
			val = val.replace("人", "");

			return strToFloat(val);

		} catch (Exception e) {
			return 0F;
		}
	}

	/**
	 * CSVカラムインデックス
	 */
	private void csvColumnIndex(String[] csvline) {

		if (csvline == null) {
			return;
		}
		for (int i = 0; i < csvline.length; i++) {

			if (HmConst.CSV_CELL_TITLE_TENPO_GROUP_NAME.equals(csvline[i])) {
				this.CSV_CELL_TENPO_GROUP_NAME = i;
			} else if (HmConst.CSV_CELL_TITLE_ROW_TITLE.equals(csvline[i])) {
				this.CSV_CELL_ROW_TITLE = i;
			} else if (HmConst.CSV_CELL_TITLE_SALES_TARGET.equals(csvline[i])) {
				this.CSV_CELL_SALES_TARGET = i;
			} else if (HmConst.CSV_CELL_TITLE_PROMPT_SALES_REPORT.equals(csvline[i])) {
				this.CSV_CELL_PROMPT_SALES_REPORT = i;
			} else if (HmConst.CSV_CELL_TITLE_SALES_TARGET_DIFF.equals(csvline[i])) {
				this.CSV_CELL_SALES_TARGET_DIFF = i;
			} else if (HmConst.CSV_CELL_TITLE_TARGET_GROWTH_RATE.equals(csvline[i])) {
				this.CSV_CELL_TARGET_GROWTH_RATE = i;
			} else if (HmConst.CSV_CELL_TITLE_EXPECTED_LANDING.equals(csvline[i])) {
				this.CSV_CELL_EXPECTED_LANDING = i;
				// } else if
				// (HmConst.CSV_CELL_TITLE_WORK_TIME.equals(csvline[i])) {
				// this.CSV_CELL_WORK_TIME = i;
				// } else if
				// (HmConst.CSV_CELL_TITLE_MAN_TIME.equals(csvline[i])) {
				// this.CSV_CELL_MAN_TIME = i;
			} else if (HmConst.CSV_CELL_TITLE_SALES_PROCEEDS_TODAY.equals(csvline[i])) {
				this.CSV_CELL_SALES_PROCEEDS_TODAY = i;
			} else if (HmConst.CSV_CELL_TITLE_CUMULATIVE_SALES_PROCEEDS.equals(csvline[i])) {
				this.CSV_CELL_CUMULATIVE_SALES_PROCEEDS = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_SALES_PROCEEDS.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_SALES_PROCEEDS = i;
			} else if (HmConst.CSV_CELL_TITLE_VISITORS_COUNT_TODAY.equals(csvline[i])) {
				this.CSV_CELL_VISITORS_COUNT_TODAY = i;
			} else if (HmConst.CSV_CELL_TITLE_CUMULATIVE_VISITORS_COUNT.equals(csvline[i])) {
				this.CSV_CELL_CUMULATIVE_VISITORS_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_VISITORS_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_VISITORS_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_SHINKAN_COUNT_TODAY.equals(csvline[i])) {
				this.CSV_CELL_SHINKAN_COUNT_TODAY = i;
			} else if (HmConst.CSV_CELL_TITLE_CUMULATIVE_SHINKAN_COUNT.equals(csvline[i])) {
				this.CSV_CELL_CUMULATIVE_SHINKAN_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_SHINKAN_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_SHINKAN_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_SAISHIN_COUNT_TODAY.equals(csvline[i])) {
				this.CSV_CELL_SAISHIN_COUNT_TODAY = i;
			} else if (HmConst.CSV_CELL_TITLE_CUMULATIVE_SAISHIN_COUNT.equals(csvline[i])) {
				this.CSV_CELL_CUMULATIVE_SAISHIN_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_SAISHIN_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_SAISHIN_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_SAIRAI_COUNT_TODAY.equals(csvline[i])) {
				this.CSV_CELL_SAIRAI_COUNT_TODAY = i;
			} else if (HmConst.CSV_CELL_TITLE_CUMULATIVE_SAIRAI_COUNT.equals(csvline[i])) {
				this.CSV_CELL_CUMULATIVE_SAIRAI_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_SAIRAI_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_SAIRAI_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_SHINKYU_COUNT_TODAY.equals(csvline[i])) {
				this.CSV_CELL_SHINKYU_COUNT_TODAY = i;
			} else if (HmConst.CSV_CELL_TITLE_CUMULATIVE_SHINKYU_COUNT.equals(csvline[i])) {
				this.CSV_CELL_CUMULATIVE_SHINKYU_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_SHINKYU_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_SHINKYU_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_FIRST_RECURRING_RATE.equals(csvline[i])) {
				this.CSV_CELL_FIRST_RECURRING_RATE = i;
			} else if (HmConst.CSV_CELL_TITLE_SECOND_RECURRING_RATE.equals(csvline[i])) {
				this.CSV_CELL_SECOND_RECURRING_RATE = i;
			} else if (HmConst.CSV_CELL_TITLE_FIFTH_RECURRING_RATE.equals(csvline[i])) {
				this.CSV_CELL_FIFTH_RECURRING_RATE = i;
			} else if (HmConst.CSV_CELL_TITLE_FREE_PASS_COUNT.equals(csvline[i])) {
				this.CSV_CELL_FREE_PASS_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_VISIT_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_VISIT_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_TRAFFIC_PATIENT_COUNT.equals(csvline[i])) {
				this.CSV_CELL_TRAFFIC_PATIENT_COUNT = i;
			} else if (HmConst.CSV_CELL_TITLE_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT.equals(csvline[i])) {
				this.CSV_CELL_AVERAGE_TRAFFIC_PATIENT_VISIT_COUNT = i;
			}
		}
	}

	/**
	 * 店舗グループの取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto getTenpoGroupDto(Integer tenpoGroupNo) {
		return this.tenpoGroupDao.selectById(tenpoGroupNo);
	}

	/**
	 * 全店店舗グループの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public TenpoGroupDto getWholeTenpoGroup(Integer companyCd) {
		return this.tenpoGroupDao.selectWholeOfficeGroup(companyCd);
	}

}
