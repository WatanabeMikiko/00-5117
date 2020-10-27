/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDetailsCombineBaseDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 合算前売上明細
 * @author kakuta
 */
@S2Dao(bean=SalesDetailsCombineBaseDto.class)
public interface SalesDetailsCombineBaseDao {

	/**
	 * @author kakuta
	 *
	 * @return
	 */
	public SalesDetailsCombineBaseDto[] selectAll();

	/**
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param scbNo
	 * @param sdcbNo
	 * @return
	 */
	@Arguments({ "company_cd", "office_cd", "term_id", "scb_no", "sdcb_no" })
	public SalesDetailsCombineBaseDto selectById(Integer companyCd,
			Integer officeCd, String termId, Integer scbNo, Integer sdcbNo);

	/**
	 * @author kakuta
	 *
	 * @param salesDetailsCombineBaseDto
	 * @return
	 */
	public int insert(SalesDetailsCombineBaseDto salesDetailsCombineBaseDto);

	/**
	 * @author kakuta
	 *
	 * @param salesDetailsCombineBaseDto
	 * @return
	 */
	public int update(SalesDetailsCombineBaseDto salesDetailsCombineBaseDto);

	/**
	 * @author kakuta
	 *
	 * @param salesDetailsCombineBaseDto
	 * @return
	 */
	public int delete(SalesDetailsCombineBaseDto salesDetailsCombineBaseDto);

	/**
	 * POS側データ削除（アーカイブ）自動化対象データ同期区分更新
	 *
	 * @return
	 */
	@Sql(
		"UPDATE sales_details_combine_base tb1 " +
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
