/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CompanyInfoMessageDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 会社内メッセージ
 * @author ootsubo
 *
 */
@S2Dao(bean=CompanyInfoMessageDto.class)
public interface CompanyInfoMessageDao {

/*----------------------------------------------*/
/* select	 									*/
/*----------------------------------------------*/
	/**
	 * 全件検索
	 * @return
	 */
	public List<CompanyInfoMessageDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Arguments("company_cd")
	public CompanyInfoMessageDto selectById(Integer companyCd);

/*----------------------------------------------*/
/* insert	 									*/
/*----------------------------------------------*/
	/**
	 * 登録
	 * @param message
	 * @return
	 */
	public int insert(CompanyInfoMessageDto message);

/*----------------------------------------------*/
/* update	 									*/
/*----------------------------------------------*/
	/**
	 * 更新
	 * @param message
	 * @return
	 */
	public int update(CompanyInfoMessageDto message);

/*----------------------------------------------*/
/* delete	 									*/
/*----------------------------------------------*/
	/**
	 * 削除
	 * @param message
	 * @return
	 */
	public int delete(CompanyInfoMessageDto message);

}
