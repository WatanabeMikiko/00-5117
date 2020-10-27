/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MailLuceneDataCtrlInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * ジョイントメールLuceneデータ処理コントローラ情報TBL　DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailLuceneDataCtrlInfoDto.class)
public interface MailLuceneDataCtrlInfoDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailLuceneDataCtrlInfoDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param id
	 * @return
	 */
	@Arguments("id")
	public MailLuceneDataCtrlInfoDto selectById(Integer id);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(MailLuceneDataCtrlInfoDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailLuceneDataCtrlInfoDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailLuceneDataCtrlInfoDto dto);

}
