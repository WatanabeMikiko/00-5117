package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsDailySalesTotaleDto;
import jp.co.groony.hm.dto.SalesExpDto;

@S2Dao(bean=GoodsDailySalesTotaleDto.class)
public interface GoodsDailySalesTotaleExpDao {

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
		"case when (salCnt1 + salCnt2 + salCnt3 + salCnt5) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3, " +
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
		"coalesce(gdt1.s_gdt_amount, 0) as salCnt1, " +
		"coalesce(gdt1.s_gdt_price, 0) as salTotal1, " +
		"coalesce(gdt2.s_gdt_amount, 0) as salCnt2, " +
		"coalesce(gdt2.s_gdt_price, 0) as salTotal2, " +
		"coalesce(gdt3.s_gdt_amount, 0) as salCnt3, " +
		"coalesce(gdt3.s_gdt_price, 0) as salTotal3, " +
		"coalesce(gdt5.s_gdt_amount, 0) as salCnt5, " +
		"coalesce(gdt5.s_gdt_price, 0) as salTotal5 "+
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

		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= /*targetDate1*/ " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= /*targetDate1*/ OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +

		"LEFT JOIN ( " +
			"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
			",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
			"FROM goods_daily_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate1*/ " +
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
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate2*/ " +
			"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt2 " +
		"ON " +
		"gop.company_cd = gdt2.company_cd " +
		"AND gop.gds_goods_id = gdt2.gdt_goods_id " +

		"LEFT JOIN ( " +
			"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
			",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
			"FROM goods_daily_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate3*/ " +
			"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt3 " +
		"ON " +
		"gop.company_cd = gdt3.company_cd " +
		"AND gop.gds_goods_id = gdt3.gdt_goods_id " +

		"LEFT JOIN ( " +
			"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
			",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
			"FROM goods_daily_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate5*/ " +
			"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt5 " +
		"ON " +
		"gop.company_cd = gdt5.company_cd " +
		"AND gop.gds_goods_id = gdt5.gdt_goods_id " +

        "where " +
        "gop.company_cd = /*companyCd*/ " +
		"/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gop.gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
        ") as slt " +
		"/*IF sortType02113 != null*/" +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
				"order by gds_goods_name_kana asc ,  kbnCd asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
				"order by gds_goods_name_kana desc , kbnCd desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
				"order by salCnt1 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
				"order by salCnt1 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
				"order by salTotal1 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
				"order by salTotal1 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +

			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
				"order by salCnt2 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
				"order by salCnt2 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
				"order by salTotal2 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
				"order by salTotal2 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +

			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
				"order by salCnt3 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
				"order by salCnt3 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
				"order by salTotal3 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
				"order by salTotal3 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +

			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
				"order by salCnt5 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
				"order by salCnt5 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
				"order by salTotal5 asc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
				"order by salTotal5 desc " +
				"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 /*END*/ " +

		"-- ELSE " +
        	"order by  gds_goods_name_kana asc , kbnCd asc " +
        	"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/100 " +
		"/*END*/"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetDate1", "targetDate2", "targetDate3", "targetDate5","sortType02113", "selTabNo", "isZeinuki", "dispCntFrom", "dispCnt"  })
	public List<HikakuDto> selectTotal(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetDate1, String targetDate2, String targetDate3, String targetDate5
									, String sortType02113, String selTabNo, Boolean isZeinuki, int dispCntFrom, int dispCnt );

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
		"case when (salCnt1 + salCnt2 + salCnt3 + salCnt5) > 0 then true else false end as dataFlg," +
		"case when salTotal1 > 0 and salTotal2 > 0 then round((cast(salTotal1 as real)/cast(salTotal2 as real)) *100) else null end as salPercent2, " +
		"case when salTotal1 > 0 and salTotal3 > 0 then round((cast(salTotal1 as real)/cast(salTotal3 as real)) *100) else null end as salPercent3, " +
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
		"coalesce(gdt1.s_gdt_amount, 0) as salCnt1, " +
		"coalesce(gdt1.s_gdt_price, 0) as salTotal1, " +
		"coalesce(gdt2.s_gdt_amount, 0) as salCnt2, " +
		"coalesce(gdt2.s_gdt_price, 0) as salTotal2, " +
		"coalesce(gdt3.s_gdt_amount, 0) as salCnt3, " +
		"coalesce(gdt3.s_gdt_price, 0) as salTotal3, " +
		"coalesce(gdt5.s_gdt_amount, 0) as salCnt5, " +
		"coalesce(gdt5.s_gdt_price, 0) as salTotal5 "+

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

		"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= /*targetDate1*/ " +
		"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= /*targetDate1*/ OR op_end_date = '9999-12-31 00:00:00') " +
		"    GROUP BY company_cd, gds_goods_id " +
		"  ) gop2 " +
		"  ON gop1.company_cd = gop2.company_cd " +
		"  AND gop1.gds_goods_id = gop2.gds_goods_id " +
		"  AND gop1.op_start_date = gop2.op_start_date" +
		") gop " +

		"LEFT JOIN ( " +
			"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
			",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
			"FROM goods_daily_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate1*/ " +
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
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate2*/ " +
			"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt2 " +
		"ON " +
		"gop.company_cd = gdt2.company_cd " +
		"AND gop.gds_goods_id = gdt2.gdt_goods_id " +

		"LEFT JOIN ( " +
			"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
			",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
			"FROM goods_daily_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate3*/ " +
			"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt3 " +
		"ON " +
		"gop.company_cd = gdt3.company_cd " +
		"AND gop.gds_goods_id = gdt3.gdt_goods_id " +

		"LEFT JOIN ( " +
			"SELECT company_cd, office_cd, gdt_goods_id, gdt_date, coalesce(SUM(gdt_amount), 0) s_gdt_amount " +
			",CASE WHEN /*isZeinuki*/ THEN coalesce(SUM(gdt_sale_price), 0) - coalesce(SUM(gdt_consumption_tax), 0) " +
				"ELSE coalesce(SUM(gdt_sale_price), 0) END as s_gdt_price " +
			"FROM goods_daily_sales_totale " +
			"WHERE  " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(gdt_date, 'yyyymmdd') = /*targetDate5*/ " +
			"GROUP BY company_cd, office_cd, gdt_goods_id, gdt_date " +
		") gdt5 " +
		"ON " +
		"gop.company_cd = gdt5.company_cd " +
		"AND gop.gds_goods_id = gdt5.gdt_goods_id " +

        "where " +
        "gop.company_cd = /*companyCd*/ " +
        "/*IF schGoodsGroup!=null && !\"0\".equals(schGoodsGroup)*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
		"/*END*/" +
		"/*IF selTabNo != null && 0 != selTabNo*/" +
        "and gop.gds_sales_kbn = /*selTabNo*/ " +
        "/*END*/" +
        ") as slt " +
		"/*IF sortType02113 != null*/" +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_ASC*/ " +
				"order by gds_goods_name_kana asc ,  kbnCd asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_KBN_NAME_DESC*/ " +
				"order by gds_goods_name_kana desc , kbnCd desc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT1_ASC*/ " +
				"order by salCnt1 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT1_DESC*/ " +
				"order by salCnt1 desc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_ASC*/ " +
				"order by salTotal1 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL1_DESC*/ " +
				"order by salTotal1 desc/*END*/ " +

			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT2_ASC*/ " +
				"order by salCnt2 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT2_DESC*/ " +
				"order by salCnt2 desc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_ASC*/ " +
				"order by salTotal2 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL2_DESC*/ " +
				"order by salTotal2 desc/*END*/ " +

			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT3_ASC*/ " +
				"order by salCnt3 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT3_DESC*/ " +
				"order by salCnt3 desc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_ASC*/ " +
				"order by salTotal3 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL3_DESC*/ " +
				"order by salTotal3 desc/*END*/ " +

			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT4_ASC*/ " +
				"order by salCnt5 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALCNT4_DESC*/ " +
				"order by salCnt5 desc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_ASC*/ " +
				"order by salTotal5 asc/*END*/ " +
			"/*IF sortType02113==@jp.co.groony.hm.HmConst@SORT_SALTOTAL4_DESC*/ " +
				"order by salTotal5 desc/*END*/ " +

		"-- ELSE " +
        	"order by  gds_goods_name_kana asc , kbnCd asc" +
		"/*END*/"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetDate1", "targetDate2", "targetDate3", "targetDate5","sortType02113", "selTabNo", "isZeinuki"  })
	public List<HikakuDto> selectTotalExport(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetDate1, String targetDate2, String targetDate3, String targetDate5
									, String sortType02113, String selTabNo, Boolean isZeinuki );

	/**
	 * 1日の販売数合計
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
        "and to_char(gdt.gdt_date, 'YYYYMMDD') = /*targetDate*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD')"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetDate" })
	public long getSumAmountByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetDate);

	/**
	 * 1日の最大販売数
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
        "/*IF !\"0\".equals(schGoodsGroup)*/ and gop.gds_goods_group = /*schGoodsGroup*/ /*END*/ " +
        "and gdt.company_cd = gop.company_cd " +
        "and gdt.gdt_goods_id = gop.gds_goods_id " +
        "and to_char(gdt.gdt_date, 'YYYYMMDD') = /*targetDate*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "group by gdt.gdt_goods_id) as t"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetDate" })
	public long getMaxAmountByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetDate);

	/**
	 * １日の商品ごと売上
	 * @param companyCd
	 * @param officeCd
	 * @param schGoodsGroup
	 * @param targetDate 売上日付
	 * @return
	 */
	@Sql(
        "select " +
        "gop.gds_goods_name AS kbnName, " +
        "coalesce(gdt.gdt_amount, 0) AS sadAmountSum, " +
        "coalesce(gdt.gdt_sale_price, 0) AS salTotalSum, " +
        "gop.gds_goods_name_kana, " +
        "gop.gds_goods_id AS kbnCd " +
        "from " +
        "goods_of_period gop left outer join goods_daily_sales_totale gdt " +
        "on (gop.company_cd = gdt.company_cd " +
        "and gop.gds_goods_id = gdt.gdt_goods_id " +
        "and gdt.company_cd = /*companyCd*/ " +
        "and gdt.office_cd = /*officeCd*/ " +
        "and to_char(gdt.gdt_date, 'YYYYMMDD') = /*targetDate*/ " +
        ") " +
        "where " +
        "gop.company_cd = /*companyCd*/ " +
        "and gop.gds_goods_group = /*schGoodsGroup*/ " +
        "and to_char(gop.op_start_date, 'YYYYMMDD') <= to_char(current_timestamp, 'YYYYMMDD') " +
        "and to_char(gop.op_end_date, 'YYYYMMDD') > to_char(current_timestamp, 'YYYYMMDD') " +
        "order by gop.gds_goods_name_kana asc , kbnCd asc"
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "targetDate" })
	public List<SalesExpDto> getSalseDtoListByOpenDate(Integer companyCd, Integer officeCd, String schGoodsGroup, String targetDate);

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
			"select * " +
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
				"END AS kbnCutNameDsp " +
				"/*END*/" +
				"/*IF cutGdsGoodsNameSize==null */ " +
					",gds_goods_name as kbnCutNameDsp " +
				"/*END*/" +
				"/*END*/" +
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

				"    AND TO_CHAR(op_start_date, 'YYYYMMDD') <= /*targetDate1*/ " +
				"    AND (TO_CHAR(op_end_date, 'YYYYMMDD') >= /*targetDate1*/ OR op_end_date = '9999-12-31 00:00:00') " +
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
			        "group by " +
			        "gds_goods_group, " +
			        "kbnCd,  " +
			        "kbnName,  " +
			        "gds_goods_name_kana " +
			 ") as slt " +
    	") v "
		)
	@Arguments( { "companyCd", "officeCd", "schGoodsGroup", "cutGdsGoodsNameSize", "targetDate1", "targetDate2", "targetDate3", "targetDate5","sortType02113", "selTabNo", "isZeinuki"  })
	public int selectTotalCount(Integer companyCd, Integer officeCd, String schGoodsGroup, Integer cutGdsGoodsNameSize, String targetDate1, String targetDate2, String targetDate3, String targetDate5
									, String sortType02113, String selTabNo, Boolean isZeinuki );
}
