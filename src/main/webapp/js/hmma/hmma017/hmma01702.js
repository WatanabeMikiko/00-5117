


/**
 *	社名の存在チェック関数【登録画面用】
 */
var chkKyaName01702 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01702Page_ajaxChkKyaNameKigyo(res){
		if(true == res){
		  document.getElementById("chkKyaNameMessage").innerHTML = "";//「すでに登録されている社名です。」と「警告」を表示していたが紛らわしいので「警告」を削除09-08-24matu
		  if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doInsert").disabled = true;
						disabledLinkButton("doInsertLink", true);
		  	 }else{
		  			document.getElementById("doInsert").disabled = false;
						disabledLinkButton("doInsertLink", false);
		  }
		}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		  if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doInsert").disabled = true;
						disabledLinkButton("doInsertLink", true);
		  	 }else{
		  			document.getElementById("doInsert").disabled = false;
						disabledLinkButton("doInsertLink", false);
		  }
		}
	}
	if('' != document.getElementById("kyaName").value ){
		var chkKyaName = document.getElementById("kyaName").value;
		//パラメータ設定
	   var p = {"chkKyaName":chkKyaName };
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01702Page_ajaxChkKyaNameKigyo, p);
	}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		   if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doInsert").disabled = true;
						disabledLinkButton("doInsertLink", true);
		  	 }else{
		  			document.getElementById("doInsert").disabled = false;
						disabledLinkButton("doInsertLink", false);
		  }
	}
}


/**
 *	メールアドレスの存在チェック関数【登録画面用】
 */
var chkKyaMailAddress01702 = function( mailFlg ) {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01702Page_ajaxChkKyaMailAddress(res){
		if(true == res){
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "すでに登録されているメールアドレスです。";
		  document.getElementById("doInsert").disabled = true;
			disabledLinkButton("doInsertLink", true);
		  document.getElementById("ngKyaMailAddress").value = "NG";

		}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
			if('' == document.getElementById("kyaFurigana").value ){
			  			document.getElementById("doInsert").disabled = true;
							disabledLinkButton("doInsertLink", true);
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
						disabledLinkButton("doInsertLink", false);
			  }
		}
	}

	// メールアドレスの入力チェック
	var elmMail = document.getElementById("kyaMailAddress");
	if(elmMail && '' != elmMail.value){
		//パラメータ設定
	  var p = {"chkKyaMailAddress":elmMail.value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01702Page_ajaxChkKyaMailAddress, p);
	  //メール登録時メール関連項目選択可に設定
	//	document.getElementById("kyaMailGrpCd").disabled = false;
		document.getElementById("mgFlg").disabled = false;
		document.getElementById("afmailFlg").disabled = false;
		document.getElementById("nlmailFlg").disabled = false;
		if( mailFlg && 'true' == document.getElementById("mailNullFlg").value){
			document.getElementById("mgFlg").checked = true;
			document.getElementById("afmailFlg").checked = true;
			document.getElementById("nlmailFlg").checked = true;
			}
		document.getElementById("mailNullFlg").value = false;

	}else{
		if(elmMail) {
			document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
			document.getElementById("ngKyaMailAddress").value = '';
		}
		  	if('' == document.getElementById("kyaName").value || '' == document.getElementById("kyaFurigana").value ){
				document.getElementById("doInsert").disabled = true;
				disabledLinkButton("doInsertLink", true);
			}else{
				document.getElementById("doInsert").disabled = false;
				disabledLinkButton("doInsertLink", false);
			}
		//メール未登録時メール関連項目選択不可に設定
		document.getElementById("mgFlg").disabled = true;
		document.getElementById("mgFlg").checked = false;
		document.getElementById("afmailFlg").disabled = true;
		document.getElementById("afmailFlg").checked = false;
		document.getElementById("nlmailFlg").disabled = true;
		document.getElementById("nlmailFlg").checked = false;
		if(elmMail) document.getElementById("mailNullFlg").value = true;
	}

}


///**
// *	会員番号の存在チェック関数【登録画面用】
// */
//var chkKyaKaiinNo01702 = function() {
//	//Ajaxレスポンス
//	function hmma_hmma017_hmma01702Page_ajaxChkKyaKaiinNo(res){
//		if(true == res){
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "すでに登録されている会員番号です。";
//		  document.getElementById("doInsert").disabled = true;
//			document.getElementById("doInsertLink").disabled = true;
//		  document.getElementById("ngKyaKaiin").value = "NG";
//		}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaName").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value ){
//			  			document.getElementById("doInsert").disabled = true;
//			  			document.getElementById("doInsertLink").disabled = true;
//			  	 }else{
//			  			document.getElementById("doInsert").disabled = false;
//			  			document.getElementById("doInsertLink").disabled = false;
//			  }
//		}
//	}
//	if('' != document.getElementById("kyaKaiinNo").value){
//		//パラメータ設定
//	  var p = {"chkKyaKaiinNo":document.getElementById("kyaKaiinNo").value};
//	  //サーバロジックをコール
//	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01702Page_ajaxChkKyaKaiinNo, p);
//	}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaName").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value ){
//			  			document.getElementById("doInsert").disabled = true;
//						document.getElementById("doInsertLink").disabled = true;
//			  	 }else{
//			  			document.getElementById("doInsert").disabled = false;
//						document.getElementById("doInsertLink").disabled = false;
//			  }
//	}
//
//}

/**
 *	フリガナチェック関数【登録画面用】
 */
var chkKyaFurigana01702 = function() {

	if('' == document.getElementById("kyaFurigana").value) {
		document.getElementById("doInsert").disabled = true;
		disabledLinkButton("doInsertLink", true);
		return;
	}

	var elmNgMail = document.getElementById("ngKyaMailAddress");
	if(elmNgMail == null && 'NG' == elmMail.value){
		document.getElementById("doInsert").disabled = true;
		disabledLinkButton("doInsertLink", true);
		return;
	}

	if('' != document.getElementById("kyaName").value){
		document.getElementById("doInsert").disabled = false;
		disabledLinkButton("doInsertLink", false);
		return;
	}

	var elmMail = document.getElementById("kyaMailAddress");
	if(elmMail && '' != elmMail.value){
		document.getElementById("doInsert").disabled = false;
		disabledLinkButton("doInsertLink", false);
		return;
	}

	document.getElementById("doInsert").disabled = true;
	disabledLinkButton("doInsertLink", true);
}

/**
 * 会員番号自動発行ボタンクリック
 */
var publicKaiinNoClick = function(){
	if(document.getElementById("publicKaiinNoOfficeFlg").value == "true"){
		if(document.getElementById("kaiinNoOfficeCd").value != ""){
			var officeArray = document.getElementById("officeFixedValueNotSetList").value.split(",");
			for(var i in officeArray){
				if(document.getElementById("kaiinNoOfficeCd").value == officeArray[i]){
					window.alert("店舗の固定値が会員番号設定ページで記入されていません。\n会員番号設定ページにて店舗の固定値を記入する事をおすすめします。");
				}
			}
			linkSubmit("doPublicKaiinNo");
		}else{
			window.alert("店舗が選択されていません。");
		}
	}else{
		linkSubmit("doPublicKaiinNo");
	}
}
