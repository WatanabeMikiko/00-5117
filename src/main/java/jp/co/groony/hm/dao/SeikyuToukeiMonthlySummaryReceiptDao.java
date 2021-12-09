package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeikyuToukeiMonthlySummaryReceiptDto;

/**
 * 請求統計月別集計レセコンDao
 * @param SeikyuToukeiMonthlySummaryReceiptDto
 * @return
 */
@S2Dao(bean=SeikyuToukeiMonthlySummaryReceiptDto.class)
public interface SeikyuToukeiMonthlySummaryReceiptDao {

	public SeikyuToukeiMonthlySummaryReceiptDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "open_date", "receipt_kind_id", "primary_item_kbn" })
	public SeikyuToukeiMonthlySummaryReceiptDto selectById(Integer companyCd, Integer officeCd, String openDate,
			Integer receiptKindId, String primaryItemKbn);

	public int insert(SeikyuToukeiMonthlySummaryReceiptDto seikyuToukeiTotalMounthlySummaryDto);

	public int update(SeikyuToukeiMonthlySummaryReceiptDto seikyuToukeiTotalMounthlySummaryDto);

	public int delete(SeikyuToukeiMonthlySummaryReceiptDto seikyuToukeiTotalMounthlySummaryDto);

	/**
	 * 営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_monthly_summary_receipt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " )
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByOpenDate(Integer companyCd ,Integer officeCd ,String openDate);

	/**
	 * 削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_monthly_summary_receipt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND receipt_kind_id = /*receiptKindId*/ " +
				"AND primary_item_kbn = /*primaryItemKbn*/ ")
	@Arguments({"companyCd", "officeCd", "openDate" , "receiptKindId", "primaryItemKbn"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate, Integer receiptKindId, String primaryItemKbn);

	/**
	 * 請求統計表取得(営業日)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"seikyu_toukei_monthly_summary_receipt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND primary_item_kbn = /*primaryItemKbn*/ ")
	@Arguments({ "companyCd", "officeCd", "openDate" , "primaryItemKbn"})
	public List<SeikyuToukeiMonthlySummaryReceiptDto> selectDailySummary(Integer companyCd, Integer officeCd, String openDate, String primaryItemKbn);

	/**
	 * 請求統計表取得(健康保険)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"seikyu_toukei_monthly_summary_receipt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND primary_item_kbn = '" + HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM + "' " +
				"AND receipt_kind_id BETWEEN '1' AND '9' ")
	@Arguments({ "companyCd", "officeCd", "openDate" ,"primaryItemKbn"})
	public List<SeikyuToukeiMonthlySummaryReceiptDto> selectDailySummaryKehkou(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 請求統計表取得(医療助成)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"seikyu_toukei_monthly_summary_receipt " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND primary_item_kbn = '" + HmConst.SEIKYU_TOUKEI_SUMMARY_SUB_ITEM + "' " +
				"AND receipt_kind_id BETWEEN '10' AND '16' ")
	@Arguments({ "companyCd", "officeCd", "openDate" ,"primaryItemKbn"})
	public List<SeikyuToukeiMonthlySummaryReceiptDto> selectDailySummaryIryou(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 窓口負担額(POS会計)の取得
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"SUM(sd.sad_sale_proceeds) " +
			"FROM " +
				"sales s " +
			"LEFT JOIN  " +
				"sales_details sd " +
			"ON " +
				"s.company_cd = sd.company_cd " +
				"AND s.office_cd = sd.office_cd " +
				"AND s.sal_term_id = sd.sad_term_id " +
				"AND s.sales_no = sd.sales_no " +
			"WHERE " +
				"s.company_cd = /*companyCd*/ " +
				"AND s.office_cd = /*officeCd*/ " +
				"AND s.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/  " +
				"AND sd.health_insurance_treatment_kbn = '1' " +
				"AND s.sal_company_sales_flag = false " +
				"AND s.sal_returned_resheet_no = 0 " +
				"AND NOT EXISTS ( " +
					"SELECT  " +
						"return_s.* " +
					"FROM  " +
						"sales ss " +
					"JOIN  " +
						"sales return_s " +
					"ON " +
					  	"ss.company_cd = return_s.company_cd " +
					  	"AND ss.office_cd = return_s.sal_returned_office_cd " +
					  	"AND ss.sal_term_id = return_s.sal_returned_term_id " +
					  	"AND ss.sales_no = return_s.sal_returned_resheet_no " +
					"WHERE  " +
						"ss.company_cd = /*companyCd*/ " +
						"AND ss.office_cd = /*officeCd*/ " +
						"AND ss.sal_open_date BETWEEN /*startDate*/ AND /*endDate*/ " +
						"AND ss.sales_no = s.sales_no " +
				") " +
			"GROUP BY  s.company_cd, s.office_cd"
				)
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate"})
	public Integer selectCopaymentAmountPos(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

}
