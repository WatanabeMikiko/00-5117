package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDeatailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDetailsDao;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;

public class Hmma024E6Logic extends Hmma024Logic {

	/**
	 * 月会費商品詳細TBL DAO
	 */
	public MonthlyMembershipFeeGoodsDeatailsDao monthlyMembershipFeeGoodsDetailsDao;

	/**
	 * 購入済月会費商品TBL DAO
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsDao salesMonthlyMembershipFeeGoodsDetailsDao;

	/**
	 * Method to fetch data from 月会費商品詳細 TBL DTO, based on the round number passed
	 * 
	 * @param page
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> dispMonthlyMemebershipFeeGoodsDetails(
			final Hmma024E6Page page) {
		List<MonthlyMembershipFeeGoodsDetailsDto> mmfgdDtoList = new ArrayList<MonthlyMembershipFeeGoodsDetailsDto>();
		List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoList = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();

		mmfgdDtoList = this.monthlyMembershipFeeGoodsDetailsDao.selPageByGoodsId(
				page.getHansokuUserDto().getCompanyCd(), page.goodsId, page.roundNo, page.sortType024E6,
				(page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1));

		for (MonthlyMembershipFeeGoodsDetailsDto mmfgdDto : mmfgdDtoList) {
			SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();
			smmfgdDto.setCompanyCd(mmfgdDto.getCompanyCd());
			smmfgdDto.setRoundNo(mmfgdDto.getRoundNo());
			smmfgdDto.setSmmfgName(mmfgdDto.getSmmfgName());
			smmfgdDto.setAbbreviateSmmfgName(mmfgdDto.getAbbreviateSmmfgName());
			smmfgdDto.setWorkingMins(mmfgdDto.getWorkingMins());
			smmfgdDto.setSaleProceeds(mmfgdDto.getAvalablePrice());
			smmfgdDto.setMedicalIntervalDays(mmfgdDto.getMedicalIntervalDays());
			smmfgdDtoList.add(smmfgdDto);
		}

		return smmfgdDtoList;
	}

	/**
	 * Method to fetch data from 月会費商品詳細 TBL DTO, based on the round number passed
	 * 
	 * @param page
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> getMonthlyMemebershipFeeGoodsDetails(
			final Hmma024E6Page page) {
		List<MonthlyMembershipFeeGoodsDetailsDto> mmfgdDtoList = new ArrayList<MonthlyMembershipFeeGoodsDetailsDto>();
		List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoList = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();

		mmfgdDtoList = this.monthlyMembershipFeeGoodsDetailsDao
				.selPageByGoodsId(page.getHansokuUserDto().getCompanyCd(), page.goodsId, page.roundNo, null, 0, 0);

		for (MonthlyMembershipFeeGoodsDetailsDto mmfgdDto : mmfgdDtoList) {
			SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();
			smmfgdDto.setCompanyCd(mmfgdDto.getCompanyCd());
			smmfgdDto.setRoundNo(mmfgdDto.getRoundNo());
			smmfgdDto.setSmmfgName(mmfgdDto.getSmmfgName());
			smmfgdDto.setAbbreviateSmmfgName(mmfgdDto.getAbbreviateSmmfgName());
			smmfgdDto.setWorkingMins(mmfgdDto.getWorkingMins());
			smmfgdDto.setSaleProceeds(mmfgdDto.getAvalablePrice());
			smmfgdDto.setMedicalIntervalDays(mmfgdDto.getMedicalIntervalDays());
			smmfgdDtoList.add(smmfgdDto);
		}

		return smmfgdDtoList;
	}

	/**
	 * Method to fetch data from 月会費商品詳細 TBL DTO, based on the round number passed
	 *
	 * @param page
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> dispSalesMonthlyMemebershipFeeGoodsDetails(
			final Hmma024E6Page page) {
		List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoList = this.salesMonthlyMembershipFeeGoodsDetailsDao
				.getSMMFGDetails(page.getHansokuUserDto().getCompanyCd(),
						page.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd(),
						page.targetSalesMonthlyMembershipFeeGoodsDto.getTermId(),
						page.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo(), page.roundNo, page.sortType024E6,
						(page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1));

		return smmfgdDtoList;
	}

	/**
	 * Method to fetch data from 月会費商品詳細 TBL DTO, based on the round number passed
	 *
	 * @param page
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> getSalesMonthlyMemebershipFeeGoodsDetails(
			final Hmma024E6Page page) {
		List<SalesMonthlyMembershipFeeGoodsDetailsDto> smmfgdDtoList = this.salesMonthlyMembershipFeeGoodsDetailsDao
				.getSMMFGDetails(page.getHansokuUserDto().getCompanyCd(),
						page.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd(),
						page.targetSalesMonthlyMembershipFeeGoodsDto.getTermId(),
						page.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo(), page.roundNo, null, 0, 0);

		return smmfgdDtoList;
	}

	/**
	 * Fetch last row from 月会費商品詳細 TBL
	 *
	 * @param page
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsDto fetchLastRowSMMFGD(final Hmma024E6Page page) {
		SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();
		if (page.targetSalesMonthlyMembershipFeeGoodsDto != null) {
			smmfgdDto = this.salesMonthlyMembershipFeeGoodsDetailsDao.getLastRow(
					page.getHansokuUserDto().getCompanyCd(), page.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd(),
					page.targetSalesMonthlyMembershipFeeGoodsDto.getTermId(),
					page.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo());
		} else {
			MonthlyMembershipFeeGoodsDetailsDto mmfgdDto = this.monthlyMembershipFeeGoodsDetailsDao
					.selLastRowByGoodsId(page.getHansokuUserDto().getCompanyCd(), page.goodsId);
			smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();

			smmfgdDto.setCompanyCd(mmfgdDto.getCompanyCd());
			smmfgdDto.setRoundNo(mmfgdDto.getRoundNo());
			smmfgdDto.setSmmfgName(mmfgdDto.getSmmfgName());
			smmfgdDto.setAbbreviateSmmfgName(mmfgdDto.getAbbreviateSmmfgName());
			smmfgdDto.setWorkingMins(mmfgdDto.getWorkingMins());
			smmfgdDto.setSaleProceeds(mmfgdDto.getAvalablePrice());
			smmfgdDto.setMedicalIntervalDays(mmfgdDto.getMedicalIntervalDays());
		}

		return smmfgdDto;
	}
}
