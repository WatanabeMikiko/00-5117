
// jQuery拡張(propメソッドがなかったので、必要な機能を有したpropを追加。)
$.fn.prop = function(name, value) {
	if (value == null) {
		return $(this).attr(name) != null && $(this).attr(name) != "";
	}
	if (value == true) {
		$(this).attr(name, "true");
	}
	else {
		$(this).removeAttr(name);
	}
	return $(this);
}

// 初期表示用の初期処理
$(document).ready(function() {
	if ($("body#isInit").size() <= 0) return;

	$("#targetRowIdx").val(parent.$("#targetRowIdx").val());
	$("#targetColIdx").val(parent.$("#targetColIdx").val());
	var day = parent.$("#targetDay").val();
	$("#targetDay").val(day.substr(0,4)+"/"+day.substr(4,2)+"/"+day.substr(6,2));

	$("#doSetTargetCell").click();
});

// 本表示用の初期処理
$(document).ready(function() {
	if ($("body#isInit").size() > 0) return;

	// submit時のdisabled未送信対策（onsubmitは効かないのでonclickで設定）
	$("input[type=submit]").click(function() {
		var form = $(this).closest("form");
		$("input[type=text][disabled], select[disabled]").each(function() {
			var h = $(this).clone().prop("disabled", false).hide().get(0).outerHTML;
			form.append(h);
		});
		$("input[type=radio][disabled]:checked, input[type=checkbox][disabled]:checked").each(function() {
			var h = $(this).clone().prop("disabled", false).prop("checked", true).hide().get(0).outerHTML;
			form.append(h);
		});
	});

	settingJqueryDatePicker();
	settingJqueryYmPicker();
	if ($("#errFlg").size() <= 0 || $("#errFlg").val() != "true") {
		if (!$("[name=hmma09086dForm:workTimeSetting][value=true]").prop("checked")) {
			$("#targetRowIdx").val(parent.$("#targetRowIdx").val());
			$("#targetColIdx").val(parent.$("#targetColIdx").val());
			var day = parent.$("#targetDay").val();
			if ($("#targetDay").val() == "") {
				$("#targetDay").val(day.substr(0,4)+"/"+day.substr(4,2)+"/"+day.substr(6,2));
			}
			if ($("#startMonth").val() == "") {
				$("#startMonth").val(day.substr(0,4)+"/"+day.substr(4,2));
				$("#endMonth").val(day.substr(0,4)+"/"+day.substr(4,2));
			}
		}
	}

	$("[name=hmma09086dForm:workTimeSetting]").change(setDisplay);

	$("#shiftPattern").change(function() {
		setDisplay();
		$("#doSelectShitfPattern").click();
	});

	$("[name=hmma09086dForm:daySetting]").change(setDisplay);

	$("[name=hmma09086dForm:yoyakuEnable1]").change(setDisplay);

	$("[name=hmma09086dForm:yoyakuEnable2]").change(setDisplay);

	$("[name=hmma09086dForm:maisyu]").change(function() {
		if ($("[name=hmma09086dForm:maisyu]").prop("checked")) {
			$("#dai1, #dai2, #dai3, #dai4, #dai5").prop("checked", false);
		}
		setDisplay();
	});

	$("#dai1, #dai2, #dai3, #dai4, #dai5").change(function() {
		var checkedCnt = $("#dai1:checked, #dai2:checked, #dai3:checked, #dai4:checked, #dai5:checked").size();
		if (checkedCnt > 0) {
			$("[name=hmma09086dForm:maisyu]").prop("checked", false);
		}
		else {
			$("[name=hmma09086dForm:maisyu]").prop("checked", true);
		}
		setDisplay();
	});

	setDisplay();
});

// DatePicker設定
function settingJqueryDatePicker() {
	  $('#targetDay').datepicker({
		  	showOn: 'button',
		  		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly: true,
				buttonText:"開始日付",
				dateFormat: 'yy/mm/dd',
				showMonthAfterYear: true,
				dayNamesMin : ['日','月','火','水','木','金','土'],
				monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	  });
}

// YmPicker設定
function settingJqueryYmPicker() {
	  $('#startMonth').ympicker({
		  	showOn: 'button',
		  		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly: true,
				buttonText:"開始月",
		  		monthNames: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		  	    monthNamesShort: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		  	    dateFormat: 'yy/mm',
	  });
	  $('#endMonth').ympicker({
		  	showOn: 'button',
		  		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly: true,
				buttonText:"終了月",
		  		monthNames: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		  	    monthNamesShort: ['1月','2月','3月','4月','5月','6月','7月','8月','9月','10月','11月','12月'],
		  	    dateFormat: 'yy/mm',
	  });
}

function updClick(){
	if (confirm("更新してよろしいですか？")) {
		$("#doUpdate").click();
	}
}

function delClick(){
	if (confirm("削除してよろしいですか？")) {
		$("#doDelete").click();
	}

}

// 画面項目入力可否、および一部固定値の設定
function setDisplay() {

	// 休日追加/出退勤時間追加
	if ($("#shiftPattern").val() - 0 < 0) {
		// シフトパターンに「使用しない」が選択されている場合
		$("input[name=hmma09086dForm:workTimeSetting]").prop("disabled", false);
	}
	else {
		// シフトパターンに「使用しない」以外が選択されている場合
		$("input[name=hmma09086dForm:workTimeSetting]").prop("disabled", true);
		$("input[name=hmma09086dForm:workTimeSetting][value=true]").prop("checked", true);
	}

	// 日付指定/特定曜日指定
	if ($("#shiftPattern").val() - 0 < 0) {
		// シフトパターンに「使用しない」が選択されている場合
		$("input[name=hmma09086dForm:daySetting]").prop("disabled", false);
	}
	else {
		// シフトパターンに「使用しない」以外が選択されている場合
		$("input[name=hmma09086dForm:daySetting]").prop("disabled", true);
		$("input[name=hmma09086dForm:daySetting][value=true]").prop("checked", true);
	}

	// 日付選択/設定期間
	if ($("input[name=hmma09086dForm:daySetting][value=false]").prop("checked")) {
		// 特定曜日指定が選択されている場合
		$("#daySelectArea").hide();
		$("#weekTermArea").show();
		$("#shiftPattern").prop("disabled", true);
	}
	else {
		// 特定曜日指定が選択されていない場合
		$("#daySelectArea").show();
		$("#weekTermArea").hide();
	}
	$("input[name=hmma09086dForm:daySetting]").prop("disabled", true);

	// 特定曜日選択ボックス群
	if ($("input[name=hmma09086dForm:daySetting][value=false]").prop("checked")) {
		// 特定曜日指定が選択されている場合
		$("#tokuteiyoubiArea input").prop("disabled", false);
	}
	else {
		// 特定曜日指定が選択されていない場合
		$("#tokuteiyoubiArea input").prop("disabled", true);
	}

	// 出退勤時間、休憩時間、折衝・その他時間
	if ($("input[name=hmma09086dForm:workTimeSetting][value=true]").prop("checked") && $("#shiftPattern").val() - 0 < 0) {
		// 出退勤時間追加を選択、かつシフトパターンに「使用しない」が選択されている場合
		$("#workTimeArea select").prop("disabled", false);
		$("#restTimeArea select").prop("disabled", false);
		$("#otherTimeArea select").prop("disabled", false);
	}
	else {
		$("#workTimeArea select").prop("disabled", true);
		$("#restTimeArea select").prop("disabled", true);
		$("#otherTimeArea select").prop("disabled", true);
	}

	// 予約不可時間１
	if ($("input[name=hmma09086dForm:workTimeSetting][value=true]").prop("checked")) {
		// 出退勤時間追加が選択されている場合
		if ($("#shiftPattern").val() - 0 < 0) {
			// シフトパターンに「使用しない」が選択されている場合
			$("input[name=hmma09086dForm:yoyakuEnable1]").prop("disabled", false);
			if ($("input[name=hmma09086dForm:yoyakuEnable1][value=true]").prop("checked")) {
				// 予約不可時間１を設定するが選択されている場合
				$("#yoyakuTimeArea1 select").prop("disabled", false);
			}
			else {
				$("#yoyakuTimeArea1 select").prop("disabled", true);
			}
		}
		else {
			// シフトパターンに「使用しない」以外が選択されている場合
			$("input[name=hmma09086dForm:yoyakuEnable1]").prop("disabled", true);
			$("#yoyakuTimeArea1 select").prop("disabled", true);
		}
	}
	else {
		// 出退勤時間追加が選択されていない場合
		$("input[name=hmma09086dForm:yoyakuEnable1]").prop("disabled", true);
		$("input[name=hmma09086dForm:yoyakuEnable1][value=false]").prop("checked", true);
		$("#yoyakuTimeArea1 select").prop("disabled", true);
	}

	// 予約不可時間２
	if ($("input[name=hmma09086dForm:workTimeSetting][value=true]").prop("checked")) {
		// 出退勤時間追加が選択されている場合
		if ($("#shiftPattern").val() - 0 < 0) {
			// シフトパターンに「使用しない」が選択されている場合
			$("input[name=hmma09086dForm:yoyakuEnable2]").prop("disabled", false);
			if ($("input[name=hmma09086dForm:yoyakuEnable2][value=true]").prop("checked")) {
				// 予約不可時間１を設定するが選択されている場合
				$("#yoyakuTimeArea2 select").prop("disabled", false);
			}
			else {
				$("#yoyakuTimeArea2 select").prop("disabled", true);
			}
		}
		else {
			// シフトパターンに「使用しない」以外が選択されている場合
			$("input[name=hmma09086dForm:yoyakuEnable2]").prop("disabled", true);
			$("#yoyakuTimeArea2 select").prop("disabled", true);
		}
	}
	else {
		// 出退勤時間追加が選択されていない場合
		$("input[name=hmma09086dForm:yoyakuEnable2]").prop("disabled", true);
		$("input[name=hmma09086dForm:yoyakuEnable2][value=false]").prop("checked", true);
		$("#yoyakuTimeArea2 select").prop("disabled", true);
	}

	// 曜日指定を変更するとき
	if($("#daySettingDisable").val() == "true") {
		$("#startMonth").prop("disabled", true);
		$('#startMonth').ympicker("destroy");
	}
}