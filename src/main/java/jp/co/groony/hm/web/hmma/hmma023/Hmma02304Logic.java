/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.util.List;




/**
 * 売上高別高低比較(一人当たり単価)
 * @author shimajiri
 *
 */
public class Hmma02304Logic extends Hmma023Logic {
	
	/**
	 * 
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02304Page page) throws Exception{

		return this.calculate(page.getHansokuUserDto().getCompanyCd(),page.analyzeSta,page.analyzeEnd,page.SALES_PAR_HEAD,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
	}

	
}
