/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();

};


/**
 *	テキストの初期化
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
				plugins : "emoji",
        elements : "senqTextHtml",
        width: 1200,
        height: 600,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code,emoji",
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
				//onchange_callback : "myCustomOnChangeHandler",
        //content_css : "styles-content.css",    // テキストエリアのフォントサイズを指定
        //popups_css  : "styles-popups.css",    // ポップアップウィンドウのフォント名を指定
        //apply_source_formatting : true,        // 出力する HTML を整形してくれる。デフォルトはオフ。
        convert_urls : false,
        language    : "ja"            // 日本語対応
    });
    //myForm.popUserComment.wrap = 'hard';

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "senqFooterHtml",
        width: 1200,
        height: 300,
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
				//onchange_callback : "myCustomOnChangeHandler",
        //content_css : "styles-content.css",    // テキストエリアのフォントサイズを指定
        //popups_css  : "styles-popups.css",    // ポップアップウィンドウのフォント名を指定
        //apply_source_formatting : true,        // 出力する HTML を整形してくれる。デフォルトはオフ。
        convert_urls : false,
        language    : "ja"            // 日本語対応
    });
    //myForm.popUserComment.wrap = 'hard';
}

/**
* 本文の書式を切り替える
*/
var changeTextFormat = function(){

	//テキスト
	if(document.getElementById("senqTextFormat-30").value == "1"){
		//tinyMCE.get("smgText").hide();
		//tinyMCE.get("smgFooter").hide();
		document.getElementById("senqTextTextDisp").style.display = "";
		document.getElementById("senqTextHtmlDisp").style.display = "none";
		document.getElementById("senqFooterTextDisp").style.display = "";
		document.getElementById("senqFooterHtmlDisp").style.display = "none";
		document.getElementById("attachFileHtmlImgDisp").style.display = "none";
		document.getElementById("imgUpload-1").style.display = "none";

	//HTML
	} else {
		//tinyMCE.get("senqText").show();
		//tinyMCE.get("senqFooter").show();
		document.getElementById("senqTextTextDisp").style.display = "none";
		document.getElementById("senqTextHtmlDisp").style.display = "";
		document.getElementById("senqFooterTextDisp").style.display = "none";
		document.getElementById("senqFooterHtmlDisp").style.display = "";
		document.getElementById("attachFileHtmlImgDisp").style.display = "";
		document.getElementById("imgUpload-1").style.display = "";
	}
}

var setRichText = function(){
	//テキスト
	if(document.getElementById("senqTextFormat-30").value == "1"){

		document.getElementById("senqText").value = document.getElementById("senqTextText").value;
		document.getElementById("senqFooter").value = document.getElementById("senqFooterText").value;
	//HTML
	} else {

    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("senqTextHtml").focus();
    tinyMCE.get("senqFooterHtml").focus();
    tinyMCE.triggerSave();

		//テンプレート管理からコピーした場合のformタグを削除する
		document.getElementById("senqTextHtml").value = clearTemplateFormTag(document.getElementById("senqTextHtml").value);
		document.getElementById("senqFooterHtml").value = clearTemplateFormTag(document.getElementById("senqFooterHtml").value);

		document.getElementById("senqText").value = document.getElementById("senqTextHtml").value;
		document.getElementById("senqFooter").value = document.getElementById("senqFooterHtml").value;
	}

	document.getElementById("senqText").value = replaseTeUrl(document.getElementById("senqText").value);
	document.getElementById("senqFooter").value = replaseTeUrl(document.getElementById("senqFooter").value);


  tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
}

var setRichTextSubmit = function(methodId){

	setRichText();

	//formタグが入力されている場合は警告を表示
	if(document.getElementById("senqTextFormat-30").value != "1"){
    	if (!formTagChecker(document.getElementById("senqText").value+document.getElementById("senqFooter").value)) {
    		return false;
    	}
	}
	linkSubmit(methodId);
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


//署名参照画面
function openSigRef()
{
    // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma013/hmma01371.html" frameborder="0"/>';
	$("#sigRefModal").html( html );

	// モーダル設定
	$('#sigRefModal').lightbox_me({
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
function callBackSigRefModal(sigText) {

	if ($("#senqTextFormat-30").val() == '1') {
		$("#senqFooterText").val(sigText.replace(/#&#/g, "\r\n"));
	} else {
		$("#senqFooterHtml").val(sigText.replace(/#&#/g, "<br/>"));
		tinyMCE.get("senqFooterHtml").show();
	}

	$('#close').click()
}

/**
 * テンプレート選択画面オープン
 */
var retValTemplate;
function openSelTempWindow() {
	if( document.getElementById("openSelTempWindowFlg").value == 'true' ) {
		document.getElementById("selTemp").click();
		document.getElementById("submit").click();
	}
	document.getElementById("openSelTempWindowFlg").value = false;
}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様"

	//テキスト
	if(document.getElementById("senqTextFormat-30").value == "1"){

		//すでに{name}タグがあれば終了
		if (document.getElementById("senqTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("senqTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("senqTextText").value;

	//HTML
	} else {

    tinyMCE.get("senqTextHtml").focus();
    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("senqTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
    document.getElementById("senqTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("senqTextHtml").value;
    tinyMCE.get("senqTextHtml").show();
	}
}
