/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.dao.PosNotSyncColumnDao;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dto.PosNotSyncColumnDto;
import jp.co.groony.hm.dto.PosSyncDataDto;
import jp.co.groony.hm.dto.PosSyncTableDto;
import net.arnx.jsonic.JSON;

import org.seasar.framework.util.CaseInsensitiveMap;


/**
 * android POS 同期処理（下り） ロジッククラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08001Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;
	
	/**
	 * POS同期対象外項目テーブル Dao
	 */
	public PosNotSyncColumnDao posNotSyncColumnDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POS端末に反映する対象データのJSONデータを生成する。
	 */
	public String createJsonData( final Integer companyCd, final Integer officeCd, final LinkedHashMap<String, String> tableInfoMap ) throws Exception {
		
		// 同期範囲日時（終了）
		Timestamp syncTermEnd = this.getDbCurrentTimestamp();
		
		// 同期対象外カラムリスト取得
		LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap = this.getPosNotSyncColumnList();
		
		// POSに送信する同期対象データ格納リスト
		List<PosSyncDataDto> syncDataDtoList = new ArrayList<PosSyncDataDto>();
		
		for(Iterator<Map.Entry<String, String>> iterator = tableInfoMap.entrySet().iterator(); iterator.hasNext();) {
			
		    Map.Entry<String, String> entry = (Map.Entry<String, String>)iterator.next();
		    
		    // 同期範囲日時（開始）
		    String syncKeyDate = entry.getValue();
		    if( syncKeyDate == null ) {
		    	syncKeyDate = "1970-01-01 00:00:00";
		    }
			Timestamp syncTermStart = Timestamp.valueOf( syncKeyDate );
		    
			// 同期対象テーブル取得
			PosSyncTableDto posSyncTableDto = this.getPosSyncTable( entry.getKey() );
			
			if( posSyncTableDto.getDownFlag() == false ) {
				// 下り反映の対象外のテーブルの場合はスキップ。
				continue;
			}
				
			// 【登録・更新】各テーブル単位 同期対象データ取得
			String tableName = posSyncTableDto.getTableName();
			List<CaseInsensitiveMap> syncDataList = this.getPosSyncDataList( posSyncTableDto, tableName, companyCd, officeCd, syncTermStart, syncTermEnd );
			// 【登録・更新】テーブル情報（カラムの型情報）取得
			List<CaseInsensitiveMap> tableInfoMapList = this.getPosSyncTypeList( tableName );
			// 【登録・更新】JSONデータ生成
			PosSyncDataDto syncDataDtoUpdate = this.getSyncData( tableName, syncDataList, posNotSyncColumnHashMap, tableInfoMapList );
			syncDataDtoUpdate.setSyncDate( this.formatTimestampStr( syncTermEnd.toString() ) );
			
			// 【削除】各テーブル単位 同期対象データ取得
			String tableNameDel = tableName + "_del_history";
			List<CaseInsensitiveMap> syncDataListDelete = this.getPosSyncDataList( posSyncTableDto, tableNameDel, companyCd, officeCd, syncTermStart, syncTermEnd );
			// 【削除】テーブル情報（カラムの型情報）取得
			List<CaseInsensitiveMap> tableInfoMapListDelete = this.getPosSyncTypeList( tableNameDel );
			// 【削除】JSONデータ生成
			PosSyncDataDto syncDataDtoDelete = this.getSyncData( tableNameDel, syncDataListDelete, posNotSyncColumnHashMap, tableInfoMapListDelete );
			syncDataDtoDelete.setSyncDate( this.formatTimestampStr( syncTermEnd.toString() ) );
			
			syncDataDtoList.add( syncDataDtoUpdate );
			syncDataDtoList.add( syncDataDtoDelete );
		}
		    
		return JSON.encode( syncDataDtoList );
	}
	
	/**
	 * 同期対象データをDTOに格納
	 */
	private PosSyncDataDto getSyncData( final String tableName, final List<CaseInsensitiveMap> syncDataList, final LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> posNotSyncColumnHashMap, final List<CaseInsensitiveMap> tableInfoMapList ) {
		
		// カラム名格納リスト
		List<String> columnList = new ArrayList<String>();
		// カラム型格納リスト
		List<String> typeList = new ArrayList<String>();
		// 全レコード格納リスト
		List<List<String>> allDataList = new ArrayList<List<String>>();
		// 1レコードのデータ格納リスト
		List<String> dataList = new ArrayList<String>();
		
		// 該当テーブルの同期対象レコード単位ループ
		int cnt = 0;
		for( Map<String, Object> syncDataMap : syncDataList ) {
			
			// カラム単位（同期データ）ループ
			for(Iterator<Map.Entry<String, Object>> iterator = syncDataMap.entrySet().iterator(); iterator.hasNext();) {
			    Map.Entry<String, Object> entry = (Map.Entry<String, Object>)iterator.next();
			    
			    // カラム名
			    String columnName = entry.getKey();
			    // 値
			    Object value = entry.getValue();
			    // 型
			    String type = null;
			    
			    // カラム単位（型情報） ループ
			    for( Map<String, String> tableInfoMap : tableInfoMapList ) {
			    	
			    	// カラム名
			    	String columnNameTemp = tableInfoMap.get( "attname" );
			    	// カラム名（アンダースコアが除去された形式）
				    String columnNameS2Dao = tableInfoMap.get( "s2daocolumnname" );
				    // 型
				    type = tableInfoMap.get( "typname" );
				    
				    // 除外対象チェック（テーブル名比較）
				    if( posNotSyncColumnHashMap.containsKey( tableName ) == true ) {
				    	// 該当テーブルの除外カラム格納Mapを取得
				    	HashMap<String, PosNotSyncColumnDto> notSyncColumnMap = posNotSyncColumnHashMap.get( tableName );
				    	if( columnName.equals( columnNameS2Dao ) == true) {
				    		// 除外対象チェック（カラム名比較）
					    	if( notSyncColumnMap.containsKey( columnNameTemp ) == true ) {
					    		// 除外対象の場合、除外情報を取得
					    		PosNotSyncColumnDto posNotSyncColumnDto = notSyncColumnMap.get( columnNameTemp );
					    		if( posNotSyncColumnDto.getDownFlag() == true ) {
					    			// 除外対象の場合はSQLに含めず continue
					    			continue;
					    		}
					    	}
				    	}
						
					}
				    
				    
				    // データ作成
				    if( columnNameS2Dao.equals( columnName ) == true ) {
				    	
				    	if( cnt == 0 ) {
				    		// カラム名と型は、データ単位ではなくテーブル単位で保持するので、初回のループ時のみ配列に格納する。
					    	columnList.add( columnNameTemp );
					    	typeList.add( type );
				    	}
				    	
				    	if( value == null ) {
				    		// null値の場合は、空文字に変換する。
				    		dataList.add( "" );
				    	} else {
				    		
				    		if( type.equals( "timestamp" ) || type.equals( "timestamptz" ) ) {
				    			dataList.add( this.formatTimestampStr( String.valueOf( value ) ) );
				    		} else {
				    			dataList.add( String.valueOf( value ) );
				    		}
				    	}
				    	
				    	break;
				    }
			    }
			}
			
			allDataList.add( new ArrayList<String>( dataList ) );
			dataList.clear();
			cnt++;
		}
		
		return new PosSyncDataDto( tableName, columnList, typeList, allDataList );
	}
	
	/**
	 * 日時の書式を変換（time zoneを除外）して文字列として返す
	 * 
	 * @param String
	 * @return
	 */
	private String formatTimestampStr( String timestampStr ) {
		
		String[] strs  =timestampStr.split("\\+");
		
		// ミリ秒以下を3桁固定に整形する。
		String[] parts = strs[0].split( "\\." );
		if( parts.length == 1 ) {
			return strs[0] + ".000";
		} else if( parts[1].length() == 1 ) {
			return parts[0] + "." + parts[1] + "00";
		} else if( parts[1].length() == 2 ) {
			return parts[0] + "." + parts[1] + "0";
		} else {
			return parts[0] + "." + parts[1];
		}
	}

/*----------------------------------------------*/
/* DAO参照メソッド 								*/
/*----------------------------------------------*/
	/**
	 * DB現在日時取得
	 */
	private Timestamp getDbCurrentTimestamp() {
		
		return this.posSyncTableDao.selectCurrentTimestamp();
	}
	
	/**
	 * 同期対象テーブル取得
	 */
	private PosSyncTableDto getPosSyncTable( final String tableName ) {
		
		return this.posSyncTableDao.selectById( tableName );
	}
	
	/**
	 * 同期対象外カラムリスト取得
	 */
	private LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> getPosNotSyncColumnList() {
		
		// テーブル単位 HashMap
		LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>> hashMapTable = new LinkedHashMap<String, LinkedHashMap<String, PosNotSyncColumnDto>>();
		
		// 同期対象外カラムリスト取得
		List<PosNotSyncColumnDto> posNotSyncColumnDtoList = this.posNotSyncColumnDao.selectAll();
		for( PosNotSyncColumnDto posNotSyncColumnDto : posNotSyncColumnDtoList ) {
			
			// カラム単位 HashMap
			LinkedHashMap<String, PosNotSyncColumnDto> hashMapColumn = new LinkedHashMap<String, PosNotSyncColumnDto>();
			hashMapColumn.put( posNotSyncColumnDto.getColumnName(), posNotSyncColumnDto );
			
			if( hashMapTable.containsKey( posNotSyncColumnDto.getTableName() ) == false ) {
				
				hashMapTable.put( posNotSyncColumnDto.getTableName(), hashMapColumn );
				
			} else {
				
				HashMap<String, PosNotSyncColumnDto> temp = hashMapTable.get( posNotSyncColumnDto.getTableName() );
				temp.putAll( hashMapColumn );
				
			}
		}
		
		return hashMapTable;
	}
	
	/**
	 * 各テーブル単位 同期対象データ取得
	 */
	private List<CaseInsensitiveMap> getPosSyncDataList( final PosSyncTableDto posSyncTableDto, final String tableName, Integer companyCd, Integer officeCd, final Timestamp syncTermStart, final Timestamp syncTermEnd ) {
		
		if( posSyncTableDto.getCompanyFlag() == false ) {
			companyCd = null;
		}
		if( posSyncTableDto.getOfficeFlag() == false ) {
			officeCd = null;
		}
		
		return this.posSyncTableDao.selectSyncData( tableName, companyCd, officeCd, syncTermStart, syncTermEnd );
	}
	
	/**
	 * テーブル情報（カラムの型情報）取得
	 */
	private List<CaseInsensitiveMap> getPosSyncTypeList( final String tableName ) {
		
		return this.posSyncTableDao.selectTableInfo( tableName );
	}
}
