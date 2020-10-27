//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();


});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#holHolidayIns').datepicker({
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

// 月間リスト選択時処理
var changeMontjly = function(){
	document.getElementById('yearSelected').value = true;
	document.getElementById('doChangeYear').click()
}

/**
 * 削除処理
 */
function linkholDelRow( holHolidayIndex ){
	var str1 = "includeChildBody:hmma09025Form:holHolidayItems:";
	var index=holHolidayIndex;

	document.getElementById(str1+index+":doDelete").click();
}
