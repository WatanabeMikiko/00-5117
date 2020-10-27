/**
 *	テキストの初期化
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init(
    	{
        theme : "advanced",
        mode : "exact",
        plugins : "emoji",
        elements : "smdBodyHtml",
        width : 850,
        height : 350,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code,emoji",
        theme_advanced_buttons3 : "",
        theme_advanced_fonts : "ゴシック=\'ＭＳ ゴシック\',明朝=\'ＭＳ 明朝\'",
				theme_advanced_font_sizes : "1,2,3,4,5,6,7",
    		font_size_style_values : "1,2,3,4,5,6,7",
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
        language : "ja"            // 日本語対応
    	}
    );
    //myForm.popUserComment.wrap = 'hard';
}


///**
// * 本文の書式を切り替える
// */
// var changeTextFormat = function() {
//	//テキスト
//	if( document.getElementById("smdTxtFormat1").checked ) {
//
//		document.getElementById("smdBodyTextDisp").style.display = "inline";
//		document.getElementById("smdBodyHtmlDisp").style.display = "none";
//		document.getElementById("attachFileHtmlImgDisp-1").style.display = "none";
//		document.getElementById("attachFileHtmlImgDisp-2").style.display = "none";
//
//	//HTML
//	} else {
//		document.getElementById("smdBodyTextDisp").style.display = "none";
//		document.getElementById("smdBodyHtmlDisp").style.display = "inline";
//		document.getElementById("attachFileHtmlImgDisp-1").style.display = "inline";
//		document.getElementById("attachFileHtmlImgDisp-2").style.display = "inline";
//	}
//}

/**
 * 本文の書式を切り替える
 */
 var changeTextFormat = function( val ) {
	//テキスト
	if( val == 1 ) {

		document.getElementById("smdBodyTextDisp").style.display = "inline";
		document.getElementById("smdBodyHtmlDisp").style.display = "none";
		document.getElementById("attachFileHtmlImgDisp-1").style.display = "none";

		document.getElementById("smdTxtFormat").value = 1;
		document.getElementById("textFormat").className = 'btn_open btn_open6Stay fleft';
		document.getElementById("htmlFormat").className = 'btn_open btn_open6 fleft';

	//HTML
	} else {
		document.getElementById("smdBodyTextDisp").style.display = "none";
		document.getElementById("smdBodyHtmlDisp").style.display = "inline";
		document.getElementById("attachFileHtmlImgDisp-1").style.display = "inline";

		document.getElementById("smdTxtFormat").value = 2;
		document.getElementById("textFormat").className = 'btn_open btn_open6 fleft';
		document.getElementById("htmlFormat").className = 'btn_open btn_open6Stay fleft';
	}
}

var setRichText = function() {

	//テキスト
	if( document.getElementById("smdTxtFormat").value == 1 ) {

		document.getElementById("mptTextInput").value = document.getElementById("smdBodyText").value;

	//HTML
	} else {
    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("smdBodyHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("mptTextInput").value = document.getElementById("smdBodyHtml").value;
	}
  tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
}


/**
 * テキスト内に画像しかない場合、続けて全角文字を入力すると画像が消えるための対応
 */
function myHandleEvent( e ) {

 	if( e.type == "click" ) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
}

/**
 * html挿入画像選択イベントハンドラ
 */
function selectedHtmlImgFileUpload() {
	document.getElementById( 'doAddAttachFileHtmlImg' ).click();
}