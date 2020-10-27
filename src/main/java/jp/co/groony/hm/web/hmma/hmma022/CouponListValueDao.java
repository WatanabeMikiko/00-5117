/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponListDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 発行クーポン一覧　区分別値
 * @author shirokawa
 *
 */
@S2Dao(bean=CouponListValueDto.class)
public interface CouponListValueDao{

	/**
	 * クーポン・消費者種別別　クーポン発行数・使用数取得(hmma02213)
	 * @return
	 */
	@Sql(	"SELECT " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no," +
				"hm.item_cd AS clv_kbn," +
				"COUNT(psal.company_cd) AS clv_value1,COUNT(usal.company_cd) AS clv_value2 " +
			"FROM " +
				"p_coupon_ticket pct " +
			"LEFT JOIN " +
				"goods gds " +
			"ON " +
				"pct.company_cd = gds.company_cd AND " +
				"pct.goods_id = gds.gds_goods_id AND " +
				"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +//自動クーポンは商品で区別せず集計する（商品名を設定しない）
			"CROSS JOIN ( " +
				"SELECT " +
					"hm1.item_cd " +
				"FROM (" +
/* Change start n.shinki 年代マスタの設定 */
//					"SELECT " +
//						"hanyou_mast.item_cd " +
//					"FROM " +
//						"hanyou_mast " +
//					"WHERE " +
//						"hanyou_mast.hanyou_cd = '"+ HmConst.HCD_CONSUMER_KBN + "' " +

					"SELECT " +
						"consumer_kbn.consumer_kbn_cd AS item_cd " +
					"FROM " +
						"consumer_kbn " +
					"WHERE " +
						"consumer_kbn.company_cd = /*companyCd*/ " +
/* Change end n.shinki 年代マスタの設定 */

				"UNION SELECT NULL AS item_cd ) hm1 " +//消費者種別に未設定の場合のためのNULL値を追加
				"/*IF consumerFlg == true*/ " +//消費者種別指定の時、消費者種別を限定する
					"WHERE " +
						"/*IF consumerKbn != null*/" +
							"hm1.item_cd = /*consumerKbn*/ " +
						"-- ELSE " +
							"hm1.item_cd IS NULL " +
						"/*END*/ " +
				"/*END*/ " +
			") hm " +
			"LEFT JOIN ( " +//発行時売上
				"SELECT " +
					"sal3.company_cd,sal3.office_cd,sal3.sal_term_id,sal3.sales_no,sal3.sal_consumer_kbn " +
				"FROM " +
					"sales sal3 " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm3 " +
				"ON " +
					"sal3.office_cd = tgm3.office_cd AND " +
					"tgm3.tenpo_group_no = /*schTenpoGroupNo*/ " +
				"WHERE " +
					"sal3.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
			") psal " +
			"ON " +
				"pct.company_cd = psal.company_cd AND " +
				"pct.office_cd = psal.office_cd AND " +
				"pct.term_id = psal.sal_term_id AND " +
				"pct.pct_issue_sales_no = psal.sales_no AND " +
				"hm.item_cd = psal.sal_consumer_kbn " +
			"LEFT JOIN ( " +//使用時売上
				"SELECT " +
					"pcth2.company_cd,pcth2.office_cd,pcth2.term_id,pcth2.pct_print_coupon_no,sal4.sal_consumer_kbn " +
				"FROM " +
					"p_coupon_ticket_history pcth2 " +
				"INNER JOIN " +
					"sales sal4 " +
				"ON " +
					"sal4.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
					"pcth2.company_cd = sal4.company_cd AND " +
					"pcth2.pct_use_sales_no = sal4.sales_no AND " +
					"pcth2.pct_use_office_cd = sal4.office_cd AND " +
					"pcth2.pct_use_term_id = sal4.sal_term_id " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm4 " +
				"ON " +
					"sal4.office_cd = tgm4.office_cd AND " +
					"tgm4.tenpo_group_no = /*schTenpoGroupNo*/ " +
				"WHERE " +
					"sal4.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/" +
			") usal " +
			"ON " +
				"pct.company_cd = usal.company_cd AND " +
				"pct.office_cd = usal.office_cd AND " +
				"pct.term_id = usal.term_id AND " +
				"pct.pct_print_coupon_no = usal.pct_print_coupon_no AND " +
				"hm.item_cd = usal.sal_consumer_kbn " +
			"WHERE " +
				"pct.company_cd = /*companyCd*/ AND " +
				"(pct.pct_limit_flg = false OR " +
				" /*staTime*/ <= pct.pct_limit_date) AND " +//無期限または期限内
				"NOT EXISTS( " +//使用済み（分析開始前に使用したクーポン）を除く
					"SELECT " +
						"* " +
					"FROM " +
						"p_coupon_ticket_history pcth1 " +
					"INNER JOIN " +
						"sales sal1 " +
					"ON " +
						"pcth1.company_cd = sal1.company_cd AND " +
						"pcth1.pct_use_sales_no = sal1.sales_no AND " +
						"pcth1.pct_use_office_cd = sal1.office_cd AND " +
						"pcth1.pct_use_term_id = sal1.sal_term_id " +
					"WHERE " +
						"pct.company_cd = pcth1.company_cd AND " +
						"pct.office_cd = pcth1.office_cd AND " +
						"pct.term_id = pcth1.term_id AND " +
						"pct.pct_print_coupon_no = pcth1.pct_print_coupon_no AND " +
						"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal1.sal_open_date < /*staTime*/ " +
				") AND " +
				"EXISTS (" +//分析終了前に発行していること（分析期間後発行は除く）
					"SELECT " +
						"* " +
					"FROM " +
						"sales sal2 " +
					"WHERE " +
						"pct.company_cd = sal2.company_cd AND " +
						"pct.office_cd = sal2.office_cd AND " +
						"pct.term_id = sal2.sal_term_id AND " +
						"pct.pct_issue_sales_no = sal2.sales_no AND " +
						"sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal2.sal_open_date <= /*endTime*/ " +
				") AND " +
				"EXISTS( " +//選択された店舗グループ以下の店舗で使用可能なクーポンであること
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm1 " +
						"INNER JOIN " +
							"tenpo_group_mapping tgm2 " +
						"ON " +
							"tgm1.office_cd = tgm2.office_cd " +
					"WHERE " +
						"tgm1.tenpo_group_no = /*schTenpoGroupNo*/ AND " +
						"tgm2.tenpo_group_no = pct.tenpo_group_no " +
				") " +
				"/*IF clDto != null*/ " +//クーポン指定の時、クーポンを限定する
				"AND " +
				"pct.pct_coupon_mast_no = /*clDto.pctCouponMastNo*/ AND " +
				"pct.pct_limit_flg = /*clDto.pctLimitFlg*/ AND " +
				"/*IF clDto.pctTitle != null*/ pct.pct_title = /*clDto.pctTitle*/ -- ELSE pct.pct_title IS NULL /*END*/ AND " +
				"/*IF clDto.pctCouponKbn != null*/ pct.pct_coupon_kbn = /*clDto.pctCouponKbn*/ -- ELSE pct.pct_coupon_kbn IS NULL /*END*/ AND " +
				"/*IF clDto.pctLimitDate != null*/ pct.pct_limit_date = /*clDto.pctLimitDate*/ -- ELSE pct.pct_limit_date IS NULL /*END*/ AND " +
				"/*IF clDto.pctWariSyu != null*/ pct.pct_wari_syu = /*clDto.pctWariSyu*/ -- ELSE pct.pct_wari_syu IS NULL /*END*/ AND " +
				"/*IF clDto.pctDiscountKbn != null*/ pct.pct_discount_kbn = /*clDto.pctDiscountKbn*/ -- ELSE pct.pct_discount_kbn IS NULL /*END*/ AND " +
				"/*IF clDto.pctDiscountPrice != null*/ pct.pct_discount_price = /*clDto.pctDiscountPrice*/ -- ELSE pct.pct_discount_price IS NULL /*END*/ AND " +
				"/*IF clDto.pctDiscountPercent != null*/ pct.pct_discount_percent = /*clDto.pctDiscountPercent*/ -- ELSE pct.pct_discount_percent IS NULL /*END*/ AND " +
				"/*IF clDto.pctNote != null*/ pct.pct_note = /*clDto.pctNote*/ -- ELSE pct.pct_note IS NULL /*END*/ AND " +
				"/*IF clDto.gdsGoodsName != null*/ gds.gds_goods_name = /*clDto.gdsGoodsName*/ -- ELSE gds.gds_goods_name IS NULL /*END*/ " +
				"/*END*/ " +
			"GROUP BY " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no,hm.item_cd " +
			"HAVING " +
				"COUNT(psal.company_cd) != 0 OR COUNT(usal.company_cd) != 0 ")
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" , "consumerFlg" , "consumerKbn" , "clDto" })
	public List<CouponListValueDto> selectConsumerKbnCount(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo,boolean consumerFlg,String consumerKbn,CouponListDto clDto);

	/**
	 * クーポン・消費者種別別　単価取得(hmma02214)
	 * ・一人当たり単価平均なので同じ売上は計上しない
	 * ・個別会計を行った場合、人数がわからなくなるため、同一組の売上は来店人数の入っている売上の消費者種別と来店人数を利用し、売上金額は同一組内の合計値を利用する
	 * @return
	 */
	@Sql(	"SELECT " +
				"pctsal.pct_coupon_mast_no,pctsal.pct_coupon_kbn,pctsal.pct_limit_flg,pctsal.pct_limit_date,pctsal.pct_title,pctsal.pct_wari_syu,pctsal.gds_goods_name,pctsal.pct_discount_kbn,pctsal.pct_discount_price,pctsal.pct_discount_percent,pctsal.pct_note,pctsal.tenpo_group_no, " +
				"pctsal.sal_consumer_kbn AS clv_kbn," +
				"SUM(pctsal.sal_head_count) AS clv_value1,SUM(pctsal.sal_total) AS clv_value2 " +
			"FROM (" +
				"SELECT " +
					"DISTINCT " +
						"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no, " +
						"usal.company_cd,usal.sales_no,usal.sal_office_cd,usal.sal_term_id," +
						"usal.sal_consumer_kbn,usal.sal_head_count,usal.sal_total " +
				"FROM " +
					"p_coupon_ticket pct " +
				"LEFT JOIN " +
					"goods gds " +
				"ON " +
					"pct.company_cd = gds.company_cd AND " +
					"pct.goods_id = gds.gds_goods_id AND " +
					"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +//自動クーポンは商品で区別せず集計する（商品名を設定しない）
				"INNER JOIN (" +
					"SELECT " +
						"pcth2.company_cd,pcth2.office_cd,pcth2.term_id,pcth2.pct_print_coupon_no," +
						"sal5.sales_no,sal5.office_cd AS sal_office_cd,sal5.sal_term_id,sal5.sal_consumer_kbn," +
						"SUM(sal6.sal_head_count) AS sal_head_count,SUM(sal6.sal_total) AS sal_total " +
					"FROM " +
						"p_coupon_ticket_history pcth2 " +
					"INNER JOIN " +
						"sales sal4 " +
					"ON " +
						"sal4.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"pcth2.company_cd = sal4.company_cd AND " +
						"pcth2.pct_use_sales_no = sal4.sales_no AND " +
						"pcth2.pct_use_office_cd = sal4.office_cd AND " +
						"pcth2.pct_use_term_id = sal4.sal_term_id " +
					"INNER JOIN " +
						"sales sal5 " +//sal5は同一組の来店人数≠0となる売上（基本的な情報（消費者種別等）はこれを使用）
					"ON " +
						"sal5.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal4.company_cd = sal5.company_cd AND " +
						"sal4.office_cd = sal5.office_cd AND " +
						"sal4.sal_term_id = sal5.sal_term_id AND " +
						"sal4.sal_group_no = sal5.sal_group_no AND " +
						"sal5.sal_head_count != 0 AND " +
						"sal5.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm4 " +
					"ON " +
						"sal5.office_cd = tgm4.office_cd AND " +
						"tgm4.tenpo_group_no = /*schTenpoGroupNo*/ " +
					"INNER JOIN " +
						"sales sal6 " +//sal6は同一組の集計用
					"ON " +
						"sal6.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal4.company_cd = sal6.company_cd AND " +
						"sal4.office_cd = sal6.office_cd AND " +
						"sal4.sal_term_id = sal6.sal_term_id AND " +
						"sal4.sal_group_no = sal6.sal_group_no " +
					"GROUP BY " +
						"pcth2.company_cd,pcth2.office_cd,pcth2.term_id,pcth2.pct_print_coupon_no," +
						"sal5.sales_no,sal5.office_cd,sal5.sal_term_id,sal5.sal_consumer_kbn " +
				") usal " +
				"ON " +
					"pct.company_cd = usal.company_cd AND " +
					"pct.office_cd = usal.office_cd AND " +
					"pct.term_id = usal.term_id AND " +
					"pct.pct_print_coupon_no = usal.pct_print_coupon_no " +
				"WHERE " +
					"pct.company_cd = /*companyCd*/ AND " +
					"(pct.pct_limit_flg = false OR " +
					" /*staTime*/ <= pct.pct_limit_date) AND " +//無期限または期限内
					"NOT EXISTS( " +//使用済み（分析開始前に使用したクーポン）を除く
						"SELECT " +
							"* " +
						"FROM " +
							"p_coupon_ticket_history pcth1 " +
						"INNER JOIN " +
							"sales sal1 " +
						"ON " +
							"pcth1.company_cd = sal1.company_cd AND " +
							"pcth1.pct_use_sales_no = sal1.sales_no AND " +
							"pcth1.pct_use_office_cd = sal1.office_cd AND " +
							"pcth1.pct_use_term_id = sal1.sal_term_id " +
						"WHERE " +
							"pct.company_cd = pcth1.company_cd AND " +
							"pct.office_cd = pcth1.office_cd AND " +
							"pct.term_id = pcth1.term_id AND " +
							"pct.pct_print_coupon_no = pcth1.pct_print_coupon_no AND " +
							"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
							"sal1.sal_open_date < /*staTime*/ " +
					") AND " +
					"EXISTS (" +//分析終了前に発行していること（分析期間後発行は除く）
						"SELECT " +
							"* " +
						"FROM " +
							"sales sal2 " +
						"WHERE " +
							"pct.company_cd = sal2.company_cd AND " +
							"pct.office_cd = sal2.office_cd AND " +
							"pct.term_id = sal2.sal_term_id AND " +
							"pct.pct_issue_sales_no = sal2.sales_no AND " +
							"sal2.sal_open_date <= /*endTime*/ " +
					") AND " +
					"EXISTS( " +//選択された店舗グループ以下の店舗で使用可能なクーポンであること
						"SELECT " +
							"* " +
						"FROM " +
							"tenpo_group_mapping tgm1 " +
						"INNER JOIN " +
							"tenpo_group_mapping tgm2 " +
						"ON " +
							"tgm1.office_cd = tgm2.office_cd " +
						"WHERE " +
							"tgm1.tenpo_group_no = /*schTenpoGroupNo*/ AND " +
							"tgm2.tenpo_group_no = pct.tenpo_group_no " +
					") " +
			") pctsal " +
			"GROUP BY " +
				"pctsal.pct_coupon_mast_no,pctsal.pct_coupon_kbn,pctsal.pct_limit_flg,pctsal.pct_limit_date,pctsal.pct_title,pctsal.pct_wari_syu,pctsal.gds_goods_name,pctsal.pct_discount_kbn,pctsal.pct_discount_price,pctsal.pct_discount_percent,pctsal.pct_note,pctsal.tenpo_group_no,pctsal.sal_consumer_kbn" )
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" })
	public List<CouponListValueDto> selectConsumerKbnSalTotal(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo);

	/**
	 * クーポン・利用時間帯別　利用回数取得(hmma02215)
	 * @return
	 */
	@Sql(	"SELECT " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no," +
				"usal.clv_kbn," +
				"COUNT(usal.company_cd) AS clv_value1 " +
			"FROM " +
				"p_coupon_ticket pct " +
			"LEFT JOIN " +
				"goods gds " +
			"ON " +
				"pct.company_cd = gds.company_cd AND " +
				"pct.goods_id = gds.gds_goods_id AND " +
				"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +//自動クーポンは商品で区別せず集計する（商品名を設定しない）
			"LEFT JOIN ( " +//使用時売上
				"SELECT " +
					"pcth2.company_cd,pcth2.office_cd,pcth2.term_id,pcth2.pct_print_coupon_no,TO_CHAR(sal4.sal_sales_date,'hh24') AS clv_kbn " +
				"FROM " +
					"p_coupon_ticket_history pcth2 " +
				"INNER JOIN " +
					"sales sal4 " +
				"ON " +
					"sal4.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
					"pcth2.company_cd = sal4.company_cd AND " +
					"pcth2.pct_use_sales_no = sal4.sales_no AND " +
					"pcth2.pct_use_office_cd = sal4.office_cd AND " +
					"pcth2.pct_use_term_id = sal4.sal_term_id " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm4 " +
				"ON " +
					"sal4.office_cd = tgm4.office_cd AND " +
					"tgm4.tenpo_group_no = /*schTenpoGroupNo*/ " +
				"WHERE " +
					"sal4.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/" +
			") usal " +
			"ON " +
				"pct.company_cd = usal.company_cd AND " +
				"pct.office_cd = usal.office_cd AND " +
				"pct.term_id = usal.term_id AND " +
				"pct.pct_print_coupon_no = usal.pct_print_coupon_no " +
			"WHERE " +
				"pct.company_cd = /*companyCd*/ AND " +
				"(pct.pct_limit_flg = false OR " +
				" /*staTime*/ <= pct.pct_limit_date) AND " +//無期限または期限内
				"NOT EXISTS( " +//使用済み（分析開始前に使用したクーポン）を除く
					"SELECT " +
						"* " +
					"FROM " +
						"p_coupon_ticket_history pcth1 " +
					"INNER JOIN " +
						"sales sal1 " +
					"ON " +
						"pcth1.company_cd = sal1.company_cd AND " +
						"pcth1.pct_use_sales_no = sal1.sales_no AND " +
						"pcth1.pct_use_office_cd = sal1.office_cd AND " +
						"pcth1.pct_use_term_id = sal1.sal_term_id " +
					"WHERE " +
						"pct.company_cd = pcth1.company_cd AND " +
						"pct.office_cd = pcth1.office_cd AND " +
						"pct.term_id = pcth1.term_id AND " +
						"pct.pct_print_coupon_no = pcth1.pct_print_coupon_no AND " +
						"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal1.sal_open_date < /*staTime*/ " +
				") AND " +
				"EXISTS (" +//分析終了前に発行していること（分析期間後発行は除く）
					"SELECT " +
						"* " +
					"FROM " +
						"sales sal2 " +
					"WHERE " +
						"pct.company_cd = sal2.company_cd AND " +
						"pct.office_cd = sal2.office_cd AND " +
						"pct.term_id = sal2.sal_term_id AND " +
						"pct.pct_issue_sales_no = sal2.sales_no AND " +
						"sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal2.sal_open_date <= /*endTime*/ " +
				") AND " +
				"EXISTS( " +//選択された店舗グループ以下の店舗で使用可能なクーポンであること
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm1 " +
						"INNER JOIN " +
							"tenpo_group_mapping tgm2 " +
						"ON " +
							"tgm1.office_cd = tgm2.office_cd " +
					"WHERE " +
						"tgm1.tenpo_group_no = /*schTenpoGroupNo*/ AND " +
						"tgm2.tenpo_group_no = pct.tenpo_group_no " +
				") " +
			"GROUP BY " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no,usal.clv_kbn ")
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" })
	public List<CouponListValueDto> selectTimeCount(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo);

	/**
	 * クーポン・消費者種別別　返信期間取得
	 * @return
	 */
	@Sql("SELECT " +
			"pct1.pct_coupon_mast_no " +
			",pct1.pct_coupon_kbn " +
			",pct1.pct_limit_flg " +
			",pct1.pct_limit_date " +
			",pct1.pct_title " +
			",pct1.pct_wari_syu " +
			",pct1.gds_goods_name " +
			",pct1.pct_discount_kbn " +
			",pct1.pct_discount_price " +
			",pct1.pct_discount_percent " +
			",pct1.pct_note " +
			",pct1.tenpo_group_no " +
			",pct1.clv_kbn " +
			",COUNT(pct1.clv_value1) AS clv_value1 " +
			",SUM(pct1.clv_value2) AS clv_value2  " +
			" FROM ( " +
				"SELECT " +
					 "pct.company_cd " +
					",pct.office_cd " +
					",pct.term_id " +
					",pct.pct_print_coupon_no " +
					",pct.pct_issue_sales_no " +
					",pct.pct_coupon_mast_no " +
					",pct.pct_coupon_kbn " +
					",pct.pct_limit_flg " +
					",pct.pct_limit_date " +
					",pct.pct_title " +
					",pct.pct_wari_syu " +
					",gds.gds_goods_name " +
					",pct.pct_discount_kbn " +
					",pct.pct_discount_price " +
					",pct.pct_discount_percent " +
					",pct.pct_note " +
					",pct.tenpo_group_no " +
					",usal.sal_consumer_kbn AS clv_kbn " +
					",COUNT(usal.company_cd) AS clv_value1 " +
					",SUM(usal.sal_open_date - psal.sal_open_date) AS clv_value2 " +
				"FROM " +
					"p_coupon_ticket pct " +
				"LEFT JOIN " +
					"goods gds " +
				"ON " +
					"pct.company_cd = gds.company_cd AND " +
					"pct.goods_id = gds.gds_goods_id AND " +
					"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +//自動クーポンは商品で区別せず集計する（商品名を設定しない）
				"INNER JOIN ( " +//発行時売上
					"SELECT " +
						"sal3.company_cd,sal3.office_cd,sal3.sal_term_id,sal3.sales_no,sal3.sal_consumer_kbn,sal3.sal_open_date " +
					"FROM " +
						"sales sal3 " +
//					"INNER JOIN " +
//						"tenpo_group_mapping tgm3 " +
//					"ON " +
//						"sal3.office_cd = tgm3.office_cd AND " +
//						"tgm3.tenpo_group_no = /*schTenpoGroupNo*/ " +
					"WHERE " +
						"sal3.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +
				") psal " +
				"ON " +
					"pct.company_cd = psal.company_cd AND " +
					"pct.office_cd = psal.office_cd AND " +
					"pct.term_id = psal.sal_term_id AND " +
					"pct.pct_issue_sales_no = psal.sales_no " +
				"INNER JOIN ( " +//使用時売上
					"SELECT " +
						"pcth2.company_cd,pcth2.office_cd,pcth2.term_id,pcth2.pct_print_coupon_no,sal4.sal_consumer_kbn,sal4.sal_open_date " +
					"FROM " +
						"p_coupon_ticket_history pcth2 " +
					"INNER JOIN " +
						"sales sal4 " +
					"ON " +
						"sal4.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"pcth2.company_cd = sal4.company_cd AND " +
						"pcth2.pct_use_sales_no = sal4.sales_no AND " +
						"pcth2.pct_use_office_cd = sal4.office_cd AND " +
						"pcth2.pct_use_term_id = sal4.sal_term_id " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm4 " +
					"ON " +
						"sal4.office_cd = tgm4.office_cd AND " +
						"tgm4.tenpo_group_no = /*schTenpoGroupNo*/ " +
					"WHERE " +
						"sal4.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
						"/*IF consumerFlg == true*/ " +//消費者種別指定の時、消費者種別を限定する
						"AND " +
							"/*IF consumerKbn != null*/" +
								"sal4.sal_consumer_kbn = /*consumerKbn*/ " +
							"-- ELSE " +
								"sal4.sal_consumer_kbn IS NULL " +
							"/*END*/ " +
						"/*END*/ " +
				") usal " +
				"ON " +
					"pct.company_cd = usal.company_cd AND " +
					"pct.office_cd = usal.office_cd AND " +
					"pct.term_id = usal.term_id AND " +
					"pct.pct_print_coupon_no = usal.pct_print_coupon_no " +
				"WHERE " +
					"pct.company_cd = /*companyCd*/ AND " +
					"(pct.pct_limit_flg = false OR " +
					" /*staTime*/ <= pct.pct_limit_date) " +//無期限または期限内

					"GROUP BY " +
					" pct.company_cd " +
					",pct.office_cd " +
					",pct.term_id " +
					",pct.pct_print_coupon_no " +
					",pct.pct_issue_sales_no " +
					",pct.pct_coupon_mast_no " +
					",pct.pct_coupon_kbn " +
					",pct.pct_limit_flg " +
					",pct.pct_limit_date " +
					",pct.pct_title " +
					",pct.pct_wari_syu " +
					",gds.gds_goods_name " +
					",pct.pct_discount_kbn " +
					",pct.pct_discount_price " +
					",pct.pct_discount_percent " +
					",pct.pct_note " +
					",pct.tenpo_group_no " +
					",usal.sal_consumer_kbn " +
					") pct1 " +

				"WHERE " +
				"pct1.company_cd = /*companyCd*/ AND " +
				"(pct1.pct_limit_flg = false OR " +
				" /*staTime*/ <= pct1.pct_limit_date) AND " +//無期限または期限内


				"NOT EXISTS( " +//使用済み（分析開始前に使用したクーポン）を除く
					"SELECT " +
						"* " +
					"FROM " +
						"p_coupon_ticket_history pcth1 " +
					"INNER JOIN " +
						"sales sal1 " +
					"ON " +
						"pcth1.company_cd = sal1.company_cd AND " +
						"pcth1.pct_use_sales_no = sal1.sales_no AND " +
						"pcth1.pct_use_office_cd = sal1.office_cd AND " +
						"pcth1.pct_use_term_id = sal1.sal_term_id " +
					"WHERE " +
						"pct1.company_cd = pcth1.company_cd AND " +
						"pct1.office_cd = pcth1.office_cd AND " +
						"pct1.term_id = pcth1.term_id AND " +
						"pct1.pct_print_coupon_no = pcth1.pct_print_coupon_no AND " +
						"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal1.sal_open_date < /*staTime*/ " +
				") AND " +
				"EXISTS (" +//分析終了前に発行していること（分析期間後発行は除く）
					"SELECT " +
						"* " +
					"FROM " +
						"sales sal2 " +
					"WHERE " +
						"pct1.company_cd = sal2.company_cd AND " +
						"pct1.office_cd = sal2.office_cd AND " +
						"pct1.term_id = sal2.sal_term_id AND " +
						"pct1.pct_issue_sales_no = sal2.sales_no AND " +
						"sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal2.sal_open_date <= /*endTime*/ " +
				") AND " +
				"EXISTS( " +//選択された店舗グループ以下の店舗で使用可能なクーポンであること
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm1 " +
						"INNER JOIN " +
							"tenpo_group_mapping tgm2 " +
						"ON " +
							"tgm1.office_cd = tgm2.office_cd " +
					"WHERE " +
						"tgm1.tenpo_group_no = /*schTenpoGroupNo*/ AND " +
						"tgm2.tenpo_group_no = pct1.tenpo_group_no " +
				") " +
				"/*IF clDto != null*/ " +//クーポン指定の時、クーポンを限定する
				"AND " +
				"pct1.pct_coupon_mast_no = /*clDto.pctCouponMastNo*/ AND " +
				"pct1.pct_limit_flg = /*clDto.pctLimitFlg*/ AND " +
				"/*IF clDto.pctTitle != null*/ pct1.pct_title = /*clDto.pctTitle*/ -- ELSE pct1.pct_title IS NULL /*END*/ AND " +
				"/*IF clDto.pctCouponKbn != null*/ pct1.pct_coupon_kbn = /*clDto.pctCouponKbn*/ -- ELSE pct1.pct_coupon_kbn IS NULL /*END*/ AND " +
				"/*IF clDto.pctLimitDate != null*/ pct1.pct_limit_date = /*clDto.pctLimitDate*/ -- ELSE pct1.pct_limit_date IS NULL /*END*/ AND " +
				"/*IF clDto.pctWariSyu != null*/ pct1.pct_wari_syu = /*clDto.pctWariSyu*/ -- ELSE pct1.pct_wari_syu IS NULL /*END*/ AND " +
				"/*IF clDto.pctDiscountKbn != null*/ pct1.pct_discount_kbn = /*clDto.pctDiscountKbn*/ -- ELSE pct1.pct_discount_kbn IS NULL /*END*/ AND " +
				"/*IF clDto.pctDiscountPrice != null*/ pct1.pct_discount_price = /*clDto.pctDiscountPrice*/ -- ELSE pct1.pct_discount_price IS NULL /*END*/ AND " +
				"/*IF clDto.pctDiscountPercent != null*/ pct1.pct_discount_percent = /*clDto.pctDiscountPercent*/ -- ELSE pct1.pct_discount_percent IS NULL /*END*/ AND " +
				"/*IF clDto.pctNote != null*/ pct1.pct_note = /*clDto.pctNote*/ -- ELSE pct1.pct_note IS NULL /*END*/ AND " +
				"/*IF clDto.gdsGoodsName != null*/ pct1.gds_goods_name = /*clDto.gdsGoodsName*/ -- ELSE pct1.gds_goods_name IS NULL /*END*/ " +
				"/*END*/ " +
			"GROUP BY " +
				"pct1.pct_coupon_mast_no,pct1.pct_coupon_kbn,pct1.pct_limit_flg,pct1.pct_limit_date,pct1.pct_title,pct1.pct_wari_syu,pct1.gds_goods_name,pct1.pct_discount_kbn,pct1.pct_discount_price,pct1.pct_discount_percent,pct1.pct_note,pct1.tenpo_group_no,pct1.clv_kbn ")
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" , "consumerFlg" , "consumerKbn" , "clDto" })
	public List<CouponListValueDto> selectConsumerKbnReturn(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo,boolean consumerFlg,String consumerKbn,CouponListDto clDto);

}
