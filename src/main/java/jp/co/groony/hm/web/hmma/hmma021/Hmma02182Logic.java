/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesStaffGroupDailySummaryDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmTenpoGroupLogic;
import jp.co.groony.util.GrDate;

/**
 * 担当別売上集計表－月別 ロジック
 * @author t.yasojima
 *
 */
public class Hmma02182Logic extends Hmma021Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 担当別売上実績Dao
	 */
	public SalesResultsTantouHikakuDao salesResultsTantouHikakuDao;

//	/**
//	 * 店舗グループDAO
//	 */
//	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 商品グループDao
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 日別担当別商品グループ売上集計DAO
	 */
	public SalesStaffGroupDailySummaryDao salesStaffGroupDailySummaryDao;

	/**
	 * 初回来店営業日DAO
	 */
	public FirstVisitOpenDateDao firstVisitOpenDateDao;

	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public HmTenpoGroupLogic hmTenpoGroupLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 月別担当別売上実績件数取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param tenpoGroupNo
	 *            店舗グループコード
	 * @param year
	 *            年
	 * @param month
	 *            月
	 * @param haUserGrpCd
	 *            販促ユーザグループコード
	 * @param capacity0NonDisplayFlg
	 *            対応人数0を表示しないフラグ
	 * @return
	 * @throws ParseException
	 */
	public int selectMonthlyHikakuCnt(Integer companyCd, Integer tenpoGroupNo, Integer year, Integer month,
			String haUserGrpCd, boolean capacity0NonDisplayFlg) throws ParseException{

		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
		cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
		cal.set(year,month-1,last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		this.salesResultsTantouHikakuDao.createSalBetweenTemp(companyCd, startDate, endDate);
		this.salesResultsTantouHikakuDao.createSalBetweenTempPkey();
		//this.salesResultsTantouHikakuDao.createVacuumAnalyzeTempSalBetween();

		int cnt = this.salesResultsTantouHikakuDao.selectSalesResultsTantouCntTemp(companyCd, tenpoGroupNo, null,
			true, startDate, endDate, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn());
		this.salesResultsTantouHikakuDao.deleteSalBetweenTemp();

		return cnt;
	}

	/**
	 * 月別担当別売上実績取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param tenpoGroupNo
	 *            店舗グループコード
	 * @param year
	 *            年
	 * @param month
	 *            月
	 * @param cutHaUserNameSize
	 *            販促ユーザ名サイズ
	 * @param haUserGrpCd
	 *            販促ユーザグループコード
	 * @param capacity0NonDisplayFlg
	 *            対応人数0を表示しないフラグ
	 * @param haUserId
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @param isZeinuki
	 * @param customizeImagineFlg
	 *            イマジン様カスタマイズフラグ
	 * @return 月別担当別売上実績情報
	 * @throws ParseException
	 */
	public List<SalesResultsTantouHikakuDto> selectMonthlyHikaku(Integer companyCd, Integer tenpoGroupNo,
			Integer year, Integer month, Integer cutHaUserNameSize, String haUserGrpCd, boolean capacity0NonDisplayFlg,
			String haUserId, Integer dispCntFrom, Integer dispCntTo, boolean isZeinuki, boolean customizeImagineFlg) throws ParseException{

		//集計月作成
		Timestamp startDate = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));
		Calendar cal = Calendar.getInstance();
	    cal.set(year,month-1,1);
		int last;
		if(this.isThisMonth(year,month)){
			last = Integer.parseInt(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "dd"));//昨日
		}else{
			last = cal.getActualMaximum(Calendar.DATE);//月末
		}
	    cal.set(year,month-1,last);
	    Timestamp endDate = new Timestamp(cal.getTimeInMillis());

	    startDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
	    endDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByCompanyCdTenpoGroupNo(companyCd, tenpoGroupNo);

		List<SalesResultsTantouHikakuDto> srthItems = null;
/*
		if(realTimeSummaryFlg){

			this.salesResultsTantouHikakuDao.createSalesTemp(companyCd, null, true, startDate, endDate);
			this.salesResultsTantouHikakuDao.createSalesTempPkey();
			this.salesResultsTantouHikakuDao.createIdxSalesTemp1();

			this.salesResultsTantouHikakuDao.createGoodsOfPeriodTemp(companyCd);
			this.salesResultsTantouHikakuDao.createGoodsOfPeriodTempPkey();

			this.salesResultsTantouHikakuDao.createSalesDetailsTemp();
			this.salesResultsTantouHikakuDao.createSalesDetailsTempPkey();
			this.salesResultsTantouHikakuDao.createIdxSalesDetailsTemp1();

			this.salesResultsTantouHikakuDao.createSalesStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesStaffTempPkey();

			this.salesResultsTantouHikakuDao.createReservationTemp();
			this.salesResultsTantouHikakuDao.createReservationTempPkey();

			this.salesResultsTantouHikakuDao.createReservationStaffTemp();
			this.salesResultsTantouHikakuDao.createReservationStaffTempPkey();
			this.salesResultsTantouHikakuDao.createIdxReservationStaffTemp1();

			this.salesResultsTantouHikakuDao.createSalesSalesDetailsSalesStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesSalesDetailsSalesStaffTempPkey();

			this.salesResultsTantouHikakuDao.createSalesDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesDetailsStaffTempPkey();

			this.salesResultsTantouHikakuDao.createSalesCourseTicketsDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.createSalesCourseTicketsDetailsStaffTempPkey();

//			this.salesResultsTantouHikakuDao.createStafTemp();
//			this.salesResultsTantouHikakuDao.createStafTempPkey();

			this.salesResultsTantouHikakuDao.createSdSalProceedsTemp();
			this.salesResultsTantouHikakuDao.createSdSalProceedsTempPkey();

			this.salesResultsTantouHikakuDao.createSortSelectTemp(
					companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(),
					(dispCntFrom-1), (dispCntTo-dispCntFrom+1));
			this.salesResultsTantouHikakuDao.createTotalSalesFreeTemp();

			this.salesResultsTantouHikakuDao.createHaUserAttendanceTemp(companyCd, null, true, startDate, endDate);
			this.salesResultsTantouHikakuDao.createHaUserAttendanceTempPkey();

		    // 店舗別担当一覧
			srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList();

			this.salesResultsTantouHikakuDao.deleteSalesTemp();
			this.salesResultsTantouHikakuDao.deleteGoodsOfPeriodTemp();
			this.salesResultsTantouHikakuDao.deleteSalesDetailsTemp();
			this.salesResultsTantouHikakuDao.deleteSalesStaffTemp();
			this.salesResultsTantouHikakuDao.deleteReservationTemp();
			this.salesResultsTantouHikakuDao.deleteReservationStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSalesSalesDetailsSalesStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSalesDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSalesCourseTicketsDetailsStaffTemp();
			this.salesResultsTantouHikakuDao.deleteSdSalProceedsTemp();
			this.salesResultsTantouHikakuDao.deleteSortSelectTemp();
			this.salesResultsTantouHikakuDao.deleteTotalSalesFreeTemp();
//			this.salesResultsTantouHikakuDao.deleteStafTemp();
			this.salesResultsTantouHikakuDao.deleteHaUserAttendanceTemp();

		}else{
*/
			//売上集計作成
			//this.createSalesDailySummary(companyCd, null, GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"), haUserId);

			srthItems = this.salesResultsTantouHikakuDao.selectSalesResultsTantouList2(
					companyCd, tenpoGroupNo, cutHaUserNameSize, haUserGrpCd, capacity0NonDisplayFlg, tgDto.getTenpoGroupKbn(), GrDate.timestampToStr(startDate, "yyyyMMdd"), GrDate.timestampToStr(endDate, "yyyyMMdd"),
					(dispCntFrom-1), (dispCntTo-dispCntFrom+1), isZeinuki);

//		}

		// 商品グループを取得する
		List<GoodsGroupDto> lstGoodsGroupDto = goodsGroupDao.selectByTenpoGroupNoWithAll(companyCd, tenpoGroupNo);

		//再来店分析データ取得

		// 再来店率データ
		Calendar cal0m = Calendar.getInstance();
		cal0m.clear();
		cal0m.set(year, month - 1, 1);			// 当月の月始
		cal0m.set(Calendar.DATE, cal0m.getActualMaximum(Calendar.DAY_OF_MONTH));	// 当月の月末
		String endMonths = GrDate.timestampToStr(GrDate.calendarToTimestamp(cal0m), HmConst.FORMAT_YYYYMM);

		Calendar cal2m = Calendar.getInstance();
		cal2m.clear();
		cal2m.set(year, month - 3, 1);		// 2ヵ月前の月始
		String startMonths = GrDate.timestampToStr(GrDate.calendarToTimestamp(cal2m), HmConst.FORMAT_YYYYMM);

		List<String> haUserIdList = new ArrayList<String>();
		for(SalesResultsTantouHikakuDto dto : srthItems) haUserIdList.add(dto.getSrthHaUserId());

		List<Map<String, Object>> rivisitList = null;
		if (haUserIdList != null && haUserIdList.size() > 0) {
			this.salesResultsTantouHikakuDao.createTableSalesStaffTempRivisitMonths2(companyCd, haUserIdList);
			this.salesResultsTantouHikakuDao.createIndexSalesStaffTempRivisitMonths2();
			//this.salesResultsTantouHikakuDao.createVacuumAnalyzeSalesStaffTempRivisitMonths2();

			rivisitList = this.salesResultsTantouHikakuDao.selectRivisitMonths2(companyCd, startMonths, endMonths, haUserIdList);
			this.salesResultsTantouHikakuDao.deleteTableSalesStaffTempRivisitMonths2();
		} else {
			rivisitList = new ArrayList<Map<String, Object>>();
		}

		List<Map<String, Object>> raitenUriageList = null;
		Integer officeCd = this.hmTenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);
		if (customizeImagineFlg) {
			//初回来店営業日登録
			int y = year;
			int m = month - 3;
			if (m < 1) {
				y -= 1;
				m += 12;
			}
			Date startOpenDate = GrDate.changeDate(y, m, 1);
			m = m + 2;
			if (m > 12) {
				y += 1;
				m -= 12;
			}
			Date endOpenDate = GrDate.changeDate(y, m, GrDate.getManthEnd(y, m));

			try {

				//テンポラリテーブル作成
				this.salesDailySummaryDao.createHmma02103STaskSalesTemp(companyCd, officeCd, GrDate.dateToStr(startOpenDate, "yyyyMMdd"), GrDate.dateToStr(endOpenDate, "yyyyMMdd"));
				this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();

//			//	this.firstVisitOpenDateDao.deleteOpenDateReturned(companyCd, startOpenDate, endOpenDate);
//				this.firstVisitOpenDateDao.insertOpenDateRange(companyCd, officeCd, startOpenDate, endOpenDate);
//				this.firstVisitOpenDateDao.deleteOpenDateRange(companyCd, officeCd, startOpenDate, endOpenDate);
//				this.firstVisitOpenDateDao.updateOpenDateRange(companyCd, officeCd, startOpenDate, endOpenDate);

				raitenUriageList = this.salesResultsTantouHikakuDao.selectRaitenUriage(companyCd, officeCd, startOpenDate, endOpenDate, isZeinuki);

			} finally {

				//テンポラリテーブル削除
				this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();

			}
		}

		int cnt = 0;
		for (SalesResultsTantouHikakuDto dto : srthItems) {
			// 総売上単価
			dto.setThSalUnitPrice(calcTanka(dto.getThSalTotal(), dto.getThHeadCount()));
//			// 技術売上単価
//			dto.setGijutsuTanka(calcTanka(dto.getGijutsuUriage(), dto.getGijutsuKyakusu()));
//			// 店販売上単価
//			dto.setTenpanTanka(calcTanka(dto.getTenpanUriage(), dto.getTenpanKyakusu()));
			// 指名売上単価
			dto.setShimeiGijutsuTanka(
					calcTanka(dto.getShimeiGijutsuUriage(), dto.getShimeiGijutsuKyakusu()));
			// フリー売上単価
			dto.setFreeGijutsuTanka(calcTanka(dto.getFreeGijutsuUriage(), dto.getFreeGijutsuKyakusu()));
			// 男性客単価
			dto.setManTanka(calcTanka(dto.getManUriage(), dto.getManKyakusu()));
			// 女性客単価
			dto.setWomanTanka(calcTanka(dto.getWomanUriage(), dto.getWomanKyakusu()));
			// 性別不明客単価
			dto.setOtherManTanka(calcTanka(dto.getOtherManUriage(), dto.getOtherManKyakusu()));
			// 新規客単価
			dto.setVisitFirstTanka(calcTanka(dto.getVisitFirstUriage(), dto.getVisitFirstKyakusu()));
			// 再来客単価
			dto.setVisitSecondTanka(calcTanka(dto.getVisitSecondUriage(), dto.getVisitSecondKyakusu()));
			// 固定客単価
			dto.setVisitKoteiTanka(calcTanka(dto.getVisitKoteiUriage(), dto.getVisitKoteiKyakusu()));
			// ごぶさた客単価
			dto.setVisitSilenceTanka(calcTanka(dto.getVisitSilenceUriage(), dto.getVisitSilenceKyakusu()));

			// 店販客数
			srthItems.get(cnt).setTenpanKyakusu(
					srthItems.get(cnt).getTenpanSyahannukiKyakusu()
					+ srthItems.get(cnt).getSyahanKonyusyasu());

			// 技術単価
			if (dto.getGijutsuUriage() > 0
					&& dto.getGijutsuKyakusu() > 0) {
				srthItems.get(cnt).setGijutsuTanka(
						new BigDecimal(dto.getGijutsuUriage()
								/ dto.getGijutsuKyakusu()));
			} else {
				srthItems.get(cnt).setGijutsuTanka(BigDecimal.ZERO);
			}
			// 店販単価
			if (dto.getTenpanUriage() > 0
					&& dto.getTenpanKyakusu() > 0) {
				srthItems.get(cnt).setTenpanTanka(
						new BigDecimal(dto.getTenpanUriage()
								/ dto.getTenpanKyakusu()));
			} else {
				srthItems.get(cnt).setTenpanTanka(BigDecimal.ZERO);
			}
			// 全体単価
			if (dto.getThSalTotal() > 0
					&& dto.getThHeadCount() > 0) {
				srthItems.get(cnt).setThSalTotalPerHeadCnt(
						new BigDecimal(dto.getThSalTotal()
								/ dto.getThHeadCount()));
			} else {

				srthItems.get(cnt).setThSalTotalPerHeadCnt(BigDecimal.ZERO);
			}
			// 売上実績計上日
			srthItems.get(cnt).setUriageStartDate(startDate);
			srthItems.get(cnt).setUriageEndDate(endDate);

			// 技術売上(チケット抜き）
			dto.setGijutsuTicketnukiUriage(dto.getGijutsuUriage() - dto.getTicketUriage());

			// 技術客数(チケット抜き）
			dto.setGijutsuTicketnukiKyakusu(dto.getGijutsuKyakusu() - dto.getTicketKyakusu());

			Integer firstVisitCnt = 0;
			Integer firstRevisitCnt = 0;
			Integer secondVisitCnt = 0;
			Integer secondRevisitCnt = 0;
			Integer thirdVisitCnt = 0;
			Integer thirdRevisitCnt = 0;
			Integer fourthVisitCnt = 0;
			Integer fourthRevisitCnt = 0;

			//ユーザの再来店分析をリストから取得する
			for(Map<String, Object> rivisitMap : rivisitList){
				if(dto.getSrthHaUserId().equals(String.valueOf(rivisitMap.get("hauserid")))){
					if("0".equals(String.valueOf(rivisitMap.get("visitkbn")))){
						firstVisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("visitcnt")));
						firstRevisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("revisitcnt")));
					}else if("1".equals(String.valueOf(rivisitMap.get("visitkbn")))){
						secondVisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("visitcnt")));
						secondRevisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("revisitcnt")));
					}else if("2".equals(String.valueOf(rivisitMap.get("visitkbn")))){
						thirdVisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("visitcnt")));
						thirdRevisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("revisitcnt")));
					}else if("3".equals(String.valueOf(rivisitMap.get("visitkbn")))){
						fourthVisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("visitcnt")));
						fourthRevisitCnt = Integer.parseInt(String.valueOf(rivisitMap.get("revisitcnt")));
					}
				}
			}

			// 新規客再来数
			srthItems.get(cnt).setVisitFirst3MonthKyakusu(firstRevisitCnt);

			// 新規客再来率
			srthItems.get(cnt).setVisitFirst3Month(firstRevisitCnt != 0 ? new BigDecimal(firstRevisitCnt).divide(new BigDecimal(firstVisitCnt), 5, BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO);
			srthItems.get(cnt).setVisitFirst3MonthDisp(this.roundHalfUp(String.valueOf(srthItems.get(cnt).getVisitFirst3Month().multiply(new BigDecimal(100)).floatValue()), 1));

			// 2回目客再来数
			srthItems.get(cnt).setVisitSecond3MonthKyakusu(secondRevisitCnt);

			// 2回目客再来率
			srthItems.get(cnt).setVisitSecond3Month(secondRevisitCnt != 0 ? new BigDecimal(secondRevisitCnt).divide(new BigDecimal(secondVisitCnt), 5, BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO);
			srthItems.get(cnt).setVisitSecond3MonthDisp(this.roundHalfUp(String.valueOf(srthItems.get(cnt).getVisitSecond3Month().multiply(new BigDecimal(100)).floatValue()), 1));

			// 3回目客再来数
			srthItems.get(cnt).setVisitThird3MonthKyakusu(thirdRevisitCnt);

			// 3回目客再来率
			srthItems.get(cnt).setVisitThird3Month(thirdRevisitCnt != 0 ? new BigDecimal(thirdRevisitCnt).divide(new BigDecimal(thirdVisitCnt), 5, BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO);
			srthItems.get(cnt).setVisitThird3MonthDisp(this.roundHalfUp(String.valueOf(srthItems.get(cnt).getVisitThird3Month().multiply(new BigDecimal(100)).floatValue()), 1));

			// 固定客再来数
			srthItems.get(cnt).setVisitFourth3MonthKyakusu(fourthRevisitCnt);

			// 固定客再来率
			srthItems.get(cnt).setVisitFourth3Month(fourthRevisitCnt != 0 ? new BigDecimal(fourthRevisitCnt).divide(new BigDecimal(fourthVisitCnt), 5, BigDecimal.ROUND_HALF_UP) : BigDecimal.ZERO);
			srthItems.get(cnt).setVisitFourth3MonthDisp(this.roundHalfUp(String.valueOf(srthItems.get(cnt).getVisitFourth3Month().multiply(new BigDecimal(100)).floatValue()), 1));

			// 元客数算出
			BigDecimal sairaiTotal = BigDecimal.ZERO;
			if(srthItems.get(cnt).getVisitFirst3MonthKyakusu() > 0
					&& srthItems.get(cnt).getVisitFirst3Month().floatValue() > 0f ) {
				// 新規再来客から元客数を加算
				sairaiTotal = sairaiTotal.add(
						new BigDecimal(
								(float) srthItems.get(cnt).getVisitFirst3MonthKyakusu()
								/ srthItems.get(cnt).getVisitFirst3Month().floatValue()));
			}
			if(srthItems.get(cnt).getVisitSecond3MonthKyakusu() > 0
					&& srthItems.get(cnt).getVisitSecond3Month().floatValue() > 0f ) {
				// 2回目再来客から元客数を加算
				sairaiTotal = sairaiTotal.add(
						new BigDecimal(
								(float) srthItems.get(cnt).getVisitSecond3MonthKyakusu()
								/ srthItems.get(cnt).getVisitSecond3Month().floatValue()));
			}
			if(srthItems.get(cnt).getVisitThird3MonthKyakusu() > 0
					&& srthItems.get(cnt).getVisitThird3Month().floatValue() > 0f ) {
				// 3回目再来客から元客数を加算
				sairaiTotal = sairaiTotal.add(
						new BigDecimal(
								(float) srthItems.get(cnt).getVisitThird3MonthKyakusu()
								/ srthItems.get(cnt).getVisitThird3Month().floatValue()));
			}
			if(srthItems.get(cnt).getVisitFourth3MonthKyakusu() > 0
					&& srthItems.get(cnt).getVisitFourth3Month().floatValue() > 0f ) {
				// 固定再来客から元客数を加算
				sairaiTotal = sairaiTotal.add(
						new BigDecimal(
								(float) srthItems.get(cnt).getVisitFourth3MonthKyakusu()
								/ srthItems.get(cnt).getVisitFourth3Month().floatValue()));
			}

			// 総再来客数
			srthItems.get(cnt).setVisitTotal3MonthKyakusu(
					srthItems.get(cnt).getVisitFirst3MonthKyakusu()
					+ srthItems.get(cnt).getVisitSecond3MonthKyakusu()
					+ srthItems.get(cnt).getVisitThird3MonthKyakusu()
					+ srthItems.get(cnt).getVisitFourth3MonthKyakusu());

			// 総再来客率（元客 / 再来客）
			float repeatCustomertCountRate = (float) 0;
			if(0f < sairaiTotal.floatValue() && 0 < srthItems.get(cnt).getVisitTotal3MonthKyakusu()) {
				repeatCustomertCountRate = (float) ( srthItems.get(cnt).getVisitTotal3MonthKyakusu()) / sairaiTotal.floatValue();
			}
			srthItems.get(cnt).setVisitTotal3Month(new BigDecimal(repeatCustomertCountRate));

			// 総再来客率表示用
			srthItems.get(cnt).setVisitTotal3MonthDisp(this.roundHalfUp(String.valueOf(srthItems.get(cnt).getVisitTotal3Month().multiply(new BigDecimal(100)).floatValue()), 1));

//			// スコア
//			srthItems.get(cnt).setScore(
//				this.salesResultsTantouHikakuDao.selectTantouScore(
//						companyCd,
//						dto.getSrthHaUserId(),
//						null,
//						true,
//						startDate,
//						endDate));

			// 担当別商品グループ集計を取得する
//			this.salesStaffGroupDailySummaryDao.createTableSalGroupCountTemp(companyCd,
//					GrDate.timestampToStr(startDate, "yyyy-MM-dd"), GrDate.timestampToStr(endDate, "yyyy-MM-dd"));
//			this.salesStaffGroupDailySummaryDao.createTableSalGroupCountTempPkey();
//			this.salesStaffGroupDailySummaryDao.deleteTableSalGroupCountTempReturnedDest();
//			this.salesStaffGroupDailySummaryDao.deleteTableSalGroupCountTempReturnedSrc();
//			this.salesStaffGroupDailySummaryDao.createTableSadGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.createTableSadGroupCountTempPkey();
//			this.salesStaffGroupDailySummaryDao.createTableSasGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.createTableSasGroupCountTempPkey();
			List<SalesStaffGroupDailySummaryDto> lstSsgdsDto = this.salesStaffGroupDailySummaryDao.selectByTenpoGroupNo(
					companyCd, tenpoGroupNo, GrDate.timestampToStr(startDate, "yyyyMMdd"),
					GrDate.timestampToStr(endDate, "yyyyMMdd"), dto.getSrthHaUserId(), isZeinuki);
//			this.salesStaffGroupDailySummaryDao.deleteTableSalGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.deleteTableSadGroupCountTemp();
//			this.salesStaffGroupDailySummaryDao.deleteTableSasGroupCountTemp();

			Float workTimeHour = Float.valueOf(srthItems.get(cnt).getWorkTimeHourDisp());
			Float workTimeMinute = Float.valueOf(srthItems.get(cnt).getWorkTimeMinuteDisp());

			if((workTimeHour + (workTimeMinute / 60)) == 0){
				dto.setSaleTotalParWorkTime(BigDecimal.ZERO);
			}else{
				dto.setSaleTotalParWorkTime(
						new BigDecimal(srthItems.get(cnt).getThSalTotal() / (workTimeHour + (workTimeMinute / 60))));
			}

			//施術回数
			dto.setWorkingCountDisp(String.valueOf(dto.getWorkingCount()));
			//平均施術時間
			dto.calculateAverageTime();

			//TODO:暫定処理 集計テーブルに存在しないためここで値を設定する 集計テーブルに追加されたら消す
			//if(!realTimeSummaryFlg){
				// 主担当者数
				srthItems.get(cnt).setMainTantouCount(
						this.salesResultsTantouHikakuDao.selectMainTantouCount(
								companyCd,
								dto.getSrthHaUserId(),
								null,
								true,
								startDate,
								endDate));
			//}

			if (customizeImagineFlg) {
				// 新規 売上
				srthItems.get(cnt).setShinkiUriage(0L);
				// 再来 売上
				srthItems.get(cnt).setSairaiUriage(0L);
				// 固定 売上
				srthItems.get(cnt).setKoteiUriage(0L);
				// 再来+固定 売上
				srthItems.get(cnt).setSairaiKoteiUriage(0L);
				for(Map<String, Object> raitenUriageMap : raitenUriageList){
					if(dto.getSrthHaUserId().equals((String)raitenUriageMap.get("hauserid"))){
						// 新規 売上
						srthItems.get(cnt).setShinkiUriage((Long)raitenUriageMap.get("shinkiuriage"));
						// 再来 売上
						srthItems.get(cnt).setSairaiUriage((Long)raitenUriageMap.get("sairaiuriage"));
						// 固定 売上
						srthItems.get(cnt).setKoteiUriage((Long)raitenUriageMap.get("koteiuriage"));
						// 再来+固定 売上
						srthItems.get(cnt).setSairaiKoteiUriage(srthItems.get(cnt).getSairaiUriage() + srthItems.get(cnt).getKoteiUriage());
						break;
					}
				}
			}

			// 商品グループ
			List<SrthScissorsGoodsGroupDto> lstSrthGroup = new ArrayList<SrthScissorsGoodsGroupDto>();
			SrthScissorsGoodsGroupDto dtoSrthGroup = null;
			for (GoodsGroupDto dtoGg : lstGoodsGroupDto) {
				SalesStaffGroupDailySummaryDto dtoSsgds = null;
				// 同じ商品グループのレコードを特定する
				for (SalesStaffGroupDailySummaryDto dtoSrch : lstSsgdsDto) {
					if (dtoSrch.getGoodsGroup().equals(dtoGg.getGoodsGroup())) {
						dtoSsgds = dtoSrch;
						break;
					}
				}
				dtoSrthGroup = new SrthScissorsGoodsGroupDto();
				dtoSrthGroup.setGoodsGroupUriage(0L);
				dtoSrthGroup.setGoodsGroupKyakusu(0L);

				// 比率
				dtoSrthGroup.setGoodsGroupKyakusuRate(0.0f);
				dtoSrthGroup.setGoodsGroupKyakusuRateDsp("0.0");

				dtoSrthGroup.setGoodsGroupChargeTicketsUsed(0L);
				dtoSrthGroup.setGoodsGroupCourseTicketsUsed(0L);
				if (null != dtoSsgds) {
					// 売上
					dtoSrthGroup.setGoodsGroupUriage(dtoSsgds.getSellGroupSales());
					// 客数（客数を売上のヘッドカウントでなく、有効売上の売上グループ件数でカウントして組客時の客数を正常化）
					//dtoSrthGroup.setGoodsGroupKyakusu(dtoSsgds.getSellGroupCount());
					dtoSrthGroup.setGoodsGroupKyakusu(dtoSsgds.getSellGroupKumiCount());

					// 比率
					if (null != dto.getMainTantouCount() && 0 < dto.getMainTantouCount()) {
						dtoSrthGroup.setGoodsGroupKyakusuRate((float) dtoSrthGroup.getGoodsGroupKyakusu() / (float) dto.getMainTantouCount() * 100);
						dtoSrthGroup.setGoodsGroupKyakusuRateDsp(floatRoundHalfUp(dtoSrthGroup.getGoodsGroupKyakusuRate()));
					}

					// チャージチケット利用
					dtoSrthGroup.setGoodsGroupChargeTicketsUsed(dtoSsgds.getSellGroupChargeTicketsUsed());
					// コースチケット利用
					dtoSrthGroup.setGoodsGroupCourseTicketsUsed(dtoSsgds.getSellGroupCourseTicketsUsed());
				}
				dtoSrthGroup.setGoodsGroupTanka(
						calcTanka(dtoSrthGroup.getGoodsGroupUriage(), dtoSrthGroup.getGoodsGroupKyakusu()));
				lstSrthGroup.add(dtoSrthGroup);
			}
			dto.setGoodsGroupJissekiItems(lstSrthGroup);


			// スタッフ稼働率を取得
			// バッチ集計時はsales_staff_daily_summaryからデータを取得済みのため、リアルタイム集計時のみ実施.
			/*
			if (realTimeSummaryFlg) {
				// 実働時間を算出.
				dto.setWorkTime(workTimeHour.intValue() * 60 + workTimeMinute.intValue());

				// 施術時間を取得.
				dto.setWorkingMins(this.selectStandardStayTimeRange(companyCd, dto.getSrthHaUserId(), officeCd, startDate, endDate));
			}
			*/

			// スタッフ稼働率を計算.
			dto.calculateStaffOccupancyRate(1);

			cnt++;
		}
		return srthItems;
	}

	/**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	public String floatRoundHalfUp(Float val) {

		return val != null ? roundHalfUp(val.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 * @param val 数値
	 * @param fraction 表示する小数点以下の桁数
	 * @return
	 */
    private String roundHalfUp(String val,int fraction){

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction,BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

    /**
     * 店舗グループNOから店舗の取得
     */
    public List<OfficeDto> getOfficeDtoList(int companyCd, int tenpoGroupNo) {
    	return this.officeDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo);
    }

	/**
	 * 商品グループを取得する
	 *
	 * @param companyCd
	 * @param tenpoNo
	 * @return
	 */
	public List<GoodsGroupDto> selectGoodsGroupList(Integer companyCd, Integer tenpoNo) {
		return goodsGroupDao.selectByTenpoGroupNoWithAll(companyCd, tenpoNo);
	}
}
