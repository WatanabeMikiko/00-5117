/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 営業月報DAO
 * @author kaktua
 */
@S2Dao(bean=SalesMonthlySalesTotalDto.class)
public interface SalesMonthlySalesTotalDao {

	/**
	 * 営業月報取得
	 * @return
	 */
	@Sql(
		"SELECT " +
		"  company_cd " +
		"  ,office_cd " +
		"  ,open_date " +
		"  ,total_sales " +
		"  ,nominate_tech_sales " +
		"  ,free_tech_sales " +
		"  ,ticket_sales " +
		"  ,store_sell_sales " +
		"  ,company_sales " +
		"  ,nominate_sales " +
		"  ,entrance_price_sales " +
		"  ,cancellation_price_sales " +
		"  ,total_visitor_count " +
		"  ,sales_visitor_count " +
		"  ,company_sales_count " +
		"  ,new_customert_count " +
		"  ,repeat_customert_count " +
		"  ,cancel_count " +
		"  ,again_count " +
		"FROM sales_daily_summary sds " +
		"WHERE sds.company_cd = /*companyCd*/ " +
		"AND sds.office_cd = /*officeCd*/ " +
		"AND sds.open_date BETWEEN /*stDate*/ AND /*edDate*/ " +
		"ORDER BY company_cd, office_cd, open_date;"
	)
	@Arguments( { "companyCd", "officeCd", "stDate", "edDate" })
	public List<SalesMonthlySalesTotalDto> selectTotal( Integer companyCd, Integer officeCd, String stDate, String edDate );
}
