/**
 * 商品管理
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.sql.Date;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02425Page.WorkTimeDto;
import jp.co.groony.util.GrDate;

/**
 * 作業時間設定 ロジック
 * @author abe
 *
 */
public class Hmma02425Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 商品グループ Dao
	 */
	public transient GoodsGroupDao goodsGroupDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 商品グループの作業時間取得
	 * @param 会社コード
	 * @param 商品グループ
	 * @return 商品グループ Dto
	 */
	public GoodsGroupDto selectGoodsGroupWorkingHours(Integer companyCd, String goodsGroup){

		GoodsGroupDto goodsGroupDto = this.goodsGroupDao.selectById(companyCd, goodsGroup);

		//Timestamp workingTime = goodsGroupDto.getWorkingHours();

		return goodsGroupDto;
	}


	/**
	 * 自前バリデーション
	 * @return true : バリデーションエラーあり
	 */
	protected boolean myValidate(Hmma02425Page page){

		List<ChangeDateTimeDto> lstChangeDateTime = page.goodsLogic.selectChangeDateTime(page.getHansokuUserDto().getCompanyCd(), page.tenpoGroup);
		boolean retflg = false;
		
		// 作業時間チェック
		int idx = 0;
		for (WorkTimeDto wtData : page.workTimeDtoItems) {
			boolean setHh = true;
			if(null == wtData.workHh || 0 > Integer.parseInt(wtData.workHh)) {
				setHh = false;
			}
			boolean setMm = true;
			if(null == wtData.workMm || 0 > Integer.parseInt( wtData.workMm)) {
				setMm = false;
			}
			//通常技術の場合、作業時間が設定されていないとエラーにする。
			if(page.gdsTicketKbn.equals(HmConst.GDS_TICKET_KBN_NOT_TICKET) && true != setHh && true != setMm) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workHh","Wapp1252");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workMm","Wapp1252");
				retflg = true;
			}
			if(true != setHh && true == setMm) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workHh","Wapp1250");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workMm","Wapp1250");
				retflg = true;
			}
			if(true == setHh && true != setMm) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workHh","Wapp1251");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workMm","Wapp1251");
				retflg = true;
			}
			if((true == setHh && true == setMm) && (0 == Integer.parseInt(page.workTimeHh) && 0 == Integer.parseInt(page.workTimeMm))) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workHh","Wapp1252");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workMm","Wapp1252");
				retflg = true;
			}
			if((true == setHh && true == setMm) && (20 == Integer.parseInt(page.workTimeHh) && 0 != Integer.parseInt(page.workTimeMm))) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workHh","Wapp1253");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":workMm","Wapp1253");
				retflg = true;
			}

			// 予約可能時間
			boolean setResHh = true;
			if(null == wtData.lastReservationHh || 0 > Integer.parseInt(wtData.lastReservationHh)) {
				setResHh = false;
			}
			boolean setResMm = true;
			if(null == wtData.lastReservationMm || 0 > Integer.parseInt(wtData.lastReservationMm)) {
				setResMm = false;
			}
			if(true != setResHh && true == setResMm) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationHh","Wapp1311");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationMm","Wapp1311");
				retflg = true;
			}
			if(true == setResHh && true != setResMm) {
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationHh","Wapp1312");
				page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationMm","Wapp1312");
				retflg = true;
			}

			if((true == setResHh && true == setResMm)) {
				try {
					for(ChangeDateTimeDto dtoChangeDateTime : lstChangeDateTime) {
						if (wtData.officeCd.equals(dtoChangeDateTime.getOfficeCd())) {

							// 営業時間と比較
							Date dtStart = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtStartTime(), "HH:mm"), "HH:mm");
							Date dtEnd = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtEndTime(), "HH:mm"), "HH:mm");
							if(!isLastReservationRegist(dtStart, dtEnd, wtData.workHh, wtData.workMm, wtData.lastReservationHh, wtData.lastReservationMm)) {
								page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationHh","Wapp1316");
								page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationMm","Wapp1316");
								retflg = true;
							}
	
							// 予約可能時間と比較
							dtStart = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtReservationPossibleStartTime(), "HH:mm"), "HH:mm");
							dtEnd = GrDate.strToDate3(GrDate.timeToStr(dtoChangeDateTime.getCdtReservationPossibleEndTime(), "HH:mm"), "HH:mm");
							if(!isLastReservationRegist(dtStart, dtEnd, wtData.workHh, wtData.workMm, wtData.lastReservationHh, wtData.lastReservationMm)) {
								page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationHh","Wapp1317");
								page.facesMessageHelper.addWarnMessage("includeChildBody:hmma02425Form:workTimeDtoItems:" + idx + ":lastReservationMm","Wapp1317");
								retflg = true;
							}
							break;
						}
					}
				} catch(ParseException e) {}
			}
			idx++;
		}

		return retflg;
	}

	/**
	 * 最終予約可能時間が登録可能かチェックする
	 * @param dtStart 開始時刻
	 * @param dtEnd 終了時刻
	 * @param workHh 作業時間(時)
	 * @param workMm 作業時間(分)
	 * @param lastReservationTimeHh 最終予約可能時間(時)
	 * @param lastReservationTimeMm 最終予約可能時間(分)
	 * @return true:可、false:不可
	 */
	private boolean isLastReservationRegist(Date dtStart, Date dtEnd, 
			String workHh, String workMm,
			String lastReservationTimeHh, String lastReservationTimeMm) {
		Date dtCheckTime = null;
		if (null == dtStart || null == dtEnd) {
			return true;
		}

		try {
			dtCheckTime = GrDate.strToDate3(lastReservationTimeHh + ":" + lastReservationTimeMm, "HH:mm");
		} catch(ParseException e) { return true; }
		if(null == dtCheckTime ) { return true; }

		if (dtStart.compareTo(dtEnd) >= 0) {
			if (dtCheckTime.compareTo(dtStart) < 0 && dtCheckTime.compareTo(dtEnd) <= 0 ) {
				dtCheckTime = GrDate.addDate(dtCheckTime, 1);
			}
			dtEnd = GrDate.addDate(dtEnd, 1);
		}

		try {
			if(null != dtStart && dtCheckTime.compareTo(dtStart) < 0) {
				return false;
			} else if(null != dtEnd) {
				Calendar cal = Calendar.getInstance();
				Date dtCheckWorkTime = null;
				if (!workHh.equals("-1") && !workMm.equals("-1")) {
					dtCheckWorkTime = GrDate.strToDate3(workHh + ":" + workMm, "HH:mm");
				} else {
					dtCheckWorkTime = GrDate.strToDate3("00:00", "HH:mm");
				}
				cal.setTime(dtCheckWorkTime);
				Date dtAddCheckTime = GrDate.addHour(dtCheckTime, cal.get(Calendar.HOUR));
				dtAddCheckTime = GrDate.addMinute(dtAddCheckTime, cal.get(Calendar.MINUTE));
				if(dtAddCheckTime.compareTo(dtEnd) > 0) {
					return false;
				}
			}
		} catch(ParseException e) {
			if(dtCheckTime.compareTo(dtEnd) > 0) {
				return false;
			}
		}
		return true;
	}
}

