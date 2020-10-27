/**
 *	印刷の種類１に対する印刷の種類２リストの作成
 */
var pRegType2List = function() {
	//Ajaxレスポンス
	function hmma_hmma008_hmma00800Page_ajaxpRegType2List(res){
    var select = document.getElementById("pRegType2Items");
    var listcnt = select.length;
    for(var i = listcnt - 1; i >= 0; i--){
    	select.options[i] = null;
    }
    var rescnt = res.length;
    for(var i = 0; i < rescnt; i++){
    	select.options[i] = new Option(res[i].label,res[i].value)
    }
	}

	//パラメータ設定
	var pRegType1Index = document.getElementById("pRegType1Items").selectedIndex;
	var pRegType1Cd = document.getElementById("pRegType1Items").options[pRegType1Index].value;
  var p = {"pRegType1":pRegType1Cd };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma008_hmma00800Page_ajaxpRegType2List, p);

	//用紙入力不可項目の設定
	setPaperDisable();
}

/*
 * ウインドウオンロード
 */
onload00800 = function() {


	//ウインドウコール関数を呼び出す。
	callWindow();

	//Disable状態の復元
//	if(true == document.getElementById("mgTargetKbn1").checked){
//		mgtk1Disable(false);
//		mgtk2Disable(true);
//	}else if(true == document.getElementById("mgTargetKbn2").checked){
//		mgtk1Disable(true);
//		mgtk2Disable(false);
//	}else if(true == document.getElementById("mgTargetKbn3").checked){
//		mgtk1Disable(true);
//		mgtk2Disable(true);
//	}

	//用紙入力不可項目の設定
	setPaperDisable();
};

/**
 *
 */
function callWindow() {
	if( document.getElementById("windowCtrl").value == "EXCEPTION_WINDOW" ) {
		new LITBox('./hmma00850Pf.html', {type:'window', width:1000, height:780, overlay:false});
	}else if( document.getElementById("windowCtrl").value == "INDIVIDUAL_WINDOW" ){
		new LITBox('./hmma00851Pf.html', {type:'window', width:1000, height:780, overlay:false});
	}

	//制御変数を初期化
	document.getElementById("windowCtrl").value = null;

}

/*
 * 「顧客登録者に配信する」をクリック時の画面制御
 */
var mgtk1Click = function() {

	mgtk1Disable(false);
	mgtk2Disable(true);
}

/*
 * 「顧客登録者から個別指定して配信する」をクリック時の画面制御
 */
var mgtk2Click = function() {

	mgtk1Disable(true);
	mgtk2Disable(false);
}

/*
 * 「購読登録フォームからの登録者のみに配信する」をクリック時の画面制御
 */
var mgtk3Click = function() {

	mgtk1Disable(true);
	mgtk2Disable(true);
}

/*
 * 「顧客登録者に配信する」の関連項目のdisable制御
 */
var mgtk1Disable = function(val){

	document.getElementById("schAndor1").disabled = val;
	document.getElementById("schAndor2").disabled = val;
	document.getElementById("schKyaKeyWord").disabled = val;
	document.getElementById("mgTargetKokbn").disabled = val;
	//document.getElementById("mgTargetTadd").disabled = val;
	document.getElementById("mgTargetSex").disabled = val;
	document.getElementById("mgTargetArea").disabled = val;
	document.getElementById("mgTargetJob").disabled = val;
	document.getElementById("mgTargetGene").disabled = val;
	document.getElementById("kyaKanriGrpCd").disabled = val;
	document.getElementById("doExceptionWindow").disabled = val;

}

/*
 * 「顧客登録者から個別指定して配信する」の関連項目のdisable制御
 */
var mgtk2Disable = function(val){

	document.getElementById("doIndividualWindow").disabled = val;

}

/*
 * 用紙サイズの設定
 */
var setPaperSize = function(){
		//ユーザ定義用紙ならば処理しない
    var pRegType1Cd = document.getElementById("pRegType1").value;
		if (pRegType1Cd == "user_paper") {
			return;
		}
		//印刷の種類２を取得
    var pRegType2Cd = document.getElementById("pRegType2").value;
    //1;最小サイズ 090 × 140
    if (pRegType2Cd == "dm1") {
        document.getElementById("putFormY").value = 140;
        document.getElementById("putFormX").value = 90;
    //2;官製はがき 100 × 148
    } else if (pRegType2Cd == "dm2") {
        document.getElementById("putFormY").value = 148;
        document.getElementById("putFormX").value = 100;
    //3;最大サイズ 107 × 154
    } else if (pRegType2Cd == "dm3") {
        document.getElementById("putFormY").value = 154;
        document.getElementById("putFormX").value = 107;
    //4;長刑３号 120 × 235
    } else if (pRegType2Cd == "dm4") {
        document.getElementById("putFormY").value = 235;
        document.getElementById("putFormX").value = 120;
    //5;長刑４号 090 × 205
    } else if (pRegType2Cd == "dm5") {
        document.getElementById("putFormY").value = 205;
        document.getElementById("putFormX").value = 90;
    //6;角刑８号 119 × 197
    } else if (pRegType2Cd == "dm6") {
        document.getElementById("putFormY").value = 197;
        document.getElementById("putFormX").value = 119;
    //7;洋刑３号 098 × 148
    } else if (pRegType2Cd == "dm7") {
        document.getElementById("putFormY").value = 148;
        document.getElementById("putFormX").value = 98;
    //8;洋刑４号 105 × 235
    } else if (pRegType2Cd == "dm8") {
        document.getElementById("putFormY").value = 235;
        document.getElementById("putFormX").value = 105;
    //9;洋刑５号 095 × 217
    } else if (pRegType2Cd == "dm9") {
        document.getElementById("putFormY").value = 217;
        document.getElementById("putFormX").value = 95;
    //10;洋刑６号 098 × 190
    } else if (pRegType2Cd == "dm10") {
        document.getElementById("putFormY").value = 190;
        document.getElementById("putFormX").value = 98;
    //11;A４ １０面
//    } else if (pRegType2Cd == "dm11") {
//        document.getElementById("putFormY").value = 84;
//        document.getElementById("putFormX").value = 51;
    //12;A４ １２面
//    } else if (pRegType2Cd == "dm12") {
//        document.getElementById("putFormY").value = 84;
//        document.getElementById("putFormX").value = 42;
    }

		//印刷の種類２を取得

	  if (pRegType1Cd == "3") {
	  	var pdmLblCount = "";
	  	if (document.getElementById("dmLblCount") != null) {
	  		pdmLblCount = document.getElementById("dmLblCount").value;
	  	}
	  	var hidariAdjust = 0;
	  	if(document.getElementById("hidariAdjust") != null){
	  		hidariAdjust = document.getElementById("hidariAdjust").value;
	  	}
	  	var migiAdjust = 0;
	  	if(document.getElementById("migiAdjust") != null){
	  		migiAdjust = document.getElementById("migiAdjust").value;
	  	}
	  	var ueAdjust = 0;
	  	if(document.getElementById("ueAdjust") != null){
	  		ueAdjust = document.getElementById("ueAdjust").value;
	  	}
	  	var shitaAdjust = 0;
	  	if(document.getElementById("shitaAdjust") != null){
	  		shitaAdjust = document.getElementById("shitaAdjust").value;
	  	}
	  	document.getElementById("putFormY").value = (document.getElementById("sheYoko").value - hidariAdjust - migiAdjust);
	  	document.getElementById("putFormX").value = (document.getElementById("sheTate").value - ueAdjust - shitaAdjust);
    }
}


/*
 * 用紙表面入力不可項目の設定
 */
var setPaperDisable = function(){

	var pRegType1Index = document.getElementById("pRegType1Items").selectedIndex;
	var pRegType1Cd = document.getElementById("pRegType1Items").options[pRegType1Index].value;

	var strConvert = "";
	if (document.getElementById("hmma00800Form") != null) {
		strConvert = "includeChildBody:hmma00800Form:";
	} else if (document.getElementById("hmma00803Form") != null) {
		strConvert = "includeChildBody:hmma00803Form:";
	}

	setRadioDisable(strConvert + "putPrintDest", false);
	setRadioDisable(strConvert + "putPrintDest", false);
	setRadioDisable(strConvert + "putTextDest", false);
	setRadioDisable(strConvert + "putAddWaku", false);
	setRadioDisable(strConvert + "putPostCardStr", false);
	setRadioDisable(strConvert + "putPostSp", false);

	//印刷の種類①が宛先シール
	if (pRegType1Cd == "3") {
      //印刷向き横
			setRadioValue(strConvert + "putPrintDest", "false");
			setRadioDisable(strConvert + "putPrintDest", true);
      //テキスト向き横
			setRadioValue(strConvert + "putTextDest", "false");
			setRadioDisable(strConvert + "putTextDest", true);
      //郵便番号枠無し
			//setRadioValue("putAddWaku", "false");
			setRadioValue(strConvert + "putAddWaku", "2");
			setRadioDisable(strConvert + "putAddWaku", true);
      //ポストカード上部記載文字無し
			setRadioValue(strConvert + "putPostCardStr", "2");
			setRadioDisable(strConvert + "putPostCardStr", true);
      //切手スペース無し
			setRadioValue(strConvert + "putPostSp", "true");
			setRadioDisable(strConvert + "putPostSp", true);
			//表面ならば入力不可
			if (document.getElementById("hmma00803Form") == null) {
    			//差出人
    			document.getElementById("pDmSender").disabled = true;
			//裏面ならば入力可
			} else {
    			//差出人
    			document.getElementById("pDmSender").disabled = false;
			}
	//ユーザ定義用紙
	} else if (pRegType1Cd == "user_paper") {
      //印刷向き横
			setRadioDisable(strConvert + "putPrintDest", true);
      //テキスト向き横
			setRadioDisable(strConvert + "putTextDest", true);
      //郵便番号枠無し
			setRadioDisable(strConvert + "putAddWaku", true);
      //ポストカード上部記載文字無し
			setRadioDisable(strConvert + "putPostCardStr", true);
      //切手スペース無し
			setRadioDisable(strConvert + "putPostSp", true);
			//差出人
			document.getElementById("pDmSender").disabled = false;
	// 封筒
	} else if(pRegType1Cd == "2"){
		//ポストカード上部記載文字無し
		setRadioDisable(strConvert + "putPostCardStr", true);
        //印刷向き縦
		setRadioValue(strConvert + "putPrintDest", "true");
		//テキスト向き縦
		setRadioValue(strConvert + "putTextDest", "true");
		//郵便番号枠あり
		setRadioValue(strConvert + "putAddWaku", "0");
		//ポストカード上部記載文字
		setRadioValue(strConvert + "putPostCardStr", "0");
		//切手スペース無し
		setRadioValue(strConvert + "putPostSp", "true");
	} else {
      //印刷向き横
			setRadioDisable(strConvert + "putPrintDest", false);
      //テキスト向き横
			setRadioDisable(strConvert + "putTextDest", false);
      //郵便番号枠無し
			//setRadioValue(strConvert + "putAddWaku", "0");
			setRadioDisable(strConvert + "putAddWaku", false);
      //ポストカード上部記載文字無し
			if (getRadioValue(strConvert + "putPostCardStr") == '') {
				setRadioValue(strConvert + "putPostCardStr", "0");
			}
			setRadioDisable(strConvert + "putPostCardStr", false);
      //切手スペース無し
			setRadioDisable(strConvert + "putPostSp", false);
			//差出人
			document.getElementById("pDmSender").disabled = false;

			//2010/08/05 ikemoto ラジオが空ならば再設定
			if (getRadioValue(strConvert + "putPrintDest") == '') {
          //印刷向き縦
    			setRadioValue(strConvert + "putPrintDest", "true");
          //テキスト向き縦
    			setRadioValue(strConvert + "putTextDest", "true");
          //郵便番号枠あり
    			//setRadioValue("putAddWaku", "false");
    			setRadioValue(strConvert + "putAddWaku", "0");
          //ポストカード上部記載文字
    			setRadioValue(strConvert + "putPostCardStr", "0");
          //切手スペース無し
    			setRadioValue(strConvert + "putPostSp", "true");
			}
	}
}

var setPdfToImageNext = function() {
	document.getElementById("pdfToImageInfo").style.display ="";
	document.getElementById("displayIndex").style.display ="none";
	document.getElementById("doPrevImageLink").disabled = true;
	document.getElementById("doNextImageLink").disabled = true;
	document.getElementById("doOperationOpenSelTempWindowLink").disabled = true;
	document.getElementById("doNextImage").click();
}

var setPdfToImagePrev = function() {
	document.getElementById("pdfToImageInfo").style.display ="";
	document.getElementById("displayIndex").style.display ="none";
	document.getElementById("doPrevImageLink").disabled = true;
	document.getElementById("doNextImageLink").disabled = true;
	document.getElementById("doOperationOpenSelTempWindowLink").disabled = true;
	document.getElementById("doPrevImage").click();
}

var setRenderStyle = function(btnId, idx) {
	document.getElementById("intIndex").value =idx;
	document.getElementById("pdfToImageInfo").style.display ="";
	document.getElementById("displayIndex").style.display ="none";
	document.getElementById("doPrevImageLink").disabled = true;
	document.getElementById("doNextImageLink").disabled = true;
	document.getElementById("doOperationOpenSelTempWindowLink").disabled = true;
	document.getElementById( btnId ).click();
}


var retValTemplate;
function openSelTempWindow() {

	setPaperSize();
	setPrintForm(true);
//	if (document.getElementById("openSelTempWindowFlg").value == 'true') {
//		document.getElementById("selTemp").click();
//		document.getElementById("submit").click();
//	}
	document.getElementById("openSelTempWindowFlg").value = false;
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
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

//ページ遷移
function movePage008( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;

	document.getElementById(btnId).click();
}

// タブ間遷移時のワーニングメッセージ
function warningDialog( topFlg ){

	if (topFlg == false) {
		return confirm('『カンタン宛名』での作業中の内容がクリアされますが移動しますか？');
	}
	if ((document.getElementById("pan2Flg") != null && document.getElementById("pan2Flg").value == "true")
			|| (document.getElementById("pan3Flg") != null && document.getElementById("pan3Flg").value == "true")){
		return confirm('『カンタン宛名』での作業中の内容がクリアされますが移動しますか？');
	}
	return true;
}

/*
 * フォント設定範囲「全体｣チェック時の画面制御
 */
function setFontAll() {

	// 改行制御領域の制御
	$('.textAreaNewLine').attr("disabled", "disabled");
	$('.textAreaNewLine').css("resize", "none");

	// スピンボタンの制御
	$(function() {$('.fontSize').spinner("disable");});
}

/*
 * フォント設定範囲「個別｣チェック時の画面制御
 */
function setFontOne() {

	// 改行制御領域の制御
	$('.textAreaNewLine').removeAttr("disabled");
	$('.textAreaNewLine').css("resize", "both");
	// スピンボタンの制御
	$(function() {$('.fontSize').spinner("enable");});
}

/*
 * フォント範囲設定の初期化
 */
function setFontSetting() {

	// フォント設定範囲のラジオボタン選択値を取得
	var fontSettingScope;
	// 表面デザイン編集画面
	if (document.getElementById("hmma00802Form") != null) {
		fontSettingScope = getRadioValue("includeChildBody:hmma00802Form:fontSettingScope");
	// 裏面デザイン編集画面
	} else if (document.getElementById("hmma00804Form") != null) {
		fontSettingScope = getRadioValue("includeChildBody:hmma00804Form:fontSettingScope");
	}

	// 個別の場合
	if (fontSettingScope == "1") {
		setFontOne();
	// 全体の場合
	} else {
		setFontAll();
	}
}

/*
 * 数値、Enterキー、Tabキー、Deleteキー、左右キーのみ許可する。
 */
function numOnly() {

	// キーイベントを取得
	var code = event.keyCode;
	if((code >= 96 && code <= 105)
			|| (code >= 48 && code <= 57)
			|| code == 13
			|| code == 9
			|| code == 46
			|| code == 37
			|| code == 39
			|| code == 8 ) {
		  return true;
	}else {
		  return false;
	}
}

/*
 * 改行テキストエリアの幅を広げる
 */
function fitTextArea(event) {
    try {
        elem_id = event.srcElement.id;
    } catch ( e ) {
        elem_id = event.target.id;
    }
	var m = document.getElementById(elem_id);
	document.getElementById(elem_id).style.height=((document.getElementById(elem_id).value.split("\n")).length * 14) + 'px'
}

/*
 * 改行テキストエリアの幅を縮める
 */
function closeTextArea(event) {
    try {
        elem_id = event.srcElement.id;
    } catch ( e ) {
        elem_id = event.target.id;
    }
	document.getElementById(elem_id).style.height='14px'
}

/*
 * 改行テキストエリアが入力中、幅を縮広げる
 */
function resizeTextarea(event){
    var textarea = event.srcElement || event.target;
    var value = textarea.value;
    var lines = 1;
    for (var i = 0, l = value.length; i < l; i++){
        if (value.charAt(i) == '\n') lines++;
     }
     document.getElementById(elem_id).style.height=(lines * 14) + 'px'
}

/*
 * 末尾が小数点の場合、除外する。
 */
function deleteEndingComma(event){
    try {
        elem_id = event.srcElement.id;
    } catch ( e ) {
        elem_id = event.target.id;
    }
    // 入力された値を取得
    var tmpString = document.getElementById(elem_id).value;
    // 入力値の末尾を取得
    var delimiter = tmpString.slice(-1);

    // 末尾がカンマの場合
    if (delimiter == ".") {
    	// 末尾を除外して再設定
    	document.getElementById(elem_id).value
    			= tmpString.slice(0, (tmpString.length) - 1);
    }

    var tmpMaxLength =  document.getElementById(elem_id).maxLength;
    // 基底の値からMAXLENGTHが変わっていない場合
    // ※firebugなどでmaxlength属性が変わった場合はサーバ側でエラーとなる
    if (tmpMaxLength == 2) {

	    // 値を再度取得
	    var tmpValue = document.getElementById(elem_id).value;
	    // 入力された値が上限値をオーバーしている場合
	    if (tmpValue > 99.5) {
	    	// 末尾の数値を除外して再設定
	    	document.getElementById(elem_id).value
	    			= tmpValue.slice(0, (tmpValue.length) - 1);
	    }
    }
}
