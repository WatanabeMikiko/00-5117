/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.framework.beans.util.Beans;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 削除確認ダイアログ
 * @author a.satou
 */
public class Hmma09086Dialog01Page extends Hmma090Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;
	/**
	 * 販促ユーザID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * シフト表の担当者名
	 */
	@SubapplicationScope
	public String staffName;
	/**
	 * シフト表の担当者名
	 */
	@SubapplicationScope
	public String staffId;

	/**
	 * システム日付
	 */
	@SubapplicationScope
	public Timestamp nowDate;

	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp targetDay;

	/**
	 * 日付フォーマット文字列
	 */
	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * シフト表データ全行
	 */
	@SubapplicationScope
	public List<ShiftTableRowDto> shiftTableRowItems;
	/**
	 * シフト表データインデックス
	 */
	@SubapplicationScope
	public int shiftTableRowIndex;
	/**
	 * シフト表データ行
	 */
	@SubapplicationScope
	public ShiftTableRowDto shiftTableRow;
	/**
	 * シフト表データ行の日付と担当者5名分のセットリスト
	 */
	@SubapplicationScope
	public List<DaySetDto> daySetItems;
	/**
	 * シフト表データ行の日付と担当者5名分のセットリストインデックス
	 */
	@SubapplicationScope
	public int daySetIndex;
	/**
	 * 日別担当者別のセルリスト
	 */
	@SubapplicationScope
	public List<StaffCellDto> staffCellItems;
	/**
	 * 日別担当者別のセルリストインデックス
	 */
	@SubapplicationScope
	public int staffCellIndex;

	/**
	 * 未シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg1;

	/**
	 * 休日シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg2;

	/**
	 * シフトパターン有り　済シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg3;

	/**
	 * シフトパターン無　済シフトチェックフラグ
	 */
	@PageScope
	public boolean checkBoxFlg4;

	/**
	 * 日付指定追加フラグ
	 */
	@PageScope
	public boolean workDayFlg;

	/**
	 * 特定曜日追加フラグ
	 */
	@PageScope
	public boolean weekDayFlg;

	/**
	 * 削除ボタンフラグ
	 * true:済　false:未
	 */
	@PageScope
	public boolean deleteFlg;

	/**
	 * ダイアログウィンドウ閉じるフラグ（削除後）
	 */
	@SubapplicationScope
	public boolean windowCloseFlgDelete;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 定員休日時間dao
	 */
	public transient HaUserHolidayTimeDao holidayTimeDao;

	/**
	 * 店員休日時間dto
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto targetDto;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.staffCellIndex = 0;
		this.shiftTableRowIndex = 0;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

//	/**
//	 * 削除
//	 * @throws ParseException
//	 */
//	public Class doShiftDelete() throws ParseException {
//
//		if(!this.windowCloseFlgDelete){
//			for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
//				for(int i = this.staffCellIndex ; i < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; i++){
//					if(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg2() ||
//							this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg3() ||
//							this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).isCheckBoxFlg4()){
//						this.staffId = this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getStaffId();
//						this.targetDay = GrDate.strToTimestamp(this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(staffCellIndex).getDay(), FORMAT_YYYYMMDD);
//						HaUserHolidayTimeDto[] dtos = holidayTimeDao.selectByUserIdAndDate(companyCd, officeCd, this.staffId, this.targetDay);
//
//						for(HaUserHolidayTimeDto dto : dtos){
//							if (dto.isWorkDayFlg()) {
//								// 日付指定
//								if (GrDate.timestampToStr(dto.getHuhDay(), FORMAT_YYYYMMDD).equals(GrDate.timestampToStr(this.targetDay,  FORMAT_YYYYMMDD))) {
//									targetDto=dto;
//									break;
//								}
//							} else if (dto.isWeekDayFlg()) {
//								targetDto=dto;
//								break;
//							} else if (dto.isHoliDayFlg()){
//								targetDto=dto;
//								break;
//							} else {
//
//							}
//						}
//							if (targetDto != null) {
//								// 更新対象データが日付指定の場合
//								if (this.targetDto.getHuhDayWeekFlg()) {
//									// 削除
//									this.holidayTimeDao.delete(targetDto);
//								}
//
//								// 更新対象データが曜日指定の場合、今日日付より前のシフトは残す。
//								else {
//									String nowYmd = GrDate.timestampToStr(nowDate, HmConst.FORMAT_YYYYMMDD);
//									String startYmd = GrDate.timestampToStr(this.targetDto.getHuhDay(), HmConst.FORMAT_YYYYMMDD);
//									String endYmd = this.targetDto.getHuhEndDay() == null ? null : GrDate.timestampToStr(this.targetDto.getHuhEndDay(), HmConst.FORMAT_YYYYMMDD);
//
//									if (endYmd != null && endYmd.compareTo(nowYmd) < 0) {
//										// 何もしない
//									}
//									else if (startYmd.compareTo(nowYmd) >= 0) {
//										// 削除
//										this.holidayTimeDao.delete(this.targetDto);
//									}
//									else {
//										// 終了日を現在年月日の前日で更新する。
//										HaUserHolidayTimeDto dtoed = Beans.createAndCopy(HaUserHolidayTimeDto.class, this.targetDto).execute();
//
//										Date dtEndMonth = GrDate.timestampToDate(nowDate);
//										dtEndMonth = GrDate.addDate(dtEndMonth, -1);
//										dtoed.setHuhEndDay(GrDate.dateToTimestamp(dtEndMonth));
//
//										holidayTimeDao.update(dtoed);
//									}
//								}
//
//						} else {
//							this.staffCellIndex++;
//						}
//					}
//					this.staffCellIndex++;
//
//				}
//				this.shiftTableRowIndex++;
//				this.staffCellIndex= 0;
//
//			}
//		}
//		this.windowCloseFlgDelete= true;
//		this.shiftTableRowIndex = 0;
//		this.staffCellIndex= 0;
//		this.deleteFlg = false;
//		this.weekDayFlg = false;
//		return null;
//	}
/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
}
