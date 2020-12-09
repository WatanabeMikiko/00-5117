package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserAllDspOrderDto;
import jp.co.groony.hm.dto.HaUserTenpoGroupDspOrderDto;

@S2Dao(bean=HaUserTenpoGroupDspOrderDto.class)
public interface HaUserTenpoGroupDspOrderDao {

	public HaUserTenpoGroupDspOrderDto[] selectAll();

	@Arguments({ "company_cd", "tenpo_group_no", "ha_user_id" })
	public HaUserTenpoGroupDspOrderDto selectById(Integer companyCd, Integer tenpoGroupNo, String haUserId);

	public int insert(HaUserTenpoGroupDspOrderDto haUserTenpoGroupDspOrderDto);

	public int update(HaUserTenpoGroupDspOrderDto haUserTenpoGroupDspOrderDto);

	public int delete(HaUserTenpoGroupDspOrderDto haUserTenpoGroupDspOrderDto);

	/**
	 * スタッフの取得
	 * @param companyCd
	 * @param officeCd
	 * @return HaUserTenpoGroupDspOrderDto リスト
	 */
	@Sql(
			"SELECT " +
					"hu.company_cd, hu.tenpo_group_no, hu.ha_user_id,hug.dsp_order,hug.reg_user,hug.reg_date,hug.upd_user,hug.upd_date," +
					"hu.ha_user_name,hu.reservation_capacity,hu.ha_user_sex, ur.user_role_name as ha_user_role_name " +
			"FROM " +
				"hansoku_user hu " +
			"LEFT JOIN ha_user_tenpo_group_dsp_order hug " +
				"ON hu.company_cd = hug.company_cd " +
				"AND hu.ha_user_id = hug.ha_user_id " +
			"LEFT JOIN user_role ur  " +
				"ON (ur.company_cd = hu.company_cd and ur.user_role_cd = hu.user_role_cd) " +
			"WHERE " +
				"hu.company_cd = /*companyCd*/ " +
				"AND hu.tenpo_group_no = /*tenpoGroupNo*/ " +
			"ORDER BY hug.dsp_order ASC, hu.ha_user_id ASC ;"
			)
	@Arguments( { "companyCd", "tenpoGroupNo" } )
	public List<HaUserTenpoGroupDspOrderDto> selectByCompanyCd( Integer companyCd, Integer tenpoGroupNo);

	/**
	 * 会社コード、オフィスコードを条件に削除
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 件数
	 */
	@Sql(
			"DELETE FROM ha_user_tenpo_group_dsp_order " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND tenpo_group_no = /*tenpoGroupNo*/; "
		)
		@Arguments({ "companyCd", "tenpoGroupNo" })
	public int deleteByCompanyCd(Integer companyCd, Integer tenpoGroupNo);

}
