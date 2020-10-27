/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesChargeTicketsUsedHistoryDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author kakuta
 *
 */
@S2Dao(bean=SalesChargeTicketsUsedHistoryDto.class)
public interface SalesChargeTicketsUsedHistoryDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public SalesChargeTicketsUsedHistoryDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "sales_no", "sctuh_no" })
	public SalesChargeTicketsUsedHistoryDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer salesNo);

	/**
	 * 処理済フラグが未処理(false)のレコードを取得する。
	 * @author kakuta
	 *
	 * @return
	 */
	@Sql(
		"SELECT sctuh.* " +
		"FROM sales_charge_tickets_used_history sctuh " +
		"WHERE sctuh.processed_flg = false " +
		"ORDER BY sctuh.company_cd, sctuh.office_cd, sctuh.term_id, sctuh.sales_no, sctuh_no " +
		"LIMIT 1000"
		)
	public List<SalesChargeTicketsUsedHistoryDto> selectByProcessedFlgFlase();

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsUsedHistoryDto
	 * @return
	 */
	@NoPersistentProperty("sctuhNo")
	public int insert(
			SalesChargeTicketsUsedHistoryDto salesChargeTicketsUsedHistoryDto);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsUsedHistoryDto
	 * @return
	 */
	public int update(
			SalesChargeTicketsUsedHistoryDto salesChargeTicketsUsedHistoryDto);

	/**
	 * @author kakuta
	 *
	 * @param salesChargeTicketsUsedHistoryDto
	 * @return
	 */
	public int delete(
			SalesChargeTicketsUsedHistoryDto salesChargeTicketsUsedHistoryDto);

	/**
	 * 会員番号に紐づく使用済金額を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param kaiinNo
	 * @return
	 */
	@Sql("SELECT " +
			"      company_cd " +
			"     ,office_cd " +
			"     ,term_id " +
			"     ,sales_no " +
			"     ,SUM(used_price) AS used_price " +
			"   FROM " +
			"     sales_charge_tickets_used_history " +
			"   WHERE " +
			"     company_cd = /*companyCd*/ " +
			"     AND office_cd = /*officeCd*/ " +
			"     AND term_id = /*termId*/ " +
			"     AND sales_no = /*salesNo*/ " +
//			"     AND kaiin_no = /*kaiinNo*/ " +
			"   GROUP BY " +
			"      company_cd " +
			"     ,office_cd " +
			"     ,term_id " +
			"     ,sales_no ")
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo", "kaiinNo"})
	public SalesChargeTicketsUsedHistoryDto selectUsePriceByKaiinNo(
			  Integer companyCd
			, Integer officeCd
			, String termId
			, Integer salesNo
			, String kaiinNo);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_charge_tickets_used_history tb1 " +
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
	 * チャージチケット履歴の件数を取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return チャージチケット履歴の件数
	 */
	@Sql(
			  "SELECT COUNT(h.sales_no)"
			+  " FROM sales_charge_tickets_used_history h"
			+ " INNER JOIN sales_charge_tickets t"
			+    " ON h.company_cd = t.company_cd"
			+   " AND h.sct_office_cd = t.office_cd"
			+   " AND h.sct_term_id = t.term_id"
			+   " AND h.sales_charge_tickets_no = t.sales_charge_tickets_no"
			+ " WHERE t.company_cd = /*companyCd*/"
			+   " AND t.office_cd = /*officeCd*/"
			+   " AND t.kaiin_no = /*kaiinNo*/"
			+   " AND t.sales_charge_tickets_no = /*salesChargeTicketsNo*/"
		)
	@Arguments({"companyCd", "kaiinNo", "salesChargeTicketsNo"})
	public Integer countUsedHistory(Integer companyCd, String kaiinNo, Integer salesChargeTicketsNo);

	/**
	 * チャージチケット利用済み履歴を取得
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @param termId 端末ＩＤ
	 * @param kaiinNo 会員番号
	 * @param salesChargeTicketsNo 販売済みチャージチケット番号
	 * @return
	 */
	@Sql(
		"SELECT u.* " +
		  "FROM sales_charge_tickets_used_history u " +
		 "WHERE u.company_cd = /*companyCd*/ "+
		   "AND u.sct_office_cd = /*officeCd*/ " +
		   "AND u.sct_term_id = /*termId*/ " +
		   "AND u.kaiin_no = /*kaiinNo*/ " +
		   "AND u.sales_charge_tickets_no = /*salesChargeTicketsNo*/ " +
		 "ORDER BY " +
		       "u.reg_date DESC " +
		 "/*IF startOffset > 0*/" +
			"OFFSET /*startOffset*/ " +
		 "/*END*/" +
		 "/*IF rowCount > 0*/" +
			 "LIMIT /*rowCount*/ " +
		 "/*END*/"
		)
	@Arguments({"companyCd", "officeCd", "termId", "kaiinNo", "salesChargeTicketsNo", "startOffset", "rowCount"})
	public List<SalesChargeTicketsUsedHistoryDto> selectUsedHistories(Integer companyCd, Integer officeCd, String termId, String kaiinNo, Integer salesChargeTicketsNo, Integer startOffset, Integer rowCount);
}
