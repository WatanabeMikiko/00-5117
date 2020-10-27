/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma053;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ShiftInfoDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * シフト管理
 * @author shimajiri
 *
 */
public class Hmma05301Page extends Hmma053Page{

	/*----------------------------------------------*/
	/*-画面メンバ									*/
	/*----------------------------------------------*/
	/**
	 * 販促ユーザindex
	 */
	@PageScope
	public int haUserIndex;

	/**
	 * 販促ユーザリスト
	 */
	@PageScope
	public List<HansokuUserDto> haUserItems;

	/**
	 * 販促ユーザ
	 */
	@PageScope
	public String haUserName;

	/**
	 * 販促ユーザ
	 */
	@PageScope
	public String haUserId;

	/**
	 * シフトindex
	 */
	public int shiftIndex;

	/**
	 * シフトリスト
	 */
	@PageScope
	public List<ShiftInfoDto> shiftItems;

	/**
	 * シフトの日付
	 */
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date shiftDate;
	/**
	 * シフト曜日
	 */
	public String shiftWeek; 
	/**
	 * 一日の全ユーザのシフトindex
	 */
	public int userShiftIndex;

	/**
	 * 一日の全ユーザのシフトリスト
	 */
	@PageScope
	public List<ShiftInfoDto> userShiftItems;

	/**
	 * シフト名
	 */
	public String shiftName;

	/**
	 * 備考
	 */
	public String siNote;

	/**
	 * 休日区分コード
	 */
	public String siHolidayKbn;

	/**
	 * 月初日（シフトの取得に使用）
	 */
	@SubapplicationScope
	public String monthHeadDay;
	/*---------------------------------------*/
	/*-ダイアログ(登録・変更)				-*/
	/*---------------------------------------*/
	/**
	 * 出勤区分リスト
	 */
	@PageScope
	public List<FormListDto>attendanceItems;

	/**
	 * 出勤区分
	 */
	public String attendance;

	/**
	 * 販促ユーザindex
	 */
	@PageScope
	public int haUserChkIndex;

	/**
	 * 販促ユーザリスト
	 */
	@PageScope
	public List<AttendanceHaUserDto> haUserChkItems;

	/**
	 * 販促ユーザ
	 */
	@PageScope
	public String haUserChkName;

	/**
	 * 販促ユーザ
	 */
	@PageScope
	public String haUserChkId;
	/**
	 * 選択ユーザフラグ
	 */
	@PageScope
	public boolean haUserChk;

	/**
	 * 改行タグ
	 */
	@PageScope
	public String tags;

	public String shiftNote;
	/*----------------------------------------------*/
	/* 管理者権限									*/
	/*----------------------------------------------*/
	/**
	 * 管理者権限の有無でボタン&ダイアログの表示・非表示
	 */
	public boolean btnFlg;
	/*----------------------------------------------*/
	/* ajaxパラメータ								*/
	/*----------------------------------------------*/
	/**
	 * 休日区分
	 */
	public String selectAttendance;
	/**
	 * 備考
	 */
	public String noteParram;
	/**
	 * 日付
	 */
	public String dateParram;
	/**
	 * 販促ユーザ
	 */
	public String haUserIdParram;
	/*----------------------------------------------*/
	/* 全消去用パラメータ							*/
	/*----------------------------------------------*/
	/**
	 * 全消去フラグ
	 */
	@PageScope
	public boolean delFlg;
	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 * @author shimajiri
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma053_hmma05301";

	/*----------------------------------------------*/
	/* ロジック										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri
	 */
	@PageScope
	public Hmma05301Logic hmma05301Logic;

	/*----------------------------------------------*/
	/*-メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 初期処理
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
		// 月初日nullなら今月の月初日入力
		if(this.monthHeadDay == null){
			this.monthHeadDay = GrDate.getSysDateTimeStr("yyyy/MM/01");
		}
		// 販促ユーザリスト取得
		this.haUserItems = this.hmma05301Logic.getHansokuUserList(this);
		// 販促ユーザリスト（ダイアログ用）取得
		this.haUserChkItems = this.hmma05301Logic.getAttendanceHansokuUserList(this);
		int cnt = 1;
		for( AttendanceHaUserDto dto : haUserChkItems ) {

			if( cnt == 3 ) {

				dto.setTags( "<br/>" );

				cnt = 1;
			} else {
				cnt++;
			}
		}
		// シフトリスト取得
		this.shiftItems = this.hmma05301Logic.getShift(this);
		// 出勤区分リスト取得
		this.attendanceItems = 
			this.hmmaCommonLogic.hmCommonLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_HOLIDAY_KBN);
		this.attendanceItems.add( 0 , new FormListDto("出勤","0") );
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
		//権限設定
		this.setAuthority();
		return null;
	}
	/**
	 * 権限設定
	 * @author shimajiri
	 */
	public void setAuthority(){
		// 管理者権限で表示変更
		this.btnFlg = false;
		if( HmConst.USER_ROLE_ADMIN.equals( this.getHansokuUserDto().getRoleKbn() ) ) {
			this.btnFlg = true;
		}
	}

	/**
	 * 前月
	 * @author shimajiri
	 * @return
	 */
	public Class doPriv() throws Exception{
		// ひと月マイナス
		Date day = GrDate.addMonth(GrDate.strToDate2(this.monthHeadDay), -1);
		this.monthHeadDay = GrDate.dateToStr(day, "yyyy/MM/dd");
		// シフトリスト取得
		this.shiftItems = this.hmma05301Logic.getShift(this);
		return null;
	}

	/**
	 * 当月
	 * @author shimajiri
	 * @return
	 */
	public Class doNow() throws Exception{
		this.monthHeadDay = GrDate.getSysDateTimeStr("yyyy/MM/01");
		// シフトリスト取得
		this.shiftItems = this.hmma05301Logic.getShift(this);
		return null;
	}

	/**
	 * 次月
	 * @author shimajiri
	 * @return
	 */
	public Class doNext() throws Exception{
		// ひと月プラス
		Date day = GrDate.addMonth(GrDate.strToDate2(this.monthHeadDay), 1);
		this.monthHeadDay = GrDate.dateToStr(day, "yyyy/MM/dd");
		// シフトリスト取得
		this.shiftItems = this.hmma05301Logic.getShift(this);
		return null;
	}
	/**
	 * ajax更新
	 * @author shimajiri
	 * @return
	 */
	public Class ajaxShiftUpdate()throws Exception{
		// ajax更新メソッド
		this.hmma05301Logic.updateAjaxAllShift(this, haUserIdParram, selectAttendance, dateParram, noteParram);

		return null;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/
	/**
	 * Topに戻る
	 * @author shimajiri
	 */
	public Class doHmma05300(){
		return Hmma05300Page.class;
	}
	/**
	 * 休日設定に遷移
	 * @author shimajiri
	 */
	public Class doHmma05303(){
		return Hmma05303Page.class;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * tdのonclickイベント（管理者のみダイアログ表示:一般は何も表示しない）
	 * @author shimajiri
	 */
	public String getuserShiftrowOnclick(){
		// 日付を文字列変換
		Date date = this.shiftItems.get(this.shiftIndex).getShiftDate();
		String day = GrDate.dateToStr(date, "yyyy/MM/dd");

		return 
		"userShiftClick('" + day + "','" + 
		this.shiftIndex + "','" + 
		this.userShiftIndex + "' ,'" + 
		this.haUserItems.get(this.userShiftIndex).getHaUserName() + "','" + 
		this.haUserItems.get( this.userShiftIndex ).getHaUserId()+"' );";
	}
	/**
	 * 土曜日・日曜日は文字色変え
	 * @author shimajiri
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
	/**
	 * 管理者権限の有無でボタン表示・非表示切り替え
	 * @author shimajiri
	 * @return
	 */
	public String getdoBtnsTableStyle(){
		return this.btnFlg ? "display:inline;":"display:none;";
	}
	/**
	 * 日付クリック時イベント
	 * @author shimajiri
	 * @return
	 */
	public String getshiftDaterowOnclick(){
		// 日付を文字列変換
		Date date = this.shiftItems.get(this.shiftIndex).getShiftDate();
		String day = GrDate.dateToStr(date, "yyyy/MM/dd");

		return "userDateShiftClick('" + day + "','" + this.shiftIndex + "','" + this.haUserChkItems.size() + "');";
	}
	/**
	 * 販促ユーザの横、日付の上クリック時イベント
	 * @author shimajiri
	 * @return
	 */
	public String getallDateHaUserOnclick(){
		Date date = this.shiftItems.get(0).getShiftDate();
		return 
		"userAllShiftClick('" + 
		GrDate.dateToStr(date, "yyyy/MM/01") + "','" + 
		GrDate.dateToStr(date, "yyyy/MM/02") + "','" + 
		this.shiftItems.size() + "','" + 
		this.haUserChkItems.size() + "');";
	}
	/**
	 * 販促ユーザ名クリック時イベント
	 * @author shimajiri
	 * @return
	 */
	public String gethaUserrowOnclick(){
		Date date = this.shiftItems.get(0).getShiftDate();
		return 
		"userHaUserIdShiftClick('" +
		GrDate.dateToStr(date, "yyyy/MM/01") + "','" + 
		GrDate.dateToStr(date, "yyyy/MM/02") + "','" + 
		this.shiftItems.size() + "','" + 
		this.haUserIndex + "','" + 
		this.haUserItems.get(this.haUserIndex ).getHaUserName() + "','" + 
		this.haUserItems.get( this.haUserIndex ).getHaUserId()+"' );";
	}
	/**
	 * 管理者権限で文字の表示・非表示切り替え
	 * @author shimajiri
	 * @return
	 */
	public String getAllInsStyle(){
		return this.btnFlg ? "display:inline;":"display:none;";
	}
	
	/**
	 * 全員選択チェック
	 * @author shimajiri;2010/08/25
	 * @return
	 */
	public String getAllUserCheckOnclick(){
		return "allHaUserCheck('" + this.haUserChkItems.size() + "')";
	}
	
	/**
	 * 全員選択チェック外し
	 * @author shimajiri;2010/08/26
	 * @return
	 */
	public String gethaUserChkOnclick(){
		return "allUserAnCheck('" + this.haUserChkIndex + "')";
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
