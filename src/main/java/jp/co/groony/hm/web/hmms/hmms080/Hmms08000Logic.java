/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import jp.co.groony.hm.HmSyncConst;
import jp.co.groony.hm.dao.PosSyncTableDao;
import jp.co.groony.hm.dto.PosSyncDataDto;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;



/**
 * android POS 同期処理（上り） ロジッククラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08000Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08000Logic.class);
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS同期対象テーブル情報 Dao
	 */
	public PosSyncTableDao posSyncTableDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POS端末のデータを反映。
	 */
	public void txSyncPosData( final List<LinkedHashMap<String, PosSyncDataDto>> syncDataList ) throws Exception {
		
		// テーブル単位ループ
		for( LinkedHashMap<String, PosSyncDataDto> dataMap : syncDataList ) {
			
			// テーブル名
			final String tableName = String.valueOf( dataMap.get("tableName") );
			// カラムリスト
			@SuppressWarnings("unchecked")
			final List<String> columnList = (List<String>)dataMap.get("columnList");
			// データ型リスト
			@SuppressWarnings("unchecked")
			final List<String> typeList = (List<String>)dataMap.get("typeList");
			// レコードリスト
			@SuppressWarnings("unchecked")
			final List<List<String>> allDataList = (List<List<String>>)dataMap.get("allDataList");
			
			logger.debug("hmms08000(android POS 同期処理（上り）) テーブル名:" + tableName + " 件数:" + Integer.valueOf(allDataList.size()).toString());
			
			if( allDataList.size() == 0 ) {
				// 同期対象のレコードが1件も無い場合はスキップ。
				continue;
			}
		    
			// 主キーカラム名リスト取得
			List<Integer> pkIndexList = new ArrayList<Integer>();
			List<String> pKeyList = this.getPrimaryKeyList( tableName );
			for( String pKey : pKeyList ) {
			    pkIndexList.add( columnList.indexOf( pKey ) );
			}
			
			// 同期区分取得
			int syncKbnIndex = columnList.indexOf( "sync_kbn" );
			
			// レコード単位ループ
			for( List<String> dataList : allDataList ) {
				
				String sqlWhere = this.makeWhere( pkIndexList, tableName, columnList, typeList, dataList );
				
				// insertの場合のデータ存在確認
				String syncKbn = dataList.get( syncKbnIndex );
				if( syncKbn.equals( HmSyncConst.SYNC_KBN_INSERT ) == true ) {
					// データ存在確認
					int cnt = this.posSyncTableDao.selectCntSyncData( tableName, sqlWhere );
					if( cnt > 0 ) {
						logger.warn( 
								"sync_kbn='1'だが、既にデータが存在する為、UPDATEを実行する。\n" +
								"[テーブル名]" + tableName + "\n" +
								"[対象データ]" + sqlWhere
								);
						// 更新
						this.update( tableName, columnList, typeList, dataList, sqlWhere );
					} else {
						// 登録
						this.insert( tableName, columnList, typeList, dataList );
					}
				} else if( syncKbn.equals( HmSyncConst.SYNC_KBN_UPDATE ) == true ) {
					// 更新
					this.update( tableName, columnList, typeList, dataList, sqlWhere );
				}
				
			}
		}
	}
	
	/**
	 * データ存在確認
	 * @return
	 */
	private String makeWhere( final List<Integer> pkIndexList, final String tableName, final List<String> columnList, final List<String> typeList, List<String> dataList ) {
		
		// データ存在確認クエリ文字列格納 StringBuilder
		StringBuilder sbWhere = new StringBuilder();
		
		// 存在確認SELECTクエリのWHERE句生成
		for( int i=0; i<pkIndexList.size(); i++ ) {
			int pkIndex = pkIndexList.get(i);
			
			String data = dataList.get(pkIndex);
			String column = columnList.get(pkIndex);
			String type = typeList.get(pkIndex);
			
			if( HmSyncConst.NUMERIC_TYPE_MAP.get( type ) == null ) {
				sbWhere.append( column + " = '" + data + "'" );
			} else {
				sbWhere.append( column + " = " + data );
			}
			
			if( i + 1 < pkIndexList.size() ) {
				sbWhere.append( " AND " );
			}
		}
		return sbWhere.toString();
	}
	
	/**
	 * 登録
	 */
	private void insert( final String tableName, final List<String> columnList, final List<String> typeList, List<String> dataList ) {
		
		// カラム部
		StringBuilder sbColumn = new StringBuilder();
		// データ部
		StringBuilder sbData = new StringBuilder();
		
		// カラム単位
		for( int i=0; i<dataList.size(); i++ ) {
			
			String column = columnList.get(i);
			
			if( column.equals( "sync_kbn" ) || column.equals( "sync_key_date" ) ) {
				continue;
			}
			
			sbColumn.append( column );
			if( i + 1 < dataList.size() ) {
				sbColumn.append( "," );
			}
			
			String type = typeList.get(i);
			String data = dataList.get(i);
			
			if( GrStr.isBlank( data ) == true ) {
				// 空文字はnull判定。
				sbData.append( "null" );
			} else {
				if( HmSyncConst.NUMERIC_TYPE_MAP.get( type ) == null ) {
					if( type.equals("bool") == true ) {
						// booleanの場合、数値から true・false に変換する。
						if( data.equals( "1" ) == true ) {
							sbData.append( "true" );
						} else {
							sbData.append( "false" );
						}
					 } else {
						// boolean・数値系の型以外はシングルクォートで囲う。
						 sbData.append( "E'" + data.replace( "'", "''" ).replace( "\\", "\\\\" ) + "'" );
					 }
				} else {
					sbData.append( data );
				}
			}
			if( i + 1 < dataList.size() ) {
				sbData.append( "," );
			}
		}
		if( sbColumn.toString().endsWith( "," ) == true ) {
			sbColumn.deleteCharAt( sbColumn.toString().length() - 1 );
		}
		if( sbData.toString().endsWith( "," ) == true ) {
			sbData.deleteCharAt( sbData.toString().length() - 1 );
		}
		
		// SQL実行
		this.posSyncTableDao.insertSyncPosData( tableName, sbColumn.toString(), sbData.toString() );
	}
	
	/**
	 * 更新
	 */
	private void update( final String tableName, final List<String> columnList, final List<String> typeList, List<String> dataList, final String sqlWhere ) {
		
		// UPDATEクエリ SET句 文字列
		StringBuilder sbData = new StringBuilder();
		
		// カラム単位
		for( int i=0; i<dataList.size(); i++ ) {
			
			String data = dataList.get(i);
			String column = columnList.get(i);
			String type = typeList.get(i);
			
			if( column.equals( "sync_kbn" ) || column.equals( "sync_key_date" ) ) {
				continue;
			}
			
			if( GrStr.isBlank( data ) == true ) {
				data = "null";
			} else {
				if( HmSyncConst.NUMERIC_TYPE_MAP.get( type ) == null ) {
					if( type.equals("bool") == true ) {
						// booleanの場合、数値から true・false に変換する。
						if( data.equals( "1" ) == true ) {
							data = "true";
						} else {
							data = "false";
						}
					 } else {
						// boolean・数値系の型以外はシングルクォートで囲う。
						 data = "'" + data.replace( "'", "''" ).replace( "\\", "\\\\" ) + "'";
					 }
				}
			}
			
			sbData.append( column + "=" + data );
			
			if( i + 1 < dataList.size() ) {
				sbData.append( "," );
			}
		}
		if( sbData.toString().endsWith( "," ) == true ) {
			sbData.deleteCharAt( sbData.toString().length() - 1 );
		}
		
		// SQL実行
		this.posSyncTableDao.updateSyncPosData( tableName, sbData.toString(), sqlWhere );
	}

/*----------------------------------------------*/
/* DAO参照メソッド 								*/
/*----------------------------------------------*/
	/**
	 * テーブル情報（主キーのカラムリスト）取得
	 */
	private List<String> getPrimaryKeyList( final String tableName ) {
		
		return this.posSyncTableDao.selectPrimaryKeyList( tableName );
	}
}
