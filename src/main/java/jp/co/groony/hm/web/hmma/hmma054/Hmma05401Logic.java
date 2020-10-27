/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma054;

import java.util.List;

import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;






/**
 * 報告内容一覧 ロジック
 * @author ootsubo
 *
 */
public class Hmma05401Logic extends Hmma054Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 日報（日単位情報）TBL DAO
	 */
	public DailyReportDao dailyReportDao;
	
	/**
	 * 販促ユーザTBL DAO
	 */
	public HansokuUserDao hansokuUserDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 日報情報取得（個人）
	 */
	public List<DailyReportDto> getDailyReportTextOneUser( final Hmma05401Page page ) {
		
		return this.dailyReportDao.selectByDrDateTerm(
				page.getHansokuUserDto().getCompanyCd(), 
				page.targetHaUserId, 
				page.drDateStartCond, 
				page.drDateEndCond );
	}
	
	/**
	 * 日報情報取得（複数人）
	 */
	public List<DailyReportDto> getDailyReportTextManyUser( final Hmma05401Page page ) {
		
		List<DailyReportDto> drDtoList =  
			this.dailyReportDao.selectDateListByTerm(
					page.drDateStartCond,
					page.drDateEndCond );
		
		for( DailyReportDto drDto : drDtoList ) {
			
			List<DailyReportDto> list = 
				this.dailyReportDao.selectByHaUserIdDrDate(
						page.getHansokuUserDto().getCompanyCd(), 
						GrDate.strToTimestamp( drDto.getDrDateStr(), "yyyy-MM-dd" ) );
			
			drDto.setDrDtoChildItems( list );
		}
		
		return drDtoList;
	}
	
	/**
	 * 販促ユーザ情報取得
	 * @param page
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto( final Hmma05401Page page ) {
		
		return this.hansokuUserDao.selectById( page.getHansokuUserDto().getCompanyCd(), page.targetHaUserId );
	}
	
	/**
	 * 販促ユーザ情報リスト取得
	 * @param page
	 * @return
	 */
	public List<HansokuUserDto> getHansokuUserDtoList( final Hmma05401Page page ) {
		
		return this.hansokuUserDao.selectByCompanyCdNameCdSort( page.getHansokuUserDto().getCompanyCd(), null );
	}
}
