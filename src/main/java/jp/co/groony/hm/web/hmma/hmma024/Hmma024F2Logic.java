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
	 * Get total count of records
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * 
	 * @return
	 */
	public int getTotalRecordsCount(Integer companyCd, Integer officeCd, String termId, Integer smmfgNo) {
		return salesMonthlyMembershipFeeGoodsHistoryDao.selCntBySmmfgNo(companyCd, officeCd, termId, smmfgNo);
	}

	/**
	 * Get all records
	 * 
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param smmfgNo
	 * 
	 * @return list of records
	 */
	public List<SalesMonthlyMembershipFeeGoodsHistoryDto> getFeeGoodsHistory(Integer companyCd, Integer officeCd,
			String termId, Integer smmfgNo, Hmma024F2Page page) {
		List<SalesMonthlyMembershipFeeGoodsHistoryDto> smmfgHistory = salesMonthlyMembershipFeeGoodsHistoryDao
				.selectBySmmfg(companyCd, officeCd, termId, smmfgNo, (page.dispCntFrom - 1),
						(page.dispCntTo - page.dispCntFrom + 1));
		return smmfgHistory;
	}
}
