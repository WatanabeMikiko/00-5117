package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.RolePageMappingDto;

@S2Dao(bean=RolePageMappingDto.class)
public interface RolePageMappingDao {

	public RolePageMappingDto[] selectAll();

	@Arguments( { "service_cd", "func_cd", "page_id" })
	public RolePageMappingDto selectById(String serviceCd, String funcCd,
			String pageId);

	public int insert(RolePageMappingDto dto);

	public int update(RolePageMappingDto dto);

	public int delete(RolePageMappingDto dto);

	/**
	 * 最初に表示する画面のリスト
	 * @param companyCd
	 * @param HUserId
	 * @param serviceCd
	 * @return
	 * @author ikemoto
	 */
	@Sql(
        "SELECT " +
        "DISTINCT " +
        "RM.PAGE_ID AS PAGE_ID, " +
        "RM.RM_PAGE_NAME AS RM_PAGE_NAME " +
        "FROM " +
        "USER_SERVICE_PART UP, " +
        "ROLE_PAGE_MAPPING RM " +
        "WHERE " +
        "UP.SERVICE_CD = RM.SERVICE_CD " +
        "AND UP.FUNC_CD = RM.FUNC_CD " +
        "AND UP.COMPANY_CD = /*companyCd*/ " +
        "AND UP.HA_USER_ID = /*HUserId*/ " +
        "AND UP.SERVICE_CD = /*serviceCd*/ " +
        "ORDER BY RM.PAGE_ID"
			)
	@Arguments( { "HUserId", "companyCd", "serviceCd" })
	public List<RolePageMappingDto> selectUserService(String HUserId, Integer companyCd, String serviceCd);


	/**
	 * ユーザが持つ権限のうち画面IDが最少のものひとつ取得
	 * @param companyCd
	 * @param HUserId
	 * @return
	 * @author ikemoto
	 */
	@Sql(
        "SELECT " +
        "RM.* " +
        "FROM " +
        "ROLE_PAGE_MAPPING RM, " +
        "USER_SERVICE_PART UP " +
        "WHERE " +
        "RM.SERVICE_CD = UP.SERVICE_CD " +
        "AND RM.FUNC_CD = UP.FUNC_CD " +
        "AND UP.COMPANY_CD = /*companyCd*/ " +
        "AND UP.HA_USER_ID = /*HUserId*/ " +
        "ORDER BY RM.PAGE_ID " +
        "OFFSET 0 LIMIT 1"
			)
	@Arguments( { "HUserId", "companyCd" })
	public RolePageMappingDto selectDefaultUserPage(String HUserId, Integer companyCd);

	/**
	 * ユーザが持つ権限のうち画面IDが最少のものひとつ取得
	 * @param companyCd
	 * @param HUserId
	 * @return
	 * @author ikemoto
	 */
	@Sql(
        "SELECT " +
        "RM.* " +
        "FROM " +
        "ROLE_PAGE_MAPPING RM, " +
        "USER_SERVICE_PART UP " +
        "WHERE " +
        "RM.SERVICE_CD = UP.SERVICE_CD " +
        "AND RM.FUNC_CD = UP.FUNC_CD " +
        "AND UP.COMPANY_CD = /*companyCd*/ " +
        "AND UP.HA_USER_ID = /*HUserId*/ " +
        "AND UP.SERVICE_CD = /*serviceCd*/ " +
        "ORDER BY RM.PAGE_ID " +
        "OFFSET 0 LIMIT 1"
			)
	@Arguments( { "HUserId", "companyCd", "serviceCd" })
	public RolePageMappingDto selectDefaultUserPageSv(String HUserId, Integer companyCd, String serviceCd);

	/**
	 * ユーザが持つ操作権限の判定がない場合（画面ID）
	 * @return
	 * @author a.satou
	 */
	@Sql(
        "SELECT " +
        "RM.* " +
        "FROM " +
        "ROLE_PAGE_MAPPING RM, " +
        "SERVICE SER " +
        "WHERE " +
        "RM.SERVICE_CD = SER.SERVICE_CD " +
        "AND SER.SERVICE_CD = /*serviceCd*/ " +
        "AND RM.PAGE_ID = /*pageId*/ " +
        "ORDER BY RM.PAGE_ID "
		)
	@Arguments( { "haUserId", "companyCd", "serviceCd", "pageId" })
	public RolePageMappingDto selectNotServicePage( String haUserId, Integer companyCd, String serviceCd, String pageId );
}
