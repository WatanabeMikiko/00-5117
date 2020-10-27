/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.PageHelpFilePathDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 各ページ ヘルプファイルパス DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=PageHelpFilePathDto.class)
public interface PageHelpFilePathDao {

	/**
	 * 全件取得
	 * @return
	 */
	public PageHelpFilePathDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param pageId
	 * @return
	 */
	@Sql(
			"SELECT" +
				"* " +
			"FROM " +
				"page_help_file_path " +
			"WHERE " +
				"page_id = /*pageId*/ "
			)
	@Arguments("pageId")
	public PageHelpFilePathDto selectById(String pageId);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(PageHelpFilePathDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(PageHelpFilePathDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(PageHelpFilePathDto dto);

}
