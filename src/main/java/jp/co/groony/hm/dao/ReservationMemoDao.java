/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ReservationMemoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 予約メモDAO
 * @author shirokawa
 */
@S2Dao(bean=ReservationMemoDto.class)
public interface ReservationMemoDao {

	/**
	 * @return
	 */
	public ReservationMemoDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "reservation_date" })
	public ReservationMemoDto selectById(Integer companyCd, Integer officeCd,
			Timestamp reservationDate);

	/**
	 * 予約メモ登録日一覧取得
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @param month
	 * @return
	 */
	@Sql(	"SELECT " +
				"CAST(to_char(rm.reservation_date,'DD') AS decimal) AS reservationDate " +
			"FROM " +
				"reservation_memo rm " +
			"WHERE " +
				"rm.company_cd = /*companyCd*/ " +
				"AND rm.office_cd = /*officeCd*/ " +
				"AND rm.memo_text IS NOT NULL " +
				"AND NOT rm.memo_text = '' " +
				"AND CAST(to_char(rm.reservation_date,'YYYY') AS decimal) = /*year*/ " +
				"AND CAST(to_char(rm.reservation_date,'MM') AS decimal) = /*month*/ " +
			"GROUP BY " +
				"reservationDate ")
	@Arguments( { "companyCd", "officeCd", "year" , "month" })
	public List<Integer> selectReservationMemoDate(Integer companyCd,Integer officeCd,Integer year,Integer month);

	/**
	 * @param reservationMemoDto
	 * @return
	 */
	public int insert(ReservationMemoDto reservationMemoDto);

	/**
	 * @param reservationMemoDto
	 * @return
	 */
	public int update(ReservationMemoDto reservationMemoDto);

	/**
	 * @param reservationMemoDto
	 * @return
	 */
	public int delete(ReservationMemoDto reservationMemoDto);

}
