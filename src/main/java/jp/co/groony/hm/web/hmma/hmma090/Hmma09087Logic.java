/**
 * マスタメンテ
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.PageSize;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.ShiftPatternDto;
import jp.co.groony.hm.logic.ShiftPatternLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * マスタメンテ - スタッフ休日設定画面 ロジック
 * @author a.satou
 *
 */
public class Hmma09087Logic extends Hmma090Logic {

	private static final float DOC_A4_WIDTH 		= 842f;		// A4用紙 幅
	private static final float DOC_A4_HEIGHT 		= 595f;		// A4用紙 高さ
	private static final float DOC_MARGIN_LEFT		= 50f;		// Document Margin Left
	private static final float DOC_MARGIN_RIGHT		= 50f;		// Document Margin Right
	private static final float DOC_MARGIN_TOP		= 50f;		// Document Margin Top
	private static final float DOC_MARGIN_BOTTOM	= 50f;		// Document Margin Bottom
	private static final float SHIFT_TABLE_WIDTH 	= 742f;		// Table幅
	private static final float PATTERN_TABLE_WIDTH 	= 280f;		// Table幅

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * ゴシック12pt(太字)
	 */
	private Font font_header;
	/**
	 * ゴシック8pt
	 */
	private Font font_gm;

	/**
	 * 販促ユーザ Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	/**
	 * シフトパターンDAO
	 */
	public ShiftPatternDao shiftPatternDao;
//
//	/**
//	 * 定員休日時間dao
//	 */
//	public HaUserHolidayTimeDao holidayTimeDao;
//
//	/**
//	 * 日付フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード、店舗グループNoによる販促ユーザ取得
* 	 * @param companyCd 店舗グループNo
	 * @param officeCd 店舗グループNo
	 * @return 販促ユーザ
	 */
	public List<HansokuUserDto> selectStaffNames(Integer companyCd, Integer officeCd) {

		return this.hansokuUserDao.selectPosTermTantouOrderDsp(companyCd, officeCd, null);
	}

	/**
	 * 店舗の有効定休日を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<HolidayDto> selectHolidayList(Integer companyCd, Integer officeCd) {
		return this.holidayDao.selectAllNotCancelHolidayList(companyCd, officeCd);
	}

	/**
	 * 対象スタッフ、対象日付の日付指定レコードを削除
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param targetday
	 * @return
	 */
	public int deleteAssignDateByHuhUserIdHuhDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp targetday) {
		return this.holidayTimeDao.deleteAssignDateByHuhUserIdHuhDay(companyCd, huhOfficeCcd, huhUserId, GrDate.timestampToStr(targetday, "yyyyMMdd"));
	}

	/**
	 * 対象スタッフ、対象日付の日付指定レコードを削除
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param targetday
	 * @return
	 */
	public int deleteAssignDateByHuhUserIdWeekDay(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp targetday) {
		return this.holidayTimeDao.deleteAssignDateByHuhUserIdWeekDay(companyCd, huhOfficeCcd, huhUserId, GrDate.timestampToStr(targetday, "yyyyMMdd"));
	}

	/**
	 * 店員休日時間の登録
	 *
	 * @param haUserHolidayTimeDto
	 * @return
	 */
	public int insertHaUserHolidayTime(HaUserHolidayTimeDto haUserHolidayTimeDto) {
		return this.holidayTimeDao.insert(haUserHolidayTimeDto);
	}

//	/**
//	 * 特定曜日設定の期間から対象日付を外す
//	 *
//	 * @param companyCd
//	 * @param huhOfficeCcd
//	 * @param huhUserId
//	 * @param targetday 対象日付
//	 */
//	public void breakOffHaUserHolidayTime(Integer companyCd, Integer huhOfficeCcd, String huhUserId, Timestamp targetday, String loginUser) {
//
//		Calendar cl = Calendar.getInstance();
//
//		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList =
//			this.holidayTimeDao.selectSpecificWeekByHuhUserIdHuhDay(companyCd, huhOfficeCcd, huhUserId, GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.getDayOfWeekNumber(targetday));
//		for (HaUserHolidayTimeDto haUserHolidayTimeDto : haUserHolidayTimeDtoList) {
//
//			cl.setTimeInMillis(targetday.getTime());
//			if(haUserHolidayTimeDto.getHuhEveryWeekFlg()){	//毎週フラグ
//				//元レコード削除
//				this.holidayTimeDao.delete(haUserHolidayTimeDto);
//
//				haUserHolidayTimeDto.setRegUser(loginUser);
//				haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
//				haUserHolidayTimeDto.setUpdUser(loginUser);
//				haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));
//
//				Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
//				Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();
//
//				//期間開始日付が対象日付と同じ
//				if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhDay, "yyyyMMdd"))) {
//
////					//対象日付の翌日を期間開始にして登録
////					haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//					//対象日付から次の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//
//				//期間終了日付が対象日付と同じ
//				} else if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhEndDay, "yyyyMMdd"))) {
//
////					//対象日付の前日を期間終了にして登録
////					haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//					//対象日付から前の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//				} else {
//					//対象日付で特定曜日設定の期間を区切る
//
////					//対象日付の前日を期間終了にして登録
////					haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//					//対象日付から前の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//
////					//対象日付の翌日を期間開始にして登録
////					haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//					//対象日付から次の予定日を期間開始にして登録
//					haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1), Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd())));
//					haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
//					//開始日付 <= 終了日付の場合だけ登録
//					if (haUserHolidayTimeDto.getHuhDay() != null
//							&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//						this.holidayTimeDao.insert(haUserHolidayTimeDto);
//					}
//				}
//			} else {
//
//				boolean[] weekFlg = new boolean[6];
//				weekFlg[0] = haUserHolidayTimeDto.getHuhEveryWeekFlg();
//				weekFlg[1] = haUserHolidayTimeDto.getHuhFirstWeekFlg();
//				weekFlg[2] = haUserHolidayTimeDto.getHuhSecondWeekFlg();
//				weekFlg[3] = haUserHolidayTimeDto.getHuhThirdWeekFlg();
//				weekFlg[4] = haUserHolidayTimeDto.getHuhFourthWeekFlg();
//				weekFlg[5] = haUserHolidayTimeDto.getHuhFifthWeekFlg();
//
//				//選択日と登録レコードの日にちが一緒の場合
//				if (GrDate.timestampToStr(haUserHolidayTimeDto.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(targetday, FORMAT_YYYYMMDD))) {
//					//元レコード削除
//					this.holidayTimeDao.delete(haUserHolidayTimeDto);
//
//					haUserHolidayTimeDto.setRegUser(loginUser);
//					haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
//					haUserHolidayTimeDto.setUpdUser(loginUser);
//					haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));
//
//					Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
//					Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();
//
//					//期間開始日付が対象日付と同じ
//					if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhDay, "yyyyMMdd"))) {
//
////						//対象日付の翌日を期間開始にして登録
////						haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//						//対象日付から次の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
//					//期間終了日付が対象日付と同じ
//					} else if (GrStr.compareString(GrDate.timestampToStr(targetday, "yyyyMMdd"), GrDate.timestampToStr(huhEndDay, "yyyyMMdd"))) {
//
////						//対象日付の前日を期間終了にして登録
////						haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//						//対象日付から前の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
//					} else {
//						//対象日付で特定曜日設定の期間を区切る
//
////						//対象日付の前日を期間終了にして登録
////						haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//						//対象日付から前の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//
////						//対象日付の翌日を期間開始にして登録
////						haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//						//対象日付から次の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//					}
//				//選択日が登録レコードと紐付いている場合
//				//選択日が月の第何曜日か確認
//				} else if(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 6 ||
//						cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 7) {
//					//登録レコードと一緒の月の曜日であればfalseが返ってくる
//					if (!this.checkWeekDayInMonth(cl, haUserHolidayTimeDto.getHuhEveryWeekFlg(), haUserHolidayTimeDto.getHuhFirstWeekFlg(),
//							haUserHolidayTimeDto.getHuhSecondWeekFlg(),
//							haUserHolidayTimeDto.getHuhThirdWeekFlg(),
//							haUserHolidayTimeDto.getHuhFourthWeekFlg(),
//							haUserHolidayTimeDto.getHuhFifthWeekFlg())) {
//
//
//						//元レコード削除
//						this.holidayTimeDao.delete(haUserHolidayTimeDto);
//
//						haUserHolidayTimeDto.setRegUser(loginUser);
//						haUserHolidayTimeDto.setRegDate(new Timestamp(System.currentTimeMillis()));
//						haUserHolidayTimeDto.setUpdUser(loginUser);
//						haUserHolidayTimeDto.setUpdDate(new Timestamp(System.currentTimeMillis()));
//
////						Timestamp huhDay = haUserHolidayTimeDto.getHuhDay();
//						Timestamp huhEndDay = haUserHolidayTimeDto.getHuhEndDay();
//
//						//対象日付で特定曜日設定の期間を区切る
//
////						//対象日付の前日を期間終了にして登録
////						haUserHolidayTimeDto.setHuhEndDay(GrDate.addDate(targetday, -1));
//						//対象日付から前の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(GrDate.addDate(targetday, -1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
////						//対象日付の翌日を期間開始にして登録
////						haUserHolidayTimeDto.setHuhDay(GrDate.addDate(targetday, 1));
//						//対象日付から次の予定日を期間開始にして登録
//						haUserHolidayTimeDto.setHuhDay(GrDate.getNextWeekDay(GrDate.addDate(targetday, 1),
//								Integer.parseInt(haUserHolidayTimeDto.getHuhWeekCd()), weekFlg));
//						haUserHolidayTimeDto.setHuhEndDay(huhEndDay);
//						//開始日付 <= 終了日付の場合だけ登録
//						if (haUserHolidayTimeDto.getHuhDay() != null
//								&& GrDate.compareToTimestamp(haUserHolidayTimeDto.getHuhDay(), haUserHolidayTimeDto.getHuhEndDay()) <= 0) {
//							this.holidayTimeDao.insert(haUserHolidayTimeDto);
//						}
//					}
//				}
//			}
//		}
//	}

	/**
	 * 特定曜日設定の期間に掛かるシフトデータを取消す
	 *
	 * （取消すシフトの判断はspecificCheckDBRec()と同じ）
	 *
	 * @param companyCd
	 * @param huhOfficeCcd
	 * @param huhUserId
	 * @param targetday 対象日付
	 */
	public void breakOffSpecificHaUserHolidayTime(Integer companyCd, Integer officeCd, String staffId, Timestamp nowDate, Timestamp startYmd, Timestamp endYmd,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5,
			boolean nichiyou, boolean getsuyou, boolean kayou, boolean suiyou, boolean mokuyou, boolean kinyou, boolean doyou, String loginUser) throws ParseException {

		Calendar cl = Calendar.getInstance();

		Date dtStartYmd = GrDate.timestampToDate(startYmd);
		Date dtEndYmd = null;
		if(null != endYmd) {
			dtEndYmd = GrDate.timestampToDate(endYmd);
		}

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		boolean huhEveryWeekFlg = false;
		if (dai1 || dai2 || dai3 || dai4 || dai5) {
			huhEveryWeekFlg = false;
		} else {
			huhEveryWeekFlg = true;
		}
		Timestamp st = GrDate.dateToTimestamp(dtStartYmd);
		Timestamp et = GrDate.dateToTimestamp(dtEndYmd);
		Timestamp startTs = null;
		Timestamp startTsTmp = null;
		for (int i = 1; i <= 7; i++) {
			startTsTmp = this.getFirstActiveDate(
					st,
					et,
					huhEveryWeekFlg,
					dai1,
					dai2,
					dai3,
					dai4,
					dai5,
					i);

			if ((startTs == null && startTsTmp != null) ||
					(startTsTmp != null && GrDate.checkTime(startTs, startTsTmp))) {
				startTs = startTsTmp;
			}
		}

		if (startTs == null) {
			// 有効な日付が１件も存在しない場合は既存データ無し
			return;
		}
		dtStartYmd = GrDate.timestampToDate(startTs);

		HaUserHolidayTimeDto[] dtos = this.holidayTimeDao.selectByUserIdExtractTerm(
				companyCd, officeCd, staffId
				, dtStartYmd
				, dtEndYmd);
		// 曜日指定
		for (HaUserHolidayTimeDto dto : dtos) {
			if (dto.getHuhDayWeekFlg()) {
				// DBレコードが日付指定
				cl.setTimeInMillis(dto.getHuhDay().getTime());
				if (!this.checkWeekDay(cl,
						maisyu, dai1, dai2, dai3, dai4, dai5,
						nichiyou, getsuyou, kayou, suiyou, mokuyou, kinyou, doyou)) {
					this.holidayTimeDao.delete(dto);
				}
			} else {
				// DBレコードが曜日指定
				switch (Integer.parseInt(dto.getHuhWeekCd())) {
				case 1:
					// 日曜
					if (nichiyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 2:
					// 月曜
					if (getsuyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 3:
					// 火曜
					if (kayou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 4:
					// 水曜
					if (suiyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 5:
					// 木曜
					if (mokuyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 6:
					// 金曜
					if (kinyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				case 7:
					// 土曜
					if (doyou) {
						if (!this.checkWeekDayInMonth(dto, maisyu, dai1, dai2, dai3, dai4, dai5)) {
							updateHuhEndDay(dto, startYmd, endYmd, loginUser);
						}
					}
					break;
				}
			}
		}
	}

	/**
	 * 特定曜日設定の期間に掛かるシフトデータを取消す
	 *
	 * @param dto
	 * @param startYmd
	 * @param endYmd
	 * @param loginUser
	 */
	private void updateHuhEndDay(HaUserHolidayTimeDto dto, Timestamp startYmd, Timestamp endYmd, String loginUser) {

//		//既存シフトの開始日を保持
//		Timestamp huhDay = dto.getHuhDay();
		//既存シフトの終了日を保持
		Timestamp huhEndDay = dto.getHuhEndDay();

		// huh_dayを最初にスケジュールが発生する日付に矯正する。
		Timestamp startTs = this.getFirstActiveDate(
				startYmd,
				endYmd,
				dto.getHuhEveryWeekFlg(),
				dto.getHuhFirstWeekFlg(),
				dto.getHuhSecondWeekFlg(),
				dto.getHuhThirdWeekFlg(),
				dto.getHuhFourthWeekFlg(),
				dto.getHuhFifthWeekFlg(),
				Integer.parseInt(dto.getHuhWeekCd())
				);

		//今回シフトの終了日が無い
		if (endYmd == null) {

			//今回シフトの開始日が既存シフトの開始日より後
			if (GrDate.checkTime(startTs, dto.getHuhDay())) {

				//期間終了日を今回開始日の前日で更新
				dto.setUpdUser(loginUser);
				dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
				dto.setHuhEndDay(GrDate.addDate(startTs, -1));
				this.holidayTimeDao.update(dto);
			} else {
			//今回シフトの開始日が既存シフトの開始日より前

				//既存シフトを削除
				this.holidayTimeDao.delete(dto);
			}

		//今回シフトが既存シフトの期間内
		} else if (GrDate.checkTime(startTs, dto.getHuhDay()) && (dto.getHuhEndDay() == null || GrDate.checkTime(dto.getHuhEndDay(), endYmd))) {

			//既存シフトを分割

			//期間終了日を今回開始日の前日で更新
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhEndDay(GrDate.addDate(startTs, -1));
			this.holidayTimeDao.update(dto);

			//今回終了日翌日から既存シフトの終了日でシフトを登録
			dto.setRegUser(loginUser);
			dto.setRegDate(new Timestamp(System.currentTimeMillis()));
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhDay(GrDate.addDate(endYmd, 1));
			dto.setHuhEndDay(huhEndDay);
			this.holidayTimeDao.insert(dto);


		//今回シフトが既存シフトの前にかぶる
		} else if ((GrDate.checkTime(dto.getHuhDay(), startTs) && (dto.getHuhEndDay() == null || GrDate.checkTime(dto.getHuhEndDay(), endYmd))) ||
				(dto.getHuhDay().compareTo(startTs) == 0 && (dto.getHuhEndDay() == null || GrDate.checkTime(dto.getHuhEndDay(), endYmd)))) {

			this.holidayTimeDao.delete(dto);

			//今回終了日翌日から既存シフトの終了日でシフトを登録
			dto.setRegUser(loginUser);
			dto.setRegDate(new Timestamp(System.currentTimeMillis()));
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhDay(GrDate.addDate(endYmd, 1));
			dto.setHuhEndDay(huhEndDay);
			this.holidayTimeDao.insert(dto);

		//今回シフトが既存シフトの後ろにかぶる
		} else if (GrDate.checkTime(startTs, dto.getHuhDay()) && (dto.getHuhEndDay() == null || GrDate.checkTime(endYmd, dto.getHuhEndDay()))) {


			//期間終了日を今回開始日の前日で更新
			dto.setUpdUser(loginUser);
			dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
			dto.setHuhEndDay(GrDate.addDate(startTs, -1));
			this.holidayTimeDao.update(dto);

			if (dto.getHuhEndDay() == null) {

				//今回終了日翌日から既存シフトの終了日でシフトを登録
				dto.setRegUser(loginUser);
				dto.setRegDate(new Timestamp(System.currentTimeMillis()));
				dto.setUpdUser(loginUser);
				dto.setUpdDate(new Timestamp(System.currentTimeMillis()));
				dto.setHuhDay(GrDate.addDate(endYmd, 1));
				dto.setHuhEndDay(null);
				this.holidayTimeDao.insert(dto);
			}

		//今回シフトと既存シフトの開始日、終了日が同じ日付
		} else {

			//既存シフトを削除
			this.holidayTimeDao.delete(dto);
		}

	}

	/**
	 * 曜日ごとのチェックを行う
	 * @param cl 対象日
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDay(Calendar cl,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5,
			boolean nichiyou, boolean getsuyou, boolean kayou, boolean suiyou, boolean mokuyou, boolean kinyou, boolean doyou) {
		if (nichiyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 1) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5 )) {
					return false;
				}
			}
		}
		if (getsuyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 2) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (kayou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 3) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (suiyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 4) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (mokuyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 5) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (kinyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 6) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		if (doyou) {
			if (cl.get(Calendar.DAY_OF_WEEK) == 7) {
				if (!this.checkWeekDayInMonth(cl, maisyu, dai1, dai2, dai3, dai4, dai5)) {
					return false;
				}
			}
		}
		return true;
	}

	/**
	 * 月内の曜日チェックを行う
	 * @param dto 既存レコード
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDayInMonth(HaUserHolidayTimeDto dto,
			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
		if (maisyu || dto.getHuhEveryWeekFlg()) {
			return false;
		} else {
			if (dai1
					&& dto.getHuhFirstWeekFlg()) {
				return false;
			}
			if (dai2
					&& dto.getHuhSecondWeekFlg()) {
				return false;
			}
			if (dai3
					&& dto.getHuhThirdWeekFlg()) {
				return false;
			}
			if (dai4
					&& dto.getHuhFourthWeekFlg()) {
				return false;
			}
			if (dai5
					&& dto.getHuhFifthWeekFlg()) {
				return false;
			}
		}
		return true;
	}
//
//	/**
// 	 * 月内の曜日チェックを行う
//	 * @param cl 対象日
//	 * @return true:OK,false:NG
//	 */
//	private boolean checkWeekDayInMonth(Calendar cl,
//			boolean maisyu, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
//		if (maisyu) {
//			// 毎週
//			return false;
//		} else {
//			if (dai1) {
//				// 第1曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 1) {
//					return false;
//				}
//			}
//			if (dai2) {
//				// 第2曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 2) {
//					return false;
//				}
//			}
//			if (dai3) {
//				// 第3曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 3) {
//					return false;
//				}
//			}
//			if (dai4) {
//				// 第4曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 4) {
//					return false;
//				}
//			}
//			if (dai5) {
//				// 第5曜日
//				if (cl.get(Calendar.DAY_OF_WEEK_IN_MONTH) == 5) {
//					return false;
//				}
//			}
//		}
//		return true;
//	}


//	/**
//	 * 文字列から日付のTimestampへ変換
//	 * @param day 日付文字列（yyyy/MM/dd)
//	 * @return Timestamp
//	 * @throws ParseException
//	 */
//	private Timestamp getStringToDay(String day) throws ParseException {
//		return GrDate.strToTimestamp(day, HmConst.FORMAT_YYYYMMDD);
//	}

	/**
	 * start～endの中で、最初にシフトが発生する日を返す。
	 * @param start 開始
	 * @param end 終了
	 * @param everyWeekFlg 毎週フラグ
	 * @param firstWeekFlg 第１週フラグ
	 * @param secondWeekFlg 第２週フラグ
	 * @param thirdWeekFlg 第３週フラグ
	 * @param fourthWeekFlg 第４週フラグ
	 * @param fifthWeekFlg 第５週フラグ
	 * @param sixWeekFlg 第６週フラグ
	 * @param weekCd // 週コード
	 * @return 最初にシフトが発生する日（存在しない場合はnull）
	 */
	public Timestamp getFirstActiveDate(
			Timestamp start,
			Timestamp end,
			boolean everyWeekFlg,
			boolean firstWeekFlg,
			boolean secondWeekFlg,
			boolean thirdWeekFlg,
			boolean fourthWeekFlg,
			boolean fifthWeekFlg,
			int weekCd) {

		Calendar cl = GrDate.cnvTimestamp2Calendar(start);

		List<Integer> activeDayOfWeekInMonth = new ArrayList<Integer>();
		if (everyWeekFlg || firstWeekFlg) activeDayOfWeekInMonth.add(1);
		if (everyWeekFlg || secondWeekFlg) activeDayOfWeekInMonth.add(2);
		if (everyWeekFlg || thirdWeekFlg) activeDayOfWeekInMonth.add(3);
		if (everyWeekFlg || fourthWeekFlg) activeDayOfWeekInMonth.add(4);
		if (everyWeekFlg || fifthWeekFlg) activeDayOfWeekInMonth.add(5);

		while (end == null || GrDate.calendarToTimestamp(cl).before(end)) {
			if (activeDayOfWeekInMonth.contains(cl.get(Calendar.DAY_OF_WEEK_IN_MONTH))) {
				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
					return GrDate.calendarToTimestamp(cl);
				}
			}
			cl.add(Calendar.DATE, 1);
		}
		if(GrDate.calendarToTimestamp(cl).equals(end)){
			if (activeDayOfWeekInMonth.contains(cl.getActualMaximum(Calendar.DAY_OF_WEEK_IN_MONTH))) {
				if (cl.get(Calendar.DAY_OF_WEEK) == weekCd) {
					return GrDate.calendarToTimestamp(cl);
				}
			}
		}

		return null;
	}

	/**
	 * PDFファイルの作成(PDFの原点は左下、単位は pixel、解像度は 72dpi(1 inch = 25.4mm)
	 *
	 * @param 帳票タイトル
	 * @param テンプフォルダ
	 * @param 店舗名
	 * @param 出力対象年
	 * @param 出力対象月
	 * @param 日数
	 * @param 作成日
	 * @param シフトデータ Dto
	 *
	 * @return テンプフォルダパス(絶対パス)
	 * @throws IOException
	 */
	public String createPdf(String title, String tmpFolder, String tenpoName, Integer companyCd, String targetYear, String targetMonth, int dayColCount, String reportDate,
			List<ShiftTableRowDto> shiftTableRowItems, Integer officeCd) throws Exception{

		int tableRow = 0;
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.SHIFT_FOLDER_NAME + File.separator + tmpFolder;

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// A4横
		Document doc = new Document(PageSize.A4.rotate(), DOC_MARGIN_LEFT, DOC_MARGIN_RIGHT, DOC_MARGIN_TOP + 1, DOC_MARGIN_BOTTOM);

		PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(dir + File.separator + "shift_pattern.pdf"));
		pdfwriter.setBoxSize("art", new Rectangle( DOC_A4_WIDTH, DOC_A4_HEIGHT ));

		//(ゴシック12pt(太字)
		font_header = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),12,Font.BOLD);

		//ゴシックマスターサイズ
		font_gm = new Font(BaseFont.createFont("HeiseiKakuGo-W5","UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED),8);

		//ヘッダーの設定
		HeaderFooter header = new HeaderFooter(new Phrase( title + GrDate.getSysDateTimeStr("　　　　　yyyy/MM/dd　出力"), font_header), false);
		header.setAlignment(Element.ALIGN_CENTER);
		doc.setHeader(header);

		//フッターの設定
		HeaderFooter footer = new HeaderFooter(new Phrase("--"), new Phrase("--"));
		footer.setAlignment(Element.ALIGN_CENTER);
		footer.setBorder(Rectangle.NO_BORDER);
		doc.setFooter(footer);

		//文章出力開始。
		doc.open();

		//シフト表の出力 ※列数は対象年月によって異なる
		PdfPTable shiftTable = new PdfPTable(dayColCount+1);

		//シフト表の列比率
		int shiftTableWidth[] = new int[dayColCount+1];
		shiftTableWidth[0] = 2;
		for ( int i = 1; i < shiftTableWidth.length; i++ ) {
			shiftTableWidth[i] = 1;
		}
		shiftTable.setWidths(shiftTableWidth);

		//シフト表のヘッダを設定
		setShiftTableHeader(shiftTable, dayColCount);

		//シフト表のボディを設定
		tableRow = 0;
		for( ShiftTableRowDto shiftTableRowDto : (List<ShiftTableRowDto>) shiftTableRowItems ){

			//改ページ処理
			if (tableRow > 20) {
				//シフト表の表示
				shiftTable.writeSelectedRows(0, -1, 50, 505, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				shiftTable.deleteBodyRows();
				//表ヘッダを設定
				setShiftTableHeader(shiftTable, dayColCount);
				//初期化
				tableRow = 0;
			}

			//スタッフ名
			PdfPCell cellName = createDataFieldCell(shiftTableRowDto.daySetItems.get(0).staffName);
			shiftTable.addCell(cellName);

			//対象年月の1日～末日まで
			PdfPCell cellDay;
			for ( int i = 0; i < dayColCount; i++ ) {
				if (shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).teikyubi ||
						shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).tenkyubi) {
					//店舗の休日の場合
					cellDay = createDataFieldCell("店休");

				} else if (shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).holidayEnable
						|| shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).holidayDisable) {
					//スタッフの休日の場合
					cellDay = createDataFieldCell("休");

				} else if (null != shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).shiftPatternNm) {
					//シフトパターンの場合
					cellDay = createDataFieldCell(shiftTableRowDto.daySetItems.get(0).staffCellItems.get(i).shiftPatternNm);
				} else {
					cellDay = createDataFieldCell("");
				}
				shiftTable.addCell( cellDay );
			}

			//ページあたりの行数
			tableRow++;
		}

		//シフト表の表示
		if (0 != tableRow) {
			shiftTable.writeSelectedRows(0, -1, 50, 505, pdfwriter.getDirectContent());
		}

		//1ページ目のパターン表の行数
		int patternFirstRow = 20 - tableRow;

		//パターン表の出力開始位置
		int patternStartPosY = (505 / 21) * patternFirstRow;
		if (patternStartPosY == 0) {
			patternStartPosY = 505;
		}

		//パターン表の出力
		PdfPTable patternTable = new PdfPTable(4);

		//パターン表の列比率
		int patternTableWidth[] = { 5, 5, 5, 15 };
		patternTable.setWidths(patternTableWidth);
		patternTable.getDefaultCell().setPadding(0f);

		//パターン表のヘッダを設定
		setPaternTableHeader(patternTable);

		List<ShiftPatternDto> shiftpattern = shiftPatternDao.selectByUseShift(companyCd, officeCd, targetYear+"/"+targetMonth );
		tableRow = 0;
		if (patternFirstRow == 0) {
			patternFirstRow=20;
		}
		int maxRow = patternFirstRow;
		for (ShiftPatternDto spDto: shiftpattern) {

			//改ページ処理
			if (tableRow >= maxRow) {
				//パターン表の表示
				patternTable.writeSelectedRows(0, -1, 50, patternStartPosY, pdfwriter.getDirectContent());
				//改ページ
				doc.newPage();
				//テーブルのクリア
				patternTable.deleteBodyRows();
				//パターン表のヘッダを設定
				setPaternTableHeader(patternTable);
				//初期化
				tableRow = 0;
				maxRow=20;
				patternStartPosY=505;
			}

			//パターン名
			PdfPCell cellName = createDataFieldCellNosize(spDto.getShift_pattern_nm());
			patternTable.addCell(cellName);

			//出勤
			PdfPCell cellWorkStartTime = createDataFieldCellNosize(GrDate.timestampToStr(spDto.getWork_start_time(), ShiftPatternLogic.FORMAT_HHMM));
			patternTable.addCell(cellWorkStartTime);

			//退勤
			PdfPCell cellWorkEndTime = createDataFieldCellNosize(GrDate.timestampToStr(spDto.getWork_end_time(), ShiftPatternLogic.FORMAT_HHMM));
			patternTable.addCell(cellWorkEndTime);

			//予約不可時間
			PdfPCell cellRestTime;
			//予約不可時間１も２もnullの場合
			if (null == spDto.getImpossible_first_start_time() && null == spDto.getImpossible_second_start_time()) {
				cellRestTime = createDataFieldCellNosize("－");
			} else if(null == spDto.getImpossible_second_start_time()) {
				//予約不可時間が1のみの場合
				cellRestTime = createDataFieldCellNosize(String.format("%s～%s",
						GrDate.timestampToStr(spDto.getImpossible_first_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_first_end_time(), ShiftPatternLogic.FORMAT_HHMM)
						));
			} else if(null == spDto.getImpossible_first_start_time()) {
				//予約不可時間が2のみの場合
				cellRestTime = createDataFieldCellNosize(String.format("%s～%s",
						GrDate.timestampToStr(spDto.getImpossible_second_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_second_end_time(), ShiftPatternLogic.FORMAT_HHMM)
						));
			} else {
				cellRestTime = createDataFieldCellNosize(String.format("%s～%s　%s～%s",
						GrDate.timestampToStr(spDto.getImpossible_first_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_first_end_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_second_start_time(), ShiftPatternLogic.FORMAT_HHMM),
						GrDate.timestampToStr(spDto.getImpossible_second_end_time(), ShiftPatternLogic.FORMAT_HHMM)
						));
			}
			patternTable.addCell(cellRestTime);

			//ページあたりの行数
			tableRow++;
		}

		if (0 != tableRow) {
			//パターン表の表示
			patternTable.writeSelectedRows(0, -1, 50, patternStartPosY, pdfwriter.getDirectContent());
		}
		doc.close();
		return dir;
	}

	/**
	 * シフト表ヘッダ設定
	 * @param table
	 * @param dayColCount
	 */
	private void setShiftTableHeader(PdfPTable table, int dayColCount){
		//スタッフ名
		PdfPCell cellName = createTitleCell("スタッフ名");
		table.addCell(cellName);
		//対象年月の日数分列名を出力する
		for (int i = 1; i <= dayColCount; i++ ) {
			PdfPCell cellDay = createTitleCell(new Integer(i).toString() + "日");
			table.addCell(cellDay);
		}
		//表の幅
		table.setTotalWidth(SHIFT_TABLE_WIDTH);
		return;
	}

	/**
	 * 表タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createTitleCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		Color fieldColor = new Color(0xd5,0xd5,0xd5);
		cell.setBackgroundColor(fieldColor);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		cell.setFixedHeight(20f);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	private PdfPCell createDataFieldCellNosize(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase( outputStr, font_gm));
		return cell;
	}

	/**
	 * パターン表ヘッダ設定
	 * @param table
	 * @param colCount
	 */
	private void setPaternTableHeader(PdfPTable table){

		PdfPCell cellName = createTitleCell("パターン名");
		table.addCell(cellName);
		cellName = createTitleCell("出勤");
		table.addCell(cellName);
		cellName = createTitleCell("退勤");
		table.addCell(cellName);
		cellName = createTitleCell("予約不可時間");
		table.addCell(cellName);

		//表の幅
		table.setTotalWidth(PATTERN_TABLE_WIDTH);
		return;
	}

}
