function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
	//--------------------
	// 初回掛発生日
	//--------------------
	$('#schSadOpenDateSta017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	$('#schSadOpenDateEnd017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	//--------------------
	// 初回入金日
	//--------------------
	$('#schHandselDateSta017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	$('#schHandselDateEnd017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	//--------------------
	// 最終入金日
	//--------------------
	$('#schReceivableLastUpdateSta017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	$('#schReceivableLastUpdateEnd017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	//--------------------
	// 最終掛発生日
	//--------------------
	$('#schLastReceivableDateSta017A0').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	$('#schLastReceivableDateEnd017A0').datepicker({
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
	document.getElementById(myform).submit();
}
