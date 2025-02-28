/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ReservationAccompanyLmDto;

/**
 * 予約同行者LM DAO
 * @author shirokawa
 */
@S2Dao(bean=ReservationAccompanyLmDto.class)
public interface ReservationAccompanyLmDao {

	/**
	 * @return
	 */
	public ReservationAccompanyLmDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationAccompanyLmNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd", "reservation_accompany_lm_no" })
	public ReservationAccompanyLmDto selectById(Integer companyCd, Integer officeCd, String termId, Long reservationCd,
			Integer reservationAccompanyLmNo);

	/**
	 * 予約コードから取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"reservation_accompany_lm " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ " +
			"ORDER BY " +
				"reservation_accompany_lm_no ASC ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public List<ReservationAccompanyLmDto> selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * @param reservationAccompanyLmDto
	 * @return
	 */
	public int insert(ReservationAccompanyLmDto reservationAccompanyLmDto);

	/**
	 * @param reservationAccompanyLmDto
	 * @return
	 */
	public int update(ReservationAccompanyLmDto reservationAccompanyLmDto);

	/**
	 * @param reservationAccompanyLmDto
	 * @return
	 */
	public int delete(ReservationAccompanyLmDto reservationAccompanyLmDto);

}
