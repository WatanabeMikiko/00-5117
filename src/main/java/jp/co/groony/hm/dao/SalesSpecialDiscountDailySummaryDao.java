/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesSpecialDiscountDailySummaryDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author s.miki
 *
 */
@S2Dao(bean=SalesSpecialDiscountDailySummaryDto.class)
public interface SalesSpecialDiscountDailySummaryDao {

	/**
	 * @return
	 */
	public SalesSpecialDiscountDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param openDateEnd
	 * @return
	 */
	@Sql("select "
			+ "special_discount_id, "
			+ "max(special_discount_name) special_discount_name, "
			+ "sum(special_discount_count) special_discount_count, "
			+ "sum(special_discount_price) special_discount_price "
		+ "from "
			+ "sales_special_discount_daily_summary "
		+ "where  "
			+ "company_cd = /*company_cd*/0 and "
			+ "office_cd = /*office_cd*/0 and "
			+ "open_date >= /*open_date_start*/'00000000' and "
			+ "open_date <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "special_discount_id ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesSpecialDiscountDailySummaryDto> selectById(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql("select " +
	"max(special_discount_name) special_discount_name," +
	"sum(special_discount_count) special_discount_count,"+
	"sum(special_discount_price) special_discount_price "+
	"from sales_special_discount_daily_summary "+
	"where company_cd = /*company_cd*/0 and " +
	"office_cd = /*office_cd*/0 and "+
	"open_date >= /*open_date_start*/'00000000' and "+
	"open_date <= /*open_date_end*/'00000000' "+
	"group by special_discount_id")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesSpecialDiscountDailySummaryDto> selectByIdGoodsSummary(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date", "special_discount_id", "special_discount_range" })
	public SalesSpecialDiscountDailySummaryDto selectByPKey(Integer companyCd, Integer officeCd, String openDate, Integer specialDiscountId, String specialDiscountRange);

	/**
	 * 特定クーポン割引(商品割引) 名称取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT ON (special_discount_id) special_discount_id, special_discount_name " +
			"FROM " +
				"sales_special_discount_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date BETWEEN /*openDateStart*/ AND /*openDateEnd*/ " +
				"AND special_discount_range = '" + HmConst.SPECIAL_DISCOUNT_RANGE_BY_GOODS + "' " +
			"ORDER BY " +
				"special_discount_id ASC, open_date DESC ")
	@Arguments( { "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public List<SpecialDiscountDto> selectSalesGoodsSpecialDiscountName(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * 特定クーポン割引(合計割引) 名称取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT ON (special_discount_id) special_discount_id, special_discount_name " +
			"FROM " +
				"sales_special_discount_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date BETWEEN /*openDateStart*/ AND /*openDateEnd*/ " +
				"AND special_discount_range = '" + HmConst.SPECIAL_DISCOUNT_RANGE_BY_TOTAL + "' " +
			"ORDER BY " +
				"special_discount_id ASC, open_date DESC ")
	@Arguments( { "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public List<SpecialDiscountDto> selectSalesTotalSpecialDiscountName(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * @param salesSpecialDiscountDailySummaryDto
	 * @return
	 */
	public int insert(SalesSpecialDiscountDailySummaryDto salesSpecialDiscountDailySummaryDto);

	/**
	 * @param salesSpecialDiscountDailySummaryDto
	 * @return
	 */
	public int update(SalesSpecialDiscountDailySummaryDto salesSpecialDiscountDailySummaryDto);

	/**
	 * @param salesSpecialDiscountDailySummaryDto
	 * @return
	 */
	public int delete(SalesSpecialDiscountDailySummaryDto salesSpecialDiscountDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_special_discount_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 日別特別割引集計（会計割引）
	 * @param specialDiscountId
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(SUM(CASE WHEN total_sp.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS specialdiscountcount, " +
				"COALESCE(SUM(total_sp.discount),0) AS specialdiscountprice " +
			"FROM " +
				"hmma02103_stask_sales_temp salkey " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sal.sal_special_discount_sales),0) AS discount " +		// 特定クーポン割引金額
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"WHERE " +
					"sal.sal_special_discount_id = /*specialDiscountId*/ " +
					"AND sal.sal_special_discount_sales <> 0 " +
					"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") total_sp " +
			"ON " +
				"total_sp.company_cd = salkey.company_cd " +
				"AND total_sp.office_cd = salkey.office_cd " +
				"AND total_sp.sal_term_id = salkey.sal_term_id " +
				"AND total_sp.sales_no = salkey.sales_no " +
			"WHERE " +
				"salkey.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND salkey.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"")
	@Arguments({"specialDiscountId"})
	public Map<String, Object> selectSalesSpecialDiscountDailySummaryTotal(Integer specialDiscountId);

	/**
	 * 日別特別割引集計（商品割引）
	 * @param specialDiscountId
	 * @return
	 */
	@Sql(	"SELECT " +
				"COALESCE(SUM(CASE WHEN goods_sp.company_cd IS NOT NULL THEN COALESCE(salkey.sal_head_count,0) ELSE 0 END), 0) AS specialdiscountcount, " +
				"COALESCE(SUM(goods_sp.discount),0) AS specialdiscountprice, " +
				"COALESCE(SUM(goods_sp.discount_tech),0) AS specialdiscounttechprice, " +
				"COALESCE(SUM(goods_sp.discount_sell),0) AS specialdiscountstoresellprice, " +
				"COALESCE(SUM(goods_sp.discount_ticket),0) AS specialdiscountticketprice " +
			"FROM " +
				"hmma02103_stask_sales_temp salkey " +
			"LEFT JOIN ( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
					"COALESCE(SUM(sd.sad_special_discount_goods),0) AS discount, " +				// 特定クーポン割引金額
					"COALESCE(SUM(CASE WHEN " +														// 技術割引
						"sd.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
						"AND sd.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"THEN sd.sad_special_discount_goods ELSE 0 END),0) AS discount_tech, " +
					"COALESCE(SUM(CASE WHEN " +														// 店販割引
						"sd.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +				// 売上区分：2(店販)
						"AND sd.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"THEN sd.sad_special_discount_goods ELSE 0 END),0) AS discount_sell, " +
					"COALESCE(SUM(CASE WHEN " +														// チケット割引
						"sd.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
						"AND sd.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
					"THEN sd.sad_special_discount_goods ELSE 0 END),0) AS discount_ticket " +
				"FROM " +
					"hmma02103_stask_sales_temp sal " +
				"INNER JOIN " +
					"hmma02103_stask_sales_details_temp sd " +
				"ON " +
					"sd.company_cd = sal.company_cd " +
					"AND sd.office_cd = sal.office_cd " +
					"AND sd.sad_term_id = sal.sal_term_id " +
					"AND sd.sales_no = sal.sales_no " +
					"AND sd.sad_special_discount_id = /*specialDiscountId*/ " +
					"AND sd.sad_special_discount_goods <> 0 " +
				"WHERE " +
					"sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
					"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"GROUP BY " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") goods_sp " +
			"ON " +
				"goods_sp.company_cd = salkey.company_cd " +
				"AND goods_sp.office_cd = salkey.office_cd " +
				"AND goods_sp.sal_term_id = salkey.sal_term_id " +
				"AND goods_sp.sales_no = salkey.sales_no " +
			"WHERE " +
				"salkey.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND salkey.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"")
	@Arguments({"specialDiscountId"})
	public Map<String, Object> selectSalesSpecialDiscountDailySummaryGoods(Integer specialDiscountId);

}
