/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.UserGrpServicePartDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販促ユーザグループサービス権限TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=UserGrpServicePartDto.class)
public interface UserGrpServicePartDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<UserGrpServicePartDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param haUserGrpCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	@Arguments( { "ha_user_grp_cd", "service_cd", "func_cd" })
	public UserGrpServicePartDto selectById(Integer haUserGrpCd, String serviceCd, String funcCd);

	/**
	 * グループコードによる検索
	 * @param haUserGrpCd
	 * @return
	 */
	@Arguments( { "ha_user_grp_cd" })
	public List<UserGrpServicePartDto> selectByGrpCd(Integer haUserGrpCd);

	/**
	 * グループコード、サービスコードによる検索
	 * @param companyCd
	 * @param haUserGrpCd
	 * @param serviceCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM " +
			"user_grp_service_part " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND " +
			"ha_user_grp_cd = /*haUserGrpCd*/ " +
			"AND " +
			"service_cd = /*serviceCd*/ "
			)
	@Arguments( { "companyCd", "haUserGrpCd", "serviceCd" })
	public List<UserGrpServicePartDto> selectByGrpServiceCd(Integer companyCd, Integer haUserGrpCd, String serviceCd);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserGrpCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"* " +
		"FROM " +
			"user_grp_service_part " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND " +
			"ha_user_grp_cd = /*haUserGrpCd*/ " +
			"AND " +
			"service_cd = /*serviceCd*/ " +
			"AND " +
			"func_cd = /*funcCd*/ "
			)
	@Arguments( { "companyCd", "haUserGrpCd", "serviceCd", "funcCd" })
	public UserGrpServicePartDto selectByIdCompanyCd(Integer companyCd, Integer haUserGrpCd, String serviceCd, String funcCd);

	/**
	 * 登録
	 * @param part
	 * @return
	 */
	public int insert(UserGrpServicePartDto dto);

	/**
	 * 更新
	 * @param part
	 * @return
	 */
	public int update(UserGrpServicePartDto dto);

	/**
	 * 削除
	 * @param part
	 * @return
	 */
	public int delete(UserGrpServicePartDto dto);

}
