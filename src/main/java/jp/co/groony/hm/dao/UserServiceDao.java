/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.UserServiceDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=UserServiceDto.class)
public interface UserServiceDao {

	/**
	 * @return
	 */
	public List<UserServiceDto> selectAll();

	/**
	 * @param HUserId
	 * @param companyCd
	 * @param serviceCd
	 * @return
	 */
	@Sql(
        "select * from user_service " +
        "where " +
        "company_cd = /*companyCd*/ " +
        "AND ha_user_id = /*haUserId*/ " +
        "AND service_cd = /*serviceCd*/ "
			)
	@Arguments( { "haUserId", "companyCd", "serviceCd" })
	public UserServiceDto selectById(String haUserId, Integer companyCd,
			String serviceCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(UserServiceDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(UserServiceDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(UserServiceDto dto);

	/**
	 * 表示順序で使用する利用可能なアプリケーション
	 * @param companyCd
	 * @param HUserId
	 * @param srvGrpCd
	 * @return
	 * @author ikemoto
	 */
	@Sql(
        "SELECT " +
        "US.*, " +
        "S.SERVICE_NAME AS SERVICE_NAME " +
        "FROM  " +
        "USER_SERVICE US, " +
        "USER_SRV_GROUP UG, " +
        "SERVICE S " +
        "WHERE " +
        "US.COMPANY_CD = UG.COMPANY_CD " +
        "AND US.HA_USER_ID = UG.HA_USER_ID " +
        "AND US.SRV_GRP_CD = UG.SRV_GRP_CD " +
        "AND US.SERVICE_CD = S.SERVICE_CD " +
        "AND US.COMPANY_CD = /*companyCd*/ " +
        "AND US.HA_USER_ID = /*haUserId*/ " +
        "AND UG.SRV_GRP_CD = /*srvGrpCd*/ " +
        "ORDER BY US.US_DISP_ORDER, TO_NUMBER(US.SERVICE_CD, '9999999999')"
			)
	@Arguments( { "haUserId", "companyCd", "srvGrpCd" })
	public List<UserServiceDto> selectUserService(String haUserId, Integer companyCd, String srvGrpCd);

	/**
	 * ユーザ単位で表示順序の一番低い値を取得
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"max(us_disp_order) " +
			"FROM " +
				"user_service " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ " //+
//				"AND " +
//				"srv_grp_cd = /*srvGrpCd*/ "
			)
	@Arguments( { "haUserId", "companyCd", "srvGrpCd" })
	public int selectMaxDispOrderByCompanyCd( String haUserId, Integer companyCd, String srvGrpCd );

	/**
	 * ユーザID・会社コード・サービスコードによる削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"user_service " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ " +
				"/*IF serviceCd != null*/AND service_cd = /*serviceCd*//*END*/ "
			)
	@Arguments( { "haUserId", "companyCd", "serviceCd" })
	public int deleteByMultiple( String haUserId, Integer companyCd, String serviceCd );

	/**
	 * ユーザIDの更新
	 * @param companyCd
	 * @param haUserId		変更後ユーザID
	 * @param haUserIdOld	変更前ユーザID
	 * @param updDate
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"UPDATE " +
				"user_service " +
			"SET " +
				"ha_user_id = /*haUserId*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserIdOld*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haUserIdOld" })
	public int updateHaUserId( Integer companyCd, String haUserId, String haUserIdOld );

	/**
	 * ユーザID・会社コードによる検索
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"user_service " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "haUserId", "companyCd" })
	public List<UserServiceDto> selectByUserIdCompnayCd( String haUserId, Integer companyCd );
}
