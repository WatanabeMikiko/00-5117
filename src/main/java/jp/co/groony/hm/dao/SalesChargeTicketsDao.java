/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;

/**
 * 販売済チャージチケットDAO
 * @author kakuta
 *
 */
@S2Dao(bean=SalesChargeTicketsDto.class)
public interface SalesChargeTicketsDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public SalesChargeTicketsDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesChargeTicketsNo
	 * @return
	 */
	@Sql(
        "select " +
			"sct.* " +
			",oop.of_name " +
			",sal.sal_ha_user_name as ret_ha_user_name " +
	        ",coalesce(sct.cancel_date, sct.upd_date) as cancel_date_disp " +
        "from sales_charge_tickets sct " +

		"left join sales sal " +
		"on sal.company_cd = sct.company_cd " +
		"and sal.office_cd = sct.cancel_office_cd " +
		"and sal.sal_term_id = sct.cancel_term_id " +
		"and sal.sales_no = sct.cancel_sales_no " +

        "left outer join office_of_period oop on " +
        "(oop.office_cd = sct.office_cd " +
        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')) " +

        "where sct.company_cd = /*companyCd*/ and sct.office_cd = /*officeCd*/ and sct.term_id = /*termId*/ and sct.sales_charge_tickets_no = /*salesChargeTicketsNo*/"
		)
	@Arguments({ "companyCd", "officeCd", "termId", "salesChargeTicketsNo" })
	public SalesChargeTicketsDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer salesChargeTicketsNo);



	// 2018/6/29 追加 ------------------------------------------------------------------------------------------------- (start)

	public static final String SELECT_TICKET_WITH_DELETEABLE_FLG_PURCHASE =
		"LEFT JOIN ("
		+ "	SELECT "
		+ "		 company_cd "
		+ "		,office_cd "
		+ "		,term_id "
		+ "		,sales_no "
		+ "		,sales_details_no "

		+ "		,sum(receivable_cash) as total_receivable_cash "
		+ "		,sum(receivable_credit) as total_receivable_credit "
		+ "		,sum(receivable_ticket) as total_receivable_ticket "
		+ "		,sum(receivable_remittance) as total_receivable_remittance "
		+ "		,sum(receivable_transfer) as total_receivable_transfer "
		+ "		,sum(receivable_change) as total_receivable_change "

		+ "		,sum(payment_amount) as total_payment_amount "

		+ "	FROM "
		+ "	( "
		+ "		 SELECT  hpd.*,  sa.sal_ha_user_id as sal_user_id "
//		+ "		,hu.ha_user_name as shopOperator "

		+ "		,  (hpd.receivable_cash  + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance +  "
		+ "			hpd.receivable_transfer + hpd.receivable_change) as payment_amount "

//		+ "		,  (hpd.receivable - (hpd.receivable_cash  + hpd.receivable_credit + hpd.receivable_ticket +  "
//		+ "			hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change)) as "
//		+ "			accounts_receivable_balance "
//		+ "			,hu2.ha_user_name as cancelOperator "
		+ "		 FROM   hire_purchase_details hpd "

		+ "		 LEFT JOIN ( "
		+ "		     SELECT sales.company_cd "
		+ "				,sales.office_cd "
		+ "				,sales.sal_term_id "
		+ "				,sales.sales_no "
		+ "				,sales.sal_ha_user_id "
		+ "				,sales.sal_kya_name "
		+ "			 FROM sales "
		+ "			) sa "

		+ "		 ON   sa.company_cd = hpd.company_cd "
		+ "		  AND sa.office_cd = hpd.receivable_office_cd "
		+ "		  AND sa.sal_term_id = hpd.receivable_term_id "
		+ "		  AND sa.sales_no = hpd.receivable_sales_no "

		+ "		 LEFT JOIN ( "
		+ "			SELECT hansoku_user.company_cd "
		+ "				,hansoku_user.ha_user_name "
		+ "				,hansoku_user.ha_user_id "
		+ "			FROM hansoku_user "
		+ "		 	) hu "

		+ "		 ON   hu.company_cd = hpd.company_cd "
		+ "		 AND hu.ha_user_id = sa.sal_ha_user_id "

//		+ "		 LEFT JOIN ( "
//		+ "			SELECT hansoku_user.company_cd "
//		+ "				,hansoku_user.ha_user_name "
//		+ "				,hansoku_user.ha_user_id "
//		+ "			FROM hansoku_user "
//		+ "			) hu2 "
//		+ "		 ON  hu2.company_cd = hpd.company_cd "
//		+ "		  AND hu2.ha_user_id = hpd.cancel_user "

		+ "		 WHERE hpd.company_cd = /*companyCd*/ "

		// 2018/8/9 変更(start)
		// + "		   AND hpd.office_cd = /*officeCd*/ "
		+ " 	   /*IF officeCd != null*/"
		+ "		       AND hpd.office_cd = /*officeCd*/ "
		+ " 	   /*END*/"
		// 2018/8/9 変更(end)

		+ " 	   /*IF termId != null*/"
		+ "		     AND hpd.term_id = /*termId*/ "
		+ " 	   /*END*/"
		+ "		   AND hpd.receivable_date IS NOT NULL "
		+ "		 ORDER BY hp_round_no "
		+ "	) hpdt "

		+ "	GROUP BY company_cd "
		+ "			,office_cd "
		+ "			,term_id "
		+ "			,sales_no "
		+ "			,sales_details_no "

		+ "	) hpd_total "

		+ "	ON (hpd_total.office_cd = sct.office_cd "
		+ "	 AND hpd_total.term_id = d.sad_term_id "
		+ "	 AND hpd_total.sales_no = d.sales_no "
		+ "	 AND hpd_total.sales_details_no = d.sales_details_no "
		+ "	) "
		;

	// 2018/6/29 追加 ------------------------------------------------------------------------------------------------- (end)



	/** チャージチケットの購入・チャージ時の支払内訳を取得するＳＱＬ */
	public static final String V_SALES_DETAILS
		=   	         " SELECT sct.company_cd"
		+                  ", sct.office_cd"
		+                  ", sct.term_id"
		+                  ", sct.sales_charge_tickets_no"

		// 2018/7/3 変更
        // ------------------------------------------------------------------------------------------------------------- 変更前(start)
		// +                  ", SUM(COALESCE(d.sad_sale_proceeds_cash, 0)) AS sad_sale_proceeds_cash"
		// +                  ", SUM(COALESCE(d.sad_sale_proceeds_credit, 0)) AS sad_sale_proceeds_credit"
		// +                  ", SUM(COALESCE(d.sad_sale_proceeds_ticket, 0)) AS sad_sale_proceeds_ticket"
		// +                  ", SUM(COALESCE(d.sad_use_charge, 0)) AS sad_use_charge"
		// +                  ", SUM(COALESCE(d.sad_use_point, 0)) AS sad_use_point"
        // ------------------------------------------------------------------------------------------------------------- 変更前(end)

        // ------------------------------------------------------------------------------------------------------------- 変更後(start)
		// チャージ、ポイントは従来のまま設定
		/* ------ 追加 ------ (start) */
		// 現金での購入金額＋売掛入金金額
		+ ", SUM(COALESCE(d.sad_sale_proceeds_cash, 0)) + SUM(COALESCE(hpd_total.total_receivable_cash, 0)) as sad_sale_proceeds_cash "
		// クレジットカードでの購入金額＋売掛入金金額
		+ ", SUM(COALESCE(d.sad_sale_proceeds_credit, 0)) + SUM(COALESCE(hpd_total.total_receivable_credit, 0)) as sad_sale_proceeds_credit "
		// 商品券での購入金額＋売掛入金金額
		+ ", SUM(COALESCE(d.sad_sale_proceeds_ticket, 0)) + SUM(COALESCE(hpd_total.total_receivable_ticket, 0)) as sad_sale_proceeds_ticket "
		// チャージチケットでの購入金額（従来と同一）
		+ ", SUM(COALESCE(d.sad_use_charge, 0)) AS sad_use_charge "
		// 購入時の利用ポイント（従来と同一）
		+ ", SUM(COALESCE(d.sad_use_point, 0)) AS sad_use_point "
		// 送金での売掛入金金額
		+ ", SUM(COALESCE(hpd_total.total_receivable_remittance, 0)) AS sad_receivable_remittance "
		// 振込での売掛入金金額
		+ ", SUM(COALESCE(hpd_total.total_receivable_transfer, 0)) AS sad_receivable_transfer "
		// 振替での売掛入金金額
		+ ", SUM(COALESCE(hpd_total.total_receivable_change, 0)) AS sad_receivable_change "
		// 売掛金額合計（現在は未使用）
		// + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
        // ------------------------------------------------------------------------------------------------------------- 変更後(end)

        +              " FROM sales_charge_tickets sct"
		+             " LEFT JOIN sales_charge_tickets_history h"
		+                " ON h.company_cd = sct.company_cd"
		+               " AND h.sct_office_cd = sct.office_cd"
		+               " AND h.sct_term_id = sct.term_id"
		+               " AND h.sales_charge_tickets_no = sct.sales_charge_tickets_no"

        // ------------------------------------------------------------------------------------------------------------- 変更後(start)
		+             " LEFT JOIN sales_details d"
		+                " ON d.company_cd = h.company_cd"
		+               " AND d.office_cd = h.office_cd"
		+               " AND d.sad_term_id = h.term_id"
		+               " AND d.sales_no = h.sales_no"
		+               " AND d.sales_details_no = h.sales_details_no "
        // ------------------------------------------------------------------------------------------------------------- 変更後(end)

		// 2018/7/3 変更箇所（下記１行）------------------------------------------------------------------------------
		// ここにLEFT JOIN部分を追加
		+ SELECT_TICKET_WITH_DELETEABLE_FLG_PURCHASE

		+             " WHERE sct.company_cd = /*companyCd*/"
		+ " /*IF officeCd != null*/"
		+               " AND sct.office_cd = /*officeCd*/"
		+ " /*END*/"
		+ " /*IF termId != null*/"
		+               " AND sct.term_id = /*termId*/"
		+ " /*END*/"
		+ " /*IF salesChargeTicketsNo != null*/"
		+               " AND sct.sales_charge_tickets_no = /*salesChargeTicketsNo*/"
		+ " /*END*/"
		+             " GROUP BY "
		+                   " sct.company_cd"
		+                  ", sct.office_cd"
		+                  ", sct.term_id"
		+                  ", sct.sales_charge_tickets_no"
//		+            " HAVING SUM(d.sad_sale_proceeds_cash) != 0"
//		+                " OR SUM(d.sad_sale_proceeds_credit) != 0"
//		+                " OR SUM(d.sad_sale_proceeds_ticket) != 0"
//		+                " OR SUM(d.sad_use_charge) != 0"
//		+                " OR SUM(d.sad_use_point) != 0"
		;


	/**
	 * 削除可否を含んだチャージチケット
	 */
	public static final String SELECT_TICKET_WITH_DELETEABLE_FLG =
		"FROM sales_charge_tickets sct " +

	    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の結合条件
        "INNER JOIN tenpo_group_mapping tgm " +
	    "ON sct.company_cd = tgm.company_cd " +
        "AND sct.office_cd = tgm.office_cd " +
	    "INNER JOIN hansoku_user hu " +
        "ON hu.company_cd = tgm.company_cd " +
	    "AND hu.tenpo_group_no = tgm.tenpo_group_no " +
        "/*END*/ " +

		"LEFT JOIN kokyaku k ON (sct.company_cd = k.company_cd and sct.kaiin_no = k.kya_kaiin_no) " +

		"LEFT JOIN office_of_period oop ON " +
		"(oop.office_cd = sct.office_cd " +
		"AND to_char(oop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') " +
		"AND to_char(oop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')) " +

		// #1906 購入時の金種での検索条件を追加
		  " /*IF paymentType == null*/"
		+ " LEFT JOIN (" // 支払い金種の条件指定がない場合、インポートチケットも検索対象とするため外部結合とする
		+ " /*END*/"
		+ " /*IF paymentType != null*/"
		+ " INNER JOIN (" // 支払い金種の条件指定がある場合、売上が発生していないインポートチケットは検索除外とするため内部結合とする
		+ " /*END*/"
		+ V_SALES_DETAILS
		+            ") vd"
		+   " ON vd.company_cd = sct.company_cd"
		+  " AND vd.office_cd = sct.office_cd"
		+  " AND vd.term_id = sct.term_id"
		+  " AND vd.sales_charge_tickets_no = sct.sales_charge_tickets_no"

		// 2018/7/6 変更
		// 変更前 ----------------------------------------------------------------------- (start)
		// + " /*IF cardTypeCd != null*/"
		// + " INNER JOIN (" + SalesCreditDao.V_CARD_TYPE + " ) ct"
		// +   " ON ct.company_cd = sct.company_cd"
		// +  " AND ct.office_cd = sct.office_cd"
		// +  " AND ct.term_id = sct.term_id"
		// +  " AND ct.sales_charge_tickets_no = sct.sales_charge_tickets_no"
		// +  " AND ct.card_type_cd = /*cardTypeCd*/"
		// + " /*END*/" +
		// #1906 購入時の金種での検索条件を追加
		// 変更前 ----------------------------------------------------------------------- (end)

		// 上記のCardType関連部分を下記へ変更
		// 変更後 ----------------------------------------------------------------------- (start)
		+ " /*IF cardTypeCd != null*/"
		+ " LEFT JOIN (" + SalesCreditDao.V_CARD_TYPE + " ) ct"
		+   " ON ct.company_cd = sct.company_cd"
		+  " AND ct.office_cd = sct.office_cd"
		+  " AND ct.term_id = sct.term_id"
		+  " AND ct.sales_charge_tickets_no = sct.sales_charge_tickets_no"
		+ " /*END*/" +
		// 変更後 ----------------------------------------------------------------------- (end)

		// チャージ回数と初回購入時の売上番号/売上明細番号を取得する
		"LEFT JOIN ( " +
			"SELECT  " +
				"company_cd  " +
				",sct_office_cd  " +
				",sct_term_id  " +
				",sales_charge_tickets_no  " +
				",sales_no  " +
				",sales_details_no  " +
				",to_date(to_char(charge_date, 'yyyymmdd'), 'yyyymmdd') as min_charge_date " +
				",1 as sales_history_cnt " +
			"FROM sales_charge_tickets_history " +
			"WHERE company_cd = /*companyCd*/ " +
			// 購入済みチケットから初回購入時のデータを取得する
			"AND (company_cd , sct_office_cd , sct_term_id , sales_charge_tickets_no , to_char(charge_date, 'yyyymmdd') || to_char(reg_date, 'yyyymmddhh24missms') ) IN ( " +
				"SELECT " +
					"t1.company_cd, " +
					"t1.sct_office_cd,   " +
					"t1.sct_term_id, " +
					"t1.sales_charge_tickets_no, " +
					"min(to_char(t1.charge_date, 'yyyymmdd') || to_char(t1.reg_date, 'yyyymmddhh24missms')) " +
				"FROM sales_charge_tickets_history t1 " +
				"WHERE t1.company_cd = /*companyCd*/ " +
                "and t1.purchase_price >= 0 " +
                "and not exists ( " +
                "select 1 from sales where " +
                "sales.company_cd = t1.company_cd " +
                "and sales.sal_returned_office_cd = t1.office_cd " +
                "and sales.sal_returned_term_id = t1.term_id " +
                "and sales.sal_returned_resheet_no = t1.sales_no " +
                ")" +
				"GROUP BY t1.company_cd, t1.sct_office_cd, t1.sct_term_id, t1.sales_charge_tickets_no " +
			") " +
		") AS his " +
		"ON ( " +
			"sct.company_cd = his.company_cd  " +
			"AND sct.office_cd = his.sct_office_cd  " +
			"AND sct.term_id = his.sct_term_id  " +
			"AND sct.sales_charge_tickets_no = his.sales_charge_tickets_no  " +
		") " +

		//販売担当者を参照するため売上明細をJOIN
		"LEFT JOIN sales_details as sad  " +
		"ON ( " +
			"sct.company_cd = sad.company_cd  " +
			"AND sct.office_cd = sad.office_cd  " +
			"AND sct.term_id  = sad.sad_term_id  " +
			"AND his.sales_no = sad.sales_no  " +
			"AND his.sales_details_no = sad.sales_details_no  " +
		") " +

		//利用回数（返品含む）
		"LEFT JOIN ( " +
			"SELECT " +
				"company_cd, sct_office_cd, sct_term_id, sales_charge_tickets_no, " +
				"count(1) as sales_used_history_cnt " +
			"FROM sales_charge_tickets_used_history " +
			"WHERE company_cd = /*companyCd*/ " +
			"GROUP BY company_cd, sct_office_cd, sct_term_id, sales_charge_tickets_no " +
		") as uhis " +
		"ON (" +
			"sct.company_cd = uhis.company_cd " +
			"AND sct.office_cd = uhis.sct_office_cd " +
			"AND sct.term_id = uhis.sct_term_id " +
			"AND sct.sales_charge_tickets_no = uhis.sales_charge_tickets_no" +
		") " +

		"LEFT JOIN office as o " +
		"ON o.company_cd = sct.company_cd " +
		"AND o.office_cd = sct.office_cd " +

		"LEFT JOIN goods as g " +
		"ON g.company_cd = sct.company_cd " +
		"AND g.gds_goods_id = sct.goods_id " +

		"/*IF schEndMonth != null*/" +
    		"LEFT JOIN ( " +
    			"SELECT " +
    				"company_cd " +
    				",sct_office_cd " +
    				",sct_term_id " +
    				",sales_charge_tickets_no " +
    				",SUM(purchase_price) AS purchase_price " +		//購入金額
    				",SUM(available_price) AS available_price " +	//利用可能金額
    			"FROM sales_charge_tickets_history " +
    			"WHERE company_cd = /*companyCd*/ " +
    			"AND processed_flg = true " +
    			"AND charge_date >= /*schEndMonth*/ " +
    			"GROUP BY company_cd, sct_office_cd, sct_term_id, sales_charge_tickets_no " +
    			"ORDER BY company_cd, sct_office_cd, sct_term_id, sales_charge_tickets_no " +
    		") scth1 " +
    		"ON scth1.company_cd = sct.company_cd " +
    		"AND scth1.sct_office_cd = sct.office_cd " +
    		"AND scth1.sct_term_id = sct.term_id " +
    		"AND scth1.sales_charge_tickets_no = sct.sales_charge_tickets_no " +

    		"LEFT JOIN ( " +
    			"SELECT " +
    				"company_cd " +
    				",sct_office_cd " +
    				",sct_term_id " +
    				",sales_charge_tickets_no " +
    				",MAX(charge_date) AS charge_date " +		//チャージ年月日
    			"FROM sales_charge_tickets_history " +
    			"WHERE company_cd = /*companyCd*/ " +
    			"AND processed_flg = true " +
    			"AND charge_date < /*schEndMonth*/ " +
    			"GROUP BY company_cd, sct_office_cd, sct_term_id, sales_charge_tickets_no " +
    			"ORDER BY company_cd, sct_office_cd, sct_term_id, sales_charge_tickets_no " +
    		") scth2 " +
    		"ON scth2.company_cd = sct.company_cd " +
    		"AND scth2.sct_office_cd = sct.office_cd " +
    		"AND scth2.sct_term_id = sct.term_id " +
    		"AND scth2.sales_charge_tickets_no = sct.sales_charge_tickets_no " +

    		"LEFT JOIN ( " +
    			"SELECT " +
    				"t1.company_cd " +
    				",t1.sct_office_cd " +
    				",t1.sct_term_id " +
    				",t1.sales_charge_tickets_no " +
    				",SUM(t1.used_price) AS used_price " +			//利用済み金額
    			"FROM sales_charge_tickets_used_history t1 " +
    			"inner join sales t2 on " +
    			"(t2.company_cd = t1.company_cd and t2.office_cd = t1.office_cd and t2.sal_term_id = t1.term_id and t2.sales_no = t1.sales_no ) " +
    			"WHERE t1.company_cd = /*companyCd*/ " +
    			"AND t1.processed_flg = true " +
    			"AND t2.sal_open_date >= /*schEndMonth*/ " +
    			"GROUP BY t1.company_cd, t1.sct_office_cd, t1.sct_term_id, t1.sales_charge_tickets_no " +
    			"ORDER BY t1.company_cd, t1.sct_office_cd, t1.sct_term_id, t1.sales_charge_tickets_no " +
    		") sctuh " +
    		"ON sctuh.company_cd = sct.company_cd " +
    		"AND sctuh.sct_office_cd = sct.office_cd " +
    		"AND sctuh.sct_term_id = sct.term_id " +
    		"AND sctuh.sales_charge_tickets_no = sct.sales_charge_tickets_no " +

    		"LEFT JOIN ( " +
    			"SELECT company_cd, sal_kaiin_no, MAX(sal_open_date) AS sal_open_date " +
    			"FROM sales " +
    			"WHERE company_cd = /*companyCd*/ " +
    			"AND sal_open_date < /*schEndMonth*/ " +
    			"GROUP BY company_cd, sal_kaiin_no " +
    		") s " +
    		"ON s.company_cd = sct.company_cd " +
    		"AND s.sal_kaiin_no = sct.kaiin_no " +

		"/*END*/" +

		"WHERE sct.delete_flag = false " +
		"AND sct.company_cd = /*companyCd*/ " +
		"/*IF schEndMonth != null*/AND coalesce(his.min_charge_date, sct.lastest_charge_date) < /*schEndMonth*//*END*/ " +

		//会員番号
		"/*IF kaiinNo != null*/and k.kya_public_kaiin_no like /*kaiinNo*/ || '%'/*END*/ " +

		//顧客名
		"/*IF kyaName != null*/" +
		"AND ((replace(replace( " +
		"translate(lower(sct.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
		", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%') " +
		"OR ((replace(replace( " +
        "translate(lower(k.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
        ", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%') " +
        "OR (replace(replace(k.kya_furigana, '　', ''), ' ', '') LIKE '%' || /*kyaName*/'aaa' || '%')))/*END*/ " +

        //ｼｽﾃﾑ商品ｺｰﾄﾞ
		"/*IF goodsId != null*/and sct.goods_id = /*goodsId*//*END*/ " +

		//ﾁｹｯﾄ名
		"/*IF ticketsName != null*/and sct.goods_name like '%' || /*ticketsName*/ || '%'/*END*/ " +

		//購入店舗
		"/*IF officeCd != null*/and sct.office_cd = /*officeCd*//*END*/ " +
	    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の検索条件
        "AND hu.ha_user_id = /*haUserId*/ " +
        "/*END*/ " +

		//担当者
		"/*IF salesGoodsTantouName != null*/and COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) like '%' || /*salesGoodsTantouName*/ || '%'/*END*/ " +

		//有効期限
		"/*IF limitDate != null*/and to_char(sct.limit_date, 'yyyymm') = /*limitDate*//*END*/ " +
		//期限切
		"/*IF !limitOverFlg*/" +
			"/*IF schEndMonth != null*/" +
				"AND (sct.limit_date is null or to_char(sct.limit_date, 'yyyymm') >= to_char(CAST(/*schEndMonth*/ AS date) - CAST('1 month' AS INTERVAL), 'yyyymm')) " +
			"-- ELSE " +
				"AND (sct.limit_date is null or to_char(sct.limit_date, 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd')) " +
			"/*END*/" +
		"/*END*/ " +
		//使用済
		"/*IF !usesFlg*/" +
			"/*IF schEndMonth != null*/" +
				"AND (sct.total_available_price - COALESCE(scth1.available_price, 0)) - (sct.total_used_price - COALESCE(sctuh.used_price, 0)) > 0 " +
			"-- ELSE " +
				"AND sct.total_available_price - sct.total_used_price > 0" +
			"/*END*/" +
		"/*END*/ " +

		// 契約日 検索期間開始
		"/*IF schContractDateSta != null*/AND coalesce(his.min_charge_date, sct.lastest_charge_date) >= CAST(/*schContractDateSta*/ AS date)/*END*/ " +
		// 契約日 検索期間終了
		"/*IF schContractDateEnd != null*/AND coalesce(his.min_charge_date, sct.lastest_charge_date) <= CAST(/*schContractDateEnd*/ AS date)/*END*/ " +

		// 最終来店日からの経過日数(n日以上経過)
		"/*IF schNumberOfDaysElapsed != null*/AND CAST(k.kya_last_purchase_date AS date) + /*schNumberOfDaysElapsed*/ <= current_date/*END*/ " +	//

		//有効期限切れ 検索期間開始
		"/*IF schExpiredSta != null*/AND CAST(sct.limit_date AS date) >= CAST(/*schExpiredSta*/ AS date) /*END*/ " +
		//有効期限切れ 検索期間終了
		"/*IF schExpiredEnd != null*/AND CAST(sct.limit_date AS date)  <= CAST(/*schExpiredEnd*/ AS date) /*END*/ " +
		//有効期限切れ 検索期間開始・検索期間終了
		"/*IF schExpiredSta != null || schExpiredEnd != null*/AND sct.total_available_price > sct.total_used_price /*END*/ "

		// #1906 購入時の金種での検索条件を追加
		+ "/*IF paymentType == 1*/ " // 支払い金種：現金の場合
		+ "and vd.sad_sale_proceeds_cash != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 2*/ " // 支払い金種：クレジットの場合
		+ "and vd.sad_sale_proceeds_credit != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 3*/ " // 支払い金種：商品券の場合
		+ "and vd.sad_sale_proceeds_ticket != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 4*/ " // 支払い金種：チャージの場合
		+ "and vd.sad_use_charge != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 5*/ " // 支払い金種：ポイント現金の場合
		+ "and vd.sad_use_point != 0 "
		+ "/*END*/ "
		// #1906 購入時の金種での検索条件を追加

		// **** 2018/7/2 追加(start)
		+ "/*IF paymentType == 6*/ " // 支払い金種：送金の場合
		+ "and COALESCE(vd.sad_receivable_remittance, 0) !=0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 7*/ " // 支払い金種：振込の場合
		+ "and COALESCE(vd.sad_receivable_transfer, 0) !=0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 8*/ " // 支払い金種：振替の場合
		+ "and COALESCE(vd.sad_receivable_change, 0) !=0 "
		+ "/*END*/ "
		// **** 2018/7/2 追加(end)

		// **** 2018/7/6 追加(start)
        + "/*IF paymentType == 2 && cardTypeCd != null*/"
        + "and ct.card_type_cd = /*cardTypeCd*/ "
        + "/*END*/"
		// **** 2018/7/6 追加(end)

		;

	/**
	 * チャージチケットの件数
	 *
	 * @param companyCd				会社ｺｰﾄﾞ
	 * @param kaiinNo					ｼｽﾃﾑ会員番号
	 * @param kyaName					顧客名
	 * @param goodsId					ｼｽﾃﾑ商品ｺｰﾄﾞ
	 * @param ticketsName				ﾁｹｯﾄ名
	 * @param salesGoodsTantouName		担当者
	 * @param limitDate				最終来店日からの経過日数(n日以上経過)
	 * @param usesLimitOverFlg			期限切・使用済
	 * @param schContractDateSta		初回購入日(開始)
	 * @param schContractDateEnd		初回購入日(終了)
	 * @param schExpiredSta			有効期限切れ
	 * @param schExpiredEnd			有効日(開始)日(開始)期限切れ
	 * @param schNumberOfDaysElapsed	最終来店日からの経過日数(n日以上経過)
	 * @param schEndMonth				n月時点
	 * @return
	 */
	@Sql(
        "select count(1) " +

        SELECT_TICKET_WITH_DELETEABLE_FLG

		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd"
					,"salesGoodsTantouName", "limitDate", "limitOverFlg", "usesFlg"
					,"schContractDateSta","schContractDateEnd"
					,"schExpiredSta","schExpiredEnd"
					,"schNumberOfDaysElapsed"
					,"schEndMonth", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd"
				})
	public int selectCntTicketWithDeleteableFlg(
			Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd
			,String salesGoodsTantouName , String limitDate, boolean limitOverFlg, boolean usesFlg
			,Date schContractDateSta,Date schContractDateEnd,Date schExpiredSta,Date schExpiredEnd
			,Integer schNumberOfDaysElapsed
			,Timestamp schEndMonth, String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd
			);

	/**
	 * 利用済チケット数、削除可否を含んだコースチケットの検索
	 * 以下、削除可能の条件
	 * 販売済チャージチケット履歴、販売済チャージチケット利用済み履歴が存在しなければ削除可能
	 * @param companyCd				会社ｺｰﾄﾞ
	 * @param kaiinNo					ｼｽﾃﾑ会員番号
	 * @param kyaName					顧客名
	 * @param goodsId					ｼｽﾃﾑ商品ｺｰﾄﾞ
	 * @param ticketsName				ﾁｹｯﾄ名
	 * @param salesGoodsTantouName		担当者
	 * @param limitDate				最終来店日からの経過日数(n日以上経過)
	 * @param usesLimitOverFlg			期限切・使用済
	 * @param schContractDateSta		初回購入日(開始)
	 * @param schContractDateEnd		初回購入日(終了)
	 * @param schExpiredSta			有効期限切れ
	 * @param schExpiredEnd			有効日(開始)日(開始)期限切れ
	 * @param schNumberOfDaysElapsed	最終来店日からの経過日数(n日以上経過)
	 * @param schEndMonth				n月時点
	 * @param sortType					ソート区分
	 * @param dispCntFrom				開始行
	 * @param dispCnt					行数
	 * @return
	 */
	@Sql(
		"SELECT " +
			"sct.company_cd " +
			",sct.office_cd " +
			",sct.term_id " +

			// 2018/6/29 (start)
			",sad.sales_no " +
			",sad.sales_details_no " +
			// 2018/6/29 (end)

			",sct.sales_charge_tickets_no " +
			",sct.goods_id " +
			",coalesce(his.min_charge_date, sct.lastest_charge_date) as min_charge_date " + 							// 初回購入日
			",sct.limit_date " + 																						// 有効期限
			",COALESCE(o.of_s_name, oop.of_name) AS of_name_disp " + 													// 購入店舗名
			",COALESCE(sad.sales_goods_tantou_id, sct.tantou_id) AS sales_goods_tantou_id " +
			",COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) AS sales_goods_tantou_name " + 					// 担当者
			",g.gds_public_goods_cd " + 																				// 商品ｺｰﾄﾞ
			",sct.tickets_no_remarks " + 																				// チケットID
			",sct.goods_name " +																						// チケット名
			",k.kya_kaiin_no AS kaiin_no" +																					// 会員番号
			",sct.kya_name " +																							// 顧客名
			"/*IF schEndMonth == null*/" +
				",sct.lastest_charge_date " +																			// 最後のチャージ
			"-- ELSE " +
				",scth2.charge_date AS lastest_charge_date" +															// 最後のチャージ
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",sct.total_purchase_price " +																			// 購入金額累計
			"-- ELSE " +
				",sct.total_purchase_price - COALESCE(scth1.purchase_price, 0) AS total_purchase_price " +				// 購入金額累計
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",sct.total_available_price " +																			// 利用可能金額累計
			"-- ELSE " +
				",sct.total_available_price - COALESCE(scth1.available_price, 0) AS total_available_price " +			// 利用可能金額累計
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",sct.total_used_price " +																				// 利用額
			"-- ELSE " +
				",sct.total_used_price - COALESCE(sctuh.used_price, 0) AS total_used_price" + 							// 利用額
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",sct.total_available_price - sct.total_used_price AS availableAmount " + 								// 利用可能金額
			"-- ELSE " +
				",(sct.total_available_price - COALESCE(scth1.available_price, 0)) - " +
					"(sct.total_used_price - COALESCE(sctuh.used_price, 0)) AS availableAmount " +						// 利用可能金額
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",CASE WHEN CAST(sct.total_available_price AS double precision) != 0 THEN " +
					"round_up(sct.total_purchase_price * (CAST(sct.total_used_price AS double precision) / " +
					"CAST(sct.total_available_price AS double precision))) " +
					"ELSE 0 END AS purchaseAmountAvailableMinutes " +													// 購入金額利用分
			"-- ELSE " +
				",CASE WHEN CAST((sct.total_available_price - COALESCE(scth1.available_price, 0)) AS double precision) != 0 THEN " +
					"round_up((sct.total_purchase_price - COALESCE(scth1.purchase_price, 0)) * " +
					"(CAST((sct.total_used_price - COALESCE(sctuh.used_price, 0)) AS double precision) / " +
					"CAST((sct.total_available_price - COALESCE(scth1.available_price, 0)) AS double precision))) " +
					"ELSE 0 END AS purchaseAmountAvailableMinutes " +													// 購入金額利用分
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",CASE WHEN CAST(sct.total_available_price AS double precision) != 0 THEN " +
					"sct.total_purchase_price - round_up(sct.total_purchase_price * (CAST(sct.total_used_price AS double precision) / " +
					"CAST(sct.total_available_price AS double precision))) " +
					"ELSE 0 END AS purchasePriceBalance " +																// 購入金額残高
			"-- ELSE " +
				",CASE WHEN CAST((sct.total_available_price - COALESCE(scth1.available_price, 0)) AS double precision) != 0 THEN " +
					"(sct.total_purchase_price - COALESCE(scth1.purchase_price, 0)) - " +
					"round_up((sct.total_purchase_price - COALESCE(scth1.purchase_price, 0)) * " +
					"(CAST((sct.total_used_price - COALESCE(sctuh.used_price, 0)) AS double precision) / " +
					"CAST((sct.total_available_price - COALESCE(scth1.available_price, 0)) AS double precision))) " +
					"ELSE 0 END AS purchasePriceBalance " +																// 購入金額残高
			"/*END*/" +
			"/*IF schEndMonth == null*/" +
				",k.kya_last_purchase_date AS lastVisitDate " +																// 最終来店日
			"-- ELSE " +
				",s.sal_open_date AS lastVisitDate " +																		// 最終来店日
			"/*END*/" +
			//",CASE WHEN his.sales_history_cnt is null and uhis.sales_used_history_cnt is null THEN true " +
			//	"else false end as deleteable_flg " +
			",NOT EXISTS( " +
				"SELECT * " +
				"FROM sales_charge_tickets_history scth " +
				"WHERE scth.company_cd = /*companyCd*/ " +
				"AND sct.company_cd = scth.company_cd " +
				"AND sct.office_cd = scth.sct_office_cd " +
				"AND sct.term_id = scth.sct_term_id " +
				"AND sct.sales_charge_tickets_no = scth.sales_charge_tickets_no " +
				"AND EXISTS( " +
					"SELECT * " +
					"FROM sales_details sd " +
					"WHERE sd.company_cd = /*companyCd*/ " +
					"AND scth.company_cd = sd.company_cd " +
					"AND scth.office_cd = sd.office_cd " +
					"AND scth.term_id = sd.sad_term_id " +
					"AND scth.sales_no = sd.sales_no " +
					"AND scth.sales_details_no = sd.sales_details_no " +
				") " +
			") " +
			"AND uhis.sales_used_history_cnt IS NULL AS deleteable_flg " +

			// 2018/6/29 金種追加及びつい既存の金額加算のため変更
			// #1906 購入時の金種での検索条件を追加
			//  ", COALESCE(vd.sad_sale_proceeds_cash, 0) AS sad_sale_proceeds_cash "     // 現金での購入金額
			// + ", COALESCE(vd.sad_sale_proceeds_credit, 0) AS sad_sale_proceeds_credit " // クレジットカードでの購入金額
			// + ", COALESCE(vd.sad_sale_proceeds_ticket, 0) AS sad_sale_proceeds_ticket " // 商品券での購入金額
			// + ", COALESCE(vd.sad_use_point, 0) AS sad_use_point "                       // 購入時の利用ポイント
			// + ", COALESCE(vd.sad_use_charge, 0) AS sad_use_charge " +                   // チャージチケットでの購入金額
			// #1906 購入時の金種での検索条件を追加

			// ポイント、チャージチケットは従来のまま設定
			/* ------ 追加 ------ (start) */
			// 現金での購入金額＋売掛入金金額
//			", COALESCE(vd.sad_sale_proceeds_cash, 0) + COALESCE(hpd_total.total_receivable_cash, 0) AS sad_sale_proceeds_cash "
			// クレジットカードでの購入金額＋売掛入金金額
//			+ ", COALESCE(vd.sad_sale_proceeds_credit, 0) + COALESCE(hpd_total.total_receivable_credit, 0) AS sad_sale_proceeds_credit "
			// 商品券での購入金額＋売掛入金金額
//			+ ", COALESCE(vd.sad_sale_proceeds_ticket, 0) + COALESCE(hpd_total.total_receivable_ticket, 0) AS sad_sale_proceeds_ticket "
			// 購入時の利用ポイント（従来と同一）
//			+ ", COALESCE(vd.sad_use_point, 0) AS sad_use_point "
			// チャージチケットでの購入金額（従来と同一）
//			+ ", COALESCE(vd.sad_use_charge, 0) AS sad_use_charge "
			// 送金での売掛入金金額
//			+ ", COALESCE(hpd_total.total_receivable_remittance, 0) AS sad_receivable_remittance "
			// 振込での売掛入金金額
//			+ ", COALESCE(hpd_total.total_receivable_transfer, 0) AS sad_receivable_transfer "
			// 振替での売掛入金金額
//			+ ", COALESCE(hpd_total.total_receivable_change, 0) AS sad_receivable_change " +
			// 売掛金額合計（現在は未使用）
			// + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
			/* ------ 追加 ------ (end) */

			// ポイント、チャージチケットは従来のまま設定
			/* ------ 追加 ------ (start) */
			// 現金での購入金額＋売掛入金金額
			", COALESCE(vd.sad_sale_proceeds_cash, 0) AS sad_sale_proceeds_cash "
			// クレジットカードでの購入金額＋売掛入金金額
			+ ", COALESCE(vd.sad_sale_proceeds_credit, 0) AS sad_sale_proceeds_credit "
			// 商品券での購入金額＋売掛入金金額
			+ ", COALESCE(vd.sad_sale_proceeds_ticket, 0) AS sad_sale_proceeds_ticket "
			// 購入時の利用ポイント（従来と同一）
			+ ", COALESCE(vd.sad_use_point, 0) AS sad_use_point "
			// チャージチケットでの購入金額（従来と同一）
			+ ", COALESCE(vd.sad_use_charge, 0) AS sad_use_charge "
			// 送金での売掛入金金額
			+ ", COALESCE(vd.sad_receivable_remittance, 0) AS sad_receivable_remittance "
			// 振込での売掛入金金額
			+ ", COALESCE(vd.sad_receivable_transfer, 0) AS sad_receivable_transfer "
			// 振替での売掛入金金額
			+ ", COALESCE(vd.sad_receivable_change, 0) AS sad_receivable_change " +
			// 売掛金額合計（現在は未使用）
			// + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
			/* ------ 追加 ------ (end) */

			SELECT_TICKET_WITH_DELETEABLE_FLG +

		// ソートタイプ－有効期限
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMITDATE_ASC*/ORDER BY sct.limit_date ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMITDATE_DESC*/ORDER BY sct.limit_date DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－購入店舗
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_ASC*/ORDER BY o.of_sort_no is null, o.of_sort_no ASC, sct.office_cd ASC, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_DESC*/ORDER BY o.of_sort_no is not null, o.of_sort_no DESC, sct.office_cd DESC, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－担当者
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_ASC*/ORDER BY sad.sales_goods_tantou_name ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_DESC*/ORDER BY sad.sales_goods_tantou_name DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－ﾁｹｯﾄID
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_ASC*/ORDER BY sct.tickets_no_remarks is null, sct.tickets_no_remarks ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_DESC*/ORDER BY sct.tickets_no_remarks is not null, sct.tickets_no_remarks DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－ﾁｹｯﾄ名
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY sct.goods_name ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY sct.goods_name DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－顧客名
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY sct.kya_name ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY sct.kya_name DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－最後のチャージ
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LASTESTCHARGEDATE_ASC*/ORDER BY sct.lastest_charge_date ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LASTESTCHARGEDATE_DESC*/ORDER BY sct.lastest_charge_date DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		// ソートタイプ－最終来店日
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_VISIT_DATE_ASC*/ORDER BY k.kya_last_purchase_date IS NULL ASC, k.kya_last_purchase_date ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +
		"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_VISIT_DATE_DESC*/ORDER BY k.kya_last_purchase_date IS NULL ASC, k.kya_last_purchase_date DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no DESC/*END*/ " +

		"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"


		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd"
					,"salesGoodsTantouName", "limitDate", "limitOverFlg", "usesFlg"
					,"schContractDateSta","schContractDateEnd"
					,"schExpiredSta","schExpiredEnd"
					,"schNumberOfDaysElapsed"
					,"schEndMonth", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd"
					,"sortType", "dispCntFrom", "dispCnt" })
	public List<SalesChargeTicketsDto> selectTicketWithDeleteableFlg(
			Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd
			,String salesGoodsTantouName, String limitDate, boolean limitOverFlg, boolean usesFlg
			,Date schContractDateSta,Date schContractDateEnd
			,Date schExpiredSta,Date schExpiredEnd
			,Integer schNumberOfDaysElapsed
			,Timestamp schEndMonth, String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd
			,String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 解約済チャージチケット
	 */
	public static final String SELECT_CANCEL_CHARGE_TICKET_FLG =
        "select " +
        " * " +
        "from (" +

	        "select " +
	        " sct.*, " +
	        " k.kya_public_kaiin_no, " +
	        " k.kya_name, " +
	        " k.kya_furigana, " +
	        " oop.of_name, " +
	        " his.sales_no, " +
	        " his.sales_details_no, " +
//	        " sad.sales_goods_tantou_id, " +
//	        " sad.sales_goods_tantou_name, " +
	        "COALESCE(sad.sales_goods_tantou_id, sct.tantou_id) AS sales_goods_tantou_id, " +
	        "COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) AS sales_goods_tantou_name, " +
	        " hp.receivable_completed_flg, " +
	        " o.of_s_name, " +
	        " o.of_sort_no, " +
	        " sa.sal_sale_proceeds, " +
	        " sa.sal_group_no, " +
	        " coalesce(first_his.min_charge_date, sct.lastest_charge_date) as min_charge_date, " +

	        " row_number() over (" +
	        "  partition by sct.company_cd, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no" +
	        "  order by sct.company_cd, sct.office_cd, sct.term_id, sct.sales_charge_tickets_no, his.reg_date" +
	        " ) as rownum " +

	        // #1906 購入時の金種での検索条件を追加
			  ", COALESCE(vd.sad_sale_proceeds_cash, 0) AS sad_sale_proceeds_cash "     // 現金での購入金額
			+ ", COALESCE(vd.sad_sale_proceeds_credit, 0) AS sad_sale_proceeds_credit " // クレジットカードでの購入金額
			+ ", COALESCE(vd.sad_sale_proceeds_ticket, 0) AS sad_sale_proceeds_ticket " // 商品券での購入金額
			+ ", COALESCE(vd.sad_use_point, 0) AS sad_use_point "                       // 購入時の利用ポイント
			+ ", COALESCE(vd.sad_use_charge, 0) AS sad_use_charge " +                   // チャージチケットでの購入金額
			// #1906 購入時の金種での検索条件を追加

			// 2018/7/5 追加(start)
			", COALESCE(vd.sad_receivable_remittance, 0) AS sad_receivable_remittance "
			+ ", COALESCE(vd.sad_receivable_transfer, 0) AS sad_receivable_transfer "
			+ ", COALESCE(vd.sad_receivable_change, 0) AS sad_receivable_change " +
			// 2018/7/5 追加(end)

	        "from " +
	        " sales_charge_tickets sct " +

		    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の結合条件
	        "INNER JOIN tenpo_group_mapping tgm " +
		    "ON sct.company_cd = tgm.company_cd " +
	        "AND sct.office_cd = tgm.office_cd " +
		    "INNER JOIN hansoku_user hu " +
	        "ON hu.company_cd = tgm.company_cd " +
		    "AND hu.tenpo_group_no = tgm.tenpo_group_no " +
	        "/*END*/ " +

	        "left outer join " +
	        " kokyaku k on (" +
	        "  sct.company_cd = k.company_cd " +
	        "  and sct.kaiin_no = k.kya_kaiin_no" +
	        " ) " +
	        "left outer join " +
	        " office_of_period oop on (" +
	        "  oop.office_cd = sct.office_cd " +
	        "  and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') " +
	        "  and to_char(oop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')" +
	        " ) " +

	        "left outer join " +
	        " sales_charge_tickets_history his on (" +
	        "  his.company_cd = sct.company_cd  " +
	        "  and his.sct_office_cd = sct.office_cd  " +
	        "  and his.sct_term_id = sct.term_id  " +
	        "  and his.sales_charge_tickets_no = sct.sales_charge_tickets_no  " +
	        " ) " +

	        "left outer join " +
	        " sales_details sad on (" +
	        "  sad.company_cd = his.company_cd  " +
	        "  and sad.office_cd = his.sct_office_cd  " +
	        "  and sad.sad_term_id  = his.sct_term_id  " +
	        "  and sad.sales_no = his.sales_no  " +
	        "  and sad.sales_details_no = his.sales_details_no  " +
	        " ) " +

	        "left outer join " +
	        " hire_purchase hp on (" +
	        "  hp.company_cd = his.company_cd  " +
	        "  and hp.office_cd = his.sct_office_cd  " +
	        "  and hp.term_id  = his.sct_term_id  " +
	        "  and hp.sales_no = his.sales_no  " +
	        "  and hp.sales_details_no = his.sales_details_no  " +
	        " ) " +

	        "left outer join " +
	        " office as o on (" +
	        "  o.office_cd = sct.office_cd " +
	        " ) " +

			"left outer join " +
			" sales sa on ( " +
			"  sa.company_cd = sct.company_cd " +
			"  and sa.office_cd = sct.cancel_office_cd " +
			"  and sa.sal_term_id = sct.cancel_term_id " +
			"  and sa.sales_no = sct.cancel_sales_no " +
			" ) " +

			// #1906 購入時の金種での検索条件を追加
			  " /*IF paymentType == null*/"
			+ " LEFT JOIN (" // 支払い金種の条件指定がない場合、インポートチケットも検索対象とするため外部結合とする
			+ " /*END*/"
			+ " /*IF paymentType != null*/"
			+ " INNER JOIN (" // 支払い金種の条件指定がある場合、売上が発生していないインポートチケットは検索除外とするため内部結合とする
			+ " /*END*/"
			+ V_SALES_DETAILS
			+            ") vd"
			+   " ON vd.company_cd = sct.company_cd"
			+  " AND vd.office_cd = sct.office_cd"
			+  " AND vd.term_id = sct.term_id"
			+  " AND vd.sales_charge_tickets_no = sct.sales_charge_tickets_no"

			// 2018/7/9 変更 ------------------------------------------------------------------------------------(start)
			// + " /*IF cardTypeCd != null*/"
			// + " INNER JOIN (" + SalesCreditDao.V_CARD_TYPE + " ) ct"
			// +   " ON ct.company_cd = sct.company_cd"
			// +  " AND ct.office_cd = sct.office_cd"
			// +  " AND ct.term_id = sct.term_id"
			// +  " AND ct.sales_charge_tickets_no = sct.sales_charge_tickets_no"
			// +  " AND ct.card_type_cd = /*cardTypeCd*/"
			// + " /*END*/" +
			// #1906 購入時の金種での検索条件を追加

			+ " /*IF cardTypeCd != null*/"
			+ " LEFT JOIN (" + SalesCreditDao.V_CARD_TYPE + " ) ct"
			+   " ON ct.company_cd = sct.company_cd"
			+  " AND ct.office_cd = sct.office_cd"
			+  " AND ct.term_id = sct.term_id"
			+  " AND ct.sales_charge_tickets_no = sct.sales_charge_tickets_no"
			+ " /*END*/" +
			// 2018/7/9 変更 --------------------------------------------------------------------------------------(end)

    		// チャージ回数と初回購入時の売上番号/売上明細番号を取得する
    		"LEFT JOIN ( " +
				"SELECT " +
					"t1.company_cd, " +
					"t1.sct_office_cd,   " +
					"t1.sct_term_id, " +
					"t1.sales_charge_tickets_no, " +
					"min(t1.charge_date) as min_charge_date " +
				"FROM sales_charge_tickets_history t1 " +
				"WHERE t1.company_cd = /*companyCd*/ " +
                "and t1.purchase_price >= 0 " +
                "and not exists ( " +
                "select 1 from sales where " +
                "sales.company_cd = t1.company_cd " +
                "and sales.sal_returned_office_cd = t1.office_cd " +
                "and sales.sal_returned_term_id = t1.term_id " +
                "and sales.sal_returned_resheet_no = t1.sales_no " +
                ")" +
				"GROUP BY t1.company_cd, t1.sct_office_cd, t1.sct_term_id, t1.sales_charge_tickets_no " +
    		") AS first_his " +
    		"ON ( " +
    			"sct.company_cd = first_his.company_cd  " +
    			"AND sct.office_cd = first_his.sct_office_cd  " +
    			"AND sct.term_id = first_his.sct_term_id  " +
    			"AND sct.sales_charge_tickets_no = first_his.sales_charge_tickets_no  " +
    		") " +

	        "where " +
	        " sct.delete_flag = true " +
	        " and sct.company_cd = /*companyCd*/ " +

			"/*IF kaiinNo != null*/" +
			" and k.kya_public_kaiin_no like /*kaiinNo*/ || '%'" +
			"/*END*/ " +

			"/*IF kyaName != null*/" +
			" and (" +
			"  (" +
			"   replace(" +
			"    replace( " +
			"     translate(" +
			"      lower(sct.kya_name)," +
			"      'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ'," +
			"      'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz'" +
			"     )," +
			"     '　'," +
			"     ''" +
			"    )," +
			"    ' '," +
			"    ''" +
			"   ) LIKE '%' || /*kyaName*/ || '%'" +
			"  ) " +
			"  or " +
	        "  (" +
	        "   (" +
	        "    replace(" +
	        "     replace( " +
	        "      translate(" +
	        "       lower(k.kya_name)," +
	        "       'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ'," +
	        "       'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz'" +
	        "      )," +
	        "      '　'," +
	        "      ''" +
	        "     )," +
	        "     ' '," +
	        "     ''" +
	        "    ) LIKE '%' || /*kyaName*/ || '%'" +
	        "   ) " +
	        "   or " +
	        "   (" +
	        "    replace(" +
	        "     replace(" +
	        "      k.kya_furigana," +
	        "      '　'," +
	        "      ''" +
	        "     )," +
	        "     ' '," +
	        "     ''" +
	        "    ) LIKE '%' || /*kyaName*/'aaa' || '%'" +
	        "   )" +
	        "  )" +
	        " )" +
	        "/*END*/ " +

			"/*IF ticketsName != null*/" +
			" and sct.goods_name like '%' || /*ticketsName*/ || '%'" +
			"/*END*/ " +

			"/*IF officeCd != null*/" +
			" and sct.office_cd = /*officeCd*/" +
			"/*END*/ " +
		    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の検索条件
	        "AND hu.ha_user_id = /*haUserId*/ " +
	        "/*END*/ " +

//			"/*IF salesGoodsTantouName != null*/" +
//			" and sad.sales_goods_tantou_name like '%' || /*salesGoodsTantouName*/ || '%'" +
//			"/*END*/ " +
			"/*IF salesGoodsTantouName != null*/and COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) like '%' || /*salesGoodsTantouName*/ || '%'/*END*/ " +

			"/*IF regDateFr != null*/ " +
			" and to_char(coalesce(first_his.min_charge_date, sct.lastest_charge_date), 'yyyymmdd') >= /*regDateFr*/ " +
			"/*END*/ " +

			"/*IF regDateTo != null*/ " +
			" and to_char(coalesce(first_his.min_charge_date, sct.lastest_charge_date), 'yyyymmdd') <= /*regDateTo*/ " +
			"/*END*/ " +

			"/*IF cancelDateFr != null*/ " +
			" and to_char(coalesce(sct.cancel_date, sct.upd_date), 'yyyymmdd') >= /*cancelDateFr*/ " +
			"/*END*/ " +

			"/*IF cancelDateTo != null*/ " +
			" and to_char(coalesce(sct.cancel_date, sct.upd_date), 'yyyymmdd') <= /*cancelDateTo*/ " +
			"/*END*/ " +

			// #1906 購入時の金種での検索条件を追加
			"/*IF paymentType == 1*/ " // 支払い金種：現金の場合
			// + "and vd.sad_sale_proceeds_cash != 0 "		2018/7/9 下記に変更
			+ " and COALESCE(vd.sad_sale_proceeds_cash, 0) != 0 "
			+ "/*END*/ "
			+ "/*IF paymentType == 2*/ " // 支払い金種：クレジットの場合
			// + "and vd.sad_sale_proceeds_credit != 0 "	2018/7/9 下記に変更
			+ " and COALESCE(vd.sad_sale_proceeds_credit, 0) != 0 "
			+ "/*END*/ "
			+ "/*IF paymentType == 3*/ " // 支払い金種：商品券の場合
			// + "and vd.sad_sale_proceeds_ticket != 0 "	2018/7/9 下記に変更
			+ " and COALESCE(vd.sad_sale_proceeds_ticket, 0) != 0 "
			+ "/*END*/ "
			+ "/*IF paymentType == 4*/ " // 支払い金種：チャージの場合
			+ " and COALESCE(vd.sad_use_charge, 0) != 0 "
			+ "/*END*/ "
			+ "/*IF paymentType == 5*/ " // 支払い金種：ポイント現金の場合
			+ " and COALESCE(vd.sad_use_point, 0) != 0 "
			+ "/*END*/ "
			// #1906 購入時の金種での検索条件を追加

			// **** 2018/7/9 追加(start)
			+ "/*IF paymentType == 6*/ " // 支払い金種：送金の場合
			+ " and COALESCE(vd.sad_receivable_remittance, 0) != 0 "
			+ "/*END*/ "
			+ "/*IF paymentType == 7*/ " // 支払い金種：振込の場合
			+ " and COALESCE(vd.sad_receivable_transfer, 0) != 0 "
			+ "/*END*/ "
			+ "/*IF paymentType == 8*/ " // 支払い金種：振替の場合
			+ " and COALESCE(vd.sad_receivable_change, 0) != 0 "
			+ "/*END*/ "

			+ "/*IF paymentType == 2 && cardTypeCd != null*/"
			+ "and ct.card_type_cd = /*cardTypeCd*/ "
			+ "/*END*/" +
			// **** 2018/7/9 追加(end)

		") v " +
		"where " +
		" rownum = 1 ";

	/**
	 * 解約済みチャージチケットの件数
	 * @param companyCd
	 * @param kaiinNo
	 * @param kyaName
	 * @param goodsId
	 * @param ticketsName
	 * @param officeCd
	 * @param salesGoodsTantouName
	 * @param regDateFr
	 * @param regDateTo
	 * @param cancelDateFr
	 * @param cancelDateTo
	 * @return
	 */
	@Sql(
        "select count(1) from (" +

        SELECT_CANCEL_CHARGE_TICKET_FLG +

        ") v"
		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd", "salesGoodsTantouName", "regDateFr", "regDateTo", "cancelDateFr", "cancelDateTo", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd" })
	public int selectCancelChargeTicketCnt(Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd, String salesGoodsTantouName, String regDateFr, String regDateTo, String cancelDateFr, String cancelDateTo, String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd);

	/**
	 * 解約済みチャージチケットの検索
	 * 以下、削除可能の条件
	 * 販売済チャージチケット履歴、販売済チャージチケット利用済み履歴が存在しなければ削除可能
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "select " +

		// 2018/7/5
		// ------------------------------------------------------------------------------------------------------------- 追加(start)
		// 現金での購入金額＋売掛入金金額
		"  COALESCE(v.sad_sale_proceeds_cash, 0) as sad_sale_proceeds_cash, "
		// クレジットカードでの購入金額＋売掛入金金額
		+ " COALESCE(v.sad_sale_proceeds_credit, 0) as sad_sale_proceeds_credit, "
		// 商品券での購入金額＋売掛入金金額
		+ " COALESCE(v.sad_sale_proceeds_ticket, 0) as sad_sale_proceeds_ticket, "
		// 購入時の利用ポイント（従来と同一）sad_use_point
		+ " COALESCE(v.sad_use_point, 0) as sad_use_point, "
		// チャージチケットでの購入金額（従来と同一） sad_use_charge
		+ " COALESCE(v.sad_use_charge, 0) as sad_use_charge, "
		// 送金での売掛入金金額
		+ " COALESCE(v.sad_receivable_remittance, 0) AS sad_receivable_remittance, "
		// 振込での売掛入金金額
		+ " COALESCE(v.sad_receivable_transfer, 0) AS sad_receivable_transfer, "
		// 振替での売掛入金金額
		+ " COALESCE(v.sad_receivable_change, 0) AS sad_receivable_change, " +
		// 売掛金額合計（現在は未使用）
		// + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
		// ------------------------------------------------------------------------------------------------------------- 追加(end)

        "v.*, " +
        "coalesce(v.cancel_date, v.upd_date) as cancel_date_disp, " +
        "v.total_available_price - v.total_used_price as useable_price, " + // 利用可能金額
//        "v.of_name, " +
//        "v.sales_goods_tantou_id, " +
//        "v.sales_goods_tantou_name, " +
        "COALESCE(v.of_s_name, v.of_name) AS of_name_disp, " +

        "case when v.total_available_price != 0 then " +
        "	cast(v.total_purchase_price as real) * ( 1 - ( cast(v.total_used_price as real) / cast(v.total_available_price as real) )) " +
        "else 0 end as total_purchase_rest_price, " + // 購入金額残高

        " coalesce((" +
        "  select " +
        "   hpd.receivable " +
        "  from " +
        "   hire_purchase_details hpd " +
        "  where " +
        "   hpd.company_cd = v.company_cd " +
        "   and hpd.office_cd = v.office_cd " +
        "   and hpd.term_id = v.term_id " +
        "   and hpd.sales_no = v.sales_no " +
        "   and hpd.sales_details_no = v.sales_details_no " +
        "   and hpd.cancel_ticket_flag = true " +
        " ), 0) " +
        " as receivable, " + // 売掛残

        "coalesce(v.sal_sale_proceeds, 0) * -1 as cancel_price, " + // 解約金額

        "( " +
        " select " +
        "  coalesce(sum(sa2.sal_sale_proceeds), 0) " +
        " from " +
        "  sales sa2 " +
        " where " +
        "  sa2.company_cd = v.company_cd " +
        "  and sa2.office_cd = v.cancel_office_cd " +
		"  and sa2.sal_term_id = v.cancel_term_id " +
        "  and sa2.sal_group_no = v.sal_group_no " +
        "  and not ( " +
        "   sa2.company_cd = v.company_cd " +
        "   and sa2.office_cd = v.cancel_office_cd " +
		"   and sa2.sal_term_id = v.cancel_term_id " +
		"   and sa2.sales_no = v.cancel_sales_no " +
        "  ) " +
        ") as cancel_price_sum, " + // 解約料

        "(coalesce(v.sal_sale_proceeds, 0) * -1) - ( " +
        " select " +
        "  coalesce(sum(sa2.sal_sale_proceeds), 0) " +
        " from " +
        "  sales sa2 " +
        " where " +
        "  sa2.company_cd = v.company_cd " +
        "  and sa2.office_cd = v.cancel_office_cd " +
		"  and sa2.sal_term_id = v.cancel_term_id " +
        "  and sa2.sal_group_no = v.sal_group_no " +
        "  and not ( " +
        "   sa2.company_cd = v.company_cd " +
		"   and sa2.office_cd = v.cancel_office_cd " +
		"   and sa2.sal_term_id = v.cancel_term_id " +
		"   and sa2.sales_no = v.cancel_sales_no " +
        "  ) " +
        ") as return_price, " + // 返金金額

        " coalesce((" +
        "  select " +
        "   hpd.receivable " +
        "  from " +
        "   hire_purchase_details hpd " +
        "  where " +
        "   hpd.company_cd = v.company_cd " +
        "   and hpd.office_cd = v.office_cd " +
        "   and hpd.term_id = v.term_id " +
        "   and hpd.sales_no = v.sales_no " +
        "   and hpd.sales_details_no = v.sales_details_no " +
        "   and hpd.cancel_ticket_flag = true " +
        " ), 0) " +
        " as return_offset " + // 返金時売掛相殺分

        "from (" + SELECT_CANCEL_CHARGE_TICKET_FLG + ") v " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCELDATE_ASC*/ORDER BY coalesce(cancel_date, upd_date) ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCELDATE_DESC*/ORDER BY coalesce(cancel_date, upd_date) DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_ASC*/ORDER BY of_sort_no is null, of_sort_no ASC, office_cd ASC, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_DESC*/ORDER BY of_sort_no is not null, of_sort_no DESC, office_cd DESC, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_ASC*/ORDER BY sales_goods_tantou_name ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_DESC*/ORDER BY sales_goods_tantou_name DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY min_charge_date ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY min_charge_date DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_ASC*/ORDER BY tickets_no_remarks ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_DESC*/ORDER BY tickets_no_remarks DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY goods_name ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY goods_name DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya_name ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya_name DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_PURCHASE_PRICE_ASC*/ORDER BY total_purchase_price ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_PURCHASE_PRICE_DESC*/ORDER BY total_purchase_price DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_AVAILABLE_PRICE_ASC*/ORDER BY total_available_price ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_AVAILABLE_PRICE_DESC*/ORDER BY total_available_price DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USEABLE_PRICE_ASC*/ORDER BY useable_price ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USEABLE_PRICE_DESC*/ORDER BY useable_price DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_PURCHASE_REST_PRICE_ASC*/ORDER BY total_purchase_rest_price ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_PURCHASE_REST_PRICE_DESC*/ORDER BY total_purchase_rest_price DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIVABLE_ASC*/ORDER BY receivable ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIVABLE_DESC*/ORDER BY receivable DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_ASC*/ORDER BY cancel_price ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_DESC*/ORDER BY cancel_price DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_SUM_ASC*/ORDER BY cancel_price_sum ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_SUM_DESC*/ORDER BY cancel_price_sum DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RETURN_PRICE_ASC*/ORDER BY return_price ASC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RETURN_PRICE_DESC*/ORDER BY return_price DESC, of_sort_no, office_cd, term_id, sales_charge_tickets_no DESC/*END*/ " +

        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"


		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd", "salesGoodsTantouName", "regDateFr", "regDateTo", "cancelDateFr", "cancelDateTo", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesChargeTicketsDto> selectCancelChargeTicket(Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd, String salesGoodsTantouName, String regDateFr, String regDateTo, String cancelDateFr, String cancelDateTo,
			String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd,
			String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 会社コード、チケットIDで検索
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 * @return
	 */
	@Sql(
			"select count(1) from sales_charge_tickets where company_cd = /*companyCd*/ and tickets_no_remarks = /*ticketsNoRemarks*/ and delete_flag = false"
		)
	@Arguments( { "companyCd", "ticketsNoRemarks" })
	public int selectCntByTicketsNoRemarks(Integer companyCd, String ticketsNoRemarks);

	/**
	 * 自分以外の会社コード、チケットIDで検索
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 * @return
	 */
	@Sql(
		"select count(1) from " +
        "sales_charge_tickets " +
        "where " +
        "company_cd = /*companyCd*/ and false = (office_cd = /*officeCd*/ and term_id = /*termId*/ and sales_charge_tickets_no = /*salesChargeTicketsNo*/) " +
        "and tickets_no_remarks = /*ticketsNoRemarks*/ and delete_flag = false"
		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesChargeTicketsNo", "ticketsNoRemarks" })
	public int selectCntByNotIdTicketsNoRemarks(Integer companyCd, Integer officeCd, String termId, Integer salesChargeTicketsNo, String ticketsNoRemarks);

	/**
	 * チャージチケット全件数取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT count(1) " +
			"FROM " +
				"sales_charge_tickets sct " +
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND " +
				"sct.kaiin_no = /*kaiinNo*/ " +
				"AND " +
				"( sct.total_available_price - sct.total_used_price ) > 0 " +
				"AND " +
				"( sct.limit_date is null OR to_char( sct.limit_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) "
		)
	@Arguments( { "companyCd", "kaiinNo" })
	public int selectCntAvailableByKaiinNo( Integer companyCd, String kaiinNo );

	/**
	 * チャージチケットの件数を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param isDropLimitOver true の場合、有効期限切れのチケットを除外する
	 * @param isDropCancel true の場合、残金0・返品・解約済みチケットを除外する
	 * @return
	 */
	@Sql(
			"SELECT count(1) " +
			  "FROM sales_charge_tickets a " +
			 "WHERE a.company_cd = /*companyCd*/ " +
			   "AND a.kaiin_no = /*kaiinNo*/ " +
			 "/*IF isDropLimitOver == true*/" +
			   "AND to_char(COALESCE(a.limit_date, now()), 'yyyyMMdd') >= to_char(now(), 'yyyyMMdd') " + // 利用期限切れのチケットを除外する条件
			 "/*END*/" +
			 "/*IF isDropCancel == true*/" +
			   "AND (a.total_available_price - a.total_used_price) > 0 " + // 残金０のチケットを除外する条件
			   "AND a.cancel_office_cd is null " + // 解約のチケットを除外する条件 <- 解約すると残金０となるためあまり意味はないかもしれないが、過去データの内容が不明確なため、念のためこの条件を設定
			 "/*END*/"
		)
	@Arguments( { "companyCd", "kaiinNo", "isDropCancel", "isDropLimitOver" })
	public int countTickets(Integer companyCd, String kaiinNo, boolean isDropCancel, boolean isDropLimitOver);

	/**
	 * チャージチケットの基本情報を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param isDropLimitOver true の場合、有効期限切れのチケットを除外する
	 * @param isDropCancel true の場合、残金0・返品・解約済みチケットを除外する
	 * @param startOffset データ取得開始位置データ取得開始位置　0の場合は先頭から取得
	 * @param rowCount 最大データ取得件数　0の場合は全件取得
	 * @return チャージチケットの基本情報
	 */
	@Sql(
			"SELECT a.* " +
			  "FROM sales_charge_tickets a " +
			 "WHERE a.company_cd = /*companyCd*/ " +
			   "AND a.kaiin_no = /*kaiinNo*/ " +
			 "/*IF isDropLimitOver == true*/" +
			   "AND to_char(COALESCE(a.limit_date, now()), 'yyyyMMdd') >= to_char(now(), 'yyyyMMdd') " + // 利用期限切れのチケットを除外する条件
			 "/*END*/" +
			 "/*IF isDropCancel == true*/" +
			   "AND (a.total_available_price - a.total_used_price) > 0 " + // 残金０のチケットを除外する条件
			   "AND a.cancel_office_cd is null " + // 解約のチケットを除外する条件 <- 解約すると残金０となるためあまり意味はないかもしれないが、過去データの内容が不明確なため、念のためこの条件を設定
			 "/*END*/" +
			 "ORDER BY " +
				   "a.sales_charge_tickets_no ASC "+
			 "/*IF startOffset > 0*/" +
			"OFFSET /*startOffset*/ " +
			 "/*END*/" +
			 "/*IF rowCount > 0*/" +
			 "LIMIT /*rowCount*/ " +
			 "/*END*/"
		)
	@Arguments( { "companyCd", "kaiinNo", "isDropCancel", "isDropLimitOver", "startOffset", "rowCount" })
	public List<SalesChargeTicketsDto> selectTickets(Integer companyCd, String kaiinNo, boolean isDropCancel, boolean isDropLimitOver, Integer startOffset, Integer rowCount);

	/**
	 * チャージチケットの基本情報を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return チャージチケットの基本情報
	 */
	@Sql("SELECT t.* FROM sales_charge_tickets t WHERE t.company_cd = /*companyCd*/ AND t.kaiin_no = /*kaiinNo*/ AND t.sales_charge_tickets_no = /*salesChargeTicketsNo*/")
	@Arguments( { "companyCd", "kaiinNo", "salesChargeTicketsNo" })
	public SalesChargeTicketsDto selectTicket(Integer companyCd, String kaiinNo, Integer salesChargeTicketsNo);

	/**
	 * 有効チャージチケット取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"( sct.total_available_price - sct.total_used_price ) as useable_price, " +
				"sct.* " +
			"FROM " +
				"sales_charge_tickets sct " +
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND " +
				"sct.kaiin_no = /*kaiinNo*/ " +
				"AND " +
				"sct.delete_flag = false " +
				"AND " +
				"( sct.total_available_price - sct.total_used_price ) > 0 " +
				"AND " +
				"( sct.limit_date is null OR to_char( sct.limit_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) " +
				"AND sct.cancel_office_cd is null " +
				"/*IF sortType == null*/" +
				"ORDER BY sct.limit_date DESC, sct.sales_charge_tickets_no ASC " +
				"/*END*/" +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMITDATE_DESC*/ORDER BY sct.limit_date, sct.sales_charge_tickets_no/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_UN_USED_AVAILABLE_PRICE_ASC*/ORDER BY useable_price ASC, sct.sales_charge_tickets_no/*END*/ " +
				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_UN_USED_AVAILABLE_PRICE_DESC*/ORDER BY useable_price DESC, sct.sales_charge_tickets_no/*END*/ "
		)
	@Arguments( { "companyCd", "kaiinNo", "sortType"})
	public List<SalesChargeTicketsDto> selectAvailableByKaiinNo( Integer companyCd, String kaiinNo ,String sortType);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsDto
	 * @return
	 */
//	@NoPersistentProperty("salesChargeTicketsNo")
	public int insert(SalesChargeTicketsDto salesChargeTicketsDto);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsDto
	 * @return
	 */
	public int update(SalesChargeTicketsDto salesChargeTicketsDto);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsDto
	 * @return
	 */
	public int delete(SalesChargeTicketsDto salesChargeTicketsDto);

	/**
	 * チャージチケットの最小契約日
	 *
	 * @param companyCd 会社ｺｰﾄﾞ
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MIN(reg_date) AS min_reg_date " +
			"FROM sales_charge_tickets " +
			"WHERE delete_flag = false " +
			"AND company_cd = /*companyCd*/ "
		)
	@Arguments( { "companyCd" })
	public Timestamp selectMinContractDate(Integer companyCd);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE TEMPORARY TABLE data_archive_charge_tickets AS " +
			"SELECT company_cd, office_cd, term_id, sales_charge_tickets_no, kaiin_no " +
			"FROM sales_charge_tickets " +
			"WHERE company_cd IN(" +
				"SELECT company_cd " +
				"FROM(" +
					"SELECT ev.company_cd, ev.env_value, cv.param_value AS com_value, " +
						"COALESCE(cv.param_value, ev.env_value) AS param_value " +
					"FROM(" +
						"SELECT c.company_cd, pm.param_value AS env_value, pm.param_cd " +
						"FROM param_mast pm, company c " +
						"WHERE pm.param_cd = 'pos.data_archive.auto'" +
					")ev " +
					"LEFT JOIN c_param_mast cv " +
						"ON cv.company_cd = ev.company_cd " +
						"AND cv.param_cd = ev.param_cd" +
				")pv " +
				"WHERE param_value = 'on'" +
			") " +
			"AND delete_flag = TRUE" // 削除フラグ
	)
	@Arguments({})
	public void createDataArchiveTemp();

	/**
	 * POS側データ削除（アーカイブ）自動化対象インデックス生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE INDEX idx_data_archive_charge_tickets ON data_archive_charge_tickets(" +
			"company_cd, office_cd, term_id, sales_charge_tickets_no, kaiin_no)"
	)
	@Arguments({})
	public void createDataArchiveIndex();

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_charge_tickets tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_charge_tickets tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_charge_tickets_no = tb2.sales_charge_tickets_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();

	/**
	 * 販売済チャージチケット番号を取得する
	 * @return 販売済チャージチケット番号
	 */
	@Sql("SELECT nextval('sales_charge_tickets_sales_charge_tickets_no_seq'::regclass)")
	@Arguments({})
	public Integer getSalesChargeTicketsNo();

	@Sql(V_SALES_DETAILS)
	@Arguments({"companyCd", "officeCd", "termId", "salesChargeTicketsNo"})
	public SalesChargeTicketsDto selectPaymentDetails(Integer companyCd, Integer officeCd, String termId, Integer salesChargeTicketsNo);
}
