/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RaitenDokiGroupMappingDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 来店動機グループマッピングDao
 * @author hyamada
 *
 */
@S2Dao(bean=RaitenDokiGroupMappingDto.class)
public interface RaitenDokiGroupMappingDao {

	/**
	 * すべて取得
	 * @return
	 */
	public RaitenDokiGroupMappingDto[] selectAll();

	/**
	 * primary key
	 * @param companyCd
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	@Arguments({ "company_cd", "hanyou_cd", "item_cd" })
	public RaitenDokiGroupMappingDto selectById(Integer companyCd, String hanyouCd, String itemCd);

	/**
	 * insert
	 * @param raitenDokiGroupMappingDto
	 * @return
	 */
	public int insert(RaitenDokiGroupMappingDto raitenDokiGroupMappingDto);

	/**
	 * update
	 * @param raitenDokiGroupMappingDto
	 * @return
	 */
	public int update(RaitenDokiGroupMappingDto raitenDokiGroupMappingDto);

	/**
	 * delete
	 * @param raitenDokiGroupMappingDto
	 * @return
	 */
	public int delete(RaitenDokiGroupMappingDto raitenDokiGroupMappingDto);

	/**
	 * 汎用コードで絞りこんだリストを取得する
	 * @param companyCd
	 * @param hanyouCd
	 * @return
	 */
	@Sql(
			" SELECT " +
			"   chm.company_cd " +
			"  ,chm.hanyou_cd " +
			"  ,chm.item_cd " +
			"  ,chm.item_name AS raiten_doki_nm " +
			"  ,chm.dsp_order " +
			"  ,rdgm.raiten_doki_group_cd " +
			"  ,chm.item_value1 as item_category_cd" +
			"  ,chm.item_value2 as introduction_office_cd" +
			" FROM " +
			"  c_hanyou_mast chm " +
			" LEFT OUTER JOIN raiten_doki_group_mapping rdgm ON " +
			"  chm.company_cd = rdgm.company_cd " +
			" AND chm.hanyou_cd = rdgm.hanyou_cd " +
			" AND chm.item_cd = rdgm.item_cd " +
			" WHERE " +
			"  chm.company_cd = /*company_cd*/ " +
			" AND chm.hanyou_cd = /*hanyou_cd*/ " +
			" ORDER BY  " +
			"  dsp_order ASC ")
	@Arguments({ "company_cd", "hanyou_cd" })
	public List<RaitenDokiGroupMappingDto> selectByHanyouCd(Integer companyCd, String hanyouCd);
}
