/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.WorkStanbyHourDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.WorkStanbyHourDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;

/**
 * ご予約 担当者の選択 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01015Logic extends Hmmk010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 販促ユーザー施術目安時間調整DAO
	 */
	public transient WorkStanbyHourDao workstanbyhourdao;

	/**
	 * 商品明細 Dao
	 */
	public transient GoodsDetailsDao goodsDetailsDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 引数の商品リストの中で金額が「会計時に入力」の商品があればtrue
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param goodsIdList
	 * @return
	 */
	public boolean isCountPriceInputFlg(Integer companyCd, Integer officeCd, List<String> goodsIdList) {
		int cnt = goodsDetailsDao.selectCountPriceInputFlg(companyCd, officeCd, goodsIdList);
		if (cnt == 0) {
			return false;
		} else {
			return true;
		}
	}

	/***
	 * 販促ユーザ情報を取得する。
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return List 販促ユーザリスト
	 */
	public List<StaffDto> getHansokuUserDataList(Integer companyCd, Integer officeCd, List<String> goodsIdList) {

		/*
		 * Hmmk01015Logic.getHansokuUserDtoListにもほぼ同じ処理があるので修正する場合は確認してください。
		 */

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdOrderDsp(companyCd, officeCd, goodsIdList, null, null);

		List<StaffDto> colItems = new ArrayList<StaffDto>();
//		// データの先頭に「指名なし」を設定する
//		StaffDto noneData = new StaffDto();
//		noneData.setCompanyCd(companyCd);
//		noneData.setHaUserId(null);
//		noneData.setHaUserName(NONE_STAFF_NAME);
//		noneData.setHaUserProfile("担当者の指名がない方");
//		noneData.setHaUserImage(null);
//		noneData.setHaUserDataDir(null);
//		colItems.add(noneData);
		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
			// 予約対応可能人数が1以上の店員のみ設定する
			Integer reservationCapacity = hansokuUserDto.getReservationCapacity();
			if(null != reservationCapacity && 0 < reservationCapacity) {
				StaffDto colData = createStaffDto(hansokuUserDto);
				colItems.add(colData);
			}
		}

		// ヘルプ担当スタッフを取得する
		// 予約可能期間を取得する
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
		Date startDate = GrDate.getSysDate();
		Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);
		List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUser(
				companyCd, officeCd, goodsIdList, startDate, endDate, true);
		for (HansokuUserDto helpStaff : lstHelpStaff) {

			// 予約対応可能人数が1以上の店員のみ設定する
			Integer reservationCapacity = helpStaff.getReservationCapacity();
			if(null == reservationCapacity || 0 == reservationCapacity) continue;
			String userId = helpStaff.getHaUserId();

			// 重複する場合は追加しない
			if (isSameStaff(userId, colItems)) continue;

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
			StaffDto colData = createStaffDto(helpStaff);
			colItems.add(colData);
		}

		return colItems;
	}

	/**
     * リストの中に同じユーザIDのスタッフがいるか判断する
     * @param haUserId
     * @param lstCheckStaff
     * @return
     */
    private boolean isSameStaff(String haUserId, List<StaffDto> lstCheckStaff) {
    	if(null == haUserId || "".equals(haUserId)) return true;
    	for(StaffDto dtoStaff : lstCheckStaff) {
    		if(dtoStaff.getHaUserId().equals(haUserId)) return true;
    	}
    	return false;
    }

    /**
     * 販促ユーザDTOから担当者DTOを生成する
     * @param hansokuUserDto
     * @return
     */
    private StaffDto createStaffDto(HansokuUserDto hansokuUserDto) {
    	StaffDto colData = new StaffDto();
		colData.setCompanyCd(hansokuUserDto.getCompanyCd());
		colData.setHaUserId(hansokuUserDto.getHaUserId());
		colData.setHaUserName(hansokuUserDto.getHaUserName());

		// 公開プロフィールからは改行コードを削除する
		String tempProfile = hansokuUserDto.getHaUserProfile();
		if(null != tempProfile) {
			tempProfile = tempProfile.replace("\r", "");
			tempProfile = tempProfile.replace("\n", "");
		}
		colData.setHaUserProfile(tempProfile);

		colData.setHaUserImage(hansokuUserDto.getHaUserImage());
		colData.setHaUserDataDir(hansokuUserDto.getHaUserDataDir());
		return colData;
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

	/**
	 * 入力項目の確認
	 *
	 * @param page hmmk01015Pageクラス
	 * @return true:OK false:NG
	 */
	public boolean validate(Hmmk01015Page page) {

		int cnt = 0;
		// 商品選択チェック
		for (RsvGoodsGroupDto rsvGoodsGroupDto : page.rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGoodsDtoItems = rsvGoodsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGoodsDto : rsvGoodsDtoItems) {
				if (null != rsvGoodsDto.getGoodsCheck() && rsvGoodsDto.getGoodsCheck().booleanValue()) {
					cnt++;
//					break;
				}
			}
		}

		if (page.isCustomizeHotyoga()) {
			if (cnt == 0) {
				throw new SRuntimeException("Eapp4107");
			}
			if (cnt != 1) {
				throw new SRuntimeException("Eapp4108");
			}
		}

		if (cnt == 0) {
			return false;
		}

		return true;
	}
}
