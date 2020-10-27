/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.HaUserGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販促ユーザグループテーブル DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=HaUserGroupDto.class)
public interface HaUserGroupDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<HaUserGroupDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param haUserGrpCd
	 * @return
	 */
	@Arguments("ha_user_grp_cd")
	public HaUserGroupDto selectById(Integer haUserGrpCd);
	
	/**
	 * 会社コードによる検索
	 * @return
	 */
	@Arguments("company_cd")
	public List<HaUserGroupDto> selectByCompanyCd(Integer companyCd);
	
	/**
	 * 会社コードによる件数取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"ha_user_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments("companyCd")
	public int selectCntByCompanyCd(Integer companyCd);
	
	/**
	 * 会社コードで取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"ha_user_grp_name as haUserGrpNameStr " +
			"FROM " +
				"ha_user_group " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERGRP_ASC*/ORDER BY ha_user_grp_name ASC/*END*/ " +
			"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_HA_USERGRP_DESC*/ORDER BY ha_user_grp_name DESC/*END*/ " +
			"OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10 " 
		)
	@Arguments( { "companyCd", "sortType", "dispCntFrom", "dispCnt" } )
	public List<HaUserGroupDto> selectOnCompany(Integer companyCd, String sortType, int dispCntFrom, int dispCnt);
	
	/**
	 * グループコードシーケンスカレント取得
	 * @return
	 * @author ootsubo
	 */
	@Sql("SELECT CURRVAL('ha_user_group_ha_user_grp_cd_seq') AS SEQ")
	public int getCurrvalHaUserGrpCdSeq();

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("haUserGrpCd")
	public int insert(HaUserGroupDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(HaUserGroupDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(HaUserGroupDto dto);

}
