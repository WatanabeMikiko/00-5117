/**
 * 店舗、担当ごと利用チケット帳票
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketDto;
import jp.co.groony.hm.dto.SalesReportUsedTicketItemDto;

/**
 * 店舗、担当ごと利用チケット帳票 Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportUsedTicketDto.class)
public interface SalesReportUsedTicketDao {

	/**
	 * 指定された店舗の月別 コースチケット名取得(利用されたチケット名)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return コースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group, gds.gds_goods_name, gds.gds_goods_name_kana, gds.gds_goods_id " +
		"FROM " +
		"( " +
			"SELECT " +
				"sac.company_cd, gop.gds_goods_id, max(gop.op_start_date) AS op_start_date " +
			"FROM " +
				"sales_course_tickets_details sac " +

			"INNER JOIN sales sal " +
				"ON sal.company_cd = sac.company_cd " +
				"AND sal.office_cd = sac.used_office_cd " +
				"AND sal.sal_term_id = sac.used_term_id " +
				"AND sal.sales_no = sac.used_sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND date_trunc('day', sal.sal_open_date) between date_trunc('day', CAST(/*startMonth*/ AS timestamp)) and date_trunc('day', CAST(/*endMonth*/ AS timestamp)) " +

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sal.company_cd " +
				"AND gop.gds_goods_id = sac.goods_id " +
				//"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
				//"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sac.company_cd = /*companyCd*/ " +
				"AND sac.used_office_cd = /*officeCd*/ " +
				"AND sac.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				//"AND TO_CHAR(sac.used_date, 'yyyymmdd') >= TO_CHAR(CAST(/*startMonth*/ AS timestamp), 'yyyymmdd') " +
				//"AND TO_CHAR(sac.used_date, 'yyyymmdd') <= TO_CHAR(CAST(/*endMonth*/ AS timestamp), 'yyyymmdd') " +
			"GROUP BY sac.company_cd, gop.gds_goods_id " +
			"ORDER BY sac.company_cd, gop.gds_goods_id " +
		") sctd " +

		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = sctd.company_cd " +
			"AND gds.gds_goods_id = sctd.gds_goods_id " +
			"AND gds.op_start_date = sctd.op_start_date " +
//			"AND gds.op_start_date <= /*startMonth*/ " +		// 月始 が 期間化開始日時 より後
//			"AND gds.op_end_date > /*startMonth*/ " +			// 月始 が 期間化終了日時 より前

		"UNION " +
		"(" +
			"SELECT " +
				"gds.gds_goods_group, " +
				"gds.gds_goods_name, " +
				"gds.gds_goods_name_kana, " +
				"gds.gds_goods_id " +
		"FROM " +
		"(" +
			"SELECT " +
				"smmft.company_cd, " +
				"gop.gds_goods_id, " +
				"max(gop.op_start_date) as op_start_date " +
		"FROM " +

			"sales_monthly_membership_fee_tickets smmft " +

			"INNER JOIN sales sal " +
				"ON sal.company_cd = smmft.company_cd " +
				"AND sal.office_cd = smmft.used_office_cd " +
				"AND sal.sal_term_id = smmft.used_term_id " +
				"AND sal.sales_no = smmft.used_sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND date_trunc('day', sal.sal_open_date) between date_trunc('day', cast(/*startMonth*/ as timestamp)) and date_trunc('day', cast(/*endMonth*/ as timestamp)) " +

			"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
				"ON smmfg.company_cd = smmft.company_cd " +
				"AND smmfg.office_cd = smmft.office_cd " +
				"AND smmfg.term_id = smmft.term_id " +
				"AND smmfg.smmfg_no = smmft.smmfg_no " +

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sal.company_cd " +
				"AND gop.gds_goods_id = smmfg.goods_id " +
		"WHERE " +
			"smmft.company_cd = /*companyCd*/ " +
			"AND smmft.used_office_cd = /*officeCd*/ " +
			"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
		"GROUP BY " +
			"smmft.company_cd, " +
			"gop.gds_goods_id " +
		"ORDER BY " +
			"smmft.company_cd, " +
			"gop.gds_goods_id " +
		") smmft1 " +

			"INNER JOIN goods_of_period gds " +
				"ON gds.company_cd = smmft1.company_cd " +
				"AND gds.gds_goods_id = smmft1.gds_goods_id " +
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name " +
		") "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<GoodsDto> selectSalesUsedCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 コースチケット別 施術時間、利用額、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return コースチケット別 施術時間、利用額、客数 取得
	 */
	@Sql(
		"(" +
		"SELECT " +
			"sctd_tickets.sal_open_date " +
			",COALESCE(SUM(sctd_tickets.working_mins),0) AS working_mins " +				// 販売時施術時間
			",COALESCE(SUM(sctd_tickets.sale_proceeds),0) AS sale_proceeds " +			// 売上金額
			",COALESCE(SUM(salkey.head_count),0) AS head_count " +				// 利用人数

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				",COALESCE(sal.sal_head_count, 0) AS head_count " +

			"FROM " +
				"sales sal " +

//			// 販売済コースチケット明細が存在すること
//			"INNER JOIN sales_course_tickets_details sctd " +
//				"ON sctd.company_cd = sal.company_cd " +
//				"AND sctd.used_office_cd = sal.office_cd " +
//				"AND sctd.used_term_id = sal.sal_term_id " +
//				"AND sctd.used_sales_no = sal.sales_no " +
//				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
////				"AND sctd.used_date = /*date*/ " +			// 利用日(営業日)
//				"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) " +
//				"AND sctd.goods_id = /*goodsId*/ " +	 	// 商品ID(コースチケット)

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
///				▽これを条件式に含めると購入日以外の営業日で消化した分が無効になるので条件式から除外
///				"AND sal.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う

				"and exists ( " +
				"select 1 from sales_course_tickets_details sctd " +
				"where " +
				"sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				//"AND date_trunc('day', sctd.used_date) between date_trunc('day', CAST(/*sdate*/ AS timestamp)) and date_trunc('day', CAST(/*edate*/ AS timestamp)) " +
				"AND date_trunc('day', sal.sal_open_date) between date_trunc('day', CAST(/*sdate*/ AS timestamp)) and date_trunc('day', CAST(/*edate*/ AS timestamp)) " +
				"AND sctd.goods_id = /*goodsId*/) " +	 	// 商品ID(コースチケット)

//			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sctd.used_date " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 施術時間、利用額
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date " +
//				",COALESCE(SUM(EXTRACT(EPOCH FROM sctd.working_mins)), 0) AS working_mins " +	// 販売時施術時間(1970-01-01 00:00:00からの秒数)
//				",COALESCE(SUM(EXTRACT(MINUTE FROM sctd.working_mins)), 0) AS working_mins " +	// 販売時施術時間(1970-01-01 00:00:00からの分数)
	            ",SUM(EXTRACT(EPOCH FROM CAST(sctd.working_mins AS timestamp with time zone)) / 60) AS working_mins " +			// 販売時施術時間(1970-01-01 00:00:00からの分数)
				",COALESCE(SUM(sctd.sale_proceeds), 0) AS sale_proceeds " +						// 売上金額
			"FROM " +
				"sales sa " +

			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sa.company_cd " +
				"AND sctd.used_office_cd = sa.office_cd " +
				"AND sctd.used_term_id = sa.sal_term_id " +
				"AND sctd.used_sales_no = sa.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
//				"AND sctd.used_date = /*date*/ " +			// 利用日(営業日)
				//"AND date_trunc('day', sctd.used_date) between date_trunc('day', CAST(/*sdate*/ AS timestamp)) and date_trunc('day', CAST(/*edate*/ AS timestamp)) " +
				"AND sctd.goods_id = /*goodsId*/ " +	 	// 商品ID(コースチケット)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
///				▽これを条件式に含めると購入日以外の営業日で消化した分が無効になるので条件式から除外
///				"AND sa.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
				"AND date_trunc('day', sa.sal_open_date) between date_trunc('day', CAST(/*sdate*/ AS timestamp)) and date_trunc('day', CAST(/*edate*/ AS timestamp)) " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date " +
		") sctd_tickets " +
			"ON sctd_tickets.company_cd = salkey.company_cd " +
			"AND sctd_tickets.office_cd = salkey.office_cd " +
			"AND sctd_tickets.sal_term_id = salkey.sal_term_id " +
			"AND sctd_tickets.sales_no = salkey.sales_no "+

		"group by sctd_tickets.sal_open_date " +
		"order by sctd_tickets.sal_open_date " +
		")" +

		"UNION " +
		"( " +
			"SELECT " +
				"smmft_tickets.sal_open_date, " +
				"coalesce(SUM(smmft_tickets.working_mins), 0) as working_mins, " +
				"coalesce(SUM(smmft_tickets.sale_proceeds), 0) as sale_proceeds, " +
				"coalesce(SUM(salkey.head_count), 0) as head_count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, "+
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no , " +
				"coalesce(sal.sal_head_count, 0) as head_count " +
		"FROM " +
			"sales sal " +
		"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
			"AND exists ( " +
		"SELECT " +
			"1 " +
		"FROM " +
			"sales_monthly_membership_fee_tickets smmft " +

		"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
				"ON smmfg.company_cd = smmft.company_cd " +
				"AND smmfg.office_cd = smmft.office_cd " +
				"AND smmfg.term_id = smmft.term_id " +
				"AND smmfg.smmfg_no = smmft.smmfg_no " +
		"WHERE " +
				"smmft.company_cd = sal.company_cd " +
				"AND smmft.used_office_cd = sal.office_cd " +
				"AND smmft.used_term_id = sal.sal_term_id " +
				"AND smmft.used_sales_no = sal.sales_no " +
				"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"AND date_trunc('day', sal.sal_open_date) between date_trunc('day', CAST(/*sdate*/ AS timestamp)) and date_trunc('day', CAST(/*edate*/ AS timestamp)) " +
				"AND smmfg.goods_id = /*goodsId*/) " +	 	// 商品ID(コースチケット)
	") salkey " +
	"LEFT JOIN " +
	"( " +
		"SELECT " +
			"sa.company_cd, " +
			"sa.office_cd, " +
			"sa.sal_term_id, " +
			"sa.sales_no, " +
			"sa.sal_open_date, " +
			"SUM(smmft.working_mins) as working_mins, " +
			"coalesce(SUM(smmft.sale_proceeds), 0) as sale_proceeds " +
		"FROM " +
			"sales sa " +
			"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
			"ON smmft.company_cd = sa.company_cd " +
			"AND smmft.used_office_cd = sa.office_cd " +
			"AND smmft.used_term_id = sa.sal_term_id " +
			"AND smmft.used_sales_no = sa.sales_no " +
			"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
			"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
			"ON smmfg.company_cd = smmft.company_cd " +
			"AND smmfg.office_cd = smmft.office_cd " +
			"AND smmfg.term_id = smmft.term_id " +
			"AND smmfg.smmfg_no = smmft.smmfg_no " +
			"AND smmfg.goods_id = /*goodsId*/ "+
		"WHERE " +
		"sa.company_cd = /*companyCd*/ " +
		"AND sa.office_cd = /*officeCd*/ " +
		"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
		"AND date_trunc('day', sa.sal_open_date) between date_trunc('day', CAST(/*sdate*/ AS timestamp)) and date_trunc('day', CAST(/*edate*/ AS timestamp)) " +
		"GROUP BY " +
			"sa.company_cd, " +
			"sa.office_cd, " +
			"sa.sal_term_id, " +
			"sa.sales_no, " +
			"sa.sal_open_date " +
			") smmft_tickets " +
			"ON smmft_tickets.company_cd = salkey.company_cd " +
			"AND smmft_tickets.office_cd = salkey.office_cd " +
			"AND smmft_tickets.sal_term_id = salkey.sal_term_id " +
			"AND smmft_tickets.sales_no = salkey.sales_no " +
		"GROUP BY " +
			"smmft_tickets.sal_open_date " +
		"ORDER BY " +
			"smmft_tickets.sal_open_date " +
		") "
		+ "ORDER BY " +
		"sal_open_date, working_mins DESC, sale_proceeds DESC, head_count DESC "

//		"LEFT JOIN " +
//		"( " +
//			// 利用客数
//			"SELECT " +
//				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no "+
//				",COALESCE(SUM(sa.sal_head_count), 0) AS head_count " +
//			"FROM " +
//				"sales sa " +
//
//			"WHERE " +
//				"sa.company_cd = /*companyCd*/ " +
//				"AND sa.office_cd = /*officeCd*/ " +
//				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
/////				▽これを条件式に含めると購入日以外の営業日で消化した分が無効になるので条件式から除外
/////				"AND sa.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
//
//			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//		") sa_head_count " +
//			"ON sa_head_count.company_cd = salkey.company_cd " +
//			"AND sa_head_count.office_cd = salkey.office_cd " +
//			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
//			"AND sa_head_count.sales_no = salkey.sales_no "

	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "sdate", "edate" })
	public List<SalesReportUsedTicketItemDto> selectSalesUsedCourseTicketDays( Integer companyCd, Integer officeCd, String goodsId, Timestamp sdate, Timestamp edate );


	/**
	 * 指定された店舗の月別 チャージチケット名取得(利用されたチケット名)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return チャージチケット名 他
	 */
	@Sql(
		"SELECT " +
//			"gds.gds_goods_id, gds.gds_goods_name " +
			"gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, gop.gds_goods_id, max(gop.op_start_date) AS op_start_date " +

			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN sales_charge_tickets_used_history used " +
				"ON used.company_cd = sal.company_cd " +
				"AND used.office_cd = sal.office_cd " +
				"AND used.term_id = sal.sal_term_id " +
				"AND used.sales_no = sal.sales_no " +
				"AND used.returned_flg = false " +

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sal.company_cd " +
				"AND gop.gds_goods_id = used.goods_id " +
				//"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
				//"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startMonth*/ " +
				"AND sal.sal_open_date <= /*endMonth*/ " +
				"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) " +//チャージチケットの解約、切替は除く

			"GROUP BY sal.company_cd, gop.gds_goods_id " +
			"ORDER BY sal.company_cd, gop.gds_goods_id " +
		") gdsid " +

		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = gdsid.company_cd " +
			"AND gds.gds_goods_id = gdsid.gds_goods_id " +
			"AND gds.op_start_date = gdsid.op_start_date " +
//			"AND gds.op_start_date <= /*startMonth*/ " +		// 月始 が 期間化開始日時 より後
//			"AND gds.op_end_date > /*startMonth*/ " +				// 月始 が 期間化終了日時 より前
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<GoodsDto> selectSalesUsedChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 チャージチケット別 利用額、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チャージチケット別 利用額、客数 取得
	 */
	@Sql(
		"SELECT " +
			"salkey.sal_open_date " +
			",COALESCE(SUM(sctuh_used.used_price),0) AS used_price " +		// 利用済み金額
			",COALESCE(SUM(salkey.head_count),0) AS head_count " +	// 利用人数

		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +

				",COALESCE(sal.sal_head_count, 0) AS head_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

//			"INNER JOIN sales_charge_tickets_used_history used " +
//				"ON used.company_cd = sal.company_cd " +
//				"AND used.office_cd = sal.office_cd " +
//				"AND used.term_id = sal.sal_term_id " +
//				"AND used.sales_no = sal.sales_no " +
//				"AND used.returned_flg = false " +
//				"AND used.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date between /*sdate*/ and /*edate*/ " +
				"and exists (" +
				"select 1 from sales_charge_tickets_used_history used " +
				"where " +
				"used.company_cd = sal.company_cd " +
				"AND used.office_cd = sal.office_cd " +
				"AND used.term_id = sal.sal_term_id " +
				"AND used.sales_no = sal.sales_no " +
				"AND used.returned_flg = false " +
				"AND used.goods_id = /*goodsId*/) " +		// 商品ID(コースチケット)
				"AND NOT (sal.sales_tickets_kbn IN (1,3) AND sal.sal_use_charge = 0) " +//チャージチケットの解約、切替は除く

//			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 施術時間、利用額
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(used.used_price), 0) AS used_price " +				// 利用済み金額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN sales_charge_tickets_used_history used " +
				"ON used.company_cd = sa.company_cd " +
				"AND used.office_cd = sa.office_cd " +
				"AND used.term_id = sa.sal_term_id " +
				"AND used.sales_no = sa.sales_no " +
				"AND used.returned_flg = false " +
				"AND used.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +			// 指定日付ごとに検索を行う
				"AND NOT (sa.sales_tickets_kbn IN (1,3) AND sa.sal_use_charge = 0) " +//チャージチケットの解約、切替は除く

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sctuh_used " +
			"ON sctuh_used.company_cd = salkey.company_cd " +
			"AND sctuh_used.office_cd = salkey.office_cd " +
			"AND sctuh_used.sal_term_id = salkey.sal_term_id " +
			"AND sctuh_used.sales_no = salkey.sales_no " +

		"group by salkey.sal_open_date " +
		"order by salkey.sal_open_date "


//		"LEFT JOIN " +
//		"( " +
//			// 利用客数
//			"SELECT " +
//				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//				",COALESCE(SUM(sa.sal_head_count), 0) AS head_count " +
//			"FROM " +
//				"hmma02103_stask_sales_temp sa " +
//
//			"WHERE " +
//				"sa.company_cd = /*companyCd*/ " +
//				"AND sa.office_cd = /*officeCd*/ " +
//				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " + 	// 返品伝票区分(購入データ) 返品は除く
//				"AND sa.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
//
//			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//		") sa_head_count " +
//			"ON sa_head_count.company_cd = salkey.company_cd " +
//			"AND sa_head_count.office_cd = salkey.office_cd " +
//			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
//			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "sdate", "edate" })
	public List<SalesReportUsedTicketItemDto> selectSalesUsedChargeTicketDays( Integer companyCd, Integer officeCd, String goodsId, Timestamp sdate, Timestamp edate );



//-------------------------------------------------------------------------------------------------------------


	/**
	 * 指定された担当の月別 コースチケット名取得(利用されたチケット名)
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return コースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group, gds.gds_goods_name, gds.gds_goods_name_kana, gds.gds_goods_id " +
		"FROM " +
		"( " +
			"SELECT " +
				"sac.company_cd, gop.gds_goods_id, max(gop.op_start_date) AS op_start_date " +
			"FROM " +
				"sales_course_tickets_details sac " +

			"INNER JOIN sales sal " +
				"ON sal.company_cd = sac.company_cd " +
				"AND sal.office_cd = sac.used_office_cd " +
				"AND sal.sal_term_id = sac.used_term_id " +
				"AND sal.sales_no = sac.used_sales_no " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date BETWEEN /*startMonth*/ AND /*endMonth*/ " +

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sal.company_cd " +
				"AND gop.gds_goods_id = sac.goods_id " +
				//"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
				//"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sac.company_cd " +
				"AND staf.office_cd = sac.used_office_cd " +
				"AND staf.term_id = sac.used_term_id " +
				"AND staf.sales_no = sac.used_sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sac.company_cd = /*companyCd*/ " +
				"AND sac.used_office_cd = /*officeCd*/ " +
				"AND sac.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				//"AND TO_CHAR(sac.used_date, 'yyyymmdd') >= TO_CHAR(CAST(/*startMonth*/ AS timestamp), 'yyyymmdd') " +
				//"AND TO_CHAR(sac.used_date, 'yyyymmdd') <= TO_CHAR(CAST(/*endMonth*/ AS timestamp), 'yyyymmdd') " +
			"GROUP BY sac.company_cd, gop.gds_goods_id " +
			"ORDER BY sac.company_cd, gop.gds_goods_id " +
		") sctd " +

		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = sctd.company_cd " +
			"AND gds.gds_goods_id = sctd.gds_goods_id " +
			"AND gds.op_start_date = sctd.op_start_date " +
//			"AND gds.op_start_date <= /*startMonth*/ " +		// 月始 が 期間化開始日時 より後
//			"AND gds.op_end_date > /*startMonth*/ "				// 月始 が 期間化終了日時 より前
		"UNION " +
			"(" +
				"SELECT " +
					"gds.gds_goods_group, " +
					"gds.gds_goods_name, " +
					"gds.gds_goods_name_kana, " +
					"gds.gds_goods_id " +
				"FROM " +
			"(" +
				"SELECT " +
					"smmft.company_cd, " +
					"gop.gds_goods_id, " +
					"max(gop.op_start_date) as op_start_date " +
				"FROM " +
				"sales_monthly_membership_fee_tickets smmft " +

				"INNER JOIN sales sal " +
					"ON sal.company_cd = smmft.company_cd " +
					"AND sal.office_cd = smmft.used_office_cd " +
					"AND sal.sal_term_id = smmft.used_term_id " +
					"AND sal.sales_no = smmft.used_sales_no " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startMonth*/ AND /*endMonth*/ " +

				"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
					"ON smmfg.company_cd = smmft.company_cd " +
					"AND smmfg.office_cd = smmft.office_cd " +
					"AND smmfg.term_id = smmft.term_id " +
					"AND smmfg.smmfg_no = smmft.smmfg_no " +
				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = smmfg.goods_id " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = smmft.company_cd " +
					"AND staf.smmft_office_cd = smmft.office_cd " +
					"AND staf.smmft_term_id = smmft.term_id " +
					"AND staf.sales_no = smmft.used_sales_no " +
					"AND staf.smmfp_no = smmft.smmfp_no " +
					"AND staf.smmft_no = smmft.smmft_no " +
					"AND staf.smmfg_no = smmft.smmfg_no " +
					"AND staf.smmft_regist_kbn = smmft.regist_kbn " +
					"AND staf.ha_user_id =  /*haUserId*/ " +

				"WHERE " +
					"smmft.company_cd = /*companyCd*/ " +
					"AND smmft.used_office_cd = /*officeCd*/ " +
					"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
				"GROUP BY " +
					"smmft.company_cd, " +
					"gop.gds_goods_id " +
				"ORDER BY " +
					"smmft.company_cd, " +
					"gop.gds_goods_id ) smmft1 " +

				"INNER JOIN goods_of_period gds " +
					"on gds.company_cd = smmft1.company_cd " +
					"and gds.gds_goods_id = smmft1.gds_goods_id " +
					"and gds.op_start_date = smmft1.op_start_date " +
				"ORDER BY " +
					"gds.gds_goods_name_kana, " +
					"gds.gds_goods_group, " +
					"gds.gds_goods_id, " +
					"gds.gds_goods_name " +
		") "
			)
	@Arguments( { "companyCd", "officeCd",  "startMonth", "endMonth", "haUserId" })
	public List<GoodsDto> selectTantouSalesUsedCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された担当の日別 コースチケット別 施術時間、利用額、客数 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return コースチケット別 施術時間、利用額、客数 取得
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctd_tickets.working_mins),0) AS working_mins " +			// 販売時施術時間
			",COALESCE(SUM(sctd_tickets.sale_proceeds),0) AS sale_proceeds " +		// 売上金額
			",COALESCE(SUM(sa_head_count.head_count),0) AS head_count " +			// 利用人数

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			// 販売済コースチケット明細が存在すること
			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
//				"AND sctd.used_date = /*date*/ " +			// 利用日(営業日)
//				"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) " +
				"AND sctd.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 施術時間、利用額
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"SUM(EXTRACT(EPOCH FROM CAST(staf.working_mins AS timestamp with time zone)) / 60) AS working_mins, " +
				"COALESCE(SUM(staf.sale_proceeds), 0) AS sale_proceeds " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +
				"AND staf.sales_details_no IS NULL " +
				"AND staf.use_kbn= '" + HmConst.USE_KBN_COURSE_USED + "' " +
				"AND staf.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)
			"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sctd_tickets " +
			"ON sctd_tickets.company_cd = salkey.company_cd " +
			"AND sctd_tickets.office_cd = salkey.office_cd " +
			"AND sctd_tickets.sal_term_id = salkey.sal_term_id " +
			"AND sctd_tickets.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 利用客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(MAX(sal.sal_head_count), 0) AS head_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sale_proceeds > 0 " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no " +

		"UNION " +
		"(" +
		"SELECT " +
			"coalesce(SUM(smmft_tickets.working_mins), 0) as working_mins ," +
			"coalesce(SUM(smmft_tickets.sale_proceeds), 0) as sale_proceeds ," +
			"coalesce(SUM(sa_head_count.head_count), 0) as head_count " +
		"FROM " +
		"(" +
			"SELECT " +
			"sal.company_cd," +
			"sal.office_cd," +
			"sal.sal_term_id," +
			"sal.sales_no " +
		"FROM " +
			"hmma02103_stask_sales_temp sal " +

			"INNER JOIN sales_monthly_membership_fee_tickets smmft " +
			"ON smmft.company_cd = sal.company_cd " +
			"AND smmft.used_office_cd = sal.office_cd " +
			"AND smmft.used_term_id = sal.sal_term_id " +
			"AND smmft.used_sales_no = sal.sales_no " +
			"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

			"INNER JOIN sales_monthly_membership_fee_goods smmfg " +
				"ON smmfg.company_cd = smmft.company_cd " +
				"AND smmfg.office_cd = smmft.office_cd " +
				"AND smmfg.term_id = smmft.term_id " +
				"AND smmfg.smmfg_no = smmft.smmfg_no " +
				"AND smmfg.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)
//					and smmfg.sales_no = smmft.used_sales_no

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no ) salkey " +
		"LEFT JOIN " +
		"(" +
			"SELECT " +
			"sal.company_cd, " +
			"sal.office_cd, " +
			"sal.sal_term_id, " +
			"sal.sales_no, " +
			"SUM(extract(EPOCH from cast(staf.working_mins as timestamp with time zone)) / 60) as working_mins, " +
			"coalesce(SUM(staf.sale_proceeds), 0) as sale_proceeds " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +
				"AND staf.sales_details_no IS NULL " +
				"AND staf.use_kbn= '" + HmConst.USE_KBN_COURSE_USED + "' " +
				"AND staf.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no ) smmft_tickets  " +
		"ON smmft_tickets.company_cd = salkey.company_cd " +
		"AND smmft_tickets.office_cd = salkey.office_cd " +
		"AND smmft_tickets.sal_term_id = salkey.sal_term_id " +
		"AND smmft_tickets.sales_no = salkey.sales_no " +
		"LEFT JOIN (" +
			"SELECT " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no , " +
				"coalesce(MAX(sal.sal_head_count), 0) as head_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

				"inner join hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sale_proceeds > 0 " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no ) sa_head_count " +
		"ON sa_head_count.company_cd = salkey.company_cd " +
		"AND sa_head_count.office_cd = salkey.office_cd " +
		"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
		"AND sa_head_count.sales_no = salkey.sales_no " +
	")"
	+ "ORDER BY working_mins DESC, sale_proceeds DESC, head_count DESC "

	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId", "goodsId" })
	public SalesReportUsedTicketItemDto selectTantouSalesUsedCourseTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId );


	/**
	 * 指定された担当の月別 チャージチケット名取得(利用されたチケット名)
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return チャージチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_id, gds.gds_goods_name, gds.gds_goods_group " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, gop.gds_goods_id, max(gop.op_start_date) AS op_start_date " +

			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN sales_charge_tickets_used_history used " +
				"ON used.company_cd = sal.company_cd " +
				"AND used.office_cd = sal.office_cd " +
				"AND used.term_id = sal.sal_term_id " +
				"AND used.sales_no = sal.sales_no " +
				"AND used.returned_flg = false " +

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sal.company_cd " +
				"AND gop.gds_goods_id = used.goods_id " +
				//"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
				//"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"INNER JOIN hmma02103_stask_sales_staff_temp staf "+
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date >= /*startMonth*/ " +
				"AND sal.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sal.company_cd, gop.gds_goods_id " +
			"ORDER BY sal.company_cd, gop.gds_goods_id " +
		") gdsid " +

		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = gdsid.company_cd " +
			"AND gds.gds_goods_id = gdsid.gds_goods_id " +
			"AND gds.op_start_date = gdsid.op_start_date "
//			"AND gds.op_start_date <= /*startMonth*/ " +		// 月始 が 期間化開始日時 より後
//			"AND gds.op_end_date > /*startMonth*/ "				// 月始 が 期間化終了日時 より前
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
	public List<GoodsDto> selectTantouSalesUsedChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された担当の日別 チャージチケット別 利用額、客数 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return チャージチケット別 利用額、客数 取得
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctuh_used.used_price),0) AS used_price " +			// 利用済み金額
			",COALESCE(SUM(sa_head_count.head_count),0) AS head_count " +		// 利用人数
			",COALESCE(SUM(sctuh_used.used_price_dec),0) AS used_price_dec " +			// 利用済み金額

		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			"INNER JOIN sales_charge_tickets_used_history used " +
				"ON used.company_cd = sal.company_cd " +
				"AND used.office_cd = sal.office_cd " +
				"AND used.term_id = sal.sal_term_id " +
				"AND used.sales_no = sal.sales_no " +
				"AND used.returned_flg = false " +
				"AND used.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 利用額
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//				",COALESCE(SUM(used.used_price), 0) AS used_price " +		// 利用済み金額
				",COALESCE(SUM(staf.sale_proceeds_charge), 0) AS used_price " +	// 利用済み金額
				",COALESCE(SUM((CAST((staf.sale_proceeds_charge * used.used_price) AS decimal) / CAST(sal.sal_use_charge AS decimal))), 0) AS used_price_dec " +	// 利用済み金額
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

//			"INNER JOIN sales_charge_tickets_used_history used " +
//				"ON used.company_cd = sal.company_cd " +
//				"AND used.office_cd = sal.office_cd " +
//				"AND used.term_id = sal.sal_term_id " +
//				"AND used.sales_no = sal.sales_no " +
//				"AND used.returned_flg = false " +
//				"AND used.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)
			// インポート時には同一会員＋同一端末＋同一商品の複数チケットがありうる
			"INNER JOIN (" +
				"SELECT company_cd, office_cd, term_id, sales_no, COALESCE(SUM(used_price), 0) AS used_price " +
				"FROM sales_charge_tickets_used_history used " +
				"WHERE used.company_cd = /*companyCd*/ " +
					"AND used.office_cd = /*officeCd*/ " +
					"AND used.returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND used.goods_id = /*goodsId*/ " +		// 商品ID(コースチケット)
					"GROUP BY company_cd, office_cd, term_id, sales_no " +
			") used " +
				"ON used.company_cd = sal.company_cd " +
				"AND used.office_cd = sal.office_cd " +
				"AND used.term_id = sal.sal_term_id " +
				"AND used.sales_no = sal.sales_no " +

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
				"AND sal.sal_use_charge <> 0 " +//チャージ利用金額0円の会計は対象外にする。

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sctuh_used " +
			"ON sctuh_used.company_cd = salkey.company_cd " +
			"AND sctuh_used.office_cd = salkey.office_cd " +
			"AND sctuh_used.sal_term_id = salkey.sal_term_id " +
			"AND sctuh_used.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 利用客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count), 0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sale_proceeds > 0 " +
					"AND staf.ha_user_id = /*haUserId*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") stafkey " +
			"INNER JOIN  hmma02103_stask_sales_temp sal " +
				"ON sal.company_cd = stafkey.company_cd " +
				"AND sal.office_cd = stafkey.office_cd " +
				"AND sal.sal_term_id = stafkey.sal_term_id " +
				"AND sal.sales_no = stafkey.sales_no " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sa_head_count " +
			"ON sa_head_count.company_cd = salkey.company_cd " +
			"AND sa_head_count.office_cd = salkey.office_cd " +
			"AND sa_head_count.sal_term_id = salkey.sal_term_id " +
			"AND sa_head_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId", "goodsId" })
	public SalesReportUsedTicketItemDto selectTantouSalesUsedChargeTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId );


}
