/**
 * 頭文字ボタンの描画
 */
var initKashiraBtn = function() {

	var kashiraMoji = document.getElementById("kashiraMoji").value;
	if (kashiraMoji == '' ) {
		return;
	}

	if (document.getElementById("kashiraA").name == kashiraMoji) {
		document.getElementById("kashiraA").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraK").name == kashiraMoji) {
		document.getElementById("kashiraK").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraS").name == kashiraMoji) {
		document.getElementById("kashiraS").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraT").name == kashiraMoji) {
		document.getElementById("kashiraT").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraN").name == kashiraMoji) {
		document.getElementById("kashiraN").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraH").name == kashiraMoji) {
		document.getElementById("kashiraH").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraM").name == kashiraMoji) {
		document.getElementById("kashiraM").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraY").name == kashiraMoji) {
		document.getElementById("kashiraY").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraR").name == kashiraMoji) {
		document.getElementById("kashiraR").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraW").name == kashiraMoji) {
		document.getElementById("kashiraW").className = "btn btn_1c_down fleft mr2";
	}
}

/**
 *	顧客名の存在チェック関数【登録画面用】
 */
var chkKyaName01701 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01701Page_ajaxChkKyaNameKojin(res){
		if(true == res){
		  document.getElementById("chkKyaNameMessage").innerHTML = "";//「すでに登録されている名前です。」と「警告」を表示していたが紛らわしいので「警告」を削除09-08-24matu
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
	if('' != document.getElementById("kyaNameSei").value || '' != document.getElementById("kyaNameMei").value){
		var kyaNameSeiValue = document.getElementById("kyaNameSei").value;
		var kyaNameMeiValue = document.getElementById("kyaNameMei").value;

		if( '' == kyaNameSeiValue ){
			if( '' == kyaNameMeiValue ){
				var chkKyaName = "";
			}else{
				var chkKyaName = kyaNameMeiValue;
			}
		}else{
			if( '' == kyaNameMeiValue ){
				var chkKyaName = kyaNameSeiValue;
			}else{
				var chkKyaName = kyaNameSeiValue + "　" + kyaNameMeiValue;
			}
		}

		//パラメータ設定
	   var p = {"chkKyaName":chkKyaName };
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01701Page_ajaxChkKyaNameKojin, p);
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

/**
 *	メールアドレスの存在チェック関数【登録画面用】
 */
var chkKyaMailAddress01701 = function( mailFlg ) {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01701Page_ajaxChkKyaMailAddress(res){
		if(true == res){
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "すでに登録されているメールアドレスです。";
		  document.getElementById("doInsert").disabled = true;
		  disabledLinkButton("doInsertLink", true);
		  document.getElementById("ngKyaMailAddress").value = "NG";

		}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
			if('' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doInsert").disabled = true;
			  			disabledLinkButton("doInsertLink", true);
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
			  			disabledLinkButton("doInsertLink", false);
			  }
		}
	}
	if('' != document.getElementById("kyaMailAddress").value){
		//パラメータ設定
	  var p = {"chkKyaMailAddress":document.getElementById("kyaMailAddress").value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01701Page_ajaxChkKyaMailAddress, p);

		//メール登録時にメール関連項目選択可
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
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
		  	if(( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) || '' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doInsert").disabled = true;
			  			disabledLinkButton("doInsertLink", true);
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
			  			disabledLinkButton("doInsertLink", false);
			  }

		//メール未登録時にメール関連項目選択不可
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
// *	会員番号の存在チェック関数【登録画面用】
// */
//var chkKyaKaiinNo01701 = function() {
//	//Ajaxレスポンス
//	function hmma_hmma017_hmma01701Page_ajaxChkKyaKaiinNo(res){
//		if(true == res){
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "すでに登録されている会員番号です。";
//		  document.getElementById("doInsert").disabled = true;
// 			document.getElementById("doInsertLink").disabled = true;
//		  document.getElementById("ngKyaKaiin").value = "NG";
//		}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) && '' == document.getElementById("kyaMailAddress").value){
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
//	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01701Page_ajaxChkKyaKaiinNo, p);
//	}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) && '' == document.getElementById("kyaMailAddress").value){
//			  			document.getElementById("doInsert").disabled = true;
//			  			document.getElementById("doInsertLink").disabled = true;
//			  	 }else{
//			  			document.getElementById("doInsert").disabled = false;
//			  			document.getElementById("doInsertLink").disabled = false;
//			  }
//	}
//
//}

/**
 *	顧客名の存在チェック関数【編集画面用】
 */
var chkKyaName01705 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01705Page_ajaxChkKyaNameKojin(res){
		if(true == res){
		  document.getElementById("chkKyaNameMessage").innerHTML = "";//「すでに登録されている名前です。」と「警告」を表示していたが紛らわしいので「警告」を削除09-08-24matu
		  if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doUpdate").disabled = true;
		  			document.getElementById("doUpdateLink").disabled = true;
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
		  			document.getElementById("doUpdateLink").disabled = false;
		  }
		}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		  if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doUpdate").disabled = true;
		  			document.getElementById("doUpdateLink").disabled = true;
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
		  			document.getElementById("doUpdateLink").disabled = false;
		  }
		}
	}
	if('' != document.getElementById("kyaNameSei").value || '' != document.getElementById("kyaNameMei").value){
		var kyaNameSeiValue = document.getElementById("kyaNameSei").value;
		var kyaNameMeiValue = document.getElementById("kyaNameMei").value;

		if( '' == kyaNameSeiValue ){
			if( '' == kyaNameMeiValue ){
				var chkKyaName = "";
			}else{
				var chkKyaName = kyaNameMeiValue;
			}
		}else{
			if( '' == kyaNameMeiValue ){
				var chkKyaName = kyaNameSeiValue;
			}else{
				var chkKyaName = kyaNameSeiValue + "　" + kyaNameMeiValue;
			}
		}
		//パラメータ設定
	var kyaNameOld = document.getElementById("kyaNameOld").value;
	if(chkKyaName != kyaNameOld){
		//パラメータ設定
	   var p = {"chkKyaName":chkKyaName };
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01705Page_ajaxChkKyaNameKojin, p);
	}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		   if('NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doUpdate").disabled = true;
		  			document.getElementById("doUpdateLink").disabled = true;
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
		  			document.getElementById("doUpdateLink").disabled = false;
		  }
		}
	}
}

/**
 *	メールアドレスの存在チェック関数【編集画面用】
 */
var chkKyaMailAddress01705 = function( mailFlg ) {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01705Page_ajaxChkKyaMailAddress(res){
		if(true == res){
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "すでに登録されているメールアドレスです。";
		  document.getElementById("doUpdate").disabled = true;
 			document.getElementById("doUpdateLink").disabled = true;
		  document.getElementById("ngKyaMailAddress").value = "NG";

		}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
			if('' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdateLink").disabled = true;
			  	 }else{
			  			document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdateLink").disabled = false;
			  }
		}
	}
	//パラメータ設定
	var kyamailAddress = document.getElementById("kyaMailAddress").value;
	var kyamailAddressOld = document.getElementById("kyaMailAddressOld").value;
	if( ( '' != kyamailAddress ) && (kyamailAddress != kyamailAddressOld)){
		//パラメータ設定
	  var p = {"chkKyaMailAddress":document.getElementById("kyaMailAddress").value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01705Page_ajaxChkKyaMailAddress, p);
	}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
		  	if(( '' == kyamailAddress && '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) || '' == document.getElementById("kyaFurigana").value){
			  		//	document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdateLink").disabled = true;


	 // if(!mailFlg && ( '' != kyamailAddress || 'NG' == document.getElementById("ngKyaKaiin.value || ( '' == document.getElementById("kyaNameSei.value && '' == document.getElementById("kyaNameMei.value )) ){
	 // 	document.getElementById("doUpdate").disabled = false;
	 // }
			  	 }else{
			  		//	document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdateLink").disabled = false;

			  }
	}
	if( '' != kyamailAddress ){
		//document.getElementById("makKbn").disabled = false;
		document.getElementById("mgFlg").disabled = false;
		document.getElementById("enqFlg").disabled = false;
		if( mailFlg && 'true' == document.getElementById("mailNullFlg").value){
			document.getElementById("mgFlg").checked = true;
			document.getElementById("enqFlg").checked = true;
			}
		document.getElementById("mailNullFlg").value = false;
	}else{
		//document.getElementById("makKbn").disabled = true;
		document.getElementById("mgFlg").disabled = true;
		document.getElementById("mgFlg").checked = false;
		document.getElementById("enqFlg").disabled = true;
		document.getElementById("enqFlg").checked = false;
		document.getElementById("mailNullFlg").value = true;
	}
}


///**
// *	会員番号の存在チェック関数【編集画面用】
// */
//var chkKyaKaiinNo01705 = function() {
//	//Ajaxレスポンス
//	function hmma_hmma017_hmma01705Page_ajaxChkKyaKaiinNo(res){
//		if(true == res){
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "すでに登録されている会員番号です。";
//		  document.getElementById("doUpdate").disabled = true;
// 			document.getElementById("doUpdateLink").disabled = true;
//		  document.getElementById("ngKyaKaiin").value = "NG";
//		}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value){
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
//	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01705Page_ajaxChkKyaKaiinNo, p);
//	}else{
//		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
//		  document.getElementById("ngKyaKaiin").value = '';
//		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value){
//			  			document.getElementById("doUpdate").disabled = true;
//			  			document.getElementById("doUpdateLink").disabled = true;
//			  	 }else{
//			  			document.getElementById("doUpdate").disabled = false;
//			  			document.getElementById("doUpdateLink").disabled = false;
//			  }
//	}
//
//}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

/**
 * 頭文字ボタンのイベント
 */
function kashiramojiSet(kBtn, str) {

	var kashiraMoji = document.getElementById("kashiraMoji").value;

	document.getElementById("kashiraA").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraK").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraS").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraT").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraN").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraH").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraM").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraY").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraR").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraW").className = "btn btn_1c fleft mr2";

	if (kashiraMoji == str) {
		document.getElementById("kashiraMoji").value = "";
		kBtn.className = "btn btn_1c fleft mr2";
	} else {
		document.getElementById("kashiraMoji").value = str;
		kBtn.className = "btn btn_1c_down fleft mr2";
	}
}

/**
 * 顧客グループ項目検索の通知
 */
var changeNoticeKgiItemCd = function(initFlg) {

	//Ajaxレスポンス
	function hmma_hmma017_hmma01700Page_ajaxChangeNoticeKgiItemCd(res){

	  $("#noticeKgiItemName").html(res.kgiItemName);
	  $("#noticeKgiItemName-1").html(res.kgiItemName);
	  $("#noticeKgiItemName-2").html(res.kgiItemName);
	  $("#noticeKgiItemNoticeEveryStr").html(res.kgiItemNoticeEveryStr);
	  if (initFlg) {
	  	$("#noticeKgiItemDayBefore").val(res.kgiItemDayBefore);
	  }

	}

	if ($("#schNoticeKgiItemCd").val() == '' || $("#schNoticeKgiItemCd").val() == null) {

			$("#noticeKgiItemMsg").css("display", "none");
	} else {

			$("#noticeKgiItemMsg").css("display", "");

    	//パラメータ設定
    	var p = {"ajaxCompanyCd":$("#ajaxCompanyCd").val(), "ajaxKokyakuGroupCode":$("#schKokyakuGroupCode").val(), "ajaxKgiItemCd":$("#schNoticeKgiItemCd").val()};
    	//サーバロジックをコール
    	Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01700Page_ajaxChangeNoticeKgiItemCd, p);
	}


}

/**
 *	フリガナチェック関数【登録画面用】
 */
var chkKyaFurigana01701 = function() {

	if('' == document.getElementById("kyaFurigana").value) {
		document.getElementById("doInsert").disabled = true;
		disabledLinkButton("doInsertLink", true);
		return;
	}

	if('NG' == document.getElementById("ngKyaMailAddress").value){
		document.getElementById("doInsert").disabled = true;
		disabledLinkButton("doInsertLink", true);
		return;
	}

	if('' != document.getElementById("kyaNameSei").value || '' != document.getElementById("kyaNameMei").value){
		document.getElementById("doInsert").disabled = false;
		disabledLinkButton("doInsertLink", false);
		return;
	}

	if('' != document.getElementById("kyaMailAddress").value){
		document.getElementById("doInsert").disabled = false;
		disabledLinkButton("doInsertLink", false);
		return;
	}

	document.getElementById("doInsert").disabled = true;
	disabledLinkButton("doInsertLink", true);
}

/**
 *	フリガナチェック関数【編集画面用】
 */
var chkKyaFurigana01705 = function() {

	if('' == document.getElementById("kyaFurigana").value) {
		document.getElementById("doUpdate").disabled = true;
		document.getElementById("doUpdateLink").disabled = true;
		return;
	}

	if('NG' == document.getElementById("ngKyaMailAddress").value){
		document.getElementById("doUpdate").disabled = true;
		document.getElementById("doUpdateLink").disabled = true;
		return;
	}

	if('' != document.getElementById("kyaNameSei").value || '' != document.getElementById("kyaNameMei").value){
		document.getElementById("doUpdate").disabled = false;
		document.getElementById("doUpdateLink").disabled = false;
		return;
	}

	if('' != document.getElementById("kyaMailAddress").value){
		document.getElementById("doUpdate").disabled = false;
		document.getElementById("doUpdateLink").disabled = false;
		return;
	}

	document.getElementById("doUpdate").disabled = true;
	document.getElementById("doUpdateLink").disabled = true;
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


/**
 * 保険者名の取得
 */
var getInsuranceName = function() {

	//Ajaxレスポンス
	function hmma_hmma017_hmma01701Page_ajaxGetInsuranceName(res){

		//続柄クリア
		var relationshipKbn = $('#relationshipKbn').val();
		$('#relationshipKbn').empty();
		$('#relationshipKbn').append($('<option>').html( "選択してください" ).val( "" ));
		//負担割合
		var burdenRatioKbn = $('#burdenRatioKbn').val();
		$('#burdenRatioKbn').empty();
		$('#burdenRatioKbn').append($('<option>').html( "選択してください" ).val( "" ));

		if (res.name != '') {
			$("#insuranceName").html(res.name);
			$("#insuranceType").html(res.type);
			$("#insuranceName-30").val(res.name);
			$("#insuranceType-30").val(res.type);

			//続柄
			var relationshipKbnList = res.relationshipKbnList;
			for(var i = 0; i < relationshipKbnList.length; i++) {
				$('#relationshipKbn').append($('<option>').html( relationshipKbnList[i].label ).val( relationshipKbnList[i].value ));
			}
			$('#relationshipKbn').val(relationshipKbn);

			//負担割合
			var burdenRatioKbnList = res.burdenRatioKbnList;
			for(var i = 0; i < burdenRatioKbnList.length; i++) {
				$('#burdenRatioKbn').append($('<option>').html( burdenRatioKbnList[i].label ).val( burdenRatioKbnList[i].value ));
			}
			$('#burdenRatioKbn').val(burdenRatioKbn);


		} else {
			$("#insuranceName").html("保険者番号に間違いがあります。");
			$("#insuranceType").html("");
			$("#insuranceName-30").val("保険者番号に間違いがあります。");
			$("#insuranceType-30").val("");
		}

	}

	//保険者番号無し
	if ($("#insuranceNumber").val() == '' || $("#insuranceNumber").val() == null) {

		$("#insuranceName").html("");
		$("#insuranceType").html("");
		$("#insuranceName-30").val("");
		$("#insuranceType-30").val("");

		//続柄クリア
		$('#relationshipKbn').empty();
		$('#relationshipKbn').append($('<option>').html( "選択してください" ).val( "" ));
		//負担割合
		$('#burdenRatioKbn').empty();
		$('#burdenRatioKbn').append($('<option>').html( "選択してください" ).val( "" ));

	} else {

    	//パラメータ設定
    	var p = {"ajaxOutsideRezeptCd":$("#outsideRezeptCd").val(), "ajaxInsuranceNumber":$("#insuranceNumber").val()};
    	//サーバロジックをコール
    	Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01701Page_ajaxGetInsuranceName, p);
	}


}

/**
 * 保険者情報の入力可否
 */
var enable_insurance = function() {

	if ($("#insuranceFlg").is(':checked')) {

    	$("[name=insurance_frame]").removeClass("disabled");

    	$("#insuranceNumber").removeAttr("disabled");
    	$("#insSymbol").removeAttr("disabled");
    	$("#insNumber").removeAttr("disabled");
    	$("#licenseDate").removeAttr("disabled");
		$("#licenseDate").datepicker( "option", "showOn","button");
    	$("#licenseLimitDate").removeAttr("disabled");
		$("#licenseLimitDate").datepicker( "option", "showOn","button");
    	$("#insOfficeName").removeAttr("disabled");
    	$("#insOfficeAddress").removeAttr("disabled");

    	$("#relationshipKbn").removeAttr("disabled");
    	$("#burdenRatioKbn").removeAttr("disabled");

    	$("#doSetpatient").removeAttr("disabled");

    	$("#insuredNameSei").removeAttr("disabled");
    	$("#insuredNameMei").removeAttr("disabled");
    	$("#insuredNameKana").removeAttr("disabled");
    	$("#insuredGenderKbn").removeAttr("disabled");
    	$("#insuredPostNo").removeAttr("disabled");
    	$("#doSetInsuredAddressByZipCode").removeAttr("disabled");
    	$("#insuredAddCd").removeAttr("disabled");
    	$("#insuredAddress1").removeAttr("disabled");
    	$("#insuredAddress2").removeAttr("disabled");
    	$("#insuredAddress3").removeAttr("disabled");
    	$("#insuredTel").removeAttr("disabled");

    	$("#assistFlg").removeAttr("disabled");


	} else {

    	$("[name=insurance_frame]").addClass("disabled");

    	$("#insuranceNumber").attr("disabled", "true" );
    	$("#insSymbol").attr("disabled", "true" );
    	$("#insNumber").attr("disabled", "true" );
    	$("#licenseDate").attr("disabled", "true" );
		$("#licenseDate").datepicker( "option", "showOn", "off");
    	$("#licenseLimitDate").attr("disabled", "true" );
		$("#licenseLimitDate").datepicker( "option", "showOn", "off");
    	$("#insOfficeName").attr("disabled", "true" );
    	$("#insuranceNumber").attr("disabled", "true" );
    	$("#insOfficeAddress").attr("disabled", "true" );

    	$("#relationshipKbn").attr("disabled", "true" );
    	$("#burdenRatioKbn").attr("disabled", "true" );

    	$("#doSetpatient").attr("disabled", "true" );

    	$("#insuredNameSei").attr("disabled", "true" );
    	$("#insuredNameMei").attr("disabled", "true" );
    	$("#insuredNameKana").attr("disabled", "true" );
    	$("#insuredGenderKbn").attr("disabled", "true" );
    	$("#insuredPostNo").attr("disabled", "true" );
    	$("#doSetInsuredAddressByZipCode").attr("disabled", "true" );
    	$("#insuredAddCd").attr("disabled", "true" );
    	$("#insuredAddress1").attr("disabled", "true" );
    	$("#insuredAddress2").attr("disabled", "true" );
    	$("#insuredAddress3").attr("disabled", "true" );
    	$("#insuredTel").attr("disabled", "true" );

    	$("#assistFlg").attr("disabled", "true" );

	}


}

function checkCourseLength(el) {
	  if (el.value.length > 2000) {
				$('#courseMessageDisplay').show();
				errorFlag = 1;
				}
		  else{
			  $('#courseMessageDisplay').hide();
				errorFlag = 0;
		  }
	  }
