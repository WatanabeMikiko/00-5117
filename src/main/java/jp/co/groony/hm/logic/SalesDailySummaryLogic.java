package jp.co.groony.hm.logic;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Status;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.FirstVisitOpenDateDao;
import jp.co.groony.hm.dao.HaUserAttendanceDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.RaitenDoukiDailySummaryDao;
import jp.co.groony.hm.dao.SalesApproachTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesCardTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesCompanyGroupDailySummaryDao;
import jp.co.groony.hm.dao.SalesCtualExpenseGoodsSaleKbnDailySummaryDao;
import jp.co.groony.hm.dao.SalesDailySummaryDao;
import jp.co.groony.hm.dao.SalesDailySummarySecondDao;
import jp.co.groony.hm.dao.SalesDailySummaryTaskDao;
import jp.co.groony.hm.dao.SalesDiscountTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesGoodsWorkDailySummaryDao;
import jp.co.groony.hm.dao.SalesGroupDailySummaryDao;
import jp.co.groony.hm.dao.SalesReportDiscountDao;
import jp.co.groony.hm.dao.SalesReportMoneyTypesDao;
import jp.co.groony.hm.dao.SalesReportTantouDao;
import jp.co.groony.hm.dao.SalesReportTenpoDao;
import jp.co.groony.hm.dao.SalesReportUsedTicketDao;
import jp.co.groony.hm.dao.SalesSpecialDiscountDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffApproachTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffDailySummarySecondDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffGroupDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffHelpDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesStaffTicketUsedDailySummaryDao;
import jp.co.groony.hm.dao.SalesTaxDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketExpirationDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketTypeDailySummaryDao;
import jp.co.groony.hm.dao.SalesTicketUsedDailySummaryDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.SalesApproachTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesCardTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesCompanyGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesCreditDto;
import jp.co.groony.hm.dto.SalesCtualExpenseGoodsSaleKbnDailySummaryDto;
import jp.co.groony.hm.dto.SalesDailySummaryDto;
import jp.co.groony.hm.dto.SalesDailySummarySecondDto;
import jp.co.groony.hm.dto.SalesDailySummaryTaskDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDiscountTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesGoodsWorkDailySummaryDto;
import jp.co.groony.hm.dto.SalesGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesReportDiscountDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesDto;
import jp.co.groony.hm.dto.SalesReportTantouDto;
import jp.co.groony.hm.dto.SalesReportTenpoDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketItemDto;
import jp.co.groony.hm.dto.SalesSpecialDiscountDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffApproachTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffDailySummarySecondDto;
import jp.co.groony.hm.dto.SalesStaffGroupDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffHelpDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesStaffTicketUsedDailySummaryDto;
import jp.co.groony.hm.dto.SalesTaxDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketDto;
import jp.co.groony.hm.dto.SalesTicketExpirationDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketTypeDailySummaryDto;
import jp.co.groony.hm.dto.SalesTicketUsedDailySummaryDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 売上集計(パーティショニング)作成ロジック
 * @author shirokawa
 */
public class SalesDailySummaryLogic {
	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(HmPage.class);

	//バッチ制御のDAO
	/**
	 * 売上集計バッチ制御DAO
	 */
	public SalesDailySummaryTaskDao salesDailySummaryTaskDao;

	//集計テーブルのDAO
	/**
	 * 日別売上集計DAO
	 */
	public SalesDailySummaryDao salesDailySummaryDao;

	/**
	 * 日別商品グループ売上集計DAO
	 */
	public SalesGroupDailySummaryDao salesGroupDailySummaryDao;

	/**
	 * 日別税率グループ売上集計DAO
	 */
	public SalesTaxDailySummaryDao salesTaxDailySummaryDao;

	/**
	 * 日別販売チケット集計DAO
	 */
	public SalesTicketDailySummaryDao salesTicketDailySummaryDao;

	/**
	 * 日別消化チケット集計DAO
	 */
	public SalesTicketUsedDailySummaryDao salesTicketUsedDailySummaryDao;

	/**
	 * 日別商品グループ社販売上集計DAO
	 */
	public SalesCompanyGroupDailySummaryDao salesCompanyGroupDailySummaryDao;

	/**
	 * 日別クレジット・電子マネー売上集計DAO
	 */
	public SalesCardTypeDailySummaryDao salesCardTypeDailySummaryDao;

	/**
	 * 預り商品券集計DAO
	 */
	public SalesTicketTypeDailySummaryDao salesTicketTypeDailySummaryDao;

	/**
	 * 日別アプローチ集計DAO
	 */
	public SalesApproachTypeDailySummaryDao salesApproachTypeDailySummaryDao;

	/**
	 * 日別チケット期限切れ集計DAO
	 */
	public SalesTicketExpirationDailySummaryDao salesTicketExpirationDailySummaryDao;

	/**
	 * 日別特別割引集計DAO
	 */
	public SalesSpecialDiscountDailySummaryDao salesSpecialDiscountDailySummaryDao;

	/**
	 * 日別割引券割引集計DAO
	 */
	public SalesDiscountTicketDailySummaryDao salesDiscountTicketDailySummaryDao;

	/**
	 * 日別担当別売上集計DAO
	 */
	public SalesStaffDailySummaryDao salesStaffDailySummaryDao;

	/**
	 * 日別担当別商品グループ売上集計DAO
	 */
	public SalesStaffGroupDailySummaryDao salesStaffGroupDailySummaryDao;

	/**
	 * 日別担当別アプローチ集計DAO
	 */
	public SalesStaffApproachTypeDailySummaryDao salesStaffApproachTypeDailySummaryDao;

	/**
	 * 日別担当別ヘルプ売上集計DAO
	 */
	public SalesStaffHelpDailySummaryDao salesStaffHelpDailySummaryDao;

	/**
	 * 日別担当別販売チケット集計DAO
	 */
	public SalesStaffTicketDailySummaryDao salesStaffTicketDailySummaryDao;

	/**
	 * 日別担当別消化チケット集計DAO
	 */
	public SalesStaffTicketUsedDailySummaryDao salesStaffTicketUsedDailySummaryDao;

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

	/**
	 * 勤怠管理Dao
	 */
	public HaUserAttendanceDao haUserAttendanceDao;

//	/**
//	 * 担当別売上実績比較表DAO
//	 */
//	public SalesResultsTantouHikakuDao salesResultsTantouHikakuDao;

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
	 * 日別売上集計2 DAO
	 */
	public SalesDailySummarySecondDao salesDailySummarySecondDao;

	/**
	 * 日別担当別売上集計2 DAO
	 */
	public SalesStaffDailySummarySecondDao salesStaffDailySummarySecondDao;

	/**
	 * 日別初回来店動機集計DAO
	 */
	public RaitenDoukiDailySummaryDao raitenDoukiDailySummaryDao;

	/**
	 * 日別実費・物販区分集計DAO
	 */
	public SalesCtualExpenseGoodsSaleKbnDailySummaryDao salesCtualExpenseGoodsSaleKbnDailySummaryDao;

	/**
	 * 日別業務商品集計DAO
	 */
	public SalesGoodsWorkDailySummaryDao salesGoodsWorkDailySummaryDao;

	/**
	 * 営業時間TBL DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * エクスパンド向けカスタマイズパラメータ値
	 */
	private Boolean customizeExpandFlg;

	/**
	 * 施術時間測定パラメータ値
	 */
	private Boolean measureTimeModeFlg;

	/** 当月内予備日数 */
	private Integer preliminaryDays = null;;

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

		this.insertSalesDailySummaryTask(companyCd, officeCd, startDate, endDate, haUserId);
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
	public boolean isExistUnprocessedData(Integer companyCd, Integer officeCd, String startDate, String endDate){
		return this.salesDailySummaryTaskDao.selectIsExistUnprocessedDataByCoOfOpenDateRange(companyCd, officeCd, startDate, endDate);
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
	public int insertSalesDailySummaryTask(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){
		return this.insertSalesDailySummaryTask(companyCd, officeCd, startDate, endDate, haUserId, false);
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
	public int insertSalesDailySummaryTask(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId, boolean recoveryFlag){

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

		Timestamp tsStartDate = GrDate.strToTimestamp(startDate, "yyyyMMdd");
		if(tsStartDate == null)tsStartDate = GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyyMMdd"), "yyyyMMdd");

		Timestamp tsEndDate = GrDate.strToTimestamp(endDate, "yyyyMMdd");
		if(tsEndDate == null)tsEndDate = tsStartDate;

		Timestamp tomorrowTimestamp = GrDate.addDate(GrDate.strToTimestamp(GrDate.getSysDateTimeStr("yyyyMMdd"), "yyyyMMdd"), 1);

		int cnt = 0;

		//開始日から終了日までの存在しないデータを作成する、但し翌日以降のデータは作らない。
		while(tsStartDate.compareTo(tsEndDate) <= 0 && tsStartDate.compareTo(tomorrowTimestamp) <= 0){

			//対象店舗分作成する
			for(OfficeDto office : officeList){

				//データが存在するか
				boolean existData = this.salesDailySummaryTaskDao.selectIsExistDataByCoOfOpenDate(office.getCompanyCd(), office.getOfficeCd(), GrDate.timestampToStr(tsStartDate, "yyyyMMdd"));

				if(recoveryFlag){
					//未処理データが存在するか
					boolean existUnprocessedData = this.salesDailySummaryTaskDao.selectIsExistUnprocessedDataByCoOfOpenDate(office.getCompanyCd(), office.getOfficeCd(), GrDate.timestampToStr(tsStartDate, "yyyyMMdd"));
					//未処理データが存在しない場合
					if(!existUnprocessedData){
						//未処理データが存在しない場合は、データ存在しない扱いにする（処理済データが存在してもリカバリーによる再作成のため、存在しないことにする）
						existData = false;
					}
				}

				//データが存在しない場合、未処理データをインサートする
				if(!existData){
					SalesDailySummaryTaskDto salesDailySummaryTaskDto = new SalesDailySummaryTaskDto();

					salesDailySummaryTaskDto.setCompanyCd(office.getCompanyCd());
					salesDailySummaryTaskDto.setOfficeCd(office.getOfficeCd());
					salesDailySummaryTaskDto.setOpenDate(GrDate.timestampToStr(tsStartDate, "yyyyMMdd"));
					salesDailySummaryTaskDto.setProcStat(HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED);
					salesDailySummaryTaskDto.setRegUser(haUserId);
					salesDailySummaryTaskDto.setRegDate(GrDate.getSysTimestamp());
					salesDailySummaryTaskDto.setUpdUser(haUserId);
					salesDailySummaryTaskDto.setTimestamp(GrDate.getSysTimestamp());

					cnt += this.salesDailySummaryTaskDao.insert(salesDailySummaryTaskDto);
				}

			}

			tsStartDate = GrDate.addDate(tsStartDate, 1);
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
	 */
	public List<Exception> create(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){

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
	 */
	public List<Exception> create(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId, Integer limit){

		List<Exception> exceptionList = new ArrayList<Exception>();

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
		List<SalesDailySummaryTaskDto> taskList =
				this.salesDailySummaryTaskDao.selectByCoOfOpenDate(
						companyCd, officeCd, startDate, endDate, HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED, limit);

		//未処理データの処理を行う
		for(SalesDailySummaryTaskDto task : taskList){
			try {
				this.createSummary(task, haUserId);
			} catch (Exception e) {
				exceptionList.add(e);
			}
		}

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
	private void createSummary(SalesDailySummaryTaskDto task, String haUserId) throws Exception{

		try{

			this.userTransaction.begin();

			//処理ステータスを処理中に変更
			task.setProcStat(HmConst.SALES_DAILY_SUMMARY_PROC_STAT_PROCESSING);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.salesDailySummaryTaskDao.update(task);

			this.userTransaction.commit();
			//Thread.sleep(100);


			//更新日時が変わったので再取得
			task = this.salesDailySummaryTaskDao.selectById(task.getCompanyCd(), task.getOfficeCd(), task.getProcNo());

			try {

				//テンポラリテーブル作成
				this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
				this.salesDailySummaryDao.createHmma02103STaskSalesTemp(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate(), task.getOpenDate());
				this.salesDailySummaryDao.createHmma02103STaskSalesTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesTempOpenDate();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesTemp();
				//Thread.sleep(100);
				this.salesDailySummaryDao.deleteHmma02103STaskSalesDetailsTemp();
				this.salesDailySummaryDao.createHmma02103STaskSalesDetailsTemp(task.getCompanyCd(), task.getOfficeCd());
				this.salesDailySummaryDao.createHmma02103STaskSalesDetailsTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesDetailsTempSalesNo();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesDetailsTemp();
				//Thread.sleep(100);
				this.salesDailySummaryDao.deleteHmma02103STaskSalesStaffTemp();
				this.salesDailySummaryDao.createHmma02103STaskSalesStaffTemp(task.getCompanyCd(), task.getOfficeCd());
				this.salesDailySummaryDao.createHmma02103STaskSalesStaffTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalesStaffTempSalesHaUserId();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalesStaffTemp();
				Thread.sleep(100);
				this.salesDailySummaryDao.deleteHmma02103STaskReservationTemp();
				this.salesDailySummaryDao.createHmma02103STaskReservationTemp(task.getCompanyCd(), task.getOfficeCd());
				this.salesDailySummaryDao.createHmma02103STaskReservationTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskReservationTempSalesNo();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskReservationTemp();
				//Thread.sleep(100);
				this.salesDailySummaryDao.deleteHmma02103STaskReservationStaffTemp();
				this.salesDailySummaryDao.createHmma02103STaskReservationStaffTemp(task.getCompanyCd());
				this.salesDailySummaryDao.createHmma02103STaskReservationStaffTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskReservationStaffTempReservationUserId();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskReservationStaffTemp();
				//Thread.sleep(100);
				this.salesDailySummaryDao.deleteHmma02103STaskGoodsOfPeriodTemp();
				this.salesDailySummaryDao.createHmma02103STaskGoodsOfPeriodTemp(task.getCompanyCd());
				this.salesDailySummaryDao.createHmma02103STaskGoodsOfPeriodTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskGoodsOfPeriodTempGdsGoodsId();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskGoodsOfPeriodTemp();
				//Thread.sleep(100);
				this.salesDailySummaryDao.deleteHmma02103STaskSalHeadCountTemp();
				this.salesDailySummaryDao.createHmma02103STaskSalHeadCountTemp(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());
				this.salesDailySummaryDao.createHmma02103STaskSalHeadCountTempPkey();
				this.salesDailySummaryDao.createIdxHmma02103StaskSalHeadCountTempOfficeCd();
				this.salesDailySummaryDao.createVacuumAnalyzeHmma02103StaskSalHeadCountTemp();
				Thread.sleep(100);


				this.userTransaction.begin();

				// EXPAND専用帳票の「リピート率」を計算するための「当月内予備日数」を取得する
				if (isCustomizeExpand(task.getCompanyCd())) {
					PosSystemManageDto dto = this.posSystemManageDao.selectByCoOfId(task.getCompanyCd(), task.getOfficeCd());
					if (dto != null && dto.getPreliminaryDays() != null) this.preliminaryDays = dto.getPreliminaryDays();
				}

				//ここで集計テーブル作る
				this.createSalesDailySummary(task, haUserId);
				this.createSalesGroupDailySummary(task, haUserId);
				this.createSalesTaxDailySummary(task, haUserId);
				this.createSalesTicketDailySummary(task, haUserId);
				this.createSalesTicketUsedDailySummary(task, haUserId);
				this.createSalesCompanyGroupDailySummary(task, haUserId);
				this.createSalesCardTypeDailySummary(task, haUserId);
				this.createSalesTicketTypeDailySummary(task, haUserId);
				this.createSalesApproachTypeDailySummary(task, haUserId);
				this.createSalesTicketExpirationDailySummary(task, haUserId);
				this.createSalesSpecialDiscountDailySummary(task, haUserId);
				this.createSalesDiscountTicketDailySummary(task, haUserId);
				this.createSalesStaffDailySummary(task, haUserId);
				this.createSalesStaffGroupDailySummary(task, haUserId);
				this.createSalesStaffApproachTypeDailySummary(task, haUserId);
				this.createSalesStaffHelpDailySummary(task, haUserId);
				this.createSalesStaffTicketDailySummary(task, haUserId);
				this.createSalesStaffTicketUsedDailySummary(task, haUserId);
				this.createRaitenDoukiDailySummary(task, haUserId);
				this.createSalesCtualExpenseGoodsSaleKbnDailySummary(task, haUserId);
				this.createSalesGoodsWorkDailySummary(task, haUserId);

			} finally {

				//テンポラリテーブル削除
				this.salesDailySummaryDao.deleteHmma02103STaskSalesTemp();
				this.salesDailySummaryDao.deleteHmma02103STaskSalesDetailsTemp();
				this.salesDailySummaryDao.deleteHmma02103STaskSalesStaffTemp();
				this.salesDailySummaryDao.deleteHmma02103STaskReservationTemp();
				this.salesDailySummaryDao.deleteHmma02103STaskReservationStaffTemp();
				this.salesDailySummaryDao.deleteHmma02103STaskGoodsOfPeriodTemp();
				this.salesDailySummaryDao.deleteHmma02103STaskSalHeadCountTemp();
				Thread.sleep(100);
			}

			task.setProcStat(HmConst.SALES_DAILY_SUMMARY_PROC_STAT_PROCESSED);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.salesDailySummaryTaskDao.update(task);

			this.userTransaction.commit();
			//Thread.sleep(100);

		}catch(Exception e){

			clog.error(e.getMessage(), e);

			this.userTransaction.rollback();
			this.userTransaction.begin();

			task.setProcStat(HmConst.SALES_DAILY_SUMMARY_PROC_STAT_ERROR);
			String msg = e.getMessage();
			if(!GrStr.isBlank(msg) && msg.length() > 200)msg = msg.substring(0, 200);
			task.setProcResultMsg(msg);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.salesDailySummaryTaskDao.update(task);

			this.userTransaction.commit();
			Thread.sleep(100);

			throw e;

		}

	}

	/**
	 * 日別売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createSalesDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		SalesDailySummaryDto salesDailySummaryDto = new SalesDailySummaryDto();

		SalesDailySummarySecondDto salesDailySummarySecondDto = new SalesDailySummarySecondDto();

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		salesDailySummaryDto.setCompanyCd(task.getCompanyCd());
		salesDailySummaryDto.setOfficeCd(task.getOfficeCd());
		salesDailySummaryDto.setOpenDate(task.getOpenDate());

		Map<String, Long> map = this.salesReportTenpoDao.selectTotalSalesDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		//総売上(売上)
		salesDailySummaryDto.setTotalSales(map.get("totalsaleproceeds"));
		//送料(EC売上)
		salesDailySummaryDto.setTotalPostage(map.get("totalpostage"));
		//決済手数料(EC売上)
		salesDailySummaryDto.setTotalSettlementFee(map.get("totalsettlementfee"));

		map = null;

		//指名技術売上
		map = this.salesReportTenpoDao.selectNominateSalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//指名技術売上(売上)
			salesDailySummaryDto.setNominateTechSales(map.get("nominatesales"));

			//指名技術売上(消費税)
			if (map.get("nominatesalestax") != null) {
				salesDailySummaryDto.setNominateTechSalesTax(map.get("nominatesalestax").intValue());
			}

			map.clear();
			map = null;
		}



		Thread.sleep(100);


		//指名料金売上
		map = this.salesReportTenpoDao.selectNominatePriceDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//指名料金売上(売上)
			salesDailySummaryDto.setNominateSales(map.get("nominateprice"));

			//指名料金売上(消費税)
			if (map.get("nominatepricetax") != null) {
				salesDailySummaryDto.setNominateSalesTax(map.get("nominatepricetax").intValue());
			}

			map.clear();
			map = null;
		}

		//フリー技術売上
		map = this.salesReportTenpoDao.selectFreeSalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//フリー技術売上(売上)
			salesDailySummaryDto.setFreeTechSales(map.get("freeprice"));

			//フリー技術売上(消費税)
			if (map.get("freepricetax") != null) {
				salesDailySummaryDto.setFreeTechSalesTax(map.get("freepricetax").intValue());
			}

			map.clear();
			map = null;
		}


		//Thread.sleep(100);

		//入会金売上
		map = this.salesReportTenpoDao.selectEntryPriceDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//入会金売上(売上)
			salesDailySummaryDto.setEntrancePriceSales(map.get("entryprice"));

			//入会金売上(消費税)
			if (map.get("entrypricetax") != null) {
				salesDailySummaryDto.setEntrancePriceSalesTax(map.get("entrypricetax").intValue());
			}

			map.clear();
			map = null;
		}


		//解約料売上
		map = this.salesReportTenpoDao.selectCancellationPriceDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//解約料売上(売上)
			salesDailySummaryDto.setCancellationPriceSales(map.get("entryprice"));

			//解約料売上(消費税)
			if (map.get("cancelpricetax") != null) {
				salesDailySummaryDto.setCancellationPriceSalesTax(map.get("cancelpricetax").intValue());
			}

			map.clear();
			map = null;
		}

		Thread.sleep(100);

		//店販売上
		map = this.salesReportTenpoDao.selectStoreSalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//店販売上(売上)
			salesDailySummaryDto.setStoreSellSales(map.get("storesales"));

			//店販売上(消費税)
			if (map.get("storesalestax") != null) {
				salesDailySummaryDto.setStoreSellSalesTax(map.get("storesalestax").intValue());
			}

			map.clear();
			map = null;
		}

		//チケット販売売上
		map = this.salesReportTenpoDao.selectTicketSalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//チケット販売売上(売上)
			salesDailySummaryDto.setTicketSales(map.get("ticketsales"));

			//チケット販売売上(消費税)
			if (map.get("ticketsalestax") != null) {
				salesDailySummaryDto.setTicketSalesTax(map.get("ticketsalestax").intValue());
			}

			map.clear();
			map = null;
		}


		//Thread.sleep(100);

		//社販売上(売上)
		map = this.salesReportTenpoDao.selectCompanySalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//社販売上(売上)
			salesDailySummaryDto.setCompanySales(map.get("companysales"));

			//社販売上(消費税)
			if (map.get("companysalestax") != null) {
				salesDailySummaryDto.setCompanySalesTax(map.get("companysalestax").intValue());
			}

			map.clear();
			map = null;
		}

//		//初回来店営業日登録
//		Date dtOpenDate = GrDate.strToDate3(task.getOpenDate(), "yyyyMMdd");
//	//	firstVisitOpenDateDao.deleteOpenDateReturned(task.getCompanyCd(), dtOpenDate, dtOpenDate);
//		firstVisitOpenDateDao.insertOpenDateRange(task.getCompanyCd(), task.getOfficeCd(), dtOpenDate, dtOpenDate);
//		firstVisitOpenDateDao.deleteOpenDateRange(task.getCompanyCd(), task.getOfficeCd(), dtOpenDate, dtOpenDate);
//		firstVisitOpenDateDao.updateOpenDateRange(task.getCompanyCd(), task.getOfficeCd(), dtOpenDate, dtOpenDate);

		Thread.sleep(100);

		//新規顧客、リピート顧客売上（日単位）取得
		//事前に初回来店営業日登録が必要。
		SalesReportTenpoDto salesReportTenpoDto = this.salesReportTenpoDao.selectRepeatSalesDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//新規客売上(売上)
		salesDailySummaryDto.setNewCustomertSales(salesReportTenpoDto.getFirstCustomerSales());

		//新規客売上(消費税)
		salesDailySummaryDto.setNewCustomertSalesTax(salesReportTenpoDto.getFirstCustomerSalesTax());

		//リピート客売上(売上)
		salesDailySummaryDto.setRepeatCustomertSales(salesReportTenpoDto.getRepeatCustomerSales());

		//リピート客売上(消費税)
		salesDailySummaryDto.setRepeatCustomertSalesTax(salesReportTenpoDto.getRepeatCustomerSalesTax());

		//Thread.sleep(100);

		//性別売上
		map = this.salesReportTenpoDao.selectSexSalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//女性客売上(売上)
			salesDailySummaryDto.setSexFemaleCustomerSales(map.get("sexfemalesales"));

			//女性客売上(消費税)
			if (map.get("sexfemalesalestax") != null) {
				salesDailySummaryDto.setSexFemaleCustomerSalesTax(map.get("sexfemalesalestax").intValue());
			}

			//男性客売上(売上)
			salesDailySummaryDto.setSexManCustomerSales(map.get("sexmansales"));

			//男性客売上(消費税)
			if (map.get("sexmansalestax") != null) {
				salesDailySummaryDto.setSexManCustomerSalesTax(map.get("sexmansalestax").intValue());
			}

			map.clear();
			map = null;
		}

		Thread.sleep(100);

		//不明客売上
		map = this.salesReportTenpoDao.selectSexOtherSalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//不明客売上(売上)
			salesDailySummaryDto.setSexOtherCustomerSales(map.get("sexothersales"));

			//不明客売上(消費税)
			if (map.get("sexothersalestax") != null) {
				salesDailySummaryDto.setSexOtherCustomerSalesTax(map.get("sexothersalestax").intValue());
			}

			map.clear();
			map = null;
		}

		//売上
		map = this.salesReportTenpoDao.selectSaleProceedsDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//現金売上(売上)
			salesDailySummaryDto.setCashSales(map.get("saleproceedscash"));

			//現金売上(消費税)
			if (map.get("cashconsumptiontax") != null) {
				salesDailySummaryDto.setCashSalesTax(map.get("cashconsumptiontax").intValue());
			}

			//クレジット売上(売上)
			salesDailySummaryDto.setCreditSales(map.get("saleproceedscredit"));

			//クレジット売上(消費税)
			if (map.get("creditconsumptiontax") != null) {
				salesDailySummaryDto.setCreditSalesTax(map.get("creditconsumptiontax").intValue());
			}

			//商品券売上(売上)
			salesDailySummaryDto.setTicketSellSales(map.get("saleproceedsticket"));

			//商品券売上(消費税)
			if (map.get("ticketconsumptiontax") != null) {
				salesDailySummaryDto.setTicketSellSalesTax(map.get("ticketconsumptiontax").intValue());
			}

			//売掛金売上(売上)
			salesDailySummaryDto.setReceivableSales(map.get("salsaleproceedsreceivable"));

			//売掛金売上(消費税)
			if (map.get("receivableconsumptiontax") != null) {
				salesDailySummaryDto.setReceivableSalesTax(map.get("receivableconsumptiontax").intValue());
			}

			map.clear();
			map = null;
		}


		//売掛金(前日残高)
		salesDailySummaryDto.setBeforeReceivable(this.salesReportTenpoDao.selectReceivableRemainingDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//売掛金(本日入金)
		salesDailySummaryDto.setPaymentReceivable(this.salesReportTenpoDao.selectReceivablePaymentDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//Thread.sleep(100);

		//売掛金(消費税)
		salesDailySummaryDto.setPaymentReceivableTax(this.salesReportTenpoDao.selectReceivablePaymentTaxDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//売掛金(本日残金)
		//salesDailySummaryDto.setTodayReceivable()
		//this.salesReportTenpoDao.selectReceivableRemainingDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//売上客数(客数)
		salesDailySummaryDto.setSalesVisitorCount(this.salesReportTenpoDao.selectSalesHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//総来客数(客数) 売上客数 + チケット利用客数
		salesDailySummaryDto.setTotalVisitorCount(this.salesReportTenpoDao.selectTotalHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		Thread.sleep(100);

		//指名技術客数(チケット別)(客数)
		salesDailySummaryDto.setNominateTechCount(this.salesReportTenpoDao.selectSalesNominateHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//フリー技術客数(チケット別)(客数)
		salesDailySummaryDto.setFreeTechCount(this.salesReportTenpoDao.selectSalesFreeHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//店販客数(客数)
		salesDailySummaryDto.setStoreSellCount(this.salesReportTenpoDao.selectSalesSellHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//社販客数(客数)
		salesDailySummaryDto.setCompanySalesCount(this.salesReportTenpoDao.selectSalesCompanyHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//チケット販売客数(客数)
		salesDailySummaryDto.setTicketSalesCount(this.salesReportTenpoDao.selectSalesTicketHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//チケット利用客数(客数)
		salesDailySummaryDto.setUseTicketCount(this.salesReportTenpoDao.selectUsedTicketHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//Thread.sleep(100);

		//新規顧客、リピート顧客客数（日単位）取得
		//事前に初回来店営業日登録が必要。新規顧客、リピート顧客売上（日単位）取得の前に行っている。
		salesReportTenpoDto = this.salesReportTenpoDao.selectSalesRepeatHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//新規客数(客数)
		salesDailySummaryDto.setNewCustomertCount(salesReportTenpoDto.getFirstCustomerCount());

		//リピート客数(客数)
		salesDailySummaryDto.setRepeatCustomertCount(salesReportTenpoDto.getRepeatCustomerCount());

		//性別客数
		map = this.salesReportTenpoDao.selectSalesSexHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//女性客数(客数)
			salesDailySummaryDto.setSexFemaleCount(map.get("sexfemalecount"));

			//男性客数(客数)
			salesDailySummaryDto.setSexManCount(map.get("sexmancount"));

			map.clear();
			map = null;
		}


		//不明客数(客数)
		salesDailySummaryDto.setSexOtherCount(this.salesReportTenpoDao.selectSalesSexOtherHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		Thread.sleep(100);

		//税金
		map = this.salesReportTenpoDao.selectConsumptionTaxDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//内税
			if (map.get("inconsumptiontax") != null) {
				salesDailySummaryDto.setInConsumptionTax(map.get("inconsumptiontax").intValue());
			}

			//外税
			if (map.get("exconsumptiontax") != null) {
				salesDailySummaryDto.setOutConsumptionTax(map.get("exconsumptiontax").intValue());
			}

			map.clear();
			map = null;
		}


		//現金売上
		List<SalesReportMoneyTypesDto> salesReportCashDtoList = this.salesReportMoneyTypesDao.selectTenpoSalesProceedsCashDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate);
		SalesReportMoneyTypesDto salesReportCashDto = null;
		if (salesReportCashDtoList != null && salesReportCashDtoList.size() > 0) {
			salesReportCashDto = salesReportCashDtoList.get(0);
		} else {
			salesReportCashDto = new SalesReportMoneyTypesDto();
		}

//		//売上[現金]合計値 総売上
//		salesReportCashDto.getTotal_sales();

//		//売上[現金]合計値 総来客数
//		salesReportCashDto.getTotal_head();

//		//売上[現金]合計値 現金売上
//		salesReportCashDto.getTotal_money();

		//売上[現金] 指名技術
		salesDailySummaryDto.setNominateTechCashSales(salesReportCashDto.getNominate_tech());

		//売上[現金] 指名料
		salesDailySummaryDto.setNominateCashSales(salesReportCashDto.getNominate_price());

		//売上[現金] 指名客数
		salesDailySummaryDto.setNominateTechCashCount(salesReportCashDto.getNominate_count());

		//売上[現金] フリー技術
		salesDailySummaryDto.setFreeTechCashSales(salesReportCashDto.getFree_tech());

		//売上[現金] フリー客数
		salesDailySummaryDto.setFreeTechCashCount(salesReportCashDto.getFree_count());

		//売上[現金] 入会金
		salesDailySummaryDto.setEntrancePriceCashSales(salesReportCashDto.getEntrance_price());

		//売上[現金] 店販金額
		salesDailySummaryDto.setStoreSellCashSales(salesReportCashDto.getSell_sales());

		//売上[現金] 店販客数
		salesDailySummaryDto.setStoreSellCashCount(salesReportCashDto.getSell_count());

		//売上[現金] 社販金額
		salesDailySummaryDto.setCompanyCashSales(salesReportCashDto.getCompany_sales());

		//売上[現金] 社販客数
		salesDailySummaryDto.setCompanySalesCashCount(salesReportCashDto.getCompany_count());

//		//売上[現金]合計値 手数料
//		salesReportCashDto.getSalSettlementFee();

//		//売上[現金]合計値 送料
//		salesReportCashDto.getSalPostage();

		//Thread.sleep(100);

		//クレジット売上
		SalesReportMoneyTypesDto salesReportCreditDto = this.salesReportMoneyTypesDao.selectTenpoSalesProceedsCreditDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

//		//総売上
//		salesReportCreditDto.getTotal_sales();

//		//総来客数
//		salesReportCreditDto.getTotal_head();

//		//現金売上
//		salesReportCreditDto.getTotal_money();

		//指名技術
		salesDailySummaryDto.setNominateTechCreditSales(salesReportCreditDto.getNominate_tech());

		//指名料
		salesDailySummaryDto.setNominateCreditSales(salesReportCreditDto.getNominate_price());

		//指名客数
		salesDailySummaryDto.setNominateTechCreditCount(salesReportCreditDto.getNominate_count());

		//フリー技術
		salesDailySummaryDto.setFreeTechCreditSales(salesReportCreditDto.getFree_tech());

		//フリー客数
		salesDailySummaryDto.setFreeTechCreditCount(salesReportCreditDto.getFree_count());

		//入会金
		salesDailySummaryDto.setEntrancePriceCreditSales(salesReportCreditDto.getEntrance_price());

		//店販金額
		salesDailySummaryDto.setStoreSellCreditSales(salesReportCreditDto.getSell_sales());

		//店販客数
		salesDailySummaryDto.setStoreSellCreditCount(salesReportCreditDto.getSell_count());

		//社販金額
		salesDailySummaryDto.setCompanyCreditSales(salesReportCreditDto.getCompany_sales());

		//社販客数
		salesDailySummaryDto.setCompanySalesCreditCount(salesReportCreditDto.getCompany_count());

//		//手数料
//		salesReportCreditDto.getSalSettlementFee();

//		//送料
//		salesReportCreditDto.getSalPostage();

		Thread.sleep(100);

		//金券売上
		SalesReportMoneyTypesDto salesReportTicketDto = this.salesReportMoneyTypesDao.selectTenpoSalesProceedsTicketDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

//		//総売上
//		salesReportTicketDto.getTotal_sales();

//		//総来客数
//		salesReportTicketDto.getTotal_head();

//		//現金売上
//		salesReportTicketDto.getTotal_money();

		//指名技術
		salesDailySummaryDto.setNominateTechTicketSellSales(salesReportTicketDto.getNominate_tech());

		//指名料
		salesDailySummaryDto.setNominateTicketSellSales(salesReportTicketDto.getNominate_price());

		//指名客数
		salesDailySummaryDto.setNominateTechTicketSellCount(salesReportTicketDto.getNominate_count());

		//フリー技術
		salesDailySummaryDto.setFreeTechTicketSellSales(salesReportTicketDto.getFree_tech());

		//フリー客数
		salesDailySummaryDto.setFreeTechTicketSellCount(salesReportTicketDto.getFree_count());

		//入会金
		salesDailySummaryDto.setEntrancePriceTicketSellSales(salesReportTicketDto.getEntrance_price());

		//店販金額
		salesDailySummaryDto.setStoreSellTicketSellSales(salesReportTicketDto.getSell_sales());

		//店販客数
		salesDailySummaryDto.setStoreSellTicketSellCount(salesReportTicketDto.getSell_count());

		//社販金額
		salesDailySummaryDto.setCompanyTicketSellSales(salesReportTicketDto.getCompany_sales());

		//社販客数
		salesDailySummaryDto.setCompanySalesTicketSellCount(salesReportTicketDto.getCompany_count());

		//Thread.sleep(100);

		//店舗ごと日別 割引 取得
		SalesReportDiscountDto salesReportDiscountDto = this.salesReportDiscountDao.selectSalesDiscountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//総割引
		salesDailySummaryDto.setDiscountAll(salesReportDiscountDto.getDiscount_all());

		//総来客数
		salesDailySummaryDto.setDiscountAllCount(salesReportDiscountDto.getTotal_head());

		//一般割引 技術割引
		salesDailySummaryDto.setTechDiscount(salesReportDiscountDto.getDiscount_tech());

		//一般割引 店販割引
		salesDailySummaryDto.setStoreSellDiscount(salesReportDiscountDto.getDiscount_sell());

		//一般割引 チケット割引
		salesDailySummaryDto.setTicketDiscount(salesReportDiscountDto.getDiscount_ticket());

		//一般割引 合計割引
		salesDailySummaryDto.setDiscount(salesReportDiscountDto.getDiscount_total());

		//POSクーポン割引 技術割引
		salesDailySummaryDto.setTechDiscountCoupon(salesReportDiscountDto.getDiscount_coupon_tech());

		//POSクーポン割引 店販割引
		salesDailySummaryDto.setStoreSellDiscountCoupon(salesReportDiscountDto.getDiscount_coupon_sell());

		//POSクーポン割引 チケット割引
		salesDailySummaryDto.setTicketDiscountCoupon(salesReportDiscountDto.getDiscount_coupon_ticket());

		//POSクーポン割引 合計割引
		salesDailySummaryDto.setDiscountCoupon(salesReportDiscountDto.getCoupon_total());

		//ポイント割引 合計割引
		salesDailySummaryDto.setDiscountPoint(salesReportDiscountDto.getUse_point());

		//社販割引 合計割引
		salesDailySummaryDto.setDiscountCompany(salesReportDiscountDto.getDiscount_company());

		// マイレージ割引　合計割引
		salesDailySummaryDto.setDiscountKokyakuMileage(salesReportDiscountDto.getDiscount_kokyaku_mileage());

		Thread.sleep(100);

		//割引
		map = this.salesReportTenpoDao.selectDiscountCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {

			//一般割引 件数
			salesDailySummaryDto.setDiscountCount(map.get("generaldiscountcount"));

			//POSクーポン割引 件数
			salesDailySummaryDto.setDiscountCouponCount(map.get("coupondiscountcount"));

			//ポイント割引 件数
			salesDailySummaryDto.setDiscountPointCount(map.get("pointdiscountcount"));

			//社販割引 件数
			salesDailySummaryDto.setDiscountCompanyCount(map.get("companydiscountcount"));

			// マイレージ割引　件数
			salesDailySummaryDto.setDiscountKokyakuMileageCount(map.get("discountkokyakumileagecount"));

			map.clear();
			map = null;
		}


		//預かり消費税(税率)
		salesDailySummaryDto.setConsumptionTaxRate(this.consumptionTaxRateDao.selectCtrRateByCompanyCdDate(task.getCompanyCd(), tsOpenDate));

		//預かり消費税(金額)
		salesDailySummaryDto.setConsumptionTax(this.salesReportTenpoDao.selectSalesConsumptionTaxDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		// キャンセル数
		salesDailySummaryDto.setCancelCount(this.salesReportTenpoDao.selectReservationCancelCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		// アゲイン数
		salesDailySummaryDto.setAgainCount(this.salesReportTenpoDao.selectSalesAgainCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//非課税商品券売上
		salesDailySummaryDto.setSalesProceedsTaxfree(this.salesReportTenpoDao.selectSaleProceedsTaxfreeDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		//Thread.sleep(100);

		// LiveMembers登録数(日毎、月毎の登録数)
		salesDailySummaryDto.setKokyakuRegistCountOfLm(this.salesReportTenpoDao.selectKokyakuRegistCountOfLm(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		// LiveMembers登録数(累計)
		salesDailySummaryDto.setKokyakuRegistSummaryOfLm(this.salesReportTenpoDao.selectKokyakuRegistSummaryOfLm(task.getCompanyCd(), task.getOfficeCd()));

		// メール登録数(日毎、月毎の登録数)
		salesDailySummaryDto.setMailRegistCount(this.salesReportTenpoDao.selectMailRegistSummary(task.getCompanyCd(), task.getOfficeCd()));

		// メール登録数(累計)
		salesDailySummaryDto.setMailRegistSummary(this.salesReportTenpoDao.selectMailRegistSummary(task.getCompanyCd(), task.getOfficeCd()));

		//Thread.sleep(100);

		//総時間 取得
		Integer staytimetotal = this.salesReportTenpoDao.selectTotalStayTimeByDay(task.getCompanyCd(), task.getOfficeCd(), GrDate.timestampToStr(tsOpenDate,"yyyy-MM-dd"));
		if(staytimetotal == null)staytimetotal = 0;
		salesDailySummaryDto.setStayTimeTotal(staytimetotal);
		//目安時間取得
		Integer staytimestandard = this.salesReportTenpoDao.selectTotalStayTimeStandardByDay(task.getCompanyCd(), task.getOfficeCd(), GrDate.timestampToStr(tsOpenDate,"yyyy-MM-dd"));
		if(staytimestandard == null)staytimestandard = 0;
		salesDailySummaryDto.setStayTimeStandard(staytimestandard);

		Thread.sleep(100);

		//利用コースチケット 名称取得
		List<GoodsDto> courseTicketNameItems = this.salesReportUsedTicketDao.selectSalesUsedCourseTicketName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate);
		// 利用コースチケット
		Long courseUsedPrice = 0L;
//		Long courseUsedHead = 0L;
		List<SalesReportUsedTicketItemDto> courseTicketList = null;
		for( GoodsDto courseDto : courseTicketNameItems) {
			// 店舗ごと日別 コースチケット別 施術時間、利用額、客数 取得
			courseTicketList = this.salesReportUsedTicketDao.selectSalesUsedCourseTicketDays(task.getCompanyCd(), task.getOfficeCd(), courseDto.getGdsGoodsId(), tsOpenDate, tsOpenDate);
			if (courseTicketList != null && courseTicketList.size() > 0 && courseTicketList.get(0).getSale_proceeds() != null) {
				courseUsedPrice += courseTicketList.get(0).getSale_proceeds();
			}
			courseTicketList = null;
			/*
			if(courseTicket == null)continue;
			if(courseTicket.getSale_proceeds() != null)courseUsedPrice += courseTicket.getSale_proceeds();
//			if(courseTicket.getHead_count() != null)courseUsedHead += courseTicket.getHead_count();
			*/
			Thread.sleep(10);
		}


		//利用チャージチケット 名称取得
		List<GoodsDto> chargeTicketNameItems = this.salesReportUsedTicketDao.selectSalesUsedChargeTicketName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate);
		// 利用チャージチケット
		Long chargeUsedPrice = 0L;
//		Long chargeUsedHead = 0L;
		List<SalesReportUsedTicketItemDto> chargeTicketList = null;
		for( GoodsDto chargeDto : chargeTicketNameItems) {
			// 店舗ごと日別 コースチケット別 施術時間、利用額、客数 取得
			chargeTicketList = this.salesReportUsedTicketDao.selectSalesUsedChargeTicketDays(task.getCompanyCd(), task.getOfficeCd(), chargeDto.getGdsGoodsId(), tsOpenDate, tsOpenDate);
			if (chargeTicketList != null && chargeTicketList.size() > 0 && chargeTicketList.get(0).getUsed_price() != null) {
				chargeUsedPrice += chargeTicketList.get(0).getUsed_price();
			}
			chargeTicketList = null;
			/*
			if(chargeTicket == null)continue;
			if(chargeTicket.getUsed_price() != null)chargeUsedPrice += chargeTicket.getUsed_price();
//			if(chargeTicket.getHead_count() != null)chargeUsedHead += chargeTicket.getHead_count();
			*/
			Thread.sleep(10);
		}

		//総利用額
		salesDailySummaryDto.setUseTicket(courseUsedPrice + chargeUsedPrice);
		//総来客数
//		(courseUsedHead + chargeUsedHead);


		//解約料売上(金種別)
		map = this.salesReportTenpoDao.selectCancellationPriceDaysMoneyType(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {
			salesDailySummaryDto.setCancellationPriceCashSales(map.get("cash"));
			salesDailySummaryDto.setCancellationPriceCreditSales(map.get("credit"));
			salesDailySummaryDto.setCancellationPriceTicketSellSales(map.get("ticket"));

			map.clear();
			map = null;
		}

		//チケット販売売上(金種別)
		map = this.salesReportTenpoDao.selectTicketSalesDaysMoneyType(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		if (map != null) {
			salesDailySummaryDto.setTicketCashSales(map.get("cash"));
			salesDailySummaryDto.setTicketCreditSales(map.get("credit"));
			salesDailySummaryDto.setTicketTicketSellSales(map.get("ticket"));

			map.clear();
			map = null;
		}

		Thread.sleep(100);

		salesDailySummaryDto.setTechTicketSellCount(this.salesReportTenpoDao.selectSalesTechHeadCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate));

		salesDailySummaryDto.setRegUser(haUserId);
		salesDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
		salesDailySummaryDto.setUpdUser(haUserId);
		salesDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

		if(isCustomizeExpand(task.getCompanyCd())){
			//エクスパンド帳票
			salesDailySummarySecondDto.setCompanyCd(task.getCompanyCd());
			salesDailySummarySecondDto.setOfficeCd(task.getOfficeCd());
			salesDailySummarySecondDto.setOpenDate(task.getOpenDate());

			map = this.salesReportTenpoDao.selectSalesAmountInsurance(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

			if(map != null) {
				//売上金額[自由]
				salesDailySummarySecondDto.setSalesAmountFree(map.get("salesamountfree"));
				//売上金額[保険]
				salesDailySummarySecondDto.setSalesAmountInsurance(map.get("salesamountinsurance"));
				//売上金額[交通事故(自賠責)]
				salesDailySummarySecondDto.setSalesAmountCali(map.get("salesamountcali"));
				//売上金額[労災]
				salesDailySummarySecondDto.setSalesAmountWorkersAccident(map.get("salesamountworkersaccident"));
				//技術売上金額[自由][現金]
				salesDailySummarySecondDto.setTechSalesAmountFreeCash(map.get("techsalesamountfreecash"));
				//技術売上金額[自由][クレジット]
				salesDailySummarySecondDto.setTechSalesAmountFreeCredit(map.get("techsalesamountfreecredit"));

				map.clear();

			} else {
				//売上金額[自由]
				salesDailySummarySecondDto.setSalesAmountFree(0L);
				//売上金額[保険]
				salesDailySummarySecondDto.setSalesAmountInsurance(0L);
				//売上金額[交通事故(自賠責)]
				salesDailySummarySecondDto.setSalesAmountCali(0L);
				//売上金額[労災]
				salesDailySummarySecondDto.setSalesAmountWorkersAccident(0L);
				//技術売上金額[自由][現金]
				salesDailySummarySecondDto.setTechSalesAmountFreeCash(0L);
				//技術売上金額[自由][クレジット]
				salesDailySummarySecondDto.setTechSalesAmountFreeCredit(0L);
			}

			map = null;

			Thread.sleep(100);

			//店販売上金額[自由][現金] 店販売上金額[自由][クレジット]取得
			Map<String, Long> storeMap = this.salesReportTenpoDao.selectSalesStoreCashCredit(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

			if(storeMap != null) {
				//店販売上金額[自由][現金]
				salesDailySummarySecondDto.setStoreSellSalesAmountFreeCash(storeMap.get("sadsaleproceedscash"));
				//店販売上金額[自由][クレジット]
				salesDailySummarySecondDto.setStoreSellSalesAmountFreeCredit(storeMap.get("sadsaleproceedscredit"));

				storeMap.clear();
			} else {
				//店販売上金額[自由][現金]
				salesDailySummarySecondDto.setStoreSellSalesAmountFreeCash(0L);
				//店販売上金額[自由][クレジット]
				salesDailySummarySecondDto.setStoreSellSalesAmountFreeCredit(0L);
			}

			storeMap = null;

			Thread.sleep(100);

			//売上金額[新患][再診/再来][コースチケット購入][現金]・[クレジット] 取得
			map = this.salesReportTenpoDao.selectSalesAmountNewDiseaseCourseTicketsCash(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate);

			if(map != null) {
				//売上金額[新患][コースチケット購入][現金]
				salesDailySummarySecondDto.setSalesAmountNewDiseaseCourseTicketsCash(map.get("salesamountnewdiseasecourseticketscash"));
				//売上金額[再来][コースチケット購入][現金]
				salesDailySummarySecondDto.setSalesAmountRepeatedCourseTicketsCash(map.get("salesamountrepeatedcourseticketscash"));
				////売上金額[再診][コースチケット購入][現金]
				salesDailySummarySecondDto.setSalesAmountAgainCourseTicketsCash(map.get("salesamountagaincourseticketscash"));
				//売上金額[新患][コースチケット購入][クレジット]
				salesDailySummarySecondDto.setSalesAmountNewDiseaseCourseTicketsCredit(map.get("salesamountnewdiseasecourseticketscredit"));
				//売上金額[再来][コースチケット購入][クレジット]
				salesDailySummarySecondDto.setSalesAmountRepeatedCourseTicketsCredit(map.get("salesamountrepeatedcourseticketscredit"));
				//売上金額[再診][コースチケット購入][クレジット]
				salesDailySummarySecondDto.setSalesAmountAgainCourseTicketsCredit(map.get("salesamountagaincourseticketscredit"));

				map.clear();
			} else {
				//売上金額[新患][コースチケット購入][現金]
				salesDailySummarySecondDto.setSalesAmountNewDiseaseCourseTicketsCash(0L);
				//売上金額[再来][コースチケット購入][現金]
				salesDailySummarySecondDto.setSalesAmountRepeatedCourseTicketsCash(0L);
				////売上金額[再診][コースチケット購入][現金]
				salesDailySummarySecondDto.setSalesAmountAgainCourseTicketsCash(0L);
				//売上金額[新患][コースチケット購入][クレジット]
				salesDailySummarySecondDto.setSalesAmountNewDiseaseCourseTicketsCredit(0L);
				//売上金額[再来][コースチケット購入][クレジット]
				salesDailySummarySecondDto.setSalesAmountRepeatedCourseTicketsCredit(0L);
				//売上金額[再診][コースチケット購入][クレジット]
				salesDailySummarySecondDto.setSalesAmountAgainCourseTicketsCredit(0L);
			}

			map = null;

			Thread.sleep(100);

			//来店客数 取得
			map = this.salesReportTenpoDao.selectVisitorCountUnique(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate(), null);

			if(map != null) {
				//来店客数[ユニーク]
				salesDailySummarySecondDto.setVisitorCountUnique(map.get("visitorcountunique"));
				//来店客数[男性]
				salesDailySummarySecondDto.setVisitorCountMale(map.get("visitorcountmale"));
				//来店客数[女性]
				salesDailySummarySecondDto.setVisitorCountFemale(map.get("visitorcountfemale"));
				//来店客数[自由]
				salesDailySummarySecondDto.setVisitorCountFree(map.get("visitorcountfree"));
				//来店客数[保険]
				salesDailySummarySecondDto.setVisitorCountInsurance(map.get("visitorcountinsurance"));
				//来店客数[交通事故(自賠責)]
				salesDailySummarySecondDto.setVisitorCountCali(map.get("visitorcountcali"));
				//来店客数[労災]
				salesDailySummarySecondDto.setVisitorCountWorkersAccident(map.get("visitorcountworkersaccident"));
				//来店客数[交通事故(自賠責)][新患]
				salesDailySummarySecondDto.setVisitorCountCaliNewDisease(map.get("visitorcountcalinewdisease"));
				//来店客数[交通事故(自賠責)以外][新患]
				salesDailySummarySecondDto.setVisitorCountCaliOtherNewDisease(map.get("visitorcountcaliothernewdisease"));
				//来店客数[新患]
				salesDailySummarySecondDto.setVisitorCountNewDisease(map.get("visitorcountnewdisease"));
				//来店客数[新患][コースチケット購入]
				salesDailySummarySecondDto.setVisitorCountNewDiseaseCourseTickets(map.get("visitorcountnewdiseasecoursetickets"));
				//来店客数[新患][コースチケット購入][MAX]
				salesDailySummarySecondDto.setVisitorCountNewDiseaseCourseTicketsMax(map.get("visitorcountnewdiseasecourseticketsmax"));
				//来店客数[再診・再来]
				salesDailySummarySecondDto.setVisitorCountRepeatedAgain(map.get("visitorcountrepeatedagain"));
				//来店客数[交通事故(自賠責)・労災]
				salesDailySummarySecondDto.setVisitorCountCaliWorkersAccident(map.get("visitorcountcaliworkersaccident"));
				//来店客数[交通事故(自賠責)・労災][新患]
				salesDailySummarySecondDto.setVisitorCountCaliWorkersAccidentNewDisease(map.get("visitorcountcaliworkersaccidentnewdisease"));
				//来店客数[交通事故(自賠責)・労災][再診・再来]
				salesDailySummarySecondDto.setVisitorCountCaliWorkersAccidentRepeatedAgain(map.get("visitorcountcaliworkersaccidentrepeatedagain"));

				map.clear();
			} else {
				//来店客数[ユニーク]
				salesDailySummarySecondDto.setVisitorCountUnique(0L);
				//来店客数[男性]
				salesDailySummarySecondDto.setVisitorCountMale(0L);
				//来店客数[女性]
				salesDailySummarySecondDto.setVisitorCountFemale(0L);
				//来店客数[自由]
				salesDailySummarySecondDto.setVisitorCountFree(0L);
				//来店客数[保険]
				salesDailySummarySecondDto.setVisitorCountInsurance(0L);
				//来店客数[交通事故(自賠責)]
				salesDailySummarySecondDto.setVisitorCountCali(0L);
				//来店客数[労災]
				salesDailySummarySecondDto.setVisitorCountWorkersAccident(0L);
				//来店客数[交通事故(自賠責)][新患]
				salesDailySummarySecondDto.setVisitorCountCaliNewDisease(0L);
				//来店客数[交通事故(自賠責)以外][新患]
				salesDailySummarySecondDto.setVisitorCountCaliOtherNewDisease(0L);
				//来店客数[新患]
				salesDailySummarySecondDto.setVisitorCountNewDisease(0L);
				//来店客数[新患][コースチケット購入]
				salesDailySummarySecondDto.setVisitorCountNewDiseaseCourseTickets(0L);
				//来店客数[新患][コースチケット購入][MAX]
				salesDailySummarySecondDto.setVisitorCountNewDiseaseCourseTicketsMax(0L);
				//来店客数[再診・再来]
				salesDailySummarySecondDto.setVisitorCountRepeatedAgain(0L);
				//来店客数[交通事故(自賠責)・労災]
				salesDailySummarySecondDto.setVisitorCountCaliWorkersAccident(0L);
				//来店客数[交通事故(自賠責)・労災][新患]
				salesDailySummarySecondDto.setVisitorCountCaliWorkersAccidentNewDisease(0L);
				//来店客数[交通事故(自賠責)・労災][再診・再来]
				salesDailySummarySecondDto.setVisitorCountCaliWorkersAccidentRepeatedAgain(0L);
			}

			map = null;

			Thread.sleep(100);

			// 来店客数[交通事故(自賠責)以外]および売上金額[交通事故(自賠責)以外] 取得
			map = this.salesReportTenpoDao.selectVisitorCountCaliOther(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

			if (map != null) {
				//来店客数[交通事故(自賠責)以外]
				salesDailySummarySecondDto.setVisitorCountCaliOther(map.get("visitorcountcaliother"));
				//売上金額[交通事故(自賠責)以外]
				salesDailySummarySecondDto.setSalesAmountCaliOther(map.get("salesamountcaliother"));

				map.clear();
			} else {
				//来店客数[交通事故(自賠責)以外]
				salesDailySummarySecondDto.setVisitorCountCaliOther(0L);
				//売上金額[交通事故(自賠責)以外]
				salesDailySummarySecondDto.setSalesAmountCaliOther(0L);
			}

			map = null;

			Thread.sleep(100);

			//売上金額[新患][コースチケット購入][現金]・[クレジット] 取得
			map = this.salesReportTenpoDao.selectSalesAmountCaliOtherNewDiseaseCourseTickets(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

			if(map != null) {
				//売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
				salesDailySummarySecondDto.setSalesAmountCaliOtherNewDiseaseCourseTickets(map.get("salesamountcaliothernewdiseasecoursetickets"));
				//来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
				salesDailySummarySecondDto.setVisitorCountCaliOtherNewDiseaseCourseTickets(map.get("visitorcountcaliothernewdiseasecoursetickets"));

				map.clear();
			} else {
				//売上金額[交通事故(自賠責)以外][新患][コースチケット購入]
				salesDailySummarySecondDto.setSalesAmountCaliOtherNewDiseaseCourseTickets(0L);
				//来店客数[交通事故(自賠責)以外][新患][コースチケット購入]
				salesDailySummarySecondDto.setVisitorCountCaliOtherNewDiseaseCourseTickets(0L);
			}

			map = null;

			Thread.sleep(100);

			//来店客数[新患][AM][PM] 取得
			map = this.salesReportTenpoDao.selectVisitorCountNewDiseaseAmPm(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

			if(map != null) {
				//来店客数[新患][AM]
				salesDailySummarySecondDto.setVisitorCountNewDiseaseAm(map.get("visitorcountnewdiseaseam"));
				//来店客数[新患][PM]
				salesDailySummarySecondDto.setVisitorCountNewDiseasePm(map.get("visitorcountnewdiseasepm"));

				map.clear();
			} else {
				//来店客数[新患][AM]
				salesDailySummarySecondDto.setVisitorCountNewDiseaseAm(0L);
				//来店客数[新患][PM]
				salesDailySummarySecondDto.setVisitorCountNewDiseasePm(0L);
			}

			map = null;

			Thread.sleep(100);

			//2回目数[新患]
			salesDailySummarySecondDto.setSecondCountNewDisease(0L);
			//2回目数[再診・再来]
			salesDailySummarySecondDto.setSecondCountRepeatedAgain(0L);

			salesDailySummarySecondDto.setRegUser(haUserId);
			salesDailySummarySecondDto.setRegDate(GrDate.getSysTimestamp());
			salesDailySummarySecondDto.setUpdUser(haUserId);
			salesDailySummarySecondDto.setTimeStamp(GrDate.getSysTimestamp());

			this.salesDailySummarySecondDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

			Thread.sleep(100);

			this.salesDailySummarySecondDao.insert(salesDailySummarySecondDto);

			Thread.sleep(100);

			// リピート客数の更新処理
			// 当月分
			String monthStartDate  = task.getOpenDate().substring(0, 6) + "01";
			String monthEndDate    = createMonthEndDate(monthStartDate);
			String repeatLimitDate = createRepeatLimitDate(monthEndDate);
			this.salesDailySummarySecondDao.updateRepeaterCountZero(task.getCompanyCd(), task.getOfficeCd(), monthStartDate, monthEndDate, false);
			this.salesDailySummarySecondDao.updateRepeaterCount(task.getCompanyCd(), task.getOfficeCd(), monthStartDate, monthEndDate, repeatLimitDate, false);

			Thread.sleep(100);

			// 前月分
			String prevMonthStartDate  = GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3(monthStartDate, "yyyyMMdd"), -1), "yyyyMMdd");
			String prevMonthEndDate    = createMonthEndDate(prevMonthStartDate);
			String prevRepeatLimitDate = createRepeatLimitDate(prevMonthEndDate);
			this.salesDailySummarySecondDao.updateRepeaterCountZero(task.getCompanyCd(), task.getOfficeCd(), prevMonthStartDate, prevMonthEndDate, false);
			this.salesDailySummarySecondDao.updateRepeaterCount(task.getCompanyCd(), task.getOfficeCd(), prevMonthStartDate, prevMonthEndDate, prevRepeatLimitDate, false);
			Thread.sleep(100);
		}

		this.salesDailySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		//Thread.sleep(100);

		this.salesDailySummaryDao.insert(salesDailySummaryDto);

		Thread.sleep(100);

	}

	/**
	 * 日別商品グループ売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createSalesGroupDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		this.salesGroupDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<GoodsGroupDto> goodsGroupDtoList = this.salesReportTenpoDao.selectGoodsGroupName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		Map<String, Long> map = null;

		SalesGroupDailySummaryDto salesGroupDailySummaryDto = null;
		for(GoodsGroupDto gdsGroupDto : goodsGroupDtoList) {

			salesGroupDailySummaryDto = new SalesGroupDailySummaryDto();

			salesGroupDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesGroupDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesGroupDailySummaryDto.setOpenDate(task.getOpenDate());

			//商品グループID
			salesGroupDailySummaryDto.setGoodsGroup(gdsGroupDto.getGoodsGroup());

			//商品グループ名
			salesGroupDailySummaryDto.setSellGroupName(gdsGroupDto.getGoodsGroupName());


			//商品グループ客数
			salesGroupDailySummaryDto.setSellGroupCount(0L);
			//商品グループ組数
			salesGroupDailySummaryDto.setSellGroupKumiCount(0L);
			map = this.salesReportTenpoDao.selectSalesMapGroupSalesDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsGroupDto.getGoodsGroup());
			if (map != null) {
				//客数
				if (map.get("groupsalescnt") != null) {
					salesGroupDailySummaryDto.setSellGroupCount(map.get("groupsalescnt"));
				}

				//組数
				if (map.get("groupsaleskumicnt") != null) {
					salesGroupDailySummaryDto.setSellGroupKumiCount(map.get("groupsaleskumicnt"));
				}
				map.clear();
				map = null;
			}

			//商品グループ金額
			salesGroupDailySummaryDto.setSellGroupSales(0L);
			//商品グループ金額消費税
			salesGroupDailySummaryDto.setSellGroupSalesTax(0);
			map = this.salesReportTenpoDao.selectSalesDetailsMapGroupSalesDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsGroupDto.getGoodsGroup());
			if (map != null) {
				if (map.get("groupsales") != null) {
					salesGroupDailySummaryDto.setSellGroupSales(map.get("groupsales"));
				}
				if (map.get("groupsalestax") != null) {
					salesGroupDailySummaryDto.setSellGroupSalesTax(new Integer((map.get("groupsalestax")).toString()));
				}

				map.clear();
				map = null;
			}

			//商品グループチャージチケット利用額
			salesGroupDailySummaryDto.setSellGroupChargeTicketsUsed(this.salesReportTenpoDao.selectGroupChargeTicketsUsedDays(task.getCompanyCd(), task.getOfficeCd(), GrDate.timestampToDate(tsOpenDate), gdsGroupDto.getGoodsGroup()));

			//商品グループコースチケット利用額
			salesGroupDailySummaryDto.setSellGroupCourseTicketsUsed(this.salesReportTenpoDao.selectCouseUsedSalesDaysByGoodsGroup(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsGroupDto.getGoodsGroup()));

			salesGroupDailySummaryDto.setRegUser(haUserId);
			salesGroupDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesGroupDailySummaryDto.setUpdUser(haUserId);
			salesGroupDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesGroupDailySummaryDao.insert(salesGroupDailySummaryDto);
			salesGroupDailySummaryDto = null;

			Thread.sleep(10);

		}
		goodsGroupDtoList.clear();
		goodsGroupDtoList = null;

	}

	/**
	 * 日別税率グループ売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createSalesTaxDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		this.salesTaxDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<Map<String, Object>> taxGroupList = this.salesReportTenpoDao.selectConsumptionTaxItems(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		for(Map<String, Object> taxGroup : taxGroupList) {
			SalesTaxDailySummaryDto salesTaxDailySummaryDto = null;

			salesTaxDailySummaryDto = new SalesTaxDailySummaryDto();

			salesTaxDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesTaxDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesTaxDailySummaryDto.setOpenDate(task.getOpenDate());

			//税率
			salesTaxDailySummaryDto.setTaxRate((Float)taxGroup.get("taxrate"));

			// 日/月別税込額
			salesTaxDailySummaryDto.setTaxRateSales((Long)taxGroup.get("taxratesales"));
			// 日/月別税金額
			salesTaxDailySummaryDto.setTaxRateTax((Long)taxGroup.get("taxratetax"));
			// 日/月別税抜額
			salesTaxDailySummaryDto.setTaxRateNoTaxSales((Long)taxGroup.get("taxratenotaxsales"));

			salesTaxDailySummaryDto.setRegUser(haUserId);
			salesTaxDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesTaxDailySummaryDto.setUpdUser(haUserId);
			salesTaxDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesTaxDailySummaryDao.insert(salesTaxDailySummaryDto);
			salesTaxDailySummaryDto = null;

			Thread.sleep(10);
		}

		taxGroupList.clear();
		taxGroupList = null;

	}

	/**
	 * 日別販売チケット集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesTicketDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesTicketDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<GoodsDto> goodsDtoList = this.salesReportTenpoDao.selectTicketName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		//チケット売上、チケット売上消費税
		List<SalesTicketDailySummaryDto> ticketSalesGoodsTaxList = this.salesTicketDailySummaryDao.selectTicketSalesGoodsTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//チケット販売売上(金種別)
		List<SalesTicketDailySummaryDto> ticketSalesGoodsMoneyTypeList = this.salesTicketDailySummaryDao.selectTicketSalesGoodsMoneyType(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//新規客売上、リピート客売上
		List<SalesTicketDailySummaryDto> ticketSalesGoodsRepeatList = this.salesTicketDailySummaryDao.selectTicketSalesGoodsRepeat(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//性別売上
		List<SalesTicketDailySummaryDto> ticketSalesGoodsSexList = this.salesTicketDailySummaryDao.selectTicketSalesGoodsSex(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//性別不明客(売上)
		List<SalesTicketDailySummaryDto> ticketSalesGoodsSexOtherList = this.salesTicketDailySummaryDao.selectTicketSalesGoodsSexOther(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		SalesTicketDailySummaryDto salesTicketDailySummaryDto = null;
		for(GoodsDto gdsDto : goodsDtoList) {

			salesTicketDailySummaryDto = new SalesTicketDailySummaryDto();

			salesTicketDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesTicketDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesTicketDailySummaryDto.setOpenDate(task.getOpenDate());

			//商品ID
			salesTicketDailySummaryDto.setGoodsId(gdsDto.getGdsGoodsId());

			//商品グループID
			salesTicketDailySummaryDto.setGoodsGroup(gdsDto.getGdsGoodsGroup());

			//チケット名
			salesTicketDailySummaryDto.setSellTicketName(gdsDto.getGdsGoodsName());

			//チケット売上、チケット売上消費税
			salesTicketDailySummaryDto.setSellTicketSales(0L);
			salesTicketDailySummaryDto.setSellTicketSalesTax(0);

			for(SalesTicketDailySummaryDto ticketSalesGoodsTax : ticketSalesGoodsTaxList) {
				if(gdsDto.getGdsGoodsId().equals(ticketSalesGoodsTax.getGoodsId())) {

					//チケット売上
					salesTicketDailySummaryDto.setSellTicketSales(ticketSalesGoodsTax.getSellTicketSales());

					//チケット売上消費税
					salesTicketDailySummaryDto.setSellTicketSalesTax(ticketSalesGoodsTax.getSellTicketSalesTax());

					break;
				}
			}

			//チケット販売売上(金種別)
			salesTicketDailySummaryDto.setCashSales(0L);
			salesTicketDailySummaryDto.setCreditSales(0L);
			salesTicketDailySummaryDto.setTicketSellSales(0L);

			for(SalesTicketDailySummaryDto ticketSalesGoodsMoneyType : ticketSalesGoodsMoneyTypeList) {
				if(gdsDto.getGdsGoodsId().equals(ticketSalesGoodsMoneyType.getGoodsId())) {

					//現金売上
					salesTicketDailySummaryDto.setCashSales(ticketSalesGoodsMoneyType.getCashSales());
					//クレジット売上
					salesTicketDailySummaryDto.setCreditSales(ticketSalesGoodsMoneyType.getCreditSales());
					//商品券売上
					salesTicketDailySummaryDto.setTicketSellSales(ticketSalesGoodsMoneyType.getTicketSellSales());

					break;
				}
			}

			//新規客売上、リピート客売上
			salesTicketDailySummaryDto.setNewCustomertSales(0L);
			salesTicketDailySummaryDto.setRepeatCustomertSales(0L);

			for(SalesTicketDailySummaryDto ticketSalesGoodsRepeat : ticketSalesGoodsRepeatList) {
				if(gdsDto.getGdsGoodsId().equals(ticketSalesGoodsRepeat.getGoodsId())) {

					//新規客売上
					salesTicketDailySummaryDto.setNewCustomertSales(ticketSalesGoodsRepeat.getNewCustomertSales());
					//リピート客売上
					salesTicketDailySummaryDto.setRepeatCustomertSales(ticketSalesGoodsRepeat.getRepeatCustomertSales());

					break;
				}
			}

			//性別売上
			salesTicketDailySummaryDto.setSexFemaleSales(0L);
			salesTicketDailySummaryDto.setSexManSales(0L);

			for(SalesTicketDailySummaryDto ticketSalesGoodsSex : ticketSalesGoodsSexList) {
				if(gdsDto.getGdsGoodsId().equals(ticketSalesGoodsSex.getGoodsId())) {

					//女性客(売上)
					salesTicketDailySummaryDto.setSexFemaleSales(ticketSalesGoodsSex.getSexFemaleSales());

					//男性客(売上)
					salesTicketDailySummaryDto.setSexManSales(ticketSalesGoodsSex.getSexManSales());

					break;
				}
			}

			//性別不明客(売上)
			salesTicketDailySummaryDto.setSexOtherSales(0L);

			for(SalesTicketDailySummaryDto ticketSalesGoodsSexOther : ticketSalesGoodsSexOtherList) {
				if(gdsDto.getGdsGoodsId().equals(ticketSalesGoodsSexOther.getGoodsId())) {

					//性別不明客(売上)
					salesTicketDailySummaryDto.setSexOtherSales(ticketSalesGoodsSexOther.getSexOtherSales());

					break;
				}
			}

			salesTicketDailySummaryDto.setRegUser(haUserId);
			salesTicketDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesTicketDailySummaryDto.setUpdUser(haUserId);
			salesTicketDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesTicketDailySummaryDao.insert(salesTicketDailySummaryDto);
			salesTicketDailySummaryDto = null;

			Thread.yield();

		}
		goodsDtoList.clear();
		goodsDtoList = null;

	}

	/**
	 * 日別消化チケット集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesTicketUsedDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesTicketUsedDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<GoodsDto> courseTicketDtoList = this.salesReportTenpoDao.selectCourseTicketsName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		SalesTicketUsedDailySummaryDto salesTicketUsedDailySummaryDto = null;
		for(GoodsDto gdsDto : courseTicketDtoList) {

			salesTicketUsedDailySummaryDto = new SalesTicketUsedDailySummaryDto();

			salesTicketUsedDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesTicketUsedDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesTicketUsedDailySummaryDto.setOpenDate(task.getOpenDate());

			//商品ID
			salesTicketUsedDailySummaryDto.setGoodsId(gdsDto.getGdsGoodsId());

			//商品グループID
			salesTicketUsedDailySummaryDto.setGoodsGroup(gdsDto.getGdsGoodsGroup());

			//チケット名
			salesTicketUsedDailySummaryDto.setSellTicketName(gdsDto.getGdsGoodsName());

			//利用件数
			salesTicketUsedDailySummaryDto.setUsedTicketCount(this.salesReportTenpoDao.selectCouseUsedCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsDto.getGdsGoodsId()));

			//利用額
			salesTicketUsedDailySummaryDto.setUsedTicketPrice(this.salesReportTenpoDao.selectCouseUsedSalesDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsDto.getGdsGoodsId()));

//			//未消化残高
//			salesTicketUsedDailySummaryDto.setUsedTicketReceivable(this.salesReportTenpoDao.selectCouseRemainingDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsDto.getGdsGoodsId()));

			salesTicketUsedDailySummaryDto.setRegUser(haUserId);
			salesTicketUsedDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesTicketUsedDailySummaryDto.setUpdUser(haUserId);
			salesTicketUsedDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesTicketUsedDailySummaryDao.insert(salesTicketUsedDailySummaryDto);
			salesTicketUsedDailySummaryDto = null;

			Thread.sleep(10);

		}
		courseTicketDtoList.clear();
		courseTicketDtoList = null;

	}

	/**
	 * 日別商品グループ社販売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesCompanyGroupDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesCompanyGroupDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<GoodsGroupDto> goodsGroupDtoList = this.salesReportTenpoDao.selectGoodsGroupName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		Map<String, Long> map = null;

		SalesCompanyGroupDailySummaryDto salesCompanyGroupDailySummaryDto = null;
		for(GoodsGroupDto gdsGroupDto : goodsGroupDtoList) {

			salesCompanyGroupDailySummaryDto = new SalesCompanyGroupDailySummaryDto();

			salesCompanyGroupDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesCompanyGroupDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesCompanyGroupDailySummaryDto.setOpenDate(task.getOpenDate());

			//商品グループID
			salesCompanyGroupDailySummaryDto.setGoodsGroup(gdsGroupDto.getGoodsGroup());

			//商品グループ名
			salesCompanyGroupDailySummaryDto.setSellGroupName(gdsGroupDto.getGoodsGroupName());

			map = this.salesReportTenpoDao.selectGroupCompanySalesDaysTax(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsGroupDto.getGoodsGroup());
			if (map != null) {

				//商品グループ金額
				salesCompanyGroupDailySummaryDto.setSellGroupSales(map.get("groupsales"));

				//商品グループ金額消費税
				if (map.get("groupsalestax") != null) {
					salesCompanyGroupDailySummaryDto.setSellGroupSalesTax(map.get("groupsalestax").intValue());
				}

				map.clear();
				map = null;
			}

			salesCompanyGroupDailySummaryDto.setRegUser(haUserId);
			salesCompanyGroupDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesCompanyGroupDailySummaryDto.setUpdUser(haUserId);
			salesCompanyGroupDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesCompanyGroupDailySummaryDao.insert(salesCompanyGroupDailySummaryDto);
			salesCompanyGroupDailySummaryDto = null;

			Thread.sleep(10);
		}
		goodsGroupDtoList.clear();
		goodsGroupDtoList = null;

	}

	/**
	 * 日別クレジット・電子マネー売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesCardTypeDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesCardTypeDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<SalesCreditDto> salesCreditDtoList = this.salesReportTenpoDao.selectSalesCreditName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		SalesCardTypeDailySummaryDto salesCardTypeDailySummaryDto = null;
		for(SalesCreditDto creditDto : salesCreditDtoList) {

			salesCardTypeDailySummaryDto = new SalesCardTypeDailySummaryDto();

			salesCardTypeDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesCardTypeDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesCardTypeDailySummaryDto.setOpenDate(task.getOpenDate());

			//カード種類コード
			salesCardTypeDailySummaryDto.setCardTypeCd(creditDto.getCardTypeCd().toString());

			//カード名
			salesCardTypeDailySummaryDto.setUsedCardName(creditDto.getCardName());

			//利用件数
			salesCardTypeDailySummaryDto.setUsedCardCount(this.salesReportTenpoDao.selectSalesCreditCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, creditDto.getCardTypeCd()));

			//利用額
			salesCardTypeDailySummaryDto.setUsedCardPrice(this.salesReportTenpoDao.selectSalesCreditDipositDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, creditDto.getCardTypeCd()));

			salesCardTypeDailySummaryDto.setRegUser(haUserId);
			salesCardTypeDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesCardTypeDailySummaryDto.setUpdUser(haUserId);
			salesCardTypeDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesCardTypeDailySummaryDao.insert(salesCardTypeDailySummaryDto);
			salesCardTypeDailySummaryDto = null;

			Thread.sleep(10);

		}
		salesCreditDtoList.clear();
		salesCreditDtoList = null;

	}

	/**
	 * 預り商品券集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesTicketTypeDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesTicketTypeDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<SalesTicketDto> salesTicketDtoList = this.salesReportTenpoDao.selectSalesTicketName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		SalesTicketTypeDailySummaryDto salesTicketTypeDailySummaryDto = null;
		for(SalesTicketDto ticketDto : salesTicketDtoList) {

			salesTicketTypeDailySummaryDto = new SalesTicketTypeDailySummaryDto();

			salesTicketTypeDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesTicketTypeDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesTicketTypeDailySummaryDto.setOpenDate(task.getOpenDate());

			//カード種類コード
			salesTicketTypeDailySummaryDto.setTicketTypeCd(ticketDto.getTicketTypeCd().toString());

			//カード名
			salesTicketTypeDailySummaryDto.setUsedTicketName(ticketDto.getTicketName());

			//利用件数
			salesTicketTypeDailySummaryDto.setUsedTicketCount(this.salesReportTenpoDao.selectSalesTicketCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, ticketDto.getTicketTypeCd()));

			//利用額
			salesTicketTypeDailySummaryDto.setUsedTicketPrice(this.salesReportTenpoDao.selectSalesTicketDipositDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, ticketDto.getTicketTypeCd()));

			salesTicketTypeDailySummaryDto.setRegUser(haUserId);
			salesTicketTypeDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesTicketTypeDailySummaryDto.setUpdUser(haUserId);
			salesTicketTypeDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesTicketTypeDailySummaryDao.insert(salesTicketTypeDailySummaryDto);
			salesTicketTypeDailySummaryDto = null;

			Thread.sleep(10);

		}
		salesTicketDtoList.clear();
		salesTicketDtoList = null;

	}

	/**
	 * 日別アプローチ集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesApproachTypeDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesApproachTypeDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<GoodsDto> approachDtoList = this.salesReportTenpoDao.selectApproachGoodsName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		Map<String, Long> map = null;

		SalesApproachTypeDailySummaryDto salesApproachTypeDailySummaryDto = null;
		for(GoodsDto gdsDto : approachDtoList) {

			salesApproachTypeDailySummaryDto = new SalesApproachTypeDailySummaryDto();

			salesApproachTypeDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesApproachTypeDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesApproachTypeDailySummaryDto.setOpenDate(task.getOpenDate());

			//アプローチ商品ID
			salesApproachTypeDailySummaryDto.setApproachGoodsId(gdsDto.getGdsGoodsId());

			//商品名
			salesApproachTypeDailySummaryDto.setGoodsName(gdsDto.getGdsGoodsName());

			map = this.salesReportTenpoDao.selectApproachCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsDto.getGdsGoodsId());
			if (map != null) {

				//アプローチ件数
				salesApproachTypeDailySummaryDto.setApproachCount(map.get("approachcount"));

				//成約件数
				salesApproachTypeDailySummaryDto.setContractsCount(map.get("approachcontractscount"));

				//未成約件数
				salesApproachTypeDailySummaryDto.setNotContractsCount(map.get("approachnotcontractscount"));

				map.clear();
				map = null;
			}

			salesApproachTypeDailySummaryDto.setRegUser(haUserId);
			salesApproachTypeDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesApproachTypeDailySummaryDto.setUpdUser(haUserId);
			salesApproachTypeDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesApproachTypeDailySummaryDao.insert(salesApproachTypeDailySummaryDto);
			salesApproachTypeDailySummaryDto = null;

			Thread.sleep(10);

		}
		approachDtoList.clear();
		approachDtoList = null;

	}

	/**
	 * 日別チケット期限切れ集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesTicketExpirationDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesTicketExpirationDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<GoodsDto> courseLimitDtoList = this.salesReportTenpoDao.selectCourseTimeLimitName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		SalesTicketExpirationDailySummaryDto salesTicketExpirationDailySummaryDto = null;
		for(GoodsDto gdsDto : courseLimitDtoList) {

			salesTicketExpirationDailySummaryDto = new SalesTicketExpirationDailySummaryDto();

			salesTicketExpirationDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesTicketExpirationDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesTicketExpirationDailySummaryDto.setOpenDate(task.getOpenDate());

			//商品ID
			salesTicketExpirationDailySummaryDto.setGoodsId(gdsDto.getGdsGoodsId());

			//チケット名
			salesTicketExpirationDailySummaryDto.setSellTicketName(gdsDto.getGdsGoodsName());

			//期限切れ額
			salesTicketExpirationDailySummaryDto.setExpirationValue(this.salesReportTenpoDao.selectCouseTimeLimitPriceDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsDto.getGdsGoodsId()).intValue());

			//期限切れ件数
			salesTicketExpirationDailySummaryDto.setExpirationCount(this.salesReportTenpoDao.selectCouseTimeLimitCountDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, gdsDto.getGdsGoodsId()).intValue());

			salesTicketExpirationDailySummaryDto.setRegUser(haUserId);
			salesTicketExpirationDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesTicketExpirationDailySummaryDto.setUpdUser(haUserId);
			salesTicketExpirationDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesTicketExpirationDailySummaryDao.insert(salesTicketExpirationDailySummaryDto);
			salesTicketExpirationDailySummaryDto = null;

			Thread.sleep(10);

		}
		courseLimitDtoList.clear();
		courseLimitDtoList = null;

	}

	/**
	 * 日別特別割引集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesSpecialDiscountDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesSpecialDiscountDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<SpecialDiscountDto> salSpDiscountList = this.salesReportTenpoDao.selectSalesSpecialDiscountName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		Map<String, Object> map = null;

		SalesSpecialDiscountDailySummaryDto salesSpecialDiscountDailySummaryDto = null;
		for(SpecialDiscountDto spdDto : salSpDiscountList) {

			salesSpecialDiscountDailySummaryDto = new SalesSpecialDiscountDailySummaryDto();

			salesSpecialDiscountDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesSpecialDiscountDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesSpecialDiscountDailySummaryDto.setOpenDate(task.getOpenDate());

			//特別割引名目ID
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountId(spdDto.getSpecialDiscountId());

			//特別割引名目
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountName(spdDto.getSpecialDiscountName());

			//特別割引範囲
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountRange(HmConst.SPECIAL_DISCOUNT_RANGE_BY_TOTAL);//範囲は変更される恐れがあるので、固定で入れる

			//表示順序
			salesSpecialDiscountDailySummaryDto.setDispOrder(spdDto.getDispOrder());

			map = this.salesSpecialDiscountDailySummaryDao.selectSalesSpecialDiscountDailySummaryTotal(spdDto.getSpecialDiscountId());
			if (map != null) {

				//割引件数
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountCount(Long.parseLong(String.valueOf(map.get("specialdiscountcount"))));

				//割引額
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountPrice(Long.parseLong(String.valueOf(map.get("specialdiscountprice"))));

				map.clear();
				map = null;
			}

			//技術割引額
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountTechPrice(0L);
			//店販割引額
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountStoreSellPrice(0L);
			//チケット割引額
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountTicketPrice(0L);

			salesSpecialDiscountDailySummaryDto.setRegUser(haUserId);
			salesSpecialDiscountDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesSpecialDiscountDailySummaryDto.setUpdUser(haUserId);
			salesSpecialDiscountDailySummaryDto.setUpdDate(GrDate.getSysTimestamp());

			this.salesSpecialDiscountDailySummaryDao.insert(salesSpecialDiscountDailySummaryDto);
			salesSpecialDiscountDailySummaryDto = null;

			Thread.sleep(10);

		}
		salSpDiscountList.clear();
		salSpDiscountList = null;

		salSpDiscountList = this.salesReportTenpoDao.selectSalesDetailsSpecialDiscountName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		Thread.sleep(100);

		map = null;

		for(SpecialDiscountDto spdDto : salSpDiscountList) {

			salesSpecialDiscountDailySummaryDto = new SalesSpecialDiscountDailySummaryDto();

			salesSpecialDiscountDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesSpecialDiscountDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesSpecialDiscountDailySummaryDto.setOpenDate(task.getOpenDate());

			//特別割引名目ID
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountId(spdDto.getSpecialDiscountId());

			//特別割引名目
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountName(spdDto.getSpecialDiscountName());

			//特別割引範囲
			salesSpecialDiscountDailySummaryDto.setSpecialDiscountRange(HmConst.SPECIAL_DISCOUNT_RANGE_BY_GOODS);//範囲は変更される恐れがあるので、固定で入れる

			//表示順序
			salesSpecialDiscountDailySummaryDto.setDispOrder(spdDto.getDispOrder());

			map = this.salesSpecialDiscountDailySummaryDao.selectSalesSpecialDiscountDailySummaryGoods(spdDto.getSpecialDiscountId());
			if (map != null) {

				//割引件数
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountCount(Long.parseLong(String.valueOf(map.get("specialdiscountcount"))));

				//割引額
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountPrice(Long.parseLong(String.valueOf(map.get("specialdiscountprice"))));

				//技術割引額
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountTechPrice(Long.parseLong(String.valueOf(map.get("specialdiscounttechprice"))));
				//店販割引額
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountStoreSellPrice(Long.parseLong(String.valueOf(map.get("specialdiscountstoresellprice"))));
				//チケット割引額
				salesSpecialDiscountDailySummaryDto.setSpecialDiscountTicketPrice(Long.parseLong(String.valueOf(map.get("specialdiscountticketprice"))));

				map.clear();
				map = null;
			}


			salesSpecialDiscountDailySummaryDto.setRegUser(haUserId);
			salesSpecialDiscountDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesSpecialDiscountDailySummaryDto.setUpdUser(haUserId);
			salesSpecialDiscountDailySummaryDto.setUpdDate(GrDate.getSysTimestamp());

			this.salesSpecialDiscountDailySummaryDao.insert(salesSpecialDiscountDailySummaryDto);
			salesSpecialDiscountDailySummaryDto = null;

			Thread.sleep(10);

		}
		salSpDiscountList.clear();
		salSpDiscountList = null;

	}


	/**
	 * 日別割引券割引集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 */
	private void createSalesDiscountTicketDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException{

		this.salesDiscountTicketDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<DiscountTicketDto> salDiscountTicketList = this.salesReportTenpoDao.selectSalesDiscountTicketTitle(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		//Thread.sleep(100);

		Map<String, Object> map = null;

		SalesDiscountTicketDailySummaryDto salesDiscountTicketDailySummaryDto = null;
		for(DiscountTicketDto dtDto : salDiscountTicketList) {

			salesDiscountTicketDailySummaryDto = new SalesDiscountTicketDailySummaryDto();

			salesDiscountTicketDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesDiscountTicketDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesDiscountTicketDailySummaryDto.setOpenDate(task.getOpenDate());

			//割引券ID
			salesDiscountTicketDailySummaryDto.setDiscountTicketId(dtDto.getDiscountTicketId());

			//割引券名称
			salesDiscountTicketDailySummaryDto.setDiscountTicketTitle(dtDto.getDiscountTicketTitle());

			//割引範囲
			salesDiscountTicketDailySummaryDto.setDiscountTicketSyu(HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL);//範囲は変更される恐れがあるので、固定で入れる

			//表示順序
			salesDiscountTicketDailySummaryDto.setDispOrder(dtDto.getDispOrder());

			map = this.salesDiscountTicketDailySummaryDao.selectSalesDiscountTicketDailySummaryTotal(dtDto.getDiscountTicketId());
			if (map != null) {

				//割引件数
				salesDiscountTicketDailySummaryDto.setDiscountTicketCount(Long.parseLong(String.valueOf(map.get("discountticketcount"))));

				//割引額
				salesDiscountTicketDailySummaryDto.setDiscountTicketPrice(Long.parseLong(String.valueOf(map.get("discountticketprice"))));

				map.clear();
				map = null;
			}


			//技術割引額
			salesDiscountTicketDailySummaryDto.setDiscountTicketTechPrice(0L);
			//店販割引額
			salesDiscountTicketDailySummaryDto.setDiscountTicketStoreSellPrice(0L);
			//チケット割引額
			salesDiscountTicketDailySummaryDto.setDiscountTicketTicketPrice(0L);

			salesDiscountTicketDailySummaryDto.setRegUser(haUserId);
			salesDiscountTicketDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesDiscountTicketDailySummaryDto.setUpdUser(haUserId);
			salesDiscountTicketDailySummaryDto.setUpdDate(GrDate.getSysTimestamp());

			this.salesDiscountTicketDailySummaryDao.insert(salesDiscountTicketDailySummaryDto);
			salesDiscountTicketDailySummaryDto = null;

			Thread.sleep(10);

		}
		salDiscountTicketList.clear();
		salDiscountTicketList = null;

		salDiscountTicketList = this.salesReportTenpoDao.selectSalesDetailsDiscountTicketTitle(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		Thread.sleep(100);

		map = null;

		for(DiscountTicketDto dtDto : salDiscountTicketList) {

			salesDiscountTicketDailySummaryDto = new SalesDiscountTicketDailySummaryDto();

			salesDiscountTicketDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesDiscountTicketDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesDiscountTicketDailySummaryDto.setOpenDate(task.getOpenDate());

			//割引券ID
			salesDiscountTicketDailySummaryDto.setDiscountTicketId(dtDto.getDiscountTicketId());

			//割引券名称
			salesDiscountTicketDailySummaryDto.setDiscountTicketTitle(dtDto.getDiscountTicketTitle());

			//割引範囲
			salesDiscountTicketDailySummaryDto.setDiscountTicketSyu(HmConst.DISCOUNT_TICKET_SYU_BY_GOODS);//範囲は変更される恐れがあるので、固定で入れる

			//表示順序
			salesDiscountTicketDailySummaryDto.setDispOrder(dtDto.getDispOrder());

			map = this.salesDiscountTicketDailySummaryDao.selectSalesDiscountTicketDailySummaryGoods(dtDto.getDiscountTicketId());
			if (map != null) {

				//割引件数
				salesDiscountTicketDailySummaryDto.setDiscountTicketCount(Long.parseLong(String.valueOf(map.get("discountticketcount"))));

				//割引額
				salesDiscountTicketDailySummaryDto.setDiscountTicketPrice(Long.parseLong(String.valueOf(map.get("discountticketprice"))));

				//技術割引額
				salesDiscountTicketDailySummaryDto.setDiscountTicketTechPrice(Long.parseLong(String.valueOf(map.get("discounttickettechprice"))));
				//店販割引額
				salesDiscountTicketDailySummaryDto.setDiscountTicketStoreSellPrice(Long.parseLong(String.valueOf(map.get("discountticketstoresellprice"))));
				//チケット割引額
				salesDiscountTicketDailySummaryDto.setDiscountTicketTicketPrice(Long.parseLong(String.valueOf(map.get("discountticketticketprice"))));

				map.clear();
				map = null;
			}


			salesDiscountTicketDailySummaryDto.setRegUser(haUserId);
			salesDiscountTicketDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesDiscountTicketDailySummaryDto.setUpdUser(haUserId);
			salesDiscountTicketDailySummaryDto.setUpdDate(GrDate.getSysTimestamp());

			this.salesDiscountTicketDailySummaryDao.insert(salesDiscountTicketDailySummaryDto);
			salesDiscountTicketDailySummaryDto = null;

			Thread.sleep(10);
		}
		salDiscountTicketList.clear();
		salDiscountTicketList = null;
	}


	/**
	 * 日別担当別売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void createSalesStaffDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws ParseException, InterruptedException{

		this.salesStaffDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		this.salesStaffDailySummarySecondDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		Date dOpenDate = GrDate.timestampToDate( tsOpenDate );
		String sOpenDate = GrDate.dateToStr(dOpenDate,"yyyy-MM-dd");
		String sOpenDate2 = GrDate.dateToStr(dOpenDate,"yyyy/MM/dd");

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdAndSales(task.getCompanyCd(), task.getOfficeCd(), dOpenDate, dOpenDate, null, null);

		//Thread.sleep(100);

		SalesStaffDailySummaryDto summaryDto = null;

		SalesStaffDailySummaryDto salesStaffDailySummaryDto = null;
		SalesStaffDailySummarySecondDto salesStaffDailySummarySecondDto = null;

		for(HansokuUserDto hansokuUserDto : hansokuUserDtoList){

			salesStaffDailySummaryDto = new SalesStaffDailySummaryDto();


			salesStaffDailySummaryDto.setCompanyCd(task.getCompanyCd());
			salesStaffDailySummaryDto.setOfficeCd(task.getOfficeCd());
			salesStaffDailySummaryDto.setOpenDate(task.getOpenDate());

			salesStaffDailySummaryDto.setHaUserId(hansokuUserDto.getHaUserId());
			salesStaffDailySummaryDto.setHaUserGroup(hansokuUserDto.getHaUserGrpCd());

			//売掛金残
			salesStaffDailySummaryDto.setReceivable(this.salesReportTantouDao.selectTotalSalesReceivable(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, hansokuUserDto.getHaUserId()));

			//次回予約受付数 取得
			Integer counteNextReserve = this.salesReportTantouDao.selectCountNextReserveSalesReport(
					task.getCompanyCd(), task.getOfficeCd(), hansokuUserDto.getHaUserId(), dOpenDate, dOpenDate);
			if(counteNextReserve == null) counteNextReserve = 0;
			//総主担当顧客数 取得
			Integer completedReserveCount = this.salesReportTantouDao.selectCountMainTantouSalesSalesReport(
					task.getCompanyCd(), task.getOfficeCd(), hansokuUserDto.getHaUserId(), sOpenDate, sOpenDate);
			salesStaffDailySummaryDto.setNextReserveCount(counteNextReserve.longValue());
			salesStaffDailySummaryDto.setCompletedReserveCount(completedReserveCount.longValue());


			summaryDto = this.salesStaffDailySummaryDao.selectSalesStaffDailySummary(hansokuUserDto.getHaUserId());
			if (summaryDto != null) {

				//総来客数
				salesStaffDailySummaryDto.setTotalVisitorCount(summaryDto.getTotalVisitorCount());

				//総売上(担当者ごとの売上(sales_staff チャージ利用含む) + 社販
				salesStaffDailySummaryDto.setTotalSales(summaryDto.getTotalSales());

				//総売上消費税(担当者ごとの売上(sales_staff チャージ利用含む) + 社販
				salesStaffDailySummaryDto.setTotalSalesTax(summaryDto.getTotalSalesTax());

				//総客数
				salesStaffDailySummaryDto.setSalesVisitorCount(summaryDto.getSalesVisitorCount());

				//総割引
				salesStaffDailySummaryDto.setDiscountAll(summaryDto.getDiscountAll());

				//総チケット利用額
				salesStaffDailySummaryDto.setUseTicket(summaryDto.getUseTicket());
				//チャージチケット利用額
				salesStaffDailySummaryDto.setChargeTicketsUsed(summaryDto.getChargeTicketsUsed());
				//コースチケット利用額
				salesStaffDailySummaryDto.setCourseTicketsUsed(summaryDto.getCourseTicketsUsed());

				//店頭販売
				//総店販売上
				salesStaffDailySummaryDto.setStoreSellSales(summaryDto.getStoreSellSales());
				//店販客数
				salesStaffDailySummaryDto.setStoreSellCount(summaryDto.getStoreSellCount());
				//店販消費税
				salesStaffDailySummaryDto.setStoreSellSalesTax(summaryDto.getStoreSellSalesTax());

				//社販売上
				salesStaffDailySummaryDto.setCompanySales(summaryDto.getCompanySales());
				salesStaffDailySummaryDto.setCompanySalesCount(summaryDto.getCompanySalesCount());
				salesStaffDailySummaryDto.setCompanySalesTax(summaryDto.getCompanySalesTax());

				//技術客数
				salesStaffDailySummaryDto.setTechTicketSellCount(summaryDto.getTechTicketSellCount());

				//指名技術売上
				//総指名技術売上
				salesStaffDailySummaryDto.setNominateTechSales(summaryDto.getNominateTechSales());
				//指名技術客数
				salesStaffDailySummaryDto.setNominateTechCount(summaryDto.getNominateTechCount());
				//指名技術売上消費税
				salesStaffDailySummaryDto.setNominateTechSalesTax(summaryDto.getNominateTechSalesTax());

				//指名料
				salesStaffDailySummaryDto.setNominateSales(summaryDto.getNominateSales());
				//指名料金売上消費税
				salesStaffDailySummaryDto.setNominateSalesTax(summaryDto.getNominateSalesTax());

				//入会金
				salesStaffDailySummaryDto.setEntrancePriceSales(summaryDto.getEntrancePriceSales());
				//入会金消費税
				salesStaffDailySummaryDto.setEntrancePriceSalesTax(summaryDto.getEntrancePriceSalesTax());

				//解約料
				salesStaffDailySummaryDto.setCancellationPriceSales(summaryDto.getCancellationPriceSales());
				//解約料消費税
				salesStaffDailySummaryDto.setCancellationPriceSalesTax(summaryDto.getCancellationPriceSalesTax());

				//フリー売上
				//総フリー売上
				salesStaffDailySummaryDto.setFreeTechSales(summaryDto.getFreeTechSales());
				//フリー客数
				salesStaffDailySummaryDto.setFreeTechCount(summaryDto.getFreeTechCount());
				//総フリー売上消費税
				salesStaffDailySummaryDto.setFreeTechSalesTax(summaryDto.getFreeTechSalesTax());

				//チケット売上
				//総チケット売上
				salesStaffDailySummaryDto.setTicketSales(summaryDto.getTicketSales());
				//チケット客数
				salesStaffDailySummaryDto.setTicketSalesCount(summaryDto.getTicketSalesCount());
				//総チケット売上消費税
				salesStaffDailySummaryDto.setTicketSalesTax(summaryDto.getTicketSalesTax());

				//総時間 取得
				salesStaffDailySummaryDto.setStayTimeTotal(summaryDto.getStayTimeTotal());

				//目安時間取得
				salesStaffDailySummaryDto.setStayTimeStandard(summaryDto.getStayTimeStandard());

				//スコア合計
				salesStaffDailySummaryDto.setWorkPointTotal(summaryDto.getWorkPointTotal());

				//現金売上
				//売上[現金]合計値 現金売上
				salesStaffDailySummaryDto.setCashSales(summaryDto.getCashSales());
				//売上[現金]合計値 指名技術
				salesStaffDailySummaryDto.setNominateTechCashSales(summaryDto.getNominateTechCashSales());
				//売上[現金]合計値 指名料
				salesStaffDailySummaryDto.setNominateCashSales(summaryDto.getNominateCashSales());
				//売上[現金]合計値 指名客数
				salesStaffDailySummaryDto.setNominateTechCashCount(summaryDto.getNominateTechCashCount());
				//売上[現金]合計値 フリー技術
				salesStaffDailySummaryDto.setFreeTechCashSales(summaryDto.getFreeTechCashSales());
				//売上[現金]合計値 フリー客数
				salesStaffDailySummaryDto.setFreeTechCashCount(summaryDto.getFreeTechCashCount());
				//売上[現金]合計値 入会金
				salesStaffDailySummaryDto.setEntrancePriceCashSales(summaryDto.getEntrancePriceCashSales());
				//売上[現金]合計値 店販金額
				salesStaffDailySummaryDto.setStoreSellCashSales(summaryDto.getStoreSellCashSales());
				//売上[現金]合計値 店販客数
				salesStaffDailySummaryDto.setStoreSellCashCount(summaryDto.getStoreSellCashCount());
				//売上[現金]合計値 社販金額
				salesStaffDailySummaryDto.setCompanyCashSales(summaryDto.getCompanyCashSales());
				//売上[現金]合計値 社販客数
				salesStaffDailySummaryDto.setCompanySalesCashCount(summaryDto.getCompanySalesCashCount());
				//解約料
				salesStaffDailySummaryDto.setCancellationPriceCashSales(summaryDto.getCancellationPriceCashSales());
				//チケット売上
				salesStaffDailySummaryDto.setTicketCashSales(summaryDto.getTicketCashSales());

				//クレジット売上
				//クレジット売上
				salesStaffDailySummaryDto.setCreditSales(summaryDto.getCreditSales());
				//指名技術
				salesStaffDailySummaryDto.setNominateTechCreditSales(summaryDto.getNominateTechCreditSales());
				//指名料
				salesStaffDailySummaryDto.setNominateCreditSales(summaryDto.getNominateCreditSales());
				//指名客数
				salesStaffDailySummaryDto.setNominateTechCreditCount(summaryDto.getNominateTechCreditCount());
				//フリー技術
				salesStaffDailySummaryDto.setFreeTechCreditSales(summaryDto.getFreeTechCreditSales());
				//フリー客数
				salesStaffDailySummaryDto.setFreeTechCreditCount(summaryDto.getFreeTechCreditCount());
				//入会金
				salesStaffDailySummaryDto.setEntrancePriceCreditSales(summaryDto.getEntrancePriceCreditSales());
				//店販金額
				salesStaffDailySummaryDto.setStoreSellCreditSales(summaryDto.getStoreSellCreditSales());
				//店販客数
				salesStaffDailySummaryDto.setStoreSellCreditCount(summaryDto.getStoreSellCreditCount());
				//社販金額
				salesStaffDailySummaryDto.setCompanyCreditSales(summaryDto.getCompanyCreditSales());
				//社販客数
				salesStaffDailySummaryDto.setCompanySalesCreditCount(summaryDto.getCompanySalesCreditCount());
				//解約料
				salesStaffDailySummaryDto.setCancellationPriceCreditSales(summaryDto.getCancellationPriceCreditSales());
				//チケット売上
				salesStaffDailySummaryDto.setTicketCreditSales(summaryDto.getTicketCreditSales());

				//金券売上
				//金券売上
				salesStaffDailySummaryDto.setTicketSellSales(summaryDto.getTicketSellSales());
				//指名技術
				salesStaffDailySummaryDto.setNominateTechTicketSellSales(summaryDto.getNominateTechTicketSellSales());
				//指名料
				salesStaffDailySummaryDto.setNominateTicketSellSales(summaryDto.getNominateTicketSellSales());
				//指名客数
				salesStaffDailySummaryDto.setNominateTechTicketSellCount(summaryDto.getNominateTechTicketSellCount());
				//フリー技術
				salesStaffDailySummaryDto.setFreeTechTicketSellSales(summaryDto.getFreeTechTicketSellSales());
				//フリー客数
				salesStaffDailySummaryDto.setFreeTechTicketSellCount(summaryDto.getFreeTechTicketSellCount());
				//入会金
				salesStaffDailySummaryDto.setEntrancePriceTicketSellSales(summaryDto.getEntrancePriceTicketSellSales());
				//店販金額
				salesStaffDailySummaryDto.setStoreSellTicketSellSales(summaryDto.getStoreSellTicketSellSales());
				//店販客数
				salesStaffDailySummaryDto.setStoreSellTicketSellCount(summaryDto.getStoreSellTicketSellCount());
				//社販金額
				salesStaffDailySummaryDto.setCompanyTicketSellSales(summaryDto.getCompanyTicketSellSales());
				//社販客数
				salesStaffDailySummaryDto.setCompanySalesTicketSellCount(summaryDto.getCompanySalesTicketSellCount());
				//解約料
				salesStaffDailySummaryDto.setCancellationPriceTicketSellSales(summaryDto.getCancellationPriceTicketSellSales());
				//チケット売上
				salesStaffDailySummaryDto.setTicketTicketSellSales(summaryDto.getTicketTicketSellSales());

				//総来客数
				salesStaffDailySummaryDto.setDiscountAllCount(summaryDto.getDiscountAllCount());
				//一般割引 技術割引
				salesStaffDailySummaryDto.setTechDiscount(summaryDto.getTechDiscount());
				//一般割引 店販割引
				salesStaffDailySummaryDto.setStoreSellDiscount(summaryDto.getStoreSellDiscount());
				//一般割引 チケット割引
				salesStaffDailySummaryDto.setTicketDiscount(summaryDto.getTicketDiscount());
				//一般割引 合計割引
				salesStaffDailySummaryDto.setDiscount(summaryDto.getDiscount());
				//POSクーポン割引 技術割引
				salesStaffDailySummaryDto.setTechDiscountCoupon(summaryDto.getTechDiscountCoupon());
				//POSクーポン割引 店販割引
				salesStaffDailySummaryDto.setStoreSellDiscountCoupon(summaryDto.getStoreSellDiscountCoupon());
				//POSクーポン割引 チケット割引
				salesStaffDailySummaryDto.setTicketDiscountCoupon(summaryDto.getTicketDiscountCoupon());
				//POSクーポン割引 合計割引
				salesStaffDailySummaryDto.setDiscountCoupon(summaryDto.getDiscountCoupon());
				//ポイント割引 合計割引
				salesStaffDailySummaryDto.setDiscountPoint(summaryDto.getDiscountPoint());
				//社販割引 合計割引
				salesStaffDailySummaryDto.setDiscountCompany(summaryDto.getDiscountCompany());

				//主担当者数
				salesStaffDailySummaryDto.setMainTantouCount(summaryDto.getMainTantouCount());

				//指名客数
				salesStaffDailySummaryDto.setNominateCount(summaryDto.getNominateCount());

				//男性客売上
				salesStaffDailySummaryDto.setManSales(summaryDto.getManSales());
				//男性客数
				salesStaffDailySummaryDto.setManCount(summaryDto.getManCount());
				//男性客売上消費税
				salesStaffDailySummaryDto.setManSalesTax(summaryDto.getManSalesTax());
				//女性客売上
				salesStaffDailySummaryDto.setWomanSales(summaryDto.getWomanSales());
				//女性客数
				salesStaffDailySummaryDto.setWomanCount(summaryDto.getWomanCount());
				//女性客売上消費税
				salesStaffDailySummaryDto.setWomanSalesTax(summaryDto.getWomanSalesTax());
				//性別不明客売上
				salesStaffDailySummaryDto.setOtherSales(summaryDto.getOtherSales());
				//性別不明客数
				salesStaffDailySummaryDto.setOtherCount(summaryDto.getOtherCount());
				//性別不明客売上消費税
				salesStaffDailySummaryDto.setOtherSalesTax(summaryDto.getOtherSalesTax());

				summaryDto = null;
			}



			summaryDto = this.salesStaffDailySummaryDao.selectSalesStaffDailySummaryHeadCount(task.getCompanyCd(), task.getOfficeCd(), hansokuUserDto.getHaUserId(), task.getOpenDate());
			if (summaryDto != null) {

				//新規客売上
				salesStaffDailySummaryDto.setVisitFirstSales(summaryDto.getVisitFirstSales());
				//新規客数
				salesStaffDailySummaryDto.setVisitFirstCount(summaryDto.getVisitFirstCount());
				//新規客売上消費税
				salesStaffDailySummaryDto.setVisitFirstSalesTax(summaryDto.getVisitFirstSalesTax());
				//再来客売上
				salesStaffDailySummaryDto.setVisitSecondSales(summaryDto.getVisitSecondSales());
				//再来客数
				salesStaffDailySummaryDto.setVisitSecondCount(summaryDto.getVisitSecondCount());
				//再来客売上消費税
				salesStaffDailySummaryDto.setVisitSecondSalesTax(summaryDto.getVisitSecondSalesTax());
				//固定客売上
				salesStaffDailySummaryDto.setVisitFixSales(summaryDto.getVisitFixSales());
				//固定客数
				salesStaffDailySummaryDto.setVisitFixCount(summaryDto.getVisitFixCount());
				//固定客売上消費税
				salesStaffDailySummaryDto.setVisitFixSalesTax(summaryDto.getVisitFixSalesTax());
				//ごぶさた客売上
				salesStaffDailySummaryDto.setVisitSilenceSales(summaryDto.getVisitSilenceSales());
				//ごぶさた客数
				salesStaffDailySummaryDto.setVisitSilenceCount(summaryDto.getVisitSilenceCount());
				//ごぶさた客売上消費税
				salesStaffDailySummaryDto.setVisitSilenceSalesTax(summaryDto.getVisitSilenceSalesTax());

				summaryDto = null;
			}

			salesStaffDailySummaryDto.setRegUser(haUserId);
			salesStaffDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
			salesStaffDailySummaryDto.setUpdUser(haUserId);
			salesStaffDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

			if(isCustomizeExpand(task.getCompanyCd())){

				salesStaffDailySummarySecondDto = new SalesStaffDailySummarySecondDto();

				//エクスパンド帳票
				salesStaffDailySummarySecondDto.setCompanyCd(task.getCompanyCd());
				salesStaffDailySummarySecondDto.setOfficeCd(task.getOfficeCd());
				salesStaffDailySummarySecondDto.setOpenDate(task.getOpenDate());

				//指定された店舗の日別担当別売上集計2 取得
				Map<String, Long> map2 = this.salesReportTenpoDao.selectVisitorCountUnique(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate(), hansokuUserDto.getHaUserId());

				if(map2 != null) {
					//施術担当者ID
					salesStaffDailySummarySecondDto.setHaUserId(hansokuUserDto.getHaUserId());
					//来店客数[ユニーク]
					salesStaffDailySummarySecondDto.setVisitorCountUnique(map2.get("visitorcountunique"));
					//来店客数[新患]
					salesStaffDailySummarySecondDto.setVisitorCountNewDisease(map2.get("visitorcountnewdisease"));
					//来店客数[再診・再来]
					salesStaffDailySummarySecondDto.setVisitorCountRepeatedAgain(map2.get("visitorcountrepeatedagain"));
					//来店客数[新患][コースチケット購入]
					salesStaffDailySummarySecondDto.setVisitorCountNewDiseaseCourseTickets(map2.get("visitorcountnewdiseasecoursetickets"));
					//来店客数[新患][コースチケット購入][MAX]
					salesStaffDailySummarySecondDto.setVisitorCountNewDiseaseCourseTicketsMax(map2.get("visitorcountnewdiseasecourseticketsmax"));
					//来店客数[男性]
					salesStaffDailySummarySecondDto.setVisitorCountMale(map2.get("visitorcountmale"));
					//来店客数[女性]
					salesStaffDailySummarySecondDto.setVisitorCountFemale(map2.get("visitorcountfemale"));
				} else {
					//施術担当者ID
					salesStaffDailySummarySecondDto.setHaUserId(hansokuUserDto.getHaUserId());
					//来店客数[ユニーク]
					salesStaffDailySummarySecondDto.setVisitorCountUnique(0L);
					//来店客数[新患]
					salesStaffDailySummarySecondDto.setVisitorCountNewDisease(0L);
					//来店客数[再診・再来]
					salesStaffDailySummarySecondDto.setVisitorCountRepeatedAgain(0L);
					//来店客数[新患][コースチケット購入]
					salesStaffDailySummarySecondDto.setVisitorCountNewDiseaseCourseTickets(0L);
					//来店客数[新患][コースチケット購入][MAX]
					salesStaffDailySummarySecondDto.setVisitorCountNewDiseaseCourseTicketsMax(0L);
					//来店客数[男性]
					salesStaffDailySummarySecondDto.setVisitorCountMale(0L);
					//来店客数[女性]
					salesStaffDailySummarySecondDto.setVisitorCountFemale(0L);
				}

				//2回目数[新患]
				salesStaffDailySummarySecondDto.setSecondCountNewDisease(0L);
				//2回目数[再診・再来]
				salesStaffDailySummarySecondDto.setSecondCountRepeatedAgain(0L);

				Thread.sleep(100);

				map2 = null;

				//治療時間 取得
				Long treatmentTime = this.salesReportTenpoDao.selectTreatmentTime(task.getCompanyCd(), task.getOfficeCd(), hansokuUserDto.getHaUserId(), task.getOpenDate());

				if(treatmentTime != null){
					//治療時間
					salesStaffDailySummarySecondDto.setTreatmentTime(treatmentTime);
				} else {
					//治療時間
					salesStaffDailySummarySecondDto.setTreatmentTime(0L);
				}
				salesStaffDailySummarySecondDto.setRegUser(haUserId);
				salesStaffDailySummarySecondDto.setRegDate(GrDate.getSysTimestamp());
				salesStaffDailySummarySecondDto.setUpdUser(haUserId);
				salesStaffDailySummarySecondDto.setTimeStamp(GrDate.getSysTimestamp());

				this.salesStaffDailySummaryDao.insert(salesStaffDailySummaryDto);

				//Thread.sleep(100);

				this.salesStaffDailySummarySecondDao.insert(salesStaffDailySummarySecondDto);

			} else if (isMeasureTimeMode(task.getCompanyCd())){

				// 実働時間（分）
				HaUserAttendanceDto dto = this.haUserAttendanceDao.selectTotalAttendanceTimeByTerm(task.getCompanyCd(), hansokuUserDto.getHaUserId(), task.getOfficeCd(), sOpenDate2, sOpenDate2);
				Integer workTime = 0;
				if (dto != null) workTime = dto.getWorkTime();
				salesStaffDailySummaryDto.setWorkTime(workTime);

				// 施術時間（分）と施術回数
				Map<String, Object> workingMinsMap = this.salesReportTantouDao.selectMeasureWorkingMinsRange(task.getCompanyCd(), task.getOfficeCd(), hansokuUserDto.getHaUserId(), sOpenDate, sOpenDate);
				Integer workingMins;
				if(workingMinsMap.get("totaltime") != null) {
					workingMins = Integer.parseInt(workingMinsMap.get("totaltime").toString());
				} else {
					workingMins = 0;
				}
				Integer workingCount = Integer.parseInt(workingMinsMap.get("count").toString());
				salesStaffDailySummaryDto.setWorkingMins(workingMins);
				salesStaffDailySummaryDto.setWorkingCount(workingCount);

				this.salesStaffDailySummaryDao.insert(salesStaffDailySummaryDto);
			} else {


				// 実働時間（分）
				HaUserAttendanceDto dto = this.haUserAttendanceDao.selectTotalAttendanceTimeByTerm(task.getCompanyCd(), hansokuUserDto.getHaUserId(), task.getOfficeCd(), sOpenDate2, sOpenDate2);
				Integer workTime = 0;
				if (dto != null) workTime = dto.getWorkTime();
				salesStaffDailySummaryDto.setWorkTime(workTime);

				// 施術時間（分）
				Integer workingMins = this.salesReportTantouDao.selectStandardStayTimeRange(task.getCompanyCd(), task.getOfficeCd(), hansokuUserDto.getHaUserId(), sOpenDate, sOpenDate);
				if (workingMins == null) workingMins = 0;
				salesStaffDailySummaryDto.setWorkingMins(workingMins);

				this.salesStaffDailySummaryDao.insert(salesStaffDailySummaryDto);

			}

			salesStaffDailySummaryDto = null;
			salesStaffDailySummarySecondDto = null;

			Thread.sleep(10);

		}
		hansokuUserDtoList.clear();
		hansokuUserDtoList = null;

		if(isCustomizeExpand(task.getCompanyCd())){
			// リピート客数の更新処理
			// 当月分
			String monthStartDate  = task.getOpenDate().substring(0, 6) + "01";
			String monthEndDate    = createMonthEndDate(monthStartDate);
			String repeatLimitDate = createRepeatLimitDate(monthEndDate);
			this.salesDailySummarySecondDao.updateRepeaterCountZero(task.getCompanyCd(), task.getOfficeCd(), monthStartDate, monthEndDate, true);
			this.salesDailySummarySecondDao.updateRepeaterCount(task.getCompanyCd(), task.getOfficeCd(), monthStartDate, monthEndDate, repeatLimitDate, true);

			Thread.sleep(100);

			// 前月分
			String prevMonthStartDate  = GrDate.dateToStr(GrDate.addMonth(GrDate.strToDate3(monthStartDate, "yyyyMMdd"), -1), "yyyyMMdd");
			String prevMonthEndDate    = createMonthEndDate(prevMonthStartDate);
			String prevRepeatLimitDate = createRepeatLimitDate(prevMonthEndDate);
			this.salesDailySummarySecondDao.updateRepeaterCountZero(task.getCompanyCd(), task.getOfficeCd(), prevMonthStartDate, prevMonthEndDate, true);
			this.salesDailySummarySecondDao.updateRepeaterCount(task.getCompanyCd(), task.getOfficeCd(), prevMonthStartDate, prevMonthEndDate, prevRepeatLimitDate, true);
			Thread.sleep(100);
		}

	}

	/**
	 * 日別担当別商品グループ売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void createSalesStaffGroupDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws ParseException, InterruptedException{

		this.salesStaffGroupDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(
				task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		Date dOpenDate = GrDate.timestampToDate( tsOpenDate );

		List<SalesStaffGroupDailySummaryDto> ssgdsList = this.salesReportTantouDao.selectSalesStaffGroupDailySummaryList(
				task.getCompanyCd(), task.getOfficeCd(), dOpenDate);

		for(SalesStaffGroupDailySummaryDto ssgdsDto : ssgdsList) {

			ssgdsDto.setCompanyCd(task.getCompanyCd());
			ssgdsDto.setOfficeCd(task.getOfficeCd());
			ssgdsDto.setOpenDate(task.getOpenDate());

			ssgdsDto.setRegUser(haUserId);
			ssgdsDto.setRegDate(GrDate.getSysTimestamp());
			ssgdsDto.setUpdUser(haUserId);
			ssgdsDto.setTimestamp(GrDate.getSysTimestamp());

			this.salesStaffGroupDailySummaryDao.insert(ssgdsDto);

			Thread.sleep(10);
		}
		ssgdsList.clear();
		ssgdsList = null;
	}

	/**
	 * 日別担当別アプローチ集計作成
	 * @param task
	 * @param haUserId
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void createSalesStaffApproachTypeDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws ParseException, InterruptedException{

		this.salesStaffApproachTypeDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		Date dOpenDate = GrDate.timestampToDate( tsOpenDate );

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdAndSales(task.getCompanyCd(), task.getOfficeCd(), dOpenDate, dOpenDate, null, null);

		List<SalesReportTantouDto> approachDtoList = null;
		SalesStaffApproachTypeDailySummaryDto salesStaffApproachTypeDailySummaryDto = null;
		for(HansokuUserDto hansokuUserDto : hansokuUserDtoList){

			approachDtoList = this.salesReportTantouDao.selectTantouApproachResultMonths(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate, hansokuUserDto.getHaUserId());

			Thread.sleep(10);

			for(SalesReportTantouDto aprchDto : approachDtoList) {

				salesStaffApproachTypeDailySummaryDto = new SalesStaffApproachTypeDailySummaryDto();

				salesStaffApproachTypeDailySummaryDto.setCompanyCd(task.getCompanyCd());
				salesStaffApproachTypeDailySummaryDto.setOfficeCd(task.getOfficeCd());
				salesStaffApproachTypeDailySummaryDto.setOpenDate(task.getOpenDate());

				salesStaffApproachTypeDailySummaryDto.setHaUserId(hansokuUserDto.getHaUserId());

				salesStaffApproachTypeDailySummaryDto.setApproachGoodsId(aprchDto.getApproach_goods_id());

				//商品名
				salesStaffApproachTypeDailySummaryDto.setGoodsName(aprchDto.getGds_goods_name());

				salesStaffApproachTypeDailySummaryDto.setApproachCount(aprchDto.getTrueCount() + aprchDto.getFalseCount());
				//成約件数
				salesStaffApproachTypeDailySummaryDto.setContractsCount(aprchDto.getTrueCount());
				//未成約件数
				salesStaffApproachTypeDailySummaryDto.setNotContractsCount(aprchDto.getFalseCount());

				salesStaffApproachTypeDailySummaryDto.setRegUser(haUserId);
				salesStaffApproachTypeDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
				salesStaffApproachTypeDailySummaryDto.setUpdUser(haUserId);
				salesStaffApproachTypeDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

				this.salesStaffApproachTypeDailySummaryDao.insert(salesStaffApproachTypeDailySummaryDto);
				salesStaffApproachTypeDailySummaryDto = null;

				Thread.sleep(10);

			}
			approachDtoList.clear();
			approachDtoList = null;

		}
		hansokuUserDtoList.clear();
		hansokuUserDtoList = null;

	}

	/**
	 * 日別担当別ヘルプ売上集計作成
	 * @param task
	 * @param haUserId
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void createSalesStaffHelpDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws ParseException, InterruptedException{

		this.salesStaffHelpDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		Date dOpenDate = GrDate.timestampToDate( tsOpenDate );

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdAndSales(task.getCompanyCd(), task.getOfficeCd(), dOpenDate, dOpenDate, null, null);

		List<SalesReportTantouDto> helpSalesDtoList = null;
		SalesStaffHelpDailySummaryDto salesStaffHelpDailySummaryDto = null;
		for(HansokuUserDto hansokuUserDto : hansokuUserDtoList){

			helpSalesDtoList = this.salesReportTantouDao.selectHelpSales(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate, hansokuUserDto.getHaUserId() );

			Thread.sleep(10);

			for(SalesReportTantouDto helpDto : helpSalesDtoList) {

				salesStaffHelpDailySummaryDto = new SalesStaffHelpDailySummaryDto();

				salesStaffHelpDailySummaryDto.setCompanyCd(task.getCompanyCd());
				salesStaffHelpDailySummaryDto.setOfficeCd(task.getOfficeCd());
				salesStaffHelpDailySummaryDto.setOpenDate(task.getOpenDate());

				salesStaffHelpDailySummaryDto.setHaUserId(hansokuUserDto.getHaUserId());

				//ヘルプ日
				salesStaffHelpDailySummaryDto.setHelpDate(GrDate.dateToStr(GrDate.strToDate3(helpDto.getHelp_date(), HmConst.FORMAT_YYYYMMDD), "yyyyMMdd"));

				salesStaffHelpDailySummaryDto.setHelpOfficeCd(helpDto.getHelp_office_cd());
				//オフィス名
				salesStaffHelpDailySummaryDto.setHelpOfficeName(helpDto.getHelp_office_name());
				//売上
				salesStaffHelpDailySummaryDto.setHelpSales(helpDto.getHelp_sub_total());

				salesStaffHelpDailySummaryDto.setRegUser(haUserId);
				salesStaffHelpDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
				salesStaffHelpDailySummaryDto.setUpdUser(haUserId);
				salesStaffHelpDailySummaryDto.setUpdDate(GrDate.getSysTimestamp());

				this.salesStaffHelpDailySummaryDao.insert(salesStaffHelpDailySummaryDto);
				salesStaffHelpDailySummaryDto = null;

				Thread.sleep(10);

			}
			helpSalesDtoList.clear();
			helpSalesDtoList = null;

		}
		hansokuUserDtoList.clear();
		hansokuUserDtoList = null;

	}

	/**
	 * 日別担当別販売チケット集計
	 * @param task
	 * @param haUserId
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void createSalesStaffTicketDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws ParseException, InterruptedException{

		this.salesStaffTicketDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		Date dOpenDate = GrDate.timestampToDate( tsOpenDate );

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdAndSales(task.getCompanyCd(), task.getOfficeCd(), dOpenDate, dOpenDate, null, null);

		List<SalesDetailsDto> salesTicketList = null;
		SalesStaffTicketDailySummaryDto salesStaffTicketDailySummaryDto = null;
		for(HansokuUserDto hansokuUserDto : hansokuUserDtoList){

			//チケット別売上
			salesTicketList = this.salesReportTantouDao.selectSalesTicketMonths(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate, hansokuUserDto.getHaUserId());

			Thread.sleep(10);

			for(SalesDetailsDto salesTicket : salesTicketList ){

				salesStaffTicketDailySummaryDto = new SalesStaffTicketDailySummaryDto();

				salesStaffTicketDailySummaryDto.setCompanyCd(task.getCompanyCd());
				salesStaffTicketDailySummaryDto.setOfficeCd(task.getOfficeCd());
				salesStaffTicketDailySummaryDto.setOpenDate(task.getOpenDate());

				salesStaffTicketDailySummaryDto.setHaUserId(hansokuUserDto.getHaUserId());

				//商品ID
				salesStaffTicketDailySummaryDto.setGoodsId(salesTicket.getSadGoodsId());
				//商品グループID
				salesStaffTicketDailySummaryDto.setGoodsGroup(salesTicket.getSadGoodsGroup());
				//チケット名
				salesStaffTicketDailySummaryDto.setSellTicketName(salesTicket.getSadGoodsName());
				//チケット売上
				salesStaffTicketDailySummaryDto.setSellTicketSales(salesTicket.getSadSaleProceeds().longValue());
				//現金売上
				salesStaffTicketDailySummaryDto.setCashSales(salesTicket.getSadSaleProceedsCash().longValue());
				//クレジット売上
				salesStaffTicketDailySummaryDto.setCreditSales(salesTicket.getSadSaleProceedsCredit().longValue());
				//商品券売上
				salesStaffTicketDailySummaryDto.setTicketSellSales(salesTicket.getSadSaleProceedsTicket().longValue());

				salesStaffTicketDailySummaryDto.setRegUser(haUserId);
				salesStaffTicketDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
				salesStaffTicketDailySummaryDto.setUpdUser(haUserId);
				salesStaffTicketDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

				this.salesStaffTicketDailySummaryDao.insert(salesStaffTicketDailySummaryDto);
				salesStaffTicketDailySummaryDto = null;

				Thread.sleep(10);

			}
			salesTicketList.clear();
			salesTicketList = null;

		}
		hansokuUserDtoList.clear();
		hansokuUserDtoList = null;

	}

	/**
	 * 日別担当別消化チケット集計作成
	 * @param task
	 * @param haUserId
	 * @throws ParseException
	 * @throws InterruptedException
	 */
	private void createSalesStaffTicketUsedDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws ParseException, InterruptedException{

		this.salesStaffTicketUsedDailySummaryDao.deleteByCompanyCdOfficeCdOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		Date dOpenDate = GrDate.timestampToDate( tsOpenDate );

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdAndSales(task.getCompanyCd(), task.getOfficeCd(), dOpenDate, dOpenDate, null, null);

		List<GoodsDto> courseTicketNameItems = null;
		List<GoodsDto> chargeTicketNameItems = null;
		SalesStaffTicketUsedDailySummaryDto salesStaffTicketUsedDailySummaryDto = null;
		for(HansokuUserDto hansokuUserDto : hansokuUserDtoList){

			//利用コースチケット 名称取得
			courseTicketNameItems = this.salesReportUsedTicketDao.selectTantouSalesUsedCourseTicketName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate, hansokuUserDto.getHaUserId());

			Thread.sleep(10);

			//利用コースチケット
			for( GoodsDto courseDto : courseTicketNameItems) {

				salesStaffTicketUsedDailySummaryDto = new SalesStaffTicketUsedDailySummaryDto();

				salesStaffTicketUsedDailySummaryDto.setCompanyCd(task.getCompanyCd());
				salesStaffTicketUsedDailySummaryDto.setOfficeCd(task.getOfficeCd());
				salesStaffTicketUsedDailySummaryDto.setOpenDate(task.getOpenDate());

				salesStaffTicketUsedDailySummaryDto.setHaUserId(hansokuUserDto.getHaUserId());

				//商品ID
				salesStaffTicketUsedDailySummaryDto.setGoodsId(courseDto.getGdsGoodsId());
				salesStaffTicketUsedDailySummaryDto.setGoodsGroup(courseDto.getGdsGoodsGroup());
				//商品名
				salesStaffTicketUsedDailySummaryDto.setSellTicketName(courseDto.getGdsGoodsName());

				//店舗ごと日別 コースチケット別 施術時間、利用額、客数 取得
				SalesReportUsedTicketItemDto courseTicket = this.salesReportUsedTicketDao.selectTantouSalesUsedCourseTicketDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, hansokuUserDto.getHaUserId(), courseDto.getGdsGoodsId());

				salesStaffTicketUsedDailySummaryDto.setUsedTicketPrice(courseTicket.getSale_proceeds());
				salesStaffTicketUsedDailySummaryDto.setUsedTicketCount(courseTicket.getHead_count());

				salesStaffTicketUsedDailySummaryDto.setRegUser(haUserId);
				salesStaffTicketUsedDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
				salesStaffTicketUsedDailySummaryDto.setUpdUser(haUserId);
				salesStaffTicketUsedDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

				this.salesStaffTicketUsedDailySummaryDao.insert(salesStaffTicketUsedDailySummaryDto);
				salesStaffTicketUsedDailySummaryDto = null;

				Thread.sleep(10);

			}

			//利用チャージチケット 名称取得
			chargeTicketNameItems = this.salesReportUsedTicketDao.selectTantouSalesUsedChargeTicketName(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, tsOpenDate, hansokuUserDto.getHaUserId());

			//Thread.sleep(100);

			//利用チャージチケット
			for( GoodsDto chargeDto : chargeTicketNameItems) {

				//TODO:エラー暫定対策
				//同じ商品IDがあったらエラーになるのでスキップする
				boolean courseFlg = false;
				for(GoodsDto courseDto : courseTicketNameItems){
					if(chargeDto.getGdsGoodsId().equals(courseDto.getGdsGoodsId())) courseFlg = true;
				}
				if(courseFlg){
					continue;
				}

				salesStaffTicketUsedDailySummaryDto = new SalesStaffTicketUsedDailySummaryDto();

				salesStaffTicketUsedDailySummaryDto.setCompanyCd(task.getCompanyCd());
				salesStaffTicketUsedDailySummaryDto.setOfficeCd(task.getOfficeCd());
				salesStaffTicketUsedDailySummaryDto.setOpenDate(task.getOpenDate());

				salesStaffTicketUsedDailySummaryDto.setHaUserId(hansokuUserDto.getHaUserId());

				//商品ID
				salesStaffTicketUsedDailySummaryDto.setGoodsId(chargeDto.getGdsGoodsId());
				salesStaffTicketUsedDailySummaryDto.setGoodsGroup(chargeDto.getGdsGoodsGroup());

				//商品名
				salesStaffTicketUsedDailySummaryDto.setSellTicketName(chargeDto.getGdsGoodsName());

				//店舗ごと日別 チャージチケット別 施術時間、利用額、客数 取得
				SalesReportUsedTicketItemDto chargeTicket = this.salesReportUsedTicketDao.selectTantouSalesUsedChargeTicketDays(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate, hansokuUserDto.getHaUserId(), chargeDto.getGdsGoodsId());

				salesStaffTicketUsedDailySummaryDto.setUsedTicketPrice(chargeTicket.getUsed_price());
				salesStaffTicketUsedDailySummaryDto.setUsedTicketCount(chargeTicket.getHead_count());

				salesStaffTicketUsedDailySummaryDto.setRegUser(haUserId);
				salesStaffTicketUsedDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
				salesStaffTicketUsedDailySummaryDto.setUpdUser(haUserId);
				salesStaffTicketUsedDailySummaryDto.setTimestamp(GrDate.getSysTimestamp());

				this.salesStaffTicketUsedDailySummaryDao.insert(salesStaffTicketUsedDailySummaryDto);
				salesStaffTicketUsedDailySummaryDto = null;

				Thread.sleep(10);

			}
			chargeTicketNameItems.clear();
			chargeTicketNameItems = null;

			courseTicketNameItems.clear();
			courseTicketNameItems = null;
		}
		hansokuUserDtoList.clear();
		hansokuUserDtoList = null;

	}

	/**
	 * 日別初回来店動機集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createRaitenDoukiDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		this.raitenDoukiDailySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		//Thread.sleep(100);

		this.raitenDoukiDailySummaryDao.insertRaitenDouki(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		Thread.sleep(100);
	}

	/**
	 * 日別実費・物販区分集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createSalesCtualExpenseGoodsSaleKbnDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		SalesCtualExpenseGoodsSaleKbnDailySummaryDto salesCtualExpenseGoodsSaleKbnDailyDto = new SalesCtualExpenseGoodsSaleKbnDailySummaryDto();

		List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto> salesCtualExpenseGoodsSaleKbnDailySummaryList = this.salesReportTenpoDao.selectActualExpenseGoodsSaleKbn(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		//Thread.sleep(100);

		this.salesCtualExpenseGoodsSaleKbnDailySummaryDao.deleteByDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		for(SalesCtualExpenseGoodsSaleKbnDailySummaryDto salesCtualExpenseGoodsSaleKbnDailySummaryDto : salesCtualExpenseGoodsSaleKbnDailySummaryList){

			Thread.sleep(10);

			salesCtualExpenseGoodsSaleKbnDailyDto.setCompanyCd(task.getCompanyCd());
			salesCtualExpenseGoodsSaleKbnDailyDto.setOfficeCd(task.getOfficeCd());
			salesCtualExpenseGoodsSaleKbnDailyDto.setHanyouCd(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getHanyouCd());
			salesCtualExpenseGoodsSaleKbnDailyDto.setItemCd(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getItemCd());
			salesCtualExpenseGoodsSaleKbnDailyDto.setOpenDate(task.getOpenDate());
			salesCtualExpenseGoodsSaleKbnDailyDto.setItemName(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getItemName());
			salesCtualExpenseGoodsSaleKbnDailyDto.setDspOrder(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getDspOrder());
			salesCtualExpenseGoodsSaleKbnDailyDto.setSalesAmountCash(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getSalesAmountCash());
			salesCtualExpenseGoodsSaleKbnDailyDto.setSalesAmountCredit(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getSalesAmountCredit());
			salesCtualExpenseGoodsSaleKbnDailyDto.setSalesAmount(salesCtualExpenseGoodsSaleKbnDailySummaryDto.getSalesAmount());
			salesCtualExpenseGoodsSaleKbnDailyDto.setRegUser(haUserId);
			salesCtualExpenseGoodsSaleKbnDailyDto.setRegDate(GrDate.getSysTimestamp());
			salesCtualExpenseGoodsSaleKbnDailyDto.setUpdUser(haUserId);
			salesCtualExpenseGoodsSaleKbnDailyDto.setTimeStamp(GrDate.getSysTimestamp());

			this.salesCtualExpenseGoodsSaleKbnDailySummaryDao.insert(salesCtualExpenseGoodsSaleKbnDailyDto);
		}
		salesCtualExpenseGoodsSaleKbnDailySummaryList.clear();
		salesCtualExpenseGoodsSaleKbnDailySummaryList = null;
	}

	/**
	 * 日別業務商品集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createSalesGoodsWorkDailySummary(SalesDailySummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{

		SalesGoodsWorkDailySummaryDto salesGoodsWorkDailySummaryDto = new SalesGoodsWorkDailySummaryDto();

		List<SalesGoodsWorkDailySummaryDto> salesGoodsWorkDailySummaryDtoList = this.salesReportTenpoDao.selectGoodsWorkDailySummary(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		//Thread.sleep(100);

		this.salesGoodsWorkDailySummaryDao.deleteByDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		if(salesGoodsWorkDailySummaryDtoList.size() != 0) {
			for(SalesGoodsWorkDailySummaryDto swgDto : salesGoodsWorkDailySummaryDtoList) {

				Thread.sleep(10);

				//会社コード
				salesGoodsWorkDailySummaryDto.setCompanyCd(task.getCompanyCd());
				//店舗コード
				salesGoodsWorkDailySummaryDto.setOfficeCd(task.getOfficeCd());
				//業務商品ID
				salesGoodsWorkDailySummaryDto.setGoodsWorkId(swgDto.getGoodsWorkId());
				//営業日
				salesGoodsWorkDailySummaryDto.setOpenDate(task.getOpenDate());
				//業務商品名
				salesGoodsWorkDailySummaryDto.setGoodsWorkName(swgDto.getGoodsWorkName());
				//業務商品グループ
				salesGoodsWorkDailySummaryDto.setGoodsGroupWork(swgDto.getGoodsGroupWork());
				//業務商品グループ名
				salesGoodsWorkDailySummaryDto.setGoodsGroupWorkName(this.salesReportTenpoDao.selectGoodsGroupWorkName(task.getCompanyCd(), task.getOfficeCd(),swgDto.getGoodsGroupWork()));
				//使用回数算出表示順
				salesGoodsWorkDailySummaryDto.setUsageCountDspOrder(swgDto.getUsageCountDspOrder());
				//出庫数
				salesGoodsWorkDailySummaryDto.setGoodsOutCnt(swgDto.getGoodsOutCnt());
				//使用人数フラグ
				if(swgDto.getHeadCount() != 0){
					salesGoodsWorkDailySummaryDto.setHeadCountFlag(true);
				} else {
					salesGoodsWorkDailySummaryDto.setHeadCountFlag(false);
				}
				//使用人数
				salesGoodsWorkDailySummaryDto.setHeadCount(swgDto.getHeadCount());
				//登録ユーザ
				salesGoodsWorkDailySummaryDto.setRegUser(haUserId);
				//登録日時
				salesGoodsWorkDailySummaryDto.setRegDate(GrDate.getSysTimestamp());
				//更新ユーザ
				salesGoodsWorkDailySummaryDto.setUpdUser(haUserId);
				//更新日時
				salesGoodsWorkDailySummaryDto.setTimeStamp(GrDate.getSysTimestamp());

				this.salesGoodsWorkDailySummaryDao.insert(salesGoodsWorkDailySummaryDto);
			}
			salesGoodsWorkDailySummaryDtoList.clear();
			salesGoodsWorkDailySummaryDtoList = null;
		}

	}

	/**
	 * 引数に指定した日付文字列(YYYYMMDD)の月末日を取得する
	 * @param date 月末日を取得したい日付
	 * @return
	 */
	private String createMonthEndDate(String date) {
		// null または 空文字 の場合は処理を行わない
		if (date == null || "".equals(date)) return "";

		String result = "";
		try {
			// 引数に指定された月初日の翌月の前日を取得する
			result = GrDate.dateToStr(GrDate.addDate(GrDate.addMonth(GrDate.strToDate3(date.substring(0, 6) + "01", "yyyyMMdd"), 1), -1), "yyyyMMdd");
		} catch (Exception e) {
			// 日付として判断不能な文字列は処理を行わない
			result = "";
		}
		return result;
	}

	/**
	 * 引数に指定した日付の月末日にPOSシステム管理の「当月内予備日数」を加算した日付を取得する.
	 * @param date
	 * @param dto
	 * @return
	 */
	private String createRepeatLimitDate(String date) {
		// null または 空文字 の場合は処理を行わない
		if (date == null || "".equals(date)) return "";

		// POS管理．当月内予備日数が設定されていない場合は引数に指定された日付の月末日をそのまま返却する
		String motnEndDate = createMonthEndDate(date);
		if (this.preliminaryDays == null || this.preliminaryDays == 0) return motnEndDate;

		String result = "";
		try {
			result = GrDate.dateToStr(GrDate.addDate(GrDate.strToDate3(motnEndDate, "yyyyMMdd"), this.preliminaryDays), "yyyyMMdd");
		} catch (Exception e) {
			// 日付として判断不能な文字列は処理を行わない
			result = "";
		}
		return result;
	}

	/**
	 * 帳票からの売上集計を実行しない true
	 * @param companyCd
	 * @return
	 */
	public boolean isNoExecuteWebSalesDailySummary(Integer companyCd) {

		CParamMastDto cParamMastDto = cParamMastDao.selectById(companyCd, "no.execute.web.sales.daily.summary");

		if (cParamMastDto != null && "on".equals(cParamMastDto.getParamValue())) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * エクスパンド向けカスタマイズ判定を設定
	 * @return
	 */
	public boolean isCustomizeExpand(Integer companyCd) {

		if (this.customizeExpandFlg == null) {
			String hmmaCustomizeExpand = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_CUSTOMIZE_EXPAND);
			if (hmmaCustomizeExpand != null && HmConst.PARAM_ON.equals(hmmaCustomizeExpand)) {
				this.customizeExpandFlg = Boolean.TRUE;
			} else {
				this.customizeExpandFlg = Boolean.FALSE;
			}
		}

		return this.customizeExpandFlg;
	}

	/**
	 * 施術時間測定タイマー機能有無の判定を設定
	 * @return
	 */
	public boolean isMeasureTimeMode(Integer companyCd){
		if (this.measureTimeModeFlg == null) {
			String measureTimeMode = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.MEASURE_TIME_MODE);
			if (measureTimeMode != null && HmConst.PARAM_ON.equals(measureTimeMode)) {
				this.measureTimeModeFlg = Boolean.TRUE;
			} else {
				this.measureTimeModeFlg = Boolean.FALSE;
			}
		}
		return this.measureTimeModeFlg;
	}

	/**
	 * 日別売上集計バッチ制御一覧取得。100件まで。
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象営業日
	 * @param 処理ステータス
	 * @return
	 */
	public List<SalesDailySummaryTaskDto> getList(Integer companyCd, Integer officeCd, String openDate, String procStat) {
		return this.salesDailySummaryTaskDao.selectList(companyCd, officeCd, openDate, procStat);
	}
}