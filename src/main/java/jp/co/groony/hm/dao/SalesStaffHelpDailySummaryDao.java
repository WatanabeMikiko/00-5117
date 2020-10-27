package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesStaffHelpDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別担当別ヘルプ売上集計DAO
 * @author kakuta
 */
@S2Dao(bean=SalesStaffHelpDailySummaryDto.class)
public interface SalesStaffHelpDailySummaryDao {

	/**
	 * 
	 * @return
	 */
	public SalesStaffHelpDailySummaryDto[] selectAll();

	/**
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param haUserId
	 * @param helpDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date", "ha_user_id",
			"help_date" })
	public SalesStaffHelpDailySummaryDto selectById(Integer companyCd,
			Integer officeCd, String openDate, String haUserId, String helpDate);

	/**
	 * 
	 * @param companyCd
	 * @param stDate
	 * @param edDate
	 * @param haUserId
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM sales_staff_help_daily_summary " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND open_date BETWEEN /*stDate*/ AND /*edDate*/ " +
			"AND ha_user_id = /*haUserId*/ " +
			"ORDER BY help_date, help_office_cd; ")
	@Arguments({ "companyCd", "officeCd", "stDate", "edDate", "haUserId" })
	public List<SalesStaffHelpDailySummaryDto> selectList(Integer companyCd, Integer officeCd, String stDate, String edDate, String haUserId);

	/**
	 * 
	 * @param salesStaffHelpDailySummaryDto
	 * @return
	 */
	public int insert(
			SalesStaffHelpDailySummaryDto salesStaffHelpDailySummaryDto);

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public int update(
			SalesStaffHelpDailySummaryDto salesStaffHelpDailySummaryDto);

	/**
	 * @author kakuta
	 * 
	 * @return
	 */
	public int delete(
			SalesStaffHelpDailySummaryDto salesStaffHelpDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_staff_help_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
