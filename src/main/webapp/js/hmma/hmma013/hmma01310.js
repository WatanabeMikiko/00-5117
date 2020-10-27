/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	//配信先設定のDisable状態の復元
	if(true == document.getElementById("senqTargetKbn1").checked){
		senqtk1Disable(false);
		senqtk2Disable(true);
	}else if(true == document.getElementById("senqTargetKbn2").checked){
		senqtk1Disable(true);
		senqtk2Disable(false);
	}

	//配信日、配信時間入力項目のdisable制御
	senqSendDateTimeDisable();

};

/*
 * 「顧客に配信」をクリック時の画面制御
 */
var senqtk1Click = function() {

	senqtk1Disable(false);
	senqtk2Disable(true);

}

/*
 * 「個別指定配信」をクリック時の画面制御
 */
var senqtk2Click = function() {

	senqtk1Disable(true);
	senqtk2Disable(false);
}

/*
 * 「顧客に配信」の関連項目のdisable制御
 */
var senqtk1Disable = function(val){

	document.getElementById("schAndor1").disabled = val;
	document.getElementById("schAndor2").disabled = val;
	document.getElementById("schKyaKeyWord").disabled = val;
	document.getElementById("senqTargetKokbn").disabled = val;
	document.getElementById("senqTargetSex").disabled = val;
	document.getElementById("senqTargetArea").disabled = val;
	document.getElementById("senqTargetJob").disabled = val;
	document.getElementById("senqTargetGene").disabled = val;
	document.getElementById("senqTargetTadd").disabled = val;
	document.getElementById("senqTargetKyaKanriGrp").disabled = val;
	document.getElementById("doExceptionWindow").disabled = val;
}

/*
 * 「個別指定配信」の関連項目のdisable制御
 */
var senqtk2Disable = function(val){

	document.getElementById("doIndividualWindow").disabled = val;

}

/**
* 配信日、配信時間入力項目のdisable制御
*/
var senqSendDateTimeDisable = function(){

	if(document.getElementById("senqSendKbn1").checked){
		document.getElementById("senqSendDate").disabled = true;
		//document.getElementById("senqSendTime").disabled = true;
		document.getElementById("senqSendTimeHour").disabled = true;
		document.getElementById("senqSendTimeMin").disabled = true;
	}else if(document.getElementById("senqSendKbn2").checked){
		document.getElementById("senqSendDate").disabled = false;
		//document.getElementById("senqSendTime").disabled = false;
		document.getElementById("senqSendTimeHour").disabled = false;
		document.getElementById("senqSendTimeMin").disabled = false;
	}
}

/**
 *	タイトルの存在チェック関数【登録画面用】
 */
/*
var chkMgName00401 = function() {
	//Ajaxレスポンス
	function hmma_hmma004_hmma00401Page_ajaxChkMgName(res){
		if(true == res){
		  document.getElementById("chkMgNameMessage").innerHTML = "すでに登録されているメルマガ名です。";
		}else{
		  document.getElementById("chkMgNameMessage").innerHTML = "";
		}
	}
	if('' != document.hmma00401Form.mgName.value){
		//パラメータ設定
	  var p = {"chkMgName":document.hmma00401Form.mgName.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma004_hmma00401Page_ajaxChkMgName, p);
	}else{
		  document.getElementById("chkMgNameMessage").innerHTML = "";
	}
}
*/
/**
 *	テキストの初期化
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "senqTextHtml",
        width: 780,
        height: 350,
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

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "senqFooterHtml",
        width: 780,
        height: 200,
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
	if(document.getElementById("senqTextFormat1").checked){
		//tinyMCE.get("smgText").hide();
		//tinyMCE.get("smgFooter").hide();
		document.getElementById("senqTextTextDisp").style.display = "";
		document.getElementById("senqTextHtmlDisp").style.display = "none";
		document.getElementById("senqFooterTextDisp").style.display = "";
		document.getElementById("senqFooterHtmlDisp").style.display = "none";
		document.getElementById("attachFileHtmlImgDisp").style.display = "none";

	//HTML
	} else {
		//tinyMCE.get("senqText").show();
		//tinyMCE.get("senqFooter").show();
		document.getElementById("senqTextTextDisp").style.display = "none";
		document.getElementById("senqTextHtmlDisp").style.display = "";
		document.getElementById("senqFooterTextDisp").style.display = "none";
		document.getElementById("senqFooterHtmlDisp").style.display = "";
		document.getElementById("attachFileHtmlImgDisp").style.display = "";

	}
}

var setRichText = function(){
	//テキスト
	if(document.getElementById("senqTextFormat1").checked){

		document.getElementById("senqText").value = document.getElementById("senqTextText").value;
		document.getElementById("senqFooter").value = document.getElementById("senqFooterText").value;
	//HTML
	} else {

    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("senqTextHtml").focus();
    tinyMCE.get("senqFooterHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("senqText").value = document.getElementById("senqTextHtml").value;
		document.getElementById("senqFooter").value = document.getElementById("senqFooterHtml").value;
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

//メルマガ送信者参照画面
function openTenpoRef()
{
	val = showModalDialog("hmma01340.html", "", "dialogHeight:500px;dialogWidth:700px");
    if(null != val){
    	var idx = val.indexOf("#$%");
	    document.getElementById("senqFromMadd").value = val.substring(0, idx);
	    document.getElementById("senqFromName").value = val.substring(idx+3, val.length);
	}
}

//署名参照画面
function openSigRef()
{
	val = showModalDialog("hmma01371.html", "", "dialogHeight:500px;dialogWidth:700px");
    if(null != val){
    	//テキスト
			if(document.getElementById("senqTextFormat1").checked){
		    document.getElementById("senqFooterText").value = val.replace(/#&#/g, "\r\n");
    	}	else {
		    document.getElementById("senqFooterHtml").value = val.replace(/#&#/g, "<br/>");
		    tinyMCE.get("senqFooterHtml").show();
    	}
	}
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

