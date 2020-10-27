/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;


/**
 * 来店動機分析 DAO
 * @author ootsubo
 *
 */
public interface RaitenDoukiAnalyzeDao {

	/**
	 * 日付リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param analyzeSta
	 * @param analyzeEnd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"weekCd, " +
				"sales_date, " +
				"weekText, " +
				"holiday_flg " +
			"FROM " +
				"( " +
					"SELECT " +
						"EXTRACT(DOW FROM CAST( to_char(to_date(/*analyzeSta*/, 'yyyy-MM-dd') + cast_days_interval(da.days_count) ,'yyyy-MM-dd') AS DATE)) + 1 AS weekCd, " +
						"to_char(to_date(/*analyzeSta*/, 'yyyy-MM-dd') + cast_days_interval(da.days_count) ,'yyyy/MM/dd') AS sales_date, " +
						"(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( to_char(to_date(/*analyzeSta*/, 'yyyy-MM-dd') + cast_days_interval(da.days_count) ,'yyyy-MM-dd') AS DATE)) + 1 ] AS weekText " +
					"FROM  " +
						"days da " +
					"WHERE " +
						"to_char(to_date( /*analyzeSta*/, 'yyyy-MM-dd') + cast_days_interval(da.days_count), 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
				") days_tbl " +

				"LEFT OUTER JOIN " +

				"( " +
					"SELECT " +
						"to_char(hol_holiday, 'yyyy/MM/dd') AS hol_holiday, " +
						"true as holiday_flg " +
					"FROM " +
						"holiday " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND " +
						"office_cd = /*officeCd*/ " +
						"AND " +
						"cancel_flg = false " +
				") holiday_tbl " +

				"ON days_tbl.sales_date = holiday_tbl.hol_holiday " +

				"ORDER BY " +
					"sales_date ASC "
		)
	@Arguments({ "companyCd", "officeCd", "analyzeSta", "analyzeEnd" })
	public List<RaitenDoukiAnalyzeDto> selectDays( Integer companyCd, Integer officeCd, String analyzeSta, String analyzeEnd );

	/**
	 * 日付ごとの来店動機件数取得(所属店舗設定に基づいて初回来店動機を取得する)
	 * @param companyCd
	 * @param officeCd
	 * @param analyzeSta
	 * @param analyzeEnd
	 * @param kyaSex
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sales_date, " +
				"sal_douki, " +
				"SUM(head_count) AS count " +
			"FROM " +
				"( " +

					"/*IF selectKbn == 2 || selectKbn == 0*/" +
					"SELECT " +
						//"to_char(sal_sales_date, 'yyyy/MM/dd') AS sales_date " +
						//検索条件がsal_open_dateなので、表示もsal_open_dateにあわせる
						"to_char(sal_open_date, 'yyyy/MM/dd') AS sales_date " +
						",coalesce( sal_douki, '0' ) AS sal_douki " +
						",sal.sal_kaiin_no AS kaiin_no " +
						",sal.sal_head_count AS head_count " +
					"FROM hmma02103_stask_sales_temp sal " +

					"LEFT OUTER JOIN kokyaku kya " +
					"ON kya.kya_kaiin_no = sal.sal_kaiin_no " +
					"AND kya.company_cd = sal.company_cd " +

					"WHERE sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"/*IF kyaSex==1*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
					"/*IF kyaSex==2*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
					"/*IF kyaSex==9*/AND (kya.kya_sex = /*kyaSex*/ OR kya.kya_sex is null OR kya.kya_sex = '')/*END*/ " +
					"/*IF kyaNendai!=null*/AND kya.kya_nendai = /*kyaNendai*//*END*/ " +
					"AND to_char(sal_open_date, 'yyyy-MM-dd') >= /*analyzeSta*/ AND to_char(sal_open_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
					"/*IF goodsId!=null*/AND sal.sales_no IN ( SELECT sales_no FROM sales_details WHERE sad_goods_id = /*goodsId*/ )/*END*/ " +
					"/*END*/" +

					"/*IF selectKbn == 2*/" +
					"UNION ALL " +
					"/*END*/" +

					"/*IF selectKbn == 2 || selectKbn == 1*/" +
					"SELECT " +
						"to_char(fvod.fv_open_date, 'yyyy/MM/dd') AS sales_date, " +
						"CASE WHEN coalesce( kya.kya_douki, '' ) = '' THEN '0' ELSE kya.kya_douki END AS sal_douki " +
						", kya.kya_kaiin_no AS kaiin_no " +
						", 1 AS head_count " +
					"FROM kokyaku kya " +

					"/*IF !singleOffice*/" +
					"INNER JOIN kokyaku_office_mapping map " +
					"ON kya.kokyaku_cd = map.kokyaku_cd " +
					"AND kya.company_cd = map.company_cd " +
					"AND map.office_cd = /*officeCd*/ " +
					"/*END*/" +

					"INNER JOIN first_visit_open_date fvod " +
					"ON kya.company_cd = fvod.company_cd " +
					"AND kya.kya_kaiin_no = fvod.kaiin_no " +
					"AND fvod.office_cd = /*officeCd*/ " +
					"AND fvod.fv_open_date BETWEEN to_date(/*analyzeSta*/, 'YYYY-MM-DD') AND to_date(/*analyzeEnd*/, 'YYYY-MM-DD') " +

					"WHERE kya.company_cd = /*companyCd*/ " +
					"/*IF kyaSex==1*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
					"/*IF kyaSex==2*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
					"/*IF kyaSex==9*/AND (kya.kya_sex = /*kyaSex*/ OR kya.kya_sex is null OR kya.kya_sex = '')/*END*/ " +
					"/*IF kyaNendai!=null*/AND kya.kya_nendai = /*kyaNendai*//*END*/ " +
//					"AND to_char(kya.reg_date, 'yyyy-MM-dd') >= /*analyzeSta*/ AND to_char(kya.reg_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
					"/*END*/" +
				") AS tbl " +
			"GROUP BY sales_date, sal_douki " +
			"ORDER BY sales_date ASC "
		)
	@Arguments({ "companyCd", "officeCd", "analyzeSta", "analyzeEnd", "kyaSex", "kyaNendai", "goodsId", "selectKbn", "singleOffice" })
	public List<RaitenDoukiAnalyzeDto> selectRaitenDoukiData( Integer companyCd, Integer officeCd, String analyzeSta, String analyzeEnd, String kyaSex, String kyaNendai, String goodsId,
			String selectKbn, boolean singleOffice);

	/**
	 * 店舗ごとの来店動機件数取得(所属店舗設定に基づいて初回来店動機を取得する)
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param analyzeSta
	 * @param analyzeEnd
	 * @param kyaSex
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.of_sort_no, " +
				"tbl.office_cd, " +
				"tbl.sal_douki, " +
				"SUM(tbl.head_count) AS count " +
			"FROM " +
				"( " +
					"/*IF selectKbn == 2 || selectKbn == 0*/" +
					"SELECT " +
						"sal.office_cd " +
						",coalesce( sal_douki, '0' ) AS sal_douki " +
						",sal.sal_kaiin_no AS kaiin_no " +
						",sal.sal_head_count AS head_count " +
					"FROM sales sal " +

					" INNER JOIN tenpo_group_mapping tgm ON " +
					"   sal.company_cd = tgm.company_cd " +
					" AND sal.office_cd = tgm.office_cd " +
					" AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +

					"LEFT OUTER JOIN kokyaku kya " +
						"ON kya.kya_kaiin_no = sal.sal_kaiin_no " +
						"AND kya.company_cd = sal.company_cd " +

					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"/*IF kyaSex==1*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==2*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==9*/AND (kya.kya_sex = /*kyaSex*/ OR kya.kya_sex is null OR kya.kya_sex = '')/*END*/ " +
						"/*IF kyaNendai!=null*/AND kya.kya_nendai = /*kyaNendai*//*END*/ " +
						"AND to_char(sal_open_date, 'yyyy-MM-dd') >= /*analyzeSta*/ AND to_char(sal_open_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
						"/*IF goodsId!=null*/AND sal.sales_no IN ( SELECT sales_no FROM sales_details WHERE sad_goods_id = /*goodsId*/ )/*END*/ " +
					"/*END*/" +

					"/*IF selectKbn == 2*/" +
					"UNION ALL " +
					"/*END*/" +

					"/*IF selectKbn == 2 || selectKbn == 1*/" +
					"SELECT " +

						"/*IF !singleOffice*/map.office_cd, /*END*/" +
						"/*IF singleOffice*//*singleOfficeCd*/ as office_cd, /*END*/" +
						"CASE " +
							"WHEN coalesce( kya.kya_douki, '' ) = '' " +
							"THEN '0' " +
							"ELSE kya.kya_douki " +
							"END AS sal_douki " +
							", kya.kya_kaiin_no AS kaiin_no " +
							", 1 AS head_count " +
					"FROM kokyaku kya " +

					"/*IF singleOffice*/" +
					"INNER JOIN first_visit_open_date fvod " +
					"ON kya.company_cd = fvod.company_cd " +
					"AND kya.kya_kaiin_no = fvod.kaiin_no " +
					"AND fvod.office_cd = /*singleOfficeCd*/ " +
					"AND fvod.fv_open_date BETWEEN to_date(/*analyzeSta*/, 'YYYY-MM-DD') AND to_date(/*analyzeEnd*/, 'YYYY-MM-DD') " +
					"/*END*/" +

					"/*IF !singleOffice*/" +
					"INNER JOIN kokyaku_office_mapping map " +
					"ON kya.kokyaku_cd = map.kokyaku_cd " +
					"AND kya.company_cd = map.company_cd " +

					"INNER JOIN tenpo_group_mapping tgm " +
					"ON map.company_cd = tgm.company_cd " +
					"AND map.office_cd = tgm.office_cd " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +

					"INNER JOIN first_visit_open_date fvod " +
					"ON kya.company_cd = fvod.company_cd " +
					"AND kya.kya_kaiin_no = fvod.kaiin_no " +
					"AND fvod.office_cd = tgm.office_cd " +
					"AND fvod.fv_open_date BETWEEN to_date(/*analyzeSta*/, 'YYYY-MM-DD') AND to_date(/*analyzeEnd*/, 'YYYY-MM-DD') " +
					"/*END*/" +

					"WHERE " +
						"kya.company_cd = /*companyCd*/ " +
						"/*IF kyaSex==1*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==2*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==9*/AND (kya.kya_sex = /*kyaSex*/ OR kya.kya_sex is null OR kya.kya_sex = '')/*END*/ " +
						"/*IF kyaNendai!=null*/AND kya.kya_nendai = /*kyaNendai*//*END*/ " +
//						"AND to_char(kya.reg_date, 'yyyy-MM-dd') >= /*analyzeSta*/ AND to_char(kya.reg_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
					"/*END*/" +
				") AS tbl " +
				"LEFT JOIN office o " +
				"ON o.company_cd = /*companyCd*/ " +
				"AND o.office_cd = tbl.office_cd " +
			"GROUP BY o.of_sort_no, tbl.office_cd, tbl.sal_douki " +
			"ORDER BY o.of_sort_no, tbl.office_cd"
		)
	@Arguments({ "companyCd", "tenpoGroupNo", "analyzeSta", "analyzeEnd", "kyaSex", "kyaNendai", "goodsId", "selectKbn", "singleOffice", "singleOfficeCd" })
	public List<RaitenDoukiAnalyzeDto> selectRaitenDoukiDataByTenpoGroup( Integer companyCd, Integer tenpoGroupNo, String analyzeSta, String analyzeEnd, String kyaSex, String kyaNendai, String goodsId,
			String selectKbn, boolean singleOffice, Integer singleOfficeCd);


	/**
	 * 指定条件での売上件数を取得
	 * @param companyCd
	 * @param officeCd
	 * @param analyzeSta
	 * @param analyzeEnd
	 * @param kyaSex
	 * @param kyaNendai
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"( " +
					"SELECT " +
						"to_char(sal_sales_date, 'yyyy/MM/dd') AS sales_date " +
					"FROM " +
						"sales sal " +
						"LEFT OUTER JOIN kokyaku kya ON kya.kya_kaiin_no = sal.sal_kaiin_no " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND " +
						"sal.office_cd = /*officeCd*/ " +
						"/*IF kyaSex==1*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==2*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==9*/AND (kya.kya_sex = /*kyaSex*/ OR kya.kya_sex is null)/*END*/ " +
						"/*IF kyaNendai!=null*/AND kya.kya_nendai = /*kyaNendai*//*END*/ " +
						"AND " +
						"to_char(sal_sales_date, 'yyyy-MM-dd') >= /*analyzeSta*/ AND to_char(sal_sales_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
						"/*IF goodsId!=null*/AND sal.sales_no IN ( SELECT sales_no FROM sales_details WHERE sad_goods_id = /*goodsId*/ )/*END*/ " +
				") days_tbl " +

				"LEFT OUTER JOIN " +

				"( " +
					"SELECT " +
						"to_char(hol_holiday, 'yyyy/MM/dd') AS hol_holiday, " +
						"true as holiday_flg " +
					"FROM " +
						"holiday " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND " +
						"office_cd = /*officeCd*/ " +
						"AND " +
						"cancel_flg = false " +
				") holiday_tbl " +

				"ON days_tbl.sales_date = holiday_tbl.hol_holiday " +
			"WHERE " +
				"holiday_flg is null "
		)
	@Arguments({ "companyCd", "officeCd", "analyzeSta", "analyzeEnd", "kyaSex", "kyaNendai", "goodsId" })
	public int selectSalesCount( Integer companyCd, Integer officeCd, String analyzeSta, String analyzeEnd, String kyaSex, String kyaNendai, String goodsId );

	/**
	 * 指定条件での売上件数を取得
	 * @param companyCd
	 * @param officeCd
	 * @param analyzeSta
	 * @param analyzeEnd
	 * @param kyaSex
	 * @param kyaNendai
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"( " +
					"SELECT " +
						" sal.office_cd " +
						",to_char(sal_sales_date, 'yyyy/MM/dd') AS sales_date " +
					"FROM " +
						"sales sal " +

					"LEFT OUTER JOIN kokyaku kya ON kya.kya_kaiin_no = sal.sal_kaiin_no " +

					"INNER JOIN tenpo_group_mapping tgm ON " +
						" sal.company_cd = tgm.company_cd " +
						" AND sal.office_cd = tgm.office_cd " +
						" AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"/*IF kyaSex==1*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==2*/AND kya.kya_sex = /*kyaSex*//*END*/ " +
						"/*IF kyaSex==9*/AND (kya.kya_sex = /*kyaSex*/ OR kya.kya_sex is null)/*END*/ " +
						"/*IF kyaNendai!=null*/AND kya.kya_nendai = /*kyaNendai*//*END*/ " +
						"AND " +
						"to_char(sal_sales_date, 'yyyy-MM-dd') >= /*analyzeSta*/ AND to_char(sal_sales_date, 'yyyy-MM-dd') <= /*analyzeEnd*/ " +
						"/*IF goodsId!=null*/AND sal.sales_no IN ( SELECT sales_no FROM sales_details WHERE sad_goods_id = /*goodsId*/ )/*END*/ " +
				") days_tbl " +

				"LEFT OUTER JOIN " +

				"( " +
					"SELECT " +
						" office_cd " +
						",to_char(hol_holiday, 'yyyy/MM/dd') AS hol_holiday, " +
						"true as holiday_flg " +
					"FROM " +
						"holiday h " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND " +
						"cancel_flg = false " +
				") holiday_tbl " +

				"ON days_tbl.sales_date = holiday_tbl.hol_holiday " +
				" AND days_tbl.office_cd = holiday_tbl.office_cd " +
			"WHERE " +
				"holiday_flg is null "
		)
	@Arguments({ "companyCd", "tenpoGroupNo", "analyzeSta", "analyzeEnd", "kyaSex", "kyaNendai", "goodsId" })
	public int selectSalesCountByTenpoGroup( Integer companyCd, Integer tenpoGroupNo, String analyzeSta, String analyzeEnd, String kyaSex, String kyaNendai, String goodsId );
}
