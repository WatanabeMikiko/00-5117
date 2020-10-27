/**
 * 一時会員用予約 Dao
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.dto.TemporaryReservationDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 一時会員用予約 Dao
 *
 * @author abe
 *
 */
@S2Dao(bean=TemporaryReservationDto.class)
public interface TemporaryReservationDao {

	/**
	 * @return
	 */
	public TemporaryReservationDto[] selectAll();

	/**
	 * @param temporaryNo
	 * @return
	 */
	@Arguments("temporary_no")
	public TemporaryReservationDto selectById(Integer temporaryNo);

	/**
	 * @param temporaryNo
	 * @return
	 */
	@Sql(
			"SELECT COUNT(*) " +
			"FROM temporary_reservation " +
			"WHERE temporary_no = /*temporaryNo*/ "
		)
	@Arguments("temporaryNo")
	public int selectCountById(Integer temporaryNo);

	/**
	 * @param temporaryReservationDto
	 * @return
	 */
	public int insert(TemporaryReservationDto temporaryReservationDto);

	/**
	 * @param temporaryReservationDto
	 * @return
	 */
	public int update(TemporaryReservationDto temporaryReservationDto);

	/**
	 * @param temporaryReservationDto
	 * @return
	 */
	public int delete(TemporaryReservationDto temporaryReservationDto);

	/**
	 * 指定日以前のデータ削除
	 * @param timestamp
	 */
	@Sql(
			"DELETE FROM temporary_reservation " +
			"WHERE upd_date < /*timestamp*/ "
		)
	@Arguments("timestamp")
	public int deleteByTimestamp(Timestamp timestamp);

	/**
	 * 一時会員予約番号シーケンス取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('temporary_reservation_temporary_no_seq') AS SEQ")
	public Integer getNextvalTemporaryNoSeq();

	/**
	 * 一時会員予約番号シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('temporary_reservation_temporary_no_seq') AS SEQ")
	public Integer getCurrvalTemporaryNoSeq();

}
