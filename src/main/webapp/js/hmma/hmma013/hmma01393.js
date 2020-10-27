/**
 *	テキストの初期化
 */
var initTextArea = function() {
		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
				plugins : "emoji",
        elements : "enqtTextHtml",
        width: 1200,
        height: 350,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,bold,italic,underline,forecolor",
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
var changeTextFormat = function(){

	//テキスト
	if(document.getElementById("enqtTxtFormat1").checked){
		document.getElementById("enqtTextTextDisp").style.display = "";
		document.getElementById("enqtTextHtmlDisp").style.display = "none";
		//document.getElementById("enqtFooterTextDisp").style.display = "";
		//document.getElementById("enqtFooterHtmlDisp").style.display = "none";
		document.getElementById("imgUpload").style.display = "none";
		document.getElementById("imgUpload-1").style.display = "none";
		document.getElementById("enqtTxtFormatButton1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("enqtTxtFormatButton2").className = "btn_open btn_open6 fleft";

	//HTML
	} else {
		document.getElementById("enqtTextTextDisp").style.display = "none";
		document.getElementById("enqtTextHtmlDisp").style.display = "";
		//document.getElementById("enqtFooterTextDisp").style.display = "none";
		//document.getElementById("enqtFooterHtmlDisp").style.display = "";
		document.getElementById("imgUpload").style.display = "";
		document.getElementById("imgUpload-1").style.display = "";
		document.getElementById("enqtTxtFormatButton1").className = "btn_open btn_open6 fleft";
		document.getElementById("enqtTxtFormatButton2").className = "btn_open btn_open6Stay fleft";
	}
}


//登録時の確認
function updateConfirm01393(){

	var ref = window.confirm('更新します。よろしいですか？');
	if (ref) {
		setRichText();
		document.getElementById("doUpdate").click();
	}
  return
}


var setRichText = function(){
	//テキスト
	if(document.getElementById("enqtTxtFormat1").checked){

		document.getElementById("enqtText").value = document.getElementById("enqtTextText").value;
		//document.getElementById("enqtFooter").value = document.getElementById("enqtFooterText").value;
	//HTML
	} else {
    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("enqtTextHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("enqtText").value = document.getElementById("enqtTextHtml").value;
		//document.getElementById("enqtFooter").value = document.getElementById("enqtFooterHtml").value;
	}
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

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様"

	//テキスト
	if(document.getElementById("enqtTxtFormat1").checked){

		//すでに{name}タグがあれば終了
		if (document.getElementById("enqtTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("enqtTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("enqtTextText").value;

	//HTML
	} else {

    tinyMCE.get("enqtTextHtml").focus();
    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("enqtTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
    document.getElementById("enqtTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("enqtTextHtml").value;
    tinyMCE.get("enqtTextHtml").show();
	}
}
