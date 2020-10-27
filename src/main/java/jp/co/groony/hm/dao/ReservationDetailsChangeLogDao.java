/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ReservationDetailsChangeLogDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 予約変更履歴（明細）
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=ReservationDetailsChangeLogDto.class)
public interface ReservationDetailsChangeLogDao {

	/**
	 * 履歴ごと商品
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationChangeLogNo
	 * @param operationTermId
	 * @return
	 */
	@Sql(
            "select * from reservation_details_change_log " +
            "where " +
            "company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
            "and term_id = /*termId*/ " +
            "and reservation_cd = /*reservationCd*/ " +
            "and reservation_change_log_no = /*reservationChangeLogNo*/ " +
            "and operation_term_id = /*operationTermId*/ " +
            "order by reservation_details_cd"
			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "reservationChangeLogNo", "operationTermId" })
	public List<ReservationDetailsChangeLogDto> selectDetails(Integer companyCd, Integer officeCd, String termId, Long reservationCd,
			Integer reservationChangeLogNo, String operationTermId);

	/**
	 * @param reservationDetailsChangeLogDto
	 * @return
	 */
	public int insert(
			ReservationDetailsChangeLogDto reservationDetailsChangeLogDto);


}
