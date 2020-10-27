/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.TentativeReservationDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 仮予約Dao
 * @author mcea-yamada
 *
 */
@S2Dao(bean=TentativeReservationDto.class)
public interface TentativeReservationDao {

	/**
	 * @return
	 */
	public TentativeReservationDto[] selectAll();

	/**
	 *
	 * @param tReservationCd
	 * @return
	 */
	@Arguments( { "t_reservation_cd" } )
	public TentativeReservationDto selectById(Long tReservationCd);

	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("tReservationCd")
	public Long insert(TentativeReservationDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(TentativeReservationDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(TentativeReservationDto dto);

	/**
	 * 仮予約コードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('tentative_reservation_t_reservation_cd_seq') AS SEQ")
	public Long getCurrvalTentativeReservationCdSeq();

	/**
	 * 予約番号から仮予約を取得する
	 * @param tReservationNo
	 * @return
	 */
	@Sql("SELECT * FROM tentative_reservation WHERE t_reservation_no = /*t_reservation_no*/")
	@Arguments( { "t_reservation_no" } )
	public TentativeReservationDto selectByReservationNo(String tReservationNo);

	/**
	 * 期間内の予約を取得する。
	 * @param companyCd 　    会社コード
	 * @param officeCd        オフィスコード
	 * @param tantouId        担当ID
	 * @param reservationDate 予約日
	 * @param startTime       開始日時
	 * @param endTime         終了日時
	 * @return
	 */
	@Sql(	"SELECT " +
				" company_cd " +
				",office_cd " +
				",term_id " +
				",t_reservation_cd " +
				",true as main_reservation_flg " +
				",reservation_date " +
				",reservation_start_time " +
				",reservation_end_time " +
				",reservation_start_time as staff_start_time" +
				",reservation_end_time as staff_end_time" +
				",tantou_id " +
		      "FROM tentative_reservation r "+
			 "WHERE r.company_cd = /*companyCd*/ " +
			   "AND r.office_cd = /*officeCd*/ " +
			  "/*IF tantouId != null*/AND r.tantou_id = /*tantouId*//*END*/ " +
			  "/*IF reservationDate != null*/AND r.reservation_date = /*reservationDate*//*END*/ " +
			  "/*IF startTime != null*/AND r.reservation_end_time > /*startTime*//*END*/ " +
			  "/*IF endTime != null*/AND r.reservation_start_time < /*endTime*//*END*/ " +
			  "AND NOT r.delete_flag " +
			  "AND NOT r.cancel_flag " +
		  "ORDER BY r.reservation_start_time ASC, r.reservation_end_time ASC, r.tantou_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "tantouId", "reservationDate", "startTime", "endTime" } )
	public List<ReservationDto> selectReservationByPeriod(
			Integer companyCd, Integer officeCd, String tantouId, Timestamp reservationDate, Timestamp startTime, Timestamp endTime);
}
