/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * 売上テーブル拡張DAO
 * @author matuda
 *
 */
@S2Dao(bean=SalesExpDto.class)
public interface SalesExpDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SalesExpDto> selectAll();

	/**
	 * 参照期間内の曜日数取得
	 * @param sdate		[必須] 参照開始日　
	 * @param edate		[必須]　参照終了日
	 * @param weekCd	[必須]　日：1　月：2　火：3　水：4　木：5　金：6　土：7
	 * @return 曜日数
	 */
	@Sql( "select weekcount( /*sdate*/ , /*edate*/, /*weekCd*/ )" )
	@Arguments( { "sdate", "edate", "weekCd" })
	public Integer selectWeekCount( Date sdate, Date edate, Integer weekCd );


//	/**
//	 * 販促ユーザーIDから会計金額取得(担当別売上で使用)
//	 * @param skey　:会社コード　集計開始時間　集計終了時間
//	 * @param haUserId　：販促ユーザーＩＤ		[任意]　null OR '': 担当未登録の会員OR会員以外の売上
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS salGroupCountSum," +
//				"COALESCE( SUM ( sal.sal_head_count ) ,0) AS salHeadCountSum, " +
//				"CASE WHEN COALESCE(SUM(sal.sal_head_count ),0) != 0 THEN " +
//// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
////					"CAST(COALESCE(SUM(sal.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
//					"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
//				"ELSE " +
//					"0 " +
//				"END AS salTotalPerHeadCnt, " +
//				"/*IF skey.firstAndRepeaterFlg*/" +
//				"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) ,0) AS salFirstHeadCountSum, " +
//				"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) ,0) AS salRepeaterHeadCountSum, " +
//				"/*END*/ " +
//				"/*IF skey.nominateFlg*/" +
//				"COALESCE( SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) ,0) AS salNominateCountSum, " +
//				"/*END*/ " +
//// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
////				"COALESCE( SUM( sal.sal_total ) ,0) AS salTotalSum " +
//				"COALESCE( SUM( sal.sal_sale_proceeds ) ,0) AS salTotalSum " +
//			"FROM ( " +
//				"SELECT " +
//					"sal1.* " +
//					"/*IF skey.firstAndRepeaterFlg*/" +
//					", " +
//					"COALESCE( ( " +
//						"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
//							"CASE " +
//								"WHEN " +
//									"salp.company_cd = sal1.company_cd " +
//									"AND salp.office_cd = sal1.office_cd " +
//									"AND salp.sales_no = sal1.sales_no " +
//								"THEN true " +
//								"ELSE false " +
//							"END " +
//						"FROM " +
//							"sales salp " +
//						"WHERE " +
//							"salp.company_cd = /*skey.schCompanyCd*/ " +
//							"AND salp.office_cd = sal1.office_cd " +
//							"AND salp.sal_returned_flg = sal1.sal_returned_flg " +
//							"AND sal1.sal_kaiin_no IS NOT NULL " +
//							"AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
//						"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
//					") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
//					"/*END*/ " +
//				"FROM " +
//					"sales sal1 " +
//
//// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
//				"INNER JOIN " +
//					"( " +
//						// 売上
//						"SELECT " +
//							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//						"FROM sales sa " +
//						"INNER JOIN sales_details sd " +
//							"ON sd.company_cd = sa.company_cd " +
//							"AND sd.office_cd = sa.office_cd " +
//							"AND sd.sad_term_id = sa.sal_term_id " +
//							"AND sd.sales_no = sa.sales_no " +
//						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//
//						"UNION " +
//
//						// コースチケット利用
//						"SELECT " +
//							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//						"FROM sales sa " +
//						"INNER JOIN sales_course_tickets_details sctd " +
//							"ON sctd.company_cd = sa.company_cd " +
//							"AND sctd.used_office_cd = sa.office_cd " +
//							"AND sctd.used_term_id = sa.sal_term_id " +
//							"AND sctd.used_sales_no = sa.sales_no " +
//							"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
//						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//					") sad " +
//						"ON sad.company_cd = sal1.company_cd " +
//						"AND sad.office_cd = sal1.office_cd " +
//						"AND sad.sal_term_id = sal1.sal_term_id " +
//						"AND sad.sales_no = sal1.sales_no " +
//
//				"WHERE " +
//					"sal1.company_cd = /*skey.schCompanyCd*/ " +
//					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
////// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
////					"AND sal1.sal_head_count <> 0 "+
//					"AND /*IF haUserId != null && haUserId !=''*/ sal1.sal_ha_user_id = /*haUserId*/  " +
//					"-- ELSE sal1.sal_ha_user_id IS NULL /*END*/ " +
//					"/*IF skey.schOfficeCd!=null*/ AND sal1.office_cd = /*skey.schOfficeCd*//*END*/ " +
//					"/*IF skey.weekCd != null*/AND sal1.sal_week_cd = /*skey.weekCd*//*END*/ " +
//					"/*IF skey.timely != null*/AND TO_CHAR( sal1.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
//					"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
//					"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
//					"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
//					"/*IF skey.startOpenDate != null*/AND sal1.sal_open_date >= /*skey.startOpenDate*//*END*/ " +
//					"/*IF skey.endOpenDate != null*/AND sal1.sal_open_date <= /*skey.endOpenDate*//*END*/ " +
//					"/*IF skey.startTimestamp != null*/AND sal1.sal_sales_date >= /*skey.startTimestamp*//*END*/ " +
//					"/*IF skey.endTimestamp != null*/AND sal1.sal_sales_date < /*skey.endTimestamp*//*END*/ " +
//			") sal "
//			)
//	@Arguments( { "skey", "haUserId" })
//	public SalesExpDto selectSumBySkeyHaUserId( SalesSKey skey, String haUserId );


	/**
	 * 商品IDから割引後売上合計金額取得(商品別売上で使用)
	 * ※saleテーブルの会計時合計からの割引は反映不可
	 * @param skey　:会社コード　集計開始時間　集計終了時間
	 * @param gdsGoodsId　：商品ＩＤ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
				"CAST( SUM ( sd.sad_amount ) AS DEC ) / /*skey.schAveCount*/ AS sadAmountAve, /*END*/ " +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ " +
// sad_goods_total は 会計割引が考慮されていない金額であるため sad_sale_proceeds を使用する。
//				"CAST( SUM ( sd.sad_goods_total ) AS DEC ) / /*skey.schAveCount*/ AS salTotalAve, /*END*/ " +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"CAST( (COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sd.consumption_tax ), 0 ) ) AS DEC )  / /*skey.schAveCount*/ AS salTotalAve, " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"CAST( SUM ( sd.sad_sale_proceeds ) AS DEC ) / /*skey.schAveCount*/ AS salTotalAve, " +
					"/*END*/" +
				"/*END*/ " +
				"SUM ( sd.sad_amount ) AS sadAmountSum, " +
//				"SUM( sd.sad_goods_total ) AS salTotalSum " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sd.consumption_tax ), 0 ) AS salTotalSum " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) AS salTotalSum " +
				"/*END*/" +
			"FROM " +
				"( SELECT * " +
				  "/*IF under9 ==  true*/FROM sales/*skey.schCompanyCd*/ /*END*/" +
				  "/*IF under9 == false*/FROM sales                      /*END*/" +
				  "WHERE " +
					"company_cd = /*skey.schCompanyCd*/ " +
					"AND office_cd = /*skey.schOfficeCd*/ " +
					"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal_head_count <> 0 "+
					"/*IF skey.schSalConsumerKbn != null*/ AND sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/ " +
					"/*IF skey.weekCd != null*/AND sal_week_cd = /*skey.weekCd*//*END*/ " +
					"/*IF skey.timely != null*/AND TO_CHAR( sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
					"/*IF skey.schOpenDate != null*/ AND sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
					"/*IF skey.schOpenMonth != null*/ AND tochar( sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
					"/*IF skey.schOpenYear != null*/ AND tochar( sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
					"/*IF skey.startOpenDate != null*/AND sal_open_date >= /*skey.startOpenDate*//*END*/ " +
					"/*IF skey.endOpenDate != null*/AND sal_open_date <= /*skey.endOpenDate*//*END*/ " +
					"/*IF skey.startTimestamp != null*/AND sal_sales_date >= /*skey.startTimestamp*//*END*/ " +
					"/*IF skey.endTimestamp != null*/AND sal_sales_date <= /*skey.endTimestamp*//*END*/ " +
				") sal " +
			"INNER JOIN " +
				"( SELECT sd.*, " +
				    "sdt.consumption_tax " +
				  "FROM sales_details sd " +
				  "LEFT OUTER JOIN " +
				  	"sales_details_tax sdt " +
				  "ON " +
				  	"sdt.company_cd = sd.company_cd " +
				  	"AND sdt.office_cd = sd.office_cd " +
				  	"AND sdt.term_id = sd.sad_term_id " +
				  	"AND sdt.sales_no = sd.sales_no " +
				  	"AND sdt.sales_details_no = sd.sales_details_no " +
				  "WHERE " +
					"sd.company_cd = /*skey.schCompanyCd*/ " +
					"AND sd.office_cd = /*skey.schOfficeCd*/ " +
					"AND sd.sad_goods_id = /*gdsGoodsId*/ " +
					"/*IF skey.startOpenDate != null*/AND sd.sad_open_date >= /*skey.startOpenDate*//*END*/ " +
					"/*IF skey.endOpenDate != null*/AND sd.sad_open_date <= /*skey.endOpenDate*//*END*/ " +
				") sd " +
			"ON " +
				"sal.company_cd = sd.company_cd " +
			"AND " +
				"sal.sales_no = sd.sales_no " +
			"AND " +
				"sal.office_cd = sd.office_cd " +
			"AND " +
				"sal.sal_term_id = sd.sad_term_id "
			)
	@Arguments( { "skey", "gdsGoodsId", "under9" })
	public SalesExpDto selectSumBySkeyGoodsId( SalesSKey skey, String gdsGoodsId, boolean under9 );

	/**
	 * 商品IDから割引後売上合計金額取得(商品別売上詳細で使用)
	 * ※saleテーブルの会計時合計からの割引は反映不可
	 * @param skey　:会社コード　集計開始時間　集計終了時間		[必須]
	 * @param gdsGoodsId	：商品ＩＤ						[必須]
	 * @param consumerKbn　：消費者種別						[任意]　null OR '': 生年月日未登録の会員
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM( sd.sad_amount ) AS sadAmountSum, " +
// sad_goods_total は 会計割引が考慮されていない金額であるため sad_sale_proceeds を使用する。
//				"SUM( sd.sad_goods_total ) AS salTotalSum " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sd.consumption_tax ), 0 ) AS salTotalSum " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"SUM( sd.sad_sale_proceeds ) AS salTotalSum " +
				"/*END*/" +
			"FROM " +
				"( SELECT * " +
				  "/*IF under9 ==  true*/FROM sales/*skey.schCompanyCd*/ /*END*/" +
				  "/*IF under9 == false*/FROM sales                      /*END*/" +
				  "WHERE " +
					"company_cd = /*skey.schCompanyCd*/ " +
					"AND office_cd = /*skey.schOfficeCd*/ " +
					"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal_head_count <> 0 "+
					"AND /*IF consumerKbn != null && consumerKbn !='' */ sal_consumer_kbn = /*consumerKbn*/'02' " +
					"-- ELSE ( sal_consumer_kbn IS NULL OR sal_consumer_kbn = '' ) /*END*/" +
					"/*IF skey.schOpenDate != null*/ AND sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
					"/*IF skey.schOpenMonth != null*/ AND tochar( sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
					"/*IF skey.schOpenYear != null*/ AND tochar( sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
					"/*IF skey.startOpenDate != null*/AND sal_open_date >= /*skey.startOpenDate*//*END*/ " +
					"/*IF skey.endOpenDate != null*/AND sal_open_date <= /*skey.endOpenDate*//*END*/ " +
					"/*IF skey.startTimestamp != null*/ AND sal_sales_date >= /*skey.startTimestamp*/ /*END*/ " +
					"/*IF skey.endTimestamp != null*/ AND sal_sales_date < /*skey.endTimestamp*/ /*END*/ " +
				") sal " +
			"INNER JOIN " +
				"( SELECT sd.*, " +
					"sdt.consumption_tax " +
				  "FROM sales_details sd " +
				  "LEFT OUTER JOIN " +
				  	"sales_details_tax sdt " +
				  "ON " +
				  	"sdt.company_cd = sd.company_cd " +
				  	"AND sdt.office_cd = sd.office_cd " +
				  	"AND sdt.term_id = sd.sad_term_id " +
				  	"AND sdt.sales_no = sd.sales_no " +
				  	"AND sdt.sales_details_no = sd.sales_details_no " +
				  "WHERE " +
					"sd.company_cd = /*skey.schCompanyCd*/ " +
					"AND sd.office_cd = /*skey.schOfficeCd*/ " +
					"AND sd.sad_goods_id = /*gdsGoodsId*/ " +
//当日分を除いていたが意味不明なのでコメントアウト
//			        "AND sd.sad_open_date != current_date " + //当日は含めない
				") sd " +
			"ON " +
				"sal.company_cd = sd.company_cd " +
			"AND " +
				"sal.sales_no = sd.sales_no " +
			"AND " +
				"sal.office_cd = sd.office_cd " +
			"AND " +
				"sal.sal_term_id = sd.sad_term_id "
			)
	@Arguments( { "skey", "gdsGoodsId","consumerKbn", "under9" })
	public SalesExpDto selectSumBySkeyGoodsIdConsumerKbn( SalesSKey skey, String gdsGoodsId, String consumerKbn, boolean under9 );

//	/**
//	 * 担当コードから割引後売上合計金額取得（担当別詳細で使用)
//	 * @param skey　:会社コード　集計開始時間　集計終了時間		[必須]
//	 * @param tantouCd		：担当者コード						[任意]　null OR '': 担当未登録の会員OR会員以外の売上
//	 * @param consumerKbn　：消費者種別							[任意]　null OR '': 生年月日未登録の会員
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS salGroupCountSum," +
//				"SUM( sal.sal_head_count ) AS salHeadCountSum, " +
//// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
////				"SUM( sal.sal_total ) AS salTotalSum, " +
//				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
//					"COALESCE( SUM( sal.sal_sale_proceeds ), 0 ) - COALESCE( SUM( sal.sal_consumption_tax ), 0 ) AS salTotalSum, " +
//				"/*END*/" +
//				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
//					"SUM( sal.sal_sale_proceeds ) AS salTotalSum, " +
//				"/*END*/" +
//				"CASE WHEN COALESCE(SUM(sal.sal_head_count ),0) != 0 THEN " +
////					"CAST(COALESCE(SUM(sal.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
//					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
//						"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
//					"/*END*/" +
//					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
//						"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
//					"/*END*/" +
//				"ELSE " +
//					"0 " +
//				"END AS salTotalPerHeadCnt " +
//				"/*IF skey.firstAndRepeaterFlg*/" +
//				", " +
//				"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) ,0) AS salFirstHeadCountSum, " +
//				"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) ,0) AS salRepeaterHeadCountSum " +
//				"/*END*/" +
//			"FROM ( " +
//				"SELECT " +
//					"sal1.* " +
//					"/*IF skey.firstAndRepeaterFlg*/" +
//					", " +
//					"COALESCE( ( " +
//						"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
//							"CASE " +
//								"WHEN " +
//									"salp.company_cd = sal1.company_cd " +
//									"AND salp.office_cd = sal1.office_cd " +
//									"AND salp.sales_no = sal1.sales_no " +
//								"THEN true " +
//								"ELSE false " +
//							"END " +
//						"FROM " +
//							"sales salp " +
//						"WHERE " +
//							"salp.company_cd = /*skey.schCompanyCd*/ " +
//							"AND salp.office_cd = sal1.office_cd " +
//							"AND salp.sal_returned_flg = sal1.sal_returned_flg " +
//							"AND sal1.sal_kaiin_no IS NOT NULL " +
//							"AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
//						"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
//					") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
//					"/*END*/" +
//				"FROM sales sal1 " +
//
//// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
//				"INNER JOIN " +
//					"( " +
//						// 売上
//						"SELECT " +
//							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//						"FROM sales sa " +
//						"INNER JOIN sales_details sd " +
//							"ON sd.company_cd = sa.company_cd " +
//							"AND sd.office_cd = sa.office_cd " +
//							"AND sd.sad_term_id = sa.sal_term_id " +
//							"AND sd.sales_no = sa.sales_no " +
//						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//
//						"UNION " +
//
//						// コースチケット利用
//						"SELECT " +
//							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//						"FROM sales sa " +
//						"INNER JOIN sales_course_tickets_details sctd " +
//							"ON sctd.company_cd = sa.company_cd " +
//							"AND sctd.used_office_cd = sa.office_cd " +
//							"AND sctd.used_term_id = sa.sal_term_id " +
//							"AND sctd.used_sales_no = sa.sales_no " +
//							"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
//						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
//					") sad " +
//						"ON sad.company_cd = sal1.company_cd " +
//						"AND sad.office_cd = sal1.office_cd " +
//						"AND sad.sal_term_id = sal1.sal_term_id " +
//						"AND sad.sales_no = sal1.sales_no " +
//
//				"/*BEGIN*/ " +
//				"WHERE " +
//					"sal1.company_cd = /*skey.schCompanyCd*/ " +
//					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
////// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
////					"AND sal1.sal_head_count <> 0 "+
//					"AND /*IF tantouCd != null && tantouCd !=\"\" */ sal1.sal_ha_user_id = /*tantouCd*/  " +
//					"-- ELSE ( sal1.sal_ha_user_id IS NULL OR sal1.sal_ha_user_id = '' ) /*END*/ " +
//					"AND /*IF consumerKbn != null && consumerKbn !=\"\" */ sal1.sal_consumer_kbn = /*consumerKbn*/'02' " +
//					"-- ELSE ( sal1.sal_consumer_kbn IS NULL OR sal1.sal_consumer_kbn = '' ) /*END*/" +
//					"/*IF skey.schOfficeCd != null*/ AND sal1.office_cd = /*skey.schOfficeCd*//*END*/ " +
//					"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
//					"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
//					"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
//					"/*IF skey.startOpenDate != null*/AND sal1.sal_open_date >= /*skey.startOpenDate*//*END*/ " +
//					"/*IF skey.endOpenDate != null*/AND sal1.sal_open_date <= /*skey.endOpenDate*//*END*/ " +
//					"/*IF skey.startTimestamp != null*/ AND sal1.sal_sales_date >= /*skey.startTimestamp*/ /*END*/ " +
//					"/*IF skey.endTimestamp != null*/ AND sal1.sal_sales_date < /*skey.endTimestamp*/ /*END*/ " +
//				"/*END*/ " +
//			") sal "
//			)
//	@Arguments( { "skey", "tantouCd", "consumerKbn" })
//	public SalesExpDto selectSumBySkeyTantouCdConsumerKbn( SalesSKey skey, String tantouCd, String consumerKbn );

	/**
	 * 割引後売上合計金額取得（客層別売上で使用)
	 * @param skey　:会社コード　集計開始時間　集計終了時間		[必須]
	 * @param consumerKbn　：消費者種別							[任意]　null OR '': 生年月日未登録の会員
	 * @return
	 */
	@Sql(
		"SELECT " +
			"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS salGroupCountSum," +
			"SUM( sal.sal_head_count ) AS salHeadCountSum, " +
			"/*IF skey.firstAndRepeaterFlg*/" +
			"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) ,0) AS salFirstHeadCountSum, " +
			"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) ,0) AS salRepeaterHeadCountSum, " +
			"/*END*/ " +
			"/*IF skey.nominateFlg*/" +
			"COALESCE( SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) ,0) AS salNominateCountSum, " +
			"/*END*/ " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//			"SUM( sal.sal_total ) AS salTotalSum, " +
			"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
				"COALESCE( SUM( sal.sal_sale_proceeds ), 0 ) - COALESCE( SUM( sal.sal_consumption_tax ), 0 ) AS salTotalSum, " +
			"/*END*/" +
			"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
				"SUM( sal.sal_sale_proceeds ) AS salTotalSum, " +
			"/*END*/" +
			"CASE WHEN COALESCE(SUM(sal.sal_head_count ),0) != 0 THEN " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//			"CAST(COALESCE(SUM(sal.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
			"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
				"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
			"/*END*/" +
			"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
				"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
			"/*END*/" +
			"ELSE " +
				"0 " +
			"END AS salTotalPerHeadCnt " +
		"FROM ( " +
			"SELECT " +
				"sal1.* " +
				"/*IF skey.firstAndRepeaterFlg*/" +
				", " +
				"COALESCE( ( " +
					"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
						"CASE WHEN " +
							"salp.company_cd = /*skey.schCompanyCd*/ " +
							"AND salp.office_cd = sal1.office_cd " +
							"AND salp.sales_no = sal1.sales_no " +
						"THEN true " +
						"ELSE false " +
						"END " +
					"FROM " +
						"/*IF under9 ==  true*/sales/*skey.schCompanyCd*/ salp /*END*/" +
						"/*IF under9 == false*/sales                      salp /*END*/" +
					"WHERE " +
						"salp.company_cd = /*skey.schCompanyCd*/ " +
						"AND salp.company_cd = sal1.company_cd " +
						"AND salp.office_cd = sal1.office_cd " +
						"AND salp.sal_returned_flg = sal1.sal_returned_flg " +
						"AND sal1.sal_kaiin_no IS NOT NULL " +
						"AND salp.sal_kaiin_no = sal1.sal_kaiin_no " +
					"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
				") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
				"/*END*/ " +
			"FROM " +
				"sales sal1 " +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
			"INNER JOIN " +
				"( " +
					// 売上
					"SELECT " +
						"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					"/*IF under9 ==  true*/FROM sales/*skey.schCompanyCd*/ sa /*END*/" +
					"/*IF under9 == false*/FROM sales                      sa /*END*/" +
					"INNER JOIN sales_details sd " +
						"ON sd.company_cd = sa.company_cd " +
						"AND sd.office_cd = sa.office_cd " +
						"AND sd.sad_term_id = sa.sal_term_id " +
						"AND sd.sales_no = sa.sales_no " +
					"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

					"UNION " +

					// コースチケット利用
					"SELECT " +
						"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					"/*IF under9 ==  true*/FROM sales/*skey.schCompanyCd*/ sa /*END*/" +
					"/*IF under9 == false*/FROM sales                      sa /*END*/" +
					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sa.company_cd " +
						"AND sctd.used_office_cd = sa.office_cd " +
						"AND sctd.used_term_id = sa.sal_term_id " +
						"AND sctd.used_sales_no = sa.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

					"UNION " +
					// 月額チケット利用
					"SELECT " +
						"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					"/*IF under9 ==  true*/FROM sales/*skey.schCompanyCd*/ sa /*END*/" +
					"/*IF under9 == false*/FROM sales                      sa /*END*/" +
					"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
						"ON smmft.company_cd = sa.company_cd " +
						"AND smmft.used_office_cd = sa.office_cd " +
						"AND smmft.used_term_id = sa.sal_term_id " +
						"AND smmft.used_sales_no = sa.sales_no " +
						"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)	
					"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
				") sad " +
					"ON sad.company_cd = sal1.company_cd " +
					"AND sad.office_cd = sal1.office_cd " +
					"AND sad.sal_term_id = sal1.sal_term_id " +
					"AND sad.sales_no = sal1.sales_no " +

			"WHERE " +
				"sal1.company_cd = /*skey.schCompanyCd*/ " +
				"AND " +
				"sal1.office_cd = /*skey.schOfficeCd*/ " +
				"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//				"AND sal1.sal_head_count <> 0 "+
				"AND /*IF consumerKbn != null && consumerKbn !='' */ sal1.sal_consumer_kbn = /*consumerKbn*/'02' " +
				"-- ELSE ( sal1.sal_consumer_kbn IS NULL OR sal1.sal_consumer_kbn = '' ) /*END*/" +
				"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
				"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
				"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
				"/*IF skey.startOpenDate != null*/AND sal1.sal_open_date >= /*skey.startOpenDate*//*END*/ " +
				"/*IF skey.endOpenDate != null*/AND sal1.sal_open_date <= /*skey.endOpenDate*//*END*/ " +
				"/*IF skey.startTimestamp != null*/ AND sal1.sal_sales_date >= /*skey.startTimestamp*/ /*END*/ " +
				"/*IF skey.endTimestamp != null*/ AND sal1.sal_sales_date < /*skey.endTimestamp*/ /*END*/ " +
				"/*IF skey.schSalKyaTantouCd != null*/ AND sal1.sal_ha_user_id = /*skey.schSalKyaTantouCd*//*END*/" +
		") sal "
		)
	@Arguments( { "skey","consumerKbn","under9" })
	public SalesExpDto selectSumBySkeyConsumerKbn( SalesSKey skey, String consumerKbn, boolean under9 );

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param salesNo
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "officeCd", "salTermId", "salesNo", "cutSalHuNameSize", "cutKyaNameSize" })
	public SalesExpDto selectById(Integer companyCd, Integer officeCd, String salTermId, Integer salesNo,int cutSalHuNameSize, int cutKyaNameSize );

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"skey"})
	public int selCntBySchKey(SalesSKey skey);

	/**
	 * 検索キー項目によるデータ取得
	 * @return
	 */
	@SqlFile
	@Arguments( { "skey", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesExpDto> selPageBySchKey(SalesSKey skey, String sortType, int dispCntFrom, int dispCnt);



	/**
	 * 検索キー項目による集計データ取得
	 * @return SalesExpDto
	 */
	@Sql(
			"SELECT " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//				"COALESCE( SUM( sal.sal_total ), 0 ) AS salTotalSum, " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"COALESCE( SUM( sal.sal_sale_proceeds ), 0 ) - COALESCE( SUM( sal.sal_consumption_tax ), 0 ) AS salTotalSum, " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"COALESCE( SUM( sal.sal_sale_proceeds ), 0 ) AS salTotalSum, " +
				"/*END*/" +
				"COALESCE( COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ), 0 ) AS salGroupCountSum, " +
				"COALESCE( SUM( sal.sal_head_count ), 0 ) AS salHeadCountSum, " +
				"CASE WHEN COALESCE(SUM(sal.sal_head_count ),0) != 0 THEN " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"CAST(COALESCE(SUM(sal.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal) " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal) " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal) " +
				"/*END*/" +
				"ELSE " +
					"0 " +
				"END AS salTotalPerHeadCnt " +
				"/*IF skey.firstAndRepeaterFlg*/" +
				", " +
				"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) ,0) AS salFirstHeadCountSum, " +
				"COALESCE( SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) ,0) AS salRepeaterHeadCountSum " +
				"/*END*/" +
			"FROM ( " +
// #5422 新規／リピート判定見直し
				"SELECT " +
					"sal1.sal_sale_proceeds,sal1.sal_consumption_tax,sal1.office_cd,sal1.sal_term_id,sal1.sal_group_no,sal1.sal_head_count " +
					"/*IF skey.firstAndRepeaterFlg*/" +
					//新規売上true、リピーター売上false、非会員売上nullとなる
					",case when coalesce(sal1.sal_office_visit_cnt, 0) <= 1 then true else false end as first_visit_flg " +
					"/*END*/" +
				"FROM sales sal1 " +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
				"INNER JOIN " +
					"( " +
						// 売上
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales sa " +
						"INNER JOIN sales_details sd " +
							"ON sd.company_cd = sa.company_cd " +
							"AND sd.office_cd = sa.office_cd " +
							"AND sd.sad_term_id = sa.sal_term_id " +
							"AND sd.sales_no = sa.sales_no " +
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

						"UNION " +

						// コースチケット利用
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales sa " +
						"INNER JOIN sales_course_tickets_details sctd " +
							"ON sctd.company_cd = sa.company_cd " +
							"AND sctd.used_office_cd = sa.office_cd " +
							"AND sctd.used_term_id = sa.sal_term_id " +
							"AND sctd.used_sales_no = sa.sales_no " +
							"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						
						//Monthly membership ticket use
						"UNION " +
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales sa " +
						"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
							"ON smmft.company_cd = sa.company_cd " +
							"AND smmft.used_office_cd = sa.office_cd " +
							"AND smmft.used_term_id = sa.sal_term_id " +
							"AND smmft.used_sales_no = sa.sales_no " +
							"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						
					") sad " +
						"ON sad.company_cd = sal1.company_cd " +
						"AND sad.office_cd = sal1.office_cd " +
						"AND sad.sal_term_id = sal1.sal_term_id " +
						"AND sad.sales_no = sal1.sales_no " +

				"/*BEGIN*/ " +
				"WHERE " +
				"/*IF skey.schCompanyCd!=null*/(sal1.company_cd = /*skey.schCompanyCd*/'53')/*END*/ " +
				"/*IF skey.schOfficeCd!=null*/ AND (sal1.office_cd = /*skey.schOfficeCd*/'23')/*END*/ " +
				"/*IF skey.timely!=null*/ AND (tochar(sal1.sal_sales_date, 'HH24') = /*skey.timely*/)/*END*/ " +
				"/*IF skey.startTimestamp!=null*/ AND (sal1.sal_sales_date >= /*skey.startTimestamp*/)/*END*/ " +
				"/*IF skey.endTimestamp!=null*/ AND (sal1.sal_sales_date < /*skey.endTimestamp*/)/*END*/ " +
				"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
				"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/  " +
				"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/  " +
				"/*IF skey.startOpenDate != null*/ AND sal1.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
				"/*IF skey.endOpenDate != null*/ AND sal1.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
				"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//				"AND sal1.sal_head_count <> 0 "+
				"/*END*/ " +
			") sal "
	)
	@Arguments( {"skey"})
	public SalesExpDto selSumBySchKey( SalesSKey skey );

	/**
	 * 初回売上日時取得
	 */
	@Sql(
//			"SELECT " +
//				"MIN(s.sal_sales_date) " +
//			"FROM " +
//			//	"sales/*companyCd*/ s " +
//			//	TODO: ↓PostgeSQL 9.5
//				"sales s " +
//			"WHERE " +
//				"s.company_cd = /*companyCd*/ " +
////			"AND " +
////				"s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "';"
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//			"AND " +
//				"s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//			"AND " +
//				"sal_head_count <> 0 ;"
			"SELECT min_sal_sales_date FROM company WHERE company_cd = /*companyCd*/;"
			)
	@Arguments( { "companyCd" } )
	public Timestamp selectBySalSalesDateFirst( Integer companyCd );

	/**
	 * 検索キー項目によるデータ取得(商品コード)
	 * @return
	 */
	@Sql( "SELECT " +
			"/*IF skey.cutSalHuNameSize>0*/CASE WHEN /*skey.cutSalHuNameSize*/10 < CHAR_LENGTH( hu.ha_user_name ) THEN SUBSTR( hu.ha_user_name,1,/*skey.cutSalHuNameSize*/10) || '...' ELSE hu.ha_user_name END AS selCutHaUserNameDsp,/*END*/ " +
			"/*IF skey.cutKyaNameSize>0*/CASE WHEN /*skey.cutKyaNameSize*/10 < CHAR_LENGTH( case when kya.kya_name is not null then kya.kya_name else sal.sal_kya_name end ) " +
			"THEN SUBSTR( case when kya.kya_name is not null then kya.kya_name else sal.sal_kya_name end,1,/*skey.cutKyaNameSize*/10) || '...' ELSE " +
			"case when kya.kya_name is not null then kya.kya_name else sal.sal_kya_name end END AS selCutKyaNameDsp,/*END*/ " +
			"hu.ha_user_name AS salHaUserName, " +
			"case when kya.kya_name is not null then kya.kya_name else sal.sal_kya_name end AS salKyaName, " +
			"kya.kokyaku_cd AS kokyakuCd, " +
			"kya.kya_kbn AS kyaKbn, " +
			"SUM( sd.sad_amount ) AS sadAmountSum, " +
// sad_goods_total は 会計割引が考慮されていない金額であるため sad_sale_proceeds を使用する。
//			"SUM( sd.sad_goods_total ) AS salTotalSum, " +
			"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
				"COALESCE( SUM( sd.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sdt.consumption_tax ), 0 ) AS salTotalSum, " +
			"/*END*/" +
			"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
				"SUM( sd.sad_sale_proceeds ) AS salTotalSum, " +
			"/*END*/" +
			"sal.sales_no," +
			"sal.sal_sales_date," +
			"sal.sal_kaiin_no, " +
			"sal.company_cd, " +
			"sal.office_cd, " +
			"sal.sal_term_id " +
		"FROM " +
			"/*IF under9 ==  true*/sales/*skey.schCompanyCd*/ sal /*END*/" +
			"/*IF under9 == false*/sales                      sal /*END*/" +
			"INNER JOIN sales_details sd ON sal.company_cd = sd.company_cd AND sal.sales_no = sd.sales_no AND sal.office_cd = sd.office_cd AND sal.sal_term_id = sd.sad_term_id " +
			"LEFT OUTER JOIN kokyaku kya ON sal.company_cd = kya.company_cd AND sal.sal_kaiin_no = kya.kya_kaiin_no " +
			"LEFT OUTER JOIN hansoku_user hu ON sal.company_cd = hu.company_cd AND sal.sal_ha_user_id = hu.ha_user_id " +
			"LEFT OUTER JOIN " +
				"sales_details_tax sdt " +
			"ON " +
				"sdt.company_cd = sd.company_cd " +
				"AND sdt.company_cd = sd.company_cd " +
				"AND sdt.office_cd = sd.office_cd " +
				"AND sdt.term_id = sd.sad_term_id " +
				"AND sdt.sales_no = sd.sales_no " +
				"AND sdt.sales_details_no = sd.sales_details_no " +
		"WHERE " +
			"sal.company_cd = /*skey.schCompanyCd*/ " +
			"AND sal.office_cd = /*skey.schOfficeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//			"AND sal.sal_head_count <> 0 "+
			"AND sd.sad_goods_id = /*gdsGoodsId*/ " +
			"/*IF skey.schOpenDate != null*/ AND sal.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
			"/*IF skey.weekCd != null*/AND sal.sal_week_cd = /*skey.weekCd*//*END*/ " +
			"/*IF skey.timely != null*/AND TO_CHAR( sal.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
			"/*IF skey.startTimestamp != null*/AND sal.sal_sales_date >= /*skey.startTimestamp*//*END*/ " +
			"/*IF skey.endTimestamp != null*/AND sal.sal_sales_date < /*skey.endTimestamp*//*END*/ " +
		"GROUP BY " +
			"hu.ha_user_name,kya.kya_name,kya.kokyaku_cd,kya.kya_kbn,sal.sales_no,sal.sal_sales_date,sal.sal_kaiin_no,sal.sal_kya_name," +
			"sal.company_cd,sal.office_cd,sal.sal_term_id " +
		"ORDER BY " +
			"sal.sal_sales_date ASC, sal.sales_no ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ "
			)
	@Arguments( { "skey", "gdsGoodsId", "sortType", "dispCntFrom", "dispCnt", "under9" })
	public List<SalesExpDto> selPageBySchKeyGoodsId(SalesSKey skey, String gdsGoodsId, String sortType, int dispCntFrom, int dispCnt, boolean under9);

	/**
	 * 会計集計
	 * @param skey　[必須]会社コード,オフィスコード
	 * @return 組数（会計数）　人数合計　会計金額合計
	 */
	@Sql(
			"SELECT " +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ CAST( COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS DEC )/ /*skey.schAveCount*/ AS salGroupCountAve, /*END*/ " +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ CAST( SUM( sal.sal_head_count ) AS DEC )/ /*skey.schAveCount*/ AS salHeadCountAve, /*END*/ " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ CAST( SUM( sal.sal_total ) AS DEC )/ /*skey.schAveCount*/ AS salTotalAve, /*END*/ " +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/" +
					"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
						"(CAST(COALESCE(SUM( sal.sal_sale_proceeds ),0) AS DEC ) - CAST(COALESCE(SUM( sal.sal_consumption_tax ),0) AS DEC )) / /*skey.schAveCount*/ AS salTotalAve, " +
					"/*END*/" +
					"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
						"CAST( SUM( sal.sal_sale_proceeds ) AS DEC ) / /*skey.schAveCount*/ AS salTotalAve, " +
					"/*END*/" +
				"/*END*/ " +
				"CASE WHEN COALESCE(SUM(sal.sal_head_count ),0) <> 0 THEN " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//					"CAST(COALESCE(SUM(sal.sal_total),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"(CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) - CAST(COALESCE(SUM(sal.sal_consumption_tax),0) AS decimal)) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"CAST(COALESCE(SUM(sal.sal_sale_proceeds),0) AS decimal) / CAST(COALESCE(SUM(sal.sal_head_count ),0) AS decimal)  " +
				"/*END*/" +
				"ELSE " +
					"0 " +
				"END AS salTotalPerHeadCnt, " +
				"/*IF skey.firstAndRepeaterFlg*/" +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ CAST( SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS DEC )/ /*skey.schAveCount*/ AS salFirstHeadCountAve, /*END*/ " +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ CAST( SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) AS DEC )/ /*skey.schAveCount*/ AS salRepeaterHeadCountAve, /*END*/ " +
				"SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS salFirstHeadCountSum, " +
				"SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) AS salRepeaterHeadCountSum, " +
				"/*END*/ " +
				"/*IF skey.nominateFlg*/" +
				"/*IF skey.schAveCount != null && skey.schAveCount != 0*/ CAST( SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS DEC )/ /*skey.schAveCount*/ AS salNominateCountAve, /*END*/ " +
				"SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS salNominateCountSum, " +
				"/*END*/ " +
				"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS salGroupCountSum," +
				"SUM( sal.sal_head_count ) AS salHeadCountSum, " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//				"SUM( sal.sal_total ) AS salTotalSum " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"COALESCE(SUM( sal.sal_sale_proceeds),0) - COALESCE(SUM( sal.sal_consumption_tax ),0) AS salTotalSum " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"SUM( sal.sal_sale_proceeds ) AS salTotalSum " +
				"/*END*/" +
			"FROM ( " +
// #5422 新規／リピート判定見直し
				"SELECT " +
					"sal1.sal_sale_proceeds,sal1.sal_consumption_tax,sal1.office_cd,sal1.sal_term_id,sal1.sal_group_no,sal1.sal_head_count " +
					"/*IF skey.firstAndRepeaterFlg*/" +
					//新規売上true、リピーター売上false、非会員売上nullとなる
					",case when coalesce(sal1.sal_office_visit_cnt, 0) <= 1 then true else false end as first_visit_flg " +
					"/*END*/" +
				"FROM " +
					"/*IF under9 ==  true*/sales/*skey.schCompanyCd*/ sal1 /*END*/" +
					"/*IF under9 == false*/sales                      sal1 /*END*/" +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品)
				"INNER JOIN " +
					"( " +
						// 売上
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales sa " +
						"INNER JOIN sales_details sd " +
							"ON sd.company_cd = sa.company_cd " +
							"AND sd.office_cd = sa.office_cd " +
							"AND sd.sad_term_id = sa.sal_term_id " +
							"AND sd.sales_no = sa.sales_no " +
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +

						"UNION " +

						// コースチケット利用
						"SELECT " +
							"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
						"FROM sales sa " +
						"INNER JOIN sales_course_tickets_details sctd " +
							"ON sctd.company_cd = sa.company_cd " +
							"AND sctd.used_office_cd = sa.office_cd " +
							"AND sctd.used_term_id = sa.sal_term_id " +
							"AND sctd.used_sales_no = sa.sales_no " +
							"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
							
						// Monthly membership ticket use
						"UNION " +
						"SELECT " +
						"sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					"FROM sales sa " +
					"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
						"ON smmft.company_cd = sa.company_cd " +
						"AND smmft.used_office_cd = sa.office_cd " +
						"AND smmft.used_term_id = sa.sal_term_id " +
						"AND smmft.used_sales_no = sa.sales_no " +
						"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
					"GROUP BY sa.company_cd,sa.office_cd,sa.sal_term_id,sa.sales_no " +
					
					") sad " +
						"ON sad.company_cd = sal1.company_cd " +
						"AND sad.office_cd = sal1.office_cd " +
						"AND sad.sal_term_id = sal1.sal_term_id " +
						"AND sad.sales_no = sal1.sales_no " +

				"WHERE " +
					"sal1.company_cd = /*skey.schCompanyCd*/ " +
					"AND sal1.office_cd = /*skey.schOfficeCd*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//					"AND sal1.sal_head_count <> 0 "+
					"/*IF skey.timely != null*/ AND tochar( sal1.sal_sales_date, 'HH24') = /*skey.timely*//*END*/ " +
					"/*IF skey.weekCd != null*/ AND sal1.sal_week_cd = /*skey.weekCd*//*END*/ " +
					"/*IF skey.schSalKyaTantouCd != null*/ AND sal1.sal_ha_user_id = /*skey.schSalKyaTantouCd*//*END*/ " +
					"/*IF skey.schSalConsumerKbn != null*/ AND sal1.sal_consumer_kbn = /*skey.schSalConsumerKbn*//*END*/ " +
					"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
					"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
					"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
					"/*IF skey.startOpenDate != null*/ AND sal1.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
					"/*IF skey.endOpenDate != null*/ AND sal1.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
			") sal "
			)
	@Arguments({ "skey", "under9" })
	public SalesExpDto selectSalesSum(SalesSKey skey, boolean under9);

// sal_head_count が 0 であるデータを除外しなければならないと考えられるが使用している箇所が見当たらない。(呼び出すコードは存在するが呼び出されるケースが見当たらない。)
	/**
	 * 商品別比較表グラフリスト取得
	 */
	@Sql(
			"SELECT " +
				"gds_goods_name AS kbnName, " +
				"SUM( sgd.sad_amount ) AS sadAmountSum, " +
				"SUM( sgd.sad_goods_total ) AS salTotalSum, " +
				"gg.dsp_order, " +
				"gds.gds_goods_name_kana, " +
				"gds.gds_goods_id AS kbnCd " +
			"FROM " +
				"goods gds LEFT OUTER JOIN " +
				"( SELECT sal.company_cd,sal.sal_open_date, sd.sad_goods_total, sd.sad_amount, sd.sad_goods_id, sd.sad_discount, sd.sad_discount_coupon " +
					"/*IF under9 ==  true*/FROM sales/*skey.schCompanyCd*/ sal /*END*/" +
					"/*IF under9 == false*/FROM sales                      sal /*END*/" +
					"INNER JOIN sales_details sd ON sal.company_cd = sd.company_cd AND sal.sales_no = sd.sales_no AND sal.office_cd = sd.office_cd AND sal.sal_term_id = sd.sad_term_id " +
					"WHERE " +
						"sal.company_cd = /*skey.schCompanyCd*/ " +
					"AND " +
						"sal.office_cd = /*skey.schOfficeCd*/ " +
					"AND " +
						"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"/*IF skey.schOpenDate != null*/ AND sal.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
					"/*IF skey.schOpenMonth != null*/ AND tochar( sal.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
					"/*IF skey.schOpenYear != null*/ AND tochar( sal.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
					"/*IF skey.startOpenDate != null*/ AND sal.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
					"/*IF skey.endOpenDate != null*/ AND sal.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
				") AS sgd " +
				"ON " +
					"gds.company_cd = sgd.company_cd " +
				"AND " +
					"gds.gds_goods_id = sgd.sad_goods_id " +
				"LEFT OUTER JOIN " +
					"goods_group gg " +
				"ON " +
					"gds.company_cd = gg.company_cd " +
				"AND " +
					"gds.gds_goods_group = gg.goods_group " +
				"AND "+
					"gds.tenpo_group_no = gg.tenpo_group_no " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"gds.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE " +
				"tgm.office_cd = /*skey.schOfficeCd*/ " +
			"/*IF skey.schGoodsGroup != null */ AND gds.gds_goods_group = /*skey.schGoodsGroup*/ /*END*/ " +
			"GROUP BY gds.gds_goods_id, gds_goods_name, gg.dsp_order, gds.gds_goods_name_kana, gds.gds_goods_id " +
			"ORDER BY gg.dsp_order ASC , gds.gds_goods_name_kana ASC , gds.gds_goods_id ASC "
			)
	@Arguments( { "skey", "under9" })
	public List<SalesExpDto> selectGoodsSumBySkey( SalesSKey skey, boolean under9 );

// sal_head_count が 0 であるデータを除外しなければならないと考えられるが使用している箇所が見当たらない。(呼び出すコードは存在するが呼び出されるケースが見当たらない。)
	/**
	 * 商品別比較表グラフリスト取得(過去の商品)
	 */
	@Sql(
			"SELECT " +
				"( SELECT sad2.sad_goods_name FROM sales_details sad2 WHERE sad2.company_cd = /*skey.schCompanyCd*/ AND sad2.sad_goods_id = sad.sad_goods_id ORDER BY sad2.reg_date DESC LIMIT 1 ) AS kbnName, " +
				"SUM( sad3.sad_amount ) AS sadAmountSum, " +
				"SUM( sad3.sad_goods_total ) AS salTotalSum, " +
				"sad.sad_goods_id AS kbnCd " +
			"FROM " +
				"sales_details/*skey.schCompanyCd*/ sad LEFT OUTER JOIN " +
				"( " +
					"SELECT " +
						"sad1.* " +
					"FROM " +
						"sales_details sad1 JOIN sales sal1 ON sad1.company_cd = sal1.company_cd AND sad1.sales_no = sal1.sales_no AND sad1.office_cd = sal1.office_cd AND sad1.sad_term_id = sal1.sal_term_id " +
					"WHERE " +
						"sal1.company_cd = /*skey.schCompanyCd*/  " +
					"AND " +
						"sal.office_cd = /*skey.schOfficeCd*/ " +
						"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
						"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
						"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
						"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
						"/*IF skey.startOpenDate != null*/ AND sal1.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
						"/*IF skey.endOpenDate != null*/ AND sal1.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
				") AS sad3 " +
				" ON sad.company_cd = sad3.company_cd AND sad.sales_no = sad3.sales_no AND sad.sales_details_no = sad3.sales_details_no AND sad.office_cd = sad3.office_cd AND sad.sad_term_id = sad3.sad_term_id " +
			"WHERE " +
				"sad.company_cd = /*skey.schCompanyCd*/ " +
			"AND " +
				"sad.office_cd = /*skey.office_cd*/ " +
				"AND NOT EXISTS ( SELECT 1 FROM goods gds WHERE gds.company_cd = /*skey.schCompanyCd*/ AND gds.gds_goods_id = sad.sad_goods_id ) " +
			"GROUP BY sad.sad_goods_id " +
			"ORDER BY kbnName ASC, sad.sad_goods_id ASC "

			)
	@Arguments( { "skey" })
	public List<SalesExpDto> selectSalGoodsSumBySkey( SalesSKey skey );

//	/**
//	 * 担当別比較表グラフリスト取得（過去担当者）
//	 */
//	@Sql(
//			"SELECT " +
//			"sat.haUserName  AS kbnName, " +
//			"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS salGroupCountSum," +
//			"SUM( sal.sal_head_count ) AS salHeadCountSum, " +
//// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
////			"SUM( sal.sal_total ) AS salTotalSum, " +
//			"SUM( sal.sal_sale_proceeds ) AS salTotalSum, " +
//			"/*IF skey.firstAndRepeaterFlg*/" +
//			"SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS salFirstHeadCountSum, " +
//			"SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) AS salRepeaterHeadCountSum, " +
//			"/*END*/ " +
//			"/*IF skey.nominateFlg*/" +
//			"SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS salNominateCountSum, " +
//			"/*END*/ " +
//			"sat.sal_ha_user_id AS kbnCd " +
//		"FROM " +
//			"( SELECT " +
//				"	sa.company_cd ," +
//				"	sa.sal_ha_user_id , " +
//				"	( SELECT sa2.sal_ha_user_name FROM sales sa2 WHERE sa2.company_cd = /*skey.schCompanyCd*/ AND sa2.sal_ha_user_id = sa.sal_ha_user_id ORDER BY sa2.reg_date DESC LIMIT 1 ) AS haUserName  " +
//				"FROM " +
//				"	sales sa " +
//
//// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品、コースチケットのみ利用)
//				"INNER JOIN " +
//					"( " +
//						"SELECT " +
//							"sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no, " +
//							"COUNT(1) AS cnt " +
//						"FROM sales sal " +
//						"INNER JOIN sales_details sd " +
//							"ON sd.company_cd = sal.company_cd " +
//							"AND sd.office_cd = sal.office_cd " +
//							"AND sd.sad_term_id = sal.sal_term_id " +
//							"AND sd.sales_no = sal.sales_no " +
//						"GROUP BY sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no " +
//					") sad " +
//						"ON sad.company_cd = sa.company_cd " +
//						"AND sad.office_cd = sa.office_cd " +
//						"AND sad.sal_term_id = sa.sal_term_id " +
//						"AND sad.sales_no = sa.sales_no " +
//						"AND sad.cnt > 0 " +
//
//				"WHERE " +
//				"	sa.company_cd = /*skey.schCompanyCd*/ " +
//				"	AND sa.sal_ha_user_id IS NOT NULL  " +
//				"	AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
////// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
////				"	AND sa.sal_head_count <> 0 "+
//				"	AND NOT EXISTS ( SELECT 1 FROM hansoku_user hu1 WHERE hu1.company_cd = /*skey.schCompanyCd*/ AND hu1.ha_user_id = sa.sal_ha_user_id )  " +
//				"GROUP BY sa.company_cd,sa.sal_ha_user_id, haUserName  " +
//			") AS sat LEFT OUTER JOIN " +
//			"( SELECT " +
//			"		sa2.* " +
//					"/*IF skey.firstAndRepeaterFlg*/" +
//					", " +
//					"COALESCE( ( " +
//						"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
//							"CASE WHEN " +
//								"salp.company_cd = /*skey.schCompanyCd*/ " +
//								"AND salp.office_cd = sa2.office_cd " +
//								"AND salp.sales_no = sa2.sales_no " +
//							"THEN true " +
//							"ELSE false " +
//							"END " +
//						"FROM " +
//							"sales salp " +
//						"WHERE " +
//							"salp.company_cd = /*skey.schCompanyCd*/ " +
//							"AND salp.company_cd = sa2.company_cd " +
//							"AND salp.office_cd = sa2.office_cd " +
//							"AND salp.sal_returned_flg = sa2.sal_returned_flg " +
//							"AND sa2.sal_kaiin_no IS NOT NULL " +
//							"AND salp.sal_kaiin_no = sa2.sal_kaiin_no " +
//						"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
//					") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
//					"/*END*/ " +
//			"	FROM " +
//			"		sales sa2 " +
//			"/*BEGIN*/ " +
//			"	WHERE " +
//				"/*IF skey.schOfficeCd != null*/ sa2.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
//				"/*IF skey.schOpenDate != null*/ AND sa2.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
//				"/*IF skey.schOpenMonth != null*/ AND tochar( sa2.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
//				"/*IF skey.schOpenYear != null*/ AND tochar( sa2.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
//				"/*IF skey.startOpenDate != null*/ AND sa2.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
//				"/*IF skey.endOpenDate != null*/ AND sa2.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
//			"/*END*/ " +
//			")AS sal ON sat.company_cd = sal.company_cd AND sat.sal_ha_user_id = sal.sal_ha_user_id " +
//
//		 	"INNER JOIN " +
//		 	"(SELECT " +
//		 		"huop1.* " +
//		 	"FROM " +
//		 		"hansoku_user_of_period huop1 " +
//		 	"INNER JOIN " +
//		 	 	"(SELECT " +
//		 	 		"company_cd, " +
//		 	 		"ha_user_id, " +
//		 			"MAX(op_start_date) AS op_start_date " +
//		 	 	"FROM " +
//		 	 		"hansoku_user_of_period " +
//		 	 	"WHERE company_cd = /*skey.schCompanyCd*/ " +
//		 	 	"GROUP BY " +
//		 	  		"company_cd, ha_user_id " +
//		 	 	") huop2 " +
//		 	 	"ON huop1.company_cd = huop2.company_cd " +
//		 	 	"AND huop1.ha_user_id = huop2.ha_user_id " +
//		 	 	"AND huop1.op_start_date = huop2.op_start_date " +
//		 	"WHERE huop1.company_cd = /*skey.schCompanyCd*/ " +
//			"/*IF capacity0NonDisplayFlg*/ and huop1.reservation_capacity > 0/*END*/ " +
//		 	") huop " +
//		 	"ON sat.company_cd = huop.company_cd " +
//		 	"AND sat.sal_ha_user_id = huop.ha_user_id " +
//
//		"GROUP BY sat.haUserName,sat.sal_ha_user_id " +
//		"ORDER BY kbnName ASC ,kbnCd ASC "
//			)
//	@Arguments( { "skey", "capacity0NonDisplayFlg" })
//	public List<SalesExpDto> selectObSumBySkey( SalesSKey skey, boolean capacity0NonDisplayFlg );

//	/**
//	 * 担当別比較表グラフリスト取得（過去担当者以外）
//	 */
//	@Sql(
//			"SELECT " +
//				"hu.ha_user_name AS kbnName, " +
//				"COUNT( DISTINCT sal.office_cd || '-' || sal.sal_term_id || '-' || sal.sal_group_no ) AS salGroupCountSum," +
//				"SUM( sal.sal_head_count ) AS salHeadCountSum, " +
//// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
////				"SUM( sal.sal_total ) AS salTotalSum, " +
//				"SUM( sal.sal_sale_proceeds ) AS salTotalSum, " +
//				"/*IF skey.firstAndRepeaterFlg*/" +
//				"SUM(CASE WHEN sal.first_visit_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS salFirstHeadCountSum, " +
//				"SUM(CASE WHEN sal.first_visit_flg THEN 0 ELSE COALESCE(sal.sal_head_count,0) END) AS salRepeaterHeadCountSum, " +
//				"/*END*/ " +
//				"/*IF skey.nominateFlg*/" +
//				"SUM(CASE WHEN sal.sal_nominate_flg THEN COALESCE(sal.sal_head_count,0) ELSE 0 END) AS salNominateCountSum, " +
//				"/*END*/ " +
//				"hu.ha_user_id AS kbnCd " +
//			"FROM " +
//				"hansoku_user hu LEFT OUTER JOIN " +
//				"	( 	SELECT " +
//				"			sa.* " +
//							"/*IF skey.firstAndRepeaterFlg*/" +
//							", " +
//							"COALESCE( ( " +
//								"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
//									"CASE WHEN " +
//										"salp.company_cd = /*skey.schCompanyCd*/ " +
//										"AND salp.office_cd = sa.office_cd " +
//										"AND salp.sales_no = sa.sales_no " +
//									"THEN true " +
//									"ELSE false " +
//									"END " +
//								"FROM " +
//									"sales salp " +
//								"WHERE " +
//									"salp.company_cd = /*skey.schCompanyCd*/ " +
//									"AND salp.company_cd = sa.company_cd " +
//									"AND salp.office_cd = sa.office_cd " +
//									"AND salp.sal_returned_flg = sa.sal_returned_flg " +
//									"AND sa.sal_kaiin_no IS NOT NULL " +
//									"AND salp.sal_kaiin_no = sa.sal_kaiin_no " +
//								"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
//							") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
//							"/*END*/ " +
//				"		FROM " +
//				"			sales sa " +
//
//// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品、コースチケットのみ利用)
//						"INNER JOIN " +
//							"( " +
//								"SELECT " +
//									"sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no, " +
//									"COUNT(1) AS cnt " +
//								"FROM sales sal " +
//								"INNER JOIN sales_details sd " +
//									"ON sd.company_cd = sal.company_cd " +
//									"AND sd.office_cd = sal.office_cd " +
//									"AND sd.sad_term_id = sal.sal_term_id " +
//									"AND sd.sales_no = sal.sales_no " +
//								"GROUP BY sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no " +
//							") sad " +
//								"ON sad.company_cd = sa.company_cd " +
//								"AND sad.office_cd = sa.office_cd " +
//								"AND sad.sal_term_id = sa.sal_term_id " +
//								"AND sad.sales_no = sa.sales_no " +
//								"AND sad.cnt > 0 " +
//
//				"		WHERE " +
//				"			sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
////// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
////				"			AND sa.sal_head_count <> 0 "+
//				"			/*IF skey.schOfficeCd != null*/ AND sa.office_cd = /*skey.schOfficeCd*/ /*END*/ " +
//				"			/*IF skey.schOpenDate != null*/ AND sa.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
//				"			/*IF skey.schOpenMonth != null*/ AND to_char( sa.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
//				"			/*IF skey.schOpenYear != null*/ AND tochar( sa.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
//							"/*IF skey.startOpenDate != null*/ AND sa.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
//							"/*IF skey.endOpenDate != null*/ AND sa.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
//				"	) AS sal ON hu.company_cd = sal.company_cd AND hu.ha_user_id = sal.sal_ha_user_id " +
//			"WHERE " +
//				"hu.company_cd = /*skey.schCompanyCd*/ " +
//				"/*IF capacity0NonDisplayFlg*/ and hu.reservation_capacity > 0/*END*/ " +
//				"AND /*IF skey.schHaUserGrpCd==\"0\" */ ha_user_grp_cd IS NULL " +
//				"--ELSE ha_user_grp_cd = to_number( /*skey.schHaUserGrpCd*/, '999999999999') /*END*/ " +
//			"GROUP BY hu.ha_user_name ,hu.ha_user_id " +
//			"ORDER BY kbnName ASC ,kbnCd ASC "
//			)
//	@Arguments( { "skey", "capacity0NonDisplayFlg" })
//	public List<SalesExpDto> selectOutObSumBySkey( SalesSKey skey, boolean capacity0NonDisplayFlg );

	/**
	 * 客層別比較表グラフリスト取得
	 */
	@Sql(
			"SELECT " +
/* Change start n.shinki 年代マスタの設定 */
//				"hm.item_name AS kbnName, " +
				"hm.consumer_kbn_name AS kbnName, " +
/* Change end n.shinki 年代マスタの設定 */
				"COUNT( sal.head ) AS salGroupCountSum, " +
				"SUM( sal.head ) AS salHeadCountSum, " +
				"/*IF skey.firstAndRepeaterFlg*/" +
				"SUM( sal.firstHead ) AS salFirstHeadCountSum, " +
				"SUM( sal.repeaterHead ) AS salRepeaterHeadCountSum, " +
				"/*END*/ " +
				"/*IF skey.nominateFlg*/" +
				"SUM( sal.nominate ) AS salNominateCountSum, " +
				"/*END*/ " +
				"SUM( sal.total ) AS salTotalSum, " +
/* Change start n.shinki 年代マスタの設定 */
//				"hm.item_cd AS kbnCd, " +
				"hm.consumer_kbn_cd AS kbnCd, " +
/* Change end n.shinki 年代マスタの設定 */
				"hm.dsp_order " +
			"FROM " +
				"( 	SELECT " +
						" hm1.* " +
					"FROM " +
/* Change start n.shinki 年代マスタの設定 */
//						"hanyou_mast hm1 " +
//					"WHERE " +
//						"hm1.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "' " +
						"consumer_kbn hm1 " +
					"WHERE " +
						"hm1.company_cd = /*skey.schCompanyCd*/ " +
/* Change end n.shinki 年代マスタの設定 */
				") AS hm " +
			"LEFT OUTER JOIN " +
				"( 	SELECT " +
						"SUM( sal1.sal_head_count ) AS head, " +
						"/*IF skey.firstAndRepeaterFlg*/" +
						"SUM(CASE WHEN sal1.first_visit_flg THEN COALESCE(sal1.sal_head_count,0) ELSE 0 END) AS firstHead, " +
						"SUM(CASE WHEN sal1.first_visit_flg THEN 0 ELSE COALESCE(sal1.sal_head_count,0) END) AS repeaterHead, " +
						"/*END*/ " +
						"/*IF skey.nominateFlg*/" +
						"SUM(CASE WHEN sal1.sal_nominate_flg THEN COALESCE(sal1.sal_head_count,0) ELSE 0 END) AS nominate, " +
						"/*END*/ " +
// sal_total は 利用ポイント が減算されていない金額であるため sal_sale_proceeds を使用する。
//						"SUM( sal1.sal_total ) AS total, " +
						"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
							"COALESCE( SUM( sal1.sal_sale_proceeds ), 0 ) - COALESCE( SUM( sal1.sal_consumption_tax ), 0 ) AS total, " +
						"/*END*/" +
						"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
							"SUM( sal1.sal_sale_proceeds ) AS total, " +
						"/*END*/" +
						"sal1.sal_consumer_kbn " +
					"FROM ( " +
						"SELECT " +
							"sal2.* " +
							"/*IF skey.firstAndRepeaterFlg*/" +
							", " +
							"COALESCE( ( " +
								"SELECT " +//このSELECTは新規売上true、リピーター売上false、非会員売上nullとなる
									"CASE WHEN " +
										"salp.company_cd = /*skey.schCompanyCd*/ " +
										"AND salp.office_cd = sal2.office_cd " +
										"AND salp.sales_no = sal2.sales_no " +
									"THEN true " +
									"ELSE false " +
									"END " +
								"FROM " +
									"sales salp " +
								"WHERE " +
									"salp.company_cd = /*skey.schCompanyCd*/ " +
									"AND salp.company_cd = sal2.company_cd " +
									"AND salp.office_cd = sal2.office_cd " +
									"AND salp.sal_returned_flg = sal2.sal_returned_flg " +
									"AND sal2.sal_kaiin_no IS NOT NULL " +
									"AND salp.sal_kaiin_no = sal2.sal_kaiin_no " +
								"ORDER BY salp.sal_sales_date ASC LIMIT 1" +
							") , true) AS first_visit_flg " +//非会員は新規として扱うためtrue
							"/*END*/ " +
						"FROM " +
							"/*IF under9 ==  true*/sales/*skey.schCompanyCd*/ sal2 /*END*/" +
							"/*IF under9 == false*/sales                      sal2 /*END*/" +

// 売上明細の存在しない売上は除外しなければならない(購入品無し、全商品返品、コースチケットのみ利用)
						"INNER JOIN " +
							"( " +
								"SELECT " +
									"sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no, " +
									"COUNT(1) AS cnt " +
								"FROM sales sal " +
								"INNER JOIN sales_details sd " +
									"ON sd.company_cd = sal.company_cd " +
									"AND sd.office_cd = sal.office_cd " +
									"AND sd.sad_term_id = sal.sal_term_id " +
									"AND sd.sales_no = sal.sales_no " +
								"GROUP BY sal.company_cd,sal.office_cd,sal.sal_term_id,sal.sales_no " +
							") sad " +
								"ON sad.company_cd = sal2.company_cd " +
								"AND sad.office_cd = sal2.office_cd " +
								"AND sad.sal_term_id = sal2.sal_term_id " +
								"AND sad.sales_no = sal2.sales_no " +
								"AND sad.cnt > 0 " +

						"WHERE " +
							"sal2.company_cd = /*skey.schCompanyCd*/ " +
							"AND " +
							"sal2.office_cd = /*skey.schOfficeCd*/ " +
							"AND " +
							"sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//							"AND sal2.sal_head_count <> 0 "+
							"/*IF skey.schSalKyaTantouCd != null */ AND sal2.sal_ha_user_id = /*skey.schSalKyaTantouCd*/ /*END*/" +
							"/*IF skey.schOpenDate != null*/ AND sal2.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
							"/*IF skey.schOpenMonth != null*/ AND tochar( sal2.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
							"/*IF skey.schOpenYear != null*/ AND tochar( sal2.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
							"/*IF skey.startOpenDate != null*/ AND sal2.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
							"/*IF skey.endOpenDate != null*/ AND sal2.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
					") sal1 " +
					"GROUP BY sal1.sal_group_no,sal1.sal_consumer_kbn " +
/* Change start n.shinki 年代マスタの設定 */
//				") AS sal ON hm.item_cd = sal.sal_consumer_kbn " +
//			"GROUP BY hm.item_cd,hm.item_name,hm.dsp_order " +
				") AS sal ON hm.consumer_kbn_cd = sal.sal_consumer_kbn " +
			"GROUP BY hm.consumer_kbn_cd,hm.consumer_kbn_name,hm.dsp_order " +
/* Change end n.shinki 年代マスタの設定 */
			"ORDER BY hm.dsp_order ASC "
			)
	@Arguments( { "skey", "under9" })
	public List<SalesExpDto> selectConsumerKbnSumBySkey( SalesSKey skey, boolean under9 );

	/**
	 * 客層別比較表グラフリスト取得（商品用）
	 */
	@Sql(
			"SELECT " +
/* Change start n.shinki 年代マスタの設定 */
//				"hm.item_name AS kbnName, " +
				"hm.consumer_kbn_name AS kbnName, " +
/* Change end n.shinki 年代マスタの設定 */
				"SUM( sal.sad_amount ) AS sadAmountSum, " +
// sad_goods_total は 会計割引が考慮されていない金額であるため sad_sale_proceeds を使用する。
//				"SUM( sal.sad_goods_total ) AS salTotalSum, " +
				"/*IF skey.isZeinuki != null && skey.isZeinuki*/" +
					"COALESCE( SUM( sal.sad_sale_proceeds ), 0 ) - COALESCE( SUM( sal.consumption_tax ), 0 ) AS salTotalSum, " +
				"/*END*/" +
				"/*IF skey.isZeinuki == null || !skey.isZeinuki*/" +
					"SUM( sal.sad_sale_proceeds ) AS salTotalSum, " +
				"/*END*/" +
/* Change start n.shinki 年代マスタの設定 */
//				"hm.item_cd AS kbnCd, " +
				"hm.consumer_kbn_cd AS kbnCd, " +
/* Change end n.shinki 年代マスタの設定 */
				"hm.dsp_order " +
			"FROM " +
				"( 	SELECT " +
						" hm1.* " +
					"FROM " +
/* Change start n.shinki 年代マスタの設定 */
//						"hanyou_mast hm1 " +
//					"WHERE " +
//					"hm1.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "' " +
						"consumer_kbn hm1 " +
					"WHERE " +
						"hm1.company_cd = /*skey.schCompanyCd*/ " +
/* Change end n.shinki 年代マスタの設定 */
				") AS hm " +
			"LEFT OUTER JOIN " +
				"( 	SELECT " +
						"sal1.sal_consumer_kbn,	" +
						"sd1.*, " +
						"sdt1.consumption_tax " +
					"FROM " +
						"/*IF under9 ==  true*/sales/*skey.schCompanyCd*/ sal1 /*END*/" +
						"/*IF under9 == false*/sales                      sal1 /*END*/" +
					"INNER JOIN " +
						"sales_details sd1 " +
					"ON  " +
						"sal1.company_cd = sd1.company_cd " +
					"AND " +
						"sal1.sales_no = sd1.sales_no " +
					"AND " +
						"sal1.office_cd = sd1.office_cd " +
					"AND " +
						"sal1.sal_term_id = sd1.sad_term_id " +
					"LEFT OUTER JOIN " +
						"sales_details_tax sdt1 " +
					"ON  " +
						"sd1.company_cd = sdt1.company_cd " +
					"AND " +
						"sd1.sales_no = sdt1.sales_no " +
					"AND " +
						"sd1.office_cd = sdt1.office_cd " +
					"AND " +
						"sd1.sad_term_id = sdt1.term_id " +
					"AND " +
						"sd1.sales_details_no = sdt1.sales_details_no " +
					"WHERE " +
						"sal1.company_cd = /*skey.schCompanyCd*/ " +
					"AND " +
						"sal1.office_cd = /*skey.schOfficeCd*/ " +
					"AND " +
						"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//// 来店人数(sal_head_count)0人は購入全品を返品した際に作成されるデータであるため除外する。
//						"AND sal1.sal_head_count <> 0 "+
						"/*IF skey.schSalKyaTantouCd != null */ AND sal1.sal_ha_user_id = /*skey.schSalKyaTantouCd*/ /*END*/" +
						"/*IF skey.schSadGoodsId != null */ AND sd1.sad_goods_id = /*skey.schSadGoodsId*/ /*END*/" +
						"/*IF skey.schOpenDate != null*/ AND sal1.sal_open_date = /*skey.schOpenDate*/ /*END*/ " +
						"/*IF skey.schOpenMonth != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenMonth*/ /*END*/ " +
						"/*IF skey.schOpenYear != null*/ AND tochar( sal1.sal_open_date, /*skey.format*/) = /*skey.schOpenYear*/ /*END*/ " +
						"/*IF skey.startOpenDate != null*/ AND sal1.sal_open_date >= /*skey.startOpenDate*/ /*END*/ " +
						"/*IF skey.endOpenDate != null*/ AND sal1.sal_open_date <= /*skey.endOpenDate*/ /*END*/ " +
/* Change start n.shinki 年代マスタの設定 */
//						") AS sal ON hm.item_cd = sal.sal_consumer_kbn " +
//			"GROUP BY hm.item_cd, hm.item_name, hm.dsp_order " +
					") AS sal ON hm.consumer_kbn_cd = sal.sal_consumer_kbn " +
			"GROUP BY hm.consumer_kbn_cd, hm.consumer_kbn_name, hm.dsp_order " +
/* Change end n.shinki 年代マスタの設定 */
			"ORDER BY hm.dsp_order ASC "
			)
	@Arguments( { "skey", "under9" })
	public List<SalesExpDto> selectConsumerKbnSumByGoodsSkey( SalesSKey skey, boolean under9 );

	/**
	 * 最初の営業日を取得
	 */
//	@Sql(	"SELECT " +
//				"MIN(sal_open_date) " +
//			"FROM " +
//			//	"sales/*companyCd*/ " +
//			//	TODO: ↓PostgeSQL 9.5
//				"sales " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ ")
	@Sql("SELECT min_sal_open_date FROM company WHERE company_cd = /*companyCd*/;")
	@Arguments({"companyCd"})
	public Date selectFirstOpenDate(Integer companyCd);

}
