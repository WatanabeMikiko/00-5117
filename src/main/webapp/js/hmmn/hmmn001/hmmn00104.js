/**
 *	ユーザーＩＤの存在チェック関数【更新画面用】
 */
var chkHaUserId00104 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn001_hmmn00104Page_ajaxChkHaUserId(res){
		if(true == res){
		  document.getElementById("chkHaUserIdMessage").innerHTML = "すでに登録されているログインＩＤです。";
			document.getElementById("doOnceInsert").disabled = true;
		}else{
		  document.getElementById("chkHaUserIdMessage").innerHTML = "";
		  document.getElementById("doOnceInsert").disabled = false;
		}
	}
	//パラメータ設定
	var haUserId = document.hmmn00104Form.haUserId.value;
	var haUserIdOld = document.hmmn00104Form.haUserIdOld.value;
	if(('' != haUserId) && (haUserId != haUserIdOld)){
		//パラメータ設定
	  var p = {"chkHaUserId":haUserId};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn001_hmmn00104Page_ajaxChkHaUserId, p);
	}else{
		  document.getElementById("chkHaUserIdMessage").innerHTML = "";
			document.getElementById("doOnceInsert").disabled = false;
	}
}
