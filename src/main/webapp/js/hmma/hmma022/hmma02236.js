jQuery.fn.checked = function(){ return jQuery(this).attr('checked'); }

/**
* 本文の書式を切り替える
*/
var changeTextFormat = function(){

	//テキスト
	if($("#afmTextFormat").val() == "1"){
		$("#afmTextTextDisp").css("display","");
		$("#afmTextHtmlDisp").css("display", "none");
		$("#afmSignTextDisp").css("display", "");
		$("#afmSignHtmlDisp").css("display", "none");
		$("#imgUpload").css("display", "none");
		$("#imgUpload-1").css("display", "none");
	//HTML
	} else {
		$("#afmTextTextDisp").css("display", "none");
		$("#afmTextHtmlDisp").css("display", "");
		$("#afmSignTextDisp").css("display", "none");
		$("#afmSignHtmlDisp").css("display", "");
		$("#imgUpload").css("display", "");
		$("#imgUpload-1").css("display", "");
	}
}

var setRichText = function(){
	//テキスト
	if($("#afmTextFormat").val() == "1"){
		$("#afmText").val($("#afmTextText").val());
		$("#afmSign").val($("#afmSignText").val());
	//HTML
	} else {
		$("#attachFileHtmlImg").focus();
		$("#afmTextHtml").focus();
		$("#afmSignHtml").focus();
		tinyMCE.triggerSave();

		//テンプレート管理からコピーした場合のformタグを削除する
		$("#afmTextHtml").val(clearTemplateFormTag($("#afmTextHtml").val()));
		$("#afmSignHtml").val(clearTemplateFormTag($("#afmSignHtml").val()));

		$("#afmText").val($("#afmTextHtml").val());
		$("#afmSign").val($("#afmSignHtml").val());
	}

	$("#afmText").val(replaseTeUrl($("#afmText").val()));
	$("#afmSign").val(replaseTeUrl($("#afmSign").val()));

	tinyMCE.execCommand('mceRemoveControl', true, 'ModelField');
}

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
		elements : "afmTextHtml",
		width: 1200,
		height: 600,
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
	//myForm.popUserComment.wrap = 'hard';

		//テキストエディタの生成
	tinyMCE.init({
		theme : "advanced",
		mode : "exact",
		elements : "afmSignHtml",
		width: 1200,
		height: 300,
		theme_advanced_toolbar_location : "top",
		//theme_advanced_layout_manager : "SimpleLayout",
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
		//content_css : "styles-content.css",	// テキストエリアのフォントサイズを指定
		//popups_css  : "styles-popups.css",	// ポップアップウィンドウのフォント名を指定
		//apply_source_formatting : true,		// 出力する HTML を整形してくれる。デフォルトはオフ。
		language	: "ja"			// 日本語対応
	});
	//myForm.popUserComment.wrap = 'hard';
}

 //テキスト内に画像しかない場合、続けて全角文字を入力すると画像が消えるための対応
function myHandleEvent(e) {

 	if ((e.type == "click")) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
}

//署名参照画面
function openSigRef()
{
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma022/hmma02247.html?newwindow=true" frameborder="0"/>';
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

	if ($("#afmTextFormat").val() == '1') {
		$("#afmSignText").val(sigText.replace(/#&#/g, "\r\n"));
	} else {
		$("#afmSignHtml").val(sigText.replace(/#&#/g, "<br/>"));
		tinyMCE.get("afmSignHtml").show();
	}

	$('#close').click()
}

/**
 * 顧客名タグの追加
 */
function setKokyakuNameTag() {

	var kokyakuNameTag = "{name} 様";

	//テキスト
	if($("#afmTextFormat").val() == "1"){

		//すでに{name}タグがあれば終了
		if (document.getElementById("afmTextText").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
		document.getElementById("afmTextText").value = kokyakuNameTag + "\n\n" + document.getElementById("afmTextText").value;

	//HTML
	} else {

	    tinyMCE.get("afmTextHtml").focus();
	    tinyMCE.triggerSave();
		//すでに{name}タグがあれば終了
		if (document.getElementById("afmTextHtml").value.indexOf(kokyakuNameTag) != -1) {
			return;
		}
	    document.getElementById("afmTextHtml").value = kokyakuNameTag + "<br/><br/>" + document.getElementById("afmTextHtml").value;
	    tinyMCE.get("afmTextHtml").show();
	}
}

/**
 * Mobile Live Members ログインURLタグの追加
 */
function setMlmUrlTag() {

	var mlmUrlTag = "{mlm_url}";

	//テキスト
	if($("#afmTextFormat").val() == "1"){

		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("afmTextText").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("afmTextText").value = mlmUrlTag + "\n\n" + document.getElementById("afmTextText").value;

	//HTML
	} else {

		tinyMCE.get("afmTextHtml").focus();
		tinyMCE.triggerSave();
		//すでに{mlm_url}タグがあれば終了
		if (document.getElementById("afmTextHtml").value.indexOf(mlmUrlTag) != -1) {
			return;
		}
		document.getElementById("afmTextHtml").value = mlmUrlTag + "<br/><br/>" + document.getElementById("afmTextHtml").value;
		tinyMCE.get("afmTextHtml").show();
	}
}
