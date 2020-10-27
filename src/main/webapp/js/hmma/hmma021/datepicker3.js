

//カレンダー
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();


});



function settingJqueryDatePicker() {

	var minDate = "";
	if(document.getElementById("selMinDate") != null){
		minDate = document.getElementById("selMinDate").value;
	}
	var maxDate = "";
	if(document.getElementById("selMaxDate") != null){
		maxDate = document.getElementById("selMaxDate").value;
	}

	// 日付入力Datepickerの設定
  $('#outputStartDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
			maxDate:maxDate,
			minDate:minDate
  });
  $('#outputEndDate').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月'],
			maxDate:maxDate,
			minDate:minDate
  });
}

