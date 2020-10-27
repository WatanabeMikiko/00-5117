//カレンダー
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();


});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#insGrdDateStart').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
  $('#insGrdDateEnd').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
}

//商品選択画面
function openGoods(){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	src = "../hmma026/hmma02615.html?newwindow=true";
	if ($("#insTenpoGroup").val() != 0) {
		src = src + "&schTenpoGroup=" + $("#insTenpoGroup").val();
	}
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="' + src + '" frameborder="0"/>';
	$("#goodsListModal").html( html );

	// 商品選択モーダル設定
	$('#goodsListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

//モーダル処理後のcallback関数
function callBackGoodsListModal(gdsGoodsId) {

	$("#insGoodsId").val(gdsGoodsId);
	$("#doInsGoodsSet").click()
}

//ページ遷移
function movePage024A8(appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg){

	$("#page" + appId ).val(page);
	$("#clkPrevFlg" + appId ).val(clkPrevFlg);
	$("#clkNextFlg" + appId ).val(clkNextFlg);
	$("#clkLastFlg" + appId ).val(clkLastFlg);
	$("#" + btnId).click();
}

//
function allDelChk(){
	$("input[id$=':delchk']").attr("checked", $("#allchk").attr("checked"));
}

//商品金額一覧ウインドウの呼び出し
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
		window.open('../hmma024/hmma02410.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

