/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PopCategoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=PopCategoryDto.class)
public interface PopCategoryDao {

	/**
	 * @return
	 */
	@Query(
			"ORDER BY PC_DISP_ORDER"
		)
	public List<PopCategoryDto> selectAll();

	/**
	 * @param pcNo
	 * @return
	 */
	@Arguments("pc_no")
	public PopCategoryDto selectById(Integer pcNo);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("pcNo")
	public int insert(PopCategoryDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(PopCategoryDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(PopCategoryDto dto);


	/**
	 * @return
	 */
	@Sql(
		"SELECT " +
			"PC.* " +
			",count(pd.pc_no) as pd_count " +
		"FROM " +
			"pop_category pc " +
		"LEFT JOIN " +
			"POP_DESIGN pd " +
		"ON " +
			"pc.pc_no = pd.pc_no " +
		"GROUP BY " +
			"pc.pc_no " +
			",pc.pc_name " +
			",pc.reg_user " +
			",pc.reg_date " +
			",pc.upd_user " +
			",pc.upd_date " +
			",pc.pc_disp_order " +
			",pc.pc_design_col " +
		"ORDER BY pc.PC_DISP_ORDER "
		)
	public  List<PopCategoryDto> selectAllPlusCount();
}
