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


/*
 * ウインドウオンロード
 */
window.onload = function() {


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

/**
 * テキスト内に画像しかない場合、続けて全角文字を入力すると画像が消えるための対応
 */
function myHandleEvent(e) {

 	if ((e.type == "click")) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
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

