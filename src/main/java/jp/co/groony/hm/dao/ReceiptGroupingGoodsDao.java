/**
 * 
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.ReceiptGroupingGoodsDto;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 領収書区分商品DAO
 * @author kakuta
 *
 */
@S2Dao(bean=ReceiptGroupingGoodsDto.class)
public interface ReceiptGroupingGoodsDao {

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public ReceiptGroupingGoodsDto[] selectAll();

	/**
	 * 会社コード・領収書区分・商品IDをキーに検索
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param receiptGroupingCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM receipt_grouping_goods " +
			"WHERE company_cd = /*company_cd*/ " +
			"AND receipt_grouping_cd = /*receipt_grouping_cd*/ " +
			"AND goods_id = /*goods_id*/ "
		)
	@Arguments({ "company_cd", "receipt_grouping_cd", "goods_id" })
	public ReceiptGroupingGoodsDto selectById(Integer companyCd, String receiptGroupingCd, String goodsId);

	/**
	 * 会社コード・商品IDをキーに検索
	 * @author kakuta
	 * 
	 * @param 会社コード(companyCd)
	 * @param 商品ID(goodsId)
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM receipt_grouping_goods " +
			"WHERE company_cd = /*company_cd*/ " +
			"AND goods_id = /*goods_id*/ "
		)
	@Arguments({ "company_cd", "goods_id" })
	public List<ReceiptGroupingGoodsDto> selectByGoodsId(Integer companyCd, String goodsId);

	/**
	 * 挿入
	 * @author kakuta
	 * 
	 * @param receiptGroupingGoodsDto
	 * @return
	 */
	public int insert(ReceiptGroupingGoodsDto receiptGroupingGoodsDto);

	/**
	 * 更新
	 * @author kakuta
	 * 
	 * @param receiptGroupingGoodsDto
	 * @return
	 */
	public int update(ReceiptGroupingGoodsDto receiptGroupingGoodsDto);

	/**
	 * 削除
	 * @author kakuta
	 * 
	 * @param receiptGroupingGoodsDto
	 * @return
	 */
	public int delete(ReceiptGroupingGoodsDto receiptGroupingGoodsDto);

	/**
	 * 削除
	 * @author kakuta
	 * 
	 * @param receiptGroupingGoodsDto
	 * @return
	 */
	@Sql(
			"DELETE FROM receipt_grouping_goods " +
			"WHERE company_cd = /*company_cd*/ " +
			"AND goods_id = /*goods_id*/ "
		)
	@Arguments({ "company_cd", "goods_id" })
	public int deleteByGoodsId(Integer companyCd, String goodsId);

}
