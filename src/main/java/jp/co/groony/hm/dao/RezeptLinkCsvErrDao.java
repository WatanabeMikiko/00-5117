package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.RezeptLinkCsvErrDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 他社レセコン連携 CSV連携エラー
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=RezeptLinkCsvErrDto.class)
public interface RezeptLinkCsvErrDao {

	/**
	 * 登録
	 *
	 * @param rezeptLinkCsvErrDto
	 * @return
	 */
	public int insert(RezeptLinkCsvErrDto rezeptLinkCsvErrDto);

	/**
	 * リストで登録
	 *
	 * @param rezeptLinkCsvErrDtoList
	 * @return
	 */
	public int insertBatch(List<RezeptLinkCsvErrDto> rezeptLinkCsvErrDtoList);

	/**
	 * エラーファイル名、ファイル区分により件数取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param errorFileName
	 * @param fileKbn
	 * @return
	 */
	@Sql(
		"select count(1) from rezept_link_csv_err " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and error_file_name = /*errorFileName*/ and file_kbn = /*fileKbn*/ "
	)
	@Arguments( { "companyCd", "officeCd", "errorFileName", "fileKbn" })
	public int selectCntByErrorFileNameKbn(Integer companyCd, Integer officeCd, String errorFileName, Integer fileKbn);


	/**
	 * エラーファイル名、ファイル区分により取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param errorFileName
	 * @param fileKbn
	 * @return
	 */
	@Sql(
		"select * from rezept_link_csv_err " +
		"where " +
		"company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and error_file_name = /*errorFileName*/ and file_kbn = /*fileKbn*/ " +
		"order by link_id, branch_number" +
		" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
	)
	@Arguments( { "companyCd", "officeCd", "errorFileName", "fileKbn", "dispCntFrom", "dispCnt" })
	public List<RezeptLinkCsvErrDto> selectByErrorFileNameKbn(Integer companyCd, Integer officeCd, String errorFileName, Integer fileKbn, int dispCntFrom, int dispCnt);

	/**
	 * 1ヶ月前のレコードを削除
	 * @return
	 */
	@Sql("DELETE FROM rezept_link_csv_err WHERE to_char(reg_date, 'yyyymmddhh24miss') < to_char(current_timestamp + '-1 months', 'yyyymmddhh24miss')")
	public void delete1Month();


}
