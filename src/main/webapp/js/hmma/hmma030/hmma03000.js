/**
 * グローバル変数
 */
//jqplot用
var plot;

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
	var yearDataSaleProceeds = new Array();
	var yearDataHeadCount = new Array();
	for(index = 0 ; index < yearDtoData.length ; index++){
		var date = $.exDate(yearDtoData[index].openDate);
		yearDataSaleProceeds[index] = [date.toChar("m月"),yearDtoData[index].salSaleProceeds];
		yearDataHeadCount[index] = [date.toChar("m月"),yearDtoData[index].salHeadCount];
	}
	var monthDtoData = $.parseJSON($("#salesGraphDataMonth").val());
	var monthDataSaleProceeds = new Array();
	var monthDataHeadCount = new Array();
	for(index = 0 ; index < monthDtoData.length ; index++){
		var date = $.exDate(monthDtoData[index].openDate);
		monthDataSaleProceeds[index] = [date.toChar("d日"),monthDtoData[index].salSaleProceeds];
		monthDataHeadCount[index] = [date.toChar("d日"),monthDtoData[index].salHeadCount];
	}
	return [yearDataSaleProceeds, yearDataHeadCount, monthDataSaleProceeds, monthDataHeadCount];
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
/*$("#pie").ready(function(){
	$("#pie").everyTime(1000,"pieTimer",function(){
		$(this).children(".mc").avgWidth();
	});
});*/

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

/**
 * 読み込みグラフ描画
 * @returns
 */
$(document).ready(function(){

	linechartCreate('yeardata');

	pieChartCreate1('alldata');

	pieChartCreate2('alldata');

	});

$(window).resize(function() {
	plot.replot( {resetAxes: true } );
});

/**
 * 線グラフ描画
 * @param dataCategory
 * @returns
 */
function linechartCreate(dataCategory){
	var salesData = sendData();
	var salProceeds;
	var salHeadCnt;

	switch(dataCategory){
	case 'yeardata':
		salProceeds = salesData[0];
		salHeadCnt = salesData[1];
		break;
	case 'monthdata':
		salProceeds = salesData[2];
		salHeadCnt = salesData[3];
		break;
	}

	plot = $.jqplot('linechart', [
		salProceeds ,
		salHeadCnt
	],
	{
		series:[
			{
				label: '売上',
				xaxis: 'xaxis',
				yaxis: 'yaxis',
				color: '#F6B700'
			},
			{
				label: '客数',
				xaxis: 'xaxis',
				yaxis: 'y2axis',
				color: '#307CC0'
			}
		],
		axes: {
			xaxis: {
				tickOptions: {
					mark: 'inside',
					fontSize: '10px',
				},
				renderer: jQuery.jqplot.CategoryAxisRenderer,
			},
			yaxis: {
				tickOptions: {
					fontSize: '10px',
				},
				label: "円",
				labelOptions: {
					fontSize: '10px',
				},
				autoscale: true,
			},
			y2axis: {
				tickOptions: {
					fontSize: '10px',
					showGridline: false,
				},
				label: "人数",
				labelOptions: {
					fontSize: '10px',
				},
				autoscale: true,
			}
		},
		legend: {
			// ラベルの表示
			show: true,
			// ラベルの配置方法
			location: 'nw',
			// 表示座標
			xoffset: 10,
			yoffset: 5,
			renderer: jQuery . jqplot . EnhancedLegendRenderer,
            rendererOptions: {
            	numberRows: 1,
                seriesToggle: true
            }
		},
		highlighter: {
			show: true,
			tooltipAxes: 'y'
		},
		seriesDefaults: {
			markerOptions: {
				size: 12
			},
			lineWidth: 2,
			shadow: false,
			fill: false,
			linePattern:'solid'
		},
		grid: {
			gridLineColor: '#F5F5F0',
			background: '#fff',
			borderColor: '#E2E3DA',
			borderWidth: 1.0,
			shadow: false,
		}
	}
	);
	//plotを再描画
	plot.replot();
}
/**
 * 円グラフ描画１
 * @param dataCategory
 * @returns
 */
function pieChartCreate1(dataCategory){
	var pieDate = sendDataPie01();
	var selectPieDate;
	switch(dataCategory){
		case 'alldata':
			selectPieDate = pieDate[0];
			break;
		case 'mandata':
			selectPieDate = pieDate[1];
			break;
		case 'womandata':
			selectPieDate = pieDate[2];
			break;
	}
	//円グラフの削除
	$("#pieChart").empty();
	$(".pieTip").css('display','none');

	if(selectPieDate.length!==0){
		//売上がすべて0以下であった場合は円グラフの描画をしない
		var canDrawPieChartFlag = false;
		for(i=0;i<selectPieDate.length ;i++) {
			if(selectPieDate[i][1] > 0){
				canDrawPieChartFlag = true;
			}
		}
		if(canDrawPieChartFlag === true){
		//円グラフの描画
			$("#pieChart").drawPieChart([
			   { title: selectPieDate[0][0].slice(0,16), value :  (selectPieDate[0][1] > 0) ? selectPieDate[0][1] : 0, color: "#E35C30" },
			   { title: selectPieDate[1][0].slice(0,16), value :  (selectPieDate[1][1] > 0) ? selectPieDate[1][1] : 0, color: "#E3AD30" },
			   { title: selectPieDate[2][0].slice(0,16), value :  (selectPieDate[2][1] > 0) ? selectPieDate[2][1] : 0, color: "#2A83C2" },
			   { title: selectPieDate[3][0].slice(0,16), value :  (selectPieDate[3][1] > 0) ? selectPieDate[3][1] : 0, color: "#BABABA" }
			 ]);
		}
		//売上の百分率
		var salesPercentData = salesPecentageCalc(selectPieDate);

		//グラフ外データの設定
		var pieGoodsName = document.getElementsByClassName("pie1GoodsName");
		for(i=0;i<pieGoodsName.length ;i++){
			pieGoodsName[i].textContent = selectPieDate[i][0];
		}
		var pieSalProceeds = document.getElementsByClassName("pie1SalProceeds");
		for(i=0;i<pieSalProceeds.length ;i++){
			pieSalProceeds[i].textContent = selectPieDate[i][1] + '円';
		}
		var pieSalPercent = document.getElementsByClassName("pie1SalPercent");
		for(i=0;i<pieSalPercent.length ;i++){
			pieSalPercent[i].textContent = "(" + salesPercentData[i] + ")";
		}
	} else {
		//グラフ外データの設定
		var pieGoodsName = document.getElementsByClassName("pie1GoodsName");
		for(i=0;i<pieGoodsName.length ;i++){
			pieGoodsName[i].textContent = "-";
		}
		var pieSalProceeds = document.getElementsByClassName("pie1SalProceeds");
		for(i=0;i<pieSalProceeds.length ;i++){
			pieSalProceeds[i].textContent = '0円';
		}
		var pieSalPercent = document.getElementsByClassName("pie1SalPercent");
		for(i=0;i<pieSalPercent.length ;i++){
			pieSalPercent[i].textContent = "(0%)";
		}
	}
}

/**
 * 円グラフ描画２
 * @param dataCategory
 * @returns
 */
function pieChartCreate2(dataCategory){
	var pieDate = sendDataPie02();
	var selectPieDate;
	switch(dataCategory){
		case 'alldata':
			selectPieDate = pieDate[0];
			break;
		case 'mandata':
			selectPieDate = pieDate[1];
			break;
		case 'womandata':
			selectPieDate = pieDate[2];
			break;
	}
	//円グラフの削除
	$("#pieChart2").empty();
	$(".pieTip").css('display','none');

	if(selectPieDate.length!==0){
		//売上がすべて0以下であった場合は円グラフの描画をしない
		var canDrawPieChartFlag = false;
		for(i=0;i<selectPieDate.length ;i++) {
			if(selectPieDate[i][1] > 0){
				canDrawPieChartFlag = true;
			}
		}
		if(canDrawPieChartFlag === true){
			//円グラフの描画
			$("#pieChart2").drawPieChart([
			   { title: selectPieDate[0][0].slice(0,16), value : (selectPieDate[0][1] > 0) ? selectPieDate[0][1] : 0, color: "#E35C30" },
			   { title: selectPieDate[1][0].slice(0,16), value : (selectPieDate[1][1] > 0) ? selectPieDate[1][1] : 0, color: "#E3AD30" },
			   { title: selectPieDate[2][0].slice(0,16), value : (selectPieDate[2][1] > 0) ? selectPieDate[2][1] : 0, color: "#2A83C2" },
			   { title: selectPieDate[3][0].slice(0,16), value : (selectPieDate[3][1] > 0) ? selectPieDate[3][1] : 0, color: "#BABABA" }
			 ]);
		}
		//売上の百分率
		var salesPercentData = salesPecentageCalc(selectPieDate);

		//グラフ外データの設定
		var pieGoodsName = document.getElementsByClassName("pie2GoodsName");
		for(i=0;i<pieGoodsName.length ;i++){
			pieGoodsName[i].textContent = selectPieDate[i][0];
		}
		var pieSalProceeds = document.getElementsByClassName("pie2SalProceeds");
		for(i=0;i<pieSalProceeds.length ;i++){
			pieSalProceeds[i].textContent = selectPieDate[i][1] + '円';
		}
		var pieSalPercent = document.getElementsByClassName("pie2SalPercent");
		for(i=0;i<pieSalPercent.length ;i++){
			pieSalPercent[i].textContent = "(" + salesPercentData[i] + ")";
		}
	} else {
		//グラフ外データの設定
		var pieGoodsName = document.getElementsByClassName("pie2GoodsName");
		for(i=0;i<pieGoodsName.length ;i++){
			pieGoodsName[i].textContent = "-";
		}
		var pieSalProceeds = document.getElementsByClassName("pie2SalProceeds");
		for(i=0;i<pieSalProceeds.length ;i++){
			pieSalProceeds[i].textContent = '0円';
		}
		var pieSalPercent = document.getElementsByClassName("pie2SalPercent");
		for(i=0;i<pieSalPercent.length ;i++){
			pieSalPercent[i].textContent = "(0%)";
		}
	}
}
/**
 * 百分率算出
 * @param dataCategory
 * @returns
 */
function salesPecentageCalc(selectPieDate){
	var salProSum= 0;
	var percentData = [];
	for(i=0;i<selectPieDate.length ;i++) {
		if(selectPieDate[i][1] > 0){
			salProSum += selectPieDate[i][1];
		}
	}
	for(i=0;i<selectPieDate.length ;i++) {
		if(salProSum !== 0 && selectPieDate[i][1] > 0){
			percentData.push((Math.round(selectPieDate[i][1] / salProSum * 100 * 10)/10).toString() + "%");
		}else{
			percentData.push("0%");
		}
	}
	return percentData;
}
