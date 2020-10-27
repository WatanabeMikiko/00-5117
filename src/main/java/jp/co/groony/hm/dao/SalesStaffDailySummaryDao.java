package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesStaffDailySummaryDto;

/**
 * 日別担当別売上集計DAO
 * @author kakuta
 */
@S2Dao(bean=SalesStaffDailySummaryDto.class)
public interface SalesStaffDailySummaryDao {

	/**
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @param haUserId
	 * @return
	 */
	@Sql("SELECT "
			+ "sum(total_sales) total_sales, "
			+ "sum(cash_sales) cash_sales, "
			+ "sum(credit_sales) credit_sales, "
			+ "sum(ticket_sell_sales) ticket_sell_sales, "
			+ "sum(nominate_tech_sales) nominate_tech_sales, "
			+ "sum(nominate_tech_cash_sales) nominate_tech_cash_sales, "
			+ "sum(nominate_tech_credit_sales) nominate_tech_credit_sales, "
			+ "sum(nominate_tech_ticket_sell_sales) nominate_tech_ticket_sell_sales, "
			+ "sum(free_tech_sales) free_tech_sales, "
			+ "sum(free_tech_cash_sales) free_tech_cash_sales, "
			+ "sum(free_tech_credit_sales) free_tech_credit_sales, "
			+ "sum(free_tech_ticket_sell_sales) free_tech_ticket_sell_sales, "
			+ "sum(ticket_sales) ticket_sales,  "
			+ "sum(ticket_cash_sales) ticket_cash_sales, "
			+ "sum(ticket_credit_sales) ticket_credit_sales, "
			+ "sum(ticket_ticket_sell_sales) ticket_ticket_sell_sales, "
			+ "sum(use_ticket) use_ticket, "
			+ "sum(store_sell_sales) store_sell_sales, "
			+ "sum(store_sell_cash_sales) store_sell_cash_sales, "
			+ "sum(store_sell_credit_sales) store_sell_credit_sales, "
			+ "sum(store_sell_ticket_sell_sales) store_sell_ticket_sell_sales, "
			+ "sum(company_sales) company_sales, "
			+ "sum(company_cash_sales) company_cash_sales, "
			+ "sum(company_credit_sales) company_credit_sales, "
			+ "sum(company_ticket_sell_sales) company_ticket_sell_sales, "
			+ "sum(nominate_sales) nominate_sales, "
			+ "sum(nominate_cash_sales) nominate_cash_sales, "
			+ "sum(nominate_credit_sales) nominate_credit_sales, "
			+ "sum(nominate_ticket_sell_sales) nominate_ticket_sell_sales, "
			+ "sum(entrance_price_sales) entrance_price_sales, "
			+ "sum(entrance_price_cash_sales) entrance_price_cash_sales, "
			+ "sum(entrance_price_credit_sales) entrance_price_credit_sales, "
			+ "sum(entrance_price_ticket_sell_sales) entrance_price_ticket_sell_sales, "
			+ "sum(cancellation_price_sales) cancellation_price_sales, "
			+ "sum(cancellation_price_cash_sales) cancellation_price_cash_sales, "
			+ "sum(cancellation_price_credit_sales) cancellation_price_credit_sales, "
			+ "sum(cancellation_price_ticket_sell_sales) cancellation_price_ticket_sell_sales, "
			+ "sum(CASE WHEN open_date = /*openDateEnd*/ THEN receivable ELSE 0 END) receivable, "
			+ "sum(discount_all) discount_all , "
			+ "sum(discount_all_count) discount_all_count, "
			+ "sum(discount) discount, "
			+ "sum(tech_discount) tech_discount, "
			+ "sum(store_sell_discount) store_sell_discount, "
			+ "sum(ticket_discount) ticket_discount, "
			+ "sum(discount_count) discount_count, "
			+ "sum(discount_coupon) discount_coupon, "
			+ "sum(tech_discount_coupon) tech_discount_coupon, "
			+ "sum(store_sell_discount_coupon) store_sell_discount_coupon, "
			+ "sum(ticket_discount_coupon) ticket_discount_coupon, "
			+ "sum(discount_coupon_count) discount_coupon_count, "
			+ "sum(discount_point) discount_point, "
			+ "sum(discount_point_count) discount_point_count, "
			+ "sum(discount_company) discount_company, "
			+ "sum(discount_company_count) discount_company_count, "
			+ "sum(total_visitor_count) total_visitor_count, "
			+ "sum(sales_visitor_count) sales_visitor_count, "
			+ "sum(nominate_tech_count) nominate_tech_count, "
			+ "sum(nominate_tech_cash_count) nominate_tech_cash_count, "
			+ "sum(nominate_tech_credit_count) nominate_tech_credit_count, "
			+ "sum(nominate_tech_ticket_sell_count) nominate_tech_ticket_sell_count, "
			+ "sum(free_tech_count) free_tech_count, "
			+ "sum(free_tech_cash_count) free_tech_cash_count, "
			+ "sum(free_tech_credit_count) free_tech_credit_count, "
			+ "sum(free_tech_ticket_sell_count) free_tech_ticket_sell_count, "
			+ "sum(store_sell_count) store_sell_count, "
			+ "sum(store_sell_cash_count) store_sell_cash_count, "
			+ "sum(store_sell_credit_count) store_sell_credit_count, "
			+ "sum(store_sell_ticket_sell_count) store_sell_ticket_sell_count, "
			+ "sum(company_sales_count) company_sales_count, "
			+ "sum(company_sales_cash_count) company_sales_cash_count, "
			+ "sum(company_sales_credit_count) company_sales_credit_count, "
			+ "sum(company_sales_ticket_sell_count) company_sales_ticket_sell_count, "
			+ "sum(next_reserve_count) next_reserve_count, "
//			+ "sum(next_reserve_percent) next_reserve_percent, "
			+ "sum(stay_time_total)  stay_time_total, "
			+ "sum(stay_time_standard) stay_time_standard, "
			+ "sum(work_point_total) work_point_total, "
			+ "sum(ticket_sales_count) ticket_sales_count "
			+ ",sum(completed_reserve_count) completed_reserve_count "
			+ ",sum(nominate_count) nominate_count "
			+ ",sum(man_count) man_count "
			+ ",sum(woman_count) woman_count "
			+ ",sum(other_count) other_count "
		+ "FROM "
			+ "sales_staff_daily_summary "
		+ "inner join tenpo_group_mapping "
		+ "on "
		+ "sales_staff_daily_summary.office_cd = tenpo_group_mapping.office_cd "
		+ "WHERE "
			+ "sales_staff_daily_summary.company_cd = /*company_cd*/0 and "
			+ "tenpo_group_mapping.tenpo_group_no = /*tenpo_group_no*/0 and "
			+ "sales_staff_daily_summary.open_date >= /*openDateStart*/'00000000' and "
			+ "sales_staff_daily_summary.open_date <= /*openDateEnd*/'00000000' and "
			+ "sales_staff_daily_summary.ha_user_id = /*ha_user_id*/'0'")
	@Arguments({ "company_cd", "tenpo_group_no", "openDateStart", "openDateEnd", "ha_user_id" })
	public SalesStaffDailySummaryDto selectById(Integer companyCd, Integer tenpoGroupNo, String openDateStart, String openDateEnd, String haUserId);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param haUserId
	 * @return
	 */
	@Arguments({"company_cd", "office_cd", "open_date", "ha_user_id"})
	public SalesStaffDailySummaryDto selectByPKey(Integer companyCd ,Integer officeCd ,String openDate, String haUserId);

	/**
	 *
	 * @param salesStaffDailySummaryDto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SalesStaffDailySummaryDto salesStaffDailySummaryDto);

	/**
	 *
	 * @param salesStaffDailySummaryDto
	 * @return
	 */
	public int update(SalesStaffDailySummaryDto salesStaffDailySummaryDto);

	/**
	 *
	 * @return
	 */
	@Sql("DELETE FROM sales_staff_daily_summary")
	public int delete();

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_staff_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 日別担当別売上集計
	 * @param haUserId
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(SUM(CASE WHEN total_sales.company_cd IS NOT NULL OR company_sales.company_cd IS NOT NULL OR course.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS total_visitor_count, " +//総来客数
				"COALESCE(SUM(total_sales.sale_proceeds), 0) + COALESCE(SUM(company_sales.sale_proceeds), 0) AS total_sales, " +//総売上
				"COALESCE(SUM(total_sales.consumption_tax), 0) + COALESCE(SUM(company_sales.consumption_tax), 0) AS total_sales_tax, " +//総売上消費税
				"COALESCE(SUM(CASE WHEN total_sales.company_cd IS NOT NULL OR company_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS sales_visitor_count, " +//売上客数
				"COALESCE(SUM(total_sales.discount), 0) + COALESCE(SUM(company_sales.discount), 0) AS discount_all, " +//総割引額
				"COALESCE(SUM(course.course_sale_proceeds), 0) + COALESCE(SUM(charge.charge_sale_proceeds), 0) AS use_ticket, " +//総チケット利用額
				"COALESCE(SUM(charge.charge_sale_proceeds), 0) AS charge_Tickets_Used, " +//チャージチケット利用額
				"COALESCE(SUM(course.course_sale_proceeds), 0) AS course_Tickets_Used, " +//コースチケット利用額
				"COALESCE(SUM(store_sell.sale_proceeds), 0) AS store_sell_sales, " +//総店販売上
				"COALESCE(SUM(store_sell.consumption_tax), 0) AS store_sell_sales_tax, " +//店販消費税
				"COALESCE(SUM(CASE WHEN store_sell.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS store_sell_count, " +//店販客数
				"COALESCE(SUM(company_sales.sale_proceeds), 0) AS company_sales, " +//社販売上
				"COALESCE(SUM(company_sales.consumption_tax), 0) AS company_sales_tax, " +//社販消費税
				"COALESCE(SUM(CASE WHEN company_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS company_sales_count, " +//社販客数
				"COALESCE(SUM(CASE WHEN tech.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS tech_sell_count, " +//技術客数(チケット売上除く)
				"COALESCE(SUM(tech.nominate_tech_sales), 0) AS nominate_tech_sales, " +//総指名技術売上
				"COALESCE(SUM(tech.nominate_tech_salestax), 0) AS nominate_tech_sales_tax, " +//指名技術売上消費税
				"COALESCE(SUM(CASE WHEN COALESCE(tech.nominate_tech_countflg,false) THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS nominate_tech_count, " +//指名技術客数
				"COALESCE(SUM(tech.free_tech_sales), 0) AS free_tech_sales, " +//総フリー売上
				"COALESCE(SUM(tech.free_tech_salestax), 0) AS free_tech_sales_tax, " +//総フリー売上消費税
				"COALESCE(SUM(CASE WHEN COALESCE(tech.free_tech_countflg,false) THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS free_tech_count, " +//フリー客数
				"COALESCE(SUM(tech.nominatefee_sales), 0) AS nominate_sales, " +//指名料
				"COALESCE(SUM(tech.nominatefee_salestax), 0) AS nominate_sales_tax, " +//指名料金売上消費税
				"COALESCE(SUM(tech.entrancefee_sales), 0) AS entrance_price_sales, " +//入会金
				"COALESCE(SUM(tech.entrancefee_salestax), 0) AS entrance_price_sales_tax, " +//入会金消費税
				"COALESCE(SUM(tech.cancellationfee_sales), 0) AS cancellation_price_sales, " +//解約料
				"COALESCE(SUM(tech.cancellationfee_salestax), 0) AS cancellation_price_sales_tax, " +//解約料消費税
				"COALESCE(SUM(total_sales_ticket.sale_proceeds), 0) AS ticket_sales, " +//総チケット売上
				"COALESCE(SUM(total_sales_ticket.consumption_tax), 0) AS ticket_sales_tax, " +//総チケット売上消費税
				"COALESCE(SUM(CASE WHEN total_sales_ticket.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS ticket_sales_count, " +//チケット客数
				"COALESCE(SUM(total_stay_time.total), 0) AS stay_time_total, " +//総時間
				"COALESCE(SUM(standard_stay_time1.total), 0) + COALESCE(SUM(standard_stay_time2.total), 0) AS stay_time_standard, " +//目安時間
				"COALESCE(SUM(work_point_total.total), 0) AS work_point_total, " +//スコア合計
				"COALESCE(SUM(total_sales.sale_proceeds_cash), 0) + COALESCE(SUM(company_sales.sale_proceeds_cash), 0) AS cash_sales, " +//総売上[現金]
				"COALESCE(SUM(tech.nominate_tech_salescash), 0) AS nominate_tech_cash_sales, " +//指名技術売上[現金]
				"COALESCE(SUM(CASE WHEN COALESCE(tech.nominate_tech_salescash, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS nominate_tech_cash_count, " +//指名技術客数[現金]
				"COALESCE(SUM(tech.free_tech_salescash), 0) AS free_tech_cash_sales, " +//フリー技術売上[現金]
				"COALESCE(SUM(CASE WHEN COALESCE(tech.free_tech_salescash, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS free_tech_cash_count, " +//フリー技術客数[現金]
				"COALESCE(SUM(store_sell.sale_proceeds_cash), 0) AS store_sell_cash_sales, " +//店販売上[現金]
				"COALESCE(SUM(CASE WHEN COALESCE(store_sell.sale_proceeds_cash, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS store_sell_cash_count, " +//店販客数[現金]
				"COALESCE(SUM(company_sales.sale_proceeds_cash), 0) AS company_cash_sales, " +//社販売上[現金]
				"COALESCE(SUM(CASE WHEN COALESCE(company_sales.sale_proceeds_cash, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS company_sales_cash_count, " +//社販客数[現金]
				"COALESCE(SUM(tech.nominatefee_salescash), 0) AS nominate_cash_sales, " +//指名料[現金]
				"COALESCE(SUM(tech.entrancefee_salescash), 0) AS entrance_price_cash_sales, " +//入会金[現金]
				"COALESCE(SUM(tech.cancellationfee_salescash), 0) AS cancellation_price_cash_sales, " +//解約料[現金]
				"COALESCE(SUM(total_sales_ticket.sale_proceeds_cash), 0) AS ticket_cash_sales, " +//チケット売上[現金]
				"COALESCE(SUM(total_sales.sale_proceeds_credit), 0) + COALESCE(SUM(company_sales.sale_proceeds_credit), 0) AS credit_sales, " +//総売上[クレジット]
				"COALESCE(SUM(tech.nominate_tech_salescredit), 0) AS nominate_tech_credit_sales, " +//指名技術売上[クレジット]
				"COALESCE(SUM(CASE WHEN COALESCE(tech.nominate_tech_salescredit, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS nominate_tech_credit_count, " +//指名技術客数[クレジット]
				"COALESCE(SUM(tech.free_tech_salescredit), 0) AS free_tech_credit_sales, " +//フリー技術売上[クレジット]
				"COALESCE(SUM(CASE WHEN COALESCE(tech.free_tech_salescredit, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS free_tech_credit_count, " +//フリー技術客数[クレジット]
				"COALESCE(SUM(store_sell.sale_proceeds_credit), 0) AS store_sell_credit_sales, " +//店販売上[クレジット]
				"COALESCE(SUM(CASE WHEN COALESCE(store_sell.sale_proceeds_credit, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS store_sell_credit_count, " +//店販客数[クレジット]
				"COALESCE(SUM(company_sales.sale_proceeds_credit), 0) AS company_credit_sales, " +//社販売上[クレジット]
				"COALESCE(SUM(CASE WHEN COALESCE(company_sales.sale_proceeds_credit, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS company_sales_credit_count, " +//社販客数[クレジット]
				"COALESCE(SUM(tech.nominatefee_salescredit), 0) AS nominate_credit_sales, " +//指名料[クレジット]
				"COALESCE(SUM(tech.entrancefee_salescredit), 0) AS entrance_price_credit_sales, " +//入会金[クレジット]
				"COALESCE(SUM(tech.cancellationfee_salescredit), 0) AS cancellation_price_credit_sales, " +//解約料[クレジット]
				"COALESCE(SUM(total_sales_ticket.sale_proceeds_credit), 0) AS ticket_credit_sales, " +//チケット売上[クレジット]
				"COALESCE(SUM(total_sales.sale_proceeds_ticket), 0) + COALESCE(SUM(company_sales.sale_proceeds_ticket), 0) AS ticket_sell_sales, " +//総売上[金券]
				"COALESCE(SUM(tech.nominate_tech_salesticket), 0) AS nominate_tech_ticket_sell_sales, " +//指名技術売上[金券]
				"COALESCE(SUM(CASE WHEN COALESCE(tech.nominate_tech_salesticket, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS nominate_tech_ticket_sell_count, " +//指名技術客数[金券]
				"COALESCE(SUM(tech.free_tech_salesticket), 0) AS free_tech_ticket_sell_sales, " +//フリー技術売上[金券]
				"COALESCE(SUM(CASE WHEN COALESCE(tech.free_tech_salesticket, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS free_tech_ticket_sell_count, " +//フリー技術客数[金券]
				"COALESCE(SUM(store_sell.sale_proceeds_ticket), 0) AS store_sell_ticket_sell_sales, " +//店販売上[金券]
				"COALESCE(SUM(CASE WHEN COALESCE(store_sell.sale_proceeds_ticket, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS store_sell_ticket_sell_count, " +//店販客数[金券]
				"COALESCE(SUM(company_sales.sale_proceeds_ticket), 0) AS company_ticket_sell_sales, " +//社販売上[金券]
				"COALESCE(SUM(CASE WHEN COALESCE(company_sales.sale_proceeds_ticket, 0) <> 0 THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS company_sales_ticket_sell_count, " +//社販客数[金券]
				"COALESCE(SUM(tech.nominatefee_salesticket), 0) AS nominate_ticket_sell_sales, " +//指名料[金券]
				"COALESCE(SUM(tech.entrancefee_salesticket), 0) AS entrance_price_ticket_sell_sales, " +//入会金[金券]
				"COALESCE(SUM(tech.cancellationfee_salesticket), 0) AS cancellation_price_ticket_sell_sales, " +//解約料[金券]
				"COALESCE(SUM(total_sales_ticket.sale_proceeds_ticket), 0) AS ticket_ticket_sell_sales, " +//チケット売上[金券]
				"COALESCE(SUM(CASE WHEN total_sales.discount_countflg OR company_sales.discount_countflg THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS discount_all_count, " +//割引客数
				"COALESCE(SUM(tech.discount_goods), 0) AS tech_discount, " +//一般割引 技術割引
				"COALESCE(SUM(store_sell.discount_goods), 0) AS store_sell_discount, " +//一般割引 店販割引
				"COALESCE(SUM(total_sales_ticket.discount_goods), 0) AS ticket_discount, " +//一般割引 チケット割引
				"COALESCE(SUM(total_sales.discount_sales), 0) AS discount, " +//一般割引 合計割引
				"COALESCE(SUM(tech.discount_coupon_goods), 0) AS tech_discount_coupon, " +//POSクーポン割引 技術割引
				"COALESCE(SUM(store_sell.discount_coupon_goods), 0) AS store_sell_discount_coupon, " +//一般割引 店販割引
				"COALESCE(SUM(total_sales_ticket.discount_coupon_goods), 0) AS ticket_discount_coupon, " +//POSクーポン割引 チケット割引
				"COALESCE(SUM(total_sales.discount_coupon_sales), 0) AS discount_coupon, " +//POSクーポン割引 合計割引
				"0 - COALESCE(SUM(total_sales.use_point), 0) AS discount_point, " +//ポイント割引 合計割引
				"COALESCE(SUM(company_sales.discount), 0) AS discount_company, " +//社販割引 合計割引
				"COALESCE(SUM(CASE WHEN main_tantou.company_cd IS NOT NULL AND (total_sales.company_cd IS NOT NULL OR course.company_cd IS NOT NULL) THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS main_tantou_count " +//主担当者数
				",COALESCE(SUM(CASE WHEN shimei_kyakusuu.nominate_flg THEN 1 ELSE 0 END), 0) AS nominate_count " +//指名客数
				",COALESCE(SUM(man_sales.sale_proceeds), 0) AS man_sales " +//男性客売上
				",COALESCE(SUM(CASE WHEN man_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS man_count " +//男性客数
				",COALESCE(SUM(man_sales.consumption_tax), 0) AS man_sales_tax " +//男性客売上消費税
				",COALESCE(SUM(woman_sales.sale_proceeds), 0) AS woman_sales " +//女性客売上
				",COALESCE(SUM(CASE WHEN woman_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS woman_count " +//女性客数
				",COALESCE(SUM(woman_sales.consumption_tax), 0) AS woman_sales_tax " +//女性客売上消費税
				",COALESCE(SUM(other_man_sales.sale_proceeds), 0) AS other_sales " +//性別不明客売上
				",COALESCE(SUM(CASE WHEN other_man_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS other_count " +//性別不明客数
				",COALESCE(SUM(other_man_sales.consumption_tax), 0) AS other_sales_tax " +//性別不明客売上消費税
				",COALESCE(SUM(CASE WHEN tech.company_cd IS NOT NULL OR total_sales_ticket.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS tech_ticket_sell_count " +//技術売上(チケット込み) 客数
			"FROM " +
				"hmma02103_stask_sales_temp salkey " +
			//総売上(社販除く)
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds, " +
					"COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax, " +
					"COALESCE(SUM(ss.discount),0) AS discount, " +
					"COALESCE(SUM(ss.discount_sales),0) AS discount_sales, " +
					"COALESCE(SUM(ss.discount_coupon_sales),0) AS discount_coupon_sales, " +
					"COALESCE(SUM(ss.use_point),0) AS use_point, " +
					"COALESCE(SUM(ss.sale_proceeds_cash),0) AS sale_proceeds_cash, " +
					"COALESCE(SUM(ss.sale_proceeds_credit),0) AS sale_proceeds_credit, " +
					"COALESCE(SUM(ss.sale_proceeds_ticket),0) AS sale_proceeds_ticket, " +
					"COALESCE(SUM(sal.sal_discount_all),0) <> 0 AS discount_countflg " +//割引客数カウントフラグ
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp ss " +
				"ON " +
					"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") total_sales " +
			"ON " +
				"salkey.company_cd = total_sales.company_cd " +
				"AND salkey.office_cd = total_sales.office_cd " +
				"AND salkey.sal_term_id = total_sales.sal_term_id " +
				"AND salkey.sales_no = total_sales.sales_no " +
			//コースチケット利用
			"LEFT JOIN( " +
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no, " +
					"COALESCE(SUM(ss.sale_proceeds), 0) AS course_sale_proceeds " +
				"FROM " +
					"hmma02103_stask_sales_staff_temp ss " +

				"WHERE " +
					"ss.sales_details_no IS NULL " +
					"AND ss.ha_user_id = /*haUserId*/ " +	// 施術担当者ID
					"AND ss.allotment_rate <> 0 " +			// 配分率

					//コースチケット利用売上の条件
					"and " +
					"exists (select 1 from sales_course_tickets_details sctd " +
					"where " +
					"sctd.used_kbn = '1' " +
					"and ss.company_cd = sctd.company_cd " +
					"and ss.office_cd = sctd.used_office_cd " +
					"and ss.term_id = sctd.used_term_id " +
					"and ss.sales_no = sctd.used_sales_no " +
					"AND ss.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND ss.sales_round_no = sctd.sales_round_no) " +

				"GROUP BY ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
			") course " +
			"ON " +
				"course.company_cd = salkey.company_cd " +
				"AND course.office_cd = salkey.office_cd " +
				"AND course.term_id = salkey.sal_term_id " +
				"AND course.sales_no = salkey.sales_no " +

			//チャージチケット利用
			"LEFT JOIN( " +
				"SELECT " +
					"ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no, " +
					"COALESCE(SUM(ss.sale_proceeds_charge), 0) AS charge_sale_proceeds " +
				"FROM hmma02103_stask_sales_staff_temp ss " +
				"WHERE ss.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
				"AND ss.ha_user_id IS NOT NULL " +
				"AND ss.sale_proceeds_charge != 0 " +
				"AND ss.allotment_rate > 0 " +				// 配分率
				"GROUP BY ss.company_cd, ss.office_cd, ss.term_id, ss.sales_no " +
			") charge " +
			"ON charge.company_cd = salkey.company_cd " +
			"AND charge.office_cd = salkey.office_cd " +
			"AND charge.term_id = salkey.sal_term_id " +
			"AND charge.sales_no = salkey.sales_no " +

			//店販
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS sale_proceeds, " +				// 売上金額
					"COALESCE(SUM(staf.consumption_tax), 0) AS consumption_tax, " +				// 売上金額消費税
					"COALESCE(SUM(staf.sale_proceeds_cash), 0) AS sale_proceeds_cash, " +		// 売上金額[現金]
					"COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sale_proceeds_credit, " +		// 売上金額[クレジット]
					"COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sale_proceeds_ticket, " +		// 売上金額[金券]
					"COALESCE(SUM(staf.discount_goods), 0) AS discount_goods, " +				// 割引額
					"COALESCE(SUM(staf.discount_coupon_goods), 0) AS discount_coupon_goods " +				// クーポン割引額
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_details_temp sad " +
				"ON " +
					"sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
					"AND sal.company_cd = sad.company_cd " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
					"AND sal.sales_no = sad.sales_no " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp staf " +
				"ON " +
					"staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
					"AND staf.ha_user_id = /*haUserId*/ " +		// 施術担当者ID
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") store_sell " +
			"ON " +
				"store_sell.company_cd = salkey.company_cd " +
				"AND store_sell.office_cd = salkey.office_cd " +
				"AND store_sell.sal_term_id = salkey.sal_term_id " +
				"AND store_sell.sales_no = salkey.sales_no " +
			//社販
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_sale_proceeds),0) AS sale_proceeds, " +
					"COALESCE(SUM(sal.sal_consumption_tax),0) AS consumption_tax, " +
					"COALESCE(SUM(sal.sal_discount_all),0) AS discount, " +
					"COALESCE(SUM(sal.sal_sale_proceeds_cash), 0) AS sale_proceeds_cash, " +		// 売上金額[現金]
					"COALESCE(SUM(sal.sal_sale_proceeds_credit), 0) AS sale_proceeds_credit, " +		// 売上金額[クレジット]
					"COALESCE(SUM(sal.sal_sale_proceeds_ticket), 0) AS sale_proceeds_ticket, " +		// 売上金額[金券]
					"COALESCE(SUM(sal.sal_discount_all),0) <> 0 AS discount_countflg " +//割引客数カウントフラグ
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = true	" +		// 社販：true
					"AND sal.sal_ha_user_id = /*haUserId*/ " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"hmma02103_stask_sales_details_temp sad " +
						"WHERE " +
							"sad.company_cd = sal.company_cd " +
							"AND sad.sales_no = sal.sales_no " +
							"AND sad.office_cd = sal.office_cd " +
							"AND sad.sad_term_id = sal.sal_term_id " +
					") " +
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") company_sales " +
			"ON " +
				"company_sales.company_cd = salkey.company_cd " +
				"AND company_sales.office_cd = salkey.office_cd " +
				"AND company_sales.sal_term_id = salkey.sal_term_id " +
				"AND company_sales.sales_no = salkey.sales_no " +
			//技術（チケット含まない）
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(CASE WHEN " +
						"COALESCE(rs.nominate_flg, false) " +//指名
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds - staf.sale_proceeds_charge ELSE 0 END), 0) AS nominate_tech_sales, " +		//指名技術売上
					"COALESCE(SUM(CASE WHEN " +
						"COALESCE(rs.nominate_flg, false) " +//指名
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.consumption_tax ELSE 0 END), 0) AS nominate_tech_salestax, " +								//指名技術消費税
					"COALESCE(SUM(CASE WHEN " +
						"COALESCE(rs.nominate_flg, false) " +//指名
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds_cash ELSE 0 END), 0) AS nominate_tech_salescash, " +							//指名技術売上(現金)
					"COALESCE(SUM(CASE WHEN " +
						"COALESCE(rs.nominate_flg, false) " +//指名
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds_credit ELSE 0 END), 0) AS nominate_tech_salescredit, " +						//指名技術売上(クレジット)
					"COALESCE(SUM(CASE WHEN " +
						"COALESCE(rs.nominate_flg, false) " +//指名
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds_ticket ELSE 0 END), 0) AS nominate_tech_salesticket, " +						//指名技術売上(金券)
					"COALESCE(SUM(CASE WHEN " +
						"COALESCE(rs.nominate_flg, false) " +//指名
					"THEN 1 ELSE 0 END), 0) > 0 AS nominate_tech_countflg, " +												//指名技術客数カウントフラグ ※指名料、入会金、解約料の売上も含まれる(帳票区分を指定しない)
					"COALESCE(SUM(CASE WHEN " +
						"NOT COALESCE(rs.nominate_flg, false) " +//フリー
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds - staf.sale_proceeds_charge ELSE 0 END), 0) AS free_tech_sales, " +			//フリー技術売上
					"COALESCE(SUM(CASE WHEN " +
						"NOT COALESCE(rs.nominate_flg, false) " +//フリー
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.consumption_tax ELSE 0 END), 0) AS free_tech_salestax, " +									//フリー技術消費税
					"COALESCE(SUM(CASE WHEN " +
						"NOT COALESCE(rs.nominate_flg, false) " +//フリー
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds_cash ELSE 0 END), 0) AS free_tech_salescash, " +								//フリー技術売上(現金)
					"COALESCE(SUM(CASE WHEN " +
						"NOT COALESCE(rs.nominate_flg, false) " +//フリー
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds_credit ELSE 0 END), 0) AS free_tech_salescredit, " +							//フリー技術売上(クレジット)
					"COALESCE(SUM(CASE WHEN " +
						"NOT COALESCE(rs.nominate_flg, false) " +//フリー
						"AND gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_OTHER + "' " +// 帳票区分：0(その他)
					"THEN staf.sale_proceeds_ticket ELSE 0 END), 0) AS free_tech_salesticket, " +							//フリー技術売上(金券)
					"COALESCE(SUM(CASE WHEN " +
						"NOT COALESCE(rs.nominate_flg, false) " +//フリー
					"THEN 1 ELSE 0 END), 0) > 0 AS free_tech_countflg, " +													//フリー技術客数カウントフラグ ※指名料、入会金、解約料の売上も含まれる(帳票区分を指定しない)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +// 帳票区分：1(指名料)
					"THEN staf.sale_proceeds - staf.sale_proceeds_charge ELSE 0 END), 0) AS nominatefee_sales, " +			//指名料売上
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +// 帳票区分：1(指名料)
					"THEN staf.consumption_tax ELSE 0 END), 0) AS nominatefee_salestax, " +									//指名料売上消費税
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +// 帳票区分：1(指名料)
					"THEN staf.sale_proceeds_cash ELSE 0 END), 0) AS nominatefee_salescash, " +								//指名料売上(現金)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +// 帳票区分：1(指名料)
					"THEN staf.sale_proceeds_credit ELSE 0 END), 0) AS nominatefee_salescredit, " +							//指名料売上(クレジット)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_NOMINATE_FEE + "' " +// 帳票区分：1(指名料)
					"THEN staf.sale_proceeds_ticket ELSE 0 END), 0) AS nominatefee_salesticket, " +							//指名料売上(金券)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +// 帳票区分：2(入会金)
					"THEN staf.sale_proceeds - staf.sale_proceeds_charge ELSE 0 END), 0) AS entrancefee_sales, " +			//入会金売上
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +// 帳票区分：2(入会金)
					"THEN staf.consumption_tax ELSE 0 END), 0) AS entrancefee_salestax, " +									//入会金売上消費税
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +// 帳票区分：2(入会金)
					"THEN staf.sale_proceeds_cash ELSE 0 END), 0) AS entrancefee_salescash, " +								//入会金売上(現金)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +// 帳票区分：2(入会金)
					"THEN staf.sale_proceeds_credit ELSE 0 END), 0) AS entrancefee_salescredit, " +							//入会金売上(クレジット)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_ENTRANCE_FEE + "' " +// 帳票区分：2(入会金)
					"THEN staf.sale_proceeds_ticket ELSE 0 END), 0) AS entrancefee_salesticket, " +							//入会金売上(金券)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +// 帳票区分：3(解約料)
					"THEN staf.sale_proceeds - staf.sale_proceeds_charge ELSE 0 END), 0) AS cancellationfee_sales, " +		//解約料売上
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +// 帳票区分：3(解約料)
					"THEN staf.consumption_tax ELSE 0 END), 0) AS cancellationfee_salestax, " +								//解約料売上消費税
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +// 帳票区分：3(解約料)
					"THEN staf.sale_proceeds_cash ELSE 0 END), 0) AS cancellationfee_salescash, " +							//解約料売上(現金)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +// 帳票区分：3(解約料)
					"THEN staf.sale_proceeds_credit ELSE 0 END), 0) AS cancellationfee_salescredit, " +						//解約料売上(クレジット)
					"COALESCE(SUM(CASE WHEN " +
						"gop.gds_report_kbn = '" + HmConst.GDS_REPORT_KBN_CANCELLATION_FEE + "' " +// 帳票区分：3(解約料)
					"THEN staf.sale_proceeds_ticket ELSE 0 END), 0) AS cancellationfee_salesticket, " +						//解約料売上(金券)
					"COALESCE(SUM(staf.discount_goods),0) AS discount_goods, " +//技術割引
					"COALESCE(SUM(staf.discount_coupon_goods),0) AS discount_coupon_goods " +//技術クーポン割引
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_details_temp sad " +
				"ON " +
					"sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.company_cd = sal.company_cd " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +
				"INNER JOIN " +
					"hmma02103_stask_goods_of_period_temp gop " +
				"ON " +
					"gop.company_cd = sal.company_cd " +
					"AND gop.gds_goods_id = sad.sad_goods_id " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp staf " +
				"ON " +
					"staf.ha_user_id = /*haUserID*/ " +
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
					"AND staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_temp rv " +
				"ON " +
					"rv.company_cd = staf.company_cd " +
					"AND rv.sal_office_cd = staf.office_cd " +
					"AND rv.sal_term_id = staf.term_id " +
					"AND rv.sales_no = staf.sales_no " +
				"LEFT JOIN " +
					"hmma02103_stask_reservation_staff_temp rs " +
				"ON " +
					"rs.company_cd = rv.company_cd " +
					"AND rs.office_cd = rv.office_cd " +
					"AND rs.term_id = rv.term_id " +
					"AND rs.reservation_cd = rv.reservation_cd " +
					"AND rs.ha_user_id = staf.ha_user_id " +
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") tech " +
			"ON " +
				"tech.company_cd = salkey.company_cd " +
				"AND tech.office_cd = salkey.office_cd " +
				"AND tech.sal_term_id = salkey.sal_term_id " +
				"AND tech.sales_no = salkey.sales_no " +
			//チケット売上
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(staf.sale_proceeds - staf.sale_proceeds_charge), 0) AS sale_proceeds, " +				// 売上金額
					"COALESCE(SUM(staf.consumption_tax), 0) AS consumption_tax, " +				// 売上金額消費税
					"COALESCE(SUM(staf.sale_proceeds_cash), 0) AS sale_proceeds_cash, " +		//売上金額[現金]
					"COALESCE(SUM(staf.sale_proceeds_credit), 0) AS sale_proceeds_credit, " +	//売上金額[クレジット]
					"COALESCE(SUM(staf.sale_proceeds_ticket), 0) AS sale_proceeds_ticket, " +	//売上金額[金券]
					"COALESCE(SUM(staf.discount_goods), 0) AS discount_goods, " +	//割引額
					"COALESCE(SUM(staf.discount_coupon_goods), 0) AS discount_coupon_goods " +	//クーポン割引額
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_details_temp sad " +
				"ON " +
					"sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
					"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
					"AND sad.company_cd = sal.company_cd " +
					"AND sad.office_cd = sal.office_cd " +
					"AND sad.sad_term_id = sal.sal_term_id " +
					"AND sad.sales_no = sal.sales_no " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp staf " +
				"ON " +
					"staf.ha_user_id = /*haUserID*/ " +		// 施術担当者ID
					"AND staf.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND staf.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
					"AND staf.company_cd = sal.company_cd " +
					"AND staf.office_cd = sal.office_cd " +
					"AND staf.term_id = sal.sal_term_id " +
					"AND staf.sales_no = sal.sales_no " +
					"AND staf.sales_details_no = sad.sales_details_no " +
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") total_sales_ticket " +
			"ON " +
				"total_sales_ticket.company_cd = salkey.company_cd " +
				"AND total_sales_ticket.office_cd = salkey.office_cd " +
				"AND total_sales_ticket.sal_term_id = salkey.sal_term_id " +
				"AND total_sales_ticket.sales_no = salkey.sales_no " +
			//総時間
			"LEFT JOIN( " +
				"SELECT " +
					"s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, " +
					"CAST(SUM(EXTRACT(EPOCH FROM r.stay_time)/60) AS integer) AS total  " +
				"FROM " +
					"hmma02103_stask_sales_temp s " +
				"INNER JOIN " +
					"hmma02103_stask_reservation_temp r " +
				"ON " +
					"r.tantou_id = /*haUserId*/  " +
					"AND r.accept_flg = true " +
					"AND r.account_flg = true " +
					"AND r.company_cd = s.company_cd " +
					"AND r.sal_office_cd = s.office_cd " +
					"AND r.sal_term_id = s.sal_term_id " +
					"AND r.sales_no = s.sales_no " +
				"GROUP BY s.company_cd, s.office_cd, s.sal_term_id, s.sales_no " +
			") total_stay_time " +
			"ON " +
				"total_stay_time.company_cd = salkey.company_cd " +
				"AND total_stay_time.office_cd = salkey.office_cd " +
				"AND total_stay_time.sal_term_id = salkey.sal_term_id " +
				"AND total_stay_time.sales_no = salkey.sales_no " +
			//目安時間
			"LEFT JOIN( " +
				"SELECT " +
					"s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, " +
					"CAST(SUM(EXTRACT(EPOCH FROM CAST(sd.sad_working_mins AS timestamp with time zone))/60 * COALESCE(abs(sd.sad_amount))) as integer) AS total " +
				"FROM " +
					"hmma02103_stask_sales_temp s " +
				"INNER JOIN " +
					" hmma02103_stask_sales_details_temp sd " +
				"ON " +
					"s.company_cd = sd.company_cd " +
					"AND s.office_cd = sd.office_cd " +
					"AND s.sal_term_id = sd.sad_term_id " +
					"AND s.sales_no = sd.sales_no " +
					"AND sd.sales_goods_tantou_id = /*haUserId*/ " +
				"WHERE " +
					"EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"hmma02103_stask_reservation_temp r " +
						"WHERE " +
							" r.account_flg = true " +
							"AND r.account_flg = true " +
							"AND r.company_cd = s.company_cd " +
							"AND r.sal_office_cd = s.office_cd " +
							"AND r.sal_term_id = s.sal_term_id " +
							"AND r.sales_no = s.sales_no " +
					") " +
				"GROUP BY s.company_cd, s.office_cd, s.sal_term_id, s.sales_no " +
			") standard_stay_time1 " +
			"ON " +
				"standard_stay_time1.company_cd = salkey.company_cd " +
				"AND standard_stay_time1.office_cd = salkey.office_cd " +
				"AND standard_stay_time1.sal_term_id = salkey.sal_term_id " +
				"AND standard_stay_time1.sales_no = salkey.sales_no " +
			"LEFT JOIN( " +
				"SELECT " +
					"s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, " +
					"CAST(SUM(EXTRACT(EPOCH FROM CAST(sctd.working_mins AS timestamp with time zone))/60) AS integer) AS total " +
				"FROM " +
					"hmma02103_stask_sales_temp s " +
				"INNER JOIN " +
					"sales_course_tickets_details sctd " +
				"ON " +
					"s.company_cd = sctd.company_cd " +
					"AND s.office_cd = sctd.used_office_cd " +
					"AND s.sal_term_id = sctd.used_term_id " +
					"AND s.sales_no = sctd.used_sales_no " +
					"AND EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"sales_course_tickets sct " +
						"WHERE " +
							"sct.company_cd = sctd.company_cd " +
							"AND sct.office_cd = sctd.office_cd " +
							"AND sct.term_id = sctd.term_id " +
							"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
							"AND sct.delete_flag = false " +
					") " +
				"WHERE " +
					"EXISTS( " +
						"SELECT " +
							"* " +
						"FROM " +
							"hmma02103_stask_reservation_temp r " +
						"WHERE " +
							"r.tantou_id = /*haUserId*/  " +
							"AND r.accept_flg = true " +
							"AND r.account_flg = true " +
							"AND r.company_cd = s.company_cd " +
							"AND r.sal_office_cd = s.office_cd  " +
							"AND r.sal_term_id = s.sal_term_id  " +
							"AND r.sales_no = s.sales_no  " +
					") " +
				"GROUP BY s.company_cd, s.office_cd, s.sal_term_id, s.sales_no " +
			") standard_stay_time2 " +
			"ON " +
				"standard_stay_time2.company_cd = salkey.company_cd " +
				"AND standard_stay_time2.office_cd = salkey.office_cd " +
				"AND standard_stay_time2.sal_term_id = salkey.sal_term_id " +
				"AND standard_stay_time2.sales_no = salkey.sales_no " +
			//スコア合計
			"LEFT JOIN( " +
				"SELECT " +
					"s.company_cd, s.office_cd, s.sal_term_id, s.sales_no, " +
					"SUM(ss.work_point) AS total " +
				"FROM " +
					"hmma02103_stask_sales_temp s " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp ss " +
				"ON " +
					"ss.ha_user_id = /*haUserId*/ " +
					"AND s.company_cd = ss.company_cd " +
					"AND s.office_cd = ss.office_cd " +
					"AND s.sal_term_id = ss.term_id " +
					"AND s.sales_no = ss.sales_no " +
				"GROUP BY s.company_cd, s.office_cd, s.sal_term_id, s.sales_no " +
			") work_point_total " +
			"ON " +
				"work_point_total.company_cd = salkey.company_cd " +
				"AND work_point_total.office_cd = salkey.office_cd " +
				"AND work_point_total.sal_term_id = salkey.sal_term_id " +
				"AND work_point_total.sales_no = salkey.sales_no " +
			//主担当者数
			"LEFT JOIN " +
				"hmma02103_stask_reservation_temp main_tantou " +
			"ON " +
				"main_tantou.tantou_id = /*haUserId*/  " +
				"AND main_tantou.company_cd = salkey.company_cd " +
				"AND main_tantou.sal_office_cd = salkey.office_cd " +
				"AND main_tantou.sal_term_id = salkey.sal_term_id " +
				"AND main_tantou.sales_no = salkey.sales_no " +
			//指名客数
			"LEFT JOIN " +
				"(SELECT rs.*, r.sal_office_cd, r.sal_term_id, r.sales_no FROM hmma02103_stask_reservation_temp r " +
					"INNER JOIN hmma02103_stask_reservation_staff_temp rs " +
					"ON r.company_cd = rs.company_cd " +
					"AND r.office_cd = rs.office_cd " +
					"AND r.term_id = rs.term_id " +
					"AND r.reservation_cd = rs.reservation_cd " +
					"AND rs.ha_user_id = /*haUserId*/ ) shimei_kyakusuu " +
			"ON " +
				"shimei_kyakusuu.ha_user_id = /*haUserId*/  " +
 				"AND shimei_kyakusuu.company_cd = salkey.company_cd " +
				"AND shimei_kyakusuu.sal_office_cd = salkey.office_cd " +
				"AND shimei_kyakusuu.sal_term_id = salkey.sal_term_id " +
				"AND shimei_kyakusuu.sales_no = salkey.sales_no " +
			// 男性売上
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds, " +
					"COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp ss " +
				"ON " +
					"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"INNER JOIN " +
					"kokyaku k " +
				"ON " +
					"sal.company_cd = k.company_cd " +
					"AND sal.sal_kaiin_no = k.kya_kaiin_no " +
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND k.kya_sex = '" + HmConst.SEX_MAN + "' " +	// 男性
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") man_sales " +
			"ON " +
				"salkey.company_cd = man_sales.company_cd " +
				"AND salkey.office_cd = man_sales.office_cd " +
				"AND salkey.sal_term_id = man_sales.sal_term_id " +
				"AND salkey.sales_no = man_sales.sales_no " +
			// 女性売上
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds, " +
					"COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp ss " +
				"ON " +
					"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"INNER JOIN " +
					"kokyaku k " +
				"ON " +
					"sal.company_cd = k.company_cd " +
					"AND sal.sal_kaiin_no = k.kya_kaiin_no " +
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND k.kya_sex = '" + HmConst.SEX_WOMAN + "' " +	// 女性
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") woman_sales " +
			"ON " +
				"salkey.company_cd = woman_sales.company_cd " +
				"AND salkey.office_cd = woman_sales.office_cd " +
				"AND salkey.sal_term_id = woman_sales.sal_term_id " +
				"AND salkey.sales_no = woman_sales.sales_no " +
			// 性別不明客売上
			"LEFT JOIN( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds, " +
					"COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_staff_temp ss " +
				"ON " +
					"ss.company_cd = sal.company_cd " +
					"AND ss.office_cd = sal.office_cd " +
					"AND ss.term_id = sal.sal_term_id " +
					"AND ss.sales_no = sal.sales_no " +
					"AND ss.ha_user_id = /*haUserId*/ " +
					"AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
					"AND ss.sales_details_no IS NOT NULL " +	//コースチケット利用分は除く
				"INNER JOIN " +
					"kokyaku k " +
				"ON " +
					"sal.company_cd = k.company_cd " +
					"AND sal.sal_kaiin_no = k.kya_kaiin_no " +
				"WHERE " +
					"sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sal.sal_company_sales_flag = false	" +		// 社販：false
					"AND (NOT k.kya_sex IN ('" + HmConst.SEX_MAN + "','" + HmConst.SEX_WOMAN + "') OR k.kya_sex IS NULL) " +	// 男性,女性以外
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") other_man_sales " +
			"ON " +
				"salkey.company_cd = other_man_sales.company_cd " +
				"AND salkey.office_cd = other_man_sales.office_cd " +
				"AND salkey.sal_term_id = other_man_sales.sal_term_id " +
				"AND salkey.sales_no = other_man_sales.sales_no " +
			"WHERE " +
				"salkey.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"")
	@Arguments({"haUserId"})
	public SalesStaffDailySummaryDto selectSalesStaffDailySummary(String haUserId);

	/**
	 * 来店数毎の売上を取得する
	 * @param companycd
	 * @param officeCd
	 * @param haUserId
	 * @param openDate
	 * @return
	 */
	@Sql("SELECT " +
			"COALESCE(SUM(new_custom_sales.sale_proceeds), 0) AS visit_first_sales " +//新規客売上
			",COALESCE(SUM(CASE WHEN new_custom_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS visit_first_count " +
			",COALESCE(SUM(new_custom_sales.consumption_tax), 0) AS visit_first_sales_tax " +//新規客売上消費税
			",COALESCE(SUM(second_custom_sales.sale_proceeds), 0) AS visit_second_sales " +//再来客売上
			",COALESCE(SUM(CASE WHEN second_custom_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS visit_second_count " +
			",COALESCE(SUM(second_custom_sales.consumption_tax), 0) AS visit_second_sales_tax " +//再来客売上消費税
			",COALESCE(SUM(fix_custom_sales.sale_proceeds), 0) AS visit_fix_sales " +//固定客売上
			",COALESCE(SUM(CASE WHEN fix_custom_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS visit_fix_count " +
			",COALESCE(SUM(fix_custom_sales.consumption_tax), 0) AS visit_fix_sales_tax " +//固定客売上消費税
			",COALESCE(SUM(silence_custom_sales.sale_proceeds), 0) AS visit_silence_sales " +//ごぶさた客売上
			",COALESCE(SUM(CASE WHEN silence_custom_sales.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS visit_silence_count " +
			",COALESCE(SUM(silence_custom_sales.consumption_tax), 0) AS visit_silence_sales_tax " +//ごぶさた客売上消費税
			"FROM " +
			"hmma02103_stask_sales_temp salkey " +
			// 新規客売上
			"LEFT JOIN ( " +
				" SELECT " +
				"   s.company_cd " +
				"  ,s.office_cd " +
				"  ,s.sal_term_id " +
				"  ,s.sales_no " +
				"  ,COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds " +
				"  ,COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				" FROM " +
				"  hmma02103_stask_sales_temp s " +
				" INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				" ON ss.company_cd = /*companyCd*/ " +
				" AND ss.company_cd = s.company_cd " +
				" AND ss.office_cd = s.office_cd " +
				" AND ss.term_id = s.sal_term_id " +
				" AND ss.sales_no = s.sales_no " +
				" AND ss.ha_user_id = /*haUserId*/ " +
				" AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				" AND NOT ss.sales_details_no IS NULL " +
				" WHERE " +
				"  s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く+
				" AND s.sal_company_sales_flag = false " + // 社販は除く
				" AND EXISTS ( " +
				" 	SELECT 'X' FROM " +
				" 	( " +
				" 		SELECT " +
				" 		  * " +
				" 		FROM hmma02103_stask_sal_head_count_temp " +
				" 		WHERE " +
				" 		  sal_head_count = 1 " +
				" 	) raiten " +
				" 	WHERE s.company_cd = raiten.company_cd " +
				" 	AND s.office_cd = raiten.office_cd " +
				" 	AND s.sal_kaiin_no = raiten.sal_kaiin_no " +
				" ) " +
				" GROUP BY s.company_cd,s.office_cd,s.sal_term_id,s.sales_no " +
			") new_custom_sales " +
			"ON " +
				"salkey.company_cd = new_custom_sales.company_cd " +
				"AND salkey.office_cd = new_custom_sales.office_cd " +
				"AND salkey.sal_term_id = new_custom_sales.sal_term_id " +
				"AND salkey.sales_no = new_custom_sales.sales_no " +
			// 再来客売上
			"LEFT JOIN ( " +
				" SELECT " +
				"   s.company_cd " +
				"  ,s.office_cd " +
				"  ,s.sal_term_id " +
				"  ,s.sales_no " +
				"  ,COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds " +
				"  ,COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				" FROM " +
				"  hmma02103_stask_sales_temp s " +
				" INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				" ON ss.company_cd = /*companyCd*/ " +
				" AND ss.company_cd = s.company_cd " +
				" AND ss.office_cd = s.office_cd " +
				" AND ss.term_id = s.sal_term_id " +
				" AND ss.sales_no = s.sales_no " +
				" AND ss.ha_user_id = /*haUserId*/ " +
				" AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				" AND NOT ss.sales_details_no IS NULL " +
				" WHERE " +
				"  s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く+
				" AND s.sal_company_sales_flag = false " + // 社販は除く
				" AND EXISTS ( " +
				" 	SELECT 'X' FROM " +
				" 	( " +
				" 		SELECT " +
				" 		  * " +
				" 		FROM hmma02103_stask_sal_head_count_temp " +
				" 		WHERE " +
				" 		  sal_head_count = 2 " +
				" 	) raiten " +
				" 	WHERE s.company_cd = raiten.company_cd " +
				" 	AND s.office_cd = raiten.office_cd " +
				" 	AND s.sal_kaiin_no = raiten.sal_kaiin_no " +
				" ) " +
				" GROUP BY s.company_cd,s.office_cd,s.sal_term_id,s.sales_no " +
			") second_custom_sales " +
			"ON " +
				"salkey.company_cd = second_custom_sales.company_cd " +
				"AND salkey.office_cd = second_custom_sales.office_cd " +
				"AND salkey.sal_term_id = second_custom_sales.sal_term_id " +
				"AND salkey.sales_no = second_custom_sales.sales_no " +
			// 固定客
			"LEFT JOIN ( " +
				" SELECT " +
				"   s.company_cd " +
				"  ,s.office_cd " +
				"  ,s.sal_term_id " +
				"  ,s.sales_no " +
				"  ,COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds " +
				"  ,COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				" FROM " +
				"  hmma02103_stask_sales_temp s " +
				" INNER JOIN hmma02103_stask_sales_staff_temp ss " +
				" ON ss.company_cd = /*companyCd*/ " +
				" AND ss.company_cd = s.company_cd " +
				" AND ss.office_cd = s.office_cd " +
				" AND ss.term_id = s.sal_term_id " +
				" AND ss.sales_no = s.sales_no " +
				" AND ss.ha_user_id = /*haUserId*/ " +
				" AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				" AND NOT ss.sales_details_no IS NULL " +
				" WHERE " +
				"  to_char(s.sal_open_date,'yyyyMMdd') = /*openDate*/ " +
				" AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く+
				" AND s.sal_company_sales_flag = false " +	//社販は除く
				" AND EXISTS ( " +
				" 	SELECT 'X' FROM " +
				" 	( " +
				" 		SELECT " +
				" 		  * " +
				" 		FROM hmma02103_stask_sal_head_count_temp cnt " +
				" 		WHERE " +
				" 		  sal_head_count > 2 " +
				" 	) raiten " +
				" 	WHERE s.company_cd = raiten.company_cd " +
				" 	AND s.office_cd = raiten.office_cd " +
				" 	AND s.sal_kaiin_no = raiten.sal_kaiin_no " +
				" ) " +
				" AND NOT EXISTS ( " +
				" 	SELECT 'X' FROM hmma02103_stask_sal_head_count_temp tmp " +
				" 	WHERE tmp.company_cd = /*companyCd*/ " +
				" 	AND tmp.office_cd = /*officeCd*/ " +
				" 	AND tmp.ichinenmae_flg " +
				" 	AND NOT tmp.kako1nen_flag " +
				" 	AND s.company_cd = tmp.company_cd " +
				" 	AND s.office_cd = tmp.office_cd " +
				" 	AND s.sal_kaiin_no = tmp.sal_kaiin_no " +
				" ) " +
				" GROUP BY s.company_cd,s.office_cd,s.sal_term_id,s.sales_no " +
			") fix_custom_sales " +
			"ON " +
				"salkey.company_cd = fix_custom_sales.company_cd " +
				"AND salkey.office_cd = fix_custom_sales.office_cd " +
				"AND salkey.sal_term_id = fix_custom_sales.sal_term_id " +
				"AND salkey.sales_no = fix_custom_sales.sales_no " +
			// ごぶさた客
			"LEFT JOIN ( " +
				" SELECT " +
				"   s.company_cd " +
				"  ,s.office_cd " +
				"  ,s.sal_term_id " +
				"  ,s.sales_no " +
				"  ,COALESCE(SUM(ss.sale_proceeds - ss.sale_proceeds_charge),0) AS sale_proceeds " +
				"  ,COALESCE(SUM(ss.consumption_tax), 0) AS consumption_tax " +
				" FROM hmma02103_stask_sales_temp s " +
				" INNER JOIN hmma02103_stask_sales_staff_temp ss "+
				" ON ss.company_cd = /*companyCd*/ " +
				" AND ss.company_cd = s.company_cd " +
				" AND ss.office_cd = s.office_cd " +
				" AND ss.term_id = s.sal_term_id " +
				" AND ss.sales_no = s.sales_no " +
				" AND ss.ha_user_id = /*haUserId*/ " +
				" AND ss.use_kbn = '" + HmConst.USE_KBN_SALE + "' " + //コースチケット利用分は除く
				" AND NOT ss.sales_details_no IS NULL " +
				" WHERE to_char(s.sal_open_date,'yyyyMMdd') = /*openDate*/ " +
				" AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く+
				" AND s.sal_company_sales_flag = false " +	// 社販は除く
				" AND EXISTS ( " +
				" 	SELECT 'X' FROM hmma02103_stask_sal_head_count_temp tmp " +
				" 	WHERE tmp.company_cd = /*companyCd*/ " +
				" 	AND tmp.office_cd = /*officeCd*/ " +
				" 	AND tmp.ichinenmae_flg " +
				" 	AND NOT tmp.kako1nen_flag " +
				" 	AND s.company_cd = tmp.company_cd " +
				" 	AND s.office_cd = tmp.office_cd " +
				" 	AND s.sal_kaiin_no = tmp.sal_kaiin_no " +
				" ) " +
				" GROUP BY s.company_cd,s.office_cd,s.sal_term_id,s.sales_no " +
			") silence_custom_sales " +
			"ON " +
				"salkey.company_cd = silence_custom_sales.company_cd " +
				"AND salkey.office_cd = silence_custom_sales.office_cd " +
				"AND salkey.sal_term_id = silence_custom_sales.sal_term_id " +
				"AND salkey.sales_no = silence_custom_sales.sales_no " +
			"WHERE " +
				"salkey.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"")
	@Arguments({"companycd", "officeCd", "haUserId", "openDate"})
	public SalesStaffDailySummaryDto selectSalesStaffDailySummaryHeadCount(Integer companycd, Integer officeCd, String haUserId, String openDate);

}
