/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesTicketsImportDataTransitionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 販売済チケットインポート情報移行管理
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=SalesTicketsImportDataTransitionDto.class)
public interface SalesTicketsImportDataTransitionDao {

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"*, " +
			"get_item_name('"+ HmConst.HCD_KOKYAKU_INPORT_STATUS + "', tdt_import_status) AS tdtImportStatusName " +
		"FROM " +
			"sales_tickets_import_data_transition " +
		"WHERE " +
			"company_cd = /*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/"
	)
	@Arguments( {"companyCd", "tdtTicketsKbn"} )
	public SalesTicketsImportDataTransitionDto selectById(Integer companyCd, String tdtTicketsKbn);

	/**
	 * @param ticketsImportDataTransitionDto
	 * @return
	 */
	public int insert(
			SalesTicketsImportDataTransitionDto ticketsImportDataTransitionDto);

	/**
	 * @param ticketsImportDataTransitionDto
	 * @return
	 */
	public int update(
			SalesTicketsImportDataTransitionDto ticketsImportDataTransitionDto);

	/**
	 * @param ticketsImportDataTransitionDto
	 * @return
	 */
	public int delete(
			SalesTicketsImportDataTransitionDto ticketsImportDataTransitionDto);

	/**
	 * インポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_status=/*importStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importStatus", "updUser", "tdtTicketsKbn"})
	public int updateImportStatus(Integer companyCd, String importStatus, String updUser, String tdtTicketsKbn);

	/**
	 * インポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_allcnt=/*importAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importAllcnt", "updUser", "tdtTicketsKbn"})
	public int updateImportAllcnt(Integer companyCd, Integer importAllcnt, String updUser, String tdtTicketsKbn);

	/**
	 * インポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_cnt = /*importCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importCnt", "updUser", "tdtTicketsKbn"})
	public int updateImportCnt(Integer companyCd, Integer importCnt, String updUser, String tdtTicketsKbn);

	/**
	 * インポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_errcnt = /*importErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importErrcnt", "updUser", "tdtTicketsKbn"})
	public int updateImportErrCnt(Integer companyCd, Integer importErrcnt, String updUser, String tdtTicketsKbn);

	/**
	 * インポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_percent=/*importPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importPercent", "updUser", "tdtTicketsKbn"})
	public int updateImportPercent(Integer companyCd, Integer importPercent, String updUser, String tdtTicketsKbn);

	/**
	 * インポートファイル名の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_file=/*importFile*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importFile", "updUser", "tdtTicketsKbn"})
	public int updateImportFile(Integer companyCd, String importFile, String updUser, String tdtTicketsKbn);

	/**
	 * インポート日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE sales_tickets_import_data_transition SET tdt_import_datetime=/*importDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/ and tdt_tickets_kbn = /*tdtTicketsKbn*/")
	@Arguments( {"companyCd", "importDatetime", "updUser", "tdtTicketsKbn"})
	public int updateImportDatetime(Integer companyCd, Timestamp importDatetime, String updUser, String tdtTicketsKbn);
}
