/**
 * 店舗ごとチケット期限切れ帳票
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 店舗ごとチケット期限切れ帳票 Dao
 *
 * @author abe
 */
@S2Dao(bean=SalesReportTicketExpiredDto.class)
public interface SalesReportTicketExpiredDao {

	/**
	 * 指定された店舗の月別 コースチケット名取得(期間内に期限を迎えるチケット名称)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return コースチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group, gds.gds_goods_name, gds.gds_goods_name_kana, gds.gds_goods_id " +
		"FROM " +
		"( " +
			"SELECT " +
				"gds.company_cd, gds.gds_goods_id, MIN(gds.op_start_date) AS op_start_date " +
			"FROM " +
			"( " +
				"SELECT " +
					"sct.company_cd, sct.goods_id " +
				"FROM " +
				"( " +
					"SELECT " +
						"company_cd, office_cd, term_id, sales_course_tickets_no " +
					"FROM " +
						"sales_course_tickets_details " +
					"WHERE " +
						"company_cd = /*companyCd*/ " +
						"AND office_cd = /*officeCd*/ " +
					"GROUP BY company_cd, office_cd, term_id, sales_course_tickets_no " +
				") sctd " +
				"INNER JOIN sales_course_tickets sct " +
					"ON sct.company_cd = sctd.company_cd " +
					"AND sct.office_cd = sctd.office_cd " +
					"AND sct.term_id = sctd.term_id " +
					"AND sct.sales_course_tickets_no = sctd.sales_course_tickets_no " +
					"AND date_trunc('day', sct.limit_date) >= CAST(/*startMonth*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +	// 利用期限(月始の前日)
					"AND date_trunc('day', sct.limit_date) <= CAST(/*endMonth*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限(月末)
					"AND sct.delete_flag = false " +		// 削除フラグ(返品されていないことを確認)
				"GROUP BY sct.company_cd, sct.goods_id " +
			") ticket " +
			"INNER JOIN goods_of_period gds " +
				"ON gds.company_cd = ticket.company_cd " +
				"AND gds.gds_goods_id = ticket.goods_id " +
				"AND gds.op_start_date <= /*endMonth*/ " +		// 月末 が 期間化開始日時 より後
//				"AND gds.op_end_date > /*startMonth*/ " +		// 月始 が 期間化終了日時 より前
			"GROUP BY gds.company_cd, gds.gds_goods_id " +
		") search " +
		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = search.company_cd " +
			"AND gds.gds_goods_id = search.gds_goods_id " +
			"AND gds.op_start_date = search.op_start_date " +
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<GoodsDto> selectLimitCourseTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 コースチケット期限切れ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケット期限切れ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS count " +
		"FROM " +
		"( " +
			"SELECT " +
				"sct.company_cd, sct.office_cd, sct.sales_course_tickets_no " +
			"FROM " +
				"sales_course_tickets sct " +

			"INNER JOIN sales_course_tickets_details sctd " +
				"ON sctd.company_cd = sct.company_cd " +
				"AND sctd.office_cd = sct.office_cd " +
				"AND sctd.office_cd = /*officeCd*/ " +
				"AND sctd.term_id = sct.term_id " +
				"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
				"AND sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
				"AND sctd.goods_id = /*goodsId*/ " +		// 商品ID

			"WHERE " +
				"date_trunc('day', sct.limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日期限切れ
				"AND sct.delete_flag = false " +		// 削除フラグ
			"GROUP BY sct.company_cd, sct.office_cd, sct.sales_course_tickets_no " +
		") limit_ticket "
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectLimitCourseTicketCount( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 コースチケット期限切れ金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return コースチケット期限切れ金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(sctd.sale_proceeds),0) AS sale_proceeds " +
		"FROM " +
			"sales_course_tickets sct " +

		"INNER JOIN sales_course_tickets_details sctd " +
			"ON sctd.company_cd = sct.company_cd " +
			"AND sctd.office_cd = sct.office_cd " +
			"AND sctd.office_cd = /*officeCd*/ " +
			"AND sctd.term_id = sct.term_id " +
			"AND sctd.sales_course_tickets_no = sct.sales_course_tickets_no " +
			"AND sctd.used_kbn = '" + HmConst.USED_KBN_UNUSED + "' " +		// 利用済み区分：0(未利用)
			"AND sctd.goods_id = /*goodsId*/ " +		// 商品ID

		"WHERE " +
			"date_trunc('day', sct.limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日期限切れ
			"AND sct.delete_flag = false "		// 削除フラグ
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectLimitCourseTicketPrice( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 チャージチケット名取得(期間内に期限を迎えるチケット名称)
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象 開始日付(月始日付)
	 * @param 対象 終了日付(月末日付)
	 * @return チャージチケット名 他
	 */
	@Sql(
		"SELECT " +
			"gds.gds_goods_group, gds.gds_goods_name, gds.gds_goods_name_kana, gds.gds_goods_id " +
		"FROM " +
		"( " +
			"SELECT " +
				"gds.company_cd, gds.gds_goods_id, MIN(gds.op_start_date) AS op_start_date " +
			"FROM " +
			"( " +
				"SELECT " +
					"company_cd, goods_id " +
				"FROM " +
					"sales_charge_tickets " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND date_trunc('day', limit_date) >= CAST(/*startMonth*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限(月始の前日)
					"AND date_trunc('day', limit_date) <= CAST(/*endMonth*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +			// 利用期限(月末)
				"GROUP BY company_cd, goods_id " +
			") sct " +
			"INNER JOIN goods_of_period gds " +
				"ON gds.company_cd = sct.company_cd " +
				"AND gds.gds_goods_id = sct.goods_id " +
				"AND gds.op_start_date <= /*endMonth*/ " +			// 月末 が 期間化開始日時 より後
				"AND gds.op_end_date > /*startMonth*/ " +			// 月始 が 期間化終了日時 より前

			"GROUP BY gds.company_cd, gds.gds_goods_id " +
		") search " +
		"INNER JOIN goods_of_period gds " +
			"ON gds.company_cd = search.company_cd " +
			"AND gds.gds_goods_id = search.gds_goods_id " +
			"AND gds.op_start_date = search.op_start_date " +
		"ORDER BY gds.gds_goods_name_kana, gds.gds_goods_group, gds.gds_goods_id, gds.gds_goods_name "
	)
	@Arguments( { "companyCd", "officeCd", "startMonth", "endMonth" })
	public List<GoodsDto> selectLimitChargeTicketName( Integer companyCd, Integer officeCd, Timestamp startMonth, Timestamp endMonth );


	/**
	 * 指定された店舗の日別 チャージチケット期限切れ件数 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケット期限切れ件数
	 */
	@Sql(
		"SELECT " +
			"COUNT(1) AS count " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND total_available_price > total_used_price " +		// 利用可能金額が 1以上
			"AND date_trunc('day', limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日に期限切れ
			"AND goods_id = /*goodsId*/ "		// 商品ID
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectLimitChargeTicketCount( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );


	/**
	 * 指定された店舗の日別 チャージチケット期限切れ金額 取得
	 * @param 会社コード
	 * @param オフィスコード
	 * @param 対象日付
	 * @param 商品ID
	 * @return チャージチケット期限切れ金額
	 */
	@Sql(
		"SELECT " +
			"COALESCE(SUM(total_available_price)-SUM(total_used_price),0) AS limit_price " +
		"FROM " +
			"sales_charge_tickets " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND total_available_price > total_used_price " +		// 利用可能金額が 1以上
			"AND date_trunc('day', limit_date) = CAST(/*date*/ AS timestamp) - CAST('1 days' AS INTERVAL) " +		// 利用期限 前日に期限切れ
			"AND goods_id = /*goodsId*/ "		// 商品ID
	)
	@Arguments( { "companyCd", "officeCd", "date", "goodsId" })
	public Long selectLimitChargeTicketPrice( Integer companyCd, Integer officeCd, Timestamp date, String goodsId );

}
