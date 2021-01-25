/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.GoodsInOutDto;

/**
 * 商品入出庫DAO
 * @author shirokawa
 *
 */
@S2Dao(bean=GoodsInOutDto.class)
public interface GoodsInOutDao {

	/**
	 * @return
	 */
	public GoodsInOutDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param goodsInOutNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "goods_in_out_no" })
	public GoodsInOutDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer goodsInOutNo);

	/**
	 * @param goodsInOutDto
	 * @return
	 */
	@NoPersistentProperty("goodsInOutNo")
	public int insert(GoodsInOutDto goodsInOutDto);

	/**
	 * @param goodsInOutDto
	 * @return
	 */
	@NoPersistentProperty("goodsInOutNo")
	public GoodsInOutDto select(GoodsInOutDto goodsInOutDto);

	/**
	 * @param goodsInOutDto
	 * @return
	 */
	public int update(GoodsInOutDto goodsInOutDto);

	/**
	 * 棚卸日時を設定する
	 * @param companyCd
	 * @param officeCd
	 * @param goodsStocktakingNo
	 * @param goodsStocktakingDate
	 * @param haUserId
	 * @return
	 */
	@Sql(	"UPDATE " +
				"goods_in_out " +
			"SET " +
				"goods_stocktaking_no = /*goodsStocktakingNo*/, " +
				"upd_user = /*haUserId*/, " +
				"upd_date = current_timestamp " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF officeCd != 0*/AND office_cd = /*officeCd*/ /*END*/ " +
				"AND goods_stocktaking_no IS NULL " +
				"AND goods_in_out_date <= /*goodsStocktakingDate*/ ")
	@Arguments({ "companyCd", "officeCd", "goodsStocktakingNo", "goodsStocktakingDate", "haUserId" })
	public int updateGoodsStocktakingNo(Integer companyCd, Integer officeCd, Integer goodsStocktakingNo, Timestamp goodsStocktakingDate, String haUserId);

	/**
	 * @param goodsInOutDto
	 * @return
	 */
	public int delete(GoodsInOutDto goodsInOutDto);

	/**
	 * 登録
	 *
	 * @param goodsInOutDtoList
	 * @return
	 */
	@NoPersistentProperty("goodsInOutNo")
	public int insertBatch(List<GoodsInOutDto> goodsInOutDtoList);

	/**
	 * 入出庫Noシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('goods_in_out_goods_in_out_no_seq') AS SEQ")
	public Integer getCurrvalgoodsInOutNoSeq();

}
