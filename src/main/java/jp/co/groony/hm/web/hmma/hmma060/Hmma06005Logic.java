package jp.co.groony.hm.web.hmma.hmma060;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserAttendanceByDayDto;
import jp.co.groony.hm.logic.HaUserAttendanceLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

public class Hmma06005Logic extends Hmma060Logic {

	/**
	 * 日別勤怠一覧を取得する ※一覧表示用に日跨ぎに対応するために取得データから表示フォーマットを変更する
	 *
	 * @param companyCd 会社コード
	 * @param haUserId  販促ユーザID
	 * @param year      年
	 * @param month     月
	 */
	public List<HaUserAttendanceByDayDto> selectDailyUserAttendanceDtoExp(Integer companyCd, String haUserId,
			Integer year, Integer month) throws Exception {
		return selectDailyUserAttendanceDtoExpInternal(companyCd, haUserId, year, month);
	}

	/**
	 * エクスポートするデータのCSVファイルを作成
	 *
	 * @author m.kayahara
	 * @param tmpFolder テンポラリフォルダ
	 * @param companyCd 会社コード
	 * @param haUserId  販促ユーザＩＤ
	 * @param year      年
	 * @throws Exception
	 * @parma month 月
	 */
	public void createExportFile(String tmpFolder, Integer companyCd, String haUserId, String haUserName, Integer year,
			Integer month) throws Exception {
		List<HaUserAttendanceByDayDto> attendanceDtoList = null;
		attendanceDtoList = this.selectDailyUserAttendanceDtoExpInternal(companyCd, haUserId, year, month);

// エクスポートファイルパスの作成
		String dir = getExportResultDirectoryPathInternal(companyCd) + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

//ディレクトリの作成
		GrFile.makeDirectory(dir);

//エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J"), ',');

// スタッフ名を出力する
		List<String> staffLine = new ArrayList<String>(); // 1行
		staffLine.add("スタッフ名");
		staffLine.add(haUserName);
		csvWriter.writeNext((String[]) staffLine.toArray(new String[0]));

// 集計月を出力する
		List<String> summaryMonthLine = new ArrayList<String>(); // 1行
		summaryMonthLine.add("集計月");
		summaryMonthLine.add(this.getExportSummaryMonthString(year, month));
		csvWriter.writeNext((String[]) summaryMonthLine.toArray(new String[0]));

//////////////////////////////////////////////////////////////
// エクスポートループ
//////////////////////////////////////////////////////////////

		List<String> attendanceLine = new ArrayList<String>(18); // 1行
		attendanceLine.add("日付");
		attendanceLine.add("曜日");
		attendanceLine.add("出勤");
		attendanceLine.add("退勤");
		attendanceLine.add("出勤時間");
		attendanceLine.add("退勤時間");
		attendanceLine.add("出勤時間（丸目）");
		attendanceLine.add("退勤時間（丸目）");
		attendanceLine.add("実働時間");
		attendanceLine.add("みなし残業なし実働時間");
		attendanceLine.add("みなし残あり業実働時間");
		attendanceLine.add("休憩時間1");
		attendanceLine.add("休憩時間2");
		attendanceLine.add("休憩時間3");
		attendanceLine.add("残業時間");
		attendanceLine.add("みなしこみ残業時");
		attendanceLine.add("みなしみ残業時");
		attendanceLine.add("折衝・その他");

// CSV出力
		csvWriter.writeNext((String[]) attendanceLine.toArray(new String[0]));

		final String DISABLE_TEXT = "-";
		List<String> tmpLine = null;
		for (HaUserAttendanceByDayDto dto : attendanceDtoList) {
			tmpLine = new ArrayList<String>(18); // 1行
// 日付
			tmpLine.add(GrDate.dateToStr(dto.getOpenDate(), "dd"));

// 曜日
			tmpLine.add(dto.getWeekText());

// 出勤時間
			tmpLine.add( dto.getWorkStartTimeShift() == null ? "" : "" + GrDate.timestampToStr(dto.getWorkStartTimeShift(), "HH:mm"));

			tmpLine.add( dto.getWorkEndTimeShift() == null ? "" : "" + GrDate.timestampToStr(dto.getWorkEndTimeShift(), "HH:mm"));

			tmpLine.add( dto.getWorkStartTimeStamping() == null ? "" : "" + GrDate.timestampToStr(dto.getWorkStartTimeStamping(), "HH:mm"));

// 退勤時間
			tmpLine.add( dto.getWorkEndTimeStamping() == null ? "" : "" + GrDate.timestampToStr(dto.getWorkEndTimeStamping(), "HH:mm"));

			tmpLine.add( dto.getWorkStartTimeRound() == null ? "" : "" + GrDate.timestampToStr(dto.getWorkStartTimeRound(), "HH:mm"));

			tmpLine.add( dto.getWorkEndTimeRound() == null ? "" : "" + GrDate.timestampToStr(dto.getWorkEndTimeRound(), "HH:mm"));

// 実働時間
			if (!isWorkTimeExist(dto)) {
				tmpLine.add("");
			} else {
				if (isWorkTimeEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getWorkTime()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

			if (!isActualLaborWithoutDeemingExist(dto)) {
				tmpLine.add("");
			} else {
				if (isActualLaborWithoutDeemingEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getActualLaborWithoutDeeming()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

			if (!isDeemedActualLaborExist(dto)) {
				tmpLine.add("");
			} else {
				if (isDeemedActualLaborEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getDeemedActualLabor()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}
// 休憩時間
			if (!isRestTime1Exist(dto)) {
				tmpLine.add("");
			} else {
				if (isRestTime1Enable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRestTime1()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

			if (!isRestTime2Exist(dto)) {
				tmpLine.add("");
			} else {
				if (isRestTime2Enable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRestTime2()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

			if (!isRestTime3Exist(dto)) {
				tmpLine.add("");
			} else {
				if (isRestTime3Enable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRestTime3()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}
// 残業時間
			if (!isOverworkTimeExist(dto)) {
				tmpLine.add("");
			} else {
				if (isOverworkTimeEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOvertimeWork()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

			if (!isDeemedOvertimeHoursExist(dto)) {
				tmpLine.add("");
			} else {
				if (isDeemedOvertimeHoursEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getDeemedOvertimeHours()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

//			if (!isOvertimeHoursWithoutDeemedExist(dto)) {
//				tmpLine.add("");
//			} else {
//				if (isOvertimeHoursWithoutDeemedEnable(dto)) {
//					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOvertimeHoursWithoutDeemed()));
//				} else {
//					tmpLine.add(DISABLE_TEXT);
//				}
//			}

			if (!isRemainingDeemedOvertimeHoursExist(dto)) {
				tmpLine.add("");
			} else {
				if (isRemainingDeemedOvertimeHoursEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRemainingDeemedOvertimeHours()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

// 折衝・その他時間
			if (!isOtherTimeExist(dto)) {
				tmpLine.add("");
			} else {
				if (isOtherTimeEnable(dto)) {
					tmpLine.add(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOtherTime()));
				} else {
					tmpLine.add(DISABLE_TEXT);
				}
			}

// CSV出力
			csvWriter.writeNext((String[]) tmpLine.toArray(new String[0]));

		}

		if (null != csvWriter) {
			csvWriter.close(); // エクスポートCSVファイルのクローズ
		}
	}

	/**
	 * エクスポート結果のディレクトリパスを取得します。
	 *
	 * @param companyCd 会社コード
	 * @return ディレクトリパス
	 * @throws IOException
	 */
	public String getExportResultDirectoryPath(final Integer companyCd) throws IOException {
		return getExportResultDirectoryPathInternal(companyCd);
	}

	/**
	 * 稼動時間が入力されているかチェックする
	 *
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isWorkTimeExist(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return true;
	}

	/**
	 * 稼動時間が有効かチェックする
	 *
	 * @param dto
	 * @return isTimeEnable 参照のこと
	 * @throws IOException
	 */
	public boolean isWorkTimeEnable(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}

		return isTimeEnable(dto.getWorkStartTimeRound(), dto.getWorkEndTimeRound());
	}

	/**
	 * 休憩時間が入力されているかチェックする
	 *
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isRestTime1Exist(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getRestTime1() != null;
	}

	/**
	 * 休憩時間が有効かチェックする
	 *
	 * @param dto
	 * @return isTimeEnable() 参照のこと
	 * @throws IOException
	 */
	public boolean isRestTime1Enable(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
		return dto.getRestTime1() != null;
	}

	/**
	 * 折衝・その他時間が入力されているかチェックする
	 *
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isOtherTimeExist(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getOtherTime() != null;
	}

	/**
	 * 折衝・その他時間が有効かチェックする
	 *
	 * @param dto
	 * @return isTimeEnable 参照のこと
	 * @throws IOException
	 */
	public boolean isOtherTimeEnable(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
		return dto.getOtherTime() != null;
	}

	/**
	 * 残業時間が入力されているかチェックする 出退勤が行われていること
	 *
	 * @param dto
	 * @return isTimeExist() 参照のこと
	 * @throws IOException
	 */
	public boolean isOverworkTimeExist(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId() || null == dto.getWorkStartTimeStamping()) {
			return false;
		}

// 残業編集が行われた場合(無条件で表示)
		return dto.getOvertimeWork() != null;
	}



	/**
	 * 残業時間が有効されているかチェックする 1.出退勤が行われていること 2.残業時間の算出が行われていること(※) ※null で ないこと
	 *
	 * @param dto
	 * @return isTimeEnable 参照のこと
	 * @throws IOException
	 */
	public boolean isOverworkTimeEnable(HaUserAttendanceByDayDto dto) throws IOException {
		if (null == dto) {
			return false;
		}
// 残業算出されていない場合は無効
		if ((null == dto.getOvertimeWork()) || (0 == dto.getOvertimeWork())) {
			return false;
		}

// 残業編集されていない場合は開始時間、終了時間が入力されているかチェックする
		return dto.getOvertimeWork() != null;
	}

	/**
	 * 開始、終了時間が入力されているかチェックする
	 *
	 * @param startTime
	 * @param endTime
	 * @return true : 開始、終了時間の両方が入力されている false : 開始、終了時間の両方またはいづれかが入力されている<br>
	 *         (isTimeExist()にて両方が空の情報はチェック済み)
	 */
	private boolean isTimeEnable(Timestamp startTime, Timestamp endTime) {
		if ((null != startTime) && (null != endTime)) {
			return true;
		}
// それ以外は"-"表示
		return false;
	}

	/**
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param year
	 * @param month
	 * @return
	 * @throws Exception
	 */
	private List<HaUserAttendanceByDayDto> selectDailyUserAttendanceDtoExpInternal(Integer companyCd, String haUserId,
			Integer year, Integer month) throws Exception {

		List<HaUserAttendanceByDayDto> retList = null;
		retList = this.selectDailyHaUserAttendanceDto(companyCd  , haUserId , year , month );

		// 表示用にDTOに値を設定する
		for (HaUserAttendanceByDayDto dto : retList) {
			if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
				continue;
			}

			dto.setWorkStartTimeStampingDisp(GrStr.nullChanged(GrDate.timestampToStr(dto.getWorkStartTimeStamping(), "HH:mm"), "-"));
			dto.setWorkEndTimeStampingDisp(GrStr.nullChanged(GrDate.timestampToStr(dto.getWorkEndTimeStamping(), "HH:mm"), "-"));
			dto.setWorkStartTimeRoundDisp(GrStr.nullChanged(GrDate.timestampToStr(dto.getWorkStartTimeRound(), "HH:mm"), "-"));
			dto.setWorkEndTimeRoundDisp(GrStr.nullChanged(GrDate.timestampToStr(dto.getWorkEndTimeRound(), "HH:mm"), "-"));
			dto.setWorkStartTimeShiftDisp(GrStr.nullChanged(GrDate.timestampToStr(dto.getWorkStartTimeShift(), "HH:mm"), "-"));
			dto.setWorkEndTimeShiftDisp(GrStr.nullChanged(GrDate.timestampToStr(dto.getWorkEndTimeShift(), "HH:mm"), "-"));
			dto.setActualLaborWithoutDeemingDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getActualLaborWithoutDeeming()), "-"));
			dto.setDeemedActualLaborDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getDeemedActualLabor()), "-"));
			dto.setDeemedOvertimeHoursDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getDeemedOvertimeHours()), "-"));
//			dto.setOvertimeHoursWithoutDeemedDisp(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOvertimeHoursWithoutDeemed()));
			dto.setRemainingDeemedOvertimeHoursDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRemainingDeemedOvertimeHours()), "-"));
			dto.setWorkTimeDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getWorkTime()), "-"));
			dto.setRestTime1Disp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRestTime1()), "-"));
			dto.setRestTime2Disp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRestTime2()), "-"));
			dto.setRestTime3Disp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getRestTime3()), "-"));
			dto.setOvertimeWorkDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOvertimeWork()), "-"));
			dto.setOtherTimeDisp(GrStr.nullChanged(HaUserAttendanceLogic.convertMinutesToTimeStr(dto.getOtherTime()), "-"));

		}
		return retList;
	}

	/**
	 * Internal エクスポート結果ファイルのディレクトリパスを取得する
	 *
	 * @param companyCd
	 * @return
	 * @throws IOException
	 */
	private String getExportResultDirectoryPathInternal(final Integer companyCd) throws IOException {

		HmProp hmProp = new HmProp();
		String ret = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME
				+ File.separator + companyCd + File.separator + HmConst.ATTENDANCE_FOLDER_NAME + File.separator
				+ HmConst.HAUSER_EXPORT_FOLDER_NAME;

		return ret;
	}

	/**
	 * エクスポートの集計月の文字列を取得します。
	 *
	 * @param year
	 * @param month
	 * @return
	 */
	private String getExportSummaryMonthString(int year, int month) {
// 無効値のチェック
		if (0 == year || 0 == month) {
			return "-";
		}

		StringBuilder sb = new StringBuilder();
		sb.append(String.valueOf(year));
		sb.append("年");
		sb.append(String.format("%1$02d", month));
		sb.append("月");
		return sb.toString();

	}

	public boolean isRestTime2Exist(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getRestTime2() != null;
	}

	/**
	 * 休憩時間が有効かチェックする
	 *
	 * @param dto
	 * @return isTimeEnable() 参照のこと
	 * @throws IOException
	 */
	public boolean isRestTime2Enable(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		return dto.getRestTime2() != null;
	}

	public boolean isRestTime3Exist(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getRestTime3() != null;
	}

	/**
	 * 休憩時間が有効かチェックする
	 *
	 * @param dto
	 * @return isTimeEnable() 参照のこと
	 * @throws IOException
	 */
	public boolean isRestTime3Enable(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		return dto.getRestTime3() != null;
	}

	public boolean isActualLaborWithoutDeemingExist(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getActualLaborWithoutDeeming() != null;
	}

	public boolean isActualLaborWithoutDeemingEnable(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		return dto.getActualLaborWithoutDeeming() != null;
	}

	public boolean isDeemedActualLaborExist(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getDeemedActualLabor() != null;
	}

	public boolean isDeemedActualLaborEnable(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		return dto.getDeemedActualLabor() != null;
	}

	public boolean isDeemedOvertimeHoursExist(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getDeemedOvertimeHours() != null;
	}

	public boolean isDeemedOvertimeHoursEnable(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		return dto.getDeemedOvertimeHours() != null;
	}

//	public boolean isOvertimeHoursWithoutDeemedExist(HaUserAttendanceByDayDto dto) {
//		if (null == dto) {
//			return false;
//		}
//		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
//			return false;
//		}
//		return dto.getOvertimeHoursWithoutDeemed() != null;
//	}

//	public boolean isOvertimeHoursWithoutDeemedEnable(HaUserAttendanceByDayDto dto) {
//		if (null == dto) {
//			return false;
//		}
//		return dto.getOvertimeHoursWithoutDeemed() != null;
//	}

	public boolean isRemainingDeemedOvertimeHoursExist(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		if (null == dto.getCompanyCd() || null == dto.getHaUserId()) {
			return false;
		}
		return dto.getRemainingDeemedOvertimeHours() != null;
	}

	public boolean isRemainingDeemedOvertimeHoursEnable(HaUserAttendanceByDayDto dto) {
		if (null == dto) {
			return false;
		}
		return dto.getRemainingDeemedOvertimeHours() != null;
	}
}
