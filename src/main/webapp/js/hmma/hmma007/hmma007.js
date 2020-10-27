/**
 *	テンプレート名の存在チェック関数【登録画面用】
 */
var chkMgtName00701 = function() {
	//Ajaxレスポンス
	function hmma_hmma007_hmma00701Page_ajaxChkMgtName(res){
		if(true == res){
		  document.getElementById("chkMgtNameMessage").innerHTML = "すでに登録されているテンプレート名です。";
		}else{
		  document.getElementById("chkMgtNameMessage").innerHTML = "";
		}
	}
	if('' != document.hmma00701Form.mgtName.value){
		//パラメータ設定
	  var p = {"chkMgtName":document.hmma00701Form.mgtName.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma007_hmma00701Page_ajaxChkMgtName, p);
	}else{
		  document.getElementById("chkMgtNameMessage").innerHTML = "";
	}
}


/**
 *	テンプレート名の存在チェック関数【更新画面用】
 */
var chkMgtName00703 = function() {
	//Ajaxレスポンス
	function hmma_hmma007_hmma00703Page_ajaxChkMgtName(res){
		if(true == res){
		  document.getElementById("chkMgtNameMessage").innerHTML = "すでに登録されているテンプレート名です。";
		}else{
		  document.getElementById("chkMgtNameMessage").innerHTML = "";
		}
	}
	//パラメータ設定
	var mgtName = document.hmma00703Form.mgtName.value;
	var mgtNameOld = document.hmma00703Form.mgtNameOld.value;
	
	if(('' != mgtName) && (mgtName != mgtNameOld)){
		//変更前のテンプレート名と異なればサーバロジックをコール
	  var p = {"chkMgtName":mgtName};
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma007_hmma00703Page_ajaxChkMgtName, p);
	}else{
	  document.getElementById("chkMgtNameMessage").innerHTML = "";	//メッセージエリアを初期化
	}		
}

//ページ遷移
function movePage007( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById(btnId).click();
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//テキスト/HTMLボタンクリックイベント
function clickTextorHtml( btnId ) {
	if (btnId == "mgTxtFormatButton1") {
		document.getElementById("mgTxtFormatButton1").className = "btn_open btn_open6Stay fleft";
		document.getElementById("mgTxtFormatButton2").className = "btn_open btn_open6 fleft";
		document.getElementById("mgtTxtFormat1").click();
	} else {
		document.getElementById("mgTxtFormatButton1").className = "btn_open btn_open6 fleft";
		document.getElementById("mgTxtFormatButton2").className = "btn_open btn_open6Stay fleft";
		document.getElementById("mgtTxtFormat2").click();
	}
}