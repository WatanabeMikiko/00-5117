/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.UserServicePartDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * ユーザ個別使用サービス権限テーブルDAO
 * @author ootsubo
 *
 */
@S2Dao(bean=UserServicePartDto.class)
public interface UserServicePartDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<UserServicePartDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param HUserId
	 * @param companyCd
	 * @param serviceCd
	 * @param funcCd
	 * @return
	 */
	@Arguments( { "ha_user_id", "company_cd", "service_cd", "func_cd" })
	public UserServicePartDto selectById(String haUserId, Integer companyCd,
			String serviceCd, String funcCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(UserServicePartDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(UserServicePartDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(UserServicePartDto dto);
	
	/**
	 * ユーザID・会社コードによる削除
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"user_service_part " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "haUserId", "companyCd" })
	public int deleteByUserIdCompnayCd( String haUserId, Integer companyCd );
	
	/**
	 * 画面項目権限の判定
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"user_service_part " +
				"join role_item_mapping on user_service_part.service_cd = role_item_mapping.service_cd and user_service_part.func_cd = role_item_mapping.func_cd " +
			"WHERE " +
				"user_service_part.ha_user_id = /*haUserId*/ " +
				"AND " +
				"user_service_part.company_cd = /*companyCd*/ " +
				"AND " +
				"role_item_mapping.page_id = /*pageId*/ " +
				"/*IF itemId != null*/AND role_item_mapping.item_id = /*itemId*//*END*/ "
			)
	@Arguments( { "haUserId", "companyCd", "pageId", "itemId" })
	public int selectCntPageItemAuthority( String haUserId, Integer companyCd, String pageId, String itemId );
	
	/**
	 * 画面項目権限の判定
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"user_service_part " +
			"WHERE " +
				"user_service_part.ha_user_id = /*haUserId*/ " +
				"AND " +
				"user_service_part.company_cd = /*companyCd*/ "
			)
	@Arguments( { "haUserId", "companyCd" })
	public List<UserServicePartDto> selectByUserIdCompanyCd( String haUserId, Integer companyCd );
	
	/**
	 * 操作権限の判定
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"user_service_part " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"service_cd = /*serviceCd*/ " +
				"AND " +
				"func_cd = /*funcCd*/ "
			)
	@Arguments( { "haUserId", "companyCd", "serviceCd", "funcCd" })
	public UserServicePartDto selectByServiceFunc( String haUserId, Integer companyCd, String serviceCd, String funcCd );
	
	/**
	 * 操作権限の判定（サービス単位）
	 * @return
	 * @author ikemoto
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"user_service_part " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"service_cd = /*serviceCd*/ "
			)
	@Arguments( { "haUserId", "companyCd", "serviceCd" })
	public List<UserServicePartDto> selectByService( String haUserId, Integer companyCd, String serviceCd );
	
	/**
	 * 操作権限の判定（画面ID）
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
        "AND UP.HA_USER_ID = /*haUserId*/ " + 
        "AND UP.SERVICE_CD = /*serviceCd*/ " + 
        "AND RM.PAGE_ID = /*pageId*/ " +
        "ORDER BY RM.PAGE_ID"
		)
	@Arguments( { "haUserId", "companyCd", "serviceCd", "pageId" })
	public List<UserServicePartDto> selectByServicePage( String haUserId, Integer companyCd, String serviceCd, String pageId );
	
}
