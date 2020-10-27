/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ShiftColorMapDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * シフトパターンテーブルDAO
 * @author ube
 *
 */
@S2Dao(bean=ShiftColorMapDto.class)
public interface ShiftColorMapDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<ShiftColorMapDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param shift_color_map_cd
	 * @return
	 */
	@Arguments( { "shift_color_map_cd" })
	public ShiftColorMapDto selectById(Integer shift_color_map_cd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
//	@CheckSingleRowUpdate(false)
//	public int insert(ShiftColorMapDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
//	public int update(ShiftColorMapDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
//	public int delete(ShiftColorMapDto dto);

	/**
	 * 全レコードを並び順ASCで取得
	 * @author ube
	 * @param companyCd			会社コード
	 * @return
	 */
	@Sql(
			"SELECT scm.* " +
			" FROM shift_color_map scm " +
			" ORDER BY scm.disp_order ASC "
	)
	public List<ShiftColorMapDto> selectAllOrderAsc();
}
