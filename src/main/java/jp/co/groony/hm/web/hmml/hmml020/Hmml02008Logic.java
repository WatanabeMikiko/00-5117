package jp.co.groony.hm.web.hmml.hmml020;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;
import jp.co.groony.hm.web.hmml.hmml010.StaffColDto;
import jp.co.groony.util.GrDate;

/**
 * LiveMembersアプリ スタッフ一覧 ロジック
 * @author shirokawa
 */
public class Hmml02008Logic extends HmmlAppLogic {

	/**
	 * 販促ユーザー Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 *  売上DAO
	 */
	public transient SalesDao salesDao;

	/***
	 * 販促ユーザ情報を取得する。
	 * @param companyCd 会社コード
	 * @param officeCd  オフィスコード
	 * @return List 販促ユーザリスト
	 */
	public List<StaffColDto> getHansokuUserDataList(Integer companyCd, Integer officeCd) {

		List<String> dummyGoodsIdList = new ArrayList<String>();
		dummyGoodsIdList.add("");

		// 指定オフィスの販促ユーザを取得する
		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectByOfficeCdOrderDsp(companyCd, officeCd, dummyGoodsIdList, null, null);

		// ヘルプ担当スタッフを取得する
		// 予約可能期間を取得する
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
		Date startDate = GrDate.getSysDate();
		Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);
		List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUser(
				companyCd, officeCd, dummyGoodsIdList, startDate, endDate, true);
		for (HansokuUserDto helpStaff : lstHelpStaff) {
			String userId = helpStaff.getHaUserId();

			// 重複する場合は追加しない
			if (isSameStaff(userId, hansokuUserDtoList)) continue;

			hansokuUserDtoList.add(helpStaff);
		}

		List<StaffColDto> colItems = new ArrayList<StaffColDto>();

		for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
			// 予約対応可能人数が1以上の店員のみ設定する
			Integer reservationCapacity = hansokuUserDto.getReservationCapacity();
			if(null != reservationCapacity && 0 < reservationCapacity) {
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
				colItems.add(colData);
			}
		}

		return colItems;
	}

	/**
	 * 予約可能期間日数
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	private int getPsmAvailableReserveTerm( Integer companyCd, Integer officeCd ) {

		int ret = this.posSystemManageDao.selectPsmAvailableReserveTermById( companyCd, officeCd );
		if( ret > 0 ) {
			return ret;
		} else {
			return HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
		}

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
	 * 前回担当スタッフ
	 */
	public SalesDto getSelectLastStaff( Integer companyCd, Integer officeCd, String kaiinNo){
		return salesDao.selectLastStaff( companyCd,officeCd, kaiinNo,isDbVerUnder9());
	}

}
