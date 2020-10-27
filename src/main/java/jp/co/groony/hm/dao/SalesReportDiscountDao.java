/**
 * 店舗、担当ごと割引帳票
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DiscountTicketDto;
import jp.co.groony.hm.dto.SalesReportDiscountDto;
import jp.co.groony.hm.dto.SalesReportDiscountGoodsDto;
//** muka **
import jp.co.groony.hm.dto.SalesReportDiscountTicketGoodsDto;
import jp.co.groony.hm.dto.SalesReportDiscountTicketTotalDto;
import jp.co.groony.hm.dto.SalesReportDiscountTotalDto;
import jp.co.groony.hm.dto.SpecialDiscountDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗、担当ごと割引帳票 Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportDiscountDto.class)
public interface SalesReportDiscountDao {

	/**
	 * 指定された店舗の日別 割引 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @return 割引金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(saldata.discount_all),0) AS discount_all " +					// 総割引
			",COALESCE(SUM(saldata.head_count),0) AS total_head " +						// 総割引客数
			",COALESCE(SUM(sd_discount_tech.discount_tech),0) AS discount_tech " +		// 一般割引 技術割引
			",COALESCE(SUM(sd_discount_sell.discount_sell),0) AS discount_sell " +		// 一般割引 店販割引
			",COALESCE(SUM(sd_discount_ticket.discount_ticket),0) AS discount_ticket " +	// 一般割引 チケット割引
			",COALESCE(SUM(saltotal.discount_total),0) AS discount_total " +				// 一般割引 合計割引
			",COALESCE(SUM(sd_discount_coupon_tech.discount_coupon_tech),0) AS discount_coupon_tech " +		// POSクーポン割引 技術割引
			",COALESCE(SUM(sd_discount_coupon_sell.discount_coupon_sell),0) AS discount_coupon_sell " +		// POSクーポン割引 店販割引
			",COALESCE(SUM(sd_discount_coupon_ticket.discount_coupon_ticket),0) AS discount_coupon_ticket " +	// POSクーポン割引 チケット割引
			",COALESCE(SUM(saltotal.coupon_total),0) AS coupon_total " +					// POSクーポン割引 合計割引
			",COALESCE(SUM(saltotal.use_point),0) AS use_point " +						// ポイント割引 合計割引
			",COALESCE(SUM(sd_discount_company.discount_company),0) AS discount_company " +		// 社販割引
			",COALESCE(SUM(sd_discount_kokyaku_mileage.discount_kokyaku_mileage),0) AS discount_kokyaku_mileage " + 	// マイレージ割引
		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"hmma02103_stask_sales_temp sal " +

			// 売上明細が存在すること
			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +		// 指定日付ごとに検索を行う

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			// 売上出力項目取得(社販含む)
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_discount_all),0) AS discount_all " +		// 総割引
				",COALESCE(SUM(sal.sal_head_count),0) AS head_count " +			// 来店人数
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_open_date = /*date*/ " +
				"AND sal.sal_discount_all <> 0 " +	// 割引額が 0 以外
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") saldata " +
			"ON saldata.company_cd = salkey.company_cd " +
			"AND saldata.office_cd = salkey.office_cd " +
			"AND saldata.sal_term_id = salkey.sal_term_id " +
			"AND saldata.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 売上出力項目取得(社販除く)
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_discount),0) + COALESCE(SUM(sal.sal_discount_goods),0) AS discount_total " +		// 一般割引 割引額(合計割引額 + 商品割引額)
				",COALESCE(SUM(sal.sal_discount_coupon),0) AS coupon_total " +	// POSクーポン割引 合計割引
				",-1 * COALESCE(SUM(sal.sal_use_point),0) AS use_point " +		// ポイント割引 合計割引
			"FROM " +
				"hmma02103_stask_sales_temp sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +		// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +

		") saltotal " +
			"ON saltotal.company_cd = salkey.company_cd " +
			"AND saltotal.office_cd = salkey.office_cd " +
			"AND saltotal.sal_term_id = salkey.sal_term_id " +
			"AND saltotal.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 一般割引 技術割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_discount), 0) AS discount_tech " +	// 割引額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_tech " +
			"ON sd_discount_tech.company_cd = salkey.company_cd " +
			"AND sd_discount_tech.office_cd = salkey.office_cd " +
			"AND sd_discount_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 一般割引 店販割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_discount), 0) AS discount_sell " +		// 割引額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_sell " +
			"ON sd_discount_sell.company_cd = salkey.company_cd " +
			"AND sd_discount_sell.office_cd = salkey.office_cd " +
			"AND sd_discount_sell.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_sell.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 一般割引 チケット割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_discount), 0) AS discount_ticket " +		// 割引額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_ticket " +
			"ON sd_discount_ticket.company_cd = salkey.company_cd " +
			"AND sd_discount_ticket.office_cd = salkey.office_cd " +
			"AND sd_discount_ticket.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_ticket.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// POSクーポン割引 技術割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_discount_coupon), 0) AS discount_coupon_tech " +		// 割引額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_coupon_tech " +
			"ON sd_discount_coupon_tech.company_cd = salkey.company_cd " +
			"AND sd_discount_coupon_tech.office_cd = salkey.office_cd " +
			"AND sd_discount_coupon_tech.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_coupon_tech.sales_no = salkey.sales_no "+

		"LEFT JOIN " +
		"( " +
			// POSクーポン割引 店販割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_discount_coupon), 0) AS discount_coupon_sell " +		// 割引額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
				"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_coupon_sell " +
			"ON sd_discount_coupon_sell.company_cd = salkey.company_cd " +
			"AND sd_discount_coupon_sell.office_cd = salkey.office_cd " +
			"AND sd_discount_coupon_sell.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_coupon_sell.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// POSクーポン割引 チケット割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sad.sad_discount_coupon), 0) AS discount_coupon_ticket " +		// 割引額
			"FROM " +
				"hmma02103_stask_sales_temp sa " +

			"INNER JOIN hmma02103_stask_sales_details_temp sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
				"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_coupon_ticket " +
			"ON sd_discount_coupon_ticket.company_cd = salkey.company_cd " +
			"AND sd_discount_coupon_ticket.office_cd = salkey.office_cd " +
			"AND sd_discount_coupon_ticket.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_coupon_ticket.sales_no = salkey.sales_no " +

		"LEFT JOIN " +
		"( " +
			// 社販割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				", COALESCE(SUM(sa.sal_discount_all), 0) AS discount_company " +		// 社販割引
			"FROM " +
				"hmma02103_stask_sales_temp sa " +
			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = true " +		// 社販フラグ：true(社販)
				"AND sa.sal_open_date = /*date*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sd_discount_company " +
			"ON sd_discount_company.company_cd = salkey.company_cd " +
			"AND sd_discount_company.office_cd = salkey.office_cd " +
			"AND sd_discount_company.sal_term_id = salkey.sal_term_id " +
			"AND sd_discount_company.sales_no = salkey.sales_no " +
		"LEFT JOIN " +
			"( " +
				// マイレージ割引
				"SELECT " +
					"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
					", COALESCE(SUM(sa.sal_discount_km), 0) AS discount_kokyaku_mileage " +		// マイレージ割引
				"FROM " +
					"hmma02103_stask_sales_temp sa " +
				"WHERE " +
					"sa.company_cd = /*companyCd*/ " +
					"AND sa.office_cd = /*officeCd*/ " +
					"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
					"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販でない)
					"AND sa.sal_open_date = /*date*/ " +

				"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			") sd_discount_kokyaku_mileage " +
				"ON sd_discount_kokyaku_mileage.company_cd = salkey.company_cd " +
				"AND sd_discount_kokyaku_mileage.office_cd = salkey.office_cd " +
				"AND sd_discount_kokyaku_mileage.sal_term_id = salkey.sal_term_id " +
				"AND sd_discount_kokyaku_mileage.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date" })
	public SalesReportDiscountDto selectSalesDiscountDays( Integer companyCd, Integer officeCd, Timestamp date );


	/**
	 * 指定された店舗の月別 特定クーポン割引(商品割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 特定クーポン割引ID と 特定クーポン割引名称
	 */
	@Sql(
		"SELECT " +
			"spd.special_discount_id, spd.special_discount_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd AS company_cd, sad.sad_special_discount_id AS special_discount_id " +

			"FROM " +
				"sales sa " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sa.company_cd " +
				"AND sad.sales_no = sa.sales_no " +
				"AND sad.office_cd = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +
				"AND sad.sad_special_discount_id IS NOT NULL " +		// 特定クーポン割引ID

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date >= /*startMonth*/ " +
				"AND sa.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sa.company_cd, sad.sad_special_discount_id " +
		") spid " +

		"INNER JOIN special_discount spd " +
			"ON spd.company_cd = spid.company_cd " +
			"AND spd.special_discount_id = spid.special_discount_id " +
			"AND spd.special_discount_range = '" + HmConst.SPECIAL_DISCOUNT_RANGE_BY_GOODS + "' " +		// 特定クーポン割引範囲：2(商品ごと支払い金額から割引)

		"ORDER BY spd.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<SpecialDiscountDto> selectSalesGoodsSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 特定クーポン割引(商品割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引(商品割引)金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sd_sp_discount_tech.sp_discount_tech),0) AS sp_discount_tech " +		// 特定クーポン割引 技術割引
			",COALESCE(SUM(sd_sp_discount_sell.sp_discount_sell),0) AS sp_discount_sell " +		// 特定クーポン割引 店販割引
			",COALESCE(SUM(sd_sp_discount_ticket.sp_discount_ticket),0) AS sp_discount_ticket " +	// 特定クーポン割引 チケット割引

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.sad_special_discount_id IS NOT NULL " +		// 特定クーポン割引ID

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う

		"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
	") salkey " +

	"LEFT JOIN " +
	"( " +
		// 特定クーポン割引 技術割引
		"SELECT " +
			"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			",COALESCE(SUM(sad.sad_special_discount_goods), 0) AS sp_discount_tech " +	// 割引額
		"FROM " +
			"sales sa " +

		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sa.company_cd " +
			"AND sad.sales_no = sa.sales_no " +
			"AND sad.office_cd = sa.office_cd " +
			"AND sad.sad_term_id = sa.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"AND sad.sad_special_discount_id = /*sadSpecialDiscountId*/ " +		// 特定クーポン割引ID

		"WHERE " +
			"sa.company_cd = /*companyCd*/ " +
			"AND sa.office_cd = /*officeCd*/ " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う

		"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
	") sd_sp_discount_tech " +
		"ON sd_sp_discount_tech.company_cd = salkey.company_cd " +
		"AND sd_sp_discount_tech.office_cd = salkey.office_cd " +
		"AND sd_sp_discount_tech.sal_term_id = salkey.sal_term_id " +
		"AND sd_sp_discount_tech.sales_no = salkey.sales_no " +

	"LEFT JOIN " +
	"( " +
		// 特定クーポン割引 店販割引
		"SELECT " +
			"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			",COALESCE(SUM(sad.sad_special_discount_goods), 0) AS sp_discount_sell " +	// 割引額
		"FROM " +
			"sales sa " +

		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sa.company_cd " +
			"AND sad.sales_no = sa.sales_no " +
			"AND sad.office_cd = sa.office_cd " +
			"AND sad.sad_term_id = sa.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"AND sad.sad_special_discount_id = /*sadSpecialDiscountId*/ " +		// 特定クーポン割引ID

		"WHERE " +
			"sa.company_cd = /*companyCd*/ " +
			"AND sa.office_cd = /*officeCd*/ " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う

		"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
	") sd_sp_discount_sell " +
		"ON sd_sp_discount_sell.company_cd = salkey.company_cd " +
		"AND sd_sp_discount_sell.office_cd = salkey.office_cd " +
		"AND sd_sp_discount_sell.sal_term_id = salkey.sal_term_id " +
		"AND sd_sp_discount_sell.sales_no = salkey.sales_no " +

	"LEFT JOIN " +
	"( " +
		// 特定クーポン割引 チケット割引
		"SELECT " +
			"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
			",COALESCE(SUM(sad.sad_special_discount_goods), 0) AS sp_discount_ticket " + 		// 割引額
		"FROM " +
			"sales sa " +

		"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sa.company_cd " +
			"AND sad.sales_no = sa.sales_no " +
			"AND sad.office_cd = sa.office_cd " +
			"AND sad.sad_term_id = sa.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"AND sad.sad_special_discount_id = /*sadSpecialDiscountId*/ " +		// 特定クーポン割引ID

		"WHERE " +
			"sa.company_cd = /*companyCd*/ " +
			"AND sa.office_cd = /*officeCd*/ " +
			"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
			"AND sa.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う

		"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
	") sd_sp_discount_ticket "+
		"ON sd_sp_discount_ticket.company_cd = salkey.company_cd " +
		"AND sd_sp_discount_ticket.office_cd = salkey.office_cd " +
		"AND sd_sp_discount_ticket.sal_term_id = salkey.sal_term_id " +
		"AND sd_sp_discount_ticket.sales_no = salkey.sales_no "

	)
	@Arguments( { "companyCd", "officeCd", "date", "sadSpecialDiscountId" })
	public SalesReportDiscountGoodsDto selectSalesGoodsSpecialDiscountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer sadSpecialDiscountId );


	/**
	 * 指定された店舗の月別 特定クーポン割引(合計割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 特定クーポン割引ID と 特定クーポン割引名称
	 */
	@Sql(
		"SELECT " +
			"spd.special_discount_id, spd.special_discount_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd AS company_cd, sa.sal_special_discount_id AS special_discount_id " +

			"FROM " +
				"sales sa " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date >= /*startMonth*/ " +
				"AND sa.sal_open_date <= /*endMonth*/ " +

				"GROUP BY sa.company_cd, sa.sal_special_discount_id " +
		") spid " +

		"INNER JOIN special_discount spd " +
			"ON spd.company_cd = spid.company_cd " +
			"AND spd.special_discount_id = spid.special_discount_id " +
			"AND spd.special_discount_range = '" + HmConst.SPECIAL_DISCOUNT_RANGE_BY_TOTAL + "' " +		// 特定クーポン割引範囲：1(合計支払い金額から割引)

		"ORDER BY spd.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<SpecialDiscountDto> selectSalesTotalSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 特定クーポン割引(合計割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return 特定クーポン割引(合計割引)金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sa_sp_discount.sp_discount),0) AS sp_discount " +		// 特定クーポン割引 合計割引

		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN " +
		"( " +
			// 特定クーポン割引 技術割引
			"SELECT " +
				"sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
				",COALESCE(SUM(sa.sal_special_discount_sales), 0) AS sp_discount " +		// 割引額
			"FROM " +
				"sales sa " +

			"WHERE " +
				"sa.company_cd = /*companyCd*/ " +
				"AND sa.office_cd = /*officeCd*/ " +
				"AND sa.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date = /*date*/ " +	// 指定日付ごとに検索を行う
				"AND sa.sal_special_discount_id = /*salSpecialDiscountId*/ " +

			"GROUP BY sa.company_cd, sa.office_cd, sa.sal_term_id, sa.sales_no " +
		") sa_sp_discount " +
		"ON sa_sp_discount.company_cd = salkey.company_cd " +
		"AND sa_sp_discount.office_cd = salkey.office_cd " +
		"AND sa_sp_discount.sal_term_id = salkey.sal_term_id " +
		"AND sa_sp_discount.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "salSpecialDiscountId" })
	public SalesReportDiscountTotalDto selectSalesTotalSpecialDiscountDays( Integer companyCd, Integer officeCd, Timestamp date, Integer salSpecialDiscountId  );



	/**
	 * 指定された担当の日別 割引 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @return 割引金額
	 */
	@Sql(
		"WITH sal AS ( \r\n" + 
		"	SELECT * FROM sales \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' \r\n" +	// 返品伝票区分(購入データ) 返品は除く
		"	AND sal_company_sales_flag = false \r\n" +							// 社販フラグ：false(社販以外)
		"	AND sal_open_date = /*date*/ \r\n" + 
		"), staf AS ( \r\n" + 
		"	SELECT * FROM sales_staff \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND ha_user_id = /*haUserId*/ \r\n" + 
		") \r\n" +
		"SELECT " +
			"COALESCE(SUM(saltotal.discount_all),0) AS discount_all " +												// 総割引
			",COALESCE(SUM(saldata.head_count),0) AS total_head  " +												// 総来客数
			",COALESCE(SUM(sd_discount_tech.discount_tech),0) AS discount_tech " +									// 一般割引 技術割引
			",COALESCE(SUM(sd_discount_sell.discount_sell),0) AS discount_sell " +									// 一般割引 店販割引
			",COALESCE(SUM(sd_discount_ticket.discount_ticket),0) AS discount_ticket " +							// 一般割引 チケット割引
			",COALESCE(SUM(saltotal.discount_total),0) AS discount_total " +										// 一般割引 合計割引
			",COALESCE(SUM(sd_discount_coupon_tech.discount_coupon_tech),0) AS discount_coupon_tech " +				// POSクーポン割引 技術割引
			",COALESCE(SUM(sd_discount_coupon_sell.discount_coupon_sell),0) AS discount_coupon_sell " +				// POSクーポン割引 店販割引
			",COALESCE(SUM(sd_discount_coupon_ticket.discount_coupon_ticket),0) AS discount_coupon_ticket " +		// POSクーポン割引 チケット割引
			",COALESCE(SUM(saltotal.coupon_total),0) AS coupon_total " +											// POSクーポン割引 合計割引
			",COALESCE(SUM(saltotal.use_point),0) AS use_point " +													// ポイント割引 合計割引
			",COALESCE(SUM(sd_discount_kokyaku_mileage.discount_kokyaku_mileage),0) AS discount_kokyaku_mileage " +	// マイレージ割引
		"FROM ( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.office_cd = sal.office_cd  " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sales_no = sal.sales_no  " +

			// 社販には sales_staff は存在しない
			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN ( " +
			// 総割引客数
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
			"FROM ( " +
				"SELECT " +
					"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				"FROM sal " +

				"INNER JOIN staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +

				"WHERE sal.sal_discount_all <> 0 " +	// 割引額が 0 以外
				"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			") salkey " +

			"INNER JOIN sal " +
			"ON sal.company_cd = salkey.company_cd " +
			"AND sal.office_cd = salkey.office_cd " +
			"AND sal.sal_term_id = salkey.sal_term_id " +
			"AND sal.sales_no = salkey.sales_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") saldata " +
		"ON saldata.company_cd = salkey.company_cd " +
		"AND saldata.office_cd = salkey.office_cd " +
		"AND saldata.sal_term_id = salkey.sal_term_id " +
		"AND saldata.sales_no = salkey.sales_no " +

		"INNER JOIN ( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, " +
				"COALESCE(SUM(staf.discount),0) AS discount_all, " +
				"COALESCE(SUM(staf.discount_sales),0) AS discount_total, " +
				"COALESCE(SUM(staf.discount_coupon_sales),0) AS coupon_total, " +
				"-1 * COALESCE(SUM(staf.use_point),0) AS use_point " +
			"FROM sal " +

		// 合算会計時に使用したコースチケットの分のポイントまで加算されるのでそれを除外 (#7197)
		//	"INNER JOIN sales_staff staf " +
			"INNER JOIN (SELECT company_cd, office_cd, term_id, sales_no, ha_user_id, sales_details_no, " +
			"CASE WHEN sales_details_no IS NULL THEN 0 ELSE discount              END AS discount, " +
			"CASE WHEN sales_details_no IS NULL THEN 0 ELSE discount_sales        END AS discount_sales, " +
			"CASE WHEN sales_details_no IS NULL THEN 0 ELSE discount_coupon_sales END AS discount_coupon_sales, " +
			"CASE WHEN sales_details_no IS NULL THEN 0 ELSE use_point             END AS use_point FROM staf) staf " +
		// 合算会計時に使用したコースチケットの分のポイントまで加算されるのでそれを除外 (#7197)
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") saltotal " +
		"ON saltotal.company_cd = salkey.company_cd " +
	    "AND saltotal.office_cd = salkey.office_cd " +
	    "AND saltotal.sal_term_id = salkey.sal_term_id " +
	    "AND saltotal.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// 一般割引 技術割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.discount_goods), 0) AS discount_tech " +			// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_tech " +
		"ON sd_discount_tech.company_cd = salkey.company_cd " +
		"AND sd_discount_tech.office_cd = salkey.office_cd " +
		"AND sd_discount_tech.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// 一般割引 店販割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.discount_goods), 0) AS discount_sell " +	// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +			// 売上区分：2(店販)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_sell " +
		"ON sd_discount_sell.company_cd = salkey.company_cd " +
		"AND sd_discount_sell.office_cd = salkey.office_cd " +
		"AND sd_discount_sell.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_sell.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// 一般割引 チケット割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.discount_goods), 0) AS discount_ticket " +	// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_ticket " +
		"ON sd_discount_ticket.company_cd = salkey.company_cd " +
		"AND sd_discount_ticket.office_cd = salkey.office_cd " +
		"AND sd_discount_ticket.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_ticket.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// POSクーポン割引 技術割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.discount_coupon_goods), 0) AS discount_coupon_tech " +		// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_coupon_tech " +
		"ON sd_discount_coupon_tech.company_cd = salkey.company_cd " +
		"AND sd_discount_coupon_tech.office_cd = salkey.office_cd " +
		"AND sd_discount_coupon_tech.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_coupon_tech.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// POSクーポン割引 店販割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.discount_coupon_goods), 0) AS discount_coupon_sell " +	// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +			// 売上区分：2(店販)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_coupon_sell " +
		"ON sd_discount_coupon_sell.company_cd = salkey.company_cd " +
		"AND sd_discount_coupon_sell.office_cd = salkey.office_cd " +
		"AND sd_discount_coupon_sell.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_coupon_sell.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// POSクーポン割引 チケット割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(staf.discount_coupon_goods), 0) AS discount_coupon_ticket " +	// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_coupon_ticket " +
		"ON sd_discount_coupon_ticket.company_cd = salkey.company_cd " +
		"AND sd_discount_coupon_ticket.office_cd = salkey.office_cd " +
		"AND sd_discount_coupon_ticket.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_coupon_ticket.sales_no = salkey.sales_no " +

		"LEFT JOIN ( " +
			// マイレージ割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",SUM(ROUND(CAST(sad.sad_discount_km * staf.allotment_rate AS DECIMAL), 0)) AS discount_kokyaku_mileage " +	// マイレージ割引
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") sd_discount_kokyaku_mileage " +
		"ON sd_discount_kokyaku_mileage.company_cd = salkey.company_cd " +
		"AND sd_discount_kokyaku_mileage.office_cd = salkey.office_cd " +
		"AND sd_discount_kokyaku_mileage.sal_term_id = salkey.sal_term_id " +
		"AND sd_discount_kokyaku_mileage.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
	public SalesReportDiscountDto selectTantouSalesDiscountDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );


	/**
	 * 指定された担当の日別 社販割引 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @return 割引金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(saldiscount.head_count),0) AS total_head " +					// 社販割引客数
			",COALESCE(SUM(saldiscount.discount_company),0) AS discount_company " +		// 社販割引
		"FROM " +
		"( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM " +
				"sales sal " +
			//  売上明細が存在すること
			"INNER JOIN sales_details sad " +
				"ON sad.company_cd = sal.company_cd " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sales_no = sal.sales_no " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
				"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"INNER JOIN " +
		"( " +
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",COALESCE(SUM(sal.sal_head_count),0) AS head_count " +
				",COALESCE(SUM(sal.sal_discount_all),0) AS discount_company " +			// 社販割引
			"FROM " +
				"sales sal " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = true " + 		// 社販フラグ：true(社販)
				"AND sal.sal_open_date = /*date*/ " +	// 売上営業日が対象日付
				"AND sal.sal_ha_user_id = /*haUserId*/ " +
			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") saldiscount " +
			"ON saldiscount.company_cd = salkey.company_cd " +
			"AND saldiscount.office_cd = salkey.office_cd " +
			"AND saldiscount.sal_term_id = salkey.sal_term_id " +
			"AND saldiscount.sales_no = salkey.sales_no "
	)
	@Arguments( { "companyCd", "officeCd", "date", "haUserId" })
	public SalesReportDiscountDto selectTantouSalesDiscountCompanyDays( Integer companyCd, Integer officeCd, Timestamp date, String haUserId );


	/**
	 * 指定された担当の月別 特定クーポン割引(商品割引) 名称取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 特定クーポン割引ID と 特定クーポン割引名称
	 */
	@Sql(
		"SELECT " +
			"spd.special_discount_id, spd.special_discount_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd AS company_cd, sad.sad_special_discount_id AS special_discount_id " +

			"FROM " +
				"sales sal " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd = sal.company_cd " +
				"AND sad.sales_no = sal.sales_no " +
				"AND sad.office_cd = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +
				"AND sad.sad_special_discount_id IS NOT NULL " +		// 特定クーポン割引ID

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startMonth*/ " +
				"AND sal.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sal.company_cd, sad.sad_special_discount_id " +
		") spid " +

		"INNER JOIN special_discount spd " +
			"ON spd.company_cd = spid.company_cd " +
			"AND spd.special_discount_id = spid.special_discount_id " +
			"AND spd.special_discount_range = '" + HmConst.SPECIAL_DISCOUNT_RANGE_BY_GOODS + "' " +		// 特定クーポン割引範囲：2(商品ごと支払い金額から割引)
		"ORDER BY spd.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
	public List<SpecialDiscountDto> selectTantouSalesGoodsSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された担当の日別 特定クーポン割引(商品割引) 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 商品ID
	 * @return 特定クーポン割引(商品割引)金額
	 */
	@Sql(
		"WITH sal AS ( \r\n" + 
		"	SELECT * FROM sales \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' \r\n" +	// 返品伝票区分(購入データ) 返品は除く
		"	AND sal_company_sales_flag = false \r\n" + 							// 社販フラグ：false(社販以外)
		"	AND sal_open_date BETWEEN /*stDate*/ AND /*edDate*/ \r\n" + 
		"), staf AS ( \r\n" + 
		"	SELECT * FROM sales_staff \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND ha_user_id = /*haUserId*/ \r\n" + 
		") \r\n" +
		"SELECT " +
			"salkey.sad_special_discount_id AS special_discount_id, " +
			"salkey.sal_open_date, " +
			"COALESCE(SUM(sd_sp_discount_tech.sp_discount_tech),0) AS sp_discount_tech " +			// 特定クーポン割引 技術割引
			",COALESCE(SUM(sd_sp_discount_sell.sp_discount_sell),0) AS sp_discount_sell " +			// 特定クーポン割引 店販割引
			",COALESCE(SUM(sd_sp_discount_ticket.sp_discount_ticket),0) AS sp_discount_ticket " +	// 特定クーポン割引 チケット割引

		"FROM ( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",sad.sales_details_no, sad.sad_special_discount_id, sal.sal_open_date " +
			"FROM sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.sad_special_discount_id IS NOT NULL " +	// 特定クーポン割引ID

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sad.sales_details_no, sad.sad_special_discount_id, sal.sal_open_date " +
		") salkey " +

		"LEFT JOIN ( " +
			// 特定クーポン割引 技術割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",sad.sales_details_no, sad.sad_special_discount_id " +
				",COALESCE(SUM(staf.special_discount_goods), 0) AS sp_discount_tech " +	// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"AND sad.sad_special_discount_id IS NOT NULL " +							// 特定クーポン割引ID

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sad.sales_details_no, sad.sad_special_discount_id " +
		") sd_sp_discount_tech " +
		"ON sd_sp_discount_tech.company_cd = salkey.company_cd " +
		"AND sd_sp_discount_tech.office_cd = salkey.office_cd " +
		"AND sd_sp_discount_tech.sal_term_id = salkey.sal_term_id " +
		"AND sd_sp_discount_tech.sales_no = salkey.sales_no " +
		"AND sd_sp_discount_tech.sales_details_no = salkey.sales_details_no " +
		"AND sd_sp_discount_tech.sad_special_discount_id = salkey.sad_special_discount_id " +

		"LEFT JOIN ( " +
			// 特定クーポン割引 店販割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",sad.sales_details_no, sad.sad_special_discount_id " +
				",COALESCE(SUM(staf.special_discount_goods), 0) AS sp_discount_sell " +	// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +			// 売上区分：2(店販)
			"AND sad.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"AND sad.sad_special_discount_id IS NOT NULL " +							// 特定クーポン割引ID

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sad.sales_details_no, sad.sad_special_discount_id " +
		") sd_sp_discount_sell " +
		"ON sd_sp_discount_sell.company_cd = salkey.company_cd " +
		"AND sd_sp_discount_sell.office_cd = salkey.office_cd " +
		"AND sd_sp_discount_sell.sal_term_id = salkey.sal_term_id " +
		"AND sd_sp_discount_sell.sales_no = salkey.sales_no " +
		"AND sd_sp_discount_sell.sales_details_no = salkey.sales_details_no " +
		"AND sd_sp_discount_sell.sad_special_discount_id = salkey.sad_special_discount_id " +

		"LEFT JOIN ( " +
			// 特定クーポン割引 チケット割引
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
				",sad.sales_details_no, sad.sad_special_discount_id " +
				",COALESCE(SUM(staf.special_discount_goods), 0) AS sp_discount_ticket " +		// 割引額
			"FROM sal " +

			"INNER JOIN sales_details sad " +
			"ON  sad.company_cd = sal.company_cd " +
			"AND sad.sales_no = sal.sales_no " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sad_sales_kbn = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +				// 売上区分：1(技術)
			"AND sad.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +		// 販売時チケット区分：0(チケット以外)
			"AND sad.sad_special_discount_id IS NOT NULL " +								// 特定クーポン割引ID

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sad.sales_details_no, sad.sad_special_discount_id " +
		") sd_sp_discount_ticket " +
		"ON sd_sp_discount_ticket.company_cd = salkey.company_cd " +
		"AND sd_sp_discount_ticket.office_cd = salkey.office_cd " +
		"AND sd_sp_discount_ticket.sal_term_id = salkey.sal_term_id " +
		"AND sd_sp_discount_ticket.sales_no = salkey.sales_no " +
		"AND sd_sp_discount_ticket.sales_details_no = salkey.sad_special_discount_id " +
		"AND sd_sp_discount_ticket.sales_no = salkey.sales_no " +

		"GROUP BY salkey.sad_special_discount_id, salkey.sal_open_date "
	)
	@Arguments( { "companyCd", "officeCd", "stDate", "edDate", "haUserId" })
	public List<SalesReportDiscountGoodsDto> selectTantouSalesGoodsSpecialDiscountDays( Integer companyCd, Integer officeCd, Timestamp stDate, Timestamp edDate, String haUserId );


	/**
	 * 指定された担当の月別 特定クーポン割引(合計割引) 名称取得
	 * @param 会社コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 特定クーポン割引ID と 特定クーポン割引名称
	 */
	@Sql(
		"SELECT " +
			"spd.special_discount_id, spd.special_discount_name " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd AS company_cd, sal.sal_special_discount_id AS special_discount_id " +

			"FROM " +
				"sales sal " +

			"INNER JOIN sales_staff staf " +
				"ON staf.company_cd = sal.company_cd " +
				"AND staf.office_cd = sal.office_cd " +
				"AND staf.term_id = sal.sal_term_id " +
				"AND staf.sales_no = sal.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"AND sal.office_cd = /*officeCd*/ " +
				"AND sal.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date >= /*startMonth*/ " +
				"AND sal.sal_open_date <= /*endMonth*/ " +

			"GROUP BY sal.company_cd, sal.sal_special_discount_id " +
		") spid " +

		"INNER JOIN special_discount spd " +
			"ON spd.company_cd = spid.company_cd " +
			"AND spd.special_discount_id = spid.special_discount_id " +
			"AND spd.special_discount_range = '" + HmConst.SPECIAL_DISCOUNT_RANGE_BY_TOTAL + "' " +		// 特定クーポン割引範囲：1(合計支払い金額から割引)
		"ORDER BY spd.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
	public List<SpecialDiscountDto> selectTantouSalesTotalSpecialDiscountName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された担当の日別 特定クーポン割引(合計割引) 取得
	 * @param 会社コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 特定クーポン割引ID
	 * @return 特定クーポン割引(合計割引)金額
	 */
	@Sql(
		"WITH sal AS ( \r\n" + 
		"	SELECT * FROM sales \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' \r\n" +	// 返品伝票区分(購入データ) 返品は除く
		"	AND sal_company_sales_flag = false \r\n" + 							// 社販フラグ：false(社販以外)
		"	AND sal_open_date BETWEEN /*stDate*/ AND /*edDate*/ \r\n" + 
		"), staf AS (\r\n" + 
		"	SELECT * FROM sales_staff \r\n" + 
		"	WHERE company_cd = /*companyCd*/ \r\n" + 
		"	AND office_cd = /*officeCd*/ \r\n" + 
		"	AND ha_user_id = /*haUserId*/ \r\n" + 
		") \r\n" +
		"SELECT " +
			"sa_sp_discount.sal_open_date, " +
			"sa_sp_discount.sal_special_discount_id AS special_discount_id, " +
			"COALESCE(SUM(sa_sp_discount.sp_discount),0) AS sp_discount " +		// 特定クーポン割引 合計割引

		"FROM ( " +
			// 売上明細が存在する売上キーを抽出
			"SELECT " +
				"sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			"FROM sal " +

			// 売上明細が存在すること
			"INNER JOIN sales_details sad " +
			"ON sad.company_cd = sal.company_cd " +
			"AND sad.office_cd = sal.office_cd " +
			"AND sad.sad_term_id = sal.sal_term_id " +
			"AND sad.sales_no = sal.sales_no " +

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +
			"AND staf.sales_details_no = sad.sales_details_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		") salkey " +

		"LEFT JOIN ( " +
			// 特定クーポン割引 合計割引
			"SELECT sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
			",sal.sal_special_discount_id " +
			",sal.sal_open_date " +
			",COALESCE(SUM(staf.special_discount_sales), 0) AS sp_discount " +				// 割引額
			"FROM sal " +

			"INNER JOIN staf " +
			"ON staf.company_cd = sal.company_cd " +
			"AND staf.office_cd = sal.office_cd " +
			"AND staf.term_id = sal.sal_term_id " +
			"AND staf.sales_no = sal.sales_no " +

			"GROUP BY sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no, sal.sal_open_date, sal.sal_special_discount_id " +
		") sa_sp_discount " +
		"ON sa_sp_discount.company_cd = salkey.company_cd " +
		"AND sa_sp_discount.office_cd = salkey.office_cd " +
		"AND sa_sp_discount.sal_term_id = salkey.sal_term_id " +
		"AND sa_sp_discount.sales_no = salkey.sales_no " +
		"GROUP BY sa_sp_discount.sal_special_discount_id, sa_sp_discount.sal_open_date "
	)
	@Arguments( { "companyCd", "officeCd", "stDate", "edDate", "haUserId" })
	public List<SalesReportDiscountTotalDto> selectTantouSalesTtotalSpecialDiscountDays( Integer companyCd, Integer officeCd, Timestamp stDate, Timestamp edDate, String haUserId );





	/**
	 * 指定された店舗の月別 割引券割引(商品割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 割引券ID と 割引券名称
	 */
	@Sql(
		"SELECT " +
			"dt.discount_ticket_id, dt.discount_ticket_title " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd, pdt.discount_ticket_id " +

			"FROM " +
				"sales sa " +

			"INNER JOIN " +
  				"p_discount_ticket pdt " +
			"ON " +
				"sa.company_cd  = pdt.company_cd " +
			"AND " +
				"sa.office_cd   = pdt.office_cd " +
			"AND " +
				"sa.sal_term_id = pdt.term_id " +
			"AND " +
				"sa.sales_no    = pdt.sales_no " +

			"WHERE " +
				"sa.company_cd                  = /*companyCd*/ " +
				"AND sa.office_cd               = /*officeCd*/ " +
				"AND sa.sal_returned_flg        = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag  = false " +		// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date          >= /*startMonth*/ " +
				"AND sa.sal_open_date          <= /*endMonth*/ " +

			"GROUP BY sa.company_cd, pdt.discount_ticket_id " +
			"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") dtid " +

		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd          = dtid.company_cd " +
			"AND dt.discount_ticket_id  = dtid.discount_ticket_id " +
			"AND dt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +	// 割引範囲：2(商品ごと支払い金額から割引)

		"ORDER BY dt.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<DiscountTicketDto> selectSalesGoodsDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 割引券割引(商品割引) 金額取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 割引券ID
	 * @return 割引券(商品割引)金額
	 */
	@Sql(
		"SELECT " +
		// 技術割引
		"	COALESCE(SUM(CASE WHEN " +
		"			Q1.sad_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
		"			AND Q1.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
		"			THEN Q1.discount_ticket_all ELSE 0 END),0) AS discount_ticket_tech, " +
		// 店販割引
		"	COALESCE(SUM(CASE WHEN " +
		"			Q1.sad_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
		"			AND Q1.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
		"			THEN Q1.discount_ticket_all ELSE 0 END),0) AS discount_ticket_sell, " +
		// チケット割引
		"	COALESCE(SUM(CASE WHEN " +
		"			Q1.sad_sales_kbn       = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
		"			AND Q1.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
		"			THEN Q1.discount_ticket_all ELSE 0 END),0) AS discount_ticket_ticket " +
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
		"	sales sal " +
		"INNER JOIN " +
		"	sales_details sd " +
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
		"	pdt.discount_ticket_id  = /*sadDiscountTicketId*/ " +
		"AND " +
		"	pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +  // 割引種別：商品

		"WHERE " +
		"	    sal.sal_company_sales_flag = false " + 								// 社販フラグ：false(社販以外)
		"	AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"	AND sal.company_cd             = /*companyCd*/ " +
		"	AND sal.office_cd              = /*officeCd*/ " +
		"	AND sal.sal_open_date          = /*date*/ " +							// 指定日付ごとに検索を行う
		") Q1 "
	)
	@Arguments( { "companyCd", "officeCd", "date", "sadDiscountTicketId" })
	public SalesReportDiscountTicketGoodsDto selectSalesGoodsDiscountTicketDays( Integer companyCd, Integer officeCd, Timestamp date, Integer sadDiscountTicketId );


	/**
	 * 指定された店舗の月別 割引券割引(合計割引) 名称取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return 割引券ID と 割引券名称
	 */
	@Sql(
		"SELECT " +
			"dt.discount_ticket_id, dt.discount_ticket_title " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd AS company_cd, pdt.discount_ticket_id " +

			"FROM " +
				"sales sa " +

			"INNER JOIN " +
				"p_discount_ticket pdt " +
			"ON " +
				"sa.company_cd  = pdt.company_cd " +
			"AND " +
				"sa.office_cd   = pdt.office_cd " +
			"AND " +
				"sa.sal_term_id = pdt.term_id " +
			"AND " +
				"sa.sales_no    = pdt.sales_no " +

			"WHERE " +
				"    sa.company_cd             = /*companyCd*/ " +
				"AND sa.office_cd              = /*officeCd*/ " +
				"AND sa.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date         >= /*startMonth*/ " +
				"AND sa.sal_open_date         <= /*endMonth*/ " +

				"GROUP BY sa.company_cd, pdt.discount_ticket_id " +
				"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") dtid " +

		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd          = dtid.company_cd " +
			"AND dt.discount_ticket_id  = dtid.discount_ticket_id " +
			"AND dt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " +	// 割引範囲：1(合計支払い金額から割引)

		"ORDER BY dt.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<DiscountTicketDto> selectSalesTotalDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 割引券割引(合計割引) 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return 割引(合計割引)金額
	 */
	@Sql(
		"SELECT " +
		"COALESCE(SUM(pdt.discount_ticket_all),0) AS discount_ticket_all " +
		"FROM " +
		"  sales salkey " +
		"LEFT JOIN ( " +

		// 売上明細が存在する売上キーを抽出
		"SELECT " +
		"  sal.company_cd, sal.office_cd, sal.sal_term_id, sal.sales_no " +
		"FROM " +
		"  sales sal " +
		"WHERE " +
		"    sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
		"AND sal.sal_company_sales_flag = false " +          						// 社販フラグ：false(社販以外)
		"AND sal.company_cd             = /*companyCd*/ " +
		"AND sal.office_cd              = /*officeCd*/ " +
		"AND sal.sal_open_date          = /*date*/ " +	// 指定日付ごとに検索を行う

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
			"pdt.discount_ticket_id = /*salDiscountTicketId*/ " +
		") "
	)
	@Arguments( { "companyCd", "officeCd", "date", "salDiscountTicketId" })
	public SalesReportDiscountTicketTotalDto selectSalesTotalDiscountTicketDays( Integer companyCd, Integer officeCd, Timestamp date, Integer salDiscountTicketId  );


	/**
	 * 指定された担当の月別 割引券割引(商品割引) 名称取得
	 * @param 会社コード
	 * @param 所属店舗コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 割引券ID と 割引券名称
	 */
	@Sql(
		"SELECT " +
			"dt.discount_ticket_id, dt.discount_ticket_title " +
		"FROM " +
		"( " +
			"SELECT " +
				"sal.company_cd, pdt.discount_ticket_id " +

			"FROM " +
				"sales sal " +

			"INNER JOIN sales_details sad " +
				"ON  sad.company_cd  = sal.company_cd " +
				"AND sad.sales_no    = sal.sales_no " +
				"AND sad.office_cd   = sal.office_cd " +
				"AND sad.sad_term_id = sal.sal_term_id " +

			"INNER JOIN sales_staff staf " +
				" ON staf.company_cd       = sal.company_cd " +
				"AND staf.office_cd        = sal.office_cd " +
				"AND staf.term_id          = sal.sal_term_id " +
				"AND staf.sales_no         = sal.sales_no " +
				"AND staf.sales_details_no = sad.sales_details_no " +
				"AND staf.ha_user_id       = /*haUserId*/ " +

			"INNER JOIN " +
  				"p_discount_ticket pdt " +
			"ON " +
				"sal.company_cd  = pdt.company_cd " +
			"AND " +
				"sal.office_cd   = pdt.office_cd " +
			"AND " +
				"sal.sal_term_id = pdt.term_id " +
			"AND " +
				"sal.sales_no    = pdt.sales_no " +

			"WHERE " +
				"    sal.company_cd              = /*companyCd*/ " +
				"AND sal.office_cd               = /*officeCd*/ " +
				"AND sal.sal_returned_flg        = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sal.sal_company_sales_flag  = false " +		// 社販フラグ：false(社販以外)
				"AND sal.sal_open_date          >= /*startMonth*/ " +
				"AND sal.sal_open_date          <= /*endMonth*/ " +

			"GROUP BY sal.company_cd, pdt.discount_ticket_id " +
			"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") dtid " +

		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd          = dtid.company_cd " +
			"AND dt.discount_ticket_id  = dtid.discount_ticket_id " +
			"AND dt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +	// 割引範囲：2(商品ごと支払い金額から割引)

		"ORDER BY dt.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
	public List<DiscountTicketDto> selectTantouSalesGoodsDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された担当の日別 割引券割引(商品割引) 取得
	 * @param 会社コード
	 * @param 所属店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 割引券ID
	 * @return 割引券割引(商品割引)金額
	 */
	@Sql(
			"SELECT " +
			"	Q1.sal_open_date, " +
			"	Q1.discount_ticket_id, " +
			// 技術割引
			"	COALESCE(SUM(CASE WHEN " +
			"			Q1.sad_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +		// 売上区分：1(技術)
			"			AND Q1.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"			THEN ROUND(CAST(Q1.discount_ticket_all * Q1.allotment_rate AS DECIMAL), 0) ELSE 0 END),0) AS discount_ticket_tech, " +
			// 店販割引
			"	COALESCE(SUM(CASE WHEN " +
			"			Q1.sad_sales_kbn      = '" + HmConst.GOODS_SALES_KBN_SELL + "' " +		// 売上区分：2(店販)
			"			AND Q1.sad_ticket_kbn = '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"			THEN ROUND(CAST(Q1.discount_ticket_all * Q1.allotment_rate AS DECIMAL), 0) ELSE 0 END),0) AS discount_ticket_sell, " +
			// チケット割引
			"	COALESCE(SUM(CASE WHEN " +
			"			Q1.sad_sales_kbn       = '" + HmConst.GOODS_SALES_KBN_TECH + "' " +			// 売上区分：1(技術)
			"			AND Q1.sad_ticket_kbn <> '" + HmConst.GDS_TICKET_KBN_NOT_TICKET + "' " +	// 販売時チケット区分：0(チケット以外)
			"			THEN ROUND(CAST(Q1.discount_ticket_all * Q1.allotment_rate AS DECIMAL), 0) ELSE 0 END),0) AS discount_ticket_ticket " +
			"FROM ( " +
			"SELECT DISTINCT " +
			"	sal.company_cd, " +
			"	sal.office_cd, " +
			"	sal.sal_term_id, " +
			"	sal.sales_no, " +
			"	sal.sal_head_count, " +
			"	sal.sal_open_date, " +
			"	sd.sad_sales_kbn, " +
			"	sd.sad_ticket_kbn, " +
			"	staf.allotment_rate, " +
			"	pdt.discount_ticket_id, " +
			"	pdt.discount_ticket_no, " +
			"	pdt.discount_ticket_all " +
			"FROM sales sal " +

			"INNER JOIN sales_details sd " +
			"ON sd.company_cd  = sal.company_cd " +
			"AND sd.office_cd   = sal.office_cd " +
			"AND sd.sad_term_id = sal.sal_term_id " +
			"AND sd.sales_no    = sal.sales_no " +

			"INNER JOIN sales_staff staf " +
			"ON staf.company_cd        = sal.company_cd " +
			"AND staf.office_cd        = sal.office_cd " +
			"AND staf.term_id          = sal.sal_term_id " +
			"AND staf.sales_no         = sal.sales_no " +
			"AND staf.sales_details_no = sd.sales_details_no " +
			"AND staf.ha_user_id       = /*haUserId*/ " +

			"INNER JOIN p_discount_ticket pdt " +
			"ON sd.company_cd           = pdt.company_cd " +
			"AND sd.office_cd           = pdt.office_cd " +
			"AND sd.sad_term_id         = pdt.term_id " +
			"AND sd.sales_no            = pdt.sales_no " +
			"AND sd.sales_details_no    = pdt.sales_details_no " +
			"AND pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_GOODS + "' " +	// 割引種別：商品

			"WHERE sal.sal_company_sales_flag = false " + 										// 社販フラグ：false(社販以外)
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +			// 返品伝票区分(購入データ) 返品は除く
			"AND sal.company_cd             = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date    BETWEEN /*stDate*/ AND /*edDate*/ " +						// 指定日付ごとに検索を行う
			") Q1 " +
			"GROUP BY Q1.sal_open_date, Q1.discount_ticket_id "
	)
	@Arguments( { "companyCd", "officeCd", "stDate", "edDate", "haUserId" })
	public List<SalesReportDiscountTicketGoodsDto> selectTantouSalesGoodsDiscountTicketDays( Integer companyCd, Integer officeCd, Timestamp stDate, Timestamp edDate, String haUserId );


	/**
	 * 指定された担当の月別 割引券割引(合計割引) 名称取得
	 * @param 会社コード
	 * @param 所属店舗コード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @param 担当ユーザID
	 * @return 割引券ID と 割引券名称
	 */
	@Sql(
		"SELECT " +
			"dt.discount_ticket_id, dt.discount_ticket_title " +
		"FROM " +
		"( " +
			"SELECT " +
				"sa.company_cd AS company_cd, pdt.discount_ticket_id " +

			"FROM " +
				"sales sa " +

			"INNER JOIN sales_details sad " +
				" ON sad.company_cd  = sa.company_cd " +
				"AND sad.sales_no    = sa.sales_no " +
				"AND sad.office_cd   = sa.office_cd " +
				"AND sad.sad_term_id = sa.sal_term_id " +

			"INNER JOIN sales_staff staf " +
				" ON staf.company_cd = sa.company_cd " +
				"AND staf.office_cd  = sa.office_cd " +
				"AND staf.term_id    = sa.sal_term_id " +
				"AND staf.sales_no   = sa.sales_no " +
				"AND staf.ha_user_id = /*haUserId*/ " +

			"INNER JOIN " +
				"p_discount_ticket pdt " +
			"ON " +
				"sa.company_cd  = pdt.company_cd " +
			"AND " +
				"sa.office_cd   = pdt.office_cd " +
			"AND " +
				"sa.sal_term_id = pdt.term_id " +
			"AND " +
				"sa.sales_no    = pdt.sales_no " +

			"WHERE " +
				"    sa.company_cd             = /*companyCd*/ " +
				"AND sa.office_cd              = /*officeCd*/ " +
				"AND sa.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
				"AND sa.sal_company_sales_flag = false " +								// 社販フラグ：false(社販以外)
				"AND sa.sal_open_date         >= /*startMonth*/ " +
				"AND sa.sal_open_date         <= /*endMonth*/ " +

				"GROUP BY sa.company_cd, pdt.discount_ticket_id " +
				"HAVING SUM(pdt.discount_ticket_all) <> 0 " +
		") dtid " +

		"INNER JOIN discount_ticket dt " +
			" ON dt.company_cd          = dtid.company_cd " +
			"AND dt.discount_ticket_id  = dtid.discount_ticket_id " +
			"AND dt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " +	// 割引範囲：1(合計支払い金額から割引)

			"ORDER BY dt.disp_order "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth", "haUserId" })
	public List<DiscountTicketDto> selectTantouSalesTotalDiscountTicketTitle( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth, String haUserId );


	/**
	 * 指定された担当の日別 割引券割引(合計割引) 取得
	 * @param 会社コード
	 * @param 所属店舗コード
	 * @param 対象日付
	 * @param 担当ユーザID
	 * @param 割引券ID
	 * @return 割引券割引(合計割引)金額
	 */
	@Sql(
			"WITH " +
			// 土台
			"  Base AS ( " +
			"SELECT " +
			"  company_cd, " +
			"  office_cd, " +
			"  sal_term_id, " +
			"  sales_no, " +
			"  sal_group_no, " +
			"  sal_open_date " +
			"FROM sales sal " +
			"WHERE sal.company_cd           = /*companyCd*/ " +
			"AND sal.office_cd              = /*officeCd*/ " +
			"AND sal.sal_open_date    BETWEEN /*stDate*/ AND /*edDate*/ " +
			"AND sal.sal_returned_flg       = '" + HmConst.POS_RETURNED_SAL + "' " +	// 返品伝票区分(購入データ) 返品は除く
			"AND sal.sal_company_sales_flag = false " +									// 社販フラグ：false(社販以外)
			"), " +

			// 組番号で集約
			"  Grp AS ( " +
			"SELECT DISTINCT " +
			"  company_cd, " +
			"  office_cd, " +
			"  sal_term_id, " +
			"  sal_group_no, " +
			"  sal_open_date " +
			"FROM Base " +
			"), " +

			// 組番号単位で売上を集計
			"  SumGrp AS ( " +
			"SELECT " +
			"  s.company_cd, " +
			"  s.office_cd, " +
			"  s.sal_term_id, " +
			"  s.sal_group_no, " +
			"  s.sal_open_date, " +
			"  SUM(ss.sale_proceeds) AS sum_grp " +
			"FROM Grp g " +

			"INNER JOIN sales s " +
			"ON s.company_cd    = /*companyCd*/ " +
			"AND g.company_cd   = s.company_cd " +
			"AND g.office_cd    = s.office_cd " +
			"AND g.sal_term_id  = s.sal_term_id " +
			"AND g.sal_group_no = s.sal_group_no " +

			"INNER JOIN sales_staff ss " +
			"ON ss.company_cd  = /*companyCd*/ " +
			"AND s.company_cd  = ss.company_cd " +
			"AND s.office_cd   = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no    = ss.sales_no " +
			"GROUP BY " +
			"  s.company_cd, " +
			"  s.office_cd, " +
			"  s.sal_term_id, " +
			"  s.sal_group_no, " +
			"  s.sal_open_date " +
			"), " +

			// 組番号・担当者ごとの売上合計を算出
			"  SumGrpUsr AS ( " +
			"SELECT " +
			"  s.company_cd, " +
			"  s.office_cd, " +
			"  s.sal_term_id, " +
			"  s.sal_group_no, " +
			"  s.sal_open_date, " +
			"  ss.ha_user_id, " +
			"  SUM(ss.sale_proceeds) AS sum_grp_usr " +
			"FROM Grp g " +

			"INNER JOIN sales s " +
			"ON g.company_cd   = s.company_cd " +
			"AND g.office_cd    = s.office_cd " +
			"AND g.sal_term_id  = s.sal_term_id " +
			"AND g.sal_group_no = s.sal_group_no " +

			"INNER JOIN sales_staff ss " +
			"ON ss.company_cd = /*companyCd*/ " +
			"AND s.company_cd  = ss.company_cd " +
			"AND s.office_cd   = ss.office_cd " +
			"AND s.sal_term_id = ss.term_id " +
			"AND s.sales_no    = ss.sales_no " +
			"GROUP BY " +
			"  s.company_cd, " +
			"  s.office_cd, " +
			"  s.sal_term_id, " +
			"  s.sal_group_no, " +
			"  s.sal_open_date, " +
			"  ss.ha_user_id " +
			"), " +

			// 組番号単位で指定された特定クーポンの合計金額を集計
			"  Dt AS ( " +
			"SELECT " +
			"  b.company_cd, " +
			"  b.office_cd, " +
			"  b.sal_term_id, " +
			"  b.sal_group_no, " +
			"  pdt.discount_ticket_id, " +
			"  pdt.discount_ticket_no, " +
			"  SUM(pdt.discount_ticket_all) AS discount_ticket_all " +
			"FROM Base b " +

			"INNER JOIN p_discount_ticket pdt " +
			"ON b.company_cd            = pdt.company_cd " +
			"AND b.office_cd             = pdt.office_cd " +
			"AND b.sal_term_id           = pdt.term_id " +
			"AND b.sales_no              = pdt.sales_no " +
			"AND pdt.discount_ticket_syu = '" + HmConst.DISCOUNT_TICKET_SYU_BY_TOTAL + "' " +
			"AND pdt.sales_details_no    = 0 " +
			"GROUP BY " +
			"  b.company_cd, " +
			"  b.office_cd, " +
			"  b.sal_term_id, " +
			"  b.sal_group_no, " +
			"  pdt.discount_ticket_id, " +
			"  pdt.discount_ticket_no " +
			") " +

			"SELECT " +
			"  SumGrpUsr.sal_open_date, " +
			"  dt.discount_ticket_id, " +
			"  ROUND(SUM(dt.discount_ticket_all * (CAST(SumGrpUsr.sum_grp_usr AS DECIMAL) / " +
			"                                      CAST(SumGrp.sum_grp AS DECIMAL))), 0) AS discount_ticket_all " +
			"FROM SumGrpUsr " +

			"LEFT JOIN SumGrp " +
			"ON SumGrpUsr.company_cd   = SumGrp.company_cd " +
			"AND SumGrpUsr.office_cd    = SumGrp.office_cd " +
			"AND SumGrpUsr.sal_term_id  = SumGrp.sal_term_id " +
			"AND SumGrpUsr.sal_group_no = SumGrp.sal_group_no " +

			"INNER JOIN dt " +
			"ON SumGrpUsr.company_cd   = dt.company_cd " +
			"AND SumGrpUsr.office_cd    = dt.office_cd " +
			"AND SumGrpUsr.sal_term_id  = dt.sal_term_id " +
			"AND SumGrpUsr.sal_group_no = dt.sal_group_no " +

			"WHERE SumGrpUsr.ha_user_id = /*haUserId*/ " +
			"AND COALESCE(SumGrp.sum_grp,0) <> 0 " +	/* ゼロ割対策 */

			"GROUP BY SumGrpUsr.sal_open_date, dt.discount_ticket_id "
	)
	@Arguments( { "companyCd", "officeCd", "stDate", "edDate", "haUserId" })
	public List<SalesReportDiscountTicketTotalDto> selectTantouSalesTtotalDiscountTicketDays( Integer companyCd, Integer officeCd, Timestamp stDate, Timestamp edDate, String haUserId );
}
