/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約サービス選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.util.GrCopy;
import jp.co.groony.util.GrDate;


/**
 * PC用会員ページ － OMG用 予約希望条件選択 ロジック
 *
 * @author nisiki
 *
 */
public class Hmml01006Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	/***
//	 * @return 選択中の商品IDを取得する
//	 */
//	public List<String> getSelectedGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
//		List<String> GoodsIdList = new ArrayList<String>();
//		// 選択されている商品IDを取得する
//		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
//			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
//			for(RsvGoodsDto rGdsDto : rGdsItems){
//				// 商品選択でチェック済
//				if(rGdsDto.getGoodsCheck())
//					GoodsIdList.add(rGdsDto.getGoodsId());
//			}
//		}
//		return GoodsIdList;
//	}


	/***
	 * @return 時間リスト
	 */
	public List<FormListDto> getHourFormList() {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		FormListDto dto;

		for(int i=0;i<24;i++)
		{
			String a = String.valueOf(i);
			if(a.length() == 1)
				a = "0" + a;
			dto = new FormListDto(a,a);
			list.add(dto);
		}

		return list;
	}

	/***
	 * @return 分リスト
	 */
	public List<FormListDto> getMinFormList() {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		FormListDto dto;
		for(int i=0;i<60;i=i+5)
		{
			String a = String.valueOf(i);
			if(a.length() == 1)
				a = "0" + a;
			dto = new FormListDto(a,a);
			list.add(dto);
		}
		return list;
	}


	/***
	 * @return 希望日
	 * @throws ParseException
	 */
	public Timestamp setPreferredDate(String inputString) throws ParseException {
		Timestamp retTimeStamp = new Timestamp(new SimpleDateFormat("yyyy/MM/dd HH:mm").parse(inputString).getTime());
		return retTimeStamp;
	}


	/***
	 * @return 担当者情報を取得する
	 */
	public List<HansokuUserDto> getStaffInfo(Integer companyCd, Integer officeCd, String haUserId) {

		List<HansokuUserDto> dtoList = new ArrayList<HansokuUserDto>();

		if(null == haUserId){
			HansokuUserDto dto = new HansokuUserDto();
			dto.setCompanyCd(companyCd);
			dto.setHaUserId(null);
			dto.setHaUserName(NONE_STAFF_NAME);
			dto.setHaUserProfile("担当者の指名がない方");
			dto.setHaUserImage(null);
			dto.setHaUserDataDir(null);
			dtoList.add(dto);
		}
		else{
			dtoList = this.hansokuUserDao.selectByCompanyCdOfficeCdHaUserId(companyCd, officeCd, haUserId,null, null);

			if (dtoList.isEmpty()) {
				// ヘルプ担当スタッフを取得する
				// 予約可能期間を取得する
				int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
				Date startDate = GrDate.getSysDate();
				Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);
				List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUser(
						companyCd, officeCd, null, startDate, endDate, true);
				for (HansokuUserDto dto : lstHelpStaff) {
					if (haUserId.equals(dto.getHaUserId())) {
						dtoList.add(dto);
						break;
					}
				}
			}
		}

		return dtoList;
	}

	/***
	 * @return 担当者選択リストを作成する
	 */
	public List<FormListDto> getStaffList(Integer companyCd, Integer officeCd, boolean LMAppChangeFlag) {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectAllByOfficeCdOrderDsp(companyCd, officeCd, null, null);

		// ヘルプ担当スタッフを取得する
		// 予約可能期間を取得する
		int psmAvailableReserveTerm = this.getPsmAvailableReserveTerm( companyCd, officeCd );
		Date startDate = GrDate.getSysDate();
		Date endDate = GrDate.addDate(startDate, psmAvailableReserveTerm);
		List<HansokuUserDto> lstHelpStaff = this.hansokuUserDao.selectHelpUser(
				companyCd, officeCd, null, startDate, endDate, true);
		for (HansokuUserDto helpStaff : lstHelpStaff) {

			// 予約対応可能人数が1以上の店員のみ設定する
			Integer reservationCapacity = helpStaff.getReservationCapacity();
			if(null == reservationCapacity || 0 == reservationCapacity) continue;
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

		String staffInfo;
		FormListDto fdto;

		//指名無し枠数が「0」の場合は「指名なし」を表示しない。
		int notNominateCapacity = this.getScNotNominateCapacity(companyCd, officeCd);
		if (notNominateCapacity > 0) {
			// データの先頭に「指名なし」を設定する

			staffInfo = NONE_STAFF_NAME;
			if(!LMAppChangeFlag) staffInfo += " （担当者の指名がない方）";
			fdto = new FormListDto(staffInfo, null);
			list.add(fdto);
		}

		for(HansokuUserDto hdto :hansokuUserDtoList)
		{
			staffInfo =hdto.getHaUserName();
			if(null != hdto.getHaUserProfile() && !LMAppChangeFlag){
				staffInfo += " （" + hdto.getHaUserProfile() + "）";
			}
			fdto = new FormListDto(staffInfo,hdto.getHaUserId());
			list.add(fdto);
		}
		return list;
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

	/***
	 * @return 担当者対応不可商品リストを取得する
	 */
	public List<GoodsDto> getHaNotGoodsList(Integer companyCd, String haUserId) {
		return this.haUserNotGoodsDao.selectGoodsListByHaUserId(companyCd, haUserId);
	}

	/**
	 * 商品グループリストのディープコピーを作成する
	 * @param rsvGoodsGroupDtoItems コピー元
	 * @return List 作成したコピー
	 */
	public List<RsvGoodsGroupDto> getRsvGoodsGroupDtoCopy(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
		if(null == rsvGoodsGroupDtoItems){
			return null;
		}

		List<RsvGoodsGroupDto> retGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		for(RsvGoodsGroupDto groupDto : rsvGoodsGroupDtoItems){
			RsvGoodsGroupDto tmpGroupDto = new RsvGoodsGroupDto();
			tmpGroupDto = (RsvGoodsGroupDto) GrCopy.deepCopy(groupDto);
			List<RsvGoodsDto> tmpGoodsList = new ArrayList<RsvGoodsDto>();
			for(RsvGoodsDto goodsDto : groupDto.getRsvGoodsDtoItems()){
				RsvGoodsDto tmpGoodsDto = new RsvGoodsDto();
				tmpGoodsDto =  (RsvGoodsDto) GrCopy.deepCopy(goodsDto);
				tmpGoodsList.add(tmpGoodsDto);
			}
			tmpGroupDto.setRsvGoodsDtoItems(tmpGoodsList);
			retGroupDtoItems.add(tmpGroupDto);
		}
		return retGroupDtoItems;
	}

}
