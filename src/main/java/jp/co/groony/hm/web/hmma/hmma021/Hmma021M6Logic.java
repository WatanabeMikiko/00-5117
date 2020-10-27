/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import jp.co.groony.hm.dao.DaysDao;
import jp.co.groony.hm.dao.RaitenDoukiDailySummaryDao;
import jp.co.groony.hm.dao.SalesCtualExpenseGoodsSaleKbnDailySummaryDao;
import jp.co.groony.hm.dao.SalesDataSummaryDao;
import jp.co.groony.hm.dao.SalesGoodsWorkDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffDailySummarySecondDao;
import jp.co.groony.hm.dto.RaitenDoukiDailySummaryDto;
import jp.co.groony.hm.dto.SalesCtualExpenseGoodsSaleKbnDailySummaryDto;
import jp.co.groony.hm.dto.SalesDataSummaryDto;
import jp.co.groony.hm.dto.SalesGoodsWorkDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummarySecondDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;

/**
 * 売上管理－専用帳票出力－数値管理シート
 * @author a.satou
 *
 */
public class Hmma021M6Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 売上データ 実績帳票 Dao
	 */
	public	SalesDataSummaryDao salesDataSummaryDao;

	/**
	 * 日別実費・物販区分集計 Dao
	 */
	public SalesCtualExpenseGoodsSaleKbnDailySummaryDao salesCtualExpenseGoodsSaleKbnDailySummaryDao;

	/**
	 * 日別初回来店動機集計DAO
	 */
	public RaitenDoukiDailySummaryDao raitenDoukiDailySummaryDao;

	/**
	 * 日別担当別売上集計2DAO
	 */
	public SalesStaffDailySummarySecondDao salesStaffDailySummarySecondDao;

	/**
	 * 日別業務商品集計DAO
	 */
	public SalesGoodsWorkDailySummaryDao salesGoodsWorkDailySummaryDao;

	/**
	 * 日付作成DAO
	 */
	public DaysDao daysDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 日別の売上リスト取得
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	public List<SalesDataSummaryDto> getSalesDataSummaryDtoDaily( final Integer companyCd, final Integer officeCd, final boolean isZeinuki, Date date) throws InterruptedException, ParseException {

		List<SalesDataSummaryDto> salesDataSummaryList = new ArrayList<SalesDataSummaryDto>();

		String mm = GrDate.dateToStr(date, "yyyyMM").substring(4,6);
		int yyyy = Integer.parseInt(GrDate.dateToStr(date, "yyyyMM").substring(0,4));
	    int MM = Integer.parseInt(mm);
		int day = GrDate.getManthEnd(yyyy, MM);

		String eDay = String.valueOf(day);
		String oDate = yyyy + mm + "01";
		String eDate = yyyy + mm + eDay;

		//延べ合計用
		Long tenpoObjectsProceedsTotal = 0L;
		Long totalSales = 0L;
		Long salesAmountNewDiseaseCourseTicketsCash = 0L;
		Long salesAmountRepeatedAgainCourseTicketsCash = 0L;
		Long salesAmountNewDiseaseCourseTicketsCredit = 0L;
		Long salesAmountRepeatedAgainCourseTicketsCredit = 0L;
		Long objectsProceedsCourseTicketsAccumulation = 0L;
		Long salesAmountInsuranceAccumulation = 0L;
		Long salesAmountCashAccumulation = 0L;
		Long massageCashAccumulation = 0L;
		Long mpfCashAccumulation = 0L;
		Long acupunctureMoxibustionCashAccumulation = 0L;
		Long circularSkinAcupunctureAccumulation = 0L;
		Long postpartumCorrectionCashAccumulation = 0L;
		Long maternitySalesAccumulation = 0L;
		Long osgutSalesCashAccumulation = 0L;
		Long rakuTrainSalesAccumulation = 0L;
		Long atiboHighSocksSalesAccumulation = 0L;
		Long drainageSpatsSalesAccumulation = 0L;
		Long pumpSalesAccumulation = 0L;
		Long otherNotThreeSalesAccumulation = 0L;
		Long otherGrantSalesAccumulation = 0L;
		Long pillowSalesAccumulation =0L;
		Long totalActualExpensesCashAccumulation = 0L;
		Long storeSalesAccumulation = 0L;
		Long visitorCountUniqueTotal = 0L;
		Long visitorCountNewDiseaseTotal = 0L;
		Long visitorCountRepeatedAgainTotal = 0L;
		Long visitorCountNewDiseaseCourseTicketsTotal = 0L;
		Long visitorCountCaliWorkersAccidentTotal = 0L;
		Long visitorCountCaliWorkersAccidentNewDiseaseTotal = 0L;
		Long visitorCountCaliWorkersAccidentRepeatedAgainTotal = 0L;
		Long secondCountNewDiseaseTotal = 0L;
		Long secondCountRepeatedAgainTotal = 0L;

		List<SalesDataSummaryDto> salesDataSummaryDtoList = this.salesDataSummaryDao.selectSalesDataSummaryList(companyCd, officeCd, oDate, eDate);

		/*----------------------------------*/
		// 集計対象となる期間に含まれる日付の一覧を取得
		TreeSet<String> openDateSet = new TreeSet<String>(this.daysDao.selectDateList(oDate, eDate));
		// 日ごとの稼働日累計
		Map<String, BigDecimal> openDateMap = this.getOperatingDateAccumulation(companyCd, officeCd, oDate, eDate);
		// 稼働日数累計
		BigDecimal operationDay = this.getOperatingDate(companyCd, officeCd, oDate, eDate);
		//商品.実費・物販区分リストを取得
		Map<String, List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto>> salesDataCtualExpenseGoodsSaleKbnMap = selectSalesCtualExpenseGoodsSaleKbnDailySummary(companyCd, officeCd, oDate, eDate);
		//保険来院経路 日別来店動機一覧を取得
		Map<String, List<RaitenDoukiDailySummaryDto>> visitCountNewDiseaseMap = this.getVisitCountNewDiseaseList(companyCd, officeCd, oDate, eDate);
		//自賠責来院経路 日別来店動機一覧を取得
		Map<String, List<RaitenDoukiDailySummaryDto>> visitCountCaliOnewDiseaseMap = this.getVisitCountCaliOnewDiseaseList(companyCd, officeCd, oDate, eDate);
		//日別担当別 院内回数券ＭＡＸ購入率 取得
		Map<String, List<SalesStaffDailySummarySecondDto>> visitorCountNewDiseaseCourseTicketsMap = this.getVisitorCountNewDiseaseCourseTicketsMax(companyCd, officeCd, openDateSet);
		//担当別 リピート率（院）
		Map<String, List<SalesStaffDailySummarySecondDto>> salesStaffDailySummarySecondRepeatRateMap = this.getSalesStaffDailySummarySecondCount(companyCd, officeCd, openDateSet);
		//担当別 男女比率
		Map<String, List<SalesStaffDailySummarySecondDto>> salesStaffDailySummarySecondMaleAndFemaleMap = this.getSalesStaffDailySummarySecondMaleAndFemale(companyCd, officeCd, openDateSet);
		//日別担当別 治療時間 取得
		Map<String, List<SalesStaffDailySummarySecondDto>> salesStaffDailySummarySecondListMap = this.getSalesStaffDailySummarySecondList(companyCd, officeCd, openDateSet);
		//日別業務商品リスト集計 取得
		Map<String, List<SalesGoodsWorkDailySummaryDto>> salesGoodsWorkDailySummaryMap = this.getSalesGoodsWorkDailySummaryDtoList(companyCd, officeCd, openDateSet);

		for( SalesDataSummaryDto sdsListDto : salesDataSummaryDtoList ) {

			if(sdsListDto != null) {
				//累積稼働日数
				sdsListDto.setOperatingDayAccumulation(openDateMap.get(sdsListDto.getOpenDateSt()));
				//稼働日数
				sdsListDto.setOperatingDay(operationDay);
				//自賠責を除いた1人あたりの総単価
				Long visitorCountCali = GrNumeric.convNull(sdsListDto.getSalesDailyVisitorCountUnique(), 0L) - GrNumeric.convNull(sdsListDto.getVisitorCountCali(), 0L);
				sdsListDto.setCailOtherAllFecundity(divide(GrNumeric.convNull(sdsListDto.getSalesAmountCaliOther(), 0L), visitorCountCali));

				//回数券購入単価
				sdsListDto.setUnitPriceCaliOtherNewDiseaseCourseTickets(divide(sdsListDto.getSalesAmountCaliOtherNewDiseaseCourseTickets(), sdsListDto.getVisitorCountCaliOtherNewDiseaseCourseTickets()));

				//------- 売上目標 -------
				//延べ売上
				tenpoObjectsProceedsTotal = add(tenpoObjectsProceedsTotal, sdsListDto.getTenpoObjectsProceeds());
				sdsListDto.setTenpoObjectsProceedsAccumulation(tenpoObjectsProceedsTotal);
				//------- 売上実績 -------
				//延べ売上
				totalSales = add(totalSales, sdsListDto.getTenpoTotalSales());
				sdsListDto.setTenpoTotalSalesAccumulation(totalSales);
				//------- 達成率 -------
				sdsListDto.setAchievementRate(rate(sdsListDto.getTenpoTotalSales(), sdsListDto.getTenpoObjectsProceeds()));
				//差
				sdsListDto.setAchievementRateDifference(sdsListDto.getTenpoTotalSales() - sdsListDto.getTenpoObjectsProceeds());
				//------- 回数券 -------
				//当日(新規)
				sdsListDto.setSalesAmountNewDiseaseCourseTicketsCash(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCash());
				//延べ売上
				salesAmountNewDiseaseCourseTicketsCash = add(salesAmountNewDiseaseCourseTicketsCash, sdsListDto.getSalesAmountNewDiseaseCourseTicketsCash());
				sdsListDto.setSalesAmountNewDiseaseCourseTicketsCashAccumulation(salesAmountNewDiseaseCourseTicketsCash);
				//当日(従来)
				sdsListDto.setSalesAmountCourseTicketsCash(sdsListDto.getSalesAmountRepeatedCourseTicketsCash() +  sdsListDto.getSalesAmountAgainCourseTicketsCash());
				//延べ売上
				salesAmountRepeatedAgainCourseTicketsCash = add(salesAmountRepeatedAgainCourseTicketsCash, sdsListDto.getSalesAmountRepeatedCourseTicketsCash(), sdsListDto.getSalesAmountAgainCourseTicketsCash());
				sdsListDto.setSalesAmountRepeatedCourseTicketsCashAccumulation(salesAmountRepeatedAgainCourseTicketsCash);
				//総延べ売上
				sdsListDto.setCourseTicketsCashAccumulation(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCashAccumulation() + sdsListDto.getSalesAmountRepeatedCourseTicketsCashAccumulation());
				//------- 回数券（クレジット） -------
				//当日(新規)
				sdsListDto.setSalesAmountNewDiseaseCourseTicketsCredit(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCredit());
				//延べ売上
				salesAmountNewDiseaseCourseTicketsCredit = add(salesAmountNewDiseaseCourseTicketsCredit, sdsListDto.getSalesAmountNewDiseaseCourseTicketsCredit());
				sdsListDto.setSalesAmountNewDiseaseCourseTicketsCreditAccumulation(salesAmountNewDiseaseCourseTicketsCredit);
				//当日(従来
				sdsListDto.setSalesAmountCourseTicketsCredit(sdsListDto.getSalesAmountRepeatedCourseTicketsCredit() + sdsListDto.getSalesAmountAgainCourseTicketsCredit());
				//延べ売上
				salesAmountRepeatedAgainCourseTicketsCredit = add(salesAmountRepeatedAgainCourseTicketsCredit, sdsListDto.getSalesAmountRepeatedCourseTicketsCredit(), sdsListDto.getSalesAmountAgainCourseTicketsCredit());
				sdsListDto.setSalesAmountRepeatedCourseTicketsCreditAccumulation(salesAmountRepeatedAgainCourseTicketsCredit);
				//総延べ売上
				sdsListDto.setCourseTicketsCreditAccumulation(sdsListDto.getSalesAmountNewDiseaseCourseTicketsCreditAccumulation() + sdsListDto.getSalesAmountRepeatedCourseTicketsCreditAccumulation());
				//------- 回数券目標 -------
				//一日達成率
				sdsListDto.setAchievementRateCourseTickets(this.getAchievementRateCourseTickets(sdsListDto));
				//延べ目標
				objectsProceedsCourseTicketsAccumulation = add(objectsProceedsCourseTicketsAccumulation, sdsListDto.getObjectsProceedsCourseTickets());
				sdsListDto.setObjectsProceedsCourseTicketsAccumulation(objectsProceedsCourseTicketsAccumulation);
				//延べ実績
				sdsListDto.setCourseTicketsAccumulation(sdsListDto.getCourseTicketsCashAccumulation() + sdsListDto.getCourseTicketsCreditAccumulation());
				//延べ達成率
				sdsListDto.setAchievementRateCourseTicketsAccumulation(rate(sdsListDto.getCourseTicketsAccumulation(), sdsListDto.getObjectsProceedsCourseTicketsAccumulation()));
				//差
				sdsListDto.setAchievementRateCourseTicketsDifference(sdsListDto.getCourseTicketsAccumulation() - sdsListDto.getObjectsProceedsCourseTicketsAccumulation());
				//------- 窓口 -------
				//延べ売上
				salesAmountInsuranceAccumulation = add(salesAmountInsuranceAccumulation, sdsListDto.getSalesAmountInsurance());
				sdsListDto.setSalesAmountInsuranceAccumulation(salesAmountInsuranceAccumulation);

				//商品.実費・物販区分リスト
				List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto> salesDataCtualExpenseGoodsSaleKbnList = salesDataCtualExpenseGoodsSaleKbnMap.get(sdsListDto.getOpenDateSt());
				if (salesDataCtualExpenseGoodsSaleKbnList != null && salesDataCtualExpenseGoodsSaleKbnList.size() != 0) {
					for (SalesCtualExpenseGoodsSaleKbnDailySummaryDto row : salesDataCtualExpenseGoodsSaleKbnList) {

						//------- 初検料（現金） -------
						//当日
						if(row.getItemCd().equals("1")){
							sdsListDto.setSalesAmountCash(row.getSalesAmountCash());

						//------- マッサージ（現金） -------
						//当日
						} else if(row.getItemCd().equals("2")){
							sdsListDto.setMassageCash(row.getSalesAmountCash());

						//------- MPF（現金） -------
						//当日
						} else if(row.getItemCd().equals("3")){
							sdsListDto.setMpfCash(row.getSalesAmountCash());

						//------- 鍼灸（現金） -------
						//当日
						} else if(row.getItemCd().equals("4")){
							sdsListDto.setAcupunctureMoxibustionCash(row.getSalesAmountCash());

						//------- 円皮鍼 -------
						//当日
						} else if(row.getItemCd().equals("5")){
							sdsListDto.setCircularSkinAcupuncture(row.getSalesAmount());

						//------- 産後矯正（現金） -------
						//当日
						} else if(row.getItemCd().equals("6")){
							sdsListDto.setPostpartumCorrectionCash(row.getSalesAmountCash());

						//------- マタニティー -------
						//当日
						} else if(row.getItemCd().equals("7")){
							sdsListDto.setMaternitySales(row.getSalesAmount());

						//------- オスグット（現金） -------
						//当日
						} else if(row.getItemCd().equals("8")){
							sdsListDto.setOsgutSalesCash(row.getSalesAmountCash());

						//------- 楽トレ -------
						//当日
						} else if(row.getItemCd().equals("9")){
							sdsListDto.setRakuTrainSales(row.getSalesAmount());

						//------- アティーボハイソックス -------
						//当日
						} else if(row.getItemCd().equals("10")){
							sdsListDto.setAtiboHighSocksSales(row.getSalesAmount());

							//クレジット
							sdsListDto.setAtiboHighSocksCredit(row.getSalesAmountCredit());

						//------- ドレナージュスパッツ -------
						//当日
						} else if(row.getItemCd().equals("11")){
							sdsListDto.setDrainageSpatsSales(row.getSalesAmount());

						//------- パンプ -------
						//当日
						} else if(row.getItemCd().equals("12")){
							sdsListDto.setPumpSales(row.getSalesAmount());

						//------- その他（3つの商品以外） -------
						//当日
						} else if(row.getItemCd().equals("13")){
							sdsListDto.setOtherNotThreeSales(row.getSalesAmount());

						//------- グラント以外 -------
						//当日
						} else if(row.getItemCd().equals("14")){
							sdsListDto.setOtherGrantSales(row.getSalesAmount());

						//------- 枕 -------
						//当日
						} else if(row.getItemCd().equals("15")){
							sdsListDto.setPillowSales(row.getSalesAmount());
						}
					}

				} else {
					//------- 初検料（現金） -------
					//当日
					sdsListDto.setSalesAmountCash(0L);

					//延べ売上
					salesAmountCashAccumulation = add(salesAmountCashAccumulation, sdsListDto.getSalesAmountCash());
					sdsListDto.setSalesAmountCashAccumulation(salesAmountCashAccumulation);

					//------- マッサージ（現金） -------
					//当日
					sdsListDto.setMassageCash(0L);
					//延べ売上
					massageCashAccumulation = add(massageCashAccumulation, sdsListDto.getMassageCash());
					sdsListDto.setMassageCashAccumulation(massageCashAccumulation);

					//------- MPF（現金） -------
					//当日
					sdsListDto.setMpfCash(0L);
					//延べ売上
					mpfCashAccumulation = add(mpfCashAccumulation, sdsListDto.getMpfCash());
					sdsListDto.setMpfCashAccumulation(mpfCashAccumulation);

					//------- 鍼灸（現金） -------
					//当日
					sdsListDto.setAcupunctureMoxibustionCash(0L);
					//延べ売上
					acupunctureMoxibustionCashAccumulation = add(acupunctureMoxibustionCashAccumulation, sdsListDto.getAcupunctureMoxibustionCash());
					sdsListDto.setAcupunctureMoxibustionCashAccumulation(acupunctureMoxibustionCashAccumulation);

					//------- 円皮鍼 -------
					//当日
					sdsListDto.setCircularSkinAcupuncture(0L);
					//延べ売上
					circularSkinAcupunctureAccumulation = add(circularSkinAcupunctureAccumulation, sdsListDto.getCircularSkinAcupuncture());
					sdsListDto.setCircularSkinAcupunctureAccumulation(circularSkinAcupunctureAccumulation);

					//------- 産後矯正（現金） -------
					//当日
					sdsListDto.setPostpartumCorrectionCash(0L);
					//延べ売上
					postpartumCorrectionCashAccumulation = add(postpartumCorrectionCashAccumulation, sdsListDto.getPostpartumCorrectionCash());
					sdsListDto.setPostpartumCorrectionCashAccumulation(postpartumCorrectionCashAccumulation);

					//------- マタニティー -------
					//当日
					sdsListDto.setMaternitySales(0L);
					//延べ売上
					maternitySalesAccumulation = add(maternitySalesAccumulation, sdsListDto.getMaternitySales());
					sdsListDto.setMaternitySalesAccumulation(maternitySalesAccumulation);

					//------- オスグット（現金） -------
					//当日
					sdsListDto.setOsgutSalesCash(0L);
					//延べ売上
					osgutSalesCashAccumulation = add(osgutSalesCashAccumulation, sdsListDto.getOsgutSalesCash());
					sdsListDto.setOsgutSalesCashAccumulation(osgutSalesCashAccumulation);

					//------- 楽トレ -------
					//当日
					sdsListDto.setRakuTrainSales(0L);
					//延べ売上
					rakuTrainSalesAccumulation = add(rakuTrainSalesAccumulation, sdsListDto.getRakuTrainSales());
					sdsListDto.setRakuTrainSalesAccumulation(rakuTrainSalesAccumulation);

					//------- アティーボハイソックス -------
					//当日
					sdsListDto.setAtiboHighSocksSales(0L);
					//延べ売上
					atiboHighSocksSalesAccumulation = add(atiboHighSocksSalesAccumulation, sdsListDto.getAtiboHighSocksSales());
					sdsListDto.setAtiboHighSocksSalesAccumulation(atiboHighSocksSalesAccumulation);
					//クレジット
					sdsListDto.setAtiboHighSocksCredit(0L);

					//------- ドレナージュスパッツ -------
					//当日
					sdsListDto.setDrainageSpatsSales(0L);
					//延べ売上
					drainageSpatsSalesAccumulation = add(drainageSpatsSalesAccumulation, sdsListDto.getDrainageSpatsSales());
					sdsListDto.setDrainageSpatsSalesAccumulation(drainageSpatsSalesAccumulation);

					//------- パンプ -------
					//当日
					sdsListDto.setPumpSales(0L);
					//延べ売上
					pumpSalesAccumulation = add(pumpSalesAccumulation, sdsListDto.getPumpSales());
					sdsListDto.setPumpSalesAccumulation(pumpSalesAccumulation);

					//------- その他（3つの商品以外） -------
					//当日
					sdsListDto.setOtherNotThreeSales(0L);
					//延べ売上
					otherNotThreeSalesAccumulation = add(otherNotThreeSalesAccumulation, sdsListDto.getOtherNotThreeSales());
					sdsListDto.setOtherNotThreeSalesAccumulation(otherNotThreeSalesAccumulation);

					//------- グラント以外 -------
					//当日
					sdsListDto.setOtherGrantSales(0L);
					//延べ売上
					otherGrantSalesAccumulation = add(otherGrantSalesAccumulation, sdsListDto.getOtherGrantSales());
					sdsListDto.setOtherGrantSalesAccumulation(otherGrantSalesAccumulation);

					//------- 枕 -------
					//当日
					sdsListDto.setPillowSales(0L);
					//延べ売上
					pillowSalesAccumulation = add(pillowSalesAccumulation, sdsListDto.getPillowSales());
					sdsListDto.setPillowSalesAccumulation(pillowSalesAccumulation);
				}

				//初検料（現金）延べ売上
				salesAmountCashAccumulation = add(salesAmountCashAccumulation, sdsListDto.getSalesAmountCash());
				sdsListDto.setSalesAmountCashAccumulation(salesAmountCashAccumulation);
				//マッサージ（現金）延べ売上
				massageCashAccumulation = add(massageCashAccumulation, sdsListDto.getMassageCash());
				sdsListDto.setMassageCashAccumulation(massageCashAccumulation);
				//MPF（現金） 延べ売上
				mpfCashAccumulation = add(mpfCashAccumulation, sdsListDto.getMpfCash());
				sdsListDto.setMpfCashAccumulation(mpfCashAccumulation);
				//鍼灸（現金）延べ売上
				acupunctureMoxibustionCashAccumulation = add(acupunctureMoxibustionCashAccumulation, sdsListDto.getAcupunctureMoxibustionCash());
				sdsListDto.setAcupunctureMoxibustionCashAccumulation(acupunctureMoxibustionCashAccumulation);
				//円皮鍼 延べ売上
				circularSkinAcupunctureAccumulation = add(circularSkinAcupunctureAccumulation, sdsListDto.getCircularSkinAcupuncture());
				sdsListDto.setCircularSkinAcupunctureAccumulation(circularSkinAcupunctureAccumulation);
				//産後矯正（現金） 延べ売上
				postpartumCorrectionCashAccumulation = add(postpartumCorrectionCashAccumulation, sdsListDto.getPostpartumCorrectionCash());
				sdsListDto.setPostpartumCorrectionCashAccumulation(postpartumCorrectionCashAccumulation);
				//マタニティー 延べ売上
				maternitySalesAccumulation = add(maternitySalesAccumulation, sdsListDto.getMaternitySales());
				sdsListDto.setMaternitySalesAccumulation(maternitySalesAccumulation);
				//オスグット 延べ売上
				osgutSalesCashAccumulation = add(osgutSalesCashAccumulation, sdsListDto.getOsgutSalesCash());
				sdsListDto.setOsgutSalesCashAccumulation(osgutSalesCashAccumulation);
				//楽トレ 延べ売上
				rakuTrainSalesAccumulation = add(rakuTrainSalesAccumulation, sdsListDto.getRakuTrainSales());
				sdsListDto.setRakuTrainSalesAccumulation(rakuTrainSalesAccumulation);
				//アティーボハイソックス 延べ売上
				atiboHighSocksSalesAccumulation = add(atiboHighSocksSalesAccumulation, sdsListDto.getAtiboHighSocksSales());
				sdsListDto.setAtiboHighSocksSalesAccumulation(atiboHighSocksSalesAccumulation);
				//ドレナージュスパッツ 延べ売上
				drainageSpatsSalesAccumulation = add(drainageSpatsSalesAccumulation, sdsListDto.getDrainageSpatsSales());
				sdsListDto.setDrainageSpatsSalesAccumulation(drainageSpatsSalesAccumulation);
				//パンプ 延べ売上
				pumpSalesAccumulation = add(pumpSalesAccumulation, sdsListDto.getPumpSales());
				sdsListDto.setPumpSalesAccumulation(pumpSalesAccumulation);
				//その他（3つの商品以外）延べ売上
				otherNotThreeSalesAccumulation = add(otherNotThreeSalesAccumulation, sdsListDto.getOtherNotThreeSales());
				sdsListDto.setOtherNotThreeSalesAccumulation(otherNotThreeSalesAccumulation);
				//グラント以外 延べ売上
				otherGrantSalesAccumulation = add(otherGrantSalesAccumulation, sdsListDto.getOtherGrantSales());
				sdsListDto.setOtherGrantSalesAccumulation(otherGrantSalesAccumulation);
				//枕 延べ売上
				pillowSalesAccumulation = add(pillowSalesAccumulation, sdsListDto.getPillowSales());
				sdsListDto.setPillowSalesAccumulation(pillowSalesAccumulation);
				//------- 実費合計（現金） -------
				//当日
				sdsListDto.setTotalActualExpensesCash(this.getTotalActualExpensesCash(sdsListDto));
				//延べ売上
				totalActualExpensesCashAccumulation = add(totalActualExpensesCashAccumulation, sdsListDto.getTotalActualExpensesCash());
				sdsListDto.setTotalActualExpensesCashAccumulation(totalActualExpensesCashAccumulation);
				//------- 物販 -------
				//当日
				sdsListDto.setStoreSales(this.getStoreSales(sdsListDto));
				//延べ売上
				storeSalesAccumulation = add(storeSalesAccumulation, sdsListDto.getStoreSales());
				sdsListDto.setStoreSalesAccumulation(storeSalesAccumulation);
				//計
				sdsListDto.setVisitorCountCaliTotal(sdsListDto.getVisitorCountCaliOtherNewDisease() + sdsListDto.getVisitorCountCaliNewDisease());
				//------- 総患者数 -------
				//------- 総患者 -------
				//合計
				visitorCountUniqueTotal = add(visitorCountUniqueTotal, sdsListDto.getSalesDailyVisitorCountUnique());
				sdsListDto.setVisitorCountUniqueTotal(visitorCountUniqueTotal);
				//平均
				sdsListDto.setVisitorCountUniqueAverage(divide(sdsListDto.getVisitorCountUniqueTotal(), sdsListDto.getOperatingDayAccumulation()));
				//------- 新患内訳 -------
				//------- 新患 -------
//				//当日
//				sdsListDto.setVisitorCountNewDisease(add(sdsListDto.getVisitorCountNewDiseaseAm(), sdsListDto.getVisitorCountNewDiseasePm()));
				//合計
				visitorCountNewDiseaseTotal = add(visitorCountNewDiseaseTotal, sdsListDto.getVisitorCountNewDisease());
				sdsListDto.setVisitorCountNewDiseaseTotal(visitorCountNewDiseaseTotal);
				//------- 再患 -------
				//合計
				visitorCountRepeatedAgainTotal = add(visitorCountRepeatedAgainTotal, sdsListDto.getVisitorCountRepeatedAgain());
				sdsListDto.setVisitorCountRepeatedAgainTotal(visitorCountRepeatedAgainTotal);
				//------- 回数券購入者 -------
				//延べ
				visitorCountNewDiseaseCourseTicketsTotal = add(visitorCountNewDiseaseCourseTicketsTotal, sdsListDto.getVisitorCountNewDiseaseCourseTickets());
				sdsListDto.setVisitorCountNewDiseaseCourseTicketsAccumulation(visitorCountNewDiseaseCourseTicketsTotal);
				//------- 保険来院経路 -------
				//来院経路 日別来店動機一覧取得
				List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseItems = visitCountNewDiseaseMap.get(sdsListDto.getOpenDateSt());
				if (visitCountNewDiseaseItems == null) visitCountNewDiseaseItems = new ArrayList<RaitenDoukiDailySummaryDto>();
				sdsListDto.setVisitCountNewDiseaseItems(visitCountNewDiseaseItems);
				//合計
				sdsListDto.setVisitCountNewDiseaseTotal(this.getVisitCountNewDiseaseTotal(sdsListDto.getVisitCountNewDiseaseItems()));
				//------- 交通事故・労災患者数 -------
				//------- 来院数 -------
				//合計
				visitorCountCaliWorkersAccidentTotal = add(visitorCountCaliWorkersAccidentTotal, sdsListDto.getVisitorCountCaliWorkersAccident());
				sdsListDto.setVisitorCountCaliWorkersAccidentTotal(visitorCountCaliWorkersAccidentTotal);
				//平均
				sdsListDto.setVisitorCountCaliWorkersAccidentAverage(divide(sdsListDto.getVisitorCountCaliWorkersAccidentTotal(), sdsListDto.getOperatingDayAccumulation()));
				//------- 新患 -------
				//合計
				visitorCountCaliWorkersAccidentNewDiseaseTotal = add(visitorCountCaliWorkersAccidentNewDiseaseTotal, sdsListDto.getVisitorCountCaliWorkersAccidentNewDisease());
				sdsListDto.setVisitorCountCaliWorkersAccidentNewDiseaseTotal(visitorCountCaliWorkersAccidentNewDiseaseTotal);
				//------- 再患 -------
				//合計
				visitorCountCaliWorkersAccidentRepeatedAgainTotal = add(visitorCountCaliWorkersAccidentRepeatedAgainTotal, sdsListDto.getVisitorCountCaliWorkersAccidentRepeatedAgain());
				sdsListDto.setVisitorCountCaliWorkersAccidentRepeatedAgainTotal(visitorCountCaliWorkersAccidentRepeatedAgainTotal);
				//------- 自賠責来院経路 -------
				//来院経路 日別来店動機一覧取得
				List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseItems = visitCountCaliOnewDiseaseMap.get(sdsListDto.getOpenDateSt());
				if (visitCountCaliOnewDiseaseItems == null) visitCountCaliOnewDiseaseItems = new ArrayList<RaitenDoukiDailySummaryDto>();
				sdsListDto.setVisitCountCaliOnewDiseaseItems(visitCountCaliOnewDiseaseItems);
				//合計
				sdsListDto.setVisitCountCaliOnewDiseaseTotal(this.getVisitCountCaliOnewDiseaseTotal(sdsListDto.getVisitCountCaliOnewDiseaseItems()));

				// ----- 院内回数券購入率 -------
				sdsListDto.setVisitorCountNewDiseaseCourseTicketsRate(rate(sdsListDto.getVisitorCountNewDiseaseCourseTickets(), sdsListDto.getVisitorCountNewDisease()));
				// ----- 院内回数券ＭＡＸ購入率 -------
				sdsListDto.setVisitorCountNewDiseaseCourseTicketsMaxRate(rate(sdsListDto.getVisitorCountNewDiseaseCourseTicketsMax(), sdsListDto.getVisitorCountNewDisease()));

				//担当別 院内回数券ＭＡＸ購入率
				List<SalesStaffDailySummarySecondDto> visitorCountNewDiseaseCourseTicketsMaxItems = visitorCountNewDiseaseCourseTicketsMap.get(sdsListDto.getOpenDateSt());
				if (visitorCountNewDiseaseCourseTicketsMaxItems == null) visitorCountNewDiseaseCourseTicketsMaxItems = new ArrayList<SalesStaffDailySummarySecondDto>();
				sdsListDto.setVisitorCountNewDiseaseCourseTicketsMaxItems(visitorCountNewDiseaseCourseTicketsMaxItems);

				//担当別 ２回目リピート率（院）
				List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondRepeatRateItems = salesStaffDailySummarySecondRepeatRateMap.get(sdsListDto.getOpenDateSt());
				if (salesStaffDailySummarySecondRepeatRateItems == null) salesStaffDailySummarySecondRepeatRateItems = new ArrayList<SalesStaffDailySummarySecondDto>();
				sdsListDto.setSalesStaffDailySummarySecondRepeatRateItems(salesStaffDailySummarySecondRepeatRateItems);
				//新規２回目リピート率（院）
				secondCountNewDiseaseTotal = add(secondCountNewDiseaseTotal, sdsListDto.getSecondCountNewDisease());
				sdsListDto.setNewSecondRepeatRate_Hospital(rate(secondCountNewDiseaseTotal, visitorCountNewDiseaseTotal));
				//再患２回目リピート率（院）
				secondCountRepeatedAgainTotal = add(secondCountRepeatedAgainTotal, sdsListDto.getSecondCountRepeatedAgain());
				sdsListDto.setSecondCountRepeatedAgainRate_Hospital(rate(secondCountRepeatedAgainTotal, visitorCountRepeatedAgainTotal));

				//男性比率(院)
				sdsListDto.setDailyVisitorCountMale_rate(rate(sdsListDto.getDailyVisitorCountMale(),  sdsListDto.getSalesDailyVisitorCountUnique()));
				//女性比率(院)
				sdsListDto.setDailyVisitorCountFemale_rate(rate(sdsListDto.getDailyVisitorCountFemale(), sdsListDto.getSalesDailyVisitorCountUnique()));
				//担当別 男女比率
				List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondMaleAndFemaleItems = salesStaffDailySummarySecondMaleAndFemaleMap.get(sdsListDto.getOpenDateSt());
				if (salesStaffDailySummarySecondMaleAndFemaleItems == null) salesStaffDailySummarySecondMaleAndFemaleItems = new ArrayList<SalesStaffDailySummarySecondDto>();
				sdsListDto.setSalesStaffDailySummarySecondMaleItems(salesStaffDailySummarySecondMaleAndFemaleItems);
				sdsListDto.setSalesStaffDailySummarySecondFemaleItems(salesStaffDailySummarySecondMaleAndFemaleItems);

				//担当別 業務商品
				List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoListItems = salesGoodsWorkDailySummaryMap.get(sdsListDto.getOpenDateSt());
				if (salesGoodsWorkDailySummaryDtoListItems == null) salesGoodsWorkDailySummaryDtoListItems = new ArrayList<SalesGoodsWorkDailySummaryDto>();
				sdsListDto.setSalesGoodsWorkDailySummaryDtoListItems(salesGoodsWorkDailySummaryDtoListItems);

				//担当別 治療時間
				List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondItems = salesStaffDailySummarySecondListMap.get(sdsListDto.getOpenDateSt());
				if (salesStaffDailySummarySecondItems == null) salesStaffDailySummarySecondItems = new ArrayList<SalesStaffDailySummarySecondDto>();
				sdsListDto.setSalesStaffDailySummarySecondItems(salesStaffDailySummarySecondItems);

				salesDataSummaryList.add(sdsListDto);

			}
		}
		return salesDataSummaryList;
	}

	/**
	 * 累積稼働日数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 累積稼働日数
	 * @throws ParseException
	 */
	public Map<String, BigDecimal> getOperatingDateAccumulation(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		List<SalesDataSummaryDto> openDateList = this.salesDataSummaryDao.selectOperatingDayAccumulation(companyCd, officeCd, startDate, endDate);
		Map<String, BigDecimal> result = new HashMap<String, BigDecimal>();
		BigDecimal dayCount = BigDecimal.ZERO;
		for (SalesDataSummaryDto row : openDateList) {
			String openDate = row.getOpenDate();
			BigDecimal operatingDay = row.getOperatingDay();
			if (operatingDay == null) operatingDay = BigDecimal.ZERO;
			dayCount = dayCount.add(operatingDay);
			dayCount = dayCount.setScale(1, BigDecimal.ROUND_HALF_UP);
			result.put(openDate, dayCount);
		}
		return result;
	}

	/**
	 * 稼働日数 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 期間開始日付
	 * @param 期間終了日付
	 * @return 稼働日数
	 */
	public BigDecimal getOperatingDate(Integer companyCd, Integer officeCd, String openDate, String endDate) {

		return this.salesDataSummaryDao.selectOperatingRate(companyCd, officeCd, openDate, endDate);
	}

	/**
	 * 保険来院経路 日別来店動機 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Map<String, List<RaitenDoukiDailySummaryDto>> getVisitCountNewDiseaseList(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return listToMapForRaitenDouki(this.raitenDoukiDailySummaryDao.selectVisitorCountList(companyCd, officeCd, startDate, endDate, true, false));
	}

	/**
	 * 保険来院経路 日別来店動機合計 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getVisitCountNewDiseaseTotal(List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseList) {

		Long visitCountCaliOtherTotal = 0L;
		for(RaitenDoukiDailySummaryDto raitenDoukiDailySummaryDto : visitCountNewDiseaseList){
			 Long visitCountCaliOther = raitenDoukiDailySummaryDto.getVisitCountCaliOther();
			 visitCountCaliOtherTotal = add(visitCountCaliOtherTotal, visitCountCaliOther);
		}
		return visitCountCaliOtherTotal;
	}

	/**
	 * 自賠責来院経路 日別来店動機 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Map<String, List<RaitenDoukiDailySummaryDto>> getVisitCountCaliOnewDiseaseList(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		return listToMapForRaitenDouki(this.raitenDoukiDailySummaryDao.selectVisitorCountList(companyCd, officeCd, startDate, endDate, false, true));
	}

	/**
	 * 自賠責来院経路 日別来店動機合計 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getVisitCountCaliOnewDiseaseTotal(List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseList) {

		Long visitCountCaliTotal = 0L;
		for(RaitenDoukiDailySummaryDto raitenDoukiDailySummaryDto : visitCountCaliOnewDiseaseList){
			 Long visitCountCali = raitenDoukiDailySummaryDto.getVisitCountCali();
			 visitCountCaliTotal = add(visitCountCaliTotal, visitCountCali);
		}
		return visitCountCaliTotal;
	}

	/**
	 * 回数券目標 一日達成率 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private BigDecimal getAchievementRateCourseTickets(SalesDataSummaryDto salesDataSummaryDto) {

		if( salesDataSummaryDto.getSalesAmountNewDiseaseCourseTicketsCash()   == null) salesDataSummaryDto.setSalesAmountNewDiseaseCourseTicketsCash(0L);
		if( salesDataSummaryDto.getSalesAmountCourseTicketsCash()             == null) salesDataSummaryDto.setSalesAmountCourseTicketsCash(0L);
		if( salesDataSummaryDto.getSalesAmountNewDiseaseCourseTicketsCredit() == null) salesDataSummaryDto.setSalesAmountNewDiseaseCourseTicketsCredit(0L);
		if( salesDataSummaryDto.getSalesAmountCourseTicketsCredit()           == null) salesDataSummaryDto.setSalesAmountCourseTicketsCredit(0L);

		Long SalesAmout = salesDataSummaryDto.getSalesAmountNewDiseaseCourseTicketsCash()   + salesDataSummaryDto.getSalesAmountCourseTicketsCash()
					    + salesDataSummaryDto.getSalesAmountNewDiseaseCourseTicketsCredit() + salesDataSummaryDto.getSalesAmountCourseTicketsCredit();

		return rate(SalesAmout, salesDataSummaryDto.getObjectsProceedsCourseTickets());
	}


	/**
	 * 実費合計 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getTotalActualExpensesCash(SalesDataSummaryDto salesDataSummaryDto) {

		Long totalActualExpensesCash = 0L;
		if( salesDataSummaryDto.getSalesAmountCash()            == null) salesDataSummaryDto.setSalesAmountCash(0L);
		if( salesDataSummaryDto.getMassageCash()                == null) salesDataSummaryDto.setMassageCash(0L);
		if( salesDataSummaryDto.getMpfCash()                    == null) salesDataSummaryDto.setMpfCash(0L);
		if( salesDataSummaryDto.getAcupunctureMoxibustionCash() == null) salesDataSummaryDto.setAcupunctureMoxibustionCash(0L);
		if( salesDataSummaryDto.getCircularSkinAcupuncture()    == null) salesDataSummaryDto.setCircularSkinAcupuncture(0L);
		if( salesDataSummaryDto.getPostpartumCorrectionCash()   == null) salesDataSummaryDto.setPostpartumCorrectionCash(0L);
		if( salesDataSummaryDto.getMaternitySales()             == null) salesDataSummaryDto.setMaternitySales(0L);
		if( salesDataSummaryDto.getOsgutSalesCash()             == null) salesDataSummaryDto.setOsgutSalesCash(0L);
		if( salesDataSummaryDto.getRakuTrainSales()             == null) salesDataSummaryDto.setRakuTrainSales(0L);

		totalActualExpensesCash = salesDataSummaryDto.getSalesAmountCash()            + salesDataSummaryDto.getMassageCash()             + salesDataSummaryDto.getMpfCash()
								+ salesDataSummaryDto.getAcupunctureMoxibustionCash() + salesDataSummaryDto.getCircularSkinAcupuncture() + salesDataSummaryDto.getPostpartumCorrectionCash()
								+ salesDataSummaryDto.getMaternitySales()             + salesDataSummaryDto.getOsgutSalesCash()          + salesDataSummaryDto.getRakuTrainSales();

		return totalActualExpensesCash;
	}

	/**
	 * 物販 取得
	 * @param SalesDataSummaryDto
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getStoreSales(SalesDataSummaryDto salesDataSummaryDto) {

		Long storeSales = 0L;
		if( salesDataSummaryDto.getAtiboHighSocksSales()  == null) salesDataSummaryDto.setAtiboHighSocksSales(0L);
		if( salesDataSummaryDto.getAtiboHighSocksCredit() == null) salesDataSummaryDto.setAtiboHighSocksCredit(0L);
		if( salesDataSummaryDto.getDrainageSpatsSales()   == null) salesDataSummaryDto.setDrainageSpatsSales(0L);
		if( salesDataSummaryDto.getPumpSales()            == null) salesDataSummaryDto.setPumpSales(0L);
		if( salesDataSummaryDto.getOtherNotThreeSales()   == null) salesDataSummaryDto.setOtherNotThreeSales(0L);
		if( salesDataSummaryDto.getOtherGrantSales()      == null) salesDataSummaryDto.setOtherGrantSales(0L);
		if( salesDataSummaryDto.getPillowSales()          == null) salesDataSummaryDto.setPillowSales(0L);

		storeSales = salesDataSummaryDto.getAtiboHighSocksSales() + salesDataSummaryDto.getDrainageSpatsSales() + salesDataSummaryDto.getPumpSales()
				   + salesDataSummaryDto.getOtherNotThreeSales()  + salesDataSummaryDto.getOtherGrantSales()    + salesDataSummaryDto.getPillowSales();

		return storeSales;
	}

	/**
	 * 日別担当別 院内回数券ＭＡＸ購入率 取得
	 * @param task
	 * @param haUserId
	 * @return
	 */
	private Map<String, List<SalesStaffDailySummarySecondDto>> getVisitorCountNewDiseaseCourseTicketsMax(Integer companyCd, Integer officeCd, TreeSet<String> openDateSet) {
		Map<String, List<SalesStaffDailySummarySecondDto>> result = new HashMap<String, List<SalesStaffDailySummarySecondDto>>();
		List<SalesStaffDailySummarySecondDto> salesStaffList = this.getSalesStaffNameList(companyCd, officeCd);

		// 特定期間内で全担当者の集計値を初期化する
		Map<String, Map<String, SalesStaffDailySummarySecondDto>> tmp = new LinkedHashMap<String, Map<String, SalesStaffDailySummarySecondDto>>();
		for (String openDate : openDateSet) {
			Map<String, SalesStaffDailySummarySecondDto> staffMap = new LinkedHashMap<String, SalesStaffDailySummarySecondDto>();
			for (SalesStaffDailySummarySecondDto staff : salesStaffList) {
				SalesStaffDailySummarySecondDto salesStaffNewDto = new SalesStaffDailySummarySecondDto();
				salesStaffNewDto.setCompanyCd(companyCd);
				salesStaffNewDto.setOfficeCd(officeCd);
				salesStaffNewDto.setOpenDate(openDate);
				salesStaffNewDto.setHaUserId(staff.getHaUserId());
				salesStaffNewDto.setVisitorCountNewDisease(0L);
				salesStaffNewDto.setVisitorCountNewDiseaseCourseTicketsMax(0L);
				salesStaffNewDto.setVisitorCountNewDiseaseCourseTicketsMaxRate_Tantou(BigDecimal.ZERO);
				staffMap.put(staff.getHaUserId(), salesStaffNewDto);
			}
			tmp.put(openDate, staffMap);
		}

		// 実績値をマージ
		List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondList = this.salesStaffDailySummarySecondDao.selectVisitorCountNewDiseaseCourseTicketsMax(companyCd, officeCd, openDateSet.first(), openDateSet.last());
		for(SalesStaffDailySummarySecondDto dailySummary : salesStaffDailySummarySecondList) {
			String openDate = dailySummary.getOpenDate();
			String haUserId = dailySummary.getHaUserId();
			SalesStaffDailySummarySecondDto summary = tmp.get(openDate).get(haUserId);
			if (summary == null) continue;

			summary.setVisitorCountNewDisease(dailySummary.getVisitorCountNewDisease());
			summary.setVisitorCountNewDiseaseCourseTicketsMax(dailySummary.getVisitorCountNewDiseaseCourseTicketsMax());
			summary.setVisitorCountNewDiseaseCourseTicketsMaxRate_Tantou(rate(summary.getVisitorCountNewDiseaseCourseTicketsMax(), summary.getVisitorCountNewDisease()));
		}

		for (Map.Entry<String, Map<String, SalesStaffDailySummarySecondDto>> entry : tmp.entrySet()) result.put(entry.getKey(), new ArrayList<SalesStaffDailySummarySecondDto>(entry.getValue().values()));

		return result;
	}

	/**
	 * 日別担当別 リピート率（院） 取得
	 * @param task
	 * @param haUserId
	 * @return
	 */
	private Map<String, List<SalesStaffDailySummarySecondDto>> getSalesStaffDailySummarySecondCount(Integer companyCd, Integer officeCd, TreeSet<String> openDateSet) {
		Map<String, List<SalesStaffDailySummarySecondDto>> result = new HashMap<String, List<SalesStaffDailySummarySecondDto>>();
		List<SalesStaffDailySummarySecondDto> salesStaffList = this.getSalesStaffNameList(companyCd, officeCd);

		// 特定期間内で全担当者の集計値を初期化する
		Map<String, Map<String, SalesStaffDailySummarySecondDto>> tmp = new LinkedHashMap<String, Map<String, SalesStaffDailySummarySecondDto>>();
		for (String openDate : openDateSet) {
			Map<String, SalesStaffDailySummarySecondDto> staffMap = new LinkedHashMap<String, SalesStaffDailySummarySecondDto>();
			for (SalesStaffDailySummarySecondDto staff : salesStaffList) {
				SalesStaffDailySummarySecondDto salesStaffNewDto = new SalesStaffDailySummarySecondDto();
				salesStaffNewDto.setCompanyCd(companyCd);
				salesStaffNewDto.setOfficeCd(officeCd);
				salesStaffNewDto.setOpenDate(openDate);
				salesStaffNewDto.setHaUserId(staff.getHaUserId());
				salesStaffNewDto.setSecondCountNewDisease(0L);
				salesStaffNewDto.setVisitorCountNewDisease(0L);
				salesStaffNewDto.setSecondCountRepeatedAgain(0L);
				salesStaffNewDto.setVisitorCountRepeatedAgain(0L);
				salesStaffNewDto.setNewSecondRepeatRate_Tantou(BigDecimal.ZERO);
				salesStaffNewDto.setNewSecondRepeatRate_staff(BigDecimal.ZERO);
				salesStaffNewDto.setSecondRepeatRate_Tantou(BigDecimal.ZERO);
				salesStaffNewDto.setSecondRepeatRate_staff(BigDecimal.ZERO);
				staffMap.put(staff.getHaUserId(), salesStaffNewDto);
			}
			tmp.put(openDate, staffMap);
		}

		List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondList = this.salesStaffDailySummarySecondDao.selectSalesStaffDailySummarySecondCount(companyCd, officeCd, openDateSet.first(), openDateSet.last());
		for(SalesStaffDailySummarySecondDto dailySummary : salesStaffDailySummarySecondList) {
			String openDate = dailySummary.getOpenDate();
			String haUserId = dailySummary.getHaUserId();
			SalesStaffDailySummarySecondDto summary = tmp.get(openDate).get(haUserId);
			if (summary == null) continue;

			// 実績値をマージ
			summary.setVisitorCountNewDisease(dailySummary.getVisitorCountNewDisease());
			summary.setVisitorCountRepeatedAgain(dailySummary.getVisitorCountRepeatedAgain());
			summary.setSecondCountNewDisease(dailySummary.getSecondCountNewDisease());
			summary.setSecondCountRepeatedAgain(dailySummary.getSecondCountRepeatedAgain());
		}


		// 担当者ごとに来店人数・リピート人数を合計するMap
		Map<String, Long> visitorCountNewDiseaseTotalMap    = new HashMap<String, Long>();
		Map<String, Long> visitorCountRepeatedAgainTotalMap = new HashMap<String, Long>();
		Map<String, Long> secondCountNewDiseaseTotalMap     = new HashMap<String, Long>();
		Map<String, Long> secondCountRepeatedAgainTotalMap  = new HashMap<String, Long>();

		for (Map<String, SalesStaffDailySummarySecondDto> dailyStaffSummary : tmp.values()) {
			for (SalesStaffDailySummarySecondDto staffSummary : dailyStaffSummary.values()) {
				String haUserId = staffSummary.getHaUserId();

				// 担当者ごとの来店人数・リピート人数を取得
				Long visitorCountNewDisease = staffSummary.getVisitorCountNewDisease();
				Long visitorCountRepeatedAgain = staffSummary.getVisitorCountRepeatedAgain();
				Long secondCountNewDisease = staffSummary.getSecondCountNewDisease();
				Long secondCountRepeatedAgain = staffSummary.getSecondCountRepeatedAgain();

				// 担当者ごとの来店人数・リピート人数を合算
				Long visitorCountNewDiseaseTotal    = add(visitorCountNewDiseaseTotalMap.get(haUserId)   , visitorCountNewDisease);
				Long visitorCountRepeatedAgainTotal = add(visitorCountRepeatedAgainTotalMap.get(haUserId), visitorCountRepeatedAgain);
				Long secondCountNewDiseaseTotal     = add(secondCountNewDiseaseTotalMap.get(haUserId)    , secondCountNewDisease);
				Long secondCountRepeatedAgainTotal  = add(secondCountRepeatedAgainTotalMap.get(haUserId) , secondCountRepeatedAgain);

				// リピート率を計算する
				staffSummary.setNewSecondRepeatRate_staff(BigDecimal.valueOf(staffSummary.getSecondCountNewDisease()));
				staffSummary.setNewSecondRepeatRate_Tantou(rate(secondCountNewDiseaseTotal, visitorCountNewDiseaseTotal));
				staffSummary.setSecondRepeatRate_staff(BigDecimal.valueOf(staffSummary.getSecondCountRepeatedAgain()));
				staffSummary.setSecondRepeatRate_Tantou(rate(secondCountRepeatedAgainTotal, visitorCountRepeatedAgainTotal));

				// 担当者ごとの来店人数・リピート人数の合計を保存
				visitorCountNewDiseaseTotalMap.put(haUserId, visitorCountNewDiseaseTotal);
				visitorCountRepeatedAgainTotalMap.put(haUserId, visitorCountRepeatedAgainTotal);
				secondCountNewDiseaseTotalMap.put(haUserId, secondCountNewDiseaseTotal);
				secondCountRepeatedAgainTotalMap.put(haUserId, secondCountRepeatedAgainTotal);
			}
		}

		for (Map.Entry<String, Map<String, SalesStaffDailySummarySecondDto>> entry : tmp.entrySet()) result.put(entry.getKey(), new ArrayList<SalesStaffDailySummarySecondDto>(entry.getValue().values()));

		return result;
	}

	/**
	 * 日別担当別 男女比率 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Map<String, List<SalesStaffDailySummarySecondDto>> getSalesStaffDailySummarySecondMaleAndFemale(Integer companyCd, Integer officeCd, TreeSet<String> openDateSet) {
		Map<String, List<SalesStaffDailySummarySecondDto>> result = new HashMap<String, List<SalesStaffDailySummarySecondDto>>();
		List<SalesStaffDailySummarySecondDto> salesStaffList = this.getSalesStaffNameList(companyCd, officeCd);

		// 特定期間内で全担当者の集計値を初期化する
		Map<String, Map<String, SalesStaffDailySummarySecondDto>> tmp = new LinkedHashMap<String, Map<String, SalesStaffDailySummarySecondDto>>();
		for (String openDate : openDateSet) {
			Map<String, SalesStaffDailySummarySecondDto> staffMap = new LinkedHashMap<String, SalesStaffDailySummarySecondDto>();
			for (SalesStaffDailySummarySecondDto staff : salesStaffList) {
				SalesStaffDailySummarySecondDto salesStaffNewDto = new SalesStaffDailySummarySecondDto();
				salesStaffNewDto.setCompanyCd(companyCd);
				salesStaffNewDto.setOfficeCd(officeCd);
				salesStaffNewDto.setOpenDate(openDate);
				salesStaffNewDto.setHaUserId(staff.getHaUserId());
				salesStaffNewDto.setVisitorCountUnique(0L);
				salesStaffNewDto.setVisitorCountMale(0L);
				salesStaffNewDto.setVisitorCountMaleRate(BigDecimal.ZERO);
				salesStaffNewDto.setVisitorCountMale_staff(BigDecimal.ZERO);
				salesStaffNewDto.setVisitorCountFemale(0L);
				salesStaffNewDto.setVisitorCountFemaleRate(BigDecimal.ZERO);
				salesStaffNewDto.setVisitorCountFemale_staff(BigDecimal.ZERO);
				staffMap.put(staff.getHaUserId(), salesStaffNewDto);
			}
			tmp.put(openDate, staffMap);
		}

		List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondList = this.salesStaffDailySummarySecondDao.selectSalesStaffDailySummarySecond(companyCd, officeCd, openDateSet.first(), openDateSet.last());
		for(SalesStaffDailySummarySecondDto dailySummary : salesStaffDailySummarySecondList) {
			String openDate = dailySummary.getOpenDate();
			String haUserId = dailySummary.getHaUserId();
			SalesStaffDailySummarySecondDto summary = tmp.get(openDate).get(haUserId);
			if (summary == null) continue;

			summary.setVisitorCountUnique(dailySummary.getVisitorCountUnique());
			summary.setVisitorCountMale(dailySummary.getVisitorCountMale());
			summary.setVisitorCountFemale(dailySummary.getVisitorCountFemale());

			// 実績値をマージ
			summary.setVisitorCountMaleRate(rate(summary.getVisitorCountMale(), summary.getVisitorCountUnique()));
			summary.setVisitorCountMale_staff(BigDecimal.valueOf(summary.getVisitorCountMale()));
			summary.setVisitorCountFemaleRate(rate(summary.getVisitorCountFemale(), summary.getVisitorCountUnique()));
			summary.setVisitorCountFemale_staff(BigDecimal.valueOf(summary.getVisitorCountFemale()));
		}

		for (Map.Entry<String, Map<String, SalesStaffDailySummarySecondDto>> entry : tmp.entrySet()) result.put(entry.getKey(), new ArrayList<SalesStaffDailySummarySecondDto>(entry.getValue().values()));

		return result;
	}

	/**
	 * 日別業務商品リスト集計 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Map<String, List<SalesGoodsWorkDailySummaryDto>> getSalesGoodsWorkDailySummaryDtoList(Integer companyCd, Integer officeCd, TreeSet<String> openDateSet) {
		Map<String, List<SalesGoodsWorkDailySummaryDto>> result = new HashMap<String, List<SalesGoodsWorkDailySummaryDto>>();

		// 特定期間内で全商品の集計値を初期化する
		List<SalesGoodsWorkDailySummaryDto> goodsList = this.getGoodsWorkNameList(companyCd, officeCd, openDateSet.first(), openDateSet.last());
		Map<String, Map<String, SalesGoodsWorkDailySummaryDto>> tmp = new LinkedHashMap<String, Map<String, SalesGoodsWorkDailySummaryDto>>();
		for (String openDate : openDateSet) {
			Map<String, SalesGoodsWorkDailySummaryDto> goodsMap = new LinkedHashMap<String, SalesGoodsWorkDailySummaryDto>();
			for (SalesGoodsWorkDailySummaryDto goods : goodsList) {
				SalesGoodsWorkDailySummaryDto goodsWorkNewDto = new SalesGoodsWorkDailySummaryDto();
				goodsWorkNewDto.setCompanyCd(goods.getCompanyCd());
				goodsWorkNewDto.setOfficeCd(goods.getOfficeCd());
				goodsWorkNewDto.setGoodsWorkId(goods.getGoodsWorkId());
				goodsWorkNewDto.setOpenDate(openDate);
				goodsWorkNewDto.setGoodsWorkName(goods.getGoodsWorkName());
				goodsWorkNewDto.setGoodsGroupWork(goods.getGoodsGroupWork());
				goodsWorkNewDto.setGoodsGroupWorkName(goods.getGoodsGroupWorkName());
				goodsWorkNewDto.setUsageCountDspOrder(goods.getUsageCountDspOrder());
				goodsWorkNewDto.setGoodsOutCnt(0);
				goodsWorkNewDto.setHeadCount(0);
				goodsWorkNewDto.setHeadCountFlag(goods.isHeadCountFlag());
				goodsMap.put(goods.getGoodsWorkId(), goodsWorkNewDto);
			}
			tmp.put(openDate, goodsMap);
		}

		// 実績値をマージ
		List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryList = this.salesGoodsWorkDailySummaryDao.selectGoodsWorkDailySummaryList(companyCd, officeCd, openDateSet.first(), openDateSet.last());
		for (SalesGoodsWorkDailySummaryDto dailySummary : salesGoodsWorkDailySummaryList) {
			String openDate = dailySummary.getOpenDate();
			String goodsId  = dailySummary.getGoodsWorkId();
			SalesGoodsWorkDailySummaryDto summary = tmp.get(openDate).get(goodsId);

			summary.setGoodsOutCnt(dailySummary.getGoodsOutCnt());
			summary.setHeadCount(dailySummary.getHeadCount());
		}

		for (Map.Entry<String, Map<String, SalesGoodsWorkDailySummaryDto>> entry : tmp.entrySet()) result.put(entry.getKey(), new ArrayList<SalesGoodsWorkDailySummaryDto>(entry.getValue().values()));

		return result;
	}

	/**
	 * 日別担当別 治療時間 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Map<String, List<SalesStaffDailySummarySecondDto>> getSalesStaffDailySummarySecondList(Integer companyCd, Integer officeCd, TreeSet<String> openDateSet) {
		Map<String, List<SalesStaffDailySummarySecondDto>> result = new HashMap<String, List<SalesStaffDailySummarySecondDto>>();
		List<SalesStaffDailySummarySecondDto> salesStaffList = this.getSalesStaffNameList(companyCd, officeCd);

		// 特定期間内で全担当者の集計値を初期化する
		Map<String, Map<String, SalesStaffDailySummarySecondDto>> tmp = new LinkedHashMap<String, Map<String, SalesStaffDailySummarySecondDto>>();
		for (String openDate : openDateSet) {
			Map<String, SalesStaffDailySummarySecondDto> staffMap = new LinkedHashMap<String, SalesStaffDailySummarySecondDto>();
			for (SalesStaffDailySummarySecondDto staff : salesStaffList) {
				SalesStaffDailySummarySecondDto salesStaffNewDto = new SalesStaffDailySummarySecondDto();
				salesStaffNewDto.setCompanyCd(companyCd);
				salesStaffNewDto.setOfficeCd(officeCd);
				salesStaffNewDto.setOpenDate(openDate);
				salesStaffNewDto.setHaUserId(staff.getHaUserId());
				salesStaffNewDto.setTreatmentTime(0L);
				staffMap.put(staff.getHaUserId(), salesStaffNewDto);
			}
			tmp.put(openDate, staffMap);
		}

		// 実績値をマージ
		List<SalesStaffDailySummarySecondDto> salesStaffDailySummarySecondList = this.salesStaffDailySummarySecondDao.selectSalesStaffDailySummarySecondList(companyCd, officeCd, openDateSet.first(), openDateSet.last());
		for(SalesStaffDailySummarySecondDto dailySummary : salesStaffDailySummarySecondList) {
			String openDate = dailySummary.getOpenDate();
			String haUserId = dailySummary.getHaUserId();
			SalesStaffDailySummarySecondDto summary = tmp.get(openDate).get(haUserId);
			if (summary == null) continue;

			summary.setTreatmentTime(dailySummary.getTreatmentTime());
		}

		for (Map.Entry<String, Map<String, SalesStaffDailySummarySecondDto>> entry : tmp.entrySet()) result.put(entry.getKey(), new ArrayList<SalesStaffDailySummarySecondDto>(entry.getValue().values()));

		return result;
	}

	/**
	 * 保険来院経路 日別来店動機名前 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	List<RaitenDoukiDailySummaryDto> getVisitCountNewDiseaseNameList(Integer companyCd, Integer officeCd, String date) {

		List<RaitenDoukiDailySummaryDto> visitCountNewDiseaseNameList = new ArrayList<RaitenDoukiDailySummaryDto>();
		visitCountNewDiseaseNameList = this.raitenDoukiDailySummaryDao.selectVisitPathNameList(companyCd, officeCd, true, false);

		return visitCountNewDiseaseNameList;
	}

	/**
	 * 自賠責来院経路 日別来店動機名前 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	List<RaitenDoukiDailySummaryDto> getVisitCountCaliOnewDiseaseNameList(Integer companyCd, Integer officeCd, String date) {

		List<RaitenDoukiDailySummaryDto> visitCountCaliOnewDiseaseNameList = new ArrayList<RaitenDoukiDailySummaryDto>();
		visitCountCaliOnewDiseaseNameList = this.raitenDoukiDailySummaryDao.selectVisitPathNameList(companyCd, officeCd, false, true);

		return visitCountCaliOnewDiseaseNameList;
	}

	/**
	 * 担当名リスト
	 * 何度も利用されるため、その都度ＤＢアクセスをせずにキャッシュ化して使いまわす
	 */
	private final Map<Integer, List<SalesStaffDailySummarySecondDto>> salesStaffNameMap = new HashMap<Integer, List<SalesStaffDailySummarySecondDto>>();
	/**
	 * 担当名リスト 取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	List<SalesStaffDailySummarySecondDto> getSalesStaffNameList(Integer companyCd, Integer officeCd) {
		if (!this.salesStaffNameMap.containsKey(officeCd)) this.salesStaffNameMap.put(officeCd, this.salesStaffDailySummarySecondDao.selectSalesStaff(companyCd, officeCd));
		return this.salesStaffNameMap.get(officeCd);
	}

	/**
	 * 日別業務商品名リスト 取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	List<SalesGoodsWorkDailySummaryDto> getGoodsWorkNameList(Integer companyCd, Integer officeCd, String startDate, String endDate) {

		List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryNameList = new ArrayList<SalesGoodsWorkDailySummaryDto>();

		salesGoodsWorkDailySummaryNameList = this.salesGoodsWorkDailySummaryDao.selectGoodsWorkSummaryNameList(companyCd, officeCd, startDate, endDate);

		return salesGoodsWorkDailySummaryNameList;
	}

	/**
	 * 商品.実費・物販区分リストを取得
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	private Map<String, List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto>> selectSalesCtualExpenseGoodsSaleKbnDailySummary(Integer companyCd, Integer officeCd, String startDate, String endDate) {
		Map<String, List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto>> result = new HashMap<String, List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto>>();
		List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto> summaryList = this.salesCtualExpenseGoodsSaleKbnDailySummaryDao.selectCtualExpenseGoodsSaleKbnList(companyCd, officeCd, startDate, endDate);
		for (SalesCtualExpenseGoodsSaleKbnDailySummaryDto row : summaryList) {
			String openDate = row.getOpenDate();
			if (!result.containsKey(openDate)) result.put(openDate, new ArrayList<SalesCtualExpenseGoodsSaleKbnDailySummaryDto>());
			result.get(openDate).add(row);
		}

		return result;
	}

	/**
	 * 来店動機DTOのリストを日付ごとに分割する
	 * @param list
	 * @return
	 */
	private Map<String, List<RaitenDoukiDailySummaryDto>> listToMapForRaitenDouki(List<RaitenDoukiDailySummaryDto> list) {
		Map<String, List<RaitenDoukiDailySummaryDto>> result = new HashMap<String, List<RaitenDoukiDailySummaryDto>>();
		for (RaitenDoukiDailySummaryDto row : list) {
			String openDate = row.getOpenDate();
			if (!result.containsKey(openDate)) result.put(openDate, new ArrayList<RaitenDoukiDailySummaryDto>());
			result.get(openDate).add(row);
		}
		return result;
	}

	/**
	 * 引数aとbの和を取得する
	 * @param a
	 * @param b
	 * @return
	 */
	private Long add(Long a, Long b) {
		long pa = (a == null) ? 0L : a.longValue();
		long pb = (b == null) ? 0L : b.longValue();
		return pa + pb;
	}

	/**
	 * 引数aとbとcの和を取得する
	 * @param a
	 * @param b
	 * @param c
	 * @return
	 */
	private Long add(Long a, Long b, Long c) {
		Long pc = (c == null) ? 0L : c;
		return add(a, b) + pc;
	}

	/**
	 * 引数bに対するaの割合(%)を取得する
	 * @param a
	 * @param b
	 * @param roundingMode
	 * @return
	 */
	BigDecimal rate(Long a, Long b) {
		if (a == null || b == null || a == 0L || b == 0L) return BigDecimal.ZERO;
		return divide(a * 100, b);
	}

	/**
	 * 引数bに対するaの割合(%)を取得する
	 * @param a
	 * @param b
	 * @param roundingMode
	 * @return
	 */
	BigDecimal rate(BigDecimal a, Long b) {
		if (a == null || b == null || BigDecimal.ZERO.equals(a) || b == 0L) return BigDecimal.ZERO;
		return divide(a.longValue() * 100, b);
	}

	/**
	 * 引数aとbの商を取得する
	 * @param a
	 * @param b
	 * @param roundingMode
	 * @return
	 */
	BigDecimal divide(Long a, Long b) {
		if (a == null || b == null || a == 0L   || b == 0L) return BigDecimal.ZERO;
		BigDecimal ans = new BigDecimal((double) a.doubleValue() / b.doubleValue());
		return ans.setScale(1, BigDecimal.ROUND_HALF_UP);
	}

	/**
	 * 引数aとbの商を取得する
	 * @param a
	 * @param b
	 * @param roundingMode
	 * @return
	 */
	BigDecimal divide(Long a, BigDecimal b) {
		if (a == null || b == null || a == 0L || BigDecimal.ZERO.equals(b)) return BigDecimal.ZERO;
		return divide(a, b.longValue());
	}
}
