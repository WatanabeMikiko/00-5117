//カレンダー
$(document)
		.ready(
				function() {

					settingJqueryDatePicker();
					$('.tableDatePicker')
							.datepicker(
									{

										dateFormat : 'yy/mm/dd',
										showMonthAfterYear : true,
										dayNamesMin : [ '日', '月', '火', '水',
												'木', '金', '土' ],
										monthNames : [ '年1月', '年2月', '年3月',
												'年4月', '年5月', '年6月', '年7月',
												'年8月', '年9月', '年10月', '年11月',
												'年12月' ]
									});

					$('#salePostingDate')
							.datepicker(
									{
										showOn : 'button',
										buttonImage : '../../../img/jquery/datepicker/calendar.gif',
										buttonImageOnly : true,
										buttonText : "終了日付",
										dateFormat : 'yy/mm/dd',
										showMonthAfterYear : true,
										dayNamesMin : [ '日', '月', '火', '水',
												'木', '金', '土' ],
										monthNames : [ '年1月', '年2月', '年3月',
												'年4月', '年5月', '年6月', '年7月',
												'年8月', '年9月', '年10月', '年11月',
												'年12月' ]
									});
					$('#salePostingDateTo')
							.datepicker(
									{
										showOn : 'button',
										buttonImage : '../../../img/jquery/datepicker/calendar.gif',
										buttonImageOnly : true,
										buttonText : "終了日付",
										dateFormat : 'yy/mm/dd',
										showMonthAfterYear : true,
										dayNamesMin : [ '日', '月', '火', '水',
												'木', '金', '土' ],
										monthNames : [ '年1月', '年2月', '年3月',
												'年4月', '年5月', '年6月', '年7月',
												'年8月', '年9月', '年10月', '年11月',
												'年12月' ]
									});

					$('#contractDate')
							.datepicker(
									{
										showOn : 'button',
										buttonImage : '../../../img/jquery/datepicker/calendar.gif',
										buttonImageOnly : true,
										buttonText : "終了日付",
										dateFormat : 'yy/mm/dd',
										showMonthAfterYear : true,
										dayNamesMin : [ '日', '月', '火', '水',
												'木', '金', '土' ],
										monthNames : [ '年1月', '年2月', '年3月',
												'年4月', '年5月', '年6月', '年7月',
												'年8月', '年9月', '年10月', '年11月',
												'年12月' ]
									});
					$('#effectiveStartDate')
							.datepicker(
									{
										showOn : 'button',
										buttonImage : '../../../img/jquery/datepicker/calendar.gif',
										buttonImageOnly : true,
										buttonText : "終了日付",
										dateFormat : 'yy/mm/dd',
										showMonthAfterYear : true,
										dayNamesMin : [ '日', '月', '火', '水',
												'木', '金', '土' ],
										monthNames : [ '年1月', '年2月', '年3月',
												'年4月', '年5月', '年6月', '年7月',
												'年8月', '年9月', '年10月', '年11月',
												'年12月' ]
									});
					$('#expirationDate')
							.datepicker(
									{
										showOn : 'button',
										buttonImage : '../../../img/jquery/datepicker/calendar.gif',
										buttonImageOnly : true,
										buttonText : "終了日付",
										dateFormat : 'yy/mm/dd',
										showMonthAfterYear : true,
										dayNamesMin : [ '日', '月', '火', '水',
												'木', '金', '土' ],
										monthNames : [ '年1月', '年2月', '年3月',
												'年4月', '年5月', '年6月', '年7月',
												'年8月', '年9月', '年10月', '年11月',
												'年12月' ]
									});
				});

function settingJqueryDatePicker() {

	// Monthly Subscription Date picker

	// 日付入力Datepickerの設定
	$('#gddSaleTermFrom').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "開始日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#gddSaleTermTo').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});

	$('#gddTimesaleOpeTermFrom').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "開始日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#gddTimesaleOpeTermTo').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});

	$('#searchFromDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "開始日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchToDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});

	$('#searchTo1Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchFrom2Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "開始日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchTo2Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchFrom3Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "開始日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchTo3Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchFrom4Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "開始日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchTo4Date').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});

	$('#usageStartDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
			
	$('#dateOfNextSalesRecord').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});


	$('#registeredDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});


	$('#searchContractFromDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchContractToDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchUsageStartDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchUsageEndDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchSalesPostingStartDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchSalesPostingEndDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchNextSalesFromDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchNextSalesToDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchValidFromDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchValidToDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchWithdrawalFromDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#searchWithdrawalToDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});
	$('#lastModifiedDate').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});


	$('#dateOfResignation').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});

	$("#workStartDate").datepicker({
		showOn : 'button',
		buttonImage : '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly : true,
		buttonText : "終了日付",
		dateFormat : 'yy/mm/dd',
		showMonthAfterYear : true,
		dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
		monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
				'年8月', '年9月', '年10月', '年11月', '年12月' ]
	});

	$("#workEndDate").datepicker({
		showOn : 'button',
		buttonImage : '../../../img/jquery/datepicker/calendar.gif',
		buttonImageOnly : true,
		buttonText : "終了日付",
		dateFormat : 'yy/mm/dd',
		showMonthAfterYear : true,
		dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
		monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
				'年8月', '年9月', '年10月', '年11月', '年12月' ]
	});
	
	$('#pausePeriod').datepicker(
			{
				showOn : 'button',
				buttonImage : '../../../img/jquery/datepicker/calendar.gif',
				buttonImageOnly : true,
				buttonText : "終了日付",
				dateFormat : 'yy/mm/dd',
				showMonthAfterYear : true,
				dayNamesMin : [ '日', '月', '火', '水', '木', '金', '土' ],
				monthNames : [ '年1月', '年2月', '年3月', '年4月', '年5月', '年6月', '年7月',
						'年8月', '年9月', '年10月', '年11月', '年12月' ]
			});

}

/**
 * ARG1 - 対象オブジェクト ARG2 - disable enable
 */
function cancelProcDates(objId) {

	var myVal = objId.replace("isChecked","cancelProcDate");

	if(document.getElementById(objId).value=="true"){
		$('#'+myVal).datepicker('enable');
		document.getElementById(objId).value="false";
		document.getElementById(myVal).disabled =false;
		$('#'+myVal).val("" );
		document.getElementById(myVal).style.background =" #ffffff url(../../../img/hmma/form/input_bg.gif) no-repeat";
	}else{

		$('#'+myVal).datepicker('disable');
		document.getElementById(myVal).style.background = "#f0f1e7";
		document.getElementById(myVal).disabled =true;
		document.getElementById(myVal).value ="";
		document.getElementById(objId).value="true";

	}
}