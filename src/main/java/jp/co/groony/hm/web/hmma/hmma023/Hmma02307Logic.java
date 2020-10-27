/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.util.List;

/**
 * 売上高別高低比較－割引利用率平均
 *
 * @author kakuta
 *
 */
public class Hmma02307Logic extends Hmma023Logic {
	
	/**
	 * 
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02307Page page) throws Exception{
		return this.calculate(page.getHansokuUserDto().getCompanyCd(),page.analyzeSta,page.analyzeEnd,page.DISCOUNT_PAR_SALES,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
	}

	
}
