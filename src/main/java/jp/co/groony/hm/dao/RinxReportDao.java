package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.hm.dto.SalesCreditDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;


/**
 * RINX様向け専用帳票データ取得DAO
 * @author t.kitagawa
 */
@S2Dao(bean=RinxReportDto.class)
public interface RinxReportDao {

	/**
	 * 日報・月報における《売上》データを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " WITH v_sales AS ("
			+      " SELECT s.company_cd"
			+            ", s.office_cd"
			+            ", s.sal_term_id AS term_id"
			+            ", s.sales_no"
			+            ", s.sal_kaiin_no AS kya_kaiin_no"
			+            ", s.sal_kya_name"
			+            ", d.sales_details_no"
			+            ", d.koumoku_kbn"
			+            ", d.sad_goods_id AS goods_id"
			+            ", d.sad_sale_proceeds_cash"
			+            ", d.sad_sale_proceeds_credit"
			+            ", d.sad_sale_proceeds_ticket"
			+            ", d.sad_sale_proceeds_receivable"
			+        " FROM sales s"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = s.company_cd"
			+         " AND d.office_cd = s.office_cd"
			+         " AND d.sad_term_id = s.sal_term_id"
			+         " AND d.sales_no = s.sales_no"
			+       " WHERE s.company_cd = /*companyCd*/"
			+         " AND s.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+         " AND s.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+         " AND s.sal_open_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+         " AND s.sal_sale_proceeds != 0"
			+         " AND s.sal_returned_open_date IS NULL"
			+ " )"
			+ " SELECT b.company_cd"
			+       ", b.office_cd"
			+       ", b.term_id"
			+       ", b.sales_no"
			+       ", b.sales_details_no"
			+       ", b.kya_kaiin_no AS kaiin_no"
			+       ", COALESCE(k.kya_name, b.sal_kya_name) AS kya_name"
			+       ", b.koumoku_kbn"
			+       ", b.goods_id"
			+       ", CASE WHEN b.koumoku_kbn IS NULL THEN 'その他' ELSE m.item_name END AS koumoku_kbn_name"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_kbn"
			+       ", b.payment_kbn_name"
			+       ", b.payment_type"
			+       ", b.payment_type_name"
			+       ", b.sale_proceeds"
			+       ", b.total_sale_proceeds"
			+       ", b.useful_flag"
			+       ", b.type_count"
			+   " FROM ("
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.sales_details_no"
			+               ", s.koumoku_kbn"
			+               ", s.goods_id"
			+               ", '0' AS payment_kbn"
			+               ", '現金' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '現金' AS payment_type_name"
			+               ", s.sad_sale_proceeds_cash AS sale_proceeds"
			+               ", s.sad_sale_proceeds_cash AS total_sale_proceeds"
			+               ", 0 AS disp_order"
			+               ", 0 AS type_order"
			+               ", TRUE AS useful_flag"
			+               ", 1 AS type_count"
			+           " FROM v_sales s"
			+          " WHERE s.sad_sale_proceeds_cash != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.sales_details_no"
			+               ", s.koumoku_kbn"
			+               ", s.goods_id"
			+               ", COALESCE(t.card_kbn, '" + HmConst.CARD_KBN_CREDIT_CARD + "')"
			+               ", COALESCE(m.item_name, 'その他') AS paymentd_kbn_name"
			+               ", COALESCE(c.card_type_cd, 0)"
			+               ", COALESCE(c.card_name, 'その他クレジット')"
			+               ", s.sad_sale_proceeds_credit AS sale_proceeds"
			+               ", COALESCE(c.deposit - COALESCE(SUM(d.deposit), 0), s.sad_sale_proceeds_credit) AS total_sale_proceeds"
			+               ", 1 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+               ", TRUE AS useful_flag"
			+               ", dense_rank() over (partition by s.company_cd, s.office_cd, s.term_id, s.sales_no order by COALESCE(c.card_type_cd, 0) asc)"
			+               "+ dense_rank() over (partition by s.company_cd, s.office_cd, s.term_id, s.sales_no order by COALESCE(c.card_type_cd, 0) desc) - 1 AS type_count"
			+           " FROM v_sales s"
			+           " LEFT JOIN sales_credit c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN hire_purchase_details_credit d"
			+          " USING (company_cd, office_cd, term_id, sales_no, card_type_cd)"
			+           " LEFT JOIN card_type t"
			+          " USING (company_cd, card_type_cd)"
			+          " LEFT JOIN hanyou_mast m"
			+             " ON m.item_cd = t.card_kbn"
			+            " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+          " WHERE s.sad_sale_proceeds_credit != 0"
			+          " GROUP BY"
			+                " s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.sales_details_no"
			+               ", s.koumoku_kbn"
			+               ", s.goods_id"
			+               ", t.card_kbn"
			+               ", m.item_name"
			+               ", c.card_type_cd"
			+               ", c.card_name"
			+               ", s.sad_sale_proceeds_credit"
			+               ", c.deposit"
			+               ", t.disp_order"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.sales_details_no"
			+               ", s.koumoku_kbn"
			+               ", s.goods_id"
			+               ", COALESCE(t.ticket_kbn, '')"
			+               ", '商品券'"
			+               ", COALESCE(c.ticket_type_cd, 0)"
			+               ", COALESCE(c.ticket_name, 'その他商品券')"
			+               ", s.sad_sale_proceeds_ticket AS sale_proceeds"
			+               ", COALESCE(c.deposit - COALESCE(c.change, 0), s.sad_sale_proceeds_ticket) AS total_sale_proceeds"
			+               ", 2 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+               ", TRUE AS useful_flag"
			+               ", dense_rank() over (partition by c.company_cd, c.office_cd, c.term_id, c.sales_no order by c.ticket_type_cd asc)"
			+               "+ dense_rank() over (partition by c.company_cd, c.office_cd, c.term_id, c.sales_no order by c.ticket_type_cd desc) - 1 AS type_count"
			+           " FROM v_sales s"
			+           " LEFT JOIN sales_ticket c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN ticket_type t"
			+          " USING (company_cd, ticket_type_cd)"
			+          " WHERE s.sad_sale_proceeds_ticket != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.sales_details_no"
			+               ", s.koumoku_kbn"
			+               ", s.goods_id"
			+               ", '0'"
			+               ", '売掛金'"
			+               ", 0"
			+               ", '売掛金'"
			+               ", s.sad_sale_proceeds_receivable AS sale_proceeds"
			+               ", s.sad_sale_proceeds_receivable AS total_sale_proceeds"
			+               ", 3 AS disp_order"
			+               ", 0 AS type_order"
			+               ", FALSE AS useful_flag"
			+               ", 1 AS type_count"
			+           " FROM v_sales s"
			+          " WHERE s.sad_sale_proceeds_receivable != 0"
			+        " ) b"
			+   " LEFT JOIN kokyaku k"
			+  " USING (company_cd, kya_kaiin_no)"
			+   " LEFT JOIN hanyou_mast m"
			+     " ON m.item_cd = b.koumoku_kbn"
			+    " AND m.hanyou_cd = '" + HmConst.HCD_KOUMOKU_KBN + "'"
			+  " WHERE b.total_sale_proceeds != 0"
			+  " ORDER BY"
			+        " b.sal_kya_name"
			+       ", b.sales_details_no"
			+       ", b.koumoku_kbn"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_type"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectSalesForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報における《売掛金入金》データを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " WITH v_hire_purchase AS ("
			+      " SELECT p.company_cd"
			+            ", p.receivable_office_cd AS office_cd"
			+            ", p.receivable_term_id AS term_id"
			+            ", p.receivable_sales_no AS sales_no"
			+            ", s.sal_kaiin_no AS kya_kaiin_no"
			+            ", s.sal_kya_name"
			+            ", d.koumoku_kbn"
			+            ", d.sad_goods_id AS goods_id"
			+            ", p.receivable_cash"
			+            ", p.receivable_credit"
			+            ", p.receivable_ticket"
			+            ", p.receivable_remittance"
			+            ", p.receivable_transfer"
			+            ", p.receivable_change"
			+            ", 1 AS reg_type"
			+            ", p.office_cd AS src_office_cd"
			+            ", p.term_id AS src_term_id"
			+            ", p.sales_no AS src_sales_no"
			+            ", p.sales_details_no AS src_sales_details_no"
			+            ", NULL AS src_hire_purchase_import_no"
			+            ", p.hp_round_no AS src_hp_round_no"
			+        " FROM hire_purchase_details p"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = p.company_cd"
			+         " AND d.office_cd = p.office_cd"
			+         " AND d.sad_term_id = p.term_id"
			+         " AND d.sales_no = p.sales_no"
			+         " AND d.sales_details_no = p.sales_details_no"
			+       " INNER JOIN sales s"
			+          " ON s.company_cd = d.company_cd"
			+         " AND s.office_cd = d.office_cd"
			+         " AND s.sal_term_id = d.sad_term_id"
			+         " AND s.sales_no = d.sales_no"
			+       " WHERE p.company_cd = /*companyCd*/"
			+         " AND p.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+         " AND p.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+         " AND p.receivable_date = TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+         " AND p.cancel_ticket_flag = FALSE"
			+       " UNION ALL"
			+      " SELECT p.company_cd"
			+            ", p.receivable_office_cd AS office_cd"
			+            ", p.receivable_term_id AS term_id"
			+            ", p.receivable_sales_no AS sales_no"
			+            ", s.kaiin_no AS kya_kaiin_no"
			+            ", NULL"
			+            ", NULL"
			+            ", s.goods_id"
			+            ", p.receivable_cash"
			+            ", p.receivable_credit"
			+            ", p.receivable_ticket"
			+            ", p.receivable_remittance"
			+            ", p.receivable_transfer"
			+            ", p.receivable_change"
			+            ", 2 AS reg_type"
			+            ", p.office_cd AS src_office_cd"
			+            ", NULL AS src_term_id"
			+            ", NULL AS src_sales_no"
			+            ", NULL AS src_sales_details_no"
			+            ", p.hire_purchase_import_no AS src_hire_purchase_import_no"
			+            ", p.hp_round_no AS src_hp_round_no"
			+        " FROM hire_purchase_import_details p"
			+       " INNER JOIN hire_purchase_import s"
			+       " USING (company_cd, office_cd, hire_purchase_import_no)"
			+       " WHERE p.company_cd = /*companyCd*/"
			+         " AND p.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+         " AND p.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+         " AND p.receivable_date = TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+         " AND p.cancel_ticket_flag = FALSE"
			+ " )"
			+ " SELECT b.company_cd"
			+       ", b.office_cd"
			+       ", b.term_id"
			+       ", b.sales_no"
			+       ", b.sales_details_no"
			+       ", b.kya_kaiin_no AS kaiin_no"
			+       ", COALESCE(k.kya_name, b.sal_kya_name) AS kya_name"
			+       ", b.koumoku_kbn"
			+       ", b.goods_id"
			+       ", CASE WHEN b.koumoku_kbn IS NULL THEN 'その他' ELSE m.item_name END AS koumoku_kbn_name"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_kbn"
			+       ", b.payment_kbn_name"
			+       ", b.payment_type"
			+       ", b.payment_type_name"
			+       ", b.sale_proceeds"
			+       ", b.total_sale_proceeds"
			+       ", b.type_count"
			+   " FROM ("
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", '0' AS payment_kbn"
			+               ", '現金' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '現金' AS payment_type_name"
			+               ", p.receivable_cash AS sale_proceeds"
			+               ", p.receivable_cash AS total_sale_proceeds"
			+               ", 0 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " WHERE p.receivable_cash != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", t.card_kbn"
			+               ", m.item_name AS payed_kbn_name"
			+               ", c.card_type_cd"
			+               ", c.card_name"
			+               ", p.receivable_credit AS sale_proceeds"
			+               ", c.deposit AS total_sale_proceeds"
			+               ", 1 AS disp_order"
			+               ", t.disp_order AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " INNER JOIN hire_purchase_details_credit c"
			+             " ON c.company_cd = p.company_cd"
			+            " AND c.office_cd = p.src_office_cd"
			+            " AND c.term_id = p.src_term_id"
			+            " AND c.sales_no = p.src_sales_no"
			+            " AND c.sales_details_no = p.src_sales_details_no"
			+            " AND c.hp_round_no = p.src_hp_round_no"
			+            " AND p.reg_type = 1"
			+          " INNER JOIN card_type t"
			+             " ON t.company_cd = c.company_cd"
			+            " AND t.card_type_cd = c.card_type_cd"
			+          " INNER JOIN hanyou_mast m"
			+             " ON m.item_cd = t.card_kbn"
			+            " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+          " WHERE p.receivable_credit != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", t.card_kbn"
			+               ", m.item_name AS payed_kbn_name"
			+               ", c.card_type_cd"
			+               ", c.card_name"
			+               ", p.receivable_credit AS sale_proceeds"
			+               ", c.deposit AS total_sale_proceeds"
			+               ", 1 AS disp_order"
			+               ", t.disp_order AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " INNER JOIN hire_purchase_import_details_credit c"
			+             " ON c.company_cd = p.company_cd"
			+            " AND c.office_cd = p.src_office_cd"
			+            " AND c.hire_purchase_import_no = p.src_hire_purchase_import_no"
			+            " AND c.hp_round_no = p.src_hp_round_no"
			+            " AND p.reg_type = 2"
			+          " INNER JOIN card_type t"
			+             " ON t.company_cd = c.company_cd"
			+            " AND t.card_type_cd = c.card_type_cd"
			+          " INNER JOIN hanyou_mast m"
			+             " ON m.item_cd = t.card_kbn"
			+            " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+          " WHERE p.receivable_credit != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", t.ticket_kbn"
			+               ", '商品券' AS payed_kbn_name"
			+               ", c.ticket_type_cd"
			+               ", c.ticket_name"
			+               ", p.receivable_ticket AS sale_proceeds"
			+               ", c.deposit AS total_sale_proceeds"
			+               ", 2 AS disp_order"
			+               ", t.disp_order AS type_order"
			+               ", dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY c.ticket_type_cd ASC)"
			+               "+ dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY c.ticket_type_cd DESC) - 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " INNER JOIN hire_purchase_details_ticket d"
			+             " ON d.company_cd = p.company_cd"
			+            " AND d.office_cd = p.src_office_cd"
			+            " AND d.term_id = p.src_term_id"
			+            " AND d.sales_no = p.src_sales_no"
			+            " AND d.sales_details_no = p.src_sales_details_no"
			+            " AND d.hp_round_no = p.src_hp_round_no"
			+            " AND p.reg_type = 1"
			+          " INNER JOIN hire_purchase_sales_ticket c"
			+             " ON c.company_cd = d.company_cd"
			+            " AND c.office_cd = d.receivable_office_cd"
			+            " AND c.term_id = d.receivable_term_id"
			+            " AND c.sales_no = d.receivable_sales_no"
			+          " INNER JOIN ticket_type t"
			+             " ON t.company_cd = c.company_cd"
			+            " AND t.ticket_type_cd = c.ticket_type_cd"
			+          " WHERE p.receivable_ticket != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", t.ticket_kbn"
			+               ", '商品券' AS payed_kbn_name"
			+               ", c.ticket_type_cd"
			+               ", c.ticket_name"
			+               ", p.receivable_ticket AS sale_proceeds"
			+               ", c.deposit AS total_sale_proceeds"
			+               ", 2 AS disp_order"
			+               ", t.disp_order AS type_order"
			+               ", dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY c.ticket_type_cd ASC)"
			+               "+ dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY c.ticket_type_cd DESC) - 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " INNER JOIN hire_purchase_import_details_ticket d"
			+             " ON d.company_cd = p.company_cd"
			+            " AND d.office_cd = p.src_office_cd"
			+            " AND d.hire_purchase_import_no = p.src_hire_purchase_import_no"
			+            " AND d.hp_round_no = p.src_hp_round_no"
			+            " AND p.reg_type = 2"
			+          " INNER JOIN hire_purchase_sales_ticket c"
			+             " ON c.company_cd = d.company_cd"
			+            " AND c.office_cd = d.receivable_office_cd"
			+            " AND c.term_id = d.receivable_term_id"
			+            " AND c.sales_no = d.receivable_sales_no"
			+          " INNER JOIN ticket_type t"
			+             " ON t.company_cd = c.company_cd"
			+            " AND t.ticket_type_cd = c.ticket_type_cd"
			+          " WHERE p.receivable_ticket != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", '0' AS payment_kbn"
			+               ", '送金' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '送金' AS payment_type_name"
			+               ", p.receivable_remittance AS sale_proceeds"
			+               ", p.receivable_remittance AS total_sale_proceeds"
			+               ", 4 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " WHERE p.receivable_remittance != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", '0' AS payment_kbn"
			+               ", '振込' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '振込' AS payment_type_name"
			+               ", p.receivable_transfer AS sale_proceeds"
			+               ", p.receivable_transfer AS total_sale_proceeds"
			+               ", 5 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " WHERE p.receivable_transfer != 0"
			+          " UNION ALL"
			+         " SELECT p.company_cd"
			+               ", p.office_cd"
			+               ", p.term_id"
			+               ", p.sales_no"
			+               ", p.src_sales_details_no AS sales_details_no"
			+               ", p.kya_kaiin_no"
			+               ", p.sal_kya_name"
			+               ", p.koumoku_kbn"
			+               ", p.goods_id"
			+               ", '0' AS payment_kbn"
			+               ", '振替' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '振替' AS payment_type_name"
			+               ", p.receivable_change AS sale_proceeds"
			+               ", p.receivable_change AS total_sale_proceeds"
			+               ", 6 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_hire_purchase p"
			+          " WHERE p.receivable_change != 0"
			+        " ) b"
			+   " LEFT JOIN kokyaku k"
			+  " USING (company_cd, kya_kaiin_no)"
			+   " LEFT JOIN hanyou_mast m"
			+     " ON m.item_cd = b.koumoku_kbn"
			+    " AND m.hanyou_cd = '" + HmConst.HCD_KOUMOKU_KBN + "'"
			+  " ORDER BY"
			+        " b.sal_kya_name"
			+       ", b.sales_details_no"
			+       ", b.koumoku_kbn"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_type"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectReceivableForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報における《現金支出》データを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " SELECT c.merchant_name AS kya_name"
			+       ", c.remarks_name AS goods_name"
			+       ", CASE WHEN c.amount_kbn = '1' THEN -1 ELSE 1 END * SUM(c.amount) AS sale_proceeds"
			+   " FROM cashbook c"
			+  " WHERE c.company_cd = /*companyCd*/"
			+    " AND c.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+    " AND c.create_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+    " AND c.create_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
//			+    " AND c.amount_kbn = '2'"
			+    " AND (c.remarks_name NOT IN ('商品券つり銭', '売上') OR c.remarks_name IS NULL)"
			+    " AND c.delete_flag = FALSE"
			+  " GROUP BY"
			+        " c.merchant_name"
			+       ", c.remarks_name"
			+       ", c.amount_kbn"
			+  " ORDER BY"
			+        " c.merchant_name"
			+       ", c.remarks_name"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectCashbookForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報における《クーリングオフ、中途解約》データを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @param koumokuKbnArray 項目区分
	 * @return
	 */
	@Sql(
			  " WITH v_sales_course_tickets AS ("
			+      " SELECT t.company_cd"
			+            ", t.cancel_office_cd AS office_cd"
			+            ", t.cancel_term_id AS term_id"
			+            ", t.cancel_sales_no AS sales_no"
			+            ", COALESCE(s.sal_kaiin_no, t.kaiin_no) AS kya_kaiin_no"
			+            ", COALESCE(s.sal_kya_name, t.kya_name) AS sal_kya_name"
			+            ", COALESCE(s.sal_open_date, TO_DATE(TO_CHAR(t.reg_date, 'YYYYMMDD'), 'YYYYMMDD')) AS open_date"
			+            ", COALESCE(d.sad_goods_id, t.goods_id) AS goods_id"
			+            ", COALESCE(d.sad_goods_name, t.goods_name) AS goods_name"
			+            ", r.sal_sale_proceeds_cash * -1 AS sal_sale_proceeds_cash"
			+            ", r.sal_sale_proceeds_credit * -1 AS sal_sale_proceeds_credit"
			+            ", r.sal_sale_proceeds_ticket * -1 AS sal_sale_proceeds_ticket"
			+        " FROM sales_course_tickets t"
			+        " LEFT JOIN sales_details d"
			+          " ON d.company_cd = t.company_cd"
			+         " AND d.office_cd = t.office_cd"
			+         " AND d.sad_term_id = t.term_id"
			+         " AND d.sales_no = t.sales_no"
			+         " AND d.sales_details_no = t.sales_details_no"
			+        " LEFT JOIN sales s"
			+          " ON s.company_cd = d.company_cd"
			+         " AND s.office_cd = d.office_cd"
			+         " AND s.sal_term_id = d.sad_term_id"
			+         " AND s.sales_no = d.sales_no"
			+       " INNER JOIN sales r"
			+          " ON r.company_cd = t.company_cd"
			+         " AND r.office_cd = t.cancel_office_cd"
			+         " AND r.sal_term_id = t.cancel_term_id"
			+         " AND r.sales_no = t.cancel_sales_no"
			+       " WHERE t.company_cd = /*companyCd*/"
			+         " AND t.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+         " AND t.cancel_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+         " AND t.cancel_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+         " AND t.sales_cancel_tickets_kbn = 1"
			+ " /*IF isIncludeNull == true*/"
			+         " AND (d.koumoku_kbn IS NULL OR d.koumoku_kbn IN /*koumokuKbnArray*/('11', '12', '13', '14', '15', '20', '21', '22', '23', '24', '30', '31'))"
			+ " /*END*/"
			+ " /*IF isIncludeNull == false*/"
			+         " AND d.koumoku_kbn IS NOT NULL"
			+         " AND d.koumoku_kbn IN /*koumokuKbnArray*/('11', '12', '13', '14', '15', '20', '21', '22', '23', '24', '30', '31')"
			+ " /*END*/"
			+ " )"
			+ " SELECT b.company_cd"
			+       ", b.office_cd"
			+       ", b.kya_kaiin_no AS kaiin_no"
			+       ", COALESCE(k.kya_name, b.sal_kya_name) AS kya_name"
			+       ", b.goods_id"
			+       ", COALESCE(g.gds_goods_name, b.goods_name) AS goods_name"
			+       ", b.open_date"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_kbn"
			+       ", b.payment_kbn_name"
			+       ", b.payment_type"
			+       ", b.payment_type_name"
			+       ", b.sale_proceeds"
			+   " FROM ("
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", '0' AS payment_kbn"
			+               ", '現金' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '現金' AS payment_type_name"
			+               ", s.sal_sale_proceeds_cash AS sale_proceeds"
			+               ", 0 AS disp_order"
			+               ", 0 AS type_order"
			+           " FROM v_sales_course_tickets s"
			+          " WHERE s.sal_sale_proceeds_cash != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", COALESCE(t.card_kbn, '" + HmConst.CARD_KBN_CREDIT_CARD + "')"
			+               ", COALESCE(m.item_name, 'その他') AS paymentd_kbn_name"
			+               ", COALESCE(c.card_type_cd, 0)"
			+               ", COALESCE(c.card_name, 'その他クレジット')"
			+               ", COALESCE(c.deposit * -1, s.sal_sale_proceeds_credit) AS sale_proceeds"
			+               ", 1 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+           " FROM v_sales_course_tickets s"
			+           " LEFT JOIN sales_credit c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN card_type t"
			+          " USING (company_cd, card_type_cd)"
			+           " LEFT JOIN hanyou_mast m"
			+             " ON m.item_cd = t.card_kbn"
			+            " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+          " WHERE s.sal_sale_proceeds_credit != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.kya_kaiin_no"
			+               ", s.sal_kya_name"
			+               ", s.goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", COALESCE(t.ticket_kbn, '')"
			+               ", '商品券' AS paymentd_kbn_name"
			+               ", COALESCE(c.ticket_type_cd, 0)"
			+               ", COALESCE(c.ticket_name, 'その他商品券')"
			+               ", COALESCE((c.deposit - COALESCE(c.change, 0)) * -1, s.sal_sale_proceeds_ticket) AS sale_proceeds"
			+               ", 2 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+           " FROM v_sales_course_tickets s"
			+           " LEFT JOIN sales_ticket c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN ticket_type t"
			+          " USING (company_cd, ticket_type_cd)"
			+          " WHERE s.sal_sale_proceeds_ticket != 0"
			+        " ) b"
			+   " LEFT JOIN kokyaku k"
			+  " USING (company_cd, kya_kaiin_no)"
			+   " LEFT JOIN goods g"
			+     " ON g.company_cd = b.company_cd"
			+    " AND g.gds_goods_id = b.goods_id"
			+  " ORDER BY"
			+        " b.open_date"
			+       ", COALESCE(k.kya_name, b.sal_kya_name)"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_type"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "koumokuKbnArray", "isIncludeNull"})
	public List<RinxReportDto> selectCancelForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray, boolean isIncludeNull);

	/**
	 * 日報・月報における《クーリングオフ、中途解約》の返品分のデータを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " WITH v_base AS ("
			+      " SELECT d.company_cd"
			+            ", d.office_cd"
			+            ", d.sad_term_id AS term_id"
			+            ", d.sales_no"
			+            ", d.sales_details_no"
			+            ", s.sal_open_date AS open_date"
			+            ", s.sal_kaiin_no AS kya_kaiin_no"
			+            ", s.sal_kya_name AS kya_name"
			+            ", d.sad_goods_id AS goods_id"
			+            ", d.sad_goods_name AS goods_name"
			+            ", -1 * d.sad_sale_proceeds_cash AS sale_proceeds_cash"
			+            ", -1 * d.sad_sale_proceeds_credit AS sale_proceeds_credit"
			+            ", -1 * d.sad_sale_proceeds_ticket AS sale_proceeds_ticket"
			+            ", -1 * d.sad_sale_proceeds_receivable AS sale_proceeds_receivable"
			+            ", s.office_cd AS hp_office_cd"
			+            ", s.sal_term_id AS hp_term_id"
			+            ", s.sales_no AS hp_sales_no"
			+            ", h.sales_details_no as hp_sales_details_no"
			+        " FROM sales r"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = r.company_cd"
			+         " AND d.office_cd = r.office_cd"
			+         " AND d.sad_term_id = r.sal_term_id"
			+         " AND d.sales_no = r.sales_no"
			+       " INNER JOIN sales s"
			+          " ON s.company_cd = r.company_cd"
			+         " AND s.office_cd = r.sal_returned_office_cd"
			+         " AND s.sal_term_id = r.sal_returned_term_id"
			+         " AND s.sales_no = r.sal_returned_resheet_no"
			+       " INNER JOIN sales_details h"
			+          " ON h.company_cd = s.company_cd"
			+         " AND h.office_cd = s.office_cd"
			+         " AND h.sad_term_id = s.sal_term_id"
			+         " AND h.sales_no = s.sales_no"
			+         " AND h.sad_goods_id = d.sad_goods_id"
			+         " AND h.sad_other_goods_no = d.sad_other_goods_no"
			+       " WHERE r.company_cd = /*companyCd*/"
			+         " AND r.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+         " AND r.sal_returned_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+         " AND r.sal_returned_open_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+         " AND r.sales_tickets_kbn = '2'"
			+ " ) , v_sales AS ("
			+      " SELECT company_cd"
			+            ", office_cd"
			+            ", term_id"
			+            ", sales_no"
			+            ", sales_details_no"
			+            ", open_date"
			+            ", kya_kaiin_no"
			+            ", kya_name"
			+            ", goods_id"
			+            ", goods_name"
			+            ", sale_proceeds_cash"
			+            ", sale_proceeds_credit"
			+            ", sale_proceeds_ticket"
			+        " FROM v_base"
			+       " UNION ALL"
			+      " SELECT h.company_cd"
			+            ", h.office_cd"
			+            ", h.term_id"
			+            ", h.sales_no"
			+            ", h.sales_details_no"
			+            ", b.open_date"
			+            ", b.kya_kaiin_no"
			+            ", b.kya_name"
			+            ", b.goods_id"
			+            ", b.goods_name"
			+            ", h.receivable_cash"
			+            ", h.receivable_credit"
			+            ", h.receivable_ticket"
			+        " FROM v_base b"
			+       " INNER JOIN hire_purchase h"
			+          " ON h.company_cd = b.company_cd"
			+         " AND h.office_cd = b.hp_office_cd"
			+         " AND h.term_id = b.hp_term_id"
			+         " AND h.sales_no = b.hp_sales_no"
			+         " AND h.sales_details_no = b.hp_sales_details_no"
			+       " WHERE b.sale_proceeds_receivable != 0"
			+ " )"
			+ " SELECT b.company_cd"
			+       ", b.office_cd"
			+       ", b.term_id"
			+       ", b.sales_no"
			+       ", b.sales_details_no"
			+       ", b.kya_kaiin_no AS kaiin_no"
			+       ", COALESCE(k.kya_name, b.kya_name) AS kya_name"
			+       ", b.goods_id"
			+       ", COALESCE(g.gds_goods_name, b.goods_name) AS goods_name"
			+       ", b.open_date"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_kbn"
			+       ", b.payment_kbn_name"
			+       ", b.payment_type"
			+       ", b.payment_type_name"
			+       ", b.sale_proceeds"
			+       ", b.total_sale_proceeds"
			+       ", b.type_count"
			+   " FROM ("
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.sales_details_no"
			+               ", s.kya_kaiin_no"
			+               ", s.kya_name"
			+               ", s.goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", '0' AS payment_kbn"
			+               ", '現金' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '現金' AS payment_type_name"
			+               ", s.sale_proceeds_cash AS sale_proceeds"
			+               ", s.sale_proceeds_cash AS total_sale_proceeds"
			+               ", 0 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_sales s"
			+          " WHERE s.sale_proceeds_cash != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.sales_details_no"
			+               ", s.kya_kaiin_no"
			+               ", s.kya_name"
			+               ", s.goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", COALESCE(t.card_kbn, '" + HmConst.CARD_KBN_CREDIT_CARD + "')"
			+               ", COALESCE(m.item_name, 'その他') AS paymentd_kbn_name"
			+               ", COALESCE(c.card_type_cd, 0)"
			+               ", COALESCE(c.card_name, 'その他クレジット')"
			+               ", s.sale_proceeds_credit AS sale_proceeds"
			+               ", COALESCE(c.deposit * -1, s.sale_proceeds_credit) AS total_sale_proceeds"
			+               ", 1 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+               ", dense_rank() over (partition by s.company_cd, s.office_cd, s.term_id, s.sales_no order by COALESCE(c.card_type_cd, 0) asc)"
			+               "+ dense_rank() over (partition by s.company_cd, s.office_cd, s.term_id, s.sales_no order by COALESCE(c.card_type_cd, 0) desc) - 1 AS type_count"
			+           " FROM v_sales s"
			+           " LEFT JOIN sales_credit c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN card_type t"
			+          " USING (company_cd, card_type_cd)"
			+           " LEFT JOIN hanyou_mast m"
			+             " ON m.item_cd = t.card_kbn"
			+            " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+          " WHERE s.sale_proceeds_credit != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.sales_details_no"
			+               ", s.kya_kaiin_no"
			+               ", s.kya_name"
			+               ", s.goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", COALESCE(t.ticket_kbn, '')"
			+               ", '商品券' AS paymentd_kbn_name"
			+               ", COALESCE(c.ticket_type_cd, 0)"
			+               ", COALESCE(c.ticket_name, 'その他商品券')"
			+               ", s.sale_proceeds_ticket AS sale_proceeds"
			+               ", COALESCE(-1 * (c.deposit - COALESCE(c.change, 0)), s.sale_proceeds_ticket) AS total_sale_proceeds"
			+               ", 2 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+               ", dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY COALESCE(c.ticket_type_cd, 0) ASC)"
			+               "+ dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY COALESCE(c.ticket_type_cd, 0) DESC) - 1 AS type_count"
			+           " FROM v_sales s"
			+           " LEFT JOIN sales_ticket c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN ticket_type t"
			+          " USING (company_cd, ticket_type_cd)"
			+          " WHERE s.sale_proceeds_ticket != 0"
			+         ") b"
			+   " LEFT JOIN kokyaku k"
			+  " USING (company_cd, kya_kaiin_no)"
			+   " LEFT JOIN goods g"
			+     " ON g.company_cd = b.company_cd"
			+    " AND g.gds_goods_id = b.goods_id"
			+  " ORDER BY"
			+        " b.open_date"
			+       ", COALESCE(k.kya_name, b.kya_name)"
			+       ", b.disp_order"
			+       ", b.type_order"
			+       ", b.payment_type"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectReturnForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報における対象期間のお役立ち計を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " SELECT COALESCE(SUM(a.sale_proceeds), 0) AS sale_proceeds"
			+   " FROM ("
			+         " SELECT s.sal_sale_proceeds_cash + s.sal_sale_proceeds_credit + s.sal_sale_proceeds_ticket AS sale_proceeds"
			+           " FROM sales s"
			+          " WHERE s.company_cd = /*companyCd*/"
			+            " AND s.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+            " AND s.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+            " AND s.sal_open_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+            " AND s.sal_returned_open_date IS NULL"
			+          " UNION ALL"
			+         " SELECT s.receivable_cash + s.receivable_credit + s.receivable_ticket + s.receivable_remittance + s.receivable_transfer + s.receivable_change"
			+           " FROM hire_purchase_details s"
			+          " WHERE s.company_cd = /*companyCd*/"
			+            " AND s.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+            " AND s.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+            " AND s.receivable_date = TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+            " AND s.cancel_ticket_flag = FALSE"
			+          " UNION ALL"
			+         " SELECT s.receivable_cash + s.receivable_credit + s.receivable_ticket + s.receivable_remittance + s.receivable_transfer + s.receivable_change"
			+           " FROM hire_purchase_import_details s"
			+          " WHERE s.company_cd = /*companyCd*/"
			+            " AND s.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+            " AND s.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+            " AND s.receivable_date = TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+            " AND s.cancel_ticket_flag = FALSE"
			+        " ) a"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public Integer selectUsefulSalesForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報における対象日時点の売掛金残高を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 対象日
	 * @return
	 */
	@Sql(
			  " SELECT COALESCE(SUM(s.receivable), 0) AS receivable"
			+   " FROM ("
			+         " SELECT a.receivable"
			+           " FROM ("
			+                 " SELECT d.company_cd"
			+                       ", d.office_cd"
			+                       ", d.term_id"
			+                       ", d.sales_no"
			+                       ", d.sales_details_no"
			+                       ", MAX(d.receivable) - SUM(CASE WHEN d.receivable_date <= TO_TIMESTAMP(/*targetDate*/, 'YYYYMMDD') THEN d.receivable_cash + d.receivable_credit + d.receivable_ticket + d.receivable_remittance + d.receivable_transfer + d.receivable_change ELSE 0 END) AS receivable"
			+                   " FROM hire_purchase_details d"
			+                  " INNER JOIN hire_purchase h"
			+                  " USING (company_cd, office_cd, term_id, sales_no, sales_details_no)"
			+                  " WHERE d.company_cd = /*companyCd*/"
			+                    " AND d.office_cd = /*officeCd*/"
			+                    " AND h.handsel_date <= TO_TIMESTAMP(/*targetDate*/, 'YYYYMMDD')"
			+                  " GROUP BY"
			+                        " d.company_cd"
			+                       ", d.office_cd"
			+                       ", d.term_id"
			+                       ", d.sales_no"
			+                       ", d.sales_details_no"
			+                " ) a"
			+          " UNION ALL"
			+         " SELECT a.receivable"
			+           " FROM ("
			+                "  SELECT d.company_cd"
			+                       ", d.office_cd"
			+                       ", d.hire_purchase_import_no"
			+                       ", MAX(d.receivable) - SUM(CASE WHEN d.receivable_date <= TO_TIMESTAMP(/*targetDate*/, 'YYYYMMDD') THEN d.receivable_cash + d.receivable_credit + d.receivable_ticket + d.receivable_remittance + d.receivable_transfer + d.receivable_change ELSE 0 END) AS receivable"
			+                   " FROM hire_purchase_import_details d"
			+                  " INNER JOIN hire_purchase_import h"
			+                  " USING (company_cd, office_cd, hire_purchase_import_no)"
			+                  " WHERE d.company_cd = /*companyCd*/"
			+                    " AND d.office_cd = /*officeCd*/"
			+                    " AND h.handsel_date <= TO_TIMESTAMP(/*targetDate*/, 'YYYYMMDD')"
			+                  " GROUP BY"
			+                        " d.company_cd"
			+                       ", d.office_cd"
			+                       ", d.hire_purchase_import_no"
			+                " ) a"
			+        " ) s"
		)
	@Arguments({"companyCd", "officeCd", "targetDate"})
	public Integer selectRemainRecievableForDailyReport(Integer companyCd, Integer officeCd, String targetDate);

	/**
	 * 日報・月報における対象日時点での現金残高を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param targetDate 対象日
	 * @return
	 */
	@Sql(
			  " SELECT COALESCE(SUM(CASE WHEN amount_kbn = '2' THEN -amount ELSE amount END), 0) AS amount"
			+   " FROM cashbook"
			+  " WHERE company_cd = /*companyCd*/"
			+    " AND office_cd = /*officeCd*/"
			+    " AND create_date <= to_date(/*targetDate*/, 'YYYYMMDD')"
			+    " AND delete_flag = false"
		)
	@Arguments({"companyCd", "officeCd", "targetDate"})
	public Integer selectCashBalanceForDailyReport(Integer companyCd, Integer officeCd, String targetDate);

	/**
	 * 日報・月報における解約による売掛金残高変動を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " SELECT COALESCE(SUM(a.receivable), 0) AS receivable"
			+   " FROM ("
			+         " SELECT receivable"
			+           " FROM hire_purchase_details"
			+          " WHERE company_cd = /*companyCd*/"
			+            " AND office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+            " AND receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+            " AND receivable_date = TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+            " AND cancel_ticket_flag"
			+          " UNION ALL"
			+         " SELECT receivable"
			+           " FROM hire_purchase_import_details"
			+          " WHERE company_cd = /*companyCd*/"
			+            " AND office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+            " AND receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+            " AND receivable_date = TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+            " AND cancel_ticket_flag"
			+        " ) a"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public Integer selectReceivableCancelFluctuationForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報における自店舗紹介件数を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " SELECT COALESCE(SUM(CASE WHEN m.item_value1 = '1' AND o.office_cd   = /*officeCd*/ THEN 1 ELSE 0 END)"
			+               " + SUM(CASE WHEN m.item_value1 = '2' AND m.item_value2 = /*officeCd*/ ::CHAR THEN 1 ELSE 0 END), 0) AS introduction_count"
			+   " FROM kokyaku k"
			+  " INNER JOIN c_hanyou_mast m"
			+     " ON m.company_cd = k.company_cd"
			+    " AND m.item_cd = k.kya_douki"
			+    " AND m.hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "'"
			+  " INNER JOIN kokyaku_office_mapping o"
			+     " ON o.company_cd = k.company_cd"
			+    " AND o.kokyaku_cd = k.kokyaku_cd"
			+  " INNER JOIN first_visit_open_date f"
			+     " ON f.company_cd = o.company_cd"
			+    " AND f.office_cd = o.office_cd"
			+    " AND f.kaiin_no = o.kaiin_no"
			+  " WHERE k.company_cd = /*companyCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+    " AND f.fv_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+    " AND f.fv_open_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public Integer selectIntroductionCountForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 日報・月報におけるアビリティ実来店数を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd] ※日報では null を設定すること
	 * @return
	 */
	@Sql(
			  " SELECT COALESCE(COUNT(a.kya_kaiin_no), 0)"
			+   " FROM ("
			+          " SELECT DISTINCT"
			+                 " k.kya_kaiin_no"
			+                ", CASE WHEN m.item_value1 = '1' THEN 0 ELSE 1 END AS ability_flg"
			+            " FROM sales s"
			+           " INNER JOIN sales_details d"
			+              " ON d.company_cd = s.company_cd"
			+             " AND d.office_cd = s.office_cd"
			+             " AND d.sad_term_id = s.sal_term_id"
			+             " AND d.sales_no = s.sales_no"
			+           " INNER JOIN kokyaku k"
			+              " ON k.company_cd = s.company_cd"
			+             " AND k.kya_kaiin_no = s.sal_kaiin_no"
			+           " INNER JOIN first_visit_open_date f"
			+              " ON f.company_cd = s.company_cd"
			+             " AND f.office_cd = s.office_cd"
			+             " AND f.kaiin_no = s.sal_kaiin_no"
			+           " INNER JOIN c_hanyou_mast m"
			+              " ON m.company_cd = s.company_cd"
			+             " AND m.hanyou_cd = '" + HmConst.HCD_RAITEN_CD + "'"
			+             " AND m.item_cd = k.kya_douki"
			+           " WHERE s.company_cd = /*companyCd*/"
			+             " AND s.office_cd = /*officeCd*/"
			+ " /*IF endDate != null && startDate != endDate*/"
			+             " AND f.fv_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+ " /*IF endDate == null || startDate == endDate*/"
			+             " AND f.fv_open_date = TO_DATE(/*startDate*/, 'YYYYMMDD')"
			+ " /*END*/"
			+             " AND d.koumoku_kbn IN ('11', '12', '13', '14', '15', '30')"
			+             " AND s.sal_returned_open_date IS NULL"
			+             " AND NOT EXISTS ("
			+                             " SELECT 1"
			+                               " FROM sales z"
			+                              " WHERE z.company_cd = s.company_cd"
			+                                " AND z.sal_returned_office_cd = s.office_cd"
			+                                " AND z.sal_returned_term_id = s.sal_term_id"
			+                                " AND z.sal_returned_resheet_no = s.sales_no"
			+                                " AND z.sal_open_date BETWEEN TO_DATE(/*monthStartDate*/, 'YYYYMMDD') AND TO_DATE(/*monthEndDate*/, 'YYYYMMDD')"
			+                            " )"
			+        " ) a"
			+  " WHERE a.ability_flg = 1"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "monthStartDate", "monthEndDate"})
	public Integer selectAbilityVisitorCountForDailyReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String monthStartDate, String monthEndDate);

	/**
	 * [追加表]売掛金入金分配時の端数算出用 SQL
	 */
	static final String FRACTION_CALC =
			"SELECT "+
				"b.kaiinNo AS kaiinNo, "+
				"b.kyaName AS kyaName, "+
				"COALESCE(c.receivablePayment,0) -COALESCE(b.receivablePaymentAllotmentRate,0) AS receivablePaymentdiff, "+
				"e.haUserId, "+
				"e.haUserName, "+
				"b.company_cd, "+
				"b.office_cd, "+
				"b.term_id, "+
				"b.sales_no, "+
				"b.sales_details_no "+
			"FROM ( "+
				"SELECT "+
					"a.kaiinNo, "+
					"a.kyaName, "+
					"COALESCE(SUM(a.receivablePaymentAllotmentRate),0) AS receivablePaymentAllotmentRate, "+
					"a.company_cd, "+
					"a.office_cd, "+
					"a.term_id, "+
					"a.sales_no, "+
					"a.sales_details_no "+
				"FROM ( "+
					"SELECT "+
						"s.sal_kaiin_no AS kaiinNo, "+
						"s.sal_kya_name AS kyaName, "+
						"COALESCE(ROUND(SUM(hd.receivable_cash + hd.receivable_credit + hd.receivable_ticket + hd.receivable_remittance + hd.receivable_transfer + hd.receivable_change) * ss.allotment_rate::numeric,0),0) AS receivablePaymentAllotmentRate, "+
						"h.ha_user_name AS haUserName, "+
						"h.ha_user_id AS haUserId, "+
						"hd.company_cd, "+
						"hd.office_cd, "+
						"hd.term_id, "+
						"hd.sales_no, "+
						"hd.sales_details_no "+
					"FROM ( "+
						"SELECT * "+
						"FROM sales s "+
//						"WHERE sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD') "+ // この条件が含まれると「当月内で発生した売掛金」に限定されてしまうため、条件を削除
//						"AND s.company_cd = /*companyCd*/ "+
						"WHERE s.company_cd = /*companyCd*/ "+
						"AND s.office_cd = /*officeCd*/ "+
						"AND NOT EXISTS ( " +
								"SELECT 1 FROM sales s2 " +
								"WHERE s.company_cd = s2.company_cd " +
								"AND s2.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD') " +	//翌月の解約は売掛入金を残す
								"AND s.office_cd = s2.sal_returned_office_cd " +
								"AND s.sal_term_id = s2.sal_returned_term_id " +
								"AND s.sales_no = s2.sal_returned_resheet_no " +
						") " +
					") s "+

					"INNER JOIN ( "+
						"SELECT * "+
						"FROM sales_details "+
						"WHERE COALESCE(koumoku_kbn, '20') IN /*koumokuKbnArray*/('20', '21', '22', '23', '24') "+	//20:追加、21:追加(お試し後)、22:追加(お試し)、23:追加(CA)、24:追加(CA戻り)
					") sd "+
					"ON  s.company_cd = sd.company_cd "+
					"AND s.office_cd = sd.office_cd "+
					"AND s.sal_term_id = sd.sad_term_id "+
					"AND s.sales_no = sd.sales_no "+

					"INNER JOIN sales_staff ss "+
					"ON  ss.company_cd = sd.company_cd "+
					"AND ss.office_cd = sd.office_cd "+
					"AND ss.term_id = sd.sad_term_id "+
					"AND ss.sales_no = sd.sales_no "+
					"AND ss.sales_details_no = sd.sales_details_no "+

					"INNER JOIN ( "+
						"SELECT * "+
						"FROM hire_purchase_details "+
						"WHERE receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD') "+
					") hd "+
					"ON  sd.company_cd = hd.company_cd "+
					"AND sd.office_cd = hd.office_cd "+
					"AND sd.sad_term_id = hd.term_id "+
					"AND sd.sales_no = hd.sales_no "+
					"AND sd.sales_details_no = hd.sales_details_no "+

					"LEFT JOIN hansoku_user h "+
					"ON  h.company_cd = ss.company_cd "+
					"AND h.ha_user_id = ss.ha_user_id "+

					"WHERE s.company_cd = /*companyCd*/ "+
					"AND s.office_cd = /*officeCd*/ "+
					"GROUP BY "+
						"s.sal_kaiin_no, "+
						"s.sal_kya_name, "+
						"h.ha_user_id, "+
						"h.ha_user_name, "+
						"hd.company_cd, "+
						"hd.office_cd, "+
						"hd.term_id, "+
						"hd.sales_no, "+
						"hd.sales_details_no, "+
						"ss.allotment_rate "+
				") a "+
				"GROUP BY "+
					"a.kaiinNo, "+
					"a.kyaName, "+
					"a.company_cd, "+
					"a.office_cd, "+
					"a.term_id, "+
					"a.sales_no, "+
					"a.sales_details_no "+
			") b "+

			"INNER JOIN ( "+
				"SELECT "+
					"DISTINCT "+
					"s.sal_kaiin_no AS kaiinNo, "+
					"s.sal_kya_name AS kyaName, "+
					"hd.receivablePayment, "+
					"hd.company_cd, "+
					"hd.office_cd, "+
					"hd.term_id, "+
					"hd.sales_no, "+
					"hd.sales_details_no "+
				"FROM ( "+
					"SELECT * "+
					"FROM sales "+
//					"WHERE sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD') "+ // この条件が含まれると「当月内で発生した売掛金」に限定されてしまうため、条件を削除
					"WHERE company_cd = /*companyCd*/ "+
					"AND office_cd = /*officeCd*/ "+
				") s "+
				"INNER JOIN ( "+
					"SELECT * "+
					"FROM sales_details "+
					"WHERE COALESCE(koumoku_kbn, '20') IN  /*koumokuKbnArray*/('20', '21', '22', '23', '24') "+	//20:追加、21:追加(お試し後)、22:追加(お試し)、23:追加(CA)、24:追加(CA戻り)
				") sd "+
				"ON  s.company_cd = sd.company_cd "+
				"AND s.office_cd = sd.office_cd "+
				"AND s.sal_term_id = sd.sad_term_id "+
				"AND s.sales_no = sd.sales_no "+

				"INNER JOIN sales_staff ss "+
				"ON  ss.company_cd = sd.company_cd "+
				"AND ss.office_cd = sd.office_cd "+
				"AND ss.term_id = sd.sad_term_id "+
				"AND ss.sales_no = sd.sales_no "+
				"AND ss.sales_details_no = sd.sales_details_no "+

				"INNER JOIN ( "+
					"SELECT "+
						"COALESCE(SUM(receivable_cash + receivable_credit + receivable_ticket + receivable_remittance + receivable_transfer + receivable_change),0) AS receivablePayment, "+
						"company_cd, "+
						"office_cd, "+
						"term_id, "+
						"sales_no, "+
						"sales_details_no "+
					"FROM hire_purchase_details "+
					"WHERE receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD') "+
					"GROUP BY "+
						"company_cd, "+
						"office_cd, "+
						"term_id, "+
						"sales_no, "+
						"sales_details_no "+
				") hd "+
				"ON  sd.company_cd = hd.company_cd "+
				"AND sd.office_cd = hd.office_cd "+
				"AND sd.sad_term_id = hd.term_id "+
				"AND sd.sales_no = hd.sales_no "+
				"AND sd.sales_details_no = hd.sales_details_no "+

				"WHERE s.company_cd = /*companyCd*/ "+
				"AND s.office_cd = /*officeCd*/ "+
			") c "+
			"ON  b.kaiinNo = c.kaiinNo "+
			"AND b.company_cd = b.company_cd "+
			"AND b.office_cd = b.office_cd "+
			"AND b.term_id = c.term_id "+
			"AND b.sales_no = c.sales_no "+
			"AND b.sales_details_no = c.sales_details_no "+

			"INNER JOIN ( "+
				"SELECT "+
					"d.kaiinNo, "+
					"d.haUserId, "+
					"d.haUserName, "+
					"d.company_cd, "+
					"d.office_cd, "+
					"d.term_id, "+
					"d.sales_no, "+
					"d.sales_details_no "+
				"FROM ( "+
					"SELECT "+
						"RANK() OVER(partition by hd.company_cd,hd.office_cd,hd.term_id,hd.sales_no,hd.sales_details_no order by hud.dsp_order, h.ha_user_id) as rk, "+
						"s.sal_kaiin_no AS kaiinNo, "+
						"h.ha_user_id AS haUserId, "+
						"h.ha_user_name AS haUserName, "+
						"hd.company_cd, "+
						"hd.office_cd, "+
						"hd.term_id, "+
						"hd.sales_no, "+
						"hd.sales_details_no "+
					"FROM ( "+
						"SELECT * "+
						"FROM sales "+
//						"WHERE sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD') "+ // この条件が含まれると「当月内で発生した売掛金」に限定されてしまうため、条件を削除
						"WHERE company_cd = /*companyCd*/ "+
						"AND office_cd = /*officeCd*/ "+
					") s "+

					"INNER JOIN ( "+
						"SELECT * "+
						"FROM sales_details "+
						"WHERE COALESCE(koumoku_kbn, '20') IN /*koumokuKbnArray*/('20', '21', '22', '23', '24') "+	//20:追加、21:追加(お試し後)、22:追加(お試し)、23:追加(CA)、24:追加(CA戻り)
					") sd "+
					"ON  s.company_cd = sd.company_cd "+
					"AND s.office_cd = sd.office_cd "+
					"AND s.sal_term_id = sd.sad_term_id "+
					"AND s.sales_no = sd.sales_no "+

					"INNER JOIN sales_staff ss "+
					"ON  ss.company_cd = sd.company_cd "+
					"AND ss.office_cd = sd.office_cd "+
					"AND ss.term_id = sd.sad_term_id "+
					"AND ss.sales_no = sd.sales_no "+
					"AND ss.sales_details_no = sd.sales_details_no "+

					"INNER JOIN ( "+
						"SELECT * "+
						"FROM hire_purchase_details "+
						"WHERE receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD') "+
					") hd "+
					"ON  sd.company_cd = hd.company_cd "+
					"AND sd.office_cd = hd.office_cd "+
					"AND sd.sad_term_id = hd.term_id "+
					"AND sd.sales_no = hd.sales_no "+
					"AND sd.sales_details_no = hd.sales_details_no "+

					"LEFT JOIN hansoku_user h "+
					"ON  h.company_cd = ss.company_cd "+
					"AND h.ha_user_id = ss.ha_user_id "+

					"LEFT JOIN (SELECT * FROM ha_user_dsp_order WHERE company_cd=/*companyCd*/ AND office_cd = /*officeCd*/)hud "+
					"ON h.ha_user_id = hud.ha_user_id "+

					"WHERE s.company_cd = /*companyCd*/ "+
					"AND s.office_cd = /*officeCd*/ "+
					"GROUP BY s.sal_kaiin_no, h.ha_user_id, h.ha_user_name, hd.company_cd, hd.office_cd, hd.term_id, " +
						"hd.sales_no, hd.sales_details_no, hud.dsp_order "+
				") d "+
				"WHERE d.rk = 1 "+
			") e "+
			"ON  b.kaiinNo = e.kaiinNo "+
			"AND b.company_cd = e.company_cd "+
			"AND b.office_cd = e.office_cd "+
			"AND b.term_id = e.term_id "+
			"AND b.sales_no = e.sales_no "+
			"AND b.sales_details_no = e.sales_details_no ";

	/**
	 * [追加]取得 SQL
	 */
	static final String ADD_LIST =
			"SELECT "+
				"ROW_NUMBER() OVER(ORDER BY a.kyaFurigana,a.kyaName,a.kaiinNo,a.dspOrder,a.haUserId) as rowNo, "+
				"a.* "+
			"FROM ( "+
				"SELECT "+
					"s.sal_kaiin_no AS kaiinNo, "+
					"s.sal_kya_name AS kyaName, "+
					"COALESCE(SUM(ss.sale_proceeds),0) AS saleProceeds, "+
					"SUM(COALESCE(ss.sale_proceeds,0) - COALESCE(ss.sale_proceeds_receivable,0)) AS payment, "+
					"COALESCE(SUM(ss.sale_proceeds_receivable),0) AS saleProceedsReceivable, "+
					"h.ha_user_id AS haUserId, "+
					"h.ha_user_name AS haUserName, "+
					"k.kya_furigana AS kyaFurigana, "+
					"hud.dsp_order AS dspOrder "+
				"FROM ( " +
					"SELECT * FROM sales WHERE sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')" +
				")s "+

				"INNER JOIN (SELECT * FROM sales_details  WHERE COALESCE(koumoku_kbn, '20') IN /*koumokuKbnArray*/('20','21','22','23', '24'))sd "+	//20:追加、21:追加(お試し後)、22:追加(お試し)、23:追加(CA)、24:追加(CA戻り)
				"ON  s.company_cd = sd.company_cd "+
				"AND s.office_cd = sd.office_cd "+
				"AND s.sal_term_id = sd.sad_term_id "+
				"AND s.sales_no = sd.sales_no "+

				"INNER JOIN sales_staff ss "+
				"ON  ss.company_cd = sd.company_cd "+
				"AND ss.office_cd = sd.office_cd "+
				"AND ss.term_id = sd.sad_term_id "+
				"AND ss.sales_no = sd.sales_no "+
				"AND ss.sales_details_no = sd.sales_details_no "+

				"LEFT JOIN hansoku_user h "+
				"ON  h.company_cd = ss.company_cd "+
				"AND h.ha_user_id = ss.ha_user_id "+

				"LEFT JOIN ha_user_dsp_order hud "+
				"ON  ss.company_cd = hud.company_cd "+
				"AND ss.ha_user_id = hud.ha_user_id "+
				"AND ss.office_cd = hud.office_cd "+

				"LEFT JOIN kokyaku k "+
				"ON  s.company_cd = k.company_cd "+
				"AND s.sal_kaiin_no = k.kya_kaiin_no "+
				"WHERE s.company_cd = /*companyCd*/ "+
				"AND s.office_cd = /*officeCd*/ "+

				"GROUP BY "+
					"s.sal_kaiin_no, "+
					"s.sal_kya_name, "+
					"h.ha_user_id, "+
					"h.ha_user_name, "+
					"hud.dsp_order, "+
					"k.kya_furigana "+

				"ORDER BY "+
					"k.kya_furigana, "+
					"s.sal_kya_name, "+
					"hud.dsp_order, "+
					"h.ha_user_id "+
			") a " +
			"WHERE saleProceeds != 0 ";


	/**
	 * [追加入金]取得 SQL
	 */
	static final String ADD_PAYMENT_LIST =
			"SELECT * FROM ( " +
				"SELECT "+
					"ROW_NUMBER() OVER(ORDER BY k.kya_furigana,f.kyaName,f.kaiinNo,hud.dsp_order,f.haUserId) as rowNo, "+
					"f.kaiinNo, "+
					"f.kyaName, "+
					"f.haUserName, "+
					"f.haUserId, "+
					"SUM(COALESCE(f.receivablePayment,0) + COALESCE(g.receivablePaymentdiff, 0)) AS receivablePayment "+
				"FROM ( "+
					"SELECT "+
						"s.sal_kaiin_no AS kaiinNo, "+
						"s.sal_kya_name AS kyaName, "+
						"COALESCE(ROUND(SUM(hd.receivable_cash + hd.receivable_credit + hd.receivable_ticket + hd.receivable_remittance + hd.receivable_transfer + hd.receivable_change) * ss.allotment_rate::numeric,0),0) AS receivablePayment, "+
						"h.ha_user_name AS haUserName, "+
						"h.ha_user_id AS haUserId, "+
						"hd.company_cd, "+
						"hd.office_cd, "+
						"hd.term_id, "+
						"hd.sales_no, "+
						"hd.sales_details_no, "+
						"ss.allotment_rate "+
					"FROM ( "+
						"SELECT * "+
						"FROM sales s "+
//						"WHERE sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD') "+ // この条件が含まれると「当月内で発生した売掛金」に限定されてしまうため、条件を削除
//						"AND s.company_cd = /*companyCd*/ "+
						"WHERE s.company_cd = /*companyCd*/ "+
						"AND s.office_cd = /*officeCd*/ "+
						"AND NOT EXISTS ( " +
							"SELECT 1 FROM sales s2 " +
							"WHERE s.company_cd = s2.company_cd " +
							"AND s2.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD') " +	//翌月の解約は売掛入金を残す
							"AND s.office_cd = s2.sal_returned_office_cd " +
							"AND s.sal_term_id = s2.sal_returned_term_id " +
							"AND s.sales_no = s2.sal_returned_resheet_no "+
						") "+
					") s "+

					"INNER JOIN ( "+
						"SELECT * "+
						"FROM sales_details "+
						"WHERE COALESCE(koumoku_kbn, '20') IN /*koumokuKbnArray*/('20', '21', '22', '23', '24') "+	//20:追加、21:追加(お試し後)、22:追加(お試し)、23:追加(CA)、24:追加(CA戻り)
					") sd "+
					"ON  s.company_cd = sd.company_cd "+
					"AND s.office_cd = sd.office_cd "+
					"AND s.sal_term_id = sd.sad_term_id "+
					"AND s.sales_no = sd.sales_no "+

					"INNER JOIN sales_staff ss "+
					"ON  ss.company_cd = sd.company_cd "+
					"AND ss.office_cd = sd.office_cd "+
					"AND ss.term_id = sd.sad_term_id "+
					"AND ss.sales_no = sd.sales_no "+
					"AND ss.sales_details_no = sd.sales_details_no "+

					"INNER JOIN ( "+
						"SELECT * "+
						"FROM hire_purchase_details "+
						"WHERE receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD') "+
					") hd "+
					"ON  sd.company_cd = hd.company_cd "+
					"AND sd.office_cd = hd.office_cd "+
					"AND sd.sad_term_id = hd.term_id "+
					"AND sd.sales_no = hd.sales_no "+
					"AND sd.sales_details_no = hd.sales_details_no "+

					"LEFT JOIN hansoku_user h "+
					"ON  h.company_cd = ss.company_cd "+
					"AND h.ha_user_id = ss.ha_user_id "+

					"WHERE s.company_cd = /*companyCd*/ "+
					"AND s.office_cd = /*officeCd*/ "+

					"GROUP BY "+
						"s.sal_kaiin_no, "+
						"s.sal_kya_name, "+
						"h.ha_user_id, "+
						"h.ha_user_name, "+
						"hd.company_cd, "+
						"hd.office_cd, "+
						"hd.term_id, "+
						"hd.sales_no, "+
						"hd.sales_details_no, "+
						"ss.allotment_rate "+
				") f "+

				"LEFT JOIN ( "+FRACTION_CALC+") g "+
				"ON  f.company_cd = g.company_cd "+
				"AND f.office_cd = g.office_cd "+
				"AND f.term_id = g.term_id "+
				"AND f.sales_no = g.sales_no "+
				"AND f.sales_details_no = g.sales_details_no "+
				"AND f.haUserId = g.haUserId "+

				"LEFT JOIN (SELECT * FROM ha_user_dsp_order WHERE company_cd=/*companyCd*/ AND office_cd = /*officeCd*/)hud "+
				"ON f.haUserId = hud.ha_user_id "+

				"LEFT JOIN (SELECT * FROM kokyaku WHERE company_cd=/*companyCd*/)k "+
				"ON f.kaiinNo = k.kya_kaiin_no "+

				"GROUP BY f.kaiinNo, f.kyaName, f.haUserName, f.haUserId, k.kya_furigana, hud.dsp_order "+

				"ORDER BY k.kya_furigana, f.kyaName, hud.dsp_order, f.haUserId " +
			") a " +
			"WHERE receivablePayment != 0 ";

	/**
	 * 追加表用のデータを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(ADD_LIST)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public List<RinxReportDto> selectForAddReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 追加入金表用のデータを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(ADD_PAYMENT_LIST)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public List<RinxReportDto> selectForAddPaymentReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 担当者別追加表用のデータを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(
			"SELECT "+
					"alaplsum.haUserName, "+
					"alaplsum.haUserId, "+
					"alaplsum.addAmount, "+
					"som.objectives_proceeds AS objectivesProceeds, "+
					"(som.objectives_proceeds - COALESCE(alaplsum.addAmount,0)) AS untilObjectivesProceeds "+
			"FROM (" +
				"SELECT "+
					"alapl.haUserId, "+
					"alapl.haUserName, "+
					"COALESCE(SUM(alapl.addAmount),0) AS addAmount "+
				"FROM (" +
					"SELECT "+
						"al.kaiinNo, "+
						"al.kyaName, "+
						"al.haUserId, "+
						"al.haUserName, "+
						"(COALESCE(al.payment,0) + COALESCE(apl.receivablePayment, 0)) AS addAmount  "+
					"FROM (" + ADD_LIST + ") al "+

					"LEFT JOIN (" + ADD_PAYMENT_LIST + ")apl "+
					"ON al.haUserId = apl.haUserId "+
					"AND al.kaiinNo = apl.kaiinNo " +
				")alapl "+
				"GROUP BY "+
					"alapl.haUserId, "+
					"alapl.haUserName" +
			")alaplsum "+
			"LEFT JOIN ( "+
				"SELECT * "+
				"FROM sales_objectives_monthly_staff "+
				"WHERE objectives_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD') "+
				"AND company_cd=/*companyCd*/ AND office_cd = /*officeCd*/ "+
			") som "+
			"ON som.ha_user_id = alaplsum.haUserId "+
			"LEFT JOIN (SELECT * FROM ha_user_dsp_order WHERE company_cd=/*companyCd*/ AND office_cd = /*officeCd*/)hud "+
			"ON alaplsum.haUserId = hud.ha_user_id "+
			"ORDER BY hud.dsp_order, alaplsum.haUserId "
		)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public List<RinxReportDto> selectForAddStaff(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 担当者別追加表用のデータを取得する(日付選択用)
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(
			"SELECT "+
					"alaplsum.haUserName, "+
					"alaplsum.haUserId, "+
					"alaplsum.addAmount "+
			"FROM ( " +
				"SELECT "+
					"alapl.haUserId, "+
					"alapl.haUserName, "+
					"COALESCE(SUM(alapl.addAmount),0) AS addAmount "+
				"FROM ( " +
					"SELECT "+
						"al.kaiinNo, "+
						"al.kyaName, "+
						"al.haUserId, "+
						"al.haUserName, "+
						"(COALESCE(al.payment,0) + COALESCE(apl.receivablePayment, 0)) AS addAmount  "+
					"FROM (" + ADD_LIST + ") al "+

					"LEFT JOIN (" + ADD_PAYMENT_LIST + ")apl "+
					"ON al.haUserId = apl.haUserId "+
					"AND al.kaiinNo = apl.kaiinNo" +
				")alapl "+
				"GROUP BY alapl.haUserId, alapl.haUserName " +
			")alaplsum "+

			"LEFT JOIN (SELECT * FROM ha_user_dsp_order WHERE company_cd=/*companyCd*/ AND office_cd = /*officeCd*/)hud "+
			"ON alaplsum.haUserId = hud.ha_user_id "+
			"ORDER BY "+
				"hud.dsp_order, "+
				"alaplsum.haUserId "

		)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public List<RinxReportDto> selectForAddStaff2(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 担当者別合計用のデータを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(
		"SELECT "+
			"COALESCE(SUM(i.addAmount),0) AS addAmountTotal, "+
			"SUM(i.objectivesProceeds) AS objectivesProceedsTotal, "+
			"SUM(i.untilObjectivesProceeds) AS untilObjectivesProceedsTotal "+
		"FROM ( " +
			"SELECT "+
				"alaplsum.haUserName, "+
				"alaplsum.haUserId, "+
				"alaplsum.addAmount, "+
				"som.objectives_proceeds AS objectivesProceeds, "+
				"(som.objectives_proceeds - alaplsum.addAmount) AS untilObjectivesProceeds "+
			"FROM ( " +
				"SELECT "+
					"alapl.haUserId, "+
					"alapl.haUserName, "+
					"COALESCE(SUM(alapl.addAmount),0) AS addAmount "+
				"FROM ( " +
					"SELECT "+
						"al.kaiinNo, "+
						"al.kyaName, "+
						"al.haUserId, "+
						"al.haUserName, "+
						"(COALESCE(al.payment,0) + COALESCE(apl.receivablePayment, 0)) AS addAmount  "+
					"FROM (" + ADD_LIST + ")al "+

					"LEFT JOIN (" + ADD_PAYMENT_LIST + ")apl "+
					"ON al.haUserId = apl.haUserId "+
					"AND al.kaiinNo = apl.kaiinNo" +
				")alapl "+
				"GROUP BY alapl.haUserId, alapl.haUserName " +
			")alaplsum "+
			 "LEFT JOIN ( "+
				"SELECT * "+
				"FROM sales_objectives_monthly_staff "+
				"WHERE objectives_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD') "+
				"AND company_cd=/*companyCd*/ AND office_cd = /*officeCd*/ "+
			") som "+
			"ON som.ha_user_id = alaplsum.haUserId "+
			"LEFT JOIN (SELECT * FROM ha_user_dsp_order WHERE company_cd=/*companyCd*/ AND office_cd = /*officeCd*/)hud "+
			"ON alaplsum.haUserId = hud.ha_user_id "+
			"ORDER BY hud.dsp_order, alaplsum.haUserId " +
		")i "
		)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public RinxReportDto selectForAddStaffTotal(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 担当者別合計用のデータを取得する(日付選択用)
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(
		"SELECT "+
			"COALESCE(SUM(i.addAmount),0) AS addAmountTotal "+
		"FROM ( " +
			"SELECT "+
				"alaplsum.haUserName, "+
				"alaplsum.haUserId, "+
				"alaplsum.addAmount "+
			"FROM ( " +
				"SELECT "+
					"alapl.haUserId, "+
					"alapl.haUserName, "+
					"COALESCE(SUM(alapl.addAmount),0) AS addAmount "+
				"FROM ( " +
					"SELECT "+
						"al.kaiinNo, "+
						"al.kyaName, "+
						"al.haUserId, "+
						"al.haUserName, "+
						"(COALESCE(al.payment,0) + COALESCE(apl.receivablePayment, 0)) AS addAmount  "+
					"FROM (" + ADD_LIST + ") al "+
					"LEFT JOIN (" + ADD_PAYMENT_LIST + ") apl "+
					"ON al.haUserId = apl.haUserId "+
					"AND al.kaiinNo = apl.kaiinNo" +
				")alapl "+
				"GROUP BY alapl.haUserId, alapl.haUserName " +
			")alaplsum "+
			"LEFT JOIN (SELECT * FROM ha_user_dsp_order WHERE company_cd=/*companyCd*/ AND office_cd = /*officeCd*/) hud "+
			"ON alaplsum.haUserId = hud.ha_user_id "+
			"ORDER BY hud.dsp_order, alaplsum.haUserId " +
		")i "
		)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public RinxReportDto selectForAddStaffTotal2(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 追加件数算出用のデータを取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @return
	 */
	@Sql(
		"SELECT "+
		    "b.haUserId AS haUserId, "+
		    "b.haUserName AS haUserName, "+
		    "count(*) AS addCount "+
		"FROM (" + ADD_LIST + ") b "+
		"GROUP BY "+
		    "b.haUserId, "+
		    "b.haUserName "
		)
	@Arguments({"companyCd", "officeCd","startDate", "endDate", "koumokuKbnArray"})
	public List<RinxReportDto> selectForAddCount(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/** 新規売上を取得する基本ＳＱＬ */
	static final String V_NEW_SALES
			= " WITH v_new_sales AS ("
			+      " SELECT v.company_cd"
			+            ", v.office_cd"
			+            ", v.kaiin_no"
			+            ", COALESCE(k.kya_name, v.sal_kya_name) AS kya_name"
			+            ", k.kya_furigana"
			+            ", f.ha_user_id"
			+            ", COALESCE(SUM(v.saleProceeds), 0) AS saleProceeds"
			+            ", COALESCE(SUM(v.payment), 0) AS payment"
			+            ", COALESCE(SUM(v.saleProceedsReceivable), 0) AS saleProceedsReceivable"
			+            ", u.ha_user_name"
			+            ", o.dsp_order"
			+        " FROM ("
			+              " SELECT s.company_cd"
			+                    ", s.office_cd"
			+                    ", s.sal_term_id AS term_id"
			+                    ", s.sales_no"
			+                    ", d.sales_details_no"
			+                    ", s.sal_kaiin_no AS kaiin_no"
			+                    ", d.sad_sale_proceeds AS saleProceeds"
			+                    ", d.sad_sale_proceeds - d.sad_sale_proceeds_receivable AS payment"
			+                    ", d.sad_sale_proceeds_receivable AS saleProceedsReceivable"
			+                    ", s.sal_kya_name"
			+                " FROM sales s"
			+               " INNER JOIN sales_details d"
			+                  " ON s.company_cd = d.company_cd"
			+                 " AND s.office_cd = d.office_cd"
			+                 " AND s.sal_term_id = d.sad_term_id"
			+                 " AND s.sales_no = d.sales_no"
			+               " WHERE s.company_cd = /*companyCd*/"
			+                 " AND s.office_cd = /*officeCd*/"
			+                 " AND s.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+                 " AND s.sal_returned_open_date IS NULL"
			+         "/*IF koumokuKbnArray != null*/"
			+                 " AND d.koumoku_kbn IN /*koumokuKbnArray*/('11', '13', '15', '30')"
			+         "/*END*/"
			+               " UNION ALL"
			+              " SELECT s.company_cd"
			+                    ", s.office_cd"
			+                    ", s.sal_term_id AS term_id"
			+                    ", s.sales_no"
			+                    ", d.sales_details_no"
			+                    ", s.sal_kaiin_no AS kaiin_no"
			+                    ", d.sad_sale_proceeds AS saleProceeds"
			+                    ", d.sad_sale_proceeds - d.sad_sale_proceeds_receivable AS payment"
			+                    ", d.sad_sale_proceeds_receivable AS saleProceedsReceivable"
			+                    ", s.sal_kya_name"
			+                " FROM sales s"
			+               " INNER JOIN sales_details d"
			+                  " ON d.company_cd = s.company_cd"
			+                 " AND d.office_cd = s.office_cd"
			+                 " AND d.sad_term_id = s.sal_term_id"
			+                 " AND d.sales_no = s.sales_no"
			+               " WHERE s.company_cd = /*companyCd*/"
			+                 " AND s.office_cd = /*officeCd*/"
			+                 " AND s.sal_returned_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+                 " AND EXISTS ("
			+                             " SELECT 1"
			+                               " FROM sales zs"
			+                              " INNER JOIN sales_details zd"
			+                                 " ON zd.company_cd = zs.company_cd"
			+                                " AND zd.office_cd = zs.office_cd"
			+                                " AND zd.sad_term_id = zs.sal_term_id"
			+                                " AND zd.sales_no = zs.sales_no"
			+                              " WHERE zs.company_cd = s.company_cd"
			+                                " AND zs.office_cd = s.sal_returned_office_cd"
			+                                " AND zs.sal_term_id = s.sal_returned_term_id"
			+                                " AND zs.sales_no = s.sal_returned_resheet_no"
			+                                " AND zd.sad_goods_id = d.sad_goods_id"
			+                                " AND zs.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+                        "/*IF koumokuKbnArray != null*/"
			+                                " AND zd.koumoku_kbn IN /*koumokuKbnArray*/('11', '13', '15', '30')"
			+                        "/*END*/"
			+                             ")"
			+              ") v"
			+        " LEFT JOIN sales_staff f"
			+          " ON f.company_cd = v.company_cd"
			+         " AND f.office_cd = v.office_cd"
			+         " AND f.term_id = v.term_id"
			+         " AND f.sales_no = v.sales_no"
			+         " AND f.sales_details_no = v.sales_details_no"
			+        " LEFT JOIN hansoku_user u"
			+          " ON u.company_cd = f.company_cd"
			+         " AND u.ha_user_id = f.ha_user_id"
			+        " LEFT JOIN ha_user_dsp_order o"
			+          " ON o.company_cd = u.company_cd"
			+         " AND o.office_cd = v.office_cd"
			+         " AND o.ha_user_id = u.ha_user_id"
			+        " LEFT JOIN kokyaku k"
			+          " ON k.company_cd = v.company_cd"
			+         " AND k.kya_kaiin_no = v.kaiin_no"
			+ "/*IF raitenDoukiArray != null*/"
			+     "/*IF introductionFlg == true*/"
			+       " WHERE k.kya_douki IN /*raitenDoukiArray*/('001', '002')"
			+     "/*END*/"
			+     "/*IF introductionFlg == false*/"
			+       " WHERE (k.kya_douki NOT IN /*raitenDoukiArray*/('001', '002') OR k.kya_douki IS NULL)"
			+     "/*END*/"
			+ "/*END*/"
			+       " GROUP BY"
			+             " v.company_cd"
			+            ", v.office_cd"
			+            ", v.kaiin_no"
			+            ", COALESCE(k.kya_name, v.sal_kya_name)"
			+            ", k.kya_furigana"
			+            ", f.ha_user_id"
			+            ", u.ha_user_name"
			+            ", o.dsp_order"
			+      " HAVING COALESCE(SUM(v.saleProceeds), 0) != 0"
			+ " )"
			;

	/**
	 * 新規売上を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @param raitenDoukiArray
	 * @return
	 */
	@Sql(
			V_NEW_SALES
			+ " SELECT row_number() over(ORDER BY v.kya_furigana, v.kya_name, v.kaiin_no, v.dsp_order, v.ha_user_id) AS rowno"
			+       ", v.company_cd"
			+       ", v.office_cd"
			+       ", v.kaiin_no"
			+       ", v.kya_name"
			+       ", v.kya_furigana"
			+       ", v.ha_user_id"
			+       ", v.saleProceeds"
			+       ", v.payment"
			+       ", v.saleProceedsReceivable"
			+       ", v.ha_user_name"
			+       ", v.dsp_order"
			+       ", COALESCE(SUM(v.saleProceeds) OVER(), 0) AS totalSaleProceeds"
			+       ", COALESCE(SUM(v.saleProceedsReceivable) OVER(), 0) AS totalSaleProceedsReceivable"
			+   " FROM v_new_sales v"
			+  " WHERE v.saleProceeds != 0"
			+  " ORDER BY"
			+        " v.kya_furigana"
			+       ", v.kya_name"
			+       ", v.dsp_order"
			+       ", v.ha_user_id"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "koumokuKbnArray", "raitenDoukiArray", "introductionFlg"})
	public List<RinxReportDto> selectForNewReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray, String[] raitenDoukiArray, boolean introductionFlg);

	/**
	 * 担当者ごとの新規売上を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計開始日[yyyyMMdd]
	 * @param endDate 集計終了日[yyyyMMdd]
	 * @param raitenDoukiArray
	 * @return
	 */
	@Sql(
			V_NEW_SALES
			+ "SELECT v.ha_user_id"
			+      ", v.ha_user_name"
			+      ", v.dsp_order"
			+      ", CASE WHEN COUNT(*) = 0 THEN 0 ELSE round(COALESCE(SUM(v.saleProceeds), 0) / COUNT(*), 0) END AS haUserNewUnitPrice"
			+  " FROM v_new_sales v"
			+ " WHERE v.saleProceeds != 0"
			+ " GROUP BY v.ha_user_id, v.ha_user_name, v.dsp_order"
			+ " ORDER BY v.dsp_order, v.ha_user_id"
	)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "koumokuKbnArray", "raitenDoukiArray", "introductionFlg"})
	public List<RinxReportDto> selectForNewTantouReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray, String[] raitenDoukiArray, boolean introductionFlg);

	/**
	 * 新規管理表の売掛金入金を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param startDate
	 * @param endDate
	 * @param koumokuKbnArray
	 * @return
	 */
	@Sql(
			  " SELECT kk.kya_furigana"
			+       ", sl.sal_kaiin_no AS kaiin_no"
			+       ", COALESCE(kk.kya_name, sl.sal_kya_name) AS kya_name"
			+       ", SUM(sd.sad_sale_proceeds) AS saleProceeds"
			+       ", SUM(hd.receivable_cash + hd.receivable_credit + hd.receivable_ticket + hd.receivable_remittance + hd.receivable_transfer + hd.receivable_change) AS payment"
			+       ", SUM(hd.receivable - hd.receivable_cash - hd.receivable_credit - hd.receivable_ticket - hd.receivable_remittance - hd.receivable_transfer - hd.receivable_change) AS saleProceedsReceivable"
			+       ", ss.ha_user_id"
			+       ", hu.ha_user_name"
			+       ", DENSE_RANK() OVER (ORDER BY kk.kya_furigana, COALESCE(kk.kya_name, sl.sal_kya_name), hu.ha_user_name) AS rowno"
			+   " FROM hire_purchase_details hd"
			+  " INNER JOIN hire_purchase hp"
			+     " ON hp.company_cd = hd.company_cd"
			+    " AND hp.office_cd = hd.office_cd"
			+    " AND hp.term_id = hd.term_id"
			+    " AND hp.sales_no = hd.sales_no"
			+    " AND hp.sales_details_no = hd.sales_details_no"
			+  " INNER JOIN sales_details sd"
			+     " ON sd.company_cd = hp.company_cd"
			+    " AND sd.office_cd = hp.office_cd"
			+    " AND sd.sad_term_id = hp.term_id"
			+    " AND sd.sales_no = hp.sales_no"
			+    " AND sd.sales_details_no = hp.sales_details_no"
			+   " LEFT JOIN sales_course_tickets st"
			+     " ON st.company_cd = sd.company_cd"
			+    " AND st.office_cd = sd.office_cd"
			+    " AND st.term_id = sd.sad_term_id"
			+    " AND st.sales_no = sd.sales_no"
			+    " AND st.sales_details_no = sd.sales_details_no"
			+  " INNER JOIN sales sl"
			+     " ON sl.company_cd = hd.company_cd"
			+    " AND sl.office_cd = hd.receivable_office_cd"
			+    " AND sl.sal_term_id = hd.receivable_term_id"
			+    " AND sl.sales_no = hd.receivable_sales_no"
			+  " INNER JOIN sales_staff ss"
			+     " ON ss.company_cd = sd.company_cd"
			+    " AND ss.office_cd = sd.office_cd"
			+    " AND ss.term_id = sd.sad_term_id"
			+    " AND ss.sales_no = sd.sales_no"
			+    " AND ss.sales_details_no = sd.sales_details_no"
			+   " LEFT JOIN hansoku_user hu"
			+     " ON hu.company_cd = ss.company_cd"
			+    " AND hu.ha_user_id = ss.ha_user_id"
			+   " LEFT JOIN kokyaku kk"
			+     " ON kk.company_cd = sl.company_cd"
			+    " AND kk.kya_kaiin_no = sl.sal_kaiin_no"
			+  " WHERE hd.company_cd = /*companyCd*/"
			+    " AND hd.office_cd = /*officeCd*/"
			+    " AND hd.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+    " AND hp.handsel_date <= TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+    " AND sd.koumoku_kbn IN /*koumokuKbnArray*/('11', '12', '13', '14', '15', '30')"
			+    " AND st.sales_cancel_tickets_kbn IS NULL"
			+  " GROUP BY"
			+        " kk.kya_furigana"
			+       ", sl.sal_kaiin_no"
			+       ", COALESCE(kk.kya_name, sl.sal_kya_name)"
			+       ", ss.ha_user_id"
			+       ", hu.ha_user_name"
			+  " ORDER BY"
			+        " kk.kya_furigana"
			+       ", COALESCE(kk.kya_name, sl.sal_kya_name)"
			+       ", ss.ha_user_id"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "koumokuKbnArray"})
	public List<RinxReportDto> selectHirePurchaseForNewReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String[] koumokuKbnArray);

	/**
	 * 【集計表出力】返品・解約を抽出する（帳票パターン１）
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	@Sql(
			  " WITH v_base AS ("
			+      " SELECT d.company_cd"
			+            ", d.office_cd"
			+            ", d.sad_term_id AS term_id"
			+            ", d.sales_no"
			+            ", d.sales_details_no"
			+            ", s.sal_open_date AS open_date"
			+            ", s.sal_kaiin_no AS kya_kaiin_no"
			+            ", s.sal_kya_name AS kya_name"
			+            ", d.sad_goods_id AS gds_goods_id"
			+            ", d.sad_goods_name AS goods_name"
			+            ", -1 * d.sad_sale_proceeds_cash AS sale_proceeds_cash"
			+            ", -1 * d.sad_sale_proceeds_credit AS sale_proceeds_credit"
			+            ", -1 * d.sad_sale_proceeds_ticket AS sale_proceeds_ticket"
			+            ", -1 * d.sad_sale_proceeds_receivable AS sale_proceeds_receivable"
			+            ", s.office_cd AS hp_office_cd"
			+            ", s.sal_term_id AS hp_term_id"
			+            ", s.sales_no AS hp_sales_no"
			+            ", h.sales_details_no as hp_sales_details_no"
			+            ", 1 AS cancel_type"
			+        " FROM sales r"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = r.company_cd"
			+         " AND d.office_cd = r.office_cd"
			+         " AND d.sad_term_id = r.sal_term_id"
			+         " AND d.sales_no = r.sales_no"
			+       " INNER JOIN sales s"
			+          " ON s.company_cd = r.company_cd"
			+         " AND s.office_cd = r.sal_returned_office_cd"
			+         " AND s.sal_term_id = r.sal_returned_term_id"
			+         " AND s.sales_no = r.sal_returned_resheet_no"
			+       " INNER JOIN sales_details h"
			+          " ON h.company_cd = s.company_cd"
			+         " AND h.office_cd = s.office_cd"
			+         " AND h.sad_term_id = s.sal_term_id"
			+         " AND h.sales_no = s.sales_no"
			+         " AND h.sad_goods_id = d.sad_goods_id"
			+         " AND h.sad_other_goods_no = d.sad_other_goods_no"
			+       " WHERE r.company_cd = /*companyCd*/"
			+         " AND r.office_cd = /*officeCd*/"
			+         " AND r.sal_returned_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+         " AND r.sales_tickets_kbn = '2'"
			+       " UNION"
			+      " SELECT d.company_cd"
			+            ", d.office_cd"
			+            ", d.sad_term_id AS term_id"
			+            ", d.sales_no"
			+            ", d.sales_details_no"
			+            ", s.sal_open_date AS open_date"
			+            ", s.sal_kaiin_no AS kya_kaiin_no"
			+            ", s.sal_kya_name AS kya_name"
			+            ", d.sad_goods_id AS gds_goods_id"
			+            ", d.sad_goods_name AS goods_name"
			+            ", -1 * d.sad_sale_proceeds_cash AS sale_proceeds_cash"
			+            ", -1 * d.sad_sale_proceeds_credit AS sale_proceeds_credit"
			+            ", -1 * d.sad_sale_proceeds_ticket AS sale_proceeds_ticket"
			+            ", -1 * d.sad_sale_proceeds_receivable AS sale_proceeds_receivable"
			+            ", t.office_cd AS hp_office_cd"
			+            ", t.term_id AS hp_term_id"
			+            ", t.sales_no AS hp_sales_no"
			+            ", t.sales_details_no as hp_sales_details_no"
			+            ", 2 AS cancel_type"
			+        " FROM sales_course_tickets t"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = t.company_cd"
			+         " AND d.office_cd = t.cancel_office_cd"
			+         " AND d.sad_term_id = t.cancel_term_id"
			+         " AND d.sales_no = t.cancel_sales_no"
			+       " INNER JOIN sales s"
			+          " ON s.company_cd = t.company_cd"
			+         " AND s.office_cd = t.office_cd"
			+         " AND s.sal_term_id = t.term_id"
			+         " AND s.sales_no = t.sales_no"
			+       " WHERE t.company_cd = /*companyCd*/"
			+         " AND t.office_cd = /*officeCd*/"
			+         " AND t.cancel_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+         " AND t.sales_cancel_tickets_kbn = 1"
			+ " ), v_sales AS ("
			+      " SELECT company_cd"
			+            ", office_cd"
			+            ", term_id"
			+            ", sales_no"
			+            ", sales_details_no"
			+            ", open_date"
			+            ", kya_kaiin_no"
			+            ", kya_name"
			+            ", gds_goods_id"
			+            ", goods_name"
			+            ", sale_proceeds_cash"
			+            ", sale_proceeds_credit"
			+            ", sale_proceeds_ticket"
			+        " FROM v_base"
			+       " UNION ALL"
			+      " SELECT h.company_cd"
			+            ", h.office_cd"
			+            ", h.term_id"
			+            ", h.sales_no"
			+            ", h.sales_details_no"
			+            ", b.open_date"
			+            ", b.kya_kaiin_no"
			+            ", b.kya_name"
			+            ", b.gds_goods_id"
			+            ", b.goods_name"
			+            ", SUM(d.receivable_cash) AS sale_proceeds_cash"
			+            ", SUM(d.receivable_credit) AS sale_proceeds_credit"
			+            ", SUM(d.receivable_ticket) AS sale_proceeds_ticket"
			+        " FROM v_base b"
			+       " INNER JOIN hire_purchase h"
			+          " ON h.company_cd = b.company_cd"
			+         " AND h.office_cd = b.hp_office_cd"
			+         " AND h.term_id = b.hp_term_id"
			+         " AND h.sales_no = b.hp_sales_no"
			+         " AND h.sales_details_no = b.hp_sales_details_no"
			+       " INNER JOIN hire_purchase_details d"
			+          " ON d.company_cd = h.company_cd"
			+         " AND d.office_cd = h.office_cd"
			+         " AND d.term_id = h.term_id"
			+         " AND d.sales_no = h.sales_no"
			+         " AND d.sales_details_no = h.sales_details_no"
			+       " WHERE b.sale_proceeds_receivable != 0"
			+         " AND d.cancel_ticket_flag = FALSE"
			+         " AND b.cancel_type = 1"
			+       " GROUP BY"
			+             " h.company_cd"
			+            ", h.office_cd"
			+            ", h.term_id"
			+            ", h.sales_no"
			+            ", h.sales_details_no"
			+            ", b.open_date"
			+            ", b.kya_kaiin_no"
			+            ", b.kya_name"
			+            ", b.gds_goods_id"
			+            ", b.goods_name"
			+ " )"
			+ " SELECT a.company_cd"
			+       ", a.office_cd"
			+       ", a.term_id"
			+       ", a.sales_no"
			+       ", a.sales_details_no"
			+       ", a.kya_kaiin_no AS kaiin_no"
			+       ", COALESCE(k.kya_name, a.kya_name) AS kya_name"
			+       ", a.gds_goods_id AS goods_id"
			+       ", COALESCE(g.gds_goods_name, a.goods_name) AS goods_name"
			+       ", a.open_date"
			+       ", a.open_date AS contract_date"
			+       ", a.disp_order"
			+       ", a.type_order"
			+       ", a.payment_kbn"
			+       ", a.payment_kbn_name"
			+       ", a.payment_type"
			+       ", a.payment_type_name"
			+       ", a.sale_proceeds"
			+       ", a.total_sale_proceeds"
			+       ", a.type_count"
			+   " FROM ("
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.sales_details_no"
			+               ", s.kya_kaiin_no"
			+               ", s.kya_name"
			+               ", s.gds_goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", '0' AS payment_kbn"
			+               ", '現金' AS payment_kbn_name"
			+               ", 0 AS payment_type"
			+               ", '現金' AS payment_type_name"
			+               ", s.sale_proceeds_cash AS sale_proceeds"
			+               ", s.sale_proceeds_cash AS total_sale_proceeds"
			+               ", 0 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 1 AS type_count"
			+           " FROM v_sales s"
			+          " WHERE s.sale_proceeds_cash != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.sales_details_no"
			+               ", s.kya_kaiin_no"
			+               ", s.kya_name"
			+               ", s.gds_goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", COALESCE(t.ticket_kbn, '')"
			+               ", '商品券' AS payment_kbn_name"
			+               ", COALESCE(c.ticket_type_cd, 0)"
			+               ", COALESCE(c.ticket_name, 'その他商品券')"
			+               ", s.sale_proceeds_ticket AS sale_proceeds"
			+               ", COALESCE(-1 * (c.deposit - COALESCE(c.change, 0)), s.sale_proceeds_ticket) AS total_sale_proceeds"
			+               ", 2 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+               ", dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY COALESCE(c.ticket_type_cd, 0) ASC)"
			+               "+ dense_rank() OVER (PARTITION BY c.company_cd, c.office_cd, c.term_id, c.sales_no ORDER BY COALESCE(c.ticket_type_cd, 0) DESC) - 1 AS type_count"
			+           " FROM v_sales s"
			+           " LEFT JOIN sales_ticket c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN ticket_type t"
			+          " USING (company_cd, ticket_type_cd)"
			+          " WHERE s.sale_proceeds_ticket != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.office_cd"
			+               ", s.term_id"
			+               ", s.sales_no"
			+               ", s.sales_details_no"
			+               ", s.kya_kaiin_no"
			+               ", s.kya_name"
			+               ", s.gds_goods_id"
			+               ", s.goods_name"
			+               ", s.open_date"
			+               ", COALESCE(t.card_kbn, '" + HmConst.CARD_KBN_CREDIT_CARD + "')"
			+               ", COALESCE(m.item_name, 'その他') AS paymentd_kbn_name"
			+               ", COALESCE(c.card_type_cd, 0)"
			+               ", COALESCE(c.card_name, 'その他クレジット')"
			+               ", s.sale_proceeds_credit AS sale_proceeds"
			+               ", COALESCE(c.deposit * -1, s.sale_proceeds_credit) AS total_sale_proceeds"
			+               ", 1 AS disp_order"
			+               ", COALESCE(t.disp_order, 0) AS type_order"
			+               ", dense_rank() over (partition by s.company_cd, s.office_cd, s.term_id, s.sales_no order by COALESCE(c.card_type_cd, 0) asc)"
			+               "+ dense_rank() over (partition by s.company_cd, s.office_cd, s.term_id, s.sales_no order by COALESCE(c.card_type_cd, 0) desc) - 1 AS type_count"
			+           " FROM v_sales s"
			+           " LEFT JOIN sales_credit c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN card_type t"
			+          " USING (company_cd, card_type_cd)"
			+           " LEFT JOIN hanyou_mast m"
			+             " ON m.item_cd = t.card_kbn"
			+            " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+          " WHERE s.sale_proceeds_credit != 0"
			+        " ) a"
			+   " LEFT JOIN kokyaku k"
			+  " USING (company_cd, kya_kaiin_no)"
			+   " LEFT JOIN goods g"
			+  " USING (company_cd, gds_goods_id)"
			+  " ORDER BY"
			+        " a.open_date"
			+       ", COALESCE(k.kya_name, a.kya_name)"
			+       ", a.disp_order"
			+       ", a.type_order"
			+       ", a.gds_goods_id"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectReturnCancelSummaryForSummaryReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 【集計表出力】項目区分ごとの売上を抽出する（帳票パターン２）
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @param koumokuKbn 項目区分
	 * @return
	 */
	@Sql(
			  " SELECT s.sal_open_date AS open_date"
			+       ", COALESCE(k.kya_name, s.sal_kya_name) AS kya_name"
			+       ", d.koumoku_kbn"
			+       ", SUM(d.sad_sale_proceeds) AS sale_proceeds"
			+       ", DENSE_RANK() OVER (PARTITION BY d.koumoku_kbn ORDER BY s.sal_open_date, COALESCE(k.kya_name, s.sal_kya_name)) AS row_no"
			+   " FROM sales s"
			+  " INNER JOIN sales_details d"
			+     " ON d.company_cd = s.company_cd"
			+    " AND d.office_cd = s.office_cd"
			+    " AND d.sad_term_id = s.sal_term_id"
			+    " AND d.sales_no = s.sales_no"
			+   " LEFT JOIN kokyaku k"
			+     " ON k.company_cd = s.company_cd"
			+    " AND k.kya_kaiin_no = s.sal_kaiin_no"
			+  " WHERE s.company_cd = /*companyCd*/"
			+    " AND s.office_cd = /*officeCd*/"
			+    " AND s.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+    " AND s.sal_returned_open_date IS NULL"
			+    " AND d.koumoku_kbn = /*koumokuKbn*/"
			+    " AND NOT EXISTS ("
			+                    " SELECT 1"
			+                      " FROM sales zs"
			+                     " INNER JOIN sales_details zd"
			+                        " ON zd.company_cd = zs.company_cd"
			+                       " AND zd.office_cd = zs.office_cd"
			+                       " AND zd.sad_term_id = zs.sal_term_id"
			+                       " AND zd.sales_no = zs.sales_no"
			+                     " WHERE zs.company_cd = s.company_cd"
			+                       " AND zs.sal_returned_office_cd = s.office_cd"
			+                       " AND zs.sal_returned_term_id = s.sal_term_id"
			+                       " AND zs.sal_returned_resheet_no = s.sales_no"
			+                       " AND zd.sad_goods_id = d.sad_goods_id"
			+                   " )"
			+  " GROUP BY"
			+        " s.sal_open_date"
			+       ", COALESCE(k.kya_name, s.sal_kya_name)"
			+       ", d.koumoku_kbn"
			+  " ORDER BY"
			+        " d.koumoku_kbn"
			+       ", s.sal_open_date"
			+       ", COALESCE(k.kya_name, s.sal_kya_name)"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "koumokuKbn"})
	public List<RinxReportDto> selectKoumokuKbnSummaryForSummaryReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String koumokuKbn);

	/**
	 * 【集計表出力】売掛金を抽出する（帳票パターン３）
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	@Sql(
			  " SELECT a.open_date"
			+       ", k.kya_name"
			+       ", SUM(a.receivable) AS sale_proceeds"
			+       ", SUM(a.sale_proceeds) AS payment"
			+       ", DENSE_RANK() OVER (ORDER BY a.open_date, k.kya_name) AS row_no"
			+   " FROM ("
			+         " SELECT h.company_cd"
			+               ", h.handsel_date ::date AS open_date"
			+               ", h.kaiin_no"
			+               ", h.total"
			+               "- h.handsel AS receivable"
			+               ", SUM(d.receivable_cash)"
			+               "+ SUM(d.receivable_credit)"
			+               "+ SUM(d.receivable_ticket)"
			+               "+ SUM(d.receivable_remittance)"
			+               "+ SUM(d.receivable_transfer)"
			+               "+ SUM(d.receivable_change) AS sale_proceeds"
			+               ", h.receivable_completed_flg"
			+           " FROM hire_purchase h"
			+          " INNER JOIN hire_purchase_details d"
			+          " USING (company_cd, office_cd, term_id, sales_no, sales_details_no)"
			+          " WHERE h.company_cd = /*companyCd*/"
			+            " AND h.office_cd = /*officeCd*/"
			+            " AND h.handsel_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+            " AND d.cancel_ticket_flag = FALSE"
			+          " GROUP BY"
			+                " h.company_cd"
			+               ", h.handsel_date"
			+               ", h.kaiin_no"
			+               ", h.total"
			+               ", h.handsel"
			+               ", h.receivable_completed_flg"
			+          " UNION ALL"
			+         " SELECT h.company_cd"
			+               ", h.handsel_date ::date AS open_date"
			+               ", h.kaiin_no"
			+               ", h.total"
			+               "- h.handsel AS receivable"
			+               ", SUM(h.receivable_cash)"
			+               "+ SUM(h.receivable_credit)"
			+               "+ SUM(h.receivable_ticket)"
			+               "+ SUM(h.receivable_remittance)"
			+               "+ SUM(h.receivable_transfer)"
			+               "+ SUM(h.receivable_change)"
			+               "- h.handsel AS sale_proceeds"
			+               ", h.receivable_completed_flg"
			+           " FROM hire_purchase_import h"
			+          " INNER JOIN hire_purchase_import_details d"
			+          " USING (company_cd, office_cd, hire_purchase_import_no)"
			+          " WHERE h.company_cd = /*companyCd*/"
			+            " AND h.office_cd = /*officeCd*/"
			+            " AND h.handsel_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+            " AND d.cancel_ticket_flag = FALSE"
			+          " GROUP BY"
			+                " h.company_cd"
			+               ", h.handsel_date"
			+               ", h.kaiin_no"
			+               ", h.total"
			+               ", h.handsel"
			+               ", h.receivable_completed_flg"
			+        " ) a"
			+   " LEFT JOIN kokyaku k"
			+     " ON k.company_cd = a.company_cd"
			+    " AND k.kya_kaiin_no = a.kaiin_no"
			+  " GROUP BY"
			+        " a.open_date"
			+       ", k.kya_name"
			+  " ORDER BY"
			+        " a.open_date"
			+       ", k.kya_name"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectReceivableSummaryForSummaryReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 【集計表出力】売掛金を金種ごとに集計して抽出する（帳票パターン３）
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	@Sql(
			  " WITH v_hire_purchase AS ("
			+      " SELECT h.company_cd"
			+            ", d.office_cd"
			+            ", d.term_id"
			+            ", d.sales_no"
			+            ", d.sales_details_no"
			+            ", NULL AS hire_purchase_import_no"
			+            ", d.hp_round_no"
			+            ", d.receivable_cash"
			+            ", d.receivable_credit"
			+            ", d.receivable_ticket"
			+            ", d.receivable_remittance"
			+            "+ d.receivable_transfer"
			+            "+ d.receivable_change AS receivable_other"
			+            ", 1 AS reg_type"
			+        " FROM hire_purchase h"
			+       " INNER JOIN hire_purchase_details d"
			+       " USING (company_cd, office_cd, term_id, sales_no, sales_details_no)"
			+       " WHERE h.company_cd = /*companyCd*/"
			+         " AND h.office_cd = /*officeCd*/"
			+         " AND h.handsel_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+         " AND d.receivable_date IS NOT NULL"
			+         " AND d.cancel_ticket_flag = FALSE"
			+       " UNION ALL"
			+      " SELECT h.company_cd"
			+            ", d.office_cd"
			+            ", NULL AS term_id"
			+            ", NULL AS sales_no"
			+            ", NULL AS sales_details_no"
			+            ", d.hire_purchase_import_no"
			+            ", d.hp_round_no"
			+            ", d.receivable_cash"
			+            ", d.receivable_credit"
			+            ", d.receivable_ticket"
			+            ", d.receivable_remittance"
			+            "+ d.receivable_transfer"
			+            "+ d.receivable_change AS receivable_other"
			+            ", 2 AS reg_type"
			+        " FROM hire_purchase_import h"
			+       " INNER JOIN hire_purchase_import_details d"
			+       " USING (company_cd, office_cd, hire_purchase_import_no)"
			+       " WHERE h.company_cd = /*companyCd*/"
			+         " AND h.office_cd = /*officeCd*/"
			+         " AND h.handsel_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+         " AND d.receivable_date IS NOT NULL"
			+         " AND d.cancel_ticket_flag = FALSE"
			+ " )"
			+ " SELECT b.type_name AS payment_kbn_name"
			+       ", SUM(receivable) AS total_sale_proceeds"
			+   " FROM ("
			+         " SELECT 1 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 0 AS type_cd"
			+               ", '現金' AS type_name"
			+               ", receivable_cash AS receivable"
			+           " FROM v_hire_purchase h"
			+          " WHERE receivable_cash != 0"
			+          " UNION ALL"
			+         " SELECT 2 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 0 AS type_cd"
			+               ", '商品券' AS type_name"
			+               ", receivable_ticket AS receivable"
			+           " FROM v_hire_purchase h"
			+          " WHERE receivable_ticket != 0"
			+          " UNION ALL"
			+         " SELECT 3 AS disp_order"
			+               ", t.disp_order AS type_order"
			+               ", a.card_type_cd AS type_cd"
			+               ", COALESCE(t.card_name, a.card_name) AS type_name"
			+               ", a.deposit AS receivable"
			+           " FROM ("
			+                 " SELECT h.company_cd"
			+                       ", c.card_type_cd"
			+                       ", c.card_name"
			+                       ", c.deposit"
			+                   " FROM v_hire_purchase h"
			+                  " INNER JOIN hire_purchase_details_credit c"
			+                  " USING (company_cd, office_cd, term_id, sales_no, sales_details_no, hp_round_no)"
			+                  " WHERE h.receivable_credit != 0"
			+                    " AND h.reg_type = 1"
			+                  " UNION ALL"
			+                 " SELECT h.company_cd"
			+                       ", c.card_type_cd"
			+                       ", c.card_name"
			+                       ", c.deposit"
			+                   " FROM v_hire_purchase h"
			+                  " INNER JOIN hire_purchase_import_details_credit c"
			+                  " USING (company_cd, office_cd, hire_purchase_import_no, hp_round_no)"
			+                  " WHERE h.receivable_credit != 0"
			+                    " AND h.reg_type = 2"
			+                " ) a"
			+           " LEFT JOIN card_type t"
			+          " USING (company_cd, card_type_cd)"
			+          " UNION ALL"
			+         " SELECT 4 AS disp_order"
			+               ", 0 AS type_order"
			+               ", 0 AS type_cd"
			+               ", '上記以外' AS type_name"
			+               ", receivable_other AS receivable"
			+          " FROM v_hire_purchase h"
			+          " WHERE receivable_other != 0"
			+        " ) b"
			+  " GROUP BY"
			+        " b.disp_order"
			+       ", b.type_order"
			+       ", b.type_cd"
			+       ", b.type_name"
			+  " ORDER BY"
			+        " b.disp_order"
			+       ", b.type_order"
			+       ", b.type_cd"
			+       ", b.type_name"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate"})
	public List<RinxReportDto> selectReceivableTypeSummaryForSummaryReport(Integer companyCd, Integer officeCd, String startDate, String endDate);

	/**
	 * 【集計表出力】入金区分ごとの売上を抽出する（帳票パターン４）
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param startDate 集計期間開始
	 * @param endDate 集計期間終了
	 * @return
	 */
	@Sql(
			  " WITH v_sales AS ("
			+      " SELECT s.company_cd"
			+            ", s.office_cd"
			+            ", s.sal_term_id AS term_id"
			+            ", s.sales_no"
			+            ", d.sales_details_no"
			+            ", CAST(null AS INTEGER) AS hire_purchase_import_no"
			+            ", CAST(null AS INTEGER) AS hp_round_no"
			+            ", s.sal_open_date AS open_date"
			+            ", s.sal_kaiin_no AS kaiin_no"
			+            ", s.sal_kya_name AS kya_name"
			+            ", d.sad_sale_proceeds_cash AS sale_proceeds_cash"
			+            ", d.sad_sale_proceeds_credit AS sale_proceeds_credit"
			+            ", d.sad_sale_proceeds_ticket AS sale_proceeds_ticket"
			+            ", 1 AS select_type"
			+        " FROM sales s"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = s.company_cd"
			+         " AND d.office_cd = s.office_cd"
			+         " AND d.sad_term_id = s.sal_term_id"
			+         " AND d.sales_no = s.sales_no"
			+       " WHERE s.company_cd = /*companyCd*/"
			+         " AND s.office_cd = /*officeCd*/"
			+         " AND s.sal_open_date BETWEEN TO_DATE(/*startDate*/, 'YYYYMMDD') AND TO_DATE(/*endDate*/, 'YYYYMMDD')"
			+         " AND s.sal_returned_open_date IS NULL"
			+         " AND NOT EXISTS ("
			+                         " SELECT 1"
			+                           " FROM sales zs"
			+                          " INNER JOIN sales_details zd"
			+                             " ON zd.company_cd = zs.company_cd"
			+                            " AND zd.office_cd = zs.office_cd"
			+                            " AND zd.sad_term_id = zs.sal_term_id"
			+                            " AND zd.sales_no = zs.sales_no"
			+                          " WHERE zs.company_cd = s.company_cd"
			+                            " AND zs.sal_returned_office_cd = s.office_cd"
			+                            " AND zs.sal_returned_term_id = s.sal_term_id"
			+                            " AND zs.sal_returned_resheet_no = s.sales_no"
			+                            " AND zd.sad_goods_id = d.sad_goods_id"
			+                        " )"
			+       " UNION ALL"
			+      " SELECT h.company_cd"
			+            ", h.office_cd"
			+            ", h.term_id"
			+            ", h.sales_no"
			+            ", h.sales_details_no"
			+            ", CAST(null AS INTEGER) AS hire_purchase_import_no"
			+            ", h.hp_round_no"
			+            ", CAST(h.receivable_date AS date) AS open_date"
			+            ", s.sal_kaiin_no AS kaiin_no"
			+            ", s.sal_kya_name AS kya_name"
			+            ", h.receivable_cash AS sale_proceeds_cash"
			+            ", h.receivable_credit AS sale_proceeds_credit"
			+            ", h.receivable_ticket AS sale_proceeds_ticket"
			+            ", 2 AS select_type"
			+        " FROM hire_purchase_details h"
			+       " INNER JOIN sales_details d"
			+          " ON d.company_cd = h.company_cd"
			+         " AND d.office_cd = h.office_cd"
			+         " AND d.sad_term_id = h.term_id"
			+         " AND d.sales_no = h.sales_no"
			+         " AND d.sales_details_no = h.sales_details_no"
			+       " INNER JOIN sales s"
			+          " ON s.company_cd = d.company_cd"
			+         " AND s.office_cd = d.office_cd"
			+         " AND s.sal_term_id = d.sad_term_id"
			+         " AND s.sales_no = d.sales_no"
			+       " WHERE h.company_cd = /*companyCd*/"
			+         " AND h.office_cd = /*officeCd*/"
			+         " AND h.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+         " AND s.sal_returned_open_date IS NULL"
			+         " AND NOT EXISTS ("
			+                         " SELECT 1"
			+                           " FROM sales zs"
			+                          " INNER JOIN sales_details zd"
			+                             " ON zd.company_cd = zs.company_cd"
			+                            " AND zd.office_cd = zs.office_cd"
			+                            " AND zd.sad_term_id = zs.sal_term_id"
			+                            " AND zd.sales_no = zs.sales_no"
			+                          " WHERE zs.company_cd = s.company_cd"
			+                            " AND zs.sal_returned_office_cd = s.office_cd"
			+                            " AND zs.sal_returned_term_id = s.sal_term_id"
			+                            " AND zs.sal_returned_resheet_no = s.sales_no"
			+                            " AND zd.sad_goods_id = d.sad_goods_id"
			+                        " )"
			+       " UNION ALL"
			+      " SELECT h.company_cd"
			+            ", h.office_cd"
			+            ", NULL AS term_id"
			+            ", NULL AS sales_no"
			+            ", NULL AS sales_details_no"
			+            ", h.hire_purchase_import_no"
			+            ", h.hp_round_no"
			+            ", CAST(h.receivable_date AS DATE) AS open_date"
			+            ", i.kaiin_no"
			+            ", NULL AS kya_name"
			+            ", h.receivable_cash AS sale_proceeds_cash"
			+            ", h.receivable_credit AS sale_proceeds_credit"
			+            ", h.receivable_ticket AS sale_proceeds_ticket"
			+            ", 3 AS select_type"
			+        " FROM hire_purchase_import_details h"
			+       " INNER JOIN hire_purchase_import i"
			+       " USING (company_cd, office_cd, hire_purchase_import_no)"
			+       " WHERE h.company_cd = /*companyCd*/"
			+         " AND h.office_cd = /*officeCd*/"
			+         " AND h.receivable_date BETWEEN TO_TIMESTAMP(/*startDate*/, 'YYYYMMDD') AND TO_TIMESTAMP(/*endDate*/, 'YYYYMMDD')"
			+ " )"
			+ " SELECT b.open_date"
			+       ", COALESCE(k.kya_name, b.kya_name) AS kya_name"
			+       ", b.payment_kbn"
			+       ", SUM(b.sale_proceeds) AS sale_proceeds"
			+       ", DENSE_RANK() OVER (PARTITION BY b.payment_kbn ORDER BY b.open_date, COALESCE(k.kya_name, b.kya_name)) AS row_no"
			+   " FROM ("
			+         " SELECT s.company_cd"
			+               ", s.open_date"
			+               ", s.kaiin_no"
			+               ", s.kya_name"
			+               ", 'A0' AS payment_kbn"
			+               ", s.sale_proceeds_cash AS sale_proceeds"
			+           " FROM v_sales s"
			+          " WHERE s.sale_proceeds_cash != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.open_date"
			+               ", s.kaiin_no"
			+               ", s.kya_name"
			+               ", 'B0' AS payment_kbn"
			+               ", s.sale_proceeds_ticket AS sale_proceeds"
			+           " FROM v_sales s"
			+          " WHERE s.sale_proceeds_ticket != 0"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.open_date"
			+               ", s.kaiin_no"
			+               ", s.kya_name"
			+               ", 'C' || c.card_type_cd AS payment_kbn"
			+               ", c.deposit - COALESCE(SUM(d.deposit), 0)"
			+           " FROM v_sales s"
			+          " INNER JOIN sales_credit c"
			+          " USING (company_cd, office_cd, term_id, sales_no)"
			+           " LEFT JOIN hire_purchase_details_credit d"
			+          " USING (company_cd, office_cd, term_id, sales_no, card_type_cd)"
			+          " WHERE s.sale_proceeds_credit != 0"
			+            " AND s.select_type = 1"
			+          " GROUP BY"
			+                " s.company_cd"
			+               ", s.open_date"
			+               ", s.kaiin_no"
			+               ", s.kya_name"
			+               ", c.card_type_cd"
			+               ", c.deposit"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.open_date"
			+               ", s.kaiin_no"
			+               ", s.kya_name"
			+               ", 'C' || c.card_type_cd AS payment_kbn"
			+               ", c.deposit"
			+           " FROM v_sales s"
			+          " INNER JOIN hire_purchase_details_credit c"
			+          " USING (company_cd, office_cd, term_id, sales_no, sales_details_no, hp_round_no)"
			+          " WHERE s.sale_proceeds_credit != 0"
			+            " AND s.select_type = 2"
			+          " UNION ALL"
			+         " SELECT s.company_cd"
			+               ", s.open_date"
			+               ", s.kaiin_no"
			+               ", s.kya_name"
			+               ", 'C' || c.card_type_cd AS payment_kbn"
			+               ", c.deposit"
			+           " FROM v_sales s"
			+          " INNER JOIN hire_purchase_import_details_credit c"
			+          " USING (company_cd, office_cd, hire_purchase_import_no, hp_round_no)"
			+          " WHERE s.sale_proceeds_credit != 0"
			+            " AND s.select_type = 3"
			+        " ) b"
			+   " LEFT JOIN kokyaku k"
			+     " ON k.company_cd = b.company_cd"
			+    " AND k.kya_kaiin_no = b.kaiin_no"
			+  " WHERE b.payment_kbn = /*paymentKbn*/"
			+  " GROUP BY"
			+        " b.open_date"
			+       ", COALESCE(k.kya_name, b.kya_name)"
			+       ", b.payment_kbn"
			+ " HAVING SUM(b.sale_proceeds) != 0"
			+ "  ORDER BY"
			+        " b.payment_kbn"
			+       ", b.open_date"
			+       ", COALESCE(k.kya_name, b.kya_name)"
		)
	@Arguments({"companyCd", "officeCd", "startDate", "endDate", "paymentKbn"})
	public List<RinxReportDto> selectPaymentKbnSummaryForSummaryReport(Integer companyCd, Integer officeCd, String startDate, String endDate, String paymentKbn);

	/**
	 * クレジットカードの種類を取得する
	 * (CardTypeDto が存在しないため SalesCreditDto で代用する)
	 * @param companyCd 会社コード
	 * @return
	 */
	@Sql(
			  " SELECT c.card_type_cd"
			+       ", c.card_name"
			+   " FROM card_type c"
			+  " INNER JOIN hanyou_mast m"
			+     " ON m.item_cd = c.card_kbn"
			+    " AND m.hanyou_cd = '" + HmConst.HCD_CARD_KBN + "'"
			+  " WHERE c.company_cd = /*companyCd*/"
			+  " ORDER BY"
			+        " m.dsp_order"
			+       ", c.disp_order"
		)
	@Arguments({"companyCd"})
	public List<SalesCreditDto> selectCardTypeForSummaryReport(Integer companyCd);

	/**
	 * 項目区分を取得する
	 * @return
	 */
	@Sql("SELECT m.item_cd, m.item_name FROM hanyou_mast m WHERE m.hanyou_cd = '" + HmConst.HCD_KOUMOKU_KBN + "' ORDER BY m.dsp_order")
	public List<HanyouMastDto> selectKoumokuKbnForSummaryReport();
}

