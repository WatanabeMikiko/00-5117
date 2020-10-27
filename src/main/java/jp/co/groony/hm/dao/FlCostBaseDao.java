/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.FlCostBaseDto;
import jp.co.groony.hm.dto.FlCostDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=FlCostBaseDto.class)
public interface FlCostBaseDao {

	/**
	 * @return
	 */
	public FlCostBaseDto[] selectAll();

	/**
	 * @param itemCd
	 * @param materialCost
	 * @param personnelExpenses
	 * @return
	 */
	@Arguments( { "item_cd", "material_cost", "personnel_expenses" })
	public FlCostBaseDto selectById(Integer itemCd, Integer materialCost,
			Integer personnelExpenses);


	/**
	 * @param itemCd
	 * @param materialCost
	 * @param personnelExpenses
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	material_cost as materialCost, " +
			"	personnel_expenses as personnelExpenses " +
			"FROM " +
			"	fl_cost_base " +
			"WHERE " +
			"	item_cd = /*itemCd*/ "
			)
	@Arguments( { "itemCd" })
	public FlCostDto selectItemCd(Integer itemCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(FlCostBaseDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(FlCostBaseDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(FlCostBaseDto dto);

}
