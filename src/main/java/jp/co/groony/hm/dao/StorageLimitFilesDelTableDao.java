/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.StorageLimitFilesDelTableDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author h.ikemoto
 *
 */
@S2Dao(bean=StorageLimitFilesDelTableDto.class)
public interface StorageLimitFilesDelTableDao {

	/**
	 * ファイルパスで取得
	 * @param companyCd
	 * @param filePath
	 * @return
	 */
	@Sql(
		"select * from storage_limit_files_del_table where company_cd = /*companyCd*/ and file_path = /*filePath*/"
		)
	@Arguments({ "companyCd","filePath" })
	public List<StorageLimitFilesDelTableDto> selectByFilePath(Integer companyCd, String filePath);

	/**
	 * @param storageLimitFilesDelTableDto
	 * @return
	 */
	public int insert(StorageLimitFilesDelTableDto storageLimitFilesDelTableDto);

	/**
	 * @param storageLimitFilesDelTableDto
	 * @return
	 */
	public int update(StorageLimitFilesDelTableDto storageLimitFilesDelTableDto);

	/**
	 * @param storageLimitFilesDelTableDto
	 * @return
	 */
	public int delete(StorageLimitFilesDelTableDto storageLimitFilesDelTableDto);

	/**
	 * ファイルパスで削除
	 * @param companyCd
	 * @param filePath
	 * @return
	 */
	@Sql(
		"delete from storage_limit_files_del_table where company_cd = /*companyCd*/ and file_path = /*filePath*/"
		)
	@Arguments({ "companyCd","filePath" })
	public int deleteByFilePath(Integer companyCd, String filePath);

	/**
	 * 引数のテーブルを引数の条件で削除する
	 * @param companyCd
	 * @param filePath
	 * @return
	 */
	@Sql(
		"delete from /*$delTableName*/ where /*$wherePkStr*/"
		)
	@Arguments({ "delTableName","wherePkStr" })
	public int deleteRelationTable(String delTableName, String wherePkStr);

}
