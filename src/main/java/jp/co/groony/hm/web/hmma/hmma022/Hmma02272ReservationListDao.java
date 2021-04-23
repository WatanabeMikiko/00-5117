package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * Hmma02272予約一覧集計Dao
 * AMサロン様カスタマイズ
 * @author shirokawa
 */
@S2Dao(bean=Hmma02272ReservationListDto.class)
public interface Hmma02272ReservationListDao {

	/**
	 * Hmma02272予約一覧集計
	 * @return
	 */
	@Sql(	"SELECT " +
				"r.company_cd, " +
				"r.office_cd, " +
				"r.term_id, " +
				"r.reservation_cd, " +
				"r.reservation_date, " +
				"r.completed_flag, " +
				"COALESCE(k.kya_name, r.kya_name) AS kya_name, " +
				"k.kya_birthday, " +
				"CASE WHEN r.completed_flag THEN sdg.gds_goods_name ELSE rdg.gds_goods_name END AS gds_goods_name, " +
				"COALESCE(sd.sad_sale_proceeds, 0) AS sad_sale_proceeds, " +
				"COALESCE(sd.sad_sale_proceeds_cash, 0) AS sad_sale_proceeds_cash, " +
				"COALESCE(sd.sad_sale_proceeds_credit, 0) AS sad_sale_proceeds_credit, " +
				"COALESCE(sd.sad_sale_proceeds_ticket, 0) AS sad_sale_proceeds_ticket, " +
				"COALESCE(sd.sad_sale_proceeds_receivable, 0) AS sad_sale_proceeds_receivable, " +
				"COALESCE(hp.receivable_cash, 0) AS receivable_cash, " +
				"COALESCE(hp.receivable_credit, 0) AS receivable_credit, " +
				"COALESCE(hp.receivable_ticket, 0) AS receivable_ticket, " +
				"COALESCE(hp.receivable_completed_flg, true) AS receivable_completed_flg, " +
				"COALESCE(cancel_data.return_price, 0) AS return_price " +
			"FROM " +
				"reservation r " +
			"LEFT JOIN " +
				"kokyaku k " +
			"ON " +
				"k.company_cd = /*companyCd*/ " +
				"AND r.company_cd = k.company_cd " +
				"AND r.kaiin_no = k.kya_kaiin_no " +
			"LEFT JOIN " +
				"reservation_details rd " +
			"ON " +
				"rd.company_cd = /*companyCd*/ " +
				"AND NOT r.completed_flag " +
				"AND r.company_cd = rd.company_cd " +
				"AND r.office_cd = rd.office_cd " +
				"AND r.term_id = rd.term_id " +
				"AND r.reservation_cd = rd.reservation_cd " +
			"LEFT JOIN " +
				"goods rdg " +
			"ON " +
				"rdg.company_cd = /*companyCd*/ " +
				"AND rd.company_cd = rdg.company_cd " +
				"AND rd.goods_id = rdg.gds_goods_id " +
			"LEFT JOIN " +
				"sales_details sd " +
			"ON " +
				"sd.company_cd = /*companyCd*/ " +
				"AND r.completed_flag " +
				"AND r.company_cd = sd.company_cd " +
				"AND r.sal_office_cd = sd.office_cd " +
				"AND r.sal_term_id = sd.sad_term_id " +
				"AND r.sales_no = sd.sales_no " +
			"LEFT JOIN " +
				"hire_purchase hp " +
			"ON " +
				"hp.company_cd = /*companyCd*/ " +
				"AND sd.company_cd = hp.company_cd " +
				"AND sd.office_cd = hp.office_cd " +
				"AND sd.sad_term_id = hp.term_id " +
				"AND sd.sales_no = hp.sales_no " +
				"AND sd.sales_details_no = hp.sales_details_no " +
			"LEFT JOIN " +
				"goods sdg " +
			"ON " +
				"sdg.company_cd = /*companyCd*/ " +
				"AND sd.company_cd = sdg.company_cd " +
				"AND sd.sad_goods_id = sdg.gds_goods_id " +
			"LEFT JOIN ( " +
				"SELECT " +
					"r2.company_cd, " +
					"r2.office_cd, " +
					"r2.term_id, " +
					"r2.reservation_cd, " +
					"(COALESCE(SUM(s.sal_sale_proceeds), 0) * -1) - COALESCE(SUM(s2.sal_sale_proceeds), 0) AS return_price " +
				"FROM " +
					"reservation r2 " +
				"LEFT JOIN " +
					"reservation_details rd2 " +
				"ON " +
					"rd2.company_cd = /*companyCd*/ " +
					"AND NOT r2.completed_flag " +
					"AND r2.company_cd = rd2.company_cd " +
					"AND r2.office_cd = rd2.office_cd " +
					"AND r2.term_id = rd2.term_id " +
					"AND r2.reservation_cd = rd2.reservation_cd " +
				"LEFT JOIN " +
					"sales_details sd2 " +
				"ON " +
					"sd2.company_cd = /*companyCd*/ " +
					"AND r2.completed_flag " +
					"AND r2.company_cd = sd2.company_cd " +
					"AND r2.sal_office_cd = sd2.office_cd " +
					"AND r2.sal_term_id = sd2.sad_term_id " +
					"AND r2.sales_no = sd2.sales_no " +
				"LEFT JOIN " +
					"sales_course_tickets sct " +
				"ON " +
					"sct.company_cd = /*companyCd*/ " +
					"AND sd2.company_cd = sct.company_cd " +
					"AND sd2.office_cd = sct.sales_office_cd " +
					"AND sd2.sad_term_id = sct.sales_term_id " +
					"AND sd2.sales_no = sct.sales_no " +
					"AND sd2.sales_details_no = sct.sales_details_no " +
				"LEFT JOIN " +
					"sales s " +
				"ON " +
					"s.company_cd = /*companyCd*/ " +
					"AND sct.company_cd = s.company_cd " +
					"AND sct.cancel_office_cd = s.office_cd " +
					"AND sct.cancel_term_id = s.sal_term_id " +
					"AND sct.cancel_sales_no = s.sales_no " +
				"LEFT JOIN " +
					"sales s2 " +
				"ON " +
					"s2.company_cd = /*companyCd*/ " +
					"AND s.company_cd = s2.company_cd " +
					"AND s.office_cd = s2.office_cd " +
					"AND s.sal_term_id = s2.sal_term_id " +
					"AND s.sal_group_no = s2.sal_group_no " +
					"AND NOT s.sales_no = s2.sales_no " +
				"WHERE " +
					"r2.company_cd = /*companyCd*/ " +
					"AND r2.office_cd = /*officeCd*/ " +
					"AND r2.new_reservation_form_flag  " +
					"AND date_trunc('day', r2.reservation_date) BETWEEN date_trunc('day', cast(/*startDate*/ AS timestamp)) AND date_trunc('day', cast(/*endDate*/ AS timestamp)) " +
				"GROUP BY " +
					"r2.company_cd, " +
					"r2.office_cd, " +
					"r2.term_id, " +
					"r2.reservation_cd " +
			") cancel_data  " +
			"ON " +
				"r.company_cd = cancel_data.company_cd " +
				"AND r.office_cd = cancel_data.office_cd " +
				"AND r.term_id = cancel_data.term_id " +
				"AND r.reservation_cd = cancel_data.reservation_cd " +
			"WHERE " +
				"r.company_cd = /*companyCd*/ " +
				"AND r.office_cd = /*officeCd*/ " +
				"AND r.new_reservation_form_flag  " +
				"AND NOT (rd.company_cd IS NULL AND sd.company_cd IS NULL) " +
				"AND date_trunc('day', r.reservation_date) BETWEEN date_trunc('day', cast(/*startDate*/ AS timestamp)) AND date_trunc('day', cast(/*endDate*/ AS timestamp)) " +
			"ORDER BY " +
				"r.reg_date ASC ")
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<Hmma02272ReservationListDto> selectHmma02272ReservationList(Integer companyCd, Integer officeCd, Timestamp startDate, Timestamp endDate);

}
