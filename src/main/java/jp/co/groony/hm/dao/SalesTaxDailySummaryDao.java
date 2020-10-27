/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesTaxDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesTaxDailySummaryDto.class)
public interface SalesTaxDailySummaryDao {

	/**
	 * @return
	 */
	public SalesTaxDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param goodsGroup
	 * @return
	 */
	@Sql(
		" SELECT " +
		" stds.company_cd " +
		" , stds.office_cd " +
		" , /*open_date_start*/ " +
		" , stds.tax_rate " +
		" , COALESCE(SUM(stds.tax_rate_sales), 0) AS tax_rate_sales " +
		" , COALESCE(SUM(stds.tax_rate_tax), 0) AS tax_rate_tax " +
		" , COALESCE(SUM(stds.tax_rate_no_tax_sales), 0) AS tax_rate_no_tax_sales " +
		" , MAX(stds.reg_user) AS reg_user " +
		" , MAX(stds.reg_date) AS reg_date " +
		" , MAX(stds.upd_user) AS upd_user " +
		" , MAX(stds.upd_date) AS upd_date " +
		" FROM " +
		"    sales_tax_daily_summary stds " +
		" WHERE stds.company_cd = /*company_cd*/ " +
		"    AND stds.office_cd = /*office_cd*/ " +
		"    AND stds.open_date <= /*open_date_end*/ "+
		"    AND stds.open_date >= /*open_date_start*/ " +
		" GROUP BY " +
		"    stds.company_cd " +
		"    ,stds.office_cd " +
		"    ,stds.tax_rate " +
		" ORDER BY " +
		"    stds.tax_rate "
	)
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesTaxDailySummaryDto> selectById(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * @param SalesTaxDailySummaryDto
	 * @return
	 */
	public int insert(SalesTaxDailySummaryDto SalesTaxDailySummaryDto);

	/**
	 * @param SalesTaxDailySummaryDto
	 * @return
	 */
	public int update(SalesTaxDailySummaryDto SalesTaxDailySummaryDto);

	/**
	 * @param SalesTaxDailySummaryDto
	 * @return
	 */
	public int delete(SalesTaxDailySummaryDto SalesTaxDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_tax_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

}
