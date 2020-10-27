/**
 *
 */
package jp.co.groony.hm.batch.statical.hmma.hmma021.hmma021H1;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.hmma.hmma021.GoodsGroupForKeizDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗売上推計表DAO
 * @author nishiki
 *
 */
@S2Dao(bean=TenpoSuikeiDto.class)
public interface TenpoSuikeiDao {

	/**
	 * 店舗別売上実績取得
	 * @param 会社コード、店舗グループNO、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(
			"SELECT tenpo.ranking_no " + // ランキング(総売上(推計値)ベース)
				",tenpo.office_cd AS thOfficeCd " +
				",tenpo.tenpo_group_no AS thTenpoGroupNo " +
				",tenpo.tenpo_group_name AS thTenpoGroupName " +
				",tenpo.of_s_name AS ofShortName " +
				",tenpo.tenpo_group_kbn AS thTenpoGroupKbn " +
				",tenpo.total_sale_proceeds AS thSalTotal " +			// 総売上
				",tenpo.total_suikei_uriage AS thSuikeiTotal " +		// 総売上(推計値)
				"/*IF rangeFlg == true*/" +										// 範囲指定（月別 ）
					",COALESCE(tenpo.holiday_count, 0) AS holidayCount " +		// 休日数
					",tenpo.office_start_date AS thOfficeStartDate " +				// 店舗登録日
//					",tenpo.operating_days AS operatingDays " +					// 営業日
				"/*END*/" +
				",COALESCE(tenpan_sales, 0) AS tenpanUriage " +					// 物販
				",COALESCE(t_head.head_count, 0) AS thHeadCount " +				// 総来院数
		"FROM " +
			"tenpo_temp tenpo " +
		// 物販
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
					"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS tenpan_sales  " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '0' " +
					"AND sad.sad_sales_kbn = '2' " +	// 店販
					"AND sad.sad_ticket_kbn = '0' " +	// チケット以外
				"GROUP BY sad.company_cd, sad.office_cd " +
			") tenpan_sal " +	// 店販売上（社販込み）
			"ON tenpo.company_cd = tenpan_sal.company_cd " +
			"AND tenpo.office_cd = tenpan_sal.office_cd " +

		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					// 売上客数(社販含む)
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					// 診療詳細区分(「お試し」除外) ※ケイズ仕様
					"AND COALESCE(sad.medical_detail_kbn,'') <> '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "' " +
					"GROUP BY sad.company_cd, sad.office_cd, sad.sad_term_id , sad.sales_no, sad.sal_head_count " +
					"UNION " +	// 売上客数とコースチケット利用客数が重複しないこと
					// コースチケット利用客数
					"SELECT sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_head_count " +
					"FROM sales_temp sal " +
					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND EXISTS( " +
						"SELECT * " +
						"FROM sales_course_tickets_details sd " +
						"WHERE sd.company_cd = sal.company_cd " +
						"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
						"AND sd.used_term_id = sal.sal_term_id " + 		// 利用した端末ID
						"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
						"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
					") " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") t_head " +		// 総客数(総来院数)
			"ON tenpo.company_cd = t_head.company_cd " +
			"AND tenpo.office_cd = t_head.office_cd "
		//"ORDER BY tenpo.ranking_no ASC "
	)
	@Arguments( { "companyCd", "tenpoGroupNo", "rangeFlg" })
	public List<TenpoSuikeiDto> selectTenpoSuikeiBase(Integer companyCd,Integer tenpoGroupNo, boolean rangeFlg);

	/**
	 * 店舗別売上実績取得
	 * @param 会社コード、店舗グループNO、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(
			"SELECT " +
//					"sad.company_cd AS company_cd " +
				"sad.office_cd AS thOfficeCd " +
				",sad.sales_grouping_cd " +
				",sad.goods_group_name " +
				",sad.goods_group AS goodsGroupNo " +
				",sad.dsp_order " +
				",(COALESCE(SUM(sad.sad_sale_proceeds),0) + COALESCE(sad.unit_price, 0)*COALESCE(SUM(sad.sad_amount), 0)) AS suikei_uriage " +
				",(COALESCE(SUM(sad.sad_sale_proceeds), 0)) AS total_sale_proceeds " +

			"FROM " +
				"sales_details_temp sad " +

			"GROUP BY sad.company_cd, sad.office_cd " +
			",sad.sales_grouping_cd " +
			",sad.sales_grouping_name " +
			",sad.goods_group_name " +
			",sad.goods_group " +
			",sad.dsp_order " +
			",sad.unit_price " +

			"ORDER BY sad.office_cd, sad.dsp_order "
	)
	@Arguments( { "companyCd", "tenpoGroupNo"  })
	public List<GoodsGroupForKeizDto> selectTenpoSuikeiTemp(Integer companyCd,Integer tenpoGroupNo);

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
	public int selectTenpoSuikeiCnt(Integer companyCd,Integer tenpoGroupNo);

	//売上テンポラリ sales_temp
	/**
	 * 売上テンポラリ作成
	 * @param companyCd 会社コード
	 * @param date 売上計上日
	 * @param rangeFlg 範囲指定フラグ
	 * @param startDate 売上計上開始日
	 * @param endDate 売上計上終了日
	 */
	@Sql("CREATE TEMPORARY TABLE sales_temp AS " +
			"SELECT s.* FROM sales s " +
			"WHERE s.company_cd = /*companyCd*/ " +
			"/*IF rangeFlg == true*/" +		// 範囲指定（月別 ）
				"AND s.sal_open_date >= /*startDate*/ " +
				"AND s.sal_open_date <= /*endDate*/ " +
			"--ELSE" +						// 日別
				"AND s.sal_open_date=/*date*/ " +
			"/*END*/"
		)
	@Arguments( { "companyCd", "date", "rangeFlg", "startDate", "endDate" })
	public void createSalesTemp(Integer companyCd, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 売上テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_temp " +
			"ADD CONSTRAINT sales_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalesTempPkey();

	/**
	 * 売上テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_temp_1 " +
			"ON sales_temp " +
			"USING btree " +
			"(sal_returned_flg) ")
	public void createIdxSalesTemp1();

	/**
	 * 売上テンポラリ削除
	 */
	@Sql("DROP TABLE sales_temp ")
	public void deleteSalesTemp();


	//商品テンポラリ goods_of_period_temp
	/**
	 * 商品テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE goods_of_period_temp AS " +
			"SELECT gop1. * " +
			"FROM goods_of_period gop1 " +
			"INNER JOIN (" +
				"SELECT company_cd, " +
					"gds_goods_id, " +
					"MAX(op_start_date) AS op_start_date " +
				"FROM goods_of_period " +
				"WHERE company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, gds_goods_id" +
			") gop2 " +
			"ON gop1.company_cd = gop2.company_cd " +
			"AND gop1.gds_goods_id = gop2.gds_goods_id " +
			"AND gop1.op_start_date = gop2.op_start_date ")
	@Arguments( { "companyCd" })
	public void createGoodsOfPeriodTemp(Integer companyCd);

	/**
	 * 商品テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE goods_of_period_temp " +
			"ADD CONSTRAINT goods_of_period_temp_pkey " +
			"PRIMARY KEY(company_cd, gds_goods_id, op_start_date) ")
	public void createGoodsOfPeriodTempPkey();

	/**
	 * 商品テンポラリ削除
	 */
	@Sql("DROP TABLE goods_of_period_temp ")
	public void deleteGoodsOfPeriodTemp();

	//売上明細テンポラリ sales_details_temp
	/**
	 * 売上明細テンポラリ作成
	 */
	@Sql(
		"CREATE TEMPORARY TABLE sales_details_temp AS " +

		"SELECT DISTINCT " +
			"sd.*, s.sal_returned_flg " +
			", s.sal_company_sales_flag" +
			", s.sal_head_count" +
			", gop.gds_report_kbn" +
			", pc.sales_grouping_cd" +
			", pc.sales_grouping_name" +
			", pc.unit_price" +
			", gg.goods_group_name " +
			", gg.goods_group " +
			", gg.dsp_order " +
			", r.medical_detail_kbn " + // 診療詳細区分 (お試し除外用)

		"FROM "+
		"(" +
			"(" +
				"(" +
					"(" +
						// 売上詳細
						"sales_details sd  " +
						// 売上
						"INNER JOIN sales_temp s " +
							"ON sd.company_cd = s.company_cd " +
							"AND sd.office_cd = s.office_cd " +
							"AND sd.sad_term_id = s.sal_term_id " +
							"AND sd.sales_no = s.sales_no " +
					")" +
					// 商品
					"LEFT JOIN goods gop " +
						"ON gop.company_cd = sd.company_cd " +
						"AND gop.gds_goods_id = sd.sad_goods_id " +
				")" +
				// 商品グループ
				"LEFT JOIN goods_group gg " +
					"ON gg.company_cd = gop.company_cd " +
					"AND gg.tenpo_group_no = gop.tenpo_group_no " +
					"AND  gg.goods_group = gop.gds_goods_group " +
			")" +
			// 単価係数
			"LEFT JOIN price_coefficient pc " +
				"ON pc.company_cd = gg.company_cd " +
				"AND pc.sales_grouping_cd = gg.sales_grouping_cd " +
		")" +
		// 予約
		"LEFT JOIN reservation r " +
			"ON r.company_cd = s.company_cd " +
			"AND r.sal_office_cd = s.office_cd " +
			"AND r.sal_term_id = s.sal_term_id " +
			"AND r.sales_no = s.sales_no " +

		"WHERE sd.company_cd = /*companyCd*/ " +
		"AND s.sal_returned_flg = '0' " +
		"ORDER BY office_cd ASC, sales_details_no ASC "
	)
	@Arguments( { "companyCd" })
	public void createSalesDetailsTemp(Integer companyCd);

	/**
	 * 売上明細テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_details_temp " +
			"ADD CONSTRAINT sales_details_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createSalesDetailsTempPkey();

	/**
	 * 売上明細テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_details_temp_1 " +
			"ON sales_details_temp " +
			"USING btree " +
			"(sad_sales_kbn, sad_ticket_kbn) ")
	public void createIdxSalesDetailsTemp1();

	/**
	 * 売上明細テンポラリ削除
	 */
	@Sql("DROP TABLE sales_details_temp ")
	public void deleteSalesDetailsTemp();


	//店舗テンポラリ tenpo_temp
	/**
	 * 店舗テンポラリ作成
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループNO
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql("CREATE TEMPORARY TABLE tenpo_temp AS " +
			"SELECT * FROM ( " +
			"SELECT " +
				"tenpo.company_cd " +
				",tenpo.tenpo_group_no " +
				",tenpo.tenpo_group_kbn " +
				",tenpo.office_cd " +
				",tenpo.tenpo_group_name " +
				",tenpo.of_s_name " +
				",COALESCE(total_sal.total_sale_proceeds,0) AS total_sale_proceeds " +
				",COALESCE(total_sal.total_suikei_uriage,0) AS total_suikei_uriage " +
				"/*IF rangeFlg == true*/" +
					",COALESCE(holiday.holiday_count,0) AS holiday_count " +
					",office_start.office_start_date AS office_start_date " +

				"/*END*/" +
				",rank() over(ORDER BY " +
					"COALESCE(total_sal.total_suikei_uriage,0) DESC, tenpo.of_sort_no ASC, tenpo.office_cd ASC " +
				") AS ranking_no " +//順位
				",tenpo.of_sort_no " +


			"FROM (" +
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
					"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
				"LEFT JOIN " +
					"office of " +
				"ON " +
					"of.company_cd = /*companyCd*/ " +
					"AND tgm.office_cd = of.office_cd " +
				"WHERE " +
					"tg.company_cd = /*companyCd*/ " +
					"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgme " +
						"WHERE " +
							"tgme.company_cd = /*companyCd*/ " +
							"AND tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = tgme.office_cd " +
					") " +
			") tenpo " +		// 店舗一覧

			"LEFT JOIN ( " +
				"SELECT " +
					"sad.company_cd AS company_cd " +
					",sad.office_cd AS office_cd " +

					// デバッグ用データ
					",(COALESCE(SUM(sad.sad_sale_proceeds), 0)) AS total_sale_proceeds " +
					",(COALESCE(SUM(sad.suikei_uriage), 0)) AS total_suikei_uriage " +
				"FROM " +
				"(" +
					"SELECT " +
						"sad.company_cd AS company_cd " +
						",sad.office_cd AS office_cd " +
						",sad.sales_grouping_cd " +
						",sad.goods_group_name " +
						",sad.dsp_order " +
						",(COALESCE(SUM(sad.sad_sale_proceeds), 0) + COALESCE(sad.unit_price, 0)*COALESCE(SUM(sad.sad_amount), 0)) AS suikei_uriage " +
						",(COALESCE(SUM(sad.sad_sale_proceeds), 0)) AS sad_sale_proceeds " +

					"FROM " +
						"sales_details_temp sad " +

					"GROUP BY sad.company_cd, " +
						"sad.office_cd " +
						",sad.sales_grouping_cd " +
						",sad.sales_grouping_name " +
						",sad.goods_group_name " +
						",sad.unit_price " +
						",sad.dsp_order " +
					"ORDER BY sad.company_cd, sad.office_cd, sad.dsp_order " +
				") sad " +

//				"WHERE " +
//					"sad.sal_returned_flg = '0' " + // 返品伝票区分：売上
				"GROUP BY sad.company_cd, sad.office_cd " +
			") total_sal " +		// 総売上(総推計売上)
			"ON tenpo.company_cd = total_sal.company_cd " +
			"AND tenpo.office_cd = total_sal.office_cd " +

			"/*IF rangeFlg == true*/" +					// 範囲指定（月別、会計期間別）
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd " +
					",office_cd " +
					",MIN(op_start_date) AS office_start_date " +
				"FROM " +
					 	"office_of_period " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
				"GROUP BY company_cd, office_cd" +
			") office_start " +	// 開始日取得
			"ON tenpo.company_cd = office_start.company_cd " +
			"AND tenpo.office_cd = office_start.office_cd " +

			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd " +
					",office_cd " +
					",SUM(holi.cnt) AS holiday_count " +
				"FROM (" +
					"SELECT " +
						"hol_holiday " +
						",hol.company_cd " +
						",hol.office_cd " +
						",count(1) AS cnt " +
					"FROM " +
					 	"holiday hol " +
						"LEFT JOIN ( " +
							"SELECT " +
								"company_cd " +
								",office_cd " +
								",MIN(op_start_date) AS office_start_date " +
							"FROM " +
								 	"office_of_period " +
							"WHERE " +
								"company_cd = /*companyCd*/ " +
							"GROUP BY company_cd, office_cd" +
						") office_start " +	// 開始日取得
						"ON hol.company_cd = office_start.company_cd " +
						"AND hol.office_cd = office_start.office_cd " +

						"AND hol.hol_holiday >= office_start.office_start_date " +
					"WHERE " +
						"hol.company_cd = /*companyCd*/ " +
						"AND hol.cancel_flg = false " +
						"AND hol.hol_holiday >= /*startdate*/ " +
						"AND hol.hol_holiday <= /*enddate*/ " +

					"GROUP BY hol.company_cd, hol.office_cd, hol.hol_holiday" +
				") holi " +
				"GROUP BY company_cd, office_cd" +
			") holiday " +		// 休日取得
			"ON tenpo.company_cd = holiday.company_cd " +
			"AND tenpo.office_cd = holiday.office_cd " +

			"/*END*/" +

			"ORDER BY COALESCE(total_sal.total_suikei_uriage,0) DESC, tenpo.office_cd ASC " +
			") ranking_t " +
			"ORDER BY of_sort_no ASC, office_cd ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "dispCntFrom", "dispCnt", "rangeFlg", "startDate", "endDate" })
	public void createTenpoTemp(Integer companyCd,Integer tenpoGroupNo, int dispCntFrom, int dispCnt, boolean rangeFlg, Timestamp startDate, Timestamp endDate);

	/**
	 * 店舗テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE tenpo_temp " +
			"ADD CONSTRAINT tenpo_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd) ")
	public void createTenpoTempPkey();

	/**
	 * 店舗テンポラリ削除
	 */
	@Sql("DROP TABLE tenpo_temp ")
	public void deleteTenpoTemp();

}
