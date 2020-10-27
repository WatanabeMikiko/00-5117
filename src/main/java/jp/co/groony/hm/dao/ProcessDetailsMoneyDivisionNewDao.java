/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ProcessDetailsMoneyDivisionNewDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新工程詳細金額分配率DTO
 * @author kakuta
 *
 */
@S2Dao(bean=ProcessDetailsMoneyDivisionNewDto.class)
public interface ProcessDetailsMoneyDivisionNewDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public ProcessDetailsMoneyDivisionNewDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @param processId
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "goods_id", "process_id" })
	public ProcessDetailsMoneyDivisionNewDto selectById(Integer companyCd,
			Integer officeCd, String goodsId, Integer processId);

	/**
	 * @author kakuta
	 * 
	 * @param processDetailsMoneyDivisionNewDto
	 * @return
	 */
	public int insert(
			ProcessDetailsMoneyDivisionNewDto processDetailsMoneyDivisionNewDto);

	/**
	 * @author kakuta
	 * 
	 * @param processDetailsMoneyDivisionNewDto
	 * @return
	 */
	public int update(
			ProcessDetailsMoneyDivisionNewDto processDetailsMoneyDivisionNewDto);

	/**
	 * @author kakuta
	 * 
	 * @param processDetailsMoneyDivisionNewDto
	 * @return
	 */
	public int delete(
			ProcessDetailsMoneyDivisionNewDto processDetailsMoneyDivisionNewDto);

	/**
	 * 商品IDをキーにレコード削除
	 * @author kakuta
	 * 
	 * @param goodsGoodsPriceNewDto
	 * @return
	 */
	@Sql(
			"DELETE FROM process_details_money_division_new WHERE company_cd = /*companyCd*/ AND goods_id = /*goodsId*/"
			)
	@Arguments( {"companyCd", "goodsId"} )
	public void deleteByGoodsId(Integer companyCd, String goodsId);
}
