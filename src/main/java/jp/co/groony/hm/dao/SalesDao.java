/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDto;
import org.seasar.dao.impl.DaoMetaDataFactoryImpl;

/**
 * 売上テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=SalesDto.class)
public interface SalesDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SalesDto> selectAll();

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @param companyCd
	 * @param officeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "sal_term_id", "sales_no" })
	public SalesDto selectById(Integer companyCd, Integer officeCd, String salTermId, Integer salesNo);

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @author fukuie
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			 "SELECT ko.kokyaku_cd,ko.company_cd,ko.kya_kaiin_no,sa.sal_use_point,sa.sal_accrual_point,ko.kya_point as sal_total_point " +
			 "FROM kokyaku ko," +
			 "/*IF under9 ==  true*/sales/*companyCd*/ sa /*END*/" +
			 "/*IF under9 == false*/sales              sa /*END*/" +
			 "WHERE ko.company_cd = sa.company_cd " +
			 "AND ko.kya_kaiin_no = sa.sal_kaiin_no " +
			 "AND sa.company_cd = /*companyCd*/ " +
			 "AND ko.kokyaku_cd = /*kokyakuCd*/ " +
			 "ORDER BY sa.sal_sales_date DESC " +
			 "LIMIT 1 "
			)
	@Arguments( { "companyCd", "kokyakuCd", "under9" })
	public SalesDto selectByCoKaNo(Integer companyCd,Integer kokyakuCd,boolean under9);

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @author fukuie
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			 "SELECT * " +
			 "/*IF under9 ==  true*/FROM sales/*companyCd*/ sa /*END*/" +
			 "/*IF under9 == false*/FROM sales              sa /*END*/" +
			 "WHERE sa.company_cd = /*companyCd*/ " +
			 "AND sa.sal_kaiin_no = /*salKaiinNo*/ " +
			 "ORDER BY sa.sal_sales_date DESC " +
			 "LIMIT 1 "
			)
	@Arguments( { "companyCd", "salKaiinNo", "under9" })
	public SalesDto selectByCompanyCdSalKaiinNo(Integer companyCd, String salKaiinNo, boolean under9);

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @author fukuie
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT COUNT(*) " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ /*END*/" +
			"/*IF under9 == false*/FROM sales              /*END*/" +
			"WHERE company_cd = /*companyCd*/ " +
			"AND sal_kaiin_no = /*kaiinNo*/ " +
			"AND to_char(sal_sales_date,'yyyy:MM:dd') " +
			"BETWEEN to_char(current_timestamp  + '-1 years','yyyy:MM:dd') " +
			"AND to_char(current_timestamp,'yyyy:MM:dd') "
			)
	@Arguments( { "companyCd", "kaiinNo", "under9" })
	public int selectCntByCoKaiinNo(Integer companyCd,String kaiinNo,boolean under9);

	/**
	 * 顧客コードと会員Noで過去1年間の売上情報取得
	 * @author fukuie
	 * @param companyCd
	 * @param kaiinNo
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	@Sql(
			"SELECT s.*, " +
				"rtm.syoukai_eye_catching_img_url," +
				"rtm.display_history_price_flg," +
				"o.of_name, " +
				"o.of_kname, " +
				"image1_live_members_disp_flag " +
				"OR image2_live_members_disp_flag " +
				"OR image3_live_members_disp_flag " +
				"OR image4_live_members_disp_flag " +
				"AS karte_image_flag " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ s /*END*/" +
			"/*IF under9 == false*/FROM sales              s /*END*/" +
			"LEFT JOIN reservation r " +
			"ON r.company_cd = /*companyCd*/ " +
			"AND r.kaiin_no = /*kaiinNo*/ " +
			"AND NOT r.delete_flag " +
			"AND r.completed_flag " +
			"AND s.company_cd = r.company_cd " +
			"AND s.office_cd = r.sal_office_cd " +
			"AND s.sal_term_id = r.sal_term_id " +
			"AND s.sales_no = r.sales_no " +
			"LEFT JOIN karte k " +
			"ON k.company_cd = /*companyCd*/ " +
			"AND r.company_cd = k.company_cd " +
			"AND r.office_cd = k.office_cd " +
			"AND r.term_id = k.term_id " +
			"AND r.reservation_cd = k.reservation_cd " +

			"left outer join reservation_text_management rtm on (rtm.company_cd = s.company_cd and rtm.office_cd = s.office_cd) " +
			"left outer join office o on (o.company_cd = s.company_cd and o.office_cd = s.office_cd) " +

			"WHERE s.company_cd = /*companyCd*/ " +
			"AND s.sal_kaiin_no = /*kaiinNo*/ " +
			"AND to_char(s.sal_sales_date,'yyyy:MM:dd') " +
			"BETWEEN to_char(current_timestamp  + '-1 years','yyyy:MM:dd') " +
			"AND to_char(current_timestamp,'yyyy:MM:dd') " +

			"/*IF sort_asc_flg*/ORDER BY s.sal_sales_date ASC /*END*/" +
			"/*IF !sort_asc_flg*/ORDER BY s.sal_sales_date DESC /*END*/" +

			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 "
			)
	@Arguments( { "companyCd","kaiinNo","dispCntFrom","dispCnt","under9","sort_asc_flg" })
	public List<SalesDto>selectByKoCd(Integer companyCd,String kaiinNo, int dispCntFrom, int dispCnt, boolean under9, boolean sort_asc_flg);

	/**
	 * 期間指定で来店人数取得
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sum(sal_head_count) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF openDate != null*/AND sal_sales_date >= /*openDate*//*END*/ " +
				"/*IF closeDate != null*/AND sal_sales_date < /*closeDate*//*END*/ " +
				"and sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' "
			)
	@Arguments( { "companyCd", "openDate", "closeDate", "under9" })
	public BigDecimal selectHeadCntByTermDate( Integer companyCd, Timestamp openDate, Timestamp closeDate, boolean under9 );

	/**
	 * 期間指定で売上金額合計取得（売上仕様変更：返品フラグ）
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sum(sal_total) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF openDate != null*/ AND sal_sales_date >= /*openDate*//*END*/ " +
				"/*IF closeDate != null*/ AND sal_sales_date < /*closeDate*//*END*/ " +
				"/*IF offiseCd != null*/ AND office_cd = /*offiseCd*//*END*/ " +
				"and sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' "
			)
	@Arguments( { "companyCd", "openDate", "closeDate", "offiseCd", "under9"})
	public BigDecimal selectTotalByTermDate( Integer companyCd, Timestamp openDate, Timestamp closeDate,Integer offiseCd, boolean under9 );

	/**
	 * 期間指定で来店人数取得
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sum(sal_head_count) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF openDate != null*/AND sal_open_date = /*openDate*//*END*/ " +
				"and sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' "
			)
	@Arguments( { "companyCd", "openDate", "under9" })
	public BigDecimal selectHeadCntByOpenDate( Integer companyCd, Date openDate, boolean under9 );

	/**
	 * 期間指定で売上金額合計取得
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sum(sal_total) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"and sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"/*IF openDate != null*/AND sal_open_date = /*openDate*//*END*/ "
			)
	@Arguments( { "companyCd", "openDate", "under9" })
	public BigDecimal selectTotalByOpenDate( Integer companyCd, Date openDate, boolean under9 );

	/**
	 * 売上単位で注文された商品数合計
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
			"sum(sales_details.sad_amount) " +
			"FROM " +
			"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
			"/*IF under9 == false*/sales              /*END*/" +
			"JOIN sales_details ON  sales.company_cd = sales_details.company_cd AND sales.sales_no = sales_details.sales_no AND sales.office_cd = sales_details.office_cd AND sales.sal_term_id = sales_details.sad_term_id " +
			"WHERE " +
			"sales.company_cd = /*companyCd*/ " +
			"and sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
			"/*IF openDate != null*/AND sales.sal_open_date = /*openDate*//*END*/ "
	)
	@Arguments( { "companyCd", "openDate", "under9" })
	public BigDecimal selectOrderCntByOpenDate( Integer companyCd, Date openDate, boolean under9 );

	/**
	 * 期間指定で来店グループ数取得
	 * @author ootsubo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"and sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"/*IF openDate != null*/AND sal_open_date >= /*openDate*//*END*/ "
			)
	@Arguments( { "companyCd", "openDate", "under9" })
	public BigDecimal selectCntByOpenDate( Integer companyCd, Date openDate, boolean under9 );

	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"/*IF under9 ==  true*/ sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/ sales              /*END*/" +
			"WHERE " +
				"company_Cd = /*companyCd*/ " +
			"AND " +
				"sal_term_id = /*salTermId*/ " +
			"AND " +
				"sales_no = /*salesNo*/"
			)
	@Arguments( { "companyCd", "salTermId", "salesNo", "under9" })
	public Integer selectCntBySalesNo(Integer companyCd, String salTermId, Integer salesNo, boolean under9);

	/**
	 * 前回の担当者と前々回の売上を取得
	 * @param sales
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no, " +
				"sal.sal_group_no, " +
				"COALESCE(hu.ha_user_id,sal.sal_ha_user_id) AS sal_ha_user_id, " +
				"COALESCE(hu.ha_user_name,sal.sal_ha_user_name) AS sal_ha_user_name, " +
				"sal_kaiin_no, " +
				"sal.sales_date, " +
				"sal.sal_total " +
			"FROM ( " +
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"sal_term_id, " +
					"sales_no, " +
					"sal_group_no, " +
					"sal_ha_user_id, " +
					"sal_ha_user_name, " +
					"sal_kaiin_no, " +
					"MAX(sal_sales_date) AS sales_date, " +
					"SUM(sal_total) AS sal_total " +
				"FROM " +
					"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
					"/*IF under9 == false*/sales              /*END*/" +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND sal_kaiin_no = /*kaiinNo*/ " +
					"AND sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"sal_term_id, " +
					"sales_no, " +
					"sal_group_no, " +
					"sal_ha_user_id, " +
					"sal_ha_user_name, " +
					"sal_kaiin_no " +
				"ORDER BY " +
					"sales_date DESC " +
				"LIMIT 2 " +
			") sal " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hu.ha_user_id = sal.sal_ha_user_id " +
			"ORDER BY " +
				"sal.sales_date DESC "
			)
	@Arguments( { "companyCd", "officeCd", "kaiinNo", "under9" })
	public List<SalesDto> selectLastSales( Integer companyCd, Integer officeCd, String kaiinNo, boolean under9 );

//	/**
//	 * 指定顧客の最新から1つ前の売上を取得
//	 * @param sales
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"sal.company_cd, " +
//				"sal.office_cd, " +
//				"sal.sal_term_id, " +
//				"sal.sales_no, " +
//				"sal.sales_date AS sal_sales_date, " +
//				"sal.sal_group_no, " +
//				"COALESCE(hu.ha_user_id,sal.sal_ha_user_id) AS sal_ha_user_id, " +
//				"COALESCE(hu.ha_user_name,sal.sal_ha_user_name) AS sal_ha_user_name, " +
//				"sal_kaiin_no, " +
//				"sal.sales_date, " +
//				"sal.sal_total " +
//			"FROM ( " +
//				"SELECT " +
//					"company_cd, " +
//					"office_cd, " +
//					"sal_term_id, " +
//					"sales_no, " +
//					"sal_group_no, " +
//					"sal_ha_user_id, " +
//					"sal_ha_user_name, " +
//					"sal_kaiin_no, " +
//					"MAX(sal_sales_date) AS sales_date, " +
//					"SUM(sal_total) AS sal_total " +
//				"FROM " +
//					"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
//					"/*IF under9 == false*/sales              /*END*/" +
//				"WHERE " +
//					"company_cd = /*companyCd*/ " +
//					"AND office_cd = /*officeCd*/ " +
//					"AND sal_kaiin_no = /*kaiinNo*/ " +
//					"AND sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
//				"GROUP BY " +
//					"company_cd, " +
//					"office_cd, " +
//					"sal_term_id, " +
//					"sales_no, " +
//					"sal_group_no, " +
//					"sal_ha_user_id, " +
//					"sal_ha_user_name, " +
//					"sal_kaiin_no " +
//				"ORDER BY " +
//					"sales_date DESC " +
//				"LIMIT 2 " +
//			") sal " +
//			"LEFT JOIN " +
//				"hansoku_user hu " +
//			"ON " +
//				"hu.company_cd = /*companyCd*/ " +
//				"AND hu.ha_user_id = sal.sal_ha_user_id " +
//			"ORDER BY " +
//				"sal.sales_date ASC LIMIT 1"
//			)
//	@Arguments( { "companyCd", "officeCd", "kaiinNo", "under9" })
//	public SalesDto selectOnePreviousSales( Integer companyCd, Integer officeCd, String kaiinNo, boolean under9 );

	/**
	 * コードリストで指定した顧客の最新から1つ前の売上リストを取得する
	 * 店舗毎に1つ前の売上が出力されるので該当店舗を選び出すのはJava側で処理すること
	 * @param sales
	 * @return
	 */
	@Sql(
			"WITH sal_1_2 AS( " +
				"SELECT " +
					"sal.company_cd, " +
					"sal.office_cd, " +
					"sal.sal_term_id, " +
					"sal.sales_no, " +
					"sal.sal_group_no, " +
					"sal.sal_kaiin_no, " +
					"coalesce(hu.ha_user_id, sal.sal_ha_user_id) AS sal_ha_user_id, " +
					"coalesce(hu.ha_user_name, sal.sal_ha_user_name) AS sal_ha_user_name, " +
					"sal.sales_date, " +
					"sal.sal_total, " +
					"sal.rownum " +
				"FROM " +
					"( " +
						"SELECT " +
							"company_cd, " +
							"office_cd, " +
							"sal_term_id, " +
							"sales_no, " +
							"sal_group_no, " +
							"sal_ha_user_id, " +
							"sal_ha_user_name, " +
							"sal_kaiin_no, " +
							"MAX(sal_sales_date) AS sales_date, " +
							"SUM(sal_total) AS sal_total, " +
							"row_number() OVER(PARTITION BY office_cd, sal_kaiin_no ORDER BY sal_sales_date DESC) AS rownum " +
						"FROM " +
							"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
							"/*IF under9 == false*/sales              /*END*/" +
						"WHERE " +
							"company_cd = /*companyCd*/ " +
						"/*IF salKaiinNoList != null && salKaiinNoList.size() > 0*/ " +
						"AND sal_kaiin_no IN /*salKaiinNoList*/('a') " +
						"--ELSE " +
						"AND sal_kaiin_no IN ('') " +
						"/*END*/ " +
						"AND sal_returned_flg = '0' " +
						"GROUP BY " +
							"company_cd, " +
							"office_cd, " +
							"sal_term_id, " +
							"sales_no, " +
							"sal_group_no, " +
							"sal_ha_user_id, " +
							"sal_ha_user_name, " +
							"sal_kaiin_no " +
						"ORDER BY " +
							"sal_kaiin_no, " +
							"sales_date DESC " +
					") sal " +
				"LEFT JOIN " +
					"hansoku_user hu " +
				"ON  hu.company_cd = /*companyCd*/ " +
				"AND hu.ha_user_id = sal.sal_ha_user_id " +
				"WHERE " +
					"sal.rownum <= 2 " +
				"ORDER BY " +
					"sal.sal_kaiin_no, " +
					"sal.office_cd, " +
					"sal.rownum " +
				") " +
			"SELECT " +
				"sal12.company_cd, " +
				"sal12.office_cd, " +
				"sal12.sal_term_id, " +
				"sal12.sales_no, " +
				"sal12.sales_date AS sal_sales_date, " +
				"sal12.sal_group_no, " +
				"sal12.sal_ha_user_id, " +
				"sal12.sal_ha_user_name, " +
				"sal12.sal_kaiin_no, " +
//				"kya.kokyaku_cd, " +	// デバッグ用
				"sal12.sales_date, " +
				"sal12.sal_total, " +
				"sal12.rownum " +
			"FROM " +
				"sal_1_2 sal12 " +
//			"LEFT OUTER JOIN " +	// INNER JOINだと削除された顧客の会計行が出力されない
//				"kokyaku kya " +
//			"ON  kya.company_cd = sal12.company_cd " +
//			"AND kya.kya_kaiin_no = sal12.sal_kaiin_no " +
			"WHERE " +
				"NOT EXISTS( " +
					"SELECT " +
						"1 " +
					"FROM " +
						"sal_1_2 s " +
					"WHERE " +
						"s.sal_kaiin_no = sal12.sal_kaiin_no " +
					"AND s.office_cd = sal12.office_cd " +
					"AND s.rownum > sal12.rownum " +
				") " +
			"ORDER BY " +
				"sal12.sal_kaiin_no, " +
				"sal12.office_cd "
			)
	@Arguments( { "companyCd", "salKaiinNoList", "under9" })
	public List<SalesDto> selectOnePreviousSales2( Integer companyCd, List<String> salKaiinNoList, boolean under9 );

	/**
	 * 休日に売上があるかチェック
	 * @author shimajiri;2010/12/09
	 * @param companyCd
	 * @param holiday
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT count(1) " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ /*END*/" +
			"/*IF under9 == false*/FROM sales              /*END*/" +
			"WHERE company_cd = /*companyCd*/ " +
			"AND sal_open_date = /*holiday*/ " +
			"/*IF officeCd!=null*/AND office_cd = /*officeCd*/ /*END*/ "
	)
	@Arguments({"companyCd","holiday","officeCd","under9"})
	public Integer selectHolidaySales(Integer companyCd,Date holiday,Integer officeCd,boolean under9);

	/**
	 * 返品の売上を取得する
	 * @author shirokawa
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_returned_office_cd = /*salReturnedOfficeCd*/ " +
				"AND sal_returned_term_id = /*salReturnedTermId*/ " +
				"AND sal_returned_resheet_no = /*salReturnedResheetNo*/ "
			)
	@Arguments( { "companyCd", "salReturnedOfficeCd", "salReturnedTermId", "salReturnedResheetNo", "under9" })
	public List<SalesDto> selectReturnedSales(Integer companyCd, Integer salReturnedOfficeCd, String salReturnedTermId, Integer salReturnedResheetNo, boolean under9);

	/**
	 * ポイント付与済みで会員番号が入っていない売上を取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sal.* " +
			"FROM " +
				"point_add pa " +
			"INNER JOIN " +
				"sales sal " +
			"ON " +
				"pa.company_cd = sal.company_cd " +
				"AND pa.office_cd = sal.office_cd " +
				"AND pa.term_id = sal.sal_term_id " +
				"AND pa.sales_no = sal.sales_no " +
			"WHERE " +
				"pa.add_flag " +
				"AND sal.sal_kaiin_no IS NULL " +
				"/*IF companyCd != null*/pa.company_cd = /*companyCd*/ /*END*/"
	)
	@Arguments({ "companyCd" })
	public List<SalesDto> selectPointAddKaiinNoNULL(Integer companyCd);

	/**
	 * 顧客の最後の売上日時を取得する
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MAX(sal_sales_date) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
				"/*IF under9 == false*/sales              /*END*/" +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_kaiin_no = /*kaiinNo*/ " +
				"/*IF salSalesDate != null*/ AND /*salSalesDate*/ <= sal_sales_date /*END*/ "
			)
	@Arguments({ "companyCd" , "kaiinNo" , "salSalesDate" , "under9" })
	public Timestamp selectLastSalesTimestamp(Integer companyCd,String kaiinNo,Timestamp salSalesDate,boolean under9);

	/**
	 * 店舗グループの月間の最大または最小値取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param maxFlag	true:最大値  false:最小値
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ sal /*END*/" +
				"/*IF under9 == false*/sales              sal /*END*/" +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"/*IF startDate != null*/AND to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') <= tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "')/*END*/ " +
				"/*IF endDate != null*/AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') >= tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "')/*END*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND sal.office_cd = tgm.office_cd " +
				") " +
			"GROUP BY " +
				"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') " +
			"ORDER BY " +
				"SUM(sal.sal_total) /*IF maxFlag*/DESC--ELSEASC/*END*/, " +
				"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') ASC " +
			"LIMIT 1 " +
			"OFFSET 0 "
			)
	@Arguments({ "companyCd", "tenpoGroupNo", "maxFlag", "startDate", "endDate", "under9" })
	public String selectMonthlyMaxMin(Integer companyCd,Integer tenpoGroupNo,boolean maxFlag,Timestamp startDate,Timestamp endDate,boolean under9);

	/**
	 * 店舗グループの日の最大または最小値取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param maxFlag	true:最大値  false:最小値
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	@Sql(
			"SELECT " +
				"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ sal /*END*/" +
				"/*IF under9 == false*/sales              sal /*END*/" +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"/*IF startDate != null*/AND to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') <= tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')/*END*/ " +
				"/*IF endDate != null*/AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')/*END*/ " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND sal.office_cd = tgm.office_cd " +
				") " +
			"GROUP BY " +
				"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
			"ORDER BY " +
				"SUM(sal.sal_total) /*IF maxFlag*/DESC--ELSEASC/*END*/, " +
				"tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "') ASC " +
			"LIMIT 1 " +
			"OFFSET 0 "
			)
	@Arguments({ "companyCd", "tenpoGroupNo", "maxFlag", "startDate", "endDate", "under9" })
	public String selectDailyMaxMin(Integer companyCd,Integer tenpoGroupNo,boolean maxFlag,Timestamp startDate,Timestamp endDate,boolean under9);

	/**
	 * 店舗グループの月の売上を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"SUM(sal.sal_total) " +
			"FROM " +
				"/*IF under9 ==  true*/sales/*companyCd*/ sal /*END*/" +
				"/*IF under9 == false*/sales              sal /*END*/" +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"AND to_char(cast(/*openDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') = to_char(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') " +
			"AND EXISTS( " +
				"SELECT " +
					"* " +
				"FROM " +
					"tenpo_group_mapping tgm " +
				"WHERE " +
					"tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND sal.office_cd = tgm.office_cd " +
			") "
			)
	@Arguments({ "companyCd", "tenpoGroupNo", "openDate", "under9" })
	public Long selectMonthTotalSum(Integer companyCd,Integer tenpoGroupNo,Timestamp openDate,boolean under9);

	/**
	 * 予約のある売上データから顧客の担当者取得
	 * @param companyCd
	 * @param kokyakuNo
	 * @param nowTantouId
	 * @return
	 */
	@Sql(
			"SELECT " +
			" * " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ as s /*END*/" +
			"/*IF under9 == false*/FROM sales              as s /*END*/" +
			"WHERE s.company_cd = /*companyCd*/ " +
			"AND s.sal_kaiin_no = /*kokyakuNo*/ " +
			"AND s.sal_ha_user_id is not null " +
			"and exists ( " +
			"select 1 from reservation r " +
			"where " +
			"r.company_cd = s.company_cd " +
			"and r.sal_office_cd = s.office_cd " +
			"and r.sal_term_id = s.sal_term_id " +
			"and r.sales_no = s.sales_no " +
			") " +
			"ORDER BY s.sal_sales_date desc limit 1"
			)
	@Arguments({ "companyCd", "kokyakuNo", "under9" })
	public SalesDto selectTantouToSale(Integer companyCd, String kokyakuNo, boolean under9);

	@Sql(" SELECT " +
			"   s.company_cd AS company_cd " +
			"  ,s.office_cd AS office_cd " +
			"  ,s.sal_term_id AS sal_term_id " +
			"  ,s.sales_no AS sales_no " +
			"  ,s.sal_sales_date AS sal_sales_date " +
			"  ,s.sal_open_date AS sal_open_date " +
			"  ,s.reg_date AS reg_date " +
			"  ,s.sal_sale_proceeds AS sal_sale_proceeds " +
			"  ,s.sal_memo AS sal_memo " +
			"  ,s.reg_date AS reg_date " +
			"  ,s.sal_sale_flg AS sal_sale_flg " +
			"  ,huop.ha_user_name AS sal_ha_user_name " +
			"  ,COALESCE(o.of_s_name, oop.of_name) AS of_name " +
			"  ,charge_his.used_charge_price AS used_charge_price " +
			"  ,CASE WHEN s.sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
				"THEN (SELECT MIN(s2.sales_no) " +
						"FROM sales s2 " +
						"WHERE s2.company_cd = /*companyCd*/ " +
						"AND s.company_cd = s2.company_cd " +
						"AND s.office_cd = s2.office_cd " +
						"AND s.sal_term_id = s2.sal_term_id " +
						"AND s.sal_group_no = s2.sal_group_no ) " +
				"ELSE null " +
				"END AS sal_group_sales_no " +
			"/*IF under9 ==  true*/ FROM sales/*companyCd*/ s /*END*/" +
			"/*IF under9 == false*/ FROM sales              s /*END*/" +

			// 販売担当者の名称
			" LEFT OUTER JOIN hansoku_user_of_period huop " +
			" ON huop.company_cd = /*companyCd*/ " +
			" AND s.company_cd = huop.company_cd " +
			" AND s.sal_ha_user_id = huop.ha_user_id " +
			" AND s.sal_sales_date >= huop.op_start_date  " +
			" AND s.sal_sales_date < huop.op_end_date " +

			// 店舗名称
			" LEFT OUTER JOIN office_of_period oop " +
			" ON oop.company_cd = /*companyCd*/ " +
			" AND s.company_cd = oop.company_cd " +
			" AND s.office_cd = oop.office_cd " +
			" AND tochar(oop.op_start_date, 'yyyymmdd') <= tochar(s.upd_date, 'yyyymmdd') " +
			" AND tochar(oop.op_end_date, 'yyyymmdd') > tochar(s.upd_date, 'yyyymmdd') " +
			" LEFT OUTER JOIN office o ON "+
			"   oop.company_cd = o.company_cd " +
			"  AND oop.office_cd = o.office_cd " +

			// チケット使用金額
			" LEFT OUTER JOIN " +
			" ( " +
			"   SELECT " +
			"      company_cd " +
			"     ,office_cd " +
			"     ,term_id " +
			"     ,sales_no " +
			"     ,SUM(used_price) AS used_charge_price " +
			"   FROM " +
			"     sales_charge_tickets_used_history " +
//			"   WHERE " +
//			"     kaiin_no = /*salKaiinNo*/ " +
			"   GROUP BY company_cd, office_cd, term_id, sales_no " +
			" ) charge_his " +
			" ON charge_his.company_cd = /*companyCd*/ " +
			" AND s.company_cd = charge_his.company_cd " +
			" AND s.office_cd = charge_his.office_cd " +
			" AND s.sal_term_id = charge_his.term_id " +
			" AND s.sales_no = charge_his.sales_no " +

			" WHERE s.company_cd = /*companyCd*/ " +
			" AND s.sal_kaiin_no = /*salKaiinNo*/ " +
			" AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +

			// 明細か使用済チケットがある売上のみ表示する
			" AND (EXISTS ( " +
				"SELECT 1 " +
				"/*IF under9 ==  true*/ FROM sales_details/*companyCd*/ sd /*END*/" +
				"/*IF under9 == false*/ FROM sales_details              sd /*END*/" +
				"WHERE sd.company_cd = /*companyCd*/ " +
				"AND s.company_cd = sd.company_cd " +
				"AND s.office_cd = sd.office_cd " +
				"AND s.sal_term_id = sd.sad_term_id " +
				"AND s.sales_no = sd.sales_no " +
				"AND s.sales_no = sd.sales_no ) " +
			" OR EXISTS (" +
				"SELECT 1 " +
				"FROM sales_course_tickets sct " +

				"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = /*companyCd*/ " +
				"AND sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +

				"WHERE sct.company_cd = /*companyCd*/ " +
				"AND sct.delete_flag = false " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +
				"AND sctd.used_office_cd IS NOT NULL " +
				"AND s.company_cd = sctd.company_cd " +
				"AND s.office_cd = sctd.used_office_cd " +
				"AND s.sal_term_id = sctd.used_term_id " +
				"AND s.sales_no = sctd.used_sales_no ) " +
			") " +

			// 売上日時 昇順
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY s.sal_sales_date ASC, s.reg_date ASC/*END*/ " +
			// 売上日時 降順
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY s.sal_sales_date DESC, s.reg_date DESC/*END*/ " +

			// 営業日 昇順
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OPEN_DATE_ASC*/ORDER BY s.sal_open_date ASC, s.reg_date ASC/*END*/ " +
			// 営業日 降順
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OPEN_DATE_DESC*/ORDER BY s.sal_open_date DESC, s.reg_date DESC/*END*/ " +

			// 件数制限が指定されているときは取得件数を制限する
			"/*IF limit!=0*/OFFSET /*offset*/0 LIMIT /*limit*/10/*END*/ ")
	@Arguments( { "companyCd", "salKaiinNo", "sortType", "offset", "limit", "under9" })
	public List<SalesDto> selectListBySalKaiinNo(Integer companyCd, String salKaiinNo, String sortType, int offset, int limit, boolean under9);

	/**
	 * 会員Noで売上件数取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(
//			"SELECT COUNT(1) " +
//			  "FROM sales/*companyCd*/ s " +
//			  //売上明細
//			  "LEFT JOIN (" +
//			  	"SELECT company_cd, office_cd, sad_term_id, sales_no, COUNT(1) AS sd_cnt " +
//			  	"FROM sales_details/*companyCd*/ sd " +
//			  	"WHERE company_cd = /*companyCd*/ " +
//			  	"GROUP BY company_cd, office_cd, sad_term_id, sales_no " +
//			  ") sd " +
//			  "ON s.company_cd = sd.company_cd " +
//			  "AND s.office_cd = sd.office_cd " +
//			  "AND s.sal_term_id = sd.sad_term_id " +
//			  "AND s.sales_no = sd.sales_no " +
//
//			  //販売済みコースチケット
//			  "LEFT JOIN (" +
//			  	"SELECT sctd.company_cd, sctd.used_office_cd, sctd.used_term_id, sctd.used_sales_no, COUNT(1) AS sctd_cnt " +
//			  	"FROM sales_course_tickets sct " +
//			  	"INNER JOIN sales_course_tickets_details sctd  " +
//			  	"ON sct.company_cd = sctd.company_cd " +
//			  	"AND sct.office_cd = sctd.office_cd " +
//			  	"AND sct.term_id = sctd.term_id " +
//			  	"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
//			  	"WHERE sct.company_cd = /*companyCd*/ " +
//			  	"AND sct.delete_flag = false " +
//			  	"AND sctd.used_kbn = '1' " +
//			  	"AND sctd.used_office_cd IS NOT NULL " +
//			  	"GROUP BY sctd.company_cd, sctd.used_office_cd, sctd.used_term_id, sctd.used_sales_no " +
//			  ") sctd " +
//			  "ON s.company_cd = sctd.company_cd " +
//			  "AND s.office_cd = sctd.used_office_cd " +
//			  "AND s.sal_term_id = sctd.used_term_id " +
//			  "AND s.sales_no = sctd.used_sales_no " +
//
//			  "WHERE s.company_cd = /*companyCd*/ " +
//			   "AND s.sal_kaiin_no = /*kyaKaiinNo*/ " +
//			   "AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
//			   "AND (sd.sd_cnt > 0 OR sctd.sctd_cnt > 0) "

			// ▼性能改善版▼ cost=644864.07..644864.08 -> cost=167.59..168.21
			// 該当する会員Noの売上に言及(sal:sales)
			"WITH sal(company_cd, office_cd, term_id, sales_no) AS ("+
			"SELECT company_cd, office_cd, sal_term_id AS term_id, sales_no " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ /*END*/"+
			"/*IF under9 == false*/FROM sales              /*END*/"+
			"WHERE company_cd = /*companyCd*/ AND sal_kaiin_no = /*kyaKaiinNo*/ " +
			"AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "')" + // 返品伝票区分：0(購入データ)

			// 該当する会員Noの売上明細の件数取得(sad:sal+sales_details)
			", sad AS (" +
			"SELECT sd.company_cd, sd.office_cd, sd.sad_term_id AS term_id, sd.sales_no, COUNT(1) AS sd_cnt " +
			"/*IF under9 ==  true*/FROM sal JOIN sales_details/*companyCd*/ sd /*END*/" +
			"/*IF under9 == false*/FROM sal JOIN sales_details              sd /*END*/" +
			"ON sal.company_cd = sd.company_cd " +
			"AND sal.office_cd = sd.office_cd " +
			"AND sal.term_id = sd.sad_term_id " +
			"AND sal.sales_no = sd.sales_no " +
			"GROUP BY sd.company_cd, sd.office_cd, sd.sad_term_id, sd.sales_no)" +

			// 該当する会員Noのコースチケット明細の件数取得(sct:sal+sales_course_tickets+sales_course_tickets_details)
			", sct AS (" +
			"SELECT sctd.company_cd, sctd.used_office_cd AS office_cd, sctd.used_term_id AS term_id, " +
			"sctd.used_sales_no AS sales_no, COUNT(1) AS sctd_cnt "+
			"FROM sal JOIN ("+
				"SELECT sctd.company_cd, sctd.used_office_cd, sctd.used_term_id, sctd.used_sales_no " +
				"FROM sales_course_tickets sct " +
				"INNER JOIN sales_course_tickets_details sctd " +
				"ON sct.company_cd = sctd.company_cd " +
				"AND sct.office_cd = sctd.office_cd " +
				"AND sct.term_id = sctd.term_id " +
				"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
				"WHERE sct.company_cd = /*companyCd*/ " +
				"AND sct.delete_flag = false " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " + // 利用済み区分：1(利用済み)
				"AND sctd.used_office_cd IS NOT NULL" +
			") sctd " +
			"ON sal.company_cd = sctd.company_cd " +
			"AND sal.office_cd = sctd.used_office_cd " +
			"AND sal.term_id = sctd.used_term_id " +
			"AND sal.sales_no = sctd.used_sales_no " +
			"GROUP BY sctd.company_cd, sctd.used_office_cd, sctd.used_term_id, sctd.used_sales_no)" +

			// 件数取得
			"SELECT COUNT(1) FROM sal " +
			"LEFT JOIN sad ON sad.company_cd = sal.company_cd AND sad.office_cd = sal.office_cd " +
			"AND sad.term_id = sal.term_id AND sad.sales_no = sal.sales_no " +
			"LEFT JOIN sct ON sct.company_cd = sal.company_cd AND sct.office_cd = sal.office_cd " +
			"AND sct.term_id = sal.term_id AND sct.sales_no = sal.sales_no " +
			"WHERE sad.sd_cnt > 0 OR sct.sctd_cnt > 0"
	)
	@Arguments( { "companyCd", "kyaKaiinNo", "under9" })
	public int selectCountByCompanyCdSalKaiinNo(Integer companyCd, String kyaKaiinNo, boolean under9);

	/**
	 * 売上合計の総計を取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(
			"SELECT SUM(s.sal_sale_proceeds) " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ s /*END*/" +
			"/*IF under9 == false*/FROM sales              s /*END*/" +
			 "WHERE s.company_cd = /*companyCd*/ " +
			   "AND s.sal_kaiin_no = /*kyaKaiinNo*/ " +
			   "AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "
	)
	@Arguments( { "companyCd", "kyaKaiinNo", "under9" })
	public BigDecimal selectTotalByCompanyCdSalKaiinNo(Integer companyCd, String kyaKaiinNo, boolean under9);

	/**
	 * 売上合計の総計を取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	@Sql(
			"SELECT office_cd " +
			"/*IF under9 ==  true*/FROM sales/*companyCd*/ /*END*/" +
			"/*IF under9 == false*/FROM sales              /*END*/" +
			 "WHERE company_cd = /*companyCd*/ " +
			   "AND sal_kaiin_no = /*kyaKaiinNo*/ " +
			   "AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
		  "ORDER BY sal_sales_date DESC " +
		 	"OFFSET 0 LIMIT 1"
	)
	@Arguments( { "companyCd", "kyaKaiinNo", "under9" })
	public Integer selectOfficeCdBySalKaiinNo(Integer companyCd, String kyaKaiinNo, boolean under9);

	/**
	 * 売上消費税移行対象データ取得
	 * @return
	 */
	@Sql(
			"SELECT " +
			"   company_cd " +
			" , office_cd " +
			" , sal_term_id " +
			" , sales_no " +
			" , sal_consumption_tax_rate " +
			" , sal_consumption_tax " +
			" , sal_sales_date " +
			"FROM ( " +
			"SELECT " +
			"   s.company_cd " +
			" , s.office_cd " +
			" , s.sal_term_id " +
			" , s.sales_no " +
			" , s.sal_consumption_tax_rate " +
			" , s.sal_consumption_tax " +
			" , s.sal_sales_date " +
			" , s.sal_open_date " +
			"FROM " +
			"/*IF under9 ==  true*/ sales/*companyCd*/ s /*END*/" +
			"/*IF under9 == false*/ sales              s /*END*/" +
			"INNER JOIN ( " +
			"    SELECT " +
			"       company_cd " +
			"      ,office_cd " +
			"      ,sad_term_id " +
			"      ,sales_no " +
			"    FROM " +
			"    ( " +
			"         SELECT     " +
			"            sad.company_cd " +
			"           ,sad.office_cd " +
			"           ,sad.sad_term_id " +
			"           ,sad.sales_no " +
			"           ,sad.sales_details_no " +
			"           ,sad.sad_sale_proceeds " +
			"           ,COALESCE(sdt.consumption_tax_price, 0) AS sad_tax_price " +
			"           ,COALESCE(sdt.consumption_tax, 0) AS sad_tax " +
			"         FROM " +
			"/*IF under9 ==  true*/ sales_details/*companyCd*/ sad /*END*/" +
			"/*IF under9 == false*/ sales_details              sad /*END*/" +
			"         LEFT OUTER JOIN sales_details_tax sdt ON " +
			"         sad.company_cd = sdt.company_cd " +
			"        AND sad.office_cd = sdt.office_cd " +
			"        AND sad.sad_term_id = sdt.term_id " +
			"        AND sad.sales_no = sdt.sales_no " +
			"        AND sad.sales_details_no = sdt.sales_details_no " +
			"    ) sadt " +
			"    WHERE " +
			"     NOT sadt.sad_sale_proceeds = (sadt.sad_tax_price + sadt.sad_tax) " +
			"    GROUP BY " +
			"       company_cd " +
			"      ,office_cd " +
			"      ,sad_term_id " +
			"      ,sales_no " +
			"  ) sad " +
			"ON " +
			"  s.company_cd = sad.company_cd " +
			"AND s.office_cd = sad.office_cd " +
			"AND s.sal_term_id = sad.sad_term_id " +
			"AND s.sales_no = sad.sales_no " +
			") s " +
			"WHERE" +
			" s.company_cd = /*companyCd*/ " +
			"/*IF officeCd != null*/ AND s.office_cd = /*officeCd*/ /*END*/" +
			"/*IF startOpenDate != null*/ AND s.sal_open_date >= /*startOpenDate*/ /*END*/" +
			"/*IF endOpenDate != null*/ AND s.sal_open_date <= /*endOpenDate*/ /*END*/" +
			" " +
			"UNION " +
			" " +
			"SELECT " +
			"   company_cd " +
			" , office_cd " +
			" , sal_term_id " +
			" , sales_no " +
			" , sal_consumption_tax_rate " +
			" , sal_consumption_tax " +
			" , sal_sales_date " +
			"FROM " +
			"/*IF under9 ==  true*/ sales/*companyCd*/ s /*END*/" +
			"/*IF under9 == false*/ sales              s /*END*/" +
			"WHERE " +
			" NOT EXISTS ( " +
			"   SELECT 'X' FROM sales_details_tax sdt " +
			"   WHERE " +
			"     s.company_cd = sdt.company_cd " +
			"     AND s.office_cd = sdt.office_cd " +
			"     AND s.sal_term_id = sdt.term_id " +
			"     AND s.sales_no = sdt.sales_no " +
			" ) " +
			" AND s.company_cd = /*companyCd*/ " +
			"/*IF officeCd != null*/ AND s.office_cd = /*officeCd*/ /*END*/" +
			"/*IF startOpenDate != null*/ AND s.sal_open_date >= /*startOpenDate*/ /*END*/" +
			"/*IF endOpenDate != null*/ AND s.sal_open_date <= /*endOpenDate*/ /*END*/" +
			"ORDER BY  " +
			"   company_cd " +
			" , office_cd " +
			" , sal_term_id " +
			" , sales_no"
	)
	@Arguments( { "companyCd", "officeCd", "startOpenDate", "endOpenDate", "under9" })
	public List<SalesDto> selectListForSalesTaxMigration(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate, boolean under9);

	/**
	 * 売上消費税のない売上リストを取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(" SELECT " +
		"    s.company_cd  " +
		"   ,s.office_cd " +
		"   ,s.sal_term_id " +
		"   ,s.sales_no " +
		"   ,s.sal_consumption_tax " +
		"   ,s.sal_sale_proceeds " +
		"   ,s.sal_sale_proceeds_cash " +
		"   ,s.sal_sale_proceeds_credit " +
		"   ,s.sal_sale_proceeds_ticket " +
		"   ,s.sal_sale_proceeds_receivable " +
		" FROM " +
		"/*IF under9 ==  true*/ sales/*companyCd*/ s /*END*/" +
		"/*IF under9 == false*/ sales              s /*END*/" +
		" INNER JOIN sales_tax st ON " +
		"  s.company_cd = st.company_cd " +
		" AND s.office_cd = st.office_cd " +
		" AND s.sal_term_id = st.term_id " +
		" AND s.sales_no = st.sales_no " +
		" WHERE " +
		"  NOT s.sal_consumption_tax = (st.cash_consumption_tax + st.credit_consumption_tax + st.ticket_consumption_tax + st.receivable_consumption_tax) " +
		" AND s.company_cd = /*companyCd*/ " +
		"/*IF officeCd != null*/ AND s.office_cd = /*officeCd*/ /*END*/" +
		"/*IF startOpenDate != null*/ AND s.sal_open_date >= /*startOpenDate*/ /*END*/" +
		"/*IF endOpenDate != null*/ AND s.sal_open_date <= /*endOpenDate*/ /*END*/" +
		"   " +
		" UNION " +
		"  " +
		" SELECT " +
		"    s.company_cd  " +
		"   ,s.office_cd " +
		"   ,s.sal_term_id " +
		"   ,s.sales_no " +
		"   ,s.sal_consumption_tax " +
		"   ,s.sal_sale_proceeds " +
		"   ,s.sal_sale_proceeds_cash " +
		"   ,s.sal_sale_proceeds_credit " +
		"   ,s.sal_sale_proceeds_ticket " +
		"   ,s.sal_sale_proceeds_receivable " +
		" FROM " +
		"/*IF under9 ==  true*/ sales/*companyCd*/ s /*END*/" +
		"/*IF under9 == false*/ sales              s /*END*/" +
		" WHERE " +
		"  NOT EXISTS ( " +
		"  	SELECT 'X' FROM sales_tax st " +
		" 	WHERE " +
		" 	   s.company_cd = st.company_cd " +
		" 	AND s.office_cd = st.office_cd " +
		" 	AND s.sal_term_id = st.term_id " +
		" 	AND s.sales_no = st.sales_no " +
		"  ) " +
		"  AND s.company_cd = /*companyCd*/" +
		"/*IF officeCd != null*/ AND s.office_cd = /*officeCd*/ /*END*/" +
		"/*IF startOpenDate != null*/ AND s.sal_open_date >= /*startOpenDate*/ /*END*/" +
		"/*IF endOpenDate != null*/ AND s.sal_open_date <= /*endOpenDate*/ /*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "startOpenDate", "endOpenDate", "under9" })
	public List<SalesDto> selectListNotExistSalesTax(Integer companyCd, Integer officeCd, Date startOpenDate, Date endOpenDate, boolean under9);

	/**
	 * レシート番号から消費税率取得
	 */
	@Sql(
		"select sal_consumption_tax_rate " +
		"/*IF under9 ==  true*/from sales/*company_cd*/ /*END*/" +
		"/*IF under9 == false*/from sales               /*END*/" +
		"where company_cd = /*company_cd*/ " +
		"and office_cd = /*office_cd*/ " +
		"and sal_term_id = /*sal_term_id*/ " +
		"and sales_no = /*sales_no*/ "
	)
	@Arguments( { "company_cd", "office_cd", "sal_term_id", "sales_no", "under9" })
	public Integer getConsumputionTaxRateBySalesNo(Integer companyCd, Integer officeCd, String salTermId, Integer salesNo, boolean under9);

	/**
	 * 売上データシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('sales_sales_no_seq') AS SEQ")
	public Integer getCurrvalSalesNoSeq();

	/**
	 * 売上データ次のシーケンス取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('sales_sales_no_seq') AS SEQ")
	public Integer getNextvalSalesNoSeq();

	/**
	 * 登録
	 * @param sales
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("salesNo")
	public int insert(SalesDto sales);

	/**
	 * 登録（インポート用）
	 * @param sales
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insertNoProperty(SalesDto sales);


	/**
	 * 更新
	 * @param sales
	 * @return
	 */
	public int update(SalesDto sales);

	/**
	 *
	 * @return
	 */
	@Sql(
			"UPDATE " +
			" sales " +
			"SET " +
			" sal_kaiin_no = /*kaiinNo*/ " +
			"WHERE " +
			" company_cd = /*companyCd*/ " +
			"AND " +
			" office_cd = /*officeCd*/ " +
			"AND " +
			" sal_term_id = /*termId*/ " +
			"AND " +
			" sales_no = /*salesNo*/ "
	)
	@Arguments( { "kaiinNo","companyCd","officeCd","termId","salesNo" })
	public int updateKaiinNo(String kaiinNo,Integer companyCd,Integer officeCd,String termId,Integer salesNo);

	/**
	 * 売上動向集計処理対象売上日時
	 * @return
	 */
	@Sql(
        "select " +
        "max(upd_date) " +
        "from " +
        "sales " +
        "where " +
		"company_cd = /*companyCd*/ " +

		"/*IF from_date != null*/and tochar(sal_open_date, 'yyyymmdd') >= /*from_date*//*END*/ " +

		"and office_cd = /*officeCd*/ " +
        "and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false)"
	)
	@Arguments( { "companyCd", "officeCd", "from_date" })
	public Timestamp getNoCommitSalesTrendMaxUpdDate(Integer companyCd, Integer officeCd, String from_date);

	/**
	 * 売上動向集計済みフラグを更新
	 * @return
	 */
	@Sql(
        "update sales " +
        "set sal_sales_trend_total_flg = true " +
        "where " +
		"company_cd = /*companyCd*/ " +
		"and office_cd = /*officeCd*/ " +
        "and to_char(upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +

		"/*IF from_date != null*/and tochar(sal_open_date, 'yyyymmdd') >= /*from_date*//*END*/ " +

        "and (sal_sales_trend_total_flg is null or sal_sales_trend_total_flg = false)"
		)
	@Arguments( { "targetDateStr", "companyCd", "officeCd", "from_date" })
	public int updateSalesTrendTotalFlg(String targetDateStr, Integer companyCd, Integer officeCd, String from_date);

	/**
	 * 削除
	 * @param sales
	 * @return
	 */
	public int delete(SalesDto sales);

	/**
	 * 合算会計の「別に会計」したレコードの売上動向集計済みフラグを「false」にします。
	 * @return
	 */
	@Sql(
		"UPDATE sales s " +
			"SET sal_sales_trend_total_flg = false " +
		"WHERE EXISTS ( " +
			"SELECT 1 FROM ( " +
				"SELECT company_cd, office_cd, sal_open_date " +
				"FROM sales_combine_base " +
				"WHERE sal_sales_trend_total_flg = false " +
				"GROUP BY company_cd, office_cd, sal_open_date) scb " +
			"WHERE s.company_cd = scb.company_cd " +
			"AND s.office_cd = scb.office_cd " +
			"AND s.sal_open_date = scb.sal_open_date); "
		)
	public int updateSalesTrendTotalFlgCancel();

	/**
	 * 合算会計の「別に会計」したレコードの売上動向集計済みフラグを「false」にします。
	 * (#1976 バッチ用 処理対象を日付で制限)
	 * @return
	 */
	@Sql(
		"UPDATE sales s " +
			"SET sal_sales_trend_total_flg = false " +
		"WHERE " +
		"/*IF from_date != null*/to_char(s.sal_open_date, 'yyyymmdd') >= /*from_date*/ and /*END*/ " +
		"EXISTS ( " +
			"SELECT 1 FROM ( " +
				"SELECT company_cd, office_cd, sal_open_date " +
				"FROM sales_combine_base " +
				"WHERE " +
				"/*IF from_date != null*/to_char(sal_open_date, 'yyyymmdd') >= /*from_date*/ and /*END*/ " +
				"sal_sales_trend_total_flg = false " +
				"GROUP BY company_cd, office_cd, sal_open_date) scb " +
			"WHERE s.company_cd = scb.company_cd " +
			"AND s.office_cd = scb.office_cd " +
			"AND s.sal_open_date = scb.sal_open_date); "
		)
	@Arguments( { "from_date" })
	public int updateSalesTrendTotalFlgCancelForBatch(String from_date);

	/**
	 * メモを更新する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param memo
	 * @param userId
	 * @return
	 */
	@Sql(" UPDATE sales SET " +
			"     sal_memo = /*memo*/  " +
			"   , upd_user = /*userId*/ " +
			"   , upd_date = CURRENT_TIMESTAMP " +
			" WHERE " +
			"     company_cd = /*companyCd*/ " +
			"   AND office_cd = /*officeCd*/ " +
			"   AND sal_term_id = /*termId*/ " +
			"   AND sales_no = /*salesNo*/ " +
			"   AND COALESCE(sal_memo,'') != COALESCE(/*memo*/,'') ")// 変更時のみ更新
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "memo", "userId" })
	public Integer updateSalesMemo(
			Integer companyCd
			, Integer officeCd
			, String termId
			, Integer salesNo
			, String memo
			, String userId);

	/**
	 * 売掛入金対象のある売上担当者を取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   s.sal_ha_user_id " +
			"  ,s.sal_ha_user_name " +
			" FROM " +
			"  hire_purchase hp " +
			" INNER JOIN sales s ON " +
			"  hp.company_cd = s.company_cd " +
			" AND hp.office_cd = s.office_cd " +
			" AND hp.term_id = s.sal_term_id " +
			" AND hp.sales_no = s.sales_no " +
			" WHERE " +
			"  hp.company_cd = /*companyCd*/ " +
			" AND hp.receivable_completed_flg = false " +
			" GROUP BY " +
			"   s.sal_ha_user_id " +
			"  ,s.sal_ha_user_name ")
	@Arguments( { "companyCd" })
	public List<SalesDto> selectListByHirePurchase(Integer companyCd);

	/**
	 * 主キーによる検索（売上仕様変更：主キー）
	 * @param companyCd
	 * @param officeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   company_cd " +
			" , office_cd " +
			" , sal_term_id " +
			" , sales_no " +
			" , sal_discount_all " +
			" FROM " +
			"   sales " +
			" WHERE " +
			"   company_cd  = /*companyCd*/ " +
			" AND " +
			"   office_cd   = /*officeCd*/ " +
			" AND " +
			"   sal_term_id = /*salTermId*/ " +
			" AND " +
			"   sales_no    = /*salesNo*/" )
	@Arguments( { "companyCd", "officeCd", "salTermId", "salesNo" })
	public SalesDto selectByIdForReservation(Integer companyCd, Integer officeCd, String salTermId, Integer salesNo);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE TEMPORARY TABLE data_archive_sales AS " +
			"SELECT company_cd, office_cd, sal_term_id AS term_id, sales_no, sal_kaiin_no AS kaiin_no " +
			"FROM sales " +
			"JOIN(" +
				"SELECT company_cd, CASE WHEN param_value IS NULL THEN " +
					"(CURRENT_DATE + CAST('-3 months' AS INTERVAL)) " +
				"ELSE " +
					"(CURRENT_DATE + CAST((param_value * -1) || ' months' AS INTERVAL)) " +
				"END AS target_date " +
				"FROM company c " +
				"LEFT JOIN(" +
					"SELECT company_cd, param_value::int4 AS param_value " +
					"FROM c_param_mast WHERE param_cd='pos.data_archive.months'" +
				")p USING(company_cd) " +
			")p USING(company_cd) " +
			"LEFT JOIN(" +
				"SELECT DISTINCT company_cd, office_cd, sal_term_id AS sal_term_id, sales_no FROM sales JOIN(" +
					// 売掛残が残ってる売上データ
					"SELECT company_cd, office_cd, term_id AS sal_term_id, sales_no FROM hire_purchase " +
					"WHERE (NOT delete_flg) AND (NOT receivable_completed_flg) UNION " +
					// 使用できる(期限切れはチェックせず)コースチケット購入の売上データ
					"SELECT company_cd, office_cd, term_id AS sal_term_id, sales_no FROM sales_course_tickets " +
					"WHERE (NOT delete_flag) AND sales_no != 0 UNION " +
					// 使用できる(期限切れはチェックせず)チャージチケット購入の売上データ
					"SELECT sct.company_cd, sct.office_cd, sct.term_id AS sal_term_id, scd.sales_no FROM sales_charge_tickets sct " +
						"LEFT JOIN sales_charge_tickets_history scd USING(company_cd, office_cd, term_id, sales_charge_tickets_no) " +
					"WHERE (NOT sct.delete_flag) AND scd.sales_no != 0 UNION " +
					// 使用できる(期限切れはチェックせず)チャージチケット利用の売上データ
					"SELECT sct.company_cd, sct.office_cd, sct.term_id AS sal_term_id, scd.sales_no FROM sales_charge_tickets sct " +
						"LEFT JOIN sales_charge_tickets_used_history scd USING(company_cd, office_cd, term_id, sales_charge_tickets_no) " +
					"WHERE (NOT sct.delete_flag) AND scd.sales_no != 0" +
				")t1 USING(company_cd, office_cd, sal_term_id, sales_no)" +
			")t2 USING(company_cd, office_cd, sal_term_id, sales_no) " +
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
		//	"AND sal_open_date <= (CURRENT_DATE + CAST('-3 months' AS INTERVAL)) " + // 3ヶ月以前を対象とする
			"AND sal_open_date <= p.target_date " +                                  // ↑パラメータ化
			"AND sync_key_date != '1900-01-01 00:00:00' AND sync_kbn != '9' " +      // 同期外や対処済みを除く
			"AND t2.company_cd IS NULL "                                             // 削除しない売上を除く
	)
	@Arguments({})
	public void createDataArchiveTemp();

	/**
	 * POS側データ削除（アーカイブ）自動化対象インデックス生成
	 *
	 * @return
	 */
	@Sql(
		"CREATE INDEX idx_data_archive_sales ON data_archive_sales(" +
			"company_cd, office_cd, term_id, sales_no, kaiin_no)"
	)
	@Arguments({})
	public void createDataArchiveIndex();

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.sal_term_id = tb2.term_id " +
			"AND tb1.sales_no = tb2.sales_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();

	/**
	 * 会員番号がnullのデータ件数を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"count(1) " +
			"FROM " +
				"sales s " +
			"WHERE " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.sal_kaiin_no IS NULL " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND s.office_cd = tgm.office_cd " +
				") " +
				"AND NOT sal_company_sales_flag ")
	@Arguments({"companyCd", "tenpoGroupNo"})
	public int selectKaiinNullSalesCount(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 会員番号がnullのデータを取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(	"SELECT " +
				"s.*, " +
				"oop.of_name, " +
				"huop.ha_user_name AS sal_reg_user_name, " +
				"COALESCE(( " +
					"SELECT " +
						"SUM(EXTRACT(EPOCH FROM CAST(ss.working_mins AS timestamp with time zone)) / 60) " +
					"FROM " +
						"sales_staff ss " +
					"WHERE " +
						"ss.company_cd = /*companyCd*/ " +
						"AND s.company_cd = ss.company_cd " +
						"AND s.office_cd = ss.office_cd " +
						"AND s.sal_term_id = ss.term_id " +
						"AND s.sales_no = ss.sales_no " +
				"), 0) AS working_mins " +
			"FROM " +
				"sales s " +
			"LEFT JOIN " +
				"office_of_period oop " +
			"ON " +
				"oop.company_cd = /*companyCd*/ " +
				"AND s.company_cd = oop.company_cd " +
				"AND s.office_cd = oop.office_cd " +
				"AND s.reg_date >= oop.op_start_date " +
				"AND s.reg_date < oop.op_end_date " +
			"LEFT JOIN " +
				"hansoku_user_of_period huop " +
			"ON " +
				"huop.company_cd = /*companyCd*/ " +
				"AND s.company_cd = huop.company_cd " +
				"AND s.reg_user = huop.ha_user_id " +
				"AND s.reg_date >= huop.op_start_date " +
				"AND s.reg_date < huop.op_end_date " +
			"WHERE " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.sal_kaiin_no IS NULL " +
				"AND EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND s.office_cd = tgm.office_cd " +
				") " +
				"AND NOT sal_company_sales_flag " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OPEN_DATE_ASC*/ORDER BY s.sal_open_date ASC, s.sal_sales_date ASC, s.office_cd ASC, s.sal_term_id ASC, s.sales_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_OPEN_DATE_DESC*/ORDER BY s.sal_open_date DESC, s.sal_sales_date DESC, s.office_cd DESC, s.sal_term_id DESC, s.sales_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_ASC*/ORDER BY s.sal_sales_date ASC, s.office_cd ASC, s.sal_term_id ASC, s.sales_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_DATE_DESC*/ORDER BY s.sal_sales_date DESC, s.office_cd DESC, s.sal_term_id DESC, s.sales_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_ASC*/ORDER BY s.office_cd ASC, s.sal_term_id ASC, s.sales_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_SALES_NO_DESC*/ORDER BY s.office_cd DESC, s.sal_term_id DESC, s.sales_no DESC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_ASC*/ORDER BY s.sal_kya_name ASC, s.sal_open_date ASC, s.sal_sales_date ASC, s.office_cd ASC, s.sal_term_id ASC, s.sales_no ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_KYANAME_DESC*/ORDER BY s.sal_kya_name DESC, s.sal_open_date DESC, s.sal_sales_date DESC, s.office_cd DESC, s.sal_term_id DESC, s.sales_no DESC/*END*/ " +
			"/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments({"companyCd", "tenpoGroupNo", "dispCntFrom", "dispCnt", "sortType"})
	public List<SalesDto> selectKaiinNullSales(Integer companyCd, Integer tenpoGroupNo, int dispCntFrom, int dispCnt, String sortType);

	/**
	 * 変更前の会員番号から会員番号を更新する
	 * @param companyCd
	 * @param fromSalKaiinNo
	 * @param toSalKaiinNo
	 * @param userId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"sales " +
			"SET " +
				"sal_kaiin_no = /*toSalKaiinNo*/ , " +
				"upd_user = /*userId*/ , " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND sal_kaiin_no = /*fromSalKaiinNo*/ ")
	@Arguments({"companyCd", "fromSalKaiinNo", "toSalKaiinNo", "userId"})
	public int updateSalKaiinNoBySalKaiinNo(Integer companyCd, String fromSalKaiinNo, String toSalKaiinNo, String userId);

	/**
	 * 期間売上テンポラリ作成 (sal_1day_temp) ... 1日分
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 */
	@Sql(	"CREATE TEMPORARY TABLE " +
				"sal_1day_temp AS " +
			"SELECT " +
				"* " +
			"FROM " +
				"sales " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND sal_open_date = /*openDate*/ ")
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public void create1DayTemp(Integer companyCd, Integer officeCd, Timestamp openDate);

	/**
	 * 期間売上テンポラリ削除 (sal_1day_temp) ... 1日分
	 *
	 */
	@Sql("DROP TABLE IF EXISTS sal_1day_temp ")
	public void delete1DayTemp();

	/**
	 * 前回の担当者を取得
	 * @param sales
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sal.company_cd, " +
				"sal.office_cd, " +
				"sal.sal_term_id, " +
				"sal.sales_no, " +
				"sal.sal_group_no, " +
				"COALESCE(hu.ha_user_id,sal.sal_ha_user_id) AS sal_ha_user_id, " +
				"COALESCE(hu.ha_user_name,sal.sal_ha_user_name) AS sal_ha_user_name, " +
				"sal_kaiin_no, " +
				"sal.sales_date, " +
				"sal.sal_total " +
			"FROM ( " +
				"SELECT " +
					"company_cd, " +
					"office_cd, " +
					"sal_term_id, " +
					"sales_no, " +
					"sal_group_no, " +
					"sal_ha_user_id, " +
					"sal_ha_user_name, " +
					"sal_kaiin_no, " +
					"MAX(sal_sales_date) AS sales_date, " +
					"SUM(sal_total) AS sal_total " +
				"FROM " +
					"/*IF under9 ==  true*/sales/*companyCd*/ /*END*/" +
					"/*IF under9 == false*/sales              /*END*/" +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND sal_kaiin_no = /*kaiinNo*/ " +
					"AND sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"GROUP BY " +
					"company_cd, " +
					"office_cd, " +
					"sal_term_id, " +
					"sales_no, " +
					"sal_group_no, " +
					"sal_ha_user_id, " +
					"sal_ha_user_name, " +
					"sal_kaiin_no " +
				"ORDER BY " +
					"sales_date DESC " +
				"LIMIT 1 " +
			") sal " +
			"LEFT JOIN " +
				"hansoku_user hu " +
			"ON " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hu.ha_user_id = sal.sal_ha_user_id " +
			"ORDER BY " +
				"sal.sales_date DESC "
			)
	@Arguments( { "companyCd", "officeCd", "kaiinNo", "under9" })
	public SalesDto selectLastStaff( Integer companyCd, Integer officeCd, String kaiinNo, boolean under9 );

	/**
	 * 前回来店日時
	 * @param sales
	 * @return
	 */
	@Sql(
			 "SELECT " +
			 "sa.company_cd, " +
			 "sa.office_cd, " +
			 "sa.sal_term_id, " +
			 "sa.sales_no, " +
			 "sal_sales_date, " +
			 "sal_kaiin_no " +
			 "/*IF under9 ==  true*/FROM sales/*companyCd*/ sa /*END*/" +
			 "/*IF under9 == false*/FROM sales              sa /*END*/" +
			 "WHERE sa.company_cd = /*companyCd*/ " +
			 "AND sa.office_cd = /*officeCd*/ " +
			 "AND sa.sal_kaiin_no = /*kaiinNo*/ " +
			 "AND sal_returned_flg = '0' " +
			 "ORDER BY sa.sal_sales_date DESC " +
			 "LIMIT 1 "
			)
	@Arguments( { "companyCd", "officeCd", "kaiinNo", "under9" })
	public SalesDto salesLastVisit( Integer companyCd, Integer officeCd, String kaiinNo, boolean under9 );

	/**
	 * 予約コードから会計取得
	 * @param comapnyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"s.* " +
			"FROM " +
				"reservation r " +
			"INNER JOIN " +
				"sales s " +
			"ON " +
				"s.company_cd = /*companyCd*/ " +
				"AND r.company_cd = s.company_cd " +
				"AND r.sal_office_cd = s.office_cd " +
				"AND r.sal_term_id = s.sal_term_id " +
				"AND r.sales_no = s.sales_no " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.term_id = /*termId*/ " +
				"AND r.reservation_cd = /*reservationCd*/ " +
				"AND r.completed_flag ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public SalesDto selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * レシート番号を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(
			"WITH grpno AS( " +
			"    SELECT " +
			"        s1.sal_group_no " +
			"    FROM " +
			"        sales s1 " +
			"    WHERE " +
			"        s1.company_cd = /*companyCd*/ " +
			"    AND s1.office_cd = /*officeCd*/ " +
			"    AND s1.sal_term_id = /*termId*/ " +
			"    AND s1.sales_no = /*salesNo*/ " +
			"    AND s1.sal_kumikyaku_payer_kaiin_no IS NOT NULL " +
			") " +
			"SELECT DISTINCT " +
			"    CASE " +
			"        WHEN s2.sal_kumikyaku_payer_kaiin_no IS NOT NULL THEN MIN(s2.sales_no) OVER(PARTITION BY s2.company_cd, s2.office_cd, s2.sal_term_id, s2.sal_group_no) " +
			"        ELSE s2.sales_no " +
			"    END " +
			"FROM " +
			"    sales s2 " +
			"WHERE " +
			"    s2.company_cd = /*companyCd*/ " +
			"AND s2.office_cd = /*officeCd*/ " +
			"AND s2.sal_term_id = /*termId*/ " +
			"AND CASE " +
			"        WHEN EXISTS( " +
			"            SELECT " +
			"                1 " +
			"            FROM " +
			"                grpno " +
			"        ) THEN s2.sal_group_no = ( " +
			"            SELECT " +
			"                sal_group_no " +
			"            FROM " +
			"                grpno " +
			"            LIMIT 1 " +
			"        ) " +
			"        ELSE s2.sales_no = /*salesNo*/ " +
			"    END "
			)
	@Arguments({"companyCd", "officeCd", "termId", "salesNo"})
	public Integer selectReceiptNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 売上ごとの前回来店を取得
	 * @return
	 */
	@Sql("SELECT " +
			"	last_s.company_cd, " +
			"	last_s.office_cd, " +
			"	last_s.sal_term_id, " +
			"	last_s.sales_no, " +
			"	last_s.sal_kaiin_no, " +
			"	last_s.sal_group_no, " +
//			"	last_s.sal_open_date," +
			"	last_s.last_open_date AS sal_open_date " +
			"FROM ( " +
			"	SELECT " +
			"		s.company_cd, " +
			"		s.office_cd, " +
			"		s.sal_term_id, " +
			"		s.sales_no, " +
			"		s.sal_kaiin_no, " +
			"		s.sal_open_date, " +
			"		s.sal_group_no, " +
			"		past_s.sal_open_date AS last_open_date, " +
			"		ROW_NUMBER() OVER(PARTITION BY past_s.office_cd, past_s.sal_kaiin_no, s.sales_no ORDER BY past_s.sal_open_date DESC,past_s.sal_sales_date DESC) as past_open_date_round_no " +
			"	FROM " +
			"		sales s " +
			"	LEFT JOIN " +
			"		(SELECT sa.* FROM sales sa" +
			"		LEFT JOIN sales return_s " +
			"		ON " +
			"		sa.company_cd = return_s.company_cd " +
			"		AND sa.office_cd = return_s.sal_returned_office_cd " +
			"		AND sa.sal_term_id  = return_s.sal_returned_term_id " +
			"		AND sa.sales_no = return_s.sal_returned_resheet_no " +
			"		WHERE " +
			"		sa.company_cd = /*companyCd*/ " +
			"		AND sa.sal_open_date <= /*endDate*/ " +
			"		AND sa.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
			"		AND return_s.company_cd is null " +
			"		AND sa.sal_returned_open_date is null " +
			"		) past_s " +
			"	ON " +
			"	s.company_cd = past_s.company_cd " +
			"	AND s.office_cd = past_s.office_cd " +
			"	AND s.sal_kaiin_no = past_s.sal_kaiin_no " +
			"	AND past_s.sal_open_date < s.sal_open_date " +
			"	LEFT JOIN " +
			"		tenpo_group_mapping tgm " +
			"	ON " +
			"	s.company_cd = tgm.company_cd " +
			"	AND s.office_cd = tgm.office_cd " +
			"	WHERE " +
			"	s.company_cd = /*companyCd*/ " +
			"	AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
			"	AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
//			"	/*IF salesNo != null*/AND s.sales_no = /*salesNo*//*END*/" +
			") last_s " +
			"WHERE " +
			"past_open_date_round_no <= 1 "
		)
	@Arguments( {"companyCd", "tenpoGroupNo", "startDate", "endDate", "salesNo"})
	public List<SalesDto> selectLastOpenDate(Integer companyCd, Integer tenpoGroupNo, Timestamp startDate, Timestamp endDate);
	
	/**
	 * 月額チケットを解約した場合の累計販売枚数です。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1)" +
				"FROM " +
					"sales " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND sal_term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public int salesCountSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
	
	/**
	 * 月額券を解約した場合の販売の削除。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "DELETE  " +
				"FROM " +
					"sales " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND sal_term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public int deleteSalesSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
}
