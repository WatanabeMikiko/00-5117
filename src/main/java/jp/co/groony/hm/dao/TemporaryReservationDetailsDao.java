/**
 * 一時会員用予約詳細 Dao
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.TemporaryReservationDetailsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 一時会員用予約詳細 Dao
 *
 *  * @author abe
 *
 */
@S2Dao(bean=TemporaryReservationDetailsDto.class)
public interface TemporaryReservationDetailsDao {

	/**
	 * @return
	 */
	public TemporaryReservationDetailsDto[] selectAll();

	/**
	 * @param temporaryNo
	 * @param temporaryDetailsNo
	 * @return
	 */
	@Arguments({ "temporary_no", "temporary_details_no" })
	public TemporaryReservationDetailsDto selectById(Integer temporaryNo,
			Integer temporaryDetailsNo);

	/**
	 * @param temporaryNo
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM temporary_reservation_details " +
			"WHERE temporary_no = /*temporaryNo*/ " +
			"ORDER BY temporary_details_no "
		)
	@Arguments({ "temporaryNo"})
	public List<TemporaryReservationDetailsDto> selectByTemporaryNo(Integer temporaryNo);

	/**
	 * @param temporaryReservationDetailsDto
	 * @return
	 */
	public int insert(
			TemporaryReservationDetailsDto temporaryReservationDetailsDto);

	/**
	 * @param temporaryReservationDetailsDto
	 * @return
	 */
	public int update(
			TemporaryReservationDetailsDto temporaryReservationDetailsDto);

	/**
	 * @param temporaryReservationDetailsDto
	 * @return
	 */
	public int delete(
			TemporaryReservationDetailsDto temporaryReservationDetailsDto);

	/**
	 * 一時会員予約番号で削除
	 * @param temporary_no
	 */
	@Sql(
			"DELETE FROM temporary_reservation_details " +
			"WHERE temporary_no = /*temporaryNo*/ "
		)
	@Arguments("temporaryNo")
	public int deleteById(Integer temporaryNo);

	/**
	 * 指定日以前のデータ削除
	 * @param temporary_no
	 */
	@Sql(
			"DELETE FROM temporary_reservation_details " +
			"WHERE upd_date < /*timestamp*/ "
		)
	@Arguments("timestamp")
	public int deleteByTimestamp(Timestamp timestamp);

	/**
	 * 一時会員予約明細番号シーケンス取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('temporary_reservation_details_temporary_details_no_seq') AS SEQ")
	public Integer getNextvalTemporaryDetailsNoSeq();

	/**
	 * 一時会員予約明細番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('temporary_reservation_details_temporary_details_no_seq') AS SEQ")
	public Integer getCurrvalTemporaryDetailsNoSeq();

}
