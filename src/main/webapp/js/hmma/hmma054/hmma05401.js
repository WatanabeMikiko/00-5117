/*----------------------------------------------*/
/* 初期処理									　　								*/
/*----------------------------------------------*/
/**
 * ページロード時設定・処理
 */
j$(document).ready(

	function () {
		
		// 日付の入力オブジェクトの設定
		settingJqueryDatePicker();
	}
);

/**
 * 日付の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {
	
	// 日付入力Datepickerの設定
  j$('#drDateStartCond').datepicker({
  		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
      dateFormat: 'yy/mm/dd', 
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
  j$('#drDateEndCond').datepicker({
  		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
      dateFormat: 'yy/mm/dd', 
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}

/**
 * リンククリックでサブミットさせる
 */
function linkSubmit05401( btnId, date ) {
	
	j$('#clickDate').val( date );
	j$( btnId ).click();
}