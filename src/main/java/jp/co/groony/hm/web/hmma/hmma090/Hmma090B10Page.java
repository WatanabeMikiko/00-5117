package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 休日追加画面
 *
 * @author a.satou
 */
public class Hmma090B10Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
//	/**
//	 * 画面ID
//	 */
//	private static final String PAGE_ID = "hmma_hmma090_hmma090B10";

	/**
	 * ソートタイプ－日付（昇順）
	 */
	public static final String SORT_DATE_ASC = "SORT_DATE_ASC";
	/**
	 * ソートタイプ－日付（降順）
	 */
	public static final String SORT_DATE_DESC = "SORT_DATE_DESC";

	/**
	 * ソートタイプ－スタッフ名（昇順）
	 */
	public static final String SORT_STAFF_ASC = "SORT_STAFF_ASC";
	/**
	 * ソートタイプ－スタッフ名（降順）
	 */
	public static final String SORT_STAFF_DESC = "SORT_STAFF_DESC";

	/*----------------------------------------------*/
	/* 画面入力項目 */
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
	 * 担当者名
	 */
	@PageScope
	@Required
	public String staffName;

	/**
	 * 開始日付フィールド
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp startDate;

	/**
	 * 終了日付フィールド
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp endDate;

	/**
	 * 毎週ラジオボタン
	 */
	@PageScope
	public boolean maisyu;
	/**
	 * 第1チェックボックス
	 */
	@PageScope
	public boolean dai1;
	/**
	 * 第2チェックボックス
	 */
	@PageScope
	public boolean dai2;
	/**
	 * 第3チェックボックス
	 */
	@PageScope
	public boolean dai3;
	/**
	 * 第4チェックボックス
	 */
	@PageScope
	public boolean dai4;
	/**
	 * 第5チェックボックス
	 */
	@PageScope
	public boolean dai5;
	/**
	 * 月曜チェックボックス
	 */
	@PageScope
	public boolean getsuyou;
	/**
	 * 火曜チェックボックス
	 */
	@PageScope
	public boolean kayou;
	/**
	 * 水曜チェックボックス
	 */
	@PageScope
	public boolean suiyou;
	/**
	 * 木曜チェックボックス
	 */
	@PageScope
	public boolean mokuyou;
	/**
	 * 金曜チェックボックス
	 */
	@PageScope
	public boolean kinyou;
	/**
	 * 土曜チェックボックス
	 */
	@PageScope
	public boolean doyou;
	/**
	 * 日曜チェックボックス
	 */
	@PageScope
	public boolean nichiyou;

//	/**
//	 * 日付フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMM = "yyyyMM";
//
//	/**
//	 * 日付フォーマット文字列
//	 */
//	private static final String FORMAT_YYYYMMDD = "yyyyMMdd";
//
//	/**
//	 * 時間型のフォーマット
//	 */
//	private static final String TIME_FORMAT = "HH:mm";
	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * システム日付
	 */
	@SubapplicationScope
	public Timestamp nowDate;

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
	 * 対象データ行インデックス
	 */
	@SubapplicationScope
	public String targetRowIdx;

	/**
	 * 処理対象セル
	 */
	@PageScope
	public StaffCellDto targetCell;

	/**
	 * 対象データ列インデックス
	 */
	@SubapplicationScope
	public String targetColIdx;

	/**
	 * シフト追加[日付指定]リスト
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> siftAddItems;

	/**
	 * シフト追加[日付指定]INDEX
	 */
	@PageScope
	public int siftAddIndex;

	/**
	 * シフト追加[日付指定]リスト
	 * siftAddItemsをスタッフで名寄せしたもの。特定曜日設定で使用する
	 * PageScopeでは、ダイアログ（設定済みの日付が選択されています）を出すと値が消えるのでSubapplicationScopeにした
	 */
	@SubapplicationScope
	public List<HaUserHolidayTimeDto> siftAddSpecificItems;
	@PageScope
	public int siftAddSpecificIndex;

	/**
	 * カレンダー用日付
	 */
	@SubapplicationScope
	public Date sDate;

	/**
	 * シフト表の担当者名
	 */
	@SubapplicationScope
	public String staffId;

	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp targetDay;

	/**
	 * 休日追加ボタン(更新)フラグ
	 * true:済　false:未
	 */
	@PageScope
	public boolean holidayAddFlg;

	/**
	 * 編集対象データ日付
	 */
	@SubapplicationScope
	public Timestamp huhDay;

	/**
	 * 日付追加フラグ
	 */
	@PageScope
	public boolean daySetting;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	public List<FormListDto> hourList;

	/**
	 * 店員休日時間dto
	 */
	@SubapplicationScope
	public HaUserHolidayTimeDto targetDto;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 一覧画面のソートタイプ
	 */
	@PageScope
	public String sortType090B10;

	/**
	 * 対象日付にシフトデータがすでに有り
	 */
	@PageScope
	public boolean overwriteCheckFlg = false;

	/**
	 * 各設定画面からの戻り
	 * true:保存ボタン押下で戻り
	 * false:戻るボタンで戻り
	 */
	@SubapplicationScope
	public boolean returnOK = false;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B10Logic hmma090B10Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.daySetting = true;
		this.nowDate = new Timestamp(System.currentTimeMillis());

		//初期ソート順
		if (GrStr.isBlank(this.sortType090B10)) {
			this.sortType090B10 = SORT_DATE_ASC;
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		}

		if (this.siftAddSpecificItems != null) {
			this.siftAddSpecificItems.clear();
			this.siftAddSpecificItems = null;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();
		// 権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}


	/**
	 * 保存ボタン押下
	 *
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doInsertCheck() throws ParseException {

		this.overwriteCheckFlg = false;

		//日付指定
		if (this.daySetting) {

			//既存データチェック
			if (this.siftAddItems != null) {

				this.siftAddIndex = 0;
    			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddItems) {

        			if (!this.hmma090B10Logic.assignDateCheckDBRec(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(),
        					GrDate.timestampToStr(haUserHolidayTimeDto.getHuhDay(), "yyyy/MM/dd"))) {

        				this.overwriteCheckFlg = true;
        				break;
        			}
        		}
			}

		} else {

			if(this.siftAddSpecificItems.size() == 0){
				throw new SRuntimeException("Eapp1962");
			}
    		// 設定期間のチェック
    		if(!this.checkMonthTerm()) {
    			throw new SRuntimeException("Eapp1954");
    		}
    		// 週相関チェック
    		if (!this.checkWeekSokan()) {
    			throw new SRuntimeException("Eapp1956");
    		}
    		// 相関チェック
    		if (!this.checkWeekDaySokan()) {
    			throw new SRuntimeException("Eapp1955");
    		}

			//既存データチェック
    		if (this.siftAddSpecificItems != null) {

    			this.siftAddSpecificIndex = 0;
    			for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddSpecificItems) {

    				if (!this.hmma090B10Logic.specificCheckDBRec(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), this.nowDate, this.startDate, this.endDate,
            			this.maisyu, this.dai1, this.dai2, this.dai3, this.dai4, this.dai5,
            			this.nichiyou, this.getsuyou, this.kayou, this.suiyou, this.mokuyou, this.kinyou, this.doyou)) {

        				this.overwriteCheckFlg = true;
        				break;
    				}
    			}
    		}
		}

		//既存データ有り
		if (this.overwriteCheckFlg) {
			return null;
		} else {
			//休日追加処理
			return doInsert();
		}
	}


	/**
	 * 休日追加処理
	 * @return Class
	 * @throws ParseException
	 */
	public Class<?> doInsert() throws ParseException {

		//日付指定
		if (this.daySetting) {

			if(this.siftAddItems != null && this.siftAddItems.size() != 0){
				for(int i = this.siftAddIndex ; i < this.siftAddItems.size() ; i++){
					this.siftAddItems.get(siftAddIndex).setHoliDayFlg(true);
					this.siftAddItems.get(siftAddIndex).setWorkDayFlg(true);
					this.siftAddItems.get(siftAddIndex).setWeekDayFlg(false);
					this.siftAddIndex++;
				}

				for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddItems) {

					//日付指定のレコードがあれば削除
					this.hmma090B10Logic.deleteAssignDateByHuhUserIdHuhDay(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), haUserHolidayTimeDto.getHuhDay());

					//対象日付が特定曜日設定に含まれていれば、特定曜日設定の期間から対象日付を外す
					this.hmma090B10Logic.breakOffHaUserHolidayTime(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), haUserHolidayTimeDto.getHuhDay(), this.getHansokuUserDto().getHaUserId());

					//登録
					this.hmma090B10Logic.insertHaUserHolidayTime(haUserHolidayTimeDto);
				}
			} else {
				throw new SRuntimeException("Eapp1962");
			}

		//特定曜日設定
		} else {

			if(this.siftAddSpecificItems != null && this.siftAddSpecificItems.size() != 0){

				for(int i = this.siftAddSpecificIndex ; i < this.siftAddSpecificItems.size() ; i++){
					this.siftAddSpecificItems.get(siftAddSpecificIndex).setWeekDayFlg(true);
					this.siftAddSpecificIndex++;
				}
				this.siftAddSpecificIndex = 0;
				for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddSpecificItems) {

					//特定曜日設定の期間に掛かるシフトデータを取消す
					this.hmma090B10Logic.breakOffSpecificHaUserHolidayTime(this.companyCd, this.officeCd, haUserHolidayTimeDto.getStaffId(), this.nowDate, this.startDate, this.endDate,
						this.maisyu, this.dai1, this.dai2, this.dai3, this.dai4, this.dai5,
						this.nichiyou, this.getsuyou, this.kayou, this.suiyou, this.mokuyou, this.kinyou, this.doyou, this.getHansokuUserDto().getHaUserId());

					//登録
					List<HaUserHolidayTimeDto> recList = this.getHolidayWeekDayDto(haUserHolidayTimeDto);
					for (HaUserHolidayTimeDto rec : recList) {
						this.hmma090B10Logic.insertHaUserHolidayTime(rec);
					}
				}
			} else {
				throw new SRuntimeException("Eapp1962");
			}
		}

		this.shiftTableRowIndex = 0;
		this.staffCellIndex= 0;
		this.holidayAddFlg = false;
		this.shiftTableRowIndex = 0;
		this.staffCellIndex = 0;
		siftAddSpecificIndex = 0;

		//リストクリア
		if (this.siftAddItems != null) {
			this.siftAddItems.clear();
			this.siftAddItems = null;
		}
		if (this.siftAddSpecificItems != null) {
			this.siftAddSpecificItems.clear();
			this.siftAddSpecificItems = null;
		}
		//シフトの選択チェックをクリア
        for(int iRow = this.shiftTableRowIndex ; iRow < this.shiftTableRowItems.size() ; iRow++){
			for(int iCell = this.staffCellIndex ; iCell < this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.size() ; iCell++){
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg1(false);
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg2(false);
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg3(false);
		        this.shiftTableRowItems.get(this.shiftTableRowIndex).daySetItems.get(daySetIndex).staffCellItems.get(this.staffCellIndex).setCheckBoxFlg4(false);
			}
        }

		this.returnOK = true;

		//マスタメンテ - スタッフ休日設定画面に遷移
		return Hmma09087Page.class;
	}

	/**
	 * 休日追加・曜日指定の登録レコードを取得する
	 * @return 店員休日時間登録用のDTOリスト
	 * @throws ParseException
	 */
	private List<HaUserHolidayTimeDto> getHolidayWeekDayDto(HaUserHolidayTimeDto haUserHolidayTimeDto) throws ParseException {
		List<HaUserHolidayTimeDto> rtnList = new ArrayList<HaUserHolidayTimeDto>();
		if (this.nichiyou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("1", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.getsuyou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("2", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.kayou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("3", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.suiyou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("4", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.mokuyou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("5", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.kinyou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("6", haUserHolidayTimeDto.getStaffId()));
		}
		if (this.doyou) {
			rtnList.addAll(this.getHolidayWeekDayDtoOneWeek("7", haUserHolidayTimeDto.getStaffId()));
		}

		this.siftAddSpecificIndex++;
		return rtnList;
	}

	/**
	 * 休日追加・曜日指定の登録レコードを取得する
	 * @param weekDayCd 対象週コード
	 * @return 店員休日時間登録用のDTO
	 * @throws ParseException
	 */
	private List<HaUserHolidayTimeDto> getHolidayWeekDayDtoOneWeek(String weekDayCd, String huhUserId) throws ParseException {

		List<HaUserHolidayTimeDto> haUserHolidayTimeDtoList = new ArrayList<HaUserHolidayTimeDto>();

//		Calendar cal = Calendar.getInstance();
//		cal.set(Calendar.HOUR_OF_DAY, 0);
//		cal.set(Calendar.MINUTE, 0);
//		cal.set(Calendar.SECOND, 0);
//		cal.set(Calendar.MILLISECOND, 0);
//		Timestamp nowTime = new Timestamp(cal.getTimeInMillis());

		HaUserHolidayTimeDto rtn = new HaUserHolidayTimeDto();
		rtn.setCompanyCd(this.companyCd);
		rtn.setHuhOfficeCd(this.officeCd);
		rtn.setHuhUserId(this.siftAddSpecificItems.get(this.siftAddSpecificIndex).getHuhUserId());
		rtn.setHuhHolidayFlg(true);
		rtn.setHuhDayWeekFlg(false);
		rtn.setHuhDay(this.startDate);
		if (this.dai1 || this.dai2 || this.dai3 || this.dai4 || this.dai5) {
			rtn.setHuhEveryWeekFlg(false);
		} else {
			rtn.setHuhEveryWeekFlg(true);
		}
		rtn.setHuhFirstWeekFlg(this.dai1);
		rtn.setHuhSecondWeekFlg(this.dai2);
		rtn.setHuhThirdWeekFlg(this.dai3);
		rtn.setHuhFourthWeekFlg(this.dai4);
		rtn.setHuhFifthWeekFlg(this.dai5);
		rtn.setHuhWeekCd(weekDayCd);
		rtn.setHuhWorkStartTime(null);
		rtn.setHuhWorkEndTime(null);
		rtn.setHuhReservationImpossibleFirstFlg(false);
		rtn.setHuhReservationImpossibleFirstStartTime(null);
		rtn.setHuhReservationImpossibleFirstEndTime(null);
		rtn.setHuhReservationImpossibleSecondFlg(false);
		rtn.setHuhReservationImpossibleSecondStartTime(null);
		rtn.setHuhReservationImpossibleSecondEndTime(null);
		rtn.setRegUser(this.getHansokuUserDto().getHaUserId());
		rtn.setRegDate(new Timestamp(System.currentTimeMillis()));
		rtn.setUpdUser(this.getHansokuUserDto().getHaUserId());
		rtn.setUpdDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		rtn.setSyncKbn("0");

		rtn.setWorkDayFlg(false);
		rtn.setWeekDayFlg(true);
		rtn.setHoliDayFlg(true);

		if(null != this.endDate) {
			rtn.setHuhEndDay(this.endDate);
		} else {
			rtn.setHuhEndDay(null);
		}

		//毎週
		if (rtn.getHuhEveryWeekFlg()) {

			// huh_dayを最初にスケジュールが発生する日付に矯正する。
			Timestamp startTs = this.hmma090B10Logic.getFirstActiveDate(
					rtn.getHuhDay(),
					rtn.getHuhEndDay(),
					rtn.getHuhEveryWeekFlg(),
					rtn.getHuhFirstWeekFlg(),
					rtn.getHuhSecondWeekFlg(),
					rtn.getHuhThirdWeekFlg(),
					rtn.getHuhFourthWeekFlg(),
					rtn.getHuhFifthWeekFlg(),
					Integer.parseInt(rtn.getHuhWeekCd())
					);
			// 有効な日付が１件も存在しない場合は登録しない。
			if (startTs != null) {
				rtn.setHuhDay(startTs);
				rtn.setHuhEndDay(GrDate.getPrevWeekDay(rtn.getHuhEndDay(), Integer.parseInt(weekDayCd)));
				haUserHolidayTimeDtoList.add(rtn);
			}

		} else {
		//第1-第6週

			//1レコードで登録すると、上書き処理が複雑になるため、今回は1レコードで登録せず、第○ごとにレコード登録することにした
			HaUserHolidayTimeDto haUserHolidayTimeDto = null;
			//第1週
			if (rtn.getHuhFirstWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B10Logic.weekeveryDto(rtn, true, false, false, false, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第2週
			if (rtn.getHuhSecondWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B10Logic.weekeveryDto(rtn, false, true, false, false, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第3週
			if (rtn.getHuhThirdWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B10Logic.weekeveryDto(rtn, false, false, true, false, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第4週
			if (rtn.getHuhFourthWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B10Logic.weekeveryDto(rtn, false, false, false, true, false);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}
			//第5週
			if (rtn.getHuhFifthWeekFlg()) {
				haUserHolidayTimeDto = this.hmma090B10Logic.weekeveryDto(rtn, false, false, false, false, true);
				if (haUserHolidayTimeDto != null) {
					haUserHolidayTimeDtoList.add(haUserHolidayTimeDto);
				}
			}

		}

		return haUserHolidayTimeDtoList;
	}

//	/**
//	 * 引数rtnのcloneに引数dai1-dai6を設定して返す
//	 *
//	 * @param rtn
//	 * @param dai1
//	 * @param dai2
//	 * @param dai3
//	 * @param dai4
//	 * @param dai5
//	 * @param dai6
//	 * @return
//	 */
//	private HaUserHolidayTimeDto weekeveryDto(HaUserHolidayTimeDto rtn, boolean dai1, boolean dai2, boolean dai3, boolean dai4, boolean dai5) {
//
//		HaUserHolidayTimeDto haUserHolidayTimeDto = null;
//
//		// huh_dayを最初にスケジュールが発生する日付に矯正する。
//		Timestamp startTs = this.hmma090B10Logic.getFirstActiveDate(
//				rtn.getHuhDay(),
//				rtn.getHuhEndDay(),
//				false,
//				dai1,
//				dai2,
//				dai3,
//				dai4,
//				dai5,
//				Integer.parseInt(rtn.getHuhWeekCd())
//				);
//		if (startTs != null) {
//			haUserHolidayTimeDto = rtn.clone();
//			haUserHolidayTimeDto.setHuhFirstWeekFlg(dai1);
//			haUserHolidayTimeDto.setHuhSecondWeekFlg(dai2);
//			haUserHolidayTimeDto.setHuhThirdWeekFlg(dai3);
//			haUserHolidayTimeDto.setHuhFourthWeekFlg(dai4);
//			haUserHolidayTimeDto.setHuhFifthWeekFlg(dai5);
//			haUserHolidayTimeDto.setHuhDay(startTs);
//
//			boolean[] weekFlg = new boolean[6];
//			weekFlg[0] = false;
//			weekFlg[1] = dai1;
//			weekFlg[2] = dai2;
//			weekFlg[3] = dai3;
//			weekFlg[4] = dai4;
//			weekFlg[5] = dai5;
//
//			haUserHolidayTimeDto.setHuhEndDay(GrDate.getPrevWeekDay(rtn.getHuhEndDay(), Integer.parseInt(rtn.getHuhWeekCd()), weekFlg));
//		}
//
//		return haUserHolidayTimeDto;
//	}

	/**
	 * シフト管理画面遷移
	 * @return
	 */
	public Class<?> doHmma09086() {

		this.returnOK = false;
		return Hmma09087Page.class;
	}

	/**
	 * 設定期間をチェックする
	 * @return
	 */
	private boolean checkMonthTerm() {
		if(null == this.startDate) return false;

		// 開始日付が過去日付の場合
		if (GrDate.checkTime(GrDate.rdownTimestamp(nowDate, "HOUR"), this.startDate)) {
			return false;
		}

		if(null != this.endDate) {

			// 終了日が開始日より過去の場合は、エラー
			if (GrDate.checkTime(this.startDate, this.endDate)) {
				return false;
			}

			//開始日と終了日が同じ
			if (this.startDate.compareTo(this.endDate) == 0) {
				return false;
			}
		} else return false; // 終了日付が未設定の場合はエラー

		return true;
	}

	/**
	 * 曜日チェックボックスに1つでもチェックが入っているかチェックする
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekDaySokan() {

		if (this.getsuyou) {
			return true;
		}
		if (this.kayou) {
			return true;
		}
		if (this.suiyou) {
			return true;
		}
		if (this.mokuyou) {
			return true;
		}
		if (this.kinyou) {
			return true;
		}
		if (this.doyou) {
			return true;
		}
		if (this.nichiyou) {
			return true;
		}
		return false;
	}

	/**
	 * 週チェックボックスに1つでもチェックが入っているかチェックする
	 * @return true:OK,false:NG
	 */
	private boolean checkWeekSokan() {

		if (this.maisyu) {
			return true;
		}
		if (this.dai1) {
			return true;
		}
		if (this.dai2) {
			return true;
		}
		if (this.dai3) {
			return true;
		}
		if (this.dai4) {
			return true;
		}
		if (this.dai5) {
			return true;
		}
		return false;
	}

	/**
	 * 削除
	 */
	public Class doDelete() {

		this.siftAddItems.remove(this.siftAddIndex);

		return null;
	}

	/**
	 * 特定曜日設定用スタッフリストの削除ボタン押下
	 * @return
	 */
	public Class<?> doDeleteSpecific() {

        this.siftAddSpecificItems.remove(this.siftAddSpecificIndex);

		return null;
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 日付指定用
	 *
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B10Form:siftAddItems:" + this.siftAddIndex + ":doDelete');";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 特定曜日指定用
	 *
	 * @return
	 */
	public String getdoDeleteSpecificLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090B10Form:siftAddSpecificItems:" + this.siftAddSpecificIndex + ":doDeleteSpecific');";
	}

	/**
	 * 設定方法（日付指定 or 特定曜日設定）の変更
	 *
	 * @return
	 */
	public Class<?> doChangeHuhDayWeekFlg() {

		//日付設定
		if (this.daySetting) {

			this.sortType090B10 = SORT_DATE_ASC;
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		} else {
		//特定曜日設定

			//休日スタッフ一覧に表示するスタッフのリストを作成（同じスタッフは名寄せ）
			if (this.siftAddItems != null && this.siftAddSpecificItems == null) {
				this.siftAddSpecificItems = new ArrayList<HaUserHolidayTimeDto>();
				for (HaUserHolidayTimeDto haUserHolidayTimeDto : this.siftAddItems) {
					boolean existsFlg = false;

					for (HaUserHolidayTimeDto specificDto : this.siftAddSpecificItems) {
						if (haUserHolidayTimeDto.getStaffId().equals(specificDto.getStaffId())) {
							existsFlg = true;
							break;
						}
					}
					if (!existsFlg) {
						this.siftAddSpecificItems.add(haUserHolidayTimeDto);
					}
				}
			}

			this.sortType090B10 = SORT_STAFF_ASC;
			Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
		}

		return null;
	}

	/**
	 * 日付 ソートボタン処理
	 * @return
	 */
	public Class<?> doLiveMembersSort() throws Exception {


		if (SORT_DATE_ASC.equals(this.sortType090B10)) {

		} else {

		}

		return null;
	}

/*----------------------------------------------*/
/* プロパティ */
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 日付ソートボタン処理
	 * @return
	 */
	public Class doDateSort() throws Exception {

		this.sortType090B10 = true == SORT_DATE_ASC.equals( this.sortType090B10 ) ? SORT_DATE_DESC : SORT_DATE_ASC;

		if (SORT_DATE_ASC.equals( this.sortType090B10 )) {
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.ASC));
		} else {
			Collections.sort(this.siftAddItems, new StaffShiftDateComparator(StaffShiftDateComparator.SortOrder.DESC));
		}

		return null;
	}

	/**
	 * 日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDateSortAscStyle(){

		return true == SORT_DATE_ASC.equals( this.sortType090B10 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getDateSortDescStyle(){

		return true == SORT_DATE_DESC.equals( this.sortType090B10 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソートボタン処理
	 * @return
	 */
	public Class doStaffSort() throws Exception {

		this.sortType090B10 = true == SORT_STAFF_ASC.equals( this.sortType090B10 ) ? SORT_STAFF_DESC : SORT_STAFF_ASC;

		//日付設定
		if (this.daySetting) {
    		if (SORT_STAFF_ASC.equals( this.sortType090B10 )) {
    			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
    		} else {
    			Collections.sort(this.siftAddItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.DESC));
    		}
		} else {
		//特定曜日設定
    		if (SORT_STAFF_ASC.equals( this.sortType090B10 )) {
    			Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.ASC));
    		} else {
    			Collections.sort(this.siftAddSpecificItems, new StaffShiftNameComparator(StaffShiftNameComparator.SortOrder.DESC));
    		}
		}

		return null;
	}

	/**
	 * スタッフ名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortAscStyle(){

		return true == SORT_STAFF_ASC.equals( this.sortType090B10 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * スタッフ名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getStaffSortDescStyle(){

		return true == SORT_STAFF_DESC.equals( this.sortType090B10 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 日付指定用
	 *
	 * @return　cssのクラス名
	 */
	public String getsiftSpecificAddrowStyleClass() {
		return (this.siftAddSpecificIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 日付指定用
	 *
	 * @return　cssのクラス名
	 */
	public String getsiftAddrowStyleClass() {
		return (this.siftAddIndex + 1) % 2 == 0 ? "" : HmConst.CLASS_TABLE_ALT;
	}

	/**
	 * 日付の曜日
	 * @return
	 */
	public String gethuhDayWeek() {
		return GrDate.getDayOfWeek(this.siftAddItems.get(this.siftAddIndex).getHuhDay());
	}
}
