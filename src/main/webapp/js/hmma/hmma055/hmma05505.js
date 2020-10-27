/**
 *
 */
$(document).ready(
		function (){
			$("#bccRow").attr("style","display:none");
			// ボタン表示(クラス指定)
			if($("#bodyTypePara").val()=="1"){

				$("#bodyTxt").addClass("btn_open btn_open6Stay fleft");
				$("#bodyHtml").addClass("btn_open btn_open6 fleft");
			}else{
				$("#bodyTxt").addClass("btn_open btn_open6 fleft");
				$("#bodyHtml").addClass("btn_open btn_open6Stay fleft");

			}
			// 前のページから値取得
			var rop = $("#newWinPara").val();
			var posAdd = $("#goToAddress").val();
			var mlName = $("#mailListName").val();
			var date = $("#postingDate").val();

			date = date.slice(0,date.indexOf("月")).replace("年","/");
			if(date != null){
				$("#year").val(date.split("/")[0]);
				$("#month").val(date.split("/")[1]);

			}

			$("#mailListName").val(mlName);
			$("#mailSenderAdd").html(posAdd);
			$("#mailSenderAddPara").val(posAdd);

			var view = $("#previousViewId").val();
			// 返信
			if(rop == "res" && (view.indexOf("a05504") > -1 || view.indexOf("a05505") > -1 || view =="" )){
				// 前のページから値取得
				var sub = $("#subjectDisp").val();
				var body = $("#body").val();
				var reply = $("#inReplyTo").val();
				// 代入
				$("#inReplyTo").val(reply);
				$("#sendSubject").val("Re:"+sub);
				$("#smdBodyText").val(originalMessage(body) + tagNone(body));
				$("#smdBodyHtml").val(originalMessage(body).replace(/\n/g,"<br/>") + htmlBody(body));
			}else
			// 新規
			if(rop == "pos" && view.indexOf("a05504") > -1 ){
				// 代入
				$("#sendSubject").val("");
				$("#smdBodyText").val("");
				$("#smdBodyHtml").val("");

			}else{
				// <pre>タグを外して代入
				$("#smdBodyText").val( $("#smdBodyText").val().replace("<pre>","").replace("</pre>","") );
				$("#smdBodyHtml").val( $("#smdBodyHtml").val().replace(/\n/g,"<br/>"));
			}
			// 初期表示
			if($("#bodyTypePara").val() == "" || $("#bodyTypePara").val() == "1"){
				$("#smdBodyTextDisp").css("display","inline");
				$("#smdBodyHtmlDisp").css("display","none");
			}else{
				$("#smdBodyTextDisp").css("display","none");
				$("#smdBodyHtmlDisp").css("display","inline");
			}

		}
);

/**
 * 返信用（ＴＥＸＴ形式）に本文を変換する
 *
 */
function tagNone(body){

	var d = body.replace(/&gt;/g,">").replace(/&lt;/g,"<").split("\n");
	// 戻り値用
	var res = "";
	for(var cnt = 0;cnt < d.length;cnt++){

		if(d[cnt].toLowerCase().indexOf("<pre>") > -1){
			// 本文最初
			res += "\n > " + d[cnt].slice(d[cnt].toLowerCase().indexOf("<pre>")+5).replace(/ >/,">") + "\n";
		}else if(d[cnt].toLowerCase().indexOf("<a") > -1){
			// 本文中(aタグあり)
			d[cnt] = d[cnt].replace(/<\/i>/g,"").replace(/<i>/g,"").replace(/<\/I>/g,"").replace(/<I>/g,"")

			var r;
			if(d[cnt].toLowerCase().indexOf("<a") != 0){
				r = " >" + d[cnt].slice(0,d[cnt].toLowerCase().indexOf("<a")).replace(/  >/,">") ;
			}else{
				r = d[cnt].slice(0,d[cnt].toLowerCase().indexOf("<a")) ;
			}
			// IE
			var e = d[cnt].slice(d[cnt].toLowerCase().indexOf("k>") + 2,d[cnt].toLowerCase().indexOf("</a"));
			// IE以外？
			if(e.toLowerCase().indexOf("<a")>-1){
				e = d[cnt].slice(d[cnt].toLowerCase().indexOf("k\">") + 3,d[cnt].toLowerCase().indexOf("</a"));
			}
			if(e.toLowerCase().indexOf("<a")>-1){
				e = d[cnt].slice(d[cnt].toLowerCase().indexOf("k\'>") + 3,d[cnt].toLowerCase().indexOf("</a"));
			}
			var s = d[cnt].slice(d[cnt].toLowerCase().indexOf("/a>") + 3) +"\n"

			res +=  r + e +  d[cnt].slice(d[cnt].toLowerCase().indexOf("/a>")+3).replace(/&amp;gt;/g,">") +"\n" ;
		}else if(d[cnt].toLowerCase().indexOf("</pre>") > -1){
			// 本文最後
			res += " >" + d[cnt].slice(0 ,d[cnt].toLowerCase().indexOf("</pre>")).replace(/ >/,">").replace(/&amp;gt;/g,">") + "\n";

		}else{
			// 本文中(aタグなし)
			res += " >" + d[cnt].replace(/&amp;gt;/g,">").replace(/  >/,">") + "\n";
		}
	}
	res = res.replace(/<I>/g ,"").replace(/<\/I>/g ,"").replace(/<i>/g ,"").replace(/<\/i>/g ,"").replace(/&gt;/g ,">").replace(/ &lt;/g ,"<").replace(/> >/g,">>");
	return res;
}

/**
 * 返信処理時のオリジナルメッセージ情報の表示
 */
function originalMessage(body){
	var res = "\n----- Original Message ----- \n";
	var from = window.opener.$("#contributor").text();

	from = from.replace("<","\"<");

	res +="From: \"" + from + "\n";

	res +="Date: " + window.opener.$("#datePara").val() + "\n";

	res +="Subject: " + window.opener.$("#subjectDisp").text() + "\n";

	return res;
}



/**
 * テキストの初期化
 * テキストエリアをＨＴＭＬ形式に変換
 */
var initTextArea = function() {

		//テキストエディタの生成
    tinyMCE.init(
    	{
    		plugins : "emoji",
        theme : "advanced",
        mode : "exact",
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

}

function setRichText() {

//	//テキスト
//	if( document.getElementById("smdTxtFormat").value == 1 ) {
//
//		document.getElementById("smdText").value = document.getElementById("smdBodyText").value;
//
//	//HTML
//	} else {
//
//    document.getElementById('attachFileHtmlImg').focus();
//    tinyMCE.triggerSave();
//		document.getElementById("smdText").value = document.getElementById("smdBodyHtml").value;
//	}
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
 * 返信用（ＨＴＭＬ形式）に本文を変換する
 * shimajiri
 */
function htmlBody(body){

	var bo = body.replace(/&gt;/g,">").replace(/&lt;/g,"<").split("\n");
	var res = "<br/>";
	for(var cnt = 0;cnt < bo.length;cnt++){
		res += " >" + bo[cnt].replace(/ &amp;gt;/g,">").replace("<pre>","").replace("</pre>","").replace("<PRE>","").replace("</PRE>","") + "<br/>";
	}
	res = res.replace(/<I>/g,"").replace(/<\/I>/g,"").replace(/<i>/g,"").replace(/<\/i>/g,"").replace(/> > >/g,"> >>");
	return res;
}

/**
 * html挿入画像選択イベントハンドラ
 * shimajiri
 */
function selectedHtmlImgFileUpload() {
	document.getElementById( 'doAddAttachFileHtmlImg' ).click();
}

/**
 * 送信形式選択(入力変更)
 * shimajiri
 */
function changeInputBox(arg){

	if(arg == "1"){
		$("#bodyTypePara").val("1");
		$("#smdBodyTextDisp").attr("style","");
		$("#smdBodyHtmlDisp").attr("style","display:none");

		$("#bodyTxt").removeClass("btn_open btn_open6 fleft");
		$("#bodyHtml").removeClass("btn_open btn_open6Stay fleft");

		$("#bodyTxt").addClass("btn_open btn_open6Stay fleft");
		$("#bodyHtml").addClass("btn_open btn_open6 fleft");
	}else{
		$("#bodyTypePara").val("2");
		$("#smdBodyTextDisp").attr("style","display:none");
		$("#smdBodyHtmlDisp").attr("style","");

		$("#bodyTxt").removeClass("btn_open btn_open6Stay fleft");
		$("#bodyHtml").removeClass("btn_open btn_open6 fleft");

		$("#bodyTxt").addClass("btn_open btn_open6 fleft");
		$("#bodyHtml").addClass("btn_open btn_open6Stay fleft");
	}

}

/**
 * キャンセル時イベント
 */
function cancelEvent(){
	$("#mailSenderAdd").val(null);
	$("#carbonCopyAdd").val(null);
	$("#brankCarbonCopyAdd").val(null);
	$("#sendSubject").val(null);
	$("#smdBodyText").val(null);
	$("#smdBodyHtml").val(null);
	window.close();
}


function changeDisplayStatus(){
	$("#bccRow").attr("style","");
	$("#addBcc").attr("style","display:none");
}
