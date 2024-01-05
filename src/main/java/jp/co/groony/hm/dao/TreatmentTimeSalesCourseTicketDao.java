package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.TreatmentTimeSalesCourseTicketDto;

/**
 * 測定施術時間Dao
 * 
 * @author nidhi
 *
 */
@S2Dao(bean = TreatmentTimeSalesCourseTicketDto.class)
public interface TreatmentTimeSalesCourseTicketDao {

	/**
	 * @param treatmentTimeSalesCourseTicketDto
	 * @return
	 */
	public int insert(TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto);

	/**
	 * @param treatmentTimeSalesCourseTicketDto
	 * @return
	 */
	public int update(TreatmentTimeSalesCourseTicketDto treatmentTimeSalesCourseTicketDto);

	/**
	 * 主キーによる検索
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param salesCourseTicketsNo
	 * @param salesRoundNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd", "sales_course_tickets_no", "sales_round_no" })
	public TreatmentTimeSalesCourseTicketDto selectById(Integer companyCd, Integer officeCd, String termId,
			Long reservationCd, Integer salesCourseTicketsNo, Integer salesRoundNo);

}