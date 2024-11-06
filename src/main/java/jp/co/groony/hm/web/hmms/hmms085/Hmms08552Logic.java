package jp.co.groony.hm.web.hmms.hmms085;

import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.web.hmml.hmml010.ErrorMessageDto;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01003Logic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersオリーブスパ用現在予約可能 ロジック
 * @author shirokawa
 */
public class Hmms08552Logic extends Hmms085Logic {

/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/

	/**
	 * 営業時間TBL DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * ReservationTextManagementDao
	 */
	public ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * ロジッククラス
	 */
	public transient Hmml01003Logic hmml01003Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/

	/**
	 * 現在予約可能
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean reservable(Integer companyCd, Integer officeCd, Integer kokyakuCd) {

		//ReservationTextManagement
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01003Logic.getReservationTextManagementDto(companyCd, officeCd);
		if(reservationTextManagementDto == null) {
			return false;
		}

		//会員番号
		KokyakuDto kokyakuDto = this.kokyakuDao.selectById(companyCd, kokyakuCd);
		String kyaKaiinNo = kokyakuDto.getKyaKaiinNo();
		if(GrStr.isBlank(kyaKaiinNo)) {
			return false;
		}

		//GPS予約確認用商品ID
		String gpsReservationGoodsId = reservationTextManagementDto.getGpsReservationGoodsId();
		if(GrStr.isBlank(gpsReservationGoodsId)) {
			return false;
		}

		//商品グループ単位の商品リスト
		List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems = this.hmml01003Logic.getGoodsGroupIdList(companyCd, officeCd);

		//サービス総作業時間
		Calendar serviceTotalTime = Calendar.getInstance();
		serviceTotalTime.clear();

		//GPS予約確認用商品IDの商品をチェックしたことにする
		boolean goodsCheckFlag = false;
		for(RsvGoodsGroupDto rsvGoodsGroupDto : rsvGoodsGroupDtoItems) {
			for(RsvGoodsDto rsvGoodsDto : rsvGoodsGroupDto.getRsvGoodsDtoItems()) {
				if(gpsReservationGoodsId.equals(rsvGoodsDto.getGoodsId())) {
					rsvGoodsDto.setGoodsCheck(true);
					goodsCheckFlag = true;
					Calendar calWorkingHours = GrDate.cnvTimestamp2Calendar(rsvGoodsDto.getWorkingHours());
					serviceTotalTime.add(Calendar.HOUR_OF_DAY, calWorkingHours.get(Calendar.HOUR_OF_DAY));
					serviceTotalTime.add(Calendar.MINUTE, calWorkingHours.get(Calendar.MINUTE));
					serviceTotalTime.add(Calendar.SECOND, calWorkingHours.get(Calendar.SECOND));
					break;
				}
			}
		}
		//GPS予約確認用商品IDが検出されなかった場合は予約不可とする
		if(!goodsCheckFlag) {
			return false;
		}

		// 予約日に現在日付を設定
		Timestamp reservationDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

		//一番早い営業開始時刻
		Time fastOpenTime = this.changeDateTimeDao.selFastRsvTimeByCompanyCdOfficeCd(companyCd, officeCd);
		Calendar calFastOpenTime = GrDate.cnvTimestampTime2Calendar(reservationDate, fastOpenTime);

		//一番遅い営業終了時刻
		Time lateCloseTime = this.changeDateTimeDao.selEndRsvTimeByCompanyCdOfficeCd(companyCd, officeCd);
		Calendar calLateCloseTime = GrDate.cnvTimestampTime2Calendar(reservationDate, lateCloseTime);

		//予約開始時間（30分単位で丸める。0～29分の場合翌30分、30～59分の場合翌0分。）
		Calendar cal = Calendar.getInstance();
		cal.setTime(GrDate.getSysTimestamp());
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		cal.add(Calendar.MINUTE, 1);
		if(cal.get(Calendar.MINUTE) < 30) {
			cal.set(Calendar.MINUTE, 30);
		}else {
			cal.set(Calendar.MINUTE, 0);
			cal.add(Calendar.HOUR_OF_DAY, 1);
		}
		Timestamp reservationStartTime = GrDate.calendarToTimestamp(cal);

		//予約終了時間
		Calendar calEdTime = GrDate.cnvTimestampTime2Calendar(reservationStartTime, GrDate.timestampToTime(reservationStartTime));
		if(serviceTotalTime != null) {
			calEdTime.add(Calendar.HOUR_OF_DAY, serviceTotalTime.get(Calendar.HOUR_OF_DAY));
			calEdTime.add(Calendar.MINUTE, serviceTotalTime.get(Calendar.MINUTE));
			calEdTime.add(Calendar.SECOND, serviceTotalTime.get(Calendar.SECOND));
		}
		Timestamp reservationEndTime = GrDate.calendarToTimestamp(calEdTime);

		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		List<ReservationDetailsDto> serviceItems = null;
		serviceItems = hmml01003Logic.getServiceItemListIncludeMitei(null, rsvGoodsGroupDtoItems);

		List<String> goodsIdList = new ArrayList<String>();
		if(serviceItems != null) {
			for (ReservationDetailsDto rdDto : serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}

		boolean autoStaffAssignFlg = false;//担当者自動振り分けフラグ
		if(reservationTextManagementDto != null) {
			autoStaffAssignFlg = reservationTextManagementDto.isAutoStaffAssignFlg();
		}
		// 担当者自動振分設定フラグ
		if (!HmConst.PARAM_ON
				.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING))) {
			autoStaffAssignFlg = false;
		}

		try {
			if(autoStaffAssignFlg) {
				//指名なし 担当者自動振り分けあり

				//ヘルプを含む担当者を予約優先順で取得する
				List<HansokuUserDto> tantouList = this.hmml01003Logic.getHansokuUserDtoList(companyCd, officeCd, goodsIdList);

				//予約可能な担当者
				HansokuUserDto reservationTantou = null;

				for(HansokuUserDto tantou : tantouList) {

					// 予約可能判定処理
					if(this.hmml01003Logic.isReservationCheck(companyCd, officeCd, tantou.getHaUserId(), reservationDate,
									reservationStartTime, serviceTotalTime, calFastOpenTime, calLateCloseTime, rsvGoodsGroupDtoItems,
									goodsIdList, null, null, kyaKaiinNo, null, new ErrorMessageDto())) {
						// 予約可能
						reservationTantou = tantou;
						break;
					}

				}

				//予約可能な担当者が存在しない場合エラーにする
				if(reservationTantou == null) {
					return false;
				}

			}else {
				//指名なし 担当者自動振り分けなし

				// 予約可能判定処理
				if(!this.hmml01003Logic.isReservationCheck(companyCd, officeCd, null, reservationDate,
								reservationStartTime, serviceTotalTime, calFastOpenTime, calLateCloseTime, rsvGoodsGroupDtoItems,
								goodsIdList, null, null, kyaKaiinNo, null, new ErrorMessageDto())) {
					//予約不可
					return false;
				}

				//指名無しの場合は、予約開始から作業終了までの予約を一人のスタッフが対応できるか確認
				if(!this.hmml01003Logic.isHansokuUserReservationCheck(companyCd, officeCd, reservationDate,
						reservationStartTime, serviceTotalTime, calFastOpenTime, calLateCloseTime, rsvGoodsGroupDtoItems,
						goodsIdList, null,
						null, kyaKaiinNo,
						GrDate.cnvTimestamp2Calendar(reservationStartTime), GrDate.cnvTimestamp2Calendar(reservationEndTime))) {
					//予約不可
					return false;
				}

			}
		}catch(ParseException pe) {
			return false;
		}

		return true;

	}

}
