//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

	var id = "input[id^='includeChildBody:hmmn00800Form:companyItems'][id$=':applyNewPriceDateSetFlag']";
	for (var i = 0; i < $(id).length; i++) {
		if ($(id).eq(i).val()=="true") {
		  $("input[id='includeChildBody:hmmn00800Form:companyItems:" + i + ":applyNewPriceDate']").addClass("select");
		}
	}
});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $("input[id^='includeChildBody:hmmn00800Form:companyItems'][id$=':applyNewPriceDate']").datepicker({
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

function setApplyNewPriceDateSetFlag(idx) {
  $("input[id='includeChildBody:hmmn00800Form:companyItems:" + idx + ":applyNewPriceDate']").addClass("select");
  $("input[id='includeChildBody:hmmn00800Form:companyItems:" + idx + ":applyNewPriceDateSetFlag']").val(true);
}
