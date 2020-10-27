package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.UserSrvGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=UserSrvGroupDto.class)
public interface UserSrvGroupDao {

	public UserSrvGroupDto[] selectAll();

	@Arguments( { "ha_user_id", "company_cd", "srv_grp_cd" })
	public UserSrvGroupDto selectById(String haUserId, int companyCd,
			String srvGrpCd);

	public int insert(UserSrvGroupDto dto);

	public int update(UserSrvGroupDto dto);

	public int delete(UserSrvGroupDto dto);

	/**
	 * 会社コード、ユーザIDで取得
	 * @return
	 */
	@Query(
			"COMPANY_CD = /*companyCd*/ AND HA_USER_ID = /*haUserId*/ ORDER BY DISP_ORDER"
		)
	@Arguments( { "haUserId", "companyCd" })
	public List<UserSrvGroupDto> selectByHUserId(String haUserId, int companyCd);
	
	/**
	 * 会社コード、ユーザIDで取得
	 * （サービスが登録されているグループのみ取得）
	 * @return
	 */
	@Sql(
            "SELECT " +
            "USG.HA_USER_ID, " +
            "USG.COMPANY_CD, " +
            "USG.SRV_GRP_CD, " +
            "USG.DISP_ORDER, " +
            "USG.REG_USER, " +
            "USG.REG_DATE, " +
            "USG.UPD_USER, " +
            "USG.UPD_DATE " +
            "FROM " +
            "USER_SERVICE US, " +
            "USER_SRV_GROUP USG " +
            "WHERE " +
            "US.COMPANY_CD = /*companyCd*/ AND US.HA_USER_ID = /*haUserId*/ " +
            "AND US.HA_USER_ID = USG.HA_USER_ID " +
            "AND US.COMPANY_CD = USG.COMPANY_CD " +
            "AND US.SRV_GRP_CD = USG.SRV_GRP_CD " +
            "GROUP BY USG.HA_USER_ID, USG.COMPANY_CD, USG.SRV_GRP_CD, USG.DISP_ORDER, USG.REG_USER, USG.REG_DATE, USG.UPD_USER, USG.UPD_DATE " +
			"ORDER BY USG.DISP_ORDER"
		)
	@Arguments( { "haUserId", "companyCd" })
	public List<UserSrvGroupDto> selectHoldSrvByHUserId(String haUserId, int companyCd);
	
	/**
	 * 会社コード、ユーザIDで取得。表示順序でソートして指定された順番のレコードを一件取得
	 * @return
	 */
	@Query(
			"COMPANY_CD = /*companyCd*/ AND HA_USER_ID = /*haUserId*/ ORDER BY DISP_ORDER, TO_NUMBER(SRV_GRP_CD, '9999999999') LIMIT 1 OFFSET /*offset*/"
		)
	@Arguments( { "haUserId", "companyCd", "offset" })
	public UserSrvGroupDto selectByHUserIdOffset(String haUserId, int companyCd, int offset);
	
	/**
	 * 会社単位で表示順序の一番低い値を取得
	 * @param companyCd
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"SELECT " +
				"max(disp_order) " +
			"FROM " +
				"user_srv_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND HA_USER_ID = /*haUserId*/"
			)
	@Arguments( { "haUserId", "companyCd" })
	public int selectMaxDispOrderByCompanyCd( String haUserId, Integer companyCd );
	
	/**
	 * ユーザID・会社コードによる削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"user_srv_group " +
			"WHERE " +
				"ha_user_id = /*haUserId*/ " +
				"AND " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( { "haUserId", "companyCd" })
	public int deleteByUserIdCompnayCd( String haUserId, Integer companyCd );
	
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
				"user_srv_group " +
			"SET " +
				"ha_user_id = /*haUserId*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserIdOld*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haUserIdOld" })
	public int updateHaUserId( Integer companyCd, String haUserId, String haUserIdOld );
}
