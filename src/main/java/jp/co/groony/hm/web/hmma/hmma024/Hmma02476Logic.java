/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MedicalIntervalManageDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dto.MedicalIntervalManageDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 販売済コースチケット詳細
 * @author ikemoto
 *
 */
public class Hmma02476Logic extends Hmma024Logic {


	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * スタッフ売上 DAO
	 */
	public SalesStaffDao salesStaffDao;
	
	/**
	 * MedicalIntervalManageDto 
	 */
	public MedicalIntervalManageDto medicalManageInterval;
	
	/**
	 * MedicalIntervalManageDao TBL DAO
	 */
	public MedicalIntervalManageDao medicalIntervalManageDao;


	/**
	 * チケットIDの重複チェック（会社で一意）
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesCourseTicketsNo
	 * @param ticketsNoRemarks
	 */
	public void checkTicketId(Integer companyCd, Integer officeCd, String termId, Integer salesCourseTicketsNo, String ticketsNoRemarks) {

		if (GrStr.isBlank(ticketsNoRemarks)) {
			return;
		}

		int cnt = salesCourseTicketsDao.selectCntByNotIdTicketsNoRemarks(companyCd, officeCd, termId, salesCourseTicketsNo, ticketsNoRemarks);
		if (cnt > 0) {

   			List<Object> olist = new ArrayList<Object>();
			olist.add(ticketsNoRemarks);
			throw new SRuntimeException("Eapp1259", olist.toArray());
		}

	}

	/**
	 * 販売済コースチケットの更新
	 *
	 * @param page
	 * @throws ParseException 
	 */
	public void updateSalesCourseTickets(Hmma02476Page page) throws ParseException {

		SalesCourseTicketsDto salesCourseTicketsDto = salesCourseTicketsDao.selectTicketWithUsedCntById(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd4Param, page.termId4Param, page.salesCourseTicketsNo4Param,
				String.format("%1$04d", page.year)+String.format("%1$02d", page.month));

		//有効期限のチェック（登録日より前の日付を有効期限にした）
		if (page.limitDate != null && GrDate.rdownTimestamp(salesCourseTicketsDto.getRegDate(), "HOUR").compareTo(page.limitDate) > 0) {

   			List<Object> olist = new ArrayList<Object>();
			olist.add(GrDate.timestampToStr(salesCourseTicketsDto.getRegDate(), "yyyy/MM/dd"));
			throw new SRuntimeException("Eapp1262", olist.toArray());
		}
		//未使用に変更時、売上スタッフクリアに利用
		SalesStaffDto salesStaffDto = new SalesStaffDto();

		//有効期限
		salesCourseTicketsDto.setLimitDate(page.limitDate);
		//チケットID
		salesCourseTicketsDto.setTicketsNoRemarks(page.ticketsNoRemarks);
		//顧客
		salesCourseTicketsDto.setKaiinNo(page.kaiinNo);
		salesCourseTicketsDto.setKyaName(page.kyaName);
		//備考
		salesCourseTicketsDto.setRemarks(page.remarks);
		//更新ユーザ
		salesCourseTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

		salesCourseTicketsDao.update(salesCourseTicketsDto);

		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : page.salesCourseTicketsDetailsItems) {
			//紐付けた予約が存在しない場合、予約クリア
			if (salesCourseTicketsDetailsDto.getReservationStartTime() == null) {

				salesCourseTicketsDetailsDto.setReserveOfficeCd(null);	//予約した店舗コード
				salesCourseTicketsDetailsDto.setReserveTermId(null);	//予約した端末ID
				salesCourseTicketsDetailsDto.setReservationCd(null);	//予約コード
			}
			//未使用で会計済みの場合、予約クリア
			if (HmConst.USED_KBN_UNUSED.equals(salesCourseTicketsDetailsDto.getUsedKbn())
					&& salesCourseTicketsDetailsDto.isCompletedFlag()) {

				salesCourseTicketsDetailsDto.setReserveOfficeCd(null);	//予約した店舗コード
				salesCourseTicketsDetailsDto.setReserveTermId(null);	//予約した端末ID
				salesCourseTicketsDetailsDto.setReservationCd(null);	//予約コード
			}
			//未使用の場合、売上スタッフ削除のため設定
			if (HmConst.USED_KBN_UNUSED.equals(salesCourseTicketsDetailsDto.getUsedKbn())) {
				salesStaffDto.setOfficeCd(salesCourseTicketsDetailsDto.getUsedOfficeCd());
				salesStaffDto.setTermId(salesCourseTicketsDetailsDto.getUsedTermId());
				salesStaffDto.setSalesNo(salesCourseTicketsDetailsDto.getUsedSalesNo());
			}
			//未使用の場合、利用会計クリア
			if (HmConst.USED_KBN_UNUSED.equals(salesCourseTicketsDetailsDto.getUsedKbn())) {
				salesCourseTicketsDetailsDto.setUsedOfficeCd(null);		//使用店舗コード
				salesCourseTicketsDetailsDto.setUsedTermId(null);		//使用端末ID
				salesCourseTicketsDetailsDto.setUsedSalesNo(null);		//使用レシート番号
				salesCourseTicketsDetailsDto.setUsedKaiinNo(null);		//使用会員ID
				salesCourseTicketsDetailsDto.setUsedDate(null);			//使用日
				salesCourseTicketsDetailsDto.setActualDate(null);		//実日
			}
			//使用済で未会計の場合、予約クリア
			if (HmConst.USED_KBN_USED.equals(salesCourseTicketsDetailsDto.getUsedKbn())
					&& !salesCourseTicketsDetailsDto.isCompletedFlag()) {

				salesCourseTicketsDetailsDto.setReserveOfficeCd(null);	//予約した店舗コード
				salesCourseTicketsDetailsDto.setReserveTermId(null);	//予約した端末ID
				salesCourseTicketsDetailsDto.setReservationCd(null);	//予約コード
			}
			//使用済で利用日がない場合、利用日に本日を設定
			if (HmConst.USED_KBN_USED.equals(salesCourseTicketsDetailsDto.getUsedKbn())
					&& salesCourseTicketsDetailsDto.getUsedDate() == null) {
				Timestamp time = new Timestamp(new Date().getTime());

				salesCourseTicketsDetailsDto.setUsedDate(time);			//利用日
			}
			//使用もしくは使用日を変更した場合、実日に本日を設定
			if (!GrStr.compareString(salesCourseTicketsDetailsDto.getUsedKbn(), salesCourseTicketsDetailsDto.getUsedKbnBackup())
					|| !(GrDate.compareToTimestamp(salesCourseTicketsDetailsDto.getUsedDate(),
							salesCourseTicketsDetailsDto.getUsedDateBackup()) == 0)) {
				Timestamp time = new Timestamp(new Date().getTime());

				salesCourseTicketsDetailsDto.setActualDate(time);		//実日
			}
			//未使用に変更時、会計済みの場合にスタッフ売上のクリア
			if(salesStaffDto.getSalesNo() != null) {
				salesStaffDao.updateDeleteFlgSalesCourseTicketsNo(
						page.getHansokuUserDto().getCompanyCd(), salesStaffDto.getOfficeCd(), salesStaffDto.getTermId(), salesStaffDto.getSalesNo(), page.salesCourseTicketsNo4Param, salesCourseTicketsDetailsDto.getSalesRoundNo());
			}
			//更新ユーザ
			salesCourseTicketsDetailsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesCourseTicketsDetailsDao.update(salesCourseTicketsDetailsDto);
			
			//Logic to insert data into medicalManageInterval table
			if(HmConst.USED_KBN_USED.equals(salesCourseTicketsDetailsDto.getUsedKbn())) {
				medicalManageInterval = medicalIntervalManageDao.selectById(page.getHansokuUserDto().getCompanyCd(), salesCourseTicketsDto.getKaiinNo(), salesCourseTicketsDto.getGoodsId());
				if(medicalManageInterval == null) {
					medicalManageInterval = new MedicalIntervalManageDto();
					medicalManageInterval.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					medicalManageInterval.setGoodsId(salesCourseTicketsDto.getGoodsId());
					medicalManageInterval.setKaiinNo(salesCourseTicketsDto.getKaiinNo());
					medicalManageInterval.setImmediateMedicalDate(GrDate.timestampToDate(salesCourseTicketsDetailsDto.getUsedDate()));
					if(null != salesCourseTicketsDetailsDto.getMedicalIntervalDays()) {
						medicalManageInterval.setMedicalIntervalDays(salesCourseTicketsDetailsDto.getMedicalIntervalDays());
					}else {
						medicalManageInterval.setMedicalIntervalDays(0);
					}
					medicalManageInterval.setReservatebleDate(GrDate.addDate(medicalManageInterval.getImmediateMedicalDate(), (medicalManageInterval.getMedicalIntervalDays() + 1)));
					medicalManageInterval.setRegUser(page.getHansokuUserDto().getHaUserId());
					medicalManageInterval.setRegDate(GrDate.getSysTimestamp());
					medicalManageInterval.setUpdUser(page.getHansokuUserDto().getHaUserId());
					medicalManageInterval.setUpdDate(GrDate.getSysTimestamp());
					medicalIntervalManageDao.insert(medicalManageInterval);
				} else  {
					medicalManageInterval.setImmediateMedicalDate(GrDate.timestampToDate(salesCourseTicketsDetailsDto.getUsedDate()));
					if(null != salesCourseTicketsDetailsDto.getMedicalIntervalDays()) {
						medicalManageInterval.setMedicalIntervalDays(salesCourseTicketsDetailsDto.getMedicalIntervalDays());
					}else {
						medicalManageInterval.setMedicalIntervalDays(0);
					}
					medicalManageInterval.setReservatebleDate(GrDate.addDate(medicalManageInterval.getImmediateMedicalDate(), (medicalManageInterval.getMedicalIntervalDays() + 1)));
					medicalManageInterval.setUpdUser(page.getHansokuUserDto().getHaUserId());
					medicalManageInterval.setUpdDate(GrDate.getSysTimestamp());
					medicalIntervalManageDao.update(medicalManageInterval);
				}
			}
		}			
	}
}
