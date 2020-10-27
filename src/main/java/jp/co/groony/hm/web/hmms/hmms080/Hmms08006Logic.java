/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import jp.co.groony.hm.dao.PosTermDao;



/**
 * android POS 同期処理（最終同期日時更新） ロジッククラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08006Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS端末情報 Dao
	 */
	public PosTermDao posTermDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 最終同期日時更新
	 */
	public void txSyncDate( final Integer companyCd, final Integer officeCd, final String termId ) throws Exception {
		
		this.posTermDao.updateSyncDate( companyCd, officeCd, termId, "system" );
	}
}
