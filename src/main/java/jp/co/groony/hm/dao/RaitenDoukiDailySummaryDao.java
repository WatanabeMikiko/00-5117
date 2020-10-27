/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.RaitenDoukiDailySummaryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 日別初回来店動機集計 Dao
 * @author a.satou
 *
 */
@S2Dao(bean=RaitenDoukiDailySummaryDto.class)
public interface RaitenDoukiDailySummaryDao {

	/**
	 * @return
	 */
	public RaitenDoukiDailySummaryDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param itemCd
	 * @param openDate
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "hanyou_cd", "item_cd", "open_date" })
	public RaitenDoukiDailySummaryDto selectById(Integer companyCd, Integer officeCd, String hanyouCd, String itemCd, String openDate);

	/**
	 * 指定された店舗の日別 初回来店動機 登録
	 * @author a.satou
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(
			  " INSERT INTO raiten_douki_daily_summary"
			+ " ("
			+        " company_cd"
			+       ", office_cd"
			+       ", hanyou_cd"
			+       ", item_cd"
			+       ", open_date"
			+       ", item_name"
			+       ", dsp_order"
			+       ", insurance_route_disp_flag"
			+       ", car_insurance_new_disp_flag"
			+       ", visit_count_cali_other"
			+       ", visit_count_cali"
			+       ", reg_user"
			+       ", reg_date"
			+       ", upd_user"
			+       ", upd_date"
			+ " )"
			+ " WITH v_sales AS ("
			+      " SELECT s.company_cd"
			+            ", s.office_cd"
			+            ", s.sal_term_id"
			+            ", s.sales_no"
			+            ", s.kya_douki"
			+            ", s.sal_kaiin_no"
			+        " FROM hmma02103_stask_sales_temp s"
			+       " INNER JOIN first_visit_open_date f"
			+          " ON f.company_cd = s.company_cd"
			+         " AND f.office_cd = s.office_cd"
			+         " AND f.kaiin_no = s.sal_kaiin_no"
			+         " AND f.fv_open_date = s.sal_open_date"
			+       " WHERE s.company_cd = /*companyCd*/"
			+         " AND s.office_cd = /*officeCd*/"
			+         " AND s.sal_open_date = TO_DATE(/*openDate*/, 'YYYYMMDD')"
			+         " AND s.kya_douki IS NOT NULL" // 初回来店動機の設定あり
			+         " AND s.sal_returned_open_date IS NULL" // 返品を除外
			+         " AND s.sal_head_count > 0" // チケット解約を除く
			+         " AND NOT EXISTS"
			+             " (" // 返品元を除外
			+             " SELECT 1"
			+               " FROM sales z"
			+              " WHERE z.company_cd = s.company_cd"
			+                " AND z.sal_returned_office_cd = s.office_cd"
			+                " AND z.sal_returned_term_id = s.sal_term_id"
			+                " AND z.sal_returned_resheet_no = s.sales_no"
			+             " )"
			+         " AND NOT EXISTS"
			+             " (" // 売掛金支払を除く
			+              " SELECT 1"
			+                " FROM hire_purchase_details h"
			+               " WHERE h.company_cd = s.company_cd"
			+                 " AND h.receivable_office_cd = s.office_cd"
			+                 " AND h.receivable_term_id = s.sal_term_id"
			+                 " AND h.receivable_sales_no = s.sales_no"
			+             " )"
			+         " AND NOT EXISTS"
			+             " (" // 売掛金支払(インポート)を除く
			+              " SELECT 1"
			+                " FROM hire_purchase_import_details i"
			+               " WHERE i.company_cd = s.company_cd"
			+                 " AND i.receivable_office_cd = s.office_cd"
			+                 " AND i.receivable_term_id = s.sal_term_id"
			+                 " AND i.receivable_sales_no = s.sales_no"
			+             " )"
			+ " )"
			+ " SELECT a.company_cd"
			+       ", a.office_cd"
			+       ", a.hanyou_cd"
			+       ", a.item_cd"
			+       ", a.open_date"
			+       ", a.item_name"
			+       ", a.dsp_order"
			+       ", a.insurance_route_disp_flag"
			+       ", a.car_insurance_new_disp_flag"
			+       ", CASE WHEN a.new_patient_disp_flag = true THEN COALESCE(b.visitor_count, 0) ELSE 0 END"
			+       ", CASE WHEN a.car_insurance_new_disp_flag = true THEN COALESCE(c.visitor_count, 0) ELSE 0 END"
			+       ", 'system'"
			+       ", current_timestamp"
			+       ", 'system'"
			+       ", current_timestamp"
			+   " FROM ("
			+         " SELECT chm.company_cd"
			+               ", ord.office_cd"
			+               ", chm.hanyou_cd"
			+               ", chm.item_cd"
			+               ", /*openDate*/ AS open_date"
			+               ", chm.item_name"
			+               ", ord.dsp_order"
			+               ", ord.new_patient_disp_flag"
			+               ", ord.insurance_route_disp_flag"
			+               ", ord.car_insurance_new_disp_flag"
			+           " FROM c_hanyou_mast chm"
			+          " INNER JOIN office_raiten_doki ord"
			+             " ON ord.company_cd = chm.company_cd"
			+            " AND ord.hanyou_cd = chm.hanyou_cd"
			+            " AND ord.item_cd = chm.item_cd"
			+          " WHERE chm.company_cd = /*companyCd*/"
			+            " AND ord.office_cd = /*officeCd*/"
			+            " AND chm.hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "'"
			+            " AND ord.dsp_flag = true"
			+        " ) a"
			+   " LEFT JOIN"
			+        " ("
			+         " SELECT x.company_cd"
			+               ", x.office_cd"
			+               ", x.kya_douki"
			+               ", COUNT(x.sal_kaiin_no) AS visitor_count"
			+           " FROM ("
			+                 " SELECT DISTINCT" // ユニーク数算出のため、一旦 DISTINCT する
			+                        " s.company_cd"
			+                       ", s.office_cd"
			+                       ", s.kya_douki"
			+                       ", s.sal_kaiin_no"
			+                   " FROM v_sales s"
			+                  " WHERE NOT EXISTS"
			+                        " ("// 自賠責・労災の商品購入者を除外
			+                         " SELECT 1"
			+                           " FROM hmma02103_stask_sales_details_temp d"
			+                          " WHERE d.company_cd = s.company_cd"
			+                            " AND d.office_cd = s.office_cd"
			+                            " AND d.sad_term_id = s.sal_term_id"
			+                            " AND d.sales_no = s.sales_no"
			+                            " AND d.medical_kbn IN ('3', '4')" // 自賠責・労災
			+                        " )"
			+                " ) x"
			+          " GROUP BY"
			+                " x.company_cd"
			+               ", x.office_cd"
			+               ", x.kya_douki"
			+        " ) b"
			+     " ON b.company_cd = a.company_cd"
			+    " AND b.office_cd = a.office_cd"
			+    " AND b.kya_douki = a.item_cd"
			+   " LEFT JOIN"
			+        " ("
			+         " SELECT x.company_cd"
			+               ", x.office_cd"
			+               ", x.kya_douki"
			+               ", COUNT(x.sal_kaiin_no) AS visitor_count"
			+           " FROM ("
			+                 " SELECT DISTINCT" // ユニーク数算出のため、一旦 DISTINCT する
			+                        " s.company_cd"
			+                       ", s.office_cd"
			+                       ", s.kya_douki"
			+                       ", s.sal_kaiin_no"
			+                   " FROM v_sales s"
			+                  " WHERE EXISTS"
			+                        " ("// 自賠責・労災の商品購入者のみ計上
			+                         " SELECT 1"
			+                           " FROM hmma02103_stask_sales_details_temp d"
			+                          " WHERE d.company_cd = s.company_cd"
			+                            " AND d.office_cd = s.office_cd"
			+                            " AND d.sad_term_id = s.sal_term_id"
			+                            " AND d.sales_no = s.sales_no"
			+                            " AND d.medical_kbn IN ('3', '4')" // 自賠責・労災
			+                        " )"
			+                " ) x"
			+          " GROUP BY"
			+                " x.company_cd"
			+               ", x.office_cd"
			+               ", x.kya_douki"
			+        " ) c"
			+     " ON c.company_cd = a.company_cd"
			+    " AND c.office_cd = a.office_cd"
			+    " AND c.kya_douki = a.item_cd"
		)
	@Arguments( { "companyCd", "officeCd", "openDate"})
	public int insertRaitenDouki(Integer companyCd, Integer officeCd, String openDate);

	/**
	 * 主キーで削除
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	@Sql(	"DELETE " +
			"FROM " +
				"raiten_douki_daily_summary " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
				"AND office_cd = /*officeCd*/ " +
				"AND open_date = /*openDate*/ ")
	@Arguments({"companyCd", "officeCd", "openDate"})
	public int deleteById(Integer companyCd ,Integer officeCd ,String openDate);

	/**
	 * 日別 来院経路 来店動機集計を取得
	 * @param companyCd
	 * @param officeCd
	 * @param hanyouCd
	 * @param openDate
	 * @return
	 */
	@Sql(
			  " SELECT m.company_cd"
			+       ", m.office_cd"
			+       ", m.hanyou_cd"
			+       ", m.item_cd"
			+       ", m.open_date"
			+       ", m.item_name"
			+       ", m.dsp_order"
			+       ", m.insurance_route_disp_flag"
			+       ", m.car_insurance_new_disp_flag"
			+       ", COALESCE(r.visit_count_cali_other, 0) AS visit_count_cali_other"
			+       ", COALESCE(r.visit_count_cali, 0) AS visit_count_cali"
			+   " FROM (" // 未集計日のレコードも件数０で出力するための母体
			+         " SELECT chm.company_cd"
			+               ", ord.office_cd"
			+               ", chm.hanyou_cd"
			+               ", chm.item_cd"
			+               ", to_char(/*startDate*/ ::date + (cast('1 days' AS INTERVAL) * d.days_count), 'YYYYMMDD') as open_date"
			+               ", chm.item_name"
			+               ", ord.dsp_order"
			+               ", ord.insurance_route_disp_flag"
			+               ", ord.car_insurance_new_disp_flag"
			+           " FROM c_hanyou_mast chm"
			+          " INNER JOIN office_raiten_doki ord"
			+             " ON ord.company_cd = chm.company_cd"
			+            " AND ord.hanyou_cd = chm.hanyou_cd"
			+            " AND ord.item_cd = chm.item_cd"
			+               ", days d"
			+          " WHERE chm.company_cd = /*companyCd*/"
			+            " AND ord.office_cd = /*officeCd*/"
			+            " AND chm.hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "'"
			+ "/*IF insuranceRouteDispFlag*/"
			+            " AND ord.insurance_route_disp_flag = true"
			+ "/*END*/"
			+ "/*IF carInsuranceNewDispFlag*/"
			+            " AND ord.car_insurance_new_disp_flag = true"
			+ "/*END*/"
			+            " AND ord.dsp_flag = true"
			+            " AND TO_CHAR(/*startDate*/ ::date + (cast('1 days' AS INTERVAL) * d.days_count), 'YYYYMMDD') BETWEEN /*startDate*/ AND /*endDate*/"
			+        " ) m"
			+   " LEFT JOIN raiten_douki_daily_summary r"
			+     " ON r.company_cd = m.company_cd"
			+    " AND r.office_cd = m.office_cd"
			+    " AND r.hanyou_cd = m.hanyou_cd"
			+    " AND r.item_cd = m.item_cd"
			+    " AND r.open_date = m.open_date"
			+  " ORDER BY"
			+        " m.open_date"
			+       ", m.dsp_order"
		)
	@Arguments({ "companyCd", "officeCd", "startDate", "endDate", "insuranceRouteDispFlag", "carInsuranceNewDispFlag"})
	public List<RaitenDoukiDailySummaryDto> selectVisitorCountList(Integer companyCd, Integer officeCd, String startDate, String endDate, boolean insuranceRouteDispFlag, boolean carInsuranceNewDispFlag);

	/**
	 * 日別 来院経路 来店動機名称を取得
	 * @param companyCd
	 * @param officeCd
	 * @param insuranceRouteDispFlag
	 * @param carInsuranceNewDispFlag
	 * @return
	 */
	@Sql(
			  " SELECT chm.company_cd"
			+       ", ord.office_cd"
			+       ", chm.hanyou_cd"
			+       ", chm.item_cd"
			+       ", chm.item_name"
			+       ", ord.dsp_order"
			+       ", ord.insurance_route_disp_flag"
			+       ", ord.car_insurance_new_disp_flag"
			+   " FROM c_hanyou_mast chm"
			+  " INNER JOIN office_raiten_doki ord"
			+     " ON ord.company_cd = chm.company_cd"
			+    " AND ord.hanyou_cd = chm.hanyou_cd"
			+    " AND ord.item_cd = chm.item_cd"
			+  " WHERE chm.company_cd = /*companyCd*/"
			+    " AND ord.office_cd = /*officeCd*/"
			+    " AND chm.hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "'"
			+ "/*IF insuranceRouteDispFlag*/"
			+    " AND ord.insurance_route_disp_flag = true"
			+ "/*END*/"
			+ "/*IF carInsuranceNewDispFlag*/"
			+    " AND ord.car_insurance_new_disp_flag = true"
			+ "/*END*/"
			+    " AND ord.dsp_flag = true"
			+  " ORDER BY"
			+        " ord.dsp_order"
		)
	@Arguments({ "companyCd", "officeCd", "insuranceRouteDispFlag", "carInsuranceNewDispFlag"})
	public List<RaitenDoukiDailySummaryDto> selectVisitPathNameList(Integer companyCd, Integer officeCd, boolean insuranceRouteDispFlag, boolean carInsuranceNewDispFlag);

	/**
	 * @param raitenDoukiDailySummaryDto
	 * @return
	 */
	public int insert(RaitenDoukiDailySummaryDto raitenDoukiDailySummaryDto);

	/**
	 * @param raitenDoukiDailySummaryDto
	 * @return
	 */
	public int update(RaitenDoukiDailySummaryDto raitenDoukiDailySummaryDto);

	/**
	 * @param raitenDoukiDailySummaryDto
	 * @return
	 */
	public int delete(RaitenDoukiDailySummaryDto raitenDoukiDailySummaryDto);

}
