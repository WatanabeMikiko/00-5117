/**
 *	業者名の存在チェック関数【登録画面用】
 */
var chkGrSyaMai00501 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn005_hmmn00501Page_ajaxChkGySyaMei(res){
		if(true == res){
		  document.getElementById("chkGrSyaMeiMessage").innerHTML = "すでに登録されている業者名です。";
		}else{
		  document.getElementById("chkGrSyaMeiMessage").innerHTML = "";
		}
	}
	if('' != document.hmmn00501Form.gySyaMei.value){
		//パラメータ設定
	  var p = {"chkGySyaMei":document.hmmn00501Form.gySyaMei.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn005_hmmn00501Page_ajaxChkGySyaMei, p);
	}else{
		  document.getElementById("chkGrSyaMeiMessage").innerHTML = "";
	}
}


/**
 *	業者名の存在チェック関数【編集画面用】
 */
var chkGrSyaMai00503 = function() {
	//Ajaxレスポンス
	function hmmn_hmmn005_hmmn00503Page_ajaxChkGySyaMei(res){
		if(true == res){
		  document.getElementById("chkGrSyaMeiMessage").innerHTML = "すでに登録されている業者名です。";
		}else{
		  document.getElementById("chkGrSyaMeiMessage").innerHTML = "";
		}
	}
		//パラメータ設定
	var gySyaMei = document.hmmn00503Form.gySyaMei.value;
	var gySyaMeiOld = document.hmmn00503Form.gySyaMeiOld.value;
	
	if(('' != gySyaMei) && (gySyaMei != gySyaMeiOld)){
		//変更前の担当営業名と異なればサーバロジックをコール
	  var p = {"chkGySyaMei":gySyaMei};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmmn_hmmn005_hmmn00503Page_ajaxChkGySyaMei, p);
	}else{
		  document.getElementById("chkGrSyaMeiMessage").innerHTML = "";	//メッセージエリアを初期化
	}
}
