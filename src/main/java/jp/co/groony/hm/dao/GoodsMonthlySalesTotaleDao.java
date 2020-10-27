package jp.co.groony.hm.dao;


import jp.co.groony.hm.dto.GoodsMonthlySalesTotaleDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 商品別月別売上集計DAO
 * 
 * 参照機能
 * 「売上集計（商品別日別、商品別月別）」(Hmma02100STask)
 * 「商品別売上－月別」(Hmma02115Logic)
 * 「商品別売上－年別」(Hmma02117Logic)
 */
@S2Dao(bean=GoodsMonthlySalesTotaleDto.class)
public interface GoodsMonthlySalesTotaleDao {

	@Arguments({ "company_cd", "office_cd", "gmt_goods_id", "gmt_month" })
	public GoodsMonthlySalesTotaleDto selectById(Integer companyCd,
			Integer officeCd, String gmtGoodsId, String gmtMonth);

	public int insert(GoodsMonthlySalesTotaleDto goodsMonthlySalesTotaleDto);

	public int update(GoodsMonthlySalesTotaleDto goodsMonthlySalesTotaleDto);

	public int delete(GoodsMonthlySalesTotaleDto goodsMonthlySalesTotaleDto);

	/**
	 * 集計データが存在する未集計売上（当日売上、返品用）
	 * @return
	 */
	@Sql(
        "update goods_monthly_sales_totale gmt " +
        "set " +
        "gmt_amount = coalesce(gmt_amount, 0)+( " +
	        "select coalesce(sum(sad_amount), 0) from sales_details sd " +
	        " inner join sales_details_tax sdt on " +
	        "   sd.company_cd = sdt.company_cd " +
	        " and sd.office_cd = sdt.office_cd " +
	        " and sd.sad_term_id = sdt.term_id " +
	        " and sd.sales_no = sdt.sales_no " +
	        " and sd.sales_details_no = sdt.sales_details_no " +
	        "where " +
	        "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
	        "and (sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false) " +
	        "and sd.company_cd = gmt.company_cd " +
	        "and sd.office_cd = gmt.office_cd " +
	        "and sd.sad_goods_id = gmt.gmt_goods_id " +
	        "and sd.sad_goods_group = gmt.gmt_goods_group " +
	        "and to_char(sd.sad_open_date, 'YYYYMM') = gmt.gmt_month " +
	        "AND sd.sad_open_date != current_date), " + //当日は含めない
        "gmt_sale_price = coalesce(gmt_sale_price, 0)+( " +
	        "select coalesce(sum(sad_sale_proceeds), 0) from sales_details sd " +
	        " inner join sales_details_tax sdt on " +
	        "   sd.company_cd = sdt.company_cd " +
	        " and sd.office_cd = sdt.office_cd " +
	        " and sd.sad_term_id = sdt.term_id " +
	        " and sd.sales_no = sdt.sales_no " +
	        " and sd.sales_details_no = sdt.sales_details_no " +
	        "where " +
	        "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
	        "and (sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false) " +
	        "and sd.company_cd = gmt.company_cd " +
	        "and sd.office_cd = gmt.office_cd " +
	        "and sd.sad_goods_id = gmt.gmt_goods_id " +
	        "and sd.sad_goods_group = gmt.gmt_goods_group " +
	        "and to_char(sd.sad_open_date, 'YYYYMM') = gmt.gmt_month " +
	        "AND sd.sad_open_date != current_date), " + //当日は含めない
        "gmt_consumption_tax = coalesce(gmt_consumption_tax, 0)+( " +
	        "select coalesce(sum(sdt.consumption_tax), 0) from sales_details sd " +
	        " inner join sales_details_tax sdt on " +
	        "   sd.company_cd = sdt.company_cd " +
	        " and sd.office_cd = sdt.office_cd " +
	        " and sd.sad_term_id = sdt.term_id " +
	        " and sd.sales_no = sdt.sales_no " +
	        " and sd.sales_details_no = sdt.sales_details_no " +
	        "where " +
	        "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
	        "and (sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false) " +
	        "and sd.company_cd = gmt.company_cd " +
	        "and sd.office_cd = gmt.office_cd " +
	        "and sd.sad_goods_id = gmt.gmt_goods_id " +
	        "and sd.sad_goods_group = gmt.gmt_goods_group " +
	        "and to_char(sd.sad_open_date, 'YYYYMM') = gmt.gmt_month " +
	        "AND sd.sad_open_date != current_date) " + //当日は含めない
        "where " +
	        "exists (select 1 from sales_details sd " +
                " inner join sales_details_tax sdt on " +
                " sd.company_cd = sdt.company_cd and sd.office_cd = sdt.office_cd and sd.sad_term_id = sdt.term_id " +
                " and sd.sales_no = sdt.sales_no and sd.sales_details_no = sdt.sales_details_no " +
		        "where " +
		        "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
		        "and (sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false) " +
		        "and sd.company_cd = gmt.company_cd " +
		        "and sd.office_cd = gmt.office_cd " +
		        "and sd.sad_goods_id = gmt.gmt_goods_id " +
		        "and sd.sad_goods_group = gmt.gmt_goods_group " +
		        "and to_char(sd.sad_open_date, 'YYYYMM') = gmt.gmt_month " +
		        "AND sd.sad_open_date != current_date) " + //当日は含めない
		"/*IF companyCd != null*/ and gmt.company_cd = /*companyCd*//*END*/"
		)
	@Arguments( { "targetDateStr", "companyCd" })
	public int updateTotal(String targetDateStr, Integer companyCd);

	/**
	 * 集計データが存在しない未集計売上（新規売上）
	 * @return
	 */
	@Sql(
        "insert into goods_monthly_sales_totale " +
	        "(company_cd, " +
	        "office_cd, " +
	        "gmt_goods_id, " +
	        "gmt_goods_group, " +
	        "gmt_month, " +
	        "gmt_amount, " +
	        "gmt_sale_price, " +
	        "gmt_consumption_tax) " +
        "select " +
	        "sd.company_cd, " +
	        "sd.office_cd, " +
	        "sd.sad_goods_id, " +
	        "sd.sad_goods_group, " +
	        "to_char(sad_open_date, 'YYYYMM'), " +
	        "sum(sad_amount), " +
	        "sum(sad_sale_proceeds) " +
	        ",sum(sdt.consumption_tax) " +
        "from " +
	        "sales_details sd " +
	        " inner join sales_details_tax sdt on " +
	        "   sd.company_cd = sdt.company_cd " +
	        " and sd.office_cd = sdt.office_cd " +
	        " and sd.sad_term_id = sdt.term_id " +
	        " and sd.sales_no = sdt.sales_no " +
	        " and sd.sales_details_no = sdt.sales_details_no " +
        "where " +
	        "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
			"/*IF companyCd != null*/ and sd.company_cd = /*companyCd*/ /*END*/" +
	        "and (sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false) " +
	        "and not exists (select 1 from goods_monthly_sales_totale gmt " +
		        "where " +
		        "sd.company_cd = gmt.company_cd " +
		        "and sd.office_cd = gmt.office_cd " +
		        "and sd.sad_goods_id = gmt.gmt_goods_id " +
		        "and sd.sad_goods_group = gmt.gmt_goods_group " +
		        "and to_char(sd.sad_open_date, 'YYYYMM') = gmt.gmt_month) " +
	        "AND sd.sad_open_date != current_date " + //当日は含めない
        "group by sd.company_cd, sd.office_cd, sd.sad_goods_id, sd.sad_goods_group, to_char(sd.sad_open_date, 'YYYYMM')"

		)
	@Arguments( { "targetDateStr", "companyCd" })
	public int insertTotal(String targetDateStr, Integer companyCd);

	/**
	 * 購入客数更新
	 * @return
	 */
	@Sql(
        "UPDATE goods_monthly_sales_totale gmst " +
        "   SET gmt_head_count = gmst.gmt_head_count + s.gmt_head_count " +
        "FROM ( " +
        "SELECT " +
        "  sd.company_cd, sd.office_cd " +
        "  ,sd.sad_goods_id AS gmt_goods_id " +
        "  ,to_char(sd.sad_open_date, 'YYYYMM') AS gmt_month " +
        "  ,sd.sad_goods_group AS gmt_goods_group " +
        "  ,COALESCE(SUM(s.sal_head_count), 0) AS gmt_head_count " +
        "FROM sales s " +

		"INNER JOIN ( " +
		"SELECT sd.company_cd, sd.office_cd, sd.sad_term_id, sd.sales_no, sd.sad_goods_id, sd.sad_open_date, sd.sad_goods_group "+
		"FROM sales_details sd " +

		"INNER JOIN sales_details_tax sdt " +
		"ON sd.company_cd = sdt.company_cd " +
		"AND sd.office_cd = sdt.office_cd " +
		"AND sd.sad_term_id = sdt.term_id " +
		"AND sd.sales_no = sdt.sales_no " +
		"AND sd.sales_details_no = sdt.sales_details_no " +

		"WHERE to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
		"/*IF companyCd != null*/ AND sd.company_cd = /*companyCd*/ /*END*/ " +
		"AND (sad_goods_monthly_sales_totale_flg is null or sad_goods_monthly_sales_totale_flg = false) " +
		"AND sd.sad_open_date != current_date " +
		"GROUP BY sd.company_cd, sd.office_cd, sd.sad_term_id, sd.sales_no, sd.sad_goods_id, sd.sad_open_date, sd.sad_goods_group ) sd " +
		"ON s.company_cd = sd.company_cd " +
		"AND s.office_cd = sd.office_cd " +
		"AND s.sal_term_id = sd.sad_term_id " +
		"AND s.sales_no = sd.sales_no " +
		"/*IF companyCd != null*/ AND sd.company_cd = /*companyCd*/ /*END*/ " +

		"/*IF companyCd != null*/ WHERE sd.company_cd = /*companyCd*/ /*END*/ " +
		"GROUP BY sd.company_cd, sd.office_cd, sd.sad_goods_id, to_char(sd.sad_open_date, 'YYYYMM'), sad_goods_group " +
		"HAVING COALESCE(SUM(s.sal_head_count), 0) != 0) s " +
		"WHERE gmst.company_cd = s.company_cd " +
		"AND gmst.office_cd = s.office_cd " +
		"AND gmst.gmt_goods_id = s.gmt_goods_id " +
		"AND gmst.gmt_month = s.gmt_month " +
		"AND gmst.gmt_goods_group = s.gmt_goods_group "
	)
	@Arguments( { "targetDateStr", "companyCd" })
	public int updateHeadCount(String targetDateStr, Integer companyCd);
}
