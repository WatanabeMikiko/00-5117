/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 消費者種別別売上
 * @author shirokawa
 *
 */
@S2Dao(bean=ConsumerSalesDto.class)
public interface ConsumerSalesDao{
	
	/**
	 * @return
	 */
	@Sql(	"SELECT " +
				"sal.sal_consumer_kbn,SUM(sal.sal_head_count) AS cs_count,SUM(sal.sal_total) AS cs_total " +
			"FROM (" +
				"SELECT " +
					"sal1.company_cd,sal1.office_cd,sal1.sal_term_id,sal1.sales_no,sal1.sal_consumer_kbn,SUM(sal2.sal_head_count) AS sal_head_count,SUM(sal2.sal_total) AS sal_total " +
				"FROM " +
					"sales sal1 " +//sal1は同一組の来店人数≠0となる売上（基本的な情報（消費者種別等）はこれを使用）
				"INNER JOIN " +
					"tenpo_group_mapping tgm " +
				"ON " +
					"sal1.office_cd = tgm.office_cd AND " +
					"tgm.tenpo_group_no = /*schTenpoGroupNo*/ " +
				"INNER JOIN " +
					"sales sal2 " +//sal2は同一組の集計用
				"ON " +
					"sal1.company_cd = /*companyCd*/ AND " +
					"sal2.company_cd = /*companyCd*/ AND " +
					"sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
					"sal1.company_cd = sal2.company_cd AND " +
					"sal1.office_cd = sal2.office_cd AND " +
					"sal1.sal_term_id = sal2.sal_term_id AND " +
					"sal1.sal_group_no = sal2.sal_group_no " +
				"WHERE " +
					"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
					"sal1.sal_head_count != 0 AND " +
					"sal1.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
				"GROUP BY " +
					"sal1.company_cd,sal1.office_cd,sal1.sal_term_id,sal1.sales_no,sal1.sal_consumer_kbn " +
			") sal " +
			"GROUP BY " +
				"sal.sal_consumer_kbn ") 
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" })
	public List<ConsumerSalesDto> selectConsumerSales(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo);

	/**
	 * @return
	 */
	@Sql(	"SELECT " +
				"pctsal.sal_consumer_kbn,SUM(pctsal.sal_head_count) AS cs_count,SUM(pctsal.sal_total) AS cs_total " +
			"FROM (" +
				"SELECT " +
					"DISTINCT " +
						"sal.company_cd,sal.sales_no,sal.sal_office_cd,sal.sal_term_id," +
						"sal.sal_consumer_kbn,sal.sal_head_count,sal.sal_total " +
				"FROM (" +
					"SELECT " +
						"pcth.company_cd,pcth.pct_print_coupon_no,pcth.pct_print_coupon_history_no,pcth.office_cd,pcth.term_id," +
						"sal2.sales_no,sal2.office_cd AS sal_office_cd,sal2.sal_term_id," +
						"sal2.sal_consumer_kbn,SUM(sal3.sal_head_count) AS sal_head_count,SUM(sal3.sal_total) AS sal_total " +
					"FROM " +
						"p_coupon_ticket_history pcth " +
					"INNER JOIN " +
						"sales sal1 " +
					"ON " +
						"sal1.company_cd = /*companyCd*/ AND " +
						"sal1.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"pcth.company_cd = sal1.company_cd AND " +
						"pcth.pct_use_sales_no = sal1.sales_no AND " +
						"pcth.pct_use_office_cd = sal1.office_cd AND " +
						"pcth.pct_use_term_id = sal1.sal_term_id " +
					"INNER JOIN " +
						"sales sal2 " +//sal2は同一組の来店人数≠0となる売上（基本的な情報（消費者種別等）はこれを使用）
					"ON " +
						"sal2.company_cd = /*companyCd*/ AND " +
						"sal2.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal1.company_cd = sal2.company_cd AND " +
						"sal1.office_cd = sal2.office_cd AND " +
						"sal1.sal_term_id = sal2.sal_term_id AND " +
						"sal1.sal_group_no = sal2.sal_group_no AND " +
						"sal2.sal_head_count != 0 AND " +
						"sal2.sal_open_date BETWEEN /*staTime*/ AND /*endTime*/ " +
					"INNER JOIN " +
						"tenpo_group_mapping tgm " +
					"ON " +
						"sal2.office_cd = tgm.office_cd AND " +
						"tgm.tenpo_group_no = /*schTenpoGroupNo*/ " +
					"INNER JOIN " +
						"sales sal3 " +//sal3は同一組の集計用
					"ON " +
						"sal3.company_cd = /*companyCd*/ AND " +
						"sal3.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' AND " +
						"sal1.company_cd = sal3.company_cd AND " +
						"sal1.office_cd = sal3.office_cd AND " +
						"sal1.sal_term_id = sal3.sal_term_id AND " +
						"sal1.sal_group_no = sal3.sal_group_no " +
					"GROUP BY " +
						"pcth.company_cd,pcth.pct_print_coupon_no,pcth.pct_print_coupon_history_no,pcth.office_cd,pcth.term_id," +
						"sal2.company_cd,sal2.sales_no,sal2.office_cd,sal2.sal_term_id,sal2.sal_consumer_kbn " +
				") sal " +
			") pctsal " +
			"GROUP BY " +
				"pctsal.sal_consumer_kbn ") 
	@Arguments( { "companyCd" , "staTime" , "endTime" , "schTenpoGroupNo" })
	public List<ConsumerSalesDto> selectCouponConsumerSales(Integer companyCd,Timestamp staTime,Timestamp endTime,Integer schTenpoGroupNo);
		
}
