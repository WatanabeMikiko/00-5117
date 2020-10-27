/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma051;

import java.math.BigDecimal;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.util.GrStr;






/**
 * ToDo 個人設定画面 ロジック
 * @author ootsubo
 *
 */
public class Hmma05104Logic extends Hmma051Logic {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 販促ユーザTBL DAO
	 */
	public HansokuUserDao hansokuUserDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 更新
	 */
	public void updateToDoSettings( final Hmma05104Page page ) {
		
		BigDecimal alertTime = null;
		
		if( true == GrStr.isNumeric( page.alertTime ) ) {
			alertTime = new BigDecimal( page.alertTime );
		}
		
		this.hansokuUserDao.updateTodoSettingByHaUserId(
				page.takeoverKbn, 
				alertTime, 
				page.getHansokuUserDto().getCompanyCd(), 
				page.getHansokuUserDto().getHaUserId() );
		
		// セッションで保持するログイン者情報に値を設定
		page.getHansokuUserDto().setHaTodoTakeOverKbn( page.takeoverKbn );
		page.getHansokuUserDto().setHaTodoAlertTime( alertTime );
	}
}
