/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CourseTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.MedicalIntervalManageDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MedicalIntervalManageDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;



/**
 * 販売済コースチケット登録
 * @author ikemoto
 *
 */
public class Hmma02478Logic extends Hmma024Logic {

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * コースチケットTBL DAO
	 */
	public CourseTicketsDao courseTicketsDao;

	/**
	 * コースチケット明細TBL DAO
	 */
	public CourseTicketsDetailsDao courseTicketsDetailsDao;

	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * MedicalIntervalManageDao TBL DAO
	 */
	public MedicalIntervalManageDao medicalIntervalManageDao;

	/**
	 * 店舗TBL DAO
	 */
	public transient OfficeDao officeDao;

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
	 * コースチケットの取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public CourseTicketsDto getCourseTicketsDto(Integer companyCd, String goodsId) {

		return courseTicketsDao.selectById(companyCd, goodsId);

	}

	/**
	 * コースチケット明細の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<CourseTicketsDetailsDto> getCourseTicketsDetailsDtoList(Integer companyCd, String goodsId) {

		return courseTicketsDetailsDao.selectByGoodsId(companyCd, goodsId);

	}

	/**
	 * チケットIDの重複チェック（会社で一意）
	 *
	 * @param companyCd
	 * @param ticketsNoRemarks
	 */
	public void checkTicketId(Integer companyCd, String ticketsNoRemarks) {

		if (GrStr.isBlank(ticketsNoRemarks)) {
			return;
		}

		int cnt = salesCourseTicketsDao.selectCntByTicketsNoRemarks(companyCd, ticketsNoRemarks);
		if (cnt > 0) {

   			List<Object> olist = new ArrayList<Object>();
			olist.add(ticketsNoRemarks);
			throw new SRuntimeException("Eapp1259", olist.toArray());
		}

	}

	/**
	 * 販売済コースチケットの登録
	 *
	 * @param page
	 * @throws ParseException 
	 */
	public void insertSalesCourseTickets(Hmma02478Page page) throws ParseException {


		SalesCourseTicketsDto salesCourseTicketsDto = new SalesCourseTicketsDto();

		//会社コード
		salesCourseTicketsDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//店舗コード
		if (page.officeCd != null) {
			salesCourseTicketsDto.setOfficeCd(page.officeCd);
		} else {
			salesCourseTicketsDto.setOfficeCd(0);
		}

		//端末ID
		salesCourseTicketsDto.setTermId("0");
		//チケットID
		salesCourseTicketsDto.setTicketsNoRemarks(page.ticketsNoRemarks);
		//会員番号
		salesCourseTicketsDto.setKaiinNo(page.kaiinNo);
		//商品グループ
		salesCourseTicketsDto.setGoodsGroup(page.goodsGroup);
		//商品ID
		salesCourseTicketsDto.setGoodsId(page.ticketGoodsId);
		//商品名
		salesCourseTicketsDto.setGoodsName(page.goodsName);
		//レシート番号
		salesCourseTicketsDto.setSalesNo(0);
		//売上明細NO
		salesCourseTicketsDto.setSalesDetailsNo(0);
		//販売時合計回数
		salesCourseTicketsDto.setTotalRound(page.salesCourseTicketsDetailsItems.size());
		//販売時合計施術時間
		salesCourseTicketsDto.setTotalWorkingMins(page.totalWorkingMins);
		//販売時合計利用金額
		salesCourseTicketsDto.setTotalAvailablePrice(page.totalAvailablePrice);
		//利用期限
		salesCourseTicketsDto.setLimitDate(page.limitDate);
		//売上金額
		salesCourseTicketsDto.setSaleProceeds(page.totalAvailablePrice);
		//売上金額[現金]
		salesCourseTicketsDto.setSaleProceedsCash(page.totalAvailablePrice);
		//売上金額[クレジット]
		salesCourseTicketsDto.setSaleProceedsCredit(0);
		//売上金額[金券]
		salesCourseTicketsDto.setSaleProceedsTicket(0);
		//売上金額[売掛金]
		salesCourseTicketsDto.setSaleProceedsReceivable(0);
		//登録ユーザ
		salesCourseTicketsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		if (page.regDate != null) {
			//登録日付
			salesCourseTicketsDto.setRegDate(page.regDate);
		} else {
			//登録日付
			salesCourseTicketsDto.setRegDate(GrDate.getSysTimestamp());
		}
		//更新ユーザ
		salesCourseTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		//更新日付
		salesCourseTicketsDto.setTimestamp(GrDate.getSysTimestamp());
		//顧客名
		salesCourseTicketsDto.setKyaName(page.kyaName);
		//販売した店舗コード
		salesCourseTicketsDto.setSalesOfficeCd(salesCourseTicketsDto.getOfficeCd());
		//販売した端末ID
		salesCourseTicketsDto.setSalesTermId("0");
		if (!GrStr.isBlank(page.tantouId)) {
			//担当ID(インポートのみ、通常は売上明細にある)
			salesCourseTicketsDto.setTantouId(page.tantouId);
			//担当名(インポートのみ、通常は売上明細にある)
			salesCourseTicketsDto.setTantouName(page.tantouIdLabel);
		} else {
			//担当ID(インポートのみ、通常は売上明細にある)
			salesCourseTicketsDto.setTantouId(null);
			//担当名(インポートのみ、通常は売上明細にある)
			salesCourseTicketsDto.setTantouName(null);
		}
		if (page.actualDate != null) {
			//登録日付
			salesCourseTicketsDto.setActualDate(page.actualDate);
		} else {
			//登録日付
			salesCourseTicketsDto.setActualDate(GrDate.getSysTimestamp());
		}


		salesCourseTicketsDao.insert(salesCourseTicketsDto);

		Integer salesCourseTicketsNo = salesCourseTicketsDao.getCurrvalSalesCourseTicketsNoSeq();

		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : page.salesCourseTicketsDetailsItems) {
			//会社コード
			salesCourseTicketsDetailsDto.setCompanyCd(salesCourseTicketsDto.getCompanyCd());
			//店舗コード
			salesCourseTicketsDetailsDto.setOfficeCd(salesCourseTicketsDto.getOfficeCd());
			//端末ID
			salesCourseTicketsDetailsDto.setTermId(salesCourseTicketsDto.getTermId());
			//販売チケット番号
            salesCourseTicketsDetailsDto.setSalesCourseTicketsNo(salesCourseTicketsNo);
            //売上金額
            salesCourseTicketsDetailsDto.setSaleProceeds(salesCourseTicketsDetailsDto.getAvailablePrice());
            //売上金額[現金]
            salesCourseTicketsDetailsDto.setSaleProceedsCash(salesCourseTicketsDetailsDto.getAvailablePrice());
            //売上金額[クレジット]
            salesCourseTicketsDetailsDto.setSaleProceedsCredit(0);
            //売上金額[金券]
            salesCourseTicketsDetailsDto.setSaleProceedsTicket(0);
            //売上金額[売掛金]
            salesCourseTicketsDetailsDto.setSaleProceedsReceivable(0);
            //利用した店舗コード
            salesCourseTicketsDetailsDto.setUsedOfficeCd(null);
            //利用した端末ID
            salesCourseTicketsDetailsDto.setUsedTermId(null);
            //利用したレシート番号
            salesCourseTicketsDetailsDto.setUsedSalesNo(null);
            //利用した会員ID
            salesCourseTicketsDetailsDto.setUsedKaiinNo(null);
            //登録ユーザ
            salesCourseTicketsDetailsDto.setRegUser(page.getHansokuUserDto().getHaUserId());
            //登録日付
            salesCourseTicketsDetailsDto.setRegDate(GrDate.getSysTimestamp());
            //更新ユーザ
            salesCourseTicketsDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
            //更新日付
            salesCourseTicketsDetailsDto.setTimestamp(GrDate.getSysTimestamp());
			//実日付
			if (HmConst.USED_KBN_USED.equals(salesCourseTicketsDetailsDto.getUsedKbn())) { 
				salesCourseTicketsDetailsDto.setActualDate(GrDate.getSysTimestamp());
			} else {
				salesCourseTicketsDetailsDto.setActualDate(null);
			}
			salesCourseTicketsDetailsDao.insert(salesCourseTicketsDetailsDto);
			
			//Logic to insert data into medicalManageInterval table
			if(HmConst.USED_KBN_USED.equals(salesCourseTicketsDetailsDto.getUsedKbn())) {
				// When medical interval day value is null
				if (salesCourseTicketsDetailsDto.getMedicalIntervalDays() == null) {
					salesCourseTicketsDetailsDto.setMedicalIntervalDays(-1);
				}
				MedicalIntervalManageDto medicalIntervalManageDto = medicalIntervalManageDao.selectById(page.getHansokuUserDto().getCompanyCd(), salesCourseTicketsDto.getKaiinNo(), salesCourseTicketsDto.getGoodsId());
				if(medicalIntervalManageDto == null) {
					medicalIntervalManageDto = new MedicalIntervalManageDto();
					// 会社コード
					medicalIntervalManageDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					// 商品ID
					medicalIntervalManageDto.setGoodsId(salesCourseTicketsDto.getGoodsId());
					// 会員番号
					medicalIntervalManageDto.setKaiinNo(salesCourseTicketsDto.getKaiinNo());
					// 直近の施術日付
					medicalIntervalManageDto.setImmediateMedicalDate(GrDate.timestampToDate(salesCourseTicketsDetailsDto.getUsedDate()));
					// 最低施術間隔（日数）
					medicalIntervalManageDto.setMedicalIntervalDays(salesCourseTicketsDetailsDto.getMedicalIntervalDays());
					// 予約可能日付
					medicalIntervalManageDto.setReservatebleDate(GrDate.addDate(medicalIntervalManageDto.getImmediateMedicalDate(), (medicalIntervalManageDto.getMedicalIntervalDays() + 1)));
					// 登録ユーザ
					medicalIntervalManageDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					// 登録日付
					medicalIntervalManageDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					medicalIntervalManageDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					// 更新日付
					medicalIntervalManageDto.setUpdDate(GrDate.getSysTimestamp());
					medicalIntervalManageDao.insert(medicalIntervalManageDto);
				} else  {
					// 直近の施術日付
					medicalIntervalManageDto.setImmediateMedicalDate(GrDate.timestampToDate(salesCourseTicketsDetailsDto.getUsedDate()));
					// 最低施術間隔（日数）
					medicalIntervalManageDto.setMedicalIntervalDays(salesCourseTicketsDetailsDto.getMedicalIntervalDays());
					// 予約可能日付
					medicalIntervalManageDto.setReservatebleDate(GrDate.addDate(medicalIntervalManageDto.getImmediateMedicalDate(), (medicalIntervalManageDto.getMedicalIntervalDays() + 1)));
					// 更新ユーザ
					medicalIntervalManageDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					// 更新日付
					medicalIntervalManageDto.setUpdDate(GrDate.getSysTimestamp());
					medicalIntervalManageDao.update(medicalIntervalManageDto);
				}
			}
		}
	}

	/**
	 * 会社に紐付く店舗をすべて取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getOfficeList(Integer companyCd) {

		List<OfficeDto> OfficeDtoList = officeDao.selectByCompanyCd(companyCd);

		if (OfficeDtoList == null) {
			return null;
		}
		List<FormListDto> list = new ArrayList<FormListDto>();
		for (OfficeDto officeDto : OfficeDtoList) {
			list.add(new FormListDto(officeDto.getOfNameDisp(), officeDto.getOfficeCd().toString()));
		}

		return list;
	}

	/**
	 * 会社に紐付くユーザをすべて取得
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
}