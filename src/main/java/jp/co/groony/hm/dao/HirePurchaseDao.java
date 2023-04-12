package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HirePurchaseDepositSearchDto;
import jp.co.groony.hm.dto.HirePurchaseDto;
import jp.co.groony.hm.dto.ReceivableDto;

/**
 * 分割払DAO
 */
@S2Dao(bean=HirePurchaseDto.class)
public interface HirePurchaseDao {

	/**
	 * 全件検索
	 * @return
	 */
	public HirePurchaseDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no", "sales_details_no" })
	public HirePurchaseDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer salesNo, Integer salesDetailsNo);

	/**
	 * 売掛金合計を取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    SUM (receivable) " +
		"FROM " +
		"( " +
		"SELECT SUM(receivable) AS receivable " +
		  "FROM hire_purchase hp " +
		 "WHERE hp.company_cd = /*companyCd*/ " +
		   "AND NOT hp.delete_flg " +
		   "AND hp.kaiin_no = /*kyaKaiinNo*/ " +
		   "AND (hp.receivable_office_cd IS NULL OR hp.receivable_office_cd = 0) " +
		   "AND (hp.receivable_term_id IS NULL OR hp.receivable_term_id = '') " +
		   "AND (hp.receivable_sales_no IS NULL OR hp.receivable_sales_no = 0) " +
		"UNION ALL " +
		"SELECT " +
		"   SUM (receivable) AS receivable " +
		"FROM " +
		"   hire_purchase_import hpi " +
		"WHERE " +
		"   hpi.company_cd = /*companyCd*/ " +
		"AND NOT hpi.delete_flg " +
		"AND hpi.kaiin_no = /*kyaKaiinNo*/ " +
		") sub"
	)
	@Arguments( { "companyCd", "kyaKaiinNo" })
	public BigDecimal selectTotalByCompanyCdSalKaiinNo(Integer companyCd, String kyaKaiinNo);

	/**
	 * 未払い顧客数を取得
	 * @param companyCd						会社コード
	 * @param kashiramoji					頭文字
	 * @param kyaNameCond					顧客名
	 * @param kyaKaiinNoCond				会員番号
	 * @param zandakaZeroFlg				売掛金残高なし
	 * @param schTotalSta					売掛金合計 開始
	 * @param schTotalEnd					売掛金合計 終了
	 * @param schPaidTotalSta				入金額合計 開始
	 * @param schPaidTotalEnd				入金額合計 終了
	 * @param schReceivableSta				売掛金総残高 開始
	 * @param schReceivableEnd				売掛金総残高 終了
	 * @param schSadOpenDateSta				初回掛発生日 開始
	 * @param schSadOpenDateEnd				初回掛発生日 終了
	 * @param schHandselDateSta				初回入金日 開始
	 * @param schHandselDateEnd				初回入金日 終了
	 * @param schReceivableLastUpdateSta	最終入金日 開始
	 * @param schReceivableLastUpdateEnd	最終入金日 終了
	 * @param schLastReceivableDateSta		最終掛発生日 開始
	 * @param schLastReceivableDateEnd		最終掛発生日 終了
	 * @param schEndMonth					n月時点
	 * @param haUserId						販促ユーザー
	 * @param isLimitedDisplayKokyaku1		限定検索設定（パラメータ「limited.display.kokyaku1」がonかつログインユーザーの所属店舗グループ≠「全店」で有効）
	 * @return
	 */
	@Sql(
			"SELECT count(*) as all_data_cnt " +
			"FROM (" +
			SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_LIST_MAIN_SQL  +
			") as t "
		)
	@Arguments( { "companyCd", "kashiraMoji", "kyaNameCond", "kyaKaiinNoCond", "zandakaZeroFlg"
		, "schTotalSta", "schTotalEnd", "schPaidTotalSta", "schPaidTotalEnd"
		, "schReceivableSta", "schReceivableEnd"
		, "schSadOpenDateSta", "schSadOpenDateEnd", "schHandselDateSta", "schHandselDateEnd"
		, "schReceivableLastUpdateSta", "schReceivableLastUpdateEnd", "schLastReceivableDateSta", "schLastReceivableDateEnd"
		, "schEndMonth", "haUserId", "officeCd", "isLimitedDisplayKokyaku1"
		})
	public Integer selectAcountsReceivableKokyakuCount(
			Integer companyCd,
			String kashiraMoji,
			String kyaNameCond,
			String kyaKaiinNoCond
			,boolean zandakaZeroFlg
			,Integer schTotalSta,Integer schTotalEnd
			,Integer schPaidTotalSta,Integer schPaidTotalEnd
			,Integer schReceivableSta,Integer schReceivableEnd
			,Date schSadOpenDateSta,Date schSadOpenDateEnd
			,Date schHandselDateSta,Date schHandselDateEnd
			,Date schReceivableLastUpdateSta,Date schReceivableLastUpdateEnd
			,Date schLastReceivableDateSta,Date schLastReceivableDateEnd
			,Timestamp schEndMonth
			,String haUserId, Integer officeCd, boolean isLimitedDisplayKokyaku1
	);

	/**
	 * 未払い顧客リストを取得
	 * @param companyCd
	 * @param kashiraMoji
	 * @param kyaNameCond
	 * @param sortType017A0
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
		"SELECT DISTINCT " +
			"hire_purchase.*, " +
			"ko.kya_name as kya_name, " +
			"total - paid_total as zandaka " +
		"FROM " +
			"hire_purchase " +
			"JOIN (SELECT kokyaku.company_cd,kokyaku.kya_kaiin_no,kokyaku.kya_name,kokyaku.kya_furigana FROM kokyaku) ko ON " +
			"ko.company_cd = hire_purchase.company_cd " +
			"AND ko.kya_kaiin_no = hire_purchase.kaiin_no " +
		"WHERE " +
			"hire_purchase.company_cd = /*companyCd*/ " +
			"AND delete_flg = false " +
			"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(ko.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
			"/*IF kyaNameCond!=null*/AND (ko.kya_name LIKE '%' || /*kyaNameCond*/ || '%') OR " +
			"( ko.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' ) /*END*/ "  +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kname.kya_name ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kname.kya_name DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ZANDAKA_ASC*/ORDER BY zandaka ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ZANDAKA_DESC*/ORDER BY zandaka DESC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_PAYMENT_DATE_ASC*/ORDER BY receivable_last_update ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_LAST_PAYMENT_DATE_DESC*/ORDER BY receivable_last_update DESC/*END*/" +
			"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"

	)
	@Arguments( { "companyCd", "kashiraMoji", "kyaNameCond", "sortType017A0", "dispCntFrom", "dispCnt" })
	public List<HirePurchaseDto> selectAcountsReceivableKokyakuList(
			Integer companyCd,
			String kashiraMoji,
			String kyaNameCond,
			String sortType017A0,
			int dispCntFrom,
			int dispCnt
		);

	public String SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_LIST_MAIN_SQL =
		"SELECT " +
			"company_cd, " +
			"kaiin_no, " +
			"kya_name, " +
			"kya_furigana, " +
			"kya_kbn, " +
			"kokyaku_cd, " +
			"SUM(total) AS total, " +									//売掛金合計
			"SUM(paid_total) AS paid_total, " +							//入金額合計
			"SUM(receivable) AS receivable, " +							//売掛金総残高
			"MIN(handsel_date) AS handsel_date, " +						//初回入金日
			"MIN(sad_open_date) AS sad_open_date, " +					//初回掛発生日
			"MAX(last_receivable_date) AS last_receivable_date, " +		//最終掛発生日
			"MAX(receivable_last_update) AS receivable_last_update " +	//最終入金日
		"FROM ( " +
			"SELECT " +
				"hp.company_cd " +
				",hp.kaiin_no " +
				",ko.kya_name as kya_name " +
				",ko.kya_furigana as kya_furigana " +
				",ko.kya_kbn as kya_kbn " +
				",ko.kokyaku_cd as kokyaku_cd " +
				",SUM(total) as total " +																	//売掛金合計
				"/*IF schEndMonth == null*/" +
					",SUM(paid_total) as paid_total " +														//入金額合計
				"-- ELSE " +
					",SUM(hp.handsel + COALESCE(hpd.receivable_payment, 0)) as paid_total " +				//入金額合計
				"/*END*/" +
				"/*IF schEndMonth == null*/" +
					",SUM(total - paid_total) as receivable " +												//売掛金総残高
				"-- ELSE " +
					",SUM(hp.total - (hp.handsel + COALESCE(hpd.receivable_payment, 0))) as receivable " +	//売掛金総残高
				"/*END*/" +
				",MIN(hp.handsel_date) as handsel_date " +													//初回入金日
				",MIN(sd.sad_open_date) as sad_open_date " +												//初回掛発生日
				",MAX(hp.handsel_date) as last_receivable_date " +											//最終掛発生日
				"/*IF schEndMonth == null*/" +
					",MAX(hp.receivable_last_update) as receivable_last_update " +							//最終入金日
				"-- ELSE " +
					",MAX(hpd.receivable_last_update) as receivable_last_update " +							//最終入金日
				"/*END*/" +
			"FROM hire_purchase hp " +

			"INNER JOIN kokyaku ko " +
			"ON ko.company_cd = /*companyCd*/ " +
			"AND ko.company_cd = hp.company_cd " +
			"AND ko.kya_kaiin_no = hp.kaiin_no " +

			" /*IF isLimitedDisplayKokyaku1*/ " + // 限定検索設定による顧客の絞り込み
			" INNER JOIN" +
                 " (" +
                   " SELECT DISTINCT" +
                          " tgm.company_cd" +
                         ", tgm.office_cd" +
                     " FROM tenpo_group_mapping tgm" +
                    " INNER JOIN hansoku_user usr" +
                       " ON tgm.company_cd = usr.company_cd" +
                      " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                    " WHERE usr.company_cd = /*companyCd*/" +
                      " AND usr.ha_user_id = /*haUserId*/" +
                 " ) ldk" +
              " ON hp.company_cd = ldk.company_cd" +
             " AND hp.office_cd = ldk.office_cd" +
			" /*END*/ " +

			"LEFT OUTER JOIN sales_details sd " +
			"ON hp.company_cd = sd.company_cd " +
			"AND hp.office_cd = sd.office_cd " +
			"AND hp.term_id = sd.sad_term_id " +
			"AND hp.sales_no = sd.sales_no " +
			"AND hp.sales_details_no = sd.sales_details_no " +

			"/*IF schEndMonth != null*/ " +
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd " +
					",office_cd " +
					",term_id " +
					",sales_no " +
					",sales_details_no " +
					",SUM(receivable_cash + receivable_credit + receivable_ticket " +
					"+ receivable_remittance + receivable_transfer + receivable_change) AS receivable_payment " +
					",COUNT(1) AS paid_count " +
					",MAX(receivable_date) AS receivable_last_update " +
				"FROM hire_purchase_details " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND receivable_date < /*schEndMonth*/ " +
				"GROUP BY company_cd, office_cd, term_id, sales_no, sales_details_no " +
			") hpd " +
			"ON  hp.company_cd = hpd.company_cd " +
			"AND hp.office_cd = hpd.office_cd " +
			"AND hp.term_id = hpd.term_id " +
			"AND hp.sales_no = hpd.sales_no " +
			"AND hp.sales_details_no = hpd.sales_details_no " +
			"/*END*/ " +

			"WHERE hp.company_cd = /*companyCd*/ " +
			"AND hp.delete_flg = false  " +
			"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(ko.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
			"/*IF kyaNameCond!=null*/AND ((ko.kya_name LIKE '%' || /*kyaNameCond*/ || '%') OR ( ko.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' )) /*END*/ "  +
			"/*IF kyaKaiinNoCond != null*/AND ko.kya_public_kaiin_no LIKE /*kyaKaiinNoCond*/ || '%' /*END*/" +
			"/*IF schEndMonth != null*/AND hp.handsel_date < /*schEndMonth*/ /*END*/" +								//n月末時点を表示
			"/*IF officeCd != null*/AND hp.office_cd = /*officeCd*/ /*END*/" +								//店舗コード
			"GROUP BY hp.company_cd, hp.kaiin_no, ko.kya_name, ko.kya_furigana, ko.kya_kbn, ko.kokyaku_cd " +

			"UNION ALL " +
			"SELECT " +
				"hpi.company_cd " +
				",hpi.kaiin_no " +
				",ko.kya_name as kya_name " +
				",ko.kya_furigana as kya_furigana " +
				",ko.kya_kbn as kya_kbn " +
				",ko.kokyaku_cd as kokyaku_cd " +
				",SUM(hpi.total) as total " +																//売掛金合計
				"/*IF schEndMonth == null*/" +
					",SUM(hpi.paid_total) as paid_total " +													//入金額合計
				"-- ELSE " +
					",SUM(hpi.handsel + COALESCE(hpid.receivable_payment, 0)) as paid_total " +				//入金額合計
				"/*END*/" +
				"/*IF schEndMonth == null*/" +
					",SUM(hpi.total - hpi.paid_total) as receivable " +										//売掛金総残高
				"-- ELSE " +
					",SUM(hpi.total - (hpi.handsel + COALESCE(hpid.receivable_payment, 0))) as receivable " +	//売掛金総残高
				"/*END*/" +
				",MIN(hpi.handsel_date) as handsel_date " +													//初回入金日
				",MIN(hpi.handsel_date) as sad_open_date " +												//初回掛発生日
				",MAX(hpi.handsel_date) as last_receivable_date " +											//最終掛発生日
				"/*IF schEndMonth == null*/" +
					",MAX(hpi.receivable_last_update) as receivable_last_update " +							//最終入金日
				"-- ELSE " +
					",MAX(hpid.receivable_last_update) as receivable_last_update " +						//最終入金日
				"/*END*/" +
			"FROM hire_purchase_import hpi " +

			"INNER JOIN kokyaku ko " +
			"ON hpi.company_cd = ko.company_cd " +
			"AND hpi.kaiin_no = ko.kya_kaiin_no " +
			"AND hpi.company_cd = /*companyCd*/ " +

			" /*IF isLimitedDisplayKokyaku1*/ " + // 限定検索設定による顧客の絞り込み
			" INNER JOIN" +
                 " (" +
                   " SELECT DISTINCT" +
                          " tgm.company_cd" +
                         ", tgm.office_cd" +
                     " FROM tenpo_group_mapping tgm" +
                    " INNER JOIN hansoku_user usr" +
                       " ON tgm.company_cd = usr.company_cd" +
                      " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                    " WHERE usr.company_cd = /*companyCd*/" +
                      " AND usr.ha_user_id = /*haUserId*/" +
                 " ) ldk" +
              " ON hpi.company_cd = ldk.company_cd" +
             " AND hpi.office_cd = ldk.office_cd" +
			" /*END*/ " +

			"/*IF schEndMonth != null*/ " +
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd " +
					",office_cd " +
					",hire_purchase_import_no " +
					",SUM(receivable_cash + receivable_credit + receivable_ticket " +
					"+ receivable_remittance + receivable_transfer + receivable_change) AS receivable_payment " +
					",COUNT(1) AS paid_count " +
					",MAX(receivable_date) AS receivable_last_update " +
				"FROM hire_purchase_import_details  " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND receivable_date < /*schEndMonth*/ " +
				"GROUP BY company_cd, office_cd, hire_purchase_import_no " +
			") hpid " +
			"ON hpi.company_cd = hpid.company_cd " +
			"AND hpi.office_cd = hpid.office_cd " +
			"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"/*END*/ " +

			"WHERE hpi.company_cd = /*companyCd*/ " +
			"AND hpi.delete_flg = false  " +
			"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(ko.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
			"/*IF kyaNameCond!=null*/AND ((ko.kya_name LIKE '%' || /*kyaNameCond*/ || '%') OR ( ko.kya_furigana LIKE '%' || /*kyaNameCond*/ || '%' )) /*END*/ "  +
			"/*IF kyaKaiinNoCond != null*/AND ko.kya_public_kaiin_no LIKE /*kyaKaiinNoCond*/ || '%' /*END*/" +
			"/*IF schEndMonth != null*/AND hpi.handsel_date < /*schEndMonth*/ /*END*/" +							//n月末時点を表示
			"/*IF officeCd != null*/AND hpi.office_cd = /*officeCd*/ /*END*/" +								//店舗コード
			"GROUP BY hpi.company_cd, hpi.kaiin_no, ko.kya_name, ko.kya_furigana, ko.kya_kbn, ko.kokyaku_cd " +
		") sub " +
		"GROUP BY company_cd, kaiin_no, kya_name, kya_furigana, kya_kbn, kokyaku_cd " +
		"/*BEGIN*/ HAVING " +
		"/*IF schTotalSta != null*/SUM (total) >= /*schTotalSta*/ /*END*/" +
		"/*IF schTotalEnd != null*/AND SUM (total) <= /*schTotalEnd*/ /*END*/" +
		"/*IF schPaidTotalSta != null*/AND SUM (paid_total) >= /*schPaidTotalSta*/ /*END*/" +
		"/*IF schPaidTotalEnd != null*/AND SUM (paid_total) <= /*schPaidTotalEnd*/ /*END*/" +
		"/*IF schReceivableSta != null*/AND SUM (receivable) >= /*schReceivableSta*/ /*END*/" +
		"/*IF schReceivableEnd != null*/AND SUM (receivable) <= /*schReceivableEnd*/ /*END*/" +
		"/*IF schSadOpenDateSta != null*/AND date_trunc('day', MIN (sad_open_date)) >= /*schSadOpenDateSta*/ /*END*/" +
		"/*IF schSadOpenDateEnd != null*/AND date_trunc('day', MIN (sad_open_date)) <= /*schSadOpenDateEnd*/ /*END*/" +
		"/*IF schHandselDateSta != null*/AND date_trunc('day', MIN (handsel_date)) >= /*schHandselDateSta*/ /*END*/" +
		"/*IF schHandselDateEnd != null*/AND date_trunc('day', MIN (handsel_date)) <= /*schHandselDateEnd*/ /*END*/" +
		"/*IF schReceivableLastUpdateSta != null*/AND date_trunc('day', MAX (receivable_last_update)) >= /*schReceivableLastUpdateSta*/ /*END*/" +
		"/*IF schReceivableLastUpdateEnd != null*/AND date_trunc('day', MAX (receivable_last_update)) <= /*schReceivableLastUpdateEnd*/ /*END*/" +
		"/*IF schLastReceivableDateSta != null*/AND date_trunc('day', MAX (last_receivable_date)) >= /*schLastReceivableDateSta*/ /*END*/" +
		"/*IF schLastReceivableDateEnd != null*/AND date_trunc('day', MAX (last_receivable_date)) <= /*schLastReceivableDateEnd*/ /*END*/" +
		"/*IF !zandakaZeroFlg*/AND SUM(receivable) != 0 /*END*/" +
		"/*END*/";

	/**
	 * 未払い顧客リスト(表示用)を取得
	 * @param companyCd
	 * @param kashiraMoji
	 * @param kyaNameCond
	 * @param sortType017A0
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_LIST_MAIN_SQL +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya_furigana is null ASC,kya_furigana ASC /*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya_furigana is null DESC,kya_furigana DESC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_ZANDAKA_ASC*/ORDER BY receivable ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_ZANDAKA_DESC*/ORDER BY receivable DESC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HANDSEL_DATE_ASC*/ORDER BY handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HANDSEL_DATE_DESC*/ORDER BY handsel_date DESC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_PAYMENT_DATE_ASC*/ORDER BY max(receivable_last_update) is null ASC, max(receivable_last_update) ASC /*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_PAYMENT_DATE_DESC*/ORDER BY max(receivable_last_update) is null DESC, max(receivable_last_update) DESC /*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HIREPURCHASE_TOTAL_ASC*/ORDER BY total ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HIREPURCHASE_TOTAL_DESC*/ORDER BY total DESC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_PAID_TOTAL_ASC*/ORDER BY paid_total ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_PAID_TOTAL_DESC*/ORDER BY paid_total DESC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_FIRST_RECEIVABLE_DATE_ASC*/ORDER BY MIN (sad_open_date) ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_FIRST_RECEIVABLE_DATE_DESC*/ORDER BY MIN (sad_open_date) DESC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_RECEIVABLE_DATE_ASC*/ORDER BY MAX (last_receivable_date) ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_RECEIVABLE_DATE_DESC*/ORDER BY MAX (last_receivable_date) DESC/*END*/ " +
			"/*IF sortType017A0==null*/ ORDER BY kya_furigana is null ASC,kya_furigana ASC  /*END*/ " +
			"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/"
		)
	@Arguments( { "companyCd", "kashiraMoji", "kyaNameCond", "kyaKaiinNoCond", "sortType017A0", "dispCntFrom", "dispCnt", "zandakaZeroFlg"
		,"schTotalSta","schTotalEnd"
		,"schPaidTotalSta","schPaidTotalEnd"
		,"schReceivableSta","schReceivableEnd"
		,"schSadOpenDateSta","schSadOpenDateEnd"
		,"schHandselDateSta","schHandselDateEnd"
		,"schReceivableLastUpdateSta","schReceivableLastUpdateEnd"
		,"schLastReceivableDateSta","schLastReceivableDateEnd"
		,"schEndMonth", "haUserId", "officeCd", "isLimitedDisplayKokyaku1"
		})
	public List<HirePurchaseDto> selectAcountsReceivableKokyakuListForDisp(
			Integer companyCd,
			String kashiraMoji,
			String kyaNameCond,
			String kyaKaiinNoCond,
			String sortType017A0,
			int dispCntFrom,
			int dispCnt
			,boolean zandakaZeroFlg
			,Integer schTotalSta,Integer schTotalEnd
			,Integer schPaidTotalSta,Integer schPaidTotalEnd
			,Integer schReceivableSta,Integer schReceivableEnd
			,Date schSadOpenDateSta,Date schSadOpenDateEnd
			,Date schHandselDateSta,Date schHandselDateEnd
			,Date schReceivableLastUpdateSta,Date schReceivableLastUpdateEnd
			,Date schLastReceivableDateSta,Date schLastReceivableDateEnd
			,Timestamp schEndMonth
			,String haUserId, Integer officeCd, boolean isLimitedDisplayKokyaku1
		);

	/**
	 * 売掛商品の個数を会員番号から取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    SUM (hp_cnt) AS hp_cnt " +
		"FROM " +
		"    ( " +
			"SELECT  " +
				"COUNT(1) as hp_cnt " +
			"FROM  " +
			    "hire_purchase hp  " +
		" /*IF isLimitedDisplayKokyaku1*/ " + // 限定検索設定による顧客の絞り込み
			" INNER JOIN" +
                 " (" +
                   " SELECT DISTINCT" +
                          " tgm.company_cd" +
                         ", tgm.office_cd" +
                     " FROM tenpo_group_mapping tgm" +
                    " INNER JOIN hansoku_user usr" +
                       " ON tgm.company_cd = usr.company_cd" +
                      " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                    " WHERE usr.company_cd = /*companyCd*/" +
                      " AND usr.ha_user_id = /*haUserId*/" +
                 " ) ldk" +
              " ON hp.company_cd = ldk.company_cd" +
             " AND hp.office_cd = ldk.office_cd" +
		" /*END*/ " +
			"WHERE  " +
			    "hp.company_cd = /*companyCd*/  " +
			    "/*IF kaiinNo!=null*/AND hp.kaiin_no = /*kaiinNo*//*END*/" +
				"/*IF !zandakaZeroFlg*/AND receivable != 0 /*END*/" +
				"/*IF officeCd != null*/AND hp.office_cd = /*officeCd*/ /*END*/" +								//店舗コード
	    "    UNION ALL " +
	    "    SELECT " +
	    "        COUNT (1) as hp_cnt " +
	    "    FROM " +
	    "        hire_purchase_import hpi " +
		" /*IF isLimitedDisplayKokyaku1*/ " + // 限定検索設定による顧客の絞り込み
		" INNER JOIN" +
             " (" +
               " SELECT DISTINCT" +
                      " tgm.company_cd" +
                     ", tgm.office_cd" +
                 " FROM tenpo_group_mapping tgm" +
                " INNER JOIN hansoku_user usr" +
                   " ON tgm.company_cd = usr.company_cd" +
                  " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                " WHERE usr.company_cd = /*companyCd*/" +
                  " AND usr.ha_user_id = /*haUserId*/" +
             " ) ldk" +
          " ON hpi.company_cd = ldk.company_cd" +
         " AND hpi.office_cd = ldk.office_cd" +
	" /*END*/ " +
	    "    WHERE " +
	    "        hpi.company_cd = /*companyCd*/ " +
	    		"/*IF kaiinNo!=null*/AND hpi.kaiin_no = /*kaiinNo*//*END*/ " +
	    		"/*IF !zandakaZeroFlg*/AND receivable != 0 /*END*/" +
	    		"/*IF officeCd != null*/AND hpi.office_cd = /*officeCd*/ /*END*/" +								//店舗コード
	    "    ) sub "
	)
	@Arguments( { "companyCd", "kaiinNo", "officeCd", "zandakaZeroFlg", "haUserId", "isLimitedDisplayKokyaku1" })
	public Integer selectAcountsReceivableKokyakuCountByKaiinNo(Integer companyCd, String kaiinNo, Integer officeCd, boolean zandakaZeroFlg, String haUserId, boolean isLimitedDisplayKokyaku1);

	public String SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_GOODS_LIST_MAIN_SQL =
		"SELECT sub.* " +
			",o.of_name " +																				//購入店舗名
			",g.gds_public_goods_cd " + 																//公開商品コード
		"FROM ( " +
			"SELECT  " +
				"hp.company_cd " +
				",hp.office_cd " +
				",hp.term_id " +
				",hp.sales_no " +
				",hp.sales_details_no " +
				",null as hire_purchase_import_no " +
				",hp.kaiin_no " +
				",hp.goods_id " +																		//商品コード
				",hp.goods_name " +																		//商品名
				",hp.amount  " +																		//数量
				",hp.total " +																			//合計金額
				",hp.handsel " +																		//頭金
				",hp.handsel_cash " +
				",hp.handsel_credit " +
				",hp.handsel_ticket " +
				",hp.handsel_point " +
				",hp.handsel_date " +																	//初回入金日
				"/*IF schEndMonth == null*/" +
					",hp.paid_count " +																	//売掛入金済回数
				"-- ELSE " +
					",COALESCE(hpd.paid_count, 0) AS paid_count " +																//売掛入金済回数
				"/*END*/" +
				",hp.paid_total " +
				"/*IF schEndMonth == null*/" +
					",hp.receivable " +																	//売掛金残高
				"-- ELSE " +
					",hp.total - (hp.handsel + COALESCE(hpd.receivable_payment, 0)) as receivable " +	//売掛金残高
				"/*END*/" +
				",hp.receivable_cash " +
				",hp.receivable_credit " +
				",hp.receivable_ticket " +
				"/*IF schEndMonth == null*/" +
					",hp.receivable_last_update " +														//最終入金日
				"-- ELSE " +
					",hpd.receivable_last_update " + 				 									//最終入金日
				"/*END*/" +
				",hp.receivable_completed_date " +
				",hp.receivable_completed_flg " +
				",hp.delete_flg " +
				",coalesce(s.sal_consumption_tax_rate,0) AS consumption_tax_rate  " +
				",coalesce(sd.sad_goods_price,0) AS goods_price  " +									//金額
				",coalesce(sd.sad_sales_kbn,'0') AS sales_kbn  " +
				",coalesce(sd.sad_ticket_kbn,'0') AS ticket_kbn  " +
				",hp.total - hp.handsel as accounts_receivable " +										//売掛金
				"/*IF schEndMonth == null*/" +
					",hp.paid_total - hp.handsel as dsp_paid_total " +									//入金合計
				"-- ELSE " +
					",COALESCE(hpd.receivable_payment, 0) AS dsp_paid_total " +	 						//入金合計
				"/*END*/" +
				",sd.sales_goods_tantou_name " +														//契約担当
				",sd.sad_open_date AS sad_open_date " +													//購入日
			"FROM hire_purchase hp " +

			" /*IF isLimitedDisplayKokyaku1*/ " + // 限定検索設定による顧客の絞り込み
			" INNER JOIN" +
                 " (" +
                   " SELECT DISTINCT" +
                          " tgm.company_cd" +
                         ", tgm.office_cd" +
                     " FROM tenpo_group_mapping tgm" +
                    " INNER JOIN hansoku_user usr" +
                       " ON tgm.company_cd = usr.company_cd" +
                      " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                    " WHERE usr.company_cd = /*companyCd*/" +
                      " AND usr.ha_user_id = /*haUserId*/" +
                 " ) ldk" +
              " ON hp.company_cd = ldk.company_cd" +
             " AND hp.office_cd = ldk.office_cd" +
             " /*END*/ " +

			"LEFT JOIN sales s " +
			"ON s.company_cd = /*companyCd*/ " +
			"AND hp.company_cd = s.company_cd " +
			"AND hp.office_cd = s.office_cd " +
			"AND hp.term_id = s.sal_term_id " +
			"AND hp.sales_no = s.sales_no " +

			"LEFT JOIN sales_details sd  " +
			"ON sd.company_cd = /*companyCd*/   " +
			"AND hp.company_cd = sd.company_cd  " +
			"AND hp.office_cd = sd.office_cd  " +
			"AND hp.term_id = sd.sad_term_id  " +
			"AND hp.sales_no = sd.sales_no  " +
			"AND hp.sales_details_no = sd.sales_details_no  " +

			"/*IF schEndMonth != null*/" +
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd " +
					",office_cd " +
					",term_id " +
					",sales_no " +
					",sales_details_no " +
					",SUM(receivable_cash + receivable_credit + receivable_ticket " +
					"+ receivable_remittance + receivable_transfer + receivable_change) AS receivable_payment " +
					",COUNT(1) AS paid_count " +
					",MAX(receivable_date) AS receivable_last_update " +
				"FROM hire_purchase_details " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND receivable_date < /*schEndMonth*/ " +
				"GROUP BY company_cd, office_cd, term_id, sales_no, sales_details_no " +
			") hpd " +
			"ON  hp.company_cd = hpd.company_cd " +
			"AND hp.office_cd = hpd.office_cd " +
			"AND hp.term_id = hpd.term_id " +
			"AND hp.sales_no = hpd.sales_no " +
			"AND hp.sales_details_no = hpd.sales_details_no " +
			"/*END*/ " +

			"WHERE hp.company_cd = /*companyCd*/   " +
			"AND hp.delete_flg = false  " +
			"/*IF kaiinNo!=null*/AND hp.kaiin_no = /*kaiinNo*//*END*/ " +
			"/*IF schEndMonth != null*/AND hp.handsel_date < /*schEndMonth*//*END*/ " +
			"/*IF officeCd != null*/AND hp.office_cd = /*officeCd*//*END*/ " +

			"UNION ALL " +
			"SELECT " +
				"hpi.company_cd " +
				",hpi.office_cd " +
				",null as term_id " +
				",null as sales_no " +
				",null as sales_details_no " +
				",hpi.hire_purchase_import_no " +
				",hpi.kaiin_no " +
				",hpi.goods_id " +																			//商品コード
				",hpi.goods_name " +																		//商品名
				",hpi.amount " +																			//数量
				",hpi.total " +																				//合計金額
				",hpi.handsel " +																			//頭金
				",hpi.handsel_cash " +
				",hpi.handsel_credit " +
				",hpi.handsel_ticket " +
				",hpi.handsel_point " +
				",hpi.handsel_date " +																		//初回入金日
				"/*IF schEndMonth == null*/" +
					",hpi.paid_count " +																	//売掛入金済回数
				"-- ELSE " +
					",COALESCE(hpid.paid_count, 0) AS paid_count " +																	//売掛入金済回数
				"/*END*/" +
				",hpi.paid_total " +
				"/*IF schEndMonth == null*/" +
					",hpi.receivable " +																	//売掛金残高
				"-- ELSE " +
					",hpi.total - (hpi.handsel + COALESCE(hpid.receivable_payment, 0)) AS receivable " +	//売掛金残高
				"/*END*/" +
				",hpi.receivable_cash " +
				",hpi.receivable_credit " +
				",hpi.receivable_ticket " +
				"/*IF schEndMonth == null*/" +
					",hpi.receivable_last_update " +														//最終入金日
				"-- ELSE " +
					",hpid.receivable_last_update " +														//最終入金日
				"/*END*/" +
				",hpi.receivable_completed_date " +
				",hpi.receivable_completed_flg " +
				",hpi.delete_flg as delete_flg " +
				",0 AS consumption_tax_rate " +
				",coalesce (hpi.total, 0) AS goods_price " +
				",coalesce (hpi.sales_kbn, '0') AS sales_kbn " +
				",coalesce (hpi.ticket_kbn, '0') AS ticket_kbn " +
				",hpi.total - hpi.handsel as accounts_receivable " +										//売掛金
				"/*IF schEndMonth == null*/" +
					",hpi.paid_total - hpi.handsel as dsp_paid_total " +									//入金合計
				"-- ELSE " +
					",COALESCE(hpid.receivable_payment, 0) AS dsp_paid_total " +							//入金合計
				"/*END*/" +
				",hpi.sales_goods_tantou_name " +															//契約担当
				",hpi.handsel_date AS sad_open_date " +														//購入日
			"FROM hire_purchase_import hpi " +

			" /*IF isLimitedDisplayKokyaku1*/ " + // 限定検索設定による顧客の絞り込み
			" INNER JOIN" +
                 " (" +
                   " SELECT DISTINCT" +
                          " tgm.company_cd" +
                         ", tgm.office_cd" +
                     " FROM tenpo_group_mapping tgm" +
                    " INNER JOIN hansoku_user usr" +
                       " ON tgm.company_cd = usr.company_cd" +
                      " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
                    " WHERE usr.company_cd = /*companyCd*/" +
                      " AND usr.ha_user_id = /*haUserId*/" +
                 " ) ldk" +
              " ON hpi.company_cd = ldk.company_cd" +
             " AND hpi.office_cd = ldk.office_cd" +
             " /*END*/ " +

			"/*IF schEndMonth != null*/" +
			"LEFT JOIN ( " +
				"SELECT " +
					"company_cd" +
					",office_cd" +
					",hire_purchase_import_no " +
					",SUM(receivable_cash + receivable_credit + receivable_ticket " +
					"+ receivable_remittance + receivable_transfer + receivable_change) AS receivable_payment " +
					",COUNT(1) AS paid_count " +
					",MAX(receivable_date) AS receivable_last_update " +
				"FROM hire_purchase_import_details " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND receivable_date < /*schEndMonth*/ " +
				"GROUP BY company_cd, office_cd, hire_purchase_import_no " +
	 		") hpid " +
			"ON hpi.company_cd = hpid.company_cd " +
			"AND hpi.office_cd = hpid.office_cd " +
			"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"/*END*/ " +

			"WHERE hpi.company_cd = /*companyCd*/   " +
			"AND hpi.delete_flg = false  " +
			"/*IF kaiinNo!=null*/AND hpi.kaiin_no = /*kaiinNo*//*END*/ " +
			"/*IF schEndMonth != null*/AND hpi.handsel_date < /*schEndMonth*//*END*/ " +
			"/*IF officeCd != null*/AND hpi.office_cd = /*officeCd*//*END*/ " +
		") sub " +

		"LEFT JOIN goods g " +
		"ON g.company_cd = /*companyCd*/ " +
		"AND sub.company_cd = g.company_cd " +
		"AND sub.goods_id = g.gds_goods_id " +

		"LEFT JOIN office o " +
		"ON o.company_cd = /*companyCd*/ " +
		"AND sub.company_cd = o.company_cd " +
		"AND sub.office_cd = o.office_cd " +

		"/*IF !zandakaZeroFlg*/WHERE sub.receivable != 0 /*END*/";

	/**
	 * 売掛商品のリストを会員番号から取得 accountsReceivable
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
			SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_GOODS_LIST_MAIN_SQL +
			"ORDER BY handsel_date ASC " +
			"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/"
	)
	@Arguments( { "companyCd" , "kaiinNo", "officeCd", "dispCntFrom", "dispCnt", "zandakaZeroFlg", "haUserId", "isLimitedDisplayKokyaku1" })
	public List<HirePurchaseDto> selectAcountsReceivableKokyakuListByKaiinNo(Integer companyCd, String kaiinNo, Integer officeCd, int dispCntFrom, int dispCnt, boolean zandakaZeroFlg, String haUserId, boolean isLimitedDisplayKokyaku1);


	/**
	 * 売掛残高を会員番号から取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(
		"SELECT " +
		"    sum(total_accounts_receivable_balance) AS total_accounts_receivable_balance " +
		"FROM ( " +
			"SELECT " +
			    "sum(hp.total - hp.paid_total) as total_accounts_receivable_balance " +
			"FROM " +
			    "hire_purchase hp " +
			"WHERE " +
			    "hp.company_cd = /*companyCd*/ " +
			    "AND hp.delete_flg = false " +
			    "/*IF kaiinNo!=null*/AND hp.kaiin_no = /*kaiinNo*//*END*/ " +
			"UNION ALL " +
		    "SELECT " +
		    "    sum (hpi.total - hpi.paid_total) as total_accounts_receivable_balance " +
		    "FROM " +
		    "    hire_purchase_import hpi " +
		    "WHERE " +
			    "hpi.company_cd = /*companyCd*/ " +
			    "AND hpi.delete_flg = false " +
			    "/*IF kaiinNo!=null*/AND hpi.kaiin_no = /*kaiinNo*//*END*/ " +
			") sub "
	)
	@Arguments( { "companyCd" , "kaiinNo" })
	public Integer getTotalAccountsReceivableBalanceByKyaNo(Integer companyCd, String kaiinNo);

	/**
	 * 顧客cdを会員番号から取得
	 * @param companyCd
	 * @param kainnNo
	 * @return
	 */
	@Sql(
	"select " +
		"kokyaku_cd " +
	"FROM kokyaku " +
	"where " +
    	"company_cd = /*companyCd*/ and " +
    	"kya_kaiin_no = /*kaiinNo*/ "
	)
	@Arguments( { "companyCd" , "kaiinNo" })
	public Integer getKokyakuCdByKaiinNo(Integer companyCd, String kaiinNo);

	/**
	 * 返品テンポラリ作成
	 * @param companyCd
	 */
	@Sql(	"CREATE TEMPORARY TABLE sal_return_temp AS " +
			"SELECT " +
				"DISTINCT " +
				"ret_sal.company_cd, " +
				"ret_sal.sal_returned_office_cd, " +
				"ret_sal.sal_returned_term_id, " +
				"ret_sal.sal_returned_resheet_no " +
			"FROM " +
				"sales ret_sal " +
			"LEFT JOIN " +
				"sales_course_tickets course " +
			"ON " +
				"course.company_cd = /*companyCd*/ " +
				"AND ret_sal.company_cd = course.company_cd " +
				"AND ret_sal.office_cd = course.cancel_office_cd " +
				"AND ret_sal.sal_term_id = course.cancel_term_id " +
				"AND ret_sal.sales_no = course.cancel_sales_no " +
			"LEFT JOIN " +
				"sales_charge_tickets charge " +
			"ON " +
				"charge.company_cd = /*companyCd*/ " +
				"AND ret_sal.company_cd = charge.company_cd " +
				"AND ret_sal.office_cd = charge.cancel_office_cd " +
				"AND ret_sal.sal_term_id = charge.cancel_term_id " +
				"AND ret_sal.sales_no = charge.cancel_sales_no " +
			"WHERE " +
				"ret_sal.company_cd = /*companyCd*/ " +
				"AND COALESCE(ret_sal.sal_returned_office_cd, 0) > 0 " +
				"AND ret_sal.sal_returned_term_id IS NOT NULL " +
				"AND COALESCE(ret_sal.sal_returned_resheet_no, 0) > 0 " +
				"AND course.company_cd IS NULL " +//コースチケット解約は返品じゃない
				"AND charge.company_cd IS NULL " )//チャージチケット解約は返品じゃない
	@Arguments({"companyCd"})
	public void createSalReturnTemp(Integer companyCd);
	/**
	 * 返品テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE sal_return_temp " +
			"ADD CONSTRAINT sal_return_temp_pkey " +
			"PRIMARY KEY(company_cd, sal_returned_office_cd, sal_returned_term_id, sal_returned_resheet_no) ")
	public void createSalReturnTempPkey();
	/**
	 * 返品テンポラリ削除
	 */
	@Sql("DROP TABLE sal_return_temp ")
	public void deleteSalReturnTemp();

	/**
	 * コースチケット解約テンポラリ作成
	 * @param companyCd
	 */
	@Sql(	"CREATE TEMPORARY TABLE course_cancel_temp AS " +
			"SELECT " +
				"DISTINCT " +
				"course.company_cd, " +
				"course.office_cd, " +
				"course.term_id, " +
				"course.sales_no, " +
				"course.sales_details_no " +
			"FROM " +
				"sales_course_tickets course " +
			"WHERE " +
				"course.company_cd = /*companyCd*/ " +
				"AND COALESCE(course.cancel_sales_no, 0) > 0 ")
	@Arguments({"companyCd"})
	public void createCourseCancelTemp(Integer companyCd);
	/**
	 * コースチケット解約テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE course_cancel_temp " +
			"ADD CONSTRAINT course_cancel_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_no, sales_details_no) ")
	public void createCourseCancelTempPkey();
	/**
	 * コースチケット解約テンポラリ削除
	 */
	@Sql("DROP TABLE course_cancel_temp ")
	public void deleteCourseCancelTemp();

	/**
	 * チャージチケット解約テンポラリ作成
	 * @param companyCd
	 */
	@Sql(	"CREATE TEMPORARY TABLE charge_cancel_temp AS " +
			"SELECT " +
				"DISTINCT " +
				"charge_history.company_cd, " +
				"charge_history.office_cd, " +
				"charge_history.term_id, " +
				"charge_history.sales_no, " +
				"charge_history.sales_details_no " +
			"FROM " +
				"sales_charge_tickets charge " +
			"INNER JOIN " +
				"sales_charge_tickets_history charge_history " +
			"ON " +
				"charge_history.company_cd = /*companyCd*/ " +
				"AND charge.company_cd = charge_history.company_cd " +
				"AND charge.office_cd = charge_history.sct_office_cd " +
				"AND charge.term_id = charge_history.sct_term_id " +
				"AND charge.sales_charge_tickets_no = charge_history.sales_charge_tickets_no " +
			"WHERE " +
				"charge.company_cd = /*companyCd*/ " +
				"AND COALESCE(charge.cancel_sales_no , 0) > 0 ")
	@Arguments({"companyCd"})
	public void createChargeCancelTemp(Integer companyCd);
	/**
	 * チャージチケット解約テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE charge_cancel_temp " +
			"ADD CONSTRAINT charge_cancel_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_no, sales_details_no) ")
	public void createChargeCancelTempPkey();
	/**
	 * チャージチケット解約テンポラリ削除
	 */
	@Sql("DROP TABLE charge_cancel_temp ")
	public void deleteChargeCancelTemp();

	/**
	 * 売掛入金一覧のデータを取得（ページ単位）
	 * @param companyCd
	 * @param kashiraMoji
	 * @param kyaName
	 * @param schReceivableDateFrom
	 * @param schReceivableDateTo
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(	"SELECT " +
				"hp.company_cd, " +
				"hp.office_cd, " +
				"o.of_name, " +
				"hp.term_id, " +
				"k.kya_public_kaiin_no AS kaiin_no, " +
				"COALESCE(s.sal_kya_name, '[未登録]') AS kya_name, " +
				"k.kya_furigana, " +
				"k.kya_kbn, " +
				"hp.sales_no, " +
				"hp.sales_details_no, " +
				"hpd.hp_round_no, " +
				"gop.gds_public_goods_cd as goods_id, " +
				"gop.gds_goods_name as goods_name, " +
				"CASE WHEN NOT hp.amount = 0 " +
					"THEN hp.total / hp.amount " +
					"ELSE 0 " +
				"END as goodsPrice, " +
				"hp.amount, " +
				"hp.total, " +
				"hpd.receivable_date, " +
				"hp.handsel, " +
				"COALESCE(hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change, 0) AS receipts, " +
				"hpd.receivable - COALESCE(hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change, 0) AS receivable, " +
				"LAG( " +
					"hpd.receivable_date " +
				") OVER ( " +
					"PARTITION BY hp.company_cd,hp.office_cd,hp.term_id,hp.sales_no,hp.sales_details_no " +
					"ORDER BY hp.company_cd, hp.office_cd, hp.term_id, hp.sales_no, hp.sales_details_no, hpd.hp_round_no " +
				") AS receivableLastUpdate, " +
				"hu.ha_user_name, " +
				"sd.sales_goods_tantou_name AS sal_ha_user_name, " +
				"s.sal_sales_date, " +
				"k.kokyaku_cd, " +
				"sal_return.company_cd IS NOT NULL AS return_flag, " +
				"course_cancel.company_cd IS NOT NULL AS course_cancel_flag, " +
				"charge_cancel.company_cd IS NOT NULL AS charge_cancel_flag " +
			"FROM " +
				"hire_purchase hp " +

			" /*IF officeCd == null && isLimitedDisplayKokyaku1*/ " +
				 " INNER JOIN" +
				       " (" +
				         " SELECT DISTINCT" +
				                " tgm.company_cd" +
				               ", tgm.office_cd" +
				           " FROM tenpo_group_mapping tgm" +
				          " INNER JOIN hansoku_user usr" +
				             " ON tgm.company_cd = usr.company_cd" +
				            " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
				          " WHERE usr.company_cd = /*companyCd*/" +
				            " AND usr.ha_user_id = /*haUserId*/" +
				       " ) ldk" +
				    " ON hp.company_cd = ldk.company_cd" +
				   " AND hp.office_cd = ldk.office_cd" +
			" /*END*/ " +

			"INNER JOIN " +
				"hire_purchase_details hpd " +
			"ON " +
				"hpd.company_cd = /*companyCd*/ " +
				"AND NOT hpd.delete_flg " +
				"AND hpd.receivable_date IS NOT NULL " +
				"AND hp.company_cd = hpd.company_cd " +
				"AND hp.office_cd = hpd.office_cd " +
				"AND hp.term_id = hpd.term_id " +
				"AND hp.sales_no = hpd.sales_no " +
				"AND hp.sales_details_no = hpd.sales_details_no " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"o.company_cd = /*companyCd*/ " +
				"AND hp.company_cd = o.company_cd " +
				"AND hp.office_cd = o.office_cd " +
			"LEFT JOIN " +
				"sales s " +
			"ON " +
				"s.company_cd = /*companyCd*/ " +
				"AND hp.company_cd = s.company_cd " +
				"AND hp.office_cd = s.office_cd " +
				"AND hp.term_id = s.sal_term_id " +
				"AND hp.sales_no = s.sales_no " +
			"LEFT JOIN " +
				"sales_details sd " +
			"ON " +
				"sd.company_cd = /*companyCd*/ " +
				"AND hp.company_cd = sd.company_cd " +
				"AND hp.office_cd = sd.office_cd " +
				"AND hp.term_id = sd.sad_term_id " +
				"AND hp.sales_no = sd.sales_no " +
				"AND hp.sales_details_no = sd.sales_details_no " +
			"LEFT JOIN " +
				"kokyaku k " +
			"ON " +
				"k.company_cd = /*companyCd*/ " +
				"AND hp.company_cd = k.company_cd " +
				"AND hp.kaiin_no = k.kya_kaiin_no " +
			"LEFT JOIN " +
				"hansoku_user_of_period hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hp.company_cd = hu.company_cd " +
				"AND hpd.upd_user = hu.ha_user_id " +
				"AND hpd.upd_date >= hu.op_start_date " +
				"AND hpd.upd_date < hu.op_end_date " +
			"LEFT JOIN " +
				"goods_of_period gop " +
			"ON " +
				"gop.company_cd = /*companyCd*/ " +
				"AND hp.company_cd = gop.company_cd " +
				"AND hp.goods_id = gop.gds_goods_id " +
				"AND hpd.upd_date >= gop.op_start_date " +
				"AND hpd.upd_date < gop.op_end_date " +
			"LEFT JOIN " +
				"sal_return_temp sal_return " +
			"ON " +
				"hp.company_cd = sal_return.company_cd " +
				"AND hp.office_cd = sal_return.sal_returned_office_cd " +
				"AND hp.term_id = sal_return.sal_returned_term_id " +
				"AND hp.sales_no = sal_return.sal_returned_resheet_no " +
			"LEFT JOIN " +
				"course_cancel_temp course_cancel " +
			"ON " +
				"hp.company_cd = course_cancel.company_cd " +
				"AND hp.office_cd = course_cancel.office_cd " +
				"AND hp.term_id = course_cancel.term_id " +
				"AND hp.sales_no = course_cancel.sales_no " +
				"AND hp.sales_details_no = course_cancel.sales_details_no " +
			"LEFT JOIN " +
				"charge_cancel_temp charge_cancel " +
			"ON " +
				"hp.company_cd = charge_cancel.company_cd " +
				"AND hp.office_cd = charge_cancel.office_cd " +
				"AND hp.term_id = charge_cancel.term_id " +
				"AND hp.sales_no = charge_cancel.sales_no " +
				"AND hp.sales_details_no = charge_cancel.sales_details_no " +
			"WHERE " +
				"hp.company_cd = /*companyCd*/ " +
				"AND NOT hp.delete_flg " +
				"/*IF schReceivableDateFrom != null */AND s.sal_sales_date >= to_timestamp(/*schReceivableDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
				"/*IF schReceivableDateTo != null */AND s.sal_sales_date < to_timestamp(/*schReceivableDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
				"/*IF officeCd!=null*/AND hp.office_cd = /*officeCd*//*END*/ " +
				"/*IF kyaName!=null*/AND ((s.sal_kya_name LIKE '%' || /*kyaName*/ || '%') OR " +
				"( k.kya_furigana LIKE '%' || /*kyaName*/ || '%' )) /*END*/ "  +
				"/*IF saleTantouCd!=null*/AND s.sal_ha_user_id = /*saleTantouCd*//*END*/ " +
				"/*IF regTantouCd!=null*/AND hp.reg_user = /*regTantouCd*//*END*/ " +
				"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(k.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
				"/*IF goodsId!=null*/AND hp.goods_id = /*goodsId*//*END*/ " +
				"/*IF schPaidDateFrom != null */AND hpd.receivable_date >= to_timestamp(/*schPaidDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
				"/*IF schPaidDateTo != null */AND hpd.receivable_date < to_timestamp(/*schPaidDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
				"/*IF schReturnExclude*/AND sal_return.company_cd IS NULL /*END*/ " +
				"/*IF schCancelExclude*/AND course_cancel.company_cd IS NULL AND charge_cancel.company_cd IS NULL /*END*/ " +
			"UNION ALL " +
			"SELECT " +
				"hpi.company_cd, " +
				"hpi.office_cd, " +
				"o.of_name, " +
				"'' AS term_id, " +
				"k.kya_public_kaiin_no AS kaiin_no, " +
				"COALESCE(k.kya_name, '[未登録]') AS kya_name, " +
				"k.kya_furigana, " +
				"k.kya_kbn, " +
				"0 AS sales_no, " +
				"0 AS sales_details_no, " +
				"hpid.hp_round_no, " +
				"gop.gds_public_goods_cd AS goods_id, " +
				"gop.gds_goods_name AS goods_name, " +
				"CASE WHEN NOT hpi.amount = 0 " +
					"THEN hpi.total / hpi.amount " +
					"ELSE 0 " +
				"END AS goodsPrice, " +
				"hpi.amount, " +
				"hpi.total, " +
				"hpid.receivable_date, " +
				"hpi.handsel, " +
				"COALESCE(hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change, 0) AS receipts, " +
				"hpid.receivable - COALESCE(hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change, 0) AS receivable, " +
				"LAG( " +
					"hpid.receivable_date " +
				") OVER ( " +
					"PARTITION BY hpi.company_cd,hpi.office_cd,hpi.hire_purchase_import_no " +
					"ORDER BY hpi.company_cd,hpi.office_cd,hpi.hire_purchase_import_no, hpid.hp_round_no " +
				") AS receivableLastUpdate, " +
				"hu.ha_user_name, " +
				"hpi.sales_goods_tantou_name AS sal_ha_user_name, " +
				"hpi.handsel_date AS sal_sales_date, " +
				"k.kokyaku_cd, " +
				"false AS return_flag, " +
				"false AS course_cancel_flag, " +
				"false AS charge_cancel_flag " +
			"FROM " +
				"hire_purchase_import hpi " +

				" /*IF officeCd == null && isLimitedDisplayKokyaku1*/ " +
					 " INNER JOIN" +
					       " (" +
					         " SELECT DISTINCT" +
					                " tgm.company_cd" +
					               ", tgm.office_cd" +
					           " FROM tenpo_group_mapping tgm" +
					          " INNER JOIN hansoku_user usr" +
					             " ON tgm.company_cd = usr.company_cd" +
					            " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
					          " WHERE usr.company_cd = /*companyCd*/" +
					            " AND usr.ha_user_id = /*haUserId*/" +
					       " ) ldk" +
					    " ON hpi.company_cd = ldk.company_cd" +
					   " AND hpi.office_cd = ldk.office_cd" +
				" /*END*/ " +

			"INNER JOIN " +
				"hire_purchase_import_details hpid " +
			"ON " +
				"hpid.company_cd = /*companyCd*/ " +
				"AND NOT hpid.delete_flg " +
				"AND hpid.receivable_date IS NOT NULL " +
				"AND hpi.company_cd = hpid.company_cd " +
				"AND hpi.office_cd = hpid.office_cd " +
				"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
			"LEFT JOIN " +
				"office o " +
			"ON " +
				"o.company_cd = /*companyCd*/ " +
				"AND hpi.company_cd = o.company_cd " +
				"AND hpi.office_cd = o.office_cd " +
			"LEFT JOIN " +
				"kokyaku k " +
			"ON " +
				"k.company_cd = /*companyCd*/ " +
				"AND hpi.company_cd = k.company_cd " +
				"AND hpi.kaiin_no = k.kya_kaiin_no " +
			"LEFT JOIN " +
				"hansoku_user_of_period hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hpi.company_cd = hu.company_cd " +
				"AND hpid.upd_user = hu.ha_user_id " +
				"AND hpid.upd_date >= hu.op_start_date " +
				"AND hpid.upd_date < hu.op_end_date " +
			"LEFT JOIN " +
				"goods_of_period gop " +
			"ON " +
				"gop.company_cd = /*companyCd*/ " +
				"AND hpi.company_cd = gop.company_cd " +
				"AND hpi.goods_id = gop.gds_goods_id " +
				"AND hpid.upd_date >= gop.op_start_date " +
				"AND hpid.upd_date < gop.op_end_date " +
			"WHERE " +
				"hpi.company_cd = /*companyCd*/ " +
				"AND NOT hpi.delete_flg " +
				"/*IF schReceivableDateFrom != null */AND hpi.handsel_date >= to_timestamp(/*schReceivableDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
				"/*IF schReceivableDateTo != null */AND hpi.handsel_date < to_timestamp(/*schReceivableDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
				"/*IF officeCd!=null*/AND hpi.office_cd = /*officeCd*//*END*/ " +
				"/*IF kyaName!=null*/AND ((k.kya_name LIKE '%' || /*kyaName*/ || '%') OR " +
				"( k.kya_furigana LIKE '%' || /*kyaName*/ || '%' )) /*END*/ "  +
				"/*IF saleTantouCd!=null*/AND false /*END*/ " +
				"/*IF regTantouCd!=null*/AND hpi.reg_user = /*regTantouCd*//*END*/ " +
				"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(k.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
				"/*IF goodsId!=null*/AND hpi.goods_id = /*goodsId*//*END*/ " +
				"/*IF schPaidDateFrom != null */AND hpid.receivable_date >= to_timestamp(/*schPaidDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
				"/*IF schPaidDateTo != null */AND hpid.receivable_date < to_timestamp(/*schPaidDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
			"ORDER BY " +
				"company_cd, office_cd, term_id, sales_no, sales_details_no, hp_round_no " +
			"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*//*END*/")
	@Arguments( { "companyCd", "schReceivableDateFrom", "schReceivableDateTo", "officeCd", "kyaName", "saleTantouCd", "regTantouCd", "kashiraMoji", "goodsId", "schPaidDateFrom", "schPaidDateTo", "schReturnExclude", "schCancelExclude", "haUserId", "isLimitedDisplayKokyaku1", "dispCntFrom", "dispCnt" })
	public List<ReceivableDto> selectAccountsReceivableList(
			Integer companyCd,
			String schReceivableDateFrom,
			String schReceivableDateTo,
			Integer officeCd,
			String kyaName,
			String saleTantouCd,
			String regTantouCd,
			String kashiraMoji,
			String goodsId,
			String schPaidDateFrom,
			String schPaidDateTo,
			boolean schReturnExclude,
			boolean schCancelExclude,
			String haUserId,
			boolean isLimitedDisplayKokyaku1,
			int dispCntFrom,
			int dispCnt
			);

	/**
	 * 売掛入金一覧の全レコード数を取得
	 * @param companyCd
	 * @param kashiraMoji
	 * @param kyaNameCond
	 * @return
	 */
	@Sql(	"SELECT ( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"hire_purchase hp " +

				" /*IF officeCd == null && isLimitedDisplayKokyaku1*/ " +
					 " INNER JOIN" +
					       " (" +
					         " SELECT DISTINCT" +
					                " tgm.company_cd" +
					               ", tgm.office_cd" +
					           " FROM tenpo_group_mapping tgm" +
					          " INNER JOIN hansoku_user usr" +
					             " ON tgm.company_cd = usr.company_cd" +
					            " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
					          " WHERE usr.company_cd = /*companyCd*/" +
					            " AND usr.ha_user_id = /*haUserId*/" +
					       " ) ldk" +
					    " ON hp.company_cd = ldk.company_cd" +
					   " AND hp.office_cd = ldk.office_cd" +
				" /*END*/ " +

				"INNER JOIN " +
					"hire_purchase_details hpd " +
				"ON " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND NOT hpd.delete_flg " +
					"AND hpd.receivable_date IS NOT NULL " +
					"AND hp.company_cd = hpd.company_cd " +
					"AND hp.office_cd = hpd.office_cd " +
					"AND hp.term_id = hpd.term_id " +
					"AND hp.sales_no = hpd.sales_no " +
					"AND hp.sales_details_no = hpd.sales_details_no " +
				"LEFT JOIN " +
					"office o " +
				"ON " +
					"o.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = o.company_cd " +
					"AND hp.office_cd = o.office_cd " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"s.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = s.company_cd " +
					"AND hp.office_cd = s.office_cd " +
					"AND hp.term_id = s.sal_term_id " +
					"AND hp.sales_no = s.sales_no " +
				"LEFT JOIN " +
					"sales_details sd " +
				"ON " +
					"sd.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = sd.company_cd " +
					"AND hp.office_cd = sd.office_cd " +
					"AND hp.term_id = sd.sad_term_id " +
					"AND hp.sales_no = sd.sales_no " +
					"AND hp.sales_details_no = sd.sales_details_no " +
				"LEFT JOIN " +
					"kokyaku k " +
				"ON " +
					"k.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = k.company_cd " +
					"AND hp.kaiin_no = k.kya_kaiin_no " +
				"LEFT JOIN " +
					"hansoku_user_of_period hu " +
				"ON " +
					"hu.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = hu.company_cd " +
					"AND hpd.upd_user = hu.ha_user_id " +
					"AND hpd.upd_date >= hu.op_start_date " +
					"AND hpd.upd_date < hu.op_end_date " +
				"LEFT JOIN " +
					"goods_of_period gop " +
				"ON " +
					"gop.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = gop.company_cd " +
					"AND hp.goods_id = gop.gds_goods_id " +
					"AND hpd.upd_date >= gop.op_start_date " +
					"AND hpd.upd_date < gop.op_end_date " +
				"LEFT JOIN " +
					"sal_return_temp sal_return " +
				"ON " +
					"hp.company_cd = sal_return.company_cd " +
					"AND hp.office_cd = sal_return.sal_returned_office_cd " +
					"AND hp.term_id = sal_return.sal_returned_term_id " +
					"AND hp.sales_no = sal_return.sal_returned_resheet_no " +
				"LEFT JOIN " +
					"course_cancel_temp course_cancel " +
				"ON " +
					"hp.company_cd = course_cancel.company_cd " +
					"AND hp.office_cd = course_cancel.office_cd " +
					"AND hp.term_id = course_cancel.term_id " +
					"AND hp.sales_no = course_cancel.sales_no " +
					"AND hp.sales_details_no = course_cancel.sales_details_no " +
				"LEFT JOIN " +
					"charge_cancel_temp charge_cancel " +
				"ON " +
					"hp.company_cd = charge_cancel.company_cd " +
					"AND hp.office_cd = charge_cancel.office_cd " +
					"AND hp.term_id = charge_cancel.term_id " +
					"AND hp.sales_no = charge_cancel.sales_no " +
					"AND hp.sales_details_no = charge_cancel.sales_details_no " +
				"WHERE " +
					"hp.company_cd = /*companyCd*/ " +
					"AND NOT hp.delete_flg " +
					"/*IF schReceivableDateFrom != null */AND s.sal_sales_date >= to_timestamp(/*schReceivableDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schReceivableDateTo != null */AND s.sal_sales_date < to_timestamp(/*schReceivableDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
					"/*IF officeCd!=null*/AND hp.office_cd = /*officeCd*//*END*/ " +
					"/*IF kyaName!=null*/AND ((s.sal_kya_name LIKE '%' || /*kyaName*/ || '%') OR " +
					"( k.kya_furigana LIKE '%' || /*kyaName*/ || '%' )) /*END*/ "  +
					"/*IF saleTantouCd!=null*/AND s.sal_ha_user_id = /*saleTantouCd*//*END*/ " +
					"/*IF regTantouCd!=null*/AND hp.reg_user = /*regTantouCd*//*END*/ " +
					"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(k.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
					"/*IF goodsId!=null*/AND hp.goods_id = /*goodsId*//*END*/ " +
					"/*IF schPaidDateFrom != null */AND hpd.receivable_date >= to_timestamp(/*schPaidDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schPaidDateTo != null */AND hpd.receivable_date < to_timestamp(/*schPaidDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
					"/*IF schReturnExclude*/AND sal_return.company_cd IS NULL /*END*/ " +
					"/*IF schCancelExclude*/AND course_cancel.company_cd IS NULL AND charge_cancel.company_cd IS NULL /*END*/ " +
			") + ( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"hire_purchase_import hpi " +

				" /*IF officeCd == null && isLimitedDisplayKokyaku1*/ " +
					 " INNER JOIN" +
					       " (" +
					         " SELECT DISTINCT" +
					                " tgm.company_cd" +
					               ", tgm.office_cd" +
					           " FROM tenpo_group_mapping tgm" +
					          " INNER JOIN hansoku_user usr" +
					             " ON tgm.company_cd = usr.company_cd" +
					            " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
					          " WHERE usr.company_cd = /*companyCd*/" +
					            " AND usr.ha_user_id = /*haUserId*/" +
					       " ) ldk" +
					    " ON hpi.company_cd = ldk.company_cd" +
					   " AND hpi.office_cd = ldk.office_cd" +
				" /*END*/ " +

				"INNER JOIN " +
					"hire_purchase_import_details hpid " +
				"ON " +
					"hpid.company_cd = /*companyCd*/ " +
					"AND NOT hpid.delete_flg " +
					"AND hpid.receivable_date IS NOT NULL " +
					"AND hpi.company_cd = hpid.company_cd " +
					"AND hpi.office_cd = hpid.office_cd " +
					"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"LEFT JOIN " +
					"office o " +
				"ON " +
					"o.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = o.company_cd " +
					"AND hpi.office_cd = o.office_cd " +
				"LEFT JOIN " +
					"kokyaku k " +
				"ON " +
					"k.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = k.company_cd " +
					"AND hpi.kaiin_no = k.kya_kaiin_no " +
				"LEFT JOIN " +
					"hansoku_user_of_period hu " +
				"ON " +
					"hu.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = hu.company_cd " +
					"AND hpid.upd_user = hu.ha_user_id " +
					"AND hpid.upd_date >= hu.op_start_date " +
					"AND hpid.upd_date < hu.op_end_date " +
				"LEFT JOIN " +
					"goods_of_period gop " +
				"ON " +
					"gop.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = gop.company_cd " +
					"AND hpi.goods_id = gop.gds_goods_id " +
					"AND hpid.upd_date >= gop.op_start_date " +
					"AND hpid.upd_date < gop.op_end_date " +
				"WHERE " +
					"hpi.company_cd = /*companyCd*/ " +
					"AND NOT hpi.delete_flg " +
					"/*IF schReceivableDateFrom != null */AND hpi.handsel_date >= to_timestamp(/*schReceivableDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schReceivableDateTo != null */AND hpi.handsel_date < to_timestamp(/*schReceivableDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
					"/*IF officeCd!=null*/AND hpi.office_cd = /*officeCd*//*END*/ " +
					"/*IF kyaName!=null*/AND ((k.kya_name LIKE '%' || /*kyaName*/ || '%') OR " +
					"( k.kya_furigana LIKE '%' || /*kyaName*/ || '%' )) /*END*/ "  +
					"/*IF saleTantouCd!=null*/AND false /*END*/ " +
					"/*IF regTantouCd!=null*/AND hpi.reg_user = /*regTantouCd*//*END*/ " +
					"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(k.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
					"/*IF goodsId!=null*/AND hpi.goods_id = /*goodsId*//*END*/ " +
					"/*IF schPaidDateFrom != null */AND hpid.receivable_date >= to_timestamp(/*schPaidDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schPaidDateTo != null */AND hpid.receivable_date < to_timestamp(/*schPaidDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
			") ")
	@Arguments( { "companyCd", "schReceivableDateFrom", "schReceivableDateTo", "officeCd", "kyaName", "saleTantouCd", "regTantouCd", "kashiraMoji", "goodsId", "schPaidDateFrom", "schPaidDateTo", "schReturnExclude", "schCancelExclude", "haUserId", "isLimitedDisplayKokyaku1" })
	public Integer selectAccountsReceivableListCount(
			Integer companyCd,
			String schReceivableDateFrom,
			String schReceivableDateTo,
			Integer officeCd,
			String kyaName,
			String saleTantouCd,
			String regTantouCd,
			String kashiraMoji,
			String goodsId,
			String schPaidDateFrom,
			String schPaidDateTo,
			boolean schReturnExclude,
			boolean schCancelExclude,
			String haUserId,
			boolean isLimitedDisplayKokyaku1
	);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseDto hirePurchaseDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(HirePurchaseDto hirePurchaseDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(HirePurchaseDto hirePurchaseDto);

	/**
	 * 入金対象売掛金SQL
	 */
	public static final String SELECT_RECIEVABLE_DEPOSIT_SQL =
		" SELECT " +
		"  hp.company_cd " +
		"  ,hp.office_cd " +
		"  ,hp.term_id " +
		"  ,hp.sales_no " +
		"  ,hp.sales_details_no " +
		"  ,o.of_name " +
		"  ,k.kya_public_kaiin_no AS kaiin_no " +
		"  ,k.kokyaku_cd " +
		"  ,k.kya_name " +
		"  ,k.kya_furigana " +
		"  ,k.kya_kbn " +
		"  ,hp.goods_name " +
		"  ,g.gds_public_goods_cd " +
		"  ,COALESCE(s.sal_open_date, hp.handsel_date) AS open_date " +
		"  ,hp.handsel_date " +
		"  ,hp.total " +
		"  ,hp.handsel " +
		"  ,hp.paid_total " +
		"  ,hp.receivable_last_update " +
		"  ,hp.receivable " +
		"  ,COALESCE(hu.ha_user_name, hp.sales_goods_tantou_name) AS ha_user_name " +
		"  ,hp.goods_id " +
		" FROM ( " +
		"    SELECT " +
		"       company_cd " +
		"      ,office_cd " +
		"      ,term_id " +
		"      ,sales_no " +
		"      ,sales_details_no " +
		"      ,goods_name " +
		"      ,goods_id " +
		"      ,handsel_date " +
		"      ,total " +
		"      ,handsel " +
		"      ,paid_total " +
		"      ,receivable_last_update " +
		"      ,receivable " +
		"      ,kaiin_no " +
		"      ,null AS sales_goods_tantou_name " +
		"    FROM " +
		"      hire_purchase " +
		"    WHERE " +
		"      receivable_completed_flg = false " +
		"    UNION ALL " +
		"    SELECT " +
		"       company_cd " +
		"      ,office_cd " +
		"      ,null AS term_id " +
		"      ,0 AS sales_no " +
		"      ,hire_purchase_import_no AS sales_details_no " +
		"      ,goods_name " +
		"      ,goods_id " +
		"      ,handsel_date " +
		"      ,total " +
		"      ,handsel " +
		"      ,paid_total " +
		"      ,receivable_last_update " +
		"      ,receivable " +
		"      ,kaiin_no " +
		"      ,sales_goods_tantou_name " +
		"    FROM " +
		"      hire_purchase_import " +
		"    WHERE " +
		"      receivable_completed_flg = false " +
		" ) hp " +
		" INNER JOIN office o ON " +
		"  hp.company_cd = o.company_cd " +
		" AND hp.office_cd = o.office_cd " +
		" LEFT JOIN kokyaku k ON " +
		"  hp.company_cd = k.company_cd " +
		" AND hp.kaiin_no = k.kya_kaiin_no " +
		" LEFT OUTER JOIN sales s ON " +
		"  hp.company_cd = s.company_cd " +
		" AND hp.office_cd = s.office_cd " +
		" AND hp.term_id = s.sal_term_id " +
		" AND hp.sales_no = s.sales_no " +
		" LEFT OUTER JOIN hansoku_user hu ON " +
		"  hp.company_cd = hu.company_cd " +
		" AND s.sal_ha_user_id = hu.ha_user_id " +
		" LEFT OUTER JOIN goods g ON " +
		"  hp.company_cd = g.company_cd " +
		" AND hp.goods_id = g.gds_goods_id " +
		" /*IF params.officeCd == null && params.limitedDisplayKokyaku1*/ " +
		 " INNER JOIN" +
		       " (" +
		         " SELECT DISTINCT" +
		                " tgm.company_cd" +
		               ", tgm.office_cd" +
		           " FROM tenpo_group_mapping tgm" +
		          " INNER JOIN hansoku_user usr" +
		             " ON tgm.company_cd = usr.company_cd" +
		            " AND tgm.tenpo_group_no = usr.tenpo_group_no" +
		          " WHERE usr.company_cd = /*params.companyCd*/" +
		            " AND usr.ha_user_id = /*params.loginUserId*/" +
		       " ) ldk" +
		    " ON hp.company_cd = ldk.company_cd" +
		   " AND hp.office_cd = ldk.office_cd" +
	" /*END*/ " +
		" WHERE " +
		"  hp.company_cd = /*params.companyCd*/ " +
		"/*IF params.kyaName != null*/ AND (( k.kya_name LIKE '%' || /*params.kyaName*/ || '%' ) OR (k.kya_furigana LIKE '%' || /*params.kyaName*/ || '%') ) /*END*/" +
		"/*IF params.kaiinNo != null*/ AND k.kya_public_kaiin_no LIKE /*params.kaiinNo*/ || '%' /*END*/" +
		"/*IF params.lastPayDayStart != null*/ AND hp.receivable_last_update >= /*params.lastPayDayStart*/ /*END*/" +
		"/*IF params.lastPayDayEnd != null*/ AND hp.receivable_last_update < /*params.lastPayDayEnd*/ /*END*/" +
		"/*IF params.goodsName != null*/ AND hp.goods_name LIKE '%' || /*params.goodsName*/ || '%' /*END*/" +
		"/*IF params.officeCd != null*/ AND hp.office_cd = /*params.officeCd*/ /*END*/" +
		"/*IF params.haUserId != null*/ AND s.sal_ha_user_id = /*params.haUserId*/ /*END*/";

	/**
	 * 入金対象の売掛金の数を取得する
	 */
	@Sql("SELECT count(*) FROM ( " + SELECT_RECIEVABLE_DEPOSIT_SQL + ") cnt ")
	@Arguments( { "params" } )
	public int countRecievaleDeposit(HirePurchaseDepositSearchDto params);

	/**
	 * 入金対象の売掛金リストを取得する
	 * @param params
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(SELECT_RECIEVABLE_DEPOSIT_SQL +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY kya_furigana is null ASC,kya_furigana ASC/*END*/" +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY kya_furigana is null DESC,kya_furigana DESC/*END*/" +
			"/*IF dispCnt!=0*/ OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/" )
	@Arguments( { "params", "sortType", "dispCntFrom", "dispCnt" } )
	public List<HirePurchaseDto> selectListRecievaleDeposit(HirePurchaseDepositSearchDto params, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 全売掛商品リストを取得する
	 * @param companyCd						会社コード
	 * @param kashiramoji					頭文字
	 * @param kyaNameCond					顧客名
	 * @param kyaKaiinNoCond				会員番号
	 * @param zandakaZeroFlg				売掛金残高なし
	 * @param schTotalSta					売掛金合計 開始
	 * @param schTotalEnd					売掛金合計 終了
	 * @param schPaidTotalSta				入金額合計 開始
	 * @param schPaidTotalEnd				入金額合計 終了
	 * @param schReceivableSta				売掛金総残高 開始
	 * @param schReceivableEnd				売掛金総残高 終了
	 * @param schSadOpenDateSta				初回掛発生日 開始
	 * @param schSadOpenDateEnd				初回掛発生日 終了
	 * @param schHandselDateSta				初回入金日 開始
	 * @param schHandselDateEnd				初回入金日 終了
	 * @param schReceivableLastUpdateSta	最終入金日 開始
	 * @param schReceivableLastUpdateEnd	最終入金日 終了
	 * @param schLastReceivableDateSta		最終掛発生日 開始
	 * @param schLastReceivableDateEnd		最終掛発生日 終了
	 * @param schEndMonth					n月時点
	 * @return 全売掛商品リスト
	 */
	@Sql(
			"SELECT  " +
				"a.kokyaku_cd, " +												//顧客コード
				"a.kaiin_no, " +												//システム会員番号
				"a.kya_name, " +												//顧客名
				"a.total AS kokyakuTotal,  " +									//売掛金合計
				"a.paid_total AS kokyakuPaidTotal,  " +							//入金額合計
				"a.receivable AS kokyakuReceivable, " +							//売掛金総残高
				"a.handsel_date AS kokyakuHandselDate, " +						//初回掛発生日
				"a.sad_open_date AS kokyakuSadOpenDate, " +						//初回入金日
				"a.last_receivable_date AS kokyakuLastReceivableDate, " +		//最終入金日
				"a.receivable_last_update AS kokyakuReceivableLastUpdate, " +	//最終掛発生日
				"b.of_name, " +													//購入店舗名
				"b.goods_id, " +												//商品コード
				"b.goods_name, " +												//商品名
				"b.gds_public_goods_cd, " +										//公開商品コード
				"b.goods_price, " +												//金額
				"b.amount, " +													//数量
				"b.total, " +													//合計金額
				"b.sad_open_date, " +											//購入日
				"b.handsel, " +													//頭金
				"b.accounts_receivable, " +										//売掛金
				"b.handsel_date, " +											//初回入金日
				"b.paid_count, " +												//売掛入金済回数
				"b.dsp_paid_total, " +											//入金合計
				"b.receivable_last_update, " +									//最終入金日
				"b.receivable, " +												//売掛金残高
				"b.sales_goods_tantou_name " +									//契約担当
			"FROM ( " +
				SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_LIST_MAIN_SQL +
			") a " +
			"LEFT JOIN ( " +
				SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_GOODS_LIST_MAIN_SQL +
			") b " +
			"ON a.company_cd = b.company_cd " +
			"AND a.kaiin_no = b.kaiin_no " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY a.kya_furigana is null ASC, a.kya_furigana ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY a.kya_furigana is null DESC, a.kya_furigana DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_ZANDAKA_ASC*/ORDER BY a.kokyakuReceivable ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_ZANDAKA_DESC*/ORDER BY a.kokyakuReceivable DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HANDSEL_DATE_ASC*/ORDER BY a.kokyakuHandselDate ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HANDSEL_DATE_DESC*/ORDER BY a.kokyakuHandselDate DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_PAYMENT_DATE_ASC*/ORDER BY a.kokyakuLastReceivableDate is null ASC, a.kokyakuLastReceivableDate ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_PAYMENT_DATE_DESC*/ORDER BY a.kokyakuLastReceivableDate is null DESC, a.kokyakuLastReceivableDate DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HIREPURCHASE_TOTAL_ASC*/ORDER BY a.kokyakuTotal ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_HIREPURCHASE_TOTAL_DESC*/ORDER BY a.kokyakuTotal DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_PAID_TOTAL_ASC*/ORDER BY a.kokyakuPaidTotal ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_PAID_TOTAL_DESC*/ORDER BY a.kokyakuPaidTotal DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_FIRST_RECEIVABLE_DATE_ASC*/ORDER BY a.kokyakuSadOpenDate ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_FIRST_RECEIVABLE_DATE_DESC*/ORDER BY a.kokyakuSadOpenDate DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_RECEIVABLE_DATE_ASC*/ORDER BY a.kokyakuReceivableLastUpdate ASC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==@jp.co.groony.hm.HmConst@SORT_LAST_RECEIVABLE_DATE_DESC*/ORDER BY a.kokyakuReceivableLastUpdate DESC, b.handsel_date ASC/*END*/ " +
			"/*IF sortType017A0==null*/ ORDER BY a.kya_furigana is null ASC, a.kya_furigana ASC, b.handsel_date ASC, b.handsel_date ASC/*END*/ "
	)
	@Arguments( { "companyCd", "kashiraMoji", "kyaNameCond", "kyaKaiinNoCond", "sortType017A0", "zandakaZeroFlg"
		,"schTotalSta", "schTotalEnd", "schPaidTotalSta", "schPaidTotalEnd"
		,"schReceivableSta","schReceivableEnd"
		,"schSadOpenDateSta","schSadOpenDateEnd"
		,"schHandselDateSta","schHandselDateEnd"
		,"schReceivableLastUpdateSta","schReceivableLastUpdateEnd"
		,"schLastReceivableDateSta","schLastReceivableDateEnd"
		,"schEndMonth", "haUserId", "isLimitedDisplayKokyaku1"
		})
	public List<HirePurchaseDto> selectAcountsReceivableKokyakuGoodsList(
		Integer companyCd, String kashiraMoji, String kyaNameCond, String kyaKaiinNoCond, String sortType017A0, boolean zandakaZeroFlg
		,Integer schTotalSta,Integer schTotalEnd
		,Integer schPaidTotalSta,Integer schPaidTotalEnd
		,Integer schReceivableSta,Integer schReceivableEnd
		,Date schSadOpenDateSta,Date schSadOpenDateEnd
		,Date schHandselDateSta,Date schHandselDateEnd
		,Date schReceivableLastUpdateSta,Date schReceivableLastUpdateEnd
		,Date schLastReceivableDateSta,Date schLastReceivableDateEnd
		,Timestamp schEndMonth
		,String haUserId, boolean isLimitedDisplayKokyaku1
		);

	/**
	 * 全売掛商品件数を取得する
	 *
	 * @param companyCd						会社コード
	 * @param kashiramoji					頭文字
	 * @param kyaNameCond					顧客名
	 * @param kyaKaiinNoCond				会員番号
	 * @param zandakaZeroFlg				売掛金残高なし
	 * @param schTotalSta					売掛金合計 開始
	 * @param schTotalEnd					売掛金合計 終了
	 * @param schPaidTotalSta				入金額合計 開始
	 * @param schPaidTotalEnd				入金額合計 終了
	 * @param schReceivableSta				売掛金総残高 開始
	 * @param schReceivableEnd				売掛金総残高 終了
	 * @param schSadOpenDateSta				初回掛発生日 開始
	 * @param schSadOpenDateEnd				初回掛発生日 終了
	 * @param schHandselDateSta				初回入金日 開始
	 * @param schHandselDateEnd				初回入金日 終了
	 * @param schReceivableLastUpdateSta	最終入金日 開始
	 * @param schReceivableLastUpdateEnd	最終入金日 終了
	 * @param schLastReceivableDateSta		最終掛発生日 開始
	 * @param schLastReceivableDateEnd		最終掛発生日 終了
	 * @param schEndMonth					n月時点
	 * @return 件数
	 */
	@Sql(
			"SELECT  " +
				"COUNT(1) " +
			"FROM ( " +
				SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_LIST_MAIN_SQL +
			") a " +
			"LEFT JOIN ( " +
				SELECT_ACOUNTS_RECEIVABLE_KOKYAKU_GOODS_LIST_MAIN_SQL +
			") b " +
			"ON a.company_cd = b.company_cd " +
			"AND a.kaiin_no = b.kaiin_no "
	)
	@Arguments( { "companyCd", "kashiraMoji", "kyaNameCond", "kyaKaiinNoCond", "zandakaZeroFlg"
		,"schTotalSta","schTotalEnd"
		,"schPaidTotalSta","schPaidTotalEnd"
		,"schReceivableSta","schReceivableEnd"
		,"schSadOpenDateSta","schSadOpenDateEnd"
		,"schHandselDateSta","schHandselDateEnd"
		,"schReceivableLastUpdateSta","schReceivableLastUpdateEnd"
		,"schLastReceivableDateSta","schLastReceivableDateEnd"
		,"schEndMonth", "haUserId", "isLimitedDisplayKokyaku1"
		})
	public int selectAcountsReceivableKokyakuGoodsCnt(
		Integer companyCd
		,String kashiraMoji
		,String kyaNameCond
		,String kyaKaiinNoCond
		,boolean zandakaZeroFlg
		,Integer schTotalSta
		,Integer schTotalEnd
		,Integer schPaidTotalSta
		,Integer schPaidTotalEnd
		,Integer schReceivableSta
		,Integer schReceivableEnd
		,Date schSadOpenDateSta
		,Date schSadOpenDateEnd
		,Date schHandselDateSta
		,Date schHandselDateEnd
		,Date schReceivableLastUpdateSta
		,Date schReceivableLastUpdateEnd
		,Date schLastReceivableDateSta
		,Date schLastReceivableDateEnd
		,Timestamp schEndMonth
		,String haUserId, boolean isLimitedDisplayKokyaku1
		);

	/**
	 * 売掛金入金合計を取得
	 * @param companyCd
	 * @param schReceivableDateFrom
	 * @param schReceivableDateTo
	 * @param officeCd
	 * @param kyaName
	 * @param saleTantouCd
	 * @param regTantouCd
	 * @param kashiraMoji
	 * @param goodsId
	 * @param schPaidDateFrom
	 * @param schPaidDateTo
	 * @return
	 */
	@Sql(	"SELECT ( " +
				"SELECT " +
					"COALESCE(SUM(COALESCE(hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change, 0)),0) " +
				"FROM " +
					"hire_purchase hp " +
				"INNER JOIN " +
					"hire_purchase_details hpd " +
				"ON " +
					"hpd.company_cd = /*companyCd*/ " +
					"AND NOT hpd.delete_flg " +
					"AND hpd.receivable_date IS NOT NULL " +
					"AND hp.company_cd = hpd.company_cd " +
					"AND hp.office_cd = hpd.office_cd " +
					"AND hp.term_id = hpd.term_id " +
					"AND hp.sales_no = hpd.sales_no " +
					"AND hp.sales_details_no = hpd.sales_details_no " +
				"LEFT JOIN " +
					"office o " +
				"ON " +
					"o.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = o.company_cd " +
					"AND hp.office_cd = o.office_cd " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"s.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = s.company_cd " +
					"AND hp.office_cd = s.office_cd " +
					"AND hp.term_id = s.sal_term_id " +
					"AND hp.sales_no = s.sales_no " +
				"LEFT JOIN " +
					"sales_details sd " +
				"ON " +
					"sd.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = sd.company_cd " +
					"AND hp.office_cd = sd.office_cd " +
					"AND hp.term_id = sd.sad_term_id " +
					"AND hp.sales_no = sd.sales_no " +
					"AND hp.sales_details_no = sd.sales_details_no " +
				"LEFT JOIN " +
					"kokyaku k " +
				"ON " +
					"k.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = k.company_cd " +
					"AND hp.kaiin_no = k.kya_kaiin_no " +
				"LEFT JOIN " +
					"hansoku_user_of_period hu " +
				"ON " +
					"hu.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = hu.company_cd " +
					"AND hpd.upd_user = hu.ha_user_id " +
					"AND hpd.upd_date >= hu.op_start_date " +
					"AND hpd.upd_date < hu.op_end_date " +
				"LEFT JOIN " +
					"goods_of_period gop " +
				"ON " +
					"gop.company_cd = /*companyCd*/ " +
					"AND hp.company_cd = gop.company_cd " +
					"AND hp.goods_id = gop.gds_goods_id " +
					"AND hpd.upd_date >= gop.op_start_date " +
					"AND hpd.upd_date < gop.op_end_date " +
				"LEFT JOIN " +
					"sal_return_temp sal_return " +
				"ON " +
					"hp.company_cd = sal_return.company_cd " +
					"AND hp.office_cd = sal_return.sal_returned_office_cd " +
					"AND hp.term_id = sal_return.sal_returned_term_id " +
					"AND hp.sales_no = sal_return.sal_returned_resheet_no " +
				"LEFT JOIN " +
					"course_cancel_temp course_cancel " +
				"ON " +
					"hp.company_cd = course_cancel.company_cd " +
					"AND hp.office_cd = course_cancel.office_cd " +
					"AND hp.term_id = course_cancel.term_id " +
					"AND hp.sales_no = course_cancel.sales_no " +
					"AND hp.sales_details_no = course_cancel.sales_details_no " +
				"LEFT JOIN  " +
					"charge_cancel_temp charge_cancel " +
				"ON " +
					"hp.company_cd = charge_cancel.company_cd " +
					"AND hp.office_cd = charge_cancel.office_cd " +
					"AND hp.term_id = charge_cancel.term_id " +
					"AND hp.sales_no = charge_cancel.sales_no " +
					"AND hp.sales_details_no = charge_cancel.sales_details_no " +
				"WHERE " +
					"hp.company_cd = /*companyCd*/ " +
					"AND NOT hp.delete_flg " +
					"/*IF schReceivableDateFrom != null */AND s.sal_sales_date >= to_timestamp(/*schReceivableDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schReceivableDateTo != null */AND s.sal_sales_date < to_timestamp(/*schReceivableDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
					"/*IF officeCd!=null*/AND hp.office_cd = /*officeCd*//*END*/ " +
					"/*IF kyaName!=null*/AND ((s.sal_kya_name LIKE '%' || /*kyaName*/ || '%') OR " +
					"( k.kya_furigana LIKE '%' || /*kyaName*/ || '%' )) /*END*/ "  +
					"/*IF saleTantouCd!=null*/AND s.sal_ha_user_id = /*saleTantouCd*//*END*/ " +
					"/*IF regTantouCd!=null*/AND hp.reg_user = /*regTantouCd*//*END*/ " +
					"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(k.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
					"/*IF goodsId!=null*/AND hp.goods_id = /*goodsId*//*END*/ " +
					"/*IF schPaidDateFrom != null */AND hpd.receivable_date >= to_timestamp(/*schPaidDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schPaidDateTo != null */AND hpd.receivable_date < to_timestamp(/*schPaidDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
					"AND sal_return.company_cd IS NULL " +
					"AND course_cancel.company_cd IS NULL " +
					"AND charge_cancel.company_cd IS NULL " +
			") + ( " +
				"SELECT " +
					"COALESCE(SUM(COALESCE(hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change, 0)),0) " +
				"FROM " +
					"hire_purchase_import hpi " +
				"INNER JOIN " +
					"hire_purchase_import_details hpid " +
				"ON " +
					"hpid.company_cd = /*companyCd*/ " +
					"AND NOT hpid.delete_flg " +
					"AND hpid.receivable_date IS NOT NULL " +
					"AND hpi.company_cd = hpid.company_cd " +
					"AND hpi.office_cd = hpid.office_cd " +
					"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
				"LEFT JOIN " +
					"office o " +
				"ON " +
					"o.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = o.company_cd " +
					"AND hpi.office_cd = o.office_cd " +
				"LEFT JOIN " +
					"kokyaku k " +
				"ON " +
					"k.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = k.company_cd " +
					"AND hpi.kaiin_no = k.kya_kaiin_no " +
				"LEFT JOIN " +
					"hansoku_user_of_period hu " +
				"ON " +
					"hu.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = hu.company_cd " +
					"AND hpid.upd_user = hu.ha_user_id " +
					"AND hpid.upd_date >= hu.op_start_date " +
					"AND hpid.upd_date < hu.op_end_date " +
				"LEFT JOIN " +
					"goods_of_period gop " +
				"ON " +
					"gop.company_cd = /*companyCd*/ " +
					"AND hpi.company_cd = gop.company_cd " +
					"AND hpi.goods_id = gop.gds_goods_id " +
					"AND hpid.upd_date >= gop.op_start_date " +
					"AND hpid.upd_date < gop.op_end_date " +
				"WHERE " +
					"hpi.company_cd = /*companyCd*/ " +
					"AND NOT hpi.delete_flg " +
					"/*IF schReceivableDateFrom != null */AND hpi.handsel_date >= to_timestamp(/*schReceivableDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schReceivableDateTo != null */AND hpi.handsel_date < to_timestamp(/*schReceivableDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
					"/*IF officeCd!=null*/AND hpi.office_cd = /*officeCd*//*END*/ " +
					"/*IF kyaName!=null*/AND ((k.kya_name LIKE '%' || /*kyaName*/ || '%') OR " +
					"( k.kya_furigana LIKE '%' || /*kyaName*/ || '%' )) /*END*/ "  +
					"/*IF saleTantouCd!=null*/AND false /*END*/ " +
					"/*IF regTantouCd!=null*/AND hpi.reg_user = /*regTantouCd*//*END*/ " +
					"/*IF kashiraMoji!=null*/AND (SUBSTR(ltrim(replace(k.kya_furigana,'　','')),1,1) ~ /*kashiraMoji*/'[カキクケコ]')/*END*/ " +
					"/*IF goodsId!=null*/AND hpi.goods_id = /*goodsId*//*END*/ " +
					"/*IF schPaidDateFrom != null */AND hpid.receivable_date >= to_timestamp(/*schPaidDateFrom*/, 'YYYY/MM/DD')/*END*/ " +
					"/*IF schPaidDateTo != null */AND hpid.receivable_date < to_timestamp(/*schPaidDateTo*/, 'YYYY/MM/DD') + '+1 days'/*END*/ " +
			") ")
	@Arguments( { "companyCd", "schReceivableDateFrom", "schReceivableDateTo", "officeCd", "kyaName", "saleTantouCd", "regTantouCd", "kashiraMoji", "goodsId", "schPaidDateFrom", "schPaidDateTo" })
	public long selectReceiptsTotal(
			Integer companyCd,
			String schReceivableDateFrom,
			String schReceivableDateTo,
			Integer officeCd,
			String kyaName,
			String saleTantouCd,
			String regTantouCd,
			String kashiraMoji,
			String goodsId,
			String schPaidDateFrom,
			String schPaidDateTo
			);

	/**
	 * 最小頭金支払日を取得する
	 *
	 * @param companyCd 会社ｺｰﾄﾞ
	 * @return 最小頭金支払日
	 */
	@Sql(
			"SELECT MIN(handsel_date) AS handsel_date " +
			"FROM ( " +
				"SELECT handsel_date " +
				"FROM hire_purchase " +
				"WHERE company_cd = /*companyCd*/ " +
				"UNION ALL " +
				"SELECT handsel_date " +
				"FROM hire_purchase_import " +
				"WHERE company_cd = /*companyCd*/ " +
			") hp "
	)
	@Arguments( { "companyCd" })
	public Timestamp selectMinHandselDate(Integer companyCd);

	/**
	 * 会員番号から売掛金支払完了していないデータが存在するか？
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"hire_purchase " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND NOT delete_flg " +
						"AND NOT receivable_completed_flg " +
						"AND kaiin_no = /*kaiinNo*/ " +
				") " +
				"OR EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"hire_purchase_import " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND NOT delete_flg " +
						"AND NOT receivable_completed_flg " +
						"AND kaiin_no = /*kaiinNo*/ " +
				") ")
	@Arguments({"companyCd", "kaiinNo"})
	public boolean isIncompleteExistsByKaiinNo(Integer companyCd, String kaiinNo);

	/**
	 * 対象の売掛が同期が必要か判定
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @param hpSyncKeyDate
	 * @param hpdSyncKeyDate
	 * @return true：同期が必要あり、false:同期必要なし
	 */
	@Sql(
		"SELECT EXISTS ( \r\n" +
		"	SELECT 1 \r\n" +
		"	FROM hire_purchase \r\n" +
		"	WHERE company_cd = /*companyCd*/ \r\n" +
		"	AND office_cd = /*officeCd*/ \r\n" +
		"	AND term_id = /*termId*/ \r\n" +
		"	AND sales_no = /*salesNo*/ \r\n" +
		"	AND sales_details_no = /*salesDetailsNo*/ \r\n" +
		"	AND sync_key_date > /*hpSyncKeyDate*/ \r\n" +
		") \r\n" +
		"OR EXISTS ( \r\n" +
		"	SELECT 1 \r\n" +
		"	FROM hire_purchase_details \r\n" +
		"	WHERE company_cd = /*companyCd*/ \r\n" +
		"	AND office_cd = /*officeCd*/ \r\n" +
		"	AND term_id = /*termId*/ \r\n" +
		"	AND sales_no = /*salesNo*/ \r\n" +
		"	AND sales_details_no = /*salesDetailsNo*/ \r\n" +
		"	AND sync_key_date > /*hpdSyncKeyDate*/ \r\n" +
		") "
		)
	@Arguments({"companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo", "hpSyncKeyDate", "hpdSyncKeyDate"})
	public boolean isExistsBySyncKeyDate(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo,
			Timestamp hpSyncKeyDate, Timestamp hpdSyncKeyDate);

	/**
	 * 解約チケットの検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql(
		"SELECT " +
			"EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_course_tickets " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id = /*termId*/ " +
					"AND sales_no = /*salesNo*/ " +
					"AND sales_details_no = /*salesDetailsNo*/ " +
					"AND cancel_sales_no is not null " +
			") " +
			"OR EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"sales_charge_tickets_history scth " +
				"LEFT JOIN " +
					"sales_charge_tickets sct " +
				"ON " +
					"scth.company_cd = sct.company_cd " +
					"AND scth.office_cd = sct.office_cd " +
					"AND scth.term_id = sct.term_id " +
					"AND scth.sales_charge_tickets_no = sct.sales_charge_tickets_no " +
					" " +
				"WHERE " +
					"scth.company_cd = /*companyCd*/ " +
					"AND scth.office_cd = /*officeCd*/ " +
					"AND scth.term_id = /*termId*/ " +
					"AND scth.sales_no = /*salesNo*/ " +
					"AND scth.sales_details_no = /*salesDetailsNo*/ " +
					"AND sct.cancel_sales_no is not null " +
				")"
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo" })
	public boolean isExistsCancelTicket(Integer companyCd, Integer officeCd,
			String termId, Integer salesNo, Integer salesDetailsNo);
	
	/**
	 * 月額利用券解約時のハイヤー購入の累計。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1) " +
				"FROM " +
					"hire_purchase " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int countHirePurchaseSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);
	
	/**
	 * 月額利用券を解約した場合の割賦購入の削除。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "DELETE  " +
				"FROM " +
					"hire_purchase " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int deleteHirePurchaseSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);
}
