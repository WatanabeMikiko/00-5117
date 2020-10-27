/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HirePurchaseImportDataTransitionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author k.watabe
 *
 */
@S2Dao(bean=HirePurchaseImportDataTransitionDto.class)
public interface HirePurchaseImportDataTransitionDao {

	/**
	 * @return
	 */
	public HirePurchaseImportDataTransitionDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
		"SELECT " +
			"*, " +
			"get_item_name('"+ HmConst.HCD_KOKYAKU_INPORT_STATUS + "', hdt_import_status) AS hdtImportStatusName " +
		"FROM " +
			"hire_purchase_import_data_transition " +
		"WHERE " +
			"company_cd = /*companyCd*/1"
	)
	@Arguments("companyCd")
	public HirePurchaseImportDataTransitionDto selectById(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(HirePurchaseImportDataTransitionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(HirePurchaseImportDataTransitionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(HirePurchaseImportDataTransitionDto dto);

	/**
	 * インポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_status=/*importStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importStatus", "updUser"})
	public int updateImportStatus(Integer companyCd, String importStatus, String updUser);

	/**
	 * インポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_allcnt=/*importAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importAllcnt", "updUser"})
	public int updateImportAllcnt(Integer companyCd, Integer importAllcnt, String updUser);

	/**
	 * インポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_cnt = /*importCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importCnt", "updUser"})
	public int updateImportCnt(Integer companyCd, Integer importCnt, String updUser);

	/**
	 * インポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_errcnt = /*importErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importErrcnt", "updUser"})
	public int updateImportErrCnt(Integer companyCd, Integer importErrcnt, String updUser);

	/**
	 * インポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_percent=/*importPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importPercent", "updUser"})
	public int updateImportPercent(Integer companyCd, Integer importPercent, String updUser);

	/**
	 * インポートファイル名の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_file=/*importFile*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importFile", "updUser"})
	public int updateImportFile(Integer companyCd, String importFile, String updUser);

	/**
	 * インポート日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE hire_purchase_import_data_transition SET hdt_import_datetime=/*importDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importDatetime", "updUser"})
	public int updateImportDatetime(Integer companyCd, Timestamp importDatetime, String updUser);
}