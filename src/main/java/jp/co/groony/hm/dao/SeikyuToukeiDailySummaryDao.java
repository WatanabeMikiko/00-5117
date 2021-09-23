package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeikyuToukeiDailySummaryDto;

/**
 * 請求統計日別集計Dao
 * @param SeikyuToukeiDailySummaryDto
 * @return
 */
@S2Dao(bean=SeikyuToukeiDailySummaryDto.class)
public interface SeikyuToukeiDailySummaryDao {

	public SeikyuToukeiDailySummaryDto[] selectAll();

	@Arguments({ "company_cd", "office_cd", "open_date", "goods_id" })
	public SeikyuToukeiDailySummaryDto selectById(Integer companyCd, Integer officeCd, String openDate, String goodsId);

	public int insert(SeikyuToukeiDailySummaryDto seikyuToukeiDailySummaryDto);

	public int update(SeikyuToukeiDailySummaryDto seikyuToukeiDailySummaryDto);

	public int delete(SeikyuToukeiDailySummaryDto seikyuToukeiDailySummaryDto);

	/**
	 * 営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"seikyu_toukei_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND receipt_kbn = /*receiptKbn*/ ")
	@Arguments({"companyCd", "officeCd", "openDate" ,"receiptKbn"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate, String receiptKbn);

	/**
	 * 請求統計表取得(営業日)
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"seikyu_toukei_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ " +
				"AND receipt_kbn = /*receiptKbn*/ " )
	@Arguments({ "companyCd", "officeCd", "openDate" ,"receiptKbn"})
	public List<SeikyuToukeiDailySummaryDto> selectDailySummary(Integer companyCd, Integer officeCd, String openDate,
			String receiptKbn);

	/**
	 * 請求統計日別集計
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
			"AND s.sal_open_date = /*openDate*/ " +
			"AND sd.health_insurance_treatment_kbn = '0' " +
			"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "'	 " + // 返品伝票区分(購入データ) 返品は除く
			"AND s.sal_company_sales_flag = false  " + // 社販フラグ：false(社販以外)
		"GROUP BY s.company_cd, s.office_cd, sd.sad_goods_id, sd.sad_goods_name, sd.health_insurance_treatment_kbn " )
	@Arguments({ "companyCd", "officeCd", "openDate"})
	public List<SeikyuToukeiDailySummaryDto> selectSeikyuToukeiSummary(Integer companyCd, Integer officeCd, Timestamp openDate);

}
