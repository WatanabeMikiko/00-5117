
/*
 * ウインドウオンロード
 */
window.onload = function() {
	//ウインドウコール関数を呼び出す。
	callWindow();
};

function callWindow() {

	if( document.getElementById("windowCtrl").value == "GROUP_WINDOW" ) {
			new LITBox('./hmmn00150Pf.html', {type:'window', width:1030, height:900, overlay:false, clink:false});
		}

	//制御変数を初期化
	document.getElementById("windowCtrl").value = null;

}



/**
 *	社名の存在チェック関数【登録画面用】
 */
var chkSyaMai00101 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn001_hmmn00101Page_ajaxChkCoSyaMei(res){
		if(true == res){
		  document.getElementById("chkCoSyaMeiMessage").innerHTML = "すでに登録されている社名です。";
		}else{
		  document.getElementById("chkCoSyaMeiMessage").innerHTML = "";
		}
	}
	if('' != document.hmmn00101Form.coSyaMei.value){
		//パラメータ設定
	  var p = {"chkCoSyaMei":document.hmmn00101Form.coSyaMei.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn001_hmmn00101Page_ajaxChkCoSyaMei, p);
	}else{
		  document.getElementById("chkCoSyaMeiMessage").innerHTML = "";
	}
}

/**
 *	ログインURLの存在チェック関数【登録画面用】
 */
var chkCoLoginUrl00101 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn001_hmmn00101Page_ajaxChkCoLoginUrl(res){
		if(true == res){
		  document.getElementById("chkCoLoginUrlMessage").innerHTML = "すでに登録されているログインＵＲＬです。";
		}else{
		  document.getElementById("chkCoLoginUrlMessage").innerHTML = "";
		}
	}
	if('' != document.hmmn00101Form.coLoginUrl.value){
		//パラメータ設定
	  var p = {"chkCoLoginUrl":document.hmmn00101Form.coLoginUrl.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn001_hmmn00101Page_ajaxChkCoLoginUrl, p);
	}else{
		  document.getElementById("chkCoLoginUrlMessage").innerHTML = "";
	}
}

/**
 *	社名の存在チェック関数【更新画面用】
 */
var chkSyaMai00103 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn001_hmmn00103Page_ajaxChkCoSyaMei(res){
		if(true == res){
		  document.getElementById("chkCoSyaMeiMessage").innerHTML = "すでに登録されている社名です。";
		}else{
		  document.getElementById("chkCoSyaMeiMessage").innerHTML = "";
		}
	}
		//パラメータ設定
	var coSyaMei = document.hmmn00103Form.coSyaMei.value;
	var coSyaMeiOld = document.hmmn00103Form.coSyaMeiOld.value;

	if(('' != coSyaMei) && (coSyaMei != coSyaMeiOld)){
		//変更前の担当営業名と異なればサーバロジックをコール
	  var p = {"chkCoSyaMei":coSyaMei};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn001_hmmn00103Page_ajaxChkCoSyaMei, p);
	}else{
		  document.getElementById("chkCoSyaMeiMessage").innerHTML = "";	//メッセージエリアを初期化
	}
}

/**
 *	ログインURLの存在チェック関数【登録画面用】
 */
var chkCoLoginUrl00103 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn001_hmmn00103Page_ajaxChkCoLoginUrl(res){
		if(true == res){
		  document.getElementById("chkCoLoginUrlMessage").innerHTML = "すでに登録されているログインＵＲＬです。";
		}else{
		  document.getElementById("chkCoLoginUrlMessage").innerHTML = "";
		}
	}

	var coLoginUrl = document.hmmn00103Form.coLoginUrl.value;
	var coLoginUrlOld = document.hmmn00103Form.coLoginUrlOld.value;

	if(('' != coLoginUrl) && (coLoginUrl != coLoginUrlOld)){
		//変更前の担当営業名と異なればサーバロジックをコール
	  var p = {"chkCoLoginUrl":coLoginUrl};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn001_hmmn00103Page_ajaxChkCoLoginUrl, p);
	}else{
		  document.getElementById("chkCoLoginUrlMessage").innerHTML = "";
	}
}

//ログイン画面リライトファイル作成確認
function reloadConfirm00101(){

 	return window.confirm('登録します。よろしいですか？');

}

//ログイン画面リライトファイル作成確認
function reloadConfirm00103(){

	return window.confirm('登録します。よろしいですか？');

}

