/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HolidayDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 休日TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=HolidayDto.class)
public interface HolidayDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<HolidayDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param holHoliday
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "hol_holiday" })
	public HolidayDto selectById(Integer companyCd, Integer officeCd, Timestamp holHoliday);

	/**
	 * 主キーによる検索（日付の時間は無視）
	 * @param companyCd
	 * @param officeCd
	 * @param holHoliday
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"holiday " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND to_char(hol_holiday,'" + HmConst.FORMAT_YYYYMMDD + "') = to_char(cast(/*holHoliday*/ AS timestamp),'" + HmConst.FORMAT_YYYYMMDD + "') ")
	@Arguments( { "companyCd", "officeCd", "holHoliday" })
	public HolidayDto selectById2(Integer companyCd, Integer officeCd, Timestamp holHoliday);

	/**
	 * 設定されてる休日検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT" +
			"	COUNT(1) " +
			"FROM " +
			"	holiday " +
			"WHERE " +
			"	company_cd = /*companyCd*/ " +
			"AND " +
			"	office_cd = /*officeCd*/ " +
			"AND " +
			"	NOT cancel_flg " +
			// 2010/10/05 hamada add
			//"	AND TO_CHAR( hol_holiday, /*fomat*/ ) BETWEEN /*schDateStr*/ AND /*schDateEnd*/ " +
			"	AND TO_DATE(TO_CHAR( hol_holiday, /*fomat*/ ), /*fomat*/) BETWEEN /*schDateStr*/ AND /*schDateEnd*/ " +
			"	/*IF weekCd != null */ AND date_part('dow', hol_holiday) = /*weekCd*/ /*END*/"
			)
	@Arguments( { "companyCd", "officeCd", "schDateStr", "schDateEnd", "fomat", "weekCd" } )
	public int selHolidayListByBiteen( Integer companyCd, Integer officeCd, Date schDateStr, Date schDateEnd, String fomat, Integer weekCd );

//	@Sql(
//			"SELECT" +
//			"	COUNT(1) " +
//			"FROM " +
//			"	holiday " +
//			"WHERE " +
//			"	company_cd = /*companyCd*/ " +
//			"	AND TO_CHAR( hol_holiday, /*fomat*/ ) BETWEEN /*schDateStr*/ AND /*schDateEnd*/ " +
//			"	/*IF weekCd != null */ AND date_part('dow', hol_holiday) = /*weekCd*/ /*END*/ " +
//			"LIMIT 1"
//			)
//	@Arguments( { "companyCd", "schDateStr", "schDateEnd", "fomat", "weekCd" } )
//	public int selHolidayListByBiteenOld( Integer companyCd, Date schDateStr, Date schDateEnd, String fomat, Integer weekCd );

	/**
	 * 期間内の休日検索
	 * @param companyCd
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ ORDER BY hol_holiday"
		)
	@Arguments( { "companyCd" })
	public List<HolidayDto> selectHolidayList(Integer companyCd);

	/**
	 * 設定されてる休日検索
	 * @param companyCd
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ /*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/ AND cancel_flg = false order by hol_holiday Limit 1"
		)
	@Arguments( { "companyCd" ,"officeCd"  })
	public HolidayDto selByFast(Integer companyCd ,Integer officeCd);
	/**
	 * 設定されてる休日検索
	 * @param companyCd
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ /*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/ AND cancel_flg = false order by hol_holiday desc Limit 1"
		)
	@Arguments( { "companyCd" ,"officeCd" })
	public HolidayDto selByEnd(Integer companyCd ,Integer officeCd);

	/**
	 * 設定されてる休日検索（所属店舗内の最初の休日）
	 * @author shimajiri;2010/12/10
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT * FROM (" +
			"	SELECT COUNT(office_cd) AS cnt,hol_holiday ,auto_reg_flg " +
			"	FROM holiday " +
			"	WHERE company_cd = /*companyCd*/ " +
			"	AND cancel_flg = false " +
			"	AND office_cd IN /*officeCdList*/(aaa) " +
			"	GROUP BY hol_holiday ,auto_reg_flg" +
			") AS hol " +
			"WHERE cnt >= /*officeCnt*/ " +
			"ORDER BY hol_holiday ASC LIMIT 1 "
		)
	@Arguments( { "companyCd" ,"officeCdList" ,"officeCnt" })
	public HolidayDto selByAllFast(Integer companyCd ,Integer[] officeCdList,Integer officeCnt);
	/**
	 * 設定されてる休日検索（所属店舗内の最後の休日）
	 * @author shimajiri;2010/12/10
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT * FROM (" +
			"	SELECT COUNT(office_cd) AS cnt,hol_holiday ,auto_reg_flg " +
			"	FROM holiday " +
			"	WHERE company_cd = /*companyCd*/ " +
			"	AND cancel_flg = false " +
			"	AND office_cd IN /*officeCdList*/(aaa) " +
			"	GROUP BY hol_holiday ,auto_reg_flg" +
			") AS hol " +
			"WHERE cnt >= /*officeCnt*/ " +
			"ORDER BY hol_holiday DESC LIMIT 1 "
	)
	@Arguments( { "companyCd"  ,"officeCdList" ,"officeCnt" })
	public HolidayDto selByAllEnd(Integer companyCd ,Integer[] officeCdList,Integer officeCnt);


	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(HolidayDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(HolidayDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(HolidayDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	@Query("company_cd = /*companyCd*/")
	@Arguments( { "companyCd" })
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM	" +
			"	holiday " +
			"WHERE	" +
			"	company_cd = /*companyCd*/ " +
			"	AND TO_CHAR( hol_holiday, 'yyyy') = /*year*/ " +
			"	AND office_cd = /*officeCd*/ ")
	@Arguments( { "companyCd" ,"year","officeCd"})
	public int deleteByTime(Integer companyCd,String year,Integer officeCd);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	@Query("company_cd = /*companyCd*/ " +
			"and hol_holiday = /*day*/ ")
	@Arguments( { "companyCd" ,"day"})
	public int deleteByWeek(Integer companyCd,Timestamp day);

	/**
	 * 各店舗に設定されてる休日検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	*," +
			"	(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( hol_holiday AS DATE)) + 1] AS weekText " +
			"FROM " +
			" 	holiday " +
			"WHERE " +
			"	company_cd = /*companyCd*/ " +
			"/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/ " +
			"	ORDER BY hol_holiday DESC"
		)
	@Arguments( { "companyCd" ,"officeCd"})
	public List<HolidayDto> selectAllHolidayList(Integer companyCd,Integer officeCd);

	/**
	 * 年毎に設定されてる休日検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	*," +
			"	(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( hol_holiday AS DATE)) + 1] AS weekText " +
			"FROM " +
			" 	holiday " +
			"where " +
			"	company_cd = /*companyCd*/ " +
			"/*IF year != null*/ AND TO_CHAR( hol_holiday, 'yyyy') = /*year*/ /*END*/ " +
			"/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/ " +
			"AND cancel_flg = false " +
			"	ORDER BY hol_holiday desc"
		)
	@Arguments( { "companyCd" ,"year" ,"officeCd"})
	public List<HolidayDto> selectHolidayListByYear(Integer companyCd, String year , Integer officeCd);

	/**
	 * 年毎に設定されてる休日検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"h.* " +
			"FROM " +
				"holiday h " +
			"WHERE h.company_cd = /*companyCd*/ " +
			"/*IF officeCd != null*/ AND h.office_cd = /*officeCd*/ /*END*/ " +
			"AND h.hol_holiday >= current_date " +
			"AND h.cancel_flg = false " +
			"ORDER BY hol_holiday desc "
		)
	@Arguments( { "companyCd", "officeCd"})
	public List<HolidayDto> selectHolidayListByNowOver(Integer companyCd, Integer officeCd);

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param holHoliday
	 * @return
	 */
	@Sql(
			"SELECT * FROM holiday WHERE company_cd = /*companyCd*/ " +
			"AND to_char(hol_holiday,'yyyy/MM/dd') = /*holHoliday*/ " +
			"/*IF officeCd!=null*/ AND office_cd = /*officeCd*/ /*END*/ "
			)
	@Arguments( { "companyCd", "holHoliday" ,"officeCd"})
	public HolidayDto selectByIdToOfficeCd(Integer companyCd, String holHoliday,Integer officeCd);

	/**
	 * 店舗グループ全店で指定されているもの取得
	 * @author shimajiri;2010/12/10改修（キャンセルフラグを見るようにした）
	 * @param companyCd
	 * @param year
	 * @param amountOffice
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT * ," +
			"	(ARRAY['日','月','火','水','木','金','土'])[EXTRACT(DOW FROM CAST( hol_holiday AS DATE)) + 1] AS weekText " +
			"FROM ( " +
			"	SELECT count(1) AS hol,hol_holiday " +
			"	FROM holiday " +
			"	WHERE company_cd = /*companyCd*/  AND to_char(hol_holiday,'yyyy') = /*year*/ AND cancel_flg = false " +
			"	AND EXISTS ( " +
			"		SELECT * " +
			"		FROM tenpo_group_mapping " +
			"		WHERE holiday.company_cd = tenpo_group_mapping.company_cd AND holiday.office_cd = tenpo_group_mapping.office_cd AND tenpo_group_mapping.tenpo_group_no = /*tenpoGroupNo*/ " +
			"	) " +
			"	GROUP BY hol_holiday)AS hh " +
			"WHERE hol = /*amountOffice*/ " +
			"	ORDER BY hol_holiday desc"
	)
	@Arguments({"companyCd","year","amountOffice","tenpoGroupNo"})
	public List<HolidayDto> selectHolidayAllCoCd(Integer companyCd,String year,Integer amountOffice,Integer tenpoGroupNo);

	/**
	 * 店舗グループごとに設定されている休日取得（すべて）
	 * @author shimajiri;2010/12/13
	 * @param companyCd
	 * @param holidayList
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM holiday " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND EXISTS ( " +
			"	SELECT * " +
			"	FROM tenpo_group_mapping " +
			"	WHERE holiday.company_cd = tenpo_group_mapping.company_cd " +
			"	AND holiday.office_cd = tenpo_group_mapping.office_cd " +
			"	AND tenpo_group_mapping.tenpo_group_no = /*tenpoGroupNo*/ 	) " +
			"ORDER BY hol_holiday desc "
	)
	@Arguments({"companyCd","tenpoGroupNo"})
	public List<HolidayDto> selectComAllHolidayList(Integer companyCd,Integer tenpoGroupNo);



	/**
	 * 店舗グループ内の休日店舗数取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param date
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(*) " +
			"FROM " +
				"holiday hol " +
			"WHERE " +
				"hol.company_cd = /*companyCd*/ " +
				"AND NOT hol.cancel_flg " +
				"AND hol.hol_holiday = /*date*/ " +
				"AND EXISTS ( " +
					"SELECT " +
						"* " +
					"FROM " +
						"tenpo_group_mapping tgm " +
					"WHERE " +
						"tgm.company_cd = /*companyCd*/ " +
						"AND tgm.tenpo_group_no = /*tenpoGroupNo*/ " +
						"AND tgm.office_cd = hol.office_cd " +
				") "
			)
	@Arguments({"companyCd","tenpoGroupNo","date"})
	public Integer selectHolidayTenpoCnt(Integer companyCd,Integer tenpoGroupNo,Timestamp date);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	@Query("company_cd = /*companyCd*/ " +
			"and hol_holiday = /*day*/ " +
			"and office_cd = /*officeCd*/ ")
	@Arguments( { "companyCd" ,"day","officeCd"})
	public int deleteByWeekToOfficeCd(Integer companyCd,Timestamp day,Integer officeCd);


	/**
	 * 各店舗に設定されてる有効休日検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	* " +
			"FROM " +
			" 	holiday " +
			"WHERE " +
			"	company_cd = /*companyCd*/ " +
			"AND NOT cancel_flg " +
			"AND date_trunc('month', hol_holiday) >= date_trunc('month', current_timestamp) " +
			"/*IF officeCd != null*/ AND office_cd = /*officeCd*/ /*END*/ " +
			"	ORDER BY hol_holiday DESC"
		)
	@Arguments( { "companyCd" ,"officeCd"})
	public List<HolidayDto> selectAllNotCancelHolidayList(Integer companyCd,Integer officeCd);

	/**
	 * 休日の有無を確認
	 * @param companyCd
	 * @param officeCd
	 * @param holHoliday
	 * @return
	 */
	@Query(
			"company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ AND hol_holiday = /*holHoliday*/ AND cancel_flg = false "
		)
	@Arguments( { "companyCd", "officeCd", "holHoliday" })
	public HolidayDto existByHoliday(Integer companyCd, Integer officeCd, Timestamp holHoliday);

	/**
	 * 定休日・店休日一覧取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param year
	 * @param month
	 * @return
	 */
	@Query(
			"SELECT to_char(hol_holiday, 'DD')::int \n" + 
			"FROM holiday \n" + 
			"WHERE company_cd = /*companyCd*/327 \n" + 
			"AND office_cd = /*officeCd*/496 \n" + 
			"AND to_char(hol_holiday, 'YYYY')::int = /*year*/2019 \n" + 
			"AND to_char(hol_holiday, 'MM')::int = /*month*/2 \n" +
			"AND cancel_flg = false \n" + 
			"ORDER BY hol_holiday"
		)
	@Arguments( { "companyCd", "officeCd", "year", "month" })
	public List<Integer> selectHoliday(Integer companyCd, Integer officeCd, Integer year, Integer month);

}
