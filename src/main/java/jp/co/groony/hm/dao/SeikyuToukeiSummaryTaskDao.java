package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeikyuToukeiSummaryTaskDto;

/**
 * 請求統計集計バッチ制御 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=SeikyuToukeiSummaryTaskDto.class)
public interface SeikyuToukeiSummaryTaskDao {

	/**
	 * @return
	 */
	public SeikyuToukeiSummaryTaskDto[] selectAll();

	/**
	 * @param companyCd	会社コード
	 * @param officeCd		店舗コード
	 * @param procNo		処理NO
	 * @return				売上集計バッチ制御DTO
	 */
	@Sql(
			"SELECT * " +
			"FROM seikyu_toukei_summary_task " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND proc_no = /*procNo*/ "
			)
	@Arguments({ "companyCd", "officeCd", "procNo" })
	public SeikyuToukeiSummaryTaskDto selectById(Integer companyCd, Integer officeCd, Integer procNo);

	/**
	 * 会社コード、オフィスコード、対象営業日で検索
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param procStat
	 * @return
	 */
	@Sql(	"SELECT " +
				"stst.* " +
			"FROM " +
				"seikyu_toukei_summary_task stst " +
			"LEFT JOIN " +
				"company c " +
			"ON " +
				"stst.company_cd = c.company_cd " +
			"WHERE " +
				"stst.proc_stat = /*procStat*/ " +
				"AND stst.open_date <= to_char(current_date, 'YYYYMMDD') " +
				"/*IF companyCd != null*/AND stst.company_cd = /*companyCd*/ /*END*/ " +
				"/*IF officeCd != null*/AND stst.office_cd = /*officeCd*/ /*END*/ " +
				"/*IF startDate != null && endDate != null*/AND stst.open_date BETWEEN /*startDate*/ AND /*endDate*/ /*END*/ " +
			"ORDER BY " +
				"(c.co_keiyaku_kbn IN ('1', '2')) DESC, " +//契約区分が「契約済み」と「試用期間」の会社を優先する
				"(to_char(current_date, 'YYYYMMDD') = open_date) ASC, " +//営業日が当日は非優先にする（新しい会計により頻繁に再集計が必要になり、集計処理が無駄に終わる可能性が高いため。）
				"open_date DESC " //営業日が新しいものを優先する
			)
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate", "procStat" })
	public List<SeikyuToukeiSummaryTaskDto> selectByCoOfOpenDate(Integer companyCd, Integer officeCd, String startDate, String endDate, String procStat);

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
				"seikyu_toukei_summary_task stst " +
			"WHERE " +
				"stst.company_cd = /*companyCd*/ " +
				"AND stst.office_cd = /*officeCd*/ " +
				"AND stst.open_date = /*openDate*/ " +
				"AND NOT stst.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_ERROR + "'")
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
				"seikyu_toukei_summary_task stst " +
			"WHERE " +
				"stst.company_cd = /*companyCd*/ " +
				"AND stst.office_cd = /*officeCd*/ " +
				"AND stst.open_date = /*openDate*/ " +
				"AND stst.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED + "'")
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
				"seikyu_toukei_summary_task stst " +
			"WHERE " +
				"stst.company_cd = /*companyCd*/ " +
				"AND stst.office_cd = /*officeCd*/ " +
				"AND stst.open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
				"AND stst.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED + "'")
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate" })
	public boolean selectIsExistUnprocessedDataByCoOfOpenDateRange(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 集計中のデータがあるか？
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(1) > 0 " +
			"FROM " +
				"seikyu_toukei_summary_task stst " +
			"WHERE " +
				"stst.proc_stat = '" + HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_PROCESSING + "'" +
				"/*IF companyCd != null*/AND stst.company_cd = /*companyCd*/ /*END*/ " +
				"/*IF officeCd != null*/AND stst.office_cd = /*officeCd*/ /*END*/ " +
				"/*IF startDate != null && endDate != null*/AND stst.open_date BETWEEN /*startDate*/ AND /*endDate*/ /*END*/ "
				)
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate" })
	public boolean selectIsExistProcessing(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 実行済みのデータがあるか？
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql("SELECT " +
			"COUNT(1) > 0 " +
		"FROM " +
			"seikyu_toukei_summary_task stst " +
		"WHERE " +
			"stst.proc_stat = '" + HmConst.SEIKYU_TOUKEI_SUMMARY_PROC_STAT_PROCESSED + "'" +
			"/*IF companyCd != null*/AND stst.company_cd = /*companyCd*/ /*END*/ " +
			"/*IF officeCd != null*/AND stst.office_cd = /*officeCd*/ /*END*/ " +
			"/*IF startDate != null && endDate != null*/AND stst.open_date BETWEEN /*startDate*/ AND /*endDate*/ /*END*/ "
			)
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate" })
	public boolean selectIsExistProcessed(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 一覧を取得、100件まで。
	 * @param 会社コード
	 * @param 店舗コード
	 * @param 対象営業日
	 * @param 処理ステータス
	 * @return 一覧
	 */
	@Sql(
		"SELECT stst.company_cd\r\n" +
		"     , c.co_sya_mei\r\n" +
		"     , stst.office_cd\r\n" +
		"     , o.of_name\r\n" +
		"     , stst.proc_no\r\n" +
		"     , stst.open_date\r\n" +
		"     , stst.proc_stat\r\n" +
		"     , stst.proc_date\r\n" +
		"     , stst.proc_result_msg\r\n" +
		"     , stst.reg_user\r\n" +
		"     , stst.reg_date\r\n" +
		"     , stst.upd_user\r\n" +
		"     , stst.upd_date\r\n" +
		"FROM seikyu_toukei_summary_task stst\r\n" +
		"INNER JOIN company c\r\n" +
		"ON c.company_cd = stst.company_cd\r\n" +
		"INNER JOIN office o\r\n" +
		"ON o.company_cd = stst.company_cd\r\n" +
		"AND o.office_cd = stst.office_cd\r\n" +
		"/*BEGIN*/WHERE\r\n" +
		"/*IF companyCd != null*/stst.company_cd = /*companyCd*/327 /*END*/\r\n" +
		"/*IF officeCd != null*/AND stst.office_cd = /*officeCd*/496 /*END*/\r\n" +
		"/*IF openDate != null*/AND stst.open_date LIKE /*openDate*/'201910%' /*END*/\r\n" +
		"/*IF procStat != null*/AND stst.proc_stat = /*procStat*/'0' /*END*/\r\n" +
		"/*END*/\r\n" +
		"ORDER BY open_date DESC, stst.company_cd, o.of_sort_no, stst.proc_no DESC\r\n" +
		"LIMIT 100;\r\n" +
		"")
	@Arguments({ "companyCd", "officeCd", "openDate", "procStat" })
	public List<SeikyuToukeiSummaryTaskDto> selectList(Integer companyCd, Integer officeCd, String openDate, String procStat);

	/**
	 * @param seikyuToukeiSummaryTaskDto
	 * @return
	 */
	@NoPersistentProperty("procNo")
	public int insert(SeikyuToukeiSummaryTaskDto seikyuToukeiSummaryTaskDto);

	/**
	 * @param seikyuToukeiSummaryTaskDto
	 * @return
	 */
	public int update(SeikyuToukeiSummaryTaskDto seikyuToukeiSummaryTaskDto);

	/**
	 * 処理ステータスが処理中(3)で止まっているレコードを未処理(0)に更新する。
	 * @param procDateStr
	 * @return
	 */
	@Sql(
		"UPDATE seikyu_toukei_summary_task stst1 \r\n" +
		"   SET proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_UNPROCESSED + "' \r\n" +
		"       ,upd_user = 'hmma021CB' \r\n" +
		"       ,upd_date = current_timestamp \r\n" +
		"WHERE stst1.proc_stat = '" + HmConst.SALES_DAILY_SUMMARY_PROC_STAT_PROCESSING + "' \r\n" +
		"AND TO_CHAR(stst1.proc_date, 'YYYYMMDD') < /*procDateStr*/ \r\n" +
		"AND NOT EXISTS ( \r\n" +
		"	SELECT 1 FROM seikyu_toukei_summary_task stst2 \r\n" +
		"	WHERE stst2.proc_stat = '0' \r\n" +
		"	AND stst2.company_cd = stst1.company_cd \r\n" +
		"	AND stst2.office_cd = stst1.office_cd \r\n" +
		"	AND stst2.open_date = stst1.open_date \r\n" +
		") \r\n"
		)
	@Arguments({ "procDateStr" })
	public int updateProcStatCancelProcessing(String procDateStr);

	/**
	 * @param seikyuToukeiSummaryTaskDto
	 * @return
	 */
	public int delete(SeikyuToukeiSummaryTaskDto seikyuToukeiSummaryTaskDto);
}
