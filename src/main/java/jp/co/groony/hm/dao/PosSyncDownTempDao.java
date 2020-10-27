/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosSyncDownTempDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * POS同期（下り）一時テーブルDAO
 * @author shirokawa
 */
public interface PosSyncDownTempDao {

	/**
	 * テーブル存在するか？
	 * @param tableName
	 * @return
	 */
	@Sql(	"SELECT " +
				"COUNT(relname) >= 1 " +
			"FROM " +
				"pg_class " +
			"WHERE " +
				"relkind = 'r' " +
				"AND relname = /*tableName*/ ")
	@Arguments({"tableName"})
	public boolean selectExistTable(String tableName);
	
	/**
	 * 一時テーブル作成
	 * @param tableName
	 * @return
	 */
	@Sql(	"CREATE TABLE " +
				"/*$tableName*/ " +
			"( " +
				"sync_data_order integer NOT NULL, " +
				"sync_count integer NOT NULL, " +
				"sync_data_delete_flag boolean NOT NULL," +
				"sync_data text NOT NULL, " +
				"PRIMARY KEY (sync_data_order) " +
			") ")
	@Arguments({"tableName"})
	public int createTempTable(String tableName);
	
	/**
	 * 一時テーブル削除
	 * @param tableName
	 * @return
	 */
	@Sql(	"DROP TABLE " +
				"/*$tableName*/ ; ")
	@Arguments({"tableName"})
	public int removeTempTable(String tableName);
	
	/**
	 * インサート
	 * @param tableName
	 * @param posSyncDownTempDto
	 * @return
	 */
	@Sql(	"INSERT INTO /*$tableName*/ ( " +
				"sync_data_order, " +
				"sync_count, " +
				"sync_data_delete_flag, " +
				"sync_data " +
			") " +
			"VALUES (" +
				"/*posSyncDownTempDto.syncDataOrder*/, " +
				"/*posSyncDownTempDto.syncCount*/, " +
				"/*posSyncDownTempDto.syncDataDeleteFlag*/, " +
				"/*posSyncDownTempDto.syncData*/ " +
			") ")
	@Arguments({"tableName", "posSyncDownTempDto"})
	public int insert(String tableName, PosSyncDownTempDto posSyncDownTempDto);

	/**
	 * 同期データを取得する
	 * @param tableName
	 * @param syncCount
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"/*$tableName*/ " +
			"WHERE " +
				"sync_count = /*syncCount*/ " +
			"ORDER BY " +
				"sync_data_order ASC ")
	@Arguments({"tableName", "syncCount"})
	public List<PosSyncDownTempDto> selectTempTable(String tableName, Integer syncCount);

}
