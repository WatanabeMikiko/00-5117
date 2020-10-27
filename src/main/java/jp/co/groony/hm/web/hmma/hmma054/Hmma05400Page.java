/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma054;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.DailyReportJsonDto;
import jp.co.groony.hm.dto.DailyReportTaskJsonDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 日報
 * @author ootsubo
 *
 */
public class Hmma05400Page extends Hmma054Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 現在表示対象となっている日付情報格納セッションキー
	 */
	private static final String SELECTED_DAY_KEY = "HMMA05400_SELECTED_DAY_KEY";
	
	/**
	 * 時間入力リストNullLabel 
	 */
	private static final String TIME_INPUT_LIST_FIRST_DISP = "--";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05400Logic hmma05400Logic;
	
	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic; 
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * 日報表示対象のユーザ名
	 */
	@PageScope
	public String targetHaUserName;
	
/*----------------------------------------------*/
/* 作業タスク一覧表示項目 						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 検索項目 									*/
/*----------------------------------------------*/
	/**
	 * ユーザグループコード
	 */
	@PageScope
	public String haUserGrpCdSearch;
	
	/**
	 * ユーザグループリスト
	 */
	@PageScope
	public List<FormListDto> haUserGrpCdSearchItems;
	
	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserNameSeacrh;
	
/*----------------------------------------------*/
/* 入力項目		 								*/
/*----------------------------------------------*/
	/**
	 * 時間（hour）
	 */
	@PageScope
	@Required
	public String drtTaskTimeHourInput;
	
	/**
	 * 時間（hour）リスト
	 */
	@PageScope
	public List<FormListDto> drtTaskTimeHourInputItems;
	
	/**
	 * 時間（minute）
	 */
	@PageScope
	@Required
	public String drtTaskTimeMinuteInput;
	
	/**
	 * 時間（minute）リスト
	 */
	@PageScope
	public List<FormListDto> drtTaskTimeMinuteInputItems;
	
	/**
	 * 行動区分
	 */
	@PageScope
	public String drtActionKbnInput;
	
	/**
	 * 行動区分リスト
	 */
	@PageScope
	public List<FormListDto> drtActionKbnInputItems;
	
	/**
	 * 会う人入力区分
	 */
	@PageScope
	public String drtMeetingPersonKbnInput;
	
	/**
	 * 会う人入力区分リスト
	 */
	@PageScope
	public List<FormListDto> drtMeetingPersonKbnInputItems;
	
	/**
	 * 会う人 フリー入力ワード
	 */
	@PageScope
	public String drtMeetingPersonInput;
	
	/**
	 * 作業内容
	 */
	@PageScope
	public String drtTextInput;
	
	/**
	 * 日報タスクコード(hidden)
	 */
	@PageScope
	public BigDecimal reportTaskCd;
	
	/**
	 * タスク更新日付文字列(hidden)
	 */
	@PageScope
	public String timestampStr;
	
	/**
	 * 出勤時間
	 */
	public String drAttendanceTimeStr;

	/**
	 * 退勤時間
	 */
	public String drGoHomeTimeStr;
	
	/**
	 * 出勤時間（時）更新値
	 */
	public String drAttendanceTimeHourInputHidden;
	
	/**
	 * 出勤時間（分）更新値
	 */
	public String drAttendanceTimeMinuteInputHidden;
	
	/**
	 * 退勤時間（時）更新値
	 */
	public String drGoHomeTimeHourInputHidden;
	
	/**
	 * 退勤時間（分）更新値
	 */
	public String drGoHomeTimeMinuteInputHidden;
	
	/**
	 * 報告事項
	 */
	@PageScope
	public String drTextInput;
	
	/**
	 * フィードバック
	 */
	@PageScope
	public String drResponseInput;
	
	/**
	 * 日報更新日付文字列(hidden)
	 */
	@PageScope
	public String timestampStrDr;
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	/**
	 * 画面遷移時に表示するメッセージのID
	 */
	@SubapplicationScope
	public String messageId;
	
	/**
	 * [更新]ボタン表示フラグ
	 * false:[登録]ボタンを表示
	 * true :[更新]ボタンを表示
	 */
	@SubapplicationScope
	public boolean updateBtnDispFlg;
	
/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/
	/**
	 * カレンダーにより選択された日付
	 */
	@PageScope
	public String selectedDate;
	
	/**
	 * ユーザ名
	 */
	public String haUserNameAjaxParam;
	
	/**
	 * ユーザグループコード
	 */
	public Integer haUserGrpCdAjaxParam;
	
	// 入力データ-ここから
	/**
	 * 時間(hour)
	 */
	public String drtTaskTimeHourAjaxParam;
	
	/**
	 * 時間(minute)
	 */
	public String drtTaskTimeMinuteAjaxParam;
	
	/**
	 * 行動区分
	 */
	public String drtActionKbnAjaxParam;
	
	/**
	 * 会う人選択区分
	 */
	public String drtMeetingPersonKbnAjaxParam;
	
	/**
	 * 会う人(自由入力)
	 */
	public String drtMeetingPersonAjaxParam;
	
	/**
	 * 会う人コード(顧客コード)
	 */
	public Integer drtMeetingKokyakuCdAjaxParam;
	
	/**
	 * 作業内容
	 */
	public String drtTextAjaxParam;
	
	/**
	 * 作業コード
	 */
	public BigDecimal reportTaskCdAjaxParam;
	
	/**
	 * 日報コード
	 */
	public BigDecimal dispTargetReportCdAjaxParam;
	// 入力データ-ここまで
	
	/**
	 * 日報表示対象のユーザID
	 */
	@PageScope
	public String targetHaUserIdAjaxParam;
	
	/**
	 * 更新対象日報タスクコード
	 */
	public BigDecimal targetReportTaskCdAjaxParam;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * 日報コード(hidden)
	 */
	@PageScope
	public BigDecimal reportCd;
	
	/**
	 * ログインユーザID
	 */
	@PageScope
	public String loginUserId;
	
	/**
	 * ログインユーザ名
	 */
	@PageScope
	public String loginUserName;
	
	/**
	 * 日報表示対象のユーザID
	 */
	@PageScope
	public String targetHaUserId;
	
/*----------------------------------------------*/
/* リダイレクトスコープ							*/
/*----------------------------------------------*/
	/**
	 * カレンダーにより選択された日付
	 * 05400←→05401 リダイレクト時
	 */
	@RedirectScope
	public String selectedDate05400;
	
	/**
	 * 日報表示対象のユーザID
	 * 05400←→05401 リダイレクト時
	 */
	@RedirectScope
	public String targetHaUserId05400;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// メッセージ表示
		if( false == GrStr.isBlank( this.messageId ) ) {
			FacesMessageUtil.addInfoMessage( this.messageId );
		}
		
		// 各初期値等設定
		this.settingInitData();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		// 画面に表示する情報を取得
		this.settingDispData();
		
		return null;
	}
	
	/**
	 * 各初期値等設定
	 *
	 */
	private void settingInitData() {
		
		// ログインユーザID
		this.loginUserId =
			this.getHansokuUserDto().getHaUserId();
		// ログインユーザ名
		this.loginUserName = 
			this.getHansokuUserDto().getHaUserName();
		// 日報表示対象のユーザID
		if( false == GrStr.isBlank( this.targetHaUserId05400 ) ) {
			this.targetHaUserId = this.targetHaUserId05400;
		} else {
			this.targetHaUserId = 
				this.getHansokuUserDto().getHaUserId();
		}
		// 日報表示対象のユーザ名
		HansokuUserDto hansokuUserDto = 
			this.hmma05400Logic.getHansokuUserDto( this );
		this.targetHaUserName = 
			hansokuUserDto.getHaUserName();
		
		// [更新]ボタン表示フラグ初期化
		this.updateBtnDispFlg = false;
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
		// 行動区分
		this.drtActionKbnInputItems = 
			this.hmCommonLogic.getFormList( this.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_ACTION_KBN );
		// 会う人
		this.drtMeetingPersonKbnInputItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MEETING_PERSON_INPUT_KBN );
		// 時間入力用リスト取得
		this.drtTaskTimeHourInputItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_SEND_HOUR_CD );
		this.drtTaskTimeHourInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		this.drtTaskTimeMinuteInputItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_15_MINUTE_INTERVAL );
		this.drtTaskTimeMinuteInputItems.add( 0, new FormListDto( TIME_INPUT_LIST_FIRST_DISP, TIME_INPUT_LIST_FIRST_DISP ) );
		
		// ユーザグループリストを取得
		this.haUserGrpCdSearchItems = 
			this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );
		
		// 初期表示する日付を設定
		if( false == GrStr.isBlank( this.selectedDate05400 ) ) {
			this.selectedDate = this.selectedDate05400;
		} else {
			String day = (String)this.session.getAttribute( SELECTED_DAY_KEY );
			if( false == GrStr.isBlank( day ) ) {
				if( true == GrDate.isParseDate( day, "yyyy,M,d" ) ) {
					this.selectedDate = day;
				}
			}
			if( true == GrStr.isBlank( this.selectedDate ) ) {
				this.selectedDate = GrDate.getSysDateTimeStr( "yyyy,M,d" );
			}
		}
		this.session.setAttribute( SELECTED_DAY_KEY, null );
		
		// 表示対象の日報コードを取得
		this.getTargetReportCd();
		
		// 日報表示対象のユーザ名
		if( true == GrStr.isBlank( this.targetHaUserName ) ) {
			this.targetHaUserName = 
				this.getHansokuUserDto().getHaUserName();
		}
	}
	
	/**
	 * 表示対象の日報コードを取得
	 *
	 */
	private void getTargetReportCd() {
		
		DailyReportDto dailyReportDto = this.hmma05400Logic.getReportCd( this );
		if( null != dailyReportDto ) {
			this.reportCd = dailyReportDto.getReportCd();
		} else {
			// 未登録の場合はこのタイミングで登録する。
			this.reportCd = this.hmma05400Logic.insertDailyReport( this, false );
		}
	}
	
	/**
	 * 入力項目を初期化
	 *
	 */
	public void initInputObject() {
		
		this.drtTaskTimeHourInput = null;
		this.drtTaskTimeMinuteInput = null;
		this.drtActionKbnInput = null;
		this.drtMeetingPersonKbnInput = null;
		this.drtMeetingPersonInput =null;
		this.drtTextInput = null;
		this.reportCd = null;
		this.reportTaskCd = null;
		this.timestampStr = null;
		
		this.updateBtnDispFlg = false;
	}
	
	/**
	 * 日報情報更新(本人確認時)
	 * @return
	 */
	public Class doUpdateDr() {
		
		this.updateDailyReport( true );
		
		return null;
	}
	
	/**
	 * 日報情報更新(上司確認時)
	 * @return
	 */
	public Class doUpdateDrResponse() {
		
		this.updateDailyReport( false );
		
		return null;
	}
	
	/**
	 * 日報情報更新
	 * @return
	 */
	private void updateDailyReport( final boolean selfDataUpd ) {
		
		this.hmma05400Logic.updateDr( this, selfDataUpd );
		
		FacesMessageUtil.addInfoMessage( "Iapp000b" );
	}
	
/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/
	/**
	 * ユーザリスト取得
	 * @return
	 */
	public String ajaxSelectHaUser() {
		
		List<HansokuUserDto> haUserList = 
			this.hmma05400Logic.getHaUserList( this );
		
		return JSON.encode( haUserList );
//		return JSONSerializer.serialize( haUserList );
	}
	
	/**
	 * 表示対象の日報情報を取得
	 * @return
	 */
	public String ajaxSelectTargetReport() {
		
		// 表示対象の日報コードを取得
		if( null == this.reportTaskCdAjaxParam ) {
			this.getTargetReportCd();
		}
		
		DailyReportJsonDto dailyReportJsonDto =
			this.hmma05400Logic.getDailyReportJson( this );
		
		return JSON.encode( dailyReportJsonDto );
//		return JSONSerializer.serialize( dailyReportJsonDto );
	}
	
	/**
	 * 一覧からのタスク情報選択時
	 * @return
	 */
	public String ajaxChangeUpdTarget() {
		
		DailyReportTaskJsonDto dailyReportTaskJsonDto =
			this.hmma05400Logic.getDailyReportTaskJson( this );
		
		return JSON.encode( dailyReportTaskJsonDto );
//		return JSONSerializer.serialize( dailyReportTaskJsonDto );
	}
	
	/**
	 * 作業タスク登録
	 * @return
	 */
	public String ajaxInsReportTask() {
		
		DailyReportTaskJsonDto drtJsonDto = 
			this.hmma05400Logic.txInsertDailyReportTask( this );
		
		return JSON.encode( drtJsonDto );
//		return JSONSerializer.serialize( drtJsonDto );
	}
	
	/**
	 * 作業タスク更新
	 * @return
	 */
	public String ajaxUpdateReportTask() {
		
		DailyReportJsonDto dailyReportJsonDto = 
			this.hmma05400Logic.txUpdateDailyReportTask( this );
		
		return JSON.encode( dailyReportJsonDto );
//		return JSONSerializer.serialize( dailyReportJsonDto );
	}
	
	/**
	 * 作業タスク削除
	 * @return
	 */
	public String ajaxDeleteReportTask() {
		
		DailyReportJsonDto dailyReportJsonDto = 
			this.hmma05400Logic.txDeleteDailyReportTask( this );
		
		return JSON.encode( dailyReportJsonDto );
//		return JSONSerializer.serialize( dailyReportJsonDto );
	}
	
	/**
	 * 時間入力用リスト取得
	 * @return
	 */
	public String ajaxGetTimeInputList() {
		
		DailyReportTaskJsonDto dailyReportTaskJsonDto = new DailyReportTaskJsonDto();
		
		// 時間入力用リスト取得
		List<FormListDto> timeHourInputList = 
			this.hmma05400Logic.setTimeInputList(
					dailyReportTaskJsonDto.getDrtTaskTimeStrHour(),
					HmConst.HCD_SEND_HOUR_CD );
		dailyReportTaskJsonDto.setDrtTaskTimeHourInputList( timeHourInputList );
		List<FormListDto> timeMinuteInputList = 
			this.hmma05400Logic.setTimeInputList(
					dailyReportTaskJsonDto.getDrtTaskTimeStrMinute(),
					HmConst.HCD_15_MINUTE_INTERVAL );
		dailyReportTaskJsonDto.setDrtTaskTimeMinuteInputList( timeMinuteInputList );
		
		return JSON.encode( dailyReportTaskJsonDto );
//		return JSONSerializer.serialize( dailyReportTaskJsonDto );
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 報告内容一覧画面に遷移 
	 */
	public Class doHmma05401() {
		
		// 対象日付とユーザIDをリダイレクトスコープに格納
		this.selectedDate05400 = this.selectedDate;
		this.targetHaUserId05400 = this.targetHaUserId;
		
		return Hmma05401Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 登録ボタン 表示・非表示
	 * @return
	 */
	public String getAddTaskStyle() {
		
		if( false == this.updateBtnDispFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	
	/**
	 * 更新ボタン 表示・非表示
	 * @return
	 */
	public String getUpdTaskStyle() {
		
		if( false == this.updateBtnDispFlg ) {
			return "display:none;";
		} else {
			return "display:'';";
		}
	}
	
	/**
	 * 個人ボタン 表示・非表示
	 * @return
	 */
	public String getSelfReportStyle() {
		
		if( false == HmConst.USER_ROLE_ADMIN.equals( this.getHansokuUserDto().getRoleKbn() ) ) {
			return "display:none;";
		} else {
			
			if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
				return "display:'';font-weight:normal;";
			} else {
				return "display:'';font-weight:bold;";
			}
		}
	}
	
	/**
	 * 全社ボタン 表示・非表示
	 * @return
	 */
	public String getOtherReportStyle() {
		
		if( false == HmConst.USER_ROLE_ADMIN.equals( this.getHansokuUserDto().getRoleKbn() ) ) {
			return "display:none;";
		} else {
			
			if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
				return "display:'';font-weight:bold;";
			} else {
				return "display:'';font-weight:normal;";
			}
		}
	}
	
	/**
	 * ユーザ検索条件 表示・非表示
	 * @return
	 */
	public String getSearchObjStyle() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return "display:'';";
		} else {
			return "display:none";
		}
	}
	
	/**
	 * タスク入力項目 表示・非表示
	 * @return
	 */
	public String getInputObjDomStyle() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return "display:none;";
		} else {
			return "display:''";
		}
	}
	
	/**
	 * 報告事項更新ボタン 表示・非表示
	 * @return
	 */
	public String getDoUpdateDrStyle() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return "display:none;";
		} else {
			return "display:''";
		}
	}
	
	/**
	 * フィードバック更新ボタン 表示・非表示
	 * @return
	 */
	public String getDoUpdateDrResponseStyle() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return "display:'';";
		} else {
			return "display:none";
		}
	}
	
	/**
	 * 報告事項入力 表示・非表示
	 * @return
	 */
	public boolean getDrTextInputReadonly() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * フィードバック入力 表示・非表示
	 * @return
	 */
	public boolean getDrResponseInputReadonly() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return false;
		} else {
			return true;
		}
	}
	
	/**
	 * 出退勤時間（readonly） 表示・非表示
	 * @return
	 */
	public String getAttendanceTimeDispDomStyle() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return "display:none;";
		} else {
			return "display:inline";
		}
	}
	
	/**
	 * 出退勤時間（入力） 表示・非表示
	 * @return
	 */
	public String getAttendanceTimeInputDomStyle() {
		
		if( false == this.targetHaUserId.equals( this.loginUserId ) ) {
			return "display:inline;";
		} else {
			return "display:none";
		}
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
