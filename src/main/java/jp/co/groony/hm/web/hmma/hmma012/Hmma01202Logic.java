/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma012;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.GyousyaDto;

/**
 * 業者詳細情報
 * @author matuda
 *
 * ※10/10/04 ootsubo hmmn00500Logicをコピー
 */
public class Hmma01202Logic extends Hmma012Logic {
		
	/**
	 * 業者テーブルDAO
	 */
	public GyousyaDao gyousyaDao;	
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;
		
	/**
	 * 業者データを取得
	 * @param gyousyaCd
	 * @return
	 */
	public GyousyaDto gyousyaSelectById( String gyousyaCd ){
		
		//業者(表示用)をDBより取得
		return this.gyousyaDao.dispGyousyaById(gyousyaCd);
		
	}
}
