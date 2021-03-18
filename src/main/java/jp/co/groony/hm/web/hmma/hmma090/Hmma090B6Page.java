package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ShiftColorMapDto;
import jp.co.groony.hm.dto.ShiftPatternDto;

/**
 * シフトパターン登録
 *
 * @author ube
 */
public class Hmma090B6Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 定数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090B6";

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * シフトパターンコード
	 */
	@PageScope
	@Required(target = "doUpdate")
	public Integer shift_pattern_cd;

	/**
	 * 名称
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String shift_pattern_nm;

	/**
	 * 色
	 */
	@PageScope
	@Required(target = "doUpdate")
	public Integer color_map_cd;

	/**
	 * 並び順
	 */
	@PageScope
	@Required(target = "doUpdate")
	@LongRange(minimum = 0, maximum = 999, target = "doUpdate")
	public Integer disp_order;

	/**
	 * 出勤時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@Required(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp work_start_time;

	/**
	 * 退勤時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@Required(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp work_end_time;

	/**
	 * 休憩開始時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp rest_start_time;

	/**
	 * 休憩終了時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp rest_end_time;

	/**
	 * 折衝・その他開始時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp other_start_time;

	/**
	 * 折衝・その他終了時刻
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp other_end_time;

	/**
	 * 予約不可開始時刻１
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp impossible_first_start_time;

	/**
	 * 予約不可終了時刻１
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp impossible_first_end_time;

	/**
	 * 予約不可開始時刻２
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp impossible_second_start_time;

	/**
	 * 予約不可終了時刻２
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp impossible_second_end_time;


	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * カラーコード値
	 */
	@PageScope
	public String codeValue;

	/**
	 * 色名称
	 */
	@PageScope
	public String shift_color_nm;

	/**
	 * 色スタイル
	 */
	@PageScope
	public String shiftColorStyle;
	/**
	 * 色マップ
	 */
	@PageScope
	public List<ShiftColorMapDto> color_map_cdItems;

	/**
	 * rest start time 2
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp rest_start_time2;

	/**
	 *  rest end time 2
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp rest_end_time2;

	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp rest_start_time3;

	/**
	 * rest start time 3
	 */
	@PageScope
	@LongRange(target = "doUpdate")
	@TimestampConverter(pattern="HH:mm", target = "doUpdate")
	public Timestamp rest_end_time3;

	/**
	 * difference time in rest
	 */
	@PageScope
	public Integer breakTime;

	/**
	 * difference time in rest2
	 */
	@PageScope
	public Integer breakTime2;

	/**
	 * difference time in rest3
	 */
	@PageScope
	public Integer breakTime3;

	/**
	 * Consider evening overtime
	 */
	@PageScope
	public boolean evening_overtime = true;

	/**
	 * Consider morning overtime
	 */
	@PageScope
	public boolean morning_overtime = true;

//	/**
//	 * Buffer overtime
//	 */
//	@PageScope
//	public Integer deemed_overTime;

	/**
	 * To differentiate shift edit and shift addition pages
	 */
	@PageScope
	public String isEditPage="true";

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	public List<FormListDto> hourList;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * シフトパターンDTO
	 */
	@PageScope
	public ShiftPatternDto targetShiftPatternDto;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090B6Logic hmma090B6Logic;


	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		// シフトパターン色マップリスト取得
		this.color_map_cdItems =hmma090B6Logic.getShiftColorMapList();

		// 値取得
		this.shift_pattern_cd = this.targetShiftPatternDto.getShift_pattern_cd();
//		this.company_cd = this.targetShiftPatternDto.getShift_pattern_cd();
		this.shift_pattern_nm = this.targetShiftPatternDto.getShift_pattern_nm();
		this.color_map_cd = this.targetShiftPatternDto.getColor_map_cd();
		this.disp_order = this.targetShiftPatternDto.getDisp_order();
		this.work_start_time = this.targetShiftPatternDto.getWork_start_time();
		this.work_end_time = this.targetShiftPatternDto.getWork_end_time();
		this.rest_start_time = this.targetShiftPatternDto.getRest_start_time();
		this.rest_end_time = this.targetShiftPatternDto.getRest_end_time();
		this.other_start_time = this.targetShiftPatternDto.getOther_start_time();
		this.other_end_time = this.targetShiftPatternDto.getOther_end_time();
		this.impossible_first_start_time = this.targetShiftPatternDto.getImpossible_first_start_time();
		this.impossible_first_end_time = this.targetShiftPatternDto.getImpossible_first_end_time();
		this.impossible_second_start_time = this.targetShiftPatternDto.getImpossible_second_start_time();
		this.impossible_second_end_time = this.targetShiftPatternDto.getImpossible_second_end_time();
		this.rest_end_time2 = this.targetShiftPatternDto.getRest_end_time2();
		this.rest_end_time3 = this.targetShiftPatternDto.getRest_end_time3();

		this.rest_start_time2 = this.targetShiftPatternDto.getRest_start_time2();
		this.rest_start_time3 = this.targetShiftPatternDto.getRest_start_time3();
//		this.deemed_overTime = this.targetShiftPatternDto.getBuffer_overtime();


		this.evening_overtime = this.targetShiftPatternDto.isEvening_overtime();
		this.morning_overtime = this.targetShiftPatternDto.isMorning_overtime();

		this.breakTime = this.targetShiftPatternDto.getBreak_minutes();
		this.breakTime2 =this.targetShiftPatternDto.getBreak_minutes2();
		this.breakTime3 =this.targetShiftPatternDto.getBreak_minutes3();

		//DateFormat format = new SimpleDateFormat("mm");
		//Integer.valueOf(format.format(date));

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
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
	 * 編集ボタンクリック
	 *
	 * @return
	 */
	public Class<?> doUpdate() {

		//出勤時間
		if (!this.isShiftAvailableTime(this.work_start_time, this.work_end_time)) {
			final String[] args = {"出勤時間"};
			throw new SRuntimeException("Eapp1953", args);
		}
		//予約不可時間１
		if (this.impossible_first_start_time != null || this.impossible_first_end_time != null) {
			if(!this.isAvailableTime(this.impossible_first_start_time, this.impossible_first_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1953", args);
			}
			if(!this.isWithin(this.work_start_time, this.work_end_time, this.impossible_first_start_time, this.impossible_first_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1969", args);
			}
		}
		//予約不可時間２
		if (this.impossible_second_start_time != null || this.impossible_second_end_time != null) {
			if (!this.isAvailableTime(this.impossible_second_start_time, this.impossible_second_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1953", args);
			}
			if(!this.isWithin(this.work_start_time, this.work_end_time, this.impossible_second_start_time, this.impossible_second_end_time)) {
				final String[] args = {"予約不可時間"};
				throw new SRuntimeException("Eapp1969", args);
			}
		}
		// 勤怠管理が有効な場合の処理
				if( isHaUserAttendanceEnable() ) {
					// 休憩時間
					if (this.rest_start_time != null || this.rest_end_time != null) {
						if( !this.isAvailableTime(this.rest_start_time, this.rest_end_time ) ) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.work_start_time, this.work_end_time, this.rest_start_time, this.rest_end_time)) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

					if (this.rest_start_time2 != null || this.rest_end_time2 != null) {
						if( !this.isAvailableTime(this.rest_start_time2, this.rest_end_time2 ) ) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.work_start_time, this.work_end_time, this.rest_start_time2, this.rest_end_time2)) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

					if (this.rest_start_time3 != null || this.rest_end_time3 != null) {
						if( !this.isAvailableTime(this.rest_start_time3, this.rest_end_time3 ) ) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.work_start_time, this.work_end_time, this.rest_start_time3, this.rest_end_time3)) {
							final String[] args = {"休憩時間"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

					// 折衝・その他時間
					if (this.other_start_time != null || this.other_end_time != null) {
						if( !this.isAvailableTime(this.other_start_time, this.other_end_time ) ) {
							final String[] args = {"折衝・その他"};
							throw new SRuntimeException("Eapp1953", args);
						}
						if(!this.isWithin(this.work_start_time, this.work_end_time, this.other_start_time, this.other_end_time)) {
							final String[] args = {"折衝・その他"};
							throw new SRuntimeException("Eapp1969", args);
						}
					}

			// 折衝・その他時間
			if (this.other_start_time != null || this.other_end_time != null) {
				if( !this.isAvailableTime(this.other_start_time, this.other_end_time ) ) {
					final String[] args = {"折衝・その他"};
					throw new SRuntimeException("Eapp1953", args);
				}
				if(!this.isWithin(this.work_start_time, this.work_end_time, this.other_start_time, this.other_end_time)) {
					final String[] args = {"折衝・その他"};
					throw new SRuntimeException("Eapp1969", args);
				}
			}
		}

		hmma090B6Logic.updateShiftPattern(this);

		//一覧画面に遷移
		return Hmma090B4Page.class;
	}

	/**
	 * Timestampを時に変換
	 * @param minute
	 * @return
	 */
	public static int TimestampToHour(Timestamp timestamp) {

		if (timestamp == null) {
			return 0;
		}
		long t = timestamp.getTime();
		return (int)t/(60000*60);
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
	 * Customized rendering of deemed overtime field
	 * @return
	 */
	public boolean isDeemedCustomizeShift() {
		return this.isCustomizeShift();
	}

	/**
	 * Cutomized rendering of morinig overtime fields
	 * @return
	 */
	public boolean isMorningOvertimeCustomizeShift() {
		return this.isCustomizeShift();
	}

	/**
	 * シフトカスタマイズのときにtableBackTopを表示しない。
	 * @return
	 */
	public String getShiftPatternTdStyleClass(){
		if (this.isCustomizeShift()) {
			return "";
		}
		return "tableBackTop";
	}
}
