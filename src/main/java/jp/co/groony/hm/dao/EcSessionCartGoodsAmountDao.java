/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.EcSessionCartGoodsAmountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * セッション買い物カゴ
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=EcSessionCartGoodsAmountDto.class)
public interface EcSessionCartGoodsAmountDao {

	/**
	 * 主キー
	 *
	 * @return
	 */
	@Sql(
		"select * from ec_session_cart_goods_amount " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecga_goods_id = /*goodsId*/ and ecga_session_id = /*sessionId*/"
		)
	@Arguments( { "companyCd", "officeCd", "goodsId", "sessionId" })
	public EcSessionCartGoodsAmountDto selectByKey(Integer companyCd, Integer officeCd, String goodsId, String sessionId);


	/**
	 * @param ecSessionCartGoodsAmountDto
	 * @return
	 */
	public int insert(EcSessionCartGoodsAmountDto ecSessionCartGoodsAmountDto);

	/**
	 * @param ecSessionCartGoodsAmountDto
	 * @return
	 */
	public int update(EcSessionCartGoodsAmountDto ecSessionCartGoodsAmountDto);

	/**
	 * @param ecSessionCartGoodsAmountDto
	 * @return
	 */
	public int delete(EcSessionCartGoodsAmountDto ecSessionCartGoodsAmountDto);


	/**
	 * 他人の買い物カゴに入っている商品数
	 * @return
	 */
	@Sql(
		"select coalesce(sum(ecga_amount), 0) from ec_session_cart_goods_amount " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecga_goods_id = /*goodsId*/ and ecga_session_id != /*sessionId*/"
		)
	@Arguments( { "companyCd", "officeCd", "goodsId", "sessionId" })
	public Integer selectAmountByOtherSessionId(Integer companyCd, Integer officeCd, String goodsId, String sessionId);

	/**
	 * 購入商品をDBから削除（セッション単位）
	 *
	 * @return
	 */
	@Sql(
		"delete from ec_session_cart_goods_amount " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and ecga_session_id = /*sessionId*/"
		)
	@Arguments( { "companyCd", "officeCd", "sessionId" })
	public int deleteGoodsBySessionId(Integer companyCd, Integer officeCd, String sessionId);

	/**
	 * 3時間前のレコードを削除
	 * @return
	 */
	@Sql("delete from ec_session_cart_goods_amount where to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-3 hours', 'yyyymmddhh24miss')")
	public int delete3Hour();
}
