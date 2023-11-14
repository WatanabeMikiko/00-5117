/**
 * 店舗、担当ごと金種別帳票
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesDto;
import jp.co.groony.hm.dto.SalesReportMoneyTypesTicketDto;

/**
 * 店舗、担当ごと金種別帳票 Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportMoneyTypesDto.class)
public interface SalesReportMoneyTypesDao {

	/**
	 * クレジットの決済種別タプル文字列
	 */
	public String tupleSettlementCredit =
			"('" + HmConst.SETTLEMENT_CREDIT + "','" + HmConst.SETTLEMENT_CREDIT_VERITRANS + "','" + HmConst.SETTLEMENT_CREDIT_ROBOT_PAYMENT + "')";

//###  3.1  現金売上
	/**
	 * 指定された店舗の日別 金種別売上[現金] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売上[現金]
	 */
	@Sql(
		"SELECT " +
			"salkey.sal_open_date " +
			",COALESCE(SUM(salkey.sale_proceeds),0) AS total_sales " +					// 総売上
//			",COALESCE(SUM(saldata.head_count),0) AS total_head " +						// 総来客数
			",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
			",COALESCE(SUM(salkey.sale_proceeds_cash),0) AS total_money " +			// 現金売上
			",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
			",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
			",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
			",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
			",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
			",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
			",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
			",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
			",COALESCE(SUM(salkey.company_sales), 0) AS company_sales " +		// 社販金額
			",COALESCE(SUM(salkey.company_count), 0) AS company_count " +		// 社販客数
			",COALESCE(SUM(salkey.sal_settlement_fee), 0) AS sal_settlement_fee " +		// 手数料（ECサイト）
			",COALESCE(SUM(salkey.sal_postage), 0) AS sal_postage " +		// 送料（ECサイト）
		"FROM  " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +

				",COALESCE(sal.sal_sale_proceeds,0) AS sale_proceeds " +				// 売上金額
				",COALESCE(sal.sal_sale_proceeds_cash,0) AS sale_proceeds_cash " +		// 売上金額[現金]
				",COALESCE(case when sal.sal_method_cd not in " + tupleSettlementCredit + " then sal.sal_settlement_fee else 0 end,0) AS sal_settlement_fee " +		// 手数料（ECサイト）
				",COALESCE(case when sal.sal_method_cd not in " + tupleSettlementCredit + " then sal.sal_postage else 0 end,0) AS sal_postage " +		// 送料（ECサイト）

				",COALESCE(case when sal.sal_company_sales_flag = true then sal.sal_sale_proceeds_cash else 0 end, 0) AS company_sales " +		// 売上金額[現金] 社販フラグ：true(社販)
				",COALESCE(case when sal.sal_company_sales_flag = true and sal.sal_sale_proceeds_cash <> 0 then sal.sal_head_count else 0 end, 0) AS company_count " +		// 社販売上 社販客数

			"FROM " +
				"hmma02103_stask_sales_temp sal " +
//			// 売上明細が存在すること
//			"INNER JOIN sales_details sad " +
//				"ON sad.company_cd = sal.company_cd " +
//				"AND sad.office_cd = sal.office_cd " +
//				"AND sad.sad_term_id = sal.sal_term_id " +
//				"AND sad.sales_no = sal.sales_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date between /*sdate*/ and /*edate*/ " +	// 指定日付ごとに検索を行う

			//"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

//		"INNER JOIN " +
//		"( " +
//			// 売上出力項目取得
//			"SELECT " +
//				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//				",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +				// 売上金額
////				",COALESCE(SUM(sal.sal_head_count),0) AS head_count " +						// 来店人数
//				",COALESCE(SUM(sal.sal_sale_proceeds_cash),0) AS sale_proceeds_cash " +		// 売上金額[現金]
//				",COALESCE(SUM(case when sal.sal_method_cd != '" + HmConst.SETTLEMENT_CREDIT + "' then sal.sal_settlement_fee else 0 end),0) AS sal_settlement_fee " +		// 手数料（ECサイト）
//				",COALESCE(SUM(case when sal.sal_method_cd != '" + HmConst.SETTLEMENT_CREDIT + "' then sal.sal_postage else 0 end),0) AS sal_postage " +		// 送料（ECサイト）
//			"FROM " +
//				"hmma02103_stask_sales_temp sal " +
//			"WHERE " +
//				"sal.company_cd = /*companyCd*/  " +
//				"AND sal.office_cd = /*officeCd*/ " +
//				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//				"AND sal.sal_open_date between /*sdate*/ and /*edate*/ " +
//			//"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//		") saldata " +
//			"ON saldata.company_cd = salkey.company_cd " +
//			"AND saldata.office_cd = salkey.office_cd " +
//			"AND saldata.sal_term_id = salkey.sal_term_id " +
//			"AND saldata.sales_no = salkey.sales_no " +

		"left outer join " +
		"( " +
//			// 売上客数
//			"SELECT " +
//				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
//				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
//			"FROM " +
//			"( " +
//				"SELECT " +
//					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//				"FROM " +
//					"hmma02103_stask_sales_temp sal " +
//
//				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
//					"ON sd.company_cd = sal.company_cd " +
//					"AND sd.office_cd = sal.office_cd " +
//					"AND sd.sad_term_id = sal.sal_term_id " +
//					"AND sd.sales_no = sal.sales_no " +
//
//				"WHERE " +
//					"sal.company_cd = /*companyCd*/ " +
//					"AND sal.office_cd = /*officeCd*/ " +
//					"AND sal.sal_open_date between /*sdate*/ and /*edate*/ " +		// 売上営業日が対象日付
//					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//			") salkey " +
//
//			"INNER JOIN hmma02103_stask_sales_temp sa " +
//				"ON sa.company_cd = salkey.company_cd " +
//				"AND sa.office_cd = salkey.office_cd " +
//				"AND sa.sal_term_id = salkey.sal_term_id " +
//				"AND sa.sales_no = salkey.sales_no " +
//			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
//
//			"UNION " +

			// コースチケット利用客数
//			// 売上客数
//			"SELECT " +
//				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
//				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
//			"FROM " +
//			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(sal.sal_head_count,0) AS head_count " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
//				"INNER JOIN sales_course_tickets_details sd " +
//					"ON sd.company_cd = sal.company_cd " +
//					"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
//					"AND sd.used_term_id = sal.sal_term_id " +		// 利用した端末ID
//					"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
//					"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date between /*sdate*/ and /*edate*/ " +		// 売上営業日が対象日付
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く

					"and ( " +
					//売上明細あり
					"exists (" +
					"select 1 from hmma02103_stask_sales_details_temp sad " +
					"where " +
					"sad.company_cd = sal.company_cd " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no) " +

					//または、コースチケット利用
					"or exists ( " +
					"select 1 from sales_course_tickets_details sd " +
					"where " +
					"sd.company_cd = sal.company_cd " +
					"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
					"AND sd.used_term_id = sal.sal_term_id " +		// 利用した端末ID
					"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
					"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "') " +		// 利用済み区分：1(利用済み)
					") " +
				//"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//			") salkey " +
//
//			"INNER JOIN hmma02103_stask_sales_temp sa " +
//				"ON sa.company_cd = salkey.company_cd " +
//				"AND sa.office_cd = salkey.office_cd " +
//				"AND sa.sal_term_id = salkey.sal_term_id " +
//				"AND sa.sales_no = salkey.sales_no " +
//			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

		") salcount " +
			"ON salcount.company_cd = salkey.company_cd " +
			"AND salcount.office_cd = salkey.office_cd " +
			"AND salcount.sal_term_id = salkey.sal_term_id " +
			"AND salcount.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS nominate_tech " +	// 売上金額[現金]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"INNER JOIN hmma02103_stask_reservation_temp rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号

			"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +					// 指名フラグ:true(指名)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +							// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_tech " +
			"ON sd_nominate_tech.company_cd = salkey.company_cd " +
			"AND sd_nominate_tech.office_cd = salkey.office_cd " +
			"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名料金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS nominate_price " +	// 売上金額[現金]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_price " +
			"ON sd_nominate_price.company_cd = salkey.company_cd " +
			"AND sd_nominate_price.office_cd = salkey.office_cd " +
			"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS nominate_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN hmma02103_stask_reservation_temp rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号

			"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +					// 指名フラグ:true(指名)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +
				"AND staf.sale_proceeds_cash <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +				// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_count " +
			"ON sd_nominate_count.company_cd = salkey.company_cd " +
			"AND sd_nominate_count.office_cd = salkey.office_cd " +
			"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS free_tech " +		// 売上金額[現金]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
				"AND gop.op_start_date <= sa.sal_sales_date " + 							// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +								// 売上日時 が 期間化終了日時 より前

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +			// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +			// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +					// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
//				"AND rss.nominate_flg = false " +					// 指名フラグ:false(指名なし)
//
//			"INNER JOIN sales_staff staf " +
//				"ON staf.company_cd = sa.company_cd " +
//				"AND staf.office_cd = sa.office_cd " +
//				"AND staf.term_id = sa.sal_term_id " +
//				"AND staf.sales_no = sa.sales_no " +
//				"AND staf.sales_details_no = sad.sales_details_no " +
//				"AND staf.ha_user_id = rss.ha_user_id " +

			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +							// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_tech " +
			"ON sd_free_tech.company_cd = salkey.company_cd " +
			"AND sd_free_tech.office_cd = salkey.office_cd " +
			"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS free_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +				// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
//				"AND rss.nominate_flg = false " +					// 指名フラグ:false(指名なし)

			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +
				"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
					"AND ss.sale_proceeds_cash <> 0 " +
			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +							// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_count " +
			"ON sd_free_count.company_cd = salkey.company_cd " +
			"AND sd_free_count.office_cd = salkey.office_cd " +
			"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 入会金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS entrance_price " + 	// 売上金額[現金]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
				"AND gop.op_start_date <= sa.sal_sales_date " +			// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_entrance_price " +
			"ON sd_entrance_price.company_cd = salkey.company_cd " +
			"AND sd_entrance_price.office_cd = salkey.office_cd " +
			"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_entrance_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販売上 店販
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS sell_sales " +	// 売上金額[現金]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sell_sales " +
			"ON sd_sell_sales.company_cd = salkey.company_cd " +
			"AND sd_sell_sales.office_cd = salkey.office_cd " +
			"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_sell_sales.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販売上 店販客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS sell_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
				"AND sad.sad_sale_proceeds_cash <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sell_count " +
			"ON sd_sell_count.company_cd = salkey.company_cd " +
			"AND sd_sell_count.office_cd = salkey.office_cd " +
			"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_sell_count.sales_no = salkey.sales_no " +

		"group by salkey.sal_open_date " +
		"order by salkey.sal_open_date "

//		"LEFT JOIN " +
//		"( " +
//			// 社販売上 社販
//			"SELECT " +
//				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//				",COALESCE(SUM(sa.sal_sale_proceeds_cash), 0) AS company_sales " +		// 売上金額[現金]
//
//			"FROM " +
//				"hmma02103_stask_sales_temp sa " +
//
//			"WHERE " +
//				"sa.company_cd = /*companyCd*/ " +
//				"AND sa.office_cd = /*officeCd*/ " +
//				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//				"AND sa.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
//				"AND sa.sal_open_date = /*date*/ " +
//
//			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//		") sd_company_sales " +
//			"ON sd_company_sales.company_cd = salkey.company_cd " +
//			"AND sd_company_sales.office_cd = salkey.office_cd " +
//			"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
//			"AND sd_company_sales.sales_no = salkey.sales_no " +

//		"LEFT JOIN " +
//		"( " +
//			// 社販売上 社販客数
//			"SELECT " +
//				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//				",COALESCE(SUM(sa.sal_head_count), 0) AS company_count " +
//			"FROM " +
//				"hmma02103_stask_sales_temp sa " +
//
//			"WHERE " +
//				"sa.company_cd = /*companyCd*/ " +
//				"AND sa.office_cd = /*officeCd*/ " +
//				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//				"AND sa.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
//				"AND sa.sal_open_date = /*date*/ " +
//				"AND sa.sal_sale_proceeds_cash <> 0 " +
//
//			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
//		") sd_company_count " +
//			"ON sd_company_count.company_cd = salkey.company_cd " +
//			"AND sd_company_count.office_cd = salkey.office_cd " +
//			"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
//			"AND sd_company_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "sdate", "edate" })
	public List<SalesReportMoneyTypesDto> selectTenpoSalesProceedsCashDays( Integer companyCd, Integer officeCd, Timestamp sdate , Timestamp edate );


	/**
	 * 指定された店舗の月別 コースチケット名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 商品ID と 商品(コースチケット)名称
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, gop.gds_goods_id, MIN(gop.op_start_date) AS op_start_date " +

			"FROM " +
				"sales sa " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "' " +		// 販売時チケット区分：1(コースチケット)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startMonth*/ " +
				"AND sa.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sa.company_cd, gop.gds_goods_id " +
		") gdsid " +

		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = gdsid.company_cd " +
			"AND gds.gds_goods_id = gdsid.gds_goods_id " +
		    "AND gds.op_start_date = gdsid.op_start_date " +
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<GoodsDto> selectTenpoSalesCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );

	/**
	 * 指定された店舗の日別 コースチケットごと売上[現金]、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return コースチケットごと売上[現金]金額、客数
	 */
	@Sql(
		"SELECT " +
			"sd_course_sales.sal_open_date " +
			",COALESCE(SUM(sd_course_sales.course_sales),0) AS goodsSales " +
			",COALESCE(SUM(sd_course_sales.head_count), 0) AS goodsHeadCount " +

		"FROM " +
//		"( " +
//			// 売上明細が存在する売上キーを抽出
//			"SELECT " +
//				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//			"FROM " +
//				"hmma02103_stask_sales_temp sal " +
//
//			// 売上明細が存在すること
//			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
//				"ON sad.company_cd = sal.company_cd " +
//				"AND sad.office_cd = sal.office_cd " +
//				"AND sad.sad_term_id = sal.sal_term_id " +
//				"AND sad.sales_no = sal.sales_no " +
//
//			"WHERE " +
//				"sal.company_cd = /*companyCd*/ " +
//				"AND sal.office_cd = /*officeCd*/ " +
//				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//				"AND sal.sal_open_date between /*sdate*/ and /*edate*/ " +
//
//			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//		") salkey " +
//
//		"INNER JOIN " +
		"( " +
			// コースチケット 売上金額[現金]
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date " +
				",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS course_sales " +		// 売上金額[現金]
				",COALESCE(MAX(sa.sal_head_count), 0) AS head_count " +					// 客数

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
// 				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
 				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "' " +		// 販売時チケット区分：1(コースチケット)
				"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
				"AND sad.sad_sale_proceeds_cash <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date " +
		") sd_course_sales " +

		"group by sd_course_sales.sal_open_date " +
		"order by sd_course_sales.sal_open_date "

//			"ON sd_course_sales.company_cd = salkey.company_cd " +
//			"AND sd_course_sales.office_cd = salkey.office_cd " +
//			"AND sd_course_sales.sal_term_id = salkey.sal_term_id " +
//			"AND sd_course_sales.sales_no = salkey.sales_no "

	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "sdate", "edate"})
	public List<SalesReportMoneyTypesTicketDto> selectTenpoSalesCourseTicketCashDays( Integer companyCd, Integer officeCd, String goodsId, Timestamp sdate, Timestamp edate );

	/**
	 * 指定された店舗の月別 チャージチケット名称 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 商品ID と 商品(チャージチケット)名称
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name " +
		"FROM " +
		"(" +
			"SELECT " +
				"sa.company_cd, gop.gds_goods_id, MIN(gop.op_start_date) AS op_start_date " +

			"FROM " +
				"sales sa " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "' " +		// 販売時チケット区分：2(チャージチケット)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date >= /*startMonth*/ " +
				"AND sa.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sa.company_cd, gop.gds_goods_id " +
		") gdsid " +

		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = gdsid.company_cd " +
			"AND gds.gds_goods_id = gdsid.gds_goods_id " +
		    "AND gds.op_start_date = gdsid.op_start_date " +
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<GoodsDto> selectTenpoSalesChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );

	/**
	 * 指定された店舗の日別 チャージチケットごと売上[現金]、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 商品ID
	 * @param 対象日付（開始）
	 * @param 対象日付（終了）
	 * @return チャージチケットごと売上[現金]金額、客数
	 */
	@Sql(
		"SELECT " +
			"sd_charge_sales.sal_open_date " +
			",COALESCE(SUM(sd_charge_sales.charge_sales),0) AS goodsSales " +
			",COALESCE(SUM(sd_charge_sales.head_count), 0) AS goodsHeadCount " +

		"FROM " +
//		"( " +
//			// 売上明細が存在する売上キーを抽出
//			"SELECT " +
//				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//			"FROM " +
//				"hmma02103_stask_sales_temp sal " +
//
//			// 売上明細が存在すること
//			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
//				"ON sad.company_cd = sal.company_cd " +
//				"AND sad.office_cd = sal.office_cd " +
//				"AND sad.sad_term_id = sal.sal_term_id " +
//				"AND sad.sales_no = sal.sales_no " +
//
//			"WHERE " +
//				"sal.company_cd = /*companyCd*/ " +
//				"AND sal.office_cd = /*officeCd*/ " +
//				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//				"AND sal.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
//			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
//		") salkey " +
//
//		"INNER JOIN " +
		"( " +
			// チャージチケット 売上金額[現金]
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no, sa.sal_open_date " +
				",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS charge_sales " +		// 売上金額[現金]
				",COALESCE(MAX(sa.sal_head_count), 0) AS head_count " +					// 客数

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "' " +		// 販売時チケット区分：2(チャージチケット)
				"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
				"AND sad.sad_sale_proceeds_cash <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date between /*sdate*/ and /*edate*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no,sa.sal_open_date " +
		") sd_charge_sales " +

		"group by sd_charge_sales.sal_open_date " +
		"order by sd_charge_sales.sal_open_date "

//			"ON sd_charge_sales.company_cd = salkey.company_cd " +
//			"AND sd_charge_sales.office_cd = salkey.office_cd " +
//			"AND sd_charge_sales.sal_term_id = salkey.sal_term_id " +
//			"AND sd_charge_sales.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "goodsId", "sdate", "edate" })
	public List<SalesReportMoneyTypesTicketDto> selectTenpoSalesChargeTicketCashDays( Integer companyCd, Integer officeCd, String goodsId, Timestamp sdate, Timestamp edate );


//###  3.2  クレジット売上
	/**
	 * 指定された店舗の日別 金種別売上[クレジット] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売上[クレジット]
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(saldata.sale_proceeds),0) AS total_sales " +					// 総売上
//			",COALESCE(SUM(saldata.head_count),0) AS total_head " +						// 総来客数
			",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
			",COALESCE(SUM(saldata.sale_proceeds_credit),0) AS total_money " +			// クレジット売上
			",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
			",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
			",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
			",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
			",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
			",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
			",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
			",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
			",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
			",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数
			",COALESCE(SUM(saldata.sal_settlement_fee), 0) AS sal_settlement_fee " +		// 手数料（ECサイト）
			",COALESCE(SUM(saldata.sal_postage), 0) AS sal_postage " +		// 送料（ECサイト）

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

//			// 売上明細が存在すること
//			"INNER JOIN sales_details sad " +
//				"ON sad.company_cd = sal.company_cd " +
//				"AND sad.office_cd = sal.office_cd " +
//				"AND sad.sad_term_id = sal.sal_term_id " +
//				"AND sad.sales_no = sal.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			// 売上出力項目取得
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +		// 売上金額
//				",COALESCE(SUM(sal.sal_head_count),0) AS head_count " +				// 来店人数
				",COALESCE(SUM(sal.sal_sale_proceeds_credit),0) AS sale_proceeds_credit " +	// 売上金額[クレジット]
				",COALESCE(SUM(case when sal.sal_method_cd in " + tupleSettlementCredit + " then sal.sal_settlement_fee else 0 end),0) AS sal_settlement_fee " +		// 手数料（ECサイト）
				",COALESCE(SUM(case when sal.sal_method_cd in " + tupleSettlementCredit + " then sal.sal_postage else 0 end),0) AS sal_postage " +		// 送料（ECサイト）
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") saldata " +
			"ON saldata.company_cd = salkey.company_cd " +
			"AND saldata.office_cd = salkey.office_cd " +
			"AND saldata.sal_term_id = salkey.sal_term_id " +
			"AND saldata.sales_no = salkey.sales_no " +

		"INNER JOIN " +
		"( " +
			// 売上客数
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +

				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN hmma02103_stask_sales_temp sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

			"UNION " +

			// チケット利用客数
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN sales_course_tickets_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
					"AND sd.used_term_id = sal.sal_term_id " +		// 利用した端末ID
					"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
					"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN hmma02103_stask_sales_temp sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

		") salcount " +
			"ON salcount.company_cd = salkey.company_cd " +
			"AND salcount.office_cd = salkey.office_cd " +
			"AND salcount.sal_term_id = salkey.sal_term_id " +
			"AND salcount.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS nominate_tech  " +	// 売上金額[クレジット]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"INNER JOIN hmma02103_stask_reservation_temp rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +				// 会計したレシート番号

			"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_tech "+
			"ON sd_nominate_tech.company_cd = salkey.company_cd " +
			"AND sd_nominate_tech.office_cd = salkey.office_cd " +
			"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名料金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS nominate_price " +	// 売上金額[クレジット]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_price " +
			"ON sd_nominate_price.company_cd = salkey.company_cd " +
			"AND sd_nominate_price.office_cd = salkey.office_cd " +
			"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS nominate_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN hmma02103_stask_reservation_temp rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +				// 会計したレシート番号

			"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +
				"AND staf.sale_proceeds_credit <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ "+
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_count " +
			"ON sd_nominate_count.company_cd = salkey.company_cd " +
			"AND sd_nominate_count.office_cd = salkey.office_cd " +
			"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS free_tech " +		// 売上金額[クレジット]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)

				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +				// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
//				"AND rss.nominate_flg = false  " +					// 指名フラグ:false(指名なし)
//
//			"INNER JOIN sales_staff staf " +
//				"ON staf.company_cd = sa.company_cd " +
//				"AND staf.office_cd = sa.office_cd " +
//				"AND staf.term_id = sa.sal_term_id " +
//				"AND staf.sales_no = sa.sales_no " +
//				"AND staf.sales_details_no = sad.sales_details_no " +
//				"AND staf.ha_user_id = rss.ha_user_id " +

			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_tech " +
			"ON sd_free_tech.company_cd = salkey.company_cd " +
			"AND sd_free_tech.office_cd = salkey.office_cd " +
			"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS free_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +				// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
//				"AND rss.nominate_flg = false " +					// 指名フラグ:false(指名なし)


			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +
				"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
					"AND ss.sale_proceeds_credit <> 0 " +
			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +


			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_count " +
			"ON sd_free_count.company_cd = salkey.company_cd " +
			"AND sd_free_count.office_cd = salkey.office_cd " +
			"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 入会金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS entrance_price  " +		// 売上金額[クレジット]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_entrance_price " +
			"ON sd_entrance_price.company_cd = salkey.company_cd " +
			"AND sd_entrance_price.office_cd = salkey.office_cd " +
			"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_entrance_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販売上 店販
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS sell_sales " +		// 売上金額[クレジット]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sell_sales " +
			"ON sd_sell_sales.company_cd = salkey.company_cd " +
			"AND sd_sell_sales.office_cd = salkey.office_cd " +
			"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_sell_sales.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販売上 店販客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS sell_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
				"AND sad.sad_sale_proceeds_credit <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ "+
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sell_count " +
			"ON sd_sell_count.company_cd = salkey.company_cd " +
			"AND sd_sell_count.office_cd = salkey.office_cd " +
			"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_sell_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 社販売上 社販
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sa.sal_sale_proceeds_credit), 0) AS company_sales " +	// 売上金額[クレジット]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_company_sales " +
			"ON sd_company_sales.company_cd = salkey.company_cd " +
			"AND sd_company_sales.office_cd = salkey.office_cd " +
			"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_company_sales.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 社販売上 社販客数
			"SELECT "+
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no "+
				",COALESCE(SUM(sa.sal_head_count), 0) AS company_count "+
			"FROM "+
				"hmma02103_stask_sales_temp sa "+

			"WHERE "+
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ "+
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
				"AND sa.sal_open_date = /*date*/ " +
				"AND sa.sal_sale_proceeds_credit <> 0 " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_company_count " +
			"ON sd_company_count.company_cd = salkey.company_cd " +
			"AND sd_company_count.office_cd = salkey.office_cd " +
			"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_company_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public SalesReportMoneyTypesDto selectTenpoSalesProceedsCreditDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された店舗の日別 コースチケットごと売上[クレジット]、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケットごと売上[クレジット]金額、客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_course_sales.course_sales),0) AS goodsSales " +
			",COALESCE(SUM(sd_course_sales.head_count), 0) AS goodsHeadCount " +

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			// 売上明細が存在すること
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			// コースチケット 売上金額[クレジット]
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS course_sales " +	// 売上金額[クレジット]
				",COALESCE(MAX(sa.sal_head_count), 0) AS head_count " +		// 客数
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
//				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "' " +		// 販売時チケット区分：1(コースチケット)
				"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
				"AND sad.sad_sale_proceeds_credit <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_course_sales " +
			"ON sd_course_sales.company_cd = salkey.company_cd " +
			"AND sd_course_sales.office_cd = salkey.office_cd " +
			"AND sd_course_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_course_sales.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public SalesReportMoneyTypesTicketDto selectTenpoSalesCourseTicketCreditDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 チャージチケットごと売上[クレジット]、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケットごと売上[クレジット]金額、客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_charge_sales.charge_sales),0) AS goodsSales " +
			",COALESCE(SUM(sd_charge_sales.head_count), 0) AS goodsHeadCount " +
		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			// 売上明細が存在すること
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND NOT EXISTS ( " +    //返品元を除く
                "SELECT 1 FROM hmma02103_stask_sales_temp s1 " +
                "WHERE s1.company_cd =sal.company_cd " +
                "AND s1.sal_returned_office_cd = sal.office_cd " +
                "AND s1.sal_returned_term_id = sal.sal_term_id " +
                "AND s1.sal_returned_resheet_no = sal.sales_no " +
            ") " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +		// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

	"INNER JOIN " +
	"( " +
		// チャージチケット 売上金額[クレジット]
		"SELECT " +
			"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS charge_sales " + 		// 売上金額[クレジット]
			",COALESCE(MAX(sa.sal_head_count), 0) AS head_count " +		// 客数

		"FROM " +
			"hmma02103_stask_sales_temp sa " +

		"INNER JOIN hmma02103_stask_sales_details_temp sad " +
			"ON  sad.company_cd = sa.company_cd " +
			"AND sad.sales_no = sa.sales_no " +
			"AND sad.office_cd = sa.office_cd " +
			"AND sad.sad_term_id = sa.sal_term_id " +
//			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "' " +		// 販売時チケット区分：2(チャージチケット)
			"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
			"AND sad.sad_sale_proceeds_credit > 0 " +

		"WHERE " +
			"sa.company_cd = /*companyCd*/ " +
			"AND sa.office_cd = /*officeCd*/ " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date = /*date*/ " +

		"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
	") sd_charge_sales " +
		"ON sd_charge_sales.company_cd = salkey.company_cd " +
		"AND sd_charge_sales.office_cd = salkey.office_cd " +
		"AND sd_charge_sales.sal_term_id = salkey.sal_term_id " +
		"AND sd_charge_sales.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public SalesReportMoneyTypesTicketDto selectTenpoSalesChargeTicketCreditDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


//###  3.3  金券売上
	/**
	 * 指定された店舗の日別 金種別売上[金券] 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 売上[金券]
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(saldata.sale_proceeds),0) AS total_sales " +					// 総売上
//			",COALESCE(SUM(saldata.head_count),0) AS total_head " +						// 総来客数
			",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
			",COALESCE(SUM(saldata.sale_proceeds_ticket),0) AS total_money " +			// 金券売上
			",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
			",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
			",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
			",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
			",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
			",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
			",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
			",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
			",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
			",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

//			// 売上明細が存在すること
//			"INNER JOIN sales_details sad " +
//				"ON sad.company_cd = sal.company_cd " +
//				"AND sad.office_cd = sal.office_cd " +
//				"AND sad.sad_term_id = sal.sal_term_id " +
//				"AND sad.sales_no = sal.sales_no " +

			"WHERE "+
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			// 売上出力項目取得
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds  " +				// 売上金額
				",COALESCE(SUM(sal.sal_head_count),0) AS head_count " +						// 来店人数
				",COALESCE(SUM(sal.sal_sale_proceeds_ticket),0) AS sale_proceeds_ticket " +	// 売上金額[金券]
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") saldata " +
			"ON saldata.company_cd = salkey.company_cd " +
			"AND saldata.office_cd = salkey.office_cd " +
			"AND saldata.sal_term_id = salkey.sal_term_id " +
			"AND saldata.sales_no = salkey.sales_no " +

		"INNER JOIN " +
		"( " +
			// 売上客数
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +

				"INNER JOIN hmma02103_stask_sales_details_temp sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN hmma02103_stask_sales_temp sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

			"UNION  " +

			// チケット利用客数
			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN sales_course_tickets_details sd " +
					"ON sd.company_cd = sal.company_cd " +
					"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
					"AND sd.used_term_id = sal.sal_term_id " +		// 利用した端末ID
					"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
					"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date = /*date*/ " +		// 売上営業日が対象日付
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN hmma02103_stask_sales_temp sa " +
				"ON sa.company_cd = salkey.company_cd " +
				"AND sa.office_cd = salkey.office_cd " +
				"AND sa.sal_term_id = salkey.sal_term_id " +
				"AND sa.sales_no = salkey.sales_no " +
			"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

		") salcount " +
			"ON salcount.company_cd = salkey.company_cd " +
			"AND salcount.office_cd = salkey.office_cd " +
			"AND salcount.sal_term_id = salkey.sal_term_id " +
			"AND salcount.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS nominate_tech " + 		// 売上金額[金券]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
				"AND gop.op_start_date <= sa.sal_sales_date " +			// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

			"INNER JOIN hmma02103_stask_reservation_temp rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号

			"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +	// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_tech " +
			"ON sd_nominate_tech.company_cd = salkey.company_cd " +
			"AND sd_nominate_tech.office_cd = salkey.office_cd " +
			"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名料金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS nominate_price " +		// 売上金額[金券]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_price " +
			"ON sd_nominate_price.company_cd = salkey.company_cd " +
			"AND sd_nominate_price.office_cd = salkey.office_cd " +
			"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 指名客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS nominate_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN hmma02103_stask_reservation_temp rsv " +
				"ON rsv.company_cd = sa.company_cd " +
				"AND rsv.sal_office_cd = sa.office_cd " +		// 会計したオフィスコード
				"AND rsv.sal_term_id = sa.sal_term_id " +		// 会計した端末ID
				"AND rsv.sales_no = sa.sales_no " +				// 会計したレシート番号

			"INNER JOIN hmma02103_stask_reservation_staff_temp rss " +
				"ON rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
				"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
				"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)

			"INNER JOIN hmma02103_stask_sales_staff_temp staf " +
				"ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = rss.ha_user_id " +
				"AND staf.sale_proceeds_ticket <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_nominate_count " +
			"ON sd_nominate_count.company_cd = salkey.company_cd " +
			"AND sd_nominate_count.office_cd = salkey.office_cd " +
			"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_nominate_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー技術売上
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS free_tech " +		// 売上金額[金券]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
//				"AND rss.nominate_flg = false " +			// 指名フラグ:false(指名なし)
//
//			"INNER JOIN sales_staff staf " +
//				"ON staf.company_cd = sa.company_cd " +
//				"AND staf.office_cd = sa.office_cd " +
//				"AND staf.term_id = sa.sal_term_id " +
//				"AND staf.sales_no = sa.sales_no " +
//				"AND staf.sales_details_no = sad.sales_details_no " +
//				"AND staf.ha_user_id = rss.ha_user_id " +

			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +
				"WHERE " +
					"ss.company_cd = /*companyCd*/ " +
			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_tech " +
			"ON sd_free_tech.company_cd = salkey.company_cd " +
			"AND sd_free_tech.office_cd = salkey.office_cd " +
			"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 フリー客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS free_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

//			"INNER JOIN reservation rsv " +
//				"ON rsv.company_cd = sa.company_cd " +
//				"AND rsv.sal_office_cd = sa.office_cd " +	// 会計したオフィスコード
//				"AND rsv.sal_term_id = sa.sal_term_id " +	// 会計した端末ID
//				"AND rsv.sales_no = sa.sales_no " +			// 会計したレシート番号
//
//			"INNER JOIN reservation_staff rss " +
//				"ON rss.company_cd = rsv.company_cd " +
//				"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
//				"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
//				"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
//				"AND rss.nominate_flg = false " +			// 指名フラグ:false(指名なし)

			"INNER JOIN " +
			"( " +
				"SELECT " +
					"ss.*, " +
					"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
						"rv.company_cd = ss.company_cd " +
					"AND rv.sal_office_cd = ss.office_cd " +
					"AND rv.sal_term_id = ss.term_id " +
					"AND rv.sales_no = ss.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
						"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = ss.ha_user_id " +
				"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
					"AND ss.sale_proceeds_ticket <> 0 " +
			") staf " +
			"ON " +
					"staf.company_cd = sa.company_cd " +
				"AND staf.office_cd = sa.office_cd " +
				"AND staf.term_id = sa.sal_term_id " +
				"AND staf.sales_no = sa.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.nominate_flg = false " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +			// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_free_count " +
			"ON sd_free_count.company_cd = salkey.company_cd " +
			"AND sd_free_count.office_cd = salkey.office_cd " +
			"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_free_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 技術 入会金
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS entrance_price " +	// 売上金額[金券]
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

			"INNER JOIN goods_of_period gop " +
				"ON gop.company_cd = sa.company_cd " +
				"AND gop.gds_goods_id = sad.sad_goods_id " +
				"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
				"AND gop.op_start_date <= sa.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
				"AND gop.op_end_date > sa.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_entrance_price " +
			"ON sd_entrance_price.company_cd = salkey.company_cd " +
			"AND sd_entrance_price.office_cd = salkey.office_cd " +
			"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
			"AND sd_entrance_price.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販売上 店販
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS sell_sales " +		// 売上金額[金券]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sell_sales " +
			"ON sd_sell_sales.company_cd = salkey.company_cd " +
			"AND sd_sell_sales.office_cd = salkey.office_cd " +
			"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_sell_sales.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 店販売上 店販客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(MAX(sa.sal_head_count), 0) AS sell_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
				"AND sad.sad_sale_proceeds_ticket <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_sell_count " +
			"ON sd_sell_count.company_cd = salkey.company_cd " +
			"AND sd_sell_count.office_cd = salkey.office_cd " +
			"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_sell_count.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 社販売上 社販
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sa.sal_sale_proceeds_ticket), 0) AS company_sales " +	// 売上金額[金券]

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
				"AND sa.sal_open_date = /*date*/ "+

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_company_sales " +
			"ON sd_company_sales.company_cd = salkey.company_cd " +
			"AND sd_company_sales.office_cd = salkey.office_cd " +
			"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_company_sales.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 社販売上 社販客数
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sa.sal_head_count), 0) AS company_count " +
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
				"AND sa.sal_open_date = /*date*/ " +
				"AND sa.sal_sale_proceeds_ticket <> 0 " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_company_count " +
			"ON sd_company_count.company_cd = salkey.company_cd " +
			"AND sd_company_count.office_cd = salkey.office_cd " +
			"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
			"AND sd_company_count.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public SalesReportMoneyTypesDto selectTenpoSalesProceedsTicketDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された店舗の日別 コースチケットごと売上[金券]、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケットごと売上[金券]金額、客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_course_sales.course_sales),0) AS goodsSales " +
			",COALESCE(SUM(sd_course_sales.head_count), 0) AS goodsHeadCount " +

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			// 売上明細が存在すること
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			// コースチケット 売上金額[金券]
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS course_sales " +	// 売上金額[金券]
				",COALESCE(MAX(sa.sal_head_count), 0) AS head_count " +		// 客数

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "' " +		// 販売時チケット区分：1(コースチケット)
				"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
				"AND sad.sad_sale_proceeds_ticket <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_course_sales " +
			"ON sd_course_sales.company_cd = salkey.company_cd " +
			"AND sd_course_sales.office_cd = salkey.office_cd " +
			"AND sd_course_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_course_sales.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public SalesReportMoneyTypesTicketDto selectTenpoSalesCourseTicketTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 チャージチケットごと売上[金券]、客数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケットごと売上[金券]金額、客数
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_charge_sales.charge_sales),0) AS goodsSales " +
			",COALESCE(SUM(sd_charge_sales.head_count), 0) AS goodsHeadCount " +

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			// 売上明細が存在すること
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			// チャージチケット 売上金額[金券]
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS charge_sales " +	// 売上金額[金券]
				",COALESCE(MAX(sa.sal_head_count), 0) AS head_count " +		// 客数

			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "' " +		// 販売時チケット区分：2(チャージチケット)
				"AND sad.sad_goods_id = /*goodsId*/ " +	// 商品ID
				"AND sad.sad_sale_proceeds_ticket <> 0 " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +			// 指定日付ごとに検索を行う

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_charge_sales " +
			"ON sd_charge_sales.company_cd = salkey.company_cd " +
			"AND sd_charge_sales.office_cd = salkey.office_cd " +
			"AND sd_charge_sales.sal_term_id = salkey.sal_term_id " +
			"AND sd_charge_sales.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public SalesReportMoneyTypesTicketDto selectTenpoSalesChargeTicketTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


//------------------------------------------------------------------------------


	//### 9  担当－金種別売上
		/**
		 * 指定された担当の日別 金種別売上[現金] 取得
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @return 売上[現金]
		 */
		@Sql(
			"SELECT " +
				"COALESCE(SUM(saltotal.sale_proceeds),0) AS total_sales " +					// 総売上
				",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
				",COALESCE(SUM(saldata.sale_proceeds_cash),0) AS total_money " +			// 現金売上
				",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
				",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
				",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
				",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
				",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
				",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
				",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
				",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
				",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// 総来客数
				// 売上客数(社販を除く)
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
							"sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +
					"INNER JOIN " +
						"sales_staff sas " +
					"ON " +
							"sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
						"AND sal.sal_open_date = /*date*/ " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// コースチケット利用客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) " +

					"INNER JOIN sales_staff staf " +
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
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// 社販客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date = /*date*/ " +
						"AND sal.sal_ha_user_id = /*haUserId*/ " +
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN  sales sa " +
					"ON  sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
			") salcount " +
				"ON salcount.company_cd = salkey.company_cd " +
				"AND salcount.office_cd = salkey.office_cd " +
				"AND salcount.sal_term_id = salkey.sal_term_id " +
				"AND salcount.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 現金売上
				// 社販以外の売上(コースチケット利用は除く)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds_cash),0) AS sale_proceeds_cash " +		// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く
					"AND sas.use_kbn= '" + HmConst.USE_KBN_SALE + "' " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_cash),0) AS sale_proceeds_cash " +		// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saldata " +
				"ON saldata.company_cd = salkey.company_cd " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 総売上
				// 社販以外の売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saltotal " +
				"ON saltotal.company_cd = salkey.company_cd " +
				"AND saltotal.office_cd = salkey.office_cd " +
				"AND saltotal.sal_term_id = salkey.sal_term_id " +
				"AND saltotal.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS nominate_tech " +			// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_tech " +
				"ON sd_nominate_tech.company_cd = salkey.company_cd " +
				"AND sd_nominate_tech.office_cd = salkey.office_cd " +
				"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名料金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS nominate_price " +		// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.sales_details_no = sad.sales_details_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_price " +
				"ON sd_nominate_price.company_cd = salkey.company_cd " +
				"AND sd_nominate_price.office_cd = salkey.office_cd " +
				"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS nominate_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.sale_proceeds_cash <> 0 " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS free_tech " +		// 売上金額[現金]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
				"( " +	// 指名判定(reservation_staffにデータが存在しない。もしくは、指名フラグが fales)
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_tech " +
				"ON sd_free_tech.company_cd = salkey.company_cd " +
				"AND sd_free_tech.office_cd = salkey.office_cd " +
				"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS free_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

					"INNER JOIN " +
					"( " +
						"SELECT " +
							"ss.*, " +
							"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
						"FROM " +
							"sales_staff ss " +
						"LEFT JOIN " +
							"reservation rv " +
						"ON " +
								"rv.company_cd = ss.company_cd " +
							"AND rv.sal_office_cd = ss.office_cd " +
							"AND rv.sal_term_id = ss.term_id " +
							"AND rv.sales_no = ss.sales_no " +
						"LEFT JOIN " +
							"reservation_staff rs " +
						"ON " +
								"rs.company_cd = rv.company_cd " +
							"AND rs.office_cd = rv.office_cd " +
							"AND rs.term_id = rv.term_id " +
							"AND rs.reservation_cd = rv.reservation_cd " +
							"AND rs.ha_user_id = ss.ha_user_id " +
						"WHERE " +
								"ss.company_cd = /*companyCd*/ " +
							"AND ss.office_cd = /*officeCd*/ " +
							"AND ss.ha_user_id = /*haUserId*/ " +
							"AND ss.sale_proceeds_cash <> 0 " +
					") staf " +
					"ON " +
							"staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_count " +
				"ON sd_free_count.company_cd = salkey.company_cd " +
				"AND sd_free_count.office_cd = salkey.office_cd " +
				"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 入会金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS entrance_price " +	// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_entrance_price " +
				"ON sd_entrance_price.company_cd = salkey.company_cd " +
				"AND sd_entrance_price.office_cd = salkey.office_cd " +
				"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_entrance_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS sell_sales " +		// 売上金額[現金]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/  " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_sales " +
				"ON sd_sell_sales.company_cd = salkey.company_cd " +
				"AND sd_sell_sales.office_cd = salkey.office_cd " +
				"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_head_count), 0) AS sell_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +
						"AND staf.sale_proceeds_cash <> 0 " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date = /*date*/ " +
						"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") sskey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sskey.company_cd " +
					"AND sal.office_cd = sskey.office_cd " +
					"AND sal.sal_term_id = sskey.sal_term_id " +
					"AND sal.sales_no = sskey.sales_no " +
					"AND sal.company_cd = /*companyCd*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_count " +
				"ON sd_sell_count.company_cd = salkey.company_cd " +
				"AND sd_sell_count.office_cd = salkey.office_cd " +
				"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_cash), 0) AS company_sales " +		// 売上金額[現金]

				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_sales " +
				"ON sd_company_sales.company_cd = salkey.company_cd " +
				"AND sd_company_sales.office_cd = salkey.office_cd " +
				"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS company_count " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_sale_proceeds_cash <> 0 " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_count " +
				"ON sd_company_count.company_cd = salkey.company_cd " +
				"AND sd_company_count.office_cd = salkey.office_cd " +
				"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_count.sales_no = salkey.sales_no "
		)
		@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
		public SalesReportMoneyTypesDto selectTantouSalesProceedsCashDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );


		/**
		 * 指定された担当の日別 金種別売上[現金] 取得（営業日範囲指定版）
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @return 売上[現金]
		 */
		@Sql(
			"SELECT " +
				"salkey.sal_open_date, " +
				"COALESCE(SUM(saltotal.sale_proceeds),0) AS total_sales " +					// 総売上
				",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
				",COALESCE(SUM(saldata.sale_proceeds_cash),0) AS total_money " +			// 現金売上
				",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
				",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
				",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
				",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
				",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
				",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
				",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
				",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
				",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// 総来客数
				// 売上客数(社販を除く)
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
							"sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +
					"INNER JOIN " +
						"sales_staff sas " +
					"ON " +
							"sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// コースチケット利用客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +

					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +

					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// 社販客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND sal.sal_ha_user_id = /*haUserId*/ " +
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN  sales sa " +
					"ON  sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
			") salcount " +
				"ON salcount.company_cd = salkey.company_cd " +
				"AND salcount.office_cd = salkey.office_cd " +
				"AND salcount.sal_term_id = salkey.sal_term_id " +
				"AND salcount.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 現金売上
				// 社販以外の売上(コースチケット利用は除く)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds_cash),0) AS sale_proceeds_cash " +		// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く
					"AND sas.use_kbn= '" + HmConst.USE_KBN_SALE + "' " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_cash),0) AS sale_proceeds_cash " +		// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saldata " +
				"ON saldata.company_cd = salkey.company_cd " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 総売上
				// 社販以外の売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",(COALESCE(SUM(sas.sale_proceeds),0) - COALESCE(SUM(sas.sale_proceeds_charge),0)) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saltotal " +
				"ON saltotal.company_cd = salkey.company_cd " +
				"AND saltotal.office_cd = salkey.office_cd " +
				"AND saltotal.sal_term_id = salkey.sal_term_id " +
				"AND saltotal.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS nominate_tech " +			// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_tech " +
				"ON sd_nominate_tech.company_cd = salkey.company_cd " +
				"AND sd_nominate_tech.office_cd = salkey.office_cd " +
				"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名料金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS nominate_price " +		// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.sales_details_no = sad.sales_details_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_price " +
				"ON sd_nominate_price.company_cd = salkey.company_cd " +
				"AND sd_nominate_price.office_cd = salkey.office_cd " +
				"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS nominate_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.sale_proceeds_cash <> 0 " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS free_tech " +		// 売上金額[現金]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
				"( " +	// 指名判定(reservation_staffにデータが存在しない。もしくは、指名フラグが fales)
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_tech " +
				"ON sd_free_tech.company_cd = salkey.company_cd " +
				"AND sd_free_tech.office_cd = salkey.office_cd " +
				"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS free_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

					"INNER JOIN " +
					"( " +
						"SELECT " +
							"ss.*, " +
							"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
						"FROM " +
							"sales_staff ss " +
						"LEFT JOIN " +
							"reservation rv " +
						"ON " +
								"rv.company_cd = ss.company_cd " +
							"AND rv.sal_office_cd = ss.office_cd " +
							"AND rv.sal_term_id = ss.term_id " +
							"AND rv.sales_no = ss.sales_no " +
						"LEFT JOIN " +
							"reservation_staff rs " +
						"ON " +
								"rs.company_cd = rv.company_cd " +
							"AND rs.office_cd = rv.office_cd " +
							"AND rs.term_id = rv.term_id " +
							"AND rs.reservation_cd = rv.reservation_cd " +
							"AND rs.ha_user_id = ss.ha_user_id " +
						"WHERE " +
								"ss.company_cd = /*companyCd*/ " +
							"AND ss.office_cd = /*officeCd*/ " +
							"AND ss.ha_user_id = /*haUserId*/ " +
							"AND ss.sale_proceeds_cash <> 0 " +
					") staf " +
					"ON " +
							"staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_count " +
				"ON sd_free_count.company_cd = salkey.company_cd " +
				"AND sd_free_count.office_cd = salkey.office_cd " +
				"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 入会金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_cash), 0) AS entrance_price " +	// 売上金額[現金]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_entrance_price " +
				"ON sd_entrance_price.company_cd = salkey.company_cd " +
				"AND sd_entrance_price.office_cd = salkey.office_cd " +
				"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_entrance_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_cash), 0) AS sell_sales " +		// 売上金額[現金]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/  " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_sales " +
				"ON sd_sell_sales.company_cd = salkey.company_cd " +
				"AND sd_sell_sales.office_cd = salkey.office_cd " +
				"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_head_count), 0) AS sell_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +
						"AND staf.sale_proceeds_cash <> 0 " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") sskey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sskey.company_cd " +
					"AND sal.office_cd = sskey.office_cd " +
					"AND sal.sal_term_id = sskey.sal_term_id " +
					"AND sal.sales_no = sskey.sales_no " +
					"AND sal.company_cd = /*companyCd*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_count " +
				"ON sd_sell_count.company_cd = salkey.company_cd " +
				"AND sd_sell_count.office_cd = salkey.office_cd " +
				"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_cash), 0) AS company_sales " +		// 売上金額[現金]

				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_sales " +
				"ON sd_company_sales.company_cd = salkey.company_cd " +
				"AND sd_company_sales.office_cd = salkey.office_cd " +
				"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS company_count " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_sale_proceeds_cash <> 0 " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_count " +
				"ON sd_company_count.company_cd = salkey.company_cd " +
				"AND sd_company_count.office_cd = salkey.office_cd " +
				"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_count.sales_no = salkey.sales_no " +
			"GROUP BY " +
				"salkey.sal_open_date "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
		public List<SalesReportMoneyTypesDto> selectTantouSalesProceedsCashDays2( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


		/**
		 * 指定された担当の月別 コースチケット名称 取得
		 * @param 会社コード
		 * @param 対象 開始日付(月始日付)
		 * @param 対象 終了日付(月末日付)
		 * @param 担当ユーザID
		 * @param 対象日付
		 * @return 商品ID と 商品(コースチケット)名称
		 */
		@Sql(
			"SELECT " +
				"gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, gop.gds_goods_id, MIN(gop.op_start_date) AS op_start_date " +

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
//					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "' " +		// 販売時チケット区分：1(コースチケット)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date >= /*startMonth*/ " +
					"AND sal.sal_open_date <= /*endMonth*/ " +

				"GROUP BY sal.company_cd, gop.gds_goods_id " +
			") gdsid " +

			"INNER JOIN goods_of_period gds " +
				"ON gds.company_cd = gdsid.company_cd " +
				"AND gds.gds_goods_id = gdsid.gds_goods_id " +
				"AND gds.op_start_date = gdsid.op_start_date " +
			"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
		)
		@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
		public List<GoodsDto> selectTantouSalesCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );

		/**
		 * 指定された担当の日別 コースチケットごと金種別売上 取得
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @param 商品ID
		 * @param 金種区分
		 * @return コースチケットごと金種別売上金額
		 */
		@Sql(
			"SELECT " +
				"COALESCE(SUM(sd_course_sales.course_sales),0) AS goodsSales " +
				",COALESCE(SUM(sd_course_sales.head_count), 0) AS goodsHeadCount " +

			"FROM " +
			"( " +
				// 売上明細が存在する売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +

				// 売上明細が存在すること
				"INNER JOIN sales_details sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CASH   == moneyTypeKbn*/AND staf.sale_proceeds_cash <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CREDIT == moneyTypeKbn*/AND staf.sale_proceeds_credit <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_TICKET == moneyTypeKbn*/AND staf.sale_proceeds_ticket <> 0 /*END*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN " +
			"( " +
				// コースチケット 売上金額
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					// 売上金額
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CASH   == moneyTypeKbn*/,COALESCE(SUM(staf.sale_proceeds_cash), 0) AS course_sales /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CREDIT == moneyTypeKbn*/,COALESCE(SUM(staf.sale_proceeds_credit), 0) AS course_sales /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_TICKET == moneyTypeKbn*/,COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS course_sales /*END*/ " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS head_count " +				// 客数

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "' " +		// 販売時チケット区分：1(コースチケット)
					"AND sad.sad_goods_id = /*goodsId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CASH   == moneyTypeKbn*/AND staf.sale_proceeds_cash <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CREDIT == moneyTypeKbn*/AND staf.sale_proceeds_credit <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_TICKET == moneyTypeKbn*/AND staf.sale_proceeds_ticket <> 0 /*END*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_course_sales " +
				"ON sd_course_sales.company_cd = salkey.company_cd " +
				"AND sd_course_sales.office_cd = salkey.office_cd " +
				"AND sd_course_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_course_sales.sales_no = salkey.sales_no "
		)
		@Arguments( { "companyCd", "officeCd", "date", "haUserId", "goodsId", "moneyTypeKbn"})
		public SalesReportMoneyTypesTicketDto selectTantouSalesCourseTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId, String moneyTypeKbn);


		/**
		 * 指定された担当の月別 チャージチケット名称 取得
		 * @param 会社コード
		 * @param 対象 開始日付(月始日付)
		 * @param 対象 終了日付(月末日付)
		 * @param 担当ユーザID
		 * @return 商品ID と 商品(チャージチケット)名称
		 */
		@Sql(
			"SELECT " +
				"gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name " +
			"FROM " +
			"( " +
				"SELECT " +
					"sal.company_cd, gop.gds_goods_id, MIN(gop.op_start_date) AS op_start_date " +

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
//					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "' " +		// 販売時チケット区分：2(チャージチケット)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date >= /*startMonth*/ " +
					"AND sal.sal_open_date <= /*endMonth*/ " +

				"GROUP BY sal.company_cd, gop.gds_goods_id " +
			") gdsid " +

			"INNER JOIN goods_of_period gds " +
				"ON gds.company_cd = gdsid.company_cd " +
				"AND gds.gds_goods_id = gdsid.gds_goods_id " +
				"AND gds.op_start_date = gdsid.op_start_date " +
			"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
		)
		@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
		public List<GoodsDto> selectTantouSalesChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );

		/**
		 * 指定された担当の日別 チャージチケットごと金種別売上 取得
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @param 商品ID
		 * @param 金種区分
		 * @return チャージチケットごと金種別売上金額
		 */
		@Sql(
			"SELECT " +
				"COALESCE(SUM(sd_charge_sales.charge_sales),0) AS goodsSales " +
				",COALESCE(SUM(sd_charge_sales.head_count), 0) AS goodsHeadCount " +

			"FROM " +
			"( " +
				// 売上明細が存在する売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +

				// 売上明細が存在すること
				"INNER JOIN sales_details sad " +
					"ON sad.company_cd = sal.company_cd " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CASH   == moneyTypeKbn*/AND staf.sale_proceeds_cash <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CREDIT == moneyTypeKbn*/AND staf.sale_proceeds_credit <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_TICKET == moneyTypeKbn*/AND staf.sale_proceeds_ticket <> 0 /*END*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN " +
			"( " +
				// チャージチケット 売上金額[現金]
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					//売上金額
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CASH   == moneyTypeKbn*/,COALESCE(SUM(staf.sale_proceeds_cash), 0) AS charge_sales /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CREDIT == moneyTypeKbn*/,COALESCE(SUM(staf.sale_proceeds_credit), 0) AS charge_sales /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_TICKET == moneyTypeKbn*/,COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS charge_sales /*END*/ " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS head_count " +				// 客数

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
//					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_CHARGE_TICKET + "' " +		// 販売時チケット区分：2(チャージチケット)
					"AND sad.sad_goods_id = /*goodsId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CASH   == moneyTypeKbn*/AND staf.sale_proceeds_cash <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_CREDIT == moneyTypeKbn*/AND staf.sale_proceeds_credit <> 0 /*END*/ " +
					"/*IF @jp.co.groony.hm.HmConst@MONEY_TYPE_KBN_TICKET == moneyTypeKbn*/AND staf.sale_proceeds_ticket <> 0 /*END*/ " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_charge_sales " +
				"ON sd_charge_sales.company_cd = salkey.company_cd " +
				"AND sd_charge_sales.office_cd = salkey.office_cd " +
				"AND sd_charge_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_charge_sales.sales_no = salkey.sales_no "
		)
		@Arguments( { "companyCd", "officeCd", "date", "haUserId", "goodsId", "moneyTypeKbn"})
		public SalesReportMoneyTypesTicketDto selectTantouSalesChargeTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId, String goodsId, String moneyTypeKbn);


	//### 9.2  クレジット売上(日単位で検索)
		/**
		 * 指定された担当の日別 金種別売上[クレジット] 取得
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @return 売上[クレジット]
		 */
		@Sql(
			"SELECT " +
				"COALESCE(SUM(saltotal.sale_proceeds),0) AS total_sales " +					// 総売上
				",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
				",COALESCE(SUM(saldata.sale_proceeds_credit),0) AS total_money " +			// クレジット売上
				",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
				",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
				",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
				",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
				",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
				",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
				",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
				",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
				",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// 総来客数
				// 売上客数(社販を除く)
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
							"sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +
					"INNER JOIN " +
						"sales_staff sas " +
					"ON " +
							"sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
						"AND sal.sal_open_date = /*date*/ " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// コースチケット利用客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) " +

					"INNER JOIN sales_staff staf " +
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
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// 社販客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date = /*date*/ " +
						"AND sal.sal_ha_user_id = /*haUserId*/ " +
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN  sales sa " +
					"ON  sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
			") salcount " +
				"ON salcount.company_cd = salkey.company_cd " +
				"AND salcount.office_cd = salkey.office_cd " +
				"AND salcount.sal_term_id = salkey.sal_term_id " +
				"AND salcount.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// クレジット売上
				// 社販以外の売上(コースチケット利用は除く)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds_credit),0) AS sale_proceeds_credit " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く
					"AND sas.use_kbn= '" + HmConst.USE_KBN_SALE + "' " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_credit),0) AS sale_proceeds_credit " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saldata " +
				"ON saldata.company_cd = salkey.company_cd " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +


			"LEFT JOIN " +
			"( " +
				// 総売上
				// 社販以外の売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saltotal " +
				"ON saltotal.company_cd = salkey.company_cd " +
				"AND saltotal.office_cd = salkey.office_cd " +
				"AND saltotal.sal_term_id = salkey.sal_term_id " +
				"AND saltotal.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS nominate_tech " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_tech " +
				"ON sd_nominate_tech.company_cd = salkey.company_cd " +
				"AND sd_nominate_tech.office_cd = salkey.office_cd " +
				"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名料金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS nominate_price " + 		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_price " +
				"ON sd_nominate_price.company_cd = salkey.company_cd " +
				"AND sd_nominate_price.office_cd = salkey.office_cd " +
				"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS nominate_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.sale_proceeds_credit <> 0 " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS free_tech " +			// 売上金額[クレジット]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_tech " +
				"ON sd_free_tech.company_cd = salkey.company_cd " +
				"AND sd_free_tech.office_cd = salkey.office_cd " +
				"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS free_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
						"AND ss.sale_proceeds_credit <> 0 " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_count " +
				"ON sd_free_count.company_cd = salkey.company_cd " +
				"AND sd_free_count.office_cd = salkey.office_cd " +
				"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 入会金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS entrance_price " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_entrance_price " +
				"ON sd_entrance_price.company_cd = salkey.company_cd " +
				"AND sd_entrance_price.office_cd = salkey.office_cd " +
				"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_entrance_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sell_sales " +		// 売上金額[クレジット]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_sales " +
				"ON sd_sell_sales.company_cd = salkey.company_cd " +
				"AND sd_sell_sales.office_cd = salkey.office_cd " +
				"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_head_count), 0) AS sell_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +
						"AND staf.sale_proceeds_credit <> 0 " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date = /*date*/ " +
						"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") sskey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sskey.company_cd " +
					"AND sal.office_cd = sskey.office_cd " +
					"AND sal.sal_term_id = sskey.sal_term_id " +
					"AND sal.sales_no = sskey.sales_no " +
					"AND sal.company_cd = /*companyCd*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_count " +
				"ON sd_sell_count.company_cd = salkey.company_cd " +
				"AND sd_sell_count.office_cd = salkey.office_cd " +
				"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_credit), 0) AS company_sales " +		// 売上金額[クレジット]

				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_sales " +
				"ON sd_company_sales.company_cd = salkey.company_cd " +
				"AND sd_company_sales.office_cd = salkey.office_cd " +
				"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS company_count " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_sale_proceeds_credit <> 0 " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_count " +
				"ON sd_company_count.company_cd = salkey.company_cd " +
				"AND sd_company_count.office_cd = salkey.office_cd " +
				"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_count.sales_no = salkey.sales_no "
		)
		@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
		public SalesReportMoneyTypesDto selectTantouSalesProceedsCreditDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );


		/**
		 * 指定された担当の日別 金種別売上[クレジット] 取得（営業日範囲指定版）
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @return 売上[クレジット]
		 */
		@Sql(
			"SELECT " +
				"salkey.sal_open_date, " +
				"COALESCE(SUM(saltotal.sale_proceeds),0) AS total_sales " +					// 総売上
				",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
				",COALESCE(SUM(saldata.sale_proceeds_credit),0) AS total_money " +			// クレジット売上
				",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
				",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
				",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
				",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
				",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
				",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
				",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
				",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
				",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +
			") salkey " +

			"LEFT JOIN " +
			"( " +
				// 総来客数
				// 売上客数(社販を除く)
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
							"sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +
					"INNER JOIN " +
						"sales_staff sas " +
					"ON " +
							"sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// コースチケット利用客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +

					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +

					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// 社販客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND sal.sal_ha_user_id = /*haUserId*/ " +
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN  sales sa " +
					"ON  sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
			") salcount " +
				"ON salcount.company_cd = salkey.company_cd " +
				"AND salcount.office_cd = salkey.office_cd " +
				"AND salcount.sal_term_id = salkey.sal_term_id " +
				"AND salcount.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// クレジット売上
				// 社販以外の売上(コースチケット利用は除く)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds_credit),0) AS sale_proceeds_credit " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く
					"AND sas.use_kbn= '" + HmConst.USE_KBN_SALE + "' " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_credit),0) AS sale_proceeds_credit " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saldata " +
				"ON saldata.company_cd = salkey.company_cd " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +


			"LEFT JOIN " +
			"( " +
				// 総売上
				// 社販以外の売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",(COALESCE(SUM(sas.sale_proceeds),0) - COALESCE(SUM(sas.sale_proceeds_charge),0)) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") saltotal " +
				"ON saltotal.company_cd = salkey.company_cd " +
				"AND saltotal.office_cd = salkey.office_cd " +
				"AND saltotal.sal_term_id = salkey.sal_term_id " +
				"AND saltotal.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS nominate_tech " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +			// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_tech " +
				"ON sd_nominate_tech.company_cd = salkey.company_cd " +
				"AND sd_nominate_tech.office_cd = salkey.office_cd " +
				"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名料金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS nominate_price " + 		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_price " +
				"ON sd_nominate_price.company_cd = salkey.company_cd " +
				"AND sd_nominate_price.office_cd = salkey.office_cd " +
				"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS nominate_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.sale_proceeds_credit <> 0 " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS free_tech " +			// 売上金額[クレジット]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_tech " +
				"ON sd_free_tech.company_cd = salkey.company_cd " +
				"AND sd_free_tech.office_cd = salkey.office_cd " +
				"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS free_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
						"AND ss.sale_proceeds_credit <> 0 " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_count " +
				"ON sd_free_count.company_cd = salkey.company_cd " +
				"AND sd_free_count.office_cd = salkey.office_cd " +
				"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 入会金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_credit), 0) AS entrance_price " +		// 売上金額[クレジット]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
					"AND gop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_entrance_price " +
				"ON sd_entrance_price.company_cd = salkey.company_cd " +
				"AND sd_entrance_price.office_cd = salkey.office_cd " +
				"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_entrance_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sell_sales " +		// 売上金額[クレジット]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_sales " +
				"ON sd_sell_sales.company_cd = salkey.company_cd " +
				"AND sd_sell_sales.office_cd = salkey.office_cd " +
				"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_head_count), 0) AS sell_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +
						"AND staf.sale_proceeds_credit <> 0 " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") sskey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sskey.company_cd " +
					"AND sal.office_cd = sskey.office_cd " +
					"AND sal.sal_term_id = sskey.sal_term_id " +
					"AND sal.sales_no = sskey.sales_no " +
					"AND sal.company_cd = /*companyCd*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_count " +
				"ON sd_sell_count.company_cd = salkey.company_cd " +
				"AND sd_sell_count.office_cd = salkey.office_cd " +
				"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_credit), 0) AS company_sales " +		// 売上金額[クレジット]

				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_sales " +
				"ON sd_company_sales.company_cd = salkey.company_cd " +
				"AND sd_company_sales.office_cd = salkey.office_cd " +
				"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS company_count " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_sale_proceeds_credit <> 0 " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_count " +
				"ON sd_company_count.company_cd = salkey.company_cd " +
				"AND sd_company_count.office_cd = salkey.office_cd " +
				"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_count.sales_no = salkey.sales_no " +
			"GROUP BY " +
				"salkey.sal_open_date "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
		public List<SalesReportMoneyTypesDto> selectTantouSalesProceedsCreditDays2( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


	// ### 9.3  金券売上
		/**
		 * 指定された担当の日別 金種別売上[金券] 取得
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @return 売上[金券]
		 */
		@Sql(
			"SELECT " +
				"COALESCE(SUM(saltotal.sale_proceeds),0) AS total_sales " +					// 総売上
				",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
				",COALESCE(SUM(saldata.sale_proceeds_ticket),0) AS total_money " +			// 金券売上
				",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
				",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
				",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
				",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
				",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
				",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
				",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
				",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
				",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +


			"LEFT JOIN " +
			"( " +
				// 総来客数
				// 売上客数(社販を除く)
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
							"sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +
					"INNER JOIN " +
						"sales_staff sas " +
					"ON " +
							"sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
						"AND sal.sal_open_date = /*date*/ " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// コースチケット利用客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sctd.used_date) = date_trunc('day', CAST(/*date*/ AS timestamp)) " +

					"INNER JOIN sales_staff staf " +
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
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// 社販客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date = /*date*/ " +
						"AND sal.sal_ha_user_id = /*haUserId*/ " +
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN  sales sa " +
					"ON  sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
			") salcount " +
				"ON salcount.company_cd = salkey.company_cd " +
				"AND salcount.office_cd = salkey.office_cd " +
				"AND salcount.sal_term_id = salkey.sal_term_id " +
				"AND salcount.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +

				// 金券売上
				// 社販以外の売上(コースチケット利用は除く)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds_ticket),0) AS sale_proceeds_ticket " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く
					"AND sas.use_kbn= '" + HmConst.USE_KBN_SALE + "' " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_ticket),0) AS sale_proceeds_ticket " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

			") saldata " +
				"ON saldata.company_cd = salkey.company_cd " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +


			"LEFT JOIN " +
			"( " +
				// 総売上
				// 社販以外の売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

			") saltotal " +
				"ON saltotal.company_cd = salkey.company_cd " +
				"AND saltotal.office_cd = salkey.office_cd " +
				"AND saltotal.sal_term_id = salkey.sal_term_id " +
				"AND saltotal.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS nominate_tech " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " + 					// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_tech " +
				"ON sd_nominate_tech.company_cd = salkey.company_cd " +
				"AND sd_nominate_tech.office_cd = salkey.office_cd " +
				"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名料金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS nominate_price " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_price " +
				"ON sd_nominate_price.company_cd = salkey.company_cd " +
				"AND sd_nominate_price.office_cd = salkey.office_cd " +
				"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS nominate_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.sale_proceeds_ticket <> 0 " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS free_tech " +		// 売上金額[金券]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +	// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date = /*date*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_tech " +
				"ON sd_free_tech.company_cd = salkey.company_cd " +
				"AND sd_free_tech.office_cd = salkey.office_cd " +
				"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS free_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
						"AND ss.sale_proceeds_ticket <> 0 " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_count " +
				"ON sd_free_count.company_cd = salkey.company_cd " +
				"AND sd_free_count.office_cd = salkey.office_cd " +
				"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 入会金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS entrance_price " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_entrance_price " +
				"ON sd_entrance_price.company_cd = salkey.company_cd " +
				"AND sd_entrance_price.office_cd = salkey.office_cd " +
				"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_entrance_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS sell_sales " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_sales " +
				"ON sd_sell_sales.company_cd = salkey.company_cd " +
				"AND sd_sell_sales.office_cd = salkey.office_cd " +
				"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( "+
				// 店販売上 店販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_head_count), 0) AS sell_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +
						"AND staf.sale_proceeds_ticket <> 0 " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date = /*date*/ " +
						"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") sskey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sskey.company_cd " +
					"AND sal.office_cd = sskey.office_cd " +
					"AND sal.sal_term_id = sskey.sal_term_id " +
					"AND sal.sales_no = sskey.sales_no " +
					"AND sal.company_cd = /*companyCd*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_count " +
				"ON sd_sell_count.company_cd = salkey.company_cd " +
				"AND sd_sell_count.office_cd = salkey.office_cd " +
				"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_ticket), 0) AS company_sales " +		// 売上金額[金券]

				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_sales " +
				"ON sd_company_sales.company_cd = salkey.company_cd " +
				"AND sd_company_sales.office_cd = salkey.office_cd " +
				"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS company_count " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date = /*date*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_sale_proceeds_ticket <> 0 " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_count " +
				"ON sd_company_count.company_cd = salkey.company_cd " +
				"AND sd_company_count.office_cd = salkey.office_cd " +
				"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_count.sales_no = salkey.sales_no "

		)
		@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
		public SalesReportMoneyTypesDto selectTantouSalesProceedsTicketDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );


		/**
		 * 指定された担当の日別 金種別売上[金券] 取得（営業日範囲指定版）
		 * @param 会社コード
		 * @param 対象日付
		 * @param 担当ユーザID
		 * @return 売上[金券]
		 */
		@Sql(
			"SELECT " +
				"salkey.sal_open_date, " +
				"COALESCE(SUM(saltotal.sale_proceeds),0) AS total_sales " +					// 総売上
				",COALESCE(SUM(salcount.head_count),0) AS total_head " +					// 総来客数
				",COALESCE(SUM(saldata.sale_proceeds_ticket),0) AS total_money " +			// 金券売上
				",COALESCE(SUM(sd_nominate_tech.nominate_tech), 0) AS nominate_tech " +		// 指名技術
				",COALESCE(SUM(sd_nominate_price.nominate_price), 0) AS nominate_price " +	// 指名料
				",COALESCE(SUM(sd_nominate_count.nominate_count), 0) AS nominate_count " +	// 指名客数
				",COALESCE(SUM(sd_free_tech.free_tech), 0) AS free_tech " +					// フリー技術
				",COALESCE(SUM(sd_free_count.free_count), 0) AS free_count " +				// フリー客数
				",COALESCE(SUM(sd_entrance_price.entrance_price), 0) AS entrance_price " +	// 入会金
				",COALESCE(SUM(sd_sell_sales.sell_sales), 0) AS sell_sales " +				// 店販金額
				",COALESCE(SUM(sd_sell_count.sell_count), 0) AS sell_count " +				// 店販客数
				",COALESCE(SUM(sd_company_sales.company_sales), 0) AS company_sales " +		// 社販金額
				",COALESCE(SUM(sd_company_count.company_count), 0) AS company_count " +		// 社販客数

			"FROM " +
			"( " +
				// 売上キーを抽出
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date " +
			") salkey " +


			"LEFT JOIN " +
			"( " +
				// 総来客数
				// 売上客数(社販を除く)
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sd " +
					"ON " +
							"sd.company_cd = sal.company_cd " +
						"AND sd.office_cd = sal.office_cd  " +
						"AND sd.sad_term_id = sal.sal_term_id " +
						"AND sd.sales_no = sal.sales_no " +
					"INNER JOIN " +
						"sales_staff sas " +
					"ON " +
							"sas.company_cd = sal.company_cd " +
						"AND sas.office_cd = sal.office_cd " +
						"AND sas.term_id = sal.sal_term_id " +
						"AND sas.sales_no = sal.sales_no " +
						"AND sas.ha_user_id = /*haUserId*/ " +
					"WHERE " +
							"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// コースチケット利用客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +

					"INNER JOIN sales_course_tickets_details sctd " +
						"ON sctd.company_cd = sal.company_cd " +
						"AND sctd.used_office_cd = sal.office_cd " +
						"AND sctd.used_term_id = sal.sal_term_id " +
						"AND sctd.used_sales_no = sal.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
						"AND date_trunc('day', sctd.used_date) = date_trunc('day', sal.sal_open_date) " +

					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +

					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN sales sa " +
					"ON sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +

//				"UNION ALL " +
				"UNION " +

				// 社販客数
				"SELECT " +
					"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
					"COALESCE(SUM(sa.sal_head_count),0) AS head_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND sal.sal_ha_user_id = /*haUserId*/ " +
						"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") salkey " +
				"INNER JOIN  sales sa " +
					"ON  sa.company_cd = salkey.company_cd " +
					"AND sa.office_cd = salkey.office_cd " +
					"AND sa.sal_term_id = salkey.sal_term_id " +
					"AND sa.sales_no = salkey.sales_no " +
					"AND sa.company_cd = /*companyCd*/ " +
				"GROUP BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
			") salcount " +
				"ON salcount.company_cd = salkey.company_cd " +
				"AND salcount.office_cd = salkey.office_cd " +
				"AND salcount.sal_term_id = salkey.sal_term_id " +
				"AND salcount.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +

				// 金券売上
				// 社販以外の売上(コースチケット利用は除く)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sas.sale_proceeds_ticket),0) AS sale_proceeds_ticket " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く
					"AND sas.use_kbn= '" + HmConst.USE_KBN_SALE + "' " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_ticket),0) AS sale_proceeds_ticket " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

			") saldata " +
				"ON saldata.company_cd = salkey.company_cd " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +


			"LEFT JOIN " +
			"( " +
				// 総売上
				// 社販以外の売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",(COALESCE(SUM(sas.sale_proceeds),0) - COALESCE(SUM(sas.sale_proceeds_charge),0)) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_staff sas " +
					"ON sas.company_cd = sal.company_cd " +
					"AND sas.office_cd = sal.office_cd " +
					"AND sas.term_id = sal.sal_term_id " +
					"AND sas.sales_no = sal.sales_no " +
					"AND sas.ha_user_id = /*haUserId*/ " +
					"AND sas.sales_details_no IS NOT NULL " +	// コースチケットを除く

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_company_sales_flag = false " + 		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

				"UNION ALL " +
				// 社販売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds " +			// 売上金額
				"FROM " +
					"sales sal " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

			") saltotal " +
				"ON saltotal.company_cd = salkey.company_cd " +
				"AND saltotal.office_cd = salkey.office_cd " +
				"AND saltotal.sal_term_id = salkey.sal_term_id " +
				"AND saltotal.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS nominate_tech " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +		// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +				// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +					// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " + 					// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_tech " +
				"ON sd_nominate_tech.company_cd = salkey.company_cd " +
				"AND sd_nominate_tech.office_cd = salkey.office_cd " +
				"AND sd_nominate_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名料金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS nominate_price " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_price " +
				"ON sd_nominate_price.company_cd = salkey.company_cd " +
				"AND sd_nominate_price.office_cd = salkey.office_cd " +
				"AND sd_nominate_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 指名客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS nominate_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN reservation rsv " +
					"ON rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"INNER JOIN reservation_staff rss " +
					"ON rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.nominate_flg = true " +				// 指名フラグ:true(指名)
					"AND rss.ha_user_id = /*haUserId*/ " +

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = rss.ha_user_id " +
					"AND staf.sale_proceeds_ticket <> 0 " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_nominate_count " +
				"ON sd_nominate_count.company_cd = salkey.company_cd " +
				"AND sd_nominate_count.office_cd = salkey.office_cd " +
				"AND sd_nominate_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_nominate_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー技術売上
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS free_tech " +		// 売上金額[金券]

				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +	// 帳票区分：0(その他)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_tech " +
				"ON sd_free_tech.company_cd = salkey.company_cd " +
				"AND sd_free_tech.office_cd = salkey.office_cd " +
				"AND sd_free_tech.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_tech.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 フリー客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(MAX(sal.sal_head_count), 0) AS free_count " +
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN " +
				"( " +
					"SELECT " +
						"ss.*, " +
						"COALESCE(rs.nominate_flg, false) AS nominate_flg " +
					"FROM " +
						"sales_staff ss " +
					"LEFT JOIN " +
						"reservation rv " +
					"ON " +
							"rv.company_cd = ss.company_cd " +
						"AND rv.sal_office_cd = ss.office_cd " +
						"AND rv.sal_term_id = ss.term_id " +
						"AND rv.sales_no = ss.sales_no " +
					"LEFT JOIN " +
						"reservation_staff rs " +
					"ON " +
							"rs.company_cd = rv.company_cd " +
						"AND rs.office_cd = rv.office_cd " +
						"AND rs.term_id = rv.term_id " +
						"AND rs.reservation_cd = rv.reservation_cd " +
						"AND rs.ha_user_id = ss.ha_user_id " +
					"WHERE " +
							"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.ha_user_id = /*haUserId*/ " +
						"AND ss.sale_proceeds_ticket <> 0 " +
				") staf " +
				"ON " +
						"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.nominate_flg = false " +


				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_free_count " +
				"ON sd_free_count.company_cd = salkey.company_cd " +
				"AND sd_free_count.office_cd = salkey.office_cd " +
				"AND sd_free_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_free_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 技術 入会金
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sad.sad_sale_proceeds_ticket), 0) AS entrance_price " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)

				"INNER JOIN goods_of_period gop " +
					"ON gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
					"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_entrance_price " +
				"ON sd_entrance_price.company_cd = salkey.company_cd " +
				"AND sd_entrance_price.office_cd = salkey.office_cd " +
				"AND sd_entrance_price.sal_term_id = salkey.sal_term_id " +
				"AND sd_entrance_price.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 店販売上 店販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS sell_sales " +		// 売上金額[金券]
				"FROM " +
					"sales sal " +

				"INNER JOIN sales_details sad " +
					"ON  sad.company_cd = sal.company_cd " +
					"AND sad.sales_no = sal.sales_no " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

				"INNER JOIN sales_staff staf " +
					"ON staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +

				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_sales " +
				"ON sd_sell_sales.company_cd = salkey.company_cd " +
				"AND sd_sell_sales.office_cd = salkey.office_cd " +
				"AND sd_sell_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( "+
				// 店販売上 店販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_head_count), 0) AS sell_count " +
				"FROM " +
				"( " +
					"SELECT " +
						"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					"FROM " +
						"sales sal " +
					"INNER JOIN sales_details sad " +
						"ON sad.company_cd = sal.company_cd " +
						"AND sad.sales_no = sal.sales_no " +
						"AND sad.office_cd = sal.office_cd " +
						"AND sad.sad_term_id = sal.sal_term_id " +
						"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
						"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"INNER JOIN sales_staff staf " +
						"ON staf.company_cd = sal.company_cd " +
						"AND staf.office_cd = sal.office_cd " +
						"AND staf.term_id = sal.sal_term_id " +
						"AND staf.sales_no = sal.sales_no " +
						"AND staf.sales_details_no = sad.sales_details_no " +
						"AND staf.ha_user_id = /*haUserId*/ " +
						"AND staf.sale_proceeds_ticket <> 0 " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.office_cd = /*officeCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
						"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				") sskey " +
				"INNER JOIN sales sal " +
					"ON sal.company_cd = sskey.company_cd " +
					"AND sal.office_cd = sskey.office_cd " +
					"AND sal.sal_term_id = sskey.sal_term_id " +
					"AND sal.sales_no = sskey.sales_no " +
					"AND sal.company_cd = /*companyCd*/ " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_sell_count " +
				"ON sd_sell_count.company_cd = salkey.company_cd " +
				"AND sd_sell_count.office_cd = salkey.office_cd " +
				"AND sd_sell_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_sell_count.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_sale_proceeds_ticket), 0) AS company_sales " +		// 売上金額[金券]

				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_sales " +
				"ON sd_company_sales.company_cd = salkey.company_cd " +
				"AND sd_company_sales.office_cd = salkey.office_cd " +
				"AND sd_company_sales.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_sales.sales_no = salkey.sales_no " +

			"LEFT JOIN " +
			"( " +
				// 社販売上 社販客数
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",COALESCE(SUM(sal.sal_head_count), 0) AS company_count " +
				"FROM " +
					"sales sal " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true(社販)
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND sal.sal_sale_proceeds_ticket <> 0 " +

				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sd_company_count " +
				"ON sd_company_count.company_cd = salkey.company_cd " +
				"AND sd_company_count.office_cd = salkey.office_cd " +
				"AND sd_company_count.sal_term_id = salkey.sal_term_id " +
				"AND sd_company_count.sales_no = salkey.sales_no " +
			"GROUP BY " +
				"salkey.sal_open_date "
		)
		@Arguments( { "companyCd", "officeCd", "startDate", "endDate", "haUserId" })
		public List<SalesReportMoneyTypesDto> selectTantouSalesProceedsTicketDays2( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate, String haUserId );


}
