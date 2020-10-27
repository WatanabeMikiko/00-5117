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
 * クーポン一覧取得
 * @author shirokawa
 *
 */
@S2Dao(bean=CouponListDto.class)
public interface CouponListDao{
	
	/**
	 * @return
	 */
	@Sql(	"SELECT " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no " +
			"FROM " +
				"p_coupon_ticket pct " +
			"LEFT JOIN " +
				"goods gds " +
			"ON " +
				"pct.company_cd = gds.company_cd AND " +
				"pct.goods_id = gds.gds_goods_id AND " +
				"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +//自動クーポンは商品で区別せず集計する（商品名を設定しない）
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
			"GROUP BY " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no ") 
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" })
	public List<CouponListDto> selectByCompanyCdStaTimeEndTime(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo);
	
	
	/**
	 * @return
	 */
	@Sql(	"SELECT " +
				"pct.pct_coupon_mast_no,pct.pct_coupon_kbn,pct.pct_limit_flg,pct.pct_limit_date,pct.pct_title,pct.pct_wari_syu,gds.gds_goods_name,pct.pct_discount_kbn,pct.pct_discount_price,pct.pct_discount_percent,pct.pct_note,pct.tenpo_group_no " +
			"FROM " +
				"p_coupon_ticket pct " +
				"LEFT JOIN " +
					"goods gds " +
				"ON " +
					"pct.company_cd = gds.company_cd AND " +
					"pct.goods_id = gds.gds_goods_id AND " +
					"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +
			"WHERE " +
				"pct.company_cd = /*companyCd*/ AND " +
				"pct.office_cd = /*officeCd*/ AND " +
				"pct.term_id = /*termId*/ AND " +
				"pct.pct_print_coupon_no = /*pctPrintCouponNo*/ ") 
	@Arguments( { "companyCd", "officeCd", "termId", "pctPrintCouponNo" })
	public CouponListDto selectById(Integer companyCd, Integer officeCd,String termId, Integer pctPrintCouponNo);

}
