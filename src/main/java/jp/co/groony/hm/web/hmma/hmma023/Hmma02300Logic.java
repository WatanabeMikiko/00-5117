/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma023;

import java.math.BigDecimal;

import jp.co.groony.hm.HmConst;


/**
 * 売上高別高低比較メニュー
 * @author shimajiri
 *
 */
public class Hmma02300Logic extends Hmma023Logic {
	
	/**
	 * 売上高上位20％
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public Float getSalesUp(Hmma02300Page page,String[] upDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal up = this.salesRankDao.selectByDayToSales(page.getHansokuUserDto().getCompanyCd(),
				upDate, null, HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return up.floatValue();
	}
	/**
	 * 売上高下位20％
	 * @return
	 * @throws Exception
	 */
	public Float getSalesDwn(Hmma02300Page page,String[] dwnDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal dwn = this.salesRankDao.selectByDayToSales(page.getHansokuUserDto().getCompanyCd(),
				dwnDate, null, HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return dwn.floatValue();
	}
	/**
	 * 入客数上位20％
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public Float getHeadUp(Hmma02300Page page,String[] upDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal up = this.salesRankDao.selectByDayToHead(page.getHansokuUserDto().getCompanyCd(),
				upDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return up.floatValue();
	}
	/**
	 * 入客数下位20％
	 * @return
	 * @throws Exception
	 */
	public Float getHeadDwn(Hmma02300Page page,String[] dwnDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal dwn = this.salesRankDao.selectByDayToHead(page.getHansokuUserDto().getCompanyCd(),
				dwnDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return dwn.floatValue();
	}
	/**
	 * 客席回転数上位20％
	 * @param page
	 * @return
	 * @throws Exception
	 */
	public Float getHeadParSeatUp(Hmma02300Page page,String[] upDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal up = this.salesRankDao.selectByDayToHeadParSeat(page.getHansokuUserDto().getCompanyCd(),
				upDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return up.floatValue();
	}
	/**
	 * 客席回転数下位20％
	 * @return
	 * @throws Exception
	 */
	public Float getHeadParSeatDwn(Hmma02300Page page,String[] dwnDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal dwn = this.salesRankDao.selectByDayToHeadParSeat(page.getHansokuUserDto().getCompanyCd(),
				dwnDate,null,HmConst.POS_RETURNED_SAL,officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return dwn.floatValue();
	}
	/**
	 * 一人当たり単価上位20％
	 * @param page
	 * @param upDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getSalesParHeadUp(Hmma02300Page page,String[] upDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal up = this.salesRankDao.selectByDayToSalesParHead(page.getHansokuUserDto().getCompanyCd(),
				officeCd, upDate, null, HmConst.POS_RETURNED_SAL).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return up.floatValue();
	}
	/**
	 * 一人当たり単価下位20％
	 * @param page
	 * @param dwnDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getSalesParHeadDwn(Hmma02300Page page ,String[] dwnDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal dwn = this.salesRankDao.selectByDayToSalesParHead(page.getHansokuUserDto().getCompanyCd(),
				officeCd, dwnDate, null, HmConst.POS_RETURNED_SAL).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return dwn.floatValue();
	}
	/**
	 * 一人当たり注文数上位20％
	 * @param page
	 * @param upDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getAmountParHeadUp(Hmma02300Page page,String[] upDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal up = this.salesRankDao.selectByDayToAmountParHead(page.getHansokuUserDto().getCompanyCd(),
				upDate, null, HmConst.POS_RETURNED_SAL, officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return up.floatValue();
	}
	/**
	 * 一人当たり注文数下位20％
	 * @param page
	 * @param dwnDate
	 * @param limit
	 * @return
	 * @throws Exception
	 */
	public Float getAmountParHeadDwn(Hmma02300Page page,String[] dwnDate,BigDecimal limit,Integer officeCd)throws Exception{
		BigDecimal dwn = this.salesRankDao.selectByDayToAmountParHead(page.getHansokuUserDto().getCompanyCd(),
				dwnDate, null, HmConst.POS_RETURNED_SAL, officeCd).divide(limit,1,BigDecimal.ROUND_HALF_UP);
		return dwn.floatValue();
	}
//	/**
//	 * 客層別入客数上位20％
//	 * @param page
//	 * @param upDate
//	 * @param limit
//	 * @return
//	 * @throws Exception
//	 */
//	public BigDecimal getCustomerToHeadUp(Hmma02300Page page,String[] upDate,BigDecimal limit)throws Exception{
//		BigDecimal up = this.salesRankDao.selectByDayToCustomerKbm(
//				page.getHansokuUserDto().getCompanyCd(),
//				upDate,
//				HmConst.POS_RETURNED_SAL,
//				1,
//				null).divide(limit,1,BigDecimal.ROUND_HALF_UP);
//		return up;
//	}
//	/**
//	 * 客層別入客数下位20％
//	 * @param page
//	 * @param dwnDate
//	 * @param limit
//	 * @return
//	 * @throws Exception
//	 */
//	public BigDecimal getCustomerToHeadDwn(Hmma02300Page page,String[] dwnDate,BigDecimal limit)throws Exception{
//
//		BigDecimal dwn = this.salesRankDao.selectByDayToCustomerKbm(
//				page.getHansokuUserDto().getCompanyCd(),
//				dwnDate,
//				HmConst.POS_RETURNED_SAL,
//				1,
//				null).divide(limit,1,BigDecimal.ROUND_HALF_UP);
//		return dwn;
//	}
//	/**
//	 * 割引利用率上位20％
//	 * @param page
//	 * @param upDate
//	 * @param limit
//	 * @return
//	 * @throws Exception
//	 */
//	public BigDecimal getDiscountUp(Hmma02300Page page,String[] upDate,BigDecimal limit)throws Exception{
//
//		BigDecimal up = this.salesRankDao.selectDiscountPercent(
//				page.getHansokuUserDto().getCompanyCd(), null, upDate,
//				HmConst.POS_RETURNED_SAL,limit.intValue());
//		if(up == null) up =new BigDecimal(0);
//		return up;
//	}
//	/**
//	 * 割引利用率下位20％
//	 * @param page
//	 * @param dwnDate
//	 * @param limit
//	 * @return
//	 * @throws Exception
//	 */
//	public BigDecimal getDiscountDwn(Hmma02300Page page,String[] dwnDate,BigDecimal limit)throws Exception{
//
//		BigDecimal dwn = this.salesRankDao.selectDiscountPercent(
//				page.getHansokuUserDto().getCompanyCd(), null, dwnDate,
//				HmConst.POS_RETURNED_SAL,limit.intValue());
//		if(dwn == null) dwn =new BigDecimal(0);
//		return dwn;
//	}
		
}
