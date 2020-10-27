/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsRankByConsumerKbnDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=GoodsRankByConsumerKbnDto.class)
public interface GoodsRankByConsumerKbnDao {

	/**
	 * @return
	 */
	public GoodsRankByConsumerKbnDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param grcConsumerKbn
	 * @param grcGoodsId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "grc_consumer_kbn", "grc_goods_id" })
	public GoodsRankByConsumerKbnDto selectById(Integer companyCd,
			Integer officeCd, String grcConsumerKbn, String grcGoodsId);

	/**
	 * @param goodsRankByConsumerKbnDto
	 * @return
	 */
	public int insert(GoodsRankByConsumerKbnDto goodsRankByConsumerKbnDto);

	/**
	 * @param goodsRankByConsumerKbnDto
	 * @return
	 */
	public int update(GoodsRankByConsumerKbnDto goodsRankByConsumerKbnDto);

	/**
	 * @param goodsRankByConsumerKbnDto
	 * @return
	 */
	public int delete(GoodsRankByConsumerKbnDto goodsRankByConsumerKbnDto);

	/**
	 * 会社コードで削除
	 * @param 会社コード
	 * @return 件数
	 */
	@Sql(
			"delete from goods_rank_by_consumer_kbn where company_cd = /*companycd*/"
		)
		@Arguments({ "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 会社、店舗、消費者区分ごとにinsert
	 * @param 会社コード
	 * @return 件数
	 */
	@Sql(
            "insert into goods_rank_by_consumer_kbn (company_cd, office_cd, grc_consumer_kbn, grc_amount, grc_goods_id, reg_user, reg_date, upd_user, upd_date) " +
            "(select " +
            "s.company_cd, " +
            "s.office_cd, " +
            "s.sal_consumer_kbn, " +
            "coalesce( sum( sd.sad_amount ), 0 ) as amount_cnt, " +
            "sd.sad_goods_id, " +
            "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
            "current_timestamp, " +
            "'" + HmConst.BATCH_SYSTEM_USERID + "', " +
            "current_timestamp " +
            "from " +
            "sales s, sales_details sd, goods gd " +
            "INNER JOIN goods_details gdet ON gdet.company_cd = gd.company_cd AND gdet.gdd_goods_id = gd.gds_goods_id AND gdet.office_cd = /*officeCd*/ " +
            "where " +
            "s.company_cd = /*companyCd*/ " +
            "and s.office_cd = /*officeCd*/ " +
            "and s.sal_consumer_kbn = /*consumerKbn*/ " +
            "and s.company_cd = sd.company_cd " +
            "and s.office_cd = sd.office_cd " +
            "and s.sal_term_id = sd.sad_term_id " +
            "and s.sales_no = sd.sales_no " +
            "and sd.company_cd = gd.company_cd " +
            "and sd.sad_goods_id = gd.gds_goods_id " +
            "and gd.gds_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +
            "and (to_char(sal_open_date, 'yyyymmdd') between to_char( current_timestamp + '-1 months', 'yyyymmdd') and to_char( current_timestamp, 'yyyymmdd')) " +
            "group by s.company_cd, s.office_cd, s.sal_consumer_kbn, sd.sad_goods_id " +
            "HAVING COALESCE( SUM( sd.sad_amount ), 0 ) > 0 " +
            "order by coalesce( sum( sd.sad_amount ), 0 ) desc ,random() limit 3)"
		)
		@Arguments({ "companyCd", "officeCd", "consumerKbn" })
	public int insertBySelect(Integer companyCd, Integer officeCd, String consumerKbn);

}
