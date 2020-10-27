package jp.co.groony.hm.dao;

import java.util.Date;

import jp.co.groony.hm.dto.GoodsDailySalesJissekiTotaleDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=GoodsDailySalesJissekiTotaleDto.class)
public interface GoodsDailySalesJissekiTotaleDao {

	@Arguments({ "company_cd", "office_cd", "gdt_goods_id", "gdt_date" })
	public GoodsDailySalesJissekiTotaleDto selectById(Integer companyCd,
			Integer officeCd, String gdtGoodsId, Date gdtDate);

	public int insert(GoodsDailySalesJissekiTotaleDto goodsDailySalesJissekiTotaleDto);

	public int update(GoodsDailySalesJissekiTotaleDto goodsDailySalesJissekiTotaleDto);

	public int delete(GoodsDailySalesJissekiTotaleDto goodsDailySalesJissekiTotaleDto);

	/**
	 * 集計データが存在する未集計売上（当日売上、返品用）
	 * @return
	 */
	@Sql(
        "update goods_daily_sales_totale gdt " +
        "set " +
            "gdt_amount = coalesce(gdt_amount, 0)+( " +
                "select coalesce(sum(sad_amount), 0) from sales_details sd " +
                " inner join sales_details_tax sdt on " +
                " sd.company_cd = sdt.company_cd and sd.office_cd = sdt.office_cd and sd.sad_term_id = sdt.term_id " +
                " and sd.sales_no = sdt.sales_no and sd.sales_details_no = sdt.sales_details_no " +
                "where " +
                    "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
                "and (sad_goods_daily_sales_totale_flg is null or sad_goods_daily_sales_totale_flg = false) " +
                "and sd.company_cd = gdt.company_cd " +
                "and sd.office_cd = gdt.office_cd " +
                "and sd.sad_goods_id = gdt.gdt_goods_id " +
                "and sd.sad_goods_group = gdt.gdt_goods_group " +
                "and sd.sad_open_date = gdt.gdt_date " +
                "and sdt.consumption_tax_kbn = gdt.gdt_consumption_tax_kbn " +
                "and sdt.consumption_tax_rate = gdt.gdt_consumption_tax_rate " +
                ")," +
            "gdt_sale_price = coalesce(gdt_sale_price, 0)+( " +
                "select coalesce(sum(sad_sale_proceeds), 0) from sales_details sd " +
                " inner join sales_details_tax sdt on " +
                " sd.company_cd = sdt.company_cd and sd.office_cd = sdt.office_cd and sd.sad_term_id = sdt.term_id " +
                " and sd.sales_no = sdt.sales_no and sd.sales_details_no = sdt.sales_details_no " +
                "where " +
                    "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
                "and (sad_goods_daily_sales_totale_flg is null or sad_goods_daily_sales_totale_flg = false) " +
                "and sd.company_cd = gdt.company_cd " +
                "and sd.office_cd = gdt.office_cd " +
                "and sd.sad_goods_id = gdt.gdt_goods_id " +
                "and sd.sad_goods_group = gdt.gdt_goods_group " +
                "and sd.sad_open_date = gdt.gdt_date " +
                "and sdt.consumption_tax_kbn = gdt.gdt_consumption_tax_kbn " +
                "and sdt.consumption_tax_rate = gdt.gdt_consumption_tax_rate " +
                ")," +
            "gdt_consumption_tax = coalesce(gdt_consumption_tax, 0)+( " +
                "select coalesce(sum(sdt.consumption_tax), 0) from sales_details sd " +
                    "left join sales_details_tax sdt " +
                    "on sd.company_cd = sdt.company_cd " +
                    "and sd.office_cd = sdt.office_cd " +
                    "and sd.sad_term_id = sdt.term_id " +
                    "and sd.sales_no = sdt.sales_no " +
                    "and sd.sales_details_no = sdt.sales_details_no " +
                "where " +
                    "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
                "and (sd.sad_goods_daily_sales_totale_flg is null or sd.sad_goods_daily_sales_totale_flg = false) " +
                "and sd.company_cd = gdt.company_cd " +
                "and sd.office_cd = gdt.office_cd " +
                "and sd.sad_goods_id = gdt.gdt_goods_id " +
                "and sd.sad_goods_group = gdt.gdt_goods_group " +
                "and sd.sad_open_date = gdt.gdt_date " +
                "and sdt.consumption_tax_kbn = gdt.gdt_consumption_tax_kbn " +
                "and sdt.consumption_tax_rate = gdt.gdt_consumption_tax_rate " +
                ") " +
        "where " +
        "exists (select 1 from sales_details sd " +
        " inner join sales_details_tax sdt on " +
        " sd.company_cd = sdt.company_cd and sd.office_cd = sdt.office_cd and sd.sad_term_id = sdt.term_id " +
        " and sd.sales_no = sdt.sales_no and sd.sales_details_no = sdt.sales_details_no " +
        "where " +
        "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
        "and (sad_goods_daily_sales_totale_flg is null or sad_goods_daily_sales_totale_flg = false) " +
        "and sd.company_cd = gdt.company_cd " +
        "and sd.office_cd = gdt.office_cd " +
        "and sd.sad_goods_id = gdt.gdt_goods_id " +
        "and sd.sad_goods_group = gdt.gdt_goods_group " +
        "and sd.sad_open_date = gdt.gdt_date " +
        "and sdt.consumption_tax_kbn = gdt.gdt_consumption_tax_kbn " +
        "and sdt.consumption_tax_rate = gdt.gdt_consumption_tax_rate " +
        ") " +
		"/*IF companyCd != null*/ and gdt.company_cd = /*companyCd*//*END*/"
		)
	@Arguments( { "targetDateStr", "companyCd" })
	public int updateTotal(String targetDateStr, Integer companyCd);

	/**
	 * 集計データが存在しない未集計売上（新規売上）
	 * @return
	 */
	@Sql(
        "insert into goods_daily_sales_totale " +
            "(company_cd, " +
            "office_cd, " +
            "gdt_goods_id, " +
            "gdt_goods_group, " +
            "gdt_date, " +
            "gdt_amount, " +
            "gdt_sale_price, " +
            "gdt_consumption_tax, " +
            "gdt_consumption_tax_kbn, " +
            "gdt_consumption_tax_rate) " +
        "select " +
            "sd.company_cd, " +
            "sd.office_cd, " +
            "sd.sad_goods_id, " +
            "sd.sad_goods_group, " +
            "sd.sad_open_date, " +
            "sum(sd.sad_amount), " +
            "sum(sd.sad_sale_proceeds), " +
            "sum(sdt.consumption_tax), " +
            "sdt.consumption_tax_kbn, " +
            "sdt.consumption_tax_rate " +
        "from " +
            "sales_details sd " +
            "inner join sales_details_tax sdt " +
                "on sd.company_cd = sdt.company_cd " +
                "and sd.office_cd = sdt.office_cd " +
                "and sd.sad_term_id = sdt.term_id " +
                "and sd.sales_no = sdt.sales_no " +
                "and sd.sales_details_no = sdt.sales_details_no " +
        "where " +
            "to_char(sd.upd_date, 'YYYYMMDDHH24MISSMS') <= /*targetDateStr*/ " +
            "/*IF companyCd != null*/ and sd.company_cd = /*companyCd*/ /*END*/" +
        "and (sd.sad_goods_daily_sales_totale_flg is null or sd.sad_goods_daily_sales_totale_flg = false) " +
        "and not exists (select 1 from goods_daily_sales_totale gdt " +
            "where " +
                "sd.company_cd = gdt.company_cd " +
            "and sd.office_cd = gdt.office_cd " +
            "and sd.sad_goods_id = gdt.gdt_goods_id " +
            "and sd.sad_goods_group = gdt.gdt_goods_group " +
            "and sd.sad_open_date = gdt.gdt_date " +
            "and sdt.consumption_tax_kbn = gdt.gdt_consumption_tax_kbn " +
            "and sdt.consumption_tax_rate = gdt.gdt_consumption_tax_rate " +
            ") " +
        "group by sd.company_cd, sd.office_cd, sd.sad_goods_id, sd.sad_goods_group, sd.sad_open_date, " +
            "sdt.consumption_tax_kbn, sdt.consumption_tax_rate"

		)
	@Arguments( { "targetDateStr", "companyCd" })
	public int insertTotal(String targetDateStr, Integer companyCd);

}
