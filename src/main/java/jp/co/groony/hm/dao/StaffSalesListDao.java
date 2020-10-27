/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.StaffSalesListDto;

/**
 * スタッフ別売上一覧DAO
 * @author kakuta
 *
 */
@S2Dao(bean=StaffSalesListDto.class)
public interface StaffSalesListDao {

	
	@Sql(
			"WITH hu AS ( " +
				"SELECT " +
					"huop1.* " +
				"FROM hansoku_user_of_period huop1 " +
				"INNER JOIN ( " +
					"SELECT " +
						"company_cd " +
						", ha_user_id, MIN(op_start_date) AS op_start_date " +
						", tenpo_group_no " +
					"FROM hansoku_user_of_period " +
					"WHERE company_cd = /*companyCd*/327 " +
					"AND op_start_date <= /*endDate*/'2016/11/21' " +
					"AND op_end_date >= /*startDate*/'2016/11/21' " +
					"GROUP BY company_cd, ha_user_id, tenpo_group_no " +
				") huop2 " +
				"ON huop1.company_cd = huop2.company_cd " +
				"AND huop1.ha_user_id = huop2.ha_user_id " +
				"AND huop1.op_start_date = huop2.op_start_date " +
			") " +
			"SELECT * FROM (" +
				"SELECT " +
					"CASE " + 
						"WHEN ohu.of_name IS NOT NULL THEN " +
							"ohu.of_name " +
						"WHEN s.office_cd IS NOT NULL THEN " +
							"(SELECT of_name " +
							"FROM office " +
							"WHERE company_cd = s.company_cd " +
							"AND office_cd = s.office_cd) " +
						"WHEN hpd3.office_cd IS NOT NULL THEN " +
							"(SELECT of_name " +
							"FROM office " +
							"WHERE company_cd = hpd3.company_cd " +
							"AND office_cd = hpd3.office_cd) " +
						"ELSE " +
							"'　' " +
					"END AS of_name " +											//店舗名
					", CASE " +
						"WHEN ohu.ha_user_name IS NOT NULL THEN " +
							"ohu.ha_user_name " +
						"WHEN s.ha_user_id IS NOT NULL THEN " +
							"(SELECT ha_user_name " +
							"FROM hansoku_user " +
							"WHERE company_cd = s.company_cd " +
							"AND ha_user_id = s.ha_user_id) " +
						"WHEN hpd3.sal_ha_user_id IS NOT NULL THEN " +
							"(SELECT ha_user_name " +
							"FROM hansoku_user " +
							"WHERE company_cd = hpd3.company_cd " +
							"AND ha_user_id = hpd3.sal_ha_user_id) " +
						"ELSE " +
							"'　' " +
					"END AS ha_user_name " +									//スタッフ名
					", COALESCE(s.hanbaikingaku, 0) as hanbai_kingaku " +		//販売金額
					", COALESCE(s.kaiyaku_henpin, 0) as kaiyaku_henpin " +		//解約・返品
					", COALESCE(-s.urikake, 0) as urikake " +					//売掛金（預かり金種売上）※マイナス表示
					", COALESCE(hpd3.urikake_nyukin, 0) as urikake_nyukin " +	//売掛入金金額
					", COALESCE(s.point_waribiki, 0) as point_waribiki " +		//ポイント割引
					", CASE " +
						"WHEN ohu.of_sort_no IS NOT NULL THEN " +
							"ohu.of_sort_no " +
						"WHEN s.office_cd IS NOT NULL THEN " +
							"(SELECT of_sort_no " +
							"FROM office " +
							"WHERE company_cd = s.company_cd " +
							"AND office_cd = s.office_cd) " +
						"WHEN hpd3.office_cd IS NOT NULL THEN " +
							"(SELECT of_sort_no " +
							"FROM office " +
							"WHERE company_cd = hpd3.company_cd " +
							"AND office_cd = hpd3.office_cd) " +
						"ELSE " +
							"null " +
						"END AS of_sort_no " +
					", CASE " +
						"WHEN hudo.dsp_order IS NOT NULL THEN " +
							"dsp_order " +
						"WHEN s.office_cd IS NOT NULL THEN " +
							"(SELECT dsp_order " +
							"FROM ha_user_dsp_order " +
							"WHERE company_cd = s.company_cd " +
							"AND office_cd = s.office_cd " +
							"AND ha_user_id = s.ha_user_id) " +
						"WHEN hpd3.sal_ha_user_id IS NOT NULL THEN " +
							"(SELECT dsp_order " +
							"FROM ha_user_dsp_order " +
							"WHERE company_cd = hpd3.company_cd " +
							"AND office_cd = hpd3.office_cd " +
							"AND ha_user_id = hpd3.sal_ha_user_id) " +
						"ELSE " +
							"null " +
						"END AS dsp_order " +
				"FROM ( " +
					"SELECT " +
						"o.company_cd " +
						", o.office_cd " +
						", o.of_name " +
						", o.of_sort_no " +
						", hu.ha_user_id " +
						", hu.ha_user_name " +
					"FROM office o " +
	
					"INNER JOIN tenpo_group_mapping tgm " +
					"ON o.company_cd = tgm.company_cd " +
					"AND o.office_cd = tgm.office_cd " +
					"AND tgm.company_cd = /*companyCd*/327 " +
	
					"INNER JOIN hu " +
					"ON hu.company_cd = tgm.company_cd " +
					"AND hu.tenpo_group_no = tgm.tenpo_group_no " +
					"AND hu.company_cd = /*companyCd*/327 " +
	
					"WHERE o.company_cd = /*companyCd*/327 " +
	
					"UNION " +
	
					"SELECT " +
						"o.company_cd " +
						", o.office_cd " +
						", o.of_name " +
						", o.of_sort_no " +
						", hu.ha_user_id " +
						", hu.ha_user_name " +
					"FROM office o " +
	
					"INNER JOIN ha_user_help huh " +
					"ON o.company_cd = huh.company_cd " +
					"AND o.office_cd = huh.help_office_cd " +
					"AND huh.company_cd = /*companyCd*/327 "+
					"AND huh.help_date BETWEEN /*startDate*/'2016/09/01' AND /*endDate*/'2016/09/30' " +
	
					"INNER JOIN hu " +
					"ON hu.company_cd = huh.company_cd " +
					"AND hu.ha_user_id = huh.ha_user_id " +
					"AND hu.company_cd = /*companyCd*/327 " +
	
					"WHERE o.company_cd = /*companyCd*/327 " +
				") ohu " +
	
				"LEFT JOIN ha_user_dsp_order hudo " +
				"ON hudo.company_cd = ohu.company_cd  " +
				"AND hudo.office_cd = ohu.office_cd " +
				"AND hudo.ha_user_id = ohu.ha_user_id " +
	
				"FULL JOIN ( " +
					"SELECT " +
						"s.company_cd " +
						", s.office_cd " +
						", ss.ha_user_id " +
						", SUM(CASE WHEN sal_returned_resheet_no = 0 THEN ss.sale_proceeds - ss.sale_proceeds_charge ELSE 0 END) as hanbaikingaku " +
						", SUM(CASE WHEN sal_returned_resheet_no != 0 THEN ss.sale_proceeds - ss.sale_proceeds_charge ELSE 0 END) as kaiyaku_henpin " +
						", SUM(ss.sale_proceeds_receivable) as urikake " +
						", SUM(ss.use_point) as point_waribiki " +
					"FROM sales s " +
	
					"INNER JOIN sales_staff ss " +
					"ON s.company_cd = ss.company_cd " +
					"AND s.office_cd = ss.office_cd " +
					"AND s.sal_term_id = ss.term_id " +
					"AND s.sales_no = ss.sales_no " +
					"AND ss.company_cd = /*companyCd*/327 " +
					"AND ss.sales_details_no IS NOT NULL " +
	
					"WHERE s.company_cd = /*companyCd*/327 " +
					"AND sal_open_date BETWEEN /*startDate*/'2016/09/01' AND /*endDate*/'2016/09/30' " +
					"GROUP BY s.company_cd, s.office_cd, ss.ha_user_id " +
				") s " +
				"ON ohu.company_cd = s.company_cd " +
				"AND ohu.office_cd = s.office_cd " +
				"AND ohu.ha_user_id = s.ha_user_id " +
	
				"FULL JOIN ( " +
					"SELECT " +
						"hpd2.company_cd " +
						", hpd2.office_cd " +
						", hpd2.sal_ha_user_id " +
						", SUM(hpd2.receivable_cash + hpd2.receivable_credit + hpd2.receivable_ticket + " +
							"hpd2.receivable_remittance + hpd2.receivable_transfer + hpd2.receivable_change) AS urikake_nyukin " +
					"FROM ( " +
						"SELECT " +
							"hpd.company_cd " +
							", hpd.office_cd  " +
							", s.sal_ha_user_id " +
							", hpd.receivable_cash " +
							", hpd.receivable_credit " +
							", hpd.receivable_ticket " +
							", hpd.receivable_remittance " +
							", hpd.receivable_transfer " +
							", hpd.receivable_change " +
						"FROM hire_purchase_details hpd " +
	
						"INNER JOIN sales s " +
						"ON s.company_cd = hpd.company_cd " +
						"AND s.office_cd = hpd.office_cd " +
						"AND s.sal_term_id = hpd.term_id " +
						"AND s.sales_no = hpd.sales_no " +
	
						"WHERE hpd.company_cd = /*companyCd*/327 " +
						"AND hpd.receivable_date BETWEEN /*startDate*/'2016/09/01' AND /*endDate*/'2016/09/30' " +
	
						"UNION ALL " +
	
						"SELECT " +
							"hpid.company_cd " +
							", hpid.office_cd " +
							", hpi.sales_goods_tantou_id AS sal_ha_user_id " +
							", hpid.receivable_cash " +
							", hpid.receivable_credit " +
							", hpid.receivable_ticket " +
							", hpid.receivable_remittance " +
							", hpid.receivable_transfer " +
							", hpid.receivable_change " +
						"FROM hire_purchase_import_details hpid " +
	
						"INNER JOIN hire_purchase_import hpi " +
						"ON hpi.company_cd = hpid.company_cd " +
						"AND hpi.office_cd = hpid.office_cd " +
						"AND hpi.hire_purchase_import_no = hpid.hire_purchase_import_no " +
	
						"WHERE hpid.company_cd = /*companyCd*/327 " +
						"AND hpid.receivable_date BETWEEN /*startDate*/'2016/09/01' AND /*endDate*/'2016/09/30' " +
					") hpd2 " +
					"GROUP BY hpd2.company_cd, hpd2.office_cd, hpd2.sal_ha_user_id " +
				") hpd3 " +
				"ON ohu.company_cd = hpd3.company_cd " +
				"AND ohu.office_cd = hpd3.office_cd " +
				"AND ohu.ha_user_id = hpd3.sal_ha_user_id " +
			") ssl " +
			"ORDER BY ssl.of_sort_no, ssl.dsp_order "
		)
	@Arguments({"companyCd", "startDate", "endDate"})
	public List<StaffSalesListDto> selectById(Integer companyCd, Date startDate, Date endDate);
}
