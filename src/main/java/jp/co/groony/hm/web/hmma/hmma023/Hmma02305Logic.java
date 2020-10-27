/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.util.List;




/**
 * 売上高別高低比較(一人当たり注文商品数)
 * @author shimajiri
 *
 */
public class Hmma02305Logic extends Hmma023Logic {
	
	/**
	 * 
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02305Page page) throws Exception{
		return this.calculate(page.getHansokuUserDto().getCompanyCd(),page.analyzeSta,page.analyzeEnd,page.AMOUNT_PAR_HEAD,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
	}

	
}
