/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesCourseTicketsDetailsChangeLogDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 予約変更履歴（販売済コースチケット明細）
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesCourseTicketsDetailsChangeLogDto.class)
public interface SalesCourseTicketsDetailsChangeLogDao {

	/**
	 * 履歴ごとコースチケット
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
            "select * from sales_course_tickets_details_change_log " +
            "where " +
            "company_cd = /*companyCd*/ and office_cd = /*officeCd*/ " +
            "and term_id = /*termId*/ " +
            "and reservation_cd = /*reservationCd*/ " +
            "and reservation_change_log_no = /*reservationChangeLogNo*/ " +
            "and operation_term_id = /*operationTermId*/ " +
            "order by sales_course_tickets_no, sales_round_no"

			)
	@Arguments( { "companyCd", "officeCd", "termId", "reservationCd", "reservationChangeLogNo", "operationTermId" })
	public List<SalesCourseTicketsDetailsChangeLogDto> selectCourseTickets(Integer companyCd, Integer officeCd, String termId, Long reservationCd,
			Integer reservationChangeLogNo, String operationTermId);

	/**
	 * @param salesCourseTicketsDetailsChangeLogDto
	 * @return
	 */
	public int insert(
			SalesCourseTicketsDetailsChangeLogDto salesCourseTicketsDetailsChangeLogDto);


}
