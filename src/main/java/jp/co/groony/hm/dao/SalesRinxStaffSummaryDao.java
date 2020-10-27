package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesRinxStaffSummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上集計(担当者／RINX様専用)dao
 * @author k.sekihara
 *
 */
@S2Dao(bean=SalesRinxStaffSummaryDto.class)
public interface SalesRinxStaffSummaryDao {

	/**
	 * 全件検索
	 * @return
	 */
	public SalesRinxStaffSummaryDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Arguments({ "company_cd", "ha_user_id" })
	public SalesRinxStaffSummaryDto selectById(Integer companyCd, String haUserId);
	
	/**
	 * パーソナルトップ取得
	 * @param companyCd
	 * @param officeCd
	 * @param limit
	 * @param offset
	 * @return
	 */
	@Sql(
		"SELECT \r\n" + 
		"	srss.* \r\n" + 
		"	, sros.event_ranking\r\n" + 
		"	, sros.lm_event_ranking\r\n" + 
		"FROM sales_rinx_staff_summary srss \r\n" + 
		"\r\n" + 
		"INNER JOIN hansoku_user hu\r\n" + 
		"ON hu.company_cd = srss.company_cd\r\n" + 
		"AND hu.ha_user_id = srss.ha_user_id\r\n" + 
		"\r\n" + 
		"INNER JOIN tenpo_group tg\r\n" + 
		"ON tg.company_cd = hu.company_cd\r\n" + 
		"AND tg.tenpo_group_no = hu.tenpo_group_no\r\n" + 
		"AND tg.tenpo_group_kbn = '1'\r\n" + 
		"\r\n" + 
		"INNER JOIN tenpo_group_mapping tgm\r\n" + 
		"ON tgm.company_cd = tg.company_cd\r\n" + 
		"AND tgm.tenpo_group_no = tg.tenpo_group_no\r\n" + 
		"\r\n" + 
		"INNER JOIN sales_rinx_office_summary sros\r\n" + 
		"ON sros.company_cd = tgm.company_cd\r\n" + 
		"AND sros.office_cd = tgm.office_cd\r\n" + 
		"\r\n" + 
		"WHERE srss.company_cd = /*companyCd*/327 \r\n" + 
		"AND srss.ha_user_id = /*haUserId*/'kakuta4' \r\n"+
		"/*IF limit != null*/LIMIT /*limit*/ /*END*/" +
		"/*IF offset != null*/OFFSET /*offset*/ /*END*/"
			)
	@Arguments( {"companyCd","haUserId","limit","offset"})
	public SalesRinxStaffSummaryDto selectPersonalTop(Integer companyCd, String haUserId , Integer limit, Integer offset);

	/**
	* パーソナルトップ(自身順位取得)
	* @param companyCd
	* @param userId
	* @return
	*/
		@Sql(
		"SELECT "+
			   "* "+
		"FROM "+
		"( "+
			 "SELECT "+
			    "srss1.* "+
			   ",rank() over(ORDER BY srss1.current_month_sales DESC) AS rank "+
			 "FROM "+
			    "sales_rinx_staff_summary srss1 "+
		" ) T1 "+
		"WHERE T1.company_cd = /*companyCd*/ AND T1.ha_user_id = /*userId*/ "
			)
	@Arguments( {"companyCd","userId"})
	public  SalesRinxStaffSummaryDto selectSelfRank(Integer companyCd, String userId);

	/**
	* 個人追加ランキング（当月)取得
	* @param companyCd
	* @param userId
	* @param limit
	* @param offset
	* @return
	*/
		@Sql(
			"SELECT "+
			    "* "+
			"FROM "+
				   "( "+
				       "SELECT "+
				           "srss1.* "+
				           ",rank() over(ORDER BY srss1.current_month_sales DESC) AS rank "+
				       "FROM "+
				           "sales_rinx_staff_summary srss1 "+
				        "WHERE "+
				         "srss1.company_cd = /*companyCd*/ "+
				   ") T1 "+
			"WHERE "+
				   "T1.rank BETWEEN 1 AND 10 "+
			"OR  T1.ha_user_id = /*userId*/ "+
			"ORDER BY "+
				   "T1.rank ASC "+
			"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
			"/*IF offset != null*/OFFSET /*offset*//*END*/ "
				)
	@Arguments( {"companyCd","userId","limit","offset"})
	public  List<SalesRinxStaffSummaryDto> selectPersonalRankCurrentMonth(Integer companyCd, String userId, Integer limit, Integer offset);

	/**
	* 個人追加ランキング（当月)取得
	* @param companyCd
	* @param userId
	* @param limit
	* @param offset
	* @return
	*/
		@Sql(
			"SELECT "+
				   "* "+
			"FROM "+
					  "( "+
					      "SELECT "+
					          "srss1.* "+
					          ",rank() over(ORDER BY srss1.last_month_sales DESC) AS rank "+
					      "FROM "+
					          "sales_rinx_staff_summary srss1 "+
					       "WHERE "+
					        "srss1.company_cd = /*companyCd*/ "+
					  ") T1 "+
			"WHERE "+
					  "T1.rank BETWEEN 1 AND 10 "+
			"OR  T1.ha_user_id = /*userId*/ "+
			"ORDER BY "+
					   "T1.rank ASC "+
			"/*IF limit != null*/LIMIT /*limit*//*END*/ " +
			"/*IF offset != null*/OFFSET /*offset*//*END*/ "
			)
		@Arguments( {"companyCd","userId","limit","offset"})
		public  List<SalesRinxStaffSummaryDto> selectPersonalRankLastMonth(Integer companyCd, String userId, Integer limit, Integer offset);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(SalesRinxStaffSummaryDto salesRinxStaffSummaryDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(SalesRinxStaffSummaryDto salesRinxStaffSummaryDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(SalesRinxStaffSummaryDto salesRinxStaffSummaryDto);

	/**
	 * Ｃパラメータにて集計対象に設定された会社の全社員を取得する
	 * @return
	 */
	@Sql(
		    " SELECT c.company_cd"
		  +       ", u.ha_user_id"
		  +   " FROM c_param_mast c"
		  +  " INNER JOIN hansoku_user u"
		  +  " USING (company_cd)"
		  +  " WHERE c.param_cd = '" + HmConst.CUSTOMIZE_RINX + "'"
		  +    " AND c.param_value = '" + HmConst.PARAM_ON + "'"
		  +  " ORDER BY"
		  +        " c.company_cd"
		  +       ", u.ha_user_id"
		)
	public List<SalesRinxStaffSummaryDto> getSummaryTargetList();

	/**
	 * 当月売上を集計する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザＩＤ
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了（＝バッチ実行日）
	 * @return 当月売上
	 */
	@Sql(
			" SELECT COALESCE(SUM(a.sal_sale_proceeds), 0) AS current_month_sales"
		  +   " FROM sales a"
		  +  " WHERE a.company_cd = /*companyCd*/"
		  +    " AND a.sal_ha_user_id = /*haUserId*/"
		  +    " AND a.sal_open_date BETWEEN to_date(/*startDate*/, 'YYYYMMDD') AND to_date(/*endDate*/, 'YYYYMMDD')"
		)
	@Arguments({"companyCd", "haUserId", "startDate", "endDate"})
	public Integer getCurrentMonthSales(Integer companyCd, String haUserId, String startDate, String endDate);

	/**
	 * 最高客単価を取得する
	 * 引数 isSecondSales が true  の場合は、初回来店後の初回売上（但し初回来店月内）の最高客単価を取得する
	 * 引数 isSecondSales が false の場合は、初回来店後の初回売上（但し初回来店月内）以外の最高客単価を取得する
	 * 客単価を算出する際は返品を除外する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザＩＤ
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
		  +                        ", RANK() OVER (PARTITION BY a.sal_kaiin_no ORDER BY a.sal_office_visit_cnt) AS sales_times"
		  +                    " FROM sales a"
		  +                   " WHERE a.company_cd = /*companyCd*/"
		  +                     " AND a.sal_ha_user_id = /*haUserId*/"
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
		  +                         " AND c.office_cd = s.office_cd" // 初回訪問時に対応した担当者と初回売上が発生したときの担当者が異なるケースがあるため、担当者での検索は行わない
		  +                         " AND c.sal_kaiin_no = s.sal_kaiin_no"
		  +                         " AND c.sal_open_date BETWEEN to_date(/*startDate*/, 'YYYYMMDD') AND to_date(/*endDate*/, 'YYYYMMDD')" // 集計月内
		  +                         " AND c.sal_office_visit_cnt = 1" // 初回来店
		  +                         " AND s.sales_times = 1"          // 初回売上（初回来店時に１円以上の売上が発生した場合は「初回来店後の初回売上＝初回来店時の売上」となる）
		  +                     ")"
		  +         ") v"
		)
	@Arguments({"companyCd", "haUserId", "startDate", "endDate", "isSecondSales"})
	public Float getCurrentMaxAdditionalAmount(Integer companyCd, String haUserId, String startDate, String endDate, boolean isSecondSales);
	
	/**
	 * 初回来店動機が「紹介」による人数を取得する
	 * sales.introduction_flag は管理画面の「マスタメンテ」→「来店動機」→各店舗の「初回来店動機の入力」で「紹介」チェックボックスを編集することにより制御を行う。
	 * @param companyCd 会社コード
	 * @param haUserId 担当者ID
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
		  +            " AND sal_ha_user_id = /*haUserId*/"
		  +            " AND sal_open_date BETWEEN to_date(/*startDate*/, 'YYYYMMDD') AND to_date(/*endDate*/, 'YYYYMMDD')"
		  +            " AND sal_office_visit_cnt = 1" // 初回来店
		  +            " AND introduction_flag = true" // 紹介
		  +         ") s"
		)
	@Arguments({"companyCd", "haUserId", "startDate", "endDate"})
	public Integer getCurrentIntroductionNumber(Integer companyCd, String haUserId, String startDate, String endDate);
	
	/**
	 * サロンレジェンドを取得する
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT "+
			"    t2.順位 "+
			"FROM "+
			"    ( "+
			"        SELECT "+
			"            t1.*, "+
			"            RANK() OVER(PARTITION BY t1.company_cd ORDER BY t1.current_month_sales DESC) AS 順位 "+
			"        FROM "+
			"            ( "+
			"                SELECT "+
			"                    a.company_cd, "+
			"                    ss.ha_user_id, "+
			"                    to_char(a.sal_open_date, 'YYYYMM') AS ymd, "+
			"                    COALESCE(SUM(ss.sale_proceeds), 0) AS current_month_sales "+
			"                FROM "+
			"                    sales a "+
			"                    INNER JOIN "+
			"                        sales_staff ss "+
			"                    ON  a.company_cd = ss.company_cd "+
			"                    AND a.office_cd = ss.office_cd "+
			"                    AND a.sal_term_id = ss.term_id "+
			"                    AND a.sales_no = ss.sales_no "+
			"                WHERE "+
			"                    a.company_cd = /*companyCd*/ "+
			"                GROUP BY "+
			"                    a.company_cd, "+
			"                    ss.ha_user_id, "+
			"                    to_char(a.sal_open_date, 'YYYYMM') "+
			"                ORDER BY "+
			"                    a.company_cd, "+
			"                    ss.ha_user_id, "+
			"                    to_char(a.sal_open_date, 'YYYYMM') "+
			"            ) t1 "+
			"        ORDER BY "+
			"            順位 "+
			"    ) t2 "+
			"WHERE "+
			"    t2.company_cd = /*companyCd*/ "+
			"AND t2.ha_user_id = /*haUserId*/ "+
			"ORDER BY "+
			"    t2.順位 "+
			"LIMIT 1"
		)
	@Arguments({"companyCd", "haUserId"})
	public Integer getSalonLegend(Integer companyCd, String haUserId);

	/**
	 * アビリティレジェンドを取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT "+
			"    COALESCE(MAX(t1.current_month_sales), 0) AS ability "+
			"FROM "+
			"    ( "+
			"        SELECT "+
			"            s1.company_cd, "+
			"            ss.ha_user_id, "+
			"            to_char(s1.sal_open_date, 'YYYYMM') ymd, "+
			"            COALESCE(SUM(ss.sale_proceeds), 0) AS current_month_sales "+
			"        FROM "+
			"            sales s1 "+
			"            INNER JOIN "+
			"                sales_staff ss "+
			"            ON  s1.company_cd = ss.company_cd "+
			"            AND s1.office_cd = ss.office_cd "+
			"            AND s1.sal_term_id = ss.term_id "+
			"            AND s1.sales_no = ss.sales_no "+
			"            LEFT JOIN "+
			"                kokyaku k1 "+
			"            ON  s1.company_cd = k1.company_cd "+
			"            AND s1.sal_kaiin_no = k1.kya_kaiin_no "+
			"        WHERE "+
			"            s1.company_cd = /*companyCd*/ "+
			"        AND ss.ha_user_id = /*haUserId*/ "+
			"        AND k1.kya_douki <> /*douki*/ "+
			"        GROUP BY "+
			"            s1.company_cd, "+
			"            ss.ha_user_id, "+
			"            to_char(s1.sal_open_date, 'YYYYMM') "+
			"    ) t1"
		)
	@Arguments({"companyCd", "haUserId", "douki"})
	public Integer getAbilityLegend(Integer companyCd, String haUserId, String douki);

	/**
	 * 今月個人追加件数
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param startDate
	 * @param endDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT COALESCE(SUM(s.sal_head_count), 0) AS cnt \r\n" + 
			"FROM sales s \r\n" + 
			"\r\n" + 
			"WHERE company_cd = /*companyCd*/327 \r\n" + 
			"AND s.sal_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31'\r\n" + 
			"\r\n" + 
			//売上の絞込み
			"AND EXISTS ( \r\n" + 
			"	SELECT 1 FROM sales_details sd \r\n" + 
			"	WHERE sd.company_cd = /*companyCd*/327 \r\n" + 
			"	AND sd.sad_open_date BETWEEN /*startDate*/'2018/01/01' AND /*endDate*/'2018/01/31'\r\n" + 
				//対象データ 追加売上	20:追加、21:追加(お試し後)
			"	AND sd.koumoku_kbn in ('20', '21') \r\n" + 
			"	AND sd.company_cd = s.company_cd \r\n" + 
			"	AND sd.office_cd = s.office_cd \r\n" + 
			"	AND sd.sad_term_id = s.sal_term_id \r\n" + 
			"	AND sd.sales_no = s.sales_no \r\n" + 
			") \r\n" + 
			"\r\n" + 
			//スタッフの絞込み 
			"AND EXISTS ( \r\n" + 
			"	SELECT 1 FROM sales_staff ss \r\n" + 
			"	WHERE ss.company_cd = /*companyCd*/327 \r\n" + 
			"	AND ss.ha_user_id = /*haUserId*/'kakuta3' \r\n" + 
			"	AND ss.company_cd = s.company_cd \r\n" + 
			"	AND ss.office_cd = s.office_cd \r\n" + 
			"	AND ss.term_id = s.sal_term_id \r\n" + 
			"	AND ss.sales_no = s.sales_no \r\n" + 
			")"
		)
	@Arguments({"companyCd", "startDate", "endDate", "haUserId"})
	public Integer getAdditionalNumber(Integer companyCd, Date startDate, Date endDate, String haUserId);
}
