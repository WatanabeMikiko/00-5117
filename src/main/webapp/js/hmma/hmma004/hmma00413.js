/**
 *	テキストの初期化
 */
var initTextArea = function() {
		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "ctTextHtml",
        //width: 935,
        width: 1000,
        height: 350,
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


//登録時の確認
function insertConfirm00413(){

	var ref = window.confirm('登録します。よろしいですか？');

	if (ref) {
		setRichText();
		return true;
	} else {
		return false;
	}
}


var setRichText = function(){
	//HTML
  document.getElementById('attachFileHtmlImg').focus();
  tinyMCE.get("ctTextHtml").focus();
  tinyMCE.triggerSave();
	document.getElementById("ctText").value = document.getElementById("ctTextHtml").value;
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
