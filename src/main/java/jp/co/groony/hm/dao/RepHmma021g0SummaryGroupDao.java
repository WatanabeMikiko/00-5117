/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗来店集計表－集計グループDAO
 * @author h.takahashi
 *
 */
@S2Dao(bean=RepHmma021g0SummaryGroupDto.class)
public interface RepHmma021g0SummaryGroupDao {

	/**
	 * @return
	 */
	public RepHmma021g0SummaryGroupDto[] selectAll();

	/**
	 * @param companyCd
	 * @param groupCd
	 * @return
	 */
	@Arguments({ "company_cd", "group_cd" })
	public RepHmma021g0SummaryGroupDto selectById(Integer companyCd, Integer groupCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " + 
				"* " +
			"FROM " +
				"rep_hmma021g0_summary_group " +
			"WHERE " +
				"company_cd = /*company_cd*/ " +
			"ORDER BY " +
				"dsp_order "
		)
	@Arguments({ "company_cd" })
	public List<RepHmma021g0SummaryGroupDto> selectByCompanyCd(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " + 
				"COALESCE(MAX(group_cd), 0) + 1 AS group_cd " +
			"FROM " +
				"rep_hmma021g0_summary_group " +
			"WHERE " +
				"company_cd = /*company_cd*/ "
		)
	@Arguments({ "company_cd" })
	public RepHmma021g0SummaryGroupDto getMaxGroupCdByCompanyCd(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " + 
			"  sg.company_cd " +
			", sg.group_cd " +
			", sg.group_name " +
			", sg.detail_kbn " +
			", sg.dsp_order " +
			", (CASE " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS + "' THEN " +
			"       (SELECT " +
			"          COUNT(*) + 1 AS col_span " +
			"        FROM " +
			"          c_hanyou_mast " +
			"        WHERE " +
			"          company_cd = sg.company_cd " +
			"        AND " +
			"          hanyou_cd  = '" + HmConst.SALES_GROUPING_CD_MEDICAL_DETAIL_KBN + "' " +
			"        AND " +
			"          item_cd  NOT IN ('" + HmConst.MEDICAL_DETAIL_KUBUN_NONE + "', '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "')) " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP + "' THEN " +
			"       (SELECT " +
			"          COUNT(*) AS col_span " +
			"        FROM " +
			"          rep_hmma021g0_summary_group_mapping " +
			"        WHERE " +
			"          company_cd = sg.company_cd " +
			"        AND " +
			"          group_cd  = sg.group_cd) " +
			"   END) AS col_span " +
			"FROM " +
			"  rep_hmma021g0_summary_group sg " +
			"WHERE " +
			"  sg.company_cd = /*company_cd*/ " +
			"ORDER BY " +
			"  sg.dsp_order ASC "
		)
	@Arguments({ "company_cd" })
	public List<RepHmma021g0SummaryGroupDto> selectGroupHeaderByCompanyCd(Integer companyCd);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " + 
			"  sg.company_cd " +
			", sg.group_cd " +
			", sg.group_name " +
			", sg.detail_kbn " +
			", sg.dsp_order " +
			", (CASE " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS + "' THEN " +
			"       chm.item_name " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP + "' THEN " +
			"       gg.goods_group_name " +
			"   END) AS detail_kbn_name " +
			", (CASE " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS + "' THEN " +
			"       chm.item_cd " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP + "' THEN " +
			"       NULL " +
			"   END) AS medical_detail_kbn " +
			", (CASE " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS + "' THEN " +
			"       NULL " +
			"     WHEN sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP + "' THEN " +
			"       gg.goods_group " +
			"   END) AS goods_group " +
			"FROM  " +
			"  rep_hmma021g0_summary_group sg " +
			"LEFT JOIN (SELECT " +
			"             '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS + "' AS detail_kbn " +
			"           , item_cd " +
			"           , item_name " +
			"           , dsp_order " +
			"           FROM " +
			"             c_hanyou_mast " +
			"           WHERE " +
			"             company_cd = /*company_cd*/ " +
			"           AND " +
			"             hanyou_cd  = '" + HmConst.SALES_GROUPING_CD_MEDICAL_DETAIL_KBN + "' " +
			"           AND " +
			"             item_cd  NOT IN ('" + HmConst.MEDICAL_DETAIL_KUBUN_NONE + "', '" + HmConst.MEDICAL_DETAIL_KUBUN_OTAMESHI + "') " +
			"           UNION ALL " +
			"           SELECT " +
			"             '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_MEDICAL_DETAILS + "'     AS detail_kbn " +
			"           , '99'    AS item_cd " +
			"           , '合計'  AS item_name " +
			"           , 99      AS dsp_order) chm ON ( " +
			"  sg.detail_kbn = chm.detail_kbn " +
			") " +
			"LEFT JOIN (SELECT " +
			"             sg.company_cd " +
			"           , sg.group_cd " +
			"           , sgm.goods_group " +
			"           , gg.goods_group_name " +
			"           , gg.dsp_order " +
			"           FROM " +
			"             rep_hmma021g0_summary_group sg " +
			"           INNER JOIN rep_hmma021g0_summary_group_mapping sgm ON ( " +
			"             sg.company_cd = sgm.company_cd " +
			"           AND " +
			"             sg.group_cd   = sgm.group_cd " +
			"           ) " +
			"           LEFT JOIN goods_group gg ON ( " +
			"             sgm.company_cd = gg.company_cd " +
			"           AND " +
			"             sgm.goods_group = gg.goods_group " +
			"           ) " +
			"           WHERE " +
			"             sg.detail_kbn = '" + HmConst.SUMMARY_GROUP_DETAIL_KBN_GOODS_GROUP + "') gg ON ( " +
			"  sg.company_cd = gg.company_cd " +
			"AND " +
			"  sg.group_cd   = gg.group_cd " +
			") " +
			"WHERE " +
			"  sg.company_cd = /*company_cd*/ " +
			"ORDER BY " +
			"  sg.dsp_order ASC " +
			", chm.dsp_order ASC " +
			", gg.dsp_order ASC "
		)
	@Arguments({ "company_cd" })
	public List<RepHmma021g0SummaryGroupDto> selectGroupHeaderDetailByCompanyCd(Integer companyCd);

	/**
	 * @param repHmma021g0SummaryGroupDto
	 * @return
	 */
	public int insert(RepHmma021g0SummaryGroupDto repHmma021g0SummaryGroupDto);

	/**
	 * @param repHmma021g0SummaryGroupDto
	 * @return
	 */
	public int update(RepHmma021g0SummaryGroupDto repHmma021g0SummaryGroupDto);

	/**
	 * @param repHmma021g0SummaryGroupDto
	 * @return
	 */
	public int delete(RepHmma021g0SummaryGroupDto repHmma021g0SummaryGroupDto);

}
