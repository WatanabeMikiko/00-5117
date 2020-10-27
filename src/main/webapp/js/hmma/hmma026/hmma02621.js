/**
 *	テキストの初期化
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
				plugins : "emoji,tellink,telunlink",
        elements : "nltTextHtml",
        //width: 935,
        width: 1230,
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
	if(document.getElementById("nltTxtFormat1").checked){
		document.getElementById("nltTextTextDisp").style.display = "";
		document.getElementById("nltTextHtmlDisp").style.display = "none";
//		document.getElementById("nltSignTextDisp").style.display = "";
//		document.getElementById("nltSignHtmlDisp").style.display = "none";
		document.getElementById("imgUpload").style.display = "none";
		document.getElementById("imgUpload-1").style.display = "none";

	//HTML
	} else {
		document.getElementById("nltTextTextDisp").style.display = "none";
		document.getElementById("nltTextHtmlDisp").style.display = "";
//		document.getElementById("nltSignTextDisp").style.display = "none";
//		document.getElementById("nltSignHtmlDisp").style.display = "";
		document.getElementById("imgUpload").style.display = "";
		document.getElementById("imgUpload-1").style.display = "";

	}
}


//登録時の確認
function insertConfirm02621(){

	if (insertConfirm()) {
		setRichText();
		return true;
	}else{
		return false;
	}

}


var setRichText = function(){
	//テキスト
	if(document.getElementById("nltTxtFormat1").checked){

		document.getElementById("nltText").value = document.getElementById("nltTextText").value;
		//document.getElementById("nltSign").value = document.getElementById("nltSignText").value;
	//HTML
	} else {
    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("nltTextHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("nltText").value = document.getElementById("nltTextHtml").value;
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
 *	テンプレート名の存在チェック関数【登録画面用】
 */
var chkNltName02621 = function() {
	//Ajaxレスポンス
	function hmma_hmma026_hmma02621Page_ajaxChkNltName(res){
		if(true == res){
		  document.getElementById("chkNltNameMessage").innerHTML = "すでに登録されているテンプレート名です。";
		}else{
		  document.getElementById("chkNltNameMessage").innerHTML = "";
		}
	}
	if('' != document.hmma02621Form.nltName.value){
		//パラメータ設定
	  var p = {"chkNltName":document.hmma02621Form.nltName.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma026_hmma02621Page_ajaxChkNltName, p);
	}else{
		  document.getElementById("chkNltNameMessage").innerHTML = "";
	}
}

//テキスト/HTMLボタンクリックイベント
function clickTextorHtml( btnId ) {
	if (btnId == "nltTxtFormatButton1") {
		document.getElementById("nltTxtFormatButton1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("nltTxtFormatButton2").className = "btn_open btn_open6 fleft";
		document.getElementById("nltTxtFormat1").click();
	} else {
		document.getElementById("nltTxtFormatButton1").className = "btn_open btn_open6 fleft";
		document.getElementById("nltTxtFormatButton2").className = "btn_open btn_open6Stay fleft";
		document.getElementById("nltTxtFormat2").click();
	}
}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様"

	//テキスト
	if(document.getElementById("nltTxtFormat1").checked){

		//すでに{name}タグがあれば終了
		if (document.getElementById("nltTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("nltTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("nltTextText").value;

	//HTML
	} else {

    tinyMCE.get("nltTextHtml").focus();
    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("nltTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
    document.getElementById("nltTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("nltTextHtml").value;
    tinyMCE.get("nltTextHtml").show();
	}
}

/**
 * Mobile Live Members ログインURLタグの追加
 */
function setMlmUrlTag() {

	var mlmUrlTag = "{mlm_url}";

	//テキスト
	if(document.getElementById("nltTxtFormat1").checked){

		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("nltTextText").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("nltTextText").value = mlmUrlTag + "\n\n" + document.getElementById("nltTextText").value;

	//HTML
	} else {

		tinyMCE.get("nltTextHtml").focus();
		tinyMCE.triggerSave();
		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("nltTextHtml").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("nltTextHtml").value = mlmUrlTag + "<br/><br/>" + document.getElementById("nltTextHtml").value;
		tinyMCE.get("nltTextHtml").show();
	}
}
