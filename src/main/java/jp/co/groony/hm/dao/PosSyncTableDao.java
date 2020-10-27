/**
 * 
 */
package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.PosSyncTableDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.framework.util.CaseInsensitiveMap;

/**
 * POS同期対象テーブル情報 Dao
 * 
 * @author t.ootsubo
 *
 */
@S2Dao(bean=PosSyncTableDto.class)
public interface PosSyncTableDao {

// SELECT ########################################################################
	
	/**
	 * 全件取得
	 * @return
	 */
	public List<PosSyncTableDto> selectAll();

	/**
	 * 主キーにより取得
	 * @param tableName
	 * @return
	 */
	@Arguments("table_name")
	public PosSyncTableDto selectById(String tableName);
	
	/**
	 * 現在日時取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"current_timestamp "
	)
	public Timestamp selectCurrentTimestamp();
	
	/**
	 * 同期対象テーブルのデータ取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"/*$tableName*/ tbl " +
		"WHERE " +
			"( " +
				"tbl.sync_key_date > /*syncTermStart*/ " +
				"AND " +
				"tbl.sync_key_date <= /*syncTermEnd*/ " +
			") " +
			"/*IF companyCd != null*/AND tbl.company_cd = /*companyCd*//*END*/ " +
			"/*IF officeCd != null*/AND tbl.office_cd = /*officeCd*//*END*/ " 
	)
	@Arguments( { "tableName", "companyCd", "officeCd", "syncTermStart", "syncTermEnd" })
	public List<CaseInsensitiveMap> selectSyncData( String tableName, Integer companyCd, Integer officeCd, Timestamp syncTermStart, Timestamp syncTermEnd  );
	
	/**
	 * 顧客マスタ＋顧客所属店舗マッピング同期のデータ取得
	 *
	 * @return
	 */
	@Sql(
		"SELECT " +
			"tbl.* " +
		"FROM " +
			"/*$tableName*/ tbl " +
		"INNER JOIN kokyaku_office_mapping USING(company_cd, office_cd, kokyaku_cd) " + // 顧客所属店舗マッピングとJOIN
		"WHERE " +
			"( " +
				"tbl.sync_key_date > /*syncTermStart*/ " +
				"AND " +
				"tbl.sync_key_date <= /*syncTermEnd*/ " +
			") " +
			"/*IF companyCd != null*/AND tbl.company_cd = /*companyCd*//*END*/ " +
			"/*IF officeCd != null*/AND tbl.office_cd = /*officeCd*//*END*/ "
	)
	@Arguments( { "tableName", "companyCd", "officeCd", "syncTermStart", "syncTermEnd" })
	public List<CaseInsensitiveMap> selectKokyakuOfficeSyncData( String tableName, Integer companyCd, Integer officeCd, Timestamp syncTermStart, Timestamp syncTermEnd  );

	/**
	 * テーブル情報（カラムの型情報）取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"pa.attname, " +
			"replace( pa.attname, '_', '' ) AS s2dao_column_name, " +
			"pt.typname " +
		"FROM " +
			"pg_class pc, " +
			"pg_attribute pa, " +
			"pg_type pt " +
		"WHERE " +
			"pc.relkind = 'r' " +
		    "AND " +
			"pc.relname = /*tableName*/ " +
		    "AND " +
			"pa.attrelid = ( SELECT relid FROM pg_stat_all_tables WHERE relname = /*tableName*/ ) " +
		    "AND " +
			"pa.attnum > 0 " +
		    "AND " +
			"pt.oid = pa.atttypid "
	)
	@Arguments( { "tableName" })
	public List<CaseInsensitiveMap> selectTableInfo( final String tableName );
	
	/**
	 * テーブル情報（主キーのカラム名リスト）取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"pa.attname " +
		"FROM " +
			"pg_attribute pa " +
			"JOIN pg_stat_user_tables psut ON pa.attrelid = psut.relid " +
			"JOIN pg_constraint pc ON pa.attnum = ANY (pc.conkey) " +
			"JOIN pg_type pt ON pt.oid = pa.atttypid " +
		"WHERE " +
			"psut.relname = /*tableName*/ " +
			"AND " +
			"pc.contype = 'p' " +
			"AND " +
			"pc.conrelid = psut.relid "
	)
	@Arguments( { "tableName" })
	public List<String> selectPrimaryKeyList( final String tableName );
	
	/**
	 * 同期対象データ件数取得
	 * @return
	 */
	@Sql(
		"SELECT " +
			"count(1) " +
		"FROM " +
			"/*$tableName*/ " +
		"WHERE " +
			"/*$where*/ "
	)
	@Arguments( { "tableName", "where" })
	public int selectCntSyncData( final String tableName, final String where );
	
	/**
	 * シーケンス取得前にデータ件数を取得（recovery_sequence）
	 * @return
	 */
	@Sql(
		"SELECT " +
			"count(1) " +
		"FROM " +
			"/*$tableName*/ " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND " +
			"/*$columnName*/ LIKE /*condOfficeCd*/"
	)
	@Arguments( { "columnName", "tableName", "companyCd", "condOfficeCd" })
	public Integer selectDataCnt( final String columnName, final String tableName, final Integer companyCd, final String condOfficeCd );
	
	/**
	 * シーケンス値取得（recovery_sequence）
	 * @return
	 */
	@Sql(
		"SELECT " +
			"max(CAST(regexp_replace(/*$columnName*/, '[0-9]*-[0-9]*-', '') AS INTEGER)) " +
		"FROM " +
			"/*$tableName*/ " +
		"WHERE " +
			"company_cd = /*companyCd*/ " +
			"AND " +
			"/*$columnName*/ LIKE /*condOfficeCd*/"
	)
	@Arguments( { "columnName", "tableName", "companyCd", "condOfficeCd" })
	public Integer selectSequence( final String columnName, final String tableName, final Integer companyCd, final String condOfficeCd );

	/**
	 * 同期対象テーブルのデータ取得
	 * @return
	 */
	@Sql(
		"SELECT ( " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$tableName*/ tbl " +
				"WHERE " +
					"( " +
						"tbl.sync_key_date > /*syncTermStart*/ " +
						"AND " +
						"tbl.sync_key_date <= /*syncTermEnd*/ " +
					") " +
					"/*IF companyCd != null*/AND tbl.company_cd = /*companyCd*//*END*/ " +
					"/*IF officeCd != null*/AND tbl.office_cd = /*officeCd*//*END*/ " +
			") + " +
			"( " +
				"SELECT " +
					"COUNT(1) " +
				"FROM " +
					"/*$tableName*/_del_history tbldel " +
				"WHERE " +
					"( " +
						"tbldel.sync_key_date > /*syncTermStart*/ " +
						"AND " +
						"tbldel.sync_key_date <= /*syncTermEnd*/ " +
					") " +
					"/*IF companyCd != null*/AND tbldel.company_cd = /*companyCd*//*END*/ " +
					"/*IF officeCd != null*/AND tbldel.office_cd = /*officeCd*//*END*/ " +
			") " +
		") "
	)
	@Arguments( { "tableName", "companyCd", "officeCd", "syncTermStart", "syncTermEnd" })
	public Integer selectCountSyncData( String tableName, Integer companyCd, Integer officeCd, Timestamp syncTermStart, Timestamp syncTermEnd  );
	
// INSERT ########################################################################
	
	/**
	 * 登録
	 * @param PosSyncTableDto
	 * @return
	 */
	public int insert(PosSyncTableDto posSyncTable);
	
	/**
	 * 同期 上りデータ登録
	 * @return
	 */
	@Sql(
		"INSERT INTO " +
			"/*$tableName*/ " +
		" ( " +
			"/*$column*/ " +
		" ) " +
		" VALUES " +
		" ( " +
			"/*$data*/ " +
		" ) "
		)
	@Arguments( { "tableName", "column", "data" })
	public int insertSyncPosData(String tableName, String column, String data);

// UPDATE ########################################################################
	
	/**
	 * 更新
	 * @param PosSyncTableDto
	 * @return
	 */
	public int update(PosSyncTableDto posSyncTable);
	
	/**
	 * 同期 上りデータ更新
	 * @return
	 */
	@Sql(
		"UPDATE " +
			"/*$tableName*/ " +
		"SET " +
			"/*$data*/ " +
		"WHERE " +
			"/*$where*/ "
		)
	@Arguments( { "tableName", "data", "where" })
	public int updateSyncPosData(String tableName, String data, String where);

// DELETE ########################################################################
	
	/**
	 * 削除
	 * @param PosSyncTableDto
	 * @return
	 */
	public int delete(PosSyncTableDto posSyncTable);

}
