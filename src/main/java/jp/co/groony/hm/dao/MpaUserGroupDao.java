/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MpaUserGroupDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * ユーザグループ単位 メールアプリ参照権限TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MpaUserGroupDto.class)
public interface MpaUserGroupDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<MpaUserGroupDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param mpaNo
	 * @param haUserGrpCd
	 * @return
	 */
	@Arguments({ "company_cd", "mpa_no", "ha_user_grp_cd" })
	public MpaUserGroupDto selectById(Integer companyCd, Integer mpaNo, Integer haUserGrpCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param mpaUserGroupDto
	 * @return
	 */
	public int insert(MpaUserGroupDto mpaUserGroupDto);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param mpaUserGroupDto
	 * @return
	 */
	public int update(MpaUserGroupDto mpaUserGroupDto);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param mpaUserGroupDto
	 * @return
	 */
	public int delete(MpaUserGroupDto mpaUserGroupDto);

}
