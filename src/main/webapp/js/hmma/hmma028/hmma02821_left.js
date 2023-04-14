var scrollbarTop = null;

function initView(){

	//予約開始時間
	var reservationStartTime = $("#reservationStartTime-33").val();
	//予約終了時間
	var reservationEndTime = $("#reservationEndTime-33").val();
	//予約可能開始日時
	var startTime = $("#startTime").val();
	//予約可能終了日時
	var endTime = $("#endTime").val();
	//日付の開始位置
	var sliderInTDLeft = $("#reserveNote_left").css("left");
	//日付の表示サイズ
	var sliderInTDWidth = $("#reserveNote_left").css("width");

	//予約商品の特定機材表示
	createEquipmentTimeRow(0, sliderInTDLeft, sliderInTDWidth);
	//予約チケットの特定機材表示
	createEquipmentTimeRow(1, sliderInTDLeft, sliderInTDWidth);
	//月会費予約チケットの特定機材表示
	createEquipmentTimeRow(5, sliderInTDLeft, sliderInTDWidth);

	//縦スクロール位置初期位置設定
	if(scrollbarTop == null){
		scrollbarTop = $("#scrollbarContainer_left").position().top;
	}
	//縦スクロール位置復元
	$(window).scrollTop($("#scrollWindowTop_left").val());
	//初期表示位置設定
	if($("#scrollResetFlg_left").val() == "true"){
		$("#scrollResetFlg_left").val(false);
		//var nowTime = $.exDate();
		var nowTime = $.exDate($("#reservationDate-33").val() + " " + $("#reservationStartTime-33").val(),"yyyy/mm/dd hh:mi");
		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
		if(startTime <= nowTime && nowTime < endTime){
			var move = ($("#reserveNote_left").width() - $("#reserveContainer_left").width());
			//表示開始の時間を求める（ミリ秒）
			//var dispTime = $.exDate();
			var dispTime = $.exDate($("#reservationDate-33").val() + " " + $("#reservationStartTime-33").val(),"yyyy/mm/dd hh:mi");;
			dispTime = dispTime - 1800000;//2時間のミリ秒 2h*60m*60s*1000ms=7200000ms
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
			$("#scrollReserveNoteValue_left").val(dispVal);
		}else{
			$("#scrollReserveNoteValue_left").val(0);
		}
	}

	//横スクロール位置復元
	var move = ($("#reserveNote_left").width() - $("#reserveContainer_left").width());
	if(move > 0){
		var dispLeft = Math.round($("#scrollReserveNoteValue_left").val() * move / 1000);
		$("#reserveNote_left").css("left", "-" + dispLeft + "px");
		$("#stuffRow .sliderInTD").css("left", "-" + dispLeft + "px");
		//$("#time").css("left", "-" + dispLeft + "px");
	}else{
		$("#reserveNote_left").css("left", "0px");
		$("#stuffRow .sliderInTD").css("left", "0px");
		//$("#timeBarModTable").css("left", "0px");
	}

	//スクロールバー
	$("#scrollbar_left").slider({
		min: 0,
		max: 1000,
		value: $("#scrollReserveNoteValue_left").val(),
		slide: function( event, ui ) {
			$("#scrollReserveNoteValue_left").val(ui.value);
			var move = ($("#reserveNote_left").width() - $("#reserveContainer_left").width());
			if(move > 0){
				var dispLeft = Math.round(ui.value * move / 1000);
				$("#reserveNote_left").css("left", "-" + dispLeft + "px");
				$("#stuffRow .sliderInTD").css("left", "-" + dispLeft + "px");
				//$("#timeBarModTable").css("left", "-" + dispLeft + "px");
			}else{
				$("#reserveNote_left").css("left", "0px");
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
			$("#nowTimeCursor_left").css("left",(nowTimePx - 3) + "px");
			$("#nowTimeBorder_left").css("left",(nowTimePx - 1) + "px");
			$("#nowTime_left").css("display","");
		}else{
			$("#nowTime_left").css("display","none");
		}
	}
	nowTimeFunction();
	$("#nowTime_left").everyTime(10000,"clockTimer",nowTimeFunction);//10秒間隔で更新


}

//特定機材の表示
//goodsCategory：0 予約商品、1：予約チケット
function createEquipmentTimeRow(goodsCategory, sliderInTDLeft, sliderInTDWidth){

	//予約開始時間
	var reservationStartTime = $("#reservationStartTime-33").val();
	//予約終了時間
	var reservationEndTime = $("#reservationEndTime-33").val();
	//予約可能開始日時
	var startTime = $("#startTime").val();
	//予約可能終了日時
	var endTime = $("#endTime").val();
	var equipmentId;
	var rseEquipmentName;
	var goodsName;
	var rseDeleteFlag;
	var salesRoundNo;
	var ctdName;
	var smmftRoundNo;
	var smmfgName;

	var itemName = getGoodsCategoryItemName(goodsCategory);

	//予約商品 特定機材(無限ループを避けるため最大1000回)
	for (gIdx = 0; gIdx < 1000; gIdx++) {

		if (!$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:goodsName').length) {
			break;
		}
		for (sIdx = 0; sIdx < 1000; sIdx++) {

    		if (!$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseEquipmentName').length) {
    			break;
    		}

        equipmentId = goodsCategory + "-" + gIdx + "-" + sIdx;
        rseEquipmentName = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseEquipmentName').val();
        goodsName = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:goodsName').val();
	    	rseDeleteFlag = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseDeleteFlag').val();

        //予約時間が設定されている
        if ($('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseStartTime').val() != "") {
    			reservationStartTime = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseStartTime').val();
       	} else {
    			reservationStartTime = $("#reservationStartTime-33").val();
       	}
       	if ($('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseEndTime').val() != "") {
    			reservationEndTime = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseEndTime').val();
       	} else {
    			reservationEndTime = $("#reservationEndTime-33").val();
       	}

       	if ("0" == goodsCategory) {
       		salesRoundNo = "";
       		ctdName = "";
       		smmftRoundNo = "";
       		smmfgName = "";

       	//コースチケット
       	} else if ("1" == goodsCategory) {
	       	//コースチケット施術回数
       		salesRoundNo = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:salesRoundNo').val();
	       	//コースチケット施術名称
	       	ctdName = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:ctdName').val();
       	}else if ("5" == goodsCategory) {
	       	//月額料金チケットの施術回数
       		smmftRoundNo = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:smmftRoundNo').val();
	       	//月会費チケット施術名
	       	smmfgName = $('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:smmfgName').val();
       	}

        //右側の時間行を内部生成
        var equipmentTimeRow = new EquipmentTimeRow( equipmentId, goodsName, rseEquipmentName, rseDeleteFlag,
        					reservationStartTime, reservationEndTime, startTime, endTime, sliderInTDLeft, sliderInTDWidth, salesRoundNo, ctdName, smmftRoundNo, smmfgName );

    		equipmentTimeRow.addChild();
		}
	}

}



/**
 * 画面縦スクロール時の処理
 */
function windowScroll(){
	if($(window).scrollTop() > scrollbarTop){
		$("#scrollbarContainer_left").addClass("displaytop");
		//$("#timeBarMod").removeClass("timeBarNone");
		//$("#timeBarMod").addClass("timeBarActive");
	}
	else{
		$("#scrollbarContainer_left").removeClass("displaytop");
		//$("#timeBarMod").removeClass("timeBarActive");
		//$("#timeBarMod").addClass("timeBarNone");
	}
}

//保存ボタン押下で入力値を保存
function setReservationTime() {

	//予約商品の特定機材
	setReservationTimeGoodsCategory(0);
	//予約チケットの特定機材
	setReservationTimeGoodsCategory(1);
	//予約チケットの特定機材
	setReservationTimeGoodsCategory(5);
}

//特定機材ごとに設定された「今回は使用しない」フラグ、スライダーの値をhiddenに確保
//goodsCategory：0 予約商品、1：予約チケット
function setReservationTimeGoodsCategory(goodsCategory) {

	var equipmentId;

	var itemName = getGoodsCategoryItemName(goodsCategory);

	//予約商品 特定機材(無限ループを避けるため最大1000回)
	for (gIdx = 0; gIdx < 1000; gIdx++) {

		if (!$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:goodsName').length) {
			break;
		}
		for (sIdx = 0; sIdx < 1000; sIdx++) {

    		if (!$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseEquipmentName').length) {
    			break;
    		}

        equipmentId = goodsCategory + "-" + gIdx + "-" + sIdx;

	    	$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseStartTime').val($("#value"+equipmentId+"A").val());
	    	$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseEndTime').val($("#value"+equipmentId+"B").val());

	    	if ($("#ch"+equipmentId).attr('checked')) {
		    	$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseDeleteFlag').val("true");
	    	} else {
		    	$('#hmma02821Form\\:' + itemName + '\\:' + gIdx + '\\:reservationSpecificEquipmentDtoItems\\:' + sIdx + '\\:rseDeleteFlag').val("false");
	    	}
		}
	}
}

//予約商品 or 予約コースチケットのリスト名 or 予約済みの月額料金チケットのリスト名
//goodsCategory：0 予約商品、1, 5：予約チケット
function getGoodsCategoryItemName(goodsCategory) {

	if ("0" == goodsCategory) {
		return "goodsTantouReservationDetailsDtoItems";
	} else if ("1" == goodsCategory) {
		return "selectedSalesCourseTicketsDetailsDtoItems";
	} else if ("5" == goodsCategory) {
		return "selectedSalesMonthlyMembershipFeeTicketsDtoItems";
	}
}
