/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ChangeDateTimeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 営業時間TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=ChangeDateTimeDto.class)
public interface ChangeDateTimeDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<ChangeDateTimeDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param cdtWeekCd
	 * @return
	 */
	@Arguments( { "company_cd", "cdt_week_cd" })
	public ChangeDateTimeDto selectById(Integer companyCd, String cdtWeekCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(ChangeDateTimeDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(ChangeDateTimeDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(ChangeDateTimeDto dto);

	/**
	 * 会社コード・店舗コード・曜日コードによる検索
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @param cdtWeekCd 曜日コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"cdt.* " +
			"FROM " +
				"change_date_time cdt " +
			"WHERE " +
				"cdt.company_cd = /*companyCd*/ " +
			"AND " +
				"cdt.office_cd = /*officeCd*/ " +
			"AND " +
				"cdt.cdt_week_cd = /*cdtWeekCd*/ "
			)
	@Arguments( { "companyCd", "officeCd", "cdtWeekCd" })
	public ChangeDateTimeDto selectByCompanyCdOfficeCdCdtWeekCd( Integer companyCd, Integer officeCd, String cdtWeekCd );

	/**
	 * 会社コード・店舗コードによる検索
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"cdt.* " +
			"FROM " +
				"change_date_time cdt " +
			"WHERE " +
				"cdt.company_cd = /*companyCd*/ " +
			"AND " +
				"cdt.office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd", "officeCd" })
	public List<ChangeDateTimeDto> selectByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * 会社コードによる検索
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"change_date_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"office_cd = /*officeCd*/ " +
			"AND " +
				"teikyu_flg = false "
			)
	@Arguments( { "companyCd", "officeCd" })
	public int selectByCompanyCd( Integer companyCd, Integer officeCd );

//	/**
//	 * 会社コードによるFastOpenTime取得
//	 * @param companyCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"MIN( cdt_start_time ) " +
//			"FROM " +
//				"change_date_time " +
//			"WHERE " +
//				"company_cd = /*companyCd*/"
//			)
//	@Arguments( { "companyCd" })
//	public Time selFastOpenTimeByCompanyCd( Integer companyCd );

	/**
	 * 会社コード、店舗コードによるFastOpenTime取得
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MIN( cdt_start_time ) " +
			"FROM " +
				"change_date_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND " +
				"office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd" , "officeCd" })
	public Time selFastOpenTimeByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * 会社コード、店舗コードによる一番早い予約可能開始時間取得
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MIN( COALESCE(cdt_reservation_possible_start_time, cdt_start_time) ) " +
			"FROM " +
				"change_date_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND " +
				"office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd" , "officeCd" })
	public Time selFastRsvTimeByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * 会社コード、店舗グループNOによるFastOpenTime取得（店舗グループ内で一番早い営業日を取得）
	 * ※営業時間[日付指定]を含む
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MIN(cdt_start_time ) " +
			"FROM ( " +
				"SELECT cdt.cdt_start_time " +
				"FROM change_date_time cdt " +
				"WHERE cdt.company_cd = /*companyCd*/ " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = cdt.office_cd " +
				") " +
				"UNION ALL " +
				"SELECT cdtod.cdtod_start_time AS cdt_start_time " +
				"FROM change_date_time_open_date cdtod " +
				"WHERE cdtod.company_cd = /*companyCd*/ " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = cdtod.office_cd " +
				") " +
			") a"
		)
	@Arguments( { "companyCd" , "tenpoGroupNo" })
	public Time selFastOpenTimeByCompanyCdTenpoGroupNo( Integer companyCd, Integer tenpoGroupNo );

//	/**
//	 * 全件検索
//	 * @return
//	 */
//	@Sql(
//			"select company_cd from change_date_time " +
//			"where teikyu_flg = true " +
//			"	and cdt_week_cd = /*weekCd*/ "
//			)
//	@Arguments({"weekCd"})
//	public List<Integer> selectCompanyCd(String weekCd);

//	/**
//	 * 全件検索
//	 * @return
//	 */
//	@Sql(
//			"select * from change_date_time " +
//			"where teikyu_flg = true " +
//			"	and cdt_week_cd = /*weekCd*/ "
//			)
//	@Arguments({"weekCd"})
//	public List<ChangeDateTimeDto> selectByWeekCd(String weekCd);

//	/**
//	 * 会社コードによるEndOpenTime取得
//	 * @param companyCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"MAX( cdt_end_time ) " +
//			"FROM " +
//				"change_date_time " +
//			"WHERE " +
//				"company_cd = /*companyCd*/"
//			)
//	@Arguments( { "companyCd" })
//	public Time selEndOpenTimeByCompanyCd( Integer companyCd );

//	/**
//	 * 会社コードによるEndOpenTime取得
//	 * @param companyCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"MAX( cdt_end_time ) " +
//			"FROM " +
//				"change_date_time " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ AND " +
//				"office_cd = /*officeCd*/ "
//			)
//	@Arguments( { "companyCd" , "officeCd" })
//	public Time selEndOpenTimeByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * 会社コードによる一番遅い予約可能終了時間取得
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MAX( COALESCE(cdt_reservation_possible_end_time, cdt_end_time) ) " +
			"FROM " +
				"change_date_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND " +
				"office_cd = /*officeCd*/ "
			)
	@Arguments( { "companyCd" , "officeCd" })
	public Time selEndRsvTimeByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

//	/**
//	 * 営業終了時間が開始時間より前である時間の最大値取得
//	 *  (営業終了時間が翌日である時間の最大値を取得)
//	 * @param companyCd
//	 * @param officeCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"MAX( cdt_end_time ) " +
//			"FROM " +
//				"change_date_time " +
//			"WHERE " +
//				"company_cd = /*companyCd*/ AND " +
//				"office_cd = /*officeCd*/ AND " +
//				"cdt_end_time <= cdt_start_time"
//			)
//	@Arguments( { "companyCd" , "officeCd" })
//	public Time selEndOpenTimeNextDayByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * 予約可能終了時間が開始時間より前である時間の最大値取得
	 *  (予約可能終了時間が翌日である時間の最大値を取得)
	 * @param companyCd 会社コード
	 * @param officeCd  店舗コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"MAX( COALESCE(cdt_reservation_possible_end_time, cdt_end_time) ) " +
			"FROM " +
				"change_date_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND " +
				"office_cd = /*officeCd*/ AND " +
				"COALESCE(cdt_reservation_possible_end_time, cdt_end_time) <= COALESCE(cdt_reservation_possible_start_time, cdt_start_time) "
			)
	@Arguments( { "companyCd" , "officeCd" })
	public Time selEndRsvTimeNextDayByCompanyCdOfficeCd( Integer companyCd, Integer officeCd );

	/**
	 * 主キーによる検索
	 * @param companyCd	会社コード
	 * @param cdtWeekCd	曜日コード
	 * @param officeCd	店舗コード
	 * @return
	 */
	@Sql(
			"SELECT * FROM change_date_time " +
			"WHERE company_cd = /*companyCd*/ AND cdt_week_cd = /*cdtWeekCd*/ AND office_cd = /*officeCd*/ ")
	@Arguments( { "companyCd", "cdtWeekCd" ,"officeCd"})
	public ChangeDateTimeDto selectByIdToOfficeCd(Integer companyCd, String cdtWeekCd,Integer officeCd);

	/**
	 * 店舗ｺｰﾄﾞを条件に検索
	 * @param companyCd	会社コード
	 * @param officeCd	店舗コード
	 * @return
	 */
	@Sql(
			"SELECT * FROM change_date_time " +
			"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ ")
	@Arguments( { "companyCd", "officeCd"})
	public List<ChangeDateTimeDto> selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * 店舗グループの売上合計が最大曜日または最小曜日取得
	 * @param companyCd	会社コード
	 * @param officeCd	店舗コード
	 * @param maxFlag	最大曜日フラグ(true:最大曜日,false:最小曜日取得)
	 * @param startDate	開始日
	 * @param endDate	終了日
	 * @return
	 */
	@Sql(
			"SELECT " +
				"cdt.cdt_week_cd " +
			"FROM " +
				"change_date_time cdt " +
			"LEFT JOIN " +
				"sales sal " +
			"ON " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '"+HmConst.POS_RETURNED_SAL+"' " +
				"/*IF startDate != null*/AND to_char(cast(/*startDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') <= tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')/*END*/ " +
				"/*IF endDate != null*/AND to_char(cast(/*endDate*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') >= tochar(sal.sal_open_date,'" + HmConst.FORMAT_YYYYMMDD + "')/*END*/ " +
				"AND cdt.cdt_week_cd = sal.sal_week_cd " +
			"WHERE " +
				"cdt.company_cd = /*companyCd*/ " +
				"AND cdt.office_cd = /*officeCd*/ " +
				"AND NOT cdt.teikyu_flg " +
			"GROUP BY " +
				"cdt.cdt_week_cd " +
			"ORDER BY " +
				"COALESCE(SUM(sal.sal_total),0) /*IF maxFlag*/DESC--ELSEASC/*END*/, " +
				"cdt.cdt_week_cd ASC " +
			"LIMIT 1 " +
			"OFFSET 0 "
			)
	@Arguments({ "companyCd", "officeCd", "maxFlag", "startDate", "endDate" })
	public String selectWeekMaxMin(Integer companyCd,Integer officeCd,boolean maxFlag,Timestamp startDate,Timestamp endDate);

	/**
	 * 営業時間（分単位）を取得
	 * @param companyCd	会社コード
	 * @param officeCd	店舗コード
	 * @param weekCd	曜日コード
	 * @return
	 */
	@Sql(
			"SELECT " +
				"EXTRACT(EPOCH FROM date_trunc('minute',cdt_end_time - cdt_start_time) ) / 60 " +
			"FROM " +
				"change_date_time " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND cdt_week_cd = /*weekCd*/ "
			)
	@Arguments( { "companyCd", "officeCd", "weekCd" } )
	public Integer selectOpenMinute(Integer companyCd,Integer officeCd,String weekCd);

//	/**
//	 * 曜日コードから定休日設定のあるデータを取得
//	 * （定休日または定休日第1～第5の中にtrueがある）
//	 * @return
//	 */
//	@Sql(	"SELECT " +
//				"* " +
//			"FROM " +
//				"change_date_time " +
//			"WHERE " +
//				"cdt_week_cd = /*weekCd*/ " +
//				"AND ( " +
//					"teikyu_flg " +
//					"OR teikyu_first_flg " +
//					"OR teikyu_second_flg " +
//					"OR teikyu_third_flg " +
//					"OR teikyu_fourth_flg " +
//					"OR teikyu_fifth_flg " +
//				") ")
//	@Arguments( {"weekCd"} )
//	public List<ChangeDateTimeDto> selectTeikyuByWeekCd(String weekCd);

	/**
	 * 店舗ごとの営業時間最大値、予約可能時間最大値を取得する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo	店舗グループNO
	 * @return
	 */
	@Sql(
			"SELECT " +
				"cdt.office_cd " +
				",o.of_name " +
				",MIN(cdt.cdt_start_time) AS cdt_start_time " +
				",MAX(cdt.cdt_end_time) AS cdt_end_time " +
				",MIN(cdt.cdt_reservation_possible_start_time) AS cdt_reservation_possible_start_time " +
				",MAX(cdt.cdt_reservation_possible_end_time) AS cdt_reservation_possible_end_time " +
			"FROM ( " +
				"SELECT " +
					"cdt.company_cd " +
					",cdt.office_cd " +
					",cdt.cdt_start_time " +
					",cdt.cdt_end_time " +
					",cdt.cdt_reservation_possible_start_time " +
					",cdt.cdt_reservation_possible_end_time " +
				"FROM change_date_time cdt " +
				"WHERE cdt.company_cd = /*companyCd*/ " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = cdt.office_cd " +
				") " +
				"UNION ALL " +
				"SELECT " +
					"cdtod.company_cd " +
					",cdtod.office_cd " +
					",cdtod.cdtod_start_time AS cdt_start_time " +
					",cdtod.cdtod_end_time AS cdt_end_time " +
					",cdtod.cdtod_reservation_possible_start_time AS cdt_reservation_possible_start_time " +
					",cdtod.cdtod_reservation_possible_end_time AS cdt_reservation_possible_end_time " +
				"FROM change_date_time_open_date cdtod " +
				"WHERE cdtod.company_cd = /*companyCd*/ " +
				"AND EXISTS ( " +
					"SELECT 1 " +
					"FROM tenpo_group_mapping tgm " +
					"WHERE tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
					"AND tgm.office_cd = cdtod.office_cd " +
				") " +
			") cdt " +

			"INNER JOIN office o " +
			"ON o.company_cd = /*companyCd*/ " +
			"AND cdt.company_cd = o.company_cd " +
			"AND cdt.office_cd = o.office_cd " +

			"WHERE cdt.company_cd = /*companyCd*/ " +
			"GROUP BY cdt.office_cd, o.of_name, o.of_sort_no " +
			"ORDER BY o.of_sort_no "
		)
	@Arguments( { "companyCd","tenpoGroup" } )
	public List<ChangeDateTimeDto> selectMaxTimeOfficeByCompanyCd(Integer companyCd,Integer tenpoGroup);

	/**
	 * 営業開始時間、営業終了時間取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param nowDt
	 * @param nowDtWeekCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"COALESCE(MIN(start_time), to_timestamp(/*nowDt*/ || ' 00:00:00', 'yyyymmdd hh24:mi:ss')) AS p_start_date, " +
			"COALESCE(MAX(end_time), to_timestamp(/*nowDt*/ || ' 23:59:59', 'yyyymmdd hh24:mi:ss')) AS p_end_date " +
		"FROM ( " +
    		"SELECT " +
    			"to_timestamp(/*nowDt*/ || ' ' || COALESCE(to_char(start_time, 'hh24:mi:ss'), '00:00:00'), 'yyyymmdd hh24:mi:ss') AS start_time, " +
    			"CASE WHEN start_time IS NOT NULL AND end_time IS NOT NULL AND start_time < end_time THEN " +
    				"to_timestamp(/*nowDt*/ || ' ' || to_char(end_time, 'hh24:mi:ss'), 'yyyymmdd hh24:mi:ss') " +
    			"ELSE " +
    				"to_timestamp(/*nowDt*/ || ' ' || COALESCE(to_char(end_time, 'hh24:mi:ss'), '00:00:00'), 'yyyymmdd hh24:mi:ss') + '1 days' " +
    			"END AS end_time " +
    		"FROM ( " +
    			"SELECT " +
    				"coalesce(cdtod.cdtod_start_time, cdt.cdt_start_time) AS start_time, " +
    				"coalesce(cdtod.cdtod_end_time, cdt.cdt_end_time) AS end_time " +
    			"FROM change_date_time cdt " +

    			"LEFT JOIN change_date_time_open_date cdtod " +
    			"ON cdt.company_cd = cdtod.company_cd " +
    			"AND cdt.office_cd = cdtod.office_cd " +
    			"AND cdt.cdt_week_cd = cast(date_part('dow', cdtod.open_date) + 1 as varchar) " +
    			"AND to_char(cdtod.open_date, 'yyyymmdd') = /*nowDt*/ " +

    			"WHERE cdt.company_cd = /*companyCd*/ " +
    			"AND cdt.office_cd = /*officeCd*/ " +
    			"AND cdt.cdt_week_cd = /*nowDtWeekCd*/ " +
    		") cdt " +
		") start_end_time"
		)
	@Arguments( { "companyCd","officeCd","nowDt","nowDtWeekCd" } )
	public ChangeDateTimeDto selectChangeDateStartEndTime(Integer companyCd, Integer officeCd, String nowDt, String nowDtWeekCd);

	/**
	 * 売上がある店舗の営業時間取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT DISTINCT " +
			"sal.sal_week_cd, " +
			"cdt.cdt_start_time, " +
			"cdt.cdt_end_time, " +
			"cdt.am_pm_switching_time " +
		"FROM sales sal " +
		"INNER JOIN change_date_time cdt " +
			"ON cdt.company_cd = sal.company_cd AND cdt.office_cd = sal.office_cd and cdt.cdt_week_cd = sal.sal_week_cd " +
		"WHERE  " +
			"sal.company_cd = /*companyCd*/ " +
			"AND sal.office_cd = /*officeCd*/ " +
			"AND sal.sal_open_date BETWEEN /*openDate*/ AND /*openDate*/ "
		)
	@Arguments( { "companyCd","officeCd","openDate" } )
	public ChangeDateTimeDto selectSalesChangeDateTime(Integer companyCd, Integer officeCd, String openDate);

}
