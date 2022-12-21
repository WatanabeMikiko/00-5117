//カレンダー

$(document)
	.ready(
		function() {

			settingJqueryDatePicker();


		});

function settingJqueryDatePicker() {

	$("#exportFromDate").datepicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText: "終了日付",
		dateFormat: 'yy/mm/dd',
		showMonthAfterYear: true,
		dayNamesMin: ['日', '月', '火', '水', '木', '金', '土'],
		monthNames: ['年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
			'年8月', '年9月', '年10月', '年11月', '年12月']
	});

	$("#exportToDate").datepicker({
		showOn: 'button',
		buttonImage: '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly: true,
		buttonText: "終了日付",
		dateFormat: 'yy/mm/dd',
		showMonthAfterYear: true,
		dayNamesMin: ['日', '月', '火', '水', '木', '金', '土'],
		monthNames: ['年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
			'年8月', '年9月', '年10月', '年11月', '年12月']
	});

}
