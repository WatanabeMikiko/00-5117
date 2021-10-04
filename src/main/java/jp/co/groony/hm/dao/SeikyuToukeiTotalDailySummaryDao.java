package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeikyuToukeiTotalDailySummaryDto;

/**
 * 請求統計（合計）日別集計Dao
 * @param seikyuToukeiTotalDailySummaryDto
 * @return
 */
@S2Dao(bean=SeikyuToukeiTotalDailySummaryDto.class)
public interface SeikyuToukeiTotalDailySummaryDao {

	public SeikyuToukeiTotalDailySummaryDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "open_date", "total_item_id" })
	public SeikyuToukeiTotalDailySummaryDto selectById(Integer companyCd, Integer officeCd, String openDate,
			String totalItemId);

	public int insert(SeikyuToukeiTotalDailySummaryDto seikyuToukeiTotalDailySummaryDto);

	public int update(SeikyuToukeiTotalDailySummaryDto seikyuToukeiTotalDailySummaryDto);

	public int delete(SeikyuToukeiTotalDailySummaryDto seikyuToukeiTotalDailySummaryDto);

	/**
	 * 営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_total_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND receipt_kbn = /*receiptKbn*/ ")
	@Arguments({"companyCd", "officeCd", "openDate" ,"receiptKbn"})
	public int deleteByOpenDate(Integer companyCd ,Integer officeCd ,String openDate, String receiptKbn);

	/**
	 * 削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_total_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND total_item_id = /*totalItemId*/ " +
				"AND receipt_kbn = /*receiptKbn*/ ")
	@Arguments({"companyCd", "officeCd", "openDate" ,"totalItemId", "receiptKbn"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate, String totalItemId, String receiptKbn);

	/**
	 * 請求統計表取得(営業日)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"seikyu_toukei_total_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND receipt_kbn = /*receiptKbn*/ " +
				"AND karte_count <> 0 " +
				"AND total_amount <> 0 ")
	@Arguments({ "companyCd", "officeCd", "openDate" ,"receiptKbn"})
	public List<SeikyuToukeiTotalDailySummaryDto> selectDailySummary(Integer companyCd, Integer officeCd, String openDate, String receiptKbn);

	/**
	 * 請求統計（合計）日別集計
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql("SELECT " +
			"s.company_cd, " +
			"s.office_cd, " +
			"sd.health_insurance_treatment_kbn AS receipt_kbn, " +
			"count(distinct s.sal_kaiin_no) AS karte_count, " +
			"COALESCE(SUM(s.sal_head_count),0) AS visit_count, " +
			"SUM(sd.sad_sale_proceeds) AS total_amount " +
		"FROM sales s  " +
		"LEFT JOIN sales_details sd  " +
		"ON  s.company_cd = sd.company_cd " +
			"AND s.office_cd = sd.office_cd " +
			"AND s.sal_term_id = sd.sad_term_id  " +
			"AND s.sales_no = sd.sales_no   " +
		"WHERE " +
			"s.company_cd = /*companyCd*/  " +
			"AND s.office_cd = /*officeCd*/  " +
			"AND s.sal_open_date = /*openDate*/ " +
			"AND sd.health_insurance_treatment_kbn = '0' " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " + // 返品伝票区分(購入データ) 返品は除く
			"AND s.sal_company_sales_flag = false  " + // 社販フラグ：false(社販以外)
		"GROUP BY s.company_cd, s.office_cd, sd.health_insurance_treatment_kbn "  )
	@Arguments({ "companyCd", "officeCd", "openDate"})
	public List<SeikyuToukeiTotalDailySummaryDto> selectSeikyuToukeiTotalSummary(Integer companyCd, Integer officeCd, Timestamp openDate);
}
