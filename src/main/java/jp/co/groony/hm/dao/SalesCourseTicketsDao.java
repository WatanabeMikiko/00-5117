/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;

/**
 * 販売済コースチケットDTO
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesCourseTicketsDto.class)
public interface SalesCourseTicketsDao {

	/**
	 * @return
	 */
	public SalesCourseTicketsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_course_tickets_no" })
	public SalesCourseTicketsDto selectById(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo);



	// 2018/7/2 追加 ------------------------------------------------------------------------------------------------- (start)
	// LEFT JOIN部（下記「SELECT_TICKET_WITH_USED_CNT_DELETEABLE_FLG変数内」に追加）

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
		+ "		   AND hpd.office_cd = /*officeCd*/ "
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
		+ "	 AND hpd_total.term_id = sct.term_id "
		+ "	 AND hpd_total.sales_no = sad.sales_no "
		+ "	 AND hpd_total.sales_details_no = sad.sales_details_no "
		+ "	) "
		;

	// 2018/7/2 追加 ------------------------------------------------------------------------------------------------- (end)



	/**
	 * 利用済チケット数、削除可否を含んだコースチケット
	 */
	public static final String SELECT_TICKET_WITH_USED_CNT_DELETEABLE_FLG =
        "from sales_course_tickets sct " +

	    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の結合条件
        "INNER JOIN tenpo_group_mapping tgm " +
	    "ON sct.company_cd = tgm.company_cd " +
        "AND sct.office_cd = tgm.office_cd " +
	    "INNER JOIN hansoku_user hu " +
        "ON hu.company_cd = tgm.company_cd " +
	    "AND hu.tenpo_group_no = tgm.tenpo_group_no " +
        "/*END*/ " +

        "left outer join kokyaku k on (sct.company_cd = k.company_cd and sct.kaiin_no = k.kya_kaiin_no) " +

        "left outer join office_of_period oop on " +
        "(oop.office_cd = sct.office_cd " +
        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')) " +

        //契約日の取得
        "left outer join sales s on (sct.company_cd = s.company_cd and sct.office_cd = s.office_cd and sct.term_id = s.sal_term_id and sct.sales_no = s.sales_no) " +

		//解約売上
		"left outer join sales sa on ( " +
		"  sa.company_cd = sct.company_cd " +
		"  and sa.office_cd = sct.cancel_office_cd " +
		"  and sa.sal_term_id = sct.cancel_term_id " +
		"  and sa.sales_no = sct.cancel_sales_no " +
		" ) " +

		//返品の売上
		//解約すると、それぞれのチケットに対して返品売上が登録されるので結果が重複するから返品チケットのみ対象にする
		//（返品チケットは「sct.delete_flag = true and cancel_flg is null」で判断）
        "left outer join sales return_s on (sct.company_cd = return_s.company_cd and sct.office_cd = return_s.sal_returned_office_cd and sct.term_id = return_s.sal_returned_term_id and sct.sales_no = return_s.sal_returned_resheet_no " +
        "and sct.delete_flag = true and cancel_flg is null) " +

        // #1906 購入時の金種での検索条件を追加
        "/*IF paymentType == null*/ " +
        "left outer join " + // 支払い金種の条件指定がない場合、インポートチケットも検索対象とするため外部結合とする
        "/*END*/ " +
        "/*IF paymentType != null*/ " +
        "inner join " + // 支払い金種の条件指定がある場合、売上が発生していないインポートチケットは検索除外とするため内部結合とする
        "/*END*/ " +
        // #1906 購入時の金種での検索条件を追加
        "  sales_details sad " +
        "on ( " +
        "     sct.company_cd         = sad.company_cd " +
 	    " and sct.office_cd          = sad.office_cd "  +
 	    " and sct.term_id            = sad.sad_term_id" +
 	    " and sct.sales_no           = sad.sales_no "  +
 	    " and sct.sales_details_no   = sad.sales_details_no "  +
        " ) " +

        // ------------------------------------------ 2018/7/6 変更(start)
        // #1906 購入時の金種での検索条件を追加
        // "/*IF cardTypeCd != null*/" +
        // "inner join sales_credit cre " +
        // "on cre.company_cd = sad.company_cd " +
        // "and cre.office_cd = sad.office_cd " +
        // "and cre.term_id = sad.sad_term_id " +
        // "and cre.sales_no = sad.sales_no " +
        // "and cre.card_type_cd = /*cardTypeCd*/ " +
        // "/*END*/" +
        // #1906 購入時の金種での検索条件を追加

        // 購入時の金種での検索条件変更のため次のように変更
        // 従来：初回支払いのみ
        // 今回：初回＋２回目以後の双方
        // 検索条件に該当するキー情報が２つになるため、
        // 下記のWHERE句にて設定
        // **************************** 該当用 LEFT JOIN 追加(start)
        "/*IF paymentType == 2 && cardTypeCd != null*/" +
        "LEFT JOIN sales_credit cre " +
        "on cre.company_cd = sad.company_cd " +
        "and cre.office_cd = sad.office_cd " +
        "and cre.term_id = sad.sad_term_id " +
        "and cre.sales_no = sad.sales_no " +
        "/*END*/" +
        // **************************** 該当用 LEFT JOIN 追加(end)
        // ------------------------------------------ 2018/7/6 変更(end)

        "left outer join office o on " +
        "(o.office_cd = sct.office_cd) " +

		// 2018/7/2 変更箇所（下記１行）------------------------------------------------------------------------------
		// ここにLEFT JOIN部分を追加

		SELECT_TICKET_WITH_DELETEABLE_FLG_PURCHASE +


        "LEFT OUTER JOIN " +
        //"  hire_purchase hp " +
        "(select " +
        "hp.company_cd, hp.office_cd, hp.term_id, hp.sales_no, hp.sales_details_no, " +
        "COALESCE(hp.total, 0) - (COALESCE(hpd.paid, 0) + COALESCE(hp.handsel, 0)) as receivable, " +
        "COALESCE(hpd.paid, 0) + COALESCE(hp.handsel, 0) as paid_total, " +
        //頭金があって、売掛支払い日が無ければ、頭金支払い日が最終入金日
        "case when hp.handsel > 0 and hpd.max_receivable_date is null then hp.handsel_date else hpd.max_receivable_date end as max_receivable_date, " +
        "hp.total " +
        "from hire_purchase hp " +
        "left outer join " +
        "(select " +
        "company_cd, office_cd, term_id, sales_no, sales_details_no, " +
        "sum(COALESCE(receivable_cash, 0) + COALESCE(receivable_credit, 0) + COALESCE(receivable_ticket, 0) + COALESCE(receivable_remittance, 0) + COALESCE(receivable_transfer, 0) + COALESCE(receivable_change, 0)) as paid, " +
        "max(receivable_date) as max_receivable_date " +
        "from hire_purchase_details " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and to_char(receivable_date, 'yyyymm') <= /*targetMonth*/ " +
        "group by company_cd, office_cd, term_id, sales_no, sales_details_no) as hpd " +
        "on (hp.company_cd = hpd.company_cd and hp.office_cd = hpd.office_cd and hp.term_id = hpd.term_id and hp.sales_no = hpd.sales_no and hp.sales_details_no = hpd.sales_details_no)) as hp " +
        "ON ( " +
        "     hp.company_cd         = sad.company_cd " +
 	    " AND hp.office_cd          = sad.office_cd "  +
 	    " AND hp.term_id            = sad.sad_term_id" +
 	    " AND hp.sales_no           = sad.sales_no "  +
 	    " AND hp.sales_details_no   = sad.sales_details_no "  +
        " ) " +

        //顧客グループ
		"/*IF schKokyakuGroupCode != null*/" +
        "inner join kokyaku_kanri_group_link kgl on (k.kokyaku_cd = kgl.kokyaku_cd and kgl.kokyaku_group_code = /*schKokyakuGroupCode*/) " +
		"/*END*/" +

        ", " +
        "(select " +
        "company_cd, office_cd, term_id, sales_course_tickets_no, " +
        "count(case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then 1 else null end) as used_cnt, " +
//        "sum  (case when used_kbn = '1' then available_price else 0 end ) as used_available_price, " +	// 消化金額
        "sum  (case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then sale_proceeds else 0 end ) as used_available_price, " +		// 消化金額
        "count(case when used_sales_no is not null and used_sales_no != 0 then 1 else null end) as sales_cnt, " +
//        "sum  (case when used_kbn = '0' then available_price else 0 end ) as un_used_available_price " +	// 預かり残高
        "sum  (case when (used_kbn = '0' or (used_kbn = '1' and to_char(used_date, 'yyyymm') > /*targetMonth*/)) then sale_proceeds else 0 end ) as un_used_available_price " +		// 預かり残高
        ",MIN(case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then " +
        	"case when used_date is not null then used_date else reg_date end " +
        "else null end) as firstDigestionDate " +								// 初回消化日
        ",MAX(case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then " +
        	"case when used_date is not null then used_date else reg_date end " +
        "else null end) as finalDigestionDate " +								// 最終消化日
        "from sales_course_tickets_details " +
        "where company_cd = /*companyCd*/ " +
        "group by company_cd, office_cd, term_id, sales_course_tickets_no) as cde " +

        "where sct.company_cd = cde.company_cd " +
        "and sct.office_cd = cde.office_cd " +
        "and sct.term_id = cde.term_id " +
        "and sct.sales_course_tickets_no = cde.sales_course_tickets_no " +

        //指定月以降に登録された解約、返品を表示。画面から削除されたものは出さない
        "and ( " +
        "sct.delete_flag = false or " +
        //解約
        "(sct.delete_flag = true and sa.sal_open_date is not null and to_char(sa.sal_open_date, 'yyyymm') > /*targetMonth*/) or " +
        //返品
        "(sct.delete_flag = true and return_s.sal_open_date is not null and to_char(return_s.sal_open_date, 'yyyymm') > /*targetMonth*/) " +
        ") " +

        "and sct.company_cd = /*companyCd*/ " +
		"/*IF kaiinNo != null*/and k.kya_public_kaiin_no like /*kaiinNo*/ || '%'/*END*/ " +

		"/*IF kyaName != null*/and ((replace(replace( " +
		"translate(lower(sct.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
		", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%') or" +
        "((replace(replace( " +
        "translate(lower(k.kya_name), 'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', 'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz') " +
        ", '　', ''), ' ', '') LIKE '%' || /*kyaName*/ || '%') " +
        "or (replace(replace(k.kya_furigana, '　', ''), ' ', '') LIKE '%' || /*kyaName*/'aaa' || '%')))/*END*/ " +

		"/*IF goodsId != null*/and sct.goods_id = /*goodsId*//*END*/ " +
		"/*IF ticketsName != null*/and sct.goods_name like '%' || /*ticketsName*/ || '%'/*END*/ " +
		"/*IF officeCd != null*/and sct.office_cd = /*officeCd*//*END*/ " +

	    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の検索条件
        "AND hu.ha_user_id = /*haUserId*/ " +
        "/*END*/ " +


		//担当者
		"/*IF salesGoodsTantouName != null*/and COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) like '%' || /*salesGoodsTantouName*/ || '%'/*END*/ " +

		"/*IF limitDate != null*/and to_char(sct.limit_date, 'yyyymm') = /*limitDate*//*END*/ " +

		//期限切
		"/*IF !limitOverFlg*/ " +
			//現在月
			"/*IF present*/ " +
				"	and (sct.limit_date is null or to_char(sct.limit_date, 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd')) " +
			"/*END*/ " +
			//過去月
			"/*IF !present*/ " +
				"	and (sct.limit_date is null or to_char(sct.limit_date, 'yyyymm') >= /*targetMonth*/) " +
			"/*END*/ " +
		"/*END*/ " +


		//使用済
		"/*IF !usesFlg*/ " +
			//現在月
			"/*IF present*/ " +
				"	 and sct.total_round - cde.used_cnt > 0 " +
			"/*END*/ " +
			//過去月
			"/*IF !present*/ " +
				"	 and sct.total_round - cde.used_cnt > 0 " +
			"/*END*/ " +
		"/*END*/ " +

		// 契約日 検索期間開始
		"/*IF schContractDateSta != null*/AND CAST(COALESCE(s.sal_open_date, sct.reg_date) AS date) >= CAST(/*schContractDateSta*/ AS date)/*END*/ " +
		// 契約日 検索期間終了
		"/*IF schContractDateEnd != null*/AND CAST(COALESCE(s.sal_open_date, sct.reg_date) AS date) <= CAST(/*schContractDateEnd*/ AS date)/*END*/ " +

		// 最終消化日 検索期間開始
		"/*IF schFinalDigestionDateSta != null*/AND CAST(cde.finalDigestionDate AS date) >= CAST(/*schFinalDigestionDateSta*/ AS date)/*END*/ " +
		// 最終消化日 検索期間終了
		"/*IF schFinalDigestionDateEnd != null*/AND CAST(cde.finalDigestionDate AS date) <= CAST(/*schFinalDigestionDateEnd*/ AS date)/*END*/ " +

		// 最終来店日からの経過日数(n日以上経過)
		"/*IF schNumberOfDaysElapsed != null*/AND CAST(k.kya_last_purchase_date AS date) + /*schNumberOfDaysElapsed*/ <= current_date/*END*/ " +	//

		//有効期限切れ 検索期間開始
		"/*IF schExpiredSta != null*/AND CAST(sct.limit_date AS date) >= CAST(/*schExpiredSta*/ AS date) /*END*/ " +
		//有効期限切れ 検索期間終了
		"/*IF schExpiredEnd != null*/AND CAST(sct.limit_date AS date) <= CAST(/*schExpiredEnd*/ AS date) /*END*/ " +
		//有効期限切れ 検索期間開始・検索期間終了
		"/*IF schExpiredSta != null || schExpiredEnd != null*/AND sct.total_round > cde.used_cnt /*END*/ " +

		//未消化チケット
		"/*IF schUndigestedTicket && !schDigestedTicket */AND cde.used_cnt = 0 /*END*/ " +
		//消化済みチケット
		"/*IF schDigestedTicket && !schUndigestedTicket */AND sct.total_round = cde.used_cnt /*END*/ " +
		//未消化チケット or 消化済みチケット
		"/*IF schDigestedTicket && schUndigestedTicket */AND (cde.used_cnt = 0 OR sct.total_round = cde.used_cnt) /*END*/ " +

		//預かり残高 開始
		"/*IF schUnUsedAvailablePriceSta02474 != null*/AND COALESCE(cde.un_used_available_price, 0) >= /*schUnUsedAvailablePriceSta02474*/ /*END*/ " +
		//預かり残高 終了
		"/*IF schUnUsedAvailablePriceEnd02474 != null*/AND COALESCE(cde.un_used_available_price, 0) <= /*schUnUsedAvailablePriceEnd02474*/ /*END*/ " +

		//指定月時点のコースチケット
		"and to_char(COALESCE(s.sal_open_date, sct.reg_date), 'yyyymm') <= /*targetMonth*/ "

		// 2018/7/6 変更
		// #1906 購入時の金種での検索条件を追加
		// ------------------------------------------------------------------------------------------------------------- 変更前(start)
		// + "/*IF paymentType == 1*/ " // 支払い金種：現金の場合
		// + "and sad.sad_sale_proceeds_cash != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 2*/ " // 支払い金種：クレジットの場合
		// + "and sad.sad_sale_proceeds_credit != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 3*/ " // 支払い金種：商品券の場合
		// + "and sad.sad_sale_proceeds_ticket != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 4*/ " // 支払い金種：チャージの場合
		// + "and sad.sad_use_charge != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 5*/ " // 支払い金種：ポイント現金の場合
		// + "and sad.sad_use_point != 0 "
		// + "/*END*/ "
		// ------------------------------------------------------------------------------------------------------------- 変更前(end)
		// ------------------------------------------------------------------------------------------------------------- 変更後(start)
		+ "/*IF paymentType == 1*/ " // 支払い金種：現金の場合
		+ " and (case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_cash / sad.sad_amount) + COALESCE(hpd_total.total_receivable_cash, 0)"
		+ "       else COALESCE(hpd_total.total_receivable_cash, 0) end) != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 2*/ " // 支払い金種：クレジットの場合
		+ " and (case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_credit / sad.sad_amount) + COALESCE(hpd_total.total_receivable_credit, 0)"
		+ "       else COALESCE(hpd_total.total_receivable_credit, 0) end) != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 3*/ " // 支払い金種：商品券の場合
		+ " and (case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_ticket / sad.sad_amount) + COALESCE(hpd_total.total_receivable_ticket, 0)"
		+ "       else COALESCE(hpd_total.total_receivable_ticket, 0) end) != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 4*/ " // 支払い金種：チャージの場合
		+ " and sad.sad_use_charge != 0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 5*/ " // 支払い金種：ポイントの場合
		+ " and sad.sad_use_point != 0 "
		+ "/*END*/ "
        // ------------------------------------------------------------------------------------------------------------- 変更後(end)

		// **** 2018/7/2 追加(start)
		+ "/*IF paymentType == 6*/ " // 支払い金種：送金の場合
		+ "and COALESCE(hpd_total.total_receivable_remittance, 0) !=0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 7*/ " // 支払い金種：振込の場合
		+ "and COALESCE(hpd_total.total_receivable_transfer, 0) !=0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 8*/ " // 支払い金種：振替の場合
		+ "and COALESCE(hpd_total.total_receivable_change, 0) !=0 "
		+ "/*END*/ "
		// **** 2018/7/2 追加(end)

		// #1906 購入時の金種での検索条件を追加

		// **** 2018/7/6 追加(start)
        + "/*IF paymentType == 2 && cardTypeCd != null*/"
        + "and cre.card_type_cd = /*cardTypeCd*/ "
        + "/*END*/"
		// **** 2018/7/6 追加(end)

		;


	/**
	 * 利用済チケット数、削除可否を含んだコースチケットの件数
	 *
	 * @param companyCd				会社コード
	 * @param kaiinNo					会員番号
	 * @param kyaName					顧客名
	 * @param goodsId					商品ID
	 * @param ticketsName				チケット名
	 * @param officeCd					店舗コード
	 * @param salesGoodsTantouName		担当者
	 * @param limitDate				有効期限
	 * @param limitOverFlg				期限切
	 * @param usesFlg					使用済
	 * @param schContractDateSta		契約日 検索期間開始
	 * @param schContractDateEnd		契約日 検索期間終了
	 * @param schFinalDigestionDateSta	契約日 検索期間開始
	 * @param schFinalDigestionDateEnd	契約日 検索期間終了
	 * @param schNumberOfDaysElapsed	最終来店日からの経過日数
	 * @param schExpiredSta			有効期限切れ 検索期間開始
	 * @param schExpiredEnd			有効期限切れ 検索期間終了
	 * @param schUndigestedTicket		未消化チケット
	 * @param schDigestedTicket		消化済みチケット
	 * @param schKokyakuGroupCode		顧客グループ
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM ( " +
			"SELECT DISTINCT * FROM (SELECT sct.* " +
				SELECT_TICKET_WITH_USED_CNT_DELETEABLE_FLG +
			") tbl " +
		") tbl2 "
		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd"
					,"salesGoodsTantouName" ,  "limitDate", "limitOverFlg", "usesFlg"
					,"schContractDateSta","schContractDateEnd","schFinalDigestionDateSta","schFinalDigestionDateEnd"
					,"schNumberOfDaysElapsed"
					,"schExpiredSta","schExpiredEnd","schUndigestedTicket","schDigestedTicket", "schKokyakuGroupCode", "present", "targetMonth"
					, "schUnUsedAvailablePriceSta02474", "schUnUsedAvailablePriceEnd02474", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd" })
	public int selectCntTicketWithUsedCnt(
			Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd
			,String salesGoodsTantouName , String limitDate, boolean limitOverFlg, boolean usesFlg
			,Date schContractDateSta,Date schContractDateEnd,Date schFinalDigestionDateSta,Date schFinalDigestionDateEnd
			,Integer schNumberOfDaysElapsed
			,Date schExpiredSta,Date schExpiredEnd,boolean schUndigestedTicket,boolean schDigestedTicket, Integer schKokyakuGroupCode, boolean present, String targetMonth
			,Integer schUnUsedAvailablePriceSta02474, Integer schUnUsedAvailablePriceEnd02474
			,String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd);

	/**
	 * 利用済チケット数、削除可否を含んだコースチケットの検索
	 * 以下、削除可能の条件
	 * 販売済コースチケットのレシート番号が0、かつ販売済コースチケット明細の利用したレシート番号がすべてnullか0
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @param kyaName
	 * @param goodsId
	 * @param ticketsName
	 * @param officeCd
	 * @param salesGoodsTantouName
	 * @param limitDate
	 * @param limitOverFlg
	 * @param usesFlg
	 * @param schContractDateSta
	 * @param schContractDateEnd
	 * @param schFinalDigestionDateSta
	 * @param schFinalDigestionDateEnd
	 * @param schNumberOfDaysElapsed
	 * @param schExpiredSta
	 * @param schExpiredEnd
	 * @param schUndigestedTicket
	 * @param schDigestedTicket
	 * @param schKokyakuGroupCode
	 * @param present
	 * @param targetMonth
	 * @param schUnUsedAvailablePriceSta02474
	 * @param schUnUsedAvailablePriceEnd02474
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
		"SELECT DISTINCT * FROM ( " +
        "select " +
        "sct.*, " +

		// 2018/7/2 (start)
		"sad.sales_no, " +
		"sad.sales_details_no, " +
		// 2018/7/2 (end)

        //契約日 売上が無ければコースチケットの登録日
        "COALESCE(s.sal_open_date, sct.reg_date) as open_date, " +
        "oop.of_name, " +
        "COALESCE(sad.sales_goods_tantou_id, sct.tantou_id) AS sales_goods_tantou_id, " +
        "COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) AS sales_goods_tantou_name, " +
        "cde.used_cnt, " +
        "cde.used_available_price, " +
        "case when sct.total_round - cde.used_cnt >= 0 then sct.total_round - cde.used_cnt " +
        "else 0 end as rest_cnt, " +
        "cde.un_used_available_price, " +
        "case when sct.sales_no = 0 and cde.sales_cnt = 0 then true " +
        "else false end as deleteable_flg, " +
        "COALESCE(o.of_s_name, oop.of_name) AS of_name_disp " +
        ",cde.firstDigestionDate " +							// 初回消化日
        ",cde.finalDigestionDate " +							// 最終消化日

        //指定月時点での入金額
        ",case when hp.paid_total is not null then hp.paid_total else " +
        	//売掛が有り、指定月時点での支払いが無ければnull
        	"case when COALESCE(hp.total, 0) > 0 then null else " +
        		//売掛が無ければ、売上金額
        		"sct.sale_proceeds " +
        	"end " +
        "end as paid_total " + // 入金済み

        ",COALESCE(hp.receivable, 0) AS receivable " +			// 売掛残
        ",k.kya_last_purchase_date AS lastVisitDate, " +			// 最終来店日

        //指定月時点での最終入金日
        "case when hp.max_receivable_date is not null then hp.max_receivable_date else " +
        	//売掛が有り、指定月時点での支払い日が無ければnull
        	"case when COALESCE(hp.total, 0) > 0 then null else " +
        		//売掛が無ければ、契約日
        		"case when s.sal_open_date is not null then s.sal_open_date else sct.reg_date end " +
        	"end " +
        "end as last_receipt_date " + // 最終入金日

        // 2018/7/2 変更
        // ------------------------------------------------------------------------------------------------------------- 変更前(start)
        // #1906 購入時の金種での検索条件を追加
        //   ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_cash   / sad.sad_amount else 0 end as sad_sale_proceeds_cash "   // 現金での購入金額
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_credit / sad.sad_amount else 0 end as sad_sale_proceeds_credit " // クレジットカードでの購入金額
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_ticket / sad.sad_amount else 0 end as sad_sale_proceeds_ticket " // 商品券での購入金額
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_point            / sad.sad_amount else 0 end as sad_use_point "            // 購入時の利用ポイント
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_charge           / sad.sad_amount else 0 end as sad_use_charge " +         // チャージチケットでの購入金額
        // #1906 購入時の金種での検索条件を追加
        // ------------------------------------------------------------------------------------------------------------- 変更前(end)

        // ------------------------------------------------------------------------------------------------------------- 変更後(start)
		// ポイント、チャージチケットは従来のまま設定
		/* ------ 追加 ------ (start) */
		// 現金での購入金額＋売掛入金金額
		",   case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_cash / sad.sad_amount) + COALESCE(hpd_total.total_receivable_cash, 0) else COALESCE(hpd_total.total_receivable_cash, 0) end as sad_sale_proceeds_cash "
		// クレジットカードでの購入金額＋売掛入金金額
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_credit / sad.sad_amount) + COALESCE(hpd_total.total_receivable_credit, 0) else COALESCE(hpd_total.total_receivable_credit, 0) end as sad_sale_proceeds_credit "
		// 商品券での購入金額＋売掛入金金額
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_ticket / sad.sad_amount) + COALESCE(hpd_total.total_receivable_ticket, 0) else COALESCE(hpd_total.total_receivable_ticket, 0) end as sad_sale_proceeds_ticket "
		// 購入時の利用ポイント（従来と同一）
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_point  / sad.sad_amount else 0 end as sad_use_point "
		// チャージチケットでの購入金額（従来と同一）
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_charge / sad.sad_amount else 0 end as sad_use_charge "
		// 送金での売掛入金金額
		+ ", COALESCE(hpd_total.total_receivable_remittance, 0) AS sad_receivable_remittance "
		// 振込での売掛入金金額
		+ ", COALESCE(hpd_total.total_receivable_transfer, 0) AS sad_receivable_transfer "
		// 振替での売掛入金金額
		+ ", COALESCE(hpd_total.total_receivable_change, 0) AS sad_receivable_change " +
		// 売掛金額合計（現在は未使用）
		// + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
        // ------------------------------------------------------------------------------------------------------------- 変更後(end)

        SELECT_TICKET_WITH_USED_CNT_DELETEABLE_FLG +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY COALESCE(s.sal_open_date, sct.reg_date) ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY COALESCE(s.sal_open_date, sct.reg_date) DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMITDATE_ASC*/ORDER BY sct.limit_date ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LIMITDATE_DESC*/ORDER BY sct.limit_date DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_ASC*/ORDER BY o.of_sort_no is null, o.of_sort_no ASC, sct.office_cd ASC, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_DESC*/ORDER BY o.of_sort_no is not null, o.of_sort_no DESC, sct.office_cd DESC, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_ASC*/ORDER BY sad.sales_goods_tantou_name ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_DESC*/ORDER BY sad.sales_goods_tantou_name DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_ASC*/ORDER BY sct.tickets_no_remarks is null, sct.tickets_no_remarks ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_DESC*/ORDER BY sct.tickets_no_remarks is not null, sct.tickets_no_remarks DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY sct.goods_name ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY sct.goods_name DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY sct.kya_name ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY sct.kya_name DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USEDCNT_ASC*/ORDER BY cde.used_cnt ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USEDCNT_DESC*/ORDER BY cde.used_cnt DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USED_AVAILABLE_PRICE_ASC*/ORDER BY cde.used_available_price ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USED_AVAILABLE_PRICE_DESC*/ORDER BY cde.used_available_price DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESTCNT_ASC*/ORDER BY sct.total_round - cde.used_cnt ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESTCNT_DESC*/ORDER BY sct.total_round - cde.used_cnt DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_UN_USED_AVAILABLE_PRICE_ASC*/ORDER BY cde.un_used_available_price ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_UN_USED_AVAILABLE_PRICE_DESC*/ORDER BY cde.un_used_available_price DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        // ソートタイプ－初回消化日
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_FIRST_USED_DATE_ASC*/ORDER BY firstDigestionDate IS NULL ASC, firstDigestionDate ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_FIRST_USED_DATE_DESC*/ORDER BY firstDigestionDate IS NULL ASC, firstDigestionDate DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        // ソートタイプ－最終消化日
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_USED_DATE_ASC*/ORDER BY finalDigestionDate IS NULL ASC, finalDigestionDate ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_USED_DATE_DESC*/ORDER BY finalDigestionDate IS NULL ASC, finalDigestionDate DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

        // ソートタイプ－最終来店日
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_VISIT_DATE_ASC*/ORDER BY k.kya_last_purchase_date IS NULL ASC, k.kya_last_purchase_date ASC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_VISIT_DATE_DESC*/ORDER BY k.kya_last_purchase_date IS NULL ASC, k.kya_last_purchase_date DESC, o.of_sort_no, sct.office_cd, sct.term_id, sct.sales_course_tickets_no DESC/*END*/ " +

		") tbl " +

        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"


		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd"
					,"salesGoodsTantouName" , "limitDate", "limitOverFlg", "usesFlg"
					,"schContractDateSta","schContractDateEnd","schFinalDigestionDateSta","schFinalDigestionDateEnd"
					,"schNumberOfDaysElapsed"
					,"schExpiredSta","schExpiredEnd","schUndigestedTicket","schDigestedTicket", "schKokyakuGroupCode", "present", "targetMonth"
					,"schUnUsedAvailablePriceSta02474", "schUnUsedAvailablePriceEnd02474", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd"
					,"sortType", "dispCntFrom", "dispCnt" })
	public List<SalesCourseTicketsDto> selectTicketWithUsedCnt(
				Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd
				,String salesGoodsTantouName , String limitDate, boolean limitOverFlg, boolean usesFlg
				,Date schContractDateSta,Date schContractDateEnd,Date schFinalDigestionDateSta,Date schFinalDigestionDateEnd
				,Integer schNumberOfDaysElapsed
				,Date schExpiredSta,Date schExpiredEnd,boolean schUndigestedTicket,boolean schDigestedTicket, Integer schKokyakuGroupCode, boolean present, String targetMonth
				,Integer schUnUsedAvailablePriceSta02474, Integer schUnUsedAvailablePriceEnd02474, String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd
				,String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 解約済コースチケット
	 */
	public static final String SELECT_CANCEL_COURCE_TICKET_FLG =
		"select " +
		"DISTINCT sct.*, " +
		//契約日 売上が無ければコースチケットの登録日
		"COALESCE(s.sal_open_date, sct.reg_date) as open_date, " +
		//解約日 売上が無ければコースチケットの登録日
		"COALESCE(sa.sal_open_date, COALESCE(return_s.sal_open_date, sct.upd_date)) as cancel_date_disp, " +

		"oop.of_name, " +
		"o.of_sort_no, " +
		"sa.sal_sale_proceeds, " +
		"COALESCE(o.of_s_name, oop.of_name) AS of_name_disp, " +
		"COALESCE(sad.sales_goods_tantou_id, sct.tantou_id) AS sales_goods_tantou_id, " +
		"COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) AS sales_goods_tantou_name, " +

		//指定月時点での入金額
		"case when hp.paid_total is not null then hp.paid_total else " +
			//売掛が有り、指定月時点での支払いが無ければnull
			"case when COALESCE(hp.total, 0) > 0 then null else " +
				//売掛が無ければ、売上金額
				"sct.sale_proceeds " +
			"end " +
		"end as paid_total, " +											// 入金済み

		//指定月時点での最終入金日
		"case when hp.max_receivable_date is not null then hp.max_receivable_date else " +
			//売掛が有り、指定月時点での支払い日が無ければnull
			"case when COALESCE(hp.total, 0) > 0 then null else " +
				//売掛が無ければ、契約日
				"case when s.sal_open_date is not null then s.sal_open_date else sct.reg_date end " +
			"end " +
		"end as last_receipt_date, " +									// 最終入金日

		"k.kya_last_purchase_date AS lastVisitDate, " +					// 最終来店日
		"COALESCE(hp.receivable, 0) AS receivable, " +					// 売掛残
		"cde.used_cnt, " +												// 使用済枚数
		"cde.used_available_price, " +									// 消費金額
		"cde.un_used_available_price, " +								// 預かり残高
		"cde.firstDigestionDate, " +									// 初回消化日
		"cde.finalDigestionDate, " +									// 最終消化日
		"coalesce(sa.sal_sale_proceeds, 0) * -1 as cancel_price, " +	// 解約金額
		"( " +
		" select " +
		"  coalesce(sum(sal_sale_proceeds), 0) " +
		" from " +
		"  sales sa2 " +
		" where " +
		"  sa2.company_cd = /*companyCd*/ " +
		"  and sa2.company_cd = sa.company_cd " +
		"  and sa2.office_cd = sa.office_cd " +
		"  and sa2.sal_term_id = sa.sal_term_id " +
		"  and sa2.sal_group_no = sa.sal_group_no " +
		"  and not ( " +
		"     sa2.company_cd = sa.company_cd " +
		"   and sa2.office_cd = sa.office_cd " +
		"   and sa2.sal_term_id = sa.sal_term_id " +
		"   and sa2.sales_no = sa.sales_no " +
		"  ) " +
		") as cancel_price_sum " + // 解約料

        // #1906 購入時の金種での検索条件を追加
          ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_cash   / sad.sad_amount else 0 end as sad_sale_proceeds_cash "   // 現金での購入金額
        + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_credit / sad.sad_amount else 0 end as sad_sale_proceeds_credit " // クレジットカードでの購入金額
        + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_ticket / sad.sad_amount else 0 end as sad_sale_proceeds_ticket " // 商品券での購入金額
        + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_point            / sad.sad_amount else 0 end as sad_use_point "            // 購入時の利用ポイント
        + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_charge           / sad.sad_amount else 0 end as sad_use_charge " +         // チャージチケットでの購入金額
        // #1906 購入時の金種での検索条件を追加

        // 2018/7/4 追加(start)
		  ", total_receivable_cash "
		+ ", total_receivable_credit "
		+ ", total_receivable_ticket "
		+ ", total_receivable_remittance "
		+ ", total_receivable_transfer "
		+ ", total_receivable_change " +
        // 2018/7/4 追加(end)

		"from " +
		" sales_course_tickets sct " +

	    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の結合条件
        "INNER JOIN tenpo_group_mapping tgm " +
	    "ON sct.company_cd = tgm.company_cd " +
        "AND sct.office_cd = tgm.office_cd " +
	    "INNER JOIN hansoku_user hu " +
        "ON hu.company_cd = tgm.company_cd " +
	    "AND hu.tenpo_group_no = tgm.tenpo_group_no " +
        "/*END*/ " +

        "left outer join " +
		"   kokyaku k on ( " +
		"    k.company_cd = sct.company_cd " +
		"    and k.kya_kaiin_no = sct.kaiin_no " +
		"   ) " +
		"left outer join " +
		" office_of_period oop on ( " +
		"  oop.office_cd = sct.office_cd " +
		"  and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') " +
		"  and to_char(oop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd') " +
		" ) " +

		//契約日の取得
		"left outer join sales s on (sct.company_cd = s.company_cd and sct.office_cd = s.office_cd and sct.term_id = s.sal_term_id and sct.sales_no = s.sales_no) " +

		//返品の売上
        "left outer join sales return_s on (sct.company_cd = return_s.company_cd and sct.office_cd = return_s.sal_returned_office_cd and sct.term_id = return_s.sal_returned_term_id and sct.sales_no = return_s.sal_returned_resheet_no) " +

        // #1906 購入時の金種での検索条件を追加
        "/*IF paymentType == null*/ " +
        "left outer join " + // 支払い金種の条件指定がない場合、インポートチケットも検索対象とするため外部結合とする
        "/*END*/ " +
        "/*IF paymentType != null*/ " +
        "inner join " + // 支払い金種の条件指定がある場合、売上が発生していないインポートチケットは検索除外とするため内部結合とする
        "/*END*/ " +
        // #1906 購入時の金種での検索条件を追加
		" sales_details sad on ( " +
		"  sad.company_cd = sct.company_cd " +
		"  and sad.office_cd = sct.office_cd " +
		"  and sad.sad_term_id = sct.term_id " +
		"  and sad.sales_no = sct.sales_no " +
		"  and sad.sales_details_no = sct.sales_details_no " +
		" ) " +

        // ------------------------------------------ 2018/7/9 変更(start)
        // #1906 購入時の金種での検索条件を追加
        // "/*IF cardTypeCd != null*/" +
        // "inner join sales_credit cre " +
        // "on cre.company_cd = sad.company_cd " +
        // "and cre.office_cd = sad.office_cd " +
        // "and cre.term_id = sad.sad_term_id " +
        // "and cre.sales_no = sad.sales_no " +
        // "and cre.card_type_cd = /*cardTypeCd*/ " +
        // "/*END*/" +
        // #1906 購入時の金種での検索条件を追加

        // 購入時の金種での検索条件変更のため次のように変更
        // 従来：初回支払いのみ
        // 今回：初回＋２回目以後の双方
        // 検索条件に該当するキー情報が２つになるため、
        // 下記のWHERE句にて設定
        // **************************** 該当用 LEFT JOIN 追加(start)
        "/*IF paymentType == 2 && cardTypeCd != null*/" +
        "LEFT JOIN sales_credit cre " +
        "on cre.company_cd = sad.company_cd " +
        "and cre.office_cd = sad.office_cd " +
        "and cre.term_id = sad.sad_term_id " +
        "and cre.sales_no = sad.sales_no " +
        "/*END*/" +
        // **************************** 該当用 LEFT JOIN 追加(end)
        // ------------------------------------------ 2018/7/9 変更(end)

		//解約売上
		"left outer join " +
		" sales sa on ( " +
		"  sa.company_cd = sct.company_cd " +
		"  and sa.office_cd = sct.cancel_office_cd " +
		"  and sa.sal_term_id = sct.cancel_term_id " +
		"  and sa.sales_no = sct.cancel_sales_no " +
		" ) " +
		"left outer join " +
		" office o on ( " +
		"  o.office_cd = sct.office_cd " +
		" ) " +

		"left outer join " +
        "(select " +
        "hp.company_cd, hp.office_cd, hp.term_id, hp.sales_no, hp.sales_details_no, " +
        "COALESCE(hp.total, 0) - (COALESCE(hpd.paid, 0) + COALESCE(hp.handsel, 0)) as receivable, " +
        "COALESCE(hpd.paid, 0) + COALESCE(hp.handsel, 0) as paid_total, " +
        //頭金があって、売掛支払い日が無ければ、頭金支払い日が最終入金日
        "case when hp.handsel > 0 and hpd.max_receivable_date is null then hp.handsel_date else hpd.max_receivable_date end as max_receivable_date, " +
        "hp.total " +
        "from hire_purchase hp " +
        "left outer join " +
        "(select " +
        "company_cd, office_cd, term_id, sales_no, sales_details_no, " +
        "sum(COALESCE(receivable_cash, 0) + COALESCE(receivable_credit, 0) + COALESCE(receivable_ticket, 0) + COALESCE(receivable_remittance, 0) + COALESCE(receivable_transfer, 0) + COALESCE(receivable_change, 0)) as paid, " +
        "max(receivable_date) as max_receivable_date " +
        "from hire_purchase_details " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "and to_char(receivable_date, 'yyyymm') <= /*targetMonth*/ " +
        "and cancel_ticket_flag = false " +
        "group by company_cd, office_cd, term_id, sales_no, sales_details_no) as hpd " +
        "on (hp.company_cd = hpd.company_cd and hp.office_cd = hpd.office_cd and hp.term_id = hpd.term_id and hp.sales_no = hpd.sales_no and hp.sales_details_no = hpd.sales_details_no)) as hp on ( " +
		"  hp.company_cd = sct.company_cd " +
		"  and hp.office_cd = sct.office_cd " +
		"  and hp.term_id = sct.term_id " +
		"  and hp.sales_no = sct.sales_no " +
		"  and hp.sales_details_no = sct.sales_details_no " +
		" ) " +

		"left outer join " +
        "(select " +
        "company_cd, office_cd, term_id, sales_course_tickets_no, " +
        "count(case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then 1 else null end) as used_cnt, " +
        "sum  (case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then sale_proceeds else 0 end ) as used_available_price, " +		// 消化金額
        "count(case when used_sales_no is not null then 1 else null end) as sales_cnt, " +
        "sum  (case when (used_kbn = '0' or (used_kbn = '1' and to_char(used_date, 'yyyymm') > /*targetMonth*/)) then sale_proceeds else 0 end ) as un_used_available_price " +		// 預かり残高
        ",MIN(case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then " +
        	"case when used_date is not null then used_date else reg_date end " +
        "else null end) as firstDigestionDate " +								// 初回消化日
        ",MAX(case when used_kbn = '1' and (to_char(used_date, 'yyyymm') <= /*targetMonth*/ or used_date is null) then " +
        	"case when used_date is not null then used_date else reg_date end " +
        "else null end) as finalDigestionDate " +								// 最終消化日
        "from sales_course_tickets_details " +
        "where company_cd = /*companyCd*/ " +
        "group by company_cd, office_cd, term_id, sales_course_tickets_no) as cde " +
        "on (sct.company_cd = cde.company_cd and sct.office_cd = cde.office_cd and sct.term_id = cde.term_id and sct.sales_course_tickets_no = cde.sales_course_tickets_no)" +

        // 2018/7/4 追加(start)
        SELECT_TICKET_WITH_DELETEABLE_FLG_PURCHASE +
        // 2018/7/4 追加(end)

		"where " +
		" sct.company_cd = /*companyCd*/ " +
		" and sct.delete_flag = true " +

	    "/*IF officeCd == null && isLimitedDisplayKokyaku1*/ " + // 限定検索設定が有効の場合の検索条件
        "AND hu.ha_user_id = /*haUserId*/ " +
        "/*END*/ " +

		"/*IF kaiinNo != null*/ " +
		" and k.kya_public_kaiin_no like /*kaiinNo*/ || '%' " +
		"/*END*/ " +

		"/*IF kyaName != null*/ " +
		" and ( " +
		"   ( " +
		"    replace( " +
		"     replace( " +
		"      translate( " +
		"       lower(sct.kya_name), " +
		"       'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', " +
		"       'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz' " +
		"      ) " +
		"      , " +
		"      '　', " +
		"      '' " +
		"     ), " +
		"     ' ', " +
		"     '' " +
		"    ) LIKE '%' || /*kyaName*/ || '%' " +
		"   ) " +
		"   or " +
		"   ( " +
		"    ( " +
		"     replace( " +
		"      replace( " +
		"       translate( " +
		"        lower(k.kya_name), " +
		"        'ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ', " +
		"        'abcdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyz' " +
		"       ) " +
		"       , " +
		"       '　', " +
		"       '' " +
		"      ), " +
		"      ' ', " +
		"      '' " +
		"     ) LIKE '%' || /*kyaName*/ || '%' " +
		"    ) " +
		"    or " +
		"    ( " +
		"     replace( " +
		"      replace( " +
		"       k.kya_furigana, " +
		"       '　', " +
		"       '' " +
		"      ), " +
		"      ' ', " +
		"      '' " +
		"     ) LIKE '%' || /*kyaName*/'aaa' || '%' " +
		"    ) " +
		"   ) " +
		"  ) " +
		"/*END*/ " +

		"/*IF ticketsName != null*/ " +
		" and sct.goods_name like '%' || /*ticketsName*/ || '%' " +
		"/*END*/ " +

		"/*IF officeCd != null*/ " +
		" and sct.office_cd = /*officeCd*/ " +
		"/*END*/ " +

		"/*IF salesGoodsTantouName != null*/and COALESCE(sad.sales_goods_tantou_name, sct.tantou_name) like '%' || /*salesGoodsTantouName*/ || '%'/*END*/ " +

		"/*IF regDateFr != null*/ " +
		" and to_char((case when s.sal_open_date is not null then s.sal_open_date else sct.reg_date end), 'yyyymmdd') >= /*regDateFr*/ " +
		"/*END*/ " +

		"/*IF regDateTo != null*/ " +
		" and to_char((case when s.sal_open_date is not null then s.sal_open_date else sct.reg_date end), 'yyyymmdd') <= /*regDateTo*/ " +
		"/*END*/ " +

		"/*IF cancelDateFr != null*/ " +
		" and to_char((case when sa.sal_open_date is not null then sa.sal_open_date else sct.upd_date end), 'yyyymmdd') >= /*cancelDateFr*/ " +
		"/*END*/ " +

		"/*IF cancelDateTo != null*/ " +
		" and to_char((case when sa.sal_open_date is not null then sa.sal_open_date else sct.upd_date end), 'yyyymmdd') <= /*cancelDateTo*/ " +
		"/*END*/ " +

		//指定月時点のコースチケット
		"and to_char(COALESCE(s.sal_open_date, sct.reg_date), 'yyyymm') <= /*targetMonth*/ " +
        "and to_char(COALESCE(sa.sal_open_date, COALESCE(return_s.sal_open_date, sct.upd_date)), 'yyyymm') <= /*targetMonth*/ "

		// 2018/7/9 変更
        // ------------------------------------------------------------------------------------------------------------- 変更前(start)
        // #1906 購入時の金種での検索条件を追加
		// + "/*IF paymentType == 1*/ " // 支払い金種：現金の場合
		// + "and sad.sad_sale_proceeds_cash != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 2*/ " // 支払い金種：クレジットの場合
		// + "and sad.sad_sale_proceeds_credit != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 3*/ " // 支払い金種：商品券の場合
		// + "and sad.sad_sale_proceeds_ticket != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 4*/ " // 支払い金種：チャージの場合
		// + "and sad.sad_use_charge != 0 "
		// + "/*END*/ "
		// + "/*IF paymentType == 5*/ " // 支払い金種：ポイント現金の場合
		// + "and sad.sad_use_point != 0 "
		// + "/*END*/ "
        // ------------------------------------------------------------------------------------------------------------- 変更前(end)
        // ------------------------------------------------------------------------------------------------------------- 変更後(start)
        + "/*IF paymentType == 1*/ " // 支払い金種：現金の場合
		+ " and (case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_cash / sad.sad_amount) + COALESCE(hpd_total.total_receivable_cash, 0)"
		+ "       else COALESCE(hpd_total.total_receivable_cash, 0) end) != 0 "
        + "/*END*/ "
        + "/*IF paymentType == 2*/ " // 支払い金種：クレジットの場合
		+ " and (case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_credit / sad.sad_amount) + COALESCE(hpd_total.total_receivable_credit, 0)"
		+ "       else COALESCE(hpd_total.total_receivable_credit, 0) end) != 0 "
        + "/*END*/ "
        + "/*IF paymentType == 3*/ " // 支払い金種：商品券の場合
		+ " and (case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_ticket / sad.sad_amount) + COALESCE(hpd_total.total_receivable_ticket, 0)"
		+ "       else COALESCE(hpd_total.total_receivable_ticket, 0) end) != 0 "
        + "/*END*/ "
        + "/*IF paymentType == 4*/ " // 支払い金種：チャージの場合
		+ " and sad.sad_use_charge != 0 "
        + "/*END*/ "
        + "/*IF paymentType == 5*/ " // 支払い金種：ポイント現金の場合
		+ " and sad.sad_use_point != 0 "
        + "/*END*/ "
        // ------------------------------------------------------------------------------------------------------------- 変更後(end)

		// **** 2018/7/9 追加(start)
		+ "/*IF paymentType == 6*/ " // 支払い金種：送金の場合
		+ "and COALESCE(hpd_total.total_receivable_remittance, 0) !=0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 7*/ " // 支払い金種：振込の場合
		+ "and COALESCE(hpd_total.total_receivable_transfer, 0) !=0 "
		+ "/*END*/ "
		+ "/*IF paymentType == 8*/ " // 支払い金種：振替の場合
		+ "and COALESCE(hpd_total.total_receivable_change, 0) !=0 "
		+ "/*END*/ "
		// **** 2018/7/9 追加(end)

        // #1906 購入時の金種での検索条件を追加

		// **** 2018/7/9 追加(start)
        + "/*IF paymentType == 2 && cardTypeCd != null*/"
        + "and cre.card_type_cd = /*cardTypeCd*/ "
        + "/*END*/"
		// **** 2018/7/9 追加(end)

        ;

	/**
	 * 解約済コースチケットの件数
	 * @param companyCd
	 * @param kaiinNo
	 * @param kyaName
	 * @param goodsId
	 * @param ticketsName
	 * @param officeCd
	 * @param salesGoodsTantouName
	 * @param regDate
	 * @param cancelDate
	 * @return
	 */
	@Sql(
        "select count(1) FROM ( " +

        SELECT_CANCEL_COURCE_TICKET_FLG + ") a "

		)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd", "salesGoodsTantouName" ,"regDateFr", "regDateTo", "cancelDateFr", "cancelDateTo", "targetMonth", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd" })
	public int selectCancelCourceTicketCnt(Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd, String salesGoodsTantouName , String regDateFr, String regDateTo, String cancelDateFr, String cancelDateTo, String targetMonth, String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd);

	/**
	 * 解約済コースチケットの検索
	 * @param companyCd
	 * @param kaiinNo
	 * @param kyaName
	 * @param goodsId
	 * @param ticketsName
	 * @param officeCd
	 * @param salesGoodsTantouName
	 * @param regDate
	 * @param cancelDate
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
        "select " +
        // 2018/7/4
        // ------------------------------------------------------------------------------------------------------------- 追加(start)
        // 現金での購入金額＋売掛入金金額
        "  COALESCE(v.sad_sale_proceeds_cash, 0) + COALESCE(v.total_receivable_cash, 0) as sad_sale_proceeds_cash, "
        // クレジットカードでの購入金額＋売掛入金金額
        + " COALESCE(v.sad_sale_proceeds_credit, 0) + COALESCE(v.total_receivable_credit, 0) as sad_sale_proceeds_credit, "
        // 商品券での購入金額＋売掛入金金額
        + " COALESCE(v.sad_sale_proceeds_ticket, 0) + COALESCE(v.total_receivable_ticket, 0) as sad_sale_proceeds_ticket, "
        // 購入時の利用ポイント（従来と同一）sad_use_point
        // チャージチケットでの購入金額（従来と同一） sad_use_charge
        // 送金での売掛入金金額
        + " COALESCE(v.total_receivable_remittance, 0) AS sad_receivable_remittance, "
        // 振込での売掛入金金額
        + " COALESCE(v.total_receivable_transfer, 0) AS sad_receivable_transfer, "
        // 振替での売掛入金金額
        + " COALESCE(v.total_receivable_change, 0) AS sad_receivable_change, " +
        // 売掛金額合計（現在は未使用）
        // + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
        // ------------------------------------------------------------------------------------------------------------- 追加(end)

        " *, " +
        //" coalesce(v.cancel_date, v.upd_date) as cancel_date_disp, " +
        " coalesce(v.total_round, 0) - used_cnt as rest_cnt, " + // 残枚数
        " (cancel_price - cancel_price_sum)as return_price, " + // 返金金額
        " receivable as return_offset " + // 返金時売掛相殺分

        "from (" +

	        SELECT_CANCEL_COURCE_TICKET_FLG +

	    ") v " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCELDATE_ASC*/ORDER BY cancel_date_disp ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCELDATE_DESC*/ORDER BY cancel_date_disp DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_ASC*/ORDER BY of_sort_no is null, of_sort_no ASC, office_cd ASC, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OFNAME_DESC*/ORDER BY of_sort_no is not null, of_sort_no DESC, office_cd DESC, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_ASC*/ORDER BY sales_goods_tantou_name ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_GOODS_TANTOU_NAME_DESC*/ORDER BY sales_goods_tantou_name DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ORDER BY open_date ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ORDER BY open_date DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_ASC*/ORDER BY tickets_no_remarks is null, tickets_no_remarks ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TICKETSNOREMARKS_DESC*/ORDER BY tickets_no_remarks is not null, tickets_no_remarks DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_ASC*/ORDER BY goods_name ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOODSNAME_DESC*/ORDER BY goods_name DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya_name ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya_name DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_AVAILABLE_PRICE_ASC*/ORDER BY total_available_price ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_TOTAL_AVAILABLE_PRICE_DESC*/ORDER BY total_available_price DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAID_TOTAL_ASC*/ORDER BY paid_total ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PAID_TOTAL_DESC*/ORDER BY paid_total DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIVABLE_ASC*/ORDER BY receivable ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RECEIVABLE_DESC*/ORDER BY receivable DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USEDCNT_ASC*/ORDER BY used_cnt ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USEDCNT_DESC*/ORDER BY used_cnt DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USED_AVAILABLE_PRICE_ASC*/ORDER BY used_available_price ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_USED_AVAILABLE_PRICE_DESC*/ORDER BY used_available_price DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESTCNT_ASC*/ORDER BY rest_cnt ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RESTCNT_DESC*/ORDER BY rest_cnt DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_UN_USED_AVAILABLE_PRICE_ASC*/ORDER BY un_used_available_price ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_UN_USED_AVAILABLE_PRICE_DESC*/ORDER BY un_used_available_price DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_ASC*/ORDER BY cancel_price ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_DESC*/ORDER BY cancel_price DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_SUM_ASC*/ORDER BY cancel_price_sum ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CANCEL_PRICE_SUM_DESC*/ORDER BY cancel_price_sum DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RETURN_PRICE_ASC*/ORDER BY return_price ASC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_RETURN_PRICE_DESC*/ORDER BY return_price DESC, of_sort_no, office_cd, term_id, sales_course_tickets_no DESC/*END*/ " +

        "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
	)
	@Arguments( { "companyCd", "kaiinNo", "kyaName", "goodsId", "ticketsName", "officeCd", "salesGoodsTantouName" , "regDateFr", "regDateTo", "cancelDateFr", "cancelDateTo", "targetMonth", "haUserId", "isLimitedDisplayKokyaku1", "paymentType", "cardTypeCd", "sortType", "dispCntFrom", "dispCnt" })
	public List<SalesCourseTicketsDto> selectCancelCourceTicket(Integer companyCd, String kaiinNo, String kyaName, String goodsId, String ticketsName, Integer officeCd, String salesGoodsTantouName , String regDateFr, String regDateTo, String cancelDateFr, String cancelDateTo, String targetMonth,
				String haUserId, boolean isLimitedDisplayKokyaku1, Integer paymentType, Integer cardTypeCd,
				String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 利用済チケット数を含んだコースチケットの検索（主キーでの取得）
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
        "select " +
        "sct.*, " +

        //契約日 売上が無ければコースチケットの登録日
        "case when s.sal_open_date is not null then s.sal_open_date else sct.reg_date end as open_date, " +
		//解約日 売上が無ければコースチケットの更新日
		"COALESCE(sal_can.sal_open_date, COALESCE(sal_ret.sal_open_date, sct.upd_date)) as cancel_date_disp, " +
        "oop.of_name, " +
        "cde.used_cnt, " +
        "case when sct.total_round - cde.used_cnt >= 0 then sct.total_round - cde.used_cnt " +
        "else 0 end as rest_cnt " +
        ",get_receipt_no(sct.company_cd, sct.office_cd, sct.term_id, sct.sales_no) AS receipt_no " +
        ",sal_ret.office_cd as ret_office_cd" +
        ",sal_ret.sal_term_id as ret_term_id" +
        ",sal_ret.sales_no as ret_sales_no" +
        ",sal_ret.sal_ha_user_name as ret_ha_user_name" +
        ",sal_can.sal_ha_user_name as can_ha_user_name" +
        // #1906 購入時の金種での検索条件を追加
        //   ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_cash   / sad.sad_amount else 0 end as sad_sale_proceeds_cash "   // 現金での購入金額
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_credit / sad.sad_amount else 0 end as sad_sale_proceeds_credit " // クレジットカードでの購入金額
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_sale_proceeds_ticket / sad.sad_amount else 0 end as sad_sale_proceeds_ticket " // 商品券での購入金額
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_point            / sad.sad_amount else 0 end as sad_use_point "            // 購入時の利用ポイント
        // + ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_charge           / sad.sad_amount else 0 end as sad_use_charge " +         // チャージチケットでの購入金額
        // #1906 購入時の金種での検索条件を追加

        // 2018/7/2
        // ------------------------------------------------------------------------------------------------------------- 変更後(start)
		// ポイント、チャージチケットは従来のまま設定
		/* ------ 追加 ------ (start) */
		// 現金での購入金額＋売掛入金金額
		",   case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_cash / sad.sad_amount) + COALESCE(hpd_total.total_receivable_cash, 0) else COALESCE(hpd_total.total_receivable_cash, 0) end as sad_sale_proceeds_cash "
		// クレジットカードでの購入金額＋売掛入金金額
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_credit / sad.sad_amount) + COALESCE(hpd_total.total_receivable_credit, 0) else COALESCE(hpd_total.total_receivable_credit, 0) end as sad_sale_proceeds_credit "
		// 商品券での購入金額＋売掛入金金額
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 "
		+ "       then (sad.sad_sale_proceeds_ticket / sad.sad_amount) + COALESCE(hpd_total.total_receivable_ticket, 0) else COALESCE(hpd_total.total_receivable_ticket, 0) end as sad_sale_proceeds_ticket "
		// 購入時の利用ポイント（従来と同一）
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_point            / sad.sad_amount else 0 end as sad_use_point "
		// チャージチケットでの購入金額（従来と同一）
		+ ", case when sad.sad_amount is not null and sad.sad_amount > 0 then sad.sad_use_charge           / sad.sad_amount else 0 end as sad_use_charge "
		// 送金での売掛入金金額
		+ ", COALESCE(hpd_total.total_receivable_remittance, 0) AS sad_receivable_remittance "
		// 振込での売掛入金金額
		+ ", COALESCE(hpd_total.total_receivable_transfer, 0) AS sad_receivable_transfer "
		// 振替での売掛入金金額
		+ ", COALESCE(hpd_total.total_receivable_change, 0) AS sad_receivable_change " +
		// 売掛金額合計（現在は未使用）
		// + ", total_purchase_price + COALESCE(hpd_total.total_payment_amount, 0) AS total_payment_amount " +
        // ------------------------------------------------------------------------------------------------------------- 変更後(end)

        " from sales_course_tickets sct " +

        // #1906 購入時の金種での検索条件を追加
        "left outer join "+
		" sales_details sad on ( " +
		"  sad.company_cd = sct.company_cd " +
		"  and sad.office_cd = sct.office_cd " +
		"  and sad.sad_term_id = sct.term_id " +
		"  and sad.sales_no = sct.sales_no " +
		"  and sad.sales_details_no = sct.sales_details_no " +
		" ) " +
        // #1906 購入時の金種での検索条件を追加

        //契約日の取得
        "left outer join sales s on (sct.company_cd = s.company_cd and sct.office_cd = s.office_cd and sct.term_id = s.sal_term_id and sct.sales_no = s.sales_no)" +

        /** 返品売上情報**/
        "left join sales sal_ret " +
        "on sal_ret.company_cd = sct.company_cd " +
        "and sal_ret.sal_returned_office_cd = sct.office_cd " +
        "and sal_ret.sal_returned_term_id = sct.term_id " +
        "and sal_ret.sal_returned_resheet_no = sct.sales_no " +

        /** 解約売上情報**/
        "left join sales sal_can " +
        "on sal_can.company_cd = sct.company_cd " +
        "and sal_can.office_cd = sct.cancel_office_cd " +
        "and sal_can.sal_term_id = sct.cancel_term_id " +
        "and sal_can.sales_no = sct.cancel_sales_no " +

        // 2018/7/3 追加(start)
		SELECT_TICKET_WITH_DELETEABLE_FLG_PURCHASE +
        // 2018/7/3 追加(end)

        "left outer join office_of_period oop on " +
        "(oop.office_cd = sct.office_cd " +
        "and to_char(oop.op_start_date, 'yyyymmdd') <= to_char(sct.upd_date, 'yyyymmdd') and to_char(oop.op_end_date, 'yyyymmdd') > to_char(sct.upd_date, 'yyyymmdd')) " +
        ", " +
        "(select " +
        "company_cd, office_cd, term_id, sales_course_tickets_no, " +
        "count(case when used_kbn = '1' and to_char(used_date, 'yyyymm') <= /*targetMonth*/ then 1 else null end) as used_cnt " +
        "from sales_course_tickets_details " +
        "where company_cd = /*companyCd*/ " +
        "group by company_cd, office_cd, term_id, sales_course_tickets_no) as cde " +

        "where sct.company_cd = cde.company_cd " +
        "and sct.office_cd = cde.office_cd " +
        "and sct.term_id = cde.term_id " +
        "and sct.sales_course_tickets_no = cde.sales_course_tickets_no " +
        //"and sct.delete_flag = false " + // 主キーで検索してれば余計な条件

        "and sct.company_cd = /*companyCd*/ " +
        "and sct.office_cd = /*officeCd*/ " +
        "and sct.term_id = /*termId*/ " +
        "and sct.sales_course_tickets_no = /*salesCourseTicketsNo*/ "

		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo", "targetMonth" })
	public SalesCourseTicketsDto selectTicketWithUsedCntById(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, String targetMonth);

	/**
	 * 会社コード、チケットIDで検索
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 * @return
	 */
	@Sql(
			"select count(1) from sales_course_tickets where company_cd = /*companyCd*/ and tickets_no_remarks = /*ticketsNoRemarks*/ and delete_flag = false"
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
        "sales_course_tickets " +
        "where " +
        "company_cd = /*companyCd*/ and false = (office_cd = /*officeCd*/ and term_id = /*termId*/ and sales_course_tickets_no = /*salesCourseTicketsNo*/) " +
        "and tickets_no_remarks = /*ticketsNoRemarks*/ and delete_flag = false"
		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo", "ticketsNoRemarks" })
	public int selectCntByNotIdTicketsNoRemarks(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, String ticketsNoRemarks);

	/**
	 * 顧客が所有するチケット
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
		"select * from " +
        "sales_course_tickets " +
        "where " +
        "company_cd = /*companyCd*/ and kaiin_no = /*kaiinNo*/ and delete_flag = false " +
        "and (to_char(limit_date, 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') or limit_date is null)" +
        "order by limit_date, company_cd, office_cd, term_id, sales_course_tickets_no"
		)
	@Arguments( { "companyCd", "kaiinNo" })
	public List<SalesCourseTicketsDto> selectByKaiinNo(Integer companyCd, String kaiinNo);

	/**
	 * 顧客が所有する未使用チケット
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"select sct.*, goods.gds_sd_goods_text, goods.gds_goods_image, goods.gds_goods_id from " +
	        "sales_course_tickets sct " +
	        "left outer join goods on (goods.company_cd = sct.company_cd and goods.gds_goods_id = sct.goods_id) " +
	        "where " +
	        "exists ( " +
	        "select sales_course_tickets_no from sales_course_tickets_details sctd " +
	        "where " +
	        "sct.company_cd = sctd.company_cd " +
	        "and sct.office_cd = sctd.office_cd " +
	        "and sct.term_id = sctd.term_id " +
	        "and sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
	        "and sctd.used_kbn = '0' " +
	        "and sctd.reservation_cd is null) " +
	        "and sct.company_cd = /*companyCd*/ and sct.kaiin_no = /*kaiinNo*/ and sct.delete_flag = false " +
	        "and (to_char(sct.limit_date, 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd') or limit_date is null)" +
	        "order by sct.limit_date, sct.company_cd, sct.office_cd, sct.term_id, sct.sales_course_tickets_no"
			)
	@Arguments( { "companyCd", "kaiinNo" })
	public List<SalesCourseTicketsDto> selectByKaiinNoNotUse(Integer companyCd, String kaiinNo);

	/**
	 * チケットIDで検索
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 * @return
	 */
	@Sql(
		"select t.* from " +
        "sales_course_tickets t " +
			" /*IF isLimitedDisplayKokyaku1*/ " +
			   " INNER JOIN tenpo_group_mapping m1 " +
			      "ON t.company_cd = m1.company_cd " +
			     "AND t.office_cd = m1.office_cd " +
			   "INNER JOIN tenpo_group tg " +
			      "ON m1.tenpo_group_no = tg.tenpo_group_no " +
			     "AND m1.company_cd = tg.company_cd " +
			   "INNER JOIN tenpo_group_mapping m2 " +
			      "ON tg.tenpo_group_no = m2.tenpo_group_no " +
			     "AND tg.company_cd = m2.company_cd " +
			   "INNER JOIN tenpo_group_mapping m3 " +
			      "ON m2.office_cd = m3.office_cd " +
			     "AND m2.company_cd = m3.company_cd " +
			   "INNER JOIN hansoku_user hu " +
			     "ON m3.tenpo_group_no = hu.tenpo_group_no " +
			    "AND m3.company_cd = hu.company_cd " +
			" /*END*/ " +
        "where " +
        "t.company_cd = /*companyCd*/ and t.tickets_no_remarks = /*ticketsNoRemarks*/ and t.delete_flag = false " +
        "and (to_char(t.limit_date, 'yyyymmdd') >= to_char(current_timestamp, 'yyyymmdd')  or t.limit_date is null)" +
		" /*IF isLimitedDisplayKokyaku1*/ " +
		  "AND hu.ha_user_id = /*haUserId*/ " +
		  "AND (tg.tenpo_group_kbn = '1' OR tg.tenpo_group_kbn IS NULL) " +
		" /*END*/ " +
        "order by t.limit_date, t.company_cd, t.office_cd, t.term_id, t.sales_course_tickets_no"
		)
	@Arguments( { "companyCd", "ticketsNoRemarks", "haUserId", "isLimitedDisplayKokyaku1" })
	public List<SalesCourseTicketsDto> selectByTicketsNoRemarks(Integer companyCd, String ticketsNoRemarks, String haUserId, boolean isLimitedDisplayKokyaku1);

	/**
	 * 未使用コースチケット件数取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"sales_course_tickets sct " +
				"JOIN sales_course_tickets_details sctd ON sct.sales_course_tickets_no = sctd.sales_course_tickets_no and sctd.company_cd = /*companyCd*/ " +
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND " +
				"sct.kaiin_no = /*kaiinNo*/ " +
				"AND " +
				"sct.delete_flag = false " +
				"AND " +
				"sctd.used_kbn = '0' " +
				"AND " +
				"( sct.limit_date is null or to_char( sct.limit_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) "
		)
	@Arguments( { "companyCd", "kaiinNo" })
	public int selectCntAvailableByKaiinNo( Integer companyCd, String kaiinNo );

	/**
	 * 未使用コースチケット情報取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"distinct( sct.* ), case when sct.actual_date is null then 1 else 0 end AS ad_check " +
			"FROM " +
				"sales_course_tickets sct " +
				"JOIN sales_course_tickets_details sctd ON sct.sales_course_tickets_no = sctd.sales_course_tickets_no and sctd.company_cd = /*companyCd*/ " +
			"WHERE " +
				"sct.company_cd = /*companyCd*/ " +
				"AND " +
				"sct.kaiin_no = /*kaiinNo*/ " +
				"AND " +
				"sct.delete_flag = false " +
				"AND " +
				"sct.sales_course_tickets_no IN ( SELECT sales_course_tickets_no FROM sales_course_tickets_details WHERE company_cd = /*companyCd*/ AND used_kbn = '0' )  " +
				"AND " +
				"( sct.limit_date is null or to_char( sct.limit_date, 'yyyy/MM/dd' ) >= to_char( now(), 'yyyy/MM/dd' ) ) " +

			"/*IF sortType == null*/" +
			"ORDER BY sct.sales_course_tickets_no ASC " +
			"/*END*/" +

			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GOJYUUON_ASC*/ORDER BY sct.goods_name, sct.sales_course_tickets_no/*END*/ " +

			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY ad_check ASC, sct.actual_date, sct.sales_course_tickets_no/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY ad_check ASC, sct.actual_date DESC, sct.sales_course_tickets_no/*END*/ "

		)
	@Arguments( { "companyCd", "kaiinNo", "sortType"})
	public List<SalesCourseTicketsDto> selectAvailableByKaiinNo( Integer companyCd, String kaiinNo, String sortType );

	/**
	 * @param salesCourseTicketsDto
	 * @return
	 */
	@NoPersistentProperty("salesCourseTicketsNo")
	public int insert(SalesCourseTicketsDto salesCourseTicketsDto);

	/**
	 * @param salesCourseTicketsDto
	 * @return
	 */
	public int update(SalesCourseTicketsDto salesCourseTicketsDto);

	/**
	 * @param salesCourseTicketsDto
	 * @return
	 */
	public int delete(SalesCourseTicketsDto salesCourseTicketsDto);

	/**
	 * 販売済コースチケット番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_course_tickets_sales_course_tickets_no_seq') AS SEQ")
	public Integer getCurrvalSalesCourseTicketsNoSeq();

	/**
	 * 削除フラグ更新
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 * @return
	 */
	@Sql(
		"update sales_course_tickets set delete_flag = /*deleteFlag*/ " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and sales_course_tickets_no = /*salesCourseTicketsNo*/"
		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesCourseTicketsNo", "deleteFlag" })
	public int updateDeleteFlagByKey(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, boolean deleteFlag);

	/**
	 * コースチケットの検索（sales_no、sales_details_noでの取得）
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql(
        "select " +
        "sct.* " +

        "from sales_course_tickets sct " +

        "where sct.company_cd = /*companyCd*/ " +
        "and sct.office_cd = /*officeCd*/ " +
        "and sct.term_id = /*termId*/ " +
        "and sct.sales_no = /*salesNo*/ " +
        "and sct.sales_details_no = /*salesDetailsNo*/ "

		)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo" })
	public SalesCourseTicketsDto selectBySales(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);


	/**
	 * コースチケットの最小契約日
	 *
	 * @param companyCd 会社ｺｰﾄﾞ
	 * @return
	 */
	@Sql(
        "select " +
        "min(case when s.sal_open_date is not null then s.sal_open_date else sct.reg_date end) as min_open_date " +
        "from sales_course_tickets sct " +
        "left outer join sales s on (sct.company_cd = s.company_cd and sct.office_cd = s.office_cd and sct.term_id = s.sal_term_id and sct.sales_no = s.sales_no) " +
        "where " +
        "sct.company_cd = /*companyCd*/ " +
        "and sct.delete_flag = false"
		)
	@Arguments( { "companyCd" })
	public Timestamp selectMinContractDate(Integer companyCd);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE TEMPORARY TABLE data_archive_course_tickets AS " +
			"SELECT company_cd, office_cd, term_id, sales_course_tickets_no, kaiin_no " +
			"FROM sales_course_tickets " +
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
			"AND sales_no != 0 " +   // POS運用データ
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
		"CREATE INDEX idx_data_archive_course_tickets ON data_archive_course_tickets(" +
			"company_cd, office_cd, term_id, sales_course_tickets_no, kaiin_no)"
	)
	@Arguments({})
	public void createDataArchiveIndex();

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_course_tickets tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_course_tickets tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_course_tickets_no = tb2.sales_course_tickets_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();

	static final String SELECT_HISTORY_LIST =
			"SELECT \r\n" +
			"	1 AS REC_KBN\r\n" +
			"	,COALESCE(sct.reg_date, sal.sal_sales_date) as sal_sales_date\r\n" +
			"	,sct.company_cd\r\n" +
			"	,sct.office_cd\r\n" +
			"	,sct.term_id\r\n" +
			"	,sct.sales_course_tickets_no\r\n" +
			"	,(SELECT ha_user_name FROM hansoku_user hus WHERE hus.company_cd=rr.company_cd AND hus.ha_user_id=rr.tantou_id) AS staffIncharge \r\n" +
			"FROM sales_course_tickets sct\r\n" +
			"\r\n" +
			"LEFT JOIN sales sal\r\n" +
			"ON sal.company_cd = sct.company_cd\r\n" +
			"AND sal.office_cd = sct.office_cd\r\n" +
			"AND sal.sal_term_id = sct.term_id\r\n" +
			"AND sal.sales_no = sct.sales_no\r\n" +
			"\r\n" +
			"LEFT JOIN (\r\n" +
			"	SELECT \r\n" +
			"		company_cd\r\n" +
			"		,office_cd\r\n" +
			"		,term_id\r\n" +
			"		,sales_course_tickets_no\r\n" +
			"		,COUNT(1) AS used_cnt\r\n" +
			"	FROM sales_course_tickets_details\r\n" +
			"	WHERE company_cd = /*companyCd*/\r\n" +
			"	AND used_kbn = '" + HmConst.USED_KBN_USED + "'\r\n" +
			"	group by company_cd, office_cd, term_id, sales_course_tickets_no\r\n" +
			") cde \r\n" +
			"ON sct.company_cd = cde.company_cd\r\n" +
			"AND sct.office_cd = cde.office_cd\r\n" +
			"AND sct.term_id = cde.term_id\r\n" +
			"AND sct.sales_course_tickets_no = cde.sales_course_tickets_no\r\n" +
			"\r\n" +
			"LEFT JOIN reservation rr  \r\n" +
			"ON \r\n" +
			"sal.company_cd = rr.company_cd\r\n" +
			"AND sal.office_cd = rr.office_cd\r\n" +
			"AND sal.sal_term_id = rr.term_id\r\n" +
			"AND sal.sales_no = rr.sales_no\r\n"+
			"WHERE sct.company_cd = /*companyCd*/\r\n" +
			"AND sct.kaiin_no = /*kaiinNo*/\r\n" +
			"AND (sct.delete_flag = false OR sct.sales_cancel_tickets_kbn IS NOT NULL)\r\n" +

			//有効期限切れのチケットは表示しない
			"/*IF limitOverFlag*/ " +
			"AND (sct.limit_date is null or to_char(sct.limit_date, 'yyyymmdd') >= TO_CHAR(current_timestamp, 'yyyymmdd'))\r\n" +
			"/*END*/ " +

			//残役務0回、返品・解約済みチケットは表示しない
			"/*IF alreadyUsedFlag*/ " +
			"AND (sct.total_round - COALESCE(cde.used_cnt, 0)) > 0\r\n" +
			"AND (sct.sales_cancel_tickets_kbn is null OR sct.sales_cancel_tickets_kbn NOT IN ('1', '2')) " +	//1:解約、2:返品
			"/*END*/ " +

			"\r\n" +
			"UNION ALL\r\n" +
			"SELECT \r\n" +
			"	4 AS REC_KBN \r\n" +
			"	,sal.sal_sales_date as sal_sales_date \r\n" +
			"	,sal.company_cd \r\n" +
			"	,sal.office_cd \r\n" +
			"	,sal.sal_term_id AS term_id \r\n" +
			"	,sal.sales_no as salesCourseTicketsNo\r\n" +
			"	,sal.sal_kya_tantou_name AS staffIncharge\r\n" +
			"FROM sales sal \r\n" +
			"\r\n" +
			"INNER JOIN sales_details sad \r\n" +
			"ON sal.company_cd = sad.company_cd\r\n" +
			"AND sal.office_cd = sad.office_cd\r\n" +
			"AND sal.sal_term_id = sad.sad_term_id\r\n" +
			"AND sal.sales_no = sad.sales_no \r\n" +
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_COURSE_TICKET + "'\r\n" +
			"\r\n" +
			"WHERE sal.company_cd = /*companyCd*/\r\n" +
			"AND sal.sal_kaiin_no = /*kaiinNo*/\r\n" +
			"AND sal.minus_sales_flg = true\r\n";

	/**
	 * コースチケット履歴一覧を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @param limitOverFlag
	 * @param alreadyUsedFlag
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
		SELECT_HISTORY_LIST +
		"ORDER BY sal_sales_date, rec_kbn\r\n" +
		"OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
	)
	@Arguments( { "companyCd", "kaiinNo", "limitOverFlag", "alreadyUsedFlag", "dispCntFrom", "dispCnt" })
	public List<SalesCourseTicketsDetailsDto> selectHistoryList(Integer companyCd, String kaiinNo, boolean limitOverFlag, boolean alreadyUsedFlag, int dispCntFrom, int dispCnt);

	/**
	 * コースチケット履歴件数を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @param limitOverFlag
	 * @param alreadyUsedFlag
	 * @return
	 */
	@Sql(
		"SELECT COUNT(1) FROM (\r\n" +
		SELECT_HISTORY_LIST +
		") a"
	)
	@Arguments( { "companyCd", "kaiinNo", "limitOverFlag", "alreadyUsedFlag" })
	public int selectHistoryCount(Integer companyCd, String kaiinNo, boolean limitOverFlag, boolean alreadyUsedFlag);
}
