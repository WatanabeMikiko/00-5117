var bgPicker;
var fontPicker;
var bdPicker;

/**
 * ready
 */
$(document).ready(function() {

	initView();

//	document.getElementById('empMaillinktextView').style.display = 'none';

});

/*
 * 初期表示
 */
initView = function() {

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
 	if (bgcolfield != null && bgcolfield != '') {
 		var red = bgcolfield.substring(0, 2);
 		var blue = bgcolfield.substring(2, 4);
 		var green = bgcolfield.substring(4, 6);
  	bgPicker.setValue([parseInt(red, 16), parseInt(blue, 16), parseInt(green, 16)], false);
  }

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
 	if (fontcolfield != null && fontcolfield != '') {
 		var red = fontcolfield.substring(0, 2);
 		var blue = fontcolfield.substring(2, 4);
 		var green = fontcolfield.substring(4, 6);
  	fontPicker.setValue([parseInt(red, 16), parseInt(blue, 16), parseInt(green, 16)], false);
  }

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
 	if (bdcolfield != null && bdcolfield != '') {
 		var red = bdcolfield.substring(0, 2);
 		var blue = bdcolfield.substring(2, 4);
 		var green = bdcolfield.substring(4, 6);
  	bdPicker.setValue([parseInt(red, 16), parseInt(blue, 16), parseInt(green, 16)], false);
  }

	//ライブプレビューの初期値設定
	prevRefresh();
	//HTMLコード初期値の設定
	chgHtmlcode();

};

// イベント処理を行う関数
var onBgRgbChange = function(o) {

  document.getElementById('bgcolfield').value = bgPicker.get("hex");
	prevRefresh();
	chgHtmlcode();
	clearHtmlCodeToTxt();
}

// イベント処理を行う関数
var onFontRgbChange = function(o) {

  document.getElementById('fontcolfield').value = fontPicker.get("hex");
	prevRefresh();
	chgHtmlcode();
	clearHtmlCodeToTxt();
}

// イベント処理を行う関数
var onBdRgbChange = function(o) {

  document.getElementById('bdcolfield').value = bdPicker.get("hex");
	prevRefresh();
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
	var frame = document.getElementById('livePreview');
	//メルマガ番号の取得
	var mgNo = document.getElementById('mgNoPd00460').value;
	//リンクカスタマイズカラーの取得
	var bgColor = document.getElementById('bgcolfield').value;
	var fontColor = document.getElementById('fontcolfield').value;
	var bdColor = document.getElementById('bdcolfield').value;
	//表示項目の取得
	var maddflg = document.getElementById('maddflg').checked;
	var nameflg = document.getElementById('nameflg').checked;
	var telflg = document.getElementById('telflg').checked;
	var mphoneflg = document.getElementById('mphoneflg').checked;
	var birthflg = document.getElementById('birthflg').checked;
	var sexflg = document.getElementById('sexflg').checked;
	var postflg = document.getElementById('postflg').checked;
	var addcdflg = document.getElementById('addcdflg').checked;
	var add1flg = document.getElementById('add1flg').checked;
	var add2flg = document.getElementById('add2flg').checked;
	var add3flg = document.getElementById('add3flg').checked;
	var jobflg = document.getElementById('jobflg').checked;
	var bikoflg = document.getElementById('bikoflg').checked;
	//表示制御項目の取得
	var mblinkflg = document.getElementById('mblinkflg').checked;
	//空メール
	var empMailflg = document.getElementById('empMailflg').checked;

	/*
	if (empMailflg == true) {
		document.getElementById('maddflg').checked = true;
		document.getElementById('maddflg').disabled = true;
	}	else {
		document.getElementById('maddflg').disabled = false;
	}
	*/

		document.getElementById('maddflg').checked = true;
		document.getElementById('maddflg').disabled = true;

	//リンク文字の初期値
	//エラーがあった場合は初期表示しない
	if (document.getElementById('errFlg').value == "false") {
    	if (document.getElementById('linktextstr').value.trim() == "") {
    		document.getElementById('linktextstr').value = "メルマガ登録はこちら";
    	}
    	if (document.getElementById('empMailReglinktextstr').value.trim() == "") {
    		document.getElementById('empMailReglinktextstr').value = "メルマガ登録はこちら";
    	}
    	if (document.getElementById('empMailQuitlinktextstr').value.trim() == "") {
    		document.getElementById('empMailQuitlinktextstr').value = "メルマガ解除はこちら";
    	}
    	document.getElementById('errFlg').value == "true"
	}

	var htmlPage = "";
	if (document.getElementById('mblinkflg').checked
		|| document.getElementById('empMailflg').checked) {
		htmlPage = "hmma00460IfMb";
		frame.width="250";
		frame.height="1350";
	} else {
		htmlPage = "hmma00460If";
		frame.width="600";
		frame.height="950";
	}

	//お知らせテキストの表示
	var announceText;
	if(document.getElementById('webifmflg').checked == true){
		document.getElementById("announceTextFrame").style.display = "";
		document.getElementById("announceTextPcLink").style.display = "none";
		document.getElementById("announceTextMoLink").style.display = "none";
		document.getElementById("announceTextEmpt").style.display = "none";
		announceText = document.getElementById("announceTextFrame").value;
	} else if(document.getElementById('weblinkflg').checked == true){
		document.getElementById("announceTextFrame").style.display = "none";
		document.getElementById("announceTextPcLink").style.display = "";
		document.getElementById("announceTextMoLink").style.display = "none";
		document.getElementById("announceTextEmpt").style.display = "none";
		announceText = document.getElementById("announceTextPcLink").value;
	} else if(document.getElementById('mblinkflg').checked == true){
		document.getElementById("announceTextFrame").style.display = "none";
		document.getElementById("announceTextPcLink").style.display = "none";
		document.getElementById("announceTextMoLink").style.display = "";
		document.getElementById("announceTextEmpt").style.display = "none";
		announceText = document.getElementById("announceTextMoLink").value;
	} else if(document.getElementById('empMailflg').checked == true){
		document.getElementById("announceTextFrame").style.display = "none";
		document.getElementById("announceTextPcLink").style.display = "none";
		document.getElementById("announceTextMoLink").style.display = "none";
		document.getElementById("announceTextEmpt").style.display = "";
		announceText = document.getElementById("announceTextEmpt").value;
	}
	announceText = announceText.replace(/\r\n/g, "<br />");
	announceText = announceText.replace(/(\n|\r)/g, "<br />");

	//備考の項目名
	var bikouItemName = document.getElementById("bikouItemName").value;

	if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) ){
		frame.src = './' + htmlPage + '.html?mgNo=' + mgNo
		+ '&bgColor=' + bgColor
		+ '&fontColor=' + fontColor
		+ '&bdColor=' + bdColor
		+ '&maddflg=' + maddflg
		+ '&nameflg=' + nameflg
		+ '&telflg=' + telflg
		+ '&mphoneflg=' + mphoneflg
		+ '&birthflg=' + birthflg
		+ '&sexflg=' + sexflg
		+ '&postflg=' + postflg
		+ '&addcdflg=' + addcdflg
		+ '&add1flg=' + add1flg
		+ '&add2flg=' + add2flg
		+ '&add3flg=' + add3flg
		+ '&jobflg=' + jobflg
		+ '&bikoflg=' + bikoflg
		+ '&mblinkflg=' + mblinkflg
		+ '&empMailflg=' + empMailflg
		+ '&bikouItemName=' + bikouItemName
		+ '&announceText=' + announceText;
	}

	//空メールで入力項目が設定されていない場合はライブビューを表示しない
	if(document.getElementById('empMailflg').checked == true){
		if (!nameflg && !telflg && !mphoneflg && !birthflg &&
				!sexflg && !addcdflg && !add1flg && !add2flg &&
				!add3flg && !jobflg && !bikoflg) {
			document.getElementById('liveViewDisable').style.display = "none";
			document.getElementById('customDisable').style.display = "none";
		}	else {
			document.getElementById('liveViewDisable').style.display = "";
			document.getElementById('customDisable').style.display = "";
		}
		/*
		document.getElementById('empMail').style.display = "";
		if (!document.getElementById('empMailPc').checked && !document.getElementById('empMailMb').checked) {
			document.getElementById('empMailPc').checked = true;
		}
		*/
	}	else {
			document.getElementById('liveViewDisable').style.display = "";
			document.getElementById('customDisable').style.display = "";
			//document.getElementById('empMail').style.display = "none";
	}

};
/**
 * HTMLコードの変更
 */
var chgHtmlcode = function(){

	//HTMLコードオブジェクトの取得
	var htmlCode = document.getElementById('htmlCode');
	//メルマガ番号の取得
	var mgNo = document.getElementById('mgNoPd00460').value;
	//リンクカスタマイズカラーの取得
	var bgColor = document.getElementById('bgcolfield').value;
	var fontColor = document.getElementById('fontcolfield').value;
	var bdColor = document.getElementById('bdcolfield').value;
	//表示項目の取得
	var itemCnt = 0;
	var maddflg = document.getElementById('maddflg').checked;
	if(true == maddflg){itemCnt++;}
	var nameflg = document.getElementById('nameflg').checked;
	if(true == nameflg){itemCnt++;}
	var telflg = document.getElementById('telflg').checked;
	if(true == telflg){itemCnt++;}
	var mphoneflg = document.getElementById('mphoneflg').checked;
	if(true == mphoneflg){itemCnt++;}
	var birthflg = document.getElementById('birthflg').checked;
	if(true == birthflg){itemCnt++;}
	var sexflg = document.getElementById('sexflg').checked;
	if(true == sexflg){itemCnt++;}
	var postflg = document.getElementById('postflg').checked;
	if(true == postflg){itemCnt++;}
	var addcdflg = document.getElementById('addcdflg').checked;
	if(true == addcdflg){itemCnt++;}
	var add1flg = document.getElementById('add1flg').checked;
	if(true == add1flg){itemCnt++;}
	var add2flg = document.getElementById('add2flg').checked;
	if(true == add2flg){itemCnt++;}
	var add3flg = document.getElementById('add3flg').checked;
	if(true == add3flg){itemCnt++;}
	var jobflg = document.getElementById('jobflg').checked;
	if(true == jobflg){itemCnt++;}
	var bikoflg = document.getElementById('bikoflg').checked;
	if(true == bikoflg){itemCnt = itemCnt + 3;}

	//高さの計算
	var height = 50 + 50 + (30 * itemCnt) + 50;	//[見出しの分] + [メッセージの分] + [入力項目の分] + [購読解除の分]

	//リンクタイプの取得：リンクタイプによってHTMLを変更
	var hmsvurl = "";		//サーバURLの取得（絶対パス）
	var startTag = "";		//開始タグ
	var endTag = "";			//終了タグ
	var htmlname = "";		//HTML名

	if(document.getElementById('webifmflg').checked == true){
		//WEB埋めこみ
		hmsvurl = document.getElementById('hmmaSvurl').value;
		startTag = '<iframe frameborder="0" width="100%" height="' + height + '" src="';
		endTag = '&newwindow=true"></iframe>';
		htmlname = 'https://hm01.power-k.jp/melmaga/reader_frame/pc/';
		document.getElementById('linktextView').style.display = 'none';
		document.getElementById('empMaillinktextView').style.display = 'none';
	}else if(document.getElementById('weblinkflg').checked == true){
		//WEBテキストリンク
		hmsvurl = document.getElementById('hmmaSvurl').value;
		startTag='<a href="';
		htmlname = 'https://hm01.power-k.jp/melmaga/reader_link/pc/';
		endTag = '&newwindow=true" target="_blank">' + document.getElementById('linktextstr').value + '</a>';	//リンクテキスト含む
		document.getElementById('linktextView').style.display = '';
		document.getElementById('empMaillinktextView').style.display = 'none';
	}else if(document.getElementById('mblinkflg').checked == true){
		//モバイルテキストリンク
		hmsvurl = document.getElementById('hmmbSvurl').value;
		startTag='<a href="';
		htmlname = 'https://hm01.power-k.jp/melmaga/reader_link/mobile/';
		endTag = '&newwindow=true">' + document.getElementById('linktextstr').value + '</a>';	//リンクテキスト含む
		document.getElementById('linktextView').style.display = '';
		document.getElementById('empMaillinktextView').style.display = 'none';
	}

	if( colorCheck(bgColor) && colorCheck(fontColor) && colorCheck(bdColor) && htmlCode != null){
		htmlCode.value =
			startTag
			//+ hmsvurl
			+ htmlname
			+ '?mgNo=' + mgNo
/* 2009/10/20 ikemoto URLを短くするため画面の項目は付けない
			+ '&bgColor=' + bgColor
			+ '&fontColor=' + fontColor
			+ '&bdColor=' + bdColor
			+ '&maddflg=' + maddflg
			+ '&nameflg=' + nameflg
			+ '&telflg=' + telflg
			+ '&mphoneflg=' + mphoneflg
			+ '&birthflg=' + birthflg
			+ '&sexflg=' + sexflg
			+ '&addcdflg=' + addcdflg
			+ '&add1flg=' + add1flg
			+ '&add2flg=' + add2flg
			+ '&add3flg=' + add3flg
			+ '&jobflg=' + jobflg
			+ '&bikoflg=' + bikoflg
*/
			+ endTag;
	}

	//空メールの場合はmailtoのリンクのみを表示
	if(document.getElementById('empMailflg').checked == true){
		document.getElementById('linktextView').style.display = 'none';
		document.getElementById('empMaillinktextView').style.display = '';

		var registMailAdd = document.getElementById('registMailAdd').value;
		var quitMailAdd = document.getElementById('quitMailAdd').value;
		var empMailReglinktextstr = document.getElementById('empMailReglinktextstr').value;
		var empMailQuitlinktextstr = document.getElementById('empMailQuitlinktextstr').value;
		var companyCd = document.getElementById('companyCd').value;

		htmlCode.value =
			"<a href='mailto:" + registMailAdd + "?subject=" + companyCd + "-" + mgNo + "'>" + empMailReglinktextstr + "</a>\n" +
			"<br/>\n" +
			"<br/>\n" +
			"<a href='mailto:" + quitMailAdd + "?subject=" + companyCd + "-" + mgNo + "'>" + empMailQuitlinktextstr + "</a>\n";

	}
};

/**
 * 対象メルマガ変更時処理
 */
/*
var chgMgProc = function(){

	//Ajaxレスポンス
	function hmma_hmma004_hmma00460Page_ajaxIsTargetKbnKokyaku(res){
		if(res == true){
			document.getElementById('maddflg').checked = false;
			document.getElementById('nameflg').checked = false;
			document.getElementById('telflg').checked = false;
			document.getElementById('mphoneflg').checked = false;
			document.getElementById('birthflg').checked = false;
			document.getElementById('sexflg').checked = false;
			document.getElementById('addcdflg').checked = false;
			document.getElementById('add1flg').checked = false;
			document.getElementById('add2flg').checked = false;
			document.getElementById('add3flg').checked = false;
			document.getElementById('jobflg').checked = false;
			document.getElementById('bikoflg').checked = false;
			document.getElementById('inputItemView').style.display = 'none';
		}else{
			document.getElementById('maddflg').checked = true;
			document.getElementById('inputItemView').style.display = '';
		}

		//ライブプレビューの設定
		prevRefresh();
		//HTMLコードの設定
		chgHtmlcode();
	}

	//パラメータ設定
  var p = {"chkMgNo":document.getElementById('mgNoPd00460').value};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma004_hmma00460Page_ajaxIsTargetKbnKokyaku, p);
}
*/

/**
 * HTMLコードをクリップボードにコピー
 */
var copyClipHtmlCd = function(){

	clipboardData.setData("Text", document.getElementById("htmlCodeTxt").value);
	return false;	//何もしない。
}


/**
 * htmlテキストの表示
 */
var htmlCodeToTxt = function(){

	//リンクテキストの必須チェック
	if(document.getElementById('weblinkflg').checked == true
			|| document.getElementById('mblinkflg').checked == true){
		if (document.getElementById('linktextstr').value.trim() == "") {
			alert("リンクテキストを入力してください。");
			document.getElementById('linktextstr').focus();
			return false;
		}
	}
	if(document.getElementById('empMailflg').checked == true){
		if (document.getElementById('empMailReglinktextstr').value.trim() == "") {
			alert("リンクテキストを入力してください。");
			document.getElementById('empMailReglinktextstr').focus();
			return false;
		}
		if (document.getElementById('empMailQuitlinktextstr').value.trim() == "") {
			alert("リンクテキストを入力してください。");
			document.getElementById('empMailQuitlinktextstr').focus();
			return false;
		}
	}


	//生成HTMLにリンク説明文の追加
	var hTxt = "";
	if(document.getElementById('weblinkflg').checked == true
			|| document.getElementById('mblinkflg').checked == true){
		hTxt = "こちらのリンクをクリックすると入力フォームが表示されます。<br/>\n";
	}
	if(document.getElementById('empMailflg').checked == true){
		hTxt = "こちらのリンクをクリックして空メールを送信してください。<br/>\n";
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

var confirm00460 = function(){

	var ret;
	if (document.getElementById("regMesFlg").value == "true") {
		ret = insertConfirm();
	} else {
		ret = updateConfirm();
	}

	//キャンセルの場合はメールアドレスを再度変更不可にする
	if (ret==false) {
		document.getElementById('maddflg').checked = true;
		document.getElementById('maddflg').disabled = true;
		return false;
	}

	return true;
}

///**
// * その他検索条件の表示切り換え
// */
//function dispDetail() {
//	if (document.getElementById("helpMessage").style.display == "none") {
//		document.getElementById("helpMessage").style.display = "";
//		document.getElementById("helpMessageOpen").value = true;
//	} else {
//		document.getElementById("helpMessage").style.display = "none";
//		document.getElementById("helpMessageOpen").value = false;
//	}
//}



/**
 * デザイン関連のJS
 * webifmflg
weblinkflg
mblinkflg
empMailflg
 */
function tabStay(tabName) {

	if(tabName == 'webifmflg')
	{
		document.getElementById('tab01').src = "../../../img/hmma004/tab_pc01_stay.png";
		document.getElementById('tab02').src = "../../../img/hmma004/tab_pc02_off.png";
		document.getElementById('tab03').src = "../../../img/hmma004/tab_mobile01_off.png";
		document.getElementById('tab04').src = "../../../img/hmma004/tab_mobile02_off.png";

	}
	if(tabName == 'weblinkflg')
	{
		document.getElementById('tab01').src = "../../../img/hmma004/tab_pc01_off.png";
		document.getElementById('tab02').src = "../../../img/hmma004/tab_pc02_stay.png";
		document.getElementById('tab03').src = "../../../img/hmma004/tab_mobile01_off.png";
		document.getElementById('tab04').src = "../../../img/hmma004/tab_mobile02_off.png";

	}
	if(tabName == 'mblinkflg')
	{
		document.getElementById('tab01').src = "../../../img/hmma004/tab_pc01_off.png";
		document.getElementById('tab02').src = "../../../img/hmma004/tab_pc02_off.png";
		document.getElementById('tab03').src = "../../../img/hmma004/tab_mobile01_stay.png";
		document.getElementById('tab04').src = "../../../img/hmma004/tab_mobile02_off.png";

	}
	if(tabName == 'empMailflg')
	{
		document.getElementById('tab01').src = "../../../img/hmma004/tab_pc01_off.png";
		document.getElementById('tab02').src = "../../../img/hmma004/tab_pc02_off.png";
		document.getElementById('tab03').src = "../../../img/hmma004/tab_mobile01_off.png";
		document.getElementById('tab04').src = "../../../img/hmma004/tab_mobile02_stay.png";

	}
}
