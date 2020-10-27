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
 * 消費者種別別 発行クーポン使用回数 DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=CouponCountDto.class)
public interface CouponCountDao{
	
	/**
	 * クーポン、時間帯指定　消費者種別別クーポン利用回数取得
	 * @return
	 */	
	@Sql(	"SELECT " +
				"usal.sal_consumer_kbn AS consumer_kbn,COUNT(usal.company_cd) AS coupon_count " +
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
					"/*IF time != null*/ AND TO_CHAR(sal4.sal_sales_date,'hh24') = /*time*/ /*END*/ " +
				"INNER JOIN " +
					"tenpo_group_mapping tgm4 " +
				"ON " +
					"sal4.office_cd = tgm4.office_cd AND " +
					"tgm4.tenpo_group_no = /*schTenpoGroupNo*/ " +
				"WHERE " +
					"sal4.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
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
				"usal.sal_consumer_kbn " +
			"HAVING " +
				"COUNT(usal.company_cd) != 0 ")
	@Arguments( { "companyCd" , "staTime" , "endTime" , "clDto" , "time" , "schTenpoGroupNo" })
	public List<CouponCountDto> selectTimeCount(Integer companyCd,Timestamp staTime,Timestamp endTime,CouponListDto clDto,String time,Integer schTenpoGroupNo);
	
}
