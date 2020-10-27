/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗比較表グループDAO
 * @author hyamada
 *
 */
@S2Dao(bean=TenpoJissekiGroupDto.class)
public interface TenpoJissekiGroupDao {

	@Sql(" SELECT " +
			"    tenpo.office_cd " +
			"   ,gg.section_cd " +
			"   ,CASE WHEN /*isZeinuki*/ THEN " +
			"      COALESCE(SUM(sd.sad_sale_proceeds), 0) - COALESCE(SUM(sdt.consumption_tax), 0) " +
			"    ELSE " +
			"      COALESCE(SUM(sd.sad_sale_proceeds), 0)  " +
			"    END AS sell_group_sales " +
			" FROM ( " +
			" 	SELECT " +
			" 	  tg.company_cd " +
			" 	 ,tgm.office_cd " +
			" 	FROM " +
			" 	 tenpo_group tg " +
			" 	INNER JOIN tenpo_group_mapping tgm ON " +
			" 	 tgm.company_cd = /*companyCd*/ " +
			" 	AND tg.tenpo_group_no = tgm.tenpo_group_no " +
			" 	WHERE " +
			" 	 tg.company_cd = /*companyCd*/ " +
			" 	AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			" 	AND EXISTS ( " +
			" 		SELECT * FROM tenpo_group_mapping tgme " +
			" 		WHERE  " +
			" 		  tgme.company_cd = /*companyCd*/ " +
			" 		AND tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
			" 		AND tgm.office_cd = tgme.office_cd " +
			" 	) " +
			" ) tenpo " +
			" LEFT OUTER JOIN sales s ON " +
			"  s.company_cd = /*companyCd*/ " +
			" AND tenpo.company_cd = s.company_cd " +
			" AND tenpo.office_cd = s.office_cd " +
			" AND to_char(s.sal_open_date,'yyyymmdd') BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			" INNER JOIN sales_details sd ON " +
			"  s.company_cd = sd.company_cd " +
			" AND s.office_cd = sd.office_cd " +
			" AND s.sal_term_id = sd.sad_term_id " +
			" AND s.sales_no = sd.sales_no " +
			" LEFT OUTER JOIN sales_details_tax sdt ON " +
			"   sd.company_cd = sdt.company_cd " +
			" AND sd.office_cd = sdt.office_cd " +
			" AND sd.sad_term_id = sdt.term_id " +
			" AND sd.sales_no = sdt.sales_no " +
			" AND sd.sales_details_no = sdt.sales_details_no " +
			" INNER JOIN goods_group gg ON " +
			"  sd.company_cd = gg.company_cd " +
			" AND sd.sad_goods_group = gg.goods_group " +
			" INNER JOIN goods_section gs ON " +
			"  gg.company_cd = gs.company_cd " +
			" AND gg.section_cd = gs.section_cd " +
			" GROUP BY " +
			"    tenpo.office_cd " +
			"   ,gg.section_cd " +
			"   ,gs.dsp_order " +
			" ORDER BY  " +
			"  tenpo.office_cd, gs.dsp_order")
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki" })
	public List<TenpoJissekiGroupDto> selectSectionJisseki(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki);

	/**
	 * 集計テーブルから部門ごとの売上を取得する
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param startOpenDate
	 * @param endOpenDate
	 * @param isZeinuki
	 * @return
	 */
	@Sql(" SELECT " +
			"    tenpo.office_cd " +
			"   ,gg.section_cd " +
			"   ,CASE WHEN /*isZeinuki*/ THEN " +
			"      COALESCE(SUM(sgds.sell_group_sales), 0) - COALESCE(SUM(sgds.sell_group_sales_tax), 0)  " +
			"    ELSE " +
			"      COALESCE(SUM(sgds.sell_group_sales), 0)  " +
			"   END AS sell_group_sales " +
			" FROM ( " +
			" 	SELECT " +
			" 	  tg.company_cd " +
			" 	 ,tgm.office_cd " +
			" 	FROM " +
			" 	 tenpo_group tg " +
			" 	INNER JOIN tenpo_group_mapping tgm ON " +
			" 	 tgm.company_cd = /*companyCd*/ " +
			" 	AND tg.tenpo_group_no = tgm.tenpo_group_no " +
			" 	WHERE " +
			" 	 tg.company_cd = /*companyCd*/ " +
			" 	AND tg.tenpo_group_kbn = '" + HmConst.TENPO_GROUP_KBN_ONE + "' " +
			" 	AND EXISTS ( " +
			" 		SELECT * FROM tenpo_group_mapping tgme " +
			" 		WHERE  " +
			" 		  tgme.company_cd = /*companyCd*/ " +
			" 		AND tgme.tenpo_group_no = /*tenpoGroupNo*/ " +
			" 		AND tgm.office_cd = tgme.office_cd " +
			" 	) " +
			" ) tenpo " +
			" LEFT OUTER JOIN sales_group_daily_summary sgds ON " +
			"  sgds.company_cd = /*companyCd*/ " +
			" AND tenpo.company_cd = sgds.company_cd " +
			" AND tenpo.office_cd = sgds.office_cd " +
			" AND sgds.open_date BETWEEN /*startOpenDate*/ AND /*endOpenDate*/ " +
			" INNER JOIN goods_group gg ON " +
			"  sgds.company_cd = gg.company_cd " +
			" AND sgds.goods_group = gg.goods_group " +
			" INNER JOIN goods_section gs ON " +
			"  gg.company_cd = gs.company_cd " +
			" AND gg.section_cd = gs.section_cd " +
			" GROUP BY " +
			"    tenpo.office_cd " +
			"   ,gg.section_cd " +
			"   ,gs.dsp_order " +
			" ORDER BY  " +
			"  tenpo.office_cd, gs.dsp_order")
	@Arguments( { "companyCd", "tenpoGroupNo", "startOpenDate", "endOpenDate", "isZeinuki" })
	public List<TenpoJissekiGroupDto> selectSectionJissekiSummary(Integer companyCd, Integer tenpoGroupNo, String startOpenDate, String endOpenDate, boolean isZeinuki);
}
