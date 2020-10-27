
var paymentKbnBackup;

$(document).ready(function(){

	paymentKbnBackup = $("#ciPrintPaymentKbn").val();

	paymentKbnChange();
	$("#ciPrintPaymentKbn").change(paymentKbnChange);
	payment2KbnChange();
	$("#ciPrintPayment2Kbn").change(payment2KbnChange);
	payment3KbnChange();
	$("#ciPrintPayment3Kbn").change(payment3KbnChange);

	paymentCntChange();

	corporateSellerFlagChange();
	$("#ciPrintCorporateSellerFlag").change(corporateSellerFlagChange);

	$("#ciPrintContractDate").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"契約日",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintEntranceStartDate").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"入会期間（開始）",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintEntranceEndDate").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"入会期間（終了）",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintServiceStartDate").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"役務提供期間（開始）",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintServiceEndDate").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"役務提供期間（終了）",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintPaymentDate").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"お支払時期",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintPaymentDateForSCInput").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"お支払時期",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintPayment2Date").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"お支払時期",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});
	$("#ciPrintPayment3Date").datepicker({
		showOn: "button",
		buttonImage: "../../../img/jquery/datepicker/calendar.gif",
		buttonImageOnly: true,
		buttonText:"お支払時期",
		dateFormat: "yy/mm/dd",
		showMonthAfterYear: true,
		dayNamesMin:["日","月","火","水","木","金","土"],
		monthNames:["年1月","年2月","年3月","年4月","年5月","年6月","年7月","年8月","年9月","年10月","年11月","年12月"]
	});

	if($("#pdfUrl").val() != ""){
		window.open($("#pdfUrl").val());
		$("#pdfUrl").val("");
	}

});

var paymentKbnChange = function(){
	var kbn = $("#ciPrintPaymentKbn").val();
	if(kbn === "1" || kbn === "2" || kbn === "3" || kbn === "4" || kbn === "7" || kbn === "8" || kbn === "9"){
		$("#paymentOtherSpan").css("display", "none");
		$("#paymentDateTd").prev().removeClass("borderRightNone");
		$("#paymentDate1Span").css("display", "");
		$("#paymentDate2Span").css("display", "none");
		$("#paymentAmountTd").prev().removeClass("borderRightNone");
		$("#paymentAmount1Span").css("display", "");
		$("#paymentAmount2Span").css("display", "none");
		$("#paymentCountTd").prev().addClass("borderRightNone");
		$("#paymentCountSpan").css("display", "none");
		$("#paymentCountShoppingCreditTr").css("display", "none");
		$("#paymentCreditCompanyNameShoppingCreditTr").css("display", "none");
		$("#paymentDateShoppingCreditTr").css("display", "none");
		$("#paymentAmountShoppingCredit1Tr").css("display", "none");
		$("#paymentAmountShoppingCredit2Tr").css("display", "none");
		$("#paymentAmountShoppingCredit3Tr").css("display", "none");
		$("#ciPrintPaymentOther").attr("disabled", "disabled");
		$("#ciPrintPaymentDate").removeAttr("disabled");
		$("#ciPrintPaymentAmount").removeAttr("disabled");
		$("#ciPrintPaymentCreditCompanyName").attr("disabled", "disabled");
		$("#ciPrintPaymentDateForSCInput").attr("disabled", "disabled");
		$("#ciPrintPaymentDebitDay").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountFirst").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountLast").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountUsually").attr("disabled", "disabled");
	}else if(kbn === "5"){
		$("#paymentOtherSpan").css("display", "none");
		$("#paymentDateTd").prev().removeClass("borderRightNone");
		$("#paymentDate1Span").css("display", "none");
		$("#paymentDate2Span").css("display", "");
		$("#paymentAmountTd").prev().removeClass("borderRightNone");
		$("#paymentAmount1Span").css("display", "none");
		$("#paymentAmount2Span").css("display", "");
		$("#paymentCountTd").prev().removeClass("borderRightNone");
		$("#paymentCountSpan").css("display", "");
		$("#paymentCountShoppingCreditTr").css("display", "none");
		$("#paymentCreditCompanyNameShoppingCreditTr").css("display", "none");
		$("#paymentDateShoppingCreditTr").css("display", "none");
		$("#paymentAmountShoppingCredit1Tr").css("display", "none");
		$("#paymentAmountShoppingCredit2Tr").css("display", "none");
		$("#paymentAmountShoppingCredit3Tr").css("display", "none");
		$("#ciPrintPaymentOther").attr("disabled", "disabled");
		$("#ciPrintPaymentDate").attr("disabled", "disabled");
		$("#ciPrintPaymentAmount").attr("disabled", "disabled");
		$("#ciPrintPaymentCreditCompanyName").attr("disabled", "disabled");
		$("#ciPrintPaymentDateForSCInput").attr("disabled", "disabled");
		$("#ciPrintPaymentDebitDay").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountFirst").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountLast").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountUsually").attr("disabled", "disabled");
	}else if(kbn === "10"){
		$("#paymentOtherSpan").css("display", "");
		$("#paymentDateTd").prev().removeClass("borderRightNone");
		$("#paymentDate1Span").css("display", "");
		$("#paymentDate2Span").css("display", "none");
		$("#paymentAmountTd").prev().removeClass("borderRightNone");
		$("#paymentAmount1Span").css("display", "");
		$("#paymentAmount2Span").css("display", "none");
		$("#paymentCountTd").prev().addClass("borderRightNone");
		$("#paymentCountSpan").css("display", "none");
		$("#paymentCountShoppingCreditTr").css("display", "none");
		$("#paymentCreditCompanyNameShoppingCreditTr").css("display", "none");
		$("#paymentDateShoppingCreditTr").css("display", "none");
		$("#paymentAmountShoppingCredit1Tr").css("display", "none");
		$("#paymentAmountShoppingCredit2Tr").css("display", "none");
		$("#paymentAmountShoppingCredit3Tr").css("display", "none");
		$("#ciPrintPaymentOther").removeAttr("disabled");
		$("#ciPrintPaymentDate").removeAttr("disabled");
		$("#ciPrintPaymentAmount").removeAttr("disabled");
		$("#ciPrintPaymentCreditCompanyName").attr("disabled", "disabled");
		$("#ciPrintPaymentDateForSCInput").attr("disabled", "disabled");
		$("#ciPrintPaymentDebitDay").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountFirst").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountLast").attr("disabled", "disabled");
		$("#ciPrintPaymentAmountUsually").attr("disabled", "disabled");
	}else if(kbn === "6"){
		if($("#ciPrintPayment2Enable").val() === "true" || $("#ciPrintPayment3Enable").val() === "true"){
			if(window.confirm("ショッピングクレジットを選択した場合、お支払方法はショッピングクレジットのみとなります。\n追加されているお支払方法を削除してショッピングクレジットを選択しますか？")){
				$("#ciPrintPayment2Enable").val("false");
				$("#ciPrintPayment3Enable").val("false");
			}else{
				$("#ciPrintPaymentKbn").val(paymentKbnBackup);
				return;
			}
		}
		$("#paymentOtherSpan").css("display", "none");
		$("#paymentDateTd").prev().addClass("borderRightNone");
		$("#paymentDate1Span").css("display", "none");
		$("#paymentDate2Span").css("display", "none");
		$("#paymentAmountTd").prev().addClass("borderRightNone");
		$("#paymentAmount1Span").css("display", "none");
		$("#paymentAmount2Span").css("display", "none");
		$("#paymentCountTd").prev().addClass("borderRightNone");
		$("#paymentCountSpan").css("display", "none");
		$("#paymentCountShoppingCreditTr").css("display", "");
		$("#paymentCreditCompanyNameShoppingCreditTr").css("display", "");
		$("#paymentDateShoppingCreditTr").css("display", "");
		$("#paymentAmountShoppingCredit1Tr").css("display", "");
		$("#paymentAmountShoppingCredit2Tr").css("display", "");
		$("#paymentAmountShoppingCredit3Tr").css("display", "");
		$("#ciPrintPaymentOther").attr("disabled", "disabled");
		$("#ciPrintPaymentDate").attr("disabled", "disabled");
		$("#ciPrintPaymentAmount").attr("disabled", "disabled");
		$("#ciPrintPaymentCreditCompanyName").removeAttr("disabled");
		$("#ciPrintPaymentDateForSCInput").removeAttr("disabled");
		$("#ciPrintPaymentDebitDay").removeAttr("disabled");
		$("#ciPrintPaymentAmountFirst").removeAttr("disabled");
		$("#ciPrintPaymentAmountLast").removeAttr("disabled");
		$("#ciPrintPaymentAmountUsually").removeAttr("disabled");
	}
	paymentKbnBackup = kbn;
	paymentCntChange();
}

var payment2KbnChange = function(){
	var kbn = $("#ciPrintPayment2Kbn").val();
	if(kbn === "1" || kbn === "2" || kbn === "3" || kbn === "4" || kbn === "7" || kbn === "8" || kbn === "9"){
		$("#payment2OtherSpan").css("display", "none");
		$("#payment2Date1Span").css("display", "");
		$("#payment2Date2Span").css("display", "none");
		$("#payment2Amount1Span").css("display", "");
		$("#payment2Amount2Span").css("display", "none");
		$("#payment2CountTd").prev().addClass("borderRightNone");
		$("#payment2CountSpan").css("display", "none");
		$("#ciPrintPayment2Other").attr("disabled", "disabled");
		$("#ciPrintPayment2Date").removeAttr("disabled");
		$("#ciPrintPayment2Amount").removeAttr("disabled");
	}else if(kbn === "5"){
		$("#payment2OtherSpan").css("display", "none");
		$("#payment2Date1Span").css("display", "none");
		$("#payment2Date2Span").css("display", "");
		$("#payment2Amount1Span").css("display", "none");
		$("#payment2Amount2Span").css("display", "");
		$("#payment2CountTd").prev().removeClass("borderRightNone");
		$("#payment2CountSpan").css("display", "");
		$("#ciPrintPayment2Other").attr("disabled", "disabled");
		$("#ciPrintPayment2Date").attr("disabled", "disabled");
		$("#ciPrintPayment2Amount").attr("disabled", "disabled");
	}else if(kbn === "10"){
		$("#payment2OtherSpan").css("display", "");
		$("#payment2Date1Span").css("display", "");
		$("#payment2Date2Span").css("display", "none");
		$("#payment2Amount1Span").css("display", "");
		$("#payment2Amount2Span").css("display", "none");
		$("#payment2CountTd").prev().addClass("borderRightNone");
		$("#payment2CountSpan").css("display", "none");
		$("#ciPrintPayment2Other").removeAttr("disabled");
		$("#ciPrintPayment2Date").removeAttr("disabled");
		$("#ciPrintPayment2Amount").removeAttr("disabled");
	}
}

var payment3KbnChange = function(){
	var kbn = $("#ciPrintPayment3Kbn").val();
	if(kbn === "1" || kbn === "2" || kbn === "3" || kbn === "4" || kbn === "7" || kbn === "8" || kbn === "9"){
		$("#payment3OtherSpan").css("display", "none");
		$("#payment3Date1Span").css("display", "");
		$("#payment3Date2Span").css("display", "none");
		$("#payment3Amount1Span").css("display", "");
		$("#payment3Amount2Span").css("display", "none");
		$("#payment3CountTd").prev().addClass("borderRightNone");
		$("#payment3CountSpan").css("display", "none");
		$("#ciPrintPayment3Other").attr("disabled", "disabled");
		$("#ciPrintPayment3Date").removeAttr("disabled");
		$("#ciPrintPayment3Amount").removeAttr("disabled");
	}else if(kbn === "5"){
		$("#payment3OtherSpan").css("display", "none");
		$("#payment3Date1Span").css("display", "none");
		$("#payment3Date2Span").css("display", "");
		$("#payment3Amount1Span").css("display", "none");
		$("#payment3Amount2Span").css("display", "");
		$("#payment3CountTd").prev().removeClass("borderRightNone");
		$("#payment3CountSpan").css("display", "");
		$("#ciPrintPayment3Other").attr("disabled", "disabled");
		$("#ciPrintPayment3Date").attr("disabled", "disabled");
		$("#ciPrintPayment3Amount").attr("disabled", "disabled");
	}else if(kbn === "10"){
		$("#payment3OtherSpan").css("display", "");
		$("#payment3Date1Span").css("display", "");
		$("#payment3Date2Span").css("display", "none");
		$("#payment3Amount1Span").css("display", "");
		$("#payment3Amount2Span").css("display", "none");
		$("#payment3CountTd").prev().addClass("borderRightNone");
		$("#payment3CountSpan").css("display", "none");
		$("#ciPrintPayment3Other").removeAttr("disabled");
		$("#ciPrintPayment3Date").removeAttr("disabled");
		$("#ciPrintPayment3Amount").removeAttr("disabled");
	}
}

var paymentAdd = function(){
	if($("#ciPrintPayment2Enable").val() !== "true"){
		$("#ciPrintPayment2Enable").val("true");
	}else if($("#ciPrintPayment2Enable").val() === "true" && $("#ciPrintPayment3Enable").val() !== "true"){
		$("#ciPrintPayment3Enable").val("true");
	}
	paymentCntChange();
}

var paymentRemove = function(){
	if($("#ciPrintPayment2Enable").val() === "true" && $("#ciPrintPayment3Enable").val() !== "true"){
		$("#ciPrintPayment2Enable").val("false");
	}else if($("#ciPrintPayment2Enable").val() === "true" && $("#ciPrintPayment3Enable").val() === "true"){
		$("#ciPrintPayment3Enable").val("false");
	}
	paymentCntChange();
}

var paymentCntChange = function(){
	if($("#ciPrintPaymentKbn").val() === "6"){
		$("#ciPrintPayment2Enable").val("false");
		$("#ciPrintPayment3Enable").val("false");
	}
	if($("#ciPrintPayment2Enable").val() !== "true" && $("#ciPrintPayment3Enable").val() === "true"){
		$("#ciPrintPayment2Enable").val("false");
		$("#ciPrintPayment3Enable").val("false");
	}
	if($("#ciPrintPayment2Enable").val() === "true"){
		$("#payment2Tr").css("display", "");
	}else{
		$("#payment2Tr").css("display", "none");
	}
	if($("#ciPrintPayment3Enable").val() === "true"){
		$("#payment3Tr").css("display", "");
	}else{
		$("#payment3Tr").css("display", "none");
	}
	if($("#ciPrintPaymentKbn").val() === "6" || $("#ciPrintPayment3Enable").val() === "true"){
		$("#paymentAddBtn").removeClass("btn_3c_s").addClass("btn_3c_s_disabled");
	}else{
		$("#paymentAddBtn").removeClass("btn_3c_s_disabled").addClass("btn_3c_s");

	}
	if($("#ciPrintPayment3Enable").val() === "true"){
		$("#paymentRemoveBtn2").css("display", "none");
	}else{
		$("#paymentRemoveBtn2").css("display", "inline-block");
	}
}

var corporateSellerFlagChange = function(){
	if($("#ciPrintCorporateSellerFlag").is(":checked")){
		$("#ciPrintCorporateSellerName").removeAttr("disabled");
		$("#ciPrintCorporateSellerName").removeClass("disabled");
		$("#ciPrintCorporateSellerRepresentativeName").removeAttr("disabled");
		$("#ciPrintCorporateSellerRepresentativeName").removeClass("disabled");
		$("#ciPrintCorporateSellerTel").removeAttr("disabled");
		$("#ciPrintCorporateSellerTel").removeClass("disabled");
		$("#ciPrintCorporateSellerPostNo").removeAttr("disabled");
		$("#ciPrintCorporateSellerPostNo").removeClass("disabled");
		$("#ciPrintCorporateSellerAddress").removeAttr("disabled");
		$("#ciPrintCorporateSellerAddress").removeClass("disabled");
		$("#corporateSellerAddressByZipCodeBtn").css("display", "inline-block");
		$("#corporateSellerAddressByZipCodeBtnDisabled").css("display", "none");
	}else{
		$("#ciPrintCorporateSellerName").attr("disabled", "disabled");
		$("#ciPrintCorporateSellerName").addClass("disabled");
		$("#ciPrintCorporateSellerRepresentativeName").attr("disabled", "disabled");
		$("#ciPrintCorporateSellerRepresentativeName").addClass("disabled");
		$("#ciPrintCorporateSellerTel").attr("disabled", "disabled");
		$("#ciPrintCorporateSellerTel").addClass("disabled");
		$("#ciPrintCorporateSellerPostNo").attr("disabled", "disabled");
		$("#ciPrintCorporateSellerPostNo").addClass("disabled");
		$("#ciPrintCorporateSellerAddress").attr("disabled", "disabled");
		$("#ciPrintCorporateSellerAddress").addClass("disabled");
		$("#corporateSellerAddressByZipCodeBtn").css("display", "none");
		$("#corporateSellerAddressByZipCodeBtnDisabled").css("display", "inline-block");
	}
}

//更新時の確認
function updateConfirmPdfOutline(){
	return window.confirm("内容を保存し、概要書面を開きます。よろしいですか？");
}

//更新時の確認
function updateConfirmPdfClause(){
	return window.confirm("内容を保存し、契約書を開きます。よろしいですか？");
}