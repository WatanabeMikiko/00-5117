

//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

	$(".inputText.time").timepickerCustomize(10,true);
});



function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#smgSendDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
      dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}

