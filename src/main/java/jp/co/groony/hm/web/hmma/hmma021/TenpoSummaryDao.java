/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

//import java.sql.Timestamp;
import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 店舗売上来店総括表DAO
 * @author s.takahashi
 *
 */
@S2Dao(bean=TenpoSummaryDto.class)
public interface TenpoSummaryDao {

	/**
	 * 店舗件数取得
	 * @param 会社コード、店舗グループNO
	 * @return
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) " +
		"FROM ( " +
			"SELECT " +
				"tg.company_cd, " +
				"tg.tenpo_group_no, " +
				"tg.tenpo_group_kbn, " +
				"tgm.office_cd " +
			"FROM " +
				"tenpo_group tg " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tg.company_cd = tgm.company_cd " +
			"AND " +
				"tg.tenpo_group_no = tgm.tenpo_group_no " +
			"AND " +
				"tg.company_cd = /*companyCd*/ " +
			"WHERE " +
				"EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgme " +
					"WHERE " +
						"tgme.company_cd = /*companyCd*/ " +
					"AND " +
						"tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND " +
						"tgme.office_cd = tgm.office_cd " +
				") " +
			"AND " +
				"tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
		") tenpo "
	)
	@Arguments( { "companyCd", "tenpoGroupNo"  })
	public int selectTenpoCnt(Integer companyCd,Integer tenpoGroupNo);


	/**
	 * 店舗テンポラリ作成
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループNO
	 */
	@Sql(

		"CREATE TEMPORARY TABLE " +
			"tenpo_temp_999 " +
		"AS " +
		"SELECT " +
			"tenpo.company_cd, " +
			"tenpo.tenpo_group_no, " +
			"tenpo.tenpo_group_kbn, " +
			"tenpo.office_cd, " +
			"tenpo.tenpo_group_name, " +
			"tenpo.of_s_name, " +
			"tenpo.of_sort_no " +
		"FROM ( " +
			"SELECT " +
				"tg.company_cd, " +
				"tg.tenpo_group_no, " +
				"tg.tenpo_group_kbn, " +
				"tgm.office_cd, " +
				"of.of_name AS tenpo_group_name, " +
				"of.of_s_name, " +
				"of.of_sort_no " +
			"FROM " +
				"tenpo_group tg " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = /*companyCd*/ " +
			"AND " +
				"tg.tenpo_group_no = tgm.tenpo_group_no " +
			"LEFT JOIN " +
				"office of " +
			"ON " +
				"of.company_cd = /*companyCd*/ " +
			"AND " +
				"tgm.office_cd = of.office_cd " +
			"WHERE " +
				"tg.company_cd = /*companyCd*/ " +
			"AND " +
				"tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " + //-- 単独店舗
			"AND " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgme " +
					"WHERE " +
						"tgme.company_cd = /*companyCd*/ " +
						"AND tgme.tenpo_group_no = /*tenpoGroupNo*/ " + //-- 全店
						"AND tgm.office_cd = tgme.office_cd " +
				") " +
		") tenpo 	" + //-- // 店舗一覧
		"ORDER BY tenpo.of_sort_no ASC, tenpo.office_cd ASC "

	)
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public void createTenpoTemp999(Integer companyCd, Integer tenpoGroupNo);


	/**
	 * 店舗テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE tenpo_temp_999 " +
			"ADD CONSTRAINT tenpo_temp_999_pkey " +
			"PRIMARY KEY(company_cd, office_cd) ")
	public void createTenpoTempPkey999();

	/**
	 * 店舗テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS tenpo_temp_999")
	public void deleteTenpoTemp999();



	/**
	 * 売上予約テンポラリ作成
	 * @param companyCd 会社コード
	 * @param startSate 売上計上範囲開始日
	 * @param endDate 売上計上範囲終了日
	 */
	@Sql(

		"CREATE TEMPORARY TABLE sal_rsv_temp " +
		"AS " +
		"SELECT  " + //-- 期間指定売上に診療詳細を連結
			"sal.*, rsv.medical_detail_kbn " +
		"FROM ( " +
			"SELECT " + //-- 期間指定売上
				"company_cd, " +
				"office_cd, " +
				"sal_term_id, " +
				"sales_no, " +
				"sal_open_date,  " + //-- 当日分のために必要
				"sal_kaiin_no, " + // -- ユニーク来院数のために必要
				"sal_head_count,  " + //-- 来店人数
				"sal_sale_proceeds, " + // -- 売上金額
				"sal_consumption_tax " + //-- 消費税額
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND (" +
			"(sal_open_date >= /*startDate*/ AND sal_open_date <= /*endDate*/) " +

			//前年同月の条件
			"/*IF lastYearStartDate != null && lastYearEndDate != null*/" +
				"OR (sal_open_date >= /*lastYearStartDate*/ AND sal_open_date <= /*lastYearEndDate*/) " +
			"/*END*/" +
			") " +
		") sal " +
		"LEFT JOIN ( " +
			"SELECT " +
				"company_cd, " +
				"sal_office_cd, " +
				"sal_term_id, " +
				"sales_no, " +
				"medical_detail_kbn " +
			"FROM " +
				"reservation " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"completed_flag = true " +
			"AND " +
				"kaiin_no IS NOT NULL " +
			"AND " +
				"medical_detail_kbn <> '0' " +
			"AND " +
				"medical_detail_kbn IS NOT NULL " +
		") rsv " +
		"ON " +
			"sal.company_cd = rsv.company_cd " +
		"AND " +
			"sal.office_cd = rsv.sal_office_cd " +
		"AND " +
			"sal.sal_term_id = rsv.sal_term_id " +
		"AND " +
			"sal.sales_no = rsv.sales_no "

	)
	@Arguments( { "companyCd", "startDate", "endDate", "lastYearStartDate", "lastYearEndDate" })
	//public void createSalRsvTemp(Integer companyCd, Timestamp startDate, Timestamp endDate);
	public void createSalRsvTemp(Integer companyCd, Date startDate, Date endDate, Date lastYearStartDate, Date lastYearEndDate);

	/**
	 * 売上予約テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sal_rsv_temp " +
			"ADD CONSTRAINT sal_rsv_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalRsvTempPkey();

	/**
	 * 売上予約テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sal_rsv_temp_1 " +
			"ON sal_rsv_temp " +
			"USING btree " +
			"(sal_open_date) "
	)
	public void createSalRsvTempIndex();

	/**
	 * 売上予約テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS sal_rsv_temp")
	public void deleteSalRsvTemp();



	/**
	 * 売上明細テンポラリ作成
	 * @param companyCd 会社コード
	 */
	@Sql(

	//-- 売上速報用
	//-- 鍼灸保険数カウント用
	//-- フリーパス購入本数カウント用

		"CREATE TEMPORARY TABLE sales_details_temp_999 " +
		"AS " +

		"SELECT " + //-- 期間内の売上および売上プラス分
			"sd.company_cd AS company_cd, " +
			"sd.office_cd AS office_cd, " +
			"sd.sad_term_id AS sad_term_id, " +
			"sd.sales_no AS sales_no, " +
			"sd.sales_details_no AS sales_details_no, " +
			"sd.sad_goods_id, " + //-- 商品ID (フリーパス購入本数用に追加)
			"sd.sad_amount, " + //-- 数量(治療数)
			"gg.sales_grouping_cd, " + //-- 売上分類コード(鍼灸保険数集計用)
			"pco.unit_price, " + //-- 単価
			"sd.sad_sale_proceeds, " + //-- 売上(窓口負担金)
			"sd.sad_amount * (CASE WHEN pco.unit_price IS NULL THEN 0 ELSE pco.unit_price END) AS sad_sale_proceeds_plus, " + //-- 売上推計プラス
			"sr.sal_open_date " +
			",sr.medical_detail_kbn " +
			",sr.sal_head_count " +
			", sr.sal_kaiin_no " +
		"FROM " +
			"sales_details sd " +

		//-- 売上予約テンポラリ内に限定(売上営業日限定)
		"INNER JOIN " +
			"sal_rsv_temp sr " +
		"ON " +
			"sd.company_cd = sr.company_cd " +
		"AND " +
			"sd.office_cd = sr.office_cd " +
		"AND " +
			"sd.sad_term_id = sr.sal_term_id " +
		"AND " +
			"sd.sales_no = sr.sales_no " +

		//-- 商品（商品の現在の商品グループ取得用）
		"LEFT JOIN " +
			"goods gds " +
		"ON " +
			"sd.company_cd = gds.company_cd " +
		"AND " +
			"sd.sad_goods_id = gds.gds_goods_id " +
		"AND " +
			"gds.company_cd = /*companyCd*/ " +

		//-- 売上分類（売上時ではなく現在の商品グループの売上分類）
		"LEFT JOIN " +
			"goods_group gg " +
		"ON " +
			"sd.company_cd = gg.company_cd " +
		"AND " +
			"gds.tenpo_group_no = gg.tenpo_group_no " +
		"AND " +
			"gds.gds_goods_group = gg.goods_group " +
		"AND " +
			"gg.company_cd = /*companyCd*/ " +

		//-- 単価係数
		"LEFT JOIN " +
			"price_coefficient pco " +
		"ON " +
			"sd.company_cd = pco.company_cd " +
		"AND " +
			"gg.sales_grouping_cd = pco.sales_grouping_cd " +
		"AND " +
			"pco.company_cd = /*companyCd*/ " +
		"WHERE sd.company_cd = /*companyCd*/ " +
		"AND ((sd.sad_open_date >= /*startDate*/ AND sd.sad_open_date <= /*endDate*/) " +
		//前年同月の条件
		"/*IF lastYearStartDate != null && lastYearEndDate != null*/" +
		"OR (sd.sad_open_date >= /*lastYearStartDate*/ AND sd.sad_open_date <= /*lastYearEndDate*/)" +
		"/*END*/" +
		") "

	)
	@Arguments( { "companyCd", "startDate", "endDate", "lastYearStartDate", "lastYearEndDate" })
	public void createSalesDetailsTemp(Integer companyCd, Date startDate, Date endDate, Date lastYearStartDate, Date lastYearEndDate);

	/**
	 * 売上明細テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_details_temp_999 " +
			"ADD CONSTRAINT sales_details_temp_999_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createSalesDetailsTempPkey();

	/**
	 * 売上明細テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS sales_details_temp_999")
	public void deleteSalesDetailsTemp();

	/**
	 * 交通事故者集計SQL
	 */
	public static final String TRAFFIC_PATIENT_SUMMARY_SQL =
		" SELECT " +
		"   company_cd " +
		"  ,office_cd " +
		"  ,sal_kaiin_no " +
		"  ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*thisMonthStartDate*/ AND /*currentDate*/ THEN sal_open_date ELSE NULL END), 0) AS this_month_cnt " +
		"  ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS before_last_week_cnt " +
		"  ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS last_week_cnt " +
		"  ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS last_month_cnt " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		"  ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS last_year_month_cnt " +
    	"/*END*/" +

		" FROM ( " +
		" 	SELECT " +
		" 	   company_cd " +
		" 	  ,office_cd " +
		" 	  ,sal_kaiin_no " +
		" 	  ,sal_open_date " +
		" 	  ,SUM(sal_head_count) AS sal_head_count " +
		"      FROM " +
		" 	  sales_details_temp_999 " +
		" 	 WHERE " +
		" 	   NOT medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "' " +
		" 	 AND sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_TRAFFIC_ACCIDENT + "' " +
		" 	 GROUP BY " +
		" 	   company_cd " +
		" 	  ,office_cd " +
		" 	  ,sal_kaiin_no " +
		" 	  ,sal_open_date " +
		" 	 ) sum_head_cnt " +
		" WHERE " +
		"  sal_head_count > 0 " +
		" GROUP BY " +
		"  company_cd " +
		"  ,office_cd " +
		"  ,sal_kaiin_no ";

	/**
	 * 店舗売上来店総括取得
	 * @param 会社コード、売上計上日、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(

		"SELECT " +
			"tenpo.office_cd AS thOfficeCd, " +
			"tenpo.tenpo_group_no AS thTenpoGroupNo, " +
			"tenpo.tenpo_group_name AS thTenpoGroupName, " +
		//	"tenpo.of_s_name AS ofShortName, " +
			"tenpo.tenpo_group_kbn AS thTenpoGroupKbn, " +

			//-- od_cntから取得 --//

			//-- 営業日数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(sal_open_date_this_month, 0) AS thisMonth_OperatingDays, " +
			"COALESCE(sal_open_date_before_last_week, 0) AS beforeLastWeek_OperatingDays, " +
			"COALESCE(sal_open_date_last_week, 0) AS lastWeek_OperatingDays, " +
			"COALESCE(sal_open_date_last_month, 0) AS lastMonth_OperatingDays, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(sal_open_date_last_year_month, 0) AS yearAgoMonth_OperatingDays, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_OperatingDays, " +
    		"/*END*/" +

			//-- targetから取得 --//

			//-- 売上目標（今月、先々週（月～日曜日）、先週（月～日曜日）､前月、前日時点）
			"COALESCE(objectives_proceeds_this_month, 0) AS thisMonth_SalesTarget, " +
			"COALESCE(objectives_proceeds_before_last_week, 0) AS beforeLastWeek_SalesTarget, " +
			"COALESCE(objectives_proceeds_last_week, 0) AS lastWeek_SalesTarget, " +
			"COALESCE(objectives_proceeds_last_month, 0) AS lastMonth_SalesTarget, " +
			"COALESCE(objectives_proceeds_current, 0) AS current_SalesTarget, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(objectives_proceeds_last_year_month, 0) AS yearAgoMonth_SalesTarget, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_SalesTarget, " +
    		"/*END*/" +

			//-- estimateから取得 --//

			//-- 売上速報（今月、先々週（月～日曜日）、先週（月～日曜日）､前月, 前月同日）
			"COALESCE(sale_estimate_proceeds_this_month, 0) AS thisMonth_PromptSalesReport, " +
			"COALESCE(sale_estimate_proceeds_before_last_week, 0) AS beforeLastWeek_PromptSalesReport, " +
			"COALESCE(sale_estimate_proceeds_last_week, 0) AS lastWeek_PromptSalesReport, " +
			"COALESCE(sale_estimate_proceeds_last_month, 0) AS lastMonth_PromptSalesReport, " +
			"COALESCE(sale_estimate_proceeds_last_month_same_day, 0) AS lastMonthSame_PromptSalesReport, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(sale_estimate_proceeds_last_year_month, 0) AS yearAgoMonth_PromptSalesReport, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_PromptSalesReport, " +
    		"/*END*/" +

			//-- 目標差異（今月、先々週（月～日曜日）、先週（月～日曜日）､前月、前日時点）
			"(COALESCE(sale_estimate_proceeds_this_month, 0) - COALESCE(objectives_proceeds_this_month, 0)) AS thisMonth_SalesTargetDiff, " +
			"(COALESCE(sale_estimate_proceeds_before_last_week, 0) - COALESCE(objectives_proceeds_before_last_week, 0)) AS beforeLastWeek_SalesTargetDiff, " +
			"(COALESCE(sale_estimate_proceeds_last_week, 0) - COALESCE(objectives_proceeds_last_week, 0)) AS lastWeek_SalesTargetDiff, " +
			"(COALESCE(sale_estimate_proceeds_last_month, 0) - COALESCE(objectives_proceeds_last_month, 0)) AS lastMonth_SalesTargetDiff, " +
			"(COALESCE(sale_estimate_proceeds_this_month, 0) - COALESCE(objectives_proceeds_current, 0)) AS current_SalesTargetDiff, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(COALESCE(sale_estimate_proceeds_last_year_month, 0) - COALESCE(objectives_proceeds_last_year_month, 0)) AS yearAgoMonth_SalesTargetDiff, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_SalesTargetDiff, " +
    		"/*END*/" +

			//-- 目標達成率（今月、先々週（月～日曜日）、先週（月～日曜日）､前月、前日時点）
			"(CASE WHEN objectives_proceeds_this_month > 0 THEN CAST(COALESCE(sale_estimate_proceeds_this_month, 0) AS real) * 100 / CAST(objectives_proceeds_this_month AS real) ELSE 0 END) AS thisMonth_TargetGrowthRate, " +
			"(CASE WHEN objectives_proceeds_before_last_week > 0 THEN CAST(COALESCE(sale_estimate_proceeds_before_last_week, 0) AS real) * 100 / CAST(objectives_proceeds_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_TargetGrowthRate, " +
			"(CASE WHEN objectives_proceeds_last_week > 0 THEN CAST(COALESCE(sale_estimate_proceeds_last_week, 0) AS real) * 100 / CAST(objectives_proceeds_last_week AS real) ELSE 0 END) AS lastWeek_TargetGrowthRate, " +
			"(CASE WHEN objectives_proceeds_last_month > 0 THEN CAST(COALESCE(sale_estimate_proceeds_last_month, 0) AS real) * 100 / CAST(objectives_proceeds_last_month AS real) ELSE 0 END) AS lastMonth_TargetGrowthRate, " +
			"(CASE WHEN objectives_proceeds_current > 0 THEN CAST(COALESCE(sale_estimate_proceeds_this_month, 0) AS real) * 100 / CAST(objectives_proceeds_current AS real) ELSE 0 END) AS current_TargetGrowthRate, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN objectives_proceeds_last_year_month > 0 THEN CAST(COALESCE(sale_estimate_proceeds_last_year_month, 0) AS real) * 100 / CAST(objectives_proceeds_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_TargetGrowthRate, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_TargetGrowthRate, " +
    		"/*END*/" +

			//残り休日数
            "COALESCE(hd.rest_holiday_cnt, 0) AS thisMonth_RestHolidayCnt, " +

			//-- salから取得

			//-- 当日窓口売上
			"COALESCE(sal_sale_proceeds_today, 0) AS thisMonth_SalesProceedsToday, " +

			//-- 累計窓口売上（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(sal_sale_proceeds_this_month, 0) AS thisMonth_CumulativeSalesProceeds, " +
			"COALESCE(sal_sale_proceeds_before_last_week, 0) AS beforeLastWeek_CumulativeSalesProceeds, " +
			"COALESCE(sal_sale_proceeds_last_week, 0) AS lastWeek_CumulativeSalesProceeds, " +
			"COALESCE(sal_sale_proceeds_last_month, 0) AS lastMonth_CumulativeSalesProceeds, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(sal_sale_proceeds_last_year_month, 0) AS yearAgoMonth_CumulativeSalesProceeds, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_CumulativeSalesProceeds, " +
    		"/*END*/" +

			//-- 平均窓口売上（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"(CASE WHEN sal_open_date_this_month > 0 THEN CAST(COALESCE(sal_sale_proceeds_this_month, 0) AS real) / CAST(sal_open_date_this_month AS real) ELSE 0 END) AS thisMonth_AverageSalesProceeds, " +
			"(CASE WHEN sal_open_date_before_last_week > 0 THEN CAST(COALESCE(sal_sale_proceeds_before_last_week, 0) AS real) / CAST(sal_open_date_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_AverageSalesProceeds, " +
			"(CASE WHEN sal_open_date_last_week > 0 THEN CAST(COALESCE(sal_sale_proceeds_last_week, 0) AS real) / CAST(sal_open_date_last_week AS real) ELSE 0 END) AS lastWeek_AverageSalesProceeds, " +
			"(CASE WHEN sal_open_date_last_month > 0 THEN CAST(COALESCE(sal_sale_proceeds_last_month, 0) AS real) / CAST(sal_open_date_last_month AS real) ELSE 0 END) AS lastMonth_AverageSalesProceeds, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN sal_open_date_last_year_month > 0 THEN CAST(COALESCE(sal_sale_proceeds_last_year_month, 0) AS real) / CAST(sal_open_date_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_AverageSalesProceeds, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_AverageSalesProceeds, " +
    		"/*END*/" +

			//-- patientから取得 --//

			//-- ユニーク総来院数
			"COALESCE(patient_today, 0) AS thisMonth_VisitorsCountToday, " +

			//-- 累計総来院数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(patient_this_month, 0) AS thisMonth_CumulativeVisitorsCount, " +
			"COALESCE(patient_before_last_week, 0) AS beforeLastWeek_CumulativeVisitorsCount, " +
			"COALESCE(patient_last_week, 0) AS lastWeek_CumulativeVisitorsCount, " +
			"COALESCE(patient_last_month, 0) AS lastMonth_CumulativeVisitorsCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(patient_last_year_month, 0) AS yearAgoMonth_CumulativeVisitorsCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_CumulativeVisitorsCount, " +
    		"/*END*/" +

			//-- 平均総来院数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"(CASE WHEN sal_open_date_this_month > 0 THEN CAST(COALESCE(patient_this_month, 0) AS real) / CAST(sal_open_date_this_month AS real) ELSE 0 END) AS thisMonth_AverageVisitorsCount, " +
			"(CASE WHEN sal_open_date_before_last_week > 0 THEN CAST(COALESCE(patient_before_last_week, 0) AS real) / CAST(sal_open_date_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_AverageVisitorsCount, " +
			"(CASE WHEN sal_open_date_last_week > 0 THEN CAST(COALESCE(patient_last_week, 0) AS real) / CAST(sal_open_date_last_week AS real) ELSE 0 END) AS lastWeek_AverageVisitorsCount, " +
			"(CASE WHEN sal_open_date_last_month > 0 THEN CAST(COALESCE(patient_last_month, 0) AS real) / CAST(sal_open_date_last_month AS real) ELSE 0 END) AS lastMonth_AverageVisitorsCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN sal_open_date_last_year_month > 0 THEN CAST(COALESCE(patient_last_year_month, 0) AS real) / CAST(sal_open_date_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_AverageVisitorsCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_AverageVisitorsCount, " +
    		"/*END*/" +

			//-- 当日新患数
			"COALESCE(shinkan_today, 0) AS thisMonth_ShinkanCountToday, " +

			//-- 累計新患数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(shinkan_cnt_this_month, 0) AS thisMonth_CumulativeShinkanCount, " +
			"COALESCE(shinkan_cnt_before_last_week, 0) AS beforeLastWeek_CumulativeShinkanCount, " +
			"COALESCE(shinkan_cnt_last_week, 0) AS lastWeek_CumulativeShinkanCount, " +
			"COALESCE(shinkan_cnt_last_month, 0) AS lastMonth_CumulativeShinkanCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(shinkan_cnt_last_year_month, 0) AS yearAgoMonth_CumulativeShinkanCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_CumulativeShinkanCount, " +
    		"/*END*/" +

			//-- 平均新患数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"(CASE WHEN sal_open_date_this_month > 0 THEN CAST(COALESCE(shinkan_cnt_this_month, 0) AS real) / CAST(sal_open_date_this_month AS real) ELSE 0 END) AS thisMonth_AverageShinkanCount, " +
			"(CASE WHEN sal_open_date_before_last_week > 0 THEN CAST(COALESCE(shinkan_cnt_before_last_week, 0) AS real) / CAST(sal_open_date_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_AverageShinkanCount, " +
			"(CASE WHEN sal_open_date_last_week > 0 THEN CAST(COALESCE(shinkan_cnt_last_week, 0) AS real) / CAST(sal_open_date_last_week AS real) ELSE 0 END) AS lastWeek_AverageShinkanCount, " +
			"(CASE WHEN sal_open_date_last_month > 0 THEN CAST(COALESCE(shinkan_cnt_last_month, 0) AS real) / CAST(sal_open_date_last_month AS real) ELSE 0 END) AS lastMonth_AverageShinkanCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN sal_open_date_last_year_month > 0 THEN CAST(COALESCE(shinkan_cnt_last_year_month, 0) AS real) / CAST(sal_open_date_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_AverageShinkanCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_AverageShinkanCount, " +
    		"/*END*/" +

			//-- 当日再診数
			"COALESCE(saishin_today, 0) AS thisMonth_SaishinCountToday, " +

			//-- 累計再診数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(saishin_cnt_this_month, 0) AS thisMonth_CumulativeSaishinCount, " +
			"COALESCE(saishin_cnt_before_last_week, 0) AS beforeLastWeek_CumulativeSaishinCount, " +
			"COALESCE(saishin_cnt_last_week, 0) AS lastWeek_CumulativeSaishinCount, " +
			"COALESCE(saishin_cnt_last_month, 0) AS lastMonth_CumulativeSaishinCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(saishin_cnt_last_year_month, 0) AS yearAgoMonth_CumulativeSaishinCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_CumulativeSaishinCount, " +
    		"/*END*/" +

			//-- 平均再診数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"(CASE WHEN sal_open_date_this_month > 0 THEN CAST(COALESCE(saishin_cnt_this_month, 0) AS real) / CAST(sal_open_date_this_month AS real) ELSE 0 END) AS thisMonth_AverageSaishinCount, " +
			"(CASE WHEN sal_open_date_before_last_week > 0 THEN CAST(COALESCE(saishin_cnt_before_last_week, 0) AS real) / CAST(sal_open_date_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_AverageSaishinCount, " +
			"(CASE WHEN sal_open_date_last_week > 0 THEN CAST(COALESCE(saishin_cnt_last_week, 0) AS real) / CAST(sal_open_date_last_week AS real) ELSE 0 END) AS lastWeek_AverageSaishinCount, " +
			"(CASE WHEN sal_open_date_last_month > 0 THEN CAST(COALESCE(saishin_cnt_last_month, 0) AS real) / CAST(sal_open_date_last_month AS real) ELSE 0 END) AS lastMonth_AverageSaishinCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN sal_open_date_last_year_month > 0 THEN CAST(COALESCE(saishin_cnt_last_year_month, 0) AS real) / CAST(sal_open_date_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_AverageSaishinCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_AverageSaishinCount, " +
    		"/*END*/" +

			//-- 当日再来数
			"COALESCE(sairai_today, 0) AS thisMonth_SairaiCountToday, " +

			//-- 累計再来数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(sairai_cnt_this_month, 0) AS thisMonth_CumulativeSairaiCount, " +
			"COALESCE(sairai_cnt_before_last_week, 0) AS beforeLastWeek_CumulativeSairaiCount, " +
			"COALESCE(sairai_cnt_last_week, 0) AS lastWeek_CumulativeSairaiCount, " +
			"COALESCE(sairai_cnt_last_month, 0) AS lastMonth_CumulativeSairaiCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(sairai_cnt_last_year_month, 0) AS yearAgoMonth_CumulativeSairaiCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_CumulativeSairaiCount, " +
    		"/*END*/" +

			//-- 平均再来数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"(CASE WHEN sal_open_date_this_month > 0 THEN CAST(COALESCE(sairai_cnt_this_month, 0) AS real) / CAST(sal_open_date_this_month AS real) ELSE 0 END) AS thisMonth_AverageSairaiCount, " +
			"(CASE WHEN sal_open_date_before_last_week > 0 THEN CAST(COALESCE(sairai_cnt_before_last_week, 0) AS real) / CAST(sal_open_date_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_AverageSairaiCount, " +
			"(CASE WHEN sal_open_date_last_week > 0 THEN CAST(COALESCE(sairai_cnt_last_week, 0) AS real) / CAST(sal_open_date_last_week AS real) ELSE 0 END) AS lastWeek_AverageSairaiCount, " +
			"(CASE WHEN sal_open_date_last_month > 0 THEN CAST(COALESCE(sairai_cnt_last_month, 0) AS real) / CAST(sal_open_date_last_month AS real) ELSE 0 END) AS lastMonth_AverageSairaiCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN sal_open_date_last_year_month > 0 THEN CAST(COALESCE(sairai_cnt_last_year_month, 0) AS real) / CAST(sal_open_date_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_AverageSairaiCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_AverageSairaiCount, " +
    		"/*END*/" +

			//-- shinkyuから取得 --//

			//-- 当日鍼灸保険数
			"COALESCE(shinkyu_today, 0) AS thisMonth_ShinkyuCountToday, " +

			//-- 累計鍼灸保険数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(shinkyu_cnt_this_month, 0) AS thisMonth_CumulativeShinkyuCount, " +
			"COALESCE(shinkyu_cnt_before_last_week, 0) AS beforeLastWeek_CumulativeShinkyuCount, " +
			"COALESCE(shinkyu_cnt_last_week, 0) AS lastWeek_CumulativeShinkyuCount, " +
			"COALESCE(shinkyu_cnt_last_month, 0) AS lastMonth_CumulativeShinkyuCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"COALESCE(shinkyu_cnt_last_year_month, 0) AS yearAgoMonth_CumulativeShinkyuCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_CumulativeShinkyuCount, " +
    		"/*END*/" +

			//-- 平均鍼灸保険数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"(CASE WHEN sal_open_date_this_month > 0 THEN CAST(COALESCE(shinkyu_cnt_this_month, 0) AS real) / CAST(sal_open_date_this_month AS real) ELSE 0 END) AS thisMonth_AverageShinkyuCount, " +
			"(CASE WHEN sal_open_date_before_last_week > 0 THEN CAST(COALESCE(shinkyu_cnt_before_last_week, 0) AS real) / CAST(sal_open_date_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_AverageShinkyuCount, " +
			"(CASE WHEN sal_open_date_last_week > 0 THEN CAST(COALESCE(shinkyu_cnt_last_week, 0) AS real) / CAST(sal_open_date_last_week AS real) ELSE 0 END) AS lastWeek_AverageShinkyuCount, " +
			"(CASE WHEN sal_open_date_last_month > 0 THEN CAST(COALESCE(shinkyu_cnt_last_month, 0) AS real) / CAST(sal_open_date_last_month AS real) ELSE 0 END) AS lastMonth_AverageShinkyuCount, " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"(CASE WHEN sal_open_date_last_year_month > 0 THEN CAST(COALESCE(shinkyu_cnt_last_year_month, 0) AS real) / CAST(sal_open_date_last_year_month AS real) ELSE 0 END) AS yearAgoMonth_AverageShinkyuCount, " +
			"-- ELSE " +
    			"0 AS yearAgoMonth_AverageShinkyuCount, " +
    		"/*END*/" +

			//-- 対象フリーパス本数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			"COALESCE(free_pass_sales_amount_this_month, 0) AS thisMonth_FreePassCount, " +
			"COALESCE(free_pass_sales_amount_before_last_week, 0) AS beforeLastWeek_FreePassCount, " +
			"COALESCE(free_pass_sales_amount_last_week, 0) AS lastWeek_FreePassCount, " +
			"COALESCE(free_pass_sales_amount_last_month, 0) AS lastMonth_FreePassCount " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			", COALESCE(free_pass_sales_amount_last_year_month, 0) AS yearAgoMonth_FreePassCount " +
			"-- ELSE " +
    			", 0 AS yearAgoMonth_FreePassCount " +
    		"/*END*/" +

			// --新患２回目戻り率/新患５回目戻り率（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			", (CASE WHEN shinkan_all_cnt_this_month > 0 THEN CAST(shinkan_2_cnt_this_month AS real) * 100 / CAST(shinkan_all_cnt_this_month AS real) ELSE 0 END) AS thisMonth_SecondRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_before_last_week > 0 THEN CAST(shinkan_2_cnt_before_last_week AS real) * 100 / CAST(shinkan_all_cnt_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_SecondRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_last_week > 0 THEN CAST(shinkan_2_cnt_last_week AS real) * 100 / CAST(shinkan_all_cnt_last_week AS real) ELSE 0 END) AS lastWeek_SecondRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_before_month > 0 THEN CAST(shinkan_2_cnt_before_month AS real) * 100 / CAST(shinkan_all_cnt_before_month AS real) ELSE 0 END) AS lastMonth_SecondRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_this_month > 0 THEN CAST(shinkan_5_cnt_this_month AS real) * 100 / CAST(shinkan_all_cnt_this_month AS real) ELSE 0 END) AS thisMonth_FifthRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_before_last_week > 0 THEN CAST(shinkan_5_cnt_before_last_week AS real) * 100 / CAST(shinkan_all_cnt_before_last_week AS real) ELSE 0 END) AS beforeLastWeek_FifthRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_last_week > 0 THEN CAST(shinkan_5_cnt_last_week AS real) * 100 / CAST(shinkan_all_cnt_last_week AS real) ELSE 0 END) AS lastWeek_FifthRecurringRate " +
			", (CASE WHEN shinkan_all_cnt_before_month > 0 THEN CAST(shinkan_5_cnt_before_month AS real) * 100 / CAST(shinkan_all_cnt_before_month AS real) ELSE 0 END) AS lastMonth_FifthRecurringRate " +
			", COALESCE(shinkan_all_cnt_this_month, 0) AS thisMonth_RecurringAllCount " +
			", COALESCE(shinkan_all_cnt_before_last_week, 0) AS beforeLastWeek_RecurringAllCount " +
			", COALESCE(shinkan_all_cnt_last_week, 0) AS lastWeek_RecurringAllCount " +
			", COALESCE(shinkan_all_cnt_before_month, 0) AS lastMonth_RecurringAllCount " +
			", COALESCE(shinkan_2_cnt_this_month, 0) AS thisMonth_SecondRecurringCount " +
			", COALESCE(shinkan_2_cnt_before_last_week, 0) AS beforeLastWeek_SecondRecurringCount " +
			", COALESCE(shinkan_2_cnt_last_week, 0) AS lastWeek_SecondRecurringCount " +
			", COALESCE(shinkan_2_cnt_before_month, 0) AS lastMonth_SecondRecurringCount " +
			", COALESCE(shinkan_5_cnt_this_month, 0) AS thisMonth_FifthRecurringCount " +
			", COALESCE(shinkan_5_cnt_before_last_week, 0) AS beforeLastWeek_FifthRecurringCount " +
			", COALESCE(shinkan_5_cnt_last_week, 0) AS lastWeek_FifthRecurringCount " +
			", COALESCE(shinkan_5_cnt_before_month, 0) AS lastMonth_FifthRecurringCount " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			", (CASE WHEN shinkan_all_cnt_before_year_month > 0 THEN CAST(shinkan_2_cnt_before_year_month AS real) * 100 / CAST(shinkan_all_cnt_before_year_month AS real) ELSE 0 END) AS yearAgoMonth_SecondRecurringRate " +
    			", (CASE WHEN shinkan_all_cnt_before_year_month > 0 THEN CAST(shinkan_5_cnt_before_year_month AS real) * 100 / CAST(shinkan_all_cnt_before_year_month AS real) ELSE 0 END) AS yearAgoMonth_FifthRecurringRate " +
    			", COALESCE(shinkan_all_cnt_before_year_month, 0) AS yearAgoMonth_RecurringAllCount " +
    			", COALESCE(shinkan_2_cnt_before_year_month, 0) AS yearAgoMonth_SecondRecurringCount " +
    			", COALESCE(shinkan_5_cnt_before_year_month, 0) AS yearAgoMonth_FifthRecurringCount " +
			"-- ELSE " +
    			", 0 AS yearAgoMonth_SecondRecurringRate " +
    			", 0  AS yearAgoMonth_FifthRecurringRate " +
    			", 0 AS yearAgoMonth_RecurringAllCount " +
    			", 0 AS yearAgoMonth_SecondRecurringCount " +
    			", 0 AS yearAgoMonth_FifthRecurringCount " +
    		"/*END*/" +

			// --月中来院数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			",COALESCE(month_raiin_this_month_avg, 0) AS thisMonth_AverageVisitCount " +
			",COALESCE(month_raiin_before_last_week_avg, 0) AS beforeLastWeek_AverageVisitCount " +
			",COALESCE(month_raiin_last_week_avg, 0) AS lastWeek_AverageVisitCount " +
			",COALESCE(month_raiin_before_month_avg, 0) AS lastMonth_AverageVisitCount " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			",COALESCE(month_raiin_before_year_month_avg, 0) AS yearAgoMonth_AverageVisitCount " +
			"-- ELSE " +
    			",0 AS yearAgoMonth_AverageVisitCount " +
    		"/*END*/" +

			// --交通事故患者様数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			",COALESCE(traffice_patient_this_month_cnt, 0) AS thisMonth_TrafficPatientCount " +
			",COALESCE(traffice_patient_before_last_week_cnt, 0) AS beforeLastWeek_TrafficPatientCount" +
			",COALESCE(traffice_patient_last_week_cnt, 0) AS lastWeek_TrafficPatientCount " +
			",COALESCE(traffice_patient_last_month_cnt, 0) AS lastMonth_TrafficPatientCount " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			",COALESCE(traffice_patient_last_year_month_cnt, 0) AS yearAgoMonth_TrafficPatientCount " +
			"-- ELSE " +
    			",0 AS yearAgoMonth_TrafficPatientCount " +
    		"/*END*/" +

			// --交通事故月中来院数（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			",COALESCE(traffice_patient_this_month_avg, 0) AS thisMonth_AverageTrafficPatientVisitCount " +
			",COALESCE(traffice_patient_before_last_week_avg, 0) AS beforeLastWeek_AverageTrafficPatientVisitCount " +
			",COALESCE(traffice_patient_last_week_avg, 0) AS lastWeek_AverageTrafficPatientVisitCount " +
			",COALESCE(traffice_patient_last_month_avg, 0) AS lastMonth_AverageTrafficPatientVisitCount " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			",COALESCE(traffice_patient_last_year_month_avg, 0) AS yearAgoMonth_AverageTrafficPatientVisitCount " +
			"-- ELSE " +
    			",0 AS yearAgoMonth_AverageTrafficPatientVisitCount " +
    		"/*END*/" +

			// --お試し新患戻り率（今月、先々週（月～日曜日）、先週（月～日曜日）､前月）
			",(CASE WHEN COALESCE(otameshi.this_month_cnt) > 0 THEN COALESCE(CAST(COALESCE(otameshi_shinkan_tm.os_cnt) AS real) * 100 / CAST(COALESCE(otameshi.this_month_cnt) AS real), 0) ELSE 0 END) AS thisMonth_FirstRecurringRate " +
			",(CASE WHEN COALESCE(otameshi.before_last_week_cnt) > 0 THEN COALESCE(CAST(COALESCE(otameshi_shinkan_blw.os_cnt) AS real) * 100 / CAST(COALESCE(otameshi.before_last_week_cnt) AS real), 0) ELSE 0 END) AS beforeLastWeek_FirstRecurringRate " +
			",(CASE WHEN COALESCE(otameshi.last_week_cnt) > 0 THEN COALESCE(CAST(COALESCE(otameshi_shinkan_lw.os_cnt) AS real) * 100 / CAST(COALESCE(otameshi.last_week_cnt) AS real), 0) ELSE 0 END) AS lastWeek_FirstRecurringRate " +
			",(CASE WHEN COALESCE(otameshi.last_month_cnt) > 0 THEN COALESCE(CAST(COALESCE(otameshi_shinkan_lm.os_cnt) AS real) * 100 / CAST(COALESCE(otameshi.last_month_cnt) AS real), 0) ELSE 0 END) AS lastMonth_FirstRecurringRate " +
			",COALESCE(otameshi.this_month_cnt) AS thisMonth_OtameshiCount " +
			",COALESCE(otameshi.before_last_week_cnt) AS beforeLastWeek_OtameshiCount " +
			",COALESCE(otameshi.last_week_cnt) AS lastWeek_OtameshiCount " +
			",COALESCE(otameshi.last_month_cnt) AS lastMonth_OtameshiCount " +
			",COALESCE(otameshi_shinkan_tm.os_cnt) AS thisMonth_OtameshiFirstRecurringCount " +
			",COALESCE(otameshi_shinkan_blw.os_cnt) AS beforeLastWeek_OtameshiFirstRecurringCount " +
			",COALESCE(otameshi_shinkan_lw.os_cnt) AS lastWeek_OtameshiFirstRecurringCount " +
			",COALESCE(otameshi_shinkan_lm.os_cnt) AS lastMonth_OtameshiFirstRecurringCount " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			",(CASE WHEN COALESCE(otameshi.last_year_month_cnt) > 0 THEN COALESCE(CAST(COALESCE(otameshi_shinkan_lm_last_year.os_cnt) AS real) * 100 / CAST(COALESCE(otameshi.last_year_month_cnt) AS real), 0) ELSE 0 END) AS yearAgoMonth_FirstRecurringRate " +
    			",COALESCE(otameshi.last_year_month_cnt) AS yearAgoMonth_OtameshiCount " +
    			",COALESCE(otameshi_shinkan_lm_last_year.os_cnt) AS yearAgoMonth_OtameshiFirstRecurringCount " +
			"-- ELSE " +
    			",0 AS yearAgoMonth_FirstRecurringRate " +
    			",0 AS yearAgoMonth_OtameshiCount " +
    			",0 AS yearAgoMonth_OtameshiFirstRecurringCount " +
    		"/*END*/" +

		"FROM " +
			"tenpo_temp_999 tenpo " +

		//残り休日数
		"left join " +
            "(select company_cd, office_cd, count(1) as rest_holiday_cnt from holiday " +
            "where " +
            "cancel_flg != true " +
            "and to_char(hol_holiday, 'yyyymm') = to_char(cast(/*currentDate*/ as date), 'yyyymm') " +
            "and hol_holiday >= /*currentDate*/ " +
            "group by company_cd, office_cd) as hd " +
            "on (hd.company_cd = tenpo.company_cd and hd.office_cd = tenpo.office_cd) " +

		//-- 営業日数
		"LEFT JOIN ( " +
		//-- 指定期間内の売上有り日数＞営業日数の場合は、売上有り日数を営業日数とする

//			"SELECT " +
//				"company_cd, " +
//				"office_cd, " +
//				"COUNT(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN 1 ELSE NULL END) sal_open_date_this_month, " +
//				"COUNT(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN 1 ELSE NULL END) sal_open_date_before_last_week, " +
//				"COUNT(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN 1 ELSE NULL END) sal_open_date_last_week, " +
//				"COUNT(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN 1 ELSE NULL END) sal_open_date_last_month " +
//
//			"FROM ( " +
//
//				"SELECT " + //-- 指定期間内の売上あり日数
//					"company_cd, " +
//					"office_cd, " +
//					"sal_open_date " +
//				"FROM " +
//					"sal_rsv_temp " +
//				"GROUP BY " +
//					"company_cd, " +
//					"office_cd, " +
//					"sal_open_date " +
//
//			") open_date_list " +
//			"GROUP BY " +
//				"company_cd, " +
//				"office_cd " +

			//営業日＝期間の日数－休日数
            "select " +
            "tenpo_temp_999.company_cd, tenpo_temp_999.office_cd, " +
            //今月
            "((to_date(/*currentDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') - to_date(/*thisMonthStartDate*/,'" + HmConst.FORMAT_YYYYMMDD + "')) + 1) - coalesce(thisMonth.holiday_cnt, 0) as sal_open_date_this_month, " +
			//先々週
            "((to_date(/*beforeLastWeekEndDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') - to_date(/*beforeLastWeekStartDate*/,'" + HmConst.FORMAT_YYYYMMDD + "')) + 1) - coalesce(beforeLastWeek.holiday_cnt, 0) as sal_open_date_before_last_week, " +
			//先週
            "((to_date(/*lastWeekEndDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') - to_date(/*lastWeekStartDate*/,'" + HmConst.FORMAT_YYYYMMDD + "')) + 1) - coalesce(lastWeek.holiday_cnt, 0) as sal_open_date_last_week, " +
			//前月
            "((to_date(/*lastMonthEndDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') - to_date(/*lastMonthStartDate*/,'" + HmConst.FORMAT_YYYYMMDD + "')) + 1) - coalesce(lastMonth.holiday_cnt, 0) as sal_open_date_last_month " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
                ", ((to_date(/*lastYearMonthEndDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') - to_date(/*lastYearMonthStartDate*/,'" + HmConst.FORMAT_YYYYMMDD + "')) + 1) - coalesce(lastYearMonth.holiday_cnt, 0) as sal_open_date_last_year_month " +
            "/*END*/" +

            "from tenpo_temp_999 " +
            //今月
            "left outer join ( " +
            "	select company_cd, office_cd, count(1) as holiday_cnt from holiday " +
            "	where " +
            "	company_cd = /*companyCd*/ " +
            "	and hol_holiday between /*thisMonthStartDate*/ and /*currentDate*/ " +
            "	and cancel_flg = false " +
            "	group by company_cd, office_cd " +
            ") as thisMonth " +
            "on (thisMonth.company_cd = tenpo_temp_999.company_cd and thisMonth.office_cd = tenpo_temp_999.office_cd) " +
            //先々週
            "left outer join ( " +
            "	select company_cd, office_cd, count(1) as holiday_cnt from holiday " +
            "	where " +
            "	company_cd = /*companyCd*/ " +
            "	and hol_holiday between /*beforeLastWeekStartDate*/ and /*beforeLastWeekEndDate*/ " +
            "	and cancel_flg = false " +
            "	group by company_cd, office_cd " +
            ") as beforeLastWeek " +
            "on (beforeLastWeek.company_cd = tenpo_temp_999.company_cd and beforeLastWeek.office_cd = tenpo_temp_999.office_cd) " +
            //先週
            "left outer join ( " +
            "	select company_cd, office_cd, count(1) as holiday_cnt from holiday " +
            "	where " +
            "	company_cd = /*companyCd*/ " +
            "	and hol_holiday between /*lastWeekStartDate*/ and /*lastWeekEndDate*/ " +
            "	and cancel_flg = false " +
            "	group by company_cd, office_cd " +
            ") as lastWeek " +
            "on (lastWeek.company_cd = tenpo_temp_999.company_cd and lastWeek.office_cd = tenpo_temp_999.office_cd) " +
            //前月
            "left outer join ( " +
            "	select company_cd, office_cd, count(1) as holiday_cnt from holiday " +
            "	where " +
            "	company_cd = /*companyCd*/ " +
            "	and hol_holiday between /*lastMonthStartDate*/ and /*lastMonthEndDate*/ " +
            "	and cancel_flg = false " +
            "	group by company_cd, office_cd " +
            ") as lastMonth " +
            "on (lastMonth.company_cd = tenpo_temp_999.company_cd and lastMonth.office_cd = tenpo_temp_999.office_cd) " +

            //前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
                "left outer join ( " +
                "	select company_cd, office_cd, count(1) as holiday_cnt from holiday " +
                "	where " +
                "	company_cd = /*companyCd*/ " +
                "	and hol_holiday between /*lastYearMonthStartDate*/ and /*lastYearMonthEndDate*/ " +
                "	and cancel_flg = false " +
                "	group by company_cd, office_cd " +
                ") as lastYearMonth " +
                "on (lastYearMonth.company_cd = tenpo_temp_999.company_cd and lastYearMonth.office_cd = tenpo_temp_999.office_cd) " +
            "/*END*/" +

            "where " +
            "tenpo_temp_999.company_cd = /*companyCd*/ " +

		") od_cnt " +
		"ON " +
			"tenpo.company_cd = od_cnt.company_cd " +
		"AND " +
			"tenpo.office_cd = od_cnt.office_cd " +

		//-- 売上目標
		"LEFT JOIN ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"SUM(CASE WHEN objectives_date >= /*thisMonthStartDate*/ AND objectives_date <= /*thisMonthEndDate*/ THEN objectives_proceeds ELSE 0 END) AS objectives_proceeds_this_month, " +
				"SUM(CASE WHEN objectives_date >= /*beforeLastWeekStartDate*/ AND objectives_date <= /*beforeLastWeekEndDate*/ THEN objectives_proceeds ELSE 0 END) AS objectives_proceeds_before_last_week, " +
				"SUM(CASE WHEN objectives_date >= /*lastWeekStartDate*/ AND objectives_date <= /*lastWeekEndDate*/ THEN objectives_proceeds ELSE 0 END) AS objectives_proceeds_last_week, " +
				"SUM(CASE WHEN objectives_date >= /*lastMonthStartDate*/ AND objectives_date <= /*lastMonthEndDate*/ THEN objectives_proceeds ELSE 0 END) AS objectives_proceeds_last_month, " +
				"SUM(CASE WHEN objectives_date >= /*thisMonthStartDate*/ AND objectives_date <= /*currentDate*/ THEN objectives_proceeds ELSE 0 END) AS objectives_proceeds_current " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					", SUM(CASE WHEN objectives_date >= /*lastYearMonthStartDate*/ AND objectives_date <= /*lastYearMonthEndDate*/ THEN objectives_proceeds ELSE 0 END) AS objectives_proceeds_last_year_month " +
				"/*END*/" +
			"FROM " +
				"sales_objectives_daily " +
			"WHERE " +
				"(" +
				"(objectives_date BETWEEN /*lastMonthStartDate*/ AND /*thisMonthEndDate*/) " +

				//前年同月の条件
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					"OR (objectives_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/) " +
				"/*END*/" +
				") " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd " +
		") target " +
		"ON " +
			"tenpo.company_cd = target.company_cd " +
		"AND " +
			"tenpo.office_cd = target.office_cd " +

		//-- 売上速報 (売上推計)
		"LEFT JOIN ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN sad_sale_estimate_proceeds ELSE 0 END) AS sale_estimate_proceeds_this_month, " +
				"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN sad_sale_estimate_proceeds ELSE 0 END) AS sale_estimate_proceeds_before_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN sad_sale_estimate_proceeds ELSE 0 END) AS sale_estimate_proceeds_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN sad_sale_estimate_proceeds ELSE 0 END) AS sale_estimate_proceeds_last_month, " +
				"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthSameDate*/ THEN sad_sale_estimate_proceeds ELSE 0 END) AS sale_estimate_proceeds_last_month_same_day " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					", SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN sad_sale_estimate_proceeds ELSE 0 END) AS sale_estimate_proceeds_last_year_month " +
				"/*END*/" +
			"FROM ( " +

				"SELECT  " + //-- 日別売上推計
					"company_cd, " +
					"office_cd, " +
					"sal_open_date, " +
					"(SUM(sad_sale_proceeds) + SUM(sad_sale_proceeds_plus)) AS sad_sale_estimate_proceeds " +
				"FROM " +
					"sales_details_temp_999 " +

				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"sal_open_date " +

			") est " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd " +
		") estimate " +
		"ON " +
			"tenpo.company_cd = estimate.company_cd " +
		"AND " +
			"tenpo.office_cd = estimate.office_cd " +

		//-- 窓口売上
		"LEFT JOIN ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN sal_sale_proceeds ELSE 0 END) AS sal_sale_proceeds_today, " +
				"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN sal_consumption_tax ELSE 0 END) AS sal_consumption_tax_today, " +
		//		"SUM(sal_sale_proceeds) AS sal_sale_proceeds_sum, " +
		//		"SUM(sal_consumption_tax) AS sal_consumption_tax_sum " +
				"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN sal_sale_proceeds ELSE 0 END) sal_sale_proceeds_this_month, " +
				"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN sal_sale_proceeds ELSE 0 END) sal_sale_proceeds_before_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN sal_sale_proceeds ELSE 0 END) sal_sale_proceeds_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN sal_sale_proceeds ELSE 0 END) sal_sale_proceeds_last_month " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					", SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN sal_sale_proceeds ELSE 0 END) sal_sale_proceeds_last_year_month " +
				"/*END*/" +

			"FROM " +
				"sal_rsv_temp " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd " +

		") sal " +
		"ON " +
			"tenpo.company_cd = sal.company_cd " +
		"AND " +
			"tenpo.office_cd = sal.office_cd " +

		//-- 来院数
		//-- 来院数のカウントは1日に1会員1回とする(複数の診療区分があるときは優先診療区分でカウントする)
		//-- 返品もカウントする(他の集計表の来店数と合わせる)
		//-- ケイズでは売上0もカウントする(他の帳票と異なる)
		"LEFT JOIN ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				//-- ユニーク総来院数
				"(shinkan_today + saishin_today + sairai_today + otameshi_today) AS patient_today, " +

				//-- 累計総来院数
				"(shinkan_cnt_this_month + saishin_cnt_this_month + sairai_cnt_this_month + otameshi_cnt_this_month) AS patient_this_month, " +
				"(shinkan_cnt_before_last_week + saishin_cnt_before_last_week + sairai_cnt_before_last_week + otameshi_cnt_before_last_week) AS patient_before_last_week, " +
				"(shinkan_cnt_last_week + saishin_cnt_last_week + sairai_cnt_last_week + otameshi_cnt_last_week) AS patient_last_week, " +
				"(shinkan_cnt_last_month + saishin_cnt_last_month + sairai_cnt_last_month + otameshi_cnt_last_month) AS patient_last_month, " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    				"(shinkan_cnt_last_year_month + saishin_cnt_last_year_month + sairai_cnt_last_year_month + otameshi_cnt_last_year_month) AS patient_last_year_month, " +
    			"/*END*/" +

				//-- 新患数
				"shinkan_today, " +

				//-- 累計新患数
				"shinkan_cnt_this_month," +
				"shinkan_cnt_before_last_week, " +
				"shinkan_cnt_last_week, " +
				"shinkan_cnt_last_month, " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					"shinkan_cnt_last_year_month, " +
				"/*END*/" +

				//-- 再診数
				"saishin_today, " +

				//-- 累計再診数
				"saishin_cnt_this_month, " +
				"saishin_cnt_before_last_week, " +
				"saishin_cnt_last_week, " +
				"saishin_cnt_last_month, " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					"saishin_cnt_last_year_month, " +
				"/*END*/" +

				//-- 再来数
				"sairai_today, " +

				//-- 累計再来数
				"sairai_cnt_this_month, " +
				"sairai_cnt_before_last_week, " +
				"sairai_cnt_last_week, " +
				"sairai_cnt_last_month, " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					"sairai_cnt_last_year_month, " +
				"/*END*/" +

				//-- お試し数
				"otameshi_today, " +

				//-- 累計お試し数
				"otameshi_cnt_this_month, " +
				"otameshi_cnt_before_last_week, " +
				"otameshi_cnt_last_week, " +
				"otameshi_cnt_last_month " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
					", otameshi_cnt_last_year_month " +
				"/*END*/" +

			"FROM ( " +

				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN shinkan_cnt ELSE 0 END) AS shinkan_today, " +
					"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN saishin_cnt ELSE 0 END) AS saishin_today, " +
					"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN sairai_cnt ELSE 0 END) AS sairai_today, " +
					"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN otameshi_cnt ELSE 0 END) AS otameshi_today, " +

					//-- 累計新患数
					"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN shinkan_cnt ELSE 0 END) shinkan_cnt_this_month, " +
					"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN shinkan_cnt ELSE 0 END) shinkan_cnt_before_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN shinkan_cnt ELSE 0 END) shinkan_cnt_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN shinkan_cnt ELSE 0 END) shinkan_cnt_last_month, " +

    				//前年同月
    				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
						"SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN shinkan_cnt ELSE 0 END) shinkan_cnt_last_year_month, " +
					"/*END*/" +

					//-- 累計再診数
					"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN saishin_cnt ELSE 0 END) saishin_cnt_this_month, " +
					"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN saishin_cnt ELSE 0 END) saishin_cnt_before_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN saishin_cnt ELSE 0 END) saishin_cnt_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN saishin_cnt ELSE 0 END) saishin_cnt_last_month, " +

    				//前年同月
    				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    					"SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN saishin_cnt ELSE 0 END) saishin_cnt_last_year_month, " +
    				"/*END*/" +

					//-- 累計再来数
					"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN sairai_cnt ELSE 0 END) sairai_cnt_this_month, " +
					"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN sairai_cnt ELSE 0 END) sairai_cnt_before_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN sairai_cnt ELSE 0 END) sairai_cnt_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN sairai_cnt ELSE 0 END) sairai_cnt_last_month, " +

    				//前年同月
    				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    					"SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN sairai_cnt ELSE 0 END) sairai_cnt_last_year_month, " +
    				"/*END*/" +

					//-- 累計お試し数
					"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN otameshi_cnt ELSE 0 END) otameshi_cnt_this_month, " +
					"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN otameshi_cnt ELSE 0 END) otameshi_cnt_before_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN otameshi_cnt ELSE 0 END) otameshi_cnt_last_week, " +
					"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN otameshi_cnt ELSE 0 END) otameshi_cnt_last_month " +

    				//前年同月
    				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    					", SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN otameshi_cnt ELSE 0 END) otameshi_cnt_last_year_month " +
    				"/*END*/" +

				"FROM ( " +

					"SELECT " +
						"company_cd, " +
						"office_cd, " +
						"sal_open_date, " +
						"COUNT(CASE WHEN medical_detail_kbn = '1' THEN 1 ELSE NULL END) AS shinkan_cnt, " +
						"COUNT(CASE WHEN medical_detail_kbn = '2' THEN 1 ELSE NULL END) AS saishin_cnt, " +
						"COUNT(CASE WHEN medical_detail_kbn = '3' THEN 1 ELSE NULL END) AS sairai_cnt, " +
						"COUNT(CASE WHEN medical_detail_kbn = '4' THEN 1 ELSE NULL END) AS otameshi_cnt " +
					"FROM ( " +

						"SELECT " + //-- 同一日の異なる診療区分を除外
							"company_cd, " +
							"office_cd, " +
							"sal_open_date, " +
							"sal_kaiin_no, " +
							"COALESCE(MIN(medical_detail_kbn),'0') AS medical_detail_kbn, " +
							//-- 同一日に異なる診療区分があるときは最小値を優先(1:新患 <2:再診 <3:再来)
							"1 AS cnt " +
						"FROM " +
							"sal_rsv_temp " +
						//-- 返品や返品元の予約はNULLとなるので除外
						"WHERE " +
							"medical_detail_kbn IS NOT NULL " +
						//--
						"GROUP BY " +
							"company_cd, " +
							"office_cd, " +
							"sal_open_date, " +
							"sal_kaiin_no " +

					") md_cnt " +
					"GROUP BY " +
						"company_cd, " +
						"office_cd, " +
						"sal_open_date " +

				") cnt_sum " +
				"GROUP BY " +
					"company_cd, " +
					"office_cd " +

			") today_sum " +

		") patient " +
		"ON " +
			"tenpo.company_cd = patient.company_cd " +
		"AND " +
			"tenpo.office_cd = patient.office_cd " +

		//-- 鍼灸保険数
		"LEFT JOIN ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				//-- 鍼灸保険様数
				"SUM(CASE WHEN sal_open_date = /*currentDate*/ THEN shinkyu_cnt ELSE 0 END) AS shinkyu_today, " +
				//-- 累計鍼灸保険数
				"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN shinkyu_cnt ELSE 0 END) shinkyu_cnt_this_month, " +
				"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN shinkyu_cnt ELSE 0 END) shinkyu_cnt_before_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN shinkyu_cnt ELSE 0 END) shinkyu_cnt_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN shinkyu_cnt ELSE 0 END) shinkyu_cnt_last_month " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    				", SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN shinkyu_cnt ELSE 0 END) shinkyu_cnt_last_year_month " +
    			"/*END*/" +

			"FROM ( " +

				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"sal_kaiin_no, " +
					"sal_open_date, " +
					"count(*) AS shinkyu_cnt " + //-- 同一会員、同一日の購入を排除される
				"FROM " +
					"sal_rsv_temp " +
				"WHERE " +
					"(company_cd, office_cd, sal_term_id, sales_no) " +
				"IN ( " +

					"SELECT " +
						"company_cd, " +
						"office_cd, " +
						"sad_term_id AS sal_term_id, " +
						"sales_no " +
					"FROM " +
						"sales_details_temp_999 " +

					"WHERE " +
						"sales_grouping_cd = '0000000061' " + //-- 鍼灸(院内)

				") " +
				//-- 返品や返品元の予約はNULLとなるので除外
				"AND " +
					"medical_detail_kbn IS NOT NULL " +
				//--
				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"sal_kaiin_no, " +
					"sal_open_date " +

			") shinkyu_cnt " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd " +

		") shinkyu " +
		"ON " +
			"tenpo.company_cd = shinkyu.company_cd " +
		"AND " +
			"tenpo.office_cd = shinkyu.office_cd " +

		//-- 対象フリーパス本数
		"LEFT JOIN ( " +

			"SELECT " +
				"company_cd, " +
				"office_cd, " +
				"SUM(CASE WHEN sal_open_date >= /*thisMonthStartDate*/ AND sal_open_date <= /*currentDate*/ THEN free_pass_sales_amount ELSE 0 END) AS free_pass_sales_amount_this_month, " +
				"SUM(CASE WHEN sal_open_date >= /*beforeLastWeekStartDate*/ AND sal_open_date <= /*beforeLastWeekEndDate*/ THEN free_pass_sales_amount ELSE 0 END) AS free_pass_sales_amount_before_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastWeekStartDate*/ AND sal_open_date <= /*lastWeekEndDate*/ THEN free_pass_sales_amount ELSE 0 END) AS free_pass_sales_amount_last_week, " +
				"SUM(CASE WHEN sal_open_date >= /*lastMonthStartDate*/ AND sal_open_date <= /*lastMonthEndDate*/ THEN free_pass_sales_amount ELSE 0 END) AS free_pass_sales_amount_last_month " +

				//前年同月
				"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    				", SUM(CASE WHEN sal_open_date >= /*lastYearMonthStartDate*/ AND sal_open_date <= /*lastYearMonthEndDate*/ THEN free_pass_sales_amount ELSE 0 END) AS free_pass_sales_amount_last_year_month " +
    			"/*END*/" +

			"FROM ( " +

				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"sal_open_date, " +
					"SUM(sad_amount) AS free_pass_sales_amount " +

				"FROM ( " +

					"SELECT  " + //-- 期間内のフリーパス売上
						"company_cd, " +
						"office_cd, " +
						"sal_open_date, " +
						"sad_amount " +
					"FROM " +
						"sales_details_temp_999 " +
					"WHERE " +
						"sad_goods_id " + //-- フリーパス購入の商品ID
					"IN ( " +
						"SELECT " +
							"gds_goods_id " +
						"FROM " +
							"goods " +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
						"AND " +
//							"gds_goods_name LIKE '%フリーパス%購入%' " +
							"gds_goods_name LIKE (SELECT param_value FROM param_mast WHERE param_cd = 'hmma021J0.FreePassCount.gdsName') " +
						"ORDER BY " +
							"gds_goods_group, gds_goods_id " +
					") " +

				") by_date " +
				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"sal_open_date " +

			") sum_by_date " +
			"GROUP BY " +
				"company_cd, " +
				"office_cd " +

		") fp_sum " +
		"ON " +
			"tenpo.company_cd = fp_sum.company_cd " +
		"AND " +
			"tenpo.office_cd = fp_sum.office_cd " +
		//--
		//-- 新患２回目戻り率/新患５回目戻り率
		"LEFT JOIN (" +
		"    SELECT " +
		"      sta.company_cd " +
		"     ,sta.office_cd " +
		"     ,COALESCE(sta.cnt, 0) AS shinkan_all_cnt_this_month " +
		"     ,COALESCE(stm2.cnt, 0) AS shinkan_2_cnt_this_month " +
		"     ,COALESCE(stm5.cnt, 0) AS shinkan_5_cnt_this_month " +
		"     ,COALESCE(sbla.cnt, 0) AS shinkan_all_cnt_before_last_week " +
		"     ,COALESCE(sblw2.cnt, 0) AS shinkan_2_cnt_before_last_week " +
		"     ,COALESCE(sblw5.cnt, 0) AS shinkan_5_cnt_before_last_week " +
		"     ,COALESCE(sla.cnt, 0) AS shinkan_all_cnt_last_week " +
		"     ,COALESCE(slw2.cnt, 0) AS shinkan_2_cnt_last_week " +
		"     ,COALESCE(slw5.cnt, 0) AS shinkan_5_cnt_last_week " +
		"     ,COALESCE(sba.cnt, 0) AS shinkan_all_cnt_before_month " +
		"     ,COALESCE(sbm2.cnt, 0) AS shinkan_2_cnt_before_month " +
		"     ,COALESCE(sbm5.cnt, 0) AS shinkan_5_cnt_before_month " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		"     ,COALESCE(sba_last_year.cnt, 0) AS shinkan_all_cnt_before_year_month " +
    		"     ,COALESCE(sbm2_last_year.cnt, 0) AS shinkan_2_cnt_before_year_month " +
    		"     ,COALESCE(sbm5_last_year.cnt, 0) AS shinkan_5_cnt_before_year_month " +
    	"/*END*/" +

		"    FROM " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         this_month_cnt >= 1 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sta " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         this_month_cnt >= 2 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) stm2 " +
		"    ON " +
		"     sta.company_cd = stm2.company_cd " +
		"    AND sta.office_cd = stm2.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         this_month_cnt >= 5 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) stm5 " +
		"    ON " +
		"     sta.company_cd = stm5.company_cd " +
		"    AND sta.office_cd = stm5.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         before_last_week_cnt >= 1 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sbla " +
		"     ON " +
		"     sta.company_cd = sbla.company_cd " +
		"    AND sta.office_cd = sbla.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         before_last_week_cnt >= 2 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sblw2 " +
		"    ON " +
		"     sta.company_cd = sblw2.company_cd " +
		"    AND sta.office_cd = sblw2.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         before_last_week_cnt >= 5 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sblw5 " +
		"    ON " +
		"     sta.company_cd = sblw5.company_cd " +
		"    AND sta.office_cd = sblw5.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         last_week_cnt >= 1 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sla " +
		"     ON " +
		"     sta.company_cd = sla.company_cd " +
		"    AND sta.office_cd = sla.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         last_week_cnt >= 2 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) slw2 " +
		"    ON " +
		"     sta.company_cd = slw2.company_cd " +
		"    AND sta.office_cd = slw2.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         last_week_cnt >= 5 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) slw5 " +
		"    ON " +
		"     sta.company_cd = slw5.company_cd " +
		"    AND sta.office_cd = slw5.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         before_month_cnt >= 1 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sba " +
		"     ON " +
		"     sta.company_cd = sba.company_cd " +
		"    AND sta.office_cd = sba.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         before_month_cnt >= 2 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sbm2 " +
		"    ON " +
		"     sta.company_cd = sbm2.company_cd " +
		"    AND sta.office_cd = sbm2.office_cd " +
		"    LEFT OUTER JOIN  " +
		"    ( " +
		"       SELECT " +
		"         company_cd " +
		"        ,office_cd " +
		"        ,COUNT(kaiin_no) AS cnt " +
		"       FROM " +
		"        calculation_shinkan " +
		"       WHERE  " +
		"         before_month_cnt >= 5 " +
		"       GROUP BY  " +
		"         company_cd " +
		"        ,office_cd " +
		"     ) sbm5 " +
		"    ON " +
		"     sta.company_cd = sbm5.company_cd " +
		"    AND sta.office_cd = sbm5.office_cd " +


		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		"    LEFT OUTER JOIN  " +
    		"    ( " +
    		"       SELECT " +
    		"         company_cd " +
    		"        ,office_cd " +
    		"        ,COUNT(kaiin_no) AS cnt " +
    		"       FROM " +
    		"        calculation_shinkan " +
    		"       WHERE  " +
    		"         before_year_month_cnt >= 1 " +
    		"       GROUP BY  " +
    		"         company_cd " +
    		"        ,office_cd " +
    		"     ) sba_last_year " +
    		"     ON " +
    		"     sta.company_cd = sba_last_year.company_cd " +
    		"    AND sta.office_cd = sba_last_year.office_cd " +
    		"    LEFT OUTER JOIN  " +
    		"    ( " +
    		"       SELECT " +
    		"         company_cd " +
    		"        ,office_cd " +
    		"        ,COUNT(kaiin_no) AS cnt " +
    		"       FROM " +
    		"        calculation_shinkan " +
    		"       WHERE  " +
    		"         before_year_month_cnt >= 2 " +
    		"       GROUP BY  " +
    		"         company_cd " +
    		"        ,office_cd " +
    		"     ) sbm2_last_year " +
    		"    ON " +
    		"     sta.company_cd = sbm2_last_year.company_cd " +
    		"    AND sta.office_cd = sbm2_last_year.office_cd " +
    		"    LEFT OUTER JOIN  " +
    		"    ( " +
    		"       SELECT " +
    		"         company_cd " +
    		"        ,office_cd " +
    		"        ,COUNT(kaiin_no) AS cnt " +
    		"       FROM " +
    		"        calculation_shinkan " +
    		"       WHERE  " +
    		"         before_year_month_cnt >= 5 " +
    		"       GROUP BY  " +
    		"         company_cd " +
    		"        ,office_cd " +
    		"     ) sbm5_last_year " +
    		"    ON " +
    		"     sta.company_cd = sbm5_last_year.company_cd " +
    		"    AND sta.office_cd = sbm5_last_year.office_cd " +
		"/*END*/" +

		") shinkan_sum " +
		"ON  " +
		"tenpo.company_cd = shinkan_sum.company_cd " +
		"AND " +
		"tenpo.office_cd = shinkan_sum.office_cd " +
		//--
		//--月中来院数
		"LEFT JOIN (" +
		"	SELECT " +
		"	   company_cd " +
		"	  ,office_cd " +
		"	  ,AVG(CASE WHEN this_month_cnt > 0 THEN this_month_cnt ELSE NULL END) AS month_raiin_this_month_avg " +
		"	  ,AVG(CASE WHEN before_last_week_cnt > 0 THEN before_last_week_cnt ELSE NULL END) AS month_raiin_before_last_week_avg " +
		"	  ,AVG(CASE WHEN last_week_cnt > 0 THEN last_week_cnt ELSE NULL END) AS month_raiin_last_week_avg " +
		"	  ,AVG(CASE WHEN before_month_cnt > 0 THEN before_month_cnt ELSE NULL END) AS month_raiin_before_month_avg " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		"	  ,AVG(CASE WHEN before_year_month_cnt > 0 THEN before_year_month_cnt ELSE NULL END) AS month_raiin_before_year_month_avg " +
    	"/*END*/" +

		"	FROM " +
		"	( " +
		"		SELECT " +
		"		  company_cd " +
		"		 ,office_cd " +
		"		 ,sal_kaiin_no " +
		"		 ,COUNT(CASE WHEN sal_open_date BETWEEN /*thisMonthStartDate*/ AND /*currentDate*/ THEN sal_open_date ELSE NULL END) AS this_month_cnt " +
		"		 ,COUNT(CASE WHEN sal_open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/ THEN sal_open_date ELSE NULL END) AS before_last_week_cnt " +
		"		 ,COUNT(CASE WHEN sal_open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/ THEN sal_open_date ELSE NULL END) AS last_week_cnt " +
		"		 ,COUNT(CASE WHEN sal_open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/ THEN sal_open_date ELSE NULL END) AS before_month_cnt " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
			"		 ,COUNT(CASE WHEN sal_open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/ THEN sal_open_date ELSE NULL END) AS before_year_month_cnt " +
		"/*END*/" +

		"		FROM ( " +
		"			SELECT " +
		"			   company_cd " +
		"			  ,office_cd " +
		"			  ,sal_kaiin_no " +
		"			  ,sal_open_date " +
		"			  ,SUM(sal_head_count) AS sal_head_count " +
		"		     FROM " +
		"			  sal_rsv_temp " +
		"			 WHERE " +
		"			   NOT medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "' " +
		"			 GROUP BY " +
		"			   company_cd " +
		"			  ,office_cd " +
		"			  ,sal_kaiin_no " +
		"			  ,sal_open_date " +
		"			 ) calc_head_count " +
		"		WHERE " +
		"		 sal_head_count > 0 " +
		"		GROUP BY " +
		"		 company_cd " +
		"		 ,office_cd " +
		"		 ,sal_kaiin_no " +
		"	) summry_cnt " +
		"	GROUP BY " +
		"	 company_cd " +
		"	  ,office_cd "+
		") month_raiin_avg " +
		"ON  " +
		"tenpo.company_cd = month_raiin_avg.company_cd " +
		"AND " +
		"tenpo.office_cd = month_raiin_avg.office_cd " +
		//--
		//--交通事故患者様数
		"LEFT JOIN (" +
		" 	SELECT " +
		" 	   company_cd " +
		" 	  ,office_cd " +
		" 	  ,COALESCE(SUM(CASE WHEN this_month_cnt > 0 THEN 1 ELSE NULL END), 0) AS traffice_patient_this_month_cnt " +
		" 	  ,COALESCE(SUM(CASE WHEN before_last_week_cnt > 0 THEN 1 ELSE NULL END), 0) AS traffice_patient_before_last_week_cnt " +
		" 	  ,COALESCE(SUM(CASE WHEN last_week_cnt > 0 THEN 1 ELSE NULL END), 0) AS traffice_patient_last_week_cnt " +
		" 	  ,COALESCE(SUM(CASE WHEN last_month_cnt > 0 THEN 1 ELSE NULL END), 0) AS traffice_patient_last_month_cnt " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		" 	  ,COALESCE(SUM(CASE WHEN last_year_month_cnt > 0 THEN 1 ELSE NULL END), 0) AS traffice_patient_last_year_month_cnt " +
    	"/*END*/" +

		" 	FROM " +
		" 	( " +
		TRAFFIC_PATIENT_SUMMARY_SQL +
		" 	) traffice_patient_summary_cnt " +
		" 	GROUP BY " +
		" 	  company_cd " +
		" 	 ,office_cd " +
		") traffice_patient_cnt " +
		"ON  " +
		"tenpo.company_cd = traffice_patient_cnt.company_cd " +
		"AND " +
		"tenpo.office_cd = traffice_patient_cnt.office_cd " +
		//--
		//--交通事故月中来院数
		"LEFT JOIN (" +
		" 	SELECT " +
		" 	   company_cd " +
		" 	  ,office_cd " +
		" 	  ,COALESCE(AVG(CASE WHEN this_month_cnt > 0 THEN this_month_cnt ELSE NULL END), 0) AS traffice_patient_this_month_avg " +
		" 	  ,COALESCE(AVG(CASE WHEN before_last_week_cnt > 0 THEN before_last_week_cnt ELSE NULL END), 0) AS traffice_patient_before_last_week_avg " +
		" 	  ,COALESCE(AVG(CASE WHEN last_week_cnt > 0 THEN last_week_cnt ELSE NULL END), 0) AS traffice_patient_last_week_avg " +
		" 	  ,COALESCE(AVG(CASE WHEN last_month_cnt > 0 THEN last_month_cnt ELSE NULL END), 0) AS traffice_patient_last_month_avg " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
			" 	  ,COALESCE(AVG(CASE WHEN last_year_month_cnt > 0 THEN last_year_month_cnt ELSE NULL END), 0) AS traffice_patient_last_year_month_avg " +
		"/*END*/" +

		" 	FROM " +
		" 	( " +
		TRAFFIC_PATIENT_SUMMARY_SQL +
		" 	) traffice_patient_summary_avg " +
		" 	GROUP BY " +
		" 	  company_cd " +
		" 	 ,office_cd " +
		") traffice_patient_avg " +
		"ON  " +
		"tenpo.company_cd = traffice_patient_avg.company_cd " +
		"AND " +
		"tenpo.office_cd = traffice_patient_avg.office_cd " +
		//--
		//--お試し新患戻り率
		"LEFT JOIN (" +
		OTAMESHI_COUNT_SQL +
		") otameshi " +
		"ON  " +
		"tenpo.company_cd = otameshi.company_cd " +
		"AND " +
		"tenpo.office_cd = otameshi.office_cd " +
		"LEFT JOIN (" +
		OTAMESHI_SHINKAN_THIS_MONTH_SQL +
		") otameshi_shinkan_tm " +
		"ON  " +
		"tenpo.company_cd = otameshi_shinkan_tm.company_cd " +
		"AND " +
		"tenpo.office_cd = otameshi_shinkan_tm.office_cd " +
		"LEFT JOIN (" +
		OTAMESHI_SHINKAN_BEFORE_LAST_WEEK_SQL +
		") otameshi_shinkan_blw " +
		"ON  " +
		"tenpo.company_cd = otameshi_shinkan_blw.company_cd " +
		"AND " +
		"tenpo.office_cd = otameshi_shinkan_blw.office_cd " +
		"LEFT JOIN (" +
		OTAMESHI_SHINKAN_LAST_WEEK_SQL +
		") otameshi_shinkan_lw " +
		"ON  " +
		"tenpo.company_cd = otameshi_shinkan_lw.company_cd " +
		"AND " +
		"tenpo.office_cd = otameshi_shinkan_lw.office_cd " +
		"LEFT JOIN (" +
		OTAMESHI_SHINKAN_LAST_MONTH_SQL +
		") otameshi_shinkan_lm " +
		"ON  " +
		"tenpo.company_cd = otameshi_shinkan_lm.company_cd " +
		"AND " +
		"tenpo.office_cd = otameshi_shinkan_lm.office_cd " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		"LEFT JOIN (" +
    		OTAMESHI_SHINKAN_LAST_YEAR_MONTH_SQL +
    		") otameshi_shinkan_lm_last_year " +
    		"ON  " +
    		"tenpo.company_cd = otameshi_shinkan_lm_last_year.company_cd " +
    		"AND " +
    		"tenpo.office_cd = otameshi_shinkan_lm_last_year.office_cd " +
    	"/*END*/" +

		//--
		"ORDER BY tenpo.of_sort_no ASC, tenpo.office_cd ASC "

	)
	@Arguments( { "companyCd", "currentDate", "thisMonthStartDate", "thisMonthEndDate", "beforeLastWeekStartDate", "beforeLastWeekEndDate", "lastWeekStartDate", "lastWeekEndDate", "lastMonthStartDate", "lastMonthEndDate", "lastMonthSameDate", "lastYearMonthStartDate", "lastYearMonthEndDate"})
//	public List<TenpoSummaryDto> selectTenpoSummary(Integer companyCd, Timestamp currentDate, Timestamp thisMonthStartDate, Timestamp thisMonthEndDate, Timestamp beforeLastWeekStartDate, Timestamp beforeLastWeekEndDate, Timestamp lastWeekStartDate, Timestamp lastWeekEndDate, Timestamp lastMonthStartDate, Timestamp lastMonthEndDate);
	public List<TenpoSummaryDto> selectTenpoSummary(Integer companyCd, Date currentDate, Date thisMonthStartDate, Date thisMonthEndDate, Date beforeLastWeekStartDate, Date beforeLastWeekEndDate, Date lastWeekStartDate, Date lastWeekEndDate, Date lastMonthStartDate, Date lastMonthEndDate, Date lastMonthSameDate, Date lastYearMonthStartDate, Date lastYearMonthEndDate);

	@Sql(" CREATE TEMPORARY TABLE shinkan_reserve AS ( " +
			" 	SELECT   " +
			" 	  rv.company_cd    " +
			" 	 ,rv.office_cd   " +
			" 	 ,rv.kaiin_no   " +
			" 	 ,s.sal_open_date AS open_date " +
			" 	 ,rv.medical_detail_kbn " +
			" 	FROM   " +
			" 	 reservation rv   " +
			" 	INNER JOIN sales s ON   " +
			" 	 rv.company_cd = s.company_cd   " +
			" 	AND rv.sal_office_cd = s.office_cd   " +
			" 	AND rv.sal_term_id = s.sal_term_id   " +
			" 	AND rv.sales_no = s.sales_no   " +
			" 	WHERE   " +
			" 	 rv.completed_flag = true   " +
			" 	AND rv.kaiin_no IS NOT NULL   " +
			" 	AND rv.medical_status IS NOT NULL   " +
			" 	AND rv.company_cd = /*companyCd*/ " +
			" 	AND NOT rv.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_NONE + "' " +
			" 	AND rv.medical_detail_kbn IS NOT NULL  " +
			" ) ")
	@Arguments( { "companyCd" })
	public void createShinkanReserveTemp(Integer companyCd);

	@Sql("DROP TABLE IF EXISTS shinkan_reserve")
	public void deleteShinkanReserveTemp();

	/**
	 * 新患抽出テンポラリテーブル生成
	 * @param companyCd
	 * @param thisMonthStartDate
	 * @param thisMonthEndDate
	 * @param beforeLastWeekStartDate
	 * @param beforeLastWeekEndDate
	 * @param lastWeekStartDate
	 * @param lastWeekEndDate
	 * @param lastMonthStartDate
	 * @param lastMonthEndDate
	 */
	@Sql(
			" CREATE TEMPORARY TABLE calculation_shinkan AS ( " +
			" SELECT " +
			"     company_cd " +
			"   , office_cd " +
			"   , kaiin_no " +
			"   , COUNT(  " +
			"     CASE  " +
			"       WHEN open_date BETWEEN /*thisMonthStartDate*/ AND /*thisMonthEndDate*/ " +
			"       AND first_kbn_summary.medical_detail_kbn_this_month = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "'  " +
			"       THEN medical_detail_kbn_this_month  " +
			"       ELSE NULL  " +
			"       END " +
			"   ) AS this_month_cnt  " +
			"   , COUNT(  " +
			"     CASE  " +
			"       WHEN open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/ " +
			"       AND first_kbn_summary.medical_detail_kbn_before_last_week = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "'  " +
			"       THEN medical_detail_kbn_before_last_week  " +
			"       ELSE NULL  " +
			"       END " +
			"   ) AS before_last_week_cnt  " +
			"   , COUNT(  " +
			"     CASE  " +
			"       WHEN open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/ " +
			"       AND first_kbn_summary.medical_detail_kbn_last_week = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "'  " +
			"       THEN medical_detail_kbn_last_week  " +
			"       ELSE NULL  " +
			"       END " +
			"   ) AS last_week_cnt  " +
			"   , COUNT(  " +
			"     CASE  " +
			"       WHEN open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/ " +
			"       AND first_kbn_summary.medical_detail_kbn_last_month = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "'  " +
			"       THEN medical_detail_kbn_last_month  " +
			"       ELSE NULL  " +
			"       END " +
			"   ) AS before_month_cnt  " +

			//前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"   , COUNT(  " +
    			"     CASE  " +
    			"       WHEN open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/ " +
    			"       AND first_kbn_summary.medical_detail_kbn_last_year_month = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "'  " +
    			"       THEN medical_detail_kbn_last_year_month  " +
    			"       ELSE NULL  " +
    			"       END " +
    			"   ) AS before_year_month_cnt  " +
    		"/*END*/" +

			" FROM " +
			"   (  " +
			"     SELECT " +
			"       rsv.company_cd " +
			"       , rsv.office_cd " +
			"       , rsv.kaiin_no " +
			"       , rsv.open_date " +
			"       , min_kbn_this_month.medical_detail_kbn AS medical_detail_kbn_this_month  " +
			"       , min_kbn_before_last_week.medical_detail_kbn AS medical_detail_kbn_before_last_week  " +
			"       , min_kbn_last_week.medical_detail_kbn AS medical_detail_kbn_last_week  " +
			"       , min_kbn_last_month.medical_detail_kbn AS medical_detail_kbn_last_month  " +

			//前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    			"       , min_kbn_last_year_month.medical_detail_kbn AS medical_detail_kbn_last_year_month  " +
			"/*END*/" +

			"     FROM " +

			"       completed_reservation_temp rsv  " +

			"       LEFT OUTER JOIN   " +
			"       sarai_this_month_temp min_kbn_this_month  " +
			"         ON rsv.company_cd = min_kbn_this_month.company_cd  " +
			"         AND rsv.office_cd = min_kbn_this_month.office_cd  " +
			"         AND rsv.kaiin_no = min_kbn_this_month.kaiin_no " +


			"       LEFT OUTER JOIN   " +
			"       sarai_before_last_week_temp min_kbn_before_last_week  " +
			"         ON rsv.company_cd = min_kbn_before_last_week.company_cd  " +
			"         AND rsv.office_cd = min_kbn_before_last_week.office_cd  " +
			"         AND rsv.kaiin_no = min_kbn_before_last_week.kaiin_no " +

			"       LEFT OUTER JOIN   " +
			"       sarai_last_week_temp min_kbn_last_week  " +
			"         ON rsv.company_cd = min_kbn_last_week.company_cd  " +
			"         AND rsv.office_cd = min_kbn_last_week.office_cd  " +
			"         AND rsv.kaiin_no = min_kbn_last_week.kaiin_no " +

			"       LEFT OUTER JOIN   " +
			"       sarai_last_month_temp min_kbn_last_month  " +
			"         ON rsv.company_cd = min_kbn_last_month.company_cd  " +
			"         AND rsv.office_cd = min_kbn_last_month.office_cd  " +
			"         AND rsv.kaiin_no = min_kbn_last_month.kaiin_no " +

			//前年同月
			"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
			"       LEFT OUTER JOIN   " +
			"       sarai_last_year_month_temp min_kbn_last_year_month " +
			"         ON rsv.company_cd = min_kbn_last_year_month.company_cd  " +
			"         AND rsv.office_cd = min_kbn_last_year_month.office_cd  " +
			"         AND rsv.kaiin_no = min_kbn_last_year_month.kaiin_no " +
			"/*END*/" +

			"   ) first_kbn_summary  " +
			" GROUP BY " +
			"   company_cd " +
			"   , office_cd " +
			"   , kaiin_no " +
			" )")
	@Arguments( { "companyCd", "thisMonthStartDate", "thisMonthEndDate", "beforeLastWeekStartDate", "beforeLastWeekEndDate", "lastWeekStartDate", "lastWeekEndDate", "lastMonthStartDate", "lastMonthEndDate", "lastYearMonthStartDate", "lastYearMonthEndDate"  })
	public void createShinkanTemp(Integer companyCd
			,Date thisMonthStartDate, Date thisMonthEndDate, Date beforeLastWeekStartDate, Date beforeLastWeekEndDate
			,Date lastWeekStartDate, Date lastWeekEndDate, Date lastMonthStartDate, Date lastMonthEndDate, Date lastYearMonthStartDate, Date lastYearMonthEndDate);

	/**
	 * 会計済み予約抽出テンポラリテーブル生成
	 * @param companyCd
	 */
	@Sql(
			"CREATE TEMPORARY TABLE completed_reservation_temp AS " +
			"  SELECT DISTINCT  " +
			"    rv.company_cd    " +
			"    ,rv.office_cd   " +
			"    ,rv.kaiin_no   " +
			"    ,s.sal_open_date AS open_date " +
			"   FROM   " +
			"    reservation rv   " +
			"   INNER JOIN sales s ON   " +
			"    rv.company_cd = s.company_cd   " +
			"   AND rv.sal_office_cd = s.office_cd   " +
			"   AND rv.sal_term_id = s.sal_term_id   " +
			"   AND rv.sales_no = s.sales_no   " +
			"   WHERE   " +
			"    rv.completed_flag = true   " +
			"   AND rv.kaiin_no IS NOT NULL   " +
			"   AND rv.medical_status IS NOT NULL   " +
			"   AND rv.company_cd = /*companyCd*/ " +
			"   AND NOT rv.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_NONE + "' " +
			"   AND rv.medical_detail_kbn IS NOT NULL  "
	)
	@Arguments( { "companyCd" })
	public void createCompletedReservationTemp(Integer companyCd);

	/**
	 * 会計済み予約抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS completed_reservation_temp")
	public void deleteCompletedReservationTemp();

	/**
	 * 今月再来抽出テンポラリテーブル生成
	 * @param thisMonthStartDate
	 * @param thisMonthEndDate
	 */
	@Sql(
			"CREATE TEMPORARY TABLE sarai_this_month_temp AS "	 +
			"         SELECT " +
			"           a.company_cd " +
			"           ,a.office_cd " +
			"           ,a.kaiin_no " +
			"           ,a.open_date " +
			"           ,b.medical_detail_kbn " +
			"         FROM (" +
			"             SELECT " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , MIN(open_date) AS open_date " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*thisMonthStartDate*/ AND /*thisMonthEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"         ) a " +
			"         INNER JOIN ( " +
			"             SELECT " +
			"                 company_cd " +
			"               , office_cd " +
			"               , kaiin_no " +
			"               , open_date " +
			"               , MIN(medical_detail_kbn) AS medical_detail_kbn " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*thisMonthStartDate*/ AND /*thisMonthEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , open_date "+
			"          ) b  ON " +
			"            a.company_cd = b.company_cd " +
			"          AND a.office_cd = b.office_cd " +
			"          AND a.kaiin_no = b.kaiin_no " +
			"          AND a.open_date = b.open_date "
	)
	@Arguments( { "thisMonthStartDate", "thisMonthEndDate" })
	public void createSaraiThisMonthTemp( Date thisMonthStartDate, Date thisMonthEndDate );

	/**
	 * 今月再来抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS sarai_this_month_temp")
	public void deleteSaraiThisMonthTemp();

	/**
	 * 再来客先々週抽出テンポラリテーブル生成
	 * @param beforeLastWeekStartDate
	 * @param beforeLastWeekEndDate
	 */
	@Sql(
			"CREATE TEMPORARY TABLE sarai_before_last_week_temp AS " +
			"         SELECT " +
			"           a.company_cd " +
			"           ,a.office_cd " +
			"           ,a.kaiin_no " +
			"           ,a.open_date " +
			"           ,b.medical_detail_kbn " +
			"         FROM (" +
			"             SELECT " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , MIN(open_date) AS open_date " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"         ) a " +
			"         INNER JOIN ( " +
			"             SELECT " +
			"                 company_cd " +
			"               , office_cd " +
			"               , kaiin_no " +
			"               , open_date " +
			"               , MIN(medical_detail_kbn) AS medical_detail_kbn " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , open_date "+
			"          ) b  ON " +
			"            a.company_cd = b.company_cd " +
			"          AND a.office_cd = b.office_cd " +
			"          AND a.kaiin_no = b.kaiin_no " +
			"          AND a.open_date = b.open_date "
	)
	@Arguments( { "beforeLastWeekStartDate", "beforeLastWeekEndDate" })
	public void createSaraiBeforeLastWeekTemp(Date beforeLastWeekStartDate, Date beforeLastWeekEndDate);

	/**
	 * 再来客先々週抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS sarai_before_last_week_temp")
	public void deleteSaraiBeforeLastWeekTemp();

	/**
	 * 再来客先週抽出テンポラリテーブル生成
	 * @param lastWeekStartDate
	 * @param lastWeekEndDate
	 */
	@Sql(
			"CREATE TEMPORARY TABLE sarai_last_week_temp AS "	 +
			"         SELECT " +
			"           a.company_cd " +
			"           ,a.office_cd " +
			"           ,a.kaiin_no " +
			"           ,a.open_date " +
			"           ,b.medical_detail_kbn " +
			"         FROM (" +
			"             SELECT " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , MIN(open_date) AS open_date " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"         ) a " +
			"         INNER JOIN ( " +
			"             SELECT " +
			"                 company_cd " +
			"               , office_cd " +
			"               , kaiin_no " +
			"               , open_date " +
			"               , MIN(medical_detail_kbn) AS medical_detail_kbn " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , open_date "+
			"          ) b  ON " +
			"            a.company_cd = b.company_cd " +
			"          AND a.office_cd = b.office_cd " +
			"          AND a.kaiin_no = b.kaiin_no " +
			"          AND a.open_date = b.open_date "
	)
	@Arguments( { "lastWeekStartDate", "lastWeekEndDate" })
	public void createSaraiLastWeekTemp(Date lastWeekStartDate, Date lastWeekEndDate);

	/**
	 *  再来客先週抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS sarai_last_week_temp")
	public void deleteSaraiLastWeekTemp();

	/**
	 * 再来客先月抽出テンポラリテーブル生成
	 * @param lastMonthStartDate
	 * @param lastMonthEndDate
	 */
	@Sql(
			"CREATE TEMPORARY TABLE sarai_last_month_temp AS "	 +
			"         SELECT " +
			"           a.company_cd " +
			"           ,a.office_cd " +
			"           ,a.kaiin_no " +
			"           ,a.open_date " +
			"           ,b.medical_detail_kbn " +
			"         FROM (" +
			"             SELECT " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , MIN(open_date) AS open_date " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"         ) a " +
			"         INNER JOIN ( " +
			"             SELECT " +
			"                 company_cd " +
			"               , office_cd " +
			"               , kaiin_no " +
			"               , open_date " +
			"               , MIN(medical_detail_kbn) AS medical_detail_kbn " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , open_date "+
			"          ) b  ON " +
			"            a.company_cd = b.company_cd " +
			"          AND a.office_cd = b.office_cd " +
			"          AND a.kaiin_no = b.kaiin_no " +
			"          AND a.open_date = b.open_date "
	)
	@Arguments( { "lastMonthStartDate", "lastMonthEndDate" })
	public void createSaraiLastMonthTemp(Date lastMonthStartDate, Date lastMonthEndDate );

	/**
	 * 再来客先月抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS sarai_last_month_temp")
	public void deleteSaraiLastMonthTemp();

	/**
	 * 再来客前年今月抽出テンポラリテーブル生成
	 * @param lastYearMonthStartDate
	 * @param lastYearMonthEndDate
	 */
	@Sql(
			"CREATE TEMPORARY TABLE sarai_last_year_month_temp AS "	 +
			"         SELECT " +
			"           a.company_cd " +
			"           ,a.office_cd " +
			"           ,a.kaiin_no " +
			"           ,a.open_date " +
			"           ,b.medical_detail_kbn " +
			"         FROM (" +
			"             SELECT " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , MIN(open_date) AS open_date " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"         ) a " +
			"         INNER JOIN ( " +
			"             SELECT " +
			"                 company_cd " +
			"               , office_cd " +
			"               , kaiin_no " +
			"               , open_date " +
			"               , MIN(medical_detail_kbn) AS medical_detail_kbn " +
			"             FROM " +
			"               shinkan_reserve " +
			"             WHERE " +
			"               open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/  " +
			"             GROUP BY " +
			"               company_cd " +
			"             , office_cd " +
			"             , kaiin_no " +
			"             , open_date "+
			"          ) b  ON " +
			"            a.company_cd = b.company_cd " +
			"          AND a.office_cd = b.office_cd " +
			"          AND a.kaiin_no = b.kaiin_no " +
			"          AND a.open_date = b.open_date "
	)
	@Arguments( { "lastYearMonthStartDate", "lastYearMonthEndDate"  })
	public void createSaraiLastYearMonthTemp(Date lastYearMonthStartDate, Date lastYearMonthEndDate);

	/**
	 * 前年今月再来客抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS sarai_last_year_month_temp")
	public void deleteSaraiLastYearMonthTemp();

	/**
	 * 新患抽出テンポラリテーブル主キー生成
	 */
	@Sql("ALTER TABLE calculation_shinkan " +
			"ADD CONSTRAINT calculation_shinkan_pkey " +
			"PRIMARY KEY(company_cd, office_cd, kaiin_no) ")
	public void createShinkanTempPkey();

	/**
	 * 新患抽出テンポラリテーブル削除
	 */
	@Sql("DROP TABLE IF EXISTS calculation_shinkan")
	public void deleteShinkanTemp();

	/**
	 * お試し抽出SQL
	 */
	public static final String OTAMESHI_SQL =
		"     SELECT DISTINCT " +
		"        company_cd " +
		"       ,office_cd " +
		"       ,sal_kaiin_no AS kaiin_no " +
		"     FROM " +
		"       sal_rsv_temp " +
		"     WHERE " +
		"       medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "' ";

	/**
	 * お試し数抽出SQL
	 */
	public static final String OTAMESHI_COUNT_SQL =
		"   SELECT " +
		"      company_cd " +
		"     ,office_cd " +
		"     ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*thisMonthStartDate*/ AND /*currentDate*/ THEN sal_open_date ELSE NULL END), 0) AS this_month_cnt " +
		"     ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS before_last_week_cnt " +
		"     ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS last_week_cnt " +
		"     ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS last_month_cnt " +

		//前年同月
		"/*IF lastYearMonthStartDate != null && lastYearMonthEndDate != null*/" +
    		"     ,COALESCE(COUNT(CASE WHEN sal_open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/ THEN sal_open_date ELSE NULL END), 0) AS last_year_month_cnt " +
    	"/*END*/" +

		"   FROM ( " +
		"     SELECT DISTINCT " +
		"        company_cd " +
		"       ,office_cd " +
		"       ,sal_kaiin_no AS kaiin_no" +
		"       ,sal_open_date " +
		"     FROM " +
		"       sal_rsv_temp " +
		"     WHERE " +
		"       medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "' " +
		"  ) a " +
		"  GROUP BY " +
		"    company_cd " +
		"   ,office_cd " ;

	/**
	 * お試し->新患抽出SQL（今月）
	 */
	public static final String OTAMESHI_SHINKAN_THIS_MONTH_SQL =
		" SELECT " +
		"    company_cd " +
		"   ,office_cd " +
		"   ,COUNT(kaiin_no) AS os_cnt " +
		" FROM ( " +
		"   SELECT DISTINCT " +
		"      company_cd" +
		"     ,office_cd" +
		"     ,sal_kaiin_no AS kaiin_no " +
		"   FROM " +
		"     sal_rsv_temp " +
		"   WHERE " +
		"     medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' " +
		"   AND sal_open_date BETWEEN /*thisMonthStartDate*/ AND /*thisMonthEndDate*/ " +
		" ) shinkan " +
		" WHERE EXISTS (" +
		"   SELECT " +
		"     * " +
		"   FROM ( " +
		OTAMESHI_SQL +
		"     AND sal_open_date BETWEEN /*thisMonthStartDate*/ AND /*thisMonthEndDate*/ " +
		"   ) otameshi " +
		"   WHERE " +
		"     shinkan.company_cd = otameshi.company_cd " +
		"     AND shinkan.office_cd = otameshi.office_cd " +
		"     AND shinkan.kaiin_no = otameshi.kaiin_no " +
		" ) " +
		" GROUP BY " +
		"    company_cd " +
		"   ,office_cd ";

	/**
	 * お試し->新患抽出SQL（先々週）
	 */
	public static final String OTAMESHI_SHINKAN_BEFORE_LAST_WEEK_SQL =
		" SELECT " +
		"    company_cd " +
		"   ,office_cd " +
		"   ,COUNT(kaiin_no) AS os_cnt " +
		" FROM ( " +
		"   SELECT DISTINCT " +
		"      company_cd" +
		"     ,office_cd" +
		"     ,sal_kaiin_no AS kaiin_no " +
		"   FROM " +
		"     sal_rsv_temp " +
		"   WHERE " +
		"     medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' " +
		"   AND sal_open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/ " +
		" ) shinkan " +
		" WHERE EXISTS (" +
		"   SELECT " +
		"     * " +
		"   FROM ( " +
		OTAMESHI_SQL +
		"     AND sal_open_date BETWEEN /*beforeLastWeekStartDate*/ AND /*beforeLastWeekEndDate*/ " +
		"   ) otameshi " +
		"   WHERE " +
		"     shinkan.company_cd = otameshi.company_cd " +
		"     AND shinkan.office_cd = otameshi.office_cd " +
		"     AND shinkan.kaiin_no = otameshi.kaiin_no " +
		" ) " +
		" GROUP BY " +
		"    company_cd " +
		"   ,office_cd ";

	/**
	 * お試し->新患抽出SQL（先週）
	 */
	public static final String OTAMESHI_SHINKAN_LAST_WEEK_SQL =
		" SELECT " +
		"    company_cd " +
		"   ,office_cd " +
		"   ,COUNT(kaiin_no) AS os_cnt " +
		" FROM ( " +
		"   SELECT DISTINCT " +
		"      company_cd" +
		"     ,office_cd" +
		"     ,sal_kaiin_no AS kaiin_no " +
		"   FROM " +
		"     sal_rsv_temp " +
		"   WHERE " +
		"     medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' " +
		"   AND sal_open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/ " +
		" ) shinkan " +
		" WHERE EXISTS (" +
		"   SELECT " +
		"     * " +
		"   FROM ( " +
		OTAMESHI_SQL +
		"     AND sal_open_date BETWEEN /*lastWeekStartDate*/ AND /*lastWeekEndDate*/ " +
		"   ) otameshi " +
		"   WHERE " +
		"     shinkan.company_cd = otameshi.company_cd " +
		"     AND shinkan.office_cd = otameshi.office_cd " +
		"     AND shinkan.kaiin_no = otameshi.kaiin_no " +
		" ) " +
		" GROUP BY " +
		"    company_cd " +
		"   ,office_cd ";

	/**
	 * お試し->新患抽出SQL（先月）
	 */
	public static final String OTAMESHI_SHINKAN_LAST_MONTH_SQL =
		" SELECT " +
		"    company_cd " +
		"   ,office_cd " +
		"   ,COUNT(kaiin_no) AS os_cnt " +
		" FROM ( " +
		"   SELECT DISTINCT " +
		"      company_cd" +
		"     ,office_cd" +
		"     ,sal_kaiin_no AS kaiin_no " +
		"   FROM " +
		"     sal_rsv_temp " +
		"   WHERE " +
		"     medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' " +
		"   AND sal_open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/ " +
		" ) shinkan " +
		" WHERE EXISTS (" +
		"   SELECT " +
		"     * " +
		"   FROM ( " +
		OTAMESHI_SQL +
		"     AND sal_open_date BETWEEN /*lastMonthStartDate*/ AND /*lastMonthEndDate*/ " +
		"   ) otameshi " +
		"   WHERE " +
		"     shinkan.company_cd = otameshi.company_cd " +
		"     AND shinkan.office_cd = otameshi.office_cd " +
		"     AND shinkan.kaiin_no = otameshi.kaiin_no " +
		" ) " +
		" GROUP BY " +
		"    company_cd " +
		"   ,office_cd ";

	/**
	 * お試し->新患抽出SQL（前年同月）
	 */
	public static final String OTAMESHI_SHINKAN_LAST_YEAR_MONTH_SQL =
		" SELECT " +
		"    company_cd " +
		"   ,office_cd " +
		"   ,COUNT(kaiin_no) AS os_cnt " +
		" FROM ( " +
		"   SELECT DISTINCT " +
		"      company_cd" +
		"     ,office_cd" +
		"     ,sal_kaiin_no AS kaiin_no " +
		"   FROM " +
		"     sal_rsv_temp " +
		"   WHERE " +
		"     medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "' " +
		"   AND sal_open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/ " +
		" ) shinkan " +
		" WHERE EXISTS (" +
		"   SELECT " +
		"     * " +
		"   FROM ( " +
		OTAMESHI_SQL +
		"     AND sal_open_date BETWEEN /*lastYearMonthStartDate*/ AND /*lastYearMonthEndDate*/ " +
		"   ) otameshi " +
		"   WHERE " +
		"     shinkan.company_cd = otameshi.company_cd " +
		"     AND shinkan.office_cd = otameshi.office_cd " +
		"     AND shinkan.kaiin_no = otameshi.kaiin_no " +
		" ) " +
		" GROUP BY " +
		"    company_cd " +
		"   ,office_cd ";
}