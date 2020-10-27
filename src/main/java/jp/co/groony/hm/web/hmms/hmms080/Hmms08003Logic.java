/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.dao.PosSyncTableDao;



/**
 * android POS 同期処理（recovery_sequence） ロジッククラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08003Logic extends Hmms080Logic {
	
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
	 * シーケンスのカレント値を取得。
	 */
	public Integer getSequenceValue( final Integer companyCd, final Integer officeCd, final String tableName, final String columnName ) throws Exception {
		
		String condOfficeCd = String.valueOf( officeCd ) + "-%-%";
		
		int cnt = this.posSyncTableDao.selectDataCnt( columnName, tableName, companyCd, condOfficeCd );
		if( cnt == 0 ) {
			return 0;
		}
    
		return this.posSyncTableDao.selectSequence( columnName, tableName, companyCd, condOfficeCd );
	}
}
