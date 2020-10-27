/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RepHmma021g0SummaryGroupMappingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗来店集計表－集計グループマッピングDAO
 * @author h.takahashi
 *
 */
@S2Dao(bean=RepHmma021g0SummaryGroupMappingDto.class)
public interface RepHmma021g0SummaryGroupMappingDao {

	/**
	 * @return
	 */
	public RepHmma021g0SummaryGroupMappingDto[] selectAll();

	/**
	 * @param companyCd
	 * @param groupCd
	 * @param goodsGroup
	 * @return
	 */
	@Arguments({ "company_cd", "group_cd", "goods_group" })
	public RepHmma021g0SummaryGroupMappingDto selectById(Integer companyCd,
			Integer groupCd, String goodsGroup);

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " + 
			"  gg.company_cd " +
			", sg.group_cd " +
			", gg.goods_group " +
			", (CASE " +
			"     WHEN sgm.group_cd IS NULL THEN false " +
			"     ELSE true " +
			"   END) AS mapping_flg " +
			"FROM " +
			"  rep_hmma021g0_summary_group sg " +
			"LEFT JOIN goods_group gg ON ( " +
			"  sg.company_cd = gg.company_cd " +
			") " +
			"LEFT JOIN rep_hmma021g0_summary_group_mapping sgm ON ( " +
			"  gg.company_cd  = sgm.company_cd " +
			"AND " +
			"  sg.group_cd    = sgm.group_cd " +
			"AND " +
			"  gg.goods_group = sgm.goods_group " +
			") " +
			"WHERE " +
			"  sg.company_cd = /*company_cd*/ " +
			"AND " +
			"  sg.group_cd   = /*group_cd*/ " +
			"ORDER BY " +
			"  gg.dsp_order "
		)
	@Arguments({ "company_cd", "group_cd" })
	public List<RepHmma021g0SummaryGroupMappingDto> selectByGroupCd(Integer companyCd, Integer groupCd);

	/**
	 * @param repHmma021g0SummaryGroupMappingDto
	 * @return
	 */
	public int insert(
			RepHmma021g0SummaryGroupMappingDto repHmma021g0SummaryGroupMappingDto);

	/**
	 * @param List<RepHmma021g0SummaryGroupMappingDto>
	 * @return
	 */
	public int insertList(
			List<RepHmma021g0SummaryGroupMappingDto> repHmma021g0SummaryGroupMappingDto);

	/**
	 * @param repHmma021g0SummaryGroupMappingDto
	 * @return
	 */
	public int update(
			RepHmma021g0SummaryGroupMappingDto repHmma021g0SummaryGroupMappingDto);

	/**
	 * @param repHmma021g0SummaryGroupMappingDto
	 * @return
	 */
	public int delete(
			RepHmma021g0SummaryGroupMappingDto repHmma021g0SummaryGroupMappingDto);

	/**
	 * @param List<RepHmma021g0SummaryGroupMappingDto>
	 * @return
	 */
	public int deleteList(
			List<RepHmma021g0SummaryGroupMappingDto> repHmma021g0SummaryGroupMappingDto);

}
