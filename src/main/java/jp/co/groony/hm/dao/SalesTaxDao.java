/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesTaxDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 売上消費税DAO
 * @author hyamada
 *
 */
@S2Dao(bean=SalesTaxDto.class)
public interface SalesTaxDao {

	/**
	 * 全検索
	 * @return
	 */
	public List<SalesTaxDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "sales_no" })
	public SalesTaxDto selectById(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 登録
	 * @param salesTax
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(SalesTaxDto salesTax);

	/**
	 * 更新
	 * @param salesTax
	 * @return
	 */
	public int update(SalesTaxDto salesTax);

	/**
	 * 削除
	 * @param salesTax
	 * @return
	 */
	public int delete(SalesTaxDto salesTax);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_tax tb1 " +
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
	 * 月額利用券を解約した場合の消費税の合計金額です。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "SELECT  " +
					"COUNT(1) " +
				"FROM " +
					"sales_tax " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*officeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " 
			)
	@Arguments({ "companyCd", "officeCd", "termId", "salesNo"})
	public int salesTaxCountSmmfp(Integer companyCd, Integer officeCd, String termId, Integer salesNo);
	
	/**
	 * 月額券の解約時の消費税の削除について。
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql( "DELETE  " +
				"FROM " +
					"sales_tax " +
				"WHERE company_cd = /*companyCd*/ " +
					"AND office_cd = /*OfficeCd*/ " +
					"AND term_id =/*termId*/ " +
					"AND sales_no =/*salesNo*/ " 
			)
	@Arguments({ "companyCd", "OfficeCd", "termId", "salesNo"})
	public int deleteSalesTaxSmmfp(Integer companyCd, Integer OfficeCd, String termId, Integer salesNo);
}
