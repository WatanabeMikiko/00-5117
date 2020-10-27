/**
 * ready
 */
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

});



/**
 * 日付時刻の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {
	
	// 日付入力Datepickerの設定
  $('#enqCloseDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"公開終了日",
      dateFormat: 'yy/mm/dd', 
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}

/**
 * 公開期間無期限チェックボックスクリック時
 */
function clickNoTermLimit() {
	
	if( document.getElementById("enqNoTermLimit").checked == false ) {
		document.getElementById("enqCloseDate").disabled = false;
		document.getElementById("enqCloseDate").value = "";
		document.getElementById("enqCloseTimeHour").disabled = false;
		document.getElementById("enqCloseTimeHour").selectedIndex = 0;
		document.getElementById("enqCloseTimeMin").disabled = false;
		document.getElementById("enqCloseTimeMin").selectedIndex = 0;
	} else {
		document.getElementById("enqCloseDate").disabled = true;
		document.getElementById("enqCloseDate").value = "";
		document.getElementById("enqCloseTimeHour").disabled = true;
		document.getElementById("enqCloseTimeHour").selectedIndex = 0;
		document.getElementById("enqCloseTimeMin").disabled = true;
		document.getElementById("enqCloseTimeMin").selectedIndex = 0;
	}
}

/**
 * 設問種類の変更により更新ボタンを有効にする
 */
function enqqKbnButtonEnable(sel) {
	
	var selIdx = sel.selectedIndex;
	var curSelVal = sel.options[selIdx].value;
	var preSelVal = document.getElementById(sel.id + "-1").value;
	//元の種類と違えば変更ボタンを有効にする
	var buttonId = sel.id;
	buttonId = buttonId.substring(0, buttonId.indexOf("enqqKbn"));
	var bIdTemp = buttonId.substring(0, buttonId.length-1);
	var bIndex = bIdTemp.substring(bIdTemp.lastIndexOf(":")+1, buttonId.length);
	document.getElementById("enqCloseDateBuff").value = document.getElementById("enqCloseDate").value;
	if (curSelVal != preSelVal) {
	/*	
		document.getElementById(buttonId + "doUpdateEnqqKbn").disabled = false;
		document.getElementsByName("doUpdateEnqqKbnLink")[bIndex].disabled = false;
	*/
	
	  if (window.confirm('設問の種類を変更しますか？')) {
	  	if (curSelVal == '1') {
		 		linkSubmit(buttonId + "doUpdateSimpleEnqqKbn");
	  	} else if (curSelVal == '3') {
		 		linkSubmit(buttonId + "doUpdateMultiEnqqKbn");
	  	} else {
		 		linkSubmit(buttonId + "doUpdateFreeEnqqKbn");
	  	}
	  	
	  } else {
	  		if (preSelVal == '1') {
	  			sel.selectedIndex = 0;
	  		}	else if (preSelVal == '3') {
	  			sel.selectedIndex = 1;
	  		} else {
	  			sel.selectedIndex = 2;
	  		}
	  }
	} else {
	/*
		document.getElementById(buttonId + "doUpdateEnqqKbn").disabled = true;
		document.getElementsByName("doUpdateEnqqKbnLink")[bIndex].disabled = true;
	*/
	}
	//document.getElementById("selEnqqKbn").value = curSelVal;
	 
}
