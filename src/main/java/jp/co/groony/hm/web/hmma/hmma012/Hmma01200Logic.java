/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma012;

import java.util.List;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.hm.dao.GyousyaSKey;
import jp.co.groony.hm.dto.GyousyaDto;

/**
 * 顧客一覧画面(アプリ購入会社)
 * @author matuda
 * 
 * ※10/10/04 ootsubo hmmn00500Logicをコピー
 *
 */
public class Hmma01200Logic extends Hmma012Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	

	/**
	 * 業者DAO
	 */
	public GyousyaDao gyousyaDao;
	
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 検索全件数
	 */
	public int cntBySkey( GyousyaSKey skey ){
		
		return this.gyousyaDao.selCntBySchKey(skey);
		
	}
	
	/**
	 * 顧客検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<GyousyaDto> selectBySkey( GyousyaSKey skey, String sortType, int dispCntFrom, int dispCnt ) {
		
		return this.gyousyaDao.selPageBySchKey( skey, sortType, dispCntFrom, dispCnt);
	} 
}
