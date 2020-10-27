/**
 * 担当スタッフ表示順 Dao
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.HaUserDspOrderDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 担当スタッフ表示順 Dao
 * @author abe
 *
 */
@S2Dao(bean=HaUserDspOrderDto.class)
public interface HaUserDspOrderDao {

	/**
	 * @return
	 */
	public HaUserDspOrderDto[] selectAll();

	/**
	 * @param companyCd
	 * @param haUserId
	 * @param officeCd
	 * @return HaUserDspOrderDto
	 */
	@Arguments({ "company_cd", "ha_user_id", "office_cd" })
	public HaUserDspOrderDto selectById(Integer companyCd, String haUserId,
			Integer officeCd);

	/**
	 * オフィスコードによる検索
	 * @param companyCd
	 * @param officeCd
	 * @return HaUserDspOrderDto リスト
	 */
	@Sql(
			"SELECT hu.company_cd,hu.ha_user_id,tgm.office_cd,ha.dsp_order,ha.reg_user,ha.reg_date,ha.upd_user,ha.upd_date,ha.sync_key_date," +
					"ha.sync_kbn,hu.ha_user_name,hu.reservation_capacity,hu.ha_user_sex, ur.user_role_name as ha_user_role_name " +
			"FROM hansoku_user hu " +
			"INNER JOIN tenpo_group_mapping tgm ON tgm.company_cd = hu.company_cd AND tgm.tenpo_group_no = hu.tenpo_group_no AND tgm.office_cd = /*officeCd*/ " +
			"LEFT JOIN ha_user_dsp_order ha ON ha.company_cd = hu.company_cd AND ha.office_cd = tgm.office_cd AND ha.ha_user_id = hu.ha_user_id " +
			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd and ur.user_role_cd = hu.user_role_cd) " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC"
			)
	@Arguments( { "companyCd", "officeCd" } )
	public List<HaUserDspOrderDto> selectByOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * @param haUserDspOrderDto
	 * @return 件数
	 */
	public int insert(HaUserDspOrderDto haUserDspOrderDto);

	/**
	 * @param haUserDspOrderDto
	 * @return 件数
	 */
	public int update(HaUserDspOrderDto haUserDspOrderDto);

	/**
	 * 会社コード、オフィスコードを条件に削除
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 件数
	 */
	@Sql(
			"DELETE FROM ha_user_dsp_order " +
			"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/;"
		)
		@Arguments({ "companyCd", "officeCd" })
	public int deleteByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * @param haUserDspOrderDto
	 * @return 件数
	 */
	public int delete(HaUserDspOrderDto haUserDspOrderDto);

}
