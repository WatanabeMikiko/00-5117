jQuery.fn.checked = function(){ return jQuery(this).attr('checked'); }

//テンプレート名の存在チェック関数【登録画面用】
var chkAfmtName02244 = function() {
	//Ajaxレスポンス
	function hmma_hmma022_hmma02244Page_ajaxChkAfmtName(res){
		if(true == res){
		  $("#chkAfmtNameMessage").html("すでに登録されているテンプレート名です。");
		}else{
		  $("#chkAfmtNameMessage").html("");
		}
	}

	if(('' != $("#afmtName").val()) && ($("#afmtName").val() != $("#afmtNameOld").val())){
		//パラメータ設定
		var p = {"chkAfmtName":$("#afmtName").val()};
		//サーバロジックをコール
		Kumu.Ajax.executeTeedaAjax(hmma_hmma022_hmma02244Page_ajaxChkAfmtName, p);
	}else{
		$("#chkAfmtNameMessage").html("");
	}
}

//テキストの初期化
var initTextArea = function() {

		//テキストエディタの生成
	tinyMCE.init({
		theme : "advanced",
		mode : "exact",
				plugins : "emoji,tellink,telunlink",
		elements : "afmtTextHtml",
		//width: 935,
		width: 1200,
		height: 350,
		theme_advanced_toolbar_location : "top",
		//theme_advanced_layout_manager : "SimpleLayout",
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
		//content_css : "styles-content.css",	// テキストエリアのフォントサイズを指定
		//popups_css  : "styles-popups.css",	// ポップアップウィンドウのフォント名を指定
		//apply_source_formatting : true,		// 出力する HTML を整形してくれる。デフォルトはオフ。
		language	: "ja"			// 日本語対応
	});
}

//本文の書式を切り替える
var changeTextFormat = function(){

	//テキスト
	if($("#afmtTextFormat").val() == "1"){
		$("#afmtTextTextDisp").css("display", "");
		$("#afmtTextHtmlDisp").css("display", "none");
		$("#imgUpload").css("display", "none");
		$("#imgUpload-1").css("display", "none");
		$("#afmtTextFormatButton1").removeClass("btn_open6");
		$("#afmtTextFormatButton1").addClass("btn_open6Stay");
		$("#afmtTextFormatButton2").removeClass("btn_open6Stay");
		$("#afmtTextFormatButton2").addClass("btn_open6");

	//HTML
	} else {
		$("#afmtTextTextDisp").css("display", "none");
		$("#afmtTextHtmlDisp").css("display", "");
		$("#imgUpload").css("display", "");
		$("#imgUpload-1").css("display", "");
		$("#afmtTextFormatButton1").removeClass("btn_open6Stay");
		$("#afmtTextFormatButton1").addClass("btn_open6");
		$("#afmtTextFormatButton2").removeClass("btn_open6");
		$("#afmtTextFormatButton2").addClass("btn_open6Stay");

	}
}

//登録時の確認
function insertConfirm02242(){

	var ref = window.confirm('登録します。よろしいですか？');

	if (ref) setRichText();

	return ref;
}

var setRichText = function(){
	//テキスト
	if($("#afmtTextFormat").val() == "1"){
		$("#afmtText").val($("#afmtTextText").val());
	//HTML
	} else {
		$("#attachFileHtmlImg").focus();
		tinyMCE.get("afmtTextHtml").focus();
		tinyMCE.triggerSave();
		$("#afmtText").val($("#afmtTextHtml").val());
	}
  tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
}

 //テキスト内に画像しかない場合、続けて全角文字を入力すると画像が消えるための対応
function myHandleEvent(e) {

 	if ((e.type == "click")) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
}

//テキスト/HTMLボタンクリックイベント
function clickTextorHtml( btnId ) {
	if (btnId == "afmtTextFormatButton1") {
		$("#afmtTextFormat").val("1");
	} else {
		$("#afmtTextFormat").val("2");
	}
	changeTextFormat();
}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様";

	//テキスト
	if($("#afmtTextFormat").val() == "1"){

		//すでに{name}タグがあれば終了
		if (document.getElementById("afmtTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("afmtTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("afmtTextText").value;

	//HTML
	} else {

	    tinyMCE.get("afmtTextHtml").focus();
	    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("afmtTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
	    document.getElementById("afmtTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("afmtTextHtml").value;
	    tinyMCE.get("afmtTextHtml").show();
	}
}

/**
 * Mobile Live Members ログインURLタグの追加
 */
function setMlmUrlTag() {

	var mlmUrlTag = "{mlm_url}";

	//テキスト
	if($("#afmtTextFormat").val() == "1"){

		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("afmtTextText").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("afmtTextText").value = mlmUrlTag + "\n\n" + document.getElementById("afmtTextText").value;

	//HTML
	} else {

		tinyMCE.get("afmtTextHtml").focus();
		tinyMCE.triggerSave();
		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("afmtTextHtml").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("afmtTextHtml").value = mlmUrlTag + "<br/><br/>" + document.getElementById("afmtTextHtml").value;
		tinyMCE.get("afmtTextHtml").show();
	}
}
