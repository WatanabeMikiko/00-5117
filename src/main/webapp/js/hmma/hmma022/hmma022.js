// 検索条件選択時処理
function changeCondition(myform) {
	document.getElementById('listSelected').value = true;
	document.getElementById(myform).submit()
}

/**
 * 一人当たり単価グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02207Graph = function() {

  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
 var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02207Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * 一人当たり注文商品数グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02208Graph = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
  var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02208Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * 客席回転数グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02209Graph = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
  var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02209Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * 総入客数グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02210Graph = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02210Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * 総売上高グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02211Graph = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02211Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 天候別グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02204Graph = function(　timely　) {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schGoodsGroup = document.getElementById('schGoodsGroup').value;
  var schWeather = document.getElementById('schWeather').value;
	var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
	var w		=900;
	var h		=680;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02204Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&timely=' + timely + '&schGoodsGroup=' + schGoodsGroup + '&schWeather=' + schWeather + '&schTenpoGroup=' + schTenpoGroup ,  winName,features);
	if (window.focus) {
		winName.focus();
	}

}


//var callHmma02202 =function(myWeek){
//	document.getElementById("weekCd").value = document.getElementById(myWeek).value;
//	document.getElementById("doCalculate").click();
//}

var callHmma02224 =function(weekCd){
	document.getElementById("week").value = weekCd;
	document.getElementById("doHmma02224").click();
}

/**
 * 消費者区分で売上表の値変更
 */
var callHmma02203 =function(myCustomer){
	document.getElementById("customerKbn").value = document.getElementById(myCustomer).value;
	document.getElementById("doSelectRunk").click();
}

// 原材料選択時処理
var changeMaterial = function(myform){
	document.getElementById("materialCd").value = document.getElementById('material').value;
}

// 担当者選択時処理
var changeHaUser = function(myform){
	document.getElementById("haUserId").value = document.getElementById('haUserName').value;
}

// 月間リスト選択時処理
var changeMontjlyHmma02206 = function (myform) {
//	document.getElementById('hYear').value = document.getElementById('year').value;
//	document.getElementById('hSelMonth').value = document.getElementById('selMonth').value;
	document.getElementById('doCalculate').click();
}

//// 月間リスト選択時処理
//var checkHmma02206 = function (myRadio) {
//	document.getElementById('monthSpanSelect').value = myRadio.value;
//}

// 業種リスト選択時処理
var changeCategory = function (myform) {
	document.getElementById('selectCategory').value = document.getElementById("itemName").value;
}
// 店舗リスト選択時処理
var changeOffise = function (myform) {
	document.getElementById('selectOffise').value = document.getElementById("selOffise").value;
}

/**
 * PDFの表示
 */
function printEnqPDF()
{
		var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
		if (pdfPrintFlg == "true") {
    		var hmDataUrl = document.getElementById('hmDataUrl').value;
    		var tmpFolder = document.getElementById('tmpFolder2').value;
				window.open(hmDataUrl + "analyze_graph/" + tmpFolder + "/analyze_graph.pdf");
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

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg){

	// callback関数で参照する為、グローバル変数に格納。
	groupFlgPub = groupFlg;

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
	if( groupFlgPub  == true ) {
		$("#selectTenpoGroupKbn").val( tenpoGroupKbn );
		$("#tenpoGroupIcon").removeClass();
		$("#tenpoGroupIcon").addClass( tenpoGroupClass );
	}
	$("#selectTenpoGroupName").html( tenpoGroupName );

	if( $("#doSelectTenpoGroup").size() > 0 ) {
		$("#doSelectTenpoGroup").click();
	} else {
		$("#close").click();
	}

}

//ページ遷移
function movePage022( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph1 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph1.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph2 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph2.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph3 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph3.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph4 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph4.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph5 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph5.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph6 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph6.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph7 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph7.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * グラフウインドウの呼び出し
 * @param selDateDsp :
 */
var callHmma02219Graph8 = function() {
  var analyzeSta = document.getElementById('analyzeStaPara').value;
  var analyzeEnd = document.getElementById('analyzeEndPara').value;
  var schTenpoGroup = document.getElementById('schTenpoGroup').value;//店舗グループ
  //var analyzeDataItems = document.getElementById('analyzeDataItems').value;
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02219Graph8.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup ,winName,features);
	if (window.focus) {
		winName.focus();
	}

}

//削除時の確認
var msDeleteConfirm = function(methodId) {

  if (window.confirm('削除します。よろしいですか？')){
	  linkSubmit(methodId);
  } else {
  	return false;
  }
}

/**
 * 商品選択画面
 */
function openGoods(){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="../hmma026/hmma02615.html?newwindow=true&schTenpoGroup=' + $("#schTenpoGroup").val() + '" frameborder="0"/>';
	$("#goodsListModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#goodsListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackGoodsListModal(gdsGoodsId) {

	$("#mcGoodsId").val(gdsGoodsId);
	$('#doCreate').click()
}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02616 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma026/hmma02616.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&schTenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 商品選択解除
 */
function cancelGoods() {

	$("#mcGoodsId").val(null);
	$('#doCreate').click()
}

/**
 * 来店動機分析グラフウインドウの呼び出し
 */
function callHmma02252Graph() {
  var analyzeSta = $("#analyzeStaPara").val();
  var analyzeEnd = $("#analyzeEndPara").val();
  var schTenpoGroup = $("#schTenpoGroup").val();//店舗グループ
	var w		=900;
	var h		=650;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	//var features = Option;
	winName = window.open('../hmma022/hmma02252Graph.html?newwindow=true&analyzeSta=' + analyzeSta + '&analyzeEnd=' + analyzeEnd + '&schTenpoGroup=' + schTenpoGroup + '&mcGoodsId=' + $("#mcGoodsId").val() + "&gdsGoodsName=" + $("#gdsGoodsName-1").val() + "&generationKbn=" + $("#generationKbn").val() + "&doukiSelectKbn=" + $("#doukiSelectKbn").val(), winName, features);
	if (window.focus) {
		winName.focus();
	}

}