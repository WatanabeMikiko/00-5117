package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDeatailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDetailsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsHistoryDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.util.GrDate;

class Hmma024F1Logic {
	/**
	 * SalesMonthlyMembershipFeeGoodsDao
	 */
	public SalesMonthlyMembershipFeeGoodsDao salesMonthlyMembershipFeeGoodsDao;

	/**
	 * KokyakuDao
	 */
	public KokyakuDao KokyakuDao;

	/**
	 * hansokuUserDao
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * MonthlyMembershipFeeGoodsDeatailsDao
	 */
	public MonthlyMembershipFeeGoodsDeatailsDao monthlyMembershipFeeGoodsDeatailsDao;

	/**
	 * officeDao
	 */
	public OfficeDao officeDao;

	/**
	 * SalesMonthlyMembershipFeeGoodsHistoryDao
	 */
	public SalesMonthlyMembershipFeeGoodsHistoryDao salesMonthlyMembershipFeeGoodsHistoryDao;

	/**
	 * MonthlyMembershipFeeGoodsDao
	 */
	public MonthlyMembershipFeeGoodsDao monthlyMembershipFeeGoodsDao;

	/**
	 * SalesMonthlyMembershipFeeGoodsDetailsDao
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsDao salesMonthlyMembershipFeeGoodsDetailsDao;

	/**
	 * GoodsDetailsDao
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * GoodsDao
	 */
	public GoodsDao goodsDao;

	/**
	 * 顧客名取得処理
	 *
	 * @return
	 */
	public List<KokyakuDto> GetAllUserNamesByCompnayCd(Integer companyCd) {
		return KokyakuDao.selectAllByCompanyCd(companyCd);

	}

	/**
	 * 顧客名取得処理
	 *
	 * @return
	 */
	public KokyakuDto getKokyaku(Integer companyCd,Integer kokyakuCode) {
		return KokyakuDao.selectById(companyCd,kokyakuCode);

	}
	/**
	 * 月会費明細の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<MonthlyMembershipFeeGoodsDetailsDto> getMonthlyTicketsDetailsDtoList(Integer companyCd, String goodsId) {

		return monthlyMembershipFeeGoodsDeatailsDao.selectByGoodsId(companyCd, goodsId);

	}
	/**
	 * office名取得処理
	 *
	 * @return
	 */
	public List<OfficeDto> GetAllOfficeNames() {
		return officeDao.readAllNames();
	}


	/**
	 * 商品名取得
	 *
	 * @return
	 */
	public List<MonthlyMembershipFeeGoodsDto> GetAllGoodsNames(Integer companyCd) {
		return monthlyMembershipFeeGoodsDao.GoodsId(companyCd);

	}

	/**
	 * 担当者を取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getTantouList(Integer companyCd) {

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByCompanyCd(companyCd, null);

		if (hansokuUserDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (HansokuUserDto huDto : hansokuUserDtoList) {
			list.add(new FormListDto(huDto.getHaUserName(), huDto.getHaUserId()));
		}

		return list;
	}

	/**
	 * 
	 * @param companyCd
	 * @param hansokuUserId
	 * @return
	 */
	public String getHansokuUserName(Integer companyCd, String hansokuUserId) {

		HansokuUserDto hansokuUserDto = this.hansokuUserDao.selectById(companyCd, hansokuUserId);
		if (hansokuUserDto != null) {
			return hansokuUserDto.getHaUserName();
		} else {
			return "";
		}
	}

	/**
	 * 商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsIdDto(Integer companyCd, String goodsId) {

		return goodsDao.selectById(companyCd, goodsId);
	}

	/**
	 * OfficeCdを入力
	 *
	 * @param page
	 * @param companyCode
	 */
		public void insertOfficeCd(Hmma024F1Page page, int companyCode) {

		OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(companyCode, page.officeCd);

		page.ofName = officeDto.getOfName();

	}
	/**
	 * 商品IDに対して商品情報取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public MonthlyMembershipFeeGoodsDto GetAllGoodsData(Integer companyCd,String goodsId) {

		return monthlyMembershipFeeGoodsDao.selectByGoodsAndMonthlyMembership(companyCd,goodsId);
	}

	/**
	 * 商品取得
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<MonthlyMembershipFeeGoodsDetailsDto> selectGoodsDetailById(Integer companyCd, String goodsId) {
		return monthlyMembershipFeeGoodsDeatailsDao.selectGoodsDetailById(companyCd, goodsId);
	}

	/**
	 * 商品取得
	 *
	 * @param page
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeGoodsDetailsDto> selectSalesGoodsDetailById(Hmma024F1Page page) {
		return salesMonthlyMembershipFeeGoodsDetailsDao.selectDetailsByIdgoods(page.getHansokuUserDto().getCompanyCd(),
				page.officeCd, page.termId, page.smmfgNo);
	}

	/**
	 * 月会費制商品管理挿入処理
	 * @param page Hmma024F1Page
	 */
	public void insertData(Hmma024F1Page page) {
		SalesMonthlyMembershipFeeGoodsDto salesMonthlyMembershipFeeGoodsDto = new SalesMonthlyMembershipFeeGoodsDto();

		salesMonthlyMembershipFeeGoodsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		salesMonthlyMembershipFeeGoodsDto.setOfficeCd(page.officeCd);
		salesMonthlyMembershipFeeGoodsDto.setTermId("0");
		salesMonthlyMembershipFeeGoodsDto.setOfName(page.ofName);
		salesMonthlyMembershipFeeGoodsDto.setGoodsGroup(goodsDao
				.selectGoodsId(page.getHansokuUserDto().getCompanyCd(), page.ticketGoodsId).getGdsGoodsGroup());
		salesMonthlyMembershipFeeGoodsDto.setGoodsId(page.ticketGoodsId);
		salesMonthlyMembershipFeeGoodsDto.setGoodsName(page.gdsGoodsName);
		salesMonthlyMembershipFeeGoodsDto.setSalesNo(0);
		salesMonthlyMembershipFeeGoodsDto.setSalesDetailsNo(0);
		if(!page.subscriptionUsageCountFlag) {
		salesMonthlyMembershipFeeGoodsDto.setUsageFrequency(0);
		}
		else {
			salesMonthlyMembershipFeeGoodsDto.setUsageFrequency(page.usageFrequency);
		}
		salesMonthlyMembershipFeeGoodsDto.setDeadline(page.deadLine);
		salesMonthlyMembershipFeeGoodsDto.setSalesPostingDay(page.salesPostingDate);
		salesMonthlyMembershipFeeGoodsDto.setContractDate(page.contractDate);
		salesMonthlyMembershipFeeGoodsDto.setContractPersonnel(page.contracterName);
		salesMonthlyMembershipFeeGoodsDto.setKokyakuCd(page.kokyakuCd);
		salesMonthlyMembershipFeeGoodsDto.setKyaName(this.getKokyaku(page.getHansokuUserDto().getCompanyCd(),page.kokyakuCd).getKyaName());
		salesMonthlyMembershipFeeGoodsDto.setSaleProceeds(page.totalAvailablePrice);
		salesMonthlyMembershipFeeGoodsDto.setPaymentMethod(page.methodOfPayment);

		salesMonthlyMembershipFeeGoodsDto.setUseStartDate(page.usageStartDate);
		salesMonthlyMembershipFeeGoodsDto.setNextSalesPostingDate(page.dateOfNextSalesRecord);
		salesMonthlyMembershipFeeGoodsDto.setExpirationDate(page.dateOfExpire);
		salesMonthlyMembershipFeeGoodsDto.setStatus(page.status);
		salesMonthlyMembershipFeeGoodsDto.setWithdrawalDate(page.dateOfResignation);

		salesMonthlyMembershipFeeGoodsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		salesMonthlyMembershipFeeGoodsDto.setRegDate(GrDate.getSysTimestamp());
		salesMonthlyMembershipFeeGoodsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		salesMonthlyMembershipFeeGoodsDto.setTimestamp(GrDate.getSysTimestamp());
		salesMonthlyMembershipFeeGoodsDto.setRecessUntilDate(page.pausePeriod);

		// 購入済月会費商品詳細データを挿入する
		salesMonthlyMembershipFeeGoodsDao.insert(salesMonthlyMembershipFeeGoodsDto);
		salesMonthlyMembershipFeeGoodsDto.setSmmfgNo(salesMonthlyMembershipFeeGoodsDao.getCurrvalSmmfgNoSeq());

		// 購入済月会費商品詳細データを挿入する
		if (page.salesMonthlyMembershipFeeGoodsDetailsDtoItems != null) {
			for (SalesMonthlyMembershipFeeGoodsDetailsDto salesDetails : page.salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
				SalesMonthlyMembershipFeeGoodsDetailsDto insertSalesDetails = new SalesMonthlyMembershipFeeGoodsDetailsDto();
				insertSalesDetails.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				insertSalesDetails.setOfficeCd(salesMonthlyMembershipFeeGoodsDto.getOfficeCd());
				insertSalesDetails.setTermId("0");
				insertSalesDetails.setSmmfgNo(salesMonthlyMembershipFeeGoodsDto.getSmmfgNo());
				insertSalesDetails.setRoundNo(salesDetails.getRoundNo());
				insertSalesDetails.setSmmfgName(salesDetails.getSmmfgName());
				insertSalesDetails.setAbbreviateSmmfgName(salesDetails.getAbbreviateSmmfgName());
				insertSalesDetails.setWorkingMins(salesDetails.getWorkingMins());
				insertSalesDetails.setSaleProceeds(salesDetails.getSaleProceeds());
				insertSalesDetails.setMedicalIntervalDays(salesDetails.getMedicalIntervalDays());

				insertSalesDetails.setRegUser(salesMonthlyMembershipFeeGoodsDto.getRegUser());
				insertSalesDetails.setRegDate(salesMonthlyMembershipFeeGoodsDto.getRegDate());
				insertSalesDetails.setUpdUser(salesMonthlyMembershipFeeGoodsDto.getUpdUser());
				salesMonthlyMembershipFeeGoodsDetailsDao.insert(insertSalesDetails);
			}
		}
	}

	/**
	 * 月会費制商品管理更新処理
	 * @param page Hmma024F1Page
	 */
	public void updateData(Hmma024F1Page page) {
		SalesMonthlyMembershipFeeGoodsDto salesMonthlyMembershipFeeGoodsDto =
				salesMonthlyMembershipFeeGoodsDao.selectMonthlyGoods(page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.termId, page.smmfgNo);
		boolean ticketsInsFlg = false;
		if (salesMonthlyMembershipFeeGoodsDto == null) {
			salesMonthlyMembershipFeeGoodsDto = new SalesMonthlyMembershipFeeGoodsDto();
			//新規登録
        	ticketsInsFlg = true;
		} else {
			//更新
        	ticketsInsFlg = false;
		}
		salesMonthlyMembershipFeeGoodsDto.setGoodsGroup(goodsDao.selectGoodsId(page.getHansokuUserDto().getCompanyCd(), page.ticketGoodsId).getGdsGoodsGroup());
		salesMonthlyMembershipFeeGoodsDto.setGoodsId(page.ticketGoodsId);							//商品ID
		salesMonthlyMembershipFeeGoodsDto.setGoodsName(page.gdsGoodsName);							//商品名

		if(!page.subscriptionUsageCountFlag) {
			salesMonthlyMembershipFeeGoodsDto.setUsageFrequency(0);
		} else {
			salesMonthlyMembershipFeeGoodsDto.setUsageFrequency(page.usageFrequency);
		}
		salesMonthlyMembershipFeeGoodsDto.setDeadline(page.deadLine);
		salesMonthlyMembershipFeeGoodsDto.setSalesPostingDay(page.salesPostingDate);
		salesMonthlyMembershipFeeGoodsDto.setContractDate(page.contractDate);
		salesMonthlyMembershipFeeGoodsDto.setContractPersonnel(page.contracterName);
		salesMonthlyMembershipFeeGoodsDto.setKokyakuCd(page.kokyakuCd);
		salesMonthlyMembershipFeeGoodsDto.setKyaName(this.getKokyaku(page.getHansokuUserDto().getCompanyCd(),page.kokyakuCd).getKyaName());
		salesMonthlyMembershipFeeGoodsDto.setSaleProceeds(page.totalAvailablePrice);
		salesMonthlyMembershipFeeGoodsDto.setPaymentMethod(page.methodOfPayment);

		salesMonthlyMembershipFeeGoodsDto.setSalesNo(0);
		salesMonthlyMembershipFeeGoodsDto.setSalesDetailsNo(0);
		salesMonthlyMembershipFeeGoodsDto.setUseStartDate(page.usageStartDate);
		salesMonthlyMembershipFeeGoodsDto.setNextSalesPostingDate(page.dateOfNextSalesRecord);
		salesMonthlyMembershipFeeGoodsDto.setExpirationDate(page.dateOfExpire);
		salesMonthlyMembershipFeeGoodsDto.setStatus(page.status);
		salesMonthlyMembershipFeeGoodsDto.setWithdrawalDate(page.dateOfResignation);
		salesMonthlyMembershipFeeGoodsDto.setRecessUntilDate(page.pausePeriod);

		if (ticketsInsFlg) {
			salesMonthlyMembershipFeeGoodsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());	//会社コード
			salesMonthlyMembershipFeeGoodsDto.setOfficeCd(page.officeCd);								//店舗コード
			salesMonthlyMembershipFeeGoodsDto.setOfName(page.ofName);									//店舗名
			salesMonthlyMembershipFeeGoodsDto.setTermId("0");											//端末ID

			salesMonthlyMembershipFeeGoodsDto.setRegUser(page.getHansokuUserDto().getHaUserId());		//登録ユーザ
			salesMonthlyMembershipFeeGoodsDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
			salesMonthlyMembershipFeeGoodsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());		//更新ユーザ
			salesMonthlyMembershipFeeGoodsDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付
			salesMonthlyMembershipFeeGoodsDao.insert(salesMonthlyMembershipFeeGoodsDto);
			salesMonthlyMembershipFeeGoodsDto.setSmmfgNo(salesMonthlyMembershipFeeGoodsDao.getCurrvalSmmfgNoSeq());
		} else {
			salesMonthlyMembershipFeeGoodsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesMonthlyMembershipFeeGoodsDao.update(salesMonthlyMembershipFeeGoodsDto);
    	}
		int roundNo = 1;
		for (SalesMonthlyMembershipFeeGoodsDetailsDto salesDetails : page.salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
			SalesMonthlyMembershipFeeGoodsDetailsDto insertSalesDetails = salesMonthlyMembershipFeeGoodsDetailsDao
					.selectDetailsByIdSingle(page.getHansokuUserDto().getCompanyCd(),
							salesMonthlyMembershipFeeGoodsDto.getOfficeCd(), page.termId, page.smmfgNo,
							salesDetails.getRoundNo());

			if(insertSalesDetails!=null) {
				insertSalesDetails.setSmmfgName(salesDetails.getSmmfgName());
				insertSalesDetails.setAbbreviateSmmfgName(salesDetails.getAbbreviateSmmfgName());
				insertSalesDetails.setWorkingMins(salesDetails.getWorkingMins());
				insertSalesDetails.setSaleProceeds(salesDetails.getSaleProceeds());
				insertSalesDetails.setMedicalIntervalDays(salesDetails.getMedicalIntervalDays());

				insertSalesDetails.setUpdUser(salesMonthlyMembershipFeeGoodsDto.getUpdUser());
		    	salesMonthlyMembershipFeeGoodsDetailsDao.update(insertSalesDetails);
			} else {
				salesDetails.setCompanyCd(page.getHansokuUserDto().getCompanyCd()); // 会社コード
				salesDetails.setOfficeCd(salesMonthlyMembershipFeeGoodsDto.getOfficeCd());
				salesDetails.setTermId(salesMonthlyMembershipFeeGoodsDto.getTermId());
				salesDetails.setSmmfgNo(salesMonthlyMembershipFeeGoodsDto.getSmmfgNo());
				salesDetails.setRegUser(page.getHansokuUserDto().getHaUserId());
				salesDetails.setRegDate(GrDate.getSysTimestamp());
				salesDetails.setUpdUser(page.getHansokuUserDto().getHaUserId());
				salesDetails.setTimestamp(GrDate.getSysTimestamp());
		    	salesMonthlyMembershipFeeGoodsDetailsDao.insert(salesDetails);
			}
			roundNo++;
		}
		//不要なレコードを削除
		salesMonthlyMembershipFeeGoodsDetailsDao.deleteByAfterRoundNo(page.getHansokuUserDto().getCompanyCd(), page.officeCd,page.termId,page.smmfgNo, roundNo);
	}
	/**
	 * 売上店舗を取得
	 * @param page
	 * @return
	 */
	public List<FormListDto> getSalesStoreList(Hmma024F1Page page) {
		List<OfficeDto> oList = this.officeDao.selectByCoCd(page.getHansokuUserDto().getCompanyCd());
		ArrayList<FormListDto> officeItems = new ArrayList<FormListDto>();
		for (OfficeDto oDto : oList) {
			officeItems.add(new FormListDto(oDto.getOfName(),String.valueOf(oDto.getOfficeCd())));
		}
		return officeItems;
	}

	/**
	 * 売上計上日を取得
	 * @param page
	 * @return 
	 */
	public  List<FormListDto> setSalesPostingDateList(Hmma024F1Page page) {

		page.salesPostingDateItems = new ArrayList<FormListDto>(31);

		for(int i = 1; i <= 31; i++) {
			page.salesPostingDateItems.add(new FormListDto(""+i, ""+i));
		}
		return page.salesPostingDateItems ;

	}
	/**
	 * 期限日を取得
	 * @param page
	 * @return 
	 */
	public  List<FormListDto> setDeadlineList(Hmma024F1Page page) {

		page.deadlineItems = new ArrayList<FormListDto>(31);

		for(int i = 1; i <= 31; i++) {
			page.deadlineItems.add(new FormListDto(""+i, ""+i));
		}
		return page.deadlineItems ;

	}

}
