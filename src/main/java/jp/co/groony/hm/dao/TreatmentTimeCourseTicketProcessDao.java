package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.TreatmentTimeCourseTicketProcessDto;

/**
 * コースチケット商品工程測定施術時間Dao
 * 
 * @author nidhi
 *
 */
@S2Dao(bean = TreatmentTimeCourseTicketProcessDto.class)
public interface TreatmentTimeCourseTicketProcessDao {

	/**
	 * @param treatmentTimeCourseTicketProcessDto
	 * @return
	 */
	public int insert(TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto);

	/**
	 * @param treatmentTimeCourseTicketProcessDto
	 * @return
	 */
	public int update(TreatmentTimeCourseTicketProcessDto treatmentTimeCourseTicketProcessDto);

	/**
	 * 主キーによる検索
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param reservationCourseTicketProcessChargeNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd",
			"reservation_course_ticket_process_charge_no" })
	public TreatmentTimeCourseTicketProcessDto selectById(Integer companyCd, Integer officeCd, String termId,
			Integer reservationCd, Integer reservationCourseTicketProcessChargeNo);

	/**
	 * 予約の取消し
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	@Sql("update treatment_time_course_ticket_process set delete_flag = true "
			+ "where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and term_id = /*termId*/ and reservation_cd = /*reservationCd*/")
	@Arguments({ "companyCd", "officeCd", "termId", "reservationCd" })
	public void updateCancelReservation(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

}