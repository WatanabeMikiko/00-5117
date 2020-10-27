
var bgPicker;
var fontPicker;
var bdPicker;

/**
 * ready
 */
$(document).ready(function() {
	initView();
});

/*
 * 初期表示
 */
initView = function() {

	var red, blue, green;

  //背景色のcolorpicker
  bgPicker = new YAHOO.widget.ColorPicker("bg_colorpicker", {
    showhsvcontrols: false,    // フォームの表示
    showhexcontrols: false,
    showcontrols: false,
    showhexsummary: false,
    showrgbcontrols: false,
    showwebsafe: false,
    images: {                 // 白丸とスライダーの画像
      PICKER_THUMB: "../../../js/yui/colorpicker/assets/picker_thumb.png",
      HUE_THUMB:    "../../../js/yui/colorpicker/assets/hue_thumb.png"
    },
    txt: {                    // テキスト部分の設定
      ILLEGAL_HEX: "正しい値を入力してください",
      SHOW_CONTROLS: "",
      HIDE_CONTROLS: "",
      CURRENT_COLOR: "設定された色: {rgb}",
      CLOSEST_WEBSAFE: "Web環境に適した色: {rgb} クリックで選択",
      R: "R",
      G: "G",
      B: "B",
      H: "H",
      S: "S",
      V: "V",
      HEX: "#",
      DEG: "\u00B0",
      PERCENT: "%"
    }
  });
  // 関数をイベントハンドラとして登録
  bgPicker.on("rgbChange", onBgRgbChange);
 	//保存された色を設定
 	var bgcolfield = document.getElementById('bgcolfield').value;

 	if (bgcolfield == null || bgcolfield == '') {
 		bgcolfield = "FFFFFF";
  }
	red = bgcolfield.substring(0, 2);
	blue = bgcolfield.substring(2, 4);
	green = bgcolfield.substring(4, 6);
	bgPicker.setValue([parseInt(red, 16), parseInt(blue, 16), parseInt(green, 16)], false);

  //フォント色のcolorpicker
  fontPicker = new YAHOO.widget.ColorPicker("font_colorpicker", {
    showhsvcontrols: false,    // フォームの表示
    showhexcontrols: false,
    showcontrols: false,
    showhexsummary: false,
    showrgbcontrols: false,
    showwebsafe: false,
    images: {                 // 白丸とスライダーの画像
      PICKER_THUMB: "../../../js/yui/colorpicker/assets/picker_thumb.png",
      HUE_THUMB:    "../../../js/yui/colorpicker/assets/hue_thumb.png"
    },
    txt: {                    // テキスト部分の設定
      ILLEGAL_HEX: "正しい値を入力してください",
      SHOW_CONTROLS: "",
      HIDE_CONTROLS: "",
      CURRENT_COLOR: "設定された色: {rgb}",
      CLOSEST_WEBSAFE: "Web環境に適した色: {rgb} クリックで選択",
      R: "R",
      G: "G",
      B: "B",
      H: "H",
      S: "S",
      V: "V",
      HEX: "#",
      DEG: "\u00B0",
      PERCENT: "%"
    }
  });
  // 関数をイベントハンドラとして登録
  fontPicker.on("rgbChange", onFontRgbChange);
 	//保存された色を設定
 	var fontcolfield = document.getElementById('fontcolfield').value;
 	if (fontcolfield == null || fontcolfield == '') {
 		fontcolfield = "000000";
  }
 	red = fontcolfield.substring(0, 2);
 	blue = fontcolfield.substring(2, 4);
 	green = fontcolfield.substring(4, 6);
  fontPicker.setValue([parseInt(red, 16), parseInt(blue, 16), parseInt(green, 16)], false);

  //ボーダー色のcolorpicker
  bdPicker = new YAHOO.widget.ColorPicker("bd_colorpicker", {
    showhsvcontrols: false,    // フォームの表示
    showhexcontrols: false,
    showcontrols: false,
    showhexsummary: false,
    showrgbcontrols: false,
    showwebsafe: false,
    images: {                 // 白丸とスライダーの画像
      PICKER_THUMB: "../../../js/yui/colorpicker/assets/picker_thumb.png",
      HUE_THUMB:    "../../../js/yui/colorpicker/assets/hue_thumb.png"
    },
    txt: {                    // テキスト部分の設定
      ILLEGAL_HEX: "正しい値を入力してください",
      SHOW_CONTROLS: "",
      HIDE_CONTROLS: "",
      CURRENT_COLOR: "設定された色: {rgb}",
      CLOSEST_WEBSAFE: "Web環境に適した色: {rgb} クリックで選択",
      R: "R",
      G: "G",
      B: "B",
      H: "H",
      S: "S",
      V: "V",
      HEX: "#",
      DEG: "\u00B0",
      PERCENT: "%"
    }
  });
  // 関数をイベントハンドラとして登録
  bdPicker.on("rgbChange", onBdRgbChange);
 	//保存された色を設定
 	var bdcolfield = document.getElementById('bdcolfield').value;
 	if (bdcolfield == null || bdcolfield == '') {
 		bdcolfield = "000000";
  }
	red = bdcolfield.substring(0, 2);
	blue = bdcolfield.substring(2, 4);
	green = bdcolfield.substring(4, 6);
	bdPicker.setValue([parseInt(red, 16), parseInt(blue, 16), parseInt(green, 16)], false);

  if (document.getElementById('linktext').value == "") {
  	document.getElementById('linktext').value = "アンケートはこちら";
  }

	//ライブプレビューの初期値設定
	prevRefresh();
	//HTMLコード初期値の設定
	chgHtmlcode();


};

// イベント処理を行う関数
var onBgRgbChange = function(o) {

  document.getElementById('bgcolfield').value = bgPicker.get("hex");
  document.getElementById('tablestyle').style.backgroundColor  = '#'+bgPicker.get("hex");
  document.getElementById('enqMobDisp').style.backgroundColor  = '#'+bgPicker.get("hex");

	//prevRefresh();
	chgHtmlcode();
	clearHtmlCodeToTxt();
}

// イベント処理を行う関数
var onFontRgbChange = function(o) {

  document.getElementById('fontcolfield').value = fontPicker.get("hex");
  document.getElementById('textfont').color  = '#'+fontPicker.get("hex");
  document.getElementById('textfontMob').color  = '#'+fontPicker.get("hex");

	//prevRefresh();
	chgHtmlcode();
	clearHtmlCodeToTxt();
}

// イベント処理を行う関数
var onBdRgbChange = function(o) {

  document.getElementById('bdcolfield').value = bdPicker.get("hex");
  document.getElementById('tablestyle').style.borderColor = '#'+bdPicker.get("hex");
  document.getElementById('enqMobDisp').style.borderColor = '#'+bdPicker.get("hex");
	//prevRefresh();
	chgHtmlcode();
	clearHtmlCodeToTxt();
}


/**
 * カラー項目の入力チェック
 */
var colorCheck = function(color){

	if( color.match(/^[\dA-Fa-f]{6}\s*$/) ){
		return true;
	}else{
		return false;
	}
}


/**
 * ライブプレビューの再描画
 */
var prevRefresh = function(){

	//ライブプレビューiframeの取得
	//var frame = document.getElementById('livePreview');
	//アンケート番号の取得
	//var enqNo = document.getElementById('enqNo4Param').value;
	//リンクカスタマイズカラーの取得
	var bgColor = document.getElementById('bgcolfield').value;
	var fontColor = document.getElementById('fontcolfield').value;
	var bdColor = document.getElementById('bdcolfield').value;

	//2010/06/14 ikemoto selectをcheckに変更
	//var selOpenTypeIdx = document.getElementById('enqOpenType').selectedIndex;
	//var selOpenType = document.getElementById("enqOpenType").options[selOpenTypeIdx].value;
	/*
	<option value="1">WEBフォーム埋め込み（iframe用）</option>
	<option value="3">テキストリンク（PCページ用）</option>
	<option value="4">テキストリンク（携帯ページ用）</option>
	<option value="2" selected="selected">メール送信</option>
	*/
	/*
	<option value="1" selected="selected">PC</option>
	<option value="2">モバイル</option>
	<option value="3">両方</option>
	*/

	var selSendClientIdx = document.getElementById('enqSendClient').selectedIndex;
	//メール送信以外ならば、送信対象クライアント、ビュー選択を初期化
	//if ("2" != selOpenType) {
	if(!document.getElementById('empMailflg').checked){
		selSendClientIdx = 0;
		document.getElementById("pcViewflg").checked = true;
		document.getElementById("mobileViewflg").checked = false;
	}

	//2010/06/15 ikemoto メール配信のクライアントは両方固定
	//var selSendClient = document.getElementById("enqSendClient").options[selSendClientIdx].value;
	var selSendClient = "3";

	// メール送信両方の処理
	//if( "3" == selSendClient && "2" == selOpenType){
	//2010/06/15 ikemoto メール送信は両方固定
	//if( "3" == selSendClient && document.getElementById('empMailflg').checked){
	if(document.getElementById('empMailflg').checked){
		//ビュー切替表示
		document.getElementById('isViewKbn').style.display = '';
		if(document.getElementById("mobileViewflg").checked != true ){
			//ビュー切替初期値（ＰＣ）セット
			document.getElementById("pcViewflg").checked == true
		}
	}else{
		//ビュー切替非表示
		document.getElementById('isViewKbn').style.display = 'none';
	}
/*

	// 携帯リンクorメール送信対象携帯orメール送信両方(モバイル切り替えチェック)
	if( "4" == selOpenType || "2" == selSendClient || document.getElementById("mobileViewflg").checked == true ) {
		if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){
			if( "2" != selOpenType ) {
				frame.src =
				'./hmma01320IfMb.html?'
				+ 'enqNo=' + enqNo
	//			+ '&secRepKey={repkey}'
				+ '&bgColor=' + bgColor
				+ '&fontColor=' + fontColor
				+ '&bdColor=' + bdColor;
				frame.width="250";
			} else {
				frame.src =
				'./hmma01320IfMb.html?'
				+ 'enqNo=' + enqNo
				+ '&secRepKey={repkey}'
				+ '&bgColor=' + bgColor
				+ '&fontColor=' + fontColor
				+ '&bdColor=' + bdColor;
				frame.width="250";
			}
		}

	}else{
		if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){

			if( "2" != selOpenType ) {
				frame.src =
				'./hmma01320If.html?'
				+ 'enqNo=' + enqNo
	//			+ '&secRepKey={repkey}'
				+ '&bgColor=' + bgColor
				+ '&fontColor=' + fontColor
				+ '&bdColor=' + bdColor;
				frame.width="700";
			} else {
				frame.src =
				'./hmma01320If.html?'
				+ 'enqNo=' + enqNo
				+ '&secRepKey={repkey}'
				+ '&bgColor=' + bgColor
				+ '&fontColor=' + fontColor
				+ '&bdColor=' + bdColor;
				frame.width="700";
			}
		}
	}
*/
};
/**
 * HTMLコードの変更
 */
var chgHtmlcode = function(){

	//HTMLコードオブジェクトの取得
	var htmlCode = document.getElementById('htmlCode');
	//アンケート番号の取得
	var enqNo = document.getElementById('enqNo4Param-30').value;
	//リンクカスタマイズカラーの取得
	var bgColor = document.getElementById('bgcolfield').value;
	var fontColor = document.getElementById('fontcolfield').value;
	var bdColor = document.getElementById('bdcolfield').value;
	//基本項目数の取得
	var itemCnt = document.getElementById('itemCnt').value;

	//リンクタイプの取得：リンクタイプによってHTMLを変更
	var hmsvurl;		//サーバURLの取得（絶対パス）
	var startTag;		//開始タグ
	var endTag;			//終了タグ
	var htmlname;		//HTML名

	//2010/06/14 ikemoto selectをcheckに変更
	//var selOpenTypeIdx = document.getElementById('enqOpenType').selectedIndex;
	//var selOpenType = document.getElementById("enqOpenType").options[selOpenTypeIdx].value;
	var selOpenType = document.getElementById("enqOpenType").value;

	// 埋め込み
	//if( "1" == selOpenType ) {
	if(document.getElementById('webifmflg').checked) {
		// WEB埋めこみ
		if( document.getElementById('hmmaSvurl').value == null
		|| document.getElementById('hmmaSvurl').value == 'null'
		|| document.getElementById('hmmaSvurl').value == '' ) {
			hmsvurl = "https://hm01.power-k.jp/";
		} else {
			hmsvurl = document.getElementById('hmmaSvurl').value;
		}
		startTag = '<iframe frameborder="0" width="100%" height="100%" src="';
		endTag = '&newwindow=true"></iframe>';
//		htmlname = 'hmma/hmma013/hmma01321.html';
		htmlname = 'enquete/form/';
		document.getElementById('linktextView').style.display = 'none';
		document.getElementById('isDisphtmlCode').style.display = '';

		//2010/03/29 ikemoto ウイザード化
		document.getElementById('enqPcDisp').style.display = '';
		document.getElementById('enqMobDisp').style.display = 'none';
	//}else if("3" == selOpenType ){
	}else if(document.getElementById('weblinkflg').checked){
		//WEBテキストリンク
		linkText = document.getElementById('linktext').value;
		if( document.getElementById('hmmaSvurl').value == null
		|| document.getElementById('hmmaSvurl').value == 'null'
		|| document.getElementById('hmmaSvurl').value == '' ) {
			hmsvurl = "https://hm01.power-k.jp/";
		} else {
			hmsvurl = document.getElementById('hmmaSvurl').value;
		}
		startTag='<a href="';
//		htmlname = 'hmma/hmma013/hmma01322.html';
		htmlname = 'enquete/link/';
		endTag = '&newwindow=true" target="_blank">' + linkText + '</a>';	//リンクテキスト含む
		document.getElementById('linktextView').style.display = '';
		if( null == linkText || '' == linkText ){
			//document.getElementById('isDisphtmlCode').style.display = 'none';
		}else{
			document.getElementById('isDisphtmlCode').style.display = '';
		}

		//2010/03/29 ikemoto ウイザード化
		document.getElementById('enqPcDisp').style.display = '';
		document.getElementById('enqMobDisp').style.display = 'none';
	//}else if("4" == selOpenType ){
	}else if(document.getElementById('mblinkflg').checked){
		//モバイルテキストリンク
		linkText = document.getElementById('linktext').value;
		if( document.getElementById('hmmbSvurl').value == null
		|| document.getElementById('hmmbSvurl').value == 'null'
		|| document.getElementById('hmmbSvurl').value == '' ) {
			hmsvurl = "https://hm01.power-k.jp/";
		} else {
			hmsvurl = document.getElementById('hmmbSvurl').value;
		}
		startTag='<a href="';
//		htmlname = 'hmmb/hmmb013/hmmb01323.html';
		htmlname = 'enquete/mobile/';
		endTag = '&newwindow=true">' + linkText + '</a>';	//リンクテキスト含む
		document.getElementById('linktextView').style.display = '';
		if( null == linkText || '' == linkText ){
			//document.getElementById('isDisphtmlCode').style.display = 'none';
		}else{
			document.getElementById('isDisphtmlCode').style.display = '';
		}

		//2010/03/29 ikemoto ウイザード化
		document.getElementById('enqPcDisp').style.display = 'none';
		document.getElementById('enqMobDisp').style.display = '';
	}
	//if( "2" != selOpenType ){
	if(!document.getElementById('empMailflg').checked){
		if( 'true' == document.getElementById( 'enqOpenEndFlg' ).value ){
			//公開終了
			document.getElementById('isDisphtmlCode').style.display = 'none';
		}
		document.getElementById('isDispSendClient').style.display = 'none';
		document.getElementById('isIframe').style.display = 'none';

			if(  colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){
			htmlCode.value =
				startTag
				+ hmsvurl
				+ htmlname
				+ '?enqNo=' + enqNo
//				+ '&secRepKey={repkey}'
				+ endTag;
			}

	}
	//2010/03/29 ikemoto ウイザード化
	document.getElementById('ansKeyDisp2').style.display = 'none';
	document.getElementById('ansKeyDisp2-2').style.display = 'none';

	// メール送信
	//if( "2" == selOpenType ) {
	if(document.getElementById('empMailflg').checked) {
    //2010/03/29 ikemoto ウイザード化
    document.getElementById('ansKeyDisp2').style.display = '';
    document.getElementById('ansKeyDisp2-2').style.display = '';

		//更新するボタンを非表示にする
		//document.getElementById('doInsertEnqFormLink').style.display = '';

		document.getElementById('isDisphtmlCode').style.display = 'none';
		//2010/06/15 ikemoto メール配信のクライアントは両方固定
		//document.getElementById('isDispSendClient').style.display = '';
		document.getElementById('enqSendClient').selectedIndex = 3;

		document.getElementById('isIframe').style.display = 'none';
		document.getElementById('linktextView').style.display = 'none';
		var enqSendedFlg = document.getElementById('enqSendedFlg').value;
		if( enqSendedFlg == "false" ) {
			document.getElementById('isNotExistSenq').style.display = '';
			document.getElementById('isExistSenq').style.display = 'none';
		} else {
			document.getElementById('isNotExistSenq').style.display = 'none';
			document.getElementById('isExistSenq').style.display = '';
		}

		var selSendClientIdx = document.getElementById('enqSendClient').selectedIndex;
		//2010/06/15 ikemoto メール配信のクライアントは両方固定
		//var selSendClient = document.getElementById("enqSendClient").options[selSendClientIdx].value;
		var selSendClient = "3";

		// PC
		if( "1" == selSendClient ) {
			if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){
				if( document.getElementById('hmmaSvurl').value == null
				|| document.getElementById('hmmaSvurl').value == 'null'
				|| document.getElementById('hmmaSvurl').value == '' ) {
					hmsvurl = "https://hm01.power-k.jp/";
				} else {
					hmsvurl = document.getElementById('hmmaSvurl').value;
				}
				htmlCode.value =
					hmsvurl
//					+ 'hmma/hmma013/hmma01321.html'
					+ 'enquete/form/'
					+ '?enqNo=' + enqNo
					+ '&secRepKey={repkey}'
					+ ' （PC用）';
			}

    	//2010/03/29 ikemoto ウイザード化
    	document.getElementById('enqPcDisp').style.display = '';
    	document.getElementById('enqMobDisp').style.display = 'none';
		// モバイル
		} else if( "2" == selSendClient ) {
			if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){
				if( document.getElementById('hmmbSvurl').value == null
				|| document.getElementById('hmmbSvurl').value == 'null'
				|| document.getElementById('hmmbSvurl').value == '' ) {
					hmsvurl = "https://hm01.power-k.jp/";
				} else {
					hmsvurl = document.getElementById('hmmbSvurl').value;
				}
				htmlCode.value =
					hmsvurl
//					+ 'hmmb/hmmb013/hmmb01323.html'
					+ 'enquete/mobile/'
					+ '?enqNo=' + enqNo
					+ '&secRepKey={repkey}'
					+ ' （モバイル用）';
			}

    	//2010/03/29 ikemoto ウイザード化
    	document.getElementById('enqPcDisp').style.display = 'none';
    	document.getElementById('enqMobDisp').style.display = '';
		// 両方
		} else if( "3" == selSendClient ) {
			if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){
				var hmmasvurl;
				var hmmbsvurl;
				if( document.getElementById('hmmaSvurl').value == null
				|| document.getElementById('hmmaSvurl').value == 'null'
				|| document.getElementById('hmmaSvurl').value == '' ) {
					hmmasvurl = "https://hm01.power-k.jp/";
				} else {
					hmmasvurl = document.getElementById('hmmaSvurl').value;
				}
				if( document.getElementById('hmmbSvurl').value == null
				|| document.getElementById('hmmbSvurl').value == 'null'
				|| document.getElementById('hmmbSvurl').value == '' ) {
					hmmbsvurl = "https://hm01.power-k.jp/";
				} else {
					hmmbsvurl = document.getElementById('hmmbSvurl').value;
				}
				htmlCode.value =
					hmmasvurl
//					+ 'hmma/hmma013/hmma01321.html'
					+ 'enquete/form/'
					+ '?enqNo=' + enqNo
					+ '&secRepKey={repkey}'
					+ ' （PC用）'
					+ '\n\n'
					+ hmmbsvurl
//					+ 'hmmb/hmmb013/hmmb01323.html'
					+ 'enquete/mobile/'
					+ '?enqNo=' + enqNo
					+ '&secRepKey={repkey}'
					+ ' （モバイル用）';
			}

      //2010/03/29 ikemoto ウイザード化
      if (document.getElementById('mobileViewflg').checked) {
          document.getElementById('enqPcDisp').style.display = 'none';
          document.getElementById('enqMobDisp').style.display = '';
      } else {
          document.getElementById('enqPcDisp').style.display = '';
          document.getElementById('enqMobDisp').style.display = 'none';
      }
		}

	} else {

		//更新するボタンを表示にする
		document.getElementById('doUpdateEnqFormLink').style.display = '';
	}

};

/**
 * HTMLコードをクリップボードにコピー
 */
var copyClipHtmlCd = function(){

	clipboardData.setData("Text", document.getElementById("htmlCode").value);
	return false;	//何もしない。
}

/**
 * htmlテキストの表示
 */
var htmlCodeToTxt = function(){

	//2010/06/14 ikemoto selectをcheckに変更
	//var selOpenTypeIdx = document.getElementById('enqOpenType').selectedIndex;
	//var selOpenType = document.getElementById("enqOpenType").options[selOpenTypeIdx].value;
	var selOpenType = document.getElementById("enqOpenType").value;

	var hTxt = "";

	//リンクの場合はリンクテキスト入力必須
	if("3" == selOpenType || "4" == selOpenType){
		if (document.getElementById('linktext').value.trim() == "") {
			alert("リンクテキストを入力してください。");
			document.getElementById('linktext').focus();
			return false;
		}
		//生成HTMLにリンク説明文の追加
		hTxt = "こちらのリンクをクリックするとアンケートフォームが表示されます。<br/>\n";
	}

	document.getElementById("htmlCodeTxt").value = hTxt + document.getElementById("htmlCode").value;
	return false;	//何もしない。
}

/**
 * htmlテキストの表示
 */
var clearHtmlCodeToTxt = function(){
	document.getElementById("htmlCodeTxt").value = "";
}

/**
 * その他検索条件の表示切り換え
 */
function dispDetail() {
	if (document.getElementById("helpMessage").style.display == "none") {
		document.getElementById("helpMessage").style.display = "";
		//document.getElementById("helpMessageOpen").value = true;
	} else {
		document.getElementById("helpMessage").style.display = "none";
		//document.getElementById("helpMessageOpen").value = false;
	}
}
