// マスタメンテ - スタッフ休日設定画面
// jQuery拡張(propメソッドがなかったので、必要な機能を有したpropを追加。)
$.fn.prop = function(name, value) {
	if (value == null) {
		return $(this).attr(name) != null && $(this).attr(name) != "";
	}
	if (value == true) {
		$(this).attr(name, "true");
	}
	else {
		$(this).removeAttr(name);
	}
	return $(this);
}

$(document).ready(function(){

	openHmma09086DeleteDialog('hmma09086');
	openHmma09086HolidayDialog('hmma09086');
	openHmma09086WorkDayDialog('hmma09086');
	openHmma09086ShiftPatternDialog('hmma09086');
	openHmma09086TokuteiAddDialog('hmma09086');

	//シフトの選択チェックが１つでもあれば、ボタンを有効、一つも無ければ、無効
	checkValue();

	FixedMidashi.create();

	if($("#isTenpo").text() == ""){
		return ;
	}
});

function getSysYYYYMM() {
	zero=new String("0");
	today=new Date();
	var y=today.getFullYear();
	var m=today.getMonth()+1;
	if (m < 10) {
		// 月が1桁の場合の、左0パディング
		m=zero+m;
	}
	return y+m;
}

function getYearListSelected() {
	// 年リストの選択値取得
	var yearSelect = document.getElementById('year');
	var yearOptions = document.getElementById('year').options;
	return yearOptions.item(yearSelect.selectedIndex).value;
}

function getMonthListSelected() {
	zero=new String("0");
	// 月リストの選択値取得
	var monthSelect = document.getElementById('month');
	var monthOptions = document.getElementById('month').options;
	return monthOptions.item(monthSelect.selectedIndex).value;
}

// 年月リスト選択時処理
// selectboxがクリックされた時に変更前の値を保持する keep value before changed when selectbox clicked
// この値を使ってよいのはselectboxが変更されたがrequestを行えない場合のみ these can be used only in when selectbox changed while waiting response
var nowSelYear;
var nowSelMonth;
function onClickYearMonth() {
	nowSelYear = $('#year').val();
	nowSelMonth = $('#month').val();
}

function changeYearMonth(){
	zero=new String("0");
	// 過去日チェック
	var targetM = getMonthListSelected();
	if (targetM < 10) {
		// 月が1桁の場合の、左0パディング
		targetM=zero+targetM;
	}
	if (getSysYYYYMM() > getYearListSelected()+targetM) {
		alert("過去日は表示できません。");
		if ($('#beforeMonth').val() != getMonthListSelected()) {
			$('#month').val($('#beforeMonth').val());
		} else {
			if ($('#beforeYear').val() != getYearListSelected()) {
				$('#year').val($('#beforeYear').val());
			}
		}
	} else {
		if (submitcount > 0) {
			doubleSubmitChk();	// calling for only to show alert
			$('#month').val(nowSelMonth);
			$('#year').val(nowSelYear);
		} else {
			document.getElementById('doChangeYearMonth').click();
			$('#beforeMonth').val($('#month').val());
			$('#beforeYear').val($('#year').val());
		}
	}
}

function prevMonth(){
	if (submitcount > 0) {
		return doubleSubmitChk();	// calling for only to show alert
	}
	var yearIdx = document.getElementById('year').selectedIndex;
	var monthIdx = document.getElementById('month').selectedIndex;
	if (monthIdx == 0) {
		monthIdx=document.getElementById('month').length-1;
		yearIdx=yearIdx-1;
	} else {
		monthIdx--;
	}
	document.getElementById('year').selectedIndex=yearIdx;
	document.getElementById('month').selectedIndex=monthIdx
	document.getElementById('doChangeYearMonth').click();
}

function nextMonth(){
	if (submitcount > 0) {
		return doubleSubmitChk();	// calling for only to show alert
	}
	var yearIdx = document.getElementById('year').selectedIndex;
	var monthIdx = document.getElementById('month').selectedIndex;

	if (monthIdx == document.getElementById('month').length-1) {
		monthIdx=0;
		yearIdx=yearIdx+1;
	} else {
		monthIdx++;
	}
	document.getElementById('year').selectedIndex=yearIdx;
	document.getElementById('month').selectedIndex=monthIdx;
	document.getElementById('doChangeYearMonth').click();

}
function getDayElement(elementChilds) {
	for(var i=0;i<elementChilds.length;i++){
		var element = elementChilds[i];
		if(element != null && element.nodeName=="INPUT"){
			return element.value;
		}
	}
}
function getStaffIdElement(elementChilds) {
	for(var i=0;i<elementChilds.length;i++){
		var element = elementChilds[i];
		if(element != null && element.nodeName=="SPAN"){
			return element.innerHTML;
		}
	}
}

function setTargetCell(row, col, day, staffId) {
	document.getElementById("targetRowIdx").value=row;
	document.getElementById("targetColIdx").value=col;
	document.getElementById("targetDay").value=day;
	document.getElementById("targetStaffId").value=staffId;
}

function clickWorkCell(row, col, elementChilds) {
	var day = getDayElement(elementChilds);
	var staffId = getStaffIdElement(elementChilds);
	setTargetCell(row, col, day, staffId);
	openDelDialog();
}

function clickHolidayCell(row, col, elementChilds) {
	var day = getDayElement(elementChilds);
	var staffId = getStaffIdElement(elementChilds);
	setTargetCell(row, col, day, staffId);
	openDelDialog();
}

function clickNonDataCell(row, col, elementChilds, isChangeDlgWidth  ) {
	var day = getDayElement(elementChilds);
	var staffId = getStaffIdElement(elementChilds);
	setTargetCell(row, col, day, staffId);
//	openAddDialog( isChangeDlgWidth );
}

function openAddDialog( isChangeDlgWidth ){
	// 追加ダイアログ
	today=new Date();
	src = "../hmma090/hmma09086a.html?dummy="+today.getTime();

	if( isChangeDlgWidth ) {
		html = '<a id="closehmma09086a" style="display:none;">close</a><iframe width="470px" height="595px" src="' + src + '" frameborder="0" />';
	} else {
		html = '<a id="closehmma09086a" style="display:none;">close</a><iframe width="470px" height="595px" src="' + src + '" frameborder="0" />';
	}

	$("#shiftTableAddModal").html( html );

	// 暗転スクリーンの幅取得
	var overlayWidth = $("#shiftTableAddModal").parent().outerWidth();
	var overlayLeft = $(window).scrollLeft();

	// 予約モーダル設定
	$('#shiftTableAddModal').lightbox_me_09086custom({
		centered : true,
		overlaySpeed : 0,
		lightboxSpeed : 0,
		closeSelector : "#closehmma09086a",
		closeClick : false
	}, overlayWidth, overlayLeft);
}
function openDelDialog(){
	// 削除ダイアログ
	today=new Date();
	src = "../hmma090/hmma09086d.html?dummy="+today.getTime();
	html = '<a id="closehmma09086d" style="display:none;">close</a><iframe width="470px" height="595px" src="' + src + '" frameborder="0" />';
	$("#shiftTableDelModal").html( html );

	// 暗転スクリーンの幅取得
	var overlayWidth = $("#shiftTableAddModal").parent().outerWidth();
	var overlayLeft = $(window).scrollLeft();

	// 予約モーダル設定
	$('#shiftTableDelModal').lightbox_me_09086custom({
		centered : true,
		overlaySpeed : 0,
		lightboxSpeed : 0,
		closeSelector : "#closehmma09086d",
		closeClick : false
	}, overlayWidth, overlayLeft);
}

//PDFの表示
function printEnqPDF()
{
		var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
		if (pdfPrintFlg == "true") {
			document.getElementById('pdfPrintFlg').value = false;
			var hmDataUrl = document.getElementById('hmDataUrl').value;
			var tmpFolder = document.getElementById('tmpFolder').value;
			window.open(hmDataUrl + "shift/" + tmpFolder + "/shift_pattern.pdf?t=" + getStrHHMMSS());
		}
}

/**
 * 削除ダイアログ起動
 * @param target
 */
function openHmma09086DeleteDialog(invoker){

	if($("#deleteFlg").val() == "true"){
		if($("#weekDayFlg").val() == "false"){
			html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="200px" src="../hmma090/hmma09086Dialog01.html?invoker=' + invoker + '" frameborder="0" />';
			$("#delModal").html( html );

			// 店舗グループ選択モーダル設定
			$('#delModal').lightbox_me({
				centered		: true,
				overlaySpeed	: 0,
				lightboxSpeed	: 0,
				closeSelector	: "#close",
				closeClick		: false
			});
		} else {
			html = '<a id="close" style="display:none;">close</a><iframe width="520px" height="230px" src="../hmma090/hmma09086Dialog02.html?invoker=' + invoker + '" frameborder="0" />';
			$("#delTokuteiModal").html( html );

			// 店舗グループ選択モーダル設定
			$('#delTokuteiModal').lightbox_me({
				centered		: true,
				overlaySpeed	: 0,
				lightboxSpeed	: 0,
				closeSelector	: "#close",
				closeClick		: false
			});
		}
	}
}

/**
 * 休日追加ダイアログ起動
 * @param target
 */
function openHmma09086HolidayDialog(invoker){

	if($("#holidayAddFlg").val() == "true"){

		html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="200px" src="../hmma090/hmma09086Dialog03.html?invoker=' + invoker + '" frameborder="0" />';
		$("#delModal").html( html );

		// 店舗グループ選択モーダル設定
		$('#delModal').lightbox_me({
			centered		: true,
			overlaySpeed	: 0,
			lightboxSpeed	: 0,
			closeSelector	: "#close",
			closeClick		: false
		});
	}
}

/**
 * 日付追加ダイアログ起動
 * @param target
 */
function openHmma09086WorkDayDialog(invoker){

	if($("#workDayAddFlg").val() == "true"){

		html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="220px" src="../hmma090/hmma09086Dialog04.html?invoker=' + invoker + '" frameborder="0" />';
		$("#delModal").html( html );

		// 店舗グループ選択モーダル設定
		$('#delModal').lightbox_me({
			centered		: true,
			overlaySpeed	: 0,
			lightboxSpeed	: 0,
			closeSelector	: "#close",
			closeClick		: false
		});
	}
}

/**
 * シフトパターン追加ダイアログ起動
 * @param target
 */
function openHmma09086ShiftPatternDialog(invoker){

	if($("#shiftPatternAddFlg").val() == "true"){

		html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="220px" src="../hmma090/hmma09086Dialog05.html?invoker=' + invoker + '" frameborder="0" />';
		$("#delModal").html( html );

		// 店舗グループ選択モーダル設定
		$('#delModal').lightbox_me({
			centered		: true,
			overlaySpeed	: 0,
			lightboxSpeed	: 0,
			closeSelector	: "#close",
			closeClick		: false
		});
	}
}

/**
 * 特定曜日追加ダイアログ起動
 * @param target
 */
function openHmma09086TokuteiAddDialog(invoker){

	if($("#tokuteiAddFlg").val() == "true"){

		html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="220px" src="../hmma090/hmma09086Dialog06.html?invoker=' + invoker + '" frameborder="0" />';
		$("#delModal").html( html );

		// 店舗グループ選択モーダル設定
		$('#delModal').lightbox_me({
			centered		: true,
			overlaySpeed	: 0,
			lightboxSpeed	: 0,
			closeSelector	: "#close",
			closeClick		: false
		});
	}
}

/**
 * 削除ダイアログcallback関数
 */
function callBackAuthRequestDialog() {
	linkSubmit( "doDelete" );
	closeTodoModal();
	parent.$('#close').click();
}

/**
 * 特定曜日日付のみ削除ダイアログcallback関数
 */
function callBackTokuteiDialog() {
	linkSubmit( "doTokuteiDelete" );
	closeTodoModal();
	parent.$('#close').click();
}

/**
 * 休日追加ダイアログcallback関数
 */
function callBackHolidayDialog() {

	linkSubmit( "doHmma09086Holiday" );
	closeTodoModal();
	parent.$('#close').click();
}

/**
 * 日付追加ダイアログcallback関数
 */
function callBackWorkDayDialog() {

	linkSubmit( "doHmma090B11" );
	closeTodoModal();
	parent.$('#close').click();
}

/**
 * シフトパターン追加ダイアログcallback関数
 */
function callBackShiftPatternDialog() {

	linkSubmit( "doHmma090B0" );
	closeTodoModal();
	parent.$('#close').click();
}

/**
 * 特定曜日追加ダイアログcallback関数
 */
function callBackTokuteiAddDialog() {

	linkSubmit( "doHmma090B12" );
	closeTodoModal();
	parent.$('#close').click();
}

/**
 * モーダルクローズ処理
 */
function closeTodoModal() {

	$("#holidayAddFlg").val(false);
	$("#shiftPatternAddFlg").val( false );
	$("#workDayAddFlg").val( false );
	$("#tokuteiAddFlg").val( false );
	$("#deleteFlg").val( false );
	parent.$('#close').click();
}

/**
 * 特定曜日紐付く日付削除モーダル処理
 */
function closeModalTokuteiDel() {
	parent.callBackAuthRequestDialog() ;
}

/**
 * 特定曜日　選択日付削除モーダル処理
 */
function closeModalTokuteiAllDel() {
	parent.callBackTokuteiDialog() ;
}

/**
 * 休日追加モーダル処理
 */
function closeModalHoliday() {
	parent.callBackHolidayDialog() ;
}
/**
 * 日付追加モーダル処理
 */
function closeModalWorkDay() {
	parent.callBackWorkDayDialog() ;
}
/**
 * シフトパターン追加モーダル処理
 */
function closeModalShiftPattern() {
	parent.callBackShiftPatternDialog() ;
}
/**
 * 特定曜日追加モーダル処理
 */
function closeModalTokutei() {
	parent.callBackTokuteiAddDialog() ;
}

/**
 * スクロール位置の保持後、画面遷移
 */
function saveScrollLinkSubmit(btnId) {

	$("#scrollTopVal").val($("#scrlDiv").scrollTop());
	$("#scrollLeftVal").val($("#scrlDiv").scrollLeft());

	linkSubmit(btnId);

}

/**
 * シフトの選択チェックが１つでもあれば、ボタンを有効、一つも無ければ、無効
 * 画面初期表示、シフトのチェックで呼び出される
 */
function checkValue() {

	var checkCnt = 0;
	checkCnt += $(':checkbox[id$=checkBoxFlg1]:checked').size();
	checkCnt += $(':checkbox[id$=checkBoxFlg2]:checked').size();
	checkCnt += $(':checkbox[id$=checkBoxFlg3-1]:checked').size();
	checkCnt += $(':checkbox[id$=checkBoxFlg3-2]:checked').size();
	checkCnt += $(':checkbox[id$=checkBoxFlg3-3]:checked').size();
	checkCnt += $(':checkbox[id$=checkBoxFlg4]:checked').size();

	//選択されたシフト有り
	if (checkCnt > 0) {

		$("#doHmma09086HolidayCheck").removeAttr('disabled');
		$("#doHmma09086HolidayCheckLink").removeClass("disabled");

		$("#doHmma090B0ShiftPatternCheck").removeAttr('disabled');
		$("#doHmma090B0ShiftPatternCheckLink").removeClass("disabled");

		$("#doHmma090B11WorkDayCheck").removeAttr('disabled');
		$("#doHmma090B11WorkDayCheckLink").removeClass("disabled");

		$("#doHmma090B12TokuteiCheck").removeAttr('disabled');
		$("#doHmma090B12TokuteiCheckLink").removeClass("disabled");

		$("#doCheckEdit").removeAttr('disabled');
		$("#doCheckEditLink").removeClass("disabled");

		$("#doClear").removeAttr('disabled');
		$("#doClearLink").removeClass("disabled");

		$("#doHmma09086Delete").removeAttr('disabled');
		$("#doHmma09086DeleteLink").removeClass("disabled");

	} else {

		$("#doHmma09086HolidayCheck").attr('disabled', 'disabled');
		$("#doHmma09086HolidayCheckLink").addClass("disabled");

		$("#doHmma090B0ShiftPatternCheck").attr('disabled', 'disabled');
		$("#doHmma090B0ShiftPatternCheckLink").addClass("disabled");

		$("#doHmma090B11WorkDayCheck").attr('disabled', 'disabled');
		$("#doHmma090B11WorkDayCheckLink").addClass("disabled");

		$("#doHmma090B12TokuteiCheck").attr('disabled', 'disabled');
		$("#doHmma090B12TokuteiCheckLink").addClass("disabled");

		$("#doCheckEdit").attr('disabled', 'disabled');
		$("#doCheckEditLink").addClass("disabled");

		$("#doClear").attr('disabled', 'disabled');
		$("#doClearLink").addClass("disabled");

		$("#doHmma09086Delete").attr('disabled', 'disabled');
		$("#doHmma09086DeleteLink").addClass("disabled");

	}
}
