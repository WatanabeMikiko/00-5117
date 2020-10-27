package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesMailDto;

/**
 * 売上レポートメールDAO
 * @author shirokawa
 */
public interface SalesMailDao {

	/**
	 * 本日の売上レポートメールの集計して取得する
	 * @param companyCd
	 * @param date
	 * @return
	 */
	@Sql(	"SELECT " +
				"o.company_cd, " +																		//会社コード
				"o.office_cd, " +																		//オフィスコード
				"coalesce(o.of_s_name, o.of_name) AS of_name_disp, " +									//表示用店舗名
				"coalesce(st.sal_sale_proceeds, 0) AS today_sales, " +									//本日売上
				"coalesce(st.sal_sale_proceeds, 0) + coalesce(sdst.total_sales, 0) AS month_sales, " +	//月売上
				"coalesce(rt.end_cnt, 0) AS end_cnt, " +												//終了人数
				"coalesce(rt.visit_cnt, 0) AS visit_cnt, " +											//来店人数
				"coalesce(rt.rsv_remain_cnt, 0) AS rsv_remain_cnt " +									//予約残数
			"FROM " +
				"office o " +
			"LEFT JOIN ( " +
				"SELECT " +
					"s.company_cd, " +
					"s.office_cd, " +
					"sum(s.sal_sale_proceeds) AS sal_sale_proceeds " +
				"FROM " +
					"sales s " +
				"WHERE " +
					"s.company_cd = /*companyCd*/ " +
					"AND date_trunc('day', s.sal_open_date) = date_trunc('day', cast(/*date*/ AS date)) " +
					"AND s.sal_returned_flg = '" + HmConst.POS_RETURNED_SAL + "' "+
				"GROUP BY " +
					"s.company_cd, s.office_cd " +
			") st " +
			"ON " +
				"o.company_cd = st.company_cd " +
				"AND o.office_cd = st.office_cd " +
			"LEFT JOIN ( " +
				"SELECT " +
					"r.company_cd, " +
					"r.office_cd, " +
					"count(CASE WHEN r.account_flg THEN 0 ELSE null END) AS end_cnt, " +
					"count(CASE WHEN r.accept_flg AND NOT r.account_flg THEN 0 ELSE null END) AS visit_cnt, " +
					"count(CASE WHEN NOT r.account_flg THEN 0 ELSE null END) AS rsv_remain_cnt " +
				"FROM " +
					"reservation r " +
				"LEFT JOIN " +
					"kokyaku k " +
				"ON " +
					"k.company_cd = /*companyCd*/ " +
					"AND r.company_cd = k.company_cd " +
					"AND r.kaiin_no = k.kya_kaiin_no  " +
				"WHERE " +
					"r.company_cd = /*companyCd*/ " +
					"AND date_trunc('day', r.reservation_date) = date_trunc('day', cast(/*date*/ AS date)) " +
					"AND NOT r.delete_flag " +
					"AND NOT coalesce(k.kya_dummy_flag, false) " +
				"GROUP BY " +
					"r.company_cd, r.office_cd " +
			") rt " +
			"ON " +
				"o.company_cd = rt.company_cd " +
				"AND o.office_cd = rt.office_cd " +
			"LEFT JOIN ( " +
				"/*IF !@jp.co.groony.util.GrDate@isFirstDayOfMonth(date)*/" +
					"SELECT " +
						"sds.company_cd, " +
						"sds.office_cd, " +
						"sum(sds.total_sales) AS total_sales " +
					"FROM " +
						"sales_daily_summary sds " +
					"WHERE " +
						"sds.company_cd = /*companyCd*/ " +
						"AND sds.open_date " +
							"BETWEEN (to_char(cast(/*date*/ AS date), 'YYYYMM') || '01') " +
							"AND (to_char(cast(/*date*/ AS date), 'YYYYMM') || to_char(cast(to_char(cast(/*date*/ AS date), 'DD') AS integer) - 1,'FM00')) " +
					"GROUP BY " +
						"sds.company_cd, sds.office_cd " +
				"--ELSE" +
					"SELECT " +
						"0 AS company_cd, " +
						"0 AS office_cd, " +
						"0 AS total_sales " +
				"/*END*/" +
			") sdst " +
			"ON " +
				"o.company_cd = sdst.company_cd " +
				"AND o.office_cd = sdst.office_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"ORDER BY " +
				"o.of_sort_no, o.office_cd ")
	@Arguments({"companyCd", "date"})
	public List<SalesMailDto> selectSalesMail(Integer companyCd, Date date);

}
