package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.AttendanceRoundoffDto;

/**
 * 出退勤時刻丸め値DAO
 * @author kakuta
 *
 */
@S2Dao(bean=AttendanceRoundoffDto.class)
public interface AttendanceRoundoffDao {


	/**
	 * Inserts new record into attendance roundoff
	 * @param AttendanceRoundoffDto
	 * @return
	 */
	public int insert(AttendanceRoundoffDto AttendanceRoundoffDto);

	/**
	 * Updates existing record in attendance roundoff
	 * @param AttendanceRoundoffDto
	 * @return
	 */
	public int update (AttendanceRoundoffDto AttendanceRoundoffDto);

	/**
	 * Deletes existing record in attendance roundoff
	 * @param AttendanceRoundoffDto
	 * @return
	 */
	public int delete(AttendanceRoundoffDto AttendanceRoundoffDto);

	/**
	 * Returns single record based on company code and office code
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql("SELECT ofc.company_cd,ofc.office_cd,ar.roundoff_value,ofc.reg_user,ofc.reg_date,ofc.upd_user,ofc.upd_date,"
			+ "ofc.sync_key_date,ofc.sync_kbn,ofc.of_name,ar.office_cd AS currOfficeCd "
			+ "FROM office ofc LEFT JOIN attendance_roundoff ar ON ofc.company_cd=ar.company_cd"
			+ " AND ofc.office_cd=ar.office_cd WHERE ofc.company_cd=/*companyCd*/ "
			+ "/*IF officeCd != null*/ AND ofc.office_cd = /*officeCd*/ /*END*/ ORDER BY ofc.of_name DESC "
			+"/*IF dispCntTo!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCntTo*/10/*END*/")

	@Arguments({"companyCd","officeCd","dispCntFrom","dispCntTo"})
	public List<AttendanceRoundoffDto> selectAttendanceOfAllStores(Integer companyCd,Integer officeCd,Integer dispCntFrom,Integer dispCntTo);

	/**
	 * Select round off values based on primary keys
	 * @param companyCd
	 * @param officeCcd
	 * @return
	 */

	@Sql("SELECT  roundoff_value FROM attendance_roundoff WHERE company_cd=/*companyCd*/ AND office_cd= /*officeCd*/")
	@Arguments({"companyCd","officeCd"})
	public Integer selectById(Integer companyCd,Integer officeCd);
}
