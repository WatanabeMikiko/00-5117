/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;

/**
 * 店員休日時間DAO
 *
 * @author t.yasojima
 */
@S2Dao(bean=HaUserHolidayTimeDto.class)
public interface HaUserHolidayTimeDao {

	/**
	 *
	 * @return
	 */
	public HaUserHolidayTimeDto[] selectAll();

	/**
	 * 単一選択
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @return
	 */
	@Arguments({ "company_cd", "huh_office_cd", "huh_user_id", "huh_holiday_flg", "huh_day_week_flg", "huh_day", "huh_week_cd"})
	public HaUserHolidayTimeDto selectById(
			Integer companyCd, Integer huhOfficeCcd, String huhUserId, Boolean huhHolidayFlg
			, Boolean huhDayWeekFlg, Timestamp huhDay, String huhWeekCd);

	/**
	 *
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
				"huh.* " +
				",sp.shift_pattern_nm " +
				",scm.background_color_cd " +
				",scm.color_cd " +
				",scm.hover_color_cd " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"LEFT JOIN " +
				"shift_pattern sp " +
				"ON huh.shift_pattern_cd = sp.shift_pattern_cd " +
			"LEFT JOIN " +
				"shift_color_map scm " +
				"ON sp.color_map_cd = scm.shift_color_map_cd " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCcd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ ")
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId"})
	public HaUserHolidayTimeDto[] selectByUserId(Integer companyCd, Integer huhOfficeCcd, String huhUserId);

	/**
	 * ユーザのシフトデータを取得する
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @param huhDay 日付
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
				"huh.* " +
				",sp.shift_pattern_nm " +
				",scm.background_color_cd " +
				",scm.color_cd " +
				",scm.hover_color_cd " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"LEFT JOIN " +
				"shift_pattern sp " +
				"ON huh.shift_pattern_cd = sp.shift_pattern_cd " +
			"LEFT JOIN " +
				"shift_color_map scm " +
				"ON sp.color_map_cd = scm.shift_color_map_cd " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCcd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"/*IF huhDay != null*/ " +
				" AND huh.huh_day <= /*huhDay*/ /*END*/ " +
				" AND (huh.huh_end_day IS NULL OR huh.huh_end_day >= /*huhDay*/) " +
				"/*END*/ ")
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "huhDay"})
	public HaUserHolidayTimeDto[] selectByUserIdAndDate(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp huhDay);

	/**
	 *
	 * @param haUserHolidayTimeDto 店員休日DTO
	 * @return 件数
	 */
	@NoPersistentProperty("haUserHolidayNo")
	public int insert(HaUserHolidayTimeDto haUserHolidayTimeDto);

	/**
	 *
	 * @param haUserHolidayTimeDto 店員休日DTO
	 * @return 件数
	 */
	public int update(HaUserHolidayTimeDto haUserHolidayTimeDto);

	/**
	 *
	 * @param haUserHolidayTimeDto 店員休日DTO
	 * @return 件数
	 */
	public int delete(HaUserHolidayTimeDto haUserHolidayTimeDto);
	/**
	 * ユーザの休日データを取得する
	 * @param companyCd  会社コード
	 * @param huhOfficeCcd オフィスコード
	 * @param huhUserId 販促ユーザID
	 * @param huhDay 日付
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
				"huh.* " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCd*/ " +
				"AND to_char(huh.huh_day,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(cast(/*huhDay*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') " +
				"AND huh.huh_holiday_flg = TRUE " +
				"AND huh.huh_day_week_flg = TRUE" )
	@Arguments({ "companyCd", "huhOfficeCd", "huhUserId", "huhDay"})
	public HaUserHolidayTimeDto[] selectHaUserHoliday(Integer companyCd, Integer huhOfficeCd, String huhUserId, Timestamp huhDay);

	/**
	 * ユーザの出勤時間レコードを取得する
	 * @param companyCd  会社コード
	 * @param huhOfficeCcd オフィスコード
	 * @param huhUserId 販促ユーザID
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
			"huh.* " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"AND huh.huh_holiday_flg = FALSE" +
				"/*IF startDate != null || endDate != null*/ " +
				"AND " +
				"( " +
				" ( " +
				"  huh.huh_day_week_flg = TRUE " +
				"  /*IF startDate != null*/ AND huh.huh_day >= /*startDate*/ /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) OR ( " +
				"  huh.huh_day_week_flg = FALSE " +
				"  /*IF startDate != null*/ AND (huh.huh_end_day IS NULL OR huh.huh_end_day >= /*startDate*/) /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) " +
				")" +
				"/*END*/ ")
	@Arguments({ "companyCd", "huhOfficeCd", "huhUserId", "startDate", "endDate"})
	public HaUserHolidayTimeDto[] selectHaUserWorkdayList(Integer companyCd, Integer huhOfficeCd, String huhUserId, Date startDate, Date endDate);

	/**
	 * 店員休日時間を取得する.
	 *
	 * @param companyCd	会社コード
	 * @param huhOfficeCcd	店舗コード
	 * @param huhUserId	販促ユーザID
	 * @param targetDate	日付
	 * @return 店員休日時間DTO
	 */
	@Sql(	"SELECT huh.* " +
			"FROM ha_user_holiday_time huh " +
			"WHERE huh.company_cd = /*companyCd*/ " +
			"AND huh.huh_office_cd = /*huhOfficeCd*/ " +
			"AND huh.huh_user_id = /*huhUserId*/ " +
			"AND huh.huh_holiday_flg = FALSE " +
			"AND ((huh.huh_day_week_flg = TRUE AND huh.huh_day = /*targetDate*/ ) " +
			"  OR (huh.huh_day_week_flg = FALSE AND huh.huh_day <= /*targetDate*/ " +
			"      AND (huh.huh_end_day IS NULL OR huh.huh_end_day >= /*targetDate*/ ) " +
			"      AND huh_week_cd = (date_part('dow', /*targetDate*/ ::date) + 1) ::text " +
			"    AND (huh.huh_every_week_flg = TRUE " +
			"     OR (trunc((date_part('day', /*targetDate*/ ::date) + 6) / 7) = 1 AND huh.huh_first_week_flg = TRUE) " +
			"     OR (trunc((date_part('day', /*targetDate*/ ::date) + 6) / 7) = 2 AND huh.huh_second_week_flg = TRUE) " +
			"     OR (trunc((date_part('day', /*targetDate*/ ::date) + 6) / 7) = 3 AND huh.huh_third_week_flg = TRUE) " +
			"     OR (trunc((date_part('day', /*targetDate*/ ::date) + 6) / 7) = 4 AND huh.huh_fourth_week_flg = TRUE) " +
			"     OR (trunc((date_part('day', /*targetDate*/ ::date) + 6) / 7) = 5 AND huh.huh_fifth_week_flg = TRUE) " +
			"    ) " +
			"  ) " +
			") ")
	@Arguments({"companyCd", "huhOfficeCd", "huhUserId", "targetDate"})
	public HaUserHolidayTimeDto getHaUserHolidayTime(Integer companyCd, Integer huhOfficeCd, String huhUserId, Date targetDate);

	/**
	 * ユーザの祝日レコードを取得する
	 * @param companyCd  会社コード
	 * @param huhOfficeCcd オフィスコード
	 * @param huhUserId 販促ユーザID
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
			"huh.* " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"AND huh.huh_holiday_flg = TRUE " +
				"/*IF startDate != null || endDate != null*/ " +
				"AND " +
				"( " +
				" ( " +
				"  huh.huh_day_week_flg = TRUE " +
				"  /*IF startDate != null*/ AND huh.huh_day >= /*startDate*/ /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) OR ( " +
				"  huh.huh_day_week_flg = FALSE " +
				"  /*IF startDate != null*/ AND (huh.huh_end_day IS NULL OR huh.huh_end_day >= /*startDate*/) /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) " +
				")" +
				"/*END*/ ")
	@Arguments({ "companyCd", "huhOfficeCd", "huhUserId", "startDate", "endDate"})
	public HaUserHolidayTimeDto[] selectHaUserHolidayList(Integer companyCd, Integer huhOfficeCd, String huhUserId, Date startDate, Date endDate);

	/**
	 * ユーザの曜日指定出勤時間レコードを取得する
	 * @param companyCd  会社コード
	 * @param huhOfficeCcd オフィスコード
	 * @param huhUserId 販促ユーザID
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
			"huh.* " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"AND huh.huh_holiday_flg = FALSE " +
				"/*IF startDate != null || endDate != null*/ " +
				"AND " +
				"( " +
				" ( " +
				"  huh.huh_day_week_flg = TRUE " +
				"  /*IF startDate != null*/ AND huh.huh_day >= /*startDate*/ /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) OR ( " +
				"  huh.huh_day_week_flg = FALSE " +
				"  /*IF startDate != null*/ AND (huh.huh_end_day IS NULL OR huh.huh_end_day >= /*startDate*/) /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) " +
				")" +
				"/*END*/ ")
	@Arguments({ "companyCd", "huhOfficeCd", "huhUserId", "startDate", "endDate"})
	public HaUserHolidayTimeDto[] selectHaUserWorkWeekList(Integer companyCd, Integer huhOfficeCd, String huhUserId, Date startDate, Date endDate);

	/**
	 * シフトパターンに付随する未来日レコードを削除する
	 * @param companyCd
	 * @param officeCd
	 * @param shiftPatternCd
	 * @return
	 */
	@Sql(" DELETE FROM ha_user_holiday_time " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND shift_pattern_cd = /*shiftPatternCd*/ " +
			" AND huh_day >= now() " )
	@Arguments({ "companyCd", "shiftPatternCd"})
	public int deleteByShiftPatternCdFuture(Integer companyCd, Integer shiftPatternCd);

	/**
	 * シフトパターンに付随する未来日レコードを取得する
	 * @param companyCd
	 * @param shiftPatternCd
	 * @return
	 */
	@Sql(" SELECT * FROM ha_user_holiday_time " +
			" WHERE " +
			"  company_cd = /*companyCd*/ " +
			" AND shift_pattern_cd = /*shiftPatternCd*/ " +
			" AND huh_day >= now() " )
	@Arguments({ "companyCd", "shiftPatternCd"})
	public List<HaUserHolidayTimeDto> selectListByShiftPatternCdFuture(Integer companyCd, Integer shiftPatternCd);

	/**
	 * 期間指定して休日時間を取得する
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
				"huh.* " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCcd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"/*IF startDate != null || endDate != null*/ " +
				"AND " +
				"( " +
				" ( " +
				"  huh.huh_day_week_flg = TRUE " +
				"  /*IF startDate != null*/ AND huh.huh_day >= /*startDate*/ /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) OR ( " +
				"  huh.huh_day_week_flg = FALSE " +
				"  /*IF startDate != null*/ AND (huh.huh_end_day IS NULL OR huh.huh_end_day >= /*startDate*/) /*END*/ " +
				"  /*IF endDate != null*/ AND huh.huh_day <= /*endDate*/ /*END*/ " +
				" ) " +
				")" +
				"/*END*/ ")
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "startDate", "endDate"})
	public HaUserHolidayTimeDto[] selectByUserIdExtractTerm(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Date startDate, Date endDate);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞをキーにリスト取得
	 * @author kakuta
	 *
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @param huhUserId  販促ユーザID
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM ha_user_holiday_time " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND huh_office_cd  = /*huhOfficeCcd*/ " +
		"AND huh_user_id = /*huhUserId*/ " +
		"ORDER BY company_cd, huh_office_cd, huh_day DESC "
		)
	@Arguments({ "companyCd", "officeCd", "huhUserId" })
	public List<HaUserHolidayTimeDto> selectListByDate(Integer companyCd, Integer officeCd, String huhUserId);

	/**
	 *
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
				"huh.* " +
				",sp.shift_pattern_nm " +
				",scm.background_color_cd " +
				",scm.color_cd " +
				",scm.hover_color_cd " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"LEFT JOIN " +
				"shift_pattern sp " +
				"ON huh.shift_pattern_cd = sp.shift_pattern_cd " +
			"LEFT JOIN " +
				"shift_color_map scm " +
				"ON sp.color_map_cd = scm.shift_color_map_cd " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCcd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ " +
				"AND huh_week_cd = /*huhWeekCd*/ ")
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "huhWeekCd"})
	public HaUserHolidayTimeDto[] selectByWeekDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, String huhWeekCd);

	/**
	 * ユーザのシフトデータを取得する(更新用)
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @param huhDay 日付
	 * @return 定員休日時間DTOリスト
	 */
	@Sql(	"SELECT " +
				"huh.* " +
				",sp.shift_pattern_nm " +
				",scm.background_color_cd " +
				",scm.color_cd " +
				",scm.hover_color_cd " +
			"FROM " +
				"ha_user_holiday_time huh " +
			"LEFT JOIN " +
				"shift_pattern sp " +
				"ON huh.shift_pattern_cd = sp.shift_pattern_cd " +
			"LEFT JOIN " +
				"shift_color_map scm " +
				"ON sp.color_map_cd = scm.shift_color_map_cd " +
			"WHERE " +
				"huh.company_cd = /*companyCd*/ " +
				"AND huh.huh_office_cd = /*huhOfficeCcd*/ " +
				"AND huh.huh_user_id = /*huhUserId*/ "
				)
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "huhDay"})
	public HaUserHolidayTimeDto[] selectByUserIdAndDateUpdate(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp huhDay);

	/**
	 * 対象スタッフ、対象日付の日付指定レコードを削除
	 *
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @param huhDay 対象日付
	 */
	@Sql(
			"delete from ha_user_holiday_time " +
			"where " +
			"company_cd = /*companyCd*/ " +
			"and huh_office_cd = /*huhOfficeCcd*/ " +
			"and huh_user_id = /*huhUserId*/ " +
			"and to_char(huh_day, 'yyyymmdd') = /*huhDay*/ " +
			"and huh_day_week_flg = true "
				)
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "huhDay"})
	public int deleteAssignDateByHuhUserIdHuhDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, String huhDay);

	/**
	 * 対象日付が期間内に含まれる特定曜日設定のレコードを取得
	 *
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @param huhDay 対象日付
	 * @param huhWeekCd 対象日付の曜日コード
	 */
	@Sql(
            "select * from ha_user_holiday_time " +
            "where " +
            "company_cd = /*companyCd*/ " +
            "and huh_office_cd = /*huhOfficeCcd*/ " +
            "and huh_user_id = /*huhUserId*/ " +
            "and huh_day_week_flg = false " +
            "and huh_week_cd = /*huhWeekCd*/ " +
            "and to_char(huh_day, 'yyyymmdd') <= /*huhDay*/ " +
            "and (huh_end_day is null or to_char(huh_end_day, 'yyyymmdd') >= /*huhDay*/) "
				)
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "huhDay", "huhWeekCd"})
	public List<HaUserHolidayTimeDto> selectSpecificWeekByHuhUserIdHuhDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, String huhDay, String huhWeekCd);

	/**
	 * 対象スタッフ、対象日付の日付指定レコードを削除
	 *
	 * @param companyCd 会社コード
	 * @param huhOfficeCcd  オフィスコード
	 * @param huhUserId  販促ユーザID
	 * @param huhDay 対象日付
	 */
	@Sql(
			"delete from ha_user_holiday_time " +
			"where " +
			"company_cd = /*companyCd*/ " +
			"and huh_office_cd = /*huhOfficeCcd*/ " +
			"and huh_user_id = /*huhUserId*/ " +
			"and to_char(huh_day, 'yyyymmdd') = /*huhDay*/ " +
			"and week_day_flg = true "
				)
	@Arguments({ "companyCd", "huhOfficeCcd", "huhUserId", "huhDay"})
	public int deleteAssignDateByHuhUserIdWeekDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, String huhDay);

	/**
	 * ユーザIDに該当する登録があるか？
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Sql(	"SELECT " +
				"EXISTS( " +
					"SELECT " +
						"* " +
					"FROM " +
						"ha_user_holiday_time " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND huh_user_id = /*userId*/ " +
				") ")
	@Arguments({"companyCd", "userId"})
	public boolean isExistsByUserId(Integer companyCd, String userId);

	/**
	 * ユーザIDに該当するデータを全て削除
	 * @param companyCd
	 * @param userId
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"ha_user_holiday_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND huh_user_id = /*userId*/ ")
	@Arguments({"companyCd", "userId"})
	public int deleteByUserId(Integer companyCd, String userId);

	/**
	 * シフトの有無を確認
	 * @param companyCd  会社コード
	 * @param huhOfficeCcd オフィスコード
	 * @param userId 販促ユーザID
	 * @param huhDay 対象日付
	 * @param huhWeekCd 対象日付の曜日コード
	 * @param targetWeekOf 週次
	 * @return
	 */
	@Sql("SELECT " +
			"huh.* " +
			",sp.shift_pattern_nm " +
			",scm.background_color_cd " +
			",scm.color_cd " +
			",scm.hover_color_cd " +
		"FROM " +
			"ha_user_holiday_time huh " +
		"LEFT JOIN " +
		"shift_pattern sp " +
			"ON huh.shift_pattern_cd = sp.shift_pattern_cd " +
			"LEFT JOIN " +
			"shift_color_map scm " +
			"ON sp.color_map_cd = scm.shift_color_map_cd " +
		"WHERE " +
			"huh.company_cd = /*companyCd*/ " +
			"AND huh.huh_office_cd = /*huhOfficeCd*/ " +
			"AND huh.huh_user_id = /*userId*/ " +
			"AND huh.huh_holiday_flg = false " +
			"AND to_char(huh.huh_day, 'yyyymmdd') <= /*huhDay*/ " +
            "AND (huh.huh_end_day is null or to_char(huh_end_day, 'yyyymmdd') >= /*huhDay*/) " +
			"AND " +
			"( " +
			" ( " +
			"  huh.huh_day_week_flg = TRUE " +
			"  /*IF huhDay != null*/ AND to_char(huh.huh_day, 'yyyymmdd') = /*huhDay*/ /*END*/ " +
			" ) OR ( " +
			"  huh.huh_day_week_flg = FALSE " +
			"	/*IF huhWeekCd != null*/ AND huh.huh_week_cd = /*huhWeekCd*/  /*END*/ " +
			"	/*IF targetWeekOf == 1*/ And (huh.huh_every_week_flg = true OR huh.huh_first_week_flg = true)  /*END*/ " +
			"	/*IF targetWeekOf == 2*/ And (huh.huh_every_week_flg = true OR huh.huh_second_week_flg = true) /*END*/ " +
			"	/*IF targetWeekOf == 3*/ And (huh.huh_every_week_flg = true OR huh.huh_third_week_flg = true)   /*END*/ " +
			"	/*IF targetWeekOf == 4*/ And (huh.huh_every_week_flg = true OR huh.huh_fourth_week_flg = true)   /*END*/ " +
			"	/*IF targetWeekOf == 5*/ And (huh.huh_every_week_flg = true OR huh.huh_fifth_week_flg = true)  /*END*/ " +
				" ) " +
			") "
		 	)
	@Arguments({ "companyCd", "huhOfficeCd",  "userId", "huhDay", "huhWeekCd", "targetWeekOf"})
	public List<HaUserHolidayTimeDto> selectShiftList(Integer companyCd, Integer huhOfficeCd, String userId, String huhDay, String huhWeekCd, Integer targetWeekOf);
}
