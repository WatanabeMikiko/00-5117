package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ReservationAccompanyDto;

/**
 * 予約同行者 Dao
 * @author shirokawa
 */
@S2Dao(bean=ReservationAccompanyDto.class)
public interface ReservationAccompanyDao {

	/**
	 * @return
	 */
	public ReservationAccompanyDto[] selectAll();

	/**
	 * 主キーから取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"reservation_accompany " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ " +
				"AND kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "kokyakuCd" })
	public ReservationAccompanyDto selectById(Integer companyCd, Integer officeCd, String termId, Long reservationCd,
			Integer kokyakuCd);

	/**
	 * 予約コードから取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"reservation_accompany " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ ")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd", "kokyakuCd" })
	public List<ReservationAccompanyDto> selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * insert
	 * @param reservationAccompanyDto
	 * @return
	 */
	public int insert(ReservationAccompanyDto reservationAccompanyDto);

	/**
	 * update
	 * @param reservationAccompanyDto
	 * @return
	 */
	public int update(ReservationAccompanyDto reservationAccompanyDto);

	/**
	 * delete
	 * @param reservationAccompanyDto
	 * @return
	 */
	public int delete(ReservationAccompanyDto reservationAccompanyDto);

	/**
	 * 予約コードから削除
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM reservation_accompany " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND term_id = /*termId*/ " +
			"AND reservation_cd = /*reservationCd*/ ")
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd" })
	public int deleteByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

}
