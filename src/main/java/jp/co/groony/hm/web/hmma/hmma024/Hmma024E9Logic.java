package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesDetailsTaxDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeePaymentDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dao.SalesStaffTaxDao;
import jp.co.groony.hm.dao.SalesTaxDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

public class Hmma024E9Logic extends Hmma024Logic {

	/**
	 * 購入済月会費商品支払TBL DAO
	 */
	public SalesMonthlyMembershipFeePaymentDao salesMonthlyMembershipFeePaymentDao;
	
	/**
	 * スタッフ売上 DAO
	 */
	public SalesStaffDao salesStaffDao;
	
	/**
	 * 売上スタッフ消費税TBL DAO
	 */
	public SalesStaffTaxDao salesStaffTaxDao;
	
	/**
	 * 販売済みコースチケット詳細 DAO
	 */
	public SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;
	
	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;
	
	/**
	 * 売上消費税DAO
	 */
	public SalesTaxDao salesTaxDao;
	
	/**
	 * 売上明細DAO
	 */
	public SalesDetailsDao salesDetailsDao;
	
	/**
	 * 売上明細消費税DAO
	 */
	public SalesDetailsTaxDao salesDetailsTaxDao;
	
	/**
	 * 売上グループDao
	 */
	public SalesGroupDao salesGroupDao;
	
	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;
	/**
	 * 売掛金支払履歴DAO
	 */
	public HirePurchaseDetailsDao hirePurchaseDetailsDao;
	
	/**
	 * ポイント付与DAO
	 */
	public PointAddAddDao pointAddAddDao;

	/**
	 * 売上店舗を取得
	 * 
	 * @return
	 */
	public List<FormListDto> getSalesStoresNames(final Hmma024E9Page page) {
		List<OfficeDto> office = page.officeDao.selectByCoCd(page.getHansokuUserDto().getCompanyCd());
		ArrayList<FormListDto> ofclist = new ArrayList<FormListDto>();
		for (OfficeDto ofc : office) {
			ofclist.add(new FormListDto(ofc.getOfName(), String.valueOf(ofc.getOfficeCd())));
		}
		return ofclist;
	}

	/**
	 * count by sales
	 * 
	 * @return
	 */
	public int selectSalesMonthlyMembershipFeePaymentCnt(final Hmma024E9Page page) {
		return salesMonthlyMembershipFeePaymentDao.selCntBySales(page.getHansokuUserDto().getCompanyCd(),
				page.searchKaiinNo, page.searchKyaName, page.searchPaymentMethod024E9, page.searchSalesStores024E9,
				page.searchGoodsName024E9, page.searchSalesPostingStartDate, page.searchSalesPostingEndDate);
	}

	/**
	 * Get SalesMonthlyMembershipFeePayment List
	 * 
	 * @return
	 */
	public List<SalesMonthlyMembershipFeePaymentDto> selectSalesMonthlyMemebershipFeePayment(final Hmma024E9Page page) {
		return salesMonthlyMembershipFeePaymentDao.searchSales(page.getHansokuUserDto().getCompanyCd(),
				page.sortType024E9, page.searchKaiinNo, page.searchKyaName, page.searchPaymentMethod024E9,
				page.searchSalesStores024E9, page.searchGoodsName024E9, page.searchSalesPostingStartDate,
				page.searchSalesPostingEndDate, (page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1));
	}

	/**
	 * delete_flag メソッドを更新する
	 */
	public int updateMonthlyMembership(
			final List<SalesMonthlyMembershipFeePaymentDto> salesMonthlyMembershipFeePaymentItems) {
		int delCnt = 0;

		if (salesMonthlyMembershipFeePaymentItems != null) {
			for (SalesMonthlyMembershipFeePaymentDto salesMonthlyMembershipFeePaymentDto : salesMonthlyMembershipFeePaymentItems) {
				if (true == salesMonthlyMembershipFeePaymentDto.isDeleteFlg()) {

					
					// 月額券を解約する際の販売員の集計。
					Integer sstcount = salesStaffTaxDao.countSalesStaffTaxSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
							salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					if (sstcount > 0) {
						// 月額券解約時の販売人員税の削除。
						salesStaffTaxDao.deleteSalesStaffTaxSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
								salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					}
					
					//月額券を解約した場合の販売人員税の合算。
					Integer sscount = salesStaffDao.countSalesStaffSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
							salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					if (sscount > 0) {
						salesStaffDao.deleteSalesStaffSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo(),
								salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					}

					// 月額チケットを解約した場合の販売明細の集計です。
					Integer sdcount = salesDetailsDao.countSalesDatailsSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					if (sdcount > 0) {
						// 月額券の解約時の販売明細の削除。
						salesDetailsDao.deleteSalesDatailsSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					}
					
					// 月額チケットを解約する場合の売上明細税の合計計算。
					Integer sdtcount = salesDetailsTaxDao.countSalesDatailsTaxSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					if (sdtcount > 0) {
						// 月額券の解約時の売上明細税の削除。
						salesDetailsTaxDao.deleteSalesDatailsTaxSmmfp(
								salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					}

					// 月額チケット解約時の販売商品の累計。
					Integer sgcount = salesGroupDao.countSalesGroupSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo()); 
					if (sgcount > 0) {
						// 月額チケットの解約時に販売グループを削除する。
						salesGroupDao.deleteSalesGroupSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					}

					// 月額利用券解約時のハイヤー購入の累計。
					Integer hpcount = hirePurchaseDao.countHirePurchaseSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					if (hpcount > 0) {
						// 月額利用券を解約した場合の割賦購入の削除。
						hirePurchaseDao.deleteHirePurchaseSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					}

					// 月額利用券解約時のハイヤー購入明細の集計です。
					Integer hpdcount = hirePurchaseDetailsDao.countHirePurchaseDetailsSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					if (hpdcount > 0) {
						// 月額利用券を解約する際の割賦購入明細の削除。
						hirePurchaseDetailsDao.deleteHirePurchaseDetailsSmmfp(
								salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesDetailsNo());
					}
					
					// 月額定期券を解約した場合のポイント加算の累計です。
					Integer paacount = pointAddAddDao.countPointAddAddSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					if (paacount > 0) {
						// 月額定期券を解約する場合のポイント加算の削除について
						pointAddAddDao.deletePointAddAddSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					}

					// 月額チケットを解約した場合の累計販売枚数です。
					Integer scount = salesDao.salesCountSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					if (scount > 0) {
						// 月額券を解約した場合の販売の削除。
						salesDao.deleteSalesSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					}

					// 月額利用券を解約した場合の消費税の合計金額です。
					Integer stcount = salesTaxDao.salesTaxCountSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					if (stcount > 0) {
						// 月額券の解約時の消費税の削除について。
						salesTaxDao.deleteSalesTaxSmmfp(salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpSalesNo());
					}

					// 月額チケットの解約時に販売された月会費チケットの累計。
					Integer smmftcount = salesMonthlyMembershipFeeTicketsDao.smmftCountSmmfp(
							salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
							salesMonthlyMembershipFeePaymentDto.getOfficeCd(),
							salesMonthlyMembershipFeePaymentDto.getTermId(),
							salesMonthlyMembershipFeePaymentDto.getSmmfgNo(),
							salesMonthlyMembershipFeePaymentDto.getSmmfpNo(),
							salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					if (smmftcount > 0) {
						// 月額会員の解約時に販売月額会員券を削除する。
						salesMonthlyMembershipFeeTicketsDao.deleteSmmftTicketsSmmfp(
								salesMonthlyMembershipFeePaymentDto.getCompanyCd(),
								salesMonthlyMembershipFeePaymentDto.getOfficeCd(),
								salesMonthlyMembershipFeePaymentDto.getTermId(),
								salesMonthlyMembershipFeePaymentDto.getSmmfgNo(),
								salesMonthlyMembershipFeePaymentDto.getSmmfpNo(),
								salesMonthlyMembershipFeePaymentDto.getRegistKbn());
					}

					try {
						salesMonthlyMembershipFeePaymentDto.setDeleteFlg(true);
						salesMonthlyMembershipFeePaymentDto.setCancelProcDate(GrDate.getSysDate());
						this.salesMonthlyMembershipFeePaymentDao.update(salesMonthlyMembershipFeePaymentDto);
						delCnt++;
					} catch (NotSingleRowUpdatedRuntimeException e) {
						delCnt = 0; // 初期化
						List<Object> olist = new ArrayList<Object>();
						String ticket = salesMonthlyMembershipFeePaymentDto.getGoodsName();
						if (!GrStr.isBlank(salesMonthlyMembershipFeePaymentDto.getSmmfpNo().toString())) {
							ticket += "[チケットID=" + salesMonthlyMembershipFeePaymentDto.getSmmfpNo() + "]";
						}
						olist.add(ticket);
						throw new SRuntimeException("Wapp0007", olist.toArray());
					}
				}
			}
		}
		return delCnt;
	}
}
