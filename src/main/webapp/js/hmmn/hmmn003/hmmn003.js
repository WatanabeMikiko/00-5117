/**
 *	担当営業名の存在チェック関数【登録画面用】
 */
var chkTaName00301 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn003_hmmn00301Page_ajaxChkTaName(res){
		if(true == res){
		  document.getElementById("chkTaNameMessage").innerHTML = "すでに登録されている名前です。";
		}else{
		  document.getElementById("chkTaNameMessage").innerHTML = "";
		}
	}
	if('' != document.hmmn00301Form.taName.value){
		//パラメータ設定
	  var p = {"chkTaName":document.hmmn00301Form.taName.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn003_hmmn00301Page_ajaxChkTaName, p);
	}else{
		  document.getElementById("chkTaNameMessage").innerHTML = "";
	}
}


/**
 *	担当営業コード(ログインＩＤ)の存在チェック関数【登録画面用】
 */
var chkTaEigyoCd00301 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn003_hmmn00301Page_ajaxChkTaEigyoCd(res){
		if(true == res){
		  document.getElementById("chkTaEigyoCdMessage").innerHTML = "すでに登録されているログインＩＤです。";
		  document.getElementById("doOnceInsert").disabled = true;
		}else{
		  document.getElementById("chkTaEigyoCdMessage").innerHTML = "";
		  document.getElementById("doOnceInsert").disabled = false;
		}
	}
	if('' != document.hmmn00301Form.taEigyoCd.value){
		//パラメータ設定
	  var p = {"chkTaEigyoCd":document.hmmn00301Form.taEigyoCd.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn003_hmmn00301Page_ajaxChkTaEigyoCd, p);
	}else{
		  document.getElementById("chkTaEigyoCdMessage").innerHTML = "";
	}
}

/**
 *	担当営業名の存在チェック関数【更新画面用】
 */
var chkTaName00303 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn003_hmmn00301Page_ajaxChkTaName(res){
		if(true == res){
		  document.getElementById("chkTaNameMessage").innerHTML = "すでに登録されている名前です。";
		}else{
		  document.getElementById("chkTaNameMessage").innerHTML = "";
		}
	}
		//パラメータ設定
	var taName = document.hmmn00303Form.taName.value;
	var taNameOld = document.hmmn00303Form.taNameOld.value;
	
	if(('' != taName) && (taName != taNameOld)){
		//変更前の担当営業名と異なればサーバロジックをコール
	  var p = {"chkTaName":taName};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn003_hmmn00301Page_ajaxChkTaName, p);
	}else{
		  document.getElementById("chkTaNameMessage").innerHTML = "";	//メッセージエリアを初期化
	}
}

/**
 *	担当営業コード(ログインＩＤ)の存在チェック関数【更新画面用】
 */
var chkTaEigyoCd00303 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn003_hmmn00301Page_ajaxChkTaEigyoCd(res){
		if(true == res){
		  document.getElementById("chkTaEigyoCdMessage").innerHTML = "すでに登録されているログインＩＤです。";
		  document.getElementById("doOnceUpdate").disabled = true;
		}else{
		  document.getElementById("chkTaEigyoCdMessage").innerHTML = "";
		  document.getElementById("doOnceUpdate").disabled = false;
		}
	}
		//パラメータ設定
	var taEigyoCd = document.hmmn00303Form.taEigyoCd.value;
	var taEigyoCdOld = document.hmmn00303Form.taEigyoCdOld.value;
	if(('' != taEigyoCd) && (taEigyoCd != taEigyoCdOld)){
		//パラメータ設定
	  var p = {"chkTaEigyoCd":taEigyoCd};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn003_hmmn00301Page_ajaxChkTaEigyoCd, p);
	}else{
		  document.getElementById("chkTaEigyoCdMessage").innerHTML = "";
		  document.getElementById("doOnceInsert").disabled = false;
	}
}
