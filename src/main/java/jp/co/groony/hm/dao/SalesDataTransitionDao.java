package jp.co.groony.hm.dao;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesDataTransitionDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=SalesDataTransitionDto.class)
public interface SalesDataTransitionDao  {

	public SalesDataTransitionDto[] selectAll();

	@Arguments("company_cd")
	public SalesDataTransitionDto selectById(int companyCd);

	/**
	 * 顧客インポート・エクスポート情報取得
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"*, " +
				"get_item_name('"+HmConst.HCD_GOODS_IMPEXP_STS+"', sdt_import_status) AS salesImportStatusName, " +
				"get_item_name('"+HmConst.HCD_GOODS_IMPEXP_STS+"', sdt_export_status) AS salesExportStatusName " +
			"FROM " +
				"sales_data_transition " +
			"WHERE " +
				"company_cd = /*companyCd*/"
			)
	@Arguments("companyCd")
	public SalesDataTransitionDto selectSalesIoData(Integer companyCd);
	
	
	public int insert(SalesDataTransitionDto salesDataTransitionDto);

	/**
	 * 売上データインポート処理パーセントの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE sales_data_transition SET sdt_import_percent=/*impPercent*/, upd_user=/*updUser*/, /*IF fileName != null*/sdt_import_file=/*fileName*/,/*END*/ /*IF fileDetailName != null*/sdt_import_detail_file=/*fileDetailName*/,/*END*/ upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "impPercent", "updUser", "fileName", "fileDetailName"})
	public int updateImpPercent(Integer companyCd, int impPercent, String updUser, String fileName ,String fileDetailName);	
	
	/**
	 * 売上データインポートファイル名の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE sales_data_transition SET sdt_import_file=/*importFile*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importFile", "updUser"})
	public int updateImpFile(Integer companyCd, String importFile, String updUser);	
	
	/**
	 * 売上明細データインポートファイル名の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE sales_data_transition SET sdt_import_detail_file=/*importFile*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importFile", "updUser"})
	public int updateImpDetailFile(Integer companyCd, String importFile, String updUser);	
	
	/**
	 * 売上データインポート日時の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE sales_data_transition SET sdt_import_datetime=/*importDatetime*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importDatetime", "updUser"})
	public int updateImportDatetime(Integer companyCd, Timestamp importDatetime, String updUser);	
	
	/**
	 * 売上データインポートエラー件数の更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE sales_data_transition SET sdt_import_errcnt=/*importErrcnt*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importErrcnt", "updUser"})
	public int updateImportErrCnt(Integer companyCd, int importErrcnt, String updUser);	
	
	/**
	 * 売上データインポートステータスの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE sales_data_transition SET sdt_import_status=/*importStatus*/, upd_user=/*updUser*/, upd_date=CURRENT_TIMESTAMP WHERE company_cd=/*companyCd*/")
	@Arguments( {"companyCd", "importStatus", "updUser"})
	public int updateImportStatus(Integer companyCd, String importStatus, String updUser);		
	
	
	public int update(SalesDataTransitionDto salesDataTransitionDto);

	public int delete(SalesDataTransitionDto salesDataTransitionDto);

}
