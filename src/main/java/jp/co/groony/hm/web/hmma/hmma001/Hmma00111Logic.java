/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import jp.co.groony.hm.dto.HansokuUserDto;



/**
 * パスワード期限設定
 * @author ootsubo
 *
 */
public class Hmma00111Logic extends Hmma001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * パスワード有効期限情報の更新
	 */
	public void updPassValid(final HansokuUserDto haUserDto, final String passValidPeriodKbn, final String passValidDays){
		
		this.companyDao.updatePassValid(haUserDto.getCompanyCd(), passValidPeriodKbn, passValidDays, haUserDto.getHaUserId());
	}
	
}
