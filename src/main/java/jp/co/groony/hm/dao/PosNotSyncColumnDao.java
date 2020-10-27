/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.PosNotSyncColumnDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * POS同期対象外項目テーブル Dao
 * 
 * @author t.ootsubo
 *
 */
@S2Dao(bean=PosNotSyncColumnDto.class)
public interface PosNotSyncColumnDao {

// SELECT ########################################################################
	
	/**
	 * 全件取得
	 * @return
	 */
	public List<PosNotSyncColumnDto> selectAll();

	/**
	 * 主キーによる取得
	 * 
	 * @param tableName
	 * @param columnName
	 * @return
	 */
	@Arguments({ "table_name", "column_name" })
	public PosNotSyncColumnDto selectById(String tableName, String columnName);

// INSERT ########################################################################
	
	/**
	 * 登録
	 * 
	 * @param posNotSyncColumn
	 * @return
	 */
	public int insert(PosNotSyncColumnDto posNotSyncColumn);

// UPDATE ########################################################################
	
	/**
	 * 更新
	 * 
	 * @param posNotSyncColumn
	 * @return
	 */
	public int update(PosNotSyncColumnDto posNotSyncColumn);

// DELETE ########################################################################
	
	/**
	 * 削除
	 * 
	 * @param posNotSyncColumn
	 * @return
	 */
	public int delete(PosNotSyncColumnDto posNotSyncColumn);

}
