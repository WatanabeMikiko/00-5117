/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma02104;


import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.util.GrDate;


/**
 * 店舗売上来店総括表 ロジック
 * @author s.takahashi
 *
 */
public class Hmma021J0Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗売上来店総括表Dao
	 */
	public TenpoSummaryDao tenpoSummaryDao;

	/**
	 * 店舗グループDao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピングDao
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;



/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗売上来店総括取得
	 */
	public List<TenpoSummaryDto> selectJisseki(Integer companyCd, Integer schTenpoGroup, Integer year, Integer month)throws ParseException{

		Date thisMonthStartDate; //今月（昨日基準のため前の月になることもある）
		Date thisMonthEndDate;
		Date beforeLastWeekStartDate; //先々週
		Date beforeLastWeekEndDate;
		Date lastWeekStartDate; //先週
		Date lastWeekEndDate;
		Date lastMonthStartDate; //前月
		Date lastMonthEndDate;
		Date lastYearMonthStartDate = null; //前年同月
		Date lastYearMonthEndDate = null;
		Date currentDate; //集計日（デフォルトは昨日）

		int last;
		Calendar cal = Calendar.getInstance();

		//集計月の開始日（page.year/page.monthは昨日基準）
		thisMonthStartDate = GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd");

		cal.set(year, month - 1, 1); //今月（月は0～11）
		last = cal.getActualMaximum(Calendar.DATE); //月末
		cal.set(year, month - 1, last);
		thisMonthEndDate = new Date(cal.getTimeInMillis());

		//集計日（デフォルトは昨日）
		if(this.isThisMonth(year,month)) { //昨日が今月の場合
			cal.set(year, month - 1, 1); //今月（月は0～11）
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd")); //昨日
			cal.set(year,month-1,last);
			currentDate = new Date(cal.getTimeInMillis());
		}else{ //昨日が前の月の場合
			currentDate = thisMonthEndDate;//月末
		}

		//前月
		cal.set(year, month -1 , 1);
		cal.add(Calendar.MONTH, -1); //今月1日の1ヶ月前
		lastMonthStartDate = new Date(cal.getTimeInMillis());

		cal.set(year, month -1 , 1);
		cal.add(Calendar.DAY_OF_MONTH, -1); //今月1日の1日前
		lastMonthEndDate = new Date(cal.getTimeInMillis());

		//前年同月
		cal.set(year -1, month -1 , 1); //今月1日の1年前
		lastYearMonthStartDate = new Date(cal.getTimeInMillis());

		cal.set(year -1, month -1 , GrDate.getManthEnd(year -1, month)); //1年前の月末
		lastYearMonthEndDate = new Date(cal.getTimeInMillis());

		//先週（月曜～日曜）
		cal = Calendar.getInstance();
		cal.setTime(currentDate);

		//曜日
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

		//先々週
		cal = Calendar.getInstance();
		cal.setTime(currentDate);
		cal.add(Calendar.DAY_OF_MONTH, lastWeekStart - 7);
		beforeLastWeekStartDate = new Date(cal.getTimeInMillis());

		cal.add(Calendar.DAY_OF_MONTH, 6);
		beforeLastWeekEndDate = new Date(cal.getTimeInMillis());

		//店舗テンポラリ作成
		this.tenpoSummaryDao.createTenpoTemp999(companyCd, Integer.valueOf(schTenpoGroup));
		this.tenpoSummaryDao.createTenpoTempPkey999();

		//売上予約テンポラリ作成
		//this.tenpoSummaryDao.createSalRsvTemp(huDto.getCompanyCd(), lastMonthStartDate, page.todayDate);
		this.tenpoSummaryDao.createSalRsvTemp(companyCd, lastMonthStartDate, currentDate, lastYearMonthStartDate, lastYearMonthEndDate);
		this.tenpoSummaryDao.createSalRsvTempPkey();
		this.tenpoSummaryDao.createSalRsvTempIndex(); //追加

		//売上明細テンポラリ作成
		this.tenpoSummaryDao.createSalesDetailsTemp(companyCd);
		this.tenpoSummaryDao.createSalesDetailsTempPkey();

		//新患抽出テンポラリ作成
		this.tenpoSummaryDao.createShinkanReserveTemp(companyCd);

		this.tenpoSummaryDao.createShinkanTemp(companyCd
				,thisMonthStartDate, thisMonthEndDate, beforeLastWeekStartDate, beforeLastWeekEndDate
				,lastWeekStartDate, lastWeekEndDate, lastMonthStartDate, lastMonthEndDate, lastYearMonthStartDate, lastYearMonthEndDate);
		this.tenpoSummaryDao.createShinkanTempPkey();

		//前月同日
		Date lastMonthSameDate = GrDate.addMonth(currentDate, -1);

		//店舗売上来店総括表取得
		//このとき売上のある実日数も取得
		//List<TenpoSummaryDto> tsItems = this.tenpoSummaryDao.selectTenpoSummary(huDto.getCompanyCd(), page.todayDate, thisMonthStartDate, thisMonthEndDate, beforeLastWeekStartDate, beforeLastWeekEndDate, lastWeekStartDate, lastWeekEndDate, lastMonthStartDate, lastMonthEndDate);
		List<TenpoSummaryDto> tsItems = this.tenpoSummaryDao.selectTenpoSummary(companyCd, currentDate,
				thisMonthStartDate, thisMonthEndDate, beforeLastWeekStartDate, beforeLastWeekEndDate, lastWeekStartDate, lastWeekEndDate,
				lastMonthStartDate, lastMonthEndDate, lastMonthSameDate, lastYearMonthStartDate, lastYearMonthEndDate);

		// テンポラリテーブル削除
		this.tenpoSummaryDao.deleteShinkanTemp();
		this.tenpoSummaryDao.deleteShinkanReserveTemp();
		this.tenpoSummaryDao.deleteSalesDetailsTemp();
		this.tenpoSummaryDao.deleteSalRsvTemp();
		this.tenpoSummaryDao.deleteTenpoTemp999();

		for (TenpoSummaryDto ts : tsItems) {

			ts.setTotalLineFlg(false);

			//月末着地予測
			ts.setThisMonth_ExpectedLanding(0l);
			//当月のみ算出
			if (GrDate.getSysDateTimeStr("yyyyMM").equals(GrDate.dateToStr(currentDate, "yyyyMM"))) {
    			if (ts.getThisMonth_PromptSalesReport() != null && ts.getThisMonth_OperatingDays() != null && ts.getThisMonth_OperatingDays() != 0) {

        			//残りの営業日数
    				Integer restOperatingDays = GrDate.monthEndDayByDate(currentDate) - Integer.valueOf(GrDate.dateToStr(currentDate, "dd")) - ts.getThisMonth_RestHolidayCnt();

    				//月末着地予測
        			Long thisMonth_ExpectedLanding = ts.getThisMonth_PromptSalesReport() / ts.getThisMonth_OperatingDays();
        			thisMonth_ExpectedLanding = thisMonth_ExpectedLanding * restOperatingDays;
        			thisMonth_ExpectedLanding += ts.getThisMonth_PromptSalesReport();
        			ts.setThisMonth_ExpectedLanding(thisMonth_ExpectedLanding);
    			}
			} else {
				//過去月は「売上速報」と同じ値
    			ts.setThisMonth_ExpectedLanding(ts.getThisMonth_PromptSalesReport());
			}
		}


		//期間内の総日数算出
		/////long dateTimeFrom = thisMonthStartDate.getTime();
		/////long dateTimeTo = page.todayDate.getTime();

		/////long dayDiff = ( dateTimeTo - dateTimeFrom  ) / (1000 * 60 * 60 * 24 );

		//for (TenpoSummaryDto ts : tsItems) {

			// 営業日数格納

		//	if(dateTimeFrom < ts.getThOfficeStartDate().getTime()){
		//		dayDiff = dateTimeTo -ts.getThOfficeStartDate().getTime();
		//	} else {
		//		dayDiff = dateTimeTo - dateTimeFrom;
		//	}

		//	dayDiff /= 1000 * 60 * 60 * 24 ; // ms ⇒ DAY
		//	ts.setOperatingDays(dayDiff - ts.getHolidayCount() + 1);

	    // SQLで求めたアベレージと差異があるときは再計算
		//	if(0 >= ts.getOperatingDays()){
		//		ts.setOperatingDays(0L);
		//		ts.setThSuikeiTotalAve(0L);
		//		ts.setThHeadCountAve(0L);
		//	}else{
		//		// 売上推計平均
		//		ts.setThSuikeiTotalAve(ts.getThSuikeiTotal() / ts.getOperatingDays());
		//		// 来院数平均
		//		ts.setThHeadCountAve(ts.getThHeadCount() / ts.getOperatingDays());
		//	}

			// 売上実績計上日
		//	ts.setUriageStartDate(firstDate);
		//	ts.setUriageEndDate(lastDate);
		//}

		//店舗数
		Integer allDataCnt = this.tenpoGroupMappingDao.selectTenpoCount(companyCd, schTenpoGroup);
		//1店舗のみ選択の場合は、選択合計行を付加しない
		if (allDataCnt == 1) {
			selectJissekiRatio(tsItems);
			return tsItems;
		}


		//店舗一覧集計（集計行を最上位に表示）
		TenpoSummaryDto tsSum = new TenpoSummaryDto();

		tsSum.setTotalLineFlg(true);							//合計行
		tsSum.setThTenpoGroupNo(-1); 							//ダミー店舗グループNO
		tsSum.setThTenpoGroupName("選択合計");					//店舗名

		//今月
		tsSum.setThisMonth_OperatingDays(0L);					//営業日数
		tsSum.setThisMonth_SalesTarget(0L); 	 				//売上目標
		tsSum.setThisMonth_PromptSalesReport(0L);   			//売上速報
		tsSum.setThisMonth_SalesTargetDiff(0L);					//目標差異
		tsSum.setThisMonth_RestHolidayCnt(null);				//残り休日数
		tsSum.setThisMonth_ExpectedLanding(0L);					//月末着地予測
		tsSum.setThisMonth_SalesProceedsToday(0L);				//当日窓口金額
		tsSum.setThisMonth_CumulativeSalesProceeds(0L); 		//累計窓口金額
		tsSum.setThisMonth_VisitorsCountToday(0L);				//当日総来院数
		tsSum.setThisMonth_CumulativeVisitorsCount(0L); 		//累計総来院数
		tsSum.setThisMonth_ShinkanCountToday(0L);				//当日新患数
		tsSum.setThisMonth_CumulativeShinkanCount(0L);			//累計新患数
		tsSum.setThisMonth_SaishinCountToday(0L);				//当日再診数
		tsSum.setThisMonth_CumulativeSaishinCount(0L);			//累計再診数
		tsSum.setThisMonth_SairaiCountToday(0L);				//当日再来数
		tsSum.setThisMonth_CumulativeSairaiCount(0L);			//累計再来数
		tsSum.setThisMonth_ShinkyuCountToday(0L);				//当日鍼灸保険数
		tsSum.setThisMonth_CumulativeShinkyuCount(0L);			//累計鍼灸保険数
		tsSum.setThisMonth_FreePassCount(0L);					//フリーパス購入本数
		tsSum.setThisMonth_FirstRecurringRate(0f);				//お試し新患戻り率
		tsSum.setThisMonth_SecondRecurringRate(0f);				//新患２回目戻り率
		tsSum.setThisMonth_FifthRecurringRate(0f);				//新患５回目戻り率
		tsSum.setThisMonth_AverageVisitCount(0f);				//月中来院数
		tsSum.setThisMonth_TrafficPatientCount(0L);				//交通事故患者様数
		tsSum.setThisMonth_AverageTrafficPatientVisitCount(0f);	//交通事故月中来院数
		tsSum.setThisMonth_RecurringAllCount(0f);				//新患戻り人数
		tsSum.setThisMonth_SecondRecurringCount(0f);			//新患２回目戻り人数
		tsSum.setThisMonth_FifthRecurringCount(0f);				//新患５回目戻り人数
		tsSum.setThisMonth_OtameshiCount(0f);					//お試し人数
		tsSum.setThisMonth_OtameshiFirstRecurringCount(0f);		//お試し->新患人数

		//前日時点
		tsSum.setCurrent_SalesTarget(0L); 	 				//売上目標
		tsSum.setCurrent_SalesTargetDiff(0L);					//目標差異

		//先々週
		tsSum.setBeforeLastWeek_OperatingDays(0L);				//営業日数
		tsSum.setBeforeLastWeek_SalesTarget(0L); 	 			//売上目標
		tsSum.setBeforeLastWeek_PromptSalesReport(0L);   		//売上速報
		tsSum.setBeforeLastWeek_SalesTargetDiff(0L);			//目標差異
		//tsSum.setBeforeLastWeek_SalesProceedsToday(0L);		//当日窓口金額
		tsSum.setBeforeLastWeek_CumulativeSalesProceeds(0L);	//累計窓口金額
		//tsSum.setBeforeLastWeek_VisitorsCountToday(0L);		//当日総来院数
		tsSum.setBeforeLastWeek_CumulativeVisitorsCount(0L); 	//累計総来院数
		//tsSum.setBeforeLastWeek_ShinkanCountToday(0L);		//当日新患数
		tsSum.setBeforeLastWeek_CumulativeShinkanCount(0L);		//累計新患数
		//tsSum.setBeforeLastWeek_SaishinCountToday(0L);		//当日再診数
		tsSum.setBeforeLastWeek_CumulativeSaishinCount(0L);		//累計再診数
		//tsSum.setBeforeLastWeek_SairaiCountToday(0L);			//当日再来数
		tsSum.setBeforeLastWeek_CumulativeSairaiCount(0L);		//累計再来数
		//tsSum.setBeforeLastWeek_ShinkyuCountToday(0L);		//当日鍼灸保険数
		tsSum.setBeforeLastWeek_CumulativeShinkyuCount(0L);		//累計鍼灸保険数
		tsSum.setBeforeLastWeek_FreePassCount(0L); 	 			//フリーパス購入本数
		tsSum.setBeforeLastWeek_FirstRecurringRate(0f);			//お試し新患戻り率
		tsSum.setBeforeLastWeek_SecondRecurringRate(0f);		//新患２回目戻り率
		tsSum.setBeforeLastWeek_FifthRecurringRate(0f);			//新患５回目戻り率
		tsSum.setBeforeLastWeek_AverageVisitCount(0f);			//月中来院数
		tsSum.setBeforeLastWeek_TrafficPatientCount(0L);		//交通事故患者様数
		tsSum.setBeforeLastWeek_AverageTrafficPatientVisitCount(0f);	//交通事故月中来院数
		tsSum.setBeforeLastWeek_RecurringAllCount(0f);			//新患戻り人数
		tsSum.setBeforeLastWeek_SecondRecurringCount(0f);		//新患２回目戻り人数
		tsSum.setBeforeLastWeek_FifthRecurringCount(0f);		//新患５回目戻り人数
		tsSum.setBeforeLastWeek_OtameshiCount(0f);				//お試し人数
		tsSum.setBeforeLastWeek_OtameshiFirstRecurringCount(0f);//お試し->新患人数

		//先週
		tsSum.setLastWeek_OperatingDays(0L);					//営業日数
		tsSum.setLastWeek_SalesTarget(0L); 	 					//売上目標
		tsSum.setLastWeek_PromptSalesReport(0L);   				//売上速報
		tsSum.setLastWeek_SalesTargetDiff(0L);					//目標差異
		//tsSum.setLastWeek_SalesProceedsToday(0L);				//当日窓口金額
		tsSum.setLastWeek_CumulativeSalesProceeds(0L);			//累計窓口金額
		//tsSum.setLastWeek_VisitorsCountToday(0L);				//当日総来院数
		tsSum.setLastWeek_CumulativeVisitorsCount(0L); 			//累計総来院数
		//tsSum.setLastWeek_ShinkanCountToday(0L);				//当日新患数
		tsSum.setLastWeek_CumulativeShinkanCount(0L);			//累計新患数
		//tsSum.setLastWeek_SaishinCountToday(0L);				//当日再診数
		tsSum.setLastWeek_CumulativeSaishinCount(0L);			//累計再診数
		//tsSum.setLastWeek_SairaiCountToday(0L);				//当日再来数
		tsSum.setLastWeek_CumulativeSairaiCount(0L);			//累計再来数
		//tsSum.setLastWeek_ShinkyuCountToday(0L);				//当日鍼灸保険数
		tsSum.setLastWeek_CumulativeShinkyuCount(0L);			//累計鍼灸保険数
		tsSum.setLastWeek_FreePassCount(0L); 	 				//フリーパス購入本数
		tsSum.setLastWeek_FirstRecurringRate(0f);				//お試し新患戻り率
		tsSum.setLastWeek_SecondRecurringRate(0f);				//新患２回目戻り率
		tsSum.setLastWeek_FifthRecurringRate(0f);				//新患５回目戻り率
		tsSum.setLastWeek_AverageVisitCount(0f);				//月中来院数
		tsSum.setLastWeek_TrafficPatientCount(0L);				//交通事故患者様数
		tsSum.setLastWeek_AverageTrafficPatientVisitCount(0f);	//交通事故月中来院数
		tsSum.setLastWeek_RecurringAllCount(0f);				//新患戻り人数
		tsSum.setLastWeek_SecondRecurringCount(0f);				//新患２回目戻り人数
		tsSum.setLastWeek_FifthRecurringCount(0f);				//新患５回目戻り人数
		tsSum.setLastWeek_OtameshiCount(0f);					//お試し人数
		tsSum.setLastWeek_OtameshiFirstRecurringCount(0f);		//お試し->新患人数

		//前月
		tsSum.setLastMonth_OperatingDays(0L);					//営業日数
		tsSum.setLastMonth_SalesTarget(0L); 	 				//売上目標
		tsSum.setLastMonth_PromptSalesReport(0L);   			//売上速報
		tsSum.setLastMonth_SalesTargetDiff(0L);					//目標差異
		//tsSum.setLastMonth_SalesProceedsToday(0L);			//当日窓口金額
		tsSum.setLastMonth_CumulativeSalesProceeds(0L);			//累計窓口金額
		//tsSum.setLastMonth_VisitorsCountToday(0L);			//当日総来院数
		tsSum.setLastMonth_CumulativeVisitorsCount(0L); 		//累計総来院数
		//tsSum.setLastMonth_ShinkanCountToday(0L);				//当日新患数
		tsSum.setLastMonth_CumulativeShinkanCount(0L);			//累計新患数
		//tsSum.setLastMonth_SaishinCountToday(0L);				//当日再診数
		tsSum.setLastMonth_CumulativeSaishinCount(0L);			//累計再診数
		//tsSum.setLastMonth_SairaiCountToday(0L);				//当日再来数
		tsSum.setLastMonth_CumulativeSairaiCount(0L);			//累計再来数
		//tsSum.setLastMonth_ShinkyuCountToday(0L);				//当日鍼灸保険数
		tsSum.setLastMonth_CumulativeShinkyuCount(0L);			//累計鍼灸保険数
		tsSum.setLastMonth_FreePassCount(0L); 	 				//フリーパス購入本数
		tsSum.setLastMonth_FirstRecurringRate(0f);				//お試し新患戻り率
		tsSum.setLastMonth_SecondRecurringRate(0f);				//新患２回目戻り率
		tsSum.setLastMonth_FifthRecurringRate(0f);				//新患５回目戻り率
		tsSum.setLastMonth_AverageVisitCount(0f);				//月中来院数
		tsSum.setLastMonth_TrafficPatientCount(0L);				//交通事故患者様数
		tsSum.setLastMonth_AverageTrafficPatientVisitCount(0f);	//交通事故月中来院数
		tsSum.setLastMonth_RecurringAllCount(0f);				//新患戻り人数
		tsSum.setLastMonth_SecondRecurringCount(0f);			//新患２回目戻り人数
		tsSum.setLastMonth_FifthRecurringCount(0f);				//新患５回目戻り人数
		tsSum.setLastMonth_OtameshiCount(0f);					//お試し人数
		tsSum.setLastMonth_OtameshiFirstRecurringCount(0f);		//お試し->新患人数

		//前月同日

		tsSum.setLastMonthSame_PromptSalesReport(0L);   			//売上速報

		//前年同月
		tsSum.setYearAgoMonth_OperatingDays(0L);				//営業日数
		tsSum.setYearAgoMonth_SalesTarget(0L); 	 				//売上目標
		tsSum.setYearAgoMonth_PromptSalesReport(0L);			//売上速報
		tsSum.setYearAgoMonth_SalesTargetDiff(0L);				//目標差異
		//tsSum.setYearAgoMonth_SalesProceedsToday(0L);			//当日窓口金額
		tsSum.setYearAgoMonth_CumulativeSalesProceeds(0L);		//累計窓口金額
		//tsSum.setYearAgoMonth_VisitorsCountToday(0L);			//当日総来院数
		tsSum.setYearAgoMonth_CumulativeVisitorsCount(0L); 		//累計総来院数
		//tsSum.setYearAgoMonth_ShinkanCountToday(0L);			//当日新患数
		tsSum.setYearAgoMonth_CumulativeShinkanCount(0L);		//累計新患数
		//tsSum.setYearAgoMonth_SaishinCountToday(0L);			//当日再診数
		tsSum.setYearAgoMonth_CumulativeSaishinCount(0L);		//累計再診数
		//tsSum.setYearAgoMonth_SairaiCountToday(0L);			//当日再来数
		tsSum.setYearAgoMonth_CumulativeSairaiCount(0L);		//累計再来数
		//tsSum.setYearAgoMonth_ShinkyuCountToday(0L);			//当日鍼灸保険数
		tsSum.setYearAgoMonth_CumulativeShinkyuCount(0L);		//累計鍼灸保険数
		tsSum.setYearAgoMonth_FreePassCount(0L); 	 			//フリーパス購入本数
		tsSum.setYearAgoMonth_FirstRecurringRate(0f);			//お試し新患戻り率
		tsSum.setYearAgoMonth_SecondRecurringRate(0f);			//新患２回目戻り率
		tsSum.setYearAgoMonth_FifthRecurringRate(0f);			//新患５回目戻り率
		tsSum.setYearAgoMonth_AverageVisitCount(0f);			//月中来院数
		tsSum.setYearAgoMonth_TrafficPatientCount(0L);			//交通事故患者様数
		tsSum.setYearAgoMonth_AverageTrafficPatientVisitCount(0f);	//交通事故月中来院数
		tsSum.setYearAgoMonth_RecurringAllCount(0f);			//新患戻り人数
		tsSum.setYearAgoMonth_SecondRecurringCount(0f);			//新患２回目戻り人数
		tsSum.setYearAgoMonth_FifthRecurringCount(0f);			//新患５回目戻り人数
		tsSum.setYearAgoMonth_OtameshiCount(0f);					//お試し人数
		tsSum.setYearAgoMonth_OtameshiFirstRecurringCount(0f);		//お試し->新患人数

		//平均取得のための営業日数最大値
		Long thisMonth_OperatinDayMax = 0L;
		Long beforeLastWeek_OperatinDayMax = 0L;
		Long lastWeek_OperatinDayMax = 0L;
		Long lastMonth_OperatinDayMax = 0L;
		Long yearAgoMonth_OperatinDayMax = 0L;

		for (TenpoSummaryDto ts : tsItems) {

			// 今月

			//営業日数
			if (ts.getThisMonth_OperatingDays() != null) {
				tsSum.setThisMonth_OperatingDays(tsSum.getThisMonth_OperatingDays() + ts.getThisMonth_OperatingDays());
				if(thisMonth_OperatinDayMax < ts.getThisMonth_OperatingDays()) {
					thisMonth_OperatinDayMax = ts.getThisMonth_OperatingDays();
				}
			}
			//売上目標、売上速報、目標差異
			if (ts.getThisMonth_SalesTarget() != null) {
				tsSum.setThisMonth_SalesTarget(tsSum.getThisMonth_SalesTarget() + ts.getThisMonth_SalesTarget());
			}
			if (ts.getThisMonth_PromptSalesReport() != null) {
				tsSum.setThisMonth_PromptSalesReport(tsSum.getThisMonth_PromptSalesReport() + ts.getThisMonth_PromptSalesReport());
			}
			if (ts.getThisMonth_SalesTargetDiff() != null) {
				tsSum.setThisMonth_SalesTargetDiff(tsSum.getThisMonth_SalesTargetDiff() + ts.getThisMonth_SalesTargetDiff());
			}

			//月末着地予測
			tsSum.setThisMonth_ExpectedLanding(tsSum.getThisMonth_ExpectedLanding() + ts.getThisMonth_ExpectedLanding());

			//当日窓口金額、累計窓口金額
			tsSum.setThisMonth_SalesProceedsToday(tsSum.getThisMonth_SalesProceedsToday() + ts.getThisMonth_SalesProceedsToday());
			tsSum.setThisMonth_CumulativeSalesProceeds(tsSum.getThisMonth_CumulativeSalesProceeds() + ts.getThisMonth_CumulativeSalesProceeds());
			//当日総来院数、累計総来院数
			tsSum.setThisMonth_VisitorsCountToday(tsSum.getThisMonth_VisitorsCountToday() + ts.getThisMonth_VisitorsCountToday());
			tsSum.setThisMonth_CumulativeVisitorsCount(tsSum.getThisMonth_CumulativeVisitorsCount() + ts.getThisMonth_CumulativeVisitorsCount());
			//当日新患数、累計新患数
			tsSum.setThisMonth_ShinkanCountToday(tsSum.getThisMonth_ShinkanCountToday() + ts.getThisMonth_ShinkanCountToday());
			tsSum.setThisMonth_CumulativeShinkanCount(tsSum.getThisMonth_CumulativeShinkanCount() + ts.getThisMonth_CumulativeShinkanCount());
			//当日再診数、累計再診数
			tsSum.setThisMonth_SaishinCountToday(tsSum.getThisMonth_SaishinCountToday() + ts.getThisMonth_SaishinCountToday());
			tsSum.setThisMonth_CumulativeSaishinCount(tsSum.getThisMonth_CumulativeSaishinCount() + ts.getThisMonth_CumulativeSaishinCount());
			//当日再来数、累計再来数
			tsSum.setThisMonth_SairaiCountToday(tsSum.getThisMonth_SairaiCountToday() + ts.getThisMonth_SairaiCountToday());
			tsSum.setThisMonth_CumulativeSairaiCount(tsSum.getThisMonth_CumulativeSairaiCount() + ts.getThisMonth_CumulativeSairaiCount());
			//当日鍼灸保険数、累計鍼灸保険数
			tsSum.setThisMonth_ShinkyuCountToday(tsSum.getThisMonth_ShinkyuCountToday() + ts.getThisMonth_ShinkyuCountToday());
			tsSum.setThisMonth_CumulativeShinkyuCount(tsSum.getThisMonth_CumulativeShinkyuCount() + ts.getThisMonth_CumulativeShinkyuCount());
			//フリーパス購入本数
			if (ts.getThisMonth_FreePassCount() != null) {
				tsSum.setThisMonth_FreePassCount(tsSum.getThisMonth_FreePassCount() + ts.getThisMonth_FreePassCount());
			}
			//月中来院数
			if (ts.getThisMonth_AverageVisitCount() != null) {
				tsSum.setThisMonth_AverageVisitCount(tsSum.getThisMonth_AverageVisitCount() + ts.getThisMonth_AverageVisitCount());
			}
			//交通事故患者様数
			if (ts.getThisMonth_TrafficPatientCount() != null) {
				tsSum.setThisMonth_TrafficPatientCount(tsSum.getThisMonth_TrafficPatientCount() + ts.getThisMonth_TrafficPatientCount());
			}
			//交通事故月中来院数
			if (ts.getThisMonth_AverageTrafficPatientVisitCount() != null) {
				tsSum.setThisMonth_AverageTrafficPatientVisitCount(tsSum.getThisMonth_AverageTrafficPatientVisitCount() + ts.getThisMonth_AverageTrafficPatientVisitCount());
			}
			//新患戻り人数
			if (ts.getThisMonth_RecurringAllCount() != null) {
				tsSum.setThisMonth_RecurringAllCount(tsSum.getThisMonth_RecurringAllCount() + ts.getThisMonth_RecurringAllCount());
			}
			//新患２回目戻り人数
			if (ts.getThisMonth_SecondRecurringCount() != null) {
				tsSum.setThisMonth_SecondRecurringCount(tsSum.getThisMonth_SecondRecurringCount() + ts.getThisMonth_SecondRecurringCount());
			}
			//新患５回目戻り人数
			if (ts.getThisMonth_FifthRecurringCount() != null) {
				tsSum.setThisMonth_FifthRecurringCount(tsSum.getThisMonth_FifthRecurringCount() + ts.getThisMonth_FifthRecurringCount());
			}
			//お試し人数
			if (ts.getThisMonth_OtameshiCount() != null) {
				tsSum.setThisMonth_OtameshiCount(tsSum.getThisMonth_OtameshiCount() + ts.getThisMonth_OtameshiCount());
			}
			//お試し新患人数
			if (ts.getThisMonth_OtameshiFirstRecurringCount() != null) {
				tsSum.setThisMonth_OtameshiFirstRecurringCount(tsSum.getThisMonth_OtameshiFirstRecurringCount() + ts.getThisMonth_OtameshiFirstRecurringCount());
			}

			// 前日時点

			//売上目標、目標差異
			if (ts.getCurrent_SalesTarget() != null) {
				tsSum.setCurrent_SalesTarget(tsSum.getCurrent_SalesTarget() + ts.getCurrent_SalesTarget());
			}
			if (ts.getCurrent_SalesTargetDiff() != null) {
				tsSum.setCurrent_SalesTargetDiff(tsSum.getCurrent_SalesTargetDiff() + ts.getCurrent_SalesTargetDiff());
			}

			// 先々週

			//営業日数
			if (ts.getBeforeLastWeek_OperatingDays() != null) {
				tsSum.setBeforeLastWeek_OperatingDays(tsSum.getBeforeLastWeek_OperatingDays() + ts.getBeforeLastWeek_OperatingDays());
				if(beforeLastWeek_OperatinDayMax < ts.getBeforeLastWeek_OperatingDays()) {
					beforeLastWeek_OperatinDayMax = ts.getBeforeLastWeek_OperatingDays();
				}
			}
			//売上目標、売上速報、目標差異
			if (ts.getBeforeLastWeek_SalesTarget() != null) {
				tsSum.setBeforeLastWeek_SalesTarget(tsSum.getBeforeLastWeek_SalesTarget() + ts.getBeforeLastWeek_SalesTarget());
			}
			if (ts.getBeforeLastWeek_PromptSalesReport() != null) {
				tsSum.setBeforeLastWeek_PromptSalesReport(tsSum.getBeforeLastWeek_PromptSalesReport() + ts.getBeforeLastWeek_PromptSalesReport());
			}
			if (ts.getBeforeLastWeek_SalesTargetDiff() != null) {
				tsSum.setBeforeLastWeek_SalesTargetDiff(tsSum.getBeforeLastWeek_SalesTargetDiff() + ts.getBeforeLastWeek_SalesTargetDiff());
			}
			//当日窓口金額、累計窓口金額
			//if (ts.getBeforeLastWeek_SalesProceedsToday() != null) {
			//	tsSum.setBeforeLastWeek_SalesProceedsToday(tsSum.getBeforeLastWeek_SalesProceedsToday() + ts.getBeforeLastWeek_SalesProceedsToday());
			//}
			if (ts.getBeforeLastWeek_CumulativeSalesProceeds() != null) {
				tsSum.setBeforeLastWeek_CumulativeSalesProceeds(tsSum.getBeforeLastWeek_CumulativeSalesProceeds() + ts.getBeforeLastWeek_CumulativeSalesProceeds());
			}
			//当日総来院数、累計総来院数
			//if (ts.getBeforeLastWeek_VisitorsCountToday() != null) {
			//	tsSum.setBeforeLastWeek_VisitorsCountToday(tsSum.getBeforeLastWeek_VisitorsCountToday() + ts.getBeforeLastWeek_VisitorsCountToday());
			//}
			if (ts.getBeforeLastWeek_CumulativeVisitorsCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeVisitorsCount(tsSum.getBeforeLastWeek_CumulativeVisitorsCount() + ts.getBeforeLastWeek_CumulativeVisitorsCount());
			}
			//当日新患数、累計新患数
			//if (ts.getBeforeLastWeek_ShinkanCountToday() != null) {
			//	tsSum.setBeforeLastWeek_ShinkanCountToday(tsSum.getBeforeLastWeek_ShinkanCountToday() + ts.getBeforeLastWeek_ShinkanCountToday());
			//}
			if (ts.getBeforeLastWeek_CumulativeShinkanCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeShinkanCount(tsSum.getBeforeLastWeek_CumulativeShinkanCount() + ts.getBeforeLastWeek_CumulativeShinkanCount());
			}
			//当日再診数、累計再診数
			//if (ts.getBeforeLastWeek_SaishinCountToday() != null) {
			//	tsSum.setBeforeLastWeek_SaishinCountToday(tsSum.getBeforeLastWeek_SaishinCountToday() + ts.getBeforeLastWeek_SaishinCountToday());
			//}
			if (ts.getBeforeLastWeek_CumulativeSaishinCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeSaishinCount(tsSum.getBeforeLastWeek_CumulativeSaishinCount() + ts.getBeforeLastWeek_CumulativeSaishinCount());
			}
			//当日再来数、累計再来数
			//if (ts.getBeforeLastWeek_SairaiCountToday() != null) {
			//	tsSum.setBeforeLastWeek_SairaiCountToday(tsSum.getBeforeLastWeek_SairaiCountToday() + ts.getBeforeLastWeek_SairaiCountToday());
			//}
			if (ts.getBeforeLastWeek_CumulativeSairaiCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeSairaiCount(tsSum.getBeforeLastWeek_CumulativeSairaiCount() + ts.getBeforeLastWeek_CumulativeSairaiCount());
			}
			//当日鍼灸保険数、累計鍼灸保険数
			//if (ts.getBeforeLastWeek_ShinkyuCountToday() != null) {
			//	tsSum.setBeforeLastWeek_ShinkyuCountToday(tsSum.getBeforeLastWeek_ShinkyuCountToday() + ts.getBeforeLastWeek_ShinkyuCountToday());
			//}
			if (ts.getBeforeLastWeek_CumulativeShinkyuCount() != null) {
				tsSum.setBeforeLastWeek_CumulativeShinkyuCount(tsSum.getBeforeLastWeek_CumulativeShinkyuCount() + ts.getBeforeLastWeek_CumulativeShinkyuCount());
			}
			//フリーパス購入本数
			if (ts.getBeforeLastWeek_FreePassCount() != null) {
				tsSum.setBeforeLastWeek_FreePassCount(tsSum.getBeforeLastWeek_FreePassCount() + ts.getBeforeLastWeek_FreePassCount());
			}
			//月中来院数
			if (ts.getBeforeLastWeek_AverageVisitCount() != null) {
				tsSum.setBeforeLastWeek_AverageVisitCount(tsSum.getBeforeLastWeek_AverageVisitCount() + ts.getBeforeLastWeek_AverageVisitCount());
			}
			//交通事故患者様数
			if (ts.getBeforeLastWeek_TrafficPatientCount() != null) {
				tsSum.setBeforeLastWeek_TrafficPatientCount(tsSum.getBeforeLastWeek_TrafficPatientCount() + ts.getBeforeLastWeek_TrafficPatientCount());
			}
			//交通事故月中来院数
			if (ts.getBeforeLastWeek_AverageTrafficPatientVisitCount() != null) {
				tsSum.setBeforeLastWeek_AverageTrafficPatientVisitCount(tsSum.getBeforeLastWeek_AverageTrafficPatientVisitCount() + ts.getBeforeLastWeek_AverageTrafficPatientVisitCount());
			}
			//新患戻り人数
			if (ts.getBeforeLastWeek_RecurringAllCount() != null) {
				tsSum.setBeforeLastWeek_RecurringAllCount(tsSum.getBeforeLastWeek_RecurringAllCount() + ts.getBeforeLastWeek_RecurringAllCount());
			}
			//新患２回目戻り人数
			if (ts.getBeforeLastWeek_SecondRecurringCount() != null) {
				tsSum.setBeforeLastWeek_SecondRecurringCount(tsSum.getBeforeLastWeek_SecondRecurringCount() + ts.getBeforeLastWeek_SecondRecurringCount());
			}
			//新患５回目戻り人数
			if (ts.getBeforeLastWeek_FifthRecurringCount() != null) {
				tsSum.setBeforeLastWeek_FifthRecurringCount(tsSum.getBeforeLastWeek_FifthRecurringCount() + ts.getBeforeLastWeek_FifthRecurringCount());
			}
			//お試し人数
			if (ts.getBeforeLastWeek_OtameshiCount() != null) {
				tsSum.setBeforeLastWeek_OtameshiCount(tsSum.getBeforeLastWeek_OtameshiCount() + ts.getBeforeLastWeek_OtameshiCount());
			}
			//お試し新患人数
			if (ts.getBeforeLastWeek_OtameshiFirstRecurringCount() != null) {
				tsSum.setBeforeLastWeek_OtameshiFirstRecurringCount(tsSum.getBeforeLastWeek_OtameshiFirstRecurringCount() + ts.getBeforeLastWeek_OtameshiFirstRecurringCount());
			}

			// 先週

			//営業日数
			if (ts.getLastWeek_OperatingDays() != null) {
				tsSum.setLastWeek_OperatingDays(tsSum.getLastWeek_OperatingDays() + ts.getLastWeek_OperatingDays());
				if(lastWeek_OperatinDayMax < ts.getLastWeek_OperatingDays()) {
					lastWeek_OperatinDayMax = ts.getLastWeek_OperatingDays();
				}
			}
			//売上目標、売上速報、目標差異
			if (ts.getLastWeek_SalesTarget() != null) {
				tsSum.setLastWeek_SalesTarget(tsSum.getLastWeek_SalesTarget() + ts.getLastWeek_SalesTarget());
			}
			if (ts.getLastWeek_PromptSalesReport() != null) {
				tsSum.setLastWeek_PromptSalesReport(tsSum.getLastWeek_PromptSalesReport() + ts.getLastWeek_PromptSalesReport());
			}
			if (ts.getLastWeek_SalesTargetDiff() != null) {
				tsSum.setLastWeek_SalesTargetDiff(tsSum.getLastWeek_SalesTargetDiff() + ts.getLastWeek_SalesTargetDiff());
			}
			//当日窓口金額、累計窓口金額
			//if (ts.getLastWeek_SalesProceedsToday() != null) {
			//	tsSum.setLastWeek_SalesProceedsToday(tsSum.getLastWeek_SalesProceedsToday() + ts.getLastWeek_SalesProceedsToday());
			//}
			if (ts.getLastWeek_CumulativeSalesProceeds() != null) {
				tsSum.setLastWeek_CumulativeSalesProceeds(tsSum.getLastWeek_CumulativeSalesProceeds() + ts.getLastWeek_CumulativeSalesProceeds());
			}
			//当日総来院数、累計総来院数
			//if (ts.getLastWeek_VisitorsCountToday() != null) {
			//	tsSum.setLastWeek_VisitorsCountToday(tsSum.getLastWeek_VisitorsCountToday() + ts.getLastWeek_VisitorsCountToday());
			//}
			if (ts.getLastWeek_CumulativeVisitorsCount() != null) {
				tsSum.setLastWeek_CumulativeVisitorsCount(tsSum.getLastWeek_CumulativeVisitorsCount() + ts.getLastWeek_CumulativeVisitorsCount());
			}
			//当日新患数、累計新患数
			//if (ts.getLastWeek_ShinkanCountToday() != null) {
			//	tsSum.setLastWeek_ShinkanCountToday(tsSum.getLastWeek_ShinkanCountToday() + ts.getLastWeek_ShinkanCountToday());
			//}
			if (ts.getLastWeek_CumulativeShinkanCount() != null) {
				tsSum.setLastWeek_CumulativeShinkanCount(tsSum.getLastWeek_CumulativeShinkanCount() + ts.getLastWeek_CumulativeShinkanCount());
			}
			//当日再診数、累計再診数
			//if (ts.getLastWeek_SaishinCountToday() != null) {
			//	tsSum.setLastWeek_SaishinCountToday(tsSum.getLastWeek_SaishinCountToday() + ts.getLastWeek_SaishinCountToday());
			//}
			if (ts.getLastWeek_CumulativeSaishinCount() != null) {
				tsSum.setLastWeek_CumulativeSaishinCount(tsSum.getLastWeek_CumulativeSaishinCount() + ts.getLastWeek_CumulativeSaishinCount());
			}
			//当日再来数、累計再来数
			//if (ts.getLastWeek_SairaiCountToday() != null) {
			//	tsSum.setLastWeek_SairaiCountToday(tsSum.getLastWeek_SairaiCountToday() + ts.getLastWeek_SairaiCountToday());
			//}
			if (ts.getLastWeek_CumulativeSairaiCount() != null) {
				tsSum.setLastWeek_CumulativeSairaiCount(tsSum.getLastWeek_CumulativeSairaiCount() + ts.getLastWeek_CumulativeSairaiCount());
			}
			//当日鍼灸保険数、累計鍼灸保険数
			//if (ts.getLastWeek_ShinkyuCountToday() != null) {
			//	tsSum.setLastWeek_ShinkyuCountToday(tsSum.getLastWeek_ShinkyuCountToday() + ts.getLastWeek_ShinkyuCountToday());
			//}
			if (ts.getLastWeek_CumulativeShinkyuCount() != null) {
				tsSum.setLastWeek_CumulativeShinkyuCount(tsSum.getLastWeek_CumulativeShinkyuCount() + ts.getLastWeek_CumulativeShinkyuCount());
			}
			//フリーパス購入本数
			if (ts.getLastWeek_FreePassCount() != null) {
				tsSum.setLastWeek_FreePassCount(tsSum.getLastWeek_FreePassCount() + ts.getLastWeek_FreePassCount());
			}
			//月中来院数
			if (ts.getLastWeek_AverageVisitCount() != null) {
				tsSum.setLastWeek_AverageVisitCount(tsSum.getLastWeek_AverageVisitCount() + ts.getLastWeek_AverageVisitCount());
			}
			//交通事故患者様数
			if (ts.getLastWeek_TrafficPatientCount() != null) {
				tsSum.setLastWeek_TrafficPatientCount(tsSum.getLastWeek_TrafficPatientCount() + ts.getLastWeek_TrafficPatientCount());
			}
			//交通事故月中来院数
			if (ts.getLastWeek_AverageTrafficPatientVisitCount() != null) {
				tsSum.setLastWeek_AverageTrafficPatientVisitCount(tsSum.getLastWeek_AverageTrafficPatientVisitCount() + ts.getLastWeek_AverageTrafficPatientVisitCount());
			}
			//新患戻り人数
			if (ts.getLastWeek_RecurringAllCount() != null) {
				tsSum.setLastWeek_RecurringAllCount(tsSum.getLastWeek_RecurringAllCount() + ts.getLastWeek_RecurringAllCount());
			}
			//新患２回目戻り人数
			if (ts.getLastWeek_SecondRecurringCount() != null) {
				tsSum.setLastWeek_SecondRecurringCount(tsSum.getLastWeek_SecondRecurringCount() + ts.getLastWeek_SecondRecurringCount());
			}
			//新患５回目戻り人数
			if (ts.getLastWeek_FifthRecurringCount() != null) {
				tsSum.setLastWeek_FifthRecurringCount(tsSum.getLastWeek_FifthRecurringCount() + ts.getLastWeek_FifthRecurringCount());
			}
			//お試し人数
			if (ts.getLastWeek_OtameshiCount() != null) {
				tsSum.setLastWeek_OtameshiCount(tsSum.getLastWeek_OtameshiCount() + ts.getLastWeek_OtameshiCount());
			}
			//お試し新患人数
			if (ts.getLastWeek_OtameshiFirstRecurringCount() != null) {
				tsSum.setLastWeek_OtameshiFirstRecurringCount(tsSum.getLastWeek_OtameshiFirstRecurringCount() + ts.getLastWeek_OtameshiFirstRecurringCount());
			}

			// 前月

			//営業日数
			if (ts.getLastMonth_OperatingDays() != null) {
				tsSum.setLastMonth_OperatingDays(tsSum.getLastMonth_OperatingDays() + ts.getLastMonth_OperatingDays());
				if(lastMonth_OperatinDayMax < ts.getLastMonth_OperatingDays()) {
					lastMonth_OperatinDayMax = ts.getLastMonth_OperatingDays();
				}
			}
			//売上目標、売上速報、目標差異
			if (ts.getLastMonth_SalesTarget() != null) {
				tsSum.setLastMonth_SalesTarget(tsSum.getLastMonth_SalesTarget() + ts.getLastMonth_SalesTarget());
			}
			if (ts.getLastMonth_PromptSalesReport() != null) {
				tsSum.setLastMonth_PromptSalesReport(tsSum.getLastMonth_PromptSalesReport() + ts.getLastMonth_PromptSalesReport());
			}
			if (ts.getLastMonth_SalesTargetDiff() != null) {
				tsSum.setLastMonth_SalesTargetDiff(tsSum.getLastMonth_SalesTargetDiff() + ts.getLastMonth_SalesTargetDiff());
			}
			//当日窓口金額、累計窓口金額
			//if (ts.getLastMonth_SalesProceedsToday() != null) {
			//	tsSum.setLastMonth_SalesProceedsToday(tsSum.getLastMonth_SalesProceedsToday() + ts.getLastMonth_SalesProceedsToday());
			//}
			if (ts.getLastMonth_CumulativeSalesProceeds() != null) {
				tsSum.setLastMonth_CumulativeSalesProceeds(tsSum.getLastMonth_CumulativeSalesProceeds() + ts.getLastMonth_CumulativeSalesProceeds());
			}
			//当日総来院数、累計総来院数
			//if (ts.getLastMonth_VisitorsCountToday() != null) {
			//	tsSum.setLastMonth_VisitorsCountToday(tsSum.getLastMonth_VisitorsCountToday() + ts.getLastMonth_VisitorsCountToday());
			//}
			if (ts.getLastMonth_CumulativeVisitorsCount() != null) {
				tsSum.setLastMonth_CumulativeVisitorsCount(tsSum.getLastMonth_CumulativeVisitorsCount() + ts.getLastMonth_CumulativeVisitorsCount());
			}
			//当日新患数、累計新患数
			//if (ts.getLastMonth_ShinkanCountToday() != null) {
			//	tsSum.setLastMonth_ShinkanCountToday(tsSum.getLastMonth_ShinkanCountToday() + ts.getLastMonth_ShinkanCountToday());
			//}
			if (ts.getLastMonth_CumulativeShinkanCount() != null) {
				tsSum.setLastMonth_CumulativeShinkanCount(tsSum.getLastMonth_CumulativeShinkanCount() + ts.getLastMonth_CumulativeShinkanCount());
			}
			//当日再診数、累計再診数
			//if (ts.getLastMonth_SaishinCountToday() != null) {
			//	tsSum.setLastMonth_SaishinCountToday(tsSum.getLastMonth_SaishinCountToday() + ts.getLastMonth_SaishinCountToday());
			//}
			if (ts.getLastMonth_CumulativeSaishinCount() != null) {
				tsSum.setLastMonth_CumulativeSaishinCount(tsSum.getLastMonth_CumulativeSaishinCount() + ts.getLastMonth_CumulativeSaishinCount());
			}
			//当日再来数、累計再来数
			//if (ts.getLastMonth_SairaiCountToday() != null) {
			//	tsSum.setLastMonth_SairaiCountToday(tsSum.getLastMonth_SairaiCountToday() + ts.getLastMonth_SairaiCountToday());
			//}
			if (ts.getLastMonth_CumulativeSairaiCount() != null) {
				tsSum.setLastMonth_CumulativeSairaiCount(tsSum.getLastMonth_CumulativeSairaiCount() + ts.getLastMonth_CumulativeSairaiCount());
			}
			//当日鍼灸保険数、累計鍼灸保険数
			//if (ts.getLastMonth_ShinkyuCountToday() != null) {
			//	tsSum.setLastMonth_ShinkyuCountToday(tsSum.getLastMonth_ShinkyuCountToday() + ts.getLastMonth_ShinkyuCountToday());
			///}
			if (ts.getLastMonth_CumulativeShinkyuCount() != null) {
				tsSum.setLastMonth_CumulativeShinkyuCount(tsSum.getLastMonth_CumulativeShinkyuCount() + ts.getLastMonth_CumulativeShinkyuCount());
			}
			//フリーパス購入本数
			if (ts.getLastMonth_FreePassCount() != null) {
				tsSum.setLastMonth_FreePassCount(tsSum.getLastMonth_FreePassCount() + ts.getLastMonth_FreePassCount());
			}
			//月中来院数
			if (ts.getLastMonth_AverageVisitCount() != null) {
				tsSum.setLastMonth_AverageVisitCount(tsSum.getLastMonth_AverageVisitCount() + ts.getLastMonth_AverageVisitCount());
			}
			//交通事故患者様数
			if (ts.getLastMonth_TrafficPatientCount() != null) {
				tsSum.setLastMonth_TrafficPatientCount(tsSum.getLastMonth_TrafficPatientCount() + ts.getLastMonth_TrafficPatientCount());
			}
			//交通事故月中来院数
			if (ts.getLastMonth_AverageTrafficPatientVisitCount() != null) {
				tsSum.setLastMonth_AverageTrafficPatientVisitCount(tsSum.getLastMonth_AverageTrafficPatientVisitCount() + ts.getLastMonth_AverageTrafficPatientVisitCount());
			}
			//新患戻り人数
			if (ts.getLastMonth_RecurringAllCount() != null) {
				tsSum.setLastMonth_RecurringAllCount(tsSum.getLastMonth_RecurringAllCount() + ts.getLastMonth_RecurringAllCount());
			}
			//新患２回目戻り人数
			if (ts.getLastMonth_SecondRecurringCount() != null) {
				tsSum.setLastMonth_SecondRecurringCount(tsSum.getLastMonth_SecondRecurringCount() + ts.getLastMonth_SecondRecurringCount());
			}
			//新患５回目戻り人数
			if (ts.getLastMonth_FifthRecurringCount() != null) {
				tsSum.setLastMonth_FifthRecurringCount(tsSum.getLastMonth_FifthRecurringCount() + ts.getLastMonth_FifthRecurringCount());
			}
			//お試し人数
			if (ts.getLastMonth_OtameshiCount() != null) {
				tsSum.setLastMonth_OtameshiCount(tsSum.getLastMonth_OtameshiCount() + ts.getLastMonth_OtameshiCount());
			}
			//お試し新患人数
			if (ts.getLastMonth_OtameshiFirstRecurringCount() != null) {
				tsSum.setLastMonth_OtameshiFirstRecurringCount(tsSum.getLastMonth_OtameshiFirstRecurringCount() + ts.getLastMonth_OtameshiFirstRecurringCount());
			}

			//前月同日

			//売上速報
			if (ts.getLastMonthSame_PromptSalesReport() != null) {
				tsSum.setLastMonthSame_PromptSalesReport(tsSum.getLastMonthSame_PromptSalesReport() + ts.getLastMonthSame_PromptSalesReport());
			}

			// 前年同月

			//営業日数
			if (ts.getYearAgoMonth_OperatingDays() != null) {
				tsSum.setYearAgoMonth_OperatingDays(tsSum.getYearAgoMonth_OperatingDays() + ts.getYearAgoMonth_OperatingDays());
				if(yearAgoMonth_OperatinDayMax < ts.getYearAgoMonth_OperatingDays()) {
					yearAgoMonth_OperatinDayMax = ts.getYearAgoMonth_OperatingDays();
				}
			}
			//売上目標、売上速報、目標差異
			if (ts.getYearAgoMonth_SalesTarget() != null) {
				tsSum.setYearAgoMonth_SalesTarget(tsSum.getYearAgoMonth_SalesTarget() + ts.getYearAgoMonth_SalesTarget());
			}
			if (ts.getYearAgoMonth_PromptSalesReport() != null) {
				tsSum.setYearAgoMonth_PromptSalesReport(tsSum.getYearAgoMonth_PromptSalesReport() + ts.getYearAgoMonth_PromptSalesReport());
			}
			if (ts.getYearAgoMonth_SalesTargetDiff() != null) {
				tsSum.setYearAgoMonth_SalesTargetDiff(tsSum.getYearAgoMonth_SalesTargetDiff() + ts.getYearAgoMonth_SalesTargetDiff());
			}
			//当日窓口金額、累計窓口金額
			//if (ts.getYearAgoMonth_SalesProceedsToday() != null) {
			//	tsSum.setYearAgoMonth_SalesProceedsToday(tsSum.getYearAgoMonth_SalesProceedsToday() + ts.getYearAgoMonth_SalesProceedsToday());
			//}
			if (ts.getYearAgoMonth_CumulativeSalesProceeds() != null) {
				tsSum.setYearAgoMonth_CumulativeSalesProceeds(tsSum.getYearAgoMonth_CumulativeSalesProceeds() + ts.getYearAgoMonth_CumulativeSalesProceeds());
			}
			//当日総来院数、累計総来院数
			//if (ts.getYearAgoMonth_VisitorsCountToday() != null) {
			//	tsSum.setYearAgoMonth_VisitorsCountToday(tsSum.getYearAgoMonth_VisitorsCountToday() + ts.getYearAgoMonth_VisitorsCountToday());
			//}
			if ( ts.getYearAgoMonth_CumulativeVisitorsCount() != null) {
				tsSum.setYearAgoMonth_CumulativeVisitorsCount(tsSum.getYearAgoMonth_CumulativeVisitorsCount() + ts.getYearAgoMonth_CumulativeVisitorsCount());
			}
			//当日新患数、累計新患数
			//if (ts.getYearAgoMonth_ShinkanCountToday() != null) {
			//	tsSum.setYearAgoMonth_ShinkanCountToday(tsSum.getYearAgoMonth_ShinkanCountToday() + ts.getYearAgoMonth_ShinkanCountToday());
			//}
			if (ts.getYearAgoMonth_CumulativeShinkanCount() != null) {
				tsSum.setYearAgoMonth_CumulativeShinkanCount(tsSum.getYearAgoMonth_CumulativeShinkanCount() + ts.getYearAgoMonth_CumulativeShinkanCount());
			}
			//当日再診数、累計再診数
			//if (ts.getYearAgoMonth_SaishinCountToday() != null) {
			//	tsSum.setYearAgoMonth_SaishinCountToday(tsSum.getYearAgoMonth_SaishinCountToday() + ts.getYearAgoMonth_SaishinCountToday());
			//}
			if (ts.getYearAgoMonth_CumulativeSaishinCount() != null) {
				tsSum.setYearAgoMonth_CumulativeSaishinCount(tsSum.getYearAgoMonth_CumulativeSaishinCount() + ts.getYearAgoMonth_CumulativeSaishinCount());
			}
			//当日再来数、累計再来数
			//if (ts.getYearAgoMonth_SairaiCountToday() != null) {
			//	tsSum.setYearAgoMonth_SairaiCountToday(tsSum.getYearAgoMonth_SairaiCountToday() + ts.getYearAgoMonth_SairaiCountToday());
			//}
			if (ts.getYearAgoMonth_CumulativeSairaiCount() != null) {
				tsSum.setYearAgoMonth_CumulativeSairaiCount(tsSum.getYearAgoMonth_CumulativeSairaiCount() + ts.getYearAgoMonth_CumulativeSairaiCount());
			}
			//当日鍼灸保険数、累計鍼灸保険数
			//if (ts.getYearAgoMonth_ShinkyuCountToday() != null) {
			//	tsSum.setYearAgoMonth_ShinkyuCountToday(tsSum.getYearAgoMonth_ShinkyuCountToday() + ts.getYearAgoMonth_ShinkyuCountToday());
			//}
			if (ts.getYearAgoMonth_CumulativeShinkyuCount() != null) {
				tsSum.setYearAgoMonth_CumulativeShinkyuCount(tsSum.getYearAgoMonth_CumulativeShinkyuCount() + ts.getYearAgoMonth_CumulativeShinkyuCount());
			}
			//フリーパス購入本数
			if (ts.getYearAgoMonth_FreePassCount() != null) {
				tsSum.setYearAgoMonth_FreePassCount(tsSum.getYearAgoMonth_FreePassCount() + ts.getYearAgoMonth_FreePassCount());
			}
			//月中来院数
			if(ts.getYearAgoMonth_AverageVisitCount() != null) {
				tsSum.setYearAgoMonth_AverageVisitCount(tsSum.getYearAgoMonth_AverageVisitCount() + ts.getYearAgoMonth_AverageVisitCount());
			}
			//交通事故患者様数
			if(ts.getYearAgoMonth_TrafficPatientCount() != null) {
				tsSum.setYearAgoMonth_TrafficPatientCount(tsSum.getYearAgoMonth_TrafficPatientCount() + ts.getYearAgoMonth_TrafficPatientCount());
			}
			//交通事故月中来院数
			if(ts.getYearAgoMonth_AverageTrafficPatientVisitCount() != null) {
				tsSum.setYearAgoMonth_AverageTrafficPatientVisitCount(tsSum.getYearAgoMonth_AverageTrafficPatientVisitCount() + ts.getYearAgoMonth_AverageTrafficPatientVisitCount());
			}
			//新患戻り人数
			if(ts.getYearAgoMonth_RecurringAllCount() != null) {
				tsSum.setYearAgoMonth_RecurringAllCount(tsSum.getYearAgoMonth_RecurringAllCount() + ts.getYearAgoMonth_RecurringAllCount());
			}
			//新患２回目戻り人数
			if(ts.getYearAgoMonth_SecondRecurringCount() != null) {
				tsSum.setYearAgoMonth_SecondRecurringCount(tsSum.getYearAgoMonth_SecondRecurringCount() + ts.getYearAgoMonth_SecondRecurringCount());
			}
			//新患５回目戻り人数
			if(ts.getYearAgoMonth_FifthRecurringCount() != null) {
				tsSum.setYearAgoMonth_FifthRecurringCount(tsSum.getYearAgoMonth_FifthRecurringCount() + ts.getYearAgoMonth_FifthRecurringCount());
			}
			//お試し人数
			if (ts.getYearAgoMonth_OtameshiCount() != null) {
				tsSum.setYearAgoMonth_OtameshiCount(tsSum.getYearAgoMonth_OtameshiCount() + ts.getYearAgoMonth_OtameshiCount());
			}
			//お試し新患人数
			if (ts.getYearAgoMonth_OtameshiFirstRecurringCount() != null) {
				tsSum.setYearAgoMonth_OtameshiFirstRecurringCount(tsSum.getYearAgoMonth_OtameshiFirstRecurringCount() + ts.getYearAgoMonth_OtameshiFirstRecurringCount());
			}
	    }

		// 戻り率を計算
		// 今月
		//お試し新患戻り率
		if(0 != tsSum.getThisMonth_OtameshiCount())
			tsSum.setThisMonth_FirstRecurringRate(tsSum.getThisMonth_OtameshiFirstRecurringCount() * 100 / tsSum.getThisMonth_OtameshiCount());
		//新患２回目戻り率
		if(0 != tsSum.getThisMonth_RecurringAllCount())
			tsSum.setThisMonth_SecondRecurringRate(tsSum.getThisMonth_SecondRecurringCount() * 100 / tsSum.getThisMonth_RecurringAllCount());
		//新患５回目戻り率
		if(0 != tsSum.getThisMonth_RecurringAllCount())
			tsSum.setThisMonth_FifthRecurringRate(tsSum.getThisMonth_FifthRecurringCount() * 100 / tsSum.getThisMonth_RecurringAllCount());

		// 先先週
		//お試し新患戻り率
		if(0 != tsSum.getBeforeLastWeek_OtameshiCount())
			tsSum.setBeforeLastWeek_FirstRecurringRate(tsSum.getBeforeLastWeek_OtameshiFirstRecurringCount() * 100 / tsSum.getBeforeLastWeek_OtameshiCount());
		//新患２回目戻り率
		if(0 != tsSum.getBeforeLastWeek_RecurringAllCount())
			tsSum.setBeforeLastWeek_SecondRecurringRate(tsSum.getBeforeLastWeek_SecondRecurringCount() * 100 / tsSum.getBeforeLastWeek_RecurringAllCount());
		//新患５回目戻り率
		if(0 != tsSum.getBeforeLastWeek_RecurringAllCount())
		tsSum.setBeforeLastWeek_FifthRecurringRate(tsSum.getBeforeLastWeek_FifthRecurringCount() * 100 / tsSum.getBeforeLastWeek_RecurringAllCount());

		// 先週
		//お試し新患戻り率
		if(0 != tsSum.getLastWeek_OtameshiCount())
			tsSum.setLastWeek_FirstRecurringRate(tsSum.getLastWeek_OtameshiFirstRecurringCount() * 100 / tsSum.getLastWeek_OtameshiCount());
		//新患２回目戻り率
		if(0 != tsSum.getLastWeek_RecurringAllCount())
			tsSum.setLastWeek_SecondRecurringRate(tsSum.getLastWeek_SecondRecurringCount() * 100 / tsSum.getLastWeek_RecurringAllCount());
		//新患５回目戻り率
		if(0 != tsSum.getLastWeek_RecurringAllCount())
		tsSum.setLastWeek_FifthRecurringRate(tsSum.getLastWeek_FifthRecurringCount() * 100 / tsSum.getLastWeek_RecurringAllCount());

		// 先月
		//お試し新患戻り率
		if(0 != tsSum.getLastMonth_OtameshiCount())
			tsSum.setLastMonth_FirstRecurringRate(tsSum.getLastMonth_OtameshiFirstRecurringCount() * 100 / tsSum.getLastMonth_OtameshiCount());
		//新患２回目戻り率
		if(0 != tsSum.getLastMonth_RecurringAllCount())
			tsSum.setLastMonth_SecondRecurringRate(tsSum.getLastMonth_SecondRecurringCount() * 100 / tsSum.getLastMonth_RecurringAllCount());
		//新患５回目戻り率
		if(0 != tsSum.getLastMonth_RecurringAllCount())
			tsSum.setLastMonth_FifthRecurringRate(tsSum.getLastMonth_FifthRecurringCount() * 100 / tsSum.getLastMonth_RecurringAllCount());

		// 前年同月
		//お試し新患戻り率
		if(0 != tsSum.getYearAgoMonth_OtameshiCount())
			tsSum.setYearAgoMonth_FirstRecurringRate(tsSum.getYearAgoMonth_OtameshiFirstRecurringCount() * 100 / tsSum.getYearAgoMonth_OtameshiCount());
		//新患２回目戻り率
		if(0 != tsSum.getYearAgoMonth_RecurringAllCount())
			tsSum.setYearAgoMonth_SecondRecurringRate(tsSum.getYearAgoMonth_SecondRecurringCount() * 100 / tsSum.getYearAgoMonth_RecurringAllCount());
		//新患５回目戻り率
		if(0 != tsSum.getYearAgoMonth_RecurringAllCount())
			tsSum.setYearAgoMonth_FifthRecurringRate(tsSum.getYearAgoMonth_FifthRecurringCount() * 100 / tsSum.getYearAgoMonth_RecurringAllCount());


		//選択合計の目標達成率
		//今月
		if (tsSum.getThisMonth_SalesTarget() > 0) {
			tsSum.setThisMonth_TargetGrowthRate(tsSum.getThisMonth_PromptSalesReport() * 100F / tsSum.getThisMonth_SalesTarget());
		}
		//前日時点
		if (tsSum.getCurrent_SalesTarget() > 0) {
			tsSum.setCurrent_TargetGrowthRate(tsSum.getThisMonth_PromptSalesReport() * 100F / tsSum.getCurrent_SalesTarget());
		}
		//先々週
		if (tsSum.getBeforeLastWeek_SalesTarget() > 0) {
			tsSum.setBeforeLastWeek_TargetGrowthRate(tsSum.getBeforeLastWeek_PromptSalesReport() * 100F / tsSum.getBeforeLastWeek_SalesTarget());
		}
		//先週
		if (tsSum.getLastWeek_SalesTarget() > 0) {
			tsSum.setLastWeek_TargetGrowthRate(tsSum.getLastWeek_PromptSalesReport() * 100F / tsSum.getLastWeek_SalesTarget());
		}
		//前月
		if (tsSum.getLastMonth_SalesTarget() > 0) {
			tsSum.setLastMonth_TargetGrowthRate(tsSum.getLastMonth_PromptSalesReport() * 100F / tsSum.getLastMonth_SalesTarget());
		}
		//前年同月
		if (tsSum.getYearAgoMonth_SalesTarget() > 0) {
			tsSum.setYearAgoMonth_TargetGrowthRate(tsSum.getYearAgoMonth_PromptSalesReport() * 100F / tsSum.getYearAgoMonth_SalesTarget());
		}

		//選択店舗の最大営業日で平均を計算する

		//今月
		if (thisMonth_OperatinDayMax > 0) {
			//窓口金額平均
			tsSum.setThisMonth_AverageSalesProceeds(tsSum.getThisMonth_CumulativeSalesProceeds() / thisMonth_OperatinDayMax);
			//総来院数平均
			tsSum.setThisMonth_AverageVisitorsCount(Float.valueOf(tsSum.getThisMonth_CumulativeVisitorsCount()) / thisMonth_OperatinDayMax);
			//新患数平均
			tsSum.setThisMonth_AverageShinkanCount(Float.valueOf(tsSum.getThisMonth_CumulativeShinkanCount()) / thisMonth_OperatinDayMax);
			//再診数平均
			tsSum.setThisMonth_AverageSaishinCount(Float.valueOf(tsSum.getThisMonth_CumulativeSaishinCount()) / thisMonth_OperatinDayMax);
			//再来数平均
			tsSum.setThisMonth_AverageSairaiCount(Float.valueOf(tsSum.getThisMonth_CumulativeSairaiCount()) / thisMonth_OperatinDayMax);
			//鍼灸保険数平均
			tsSum.setThisMonth_AverageShinkyuCount(Float.valueOf(tsSum.getThisMonth_CumulativeShinkyuCount()) / thisMonth_OperatinDayMax);
		} else {
			//窓口金額平均
			tsSum.setThisMonth_AverageSalesProceeds(0L);
			//総来院数平均
			tsSum.setThisMonth_AverageVisitorsCount(0.0F);
			//新患数平均
			tsSum.setThisMonth_AverageShinkanCount(0.0F);
			//再診数平均
			tsSum.setThisMonth_AverageSaishinCount(0.0F);
			//再来数平均
			tsSum.setThisMonth_AverageSairaiCount(0.0F);
			//鍼灸保険数平均
			tsSum.setThisMonth_AverageShinkyuCount(0.0F);
		}

		//先々週
		if (beforeLastWeek_OperatinDayMax > 0) {
			//窓口金額平均
			tsSum.setBeforeLastWeek_AverageSalesProceeds(tsSum.getBeforeLastWeek_CumulativeSalesProceeds() / beforeLastWeek_OperatinDayMax);
			//総来院数平均
			tsSum.setBeforeLastWeek_AverageVisitorsCount(Float.valueOf(tsSum.getBeforeLastWeek_CumulativeVisitorsCount()) / beforeLastWeek_OperatinDayMax);
			//新患数平均
			tsSum.setBeforeLastWeek_AverageShinkanCount(Float.valueOf(tsSum.getBeforeLastWeek_CumulativeShinkanCount()) / beforeLastWeek_OperatinDayMax);
			//再診数平均
			tsSum.setBeforeLastWeek_AverageSaishinCount(Float.valueOf(tsSum.getBeforeLastWeek_CumulativeSaishinCount()) / beforeLastWeek_OperatinDayMax);
			//再来数平均
			tsSum.setBeforeLastWeek_AverageSairaiCount(Float.valueOf(tsSum.getBeforeLastWeek_CumulativeSairaiCount()) / beforeLastWeek_OperatinDayMax);
			//鍼灸保険数平均
			tsSum.setBeforeLastWeek_AverageShinkyuCount(Float.valueOf(tsSum.getBeforeLastWeek_CumulativeShinkyuCount()) / beforeLastWeek_OperatinDayMax);
		} else {
			//窓口金額平均
			tsSum.setBeforeLastWeek_AverageSalesProceeds(0L);
			//総来院数平均
			tsSum.setBeforeLastWeek_AverageVisitorsCount(0.0F);
			//新患数平均
			tsSum.setBeforeLastWeek_AverageShinkanCount(0.0F);
			//再診数平均
			tsSum.setBeforeLastWeek_AverageSaishinCount(0.0F);
			//再来数平均
			tsSum.setBeforeLastWeek_AverageSairaiCount(0.0F);
			//鍼灸保険数平均
			tsSum.setBeforeLastWeek_AverageShinkyuCount(0.0F);
		}

		//先週
		if (lastWeek_OperatinDayMax > 0) {
			//窓口金額平均
			tsSum.setLastWeek_AverageSalesProceeds(tsSum.getLastWeek_CumulativeSalesProceeds() / lastWeek_OperatinDayMax);
			//総来院数平均
			tsSum.setLastWeek_AverageVisitorsCount(Float.valueOf(tsSum.getLastWeek_CumulativeVisitorsCount()) / lastWeek_OperatinDayMax);
			//新患数平均
			tsSum.setLastWeek_AverageShinkanCount(Float.valueOf(tsSum.getLastWeek_CumulativeShinkanCount()) / lastWeek_OperatinDayMax);
			//再診数平均
			tsSum.setLastWeek_AverageSaishinCount(Float.valueOf(tsSum.getLastWeek_CumulativeSaishinCount()) / lastWeek_OperatinDayMax);
			//再来数平均
			tsSum.setLastWeek_AverageSairaiCount(Float.valueOf(tsSum.getLastWeek_CumulativeSairaiCount()) / lastWeek_OperatinDayMax);
			//鍼灸保険数平均
			tsSum.setLastWeek_AverageShinkyuCount(Float.valueOf(tsSum.getLastWeek_CumulativeShinkyuCount()) / lastWeek_OperatinDayMax);
		} else {
			//窓口金額平均
			tsSum.setLastWeek_AverageSalesProceeds(0L);
			//総来院数平均
			tsSum.setLastWeek_AverageVisitorsCount(0.0F);
			//新患数平均
			tsSum.setLastWeek_AverageShinkanCount(0.0F);
			//再診数平均
			tsSum.setLastWeek_AverageSaishinCount(0.0F);
			//再来数平均
			tsSum.setLastWeek_AverageSairaiCount(0.0F);
			//鍼灸保険数平均
			tsSum.setLastWeek_AverageShinkyuCount(0.0F);
		}

		//前月
		if (lastMonth_OperatinDayMax > 0) {
			//窓口金額平均
			tsSum.setLastMonth_AverageSalesProceeds(tsSum.getLastMonth_CumulativeSalesProceeds() / lastMonth_OperatinDayMax);
			//総来院数平均
			tsSum.setLastMonth_AverageVisitorsCount(Float.valueOf(tsSum.getLastMonth_CumulativeVisitorsCount()) / lastMonth_OperatinDayMax);
			//新患数平均
			tsSum.setLastMonth_AverageShinkanCount(Float.valueOf(tsSum.getLastMonth_CumulativeShinkanCount()) / lastMonth_OperatinDayMax);
			//再診数平均
			tsSum.setLastMonth_AverageSaishinCount(Float.valueOf(tsSum.getLastMonth_CumulativeSaishinCount()) / lastMonth_OperatinDayMax);
			//再来数平均
			tsSum.setLastMonth_AverageSairaiCount(Float.valueOf(tsSum.getLastMonth_CumulativeSairaiCount()) / lastMonth_OperatinDayMax);
			//鍼灸保険数平均
			tsSum.setLastMonth_AverageShinkyuCount(Float.valueOf(tsSum.getLastMonth_CumulativeShinkyuCount()) / lastMonth_OperatinDayMax);
		} else {
			//窓口金額平均
			tsSum.setLastMonth_AverageSalesProceeds(0L);
			//総来院数平均
			tsSum.setLastMonth_AverageVisitorsCount(0.0F);
			//新患数平均
			tsSum.setLastMonth_AverageShinkanCount(0.0F);
			//再診数平均
			tsSum.setLastMonth_AverageSaishinCount(0.0F);
			//再来数平均
			tsSum.setLastMonth_AverageSairaiCount(0.0F);
			//鍼灸保険数平均
			tsSum.setLastMonth_AverageShinkyuCount(0.0F);
		}

		//前年同月
		if (yearAgoMonth_OperatinDayMax > 0) {
			//窓口金額平均
			tsSum.setYearAgoMonth_AverageSalesProceeds(tsSum.getYearAgoMonth_CumulativeSalesProceeds() / yearAgoMonth_OperatinDayMax);
			//総来院数平均
			tsSum.setYearAgoMonth_AverageVisitorsCount(Float.valueOf(tsSum.getYearAgoMonth_CumulativeVisitorsCount()) / yearAgoMonth_OperatinDayMax);
			//新患数平均
			tsSum.setYearAgoMonth_AverageShinkanCount(Float.valueOf(tsSum.getYearAgoMonth_CumulativeShinkanCount()) / yearAgoMonth_OperatinDayMax);
			//再診数平均
			tsSum.setYearAgoMonth_AverageSaishinCount(Float.valueOf(tsSum.getYearAgoMonth_CumulativeSaishinCount()) / yearAgoMonth_OperatinDayMax);
			//再来数平均
			tsSum.setYearAgoMonth_AverageSairaiCount(Float.valueOf(tsSum.getYearAgoMonth_CumulativeSairaiCount()) / yearAgoMonth_OperatinDayMax);
			//鍼灸保険数平均
			tsSum.setYearAgoMonth_AverageShinkyuCount(Float.valueOf(tsSum.getYearAgoMonth_CumulativeShinkyuCount()) / yearAgoMonth_OperatinDayMax);
		} else {
			//窓口金額平均
			tsSum.setYearAgoMonth_AverageSalesProceeds(0L);
			//総来院数平均
			tsSum.setYearAgoMonth_AverageVisitorsCount(0.0F);
			//新患数平均
			tsSum.setYearAgoMonth_AverageShinkanCount(0.0F);
			//再診数平均
			tsSum.setYearAgoMonth_AverageSaishinCount(0.0F);
			//再来数平均
			tsSum.setYearAgoMonth_AverageSairaiCount(0.0F);
			//鍼灸保険数平均
			tsSum.setYearAgoMonth_AverageShinkyuCount(0.0F);
		}

		//当日総来院数、累計総来院数、総来院数平均の選択店舗平均
		int officeCnt = allDataCnt;
		if (officeCnt > 0 && tsSum.getThisMonth_VisitorsCountToday() != null) {
			tsSum.setThisMonth_VisitorsCountTodayOfficeAvg(Float.valueOf(tsSum.getThisMonth_VisitorsCountToday()) / officeCnt);
		} else {
			tsSum.setThisMonth_VisitorsCountTodayOfficeAvg(0.0F);
		}
		if (officeCnt > 0 && tsSum.getThisMonth_CumulativeVisitorsCount() != null) {
			tsSum.setThisMonth_CumulativeVisitorsCountOfficeAvg(Float.valueOf(tsSum.getThisMonth_CumulativeVisitorsCount()) / officeCnt);
		} else {
			tsSum.setThisMonth_CumulativeVisitorsCountOfficeAvg(0.0F);
		}
		if (officeCnt > 0 && tsSum.getThisMonth_AverageVisitorsCount() != null) {
			tsSum.setThisMonth_AverageVisitorsCountOfficeAvg(Float.valueOf(tsSum.getThisMonth_AverageVisitorsCount()) / officeCnt);
		} else {
			tsSum.setThisMonth_AverageVisitorsCountOfficeAvg(0.0F);
		}

		List<TenpoSummaryDto> tsItemsPlus = new ArrayList<TenpoSummaryDto>();
		tsItemsPlus.add(tsSum);
		for (TenpoSummaryDto ts : tsItems) {
			tsItemsPlus.add(ts);
		}

		selectJissekiRatio(tsItemsPlus);

		return tsItemsPlus;

		//return tsItems;
	}

	/**
	 * 合計行も含め前月比、前年同月比を計算
	 *
	 * @param tsItemsPlus
	 */
	private void selectJissekiRatio(List<TenpoSummaryDto> tsItemsPlus) {

	    //合計行も含め前月比、前年同月比を計算
		for (TenpoSummaryDto ts : tsItemsPlus) {

			//前月比

			//売上目標、売上速報
			if (ts.getLastMonth_SalesTarget() != 0) {
				ts.setMom_SalesTarget(ts.getThisMonth_SalesTarget() * 100F / ts.getLastMonth_SalesTarget());
			} else if (ts.getThisMonth_SalesTarget() == 0) {
				ts.setMom_SalesTarget(0.0F);
			}
			if (ts.getLastMonth_PromptSalesReport() != 0) {
				ts.setMom_PromptSalesReport(ts.getThisMonth_PromptSalesReport() * 100F / ts.getLastMonth_PromptSalesReport());
			} else if (ts.getThisMonth_PromptSalesReport() == 0) {
				ts.setMom_PromptSalesReport(0.0F);
			}

			//前月前日比
			//売上速報
			if (ts.getLastMonthSame_PromptSalesReport() != 0) {
				ts.setMomSame_PromptSalesReport(ts.getThisMonth_PromptSalesReport() * 100F / ts.getLastMonthSame_PromptSalesReport());
			} else if (ts.getThisMonth_PromptSalesReport() == 0) {
				ts.setMomSame_PromptSalesReport(0.0F);
			}

			//窓口金額
			if (ts.getLastMonth_CumulativeSalesProceeds() != 0) {
				ts.setMom_CumulativeSalesProceeds(ts.getThisMonth_CumulativeSalesProceeds() * 100F / ts.getLastMonth_CumulativeSalesProceeds());
			} else if (ts.getThisMonth_CumulativeSalesProceeds() == 0) {
				ts.setMom_CumulativeSalesProceeds(0.0F);
			}
			if (ts.getLastMonth_AverageSalesProceeds() != 0) {
				ts.setMom_AverageSalesProceeds(ts.getThisMonth_AverageSalesProceeds() * 100F / ts.getLastMonth_AverageSalesProceeds());
			} else if (ts.getThisMonth_AverageSalesProceeds() == 0) {
				ts.setMom_AverageSalesProceeds(0.0F);
			}

			//総来院
			if (ts.getLastMonth_CumulativeVisitorsCount() != 0) {
				ts.setMom_CumulativeVisitorsCount(ts.getThisMonth_CumulativeVisitorsCount() * 100F / ts.getLastMonth_CumulativeVisitorsCount());
			} else if (ts.getThisMonth_CumulativeVisitorsCount() == 0) {
				ts.setMom_CumulativeVisitorsCount(0.0F);
			}
			if (ts.getLastMonth_AverageVisitorsCount() != 0) {
				ts.setMom_AverageVisitorsCount(ts.getThisMonth_AverageVisitorsCount() * 100F / ts.getLastMonth_AverageVisitorsCount());
			} else if (ts.getThisMonth_AverageVisitorsCount() == 0) {
				ts.setMom_AverageVisitorsCount(0.0F);
			}

			//新患
			if (ts.getLastMonth_CumulativeShinkanCount() != 0) {
				ts.setMom_CumulativeShinkanCount(ts.getThisMonth_CumulativeShinkanCount() * 100F / ts.getLastMonth_CumulativeShinkanCount());
			} else if (ts.getThisMonth_CumulativeShinkanCount() == 0) {
				ts.setMom_CumulativeShinkanCount(0.0F);
			}
			if (ts.getLastMonth_AverageShinkanCount() != 0) {
				ts.setMom_AverageShinkanCount(ts.getThisMonth_AverageShinkanCount() * 100F / ts.getLastMonth_AverageShinkanCount());
			} else if (ts.getThisMonth_AverageShinkanCount() == 0) {
				ts.setMom_AverageShinkanCount(0.0F);
			}

			//再診
			if (ts.getLastMonth_CumulativeSaishinCount() != 0) {
				ts.setMom_CumulativeSaishinCount(ts.getThisMonth_CumulativeSaishinCount() * 100F / ts.getLastMonth_CumulativeSaishinCount());
			} else if (ts.getThisMonth_CumulativeSaishinCount() == 0) {
				ts.setMom_CumulativeSaishinCount(0.0F);
			}
			if (ts.getLastMonth_AverageSaishinCount() != 0) {
				ts.setMom_AverageSaishinCount(ts.getThisMonth_AverageSaishinCount() * 100F / ts.getLastMonth_AverageSaishinCount());
			} else if (ts.getThisMonth_AverageSaishinCount() == 0) {
				ts.setMom_AverageSaishinCount(0.0F);
			}

			//再来
			if (ts.getLastMonth_CumulativeSairaiCount() != 0) {
				ts.setMom_CumulativeSairaiCount(ts.getThisMonth_CumulativeSairaiCount() * 100F / ts.getLastMonth_CumulativeSairaiCount());
			} else if (ts.getThisMonth_CumulativeSairaiCount() == 0) {
				ts.setMom_CumulativeSairaiCount(0.0F);
			}
			if (ts.getLastMonth_AverageSairaiCount() != 0) {
				ts.setMom_AverageSairaiCount(ts.getThisMonth_AverageSairaiCount() * 100F / ts.getLastMonth_AverageSairaiCount());
			} else if (ts.getThisMonth_AverageSairaiCount() == 0) {
				ts.setMom_AverageSairaiCount(0.0F);
			}

			//鍼灸保険
			if (ts.getLastMonth_CumulativeShinkyuCount() != 0) {
				ts.setMom_CumulativeShinkyuCount(ts.getThisMonth_CumulativeShinkyuCount() * 100F / ts.getLastMonth_CumulativeShinkyuCount());
			} else if (ts.getThisMonth_CumulativeShinkyuCount() == 0) {
				ts.setMom_CumulativeShinkyuCount(0.0F);
			}
			if (ts.getLastMonth_AverageShinkyuCount() != 0) {
				ts.setMom_AverageShinkyuCount(ts.getThisMonth_AverageShinkyuCount() * 100F / ts.getLastMonth_AverageShinkyuCount());
			} else if (ts.getThisMonth_AverageShinkyuCount() == 0) {
				ts.setMom_AverageShinkyuCount(0.0F);
			}
			//フリーパス購入本数
			if (ts.getLastMonth_FreePassCount() != 0) {
				ts.setMom_FreePassCount(ts.getThisMonth_FreePassCount() * 100F / ts.getLastMonth_FreePassCount());
			} else if (ts.getThisMonth_FreePassCount() == 0) {
				ts.setMom_FreePassCount(0.0F);
			}

			//お試し新患戻り率
			if (ts.getLastMonth_FirstRecurringRate() != 0) {
				ts.setMom_FirstRecurringRate(ts.getThisMonth_FirstRecurringRate() * 100F / ts.getLastMonth_FirstRecurringRate());
			} else if (ts.getThisMonth_FirstRecurringRate() == 0) {
				ts.setMom_FirstRecurringRate(0.0F);
			}

			//新患２回目戻り率
			if (ts.getLastMonth_SecondRecurringRate() != 0) {
				ts.setMom_SecondRecurringRate(ts.getThisMonth_SecondRecurringRate() * 100F / ts.getLastMonth_SecondRecurringRate());
			} else if (ts.getThisMonth_SecondRecurringRate() == 0) {
				ts.setMom_SecondRecurringRate(0.0F);
			}

			//新患５回目戻り率
			if (ts.getLastMonth_FifthRecurringRate() != 0) {
				ts.setMom_FifthRecurringRate(ts.getThisMonth_FifthRecurringRate() * 100F / ts.getLastMonth_FifthRecurringRate());
			} else if (ts.getThisMonth_FifthRecurringRate() == 0) {
				ts.setMom_FifthRecurringRate(0.0F);
			}

			//月中来院数
			if (ts.getLastMonth_AverageVisitCount() != 0) {
				ts.setMom_AverageVisitCount(ts.getThisMonth_AverageVisitCount() * 100F / ts.getLastMonth_AverageVisitCount());
			} else if (ts.getThisMonth_AverageVisitCount() == 0) {
				ts.setMom_AverageVisitCount(0.0F);
			}
			//交通事故患者様数
			if (ts.getLastMonth_TrafficPatientCount() != 0) {
				ts.setMom_TrafficPatientCount(ts.getThisMonth_TrafficPatientCount() * 100F / ts.getLastMonth_TrafficPatientCount());
			} else if (ts.getThisMonth_TrafficPatientCount() == 0) {
				ts.setMom_TrafficPatientCount(0.0F);
			}
			//交通事故月中来院数
			if (ts.getLastMonth_AverageTrafficPatientVisitCount() != 0) {
				ts.setMom_AverageTrafficPatientVisitCount(ts.getThisMonth_AverageTrafficPatientVisitCount() * 100F / ts.getLastMonth_AverageTrafficPatientVisitCount());
			} else if (ts.getThisMonth_AverageTrafficPatientVisitCount() == 0) {
				ts.setMom_AverageTrafficPatientVisitCount(0.0F);
			}

			//前年同月比

			//売上目標、売上速報
			if (ts.getYearAgoMonth_SalesTarget() != 0) {
				ts.setYem_SalesTarget(ts.getThisMonth_SalesTarget() * 100F / ts.getYearAgoMonth_SalesTarget());
			} else if (ts.getThisMonth_SalesTarget() == 0) {
				ts.setYem_SalesTarget(0.0F);
			}
			if (ts.getYearAgoMonth_PromptSalesReport() != 0) {
				ts.setYem_PromptSalesReport(ts.getThisMonth_PromptSalesReport() * 100F / ts.getYearAgoMonth_PromptSalesReport());
			} else if (ts.getThisMonth_PromptSalesReport() == 0) {
				ts.setYem_PromptSalesReport(0.0F);
			}

			//窓口金額
			if (ts.getYearAgoMonth_CumulativeSalesProceeds() != 0) {
				ts.setYem_CumulativeSalesProceeds(ts.getThisMonth_CumulativeSalesProceeds() * 100F / ts.getYearAgoMonth_CumulativeSalesProceeds());
			} else if (ts.getThisMonth_CumulativeSalesProceeds() == 0) {
				ts.setYem_CumulativeSalesProceeds(0.0F);
			}
			if (ts.getYearAgoMonth_AverageSalesProceeds() != 0) {
				ts.setYem_AverageSalesProceeds(ts.getThisMonth_AverageSalesProceeds() * 100F / ts.getYearAgoMonth_AverageSalesProceeds());
			} else if (ts.getThisMonth_AverageSalesProceeds() == 0) {
				ts.setYem_AverageSalesProceeds(0.0F);
			}

			//総来院
			if (ts.getYearAgoMonth_CumulativeVisitorsCount() != 0) {
				ts.setYem_CumulativeVisitorsCount(ts.getThisMonth_CumulativeVisitorsCount() * 100F / ts.getYearAgoMonth_CumulativeVisitorsCount());
			} else if (ts.getThisMonth_CumulativeVisitorsCount() == 0) {
				ts.setYem_CumulativeVisitorsCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageVisitorsCount() != 0) {
				ts.setYem_AverageVisitorsCount(ts.getThisMonth_AverageVisitorsCount() * 100F / ts.getYearAgoMonth_AverageVisitorsCount());
			} else if (ts.getThisMonth_AverageVisitorsCount() == 0) {
				ts.setYem_AverageVisitorsCount(0.0F);
			}

			//新患
			if (ts.getYearAgoMonth_CumulativeShinkanCount() != 0) {
				ts.setYem_CumulativeShinkanCount(ts.getThisMonth_CumulativeShinkanCount() * 100F / ts.getYearAgoMonth_CumulativeShinkanCount());
			} else if (ts.getThisMonth_CumulativeShinkanCount() == 0) {
				ts.setYem_CumulativeShinkanCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageShinkanCount() != 0) {
				ts.setYem_AverageShinkanCount(ts.getThisMonth_AverageShinkanCount() * 100F / ts.getYearAgoMonth_AverageShinkanCount());
			} else if (ts.getThisMonth_AverageShinkanCount() == 0) {
				ts.setYem_AverageShinkanCount(0.0F);
			}

			//再診
			if (ts.getYearAgoMonth_CumulativeSaishinCount() != 0) {
				ts.setYem_CumulativeSaishinCount(ts.getThisMonth_CumulativeSaishinCount() * 100F / ts.getYearAgoMonth_CumulativeSaishinCount());
			} else if (ts.getThisMonth_CumulativeSaishinCount() == 0) {
				ts.setYem_CumulativeSaishinCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageSaishinCount() != 0) {
				ts.setYem_AverageSaishinCount(ts.getThisMonth_AverageSaishinCount() * 100F / ts.getYearAgoMonth_AverageSaishinCount());
			} else if (ts.getThisMonth_AverageSaishinCount() == 0) {
				ts.setYem_AverageSaishinCount(0.0F);
			}

			//再来
			if (ts.getYearAgoMonth_CumulativeSairaiCount() != 0) {
				ts.setYem_CumulativeSairaiCount(ts.getThisMonth_CumulativeSairaiCount() * 100F / ts.getYearAgoMonth_CumulativeSairaiCount());
			} else if (ts.getThisMonth_CumulativeSairaiCount() == 0) {
				ts.setYem_CumulativeSairaiCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageSairaiCount() != 0) {
				ts.setYem_AverageSairaiCount(ts.getThisMonth_AverageSairaiCount() * 100F / ts.getYearAgoMonth_AverageSairaiCount());
			} else if (ts.getThisMonth_AverageSairaiCount() == 0) {
				ts.setYem_AverageSairaiCount(0.0F);
			}

			//鍼灸保険
			if (ts.getYearAgoMonth_CumulativeShinkyuCount() != 0) {
				ts.setYem_CumulativeShinkyuCount(ts.getThisMonth_CumulativeShinkyuCount() * 100F / ts.getYearAgoMonth_CumulativeShinkyuCount());
			} else if (ts.getThisMonth_CumulativeShinkyuCount() == 0) {
				ts.setYem_CumulativeShinkyuCount(0.0F);
			}
			if (ts.getYearAgoMonth_AverageShinkyuCount() != 0) {
				ts.setYem_AverageShinkyuCount(ts.getThisMonth_AverageShinkyuCount() * 100F / ts.getYearAgoMonth_AverageShinkyuCount());
			} else if (ts.getThisMonth_AverageShinkyuCount() == 0) {
				ts.setYem_AverageShinkyuCount(0.0F);
			}
			//フリーパス購入本数
			if (ts.getYearAgoMonth_FreePassCount() != 0) {
				ts.setYem_FreePassCount(ts.getThisMonth_FreePassCount() * 100F / ts.getYearAgoMonth_FreePassCount());
			} else if (ts.getThisMonth_FreePassCount() == 0) {
				ts.setYem_FreePassCount(0.0F);
			}

			//お試し新患戻り率
			if (ts.getYearAgoMonth_FirstRecurringRate() != 0) {
				ts.setYem_FirstRecurringRate(ts.getThisMonth_FirstRecurringRate() * 100F / ts.getYearAgoMonth_FirstRecurringRate());
			} else if (ts.getThisMonth_FirstRecurringRate() == 0) {
				ts.setYem_FirstRecurringRate(0.0F);
			}

			//新患２回目戻り率
			if (ts.getYearAgoMonth_SecondRecurringRate() != 0) {
				ts.setYem_SecondRecurringRate(ts.getThisMonth_SecondRecurringRate() * 100F / ts.getYearAgoMonth_SecondRecurringRate());
			} else if (ts.getThisMonth_SecondRecurringRate() == 0) {
				ts.setYem_SecondRecurringRate(0.0F);
			}

			//新患５回目戻り率
			if (ts.getYearAgoMonth_FifthRecurringRate() != 0) {
				ts.setYem_FifthRecurringRate(ts.getThisMonth_FifthRecurringRate() * 100F / ts.getYearAgoMonth_FifthRecurringRate());
			} else if (ts.getThisMonth_FifthRecurringRate() == 0) {
				ts.setYem_FifthRecurringRate(0.0F);
			}

			//月中来院数
			if (ts.getYearAgoMonth_AverageVisitCount() != 0) {
				ts.setYem_AverageVisitCount(ts.getThisMonth_AverageVisitCount() * 100F / ts.getYearAgoMonth_AverageVisitCount());
			} else if (ts.getThisMonth_AverageVisitCount() == 0) {
				ts.setYem_AverageVisitCount(0.0F);
			}
			//交通事故患者様数
			if (ts.getYearAgoMonth_TrafficPatientCount() != 0) {
				ts.setYem_TrafficPatientCount(ts.getThisMonth_TrafficPatientCount() * 100F / ts.getYearAgoMonth_TrafficPatientCount());
			} else if (ts.getThisMonth_TrafficPatientCount() == 0) {
				ts.setYem_TrafficPatientCount(0.0F);
			}
			//交通事故月中来院数
			if (ts.getYearAgoMonth_AverageTrafficPatientVisitCount() != 0) {
				ts.setYem_AverageTrafficPatientVisitCount(ts.getThisMonth_AverageTrafficPatientVisitCount() * 100F / ts.getYearAgoMonth_AverageTrafficPatientVisitCount());
			} else if (ts.getThisMonth_AverageTrafficPatientVisitCount() == 0) {
				ts.setYem_AverageTrafficPatientVisitCount(0.0F);
			}
		}


	}

	/**
	 * 今月か？
	 *  今月:true
	 *  今月以外:false
	 * @return
	 */
	protected boolean isThisMonth(Integer year, Integer month){
		if(year == null)return false;
		if(month == null)return false;
		//年(基準年)が今年で月(基準月)が今月の場合trueを返す それ以外falseを返す
		return GrDate.getNowYear() == year && GrDate.getNowMonth() == month;
	}
}
