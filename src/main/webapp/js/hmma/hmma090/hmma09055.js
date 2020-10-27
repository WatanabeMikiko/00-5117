/**
 * ready
 */
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

	changeMcLimitDate();
	changeMcWariSyu();
	changeMcDiscount();

});

/**
 *	テキストの初期化
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
		plugins : "emoji,tellink,telunlink",
        elements : "mcTextHtml",
        width: 340,
        height: 280,
        theme_advanced_toolbar_location : "top",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,bold,italic,underline,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code,emoji,tellink,telunlink",
        theme_advanced_buttons3 : "",
        theme_advanced_fonts : "ゴシック=\'ＭＳ ゴシック\',明朝=\'ＭＳ 明朝\'",
		theme_advanced_font_sizes : "1,2,3,4,5,6,7",
		font_size_style_values: "1,2,3,4,5,6,7",
        nowrap : true,
		force_br_newlines : true,
		popup_scrollbars : true,
        theme_advanced_blockformats : "p,div,h1,h2,h3,h4,h5,h6,pre,blockquote,code",
        theme_advanced_layout_manager : "SimpleLayout",
		editor_selector : "tinymceEditor",
		content_css : "../../../css/pop/userComment.css",
		convert_fonts_to_spans : false,
		handle_event_callback : "myHandleEvent",
		convert_urls : false,
        language    : "ja"            // 日本語対応
    });
}

/**
 * テキスト内に画像しかない場合、続けて全角文字を入力すると画像が消えるための対応
 */
function myHandleEvent(e) {

 	if ((e.type == "click")) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
}

/**
 * カレンダー設定
 */
function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#mcLimitDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
  });
}

/**
 * 適用期限変更
 */
function changeMcLimitDate(){
	if(document.getElementById("mcLimitFlg1").checked){
		$( "#mcLimitDate" ).datepicker( "enable"  );
		$( "#mcLimitDate" ).disabled = false;
	}else{
		$( "#mcLimitDate" ).datepicker( "disable" );
		$( "#mcLimitDate" ).disabled = true;
	}
}

/**
 * 割引種別変更
 */
function changeMcWariSyu(){
	if(document.getElementById("mcWariSyu1").checked){
		document.getElementById("goodsOpen").style.display = "";
		document.getElementById("goodsOpen2").style.display = "";
		document.getElementById("mcGoodsId").disabled = false;
		document.getElementById("gdsGoodsLink").className = "fleft btn btn_9c";
		document.getElementById("doGoodsSet").disabled = false;
		document.getElementById("goodsDisp").disabled = false;
	}else{

		document.getElementById("mcGoodsId").disabled = true;
		document.getElementById("gdsGoodsLink").className = "fleft btn btn_9c_disabled";
		document.getElementById("doGoodsSet").disabled = true;
		document.getElementById("goodsDisp").disabled = true;
		document.getElementById("goodsOpen").style.display = "none";
		document.getElementById("goodsOpen2").style.display = "none";
	}
}

/**
 * 割引種別変更
 */
function changeMcDiscount(){
	if(document.getElementById("mcDiscountKbn1").checked){
		document.getElementById("mcDiscountPrice").disabled = false;
		document.getElementById("mcDiscountPercent").disabled = true;
	}else{
		document.getElementById("mcDiscountPrice").disabled = true;
		document.getElementById("mcDiscountPercent").disabled = false;
	}
}

//商品選択画面
function openGoods(){

	if(document.getElementById("mcGoodsId").disabled) return;
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	src = "../hmma026/hmma02615.html?schTenpoGroup=" + $("#schTenpoGroup").val();
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="' + src + '" frameborder="0"/>';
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
	$('#doGoodsSet').click()
}

/**
 * 適応期限削除
 */
function delMcLimitDate(){
	document.getElementById("mcLimitDate").value = "";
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
 * 新規ボタン
 */
function editClear() {
	if(editClearConfirm()){
		delMcLimitDate();
		return true;
	}else{
		return false;
	}
}

/**
 * クーポンプレビューウインドウの呼び出し
 */
var callHmmk00701 = function(root) {

	var w		=280;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=0,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	var winName =
		window.open(root + 'view/hmmk/hmmk007/hmmk00701.html' +
			'?newwindow=true',
			winName,features);

	if (window.focus) {
		winName.focus();
	}
}
