
var scrollbarTop = null;
$(document).ready(function(){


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
		var nowTime = $.exDate($("#reservationDate-33").val() + " " + $("#reservationStartTime-33").val(),"yyyy/mm/dd hh:mi");

		var startTime = $.exDate($("#startTime").val(),"yyyy/mm/dd hh:mi");
		var endTime = $.exDate($("#endTime").val(),"yyyy/mm/dd hh:mi");
		if(startTime <= nowTime && nowTime < endTime){
			var move = ($("#reserveNote").width() - $("#reserveContainer").width());
			//表示開始の時間を求める（ミリ秒）
			//var dispTime = $.exDate();
			var dispTime = $.exDate($("#reservationDate-33").val() + " " + $("#reservationStartTime-33").val(),"yyyy/mm/dd hh:mi");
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
		$("#timeBarModTable").css("left", "-" + dispLeft + "px");
	}else{
		$("#reserveNote").css("left", "0px");
		$("#timeBarModTable").css("left", "0px");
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
				$("#timeBarModTable").css("left", "-" + dispLeft + "px");
			}else{
				$("#reserveNote").css("left", "0px");
				$("#timeBarModTable").css("left", "0px");
			}
		}
	});
	sizeScrollbar();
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

});

/**
 * 画面サイズ変更時に動作
 */
$(window).resize(function() {
	sizeScrollbar();
});

/**
 * 画面の縦スクロール時に動作
 */
$(window).scroll(function(){
	$("#scrollWindowTop").val($(window).scrollTop());
	windowScroll();
});

/**
 * スクロールバー初期化
 */
function sizeScrollbar() {

	//スクロールバー枠サイズ修正
	$("#scrollbarWrap").width(0);
	$("#scrollbarWrap").width($("#reserveContainer").width());

	//つまみの大きさ設定
	var move = $("#reserveNote").width() - $("#reserveContainer").width();
	var handleSize = 0;
	if(move > 0){
		handleSize = Math.round($("#reserveContainer").width() - (move * $("#reserveContainer").width() / $("#reserveNote").width())) - 2;
	}else{
		handleSize = $("#reserveContainer").width() - 2;
	}
	$("#scrollbar").find( ".ui-slider-handle" ).css({
		"width": handleSize,
		"margin-left": -handleSize / 2 - 1
	});

	//スクロールバー稼動部分サイズ修正
	var scWidth = Math.round($("#reserveContainer").width() - handleSize) - 2;
	if(scWidth < 0){
		scWidth = 0;
	}
	$("#scrollbar").width(scWidth);

	//表示位置補正
	if(move > 0){
		var dispLeft = Math.round($("#scrollReserveNoteValue").val() * move / 1000);
		$("#reserveNote").css("left", "-" + dispLeft + "px");
		$("#timeBarModTable").css("left", "-" + dispLeft + "px");
	}else{
		$("#reserveNote").css("left", "0px");
		$("#timeBarModTable").css("left", "0px");
	}

}

/**
 * 画面縦スクロール時の処理
 */
function windowScroll(){
	if($(window).scrollTop() > scrollbarTop){
		$("#scrollbarContainer").addClass("displaytop");
		$("#timeBarMod").removeClass("timeBarNone");
		$("#timeBarMod").addClass("timeBarActive");
	}
	else{
		$("#scrollbarContainer").removeClass("displaytop");
		$("#timeBarMod").removeClass("timeBarActive");
		$("#timeBarMod").addClass("timeBarNone");
	}
}


(function(){
if ((navigator.userAgent.indexOf('Android') > 0 && navigator.userAgent.indexOf('Mobile') > 0) || navigator.userAgent.indexOf('iPod') > 0 || (navigator.userAgent.indexOf('iPhone') > 0 && navigator.userAgent.indexOf('iPad') == -1)) {
	//スマホ（iPhone,iPod touch,Android）の場合
	document.write('<link type="text/css" rel="stylesheet" href="../../../css/hmma/hm028/hm028-sp.css"/>');
}else if(navigator.userAgent.indexOf('Android') > 0){
	//Androidタブレットの場合
}else if(navigator.userAgent.indexOf('iPad') > 0){
	//iPadの場合
	document.write('<link type="text/css" rel="stylesheet" href="../../../css/hmma/hm028/hm028-sp.css"/>');
}else{
	//その他
}
})();


