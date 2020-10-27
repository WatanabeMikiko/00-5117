/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.util.List;




/**
 * 売上高別高低比較(客席回転数)
 * @author shimajiri
 *
 */
public class Hmma02303Logic extends Hmma023Logic {
	
	/**
	 * 
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02303Page page) throws Exception{

		return this.calculate(page.getHansokuUserDto().getCompanyCd(),page.analyzeSta,page.analyzeEnd,page.HEAD_PAR_SEAT,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
	}
	

	
}
