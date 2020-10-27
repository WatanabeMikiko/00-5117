package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.WeatherDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=WeatherDto.class)
public interface WeatherDao {

	/**
	 *
	 * @return
	 */
	public WeatherDto[] selectAll();
	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "open_date" })
	public WeatherDto selectById(Integer companyCd, Integer officeCd,
			Date openDate);
	/**
	 *
	 * @param dto
	 * @return
	 */
	public int insert(WeatherDto dto);
	/**
	 *
	 * @param dto
	 * @return
	 */
	public int update(WeatherDto dto);
	/**
	 *
	 * @param dto
	 * @return
	 */
	public int delete(WeatherDto dto);

	/**
	 * 天気入り店舗名の取得
	 * @return
	 */
	@Sql(
			"SELECT " +
			"weather_cd ," +
			"ofa.of_name , " +
			"ofa.office_cd, " +
			"COALESCE(ofa.of_s_name, ofa.of_name) AS of_name_disp " +
			"FROM (" +
			"	SELECT weather_cd,office_cd,company_cd " +
			"	FROM weather " +
			"	WHERE open_date = /*openDate*/ " +
			"	) as weather " +
			"RIGHT OUTER JOIN office as ofa " +
			"ON ofa.office_cd = weather.office_cd " +
			"AND ofa.company_cd = weather.company_cd " +
			"WHERE ofa.company_cd = /*companyCd*/ " +
			"AND ofa.office_cd IN ( " +
			"	SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY ofa.of_sort_no, ofa.office_cd"
			)
	@Arguments( { "companyCd", "tenpoGroupNo", "openDate" })
	public List<WeatherDto> selectByWeatherToOffice(Integer companyCd, Integer tenpoGroupNo,
			Date openDate);
	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	@Sql(
			"SELECT to_date(to_char(open_date,'yyyyMM'),'yyyyMM') as openDate " +
			"FROM weather " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"GROUP BY openDate " +
			// 2010/10/14 hamada add
			"ORDER BY openDate"
			)
	@Arguments({"companyCd","officeCd"})
	public Date[] selectFastMonth(Integer companyCd,Integer officeCd);

	@Sql(
			"SELECT item_name as weatherName,to_date(xx,'yyyy/MM/dd') as open_date " +
			"FROM ( SELECT * FROM weather ,hanyou_mast " +
			"		WHERE item_cd = weather_cd " +
			"		AND company_cd = /*companyCd*/ " +
			"		AND hanyou_cd = '" + HmConst.HCD_POS_WEATHER + "' " +
			"		AND office_cd = /*officeCd*/ ) as we " +
			"RIGHT OUTER JOIN (" +
			"	SELECT to_char(to_date( /*staDate*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count) ,'yyyy/MM/dd') AS xx " +
			"	FROM days " +
			"	WHERE to_char(to_date( /*staDate*/ , 'yyyy/MM/dd') + (cast('1 days' AS INTERVAL) * days_count), 'yyyy/MM/dd') <= /*endDate*/ " +
			"	ORDER BY xx )as days " +
			"ON to_char(we.open_date,'yyyy/MM/dd') = days.xx"
			)
	@Arguments({"companyCd","officeCd","staDate","endDate"})
	public List<WeatherDto> selectMonthWeather(Integer companyCd,Integer officeCd,String staDate,String endDate);

}
