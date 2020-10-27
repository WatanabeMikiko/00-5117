/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.ShiftInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 勤怠管理　topページ
 * @author shimajiri
 *
 */
public class Hmma05300Page extends Hmma053Page{

	/*----------------------------------------------*/
	/*-画面メンバ									*/
	/*----------------------------------------------*/
	/**
	 * 出退勤ステータス（出勤or退勤）
	 */
	@PageScope
	public String asStatus;

	/**
	 * 勤務状況（休憩中or勤務中）
	 */
	@PageScope
	public String asWorkingStatus;

	/**
	 * 個人のシフト表
	 */
	@PageScope
	public List<ShiftInfoDto> shiftItems;

	/**
	 * シフト表インデックス
	 */
	public int shiftIndex;

	/**
	 * シフト
	 */
	public String shiftKbn;

	/**
	 * シフト日付
	 */
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date shiftDate;

	/**
	 * シフト曜日
	 */
	public String shiftWeek;

	/**
	 * シフト備考
	 */
	public String siNote;

	/**
	 * 販促ユーザ名
	 */
	@PageScope
	public String haUserName;
	/**
	 * 月初日（シフトの取得に使用）
	 */
	@SubapplicationScope
	public String monthHeadDay;
	/**
	 * 出退勤時間
	 */
	public String drTime;
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma053_hmma05300";

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	@PageScope
	public Hmma05300Logic hmma05300Logic;

	/*----------------------------------------------*/
	/*-メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期化処理
	 * @author shimajiri
	 * @return
	 */
	public Class initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 月初日
		if(this.monthHeadDay == null)	this.monthHeadDay = GrDate.getSysDateTimeStr("yyyy/MM/01");
		// シフトリスト
		this.shiftItems = this.hmma05300Logic.getShift(this);
		// 販促ユーザ名
		this.haUserName = this.getHansokuUserDto().getHaUserName();

		return null;

	}

	/**
	 * 描画前処理
	 * @author shimajiri
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();
//		//権限設定
//		this.setAuthority();
		// 勤務状況（休憩中or勤務中）
		this.asWorkingStatus = this.hmma05300Logic.getAsWorkingStatus(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		// 出退勤ステータス（出勤or退勤）
		this.asStatus = this.hmma05300Logic.getAsStatus(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
		// 時間(出勤時間or退勤時間)
		DailyReportDto dailyReportDto = new DailyReportDto();
		dailyReportDto = this.hmma05300Logic.getDailyReportDto(this);
		if(dailyReportDto != null){
			// 出勤時間
			if(this.asStatus.equals(this.hmma05300Logic.getStatusWork())){
				this.drTime = GrDate.timeToStr(dailyReportDto.getDrAttendanceTime(),"HH:mm");
			}
			// 退勤時間
			if(this.asStatus.equals(this.hmma05300Logic.getStatusNotWork())){
				this.drTime = GrDate.timeToStr(dailyReportDto.getDrGoHomeTime(),"HH:mm");
			}
		}else{
			// DB登録なし
			this.drTime = "";
		}
		return null;
	}

	/**
	 * 勤務中・休憩中の切り替え
	 * @author shimajiri
	 * @return
	 */
	public Class doBreakTime() throws Exception{
		// 更新
		this.hmma05300Logic.updateWorkingStatus(this);
		// シフト取得
		this.shiftItems = this.hmma05300Logic.getShift(this);
		return null;
	}

	/**
	 * 出勤・退勤切り替え
	 * @author shimajiri
	 * @return
	 */
	public Class doAttendance() throws Exception{
		this.hmma05300Logic.updateStatus(this);
		this.shiftItems = this.hmma05300Logic.getShift(this);
		return null;
	}
	/**
	 * 次月
	 * @author shimajiri
	 * @return
	 * @throws Exception
	 */
	public Class doNext() throws Exception{
		Date day = GrDate.addMonth(GrDate.strToDate2(this.monthHeadDay), 1);
		this.monthHeadDay = GrDate.dateToStr(day, "yyyy/MM/dd");
		this.shiftItems = this.hmma05300Logic.getShift(this);
		return null;
	}
	/**
	 * 当月
	 * @author shimajiri
	 * @return
	 * @throws Exception
	 */
	public Class doNow() throws Exception{
		this.monthHeadDay = GrDate.getSysDateTimeStr("yyyy/MM/01");
		this.shiftItems = this.hmma05300Logic.getShift(this);
		return null;
	}
	/**
	 * 前月
	 * @author shimajiri
	 * @return
	 * @throws Exception
	 */
	public Class doPriv() throws Exception{
		Date day = GrDate.addMonth(GrDate.strToDate2(this.monthHeadDay), -1);
		this.monthHeadDay = GrDate.dateToStr(day, "yyyy/MM/dd");
		this.shiftItems = this.hmma05300Logic.getShift(this);
		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * シフト表
	 * @author shimajiri
	 * @return
	 */
	public Class doHmma05301() {

		return Hmma05301Page.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * ボタン表示
	 * @author shimajiri
	 * @return
	 */
	public String getdoAttendanceValue(){
		return 
		this.asStatus.equals(this.hmma05300Logic.getStatusWork()) ?
				this.hmma05300Logic.getStatusNotWork():this.hmma05300Logic.getStatusWork();
	}
	/**
	 * ボタン表示
	 * @author shimajiri
	 * @return
	 */
	public String getdoBreakTimeValue(){
		return this.asWorkingStatus.equals(this.hmma05300Logic.getWorkingStatusOnSeat()) ?
				this.hmma05300Logic.getWorkingStatusLeaveSeat() : this.hmma05300Logic.getWorkingStatusOnSeat() ;
	}
	/**
	 * tdのOnMouseOverイベント
	 * @author shimajiri
	 * @return
	 */
	public String getshiKbnrowOnmouseover(){
		return "popup(this, 'comment' ," + this.shiftIndex + ")";
	}
	/**
	 * tdのOnMouseOutイベント
	 * @author shimajiri
	 * @return
	 */
	public String getshiKbnrowOnmouseout(){
		return "popdown('comment')";
	}
	/**
	 * 土曜日・日曜日は文字色変え
	 * 偶数行・奇数行の色変え
	 * @author shimajiri
	 * @return
	 */
	public String getshiftrowStyleClass(){
		// 日付を文字列変換
		Date date = this.shiftItems.get(this.shiftIndex).getShiftDate();
		String week = GrDate.getDayOfWeekNumber(date);
		// 日曜日
		if(week.equals("1")){
			return HmConst.CLASS_SUNDAY;
		}
		// 土曜日
		if(week.equals("7")){
			return HmConst.CLASS_SATURDAY;
		}
		// 平日
		return (this.shiftIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN :HmConst.CLASS_ODD;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
