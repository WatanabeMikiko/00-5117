/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約担当選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.groony.hm.dao.WorkStanbyHourDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.WorkStanbyHourDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;

/**
 * PC用会員ページ － 予約担当選択画面
 *
 * @author abe
 *
 */
public class Hmml01001Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 販促ユーザー施術目安時間調整DAO
	 */
	public transient WorkStanbyHourDao workstanbyhourdao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 選択された商品のリストを取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemList(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名（商品名を設定する）
					reservationDetailsDto.setGoodsGroupName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		return serviceItemList;
	}

	/**
	 * 選択された商品のリストを取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return List 予約詳細 Dto リスト
	 */
	public List<ReservationDetailsDto> getServiceItemList(List<RsvGoodsGroupDto> rsvCourseTicketItems, List<RsvGoodsGroupDto> rsvMMTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		List<ReservationDetailsDto> serviceItemList = new ArrayList<ReservationDetailsDto>();

		if(null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemList.add(reservationDetailsDto);
					}
				}
			}
		}

		if(null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

						// 商品グループ
						reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
						// 商品ID
						reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
						// 商品グループ名
						reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
						// 商品名
						reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

						serviceItemList.add(reservationDetailsDto);
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					ReservationDetailsDto reservationDetailsDto = new ReservationDetailsDto();

					// 商品グループ
					reservationDetailsDto.setGoodsGroup(rsvGdsGroupDto.getGoodsGroup());
					// 商品ID
					reservationDetailsDto.setGoodsId(rsvGdsDto.getGoodsId());
					// 商品グループ名
					reservationDetailsDto.setGoodsGroupName(rsvGdsGroupDto.getGoodsGroupName());
					// 商品名
					reservationDetailsDto.setGoodsName(rsvGdsDto.getGoodsName());

					serviceItemList.add(reservationDetailsDto);
				}
			}
		}

		return serviceItemList;
	}


	/**
	 * 選択されたサービスの総作業時間を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTime(List<RsvGoodsGroupDto> rsvCourseTicketItems, List<RsvGoodsGroupDto> rsvMMTicketItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		if(null != rsvCourseTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		if(null != rsvMMTicketItems) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMMTicketItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		return totalTime;
	}

	/**
	 * 選択されたサービスの総作業時間（未定含む）を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeIncludeMitei(List<RsvGoodsGroupDto> rsvMiteiItems, List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		if (rsvMiteiItems != null) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMiteiItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
						totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
						totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
						totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					}
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		return totalTime;
	}

	/**
	 * 選択されたサービスの総作業時間（コースチケット含む）を取得する。
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @param goodsGroupList コースチケットリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeIncludeCourseTickets(
			List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems,
			List<RsvGoodsGroupDto> rsvCourseTicketItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvCourseTicketItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		return totalTime;
	}

	/**
	 * Get the total working hours (including sales monthly membership fee payment) of the selected service.
	 *
	 * @param goodsGroupList 商品グループリスト
	 * @param goodsGroupList コースチケットリスト
	 * @return 総作業時間
	 */
	public Calendar getServiceTotalTimeIncludeMonthlyMembershipFeePayment(
			List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems,
			List<RsvGoodsGroupDto> rsvMonthlyMembershipFeePaymentItems) {

		Calendar totalTime = Calendar.getInstance();
		totalTime.clear();

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvMonthlyMembershipFeePaymentItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGdsDto.getWorkingHours());
					totalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					totalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					totalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
				}
			}
		}

		return totalTime;
	}
//	/**
//	 * 選択されたサービスの総料金を取得する。
//	 *
//	 * @param goodsGroupList 商品グループリスト
//	 * @return 料金合計
//	 */
//	public int getServiceTotalPrice(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
//
//		int totalValue = 0;
//		for (RsvGoodsGroupDto rsvGdsGroupDto : rsvGoodsGroupDtoItems) {
//			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
//			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
//				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
//					int value = rsvGdsDto.getGoodsPrice();
//					totalValue += value;
//				}
//			}
//		}
//		return totalValue;
//	}



	/***
	 * 販促ユーザ情報を取得する。
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return List 販促ユーザリスト
	 */
	public List<StaffRowDto> getHansokuUserDataList(Integer companyCd, Integer officeCd, List<String> goodsIdList, boolean customizeCompany, List<StaffColDto> multipleTantouItems) {

		Set<String> multipleTantouSet = new HashSet<String>();
		if(multipleTantouItems != null) {
			for(StaffColDto multipleTantou : multipleTantouItems) {
				multipleTantouSet.add(multipleTantou.getHaUserId());
			}
		}

		/*
		 * Hmml01003Logic.getHansokuUserDtoListにもほぼ同じ処理があるので修正する場合は確認してください。
		 */

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdOrderDsp(companyCd, officeCd, goodsIdList, null, null);

		// ヘルプ担当スタッフを取得する
		// 予約可能期間を取得する
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
		Date startDate = GrDate.getSysDate();
		Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);
		List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUser(
				companyCd, officeCd, goodsIdList, startDate, endDate, true);
		for (HansokuUserDto helpStaff : lstHelpStaff) {
			String userId = helpStaff.getHaUserId();

			// 重複する場合は追加しない
			if (isSameStaff(userId, hansokuUserDtoList)) continue;

//			// ヘルプ日が休日の場合は追加しない
//			List<HaUserHelpDto> lstHelpUser = this.haUserHelpDao.selectListByHelpDateTerm(
//					companyCd, officeCd, userId, startDate, endDate);
//			boolean blAllHoliday = true;
//			for(HaUserHelpDto helpDto : lstHelpUser) {
//				// 所属店舗を取得する
//				OfficeDto officeDto = officeDao.selectByUserId(companyCd, userId);
//				if(null == officeDto) break;
//
//				// 休日でない場合はループを抜ける
//				if(this.haUserHolidayLogic.isNotImpossibleReserveDate(
//						companyCd, officeDto.getOfficeCd(), userId, helpDto.getHelpDate())) {
//					blAllHoliday = false;
//					break;
//				}
//			}
//			if(blAllHoliday) continue;
			// 追加
			hansokuUserDtoList.add(helpStaff);
		}

		// 画面レイアウトにあわせ３列 複数行のデータに変換する
		List<StaffRowDto> rowItems = new ArrayList<StaffRowDto>();
		List<StaffColDto> colItems = new ArrayList<StaffColDto>();	// 必ず３列分のデータを設定する
		int colCount = 0;
		//指名無し枠数が「0」の場合は「指名なし」を表示しない。
		int notNominateCapacity = this.getScNotNominateCapacity(companyCd, officeCd);
		if (notNominateCapacity > 0) {
			// データの先頭に「指名なし」を設定する
			StaffColDto noneData = new StaffColDto();
			noneData.setCompanyCd(companyCd);
			noneData.setHaUserId(null);
			if (!customizeCompany) {
				noneData.setHaUserName(NONE_STAFF_NAME);
				noneData.setHaUserProfile("担当者の指名がない方");
			} else {
				noneData.setHaUserName(NONE_STAFF_NAME2);
				noneData.setHaUserProfile("当日選択される方");
			}
			noneData.setHaUserImage(null);
			noneData.setHaUserDataDir(null);
			noneData.setSelectFlag(multipleTantouSet.contains(null));
			colItems.add(noneData);
			colCount++;
		}
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
			// 予約対応可能人数が1以上の店員のみ設定する
			Integer reservationCapacity = hansokuUserDto.getReservationCapacity();
			if(null != reservationCapacity && 0 < reservationCapacity) {
				if(3 == colCount) {
					StaffRowDto rowData = new StaffRowDto();
					rowData.setColItems(colItems);
					rowItems.add(rowData);
					colItems = new ArrayList<StaffColDto>();
					colCount = 0;
				}
				StaffColDto colData = new StaffColDto();
				colData.setCompanyCd(hansokuUserDto.getCompanyCd());
				colData.setHaUserId(hansokuUserDto.getHaUserId());
				colData.setHaUserName(hansokuUserDto.getHaUserName());
				colData.setHaUserFurigana(hansokuUserDto.getHaUserFurigana());

				// 公開プロフィールからは改行コードを削除する
				String tempProfile = hansokuUserDto.getHaUserProfile();
				if(null != tempProfile) {
					tempProfile = tempProfile.replace("\r", "");
					tempProfile = tempProfile.replace("\n", "");
				}
				colData.setHaUserProfile(tempProfile);

				colData.setHaUserImage(hansokuUserDto.getHaUserImage());
				colData.setHaUserDataDir(hansokuUserDto.getHaUserDataDir());
				colData.setSelectFlag(multipleTantouSet.contains(hansokuUserDto.getHaUserId()));
				colItems.add(colData);
				colCount++;
			}
		}
		if(3 != colCount) {
			// 最終行が３列に満たない場合
			for( int i=0 ; i < 3 - colCount ; i++) {
				StaffColDto colData = new StaffColDto();
				colData.setCompanyCd(null);
				colData.setHaUserId(null);
				colData.setHaUserName(null);
				colData.setHaUserProfile(null);
				colData.setHaUserImage(null);
				colData.setHaUserDataDir(null);
				colData.setSelectFlag(false);
				colItems.add(colData);
			}
		}
		StaffRowDto rowData = new StaffRowDto();
		rowData.setColItems(colItems);
		rowItems.add(rowData);

		return rowItems;
	}

	/**
	 * リストの中に同じユーザIDのスタッフがいるか判断する
	 * @param haUserId 販促ユーザID
	 * @param lstHansokuUser 販促ユーザリスト
	 * @return
	 */
	private boolean isSameStaff(String haUserId, List<HansokuUserDto> lstHansokuUser) {
		if(null == haUserId || "".equals(haUserId)) return true;
		for(HansokuUserDto dtoHansokuUser : lstHansokuUser) {
			if(dtoHansokuUser.getHaUserId().equals(haUserId)) return true;
		}
		return false;
	}

	/**
	 * 施術目安時間調整合計取得
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param tantouId
	 * @param serviceItems
	 * @return
	 */
	public Integer getAdjustmentTimeTotal(Integer companyCd, String tantouId, List<ReservationDetailsDto> serviceItems) {
		Integer adjustmentTime = 0;
		Map<String, Integer> ggAdjustmentTimeMap = new HashMap<String, Integer>();
		List<WorkStanbyHourDto> wshList = this.workstanbyhourdao.selectByIdList(companyCd, tantouId);
		for (WorkStanbyHourDto wshDto: wshList) {
			ggAdjustmentTimeMap.put(wshDto.getGoodsGroup(), wshDto.getAdjustmentTime());
		}
		if (ggAdjustmentTimeMap.size() == 0) return 0;
		for (ReservationDetailsDto rdDto: serviceItems) {
			adjustmentTime += GrNumeric.n2z(ggAdjustmentTimeMap.get(rdDto.getGoodsGroup()));
		}
		return adjustmentTime;
	}
}
