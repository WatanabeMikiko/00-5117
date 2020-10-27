/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma030;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品（商品グループ）別円グラフ用売上DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=SalesPieGraphAnalyzeDto.class)
public interface SalesPieGraphAnalyzeDao {

	/**
	 * 商品グループ別円グラフ用売上取得（今月）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sex
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sag2.goods_group, " +
				"gg.goods_group_name, " +
				"SUM(sag2.sad_total) AS total " +
			"FROM ( " +
				"SELECT " +
					"CASE WHEN row_number() over() <= 3 THEN " +
						"sag1.goods_group " +
					"ELSE " +
						"null " +
					"END AS goods_group, " +
					"sag1.sad_total, " +
					"CASE WHEN row_number() over() <= 3 THEN " +
						"row_number() over() " +
					"ELSE " +
						"4 " +
					"END AS rank " +
				"FROM ( " +
					"SELECT " +
						"sag.goods_group, SUM(sad.sad_sale_proceeds) AS sad_total " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"sales_details sad " +
					"ON " +
						"sal.company_cd = sad.company_cd " +
						"AND sal.sales_no = sad.sales_no " +
						"AND sal.office_cd = sad.office_cd " +
						"AND sal.sal_term_id = sad.sad_term_id " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm " +
					"ON " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm.office_cd = sal.office_cd " +
					"INNER JOIN " +
						"sales_group sag " +
					"ON " +
						"sag.company_cd = /*companyCd*/ " +
						"AND sal.sales_no = sag.sales_no " +
						"AND sal.office_cd = sag.office_cd " +
						"AND sal.sal_term_id = sag.term_id " +
						"AND sad.sad_goods_group = sag.goods_group " +
					"/*IF sex != null*/ " +
					"INNER JOIN consumer_kbn ck ON " +
						" sal.company_cd = ck.company_cd " +
						   " AND ck.sex = /*sex*/ " +
						   " AND sal.sal_consumer_kbn = ck.consumer_kbn_cd " +
					"/*END*/ " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
						"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
					"GROUP BY " +
						"sag.goods_group " +
					"ORDER BY " +
						"sad_total DESC " +
				") sag1 " +
			") sag2 " +
			"LEFT JOIN ( " +
				"SELECT " +
					"DISTINCT ON(company_cd,goods_group) goods_group,goods_group_name " +
				"FROM " +
					"goods_group_of_period " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"ORDER BY " +
					"company_cd ASC,goods_group ASC,op_start_date DESC " +
			") gg " +
			"ON " +
				"sag2.goods_group = gg.goods_group " +
			"GROUP BY " +
				"sag2.goods_group,sag2.rank,gg.goods_group_name " +
			"ORDER BY " +
				"sag2.rank "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "sex", "date" })
	public List<SalesPieGraphAnalyzeDto> selectGoodsGroupPieGraphNow(Integer companyCd,Integer tenpoGroupNo,String sex,Timestamp date);

	/**
	 * 商品グループ別円グラフ用売上取得（先月）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sex
	 * @param firstGoodsGroup
	 * @param secondGoodsGroup
	 * @param thirdGoodsGroup
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"COALESCE(SUM(sad_total),0) AS total " +
			"FROM ( " +
				"SELECT /*firstGoodsGroup*/ AS goods_group,1 AS rank " +
				"/*IF secondGoodsGroup != null*/UNION ALL SELECT /*secondGoodsGroup*/ AS goods_group,2 AS rank/*END*/ " +
				"/*IF thirdGoodsGroup != null*/UNION ALL SELECT /*thirdGoodsGroup*/ AS goods_group,3 AS rank/*END*/ " +
				"UNION ALL SELECT null AS goods_group,4 AS rank " +
			") gg " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sag.goods_group, SUM(sad.sad_sale_proceeds) AS sad_total " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"sales_details sad " +
				"ON " +
					"sal.company_cd = sad.company_cd " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal.office_cd " +
				"INNER JOIN " +
					"sales_group sag " +
				"ON " +
					"sag.company_cd = /*companyCd*/ " +
					"AND sal.sales_no = sag.sales_no " +
					"AND sal.office_cd = sag.office_cd " +
					"AND sal.sal_term_id = sag.term_id " +
					"AND sad.sad_goods_group = sag.goods_group " +
				"/*IF sex != null*/ " +
				"INNER JOIN consumer_kbn ck ON " +
					" sal.company_cd = ck.company_cd " +
					   " AND ck.sex = /*sex*/ " +
					   " AND sal.sal_consumer_kbn = ck.consumer_kbn_cd " +
				"/*END*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS timestamp) - cast('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
				"GROUP BY " +
					"sag.goods_group " +
			") sag1 " +
			"ON " +
				"CASE WHEN gg.goods_group IN (/*firstGoodsGroup*//*IF secondGoodsGroup != null*/,/*secondGoodsGroup*//*END*//*IF thirdGoodsGroup != null*/,/*thirdGoodsGroup*//*END*/) THEN " +
					"gg.goods_group = sag1.goods_group " +
				"ELSE " +
					"sag1.goods_group NOT IN (/*firstGoodsGroup*//*IF secondGoodsGroup != null*/,/*secondGoodsGroup*//*END*//*IF thirdGoodsGroup != null*/,/*thirdGoodsGroup*//*END*/) " +
				"END " +
			"GROUP BY " +
				"gg.goods_group,gg.rank " +
			"ORDER BY " +
				"gg.rank ASC "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "sex", "date", "firstGoodsGroup", "secondGoodsGroup", "thirdGoodsGroup" })
	public List<SalesPieGraphAnalyzeDto> selectGoodsGroupPieGraphPrevious(Integer companyCd,Integer tenpoGroupNo,String sex,Timestamp date,String firstGoodsGroup,String secondGoodsGroup,String thirdGoodsGroup);

	/**
	 * 商品別円グラフ用売上取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sex
	 * @return
	 */
	@Sql(
			"SELECT " +
				"sad2.goods_id, " +
				"gds.goods_name, " +
				"SUM(sad2.sad_total) AS total " +
			"FROM ( " +
				"SELECT " +
					"CASE WHEN row_number() over() <= 3 THEN " +
						"sad1.sad_goods_id " +
					"ELSE " +
						"null " +
					"END AS goods_id, " +
					"sad1.sad_total, " +
					"CASE WHEN row_number() over() <= 3 THEN " +
						"row_number() over() " +
					"ELSE " +
						"4 " +
					"END AS rank " +
				"FROM ( " +
					"SELECT " +
						"sad.sad_goods_id,SUM(sad.sad_sale_proceeds) AS sad_total " +
					"FROM " +
						"sales sal " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm " +
					"ON " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm.office_cd = sal.office_cd " +
					"INNER JOIN " +
						"sales_details sad " +
					"ON " +
						"sad.company_cd = /*companyCd*/ " +
						"AND sal.sales_no = sad.sales_no " +
						"AND sal.office_cd = sad.office_cd " +
						"AND sal.sal_term_id = sad.sad_term_id " +
					"/*IF sex != null*/ " +
					"INNER JOIN consumer_kbn ck ON " +
						" sal.company_cd = ck.company_cd " +
						   " AND ck.sex = /*sex*/ " +
						   " AND sal.sal_consumer_kbn = ck.consumer_kbn_cd " +
					"/*END*/ " +
					"WHERE " +
						"sal.company_cd = /*companyCd*/ " +
						"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
						"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = tochar(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMM + "') " +
					"GROUP BY " +
						"sad.sad_goods_id " +
					"ORDER BY " +
						"sad_total DESC " +
				") sad1 " +
			") sad2 " +
			"LEFT JOIN ( " +
				"SELECT " +
					"DISTINCT ON(company_cd,gds_goods_id) gds_goods_id,gds_goods_name AS goods_name " +
				"FROM " +
					"goods_of_period " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND to_char(date_trunc('month',CAST(/*date*/ AS timestamp) - cast('1 months' AS interval)),'" + HmConst.FORMAT_YYYYMMDD + "') <= to_char(op_end_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
					"AND to_char(CAST(/*date*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= to_char(op_start_date,'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"ORDER BY " +
					"company_cd ASC,gds_goods_id ASC,op_start_date DESC " +
			") gds " +
			"ON " +
				"sad2.goods_id = gds.gds_goods_id " +
			"GROUP BY " +
				"sad2.goods_id,sad2.rank,gds.goods_name " +
			"ORDER BY " +
				"sad2.rank"
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "sex", "date" })
	public List<SalesPieGraphAnalyzeDto> selectGoodsPieGraphNow(Integer companyCd,Integer tenpoGroupNo,String sex,Timestamp date);

	/**
	 * 商品別円グラフ用売上取得（先月）
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param sex
	 * @param firstGoodsGroup
	 * @param secondGoodsGroup
	 * @param thirdGoodsGroup
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gds.goods_id, " +
				"COALESCE(SUM(sad_total),0) AS total " +
			"FROM ( " +
				"SELECT /*firstGoodsId*/ AS goods_id,1 AS rank " +
				"/*IF secondGoodsId != null*/UNION ALL SELECT /*secondGoodsId*/ AS goods_id,2 AS rank/*END*/ " +
				"/*IF thirdGoodsId != null*/UNION ALL SELECT /*thirdGoodsId*/ AS goods_id,3 AS rank/*END*/ " +
				"UNION ALL SELECT null AS goods_id,4 AS rank " +
			") gds " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sad.sad_goods_id,SUM(sad.sad_sale_proceeds) AS sad_total " +
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"tgm.company_cd = /*companyCd*/ " +
					"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = sal.office_cd " +
				"INNER JOIN " +
					"sales_details sad " +
				"ON " +
					"sad.company_cd = /*companyCd*/ " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
				"/*IF sex != null*/ " +
				"INNER JOIN consumer_kbn ck ON " +
					" sal.company_cd = ck.company_cd " +
					   " AND ck.sex = /*sex*/ " +
					   " AND sal.sal_consumer_kbn = ck.consumer_kbn_cd " +
				"/*END*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
					"AND tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMM + "') = to_char(CAST(/*date*/ AS date) - cast('1 months' AS INTERVAL),'" + HmConst.FORMAT_YYYYMM + "') " +
				"GROUP BY " +
					"sad.sad_goods_id " +
			") sad1 " +
			"ON " +
				"CASE WHEN gds.goods_id IN (/*firstGoodsId*//*IF secondGoodsId != null*/,/*secondGoodsId*//*END*//*IF thirdGoodsId != null*/,/*thirdGoodsId*//*END*/) THEN " +
					"gds.goods_id = sad1.sad_goods_id " +
				"ELSE " +
					"sad1.sad_goods_id NOT IN (/*firstGoodsId*//*IF secondGoodsId != null*/,/*secondGoodsId*//*END*//*IF thirdGoodsId != null*/,/*thirdGoodsId*//*END*/) " +
				"END " +
			"GROUP BY " +
				"gds.goods_id,gds.rank " +
			"ORDER BY " +
				"gds.rank ASC "
		)
	@Arguments( { "companyCd", "tenpoGroupNo", "sex", "date", "firstGoodsId", "secondGoodsId", "thirdGoodsId" })
	public List<SalesPieGraphAnalyzeDto> selectGoodsPieGraphPrevious(Integer companyCd,Integer tenpoGroupNo,String sex,Timestamp date,String firstGoodsId,String secondGoodsId,String thirdGoodsId);
}
