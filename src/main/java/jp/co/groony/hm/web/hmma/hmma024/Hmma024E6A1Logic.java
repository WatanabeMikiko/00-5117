package jp.co.groony.hm.web.hmma.hmma024;

import java.util.List;

import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDetailsHistoryDao;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsHistoryDto;

public class Hmma024E6A1Logic extends Hmma024Logic {
	
	/**
	 * 購入済月会費商品詳細履歴TBL DAO
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsHistoryDao salesMonthlyMembershipFeeGoodsDetailsHistoryDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectSalesMonthlyMembershipFeeGoodssDetailsCnt(final Hmma024E6A1Page page) {
		return this.salesMonthlyMembershipFeeGoodsDetailsHistoryDao.selCntDetailsBySmmfgNo(page.getHansokuUserDto().getCompanyCd(), page.officeCd,
				page.termId, page.smmfgNo);
	}
	
	/**
	 * Get SalesMonthlyMembershipFeeGoodsDetails List
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsHistoryDto> selectSalesMonthlyMemebershipFeeGoodsDetails(final Hmma024E6A1Page page) {

		return this.salesMonthlyMembershipFeeGoodsDetailsHistoryDao.selPageBySmmfgNo(
				page.getHansokuUserDto().getCompanyCd(), 
				page.officeCd, page.termId,
				page.smmfgNo,
				page.sortType024E6A1,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
}
