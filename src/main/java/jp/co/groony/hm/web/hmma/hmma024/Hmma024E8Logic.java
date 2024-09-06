package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MedicalIntervalManageDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeTicketsDao;
import jp.co.groony.hm.dao.SalesStaffDao;
import jp.co.groony.hm.dto.MedicalIntervalManageDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.dto.SalesStaffDto;
import jp.co.groony.util.GrDate;

public class Hmma024E8Logic extends Hmma024Logic {

	public SalesMonthlyMembershipFeeTicketsDao salesMonthlyMembershipFeeTicketsDao;

	/**
	 * スタッフ売上 DAO
	 */
	public SalesStaffDao salesStaffDao;

	/**
	 * 施術間隔管理DAO
	 */
	public MedicalIntervalManageDao medicalIntervalManageDao;

	/**
	 * 全件数取得
	 * 
	 * @return
	 */
	public int selectSalesMonthlyMembershipFeeTicketsCnt(final Hmma024E8Page page) {
		return salesMonthlyMembershipFeeTicketsDao.selCntBySmmfpNo(page.getHansokuUserDto().getCompanyCd(),
				page.officeCd, page.termId, page.smmfgNo, page.smmfpNo, page.registKbn);
	}

	/**
	 * Get SalesMonthlyMembershipFeeTickets List
	 * 
	 * @return
	 */
	public List<SalesMonthlyMembershipFeeTicketsDto> selectSalesMonthlyMemebershipFeeTickets(final Hmma024E8Page page) {
		return salesMonthlyMembershipFeeTicketsDao.selMonthlyMembershipSalesTicketPageBySmmfgNo(
				page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.termId, page.smmfgNo, page.smmfpNo,
				page.sortType024E7, (page.dispCntFrom - 1), (page.dispCntTo - page.dispCntFrom + 1), page.registKbn);
	}

	/**
	 * Update SalesMonthlyMembershipFeeTickets Table
	 * 
	 * @return throws ParseException
	 */
	public void updateSalesMonthlyMembershipFeeTickets(final Hmma024E8Page page) throws ParseException {
		// TODO Auto-generated method stub

		// 未使用に変更時、売上スタッフクリアに利用
		SalesStaffDto salesStaffDto = new SalesStaffDto();

		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : page.salesMonthlyMembershipFeeTicketsItems) {

			if (salesMonthlyMembershipFeeTicketsDto.getReservationStartTime() == null) {

				salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(null); // 予約した店舗コード
				salesMonthlyMembershipFeeTicketsDto.setReserveTermId(null); // 予約した端末ID
				salesMonthlyMembershipFeeTicketsDto.setReservationCd(null); // 予約コード
			}
			// 未使用で会計済みの場合、予約クリア
			String usedKbn = Integer.toString(salesMonthlyMembershipFeeTicketsDto.getUsedKbn());
			if (HmConst.USED_KBN_UNUSED.equals(usedKbn) && salesMonthlyMembershipFeeTicketsDto.isCompletedFlag()) {

				salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(null); // 予約した店舗コード
				salesMonthlyMembershipFeeTicketsDto.setReserveTermId(null); // 予約した端末ID
				salesMonthlyMembershipFeeTicketsDto.setReservationCd(null); // 予約コード
			}
			// 未使用の場合、売上スタッフ削除のため設定
			if (HmConst.USED_KBN_UNUSED.equals(usedKbn)) {
				salesStaffDto.setOfficeCd(salesMonthlyMembershipFeeTicketsDto.getUsedOfficeCd());
				salesStaffDto.setTermId(salesMonthlyMembershipFeeTicketsDto.getUsedTermId());
				salesStaffDto.setSalesNo(salesMonthlyMembershipFeeTicketsDto.getUsedSalesNo());
			}
			// 未使用の場合、利用会計クリア
			if (HmConst.USED_KBN_UNUSED.equals(usedKbn)) {
				salesMonthlyMembershipFeeTicketsDto.setUsedOfficeCd(null); // 使用店舗コード
				salesMonthlyMembershipFeeTicketsDto.setUsedTermId(null); // 使用端末ID
				salesMonthlyMembershipFeeTicketsDto.setUsedSalesNo(null); // 使用レシート番号
				salesMonthlyMembershipFeeTicketsDto.setUsedDate(null); // 使用日
			}
			// 使用済で未会計の場合、予約クリア
			if (HmConst.USED_KBN_USED.equals(usedKbn) && !salesMonthlyMembershipFeeTicketsDto.isCompletedFlag()) {

				salesMonthlyMembershipFeeTicketsDto.setReserveOfficeCd(null); // 予約した店舗コード
				salesMonthlyMembershipFeeTicketsDto.setReserveTermId(null); // 予約した端末ID
				salesMonthlyMembershipFeeTicketsDto.setReservationCd(null); // 予約コード
			}
			// 使用済で利用日がない場合、利用日に本日を設定
			if (HmConst.USED_KBN_USED.equals(usedKbn) && salesMonthlyMembershipFeeTicketsDto.getUsedDate() == null) {
				Timestamp time = new Timestamp(new Date().getTime());

				salesMonthlyMembershipFeeTicketsDto.setUsedDate(time); // 利用日
			}
			// 未使用に変更時、会計済みの場合にスタッフ売上のクリア
			if (salesStaffDto.getSalesNo() != null) {
				salesStaffDao.updateDeleteFlgSmmfgNo(page.getHansokuUserDto().getCompanyCd(),
						salesMonthlyMembershipFeeTicketsDto.getOfficeCd(), salesStaffDto.getTermId(),
						salesStaffDto.getSalesNo(), salesMonthlyMembershipFeeTicketsDto.getSmmfgNo(),
						salesMonthlyMembershipFeeTicketsDto.getSmmfpNo(),
						salesMonthlyMembershipFeeTicketsDto.getSmmftNo(),
						salesMonthlyMembershipFeeTicketsDto.getRegistKbn());
			}
			// 更新ユーザ
			salesMonthlyMembershipFeeTicketsDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			salesMonthlyMembershipFeeTicketsDao.update(salesMonthlyMembershipFeeTicketsDto);

			// Logic to insert data into medicalManageInterval table
			if (HmConst.USED_KBN_USED.equals(salesMonthlyMembershipFeeTicketsDto.getUsedKbn().toString())) {
				// when medical interval day value is null
				if (salesMonthlyMembershipFeeTicketsDto.getMedicalIntervalDays() == null) {
					salesMonthlyMembershipFeeTicketsDto.setMedicalIntervalDays(-1);
				}
				MedicalIntervalManageDto medicalIntervalManageDto = medicalIntervalManageDao
						.selectById(page.getHansokuUserDto().getCompanyCd(), page.kyaKaiinNo, page.goodsId);
				if (medicalIntervalManageDto == null) {
					medicalIntervalManageDto = new MedicalIntervalManageDto();
					// 会社コード
					medicalIntervalManageDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					// 商品ID
					medicalIntervalManageDto.setGoodsId(page.goodsId);
					// 会員番号
					medicalIntervalManageDto.setKaiinNo(page.kyaKaiinNo);
					// 直近の施術日付
					medicalIntervalManageDto.setImmediateMedicalDate(
							GrDate.timestampToDate(salesMonthlyMembershipFeeTicketsDto.getUsedDate()));
					// 最低施術間隔（日数）
					medicalIntervalManageDto
							.setMedicalIntervalDays(salesMonthlyMembershipFeeTicketsDto.getMedicalIntervalDays());
					// 予約可能日付
					medicalIntervalManageDto
							.setReservatebleDate(GrDate.addDate(medicalIntervalManageDto.getImmediateMedicalDate(),
									(medicalIntervalManageDto.getMedicalIntervalDays() + 1)));
					// 登録ユーザ
					medicalIntervalManageDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					// 登録日付
					medicalIntervalManageDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					medicalIntervalManageDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					// 更新日付
					medicalIntervalManageDto.setUpdDate(GrDate.getSysTimestamp());
					medicalIntervalManageDao.insert(medicalIntervalManageDto);
				} else {
					// 直近の施術日付
					medicalIntervalManageDto.setImmediateMedicalDate(
							GrDate.timestampToDate(salesMonthlyMembershipFeeTicketsDto.getUsedDate()));
					// 最低施術間隔（日数）
					medicalIntervalManageDto
							.setMedicalIntervalDays(salesMonthlyMembershipFeeTicketsDto.getMedicalIntervalDays());
					// 予約可能日付
					medicalIntervalManageDto
							.setReservatebleDate(GrDate.addDate(medicalIntervalManageDto.getImmediateMedicalDate(),
									(medicalIntervalManageDto.getMedicalIntervalDays() + 1)));
					// 更新ユーザ
					medicalIntervalManageDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					// 更新日付
					medicalIntervalManageDto.setUpdDate(GrDate.getSysTimestamp());
					medicalIntervalManageDao.update(medicalIntervalManageDto);
				}
			}
		}
	}
}