/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.CourseTicketsAvailablePriceNewDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新コースチケット利用額DAO
 * @author kakuta
 *
 */
@S2Dao(bean=CourseTicketsAvailablePriceNewDto.class)
public interface CourseTicketsAvailablePriceNewDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public CourseTicketsAvailablePriceNewDto[] selectAll();

	/**
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param goodsId
	 * @param roundNo
	 * @return
	 */
	@Arguments({ "company_cd", "goods_id", "round_no" })
	public CourseTicketsAvailablePriceNewDto selectById(Integer companyCd,
			String goodsId, Integer roundNo);

	/**
	 * @author kakuta
	 * 
	 * @param courseTicketsAvailablePriceNewDto
	 * @return
	 */
	public int insert(
			CourseTicketsAvailablePriceNewDto courseTicketsAvailablePriceNewDto);

	/**
	 * @author kakuta
	 * 
	 * @param courseTicketsAvailablePriceNewDto
	 * @return
	 */
	public int update(
			CourseTicketsAvailablePriceNewDto courseTicketsAvailablePriceNewDto);

	/**
	 * @author kakuta
	 * 
	 * @param courseTicketsAvailablePriceNewDto
	 * @return
	 */
	public int delete(
			CourseTicketsAvailablePriceNewDto courseTicketsAvailablePriceNewDto);

	/**
	 * 商品IDをキーにレコード削除
	 * @author kakuta
	 * 
	 * @param goodsGoodsPriceNewDto
	 * @return
	 */
	@Sql(
			"DELETE FROM course_tickets_available_price_new WHERE company_cd = /*companyCd*/ AND goods_id = /*goodsId*/"
			)
	@Arguments( {"companyCd", "goodsId"} )
	public void deleteByGoodsId(Integer companyCd, String goodsId);

}
