/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.util.GrDate;

/**
 * 営業時間 ロジック
 */
public class Hmma09021Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/
	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * 営業時間の更新メソッド
	 *
	 * @param ページ(page)
	 * @param 曜日コード(week)
	 * @param 営業開始時間(openTime)
	 * @param 営業終了時間(closeTime)
	 * @param 営業日切替時間(switchingTime)
	 * @param 予約可能開始時間(rsPossibleSta)
	 * @param 予約可能終了時間(rsPossibleEnd)
	 * @param 稼動率(operatingRate)
	 * @param 午前午後切替時刻(amPmSwitchingTime)
	 * @param 定休日ラジオボタン(teikyuRadio)
	 * @param 定休日特定曜日第1(teikyu1)
	 * @param 定休日特定曜日第2(teikyu2)
	 * @param 定休日特定曜日第3(teikyu3)
	 * @param 定休日特定曜日第4(teikyu4)
	 * @param 定休日特定曜日第5(teikyu5)
	 */
	public int weekChangeDateTime(Hmma09021Page page, String week, Timestamp openTime, Timestamp closeTime,
			Timestamp switchingTime, Timestamp rsPossibleSta, Timestamp rsPossibleEnd, Float operatingRate,
			Timestamp amPmSwitchingTime, String teikyuRadio, boolean teikyu1, boolean teikyu2, boolean teikyu3,
			boolean teikyu4, boolean teikyu5) {

		ChangeDateTimeDto cdtDto = new ChangeDateTimeDto();

		boolean insertCDTFlag = false;
		if (page.changeDateTimeList != null) {

			for (ChangeDateTimeDto dto : page.changeDateTimeList) {
				if (dto.getCdtWeekCd().equals(week) == true) {
					cdtDto = dto;
					break;
				}
			}
		}

		// データセット
		if (page.changeDateTimeList == null || page.changeDateTimeList.size() == 0) {
			// DBにデータがない時
			insertCDTFlag = true;
			cdtDto = new ChangeDateTimeDto();
			cdtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			cdtDto.setCdtWeekCd(week);
			cdtDto.setOfficeCd(page.selectOffice);
		}
		cdtDto.setCdtStartTime(GrDate.timestampToTime(openTime));
		cdtDto.setCdtEndTime(GrDate.timestampToTime(closeTime));
		cdtDto.setAmPmSwitchingTime(GrDate.timestampToTime(amPmSwitchingTime)); // 午前午後切替時刻
		cdtDto.setCdtSwitchingTime(GrDate.timestampToTime(switchingTime));
		cdtDto.setCdtReservationPossibleStartTime(GrDate.timestampToTime(rsPossibleSta));
		cdtDto.setCdtReservationPossibleEndTime(GrDate.timestampToTime(rsPossibleEnd));
		if (operatingRate != null) {
			cdtDto.setOperatingRate(operatingRate); // 稼動率
		} else {
			cdtDto.setOperatingRate(1F); 			// 稼動率
		}

		if (Hmma090Page.TEIKYU_RADIO_NONE.equals(teikyuRadio)) {
			cdtDto.setTeikyuFlg(false);
			cdtDto.setTeikyuFirstFlg(false);
			cdtDto.setTeikyuSecondFlg(false);
			cdtDto.setTeikyuThirdFlg(false);
			cdtDto.setTeikyuFourthFlg(false);
			cdtDto.setTeikyuFifthFlg(false);
		} else if (Hmma090Page.TEIKYU_RADIO_WEEKLY.equals(teikyuRadio)) {
			cdtDto.setTeikyuFlg(true);
			cdtDto.setTeikyuFirstFlg(false);
			cdtDto.setTeikyuSecondFlg(false);
			cdtDto.setTeikyuThirdFlg(false);
			cdtDto.setTeikyuFourthFlg(false);
			cdtDto.setTeikyuFifthFlg(false);
		} else if (Hmma090Page.TEIKYU_RADIO_SPECIFICATION.equals(teikyuRadio)) {
			cdtDto.setTeikyuFlg(false);
			cdtDto.setTeikyuFirstFlg(teikyu1);
			cdtDto.setTeikyuSecondFlg(teikyu2);
			cdtDto.setTeikyuThirdFlg(teikyu3);
			cdtDto.setTeikyuFourthFlg(teikyu4);
			cdtDto.setTeikyuFifthFlg(teikyu5);
		}

		// 営業時間の空欄チェック
		int cnt = 0;
		// テーブルに更新
		if (insertCDTFlag) {
			// システム情報
			cdtDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(),
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

			try {
				// 営業時間登録
				cnt += this.changeDateTimeDao.insert(cdtDto);
			} catch (NotSingleRowUpdatedRuntimeException e) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		} else {
			// システム情報
			cdtDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			// 営業時間更新
			try {
				cnt += this.changeDateTimeDao.update(cdtDto);
			} catch (NotSingleRowUpdatedRuntimeException e) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		return cnt;
	}

	/**
	 * 休日・営業日・営業日切替時間・定休日の更新
	 *
	 * @param ページ(page)
	 */
	public boolean updateToTime(final Hmma09021Page page) {

		// エラーチェック
		int errCnt = 0;
		errCnt += this.validate(page.mondayOpen, page.mondayClose, page.mondaySwitchingTime, HmConst.WEEK_NAME_MONDAY,
				page.mondayRsPossibleSta, page.mondayRsPossibleEnd, page.mondayOperatingRate,
				page.mondayAmPmSwitchingTime, page.mondayTeikyuRadio, page.mondayTeikyu1, page.mondayTeikyu2,
				page.mondayTeikyu3, page.mondayTeikyu4, page.mondayTeikyu5, page.isCustomizeExpand());
		errCnt += this.validate(page.tuesdayOpen, page.tuesdayClose, page.tuesdaySwitchingTime, HmConst.WEEK_NAME_TUESDAY,
				page.tuesdayRsPossibleSta, page.tuesdayRsPossibleEnd, page.tuesdayOperatingRate,
				page.tuesdayAmPmSwitchingTime, page.tuesdayTeikyuRadio, page.tuesdayTeikyu1, page.tuesdayTeikyu2,
				page.tuesdayTeikyu3, page.tuesdayTeikyu4, page.tuesdayTeikyu5, page.isCustomizeExpand());
		errCnt += this.validate(page.wednesdayOpen, page.wednesdayClose, page.wednesdaySwitchingTime, HmConst.WEEK_NAME_WEDNESDAY,
				page.wednesdayRsPossibleSta, page.wednesdayRsPossibleEnd, page.wednesdayOperatingRate,
				page.wednesdayAmPmSwitchingTime, page.wednesdayTeikyuRadio, page.wednesdayTeikyu1,
				page.wednesdayTeikyu2, page.wednesdayTeikyu3, page.wednesdayTeikyu4, page.wednesdayTeikyu5, page.isCustomizeExpand());
		errCnt += this.validate(page.thursdayOpen, page.thursdayClose, page.thursdaySwitchingTime, HmConst.WEEK_NAME_THURSDAY,
				page.thursdayRsPossibleSta, page.thursdayRsPossibleEnd, page.thursdayOperatingRate,
				page.thursdayAmPmSwitchingTime, page.thursdayTeikyuRadio, page.thursdayTeikyu1, page.thursdayTeikyu2,
				page.thursdayTeikyu3, page.thursdayTeikyu4, page.thursdayTeikyu5, page.isCustomizeExpand());
		errCnt += this.validate(page.fridayOpen, page.fridayClose, page.fridaySwitchingTime, HmConst.WEEK_NAME_FRIDAY,
				page.fridayRsPossibleSta, page.fridayRsPossibleEnd, page.fridayOperatingRate,
				page.fridayAmPmSwitchingTime, page.fridayTeikyuRadio, page.fridayTeikyu1, page.fridayTeikyu2,
				page.fridayTeikyu3, page.fridayTeikyu4, page.fridayTeikyu5, page.isCustomizeExpand());
		errCnt += this.validate(page.saturdayOpen, page.saturdayClose, page.saturdaySwitchingTime, HmConst.WEEK_NAME_SATURDAY,
				page.saturdayRsPossibleSta, page.saturdayRsPossibleEnd, page.saturdayOperatingRate,
				page.saturdayAmPmSwitchingTime, page.saturdayTeikyuRadio, page.saturdayTeikyu1, page.saturdayTeikyu2,
				page.saturdayTeikyu3, page.saturdayTeikyu4, page.saturdayTeikyu5, page.isCustomizeExpand());
		errCnt += this.validate(page.sundayOpen, page.sundayClose, page.sundaySwitchingTime, HmConst.WEEK_NAME_SUNDAY,
				page.sundayRsPossibleSta, page.sundayRsPossibleEnd, page.sundayOperatingRate,
				page.sundayAmPmSwitchingTime, page.sundayTeikyuRadio, page.sundayTeikyu1, page.sundayTeikyu2,
				page.sundayTeikyu3, page.sundayTeikyu4, page.sundayTeikyu5, page.isCustomizeExpand());
		if (errCnt > 0) {
			return false;
		}

		// 画面内の各設定をそれぞれ切り離すため、prerenderでの画面の再表示を行わないようにしたため、インサート後、再度設定したときに、またインサートされてしまうための対策でリストを再取得
		page.changeDateTimeList = this.selectCdtList(page.getHansokuUserDto().getCompanyCd(), page.selectOffice);

		/*------------*/
		/* データ設定 */
		/*------------*/
		this.weekChangeDateTime(page, HmConst.WEEK_MONDAY, page.mondayOpen, page.mondayClose, page.mondaySwitchingTime,
				page.mondayRsPossibleSta, page.mondayRsPossibleEnd, page.mondayOperatingRate,
				page.mondayAmPmSwitchingTime, page.mondayTeikyuRadio, page.mondayTeikyu1, page.mondayTeikyu2,
				page.mondayTeikyu3, page.mondayTeikyu4, page.mondayTeikyu5);

		this.weekChangeDateTime(page, HmConst.WEEK_TUESDAY, page.tuesdayOpen, page.tuesdayClose,
				page.tuesdaySwitchingTime, page.tuesdayRsPossibleSta, page.tuesdayRsPossibleEnd,
				page.tuesdayOperatingRate, page.tuesdayAmPmSwitchingTime, page.tuesdayTeikyuRadio, page.tuesdayTeikyu1,
				page.tuesdayTeikyu2, page.tuesdayTeikyu3, page.tuesdayTeikyu4, page.tuesdayTeikyu5);

		this.weekChangeDateTime(page, HmConst.WEEK_WEDNESDAY, page.wednesdayOpen, page.wednesdayClose,
				page.wednesdaySwitchingTime, page.wednesdayRsPossibleSta, page.wednesdayRsPossibleEnd,
				page.wednesdayOperatingRate, page.wednesdayAmPmSwitchingTime, page.wednesdayTeikyuRadio,
				page.wednesdayTeikyu1, page.wednesdayTeikyu2, page.wednesdayTeikyu3, page.wednesdayTeikyu4,
				page.wednesdayTeikyu5);

		this.weekChangeDateTime(page, HmConst.WEEK_THURSDAY, page.thursdayOpen, page.thursdayClose,
				page.thursdaySwitchingTime, page.thursdayRsPossibleSta, page.thursdayRsPossibleEnd,
				page.thursdayOperatingRate, page.thursdayAmPmSwitchingTime, page.thursdayTeikyuRadio,
				page.thursdayTeikyu1, page.thursdayTeikyu2, page.thursdayTeikyu3, page.thursdayTeikyu4,
				page.thursdayTeikyu5);

		this.weekChangeDateTime(page, HmConst.WEEK_FRIDAY, page.fridayOpen, page.fridayClose, page.fridaySwitchingTime,
				page.fridayRsPossibleSta, page.fridayRsPossibleEnd, page.fridayOperatingRate,
				page.fridayAmPmSwitchingTime, page.fridayTeikyuRadio, page.fridayTeikyu1, page.fridayTeikyu2,
				page.fridayTeikyu3, page.fridayTeikyu4, page.fridayTeikyu5);

		this.weekChangeDateTime(page, HmConst.WEEK_SATURDAY, page.saturdayOpen, page.saturdayClose,
				page.saturdaySwitchingTime, page.saturdayRsPossibleSta, page.saturdayRsPossibleEnd,
				page.saturdayOperatingRate, page.saturdayAmPmSwitchingTime, page.saturdayTeikyuRadio,
				page.saturdayTeikyu1, page.saturdayTeikyu2, page.saturdayTeikyu3, page.saturdayTeikyu4,
				page.saturdayTeikyu5);

		this.weekChangeDateTime(page, HmConst.WEEK_SUNDAY, page.sundayOpen, page.sundayClose, page.sundaySwitchingTime,
				page.sundayRsPossibleSta, page.sundayRsPossibleEnd, page.sundayOperatingRate,
				page.sundayAmPmSwitchingTime, page.sundayTeikyuRadio, page.sundayTeikyu1, page.sundayTeikyu2,
				page.sundayTeikyu3, page.sundayTeikyu4, page.sundayTeikyu5);

		// 定休日判断
		List<ChangeDateTimeDto> list = new ArrayList<ChangeDateTimeDto>();
		list = selectCdtList(page.getHansokuUserDto().getCompanyCd(), page.selectOffice);
		for (ChangeDateTimeDto dto : list) {
			try {
				this.nextWeekDay(dto.getTeikyuFlg(), dto.getCdtWeekCd(), page.getHansokuUserDto().getCompanyCd(),
						page.getHansokuUserDto().getHaUserId(), page.selectOffice, dto.isTeikyuFirstFlg(),
						dto.isTeikyuSecondFlg(), dto.isTeikyuThirdFlg(), dto.isTeikyuFourthFlg(),
						dto.isTeikyuFifthFlg());
			} catch (Exception e) {
				continue;
			}
		}
		return true;
	}
}
