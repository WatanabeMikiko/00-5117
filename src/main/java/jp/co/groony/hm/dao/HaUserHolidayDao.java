/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.HaUserHolidayDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店員休日DAO
 * 
 * @author kakuta
 */
@S2Dao(bean=HaUserHolidayDto.class)
public interface HaUserHolidayDao {

	/**
	 * 
	 * @return
	 */
	public HaUserHolidayDto[] selectAll();

	/**
	 * 
	 * @param companyCd 会社コード
	 * @param haUserId  ユーザID
	 * @param holiday   休日
	 * @return 店員休日DTO
	 */
	@Arguments({ "company_cd", "ha_user_id", "ha_user_holiday_no" })
	public HaUserHolidayDto selectById(Integer companyCd, String haUserId, Long haUserHolidayNo);
	
	/***
	 * 会社コード・ユーザID・休日をキーに店員休日DTOを取得する。
	 * 
	 * @param companyCd       会社コード
	 * @param tantouId        ユーザID
	 * @param reservationDate 休日
	 * @return 店員休日DTO
	 */
	@Sql(
			"SELECT * FROM ha_user_holiday huh " +
			 "WHERE huh.company_cd = /*companyCd*/ " +
			   "AND huh.ha_user_id = /*haUserId*/ " +
			   "AND huh.holiday = /*holiday*/ "
	)
	@Arguments({ "companyCd", "haUserId", "holiday" })
	public HaUserHolidayDto selectByCompanyCdHaUserIdHoliday(Integer companyCd, String haUserId, Timestamp holiday);

	/***
	 * 会社コード・ユーザIDをキーに店員休日DTOを取得する。
	 * 
	 * @param companyCd       会社コード
	 * @param tantouId        ユーザID
	 * @return 店員休日リスト
	 */
	@Sql(
			"SELECT * FROM ha_user_holiday huh " +
			 "WHERE huh.company_cd = /*companyCd*/ " +
			   "AND huh.ha_user_id = /*haUserId*/ " +
			   "AND huh.holiday >= current_date " +
			   "ORDER BY huh.holiday ASC "
	)
	@Arguments({ "companyCd", "haUserId" })
	public List<HaUserHolidayDto> selectByCompanyCdHaUserId(Integer companyCd, String haUserId);

	/**
	 * 
	 * @param haUserHolidayDto 店員休日DTO
	 * @return 件数
	 */
	@NoPersistentProperty("haUserHolidayNo")
	public int insert(HaUserHolidayDto haUserHolidayDto);

	/**
	 * 
	 * @param haUserHolidayDto 店員休日DTO
	 * @return 件数
	 */
	public int update(HaUserHolidayDto haUserHolidayDto);

	/**
	 * 
	 * @param haUserHolidayDto 店員休日DTO
	 * @return 件数
	 */
	public int delete(HaUserHolidayDto haUserHolidayDto);

}
