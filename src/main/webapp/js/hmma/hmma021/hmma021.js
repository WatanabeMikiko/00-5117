/**
 * ready
 */
if(typeof jQuery != 'undefined'){
	$(document).ready(function(){
		if($('#calendarOpenFlag').size() == 0) return;
		if($('#calendarOpenFlag').val() == 'true'){
			$('#calendarDropdown').addClass('dropdownNormal dropdownNormal_open');
			$('#calendarOpenCloseContainer').css('display', '');
			$('#calendarOpenClose').html('カレンダーを閉じる');
		}
	});
}

// 検索条件選択時処理
function changeCondition(myform) {
	document.getElementById('listSelected').value = true;
	document.getElementById(myform).submit()
}
// 商品リスト選択時処理
function changeGoods(myform) {
	document.getElementById('goodsListSelected').value = true;
	document.getElementById(myform).submit()
}
// 担当リスト選択時処理
function changeTantou(myform) {
	document.getElementById('haUserListSelected').value = true;
	document.getElementById(myform).submit()
}

// 月間リスト選択時処理
function changeMontjly(myform) {
	document.getElementById('monthlySelected').value = true;
	document.getElementById(myform).submit()
}

// 曜日リスト選択時処理
function changeWeek(myform) {
	document.getElementById('weekSelected').value = true;
	document.getElementById(myform).submit()
}

//月間カレンダー選択時処理
function selectMonthlyCalendar(myform,year,month){
	document.getElementById('year').value = year;
	document.getElementById('month').value = month;
	document.getElementById('monthlySelected').value = true;
	document.getElementById(myform).submit();
}

//会計期間カレンダー選択時処理
function selectAccountingPeriodCalendar(myform,accountingPeriod){
	document.getElementById('accountingPeriod').value = accountingPeriod;
	document.getElementById('monthlySelected').value = true;
	document.getElementById(myform).submit();
}

//会計期間カレンダー選択時処理
function selectAccountingPeriodCalendar1(myform,accountingPeriod,period,accPeriodItemIndex,listNo){
	document.getElementById('listNo').value = listNo;
	document.getElementById('periodNo').value = period;
	document.getElementById('accountingPeriodItemIndex').value = accPeriodItemIndex;
	document.getElementById('accountingPeriod').value = accountingPeriod;
	document.getElementById('monthlySelected').value = true;
	document.getElementById(myform).submit();
}

//リンクチェック
function daysLimitCheck(){

	if( 'true' == document.getElementById('nextDataFlg').value ){
		return true;
	}else{
	alert("詳細を参照する場合は、期間を" + document.getElementById('daysLimit').value + "日以内に設定してご利用ください。");
		return false;
	}
}

//PDFの表示
function printEnqPDF()
{
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "sales_total/" + tmpFolder + "/sales_total.pdf?t=" + getStrHHMMSS());
	}
}

/**
 * 会計詳細ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02141 = function( officeCd, salTermId, salesNo ) {

	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02141.html?newwindow=true&officeCd=' + officeCd + '&salTermId=' + salTermId + '&salesNo=' + salesNo + '&dispZeinuki=' + dispZeinuki, winName, features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 会計別集計ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02142 = function( openDate, timely ) {
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02142.html?newwindow=true&openDate=' + openDate + '&timely=' + timely + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 会計別集計ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02143 = function( timely ) {
	if( daysLimitCheck() ){
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02143.html?newwindow=true&timely=' + timely + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
		if (window.focus) {
			winName.focus();
		}
	}

}

/**
 * 会計別集計ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02143ByHaUser = function( timely ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectHaUserId = document.getElementById('selectHaUserId').value;
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02143.html?newwindow=true&timely=' + timely + '&selectHaUserId=' + selectHaUserId + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
		if (window.focus) {
			winName.focus();
		}
	}
}

/**
 * 会計別集計ウインドウの呼び出し
 */
var callHmma02145 = function( weekCd ) {
	if( daysLimitCheck() ){
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02145.html?newwindow=true&weekCd=' + weekCd + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
		if (window.focus) {
			winName.focus();
		}
	}

}

/**
 * 会計別集計（商品別）ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02152 = function( openDate, timely ) {

	var selectGoodsId = document.getElementById('selectGoodsId').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02152.html' +
		'?newwindow=true&openDate=' + openDate +
		'&timely=' + timely +
		'&selectGoodsId=' + selectGoodsId +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計別集計ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02153 = function( timely, sumSadAmount, sumSalTotal ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectGoodsId = document.getElementById('selectGoodsId').value;
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=950;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;

		winName = window.open('../hmma021/hmma02153.html' +
			'?newwindow=true' +
			'&timely=' + timely +
			'&selectGoodsId=' + selectGoodsId +
			'&sumSadAmount=' + sumSadAmount +
			'&sumSalTotal=' + sumSalTotal +
			'&kijyunDateStart=' + kijyunDateStart +
			'&kijyunDateEnd=' + kijyunDateEnd +
			'&schTenpoGroup=' + schTenpoGroup +
			'&dispZeinuki=' + dispZeinuki,
			winName,features);

		if (window.focus) {
			winName.focus();
		}
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02154 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var timely = document.getElementById('timely').value;
	var selectGoodsId = document.getElementById('selectGoodsId').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=950;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02154.html' +
		'?newwindow=true' +
		'&timely=' + timely +
		'&selectGoodsId=' + selectGoodsId +
		'&kijyunDateStart=' + kijyunDateStart +
		'&kijyunDateEnd=' + kijyunDateEnd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計別集計ウインドウの呼び出し
 */
var callHmma02155 = function( weekCd, sumSadAmount, sumSalTotal ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectGoodsId = document.getElementById('selectGoodsId').value;
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02155.html' +
			'?newwindow=true' +
			'&weekCd=' + weekCd +
			'&selectGoodsId=' + selectGoodsId +
			'&sumSadAmount=' + sumSadAmount +
			'&sumSalTotal=' + sumSalTotal +
			'&kijyunDateStart=' + kijyunDateStart +
			'&kijyunDateEnd=' + kijyunDateEnd +
			'&schTenpoGroup=' + schTenpoGroup +
			'&dispZeinuki=' + dispZeinuki,
			winName,features);
		if (window.focus) {
			winName.focus();
		}
	}

}

/**
 * 会計年別集計グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02156 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var weekCd = document.getElementById('weekCd').value;
	var selectGoodsId = document.getElementById('selectGoodsId').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	//var features = Option;
	winName = window.open('../hmma021/hmma02156.html' +
		'?newwindow=true&weekCd=' + weekCd +
		'&selectGoodsId=' + selectGoodsId +
		'&kijyunDateStart=' + kijyunDateStart +
		'&kijyunDateEnd=' + kijyunDateEnd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02104 = function() {

	var selDateDsp = document.getElementById('selDateDsp').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w		=1000;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02104.html?newwindow=true&selDateDsp=' + selDateDsp + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計月別集計グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02106 = function() {

	var selMonthlyDsp = document.getElementById('selMonthlyDsp').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	// 出力期間指定フラグ
	var outputRangeSelected;
	// 出力期間開始
	var outputStartDate;
	// 出力期間終了
	var outputEndDate;
	// 来店組数(合計)
	var totalSalGroupCount;

	if(document.getElementById('outputRangeSelected')) {
		outputRangeSelected = document.getElementById('outputRangeSelected').value;
	} else {
		outputRangeSelected = null;
	}

	if(document.getElementById('outputStartDate')) {
		outputStartDate = document.getElementById('outputStartDate').value;
	} else {
		outputStartDate = null;
	}

	if(document.getElementById('outputEndDate')) {
		outputEndDate = document.getElementById('outputEndDate').value;
	} else {
		outputEndDate = null;
	}

	if(document.getElementById('totalSalGroupCount')) {
		totalSalGroupCount = document.getElementById('totalSalGroupCount').value;
	} else {
		totalSalGroupCount = null;
	}

	var w		=1000;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
//	winName = window.open('../hmma021/hmma02106.html?newwindow=true&selMonthlyDsp=' + selMonthlyDsp + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
//	winName = window.open('../hmma021/hmmaChartTest.html?newwindow=true&selMonthlyDsp=' + selMonthlyDsp + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki + '&outputRangeSelected=' + outputRangeSelected + '&outputStartDate=' + outputStartDate + '&outputEndDate=' + outputEndDate ,winName,features);
	if(outputRangeSelected !== null && outputStartDate !== null && outputEndDate !== null) {
		winName = window.open('../hmma021/hmma02106.html?newwindow=true&selMonthlyDsp=' + selMonthlyDsp + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki + '&outputRangeSelected=' + outputRangeSelected + '&outputStartDate=' + outputStartDate + '&outputEndDate=' + outputEndDate ,winName,features);
	}else{
		winName = window.open('../hmma021/hmma02106.html?newwindow=true&selMonthlyDsp=' + selMonthlyDsp + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki + '&totalSalGroupCount=' + totalSalGroupCount ,winName,features);
	}
	if (window.focus) {
		winName.focus();
	}
}


/**
 * 会計年別集計グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02108 = function() {

	var selApNo = document.getElementById('selApNo').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	//出力期間指定フラグ
	var outputRangeSelected = document.getElementById('outputRangeSelected').value;
	// 出力期間開始
	var outputStartMonth = document.getElementById('outputStartMonth').value;
	// 出力期間終了
	var outputEndMonth = document.getElementById('outputEndMonth').value;
	var w		=1000;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
//	winName = window.open('../hmma021/hmma02108.html?newwindow=true&selApNo=' + selApNo + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	// yyyy/MM/ddの形で日付を渡さないと、うまくリクエストパラメータがメンバーにバインドされないので、'/01'を付加
	winName = window.open('../hmma021/hmma02108.html?newwindow=true&selApNo=' + selApNo + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki + '&outputRangeSelected=' + outputRangeSelected + '&outputStartMonth=' + outputStartMonth + '/01' + '&outputEndMonth=' + outputEndMonth + '/01' ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計年別集計グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02144 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var timely = document.getElementById('timely').value;
	var selectHaUserId = document.getElementById('selectHaUserId').value;
	var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;

	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02144.html?newwindow=true&timely=' + timely + '&selectHaUserId=' + selectHaUserId + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&=selectSalConsumerKbn=' + selectSalConsumerKbn + '&dispZeinuki=' + dispZeinuki,winName,features);
	if (window.focus) {
		winName.focus();
	}

}



/**
 * 会計年別集計グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02146 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var weekCd = document.getElementById('weekCd').value;
	var selectHaUserId = document.getElementById('selectHaUserId').value;
	var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02146.html?newwindow=true&weekCd=' + weekCd + '&selectHaUserId=' + selectHaUserId + '&selectSalConsumerKbn=' + selectSalConsumerKbn + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02102 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=1000;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02102.html?newwindow=true&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02110 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	var week = document.getElementById('week').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=1000;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02110.html?newwindow=true&week=' + week + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02120 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var week = document.getElementById('week').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	var selectGoodsId = document.getElementById('selectGoodsId').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w		=1000;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02120.html' +
		'?newwindow=true' +
		'&week=' + week +
		'&schTenpoGroup=' + schTenpoGroup +
		'&selectGoodsId=' + selectGoodsId +
		'&kijyunDateStart=' + kijyunDateStart +
		'&kijyunDateEnd=' + kijyunDateEnd +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02112 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	var selectGoodsId = document.getElementById('selectGoodsId').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=1000;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02112.html' +
		'?newwindow=true' +
		'&schTenpoGroup=' + schTenpoGroup +
		'&selectGoodsId=' + selectGoodsId +
		'&kijyunDateStart=' + kijyunDateStart +
		'&kijyunDateEnd=' + kijyunDateEnd +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計詳細客層別-日別ウインドウの呼び出し
 */
var callHmma02133 = function( kbnCd, goodsFlg, tantouFlg) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=1000;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02133.html' +
		'?newwindow=true' +
		'&kbnCd=' + kbnCd +
		'&goodsFlg=' + goodsFlg +
		'&tantouFlg=' + tantouFlg +
		'&kijyunDate=' + hikakuDate1 +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計詳細客層別-月別ウインドウの呼び出し
 */
var callHmma02135 = function( kbnCd, goodsFlg, tantouFlg) {

	var year = document.getElementById('year').value;
	var month = document.getElementById('month').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=1000;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02135.html' +
		'?newwindow=true' +
		'&kbnCd=' + kbnCd +
		'&goodsFlg=' + goodsFlg +
		'&tantouFlg=' + tantouFlg +
		'&year=' + year + '' +
		'&month=' + month +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計詳細客層別-年別ウインドウの呼び出し
 */
var callHmma02137 = function( kbnCd, goodsFlg, tantouFlg) {

	var accountingPeriod = document.getElementById('accountingPeriod').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var listNo = document.getElementById('listNo').value;
	var accPeriodItemIndex = document.getElementById('accountingPeriodItemIndex').value;
	var periodNo = document.getElementById('periodNo').value;
	var w		=1000;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02137.html' +
		'?newwindow=true' +
		'&kbnCd=' + kbnCd +
		'&goodsFlg=' + goodsFlg +
		'&tantouFlg=' + tantouFlg +
		'&accountingPeriod=' + accountingPeriod +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki +
		'&listNo=' + listNo +
		'&accountingPeriodItemIndex=' + accPeriodItemIndex +
		'&periodNo=' + periodNo,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02114 = function( kbnCd, salCnt1, salTotal1, salCnt2, salTotal2, salCnt3, salTotal3, salCnt5, salTotal5) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var hikakuDate2 = document.getElementById('hikakuDate2').value;
	var hikakuDate3 = document.getElementById('hikakuDate3').value;
	var hikakuDate5 = document.getElementById('hikakuDate5').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w		=900;
	var h		=500;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02114.html?' +
		'newwindow=true&kbnCd=' + kbnCd +
		'&salCnt1=' + salCnt1 +
		'&salTotal1=' + salTotal1 +
		'&salCnt2=' + salCnt2 +
		'&salTotal2=' + salTotal2 +
		'&salCnt3=' + salCnt3 +
		'&salTotal3=' + salTotal3 +
		'&salCnt5=' + salCnt5 +
		'&salTotal5=' + salTotal5 +
		'&hikakuDate1=' + hikakuDate1 +
		'&hikakuDate2=' + hikakuDate2 +
		'&hikakuDate3=' + hikakuDate3 +
		'&hikakuDate5=' + hikakuDate5 +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02124 = function( kbnCd, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, salTotal1,
                                     groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, salTotal2,
                                     groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, salTotal3,
                                     groupCount5, headCount5, firstHeadCount5, repeaterHeadCount5, nominateCount5, salTotal5 ) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var hikakuDate2 = document.getElementById('hikakuDate2').value;
	var hikakuDate3 = document.getElementById('hikakuDate3').value;
	var hikakuDate5 = document.getElementById('hikakuDate5').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w		=900;
	var h		=560;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02124.html?newwindow=true&kbnCd=' + kbnCd
	                    + '&groupCount1=' + groupCount1 + '&headCount1=' + headCount1 + '&firstHeadCount1=' + firstHeadCount1
	                    + '&repeaterHeadCount1=' + repeaterHeadCount1 + '&nominateCount1=' + nominateCount1 + '&salTotal1=' + salTotal1
	                    + '&groupCount2=' + groupCount2 + '&headCount2=' + headCount2 + '&firstHeadCount2=' + firstHeadCount2
	                    + '&repeaterHeadCount2=' + repeaterHeadCount2 + '&nominateCount2=' + nominateCount2 + '&salTotal2=' + salTotal2
	                    + '&groupCount3=' + groupCount3 + '&headCount3=' + headCount3 + '&firstHeadCount3=' + firstHeadCount3
	                    + '&repeaterHeadCount3=' + repeaterHeadCount3 + '&nominateCount3=' + nominateCount3 + '&salTotal3=' + salTotal3
	                    + '&groupCount5=' + groupCount5 + '&headCount5=' + headCount5 + '&firstHeadCount5=' + firstHeadCount5
	                    + '&repeaterHeadCount5=' + repeaterHeadCount5 + '&nominateCount5=' + nominateCount5 + '&salTotal5=' + salTotal5
	                    + '&hikakuDate1=' + hikakuDate1 + '&hikakuDate2=' + hikakuDate2 + '&hikakuDate3=' + hikakuDate3 + '&hikakuDate5=' + hikakuDate5
	                    + '&schTenpoGroup=' + schTenpoGroup,winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02126 = function( kbnCd, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, salTotal1,
                                     groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, salTotal2,
                                     groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, salTotal3 ) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var hikakuDate2 = document.getElementById('hikakuDate2').value;
	var hikakuDate3 = document.getElementById('hikakuDate3').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w		=900;
	var h		=560;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02126.html?newwindow=true&kbnCd=' + kbnCd
	                    + '&groupCount1=' + groupCount1 + '&headCount1=' + headCount1 + '&firstHeadCount1=' + firstHeadCount1
	                    + '&repeaterHeadCount1=' + repeaterHeadCount1 + '&nominateCount1=' + nominateCount1 + '&salTotal1=' + salTotal1
	                    + '&groupCount2=' + groupCount2 + '&headCount2=' + headCount2 + '&firstHeadCount2=' + firstHeadCount2
	                    + '&repeaterHeadCount2=' + repeaterHeadCount2 + '&nominateCount2=' + nominateCount2 + '&salTotal2=' + salTotal2
	                    + '&groupCount3=' + groupCount3 + '&headCount3=' + headCount3 + '&firstHeadCount3=' + firstHeadCount3
	                    + '&repeaterHeadCount3=' + repeaterHeadCount3 + '&nominateCount3=' + nominateCount3 + '&salTotal3=' + salTotal3
	                    + '&hikakuDate1=' + hikakuDate1 + '&hikakuDate2=' + hikakuDate2 + '&hikakuDate3=' + hikakuDate3
	                    + '&schTenpoGroup=' + schTenpoGroup,winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02128 = function( kbnCd, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, salTotal1,
                                     groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, salTotal2,
                                     groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, salTotal3 ) {

	var hikakuDate1Dsp = document.getElementById('hikakuDate1Dsp').value;
	var hikakuDate2Dsp = document.getElementById('hikakuDate2Dsp').value;
	var hikakuDate3Dsp = document.getElementById('hikakuDate3Dsp').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w		=900;
	var h		=560;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02128.html?newwindow=true&kbnCd=' + kbnCd
	                    + '&groupCount1=' + groupCount1 + '&headCount1=' + headCount1 + '&firstHeadCount1=' + firstHeadCount1
	                    + '&repeaterHeadCount1=' + repeaterHeadCount1 + '&nominateCount1=' + nominateCount1 + '&salTotal1=' + salTotal1
	                    + '&groupCount2=' + groupCount2 + '&headCount2=' + headCount2 + '&firstHeadCount2=' + firstHeadCount2
	                    + '&repeaterHeadCount2=' + repeaterHeadCount2 + '&nominateCount2=' + nominateCount2 + '&salTotal2=' + salTotal2
	                    + '&groupCount3=' + groupCount3 + '&headCount3=' + headCount3 + '&firstHeadCount3=' + firstHeadCount3
	                    + '&repeaterHeadCount3=' + repeaterHeadCount3 + '&nominateCount3=' + nominateCount3 + '&salTotal3=' + salTotal3
	                    + '&hikakuDate1Dsp=' + encodeURL(hikakuDate1Dsp) + '&hikakuDate2Dsp=' + encodeURL(hikakuDate2Dsp)
	                    + '&hikakuDate3Dsp=' + encodeURL(hikakuDate3Dsp) + '&schTenpoGroup=' + schTenpoGroup,winName,features);
	if (window.focus) {
		winName.focus();
	}
}


/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02116 = function( kbnCd, salCnt1, salTotal1, salCnt2, salTotal2, salCnt3, salTotal3) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var hikakuDate2 = document.getElementById('hikakuDate2').value;
	var hikakuDate3 = document.getElementById('hikakuDate3').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w		=900;
	var h		=500;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02116.html' +
		'?newwindow=true&kbnCd=' + kbnCd +
		'&salCnt1=' + salCnt1 +
		'&salTotal1=' + salTotal1 +
		'&salCnt2=' + salCnt2 +
		'&salTotal2=' + salTotal2 +
		'&salCnt3=' + salCnt3 +
		'&salTotal3=' + salTotal3 +
		'&hikakuDate1=' + hikakuDate1 +
		'&hikakuDate2=' + hikakuDate2 +
		'&hikakuDate3=' + hikakuDate3 +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02118 = function( kbnCd, salCnt1, salTotal1, salCnt2, salTotal2, salCnt3, salTotal3) {

	var hikakuDate1Dsp = document.getElementById('hikakuDate1Dsp').value;
	var hikakuDate2Dsp = document.getElementById('hikakuDate2Dsp').value;
	var hikakuDate3Dsp = document.getElementById('hikakuDate3Dsp').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w		=900;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02118.html' +
		'?newwindow=true&kbnCd=' + kbnCd +
		'&salCnt1=' + salCnt1 +
		'&salTotal1=' + salTotal1 +
		'&salCnt2=' + salCnt2 +
		'&salTotal2=' + salTotal2 +
		'&salCnt3=' + salCnt3 +
		'&salTotal3=' + salTotal3 +
		'&hikakuDate1Dsp=' + encodeURL(hikakuDate1Dsp) +
		'&hikakuDate2Dsp=' + encodeURL(hikakuDate2Dsp) +
		'&hikakuDate3Dsp=' + encodeURL(hikakuDate3Dsp) +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}
}
/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02157 = function( selectId ) {

	var schGoodsGroup = document.getElementById('schGoodsGroup').value;
	var selectDate = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=1000;
	var h	=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02157.html' +
		'?newwindow=true' +
		'&selectDate=' + selectDate +
		'&schGoodsGroup=' + schGoodsGroup +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02158 = function( selectId ) {

	var schGoodsGroup = document.getElementById('schGoodsGroup').value;
	var selectMonth = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w	=1000;
	var h	=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02158.html' +
		'?newwindow=true' +
		'&selectMonth=' + selectMonth +
		'&schGoodsGroup=' + schGoodsGroup +
		'&schTenpoGroup=' + schTenpoGroup,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02159 = function( selectId ) {

	var schGoodsGroup = document.getElementById('schGoodsGroup').value;
	var selectApNo = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=1000;
	var h	=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02159.html' +
		'?newwindow=true' +
		'&selectApNo=' + selectApNo +
		'&schGoodsGroup=' + schGoodsGroup +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02167 = function( selectId ) {
	var schHaUserGrpCd = document.getElementById('schHaUserGrpCd').value;
	var selectDate = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w	=1000;
	var h	=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;

	var capacity0NonDisplayFlg;
	if (document.getElementById('capacity0NonDisplayFlg').checked) {
		capacity0NonDisplayFlg = true;
	} else {
		capacity0NonDisplayFlg = false;
	}

	winName = window.open('../hmma021/hmma02167.html?newwindow=true&selectDate=' + selectDate + '&schHaUserGrpCd=' + schHaUserGrpCd + '&schTenpoGroup=' + schTenpoGroup + '&capacity0NonDisplayFlg=' + capacity0NonDisplayFlg,
												winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 会計月集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02168 = function( selectId ) {

	var schHaUserGrpCd = document.getElementById('schHaUserGrpCd').value;
	var selectMonth = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w	=1000;
	var h	=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;

	var capacity0NonDisplayFlg;
	if (document.getElementById('capacity0NonDisplayFlg').checked) {
		capacity0NonDisplayFlg = true;
	} else {
		capacity0NonDisplayFlg = false;
	}

	winName = window.open('../hmma021/hmma02168.html?newwindow=true&selectMonth=' + selectMonth + '&schHaUserGrpCd=' + schHaUserGrpCd + '&schTenpoGroup=' + schTenpoGroup + '&capacity0NonDisplayFlg=' + capacity0NonDisplayFlg,
												winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計月集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02169 = function( selectId ) {

	var schHaUserGrpCd = document.getElementById('schHaUserGrpCd').value;
	var selectApNo = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;

	var w	=1000;
	var h	=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;

	var capacity0NonDisplayFlg;
	if (document.getElementById('capacity0NonDisplayFlg').checked) {
		capacity0NonDisplayFlg = true;
	} else {
		capacity0NonDisplayFlg = false;
	}

	winName = window.open('../hmma021/hmma02169.html?newwindow=true&selectApNo=' + selectApNo + '&schHaUserGrpCd=' + schHaUserGrpCd + '&schTenpoGroup=' + schTenpoGroup + '&capacity0NonDisplayFlg=' + capacity0NonDisplayFlg,
												winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02134 = function( kbnCd, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, salTotal1, groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, salTotal2, groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, salTotal3, groupCount5, headCount5, firstHeadCount5, repeaterHeadCount5, nominateCount5, salTotal5, salCnt1, salCnt2, salCnt3, salCnt5 ) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var hikakuDate2 = document.getElementById('hikakuDate2').value;
	var hikakuDate3 = document.getElementById('hikakuDate3').value;
	var hikakuDate5 = document.getElementById('hikakuDate5').value;
	var goodsFlg = document.getElementById('goodsFlg').value;
	var tantouFlg = document.getElementById('tantouFlg').value;
	var beforeKbnCd = document.getElementById('beforeKbnCd').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=900;
	var h	=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02134.html' +
		'?newwindow=true' +
		'&kbnCd=' + kbnCd +
		'&beforeKbnCd=' + beforeKbnCd +
		'&goodsFlg=' + goodsFlg +
		'&tantouFlg=' + tantouFlg +
		'&groupCount1=' + groupCount1 +
		'&headCount1=' + headCount1 +
		'&firstHeadCount1=' + firstHeadCount1 +
		'&repeaterHeadCount1=' + repeaterHeadCount1 +
		'&nominateCount1=' + nominateCount1 +
		'&salTotal1=' + salTotal1 +
		'&groupCount2=' + groupCount2 +
		'&headCount2=' + headCount2 +
		'&firstHeadCount2=' + firstHeadCount2 +
		'&repeaterHeadCount2=' + repeaterHeadCount2 +
		'&nominateCount2=' + nominateCount2 +
		'&salTotal2=' + salTotal2 +
		'&groupCount3=' + groupCount3 +
		'&headCount3=' + headCount3 +
		'&firstHeadCount3=' + firstHeadCount3 +
		'&repeaterHeadCount3=' + repeaterHeadCount3 +
		'&nominateCount3=' + nominateCount3 +
		'&salTotal3=' + salTotal3 +
		'&groupCount5=' + groupCount5 +
		'&headCount5=' + headCount5 +
		'&firstHeadCount5=' + firstHeadCount5 +
		'&repeaterHeadCount5=' + repeaterHeadCount5 +
		'&nominateCount5=' + nominateCount5 +
		'&salTotal5=' + salTotal5 +
		'&hikakuDate1=' + hikakuDate1 +
		'&hikakuDate2=' + hikakuDate2 +
		'&hikakuDate3=' + hikakuDate3 +
		'&hikakuDate5=' + hikakuDate5 +
		'&salCnt1=' + salCnt1 +
		'&salCnt2=' + salCnt2 +
		'&salCnt3=' + salCnt3 +
		'&salCnt5=' + salCnt5 +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}
}


/**
 * 会計別集計ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02163 = function( timely, sumSalGroupCount, sumSalHeadCount, sumSalTotal ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectHaUserId = document.getElementById('selectHaUserId').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02163.html?newwindow=true&timely=' + timely + '&selectHaUserId=' + selectHaUserId + '&sumSalGroupCount=' + sumSalGroupCount + '&sumSalHeadCount=' + sumSalHeadCount + '&sumSalTotal=' + sumSalTotal + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd,winName,features);
		if (window.focus) {
			winName.focus();
		}
	}

}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02122 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var selectHaUserId = document.getElementById('selectHaUserId').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=980;
	var h		=560;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02122.html?newwindow=true&selectHaUserId=' + selectHaUserId + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 詳細内訳表示呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02145ByHaUser = function( weekCd ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectHaUserId = document.getElementById('selectHaUserId').value;
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02145.html?newwindow=true&weekCd=' + weekCd + '&selectHaUserId=' + selectHaUserId + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
		if (window.focus) {
			winName.focus();
		}
	}
}

/**
 * 会計別集計ウインドウの呼び出し
 * @param salesNo :レシート番号
 */
var callHmma02142ByHaUser = function( openDate ) {

	var selectHaUserId = document.getElementById('selectHaUserId').value;
	var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//時間帯
	var timely
	if(document.getElementById('timely')){
			timely = document.getElementById('timely').value;
	}else{
		timely = null;
	}
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w		=900;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
//	winName = window.open('../hmma021/hmma02142.html?newwindow=true&selectHaUserId=' + selectHaUserId + '&selectSalConsumerKbn=' + selectSalConsumerKbn + '&openDate=' + openDate + '&timely=' + timely + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	winName = window.open('../hmma021/hmma02142.html?newwindow=true&selectHaUserId=' + selectHaUserId + '&selectSalConsumerKbn=' + selectSalConsumerKbn + '&openDate=' + openDate + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02130 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var week = document.getElementById('week').value;
	var selectHaUserId = document.getElementById('selectHaUserId').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	var w		=980;
	var h		=560;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02130.html?newwindow=true&selectHaUserId=' + selectHaUserId + '&week=' + week + '&kijyunDateStart=' + kijyunDateStart + '&kijyunDateEnd=' + kijyunDateEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02177 = function( selectId ) {
	var goodsFlg = document.getElementById('goodsFlg').value;
	var tantouFlg = document.getElementById('tantouFlg').value;
	var beforeKbnCd = document.getElementById('beforeKbnCd').value;
	var selectDate = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=1000;
	var h	=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02177.html' +
		'?newwindow=true' +
		'&selectDate=' + selectDate +
		'&goodsFlg=' + goodsFlg +
		'&tantouFlg=' + tantouFlg +
		'&beforeKbnCd=' + beforeKbnCd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02136 = function( kbnCd, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, salTotal1, groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, salTotal2, groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, salTotal3, salCnt1, salCnt2, salCnt3 ) {

	var hikakuDate1 = document.getElementById('hikakuDate1').value;
	var hikakuDate2 = document.getElementById('hikakuDate2').value;
	var hikakuDate3 = document.getElementById('hikakuDate3').value;
	var goodsFlg = document.getElementById('goodsFlg').value;
//	var tantouFlg = document.getElementById('tantouFlg').value;
	var beforeKbnCd = document.getElementById('beforeKbnCd').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=900;
	var h	=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02136.html' +
		'?newwindow=true' +
		'&kbnCd=' + kbnCd +
		'&beforeKbnCd=' + beforeKbnCd +
		'&goodsFlg=' + goodsFlg +
//		'&tantouFlg=' + tantouFlg +
		'&groupCount1=' + groupCount1 +
		'&headCount1=' + headCount1 +
		'&firstHeadCount1=' + firstHeadCount1 +
		'&repeaterHeadCount1=' + repeaterHeadCount1 +
		'&nominateCount1=' + nominateCount1 +
		'&salTotal1=' + salTotal1 +
		'&groupCount2=' + groupCount2 +
		'&headCount2=' + headCount2 +
		'&firstHeadCount2=' + firstHeadCount2 +
		'&repeaterHeadCount2=' + repeaterHeadCount2 +
		'&nominateCount2=' + nominateCount2 +
		'&salTotal2=' + salTotal2 +
		'&groupCount3=' + groupCount3 +
		'&headCount3=' + headCount3 +
		'&firstHeadCount3=' + firstHeadCount3 +
		'&repeaterHeadCount3=' + repeaterHeadCount3 +
		'&nominateCount3=' + nominateCount3 +
		'&salTotal3=' + salTotal3 +
		'&hikakuDate1=' + hikakuDate1 +
		'&hikakuDate2=' + hikakuDate2 +
		'&hikakuDate3=' + hikakuDate3 +
		'&salCnt1=' + salCnt1 +
		'&salCnt2=' + salCnt2 +
		'&salCnt3=' + salCnt3 +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}


/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02178 = function( selectId ) {
	var goodsFlg = document.getElementById('goodsFlg').value;
//	var tantouFlg = document.getElementById('tantouFlg').value;
	var beforeKbnCd = document.getElementById('beforeKbnCd').value;
	var selectMonth = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=1000;
	var h	=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02178.html' +
		'?newwindow=true' +
		'&selectMonth=' + selectMonth +
		'&goodsFlg=' + goodsFlg +
//		'&tantouFlg=' + tantouFlg +
		'&beforeKbnCd=' + beforeKbnCd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}


/**
 * 会計日集計グラフウインドウの呼び出し
 * @param selectId :
 */
var callHmma02179 = function( selectId ) {
	var goodsFlg = document.getElementById('goodsFlg').value;
//	var tantouFlg = document.getElementById('tantouFlg').value;
	var beforeKbnCd = document.getElementById('beforeKbnCd').value;
	var selectApNo = document.getElementById( selectId ).value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=1000;
	var h	=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02179.html' +
		'?newwindow=true' +
		'&selectApNo=' + selectApNo +
		'&goodsFlg=' + goodsFlg +
//		'&tantouFlg=' + tantouFlg +
		'&beforeKbnCd=' + beforeKbnCd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 会計詳細ウインドウの呼び出し
 */
var callHmma02138 = function( kbnCd, groupCount1, headCount1, firstHeadCount1, repeaterHeadCount1, nominateCount1, salTotal1, groupCount2, headCount2, firstHeadCount2, repeaterHeadCount2, nominateCount2, salTotal2, groupCount3, headCount3, firstHeadCount3, repeaterHeadCount3, nominateCount3, salTotal3, salCnt1, salCnt2, salCnt3 ) {

	var hikakuDate1Dsp = document.getElementById('hikakuDate1Dsp').value;
	var hikakuDate2Dsp = document.getElementById('hikakuDate2Dsp').value;
	var hikakuDate3Dsp = document.getElementById('hikakuDate3Dsp').value;
	var goodsFlg = document.getElementById('goodsFlg').value;
//	var tantouFlg = document.getElementById('tantouFlg').value;
	var beforeKbnCd = document.getElementById('beforeKbnCd').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;

	var w	=900;
	var h	=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02138.html' +
		'?newwindow=true&kbnCd=' + kbnCd +
		'&beforeKbnCd=' + beforeKbnCd +
		'&goodsFlg=' + goodsFlg +
//		'&tantouFlg=' + tantouFlg +
		'&groupCount1=' + groupCount1 +
		'&headCount1=' + headCount1 +
		'&firstHeadCount1=' + firstHeadCount1 +
		'&repeaterHeadCount1=' + repeaterHeadCount1 +
		'&nominateCount1=' + nominateCount1 +
		'&salTotal1=' + salTotal1 +
		'&groupCount2=' + groupCount2 +
		'&headCount2=' + headCount2 +
		'&firstHeadCount2=' + firstHeadCount2 +
		'&repeaterHeadCount2=' + repeaterHeadCount2 +
		'&nominateCount2=' + nominateCount2 +
		'&salTotal2=' + salTotal2 +
		'&groupCount3=' + groupCount3 +
		'&headCount3=' + headCount3 +
		'&firstHeadCount3=' + firstHeadCount3 +
		'&repeaterHeadCount3=' + repeaterHeadCount3 +
		'&nominateCount3=' + nominateCount3 +
		'&salTotal3=' + salTotal3 +
		'&hikakuDate1Dsp=' + encodeURL(hikakuDate1Dsp) +
		'&hikakuDate2Dsp=' + encodeURL(hikakuDate2Dsp) +
		'&hikakuDate3Dsp=' + encodeURL(hikakuDate3Dsp) +
		'&salCnt1=' + salCnt1 +
		'&salCnt2=' + salCnt2 +
		'&schTenpoGroup=' + schTenpoGroup +
		'&salCnt3=' + salCnt3 +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * 会計別集計ウインドウの呼び出し
 */
var callHmma02143BySalConsumerKbn = function( timely ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02143.html' +
			'?newwindow=true' +
			'&timely=' + timely +
			'&selectSalConsumerKbn=' + selectSalConsumerKbn +
			'&kijyunDateStart=' + kijyunDateStart +
			'&kijyunDateEnd=' + kijyunDateEnd +
			'&schTenpoGroup=' + schTenpoGroup +
			'&dispZeinuki=' + dispZeinuki,
			winName,features);
		if (window.focus) {
			winName.focus();
		}
	}
}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02132 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02132.html' +
		'?newwindow=true' +
		'&selectSalConsumerKbn=' + selectSalConsumerKbn +
		'&kijyunDateStart=' + kijyunDateStart +
		'&kijyunDateEnd=' + kijyunDateEnd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);
	if (window.focus) {
		winName.focus();
	}

}


var callHmma02145BySalConsumerKbn = function( weekCd ) {
	if( daysLimitCheck() ){
		var kijyunDateStart = document.getElementById('kijyunDateStart').value;
		var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
		var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;
		//店舗グループ
		var schTenpoGroup = document.getElementById('schTenpoGroup').value;
		//税抜フラグ
		var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02145.html' +
			'?newwindow=true' +
			'&weekCd=' + weekCd +
			'&selectSalConsumerKbn=' + selectSalConsumerKbn +
			'&kijyunDateStart=' + kijyunDateStart +
			'&kijyunDateEnd=' + kijyunDateEnd +
			'&schTenpoGroup=' + schTenpoGroup +
			'&dispZeinuki=' + dispZeinuki,
			winName,features);
		if (window.focus) {
			winName.focus();
		}
	}
}

/**
 * グラフウインドウの呼び出し
 * @param
 */
var callHmma02140 = function() {

	var kijyunDateStart = document.getElementById('kijyunDateStart').value;
	var kijyunDateEnd = document.getElementById('kijyunDateEnd').value;
	var week = document.getElementById('week').value;
	var selectSalConsumerKbn = document.getElementById('selectSalConsumerKbn').value;
	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
	var w		=900;
	var h		=600;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma021/hmma02140.html' +
		'?newwindow=true' +
		'&selectSalConsumerKbn=' + selectSalConsumerKbn +
		'&week=' + week +
		'&kijyunDateStart=' + kijyunDateStart +
		'&kijyunDateEnd=' + kijyunDateEnd +
		'&schTenpoGroup=' + schTenpoGroup +
		'&dispZeinuki=' + dispZeinuki,
		winName,features);

	if (window.focus) {
		winName.focus();
	}

}


/**
 * 会計年別売上集計
 */
var callHmma02147 = function( selMonthlyDsp ,totalSalGroupCount, totalSalHeadCount, totalSalFirstHeadCount, totalSalRepeaterHeadCount, totalSalTotal ) {

	//店舗グループ
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;
	//税抜フラグ
	var dispZeinuki = document.getElementById('dispZeinuki').value;
		var w		=900;
		var h		=555;
		var winName = '';
		var Width   = 'width='   + w;
		var Height  = ',height=' + h;
		var Left    = ',left='   + ((screen.width - w) / 2);
		var Top     = ',top='    + ((screen.height- h) / 2);
		var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
		var features = Option + Width + Height + Left + Top;
		//var features = Option;
		winName = window.open('../hmma021/hmma02147.html?newwindow=true&selMonthlyDsp=' + selMonthlyDsp + '&totalSalGroupCount=' + totalSalGroupCount + '&totalSalHeadCount=' + totalSalHeadCount + '&totalSalFirstHeadCount=' + totalSalFirstHeadCount + '&totalSalRepeaterHeadCount=' + totalSalRepeaterHeadCount + '&totalSalTotal=' + totalSalTotal + '&schTenpoGroup=' + schTenpoGroup + '&dispZeinuki=' + dispZeinuki ,winName,features);
		if (window.focus) {
			winName.focus();
		}

}

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg,formName){

	// callback関数で参照する為、グローバル変数に格納。
	formNamePub = formName;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });

}

/**
 * 店舗グループ選択モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val( tenpoGroupNo );
	changeCondition( formNamePub );
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmitNewWindow(formId,btnId) {
	formTarget = document.getElementById( formId ).target;
	document.getElementById( formId ).target='_blank';
	document.getElementById( btnId ).click();
	document.getElementById( formId ).target = formTarget;
	submitcount = 0;
}

//URL Encode (UTF-8)
function encodeURL(str) {
	var character = '';
	var unicode   = '';
	var string    = '';
	var i         = 0;

	for (i = 0; i < str.length; i++) {
		character = str.charAt(i);
		unicode   = str.charCodeAt(i);

		if (character == ' ') {
			string += '+';
		} else {
			if (unicode == 0x2a || unicode == 0x2d || unicode == 0x2e || unicode == 0x5f || ((unicode >= 0x30) && (unicode <= 0x39)) || ((unicode >= 0x41) && (unicode <= 0x5a)) || ((unicode >= 0x61) && (unicode <= 0x7a))) {
				string = string + character;
			} else {
				if ((unicode >= 0x0) && (unicode <= 0x7f)) {
					character   = '0' + unicode.toString(16);
					string += '%' + character.substr(character.length - 2);
				} else if (unicode > 0x1fffff) {
					string += '%' + (oxf0 + ((unicode & 0x1c0000) >> 18)).toString(16);
					string += '%' + (0x80 + ((unicode & 0x3f000) >> 12)).toString(16);
					string += '%' + (0x80 + ((unicode & 0xfc0) >> 6)).toString(16);
					string += '%' + (0x80 + (unicode & 0x3f)).toString(16);
				} else if (unicode > 0x7ff) {
					string += '%' + (0xe0 + ((unicode & 0xf000) >> 12)).toString(16);
					string += '%' + (0x80 + ((unicode & 0xfc0) >> 6)).toString(16);
					string += '%' + (0x80 + (unicode & 0x3f)).toString(16);
				} else {
					string += '%' + (0xc0 + ((unicode & 0x7c0) >> 6)).toString(16);
					string += '%' + (0x80 + (unicode & 0x3f)).toString(16);
				}
			}
		}
	}

	return string;
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//ページ遷移
function movePage021( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}


//カレンダー開閉
function calendarOpenClose(){
	if(document.getElementById("calendarOpenCloseContainer").style.display == "none"){
		document.getElementById("calendarDropdown").className = "dropdownNormal dropdownNormal_open";
		document.getElementById("calendarOpenCloseContainer").style.display = "";
		$('#calendarOpenClose').html('カレンダーを閉じる');
		if($('#calendarOpenFlag').size() > 0) $('#calendarOpenFlag').val(true);
	}else{
		document.getElementById("calendarDropdown").className = "dropdownNormal dropdownNormal_close";
		document.getElementById("calendarOpenCloseContainer").style.display = "none";
		$('#calendarOpenClose').html('カレンダーを開く');
		if($('#calendarOpenFlag').size() > 0) $('#calendarOpenFlag').val(false);
	}
}

//ページ遷移
function movePage021( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;

	document.getElementById(btnId).click();
}

/**
 * 明細出力条件入力ダイアログを開く
 */
function openSetCVSConditionDialog(csvTitle,formName){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="458px" height="280px" src="../hmma029/hmma02906.html?invoker=hmma021F1" frameborder="0"/>';
	$("#csvConditionModal").html( html );

	// 明細出力条件入力モーダル設定
	$('#csvConditionModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 明細出力条件入力モーダル処理後のcallback関数
 * @param targetYMD
 * @param startNo
 */
function callBackSetCVSConditionDialog(targetYMD,startNo) {

	$("#targetYMD").val( targetYMD );
	$("#startNo").val( startNo );
	linkSubmit( "doExportBeauty" );
	submitcount=0;
}

 function callHmma021C10(salesNo, companyCd,officeCd,termId) {

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからi frameにてhmma02900を参照する。
     html = '<a id="close021C10" style="display:none;">close021C10</a><iframe width="450px" height="410px" src="../hmma021/hmma021C10.html?'+
	'&salesNo=' + salesNo +
	'&companyCd=' + companyCd +
	'&officeCd=' + officeCd +
	'&termId=' + termId + '&newwindow=true" frameborder="0" />';
	$("#salesDiscountModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#salesDiscountModal').lightbox_me({
		centered		: true,
		overlaySpeed	: 0,
		lightboxSpeed	: 0,
		closeSelector	: "#close021C10",
		closeClick		: false
	});
}

 function closeIframe() {
	   parent.$("#close021C10").click();
	}

