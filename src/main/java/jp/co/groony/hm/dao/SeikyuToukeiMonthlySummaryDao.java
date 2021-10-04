package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryDto;

@S2Dao(bean=SeikyuToukeiMonthlySummaryDto.class)
public interface SeikyuToukeiMonthlySummaryDao {

	public SeikyuToukeiMonthlySummaryDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "open_date", "goods_id" })
	public SeikyuToukeiMonthlySummaryDto selectById(Integer companyCd, Integer officeCd, String openDate,
			String goodsId);

	public int insert(SeikyuToukeiMonthlySummaryDto seikyuToukeiMounthlySummaryDto);

	public int update(SeikyuToukeiMonthlySummaryDto seikyuToukeiMounthlySummaryDto);

	public int delete(SeikyuToukeiMonthlySummaryDto seikyuToukeiMounthlySummaryDto);

	/**
	 * 営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_monthly_summary " +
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
				"seikyu_toukei_monthly_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND goods_id = /*goodsId*/ " +
				"AND receipt_kbn = /*receiptKbn*/ ")
	@Arguments({"companyCd", "officeCd", "openDate" , "goodsId", "receiptKbn"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate, String goodsId, String receiptKbn);

	/**
	 * 請求統計表取得(営業日)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"seikyu_toukei_monthly_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND receipt_kbn = /*receiptKbn*/ " +
				"AND karte_count <> 0 " +
				"AND total_amount <> 0 " )
	@Arguments({ "companyCd", "officeCd", "openDate" ,"receiptKbn"})
	public List<SeikyuToukeiMonthlySummaryDto> selectDailySummary(Integer companyCd, Integer officeCd, String openDate,
			String receiptKbn);

	/**
	 * 請求統計月別集計
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql("SELECT " +
			"s.company_cd, " +
			"s.office_cd, " +
			"sd.sad_goods_id AS goods_id, " +
			"sd.sad_goods_name AS goods_name, " +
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
			"AND s.sal_open_date BETWEEN /*openDate*/ AND /*endDate*/  " +
			"AND sd.health_insurance_treatment_kbn = '0' " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " + // 返品伝票区分(購入データ) 返品は除く
			"AND s.sal_company_sales_flag = false  " + // 社販フラグ：false(社販以外)
		"GROUP BY s.company_cd, s.office_cd, sd.sad_goods_id, sd.sad_goods_name, sd.health_insurance_treatment_kbn " )
	@Arguments({ "companyCd", "officeCd", "openDate", "endDate"})
	public List<SeikyuToukeiMonthlySummaryDto> selectSeikyuToukeiSummary(Integer companyCd, Integer officeCd, Timestamp openDate, Timestamp endDate);

	/**
	 * 指定された店舗の日別 総来客数(売上客、チケット利用客の合計で重複除く、社販含まない) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 総来客数
	 */
	@Sql(
		"SELECT COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
		"FROM sales sal " +
		"WHERE sal.company_cd = /*companyCd*/ " +
		"AND sal.office_cd = /*officeCd*/ " +
		"AND sal.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +		// 売上営業日が対象日付
		"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND sal.sal_company_sales_flag = false  " + // 社販フラグ：false(社販以外)
		// 売上客数とコースチケット利用客数が重複しないと
		"AND (EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_details sd " +
			"WHERE sd.company_cd = /*companyCd*/ " +
			"AND sd.office_cd = /*officeCd*/ " +
			"AND sd.company_cd = sal.company_cd " +
			"AND sd.office_cd = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no = sal.sales_no ) " +
		"OR EXISTS ( " +
			"SELECT 1 " +
			"FROM sales_course_tickets_details sctd " +
			"WHERE sctd.company_cd = /*companyCd*/ " +
			"AND sctd.used_office_cd = /*officeCd*/ " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_USED + "' " +	// 利用済み区分：1(利用済み)
			"AND sctd.company_cd = sal.company_cd " +
			"AND sctd.used_office_cd = sal.office_cd " +				// 利用した店舗コード
			"AND sctd.used_term_id = sal.sal_term_id " +				// 利用した端末ID
			"AND sctd.used_sales_no = sal.sales_no )) "					// 利用したレシート番号
	)
	@Arguments( { "companyCd", "officeCd", "startDate", "endDate" })
	public Long selectTotalHeadCountMonth( Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate );

}
