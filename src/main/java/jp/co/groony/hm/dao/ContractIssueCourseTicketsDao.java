package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.ContractIssueCourseTicketsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 契約書発行データ（コースチケット）DAO
 * @author shirokawa
 */
@S2Dao(bean=ContractIssueCourseTicketsDto.class)
public interface ContractIssueCourseTicketsDao {

	/**
	 * @return
	 */
	public ContractIssueCourseTicketsDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param contractIssueCourseTicketsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "reservation_cd",
			"contract_issue_course_tickets_no" })
	public ContractIssueCourseTicketsDto selectById(Integer companyCd,
			Integer officeCd, String termId, Long reservationCd,
			Integer contractIssueCourseTicketsNo);

	/**
	 * 予約番号から取得
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"contract_issue_course_tickets " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND term_id = /*termId*/ " +
				"AND reservation_cd = /*reservationCd*/ " +
			"ORDER BY " +
				"contract_issue_course_tickets_no ASC ")
	@Arguments({"companyCd", "officeCd", "termId", "reservationCd"})
	public List<ContractIssueCourseTicketsDto> selectByReservationCd(Integer companyCd, Integer officeCd, String termId, Long reservationCd);

	/**
	 * @param contractIssueCourseTicketsDto
	 * @return
	 */
	public int insert(
			ContractIssueCourseTicketsDto contractIssueCourseTicketsDto);

	/**
	 * @param contractIssueCourseTicketsDto
	 * @return
	 */
	public int update(
			ContractIssueCourseTicketsDto contractIssueCourseTicketsDto);

	/**
	 * @param contractIssueCourseTicketsDto
	 * @return
	 */
	public int delete(
			ContractIssueCourseTicketsDto contractIssueCourseTicketsDto);

}
