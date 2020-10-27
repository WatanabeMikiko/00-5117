/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma027/ObjectivesDao.java,v 1.6 2010/09/06 08:40:39 anzawa Exp $
 * VERSION   : $Revision: 1.6 $
 * DATE      : $Date: 2010/09/06 08:40:39 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma027;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 目標設定DAO
 * @author fukuie
 *
 */
@S2Dao(bean=ObjectivesDto.class)
public interface ObjectivesDao {

	/**
	 * 商品別目標売上金額
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'YYYY-MM-DD') AS openDate, " +
				"day.week_cd AS weekCd, " +
				"day.week_text AS weekText, " +
				"CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
				"SUM(sogg.objectives_proceeds) AS objectivesTotal, " +
				"sod.objectives_proceeds AS objectivesProceedsDaily,  " +
				"sod.course_tickets_objectives_proceeds AS course_tickets_objectives_proceedsTotal " +
			"FROM ( " +
				"SELECT " +
					"to_char(to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count),'YYYY-MM-DD') AS open_date, " +
					"EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + cast_days_interval(days_count)) + 1 AS week_cd," +
					"get_week_disp(EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + cast_days_interval(days_count)) + 1) AS week_text " +
				"FROM " +
					"days " +
				"WHERE " +
					"days_count < " +
						"case date_part('month', to_date(/*date*/, 'YYYY-MM-DD')) " +
							"when 1 then 31 " +
							"when 2 then " +
								"case date_part('doy', to_date(to_char(to_date(/*date*/, 'YYYY-MM-DD'), 'yyyy-12-31'), 'yyyy-mm-dd')) " +
									"when 365 then 28 " +
									"else 29 " +
								"end " +
							"when 3 then 31 " +
							"when 4 then 30 " +
							"when 5 then 31 " +
							"when 6 then 30 " +
							"when 7 then 31 " +
							"when 8 then 31 " +
							"when 9 then 30 " +
							"when 10 then 31 " +
							"when 11 then 30 " +
							"when 12 then 31 " +
						"end " +
			") AS day " +
			"LEFT JOIN " +
				"holiday hol " +
			"ON " +
				"hol.company_cd = /*companyCd*/ " +
				"AND hol.office_cd = /*officeCd*/ " +
				"AND NOT hol.cancel_flg " +
				"AND day.open_date = to_char( hol.hol_holiday ,'YYYY-MM-DD' ) " +
			"LEFT JOIN " +
				"sales_objectives_goods_group sogg " +
			"ON " +
				"sogg.company_cd = /*companyCd*/ " +
				"AND sogg.office_cd = /*officeCd*/ " +
				"AND to_char(sogg.objectives_date,'YYYY-MM-DD') = day.open_date " +
			"LEFT JOIN " +
				"sales_objectives_daily sod " +
			"ON " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.office_cd = /*officeCd*/ " +
				"AND to_char(sod.objectives_date,'YYYY-MM-DD') = day.open_date " +
			"GROUP BY " +
				"day.open_date,day.week_cd,day.week_text,hol.hol_holiday, sod.objectives_proceeds, sod.course_tickets_objectives_proceeds " +
			"ORDER BY " +
				"day.open_date ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date"})
	public List<ObjectivesDto> selectSalesObjectivesGoods( Integer companyCd,Integer officeCd, Timestamp date );


	/**
	 * 日別目標売上金額
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"to_timestamp(day.open_date,'YYYY-MM-DD') AS openDate, " +
				"day.week_cd AS weekCd, " +
				"day.week_text AS weekText, " +
				"CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
				"sod.objectives_proceeds AS objectivesTotal,  " +
				"sod.course_tickets_objectives_proceeds AS courseTicketsObjectivesTotal " +

			"FROM ( " +
				"SELECT " +
					"to_char(to_date(/*date*/, 'YYYY-MM-DD') + (cast('1 days' AS INTERVAL) * days_count),'YYYY-MM-DD') AS open_date, " +
					"EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + cast_days_interval(days_count)) + 1 AS week_cd," +
					"get_week_disp(EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD') + cast_days_interval(days_count)) + 1) AS week_text " +
				"FROM " +
					"days " +
				"WHERE " +
					"days_count < " +
						"case date_part('month', to_date(/*date*/, 'YYYY-MM-DD')) " +
							"when 1 then 31 " +
							"when 2 then " +
								"case date_part('doy', to_date(to_char(to_date(/*date*/, 'YYYY-MM-DD'), 'yyyy-12-31'), 'yyyy-mm-dd')) " +
									"when 365 then 28 " +
									"else 29 " +
								"end " +
							"when 3 then 31 " +
							"when 4 then 30 " +
							"when 5 then 31 " +
							"when 6 then 30 " +
							"when 7 then 31 " +
							"when 8 then 31 " +
							"when 9 then 30 " +
							"when 10 then 31 " +
							"when 11 then 30 " +
							"when 12 then 31 " +
						"end " +
			") AS day " +
			"LEFT JOIN " +
				"holiday hol " +
			"ON " +
				"hol.company_cd = /*companyCd*/ " +
				"AND hol.office_cd = /*officeCd*/ " +
				"AND NOT hol.cancel_flg " +
				"AND day.open_date = to_char( hol.hol_holiday ,'YYYY-MM-DD' ) " +

			"LEFT JOIN " +
				"sales_objectives_daily sod " +
			"ON " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.office_cd = /*officeCd*/ " +
				"AND to_char(sod.objectives_date,'YYYY-MM-DD') = day.open_date " +
			"ORDER BY " +
				"day.open_date ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date"})
	public List<ObjectivesDto> selectSalesObjectivesDay( Integer companyCd,Integer officeCd, Timestamp date );


	/**
	 * ひと月の目標売上金額(SalesObjectivesGoodsGroupテーブル)
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(sogg.objectives_proceeds) " +
			"FROM " +
				"sales_objectives_goods_group sogg " +
			"WHERE " +
				"sogg.company_cd = /*companyCd*/ " +
				"AND sogg.office_cd = /*officeCd*/ " +
				"AND to_char(sogg.objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') "
			)
	@Arguments( { "companyCd", "officeCd", "date"})
	public Integer selectSalesObjectivesGoodsGroupTotal( Integer companyCd,Integer officeCd, Timestamp date );

	/**
	 * ひと月の目標売上金額
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(sod.objectives_proceeds) " +
			"FROM " +
				"sales_objectives_daily sod " +
			"WHERE " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.office_cd = /*officeCd*/ " +
				"AND to_char(sod.objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') "
			)
	@Arguments( { "companyCd", "officeCd", "date"})
	public Integer selectSalesObjectivesMonth( Integer companyCd,Integer officeCd, Timestamp date );

	/**
	 * その年の目標売上金額
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(som.objectives_proceeds) " +
			"FROM " +
				"sales_objectives_monthly som " +
			"WHERE " +
				"som.company_cd = /*companyCd*/ " +
				"AND som.office_cd = /*officeCd*/ " +
				"AND som.objectives_date >= to_date(/*beginning*/,'YYYY-MM-DD') " +
				"AND som.objectives_date <= to_date(/*ending*/,'YYYY-MM-DD') "
			)
	@Arguments( { "companyCd", "officeCd", "beginning", "ending"})
	public Integer selectSalesObjectivesYear( Integer companyCd,Integer officeCd, Date beginning, Date ending );
	
	/**
	 * その年の目標売上金額(担当者別)
	 * @param 会社コード、オフィスコード、施術担当者ID、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(soms.objectives_proceeds) " +
			"FROM " +
				"sales_objectives_monthly_staff soms " +
			"WHERE " +
				"soms.company_cd = /*companyCd*/ " +
				"AND soms.office_cd = /*officeCd*/ " +
				"AND soms.ha_user_id = /*haUser*/ " +
				"AND soms.objectives_date >= to_date(/*beginning*/,'YYYY-MM-DD') " +
				"AND soms.objectives_date <= to_date(/*ending*/,'YYYY-MM-DD') "
			)
	@Arguments( { "companyCd", "officeCd", "haUser","beginning", "ending"})
	public Integer selectSalesObjectivesYearHaUser( Integer companyCd,Integer officeCd, String haUser ,Date beginning, Date ending );


	/**
	 * 年別目標売上金額
	 * @param companyCd	会社コード、オフィスコード
	 * @param officeCd	オフィスコード
	 * @param date		開始日付
	 * @param years		表示月数
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	to_timestamp(day.open_date,'YYYY-MM') AS openDate, " +
			"	som.objectives_proceeds AS objectivesTotal " +
			"FROM ( " +
			"	SELECT " +
//			"		to_char(to_date(to_char(to_date(/*date*/, 'YYYY-MM-DD'),'YYYY') || '-' || to_char(days_count,'00'),'YYYY-MM'),'YYYY-MM') AS open_date " +
			"		to_char(to_date(/*date*/, 'YYYY-MM-DD') + CAST(to_char(days_count, '00') || ' months' AS INTERVAL), 'YYYY-MM') AS open_date " +
			"	FROM " +
			"		days " +
			"	WHERE " +
			"		days_count BETWEEN 0 AND /*years*/ " +
			"	) AS day " +
			"	LEFT JOIN " +
			"		sales_objectives_Monthly som " +
			"	ON " +
			"		som.company_cd = /*companyCd*/ " +
			"		AND som.office_cd = /*officeCd*/ " +
			"		AND to_char(som.objectives_date,'YYYY-MM') = day.open_date " +
			"	ORDER BY " +
			"		day.open_date ASC "
			)
	@Arguments( { "companyCd", "officeCd", "date", "years"})
	public List<ObjectivesDto> selectYearMonthObjectives( Integer companyCd,Integer officeCd, Date date, Integer years );

	/**
	 * ひと月のコースチケット目標売上金額
	 * @param 会社コード、オフィスコード、集計月の日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(sod.course_tickets_objectives_proceeds) " +
			"FROM " +
				"sales_objectives_daily sod " +
			"WHERE " +
				"sod.company_cd = /*companyCd*/ " +
				"AND sod.office_cd = /*officeCd*/ " +
				"AND to_char(sod.objectives_date,'YYYY-MM') = to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM') "
			)
	@Arguments( { "companyCd", "officeCd", "date"})
	public Integer selectSalesCourseTicketsObjectivesProceedsMonth( Integer companyCd,Integer officeCd, Timestamp date );

}
