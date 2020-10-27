/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上集計DAO
 * @author matuda
 *
 */
@S2Dao(bean=SalesAddDto.class)
public interface SalesAddDao {

	/**
	 * 参照期間内日別一人当たり単価一覧取得(Hmma02207Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"day.weekCd AS weekCd, " +
				"day.openDate AS openDate, " +
				"day.weekText AS weekText, " +
				"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) = 0 " +
					"THEN 0 " +
					"ELSE CAST(COALESCE(SUM( sal.sal_total ), 0 ) AS decimal) / CAST(COALESCE(SUM( sal.sal_head_count ), 0 ) AS decimal) " +
				"END AS salTotalPerHeadCnt, " +
				"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) != 0 THEN true ELSE false END AS salFlg " +
			"FROM " +
				"(SELECT " +
					"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') +  (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
					"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
				 "FROM " +
				 	"days " +
				 "WHERE " +
				 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				") AS day " +
			"LEFT JOIN " +
				"(SELECT " +
					"* " +
				 "FROM " +
				 	"sales sal1 " +
				 "WHERE " +
				 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
					"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				") AS sal " +
			"ON " +
				"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
			"GROUP BY " +
				"day.weekCd,day.openDate,day.weekText " +
			"ORDER BY " +
				"openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesAddDto> selectSalTotalPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別一人当たり単価日別平均取得(Hmma02207Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"AVG(days_avg.avg) " +
			"FROM " +
				"(SELECT " +
					"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) = 0 " +
						"THEN 0 " +
						"ELSE CAST(COALESCE(SUM( sal.sal_total ), 0 ) AS decimal) / CAST(COALESCE(SUM( sal.sal_head_count ), 0 ) AS decimal) " +
					"END AS avg " +
				 "FROM " +
				 	"(SELECT " +
				 		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
				 	 "FROM " +
				 	 	"days " +
				 	 "WHERE " +
				 	 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				 	") AS day " +
				 "LEFT JOIN " +
				 	"(SELECT " +
				 		"* " +
				 	 "FROM " +
				 	 	"sales sal1 " +
				 	 "WHERE " +
				 	 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
						"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				 	") AS sal " +
				 "ON " +
				 	"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
				 "WHERE " +
				 	"NOT EXISTS " +
				 		"(SELECT " +
				 			"* " +
				 		 "FROM " +
				 		 	"holiday " +
				 		 "WHERE " +
				 		 	"company_cd = /*skey.schCompanyCd*/ AND " +
				 		 	"NOT cancel_flg AND " +
				 		 	"day.openDate = to_char( holiday.hol_holiday ,'yyyy-MM-dd' ) " +
				 		 	"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ " +
				 		") " +
				 "GROUP BY " +
				 	"day.openDate " +
				") AS days_avg"
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSalTotalPerHeadCnt( SalesSKey skey,String[] condition,String customer);


	/**
	 * 参照期間内日別一人当たり注文商品数一覧取得(Hmma02208Graph)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"day.weekCd AS weekCd, " +
				"day.openDate AS openDate, " +
				"day.weekText AS weekText, " +
				"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) = 0 " +
					"THEN 0 " +
					"ELSE CAST(COALESCE(SUM( sad.sumSadAmount ), 0 ) AS decimal) / CAST(COALESCE(SUM( sal.sal_head_count ), 0 ) AS decimal) " +
				"END AS sadAmountPerHeadCnt, " +
				"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) != 0 THEN true ELSE false END AS salFlg " +
			"FROM " +
				"(SELECT " +
					"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
					"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
				 "FROM " +
				 	"days " +
				 "WHERE " +
				 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				") AS day " +
			"LEFT JOIN " +
				"(SELECT " +
					"* " +
				 "FROM " +
				 	"sales sal1 " +
				 "WHERE " +
				 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
				 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
					"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				") AS sal " +
			"ON " +
				"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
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
			"GROUP BY " +
				"day.weekCd,day.openDate,day.weekText " +
			"ORDER BY " +
				"openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesAddDto> selectSadAmountPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別一人当たり注文商品数一覧取得(Hmma02208Graph)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"AVG(days_avg.avg) " +
			"FROM " +
				"(SELECT " +
					"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) = 0 " +
						"THEN 0 " +
						"ELSE CAST(COALESCE(SUM( sad.sumSadAmount ), 0 ) AS decimal) / CAST(COALESCE(SUM( sal.sal_head_count ), 0 ) AS decimal) " +
					"END AS avg " +
				 "FROM " +
				 	"(SELECT " +
				 		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
				 	 "FROM " +
				 	 	"days " +
				 	 "WHERE " +
				 	 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				 	") AS day " +
				 "LEFT JOIN " +
				 	"(SELECT " +
				 		"* " +
				 	 "FROM " +
				 	 	"sales sal1 " +
				 	 "WHERE " +
				 	 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
						"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				 	") AS sal " +
				 "ON " +
				 	"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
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
				 	"sal.sales_no = sad.sales_no  " +
				 "WHERE " +
				 	"NOT EXISTS " +
				 		"(SELECT " +
				 			"* " +
				 		 "FROM " +
				 		 	"holiday " +
				 		 "WHERE " +
				 		 	"company_cd = /*skey.schCompanyCd*/ AND " +
				 		 	"NOT cancel_flg AND " +
				 		 	"day.openDate = to_char( holiday.hol_holiday ,'yyyy-MM-dd' )" +
				 		 	"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ " +
				 		") " +
				 "GROUP BY " +
				 	"day.openDate " +
				") AS days_avg"
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSadAmountPerHeadCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別 来店客数 座席数 客席回転数 一覧取得(Hmma02209Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"day.weekCd AS weekCd, " +
				"day.openDate AS openDate, " +
				"day.weekText AS weekText, " +
				"CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 " +
					"THEN 0 " +
					"ELSE CAST(COALESCE(SUM(sal.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) " +
				"END AS headCntPerSeatCnt, " +
				"CASE WHEN COALESCE(SUM(sal.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
				"CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg " +
			"FROM " +
				"(SELECT " +
					"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
					"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
				 "FROM " +
			 		"days " +
			 	 "WHERE " +
			 	 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
			 	") AS day " +
			"LEFT JOIN " +
				"seat_count sc " +
			"ON " +
				"(SELECT " +
					"sc1.sc_open_date " +
				 "FROM " +
			 		"seat_count sc1 " +
			 	 "WHERE " +
			 	 	"to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date AND " +
			 	 	"sc1.company_cd = /*skey.schCompanyCd*/ " +
			 	 	"/*IF skey.schOfficeCd != null*/ AND sc1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
			 	 "ORDER BY " +
			 	 	"sc1.sc_open_date DESC " +
			 	 "LIMIT 1) = sc.sc_open_date " +
			"LEFT JOIN " +
				"(SELECT " +
					"* " +
				 "FROM " +
			 		"sales sal1 " +
			 	 "WHERE " +
			 	 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
			 	 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
			 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
					"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				") AS sal " +
			"ON " +
				"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
		"GROUP BY " +
			"day.weekCd,day.openDate,day.weekText,sc.sc_seat_count " +
		"ORDER BY " +
			"openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesAddDto> selectHeadCntPerSeatCnt( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別 客席回転数 平均値取得(Hmma02209Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"AVG( salsad.headCntPerSeatCnt ) AS headCntPerSeatCnt " +
			"FROM " +
				"(SELECT " +
					"CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 " +
						"THEN 0 " +
						"ELSE CAST(COALESCE(SUM(sal.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) " +
					"END AS headCntPerSeatCnt " +
				 "FROM " +
			 		"(SELECT " +
			 			"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
			 		 "FROM " +
			 	 		"days " +
			 	 	 "WHERE " +
			 	 	 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
			 	 	") AS day " +
			 	 "LEFT JOIN " +
			 	 	"seat_count sc " +
			 	 "ON " +
			 	 	"(SELECT " +
			 	 		"sc1.sc_open_date " +
			 	 	 "FROM " +
			 	 	 	"seat_count sc1 " +
			 	 	 "WHERE " +
			 	 	 	"to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date AND " +
			 	 	 	"sc1.company_cd = /*skey.schCompanyCd*/ " +
			 	 	 	"/*IF skey.schOfficeCd != null*/ AND sc1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
			 	 	 "ORDER BY " +
			 	 	 	"sc1.sc_open_date DESC " +
			 	 	 "LIMIT 1) = sc.sc_open_date " +
			 	 "LEFT JOIN " +
			 	 	"(SELECT " +
			 	 		"* " +
			 	 	 "FROM " +
			 	 	 	"sales sal1 " +
			 	 	 "WHERE " +
			 	 	 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
			 	 	 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			 	 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
						"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
			 	 	") AS sal " +
			 	 "ON " +
			 	 	"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
			 	 "WHERE " +
			 	 	"NOT EXISTS " +
			 	 		"(SELECT " +
			 	 			"* " +
			 	 		 "FROM " +
			 	 			"holiday " +
			 	 		 "WHERE " +
			 	 		 	"company_cd = /*skey.schCompanyCd*/ AND " +
			 	 		 	"NOT cancel_flg AND " +
			 	 		 	"day.openDate = to_char( holiday.hol_holiday ,'yyyy-MM-dd' )" +
			 	 		 	"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ " +
			 	 		") " +
			 	 "GROUP BY " +
			 	 	"day.openDate,sc.sc_seat_count " +
			 	") AS salsad "
			)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgHeadCntPerSeatCnt( SalesSKey skey,String[] condition,String customer);


	/**
	 * 参照期間内日別入客数一覧取得(Hmma02210Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"day.weekCd AS weekCd, " +
				"day.openDate AS openDate, " +
				"day.weekText AS weekText, " +
				"COALESCE(SUM( sal.sal_head_count ), 0 ) AS sumSalHeadCount, " +
				"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) != 0 THEN true ELSE false END AS salFlg " +
			"FROM " +
				"(SELECT " +
					"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
					"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
				 "FROM " +
				 	"days " +
				 "WHERE " +
				 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				") AS day " +
			"LEFT JOIN " +
				"(SELECT " +
					"* " +
				 "FROM " +
				 	"sales sal1 " +
				 "WHERE " +
				 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/  " +
					"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				") AS sal " +
			"ON " +
				"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
			"GROUP BY " +
				"day.weekCd,day.openDate,day.weekText " +
			"ORDER BY " +
				"openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesAddDto> selectSumSalHeadCount( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別入客数日別平均取得(Hmma02210Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"AVG(days_avg.avg) " +
			"FROM " +
				"(SELECT " +
					"COALESCE(SUM( sal.sal_head_count ), 0 ) AS avg " +
				 "FROM " +
				 	"(SELECT " +
				 		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
				 	 "FROM " +
				 	 	"days " +
				 	 "WHERE " +
				 	 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				 	") AS day " +
				 "LEFT JOIN " +
				 	"(SELECT " +
				 		"* " +
				 	 "FROM " +
				 	 	"sales sal1 " +
				 	 "WHERE " +
				 	 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
						"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				 	") AS sal " +
				 "ON " +
				 	"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
				 "WHERE " +
				 	"NOT EXISTS " +
				 		"(SELECT " +
				 			"* " +
				 		 "FROM " +
				 		 	"holiday " +
				 		 "WHERE " +
				 		 	"company_cd = /*skey.schCompanyCd*/ AND " +
				 		 	"NOT cancel_flg AND " +
				 		 	"day.openDate = to_char( holiday.hol_holiday ,'yyyy-MM-dd' ) " +
				 		 	"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ " +
				 		") " +
				 "GROUP BY " +
				 	"day.openDate " +
				") AS days_avg"
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSumSalHeadCount( SalesSKey skey,String[] condition,String customer);


	/**
	 * 参照期間内日別売上高一覧取得(Hmma02211Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"day.weekCd AS weekCd, " +
				"day.openDate AS openDate, " +
				"day.weekText AS weekText, " +
				"COALESCE(SUM( sal.sal_total ), 0 ) AS sumSalTotal, " +
				"CASE WHEN COALESCE(SUM( sal.sal_head_count ), 0 ) != 0 THEN true ELSE false END AS salFlg " +
			"FROM " +
				"(SELECT " +
					"EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
					"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, " +
					"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
				 "FROM " +
				 	"days " +
				 "WHERE " +
				 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				") AS day " +
			"LEFT JOIN " +
				"(SELECT " +
					"* " +
				 "FROM " +
				 	"sales sal1 " +
				 "WHERE " +
				 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
					"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
					"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				") AS sal " +
			"ON " +
				"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
			"GROUP BY " +
				"day.weekCd,day.openDate,day.weekText " +
			"ORDER BY " +
				"openDate ASC "
		)
	@Arguments({"skey" ,"condition","customer"})
	public List<SalesAddDto> selectSumSalTotal( SalesSKey skey,String[] condition,String customer);

	/**
	 * 参照期間内日別売上高日別平均取得(Hmma02211Graph)
	 * @param skey　:会社コード　店舗コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT " +
				"AVG(days_avg.avg) " +
			"FROM " +
				"(SELECT " +
					"COALESCE(SUM( sal.sal_total ), 0 ) AS avg " +
				 "FROM " +
				 	"(SELECT " +
				 		"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate " +
				 	 "FROM " +
				 	 	"days " +
				 	 "WHERE " +
				 	 	"to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ " +
				 	") AS day " +
				 "LEFT JOIN " +
				 	"(SELECT " +
				 		"* " +
				 	 "FROM " +
				 	 	"sales sal1 " +
				 	 "WHERE " +
				 	 	"sal1.company_cd = /*skey.schCompanyCd*/ AND " +
				 	 	"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				 	 	"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
						"/*IF customer == 1*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 2*/ AND sal1.sal_consumer_kbn IN /*condition*/(aaa) /*END*/ "+
						"/*IF customer == 9*/ AND (sal1.sal_consumer_kbn NOT IN /*condition*/(aaa) or sal1.sal_consumer_kbn IS NULL ) /*END*/ "+
				 	") AS sal " +
				 "ON " +
				 	"day.openDate = to_char( sal.sal_open_date ,'yyyy-MM-dd' ) " +
				 "WHERE " +
				 	"NOT EXISTS " +
				 		"(SELECT " +
				 			"* " +
				 		 "FROM " +
				 		 	"holiday " +
				 		 "WHERE " +
				 		 	"company_cd = /*skey.schCompanyCd*/ AND " +
				 		 	"NOT cancel_flg AND " +
				 		 	"day.openDate = to_char( holiday.hol_holiday ,'yyyy-MM-dd' ) " +
				 		 	"/*IF skey.schOfficeCd != null*/ AND office_cd = /*skey.schOfficeCd*/ /*END*/ " +
				 		") " +
				 "GROUP BY " +
				 	"day.openDate " +
				") AS days_avg"
		)
	@Arguments({"skey" ,"condition","customer"})
	public Float selectAvgSumSalTotal( SalesSKey skey,String[] condition,String customer);


	/**
	 * 参照期間内日別一覧取得(Hmma02219)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM (" +
			"	SELECT" +
			" 		weekCd, " +
			"		openDate, " +
			"		weekText, " +
			"		scSeatCount, " +
			"		holidayFlg, " +
			"		seatFlg , " +
			"		salFlg, " +
			"		mensHeadCntPerSeatCnt, " +
			"		mensSalTotalPerHeadCnt, " +
			"		mensSadAmountPerHeadCnt, " +
			"		mensSalTotalPerGroupCnt, " +
			"		mensSadAmountPerGroupCnt, " +
			"		mensSumSalHeadCount, " +
			"		mensSumSalTotal, " +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as mensSrFirstHeadCount, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0) ,1)ELSE 0 END as mensSrFirstTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitTotal ,0),1) ELSE 0 END as mensSrFirstUnitTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)ELSE 0 END as mensSrFirstAmount, " +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as mensSrRepeaterHeadCount, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)ELSE 0 END as mensSrRepeaterTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)ELSE 0 END as mensSrRepeaterUnitTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)ELSE 0 END as mensSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS mensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSadAmountPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)AS mensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)  AS mensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS mensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS mensSumSalTotal " +
			"		FROM ( " +
			"			SELECT " +
			"				EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN (" +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"		AND sal.office_cd = /*skey.schOfficeCd*/ 	" +
			"		AND sal.sal_consumer_kbn in /*mensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd " +
			"		AND sal1.sal_term_id = sad.sad_term_id " +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount , " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  	" +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount," +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, 	" +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT 	" +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 " +
			"					) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"				AND sal1.sal_consumer_kbn in /*mensCustomerList*/(aaa) " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd ) " +
			"				)sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no " +
			"				) as sad " +
			"			on sad.company_cd = sal.company_cd " +
			"			and sad.sad_term_id = sal.sal_term_id " +
			"			and sad.office_cd = sal.office_cd 	" +
			"			and sad.sales_no = sal.sales_no " +
			"			and sad.sad_open_date = sal.sal_open_date " +
			"			and sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days " +
			"	GROUP BY open_date )as mensSad ON mensSal.openDate = menssad.open_date ) as mens " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		openDate," +
			"		wemensHeadCntPerSeatCnt, " +
			"		wemensSalTotalPerHeadCnt, " +
			"		wemensSadAmountPerHeadCnt, " +
			"		wemensSalTotalPerGroupCnt, " +
			"		wemensSadAmountPerGroupCnt, " +
			"		wemensSumSalHeadCount, " +
			"		wemensSumSalTotal," +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as wemensSrFirstHeadCount," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0),1) ELSE 0 END as wemensSrFirstTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitTotal ,0),1) ELSE 0 END as wemensSrFirstUnitTotal," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitAmount ,0),1) ELSE 0 END as wemensSrFirstAmount," +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as wemensSrRepeaterHeadCount," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)ELSE 0 END as wemensSrRepeaterTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitTotal ,0),1) ELSE 0 END as wemensSrRepeaterUnitTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1) ELSE 0 END as wemensSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS wemensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS wemensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1)AS wemensSadAmountPerHeadCnt," +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS wemensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS wemensSumSalTotal " +
			"		FROM ( " +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * (cast('1 days' AS INTERVAL) * days_count)), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/ " +
			"			AND sal.sal_consumer_kbn in /*wemensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	AND sal1.sal_term_id = sad.sad_term_id 	AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no," +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( (" +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"					FROM sales salp " +
			"					WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"					AND salp.office_cd = sal1.office_cd " +
			"					AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"					AND sal1.sal_kaiin_no IS NOT NULL " +
			"					AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"					ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.sal_consumer_kbn in /*wemensCustomerList*/(aaa)   " +
			"				AND EXISTS (   	" +
			"					SELECT *   	" +
			"					FROM tenpo_group_mapping tgm   	" +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/   	" +
			"					AND tgm.office_cd = sal1.office_cd )  " +
			"				)sal  " +
			"			LEFT OUTER JOIN (  	" +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details  " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days	" +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date) AS wemens " +
			"ON mens.openDate = wemens.openDate " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		openDate, " +
			"		otherHeadCntPerSeatCnt, " +
			"		otherSalTotalPerHeadCnt," +
			"		otherSadAmountPerHeadCnt," +
			"	 	otherSalTotalPerGroupCnt," +
			"	 	otherSadAmountPerGroupCnt," +
			"		otherSumSalHeadCount, " +
			"		otherSumSalTotal, " +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as otherSrFirstHeadCount, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0),1) ELSE 0 END as otherSrFirstTotal," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitTotal ,0),1) ELSE 0 END as otherSrFirstUnitTotal," +
			"	 	CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitAmount ,0),1) ELSE 0 END as otherSrFirstAmount," +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as otherSrRepeaterHeadCount, 	" +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0),1) ELSE 0 END as otherSrRepeaterTotal, 	" +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitTotal ,0),1) ELSE 0 END as otherSrRepeaterUnitTotal, 	" +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitAmount ,0),1) ELSE 0 END as otherSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS otherHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS otherSumSalHeadCount,  " +
			"			COALESCE(SUM(sal1.sal_total),0) AS otherSumSalTotal 	" +
			"		FROM (" +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON (" +
			"			SELECT sc1.sc_seat_count_cd  " +
			"			FROM seat_count sc1  " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/  " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/  " +
			"			AND (sal.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal.sal_consumer_kbn IS NULL )) AS sal1 	" +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' )" +
			"		LEFT JOIN (" +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	" +
			"		AND sal1.sal_term_id = sad.sad_term_id 	" +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount 	" +
			"		FROM( " +
			"			SELECT  " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"			 	COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"			 	COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount,  " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd	" +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND ( sal1.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal1.sal_consumer_kbn IS NULL )   " +
			"				AND EXISTS ( " +
			"				  	SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no  ) as sad " +
			"			ON sad.company_cd = sal.company_cd " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date) AS other " +
			"ON mens.openDate = other.openDate " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		openDate, " +
			"		allsHeadCntPerSeatCnt, " +
			"		allsSalTotalPerHeadCnt, " +
			"		allsSadAmountPerHeadCnt," +
			"		allsSalTotalPerGroupCnt," +
			"		allsSadAmountPerGroupCnt," +
			"		allsSumSalHeadCount," +
			"		allsSumSalTotal," +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srFirstHeadCount ,0) ELSE 0 END as allsSrFirstHeadCount," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstTotal ,0),1) ELSE 0 END as allsSrFirstTotal," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitTotal ,0),1) ELSE 0 END as allsSrFirstUnitTotal," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srFirstUnitAmount ,0),1) ELSE 0 END as allsSrFirstAmount," +
			"		CASE WHEN salFlg != false THEN COALESCE(mensSad.srRepeaterHeadCount ,0) ELSE 0 END as allsSrRepeaterHeadCount, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterTotal ,0),1) ELSE 0 END as allsSrRepeaterTotal," +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitTotal ,0),1) ELSE 0 END as allsSrRepeaterUnitTotal, " +
			"		CASE WHEN salFlg != false THEN round(COALESCE(mensSad.srRepeaterUnitAmount ,0),1) ELSE 0 END as allsSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS allsHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS allsSumSalHeadCount,  COALESCE(SUM(sal1.sal_total),0) AS allsSumSalTotal 	FROM (  SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"		FROM days " +
			"		WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON (" +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'   " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/ ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) 	" +
			"		LEFT JOIN (  " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"			FROM sales_details sad1  " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd " +
			"		AND sal1.sal_term_id = sad.sad_term_id 	" +
			"		AND sal1.sales_no = sad.sales_no 	" +
			"		LEFT JOIN (" +
			"			SELECT * FROM holiday  " +
			"			WHERE company_cd = /*skey.schCompanyCd*/  " +
			"			AND NOT cancel_flg   " +
			"			AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) 	" +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count 	ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*," +
			"					COALESCE( (  " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ " +
			"						AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1   ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/  " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal  " +
			"				LEFT OUTER JOIN ( " +
			"					SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"					FROM sales_details " +
			"					GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad  " +
			"				ON sad.company_cd = sal.company_cd  " +
			"				AND sad.sad_term_id = sal.sal_term_id " +
			"				AND sad.office_cd = sal.office_cd " +
			"				AND sad.sales_no = sal.sales_no " +
			"				AND sad.sad_open_date = sal.sal_open_date  " +
			"				AND sad.sales_no = sal.sales_no " +
			"				GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"			GROUP BY open_date )as mensSad " +
			"		ON mensSal.openDate = menssad.open_date) AS alls " +
			"ON mens.openDate = alls.openDate "
			)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public List<SalesAddDto> selectBySkey( SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList  );

	/**
	 * 参照期間内最大値取得(Hmma02219)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM (" +
			"	SELECT" +
			"		salFlg," +
			"		max(mensHeadCntPerSeatCnt) as mensHeadCntPerSeatCnt," +
			"		max(mensSalTotalPerHeadCnt)as mensSalTotalPerHeadCnt," +
			"		max(mensSadAmountPerHeadCnt)as mensSadAmountPerHeadCnt," +
			"		max(mensSalTotalPerGroupCnt)as mensSalTotalPerGroupCnt, " +
			"		max(mensSadAmountPerGroupCnt)as mensSadAmountPerGroupCnt , " +
			"		max(mensSumSalHeadCount)as mensSumSalHeadCount, " +
			"		max(mensSumSalTotal)as mensSumSalTotal, " +
			"		max(COALESCE(mensSad.srFirstHeadCount ,0))  as mensSrFirstHeadCount, " +
			"		max(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as mensSrFirstTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as mensSrFirstUnitTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as mensSrFirstAmount, " +
			"		max(COALESCE(mensSad.srRepeaterHeadCount ,0))  as mensSrRepeaterHeadCount, " +
			"		max(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as mensSrRepeaterTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as mensSrRepeaterUnitTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as mensSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS mensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSadAmountPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)AS mensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)  AS mensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS mensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS mensSumSalTotal " +
			"		FROM ( " +
			"			SELECT " +
			"				EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN (" +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"		AND sal.office_cd = /*skey.schOfficeCd*/ 	" +
			"		AND sal.sal_consumer_kbn in /*mensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd " +
			"		AND sal1.sal_term_id = sad.sad_term_id " +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount , " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  	" +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, 	" +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT 	" +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 " +
			"					) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"				AND sal1.sal_consumer_kbn in /*mensCustomerList*/(aaa) " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd ) " +
			"				)sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no " +
			"				) as sad " +
			"			on sad.company_cd = sal.company_cd " +
			"			and sad.sad_term_id = sal.sal_term_id " +
			"			and sad.office_cd = sal.office_cd 	" +
			"			and sad.sales_no = sal.sales_no " +
			"			and sad.sad_open_date = sal.sal_open_date " +
			"			and sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date " +
			"	GROUP BY salFlg ) as mens " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		salFlg," +
			"		max(wemensHeadCntPerSeatCnt) as wemensHeadCntPerSeatCnt," +
			"		max(wemensSalTotalPerHeadCnt)as wemensSalTotalPerHeadCnt, " +
			"		max(wemensSadAmountPerHeadCnt)as wemensSadAmountPerHeadCnt, " +
			"		max(wemensSalTotalPerGroupCnt)as wemensSalTotalPerGroupCnt, " +
			"		max(wemensSadAmountPerGroupCnt)as wemensSadAmountPerGroupCnt , " +
			"		max(wemensSumSalHeadCount)as wemensSumSalHeadCount, " +
			"		max(wemensSumSalTotal)as wemensSumSalTotal, " +
			"		max(COALESCE(mensSad.srFirstHeadCount ,0))  as wemensSrFirstHeadCount, " +
			"		max(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as wemensSrFirstTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as wemensSrFirstUnitTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as wemensSrFirstAmount, " +
			"		max(COALESCE(mensSad.srRepeaterHeadCount ,0))  as wemensSrRepeaterHeadCount, " +
			"		max(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as wemensSrRepeaterTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as wemensSrRepeaterUnitTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as wemensSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS wemensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS wemensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1)AS wemensSadAmountPerHeadCnt," +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS wemensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS wemensSumSalTotal " +
			"		FROM ( " +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/ " +
			"			AND sal.sal_consumer_kbn in /*wemensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	AND sal1.sal_term_id = sad.sad_term_id 	AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no," +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( (" +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"					FROM sales salp " +
			"					WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"					AND salp.office_cd = sal1.office_cd " +
			"					AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"					AND sal1.sal_kaiin_no IS NOT NULL " +
			"					AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"					ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.sal_consumer_kbn in /*wemensCustomerList*/(aaa)   " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS (   	" +
			"					SELECT *   	" +
			"					FROM tenpo_group_mapping tgm   	" +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/   	" +
			"					AND tgm.office_cd = sal1.office_cd )  " +
			"				)sal  " +
			"			LEFT OUTER JOIN (  	" +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details  " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days	" +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date" +
			"	GROUP BY salFlg) AS wemens " +
			"ON mens.salFlg = wemens.salFlg " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		salFlg," +
			"		max(otherHeadCntPerSeatCnt) as otherHeadCntPerSeatCnt, " +
			"		max(otherSalTotalPerHeadCnt)as otherSalTotalPerHeadCnt, " +
			"		max(otherSadAmountPerHeadCnt)as otherSadAmountPerHeadCnt, " +
			"		max(otherSalTotalPerGroupCnt)as otherSalTotalPerGroupCnt, " +
			"		max(otherSadAmountPerGroupCnt)as otherSadAmountPerGroupCnt , " +
			"		max(otherSumSalHeadCount)as otherSumSalHeadCount, " +
			"		max(otherSumSalTotal)as otherSumSalTotal, " +
			"		max(COALESCE(mensSad.srFirstHeadCount ,0))  as otherSrFirstHeadCount, " +
			"		max(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as otherSrFirstTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as otherSrFirstUnitTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as otherSrFirstAmount, " +
			"		max(COALESCE(mensSad.srRepeaterHeadCount ,0))  as otherSrRepeaterHeadCount, " +
			"		max(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as otherSrRepeaterTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as otherSrRepeaterUnitTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as otherSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS otherHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS otherSumSalHeadCount,  " +
			"			COALESCE(SUM(sal1.sal_total),0) AS otherSumSalTotal 	" +
			"		FROM (" +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON (" +
			"			SELECT sc1.sc_seat_count_cd  " +
			"			FROM seat_count sc1  " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/  " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/  " +
			"			AND (sal.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal.sal_consumer_kbn IS NULL )) AS sal1 	" +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' )" +
			"		LEFT JOIN (" +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	" +
			"		AND sal1.sal_term_id = sad.sad_term_id 	" +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount 	" +
			"		FROM( " +
			"			SELECT  " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"			 	COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"			 	COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount,  " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd	" +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND ( sal1.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal1.sal_consumer_kbn IS NULL )   " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"				  	SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no  ) as sad " +
			"			ON sad.company_cd = sal.company_cd " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date" +
			"	GROUP BY salFlg	) AS other " +
			"ON mens.salFlg = other.salFlg " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		salFlg, " +
			"		max(allsHeadCntPerSeatCnt) as allsHeadCntPerSeatCnt, " +
			"		max(allsSalTotalPerHeadCnt)as allsSalTotalPerHeadCnt, " +
			"		max(allsSadAmountPerHeadCnt)as allsSadAmountPerHeadCnt, " +
			"		max(allsSalTotalPerGroupCnt)as allsSalTotalPerGroupCnt, " +
			"		max(allsSadAmountPerGroupCnt)as allsSadAmountPerGroupCnt , " +
			"		max(allsSumSalHeadCount)as allsSumSalHeadCount, " +
			"		max(allsSumSalTotal)as allsSumSalTotal, " +
			"		max(COALESCE(mensSad.srFirstHeadCount ,0))  as allsSrFirstHeadCount, " +
			"		max(round(COALESCE(mensSad.srFirstTotal ,0) ,1) )  as allsSrFirstTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as allsSrFirstUnitTotal, " +
			"		max(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as allsSrFirstAmount, " +
			"		max(COALESCE(mensSad.srRepeaterHeadCount ,0))  as allsSrRepeaterHeadCount, " +
			"		max(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as allsSrRepeaterTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as allsSrRepeaterUnitTotal, " +
			"		max(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as allsSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS allsHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS allsSumSalHeadCount,  COALESCE(SUM(sal1.sal_total),0) AS allsSumSalTotal 	FROM (  SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"		FROM days " +
			"		WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON (" +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'   " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/ ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) 	" +
			"		LEFT JOIN (  " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"			FROM sales_details sad1  " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd " +
			"		AND sal1.sal_term_id = sad.sad_term_id 	" +
			"		AND sal1.sales_no = sad.sales_no 	" +
			"		LEFT JOIN (" +
			"			SELECT * FROM holiday  " +
			"			WHERE company_cd = /*skey.schCompanyCd*/  " +
			"			AND NOT cancel_flg   " +
			"			AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) 	" +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count 	ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*," +
			"					COALESCE( (  " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1   ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE   sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/  " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal  " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad  " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date  " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date" +
			"	GROUP BY salFlg) AS alls " +
			"ON mens.salFlg = alls.salFlg " +
			"WHERE mens.salFlg = true "
			)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public SalesAddDto selectMaxBySkey( SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList );

	/**
	 * 参照期間内平均取得(Hmma02219)
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM (" +
			"	SELECT " +
			"		count(weekText) as weekCnt," +
			"		avg(mensHeadCntPerSeatCnt) as mensHeadCntPerSeatCnt," +
			"		avg(mensSalTotalPerHeadCnt)as mensSalTotalPerHeadCnt," +
			"		avg(mensSadAmountPerHeadCnt)as mensSadAmountPerHeadCnt," +
			"		avg(mensSalTotalPerGroupCnt)as mensSalTotalPerGroupCnt, " +
			"		avg(mensSadAmountPerGroupCnt)as mensSadAmountPerGroupCnt , " +
			"		avg(mensSumSalHeadCount)as mensSumSalHeadCount, " +
			"		avg(mensSumSalTotal)as mensSumSalTotal, " +
			"		avg(COALESCE(mensSad.srFirstHeadCount ,0))  as mensSrFirstHeadCount, " +
			"		avg(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as mensSrFirstTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as mensSrFirstUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as mensSrFirstAmount, " +
			"		avg(COALESCE(mensSad.srRepeaterHeadCount ,0))  as mensSrRepeaterHeadCount, " +
			"		avg(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as mensSrRepeaterTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as mensSrRepeaterUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as mensSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS mensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSadAmountPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)AS mensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)  AS mensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS mensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS mensSumSalTotal " +
			"		FROM ( " +
			"			SELECT " +
			"				EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN (" +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"		AND sal.office_cd = /*skey.schOfficeCd*/ 	" +
			"		AND sal.sal_consumer_kbn in /*mensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd " +
			"		AND sal1.sal_term_id = sad.sad_term_id " +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		WHERE hol.hol_holiday IS NULL " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(COALESCE(srSalFirstTotal,0)),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount , " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  	" +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, 	" +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT 	" +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 " +
			"					) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"				AND sal1.sal_consumer_kbn in /*mensCustomerList*/(aaa) " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd ) " +
			"				)sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no " +
			"				) as sad " +
			"			on sad.company_cd = sal.company_cd " +
			"			and sad.sad_term_id = sal.sal_term_id " +
			"			and sad.office_cd = sal.office_cd 	" +
			"			and sad.sales_no = sal.sales_no " +
			"			and sad.sad_open_date = sal.sal_open_date " +
			"			and sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) as mens " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		count(weekText)as weekCnt," +
			"		avg(wemensHeadCntPerSeatCnt) as wemensHeadCntPerSeatCnt," +
			"		avg(wemensSalTotalPerHeadCnt)as wemensSalTotalPerHeadCnt, " +
			"		avg(wemensSadAmountPerHeadCnt)as wemensSadAmountPerHeadCnt, " +
			"		avg(wemensSalTotalPerGroupCnt)as wemensSalTotalPerGroupCnt, " +
			"		avg(wemensSadAmountPerGroupCnt)as wemensSadAmountPerGroupCnt , " +
			"		avg(wemensSumSalHeadCount)as wemensSumSalHeadCount, " +
			"		avg(wemensSumSalTotal)as wemensSumSalTotal, " +
			"		avg(COALESCE(mensSad.srFirstHeadCount ,0))  as wemensSrFirstHeadCount, " +
			"		avg(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as wemensSrFirstTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as wemensSrFirstUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as wemensSrFirstAmount, " +
			"		avg(COALESCE(mensSad.srRepeaterHeadCount ,0))  as wemensSrRepeaterHeadCount, " +
			"		avg(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as wemensSrRepeaterTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as wemensSrRepeaterUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as wemensSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS wemensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS wemensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1)AS wemensSadAmountPerHeadCnt," +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS wemensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS wemensSumSalTotal " +
			"		FROM ( " +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/ " +
			"			AND sal.sal_consumer_kbn in /*wemensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	AND sal1.sal_term_id = sad.sad_term_id 	AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		WHERE hol.hol_holiday IS NULL " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(COALESCE(srSalFirstTotal,0)),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no," +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount," +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( (" +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"					FROM sales salp " +
			"					WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"					AND salp.office_cd = sal1.office_cd " +
			"					AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"					AND sal1.sal_kaiin_no IS NOT NULL " +
			"					AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"					ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.sal_consumer_kbn in /*wemensCustomerList*/(aaa)   " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS (   	" +
			"					SELECT *   	" +
			"					FROM tenpo_group_mapping tgm   	" +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/   	" +
			"					AND tgm.office_cd = sal1.office_cd )  " +
			"				)sal  " +
			"			LEFT OUTER JOIN (  	" +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details  " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days	" +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) AS wemens " +
			"ON mens.weekCnt = wemens.weekCnt " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		count(weekText)as weekCnt," +
			"		avg(otherHeadCntPerSeatCnt) as otherHeadCntPerSeatCnt, " +
			"		avg(otherSalTotalPerHeadCnt)as otherSalTotalPerHeadCnt, " +
			"		avg(otherSadAmountPerHeadCnt)as otherSadAmountPerHeadCnt, " +
			"		avg(otherSalTotalPerGroupCnt)as otherSalTotalPerGroupCnt, " +
			"		avg(otherSadAmountPerGroupCnt)as otherSadAmountPerGroupCnt , " +
			"		avg(otherSumSalHeadCount)as otherSumSalHeadCount, " +
			"		avg(otherSumSalTotal)as otherSumSalTotal, " +
			"		avg(COALESCE(mensSad.srFirstHeadCount ,0))  as otherSrFirstHeadCount, " +
			"		avg(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as otherSrFirstTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as otherSrFirstUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as otherSrFirstAmount, " +
			"		avg(COALESCE(mensSad.srRepeaterHeadCount ,0))  as otherSrRepeaterHeadCount, " +
			"		avg(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as otherSrRepeaterTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as otherSrRepeaterUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as otherSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS otherHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS otherSumSalHeadCount,  " +
			"			COALESCE(SUM(sal1.sal_total),0) AS otherSumSalTotal 	" +
			"		FROM (" +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON (" +
			"			SELECT sc1.sc_seat_count_cd  " +
			"			FROM seat_count sc1  " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/  " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/  " +
			"			AND (sal.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal.sal_consumer_kbn IS NULL )) AS sal1 	" +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' )" +
			"		LEFT JOIN (" +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	" +
			"		AND sal1.sal_term_id = sad.sad_term_id 	" +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		WHERE hol.hol_holiday IS NULL " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount 	" +
			"		FROM( " +
			"			SELECT  " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"			 	COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"			 	COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount,  " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd	" +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND ( sal1.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal1.sal_consumer_kbn IS NULL )   " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"				  	SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no  ) as sad " +
			"			ON sad.company_cd = sal.company_cd " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) AS other " +
			"ON mens.weekCnt = other.weekCnt " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		count(weekText)as weekCnt, " +
			"		avg(allsHeadCntPerSeatCnt) as allsHeadCntPerSeatCnt, " +
			"		avg(allsSalTotalPerHeadCnt)as allsSalTotalPerHeadCnt, " +
			"		avg(allsSadAmountPerHeadCnt)as allsSadAmountPerHeadCnt, " +
			"		avg(allsSalTotalPerGroupCnt)as allsSalTotalPerGroupCnt, " +
			"		avg(allsSadAmountPerGroupCnt)as allsSadAmountPerGroupCnt , " +
			"		avg(allsSumSalHeadCount)as allsSumSalHeadCount, " +
			"		avg(allsSumSalTotal)as allsSumSalTotal, " +
			"		avg(COALESCE(mensSad.srFirstHeadCount ,0))  as allsSrFirstHeadCount, " +
			"		avg(round(COALESCE(mensSad.srFirstTotal ,0) ,1) )  as allsSrFirstTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as allsSrFirstUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as allsSrFirstAmount, " +
			"		avg(COALESCE(mensSad.srRepeaterHeadCount ,0))  as allsSrRepeaterHeadCount, " +
			"		avg(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as allsSrRepeaterTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as allsSrRepeaterUnitTotal, " +
			"		avg(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as allsSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS allsHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS allsSumSalHeadCount,  COALESCE(SUM(sal1.sal_total),0) AS allsSumSalTotal 	FROM (  SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"		FROM days " +
			"		WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"	LEFT JOIN seat_count sc " +
			"	ON (" +
			"		SELECT sc1.sc_seat_count_cd " +
			"		FROM seat_count sc1 " +
			"		WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"		AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"		AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"		ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"	LEFT JOIN ( " +
			"		SELECT * FROM sales sal " +
			"		WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'   " +
			"		AND sal.office_cd = /*skey.schOfficeCd*/ ) AS sal1 " +
			"	ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) 	" +
			"	LEFT JOIN (  " +
			"		SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"		FROM sales_details sad1  " +
			"		GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"	ON sal1.company_cd = sad.company_cd " +
			"	AND sal1.office_cd = sad.office_cd " +
			"	AND sal1.sal_term_id = sad.sad_term_id 	" +
			"	AND sal1.sales_no = sad.sales_no 	" +
			"	LEFT JOIN (" +
			"		SELECT * FROM holiday  " +
			"		WHERE company_cd = /*skey.schCompanyCd*/  " +
			"		AND NOT cancel_flg   " +
			"		AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"	ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"	WHERE hol.hol_holiday IS NULL " +
			"	GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count 	ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*," +
			"					COALESCE( (  " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1   ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE   sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/  " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal  " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad  " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date  " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) AS alls " +
			"ON mens.weekCnt = alls.weekCnt "
			)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public SalesAddDto selectAvgBySkey( SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList );

	/**
	 * 合計値取得
	 * @author shimajiri;2011/01/07
	 * @param skey
	 * @param mensCustomerList
	 * @param wemensCustomerList
	 * @param otherCustomerList
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM (" +
			"	SELECT " +
			"		count(weekText) as weekCnt," +
			"		sum(mensHeadCntPerSeatCnt) as mensHeadCntPerSeatCnt," +
			"		sum(mensSalTotalPerHeadCnt)as mensSalTotalPerHeadCnt," +
			"		sum(mensSadAmountPerHeadCnt)as mensSadAmountPerHeadCnt," +
			"		sum(mensSalTotalPerGroupCnt)as mensSalTotalPerGroupCnt, " +
			"		sum(mensSadAmountPerGroupCnt)as mensSadAmountPerGroupCnt , " +
			"		sum(mensSumSalHeadCount)as mensSumSalHeadCount, " +
			"		sum(mensSumSalTotal)as mensSumSalTotal, " +
			"		sum(COALESCE(mensSad.srFirstHeadCount ,0))  as mensSrFirstHeadCount, " +
			"		sum(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as mensSrFirstTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as mensSrFirstUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as mensSrFirstAmount, " +
			"		sum(COALESCE(mensSad.srRepeaterHeadCount ,0))  as mensSrRepeaterHeadCount, " +
			"		sum(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as mensSrRepeaterTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as mensSrRepeaterUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as mensSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS mensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS mensSadAmountPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)AS mensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1)  AS mensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS mensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS mensSumSalTotal " +
			"		FROM ( " +
			"			SELECT " +
			"				EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN (" +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"		AND sal.office_cd = /*skey.schOfficeCd*/ 	" +
			"		AND sal.sal_consumer_kbn in /*mensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd " +
			"		AND sal1.sal_term_id = sad.sad_term_id " +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		WHERE hol.hol_holiday IS NULL " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(COALESCE(srSalFirstTotal,0)),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount , " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  	" +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, 	" +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT 	" +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 " +
			"					) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'  " +
			"				AND sal1.sal_consumer_kbn in /*mensCustomerList*/(aaa) " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd ) " +
			"				)sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no " +
			"				) as sad " +
			"			on sad.company_cd = sal.company_cd " +
			"			and sad.sad_term_id = sal.sal_term_id " +
			"			and sad.office_cd = sal.office_cd 	" +
			"			and sad.sales_no = sal.sales_no " +
			"			and sad.sad_open_date = sal.sal_open_date " +
			"			and sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) as mens " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		count(weekText)as weekCnt," +
			"		sum(wemensHeadCntPerSeatCnt) as wemensHeadCntPerSeatCnt," +
			"		sum(wemensSalTotalPerHeadCnt)as wemensSalTotalPerHeadCnt, " +
			"		sum(wemensSadAmountPerHeadCnt)as wemensSadAmountPerHeadCnt, " +
			"		sum(wemensSalTotalPerGroupCnt)as wemensSalTotalPerGroupCnt, " +
			"		sum(wemensSadAmountPerGroupCnt)as wemensSadAmountPerGroupCnt , " +
			"		sum(wemensSumSalHeadCount)as wemensSumSalHeadCount, " +
			"		sum(wemensSumSalTotal)as wemensSumSalTotal, " +
			"		sum(COALESCE(mensSad.srFirstHeadCount ,0))  as wemensSrFirstHeadCount, " +
			"		sum(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as wemensSrFirstTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as wemensSrFirstUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as wemensSrFirstAmount, " +
			"		sum(COALESCE(mensSad.srRepeaterHeadCount ,0))  as wemensSrRepeaterHeadCount, " +
			"		sum(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as wemensSrRepeaterTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as wemensSrRepeaterUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as wemensSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd, " +
			"			day.openDate AS openDate, " +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount, " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg, " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg , " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg, " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS wemensHeadCntPerSeatCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS wemensSalTotalPerHeadCnt, " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1)AS wemensSadAmountPerHeadCnt," +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSalTotalPerGroupCnt, " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS wemensSadAmountPerGroupCnt, " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS wemensSumSalHeadCount, " +
			"			COALESCE(SUM(sal1.sal_total),0) AS wemensSumSalTotal " +
			"		FROM ( " +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON ( " +
			"			SELECT sc1.sc_seat_count_cd " +
			"			FROM seat_count sc1 " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/ " +
			"			AND sal.sal_consumer_kbn in /*wemensCustomerList*/(aaa) ) AS sal1 " +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) " +
			"		LEFT JOIN ( " +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	AND sal1.sal_term_id = sad.sad_term_id 	AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/ ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		WHERE hol.hol_holiday IS NULL " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date, " +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(COALESCE(srSalFirstTotal,0)),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no," +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount," +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( (" +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"					FROM sales salp " +
			"					WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"					AND salp.office_cd = sal1.office_cd " +
			"					AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"					AND sal1.sal_kaiin_no IS NOT NULL " +
			"					AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"					ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.sal_consumer_kbn in /*wemensCustomerList*/(aaa)   " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS (   	" +
			"					SELECT *   	" +
			"					FROM tenpo_group_mapping tgm   	" +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/   	" +
			"					AND tgm.office_cd = sal1.office_cd )  " +
			"				)sal  " +
			"			LEFT OUTER JOIN (  	" +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details  " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no )as days	" +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) AS wemens " +
			"ON mens.weekCnt = wemens.weekCnt " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		count(weekText)as weekCnt," +
			"		sum(otherHeadCntPerSeatCnt) as otherHeadCntPerSeatCnt, " +
			"		sum(otherSalTotalPerHeadCnt)as otherSalTotalPerHeadCnt, " +
			"		sum(otherSadAmountPerHeadCnt)as otherSadAmountPerHeadCnt, " +
			"		sum(otherSalTotalPerGroupCnt)as otherSalTotalPerGroupCnt, " +
			"		sum(otherSadAmountPerGroupCnt)as otherSadAmountPerGroupCnt , " +
			"		sum(otherSumSalHeadCount)as otherSumSalHeadCount, " +
			"		sum(otherSumSalTotal)as otherSumSalTotal, " +
			"		sum(COALESCE(mensSad.srFirstHeadCount ,0))  as otherSrFirstHeadCount, " +
			"		sum(round(COALESCE(mensSad.srFirstTotal ,0) ,1) ) as otherSrFirstTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as otherSrFirstUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as otherSrFirstAmount, " +
			"		sum(COALESCE(mensSad.srRepeaterHeadCount ,0))  as otherSrRepeaterHeadCount, " +
			"		sum(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as otherSrRepeaterTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as otherSrRepeaterUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as otherSrRepeaterAmount " +
			"	FROM (" +
			"	 	SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1)AS otherHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS otherSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS otherSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS otherSumSalHeadCount,  " +
			"			COALESCE(SUM(sal1.sal_total),0) AS otherSumSalTotal 	" +
			"		FROM (" +
			"			SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"			FROM days " +
			"			WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"		LEFT JOIN seat_count sc " +
			"		ON (" +
			"			SELECT sc1.sc_seat_count_cd  " +
			"			FROM seat_count sc1  " +
			"			WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"			AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"			AND sc1.office_cd = /*skey.schOfficeCd*/  " +
			"			ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM sales sal " +
			"			WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"			AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"			AND sal.office_cd = /*skey.schOfficeCd*/  " +
			"			AND (sal.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal.sal_consumer_kbn IS NULL )) AS sal1 	" +
			"		ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' )" +
			"		LEFT JOIN (" +
			"			SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"			FROM sales_details sad1 " +
			"			GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"		ON sal1.company_cd = sad.company_cd " +
			"		AND sal1.office_cd = sad.office_cd 	" +
			"		AND sal1.sal_term_id = sad.sad_term_id 	" +
			"		AND sal1.sales_no = sad.sales_no " +
			"		LEFT JOIN ( " +
			"			SELECT * FROM holiday " +
			"			WHERE company_cd = /*skey.schCompanyCd*/ " +
			"			AND NOT cancel_flg " +
			"			AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"		ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"		WHERE hol.hol_holiday IS NULL " +
			"		GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count " +
			"		ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount, " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal ,  " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount, " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount 	" +
			"		FROM( " +
			"			SELECT  " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"			 	COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"			 	COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount,  " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*, " +
			"					COALESCE( ( " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd	" +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1 ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND ( sal1.sal_consumer_kbn NOT IN /*otherCustomerList*/(aaa) OR sal1.sal_consumer_kbn IS NULL )   " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"				  	SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/ " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no  ) as sad " +
			"			ON sad.company_cd = sal.company_cd " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) AS other " +
			"ON mens.weekCnt = other.weekCnt " +
			"LEFT OUTER JOIN (" +
			"	SELECT " +
			"		count(weekText)as weekCnt, " +
			"		sum(allsHeadCntPerSeatCnt) as allsHeadCntPerSeatCnt, " +
			"		sum(allsSalTotalPerHeadCnt)as allsSalTotalPerHeadCnt, " +
			"		sum(allsSadAmountPerHeadCnt)as allsSadAmountPerHeadCnt, " +
			"		sum(allsSalTotalPerGroupCnt)as allsSalTotalPerGroupCnt, " +
			"		sum(allsSadAmountPerGroupCnt)as allsSadAmountPerGroupCnt , " +
			"		sum(allsSumSalHeadCount)as allsSumSalHeadCount, " +
			"		sum(allsSumSalTotal)as allsSumSalTotal, " +
			"		sum(COALESCE(mensSad.srFirstHeadCount ,0))  as allsSrFirstHeadCount, " +
			"		sum(round(COALESCE(mensSad.srFirstTotal ,0) ,1) )  as allsSrFirstTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitTotal ,0),1))  as allsSrFirstUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srFirstUnitAmount ,0) ,1)) as allsSrFirstAmount, " +
			"		sum(COALESCE(mensSad.srRepeaterHeadCount ,0))  as allsSrRepeaterHeadCount, " +
			"		sum(round(COALESCE(mensSad.srRepeaterTotal ,0) ,1)) as allsSrRepeaterTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitTotal ,0) ,1)) as allsSrRepeaterUnitTotal, " +
			"		sum(round(COALESCE(mensSad.srRepeaterUnitAmount ,0) ,1)) as allsSrRepeaterAmount " +
			"	FROM ( " +
			"		SELECT " +
			"			day.weekCd AS weekCd," +
			"			day.openDate AS openDate," +
			"			day.weekText AS weekText, " +
			"			sc.sc_seat_count AS scSeatCount,  " +
			"			CASE WHEN hol.hol_holiday IS NOT null THEN true ELSE false END AS holidayFlg,  " +
			"			CASE WHEN sc.sc_seat_count IS NOT NULL THEN true ELSE false END AS seatFlg ,  " +
			"			CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) != 0 THEN true ELSE false END AS salFlg,  " +
			"			round(CASE WHEN COALESCE(sc.sc_seat_count,0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) / CAST(COALESCE(sc.sc_seat_count,0) AS decimal) END ,1) AS allsHeadCntPerSeatCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSalTotalPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(SUM(sal1.sal_head_count),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(SUM(sal1.sal_head_count),0) AS decimal) END ,1) AS allsSadAmountPerHeadCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sal1.sal_total),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSalTotalPerGroupCnt,  " +
			"			round(CASE WHEN COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) = 0 THEN 0 ELSE CAST(COALESCE(SUM(sad.sumSadAmount),0) AS decimal) / CAST(COALESCE(COUNT(DISTINCT sal1.office_cd || '-' || sal1.sal_term_id || '-' || sal1.sal_group_no),0) AS decimal) END ,1) AS allsSadAmountPerGroupCnt,  " +
			"			COALESCE(SUM(sal1.sal_head_count),0) AS allsSumSalHeadCount,  COALESCE(SUM(sal1.sal_total),0) AS allsSumSalTotal 	FROM (  SELECT EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd,to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS openDate, (ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
			"		FROM days " +
			"		WHERE to_char(to_date( /*skey.startOpenDate*/, 'yyyy-MM-dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy-MM-dd') <= /*skey.endOpenDate*/ ) AS day " +
			"	LEFT JOIN seat_count sc " +
			"	ON (" +
			"		SELECT sc1.sc_seat_count_cd " +
			"		FROM seat_count sc1 " +
			"		WHERE to_date(day.openDate,'yyyy-MM-dd') >= sc1.sc_open_date  " +
			"		AND sc1.company_cd = /*skey.schCompanyCd*/  " +
			"		AND sc1.office_cd = /*skey.schOfficeCd*/ " +
			"		ORDER BY sc1.sc_open_date DESC LIMIT 1) = sc.sc_seat_count_cd " +
			"	LEFT JOIN ( " +
			"		SELECT * FROM sales sal " +
			"		WHERE sal.company_cd = /*skey.schCompanyCd*/ " +
			"		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'   " +
			"		AND sal.office_cd = /*skey.schOfficeCd*/ ) AS sal1 " +
			"	ON day.openDate = to_char( sal1.sal_open_date ,'yyyy-MM-dd' ) 	" +
			"	LEFT JOIN (  " +
			"		SELECT sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no, SUM(sad1.sad_amount) AS sumSadAmount  " +
			"		FROM sales_details sad1  " +
			"		GROUP BY sad1.company_cd, sad1.office_cd, sad1.sad_term_id, sad1.sales_no ) AS sad " +
			"	ON sal1.company_cd = sad.company_cd " +
			"	AND sal1.office_cd = sad.office_cd " +
			"	AND sal1.sal_term_id = sad.sad_term_id 	" +
			"	AND sal1.sales_no = sad.sales_no 	" +
			"	LEFT JOIN (" +
			"		SELECT * FROM holiday  " +
			"		WHERE company_cd = /*skey.schCompanyCd*/  " +
			"		AND NOT cancel_flg   " +
			"		AND office_cd = /*skey.schOfficeCd*/   ) AS hol " +
			"	ON day.openDate = to_char( hol.hol_holiday ,'yyyy-MM-dd' ) " +
			"	WHERE hol.hol_holiday IS NULL " +
			"	GROUP BY day.weekCd,day.openDate,day.weekText,hol.hol_holiday,sc.sc_seat_count 	ORDER BY openDate ASC )as mensSal " +
			"	LEFT OUTER JOIN ( " +
			"		SELECT " +
			"			open_date," +
			"			sum(srFirstHeadCount) AS srFirstHeadCount," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalFirstTotal,0)),0) ELSE 0 END AS srFirstTotal ," +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(srSalFirstTotal),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitTotal , " +
			"			CASE WHEN sum(srFirstHeadCount) != 0 THEN CAST(COALESCE(sum(firstAmount),0) AS decimal) / CAST(COALESCE(SUM(srFirstHeadCount),0) AS decimal) ELSE 0 END AS srFirstUnitAmount ,  " +
			"			sum(srRepeaterHeadCount) as srRepeaterHeadCount,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN COALESCE(SUM(COALESCE(srSalRepeaterTotal,0)),0) ELSE 0 END AS srRepeaterTotal , " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(srSalRepeaterTotal),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitTotal ,  " +
			"			CASE WHEN SUM(srRepeaterHeadCount) != 0 THEN CAST(COALESCE(sum(repeaterAmount),0) AS decimal) / CAST(COALESCE(SUM(srRepeaterHeadCount),0) AS decimal) ELSE 0 END AS srRepeaterUnitAmount " +
			"		FROM( " +
			"			SELECT " +
			"				sad.sales_no, " +
			"				to_char(sal.sal_open_date,'yyyy-MM-dd') AS open_date, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then sal.sal_total else 0 end),0) AS srSalFirstTotal," +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg then 0 else sal.sal_total end),0) AS srSalRepeaterTotal,  " +
			"				COALESCE(sum(CASE WHEN sal.first_visit_flg THEN COALESCE(amount,0) ELSE 0 END),0) as firstAmount, COALESCE(sum(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(amount,0) END),0) as repeaterAmount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END),0) AS srFirstHeadCount, " +
			"				COALESCE(SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END),0) AS srRepeaterHeadCount " +
			"			FROM ( " +
			"				SELECT " +
			"					sal1.*," +
			"					COALESCE( (  " +
			"						SELECT CASE WHEN salp.company_cd = sal1.company_cd  AND salp.office_cd = sal1.office_cd  AND salp.sales_no = sal1.sales_no  THEN true ELSE false END " +
			"						FROM sales salp " +
			"						WHERE salp.company_cd = /*skey.schCompanyCd*/ AND salp.company_cd = sal1.company_cd " +
			"						AND salp.office_cd = sal1.office_cd " +
			"						AND salp.sal_returned_flg = sal1.sal_returned_flg " +
			"						AND sal1.sal_kaiin_no IS NOT NULL " +
			"						AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
			"						ORDER BY salp.sal_sales_date ASC LIMIT 1   ) , true) AS first_visit_flg " +
			"				FROM sales sal1 " +
			"				WHERE   sal1.company_cd = /*skey.schCompanyCd*/ " +
			"				AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"				AND sal1.office_cd = /*skey.schOfficeCd*/" +
			"				AND sal1.sal_open_date between /*skey.startOpenDate*/ AND /*skey.endOpenDate*/ " +
			"				AND EXISTS ( " +
			"					SELECT * " +
			"					FROM tenpo_group_mapping tgm " +
			"					WHERE tgm.company_cd = /*skey.schCompanyCd*/  " +
			"					AND tgm.office_cd = sal1.office_cd )  )sal  " +
			"			LEFT OUTER JOIN ( " +
			"				SELECT sales_no,company_cd, office_cd ,sad_term_id,sad_open_date,sum(sad_amount)as amount " +
			"				FROM sales_details " +
			"				GROUP BY company_cd,office_cd ,sad_term_id,sad_open_date,sales_no ) as sad  " +
			"			ON sad.company_cd = sal.company_cd  " +
			"			AND sad.sad_term_id = sal.sal_term_id " +
			"			AND sad.office_cd = sal.office_cd " +
			"			AND sad.sales_no = sal.sales_no " +
			"			AND sad.sad_open_date = sal.sal_open_date  " +
			"			AND sad.sales_no = sal.sales_no " +
			"			GROUP BY to_char(sal.sal_open_date,'yyyy-MM-dd') ,sad.sales_no	)as days " +
			"		GROUP BY open_date )as mensSad " +
			"	ON mensSal.openDate = menssad.open_date ) AS alls " +
			"ON mens.weekCnt = alls.weekCnt "
			)
	@Arguments( { "skey" ,"mensCustomerList","wemensCustomerList","otherCustomerList"})
	public SalesAddDto selectSumBySkey( SalesSKey skey ,String[] mensCustomerList,String[] wemensCustomerList,String[] otherCustomerList );



}
