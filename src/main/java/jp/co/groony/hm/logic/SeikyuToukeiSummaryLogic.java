package jp.co.groony.hm.logic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.net.ssl.HttpsURLConnection;
import javax.transaction.Status;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryReceiptDao;
import jp.co.groony.hm.dao.SeikyuToukeiMonthlySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiMonthlySummaryReceiptDao;
import jp.co.groony.hm.dao.SeikyuToukeiSummaryTaskDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryReceiptDto;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryReceiptDto;
import jp.co.groony.hm.dto.SeikyuToukeiSummaryTaskDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrLooseTrustHttpsURLConnection;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * 請求統計表集計 ロジック
 * @author y.matsuura
 *
 */
public class SeikyuToukeiSummaryLogic {
/**
  実処理部分
  dTaskとsTaskで共通処理
 */
	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(HmPage.class);
	/**
	 * ユーザートランザクション
	 */
	public UserTransaction userTransaction;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * パラメータマスタ（会社単位）共通DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * 請求統計表バッチ制御DAO
	 */
	public SeikyuToukeiSummaryTaskDao seikyuToukeiSummaryTaskDao;

	/**
	 * 請求統計日別集計Dao
	 */
	public SeikyuToukeiDailySummaryDao seikyuToukeiDailySummaryDao;

	/**
	 * 請求統計日別集計レセコンDao
	 */
	public SeikyuToukeiDailySummaryReceiptDao seikyuToukeiDailySummaryReceiptDao;

	/**
	 * 請求統計月別集計Dao
	 */
	public SeikyuToukeiMonthlySummaryDao seikyuToukeiMonthlySummaryDao;

	/**
	 * 請求統計月別集計レセコンDao
	 */
	public SeikyuToukeiMonthlySummaryReceiptDao seikyuToukeiMonthlySummaryReceiptDao;

	/**
	 * 店舗ID(レセコン用)
	 */
	public String shopId;
	/**
	 * レセプト集計データ
	 */
	public LinkedHashMap<String, Map<String, List<BigDecimal>>> receiptDataMap;

	/**
	 * 項目種別
	 * 小項目：0  大項目：1
	 */
	public String primaryItemKbn;

	/**
	 * レセコン項目名
	 */
	public String receiptName;


	/**
	 * 請求統計集計
	 * @param companyCd	null:全会社
	 * @param officeCd	null:全店舗
	 * @param startDate	yyyyMMdd
	 * @param endDate	yyyyMMdd
	 * @param haUserId
	 * @return
	 */
	public List<Exception> create(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){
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
		List<SeikyuToukeiSummaryTaskDto> taskList =
				this.seikyuToukeiSummaryTaskDao.selectByCoOfOpenDate(
						companyCd, officeCd, startDate, endDate, HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_UNPROCESSED);

		//未処理データの処理を行う
		for(SeikyuToukeiSummaryTaskDto task : taskList){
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
	 * 日別集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createDaySummary(SeikyuToukeiSummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{
		//日別の集計
		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");
		//自費集計
		List<SeikyuToukeiDailySummaryDto> seikyuToukeilDailySummaryList =
				this.seikyuToukeiDailySummaryDao.selectSeikyuToukeiSummary(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		//自費合計集計
		List<SeikyuToukeiDailySummaryDto> seikyuToukeiDailySummaryPrimaryItemList =
				this.seikyuToukeiDailySummaryDao.selectSeikyuToukeiPrimaryItemSummary(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);
		//対象日付の登録データを削除
		this.seikyuToukeiDailySummaryDao.deleteByOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		for(SeikyuToukeiDailySummaryDto stdsDto : seikyuToukeilDailySummaryList) {
			stdsDto.setOpenDate(task.getOpenDate());
			stdsDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
			stdsDto.setRegUser(haUserId);
			stdsDto.setRegDate(GrDate.getSysTimestamp());
			stdsDto.setUpdUser(haUserId);
			stdsDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiDailySummaryDao.insert(stdsDto);
		}

		for(SeikyuToukeiDailySummaryDto stdspiDto : seikyuToukeiDailySummaryPrimaryItemList) {
			stdspiDto.setOpenDate(task.getOpenDate());
			stdspiDto.setGoodsGroup(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_ID);
			stdspiDto.setGoodsGroupName(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_NAME);
			stdspiDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM);
			stdspiDto.setRegUser(haUserId);
			stdspiDto.setRegDate(GrDate.getSysTimestamp());
			stdspiDto.setUpdUser(haUserId);
			stdspiDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiDailySummaryDao.insert(stdspiDto);
		}

	}

	/**
	 * 月別集計作成
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createMonthSummary(SeikyuToukeiSummaryTaskDto task, String haUserId) throws InterruptedException, ParseException{
		//月別の集計
		Date tsOpenMonth = GrDate.strToDate3(task.getOpenDate(), "yyyyMM");

		String mm = GrDate.dateToStr(tsOpenMonth, "yyyyMM").substring(4,6);
		int yyyy = Integer.parseInt(GrDate.dateToStr(tsOpenMonth, "yyyyMM").substring(0,4));

		int month = Integer.parseInt(mm);
		int day = GrDate.getManthEnd(yyyy, month);
		Date endDate = GrDate.changeDate(yyyy, month, day);
		Date openDate = GrDate.changeDate(yyyy, month, 1);

		Timestamp endToDate = GrDate.dateToTimestamp(endDate);
		Timestamp openToDate = GrDate.dateToTimestamp(openDate);
		//自費集計
		List<SeikyuToukeiMonthlySummaryDto> seikyuToukeilMonthlySummaryList =
				this.seikyuToukeiMonthlySummaryDao.selectSeikyuToukeiSummary(task.getCompanyCd(), task.getOfficeCd(), openToDate, endToDate);
		//自費合計集計
		List<SeikyuToukeiMonthlySummaryDto> seikyuToukeiMonthlySummaryPrimaryItemList =
				this.seikyuToukeiMonthlySummaryDao.selectSeikyuToukeiPrimaryItemSummary(task.getCompanyCd(), task.getOfficeCd(), openToDate, endToDate);
		//対象日付の登録データを削除
		this.seikyuToukeiMonthlySummaryDao.deleteByOpenDate(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate());

		for(SeikyuToukeiMonthlySummaryDto stmsDto : seikyuToukeilMonthlySummaryList) {
			stmsDto.setOpenDate(task.getOpenDate());
			stmsDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM);
			stmsDto.setRegUser(haUserId);
			stmsDto.setRegDate(GrDate.getSysTimestamp());
			stmsDto.setUpdUser(haUserId);
			stmsDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiMonthlySummaryDao.insert(stmsDto);
		}

		for(SeikyuToukeiMonthlySummaryDto stmspiDto : seikyuToukeiMonthlySummaryPrimaryItemList) {
			stmspiDto.setOpenDate(task.getOpenDate());
			stmspiDto.setGoodsGroup(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_ID);
			stmspiDto.setGoodsGroupName(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_NAME);
			stmspiDto.setPrimaryItemKbn(HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM);
			stmspiDto.setRegUser(haUserId);
			stmspiDto.setRegDate(GrDate.getSysTimestamp());
			stmspiDto.setUpdUser(haUserId);
			stmspiDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiMonthlySummaryDao.insert(stmspiDto);
		}
	}

	/**
	 * 日別集計作成 - レセコン
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createDaySummaryReceipt(Integer companyCd, Integer officeCd, String openDate, String receiptNum, Map<String, List<BigDecimal>> receiptData, String haUserId) throws InterruptedException, ParseException{

		//項目種別の判別
		if(!receiptNumCheck(receiptNum)) {
			return;
		}

		Integer day = Integer.parseInt(openDate.substring(6, 8));
		List<BigDecimal> mrNumList = receiptData.get("mr_num");
		List<BigDecimal> visNumList = receiptData.get("vis_num");
		List<BigDecimal> totalInjNumList = receiptData.get("total_inj_num");
		List<BigDecimal> oneInjNumList = receiptData.get("one_inj_num");
		List<BigDecimal> twoInjNumList = receiptData.get("two_inj_num");
		List<BigDecimal> threeInjNumList = receiptData.get("three_inj_num");
		List<BigDecimal> fourInjNumList = receiptData.get("four_inj_num");
		List<BigDecimal> fiveOrMoreInjNumList = receiptData.get("five_or_more_inj_num");
		List<BigDecimal> amountFeesList = receiptData.get("amount_fees");
		List<BigDecimal> amountChargedList = receiptData.get("amount_charged");
		List<BigDecimal> amountTotalList = receiptData.get("amount_total");

		SeikyuToukeiDailySummaryReceiptDto stdsrDto = new SeikyuToukeiDailySummaryReceiptDto();
		stdsrDto.setCompanyCd(companyCd);
		stdsrDto.setOfficeCd(officeCd);
		stdsrDto.setOpenDate(openDate);
		stdsrDto.setReceiptKindId(Integer.parseInt(receiptNum));
		stdsrDto.setReceiptKindName(this.receiptName);
		stdsrDto.setPrimaryItemKbn(this.primaryItemKbn);
		stdsrDto.setKarteCount(mrNumList.get(day).intValue());
		stdsrDto.setVisitCount(visNumList.get(day).intValue());
		stdsrDto.setTotalInjuredCount(totalInjNumList.get(day).intValue());
		stdsrDto.setOnePart(oneInjNumList.get(day).intValue());
		stdsrDto.setTwoPart(twoInjNumList.get(day).intValue());
		stdsrDto.setThreePart(threeInjNumList.get(day).intValue());
		stdsrDto.setFourPart(fourInjNumList.get(day).intValue());
		stdsrDto.setFiveOrMorePart(fiveOrMoreInjNumList.get(day).intValue());
		stdsrDto.setCopaymentAmount(amountFeesList.get(day).intValue());
		stdsrDto.setBillingAmount(amountChargedList.get(day).intValue());
		stdsrDto.setTotalAmount(amountTotalList.get(day).intValue());
		stdsrDto.setRegUser(haUserId);
		stdsrDto.setRegDate(GrDate.getSysTimestamp());
		stdsrDto.setUpdUser(haUserId);
		stdsrDto.setUpdDate(GrDate.getSysTimestamp());
		this.seikyuToukeiDailySummaryReceiptDao.deleteById(companyCd, officeCd, openDate , Integer.parseInt(receiptNum), this.primaryItemKbn);
		this.seikyuToukeiDailySummaryReceiptDao.insert(stdsrDto);

	}

	/**
	 * 月別集計作成 - レセコン
	 * 各種Listにおいてindex(0)は月合計が入っている
	 * @param task
	 * @param haUserId
	 * @throws InterruptedException
	 * @throws ParseException
	 */
	private void createMonthSummaryReceipt(Integer companyCd, Integer officeCd, String openDate, String receiptNum, Map<String, List<BigDecimal>> receiptData, String haUserId) throws InterruptedException, ParseException{
		//項目種別の判別
		if(!receiptNumCheck(receiptNum)) {
			return;
		}

		List<BigDecimal> mrNumList = receiptData.get("mr_num");
		List<BigDecimal> visNumList = receiptData.get("vis_num");
		List<BigDecimal> totalInjNumList = receiptData.get("total_inj_num");
		List<BigDecimal> oneInjNumList = receiptData.get("one_inj_num");
		List<BigDecimal> twoInjNumList = receiptData.get("two_inj_num");
		List<BigDecimal> threeInjNumList = receiptData.get("three_inj_num");
		List<BigDecimal> fourInjNumList = receiptData.get("four_inj_num");
		List<BigDecimal> fiveOrMoreInjNumList = receiptData.get("five_or_more_inj_num");
		List<BigDecimal> amountFeesList = receiptData.get("amount_fees");
		List<BigDecimal> amountChargedList = receiptData.get("amount_charged");
		List<BigDecimal> amountTotalList = receiptData.get("amount_total");

		SeikyuToukeiMonthlySummaryReceiptDto stmsrDto = new SeikyuToukeiMonthlySummaryReceiptDto();
		stmsrDto.setCompanyCd(companyCd);
		stmsrDto.setOfficeCd(officeCd);
		stmsrDto.setOpenDate(openDate);
		stmsrDto.setReceiptKindId(Integer.parseInt(receiptNum));
		stmsrDto.setReceiptKindName(this.receiptName);
		stmsrDto.setPrimaryItemKbn(this.primaryItemKbn);
		stmsrDto.setKarteCount(mrNumList.get(0).intValue()); 						//index(0) 月合計
		stmsrDto.setVisitCount(visNumList.get(0).intValue()); 						//index(0) 月合計
		stmsrDto.setTotalInjuredCount(totalInjNumList.get(0).intValue()); 			//index(0) 月合計
		stmsrDto.setOnePart(oneInjNumList.get(0).intValue()); 						//index(0) 月合計
		stmsrDto.setTwoPart(twoInjNumList.get(0).intValue()); 						//index(0) 月合計
		stmsrDto.setThreePart(threeInjNumList.get(0).intValue()); 					//index(0) 月合計
		stmsrDto.setFourPart(fourInjNumList.get(0).intValue()); 						//index(0) 月合計
		stmsrDto.setFiveOrMorePart(fiveOrMoreInjNumList.get(0).intValue()); 			//index(0) 月合計
		stmsrDto.setCopaymentAmount(amountFeesList.get(0).intValue()); 				//index(0) 月合計
		stmsrDto.setBillingAmount(amountChargedList.get(0).intValue()); 				//index(0) 月合計
		stmsrDto.setTotalAmount(amountTotalList.get(0).intValue()); 					//index(0) 月合計
		stmsrDto.setRegUser(haUserId);
		stmsrDto.setRegDate(GrDate.getSysTimestamp());
		stmsrDto.setUpdUser(haUserId);
		stmsrDto.setUpdDate(GrDate.getSysTimestamp());
		this.seikyuToukeiMonthlySummaryReceiptDao.deleteById(companyCd, officeCd, openDate , Integer.parseInt(receiptNum), this.primaryItemKbn);
		this.seikyuToukeiMonthlySummaryReceiptDao.insert(stmsrDto);

	}


	/**
	 * 請求統計表集計バッチ制御テーブルのデータ1件分のデータ作成
	 * @param task
	 * @param haUserId
	 * @throws Exception
	 */
	private void createSummary(SeikyuToukeiSummaryTaskDto task, String haUserId) throws Exception{
		try{

			this.userTransaction.begin();

			//処理ステータスを処理中に変更
			task.setProcStat(HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_PROCESSING);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.seikyuToukeiSummaryTaskDao.update(task);

			this.userTransaction.commit();

			//更新日時が変わったので再取得
			task = this.seikyuToukeiSummaryTaskDao.selectById(task.getCompanyCd(), task.getOfficeCd(), task.getProcNo());

			this.userTransaction.begin();

			if(8 == task.getOpenDate().length()) {
				//日別集計　yyyyMMdd(8桁)
				this.createDaySummary(task, haUserId);
			} else {
				//月別集計　yyyyMMdd(6桁)
				this.createMonthSummary(task, haUserId);
			}
			//レセコンデータ集計
			this.createReceiptData(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate(), task.getOpenDate(), HmConst.BATCH_SYSTEM_USERID);

			Thread.sleep(100);

			task.setProcStat(HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_PROCESSED);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.seikyuToukeiSummaryTaskDao.update(task);

			this.userTransaction.commit();
			//Thread.sleep(100);

		}catch(Exception e){
			clog.error(e.getMessage(), e);

			this.userTransaction.rollback();
			this.userTransaction.begin();

			task.setProcStat(HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_ERROR);
			String msg = e.getMessage();
			if(!GrStr.isBlank(msg) && msg.length() > 200)msg = msg.substring(0, 200);
			task.setProcResultMsg(msg);
			task.setProcDate(GrDate.getSysTimestamp());
			task.setUpdUser(haUserId);
			this.seikyuToukeiSummaryTaskDao.update(task);

			this.userTransaction.commit();
			Thread.sleep(100);

			throw e;
		}
	}

	/**
	 * 請求統計表集計バッチ制御のデータ作成
	 *  処理が行われていない場合データを作成し、インサートする。
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	public int insertSeikyuToukeiSummaryTask(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){
		//対象店舗
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();
		if(companyCd != null && officeCd != null){
			OfficeDto office = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
			if(office != null)officeList.add(office);
		}else if(companyCd != null && officeCd == null){
			officeList.addAll(this.officeDao.selectByCoCd(companyCd));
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
						boolean existData = this.seikyuToukeiSummaryTaskDao.selectIsExistUnprocessedDataByCoOfOpenDate(office.getCompanyCd(), office.getOfficeCd(), GrDate.timestampToStr(tsStartDate, "yyyyMMdd"));

						//データが存在しない場合、未処理データをインサートする
						if(!existData){
							SeikyuToukeiSummaryTaskDto seikyuToukeiSummaryTaskDto = new SeikyuToukeiSummaryTaskDto();

							seikyuToukeiSummaryTaskDto.setCompanyCd(office.getCompanyCd());
							seikyuToukeiSummaryTaskDto.setOfficeCd(office.getOfficeCd());
							seikyuToukeiSummaryTaskDto.setOpenDate(GrDate.timestampToStr(tsStartDate, "yyyyMMdd"));
							seikyuToukeiSummaryTaskDto.setProcStat(HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_UNPROCESSED);
							seikyuToukeiSummaryTaskDto.setRegUser(haUserId);
							seikyuToukeiSummaryTaskDto.setRegDate(GrDate.getSysTimestamp());
							seikyuToukeiSummaryTaskDto.setUpdUser(haUserId);
							seikyuToukeiSummaryTaskDto.setTimestamp(GrDate.getSysTimestamp());

							cnt += this.seikyuToukeiSummaryTaskDao.insert(seikyuToukeiSummaryTaskDto);
						}
					}
					tsStartDate = GrDate.addDate(tsStartDate, 1);
				}

		return cnt;
	}

	/**
	 * 請求統計表集計バッチ制御のデータ作成
	 *  処理が行われていない場合データを作成し、インサートする。
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	public int insertSeikyuToukeiMonthlySummaryTask(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId){
		//対象店舗
		List<OfficeDto> officeList = new ArrayList<OfficeDto>();
		if(companyCd != null && officeCd != null){
			OfficeDto office = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
			if(office != null)officeList.add(office);
		}else if(companyCd != null && officeCd == null){
			officeList.addAll(this.officeDao.selectByCoCd(companyCd));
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

				//未処理データが存在するか
				boolean existData = this.seikyuToukeiSummaryTaskDao.selectIsExistUnprocessedDataByCoOfOpenDate(office.getCompanyCd(), office.getOfficeCd(), GrDate.dateToStr(tsStartDate, "yyyyMM"));

				//未処理データが存在しない場合、未処理データをインサートする
				if(!existData){
					SeikyuToukeiSummaryTaskDto seikyuToukeiSummaryTaskDto = new SeikyuToukeiSummaryTaskDto();

					seikyuToukeiSummaryTaskDto.setCompanyCd(office.getCompanyCd());
					seikyuToukeiSummaryTaskDto.setOfficeCd(office.getOfficeCd());
					seikyuToukeiSummaryTaskDto.setOpenDate(GrDate.dateToStr(tsStartDate, "yyyyMM"));
					seikyuToukeiSummaryTaskDto.setProcStat(HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_UNPROCESSED);
					seikyuToukeiSummaryTaskDto.setRegUser(haUserId);
					seikyuToukeiSummaryTaskDto.setRegDate(GrDate.getSysTimestamp());
					seikyuToukeiSummaryTaskDto.setUpdUser(haUserId);
					seikyuToukeiSummaryTaskDto.setTimestamp(GrDate.getSysTimestamp());

					cnt += this.seikyuToukeiSummaryTaskDao.insert(seikyuToukeiSummaryTaskDto);
				}

			}

			tsStartDate = GrDate.addMonth(tsStartDate, 1);
		}

		return cnt;
	}

	/**
	 * レセコンデータの作成
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 * @throws NoSuchAlgorithmException
	 * @throws KeyManagementException
	 */
	public void createReceiptData(Integer companyCd, Integer officeCd, String startDate, String endDate, String haUserId) throws KeyManagementException, NoSuchAlgorithmException, ParseException{

		//cParamMastからshop_idの検索
		String vParamCd = HmConst.HMMA021_SEIKYU_TOUKEI_SHOPID + "." + officeCd;
		CParamMastDto cParamMastDto = cParamMastDao.selectById(companyCd, vParamCd);
		if(null != cParamMastDto) {
			this.shopId = cParamMastDto.getParamValue();
		}else {
			return;
		}

		Date tsStartDate = null;
		String strStartDate = null;
		String pDate = null;
		try {
		if (startDate != null) {
			tsStartDate = GrDate.strToDate3(startDate.substring(0, 6), "yyyyMM");
		}
		if(tsStartDate == null)tsStartDate = GrDate.strToDate3(GrDate.getSysDateTimeStr("yyyyMM"), "yyyyMM");
		strStartDate = GrDate.dateToStr(tsStartDate, "yyyyMM");
		pDate = GrDate.dateToStr(tsStartDate, "yyyy-M");
		} catch (ParseException e) {
			// エラー
			throw new SRuntimeException("Eapp0001");
		}
		String apiUrl = this.hmCommonLogic.getStrParam(null, null, HmConst.SEIKYU_TOUKEI_RECEIPT_API_URL);

		//apiUrl = "https://153.127.216.91/ajax/getstatistics.php"; //テスト時利用

		//レセコンデータ取得のためのAPI URL
		String strUrl = apiUrl + "?" + "date=" + pDate + "&apikey=" + HmConst.SEIKYU_TOUKEI_RECEIPT_API_KEY + "&shopid=" + this.shopId;

		try {
            URL url = new URL(strUrl);
            HttpsURLConnection conn =  GrLooseTrustHttpsURLConnection.makeConnection(url);

            InputStream in = conn.getInputStream();

			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			StringBuilder out = new StringBuilder();
			String line;

			while ((line = reader.readLine()) != null) {
				out.append(line);
			}
			String outStr =out.toString();

			if(this.isJsonError(outStr)) {
				reader.close();
				conn.disconnect();
				return;
			}

			this.receiptDataMap = JSON.decode(outStr);

			reader.close();

			conn.disconnect();

        } catch (MalformedURLException e) {
           throw new SRuntimeException("Eapp0001");

        } catch (IOException e) {
            throw new SRuntimeException("Eapp0001");
        }

		for(Map.Entry<String, Map<String, List<BigDecimal>>> em : this.receiptDataMap.entrySet()) {
			String receiptNum = em.getKey();
			if(receiptNum.equals(""))continue;
			Map<String, List<BigDecimal>> receiptData = em.getValue();
			try {
				if(8 == startDate.length()) {
					this.createDaySummaryReceipt(companyCd, officeCd, startDate, receiptNum, receiptData, haUserId);
				}else if(6 == startDate.length()) {
					this.createMonthSummaryReceipt(companyCd, officeCd, strStartDate, receiptNum, receiptData, haUserId);
				}
			} catch (InterruptedException e) {}
		}
	}

	/**
	 * リスト内数値の合計
	 * @param list
	 * @return
	 */
	public int sumList(List<BigDecimal> list) {
			//int sum = 0;
			BigDecimal sum = new BigDecimal(0);
			for (int i= 0; i < list.size(); i++) {
				sum = sum.add(list.get(i));
			}

			return sum.intValue();
		}

	/**
	 * JSONデータのチェック
	 * APIキー不正時：notkey
	 * 店舗ID指定無し：notshop
	 * 該当患者データ無し：data get error
	 * @param s
	 * @return
	 */
	public Boolean isJsonError(String s) {
		String firstStr = s.substring(0,1);
		if(firstStr.equals("{")) return false;
		clog.error("レセコンデータ取得エラー：" + s);
		return true;

	}

	/**
	 * レセコン種別番号の判別
	 * @param receiptNum
	 * @return
	 */
	public boolean receiptNumCheck(String receiptNum) {
		switch(Integer.parseInt(receiptNum)) {
		case 1:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_KOKUHO_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 2:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_KYOUKAI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 3:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_KUMIAI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 4:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_KYOUSAI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 5:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_KOUKOU_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 6:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_HIYATOI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 7:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_SENIN_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 8:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_TAISYOKU_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 9:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_ZIEIKAN_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 10:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_BOSHI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 11:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_SHINSYOUSYA_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 12:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_HIBAKU_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 13:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_NYUUYOUZI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 14:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_ROUZIN_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 15:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_SEIKATSUHOGO_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 16:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_SONOTA_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM;
			break;
		case 17:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_ZIBAISEKI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM;
			break;
		case 18:
			receiptName = HmConst.SEIKYU_TOUKEI_SUMMARY_ROUSAI_NAME;
			primaryItemKbn = HmConst.SEIKYU_TOUKEI_SUMMARY_PRIMARY_ITEM;
			break;
		default:
			return false;
		}
		return true;
	}

}
