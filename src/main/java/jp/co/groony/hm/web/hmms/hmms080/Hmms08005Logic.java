/**
 * 
 */
package jp.co.groony.hm.web.hmms.hmms080;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dto.ParamMastDto;
import net.arnx.jsonic.JSON;


/**
 * android POS 同期処理（下り - param_mast取得） ロジッククラス
 * 
 * @author ootsubo
 *
 */
public class Hmms08005Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * param_mast Dao
	 */
	public ParamMastDao paramMastDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POS端末に反映する対象データのJSONデータを生成する。
	 */
	public String createJsonData( List<String> paramCdList ) throws Exception {
		
		List<ParamMastDto> retList = new ArrayList<ParamMastDto>();
		
		for( String paramCd : paramCdList ) {
			
			ParamMastDto paramMastDto = this.paramMastDao.selectById( paramCd );
			if( paramMastDto != null ) {
				retList.add( paramMastDto );
			}
		}
		
		return JSON.encode( retList );
	}
}
