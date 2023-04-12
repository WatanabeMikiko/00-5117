package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsHistoryDao;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsHistoryDto;

class Hmma024F2Logic {

	/**
	 * SalesMonthlyMembershipFeeGoodsHistoryDao
	 */
	public SalesMonthlyMembershipFeeGoodsHistoryDao salesMonthlyMembershipFeeGoodsHistoryDao;

	/**
	 * 表示数に対して購入情報取得
	 * @param page
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeGoodsHistoryDto> getFeeGoodsHistory(Hmma024F2Page page) {
		List<SalesMonthlyMembershipFeeGoodsHistoryDto> smmfgCountDetails = salesMonthlyMembershipFeeGoodsHistoryDao
				.selectBySmmfgCount(page.getHansokuUserDto().getCompanyCd(),page.officeCd,page.termId,page.smmfgNo,
						page.dispCntFrom - 1, page.dispCntTo - page.dispCntFrom + 1);
		return smmfgCountDetails;
	}

	/**
	 * 購入IDに対して情報取得
	 * 
	 * @param page
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeGoodsHistoryDto> getTotalRecordsCount(Hmma024F2Page page) {
		List<SalesMonthlyMembershipFeeGoodsHistoryDto> smmfgInfo = salesMonthlyMembershipFeeGoodsHistoryDao
				.selectBySmmfg(page.getHansokuUserDto().getCompanyCd(),page.officeCd,page.termId,page.smmfgNo);
		return smmfgInfo;
	}

}
