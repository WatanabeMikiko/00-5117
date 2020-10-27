/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.ChangeDateTimeOpenDateDto;

/**
 * 営業時間[日付指定]DAO
 * @author kakuta
 */
@S2Dao(bean=ChangeDateTimeOpenDateDto.class)
public interface ChangeDateTimeOpenDateDao {

	/**
	 * 全件リスト取得
	 * 
	 * @author kakuta
	 * 
	 * @return
	 */
	public List<ChangeDateTimeOpenDateDto> selectAll();

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日をキーにDTO取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @param openDate	営業日
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM change_date_time_open_date " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND open_date = /*openDate*/ "
		)
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public ChangeDateTimeOpenDateDto selectById(Integer companyCd, Integer officeCd, Date openDate);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日(期間指定)による一番早い予約可能開始時間取得
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param officeCd		店舗ｺｰﾄﾞ
	 * @param openDateStart	営業日[開始]
	 * @param openDateEnd	営業日[終了]
	 * @return
	 */
	@Sql(
			"SELECT MIN( COALESCE(cdtod_reservation_possible_start_time, cdtod_start_time) ) " +
			"FROM change_date_time_open_date " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND open_date BETWEEN /*openDateStart*/ AND /*openDateEnd*/ "
			)
	@Arguments({ "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public Time selFastRsvTimeByCompanyCdOfficeCdOpenDatePeriod( Integer companyCd, Integer officeCd, Date openDateStart, Date openDateEnd );

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日(期間指定)による一番遅い予約可能終了時間取得
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param officeCd		店舗ｺｰﾄﾞ
	 * @param openDateStart	営業日[開始]
	 * @param openDateEnd	営業日[終了]
	 * @return
	 */
	@Sql(
			"SELECT MAX( COALESCE(cdtod_reservation_possible_end_time, cdtod_end_time) ) " +
			"FROM change_date_time_open_date " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND open_date BETWEEN /*openDateStart*/ AND /*openDateEnd*/ "
			)
	@Arguments({ "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public Time selEndRsvTimeByCompanyCdOfficeCdOpenDatePeriod( Integer companyCd, Integer officeCd, Date openDateStart, Date openDateEnd );

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日(期間指定)による
	 * 予約可能終了時間が開始時間より前である一番遅い予約可能終了時間取得
	 *  (予約可能終了時間が翌日である時間の最大値を取得)
	 * @param companyCd		会社ｺｰﾄﾞ
	 * @param officeCd		店舗ｺｰﾄﾞ
	 * @param openDateStart	営業日[開始]
	 * @param openDateEnd	営業日[終了]
	 * @return
	 */
	@Sql(
		"SELECT MAX( COALESCE(cdtod_reservation_possible_end_time, cdtod_end_time) ) " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd = /*officeCd*/ " +
		"AND COALESCE(cdtod_reservation_possible_end_time, cdtod_end_time) <= COALESCE(cdtod_reservation_possible_start_time, cdtod_start_time) " +
		"AND open_date BETWEEN /*openDateStart*/ AND /*openDateEnd*/ "
	)
	@Arguments({ "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public Time selEndRsvTimeNextDayByCompanyCdOfficeCdOpenDatePeriod(Integer companyCd, Integer officeCd, Date openDateStart, Date openDateEnd);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日をキーに件数取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @param openDate	営業日
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM change_date_time_open_date " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd  = /*officeCd*/ " +
			"AND open_date  = /*openDate*/ "
		)
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public int selectCntById(Integer companyCd, Integer officeCd, Date openDate);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日をキーに件数取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param openDate	営業日
	 * @return
	 */
	@Sql(
			"SELECT COUNT(1) " +
			"FROM change_date_time_open_date " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND open_date = /*openDate*/ "
		)
	@Arguments({ "companyCd", "openDate" })
	public int selectCntByOpenDate(Integer companyCd, Date openDate);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞをキーにリスト取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM change_date_time_open_date " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd  = /*officeCd*/ " +
			"ORDER BY company_cd, office_cd, open_date "
		)
	@Arguments({ "companyCd", "officeCd" })
	public List<ChangeDateTimeOpenDateDto> selectList(Integer companyCd, Integer officeCd);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日(年)をキーにリスト取得
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @param year		営業日(年)
	 * @return
	 */
	@Sql(
		"SELECT * " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd  = /*officeCd*/ " +
		"AND EXTRACT(YEAR FROM open_date) = /*year*/ " +
		"ORDER BY company_cd, office_cd, open_date DESC "
		)
	@Arguments({ "companyCd", "officeCd", "year" })
	public List<ChangeDateTimeOpenDateDto> selectListByYear(Integer companyCd, Integer officeCd, Integer year);

	/**
	 * 会社ｺｰﾄﾞ,店舗ｺｰﾄﾞ,営業日(年)をキーにリスト取得
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param year		営業日(年)
	 * @return
	 */
	@Sql(
		"SELECT company_cd, open_date, cdtod_start_time, cdtod_end_time, " +
			"cdtod_reservation_possible_start_time, cdtod_reservation_possible_end_time, " +
			"cdtod_switching_time, operating_rate, am_pm_switching_time " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND EXTRACT(YEAR FROM open_date) = /*year*/ " +
		"GROUP BY company_cd, open_date, cdtod_start_time, cdtod_end_time, " + 
			"cdtod_reservation_possible_start_time, cdtod_reservation_possible_end_time, " +
			"cdtod_switching_time, operating_rate, am_pm_switching_time " +
		"HAVING COUNT(1) >= (SELECT COUNT (1) FROM office WHERE company_cd = /*companyCd*/) " +
		"ORDER BY company_cd, open_date DESC "
		)
	@Arguments({ "companyCd", "year" })
	public List<ChangeDateTimeOpenDateDto> selectListByYear2(Integer companyCd, Integer year);

	/**
	 * 最古営業時間[日付指定]取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @return 営業時間[日付指定]DTO
	 */
	@Sql(
		"SELECT * " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd  = /*officeCd*/ " +
		"ORDER BY company_cd, office_cd, open_date " +
		"OFFSET 0 LIMIT 1 "
	)
	@Arguments({ "companyCd", "officeCd" })
	public ChangeDateTimeOpenDateDto selectFirst(Integer companyCd, Integer officeCd);

	/**
	 * 最新営業時間[日付指定]取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param officeCd	店舗ｺｰﾄﾞ
	 * @return 営業時間[日付指定]DTO
	 */
	@Sql(
		"SELECT * " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND office_cd  = /*officeCd*/ " +
		"ORDER BY company_cd, office_cd, open_date DESC " +
		"OFFSET 0 LIMIT 1 "
	)
	@Arguments({ "companyCd", "officeCd" })
	public ChangeDateTimeOpenDateDto selectLast(Integer companyCd, Integer officeCd);

	/**
	 * 最古営業時間[日付指定]取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @return 営業時間[日付指定]DTO
	 */
	@Sql(
		"SELECT company_cd, open_date, cdtod_start_time, cdtod_end_time, " +
			"cdtod_reservation_possible_start_time, cdtod_reservation_possible_end_time, " +
			"cdtod_switching_time " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"GROUP BY company_cd, open_date, cdtod_start_time, cdtod_end_time, " + 
			"cdtod_reservation_possible_start_time, cdtod_reservation_possible_end_time, " +
			"cdtod_switching_time " +
		"HAVING COUNT(1) >= (SELECT COUNT (1) FROM office WHERE company_cd = /*companyCd*/) " +
		"ORDER BY company_cd, open_date " +
		"OFFSET 0 LIMIT 1  "
	)
	@Arguments({ "companyCd" })
	public ChangeDateTimeOpenDateDto selectFirst2(Integer companyCd);

	/**
	 * 最新営業時間[日付指定]取得
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @return 営業時間[日付指定]DTO
	 */
	@Sql(
		"SELECT company_cd, open_date, cdtod_start_time, cdtod_end_time, " +
			"cdtod_reservation_possible_start_time, cdtod_reservation_possible_end_time, " +
			"cdtod_switching_time " +
		"FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"GROUP BY company_cd, open_date, cdtod_start_time, cdtod_end_time, " + 
			"cdtod_reservation_possible_start_time, cdtod_reservation_possible_end_time, " +
			"cdtod_switching_time " +
		"HAVING COUNT(1) >= (SELECT COUNT (1) FROM office WHERE company_cd = /*companyCd*/) " +
		"ORDER BY company_cd, open_date DESC " +
		"OFFSET 0 LIMIT 1  "
	)
	@Arguments({ "companyCd" })
	public ChangeDateTimeOpenDateDto selectLast2(Integer companyCd);

	/**
	 * 1件挿入
	 * 
	 * @author kakuta
	 * 
	 * @param changeDateTimeOpenDateDto	営業時間[日付指定]DTO
	 * @return
	 */
	public int insert(ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto);

	/**
	 * リスト挿入
	 * 
	 * @author kakuta
	 * 
	 * @param changeDateTimeOpenDateList	営業時間[日付指定]リスト
	 * @return
	 */
	public int insertList(List<ChangeDateTimeOpenDateDto> changeDateTimeOpenDateList);

	/**
	 * 1件更新
	 * 
	 * @author kakuta
	 * 
	 * @param changeDateTimeOpenDateDto	営業時間[日付指定]DTO
	 * @return
	 */
	public int update(ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto);

	/**
	 * リスト更新
	 * 
	 * @author kakuta
	 * 
	 * @param changeDateTimeOpenDateList	営業時間[日付指定]リスト
	 * @return
	 */
	public int updateList(List<ChangeDateTimeOpenDateDto> changeDateTimeOpenDateList);

	/**
	 * 1件削除
	 * 
	 * @author kakuta
	 * 
	 * @param changeDateTimeOpenDateDto	営業時間[日付指定]DTO
	 * @return
	 */
	public int delete(ChangeDateTimeOpenDateDto changeDateTimeOpenDateDto);

	/**
	 * 会社ｺｰﾄﾞと営業日をｷｰに削除
	 * 
	 * @author kakuta
	 * 
	 * @param companyCd	会社コード
	 * @param openDate	営業日
	 * @return
	 */
	@Sql(
		"DELETE FROM change_date_time_open_date " +
		"WHERE company_cd = /*companyCd*/ " +
		"AND open_date = /*openDate*/ "
	)
	@Arguments({ "companyCd", "openDate" })
	public int deleteByOpenDate(Integer companyCd, Date openDate);

	/**
	 * リスト削除
	 * 
	 * @author kakuta
	 * 
	 * @param changeDateTimeOpenDateList	営業時間[日付指定]リスト
	 * @return
	 */
	public int deletetList(List<ChangeDateTimeOpenDateDto> changeDateTimeOpenDateList);
}
