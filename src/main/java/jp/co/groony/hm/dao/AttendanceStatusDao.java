/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.AttendanceStatusDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=AttendanceStatusDto.class)
public interface AttendanceStatusDao {

	/**
	 * 全て取得
	 * @return
	 */
	public AttendanceStatusDto[] selectAll();

	/**
	 * 会社コードとユーザIDで取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id" })
	public AttendanceStatusDto selectById(Integer companyCd, String haUserId);

	/**
	 * 登録処理
	 * @param dto
	 * @return
	 */
	public int insert(AttendanceStatusDto dto);

	/**
	 * 更新処理
	 * @param dto
	 * @return
	 */
	public int update(AttendanceStatusDto dto);

	/**
	 * 削除処理
	 * @param dto
	 * @return
	 */
	public int delete(AttendanceStatusDto dto);

}
