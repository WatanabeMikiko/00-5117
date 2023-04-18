package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDeatailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.util.GrDate;

public class Hmma024E5Logic {

	/**
	 * SalesMonthlyMembershipFeeGoodsDao
	 */
	public SalesMonthlyMembershipFeeGoodsDao salesMonthlyDao;

	/**
	 * MonthlyMembershipFeeGoodsDao
	 */
	public MonthlyMembershipFeeGoodsDao monthlyMembershipFeeGoodsDao;

	/**
	 * MonthlyMembershipFeeGoodsDeatailsDao
	 */
	public MonthlyMembershipFeeGoodsDeatailsDao monthlyMembershipFeeGoodsDeatailsDao;

	/**
	 * KokyakuDao
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * HansokuUserDao
	 */
	public HansokuUserDao hansokuUserDao;
	/**
	 * HansokuUserDto
	 */
	public HansokuUserDto hansokuUserDto;

	/**
	 * OfficeDao
	 */
	public OfficeDao officeDao;

	/**
	 * チケット一覧取得
	 * 
	 * @param
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeGoodsDto> getMonthlyTicketsDtoList(final Hmma024E5Page page) {

		// 検索
		List<SalesMonthlyMembershipFeeGoodsDto> result = this.salesMonthlyDao.searchGoods(
				page.getHansokuUserDto().getCompanyCd(), page.searchMemberID, page.searchLastVisitDays,
				page.searchMember, page.searchPaymentMethod, page.searchContractInchrgeName, page.searchSalesStores,
				page.searchValidFromDate, page.searchValidToDate, page.searchGoodsName, page.searchUsageStartDate,
				page.searchUsageEndDate, page.searchSalesPostingDate, page.searchStatus, Integer.parseInt(page.statusCheck),
				page.searchNextSalesFromDate, page.searchNextSalesToDate, page.searchWithdrawalFromDate,
				page.searchWithdrawalToDate, page.searchContractFromDate, page.searchContractToDate,
				page.dispCntFrom - 1, page.dispCntTo - page.dispCntFrom + 1, page.searchKokyakuCd,page.sortType024E5);

		return result;
	}

	/**
	 * 全件数取得
	 * 
	 * @return
	 */
	public int getMonthlyTicketsCnt(final Hmma024E5Page page) {

		return this.salesMonthlyDao.count(page.getHansokuUserDto().getCompanyCd(), page.searchMemberID,
				page.searchMember, page.searchLastVisitDays,page.searchPaymentMethod, page.searchContractInchrgeName, page.searchSalesStores,
				page.searchValidFromDate, page.searchValidToDate, page.searchGoodsName, page.searchUsageStartDate,
				page.searchUsageEndDate, page.searchSalesPostingDate, page.searchStatus, Integer.parseInt(page.statusCheck),
				page.searchNextSalesFromDate, page.searchNextSalesToDate, page.searchWithdrawalFromDate,
				page.searchWithdrawalToDate, page.searchContractFromDate, page.searchContractToDate,
				page.searchKokyakuCd).size();

	}

	/**
	 * 商品名を取得
	 * 
	 * @return
	 */
	public List<MonthlyMembershipFeeGoodsDto> GetAllGoodsNames(Integer companyCd) {
		return monthlyMembershipFeeGoodsDao.getGoods(companyCd);

	}

	/**
	 * 売上店舗を取得
	 * 
	 * @return
	 */
	public List<FormListDto> getSalesStoresNames() {
		List<OfficeDto> office = this.officeDao.selectByCoCd(this.hansokuUserDto.getCompanyCd());
		ArrayList<FormListDto> ofclist = new ArrayList<FormListDto>();
		for (OfficeDto ofc : office) {
			ofclist.add(new FormListDto(ofc.getOfName(), String.valueOf(ofc.getOfficeCd())));
		}
		return ofclist;
	}

	/**
	 * 保存ボタン処理
	 * 
	 * @param status
	 */
	public void updateStatus(SalesMonthlyMembershipFeeGoodsDto sMMFGDto, final HansokuUserDto huDto) {

		if (HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_WITHDRAWAL == sMMFGDto.getStatus()
				&& null == sMMFGDto.getWithdrawalDate()) {
			sMMFGDto.setWithdrawalDate(GrDate.getSysDate());
			sMMFGDto.setUpdUser(huDto.getHaUserId());

			// 保存ボタン処理
			this.salesMonthlyDao.update(sMMFGDto);
		} else if (HmConst.SALES_MONTHLY_MEMBERSHIP_STATUS_WITHDRAWAL != sMMFGDto.getStatus()) {
			sMMFGDto.setWithdrawalDate(null);
			sMMFGDto.setUpdUser(huDto.getHaUserId());

			// 保存ボタン処理
			this.salesMonthlyDao.update(sMMFGDto);
		}
	}

	/**
	 * 顧客を取得
	 * 
	 * @return
	 */
	public List<FormListDto> getCustomers() {
		List<HansokuUserDto> users = this.hansokuUserDao.selectByCompanyCd(hansokuUserDto.getCompanyCd(), null);
		ArrayList<FormListDto> custmoers = new ArrayList<FormListDto>();
		for (HansokuUserDto userDto : users) {
			custmoers.add(new FormListDto(userDto.getHaUserName(), userDto.getHaUserId()));
		}
		return custmoers;

	}

}
