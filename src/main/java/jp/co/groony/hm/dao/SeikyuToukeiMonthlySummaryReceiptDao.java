package jp.co.groony.hm.dao;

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
				"AND primary_item_kbn = /*primaryItemKbn*/ " +
				"AND karte_count <> 0 " +
				"AND total_amount <> 0 ")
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
				"AND receipt_kind_id BETWEEN '1' AND '9' " +
				"AND karte_count <> 0 " +
				"AND total_amount <> 0 ")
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
				"AND receipt_kind_id BETWEEN '10' AND '16' " +
				"AND karte_count <> 0 " +
				"AND total_amount <> 0 ")
	@Arguments({ "companyCd", "officeCd", "openDate" ,"primaryItemKbn"})
	public List<SeikyuToukeiMonthlySummaryReceiptDto> selectDailySummaryIryou(Integer companyCd, Integer officeCd, String openDate);

}
