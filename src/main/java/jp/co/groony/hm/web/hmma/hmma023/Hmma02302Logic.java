/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.util.List;




/**
 * 売上高別高低比較(入客数)
 * @author shimajiri
 *
 */
public class Hmma02302Logic extends Hmma023Logic {
	
	/**
	 * 
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02302Page page) throws Exception{
		return calculate(page.getHansokuUserDto().getCompanyCd(),page.analyzeSta,page.analyzeEnd,page.HEAD_COUNT,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
	}
	

	
}
