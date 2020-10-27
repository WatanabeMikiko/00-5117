
/**
 *	テキストの初期化
 */
var initTextArea = function() {

		var htmlEditWidth;

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
				plugins : "emoji,tellink,telunlink",
        elements : "nlTextHtml",
//        width: 935,
//        height: 350,
        width: 960,
        height: 600,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,bold,italic,underline,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code,emoji,tellink,telunlink",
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
        tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "nlSignHtml",
//        width: 935,
//        height: 350,
        width: 960,
        height: 300,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,bold,italic,underline,forecolor",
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
* 本文の書式を切り替える
*/
var changeTextFormat = function(txtForm){
	//テキスト

//	if(document.getElementById("nlTextFormat1").checked){
	//テキスト
	if(txtForm == "1"){
		document.getElementById("nlTextTextDisp").style.display = "";
		document.getElementById("nlTextHtmlDisp").style.display = "none";
		document.getElementById("nlSignTextDisp").style.display = "";
		document.getElementById("nlSignHtmlDisp").style.display = "none";
		document.getElementById("imgUpload").style.display = "none";
		document.getElementById("imgUpload-1").style.display = "none";
		document.getElementById("nlTextFormat1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("nlTextFormat2").className = "btn_open btn_open6 fleft";

	//HTML
	} else {
		document.getElementById("nlTextTextDisp").style.display = "none";
		document.getElementById("nlTextHtmlDisp").style.display = "";
		document.getElementById("nlSignTextDisp").style.display = "none";
		document.getElementById("nlSignHtmlDisp").style.display = "";
		document.getElementById("imgUpload").style.display = "";
		document.getElementById("imgUpload-1").style.display = "";
		document.getElementById("nlTextFormat1").className = "btn_open btn_open6 fleft";
		document.getElementById("nlTextFormat2").className = "btn_open btn_open6Stay fleft";
	}
	document.getElementById("nlTextFormat").value = txtForm;
}


var setRichText = function(){
	//テキスト
//	if(document.getElementById("nlTextFormat1").checked){
	if(document.getElementById("nlTextFormat").value == "1"){
		document.getElementById("nlText").value = document.getElementById("nlTextText").value;
		document.getElementById("nlSign").value = document.getElementById("nlSignText").value;
	//HTML
	} else {
    //document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("nlTextHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("nlText").value = document.getElementById("nlTextHtml").value;

    tinyMCE.get("nlSignHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("nlSign").value = document.getElementById("nlSignHtml").value;
	}

  //tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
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
	// 他のモーダルの内容を破棄する。
	$("#newsLetterSenderModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma026/hmma02618.html" frameborder="0"/>';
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
function callBackSigRefModal(nlsText) {

	if ($("#nlTextFormat").val() == '1') {
		$("#nlSignText").val(nlsText.replace(/#&#/g, "\r\n"));
	} else {
		$("#nlSignHtml").val(nlsText.replace(/#&#/g, "<br/>"));
		tinyMCE.get("nlSignHtml").show();
	}

	$('#close').click()
}

//送信元履歴画面
function openSendHistory()
{
	// 他のモーダルの内容を破棄する。
	$("#sigRefModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象ページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="600px" src="../hmma026/hmma02612.html" frameborder="0"/>';
	$("#newsLetterSenderModal").html( html );

	// モーダル設定
	$('#newsLetterSenderModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}


/**
 * モーダル処理後のcallback関数
 * @param sAddress
 * @param sName
 */
function callBackNewsLetterSenderDialog(sAddress, sName) {

	$("#nlFromName").val( sName );

	$("#close").click();

}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様"

	//テキスト
	if(document.getElementById("nlTextFormat").value == "1"){

		//すでに{name}タグがあれば終了
		if (document.getElementById("nlTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("nlTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("nlTextText").value;

	//HTML
	} else {

	    tinyMCE.get("nlTextHtml").focus();
	    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("nlTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
	    document.getElementById("nlTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("nlTextHtml").value;
	    tinyMCE.get("nlTextHtml").show();
	}
}

/**
 * Mobile Live Members ログインURLタグの追加
 */
function setMlmUrlTag() {

	var mlmUrlTag = "{mlm_url}";

	//テキスト
	if(document.getElementById("nlTextFormat").value == "1"){

		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("nlTextText").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("nlTextText").value = mlmUrlTag + "\n\n" + document.getElementById("nlTextText").value;

	//HTML
	} else {

		tinyMCE.get("nlTextHtml").focus();
		tinyMCE.triggerSave();
		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("nlTextHtml").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("nlTextHtml").value = mlmUrlTag + "<br/><br/>" + document.getElementById("nlTextHtml").value;
		tinyMCE.get("nlTextHtml").show();
	}
}
