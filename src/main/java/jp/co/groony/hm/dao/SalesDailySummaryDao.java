/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.SalesDailySummaryDto;

/**
 * 日別売上集計DAO
 * @author s.miki
 *
 */
@S2Dao(bean=SalesDailySummaryDto.class)
public interface SalesDailySummaryDao {

	/**
	 * @return
	 */
	public SalesDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDate
	 * @return
	 */
	@Sql("select sales_daily_summary.office_cd,"
			+ "sum(total_sales) total_sales, "
			+ "sum(cash_sales) cash_sales, "
			+ "sum(credit_sales) credit_sales, "
			+ "sum(ticket_sell_sales) ticket_sell_sales, "
			+ "sum(nominate_tech_sales) nominate_tech_sales, "
			+ "sum(free_tech_sales) free_tech_sales, "
			+ "sum(ticket_sales) ticket_sales, "
			+ "sum(store_sell_sales) store_sell_sales, "
			+ "sum(company_sales) company_sales, "
			+ "sum(nominate_sales) nominate_sales, "
			+ "sum(entrance_price_sales) entrance_price_sales, "
			+ "sum(cancellation_price_sales) cancellation_price_sales, "
			+ "sum(total_postage) total_postage, "
			+ "sum(total_settlement_fee) total_settlement_fee, "
			+ "sum(new_customert_sales) new_customert_sales, "
			+ "sum(repeat_customert_sales) repeat_customert_sales, "
			+ "sum(sex_female_customer_sales) sex_female_customer_sales, "
			+ "sum(sex_man_customer_sales) sex_man_customer_sales, "
			+ "sum(sex_other_customer_sales) sex_other_customer_sales, "
			+ "sum(CASE WHEN open_date = /*open_date_end*/ THEN before_receivable ELSE 0 END) before_receivable, "
			+ "sum(payment_receivable) payment_receivable, "
			+ "sum(discount) discount, "
			+ "sum(discount_count) discount_count, "
			+ "sum(discount_coupon) discount_coupon, "
			+ "sum(discount_coupon_count) discount_coupon_count, "
			+ "sum(discount_point) discount_point, "
			+ "sum(discount_point_count) discount_point_count, "
			+ "sum(discount_company) discount_company, "
			+ "sum(discount_company_count) discount_company_count, "
			+ "max(consumption_tax_rate) consumption_tax_rate, "
			+ "sum(consumption_tax) consumption_tax, "
			+ "sum(total_visitor_count) total_visitor_count, "
			+ "sum(sales_visitor_count) sales_visitor_count, "
			+ "sum(new_customert_count) new_customert_count, "
			+ "sum(repeat_customert_count) repeat_customert_count,  "
			+ "sum(sex_female_count) sex_female_count, "
			+ "sum(sex_man_count) sex_man_count, "
			+ "sum(sex_other_count) sex_other_count, "
			+ "sum(nominate_tech_count) nominate_tech_count, "
			+ "sum(free_tech_count) free_tech_count, "
			+ "sum(store_sell_count) store_sell_count, "
			+ "sum(company_sales_count) company_sales_count, "
			+ "sum(ticket_sales_count) ticket_sales_count, "
			+ "sum(use_ticket_count) use_ticket_count, "
			+ "sum(sales_proceeds_taxfree) sales_proceeds_taxfree, "
			+ "sum(stay_time_total) stay_time_total, "
			+ "sum(stay_time_standard) stay_time_standard, "
			+ "sum(use_ticket) use_ticket, "
			+ "sum(nominate_tech_cash_sales) nominate_tech_cash_sales, "
			+ "sum(nominate_tech_credit_sales) nominate_tech_credit_sales, "
			+ "sum(nominate_tech_ticket_sell_sales) nominate_tech_ticket_sell_sales, "
			+ "sum(free_tech_cash_sales) free_tech_cash_sales, "
			+ "sum(free_tech_credit_sales) free_tech_credit_sales, "
			+ "sum(free_tech_ticket_sell_sales) free_tech_ticket_sell_sales, "
			+ "sum(ticket_cash_sales) ticket_cash_sales, "
			+ "sum(ticket_credit_sales) ticket_credit_sales, "
			+ "sum(ticket_ticket_sell_sales) ticket_ticket_sell_sales, "
			+ "sum(store_sell_cash_sales) store_sell_cash_sales, "
			+ "sum(store_sell_credit_sales) store_sell_credit_sales, "
			+ "sum(store_sell_ticket_sell_sales) store_sell_ticket_sell_sales, "
			+ "sum(company_cash_sales) company_cash_sales, "
			+ "sum(company_credit_sales) company_credit_sales, "
			+ "sum(company_ticket_sell_sales) company_ticket_sell_sales, "
			+ "sum(nominate_cash_sales) nominate_cash_sales, "
			+ "sum(nominate_credit_sales) nominate_credit_sales, "
			+ "sum(nominate_ticket_sell_sales) nominate_ticket_sell_sales, "
			+ "sum(entrance_price_cash_sales) entrance_price_cash_sales, "
			+ "sum(entrance_price_credit_sales) entrance_price_credit_sales, "
			+ "sum(entrance_price_ticket_sell_sales) entrance_price_ticket_sell_sales, "
			+ "sum(cancellation_price_cash_sales) cancellation_price_cash_sales, "
			+ "sum(cancellation_price_credit_sales) cancellation_price_credit_sales, "
			+ "sum(cancellation_price_ticket_sell_sales) cancellation_price_ticket_sell_sales, "
			+ "sum(nominate_tech_cash_count) nominate_tech_cash_count, "
			+ "sum(nominate_tech_credit_count) nominate_tech_credit_count, "
			+ "sum(nominate_tech_ticket_sell_count) nominate_tech_ticket_sell_count, "
			+ "sum(free_tech_cash_count) free_tech_cash_count, "
			+ "sum(free_tech_credit_count) free_tech_credit_count, "
			+ "sum(free_tech_ticket_sell_count) free_tech_ticket_sell_count, "
			+ "sum(store_sell_cash_count) store_sell_cash_count, "
			+ "sum(store_sell_credit_count) store_sell_credit_count, "
			+ "sum(store_sell_ticket_sell_count) store_sell_ticket_sell_count, "
			+ "sum(company_sales_cash_count) company_sales_cash_count, "
			+ "sum(company_sales_credit_count) company_sales_credit_count, "
			+ "sum(company_sales_ticket_sell_count) company_sales_ticket_sell_count, "
			+ "sum(discount_all) discount_all, "
			+ "sum(discount_all_count) discount_all_count, "
			+ "sum(tech_discount) tech_discount, "
			+ "sum(store_sell_discount) store_sell_discount, "
			+ "sum(ticket_discount) ticket_discount, "
			+ "sum(tech_discount_coupon) tech_discount_coupon, "
			+ "sum(store_sell_discount_coupon) store_sell_discount_coupon, "
			+ "sum(ticket_discount_coupon) ticket_discount_coupon "
			+ ", sum(discount_kokyaku_mileage) discount_kokyaku_mileage "
			+ ", sum(discount_kokyaku_mileage_count) discount_kokyaku_mileage_count "
			+ ", sum(nominate_tech_sales_tax) nominate_tech_sales_tax "
			+ ", sum(free_tech_sales_tax) free_tech_sales_tax "
			+ ", sum(ticket_sales_tax) ticket_sales_tax "
			+ ", sum(store_sell_sales_tax) store_sell_sales_tax "
			+ ", sum(company_sales_tax) company_sales_tax "
			+ ", sum(nominate_sales_tax) nominate_sales_tax "
			+ ", sum(entrance_price_sales_tax) entrance_price_sales_tax "
			+ ", sum(cancellation_price_sales_tax) cancellation_price_sales_tax "
			+ ", sum(new_customert_sales_tax) new_customert_sales_tax "
			+ ", sum(repeat_customert_sales_tax) repeat_customert_sales_tax "
			+ ", sum(sex_female_customer_sales_tax) sex_female_customer_sales_tax "
			+ ", sum(sex_man_customer_sales_tax) sex_man_customer_sales_tax "
			+ ", sum(sex_other_customer_sales_tax) sex_other_customer_sales_tax "
			+ ", sum(in_consumption_tax) in_consumption_tax "
			+ ", sum(out_consumption_tax) out_consumption_tax "
			+ ", sum(cash_sales_tax) cash_sales_tax "
			+ ", sum(credit_sales_tax) credit_sales_tax "
			+ ", sum(ticket_sell_sales_tax) ticket_sell_sales_tax "
			+ ", sum(payment_receivable_tax) payment_receivable_tax "
			+ ", sum(receivable_sales) receivable_sales "
			+ ", sum(receivable_sales_tax) receivable_sales_tax "
			+ ", sum(cancel_count) cancel_count "
			+ ", sum(again_count) again_count "
			+ ", sum(kokyaku_regist_count_of_lm) AS kokyaku_regist_count_of_lm "
			+ ", sum(CASE WHEN open_date = /*open_date_end*/ THEN kokyaku_regist_sum_of_lm ELSE 0 END) AS kokyaku_regist_sum_of_lm "
			+ ", 0 AS mail_regist_count "
			+ ", sum(CASE WHEN open_date = /*open_date_end*/ THEN mail_regist_count ELSE 0 END) AS mail_regist_summary "
		+ "from "
			+ "sales_daily_summary "
		+ "inner join tenpo_group_mapping "
		+ "on sales_daily_summary.office_cd = tenpo_group_mapping.office_cd "
		+ "where "
			+ "sales_daily_summary.company_cd = /*company_cd*/0 and "
			+ "/*IF tenpo_group_no != null*/ tenpo_group_mapping.tenpo_group_no = /*tenpo_group_no*/0 and /*END*/"
			+ "sales_daily_summary.open_date >= /*open_date_start*/'00000000' and "
			+ "sales_daily_summary.open_date <= /*open_date_end*/'00000000' "
		+ "group by sales_daily_summary.office_cd "
		+ "order by sales_daily_summary.office_cd "
		+ "/*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/")
	@Arguments({ "company_cd", "tenpo_group_no", "open_date_start", "open_date_end", "dispCntFrom", "dispCnt" })
	public List<SalesDailySummaryDto> selectById(Integer companyCd, Integer tenpoGroupNo, String openDateStart, String openDateEnd, int dispCntFrom, int dispCnt);

	/**
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param openDateStart
	 * @param openDateEnd
	 * @return
	 */
	@Sql("select count(1) "
		+ "from "
			+ "sales_daily_summary "
		+ "inner join tenpo_group_mapping "
		+ "on sales_daily_summary.office_cd = tenpo_group_mapping.office_cd "
		+ "where "
			+ "sales_daily_summary.company_cd = /*company_cd*/0 and "
			+ "/*IF tenpo_group_no != null*/ tenpo_group_mapping.tenpo_group_no = /*tenpo_group_no*/0 and /*END*/"
			+ "sales_daily_summary.open_date >= /*open_date_start*/'00000000' and "
			+ "sales_daily_summary.open_date <= /*open_date_end*/'00000000' ")
	@Arguments({ "company_cd", "tenpo_group_no", "open_date_start", "open_date_end" })
	public int countById(Integer companyCd, Integer tenpoGroupNo, String openDateStart, String openDateEnd);

	/**
	 * 主キーで取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "open_date" })
	public SalesDailySummaryDto selectByPKey(Integer companyCd ,Integer officeCd ,String openDate);

	/**
	 * @param salesDailySummaryDto
	 * @return
	 */
	public int insert(SalesDailySummaryDto salesDailySummaryDto);

	/**
	 * @param salesDailySummaryDto
	 * @return
	 */
	public int update(SalesDailySummaryDto salesDailySummaryDto);

	/**
	 * @param salesDailySummaryDto
	 * @return
	 */
	public int delete(SalesDailySummaryDto salesDailySummaryDto);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"sales_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate);

	/**
	 * 売掛金本日残高取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"SELECT before_receivable " +
			"FROM sales_daily_summary " +
			"WHERE company_cd = /*companyCd*/ "+
			"AND office_cd = /*officeCd*/ " +
			"AND open_date = /*openDate*/; ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public Long selectBeforeReceivable(Integer companyCd, Integer officeCd,	String openDate);

	/*
	 * テンポラリテーブル関連
	 */

	//売上テンポラリ(hmma02103_stask_sales_temp)
	/**
	 * 売上テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_sales_temp AS " +
			"SELECT " +
				"sal.*, " +
				"salt.cash_consumption_tax, salt.credit_consumption_tax, salt.ticket_consumption_tax, salt.receivable_consumption_tax " +
			"FROM " +
				"sales sal " +
			"left outer join sales_tax salt " +
			"on (salt.company_cd = sal.company_cd and salt.office_cd = sal.office_cd and salt.term_id = sal.sal_term_id and salt.sales_no = sal.sales_no) " +
			"WHERE " +
				"sal.company_cd = /*companyCd*/ " +
				"/*IF officeCd != null*/ AND sal.office_cd = /*officeCd*/ /*END*/ " +
				"AND tochar(sal.sal_open_date, 'yyyymmdd') between /*start_openDate*/ and /*end_openDate*/ ")
	@Arguments({"companyCd", "officeCd", "start_openDate", "end_openDate"})
	public void createHmma02103STaskSalesTemp(Integer companyCd, Integer officeCd, String start_openDate, String end_openDate);
	/**
	 * 売上テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_sales_temp " +
			"ADD CONSTRAINT hmma02103_stask_sales_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_term_id, sales_no) ")
	public void createHmma02103STaskSalesTempPkey();

	/**
	 * 売上テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_sales_temp_open_date " +
			"ON hmma02103_stask_sales_temp " +
			"USING btree " +
			"(company_cd, office_cd, sal_open_date)"
			)
	public void createIdxHmma02103StaskSalesTempOpenDate();

	/**
	 * 売上テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_sales_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskSalesTemp();

	/**
	 * 売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_sales_temp ")
	public void deleteHmma02103STaskSalesTemp();

	//売上明細テンポラリ(hmma02103_stask_sales_details_temp)
	/**
	 * 売上明細テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_sales_details_temp AS " +
			"SELECT " +
				"sd.*, " +
				"sdt.consumption_tax, " +
				"sdt.consumption_tax_rate " +
			"FROM " +
				"sales_details sd " +
			"INNER JOIN " +
				"hmma02103_stask_sales_temp s " +
			"ON " +
				"sd.company_cd = s.company_cd " +
				"AND sd.office_cd = s.office_cd " +
				"AND sd.sad_term_id = s.sal_term_id " +
				"AND sd.sales_no = s.sales_no " +
			"left outer join sales_details_tax sdt " +
			"on (sdt.company_cd = sd.company_cd and sdt.office_cd = sd.office_cd and sdt.term_id = sd.sad_term_id and sdt.sales_no = sd.sales_no and sdt.sales_details_no = sd.sales_details_no) " +
			"WHERE " +
				"sd.company_cd = /*companyCd*/ " +
				"AND sd.office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd" })
	public void createHmma02103STaskSalesDetailsTemp(Integer companyCd, Integer officeCd);
	/**
	 * 売上明細テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_sales_details_temp " +
			"ADD CONSTRAINT hmma02103_stask_sales_details_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sad_term_id, sales_no, sales_details_no) ")
	public void createHmma02103STaskSalesDetailsTempPkey();

	/**
	 * 売上明細テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_sales_details_temp_sales_no " +
			"ON hmma02103_stask_sales_details_temp " +
			"USING btree " +
			"(company_cd, office_cd, sad_term_id, sales_no)"
		)
	public void createIdxHmma02103StaskSalesDetailsTempSalesNo();

	/**
	 * 売上明細テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_sales_details_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskSalesDetailsTemp();


	/**
	 * 売上明細テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_sales_details_temp ")
	public void deleteHmma02103STaskSalesDetailsTemp();

	//スタッフ売上テンポラリ(hmma02103_stask_sales_staff_temp)
	/**
	 * スタッフ売上テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_sales_staff_temp AS " +
			"SELECT " +
				"ss.*, " +
				"sst.consumption_tax " +
			"FROM " +
				"sales_staff ss " +
			"INNER JOIN " +
				"hmma02103_stask_sales_temp s " +
			"ON " +
				"ss.company_cd = s.company_cd " +
				"AND ss.office_cd = s.office_cd " +
				"AND ss.term_id = s.sal_term_id " +
				"AND ss.sales_no = s.sales_no " +
			"INNER JOIN " +
				"sales_staff_tax sst " +
			"ON " +
				"ss.company_cd = sst.company_cd " +
				"AND ss.office_cd = sst.office_cd " +
				"AND ss.term_id = sst.term_id " +
				"AND ss.sales_staff_no = sst.sales_staff_no " +
				"AND ss.regist_kbn = sst.regist_kbn " +
			"WHERE " +
				"ss.company_cd = /*companyCd*/ " +
				"AND ss.office_cd = /*officeCd*/ ")
	@Arguments({"companyCd", "officeCd" })
	public void createHmma02103STaskSalesStaffTemp(Integer companyCd, Integer officeCd);
	/**
	 * スタッフ売上テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_sales_staff_temp " +
			"ADD CONSTRAINT hmma02103_stask_sales_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, sales_staff_no, regist_kbn) ")
	public void createHmma02103STaskSalesStaffTempPkey();

	/**
	 * スタッフ売上テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_sales_staff_temp_sales_ha_user_id " +
			"ON hmma02103_stask_sales_staff_temp " +
			"USING btree " +
			"(company_cd, office_cd, term_id, sales_no, sales_details_no, ha_user_id)"
			)
	public void createIdxHmma02103StaskSalesStaffTempSalesHaUserId();

	/**
	 * スタッフ売上テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_sales_staff_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskSalesStaffTemp();

	/**
	 * スタッフ売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_sales_staff_temp ")
	public void deleteHmma02103STaskSalesStaffTemp();

	//予約テンポラリ(hmma02103_stask_reservation_temp)
	/**
	 * 予約テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_reservation_temp AS " +
			"SELECT " +
				"r.* " +
			"FROM " +
				"reservation r " +
			"INNER JOIN " +
				"hmma02103_stask_sales_temp sal " +
			"ON " +
				"r.company_cd = sal.company_cd " +
				"AND r.sal_office_cd = sal.office_cd " +
				"AND r.sal_term_id = sal.sal_term_id " +
				"AND r.sales_no = sal.sales_no " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.sal_office_cd = /*officeCd*/ " +
				"AND r.delete_flag = false ")
	@Arguments({"companyCd", "officeCd" })
	public void createHmma02103STaskReservationTemp(Integer companyCd, Integer officeCd);
	/**
	 * 予約テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_reservation_temp " +
			"ADD CONSTRAINT hmma02103_stask_reservation_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, reservation_cd) ")
	public void createHmma02103STaskReservationTempPkey();

	/**
	 * 予約テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_reservation_temp_sales_no " +
			"ON hmma02103_stask_reservation_temp " +
			"USING btree " +
			"(company_cd, sal_office_cd, sal_term_id, sales_no)"
		)
	public void createIdxHmma02103StaskReservationTempSalesNo();

	/**
	 * 予約テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_reservation_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskReservationTemp();

	/**
	 * 予約テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_reservation_temp ")
	public void deleteHmma02103STaskReservationTemp();

	//予約施術担当者テンポラリ(hmma02103_stask_reservation_staff_temp)
	/**
	 * 予約施術担当者テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_reservation_staff_temp AS " +
			"SELECT " +
				"rs.* " +
			"FROM " +
				"reservation_staff rs " +
			"INNER JOIN " +
				"hmma02103_stask_reservation_temp r " +
			"ON " +
				"rs.company_cd = r.company_cd " +
				"AND rs.office_cd = r.office_cd " +
				"AND rs.term_id = r.term_id " +
				"AND rs.reservation_cd = r.reservation_cd " +
			"WHERE " +
				"rs.company_cd = /*companyCd*/ " +
				"AND rs.delete_flg = false ")
	@Arguments({"companyCd"})
	public void createHmma02103STaskReservationStaffTemp(Integer companyCd);
	/**
	 * 予約施術担当者テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_reservation_staff_temp " +
			"ADD CONSTRAINT hmma02103_stask_reservation_staff_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, term_id, reservation_cd, ha_user_id) ")
	public void createHmma02103STaskReservationStaffTempPkey();

	/**
	 * 予約施術担当者テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_reservation_staff_temp_reservation_user_id " +
			"ON hmma02103_stask_reservation_staff_temp " +
			"USING btree " +
			"(company_cd, office_cd, term_id, reservation_cd, ha_user_id)"
		)
	public void createIdxHmma02103StaskReservationStaffTempReservationUserId();

	/**
	 * 予約施術担当者テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_reservation_staff_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskReservationStaffTemp();

	/**
	 * 予約施術担当者テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_reservation_staff_temp ")
	public void deleteHmma02103STaskReservationStaffTemp();

	//商品（期間化）テンポラリ(hmma02103_stask_goods_of_period_temp)
	/**
	 * 商品（期間化）テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_goods_of_period_temp AS " +
			"SELECT " +
				"gop1.* " +
			"FROM " +
				"goods_of_period gop1 " +
			"INNER JOIN ( " +
				"SELECT " +
					"company_cd, gds_goods_id, MAX(op_start_date) AS op_start_date " +
				"FROM " +
					"goods_of_period " +
				"WHERE " +
					"company_cd = /*companyCd*/ " +
				"GROUP BY " +
					"company_cd, gds_goods_id " +
			") gop2 " +
			"ON " +
				"gop1.company_cd = gop2.company_cd " +
				"AND gop1.gds_goods_id = gop2.gds_goods_id " +
				"AND gop1.op_start_date = gop2.op_start_date " +
			"WHERE " +
				"gop1.company_cd = /*companyCd*/ ")
	@Arguments({"companyCd"})
	public void createHmma02103STaskGoodsOfPeriodTemp(Integer companyCd);
	/**
	 * 商品（期間化）テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_goods_of_period_temp " +
			"ADD CONSTRAINT hmma02103_stask_goods_of_period_temp_pkey " +
			"PRIMARY KEY(company_cd, gds_goods_id, op_start_date) ")
	public void createHmma02103STaskGoodsOfPeriodTempPkey();

	/**
	 * 商品（期間化）テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_goods_of_period_temp_gds_goods_id " +
			"ON hmma02103_stask_goods_of_period_temp " +
			"USING btree " +
			"(company_cd, gds_goods_id)"
		)
	public void createIdxHmma02103StaskGoodsOfPeriodTempGdsGoodsId();

	/**
	 * 商品（期間化）テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_goods_of_period_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskGoodsOfPeriodTemp();


	/**
	 * 商品（期間化）テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_goods_of_period_temp ")
	public void deleteHmma02103STaskGoodsOfPeriodTemp();

	//スタッフ売上テンポラリ(hmma02103_stask_sal_head_count_temp)
	/**
	 * スタッフ売上テンポラリ作成
	 */
	@Sql(	"CREATE TEMPORARY TABLE hmma02103_stask_sal_head_count_temp AS " +
			"SELECT " +
			"  company_cd, " +
			"  office_cd, " +
			"  sal_kaiin_no, " +
			"  SUM(sal_head_count) AS sal_head_count, " +
			"  SUM( " +
			"    CASE WHEN sal_open_date <= to_timestamp(/*openDate*/, 'YYYYMMDD') + '-1 years' " +
			"      THEN 1 " +
			"      ELSE 0 " +
			"    END " +
			"  ) > 0 AS ichinenmae_flg, " +
			"  SUM( " +
			"    CASE WHEN sal_open_date > to_timestamp(/*openDate*/, 'YYYYMMDD') + '-1 years' " +
			"           AND to_char(sal_open_date, 'yyyymmdd') < /*openDate*/ " +
			"      THEN 1 " +
			"      ELSE 0 " +
			"    END " +
			"  ) > 0 AS kako1nen_flag " +
			"FROM sales " +
			"WHERE company_cd = /*companyCd*/ " +
			"AND office_cd = /*officeCd*/ " +
			"AND to_char(sal_open_date, 'yyyymmdd') <= /*openDate*/ " +
			"AND sal_kaiin_no IS NOT NULL " +
			"GROUP BY company_cd, office_cd, sal_kaiin_no ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public void createHmma02103STaskSalHeadCountTemp(Integer companyCd, Integer officeCd, String openDate);
	/**
	 * スタッフ売上テンポラリ主キー作成
	 */
	@Sql(	"ALTER TABLE hmma02103_stask_sal_head_count_temp " +
			"ADD CONSTRAINT hmma02103_stask_sal_head_count_temp_pkey " +
			"PRIMARY KEY(company_cd, office_cd, sal_kaiin_no) ")
	public void createHmma02103STaskSalHeadCountTempPkey();

	/**
	 * スタッフ売上テンポラリindex
	 */
	@Sql(
			"CREATE INDEX idx_hmma02103_stask_sal_head_count_temp_office_cd " +
			"ON hmma02103_stask_sal_head_count_temp " +
			"USING btree " +
			"(company_cd, office_cd)"
		)
	public void createIdxHmma02103StaskSalHeadCountTempOfficeCd();

	/**
	 * スタッフ売上テンポラリ VACUUM ANALYZE
	 */
	@Sql(
			"VACUUM ANALYZE hmma02103_stask_sal_head_count_temp"
			)
	public void createVacuumAnalyzeHmma02103StaskSalHeadCountTemp();


	/**
	 * スタッフ売上テンポラリ削除
	 */
	@Sql("DROP TABLE IF EXISTS hmma02103_stask_sal_head_count_temp ")
	public void deleteHmma02103STaskSalHeadCountTemp();

	/**
	 * 指定日のメール登録数取得
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"SELECT COALESCE(mail_regist_count,0) AS mail_regist_count " +
			"FROM sales_daily_summary " +
			"WHERE company_cd = /*companyCd*/ "+
			"AND office_cd = /*officeCd*/ " +
			"AND open_date = /*openDate*/; ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public Integer selectMailRegistSummary(Integer companyCd, Integer officeCd,	String openDate);
}
