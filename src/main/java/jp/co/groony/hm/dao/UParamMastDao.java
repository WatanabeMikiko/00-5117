/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.UParamMastDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=UParamMastDto.class)
public interface UParamMastDao {

	/**
	 * @return
	 */
	public List<UParamMastDto> selectAll();

	/**
	 * PKEY検索
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "param_cd" })
	public UParamMastDto selectById(Integer companyCd, String haUserId,
			String paramCd);
	
	/**
	 * ユーザID・会社コードによる削除
	 * @param dto
	 * @return
	 * @author ootsubo
	 */
	@Sql(
			"DELETE FROM " +
				"u_param_mast " +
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
				"u_param_mast " +
			"SET " +
				"ha_user_id = /*haUserId*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND " +
				"ha_user_id = /*haUserIdOld*/ "
			)
	@Arguments({ "companyCd", "haUserId", "haUserIdOld"})
	public int updateHaUserId( Integer companyCd, String haUserId, String haUserIdOld );

	/**
	 * @param dto
	 * @return
	 */
	public int insert(UParamMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(UParamMastDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(UParamMastDto dto);

}
