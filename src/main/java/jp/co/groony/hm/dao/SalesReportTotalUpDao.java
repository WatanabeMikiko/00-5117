/**
 * 集計帳票
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesReportTotalUpDto;

/**
 * 集計帳票 Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportTotalUpDto.class)
public interface SalesReportTotalUpDao {

	/**
	 * 指定された期間の集計データを店舗グループごとに取得する
	 * @param 会社コード
	 * @param 店舗グループ番号
	 * @param 期間の開始日
	 * @param 期間日数(1～)
	 * @return 店舗別集計データ
	 */
	@Sql(
		"SELECT " +
			"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no," +
			"sal.of_name, " +			// 店舗名
			"sal.sal_sales_date,"+		// 売上日時
			"sal.sal_kaiin_no,"+		// 会員番号
			"case when sal.kya_name is not null then sal.kya_name else sal.sal_kya_name end as kya_name ,"+			// 顧客名
			"sal.sal_company_sales_flag,"+	// 社販フラグ
			"sal.sal_ha_user_name,"+	// 担当者名
			"sal.sal_nominate_flg, " +	// 指名フラグ
			"sal.sal_goods_discount_subtotal, " +	// 商品合計
			"sal.sal_discount_all, "+	// 会計割引額
			"sal.sal_sale_proceeds, "+	// 売上
			"sal.sal_consumption_tax," +	// 消費税
			"sal.sal_sale_proceeds_cash, " +	// 売上[現金]
			"sal.sal_sale_proceeds_credit, " +	// 売上[クレジット]
			"sal.sal_sale_proceeds_ticket, " +	// 売上[金券]＋利用チャージ
			"sal.sal_sale_proceeds_receivable, " +	// 売上[売掛]
			"sal.sal_course_used "+			// コース利用総額
			",sal.sal_use_charge "+				// 利用チャージ
			",sal.reg_user_name " +				// レジ担当
			",sal.sal_sale_proceeds_taxfree "+	// 売上金額[非課税商品券売上]
			",sal.sal_group_sales_no "+			// 組客のレシート番号
			",sal.sales_details_no"+										// 売上明細番号
			",sal.sad_goods_name"+											// 商品名
			",COALESCE(sal.sal_settlement_fee, 0) as sal_settlement_fee"+											// 手数料
			",COALESCE(sal.sal_postage, 0) as sal_postage"+											// 送料
			",COALESCE(sal.sad_amount, 0) AS sad_amount "+					// 数量
			",COALESCE(sal.sad_goods_price, 0) AS sad_goods_price "+		// 商品金額
			",COALESCE(sal.sad_discount_all, 0) AS sad_discount_all "+		// 商品割引額
			",COALESCE(sal.sad_goods_total, 0) AS sad_goods_total "+		// 商品売上
			",COALESCE(sal.sad_course_used, 0) AS sad_course_used " +		// 商品ごとコース利用額
			",COALESCE(sal.gds_sales_kbn, '1') AS gds_sales_kbn " +			// 商品売上区分
			",COALESCE(sal.sad_ha_user_name, '－') AS sad_ha_user_name " +	// 商品ごと施術担当者名
			",COALESCE(sal.sad_working_mins, 0) AS sad_working_mins " +		// 商品ごと施術時間
			",COALESCE(sal.sad_nominate_flg, false) AS sad_nominate_flg " +	// 商品ごと指名フラグ
			// 前受け機能対応にて追加（項目追加）
			",sal.sal_deposit  " + // 前受け金
			",sal.sal_tax_rate " + // 売上時消費税率
			",sal.sad_tckt_kbn " + // 販売時チケット（回数券）区分
			",sal.sad_discount " + // 総割引額
			",sal.sad_proceeds " + // 売上金額
			",sal.sad_use_prem " + // 利用プレミア
			",sal.sad_ded_prem " + // プレミア控除売上金額
		"FROM "+
		"( "+
			// 日付,曜日コード,曜日文字
			"SELECT "+
				"to_char(to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count), '" + HmConst.FORMAT_YYYYMMDD + "') AS open_date, " +
				"to_char(EXTRACT(DOW FROM to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ,'0') AS week_cd, " +
				"(ARRAY['日','月','火','水','木','金','土']) " +
					"[EXTRACT(DOW FROM to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text " +
			"FROM " +
				"days " +
			"WHERE " +
				"days_count < /*daysCount*/ " +		// 日数を指定(1～)
		") AS day " +
		"INNER JOIN " +
		"( " +
			"SELECT DISTINCT " +
				"ON (salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no " +
					",sal_details.course_flag ,sal_details.sales_details_no ,sal_details.sales_round_no ,sal_details.sales_staff_no) " +
				"salkey.sal_open_date, " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"salkey.sal_sales_date, " +
				"kyadata.sal_kaiin_no, " +
				"kyadata.kokyaku_cd, " +
				"kyadata.kya_name, " +
				"saldata.sal_ha_user_name AS sal_ha_user_name, " +
				"saldata.sal_company_sales_flag AS sal_company_sales_flag, " +
				"saldata.sal_nominate_flg AS sal_nominate_flg, " +
				"saldata.of_name AS of_name, " +
				"COALESCE(saldata.sal_settlement_fee, 0) as sal_settlement_fee, " +
				"COALESCE(saldata.sal_postage, 0) as sal_postage, " +
				"saldata.sal_kya_name AS sal_kya_name, " +
				"COALESCE(saldata.sal_goods_discount_subtotal,0) AS sal_goods_discount_subtotal, " +
				"COALESCE(saldata.sal_sale_proceeds,0) AS sal_sale_proceeds, " +
				"COALESCE(saldata.sal_consumption_tax,0) AS sal_consumption_tax, " +
				"COALESCE(saldata.sal_sale_proceeds_cash,0) AS sal_sale_proceeds_cash, " +
				"COALESCE(saldata.sal_sale_proceeds_credit,0) AS sal_sale_proceeds_credit, " +
				"COALESCE(saldata.sal_sale_proceeds_ticket,0) AS sal_sale_proceeds_ticket, " +
				"COALESCE(saldata.sal_sale_proceeds_receivable,0) AS sal_sale_proceeds_receivable, " +
				"COALESCE(saldata.sal_discount_all,0) AS sal_discount_all, " +
				"COALESCE(sal_course.sal_course_used,0) AS sal_course_used " +
				",sal_details.course_flag " +
				",sal_details.sales_details_no " +
				",sal_details.sales_round_no " +
				",sal_details.sales_staff_no " +
				",sal_details.sad_goods_name " +
				",sal_details.sad_amount " +
				",sal_details.sad_goods_price " +
				",sal_details.sad_discount_all " +
				",sal_details.sad_goods_total " +
				",COALESCE(sal_details.sad_course_used, 0) AS sad_course_used " +
				",sal_details.gds_sales_kbn " +
				",sal_details.ha_user_name AS sad_ha_user_name " +
				",sal_details.sad_working_mins " +
				",sal_details.nominate_flg AS sad_nominate_flg " +
				",salkey.reg_user_name " +
				",saldata.sal_use_charge " +
				",saldata.sal_sale_proceeds_taxfree " +
				",salkey.sal_group_sales_no " +
				// 前受け機能対応にて追加（項目追加）
				",sal_details.sal_deposit  " + // 前受け金
				",sal_details.sal_tax_rate " + // 売上時消費税率
				",sal_details.sad_tckt_kbn " + // 販売時チケット（回数券）区分
				",sal_details.sad_discount " + // 総割引額
				",sal_details.sad_proceeds " + // 売上金額
				",sal_details.sad_use_prem " + // 利用プレミア
				",sal_details.sad_ded_prem " + // プレミア控除売上金額
			"FROM " +
			"( " +
				// 売上キー, 返品と人数 0 は除外
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date ,sal.sal_open_date " +
					", huop.ha_user_name AS reg_user_name " +
					", CASE WHEN sal.sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
						"THEN (SELECT MIN(s2.sales_no) " +
								"FROM sales s2 " +
								"WHERE sal.company_cd = s2.company_cd " +
								// 前受け機能対応にて追加（SQL適正化）
								"AND s2.company_cd = /*companyCd*/ " +
								"AND sal.office_cd = s2.office_cd " +
								"AND sal.sal_term_id = s2.sal_term_id " +
								"AND sal.sal_group_no = s2.sal_group_no " +
								"AND s2.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
								"AND s2.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) ) " +
						"ELSE null " +
					"END AS sal_group_sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"tgm.company_cd = /*companyCd*/ " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal.office_cd " +

				"LEFT JOIN hansoku_user_of_period huop " +
				"ON sal.company_cd = huop.company_cd " +
				// 前受け機能対応にて追加（SQL適正化）
				"AND huop.company_cd = /*companyCd*/ " +
				"AND sal.reg_user = huop.ha_user_id " +
				"AND sal.reg_date >= op_start_date " +
				"AND sal.reg_date < op_end_date " +

				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, sal.sal_open_date, huop.ha_user_name, sal_group_sales_no " +
			") salkey " +
			"INNER JOIN " +
			"( " +
				// 顧客情報
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_kaiin_no, kya.kokyaku_cd, kya.kya_name " +
				"FROM " +
					"sales sal " +
				"LEFT JOIN " +
					"kokyaku kya " +
				"ON " +
						"kya.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND kya.company_cd = /*companyCd*/ " +
					"AND kya.kya_kaiin_no = sal.sal_kaiin_no " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
			") kyadata " +
			"ON " +
					"kyadata.company_cd = salkey.company_cd " +
				// 前受け機能対応にて追加（SQL適正化）
				"AND kyadata.company_cd = /*companyCd*/ " +
				"AND kyadata.office_cd = salkey.office_cd " +
				"AND kyadata.sal_term_id = salkey.sal_term_id " +
				"AND kyadata.sales_no = salkey.sales_no " +
			"INNER JOIN " +
			"( " +
				// 担当,売上,総割引,会計割引,商品割引,社販フラグ
				// 売上明細が存在する
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
//					"sal.sal_ha_user_name, sal.sal_goods_discount_subtotal, sal.sal_sale_proceeds, sal.sal_consumption_tax, " +
					"sal.sal_ha_user_name, " +
					"sal.sal_subtotal AS sal_goods_discount_subtotal, " +
					"sal.sal_sale_proceeds, " +
					"sal.sal_consumption_tax, " +
					"sal.sal_settlement_fee, " +
					"sal.sal_postage, " +
					"sal.sal_kya_name, " +
					"sal.sal_sale_proceeds_cash, " +
					"sal.sal_sale_proceeds_credit, " +
//					"sal.sal_sale_proceeds_ticket+sal.sal_use_charge AS sal_sale_proceeds_ticket, " +
					"sal.sal_sale_proceeds_ticket, " +
					"sal.sal_use_charge, " +
					"sal.sal_sale_proceeds_taxfree, " +
					"sal.sal_sale_proceeds_receivable, " +
					"sal.sal_discount_all, " +	// 総割引
					"sal.sal_company_sales_flag, sal.sal_nominate_flg, oop.of_name " +
				"FROM " +
					"sales sal " +
				"INNER JOIN office_of_period oop " +
					"ON oop.office_cd = sal.office_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND oop.company_cd = /*companyCd*/ " +
					"AND oop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND oop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
				"INNER JOIN " +
					"sales_details sad " +
				"ON " +
						"sad.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +

				"UNION ALL " +
				// コースチケット利用が存在する
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
//					"sal.sal_ha_user_name, sal.sal_goods_discount_subtotal, sal.sal_sale_proceeds, sal.sal_consumption_tax, " +
					"sal.sal_ha_user_name, sal.sal_subtotal AS sal_goods_discount_subtotal, sal.sal_sale_proceeds, sal.sal_consumption_tax, " +
					"sal.sal_settlement_fee, " +
					"sal.sal_postage, " +
					"sal.sal_kya_name, " +
					"sal.sal_sale_proceeds_cash, " +
					"sal.sal_sale_proceeds_credit, " +
//					"sal.sal_sale_proceeds_ticket+sal.sal_use_charge AS sal_sale_proceeds_ticket, " +
					"sal.sal_sale_proceeds_ticket, " +
					"sal.sal_use_charge, " +
					"sal.sal_sale_proceeds_taxfree, " +
					"sal.sal_sale_proceeds_receivable, " +
					"sal.sal_discount_all, " +	// 総割引
					"sal.sal_company_sales_flag, sal.sal_nominate_flg, oop.of_name " +
				"FROM " +
					"sales sal " +
				"INNER JOIN office_of_period oop " +
					"ON oop.office_cd = sal.office_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND oop.company_cd = /*companyCd*/ " +
					"AND oop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND oop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
				"INNER JOIN " +
					"sales_course_tickets_details sctd " +
				"ON " +
					"sctd.company_cd = /*companyCd*/ " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
			") saldata " +
			"ON " +
					"saldata.company_cd = salkey.company_cd " +
				// 前受け機能対応にて追加（SQL適正化）
				"AND saldata.company_cd = /*companyCd*/ " +
				"AND saldata.office_cd = salkey.office_cd " +
				"AND saldata.sal_term_id = salkey.sal_term_id " +
				"AND saldata.sales_no = salkey.sales_no " +
			"LEFT JOIN " +
			"( " +
				// コースチケット利用
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sctd.sale_proceeds),0) AS sal_course_used " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_course_tickets_details sctd " +
				"ON " +
					"sctd.company_cd = /*companyCd*/ " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND sal.sal_company_sales_flag = false " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") sal_course " +
			"ON " +
					"sal_course.company_cd = salkey.company_cd " +
				// 前受け機能対応にて追加（SQL適正化）
				"AND sal_course.company_cd = /*companyCd*/ " +
				"AND sal_course.office_cd = salkey.office_cd " +
				"AND sal_course.sal_term_id = salkey.sal_term_id " +
				"AND sal_course.sales_no = salkey.sales_no " +
			"INNER JOIN " +
			"( " +
				// 商品詳細
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",ss.sales_staff_no " +			// スタッフ売上No
					",false AS course_flag " +		// コース利用
					",sad.sales_details_no " +		// 売上詳細番号
					",0 AS sales_round_no " +		// 回目
					",sad.sad_goods_name " +		// 商品名
					",sad.sad_amount " +			// 数量
					",sad.sad_goods_price " +		// 価格
					",sad.sad_discount + sad.sad_special_discount_goods AS sad_discount_all " +		// 割引
					",sad.sad_goods_price * sad.sad_amount AS sad_goods_total " +	// 売上
					",0 AS sad_course_used	" +		// コース利用金額
					",sad.sad_sales_kbn AS gds_sales_kbn " +	// 売上区分
					",huop.ha_user_name " +			// 施術担当者名
					",COALESCE(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60, 0) AS sad_working_mins " +	// 施術時間
					",COALESCE(rss.nominate_flg, false) AS nominate_flg " +		// 指名フラグ
					// 前受け機能対応にて追加（項目追加）
					",CASE WHEN sad.sad_ticket_kbn <> '0' THEN sad.sad_sale_proceeds " +
					"ELSE 0 END                    AS sal_deposit  " + // 前受け金
					",sal.sal_consumption_tax_rate AS sal_tax_rate " + // 売上時消費税率
					",sad.sad_ticket_kbn           AS sad_tckt_kbn " + // 販売時チケット（回数券）区分
					",sad.sad_discount_all         AS sad_discount " + // 総割引額
					",sad.sad_sale_proceeds        AS sad_proceeds " + // 売上金額
					",sad.sad_use_premium          AS sad_use_prem " + // 利用プレミア
					",sad.sad_deduct_premium       AS sad_ded_prem " + // 利用プレミア控除
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_details sad " +
				"ON " +
						"sad.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sad.company_cd = /*companyCd*/ " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +
				"LEFT JOIN " +
					"sales_staff_temp ss " +
				"ON " +
						"ss.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND ss.company_cd = /*companyCd*/ " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.sales_details_no = sad.sales_details_no " +
				"LEFT JOIN " +
					"hansoku_user_of_period huop " +
				"ON " +
					"huop.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND huop.company_cd = /*companyCd*/ " +
					"AND huop.ha_user_id = ss.ha_user_id " +
					"AND huop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND huop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前
				"LEFT JOIN " +
					"reservation rsv " +
				"ON  " +
					"rsv.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND rsv.company_cd = /*companyCd*/ " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号
				"LEFT JOIN " +
					"reservation_staff rss " +
				"ON " +
					"rss.company_cd = rsv.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND rss.company_cd = /*companyCd*/ " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.ha_user_id = ss.ha_user_id " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +

				"UNION ALL " +

				// コースチケット利用
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
					",ss.sales_staff_no " +		// スタッフ売上No
					",true AS course_flag " +		// コース利用
					",sctd.sales_course_tickets_no AS sales_details_no " +		// 販売済コースチケット番号(売上詳細番号)
					",sctd.sales_round_no AS sales_round_no " +		// 回目
					",(sct.goods_name||' '||sctd.sales_round_no||'. '||sctd.ctd_name) AS sad_goods_name " +		// 商品名
					",1 AS sad_amount " +		// 数量
					",0 AS sad_goods_price " +	// 価格
					",0 AS sad_discount_all " +	// 割引
					",0 AS sad_goods_total " +	// 売上
					",sctd.sale_proceeds AS sad_course_used " +		// コース利用金額
					",'1' AS gds_sales_kbn " +	// 売上区分
					",huop.ha_user_name " +		// 施術担当者名
					",COALESCE(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60, 0) AS sad_working_mins " +	// 施術時間
					",COALESCE(rss.nominate_flg, false) AS nominate_flg " +
					// 前受け機能対応にて追加（項目追加）
					",0                            AS sal_deposit  " + // 前受け金
					",sal.sal_consumption_tax_rate AS sal_tax_rate " + // 売上時消費税率
					",'0'                          AS sad_tckt_kbn " + // 販売時チケット（回数券）区分
					",0                            AS sad_discount " + // 総割引額
					",0                            AS sad_proceeds " + // 売上金額
					",0                            AS sad_use_prem " + // 利用プレミア
					",0                            AS sad_ded_prem " + // 利用プレミア控除
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_course_tickets_details sctd " +
				"ON " +
					"sctd.company_cd = /*companyCd*/ " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"INNER JOIN " +
					"sales_course_tickets sct " +
				"ON " +
						"sct.company_cd = sctd.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sct.company_cd = /*companyCd*/ " +
					"AND sct.office_cd = sctd.office_cd " +
					"AND sct.term_id = sctd.term_id " +
					"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
				"INNER JOIN " +
					"sales_staff_temp ss " +
				"ON " +
						"ss.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND ss.company_cd = /*companyCd*/ " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.sales_details_no IS NULL " +
					"AND ss.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND ss.sales_round_no = sctd.sales_round_no " +
				"INNER JOIN " +
						"hansoku_user_of_period huop " +
				"ON " +
						"huop.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND huop.company_cd = /*companyCd*/ " +
					"AND huop.ha_user_id = ss.ha_user_id " +
					"AND huop.op_start_date <= sal.sal_sales_date " +		// 売上日時 が 期間化開始日時 より後
					"AND huop.op_end_date > sal.sal_sales_date " +			// 売上日時 が 期間化終了日時 より前
				"LEFT JOIN " +
					"reservation rsv " +
				"ON " +
						"rsv.company_cd = sal.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND rsv.company_cd = /*companyCd*/ " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号
				"LEFT JOIN " +
						"reservation_staff rss " +
				"ON " +
						"rss.company_cd = rsv.company_cd " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND rss.company_cd = /*companyCd*/ " +
					"AND rss.office_cd = rsv.office_cd " +			// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +				// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.ha_user_id = ss.ha_user_id " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND sal.sal_company_sales_flag = false " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
			") sal_details " +
			"ON " +
					"sal_details.company_cd = salkey.company_cd " +
				// 前受け機能対応にて追加（SQL適正化）
				"AND sal_details.company_cd = /*companyCd*/ " +
				"AND sal_details.office_cd = salkey.office_cd " +
				"AND sal_details.sal_term_id = salkey.sal_term_id " +
				"AND sal_details.sales_no = salkey.sales_no " +

			"ORDER BY salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, sal_details.sales_details_no " +
					", sal_details.course_flag ,sal_details.sales_details_no ,sal_details.sales_round_no ,sal_details.sales_staff_no " +
		") sal " +
			"ON to_char(sal.sal_open_date,'yyyy/MM/dd') = day.open_date " +
		"ORDER BY sal.sal_sales_date, sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"sal.sal_course_used, sal.sales_details_no, sal.sales_round_no ,sal.sales_staff_no "
	)
	@Arguments( { "companyCd", "tenpoGroupNo", "startDate", "daysCount" })
	public List<SalesReportTotalUpDto> selectSalesReportTotalUpData( Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, long daysCount );

	static final String SALES_KEY_TEMP =
	"SELECT \r\n" +
	"	s1.company_cd, \r\n" +
	"	s1.office_cd, \r\n" +
	"	s1.sal_term_id, \r\n" +
	"	s1.sales_no, \r\n" +
	"	s1.sal_group_sales_no, \r\n" +
	"	NOT EXISTS(\r\n" +
	"		SELECT 1 \r\n" +
	"		FROM sales_details sad\r\n" +
	"		WHERE sad.company_cd = /*companyCd*/327\r\n" +
	"		AND sad.company_cd = s1.company_cd\r\n" +
	"		AND sad.office_cd = s1.office_cd\r\n" +
	"		AND sad.sad_term_id = s1.sal_term_id\r\n" +
	"		AND sad.sales_no = s1.sales_no\r\n" +
	"	) \r\n" +
	"	AND NOT EXISTS(\r\n" +
	"		SELECT 1 \r\n" +
	"		FROM sales_course_tickets_details sctd \r\n" +
	"		WHERE sctd.company_cd = /*companyCd*/327 \r\n" +
	"		AND sctd.company_cd = s1.company_cd \r\n" +
	"		AND sctd.used_office_cd = s1.office_cd \r\n" +
	"		AND sctd.used_term_id = s1.sal_term_id \r\n" +
	"		AND sctd.used_sales_no = s1.sales_no \r\n" +
	"		AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' \r\n" +
	"	) AS none_details_flag, \r\n" +
	"	NOT EXISTS(\r\n" +
	"		SELECT 1 \r\n" +
	"		FROM sales_details sad\r\n" +
	"		WHERE sad.company_cd = /*companyCd*/327\r\n" +
	"		AND sad.company_cd = s1.company_cd\r\n" +
	"		AND sad.office_cd = s1.office_cd\r\n" +
	"		AND sad.sad_term_id = s1.sal_term_id\r\n" +
	"		AND sad.sales_no = s1.sales_no\r\n" +
	"	) \r\n" +
	"	AND NOT EXISTS(\r\n" +
	"		SELECT 1 \r\n" +
	"		FROM sales_monthly_membership_fee_tickets smmft1 \r\n" +
	"		WHERE smmft1.company_cd = /*companyCd*/327 \r\n" +
	"		AND smmft1.company_cd = s1.company_cd \r\n" +
	"		AND smmft1.used_office_cd = s1.office_cd \r\n" +
	"		AND smmft1.used_term_id = s1.sal_term_id \r\n" +
	"		AND smmft1.used_sales_no = s1.sales_no \r\n" +
	"		AND smmft1.used_kbn = '" + HmConst.USED_KBN_USED + "' \r\n" +
	"	) AS none_details_subscription_flag \r\n" +
	"FROM ( \r\n" +
	"	SELECT \r\n" +
	"		s2.company_cd, \r\n" +
	"		s2.office_cd, \r\n" +
	"		s2.sal_term_id, \r\n" +
	"		s2.sales_no, \r\n" +
	"		s2.sal_sales_date, \r\n" +
	"		s2.sal_open_date, \r\n" +
			//親会計が売上明細も利用コースチケットも無い場合があるため、ここで取得（WHEREで絞ると親会計のsales_noが取得できなくなる）
	"		CASE WHEN s2.sal_kumikyaku_payer_kaiin_no IS NOT NULL \r\n" +
	"			THEN MIN(s2.sales_no) OVER(PARTITION BY s2.company_cd, s2.office_cd, s2.sal_term_id, s2.sal_group_no) \r\n" +
	"		ELSE null \r\n" +
	"		END AS sal_group_sales_no \r\n" +
	"	FROM sales s2 \r\n" +
	"	WHERE s2.company_cd = /*companyCd*/327 \r\n" +
	"	AND s2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' \r\n" +

	"/*IF daysCount > 0*/" +
	"	AND s2.sal_open_date >= to_date(/*startDate*/'2018/06/01', 'yyyy/MM/dd') \r\n" +
	"	AND s2.sal_open_date <= to_date(/*startDate*/'2018/06/01', 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * /*daysCount*/30) - (cast('1 days' AS INTERVAL) * 1) \r\n" +
	"/*END*/" +

	"/*IF tenpoGroupNo != null*/" +
	"	AND EXISTS( \r\n" +
	"		SELECT 1 \r\n" +
	"		FROM tenpo_group_mapping tgm \r\n" +
	"		WHERE tgm.company_cd = /*companyCd*/327 \r\n" +
	"		AND tgm.tenpo_group_no = /*tenpoGroupNo*/929 \r\n" +
	"		AND tgm.office_cd = s2.office_cd ) \r\n" +
	"/*END*/" +

	"/*IF showAccountReceivable == 2*/" +
	"	AND NOT EXISTS ( \r\n" +
	"		SELECT 1 \r\n" +
	"		FROM hire_purchase_details hpd \r\n" +
	"		WHERE hpd.company_cd = s2.company_cd \r\n" +
	"		AND hpd.receivable_office_cd = s2.office_cd \r\n" +
	"		AND hpd.receivable_term_id = s2.sal_term_id \r\n" +
	"		AND hpd.receivable_sales_no = s2.sales_no ) \r\n" +
	"	AND NOT EXISTS( \r\n" +
	"		SELECT 1 \r\n" +
	"		FROM hire_purchase_import_details hpid \r\n" +
	"		WHERE hpid.company_cd = s2.company_cd \r\n" +
	"		AND hpid.receivable_office_cd = s2.office_cd \r\n" +
	"		AND hpid.receivable_term_id = s2.sal_term_id \r\n" +
	"		AND hpid.receivable_sales_no = s2.sales_no ) \r\n" +
	"/*END*/" +

	") s1 \r\n" +
	"WHERE s1.company_cd = /*companyCd*/327 \r\n" +
	"/*IF officeCd != null*/AND s1.office_cd = /*officeCd*/496 /*END*/\r\n" +
	"/*IF termId != null*/AND s1.sal_term_id = /*termId*/'1' /*END*/\r\n" +
	"/*IF salesNo != null*/AND (s1.sales_no = /*salesNo*/2200128 OR s1.sal_group_sales_no = /*salesNo*/2200085) /*END*/\r\n" +
	"ORDER BY s1.sal_open_date, s1.sal_sales_date, s1.company_cd, s1.office_cd, s1.sal_term_id, s1.sales_no \r\n";

	/**
	 * 指定された期間の集計データを店舗グループごとに取得する
	 * ↑のチューニング版
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param daysCount
	 * @return
	 */
	@Sql(
			"WITH sales_key_temp AS ( \r\n" +
			SALES_KEY_TEMP +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ \r\n" +
			") " +
			" , sales_data_temp AS ( " +
			"SELECT " +
				"DISTINCT ON ( " +
					"sal.sal_open_date, sal.sal_sales_date, sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"sales_details_no, sctd.sales_round_no, ss.sales_staff_no, sctd.sale_proceeds, course_flag.course_flag, sctd.sales_course_tickets_no, sctd.sales_round_no, accounts_receivable_sales.receivable_receipt_order ) " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"oop.of_name, " +		//店舗名
				"sal.sal_sales_date, " +//売上日時
				"sal.sal_open_date, " +	//売上営業日
				"sal.sal_kaiin_no, " +	//会員番号
				"COALESCE(kya.kya_name, sal.sal_kya_name) AS kya_name, " +//顧客名
				"fvod.fv_open_date, " + //初回来店日
				"sal.sal_company_sales_flag, " +//社販フラグ
				"sal.sal_ha_user_name, " +		//担当者名
				"sal.sal_nominate_flg, " +		//指名フラグ
				"gds.gds_public_goods_cd, " +		//公開商品コード
				"COALESCE(kya.kya_public_kaiin_no, '') as kya_public_kaiin_no, " +		//公開会員番号
				"COALESCE(sal.sal_goods_discount_subtotal,0) AS sal_goods_discount_subtotal, " +//商品合計
				"COALESCE(sal.sal_subtotal,0) AS sal_subtotal, " +								//小計
				"COALESCE(sal.sal_discount_all,0) AS sal_discount_all, " +						//総割引額
				"COALESCE(sal.sal_use_point,0) AS sal_use_point, " +							//利用ポイント
				"COALESCE(sal.sal_sale_proceeds,0) AS sal_sale_proceeds, " +					//売上
				"COALESCE(sal.sal_consumption_tax,0) AS sal_consumption_tax, " +				//消費税
				"COALESCE(sal.sal_sale_proceeds_cash,0) AS sal_sale_proceeds_cash, " +			//売上[現金]
				"COALESCE(sal.sal_sale_proceeds_credit,0) AS sal_sale_proceeds_credit, " +		//売上[クレジット]
				"COALESCE(sal.sal_sale_proceeds_ticket,0) AS sal_sale_proceeds_ticket, " +		//売上[金券]＋利用チャージ
				"COALESCE(sal.sal_sale_proceeds_receivable,0) AS sal_sale_proceeds_receivable, " +//売上[売掛]
				"sal.sal_use_charge, " +						//利用チャージ
				"huop_sal.ha_user_name AS reg_user_name, " +	//レジ担当
				"huop_sal.ha_user_id AS reg_user_id, " + 		//レジ担当ID
				"sal.sal_sale_proceeds_taxfree, " +				//売上金額[非課税商品券売上]
				"skt.sal_group_sales_no, " +					//組客のレシート番号
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +		//売上明細番号
					"THEN sad.sales_details_no " +
					"WHEN course_flag.course_flag " +
					"THEN sctd.sales_course_tickets_no " +
					"ELSE smmft.smmft_no " +
				"END AS sales_details_no, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +		//商品名
					"THEN sad.sad_goods_name " +
					"WHEN course_flag.course_flag THEN sct.goods_name " +
					"ELSE smmfg.goods_name " +
				"END AS sad_goods_name, " +
				"CASE when course_flag.course_flag " + 
					"THEN sctd.sales_round_no || '. ' || coalesce(sctd.ctd_name, '') " +
					"ELSE smmft.round_no || '. ' || coalesce(smmft.smmfg_name, '') " +
				"END AS sales_round_no_ctd_name, " + //回目 + ". " + 販売時施術名称
				"COALESCE(sal.sal_settlement_fee, 0) as sal_settlement_fee, " +	//手数料
				"COALESCE(sal.sal_postage, 0) as sal_postage," +				//送料
				"CASE WHEN NOT course_flag.course_flag and NOT monthly_flag.monthly_flag " +//数量
					"THEN sad.sad_amount " +
					"ELSE 1 " +
				"END AS sad_amount, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//商品金額
					"THEN sad.sad_goods_price " +
					"ELSE 0 " +
				"END AS sad_goods_price, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//商品割引額
					"THEN COALESCE(sad.sad_discount + sad.sad_special_discount_goods + COALESCE(DtGoods.discount_ticket_goods, 0), 0) " +
					"ELSE 0 " +
				"END AS sad_discount_all, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//商品売上
					"THEN COALESCE(sad.sad_goods_price * sad.sad_amount, 0) " +
					"ELSE 0 " +
				"END AS sad_goods_total, " +
				"CASE WHEN NOT course_flag.course_flag " +//商品ごとコース利用額
					"THEN 0 " +
					"ELSE COALESCE(sctd.sale_proceeds, 0) " +
				"END AS sad_course_used, " +
				
				"CASE WHEN NOT course_flag.course_flag " +//商品ごとコース利用額
				"THEN coalesce(smmft.sale_proceeds, 0) " +
				"ELSE 0 " +
			"END AS sad_monthly_used, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//商品売上区分
					"THEN COALESCE(sad.sad_sales_kbn, '1') " +
					"ELSE '1' " +
				"END AS gds_sales_kbn, " +
				"COALESCE(huop_ss.ha_user_name, sal.sal_ha_user_name) AS sad_ha_user_name, " +					//商品ごと施術担当者名
				// "COALESCE(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60 * COALESCE(abs(sad.sad_amount), 0 ), 0) AS sad_working_mins, " +	//商品ごと施術時間
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag THEN COALESCE(EXTRACT(EPOCH from cast(ss.working_mins as timestamp with time zone)) / 60 * COALESCE(abs(sad.sad_amount), 0 ), 0) " +  //商品ごと施術時間
				"WHEN course_flag.course_flag then coalesce(extract(EPOCH from cast(ss.working_mins as timestamp with time zone)) / 60, 0) " +
				"ELSE smmft.working_mins " +
				"END as sad_working_mins, " +
				"COALESCE(rss.nominate_flg, false) AS sad_nominate_flg, " +						//商品ごと指名フラグ
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag AND sad.sad_ticket_kbn <> '0' " +//前受け金
					"THEN sad.sad_sale_proceeds " +
					"ELSE 0 " +
				"END AS sal_deposit, " +
				"sal.sal_consumption_tax_rate AS sal_tax_rate, " +//売上時消費税率
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//販売時チケット（回数券）区分
					"THEN sad.sad_ticket_kbn " +
					"ELSE '0' " +
				"END AS sad_tckt_kbn, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//総割引額
					"THEN sad.sad_discount_all " +
					"ELSE 0 " +
				"END AS sad_discount, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//売上金額
					"THEN sad.sad_sale_proceeds " +
					"ELSE 0 " +
				"END AS sad_proceeds, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//利用プレミア
					"THEN sad.sad_use_premium " +
					"ELSE 0 " +
				"END AS sad_use_prem, " +
				"CASE WHEN NOT course_flag.course_flag AND NOT monthly_flag.monthly_flag " +//プレミア控除売上金額
					"THEN sad.sad_deduct_premium " +
					"ELSE 0 " +
				"END AS sad_ded_prem, " +

				"sal.sal_group_no, " +					//組番号
				"sal.sal_kumikyaku_payer_kaiin_no, " + 	//組客支払者会員番号
				"sal.sal_combine_add_count, " +//合算回数
				"sal.sal_combine_renew_count, " +//クレジット合算回数
				"rsv.sales_combine_cnt as rsv_sales_combine_cnt, " +//合算会計回数

				"sal.sal_returned_office_cd, " +					//返品元オフィスコード
				"sal.sal_returned_term_id, " +					//返品元端末ID
				//返品元レシート番号
				"case when sal.sal_returned_resheet_no is not null and sal.sal_returned_resheet_no != 0 then " +

					//組客なら支払い者のレシート番号。（チケット解約のとき支払い者の情報は消えてるが組客の場合があるので対象）
					"case when sal.sal_kumikyaku_payer_kaiin_no is not null or cancel_course_tickets.sales_course_tickets_no is not null or cancel_charge_tickets.sales_charge_tickets_no is not null then " +

                        "(select min(sales_no) from sales t2 " +
                        "inner join " +
                        "(select distinct company_cd, office_cd, sal_term_id, sal_group_no from sales " +
                        "where " +
                        "company_cd = sal.company_cd " +
                        "and office_cd = sal.sal_returned_office_cd " +
                        "and sal_term_id = sal.sal_returned_term_id " +
                        "and sales_no = sal.sal_returned_resheet_no) as t1 " +
                        "on (t2.company_cd = t1.company_cd and t2.office_cd = t1.office_cd and t2.sal_term_id = t1.sal_term_id and t2.sal_group_no = t1.sal_group_no)) " +

                    "else sal.sal_returned_resheet_no end " +

                "else sal.sal_returned_resheet_no end as sal_returned_resheet_no, " +

				"cancel_course_tickets.sales_course_tickets_no as cancel_sales_course_tickets_no, " +					//解約販売済コースチケット番号
				"cancel_charge_tickets.sales_charge_tickets_no as cancel_sales_charge_tickets_no, " +					//解約販売済チャージチケット番号
				"accounts_receivable_sales.receivable_sales_resheet_no as accounts_receivable_resheet_no, " +				//売掛金入金レシート番号
				"accounts_receivable_sales.receivable_receipt_order, " +												//売掛金支払レシート順序
				"skt.none_details_flag, " +
				"skt.none_details_subscription_flag " +

			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_key_temp skt " +
			"ON " +
				"skt.company_cd = sal.company_cd " +
				"AND skt.office_cd = sal.office_cd " +
				"AND skt.sal_term_id = sal.sal_term_id " +
				"AND skt.sales_no = sal.sales_no " +
			"CROSS JOIN ( " +
				"SELECT true AS course_flag " +
				"UNION " +
				"SELECT false AS course_flag " +
			") course_flag " +
			"CROSS JOIN ( " +
			"SELECT true AS monthly_flag " +
			"UNION " +
			"SELECT false AS monthly_flag " +
		") monthly_flag " +
			"LEFT JOIN " +
				"hansoku_user_of_period huop_sal " +
			"ON " +
				"huop_sal.company_cd = /*companyCd*/ " +
				"AND sal.company_cd = huop_sal.company_cd " +
				"AND sal.reg_user = huop_sal.ha_user_id " +
				"AND sal.reg_date >= op_start_date " +
				"AND sal.reg_date < op_end_date " +
			//売上明細
			"LEFT JOIN " +
				"sales_details sad " +
			"ON " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND NOT course_flag.course_flag " +
				"AND NOT monthly_flag.monthly_flag " +
			// 商品
			"LEFT JOIN " +
			    "goods gds " +
			"ON " +
			    "gds.company_cd = /*companyCd*/ " +
			    "AND gds.gds_goods_id = sad.sad_goods_id " +
			//利用コースチケット
			"LEFT JOIN " +
				"sales_course_tickets_details sctd " +
			"ON " +
				"sctd.company_cd = /*companyCd*/ " +
				"AND sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"AND course_flag.course_flag " +
			"LEFT JOIN " +
				"sales_course_tickets sct " +
			"ON " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
				

			"LEFT JOIN " +
				"sales_monthly_membership_fee_tickets smmft " +
			"ON " +
				"smmft.company_cd = /*companyCd*/ " +
				"AND smmft.company_cd = sal.company_cd " +
				"AND smmft.used_office_cd = sal.office_cd " +
				"AND smmft.used_term_id = sal.sal_term_id " +
				"AND smmft.used_sales_no = sal.sales_no " +
				"AND smmft.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"AND monthly_flag.monthly_flag " +
				
			"LEFT JOIN " +
				"sales_monthly_membership_fee_payment smmfp " +
			"ON " +
				"smmfp.company_cd = /*companyCd*/ " +
				"AND smmfp.company_cd = smmft.company_cd " +
				"AND smmfp.office_cd = smmft.office_cd " +
				"AND smmfp.term_id = smmft.term_id " +
				"AND smmfp.smmfg_no = smmft.smmfg_no " +
				"AND smmfp.smmfp_no = smmft.smmfp_no " +
				"AND smmfp.regist_kbn = smmft.regist_kbn " +
				
			"LEFT JOIN " + 
			"sales_monthly_membership_fee_goods smmfg " +
			"ON " +
				"smmfg.company_cd = /*companyCd*/ " +
				"AND smmfg.company_cd = smmft.company_cd " +
				"AND smmfg.office_cd = smmft.office_cd " + 
				"AND smmfg.term_id = smmft.term_id " +
				"AND smmfg.smmfg_no = smmft.smmfg_no " +
			//スタッフ売上（売上明細、利用コースチケット共通）
			"LEFT JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = /*companyCd*/ " +
				"AND ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND " +
					"CASE " +//sales_details_noが入っているときは売上明細と結合し、入っていないときは販売済コースチケット明細と結合する
						"WHEN ss.sales_details_no IS NOT NULL THEN " +
							"ss.sales_details_no = sad.sales_details_no " +
						"ELSE " +
							"ss.sales_course_tickets_no = sctd.sales_course_tickets_no " +
							"AND ss.sales_round_no = sctd.sales_round_no " +
					"END " +
			"LEFT JOIN " +
				"hansoku_user_of_period huop_ss " +
			"ON " +
				"huop_ss.company_cd = /*companyCd*/ " +
				"AND huop_ss.company_cd = ss.company_cd " +
				"AND huop_ss.ha_user_id = ss.ha_user_id " +
				"AND huop_ss.op_start_date <= sal.sal_sales_date " +//売上日時 が 期間化開始日時 より後
				"AND huop_ss.op_end_date > sal.sal_sales_date " +	//売上日時 が 期間化終了日時 より前
			//予約（売上明細、利用コースチケット共通）
			"LEFT JOIN " +
				"reservation rsv " +
			"ON " +
				"rsv.company_cd = /*companyCd*/ " +
				"AND rsv.company_cd = sal.company_cd " +
				"AND rsv.sal_office_cd = sal.office_cd " +
				"AND rsv.sal_term_id = sal.sal_term_id " +
				"AND rsv.sales_no = sal.sales_no " +
			"LEFT JOIN " +
				"reservation_staff rss " +
			"ON " +
				"rss.company_cd = /*companyCd*/ " +
				"AND rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +
				"AND rss.term_id = rsv.term_id " +
				"AND rss.reservation_cd = rsv.reservation_cd " +
				"AND rss.ha_user_id = ss.ha_user_id " +
			"LEFT JOIN " +
				"kokyaku kya " +
			"ON " +
				"kya.company_cd = /*companyCd*/ " +
				"AND kya.company_cd = sal.company_cd " +
				"AND kya.kya_kaiin_no = sal.sal_kaiin_no " +
			"LEFT JOIN " +
				"office_of_period oop " +
			"ON " +
				"oop.company_cd = /*companyCd*/ " +
				"AND oop.office_cd = sal.office_cd " +
				"AND oop.op_start_date <= sal.sal_sales_date " +//売上日時 が 期間化開始日時 より後
				"AND oop.op_end_date > sal.sal_sales_date " +	//売上日時 が 期間化終了日時 より前
			"LEFT JOIN " +
				"first_visit_open_date fvod " +
			"ON " +
				"fvod.company_cd = /*companyCd*/ " +
				"AND fvod.office_cd = sal.office_cd " +
				"AND fvod.kaiin_no = sal.sal_kaiin_no " +

			//コースチケット解約
			"LEFT JOIN " +
				"sales_course_tickets cancel_course_tickets " +
			"ON " +
				"cancel_course_tickets.company_cd = sal.company_cd " +
				"AND cancel_course_tickets.cancel_office_cd = sal.office_cd " +
				"AND cancel_course_tickets.cancel_term_id = sal.sal_term_id " +
				"AND cancel_course_tickets.cancel_sales_no = sal.sales_no " +

			//チャージチケット解約
			"LEFT JOIN " +
				"sales_charge_tickets cancel_charge_tickets " +
			"ON " +
				"cancel_charge_tickets.company_cd = sal.company_cd " +
				"AND cancel_charge_tickets.cancel_office_cd = sal.office_cd " +
				"AND cancel_charge_tickets.cancel_term_id = sal.sal_term_id " +
				"AND cancel_charge_tickets.cancel_sales_no = sal.sales_no " +

			//売掛金入金
			"LEFT JOIN " +
				"( SELECT DISTINCT" +
					    " receivable_office_cd" +
					   ", receivable_term_id" +
					   ", receivable_sales_no" +
					   ", office_cd || '-' || term_id || '-' || sales_no as receivable_sales_resheet_no" +
					   ", receivable_receipt_order" +
				   " FROM hire_purchase_details" +
				  " WHERE company_cd = /*companyCd*/" +
				  " UNION" +
				 " SELECT receivable_office_cd" +
					   ", receivable_term_id" +
					   ", receivable_sales_no" +
					   ", 'インポート' as receivable_sales_resheet_no" +
					   ", receivable_receipt_order" +
				   " FROM hire_purchase_import_details" +
				  " WHERE company_cd = /*companyCd*/" +
				") accounts_receivable_sales " +
			"ON " +
				"accounts_receivable_sales.receivable_office_cd = sal.office_cd " +
				"AND accounts_receivable_sales.receivable_term_id = sal.sal_term_id " +
				"AND accounts_receivable_sales.receivable_sales_no = sal.sales_no " +

			//使用割引券
			"LEFT JOIN " +
			" (SELECT " +
			"    company_cd " +
			"  , office_cd " +
			"  , term_id " +
			"  , sales_no " +
			"  , SUM(discount_ticket_all) AS discount_ticket_goods " +
			"  FROM " +
			"    p_discount_ticket " +
			"  WHERE " +
			"    discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +
			"  GROUP BY " +
			"    company_cd " +
			"  , office_cd " +
			"  , term_id " +
			"  , sales_no " +
			" ) DtGoods " +
			" ON " +
			"   sal.company_cd  = DtGoods.company_cd " +
			" AND " +
			"   sal.office_cd   = DtGoods.office_cd " +
			" AND " +
			"   sal.sal_term_id = DtGoods.term_id " +
			" AND " +
			"   sal.sales_no    = DtGoods.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND CASE WHEN skt.none_details_flag " +
					"THEN " +
						//明細無しの時は売上明細側の1行を利用する
						"NOT course_flag.course_flag " +
					"ELSE " +
						//明細有りの時は結合できなかった行を外す
						"CASE WHEN NOT course_flag.course_flag " +
							"THEN " +
								"sad.company_cd IS NOT NULL " +
							"ELSE " +
								"sctd.company_cd IS NOT NULL " +
						"END " +
				"END " +
				"AND CASE WHEN skt.none_details_subscription_flag " +
				"THEN " +
					//明細無しの時は売上明細側の1行を利用する
					"NOT monthly_flag.monthly_flag " +
				"ELSE " +
					//明細有りの時は結合できなかった行を外す
					"CASE WHEN NOT monthly_flag.monthly_flag " +
						"THEN " +
							"sad.company_cd IS NOT NULL " +
						"ELSE " +
							"smmft.company_cd IS NOT NULL " +
					"END " +
			"END " +
			"ORDER BY " +
                "sal.sal_open_date, sal.sal_sales_date, sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sales_details_no, sctd.sales_round_no, ss.sales_staff_no, accounts_receivable_sales.receivable_receipt_order " +
			" ) " +
			" SELECT " +
			"   sat.company_cd " +
			"   , sat.office_cd " +
			"   , sat.sal_term_id " +
			"   , sat.sales_no " +
			"   , sat.of_name " +
			"   , sat.sal_sales_date " +
			"   , sat.sal_open_date " +
			"   , sat.sal_kaiin_no " +
			"   , sat.kya_name " +
			"   , sat.sal_company_sales_flag " +
			"   , sat.sal_ha_user_name " +
			"   , sat.sal_nominate_flg " +
			"   , sat.sal_goods_discount_subtotal " +
			"   , sat.sal_subtotal " +
			"   , sat.sal_discount_all " +
			"   , sat.sal_use_point " +
			"   , sat.sal_sale_proceeds " +
			"   , sat.sal_consumption_tax " +
			"   , sat.sal_sale_proceeds_cash " +
			"   , sat.sal_sale_proceeds_credit " +
			"   , sat.sal_sale_proceeds_ticket " +
			"   , sat.sal_sale_proceeds_receivable " +
			"   , sat.sal_use_charge " +
			"   , sat.reg_user_name " +
			"   , sat.sal_sale_proceeds_taxfree " +
			"   , sat.sal_group_sales_no " +
			"   , sat.sales_details_no " +
			"   , sat.sad_goods_name " +
			"   , sat.sales_round_no_ctd_name " +
			"   , sat.sal_settlement_fee " +
			"   , sat.sal_postage " +
			"   , sat.sad_amount " +
			"   , sat.sad_goods_price " +
			"   , sat.sad_discount_all " +
			"   , sat.sad_goods_total " +
			"   , sat.sad_course_used " +
			"   , sat.sad_monthly_used " +
			"   , sat.gds_sales_kbn " +
			"   , sat.sad_ha_user_name " +
			"   , sat.sad_working_mins " +
			"   , sat.sad_nominate_flg " +
			"   , sat.sal_deposit " +
			"   , sat.sal_tax_rate " +
			"   , sat.sad_tckt_kbn " +
			"   , sat.sad_discount " +
			"   , sat.sad_proceeds " +
			"   , sat.sad_use_prem " +
			"   , sat.sad_ded_prem " +
			"   , sat.sal_group_no " +
			"   , sat.sal_kumikyaku_payer_kaiin_no " +
			"   , sat.sal_combine_add_count " +
			"   , sat.sal_combine_renew_count " +
			"   , sat.rsv_sales_combine_cnt " +
			"   , sat.sal_returned_office_cd " +
			"   , sat.sal_returned_term_id " +
			"   , sat.sal_returned_resheet_no " +
			"   , sat.cancel_sales_course_tickets_no " +
			"   , sat.cancel_sales_charge_tickets_no " +
			"   , sat.accounts_receivable_resheet_no " +
			"   , sat.receivable_receipt_order " +
			"   , sat.none_details_flag " +
			"   , sat.none_details_subscription_flag " + 
			"   , sadt.consumption_tax_rate " +
			"   , sadt.consumption_tax " +
			"   , sadt.vat_relief_flag " +
			"   , sat.gds_public_goods_cd " +
			"   , sat.kya_public_kaiin_no " +
			"   , sat.fv_open_date " +
			" FROM " +
			"   sales_data_temp sat  " +
			"   LEFT JOIN sales_details_tax sadt  " +
			"     ON sat.company_cd = sadt.company_cd  " +
			"     AND sat.office_cd = sadt.office_cd  " +
			"     AND sat.sal_term_id = sadt.term_id  " +
			"     AND sat.sales_no = sadt.sales_no  " +
			"     AND sat.sales_details_no = sadt.sales_details_no "
	)
	@Arguments({"companyCd", "tenpoGroupNo", "startDate", "daysCount", "dispCntFrom", "dispCnt", "showAccountReceivable", "officeCd", "termId", "salesNo"})
	public List<SalesReportTotalUpDto> selectSalesReportTotalUpData2(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, long daysCount,
			Integer dispCntFrom, Integer dispCnt, String showAccountReceivable, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 会計詳細件数取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param daysCount
	 * @return
	 */
	@Sql("SELECT COUNT(1) FROM ( " + SALES_KEY_TEMP + " ) s ")
	@Arguments({"companyCd", "tenpoGroupNo", "startDate", "daysCount", "showAccountReceivable", "officeCd", "termId", "salesNo"})
	public int selectCountSalesReportTotalUpData(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, long daysCount,
			String showAccountReceivable, Integer officeCd, String termId, Integer salesNo);

	/**
	 * ユーザ職種名 取得
	 * @param 会社コード
	 * @param ユーザID
	 * @return 職種名
	 */
	@Sql(
		"SELECT COALESCE(ur.user_role_name, '－') " +
		"FROM hansoku_user hu " +
		"LEFT JOIN user_role ur ON ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd " +
		"WHERE " +
			"hu.company_cd=/*companyCd*/ " +
			"AND hu.ha_user_id=/*haUserId*/ "
	)
	@Arguments( { "companyCd", "haUserId" })
	public String selectUserRoleName( Integer companyCd, String haUserId );


	/**
	 * 指定された期間の集計データを担当者ごとに取得する
	 * @param 会社コード
	 * @param 担当者ID
	 * @param 期間の開始日
	 * @param 期間日数(1～)
	 * @return 担当別別集計データ
	 */
	@Sql(
		"SELECT " +
			"sal.company_cd, " +
			"sal.office_cd, " +
			"sal.sal_term_id, " +
			"sal.sales_no " +
			",sal.sal_sales_date " +	// 日時
			",sal.sales_details_no " +	// 売上詳細No
			",sal.sal_kaiin_no " +		// 会員番号
			",sal.kya_name " +			// 顧客名
			",sal.sal_company_sales_flag " +	// 社販フラグ
			",sal.of_name " +			// 店舗名
			",sal.sad_sales_kbn  AS gds_sales_kbn " +	// 売上区分
			",sal.ha_user_name AS sal_ha_user_name " +	// 担当者名
			",sal.nominate_flg AS sad_nominate_flg " +	// 指名フラグ
			",sal.gds_goods_name AS sad_goods_name" +	// 商品名
			",sal.sales_round_no_ctd_name AS sales_round_no_ctd_name" +	// //回目 + ". " + 販売時施術名称
			",sal.sad_amount " +						// 数量
			",sal.sale_proceeds AS sad_goods_price " +	// 売上合計
			",sal.sad_course_used " +					// チケット利用
			",sal.sad_monthly_used " +	// チケット利用
			",sal.discount AS sad_discount_all " +		// 割引
			",sal.working_mins AS sad_working_mins " +	// 商品ごと施術時間
			",sal.sal_group_sales_no " +				// 組客のレシート番号
			// 前受け機能対応にて追加（項目追加）
			",sal.sal_use_charge " + // 利用チャージ
			",sal.sal_tax_rate " + // 売上時消費税率
			",sal.sad_tckt_kbn " + // 販売時チケット（回数券）区分
			",sal.sad_discount " + // 総割引額
			",sal.sad_proceeds " + // 売上金額
			",sal.sad_use_prem " + // 利用プレミア
			",sal.sad_ded_prem " + // プレミア控除売上金額
			",sal.sale_proceeds_charge " +	// 売上金額[利用チャージ]

			",sal.sal_group_no " +					//組番号
			",sal.sal_kumikyaku_payer_kaiin_no " + 	//組客支払者会員番号
			",sal.sal_combine_add_count " +//合算回数
			",sal.sal_combine_renew_count " +//クレジット合算回数
			",sal.rsv_sales_combine_cnt " +//合算会計回数

			",sal.sal_returned_office_cd " +					//返品元オフィスコード
			",sal.sal_returned_term_id " +					//返品元端末ID
			",sal.sal_returned_resheet_no " +					//返品元レシート番号

			",sal.cancel_sales_course_tickets_no " +					//解約販売済コースチケット番号
			",sal.cancel_sales_charge_tickets_no " +					//解約販売済チャージチケット番号

		"FROM " +
		"( " +
			// 日付,曜日コード,曜日文字
			"SELECT " +
				"to_char(to_date(/*startDate*/, 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count),'yyyy/MM/dd') AS open_date, " +
				"to_char(EXTRACT(DOW FROM to_date(/*startDate*/, 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ,'0') AS week_cd, " +
				"(ARRAY['日','月','火','水','木','金','土']) " +
					"[EXTRACT(DOW FROM to_date(/*startDate*/, 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count)) + 1 ] AS week_text " +
			"FROM " +
				"days " +
			"WHERE " +
				"days_count < /*daysCount*/ " +		// 日数を指定(1～)
		") AS day " +
		"INNER JOIN " +
		"( " +

			"SELECT " +
				"salkey.company_cd, salkey.office_cd, salkey.sal_term_id, salkey.sales_no, " +
				"salkey.sal_sales_date,salkey.sal_open_date " +
				",gdsdata.sales_details_no " +
				",kyadata.sal_kaiin_no " +
				",kyadata.kokyaku_cd " +
				",kyadata.kya_name " +
				",commdata.sal_company_sales_flag " +
				",commdata.of_name " +
				",gdsdata.sad_sales_kbn " +		// 売上区分
				",gdsdata.ha_user_name " +
				",gdsdata.nominate_flg " +
				",gdsdata.gds_goods_name " +
				",gdsdata.sales_round_no_ctd_name " +	//回目 + ". " + 販売時施術名称
				",gdsdata.sad_amount " +
				",gdsdata.sale_proceeds " +		// 売上
				",gdsdata.sad_course_used " +	// チケット利用
				",gdsdata.sad_monthly_used " +	// チケット利用
				",gdsdata.discount " +			// 割引
				",gdsdata.working_mins " +
				",salkey.sal_group_sales_no " +	// 組客のレシート番号
				// 前受け機能対応にて追加（項目追加）
				",commdata.sal_use_charge " + // 利用チャージ
				",gdsdata.sal_tax_rate " + // 売上時消費税率
				",gdsdata.sad_tckt_kbn " + // 販売時チケット（回数券）区分
				",gdsdata.sad_discount " + // 総割引額
				",gdsdata.sad_proceeds " + // 売上金額
				",gdsdata.sad_use_prem " + // 利用プレミア
				",gdsdata.sad_ded_prem " + // プレミア控除売上金額
				",gdsdata.sales_course_tickets_no " +	//販売チケット番号（コースチケット利用）
				",gdsdata.sales_round_no " +			//回目（コースチケット利用）
				",gdsdata.sale_proceeds_charge " +		// 売上金額[利用チャージ]

    			",gdsdata.sal_group_no " +					//組番号
    			",gdsdata.sal_kumikyaku_payer_kaiin_no " + 	//組客支払者会員番号
    			",gdsdata.sal_combine_add_count " +//合算回数
    			",gdsdata.sal_combine_renew_count " +//クレジット合算回数
    			",gdsdata.rsv_sales_combine_cnt " +//合算会計回数

				",gdsdata.sal_returned_office_cd " +					//返品元オフィスコード
				",gdsdata.sal_returned_term_id " +					//返品元端末ID
				//返品元レシート番号
				",case when gdsdata.sal_returned_resheet_no is not null and gdsdata.sal_returned_resheet_no != 0 then " +

					//組客なら支払い者のレシート番号。（チケット解約のとき支払い者の情報は消えてるが組客の場合があるので対象）
					"case when gdsdata.sal_kumikyaku_payer_kaiin_no is not null or cancel_course_tickets.sales_course_tickets_no is not null or cancel_charge_tickets.sales_charge_tickets_no is not null then " +

                        "(select min(sales_no) from sales t2 " +
                        "inner join " +
                        "(select distinct company_cd, office_cd, sal_term_id, sal_group_no from sales " +
                        "where " +
                        "company_cd = gdsdata.company_cd " +
                        "and office_cd = gdsdata.sal_returned_office_cd " +
                        "and sal_term_id = gdsdata.sal_returned_term_id " +
                        "and sales_no = gdsdata.sal_returned_resheet_no) as t1 " +
                        "on (t2.company_cd = t1.company_cd and t2.office_cd = t1.office_cd and t2.sal_term_id = t1.sal_term_id and t2.sal_group_no = t1.sal_group_no)) " +

                    "else gdsdata.sal_returned_resheet_no end " +

                "else gdsdata.sal_returned_resheet_no end as sal_returned_resheet_no " +

				",cancel_course_tickets.sales_course_tickets_no as cancel_sales_course_tickets_no " +					//解約販売済コースチケット番号
				",cancel_charge_tickets.sales_charge_tickets_no as cancel_sales_charge_tickets_no " +					//解約販売済チャージチケット番号

			"FROM " +
			"( " +
				// 社販以外(sales_staffデータが存在する)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, sal.sal_open_date " +
					", CASE WHEN sal.sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
							"THEN (SELECT MIN(s2.sales_no) " +
									"FROM sales s2 " +
									"WHERE sal.company_cd = s2.company_cd " +
									"AND sal.office_cd = s2.office_cd " +
									"AND sal.sal_term_id = s2.sal_term_id " +
									"AND sal.sal_group_no = s2.sal_group_no ) " +
							"ELSE null " +
						"END AS sal_group_sales_no " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
						"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +

				"UNION " +
				// 社販
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_sales_date, sal.sal_open_date " +
					", CASE WHEN sal.sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
							"THEN (SELECT MIN(s2.sales_no) " +
									"FROM sales s2 " +
									"WHERE sal.company_cd = s2.company_cd " +
									"AND sal.office_cd = s2.office_cd " +
									"AND sal.sal_term_id = s2.sal_term_id " +
									"AND sal.sal_group_no = s2.sal_group_no ) " +
							"ELSE null " +
						"END AS sal_group_sales_no " +
				"FROM " +
					"sales sal " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
			") salkey " +
			"INNER JOIN " +
			"( " +
				// 顧客情報(社販では顧客は存在しない)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"sal.sal_kaiin_no, " +
					"kya.kokyaku_cd, " +
					"kya.kya_name " +
				"FROM " +
					"sales sal " +
				"LEFT JOIN " +
					"kokyaku kya " +
				"ON " +
						"kya.company_cd = sal.company_cd " +
					"AND kya.kya_kaiin_no = sal.sal_kaiin_no " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
			") kyadata " +
			"ON " +
					"kyadata.company_cd = salkey.company_cd " +
				"AND kyadata.office_cd = salkey.office_cd " +
				"AND kyadata.sal_term_id = salkey.sal_term_id " +
				"AND kyadata.sales_no = salkey.sales_no " +

			"INNER JOIN " +
			"( " +
				// 共通データ(店舗名,社販)
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"sal.sal_company_sales_flag, " +
					"oop.of_name " +
					// 前受け機能対応にて追加（項目追加）
					",sal.sal_use_charge " + // 利用チャージ
				"FROM " +
					"sales sal " +
				"INNER JOIN office_of_period oop " +
					"ON oop.office_cd = sal.office_cd " +
					"AND oop.op_start_date <= sal.sal_sales_date " + 	// 売上日時 が 期間化開始日時 より後
					"AND oop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
			") commdata " +
			"ON " +
					"commdata.company_cd = salkey.company_cd " +
				"AND commdata.office_cd = salkey.office_cd " +
				"AND commdata.sal_term_id = salkey.sal_term_id " +
				"AND commdata.sales_no = salkey.sales_no " +

			"INNER JOIN " +
			"( " +
				// 一般(コースチケット利用、社販 以外)
				"SELECT " +
					"sal.company_cd, " +
					"sal.office_cd, " +
					"sal.sal_term_id, " +
					"sal.sales_no " +
					",sd.sales_details_no " +
					",sd.sad_sales_kbn " +		// 売上区分

        			",sal.sal_group_no " +					//組番号
        			",sal.sal_kumikyaku_payer_kaiin_no " + 	//組客支払者会員番号
        			",sal.sal_combine_add_count " +//合算回数
        			",sal.sal_combine_renew_count " +//クレジット合算回数
        			",rsv.sales_combine_cnt as rsv_sales_combine_cnt " +//合算会計回数

    				",sal.sal_returned_office_cd " +					//返品元オフィスコード
    				",sal.sal_returned_term_id " +					//返品元端末ID
    				",sal.sal_returned_resheet_no " +					//返品元レシート番号

					",huop.ha_user_name " +
					",COALESCE(rss.nominate_flg, false) AS nominate_flg " +
					",gop.gds_goods_name " +
					",null AS sales_round_no_ctd_name	" +	//回目 + ". " + 販売時施術名称
					",sd.sad_amount " +
					",ss.sale_proceeds " +		// 売上
					",0 AS sad_course_used " +	// チケット利用
					",0 AS sad_monthly_used " +	// チケット利用
					",ss.discount " + 			// 割引額
					",COALESCE(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60 * COALESCE(abs(sd.sad_amount), 0 ), 0) AS working_mins " +
					// 前受け機能対応にて追加（項目追加）
					",sal.sal_consumption_tax_rate AS sal_tax_rate " + // 売上時消費税率
					",sd.sad_ticket_kbn            AS sad_tckt_kbn " + // 販売時チケット（回数券）区分
					",sd.sad_discount_all          AS sad_discount " + // 総割引額
					",sd.sad_sale_proceeds         AS sad_proceeds " + // 売上金額
					",sd.sad_use_premium           AS sad_use_prem " + // 利用プレミア
					",sd.sad_deduct_premium        AS sad_ded_prem " + // 利用プレミア控除
					",0 AS sales_course_tickets_no " +	//販売チケット番号（コースチケット利用）
					",0 AS sales_round_no " +			//回目（コースチケット利用）
					",ss.sale_proceeds_charge, " + 		// 売上金額[利用チャージ]
					"0 as smmfp_no, " + 
				    "0 as smmft_no, " +
					"0 as smmfg_no,	 " +
					"'0' as regist_kbn " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +

				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
					"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
				 	"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.sales_details_no = sd.sales_details_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " +

				"INNER JOIN " +
					"goods_of_period gop " +
				"ON " +
					"gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = ss.goods_id " +
					"AND gop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND gop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"INNER JOIN " +
					"hansoku_user_of_period huop " +
				"ON " +
					"huop.company_cd = sal.company_cd " +
					"AND huop.ha_user_id = ss.ha_user_id " +
					"AND huop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND huop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"LEFT JOIN " +
					"reservation rsv " +
				"ON " +
					"rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no  " +			// 会計したレシート番号

				"LEFT JOIN " +
					"reservation_staff rss " +
				"ON " +
					"rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.ha_user_id = /*haUserId*/ " +				// 施術担当者ID
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/  " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
					"AND sal.sal_company_sales_flag = false " +

				"UNION " +

				// 社販
				"SELECT " +
					"sal.company_cd, " +
					"sal.office_cd, " +
					"sal.sal_term_id, " +
					"sal.sales_no " +
					",sd.sales_details_no " +
					",sd.sad_sales_kbn " +			// 売上区分

        			",sal.sal_group_no " +					//組番号
        			",sal.sal_kumikyaku_payer_kaiin_no " + 	//組客支払者会員番号
        			",sal.sal_combine_add_count " +//合算回数
        			",sal.sal_combine_renew_count " +//クレジット合算回数
        			",0 as rsv_sales_combine_cnt " +//合算会計回数

    				",sal.sal_returned_office_cd " +					//返品元オフィスコード
    				",sal.sal_returned_term_id " +					//返品元端末ID
    				",sal.sal_returned_resheet_no " +					//返品元レシート番号

					",sal.sal_ha_user_name " +
					",false AS nominate_flg " +
					",sd.sad_goods_name " +
					",null AS sales_round_no_ctd_name " +	//回目 + ". " + 販売時施術名称
					",sd.sad_amount " +
					",sd.sad_sale_proceeds AS sale_proceeds " +	// 売上
					",0 AS sad_course_used " +					// チケット利用
					",0 AS sad_monthly_used " +		// チケット利用
					",sd.sad_discount_all AS discount " +	// 総割引額
					",COALESCE(EXTRACT(EPOCH FROM CAST(sd.sad_working_mins AS timestamp with time zone)) / 60 * COALESCE(abs(sd.sad_amount), 0 ), 0) AS working_mins " +
					// 前受け機能対応にて追加（項目追加）
					",sal.sal_consumption_tax_rate AS sal_tax_rate " + // 売上時消費税率
					",sd.sad_ticket_kbn            AS sad_tckt_kbn " + // 販売時チケット（回数券）区分
					",sd.sad_discount_all          AS sad_discount " + // 総割引額
					",sd.sad_sale_proceeds         AS sad_proceeds " + // 売上金額
					",sd.sad_use_premium           AS sad_use_prem " + // 利用プレミア
					",sd.sad_deduct_premium        AS sad_ded_prem " + // 利用プレミア控除
					",0 AS sales_course_tickets_no " +	//販売チケット番号（コースチケット利用）
					",0 AS sales_round_no " +			//回目（コースチケット利用）
					",0 AS sale_proceeds_charge, " + 	// 売上金額[利用チャージ]
					"0 as smmfp_no, " + 
				    "0 as smmft_no, " +
					"0 as smmfg_no,	 " +
					"'0' as regist_kbn " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_details sd " +
				"ON " +
					"sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
					"AND sal.sal_company_sales_flag = true " +
					"AND sal.sal_ha_user_id = /*haUserId*/ " +

				"UNION " +

				// コースチケット利用
				"SELECT " +
					"sal.company_cd, " +
					"sal.office_cd, " +
					"sal.sal_term_id, " +
					"sal.sales_no " +
					",-1 AS sales_details_no " +
					",'1' AS sad_sales_kbn " +		// 売上区分

        			",sal.sal_group_no " +					//組番号
        			",sal.sal_kumikyaku_payer_kaiin_no " + 	//組客支払者会員番号
        			",sal.sal_combine_add_count " +//合算回数
        			",sal.sal_combine_renew_count " +//クレジット合算回数
        			",rsv.sales_combine_cnt as rsv_sales_combine_cnt " +//合算会計回数

    				",sal.sal_returned_office_cd " +					//返品元オフィスコード
    				",sal.sal_returned_term_id " +					//返品元端末ID
    				",sal.sal_returned_resheet_no " +					//返品元レシート番号

					",huop.ha_user_name " +
					",COALESCE(rss.nominate_flg, false) AS nominate_flg " +
					",sct.goods_name AS gds_goods_name	" +		// 商品名
					",sctd.sales_round_no || '. ' || sctd.ctd_name AS sales_round_no_ctd_name " +	//回目 + ". " + 販売時施術名称
					",1 AS sad_amount " +	// 数量
					",0 AS sale_proceeds " +	// 売上
					",ss.sale_proceeds AS sad_course_used " +	// チケット利用
					",0 as sad_monthly_used " +
					",0 AS discount " +		// 割引額
					",COALESCE(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60, 0) AS working_mins " +
					// 前受け機能対応にて追加（項目追加）
					",sal.sal_consumption_tax_rate AS sal_tax_rate " + // 売上時消費税率
					",'0'                          AS sad_tckt_kbn " + // 販売時チケット（回数券）区分
					",0                            AS sad_discount " + // 総割引額
					",0                            AS sad_proceeds " + // 売上金額
					",0                            AS sad_use_prem " + // 利用プレミア
					",0                            AS sad_ded_prem " + // 利用プレミア控除
					",sctd.sales_course_tickets_no " +	//販売チケット番号（コースチケット利用）
					",sctd.sales_round_no " +			//回目（コースチケット利用）
					",0 AS sale_proceeds_charge, " + 	// 売上金額[利用チャージ]
					"0 as smmfp_no, " + 
				    "0 as smmft_no, " +
					"0 as smmfg_no,	 " +
					"'0' as regist_kbn " +
				"FROM " +
					"sales sal " +

				"INNER JOIN " +
					"sales_course_tickets_details sctd " +
				"ON " +
					"sctd.company_cd = /*companyCd*/ " +
					"AND sctd.company_cd = sal.company_cd " +
					"AND sctd.used_office_cd = sal.office_cd " +
					"AND sctd.used_term_id = sal.sal_term_id " +
					"AND sctd.used_sales_no = sal.sales_no " +
					"AND sctd.used_kbn = '" + HmConst.USE_KBN_COURSE_USED + "' " +

				"INNER JOIN " +
					"sales_course_tickets sct " +
				"ON " +
						"sct.company_cd = sctd.company_cd " +
					"AND sct.office_cd = sctd.office_cd " +
					"AND sct.term_id = sctd.term_id " +
					"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

				"INNER JOIN " +
					"sales_staff ss " +
				"ON " +
						"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND ss.sales_round_no = sctd.sales_round_no " +
					"AND ss.sales_details_no IS NULL " +	// チケット利用以外
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.use_kbn = '" + HmConst.USE_KBN_COURSE_USED + "' " +

				"INNER JOIN " +
					"hansoku_user_of_period huop " +
				"ON " +
						"huop.company_cd = sal.company_cd " +
					"AND huop.ha_user_id = ss.ha_user_id " +
					"AND huop.op_start_date <= sal.sal_sales_date " +	// 売上日時 が 期間化開始日時 より後
					"AND huop.op_end_date > sal.sal_sales_date " +		// 売上日時 が 期間化終了日時 より前

				"LEFT JOIN " +
					"reservation rsv " +
				"ON " +
						"rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +		// 会計したオフィスコード
					"AND rsv.sal_term_id = sal.sal_term_id " +		// 会計した端末ID
					"AND rsv.sales_no = sal.sales_no " +			// 会計したレシート番号

				"LEFT JOIN " +
					"reservation_staff rss " +
				"ON " +
						"rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +		// 会計したオフィスコード
					"AND rss.term_id = rsv.term_id " +			// 会計した端末ID
					"AND rss.reservation_cd = rsv.reservation_cd " +	// 会計したレシート番号
					"AND rss.ha_user_id = /*haUserId*/ " +				// 施術担当者ID

				"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND sal.sal_head_count <> 0 " +
					// 前受け機能対応にて追加（SQL適正化）
					"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
					"AND sal.sal_company_sales_flag = false " +
					
				"UNION " +

				"SELECT " +
					"sal.company_cd," +
					"sal.office_cd, " +
					"sal.sal_term_id," +
					"sal.sales_no ," +
					"-1 as sales_details_no ," +
					"'1' as sad_sales_kbn ," +
					"sal.sal_group_no ," +
					"sal.sal_kumikyaku_payer_kaiin_no ," +
					"sal.sal_combine_add_count ," +
					"sal.sal_combine_renew_count ," +
					"rsv.sales_combine_cnt as rsv_sales_combine_cnt ," +
					"sal.sal_returned_office_cd ," +
					"sal.sal_returned_term_id ," +
					"sal.sal_returned_resheet_no ," +
					"huop.ha_user_name ," +
					"coalesce(rss.nominate_flg, false) as nominate_flg ," +
					"smmfg.goods_name as gds_goods_name , " +
					"smmft.round_no || '. ' || smmft.smmfg_name as sales_round_no_ctd_name ," +
					"1 as sad_amount ," +
					"0 as sale_proceeds ," +
					"0 as sad_course_used , " +
					"ss.sale_proceeds as sad_monthly_used , " +
					"0 as discount ," +
					"coalesce(extract(EPOCH from cast(ss.working_mins as timestamp with time zone)) / 60, 0) as working_mins ," +
					"sal.sal_consumption_tax_rate as sal_tax_rate ," +
					"'0' as sad_tckt_kbn ," +
					"NULL as sad_discount ," +
					"0 as sad_proceeds ," +
					"0 as sad_use_prem ," +
					"0 as sad_ded_prem ," +
					"0 as sales_course_tickets_no , " +
					"smmft.round_no , " +
					"0 as sale_proceeds_charge, " +
					"smmft.smmfp_no as smmfp_no, " + 
				    "smmft.smmft_no as smmft_no, " +
					"smmft.smmfg_no as smmfg_no,	 " +
					"smmft.regist_kbn as regist_kbn " +
				"from " +
					"sales sal " +
				"inner join sales_monthly_membership_fee_tickets smmft on " +
					"smmft.company_cd = /*companyCd*/ " +
					"and smmft.company_cd = sal.company_cd " +
					"and smmft.used_office_cd = sal.office_cd " +
					"and smmft.used_term_id = sal.sal_term_id " +
					"and smmft.used_sales_no = sal.sales_no " +
					"and smmft.used_kbn = '" + HmConst.USE_KBN_COURSE_USED + "' " +
				"inner join sales_monthly_membership_fee_payment smmfp on " +
					"smmfp.company_cd = smmft.company_cd " +
					"AND smmfp.office_cd = smmft.office_cd " +
					"AND smmfp.term_id = smmft.term_id " +
					"AND smmfp.smmfg_no = smmft.smmfg_no " +
					"AND smmfp.smmfp_no = smmft.smmfp_no " +
					"AND smmfp.regist_kbn = smmft.regist_kbn " +
				"inner join sales_monthly_membership_fee_goods smmfg  on " +
					"smmfp.company_cd = smmfg.company_cd " +
					"AND smmfp.office_cd = smmfg.office_cd " +
					"AND smmfp.term_id = smmfg.term_id " +
					"AND smmfp.smmfg_no = smmfg.smmfg_no " +
				"inner join sales_staff ss on " +
					"ss.company_cd = sal.company_cd " +
					"AND ss.smmft_office_cd = sal.office_cd " +
					"AND ss.smmft_term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.smmfp_no = smmft.smmfp_no " +
					"AND ss.smmft_no = smmft.smmft_no " +
					"AND ss.smmfg_no = smmft.smmfg_no " +
					"AND ss.smmft_regist_kbn = smmft.regist_kbn " +
					"AND ss.sales_details_no is null " +
					"AND ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND ss.use_kbn = '" + HmConst.USE_KBN_COURSE_USED + "' " +
				"inner join hansoku_user_of_period huop on " +
					"huop.company_cd = sal.company_cd " +
					"AND huop.ha_user_id = ss.ha_user_id " +
					"AND huop.op_start_date <= sal.sal_sales_date " +
					"AND huop.op_end_date > sal.sal_sales_date " +
				"left join reservation rsv on " +
					"rsv.company_cd = sal.company_cd " +
					"AND rsv.sal_office_cd = sal.office_cd " +
					"AND rsv.sal_term_id = sal.sal_term_id " +
					"AND rsv.sales_no = sal.sales_no " +
				"left join reservation_staff rss on " +
					"rss.company_cd = rsv.company_cd " +
					"AND rss.office_cd = rsv.office_cd " +
					"AND rss.term_id = rsv.term_id " +
					"AND rss.reservation_cd = rsv.reservation_cd " +
					"AND rss.ha_user_id = /*haUserId*/ " +
				"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			"AND sal.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
			"AND sal.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
			"AND sal.sal_company_sales_flag = false " +

			") gdsdata " +
			"ON " +
					"gdsdata.company_cd = salkey.company_cd " +
				"AND gdsdata.office_cd = salkey.office_cd " +
				"AND gdsdata.sal_term_id = salkey.sal_term_id " +
				"AND gdsdata.sales_no = salkey.sales_no " +

			//コースチケット解約
			"LEFT JOIN " +
				"sales_course_tickets cancel_course_tickets " +
			"ON " +
				"cancel_course_tickets.company_cd = salkey.company_cd " +
				"AND cancel_course_tickets.cancel_office_cd = salkey.office_cd " +
				"AND cancel_course_tickets.cancel_term_id = salkey.sal_term_id " +
				"AND cancel_course_tickets.cancel_sales_no = salkey.sales_no " +

			//チャージチケット解約
			"LEFT JOIN " +
				"sales_charge_tickets cancel_charge_tickets " +
			"ON " +
				"cancel_charge_tickets.company_cd = salkey.company_cd " +
				"AND cancel_charge_tickets.cancel_office_cd = salkey.office_cd " +
				"AND cancel_charge_tickets.cancel_term_id = salkey.sal_term_id " +
				"AND cancel_charge_tickets.cancel_sales_no = salkey.sales_no " +

		") sal " +
			"ON to_char(sal.sal_open_date,'yyyy/MM/dd') = day.open_date " +
		"ORDER BY sal.sal_sales_date, sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sales_details_no, sal.sales_course_tickets_no, sal.sales_round_no "
	)
	@Arguments( { "companyCd", "officeCd", "haUserId", "startDate", "daysCount" })
	public List<SalesReportTotalUpDto> selectSalesReportTotalUpTantouData( Integer companyCd, Integer officeCd, String haUserId, Timestamp startDate, long daysCount );

	/*
	 * テンポラリテーブル関連
	 */

	//売上テンポラリ(sales_temp)
	/**
	 * 売上テンポラリ作成
	 */
	@Sql(
		"CREATE TEMPORARY TABLE sales_staff_temp AS " +
		"SELECT ss.* " +
		"FROM sales_staff ss " +
		"INNER JOIN sales s " +
		"ON ss.company_cd = s.company_cd " +
		"AND ss.office_cd = s.office_cd " +
		"AND ss.term_id = s.sal_term_id " +
		"AND ss.sales_no = s.sales_no " +
		"AND s.company_cd = /*companyCd*/ " +
		"AND s.sal_open_date >= to_date(/*startDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') " +
		"AND s.sal_open_date <= to_date(/*startDate*/,'" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) "
	)
	@Arguments({"companyCd", "startDate", "daysCount"})
	public void createSalesStaffTemp(Integer companyCd, Timestamp startDate, long daysCount);
	/**
	 * 売上テンポラリ主キー作成
	 */
	@Sql(
		"ALTER TABLE sales_staff_temp " +
		"ADD CONSTRAINT pk_sales_staff_temp " +
		"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn) "
	)
	public void createSalesStaffTempPkey();

	/**
	 * 売上テンポラリ削除
	 */
	@Sql("DROP TABLE sales_staff_temp ")
	public void deleteSalesStaffTemp();

	//売上キーテンポラリ(sales_key_temp)
	/**
	 * 売上キーテンポラリ作成
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param daysCount
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"CREATE TEMPORARY TABLE sales_key_temp AS " +
			"SELECT " +
				"s2.company_cd, " +
				"s2.office_cd, " +
				"s2.sal_term_id, " +
				"s2.sales_no, " +
				"s2.sal_group_sales_no, " +
				"NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_details sad " +
					"WHERE " +
						"sad.company_cd = /*companyCd*/ " +
						"AND sad.company_cd = s2.company_cd " +
						"AND sad.office_cd = s2.office_cd " +
						"AND sad.sad_term_id = s2.sal_term_id " +
						"AND sad.sales_no = s2.sales_no " +
				") " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_course_tickets_details sctd " +
					"WHERE " +
						"sctd.company_cd = /*companyCd*/ " +
						"AND sctd.company_cd = s2.company_cd " +
						"AND sctd.used_office_cd = s2.office_cd " +
						"AND sctd.used_term_id = s2.sal_term_id " +
						"AND sctd.used_sales_no = s2.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				") AS none_details_flag " +
			"FROM ( " +
				"SELECT " +
					"s1.company_cd, " +
					"s1.office_cd, " +
					"s1.sal_term_id, " +
					"s1.sales_no, " +
					"s1.sal_sales_date, " +
					"s1.sal_open_date, " +
					//親会計が売上明細も利用コースチケットも無い場合があるため、ここで取得（WHEREで絞ると親会計のsales_noが取得できなくなる）
					"CASE WHEN s1.sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
						"THEN MIN(s1.sales_no) OVER(PARTITION BY s1.company_cd, s1.office_cd, s1.sal_term_id, s1.sal_group_no) " +
						"ELSE null " +
					"END AS sal_group_sales_no " +
				"FROM " +
					"sales s1 " +
				"WHERE " +
					"s1.company_cd = /*companyCd*/ " +
					"AND s1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//					"AND s1.sal_head_count <> 0 " +
					"AND s1.sal_open_date >= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND s1.sal_open_date <= to_date(/*startDate*/, '" + HmConst.FORMAT_YYYYMMDD + "') + (cast('1 days' AS INTERVAL) * /*daysCount*/) - (cast('1 days' AS INTERVAL) * 1) " +
					"/*IF salesNo != null*/" +
					"AND s1.sales_no IN ( " +
						" SELECT sx.sales_no" +
						  " FROM sales sx" +
						 " INNER JOIN tenpo_group_mapping m1" +
						    " ON sx.company_cd = m1.company_cd" +
						   " AND sx.office_cd = m1.office_cd" +
						 " WHERE sx.company_cd = s1.company_cd" +
						   " AND sx.sales_no = /*salesNo*/" +
						   " AND m1.tenpo_group_no = /*tenpoGroupNo*/" +
						 " UNION" +
						" SELECT sz.sales_no" +
						  " FROM sales sy" +
						 " INNER join sales sz" +
						    " ON sz.company_cd = sy.company_cd" +
						   " AND sz.office_cd = sy.office_cd" +
						   " AND sz.sal_term_id = sy.sal_term_id" +
						   " AND sz.sal_group_no = sy.sal_group_no" +
						 " INNER JOIN tenpo_group_mapping m2" +
						    " ON sz.company_cd = m2.company_cd" +
						   " AND sz.office_cd = m2.office_cd" +
						 " WHERE sy.company_cd = s1.company_cd" +
						   " AND sy.sales_no = /*salesNo*/" +
						   " AND m2.tenpo_group_no = /*tenpoGroupNo*/" +
					") " +
					"/*END*/" +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm " +
						"WHERE " +
							"tgm.company_cd = /*companyCd*/ " +
							"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
							"AND tgm.office_cd = s1.office_cd ) " +
					"/*IF showAccountReceivable == 2*/" +
					"AND NOT EXISTS ( " +
						"SELECT 1 " +
						"FROM hire_purchase_details hpd " +
						"WHERE hpd.company_cd = s1.company_cd " +
						"AND hpd.receivable_office_cd = s1.office_cd " +
						"AND hpd.receivable_term_id = s1.sal_term_id " +
						"AND hpd.receivable_sales_no = s1.sales_no ) " +
					"AND NOT EXISTS( " +
						"SELECT 1 " +
						"FROM hire_purchase_import_details hpid " +
						"WHERE hpid.company_cd = s1.company_cd " +
						"AND hpid.receivable_office_cd = s1.office_cd " +
						"AND hpid.receivable_term_id = s1.sal_term_id " +
						"AND hpid.receivable_sales_no = s1.sales_no ) " +
					"/*END*/" +
			") s2 " +
			"ORDER BY s2.sal_open_date, s2.sal_sales_date, s2.company_cd, s2.office_cd, s2.sal_term_id, s2.sales_no  " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({"companyCd", "tenpoGroupNo", "startDate", "daysCount", "dispCntFrom", "dispCnt", "showAccountReceivable", "salesNo"})
	public void createSalesKeyTemp(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, long daysCount, Integer dispCntFrom, Integer dispCnt, String showAccountReceivable, Integer salesNo);

	/**
	 * 売上キーテンポラリ作成（レシート番号指定で単一会計取得用）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 */
	@Sql(	"CREATE TEMPORARY TABLE sales_key_temp AS " +
			"SELECT " +
				"s1.company_cd, " +
				"s1.office_cd, " +
				"s1.sal_term_id, " +
				"s1.sales_no, " +
				"CASE WHEN sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
					"THEN ( " +
						"SELECT " +
							"s2.sales_no " +
						"FROM " +
							"sales s2 " +
						"WHERE " +
							"s2.company_cd = /*companyCd*/ " +
							"AND s1.company_cd = s2.company_cd " +
							"AND s1.office_cd = s2.office_cd " +
							"AND s1.sal_term_id = s2.sal_term_id " +
							"AND s1.sal_group_no = s2.sal_group_no " +
							"AND s1.sal_kumikyaku_payer_kaiin_no = s2.sal_kaiin_no " +
					") " +
					"ELSE null " +
				"END AS sal_group_sales_no, " +
				"NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_details sad " +
					"WHERE " +
						"sad.company_cd = /*companyCd*/ " +
						"AND sad.company_cd = s1.company_cd " +
						"AND sad.office_cd = s1.office_cd " +
						"AND sad.sad_term_id = s1.sal_term_id " +
						"AND sad.sales_no = s1.sales_no " +
				") " +
				"AND NOT EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"sales_course_tickets_details sctd " +
					"WHERE " +
						"sctd.company_cd = /*companyCd*/ " +
						"AND sctd.company_cd = s1.company_cd " +
						"AND sctd.used_office_cd = s1.office_cd " +
						"AND sctd.used_term_id = s1.sal_term_id " +
						"AND sctd.used_sales_no = s1.sales_no " +
						"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				") AS none_details_flag " +
			"FROM " +
				"sales s1 " +
			"WHERE " +
				"s1.company_cd = /*companyCd*/ " +
				"AND s1.office_cd = /*officeCd*/ " +
				"AND s1.sal_term_id = /*termId*/ " +
				"AND s1.sales_no = /*salesNo*/ ")
	@Arguments({"companyCd", "officeCd", "termId", "salesNo"})
	public void createSalesKeyTempBySalesNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 指定された期間の集計データを店舗グループごとに取得する
	 * Modified and appended by Amit on 20-01-2023
	 * ↑のチューニング版
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startDate
	 * @param daysCount
	 * @return
	 */
	@Sql( " select count(distinct(office_cd, sal_term_id, sales_no)) from (" +
			"WITH sales_key_temp AS ( \r\n" +
			SALES_KEY_TEMP +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ \r\n" +
			") " +
			" , sales_data_temp AS ( " +
			"SELECT " +
				"DISTINCT ON ( " +
					"sal.sal_open_date, sal.sal_sales_date, sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"sales_details_no, sctd.sales_round_no, ss.sales_staff_no, sctd.sale_proceeds, course_flag.course_flag, sctd.sales_course_tickets_no, sctd.sales_round_no, accounts_receivable_sales.receivable_receipt_order ) " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"oop.of_name, " +		//店舗名
				"sal.sal_sales_date, " +//売上日時
				"sal.sal_open_date, " +	//売上営業日
				"sal.sal_kaiin_no, " +	//会員番号
				"COALESCE(kya.kya_name, sal.sal_kya_name) AS kya_name, " +//顧客名
				"fvod.fv_open_date, " + //初回来店日
				"sal.sal_company_sales_flag, " +//社販フラグ
				"sal.sal_ha_user_name, " +		//担当者名
				"sal.sal_nominate_flg, " +		//指名フラグ
				"gds.gds_public_goods_cd, " +		//公開商品コード
				"COALESCE(kya.kya_public_kaiin_no, '') as kya_public_kaiin_no, " +		//公開会員番号
				"COALESCE(sal.sal_goods_discount_subtotal,0) AS sal_goods_discount_subtotal, " +//商品合計
				"COALESCE(sal.sal_subtotal,0) AS sal_subtotal, " +								//小計
				"COALESCE(sal.sal_discount_all,0) AS sal_discount_all, " +						//総割引額
				"COALESCE(sal.sal_use_point,0) AS sal_use_point, " +							//利用ポイント
				"COALESCE(sal.sal_sale_proceeds,0) AS sal_sale_proceeds, " +					//売上
				"COALESCE(sal.sal_consumption_tax,0) AS sal_consumption_tax, " +				//消費税
				"COALESCE(sal.sal_sale_proceeds_cash,0) AS sal_sale_proceeds_cash, " +			//売上[現金]
				"COALESCE(sal.sal_sale_proceeds_credit,0) AS sal_sale_proceeds_credit, " +		//売上[クレジット]
				"COALESCE(sal.sal_sale_proceeds_ticket,0) AS sal_sale_proceeds_ticket, " +		//売上[金券]＋利用チャージ
				"COALESCE(sal.sal_sale_proceeds_receivable,0) AS sal_sale_proceeds_receivable, " +//売上[売掛]
				"sal.sal_use_charge, " +						//利用チャージ
				"huop_sal.ha_user_name AS reg_user_name, " +	//レジ担当
				"huop_sal.ha_user_id AS reg_user_id, " + 		//レジ担当ID
				"sal.sal_sale_proceeds_taxfree, " +				//売上金額[非課税商品券売上]
				"skt.sal_group_sales_no, " +					//組客のレシート番号
				"CASE WHEN NOT course_flag.course_flag " +		//売上明細番号
					"THEN sad.sales_details_no " +
					"ELSE sctd.sales_course_tickets_no " +
				"END AS sales_details_no, " +
				"CASE WHEN NOT course_flag.course_flag " +		//商品名
					"THEN sad.sad_goods_name " +
					"ELSE sct.goods_name " +
				"END AS sad_goods_name, " +
				"sctd.sales_round_no || '. ' || COALESCE(sctd.ctd_name, '') AS sales_round_no_ctd_name, " +	//回目 + ". " + 販売時施術名称
				"COALESCE(sal.sal_settlement_fee, 0) as sal_settlement_fee, " +	//手数料
				"COALESCE(sal.sal_postage, 0) as sal_postage," +				//送料
				"CASE WHEN NOT course_flag.course_flag " +//数量
					"THEN COALESCE(sad.sad_amount, 0) " +
					"ELSE 1 " +
				"END AS sad_amount, " +
				"CASE WHEN NOT course_flag.course_flag " +//商品金額
					"THEN COALESCE(sad.sad_goods_price, 0) " +
					"ELSE 0 " +
				"END AS sad_goods_price, " +
				"CASE WHEN NOT course_flag.course_flag " +//商品割引額
					"THEN COALESCE(sad.sad_discount + sad.sad_special_discount_goods + COALESCE(DtGoods.discount_ticket_goods, 0), 0) " +
					"ELSE 0 " +
				"END AS sad_discount_all, " +
				"CASE WHEN NOT course_flag.course_flag " +//商品売上
					"THEN COALESCE(sad.sad_goods_price * sad.sad_amount, 0) " +
					"ELSE 0 " +
				"END AS sad_goods_total, " +
				"CASE WHEN NOT course_flag.course_flag " +//商品ごとコース利用額
					"THEN 0 " +
					"ELSE COALESCE(sctd.sale_proceeds, 0) " +
				"END AS sad_course_used, " +
				"CASE WHEN NOT course_flag.course_flag " +//商品売上区分
					"THEN COALESCE(sad.sad_sales_kbn, '1') " +
					"ELSE '1' " +
				"END AS gds_sales_kbn, " +
				"COALESCE(huop_ss.ha_user_name, '－') AS sad_ha_user_name, " +					//商品ごと施術担当者名
				// "COALESCE(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60 * COALESCE(abs(sad.sad_amount), 0 ), 0) AS sad_working_mins, " +	//商品ごと施術時間
				"CASE WHEN NOT course_flag.course_flag THEN COALESCE(EXTRACT(EPOCH from cast(ss.working_mins as timestamp with time zone)) / 60 * COALESCE(abs(sad.sad_amount), 0 ), 0) " +
				"ELSE COALESCE(EXTRACT(EPOCH from CAST(ss.working_mins as timestamp with time zone)) / 60, 0) " +
				"END as sad_working_mins, " +
				"COALESCE(rss.nominate_flg, false) AS sad_nominate_flg, " +						//商品ごと指名フラグ
				"CASE WHEN NOT course_flag.course_flag AND sad.sad_ticket_kbn <> '0' " +//前受け金
					"THEN sad.sad_sale_proceeds " +
					"ELSE 0 " +
				"END AS sal_deposit, " +
				"sal.sal_consumption_tax_rate AS sal_tax_rate, " +//売上時消費税率
				"CASE WHEN NOT course_flag.course_flag " +//販売時チケット（回数券）区分
					"THEN sad.sad_ticket_kbn " +
					"ELSE '0' " +
				"END AS sad_tckt_kbn, " +
				"CASE WHEN NOT course_flag.course_flag " +//総割引額
					"THEN sad.sad_discount_all " +
					"ELSE 0 " +
				"END AS sad_discount, " +
				"CASE WHEN NOT course_flag.course_flag " +//売上金額
					"THEN sad.sad_sale_proceeds " +
					"ELSE 0 " +
				"END AS sad_proceeds, " +
				"CASE WHEN NOT course_flag.course_flag " +//利用プレミア
					"THEN sad.sad_use_premium " +
					"ELSE 0 " +
				"END AS sad_use_prem, " +
				"CASE WHEN NOT course_flag.course_flag " +//プレミア控除売上金額
					"THEN sad.sad_deduct_premium " +
					"ELSE 0 " +
				"END AS sad_ded_prem, " +

				"sal.sal_group_no, " +					//組番号
				"sal.sal_kumikyaku_payer_kaiin_no, " + 	//組客支払者会員番号
				"sal.sal_combine_add_count, " +//合算回数
				"sal.sal_combine_renew_count, " +//クレジット合算回数
				"rsv.sales_combine_cnt as rsv_sales_combine_cnt, " +//合算会計回数

				"sal.sal_returned_office_cd, " +					//返品元オフィスコード
				"sal.sal_returned_term_id, " +					//返品元端末ID
				//返品元レシート番号
				"case when sal.sal_returned_resheet_no is not null and sal.sal_returned_resheet_no != 0 then " +

					//組客なら支払い者のレシート番号。（チケット解約のとき支払い者の情報は消えてるが組客の場合があるので対象）
					"case when sal.sal_kumikyaku_payer_kaiin_no is not null or cancel_course_tickets.sales_course_tickets_no is not null or cancel_charge_tickets.sales_charge_tickets_no is not null then " +

                        "(select min(sales_no) from sales t2 " +
                        "inner join " +
                        "(select distinct company_cd, office_cd, sal_term_id, sal_group_no from sales " +
                        "where " +
                        "company_cd = sal.company_cd " +
                        "and office_cd = sal.sal_returned_office_cd " +
                        "and sal_term_id = sal.sal_returned_term_id " +
                        "and sales_no = sal.sal_returned_resheet_no) as t1 " +
                        "on (t2.company_cd = t1.company_cd and t2.office_cd = t1.office_cd and t2.sal_term_id = t1.sal_term_id and t2.sal_group_no = t1.sal_group_no)) " +

                    "else sal.sal_returned_resheet_no end " +

                "else sal.sal_returned_resheet_no end as sal_returned_resheet_no, " +

				"cancel_course_tickets.sales_course_tickets_no as cancel_sales_course_tickets_no, " +					//解約販売済コースチケット番号
				"cancel_charge_tickets.sales_charge_tickets_no as cancel_sales_charge_tickets_no, " +					//解約販売済チャージチケット番号
				"accounts_receivable_sales.receivable_sales_resheet_no as accounts_receivable_resheet_no, " +				//売掛金入金レシート番号
				"accounts_receivable_sales.receivable_receipt_order, " +												//売掛金支払レシート順序
				"skt.none_details_flag " +

			"FROM " +
				"sales sal " +
			"INNER JOIN " +
				"sales_key_temp skt " +
			"ON " +
				"skt.company_cd = sal.company_cd " +
				"AND skt.office_cd = sal.office_cd " +
				"AND skt.sal_term_id = sal.sal_term_id " +
				"AND skt.sales_no = sal.sales_no " +
			"CROSS JOIN ( " +
				"SELECT true AS course_flag " +
				"UNION " +
				"SELECT false AS course_flag " +
			") course_flag " +
			"LEFT JOIN " +
				"hansoku_user_of_period huop_sal " +
			"ON " +
				"huop_sal.company_cd = /*companyCd*/ " +
				"AND sal.company_cd = huop_sal.company_cd " +
				"AND sal.reg_user = huop_sal.ha_user_id " +
				"AND sal.reg_date >= op_start_date " +
				"AND sal.reg_date < op_end_date " +
			//売上明細
			"LEFT JOIN " +
				"sales_details sad " +
			"ON " +
				"sad.company_cd = /*companyCd*/ " +
				"AND sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND NOT course_flag.course_flag " +
			// 商品
			"LEFT JOIN " +
			    "goods gds " +
			"ON " +
			    "gds.company_cd = /*companyCd*/ " +
			    "AND gds.gds_goods_id = sad.sad_goods_id " +
			//利用コースチケット
			"LEFT JOIN " +
				"sales_course_tickets_details sctd " +
			"ON " +
				"sctd.company_cd = /*companyCd*/ " +
				"AND sctd.company_cd = sal.company_cd " +
				"AND sctd.used_office_cd = sal.office_cd " +
				"AND sctd.used_term_id = sal.sal_term_id " +
				"AND sctd.used_sales_no = sal.sales_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"AND course_flag.course_flag " +
			"LEFT JOIN " +
				"sales_course_tickets sct " +
			"ON " +
				"sct.company_cd = /*companyCd*/ " +
				"AND sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
			//スタッフ売上（売上明細、利用コースチケット共通）
			"LEFT JOIN " +
				"sales_staff ss " +
			"ON " +
				"ss.company_cd = /*companyCd*/ " +
				"AND ss.company_cd = sal.company_cd " +
				"AND ss.office_cd = sal.office_cd " +
				"AND ss.term_id = sal.sal_term_id " +
				"AND ss.sales_no = sal.sales_no " +
				"AND " +
					"CASE " +//sales_details_noが入っているときは売上明細と結合し、入っていないときは販売済コースチケット明細と結合する
						"WHEN ss.sales_details_no IS NOT NULL THEN " +
							"ss.sales_details_no = sad.sales_details_no " +
						"ELSE " +
							"ss.sales_course_tickets_no = sctd.sales_course_tickets_no " +
							"AND ss.sales_round_no = sctd.sales_round_no " +
					"END " +
			"LEFT JOIN " +
				"hansoku_user_of_period huop_ss " +
			"ON " +
				"huop_ss.company_cd = /*companyCd*/ " +
				"AND huop_ss.company_cd = ss.company_cd " +
				"AND huop_ss.ha_user_id = ss.ha_user_id " +
				"AND huop_ss.op_start_date <= sal.sal_sales_date " +//売上日時 が 期間化開始日時 より後
				"AND huop_ss.op_end_date > sal.sal_sales_date " +	//売上日時 が 期間化終了日時 より前
			//予約（売上明細、利用コースチケット共通）
			"LEFT JOIN " +
				"reservation rsv " +
			"ON " +
				"rsv.company_cd = /*companyCd*/ " +
				"AND rsv.company_cd = sal.company_cd " +
				"AND rsv.sal_office_cd = sal.office_cd " +
				"AND rsv.sal_term_id = sal.sal_term_id " +
				"AND rsv.sales_no = sal.sales_no " +
			"LEFT JOIN " +
				"reservation_staff rss " +
			"ON " +
				"rss.company_cd = /*companyCd*/ " +
				"AND rss.company_cd = rsv.company_cd " +
				"AND rss.office_cd = rsv.office_cd " +
				"AND rss.term_id = rsv.term_id " +
				"AND rss.reservation_cd = rsv.reservation_cd " +
				"AND rss.ha_user_id = ss.ha_user_id " +
			"LEFT JOIN " +
				"kokyaku kya " +
			"ON " +
				"kya.company_cd = /*companyCd*/ " +
				"AND kya.company_cd = sal.company_cd " +
				"AND kya.kya_kaiin_no = sal.sal_kaiin_no " +
			"LEFT JOIN " +
				"office_of_period oop " +
			"ON " +
				"oop.company_cd = /*companyCd*/ " +
				"AND oop.office_cd = sal.office_cd " +
				"AND oop.op_start_date <= sal.sal_sales_date " +//売上日時 が 期間化開始日時 より後
				"AND oop.op_end_date > sal.sal_sales_date " +	//売上日時 が 期間化終了日時 より前
			"LEFT JOIN " +
				"first_visit_open_date fvod " +
			"ON " +
				"fvod.company_cd = /*companyCd*/ " +
				"AND fvod.office_cd = sal.office_cd " +
				"AND fvod.kaiin_no = sal.sal_kaiin_no " +

			//コースチケット解約
			"LEFT JOIN " +
				"sales_course_tickets cancel_course_tickets " +
			"ON " +
				"cancel_course_tickets.company_cd = sal.company_cd " +
				"AND cancel_course_tickets.cancel_office_cd = sal.office_cd " +
				"AND cancel_course_tickets.cancel_term_id = sal.sal_term_id " +
				"AND cancel_course_tickets.cancel_sales_no = sal.sales_no " +

			//チャージチケット解約
			"LEFT JOIN " +
				"sales_charge_tickets cancel_charge_tickets " +
			"ON " +
				"cancel_charge_tickets.company_cd = sal.company_cd " +
				"AND cancel_charge_tickets.cancel_office_cd = sal.office_cd " +
				"AND cancel_charge_tickets.cancel_term_id = sal.sal_term_id " +
				"AND cancel_charge_tickets.cancel_sales_no = sal.sales_no " +

			//売掛金入金
			"LEFT JOIN " +
				"( SELECT DISTINCT" +
					    " receivable_office_cd" +
					   ", receivable_term_id" +
					   ", receivable_sales_no" +
					   ", office_cd || '-' || term_id || '-' || sales_no as receivable_sales_resheet_no" +
					   ", receivable_receipt_order" +
				   " FROM hire_purchase_details" +
				  " WHERE company_cd = /*companyCd*/" +
				  " UNION" +
				 " SELECT receivable_office_cd" +
					   ", receivable_term_id" +
					   ", receivable_sales_no" +
					   ", 'インポート' as receivable_sales_resheet_no" +
					   ", receivable_receipt_order" +
				   " FROM hire_purchase_import_details" +
				  " WHERE company_cd = /*companyCd*/" +
				") accounts_receivable_sales " +
			"ON " +
				"accounts_receivable_sales.receivable_office_cd = sal.office_cd " +
				"AND accounts_receivable_sales.receivable_term_id = sal.sal_term_id " +
				"AND accounts_receivable_sales.receivable_sales_no = sal.sales_no " +

			//使用割引券
			"LEFT JOIN " +
			" (SELECT " +
			"    company_cd " +
			"  , office_cd " +
			"  , term_id " +
			"  , sales_no " +
			"  , SUM(discount_ticket_all) AS discount_ticket_goods " +
			"  FROM " +
			"    p_discount_ticket " +
			"  WHERE " +
			"    discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +
			"  GROUP BY " +
			"    company_cd " +
			"  , office_cd " +
			"  , term_id " +
			"  , sales_no " +
			" ) DtGoods " +
			" ON " +
			"   sal.company_cd  = DtGoods.company_cd " +
			" AND " +
			"   sal.office_cd   = DtGoods.office_cd " +
			" AND " +
			"   sal.sal_term_id = DtGoods.term_id " +
			" AND " +
			"   sal.sales_no    = DtGoods.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND CASE WHEN skt.none_details_flag " +
					"THEN " +
						//明細無しの時は売上明細側の1行を利用する
						"NOT course_flag.course_flag " +
					"ELSE " +
						//明細有りの時は結合できなかった行を外す
						"CASE WHEN NOT course_flag.course_flag " +
							"THEN " +
								"sad.company_cd IS NOT NULL " +
							"ELSE " +
								"sctd.company_cd IS NOT NULL " +
						"END " +
				"END " +
			"ORDER BY " +
				"sal.sales_no, sal.sal_open_date, sal.sal_sales_date, sal.company_cd, sal.office_cd, sal.sal_term_id, sales_details_no, sctd.sales_round_no, ss.sales_staff_no, accounts_receivable_sales.receivable_receipt_order " +
			" ) " +
			" SELECT " +
			"   sat.company_cd " +
			"   , sat.office_cd " +
			"   , sat.sal_term_id " +
			"   , sat.sales_no " +
			"   , sat.of_name " +
			"   , sat.sal_sales_date " +
			"   , sat.sal_open_date " +
			"   , sat.sal_kaiin_no " +
			"   , sat.kya_name " +
			"   , sat.sal_company_sales_flag " +
			"   , sat.sal_ha_user_name " +
			"   , sat.sal_nominate_flg " +
			"   , sat.sal_goods_discount_subtotal " +
			"   , sat.sal_subtotal " +
			"   , sat.sal_discount_all " +
			"   , sat.sal_use_point " +
			"   , sat.sal_sale_proceeds " +
			"   , sat.sal_consumption_tax " +
			"   , sat.sal_sale_proceeds_cash " +
			"   , sat.sal_sale_proceeds_credit " +
			"   , sat.sal_sale_proceeds_ticket " +
			"   , sat.sal_sale_proceeds_receivable " +
			"   , sat.sal_use_charge " +
			"   , sat.reg_user_name " +
			"   , sat.sal_sale_proceeds_taxfree " +
			"   , sat.sal_group_sales_no " +
			"   , sat.sales_details_no " +
			"   , sat.sad_goods_name " +
			"   , sat.sales_round_no_ctd_name " +
			"   , sat.sal_settlement_fee " +
			"   , sat.sal_postage " +
			"   , sat.sad_amount " +
			"   , sat.sad_goods_price " +
			"   , sat.sad_discount_all " +
			"   , sat.sad_goods_total " +
			"   , sat.sad_course_used " +
			"   , sat.gds_sales_kbn " +
			"   , sat.sad_ha_user_name " +
			"   , sat.sad_working_mins " +
			"   , sat.sad_nominate_flg " +
			"   , sat.sal_deposit " +
			"   , sat.sal_tax_rate " +
			"   , sat.sad_tckt_kbn " +
			"   , sat.sad_discount " +
			"   , sat.sad_proceeds " +
			"   , sat.sad_use_prem " +
			"   , sat.sad_ded_prem " +
			"   , sat.sal_group_no " +
			"   , sat.sal_kumikyaku_payer_kaiin_no " +
			"   , sat.sal_combine_add_count " +
			"   , sat.sal_combine_renew_count " +
			"   , sat.rsv_sales_combine_cnt " +
			"   , sat.sal_returned_office_cd " +
			"   , sat.sal_returned_term_id " +
			"   , sat.sal_returned_resheet_no " +
			"   , sat.cancel_sales_course_tickets_no " +
			"   , sat.cancel_sales_charge_tickets_no " +
			"   , sat.accounts_receivable_resheet_no " +
			"   , sat.receivable_receipt_order " +
			"   , sat.none_details_flag " +
			"   , sadt.consumption_tax_rate " +
			"   , sadt.consumption_tax " +
			"   , sadt.vat_relief_flag " +
			"   , sat.gds_public_goods_cd " +
			"   , sat.kya_public_kaiin_no " +
			"   , sat.fv_open_date " +
			" FROM " +
			"   sales_data_temp sat  " +
			"   LEFT JOIN sales_details_tax sadt  " +
			"     ON sat.company_cd = sadt.company_cd  " +
			"     AND sat.office_cd = sadt.office_cd  " +
			"     AND sat.sal_term_id = sadt.term_id  " +
			"     AND sat.sales_no = sadt.sales_no  " +
			"     AND sat.sales_details_no = sadt.sales_details_no ) as main "
	)
	@Arguments({"companyCd", "tenpoGroupNo", "startDate", "daysCount", "dispCntFrom", "dispCnt", "showAccountReceivable", "officeCd", "termId", "salesNo"})
	public Integer selectSalesReportTotalUpDataCount(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, long daysCount,
			Integer dispCntFrom, Integer dispCnt, String showAccountReceivable, Integer officeCd, String termId, Integer salesNo);
}

