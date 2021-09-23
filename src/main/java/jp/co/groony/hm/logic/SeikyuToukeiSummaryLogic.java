package jp.co.groony.hm.logic;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.transaction.Status;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SeikyuToukeiDailySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiMonthlySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiSummaryTaskDao;
import jp.co.groony.hm.dao.SeikyuToukeiTotalDailySummaryDao;
import jp.co.groony.hm.dao.SeikyuToukeiTotalMonthlySummaryDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiSummaryTaskDto;
import jp.co.groony.hm.dto.SeikyuToukeiTotalDailySummaryDto;
import jp.co.groony.hm.dto.SeikyuToukeiTotalMonthlySummaryDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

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
	 * オフィスDAO
	 */
	public OfficeDao officeDao;


	/**
	 * 請求統計表バッチ制御DAO
	 */
	public SeikyuToukeiSummaryTaskDao seikyuToukeiSummaryTaskDao;

	/**
	 * 請求統計日別集計Dao
	 */
	public SeikyuToukeiDailySummaryDao seikyuToukeiDailySummaryDao;

	/**
	 * 請求統計（合計）日別集計Dao
	 */
	public SeikyuToukeiTotalDailySummaryDao seikyuToukeiTotalDailySummaryDao;

	/**
	 * 請求統計月別集計Dao
	 */
	public SeikyuToukeiMonthlySummaryDao seikyuToukeiMonthlySummaryDao;

	/**
	 * 請求統計（合計）月別集計Dao
	 */
	public SeikyuToukeiTotalMonthlySummaryDao seikyuToukeiTotalMonthlySummaryDao;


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
		//APIでのレセコンデータ
		//日別の集計

		Timestamp tsOpenDate = GrDate.strToTimestamp(task.getOpenDate(), "yyyyMMdd");

		List<SeikyuToukeiDailySummaryDto> seikyuToukeilDailySummaryList =
				this.seikyuToukeiDailySummaryDao.selectSeikyuToukeiSummary(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		List<SeikyuToukeiTotalDailySummaryDto> seikyuToukeiTotalDailySummaryList =
				this.seikyuToukeiTotalDailySummaryDao.selectSeikyuToukeiTotalSummary(task.getCompanyCd(), task.getOfficeCd(), tsOpenDate);

		this.seikyuToukeiDailySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate() ,"0");
		this.seikyuToukeiTotalDailySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate() ,"0");

		for(SeikyuToukeiDailySummaryDto stdsDto : seikyuToukeilDailySummaryList) {
			stdsDto.setOpenDate(task.getOpenDate());
			stdsDto.setRegUser(haUserId);
			stdsDto.setRegDate(GrDate.getSysTimestamp());
			stdsDto.setUpdUser(haUserId);
			stdsDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiDailySummaryDao.insert(stdsDto);
		}

		for(SeikyuToukeiTotalDailySummaryDto sttdsDto : seikyuToukeiTotalDailySummaryList) {
			sttdsDto.setOpenDate(task.getOpenDate());
			sttdsDto.setTotalItemId(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_ID);
			sttdsDto.setTotalItemName(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_NAME);
			sttdsDto.setRegUser(haUserId);
			sttdsDto.setRegDate(GrDate.getSysTimestamp());
			sttdsDto.setUpdUser(haUserId);
			sttdsDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiTotalDailySummaryDao.insert(sttdsDto);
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
		//APIでのレセコンデータ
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

		List<SeikyuToukeiMonthlySummaryDto> seikyuToukeilMonthlySummaryList =
				this.seikyuToukeiMonthlySummaryDao.selectSeikyuToukeiSummary(task.getCompanyCd(), task.getOfficeCd(), openToDate, endToDate);

		List<SeikyuToukeiTotalMonthlySummaryDto> seikyuToukeiTotalMonthlySummaryList =
				this.seikyuToukeiTotalMonthlySummaryDao.selectSeikyuToukeiTotalSummary(task.getCompanyCd(), task.getOfficeCd(), openToDate, endToDate);

		this.seikyuToukeiMonthlySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate() ,HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_KBN);
		this.seikyuToukeiTotalMonthlySummaryDao.deleteById(task.getCompanyCd(), task.getOfficeCd(), task.getOpenDate() ,HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_KBN);

		for(SeikyuToukeiMonthlySummaryDto stmsDto : seikyuToukeilMonthlySummaryList) {
			stmsDto.setOpenDate(task.getOpenDate());
			stmsDto.setRegUser(haUserId);
			stmsDto.setRegDate(GrDate.getSysTimestamp());
			stmsDto.setUpdUser(haUserId);
			stmsDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiMonthlySummaryDao.insert(stmsDto);
		}

		for(SeikyuToukeiTotalMonthlySummaryDto sttmsDto : seikyuToukeiTotalMonthlySummaryList) {
			sttmsDto.setOpenDate(task.getOpenDate());
			sttmsDto.setTotalItemId(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_ID);
			sttmsDto.setTotalItemName(HmConst.SEIKYU_TOUKEI_SUMMARY_ZIHI_NAME);
			sttmsDto.setRegUser(haUserId);
			sttmsDto.setRegDate(GrDate.getSysTimestamp());
			sttmsDto.setUpdUser(haUserId);
			sttmsDto.setUpdDate(GrDate.getSysTimestamp());

			this.seikyuToukeiTotalMonthlySummaryDao.insert(sttmsDto);
		}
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
}
