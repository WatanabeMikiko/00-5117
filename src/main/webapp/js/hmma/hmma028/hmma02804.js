
$(document).ready(function(){
	displaySwitch();

	initDateTimePicker();

	//エラーフラグ初期化
	$("#alertMessageFlg").val("false");

	//特定機材設定ボタン切替
	disableDoSpecificEquipmentUseTime($('#specificEquipmentUseFlg').val())

	$(".inputText.hm02804InputTime.timepicker").timepickerCustomize(5,true,undefined,undefined,false);

});

// メインフォームの名称を取得する
function getFormName() {
	return '#hmma02804Form';
}

//PDFの表示
function printEnqPDF() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "sales_total/" + tmpFolder);
	}
}

//施術履歴
function doHmma02805Click() {
	setRegistData();
	linkSubmit("doHmma02805");
}

//予約メモ
function doHmma02806ReservationClick() {
	setRegistData();
	linkSubmit("doHmma02806Reservation");
}

//施術メモ
function doHmma02806SalesClick() {
	setRegistData();
	linkSubmit("doHmma02806Sales");
}

//カルテ
function doHmma02806KokyakuClick() {
	setRegistData();
	linkSubmit("doHmma02806Kokyaku");
}

//電子カルテ for iOS
function doElectronicChartForIOSClick(){
	window.open($('#electronicChartURI').val());
}
