/**
 * ready
 */
$(document).ready(function(){

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

});

/**
 * 日付時刻の入力オブジェクトの設定
 */
function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#senqSendDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"公開終了日",
      dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}


/**
 * 配信取り消し時の確認
 */
var cancelConfirm = function() {
  return window.confirm('配信をキャンセルします。よろしいですか？');
}

/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
/*
	//配信先設定のDisable状態の復元
	if(true == document.getElementById("senqTargetKbn1").checked){
		senqtk1Disable(false);
		senqtk2Disable(true);
	}else if(true == document.getElementById("senqTargetKbn2").checked){
		senqtk1Disable(true);
		senqtk2Disable(false);
	}
*/
	//配信日、配信時間入力項目のdisable制御
	senqSendDateTimeDisable();

};

/*
 * 「顧客に配信」をクリック時の画面制御
 */
/*
var senqtk1Click = function() {

	senqtk1Disable(false);
	senqtk2Disable(true);

}
*/
/*
 * 「個別指定配信」をクリック時の画面制御
 */
/*
var senqtk2Click = function() {

	senqtk1Disable(true);
	senqtk2Disable(false);
}
*/
/*
 * 「顧客に配信」の関連項目のdisable制御
 */
/*
var senqtk1Disable = function(val){

	document.getElementById("senqTargetKokbn").disabled = val;
	document.getElementById("senqTargetSex").disabled = val;
	document.getElementById("senqTargetArea").disabled = val;
	document.getElementById("senqTargetJob").disabled = val;
	document.getElementById("senqTargetGene").disabled = val;
	document.getElementById("senqTargetTadd").disabled = val;
	document.getElementById("doExceptionWindow").disabled = val;
}
*/
/*
 * 「個別指定配信」の関連項目のdisable制御
 */
/*
var senqtk2Disable = function(val){

	document.getElementById("doIndividualWindow").disabled = val;

}
*/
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
var chkMgName01313 = function() {
/*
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
*/
}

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
        width: 1215,
        height: 400,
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
        width: 1215,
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
var changeTextFormat = function(txtForm){
	//テキスト
	if(txtForm == "1"){
		//tinyMCE.get("smgText").hide();
		//tinyMCE.get("smgFooter").hide();
		document.getElementById("senqTextTextDisp").style.display = "";
		document.getElementById("senqTextHtmlDisp").style.display = "none";
		document.getElementById("senqFooterTextDisp").style.display = "";
		document.getElementById("senqFooterHtmlDisp").style.display = "none";
		document.getElementById("attachFileHtmlImgDisp").style.display = "none";
//		document.getElementById("attachFileHtmlHeader").style.display = "none";
		document.getElementById("senqTextFormat1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("senqTextFormat2").className = "btn_open btn_open6 fleft";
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
//		document.getElementById("attachFileHtmlHeader").style.display = "";
		document.getElementById("senqTextFormat1").className = "btn_open btn_open6 fleft";
		document.getElementById("senqTextFormat2").className = "btn_open btn_open6Stay fleft";
		document.getElementById("imgUpload-1").style.display = "";

	}

	document.getElementById("senqTextFormat").value = txtForm;
}


var setRichText = function(){

	if(document.getElementById("senqTextFormat").value == "1"){
		document.getElementById("senqText").value = document.getElementById("senqTextText").value;
		document.getElementById("senqFooter").value = document.getElementById("senqFooterText").value;

	//HTML
	} else {
    //document.getElementById('attachFileHtmlImg').focus();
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
	if(document.getElementById("senqTextFormat").value != "1"){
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

//メルマガ送信者参照画面
function openMailAddressHistoryRef()
{
	// 他のモーダルの内容を破棄する。
	$("#sigRefModal").html("");

    // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="500px" src="../hmma013/hmma01340.html" frameborder="0"/>';
	$("#mailSenderModal").html( html );

	// 送信元履歴一覧モーダル設定
	$('#mailSenderModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 送信元履歴一覧モーダル処理後のcallback関数
 */
function callBackMailSenderModal(sAddress,sName) {

	$("#senqFromName").val(sName);
	$('#close').click()
}

//署名参照画面
function openSigRef()
{
	// 他のモーダルの内容を破棄する。
	$("#mailSenderModal").html("");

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

	if ($("#senqTextFormat").val() == '1') {
		$("#senqFooterText").val(sigText.replace(/#&#/g, "\r\n"));
	} else {
		$("#senqFooterHtml").val(sigText.replace(/#&#/g, "<br/>"));
		tinyMCE.get("senqFooterHtml").show();
	}

	$('#close').click()
}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様"

	//テキスト
	if(document.getElementById("senqTextFormat").value == "1"){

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
