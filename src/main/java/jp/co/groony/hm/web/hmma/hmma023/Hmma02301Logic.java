/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.util.List;




/**
 * 売上高別高低比較(売上高)
 * @author shimajiri
 *
 */
public class Hmma02301Logic extends Hmma023Logic {
	
	/**
	 * 共通メソッド呼び出し
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public List<SalesRankDto> rankDaysList(Hmma02301Page page) throws Exception{
		return this.calculate(page.getHansokuUserDto().getCompanyCd(),page.analyzeSta,page.analyzeEnd,page.SALES,page.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(page.schTenpoGroup)));
	}

	
}
