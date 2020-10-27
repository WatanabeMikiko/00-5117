/**
 *	テキストの初期化
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
				plugins : "emoji,tellink,telunlink",
        elements : "mgtTextHtml",
        //width: 935,
        width: 1200,
        height: 350,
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
				extended_valid_elements : "marquee[height|width|behavior|direction|scrolldelay|scrollamount|hspace|vspace|loop]",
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
	if(document.getElementById("mgtTxtFormat1").checked){
		document.getElementById("mgtTextTextDisp").style.display = "";
		document.getElementById("mgtTextHtmlDisp").style.display = "none";
		//document.getElementById("mgtFooterTextDisp").style.display = "";
		//document.getElementById("mgtFooterHtmlDisp").style.display = "none";
		document.getElementById("imgUpload").style.display = "none";
		document.getElementById("imgUpload-1").style.display = "none";
		document.getElementById("mgTxtFormatButton1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("mgTxtFormatButton2").className = "btn_open btn_open6 fleft";

	//HTML
	} else {
		document.getElementById("mgtTextTextDisp").style.display = "none";
		document.getElementById("mgtTextHtmlDisp").style.display = "";
		//document.getElementById("mgtFooterTextDisp").style.display = "none";
		//document.getElementById("mgtFooterHtmlDisp").style.display = "";
		document.getElementById("imgUpload").style.display = "";
		document.getElementById("imgUpload-1").style.display = "";
		document.getElementById("mgTxtFormatButton1").className = "btn_open btn_open6 fleft";
		document.getElementById("mgTxtFormatButton2").className = "btn_open btn_open6Stay fleft";

	}
}


//登録時の確認
function updateConfirm00703(){

	var ref = window.confirm('更新します。よろしいですか？');

	if (ref) {
		setRichText();
	}
  return ref;
}


var setRichText = function(){
	//テキスト
	if(document.getElementById("mgtTxtFormat1").checked){

		document.getElementById("mgtText").value = document.getElementById("mgtTextText").value;
		//document.getElementById("mgtFooter").value = document.getElementById("mgtFooterText").value;
	//HTML
	} else {
    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("mgtTextHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("mgtText").value = document.getElementById("mgtTextHtml").value;
		//document.getElementById("mgtFooter").value = document.getElementById("mgtFooterHtml").value;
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

	var kokyakuNameTag = "{name} 様";

	//テキスト
	if(document.getElementById("mgtTxtFormat1").checked){

		//すでに{name}タグがあれば終了
		if (document.getElementById("mgtTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("mgtTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("mgtTextText").value;

	//HTML
	} else {

	    tinyMCE.get("mgtTextHtml").focus();
	    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("mgtTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
	    document.getElementById("mgtTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("mgtTextHtml").value;
	    tinyMCE.get("mgtTextHtml").show();
	}
}

/**
 * Mobile Live Members ログインURLタグの追加
 */
function setMlmUrlTag() {

	var mlmUrlTag = "{mlm_url}";

	//テキスト
	if(document.getElementById("mgtTxtFormat1").checked){

		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("mgtTextText").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("mgtTextText").value = mlmUrlTag + "\n\n" + document.getElementById("mgtTextText").value;

	//HTML
	} else {

		tinyMCE.get("mgtTextHtml").focus();
		tinyMCE.triggerSave();
		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("mgtTextHtml").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("mgtTextHtml").value = mlmUrlTag + "<br/><br/>" + document.getElementById("mgtTextHtml").value;
		tinyMCE.get("mgtTextHtml").show();
	}
}
