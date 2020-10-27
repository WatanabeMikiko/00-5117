/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk002;

import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 * モバイル－ポイント確認　ロジック
 * @author fukuie
 *
 */
public class Hmmk00200Logic extends HmmkLogic {
	
	public SalesDao salesDao;
	
	/**
	 * @return
	 */
	public SalesDto getPointValue(Integer companyCd,Integer kokyakuCd){
		
		return this.salesDao.selectByCoKaNo(companyCd,kokyakuCd,isDbVerUnder9());
	}
}
