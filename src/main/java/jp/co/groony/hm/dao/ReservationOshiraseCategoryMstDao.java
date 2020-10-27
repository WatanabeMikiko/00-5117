/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * LiveMembers お知らせ カテゴリーマスタ
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationOshiraseCategoryMstDto.class)
public interface ReservationOshiraseCategoryMstDao {

	/**
	 * @param companyCd
	 * @param reservationOshiraseCategoryCd
	 * @return
	 */
	@Sql(
		"SELECT * from reservation_oshirase_category_mst where company_cd = /*companyCd*/ and reservation_oshirase_category_cd = /*reservationOshiraseCategoryCd*/"
			)
	@Arguments({ "companyCd", "reservationOshiraseCategoryCd" })
	public ReservationOshiraseCategoryMstDto selectById(Integer companyCd, Integer reservationOshiraseCategoryCd);

	/**
	 * 会社コードで取得
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT * from reservation_oshirase_category_mst where company_cd = /*companyCd*/ order by roc_order"
			)
	@Arguments({ "companyCd" })
	public List<ReservationOshiraseCategoryMstDto> selectByCompanyCd(Integer companyCd);

	/**
	 * 会社コードで件数
	 *
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT count(1) from reservation_oshirase_category_mst where company_cd = /*companyCd*/"
			)
	@Arguments({ "companyCd" })
	public int selectCntBycompanyCd(Integer companyCd);

	/**
	 * カテゴリコードリストから取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseCategoryCdList
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"reservation_oshirase_category_mst " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"/*IF reservationOshiraseCategoryCdList != null && reservationOshiraseCategoryCdList.size() > 0*/ " +
					"AND reservation_oshirase_category_cd IN /*reservationOshiraseCategoryCdList*/(0) " +
				"--ELSE " +
					"AND false " +
				"/*END*/ " +
			"order by roc_order"
		)
	@Arguments({"companyCd","reservationOshiraseCategoryCdList"})
	public List<ReservationOshiraseCategoryMstDto> selectByCategoryCdList(Integer companyCd, List<Integer> reservationOshiraseCategoryCdList);

	/**
	 * @param reservationOshiraseCategoryMstDto
	 * @return
	 */
	@NoPersistentProperty("reservationOshiraseCategoryCd")
	public int insert(ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto);

	/**
	 * @param reservationOshiraseCategoryMstDto
	 * @return
	 */
	public int update(ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto);

	/**
	 * @param reservationOshiraseCategoryMstDto
	 * @return
	 */
	public int delete(ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto);

	/**
	 * 並び順の更新
	 *
	 * @param companyCd
	 * @param reservationOshiraseCategoryCd
	 * @param rocOrder
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"update reservation_oshirase_category_mst " +
		"set roc_order = /*rocOrder*/, upd_user = /*haUserId*/, upd_date = current_timestamp " +
		"where " +
		"company_cd = /*companyCd*/ and reservation_oshirase_category_cd = /*reservationOshiraseCategoryCd*/"
			)
	@Arguments({ "companyCd", "reservationOshiraseCategoryCd", "rocOrder", "haUserId" })
	public int updateOrderById(Integer companyCd, Integer reservationOshiraseCategoryCd, Integer rocOrder, String haUserId);

	/**
	 * キーで削除
	 *
	 * @param companyCd
	 * @param reservationOshiraseCategoryCd
	 * @return
	 */
	@Sql(
		"delete from reservation_oshirase_category_mst " +
		"where " +
		"company_cd = /*companyCd*/ and reservation_oshirase_category_cd = /*reservationOshiraseCategoryCd*/"
			)
	@Arguments({ "companyCd", "reservationOshiraseCategoryCd" })
	public int deleteById(Integer companyCd, Integer reservationOshiraseCategoryCd);
}
