/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCombineBaseDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 合算前売上
 * @author kakuta
 */
@S2Dao(bean=SalesCombineBaseDto.class)
public interface SalesCombineBaseDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public SalesCombineBaseDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param scbNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "scb_no" })
	public SalesCombineBaseDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer scbNo);

	/**
	 * @author kakuta
	 *
	 * @param salesCombineBaseDto
	 * @return
	 */
	public int insert(SalesCombineBaseDto salesCombineBaseDto);

	/**
	 * @author kakuta
	 *
	 * @param salesCombineBaseDto
	 * @return
	 */
	public int update(SalesCombineBaseDto salesCombineBaseDto);

	/**
	 * @author kakuta
	 *
	 * @param salesCombineBaseDto
	 * @return
	 */
	public int delete(SalesCombineBaseDto salesCombineBaseDto);

	/**
	 * 売上動向集計済みフラグを「true」にします。
	 * @return
	 */
	@Sql(
		"UPDATE sales_combine_base " +
		"SET sal_sales_trend_total_flg = true " +
		"WHERE sal_sales_trend_total_flg = false;"
		)
	public int updateSalesTrendTotalFlg();

	/**
	 * 売上動向集計済みフラグを「true」にします。
	 * @return
	 */
	@Sql(
		"UPDATE sales_combine_base " +
		"SET sal_sales_trend_total_flg = true " +
		"WHERE " +
		"/*IF from_date != null*/to_char(sal_open_date, 'yyyymmdd') >= /*from_date*/ and /*END*/ " +
		"sal_sales_trend_total_flg = false;"
		)
	@Arguments( { "from_date" })
	public int updateSalesTrendTotalFlgForBatch(String from_date);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_combine_base tb1 " +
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
}
