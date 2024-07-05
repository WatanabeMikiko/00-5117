

/**
 *	社名の存在チェック関数【登録画面用】
 */
var chkKyaName01706 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01706Page_ajaxChkKyaNameKigyo(res){

		if(true == res){
		  document.getElementById("chkKyaNameMessage").innerHTML = "";//「すでに登録されている社名です。」と「警告」を表示していたが紛らわしいので「警告」を削除09-08-24matu
		  if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doUpdate").disabled = true;
						disabledLinkButton("doUpdateLink", true);
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
						disabledLinkButton("doUpdateLink", false);
		  }
		}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		  if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doUpdate").disabled = true;
						disabledLinkButton("doUpdateLink", true);
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
						disabledLinkButton("doUpdateLink", false);
		  }
		}
	}
		//パラメータ設定
	var kyaName = document.getElementById("kyaName").value;
	var kyaNameOld = document.getElementById("kyaNameOld").value;
	if(( '' != kyaName ) && (kyaName != kyaNameOld)){
		//パラメータ設定
	   var p = {"chkKyaName":kyaName };
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01706Page_ajaxChkKyaNameKigyo, p);
	}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		   if('NG' == document.getElementById("ngKyaMailAddress").value || ('' == document.getElementById("kyaName").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value ){
		  			document.getElementById("doUpdate").disabled = true;
						disabledLinkButton("doUpdateLink", true);
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
						disabledLinkButton("doUpdateLink", false);
		  }
	}
}


/**
 *	メールアドレスの存在チェック関数【登録画面用】
 */
var chkKyaMailAddress01706 = function( mailFlg ) {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01706Page_ajaxChkKyaMailAddress(res){
		if(true == res){
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "すでに登録されているメールアドレスです。";
		  document.getElementById("doUpdate").disabled = true;
			disabledLinkButton("doUpdateLink", true);
		  document.getElementById("ngKyaMailAddress").value = "NG";

		}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
			if('' == document.getElementById("kyaFurigana").value ){
			  			//document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdate").disabled = true;
							disabledLinkButton("doUpdateLink", true);
			  	 }else{
			  			//document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdate").disabled = false;
							disabledLinkButton("doUpdateLink", false);
			  }
		}
	}
		//パラメータ設定
	var kyamailAddress = document.getElementById("kyaMailAddress").value;
	var kyamailAddressOld = document.getElementById("kyaMailAddressOld").value;
	if(( '' != kyamailAddress ) && (kyamailAddress != kyamailAddressOld)){
		//パラメータ設定
	  var p = {"chkKyaMailAddress":kyamailAddress};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01706Page_ajaxChkKyaMailAddress, p);
	}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
		  	if(('' == document.getElementById("kyaName").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value ){
			  			//document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdate").disabled = true;
							disabledLinkButton("doUpdateLink", true);
			  	 }else{
			  			//document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdate").disabled = false;
							disabledLinkButton("doUpdateLink", false);
			  }
	}
	if('' != document.getElementById("kyaMailAddress").value){
		//document.getElementById("makKbn").disabled = false;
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
		//document.getElementById("makKbn").disabled = true;
		document.getElementById("mgFlg").disabled = true;
		document.getElementById("mgFlg").checked = false;
		document.getElementById("afmailFlg").disabled = true;
		document.getElementById("afmailFlg").checked = false;
		document.getElementById("nlmailFlg").disabled = true;
		document.getElementById("nlmailFlg").checked = false;
		document.getElementById("mailNullFlg").value = true;
	}
}

///**
// *	会員番号の存在チェック関数【編集画面用】
// */
//var chkKyaKaiinNo01706 = function() {
//	//Ajaxレスポンス
//	function hmma_hmma017_hmma01706Page_ajaxChkKyaKaiinNo(res){
//		if(true == res){
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "すでに登録されている会員番号です。";
//		  document.getElementById("doUpdate").disabled = true;
// 			document.getElementById("doUpdateLink").disabled = true;
//		  document.getElementById("ngKyaKaiin").value = "NG";
//		}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ('' == document.getElementById("kyaName").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value ){
//			  			document.getElementById("doUpdate").disabled = true;
//			  			document.getElementById("doUpdateLink").disabled = true;
//			  	 }else{
//			  			document.getElementById("doUpdate").disabled = false;
//			  			document.getElementById("doUpdateLink").disabled = false;
//			  }
//		}
//	}
//	var kyaKaiinNo = document.getElementById("kyaKaiinNo").value;
//	var kyaKaiinNoOld = document.getElementById("kyaKaiinNoOld").value;
//	if( ('' != kyaKaiinNo) && ( kyaKaiinNo != kyaKaiinNoOld )){
//		//パラメータ設定
//	  var p = {"chkKyaKaiinNo":kyaKaiinNo};
//	  //サーバロジックをコール
//	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01706Page_ajaxChkKyaKaiinNo, p);
//	}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ('' == document.getElementById("kyaName").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value ){
//			  			document.getElementById("doUpdate").disabled = true;
//			  			document.getElementById("doUpdateLink").disabled = true;
//			  	 }else{
//			  			document.getElementById("doUpdate").disabled = false;
//			  			document.getElementById("doUpdateLink").disabled = false;
//			  }
//	}
//}

/**
 *	フリガナチェック関数【編集画面用】
 */
var chkKyaFurigana01706 = function() {

	if('' == document.getElementById("kyaFurigana").value) {
		document.getElementById("doUpdate").disabled = true;
		disabledLinkButton("doUpdateLink", true);
		return;
	}

	if('NG' == document.getElementById("ngKyaMailAddress").value){
		document.getElementById("doUpdate").disabled = true;
		disabledLinkButton("doUpdateLink", true);
		return;
	}

	if('' != document.getElementById("kyaName").value){
		document.getElementById("doUpdate").disabled = false;
		disabledLinkButton("doUpdateLink", false);
		return;
	}

	if('' != document.getElementById("kyaMailAddress").value){
		document.getElementById("doUpdate").disabled = false;
		disabledLinkButton("doUpdateLink", false);
		return;
	}

	document.getElementById("doUpdate").disabled = true;
	disabledLinkButton("doUpdateLink", true);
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
