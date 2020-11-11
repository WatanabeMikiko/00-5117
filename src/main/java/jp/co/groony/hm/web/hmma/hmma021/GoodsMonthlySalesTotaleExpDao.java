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
        "goods_daily_sales_total_period_amount(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate4*/, /*endOpenDate4*/) as salCnt4, " +
        "goods_daily_sales_total_period_price(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate4*/, /*endOpenDate4*/, /*isZeinuki*/) as salTotal4, " +
        "goods_daily_sales_total_period_amount(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate5*/, /*endOpenDate5*/) as salCnt5, " +
        "goods_daily_sales_total_period_price(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate5*/, /*endOpenDate5*/, /*isZeinuki*/) as salTotal5, " +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._1st*/, /*schGoodsGroup*/) as salCntDay1," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._1st*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay1," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._2nd*/, /*schGoodsGroup*/) as salCntDay2," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._2nd*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay2," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._3rd*/, /*schGoodsGroup*/) as salCntDay3," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._3rd*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay3," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._4th*/, /*schGoodsGroup*/) as salCntDay4," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._4th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay4," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._5th*/, /*schGoodsGroup*/) as salCntDay5," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._5th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay5," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._6th*/, /*schGoodsGroup*/) as salCntDay6," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._6th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay6," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._7th*/, /*schGoodsGroup*/) as salCntDay7," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._7th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay7," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._8th*/, /*schGoodsGroup*/) as salCntDay8," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._8th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay8," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._9th*/, /*schGoodsGroup*/) as salCntDay9," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._9th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay9," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._10th*/, /*schGoodsGroup*/) as salCntDay10," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._10th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay10," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._11th*/, /*schGoodsGroup*/) as salCntDay11," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._11th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay11," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._12th*/, /*schGoodsGroup*/) as salCntDay12," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._12th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay12," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._13th*/, /*schGoodsGroup*/) as salCntDay13," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._13th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay13," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._14th*/, /*schGoodsGroup*/) as salCntDay14," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._14th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay14," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._15th*/, /*schGoodsGroup*/) as salCntDay15," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._15th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay15," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._16th*/, /*schGoodsGroup*/) as salCntDay16," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._16th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay16," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._17th*/, /*schGoodsGroup*/) as salCntDay17," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._17th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay17," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._18th*/, /*schGoodsGroup*/) as salCntDay18," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._18th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay18," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._19th*/, /*schGoodsGroup*/) as salCntDay19," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._19th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay19," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._20th*/, /*schGoodsGroup*/) as salCntDay20," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._20th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay20," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._21th*/, /*schGoodsGroup*/) as salCntDay21," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._21th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay21," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._22th*/, /*schGoodsGroup*/) as salCntDay22," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._22th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay22," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._23th*/, /*schGoodsGroup*/) as salCntDay23," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._23th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay23," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._24th*/, /*schGoodsGroup*/) as salCntDay24," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._24th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay24," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._25th*/, /*schGoodsGroup*/) as salCntDay25," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._25th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay25," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._26th*/, /*schGoodsGroup*/) as salCntDay26," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._26th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay26," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._27th*/, /*schGoodsGroup*/) as salCntDay27," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._27th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay27," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._28th*/, /*schGoodsGroup*/) as salCntDay28," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._28th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay28," +
        "/*IF daysOfMonth._29th != null*/goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._29th*/, /*schGoodsGroup*/) as salCntDay29, /*END*/" +
        "/*IF daysOfMonth._29th != null*/goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._29th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay29, /*END*/" +
        "/*IF daysOfMonth._30th != null*/goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._30th*/, /*schGoodsGroup*/) as salCntDay30, /*END*/" +
        "/*IF daysOfMonth._30th != null*/goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._30th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay30, /*END*/" +
        "/*IF daysOfMonth._31th != null*/goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._31th*/, /*schGoodsGroup*/) as salCntDay31, /*END*/" +
        "/*IF daysOfMonth._31th != null*/goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._31th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay31, /*END*/" +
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
        "goods_daily_sales_total_period_amount(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate4*/, /*endOpenDate4*/) as salCnt4, " +
        "goods_daily_sales_total_period_price(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate4*/, /*endOpenDate4*/, /*isZeinuki*/) as salTotal4, " +
        "goods_daily_sales_total_period_amount(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate5*/, /*endOpenDate5*/) as salCnt5, " +
        "goods_daily_sales_total_period_price(company_cd, gds_goods_id, /*officeCd*/, /*startOpenDate5*/, /*endOpenDate5*/, /*isZeinuki*/) as salTotal5, " +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._1st*/, /*schGoodsGroup*/) as salCntDay1," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._1st*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay1," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._2nd*/, /*schGoodsGroup*/) as salCntDay2," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._2nd*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay2," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._3rd*/, /*schGoodsGroup*/) as salCntDay3," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._3rd*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay3," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._4th*/, /*schGoodsGroup*/) as salCntDay4," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._4th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay4," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._5th*/, /*schGoodsGroup*/) as salCntDay5," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._5th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay5," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._6th*/, /*schGoodsGroup*/) as salCntDay6," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._6th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay6," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._7th*/, /*schGoodsGroup*/) as salCntDay7," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._7th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay7," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._8th*/, /*schGoodsGroup*/) as salCntDay8," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._8th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay8," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._9th*/, /*schGoodsGroup*/) as salCntDay9," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._9th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay9," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._10th*/, /*schGoodsGroup*/) as salCntDay10," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._10th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay10," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._11th*/, /*schGoodsGroup*/) as salCntDay11," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._11th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay11," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._12th*/, /*schGoodsGroup*/) as salCntDay12," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._12th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay12," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._13th*/, /*schGoodsGroup*/) as salCntDay13," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._13th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay13," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._14th*/, /*schGoodsGroup*/) as salCntDay14," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._14th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay14," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._15th*/, /*schGoodsGroup*/) as salCntDay15," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._15th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay15," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._16th*/, /*schGoodsGroup*/) as salCntDay16," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._16th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay16," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._17th*/, /*schGoodsGroup*/) as salCntDay17," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._17th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay17," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._18th*/, /*schGoodsGroup*/) as salCntDay18," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._18th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay18," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._19th*/, /*schGoodsGroup*/) as salCntDay19," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._19th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay19," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._20th*/, /*schGoodsGroup*/) as salCntDay20," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._20th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay20," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._21th*/, /*schGoodsGroup*/) as salCntDay21," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._21th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay21," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._22th*/, /*schGoodsGroup*/) as salCntDay22," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._22th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay22," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._23th*/, /*schGoodsGroup*/) as salCntDay23," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._23th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay23," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._24th*/, /*schGoodsGroup*/) as salCntDay24," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._24th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay24," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._25th*/, /*schGoodsGroup*/) as salCntDay25," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._25th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay25," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._26th*/, /*schGoodsGroup*/) as salCntDay26," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._26th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay26," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._27th*/, /*schGoodsGroup*/) as salCntDay27," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._27th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay27," +
        "goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._28th*/, /*schGoodsGroup*/) as salCntDay28," +
        "goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._28th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay28," +
        "/*IF daysOfMonth._29th != null*/goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._29th*/, /*schGoodsGroup*/) as salCntDay29, /*END*/" +
        "/*IF daysOfMonth._29th != null*/goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._29th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay29, /*END*/" +
        "/*IF daysOfMonth._30th != null*/goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._30th*/, /*schGoodsGroup*/) as salCntDay30, /*END*/" +
        "/*IF daysOfMonth._30th != null*/goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._30th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay30, /*END*/" +
        "/*IF daysOfMonth._31th != null*/goods_daily_sales_amount2(company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._31th*/, /*schGoodsGroup*/) as salCntDay31, /*END*/" +
        "/*IF daysOfMonth._31th != null*/goods_daily_sales_price2 (company_cd, gds_goods_id, /*officeCd*/, /*daysOfMonth._31th*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotalDay31, /*END*/" +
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
        "goods_monthly_sales_amount_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth1*/, /*endTargetMonth1*/, /*schGoodsGroup*/) as salCnt1, " +
        "goods_monthly_sales_price_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth1*/, /*endTargetMonth1*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal1, " +
        "goods_monthly_sales_amount_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth2*/, /*endTargetMonth2*/, /*schGoodsGroup*/) as salCnt2, " +
        "goods_monthly_sales_price_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth2*/, /*endTargetMonth2*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal2, " +
        "goods_monthly_sales_amount_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth3*/, /*endTargetMonth3*/, /*schGoodsGroup*/) as salCnt3, " +
        "goods_monthly_sales_price_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth3*/, /*endTargetMonth3*/, /*schGoodsGroup*/, /*isZeinuki*/) as salTotal3, " +
        "goods_monthly_sales_amount_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth4*/, /*endTargetMonth4*/, /*schGoodsGroup*/) " +
        "+ goods_daily_sales_total_period_amount(company_cd, gds_goods_id, /*officeCd*/, /*startTargetDate4*/, /*endTargetDate4*/) as salCnt4, " +
        "goods_monthly_sales_price_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth4*/, /*endTargetMonth4*/, /*schGoodsGroup*/, /*isZeinuki*/) " +
        "+ goods_daily_sales_total_period_price(company_cd, gds_goods_id, /*officeCd*/, /*startTargetDate4*/, /*endTargetDate4*/, /*isZeinuki*/) as salTotal4, " +
        "goods_monthly_sales_amount_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth5*/, /*endTargetMonth5*/, /*schGoodsGroup*/) " +
        "+ goods_daily_sales_total_period_amount(company_cd, gds_goods_id, /*officeCd*/, /*startTargetDate5*/, /*endTargetDate5*/) as salCnt5, " +
        "goods_monthly_sales_price_term(company_cd, gds_goods_id, /*officeCd*/, /*startTargetMonth5*/, /*endTargetMonth5*/, /*schGoodsGroup*/, /*isZeinuki*/) " +
        "+ goods_daily_sales_total_period_price(company_cd, gds_goods_id, /*officeCd*/, /*startTargetDate5*/, /*endTargetDate5*/, /*isZeinuki*/) as salTotal5 " +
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
        "where " +
        "company_cd = /*companyCd*/ " +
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
}
