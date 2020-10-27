/**
 * Chromeでの文字化け直し
 */
$(document).ready(
		function (){
//			$("select").css("font-family", "ＭＳ Ｐゴシック");
		}
);
/*-----------------------------*/
/*-シフトクリック時イベント		-*/
/*-----------------------------*/
/**
 * tdクリック時ダイアログ表示
 */
function userShiftClick(date,shiftIndex,userIndex,haUserName,haUserId){
	// 休日区分（出勤でなければ代入）
	$("#attendance").attr({value: document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":siHolidayKbn").value});
	// 備考(あればダイアログ表示)
	$("#shiftNote").text(document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":siNote").value);
	// ダイアログコンテント
	var $dialogContent = $("#shift_edit");
	// 日付表示
	$("#datePicker").html(date);
	// 日付入力非表示
	$("#inputDate").css({display:"none"});
	// ダイアログセット
	setDialog($dialogContent,shiftIndex,userIndex,date,haUserName,haUserId);
}

/**
 * 画面に表示
 */
function shiftIns( shiftIndex , userIndex , attendance , attendanceCd , note ){
	if(attendanceCd != 0){
		// 休日名
		document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":shiftName").innerHTML = attendance;
		// 休日コード
		document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":siHolidayKbn").value = attendanceCd;
		// 備考
		document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":siNote").value = note;
	}else{
		// 休日名
		document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":shiftName").innerHTML = "";
		// 休日コード
		document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":siHolidayKbn").value = "";
		// 備考
		document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+userIndex+":siNote").value = "";
	}
}

/**
 * 権限でダイアログの表示変更
 */
function setDialog($dialogContent,shiftIndex,userIndex,date,haUserName,haUserId){
	if($("#btnFlg").val() == "true"){
		// 販促ユーザリスト非表示
		$("#haUserLi").css({display:"none"});
		// 管理者以外メッセージ
		$("#notKanriMsg").css({display:"none"});
		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: true,												// モーダル型(falseでバック入力可)
			title:"シフト登録 " + haUserName,		// タイトル
			close: function() {								// 右上に閉じるボタン
			$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
			$dialogContent.hide();						//
		},
		buttons:{
			"キャンセル": function(){				// キャンセルボタン
			$dialogContent.dialog("close");
			shiftErros();										// エラーの中を空にする
		},
		"登録":function(){								// 登録ボタン
			// 休日区分表示
			var attendance = $('#attendance').children(':selected').text();
			// 休日区分value
			var attendanceCd = $('#attendance').children(':selected').val();
			// 備考
			var note = $("#shiftNote").val();
			// エラー判断
			var errors = error(note,attendanceCd);
			// エラーがなければダイアログ閉じる
			if(errors){
				// 画面表示
				shiftIns(shiftIndex,userIndex,attendance,attendanceCd,note);
				// 更新
				update(date,haUserId,attendanceCd,note);
				// ダイアログを閉じる
				$dialogContent.dialog("close");
				// エラーの中を空にする
				shiftErros();
			}
		}
		}
		}).show();
	}else{
		// 販促ユーザリスト非表示
		$("#haUserLi").css({display:"none"});
		// 管理者以外メッセージ
		$("#notKanriMsg").css({display:""});
		// 表示のみ。編集不可
		$("#attendance").attr({ disabled : true});
		$("#shiftNote").attr({ disabled : true});

		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: true,												// モーダル型(falseでバック入力可)
			title:"シフト登録 " + haUserName,		// タイトル
			close: function() {								// 右上に閉じるボタン
			$dialogContent.dialog("destroy");
			$dialogContent.hide();
		},
		buttons:{
			"キャンセル": function(){				// キャンセルボタン
			$dialogContent.dialog("close");
			// エラーの中を空にする
			shiftErros();
		}
		}
		}).show();
	}
}

/*-------------------------------*/
/*-日付クリック時イベント		-*/
/*-------------------------------*/
/**
 * td日付クリック時ダイアログ表示
 */
function userDateShiftClick(date,shiftIndex,listSize){
	// 休日区分（出勤でなければ代入）
	$("#attendance").attr({value: ""});
	// 備考(あればダイアログ表示)
	$("#shiftNote").text( "" );
	// ダイアログコンテント
	var $dialogContent = $("#shift_edit");
	// 開始日付表示
	$("#startDatePicker").val("");
	// 終了日付表示
	$("#endDatePicker").val("");
	// 日付表示
	$("#datePicker").html(date);
	// 日付入力非表示
	$("#inputDate").css({display:"none"});
	// ダイアログセット
	if($("#btnFlg").val() == "true"){
//		// 日付入力ピッカー
//		settingJqueryDatePicker();
		// 販促ユーザリスト表示
		$("#haUserLi").css({display:""});
		// 管理者以外メッセージ
		$("#notKanriMsg").css({display:"none"});
		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: true,												// モーダル型(falseでバック入力可)
			title:"シフト登録 " ,										// タイトル
			close: function() {											// 右上に閉じるボタン
				allCheckFalse();										// 販促ユーザのチェックを外す
				$dialogContent.dialog("destroy");						// ダイアログ壊す(?)
				$dialogContent.hide();									//
			},
			buttons:{
				"キャンセル": function(){								// キャンセルボタン
					allCheckFalse();									// 販促ユーザのチェックを外す
					$dialogContent.dialog("close");
					shiftErros();										// エラーの中を空にする
				},
				"登録":function(){										// 登録ボタン
					// 休日区分表示
					var attendance = $('#attendance').children(':selected').text();
					// 休日区分value
					var attendanceCd = $('#attendance').children(':selected').val();
					// 備考
					var note = $("#shiftNote").val();
					// エラー判断
					var errors = error(note,attendanceCd,listSize);
					// エラーがなければダイアログ閉じる
					if(errors){
						// 画面表示＆販促ユーザIDリスト
						var haUser = shiftDateIns(shiftIndex,attendance,attendanceCd,note,listSize);
						document.getElementById("allUserCheck").checked = false;

						// 更新
						update(date,haUser,attendanceCd,note);
						// ダイアログを閉じる
						$dialogContent.dialog("close");
						// エラーの中を空にする
						shiftErros();
					}
				}
			}
		}).show();
	}
}
/**
 * 画面に表示
 */
function shiftDateIns( shiftIndex , attendance , attendanceCd , note ,listSize){
	var haUserList = "";
	// 休日区分’出勤’以外
	if(attendanceCd != 0){
		for(var cnt = 0;cnt < new Number(listSize);cnt++){
			// ユーザリストのチェック付いている人のみ登録
			if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked){
				// 休日名
				document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+cnt+":shiftName").innerHTML = attendance;
				// 休日コード
				document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+cnt+":siHolidayKbn").value = attendanceCd;
				// 備考
				document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+cnt+":siNote").value = note;
				// チェックを外す
				document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked = false;
				// リストに追加
				haUserList += document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChkId").value + ",";
			}
		}
		// 休日区分’出勤’
	}else{
		for(var cnt = 0;cnt < new Number(listSize);cnt++){
			// ユーザリストのチェック付いている人のみ登録
			if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked){
				// 休日名
				document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+cnt+":shiftName").innerHTML = "";
				// 休日コード
				document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+cnt+":siHolidayKbn").value = "";
				// 備考
				document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+shiftIndex+":userShiftItems:"+cnt+":siNote").value = "";
				// チェックを外す
				document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked = false;
				// リストに追加
				haUserList += document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChkId").value + ",";
			}
		}
	}
	return haUserList;
}
/*-----------------------------------*/
/*-販促ユーザクリック時イベント		-*/
/*-----------------------------------*/
/**
 * td日付クリック時ダイアログ表示
 */
function userHaUserIdShiftClick(staDate,endDate,shiftListSize,userIndex,haUserName,haUserId){
	// 休日区分（出勤でなければ代入）
	$("#attendance").attr({value: ""});
	// 備考(あればダイアログ表示)
	$("#shiftNote").text( "" );
	// ダイアログコンテント
	var $dialogContent = $("#shift_edit");
	// 開始日付表示
	$("#startDatePicker").val(staDate);
	// 終了日付表示
	$("#endDatePicker").val(endDate);
	// 日付表示
	$("#datePicker").html("");
	// 日付入力非表示
	$("#inputDate").css({display:""});
	// ダイアログセット
	if($("#btnFlg").val() == "true"){
		// 日付入力ピッカー
		settingJqueryDatePicker();
		// 販促ユーザリスト表示
		$("#haUserLi").css({display:"none"});
		// 管理者以外メッセージ
		$("#notKanriMsg").css({display:"none"});
		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: true,						// モーダル型(falseでバック入力可)
			title:"シフト登録 " + haUserName ,	// タイトル
			close: function() {					// 右上に閉じるボタン
				$("#ui-datepicker-div").css({display:"none"});
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
			},
			buttons:{
				"キャンセル": function(){			// キャンセルボタン
					$dialogContent.dialog("close");
					shiftErros();						// エラーの中を空にする
				},
				"登録":function(){						// 登録ボタン
					// 休日区分表示
					var attendance = $('#attendance').children(':selected').text();
					// 休日区分value
					var attendanceCd = $('#attendance').children(':selected').val();
					// 備考
					var note = $("#shiftNote").val();
					// エラー判断
					var errors = error(note,attendanceCd);
					// エラーがなければダイアログ閉じる
					if(errors){
						// 画面表示＆販促ユーザIDリスト
						var date = shiftHaUserIns(attendance,attendanceCd,note,shiftListSize,userIndex);
						// 更新
						update(date,haUserId,attendanceCd,note);
						// ダイアログを閉じる
						$dialogContent.dialog("close");
						// エラーの中を空にする
						shiftErros();
					}
				}
			}
		}).show();
	}
}
/**
 * 画面に表示
 */
function shiftHaUserIns(  attendance , attendanceCd , note ,shiftListSize,userIndex){
	var date = "";
	// 休日区分’出勤’以外
	if(attendanceCd != 0){
		var sDay = new Date($("#startDatePicker").val());
		var eDay = new Date($("#endDatePicker").val());
		var noDay = sDay;
		var noDaySt = "";
		// 日付ループ
		for(var i = 0;i < new Number(shiftListSize);i++){
			// 日付
			if(new Date( $("#startDatePicker").val() ) < new Date(document.getElementById("includeChildBody:hmma05301Form:shiftItems:0:shiftDate").innerHTML)){
				var year = (navigator.userAgent.indexOf("MSIE") != -1) == false ? noDay.getYear() + 1900 : noDay.getYear();
				var month = noDay.getMonth() + 1;
				var day = noDay.getDate();

				// 日付の0埋め
				if(day < 10){
					day = "0" + day;
				}
				// 月の0埋め
				if(month < 10){
					month = "0" + month;
				}

				noDaySt = year + "/" + month + "/" + day;
				date += noDaySt + ",";
				noDay = new Date(noDay.getTime() + 86400000);
				if(noDay > eDay){
					break;
				}
			}else{
				// 日付
				var day = document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":shiftDate").innerHTML;
				// 開始日付以降のとき
				if(day >= $("#startDatePicker").val()){
					// 終了日付以前のとき
					if(day <= $("#endDatePicker").val()){
						// 休日名
						document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:" + userIndex + ":shiftName").innerHTML = attendance;
						// 休日コード
						document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+userIndex+":siHolidayKbn").value = attendanceCd;
						// 備考
						document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+userIndex+":siNote").value = note;
						// リストに追加
						date += day + ",";
					}else{
						break;
					}
				}else{
					var year = (navigator.userAgent.indexOf("MSIE") != -1) == false ? noDay.getYear() + 1900 : noDay.getYear()
							var month = noDay.getMonth() + 1;
					var days = noDay.getDate();

					if(days < 10){
						days = "0" + days;
					}

					noDaySt = year + "/" + month + "/" + days;
					date += noDaySt + ",";
					noDay = new Date(noDay.getTime() + 86400000);
					if(noDay > eDay){
						break;
					}
				}
			}
		}
		// 休日区分’出勤’
	}else{
		// 日付ループ
		for(var i = 0;i < new Number(shiftListSize);i++){
			// 日付
			var day = document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":shiftDate").innerHTML;
			// 開始日付以降のとき
			if(day >= $("#startDatePicker").val()){
				// 終了日付以前のとき
				if(day <= $("#endDatePicker").val()){
					// 休日名
					document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+userIndex+":shiftName").innerHTML = "";
					// 休日コード
					document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+userIndex+":siHolidayKbn").value = "";
					// 備考
					document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+userIndex+":siNote").value = "";
					// リストに追加
					date += day + ",";
				}
			}
		}

	}
	return date;
}
/*--------------------------------------*/
/*-販促ユーザ名横空thクリック時イベント-*/
/*--------------------------------------*/
/**
 * 販促ユーザ名横空thクリック時ダイアログ表示
 */
function userAllShiftClick(staDate,endDate,shiftListSize,haUserListSize){
	// 休日区分（出勤でなければ代入）
	$("#attendance").attr({value: ""});
	// 備考(あればダイアログ表示)
	$("#shiftNote").text( "" );
	// ダイアログコンテント
	var $dialogContent = $("#shift_edit");
	// 開始日付表示
	$("#startDatePicker").val(staDate);
	// 終了日付表示
	$("#endDatePicker").val(endDate);
	// 日付表示
	$("#datePicker").html("");
	// 日付入力表示
	$("#inputDate").css({display:""});
	// ダイアログセット
	if($("#btnFlg").val() == "true"){
		// 日付入力ピッカー
		settingJqueryDatePicker();
		// 販促ユーザリスト表示
		$("#haUserLi").css({display:""});
		// 管理者以外メッセージ
		$("#notKanriMsg").css({display:"none"});
		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: true,												// モーダル型(falseでバック入力可)
			title:"シフト登録 " ,								// タイトル
			close: function() {								// 右上に閉じるボタン
				allCheckFalse();
				$("#ui-datepicker-div").css({display:"none"});
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();						//
			},
			buttons:{
				"キャンセル": function(){				// キャンセルボタン
					allCheckFalse();
					$dialogContent.dialog("close");
					shiftErros();										// エラーの中を空にする
				},
				"登録":function(){								// 登録ボタン
					// 休日区分表示
					var attendance = $('#attendance').children(':selected').text();
					// 休日区分value
					var attendanceCd = $('#attendance').children(':selected').val();
					// 備考
					var note = $("#shiftNote").val();
					// エラー判断
					var errors = error(note,attendanceCd,haUserListSize);
					// エラーがなければダイアログ閉じる
					if(errors){
						// 画面表示
						shiftAllIns(shiftListSize,attendance,attendanceCd,note,haUserListSize);
						// 販促ユーザIdリスト
						var haUser = getHaUserList(haUserListSize);
						// 日付リスト
						var date = getDateList(shiftListSize);
						// 更新
						update(date,haUser,attendanceCd,note);
						// 販促ユーザのチェックを外す
						allCheckFalse();
						// ダイアログを閉じる
						$dialogContent.dialog("close");
						// エラーの中を空にする
						shiftErros();
					}
				}
			}
		}).show();
	}
}
/**
 * 画面に表示
 */
function shiftAllIns( shiftListSize , attendance , attendanceCd , note ,haUserListSize){

	// 休日区分’出勤’以外
	if(attendanceCd != 0){
		// 日付ループ
		for(var i = 0;i < new Number(shiftListSize);i++){
			// 日付
			var date = document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":shiftDate").innerHTML;
			// 開始日付以降のとき
			if(date >= $("#startDatePicker").val()){
				// 終了日付以前のとき
				if(date <= $("#endDatePicker").val()){
					// 販促ユーザループ
					for(var cnt = 0 ; cnt < new Number(haUserListSize) ; cnt++){
						// ユーザリストのチェック付いている人のみ登録
						if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:" + cnt + ":haUserChk").checked){
							// 休日名
							document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":userShiftItems:" + cnt + ":shiftName").innerHTML = attendance;
							// 休日コード
							document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":userShiftItems:" + cnt + ":siHolidayKbn").value = attendanceCd;
							// 備考
							document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":userShiftItems:" + cnt + ":siNote").value = note;
						}
					}
				}
			}
		}
		// 休日区分’出勤’
	}else{
		// 日付ループ
		for(var i = 0;i < shiftListSize;i++){
			// 日付
			var date = document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":shiftDate").innerHTML;
			// 開始日付以降のとき
			if( date >= $("#startDatePicker").val() ){
				// 終了日付以前のとき
				if( date <= $("#endDatePicker").val() ){
					// 販促ユーザループ
					for(var cnt = 0;cnt < new Number(haUserListSize);cnt++){
						// ユーザリストのチェック付いている人のみ登録
						if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked){
							// 休日名
							document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+cnt+":shiftName").innerHTML = "";
							// 休日コード
							document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+cnt+":siHolidayKbn").value = "";
							// 備考
							document.getElementById("includeChildBody:hmma05301Form:shiftItems:"+i+":userShiftItems:"+cnt+":siNote").value = "";
						}
					}
				}
			}
		}
	}
}
/**
 * 日付リスト取得
 */
function getDateList(shiftListSize){
	var days = "";
	var sDay = new Date($("#startDatePicker").val());
	var eDay = new Date($("#endDatePicker").val());
	var noDay = sDay;
	var noDaySt = "";

	// 日付ループ
	for(var i = 0;i < new Number(shiftListSize);i++){
		// 日付
		if(new Date( $("#startDatePicker").val() ) < new Date(document.getElementById("includeChildBody:hmma05301Form:shiftItems:0:shiftDate").innerHTML)){
			var year = (navigator.userAgent.indexOf("MSIE") != -1) == false ? noDay.getYear() + 1900 : noDay.getYear();
			var month = noDay.getMonth() + 1;
			var day = noDay.getDate();

			// 日付の0埋め
			if(day < 10){
				day = "0" + day;
			}
			// 月の0埋め
			if(month < 10){
				month = "0" + month;
			}

			noDaySt = year + "/" + month + "/" + day;
			days += noDaySt + ",";
			noDay = new Date(noDay.getTime() + 86400000);
			if(noDay > eDay){
				break;
			}
		}else{
			var date = document.getElementById("includeChildBody:hmma05301Form:shiftItems:" + i + ":shiftDate").innerHTML;
			// 開始日付以降のとき
			if(date >= $("#startDatePicker").val()){
				// 終了日付以前のとき
				if(date <= $("#endDatePicker").val()){
					// リストに追加
					days += date + ",";
				}
			}else{
				var year = (navigator.userAgent.indexOf("MSIE") != -1) == false ? noDay.getYear() + 1900 : noDay.getYear();
				var month = noDay.getMonth() + 1;
				var day = noDay.getDate();

				// 日付の0埋め
				if(day < 10){
					day = "0" + day;
				}
				// 月の0埋め
				if(month < 10){
					month = "0" + month;
				}
				noDaySt = year + "/" + month + "/" + day;
				days += noDaySt + ",";
				noDay = new Date(noDay.getTime() + 86400000);
				if(noDay > eDay){
					break;
				}
			}
		}
	}
	return days;
}
/**
 * 日付リスト取得
 */
function getHaUserList(haUserListSize){
	var haUserList = "";
	// 販促ユーザループ
	for(var i = 0;i < new Number(haUserListSize);i++){
		// 販促ユーザ選択判断
		if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:" + i + ":haUserChk").checked == true){
			// リストに追加
			haUserList += document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:" + i + ":haUserChkId").value + ",";
		}
	}
	for(var cnt = 0 ; cnt < new Number(haUserListSize) ; cnt++){
		// チェックを外す
		document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:" + cnt + ":haUserChk").checked = false;
	}
	document.getElementById("allUserCheck").checked = false;
	return haUserList;
}

/*-------------------------------*/
/*-共通イベント 				-*/
/*-------------------------------*/
/**
 * エラーチェックメソッド
 */
function error( titleField , attendanceCd ,haUserListSize){

	var errors = true;
	// 備考の文字数チェック
	if(hm_validator_length(titleField,500) == false){
		errors = false;
		$("#noteErros").html("[備考]入力できる文字数（500文字）を超えています。");
	}
	// 休日区分の必須チェック
	if(hm_validator_required(attendanceCd) == false){
		errors = false;
		$("#attendanceErros").html("休日区分を選択してください。");
	}
	// 販促ユーザ選択チェック
	if(haUserListSize != null){
		var haCheck = true;
		for(var i = 0;i < new Number(haUserListSize) ;i++){
			if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:" + i + ":haUserChk").checked == true){
				haCheck = true;
				break;
			}else{
				haCheck = false;
			}
		}
		if(haCheck == false){
			$("#haUserErros").html("ユーザを選択してください。");
			errors = false;
		}
	}
	// 日付表示中なら日付のエラー判断をする
	if($("#inputDate").css("display") == "" ){
		// 必須チェック
		if(hm_validator_required( $("#startDatePicker").val() ) == false){
			$("#staDateErros").html("値を入力してください(開始日付)");
			errors = false;
		}else{
			// 日付型チェック
			if(datecheck( $("#startDatePicker").val() ) == false){
				$("#staDateErros").html("開始日付：値(" + $("#startDatePicker").val() + ")は日付に変換できません。");
				errors = false;
			}
		}
		// 必須チェック
		if(hm_validator_required($("#endDatePicker").val()) == false){
			$("#endDateErros").html("値を入力してください(終了日付)");
			errors = false;
		}else{
			// 日付型チェック
			if(datecheck($("#endDatePicker").val()) == false){
				$("#endDateErros").html("終了日付：値(" + $("#endDatePicker").val() + ")は日付に変換できません。");
				errors = false;
			}
		}
	}
	return errors;
}

/**
 * 中を空にする
 */
function shiftErros(){
	// 画面表示（ダイアログ）
	$('#attendance').val("");
	$("#shiftNote").text("");
	// エラー
	$("#noteErros").html("");
	$("#datePickerErros").html("");
	$("#attendanceErros").html("");
	$("#haUserErros").html("");
}

/**
 * 全ユーザ選択
 */
function allHaUserCheck(listSize){
	if(document.getElementById("allUserCheck").checked == true){
		for(var cnt = 0;cnt < new Number(listSize);cnt++){
			// チェックをつける
			document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked = true;
		}
	}else{
		for(var cnt = 0;cnt < new Number(listSize);cnt++){
			// チェックを外す
			document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked = "";
		}
	}
}

/**
 * 全ユーザが選択されている時に、1ユーザのチェックが外されたとき
 * 全ユーザ選択のチェックを外す
 */
function allUserAnCheck(cnt){
	if(document.getElementById("allUserCheck").checked == true){
		if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked != true){
			// チェックを外す
			document.getElementById("allUserCheck").checked = "";
		}
	}else{

		var haUserCnt = $("label").children("input[type=checkbox]").length;
		var flg = true;
		for(var i=0;i<haUserCnt;i++){
			// チェック判断
			if(document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+i+":haUserChk").checked != true){
				flg = false;
				break;
			}
		}
		if(true == flg){
			document.getElementById("allUserCheck").checked = true;
		}
	}
}

/**
 * 販促ユーザのチェックを外す
 */
function allCheckFalse(){
	var listSize = $("label").children("input[type=checkbox]").length;
	for(var cnt = 0;cnt < new Number(listSize);cnt++){
		// チェックを外す
		document.getElementById("includeChildBody:hmma05301Form:haUserChkItems:"+cnt+":haUserChk").checked = "";
	}
	document.getElementById("allUserCheck").checked = "";
}
/*-------------------------------*/
/*-ajaxメソッド					-*/
/*-------------------------------*/
/**
 * シフト更新
 */
function update ( date , haUserId , attendanceCd , note ) {
	// Ajaxレスポンス
	function hmma_hmma053_hmma05301Page_ajaxShiftUpdate( res ){};
	if(attendanceCd == 0){
		attendanceCd = "";
	}
	// パラメータ設定
	var param = { "selectAttendance":attendanceCd, "haUserIdParram":haUserId ,"noteParram":note,"dateParram":date};
	// サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax( hmma_hmma053_hmma05301Page_ajaxShiftUpdate, param );
}

/*-----------------------------*/
/*-Datepicker------------------*/
/*-----------------------------*/
/**
 * 日付時刻の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
	$('#startDatePicker').datepicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText:"開始日付",
		dateFormat: 'yy/mm/dd',
		showMonthAfterYear: true,
		monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
	});
	$('#endDatePicker').datepicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText:"終了日付",
		dateFormat: 'yy/mm/dd',
		showMonthAfterYear: true,
		monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
	});
}
/*-----------------------------*/
/*-日付エラー------------------*/
/*-----------------------------*/
/**
 * 日付チェック
 * :日付に変換できなかったらエラー
 */
function datecheck(date){

	if(new Date(date) == "NaN"){

		return false;
	}else if(new Date(date) == "Invalid Date"){

		return false;
	}else{

		return true;
	}
}
