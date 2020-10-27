/**
 * 支払い電子マネー・クレジットカード
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.SalesCreditDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 支払い電子マネー・クレジットカード Dao
 *
 * @author abe
 *
 */
@S2Dao(bean=SalesCreditDto.class)
public interface SalesCreditDao {

	/** チャージチケット購入時・チャージ時に利用したクレジットカードと利用額を特定するＳＱＬ */
	public static final String V_CARD_TYPE
					= " SELECT v.company_cd"
					+       ", v.office_cd"
					+       ", v.term_id"
					+       ", v.sales_charge_tickets_no"
					+       ", v.card_type_cd"
					+       ", v.card_name"
					+       ", v.disp_order"
					+       ", CASE WHEN v.deposit = MAX(v.deposit) OVER (PARTITION BY v.company_cd, v.office_cd, v.term_id, v.sales_charge_tickets_no) THEN TRUE ELSE FALSE END AS max_payment_rate_flg"
					+       ", ROUND(v.deposit ::NUMERIC / SUM(v.deposit) OVER (PARTITION BY v.company_cd, v.office_cd, v.term_id, v.sales_charge_tickets_no) ::NUMERIC, 2) AS payment_rate"
					+   " FROM ("
					+         " SELECT h.company_cd"
					+               ", h.sct_office_cd AS office_cd"
					+               ", h.sct_term_id AS term_id"
					+               ", h.sales_charge_tickets_no"
					+               ", c.card_type_cd"
					+               ", COALESCE(t.card_name, c.card_name) AS card_name"
					+               ", t.disp_order"
					+               ", SUM(c.deposit) AS deposit"
					+           " FROM sales_charge_tickets_history h"
					+          " INNER JOIN sales_credit c"
					+          " USING (company_cd, office_cd, term_id, sales_no)"
					+           " LEFT JOIN card_type t"
					+          " USING (company_cd, card_type_cd)"
					+          " WHERE h.company_cd = /*companyCd*/"
					+ " /*IF officeCd != null*/"
					+            " AND h.sct_office_cd = /*officeCd*/"
					+ " /*END*/"
					+          " GROUP BY"
					+                " h.company_cd"
					+               ", h.sct_office_cd"
					+               ", h.sct_term_id"
					+               ", h.sales_charge_tickets_no"
					+               ", c.card_type_cd"
					+               ", COALESCE(t.card_name, c.card_name)"
					+               ", t.disp_order"
					+         " HAVING SUM(c.deposit) != 0"
					+        " ) v"
			;

	/**
	 * @return
	 */
	public SalesCreditDto[] selectAll();

	/**
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param cardTypeCd
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no", "card_type_cd" })
	public SalesCreditDto selectById(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer cardTypeCd);

	/**
	 * @param salesCreditDto
	 * @return
	 */
	public int insert(SalesCreditDto salesCreditDto);

	/**
	 * @param salesCreditDto
	 * @return
	 */
	public int update(SalesCreditDto salesCreditDto);

	/**
	 * @param salesCreditDto
	 * @return
	 */
	public int delete(SalesCreditDto salesCreditDto);

	/**
	 * 特定の支払い時に使用されたクレジットカードの種類と利用額を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ID
	 * @param salesNo レシート番号
	 * @return
	 */
	@Sql(
			  " select c.company_cd"
			+       ", c.office_cd"
			+       ", c.term_id"
			+       ", c.sales_no"
			+       ", c.card_type_cd"
			+       ", COALESCE(t.card_name, c.card_name) as card_name"
			+       ", c.deposit"
			+       ", t.disp_order"
			+       ", case when deposit = max(c.deposit) over (partition by c.company_cd, c.office_cd, c.term_id, c.sales_no) then true else false end as max_payment_rate_flg"
			+       ", round(c.deposit ::numeric / sum(c.deposit) over (partition by c.company_cd, c.office_cd, c.term_id, c.sales_no) ::numeric, 2) as payment_rate"
			+   " from sales_credit c"
			+   " left join card_type t"
			+  " using (company_cd, card_type_cd)"
			+  " where c.company_cd = /*companyCd*/"
			+    " and c.office_cd = /*officeCd*/"
			+    " and c.term_id = /*termId*/"
			+    " and c.sales_no = /*salesNo*/"
			+  " order by"
			+        " t.disp_order"
			+       ", c.card_type_cd"
		)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo" })
	public List<SalesCreditDto> selectUsedCreditCardsBySalesNo(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * チャージチケットの購入・チャージ時に利用したクレジットカードと利用額の内訳を取得する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ID
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return
	 */
	@Sql(
			  V_CARD_TYPE
			+ " WHERE v.term_id = /*termId*/"
			+   " AND v.sales_charge_tickets_no = /*salesChargeTicketsNo*/"
			+ " ORDER BY"
			+       " v.disp_order"
			+      ", v.card_type_cd"
		)
	@Arguments({"companyCd", "officeCd", "termId", "salesChargeTicketsNo"})
	public List<SalesCreditDto> selectUsedCreditCardsByChargeTicketNo(Integer companyCd, Integer officeCd, String termId, Integer salesChargeTicketsNo);
}
