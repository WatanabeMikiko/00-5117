/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsGroupExpDto;

/**
 * 商品グループ 拡張DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsGroupExpDto.class)
public interface GoodsGroupExpDao {

	/**
	 * 消費者種別別商品グループ別売上取得
	 * @param skey　:会社コード　オフィスコード　集計開始日付　集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"gg.dsp_order, " +
				"cs.consumer_kbn AS ggeConsumerKbn, " +
				"COALESCE(salg.goods_total,0) AS ggeSalTotal, " +
			    "COALESCE(salg.goods_amount_total, 0) AS ggeSalAmountTotal " + /* 2018/7/13 追加 */
			"FROM (" +
				"SELECT " +
					"gg1.goods_group, " +
					"gg1.dsp_order " +
				"FROM " +
					"goods_group gg1 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"gg1.tenpo_group_no = tgm.tenpo_group_no " +
				"WHERE " +
					"gg1.company_cd = /*companyCd*/ " +
					"AND tgm.office_cd = /*officeCd*/ " +
			") gg " +
			"CROSS JOIN (" +
//				"SELECT " +
//					"hm1.item_cd AS consumer_kbn, " +
//					"hm1.dsp_order AS consumer_kbn_dsp_order " +
//				"FROM " +
//					"hanyou_mast hm1 " +
//				"WHERE " +
//					"hm1.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "' " +
//
				"SELECT " +
					"ck1.consumer_kbn_cd AS consumer_kbn, " +
					"ck1.dsp_order AS consumer_kbn_dsp_order " +
				"FROM " +
					"consumer_kbn ck1 " +
				"WHERE " +
					"ck1.company_cd = /*companyCd*/ " +

				// 2018/8/10 追加(start)
				"UNION " +
				"SELECT " +
					"null AS consumer_kbn, " +
					"(SELECT MAX(ck2.dsp_order)+1 FROM consumer_kbn ck2 WHERE ck2.company_cd = /*companyCd*/ ) AS consumer_kbn_dsp_order " +
				"FROM " +
					"param_mast " +
				"WHERE " +
					"param_cd = 'hmma02226.null.consumerKbn' " +
				// 2018/8/10 追加(end)

			") cs " +
			"LEFT JOIN (" +
				"SELECT " +
					"sal.sal_consumer_kbn, " +
					// 2018/9/17 更新 (start)
					// "sag.goods_group, " +
					"sad.sad_goods_group, " +
					//	"SUM(sag.sag_goods_group_total_discounted) AS goods_total, " +
					"SUM(sad.sad_sale_proceeds) AS goods_total, " +
					// "SUM(sag.sag_amount) AS goods_amount_total " + /* 2018/7/13 追加 */
					"SUM(sad.sad_amount) AS goods_amount_total " + /* 2018/7/13 追加 */
					// 2018/9/17 更新 (end)
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					// 2018/9/17 更新（下記sag→sad）
					// "sales_group sag " +
					"sales_details sad " +
				"ON " +
					"sal.company_cd = sad.company_cd " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.sal_term_id = sad.sad_term_id " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"GROUP BY " +
					// 2018/9/17 更新（下記sag→sad）
					// "sal.sal_consumer_kbn,sag.goods_group " +
					"sal.sal_consumer_kbn,sad.sad_goods_group " +
			") salg " +
			"ON " +
				// 2018/9/17 更新（下記sag→sad変更関連）
				// "salg.goods_group = gg.goods_group " +
				"salg.sad_goods_group = gg.goods_group " +
				"AND (" +
					"salg.sal_consumer_kbn = cs.consumer_kbn " +
					"OR salg.sal_consumer_kbn IS NULL AND cs.consumer_kbn IS NULL " +
				") " +
			"ORDER BY " +
				"cs.consumer_kbn_dsp_order ASC, cs.consumer_kbn ASC, gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "staTime", "endTime" })
	public List<GoodsGroupExpDto> selectGoodsGroupConsumerAnalyze( Integer companyCd,Integer officeCd, Timestamp staTime, Timestamp endTime );

	/**
	 * 消費者種別別商品グループ別売上合計取得
	 * @param skey　:会社コード　オフィスコード　集計開始日付　集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"gg.goods_group, " +
				"gg.dsp_order, " +
				"COALESCE(salg.goods_total,0) AS ggeSalTotal, " +
				"COALESCE(salg.goods_amount_total,0) AS ggeSalAmountTotal " +	// 2018/7/24 追加
			"FROM (" +
				"SELECT " +
					"gg1.goods_group, " +
					"gg1.dsp_order " +
				"FROM " +
					"goods_group gg1 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"gg1.tenpo_group_no = tgm.tenpo_group_no " +
				"WHERE " +
					"gg1.company_cd = /*companyCd*/ " +
					"AND tgm.office_cd = /*officeCd*/ " +
			") gg " +
			"LEFT JOIN (" +
				"SELECT " +
					// 2018/9/17 更新 (start)
					// "sag.goods_group, " +
					"sad.sad_goods_group, " +
					//	"SUM(sag.sag_goods_group_total_discounted) AS goods_total, " +
					"SUM(sad.sad_sale_proceeds) AS goods_total, " +
					// "SUM(sag.sag_amount) AS goods_amount_total " +	// 2018/7/24 追加
					"SUM(sad.sad_amount) AS goods_amount_total " +	// 2018/7/24 追加
					// 2018/9/17 更新 (end)
				"FROM " +
					"sales sal " +
				"INNER JOIN " +
					// 2018/9/17 更新（下記sag→sad）
					// "sales_group sag " +
					"sales_details sad " +
				"ON " +
					"sal.company_cd = sad.company_cd " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id  " +
					"AND sal.sales_no = sad.sales_no " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"GROUP BY " +
					// 2018/9/17 更新（下記sag→sad）
					// "sag.goods_group " +
					"sad.sad_goods_group " +
			") salg " +
			"ON " +
				// 2018/9/17 更新（下記sag→sad変更関連）
				"salg.sad_goods_group = gg.goods_group " +
			"ORDER BY " +
				"gg.dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "staTime", "endTime" })
	public List<GoodsGroupExpDto> selectTotalGoodsGroupConsumerAnalyze( Integer companyCd,Integer officeCd, Timestamp staTime, Timestamp endTime );

}
