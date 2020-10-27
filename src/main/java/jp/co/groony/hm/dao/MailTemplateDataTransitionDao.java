/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * メールテンプレートデータ移行管理TBL DAO
 * @author ootsubo
 *
 */
@S2Dao(bean=MailTemplateDataTransitionDto.class)
public interface MailTemplateDataTransitionDao {

	/**
	 * 全件検索
	 * @return
	 */
	public List<MailTemplateDataTransitionDto> selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"get_item_name('"+HmConst.HCD_MAIL_TEMPLATE_IMPEXP_STS+"', mail_tmp_import_status) AS mailTmpImportStatusName, " +
				"get_item_name('"+HmConst.HCD_MAIL_TEMPLATE_IMPEXP_STS+"', mail_tmp_export_status) AS mailTmpExportStatusName " +
			"FROM " +
				"mail_template_data_transition " +
			"WHERE " +
				"company_cd = /*companyCd*/ " 
			)
	@Arguments("companyCd")
	public MailTemplateDataTransitionDto selectById(Integer companyCd);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(MailTemplateDataTransitionDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(MailTemplateDataTransitionDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(MailTemplateDataTransitionDto dto);

	/**
	 * エクスポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportStatus", "updUser"})
	public int updateExportStatus(Integer companyCd, String exportStatus, String updUser);

	/**
	 * エクスポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_export_allcnt=/*exportAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportAllcnt", "updUser"})
	public int updateExportAllcnt(Integer companyCd, Integer exportAllcnt, String updUser);
	
	/**
	 * エクスポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_export_cnt = /*exportCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportCnt", "updUser"})
	public int updateExportCnt(Integer companyCd, Integer exportCnt, String updUser);

	/**
	 * エクスポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_export_percent=/*exportPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportPercent", "updUser"})
	public int updateExportPercent(Integer companyCd, Integer exportPercent, String updUser);

	/**
	 * エクスポート日時の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);
	
	/**
	 * インポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_import_status=/*importStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importStatus", "updUser"})
	public int updateImportStatus(Integer companyCd, String importStatus, String updUser);

	/**
	 * インポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_import_allcnt=/*importAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importAllcnt", "updUser"})
	public int updateImportAllcnt(Integer companyCd, Integer importAllcnt, String updUser);
	
	/**
	 * インポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_import_cnt = /*importCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importCnt", "updUser"})
	public int updateImportCnt(Integer companyCd, Integer importCnt, String updUser);

	/**
	 * インポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_import_errcnt = /*importErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importErrcnt", "updUser"})
	public int updateImportErrcnt(Integer companyCd, Integer importErrcnt, String updUser);
	
	/**
	 * インポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_import_percent=/*importPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importPercent", "updUser"})
	public int updateImportPercent(Integer companyCd, Integer importPercent, String updUser);

	/**
	 * インポート日時の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mail_template_data_transition SET mail_tmp_import_datetime=/*importDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP, mail_tmp_import_file=/*fileName*/ WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importDatetime", "updUser", "fileName"})
	public int updateImportDatetime(Integer companyCd, Timestamp importDatetime, String updUser, String fileName);
}
