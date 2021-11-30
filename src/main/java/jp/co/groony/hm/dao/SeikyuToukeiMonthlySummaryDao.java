package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;

/**
 * 請求統計月別集計Dao
 * @param SeikyuToukeiDailySummaryDto
 * @return
 */
@S2Dao(bean=SeikyuToukeiMonthlySummaryDto.class)
public interface SeikyuToukeiMonthlySummaryDao {

	public SeikyuToukeiMonthlySummaryDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "open_date", "primary_item_kbn", "goods_group", "goods_group_name"})
	public SeikyuToukeiMonthlySummaryDto selectById(Integer companyCd, Integer officeCd, String openDate,
			String primaryItemKbn, String goodsGroup, String goodsGroupName);

	public int insert(SeikyuToukeiMonthlySummaryDto seikyuToukeiMounthlySummaryDto);

	public int update(SeikyuToukeiMonthlySummaryDto seikyuToukeiMounthlySummaryDto);

	public int delete(SeikyuToukeiMonthlySummaryDto seikyuToukeiMounthlySummaryDto);

	/**
	 * 営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_monthly_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByOpenDate(Integer companyCd ,Integer officeCd ,String openDate);

	/**
	 * 削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_monthly_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND goods_group = /*goodsGroup*/ " +
				"AND primary_item_kbn = /*primaryItemKbn*/ ")
	@Arguments({"companyCd", "officeCd", "openDate" , "primary_item_kbn", "goods_group", "goods_group_name"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate, String primaryItemKbn, String goodsGroup, String goodsGroupName);

	/**
	 * 請求統計表取得(営業日)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
			"	company_cd " +
			"	,office_cd " +
			"	,open_date " +
			"	,primary_item_kbn " +
			"	,goods_group " +
			"	,goods_group_name " +
			"	,karte_count " +
			"	,visit_count " +
			"	,total_amount " +
			"FROM " +
			"	seikyu_toukei_monthly_summary stms " +
			"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND open_date = /*openDate*/ " +
			"AND primary_item_kbn = /*primaryItemKbn*/ " +
			" " +
			"/*IF primaryItemKbn == 0*/ " +
			"UNION ALL " +
			"SELECT " +
			"	ggop.company_cd " +
			"	,tgm.office_cd " +
			"	,/*openDate*/ " +
			"	,'0' " +
			"	,ggop.goods_group " +
			"	,ggop.goods_group_name " +
			"	,0 " +
			"	,0 " +
			"	,0 " +
			"FROM " +
			"	goods_group_of_period ggop " +
			"LEFT JOIN " +
			"	tenpo_group_mapping tgm " +
			"ON	ggop.company_cd = tgm.company_cd " +
			"	AND ggop.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
			"ggop.company_cd = /*companyCd*/ " +
			"AND tgm.office_cd = /*officeCd*/ " +
			" AND ggop.op_start_date <= TO_DATE(/*openDate*/, 'YYYYMMDD') " +
			" AND ggop.op_end_date > TO_DATE(/*openDate*/, 'YYYYMMDD') " +
			" AND NOT EXISTS ( " +
			" 	SELECT  " +
			" 		* " +
			" 	FROM " +
			" 		seikyu_toukei_monthly_summary stms " +
			" 	WHERE " +
			" 		stms.company_cd = /*companyCd*/ " +
			" 		AND stms.office_cd = /*officeCd*/ " +
			" 		AND stms.open_date = /*openDate*/ " +
			" 		AND ggop.goods_group = stms.goods_group " +
			" 		AND ggop.goods_group_name = stms.goods_group_name " +
			" 	) " +
			"/*END*/ ")
	@Arguments({ "companyCd", "officeCd", "openDate" ,"primaryItemKbn"})
	public List<SeikyuToukeiMonthlySummaryDto> selectDailySummary(Integer companyCd, Integer officeCd, String openDate,
			String primaryItemKbn);

	/**
	 * 請求統計月別集計
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql("SELECT  " +
			"s.company_cd, " +
			"s.office_cd, " +
			"s.sad_goods_group AS goods_group, " +
			"s.sag_goods_group_name AS goods_group_name, " +
			"count(distinct s.sal_kaiin_no) AS karte_count, " +
			"COALESCE(SUM(s.sal_head_count),0) AS visit_count, " +
			"SUM(s.sad_sale_proceeds) AS total_amount, " +
			"s.health_insurance_treatment_kbn " +
		"FROM ( " +
			"SELECT  " +
				"s.company_cd, " +
				"s.office_cd, " +
				"sd.sad_goods_group, " +
				"sg.sag_goods_group_name, " +
				"s.sal_kaiin_no, " +
				"s.sal_head_count, " +
				"sd.sad_sale_proceeds, " +
				"sd.health_insurance_treatment_kbn " +
			"FROM " +
				"sales s " +
			"LEFT JOIN  " +
				"sales_details sd " +
			"ON " +
				"s.company_cd = sd.company_cd " +
				"AND s.office_cd = sd.office_cd " +
				"AND s.sal_term_id = sd.sad_term_id " +
				"AND s.sales_no = sd.sales_no " +
			"LEFT JOIN  " +
				"sales_group sg " +
			"ON " +
				"sd.company_cd = sg.company_cd " +
				"AND sd.office_cd = sg.office_cd " +
				"AND sd.sad_term_id = sg.term_id " +
				"AND sd.sales_no = sg.sales_no " +
				"AND sd.sad_goods_group = sg.goods_group " +
			"WHERE  " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.office_cd = /*officeCd*/ " +
				"AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
				"AND sd.health_insurance_treatment_kbn = '0' " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND s.sal_company_sales_flag = false " +
				"AND s.sal_returned_resheet_no = 0 " +
				"AND NOT EXISTS ( " +
					"SELECT  " +
						"return_s.* " +
					"FROM  " +
						"sales ss " +
					"JOIN  " +
						"sales return_s " +
					"ON " +
					  	"ss.company_cd = return_s.company_cd " +
					  	"AND ss.office_cd = return_s.sal_returned_office_cd " +
					  	"AND ss.sal_term_id = return_s.sal_returned_term_id " +
					  	"AND ss.sales_no = return_s.sal_returned_resheet_no " +
					"WHERE  " +
						"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
						"AND ss.sales_no = s.sales_no " +
				") " +
			" " +
			"UNION ALL " +
			//チケット消化分のカウント
			"SELECT  " +
				"s.company_cd, " +
				"s.office_cd, " +
				"sd.sad_goods_group, " +
				"sg.sag_goods_group_name, " +
				"s.sal_kaiin_no, " +
				"s.sal_head_count, " +
				"0 AS sad_sale_proceeds, " +
				"sd.health_insurance_treatment_kbn " +
			"FROM  " +
				"sales s " +
			"LEFT JOIN  " +
				"sales_course_tickets_details sctd " +
			"ON " +
				"s.company_cd = sctd.company_cd " +
				"AND s.office_cd = sctd.used_office_cd " +
				"AND s.sal_term_id = sctd.used_term_id " +
				"AND s.sales_no = sctd.used_sales_no " +
			"LEFT JOIN  " +
				"sales_course_tickets sct " +
			"ON " +
				"s.company_cd = sctd.company_cd " +
				"AND sctd.office_cd = sct.office_cd " +
				"AND sctd.term_id = sct.term_id " +
				"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
			"LEFT JOIN  " +
				"sales_group sg " +
			"ON " +
				"sct.company_cd = sg.company_cd " +
				"AND sct.office_cd = sg.office_cd " +
				"AND sct.term_id = sg.term_id " +
				"AND sct.sales_no = sg.sales_no " +
				"AND sct.goods_group = sg.goods_group " +
			"LEFT JOIN " +
				"sales_details sd " +
			"ON " +
				"sct.company_cd = sd.company_cd " +
				"AND sct.office_cd = sd.office_cd " +
				"AND sct.term_id = sd.sad_term_id " +
				"AND sct.sales_no = sd.sales_no " +
				"AND sct.sales_details_no = sd.sales_details_no " +
			"WHERE  " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.office_cd = /*officeCd*/ " +
				"AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
				"AND sd.health_insurance_treatment_kbn = '0' " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND s.sal_company_sales_flag = false " +
				"AND s.sal_returned_resheet_no = 0 " +
			") s " +
		"GROUP BY  s.company_cd, s.office_cd, s.sad_goods_group, s.sag_goods_group_name, s.health_insurance_treatment_kbn " )
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate"})
	public List<SeikyuToukeiMonthlySummaryDto> selectSeikyuToukeiSummary(Integer companyCd, Integer officeCd, Timestamp openDate, Timestamp endDate);

	/**
	 * 指定された店舗の日別 総来客数(売上客、チケット利用客の合計で重複除く、社販含まない) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 総来客数
	 */
	@Sql(
		"SELECT COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
		"FROM sales sal " +
		"WHERE sal.company_cd = /*companyCd*/ " +
		"AND sal.office_cd = /*officeCd*/ " +
		"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +		// 売上営業日が対象日付
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND sal.sal_company_sales_flag = false  " + // 社販フラグ：false(社販以外)
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_details sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.office_cd = /*officeCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) "					// 利用したレシート番号
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalHeadCountMonth( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

	/**
	 * 請求統計月別集計（自費合計）
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql("SELECT  " +
			"s.company_cd, " +
			"s.office_cd, " +
			"count(distinct s.sal_kaiin_no) AS karte_count, " +
			"COALESCE(SUM(s.sal_head_count),0) AS visit_count, " +
			"SUM(s.sad_sale_proceeds) AS total_amount " +
		"FROM ( " +
			"SELECT " +
				"s.company_cd, " +
				"s.office_cd, " +
				"s.sal_kaiin_no, " +
				"s.sal_head_count, " +
				"sd.sad_sale_proceeds, " +
				"sd.health_insurance_treatment_kbn " +
			"FROM " +
				"sales s " +
			"LEFT JOIN  " +
				"sales_details sd " +
			"ON " +
				"s.company_cd = sd.company_cd " +
				"AND s.office_cd = sd.office_cd " +
				"AND s.sal_term_id = sd.sad_term_id " +
				"AND s.sales_no = sd.sales_no " +
			"WHERE  " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.office_cd = /*officeCd*/ " +
				"AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
				"AND sd.health_insurance_treatment_kbn = '0' " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND s.sal_company_sales_flag = false " +
				"AND s.sal_returned_resheet_no = 0 " +
				"AND NOT EXISTS ( " +
					"SELECT " +
						"return_s.* " +
					"FROM " +
						"sales ss " +
					"JOIN  " +
						"sales return_s " +
					"ON  " +
						"ss.company_cd = return_s.company_cd " +
						"AND ss.office_cd = return_s.sal_returned_office_cd " +
						"AND ss.sal_term_id = return_s.sal_returned_term_id " +
						"AND ss.sales_no = return_s.sal_returned_resheet_no " +
					"WHERE  " +
						"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
						"AND ss.sales_no = s.sales_no " +
				") " +
			"UNION ALL " +
			//チケット消化分のカウント
			"SELECT  " +
				"s.company_cd, " +
				"s.office_cd, " +
				"s.sal_kaiin_no, " +
				"s.sal_head_count, " +
				"0 AS sad_sale_proceeds, " +
				"sd.health_insurance_treatment_kbn " +
			"FROM  " +
				"sales s " +
			"LEFT JOIN  " +
				"sales_course_tickets_details sctd " +
			"ON " +
				"s.company_cd = sctd.company_cd " +
				"AND s.office_cd = sctd.used_office_cd " +
				"AND s.sal_term_id = sctd.used_term_id " +
				"AND s.sales_no = sctd.used_sales_no " +
			"LEFT JOIN  " +
				"sales_course_tickets sct " +
			"ON  " +
				"s.company_cd = sctd.company_cd " +
				"AND sctd.office_cd = sct.office_cd " +
				"AND sctd.term_id = sct.term_id " +
				"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
			"LEFT JOIN  " +
				"sales_group sg " +
			"ON  " +
				"sct.company_cd = sg.company_cd " +
				"AND sct.office_cd = sg.office_cd " +
				"AND sct.term_id = sg.term_id " +
				"AND sct.sales_no = sg.sales_no " +
				"AND sct.goods_group = sg.goods_group " +
			"LEFT JOIN  " +
				"sales_details sd " +
			"ON " +
				"sct.company_cd = sd.company_cd " +
				"AND sct.office_cd = sd.office_cd " +
				"AND sct.term_id = sd.sad_term_id " +
				"AND sct.sales_no = sd.sales_no " +
				"AND sct.sales_details_no = sd.sales_details_no " +
			"WHERE  " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.office_cd = /*officeCd*/ " +
				"AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/ " +
				"AND sd.health_insurance_treatment_kbn = '0' " +
				"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"AND s.sal_company_sales_flag = false " +
				"AND s.sal_returned_resheet_no = 0 " +
			") s " +
		"GROUP BY  s.company_cd, s.office_cd, s.health_insurance_treatment_kbn ")
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate"})
	public List<SeikyuToukeiMonthlySummaryDto> selectSeikyuToukeiPrimaryItemSummary(Integer companyCd, Integer officeCd, Timestamp openDate, Timestamp endDate);


}
