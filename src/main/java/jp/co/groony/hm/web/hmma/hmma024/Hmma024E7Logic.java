package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;

public class Hmma024E7Logic extends Hmma024Logic {
	
	/**
	 * 購入済月会費商品支払TBL DAO
	 */
	public SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;

	/**
	 * 購入済月会費商品TBL DAO
	 */
	public SalesMonthlyMembershipFeeGoodsDao salesMonthlyMemebershipFeeGoodsDao;

	/**
	 * Fetch details for SalesMonthlyMembershipFeeGoods
	 * 
	 * @return
	 */
	public SalesMonthlyMembershipFeeGoodsDto fetchSalesMonthlyMembershipDetails(final Hmma024E7Page page) {
		return salesMonthlyMemebershipFeeGoodsDao.selectSalesMonthlyMembershipFeeDetails(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.termId, page.smmfgNo);
	}

	/**
	 * 全件数取得
	 * 
	 * @return
	 */
	public int selectSalesMonthlyMembershipFeePaymentCnt(final Hmma024E7Page page) {
		return salesMonthlyMembershipFeePaymentDao.selCntBySmmfgNo(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.termId,
				page.smmfgNo);
	}

	/**
	 * Get SalesMonthlyMembershipFeePayment List
	 * 
	 * @return
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> selectSalesMonthlyMemebershipFeePayment(
			final Hmma024E7Page page) {
		return salesMonthlyMembershipFeePaymentDao.selMonthlyMembershipSalesPaymentPageBySmmfgNo(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.termId,
				page.smmfgNo, page.sortType024E7, (page.dispCntFrom - 1), (page.dispCntTo -
				page.dispCntFrom + 1));
	}
}
