/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ShiftInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author shimajiri
 *
 */
@S2Dao(bean=ShiftInfoDto.class)
public interface ShiftInfoDao {

	/**
	 * 全件取得
	 * @return
	 */
	public ShiftInfoDto[] selectAll();

	/**
	 * 主キー検索
	 * @param companyCd
	 * @param haUserId
	 * @param siShiftData
	 * @return
	 */
	@Arguments( { "company_cd", "ha_user_id", "si_shift_data" })
	public ShiftInfoDto selectById(Integer companyCd, String haUserId,
			Integer siShiftData);

	/**
	 * 登録処理
	 * @param dto
	 * @return
	 */
	public int insert(ShiftInfoDto dto);

	/**
	 * 更新処理
	 * @param dto
	 * @return
	 */
	public int update(ShiftInfoDto dto);

	/**
	 * 削除処理
	 * @param dto
	 * @return
	 */
	public int delete(ShiftInfoDto dto);
	/**
	 * 販促ユーザのシフト検索
	 * @param companyCd
	 * @param haUserId
	 * @param siShiftData
	 * @return
	 */
	@Sql(
			"SELECT *,CAST(day as Date ) as shiftDate " +
			"FROM (	" +
			"	SELECT " +
			"		chan.company_cd as company_cd, " +
			"		shift.ha_user_id as ha_user_id,	" +
			"		si_holiday_kbn," +
			"		item_name as shiftKbn," +
			"		si_note," +
			"		si_shift_data" +
			"	FROM shift_info as shift " +
			"	LEFT OUTER JOIN c_hanyou_mast as chan " +
			"	ON item_cd = si_holiday_kbn	" +
			"	AND shift.company_cd = chan.company_cd	" +
			"	WHERE shift.company_cd = /*companyCd*/ " +
			"	AND shift.ha_user_id = /*haUserId*/ " +
			") AS shi " +
			"RIGHT OUTER JOIN (" +
			"	SELECT to_char(to_date( /*staDate*/ ,'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') AS day " +
			"	FROM days " +
			"	WHERE to_char(to_date( /*staDate*/ ,'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endDate*/ " +
			"	ORDER BY day) AS date " +
			"ON CAST(REPLACE(date.day,'/','')AS int) = shi.si_shift_data "
	)
	@Arguments( { "companyCd", "haUserId" ,"staDate","endDate"})
	public List<ShiftInfoDto> selectByHaUserId(Integer companyCd, String haUserId,String staDate,String endDate);


	/**
	 * 会社コードで販促ユーザを取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	ha_user_name, " +
			"	ha_user_id " +
			"FROM hansoku_user " +
			"WHERE company_cd = /*companyCd*/ " +
			"ORDER BY ha_user_id "
	)
	@Arguments("companyCd")
	public List<HansokuUserDto> selectHaUserList(Integer companyCd);
	/**
	 * 販促ユーザのシフト検索
	 * @param companyCd
	 * @param haUserId
	 * @param siShiftData
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM (	" +
			"		SELECT " +
			"			chan.company_cd as company_cd, " +
			"			shift.ha_user_id as ha_user_id, " +
			"			si_holiday_kbn, " +
			"			item_name as shiftName, " +
			"			si_note " +
			"		FROM c_hanyou_mast as chan " +
			"		LEFT OUTER JOIN shift_info as shift	" +
			"		ON item_cd = si_holiday_kbn	" +
			"		WHERE shift.company_cd = /*companyCd*/ " +
			"	 	AND si_shift_data = CAST(REPLACE( /*staDate*/ ,'/','') AS INT ) " +
			"		AND hanyou_cd = '" + HmConst.CHCD_HOLIDAY_KBN + "'  " +
			") AS shi " +
			"RIGHT OUTER JOIN (	" +
			"	SELECT ha_user_name,ha_user_id,company_cd " +
			"	FROM hansoku_user " +
			"	WHERE company_cd = /*companyCd*/ ) AS ha " +
			"ON shi.company_cd = ha.company_cd " +
			"AND shi.ha_user_id = ha.ha_user_id " +
			"WHERE ha.ha_user_id IN /*haUserId*/(aaa) " +
			"ORDER BY ha.ha_user_id " 	)
	@Arguments( { "companyCd", "haUserId" ,"staDate"})
	public List<ShiftInfoDto> selectByDateAndHaUser(Integer companyCd, String[] haUserId,String staDate);

}
