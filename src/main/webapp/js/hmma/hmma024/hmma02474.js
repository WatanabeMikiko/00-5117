window.onload = function() {
	var mySt = new superTable("salesResultsTable", {
			fixedCols : 0,
			headerRows : 1,
			onStart : function () {
				//高さ設定
				var height;
				//画面の高さ取得
				if(window.innerHeight){
					height = window.innerHeight;
				}else if(document.documentElement && document.documentElement.clientHeight){
  				height = document.documentElement.clientHeight;
				}else if(document.body && document.body.clientHeight){
					height = document.body.clientHeight;
				}

				//ヘッダーと表以外の高さを引く（表はデフォルトで高さ0となっているためmainContainerの高さを引けばよい）
				height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("salesResultsContainer").offsetHeight);

				//500ピクセルを下回る場合、500ピクセルか表の高さ+20の小さい方を指定する
				if(height < 650){
					if(document.getElementById("salesResultsTable").offsetHeight < 480){
						height = document.getElementById("salesResultsTable").offsetHeight + 20;
					}else{
						height = 500;
					}
				}

				//containerの高さをピクセル指定で設定する
				document.getElementById("salesResultsContainer").style.height = height + "px";

				//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
				document.getElementById("salesResultsContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";
			}
		});
}

//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    // disabled=trueでフォーカスがあてれない状態でカレンダーを使うとエラーになるので
    // 対応が決まるまで保留
    settingJqueryDatePicker();

	// 支払金種変更時の処理
    $("#paymentType").change(function() {
		changePaymentType();
    });
	// クレジットカード種類リストの状態を初期化
	changePaymentType();
	
});

function settingJqueryDatePicker() {
	// 日付入力Datepickerの設定
  $('#schContractDateSta02474').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#schContractDateEnd02474').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });

  $('#schFinalDigestionDateSta02474').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#schFinalDigestionDateEnd02474').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });

  $('#schExpiredSta02474').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#schExpiredEnd02474').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
}

//カレンダー開閉
function calendarOpenClose(){
	if(document.getElementById("calendarOpenCloseContainer").style.display == "none"){
		document.getElementById("calendarDropdown").className = "dropdownNormal dropdownNormal_open";
		document.getElementById("calendarOpenCloseContainer").style.display = "";
		$('#calendarOpenClose').html('カレンダーを閉じる');
		if($('#calendarOpenFlag').size() > 0) $('#calendarOpenFlag').val(true);
	}else{
		document.getElementById("calendarDropdown").className = "dropdownNormal dropdownNormal_close";
		document.getElementById("calendarOpenCloseContainer").style.display = "none";
		$('#calendarOpenClose').html('カレンダーを開く');
		if($('#calendarOpenFlag').size() > 0) $('#calendarOpenFlag').val(false);
	}

}

//月間カレンダー選択時処理
function selectMonthlyCalendar(myform,year,month){
	document.getElementById('year').value = year;
	document.getElementById('month').value = month;
	document.getElementById('monthlySelected').value = true;
	linkSubmit('doSearch');
}

// 支払金種の選択変更時の処理
function changePaymentType() {
	var paymentType = $("#paymentType").val();
	if ("2" === paymentType) {
		$("[name=cardTypeCdLabel]").css("color","");
		$("#cardTypeCd").removeAttr("disabled");
		$("#cardTypeCd").removeClass("disabled");
	} else {
		$("[name=cardTypeCdLabel]").css("color","silver");
		$("#cardTypeCd").attr("disabled", "true" );
		$("#cardTypeCd").addClass("disabled");
	}
	return;
}
