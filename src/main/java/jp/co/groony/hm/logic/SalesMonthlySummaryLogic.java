package jp.co.groony.hm.logic;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Status;
import javax.transaction.UserTransaction;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.OfficeRaitenDokiDao;
import jp.co.groony.hm.dao.RaitenDoukiMonthlySummaryDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesMonthlySummaryDao;
import jp.co.groony.hm.dao.SalesMonthlySummaryTaskDao;
import jp.co.groony.hm.dao.SalesReportDiscountDao;
import jp.co.groony.hm.dao.SalesReportMoneyTypesDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dao.SalesReportUsedTicketDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesMonthlySummaryDto;
import jp.co.groony.hm.dto.SalesMonthlySummaryTaskDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 月別 売上集計(パーティショニング)作成ロジック
 * @author a.satou
 */
public class SalesMonthlySummaryLogic {

	//バッチ制御のDAO
	/**
	 * 売上集計バッチ制御DAO
	 */
	public SalesMonthlySummaryTaskDao salesMonthlySummaryTaskDao;

	//集計テーブルのDAO
	/**
	 * 日別売上集計DAO
	 */
	public SalesDailySummaryDao salesDailySummaryDao;

	/**
	 * 月別売上集計DAO
	 */
	public SalesMonthlySummaryDao salesMonthlySummaryDao;

	/**
	 * 月別初回来店動機集計DAO
	 */
	public RaitenDoukiMonthlySummaryDao raitenDoukiMonthlySummaryDao;

	//集計データ取得のDAO
	/**
	 * 店舗ごと帳票出力用Dao
	 */
	public SalesReportTenpoDao salesReportTenpoDao;

	/**
	 * 店舗、担当ごと金種別帳票 Dao
	 */
	public SalesReportMoneyTypesDao salesReportMoneyTypesDao;

	/**
	 * 店舗、担当ごと割引帳票出力用 Dao
	 */
	public SalesReportDiscountDao salesReportDiscountDao;

	/**
	 * 消費税率
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * 店舗、担当ごと利用チケット帳票 Dao
	 */
	public SalesReportUsedTicketDao salesReportUsedTicketDao;

	/**
	 * 販促ユーザーDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 担当ごと帳票出力用Dao
	 */
	public SalesReportTantouDao salesReportTantouDao;

	/**
	 * スタッフ売上Dao
	 */
	public SalesStaffDao salesStaffDao;

	//その他
	/**
	 * 営業所・店舗DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 初回来店営業日DAO
	 */
	public FirstVisitOpenDateDao firstVisitOpenDateDao;

	/**
	 * ユーザートランザクション
	 */
	public UserTransaction userTransaction;

	/**
	 * パラメータマスタ（会社単位） Dao
	 */
	public CParamMastDao cParamMastDao;

	 /**
	 * 店舗来店動機DAO
	 */
	public OfficeRaitenDokiDao officeRaitenDokiDao;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 未処理データが存在するか？ true:存在する false:存在しない
	 *
	 * sales_daily_summary_taskにinsertしてからチェックする
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	public boolean isSalesUnattended(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId) {

		this.insertSalesMonthlySummaryTask(companyCd, officeCd, startDate, endDate, haUserId);
		return this.isExistUnprocessedData(companyCd, officeCd, startDate, endDate);
	}

	/**
	 * 未処理データが存在するか？ true:存在する false:存在しない
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public boolean isExistUnprocessedData(Integer companyCd, Integer officeCd, String openMonth, String openMonth2){
		return this.salesMonthlySummaryTaskDao.selectIsExistUnprocessedDataByCoOfOpenDateRange(companyCd, officeCd, openMonth);
	}

	/**
	 * 売上集計バッチ制御のデータ作成（通常はこっち）
	 *  処理が行われていない場合データを作成し、インサートする。
	 * @param companyCd
	 * @param officeCd
	 * @param startDate	yyyyMMdd
	 * @param endDate	yyyyMMdd
	 * @param haUserId
	 * @return
	 */
	public int insertSalesMonthlySummaryTask(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){
		return this.insertSalesMonthlySummaryTask(companyCd, officeCd, startDate, endDate, haUserId, false);
	}

	/**
	 * 売上集計バッチ制御のデータ作成（リカバリー指定有り）
	 *  処理が行われていない場合データを作成し、インサートする。
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @param recoveryFlag
	 * @return
	 */
	public int insertSalesMonthlySummaryTask(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId, boolean recoveryFlag){

		//対象店舗
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();
		if(companyCd != null && officeCd != null){
			OfficeDto office = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
			if(office != null)officeList.add(office);
		}else if(companyCd != null && officeCd == null){
			officeList.addAll(this.officeDao.selectByCoCd(companyCd));
		}else if(companyCd == null && officeCd == null){
			officeList.addAll(this.officeDao.selectAll());
		}else{
			return 0;
		}

		Date tsStartDate = null;
		Date tsEndDate = null;
		Date tomorrowTimestamp = null;
		try {
			if (startDate != null) {
				tsStartDate = GrDate.strToDate3(startDate.substring(0, 6), "yyyyMM");
			}
			if(tsStartDate == null)tsStartDate = GrDate.strToDate3(GrDate.getSysDateTimeStr("yyyyMM"), "yyyyMM");
			if (endDate != null) {
				tsEndDate = GrDate.strToDate3(endDate.substring(0, 6), "yyyyMM");
			}
			if(tsEndDate == null)tsEndDate = tsStartDate;
			tomorrowTimestamp = GrDate.addMonth(GrDate.strToDate3(GrDate.getSysDateTimeStr("yyyyMM"), "yyyyMM"), 1);
		} catch (ParseException e) {
			// エラー
			throw new SRuntimeException("Eapp0001");
		}

		int cnt = 0;

		//開始日から終了日までの存在しないデータを作成する、但し翌日以降のデータは作らない。
		while(tsStartDate.compareTo(tsEndDate) <= 0 && tsStartDate.compareTo(tomorrowTimestamp) <= 0){

			//対象店舗分作成する
			for(OfficeDto office : officeList){

				//データが存在するか
				boolean existData = this.salesMonthlySummaryTaskDao.selectIsExistDataByCoOfOpenDate(office.getCompanyCd(), office.getOfficeCd(), GrDate.dateToStr(tsStartDate, "yyyyMM"));

				if(recoveryFlag){
					//未処理データが存在するか
					boolean existUnprocessedData = this.salesMonthlySummaryTaskDao.selectIsExistUnprocessedDataByCoOfOpenDate(office.getCompanyCd(), office.getOfficeCd(), GrDate.dateToStr(tsStartDate, "yyyyMM"));
					//未処理データが存在しない場合
					if(!existUnprocessedData){
						//未処理データが存在しない場合は、データ存在しない扱いにする（処理済データが存在してもリカバリーによる再作成のため、存在しないことにする）
						existData = false;
					}
				}

				//データが存在しない場合、未処理データをインサートする
				if(!existData){
					SalesMonthlySummaryTaskDto salesMonthlySummaryTaskDto = new SalesMonthlySummaryTaskDto();

					salesMonthlySummaryTaskDto.setCompanyCd(office.getCompanyCd());
					salesMonthlySummaryTaskDto.setOfficeCd(office.getOfficeCd());
					salesMonthlySummaryTaskDto.setOpenMonth(GrDate.dateToStr(tsStartDate, "yyyyMM"));
					salesMonthlySummaryTaskDto.setProcStat(HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_UNPROCESSED);
					salesMonthlySummaryTaskDto.setRegUser(haUserId);
					salesMonthlySummaryTaskDto.setRegDate(GrDate.getSysTimestamp());
					salesMonthlySummaryTaskDto.setUpdUser(haUserId);
					salesMonthlySummaryTaskDto.setTimeStamp(GrDate.getSysTimestamp());

					cnt += this.salesMonthlySummaryTaskDao.insert(salesMonthlySummaryTaskDto);
				}

			}

			tsStartDate = GrDate.addMonth(tsStartDate, 1);
		}

		return cnt;
	}

	/**
	 * 売上集計(パーティショニング)作成
	 * @param companyCd	null:全会社
	 * @param officeCd	null:全店舗
	 * @param startDate	yyyyMMdd
	 * @param endDate	yyyyMMdd
	 * @param haUserId
	 * @return
	 * @throws ParseException
	 */
	public List<Exception> create(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId) throws ParseException{

		return this.create(companyCd, officeCd, startDate, endDate, haUserId, null);

	}

	/**
	 * 売上集計(パーティショニング)作成
	 * @param companyCd	null:全会社
	 * @param officeCd	null:全店舗
	 * @param startDate	yyyyMMdd
	 * @param endDate	yyyyMMdd
	 * @param haUserId
	 * @param limit
	 * @return
	 * @throws ParseException
	 */
	public List<Exception> create(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId, Integer limit) throws ParseException{

		List<Exception> exceptionList = new ArrayList<Exception>();

		Date mDate= null;
		String mm = null;
		if (startDate != null) {
			mDate= GrDate.strToDate3(startDate, "yyyyMMdd");
			mm = GrDate.dateToStr(mDate, "yyyyMM").substring(0,6);
		}

		boolean transaction = false;
		try{
			if(Status.STATUS_ACTIVE == this.userTransaction.getStatus()){
				this.userTransaction.commit();
				transaction = true;
			}
		}catch(Exception e){
			exceptionList.add(e);
		}

		//未処理データを取得する
		List<SalesMonthlySummaryTaskDto> taskList =
				this.salesMonthlySummaryTaskDao.selectByCoOfOpenDate(
						companyCd, officeCd, mm, mm, HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_UNPROCESSED, limit);

		//会社ごとエクスパンド判断
		Map<Integer, Boolean> isExpandMap = new HashMap<Integer, Boolean>();

		//未処理データの処理を行う
		for(SalesMonthlySummaryTaskDto task : taskList){
			try {

				if (isExpandMap.get(task.getCompanyCd()) == null) {

					String hmmaCustomizeExpand = this.hmCommonLogic.getStrParam(task.getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_EXPAND);
					if (hmmaCustomizeExpand != null && HmConst.PARAM_ON.equals(hmmaCustomizeExpand)) {
						isExpandMap.put(task.getCompanyCd(), true);
					} else {
						isExpandMap.put(task.getCompanyCd(), false);
					}
				}

				//エクスパンドのみ実行
				if(isExpandMap.get(task.getCompanyCd())){

					this.createSummary(task, haUserId);
				}
			} catch (Exception e) {
				exceptionList.add(e);
			}
		}
		isExpandMap.clear();
		isExpandMap = null;

		if(transaction){
			try{
				this.userTransaction.begin();
			}catch(Exception e){
				exceptionList.add(e);
			}
		}

		return exceptionList;

	}

	/**
	 * 売上集計バッチ制御テーブルのデータ1件分のデータ作成
	 * @param task
	 * @param haUserId
	 * @throws Exception
	 */
	private void createSummary(SalesMonthlySummaryTaskDto task, String haUserId) throws Exception{

		try{

			this.userTransaction.begin();

			//処理ステータスを処理中に変更
			task.setProcStat(HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_PROCESSING);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.salesMonthlySummaryTaskDao.update(task);

			this.userTransaction.commit();
			Thread.sleep(100);

			//更新日時が変わったので再取得
			task = this.salesMonthlySummaryTaskDao.selectById(task.getCompanyCd(), task.getOfficeCd(), task.getProcNo());

			this.userTransaction.begin();

			//ここで集計テーブル作る
			this.createSalesMonthlySummary(task, haUserId);
			this.createRaitenDoukiMonthlySummary(task, haUserId);

			Thread.sleep(100);

			task.setProcStat(HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_PROCESSED);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.salesMonthlySummaryTaskDao.update(task);

			this.userTransaction.commit();
			Thread.sleep(100);

		}catch(Exception e){

			this.userTransaction.rollback();
			this.userTransaction.begin();

			task.setProcStat(HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_ERROR);
			String msg = e.getMessage();
			if(!GrStr.isBlank(msg) && msg.length() > 200)msg = msg.substring(0, 200);
			task.setProcResultMsg(msg);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.salesMonthlySummaryTaskDao.update(task);

			this.userTransaction.commit();
			Thread.sleep(100);

			throw e;

		}

	}

	/**
	 * 帳票からの売上集計を実行しない true
	 * @param companyCd
	 * @return
	 */
	public boolean isNoExecuteWebSalesMonthlySummary(Integer companyCd) {

		CParamMastDto cParamMastDto = cParamMastDao.selectById(companyCd, "no.execute.web.sales.daily.summary");

		if (cParamMastDto != null && "on".equals(cParamMastDto.getParamValue())) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 月別売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createSalesMonthlySummary(SalesMonthlySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		SalesMonthlySummaryDto salesMonthlySummaryDto = new SalesMonthlySummaryDto();

		Date tsOpenMonth = GrDate.strToDate3(task.getOpenMonth(), "yyyyMM");

		//会社コード
		salesMonthlySummaryDto.setCompanyCd(task.getCompanyCd());
		//店舗コード
		salesMonthlySummaryDto.setOfficeCd(task.getOfficeCd());
		//営業月
		salesMonthlySummaryDto.setOpenMonth(GrDate.dateToStr(tsOpenMonth, "yyyyMM"));

		//---- 1ヶ月前 -----
		String mm = GrDate.dateToStr(tsOpenMonth, "yyyyMM").substring(4,6);
		int yyyy = Integer.parseInt(GrDate.dateToStr(tsOpenMonth, "yyyyMM").substring(0,4));
		int oneMonthAgo = Integer.parseInt(mm);
		int oneDayAgo = GrDate.getManthEnd(yyyy, oneMonthAgo-1);
		Date oneDateAgo = GrDate.changeDate(yyyy, oneMonthAgo-1, oneDayAgo);
		Date oneTsOpenDate = GrDate.changeDate(yyyy, oneMonthAgo-1, 1);

		//1ヶ月前来客数
		salesMonthlySummaryDto.setOneMonthAgoVisitCount(this.salesReportTenpoDao.selectVisitorCountMonthAgo(
				task.getCompanyCd(), task.getOfficeCd(), oneTsOpenDate, oneDateAgo));


		//---- 2ヶ月前 -----
		int twoMonthAgo = Integer.parseInt(mm);
		int twoDayAgo = GrDate.getManthEnd(yyyy, twoMonthAgo-2);
		Date twoDateAgo = GrDate.changeDate(yyyy, twoMonthAgo-2, twoDayAgo);
		Date twoTsOpenDate = GrDate.changeDate(yyyy, twoMonthAgo-2, 1);

		//2ヶ月前来店客数
		salesMonthlySummaryDto.setTwoMonthAgoVisitCount(this.salesReportTenpoDao.selectVisitorCountMonthAgo(
				task.getCompanyCd(), task.getOfficeCd(), twoTsOpenDate, twoDateAgo));

		//---- 3ヶ月前 -----
		int threeMonthAgo = Integer.parseInt(mm);
		int threeDayAgo = GrDate.getManthEnd(yyyy, threeMonthAgo-3);
		Date threeDateAgo = GrDate.changeDate(yyyy, threeMonthAgo-3, threeDayAgo);
		Date threeTsOpenDate = GrDate.changeDate(yyyy, threeMonthAgo-3, 1);
		//3ヶ月前来店客数
		salesMonthlySummaryDto.setThreeMonthAgoVisitCount(this.salesReportTenpoDao.selectVisitorCountMonthAgo(
				task.getCompanyCd(), task.getOfficeCd(), threeTsOpenDate, threeDateAgo));

		Thread.sleep(100);

		//---- 当月 -----
		int month = Integer.parseInt(mm);
		int day = GrDate.getManthEnd(yyyy, month);
		Date closeDate = GrDate.changeDate(yyyy, month, day);
		Date openDate = GrDate.changeDate(yyyy, month, 1);

		Timestamp closeToDate = GrDate.dateToTimestamp(closeDate);
		Timestamp openToDate = GrDate.dateToTimestamp(openDate);

		//1ヶ月継続来客数
		salesMonthlySummaryDto.setOneMonthContinuousVisitCount(this.salesReportTenpoDao.selectVisitorCountMonthContinuousAgo(
				task.getCompanyCd(), task.getOfficeCd(), 8, openDate, closeDate, oneTsOpenDate, oneDateAgo));
		//1ヶ月継続来院率
		salesMonthlySummaryDto.setOneMonthContinuousVisitRate(0);
		if(salesMonthlySummaryDto.getOneMonthAgoVisitCount() != 0 && salesMonthlySummaryDto.getOneMonthContinuousVisitCount() != 0) {
			float omv = salesMonthlySummaryDto.getOneMonthContinuousVisitCount();
			float vc = salesMonthlySummaryDto.getOneMonthAgoVisitCount();
			float a = omv * 100 /  vc;
			salesMonthlySummaryDto.setOneMonthContinuousVisitRate(a);
		}

		//2ヶ月継続来院数
		salesMonthlySummaryDto.setTwoMonthContinuousVisitCount(this.salesReportTenpoDao.selectVisitorCountMonthContinuousAgo(
				task.getCompanyCd(), task.getOfficeCd(), 16, oneTsOpenDate, closeDate, twoTsOpenDate, twoDateAgo));
		//2ヶ月継続来院率
		salesMonthlySummaryDto.setTwoMonthContinuousVisitRate(0);
		if(salesMonthlySummaryDto.getTwoMonthAgoVisitCount() != 0 && salesMonthlySummaryDto.getTwoMonthContinuousVisitCount() != 0) {
			float tmv = salesMonthlySummaryDto.getTwoMonthContinuousVisitCount();
			float vc = salesMonthlySummaryDto.getTwoMonthAgoVisitCount();
			float a = tmv * 100 /  vc;
			salesMonthlySummaryDto.setTwoMonthContinuousVisitRate(a);
		}

		//3ヶ月継続来院数
		salesMonthlySummaryDto.setThreeMonthContinuousVisitCount(this.salesReportTenpoDao.selectVisitorCountMonthContinuousAgo(
				task.getCompanyCd(), task.getOfficeCd(), 24, twoTsOpenDate, closeDate, threeTsOpenDate, threeDateAgo));
		//3ヶ月継続来院率
		salesMonthlySummaryDto.setThreeMonthContinuousVisitRate(0);
		if(salesMonthlySummaryDto.getThreeMonthAgoVisitCount() != 0 && salesMonthlySummaryDto.getThreeMonthContinuousVisitCount() != 0) {
			float tmv = salesMonthlySummaryDto.getThreeMonthContinuousVisitCount();
			float vc = salesMonthlySummaryDto.getThreeMonthAgoVisitCount();
			float a = tmv * 100 /  vc;
			salesMonthlySummaryDto.setThreeMonthContinuousVisitRate(a);
		}

		Thread.sleep(100);

		Map<String, Long> map = this.salesReportTenpoDao.selectSalesMontlySummary(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate);

		if(map != null) {
			//来店客数[新患]
			salesMonthlySummaryDto.setVisitorCountNewDisease(map.get("visitorcountnewdisease"));
			//来店客数[新患][紹介]
			salesMonthlySummaryDto.setVisitorCountNewDiseaseIntroduction(map.get("visitorcountnewdiseaseintroduction"));
			//新患紹介率
			salesMonthlySummaryDto.setNewDiseaseIntroductionRate(0);
			if(salesMonthlySummaryDto.getVisitorCountNewDiseaseIntroduction() != 0 && salesMonthlySummaryDto.getVisitorCountNewDisease() != 0) {
				float vci = salesMonthlySummaryDto.getVisitorCountNewDiseaseIntroduction();
				float vc = salesMonthlySummaryDto.getVisitorCountNewDisease();
				float a = vci * 100 /  vc;
				salesMonthlySummaryDto.setNewDiseaseIntroductionRate(a);
			}

			//来店客数[保険]
			salesMonthlySummaryDto.setVisitorCountFree(map.get("visitorcountfree"));
			//来店客数[交通事故(自賠責)
			salesMonthlySummaryDto.setVisitorCountCali(map.get("visitorcountcali"));
			//来店客数[交通事故(自賠責)][新患]
			salesMonthlySummaryDto.setVisitorCountCaliNewDisease(map.get("visitorcountcalinewdisease"));
			//来店客数
			salesMonthlySummaryDto.setVisitorCount(map.get("visitorcount"));

		} else {
			//来店客数[新患]
			salesMonthlySummaryDto.setVisitorCountNewDisease(0L);
			//来店客数[新患][紹介]
			salesMonthlySummaryDto.setVisitorCountNewDiseaseIntroduction(0L);
			//新患紹介率
			salesMonthlySummaryDto.setNewDiseaseIntroductionRate(0);
			//来店客数[保険]
			salesMonthlySummaryDto.setVisitorCountFree(0L);
			//来店客数[交通事故(自賠責)
			salesMonthlySummaryDto.setVisitorCountCali(0L);
			//来店客数[交通事故(自賠責)]
			salesMonthlySummaryDto.setVisitorCountCaliNewDisease(0L);
			//来店客数
			salesMonthlySummaryDto.setVisitorCount(0L);
		}

		//来店客数[再診・再来]
		salesMonthlySummaryDto.setVisitorCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountNewSaisinSairaiHead(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate));
		if(salesMonthlySummaryDto.getVisitorCountRepeatedAgain() == null){
			salesMonthlySummaryDto.setVisitorCountRepeatedAgain(0L);
		}

		//来院客数[交通事故(自賠責)以外][新患]
		salesMonthlySummaryDto.setVisitorCountCaliOtherNewDisease(this.salesReportTenpoDao.selectVisitorCountCaliOtherNewDisease(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate));
		if(salesMonthlySummaryDto.getVisitorCountCaliOtherNewDisease() == null){
			salesMonthlySummaryDto.setVisitorCountCaliOtherNewDisease(0L);
		}

		//来院客数[交通事故(自賠責)][新患][コースチケット購入]
		salesMonthlySummaryDto.setVisitorCountNewDiseaseCourseTickets(this.salesReportTenpoDao.selectVisitorCountNewDiseaseCourseTickets(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate, openToDate, closeToDate));
		if(salesMonthlySummaryDto.getVisitorCountNewDiseaseCourseTickets() == null){
			salesMonthlySummaryDto.setVisitorCountNewDiseaseCourseTickets(0L);
		}

		Thread.sleep(100);

		//来院客数[交通事故(自賠責)以外][新患][コースチケット購入]
		salesMonthlySummaryDto.setVisitorCountCaliOtherNewDiseaseCourseTickets(this.salesReportTenpoDao.selectVisitorCountCaliOtherNewDiseaseCourseTickets(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate));
		if(salesMonthlySummaryDto.getVisitorCountCaliOtherNewDiseaseCourseTickets() == null){
			salesMonthlySummaryDto.setVisitorCountCaliOtherNewDiseaseCourseTickets(0L);
		}

		//売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
		salesMonthlySummaryDto.setSalesAmountCaliOtherNewDiseaseCourseTickets(this.salesReportTenpoDao.selectMonthlySalesAmountCaliOtherNewDiseaseCourseTickets(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate));
		if(salesMonthlySummaryDto.getSalesAmountCaliOtherNewDiseaseCourseTickets() == null){
			salesMonthlySummaryDto.setSalesAmountCaliOtherNewDiseaseCourseTickets(0L);
		}

		//新患コースチケット購入率
		salesMonthlySummaryDto.setNewDiseaseCourseTicketsRate(0);
		if(salesMonthlySummaryDto.getVisitorCountCaliOtherNewDiseaseCourseTickets() != 0 && salesMonthlySummaryDto.getVisitorCountCaliOtherNewDisease() != 0) {
			//来院客数[交通事故(自賠責)以外][新患][コースチケット購入]
			float vct = salesMonthlySummaryDto.getVisitorCountCaliOtherNewDiseaseCourseTickets();
			//来店客数[交通事故(自賠責)以外][新患]
			float vc = salesMonthlySummaryDto.getVisitorCountCaliOtherNewDisease();
			float a = vct * 100 /  vc;
			salesMonthlySummaryDto.setNewDiseaseCourseTicketsRate(a);
		}

		//単価[交通事故(自賠責)以外][新患][コースチケット購入]
		salesMonthlySummaryDto.setUnitPriceCaliOtherNewDiseaseCourseTickets(0);
		if(salesMonthlySummaryDto.getSalesAmountCaliOtherNewDiseaseCourseTickets() != 0 && salesMonthlySummaryDto.getVisitorCountCaliOtherNewDiseaseCourseTickets() != 0) {
			float sa = salesMonthlySummaryDto.getSalesAmountCaliOtherNewDiseaseCourseTickets();
			float vc = salesMonthlySummaryDto.getVisitorCountCaliOtherNewDiseaseCourseTickets();
			float a = sa / vc;
			salesMonthlySummaryDto.setUnitPriceCaliOtherNewDiseaseCourseTickets(a);
		}

		Thread.sleep(100);

		//月別売上集計.来店客数[交通事故(自賠責)以外]
		salesMonthlySummaryDto.setVisitorCountCaliOther(this.salesReportTenpoDao.selectMonthlyVisitorCountCaliOther(task.getCompanyCd(), task.getOfficeCd(), openDate, closeDate));
		if(salesMonthlySummaryDto.getVisitorCountCaliOther() == null){
			salesMonthlySummaryDto.setVisitorCountCaliOther(0L);
		}

		//2回目来店客数
		salesMonthlySummaryDto.setSecondVisitorCount(this.salesReportTenpoDao.selectVisitorCount(
				task.getCompanyCd(), task.getOfficeCd(), 2, openDate, closeDate));
		//2回目リピート率
		salesMonthlySummaryDto.setSecondRepeatRate(0);
		if(salesMonthlySummaryDto.getVisitorCount() != 0 && salesMonthlySummaryDto.getSecondVisitorCount() != 0) {
			float sv = salesMonthlySummaryDto.getSecondVisitorCount();
			float vc = salesMonthlySummaryDto.getVisitorCount();
			float a = sv * 100 / vc;
			salesMonthlySummaryDto.setSecondRepeatRate(a);
		}
		//3回目来店客数
		salesMonthlySummaryDto.setThirdVisitorCount(this.salesReportTenpoDao.selectVisitorCount(
				task.getCompanyCd(), task.getOfficeCd(), 3, openDate, closeDate));
		//3回目リピート率
		salesMonthlySummaryDto.setThirdRepeatRate(0);
		if(salesMonthlySummaryDto.getVisitorCount() != 0 && salesMonthlySummaryDto.getThirdVisitorCount() != 0) {
			float tv = salesMonthlySummaryDto.getThirdVisitorCount();
			float vc = salesMonthlySummaryDto.getVisitorCount();
			float a = tv * 100 / vc;
			salesMonthlySummaryDto.setThirdRepeatRate(a);
		}

		Thread.sleep(100);

		//4回目来店客数
		salesMonthlySummaryDto.setFourthVisitorCount(this.salesReportTenpoDao.selectVisitorCount(
				task.getCompanyCd(), task.getOfficeCd(), 4, openDate, closeDate));
		//4回目リピート率
		salesMonthlySummaryDto.setFourthRepeatRate(0);
		if(salesMonthlySummaryDto.getVisitorCount() != 0 && salesMonthlySummaryDto.getFourthVisitorCount() != 0) {
			float fv = salesMonthlySummaryDto.getFourthVisitorCount();
			float vc = salesMonthlySummaryDto.getVisitorCount();
			float a = fv * 100 / vc;
			salesMonthlySummaryDto.setFourthRepeatRate(a);
		}
		//5回目来店客数
		salesMonthlySummaryDto.setFifthVisitorCount(this.salesReportTenpoDao.selectVisitorCount(
				task.getCompanyCd(), task.getOfficeCd(), 5, openDate, closeDate));
		//5回目リピート率
		salesMonthlySummaryDto.setFifthRepeatRate(0);
		if(salesMonthlySummaryDto.getVisitorCount() != 0 && salesMonthlySummaryDto.getFifthVisitorCount() != 0) {
			float fv = salesMonthlySummaryDto.getFifthVisitorCount();
			float vc = salesMonthlySummaryDto.getVisitorCount();
			float a = fv * 100 / vc;
			salesMonthlySummaryDto.setFifthRepeatRate(a);
		}

		Thread.sleep(100);

		//6回目来店客数
		salesMonthlySummaryDto.setSixthVisitorCount(this.salesReportTenpoDao.selectVisitorCount(
				task.getCompanyCd(), task.getOfficeCd(), 6, openDate, closeDate));
		//6回目リピート率
		salesMonthlySummaryDto.setSixthRepeatRate(0);
		if(salesMonthlySummaryDto.getVisitorCount() != 0 && salesMonthlySummaryDto.getSixthVisitorCount() != 0) {
			float sv = salesMonthlySummaryDto.getSixthVisitorCount();
			float vc = salesMonthlySummaryDto.getVisitorCount();
			float a = sv * 100 / vc;
			salesMonthlySummaryDto.setSixthRepeatRate(a);
		}
		//7回目来店客数
		salesMonthlySummaryDto.setSeventhVisitorCount(this.salesReportTenpoDao.selectVisitorCount(
				task.getCompanyCd(), task.getOfficeCd(), 7, openDate, closeDate));
		//7回目リピート率
		salesMonthlySummaryDto.setSeventhRepeatRate(0);
		if(salesMonthlySummaryDto.getVisitorCount() != 0 && salesMonthlySummaryDto.getSeventhVisitorCount() != 0) {
			float sv = salesMonthlySummaryDto.getSeventhVisitorCount();
			float vc = salesMonthlySummaryDto.getVisitorCount();
			float a = sv * 100 / vc;
			salesMonthlySummaryDto.setSeventhRepeatRate(a);
		}

		Thread.sleep(100);

		if(map != null) {
			//2回目数[再診・再来]
			salesMonthlySummaryDto.setSecondCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountRepeatedAgain(
					task.getCompanyCd(), task.getOfficeCd(), 2, openDate, closeDate));
			//3回目数[再診・再来]
			salesMonthlySummaryDto.setThirdCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountRepeatedAgain(
					task.getCompanyCd(), task.getOfficeCd(), 3, openDate, closeDate));
			//4回目数[再診・再来]
			salesMonthlySummaryDto.setFourthCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountRepeatedAgain(
					task.getCompanyCd(), task.getOfficeCd(), 4, openDate, closeDate));
			//5回目数[再診・再来]
			salesMonthlySummaryDto.setFifthCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountRepeatedAgain(
					task.getCompanyCd(), task.getOfficeCd(), 5, openDate, closeDate));
			//6回目数[再診・再来]
			salesMonthlySummaryDto.setSixthCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountRepeatedAgain(
					task.getCompanyCd(), task.getOfficeCd(), 6, openDate, closeDate));
			//7回目数[再診・再来]
			salesMonthlySummaryDto.setSeventhCountRepeatedAgain(this.salesReportTenpoDao.selectVisitorCountRepeatedAgain(
					task.getCompanyCd(), task.getOfficeCd(), 7, openDate, closeDate));

			Thread.sleep(100);

		} else {
			//2回目数[再診・再来]
			salesMonthlySummaryDto.setSecondCountRepeatedAgain(0L);
			//3回目数[再診・再来]
			salesMonthlySummaryDto.setThirdCountRepeatedAgain(0L);
			//4回目数[再診・再来]
			salesMonthlySummaryDto.setFourthCountRepeatedAgain(0L);
			//5回目数[再診・再来]
			salesMonthlySummaryDto.setFifthCountRepeatedAgain(0L);
			//6回目数[再診・再来]
			salesMonthlySummaryDto.setSixthCountRepeatedAgain(0L);
			//7回目数[再診・再来]
			salesMonthlySummaryDto.setSeventhCountRepeatedAgain(0L);
		}

		salesMonthlySummaryDto.setRegUser(haUserId);
		salesMonthlySummaryDto.setRegDate(GrDate.getSysTimestamp());
		salesMonthlySummaryDto.setUpdUser(haUserId);
		salesMonthlySummaryDto.setTimestamp(GrDate.getSysTimestamp());

		this.salesMonthlySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), salesMonthlySummaryDto.getOpenMonth());

		Thread.sleep(100);

		this.salesMonthlySummaryDao.insert(salesMonthlySummaryDto);

		Thread.sleep(100);
	}

	/**
	 * 月別初回来店動機 集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createRaitenDoukiMonthlySummary(SalesMonthlySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		this.raitenDoukiMonthlySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenMonth());

		String MM = task.getOpenMonth().substring(4,6);
		String YYYY = task.getOpenMonth().substring(0,4);
		int yyyy = Integer.parseInt(YYYY);
		int month = Integer.parseInt(MM);
		int day = GrDate.getManthEnd(yyyy, month);
		Date clDate = GrDate.changeDate(yyyy, month, day);
		Date opDate = GrDate.changeDate(yyyy, month, 1);
		String openDate = GrDate.dateToStr(opDate, "yyyyMMdd");
		String endDate = GrDate.dateToStr(clDate, "yyyyMMdd");

		Thread.sleep(100);

		this.raitenDoukiMonthlySummaryDao.insertRaitenDoki(task.getCompanyCd(), task.getOfficeCd(), HmConst.HCD_RAITEN_CD, task.getOpenMonth(), openDate, endDate);

		Thread.sleep(100);
	}

}
