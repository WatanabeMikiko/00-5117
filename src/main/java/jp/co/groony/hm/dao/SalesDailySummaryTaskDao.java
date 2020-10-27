package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDailySummaryTaskDto;

/**
 * 売上集計バッチ制御DAO
 * @author shirokawa
 */
@S2Dao(bean=SalesDailySummaryTaskDto.class)
public interface SalesDailySummaryTaskDao {

	/**
	 * @return
	 */
	public SalesDailySummaryTaskDto[] selectAll();

	/**
	 * @param companyCd	会社コード
	 * @param officeCd		店舗コード
	 * @param procNo		処理NO
	 * @return				売上集計バッチ制御DTO
	 */
	@Sql(
			"SELECT * " +
			"FROM sales_daily_summary_task " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND proc_no = /*procNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "procNo" })
	public SalesDailySummaryTaskDto selectById(Integer companyCd, Integer officeCd, Integer procNo);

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
				"sdst.* " +
			"FROM " +
				"sales_daily_summary_task sdst " +
			"LEFT JOIN " +
				"company c " +
			"ON " +
				"sdst.company_cd = c.company_cd " +
			"WHERE " +
				"sdst.proc_stat = /*procStat*/ " +
				"AND sdst.open_date <= to_char(current_date, 'YYYYMMDD') " +
				"/*IF companyCd != null*/AND sdst.company_cd = /*companyCd*/ /*END*/ " +
				"/*IF officeCd != null*/AND sdst.office_cd = /*officeCd*/ /*END*/ " +
				"/*IF startDate != null && endDate != null*/AND sdst.open_date BETWEEN /*startDate*/ AND /*endDate*/ /*END*/ " +
			"ORDER BY " +
				"(c.co_keiyaku_kbn IN ('1', '2')) DESC, " +//契約区分が「契約済み」と「試用期間」の会社を優先する
				"(to_char(current_date, 'YYYYMMDD') = open_date) ASC, " +//営業日が当日は非優先にする（新しい会計により頻繁に再集計が必要になり、集計処理が無駄に終わる可能性が高いため。）
				"open_date DESC " +//営業日が新しいものを優先する
			"/*IF limit != null*/LIMIT /*limit*/ /*END*/ ")
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate", "procStat", "limit" })
	public List<SalesDailySummaryTaskDto> selectByCoOfOpenDate(Integer companyCd, Integer officeCd, String startDate, String endDate, String procStat, Integer limit);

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
				"sales_daily_summary_task sdst " +
			"WHERE " +
				"sdst.company_cd = /*companyCd*/ " +
				"AND sdst.office_cd = /*officeCd*/ " +
				"AND sdst.open_date = /*openDate*/ " +
				"AND NOT sdst.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_ERROR + "'")
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public boolean selectIsExistDataByCoOfOpenDate(Integer companyCd, Integer officeCd, String openDate);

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
				"sales_daily_summary_task sdst " +
			"WHERE " +
				"sdst.company_cd = /*companyCd*/ " +
				"AND sdst.office_cd = /*officeCd*/ " +
				"AND sdst.open_date = /*openDate*/ " +
				"AND sdst.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED + "'")
	@Arguments({ "companyCd", "officeCd", "openDate" })
	public boolean selectIsExistUnprocessedDataByCoOfOpenDate(Integer companyCd, Integer officeCd, String openDate);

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
				"sales_daily_summary_task sdst " +
			"WHERE " +
				"sdst.company_cd = /*companyCd*/ " +
				"AND sdst.office_cd = /*officeCd*/ " +
				"AND sdst.open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND sdst.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED + "'")
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate" })
	public boolean selectIsExistUnprocessedDataByCoOfOpenDateRange(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 一覧を取得、100件まで。
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象営業日
	 * @param 処理ステータス
	 * @return 一覧
	 */
	@Sql(
		"SELECT sdst.company_cd\r\n" +
		"     , c.co_sya_mei\r\n" +
		"     , sdst.office_cd\r\n" +
		"     , o.of_name\r\n" +
		"     , sdst.proc_no\r\n" +
		"     , sdst.open_date\r\n" +
		"     , sdst.proc_stat\r\n" +
		"     , sdst.proc_date\r\n" +
		"     , sdst.proc_result_msg\r\n" +
		"     , sdst.reg_user\r\n" +
		"     , sdst.reg_date\r\n" +
		"     , sdst.upd_user\r\n" +
		"     , sdst.upd_date\r\n" +
		"FROM sales_daily_summary_task sdst\r\n" +
		"INNER JOIN company c\r\n" +
		"ON c.company_cd = sdst.company_cd\r\n" +
		"INNER JOIN office o\r\n" +
		"ON o.company_cd = sdst.company_cd\r\n" +
		"AND o.office_cd = sdst.office_cd\r\n" +
		"/*BEGIN*/WHERE\r\n" +
		"/*IF companyCd != null*/sdst.company_cd = /*companyCd*/327 /*END*/\r\n" +
		"/*IF officeCd != null*/AND sdst.office_cd = /*officeCd*/496 /*END*/\r\n" +
		"/*IF openDate != null*/AND sdst.open_date LIKE /*openDate*/'201910%' /*END*/\r\n" +
		"/*IF procStat != null*/AND sdst.proc_stat = /*procStat*/'0' /*END*/\r\n" +
		"/*END*/\r\n" +
		"ORDER BY open_date DESC, sdst.company_cd, o.of_sort_no, sdst.proc_no DESC\r\n" +
		"LIMIT 100;\r\n" +
		"")
	@Arguments({ "companyCd", "officeCd", "openDate", "procStat" })
	public List<SalesDailySummaryTaskDto> selectList(Integer companyCd, Integer officeCd, String openDate, String procStat);

	/**
	 * @param salesDailySummaryTaskDto
	 * @return
	 */
	@NoPersistentProperty("procNo")
	public int insert(SalesDailySummaryTaskDto salesDailySummaryTaskDto);

	/**
	 * @param salesDailySummaryTaskDto
	 * @return
	 */
	public int update(SalesDailySummaryTaskDto salesDailySummaryTaskDto);

	/**
	 * 処理ステータスが処理中(3)で止まっているレコードを未処理(0)に更新する。
	 * @param procDateStr
	 * @return
	 */
	@Sql(
		"UPDATE sales_daily_summary_task sdst1 \r\n" +
		"   SET proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED + "' \r\n" +
		"       ,upd_user = 'hmma021CB' \r\n" +
		"       ,upd_date = current_timestamp \r\n" +
		"WHERE sdst1.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_PROCESSING + "' \r\n" +
		"AND TO_CHAR(sdst1.proc_date, 'YYYYMMDD') < /*procDateStr*/ \r\n" +
		"AND NOT EXISTS ( \r\n" +
		"	SELECT 1 FROM sales_daily_summary_task sdst2 \r\n" +
		"	WHERE sdst2.proc_stat = '0' \r\n" +
		"	AND sdst2.company_cd = sdst1.company_cd \r\n" +
		"	AND sdst2.office_cd = sdst1.office_cd \r\n" +
		"	AND sdst2.open_date = sdst1.open_date \r\n" +
		") \r\n"
		)
	@Arguments({ "procDateStr" })
	public int updateProcStatCancelProcessing(String procDateStr);

	/**
	 * @param salesDailySummaryTaskDto
	 * @return
	 */
	public int delete(SalesDailySummaryTaskDto salesDailySummaryTaskDto);

}
