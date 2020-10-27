//カレンダー
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

	$("input[name$='psmPointActive']").bind("change", fieldSetting);
	$("input[name$='systemHakoukigen']").bind("change", fieldSetting);
	$("input[name$='psmPointTarget']").bind("change", fieldSetting);
	$("input[name$='psmPointCreateKbn']").bind("change", fieldSetting);
	$("input[name$='psmPointDenominationFlag']").bind("change", fieldSetting);
	$("input[name$='psmPointCashKbn']").bind("change", fieldSetting);
	$("input[name$='psmPointCreditKbn']").bind("change", fieldSetting);
	$("input[name$='psmPointTicketKbn']").bind("change", fieldSetting);
	$("input[name$='psmPointPointKbn']").bind("change", fieldSetting);
	$("input[name$='psmPointReceivableKbn']").bind("change", fieldSetting);
	fieldSetting();

});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#psmPointUseTermFrom').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#psmPointUseTermTo').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
}

var fieldSetting = function(){

	//ポイントシステム
	if($("input[name$='psmPointActive']:checked").val() === "true"){
		//ポイントシステム:利用する
		$(".pointActiveDisp").css("display", "");

		//発行期間
		if($("input[name$='systemHakoukigen']:checked").val() === "1"){
			//発行期間:期間限定
			$("#psmPointUseTermFrom").setDisabled(false).datepicker("enable");
			$("#psmPointUseTermTo").setDisabled(false).datepicker("enable");
		}else if($("input[name$='systemHakoukigen']:checked").val() === "2"){
			//発行期間:無期限
			$("#psmPointUseTermFrom").setDisabled(true).datepicker("disable").val("");
			$("#psmPointUseTermTo").setDisabled(true).datepicker("disable").val("");
		}

		//ポイント付与方法の選択部分
		$("input[name$='psmPointTarget']").each(function(index, element){
			if($(element).attr("checked")){
				$(element).parents("a").addClass("stay");
			}else{
				$(element).parents("a").removeClass("stay");
			}
		});

		//ポイント付与方法
		if($("input[name$='psmPointTarget']:checked").val() === "1"
			|| $("input[name$='psmPointTarget']:checked").val() === "2"){
			if($("input[name$='psmPointTarget']:checked").val() === "1"){
				//ポイント付与方法:合計支払い金額
				$(".pointTarget1Disp").css("display", "");
				$(".pointTarget2Disp").css("display", "none");
			}else if($("input[name$='psmPointTarget']:checked").val() === "2"){
				//ポイント付与方法:商品ごと支払い金額
				$(".pointTarget1Disp").css("display", "none");
				$(".pointTarget2Disp").css("display", "");
			}
			//ポイント付与方法:合計支払い金額 又は 商品ごと支払い金額
			$(".pointTarget1_2Disp").css("display", "");
			$(".pointTarget3Disp").css("display", "none");
			$("#psmPointVisit").setDisabled(true);

			//ポイント付与基準
			if($("input[name$='psmPointCreateKbn']:checked").val() === "1"){
				//ポイント付与基準:基準金額
				$(".pointCreateKbn1Disp").css("display", "");
				$(".pointCreateKbn2Disp").css("display", "none");
			}else if($("input[name$='psmPointCreateKbn']:checked").val() === "2"){
				//ポイント付与基準:付与率
				$(".pointCreateKbn1Disp").css("display", "none");
				$(".pointCreateKbn2Disp").css("display", "");
			}

			//金種別ポイント付与単価設定
			if($("input[name$='psmPointDenominationFlag']:checked").val() === "true"){
				//金種別ポイント付与単価設定:個別に設定
				$("#psmPointCreatePrice").setDisabled(true);
				$("#psmPointCreateCashPrice").setDisabled($("input[name$='psmPointCashKbn']:checked").val() !== "true");
				$("#psmPointCreateCreditPrice").setDisabled($("input[name$='psmPointCreditKbn']:checked").val() !== "true");
				$("#psmPointCreateTicketPrice").setDisabled($("input[name$='psmPointTicketKbn']:checked").val() !== "true");
				$("#psmPointCreatePointPrice").setDisabled($("input[name$='psmPointPointKbn']:checked").val() !== "true");
				$("#psmPointCreateReceivablePrice").setDisabled($("input[name$='psmPointReceivableKbn']:checked").val() !== "true");
			}else{
				//金種別ポイント付与単価設定:一括設定
				if($("input[name$='psmPointCashKbn']:checked").val() !== "true"
						&& $("input[name$='psmPointCreditKbn']:checked").val() !== "true"
						&& $("input[name$='psmPointTicketKbn']:checked").val() !== "true"
						&& $("input[name$='psmPointPointKbn']:checked").val() !== "true"
						&& $("input[name$='psmPointReceivableKbn']:checked").val() !== "true"){
					$("#psmPointCreatePrice").setDisabled(true);
				}else{
					$("#psmPointCreatePrice").setDisabled(false);
				}
				$("#psmPointCreateCashPrice").setDisabled(true);
				$("#psmPointCreateCreditPrice").setDisabled(true);
				$("#psmPointCreateTicketPrice").setDisabled(true);
				$("#psmPointCreatePointPrice").setDisabled(true);
				$("#psmPointCreateReceivablePrice").setDisabled(true);
			}

		}else if($("input[name$='psmPointTarget']:checked").val() === "3"){
			//ポイント付与方法:来店ごと
			$(".pointTarget1Disp").css("display", "none");
			$(".pointTarget2Disp").css("display", "none");
			$(".pointTarget1_2Disp").css("display", "none");
			$(".pointTarget3Disp").css("display", "");
			$("#psmPointVisit").setDisabled(false);
			$(".pointTarget1_2Disp").find("input[type='text']").setDisabled(true);
		}
	}else{
		//ポイントシステム:利用しない
		$(".pointActiveDisp").css("display", "none");
		$(".pointActiveDisp").find("input[type='text']").setDisabled(true);
	}

};

(function ( $ ) {
	$.fn.setDisabled = function(disabledFlag){
		return this.each(function(index, element){
			var $element = $(element);
			if(disabledFlag){
				return $element.addClass("disabled").attr("disabled", true);
			}else{
				return $element.removeClass("disabled").attr("disabled", false);
			}
		});
	};
}( jQuery ));