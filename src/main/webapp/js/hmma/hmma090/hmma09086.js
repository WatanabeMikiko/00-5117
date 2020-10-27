// マスタメンテ - スタッフ休日設定画面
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
    var yearOptions =
        document.getElementById('year').options;
    return yearOptions.item(yearSelect.selectedIndex).value;
}

function getMonthListSelected() {
	zero=new String("0");
	// 月リストの選択値取得
	var monthSelect = document.getElementById('month');
    var monthOptions =
        document.getElementById('month').options;
    return monthOptions.item(monthSelect.selectedIndex).value;
}

// 年月リスト選択時処理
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
		document.getElementById('doChangeYearMonth').click();
		$('#beforeMonth').val($('#month').val());
		$('#beforeYear').val($('#year').val());
	}
}

function prevMonth(){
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

function clickNonDataCell(row, col, elementChilds, isChangeDlgWidth ) {
	var day = getDayElement(elementChilds);
	var staffId = getStaffIdElement(elementChilds);
	setTargetCell(row, col, day, staffId);
	openAddDialog( isChangeDlgWidth );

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

