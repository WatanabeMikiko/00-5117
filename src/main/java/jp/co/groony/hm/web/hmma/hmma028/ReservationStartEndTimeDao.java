/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 予約開始・終了時間Dao
 * @author shirokawa
 *
 */
@S2Dao(bean=ReservationStartEndTimeDto.class)
public interface ReservationStartEndTimeDao {
	
	/**
	 * 予約開始時間、予約終了時間取得
	 * @param 会社コード、オフィスコード、日付
	 * @return
	 */
	@Sql(
			"SELECT " +
				"COALESCE(MIN(start_time),to_timestamp(to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM-DD') || ' ' || '00:00:00','YYYY-MM-DD HH24:MI:SS')) AS start_time, " +
				"COALESCE(MAX(end_time),to_timestamp(to_char(to_date(/*date*/,'YYYY-MM-DD'),'YYYY-MM-DD') || ' ' || '23:59:59','YYYY-MM-DD HH24:MI:SS')) AS end_time " +
			"FROM ( " +
				"SELECT " +
					"to_timestamp(to_char(to_date(/*date*/, 'YYYY-MM-DD') ,'YYYY-MM-DD') || ' ' || to_char(COALESCE(start_time,'00:00:00'),'HH24:MI:SS'),'YYYY-MM-DD HH24:MI:SS') AS start_time, " +
					"CASE WHEN start_time IS NOT NULL AND end_time IS NOT NULL AND start_time < end_time THEN " +
						"to_timestamp(to_char(to_date(/*date*/, 'YYYY-MM-DD') ,'YYYY-MM-DD') || ' ' || to_char(end_time,'HH24:MI:SS'),'YYYY-MM-DD HH24:MI:SS') " +
					"ELSE " +
						"to_timestamp(to_char(to_date(/*date*/, 'YYYY-MM-DD') ,'YYYY-MM-DD') || ' ' || to_char(COALESCE(end_time,'00:00:00'),'HH24:MI:SS'),'YYYY-MM-DD HH24:MI:SS') + '1 days' " +
					"END AS end_time " +
				"FROM ( " +
					"SELECT " +
						"MIN(cdt_start_time) AS start_time, " +
						"MAX(cdt_end_time) AS end_time " +
					"FROM " +
						"change_date_time " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
						"AND to_number(cdt_week_cd,'0') = EXTRACT(DOW FROM to_date(/*date*/, 'YYYY-MM-DD')) + 1 " +
				") cdt " +
				"UNION ALL " +
				"SELECT " +
					"MIN(reservation_start_time) AS start_time, " +
					"MAX(reservation_end_time) AS end_time " +
				"FROM " +
					"reservation " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND reservation_date = /*date*/ " +
					"AND NOT delete_flag " +
				"UNION ALL " +
				"SELECT " +
					"MIN(reservation_start_time) AS start_time, " +
					"MAX(reservation_end_time) AS end_time " +
				"FROM " +
					"tentative_reservation " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND reservation_date = /*date*/ " +
					"AND NOT delete_flag " +
			") start_end_time"
			)
	@Arguments( { "companyCd", "officeCd", "date" })
	public ReservationStartEndTimeDto selectStartEndTime( Integer companyCd,Integer officeCd, Timestamp date);

	/**
	 * 予約開始時間、予約終了時間取得
	 * @param 会社コード、オフィスコード、日付
	 * @return
	 */
	@Sql(
		"SELECT " +
			"start_time " +
			",end_time " +
		"FROM ( " +
			"SELECT " +
				"MIN(start_time) AS start_time " +
				",MAX(end_time) AS end_time " +
			"FROM ( " +
				"SELECT " +
					"CAST(to_char(to_date(/*date*/, 'YYYY-MM-DD') ,'YYYY-MM-DD') || ' ' || to_char(cdtod_start_time,'HH24:MI:SS') AS timestamp) AS start_time " +
					",CASE WHEN cdtod_start_time IS NOT NULL " +
							"AND cdtod_end_time IS NOT NULL " +
							"AND cdtod_start_time < cdtod_end_time THEN " +
						"CAST(to_char(to_date(/*date*/, 'YYYY-MM-DD') ,'YYYY-MM-DD') || ' ' || to_char(cdtod_end_time,'HH24:MI:SS') AS timestamp) " +
					"ELSE " +
						"CAST(to_char(to_date(/*date*/, 'YYYY-MM-DD') ,'YYYY-MM-DD') || ' ' || to_char(cdtod_end_time,'HH24:MI:SS') AS timestamp) + '1 days' " +
					"END AS end_time " +
				"FROM change_date_time_open_date " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*date*/ " +

				"UNION ALL " +
				"SELECT " +
					"reservation_start_time AS start_time " +
					",reservation_end_time AS end_time " +
				"FROM reservation " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND reservation_date = /*date*/ " +
				"AND NOT delete_flag " +

				"UNION ALL " +
				"SELECT " +
					"reservation_start_time AS start_time " +
					",reservation_end_time AS end_time " +
				"FROM tentative_reservation " +
				"WHERE company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND reservation_date = /*date*/ " +
				"AND NOT delete_flag " +
			") a " +
		") start_end_time " +
		"WHERE start_time IS NOT NULL " +
		"AND end_time IS NOT NULL "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public ReservationStartEndTimeDto selectStartEndTimeOpenDate( Integer companyCd,Integer officeCd, Timestamp date);
}
