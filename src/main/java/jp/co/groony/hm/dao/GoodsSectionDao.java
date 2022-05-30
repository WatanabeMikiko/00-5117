/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsSectionDto;

/**
 * 商品部門Dao
 * @author hyamada
 *
 */
@S2Dao(bean=GoodsSectionDto.class)
public interface GoodsSectionDao {

	/**
	 * primary key
	 * @param companyCd
	 * @param sectionCd
	 * @return
	 */
	@Arguments( { "section_cd" })
	public GoodsSectionDto selectById(Integer sectionCd);

	/**
	 * 商品グループに含まれる商品部門を取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(" SELECT " +
			"  gs.* " +
			" FROM " +
			"  goods_section gs " +
			" WHERE " +
			"  gs.company_cd = /*company_cd*/ " +
			" AND EXISTS ( " +
			"   SELECT 'X' FROM goods_group gg " +
			"   WHERE " +
			"     gs.company_cd = gg.company_cd " +
			"   AND gs.section_cd = gg.section_cd " +
			" ) " +
			" ORDER BY " +
			"  gs.dsp_order ASC, gs.reg_date ")
	@Arguments( { "company_cd" })
	public List<GoodsSectionDto> selectListByExistGoodsGroup(Integer companyCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("sectionCd")
	public int insert(GoodsSectionDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(GoodsSectionDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(GoodsSectionDto dto);

	/**
	 * 会社コードで検索
	 * @author kyoya
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
			"SELECT *" +
			" FROM goods_section AS gs" +
			" WHERE gs.company_cd = /*companyCd*/ " +
	        " ORDER BY gs.dsp_order "
	)
	@Arguments( { "companyCd", "haUserId", "sortType" })
	public List<GoodsSectionDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 商品部門のリスト
	 *
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
        "select " +
        "gs.section_cd, gs.section_name, gs.section_name_short " +
        "from goods_section gs " +
        "where " +
        "gs.company_cd = /*companyCd*/ " +
        "order by gs.dsp_order, gs.section_cd"
	)
	@Arguments( { "companyCd" })
	public List<GoodsSectionDto> selectGoodsSection(Integer companyCd);

	/**
	 * スタッフに紐付く商品部門のリスト
	 *
	 * @param companyCd			会社コード
	 * @param userIdList
	 * @return
	 */
	@Sql(
        "select " +
        "gs.section_cd, gs.section_name, gs.section_name_short " +
        "from goods_section gs " +
        "where " +
        "gs.company_cd = /*companyCd*/ " +
        "and exists ( " +
        "select 1 from goods_section_staff gss " +
        "where " +
        "gss.company_cd = gs.company_cd " +
        "and gss.section_cd = gs.section_cd " +
        "and gss.ha_user_id in /*userIdList*/('1') " +
        ") " +
        "order by gs.dsp_order, gs.section_cd"
	)
	@Arguments( { "companyCd", "userIdList" })
	public List<GoodsSectionDto> selectGoodsSectionByStaff(Integer companyCd, List<String> userIdList);

}
