package jp.co.groony.hm.web.hmma.hmma021;

import java.util.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsMonthlySalesTotaleDto;
import jp.co.groony.hm.dto.SalesExpDto;

@S2Dao(bean=GoodsMonthlySalesTotaleDto.class)
public interface GoodsMonthlySalesTotaleExpDao {

	/**
	 * 売上集計の取得
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
		"select *, " +
		"case when (salCnt1 + salCnt2 + salCnt3) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3 " +
		"from " +
        "(select " +
        "gds_goods_group, " +
        "gds_goods_id as kbnCd, " +
        "gds_goods_name as kbnName, " +
        "gds_goods_name_kana, " +
		"/*IF cutGdsGoodsNameSize!=null */ " +
		"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds_goods_name ) " +
		"     THEN SUBSTR( gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
		"     ELSE COALESCE(gds_goods_name, '　') " +
		"END AS kbnCutNameDsp, " +
		"/*END*/" +
		"/*IF cutGdsGoodsNameSize==null */ " +
			"gds_goods_name as kbnCutNameDsp, " +
		"/*END*/" +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth1*/, /*schGoodsGroup*/) as salCnt1, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal1, " +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth2*/, /*schGoodsGroup*/) as salCnt2, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth2*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal2, " +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth3*/, /*schGoodsGroup*/) as salCnt3, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth3*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal3 " +
        "from " +
        "goods_of_period " +
        "where " +
        "company_cd = /*companyCd*/ " +
		"/*IF schGoodsGroup!=null && 0!=schGoodsGroup*/ " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
        "and to_char(op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD')) as slt " +
		"/*IF sortType02115 != null*/" +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
			"order by gds_goods_name_kana asc ,  kbnCd asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
			"order by gds_goods_name_kana desc , kbnCd desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
			"order by salCnt1 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
			"order by salCnt1 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
			"order by salTotal1 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
			"order by salTotal1 desc/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
			"order by salCnt2 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
			"order by salCnt2 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
			"order by salTotal2 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
			"order by salTotal2 desc/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
			"order by salCnt3 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
			"order by salCnt3 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
			"order by salTotal3 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
			"order by salTotal3 desc/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
			"order by salCnt5 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
			"order by salCnt5 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
			"order by salTotal5 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
			"order by salTotal5 desc/*END*/ " +
	"-- ELSE " +
    	"order by  gds_goods_name_kana asc , kbnCd asc" +
	"/*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetMonth1", "targetMonth2", "targetMonth3", "sortType02115", "selTabNo", "isZeinuki" })
	public List<HikakuDto> selectTotal(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetMonth1, String targetMonth2, String targetMonth3
									, String sortType02115, String selTabNo, boolean isZeinuki );
	/**
	 * 売上集計の取得
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
		"select *, " +
		"case when (salCnt1 + salCnt2 + salCnt3) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3, " +
		"case when salTotal1 > 0 and salTotal4 > 0 then round((cast(salTotal1 as real)/cast(salTotal4 as real)) *100) else null end as salPercent4, " +
		"case when salTotal1 > 0 and salTotal5 > 0 then round((cast(salTotal1 as real)/cast(salTotal5 as real)) *100) else null end as salPercent5 " +
		"from " +
        "(select " +
        "gds_goods_group, " +
        "gop.gds_goods_id as kbnCd, " +
        "gds_goods_name as kbnName, " +
        "gds_goods_name_kana, " +
		"/*IF cutGdsGoodsNameSize!=null */ " +
		"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds_goods_name ) " +
		"     THEN SUBSTR( gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
		"     ELSE COALESCE(gds_goods_name, '　') " +
		"END AS kbnCutNameDsp, " +
		"/*END*/" +
		"/*IF cutGdsGoodsNameSize==null */ " +
			"gds_goods_name as kbnCutNameDsp, " +
		"/*END*/" +
		"coalesce(gmt1.s_gmt_amount, 0) as salCnt1, " +
		"coalesce(gmt1.s_gmt_price, 0) as salTotal1, " +
		"coalesce(gmt2.s_gmt_amount, 0) as salCnt2, " +
		"coalesce(gmt2.s_gmt_price, 0) as salTotal2, " +
		"coalesce(gmt3.s_gmt_amount, 0) as salCnt3, " +
		"coalesce(gmt3.s_gmt_price, 0) as salTotal3, " +
		"coalesce(gdt1.s_gdt_amount, 0) as salCnt4, " +
		"coalesce(gdt1.s_gdt_price, 0) as salTotal4, " +
		"coalesce(gdt2.s_gdt_amount, 0) as salCnt5, " +
		"coalesce(gdt2.s_gdt_price, 0) as salTotal5, " +
		"coalesce(gdt3.salCntDay1,0) as salCntDay1, " +
		"coalesce(gdt3.salTotalDay1,0) as salTotalDay1, " +
		"coalesce(gdt3.salCntDay2,0) as salCntDay2, " +
		"coalesce(gdt3.salTotalDay2,0) as salTotalDay2, " +
		"coalesce(gdt3.salCntDay3,0) as salCntDay3, " +
		"coalesce(gdt3.salTotalDay3,0) as salTotalDay3, " +
		"coalesce(gdt3.salCntDay4,0) as salCntDay4, " +
		"coalesce(gdt3.salTotalDay4,0) as salTotalDay4, " +
		"coalesce(gdt3.salCntDay5,0) as salCntDay5, " +
		"coalesce(gdt3.salTotalDay5,0) as salTotalDay5, " +
		"coalesce(gdt3.salCntDay6,0) as salCntDay6, " +
		"coalesce(gdt3.salTotalDay6,0) as salTotalDay6, " +
		"coalesce(gdt3.salCntDay7,0) as salCntDay7, " +
		"coalesce(gdt3.salTotalDay7,0) as salTotalDay7, " +
		"coalesce(gdt3.salCntDay8,0) as salCntDay8, " +
		"coalesce(gdt3.salTotalDay8,0) as salTotalDay8, " +
		"coalesce(gdt3.salCntDay9,0) as salCntDay9, " +
		"coalesce(gdt3.salTotalDay9,0) as salTotalDay9, " +
		"coalesce(gdt3.salCntDay10,0) as salCntDay10, " +
		"coalesce(gdt3.salTotalDay10,0) as salTotalDay10, " +
		"coalesce(gdt3.salCntDay11,0) as salCntDay11, " +
		"coalesce(gdt3.salTotalDay11,0) as salTotalDay11, " +
		"coalesce(gdt3.salCntDay12,0) as salCntDay12, " +
		"coalesce(gdt3.salTotalDay12,0) as salTotalDay12, " +
		"coalesce(gdt3.salCntDay13,0) as salCntDay13, " +
		"coalesce(gdt3.salTotalDay13,0) as salTotalDay13, " +
		"coalesce(gdt3.salCntDay14,0) as salCntDay14, " +
		"coalesce(gdt3.salTotalDay14,0) as salTotalDay14, " +
		"coalesce(gdt3.salCntDay15,0) as salCntDay15, " +
		"coalesce(gdt3.salTotalDay15,0) as salTotalDay15, " +
		"coalesce(gdt3.salCntDay16,0) as salCntDay16, " +
		"coalesce(gdt3.salTotalDay16,0) as salTotalDay16, " +
		"coalesce(gdt3.salCntDay17,0) as salCntDay17, " +
		"coalesce(gdt3.salTotalDay17,0) as salTotalDay17, " +
		"coalesce(gdt3.salCntDay18,0) as salCntDay18, " +
		"coalesce(gdt3.salTotalDay18,0) as salTotalDay18, " +
		"coalesce(gdt3.salCntDay19,0) as salCntDay19, " +
		"coalesce(gdt3.salTotalDay19,0) as salTotalDay19, " +
		"coalesce(gdt3.salCntDay20,0) as salCntDay20, " +
		"coalesce(gdt3.salTotalDay20,0,0) as salTotalDay20, " +
		"coalesce(gdt3.salCntDay21,0) as salCntDay21, " +
		"coalesce(gdt3.salTotalDay21,0) as salTotalDay21, " +
		"coalesce(gdt3.salCntDay22,0) as salCntDay22, " +
		"coalesce(gdt3.salTotalDay22,0) as salTotalDay22, " +
		"coalesce(gdt3.salCntDay23,0) as salCntDay23, " +
		"coalesce(gdt3.salTotalDay23,0) as salTotalDay23, " +
		"coalesce(gdt3.salCntDay24,0) as salCntDay24, " +
		"coalesce(gdt3.salTotalDay24,0) as salTotalDay24, " +
		"coalesce(gdt3.salCntDay25,0) as salCntDay25, " +
		"coalesce(gdt3.salTotalDay25,0) as salTotalDay25, " +
		"coalesce(gdt3.salCntDay26,0) as salCntDay26, " +
		"coalesce(gdt3.salTotalDay26,0) as salTotalDay26, " +
		"coalesce(gdt3.salCntDay27,0) as salCntDay27, " +
		"coalesce(gdt3.salTotalDay27,0) as salTotalDay27, " +
		"coalesce(gdt3.salCntDay28,0) as salCntDay28, " +
		"coalesce(gdt3.salTotalDay28,0) as salTotalDay28 " +
		"/*IF daysOfMonth._29th != null*/,COALESCE(gdt3.salCntDay29,0) as salCntDay29 /*END*/ " +
		"/*IF daysOfMonth._29th != null*/,COALESCE(gdt3.salTotalDay29,0) as salTotalDay29 /*END*/ " +
		"/*IF daysOfMonth._30th != null*/,COALESCE(gdt3.salCntDay30,0) as salCntDay30 /*END*/ " +
		"/*IF daysOfMonth._30th != null*/,COALESCE(gdt3.salTotalDay30,0) as salTotalDay30 /*END*/ " +
		"/*IF daysOfMonth._31th != null*/,COALESCE(gdt3.salCntDay31,0) as salCntDay31 /*END*/ " +
		"/*IF daysOfMonth._31th != null*/,COALESCE(gdt3.salTotalDay31,0) as salTotalDay31 /*END*/ " +

        "from " +
        "(" +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +

		// 2018/9/4 追加（下記）
		"    AND EXISTS (" +
		"        SELECT 1 " +
		"          FROM tenpo_group_mapping tgm" +
		"         WHERE tgm.company_cd = /*companyCd*/ " +
		"           AND tgm.tenpo_group_no = goods_of_period.tenpo_group_no " +
		"           AND tgm.office_cd = /*officeCd*/ " +
		"    ) " +

		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= (/*targetMonth1*/ || '31') " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= (/*targetMonth1*/ || '01') OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gmt_goods_id, gmt_month, coalesce(SUM(gmt_amount), 0) s_gmt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gmt_sale_price), 0) - coalesce(SUM(gmt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gmt_sale_price), 0) END as s_gmt_price " +
		"FROM goods_monthly_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND gmt_month = /*targetMonth1*/ " +
		"GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		") gmt1 " +
		"ON " +
		"gop.company_cd = gmt1.company_cd " +
		"AND gop.gds_goods_id = gmt1.gmt_goods_id " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gmt_goods_id, gmt_month, coalesce(SUM(gmt_amount), 0) s_gmt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gmt_sale_price), 0) - coalesce(SUM(gmt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gmt_sale_price), 0) END as s_gmt_price " +
		"FROM goods_monthly_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND gmt_month = /*targetMonth2*/ " +
		"GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		") gmt2 " +
		"ON " +
		"gop.company_cd = gmt2.company_cd " +
		"AND gop.gds_goods_id = gmt2.gmt_goods_id " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gmt_goods_id, gmt_month, coalesce(SUM(gmt_amount), 0) s_gmt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gmt_sale_price), 0) - coalesce(SUM(gmt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gmt_sale_price), 0) END as s_gmt_price " +
		"FROM goods_monthly_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND gmt_month = /*targetMonth3*/ " +
		"GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		") gmt3 " +
		"ON " +
		"gop.company_cd = gmt3.company_cd " +
		"AND gop.gds_goods_id = gmt3.gmt_goods_id " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
		"FROM goods_daily_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND to_char(gdt_date, 'yyyymmdd') between /*startOpenDate4*/ and /*endOpenDate4*/ " +
		"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt1 " +
		"ON " +
		"gop.company_cd = gdt1.company_cd " +
		"AND gop.gds_goods_id = gdt1.gdt_goods_id " +


		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
		"FROM goods_daily_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND to_char(gdt_date, 'yyyymmdd') between /*startOpenDate5*/ and /*endOpenDate5*/ " +
		"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt2 " +
		"ON " +
		"gop.company_cd = gdt2.company_cd " +
		"AND gop.gds_goods_id = gdt2.gdt_goods_id " +

		"LEFT JOIN ( " +
		"select company_cd, office_cd, gdt_goods_id " +
		//月の日別売上を１レコードにまとめる
		SELECT_GOODS_DAILY_SALES +

		"from goods_daily_sales_totale " +
		"where  " +
		"company_cd = /*companyCd*/  " +
		"and office_cd = /*officeCd*/ " +
		"AND date_trunc('month', gdt_date) = /*daysOfMonth._1st*/ " +
		"GROUP BY company_cd, office_cd, gdt_goods_id " +
		") gdt3 " +
		"ON " +
		"gop.company_cd = gdt3.company_cd " +
		"AND gop.gds_goods_id = gdt3.gdt_goods_id " +

        "where " +
        "gop.company_cd = /*companyCd*/ " +
        "/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
		"/*IF sortType02115 != null*/" +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
			"order by gds_goods_name_kana asc ,  kbnCd asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
			"order by gds_goods_name_kana desc , kbnCd desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
			"order by salCnt1 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
			"order by salCnt1 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
			"order by salTotal1 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
			"order by salTotal1 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
			"order by salCnt2 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
			"order by salCnt2 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
			"order by salTotal2 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
			"order by salTotal2 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
			"order by salCnt3 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
			"order by salCnt3 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
			"order by salTotal3 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
			"order by salTotal3 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
			"order by salCnt5 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
			"order by salCnt5 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
			"order by salTotal5 asc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
			"order by salTotal5 desc " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100/*END*/ " +
	"-- ELSE " +
    	"order by  gds_goods_name_kana asc , kbnCd asc " +
    	"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 " +
	    "/*END*/" +
        ") as slt "
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetMonth1", "targetMonth2", "targetMonth3",
		"startOpenDate4", "endOpenDate4", "startOpenDate5", "endOpenDate5",
		"sortType02115", "selTabNo"
		, "daysOfMonth", "isZeinuki", "dispCntFrom", "dispCnt" })
	public List<HikakuDto> selectTotal2(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetMonth1, String targetMonth2, String targetMonth3,
			String startOpenDate4, String endOpenDate4, String startOpenDate5, String endOpenDate5
									, String sortType02115, String selTabNo, DaysOfMonth daysOfMonth, Boolean isZeinuki, int dispCntFrom, int dispCnt  );

	/**
	 * エクスポート用売上集計の取得(リミットなし)
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
"select *, " +
		"case when (salCnt1 + salCnt2 + salCnt3) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3, " +
		"case when salTotal1 > 0 and salTotal4 > 0 then round((cast(salTotal1 as real)/cast(salTotal4 as real)) *100) else null end as salPercent4, " +
		"case when salTotal1 > 0 and salTotal5 > 0 then round((cast(salTotal1 as real)/cast(salTotal5 as real)) *100) else null end as salPercent5 " +
		"from " +
        "(select " +
        "gds_goods_group, " +
        "gop.gds_goods_id as kbnCd, " +
        "gds_goods_name as kbnName, " +
        "gds_goods_name_kana, " +
		"/*IF cutGdsGoodsNameSize!=null */ " +
		"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds_goods_name ) " +
		"     THEN SUBSTR( gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
		"     ELSE COALESCE(gds_goods_name, '　') " +
		"END AS kbnCutNameDsp, " +
		"/*END*/" +
		"/*IF cutGdsGoodsNameSize==null */ " +
			"gds_goods_name as kbnCutNameDsp, " +
		"/*END*/" +
		"coalesce(gmt1.s_gmt_amount, 0) as salCnt1, " +
		"coalesce(gmt1.s_gmt_price, 0) as salTotal1, " +
		"coalesce(gmt2.s_gmt_amount, 0) as salCnt2, " +
		"coalesce(gmt2.s_gmt_price, 0) as salTotal2, " +
		"coalesce(gmt3.s_gmt_amount, 0) as salCnt3, " +
		"coalesce(gmt3.s_gmt_price, 0) as salTotal3, " +
		"coalesce(gdt1.s_gdt_amount, 0) as salCnt4, " +
		"coalesce(gdt1.s_gdt_price, 0) as salTotal4, " +
		"coalesce(gdt2.s_gdt_amount, 0) as salCnt5, " +
		"coalesce(gdt2.s_gdt_price, 0) as salTotal5, " +
		"coalesce(gdt3.salCntDay1,0) as salCntDay1, " +
		"coalesce(gdt3.salTotalDay1,0) as salTotalDay1, " +
		"coalesce(gdt3.salCntDay2,0) as salCntDay2, " +
		"coalesce(gdt3.salTotalDay2,0) as salTotalDay2, " +
		"coalesce(gdt3.salCntDay3,0) as salCntDay3, " +
		"coalesce(gdt3.salTotalDay3,0) as salTotalDay3, " +
		"coalesce(gdt3.salCntDay4,0) as salCntDay4, " +
		"coalesce(gdt3.salTotalDay4,0) as salTotalDay4, " +
		"coalesce(gdt3.salCntDay5,0) as salCntDay5, " +
		"coalesce(gdt3.salTotalDay5,0) as salTotalDay5, " +
		"coalesce(gdt3.salCntDay6,0) as salCntDay6, " +
		"coalesce(gdt3.salTotalDay6,0) as salTotalDay6, " +
		"coalesce(gdt3.salCntDay7,0) as salCntDay7, " +
		"coalesce(gdt3.salTotalDay7,0) as salTotalDay7, " +
		"coalesce(gdt3.salCntDay8,0) as salCntDay8, " +
		"coalesce(gdt3.salTotalDay8,0) as salTotalDay8, " +
		"coalesce(gdt3.salCntDay9,0) as salCntDay9, " +
		"coalesce(gdt3.salTotalDay9,0) as salTotalDay9, " +
		"coalesce(gdt3.salCntDay10,0) as salCntDay10, " +
		"coalesce(gdt3.salTotalDay10,0) as salTotalDay10, " +
		"coalesce(gdt3.salCntDay11,0) as salCntDay11, " +
		"coalesce(gdt3.salTotalDay11,0) as salTotalDay11, " +
		"coalesce(gdt3.salCntDay12,0) as salCntDay12, " +
		"coalesce(gdt3.salTotalDay12,0) as salTotalDay12, " +
		"coalesce(gdt3.salCntDay13,0) as salCntDay13, " +
		"coalesce(gdt3.salTotalDay13,0) as salTotalDay13, " +
		"coalesce(gdt3.salCntDay14,0) as salCntDay14, " +
		"coalesce(gdt3.salTotalDay14,0) as salTotalDay14, " +
		"coalesce(gdt3.salCntDay15,0) as salCntDay15, " +
		"coalesce(gdt3.salTotalDay15,0) as salTotalDay15, " +
		"coalesce(gdt3.salCntDay16,0) as salCntDay16, " +
		"coalesce(gdt3.salTotalDay16,0) as salTotalDay16, " +
		"coalesce(gdt3.salCntDay17,0) as salCntDay17, " +
		"coalesce(gdt3.salTotalDay17,0) as salTotalDay17, " +
		"coalesce(gdt3.salCntDay18,0) as salCntDay18, " +
		"coalesce(gdt3.salTotalDay18,0) as salTotalDay18, " +
		"coalesce(gdt3.salCntDay19,0) as salCntDay19, " +
		"coalesce(gdt3.salTotalDay19,0) as salTotalDay19, " +
		"coalesce(gdt3.salCntDay20,0) as salCntDay20, " +
		"coalesce(gdt3.salTotalDay20,0,0) as salTotalDay20, " +
		"coalesce(gdt3.salCntDay21,0) as salCntDay21, " +
		"coalesce(gdt3.salTotalDay21,0) as salTotalDay21, " +
		"coalesce(gdt3.salCntDay22,0) as salCntDay22, " +
		"coalesce(gdt3.salTotalDay22,0) as salTotalDay22, " +
		"coalesce(gdt3.salCntDay23,0) as salCntDay23, " +
		"coalesce(gdt3.salTotalDay23,0) as salTotalDay23, " +
		"coalesce(gdt3.salCntDay24,0) as salCntDay24, " +
		"coalesce(gdt3.salTotalDay24,0) as salTotalDay24, " +
		"coalesce(gdt3.salCntDay25,0) as salCntDay25, " +
		"coalesce(gdt3.salTotalDay25,0) as salTotalDay25, " +
		"coalesce(gdt3.salCntDay26,0) as salCntDay26, " +
		"coalesce(gdt3.salTotalDay26,0) as salTotalDay26, " +
		"coalesce(gdt3.salCntDay27,0) as salCntDay27, " +
		"coalesce(gdt3.salTotalDay27,0) as salTotalDay27, " +
		"coalesce(gdt3.salCntDay28,0) as salCntDay28, " +
		"coalesce(gdt3.salTotalDay28,0) as salTotalDay28 " +
		"/*IF daysOfMonth._29th != null*/,COALESCE(gdt3.salCntDay29,0) as salCntDay29 /*END*/ " +
		"/*IF daysOfMonth._29th != null*/,COALESCE(gdt3.salTotalDay29,0) as salTotalDay29 /*END*/ " +
		"/*IF daysOfMonth._30th != null*/,COALESCE(gdt3.salCntDay30,0) as salCntDay30 /*END*/ " +
		"/*IF daysOfMonth._30th != null*/,COALESCE(gdt3.salTotalDay30,0) as salTotalDay30 /*END*/ " +
		"/*IF daysOfMonth._31th != null*/,COALESCE(gdt3.salCntDay31,0) as salCntDay31 /*END*/ " +
		"/*IF daysOfMonth._31th != null*/,COALESCE(gdt3.salTotalDay31,0) as salTotalDay31 /*END*/ " +

        "from " +
        "(" +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +

		// 2018/9/4 追加（下記）
		"    AND EXISTS (" +
		"        SELECT 1 " +
		"          FROM tenpo_group_mapping tgm" +
		"         WHERE tgm.company_cd = /*companyCd*/ " +
		"           AND tgm.tenpo_group_no = goods_of_period.tenpo_group_no " +
		"           AND tgm.office_cd = /*officeCd*/ " +
		"    ) " +

		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= (/*targetMonth1*/ || '31') " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= (/*targetMonth1*/ || '01') OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gmt_goods_id, gmt_month, coalesce(SUM(gmt_amount), 0) s_gmt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gmt_sale_price), 0) - coalesce(SUM(gmt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gmt_sale_price), 0) END as s_gmt_price " +
		"FROM goods_monthly_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND gmt_month = /*targetMonth1*/ " +
		"GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		") gmt1 " +
		"ON " +
		"gop.company_cd = gmt1.company_cd " +
		"AND gop.gds_goods_id = gmt1.gmt_goods_id " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gmt_goods_id, gmt_month, coalesce(SUM(gmt_amount), 0) s_gmt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gmt_sale_price), 0) - coalesce(SUM(gmt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gmt_sale_price), 0) END as s_gmt_price " +
		"FROM goods_monthly_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND gmt_month = /*targetMonth2*/ " +
		"GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		") gmt2 " +
		"ON " +
		"gop.company_cd = gmt2.company_cd " +
		"AND gop.gds_goods_id = gmt2.gmt_goods_id " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gmt_goods_id, gmt_month, coalesce(SUM(gmt_amount), 0) s_gmt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gmt_sale_price), 0) - coalesce(SUM(gmt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gmt_sale_price), 0) END as s_gmt_price " +
		"FROM goods_monthly_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND gmt_month = /*targetMonth3*/ " +
		"GROUP BY company_cd, office_cd, gmt_goods_id, gmt_month " +
		") gmt3 " +
		"ON " +
		"gop.company_cd = gmt3.company_cd " +
		"AND gop.gds_goods_id = gmt3.gmt_goods_id " +

		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
		"FROM goods_daily_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND to_char(gdt_date, 'yyyymmdd') between /*startOpenDate4*/ and /*endOpenDate4*/ " +
		"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt1 " +
		"ON " +
		"gop.company_cd = gdt1.company_cd " +
		"AND gop.gds_goods_id = gdt1.gdt_goods_id " +


		"LEFT JOIN ( " +
		"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
		",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
			"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
		"FROM goods_daily_sales_totale " +
		"WHERE  " +
		"company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND to_char(gdt_date, 'yyyymmdd') between /*startOpenDate5*/ and /*endOpenDate5*/ " +
		"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt2 " +
		"ON " +
		"gop.company_cd = gdt2.company_cd " +
		"AND gop.gds_goods_id = gdt2.gdt_goods_id " +

		"LEFT JOIN ( " +
		"select company_cd, office_cd, gdt_goods_id " +
		//月の日別売上を１レコードにまとめる
		SELECT_GOODS_DAILY_SALES +

		"from goods_daily_sales_totale " +
		"where  " +
		"company_cd = /*companyCd*/  " +
		"and office_cd = /*officeCd*/ " +
		"AND date_trunc('month', gdt_date) = /*daysOfMonth._1st*/ " +
		"GROUP BY company_cd, office_cd, gdt_goods_id " +
		") gdt3 " +
		"ON " +
		"gop.company_cd = gdt3.company_cd " +
		"AND gop.gds_goods_id = gdt3.gdt_goods_id " +

        "where " +
        "gop.company_cd = /*companyCd*/ " +
        "/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
        ") as slt " +
		"/*IF sortType02115 != null*/" +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
			"order by gds_goods_name_kana asc ,  kbnCd asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
			"order by gds_goods_name_kana desc , kbnCd desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
			"order by salCnt1 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
			"order by salCnt1 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
			"order by salTotal1 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
			"order by salTotal1 desc/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
			"order by salCnt2 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
			"order by salCnt2 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
			"order by salTotal2 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
			"order by salTotal2 desc/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
			"order by salCnt3 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
			"order by salCnt3 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
			"order by salTotal3 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
			"order by salTotal3 desc/*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
			"order by salCnt5 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
			"order by salCnt5 desc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
			"order by salTotal5 asc/*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
			"order by salTotal5 desc/*END*/ " +
	"-- ELSE " +
    	"order by  gds_goods_name_kana asc , kbnCd asc" +
	"/*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetMonth1", "targetMonth2", "targetMonth3",
		"startOpenDate4", "endOpenDate4", "startOpenDate5", "endOpenDate5", "sortType02115", "selTabNo", "daysOfMonth", "isZeinuki" })
	public List<HikakuDto> selectTotalExport2(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetMonth1, String targetMonth2, String targetMonth3,
										String startOpenDate4, String endOpenDate4, String startOpenDate5, String endOpenDate5
										, String sortType02115, String selTabNo, DaysOfMonth daysOfMonth, Boolean isZeinuki );


	/**
	 * 一月の販売数合計
	 * 商品データは期間化から取得
     * 現在、有効な商品なので商品グループはgoods_of_periodを参照
     * 商品グループが変わっている場合もあるので集計データとは結合しない
	 * @return
	 */
	@Sql(
        "select " +
        "sum(coalesce(gmt.gmt_amount, 0)) " +
        "from " +
        "goods_monthly_sales_totale gmt, " +
        "goods_of_period gop " +
        "where " +
        "gmt.company_cd = /*companyCd*/ " +
        "and gmt.office_cd = /*officeCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and gmt.company_cd = gop.company_cd " +
        "and gmt.gmt_goods_id = gop.gds_goods_id " +
        "and gmt.gmt_month = /*targetMonth*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD')"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetMonth" })
	public long getSumAmountByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetMonth);

	/**
	 * 指定期間の販売数合計
	 * 商品データは期間化から取得
     * 現在、有効な商品なので商品グループはgoods_of_periodを参照
     * 商品グループが変わっている場合もあるので集計データとは結合しない
	 * @return
	 */
	@Sql(
        "select " +
        "sum(coalesce(gdt.gdt_amount, 0)) " +
        "from " +
        "goods_daily_sales_totale gdt, " +
        "goods_of_period gop " +
        "where " +
        "gdt.company_cd = /*companyCd*/ " +
        "and gdt.office_cd = /*officeCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and gdt.company_cd = gop.company_cd " +
        "and gdt.gdt_goods_id = gop.gds_goods_id " +
        "and to_char(gdt.gdt_date, 'yyyymmdd') between /*targetStartOpenDate*/ and /*targetEndOpenDate*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD')"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetStartOpenDate", "targetEndOpenDate"})
	public long getSumAmountByOpenDatePeriod(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetStartOpenDate, String targetEndOpenDate);

	/**
	 * 一月の最大販売数
	 * 商品データは期間化から取得
     * 現在、有効な商品なので商品グループはgoods_of_periodを参照
     * 商品グループが変わっている場合もあるので集計データとは結合しない
	 * @return
	 */
	@Sql(
        "select coalesce(max(gmt_amount), 0) from " +
        "(select sum(coalesce(gmt.gmt_amount, 0)) as gmt_amount " +
        "from " +
        "goods_monthly_sales_totale gmt, " +
        "goods_of_period gop " +
        "where " +
        "gmt.company_cd = /*companyCd*/ " +
        "and gmt.office_cd = /*officeCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and gmt.company_cd = gop.company_cd " +
        "and gmt.gmt_goods_id = gop.gds_goods_id " +
        "and gmt.gmt_month = /*targetMonth*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "group by gmt.gmt_goods_id) as t"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetMonth" })
	public long getMaxAmountByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetMonth);

	/**
	 * 指定期間の最大販売数
	 * 商品データは期間化から取得
     * 現在、有効な商品なので商品グループはgoods_of_periodを参照
     * 商品グループが変わっている場合もあるので集計データとは結合しない
	 * @return
	 */
	@Sql(
        "select coalesce(max(gdt_amount), 0) from " +
        "(select sum(coalesce(gdt.gdt_amount, 0)) as gdt_amount " +
        "from " +
        "goods_daily_sales_totale gdt, " +
        "goods_of_period gop " +
        "where " +
        "gdt.company_cd = /*companyCd*/ " +
        "and gdt.office_cd = /*officeCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and gdt.company_cd = gop.company_cd " +
        "and gdt.gdt_goods_id = gop.gds_goods_id " +
        "and to_char(gdt.gdt_date, 'yyyymmdd') between /*targetStartOpenDate*/ and /*targetEndOpenDate*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "group by gdt.gdt_goods_id) as t"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetStartOpenDate", "targetEndOpenDate"})
	public long getMaxAmountByOpenDatePeriod(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetStartOpenDate, String targetEndOpenDate);

	/**
	 * 一月の商品ごと売上
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param targetDate 売上日付
	 * @return
	 */
	@Sql(
        "select " +
        "gop.gds_goods_name AS kbnName, " +
        "coalesce(gmt.gmt_amount, 0) AS sadAmountSum, " +
        "coalesce(gmt.gmt_sale_price, 0) AS salTotalSum, " +
        "gop.gds_goods_name_kana, " +
        "gop.gds_goods_id AS kbnCd " +
        "from " +
        "goods_of_period gop left outer join goods_monthly_sales_totale gmt " +
        "on (gop.company_cd = gmt.company_cd " +
        "and gop.gds_goods_id = gmt.gmt_goods_id " +
        "and gmt.company_cd = /*companyCd*/ " +
        "and gmt.office_cd = /*officeCd*/ " +
        "and gmt.gmt_month = /*targetMonth*/ " +
        ") " +
        "where " +
        "gop.company_cd = /*companyCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "order by gop.gds_goods_name_kana asc , kbnCd asc"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetMonth" })
	public List<SalesExpDto> getSalseDtoListByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetMonth);

	/**
	 * 売上集計の取得（月の範囲指定）
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
		"select *, " +
		"case when (salCnt1 + salCnt2 + salCnt3) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3, " +
		"case when salTotal1 > 0 and salTotal4 > 0 then round((cast(salTotal1 as real)/cast(salTotal4 as real)) *100) else null end as salPercent4, " +
		"case when salTotal1 > 0 and salTotal5 > 0 then round((cast(salTotal1 as real)/cast(salTotal5 as real)) *100) else null end as salPercent5 " +
		"from " +
        "(select " +
        "gds_goods_group, " +
        "gds_goods_id as kbnCd, " +
        "gds_goods_name as kbnName, " +
        "gds_goods_name_kana, " +
		"/*IF cutGdsGoodsNameSize!=null */ " +
		"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds_goods_name ) " +
		"     THEN SUBSTR( gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
		"     ELSE COALESCE(gds_goods_name, '　') " +
		"END AS kbnCutNameDsp, " +
		"/*END*/" +
		"/*IF cutGdsGoodsNameSize==null */ " +
			"gds_goods_name as kbnCutNameDsp, " +
		"/*END*/" +
		"coalesce(gmt1.s_gmt_amount, 0) as salCnt1, " +
		"coalesce(gmt1.s_gmt_price, 0) as salTotal1, " +
		"coalesce(gmt2.s_gmt_amount, 0) as salCnt2, " +
		"coalesce(gmt2.s_gmt_price, 0) as salTotal2, " +
		"coalesce(gmt3.s_gmt_amount, 0) as salCnt3, " +
		"coalesce(gmt3.s_gmt_price, 0) as salTotal3, " +
		"coalesce(gmt4.s_gmt_amount, 0) as salCnt4, " +
		"coalesce(gmt4.s_gmt_price, 0) as salTotal4, " +
		"coalesce(gmt5.s_gmt_amount, 0) as salCnt5, " +
		"coalesce(gmt5.s_gmt_price, 0) as salTotal5 " +
        "from " +
        "(" +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +

		// 2018/9/4 追加（下記）
		"    AND EXISTS (" +
		"        SELECT 1 " +
		"          FROM tenpo_group_mapping tgm" +
		"         WHERE tgm.company_cd = /*companyCd*/ " +
		"           AND tgm.tenpo_group_no = goods_of_period.tenpo_group_no " +
		"           AND tgm.office_cd = /*officeCd*/ " +
		"    ) " +

		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= (/*endTargetMonth1*/ || '31') " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= (/*startTargetMonth1*/ || '01') OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +

		"LEFT JOIN (  " +
			"SELECT " +
			"company_cd, office_cd, gmt_goods_id, " +
			"coalesce(sum(gmt_amount), 0) as s_gmt_amount, " +
			"case " +
				"when /*isZeinuki*/ then coalesce(sum(gmt_sale_price), 0) - coalesce(sum(gmt_consumption_tax), 0) " +
				"else coalesce(sum(gmt_sale_price), 0) " +
			"end as s_gmt_price " +
			"FROM goods_monthly_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"and office_cd = /*officeCd*/ " +
			"and gmt_month >= /*startTargetMonth1*/ " +
			"and gmt_month <= /*endTargetMonth1*/ " +
			"GROUP BY company_cd, office_cd, gmt_goods_id " +
		") gmt1 " +
		"ON " +
		"gop.company_cd = gmt1.company_cd " +
		"AND gop.gds_goods_id = gmt1.gmt_goods_id " +

		"LEFT JOIN (  " +
			"SELECT " +
			"company_cd, office_cd, gmt_goods_id, " +
			"coalesce(sum(gmt_amount), 0) as s_gmt_amount,  " +
			"case " +
				"when /*isZeinuki*/ then coalesce(sum(gmt_sale_price), 0) - coalesce(sum(gmt_consumption_tax), 0) " +
				"else coalesce(sum(gmt_sale_price), 0) " +
			"end as s_gmt_price " +
			"FROM goods_monthly_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"and office_cd = /*officeCd*/ " +
			"and gmt_month >= /*startTargetMonth2*/ " +
			"and gmt_month <= /*endTargetMonth2*/ " +
			"GROUP BY company_cd, office_cd, gmt_goods_id " +
		") gmt2 " +
		"ON " +
		"gop.company_cd = gmt2.company_cd " +
		"AND gop.gds_goods_id = gmt2.gmt_goods_id " +

		"LEFT JOIN (  " +
			"SELECT " +
			"company_cd, office_cd, gmt_goods_id, " +
			"coalesce(sum(gmt_amount), 0) as s_gmt_amount,  " +
			"case " +
				"when /*isZeinuki*/ then coalesce(sum(gmt_sale_price), 0) - coalesce(sum(gmt_consumption_tax), 0) " +
				"else coalesce(sum(gmt_sale_price), 0) " +
			"end as s_gmt_price " +
			"FROM goods_monthly_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"and office_cd = /*officeCd*/ " +
			"and gmt_month >= /*startTargetMonth3*/ " +
			"and gmt_month <= /*endTargetMonth3*/ " +
			"GROUP BY company_cd, office_cd, gmt_goods_id " +
		") gmt3 " +
		"ON " +
		"gop.company_cd = gmt3.company_cd " +
		"AND gop.gds_goods_id = gmt3.gmt_goods_id " +

		"LEFT JOIN (  " +
			"SELECT " +
			"gmt.company_cd, gmt.office_cd, gmt.gmt_goods_id, " +
			"coalesce(sum(gmt_amount), 0) + coalesce(s_gdt_amount, 0) as s_gmt_amount, " +
			"case " +
				"when /*isZeinuki*/ then coalesce(sum(gmt_sale_price), 0) - coalesce(sum(gmt_consumption_tax), 0) " +
				"else coalesce(sum(gmt_sale_price), 0) " +
			"end  + coalesce(s_gdt_price, 0) as s_gmt_price " +
			"FROM goods_monthly_sales_totale gmt " +
			"LEFT JOIN( " +
				"SELECT  " +
				"company_cd, office_cd, gdt_goods_id, " +
				"coalesce(SUM(gdt_amount), 0) as s_gdt_amount,  " +
				"case " +
				"	when /*isZeinuki*/ then coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"	else coalesce(SUM(gdt_sale_price), 0) " +
				"end as s_gdt_price " +
				"from goods_daily_sales_totale " +
				"where  " +
				"company_cd = /*companyCd*/ " +
				"and office_cd = /*officeCd*/ " +
				"and to_char(gdt_date, 'yyyymmdd') between /*startTargetDate4*/ and /*endTargetDate4*/ " +
				"GROUP BY company_cd, office_cd, gdt_goods_id " +
			") gdt " +
			"ON " +
			"gmt.company_cd = gdt.company_cd  " +
			"AND gmt.gmt_goods_id = gdt.gdt_goods_id  " +
			"WHERE  " +
			"gmt.company_cd = /*companyCd*/ " +
			"and gmt.office_cd = /*officeCd*/ " +
			"and gmt_month >= /*startTargetMonth4*/ " +
			"and gmt_month <= /*endTargetMonth4*/ " +
			"GROUP BY gmt.company_cd, gmt.office_cd, gmt_goods_id, s_gdt_amount, s_gdt_price " +
		") gmt4 " +
		"ON " +
		"gop.company_cd = gmt4.company_cd " +
		"AND gop.gds_goods_id = gmt4.gmt_goods_id " +

		"LEFT JOIN (  " +
			"SELECT " +
			"gmt.company_cd, gmt.office_cd, gmt.gmt_goods_id, " +
			"coalesce(sum(gmt_amount), 0) + coalesce(s_gdt_amount, 0) as s_gmt_amount, " +
			"case " +
				"when /*isZeinuki*/ then coalesce(sum(gmt_sale_price), 0) - coalesce(sum(gmt_consumption_tax), 0) " +
				"else coalesce(sum(gmt_sale_price), 0) " +
			"end  + coalesce(s_gdt_price, 0) as s_gmt_price " +
			"FROM goods_monthly_sales_totale gmt " +
			"LEFT JOIN( " +
				"SELECT  " +
				"company_cd, office_cd, gdt_goods_id, " +
				"coalesce(SUM(gdt_amount), 0) as s_gdt_amount,  " +
				"case " +
				"	when /*isZeinuki*/ then coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"	else coalesce(SUM(gdt_sale_price), 0) " +
				"end as s_gdt_price " +
				"from goods_daily_sales_totale " +
				"where  " +
				"company_cd = /*companyCd*/ " +
				"and office_cd = /*officeCd*/ " +
				"and to_char(gdt_date, 'yyyymmdd') between /*startTargetDate5*/ and /*endTargetDate5*/ " +
				"GROUP BY company_cd, office_cd, gdt_goods_id " +
			") gdt " +
			"ON " +
			"gmt.company_cd = gdt.company_cd  " +
			"AND gmt.gmt_goods_id = gdt.gdt_goods_id  " +
			"WHERE  " +
			"gmt.company_cd = /*companyCd*/ " +
			"and gmt.office_cd = /*officeCd*/ " +
			"and gmt_month >= /*startTargetMonth5*/ " +
			"and gmt_month <= /*endTargetMonth5*/ " +
			"GROUP BY gmt.company_cd, gmt.office_cd, gmt_goods_id, s_gdt_amount, s_gdt_price " +
		") gmt5 " +
		"ON " +
		"gop.company_cd = gmt5.company_cd " +
		"AND gop.gds_goods_id = gmt5.gmt_goods_id " +

        "where " +
        "gop.company_cd = /*companyCd*/ " +
		"/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
        ") as slt " +
		"/*IF sortType02117 != null*/" +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
			"order by gds_goods_name_kana asc ,  kbnCd asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
			"order by gds_goods_name_kana desc , kbnCd desc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
			"order by salCnt1 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
			"order by salCnt1 desc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
			"order by salTotal1 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
			"order by salTotal1 desc/*END*/ " +

		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
			"order by salCnt2 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
			"order by salCnt2 desc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
			"order by salTotal2 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
			"order by salTotal2 desc/*END*/ " +

		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
			"order by salCnt3 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
			"order by salCnt3 desc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
			"order by salTotal3 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
			"order by salTotal3 desc/*END*/ " +

		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
			"order by salCnt5 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
			"order by salCnt5 desc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
			"order by salTotal5 asc/*END*/ " +
		"/*IF sortType02117==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
			"order by salTotal5 desc/*END*/ " +

	"-- ELSE " +
    	"order by  gds_goods_name_kana asc , kbnCd asc" +
	"/*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "startTargetMonth1", "endTargetMonth1", "startTargetMonth2", "endTargetMonth2", "startTargetMonth3", "endTargetMonth3",
		"startTargetMonth4" , "endTargetMonth4" , "startTargetDate4" , "endTargetDate4" ,
		"startTargetMonth5" , "endTargetMonth5" , "startTargetDate5" , "endTargetDate5" ,
		"sortType02117", "selTabNo", "isZeinuki" })
	public List<HikakuDto> selectTotalTerm(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize,
			String startTargetMonth1, String endTargetMonth1, String startTargetMonth2, String endTargetMonth2, String startTargetMonth3, String endTargetMonth3,
			String startTargetMonth4, String endTargetMonth4, String startTargetDate4, String endTargetDate4,
			String startTargetMonth5, String endTargetMonth5, String startTargetDate5, String endTargetDate5
			, String sortType02117, String selTabNo, Boolean isZeinuki );

	/**
	 * 月期間指定の販売数合計
	 * 商品データは期間化から取得
     * 現在、有効な商品なので商品グループはgoods_of_periodを参照
     * 商品グループが変わっている場合もあるので集計データとは結合しない
	 * @return
	 */
	@Sql(
        "select " +
        "sum(coalesce(gmt.gmt_amount, 0)) " +
        "from " +
        "goods_monthly_sales_totale gmt, " +
        "goods_of_period gop " +
        "where " +
        "gmt.company_cd = /*companyCd*/ " +
        "and gmt.office_cd = /*officeCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and gmt.company_cd = gop.company_cd " +
        "and gmt.gmt_goods_id = gop.gds_goods_id " +
        "and gmt.gmt_month >= /*startTargetMonth*/ " +
        "and gmt.gmt_month <= /*endTargetMonth*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD')"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "startTargetMonth", "endTargetMonth" })
	public long getSumAmountByOpenDateTerm(Integer companyCd, Integer officeCd, String schGoodsGroup, String startTargetMonth, String endTargetMonth);

	/**
	 * 月期間指定の最大販売数
	 * 商品データは期間化から取得
     * 現在、有効な商品なので商品グループはgoods_of_periodを参照
     * 商品グループが変わっている場合もあるので集計データとは結合しない
	 * @return
	 */
	@Sql(
        "select coalesce(max(gmt_amount), 0) from " +
        "(select sum(coalesce(gmt.gmt_amount, 0)) as gmt_amount " +
        "from " +
        "goods_monthly_sales_totale gmt, " +
        "goods_of_period gop " +
        "where " +
        "gmt.company_cd = /*companyCd*/ " +
        "and gmt.office_cd = /*officeCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and gmt.company_cd = gop.company_cd " +
        "and gmt.gmt_goods_id = gop.gds_goods_id " +
        "and gmt.gmt_month >= /*startTargetMonth*/ " +
        "and gmt.gmt_month <= /*endTargetMonth*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "group by gmt.gmt_goods_id) as t"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "startTargetMonth", "endTargetMonth" })
	public long getMaxAmountByOpenDateTerm(Integer companyCd, Integer officeCd, String schGoodsGroup, String startTargetMonth, String endTargetMonth);

	/**
	 * 期間月の商品ごと売上
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param targetDate 売上日付
	 * @return
	 */
	@Sql(
        "select " +
        "gop.gds_goods_name AS kbnName, " +
        "coalesce(sum(gmt.gmt_amount), 0) AS sadAmountSum, " +
		"/*IF isZeinuki != null && isZeinuki*/" +
	        "coalesce(sum(gmt.gmt_sale_price), 0) - coalesce(sum(gmt.gmt_consumption_tax), 0) AS salTotalSum, " +
		"/*END*/" +
		"/*IF isZeinuki == null || !isZeinuki*/" +
	        "coalesce(sum(gmt.gmt_sale_price), 0) AS salTotalSum, " +
		"/*END*/" +
        "gop.gds_goods_name_kana, " +
        "gop.gds_goods_id AS kbnCd " +
        "from " +
        "goods_of_period gop left outer join goods_monthly_sales_totale gmt " +
        "on (gop.company_cd = gmt.company_cd " +
        "and gop.gds_goods_id = gmt.gmt_goods_id " +
        "and gmt.company_cd = /*companyCd*/ " +
        "and gmt.office_cd = /*officeCd*/ " +
        "and gmt.gmt_month >= /*startTargetMonth*/ " +
        "and gmt.gmt_month <= /*endTargetMonth*/ " +
        ") " +
        "where " +
        "gop.company_cd = /*companyCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "group by gop.gds_goods_name, gop.gds_goods_name_kana, gop.gds_goods_id " +
        "order by gop.gds_goods_name_kana asc , kbnCd asc"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "startTargetMonth", "endTargetMonth", "isZeinuki" })
	public List<SalesExpDto> getSalseDtoListByOpenDateTerm(Integer companyCd, Integer officeCd, String schGoodsGroup, String startTargetMonth, String endTargetMonth, Boolean isZeinuki);

	/**
	 * 商品別売上テンポラリ作成
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @param startDate
	 *            開始日
	 * @param endDate
	 *            終了日
	 */
	@Sql(
		"CREATE TEMPORARY TABLE " +
			"goods_daily_sales_totale_temp1 " +
			"AS " +
		"SELECT " +
			"* " +
		"FROM " +
			"goods_daily_sales_totale " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND gdt_date BETWEEN /*startDate*/ AND /*endDate*/ " +
			"/*IF officeCd != null*/AND office_cd = /*officeCd*/ /*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public void createGoodsDailySalesTotaleTemp1(Integer companyCd, Integer officeCd, Date startDate, Date endDate);

	/**
	 * 商品別売上テンポラリ作成
	 *
	 */
	@Sql(
		"CREATE TEMPORARY TABLE " +
			"goods_daily_sales_totale_temp2 " +
			"AS " +
		"SELECT " +
			"office_cd, " +
			"gdt_date, " +
			"to_char(gdt_date,'yyyymmdd') AS gdt_date_text, " +
			"to_char(gdt_date,'dd') AS gdt_day, " +
			"gdt_goods_id, " +
			"coalesce(SUM(gdt_amount), 0) AS sales_amount, " +
			"coalesce(SUM(gdt_sale_price), 0) AS sales_price, " +
			"coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) AS sales_price_no_tax " +
		"FROM " +
			"goods_daily_sales_totale_temp1 " +
		"GROUP BY " +
			"office_cd, " +
			"gdt_date, " +
			"gdt_goods_id "
	)
	@Arguments( { })
	public void createGoodsDailySalesTotaleTemp2();

	/**
	 * 売上テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE goods_daily_sales_totale_temp2 " +
			"ADD CONSTRAINT pk_goods_daily_sales_totale_temp2 " +
			"PRIMARY KEY(office_cd, gdt_date, gdt_goods_id) ")
	public void createGoodsDailySalesTotaleTemp2Pkey();

	/**
	 * 商品別売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS goods_daily_sales_totale_temp1 ")
	public void deleteGoodsDailySalesTotaleTemp1();

	/**
	 * 商品別売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS goods_daily_sales_totale_temp2 ")
	public void deleteGoodsDailySalesTotaleTemp2();

	/**
	 * 売上集計件数の取得
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param cutGdsGoodsNameSize
	 * @param targetDate
	 * @return
	 */
	@Sql(
		"select count(*) " +
				"from ( " +
		"select *, " +
		"case when (salCnt1 + salCnt2 + salCnt3) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3 " +
		"from " +
        "(select " +
        "gds_goods_group, " +
        "gds_goods_id as kbnCd, " +
        "gds_goods_name as kbnName, " +
        "gds_goods_name_kana, " +
		"/*IF cutGdsGoodsNameSize!=null */ " +
		"CASE WHEN /*cutGdsGoodsNameSize*/15 < CHAR_LENGTH( gds_goods_name ) " +
		"     THEN SUBSTR( gds_goods_name,1,/*cutGdsGoodsNameSize*/15) || '...' " +
		"     ELSE COALESCE(gds_goods_name, '　') " +
		"END AS kbnCutNameDsp, " +
		"/*END*/" +
		"/*IF cutGdsGoodsNameSize==null */ " +
			"gds_goods_name as kbnCutNameDsp, " +
		"/*END*/" +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth1*/, /*schGoodsGroup*/) as salCnt1, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal1, " +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth2*/, /*schGoodsGroup*/) as salCnt2, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth2*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal2, " +
        "goods_monthly_sales_amount(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth3*/, /*schGoodsGroup*/) as salCnt3, " +
        "goods_monthly_sales_price(company_cd, gds_goods_id, /*officeCd*/, /*targetMonth3*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal3, " +
        "1=1 " +
        "from " +
        "(" +
		"  SELECT gop1.* " +
		"  FROM goods_of_period gop1 " +

		"  INNER JOIN ( " +
		"    SELECT company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
		"    FROM goods_of_period " +
		"    WHERE company_cd = /*companyCd*/ " +

		// 2018/9/4 追加（下記）
		"    AND EXISTS (" +
		"        SELECT 1 " +
		"          FROM tenpo_group_mapping tgm" +
		"         WHERE tgm.company_cd = /*companyCd*/ " +
		"           AND tgm.tenpo_group_no = goods_of_period.tenpo_group_no " +
		"           AND tgm.office_cd = /*officeCd*/ " +
		"    ) " +

		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= (/*targetMonth1*/ || '31') " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= (/*targetMonth1*/ || '01') OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
        ") as slt " +
		"/*IF sortType02115 != null*/" +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
			"order by gds_goods_name_kana asc ,  kbnCd asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
			"order by gds_goods_name_kana desc , kbnCd desc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
			"order by salCnt1 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
			"order by salCnt1 desc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
			"order by salTotal1 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
			"order by salTotal1 desc ) v /*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
			"order by salCnt2 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
			"order by salCnt2 desc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
			"order by salTotal2 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
			"order by salTotal2 desc ) v /*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
			"order by salCnt3 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
			"order by salCnt3 desc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
			"order by salTotal3 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
			"order by salTotal3 desc ) v /*END*/ " +

		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
			"order by salCnt5 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
			"order by salCnt5 desc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
			"order by salTotal5 asc ) v /*END*/ " +
		"/*IF sortType02115==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
			"order by salTotal5 desc ) v /*END*/ " +
	"-- ELSE " +
    	"order by  gds_goods_name_kana asc , kbnCd asc ) v " +
	"/*END*/"
	)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetMonth1", "targetMonth2", "targetMonth3", "sortType02115", "selTabNo"
		, "isZeinuki" })
	public int selectTotal2Count(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetMonth1, String targetMonth2, String targetMonth3
									, String sortType02115, String selTabNo, Boolean isZeinuki );


	/** 月の日別売上を１レコードにまとめるSELECT項目 **/
	public static final String SELECT_GOODS_DAILY_SALES =
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._1st*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay1 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._1st*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay1 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._2nd*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay2 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._2nd*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay2 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._3rd*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay3 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._3rd*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay3 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._4th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay4 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._4th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay4 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._5th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay5 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._5th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay5 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._6th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay6 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._6th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay6 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._7th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay7 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._7th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay7 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._8th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay8 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._8th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay8 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._9th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay9 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._9th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay9 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._10th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay10 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._10th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay10 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._11th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay11 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._11th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay11 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._12th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay12 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._12th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay12 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._13th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay13 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._13th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay13 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._14th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay14 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._14th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay14 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._15th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay15 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._15th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay15 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._16th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay16 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._16th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay16 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._17th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay17 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._17th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay17 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._18th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay18 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._18th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay18 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._19th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay19 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._19th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay19 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._20th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay20 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._20th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay20 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._21th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay21 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._21th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay21 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._22th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay22 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._22th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay22 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._23th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay23 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._23th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay23 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._24th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay24 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._24th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay24 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._25th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay25 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._25th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay25 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._26th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay26 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._26th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay26 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._27th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay27 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._27th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay27 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._28th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay28 " +
	",SUM(CASE WHEN gdt_date = /*daysOfMonth._28th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay28 " +
	"/*IF daysOfMonth._29th != null*/,SUM(CASE WHEN gdt_date = /*daysOfMonth._29th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay29 /*END*/ " +
	"/*IF daysOfMonth._29th != null*/,SUM(CASE WHEN gdt_date = /*daysOfMonth._29th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay29 /*END*/ " +
	"/*IF daysOfMonth._30th != null*/,SUM(CASE WHEN gdt_date = /*daysOfMonth._30th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay30 /*END*/ " +
	"/*IF daysOfMonth._30th != null*/,SUM(CASE WHEN gdt_date = /*daysOfMonth._30th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay30 /*END*/ " +
	"/*IF daysOfMonth._31th != null*/,SUM(CASE WHEN gdt_date = /*daysOfMonth._31th*/ THEN coalesce((gdt_amount), 0) else 0 END) as salCntDay31 /*END*/ " +
	"/*IF daysOfMonth._31th != null*/,SUM(CASE WHEN gdt_date = /*daysOfMonth._31th*/ THEN CASE WHEN /*isZeinuki*/ THEN coalesce((gdt_sale_price), 0) - coalesce((gdt_consumption_tax), 0) ELSE coalesce((gdt_sale_price), 0) END ELSE 0 END) as salTotalDay31 /*END*/ "

	;



}
