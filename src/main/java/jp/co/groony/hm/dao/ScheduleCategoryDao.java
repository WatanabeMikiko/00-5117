/**
 *
 */
package jp.co.groony.hm.dao;

import java.math.BigDecimal;
import java.util.List;

import jp.co.groony.hm.dto.ScheduleCategoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=ScheduleCategoryDto.class)
public interface ScheduleCategoryDao {

	/**
	 * @return
	 */
	public ScheduleCategoryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param haUserId
	 * @param schCategoryCd
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "sch_category_cd" })
	public ScheduleCategoryDto selectById(Integer companyCd, String haUserId,
			BigDecimal schCategoryCd);

	/**
	 * 登録処理
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("schCategoryCd")
	public int insert(ScheduleCategoryDto dto);

	/**
	 * 更新処理
	 * @param dto
	 * @return
	 */
	public int update(ScheduleCategoryDto dto);

	/**
	 * 削除処理
	 * @param dto
	 * @return
	 */
	public int delete(ScheduleCategoryDto dto);
	/**
	 * 自分のカテゴリー抽出
	 * @param companyCd
	 * @param haUserId
	 * @param schCategoryCd
	 * @return
	 */
	@Sql(
			"SELECT * ," +
			"	CASE " +
			"		WHEN length( sch_category_name ) > 15 " +
			"		THEN substr( sch_category_name, 0, 15 ) || '...' " +
			"		ELSE sch_category_name " +
			"	END as schCategoryNameLimitCut " +
			"FROM schedule_category " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND other_user_flg = false " +
			"ORDER BY sch_category_cd "
	)
	@Arguments( { "companyCd", "haUserId"})
	public List<ScheduleCategoryDto> selectByUserId(Integer companyCd, String haUserId);
	/**
	 * 他人のカテゴリー抽出
	 * @param companyCd
	 * @param haUserId
	 * @param schCategoryCd
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM schedule_category " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND other_user_flg = true " +
			"ORDER BY sch_category_cd "
	)
	@Arguments( { "companyCd", "haUserId"})
	public List<ScheduleCategoryDto> selectOtherUser(Integer companyCd, String haUserId);

	/**
	 * 他人の表示するカテゴリーを抽出
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	sch_ca1.sch_category_cd as schOtherCategoryCd, " +
			"	CASE " +
			"		WHEN length( sch_ca1.sch_category_name ) > 15 " +
			"		THEN substr( sch_ca1.sch_category_name, 0, 15 ) || '...' " +
			"		ELSE sch_ca1.sch_category_name " +
			"	END as schOtherCategoryName, " +
			"	sch_ca1.sch_category_disp_flg," +
			"	sch_ca1.sch_category_color, " +
			"	ha.ha_user_name as haUserId " +
			"FROM schedule_category as sch_ca1 " +
			"LEFT OUTER JOIN schedule_category AS sch_ca2 " +
			"ON sch_ca1.company_cd = sch_ca2.company_cd " +
			"AND sch_ca1.sch_category_cd = sch_ca2.sch_category_cd " +
			"LEFT OUTER JOIN hansoku_user as ha " +
			"ON ha.company_cd = sch_ca2.company_cd " +
			"AND ha.ha_user_id = sch_ca2.ha_user_id " +
			"WHERE  sch_ca1.company_cd = /*companyCd*/ " +
			"AND sch_ca1.other_user_flg = true " +
			"AND  sch_ca2.ha_user_id != /*haUserId*/ " +
			"AND sch_ca1.ha_user_id = /*haUserId*/ " +
			"ORDER BY  sch_ca1.sch_category_cd "
	)
	@Arguments( { "companyCd", "haUserId"})
	public List<ScheduleCategoryDto> selectOtherUserDisp(Integer companyCd, String haUserId);

	/**
	 * 削除処理（dto単位ではなく、カテゴリーコードで削除）
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM schedule_category " +
			"WHERE company_cd =/*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND sch_category_cd = /*categoryCd*/ " +
			"AND other_user_flg = true "
	)
	@Arguments({ "companyCd", "haUserId" ,"categoryCd"})
	public int deleteList(Integer companyCd ,String haUserId ,BigDecimal categoryCd);

	/**
	 * 他人の公開していいカテゴリーを抽出
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("schScheduleCd")
	public int insertList(List<ScheduleCategoryDto> dto);

	/**
	 * 同じ会社の他の人の公開していいカテゴリー抽出
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT * FROM schedule_category as schCate " +
			"LEFT OUTER JOIN hansoku_user as ha " +
			"ON schCate.company_cd = ha.company_cd " +
			"AND schCate.ha_user_id = ha.ha_user_id " +
			"WHERE ha.company_cd = /*companyCd*/ " +
			"AND schCate.ha_user_id != /*haUserId*/ " +
			"AND sch_category_open_kbn = '2' " +
			"AND other_user_flg = false ORDER BY sch_category_cd "
	)
	@Arguments( { "companyCd", "haUserId"})
	public List<ScheduleCategoryDto> selectOtherUserCategory(Integer companyCd, String haUserId);

	/**
	 * カテゴリー抽出（フラグは任意）
	 * @param companyCd
	 * @param haUserId
	 * @param schCategoryCd
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND sch_category_cd = /*schCategoryCd*/ " +
			"AND other_user_flg = /*otherUserFlg*/ "
	)
	@Arguments( { "companyCd", "haUserId", "schCategoryCd","otherUserFlg" })
	public ScheduleCategoryDto selectByOtherFlg(Integer companyCd, String haUserId,BigDecimal schCategoryCd,boolean othserFlg);
	/**
	 * 自分のカテゴリー抽出
	 * @param companyCd
	 * @param haUserId
	 * @param schCategoryCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	CASE " +
			"		WHEN length( sch_category_name ) > 15 " +
			"		THEN substr( sch_category_name, 0, 15 ) || '...' " +
			"		ELSE sch_category_name " +
			"	END as schCategoryName, " +
			"	sch_category_cd " +
			"FROM schedule_category " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"AND other_user_flg = false " +
			"ORDER BY sch_category_cd "
	)
	@Arguments( { "companyCd", "haUserId"})
	public List<ScheduleCategoryDto> selectFormList(Integer companyCd, String haUserId);

	/**
	 * カテゴリー抽出（フラグは任意）
	 * @author shimajiri;2010/10/01
	 * @param companyCd
	 * @param schCategoryCd
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ " +
			"AND sch_category_cd = /*schCategoryCd*/ " +
			"AND other_user_flg = /*otherUserFlg*/ "
	)
	@Arguments( { "companyCd", "schCategoryCd","otherUserFlg" })
	public List<ScheduleCategoryDto> selectByOtherFlgList(Integer companyCd,BigDecimal schCategoryCd,boolean othserFlg);


	/**
	 * 削除処理（他人のところにある自分のカテゴリーを削除）
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM schedule_category " +
			"WHERE company_cd =/*companyCd*/ " +
			"AND ha_user_id != /*haUserId*/ " +
			"AND sch_category_cd = /*categoryCd*/ " +
			"AND other_user_flg = true "
	)
	@Arguments({ "companyCd", "haUserId" ,"categoryCd"})
	public int deleteOthers(Integer companyCd ,String haUserId ,BigDecimal categoryCd);
}
