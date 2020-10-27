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

/**
 * 商品 拡張DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsExpDto.class)
public interface GoodsExpDao {

	/**
	 * 消費者種別別商品別売上取得
	 * @param skey　:会社コード　オフィスコード　集計開始日付　集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"goods.gds_goods_id, " +
				"cs.consumer_kbn AS geConsumerKbn, " +
				"COALESCE(sald.total,0) AS geSalTotal, " +
				"COALESCE(sald.amountTotal,0) AS geSalAmountTotal " +	// 2018/7/19 追加
			"FROM (" +
				"SELECT " +
					"gs.* " +
				"FROM " +
					"goods gs " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"gs.tenpo_group_no = tgm.tenpo_group_no " +
				"WHERE " +
					"gs.company_cd = /*companyCd*/ " +
					"AND gs.gds_goods_group = /*goodsGroup*/ " +
					"AND tgm.office_cd = /*officeCd*/ " +
			") goods " +
			"CROSS JOIN (" +
/* Change start n.shinki 年代マスタの設定 */
//				"SELECT " +
//					"hm1.item_cd AS consumer_kbn, " +
//					"hm1.dsp_order AS consumer_kbn_dsp_order " +
//				"FROM " +
//					"hanyou_mast hm1 " +
//				"WHERE " +
//					"hm1.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "' " +

				"SELECT " +
					"ck1.consumer_kbn_cd AS consumer_kbn, " +
					"ck1.dsp_order AS consumer_kbn_dsp_order " +
				"FROM " +
					"consumer_kbn ck1 " +
				"WHERE " +
					"ck1.company_cd = /*companyCd*/ " +
/* Change end n.shinki 年代マスタの設定 */

				"UNION " +
				"SELECT " +
					"null AS consumer_kbn, " +
/* Change start n.shinki 年代マスタの設定 */
//					"(SELECT MAX(hm2.dsp_order)+1 FROM hanyou_mast hm2 WHERE hm2.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "') AS consumer_kbn_dsp_order " +
					"(SELECT MAX(ck2.dsp_order)+1 FROM consumer_kbn ck2 WHERE ck2.company_cd = /*companyCd*/ ) AS consumer_kbn_dsp_order " +
/* Change end n.shinki 年代マスタの設定 */
				"FROM " +
					"param_mast " +
				"WHERE " +
					"param_cd = 'hmma022.null.consumerKbn' " +
			") cs " +
			"LEFT JOIN (" +
				"SELECT " +
					"sal.sal_consumer_kbn, " +
					"sad.sad_goods_id, " +
					// 2018/9/17 更新 (start)
					// "SUM(sad.sad_goods_total) AS total, " +
					"SUM(sad.sad_sale_proceeds) AS total, " +
					// 2018/9/17 更新 (end)
					"SUM(sad.sad_amount) AS amountTotal " +	// 2018/7/19 追加
				"FROM " +
					"sales sal " +
				"LEFT JOIN " +
					"sales_details sad " +
				"ON " +
					"sal.company_cd = sad.company_cd " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
					"AND sad.sad_goods_group = /*goodsGroup*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"GROUP BY " +
					"sal.sal_consumer_kbn,sad.sad_goods_id " +
			") sald " +
			"ON " +
				"sald.sad_goods_id = goods.gds_goods_id " +
				"AND (" +
					"sald.sal_consumer_kbn = cs.consumer_kbn " +
					"OR sald.sal_consumer_kbn IS NULL AND cs.consumer_kbn IS NULL " +
				") " +
			"ORDER BY " +
				"cs.consumer_kbn_dsp_order ASC,goods.gds_goods_name_kana ASC,goods.gds_goods_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "goodsGroup", "staTime", "endTime" })
	public List<GoodsExpDto> selectGoodsConsumerAnalyze( Integer companyCd,Integer officeCd, String goodsGroup, Timestamp staTime, Timestamp endTime );

	/**
	 * 消費者種別別商品別売上合計取得
	 * @param skey　:会社コード　オフィスコード　集計開始日付　集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"goods.gds_goods_id, " +
				"COALESCE(sald.total,0) AS geSalTotal, " +
				"COALESCE(sald.amountTotal,0) AS geSalAmountTotal " +	// 2018/7/24 追加
			"FROM (" +
				"SELECT " +
					"gs.* " +
				"FROM " +
					"goods gs " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"gs.tenpo_group_no = tgm.tenpo_group_no " +
				"WHERE " +
					"gs.company_cd = /*companyCd*/ " +
					"AND gs.gds_goods_group = /*goodsGroup*/ " +
					"AND tgm.office_cd = /*officeCd*/ " +
			") goods " +
			"LEFT JOIN (" +
				"SELECT " +
					"sad.sad_goods_id, " +
					// 2018/9/17 更新 (start)
					// "SUM(sad.sad_goods_total) AS total, " +
					"SUM(sad.sad_sale_proceeds) AS total, " +
					// 2018/9/17 更新 (end)
					"SUM(sad.sad_amount) AS amountTotal " +	// 2018/7/24 追加
				"FROM " +
					"sales sal " +
				"LEFT JOIN " +
					"sales_details sad " +
				"ON " +
					"sal.company_cd = sad.company_cd " +
					"AND sal.sales_no = sad.sales_no " +
					"AND sal.office_cd = sad.office_cd " +
					"AND sal.sal_term_id = sad.sad_term_id " +
					"AND sad.sad_goods_group = /*goodsGroup*/ " +
				"WHERE " +
					"sal.company_cd = /*companyCd*/ " +
					"AND sal.office_cd = /*officeCd*/ " +
					"AND sal.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"GROUP BY " +
					"sad.sad_goods_id " +
			") sald " +
			"ON " +
				"sald.sad_goods_id = goods.gds_goods_id " +
			"ORDER BY " +
				"goods.gds_goods_name_kana ASC,goods.gds_goods_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "goodsGroup", "staTime", "endTime" })
	public List<GoodsExpDto> selectTotalGoodsConsumerAnalyze( Integer companyCd,Integer officeCd, String goodsGroup, Timestamp staTime, Timestamp endTime );

}
