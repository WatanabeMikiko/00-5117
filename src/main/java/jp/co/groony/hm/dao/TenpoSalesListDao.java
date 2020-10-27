/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Date;
import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.TenpoSalesListDto;

/**
 * 店舗別売上一覧DAO
 * @author kakuta
 *
 */
@S2Dao(bean=TenpoSalesListDto.class)
public interface TenpoSalesListDao {

	/**
	 * 店舗別売上一覧取得
	 * @author kakuta
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.of_name " +												//店舗名
				", COALESCE(s2.hanbaikingaku, 0) as hanbai_kingaku " +		//販売金額
				", COALESCE(s2.kaiyaku_henpin, 0) as kaiyaku_henpin " +		//解約・返品
				", COALESCE(-s2.urikake, 0) as urikake  " +					//売掛金（預かり金種売上）※マイナス表示
				", COALESCE(hpd3.urikake_nyukin, 0) as urikake_nyukin " +	//売掛入金金額
				", COALESCE(s2.point_waribiki, 0) as point_waribiki " +		//ポイント割引
			"FROM office o " +
	
			"FULL JOIN ( " +
				"SELECT " +
					"s.company_cd " +
					", s.office_cd " +
					", SUM(CASE WHEN s.sal_returned_resheet_no = 0 THEN s.sal_sale_proceeds ELSE 0 END) as hanbaikingaku " +
					", SUM(CASE WHEN s.sal_returned_resheet_no != 0 THEN s.sal_sale_proceeds ELSE 0 END) as kaiyaku_henpin " +
					", SUM(s.sal_sale_proceeds_receivable) as urikake " +
					", SUM(s.sal_use_point) as point_waribiki " +
				"FROM sales s " +
				"WHERE s.company_cd = /*companyCd*/327 " +
				"AND s.sal_open_date BETWEEN /*startDate*/'2016/09/01' AND /*endDate*/'2016/09/30' " +
				"GROUP BY s.company_cd, s.office_cd " +
			") s2 " +
			"ON o.company_cd = s2.company_cd " +
			"AND o.office_cd = s2.office_cd " +
	
			"FULL JOIN ( " +
				"SELECT " +
					"hpd2.company_cd " +
					", hpd2.office_cd " +
					", SUM(hpd2.receivable_cash + hpd2.receivable_credit + hpd2.receivable_ticket + " +
						"hpd2.receivable_remittance + hpd2.receivable_transfer + hpd2.receivable_change) AS urikake_nyukin " +
				"FROM ( " +
					"SELECT " +
						"hpd.company_cd " +
						", hpd.office_cd " +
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
						", hpid.receivable_cash " +
						", hpid.receivable_credit " +
						", hpid.receivable_ticket " +
						", hpid.receivable_remittance " +
						", hpid.receivable_transfer " +
						", hpid.receivable_change " +
					"FROM hire_purchase_import_details hpid " +

					"WHERE hpid.company_cd = /*companyCd*/327 " +
					"AND hpid.receivable_date BETWEEN /*startDate*/'2016/09/01' AND /*endDate*/'2016/09/30' " +
				") hpd2 " +
				"GROUP BY hpd2.company_cd, hpd2.office_cd " +
			") hpd3 " +
			"ON o.company_cd = hpd3.company_cd " +
			"AND o.office_cd = hpd3.office_cd "+
	
			"WHERE o.company_cd = /*companyCd*/327 " +
			"ORDER BY o.of_sort_no "
		)
	@Arguments({"companyCd", "startDate", "endDate"})
	public List<TenpoSalesListDto> selectById(Integer companyCd, Date startDate, Date endDate);
}
