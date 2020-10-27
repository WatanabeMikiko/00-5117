
//カレンダー
$(document).ready(function(){


    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

	$(".inputText.time").timepickerCustomize(10,true);
});



function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#smgSendDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
      dateFormat: 'yy/mm/dd',
      showMonthAfterYear: true,
      monthNames: ['年１月', '年２月', '年３月', '年４月', '年５月', '年６月', '年７月', '年８月', '年９月', '年１０月', '年１１月', '年１２月']
  });
}


/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	//テンプレート適用ボタンの設定
	doApplyTemplateDisable();

	//配信日、配信時間入力項目のdisable制御
	smgSendDateTimeDisable();

	//配信メルマガ名重複チェック
	chkSmgTitle00504();

	//init();
};

/*
 * テンプレート適用ボタンのdisable制御
 */
var doApplyTemplateDisable = function(){
/*
	var index = document.getElementById("mgtNoPd").selectedIndex;

	selval = document.getElementById("mgtNoPd").options[index].value;

	if(null == selval || '' == selval){
		document.getElementById("doApplyTemplate").disabled = true;
	}else{
		document.getElementById("doApplyTemplate").disabled = false;
	}
*/
}

/**
* 配信日、配信時間入力項目のdisable制御
*/
var smgSendDateTimeDisable = function(){

	if(document.getElementById("smgSendKbn1").checked){
		document.getElementById("smgSendDate").disabled = true;
		document.getElementById("smgSendTimeInput").disabled = true;
	}else if(document.getElementById("smgSendKbn2").checked){
		document.getElementById("smgSendDate").disabled = false;
		document.getElementById("smgSendTimeInput").disabled = false;
	}
}

/**
 *	メルマガリスト変更時にテンプレートリスト（プルダウン）を取得する
 */
 /*
var changeMgtNoPd = function() {
	//Ajaxレスポンス
	function hmma_hmma005_hmma00504Page_ajaxGetMgtNoPd(res){
    var select = document.getElementById("mgtNoPd");
    var listcnt = select.length;
    for(var i = listcnt - 1; i >= 0; i--){
    	select.options[i] = null;
    }

    select.options[0] = new Option('選択してください',null);
    var rescnt = res.length;
    for(var i = 0; i < rescnt; i++){
    	select.options[i+1] = new Option(res[i].label,res[i].value)
    }

    document.getElementById("doApplyTemplate").disabled = true;	//適用ボタンを無効に
	}

	//パラメータ設定
	var index = document.getElementById("mgNoPd").selectedIndex;
	var mgNoPdValue = document.getElementById("mgNoPd").options[index].value;
  var p = {"mgNoPdValue":mgNoPdValue };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma005_hmma00504Page_ajaxGetMgtNoPd, p);

}
*/

/**
 *	配信メルマガタイトルの存在チェック関数【作成画面用】
 */
var chkSmgTitle00504 = function() {
	/*
	//Ajaxレスポンス
	function hmma_hmma005_hmma00504Page_ajaxChkSmgTitle(res){
		if(true == res){
		  document.getElementById("chkSmgTitleMessage").innerHTML = "登録済み配信メルマガタイトルです。";
		}else{
		  document.getElementById("chkSmgTitleMessage").innerHTML = "";
		}
	}

	//パラメータ設定
	var smgTitle = document.hmma00504Form.smgTitle.value;
	var smgTitleOld = document.hmma00504Form.smgTitleOld.value;

	if(('' != smgTitle) && (smgTitle != smgTitleOld)){
		//変更前のテンプレート名と異なればサーバロジックをコール
	  var p = {"chkSmgTitle":document.hmma00504Form.smgTitle.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma005_hmma00504Page_ajaxChkSmgTitle, p);
	}else{
		  document.getElementById("chkSmgTitleMessage").innerHTML = "";	//メッセージエリアを初期化
	}
	*/
}


/*
 * ウインドウオンロード
 */
var init = function() {
	//ウインドウコール関数を呼び出す。
	callWindow();

	//Disable状態の復元
	if(true == document.getElementById("mgTargetKbn1").checked){
		//document.getElementById("mgTargetTadd").disabled = false;
		mgtk1Disable(false);
		mgtk2Disable(true);
		mgtk3Disable(true);
	}else if(true == document.getElementById("mgTargetKbn2").checked){
		//document.getElementById("mgTargetTadd").disabled = true;
		mgtk1Disable(true);
		mgtk2Disable(false);
		mgtk3Disable(true);
	}else if(true == document.getElementById("mgTargetKbn3").checked){
		//document.getElementById("mgTargetTadd").disabled = false;
		mgtk1Disable(true);
		mgtk2Disable(true);
		mgtk3Disable(false);
	}

};

/**
 *
 */
function callWindow() {
	if( document.getElementById("windowCtrl").value == "EXCEPTION_WINDOW" ) {
		new LITBox('./hmma00554Pf.html', {type:'window', width:1000, height:780, overlay:false, clink:false});
	}else if( document.getElementById("windowCtrl").value == "INDIVIDUAL_WINDOW" ){
		new LITBox('./hmma00551Pf.html', {type:'window', width:1000, height:780, overlay:false, clink:false});
	}

	//制御変数を初期化
	document.getElementById("windowCtrl").value = null;

}

/*
 * 「顧客登録者に配信する」をクリック時の画面制御
 */
var mgtk1Click = function() {

	//document.getElementById("mgTargetTadd").disabled = false;
	mgtk1Disable(false);
	mgtk2Disable(true);
	mgtk3Disable(true);
}

/*
 * 「顧客登録者から個別指定して配信する」をクリック時の画面制御
 */
var mgtk2Click = function() {

	//document.getElementById("mgTargetTadd").value = '';
	//document.getElementById("mgTargetTadd").disabled = true;
	mgtk1Disable(true);
	mgtk2Disable(false);
	mgtk3Disable(true);
}

/*
 * 「購読登録フォームからの登録者のみに配信する」をクリック時の画面制御
 */
var mgtk3Click = function() {

	//document.getElementById("mgTargetTadd").disabled = false;
	mgtk1Disable(true);
	mgtk2Disable(true);
	mgtk3Disable(false);
}

/*
 * 「顧客登録者に配信する」の関連項目のdisable制御
 */
var mgtk1Disable = function(val){

/*
	document.getElementById("schAndor1").disabled = val;
	document.getElementById("schAndor2").disabled = val;
	document.getElementById("schKyaKeyWord").disabled = val;
	document.getElementById("mgTargetKokbn").disabled = val;
	document.getElementById("mgTargetSex").disabled = val;
	document.getElementById("mgTargetArea").disabled = val;
	document.getElementById("mgTargetJob").disabled = val;
	document.getElementById("mgTargetGene").disabled = val;
	document.getElementById("mgTargetTadd").disabled = val;
	document.getElementById("kyaKanriGrpCd").disabled = val;
*/
	document.getElementById("doExceptionWindow").disabled = val;

}

/*
 * 「顧客登録者から個別指定して配信する」の関連項目のdisable制御
 */
var mgtk2Disable = function(val){

	document.getElementById("doIndividualWindow").disabled = val;

}

/*
 * 「購読登録フォームからの登録者のみに配信する」の関連項目のdisable制御
 */
var mgtk3Disable = function(val){

	//document.getElementById("readerSetupFlg").disabled = val;
	document.getElementById("mgNoPd").disabled = val;
	document.getElementById("smgQuitLink").disabled = val;

}

/**
 *	テキストの初期化
 */
var initTextArea = function() {
		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
				plugins : "emoji,tellink,telunlink",
        elements : "smgTextHtml",
        width: 1200,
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
				extended_valid_elements : "marquee[height|width|behavior|direction|scrolldelay|scrollamount|hspace|vspace|loop]",
				//onchange_callback : "myCustomOnChangeHandler",
        //content_css : "styles-content.css",    // テキストエリアのフォントサイズを指定
        //popups_css  : "styles-popups.css",    // ポップアップウィンドウのフォント名を指定
        //apply_source_formatting : true,        // 出力する HTML を整形してくれる。デフォルトはオフ。
        language    : "ja"            // 日本語対応
    });
    //myForm.popUserComment.wrap = 'hard';

		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
        elements : "smgFooterHtml",
        width: 1200,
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
var changeTextFormat = function(txtForm){

	//テキスト
	if(txtForm == "1"){
		//tinyMCE.get("smgText").hide();
		//tinyMCE.get("smgFooter").hide();
		document.getElementById("smgTextTextDisp").style.display = "";
		document.getElementById("smgTextHtmlDisp").style.display = "none";
		document.getElementById("smgFooterTextDisp").style.display = "";
		document.getElementById("smgFooterHtmlDisp").style.display = "none";
		document.getElementById("imgUpload").style.display = "none";
		document.getElementById("imgUpload-1").style.display = "none";
		document.getElementById("smgTxtFormat1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("smgTxtFormat2").className = "btn_open btn_open6 fleft";

	//HTML
	} else {
		//tinyMCE.get("smgText").show();
		//tinyMCE.get("smgFooter").show();
		document.getElementById("smgTextTextDisp").style.display = "none";
		document.getElementById("smgTextHtmlDisp").style.display = "";
		document.getElementById("smgFooterTextDisp").style.display = "none";
		document.getElementById("smgFooterHtmlDisp").style.display = "";
		document.getElementById("imgUpload").style.display = "";
		document.getElementById("imgUpload-1").style.display = "";
		document.getElementById("smgTxtFormat1").className = "btn_open btn_open6 fleft";
		document.getElementById("smgTxtFormat2").className = "btn_open btn_open6Stay fleft";

	}
	document.getElementById("smgTxtFormat").value = txtForm;

}

var setRichText = function(){
	//テキスト
	if(document.getElementById("smgTxtFormat").value == "1"){

		document.getElementById("smgText").value = document.getElementById("smgTextText").value;
		document.getElementById("smgFooter").value = document.getElementById("smgFooterText").value;
	//HTML
	} else {

    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("smgTextHtml").focus();
    tinyMCE.get("smgFooterHtml").focus();
    tinyMCE.triggerSave();

		//テンプレート管理からコピーした場合のformタグを削除する
		document.getElementById("smgTextHtml").value = clearTemplateFormTag(document.getElementById("smgTextHtml").value);
		document.getElementById("smgFooterHtml").value = clearTemplateFormTag(document.getElementById("smgFooterHtml").value);

		document.getElementById("smgText").value = document.getElementById("smgTextHtml").value;
		document.getElementById("smgFooter").value = document.getElementById("smgFooterHtml").value;
	}

	document.getElementById("smgText").value = replaseTeUrl(document.getElementById("smgText").value);
	document.getElementById("smgFooter").value = replaseTeUrl(document.getElementById("smgFooter").value);

  tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
}

var setRichTextSubmit = function(methodId){

	setRichText();

	//formタグが入力されている場合は警告を表示
	if(document.getElementById("smgTxtFormat").value != "1"){
    	if (!formTagChecker(document.getElementById("smgText").value+document.getElementById("smgFooter").value)) {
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



//送信元履歴参照画面
function openMailAddressHistoryRef()
{
	// 他のモーダルの内容を破棄する。
	$("#sigRefModal").html("");

    // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="500px" src="../hmma005/hmma00520.html" frameborder="0"/>';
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

	$("#mgFromName").val(sName);
	$('#close').click()
}





//署名参照画面
function openSigRef()
{
	// 他のモーダルの内容を破棄する。
	$("#mailSenderModal").html("");

    // 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma005/hmma00521.html" frameborder="0"/>';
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

	if ($("#smgTxtFormat").val() == '1') {
		$("#smgFooterText").val(sigText.replace(/#&#/g, "\r\n"));
	} else {
		$("#smgFooterHtml").val(sigText.replace(/#&#/g, "<br/>"));
		tinyMCE.get("smgFooterHtml").show();
	}

	$('#close').click()
}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様";

	//テキスト
	if(document.getElementById("smgTxtFormat").value == "1"){

		//すでに{name}タグがあれば終了
		if (document.getElementById("smgTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("smgTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("smgTextText").value;

	//HTML
	} else {

    tinyMCE.get("smgTextHtml").focus();
    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("smgTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
    document.getElementById("smgTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("smgTextHtml").value;
    tinyMCE.get("smgTextHtml").show();
	}
}

/**
 * Mobile Live Members ログインURLタグの追加
 */
function setMlmUrlTag() {

	var mlmUrlTag = "{mlm_url}";

	//テキスト
	if(document.getElementById("smgTxtFormat").value == "1"){

		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("smgTextText").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("smgTextText").value = mlmUrlTag + "\n\n" + document.getElementById("smgTextText").value;

	//HTML
	} else {

		tinyMCE.get("smgTextHtml").focus();
		tinyMCE.triggerSave();
		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("smgTextHtml").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("smgTextHtml").value = mlmUrlTag + "<br/><br/>" + document.getElementById("smgTextHtml").value;
		tinyMCE.get("smgTextHtml").show();
	}
}
