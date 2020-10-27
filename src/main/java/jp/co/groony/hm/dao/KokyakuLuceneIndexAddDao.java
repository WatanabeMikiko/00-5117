/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuLuceneIndexAddDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客luceneインデックス作成予定データDao
 *
 * @author kakuta
 *
 */
@S2Dao(bean=KokyakuLuceneIndexAddDto.class)
public interface KokyakuLuceneIndexAddDao {

	/**
	 * 全件検索
	 *
	 * @author kakuta
	 *
	 * @return
	 */
	public KokyakuLuceneIndexAddDto[] selectAll();

	/**
	 * 主キー検索
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	@Arguments({ "company_cd", "kokyaku_cd" })
	public KokyakuLuceneIndexAddDto selectById(Integer companyCd,
			Integer kokyakuCd);

	/**
	 * 会社コード、顧客データ格納フォルダをグループ化して取得
	 * @return
	 */
	@Sql(
			"SELECT " +
				"company_cd, " +
				"storage_folder_name " +
			"FROM " +
				"kokyaku_lucene_index_add " +
			"GROUP BY " +
				"company_cd, storage_folder_name " +
			"ORDER BY " +
				"company_cd asc, storage_folder_name asc "
			)
	public List<KokyakuLuceneIndexAddDto> selectStorageFolderGroup();

	/**
	 * 挿入
	 *
	 * @author kakuta
	 *
	 * @param kokyakuLuceneIndexAddDto
	 * @return
	 */
	public int insert(KokyakuLuceneIndexAddDto kokyakuLuceneIndexAddDto);

	/**
	 * 更新
	 *
	 * @author kakuta
	 *
	 * @param kokyakuLuceneIndexAddDto
	 * @return
	 */
	public int update(KokyakuLuceneIndexAddDto kokyakuLuceneIndexAddDto);

	/**
	 * 削除
	 *
	 * @author kakuta
	 *
	 * @param kokyakuLuceneIndexAddDto
	 * @return
	 */
	public int delete(KokyakuLuceneIndexAddDto kokyakuLuceneIndexAddDto);

	/**
	 * 主キーを条件に削除
	 *
	 * @author kakuta
	 *
	 * @param kokyakuLuceneIndexAddDto
	 * @return
	 */
	@Query("company_cd = /*companyCd*/ AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments( {"companyCd" , "kokyakuCd"} )
	public int deleteByPkey(Integer companyCd, Integer kokyakuCd);

}
