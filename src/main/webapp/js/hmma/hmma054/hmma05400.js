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

		// 各表示項目設定
		settingDispData( j$('#selectedDate').val() );

		// 時刻の入力オブジェクトの設定
		settingDhtmlXCombo();

		// 各イベントの関連付け
		settingEvent();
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
 * 時刻の入力オブジェクトの設定
 */
function settingDhtmlXCombo() {

	// 時間入力コンボボックスの設定
	window.dhx_globalImgPath="../../../img/jquery/dhtmlxCombo/";
	dhtmlXComboFromSelect("drtTaskTimeHourInput");
	dhtmlXComboFromSelect("drtTaskTimeMinuteInput");
}

/**
 * 各イベントの関連付け
 */
function settingEvent() {

	// 会う人入力区分コンボボックスのchangeイベント
	j$('#drtMeetingPersonKbnInput').change(
		function() {
			drtMeetingPersonKbnInputChange();
			btnClickCommon();
		}
	)

	// 個人ボタン押下時イベント
	j$('#selfReport').click(
		function() {
			// 入力項目初期化
			initInputData();
			selfReportClick();
			btnClickCommon();
		}
	)
	// 全社ボタン押下時イベント
	j$('#otherReport').click(
		function() {
			otherReportClick();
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

	// タスク新規作成ボタン押下時イベント
	j$('#newTask').click(
		function() {
			btnClickCommon();
			initInputData();
		}
	)

	// タスク登録ボタン押下時イベント
	j$('#addTask').click(
		function() {
			var flg = validateInputTaskData();
			if( flg == false ) {
				return;
			}
			btnClickCommon();
			addTask();
			initInputData();
		}
	)

	// タスク更新ボタン押下時イベント
	j$('#updTask').click(
		function() {
			var flg = validateInputTaskData();
			if( flg == false ) {
				return;
			}
			btnClickCommon();
			updTask();
			initInputData();
		}
	)

	// 報告事項更新ボタン押下時イベント
	j$('#doUpdateDr').click(
		function() {
			return updateConfirm();
		}
	)

	// フィードバック更新ボタン押下時イベント
	j$('#doUpdateDrResponse').click(
		function() {
			var flg = validateInputReportData();
			if( flg == false ) {
				return false;
			}
			setEditTime();
			return updateConfirm();
		}
	)

	// フィードバック更新ボタン押下時イベント
	j$('#outputReportPdf').click(
		function() {
			return outputReportPdf();
		}
	)
}

/**
 * 会う人入力区分コンボボックスのchangeイベント
 */
function drtMeetingPersonKbnInputChange() {

	// 会う人入力区分コンボボックスのchangeイベント
	var selValue = j$('#drtMeetingPersonKbnInput').val();

	if( 1 == selValue ) {

		j$('#drtMeetingPersonInput').css( "display", "none" );

		var ret = openModalDialog( './hmma05402.html', '840px', '1040px' );

		if( null != ret ) {
			var strs = ret.split(',');
			j$('#drtMeetingKokyakuCd').val( strs[0] );
			j$('#drtMeetingPersonSelected').val( strs[1] );
			j$('#drtMeetingPersonSelected').css( "display", "" );
		}

	} else if( 2 == selValue ) {

		j$('#drtMeetingPersonInput').val( "" );
		j$('#drtMeetingKokyakuCd').val( "" );
		j$('#drtMeetingPersonInput').css( "display", "" );
		j$('#drtMeetingPersonSelected').css( "display", "none" );

	} else {

		j$('#drtMeetingPersonInput').val( "" );
		j$('#drtMeetingKokyakuCd').val( "" );
		j$('#drtMeetingPersonInput').css( "display", "none" );
		j$('#drtMeetingPersonSelected').css( "display", "none" );
	}
}

/*----------------------------------------------*/
/* ajax											　　								*/
/*----------------------------------------------*/
/**
 * ユーザ検索
 */
function searchHaUser() {

	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxSelectHaUser( res ) {

		// ユーザ一覧表示テーブル作成
		makeHaUserInfoTable( res );
	}

	// パラメータ設定
	var param = { "haUserGrpCdAjaxParam":j$('#haUserGrpCdSearch').val(), "haUserNameAjaxParam":j$('#haUserNameSeacrh').val() };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxSelectHaUser, param );
}

/**
 * 各表示項目設定
 */
function settingDispData( targetDate ) {

	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxSelectTargetReport( res ) {

		// 表示対象日
		var array = targetDate.split(",");
		if( array.length >= 3 ) {
			var year = array[0];
			var month = array[1];
			var day = array[2];
		} else {
			return;
		}
		var date = new Date( year, month-1, day );
		var weeks = new Array( "日","月","火","水","木","金","土" );
		var week = date.getDay();
		var dispDate = year + "年" + month + "月" + day + "日" + "(" + weeks[week] + ")";
		j$('#dispDate').html( dispDate );

		if( res.reportCd == null ) {
			j$('#reportCd').val( '' );
		} else {
			j$('#reportCd').val( res.reportCd );
		}

		// 該当日報データ表示
		dispTargetReportData( res );
	}

	// パラメータ設定
	var param = { "selectedDate":targetDate, "targetHaUserIdAjaxParam":j$('#targetHaUserId').val() };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxSelectTargetReport, param );
}

/*----------------------------------------------*/
/* 動的要素処理							　　								*/
/*----------------------------------------------*/
/**
 * ユーザ一覧表示テーブル作成
 */
function makeHaUserInfoTable( haUserList ) {

	// rowを全て削除（tbodyごとは出来ないっぽい）
	clearTable( "haUserTable" );

	// 一覧の値を入れ替え
	var listLength = haUserList.length;
	for( i=0; i<listLength; i++ ) {
 		var dto = haUserList[i];
		// 一行追加
		appendHaUserInfoTableRow( dto );
	}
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
  trElement.id = dto.reportTaskCd;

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
 * 作業タスク一覧に追加
 */
function addReportTaskTblRow( dto ) {

	// table
	var tableElement = document.getElementById( "reportTable" );
	// tbody
	var tbodyElement = document.createElement( "tbody" );
  // tableにtbodyを追加
  tableElement.appendChild( tbodyElement );
	// tr
  var trElement = document.createElement( "tr" );
  trElement.id = dto.reportTaskCd;

	// td
	// 時間
  var tdElementTime = document.createElement( "td" );
  tdElementTime.style.width = "10%";
  var textNodeTimeHour = document.createTextNode( dto.drtTaskTimeStrHour + "時間" + dto.drtTaskTimeStrMinute + "分" );
  tdElementTime.appendChild( textNodeTimeHour );
  // 行動区分
  var tdElementActionKbn = document.createElement( "td" );
  tdElementActionKbn.style.width = "15%";
  var actionKbnStr = '';
  if( dto.drtActionKbnStr != null ) {
  	actionKbnStr = dto.drtActionKbnStr;
  }
  var textNodeActionKbn = document.createTextNode( actionKbnStr );
  tdElementActionKbn.appendChild( textNodeActionKbn );
  // 会った人
  var tdElementMeetingPerson = document.createElement( "td" );
  tdElementMeetingPerson.style.width = "15%";
  if( null == dto.drtMeetingPersonKbn ) {
	} else if( "1" == dto.drtMeetingPersonKbn ) {
		var textNodeMeetingPerson = document.createTextNode( dto.drtMeetingKokyakuStr );
		tdElementMeetingPerson.appendChild( textNodeMeetingPerson );
	} else if( "2" == dto.drtMeetingPersonKbn ) {
		var textNodeMeetingPerson = document.createTextNode( dto.drtMeetingPerson );
		tdElementMeetingPerson.appendChild( textNodeMeetingPerson );
	}
	// 本文
  var tdElementText = document.createElement( "td" );
  tdElementText.style.width = "50%";
  if( j$('#targetHaUserId').val() == j$('#loginUserId').val() ) {
	  var aNode = document.createElement( "a" );
		aNode.setAttribute( "id", "textLink" );
		aNode.className = 'ajaxLink';
		// 本文リンクに対するクリックイベント設定 ブラウザ毎の判別
		var eventHandler = "setTarget(" + dto.reportTaskCd + ")";
		if( navigator.appName == "Microsoft Internet Explorer" || navigator.userAgent.indexOf( "MSIE" ) != -1 ) {
			aNode.setAttribute( "onclick", new Function( eventHandler ) );
		} else {
			aNode.setAttribute( "onclick", eventHandler );
		}
		var textNodeText = document.createTextNode( dto.drtText );
		aNode.appendChild( textNodeText );
	  tdElementText.appendChild( aNode );
  } else {
  	var textNodeText = document.createTextNode( dto.drtText );
	  tdElementText.appendChild( textNodeText );
  }
  // 削除ボタン
  var tdElementDeleteBtn = document.createElement( "td" );
  tdElementDeleteBtn.style.width = "10%";
  var btnElementDelete = document.createElement( "input" );
  btnElementDelete.id = "delReportTask";
  btnElementDelete.setAttribute( 'type', 'button' );
  btnElementDelete.setAttribute( 'value', '削除' );
  if( j$('#targetHaUserId').val() != j$('#loginUserId').val() ) {
  	btnElementDelete.setAttribute( 'disabled', 'true' );
  }
  tdElementDeleteBtn.appendChild( btnElementDelete );
  // ボタンクリックイベント
  btnElementDelete.onclick = function() {
  	delTask( dto.reportCd, dto.reportTaskCd, dto.timestampStr );
  };
  // 日報タスクコード
  var hiddenElementReportTaskCd = document.createElement( "input" );
  hiddenElementReportTaskCd.setAttribute( 'type', 'hidden' );
  hiddenElementReportTaskCd.setAttribute( 'value', dto.reportTaskCd );
  tdElementDeleteBtn.appendChild( hiddenElementReportTaskCd );
  // 更新時間文字列
  var hiddenElementTimestampStr = document.createElement( "input" );
  hiddenElementTimestampStr.setAttribute( 'type', 'hidden' );
  hiddenElementTimestampStr.setAttribute( 'value', dto.timestampStr );
  tdElementDeleteBtn.appendChild( hiddenElementTimestampStr );

  // trにtdを追加
  trElement.appendChild( tdElementTime );
  trElement.appendChild( tdElementActionKbn );
  trElement.appendChild( tdElementMeetingPerson );
  trElement.appendChild( tdElementText );
  trElement.appendChild( tdElementDeleteBtn );

  // tbodyにtrを追加
  tbodyElement.appendChild( trElement );
}

/**
 * 該当ユーザの該当日の日報データを表示する。
 */
function dispTargetReportData( drJsonDto ) {
	// 日報情報表示設定
	// 出勤時間
	if( null != drJsonDto.drAttendanceTimeStr ) {
		j$('#attendanceTimeDisp').html( drJsonDto.drAttendanceTimeStr );
	} else {
		j$('#attendanceTimeDisp').html( '--' );
	}
	// 退勤時間
	if( null != drJsonDto.drGoHomeTimeStr ) {
		j$('#goHomeTimeDisp').html( drJsonDto.drGoHomeTimeStr );
	} else {
		j$('#goHomeTimeDisp').html( '--' );
	}
	// コンボボックスの再作成時、描画でもたつくので作成中は非表示とする。
	if( j$('#targetHaUserId').val() != j$('#loginUserId').val() ) {
		j$('#attendanceTimeInputDom').css( "display", "none" );
	}
	// 他人のデータの場合、出勤・退勤時間の入力項目設定。
	// 出勤時間
	remakeDhtmlXCombo( drJsonDto.drAttendanceTimeHourInputList, drJsonDto.drAttendanceTimeMinuteInputList, 'drAttendanceTimeHourInputDom', 'drAttendanceTimeHourInput', 'drAttendanceTimeMinuteInputDom', 'drAttendanceTimeMinuteInput' );
	// 退勤時間
	remakeDhtmlXCombo( drJsonDto.drGoHomeTimeHourInputList, drJsonDto.drGoHomeTimeMinuteInputList, 'drGoHomeTimeHourInputDom', 'drGoHomeTimeHourInput', 'drGoHomeTimeMinuteInputDom', 'drGoHomeTimeMinuteInput' );
	if( j$('#targetHaUserId').val() != j$('#loginUserId').val() ) {
		j$('#attendanceTimeInputDom').css( "display", "inline" );
	}
	// ToDo達成率
	if( null != drJsonDto.drAchievementRate ) {
		j$('#drAchievementRate').html( drJsonDto.drAchievementRate + '％' );
	} else {
		j$('#drAchievementRate').html( '-％' );
	}
	// 報告事項
	if( null != drJsonDto.drText ) {
		j$('#drTextInput').val( drJsonDto.drText );
	} else {
		j$('#drTextInput').val( '' );
	}
	// フィードバック
	if( null != drJsonDto.drResponse ) {
		j$('#drResponseInput').val( drJsonDto.drResponse );
	} else {
		j$('#drResponseInput').val( '' );
	}
	// 更新日付
	if( null != drJsonDto.timestampStr ) {
		j$('#timestampStrDr').val( drJsonDto.timestampStr );
	} else {
		j$('#timestampStrDr').val( '' );
	}
	// タスク一覧表示設定
	// タスク一覧テーブル削除
	clearTable( "reportTable" );
	// 一覧の値を入れ替え
	var listLength = drJsonDto.drtJsonList.length;
	for( i=0; i<listLength; i++ ) {
 		var dto = drJsonDto.drtJsonList[i];
		// 一行追加
		addReportTaskTblRow( dto );
	}
}


/*----------------------------------------------*/
/* 画面操作イベント										　				*/
/*----------------------------------------------*/
/**
 * 更新対象タスク選択時処理
 */
function setTarget( reportTaskCd ) {

	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxChangeUpdTarget( res ) {

		// エラーメッセージ初期化
		j$('#drAttendanceTimeHourInputErrors').html( "" );
		j$('#drAttendanceTimeMinuteInputErrors').html( "" );
		j$('#drGoHomeTimeHourInputErrors').html( "" );
		j$('#drGoHomeTimeMinuteInputErrors').html( "" );
		j$('#drtTaskTimeHourInputErrors').html( "" );
		j$('#drtTaskTimeMinuteInputErrors').html( "" );
		j$('#drtMeetingPersonInputErrors').html( "" );
		j$('#drtTextInputErrors').html( "" );

		// 選択した行の背景色を変更する
		j$("table.tbl1 tr").css( "background", "#ffffff" );
		j$("table.tbl1").find("#"+res.reportTaskCd).css( "background", "#ffc125" );

		// 時間入力設定
		remakeDhtmlXCombo( res.drtTaskTimeHourInputList, res.drtTaskTimeMinuteInputList, 'hourInputDom', 'drtTaskTimeHourInput', 'minuteInputDom', 'drtTaskTimeMinuteInput' );
		// 各入力フォーム初期値設定
		j$('#drtTextInput').val( res.drtText );
		if( null == res.drtActionKbn ) {
			j$('#drtActionKbnInput').val( '' );
		} else {
			j$('#drtActionKbnInput').val( res.drtActionKbn );
		}
		// 会う人区分ごとの設定
		if( null == res.drtMeetingPersonKbn || '' == res.drtMeetingPersonKbn ) {
			j$('#drtMeetingPersonKbnInput').val( 0 );
			j$('#drtMeetingPersonSelected').css( "display", "none" );
			j$('#drtMeetingPersonInput').css( "display", "none" );
			j$('#drtMeetingPersonSelected').val( "" );
			j$('#drtMeetingPersonKbnInput').val( "" );
			j$('#drtMeetingKokyakuCd').val( null );
		} else if( "1" == res.drtMeetingPersonKbn ){

			j$('#drtMeetingPersonKbnInput').val( res.drtMeetingPersonKbn );
			j$('#drtMeetingPersonSelected').css( "display", "" );
			j$('#drtMeetingPersonSelected').val( res.drtMeetingKokyakuStr );
			j$('#drtMeetingKokyakuCd').val( res.drtMeetingKokyakuCd );
			j$('#drtMeetingPersonInput').css( "display", "none" );
			j$('#drtMeetingPersonInput').val( "" );

		} else if( "2" == res.drtMeetingPersonKbn ){

			j$('#drtMeetingPersonKbnInput').val( res.drtMeetingPersonKbn );
			j$('#drtMeetingPersonSelected').css( "display", "none" );
			j$('#drtMeetingPersonSelected').val( "" );
			j$('#drtMeetingKokyakuCd').val( null );
			j$('#drtMeetingPersonInput').css( "display", "" );
			if( res.drtMeetingPerson == null ) {
				j$('#drtMeetingPersonInput').val( "" );
			} else {
				j$('#drtMeetingPersonInput').val( res.drtMeetingPerson );
			}
		}

		// 更新処理に必要な値
		j$('#reportTaskCd').val( res.reportTaskCd );
		j$('#timestampStr').val( res.timestampStr );

		// 表示ボタン変更
		j$('#addTask').css( "display", "none" );
		j$('#updTask').css( "display", "" );
		j$('#updateBtnDispFlg').val( true );
	}

	// パラメータ設定
	var param = { "targetReportTaskCdAjaxParam":reportTaskCd };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxChangeUpdTarget, param );
}

/**
 * dhtmlXComboオブジェクト再作成
 */
function remakeDhtmlXCombo( hourList, minuteList, hourDomId, hourInputId, minuteDomId, minuteInputId ) {
	j$(hourDomId).css( "display", "none" );
	j$(minuteDomId).css( "display", "none" );
	var hourInputDom = document.getElementById( hourDomId );
	if( null != hourInputDom.firstChild ) {
	 	hourInputDom.removeChild( hourInputDom.firstChild );
	 	var selectElementTime = document.createElement( "select" );
	 	selectElementTime.id = hourInputId;
	 	selectElementTime.style.width = "40px";
	 	var rescnt = hourList.length;
    for(var i = 0; i < rescnt; i++){
    	selectElementTime.options[i] = new Option(hourList[i].label,hourList[i].value)
    }
	  hourInputDom.appendChild( selectElementTime );
	}
	var minuteInputDom = document.getElementById( minuteDomId );
	if( null != minuteInputDom.firstChild ) {
	 	minuteInputDom.removeChild( minuteInputDom.firstChild );
	 	var selectElementTime = document.createElement( "select" );
	 	selectElementTime.id = minuteInputId;
	 	selectElementTime.style.width = "40px";
    var rescnt = minuteList.length;
    for(var i = 0; i < rescnt; i++){
    	selectElementTime.options[i] = new Option(minuteList[i].label,minuteList[i].value)
    }
	  minuteInputDom.appendChild( selectElementTime );
	}
	dhtmlXComboFromSelect( hourInputId );
	dhtmlXComboFromSelect( minuteInputId );
	j$(hourDomId).css( "display", "inline" );
	j$(minuteDomId).css( "display", "inline" );
}

/**
 * 日付選択時処理
 * args："yyyy,MM,dd"
 */
function checkDate( type, args, obj ) {

	// 各表示項目設定
	settingDispData( args.toString() );
	j$('#selectedDate').val( args.toString() );

	// 入力項目初期化
	initInputData();
	// 各ボタン押下時の共通処理
	btnClickCommon();

	return;
}

/**
 * 個人ボタン押下時イベント
 */
function selfReportClick() {

	// 個人・全社ボタン表示変更
	j$('#selfReport').css( "font-weight", "bold" );
	j$('#otherReport').css( "font-weight", "normal" );

	// 検索条件入力項目初期化
	j$('#searchObj').css( "display", "none" );
	j$('#haUserGrpCdSearch').val( "0" );
	j$('#haUserNameSeacrh').val( "" );

	// rowを全て削除（tbodyごとは出来ないっぽい）
	clearTable( "haUserTable" );

	// 対象ユーザ情報をログイン者に切り替える
	j$('#targetHaUserId').val( j$('#loginUserId').val() );
	j$('#targetHaUserName').html( j$('#loginUserName').val() );

	// 日報検索
	settingDispData( j$('#selectedDate').val() );

	// 入力項目 表示・活性化
	j$('#inputObjDom').css( "display", "" );
	j$('#doUpdateDr').css( "display", "" );
	j$('#doUpdateDrResponse').css( "display", "none" );
	j$('#drTextInput').attr( "readonly", "" );
	j$('#drResponseInput').attr( "readonly", "readolnly" );
	j$('#attendanceTimeDispDom').css( "display", "inline" );
	j$('#attendanceTimeInputDom').css( "display", "none" );

	// 入力項目を入力可にする。
	setInputObjDisabled( "" );
}

/**
 * 全社ボタン押下時イベント
 */
function otherReportClick() {

	j$('#selfReport').css( "font-weight", "normal" );
	j$('#otherReport').css( "font-weight", "bold" );
	j$('#searchObj').css( "display", "" );
}

/**
 * 各ボタン押下時の共通処理
 */
function btnClickCommon() {
	j$('#messageDisp').css( "display", "none" );
}

/**
 * 日報表示対象ユーザ選択時
 */
function selectTargetUser( dto ) {

	// ユーザ一覧表示テーブル削除
	clearTable( "haUserTable" );
	// 日報データ取得
	j$('#targetHaUserId').val( dto.haUserId );
	j$('#targetHaUserName').html( dto.haUserName );
	settingDispData( j$('#selectedDate').val() );

	// 入力項目 非表示・不活性化
	j$('#inputObjDom').css( "display", "none" );
	j$('#doUpdateDr').css( "display", "none" );
	j$('#doUpdateDrResponse').css( "display", "" );
	j$('#drTextInput').attr( "readonly", "readonly" );
	j$('#drResponseInput').attr( "readonly", "" );
	j$('#attendanceTimeDispDom').css( "display", "none" );
	j$('#attendanceTimeInputDom').css( "display", "inline" );

	// 入力項目を入力不可にする。
	setInputObjDisabled( "disabled" );
}

/**
 * 入力項目の活性・不活性化
 */
function setInputObjDisabled( param ) {

}

/**
 * 入力項目初期化
 */
function initInputData() {

	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxGetTimeInputList( res ) {

		remakeDhtmlXCombo( res.drtTaskTimeHourInputList, res.drtTaskTimeMinuteInputList, 'hourInputDom', 'drtTaskTimeHourInput', 'minuteInputDom', 'drtTaskTimeMinuteInput' );
		j$('#drtActionKbnInput').val( '' );
		j$('#drtMeetingPersonKbnInput').val( '' );
		j$('#drtMeetingPersonSelected').val( '' );
		j$('#drtMeetingPersonInput').val( '' );
		j$('#drtMeetingKokyakuCd').val( "" );
		j$('#drtTextInput').val( '' );
		j$('#drtMeetingPersonSelected').css( "display", "none" );
		j$('#drtMeetingPersonInput').css( "display", "none" );
		j$('#drtMeetingPersonInput').css( "display", "none" );
		j$('#reportTaskCd').val( "" );
		j$('#timestampStr').val( "" );

		// 一覧の行の色指定を解除
		j$("table.tbl1 tr").css( "background", "#ffffff" );

		// エラーメッセージ初期化
		j$('#drAttendanceTimeHourInputErrors').html( "" );
		j$('#drAttendanceTimeMinuteInputErrors').html( "" );
		j$('#drGoHomeTimeHourInputErrors').html( "" );
		j$('#drGoHomeTimeMinuteInputErrors').html( "" );
		j$('#drtTaskTimeHourInputErrors').html( "" );
		j$('#drtTaskTimeMinuteInputErrors').html( "" );
		j$('#drtTextInputErrors').html( "" );
		j$('#drtMeetingPersonInputErrors').html( "" );

		// 表示ボタン変更
		j$('#addTask').css( "display", "" );
		j$('#updTask').css( "display", "none" );
	}

	// サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxGetTimeInputList );
}

/**
 * タスク登録
 */
function addTask() {

	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxInsReportTask( res ) {

		// 作業一覧テーブルに追加
		addReportTaskTblRow( res );

		j$('#timestampStrDr').val();
	}

	// パラメータ設定
	var param = {
		"drtTaskTimeHourAjaxParam":j$("input.dhx_combo_input").get(4).value,
		"drtTaskTimeMinuteAjaxParam":j$("input.dhx_combo_input").get(5).value,
		"drtActionKbnAjaxParam":j$('#drtActionKbnInput').val(),
		"drtMeetingPersonKbnAjaxParam":j$('#drtMeetingPersonKbnInput').val(),
		"drtMeetingPersonAjaxParam":j$('#drtMeetingPersonInput').val(),
		"drtMeetingKokyakuCdAjaxParam":j$('#drtMeetingKokyakuCd').val(),
		"drtTextAjaxParam":j$('#drtTextInput').val(),
		"reportTaskCdAjaxParam":j$('#reportTaskCd').val(),
		"dispTargetReportCdAjaxParam":j$('#reportCd').val(),
		"selectedDate":j$('#selectedDate').val()
		};

  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxInsReportTask, param );
}

/**
 * タスク更新
 */
function updTask() {

	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxUpdateReportTask( res ) {

		// 該当日報データ表示
		dispTargetReportData( res );
	}

	// パラメータ設定
	var param = {
		"drtTaskTimeHourAjaxParam":j$("input.dhx_combo_input").get(4).value,
		"drtTaskTimeMinuteAjaxParam":j$("input.dhx_combo_input").get(5).value,
		"drtActionKbnAjaxParam":j$('#drtActionKbnInput').val(),
		"drtMeetingPersonKbnAjaxParam":j$('#drtMeetingPersonKbnInput').val(),
		"drtMeetingPersonAjaxParam":j$('#drtMeetingPersonInput').val(),
		"drtMeetingKokyakuCdAjaxParam":j$('#drtMeetingKokyakuCd').val(),
		"drtTextAjaxParam":j$('#drtTextInput').val(),
		"reportTaskCdAjaxParam":j$('#reportTaskCd').val(),
		"dispTargetReportCdAjaxParam":j$('#reportCd').val(),
		"selectedDate":j$('#selectedDate').val(),
		"timestampStr":j$('#timestampStr').val()
		};

  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxUpdateReportTask, param );
}

/**
 * タスク削除ボタン押下時処理
 */
function delTask( reportCd, reportTaskCd, timestampStr ) {

	// 削除確認
	if( false == deleteConfirm() ) {
		return;
	}


	// Ajaxレスポンス
	function hmma_hmma054_hmma05400Page_ajaxDeleteReportTask( res ) {

		// 該当日報データ表示
		dispTargetReportData( res );
	}

	// パラメータ設定
	var param = {
		"dispTargetReportCdAjaxParam":reportCd,
		"reportTaskCdAjaxParam":reportTaskCd,
		"timestampStr":timestampStr
		};
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma054_hmma05400Page_ajaxDeleteReportTask, param );
}

/**
 * PDF出力
 */
function outputReportPdf() {

	window.open(
		"./hmma05403.html?selectedDate=" + j$("#selectedDate").val() + "&targetHaUserId=" + j$("#targetHaUserId").val(),
		'_blank' );
}

/**
 * 入力された出勤退勤時間をhidden値に移す。
 */
function setEditTime() {

	j$("#drAttendanceTimeHourInputHidden").val( j$("input.dhx_combo_input").get(0).value );
	j$("#drAttendanceTimeMinuteInputHidden").val( j$("input.dhx_combo_input").get(1).value );
	j$("#drGoHomeTimeHourInputHidden").val( j$("input.dhx_combo_input").get(2).value );
	j$("#drGoHomeTimeMinuteInputHidden").val( j$("input.dhx_combo_input").get(3).value );
}

/*----------------------------------------------*/
/* 入力内容評価												　				*/
/*----------------------------------------------*/
/**
 * 日報データ入力内容validation
 */
function validateInputReportData() {

	// 結果
	var flg = true;

	// 出勤時間（hour）入力チェック
	var inputHour = j$("input.dhx_combo_input").get(0).value;
	var flgHourRequired = hm_validator_required( inputHour );
	if( flgHourRequired == false ) {
		j$('#drAttendanceTimeHourInputErrors').html( "値を入力してください(時間)" );
		flg = false;
	} else {
		var flgHourIsNumeric = hm_validator_isNumeric( inputHour );
		if( flgHourIsNumeric == false ) {
			j$('#drAttendanceTimeHourInputErrors').html( "時間：値(" + inputHour + ")は時間に変換できません。" );
			flg = false;
		} else {
			var flgHourIsNumericSize = hm_validator_isNumericSize( inputHour, 0, 24 );
			if( flgHourIsNumericSize == false ) {
				j$('#drAttendanceTimeHourInputErrors').html( "時間：値(" + inputHour + ")は0～23の範囲で入力してください。" );
				flg = false;
			}
		}
	}

	// 出勤時間（minute）入力チェック
	var inputMinute = j$("input.dhx_combo_input").get(1).value;
	var flgMinuteRequired = hm_validator_required( inputMinute );
	if( flgMinuteRequired == false ) {
		j$('#drAttendanceTimeMinuteInputErrors').html( "値を入力してください(分)" );
		flg = false;
	} else {
		var flgMinuteIsNumeric = hm_validator_isNumeric( inputMinute );
		if( flgMinuteIsNumeric == false ) {
			j$('#drAttendanceTimeMinuteInputErrors').html( "時間(分)：値(" + inputMinute + ")は時間に変換できません。" );
			flg = false;
		} else {
			var flgMinuteIsNumericSize = hm_validator_isNumericSize( inputMinute, 0, 60 );
			if( flgMinuteIsNumericSize == false ) {
				j$('#drAttendanceTimeMinuteInputErrors').html( "時間(分)：値(" + inputMinute + ")は0～59の範囲で入力してください。" );
				flg = false;
			}
		}
	}

	// 退勤時間（hour）入力チェック
	var inputHour = j$("input.dhx_combo_input").get(2).value;
	var flgHourRequired = hm_validator_required( inputHour );
	if( flgHourRequired == false ) {
		j$('#drGoHomeTimeHourInputErrors').html( "値を入力してください(時間)" );
		flg = false;
	} else {
		var flgHourIsNumeric = hm_validator_isNumeric( inputHour );
		if( flgHourIsNumeric == false ) {
			j$('#drGoHomeTimeHourInputErrors').html( "時間：値(" + inputHour + ")は時間に変換できません。" );
			flg = false;
		} else {
			var flgHourIsNumericSize = hm_validator_isNumericSize( inputHour, 0, 24 );
			if( flgHourIsNumericSize == false ) {
				j$('#drGoHomeTimeHourInputErrors').html( "時間：値(" + inputHour + ")は0～23の範囲で入力してください。" );
				flg = false;
			}
		}
	}

	// 退勤時間（minute）入力チェック
	var inputMinute = j$("input.dhx_combo_input").get(3).value;
	var flgMinuteRequired = hm_validator_required( inputMinute );
	if( flgMinuteRequired == false ) {
		j$('#drGoHomeTimeMinuteInputErrors').html( "値を入力してください(分)" );
		flg = false;
	} else {
		var flgMinuteIsNumeric = hm_validator_isNumeric( inputMinute );
		if( flgMinuteIsNumeric == false ) {
			j$('#drGoHomeTimeMinuteInputErrors').html( "時間(分)：値(" + inputMinute + ")は時間に変換できません。" );
			flg = false;
		} else {
			var flgMinuteIsNumericSize = hm_validator_isNumericSize( inputMinute, 0, 60 );
			if( flgMinuteIsNumericSize == false ) {
				j$('#drGoHomeTimeMinuteInputErrors').html( "時間(分)：値(" + inputMinute + ")は0～59の範囲で入力してください。" );
				flg = false;
			}
		}
	}

	return flg;
}

/**
 * タスク入力内容validation
 */
function validateInputTaskData() {

	// エラーメッセージ初期化
	j$('#drAttendanceTimeHourInputErrors').html( "" );
	j$('#drAttendanceTimeMinuteInputErrors').html( "" );
	j$('#drGoHomeTimeHourInputErrors').html( "" );
	j$('#drGoHomeTimeMinuteInputErrors').html( "" );
	j$('#drtTaskTimeHourInputErrors').html( "" );
	j$('#drtTaskTimeMinuteInputErrors').html( "" );
	j$('#drtTextInputErrors').html( "" );
	j$('#drtMeetingPersonInputErrors').html( "" );

	// 結果
	var flg = true;

	// 時間（hour）入力チェック
	var inputHour = j$("input.dhx_combo_input").get(4).value;
	var flgHourRequired = hm_validator_required( inputHour );
	if( flgHourRequired == false ) {
		j$('#drtTaskTimeHourInputErrors').html( "値を入力してください(時間)" );
		flg = false;
	} else {
		var flgHourIsNumeric = hm_validator_isNumeric( inputHour );
		if( flgHourIsNumeric == false ) {
			j$('#drtTaskTimeHourInputErrors').html( "時間：値(" + inputHour + ")は時間に変換できません。" );
			flg = false;
		} else {
			var flgHourIsNumericSize = hm_validator_isNumericSize( inputHour, 0, 24 );
			if( flgHourIsNumericSize == false ) {
				j$('#drtTaskTimeHourInputErrors').html( "時間：値(" + inputHour + ")は0～23の範囲で入力してください。" );
				flg = false;
			}
		}
	}

	// 時間（minute）入力チェック
	var inputMinute = j$("input.dhx_combo_input").get(5).value;
	var flgMinuteRequired = hm_validator_required( inputMinute );
	if( flgMinuteRequired == false ) {
		j$('#drtTaskTimeMinuteInputErrors').html( "値を入力してください(分)" );
		flg = false;
	} else {
		var flgMinuteIsNumeric = hm_validator_isNumeric( inputMinute );
		if( flgMinuteIsNumeric == false ) {
			j$('#drtTaskTimeMinuteInputErrors').html( "時間(分)：値(" + inputMinute + ")は時間に変換できません。" );
			flg = false;
		} else {
			var flgMinuteIsNumericSize = hm_validator_isNumericSize( inputMinute, 0, 60 );
			if( flgMinuteIsNumericSize == false ) {
				j$('#drtTaskTimeMinuteInputErrors').html( "時間(分)：値(" + inputMinute + ")は0～59の範囲で入力してください。" );
				flg = false;
			}
		}
	}

	// 内容入力チェック
	var drtTextInput = j$('#drtTextInput').val();
	if( hm_validator_required( drtTextInput ) == false ) {
		j$('#drtTextInputErrors').html( "値を入力してください(内容)" );
		flg = false;
	} else {
		if( hm_validator_length( drtTextInput, 2000 ) == false ) {
			j$('#drtTextInputErrors').html( "[内容]入力できる文字数（2,000文字）を超えています。" );
			flg = false;
		}
	}

	// 会う人入力内容チェック
	var drtMeetingPersonInput = j$('#drtMeetingPersonInput').val();
	if( hm_validator_length( drtMeetingPersonInput, 100 ) == false ) {
		j$('#drtMeetingPersonInputErrors').html( "[会う人]入力できる文字数（100文字）を超えています。" );
		flg = false;
	}

	return flg;
}
