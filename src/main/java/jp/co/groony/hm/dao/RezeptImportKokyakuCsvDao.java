/**
 *
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.RezeptImportKokyakuCsvDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 他社レセコン連携 顧客 CSVファイル取り込み
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=RezeptImportKokyakuCsvDto.class)
public interface RezeptImportKokyakuCsvDao {

	/**
	 * 主キーにより件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param fileName
	 * @return
	 */
	@Sql(
		"select count(1) from rezept_import_kokyaku_csv " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and file_name = /*fileName*/ "
	)
	@Arguments( { "companyCd", "officeCd", "fileName" })
	public int selectCntByKey(Integer companyCd, Integer officeCd, String fileName);

	/**
	 * @param rezeptImportKokyakuCsvDto
	 * @return
	 */
	public int insert(RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto);

	/**
	 * @param rezeptImportKokyakuCsvDto
	 * @return
	 */
	public int update(RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto);

	/**
	 * @param rezeptImportKokyakuCsvDto
	 * @return
	 */
	public int delete(RezeptImportKokyakuCsvDto rezeptImportKokyakuCsvDto);

	/**
	 * 主キーにより更新
	 * 更新値がNULLなら更新無し（処理終了日時だけ無条件で更新する）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param fileName
	 * @param finishedCount
	 * @param recordCount
	 * @param errorCount
	 * @param errorFileName
	 * @param linkKeyFileName
	 * @param status
	 * @param dtaskId
	 * @param startTimestamp
	 * @param endTimestamp
	 * @param haUserId
	 * @return
	 */
	@Sql(
		"update rezept_import_kokyaku_csv set " +
		"/*IF finishedCount != null*/finished_count = /*finishedCount*/,/*END*/ " +
		"/*IF recordCount != null*/record_count = /*recordCount*/,/*END*/ " +
		"/*IF errorCount != null*/error_count = /*errorCount*/,/*END*/ " +
		"/*IF errorFileName != null*/error_file_name = /*errorFileName*/,/*END*/ " +
		"/*IF linkKeyFileName != null*/link_key_file_name = /*linkKeyFileName*/,/*END*/ " +
		"/*IF status != null*/status = /*status*/,/*END*/ " +
		"/*IF dtaskId != null*/dtask_id = /*dtaskId*/,/*END*/ " +
		"/*IF startTimestamp != null*/start_timestamp = /*startTimestamp*/,/*END*/ " +
		"end_timestamp = /*endTimestamp*/, " +
		"upd_user = /*haUserId*/, " +
		"upd_date = current_timestamp " +
		"where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and file_name = /*fileName*/"
		)
	@Arguments({ "companyCd", "officeCd", "fileName", "finishedCount", "recordCount", "errorCount", "errorFileName", "linkKeyFileName", "status", "dtaskId", "startTimestamp", "endTimestamp", "haUserId" })
	public int updateByKey(Integer companyCd, Integer officeCd, String fileName,
			Integer finishedCount, Integer recordCount, Integer errorCount, String errorFileName, String linkKeyFileName, Integer status,
			Integer dtaskId, Timestamp startTimestamp, Timestamp endTimestamp, String haUserId);

	/**
	 * ダイナミックタスクIDにより件数
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param dtaskId
	 * @return
	 */
	@Sql(
		"select * from rezept_import_kokyaku_csv " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and dtask_id = /*dtaskId*/ order by file_name"
	)
	@Arguments( { "companyCd", "officeCd", "dtaskId" })
	public List<RezeptImportKokyakuCsvDto> selectByDtaskId(Integer companyCd, Integer officeCd, Integer dtaskId);

	/**
	 * 1ヶ月前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM rezept_import_kokyaku_csv WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-1 months', 'yyyymmddhh24miss')")
	public void delete1Month();

	/**
	 * エラー無しを削除
	 * 条件「dtask_id is null」はhmms09006.htmlで実行されたもの
	 *
	 * @return
	 */
	@Sql(
		"DELETE FROM rezept_import_kokyaku_csv WHERE company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and file_name = /*fileName*/ and error_count = 0 and dtask_id is null"
	)
	@Arguments( { "companyCd", "officeCd", "fileName" })
	public int deleteNoErr(Integer companyCd, Integer officeCd, String fileName);


	/**
	 * エラー件数
	 * @return
	 */
	@Sql(
		"select error_count FROM rezept_import_kokyaku_csv WHERE company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and file_name = /*fileName*/"
	)
	@Arguments( { "companyCd", "officeCd", "fileName" })
	public int selectErrorCount(Integer companyCd, Integer officeCd, String fileName);
}
