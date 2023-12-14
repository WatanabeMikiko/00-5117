/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;

/**
 * 店舗比較表DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=TenpoJissekiDto.class)
public interface TenpoJissekiDao {

	/**
	 * 店舗別売上実績取得
	 * @param 会社コード、店舗グループNO、売上計上日、範囲指定フラグ、売上計上範囲開始日、売上計上範囲終了日
	 * @return
	 */
	@Sql(
		"SELECT tenpo.ranking_no, " +
			"tenpo.office_cd AS thOfficeCd, " +
			"tenpo.tenpo_group_no AS thTenpoGroupNo, " +
			"tenpo.tenpo_group_name AS thTenpoGroupName, " +
			"tenpo.of_s_name AS ofShortName, " +
			"tenpo.tenpo_group_kbn AS thTenpoGroupKbn, " +
			"COALESCE(total_sale_proceeds, 0) AS thSalTotal, " +
			"COALESCE(gijutsu_sales, 0) AS gijutsuUriage, " +
			"COALESCE(tenpan_sales, 0) AS tenpanUriage, " +
			"COALESCE(nominate_sales, 0) AS shimeiGijutsuUriage, " +
			"COALESCE(free_price, 0) AS freeGijutsuUriage, " +
			"COALESCE(ticket_sales, 0) AS ticketUriage, " +
			"COALESCE(company_sales, 0) AS syahanUriage, " +
			"COALESCE(store_sales, 0) AS tenpanSyahannukiUriage, " +
			"COALESCE(nominate_price, 0) AS shimeiryoukinUriage, " +
			"COALESCE(entry_price, 0) AS nyukaikinUriage, " +
			"COALESCE(cancellation_fee, 0) AS cancellation_fee, " +
			"COALESCE(t_head.head_count, 0) AS thHeadCount, " +
			"COALESCE(gijutsu_head.head_count, 0) AS gijutsuKyakusu, " +
			"COALESCE(tenpan_head.head_count, 0) AS tenpanKyakusu, " +
			"COALESCE(nomi_head.head_count, 0) AS shimeiGijutsuKyakusu, " +
			"COALESCE(free_head.head_count, 0) AS freeGijutsuKyakusu, " +
			"COALESCE(tic_head.head_count, 0) AS ticketKyakusu, " +
			"COALESCE(store_head.head_count, 0) AS tenpanSyahannukiKyakusu, " +
			"COALESCE(comp_head.head_count, 0) AS syahanKonyusyasu, " +
			"COALESCE(sal_settlement_fee, 0) AS sal_settlement_fee, " +
			"COALESCE(sal_postage, 0) AS sal_postage " +
			", COALESCE(sal_sale_proceeds_cash, 0) AS salesCash " +
			", COALESCE(sal_sale_proceeds_credit, 0) AS salesCredit " +
			", COALESCE(sal_sale_proceeds_ticket, 0) AS salesTicket " +
			", COALESCE(cash_user, 0) as salesCashKyakusu " +
			", COALESCE(credit_user, 0) as salesCreditKyakusu " +
			", COALESCE(ticket_user, 0) as salesTicketKyakusu " +
		"FROM " +
			"tenpo_temp tenpo " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
				"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS gijutsu_sales  " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '0' " +
					"AND sad.sal_company_sales_flag = false " +
					"AND sad.sad_sales_kbn = '1' " +		// 売上区分＝技術
				"GROUP BY sad.company_cd, sad.office_cd " +
			") gijutsu_sal " +		// 技術売上（チケット込み）
			"ON tenpo.company_cd = gijutsu_sal.company_cd " +
			"AND tenpo.office_cd = gijutsu_sal.office_cd " +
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
				"SELECT sdssr.company_cd AS company_cd, sdssr.office_cd AS office_cd, COALESCE(SUM(sdssr.sale_proceeds) ,0)- COALESCE(SUM(sdssr.sad_use_charge) ,0) AS nominate_sales " +
				"FROM sales_details_sales_staff_reservation_temp sdssr " +
				"WHERE sdssr.sal_returned_flg = '0' " +
					"AND sdssr.sal_company_sales_flag = false " +
					"AND sdssr.sad_sales_kbn = '1' " +
					"AND sdssr.sad_ticket_kbn = '0' " +
					"AND sdssr.gds_report_kbn = '0' " +
					"AND sdssr.nominate_flg = true " +
				"GROUP BY sdssr.company_cd, sdssr.office_cd " +
			") nomi_sal " +		// 指名技術売上
			"ON tenpo.company_cd = nomi_sal.company_cd " +
			"AND tenpo.office_cd = nomi_sal.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sdssr.company_cd AS company_cd, sdssr.office_cd AS office_cd,  " +
				"COALESCE(SUM(sdssr.sale_proceeds) ,0) - COALESCE(SUM(sdssr.sad_use_charge) ,0) AS free_price  " +
				"FROM sales_details_sales_staff_reservation_temp sdssr " +
				"WHERE sdssr.sal_returned_flg = '0' " +
					"AND sdssr.sal_company_sales_flag = false  " +
					"AND sdssr.sad_sales_kbn = '1'  " +
					"AND sdssr.sad_ticket_kbn = '0'  " +
					"AND sdssr.gds_report_kbn = '0'  " +
					"AND sdssr.nominate_flg = FALSE  " +
				"GROUP BY sdssr.company_cd, sdssr.office_cd " +
			") free_sal " +		// フリー技術売上
			"ON tenpo.company_cd = free_sal.company_cd " +
			"AND tenpo.office_cd = free_sal.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
				"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS ticket_sales  " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '0' " +
					"AND sad.sal_company_sales_flag = false  " +
					"AND sad.sad_sales_kbn = '1' " +
					"AND sad.sad_ticket_kbn <> '0' " +
				"GROUP BY sad.company_cd, sad.office_cd " +
			") tic_sal " +		// チケット売上
			"ON tenpo.company_cd = tic_sal.company_cd " +
			"AND tenpo.office_cd = tic_sal.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
				"COALESCE (SUM (sad.sad_sale_proceeds) ,0) AS company_sales  " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '0'  " +
					"AND sad.sal_company_sales_flag = true  " +
				"GROUP BY sad.company_cd, sad.office_cd " +
			") comp_sal " +		// 社販売上
			"ON tenpo.company_cd = comp_sal.company_cd " +
			"AND tenpo.office_cd = comp_sal.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
					"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS store_sales  " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '0' " +
					"AND sad.sal_company_sales_flag = false " +
					"AND sad.sad_sales_kbn = '2' " +
					"AND sad.sad_ticket_kbn = '0' " +
				"GROUP BY sad.company_cd, sad.office_cd " +
			") store_sal " +	// 店販売上（社販抜き）
			"ON tenpo.company_cd = store_sal.company_cd " +
			"AND tenpo.office_cd = store_sal.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
					"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS nominate_price " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +		// 帳票区分：1(指名料)
				"GROUP BY sad.company_cd, sad.office_cd " +
			") nomi_pri " +		// 指名料金売上
			"ON tenpo.company_cd = nomi_pri.company_cd " +
			"AND tenpo.office_cd = nomi_pri.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
					"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS entry_price " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +		// 帳票区分：2(入会金)
				"GROUP BY sad.company_cd, sad.office_cd " +
			") ent_pri " +		// 入会金売上
			"ON tenpo.company_cd = ent_pri.company_cd " +
			"AND tenpo.office_cd = ent_pri.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sad.company_cd AS company_cd, sad.office_cd AS office_cd,  " +
					"COALESCE(SUM(sad.sad_sale_proceeds), 0) AS cancellation_fee " +
				"FROM sales_details_temp sad " +
				"WHERE " +
					"sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +		// 帳票区分：3(解約料)
				"GROUP BY sad.company_cd, sad.office_cd " +
			") cancel_pri " +		// 解約料
			"ON tenpo.company_cd = cancel_pri.company_cd " +
			"AND tenpo.office_cd = cancel_pri.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					// 売上客数(社販含む)
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sad_sale_proceeds != 0 " + 		// 売上が0以外
					"GROUP BY sad.company_cd, sad.office_cd, sad.sad_term_id , sad.sales_no, sad.sal_head_count " +
//コースチケット利用客数は含まない
//					"UNION " +	// 売上客数とコースチケット利用客数が重複しないこと
//					// コースチケット利用客数
//					"SELECT sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_head_count " +
//					"FROM sales_temp sal " +
//					"WHERE sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
//					"AND EXISTS( " +
//						"SELECT * " +
//						"FROM sales_course_tickets_details sd " +
//						"WHERE sd.company_cd = sal.company_cd " +
//						"AND sd.used_office_cd = sal.office_cd " +		// 利用した店舗コード
//						"AND sd.used_term_id = sal.sal_term_id " + 		// 利用した端末ID
//						"AND sd.used_sales_no = sal.sales_no " +		// 利用したレシート番号
//						"AND sd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +		// 利用済み区分：1(利用済み)
//					") " +
//					"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") t_head " +		// 売上客数
			"ON tenpo.company_cd = t_head.company_cd " +
			"AND tenpo.office_cd = t_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
					"GROUP BY sad.company_cd, sad.office_cd, sad.sad_term_id , sad.sales_no, sad.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") gijutsu_head " +		// 技術客数（チケット込み）
			"ON tenpo.company_cd = gijutsu_head.company_cd " +
			"AND tenpo.office_cd = gijutsu_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " + 	// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"UNION ALL " + // 社販客数
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") tenpan_head " +		// 店販客数
			"ON tenpo.company_cd = tenpan_head.company_cd " +
			"AND tenpo.office_cd = tenpan_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sdrs.company_cd, sdrs.office_cd, sdrs.sad_term_id AS sal_term_id, sdrs.sales_no, sdrs.sal_head_count " +
					"FROM sales_details_reservation_staff_temp sdrs " +
					"WHERE sdrs.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sdrs.sal_company_sales_flag = false " +			// 社販フラグ：false(社販以外)
					"AND sdrs.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sdrs.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// チケット（回数券）区分：0(チケット以外)
					"AND sdrs.nominate_flg = true " +					// 指名フラグ:true(指名)
					"GROUP BY sdrs.company_cd, sdrs.office_cd, sdrs.sad_term_id , sdrs.sales_no, sdrs.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") nomi_head " +		// 指名技術客数
			"ON tenpo.company_cd = nomi_head.company_cd " +
			"AND tenpo.office_cd = nomi_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sdssr.company_cd, sdssr.office_cd, sdssr.sad_term_id AS sal_term_id, sdssr.sales_no, sdssr.sal_head_count " +
					"FROM sales_details_sales_staff_reservation_temp sdssr " +
					"WHERE sdssr.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sdssr.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sdssr.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sdssr.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// チケット（回数券）区分：0(チケット以外)
					"AND sdssr.sale_proceeds <> 0 " +
					"AND sdssr.nominate_flg = false " +
					"GROUP BY sdssr.company_cd, sdssr.office_cd, sdssr.sad_term_id , sdssr.sales_no, sdssr.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") free_head " +		// フリー技術客数
			"ON tenpo.company_cd = free_head.company_cd " +
			"AND tenpo.office_cd = free_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"GROUP BY sad.company_cd, sad.office_cd, sad.sad_term_id , sad.sales_no, sad.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") tic_head " +		// チケット販売客数
			"ON tenpo.company_cd = tic_head.company_cd " +
			"AND tenpo.office_cd = tic_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = false " + 	// 社販フラグ：false(社販以外)
					"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"GROUP BY sad.company_cd, sad.office_cd, sad.sad_term_id , sad.sales_no, sad.sal_head_count " +
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") store_head " +		// 店販（社販抜き）客数
			"ON tenpo.company_cd = store_head.company_cd " +
			"AND tenpo.office_cd = store_head.office_cd " +
		"LEFT JOIN " +
			"( " +
				"SELECT sal.company_cd as company_cd, sal.office_cd as office_cd, COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				"FROM ( " +
					"SELECT sad.company_cd, sad.office_cd, sad.sad_term_id AS sal_term_id, sad.sales_no, sad.sal_head_count " +
					"FROM sales_details_temp sad " +
					"WHERE sad.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sad.sal_company_sales_flag = true " +	// 社販フラグ：true(社販)
				") sal " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") comp_head " +	// 社販購入者数
		"ON tenpo.company_cd = comp_head.company_cd " +
		"AND tenpo.office_cd = comp_head.office_cd " +
		"ORDER BY tenpo.ranking_no ASC "
	)
	public List<TenpoJissekiDto> selectTenpoJisseki();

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
	public int selectTenpoJissekiCnt(Integer companyCd,Integer tenpoGroupNo);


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
	@Sql("CREATE TEMPORARY TABLE sales_details_temp AS " +
			"SELECT sd.*, s.sal_returned_flg, s.sal_company_sales_flag, s.sal_head_count, gop.gds_report_kbn " +
			"FROM sales_details sd " +
			"INNER JOIN sales_temp s " +
			"ON sd.company_cd = s.company_cd " +
			"AND sd.office_cd = s.office_cd " +
			"AND sd.sad_term_id = s.sal_term_id " +
			"AND sd.sales_no = s.sales_no " +
			"INNER JOIN goods_of_period_temp gop " +
			"ON gop.company_cd = sd.company_cd " +
			"AND gop.gds_goods_id = sd.sad_goods_id " +
			"WHERE sd.company_cd = /*companyCd*/ ")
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


	//スタッフ予約テンポラリ reservation_staff_temp
	/**
	 * スタッフ予約テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE reservation_staff_temp AS " +
			"SELECT " +
				"r.sal_office_cd, r.sal_term_id, r.sales_no, " +
				"rs.* " +
			"FROM reservation r " +
			"INNER JOIN sales_temp s " +
			"ON r.company_cd = s.company_cd " +
			"AND r.sal_office_cd = s.office_cd " +
			"AND r.sal_term_id = s.sal_term_id " +
			"AND r.sales_no = s.sales_no " +
			"INNER JOIN reservation_staff rs " +
			"ON r.company_cd = rs.company_cd " +
			"AND r.office_cd = rs.office_cd " +
			"AND r.term_id = rs.term_id " +
			"AND r.reservation_cd = rs.reservation_cd ")
	public void createReservationStaffTemp();

	/**
	 * スタッフ予約テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE reservation_staff_temp " +
			"ADD CONSTRAINT reservation_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, reservation_cd, ha_user_id) ")
	public void createReservationStaffTempPkey();

	/**
	 * スタッフ予約テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_reservation_staff_temp_1 " +
			"ON reservation_staff_temp " +
			"USING btree " +
			"(company_cd, sal_office_cd, sal_term_id, sales_no, ha_user_id) ")
	public void createIdxReservationStaffTemp1();

	/**
	 * スタッフ予約テンポラリ削除
	 */
	@Sql("DROP TABLE reservation_staff_temp ")
	public void deleteReservationStaffTemp();


	//スタッフ売上テンポラリ sales_staff_temp
	/**
	 * スタッフ売上テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_staff_temp AS " +
			"SELECT ss.* " +
			"FROM sales_staff ss " +
			"INNER JOIN sales_temp s " +
			"ON ss.company_cd = s.company_cd " +
			"AND ss.office_cd = s.office_cd " +
			"AND ss.term_id = s.sal_term_id " +
			"AND ss.sales_no = s.sales_no " +
			"WHERE ss.company_cd = /*companyCd*/ ")
	@Arguments( { "companyCd" })
	public void createSalesStaffTemp(Integer companyCd);

	/**
	 * スタッフ売上テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_staff_temp " +
			"ADD CONSTRAINT sales_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn) ")
	public void createSalesStaffTempPkey();

	/**
	 * スタッフ売上テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_staff_temp_1 " +
			"ON sales_staff_temp " +
			"USING btree " +
			"(company_cd, office_cd, term_id, sales_no, ha_user_id) ")
	public void createIdxSalesStaffTemp1();

	/**
	 * スタッフ売上テンポラリ削除
	 */
	@Sql("DROP TABLE sales_staff_temp ")
	public void deleteSalesStaffTemp();


	//スタッフ売上予約テンポラリ sales_staff_reservation_temp
	/**
	 * スタッフ売上予約テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_staff_reservation_temp AS " +
			"SELECT DISTINCT ss.*, COALESCE(rs.nominate_flg, false) AS nominate_flg " +
			"FROM sales_staff_temp ss " +
			"LEFT JOIN reservation_staff_temp rs " +
			"ON rs.company_cd = ss.company_cd " +
			"AND rs.sal_office_cd = ss.office_cd " +
			"AND rs.sal_term_id = ss.term_id " +
			"AND rs.sales_no = ss.sales_no " +
			"AND rs.ha_user_id = ss.ha_user_id ")
	public void createSalesStaffReservationTemp();

	/**
	 * スタッフ売上予約テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_staff_reservation_temp " +
			"ADD CONSTRAINT sales_staff_reservation_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn, nominate_flg) ")
	public void createSalesStaffReservationTempPkey();

	/**
	 * スタッフ売上予約テンポラリインデックス作成
	 */
	@Sql("CREATE INDEX idx_sales_staff_reservation_temp_1 " +
			"ON sales_staff_reservation_temp " +
			"USING btree " +
			"(company_cd, office_cd, term_id, sales_no, sales_details_no) ")
	public void createIdxSalesStaffReservationTemp1();

	/**
	 * スタッフ売上予約テンポラリ削除
	 */
	@Sql("DROP TABLE sales_staff_reservation_temp ")
	public void deleteSalesStaffReservationTemp();


	//売上明細-スタッフ売上予約結合テンポラリ sales_details_sales_staff_reservation_temp
	/**
	 * 売上明細-スタッフ売上予約結合テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_details_sales_staff_reservation_temp AS " +
			"SELECT " +
				"sad.company_cd, sad.office_cd, sad.sad_term_id, sad.sales_no, sad.sales_details_no, " +
				"sad.sal_returned_flg, sad.sal_company_sales_flag, sad.sad_sales_kbn, sad.sad_ticket_kbn, sad.gds_report_kbn, sad.sad_use_charge, sad.sal_head_count, " +
				"ssr.sales_staff_no,ssr.regist_kbn,ssr.nominate_flg,ssr.sale_proceeds " +
			"FROM sales_details_temp sad " +
			"INNER JOIN sales_staff_reservation_temp ssr " +
			"ON ssr.company_cd = sad.company_cd " +
			"AND ssr.office_cd = sad.office_cd " +
			"AND ssr.term_id = sad.sad_term_id " +
			"AND ssr.sales_no = sad.sales_no " +
			"AND ssr.sales_details_no = sad.sales_details_no ")
	public void createSalesDetailsSalesStaffReservationTemp();

	/**
	 * 売上明細-スタッフ売上予約結合テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_details_sales_staff_reservation_temp " +
			"ADD CONSTRAINT sales_details_sales_staff_reservation_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no, sales_staff_no, regist_kbn, nominate_flg) ")
	public void createSalesDetailsSalesStaffReservationTempPkey();

	/**
	 * 売上明細-スタッフ売上予約結合テンポラリ削除
	 */
	@Sql("DROP TABLE sales_details_sales_staff_reservation_temp ")
	public void deleteSalesDetailsSalesStaffReservationTemp();


	//売上明細-スタッフ予約テンポラリ結合テンポラリ sales_details_reservation_staff_temp
	/**
	 * 売上明細-スタッフ予約結合テンポラリ作成
	 */
	@Sql("CREATE TEMPORARY TABLE sales_details_reservation_staff_temp AS " +
			"SELECT " +
				"sad.company_cd, sad.office_cd, sad.sad_term_id, sad.sales_no, sad.sales_details_no, " +
				"sad.sal_returned_flg, sad.sal_company_sales_flag, sad.sad_sales_kbn, sad.sad_ticket_kbn, sad.gds_report_kbn, sad.sad_use_charge, sad.sal_head_count, " +
				"rs.office_cd AS rs_office_cd, rs.term_id AS rs_trem_id, rs.reservation_cd, rs.ha_user_id, rs.nominate_flg " +
			"FROM sales_details_temp sad " +
			"INNER JOIN reservation_staff_temp rs " +
			"ON rs.company_cd = sad.company_cd " +
			"AND rs.sal_office_cd = sad.office_cd " +
			"AND rs.sal_term_id = sad.sad_term_id " +
			"AND rs.sales_no = sad.sales_no ")
	public void createSalesDetailsReservationStaffTemp();

	/**
	 * 売上明細-スタッフ予約結合テンポラリ主キー作成
	 */
	@Sql("ALTER TABLE sales_details_reservation_staff_temp " +
			"ADD CONSTRAINT sales_details_reservation_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no, rs_office_cd, rs_trem_id, reservation_cd, ha_user_id) ")
	public void createSalesDetailsReservationStaffTempPkey();

	/**
	 * 売上明細-スタッフ予約結合テンポラリ削除
	 */
	@Sql("DROP TABLE sales_details_reservation_staff_temp ")
	public void deleteSalesDetailsReservationStaffTemp();


	//店舗テンポラリ tenpo_temp
	/**
	 * 店舗テンポラリ作成
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループNO
	 * @param dispCntFrom
	 * @param dispCnt
	 */
	@Sql("CREATE TEMPORARY TABLE tenpo_temp AS " +
			"SELECT " +
				"tenpo.company_cd, " +
				"tenpo.tenpo_group_no, " +
				"tenpo.tenpo_group_kbn, " +
				"tenpo.office_cd, " +
				"tenpo.tenpo_group_name, " +
				"tenpo.of_s_name, " +
				"COALESCE(total_sal.total_sale_proceeds,0) AS total_sale_proceeds, " +
				"COALESCE(total_sal.sal_settlement_fee,0) AS sal_settlement_fee, " +
				"COALESCE(total_sal.sal_postage,0) AS sal_postage, " +
				"COALESCE(total_sal.sal_sale_proceeds_cash,0) AS sal_sale_proceeds_cash, " +
				"COALESCE(total_sal.sal_sale_proceeds_credit,0) AS sal_sale_proceeds_credit, " +
				"COALESCE(total_sal.sal_sale_proceeds_ticket,0) AS sal_sale_proceeds_ticket, " +
				"COALESCE(sum(total_sal.salesCashCount), 0) as cash_user, " +
				"COALESCE(sum(total_sal.salesCreditCount), 0) as credit_user, " +
				"COALESCE(sum(total_sal.salesTicketCount), 0) as ticket_user, " +
				//"rank() over(ORDER BY " +
				//	"COALESCE(total_sal.total_sale_proceeds,0) DESC, tenpo.of_sort_no ASC, tenpo.office_cd ASC " +
				//") AS ranking_no " +//順位
				//ソート順から売上金額を外す
				//TODO:この値が順位として表示されるため、順位の表示は後ほど修正
				"rank() over(ORDER BY " +
					"(tenpo.of_sort_no is null), tenpo.of_sort_no ASC, tenpo.office_cd ASC " +
				") AS ranking_no " +//順位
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
				"SELECT sal.company_cd AS company_cd, sal.office_cd AS office_cd,  " +
					"COALESCE(SUM(sal.sal_sale_proceeds), 0) AS total_sale_proceeds, " +
					"COALESCE(SUM(sal.sal_settlement_fee), 0) AS sal_settlement_fee, " +
					"COALESCE(SUM(sal.sal_postage), 0) AS sal_postage, " +
					"COALESCE(SUM(sal.sal_sale_proceeds_cash), 0) AS sal_sale_proceeds_cash, " +
					"COALESCE(SUM(sal.sal_sale_proceeds_credit), 0) AS sal_sale_proceeds_credit, " +
					"COALESCE(SUM(sal.sal_sale_proceeds_ticket), 0) AS sal_sale_proceeds_ticket, " +
					"SUM(CASE WHEN sal.sal_sale_proceeds_cash <> 0 THEN sal.sal_head_count ELSE 0 END) as salesCashCount, " +
		  		  	"SUM(CASE WHEN sal.sal_sale_proceeds_credit <> 0  THEN sal.sal_head_count ELSE 0 END) as salesCreditCount, " +
		  		  	"SUM(CASE WHEN sal.sal_sale_proceeds_ticket <> 0  THEN sal.sal_head_count ELSE 0 END) as salesTicketCount " +
				"FROM " +
					"sales_temp sal " +
				"WHERE " +
					"sal.sal_returned_flg = '0' " +
				"GROUP BY sal.company_cd, sal.office_cd " +
			") total_sal " +		// 総売上
			"ON tenpo.company_cd = total_sal.company_cd " +
			"AND tenpo.office_cd = total_sal.office_cd " +
			"GROUP BY " +
			"tenpo.company_cd, " +
			"tenpo.tenpo_group_no, " +
			"tenpo.tenpo_group_kbn, " +
			"tenpo.office_cd, " +
			"tenpo.tenpo_group_name, " +
			"tenpo.of_s_name, " +
			"total_sal.total_sale_proceeds, " +
			"total_sal.sal_settlement_fee, " +
			"total_sal.sal_postage, " +
			"total_sal.sal_sale_proceeds_cash, " +
			"total_sal.sal_sale_proceeds_credit, " +
			"total_sal.sal_sale_proceeds_ticket, " +
			"total_sal.salesCashCount, " +
			"total_sal.salesCreditCount, " +
			"total_sal.salesTicketCount, " +
			"tenpo.of_sort_no " +
			//"ORDER BY COALESCE(total_sal.total_sale_proceeds,0) DESC, tenpo.of_sort_no ASC, tenpo.office_cd ASC " +
			//ソート順から売上金額を外す
			"ORDER BY tenpo.of_sort_no ASC, tenpo.office_cd ASC " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments( { "companyCd", "tenpoGroupNo", "dispCntFrom", "dispCnt" })
	public void createTenpoTemp(Integer companyCd,Integer tenpoGroupNo, int dispCntFrom, int dispCnt);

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

	/**
	 * 店舗別売上実績取得 集計テーブル使用
	 */
	public static final String SELECT_TENPO_JISSEKI_2 =
		"SELECT * FROM ( " +
			"SELECT " +
			"rank() over(ORDER BY " +
				"COALESCE(SUM(sds.total_sales),0) DESC, tenpo.office_cd ASC " +
			") AS ranking_no, " +
			"COALESCE(SUM(sds.total_sales),0) as total_sales_order, " +
			"tenpo.of_sort_no AS of_sort_no, " +
			"tenpo.office_cd AS thOfficeCd, " +
			"tenpo.tenpo_group_no AS thTenpoGroupNo, " +
			"tenpo.tenpo_group_name AS thTenpoGroupName, " +
			"tenpo.of_s_name AS ofShortName, " +
			"tenpo.tenpo_group_kbn AS thTenpoGroupKbn, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.total_sales), 0) - COALESCE(SUM(sds.consumption_tax), 0)  " +
			"ELSE " +
			"    COALESCE(SUM(sds.total_sales), 0) " +
			"END AS thSalTotal, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.nominate_tech_sales) + SUM(sds.free_tech_sales) + SUM(sds.ticket_sales), 0) " +
			"    - COALESCE(SUM(sds.nominate_tech_sales_tax) + SUM(sds.free_tech_sales_tax) + SUM(sds.ticket_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.nominate_tech_sales) + SUM(sds.free_tech_sales) + SUM(sds.ticket_sales), 0) " +
			"END AS gijutsuUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.store_sell_sales) + SUM(company_sales), 0) " +
			"    - COALESCE(SUM(sds.store_sell_sales_tax) + SUM(company_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.store_sell_sales) + SUM(company_sales), 0) " +
			"END AS tenpanUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.nominate_tech_sales), 0) - COALESCE(SUM(sds.nominate_tech_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.nominate_tech_sales), 0) " +
			"END AS shimeiGijutsuUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.free_tech_sales), 0) - COALESCE(SUM(sds.free_tech_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.free_tech_sales), 0) " +
			"END AS freeGijutsuUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.ticket_sales), 0) - COALESCE(SUM(sds.ticket_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.ticket_sales), 0) " +
			"END AS ticketUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.company_sales), 0) - COALESCE(SUM(sds.company_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.company_sales), 0) " +
			"END AS syahanUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.store_sell_sales), 0) - COALESCE(SUM(sds.store_sell_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.store_sell_sales), 0) " +
			"END AS tenpanSyahannukiUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.nominate_sales), 0) - COALESCE(SUM(sds.nominate_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.nominate_sales), 0) " +
			"END AS shimeiryoukinUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.entrance_price_sales), 0) - COALESCE(SUM(sds.entrance_price_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.entrance_price_sales), 0) " +
			"END AS nyukaikinUriage, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.cancellation_price_sales), 0) - COALESCE(SUM(sds.cancellation_price_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.cancellation_price_sales), 0) " +
			"END AS cancellation_fee, " +
			"COALESCE(SUM(sds.sales_visitor_count), 0) AS thHeadCount, " +
			"COALESCE(SUM(sds.tech_ticket_sell_count), 0) AS gijutsuKyakusu, " +
			"COALESCE(SUM(sds.store_sell_count) + SUM(sds.company_sales_count), 0) AS tenpanKyakusu, " +
			"COALESCE(SUM(sds.nominate_tech_count), 0) AS shimeiGijutsuKyakusu, " +
			"COALESCE(SUM(sds.free_tech_count), 0) AS freeGijutsuKyakusu, " +
			"COALESCE(SUM(sds.ticket_sales_count), 0) AS ticketKyakusu, " +
			"COALESCE(SUM(sds.store_sell_count), 0) AS tenpanSyahannukiKyakusu, " +
			"COALESCE(SUM(sds.company_sales_count), 0) AS syahanKonyusyasu, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"     COALESCE(SUM(sds.total_settlement_fee - (sds.total_settlement_fee * ctr.ctr_rate / (100 + ctr.ctr_rate)) ), 0) " +
			"ELSE " +
			"     COALESCE(SUM(sds.total_settlement_fee), 0) " +
			"END AS sal_settlement_fee, " +
			"CASE WHEN /*isZeinuki*/ THEN " +
			"     COALESCE(SUM(sds.total_postage - (sds.total_postage * ctr.ctr_rate / (100 + ctr.ctr_rate))), 0) " +
			"ELSE " +
			"     COALESCE(SUM(sds.total_postage), 0) " +
			"END AS sal_postage " +
			",CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.sex_female_customer_sales), 0) - COALESCE(SUM(sds.sex_female_customer_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.sex_female_customer_sales), 0) " +
			"END AS sexFemaleCustomerSales " +
			",CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.sex_man_customer_sales), 0) - COALESCE(SUM(sds.sex_man_customer_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.sex_man_customer_sales), 0) " +
			"END AS sex_man_customer_sales " +
			",CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.sex_other_customer_sales), 0) - COALESCE(SUM(sds.sex_other_customer_sales_tax), 0) " +
			"ELSE " +
			"    COALESCE(SUM(sds.sex_other_customer_sales), 0) " +
			"END AS sex_other_customer_sales " +
			",COALESCE(SUM(sds.sex_female_count), 0) AS sexFemaleCount " +
			",COALESCE(SUM(sds.sex_man_count), 0) AS sexManCount " +
			",COALESCE(SUM(sds.sex_other_count), 0) AS sexOtherCount " +
			", COALESCE(SUM(sds.again_count), 0) AS againCount " +
			", COALESCE(SUM(sds.cancel_count), 0) AS cancelCount " +
			"/*IF dispTicketUsed*/ " +
			// add 2022/12/23 start 00-4127
			", COALESCE(SUM(sds.use_ticket), 0) AS ticketUsed " +
			// add 2022/12/23 end 00-4127
			"/*END*/ " +
			", CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.cash_sales), 0) - COALESCE(SUM(sds.cash_sales_tax), 0)  " +
			"ELSE " +
			"    COALESCE(SUM(sds.cash_sales), 0) " +
			"END AS salesCash " +
			", COALESCE(vvv.cash_user_count, 0) as salesCashKyakusu " +
			", COALESCE(vvv.credit_user_count, 0) as salesCreditKyakusu " +
			", COALESCE(vvv.ticket_user_count, 0) as salesTicketKyakusu " +
			", CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.credit_sales), 0) - COALESCE(SUM(sds.credit_sales_tax), 0)  " +
			"ELSE " +
			"    COALESCE(SUM(sds.credit_sales), 0) " +
			"END AS salesCredit " +
			", CASE WHEN /*isZeinuki*/ THEN " +
			"    COALESCE(SUM(sds.ticket_sell_sales), 0) - COALESCE(SUM(sds.ticket_sell_sales_tax), 0)  " +
			"ELSE " +
			"    COALESCE(SUM(sds.ticket_sell_sales), 0) " +
			"END AS salesTicket " +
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
		") tenpo " +
		"LEFT JOIN " +
			"sales_daily_summary sds " +
		"ON " +
			"sds.company_cd = /*companyCd*/ " +
			"AND tenpo.company_cd = sds.company_cd " +
			"AND tenpo.office_cd = sds.office_cd " +
			"AND open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
		"LEFT OUTER JOIN consumption_tax_rate ctr ON " +
			"ctr.company_cd = sds.company_cd " +
			"AND sds.open_date BETWEEN to_char(ctr.ctr_start_date, 'YYYYMMDD') AND to_char(ctr.ctr_end_date, 'YYYYMMDD') " +
		"/*IF dispTicketUsed*/ " +
		"LEFT JOIN (" +
			"SELECT " +
				" company_cd " +
				",office_cd " +
				",open_date " +
				",SUM(used_ticket_price) AS used_ticket_price " +
			"FROM " +
				" sales_ticket_used_daily_summary " +
			"WHERE " +
				"open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"GROUP BY " +
				" company_cd " +
				",office_cd " +
				",open_date " +
		") studs ON " +
			" sds.company_cd = studs.company_cd " +
			"AND sds.office_cd = studs.office_cd " +
			"AND sds.open_date = studs.open_date " +
		"/*END*/ " +
		"LEFT JOIN " +
		"( " +
			"select " +
			"v.company_cd, " +
			"v.office_cd, " +
			"sum(v.cash_user) as cash_user_count, " +
			"sum(v.credit_user) as credit_user_count, " +
			"sum(v.ticket_user) as ticket_user_count " +
			"from" +
			"( " +
			"	select " +
			"		sa.company_cd, " +
			"		sa.office_cd, " +
			"		sum(sa.head_count), " +
			"		sa.sal_group_no, " +
			"		CASE WHEN sum(sa.sal_sale_proceeds_cash) <> 0 THEN sum(sa.head_count) ELSE 0 END as cash_user, " +
			"		CASE WHEN sum(sa.sal_sale_proceeds_credit) <> 0  THEN sum(sa.head_count) ELSE 0 END as credit_user, " +
			"		CASE WHEN sum(sa.sal_sale_proceeds_ticket) <> 0  THEN sum(sa.head_count) ELSE 0 END as ticket_user  " +
			"	from " +
			"	( " +
			"		select " +
			"		  sal.company_cd, " +
			"		  sal.office_cd, " +
			"		  sal_open_date, " +
			"		  sum(sal.sal_head_count) as head_count, " +
			"		  sal.sal_group_no, " +
			"		  sal.sal_sale_proceeds_cash, " +
			"		  sal.sal_sale_proceeds_credit, " +
			"		  sal.sal_sale_proceeds_ticket " +
			"		from sales sal " +
			"		where " +
			"		  sal.company_cd = /*companyCd*/ " +
			"		  AND to_char(sal_open_date,'yyyymmdd') BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			"		group by " +
			"		  sal.company_cd, " +
			"		  sal.office_cd, " +
			"		  sal_open_date, " +
			"		  sal.sal_head_count,  " +
			"		  sal.sal_group_no, " +
			"		  sal.sal_sale_proceeds_cash, " +
			"		  sal.sal_sale_proceeds_credit, " +
			"		  sal.sal_sale_proceeds_ticket " +
			"	) sa " +
			"	GROUP BY " +
			"	sa.company_cd, " +
			"	sa.office_cd, " +
			"	sa.head_count, " +
			"	sa.sal_group_no " +
			") v " +
			"GROUP BY " +
			"v.company_cd, " +
			"v.office_cd " +
		") vvv " +
		"ON " +
		"vvv.company_cd = /*companyCd*/ " +
		"AND tenpo.company_cd = vvv.company_cd " +
		"AND tenpo.office_cd = vvv.office_cd  " +
		"GROUP BY " +
			"tenpo.company_cd, " +
			"tenpo.tenpo_group_no, " +
			"tenpo.tenpo_group_kbn, " +
			"tenpo.office_cd, " +
			"tenpo.tenpo_group_name, " +
			"tenpo.of_s_name, " +
			"tenpo.of_sort_no, " +
			"vvv.cash_user_count, " +
			"vvv.credit_user_count, " +
			"vvv.ticket_user_count " +
		"ORDER BY " +
			"ranking_no ASC " +
		") rank_t ";

	/**
	 * 店舗別売上実績取得 集計テーブル使用
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @return
	 */
	@Sql(
		SELECT_TENPO_JISSEKI_2 +
		"ORDER BY of_sort_no ASC, thOfficeCd ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki", "dispTicketUsed" })
	public List<TenpoJissekiDto> selectTenpoJisseki2(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean dispTicketUsed);

	/**
	 * 店舗別売上実績取得 集計テーブル使用 （モック様用）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @return
	 */
	@Sql(
		SELECT_TENPO_JISSEKI_2 +
		"ORDER BY total_sales_order DESC, thOfficeCd ASC ")
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki", "dispTicketUsed" })
	public List<TenpoJissekiDto> selectTenpoJisseki2Mok(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki, boolean dispTicketUsed);

}
