/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.math.BigDecimal;

import jp.co.groony.hm.HmConst;


/**
 * 売上高別高低比較メニュー
 * @author fukuie
 *
 */
public class Hmma02310Logic extends Hmma023Logic {
	/**
	 * 客層別入客数上位20％
	 * @param page
	 * @param upDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getCustomerToHeadUp(Hmma02310Page page,String[] upDate,Integer officeCd,BigDecimal limit)throws Exception{
		
		BigDecimal up = this.salesRankDao.selectByDayToCustomerKbm(
				page.getHansokuUserDto().getCompanyCd(),
				upDate,
				HmConst.POS_RETURNED_SAL,
				officeCd,
				null).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return up.floatValue();
	}
	/**
	 * 客層別入客数下位20％
	 * @param page
	 * @param dwnDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getCustomerToHeadDwn(Hmma02310Page page,String[] dwnDate,Integer officeCd,BigDecimal limit)throws Exception{

		BigDecimal dwn = this.salesRankDao.selectByDayToCustomerKbm(
				page.getHansokuUserDto().getCompanyCd(),
				dwnDate,
				HmConst.POS_RETURNED_SAL,
				officeCd,
				null).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return dwn.floatValue();
	}
	/**
	 * 割引利用率上位20％
	 * @param page
	 * @param upDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getDiscountUp(Hmma02310Page page,String[] upDate,Integer officeCd,BigDecimal limit)throws Exception{

		BigDecimal up = this.salesRankDao.selectDiscountPercent(
				page.getHansokuUserDto().getCompanyCd(), upDate,null,
				HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		if(up == null) up =new BigDecimal(0);
		return up.floatValue();
	}
	/**
	 * 割引利用率下位20％
	 * @param page
	 * @param dwnDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getDiscountDwn(Hmma02310Page page,String[] dwnDate,Integer officeCd,BigDecimal limit)throws Exception{

		BigDecimal dwn = this.salesRankDao.selectDiscountPercent(
				page.getHansokuUserDto().getCompanyCd(), dwnDate,null,
				HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		if(dwn == null) dwn =new BigDecimal(0);
		return dwn.floatValue();
	}
		
}
