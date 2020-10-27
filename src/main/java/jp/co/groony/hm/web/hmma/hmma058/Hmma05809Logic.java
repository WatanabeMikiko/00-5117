/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dto.DailyReportDto;





/**
 * 日報ガジェット ロジック
 * @author ootsubo
 *
 */
public class Hmma05809Logic extends Hmma058Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 日報TBL DAO
	 */
	public DailyReportDao dailyReportDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 上司確認がされている最新の日報情報を検索
	 */
	public DailyReportDto getLatestBossConfirmed( final Hmma05809Page page ) {
		
		DailyReportDto dailyReportDto = 
			this.dailyReportDao.selectLatestBossConfirmed(
					page.getHansokuUserDto().getCompanyCd(), 
					page.getHansokuUserDto().getHaUserId(), 
					true );
		
		return dailyReportDto;
	}
}
