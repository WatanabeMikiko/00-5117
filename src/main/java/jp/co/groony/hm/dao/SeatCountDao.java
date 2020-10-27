/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.dto.SeatCountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 客席DAO
 * @author shimajiri
 */
@S2Dao(bean=SeatCountDto.class)
public interface SeatCountDao {

	/**
	 * @return
	 */
	public SeatCountDto[] selectAll();

	/**
	 * @param scSeatCountCd
	 * @return
	 */
	@Arguments("sc_seat_count_cd")
	public SeatCountDto selectById(Integer scSeatCountCd);

	/**
	 *
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			"	seat_count " +
			"WHERE " +
			"	company_cd = /*companyCd*/ " +
			"/*IF officeCd != NULL*/ AND " +
			"	office_cd = /*officeCd*/ /*END*/ " +
			"ORDER BY " +
			"	sc_open_date DESC "
			)
	@Arguments({"companyCd", "officeCd"})
	public List<SeatCountDto> selectSeatCountList(Integer companyCd,Integer offiseCd);

	/**
	 * 座席数の取得
	 *
	 * @param companyCd
	 * @param offiseCd
	 * @param time
	 * @return
	 */
	@Sql( "SELECT "
			+ "* "
		+ "FROM "
			+ "seat_count "
		+ "WHERE "
			+ "company_cd = /*companyCd*/ "
			+ "/*IF offiseCd != null*/ AND office_cd = /*offiseCd*/ /*END*/"
			+ "/*IF time != null*/ AND sc_open_date <= /*time*/ /*END*/"
		+ "ORDER BY "
			+ "sc_open_date DESC "
		+ "OFFSET 0 LIMIT 1 ")
	@Arguments({"companyCd","offiseCd","time"})
	public SeatCountDto selectSeat(Integer companyCd, Integer offiseCd, Date time);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SeatCountDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SeatCountDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SeatCountDto dto);

}
