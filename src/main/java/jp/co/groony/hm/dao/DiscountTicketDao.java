/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;
import jp.co.groony.hm.dto.DiscountTicketDto;
import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 割引マスタdao
 * @author t.mukaiyama
 */
@S2Dao(bean=DiscountTicketDto.class)
public interface DiscountTicketDao {

	/**
	 * @return
	 */
	public DiscountTicketDto[] selectAll();

	/**
	 * @param companyCd
	 * @param discountTicketId
	 * @return
	 */
	@Sql(
		"select * from discount_ticket where company_cd = /*companyCd*/ and discount_ticket_id = /*discountTicketId*/"
			)
	@Arguments({ "companyCd", "discountTicketId" })
	public DiscountTicketDto selectById(Integer companyCd,
			Integer discountTicketId);

	//スプレッド add 20210118 start
	/**
	 *
	 * @param companyCd
	 * @param isDiscountAtSales
	 * @return
	 */
	@Sql(
		"SELECT * FROM discount_ticket WHERE company_cd = /*companyCd*/ " +
		"/*IF !isDiscountAtSales*/ AND discount_ticket_kbn !='3' /*END*/ ORDER BY disp_order"
			)
	@Arguments({ "companyCd","isDiscountAtSales" })
	public List<DiscountTicketDto> selectByCompanyCdAndType(Integer companyCd,boolean isDiscountAtSales);
	//スプレッド add 20210118 end

	/**
	 * @param discountTicketDto
	 * @return
	 */
	@NoPersistentProperty("discountTicketId")
	public int insert(DiscountTicketDto discountTicketDto);

	/**
	 * @param discountTicketDto
	 * @return
	 */
	public int update(DiscountTicketDto discountTicketDto);

	/**
	 * @param discountTicketDto
	 * @return
	 */
	public int delete(DiscountTicketDto discountTicketDto);

}
