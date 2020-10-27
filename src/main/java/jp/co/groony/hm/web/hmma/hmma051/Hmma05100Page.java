/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma051;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TodoInfoJsonDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ToDo トップ
 * @author ootsubo
 *
 */
public class Hmma05100Page extends Hmma051Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * ToDoListの格納セッションキー
	 */
	private static final String TODO_INFO_LIST_KEY = "HMMA05100_TODO_INFO_LIST_KEY";
	
	/**
	 * 現在表示対象となっている日付情報格納セッションキー
	 */
	private static final String SELECTED_DAY_KEY = "HMMA05100_SELECTED_DAY_KEY";
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05100Logic hmma05100Logic;
	
	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic; 
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * ToDo一覧表示対象のユーザ名
	 */
	@PageScope
	public String targetHaUserName;
	
/*----------------------------------------------*/
/* ToDo一覧表示項目 							*/
/*----------------------------------------------*/
	/**
	 * ToDoリスト
	 */
	@PageScope
	public List<TodoInfoJsonDto> tiJsonItems;
	
	/**
	 * ToDoリスト連番
	 */
	public int tiJsonIndex;
	
	/**
	 * 選択フラグ
	 */
	public boolean selectedFlg;
	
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
	 * 重要度
	 */
	@PageScope
	@Required( target="doInsert,doUpdate" )
	public String tiImportantKbnInput;
	
	/**
	 * 重要度リスト
	 */
	@PageScope
	public List<FormListDto> tiImportantKbnInputItems;
	
	/**
	 * 本文
	 */
	@PageScope
//	@Required( target="doInsert,doUpdate" )
//	@Length(maximum=2000, target="doInsert,doUpdate")
	public String tiTextInput;
	
	/**
	 * 行動区分
	 */
	@PageScope
	public String tiActionKbnInput;
	
	/**
	 * 行動区分リスト
	 */
	@PageScope
	public List<FormListDto> tiActionKbnInputItems;
	
	/**
	 * 会う人入力区分
	 */
	@PageScope
	public String tiMeetingKbnInput;
	
	/**
	 * 会う人入力区分リスト
	 */
	@PageScope
	public List<FormListDto> tiMeetingKbnInputItems;
	
	/**
	 * 会う人 フリー入力ワード
	 */
	@PageScope
//	@Length(maximum=100, target="doInsert,doUpdate")
	public String tiMeetingPersonInput;
	
	/**
	 * 公開区分
	 */
	@PageScope
	@Required( target="doInsert,doUpdate" )
	public String tiOpenKbnInput;
	
	/**
	 * 公開区分リスト
	 */
	@PageScope
	public List<FormListDto> tiOpenKbnInputItems;
	
	/**
	 * アラート通知フラグ
	 */
	@PageScope
	public boolean tiAlertKbnInput;
	
	/**
	 * tiId(hidden)
	 */
	@PageScope
	public BigDecimal tiId;
	
	/**
	 * 更新日付文字列(hidden)
	 */
	@PageScope
	public String timestampStr;
	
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
	
	/**
	 * 繰り越し確認フラグ
	 */
	@PageScope
	public boolean takeoverConfirmFlg;
	
/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/
	/**
	 * カレンダーにより選択された日付
	 */
	@PageScope
	public String selectedDate;
	
	/**
	 * ToDo表示対象のユーザID
	 */
	@PageScope
	public String targetHaUserIdAjaxParam;
	
	/**
	 * クリックされたチェックボックスのToDoId
	 */
	public String clickChkboxTiIdAjaxParam;
	
	/**
	 * 更新対象のToDo情報ID
	 */
	public BigDecimal targetTiIdAjaxParam;
	
	/**
	 * ユーザ名
	 */
	public String haUserNameAjaxParam;
	
	/**
	 * ユーザグループコード
	 */
	public Integer haUserGrpCdAjaxParam;
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * 選択された会う人コード（顧客コード）
	 */
	@SubapplicationScope
	public Integer tiMeetingKokyakuCd;
	
	/**
	 * 現在表示している日付
	 */
	@SubapplicationScope
	public String nowDispDate;
	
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
	 * ToDo表示対象のユーザID
	 */
	@PageScope
	public String targetHaUserId;
	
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
		
		// 繰り越し確認
		this.takeoverConfirm();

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
		// ToDo一覧表示対象のユーザID
		this.targetHaUserId = 
			this.getHansokuUserDto().getHaUserId();
		// ToDo一覧表示対象のユーザ名
		this.targetHaUserName = 
			this.getHansokuUserDto().getHaUserName();
		
		// [更新]ボタン表示フラグ初期化
		this.updateBtnDispFlg = false;
		
		// 処理対象日付情報リセット
		this.session.setAttribute( SELECTED_DAY_KEY, null );
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
		// ToDoリストを取得
		this.tiJsonItems = 
			this.hmma05100Logic.getToDoInfoJsonList( this );
		
		// 重要度区分取得
		this.tiImportantKbnInputItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_IMPORTANT_KBN );
		// 初期値『普通』に設定
		if( true == GrStr.isBlank( this.tiImportantKbnInput ) ) {
			this.tiImportantKbnInput = HmConst.IMPORTANT_KBN_NORAML;
		}
		// 行動区分
		this.tiActionKbnInputItems = 
			this.hmCommonLogic.getFormList( this.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_ACTION_KBN );
		// 会う人
		this.tiMeetingKbnInputItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MEETING_PERSON_INPUT_KBN );
		// 公開区分
		this.tiOpenKbnInputItems = 
			this.hmCommonLogic.getFormList( null, HmConst.HCD_OPEN_KBN );
		
		// ユーザグループリストを取得
		this.haUserGrpCdSearchItems = 
			this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );
		
		// 初期表示する日付を設定
		String day = (String)this.session.getAttribute( SELECTED_DAY_KEY );
		if( false == GrStr.isBlank( day ) ) {
			if( true == GrDate.isParseDate( day, "yyyy,M,d" ) ) {
				this.selectedDate = day;
			}
		}
		if( true == GrStr.isBlank( this.selectedDate ) ) {
			this.selectedDate = GrDate.getSysDateTimeStr( "yyyy,M,d" );
		}
		this.session.setAttribute( SELECTED_DAY_KEY, null );
	}
	
	/**
	 * 繰り越し確認
	 *
	 */
	private void takeoverConfirm() throws ParseException {
		
		// 既に当日分の確認が終わっている場合は何もしない。
		String nowDate = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		String lastConfirmDate = null;
		if( null != this.getHansokuUserDto().getHaTodoTakeoverConfirmDate() ) {
			lastConfirmDate = GrDate.timestampToStr( this.getHansokuUserDto().getHaTodoTakeoverConfirmDate(), "yyyyMMdd" );
		}
		if( null != lastConfirmDate
				&& Integer.parseInt( nowDate ) <= Integer.parseInt( lastConfirmDate ) ) {
			return;
		}
		
		this.takeoverConfirmFlg = false;
		
		// １．繰り越さない
		if( true == HmConst.TI_TAKE_OVER_KBN_NO.equals( this.getHansokuUserDto().getHaTodoTakeOverKbn() ) ) {
			
			// 最終繰り越し確認日付更新
			this.hmma05100Logic.updateTakeoverConfirmDate( this );
			
		// ２．自動で繰り越す
		} else if( true == HmConst.TI_TAKE_OVER_KBN_AUTO.equals( this.getHansokuUserDto().getHaTodoTakeOverKbn() ) ) {
			
			// 繰り越し
			this.hmma05100Logic.takeoverToDoInfo( this, lastConfirmDate, nowDate );
			// 最終繰り越し確認日付更新
			this.hmma05100Logic.updateTakeoverConfirmDate( this );
			
		// ３．繰り越すかどうか確認する
		} else if( true == HmConst.TI_TAKE_OVER_KBN_CONFIRM.equals( this.getHansokuUserDto().getHaTodoTakeOverKbn() ) ) {
			
			// 繰り越し対象数
			int targetToDoCnt = this.hmma05100Logic.getTakeoverToDoInfoCnt( this, lastConfirmDate, nowDate );
			if( 0 < targetToDoCnt ) {
				// 確認ダイアログ表示フラグを立てる
				this.takeoverConfirmFlg = true;
			} else {
				// 最終繰り越し確認日付更新
				this.hmma05100Logic.updateTakeoverConfirmDate( this );
			}
			
		}
	}
	
	/**
	 * [未処理に変更する]ボタン押下時処理
	 *
	 */
	public void doUpdDisposeYet() {
		
		this.doUpdDispose( false );
	}
	
	/**
	 * [処理済みに変更する]ボタン押下時処理
	 *
	 */
	public void doUpdDisposeAlready() {
		
		this.doUpdDispose( true );
	}
	
	/**
	 * 処理区分変更処理
	 *
	 */
	public void doUpdDispose( final boolean disposeKbn ) {
		
		List tiList =
			(List)this.session.getAttribute( TODO_INFO_LIST_KEY );
		
		int cnt = this.hmma05100Logic.updateDisposeKbn( tiList, disposeKbn );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );
		
		this.session.setAttribute( TODO_INFO_LIST_KEY, null );
		
		// 入力項目を初期化
		this.initInputObject();
	}
	
	/**
	 * 削除ボタン押下時処理
	 *
	 */
	public void doDelTodo() {
		
		List tiList =
			(List)this.session.getAttribute( TODO_INFO_LIST_KEY );
		
		int cnt = this.hmma05100Logic.deleteToDoInfo( tiList );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );
		
		this.session.setAttribute( TODO_INFO_LIST_KEY, null );
		
		// 入力項目を初期化
		this.initInputObject();
	}
	
	/**
	 * 登録ボタン押下時処理
	 *
	 */
	public Class doInsert() {
		
		this.hmma05100Logic.insertToDoInfo( this );
		
		this.messageId = "Iapp000a";
		
		// 入力項目を初期化
		this.initInputObject();
		
		return null;
	}
	
	/**
	 * 更新ボタン押下時処理
	 *
	 */
	public Class doUpdate() {
		
		this.hmma05100Logic.updateToDoInfo( this );
		
		this.messageId = "Iapp000b";
		
		// 入力項目を初期化
		this.initInputObject();
		
		return null;
	}
	
	/**
	 * 入力項目を初期化
	 *
	 */
	public void initInputObject() {
		
		this.tiImportantKbnInput = null;
		this.tiTextInput = null;
		this.tiActionKbnInput = null;
		this.tiMeetingKbnInput = null;
		this.tiMeetingPersonInput =null;
		this.tiMeetingKokyakuCd = null;
		this.tiOpenKbnInput = null;
		this.tiId = null;
		this.timestampStr = null;
		
		this.updateBtnDispFlg = false;
	}
	
/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/
	/**
	 * 選択された日時のToDoリストを返す
	 */
	public String ajaxChangeDispDate() {
		
		List<TodoInfoJsonDto> tiList = 
			this.hmma05100Logic.getToDoInfoJsonList( this );
		
		// ToDoリストをセッションに保持
		this.session.setAttribute( TODO_INFO_LIST_KEY, tiList );
		// 選択されている日付をセッションに保持
		if( true == GrDate.isParseDate( this.selectedDate, "yyyy,MM,dd" ) ) {
			this.session.setAttribute( SELECTED_DAY_KEY, this.selectedDate ); 
		} else {
			this.session.setAttribute( SELECTED_DAY_KEY, null );
		}
		
		return JSON.encode( tiList );
//		return JSONSerializer.serialize(tiList);
	}
	
	/**
	 * 選択チェックボックスクリック時イベント
	 */
	public void ajaxClickChkBox() {
		
		if( true == GrStr.isBlank( this.clickChkboxTiIdAjaxParam ) ) {
			return;
		}
		
		List tiList =
			(List)this.session.getAttribute( TODO_INFO_LIST_KEY );
		
		this.session.setAttribute( TODO_INFO_LIST_KEY, tiList );
		
		for( int i=0; i<tiList.size(); i++ ) {
			TodoInfoJsonDto todoInfoJsonDto = (TodoInfoJsonDto)tiList.get(i);
			
			if( Integer.parseInt( this.clickChkboxTiIdAjaxParam ) == todoInfoJsonDto.getTiId().intValue() ) {
				
				boolean flg = todoInfoJsonDto.isSelectedFlg();
				if( true == flg ) {
					todoInfoJsonDto.setSelectedFlg( false );
				} else {
					todoInfoJsonDto.setSelectedFlg( true );
				}
			}
		}
		
		this.session.setAttribute( TODO_INFO_LIST_KEY, tiList );
	}
	
	/**
	 * 一覧からのToDo情報選択時
	 * @return
	 */
	public String ajaxChangeUpdTarget() {
		
		TodoInfoJsonDto todoInfoJsonDto = 
			this.hmma05100Logic.getToDoInfoJsonDto( this );
		
		return JSON.encode( todoInfoJsonDto );
//		return JSONSerializer.serialize( todoInfoJsonDto );
	}
	
	/**
	 * ユーザリスト取得
	 * @return
	 */
	public String ajaxSelectHaUser() {
		
		List<HansokuUserDto> haUserList = 
			this.hmma05100Logic.getHaUserList( this );
		
		return JSON.encode( haUserList );
//		return JSONSerializer.serialize( haUserList );
	}
	
	/**
	 * ToDo繰り越し処理
	 *
	 */
	public void ajaxTakeoverToDoInfo() {
		
		String nowDate = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		String lastConfirmDate = null;
		if( null != this.getHansokuUserDto().getHaTodoTakeoverConfirmDate() ) {
			lastConfirmDate = GrDate.timestampToStr( this.getHansokuUserDto().getHaTodoTakeoverConfirmDate(), "yyyyMMdd" );
		}
		
		this.hmma05100Logic.takeoverToDoInfo( this, lastConfirmDate, nowDate );
	}
	
	/**
	 * 最終繰り越し確認日付更新
	 *
	 */
	public void ajaxUpdateTakeoverConfirmDate() throws ParseException {
		
		// 最終繰り越し確認日付更新
		this.hmma05100Logic.updateTakeoverConfirmDate( this );
	}
	


/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 行動区分設定画面へ遷移
	 */
	public Class doHmma05102() {
		
		return Hmma05102Page.class;
	}
	
	/**
	 * ToDo個人設定画面へ遷移
	 * @return
	 */
	public Class doHmma05104() {
		
		return Hmma05104Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 行動区分設定ボタン 表示・非表示
	 */
	public String getDoHmma05102Style() {
		
		if( true == HmConst.USER_ROLE_ADMIN.equals( this.getHansokuUserDto().getRoleKbn() ) ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	
	/**
	 * 登録ボタン 表示・非表示
	 * @return
	 */
	public String getDoInsertStyle() {
		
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
	public String getDoUpdateStyle() {
		
		if( false == this.updateBtnDispFlg ) {
			return "display:none;";
		} else {
			return "display:'';";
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
