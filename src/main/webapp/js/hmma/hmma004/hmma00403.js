/**
 * ウインドウオンロード
 */
window.onload = function() {
	
	//接続情報の書き込み
	loadWindow();
	//ウインドウコール関数を呼び出す。
	callWindow();
	/*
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
	}
	*/
/*	
	//Disable状態の復元
	if(true == document.getElementById("mgTargetKbn1").checked){
		document.getElementById("mgTargetTadd").disabled = false;	
		mgtk1Disable(false);	
		mgtk2Disable(true);
	}else if(true == document.getElementById("mgTargetKbn2").checked){
		document.getElementById("mgTargetTadd").disabled = true;	
		mgtk1Disable(true);	
		mgtk2Disable(false);
	}else if(true == document.getElementById("mgTargetKbn3").checked){
		document.getElementById("mgTargetTadd").disabled = false;	
		mgtk1Disable(true);	
		mgtk2Disable(true);
	}
*/
};

/**
 * 
 */
function callWindow() {
	if( document.getElementById("windowCtrl").value == "EXCEPTION_WINDOW" ) {
		new LITBox('./hmma00454Pf.html', {type:'window', width:1000, height:780, overlay:false, clink:false});
	}else if( document.getElementById("windowCtrl").value == "INDIVIDUAL_WINDOW" ){
		new LITBox('./hmma00451Pf.html', {type:'window', width:1000, height:780, overlay:false, clink:false});
	}

	//制御変数を初期化	
	document.getElementById("windowCtrl").value = null;
	
}

/*
 * 「顧客登録者に配信する」をクリック時の画面制御
 */
/*
var mgtk1Click = function() {

	document.getElementById("mgTargetTadd").disabled = false;	
	mgtk1Disable(false);	
	mgtk2Disable(true);
}
*/
/*
 * 「顧客登録者から個別指定して配信する」をクリック時の画面制御
 */
/* 
var mgtk2Click = function() {

	document.getElementById("mgTargetTadd").value = '';
	document.getElementById("mgTargetTadd").disabled = true;
	mgtk1Disable(true);	
	mgtk2Disable(false);
}
*/
/*
 * 「購読登録フォームからの登録者のみに配信する」をクリック時の画面制御
 */
/* 
var mgtk3Click = function() {

	document.getElementById("mgTargetTadd").disabled = false;	
	mgtk1Disable(true);	
	mgtk2Disable(true);
}
*/
/*
 * 「顧客登録者に配信する」の関連項目のdisable制御
 */
/* 
var mgtk1Disable = function(val){

	document.getElementById("mgTargetKokbn").disabled = val;
	document.getElementById("mgTargetSex").disabled = val;	
	document.getElementById("mgTargetArea").disabled = val;	
	document.getElementById("mgTargetJob").disabled = val;	
	document.getElementById("mgTargetGene").disabled = val;
	document.getElementById("doExceptionWindow").disabled = val;

}
*/
/*
 * 「顧客登録者から個別指定して配信する」の関連項目のdisable制御
 */
/* 
var mgtk2Disable = function(val){

	document.getElementById("doIndividualWindow").disabled = val;

}
*/
/**
 *	メルマガ名の存在チェック関数【編集画面用】
 */
var chkMgName00403 = function() {
	/*
	//Ajaxレスポンス
	function hmma_hmma004_hmma00403Page_ajaxChkMgName(res){
		if(true == res){
		  document.getElementById("chkMgNameMessage").innerHTML = "すでに登録されているメルマガ名です。";
		}else{
		  document.getElementById("chkMgNameMessage").innerHTML = "";
		}
	}
	
	//サーバロジックコール
	if(('' != document.hmma00403Form.mgName.value) && (document.hmma00403Form.mgName.value != document.hmma00403Form.oldMgName.value)){
		//パラメータ設定
	  var p = {"chkMgName":document.hmma00403Form.mgName.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma004_hmma00403Page_ajaxChkMgName, p);
	}else{
		  document.getElementById("chkMgNameMessage").innerHTML = "";
	}
	*/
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
	document.getElementById("mgTargetKokbn").disabled = val;
	document.getElementById("mgTargetSex").disabled = val;	
	document.getElementById("mgTargetArea").disabled = val;	
	document.getElementById("mgTargetJob").disabled = val;	
	document.getElementById("mgTargetGene").disabled = val;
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
}
