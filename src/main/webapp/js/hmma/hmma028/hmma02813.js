var scrollbarTop = null;

function initView(){

	var haUserId;
	var haUserName;
	var userRoleName;
	var stuffIcon;
	var selectedPowerFlg;
	var nominateFlg;
	//予約開始時間
	var reservationStartTime = $("#reservationStartTime").val();
	//予約終了時間
	var reservationEndTime = $("#reservationEndTime").val();
	//予約可能開始日時
	var startTime = $("#startTime").val();
	//予約可能終了日時
	var endTime = $("#endTime").val();
	//日付の開始位置
	var sliderInTDLeft = $("#reserveNote").css("left");
	//日付の表示サイズ
	var sliderInTDWidth = $("#reserveNote").css("width");

	var tantouIdItemsCnt = Number($('#tantouIdItemsCnt').val());
	var stuffList = new Array(tantouIdItemsCnt);
	for (idx = 0; idx < tantouIdItemsCnt; idx++) {
    	haUserId = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:haUserId02813').val();
    	haUserName = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:haUserName02813').val();
    	userRoleName = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:userRoleName02813').val();
    	stuffIcon = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:stuffIcon02813').val();
    	selectedPowerFlg = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:selectedPowerFlg02813').val();
    	nominateFlg = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:nominateFlg02813').val();

    	//予約時間が設定されている
    	if ($('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationStartTimeStr02813').val() != "") {
				reservationStartTime = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationStartTimeStr02813').val();
    	} else {
				reservationStartTime = $("#reservationStartTime").val();
    	}
    	if ($('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationEndTimeStr02813').val() != "") {
				reservationEndTime = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationEndTimeStr02813').val();
    	} else {
				reservationEndTime = $("#reservationEndTime").val();
    	}
    	stuffList[idx] = new Stuff( haUserId, stuffIcon, userRoleName, haUserName, nominateFlg, selectedPowerFlg,
    			reservationStartTime, reservationEndTime, startTime, endTime, sliderInTDLeft, sliderInTDWidth, idx );

	}

	//予約テーブルに登録されている担当者が選択リストの先頭に来るように表示
	//最初に予約テーブルの担当者だけ、次にその担当者以外
	for (idx = 0; idx < tantouIdItemsCnt; idx++) {

    haUserId = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:haUserId02813').val();
		if (haUserId == $('#haUserId').val()) {
			//予約時間が設定されている担当者
			if ($('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationStartTimeStr02813').val() != "" && $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationEndTimeStr02813').val() != "") {
				stuffList[idx].createReservationInput();
			}
		}
	}
	for (idx = 0; idx < tantouIdItemsCnt; idx++) {

    haUserId = $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:haUserId02813').val();
		if (haUserId != $('#haUserId').val()) {
			//予約時間が設定されている担当者
			if ($('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationStartTimeStr02813').val() != "" && $('#hmma02813Form\\:tantouIdItems\\:' + idx + '\\:reservationEndTimeStr02813').val() != "") {
				stuffList[idx].createReservationInput();
			}
		}
	}


	//縦スクロール位置初期位置設定
	if(scrollbarTop == null){
		scrollbarTop = $("#scrollbarContainer").position().top;
	}
	//縦スクロール位置復元
	$(window).scrollTop($("#scrollWindowTop").val());
	//初期表示位置設定
	if($("#scrollResetFlg").val() == "true"){
		$("#scrollResetFlg").val(false);
		//var nowTime = $.exDate();
		var nowTime = $.exDate($("#reservationDate").val() + " " + $("#reservationStartTime").val(),"yyyy/mm/dd hh:mi");
		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
		if(startTime <= nowTime && nowTime < endTime){
			var move = ($("#reserveNote").width() - $("#reserveContainer").width());
			//表示開始の時間を求める（ミリ秒）
			//var dispTime = $.exDate();
			var dispTime = $.exDate($("#reservationDate").val() + " " + $("#reservationStartTime").val(),"yyyy/mm/dd hh:mi");;
			dispTime = dispTime - 7200000;//2時間のミリ秒 2h*60m*60s*1000ms=7200000ms
			//表示開始のピクセル数を求める
			var dispPx = Math.round((dispTime - startTime) * 104 / 3600000);//1時間のミリ秒 60m*60s*1000ms=3600000ms
			//表示開始位置のスクロールバーの値を求める
			var dispVal = Math.round(dispPx * 1000 / move);
			//0～1000の範囲を超えている場合丸める
			if(dispVal < 0){
				dispVal = 0;
			}
			if(dispVal > 1000){
				dispVal = 1000;
			}
			$("#scrollReserveNoteValue").val(dispVal);
		}else{
			$("#scrollReserveNoteValue").val(0);
		}
	}

	//横スクロール位置復元
	var move = ($("#reserveNote").width() - $("#reserveContainer").width());
	if(move > 0){
		var dispLeft = Math.round($("#scrollReserveNoteValue").val() * move / 1000);
		$("#reserveNote").css("left", "-" + dispLeft + "px");
		$("#stuffRow .sliderInTD").css("left", "-" + dispLeft + "px");
		//$("#timeBarModTable").css("left", "-" + dispLeft + "px");
	}else{
		$("#reserveNote").css("left", "0px");
		$("#stuffRow .sliderInTD").css("left", "0px");
		//$("#timeBarModTable").css("left", "0px");
	}

	//スクロールバー
	$("#scrollbar").slider({
		min: 0,
		max: 1000,
		value: $("#scrollReserveNoteValue").val(),
		slide: function( event, ui ) {
			$("#scrollReserveNoteValue").val(ui.value);
			var move = ($("#reserveNote").width() - $("#reserveContainer").width());
			if(move > 0){
				var dispLeft = Math.round(ui.value * move / 1000);
				$("#reserveNote").css("left", "-" + dispLeft + "px");
				$("#stuffRow .sliderInTD").css("left", "-" + dispLeft + "px");
				//$("#timeBarModTable").css("left", "-" + dispLeft + "px");
			}else{
				$("#reserveNote").css("left", "0px");
				$("#stuffRow .sliderInTD").css("left", "0px");
				//$("#timeBarModTable").css("left", "0px");
			}
		}
	});
	windowScroll();

	//現在時間の棒
	var nowTimeFunction = function(){
		var nowTime = $.exDate();
		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
		if(startTime <= nowTime && nowTime <= endTime){
			var nowTimePx = Math.round((nowTime - startTime) * 104 / 3600000);//1時間のミリ秒 60m*60s*1000ms=3600000ms
			$("#nowTimeCursor").css("left",(nowTimePx - 3) + "px");
			$("#nowTimeBorder").css("left",(nowTimePx - 1) + "px");
			$("#nowTime").css("display","");
		}else{
			$("#nowTime").css("display","none");
		}
	}
	nowTimeFunction();
	$("#nowTime").everyTime(10000,"clockTimer",nowTimeFunction);//10秒間隔で更新


}

/**
 * 画面縦スクロール時の処理
 */
function windowScroll(){
	if($(window).scrollTop() > scrollbarTop){
		$("#scrollbarContainer").addClass("displaytop");
		//$("#timeBarMod").removeClass("timeBarNone");
		//$("#timeBarMod").addClass("timeBarActive");
	}
	else{
		$("#scrollbarContainer").removeClass("displaytop");
		//$("#timeBarMod").removeClass("timeBarActive");
		//$("#timeBarMod").addClass("timeBarNone");
	}
}

//担当者ごとに設定された指名、スライダーの値をhiddenに確保
function setReservationTime() {
	/*
	//選択した担当者を先頭の担当者に変更
	if (stuffRow.rows.length > 0) {
		var tid = stuffRow.rows[0].id;
		tid = tid.substring(2, tid.length);
		$('#haUserId').val(tid)
	}
	*/

	var tantouIdItemsCnt = Number($('#tantouIdItemsCnt').val());
	for (i = 0; i < tantouIdItemsCnt; i++) {

    	haUserId = $('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:haUserId02813').val();
    	haUserId = haUserId.replace("\.", "-DOT-");

			if($("#tr"+haUserId).size() != 0){

	    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:reservationStartTimeStr02813').val($("#value"+haUserId+"A").val());
	    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:reservationEndTimeStr02813').val($("#value"+haUserId+"B").val());
	    	if ($("#ch"+haUserId).attr('checked')) {
		    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:nominateFlg02813').val("true");
	    	} else {
		    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:nominateFlg02813').val("false");
	    	}
	    	//メイン
	    	if ($("#chp"+haUserId).attr('checked')) {
		    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:selectedPowerFlg02813').val("true");
					$('#haUserId').val(haUserId)
	    	} else {
		    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:selectedPowerFlg02813').val("false");
	    	}
    	} else {
	    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:reservationStartTimeStr02813').val("");
	    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:reservationEndTimeStr02813').val("");
	    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:nominateFlg02813').val("false");
	    	$('#hmma02813Form\\:tantouIdItems\\:' + i + '\\:selectedPowerFlg02813').val("false");
    	}

	}
}