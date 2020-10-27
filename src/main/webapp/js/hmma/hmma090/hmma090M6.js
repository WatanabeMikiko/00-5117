//カレンダー
$(document).ready(function(){


	// 日付入力Datepickerの設定
  $('#schFromKoukaiDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#schToKoukaiDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });

	//検索条件のオープン
	if ($("#searchOpenFlg").val() == "true") {

		$(".reflectionacc .accordionbox").css('display','block');
		$(".reflectionacc h4").toggleClass('minus');
	}

	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$("#touroku_div").css('display', 'none');
		$(".delete_func").css('display', 'none');

	}

	$("#schKoukaiOfficeCd").bind("change", changeSchRangeKbn);
	$("#schKoukaiKyaName").bind("change", changeSchRangeKbn);
	changeSchRangeKbn();

});

var changeSchRangeKbn = function(){
	if($("#schKoukaiOfficeCd").val() != ""){
		$("#schKoukaiKyaName").val("");
		$("#schKoukaiKyaName").prop("disabled", true);
	}else{
		$("#schKoukaiKyaName").prop("disabled", false);
	}
	if($("#schKoukaiKyaName").val() != ""){
		$("#schKoukaiOfficeCd").val("");
		$("#schKoukaiOfficeCd").prop("disabled", true);
	}else{
		$("#schKoukaiOfficeCd").prop("disabled", false);
	}
}
