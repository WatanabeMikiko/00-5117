/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/Hmma027Logic.java,v 1.8 2010/09/06 08:40:39 anzawa Exp $
 * VERSION   : $Revision: 1.8 $
 * DATE      : $Date: 2010/09/06 08:40:39 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.dao.AccountingPeriodDao;
import jp.co.groony.hm.dao.AccountingYearDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.SalesObjectivesDailyDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyDao;
import jp.co.groony.hm.dao.SalesObjectivesMonthlyStaffDao;
import jp.co.groony.hm.dto.AccountingPeriodDto;
import jp.co.groony.hm.dto.AccountingYearDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;

/**
 * 目標管理
 * @author fukuie
 *
 */
public class Hmma027Logic extends HmmaLogic {

	/**
	 * 目標設定DAO
	 */
	public ObjectivesDao objectivesDao;

	/**
	 * 売上目標（月単位）DAO
	 */
	public SalesObjectivesMonthlyDao salesObjectivesMonthlyDao;
	/**
	 * 売上目標（月単位 担当者別）DAO
	 */
	public SalesObjectivesMonthlyStaffDao salesObjectivesMonthlyStaffDao;

	/**
	 * 売上目標（日単位）DAO
	 */
	public SalesObjectivesDailyDao salesObjectivesDailyDao;
	
	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 目標日付の最新日付を取得する。
	 */
	public String selectDate(Integer companyCd, Integer officeCd){
		return this.salesObjectivesMonthlyDao.selectToDate(companyCd, officeCd);
	}

	/**
	 * 会計年度DAO
	 */
	public AccountingYearDao accountingYearDao;

	/**
	 * 会計期間DAO
	 */
	public AccountingPeriodDao accountingPeriodDao;

	/**
	 * 日別に合計値をもとめたリストを取得
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param year		年
	 * @param month		月
	 */
	public List<ObjectivesDto> selectDailyObjectives(
			Integer companyCd, Integer officeCd, Integer year, Integer month) throws Exception{

		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));

		//月間売上実績取得
		List<ObjectivesDto> objItems = this.objectivesDao.selectSalesObjectivesDay(companyCd, officeCd, date);

		return objItems;
	}

	/**
	 * 月の売上目標取得
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param year		年
	 * @param month		月
	 */
	public Integer selectMonthTotalSalesObjectives(
			Integer companyCd,Integer officeCd,Integer year,Integer month) throws Exception{

		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));

		//月の売上目標取得
		Integer monthProceeds = this.objectivesDao.selectSalesObjectivesMonth(companyCd, officeCd, date);

		return monthProceeds;
	}

	/**
	 * 会計年度から期を算出する。
	 *
	 * @param companyCd	会社コード
	 * @param date		日付
	 * @return 会計期間DTOリスト
	 * @throws ParseException
	 */
	protected List<AccountingPeriodDto> getApDto(Integer companyCd, Date date) {

		//会計年度
		AccountingYearDto ayDto = accountingYearDao.selectById(companyCd);

		// 2010/10/05 hamada add
		if (ayDto == null) return null;


		Calendar calAyBeginning = Calendar.getInstance();
		Calendar calAyEnding = Calendar.getInstance();

		calAyBeginning.setTime(ayDto.getBeginning());
		calAyEnding.setTime(ayDto.getEnding());

		//会計期間リスト
		List<AccountingPeriodDto> apList = accountingPeriodDao.selectByCompanyCd(companyCd);
		Calendar calApBeginning = Calendar.getInstance();
		Calendar calApEnding = Calendar.getInstance();

		// 2010/10/04 hamada add
		//if (date == null) return apList;
		if (date == null || apList.size() == 0) return apList;

		AccountingPeriodDto lastApDto = apList.get(apList.size()-1);

		calApBeginning.setTime(lastApDto.getEnding());
		calApBeginning.add(Calendar.MONTH, 1);
		calApEnding.setTime(calApBeginning.getTime());
		calApEnding.add(Calendar.MONTH, 11);

		//会計期間
		AccountingPeriodDto apDto = new AccountingPeriodDto();

		Integer period = lastApDto.getPeriod() + 1;

		apDto.setCompanyCd(companyCd);											//会社コード
		apDto.setPeriod(period);												//期
		apDto.setBeginning(GrDate.cnvDate2SqlDate(calApBeginning.getTime()));	//期首
		apDto.setEnding(GrDate.cnvDate2SqlDate(calApEnding.getTime()));			//期末

		while (date.after(calApBeginning.getTime())) {

			apList.add(apDto);

			calApBeginning.setTime(calApEnding.getTime());
			calApBeginning.add(Calendar.MONTH, 1);
			calApEnding.setTime(calApBeginning.getTime());
			calApEnding.add(Calendar.MONTH, 11);

			period++;

			apDto = new AccountingPeriodDto();
			apDto.setCompanyCd(companyCd);											//会社コード
			apDto.setPeriod(period);												//期
			apDto.setBeginning(GrDate.cnvDate2SqlDate(calApBeginning.getTime()));	//期首
			apDto.setEnding(GrDate.cnvDate2SqlDate(calApEnding.getTime()));			//期末

		}

		apList.add(apDto);

		return apList;
	}

	/**
	 * 月のコースチケット売上目標取得
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @param year		年
	 * @param month		月
	 */
	public Integer selectMonthTotalCourseTicketsTotal(
			Integer companyCd,Integer officeCd,Integer year,Integer month) throws Exception{

		//集計月作成（1日）
		Timestamp date = GrDate.dateToTimestamp(GrDate.strToDate3(year+ "/" + month + "/1" , "yyyy/MM/dd"));

		//月の売上目標取得
		Integer monthCourseTicketsProceeds = this.objectivesDao.selectSalesCourseTicketsObjectivesProceedsMonth(companyCd, officeCd, date);

		return monthCourseTicketsProceeds;
	}
}
