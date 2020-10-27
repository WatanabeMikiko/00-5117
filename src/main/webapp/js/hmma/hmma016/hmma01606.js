$(document).ready(function(){
//
//	var ua = $.browser;
//  if(ua.mozilla) {
//  	$("#attacheOperation1").css( "display", ""  );
//  	$("#attacheOperation1").css( "margin-bottom", "-37px"  );
//  	$("#attacheOperation2").css( "display", "none"  );
//  } else {
//  	$("#attacheOperation1").css( "display", "none"  );
//  	$("#attachDummyBtn").click(function() {
//			$("#attachFile2").click();
//		});
//		$("#attacheOperation2").css( "display", ""  );
//  }

	if( document.getElementById( 'mtToAddress' ).value != null && document.getElementById( 'mtToAddress' ).value != '' ) {
		var sizeTo = document.getElementById( 'mtToAddress' ).value.length;
		var lastStrTo = document.getElementById( 'mtToAddress' ).value.substring( sizeTo-1, sizeTo );
		if( lastStrTo != ";" ) {
			document.getElementById( 'mtToAddress' ).value = document.getElementById( 'mtToAddress' ).value + ";";
		}
	}
	if( document.getElementById( 'mtCcAddress' ).value != null && document.getElementById( 'mtCcAddress' ).value != '' ) {
		var sizeCc = document.getElementById( 'mtCcAddress' ).value.length;
		var lastStrCc = document.getElementById( 'mtCcAddress' ).value.substring( sizeCc-1, sizeCc );
		if( lastStrCc != ";" ) {
			document.getElementById( 'mtCcAddress' ).value = document.getElementById( 'mtCcAddress' ).value + ";";
		}
	}
	if( document.getElementById( 'mtBccAddress' ).value != null && document.getElementById( 'mtBccAddress' ).value != '' ) {
		var sizeBcc = document.getElementById( 'mtBccAddress' ).value.length;
		var lastStrBcc = document.getElementById( 'mtBccAddress' ).value.substring( sizeBcc-1, sizeBcc );
		if( lastStrBcc != ";" ) {
			document.getElementById( 'mtBccAddress' ).value = document.getElementById( 'mtBccAddress' ).value + ";";
		}
	}
});

/**
 *	選択した署名の内容を取得
 */
var selectSignature = function() {

	// Ajaxレスポンス
	function hmma_hmma016_hmma01606Page_ajaxSelectSignature( res ) {
		document.getElementById("signatureText").value = res;
		var temp = res.replace( /\r\n/g, "\n" );
		temp = temp.replace( "<", "&lt;" );
		temp = temp.replace( ">", "&gt;" );
		document.getElementById("signatureHtml").value = temp.replace( /\n/g, "<br/>" );
		tinyMCE.get("signatureHtml").show();

	}

	// パラメータ設定
	var selectIndex = document.getElementById("selSignature").selectedIndex;
	var ajaxSelSignature = document.getElementById("selSignature").options[selectIndex].value;
  var p = {"ajaxSelSignature":ajaxSelSignature };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01606Page_ajaxSelectSignature, p, Kumu.Ajax.RESPONSE_TYPE_TEXT );

}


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
//        force_p_newlines : false,
				force_br_newlines : true,
//				forced_root_block : false,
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

		//テキストエディタの生成
    tinyMCE.init(
    	{
        theme : "advanced",
        mode : "exact",
        elements : "signatureHtml",
        width : 850,
        height : 200,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontselect,fontsizeselect,separator,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code",
        theme_advanced_buttons3 : "",
        theme_advanced_fonts : "ゴシック=\'ＭＳ ゴシック\',明朝=\'ＭＳ 明朝\'",
				theme_advanced_font_sizes : "1,2,3,4,5,6,7",
    		font_size_style_values : "1,2,3,4,5,6,7",
        //nowrap : false,
        nowrap : true,
//        force_p_newlines : false,
				force_br_newlines : true,
//				forced_root_block : false,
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


/**
 * 本文の書式を切り替える
 */
 var changeTextFormat = function( val ) {
	//テキスト
	if( val == 1 ) {

		document.getElementById("smdBodyTextDisp").style.display = "inline";
		document.getElementById("smdBodyHtmlDisp").style.display = "none";
		document.getElementById("signatureTextDisp").style.display = "inline";
		document.getElementById("signatureHtmlDisp").style.display = "none";
		document.getElementById("attachFileHtmlImgDisp-1").style.display = "none";

		document.getElementById("smdTxtFormat").value = 1;
		document.getElementById("textFormat").className = 'btn_open btn_open6Stay fleft';
		document.getElementById("htmlFormat").className = 'btn_open btn_open6 fleft ie6hackFloat';

	//HTML
	} else {
		document.getElementById("smdBodyTextDisp").style.display = "none";
		document.getElementById("smdBodyHtmlDisp").style.display = "inline";
		document.getElementById("signatureTextDisp").style.display = "none";
		document.getElementById("signatureHtmlDisp").style.display = "inline";
		document.getElementById("attachFileHtmlImgDisp-1").style.display = "inline";

		document.getElementById("smdTxtFormat").value = 2;
		document.getElementById("textFormat").className = 'btn_open btn_open6 fleft';
		document.getElementById("htmlFormat").className = 'btn_open btn_open6Stay fleft ie6hackFloat';
	}
}

var setRichText = function() {

	//テキスト
	if( document.getElementById("smdTxtFormat").value == 1 ) {

		document.getElementById("smdText").value = document.getElementById("smdBodyText").value;
		document.getElementById("signature").value = document.getElementById("signatureText").value;

	//HTML
	} else {

    document.getElementById('attachFileHtmlImg').focus();
    tinyMCE.get("smdBodyHtml").focus();
    tinyMCE.get("signatureHtml").focus();
    tinyMCE.triggerSave();
		document.getElementById("smdText").value = document.getElementById("smdBodyHtml").value;
		document.getElementById("signature").value = document.getElementById("signatureHtml").value;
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
 * アドレス選択画面オープン
 */
var retValAddress;
function openSelAddWindow() {

	if( document.getElementById( 'mtToAddress' ).value != null && document.getElementById( 'mtToAddress' ).value != '' ) {
		var sizeTo = document.getElementById( 'mtToAddress' ).value.length;
		var lastStrTo = document.getElementById( 'mtToAddress' ).value.substring( sizeTo-1, sizeTo );
		if( lastStrTo != ";" ) {
			document.getElementById( 'mtToAddress' ).value = document.getElementById( 'mtToAddress' ).value + ";";
		}
	}
	if( document.getElementById( 'mtCcAddress' ).value != null && document.getElementById( 'mtCcAddress' ).value != '' ) {
		var sizeCc = document.getElementById( 'mtCcAddress' ).value.length;
		var lastStrCc = document.getElementById( 'mtCcAddress' ).value.substring( sizeCc-1, sizeCc );
		if( lastStrCc != ";" ) {
			document.getElementById( 'mtCcAddress' ).value = document.getElementById( 'mtCcAddress' ).value + ";";
		}
	}
	if( document.getElementById( 'mtBccAddress' ).value != null && document.getElementById( 'mtBccAddress' ).value != '' ) {
		var sizeBcc = document.getElementById( 'mtBccAddress' ).value.length;
		var lastStrBcc = document.getElementById( 'mtBccAddress' ).value.substring( sizeBcc-1, sizeBcc );
		if( lastStrBcc != ";" ) {
			document.getElementById( 'mtBccAddress' ).value = document.getElementById( 'mtBccAddress' ).value + ";";
		}
	}
	
	//他のモーダルの内容を破棄する。
	$("#mailTemplateModal").html("");
	$("#sigRefModal").html("");
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="960px" height="740px" src="../hmma016/hmma01614If.html" frameborder="0"/>';
	$("#selAddressModal").html( html );

	// モーダル設定
	$('#selAddressModal').lightbox_me({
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
function callBackSelAddressModal(mtToAddressAdd,mtCcAddressAdd,mtBccAddressAdd) {
	
	if( mtToAddressAdd == null && mtCcAddressAdd == null && mtBccAddressAdd == null) {
		return;
	}
	
	$("#mtToAddress").val( mtToAddressAdd );
	$("#mtCcAddress").val( mtCcAddressAdd );
	$("#mtBccAddress").val( mtBccAddressAdd );

	if( $("#mtBccAddress").val() != null
		&& $("#mtBccAddress").val() != '' ) {
		if( 'none' == document.getElementById( 'bccInputRow' ).style.display ) {
			changeDisplayStatus('bccInputRow,addBcc');
		}
	}
	
	$('#close').click();
}

/**
 * 署名選択画面オープン
 */
var retValSignature;
function openSelSigWindow() {
  
	//他のモーダルの内容を破棄する。
	$("#mailTemplateModal").html("");
	$("#selAddressModal").html("");
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma016/hmma01626.html" frameborder="0"/>';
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
function callBackSigRefModal(smsNo) {
	
	// Ajaxレスポンス
	function hmma_hmma016_hmma01606Page_ajaxSelectSignature( res ) {
		document.getElementById("signatureText").value = res;
		var temp = res.replace( /\r\n/g, "\n" );
		temp = temp.replace( "<", "&lt;" );
		temp = temp.replace( ">", "&gt;" );
		document.getElementById("signatureHtml").value = temp.replace( /\n/g, "<br/>" );
		tinyMCE.get("signatureHtml").show();
	}

	$("#selSignature").val( smsNo );

	// パラメータ設定
	var p = {"ajaxSelSignature":smsNo };
	// サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax( hmma_hmma016_hmma01606Page_ajaxSelectSignature, p, Kumu.Ajax.RESPONSE_TYPE_TEXT );

	$('#close').click();
}



/**
 * テンプレート選択画面オープン
 */
var retValTemplate;
function openSelTempWindow() {
	
	//他のモーダルの内容を破棄する。
	$("#sigRefModal").html("");
	$("#selAddressModal").html("");
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="960px" height="640px" src="../hmma016/hmma01620Pf.html" frameborder="0"/>';
	$("#mailTemplateModal").html( html );

	// モーダル設定
	$('#mailTemplateModal').lightbox_me({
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
function callBackMailTemplateModal(smsNo) {
	
	$("#doEmptySubmit").click();
}



/**
 * html挿入画像選択イベントハンドラ
 */
function selectedHtmlImgFileUpload() {
	document.getElementById( 'doAddAttachFileHtmlImg' ).click();
}

