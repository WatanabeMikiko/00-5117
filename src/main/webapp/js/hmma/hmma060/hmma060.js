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

//リンクチェック
function daysLimitCheck(){

	if( 'true' == document.getElementById('nextDataFlg').value ){
		return true;
	}else{
	alert("詳細を参照する場合は、期間を" + document.getElementById('daysLimit').value + "日以内に設定してご利用ください。");
		return false;
	}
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
function movePage060( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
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
function movePage060( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;

	document.getElementById(btnId).click();
}

