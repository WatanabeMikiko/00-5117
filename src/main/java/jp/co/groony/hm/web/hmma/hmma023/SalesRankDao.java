/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.math.BigDecimal;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=SalesRankDto.class)
public interface SalesRankDao {

	/**
	 * 分析期間の日付を売上上位から20％SELECT
	 * @param companyCd
	 * @param time
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param limit
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	day " +
			"FROM " +
			"	("+
			"	SELECT " +
			"		COALESCE(sumSalTotal,0 )as salesUp, " +
			"		day " +
			"	FROM " +
			"		( " +
			"			SELECT " +
			"				sum(sal_total) as sumSalTotal, " +
			"				to_char(sal_open_date,'yyyy/MM/dd') as sss " +
			"			FROM " +
			"				sales " +
			"			WHERE " +
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				to_char(sal_open_date,'yyyy/MM/dd') BETWEEN /*startTime*/ AND /*endTime*/ " +
			"			AND " +
			"				sal_returned_flg = /*returnFlg*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/" +
			"			GROUP BY  " +
			"				sss " +
			"		) AS upDwn " +
			"	RIGHT OUTER JOIN " +
			"		( " +
			"		SELECT " +
			"			day " +
			"		FROM " +
			"			( " +
			"			SELECT " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"			FROM " +
			"				days " +
			"			WHERE " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " + 
			"			) d " +
			"		WHERE " +
			"			NOT EXISTS ( " +
			"			SELECT " +
			"				to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			FROM " +
			"				holiday h " +
			"			WHERE " + 
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/" +
			"			AND " +
			"				NOT cancel_flg " +
			"			AND " +
			"				d.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			) " +
			"		) AS bb " +
			"	ON " +
			"		day = upDwn.sss " +
			"	GROUP BY " +
			"		day ,salesUp " +
			"	ORDER BY " +
			"		salesUp DESC ,day " +
			"	limit /*limit*/ " +
			")AS salUp "
			)
	@Arguments( { "companyCd", "startTime", "endTime","returnFlg","limit","officeCd" })
	public List<String> selectSalesUp(Integer companyCd,String startTime ,String endTime ,String returnFlg ,Integer limit,Integer officeCd);

	/**
	 * 分析期間の日付を売上下位から20％SELECT
	 * @param companyCd
	 * @param time
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param limit
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	day " +
			"FROM " +
			"	("+
			"	SELECT " +
			"		COALESCE(sumSalTotal,0 )as salesUp, " +
			"		day " +
			"	FROM " +
			"		( " +
			"			SELECT " +
			"				sum(sal_total) as sumSalTotal, " +
			"				to_char(sal_open_date,'yyyy/MM/dd') as sss " +
			"			FROM " +
			"				sales " +
			"			WHERE " +
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				to_char(sal_open_date,'yyyy/MM/dd') BETWEEN /*startTime*/ AND /*endTime*/ " +
			"			AND " +
			"				sal_returned_flg = /*returnFlg*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/" +
			"			GROUP BY  " +
			"				sss " +
			"		) AS upDwn " +
			"	RIGHT OUTER JOIN " +
			"		( " +
			"		SELECT " +
			"			day " + 
			"		FROM( " +
			"			SELECT " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"			FROM " +
			"				days " +
			"			WHERE " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"			) AS bb " +
			"		WHERE " +
			"			NOT EXISTS ( " +
			"			SELECT " +
			"				to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			FROM " +
			"				holiday h " +
			"			WHERE " + 
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/" +
			"			AND " +
			"				NOT cancel_flg " +
			"			AND " +
			"				bb.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			) " +
			"		)d " +
			"	ON " +
			"		day = upDwn.sss " +
			"	GROUP BY " +
			"		day ,salesUp " +
			"	ORDER BY " +
			"		salesUp ASC ,day " +
			"	limit /*limit*/ " +
			")AS salDwn "
			)
	@Arguments( { "companyCd", "startTime", "endTime","returnFlg","limit","officeCd" })
	public List<String> selectSalesDwn(Integer companyCd,String startTime ,String endTime ,String returnFlg ,Integer limit,Integer officeCd);
	
	/**
	 * 日付と時間で売上SELECT
	 * @param companyCd
	 * @param day
	 * @param time
	 * @param retrunFlg
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(SUM(sal_total),0) " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_returned_flg = /*returnFlg*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND to_char(sal_open_date,'yyyy/MM/dd') in /*day*/('aaaa') " +
				"/*IF time != NULL*/ AND to_char(sal_sales_date,'hh24') = /*time*/ /*END*/ "
			)
	@Arguments({"companyCd","day","time","returnFlg","officeCd"})
	public BigDecimal selectByDayToSales(Integer companyCd,String[] day,String time,String retrunFlg,Integer officeCd);
	
	/**
	 * 割引利用率平均取得
	 * @param companyCd
	 * @param time
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	COALESCE(SUM(daysal.total),0) " +
			"	FROM " +
			"		( " +
			"			SELECT t1.sal_open_date,CAST(sum(t1.dis) AS decimal)/CAST(sum(t1.Acc) AS decimal)*100 as total " +
			"			FROM " +
			"				( " +
			"					SELECT " +
			"						company_cd,office_cd,sal_term_id,sal_group_no,sal_open_date, " +
			"						1 as Acc, " +
			"						CASE " +
			"							WHEN sum(sal_subtotal) = sum(sal_total) THEN 0 " +
			"							ELSE 1 " +
			"						END as dis " +
			"					FROM " +
			"						sales " +
			"					WHERE " +
			"						company_cd = /*companyCd*/ " +
			"					AND " +
			"						office_cd = /*officeCd*/ " +
			"					/*IF time != null*/ " +
			"					AND " +
			"						to_char(sal_sales_date,'hh24') = /*time*/ /*END*/ " +
			"					AND " +
			"						to_char(sal_open_date,'yyyy/MM/dd') IN /*day*/('aaa')  " +
			"					AND " +
			"						sal_returned_flg = /*returnFlg*/ " +
			"					GROUP BY " +
			"						company_cd,office_cd,sal_term_id,sal_group_no,sal_open_date " +
			"				)AS t1" +
			"			GROUP BY " +
			"				t1.sal_open_date " +
			"		)AS daysal "
			)
	@Arguments( { "companyCd", "day","time", "returnFlg","officeCd" } )
	public BigDecimal selectDiscountPercent(
			Integer companyCd, String[] day,String time,String returnFlg,Integer officeCd);

	/**
	 * 分析期間の日付を天候別売上上位から20％SELECT
	 * @param companyCd
	 * @param weatherCd
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param limit
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	ROUND(CAST(SUM(salesUp) AS decimal) / /*limit*/,2) as salesUp " +
			"FROM " +
			"	( " +
			"	SELECT " +
			"		day, " +
			"		COALESCE(sumSalTotal, 0) as salesUp " +
			"	FROM " +
			"		( " +
			"		SELECT " + 
			"			sum(sal_total) as sumSalTotal, " +
			"			to_char(sal_open_date,'yyyy/MM/dd') as sss " +
			"		FROM " +
			"			sales s " +
			"       INNER JOIN " +
			"			weather w " +
			"       ON " +
			"			s.sal_open_date = w.open_date " +
			"		AND " +
			"			s.company_cd = w.company_cd " +
			"		AND " +
			"			s.office_cd = w.office_cd " +
			"		WHERE " +
			"			s.company_cd = /*companyCd*/ " +
			"		AND " +
			"			s.office_cd = /*officeCd*/ " +
			"		AND " +
			"			to_char(sal_open_date,'yyyy/MM/dd') BETWEEN /*startTime*/ AND /*endTime*/ " +
			"		AND " +
			"			sal_returned_flg = /*returnFlg*/ " +
			"		AND " +
			"			w.weather_cd = /*weatherCd*/ " +
			"		GROUP BY " +
			"			sss " +
			"		) AS upDwn " +
			"	RIGHT OUTER JOIN " +
			"		( " +
			"		SELECT " +
			"			day " +
			"		FROM " +
			"		( " +
			"			SELECT " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"			FROM " +
			"				days " +
			"			WHERE " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"			) d " +
			"		INNER JOIN " + 
			"			weather w " + 
			"		ON " + 
			"			d.day = to_char(w.open_date, 'yyyy/MM/dd') " + 
			"		WHERE " +
			"			NOT EXISTS ( " +
			"			SELECT " +
			"				to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			FROM " +
			"				holiday h " +
			"			WHERE  " +
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/ " +
			"			AND " +
			"				NOT cancel_flg " +
			"			AND " +
			"				d.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			) " +
			"		AND " +
			"			w.company_cd = /*companyCd*/ " +
			"		AND " +
			"			w.office_cd = /*officeCd*/ " +
			"		AND " +
			"			w.weather_cd = /*weatherCd*/  "+
			"		) AS bb " +
			"	ON " +
			"		day = upDwn.sss " +
			"	ORDER BY " +
			"		salesUp DESC, day  " +
			"	OFFSET 0 LIMIT /*limit*/  " +
			"	) s " 
			)
	@Arguments( { "companyCd", "weatherCd", "startTime", "endTime","returnFlg","limit","officeCd" })
	public BigDecimal selectWeatherUp(
			Integer companyCd, String weatherCd, String startTime, String endTime, String returnFlg, Integer limit,Integer officeCd);
	
	/**
	 * 分析期間の日付を天候別売上下位から20％SELECT
	 * @param companyCd
	 * @param weatherCd
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param limit
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	ROUND(CAST(SUM(salesUp)  AS decimal)/ /*limit*/,2) as salesUp " +
			"FROM " +
			"	( " +
			"	SELECT " +
			"		day, " +
			"		COALESCE(sumSalTotal, 0) as salesUp " +
			"	FROM " +
			"		( " +
			"		SELECT " + 
			"			sum(sal_total) as sumSalTotal, " +
			"			to_char(sal_open_date,'yyyy/MM/dd') as sss " +
			"		FROM " +
			"			sales s " +
			"       INNER JOIN " +
			"			weather w " +
			"       ON " +
			"			s.sal_open_date = w.open_date " +
			"		WHERE " +
			"			s.company_cd = /*companyCd*/ " +
			"		AND " +
			"			s.office_cd = /*officeCd*/ " +
			"		AND " +
			"			to_char(sal_open_date,'yyyy/MM/dd') BETWEEN /*startTime*/ AND /*endTime*/ " +
			"		AND " +
			"			sal_returned_flg = /*returnFlg*/ " +
			"		AND " +
			"			w.weather_cd = /*weatherCd*/ " +
			"		GROUP BY " +
			"			sss " +
			"		) AS upDwn " +
			"	RIGHT OUTER JOIN " +
			"		( " +
			"		SELECT " +
			"			day " +
			"		FROM " +
			"		( " +
			"			SELECT " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"			FROM " +
			"				days " +
			"			WHERE " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"			) d " +
			"		INNER JOIN " + 
			"			weather w " + 
			"		ON " + 
			"			d.day = to_char(w.open_date, 'yyyy/MM/dd') " + 
			"		WHERE " +
			"			NOT EXISTS ( " +
			"			SELECT " +
			"				to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			FROM " +
			"				holiday h " +
			"			WHERE  " +
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/ " +
			"			AND " +
			"				NOT cancel_flg " +
			"			AND " +
			"				d.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			) " +
			"		AND " +
			"			w.weather_cd = /*weatherCd*/  "+
			"		) AS bb " +
			"	ON " +
			"		day = upDwn.sss " +
			"	ORDER BY " +
			"		salesUp ASC, day  " +
			"	OFFSET 0 LIMIT /*limit*/  " +
			"	) s " 
			)
	@Arguments( { "companyCd", "weatherCd", "startTime", "endTime", "returnFlg", "limit","officeCd"})
	public BigDecimal selectWeatherDwn(
			Integer companyCd, String weatherCd, String startTime, String endTime, String returnFlg, Integer limit,Integer officeCd);

	/**
	 * 分析期間で指定した天候をカウント
	 * @param companyCd
	 * @param weatherCd
	 * @param startTime
	 * @param endTime
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	COUNT(1) " +
			"FROM " +
			"	( " +
			"		SELECT " +
			"			to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"		FROM " +
			"			days " +
			"		WHERE " +
			"			to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"		) d " +
			"	INNER JOIN " + 
			"		weather w " + 
			"	ON " + 
			"		d.day = to_char(w.open_date, 'yyyy/MM/dd') " + 
			"WHERE " +
			"	NOT EXISTS ( " +
			"	SELECT " +
			"		to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"	FROM " +
			"		holiday h " +
			"	WHERE  " +
			"		company_cd = /*companyCd*/ " +
			"	AND " +
			"		office_cd = /*officeCd*/ " +
			"	AND " +
			"		NOT cancel_flg " +
			"	AND " +
			"		d.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"	) " +
			"AND " +
			"	w.weather_cd = /*weatherCd*/ " +
			"AND " +
			"	w.office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd", "weatherCd", "startTime", "endTime","officeCd" })
	public int selectWeatherCount(
			Integer companyCd, String weatherCd, String startTime, String endTime,Integer officeCd);
	
	/**
	 * 分析期間の日付を曜日別売上上位から20％SELECT
	 * @param companyCd
	 * @param weekCd
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param limit
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	ROUND(CAST(SUM(salesUp) AS decimal) / /*limit*/,2) as salesUp " +
			"FROM " +
			"	( " +
			"	SELECT " +
			"		day, " +
			"		COALESCE(sumSalTotal, 0) as salesUp " +
			"	FROM " +
			"		( " +
			"		SELECT " + 
			"			sum(sal_total) as sumSalTotal, " +
			"			to_char(sal_open_date,'yyyy/MM/dd') as sss " +
			"		FROM " +
			"			sales " +
			"		WHERE " +
			"			company_cd = /*companyCd*/ " +
			"		AND " +
			"			office_cd = /*officeCd*/ " +
			"		AND " +
			"			to_char(sal_open_date,'yyyy/MM/dd') BETWEEN /*startTime*/ AND /*endTime*/ " +
			"		AND " +
			"			sal_returned_flg = /*returnFlg*/ " +
			"		AND " +
			"			sal_week_cd = /*weekCd*/ " +
			"		GROUP BY " +
			"			sss " +
			"		) AS upDwn " +
			"	RIGHT OUTER JOIN " +
			"		( " +
			"		SELECT " +
			"			day " +
			"		FROM " +
			"		( " +
			"			SELECT " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"			FROM " +
			"				days " +
			"			WHERE " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"			) d " +
			"		WHERE " +
			"			NOT EXISTS ( " +
			"			SELECT " +
			"				to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			FROM " +
			"				holiday h " +
			"			WHERE  " +
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/ " +
			"			AND " +
			"				NOT cancel_flg " +
			"			AND " +
			"				d.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			) " +
			"		AND " +
			"			date_part('dow', to_date(day, 'yyyy/MM/dd')) = /*weekCd*/ - 1 " +
			"		) AS bb " +
			"	ON " +
			"		day = upDwn.sss " +
			"	ORDER BY " +
			"		salesUp DESC, day  " +
			"	OFFSET 0 LIMIT /*limit*/  " +
			"	) s " 
			)
	@Arguments( { "companyCd", "weekCd", "startTime", "endTime","returnFlg","limit","officeCd" })
	public BigDecimal selectWeekUp(
			Integer companyCd, String weekCd, String startTime, String endTime, String returnFlg, Integer limit,Integer officeCd);
	
	/**
	 * 分析期間の日付を曜日別売上下位から20％SELECT
	 * @param companyCd
	 * @param weekCd
	 * @param startTime
	 * @param endTime
	 * @param returnFlg
	 * @param limit
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	ROUND(CAST(SUM(salesUp) AS decimal) / /*limit*/,2) as salesUp " +
			"FROM " +
			"	( " +
			"	SELECT " +
			"		day, " +
			"		COALESCE(sumSalTotal, 0) as salesUp " +
			"	FROM " +
			"		( " +
			"		SELECT " + 
			"			sum(sal_total) as sumSalTotal, " +
			"			to_char(sal_open_date,'yyyy/MM/dd') as sss " +
			"		FROM " +
			"			sales " +
			"		WHERE " +
			"			company_cd = /*companyCd*/ " +
			"		AND " +
			"			office_cd = /*officeCd*/ " +
			"		AND " +
			"			to_char(sal_open_date,'yyyy/MM/dd') BETWEEN /*startTime*/ AND /*endTime*/ " +
			"		AND " +
			"			sal_returned_flg = /*returnFlg*/ " +
			"		AND " +
			"			sal_week_cd = /*weekCd*/ " +
			"		GROUP BY " +
			"			sss " +
			"		) AS upDwn " +
			"	RIGHT OUTER JOIN " +
			"		( " +
			"		SELECT " +
			"			day " +
			"		FROM " +
			"		( " +
			"			SELECT " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"			FROM " +
			"				days " +
			"			WHERE " +
			"				to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"			) d " +
			"		WHERE " +
			"			NOT EXISTS ( " +
			"			SELECT " +
			"				to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			FROM " +
			"				holiday h " +
			"			WHERE  " +
			"				company_cd = /*companyCd*/ " +
			"			AND " +
			"				office_cd = /*officeCd*/ " +
			"			AND " +
			"				NOT cancel_flg " +
			"			AND " +
			"				d.day = to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"			) " +
			"		AND " +
			"			date_part('dow', to_date(day, 'yyyy/MM/dd')) = /*weekCd*/ - 1 " +
			"		) AS bb " +
			"	ON " +
			"		day = upDwn.sss " +
			"	ORDER BY " +
			"		salesUp ASC, day  " +
			"	OFFSET 0 LIMIT /*limit*/  " +
			"	) s " 
			)
	@Arguments( { "companyCd", "weekCd", "startTime", "endTime", "returnFlg", "limit","officeCd" })
	public BigDecimal selectWeekDwn(
			Integer companyCd, String weekCd, String startTime, String endTime, String returnFlg, Integer limit,Integer officeCd);
	
	/**
	 * 分析期間で指定した曜日をカウント
	 * @param companyCd
	 * @param weekCd
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	COUNT(1) " +
			"FROM " +
			"	( " +
			"	SELECT " +
			"		to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') as day " +
			"	FROM " +
			"		days " +
			"	WHERE " +
			"		to_char(to_date( /*startTime*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endTime*/ " +
			"	) d " +
			"WHERE " +
			"	NOT EXISTS ( " +
			"	SELECT " +
			"		to_char(h.hol_holiday, 'yyyy/MM/dd') " +
			"	FROM " +
			"		holiday h " +
			"	WHERE  " +
			"		company_cd = /*companyCd*/ " +
			"	AND " +
			"		office_cd = /*officeCd*/" +
			"	AND " +
			"		NOT cancel_flg " +
			"	AND " +
			"		d.day = to_char(h.hol_holiday, 'yyyy/MM/dd')  " +
			"	) " +
			"/*IF weekCd!=NULL*/ AND " +
			"	date_part('dow', to_date(day, 'yyyy/MM/dd')) = /*weekCd*/ /*END*/ "
			)
	@Arguments( { "companyCd", "weekCd", "startTime", "endTime","officeCd" })
	public int selectWeekCount(
			Integer companyCd, Integer weekCd, String startTime, String endTime,Integer officeCd);

	/**
	 * 日付と時間で入客数SELECT
	 * @param companyCd
	 * @param day
	 * @param time
	 * @param retrunFlg
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(sum(sal_head_count),0) " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_returned_flg = /*returnFlg*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND to_char(sal_open_date,'yyyy/MM/dd') in /*day*/('aaaa') " +
				"/*IF time != NULL*/ AND to_char(sal_sales_date,'hh24') = /*time*/ /*END*/ "
	)
	@Arguments({"companyCd","day","time","returnFlg","officeCd"})
	public BigDecimal selectByDayToHead(Integer companyCd,String[] day,String time,String retrunFlg,Integer officeCd);

	/**
	 * 日付と時間で一人当たり単価SELECT
	 * @param companyCd
	 * @param officeCd
	 * @param date
	 * @param time
	 * @param returnFlg
	 * @param limit
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(SUM(daysal.salTotalPerHeadCnt),0) " +
			"FROM (" +
				"SELECT " +
					"CASE WHEN COALESCE(SUM(sal_head_count),0) = 0 " +
						"THEN 0 " +
						"ELSE CAST(COALESCE(SUM(sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal_head_count),0) AS decimal) " +
					"END AS salTotalPerHeadCnt, " +
					"sal_open_date " +
				"FROM " +
					"sales " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND to_char(sal_open_date,'yyyy/MM/dd') in /*date*/('aaa') " +
					"/*IF time != NULL*/ AND to_char(sal_sales_date,'hh24') = /*time*/ /*END*/ " +
					"AND sal_returned_flg = /*returnFlg*/ " +
				"GROUP BY sal_open_date " +
			") daysal "
	)
	@Arguments({"companyCd","officeCd","date","time","returnFlg"})
	public BigDecimal selectByDayToSalesParHead(Integer companyCd,Integer officeCd,String[] date,String time,String returnFlg);
		
	/**
	 * 日付と時間で注文商品数SELECT
	 * @param companyCd
	 * @param day
	 * @param time
	 * @param retrunFlg
	 * @param seat
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(SUM(daySal.sadAmountPerHeadCnt),0) " +
			"FROM (" +
				"SELECT " +//日別平均
					"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) = 0 " +
						"THEN 0 " +
						"ELSE CAST(COALESCE(SUM( sad.sumSadAmount ), 0 ) AS decimal) / CAST(COALESCE(SUM( sal.sal_head_count ), 0 ) AS decimal) " +
					"END AS sadAmountPerHeadCnt, " +
					"sal.sal_open_date  " +
				"FROM " +
					"sales sal " +
				"LEFT JOIN " +
					"(SELECT " +
						"sad1.company_cd, " +
						"sad1.office_cd, " +
						"sad1.sad_term_id, " +
						"sad1.sales_no, " +
						"SUM(sad1.sad_amount) AS sumSadAmount " +
					"FROM " +
						"sales_details sad1 " +
					"GROUP BY " +
						"sad1.company_cd, " +
						"sad1.office_cd, " +
						"sad1.sad_term_id, " +
						"sad1.sales_no " +
					") AS sad " +			
				"ON " +
					"sal.company_cd = sad.company_cd AND " +
					"sal.office_cd = sad.office_cd AND " +
					"sal.sal_term_id = sad.sad_term_id AND " +
					"sal.sales_no = sad.sales_no " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = /*returnFlg*/ " +
					"AND to_char(sal.sal_open_date,'yyyy/MM/dd') IN /*day*/('aaa') " +
					"/*IF time != NULL*/ AND to_char(sal.sal_sales_date,'hh24') = /*time*/ /*END*/" +
					"AND sal.office_cd = /*officeCd*/ " +
				"GROUP BY " +
					"sal.sal_open_date " +
			") daySal "
	)
	@Arguments({"companyCd","day","time","returnFlg" ,"officeCd"})
	public BigDecimal selectByDayToAmountParHead(Integer companyCd,String[] day,String time,String retrunFlg ,Integer officeCd);
	
	/**
	 * 日付と客層区分で入客数SELECT
	 * @param companyCd
	 * @param days
	 * @param retrunFlg
	 * @param OfficeCd
	 * @param customerKbn
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(sum(sal_head_count),0) " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_returned_flg = /*returnFlg*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND to_char(sal_open_date,'yyyy/MM/dd') in /*day*/('aaaa') " +
				"/*IF customerKbn != NULL*/ AND sal_consumer_kbn = /*customerKbn*/ /*END*/ " +
				"/*IF customerKbn == NULL*/ AND sal_consumer_kbn != '' /*END*/ " 
		)
	@Arguments({"companyCd","day","returnFlg" ,"officeCd","customerKbn"})
	public BigDecimal selectByDayToCustomerKbm(Integer companyCd,String[] day,String retrunFlg ,Integer OfficeCd,String customerKbn);
	
	/**
	 * 日付と時間で客席回転数SELECT
	 * @param companyCd
	 * @param day
	 * @param time
	 * @param retrunFlg
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(SUM(headCntPerSeatCnt),0) " +
			"FROM (" +
				"SELECT " +//日別平均
					"CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 " +
						"THEN 0 " +
						"ELSE CAST(COALESCE(SUM(sal.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) " +
					"END AS headCntPerSeatCnt, " +
					"sal.sal_open_date  " +
				"FROM " +
					"sales sal " +
				"LEFT JOIN " +
					"seat_count sc " +
				"ON " +
					"(SELECT " +
						"sc1.sc_open_date " +
					"FROM " +
			 			"seat_count sc1 " +
			 		"WHERE " +
			 			"sal.sal_open_date >= sc1.sc_open_date AND " +
			 			"sc1.company_cd = /*companyCd*/ " +
			 			"/*IF officeCd != null*/ AND sc1.office_cd = /*officeCd*/ /*END*/ " +
			 		"ORDER BY " +
			 			"sc1.sc_open_date DESC " +
			 		"LIMIT 1) = sc.sc_open_date " +
			 	"WHERE " +
			 		"sal.company_cd = /*companyCd*/ " +
			 		"AND sal.sal_returned_flg = /*returnFlg*/ " +
			 		"AND to_char(sal.sal_open_date,'yyyy/MM/dd') IN /*days*/('aaa') " +
			 		"/*IF time != NULL*/ AND to_char(sal.sal_sales_date,'hh24') = /*time*/ /*END*/" +
			 		"AND sal.office_cd = /*officeCd*/ " +
			 	"GROUP BY " +
			 		"sal.sal_open_date,sc.sc_seat_count " +
			 ") daysal "
	)
	@Arguments({"companyCd","days","time","returnFlg" ,"officeCd"})
	public BigDecimal selectByDayToHeadParSeat(Integer companyCd,String[] day,String time,String retrunFlg ,Integer officeCd);
	
}
