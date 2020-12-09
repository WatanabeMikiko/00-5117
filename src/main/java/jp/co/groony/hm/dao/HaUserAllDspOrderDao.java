package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HaUserAllDspOrderDto;
import jp.co.groony.hm.dto.HaUserDspOrderDto;

@S2Dao(bean=HaUserAllDspOrderDto.class)
public interface HaUserAllDspOrderDao {

	public HaUserAllDspOrderDto[] selectAll();

	@Arguments({ "company_cd", "ha_user_id" })
	public HaUserAllDspOrderDto selectById(Integer companyCd, String haUserId);

	public int insert(HaUserAllDspOrderDto haUserAllDspOrderDto);

	public int update(HaUserAllDspOrderDto haUserAllDspOrderDto);

	public int delete(HaUserAllDspOrderDto haUserAllDspOrderDto);

	/**
	 * スタッフの取得
	 * @param companyCd
	 * @param officeCd
	 * @return HaUserAllDspOrderDto リスト
	 */
	@Sql(
			"SELECT hu.company_cd,hu.ha_user_id,ha.dsp_order,ha.reg_user,ha.reg_date,ha.upd_user,ha.upd_date," +
					"hu.ha_user_name,hu.reservation_capacity,hu.ha_user_sex, ur.user_role_name as ha_user_role_name " +
			"FROM hansoku_user hu " +
			"LEFT JOIN ha_user_all_dsp_order ha " +
				"ON ha.company_cd = hu.company_cd AND ha.ha_user_id = hu.ha_user_id " +
			"LEFT JOIN user_role ur  " +
				"ON (ur.company_cd = hu.company_cd and ur.user_role_cd = hu.user_role_cd) " +
			"WHERE hu.company_cd = /*companyCd*/ " +
			"ORDER BY ha.dsp_order ASC, hu.ha_user_id ASC"
			)
	@Arguments( { "companyCd" } )
	public List<HaUserAllDspOrderDto> selectByCompanyCd( Integer companyCd);

	/**
	 * 会社コード、オフィスコードを条件に削除
	 * @param 会社コード
	 * @param オフィスコード
	 * @return 件数
	 */
	@Sql(
			"DELETE FROM ha_user_all_dsp_order " +
			"WHERE company_cd = /*companyCd*/;"
		)
		@Arguments({ "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);
}
