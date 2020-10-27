/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.OfficeRaitenDokiDao;
import jp.co.groony.hm.dao.RaitenDoukiMonthlySummaryDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dao.SalesResultsSummaryDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RaitenDoukiMonthlySummaryDto;
import jp.co.groony.hm.dto.SalesResultsSummaryDto;
import jp.co.groony.util.GrDate;

/**
 * 売上管理－専用帳票出力－数値管理シート
 * @author a.satou
 *
 */
public class Hmma021M5Logic extends Hmma021Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 売上目標（月単位）DAO
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;

	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesTenpoFormDao;

	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 営業所情報格納DAOクラス
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesReportTenpoDao;

	/**
	 * 店舗来店動機 Dao
	 */
	public OfficeRaitenDokiDao officeRaitenDokiDao;

	/**
	 * 汎用マスタ Dao
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 数値管理シート 実績帳票 Dao
	 */
	public	SalesResultsSummaryDao salesResultsSummaryDao;

	/**
	 * 月別初回来店動機集計DAO
	 */
	public RaitenDoukiMonthlySummaryDao raitenDoukiMonthlySummaryDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 会計期間NOから期を取得
	 * @author shirokawa
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	public String getAccountingPeriodDsp(final Integer companyCd,final Integer apNo, Timestamp analyzeSta, Timestamp analyzeEnd){
		if(null == companyCd || null == apNo)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,apNo);
		if(null == apDto)return null;
		return apDto.getPeriod() + "期(" + GrDate.dateToStr(analyzeSta,HmConst.FORMAT_YYYYMM) + "～" + GrDate.dateToStr(analyzeEnd,HmConst.FORMAT_YYYYMM) + ")";
	}

	/**
	 * 会計期間NOから期の開始月を取得
	 * @author shirokawa
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	public String getAccountingStartDsp(final Integer companyCd,final Integer apNo){
		if(null == companyCd || null == apNo)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,apNo);
		if(null == apDto)return null;
		return GrDate.dateToStr(apDto.getBeginning(),HmConst.FORMAT_YYYYMMDD);
	}

	/**
	 * 会計期間NOから期の終了月を取得
	 * @author shirokawa
	 * @param companyCd
	 * @param apNo
	 * @return
	 */
	public String getAccountingEndDsp(final Integer companyCd,final Integer apNo){
		if(null == companyCd || null == apNo)return null;
		AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd,apNo);
		if(null == apDto)return null;
		return GrDate.dateToStr(apDto.getEnding(),HmConst.FORMAT_YYYYMMDD);
	}

	/**
	 * 年間の売上リスト取得
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	public List<SalesResultsSummaryDto> getSalesResultsSummaryDtoYear( final Integer companyCd, final Integer officeCd, final Integer selApNo,
			final boolean isZeinuki, Date date, boolean monthSelected, String analyzeSta, String analyzeEnd) throws InterruptedException, ParseException {

		List<SalesResultsSummaryDto> salesResultsSummaryList = new ArrayList<SalesResultsSummaryDto>();

		//年間売上目標差異用
		yearSalesDifference = 0L;
		//累積売上合計用
		cumulativeSalesTotal = 0L;

		if(!monthSelected) {

			//会計期間から月一覧を取得
			List<Date> monthly = this.accountingPeriodDao.selectAccountingPeriodMonthly(companyCd,selApNo);

			// 会計期間を取得
			AccountingPeriodDto apDto = this.accountingPeriodDao.selectById(companyCd, selApNo);
			String periodDate = GrDate.dateToStr(apDto.getEnding(), "yyyyMMdd");

			//月一覧を設定
			for(Date month : monthly){

				String mm = GrDate.dateToStr(month, "yyyyMM").substring(4,6);
				int yyyy = Integer.parseInt(GrDate.dateToStr(month, "yyyyMM").substring(0,4));
				int MM = Integer.parseInt(mm);
				int day = GrDate.getManthEnd(yyyy, MM);

				String eDay = String.valueOf(day);
				String oDate = yyyy + mm + "01";
				String eDate = yyyy + mm + eDay;

				List<SalesResultsSummaryDto> salesResultsSummaryDtoList = salesResultsSummaryDao.selectSalesResultsSummaryList(
						companyCd, officeCd, oDate, eDate, GrDate.dateToStr(month, "yyyyMM"), periodDate);

				for( SalesResultsSummaryDto srsDto : salesResultsSummaryDtoList ) {
					salesResultsSummaryList.add(setSrsDto(srsDto, companyCd, officeCd, oDate, eDate, month));
					break;
				}
			}

		} else {

			List<Date> monthly = this.salesResultsSummaryDao.selectMonthly(companyCd,officeCd, analyzeSta, analyzeEnd);

			//月一覧を設定
			for(Date month : monthly){

				String mm = GrDate.dateToStr(month, "yyyyMM").substring(4,6);
				int yyyy = Integer.parseInt(GrDate.dateToStr(month, "yyyyMM").substring(0,4));
				int MM = Integer.parseInt(mm);
				int day = GrDate.getManthEnd(yyyy, MM);

				String eDay = String.valueOf(day);
				String oDate = yyyy + mm + "01";
				String eDate = yyyy + mm + eDay;

				List<SalesResultsSummaryDto> salesResultsSummaryDtoList = salesResultsSummaryDao.selectSalesResultsSummaryList(
						companyCd, officeCd, oDate, eDate, GrDate.dateToStr(month, "yyyyMM"), analyzeEnd);

				for( SalesResultsSummaryDto srsDto : salesResultsSummaryDtoList ) {
					salesResultsSummaryList.add(setSrsDto(srsDto, companyCd, officeCd, oDate, eDate, month));
					break;
				}
			}
		}
		return salesResultsSummaryList;
	}

	/**
	 * 消費税率の取得
	 *
	 * @param 会社コード
	 * @return 消費税率(5%の場合は5)
	 */
	public Float getConsumptionTaxRate(Integer companyCd, Date date) {

		Timestamp tsDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(date), "HOUR");

		Float ctrRate = consumptionTaxRateDao.selectCtrRateByCompanyCdDate(companyCd, tsDate);

		return ctrRate;

	}

	/**
	 * 全社 総売上 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 総売上金額
	 */
	public Long getAllMonthlySales(Integer companyCd, String openDate, String endDate) {

		List<OfficeDto> officeList = officeDao.selectByCompanyCd(companyCd);

		Long tenpoTotalSales = 0L;
		Long allTotalSales = 0L;

		for(OfficeDto oDto : officeList) {
			tenpoTotalSales = this.salesResultsSummaryDao.selectSalesTotalSummary(companyCd, oDto.getOfficeCd(), openDate, endDate);
			//総売上(売上)
			if(tenpoTotalSales != null) {
				allTotalSales += tenpoTotalSales;
			}
		}
		return allTotalSales;

	}

	/**
	 * 全社 売上目標（月単位）取得(データが存在しない場合はnullを返す)
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 目標日付
	 * @return 目標金額(月単位)
	 */
	public Long getAllObjectsProceeds(Integer companyCd, String openDate, String endDate) {

		Long allTotalSales = 0L;

		// 売上目標(月単位)取得
		allTotalSales = this.salesObjectivesMonthlyDao.selectByAllCompanyObjectsProceeds(companyCd, openDate, endDate);

		return allTotalSales;

	}

	/**
	 * 店舗 総売上 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 総売上金額
	 */
	public Long getTenpoTotalSales(Integer companyCd, Integer officdCd, String openDate, String endDate) {

		Long tenpoTotalSales = 0L;

		//総売上(売上)
		tenpoTotalSales = this.salesResultsSummaryDao.selectSalesTotalSummary(companyCd, officdCd, openDate, endDate);

		if(tenpoTotalSales == null){
			tenpoTotalSales = 0L;
		}
		return tenpoTotalSales;

	}

	/**
	 * 前年 店舗 総売上（指定期間）取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 総売上金額
	 */
	public Long getZennenTotalSalesRange(Integer companyCd, Integer officeCd, Date month) {

		String mm = GrDate.dateToStr(month, "yyyyMM").substring(4,6);
		int yyyy = Integer.parseInt(GrDate.dateToStr(month, "yyyyMM").substring(0,4));
	    int MM = Integer.parseInt(mm);
		int day = GrDate.getManthEnd(yyyy, MM);

		String oDate = yyyy-1 + mm + "01";
		String eDate = yyyy-1 + mm + day;

		Long zennenTotalSales = 0L;

		zennenTotalSales = this.salesResultsSummaryDao.selectSalesTotalSummary(companyCd, officeCd, oDate, eDate);

		if(zennenTotalSales == null){
			zennenTotalSales = 0L;
		}
		return zennenTotalSales;

	}

	/**
	 * 前年対比 店舗 取得
	 *
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 総売上金額
	 */
	public BigDecimal getZennenContrast(Integer companyCd, Integer officeCd, SalesResultsSummaryDto srsListDto) {

		BigDecimal zennenContrast = BigDecimal.ZERO;

		if(srsListDto.getTenpoTotalSales() != 0 && srsListDto.getZennenTenpoTotalSales() != 0) {
			double a = ((double) srsListDto.getTenpoTotalSales() * 100 / srsListDto.getZennenTenpoTotalSales());
			BigDecimal b = new BigDecimal(a);
			zennenContrast = b.setScale(1, BigDecimal.ROUND_HALF_UP);
		} else {
			zennenContrast = BigDecimal.ZERO;
		}

		return zennenContrast;
	}

	/**
	 * 全社売上 1人あたり生産性取得
	 *
	 * @param 会社コード
	 * @return 1人あたり生産性
	 */
	public Long getAllFecundityStaff(Integer companyCd, Integer officeCd) {

		//1人あたり生産性
		Long AllFecundity = 0L;
		AllFecundity = this.hansokuUserDao.selectTreatmentAvailable(companyCd, officeCd);

		return AllFecundity;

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

		return this.salesReportTenpoDao.selectOperatingRate(companyCd, officeCd, openDate, endDate);
	}

	/**
	 * 新患数 月別来店動機 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private List<RaitenDoukiMonthlySummaryDto> getVisitCountNewDiseaseList(Integer companyCd, Integer officeCd, String openMonth) throws InterruptedException, ParseException{

		String MM = openMonth.substring(4,6);
		String YYYY = openMonth.substring(0,4);
		int yyyy = Integer.parseInt(YYYY);
		int month = Integer.parseInt(MM);
		int day = GrDate.getManthEnd(yyyy, month);
		Date clDate = GrDate.changeDate(yyyy, month, day);
		Date opDate = GrDate.changeDate(yyyy, month, 1);
		String openDate = GrDate.dateToStr(opDate, "yyyyMMdd");
		String endDate = GrDate.dateToStr(clDate, "yyyyMMdd");

		List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseList = new ArrayList<RaitenDoukiMonthlySummaryDto>();
		visitCountNewDiseaseList = this.raitenDoukiMonthlySummaryDao.selectVisitCountNewDiseaseList(companyCd, officeCd, HmConst.HCD_RAITEN_CD, openMonth, openDate, endDate);

		return visitCountNewDiseaseList;
	}

	/**
	 * 自賠責新規 月別来店動機 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private List<RaitenDoukiMonthlySummaryDto> getVisitCountCaliOnewDiseaseList(Integer companyCd, Integer officeCd, String openMonth) throws InterruptedException, ParseException{

		String MM = openMonth.substring(4,6);
		String YYYY = openMonth.substring(0,4);
		int yyyy = Integer.parseInt(YYYY);
		int month = Integer.parseInt(MM);
		int day = GrDate.getManthEnd(yyyy, month);
		Date clDate = GrDate.changeDate(yyyy, month, day);
		Date opDate = GrDate.changeDate(yyyy, month, 1);
		String openDate = GrDate.dateToStr(opDate, "yyyyMMdd");
		String endDate = GrDate.dateToStr(clDate, "yyyyMMdd");
		List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseList = new ArrayList<RaitenDoukiMonthlySummaryDto>();
		visitCountCaliOnewDiseaseList = this.raitenDoukiMonthlySummaryDao.selectVisitCountCaliOnewDiseaseList(companyCd, officeCd, HmConst.HCD_RAITEN_CD, openMonth, openDate, endDate);

		return visitCountCaliOnewDiseaseList;
	}

	/**
	 * 店舗売上 自費治療売上合計 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getSelfCareSalesTotal(SalesResultsSummaryDto salesResultsSummaryDto) throws InterruptedException, ParseException{

		Long selfCareSalesTotal = 0L;
		selfCareSalesTotal = salesResultsSummaryDto.getTechSalesAmountFreeCash() + salesResultsSummaryDto.getTechSalesAmountFreeCredit() +
				salesResultsSummaryDto.getStoreSellSalesAmountFreeCash() + salesResultsSummaryDto.getStoreSellSalesAmountFreeCredit();

		return selfCareSalesTotal;
	}

	/**
	 * 店舗売上 累積売上合計 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getCumulativeSalesTotal(Integer companyCd, Integer officeCd, String openDate, String endDate, Long cumulativeSalesTotal) throws InterruptedException, ParseException{

		if(cumulativeSalesTotal == null){
			cumulativeSalesTotal = 0L;
		}
		Long cumulativeSales = this.salesResultsSummaryDao.selectSalesTotalSummary(companyCd, officeCd, openDate, endDate);

		if(cumulativeSales != null){
			cumulativeSalesTotal += cumulativeSales;
		}

		return cumulativeSalesTotal;
	}

	/**
	 * 店舗売上 単月売上目標差異 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getMonthlySalesObjectsProceeds(SalesResultsSummaryDto salesResultsSummaryDto) throws InterruptedException, ParseException{

		Long monthlySalesObjectsProceeds = 0L;
		monthlySalesObjectsProceeds = salesResultsSummaryDto.getTenpoTotalSales() - salesResultsSummaryDto.getTenpoObjectsProceeds();

		return monthlySalesObjectsProceeds;
	}

	/**
	 * 店舗売上 年間売上目標差異 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private Long getYearSalesObjectsProceeds(Long yearSalesDifference, Long monthlySalesObjectsProceeds) throws InterruptedException, ParseException{

		if(monthlySalesObjectsProceeds == null){
			monthlySalesObjectsProceeds = 0L;
		}

		if(yearSalesDifference != null){
			yearSalesDifference += monthlySalesObjectsProceeds;
		}

		return yearSalesDifference;
	}

	/**
	 * 新患数 月別来店動機名前 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	List<RaitenDoukiMonthlySummaryDto> getVisitCountNewDiseaseNameList(Integer companyCd, Integer officeCd, String date) throws InterruptedException, ParseException{

		List<RaitenDoukiMonthlySummaryDto> visitCountNewDiseaseNameList = new ArrayList<RaitenDoukiMonthlySummaryDto>();
		visitCountNewDiseaseNameList = this.raitenDoukiMonthlySummaryDao.selectVisitCountNewDiseaseNameList(companyCd, officeCd, HmConst.HCD_RAITEN_CD, date);

		return visitCountNewDiseaseNameList;
	}

	/**
	 * 自賠責新規 月別来店動機名前 取得
	 * @param task
	 * @param haUserId
	 * @return
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	List<RaitenDoukiMonthlySummaryDto> getVisitCountCaliOnewDiseaseNameList(Integer companyCd, Integer officeCd, String date) throws InterruptedException, ParseException{

		List<RaitenDoukiMonthlySummaryDto> visitCountCaliOnewDiseaseNameList = new ArrayList<RaitenDoukiMonthlySummaryDto>();
		visitCountCaliOnewDiseaseNameList = this.raitenDoukiMonthlySummaryDao.selectVisitCountCaliOnewDiseaseNameList(companyCd, officeCd, HmConst.HCD_RAITEN_CD, date);

		return visitCountCaliOnewDiseaseNameList;
	}

	private Long cumulativeSalesTotal = 0L;
	private Long yearSalesDifference = 0L;
	
	private SalesResultsSummaryDto setSrsDto(SalesResultsSummaryDto srsListDto, Integer companyCd, Integer officeCd, String oDate, String eDate, Date month) throws InterruptedException, ParseException {
		if(srsListDto != null) {
			//------- 全社売上 --------
			//売上目標
			srsListDto.setAllObjectsProceeds(this.getAllObjectsProceeds(companyCd, oDate, eDate));
			//売上
			srsListDto.setAllMonthlySales(this.getAllMonthlySales(companyCd, oDate, eDate));
			//1人あたり生産性
			Long staffCount = this.getAllFecundityStaff(companyCd, officeCd);
			if(staffCount != 0) {
				BigDecimal a = new BigDecimal(srsListDto.getAllMonthlySales());
				BigDecimal b = new BigDecimal(staffCount);
				BigDecimal c = a.divide(b, 0, BigDecimal.ROUND_HALF_UP);
				srsListDto.setAllFecundity(c);
			} else {
				srsListDto.setAllFecundity(BigDecimal.ZERO);
			}

			//------- 店舗 --------
			//店舗 売上
			srsListDto.setTenpoTotalSales(this.getTenpoTotalSales(companyCd, officeCd, oDate, eDate));
			//自費治療売上合計
			srsListDto.setSelfCareSalesTotal(this.getSelfCareSalesTotal(srsListDto));
			//（前年）合計売上高
			srsListDto.setZennenTenpoTotalSales(this.getZennenTotalSalesRange(companyCd, officeCd, month));
			//（前年）対比
			srsListDto.setZennenContrast(this.getZennenContrast(companyCd, officeCd, srsListDto));
			//累積売上合計
			cumulativeSalesTotal = this.getCumulativeSalesTotal(companyCd, officeCd, oDate, eDate, cumulativeSalesTotal);
			srsListDto.setCumulativeSalesTotal(cumulativeSalesTotal);
			//単月売上目標差異
			srsListDto.setMonthlySalesObjectsProceeds(this.getMonthlySalesObjectsProceeds(srsListDto));
			//年間売上目標差異
			yearSalesDifference = this.getYearSalesObjectsProceeds(yearSalesDifference, srsListDto.getMonthlySalesObjectsProceeds());
			srsListDto.setYearSalesDifference(yearSalesDifference);
			//１ヶ月継続来院率
			srsListDto.setOneMonthContinuousVisitRate(srsListDto.getOneMonthContinuousVisitRate().setScale(1, BigDecimal.ROUND_HALF_UP));
			//２ヶ月継続来院率
			srsListDto.setTwoMonthContinuousVisitRate(srsListDto.getTwoMonthContinuousVisitRate().setScale(1, BigDecimal.ROUND_HALF_UP));
			//３ヶ月継続来院率
			srsListDto.setThreeMonthContinuousVisitRate(srsListDto.getThreeMonthContinuousVisitRate().setScale( 1, BigDecimal.ROUND_HALF_UP));

			//------- 客数 --------
			//稼動日数
			srsListDto.setOperatingDate(this.getOperatingDate(companyCd, officeCd, oDate, eDate));
			//全患者様一日平均売上
			if(srsListDto.getTenpoTotalSales() != 0 && srsListDto.getOperatingDate() != BigDecimal.ZERO) {
				BigDecimal a = new BigDecimal(srsListDto.getTenpoTotalSales());
				BigDecimal b = srsListDto.getOperatingDate();
				BigDecimal c = a.divide(b, 0, BigDecimal.ROUND_HALF_UP);
				srsListDto.setAverageSalesAllPatients(c);
			} else {
				srsListDto.setAverageSalesAllPatients(BigDecimal.ZERO);
			}
			//一般一日平均来院者数
			if(srsListDto.getDailyVisitorCountCaliOther() != 0 && srsListDto.getOperatingDate() != BigDecimal.ZERO) {
				BigDecimal a = new BigDecimal(srsListDto.getDailyVisitorCountCaliOther());
				BigDecimal b = srsListDto.getOperatingDate();
				BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
				srsListDto.setAverageSalesDailyVisit(c);
			} else {
				srsListDto.setAverageSalesDailyVisit(BigDecimal.ZERO);
			}
			//一般通院平均回数
			if(srsListDto.getDailyVisitorCountCaliOther() != 0 && srsListDto.getMonthlyVisitorCountCaliOther() != 0) {
				BigDecimal a = new BigDecimal(srsListDto.getDailyVisitorCountCaliOther());
				BigDecimal b = new BigDecimal(srsListDto.getMonthlyVisitorCountCaliOther());
				BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
				srsListDto.setAverageSalesOutVisit(c);
			} else {
				srsListDto.setAverageSalesOutVisit(BigDecimal.ZERO);
			}
			//交通事故一日平均人数
			if(srsListDto.getDailyVisitorCountCali() != 0 && srsListDto.getOperatingDate() != BigDecimal.ZERO) {
				BigDecimal a = new BigDecimal(srsListDto.getDailyVisitorCountCali());
				BigDecimal b = srsListDto.getOperatingDate();
				BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
				srsListDto.setAccidentDailyAverage(c);
			} else {
				srsListDto.setAccidentDailyAverage(BigDecimal.ZERO);
			}
			//窓口単価（円）
			if(srsListDto.getSalesAmountInsurance() != 0 && srsListDto.getVisitorCountInsurance() != 0){
				BigDecimal a = new BigDecimal(srsListDto.getSalesAmountInsurance());		//売上金額[保険]
				BigDecimal b = new BigDecimal(srsListDto.getVisitorCountInsurance());		//来店客数[保険]
				BigDecimal c = a.divide(b, 1, BigDecimal.ROUND_HALF_UP);
				srsListDto.setSalesAmountInsurancePrice(c.longValue());
			} else {
				srsListDto.setSalesAmountInsurancePrice(0L);
			}
			//回数券購入単価
			srsListDto.setUnitPriceCaliOtherNewDiseaseCourseTickets(
					srsListDto.getUnitPriceCaliOtherNewDiseaseCourseTickets().setScale(0, BigDecimal.ROUND_HALF_UP));

			//------- 新患数 --------
			//新患比率
			if(srsListDto.getVisitorCountNewDisease() != 0 && srsListDto.getMonthlyVisitorCountFree() != 0) {
				BigDecimal a = new BigDecimal(srsListDto.getVisitorCountNewDisease());		//新患総人数
				BigDecimal b = new BigDecimal(srsListDto.getMonthlyVisitorCountFree());		//来店客数[保険]
				BigDecimal c = a.multiply(new BigDecimal(100)).divide(b, 1, BigDecimal.ROUND_HALF_UP);
				srsListDto.setVisitorCountNewDiseaseRate(c.floatValue());
			} else {
				srsListDto.setVisitorCountNewDiseaseRate(0);
			}
			//再患者２回目リピート率
			if(srsListDto.getSecondCountRepeatedAgain() != 0 && srsListDto.getVisitorCountRepeatedAgain() != 0) {
				BigDecimal a = new BigDecimal(srsListDto.getSecondCountRepeatedAgain());		//2回目数
				BigDecimal b = new BigDecimal(srsListDto.getVisitorCountRepeatedAgain());		//再診人数
				BigDecimal c = a.multiply(new BigDecimal(100)).divide(b, 1, BigDecimal.ROUND_HALF_UP);
				srsListDto.setSecondCountRepeatedAgainRate(c.floatValue());
			} else {
				srsListDto.setSecondCountRepeatedAgainRate(0);
			}

			//新患数 月別来店動機一覧取得
			srsListDto.setVisitCountNewDiseaseItems(this.getVisitCountNewDiseaseList(companyCd, officeCd, oDate));

			//自賠責新規 月別来店動機一覧取得
			srsListDto.setVisitCountCaliOnewDiseaseItems(this.getVisitCountCaliOnewDiseaseList(companyCd, officeCd, oDate));

		} else {
			srsListDto = new SalesResultsSummaryDto();
			srsListDto.setAllObjectsProceeds(0L);
			srsListDto.setAllMonthlySales(0L);
			srsListDto.setAllFecundity(BigDecimal.ZERO);
			srsListDto.setTenpoObjectsProceeds(0L);
			srsListDto.setSalesAmountInsurance(0L);
			srsListDto.setTechSalesAmountFreeCash(0L);
			srsListDto.setTechSalesAmountFreeCredit(0L);
			srsListDto.setStoreSellSalesAmountFreeCash(0L);
			srsListDto.setStoreSellSalesAmountFreeCredit(0L);
			srsListDto.setSelfCareSalesTotal(0L);
			srsListDto.setTenpoTotalSales(0L);
			srsListDto.setZennenTenpoTotalSales(0L);
			srsListDto.setZennenContrast(BigDecimal.ZERO);
			srsListDto.setCumulativeSalesTotal(0L);
			srsListDto.setMonthlySalesObjectsProceeds(0L);
			srsListDto.setYearSalesDifference(0L);
			srsListDto.setOneMonthContinuousVisitRate(BigDecimal.ZERO);
			srsListDto.setTwoMonthContinuousVisitRate(BigDecimal.ZERO);
			srsListDto.setThreeMonthContinuousVisitRate(BigDecimal.ZERO);
			srsListDto.setDailyVisitorCountCaliOther(0L);
			srsListDto.setDailyVisitorCountCali(0L);
			srsListDto.setOperatingDate(BigDecimal.ZERO);
			srsListDto.setAverageSalesAllPatients(BigDecimal.ZERO);
			srsListDto.setAverageSalesDailyVisit(BigDecimal.ZERO);
			srsListDto.setAverageSalesOutVisit(BigDecimal.ZERO);
			srsListDto.setAccidentDailyAverage(BigDecimal.ZERO);
			srsListDto.setNewDiseaseIntroductionRate(BigDecimal.ZERO);
			srsListDto.setNewDiseaseCourseTicketsRate(BigDecimal.ZERO);
			srsListDto.setSecondRepeatRate(BigDecimal.ZERO);
			srsListDto.setThirdRepeatRate(BigDecimal.ZERO);
			srsListDto.setFourthRepeatRate(BigDecimal.ZERO);
			srsListDto.setFifthRepeatRate(BigDecimal.ZERO);
			srsListDto.setSixthRepeatRate(BigDecimal.ZERO);
			srsListDto.setSeventhRepeatRate(BigDecimal.ZERO);
			srsListDto.setReceivedNumber(0L);
			srsListDto.setSalesAmountInsurancePrice(0L);
			srsListDto.setMonthlyVisitorCountCali(0L);
			srsListDto.setUnitPriceCaliOtherNewDiseaseCourseTickets(BigDecimal.ZERO);
			srsListDto.setVisitorCountNewDiseaseRate(0);
			srsListDto.setVisitorCountNewDisease(0L);
			srsListDto.setVisitorCountRepeatedAgain(0L);
			srsListDto.setSecondCountRepeatedAgainRate(0);
			srsListDto.setSecondCountRepeatedAgain(0L);
			srsListDto.setThirdCountRepeatedAgain(0L);
			srsListDto.setFourthCountRepeatedAgain(0L);
			srsListDto.setFifthCountRepeatedAgain(0L);
			srsListDto.setSixthCountRepeatedAgain(0L);
			srsListDto.setSeventhCountRepeatedAgain(0L);
			srsListDto.setVisitCountNewDisease(0L);
			srsListDto.setVisitorCountCaliNewDisease(0L);
			srsListDto.setVisitCountCaliOnewDisease(0L);
		}
		return srsListDto;
	}
	
}
