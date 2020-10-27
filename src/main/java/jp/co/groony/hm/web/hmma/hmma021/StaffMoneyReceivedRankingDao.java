/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * スタッフ別入金ランキングDAO
 *
 * @author ikemoto
 *
 */
@S2Dao(bean=StaffMoneyReceivedRankingDto.class)
public interface StaffMoneyReceivedRankingDao {

	/**
	 * スタッフごと入金金額、契約金額、施術金額の取得
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 * @param minContractDate
	 *
	 * @return
	 */
	@Sql(
        "select " +
        "hu.company_cd as company_cd, " +
        "hu.ha_user_id as ha_user_id, " +
        "hu.ha_user_name as ha_user_name, " +
        "hu.tenpo_group_no as tenpo_group_no, " +
        "tg.tenpo_group_name as tenpo_group_name, " +

        //入金
        //売掛金を除く当月売上 + 当月掛け支払い (POSで登録した掛け) + 当月掛け支払い (インポート掛け)
        //	+ 売掛残が有るチケット解約での返金額 + インポートされたコースチケットの解約で発生した返金額
        //	+ インポートされたチャージチケットの解約で発生した返金額
        "(COALESCE(proc.sale_proceeds_minus_receivable, 0) + COALESCE(hps.paid_all, 0) + COALESCE(hpi.paid_all, 0) " +
        "	+ COALESCE(cancel_hps.cancel_all, 0) + COALESCE(cancel_course.cancel_sale_proceeds, 0) " +
        "	+ COALESCE(cancel_charge.cancel_sale_proceeds, 0)) as total_sale_proceeds_receive_summary, " +
        //入金順位
        "rank() over (order by (COALESCE(proc.sale_proceeds_minus_receivable, 0) + COALESCE(hps.paid_all, 0) + COALESCE(hpi.paid_all, 0) " +
        "	+ COALESCE(cancel_hps.cancel_all, 0) + COALESCE(cancel_course.cancel_sale_proceeds, 0) " +
        "	+ COALESCE(cancel_charge.cancel_sale_proceeds, 0)) desc) as saleProceedsRanking, " +
        //当月入金
        "(COALESCE(proc.sale_proceeds_minus_receivable, 0) + COALESCE(hps.paid_this_month_sales, 0) " +
        "	+ COALESCE(hpi.paid_this_month_sales, 0) + COALESCE(cancel_hps.cancel_all, 0) " +
        "	+ COALESCE(cancel_course.cancel_sale_proceeds, 0) + COALESCE(cancel_charge.cancel_sale_proceeds, 0)) " +
        "	as total_sale_proceeds_receive, " +
        //当月入金率(当月入金 /当月契約 * 100)
        "case when COALESCE(contract.sale_proceeds, 0) != 0 then " +
        "	round((COALESCE(proc.sale_proceeds_minus_receivable, 0) + COALESCE(hps.paid_this_month_sales, 0) " +
        "	+ COALESCE(hpi.paid_this_month_sales, 0) + COALESCE(cancel_hps.cancel_all, 0) " +
        "	+ COALESCE(cancel_course.cancel_sale_proceeds, 0) + COALESCE(cancel_charge.cancel_sale_proceeds, 0))::numeric*100" +
        "	/COALESCE(contract.sale_proceeds, 0), 0) else 0 end as sale_proceeds_ratio, " +
        //当月契約
        "COALESCE(contract.sale_proceeds, 0) as total_sale_proceeds, " +
        //当月施術
        "COALESCE(tickets.used_course_tickets_sales, 0) as used_course_tickets_sales " +
        "from " +
        //スタッフ
        "hansoku_user hu " +
        "left outer join tenpo_group tg " +
        "on (hu.company_cd = tg.company_cd and hu.tenpo_group_no= tg.tenpo_group_no) " +

        //■当月契約（担当者月報の総売上と同じ値）
        "left outer join " +
		"(SELECT " +
		"	sas.company_cd, sas.ha_user_id " +
		"	,COALESCE(SUM(sas.sale_proceeds - sas.sale_proceeds_charge),0) AS sale_proceeds " +
		"FROM " +
		"	temp_sal_this_mounth sal " +
		"INNER JOIN sales_staff sas " +
		"	ON sas.company_cd = sal.company_cd " +
		"	AND sas.office_cd = sal.office_cd " +
		"	AND sas.term_id = sal.sal_term_id " +
		"	AND sas.sales_no = sal.sales_no " +
		"	AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'" +
		"	AND sas.sales_details_no IS NOT NULL " +
		"WHERE " +
		"	sal.company_cd = /*companyCd*/ " +
		"	AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
		"	AND sal.sal_company_sales_flag = false " +
		"	AND to_char(sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ " +
		"	AND to_char(sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ " +
		"GROUP BY sas.company_cd, sas.ha_user_id " +
        ") as contract " +
        "on (hu.company_cd = contract.company_cd and hu.ha_user_id = contract.ha_user_id) " +

        //■売掛金を除く当月売上
        //------------------------------------------------------------
        "left outer join " +
        "(select " +
        "	company_cd, ha_user_id " +
        "	,SUM(sale_proceeds_minus_receivable) as sale_proceeds_minus_receivable " +
        "	FROM " +
        "	(" +
        	//・返品は含まない売上
        "	SELECT " +
        "	sas.company_cd, sas.ha_user_id " +
        "	,SUM(COALESCE(sas.sale_proceeds, 0) - COALESCE(sas.sale_proceeds_charge, 0) - COALESCE(sas.sale_proceeds_receivable, 0)) AS sale_proceeds_minus_receivable " +
        "	FROM " +
        "		 sales_staff sas" +

        "	INNER JOIN temp_sal_this_mounth sal " +
        "	ON sas.company_cd = sal.company_cd " +
        "	AND sas.office_cd = sal.office_cd " +
        "	AND sas.term_id = sal.sal_term_id " +
        "	AND sas.sales_no = sal.sales_no " +
        "	AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +	//利用区分:0販売(売上明細にデータが存在する)
        "	AND sas.sales_details_no IS NOT NULL " +
        "	WHERE " +
        "	sas.company_cd = /*companyCd*/ " +
        "	AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " +
        "	AND sal.sal_company_sales_flag = false " +
        "	AND to_char(sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ " +
        "	AND to_char(sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ " +
        "	AND sal.sal_returned_resheet_no = 0 " +
        "	AND sal.sal_returned_office_cd = 0 " +
        "	AND sal.sal_returned_term_id is null " +
        "	AND sal.sal_returned_open_date is null " +
        "	GROUP BY sas.company_cd, sas.ha_user_id " +

        "	UNION ALL " +

        	//・返品のみの売上
        "	SELECT " +
        "	sas.company_cd, sas.ha_user_id " +
        //"	,SUM(COALESCE(sas.sale_proceeds, 0) - COALESCE(sas.sale_proceeds_charge, 0) - COALESCE(sas.sale_proceeds_receivable, 0)) AS sale_proceeds_minus_receivable " +
        "	,SUM(COALESCE(sas.sale_proceeds, 0) - COALESCE(sas.sale_proceeds_charge, 0)) AS sale_proceeds_minus_receivable " +
        "	FROM sales_staff sas" +

        	//返品元の契約期限
        "	INNER JOIN ( " +
        "		select " +
        "			return_s.*, " +
        "			origin_s.sal_open_date as returned_open_date " +
        "		from sales return_s " +

        "		inner join sales origin_s " +
        "		on (return_s.company_cd = origin_s.company_cd " +
        "		and return_s.sal_returned_office_cd = origin_s.office_cd " +
        "		and return_s.sal_returned_term_id = origin_s.sal_term_id " +
        "		and return_s.sal_returned_resheet_no = origin_s.sales_no) " +

        "		where to_char(origin_s.sal_open_date, 'yyyymmdd') >= /*minContractDate*/ " +
        "	) as sal " +

        "	ON sas.company_cd = sal.company_cd " +
        "	AND sas.office_cd = sal.office_cd " +
        "	AND sas.term_id = sal.sal_term_id " +
        "	AND sas.sales_no = sal.sales_no " +
        "	AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +
        "	AND sas.sales_details_no IS NOT NULL	 " +
        "	WHERE " +
        "	sas.company_cd = /*companyCd*/ " +
        "	AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " +
        //売掛が残ってない返品が対象。売掛が残ってる返金は別（■売掛残が有るチケット解約での返金額）で取る
        "	AND sal.sal_receivable = 0 " +
        "	AND sal.sal_company_sales_flag = false " +
        "	AND to_char(sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ " +
        "	AND to_char(sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ " +
        "	GROUP BY sas.company_cd, sas.ha_user_id " +
        ") as s group by company_cd, ha_user_id " +
        ") as proc " +
        "on (hu.company_cd = proc.company_cd and hu.ha_user_id = proc.ha_user_id) " +
        //------------------------------------------------------------

        //■当月掛け支払い (POSで登録した掛け)
        //------------------------------------------------------------
        "left outer join " +
        "( " +
        "	SELECT " +
        "		sas.company_cd, sas.ha_user_id " +
        		//全ての当月掛け支払い（項目[入金]用）
        "		,SUM(hp.paid * COALESCE(sas.allotment_rate, 0)) as paid_all " +
        		//当月売上の当月掛け支払い（項目[当月入金]用）
        "		,SUM(case when to_char(sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ and to_char(sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ then (hp.paid * COALESCE(sas.allotment_rate, 0)) else 0 end) as paid_this_month_sales " +
        "	FROM " +
        "		sales_staff sas " +

        "	INNER JOIN sales sal " +
        "		ON sas.company_cd = sal.company_cd " +
        "		AND sas.office_cd = sal.office_cd " +
        "		AND sas.term_id = sal.sal_term_id " +
        "		AND sas.sales_no = sal.sales_no " +
        "		AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +
        "		AND sas.sales_details_no IS NOT NULL	 " +

        	//当月掛け支払い
        "	inner join " +
        "		(select " +
        "		hp.company_cd, hp.office_cd, hp.term_id, hp.sales_no, hp.sales_details_no, " +
        "		hpd.paid as paid " +
        "		from " +
        "		hire_purchase hp " +

        "		inner join " +
        "		(select " +
        "		company_cd, office_cd, term_id, sales_no, sales_details_no, " +
        "		COALESCE(receivable_cash, 0) + COALESCE(receivable_credit, 0) + COALESCE(receivable_ticket, 0) + COALESCE(receivable_remittance, 0) + COALESCE(receivable_transfer, 0) + COALESCE(receivable_change, 0) as paid " +
        "		from " +
        "		hire_purchase_details " +
        "		where " +
        "		company_cd = /*companyCd*/ " +
        "		and to_char(receivable_date, 'yyyymmdd') >= /*startDate*/ " +
        "		and to_char(receivable_date, 'yyyymmdd') <= /*endDate*/ " +
        "		and cancel_ticket_flag = false " +
        "		and delete_flg = false) as hpd " +

        "		on (hp.company_cd = hpd.company_cd and hp.office_cd = hpd.office_cd and hp.term_id = hpd.term_id " +
        "		and hp.sales_no = hpd.sales_no and hp.sales_details_no = hpd.sales_details_no) " +
        "		where " +
        "		hp.delete_flg = false) as hp " +

        "	on (sas.company_cd = hp.company_cd and sas.office_cd = hp.office_cd  " +
        "	and sas.term_id = hp.term_id and sas.sales_no = hp.sales_no and sas.sales_details_no = hp.sales_details_no) " +

        	//掛けの契約期限
        "	WHERE " +
        "		sas.company_cd = /*companyCd*/ " +
        "		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " +
        "		AND sal.sal_company_sales_flag = false " +
        "		AND to_char(sal.sal_open_date, 'yyyymmdd') >= /*minContractDate*/ " +

        "	group by sas.company_cd, sas.ha_user_id " +
        ") as hps " +
        "on (hu.company_cd = hps.company_cd and hu.ha_user_id = hps.ha_user_id) " +
        //------------------------------------------------------------

        //■当月掛け支払い (インポート掛け)
        //------------------------------------------------------------
        "left outer join " +
        "(" +
        "	select " +
        "	hp.company_cd as company_cd, hp.sales_goods_tantou_id as tantou_id, " +
        	//全ての当月掛け支払い（項目[入金]用）
        "	sum(hpd.paid) as paid_all, " +
        	//当月売上の当月掛け支払い（項目[当月入金]用）
        "	SUM(case when to_char(hp.handsel_date, 'yyyymmdd') >= /*startDate*/ and to_char(hp.handsel_date, 'yyyymmdd') <= /*endDate*/ then (hpd.paid) else 0 end) as paid_this_month_sales " +
        "	from " +
        "	hire_purchase_import hp " +

        	//当月掛け支払い
        "	inner join " +
        "	(select " +
        "	company_cd, office_cd, hire_purchase_import_no, " +
        "	COALESCE(receivable_cash, 0) + COALESCE(receivable_credit, 0) + COALESCE(receivable_ticket, 0) + COALESCE(receivable_remittance, 0) + COALESCE(receivable_transfer, 0) + COALESCE(receivable_change, 0) as paid " +
        "	from " +
        "	hire_purchase_import_details " +
        "	where " +
        "	company_cd = /*companyCd*/ " +
        "	and to_char(receivable_date, 'yyyymmdd') >= /*startDate*/ " +
        "	and to_char(receivable_date, 'yyyymmdd') <= /*endDate*/ " +
        "	and cancel_ticket_flag = false " +
        "	and delete_flg = false) as hpd " +

        "	on (hp.company_cd = hpd.company_cd and hp.office_cd = hpd.office_cd and hp.hire_purchase_import_no = hpd.hire_purchase_import_no) " +

        	//掛けの契約期限
        "	where " +
        "	hp.company_cd = /*companyCd*/ " +
        "	and hp.delete_flg = false " +
        "	and to_char(hp.handsel_date, 'yyyymmdd') >= /*minContractDate*/ " +

        "	group by hp.company_cd, hp.sales_goods_tantou_id " +
        ") as hpi " +
        "on (hu.company_cd = hpi.company_cd and hu.ha_user_id = hpi.tantou_id) " +
        //------------------------------------------------------------

        //■売掛残が有るチケット解約での返金額 (POSで登録した掛け)
        //例：10万掛売り→7万掛支払い→5万使用→解約で2万返金
        //この場合、hire_purchase_detailsに3万（チケット解約フラグtrue）、sales_staffに-5万（sale_proceeds_receivableにも-5万）
        //できるので、3万 + -5万 = -2万を返金額とする
        //------------------------------------------------------------
        "left outer join " +
        "( " +
        "	SELECT " +
        "		sas.company_cd, sas.ha_user_id " +
        		//全ての当月掛け支払い（項目[入金]用）
        "		,SUM((hp.paid * COALESCE(sas.allotment_rate, 0)) + return_sas.sale_proceeds) as cancel_all " +
        		//当月売上の当月掛け支払い（項目[当月入金]用）
        //"		,SUM(case when to_char(sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ and to_char(sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ then ((hp.paid * COALESCE(sas.allotment_rate, 0)) + return_sas.sale_proceeds) else 0 end) as cancel_this_month_sales " +
        "	FROM " +
        "		sales_staff sas " +

        "	INNER JOIN sales sal " +
        "		ON sas.company_cd = sal.company_cd " +
        "		AND sas.office_cd = sal.office_cd " +
        "		AND sas.term_id = sal.sal_term_id " +
        "		AND sas.sales_no = sal.sales_no " +
        "		AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +
        "		AND sas.sales_details_no IS NOT NULL	 " +

        	//当月掛け支払い
        "	inner join " +
        "		(select " +
        "		hp.company_cd, hp.office_cd, hp.term_id, hp.sales_no, hp.sales_details_no, " +
        "		scot.sales_course_tickets_no, scht.sales_charge_tickets_no, " +
        "		hpd.paid as paid " +
        "		from " +
        "		hire_purchase hp " +

        "		inner join " +
        "		(select " +
        "		company_cd, office_cd, term_id, sales_no, sales_details_no, " +
        "		COALESCE(receivable_cash, 0) + COALESCE(receivable_credit, 0) + COALESCE(receivable_ticket, 0) + COALESCE(receivable_remittance, 0) + COALESCE(receivable_transfer, 0) + COALESCE(receivable_change, 0) as paid " +
        "		from " +
        "		hire_purchase_details " +
        "		where " +
        "		company_cd = /*companyCd*/ " +
        "		and to_char(receivable_date, 'yyyymmdd') >= /*startDate*/ " +
        "		and to_char(receivable_date, 'yyyymmdd') <= /*endDate*/ " +
        "		and cancel_ticket_flag = true " +
        "		and delete_flg = false) as hpd " +

        "		on (hp.company_cd = hpd.company_cd and hp.office_cd = hpd.office_cd and hp.term_id = hpd.term_id " +
        "		and hp.sales_no = hpd.sales_no and hp.sales_details_no = hpd.sales_details_no) " +

		"		left join sales_course_tickets scot " +
		"			on hp.company_cd = scot.company_cd " +
		"			AND hp.office_cd = scot.office_cd " +
		"			AND hp.term_id = scot.term_id " +
		"			AND hp.sales_no = scot.sales_no " +
		"			AND hp.sales_details_no = scot.sales_details_no " +
		"		left join sales_charge_tickets_history scht " +
		"			on hp.company_cd = scht.company_cd " +
		"			AND hp.office_cd = scht.office_cd " +
		"			AND hp.term_id = scht.term_id " +
		"			AND hp.sales_no = scht.sales_no " +
		"			AND hp.sales_details_no = scht.sales_details_no " +

        "		where " +
        "		hp.delete_flg = false) as hp " +

        "	on (sas.company_cd = hp.company_cd and sas.office_cd = hp.office_cd  " +
        "	and sas.term_id = hp.term_id and sas.sales_no = hp.sales_no and sas.sales_details_no = hp.sales_details_no) " +

        	//返品の売上
        "	inner join sales return_sal " +
        "	on (return_sal.company_cd = sal.company_cd " +
        "	and return_sal.sal_returned_office_cd = sal.office_cd " +
        "	and return_sal.sal_returned_term_id = sal.sal_term_id " +
        "	and return_sal.sal_returned_resheet_no = sal.sales_no) " +

        "	inner join sales_staff return_sas " +
        "		ON return_sas.company_cd = return_sal.company_cd " +
        "		AND return_sas.office_cd = return_sal.office_cd " +
        "		AND return_sas.term_id = return_sal.sal_term_id " +
        "		AND return_sas.sales_no = return_sal.sales_no " +
        "		AND return_sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +
        "		AND return_sas.sales_details_no IS NOT NULL	 " +

        	//コースチケット
		"	left join sales_course_tickets course " +
		"		ON return_sal.company_cd = course.company_cd " +
		"		AND return_sal.office_cd = course.cancel_office_cd " +
		"		AND return_sal.sal_term_id = course.cancel_term_id " +
		"		AND return_sal.sales_no = course.cancel_sales_no " +
			//チャージチケット
		"	left join sales_charge_tickets charge " +
		"		ON return_sal.company_cd = charge.company_cd " +
		"		AND return_sal.office_cd = charge.cancel_office_cd " +
		"		AND return_sal.sal_term_id = charge.cancel_term_id " +
		"		AND return_sal.sales_no = charge.cancel_sales_no " +

        	//掛けの契約期限
        "	WHERE " +
        "		sas.company_cd = /*companyCd*/ " +
        "		AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " +
        "		AND sal.sal_company_sales_flag = false " +
        "		AND to_char(sal.sal_open_date, 'yyyymmdd') >= /*minContractDate*/ " +
        		//当月掛け支払いと返品売上のチケットを合致 #3775により特定日付以降を対象
        "		/*IF startDate >= 20190201 */ AND (course.company_cd IS NOT NULL OR charge.company_cd IS NOT NULL) /*END*/ " +
        "		/*IF startDate >= 20190201 */ AND (course.sales_course_tickets_no = hp.sales_course_tickets_no OR charge.sales_charge_tickets_no = hp.sales_charge_tickets_no) /*END*/ " +

        "	group by sas.company_cd, sas.ha_user_id " +
        ") as cancel_hps " +
        "on (hu.company_cd = cancel_hps.company_cd and hu.ha_user_id = cancel_hps.ha_user_id) " +
        //------------------------------------------------------------

        //■インポートされたコースチケットの解約で発生した返金額
        //------------------------------------------------------------
        "left outer join " +
        "(" +
        "   SELECT " +
        "   sas.company_cd, sas.ha_user_id " +
        "   ,SUM(COALESCE(sas.sale_proceeds, 0) - COALESCE(sas.sale_proceeds_charge, 0)) AS cancel_sale_proceeds " +
        "   FROM " +
        "    sales_staff sas " +
        "   INNER JOIN ( " +
        "		select return_s.* " +
        "		from sales return_s " +

        "   	inner join sales_course_tickets sct " +
        "    	on (return_s.company_cd = sct.company_cd " +
        "    	and return_s.office_cd = sct.cancel_office_cd " +
        //"    	and return_s.sal_term_id = sct.cancel_term_id " +
        "    	and return_s.sales_no = sct.cancel_sales_no) " +

        		//契約期限
        "    	where to_char(sct.reg_date, 'yyyymmdd') >= /*minContractDate*/ " +
        "    	and sct.sales_no = 0 " +
        "      	and sct.sales_details_no = 0 " +
        "    	and return_s.sal_returned_resheet_no = 0 " +
        "	) as r_sal " +

        "    ON sas.company_cd = r_sal.company_cd " +
        "    AND sas.office_cd = r_sal.office_cd " +
        "    AND sas.term_id = r_sal.sal_term_id " +
        "    AND sas.sales_no = r_sal.sales_no " +
        "    AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +
        "    AND sas.sales_details_no IS NOT NULL " +
        "    WHERE " +
        "    sas.company_cd = /*companyCd*/ " +
        "    AND r_sal.sal_company_sales_flag = false " +
        "    AND to_char(r_sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ " +
        "    AND to_char(r_sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ " +
        "    GROUP BY sas.company_cd, sas.ha_user_id " +
        ") as cancel_course " +
        "on (hu.company_cd = cancel_course.company_cd and hu.ha_user_id = cancel_course.ha_user_id) " +
        //------------------------------------------------------------

        //■インポートされたチャージチケットの解約で発生した返金額
        //------------------------------------------------------------
        "left outer join " +
        "(" +
        "   SELECT " +
        "   sas.company_cd, sas.ha_user_id " +
        "   ,SUM(COALESCE(sas.sale_proceeds, 0) - COALESCE(sas.sale_proceeds_charge, 0)) AS cancel_sale_proceeds " +
        "   FROM " +
        "    sales_staff sas " +
        "   INNER JOIN ( " +
        "		select return_s.* " +
        "		from sales return_s " +

        "    	inner join sales_charge_tickets sct " +
        "    	on (return_s.company_cd = sct.company_cd " +
        "    	and return_s.office_cd = sct.cancel_office_cd " +
        //"    	and return_s.sal_term_id = sct.cancel_term_id " +
        "    	and return_s.sales_no = sct.cancel_sales_no) " +

        		//契約期限は最終チャージ日
        "    	where to_char(sct.lastest_charge_date, 'yyyymmdd') >= /*minContractDate*/ " +
        "    	and return_s.sal_returned_resheet_no = 0 " +
        "	) as r_sal " +

        "   ON sas.company_cd = r_sal.company_cd " +
        "   AND sas.office_cd = r_sal.office_cd " +
        "   AND sas.term_id = r_sal.sal_term_id " +
        "   AND sas.sales_no = r_sal.sales_no " +
        "   AND sas.use_kbn = '" + HmConst.USE_KBN_SALE + "'  " +
        "   AND sas.sales_details_no IS NOT NULL " +
        "   WHERE " +
        "   sas.company_cd = /*companyCd*/ " +
        "   AND r_sal.sal_company_sales_flag = false " +
        "   AND to_char(r_sal.sal_open_date, 'yyyymmdd') >= /*startDate*/ " +
        "   AND to_char(r_sal.sal_open_date, 'yyyymmdd') <= /*endDate*/ " +
        "   GROUP BY sas.company_cd, sas.ha_user_id " +
        ") as cancel_charge " +
        "on (hu.company_cd = cancel_charge.company_cd and hu.ha_user_id = cancel_charge.ha_user_id) " +
        //------------------------------------------------------------

        //■コースチケットの利用金額
        "left outer join " +
        "			(SELECT " +
        "				scd.company_cd as company_cd, " +
        "				sas.ha_user_id as ha_user_id, " +
        "				SUM(COALESCE(scd.sale_proceeds, 0)) AS used_course_tickets_sales " +
        "			FROM " +
        "				sales_course_tickets_details scd " +

        "			INNER JOIN sales_staff sas " +
        "				ON sas.company_cd = scd.company_cd " +
        "				AND sas.office_cd = scd.used_office_cd " +
        "				AND sas.term_id = scd.used_term_id " +
        "				AND sas.sales_no = scd.used_sales_no " +
        "				AND sas.use_kbn = '" + HmConst.USE_KBN_COURSE_USED + "'  " +
        "				AND sas.sales_course_tickets_no = scd.sales_course_tickets_no " +
        "				AND sas.sales_round_no = scd.sales_round_no " +
        "			WHERE " +
        "				scd.company_cd = /*companyCd*/ " +
        "				AND scd.used_kbn = '1'	 " +
        "				AND to_char(scd.used_date, 'yyyymmdd') >= /*startDate*/ " +
        "				AND to_char(scd.used_date, 'yyyymmdd') <= /*endDate*/ " +
        "			GROUP BY scd.company_cd, sas.ha_user_id) as tickets " +
        "on (hu.company_cd = tickets.company_cd and hu.ha_user_id = tickets.ha_user_id) " +
        "where " +
        "  hu.company_cd = /*companyCd*/ " +
        "order by (COALESCE(proc.sale_proceeds_minus_receivable, 0) + COALESCE(hps.paid_all, 0) + COALESCE(hpi.paid_all, 0) + COALESCE(cancel_hps.cancel_all, 0) + COALESCE(cancel_course.cancel_sale_proceeds, 0) + COALESCE(cancel_charge.cancel_sale_proceeds, 0)) desc"
		)
	@Arguments( { "companyCd", "startDate", "endDate", "minContractDate" })
	public List<StaffMoneyReceivedRankingDto> selectRanking(Integer companyCd, String startDate, String endDate, String minContractDate);

	/**
	 * 部門ごと契約高
	 *
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
        "select " +
        //"gs.company_cd," +
        //"gs.section_cd," +
        //"gs.section_name," +
        //"group_sales.ha_user_id," +
        "COALESCE(group_sales.sell_group_sales, 0) as sell_group_sales " +
        "from goods_section as gs " +
        "left outer join " +
        " 	(SELECT " +
        " 	  ssgds.company_cd " +
        " 	 ,gg.section_cd " +
        " 	 ,ssgds.ha_user_id " +
        " 	 ,SUM(ssgds.sell_group_sales) AS sell_group_sales " +
        " 	FROM " +
        " 	 sales_staff_group_daily_summary ssgds " +
        " 	INNER JOIN goods_group gg ON " +
        " 	 ssgds.company_cd = gg.company_cd " +
        " 	AND ssgds.goods_group = gg.goods_group " +
        " 	WHERE " +
        " 	  ssgds.company_cd = /*companyCd*/ " +
        " 	AND ssgds.open_date >= /*startDate*/ " +
        " 	AND ssgds.open_date <= /*endDate*/ " +
        " 	AND ssgds.ha_user_id = /*haUserId*/ " +
        " 	GROUP BY ssgds.company_cd, gg.section_cd, ssgds.ha_user_id) as group_sales " +
        "on (gs.company_cd = group_sales.company_cd and gs.section_cd = group_sales.section_cd) " +
        "where " +
        "  gs.company_cd = /*companyCd*/ " +
        "  AND EXISTS ( " +
        "   SELECT 'X' FROM goods_group gg " +
        "   WHERE " +
        "     gs.company_cd = gg.company_cd " +
        "   AND gs.section_cd = gg.section_cd " +
        "  ) " +
        "order by gs.dsp_order"
		)
	@Arguments( { "companyCd", "startDate", "endDate", "haUserId" })
	public List<Integer> selectSellGroupSales(Integer companyCd, String startDate, String endDate, String haUserId);

	/**
	 * コースチケットの部門、スタッフごと、施術時間、金額、人数
	 *
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
        "select " +
        "work_proc.company_cd, work_proc.section_cd, gs.section_name, gs.dsp_order, work_proc.ha_user_id, " +
        "work_proc.working_mins, work_proc.sale_proceeds, h_cnt.head_count as head_count " +
        "from " +
        //施術時間、金額
        "(select " +
        "gg.company_cd, gg.section_cd, sas.ha_user_id, " +
        "sum(coalesce((extract(epoch from CAST(sas.working_mins AS timestamp with time zone)) / 60), 0)) as working_mins, " +
        "sum(coalesce(sas.sale_proceeds, 0)) as sale_proceeds " +

        "from sales_course_tickets_details sac " +

        "inner join sales sal on " +
        "(sal.company_cd = sac.company_cd and sal.office_cd = sac.used_office_cd and sal.sal_term_id = sac.used_term_id " +
        "and sal.sales_no = sac.used_sales_no and sal.sal_returned_flg = '0') " +

        "inner join goods g on " +
        "(g.company_cd = sac.company_cd and g.gds_goods_id = sac.goods_id) " +

        "inner join goods_group gg on " +
        "(gg.company_cd = g.company_cd and gg.goods_group = g.gds_goods_group) " +

        "inner join sales_staff sas on " +
        "(sas.company_cd = sac.company_cd and sas.office_cd = sac.used_office_cd " +
        "and sas.term_id = sac.used_term_id and sas.sales_no = sac.used_sales_no " +
        "and sas.use_kbn = '1' and sas.sales_course_tickets_no = sac.sales_course_tickets_no " +
        "and sas.sales_round_no = sac.sales_round_no) " +

        "where " +
        "sac.company_cd = /*companyCd*/ " +
        "and sac.used_kbn = '1' " +
        "and to_char(sac.used_date, 'yyyymmdd') >= /*startDate*/ " +
        "and to_char(sac.used_date, 'yyyymmdd') <= /*endDate*/ " +

        "group by gg.company_cd, gg.section_cd, sas.ha_user_id) as work_proc " +

        "inner join goods_section gs on " +
        "(gs.company_cd = work_proc.company_cd and gs.section_cd = work_proc.section_cd) " +

        "inner join " +

        //人数（会計内で同じ部門のコースチケットを複数利用してもカウントは1）
        "(select " +
        "sal.company_cd, section_staff.section_cd, section_staff.ha_user_id, sum(sal.sal_head_count) as head_count " +
        "from sales sal " +

        "inner join " +
        "(select " +
        "sac.company_cd, sac.used_office_cd, sac.used_term_id, sac.used_sales_no, gg.section_cd, sas.ha_user_id " +
        "from sales_course_tickets_details sac " +

        "inner join sales_staff sas on " +
        "(sas.company_cd = sac.company_cd and sas.office_cd = sac.used_office_cd " +
        "and sas.term_id = sac.used_term_id and sas.sales_no = sac.used_sales_no " +
        "and sas.use_kbn = '1' and sas.sales_course_tickets_no = sac.sales_course_tickets_no " +
        "and sas.sales_round_no = sac.sales_round_no) " +

        "inner join goods g on " +
        "(g.company_cd = sac.company_cd and g.gds_goods_id = sac.goods_id) " +

        "inner join goods_group gg on " +
        "(gg.company_cd = g.company_cd and gg.goods_group = g.gds_goods_group) " +

        "where " +
        "sac.company_cd = /*companyCd*/ " +
        "and sac.used_kbn = '1' " +
        "and to_char(sac.used_date, 'yyyymmdd') >= /*startDate*/ " +
        "and to_char(sac.used_date, 'yyyymmdd') <= /*endDate*/ " +
        "group by sac.company_cd, sac.used_office_cd, sac.used_term_id, sac.used_sales_no, gg.section_cd, sas.ha_user_id) as section_staff " +

        "on (section_staff.company_cd = sal.company_cd and section_staff.used_office_cd = sal.office_cd " +
        "and section_staff.used_term_id = sal.sal_term_id and section_staff.used_sales_no = sal.sales_no)" +

        "group by sal.company_cd, section_staff.section_cd, section_staff.ha_user_id) as h_cnt " +

        "on (work_proc.company_cd = h_cnt.company_cd and work_proc.section_cd = h_cnt.section_cd and work_proc.ha_user_id = h_cnt.ha_user_id) " +

        "order by work_proc.ha_user_id, gs.dsp_order "
		)
	@Arguments( { "companyCd", "startDate", "endDate" })
	public List<StaffMoneySectionUsedCourseTicketsDto> selectSectionUsedCourseTickets(Integer companyCd, String startDate, String endDate);

	/**
	 * 商品グループごと人数
	 *
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		//会計内で同じ商品グループの商品を複数購入してもカウントは1
        "select " +
        "sal.company_cd, goods_user.sad_goods_group as goods_group, gg.goods_group_name, gg.dsp_order, goods_user.ha_user_id, " +
        "sum(coalesce(sal.sal_head_count, 0)) as head_count " +
        "from temp_sal_this_mounth as sal " +

        "inner join " +

        "(select " +
        "sales.company_cd, sales.office_cd, sales.sal_term_id, sales.sales_no, sad.sad_goods_group, sas.ha_user_id " +
        "from " +
        "temp_sal_this_mounth as sales " +

        "inner join temp_sad_this_mounth sad on " +
        "(sad.company_cd = sales.company_cd and sad.sales_no = sales.sales_no " +
        "and sad.office_cd = sales.office_cd and sad.sad_term_id = sales.sal_term_id) " +

        "inner join sales_staff sas on " +
        "(sas.company_cd = sad.company_cd and sas.office_cd = sad.office_cd " +
        "and sas.term_id = sad.sad_term_id and sas.sales_no = sad.sales_no " +
        "and sas.sales_details_no = sas.sales_details_no) " +

        "where " +
        "sales.company_cd = /*companyCd*/ " +
        "and sales.sal_returned_flg = '0' " +
        "and sales.sal_company_sales_flag = false " +
        "and to_char(sales.sal_open_date, 'yyyymmdd') >= /*startDate*/ " +
        "and to_char(sales.sal_open_date, 'yyyymmdd') <= /*endDate*/ " +

        "group by sales.company_cd, sales.office_cd, sales.sal_term_id, sales.sales_no, sad.sad_goods_group, sas.ha_user_id) as goods_user " +

        "on (goods_user.company_cd = sal.company_cd and goods_user.office_cd = sal.office_cd " +
        "and goods_user.sal_term_id = sal.sal_term_id and goods_user.sales_no = sal.sales_no) " +

        "inner join goods_group gg on " +
        "(gg.company_cd = goods_user.company_cd and gg.goods_group = goods_user.sad_goods_group and gg.staff_money_ranking_head_count_flg = true) " +

        "group by sal.company_cd, goods_user.sad_goods_group, gg.goods_group_name, gg.dsp_order, goods_user.ha_user_id " +

        "order by goods_user.ha_user_id, gg.dsp_order"
		)
	@Arguments( { "companyCd", "startDate", "endDate" })
	public List<StaffMoneyGoodsGroupHeadCountDto> selectGoodsGroupHeadCount(Integer companyCd, String startDate, String endDate);

	/**
	 * 期間売上テンポラリ作成 (temp_sal_this_mounth ... 該当月)
	 *
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"temp_sal_this_mounth AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
	        "AND " +
				"sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ ")
	@Arguments({ "companyCd", "startDate", "endDate" })
	public void createSalThisMonthTemp(Integer companyCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 期間売上テンポラリ主キー作成 (temp_sal_this_mounth ... 該当月)
	 *
	 */
	@Sql(	"ALTER TABLE temp_sal_this_mounth " +
			"ADD CONSTRAINT temp_sal_this_mounth_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createSalThisMonthTempPkey();

	/**
	 * 期間売上テンポラリ削除 (temp_sal_this_mounth ... 該当月)
	 *
	 */
	@Sql("DROP TABLE temp_sal_this_mounth ")
	public void deleteSalThisMonthTemp();

	/**
	 * 期間売上テンポラリ作成 (temp_sal_this_mounth ... 該当月)
	 *
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"temp_sad_this_mounth AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales_details " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"sad_open_date BETWEEN /*startDate*/ AND /*endDate*/ ")
	@Arguments({ "companyCd", "startDate", "endDate" })
	public void createSadThisMonthTemp(Integer companyCd, Timestamp startDate, Timestamp endDate);

	/**
	 * 期間売上テンポラリ主キー作成 (temp_sal_this_mounth ... 該当月)
	 *
	 */
	@Sql(	"ALTER TABLE temp_sad_this_mounth " +
			"ADD CONSTRAINT temp_sad_this_mounth_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createSadThisMonthTempPkey();

	/**
	 * 期間売上テンポラリ削除 (temp_sal_this_mounth ... 該当月)
	 *
	 */
	@Sql("DROP TABLE temp_sad_this_mounth ")
	public void deleteSadThisMonthTemp();
}
