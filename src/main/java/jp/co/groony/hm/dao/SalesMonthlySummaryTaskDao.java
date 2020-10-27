/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesMonthlySummaryTaskDto;

/**
 * 月別売上集計バッチ制御 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=SalesMonthlySummaryTaskDto.class)
public interface SalesMonthlySummaryTaskDao {

	/**
	 * @return
	 */
	public SalesMonthlySummaryTaskDto[] selectAll();

	/**
	 * @param companyCd	会社コード
	 * @param officeCd		店舗コード
	 * @param procNo		処理NO
	 * @return				売上集計バッチ制御DTO
	 */
	@Sql(
			"SELECT * " +
			"FROM sales_monthly_summary_task " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND proc_no = /*procNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "procNo" })
	public SalesMonthlySummaryTaskDto selectById(Integer companyCd, Integer officeCd, Integer procNo);

	/**
	 * 会社コード、オフィスコード、対象営業日で検索
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param procStat
	 * @param limit
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"sales_monthly_summary_task smst " +
			"WHERE " +
				"smst.proc_stat = /*procStat*/ " +
				"AND smst.open_month <= to_char(current_date, 'YYYYMM') " +
				"/*IF companyCd != null*/AND smst.company_cd = /*companyCd*/ /*END*/ " +
				"/*IF officeCd != null*/AND smst.office_cd = /*officeCd*/ /*END*/ " +
				"/*IF startDate != null && endDate != null*/AND smst.open_month BETWEEN /*startDate*/ AND /*endDate*/ /*END*/ " +
			"ORDER BY open_month DESC " +
			"/*IF limit != null*/LIMIT /*limit*/ /*END*/ ")
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate", "procStat", "limit" })
	public List<SalesMonthlySummaryTaskDto> selectByCoOfOpenDate(Integer companyCd, Integer officeCd, String startDate, String endDate, String procStat, Integer limit);

	/**
	 * エラーデータ以外のデータがあるか？
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) > 0 " +
			"FROM " +
				"sales_monthly_summary_task smst " +
			"WHERE " +
				"smst.company_cd = /*companyCd*/ " +
				"AND smst.office_cd = /*officeCd*/ " +
				"AND smst.open_month = /*openMonth*/ " +
				"AND NOT smst.proc_stat = '" + HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_ERROR + "'")
	@Arguments({ "companyCd", "officeCd", "openMonth" })
	public boolean selectIsExistDataByCoOfOpenDate(Integer companyCd, Integer officeCd, String openMonth);

	/**
	 * 未処理のデータがあるか？
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) > 0 " +
			"FROM " +
				"sales_monthly_summary_task smst " +
			"WHERE " +
				"smst.company_cd = /*companyCd*/ " +
				"AND smst.office_cd = /*officeCd*/ " +
				"AND smst.open_month = /*openMonth*/ " +
				"AND smst.proc_stat = '" + HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_UNPROCESSED + "'")
	@Arguments({ "companyCd", "officeCd", "openMonth" })
	public boolean selectIsExistUnprocessedDataByCoOfOpenDate(Integer companyCd, Integer officeCd, String openMonth);

	/**
	 * 未処理のデータがあるか？（日付範囲対応版）
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) > 0 " +
			"FROM " +
				"sales_monthly_summary_task smst " +
			"WHERE " +
				"smst.company_cd = /*companyCd*/ " +
				"AND smst.office_cd = /*officeCd*/ " +
				"AND smst.open_month =  /*openMonth*/ " +
				"AND smst.proc_stat = '" + HmConst.SALES_MONTHLY_SUMMARY_PROC_STAT_UNPROCESSED + "'")
	@Arguments({ "companyCd", "officeCd", "openMonth" })
	public boolean selectIsExistUnprocessedDataByCoOfOpenDateRange(Integer companyCd, Integer officeCd, String openMonth);

	/**
	 * @param salesMonthlySummaryTaskDto
	 * @return
	 */
	@NoPersistentProperty("procNo")
	public int insert(SalesMonthlySummaryTaskDto salesMonthlySummaryTaskDto);

	/**
	 * @param salesMonthlySummaryTaskDto
	 * @return
	 */
	public int update(SalesMonthlySummaryTaskDto salesMonthlySummaryTaskDto);

	/**
	 * @param salesMonthlySummaryTaskDto
	 * @return
	 */
	public int delete(SalesMonthlySummaryTaskDto salesMonthlySummaryTaskDto);

}
