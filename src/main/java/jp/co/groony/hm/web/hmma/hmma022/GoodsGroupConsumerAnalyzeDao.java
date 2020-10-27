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
 * 商品グループ別（商品別）購買層分析DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsGroupConsumerAnalyzeDto.class)
public interface GoodsGroupConsumerAnalyzeDao {

	/**
	 * 商品グループ別購買層分析
	 * @param 会社コード、オフィスコード、集計開始日付、集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"cs.consumer_kbn AS ggcaConsumerKbn, " +
				"cs.consumer_kbn_name AS ggcaConsumerKbnName, " +
				"cs.consumer_kbn_dsp_order AS ggcaDispOrder, " +
				"COALESCE(sal.total,0) AS ggcaTotal, " +
			    "COALESCE(sal.amountTotal, 0) AS ggcaAmountTotal " + /* 2018/7/13 追加 */
			"FROM ( " +
//				"SELECT " +
//					"hm1.item_cd AS consumer_kbn, " +
//					"hm1.item_name AS consumer_kbn_name, " +
//					"hm1.dsp_order AS consumer_kbn_dsp_order " +
//				"FROM " +
//					"hanyou_mast hm1 " +
//				"WHERE " +
//					"hm1.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "' " +
				"SELECT " +
					"ck1.consumer_kbn_cd AS consumer_kbn, " +
					"ck1.consumer_kbn_name AS consumer_kbn_name, " +
					"ck1.dsp_order AS consumer_kbn_dsp_order " +
				"FROM " +
					"consumer_kbn ck1 " +
				"WHERE " +
					"ck1.company_cd = /*companyCd*/ " +

				// 2018/8/10 追加(start)
				"UNION " +
				"SELECT " +
					"null AS consumer_kbn, " +
					"param_value AS consumer_kbn_name, " +
//					"(SELECT MAX(hm2.dsp_order)+1 FROM hanyou_mast hm2 WHERE hm2.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "') AS consumer_kbn_dsp_order " +
					"(SELECT MAX(ck2.dsp_order)+1 FROM consumer_kbn ck2 WHERE ck2.company_cd = /*companyCd*/ ) AS consumer_kbn_dsp_order " +
				"FROM " +
					"param_mast " +
				"WHERE " +
					"param_cd = 'hmma02226.null.consumerKbn' " +
				// 2018/8/10 追加(end)

			") cs " +
			"LEFT JOIN ( " +
				"SELECT " +
					// 2018/9/17 更新 (start)
					//	"sal1.sal_consumer_kbn AS consumer_kbn,SUM(sag1.sag_goods_group_total_discounted) AS total " +
					"sal1.sal_consumer_kbn AS consumer_kbn, SUM(sad1.sad_sale_proceeds) AS total " +
					// ",SUM(sag1.sag_amount) AS amountTotal " + /* 2018/7/13 追加 */
					",SUM(sad1.sad_amount) AS amountTotal " + /* 2018/7/13 追加 */
					// 2018/9/17 更新 (end)
				"FROM " +
					"sales sal1 " +
				"LEFT JOIN " +
					// 2018/9/17 更新（下記sag1→sad1）
					// "sales_group sag1 " +
					"sales_details sad1 " +
				"ON " +
					"sal1.company_cd = sad1.company_cd " +
					"AND sal1.office_cd = sad1.office_cd " +
					"AND sal1.sal_term_id = sad1.sad_term_id  " +
					"AND sal1.sales_no = sad1.sales_no " +
				"WHERE " +
					"sal1.company_cd = /*companyCd*/ " +
					"AND sal1.office_cd = /*officeCd*/ " +
					"AND sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"GROUP BY " +
					"sal1.sal_consumer_kbn " +
			") sal " +
			"ON " +
				"cs.consumer_kbn = sal.consumer_kbn " +
				"OR cs.consumer_kbn IS NULL AND sal.consumer_kbn IS NULL " +
			"ORDER BY " +
				"cs.consumer_kbn_dsp_order ASC, cs.consumer_kbn ASC "
			)
	@Arguments( { "companyCd", "officeCd", "staTime", "endTime"})
	public List<GoodsGroupConsumerAnalyzeDto> selectGoodsGroupConsumerAnalyze( Integer companyCd,Integer officeCd, Timestamp staTime, Timestamp endTime );

	/**
	 * 商品グループ別購買層分析合計行
	 * @param 会社コード、オフィスコード、集計開始日付、集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				// 2018/9/17 更新 (start)
				//	"COALESCE(SUM(sag1.sag_goods_group_total_discounted),0) AS ggcaTotal, " +
				"COALESCE(SUM(sad1.sad_sale_proceeds), 0) AS ggcaTotal, " +
				// "COALESCE(SUM(sag1.sag_amount),0) AS ggcaAmountTotal " +	// 2018/7/24 追加
				"COALESCE(SUM(sad1.sad_amount),0) AS ggcaAmountTotal " +	// 2018/7/24 追加
				// 2018/9/17 更新 (end)
			"FROM " +
				"sales sal1 " +
			"LEFT JOIN " +
				// 2018/9/17 更新（下記sag1→sad1）
				// "sales_group sag1 " +
				"sales_details sad1 " +
			"ON " +
				"sal1.company_cd = sad1.company_cd " +
				"AND sal1.office_cd = sad1.office_cd " +
				"AND sal1.sal_term_id = sad1.sad_term_id  " +
				"AND sal1.sales_no = sad1.sales_no " +
			"WHERE " +
				"sal1.company_cd = /*companyCd*/ " +
				"AND sal1.office_cd = /*officeCd*/ " +
				"AND sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
				"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "
			)
	@Arguments( { "companyCd", "officeCd", "staTime", "endTime"})
	public GoodsGroupConsumerAnalyzeDto selectTotalGoodsGroupConsumerAnalyze( Integer companyCd,Integer officeCd, Timestamp staTime, Timestamp endTime );


	/**
	 * 商品別購買層分析
	 * @param 会社コード、オフィスコード、商品グループ、集計開始日付、集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"cs.consumer_kbn AS ggcaConsumerKbn, " +
				"cs.consumer_kbn_name AS ggcaConsumerKbnName, " +
				"cs.consumer_kbn_dsp_order AS ggcaDispOrder, " +
				"COALESCE(sal.total,0) AS ggcaTotal, " +
				"COALESCE(sal.amountTotal,0) AS ggcaAmountTotal " +	// 2018/7/19 追加
			"FROM ( " +
//				"SELECT " +
//					"hm1.item_cd AS consumer_kbn, " +
//					"hm1.item_name AS consumer_kbn_name, " +
//					"hm1.dsp_order AS consumer_kbn_dsp_order " +
//				"FROM " +
//					"hanyou_mast hm1 " +
//				"WHERE " +
//					"hm1.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "' " +
				"SELECT " +
					"ck1.consumer_kbn_cd AS consumer_kbn, " +
					"ck1.consumer_kbn_name AS consumer_kbn_name, " +
					"ck1.dsp_order AS consumer_kbn_dsp_order " +
				"FROM " +
					"consumer_kbn ck1 " +
				"WHERE " +
					"ck1.company_cd = /*companyCd*/ " +
				"UNION " +
					"SELECT " +
						"null AS consumer_kbn, " +
						"param_value AS consumer_kbn_name, " +
//						"(SELECT MAX(hm2.dsp_order)+1 FROM hanyou_mast hm2 WHERE hm2.hanyou_cd = '" + HmConst.HCD_CONSUMER_KBN + "') AS consumer_kbn_dsp_order " +
						"(SELECT MAX(ck2.dsp_order)+1 FROM consumer_kbn ck2 WHERE ck2.company_cd = /*companyCd*/ ) AS consumer_kbn_dsp_order " +
					"FROM " +
						"param_mast " +
					"WHERE " +
						"param_cd = 'hmma022.null.consumerKbn' " +
			") cs " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sal1.sal_consumer_kbn AS consumer_kbn, " +
					// 2018/9/17 更新 (start)
					//	"SUM(sad1.sad_goods_total) AS total, " +
					"SUM(sad1.sad_sale_proceeds) AS total, " +
					// 2018/9/17 更新 (end)
					"SUM(sad1.sad_amount) AS amountTotal " +	// 2018/7/19 追加
				"FROM " +
					"sales sal1 " +
				"LEFT JOIN " +
					"sales_details sad1 " +
				"ON " +
					"sal1.company_cd = sad1.company_cd " +
					"AND sal1.office_cd = sad1.office_cd " +
					"AND sal1.sal_term_id = sad1.sad_term_id " +
					"AND sal1.sales_no = sad1.sales_no " +
					"AND sad1.sad_goods_group = /*goodsGroup*/ " +
				"WHERE " +
					"sal1.company_cd = /*companyCd*/ " +
					"AND sal1.office_cd = /*officeCd*/ " +
					"AND sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				"GROUP BY " +
					"sal1.sal_consumer_kbn " +
			") sal " +
			"ON " +
				"cs.consumer_kbn = sal.consumer_kbn " +
				"OR cs.consumer_kbn IS NULL AND sal.consumer_kbn IS NULL " +
			"ORDER BY " +
				"cs.consumer_kbn_dsp_order ASC "
			)
	@Arguments( { "companyCd", "officeCd", "goodsGroup", "staTime", "endTime"})
	public List<GoodsGroupConsumerAnalyzeDto> selectGoodsConsumerAnalyze( Integer companyCd,Integer officeCd, String goodsGroup, Timestamp staTime, Timestamp endTime );

	/**
	 * 商品別購買層分析
	 * @param 会社コード、オフィスコード、商品グループ、集計開始日付、集計終了日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				// 2018/9/17 更新 (start)
				//	"COALESCE(SUM(sad1.sad_goods_total),0) AS ggcaTotal, " +
				"COALESCE(SUM(sad1.sad_sale_proceeds), 0) AS ggcaTotal, "+
				// 2018/9/17 更新 (end)
				"COALESCE(SUM(sad1.sad_amount),0) AS ggcaAmountTotal " +	// 2018/7/24 追加
			"FROM " +
				"sales sal1 " +
			"LEFT JOIN " +
				"sales_details sad1 " +
			"ON " +
				"sal1.company_cd = sad1.company_cd " +
				"AND sal1.office_cd = sad1.office_cd " +
				"AND sal1.sales_no = sad1.sales_no " +
				"AND sal1.sal_term_id = sad1.sad_term_id " +
				"AND sad1.sad_goods_group = /*goodsGroup*/ " +
			"WHERE " +
				"sal1.company_cd = /*companyCd*/ " +
				"AND sal1.office_cd = /*officeCd*/ " +
				"AND sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
				"AND sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "
			)
	@Arguments( { "companyCd", "officeCd", "goodsGroup", "staTime", "endTime"})
	public GoodsGroupConsumerAnalyzeDto selectTotalGoodsConsumerAnalyze( Integer companyCd,Integer officeCd, String goodsGroup, Timestamp staTime, Timestamp endTime );

}
