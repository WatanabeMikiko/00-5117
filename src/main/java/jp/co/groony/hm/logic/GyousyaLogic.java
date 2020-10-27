/**
 * 
 */
package jp.co.groony.hm.logic;

import jp.co.groony.hm.dao.GyousyaDao;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 業者共通ロジック
 * @author matuda
 *
 */
public class GyousyaLogic{
	/**
	 * 業者テーブルDAO
	 */
	public GyousyaDao gyousyaDao;
	
	/**
	 * 名前存在チェック
	 * @return
	 */
	public boolean chkGyName(final String chkGySyaMei){
		
		//引数チェック
		if( GrStr.isBlank(chkGySyaMei)){
			throw new SRuntimeException("Eapp0003");
		}
		
		//業者名で検索
		int ret = this.gyousyaDao.chkGySyaMei(chkGySyaMei).size();
		
		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	
	
	
}
