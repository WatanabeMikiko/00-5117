/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.dto.ShiftPatternTransitionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * @author ube
 *
 */
@S2Dao(bean=ShiftPatternTransitionDto.class)
public interface ShiftPatternTransitionDao {

	/**
	 * @return
	 */
	public ShiftPatternTransitionDto[] selectAll();

	/**
	 * @param companyCd
	 * @return
	 */
	@SqlFile
	@Arguments("companyCd")
	public ShiftPatternTransitionDto selectById(Integer companyCd);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(ShiftPatternTransitionDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(ShiftPatternTransitionDto dto);

	/**
	 * エクスポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportStatus", "updUser"})
	public int updateExportStatus(Integer companyCd, String exportStatus, String updUser);

	/**
	 * エクスポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_export_allcnt=/*exportAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportAllcnt", "updUser"})
	public int updateExportAllcnt(Integer companyCd, Integer exportAllcnt, String updUser);

	/**
	 * エクスポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_export_cnt = /*exportCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportCnt", "updUser"})
	public int updateExportCnt(Integer companyCd, Integer exportCnt, String updUser);

	/**
	 * エクスポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_export_percent=/*exportPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportPercent", "updUser"})
	public int updateExportPercent(Integer companyCd, Integer exportPercent, String updUser);

	/**
	 * エクスポート日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);

	/**
	 * インポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_import_status=/*importStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importStatus", "updUser"})
	public int updateImportStatus(Integer companyCd, String importStatus, String updUser);

	/**
	 * インポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_import_allcnt=/*importAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importAllcnt", "updUser"})
	public int updateImportAllcnt(Integer companyCd, Integer importAllcnt, String updUser);

	/**
	 * インポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_import_cnt = /*importCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importCnt", "updUser"})
	public int updateImportCnt(Integer companyCd, Integer importCnt, String updUser);

	/**
	 * インポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_import_errcnt = /*importErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importErrcnt", "updUser"})
	public int updateImportErrcnt(Integer companyCd, Integer importErrcnt, String updUser);

	/**
	 * インポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_import_percent=/*importPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importPercent", "updUser"})
	public int updateImportPercent(Integer companyCd, Integer importPercent, String updUser);

	/**
	 * インポート日時の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE shift_pattern_transition SET spt_import_datetime=/*importDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importDatetime", "updUser"})
	public int updateImportDatetime(Integer companyCd, Timestamp importDatetime, String updUser);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(ShiftPatternTransitionDto dto);

	/**
	 * 会社コードで削除
	 */
	@Sql("DELETE FROM shift_pattern_transition WHERE company_cd = /*companyCd*/")
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

}
