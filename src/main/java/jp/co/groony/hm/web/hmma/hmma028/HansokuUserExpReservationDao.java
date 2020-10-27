/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販売促進ユーザ拡張Dao(予約管理用)
 * @author shirokawa
 *
 */
@S2Dao(bean=HansokuUserExpReservationDto.class)
public interface HansokuUserExpReservationDao {

	/**
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */

	@Sql(
		"select * from hansoku_user where company_cd = /*companyCd*/ and ha_user_id = /*haUserId*/"
			)
	@Arguments( { "companyCd", "haUserId" })
	public HansokuUserExpReservationDto selectById(Integer companyCd, String haUserId);

	/**
	 * POS端末使用可能担当者取得
	 * @param companyCd
	 * @param officeCd
	 * @param holidayFlg true：「当日が休日のスタッフは含めない」条件を有効
	 * @return
	 */
	@Sql(
			"SELECT " +
				"hu.*, " +
				"false AS kako_tantou_flg, " +
				"ur.user_role_name as user_role_name, " +
				"tgm.office_cd " +
			"FROM " +
				"user_service_part usp " +

			"/*IF holidayFlg*/ " +
    			"INNER JOIN " +
    				"( SELECT hu.* " +
                        "FROM hansoku_user hu " +
                   "LEFT JOIN ( " +
                           "SELECT huh.* FROM ha_user_holiday huh " +
                            "WHERE huh.company_cd = /*companyCd*/ " +
                              "AND huh.holiday = /*reservationDate*/ ) huh " +
                          "ON hu.company_cd = huh.company_cd " +
                         "AND hu.ha_user_id = huh.ha_user_id " +
                       "WHERE huh.holiday IS NULL " +
                       "AND (hu.reservation_capacity IS NOT NULL AND hu.reservation_capacity > 0)) hu " +
    			"ON " +
    				"hu.company_cd = usp.company_cd " +
    				"AND hu.ha_user_id = usp.ha_user_id " +
			"/*END*/ " +

			"/*IF !holidayFlg*/ " +
                "INNER JOIN " +
                        "hansoku_user hu " +
                "ON " +
                    "hu.company_cd = usp.company_cd " +
                    "AND hu.ha_user_id = usp.ha_user_id " +
                    "AND hu.reservation_capacity > 0 " +
			"/*END*/ " +


			"INNER JOIN " +
				"tenpo_group_mapping tgm " +
			"ON " +
				"tgm.company_cd = hu.company_cd " +
				"AND tgm.tenpo_group_no = hu.tenpo_group_no " +
				"AND tgm.office_cd = /*officeCd*/ " +
			"LEFT JOIN ha_user_dsp_order dsp ON dsp.company_cd = hu.company_cd AND dsp.office_cd = tgm.office_cd AND dsp.ha_user_id = hu.ha_user_id " +

			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +
			"WHERE " +
				"usp.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
				"AND usp.func_cd = '" + HmConst.FUNC_CD_TERMINAL_USE + "' " +
				"AND usp.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"dsp.dsp_order ASC, hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate", "holidayFlg" })
	public List<HansokuUserExpReservationDto> selectPosTermTantou( Integer companyCd, Integer officeCd, Timestamp reservationDate, boolean holidayFlg);

	/**
	 * ヘルプ担当者取得
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"distinct hu.*, " +
				"false AS kako_tantou_flg, " +
				"ur.user_role_name as user_role_name " +
			"FROM " +
				"user_service_part usp " +
			"INNER JOIN " +
				"( SELECT hu.* " +
                    "FROM hansoku_user hu " +
                    "WHERE (hu.reservation_capacity IS NOT NULL AND hu.reservation_capacity > 0)) hu " +
			"ON " +
				"hu.company_cd = usp.company_cd " +
				"AND hu.ha_user_id = usp.ha_user_id " +
			"INNER JOIN " +
				"ha_user_help huhl " +
			"ON " +
				"hu.company_cd = huhl.company_cd " +
				"AND hu.ha_user_id = huhl.ha_user_id " +
			"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +
			"WHERE " +
				"usp.service_cd = '" + HmConst.SERVICE_CD_POS + "' " +
				"AND usp.func_cd = '" + HmConst.FUNC_CD_TERMINAL_USE + "' " +
				"AND usp.company_cd = /*companyCd*/ " +
				"AND huhl.help_office_cd = /*officeCd*/ " +

				"/*IF reservationDateTo == null*/ " +
    				"AND huhl.help_date = cast(/*reservationDate*/ AS timestamp) " +
				"/*END*/ " +
				"/*IF reservationDateTo != null*/ " +
    				"AND huhl.help_date between cast(/*reservationDate*/ AS timestamp) and cast(/*reservationDateTo*/ AS timestamp)" +
				"/*END*/ " +

				"AND hu.reservation_capacity > 0 " +
			"ORDER BY " +
				"hu.ha_user_id ASC "
			)
	@Arguments( { "companyCd", "officeCd", "reservationDate", "reservationDateTo" })
	public List<HansokuUserExpReservationDto> selectHelpTantou( Integer companyCd, Integer officeCd, Timestamp reservationDate, Timestamp reservationDateTo);

	/**
	 * 予約を担当してるスタッフ
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param reservationDateFrom
	 * @param reservationDateTo
	 * @param userIdList 対象外のスタッフ
	 * @return
	 */
	@Sql(
        "SELECT " +
            "re.user_id as ha_user_id," +
            "hu.ha_user_name," +
            "hu.ha_user_sex, " +
            "hu.reservation_capacity, " +
            "hu.ha_user_name_short, " +
            "hu.reservation_capacity_web, " +
            "tgm1.office_cd, " +
            "hudo.dsp_order, " +
			"true AS kako_tantou_flg, " +
			"ur.user_role_name as user_role_name, " +
			"0 as tentativeCnt " +
        "FROM ( " +
            "SELECT DISTINCT " +
                "re1.tantou_id AS user_id " +
            "FROM " +
                "reservation re1 " +
            "WHERE " +
                "re1.company_cd = /*companyCd*/ " +
                "AND re1.office_cd = /*officeCd*/ " +
                "AND to_char(re1.reservation_date, 'yyyymmdd') between /*reservationDateFrom*/ and /*reservationDateTo*/ " +
                "AND NOT re1.delete_flag " +
                "AND re1.tantou_id IS NOT NULL " +
				"/*IF userIdList != null && userIdList.size() > 0*/ " +
                	"AND re1.tantou_id NOT IN /*userIdList*/('1') " +
				"/*END*/ " +
        ") re " +
        "LEFT JOIN " +
            "hansoku_user hu " +
        "ON " +
            "hu.company_cd = /*companyCd*/ " +
            "AND re.user_id = hu.ha_user_id " +

        "LEFT OUTER JOIN " +
            "tenpo_group_mapping tgm1 " +
        "ON (hu.tenpo_group_no = tgm1.tenpo_group_no AND tgm1.office_cd = /*officeCd*/) " +

		"LEFT OUTER JOIN user_role ur ON (ur.company_cd = hu.company_cd AND ur.user_role_cd = hu.user_role_cd) " +

        "Left JOIN " +
            "ha_user_dsp_order hudo " +
        "ON " +
            "hu.company_cd = hudo.company_cd " +
        "AND " +
            "hu.ha_user_id = hudo.ha_user_id " +
        "AND " +
            "hudo.company_cd = /*companyCd*/ " +
        "AND " +
            "hudo.office_cd = /*officeCd*/ " +
        "order by case when dsp_order is null then 0 else 1 end desc, dsp_order ASC, user_id ASC "
	)
	@Arguments( { "companyCd", "officeCd", "reservationDateFrom", "reservationDateTo", "userIdList" })
	public List<HansokuUserExpReservationDto> selectReservationStaff( Integer companyCd, Integer officeCd, String reservationDateFrom, String reservationDateTo, List<String> userIdList);

}
