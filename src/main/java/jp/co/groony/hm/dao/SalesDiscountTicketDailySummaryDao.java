/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.SalesDiscountTicketDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author t.mukaiyama
 *
 */
@S2Dao(bean=SalesDiscountTicketDailySummaryDto.class)
public interface SalesDiscountTicketDailySummaryDao {

	/**
	 * @return
	 */
	public SalesDiscountTicketDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param openDateEnd
	 * @return
	 */
	@Sql("select "
			+ "discount_ticket_id, "
			+ "max(discount_ticket_title) discount_ticket_title, "
			+ "sum(discount_ticket_count) discount_ticket_count, "
			+ "sum(discount_ticket_price) discount_ticket_price "
		+ "from "
			+ "sales_discount_ticket_daily_summary "
		+ "where  "
			+ "company_cd  = /*company_cd*/0 and "
			+ "office_cd   = /*office_cd*/0 and "
			+ "open_date  >= /*open_date_start*/'00000000' and "
			+ "open_date  <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "discount_ticket_id ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesDiscountTicketDailySummaryDto> selectById(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd);

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql("select "
			+ "max(discount_ticket_title) discount_ticket_title, "
			+ "sum(discount_ticket_count) discount_ticket_count, "
			+ "sum(discount_ticket_price) discount_ticket_price "
		+ "from "
			+ "sales_discount_ticket_daily_summary "
		+ "where  "
			+ "company_cd  = /*company_cd*/0 and "
			+ "office_cd   = /*office_cd*/0 and "
			+ "open_date  >= /*open_date_start*/'00000000' and "
			+ "open_date  <= /*open_date_end*/'00000000' "
		+ "group by "
			+ "discount_ticket_id ")
	@Arguments({ "company_cd", "office_cd", "open_date_start", "open_date_end" })
	public List<SalesDiscountTicketDailySummaryDto> selectByIdGoodsSummary(Integer companyCd, Integer officeCd,
			String openDateStart, String openDateEnd);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @param discountTicketId
	 * @param discountTicketSyu
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date", "discount_ticket_id", "discount_ticket_syu" })
	public SalesDiscountTicketDailySummaryDto selectByPKey(Integer companyCd, Integer officeCd, String openDate, Integer discountTicketId, String discountTicketSyu);

	/**
	 * 割引券割引(商品割引) 名称取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT ON (discount_ticket_id) discount_ticket_id, discount_ticket_title " +
			"FROM " +
				"sales_discount_ticket_daily_summary " +
			"WHERE " +
				"company_cd           = /*companyCd*/ " +
			"AND " +
				"office_cd            = /*officeCd*/ " +
			"AND " +
				"open_date      BETWEEN /*openDateStart*/ AND /*openDateEnd*/ " +
			"AND " +
				"discount_ticket_syu  = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +
			"ORDER BY " +
				"discount_ticket_id ASC, open_date DESC ")
	@Arguments( { "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public List<DiscountTicketDto> selectSalesGoodsDiscountTicketTitle(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * 割引券割引(合計割引) 名称取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql(	"SELECT " +
				"DISTINCT ON (discount_ticket_id) discount_ticket_id, discount_ticket_title " +
			"FROM " +
				"sales_discount_ticket_daily_summary " +
			"WHERE " +
				"company_cd      = /*companyCd*/ " +
			"AND " +
				"office_cd       = /*officeCd*/ " +
			"AND " +
				"open_date BETWEEN /*openDateStart*/ AND /*openDateEnd*/ " +
			"AND " +
				"discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " +
			"ORDER BY " +
				"discount_ticket_id ASC, open_date DESC ")
	@Arguments( { "companyCd", "officeCd", "openDateStart", "openDateEnd" })
	public List<DiscountTicketDto> selectSalesTotalDiscountTicketTitle(Integer companyCd, Integer officeCd, String openDateStart, String openDateEnd);

	/**
	 * @param salesDiscountTicketDailySummaryDto
	 * @return
	 */
	public int insert(SalesDiscountTicketDailySummaryDto salesDiscountTicketDailySummaryDto);

	/**
	 * @param salesDiscountTicketDailySummaryDto
	 * @return
	 */
	public int update(SalesDiscountTicketDailySummaryDto salesDiscountTicketDailySummaryDto);

	/**
	 * @param salesDiscountTicketDailySummaryDto
	 * @return
	 */
	public int delete(SalesDiscountTicketDailySummaryDto salesDiscountTicketDailySummaryDto);

	/**
	 * 会社コード、オフィスコード、営業日で削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql("DELETE " +
		"FROM " +
			"sales_discount_ticket_daily_summary " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
		"AND " +
			"office_cd  = /*officeCd*/ " +
		"AND " +
			"open_date  = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteByCompanyCdOfficeCdOpenDate(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 日別割引券集計（会計割引）
	 * @param discountTicketId
	 * @return
	 */
	@Sql("SELECT " +
		"COALESCE(SUM(salkey.sal_head_count),0)   AS discount_ticket_count, " +
		"COALESCE(SUM(pdt.discount_ticket_all),0) AS discount_ticket_price " +
		"FROM " +
		"  hmma02103_stask_sales_temp salkey " +
		"LEFT JOIN ( " +

		// 売上明細が存在する売上キーを抽出
		"SELECT " +
		"  sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		"FROM " +
		"  hmma02103_stask_sales_temp sal " +
		"WHERE " +
		"    sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND sal.sal_company_sales_flag = false " +          						// 社販フラグ：false(社販以外)
		"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") total_dt " +
		"ON " +
		"    salkey.company_cd  = total_dt.company_cd  " +
		"AND " +
			"salkey.office_cd   = total_dt.office_cd " +
		"AND " +
			"salkey.sal_term_id = total_dt.sal_term_id " +
		"AND " +
			"salkey.sales_no    = total_dt.sales_no " +

		"INNER JOIN p_discount_ticket pdt ON ( " +
			"total_dt.company_cd    = pdt.company_cd  " +
		"AND " +
			"total_dt.office_cd     = pdt.office_cd " +
		"AND " +
			"total_dt.sal_term_id   = pdt.term_id " +
		"AND " +
			"total_dt.sales_no      = pdt.sales_no " +
		"AND " +
			"pdt.sales_details_no   = 0 " +
		"AND " +
			"pdt.discount_ticket_id = /*discountTicketId*/ " +
		") "
		)

	@Arguments({"discountTicketId"})
	public Map<String, Object> selectSalesDiscountTicketDailySummaryTotal(Integer discountTicketId);

	/**
	 * 日別割引券集計（商品割引）
	 * @param discountTicketId
	 * @return
	 */
	@Sql(
			"SELECT " +
			"	COALESCE(SUM(Q1.sal_head_count),0) AS discount_ticket_count, " +
			"	COALESCE(SUM(Q1.discount_ticket_all),0) AS discount_ticket_price, " + // 割引券割引金額
			// 技術割引
			"	COALESCE(SUM(CASE WHEN " +
			"			Q1.sad_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"			AND Q1.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"			THEN Q1.discount_ticket_all ELSE 0 END),0) AS discount_ticket_tech_price, " +
			// 店販割引
			"	COALESCE(SUM(CASE WHEN " +
			"			Q1.sad_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"			AND Q1.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"			THEN Q1.discount_ticket_all ELSE 0 END),0) AS discount_ticket_storesell_price, " +
			// チケット割引
			"	COALESCE(SUM(CASE WHEN " +
			"			Q1.sad_sales_kbn       = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"			AND Q1.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"			THEN Q1.discount_ticket_all ELSE 0 END),0) AS discount_ticket_ticket_price " +
			"FROM " +
			"( " +
			"SELECT DISTINCT " +
			"	sal.company_cd, " +
			"	sal.office_cd, " +
			"	sal.sal_term_id, " +
			"	sal.sales_no, " +
			"	sal.sal_head_count, " +
			"	sd.sad_sales_kbn, " +
			"	sd.sad_ticket_kbn, " +
			"	pdt.discount_ticket_id, " +
			"	pdt.discount_ticket_no, " +
			"	pdt.discount_ticket_all " +
			"FROM " +
			"	hmma02103_stask_sales_temp sal " +
			"INNER JOIN " +
			"	hmma02103_stask_sales_details_temp sd " +
			"ON " +
			"	 sd.company_cd  = sal.company_cd " +
			"AND sd.office_cd   = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no    = sal.sales_no " +

			"INNER JOIN " +
			"	p_discount_ticket pdt " +
			"ON " +
			"	sd.company_cd          = pdt.company_cd " +
			"AND " +
			"	sd.office_cd           = pdt.office_cd " +
			"AND " +
			"	sd.sad_term_id         = pdt.term_id " +
			"AND " +
			"	sd.sales_no            = pdt.sales_no " +
			"AND " +
			"	sd.sales_details_no    = pdt.sales_details_no " +
			"AND " +
			"	pdt.discount_ticket_id  = /*discountTicketId*/ " +
			"AND " +
			"	pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +  // 割引種別：商品

			"WHERE " +
			"	    sal.sal_company_sales_flag = false " + 								// 社販フラグ：false(社販以外)
			"	AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			") Q1 "
			)
	@Arguments({"discountTicketId"})
	public Map<String, Object> selectSalesDiscountTicketDailySummaryGoods(Integer discountTicketId);

}
