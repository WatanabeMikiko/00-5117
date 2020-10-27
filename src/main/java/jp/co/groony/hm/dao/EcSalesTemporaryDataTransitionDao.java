package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.EcSalesTemporaryDataTransition;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=EcSalesTemporaryDataTransition.class)
public interface EcSalesTemporaryDataTransitionDao {

	public List<EcSalesTemporaryDataTransition> selectAll();

	@Arguments("company_cd")
	public EcSalesTemporaryDataTransition selectById(Integer companyCd);

	public int insert(EcSalesTemporaryDataTransition ecSalesTemporaryDataTransition);

	public int update(EcSalesTemporaryDataTransition ecSalesTemporaryDataTransition);

	public int delete(EcSalesTemporaryDataTransition ecSalesTemporaryDataTransition);

	/**
	 * エクスポート予定数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE ec_sales_temporary_data_transition SET ecst_export_allcnt=/*exportAllcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportAllcnt", "updUser"})
	public int updateExportAllcnt(Integer companyCd, Integer exportAllcnt, String updUser);
	/**
	 * エクスポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE ec_sales_temporary_data_transition SET ecst_export_status=/*exportStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportStatus", "updUser"})
	public int updateExportStatus(Integer companyCd, String exportStatus, String updUser);
	/**
	 * エクスポート済み件数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE ec_sales_temporary_data_transition SET ecst_export_cnt = /*exportCnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportCnt", "updUser"})
	public int updateExportCnt(Integer companyCd, Integer exportCnt, String updUser);
	/**
	 * エクスポート進捗の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE ec_sales_temporary_data_transition SET ecst_export_percent=/*exportPercent*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportPercent", "updUser"})
	public int updateExportPercent(Integer companyCd, Integer exportPercent, String updUser);
	/**
	 * エクスポート日時の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE ec_sales_temporary_data_transition SET ecst_export_datetime=/*exportDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "exportDatetime", "updUser"})
	public int updateExportDatetime(Integer companyCd, Timestamp exportDatetime, String updUser);

}
