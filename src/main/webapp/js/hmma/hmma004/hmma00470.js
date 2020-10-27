//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();


});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#mgCouponLimitDateFrom').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
      dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
	// 日付入力Datepickerの設定
  $('#mgCouponLimitDateTo').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
      dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}


/**
 *	テキストの初期化
 */
var initTextArea = function() {
		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "mgCouponHtml",
        //width: 1040,
        width: 1000,
        height: 500,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code",
        theme_advanced_buttons3 : "",
        theme_advanced_fonts : "ゴシック=\'ＭＳ ゴシック\',明朝=\'ＭＳ 明朝\'",
				theme_advanced_font_sizes : "1,2,3,4,5,6,7",
    		font_size_style_values: "1,2,3,4,5,6,7",
        //nowrap : false,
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
				//onchange_callback : "myCustomOnChangeHandler",
        //content_css : "styles-content.css",    // テキストエリアのフォントサイズを指定
        //popups_css  : "styles-popups.css",    // ポップアップウィンドウのフォント名を指定
        //apply_source_formatting : true,        // 出力する HTML を整形してくれる。デフォルトはオフ。
        language    : "ja"            // 日本語対応
    });
    //myForm.popUserComment.wrap = 'hard';

}

/**
 * テキストの内容をセットする
 */
var setTxtComment = function(myForm) {
    document.getElementById('mgCouponLimitDateFrom').focus();
    tinyMCE.get("mgCouponHtml").focus();
    tinyMCE.triggerSave();
    tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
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

var addImage = function() {

        var imageObj = document.createElement("img");

        		imageObj.src = "http://www.google.co.jp/intl/ja_jp/images/logo.gif";
            imageObj.style.left = 100;
            imageObj.style.top = 100;
        imageObj.style.position="absolute";
        document.getElementById("result").appendChild(imageObj);
        alert();
}

var confirm00470 = function(){

	if (document.getElementById("regMesFlg").value == "true") {
		return insertConfirm();
	} else {
		return updateConfirm();
	}

}


/**
 * テンプレート選択画面オープン
 */
var retValTemplate;
function openSelTempWindow() {
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="960px" height="840px" src="../hmma004/hmma00416.html" frameborder="0"/>';
	$("#courponTemplateModal").html( html );

	// モーダル設定
	$('#courponTemplateModal').lightbox_me({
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
function callBackCourponTemplateModal() {

	document.getElementById("doEmptySubmit").click();
}