
/**
 * 時計表示
 */
$("#clock").ready(function(){
	if(!document.getElementById("clock")){
		return ;
	}
	if($("#thisMonthFlag-30").val() == "true"){
		//時計表示
		$("#clockDate").html($.exDate().toChar("yyyy/m/d"));
		$("#clockTime").html($.exDate().toChar("hh24:mi:ss"));
		$("#clock").everyTime(1000,"clockTimer",function(){
			$("#clockDate").html($.exDate().toChar("yyyy/m/d"));
			$("#clockTime").html($.exDate().toChar("hh24:mi:ss"));
		});
	}else{
		$("#clockDate").html($("#analyzeMonth").val().replace("年","/").replace("月",""));
		$("#clockTime").html("");
	}
});

/**
* 日付選択部分のカレンダー
*/
$("#analyzeMonth").ready(function(){
	// 日付入力カレンダーの設定
	$("#analyzeMonth").monthCalendar({
		minDate:$("#firstMonth").val(),
		maxDate:$("#lastMonth").val(),
		dateFormat:"yyyy/M",
		btnImage:"../../../img/hmma/icon/calendar_s.png",
		btnTitle:"日付",
		onSelect:function() {
			$("#doAnalyze").click();
		}
	});
});

/**
 * 売上グラフ
 */
function sendData(){
	var yearDtoData = $.parseJSON($("#salesGraphDataYear").val());
	var yearData = new Array();
	for(index = 0 ; index < yearDtoData.length ; index++){
		var date = $.exDate(yearDtoData[index].openDate);
		yearData[index] = [date.toChar("m"),date.toChar("yyyy年m月"),yearDtoData[index].salSaleProceeds,yearDtoData[index].salHeadCount];
	}
	var monthDtoData = $.parseJSON($("#salesGraphDataMonth").val());
	var monthData = new Array();
	for(index = 0 ; index < monthDtoData.length ; index++){
		var date = $.exDate(monthDtoData[index].openDate);
		monthData[index] = [date.toChar("d"),date.toChar("yyyy年m月d日"),monthDtoData[index].salSaleProceeds,monthDtoData[index].salHeadCount];
	}
	return [yearData,monthData];
}

/**
 * グラフの月選択
 * @param month
 */
function selectMonth(month){
	if($("#tenpoGroupKbnOneFlg-30").val() == "true"){
		var yearDtoData = $.parseJSON($("#salesGraphDataYear").val());
		var yearData = new Array();
		for(index = 0 ; index < yearDtoData.length ; index++){
			var date = $.exDate(yearDtoData[index].openDate);
			if(parseInt(date.toChar("m")) == parseInt(month)){
				if(date.toChar("yyyymmdd") > $.exDate().toChar("yyyymmdd"))return;
				if(!window.confirm(date.toChar("yyyy年m月") + "の売上に移動しますか？"))return;
				$("#selectGraphTimestamp").val(date.toChar("yyyy/mm/dd"));
				linkSubmit("doSelectGraphMonth");
				return;
			}
		}
	}
}

/**
 * グラフの日選択
 * @param day
 */
function selectDay(day){
	if($("#tenpoGroupKbnOneFlg-30").val() == "true"){
		var monthDtoData = $.parseJSON($("#salesGraphDataMonth").val());
		var monthData = new Array();
		for(index = 0 ; index < monthDtoData.length ; index++){
			var date = $.exDate(monthDtoData[index].openDate);
			if(parseInt(date.toChar("d")) == parseInt(day)){
				if(date.toChar("yyyymmdd") > $.exDate().toChar("yyyymmdd"))return;
				if(!window.confirm(date.toChar("yyyy年m月d日") + "の売上に移動しますか？"))return;
				$("#selectGraphTimestamp").val(date.toChar("yyyy/mm/dd"));
				linkSubmit("doSelectGraphDay");
				return;
			}
		}
	}
}

/**
 * 商品グループ別売上円グラフ
 */
function sendDataPie01(){
	var allDtoData = $.parseJSON($("#goodsGroupSalesPieGraphDataAll").val());
	var allData = new Array();
	for(index = 0 ; index < allDtoData.length ; index++){
		allData[index] = [allDtoData[index].goodsName,allDtoData[index].nowTotal,allDtoData[index].previousTotal];
	}
	var manDtoData = $.parseJSON($("#goodsGroupSalesPieGraphDataMan").val());
	var manData = new Array();
	for(index = 0 ; index < manDtoData.length ; index++){
		manData[index] = [manDtoData[index].goodsName,manDtoData[index].nowTotal,manDtoData[index].previousTotal];
	}
	var womanDtoData = $.parseJSON($("#goodsGroupSalesPieGraphDataWoman").val());
	var womanData = new Array();
	for(index = 0 ; index < womanDtoData.length ; index++){
		womanData[index] = [womanDtoData[index].goodsName,womanDtoData[index].nowTotal,womanDtoData[index].previousTotal];
	}
	return [allData,manData,womanData];
}

/**
 * 商品別売上円グラフ
 */
function sendDataPie02(){
	var allDtoData = $.parseJSON($("#goodsSalesPieGraphDataAll").val());
	var allData = new Array();
	for(index = 0 ; index < allDtoData.length ; index++){
		allData[index] = [allDtoData[index].goodsName,allDtoData[index].nowTotal,allDtoData[index].previousTotal];
	}
	var manDtoData = $.parseJSON($("#goodsSalesPieGraphDataMan").val());
	var manData = new Array();
	for(index = 0 ; index < manDtoData.length ; index++){
		manData[index] = [manDtoData[index].goodsName,manDtoData[index].nowTotal,manDtoData[index].previousTotal];
	}
	var womanDtoData = $.parseJSON($("#goodsSalesPieGraphDataWoman").val());
	var womanData = new Array();
	for(index = 0 ; index < womanDtoData.length ; index++){
		womanData[index] = [womanDtoData[index].goodsName,womanDtoData[index].nowTotal,womanDtoData[index].previousTotal];
	}
	return [allData,manData,womanData];
}

/**
 * 商品グループ別と商品別の売上円グラフの横幅設定
 */
$("#pie").ready(function(){
	$("#pie").everyTime(1000,"pieTimer",function(){
		$(this).children(".mc").avgWidth();
	});
});

/**
 * ニュースレター処理
 */
var nlDispPage;
var nlContainer;
$("#newsletterContainer").ready(function(){
	nlContainer = $("#newsletterContainer");
	nlContainer.extend({
		refresh: function() {
			var newsletterList = nlContainer.children("div");
			for(index = 0 ; index < newsletterList.size() ; index++){
				if(index == nlDispPage * 2 || index == nlDispPage * 2 + 1){
					newsletterList.eq(index).show();
				}else{
					newsletterList.eq(index).hide();
				}
			}
		},
		prevPage: function() {
			if(nlDispPage > 0){
				nlDispPage -= 1;
				nlContainer.refresh();
			}
		},
		nextPage: function() {
			var maxPage = new Number(nlContainer.children().size()) / 2 - 1;
			if(nlDispPage < maxPage){
				nlDispPage += 1;
				nlContainer.refresh();
			}
		}
	});
	nlContainer.children("div").find("a").bind("click",function(){
		$(this).next().click();
	});
	nlDispPage = 0;
	if(nlContainer.children().size() % 2 == 1){
		nlContainer.append($(document.createElement("div")));
	}
	nlContainer.refresh();
	$("#nlPrevPage").bind("click",nlContainer.prevPage);
	$("#nlNextPage").bind("click",nlContainer.nextPage);
});

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg,btnId){

	// callback関数で参照する為、グローバル変数に格納。
	btnIdPub = btnId;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '" frameborder="0"/>';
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

	if( $("#" + btnIdPub ).size() > 0 ) {
		$("#" + btnIdPub ).click();
	} else {
		$("#close").click();
	}

}