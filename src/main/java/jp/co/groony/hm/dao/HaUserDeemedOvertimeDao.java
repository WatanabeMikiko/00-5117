package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;

/**
 * 販促ユーザみなし残業DAO
 * @author kakuta
 *
 */
@S2Dao(bean = HaUserDeemedOvertimeDto.class)
public interface HaUserDeemedOvertimeDao {

	/**
	 *
	 * @param dto
	 * @return
	 */
	public int insert(HaUserDeemedOvertimeDto dto);

	/**
	 *
	 * @param dto
	 * @return
	 */
	public int delete(HaUserDeemedOvertimeDto dto);



/**
 *
 * @param companyCd
 * @param haUserId
 * @param deemedYear
 * @param deemedMonth
 * @return
 */
	@Sql(
			"select * from ha_user_deemed_overtime where company_cd = /*companyCd*/ and ha_user_id = /*haUserId*/ and year_of_application = /*deemedYear*/ and month_of_application = /*deemedMonth*/"
			)
		@Arguments( { "companyCd", "haUserId","deemedYear","deemedMonth" })
		public HaUserDeemedOvertimeDto selectById(Integer companyCd, String haUserId, Integer deemedYear, Integer deemedMonth);


	/**
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */

	@Sql(
			"select * from ha_user_deemed_overtime where company_cd = /*companyCd*/ and ha_user_id = /*haUserId*/"
			)
	@Arguments( { "companyCd", "haUserId" })
	public HaUserDeemedOvertimeDto selectByCompanyHauserId(Integer companyCd, String haUserId);

	/**
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */

	@Sql("SELECT * FROM ha_user_deemed_overtime WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ ORDER BY year_of_application, month_of_application")
	@Arguments({ "companyCd", "haUserId" })
	public List<HaUserDeemedOvertimeDto> selectUserById(Integer companyCd, String haUserId);

	/**
	 *
	 * @param dto
	 * @return
	 */
	public int update(HaUserDeemedOvertimeDto dto);

	@Sql(
			"UPDATE ha_user_deemed_overtime SET ha_user_id = /*haUserId*/ WHERE company_cd = /*companyCd*/ AND year_of_application = /*yearOfApplication*/"+
	" AND month_of_application= /*monthOfApplication*/ "+
	 "AND deemed_overtime_hours= /*deemedOvertimeHours*/"+
	 "AND deemed_overtime_minutes= /*deemedOvertimeMinutes*/"+
	 "AND reg_user= /*regUser*/"+
	 "AND reg_date= /*regDate*/"+
	 "AND upd_user= /*updUser*/"+
	 "AND upd_date= /*updDate*/"
	 )
	@Arguments({ "companyCd", "haUserId", "yearOfApplication", "monthOfApplication" ,"deemedOvertimeHours","deemedOvertimeMinutes","regUser","regDate","updUser","updDate" })
	public int updateHaUserDeemedOvertime(  Integer companyCd,String haUserId, Integer yearOfApplication, Integer monthOfApplication,
			Integer deemedOvertimeHours,Integer deemedOvertimeMinutes,String regUser,Timestamp regDate,String updUser,Timestamp updDate);

	@Sql(
			"SELECT * FROM ha_user_deemed_overtime " +
			"WHERE company_cd=/*companyCd*/38 AND ha_user_id=/*haUserId*/'test1' " +
			"AND to_date(year_of_application || '/' || month_of_application || '/1', 'YYYY/MM/DD') <= /*appDate*/'2022/01/01' " +
			"ORDER BY year_of_application DESC, month_of_application DESC " +
			"LIMIT 1 "
		)
	@Arguments({"companyCd","haUserId","appDate"})
	public HaUserDeemedOvertimeDto selectLatestDeemedSettings(Integer companyCd, String haUserId, Timestamp appDate);


	@Sql(
			"UPDATE ha_user_deemed_overtime SET month_of_application= /*monthOfApplication*/ , "+
	  " year_of_application= /*yearOfApplication*/ ,"+
	 " deemed_overtime_hours= /*deemedOvertimeHours*/ ,"+
	 " deemed_overtime_minutes= /*deemedOvertimeMinutes*/ ,"+
	 " upd_user= /*updUser*/ ,"+
	 " upd_date= /*updDate*/" +
	" WHERE company_cd = /*companyCd*/ AND ha_user_id = /*haUserId*/ AND year_of_application = /*yearOfApplication*/ AND month_of_application= /*monthOfApplication*/ "
	 )
	@Arguments({ "companyCd", "haUserId", "yearOfApplication", "monthOfApplication" ,"deemedOvertimeHours","deemedOvertimeMinutes","updUser","updDate"})
	public int updateHaUserDeemedOvertime(  Integer companyCd,String haUserId, Integer yearOfApplication, Integer monthOfApplication,
			Integer deemedOvertimeHours,Integer deemedOvertimeMinutes,String updUser,Timestamp updDate);
}
