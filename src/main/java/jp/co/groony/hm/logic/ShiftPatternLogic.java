/**
 *
 */
package jp.co.groony.hm.logic;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.Calendar;
import java.util.GregorianCalendar;

import jp.co.groony.hm.HmConst;

import jp.co.groony.hm.dao.ShiftPatternDao;
import jp.co.groony.hm.dao.ShiftPatternTransitionDao;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;



/**
 * シフトパターン共通ロジック
 * @author ube
 *
 */
public class ShiftPatternLogic{

	/**
	 * 日付フォーマット文字列
	 */
	public static final String FORMAT_YYYYMMDD = "yyyyMMdd";

	/**
	 * 時刻フォーマット文字列
	 */
	public static final String FORMAT_HHMM = "HH:mm";

	/**
	 * シフトパターンインポートタスク情報テーブルDAO
	 */
	public ShiftPatternTransitionDao shiftPatternTransitionDao;

	/**
	 * シフトパターンテーブルDAO
	 */
	public ShiftPatternDao shiftPatternDao;

	/**
	 * シフトパターン移行管理情報取得
	 * @throws IOException
	 */
	public ShiftPatternTransitionDto selShiftPatternTransition(final Integer companyCd) throws IOException{

		ShiftPatternTransitionDto sptDto = this.shiftPatternTransitionDao.selectById(companyCd);

		if( null == sptDto ) {
			sptDto = new ShiftPatternTransitionDto();
		}

		//インポート・エクスポート処理結果ファイルの内容を設定
		sptDto.setSptImportResult(GrFile.readTextFile(this.getImportResultFilePath(companyCd), "UTF-8", true, 1000));
		sptDto.setSptExportResult(GrFile.readTextFile(this.getExportResultFilePath(companyCd), "UTF-8", true, 1000));


		//エクスポートファイル有無の設定
		sptDto.setSptExportExist(this.isExistShiftExportFile(companyCd));

		return sptDto;
	}

	/**
	 * シフトパターンインポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getImportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME + File.separator +
			HmConst.SHIFT_IMPORT_RESULT_FNAME;

		return ret;
	}

	/**
	 * シフトパターンエクスポート処理結果ファイルパスの取得
	 * @throws IOException
	 */
	public String getExportResultFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator +
			HmConst.SHIFT_EXPORT_RESULT_FNAME;

		return ret;
	}

	/**
	 * シフトパターンエクスポートファイルの有無
	 * @throws IOException
	 */
	public boolean isExistShiftExportFile(final Integer companyCd) throws IOException{

		return GrFile.isExistFile(this.getExportFilePath(companyCd));

	}

	/**
	 * シフトパターンエクスポートファイルパスの取得
	 * @throws IOException
	 */
	public String getExportFilePath(final Integer companyCd) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator +
			HmConst.SHIFT_EXPORT_FNAME;

		return ret;
	}

	/**
	 * シフトパターンインポートファイルパスの取得
	 * @throws IOException
	 */
	public String getImportFilePath(final Integer companyCd) throws IOException{

		ShiftPatternTransitionDto gdtDto = this.shiftPatternTransitionDao.selectById(companyCd);
		if(GrStr.isBlank(gdtDto.getSptImportFile())){
			return null;
		}

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.SHIFT_FOLDER_NAME + File.separator +
			HmConst.GOODS_IMPORT_FOLDER_NAME + File.separator +
			gdtDto.getSptImportFile();

		return ret;
	}

	/**
	 * 日付のDate型取得
	 * @param nen 年
	 * @param nen 月
	 * @param day day
	 * @return 日にちリスト
	 */
	public Date getDay(int nen, int month, int day){

		Calendar calendar = new GregorianCalendar(nen, month-1, day);
		return  new Date(calendar.getTimeInMillis());
	}

	/**
	 * 週コード取得
	 * @param nen 年
	 * @param month 月
	 * @param day 日
	 * @return 1:日曜、2:月曜、3:火曜、4:水曜、5:木曜、6:金曜、7:土曜
	 */
	public int getWeekDayCd(int nen, int month, int day){
		Calendar calendar = new GregorianCalendar(nen, month-1, day);
		return calendar.get(Calendar.DAY_OF_WEEK);
	}

	/**
	 * 第○曜日を取得する
	 * @param inMonthCnt 月の何番目か
	 * @param weekDayCd 週コード（1:日曜～7:土曜）
	 * @return 第○曜日の日付
	 */
	public String getWeekInMonth(int nen, int month, int inMonthCnt, int weekDayCd){
		try {
			Calendar cal = new GregorianCalendar(nen, month-1, 1);
			cal.set(Calendar.DAY_OF_WEEK_IN_MONTH ,inMonthCnt);
			cal.set(Calendar.DAY_OF_WEEK,weekDayCd);
			if(cal.getTime() != null){
				return GrDate.dateToStr(cal.getTime(), FORMAT_YYYYMMDD);
			}
		} catch (Exception e){

		}
		return "";
	}
}