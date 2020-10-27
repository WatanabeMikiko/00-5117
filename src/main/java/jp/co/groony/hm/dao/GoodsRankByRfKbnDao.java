/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsRankByRfKbnDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=GoodsRankByRfKbnDto.class)
public interface GoodsRankByRfKbnDao {

	/**
	 * @return
	 */
	public GoodsRankByRfKbnDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param grrRfKbn
	 * @param grrGoodsId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "grr_rf_kbn", "grr_goods_id" })
	public GoodsRankByRfKbnDto selectById(Integer companyCd, Integer officeCd,
			String grrRfKbn, String grrGoodsId);

	/**
	 * @param goodsRankByRfKbnDto
	 * @return
	 */
	public int insert(GoodsRankByRfKbnDto goodsRankByRfKbnDto);

	/**
	 * @param goodsRankByRfKbnDto
	 * @return
	 */
	public int update(GoodsRankByRfKbnDto goodsRankByRfKbnDto);

	/**
	 * @param goodsRankByRfKbnDto
	 * @return
	 */
	public int delete(GoodsRankByRfKbnDto goodsRankByRfKbnDto);

	/**
	 * 会社コードで削除
	 * @param 会社コード
	 * @return 件数
	 */
	@Sql(
			"delete from goods_rank_by_rf_kbn where company_cd = /*companycd*/"
		)
		@Arguments({ "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 会社、店舗、消費者区分ごとにinsert
	 * @param 会社コード
	 * @return 件数
	 */
	@Sql(
        "insert into goods_rank_by_rf_kbn (company_cd, office_cd, grr_rf_kbn, grr_amount, grr_goods_id, reg_user, reg_date, upd_user, upd_date) " +
        "(select " +
        "s.company_cd, " +
        "s.office_cd, " +
        "/*rfKbn*/, " +
        "coalesce( sum( sd.sad_amount ), 0 ) as amount_cnt, " +
        "sd.sad_goods_id, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp, " +
        "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
        "current_timestamp " +
        "from " +
        "sales s, sales_details sd, goods gd " +
        "INNER JOIN goods_details gdet ON gdet.company_cd = gd.company_cd AND gdet.gdd_goods_id = gd.gds_goods_id AND gdet.office_cd = /*officeCd*/ " +
        ", " +
        "( " +
        "select " +
        "sales.sal_kaiin_no as kaiin_no " +
        "from  " +
        "sales " +
        "where " +
        "sales.company_cd = /*companyCd*/ " +
        "and sales.sal_returned_flg = '0' " +
        "and to_char(sales.sal_open_date,'yyyymmdd') between to_char( current_timestamp + '-1 months', 'yyyymmdd') and to_char( current_timestamp, 'yyyymmdd') " +
        "and sales.sal_kaiin_no is not null " +
        "and sales.office_cd = /*officeCd*/ " +
        "group by sales.sal_kaiin_no " +
        "having " +
        "true " +
        "/*IF countFrom != null*/and count(distinct( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) >= /*countFrom*//*END*/ " +
        "/*IF countTo != null*/and count(distinct( sales.office_cd || '-' || sales.sal_term_id || '-' || sales.sal_group_no )) <= /*countTo*//*END*/ " +
        "/*IF dayFrom != null*/and to_date(to_char(current_timestamp,'yyyy-mm-dd'),'yyyy-mm-dd') - to_date(to_char(max(sales.sal_open_date),'yyyy-mm-dd'),'yyyy-mm-dd') >= /*dayFrom*//*END*/ " +
        "/*IF dayTo != null*/and to_date(to_char(current_timestamp,'yyyy-mm-dd'),'yyyy-mm-dd') - to_date(to_char(max(sales.sal_open_date),'yyyy-mm-dd'),'yyyy-mm-dd') <= /*dayTo*//*END*/ " +
        ") as kaiin " +
        "where " +
        "s.company_cd = /*companyCd*/ " +
        "and s.office_cd = /*officeCd*/ " +
        "and s.company_cd = sd.company_cd " +
        "and s.office_cd = sd.office_cd " +
        "and s.sal_term_id = sd.sad_term_id " +
        "and s.sales_no = sd.sales_no " +
        "and sd.company_cd = gd.company_cd " +
        "and sd.sad_goods_id = gd.gds_goods_id " +
        "and gd.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +
        "and s.sal_kaiin_no = kaiin.kaiin_no " +
        "and (to_char(sal_open_date, 'yyyymmdd') between to_char( current_timestamp + '-1 months', 'yyyymmdd') and to_char( current_timestamp, 'yyyymmdd')) " +
        "group by s.company_cd, s.office_cd, sd.sad_goods_id " +
        "order by coalesce( sum( sd.sad_amount ), 0 ) desc, random() limit 3)"

		)
		@Arguments({ "companyCd", "officeCd", "rfKbn", "dayFrom", "dayTo", "countFrom", "countTo" })
	public int insertBySelect(Integer companyCd, Integer officeCd, String rfKbn, Integer dayFrom, Integer dayTo, Integer countFrom, Integer countTo);
}
