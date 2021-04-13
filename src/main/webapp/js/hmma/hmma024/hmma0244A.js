//PDFの表示
//window.onload = function() {
//	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
//	if (pdfPrintFlg == "true") {
//		document.getElementById('pdfPrintFlg').value = false;
//		var hmDataUrl = document.getElementById('hmDataUrl').value;
//		var tmpFolder = document.getElementById('tmpFolder').value;
//		window.open(hmDataUrl + "goods_list/" + tmpFolder + "/stock_table.pdf?t=" + getStrHHMMSS());
//	}
//}
window.onload = function() {
	betweenStoresDisabled();
	workCategoryDisabled();
}

function openTenpoGroupDialog(groupFlg,formName){

	$("#goodsListSerchModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&subGroupFlg=0&newwindow=true" frameborder="0"/>';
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

	if( $("#doSelectTenpoGroup").size() > 0 ) {
		$("#doSelectTenpoGroup").click();
	} else {
		$("#close").click();
	}

}

/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){

	document.getElementById("selectSalesKbnTab0244A").value = selectTab;

	linkSubmit('doSelectSalesKbnTab');

}

//プラスボタンとマイナスボタンのjQueryプラグイン
(function(jQuery){

	jQuery.fn.incrementDecrementButton = function(options){
		var options = jQuery.extend({
			incrementCount:1,
			decrementCount:1,
			defaultValue:0,
			maxValue:null,
			minValue:null
		},options);

		var textBox = this;
		var incrementCount = parseInt(options.incrementCount);
		var decrementCount = parseInt(options.decrementCount);
		var defaultValue = parseInt(options.defaultValue);

		var incrementButton = jQuery("<a/>").addClass("btnComboPlus");
		incrementButton.bind("click",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			textBox.val(parseInt(textBox.val()) + incrementCount);
			textBox.change();
		});

		var decrementButton = jQuery("<a/>").addClass("btnComboMinus").addClass("pr10").addClass("mr7").addClass("borderRightInCell");
		decrementButton.bind("click",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			textBox.val(parseInt(textBox.val()) - decrementCount);
			textBox.change();
		});

		textBox.closest("div").after(incrementButton);

		incrementButton.after(decrementButton);

		textBox.bind("change",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			var val = parseInt(textBox.val());
			if(options.maxValue != null){
				var maxValue = parseInt(options.maxValue)
				if(maxValue < val){
					textBox.val(maxValue);
				}
			}
			if(options.minValue != null){
				var minValue = parseInt(options.minValue)
				if(minValue > val){
					textBox.val(minValue);
				}
			}
		});

		textBox.bind("keypress",function(e){
			if("0123456789".indexOf(String.fromCharCode(e.which),0) >= 0){
				//数字はOK
				return true;
			}else if(e.which == 0 || e.which == 8){
				//DELやBSもOK
				return true;
			}else{
				return false;
			}
		});

	}

})(jQuery);

//プラスボタンとマイナスボタンを追加
$("#goodsInOutInputTempItems").ready(function(){
	//入庫
	$.each($("#goodsInOutInputTempItems [id$=nowGoodsInCnt]"),function(){
		$(this).incrementDecrementButton({
			minValue:0,
			maxValue:9999999,
			defaultValue:$(this).nextAll("input[id$=nowGoodsInCntOld]").val()
		});
	});
	//出庫
	$.each($("#goodsInOutInputTempItems [id$=nowGoodsOutCnt]"),function(){
		//var max = $(this).nextAll("input[id$=goodsStockCnt]").val();
		//if(max < 0)max = 0;
		$(this).incrementDecrementButton({
			minValue:0,
			maxValue:999,
			defaultValue:$(this).nextAll("input[id$=nowGoodsOutCntOld]").val()
		});
	});
});



$(document).ready( function() {

	$("#import_prompt").click( function() {
		showPrompt();
	});

	$(".time").timepickerCustomize(1,true);

	$("#doSerchNormal").click(function(){

		if($("#workStartDate").datepicker("getDate") == null && $("#workStartTime").timepicker("getTime") !=null && $("#workStartTime").val() !=""){
			alert("開始日付を設定してください。");
			return false;
		}

		if($("#workEndDate").datepicker("getDate") == null && ($("#workEndTime").timepicker("getTime") !=null && $("#workEndTime").val() !="")){
			alert("終了日付を設定してください。");
			return false;
		}

	});



});

function submitCSV(){
	linkSubmit('doCsvPrintEntryOrExitHistory');
	submitcount = 0;
}
/**
 * 商品リスト選択ダイアログ
 */
function openGoodsListSerchDialog(){

	$("#tenpoGroupModal").html("");

	if(('sessionStorage' in window) && (window.sessionStorage !== null)) {
		//セッションストレージ使用可能
		window.sessionStorage.removeItem('selected_goods_list')
	}

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="650px" src="../hmma024/hmma0244C.html?newwindow=true" frameborder="0"/>';
	$("#goodsListSerchModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#goodsListSerchModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 商品リスト選択ダイアログcallback関数
 */
function callBackGoodsListSerchDialog(goodsNameSt) {
	$("#schGoodsName0244A").val(goodsNameSt);
	$("#close").click();

}

/**
 * 店舗間入出庫を非活性
 */
function betweenStoresDisabled() {
	var workCategoryList = document.getElementsByClassName("workCategory");
	var betweenStoresList = document.getElementsByClassName("betweenStores");
	for(var i=0, len=workCategoryList.length;i<len;i++){
		if(workCategoryList[i].checked){
			for(var j=0, len=betweenStoresList.length;j<len;j++){
				betweenStoresList[j].disabled = true;
	            var oya = betweenStoresList[j].parentNode;
	            oya.style.color = "#bbb";
			}
		document.getElementById("shopName").disabled = true;
		return;
		}
	}
	for(var j=0, len=betweenStoresList.length;j<len;j++){
		betweenStoresList[j].disabled = false;
		 var oya = betweenStoresList[j].parentNode;
         oya.style.color = "#333333";
	}
	document.getElementById("shopName").disabled = false;
}

/**
 * 作業分類を非活性(店舗間入出庫を除く)
 */
function workCategoryDisabled() {
	var workCategoryList = document.getElementsByClassName("workCategory");
	var betweenStoresList = document.getElementsByClassName("betweenStores");
	var shopNameList = document.getElementById("shopName").options;
	for(var i=0, len=betweenStoresList.length;i<len;i++){
		if(betweenStoresList[i].checked){
			for(var j=0, len=workCategoryList.length;j<len;j++){
				workCategoryList[j].disabled = true;
	            var oya = workCategoryList[j].parentNode;
	            oya.style.color = "#bbb";
			}
		return;
		}
	}
	for(var i=0, len=shopNameList.length;i<len;i++){
		if ( shopNameList[i].selected ) {
			for(var j=0, len=workCategoryList.length;j<len;j++){
				workCategoryList[j].disabled = true;
	            var oya = workCategoryList[j].parentNode;
	            oya.style.color = "#bbb";
			}
		return;
		}
	}
	for(var j=0, len=workCategoryList.length;j<len;j++){
		workCategoryList[j].disabled = false;
		 var oya = workCategoryList[j].parentNode;
         oya.style.color = "#333333";
	}
}
