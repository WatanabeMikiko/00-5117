/*----------------------------------------------*/
/* 初期処理									　　								*/
/*----------------------------------------------*/
/**
 * ページロード時設定・処理
 */
j$(document).ready(

	function () {
		
		// yui カレンダー 初期設定
		settingYuiCalendar( j$('#selectedDate').val() );
		
		// 該当日付のToDoリストを取得
		settingDispToDoInfo( j$('#selectedDate').val() );
		
		// 各イベントの関連付け
		settingEvent();
		
		// 繰り越し確認処理
		takeoverConfirm();
		
		// 入力項目を入力可にする。
		setInputObjDisabled( "" );
	}
);

/**
 * yui カレンダー 初期設定
 */
function settingYuiCalendar( date ) {
	
	// カレンダーオブジェクト生成 初期設定
	var selectedDate = date;
	var array = selectedDate.split(",");
	var options = null;
	if( array.length >= 3 ) {
		var year = array[0];
		var month = array[1];
		var day = array[2];
		
		// オプション設定についての参考サイト
		// http://www.tuyudaku.net/javascript/yui-calendar.html
		options = { 
			pagedate:month + "/" + year,
			selected:month + "/" + day + "/" + year,
			iframe:true
		};
	}
	var calObj = new YAHOO.widget.Calendar("calObj","calendarArea", options);  
		
	// 「月」「曜日」ラベルを日本語表示にする 
	calObj.cfg.setProperty("MONTHS_SHORT", ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"]); 
	calObj.cfg.setProperty("MONTHS_LONG", ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"]); 
	calObj.cfg.setProperty("WEEKDAYS_1CHAR", ["日", "月", "火", "水", "木", "金", "土"]); 
	calObj.cfg.setProperty("WEEKDAYS_SHORT", ["日", "月", "火", "水", "木", "金", "土"]); 
	calObj.cfg.setProperty("WEEKDAYS_MEDIUM",["日", "月", "火", "水", "木", "金", "土"]); 
	calObj.cfg.setProperty("WEEKDAYS_LONG", ["日曜日", "月曜日", "火曜日", "水曜日", "木曜日", "金曜日", "土曜日"]); 
	// 「年/月」ラベルを日本語表示にする 
	calObj.cfg.setProperty("MY_LABEL_YEAR_POSITION", 1);
	calObj.cfg.setProperty("MY_LABEL_MONTH_POSITION", 2);
	calObj.cfg.setProperty("MY_LABEL_YEAR_SUFFIX", "年");
	calObj.cfg.setProperty("MY_LABEL_MONTH_SUFFIX", "");
  // 日付のフォーマットを 'yyyy/mm/dd' 'yyyy/mm' にする
	calObj.cfg.setProperty("MY_YEAR_POSITION", 1);
	calObj.cfg.setProperty("MY_MONTH_POSITION", 2);
	calObj.cfg.setProperty("MDY_YEAR_POSITION", 1);
	calObj.cfg.setProperty("MDY_MONTH_POSITION", 2);
	calObj.cfg.setProperty("MDY_DAY_POSITION", 3);
	
	// 日付選択時のイベントをイベントハンドラと関連付け
	calObj.selectEvent.subscribe( checkDate, calObj, true );
	
	// 描画
	calObj.render();
}

/**
 * 各イベントの関連付け
 */
function settingEvent() {
	
	// 会う人入力区分コンボボックスのchangeイベント
	j$('#tiMeetingKbnInput').change(
		function() {
			tiMeetingKbnInputChange();
			btnClickCommon();
		}
	)
	
	// 新規作成ボタン押下時イベント
	j$('#addToDoInfo').click(
		function() {
			// 入力項目初期化
			initInputData();
			btnClickCommon();
		}
	)
	
	// 前へリンク押下時イベント
	j$('#prevDay').click(
		function() {
			// 入力項目初期化
			initInputData();
			// 前の日計算
			prevDayClick();
			btnClickCommon();
		}
	)
	// 次へリンク押下時イベント
	j$('#nextDay').click(
		function() {
			// 入力項目初期化
			initInputData();
			// 次の日計算
			nextDayClick();
			btnClickCommon();
		}
	)
	
	// 個人ボタン押下時イベント
	j$('#selfToDo').click(
		function() {
			// 入力項目初期化
			initInputData();
			selfToDoClick();
			btnClickCommon();
		}
	)
	// 全社ボタン押下時イベント
	j$('#otherToDo').click(
		function() {
			otherToDoClick();
			btnClickCommon();
		}
	)
	
	// ユーザ検索ボタン押下時イベント
	j$('#searchHaUser').click(
		function() {
			searchHaUser();
			btnClickCommon();
		}
	)
	
	// 登録ボタン押下時イベント
	j$('#doInsert').click(
		function() {
			return validateInputData();
		}
	)
	// 更新ボタン押下時イベント
	j$('#doUpdate').click(
		function() {
			return validateInputData();
		}
	)
}

/**
 * 繰り越し確認処理
 */
function takeoverConfirm() {
	
	if( j$('#takeoverConfirmFlg').val() == 'true' ) {
		var ret = takeoverConfirmDialog();
		if( ret == false ) {
			// 最終繰り越し確認日付更新
			updateTakeoverConfirmDate();
		} else {
			// ajaxによる繰り越し処理
			takeoverToDoInfo();
		}
		
		j$('#takeoverConfirmFlg').val( false );
	}
}

/**
 * 繰り越し確認ダイアログ
 */
function takeoverConfirmDialog() {
  return window.confirm('前回の繰り越し確認日から前日までの未処理のToDo情報を本日に繰り越しますか？');
}

/*----------------------------------------------*/
/* ajax											　　								*/
/*----------------------------------------------*/
/**
 * 該当日付のToDoリストを取得
 */
function settingDispToDoInfo( date ) {
	
	// Ajaxレスポンス
	function hmma_hmma051_hmma05100Page_ajaxChangeDispDate( res ) {
		
		// 画面に現在選択されている日付を表示する。
		var ymd = date.split(",");
		var year = ymd[0];
		var month = ymd[1];
		var day = ymd[2];
		var dispDate = year + "年" + month + "月" + day + "日";
		j$('#dispDate').html( dispDate );
		j$('#nowDispDate').val( date );
		
		// ToDo情報表示テーブル作成
		makeTodoInfoTable( res );
	}
	
	// パラメータ設定
	var param = { "selectedDate":date, "targetHaUserIdAjaxParam":j$('#targetHaUserId').val() };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma051_hmma05100Page_ajaxChangeDispDate, param );
}

/**
 * 選択チェックボックスクリック時イベント
 */
function clickChkBox( tiId ) {
	
	// Ajaxレスポンス
	function hmma_hmma051_hmma05100Page_ajaxClickChkBox( res ) {
	}
	
	// パラメータ設定
	var param = { "clickChkboxTiIdAjaxParam":tiId };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma051_hmma05100Page_ajaxClickChkBox, param );
}

/**
 * ユーザ検索
 */
function searchHaUser() {
	
	// Ajaxレスポンス
	function hmma_hmma051_hmma05100Page_ajaxSelectHaUser( res ) {
		
		// ユーザ一覧表示テーブル作成
		makeHaUserInfoTable( res );
	}
	
	// パラメータ設定
	var param = { "haUserGrpCdAjaxParam":j$('#haUserGrpCdSearch').val(), "haUserNameAjaxParam":j$('#haUserNameSeacrh').val() };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma051_hmma05100Page_ajaxSelectHaUser, param );
}

/**
 * 繰り越し処理
 */
function takeoverToDoInfo() {
	
	// Ajaxレスポンス
	function hmma_hmma051_hmma05100Page_ajaxTakeoverToDoInfo( res ) {
		
		// #以下二つのajax処理は、どちらが先にサーバで処理されるかはわからないが、
		//  処理的に順序に規則がなくても良い為、このままとする。
		
		// 該当日付のToDoリストを取得
		settingDispToDoInfo( j$('#selectedDate').val() );
		// 最終繰り越し確認日付更新
		updateTakeoverConfirmDate();
	}
	
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma051_hmma05100Page_ajaxTakeoverToDoInfo );
}

/**
 * 最終繰り越し確認日付更新
 */
function updateTakeoverConfirmDate() {
	
	// Ajaxレスポンス
	function hmma_hmma051_hmma05100Page_ajaxUpdateTakeoverConfirmDate( res ) {

	}
	
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma051_hmma05100Page_ajaxUpdateTakeoverConfirmDate );
}

/*----------------------------------------------*/
/* 動的要素処理							　　								*/
/*----------------------------------------------*/
/**
 * ToDo情報表示テーブル作成
 */
function makeTodoInfoTable( toDoInfoList ) {

	// rowを全て削除（tbodyごとは出来ないっぽい）
	clearTable( "tiTable" );
	
	// 一覧の値を入れ替え
	var listLength = toDoInfoList.length;
	for( i=0; i<listLength; i++ ) {   
 		var dto = toDoInfoList[i];
		// 一行追加	
		appendTodoInfoTableRow( dto );
	}
}

/**
 * ToDo情報表示テーブルに行を追加
 */
function appendTodoInfoTableRow( dto ) {
	
	// table
	var tableElement = document.getElementById( "tiTable" );
	// tbody
  var tbodyElement = document.createElement( "tbody" );
  // tableにtbodyを追加
  tableElement.appendChild( tbodyElement );
	// tr  
  var trElement = document.createElement( "tr" );
  trElement.id = dto.tiId;
	
	// td
	// 選択チェックボックス
  var tdElementSelect = document.createElement( "td" );
  tdElementSelect.style.width = "5%";
  var chkElement1 = document.createElement( "input" );
  chkElement1.id = "selectedFlg";
  chkElement1.setAttribute( 'type', 'checkbox' );
  // 他人のToDo表示の場合
  if( j$('#loginUserId').val() != j$('#targetHaUserId').val() ) {
  	chkElement1.setAttribute( 'disabled', 'disabled' );
  }
  tdElementSelect.appendChild( chkElement1 );
  // チェックボックスクリックイベント
  chkElement1.onclick = function() {
		clickChkBox( dto.tiId );
  };
	// 処理区分
	var tdElementDispose = document.createElement( "td" );
  tdElementDispose.style.width = "15%";
  var textNode2 = document.createTextNode( dto.tiDisposeKbnStr );
  tdElementDispose.appendChild( textNode2 );
  // 本文
	var tdElementText = document.createElement( "td" );
  tdElementText.style.width = "80%";
	var aNode = document.createElement( "a" );
	aNode.setAttribute( "id", "textLink" );
	aNode.className = 'ajaxLink';
	// 本文リンクに対するクリックイベント設定 ブラウザ毎の判別
	var eventHandler = "setTarget(" + dto.tiId + ")";
	if( navigator.appName == "Microsoft Internet Explorer" || navigator.userAgent.indexOf( "MSIE" ) != -1 ) {
		aNode.setAttribute( "onclick", new Function( eventHandler ) );
	} else {
		aNode.setAttribute( "onclick", eventHandler );
	}
	var textNode5 = document.createTextNode( dto.tiTextLimitcut );
	aNode.appendChild( textNode5 );
  tdElementText.appendChild( aNode );
  
  // trにtdを追加
  trElement.appendChild( tdElementSelect );
  trElement.appendChild( tdElementDispose );
  trElement.appendChild( tdElementText );
  
  // tbodyにtrを追加
  tbodyElement.appendChild( trElement );
}

/**
 * ユーザ一覧表示テーブル作成
 */
function makeHaUserInfoTable( haUserList ) {
	
	// rowを全て削除（tbodyごとは出来ないっぽい）
	clearTable( "haUserTable" );

	// 一覧の値を入れ替え
	var listLength = haUserList.length
	for( i=0; i<listLength; i++ ) {   
 		var dto = haUserList[i];
		// 一行追加	
		appendHaUserInfoTableRow( dto );
	}
}

/**
 * ユーザ一覧表示テーブルに行を追加
 */
function appendHaUserInfoTableRow( dto ) {
	
	// table
	var tableElement = document.getElementById( "haUserTable" );
	// tbody
  var tbodyElement = document.createElement( "tbody" );
  // tableにtbodyを追加
  tableElement.appendChild( tbodyElement );
	// tr  
  var trElement = document.createElement( "tr" );
  trElement.id = dto.tiId;
	
	// td
	// 選択ボタン
  var tdElementSelect = document.createElement( "td" );
  tdElementSelect.style.width = "10%";
  var btnElement1 = document.createElement( "input" );
  btnElement1.id = "selHaUser";
  btnElement1.setAttribute( 'type', 'button' );
  btnElement1.setAttribute( 'value', '選択' );
  tdElementSelect.appendChild( btnElement1 );
  // ボタンクリックイベント
  btnElement1.onclick = function() {
  	selectTargetUser( dto );
  };
	// ユーザグループ名
	var tdElementHaUserGrp = document.createElement( "td" );
  tdElementHaUserGrp.style.width = "45%";
  var textNode1 = document.createTextNode( dto.haUserGrpName );
  tdElementHaUserGrp.appendChild( textNode1 );
  // ユーザ名
	var tdElementHaUserName = document.createElement( "td" );
  tdElementHaUserName.style.width = "45%";
  var textNode2 = document.createTextNode( dto.haUserName );
  tdElementHaUserName.appendChild( textNode2 );
  
  // trにtdを追加
  trElement.appendChild( tdElementSelect );
  trElement.appendChild( tdElementHaUserGrp );
  trElement.appendChild( tdElementHaUserName );
  
  // tbodyにtrを追加
  tbodyElement.appendChild( trElement );
}

/**
 * テーブル要素削除
 */
function clearTable( tableId ) {

	// rowを全て削除（tbodyごとは出来ないっぽい）
	var tableElement = document.getElementById( tableId );
	if( null != tableElement.firstChild ) {
	 	tableElement.removeChild( tableElement.firstChild );
	}
	var tbodyElement;
	var len = tableElement.childNodes.length;
	for( i = 0; i < len; i++ ) {
		if( tableElement.childNodes[i].tagName == "TBODY" ) {
			tbodyElement = tableElement.childNodes[i];
			var len2 = tbodyElement.childNodes.length;
			for( j = 0; j < len2; j++ ) {
  　　	tbodyElement.removeChild( tbodyElement.childNodes[j] );
    　}
		}
　}
}


/*----------------------------------------------*/
/* 画面操作イベント										　				*/
/*----------------------------------------------*/
/**
 * 更新対象選択時処理
 */
function setTarget( tiId ) {
	
	// Ajaxレスポンス
	function hmma_hmma051_hmma05100Page_ajaxChangeUpdTarget( res ) {
		
		// エラーメッセージ初期化
		j$('#tiTextInputErrors').html( "" );
		j$('#tiMeetingPersonInputErrors').html( "" );
		
		// 選択した行の背景色を変更する
		j$("table.tbl1 tr").css( "background", "#ffffff" );
		j$("table.tbl1").find("#"+res.tiId).css( "background", "#ffc125" );
		
		// 各入力フォーム初期値設定
		j$('#tiImportantKbnInput').val( res.tiImportantKbn );
		j$('#tiTextInput').val( res.tiText );
		if( null == res.tiActionKbn ) {
			j$('#tiActionKbnInput').val( '' );
		} else {
			j$('#tiActionKbnInput').val( res.tiActionKbn );
		}
		
		// 会う人区分ごとの設定
		if( null == res.tiMeetingPersonKbn ) {
			j$('#tiMeetingKbnInput').val( 0 );
			j$('#tiMeetingPersonSelected').css( "display", "none" );
			j$('#tiMeetingPersonInput').css( "display", "none" );
			j$('#tiMeetingPersonSelected').val( "" );
			j$('#tiMeetingKbnInput').val( "" );
		} else if( "1" == res.tiMeetingPersonKbn ){
			
			j$('#tiMeetingKbnInput').val( res.tiMeetingPersonKbn );
			j$('#tiMeetingPersonSelected').css( "display", "" );
			j$('#tiMeetingPersonSelected').val( res.tiMeetingPersonSelected );
			j$('#tiMeetingPersonInput').css( "display", "none" );
			j$('#tiMeetingPersonInput').val( "" );
			
		} else if( "2" == res.tiMeetingPersonKbn ){
			
			j$('#tiMeetingKbnInput').val( res.tiMeetingPersonKbn );
			j$('#tiMeetingPersonSelected').css( "display", "none" );
			j$('#tiMeetingPersonSelected').val( "" );
			j$('#tiMeetingPersonInput').css( "display", "" );
			if( res.tiMeetingPerson == null ) {
				j$('#tiMeetingPersonInput').val( "" );
			} else {
				j$('#tiMeetingPersonInput').val( res.tiMeetingPerson );
			}
		}
		
		// 公開区分
		if( null == res.tiOpenKbn ) {
			j$('#tiOpenKbnInput').val( 0 );
		} else {
			j$('#tiOpenKbnInput').val( res.tiOpenKbn );
		}
		
		// アラート通知設定
		if( false == res.tiAlertKbn ) {
			j$('#tiAlertKbnInput').attr( 'checked', false )
		} else {
			j$('#tiAlertKbnInput').attr( 'checked', true )
		}
		
		// 更新処理に必要な値
		j$('#tiId').val( res.tiId );
		j$('#timestampStr').val( res.timestampStr );
		
		// 表示ボタン変更
		j$('#doInsert').css( "display", "none" );
		j$('#doUpdate').css( "display", "" );
		j$('#updateBtnDispFlg').val( true );
	}
	
	// パラメータ設定
	var param = { "targetTiIdAjaxParam":tiId };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma051_hmma05100Page_ajaxChangeUpdTarget, param );
}

/**
 * 日付選択時処理
 * args："yyyy,MM,dd"
 */
function checkDate( type, args, obj ) {
	
	// 入力項目初期化
	initInputData();
	
	// 該当日付のToDoリストを取得
	settingDispToDoInfo( args.toString() );

	return;
}

/**
 * ToDo表示対象ユーザ選択時
 */
function selectTargetUser( dto ) {
	
	// 検索オブジェクト非表示
	j$('#searchObj').css( "display", "none" );
	// ユーザ一覧表示テーブル削除
	clearTable( "haUserTable" );
	// ToDoリスト取得
	j$('#targetHaUserId').val( dto.haUserId );
	j$('#targetHaUserName').html( dto.haUserName );
	settingDispToDoInfo( j$('#nowDispDate').val() );
	
	// 入力項目初期化
	initInputData();
	// 入力項目を入力不可にする。
	setInputObjDisabled( "disabled" );
}

/**
 * 会う人入力区分コンボボックスのchangeイベント
 */
function tiMeetingKbnInputChange() {
	
	// 会う人入力区分コンボボックスのchangeイベント
	var selValue = j$('#tiMeetingKbnInput').val();
	
	if( 1 == selValue ) {
		
		j$('#tiMeetingPersonInput').css( "display", "none" );
		
		var ret = openModalDialog( './hmma05103.html', '840px', '1040px' );
		
		if( null != ret ) {
			var strs = ret.split(',');
			j$('#tiMeetingKokyakuCd').val( strs[0] );
			j$('#tiMeetingPersonSelected').val( strs[1] );
			j$('#tiMeetingPersonSelected').css( "display", "" );
		}
		
	} else if( 2 == selValue ) {
		
		j$('#tiMeetingPersonInput').val( "" );
		j$('#tiMeetingPersonInput').css( "display", "" );
		j$('#tiMeetingPersonSelected').css( "display", "none" );
		
	} else {
		
		j$('#tiMeetingPersonInput').css( "display", "none" );
		j$('#tiMeetingPersonSelected').css( "display", "none" );
	}
}

/**
 * 前へリンク押下時イベント
 */
function prevDayClick() {
	
	var ymd = j$('#nowDispDate').val().split(",");
	var year = ymd[0];
	var month = ymd[1];
	var day = ymd[2];
	var date = new Date( year + "/" + month + "/" + day );
	date = new Date( date.getFullYear(), date.getMonth(), date.getDate() - 1 );
	var myYear = date.getFullYear();
	var myMonth = date.getMonth() + 1;
	var myDate = date.getDate();
	var param = myYear + "," + myMonth + "," + myDate + ",";
	
	// カレンダー再表示
	settingYuiCalendar( param );
	// ToDoリスト表示
	settingDispToDoInfo( param );
}

/**
 * 次へリンク押下時イベント
 */
function nextDayClick() {
	
	var ymd = j$('#nowDispDate').val().split(",");
	var year = ymd[0];
	var month = ymd[1];
	var day = ymd[2];
	var date = new Date( year + "/" + month + "/" + day );
	date = new Date( date.getFullYear(), date.getMonth(), date.getDate() + 1 );
	var myYear = date.getFullYear();
	var myMonth = date.getMonth() + 1;
	var myDate = date.getDate();
	var param = myYear + "," + myMonth + "," + myDate + ",";
	
	// カレンダー再表示
	settingYuiCalendar( param );
	// ToDoリスト表示
	settingDispToDoInfo( param );
}

/**
 * 個人ボタン押下時イベント
 */
function selfToDoClick() {
	
	// 個人・全社ボタン表示変更
	j$('#selfToDo').css( "font-weight", "bold" );
	j$('#otherToDo').css( "font-weight", "normal" );
	
	// 検索条件入力項目初期化
	j$('#searchObj').css( "display", "none" );
	j$('#haUserGrpCdSearch').val( "0" );
	j$('#haUserNameSeacrh').val( "" );
	
	// rowを全て削除（tbodyごとは出来ないっぽい）
	clearTable( "haUserTable" );
	
	// ToDo検索
	j$('#targetHaUserId').val( '' );
	settingDispToDoInfo( j$('#nowDispDate').val() );
	
	// 対象ユーザ情報をログイン者に切り替える
	j$('#targetHaUserId').val( j$('#loginUserId').val() );
	j$('#targetHaUserName').html( j$('#loginUserName').val() );
	
	// 入力項目を入力可にする。
	setInputObjDisabled( "" );
}

/**
 * 全社ボタン押下時イベント
 */
function otherToDoClick() {
	
	j$('#selfToDo').css( "font-weight", "normal" );
	j$('#otherToDo').css( "font-weight", "bold" );
	j$('#searchObj').css( "display", "" );
}

/**
 * 各ボタン押下時の共通処理
 */
function btnClickCommon() {
	j$('#messageDisp').css( "display", "none" );
}

/**
 * 入力項目の活性・不活性化
 */
function setInputObjDisabled( param ) {
	
	j$('#doUpdDisposeYet').attr( "disabled", param );
	j$('#doUpdDisposeAlready').attr( "disabled", param );
	j$('#doDelTodo').attr( "disabled", param );
	j$('#addToDoInfo').attr( "disabled", param );
	j$('#tiImportantKbnInput').attr( "disabled", param );
	j$('#tiTextInput').attr( "disabled", param );
	j$('#tiActionKbnInput').attr( "disabled", param );
	j$('#tiMeetingKbnInput').attr( "disabled", param );
	j$('#tiMeetingPersonSelected').attr( "disabled", param );
	j$('#tiMeetingPersonInput').attr( "disabled", param );
	j$('#tiOpenKbnInput').attr( "disabled", param );
	j$('#tiAlertKbnInput').attr( "disabled", param );
	j$('#doInsert').attr( "disabled", param );
	j$('#doUpdate').attr( "disabled", param );
}

/**
 * 入力項目初期化
 */
function initInputData() {
	
	// 入力項目初期化
	j$('#tiImportantKbnInput').val( 2 );
	j$('#tiTextInput').val( '' );
	j$('#tiActionKbnInput').val( '' );
	j$('#tiMeetingKbnInput').val( '' );
	j$('#tiMeetingPersonSelected').val( '' );
	j$('#tiMeetingPersonInput').val( '' );
	j$('#tiMeetingKokyakuCd').val( '' );
	j$('#tiOpenKbnInput').val( '1' );
	j$('#tiAlertKbnInput').attr( 'checked', false );
	j$('#tiMeetingPersonSelected').css( "display", "none" );
	j$('#tiMeetingPersonInput').css( "display", "none" );
	
	// 一覧の行の色指定を解除
	j$("table.tbl1 tr").css( "background", "#ffffff" );
	
	// エラーメッセージ初期化
	j$('#tiTextInputErrors').html( "" );
	j$('#tiMeetingPersonInputErrors').html( "" );
	
	// 表示ボタン変更
	j$('#doInsert').css( "display", "" );
	j$('#doUpdate').css( "display", "none" );
}

/*----------------------------------------------*/
/* 入力内容評価												　				*/
/*----------------------------------------------*/
/**
 * validation
 */
function validateInputData() {
	
	// エラーメッセージ初期化
	j$('#tiTextInputErrors').html( "" );
	j$('#tiMeetingPersonInputErrors').html( "" );
	
	var flg = true;
	
	// 本文必須入力チェック
	var tiTextInput = j$('#tiTextInput').val();
	if( hm_validator_required( tiTextInput ) == false ) {
		j$('#tiTextInputErrors').html( "値を入力してください(本文)" );
		flg = false;
	} else {
		if( hm_validator_length( tiTextInput, 2000 ) == false ) {
			j$('#tiTextInputErrors').html( "[本文]入力できる文字数（2,000文字）を超えています。" );
			flg = false;
		}
	}
	
	// 会う人入力内容チェック
	var tiMeetingPersonInput = j$('#tiMeetingPersonInput').val();
	if( hm_validator_length( tiMeetingPersonInput, 100 ) == false ) {
		j$('#tiMeetingPersonInputErrors').html( "[会う人]入力できる文字数（100文字）を超えています。" );
		flg = false;
	}
	
	return flg;
}