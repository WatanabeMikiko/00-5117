/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesCtualExpenseGoodsSaleKbnDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別実費・物販区分集計 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=SalesCtualExpenseGoodsSaleKbnDailySummaryDto.class)
public interface SalesCtualExpenseGoodsSaleKbnDailySummaryDao {

	/**
	 * @return
	 */
	public SalesCtualExpenseGoodsSaleKbnDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param itemCd
	 * @param openDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "hanyou_cd", "item_cd", "open_date" })
	public SalesCtualExpenseGoodsSaleKbnDailySummaryDto selectById(Integer companyCd, Integer officeCd, String hanyouCd,
			String itemCd, String openDate);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_ctual_expense_goods_sale_kbn_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ "
		)
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 会社コード、店舗コードで取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"sceg.company_cd, " +
			"sceg.office_cd, hanyou_cd, " +
			"sceg.item_cd, " +
			"sceg.open_date, " +
			"sceg.item_name, " +
			"sceg.dsp_order, " +
			"sceg.sales_amount_cash, " +
			"sceg.sales_amount_credit, " +
			"sceg.sales_amount " +
		  "FROM sales_ctual_expense_goods_sale_kbn_daily_summary sceg " +
		  "WHERE sceg.company_cd = /*companyCd*/ " +
			"AND sceg.office_cd = /*officeCd*/ " +
			"AND sceg.open_date = /*openDate*/ "
		)
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int selectCtualExpenseGoodsSaleKbn(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 会社コード、店舗コードで商品.実費・物販区分取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
		"SELECT " +
			"sceg.company_cd, " +
			"sceg.office_cd, sceg.hanyou_cd, " +
			"sceg.item_cd, " +
			"sceg.open_date, " +
			"sceg.item_name, " +
			"sceg.dsp_order, " +
			"sceg.sales_amount_cash, " +
			"sceg.sales_amount_credit, " +
			"sceg.sales_amount " +
		  "FROM sales_ctual_expense_goods_sale_kbn_daily_summary sceg " +
		  "WHERE sceg.company_cd = /*companyCd*/ " +
			"AND sceg.office_cd = /*officeCd*/ " +
			"AND sceg.open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
		  "ORDER BY sceg.open_date, sceg.dsp_order,sceg.item_cd "
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<SalesCtualExpenseGoodsSaleKbnDailySummaryDto> selectCtualExpenseGoodsSaleKbnList(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * @param salesCtualExpenseGoodsSaleKbnDailySummaryDto
	 * @return
	 */
	public int insert(SalesCtualExpenseGoodsSaleKbnDailySummaryDto salesCtualExpenseGoodsSaleKbnDailySummaryDto);

	/**
	 * @param salesCtualExpenseGoodsSaleKbnDailySummaryDto
	 * @return
	 */
	public int update(SalesCtualExpenseGoodsSaleKbnDailySummaryDto salesCtualExpenseGoodsSaleKbnDailySummaryDto);

	/**
	 * @param salesCtualExpenseGoodsSaleKbnDailySummaryDto
	 * @return
	 */
	public int delete(SalesCtualExpenseGoodsSaleKbnDailySummaryDto salesCtualExpenseGoodsSaleKbnDailySummaryDto);
}
