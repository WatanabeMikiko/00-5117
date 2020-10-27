/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗来店表DAO
 * @author m.nishiki
 *
 */
@S2Dao(bean=TenpoRaitenDto.class)
public interface TenpoRaitenDao {

	/**
	 * 店舗別来店実績取得
	 * @param 会社コード、店舗グループNO、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.office_cd AS thOfficeCd, " +					// 店舗CD
				"tg.tenpo_group_no AS thTenpoGroupNo, " +		// 店舗グループNo
				"o.of_name AS thTenpoGroupName, " +				// 店舗グループ名
				"tg.tenpo_group_kbn AS thTenpoGroupKbn, " +		// 店舗グループ区分
				"COALESCE(st.head_count, 0) AS thHeadCount, " +	// 総客数
				"rank() over(ORDER BY " +
					"COALESCE(st.head_count, 0) DESC, o.office_cd ASC " +
				") AS ranking_no, " +
				"o.of_sort_no AS of_sort_no, " +
				//柔整保険
				"COALESCE(st.jusei_sinkan, 0) AS juseiSinkanKyakusu, " +				// 新患
				"COALESCE(st.jusei_saisin, 0) AS juseiSaisinKyakusu, " +				// 再診
				"COALESCE(st.jusei_sairai, 0) AS juseiSairaiKyakusu, " +				// 再来
				//鍼灸院内
				"COALESCE(st.sinkyu_innai_sinkan, 0) AS sinkyuInnaiSinkanKyakusu, " +	// 新患
				"COALESCE(st.sinkyu_innai_saisin, 0) AS sinkyuInnaiSaisinKyakusu, " +	// 再診
				"COALESCE(st.sinkyu_innai_sairai, 0) AS sinkyuInnaiSairaiKyakusu, " +	// 再来
				//鍼灸訪問
				"COALESCE(st.sinkyu_houmon_sinkan, 0) AS sinkyuHoumonSinkanKyakusu, " +	// 新患
				"COALESCE(st.sinkyu_houmon_saisin, 0) AS sinkyuHoumonSaisinKyakusu, " +	// 再診
				"COALESCE(st.sinkyu_houmon_sairai, 0) AS sinkyuHoumonSairaiKyakusu, " +	// 再来
				//交通事故
				"COALESCE(st.jiko_sinkan, 0) AS jikoSinkanKyakusu, " +					// 新患
				"COALESCE(st.jiko_saisin, 0) AS jikoSaisinKyakusu, " +					// 再診
				"COALESCE(st.jiko_sairai, 0) AS jikoSairaiKyakusu, " +					// 再来
				"COALESCE(st.jiko_chuusi, 0) AS jikoChuusiKyakusu " +					// 中止
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = o.company_cd " +
				"AND tgm.office_cd = o.office_cd " +
				"AND EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgme " +
					"WHERE " +
						"tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgme.company_cd = tgm.company_cd " +
						"AND tgm.office_cd = tgme.office_cd " +
				") " +
			"INNER JOIN " +
				"tenpo_group tg " +
			"ON " +
				"tg.company_cd = tgm.company_cd " +
				"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
				"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			"LEFT JOIN ( " +
				"SELECT " +
					"s.company_cd, " +
					"s.office_cd, " +
					"COALESCE(SUM( " +
						"CASE WHEN head_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS head_count, " + //総来店者数
					"COALESCE(SUM( " +
						"CASE WHEN s.jusei_count_flag AND s.sinkan_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jusei_sinkan, " + //柔整保険 (新患) 来店人数
					"COALESCE(SUM( " +
						"CASE WHEN s.jusei_count_flag AND s.saisin_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jusei_saisin, " + //柔整保険 (再診) 来店人数
					"COALESCE(SUM( " +
						"CASE WHEN s.jusei_count_flag AND s.sairai_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jusei_sairai, " + //柔整保険 (再来) 来店人数
					"COALESCE(SUM( " +
						"CASE WHEN s.sinkyu_innai_count_flag AND s.sinkan_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS sinkyu_innai_sinkan, " + //鍼灸院内(新患) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.sinkyu_innai_count_flag AND s.saisin_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS sinkyu_innai_saisin, " + //鍼灸院内(再診) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.sinkyu_innai_count_flag AND s.sairai_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS sinkyu_innai_sairai, " + //鍼灸院内(再来) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.sinkyu_houmon_count_flag AND s.sinkan_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS sinkyu_houmon_sinkan, " + //鍼灸訪問(新患) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.sinkyu_houmon_count_flag AND s.saisin_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS sinkyu_houmon_saisin, " + //鍼灸訪問(再診) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.sinkyu_houmon_count_flag AND s.sairai_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS sinkyu_houmon_sairai, " + //鍼灸訪問(再来) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.jiko_count_flag AND s.sinkan_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jiko_sinkan, " + //交通事故(新患) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.jiko_count_flag AND s.saisin_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jiko_saisin, " + //交通事故(再診) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.jiko_count_flag AND s.sairai_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jiko_sairai, " + //交通事故(再来) 客数
					"COALESCE(SUM( " +
						"CASE WHEN s.jiko_count_flag AND s.chuusi_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS jiko_chuusi " + //交通事故(中止) 客数
				"FROM ( " +
					"SELECT " +
						"sal.company_cd, " +
						"sal.office_cd, " +
						"sal.sal_term_id, " +
						"sal.sales_no, " +
						"sal.sal_head_count, " +
						"COUNT((sad.company_cd IS NOT NULL AND rsv.company_cd IS NOT NULL AND COALESCE(rsv.medical_detail_kbn,'') <> '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "') OR sctd.company_cd IS NOT NULL OR NULL) >= 1 AS head_count_flag, " + //総客数フラグ 診療詳細区分(「お試し」除外) ※ケイズ仕様
						"COUNT((NOT sal.sal_company_sales_flag AND gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPRESSURE_INSURANCE + "') OR NULL) >= 1 AS jusei_count_flag, " +				//柔整保険フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_INSIDE + "') OR NULL) >= 1 AS sinkyu_innai_count_flag, " +	//鍼灸院内フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_ACUPUNCTURE_INSURANCE_VISIT + "') OR NULL) >= 1 AS sinkyu_houmon_count_flag, " +	//鍼灸訪問フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND gg.sales_grouping_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_TRAFFIC_ACCIDENT + "') OR NULL) >= 1 AS jiko_count_flag, " +						//交通事故フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND rsv.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SINKAN + "') OR NULL) >= 1 AS sinkan_count_flag, " +									//診療詳細(新患)フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND rsv.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAISHIN + "') OR NULL) >= 1 AS saisin_count_flag, " +									//診療詳細(再診)フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND rsv.medical_detail_kbn = '" + HmConst.MEDICAL_DETAIL_KUBUN_SAIRAI + "') OR NULL) >= 1 AS sairai_count_flag, " +									//診療詳細(再来)フラグ
						"COUNT((NOT sal.sal_company_sales_flag AND rsv.medical_status = '" + HmConst.MEDICAL_STATUS_CANCEL + "') OR NULL) >= 1 AS chuusi_count_flag " +												//診療状況(中止)フラグ
					"FROM " +
						"sales sal " +
					"LEFT JOIN " +
						"reservation rsv " +
					"ON " +
						"rsv.company_cd = sal.company_cd " +
						"AND rsv.sal_office_cd = sal.office_cd " +
						"AND rsv.sal_term_id = sal.sal_term_id " +
						"AND rsv.sales_no = sal.sales_no " +
					"LEFT JOIN " +
						"sales_details sad " +
					"ON " +
						"sad.company_cd = /*companyCd*/ " +
						"AND sad.company_cd = sal.company_cd " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sales_no = sal.sales_no " +
					"LEFT JOIN " +
						"goods_group gg " +
					"ON " +
						"sad.company_cd = gg.company_cd " +
						"AND sad.sad_goods_group = gg.goods_group " +
					"LEFT JOIN " +
						"sales_course_tickets_details sctd " +
					"ON " +
						"sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +// 利用済み区分：1(利用済み)
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"/*IF rangeFlg == true*/" +		// 範囲指定（月別、会計期間別）
							"AND sal.sal_open_date>=/*startdate*/ " +
							"AND sal.sal_open_date<=/*enddate*/ " +
						"--ELSE" +			// 日別
							"AND sal.sal_open_date=/*date*/ " +
						"/*END*/" +
					"GROUP BY " +
						"sal.company_cd, " +
						"sal.office_cd, " +
						"sal.sal_term_id, " +
						"sal.sales_no, " +
						"sal.sal_head_count " +
				") s " +
				"GROUP BY " +
					"s.company_cd, " +
					"s.office_cd " +
				"ORDER BY " +
					"s.company_cd, " +
					"s.office_cd " +
			") st " +
			"ON " +
				"st.company_cd = o.company_cd " +
				"AND st.office_cd = o.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"o.of_sort_no ASC, " +
				"o.office_cd ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "rangeFlg", "startDate", "endDate", "dispCntFrom", "dispCnt" })
	public List<TenpoRaitenDto> selectTenpoRaiten(Integer companyCd,Integer tenpoGroupNo, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate, int dispCntFrom, int dispCnt);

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
	public int selectTenpoRaitenCnt(Integer companyCd,Integer tenpoGroupNo);

	/**
	 * 助成関連商品グループリスト取得
	 * @param 会社コード
	 * @return 助成関連商品グループリスト
	 */
	@Sql(
		"SELECT " +
			"gg.goods_group AS goods_group " + 				// 商品グループID
			",gg.goods_group_name AS goodsGroupName " + 	// 商品グループ名
		"FROM " +
			"goods_group gg " +
		"WHERE " +
			"gg.company_cd = /*companyCd*/ " +
			"AND gg.sales_grouping_cd LIKE '" + HmConst.SALES_GROUPING_CD_GROUP_OF_SUBSIDY + "' = true " +
//			"INNER JOIN c_hanyou_mast chm " +
//			"ON gg.goods_group = chm.item_name " +
//			"AND gg.company_cd = chm.company_cd " +
//			"AND chm.hanyou_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_SUBSIDY + "' " +  // 助成関連
//			"AND chm.company_cd = /*companyCd*/ " +
		"ORDER BY gg.dsp_order ASC "
	)
	@Arguments( { "companyCd" })
	public  List<GoodsGroupDto> selectTenpoGroupInSubsidyEtc(Integer companyCd);


	/**
	 * 助成関連商品グループ売上来店者数取得
	 * @param 会社CD、店舗CD、商品グループリスト、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(
		"SELECT " +
			//"sal.company_cd AS company_cd, sal.office_cd AS office_cd, " +
			"gg.goods_group AS goodsGroupNo " +
//			",gg.dsp_order AS dspOrder " +
			",gg.goods_group_name AS goodsGroupName " +
			",COALESCE(SUM(salg.sal_head_count), 0) AS headCount " +	//客数
		"FROM (" +
			"SELECT " +
				"gg1.goods_group,gg1.goods_group_name,gg1.dsp_order " +
			"FROM " +
				"(goods_group gg1 " +

//				"INNER JOIN c_hanyou_mast chm " +
//				"ON gg1.goods_group = chm.item_name " +
//				"AND gg1.company_cd = chm.company_cd " +
//				"AND chm.hanyou_cd = '" + HmConst.SALES_GROUPING_CD_GROUP_OF_SUBSIDY + "' " +  // 助成関連

			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"gg1.tenpo_group_no = tgm.tenpo_group_no " +
				"AND gg1.company_cd = /*companyCd*/ " +
				"AND tgm.office_cd = /*officeCd*/ ) " +

			"WHERE " +
				"gg1.sales_grouping_cd LIKE '" + HmConst.SALES_GROUPING_CD_GROUP_OF_SUBSIDY + "' = true " +

			"GROUP BY " +
			"gg1.goods_group, gg1.goods_group_name, gg1.dsp_order " +
		") gg " +
		"INNER JOIN(" +
			"SELECT " +
				"sag.goods_group,SUM(sal.sal_head_count) AS sal_head_count " +
			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_group sag " +
			"ON " +
				"sal.company_cd = sag.company_cd  " +
				"AND sal.sales_no = sag.sales_no  " +
				"AND sal.office_cd = sag.office_cd " +
				"AND sal.sal_term_id = sag.term_id " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
				"/*IF rangeFlg == true*/" +					// 範囲指定（月別、会計期間別）
					"AND sal.sal_open_date>=/*startdate*/ " +
					"AND sal.sal_open_date<=/*enddate*/ " +
				"--ELSE" +									// 日別
					"AND sal.sal_open_date=/*date*/ " +
				"/*END*/" +
			"GROUP BY " +
				"sag.goods_group " +
		") salg " +
		"ON " +
			"salg.goods_group = gg.goods_group " +
		"GROUP BY " +
			"gg.goods_group, gg.goods_group_name, gg.dsp_order " +
		"ORDER BY " +
			"gg.dsp_order ASC "
	)
	@Arguments( { "companyCd", "officeCd", "date", "rangeFlg", "startDate", "endDate" })
	public List<GoodsGroupForKeizDto> selectTenpoRaitenSubsidyEtcCnt(Integer companyCd, Integer officeCd, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate);


	/**
	 * 店舗別来店実績取得(柔整版カスタマイズ)
	 * @param 会社コード、店舗グループNO、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.office_cd AS thOfficeCd, " +					// 店舗CD
				"tg.tenpo_group_no AS thTenpoGroupNo, " +		// 店舗グループNo
				"o.of_name AS thTenpoGroupName, " +				// 店舗グループ名
				"tg.tenpo_group_kbn AS thTenpoGroupKbn, " +		// 店舗グループ区分
				"COALESCE(st.head_count, 0) AS thHeadCount, " +	// 総客数
				"rank() over(ORDER BY " +
					"COALESCE(st.head_count, 0) DESC, o.office_cd ASC " +
				") AS ranking_no, " +
				"o.of_sort_no AS of_sort_no " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = o.company_cd " +
				"AND tgm.office_cd = o.office_cd " +
				"AND EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgme " +
					"WHERE " +
						"tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgme.company_cd = tgm.company_cd " +
						"AND tgm.office_cd = tgme.office_cd " +
				") " +
			"INNER JOIN " +
				"tenpo_group tg " +
			"ON " +
				"tg.company_cd = tgm.company_cd " +
				"AND tg.tenpo_group_no = tgm.tenpo_group_no " +
				"AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			"LEFT JOIN ( " +
				"SELECT " +
					"s.company_cd, " +
					"s.office_cd, " +
					"COALESCE(SUM( " +
						"CASE WHEN head_count_flag " +
							"THEN s.sal_head_count " +
							"ELSE 0 " +
						"END " +
					"),0) AS head_count " + //総来店者数
				"FROM ( " +
					"SELECT " +
						"sal.company_cd, " +
						"sal.office_cd, " +
						"sal.sal_term_id, " +
						"sal.sales_no, " +
						"sal.sal_head_count, " +
						"COUNT((sad.company_cd IS NOT NULL AND rsv.company_cd IS NOT NULL) OR sctd.company_cd IS NOT NULL OR NULL) >= 1 AS head_count_flag " + //総客数フラグ
					"FROM " +
						"sales sal " +
					"LEFT JOIN " +
						"reservation rsv " +
					"ON " +
						"rsv.company_cd = sal.company_cd " +
						"AND rsv.sal_office_cd = sal.office_cd " +
						"AND rsv.sal_term_id = sal.sal_term_id " +
						"AND rsv.sales_no = sal.sales_no " +
					"LEFT JOIN " +
						"sales_details sad " +
					"ON " +
						"sad.company_cd = sal.company_cd " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sales_no = sal.sales_no " +
					"LEFT JOIN " +
						"goods_group gg " +
					"ON " +
						"sad.company_cd = gg.company_cd " +
						"AND sad.sad_goods_group = gg.goods_group " +
					"LEFT JOIN " +
						"sales_course_tickets_details sctd " +
					"ON " +
						"sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +// 利用済み区分：1(利用済み)
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"/*IF rangeFlg == true*/" +		// 範囲指定（月別、会計期間別）
							"AND sal.sal_open_date>=/*startdate*/ " +
							"AND sal.sal_open_date<=/*enddate*/ " +
						"--ELSE" +			// 日別
							"AND sal.sal_open_date=/*date*/ " +
						"/*END*/" +
					"GROUP BY " +
						"sal.company_cd, " +
						"sal.office_cd, " +
						"sal.sal_term_id, " +
						"sal.sales_no, " +
						"sal.sal_head_count " +
				") s " +
				"GROUP BY " +
					"s.company_cd, " +
					"s.office_cd " +
				"ORDER BY " +
					"s.company_cd, " +
					"s.office_cd " +
			") st " +
			"ON " +
				"st.company_cd = o.company_cd " +
				"AND st.office_cd = o.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"o.of_sort_no ASC, " +
				"o.office_cd ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "date", "rangeFlg", "startDate", "endDate", "dispCntFrom", "dispCnt" })
	public List<TenpoRaitenDto> selectTenpoRaitenForJyusei(Integer companyCd,Integer tenpoGroupNo, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate, int dispCntFrom, int dispCnt);

	/**
	 * 助成関連商品グループ売上来店者数取得
	 * @param 会社CD、店舗CD、商品グループリスト、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(
			"SELECT " + 
			"  SUM(head_count) AS head_count " + 
			"FROM " + 
			"  (SELECT " + 
			"     COALESCE(SUM(sal.sal_head_count), 0) AS head_count " + 
			"   FROM " + 
			"     sales sal " + 
			"   LEFT JOIN " + 
			"     reservation rsv " + 
			"   ON ( " + 
			"     rsv.company_cd = sal.company_cd " + 
			"   AND " + 
			"     rsv.sal_office_cd = sal.office_cd " + 
			"   AND " + 
			"     rsv.sal_term_id = sal.sal_term_id " + 
			"   AND " + 
			"     rsv.sales_no = sal.sales_no " + 
			"   ) " + 
			"   WHERE " + 
			"     sal.company_cd = /*companyCd*/ " + 
			"   AND " + 
			"     sal.office_cd  = /*officeCd*/ " + 
			"   AND " + 
			"     sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 
			"   AND " + 
			"     sal.sal_company_sales_flag = false " + 
			"   /*IF rangeFlg == true*/ " + 
			"   AND " + 
			"     sal.sal_open_date >= /*startDate*/ " + 
			"   AND " + 
			"     sal.sal_open_date <= /*endDate*/ " + 
			"   --ELSE " +									// 日別 
			"   AND " + 
			"     sal.sal_open_date  = /*date*/ " + 
			"   /*END*/ " + 
			"   AND " + 
			"     EXISTS ( " + 
			"       SELECT " + 
			"         1 " + 
			"       FROM " + 
			"         sales_group sag " + 
			"       INNER JOIN " + 
			"         rep_hmma021g0_summary_group_mapping sgm " + 
			"       ON ( " + 
			"         sgm.company_cd = sag.company_cd " + 
			"       AND " + 
			"         sgm.goods_group = sag.goods_group " + 
			"       ) " + 
			"       WHERE " + 
			"         sag.company_cd  = sal.company_cd " + 
			"       AND " + 
			"         sag.sales_no    = sal.sales_no " + 
			"       AND " + 
			"         sag.office_cd   = sal.office_cd " + 
			"       AND " + 
			"         sag.term_id     = sal.sal_term_id " + 
			"       AND " + 
			"         sgm.group_cd    = /*groupCd*/ " + 
			"     ) " + 
			"   AND " + 
			"     COALESCE(rsv.medical_detail_kbn,'') = /*medicalDetailKbn*/ " + 
			"   UNION ALL " + 
			"   SELECT " + 
			"     COALESCE(SUM(sal.sal_head_count), 0) AS head_count " + 
			"   FROM " + 
			"     sales sal " + 
			"   INNER JOIN " + 
			"     sales_group sag " + 
			"   ON ( " + 
			"     sal.company_cd = sag.company_cd " + 
			"   AND " + 
			"     sal.sales_no = sag.sales_no " + 
			"   AND " + 
			"     sal.office_cd = sag.office_cd " + 
			"   AND " + 
			"     sal.sal_term_id = sag.term_id " + 
			"   ) " + 
			"   LEFT JOIN " + 
			"     rep_hmma021g0_summary_group_mapping sgm " + 
			"   ON ( " + 
			"     sag.company_cd = sgm.company_cd " + 
			"   AND " + 
			"     sag.goods_group = sgm.goods_group " + 
			"   ) " + 
			"   WHERE " + 
			"     sal.company_cd = /*companyCd*/ " + 
			"   AND " + 
			"     sal.office_cd  = /*officeCd*/ " + 
			"   AND " + 
			"     sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 
			"   AND " + 
			"     sal.sal_company_sales_flag = false " + 
			"   /*IF rangeFlg == true*/ " + 
			"   AND " + 
			"     sal.sal_open_date >= /*startDate*/ " + 
			"   AND " + 
			"     sal.sal_open_date <= /*endDate*/ " + 
			"   --ELSE " +									// 日別 
			"   AND " + 
			"     sal.sal_open_date  = /*date*/ " + 
			"   /*END*/ " + 
			"   AND " + 
			"     sgm.group_cd = /*groupCd*/ " + 
			"   AND " + 
			"     sag.goods_group = /*goodsGroup*/ " + 
			") AS SUB "
	)
	@Arguments( { "companyCd", "officeCd", "date", "rangeFlg", "startDate", "endDate", "groupCd", "medicalDetailKbn", "goodsGroup" })
	public GoodsGroupForKeizDto selectTenpoRaitenSubItems(
			Integer companyCd, Integer officeCd, Timestamp date, boolean rangeFlg, Timestamp startDate, Timestamp endDate,
			Integer groupCd, String medicalDetailKbn, String goodsGroup);

}
