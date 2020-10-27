/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MessangerInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * グループウェア windowsアプリ
 * メッセンジャー利用ユーザ情報TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MessangerInfoDto.class)
public interface MessangerInfoDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MessangerInfoDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id" })
	public MessangerInfoDto selectById(Integer companyCd, String haUserId);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(MessangerInfoDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MessangerInfoDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MessangerInfoDto dto);

}
