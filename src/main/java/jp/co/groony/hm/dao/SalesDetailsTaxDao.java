/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDetailsTaxDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上明細消費税DAO
 * @author mcea-yamada
 *
 */
@S2Dao(bean=SalesDetailsTaxDto.class)
public interface SalesDetailsTaxDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<SalesDetailsTaxDto> selectAll();

	/**
	 * 単一検索
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "sales_no","sales_details_no" })
	public SalesDetailsTaxDto selectById(Integer companyCd, Integer officeCd,String sadTermId, Integer salesNo, Integer salesDetailsNo);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(SalesDetailsTaxDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(SalesDetailsTaxDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(SalesDetailsTaxDto dto);

	/**
	 * レシート番号に紐づくレコードを削除する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql("DELETE FROM sales_details_tax " +
			"WHERE" +
			"  company_cd = /*company_cd*/ " +
			"  and office_cd = /*office_cd*/ " +
			"  and term_id = /*term_id*/ " +
			"  and sales_no = /*sales_no*/")
	@Arguments( { "company_cd", "office_cd", "term_id", "sales_no" })
	public int deleteBySalesNo(Integer companyCd
			, Integer officeCd
			, String termId
			, Integer salesNo);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_details_tax tb1 " +
		"SET sync_kbn = '9', " +
			"upd_user = '" + HmConst.BATCH_SYSTEM_USERID + "', " +
			"upd_date = CURRENT_TIMESTAMP " +
		"FROM data_archive_sales tb2 " +
		"WHERE tb1.company_cd = tb2.company_cd " +
			"AND tb1.office_cd = tb2.office_cd " +
			"AND tb1.term_id = tb2.term_id " +
			"AND tb1.sales_no = tb2.sales_no " +
			"AND tb1.sync_key_date != '1900-01-01 00:00:00' AND tb1.sync_kbn != '9' " // 同期外や対処済みを除く
	)
	@Arguments({})
	public void updateDataArchiveSyncKbn();
	
	/**
	 * 月額チケットを解約する場合の売上明細税の合計計算。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1) " +
				"FROM " +
					"sales_details_tax " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int countSalesDatailsTaxSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);
	
	/**
	 * 月額券の解約時の売上明細税の削除。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @param salesDetailsNo
	 * @return
	 */
	@Sql( "DELETE  " +
				"FROM " +
					"sales_details_tax " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " +
					"AND sales_details_no =/*salesDetailsNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo", "salesDetailsNo"})
	public int deleteSalesDatailsTaxSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo, Integer salesDetailsNo);
}
