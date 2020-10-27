package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesRinxOfficeSummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=SalesRinxOfficeSummaryDto.class)
public interface SalesRinxOfficeSummaryDao {

	/**
	 * 全件検索
	 * @return
	 */
	public SalesRinxOfficeSummaryDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd" })
	public SalesRinxOfficeSummaryDto selectById(Integer companyCd, Integer officeCd);

	/**
	 * 店舗売上ランキング取得(当月)
	 * @param companyCd
	 * @param limit
	 * @param offset
	 * @return
	 */
	@Sql(
		"SELECT "+
		    "RANK() OVER(ORDER BY srs.current_month_sales DESC) AS rank, "+
		    "srs.office_cd AS office_cd, "+
		    "office.of_name AS of_name, "+
		    "srs.current_month_sales AS current_month_sales, "+
		    "srs.last_month_sales AS last_month_sales, "+
		    "srs.max_sales AS max_sales , "+
		    "srs.max_new_unit_price AS max_new_unit_price, "+
		    "srs.max_additional_amount AS max_additional_amount, "+
		    "srs.max_introduction_number AS max_introduction_number "+
		"FROM "+
 		    "sales_rinx_office_summary srs "+
		    "INNER JOIN "+
		        "office "+
		    "ON  srs.company_cd = office.company_cd "+
		    "AND srs.office_cd = office.office_cd "+
		"WHERE srs.company_cd = /*companyCd*/ "+
		"ORDER BY rank ASC "+
		"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
		"/*IF offset != null*/OFFSET /*offset*//*END*/ "
			)
	@Arguments( {"companyCd","limit","offset"})
	public List<SalesRinxOfficeSummaryDto> selectTenpoRankCurrentMonth(Integer companyCd, Integer limit, Integer offset);

	/**
	 * 店舗売上ランキング取得(前月)
	 * @param companyCd
	 * @param limit
	 * @param offset
	 * @return
	 */
	@Sql(
		"SELECT "+
		    "RANK() OVER(ORDER BY srs.last_month_sales DESC) AS rank, "+
		    "srs.office_cd AS office_cd, "+
		    "office.of_name AS of_name, "+
		    "srs.current_month_sales AS current_month_sales, "+
		    "srs.last_month_sales AS last_month_sales, "+
		    "srs.max_sales AS max_sales , "+
		    "srs.max_new_unit_price AS max_new_unit_price, "+
		    "srs.max_additional_amount AS max_additional_amount, "+
		    "srs.max_introduction_number AS max_introduction_number "+
		"FROM "+
 		    "sales_rinx_office_summary srs "+
		    "INNER JOIN "+
		        "office "+
		    "ON  srs.company_cd = office.company_cd "+
		    "AND srs.office_cd = office.office_cd "+
		"WHERE srs.company_cd = /*companyCd*/ "+
		"ORDER BY rank ASC "+
		"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
		"/*IF offset != null*/OFFSET /*offset*//*END*/ "
			)
	@Arguments( {"companyCd","limit","offset"})
	public List<SalesRinxOfficeSummaryDto> selectTenpoRankLastMonth(Integer companyCd, Integer limit, Integer offset);

	/**
	 * 店舗詳細取得
	 * @param companyCd
	 * @param officeCd
	 * @param limit
	 * @param offset
	 * @return
	 */
	@Sql(
		"SELECT "+
		    "* "+
		"FROM "+
 		    "sales_rinx_office_summary srs "+
		"WHERE srs.company_cd = /*companyCd*/ AND srs.office_cd = /*officeCd*/ "+
		"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
		"/*IF offset != null*/OFFSET /*offset*//*END*/ "
			)
	@Arguments( {"companyCd","officeCd","limit","offset"})
	public SalesRinxOfficeSummaryDto selectTenpoDetail(Integer companyCd, Integer officeCd , Integer limit, Integer offset);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SalesRinxOfficeSummaryDto salesRinxOfficeSummaryDto);

	/**
	 * Ｃパラメータにて集計対象に設定された会社の全店舗を取得する
	 * @return
	 */
	@Sql(
		    " SELECT c.company_cd"
		  +       ", o.office_cd"
		  +   " FROM c_param_mast c"
		  +  " INNER JOIN office o"
		  +  " USING (company_cd)"
		  +  " WHERE c.param_cd = '" + HmConst.CUSTOMIZE_RINX + "'"
		  +    " AND c.param_value = '" + HmConst.PARAM_ON + "'"
		  +  " ORDER BY"
		  +        " c.company_cd"
		  +       ", o.office_cd"
		)
	public List<SalesRinxOfficeSummaryDto> getSummaryTargetList();

	/**
	 * 当月売上を集計する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了（＝バッチ実行日）
	 * @return 当月売上
	 */
	@Sql(
			" SELECT COALESCE(SUM(a.sal_sale_proceeds), 0) AS current_month_sales"
		  +   " FROM sales a"
		  +  " WHERE a.company_cd = /*companyCd*/"
		  +    " AND a.office_cd = /*officeCd*/"
		  +    " AND a.sal_open_date BETWEEN to_date(/*startDate*/, 'YYYYMMDD') AND to_date(/*endDate*/, 'YYYYMMDD')"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public Integer getCurrentMonthSales(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 最高客単価を取得する
	 * 引数 isSecondSales が true  の場合は、初回来店後の初回売上（但し初回来店月内）の最高客単価を取得する
	 * 引数 isSecondSales が false の場合は、初回来店後の初回売上（但し初回来店月内）以外の最高客単価を取得する
	 * 客単価を算出する際は返品を除外する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了（＝バッチ実行日）
	 * @param isSecondSales true の場合は、初回来店後の初回売上（但し初回来店月内）の最高客単価を取得する。 false の場合は、初回来店後の初回売上（但し初回来店月内）以外の最高客単価を取得する。
	 * @return 初回来店後の初回売上（但し初回来店月内）以外の最高客単価
	 */
	@Sql(
			" SELECT COALESCE(MAX(CAST(v.sal_sale_proceeds AS DEC) / v.sal_head_count), 0.0) AS current_new_unit_price"
		  +   " FROM ("
		  +         " SELECT s.sal_sale_proceeds"
		  +               ", s.sal_head_count"
		  +           " FROM (" // １円以上の売上が発生しているレコードを抽出するサブクエリ
		  +                  " SELECT a.company_cd"
		  +                        ", a.office_cd"
		  +                        ", a.sal_kaiin_no"
		  +                        ", a.sal_office_visit_cnt"
		  +                        ", a.sal_sale_proceeds"
		  +                        ", CASE WHEN a.sal_head_count = 0 THEN  1"                    // ０除算防止のため１に変換
		  +                              " WHEN a.sal_head_count < 0 THEN -1 * a.sal_head_count" // 負数の人数を正数に変換
		  +                              " ELSE a.sal_head_count"
		  +                         " END AS sal_head_count"
		  +                        ", a.sal_open_date"
		  +                        ", RANK() OVER (PARTITION BY a.sal_kaiin_no ORDER BY a.sal_office_visit_cnt) AS sales_times" // １円以上の売上が発生した店舗利用回数
		  +                    " FROM sales a"
		  +                   " WHERE a.company_cd = /*companyCd*/"
		  +                     " AND a.office_cd = /*officeCd*/"
		  +                     " AND a.sal_sale_proceeds > 0" // １円以上の売上が発生
		  +                     " AND a.sal_returned_open_date IS NULL" // 返品の売上を除外
		  +                     " AND NOT EXISTS" // 返品元の売上を除外
		  +                             " ( SELECT 1"
		  +                                 " FROM sales b"
		  +                                " WHERE b.company_cd = a.company_cd"
		  +                                  " AND b.sal_returned_office_cd = a.office_cd"
		  +                                  " AND b.sal_returned_term_id = a.sal_term_id"
		  +                                  " AND b.sal_returned_resheet_no = a.sales_no"
		  +                              ")"
		  +                 ") s"
		  +          " WHERE s.sal_open_date = to_date(/*endDate*/, 'YYYYMMDD')"
		  +        "/*IF isSecondSales == true*/"
		  +            " AND EXISTS"
		  +        "/*END*/"
		  +        "/*IF isSecondSales == false*/"
		  +            " AND NOT EXISTS"
		  +        "/*END*/"
		  +                    " ( SELECT 1" // 集計月内での初回来店後の初回売上を特定するサブクエリ
		  +                        " FROM sales c"
		  +                       " WHERE c.company_cd = s.company_cd"
		  +                         " AND c.office_cd = s.office_cd"
		  +                         " AND c.sal_kaiin_no = s.sal_kaiin_no"
		  +                         " AND c.sal_open_date BETWEEN to_date(/*startDate*/, 'YYYYMMDD') AND to_date(/*endDate*/, 'YYYYMMDD')" // 集計月内
		  +                         " AND c.sal_office_visit_cnt = 1" // 初回来店
		  +                         " AND s.sales_times = 1"          // 初回売上（初回来店時に１円以上の売上が発生した場合は「初回来店後の初回売上＝初回来店時の売上」となる）
		  +                     ")"
		  +         ") v"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "isSecondSales"})
	public Float getCurrentMaxAdditionalAmount(Integer companyCd, Integer officeCd, String startDate, String endDate, boolean isSecondSales);

	/**
	 * 初回来店動機が「紹介」による人数を取得する
	 * sales.introduction_flag は管理画面の「マスタメンテ」→「来店動機」→各店舗の「初回来店動機の入力」で「紹介」チェックボックスを編集することにより制御を行う。
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了（＝バッチ実行日）
	 * @return 初回来店動機が「紹介」による人数
	 */
	@Sql(
			" SELECT COALESCE(COUNT(s.sal_kaiin_no), 0) AS current_introduction_number"
		  +   " FROM ("
		  +         " SELECT DISTINCT"
		  +                " sal_kaiin_no"
		  +           " FROM sales"
		  +          " WHERE company_cd = /*companyCd*/"
		  +            " AND office_cd = /*officeCd*/"
		  +            " AND sal_open_date BETWEEN to_date(/*startDate*/, 'YYYYMMDD') AND to_date(/*endDate*/, 'YYYYMMDD')"
		  +            " AND sal_office_visit_cnt = 1" // 初回来店
		  +            " AND introduction_flag = true" // 紹介
		  +         ") s"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public Integer getCurrentIntroductionNumber(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * サロンレジェンドを取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     t2.順位 " +
		" FROM " +
		"     ( " +
		"         SELECT " +
		"             t1.* " +
		"             ,RANK() OVER(PARTITION BY t1.company_cd ORDER BY t1.current_month_sales DESC) AS 順位 " +
		"         FROM " +
		"             ( " +
		"                 SELECT " +
		"                     a.company_cd " +
		"                     ,a.office_cd " +
		"                     ,to_char(a.sal_open_date, 'YYYYMM') AS ymd " +
		"                     ,COALESCE(SUM(a.sal_sale_proceeds), 0) AS current_month_sales " +
		"                 FROM " +
		"                     sales a " +
		"                 WHERE " +
		"                     a.company_cd = /*companyCd*/ " +
		"                 GROUP BY " +
		"                     a.company_cd " +
		"                     ,a.office_cd " +
		"                     ,to_char(a.sal_open_date, 'YYYYMM') " +
		"                 ORDER BY " +
		"                     a.company_cd " +
		"                     ,a.office_cd " +
		"                     ,to_char(a.sal_open_date, 'YYYYMM') " +
		"             ) t1 " +
		"         ORDER BY " +
		"             順位 " +
		"     ) t2 " +
		" WHERE " +
		"     t2.company_cd = /*companyCd*/ " +
		" AND t2.office_cd = /*officeCd*/ " +
		" ORDER BY " +
		"     t2.順位 " +
		" LIMIT 1 "
		)
	@Arguments({"companyCd", "officeCd"})
	public Integer getSalonLegend(Integer companyCd, Integer officeCd);

	/**
	 * アビリティレジェンドを取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
		" SELECT " +
		"     COALESCE(MAX(t1.current_month_sales), 0) AS ability " +
		" FROM " +
		"     ( " +
		"         SELECT " +
		"             s1.company_cd " +
		"             ,s1.office_cd " +
		"             ,to_char(s1.sal_open_date, 'YYYYMM') ymd " +
		"             ,COALESCE(SUM(s1.sal_sale_proceeds), 0) AS current_month_sales " +
		"         FROM " +
		"             sales s1 " +
		"             LEFT JOIN kokyaku k1 " +
		"             ON  s1.company_cd = k1.company_cd " +
		"             AND s1.sal_kaiin_no = k1.kya_kaiin_no " +
		"         WHERE " +
		"             s1.company_cd = /*companyCd*/ " +
		"         AND s1.office_cd = /*officeCd*/ " +
		"         AND k1.kya_douki <> /*douki*/ " +
		"         GROUP BY " +
		"             s1.company_cd " +
		"             ,s1.office_cd " +
		"             ,to_char(s1.sal_open_date, 'YYYYMM') " +
		"     ) t1 "
		)
	@Arguments({"companyCd", "officeCd", "douki"})
	public Integer getAbilityLegend(Integer companyCd, Integer officeCd, String douki);

	/**
	 * 売上金額(入金ベース)取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(sum(ss.sale_proceeds - ss.sale_proceeds_receivable), 0) \r\n" + 
		"FROM sales_staff ss \r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd \r\n" + 
		"ON sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND sd.company_cd = ss.company_cd \r\n" + 
		"AND sd.office_cd = ss.office_cd \r\n" + 
		"AND sd.sad_term_id = ss.term_id \r\n" + 
		"AND sd.sales_no = ss.sales_no \r\n" + 
		"AND sd.sales_details_no = ss.sales_details_no \r\n" + 
		"\r\n" + 
		"INNER JOIN sales s \r\n" + 
		"ON s.company_cd = /*companyCd*/8455 \r\n" + 
		"/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/8524 \r\n/*END*/" + 
		"AND s.sal_open_date BETWEEN /*startDate*/'2018/05/01' AND /*endDate*/'2018/05/31' \r\n" + 
		"AND s.company_cd = ss.company_cd \r\n" + 
		"AND s.office_cd = ss.office_cd \r\n" + 
		"AND s.sal_term_id = ss.term_id \r\n" +
		"AND s.sales_no = ss.sales_no \r\n" + 
		"AND s.sales_tickets_kbn != '1' \r\n" +	//チケット解約以外
		"\r\n" + 
		"WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
		"AND ss.office_cd = /*officeCd*/496 \r\n" + 
		"/*IF haUserId != null*/AND ss.ha_user_id = /*haUserId*/'kakuta3'\r\n/*END*/"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getSalesDepositBase(Integer companyCd, Integer officeCd, Date startDate, Date endDate, String haUserId);

	/**
	 * 売掛支払金額取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change), 0) as payment \r\n" + 
		"FROM hire_purchase_details hpd \r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd \r\n" + 
		"ON sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sd.company_cd = hpd.company_cd\r\n" + 
		"AND sd.office_cd = hpd.office_cd\r\n" + 
		"AND sd.sad_term_id = hpd.term_id \r\n" + 
		"AND sd.sales_no = hpd.sales_no \r\n" + 
		"AND sd.sales_details_no = hpd.sales_details_no \r\n" + 
		"\r\n" + 
		"WHERE hpd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND hpd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND DATE_TRUNC('day', hpd.receivable_date) BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND hpd.cancel_ticket_flag = false \r\n" + 
		"/*IF haUserId != null*/AND sd.sales_goods_tantou_id = /*haUserId*/'kakuta3' \r\n/*END*/" +
		//返品支払分を除く
		"AND NOT EXISTS ( \r\n" + 
		"	SELECT 1 FROM sales s \r\n" + 
		"	WHERE s.company_cd = /*companyCd*/8455 \r\n" + 
		"	AND s.sales_tickets_kbn = '2' \r\n" +	//返品
		"	AND s.company_cd = hpd.company_cd \r\n" + 
		"	AND s.sal_returned_office_cd = hpd.office_cd \r\n" + 
		"	AND s.sal_returned_term_id = hpd.term_id \r\n" + 
		"	AND s.sal_returned_resheet_no = hpd.sales_no \r\n" + 
		")"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getAccountsPayable(Integer companyCd, Integer officeCd, Date startDate, Date endDate, String haUserId);

	/**
	 * インポート売掛支払金額取得 ※インポート売掛は追加しかない。
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(hpid.receivable_cash + hpid.receivable_credit + hpid.receivable_ticket + hpid.receivable_remittance + hpid.receivable_transfer + hpid.receivable_change), 0) as payment \r\n" + 
		"FROM hire_purchase_import_details hpid \r\n" + 
		"\r\n" + 
		"WHERE hpid.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND hpid.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND DATE_TRUNC('day', hpid.receivable_date) BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND hpid.cancel_ticket_flag = false \r\n" + 
		"/*IF haUserId != null*/AND hpid.user_id = /*haUserId*/'kakuta3'/*END*/"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getImportAccountsPayable(Integer companyCd, Integer officeCd, Date startDate, Date endDate,
			String haUserId);

	/**
	 * チケット解約返金額取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(s.sal_sale_proceeds - s.sal_sale_proceeds_receivable), 0)\r\n" + 
		"FROM sales s\r\n" + 
		"\r\n" + 
		"INNER JOIN sales_course_tickets sct\r\n" + 
		"ON sct.company_cd = /*companyCd*/327\r\n" + 
		"/*IF officeCd != null*/AND sct.cancel_office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sct.company_cd = s.company_cd\r\n" + 
		"AND sct.cancel_office_cd = s.office_cd\r\n" + 
		"AND sct.cancel_term_id = s.sal_term_id\r\n" + 
		"AND sct.cancel_sales_no= s.sales_no\r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd\r\n" + 
		"ON sd.company_cd = /*companyCd*/327 \r\n" + 
		"AND sd.company_cd = sct.company_cd\r\n" + 
		"AND sd.office_cd = sct.sales_office_cd\r\n" + 
		"AND sd.sad_term_id = sct.sales_term_id\r\n" + 
		"AND sd.sales_no= sct.sales_no\r\n" + 
		"AND sd.sales_details_no= sct.sales_details_no\r\n" + 
		"\r\n" + 
		"WHERE s.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND s.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND s.sales_tickets_kbn = '1' \r\n" +			//チケット解約 
		"AND s.sal_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"/*IF haUserId != null*/AND sd.sales_goods_tantou_id = /*haUserId*/'kakuta6'/*END*/"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getTicketCancellationRefund(Integer companyCd, Integer officeCd, Date startDate, Date endDate,
			String haUserId);

	/**
	 * 新規客契約高取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param object
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(sum(ss.sale_proceeds), 0) \r\n" + 
		"FROM sales_staff ss \r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd \r\n" + 
		"ON sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sd.company_cd = ss.company_cd \r\n" + 
		"AND sd.office_cd = ss.office_cd \r\n" + 
		"AND sd.sad_term_id = ss.term_id \r\n" + 
		"AND sd.sales_no = ss.sales_no \r\n" + 
		"AND sd.sales_details_no = ss.sales_details_no \r\n" + 
		"\r\n" + 
		"WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND ss.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND sd.koumoku_kbn in ('11', '12', '13', '14', '15', '30') \r\n" + 	//新規
		"/*IF haUserId != null*/AND ss.ha_user_id = /*haUserId*/'kakuta3'\r\n/*END*/"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getNewUnitPricenewUnitPrice(Integer companyCd, Integer officeCd, Date startDate, Date endDate,
			String haUserId);

	/**
	 * 新規客数取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(sum(s.sal_head_count), 0) \r\n" + 
		"FROM sales s \r\n" + 
		"\r\n" + 
		"WHERE s.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND s.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND s.sal_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND s.sales_tickets_kbn != '1' \r\n" +	//解約以外
		"AND EXISTS ( \r\n" + 
		"	SELECT 1 \r\n" + 
		"	FROM sales_details sd \r\n" + 
		"	WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
		"	/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"	AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"	AND sd.koumoku_kbn in ('11', '12', '13', '14', '15', '30') \r\n" +	//新規
		"	AND sd.company_cd = s.company_cd \r\n" + 
		"	AND sd.office_cd = s.office_cd \r\n" + 
		"	AND sd.sad_term_id = s.sal_term_id \r\n" + 
		"	AND sd.sales_no = s.sales_no \r\n" + 
		"	AND NOT EXISTS ( \r\n" + 
		"		SELECT 1 \r\n" + 
		"		FROM sales_course_tickets sct \r\n" + 
		"		WHERE sct.company_cd = /*companyCd*/8455 \r\n" + 
		"		AND sct.company_cd = sd.company_cd \r\n" + 
		"		AND sct.sales_office_cd = sd.office_cd \r\n" + 
		"		AND sct.sales_term_id = sd.sad_term_id \r\n" + 
		"		AND sct.sales_no = sd.sales_no \r\n" + 
		"		AND sct.sales_details_no = sd.sales_details_no \r\n" + 
		"		AND sct.sales_cancel_tickets_kbn = '1' \r\n" +	//解約 
		"	)" +
		") \r\n" + 
		"/*IF haUserId != null*/" + 
		"AND EXISTS ( \r\n" + 
		"	SELECT 1 \r\n" + 
		"	FROM sales_staff ss \r\n" + 
		"	WHERE ss.company_cd = /*companyCd*/327 \r\n" + 
		"	/*IF officeCd != null*/AND ss.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"	AND ss.ha_user_id = /*haUserId*/'kakuta3'\r\n" + 
		"	AND ss.company_cd = s.company_cd \r\n" + 
		"	AND ss.office_cd = s.office_cd \r\n" + 
		"	AND ss.term_id = s.sal_term_id \r\n" + 
		"	AND ss.sales_no = s.sales_no \r\n" + 
		") \r\n" + 
		"/*END*/"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getNewCustomers(Integer companyCd, Integer officeCd, Date startDate, Date endDate, String haUserId);

	/**
	 * 追加売上金額(入金ベース)取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(sum(ss.sale_proceeds - ss.sale_proceeds_receivable), 0) \r\n" + 
		"FROM sales_staff ss \r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd \r\n" + 
		"ON sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND sd.koumoku_kbn in ('20', '21') \r\n" +		//追加
		"AND sd.company_cd = ss.company_cd \r\n" + 
		"AND sd.office_cd = ss.office_cd \r\n" + 
		"AND sd.sad_term_id = ss.term_id \r\n" + 
		"AND sd.sales_no = ss.sales_no \r\n" + 
		"AND sd.sales_details_no = ss.sales_details_no \r\n" + 
		"\r\n" + 
		"WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND ss.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"/*IF haUserId != null*/AND ss.ha_user_id = /*haUserId*/'kakuta3'\r\n/*END*/" +
		//返品元を除く
		"AND NOT EXISTS ( \r\n" + 
		"	SELECT 1 FROM sales s \r\n" + 
		"	WHERE s.company_cd = /*companyCd*/8455 \r\n" + 
		"	AND s.company_cd = ss.company_cd \r\n" + 
		"	AND s.sal_returned_office_cd = ss.office_cd \r\n" + 
		"	AND s.sal_returned_term_id = ss.term_id \r\n" + 
		"	AND s.sal_returned_resheet_no = ss.sales_no \r\n" + 
		") \r\n" + 
		//返品を除く
		"AND EXISTS ( \r\n" + 
		"	SELECT 1 FROM sales s \r\n" + 
		"	WHERE s.company_cd = /*companyCd*/8455 \r\n" + 
		"	AND COALESCE(s.sal_returned_resheet_no, 0) = 0 \r\n" + 
		"	AND s.company_cd = ss.company_cd \r\n" + 
		"	AND s.office_cd = ss.office_cd \r\n" + 
		"	AND s.sal_term_id = ss.term_id \r\n" + 
		"	AND s.sales_no = ss.sales_no \r\n" + 
		") \r\n"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getAdditionalSalesDepositBase(Integer companyCd, Integer officeCd, Date startDate, Date endDate,
			String haUserId);

	/**
	 * 追加売掛支払金額取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(hpd.receivable_cash + hpd.receivable_credit + hpd.receivable_ticket + hpd.receivable_remittance + hpd.receivable_transfer + hpd.receivable_change), 0) as payment \r\n" + 
		"FROM hire_purchase_details hpd \r\n" + 
		"\r\n" + 
		"INNER JOIN sales_details sd \r\n" + 
		"ON sd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND sd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		//対象データ 追加売上	20:追加、21:追加(お試し後)
		"AND sd.koumoku_kbn in ('20', '21') \r\n" + 
		"AND sd.company_cd = hpd.company_cd\r\n" + 
		"AND sd.office_cd = hpd.office_cd\r\n" + 
		"AND sd.sad_term_id = hpd.term_id \r\n" + 
		"AND sd.sales_no = hpd.sales_no \r\n" + 
		"AND sd.sales_details_no = hpd.sales_details_no \r\n" + 
		"\r\n" + 
		"WHERE hpd.company_cd = /*companyCd*/327 \r\n" + 
		"/*IF officeCd != null*/AND hpd.office_cd = /*officeCd*/496 \r\n/*END*/" + 
		"AND DATE_TRUNC('day', hpd.receivable_date) BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND hpd.cancel_ticket_flag = false \r\n" + 
		"/*IF haUserId != null*/AND sd.sales_goods_tantou_id = /*haUserId*/'kakuta3'/*END*/" +
		//返品元を除く
		"AND NOT EXISTS (\r\n" + 
		"	SELECT 1 FROM sales s \r\n" + 
		"	WHERE s.company_cd = /*companyCd*/327 \r\n" + 
		"	AND s.company_cd = hpd.company_cd \r\n" + 
		"	AND s.sal_returned_office_cd = hpd.office_cd \r\n" + 
		"	AND s.sal_returned_term_id = hpd.term_id \r\n" + 
		"	AND s.sal_returned_resheet_no = hpd.sales_no \r\n" + 
		")"
			)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "haUserId"})
	public Integer getAdditionalAccountsPayable(Integer companyCd, Integer officeCd, Date startDate, Date endDate,
			String haUserId);

	/**
	 * アビリティ実来店数取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
		"SELECT COALESCE(SUM(s.sal_head_count), 0) AS cnt \r\n" + 
		"FROM sales s \r\n" + 
		"\r\n" + 
		"WHERE company_cd = /*companyCd*/327 \r\n" + 
		"AND s.office_cd = /*officeCd*/496 \r\n" + 
		"AND s.sal_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
		"AND s.sales_tickets_kbn != '1' \r\n" +	//解約以外
		"\r\n" + 
		//自店舗紹介を除く
		"AND s.sal_kaiin_no in ( \r\n" + 
		"	SELECT kya_kaiin_no FROM kokyaku \r\n" + 
		"	WHERE company_cd = /*companyCd*/327 \r\n" + 
		"	AND (kya_douki IN ( \r\n" + 
		"		SELECT item_cd FROM c_hanyou_mast \r\n" + 
		"		WHERE company_cd = /*companyCd*/327 \r\n" + 
		"		AND hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "' \r\n" + 
		"		AND (item_value1 is null OR item_value1 != '" + HmConst.DOUKI_JITENPO_SHOUKAI + "') \r\n" + 
		"	)) \r\n" + 
		") \r\n" + 
		"\r\n" + 
		//売上の絞込み
		"AND EXISTS ( \r\n" + 
		"	SELECT 1 FROM sales_details sd \r\n" + 
		"	WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
		"	AND sd.office_cd = /*officeCd*/496 \r\n" + 
		"	AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31' \r\n" + 
			//対象データ 新規売上	11:新規(コース)、12:新規(CA)、13:新規(CA戻り)、14:新規(お試し)、15:新規(お試し当月戻り)、30:新規(都度) 
		"	AND sd.koumoku_kbn in ('11', '12', '13', '14', '15', '30') \r\n" + 
		"	AND sd.company_cd = s.company_cd \r\n" + 
		"	AND sd.office_cd = s.office_cd \r\n" + 
		"	AND sd.sad_term_id = s.sal_term_id \r\n" + 
		"	AND sd.sales_no = s.sales_no \r\n" + 
		"	AND NOT EXISTS ( \r\n" + 
		"		SELECT 1 \r\n" + 
		"		FROM sales_course_tickets sct \r\n" + 
		"		WHERE sct.company_cd = /*companyCd*/8455 \r\n" + 
		"		AND sct.company_cd = sd.company_cd \r\n" + 
		"		AND sct.sales_office_cd = sd.office_cd \r\n" + 
		"		AND sct.sales_term_id = sd.sad_term_id \r\n" + 
		"		AND sct.sales_no = sd.sales_no \r\n" + 
		"		AND sct.sales_details_no = sd.sales_details_no \r\n" + 
		"		AND sct.sales_cancel_tickets_kbn = '1' \r\n" +	//解約 
		"	) \r\n" + 
		")"
				)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public Integer getAbilityVisits(Integer companyCd, Integer officeCd, Date startDate, Date endDate);
}
