/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販売済チャージチケット履歴DAO
 * @author kakuta
 *
 */
@S2Dao(bean=SalesChargeTicketsHistoryDto.class)
public interface SalesChargeTicketsHistoryDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public SalesChargeTicketsHistoryDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no",
			"sales_details_no" })
	public SalesChargeTicketsHistoryDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer salesNo,
			Integer salesDetailsNo);

	/**
	 * 処理済フラグが未処理(false)のレコードを取得する。
	 * @author kakuta
	 *
	 * @return
	 */
	@Sql(
		"SELECT scth.* " +
		"FROM sales_charge_tickets_history scth " +
		"WHERE scth.processed_flg = false " +
		"ORDER BY scth.company_cd, scth.office_cd, scth.term_id, scth.sales_no, scth.sales_details_no " +
		"LIMIT 1000"
		)
	public List<SalesChargeTicketsHistoryDto> selectByProcessedFlgFlase();

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsHistoryDto
	 * @return
	 */
	public int insert(SalesChargeTicketsHistoryDto salesChargeTicketsHistoryDto);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsHistoryDto
	 * @return
	 */
	public int update(SalesChargeTicketsHistoryDto salesChargeTicketsHistoryDto);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsHistoryDto
	 * @return
	 */
	public int delete(SalesChargeTicketsHistoryDto salesChargeTicketsHistoryDto);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_charge_tickets_history tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_charge_tickets tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_charge_tickets_no = tb2.sales_charge_tickets_no " +
			"AND tb1.sales_no != 0 " +                                                // POS運用データ
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();


	/**
	 * チャージチケット履歴を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return チャージチケット履歴のリスト
	 */
	@Sql(
		"SELECT h.* " +
		  "FROM sales_charge_tickets_history h " +
		 "WHERE h.company_cd = /*companyCd*/ " +
		   "AND h.sct_office_cd = /*officeCd*/ " +
		   "AND h.sct_term_id = /*termId*/ " +
		   "AND h.kaiin_no = /*kaiinNo*/ " +
		   "AND h.sales_charge_tickets_no = /*salesChargeTicketsNo*/ " +
		 "ORDER BY " +
		       "h.reg_date DESC " +
	 "/*IF startOffset > 0*/" +
		"OFFSET /*startOffset*/ " +
	 "/*END*/" +
	 "/*IF rowCount > 0*/" +
		 "LIMIT /*rowCount*/ " +
	 "/*END*/"
		)
	@Arguments({"companyCd", "officeCd", "termId", "kaiinNo", "salesChargeTicketsNo", "startOffset", "rowCount"})
	public List<SalesChargeTicketsHistoryDto> selectHistories(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo, Integer startOffset, Integer rowCount);

	/**
	 * チャージチケット履歴の件数を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @param ignoreCancel trueの場合、返品の履歴も件数に含める
	 * @return チャージチケット履歴の件数
	 */
	@Sql(
			  "SELECT COUNT(h.sales_no)"
			+  " FROM sales_charge_tickets_history h"
			+ " INNER JOIN sales_charge_tickets t"
			+    " ON h.company_cd = t.company_cd"
			+   " AND h.sct_office_cd = t.office_cd"
			+   " AND h.sct_term_id = t.term_id"
			+   " AND h.kaiin_no = t.kaiin_no"
			+   " AND h.sales_charge_tickets_no = t.sales_charge_tickets_no"
			+ " /*IF ignoreCancel == false*/"
			+ "  LEFT JOIN sales s"
			+    " ON s.company_cd = h.company_cd"
			+   " AND s.office_cd = h.office_cd"
			+   " AND s.sal_term_id = h.term_id"
			+   " AND s.sal_kaiin_no = h.kaiin_no"
			+   " AND s.sales_no = h.sales_no"
			+ " /*END*/"
			+ " WHERE t.company_cd = /*companyCd*/"
			+   " AND t.kaiin_no = /*kaiinNo*/"
			+   " AND t.sales_charge_tickets_no = /*salesChargeTicketsNo*/"
			+ " /*IF ignoreCancel == false*/"
			+   " AND (s.sales_tickets_kbn != 2 OR s.sales_tickets_kbn IS NULL)" // 返品以外
			+   " AND (s.minus_sales_flg = false OR s.minus_sales_flg IS NULL)" // マイナス会計以外
			+ " /*END*/"
		)
	@Arguments({"companyCd", "kaiinNo", "salesChargeTicketsNo", "ignoreCancel"})
	public Integer countHistory(Integer companyCd, String kaiinNo, Integer salesChargeTicketsNo, boolean ignoreCancel);

	/**
	 * 最終チャージ日を取得
	 * マイナス会計、返品、返品元を除く
	 *
	 * @param companyCd
	 * @param sctOfficeCd
	 * @param sctTermId
	 * @param salesChargeTicketsNo
	 * @return
	 */
	@Sql(
        "select " +
        "max(t1.charge_date) as max_charge_date " +
        "from sales_charge_tickets_history t1 " +
        "where " +
        "t1.company_cd = /*companyCd*/ " +
        "and t1.sct_office_cd = /*sctOfficeCd*/ " +
        "and t1.sct_term_id = /*sctTermId*/ " +
        "and t1.sales_charge_tickets_no = /*salesChargeTicketsNo*/ " +
        "and t1.purchase_price >= 0 " +
        "and not exists ( " +
        "select 1 from sales where " +
        "sales.company_cd = t1.company_cd " +
        "and sales.sal_returned_office_cd = t1.office_cd " +
        "and sales.sal_returned_term_id = t1.term_id " +
        "and sales.sal_returned_resheet_no = t1.sales_no) "
		)
	@Arguments({ "companyCd", "sctOfficeCd", "sctTermId", "salesChargeTicketsNo" })
	public Timestamp selectMaxChargeDate(Integer companyCd, Integer sctOfficeCd, String sctTermId, Integer salesChargeTicketsNo);

}
