/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.NewReservationFormGoodsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 新規予約フォーム 商品
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=NewReservationFormGoodsDto.class)
public interface NewReservationFormGoodsDao {

	/**
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"select * from new_reservation_form_goods where company_cd = /*companyCd*/ and form_no = /*formNo*/ order by goods_id"
		 )
	@Arguments({ "companyCd", "formNo" })
	public List<NewReservationFormGoodsDto> selectByFormNo(Integer companyCd, Integer formNo);


	/**
	 * 商品情報
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"select g.* from new_reservation_form_goods nrf " +
		"inner join goods g on (g.company_cd = nrf.company_cd and g.gds_goods_id = nrf.goods_id) " +
		"where " +
		"nrf.company_cd = /*companyCd*/ " +
		"and nrf.form_no = /*formNo*/ " +
		"order by nrf.goods_id"
		 )
	@Arguments({ "companyCd", "formNo" })
	public List<GoodsDto> selectGoodsByFormNo(Integer companyCd, Integer formNo);

	/**
	 * 商品名のみ
	 *
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"select g.gds_goods_name from new_reservation_form_goods nrf " +
		"inner join goods g on (g.company_cd = nrf.company_cd and g.gds_goods_id = nrf.goods_id) " +
		"where " +
		"nrf.company_cd = /*companyCd*/ " +
		"and nrf.form_no = /*formNo*/ " +
		"order by nrf.goods_id"
		 )
	@Arguments({ "companyCd", "formNo" })
	public List<String> selectGoodsNameByFormNo(Integer companyCd, Integer formNo);


	/**
	 * @param newReservationFormGoodsDto
	 * @return
	 */
	public int insert(NewReservationFormGoodsDto newReservationFormGoodsDto);

	/**
	 * @param newReservationFormGoodsDto
	 * @return
	 */
	public int update(NewReservationFormGoodsDto newReservationFormGoodsDto);

	/**
	 * @param newReservationFormGoodsDto
	 * @return
	 */
	public int delete(NewReservationFormGoodsDto newReservationFormGoodsDto);

	/**
	 * @param companyCd
	 * @param formNo
	 * @return
	 */
	@Sql(
		"delete from new_reservation_form_goods where company_cd = /*companyCd*/ and form_no = /*formNo*/"
		 )
	@Arguments({ "companyCd", "formNo" })
	public int deleteByFormNo(Integer companyCd, Integer formNo);

	/**
	 * 登録
	 *
	 * @param goodsInOutDtoList
	 * @return
	 */
	public int insertBatch(List<NewReservationFormGoodsDto> newReservationFormGoodsDtoList);
}
