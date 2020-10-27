$(document).ready(function(){
    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

    // コースチケットの検索の有効/無効
    changeCourceTicketsSearchEnable();

    // チャージチケットの検索の有効/無効
    changeChargeTicketsSearchEnable();

    // 来店動機の有効/無効
		changeKyaDoukiCdCondKbn();

		// 商品グループ or 商品 切替
		changeSchGoodsKbn();
});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
	$('#schSalesTermSta').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	$('#schSalesTermEnd').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	$('#schKyaLastPurchaseDateFrom').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
	$('#schKyaLastPurchaseDateTo').datepicker({
		showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin:['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
}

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
		  if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doInsert").disabled = true;
		  			document.getElementById("doInsertLink").disabled = true;
		  	 }else{
		  			document.getElementById("doInsert").disabled = false;
		  			document.getElementById("doInsertLink").disabled = false;
		  }
		}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		  if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doInsert").disabled = true;
		  			document.getElementById("doInsertLink").disabled = true;
		  	 }else{
		  			document.getElementById("doInsert").disabled = false;
		  			document.getElementById("doInsertLink").disabled = false;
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
		   if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doInsert").disabled = true;
		  			document.getElementById("doInsertLink").disabled = true;
		  	 }else{
		  			document.getElementById("doInsert").disabled = false;
		  			document.getElementById("doInsertLink").disabled = false;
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
			document.getElementById("doInsertLink").disabled = true;
		  document.getElementById("ngKyaMailAddress").value = "NG";

		}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
			if('NG' == document.getElementById("ngKyaKaiin").value || '' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doInsert").disabled = true;
			  			document.getElementById("doInsertLink").disabled = true;
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
			  			document.getElementById("doInsertLink").disabled = false;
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
		document.getElementById("enqFlg").disabled = false;
		if( mailFlg && 'true' == document.getElementById("mailNullFlg").value){
			document.getElementById("mgFlg").checked = true;
			document.getElementById("enqFlg").checked = true;
			}
		document.getElementById("mailNullFlg").value = false;

	}else{
		  document.getElementById("chkKyaMailAddressMessage").innerHTML = "";
		  document.getElementById("ngKyaMailAddress").value = '';
		  	if('NG' == document.getElementById("ngKyaKaiin").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) || '' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doInsert").disabled = true;
			  			document.getElementById("doInsertLink").disabled = true;
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
			  			document.getElementById("doInsertLink").disabled = false;
			  }

		//メール未登録時にメール関連項目選択不可
		document.getElementById("mgFlg").disabled = true;
		document.getElementById("mgFlg").checked = false;
		document.getElementById("enqFlg").disabled = true;
		document.getElementById("enqFlg").checked = false;
		document.getElementById("mailNullFlg").value = true;
	}

}

/**
 *	会員番号の存在チェック関数【登録画面用】
 */
var chkKyaKaiinNo01701 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01701Page_ajaxChkKyaKaiinNo(res){
		if(true == res){
		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "すでに登録されている会員番号です。";
		  document.getElementById("doInsert").disabled = true;
 			document.getElementById("doInsertLink").disabled = true;
		  document.getElementById("ngKyaKaiin").value = "NG";
		}else{
		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
		  document.getElementById("ngKyaKaiin").value = '';
		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) && '' == document.getElementById("kyaMailAddress").value){
			  			document.getElementById("doInsert").disabled = true;
			  			document.getElementById("doInsertLink").disabled = true;
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
			  			document.getElementById("doInsertLink").disabled = false;
			  }
		}
	}
	if('' != document.getElementById("kyaKaiinNo").value){
		//パラメータ設定
	  var p = {"chkKyaKaiinNo":document.getElementById("kyaKaiinNo").value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01701Page_ajaxChkKyaKaiinNo, p);
	}else{
		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
		  document.getElementById("ngKyaKaiin").value = '';
		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) && '' == document.getElementById("kyaMailAddress").value){
			  			document.getElementById("doInsert").disabled = true;
			  			document.getElementById("doInsertLink").disabled = true;
			  	 }else{
			  			document.getElementById("doInsert").disabled = false;
			  			document.getElementById("doInsertLink").disabled = false;
			  }
	}

}

/**
 *	顧客名の存在チェック関数【編集画面用】
 */
var chkKyaName01705 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01705Page_ajaxChkKyaNameKojin(res){
		if(true == res){
		  document.getElementById("chkKyaNameMessage").innerHTML = "";//「すでに登録されている名前です。」と「警告」を表示していたが紛らわしいので「警告」を削除09-08-24matu
		  if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
		  			document.getElementById("doUpdate").disabled = true;
		  			document.getElementById("doUpdateLink").disabled = true;
		  	 }else{
		  			document.getElementById("doUpdate").disabled = false;
		  			document.getElementById("doUpdateLink").disabled = false;
		  }
		}else{
		  document.getElementById("chkKyaNameMessage").innerHTML = "";
		  if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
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
		   if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value || '' == document.getElementById("kyaMailAddress").value || '' == document.getElementById("kyaFurigana").value){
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
			if('NG' == document.getElementById("ngKyaKaiin").value  || '' == document.getElementById("kyaFurigana").value){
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
		  	if( 'NG' == document.getElementById("ngKyaKaiin").value || ( '' == kyamailAddress && '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value ) || '' == document.getElementById("kyaFurigana").value){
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


/**
 *	会員番号の存在チェック関数【編集画面用】
 */
var chkKyaKaiinNo01705 = function() {
	//Ajaxレスポンス
	function hmma_hmma017_hmma01705Page_ajaxChkKyaKaiinNo(res){
		if(true == res){
		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "すでに登録されている会員番号です。";
		  document.getElementById("doUpdate").disabled = true;
 			document.getElementById("doUpdateLink").disabled = true;
		  document.getElementById("ngKyaKaiin").value = "NG";
		}else{
		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
		  document.getElementById("ngKyaKaiin").value = '';
		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdateLink").disabled = true;
			  	 }else{
			  			document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdateLink").disabled = false;
			  }
		}
	}
	var kyaKaiinNo = document.getElementById("kyaKaiinNo").value;
	var kyaKaiinNoOld = document.getElementById("kyaKaiinNoOld").value;
	if( ('' != kyaKaiinNo) && ( kyaKaiinNo != kyaKaiinNoOld )){
		//パラメータ設定
	  var p = {"chkKyaKaiinNo":kyaKaiinNo};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01705Page_ajaxChkKyaKaiinNo, p);
	}else{
		  document.getElementById("chkKyaKaiinNoMessage").innerHTML = "";
		  document.getElementById("ngKyaKaiin").value = '';
		   	if('NG' == document.getElementById("ngKyaMailAddress").value || ( '' == document.getElementById("kyaNameSei").value && '' == document.getElementById("kyaNameMei").value && '' == document.getElementById("kyaMailAddress").value ) || '' == document.getElementById("kyaFurigana").value){
			  			document.getElementById("doUpdate").disabled = true;
			  			document.getElementById("doUpdateLink").disabled = true;
			  	 }else{
			  			document.getElementById("doUpdate").disabled = false;
			  			document.getElementById("doUpdateLink").disabled = false;
			  }
	}

}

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
		document.getElementById("doInsertLink").disabled = true;
		return;
	}

	if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value){
		document.getElementById("doInsert").disabled = true;
		document.getElementById("doInsertLink").disabled = true;
		return;
	}

	if('' != document.getElementById("kyaNameSei").value || '' != document.getElementById("kyaNameMei").value){
		document.getElementById("doInsert").disabled = false;
		document.getElementById("doInsertLink").disabled = false;
		return;
	}

	if('' != document.getElementById("kyaMailAddress").value){
		document.getElementById("doInsert").disabled = false;
		document.getElementById("doInsertLink").disabled = false;
		return;
	}

	document.getElementById("doInsert").disabled = true;
	document.getElementById("doInsertLink").disabled = true;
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

	if('NG' == document.getElementById("ngKyaKaiin").value || 'NG' == document.getElementById("ngKyaMailAddress").value){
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


// 関数のエントリー
$(function() {
	// コースチケット有効期限切れ
    $("#schCourseTicketsLimit").change(function() {
		changeCourceTicketsSearchEnable();
    });

	// コースチケット残枚数
    $("#schCourseTicketsRemnantCount").change(function() {
		changeCourceTicketsSearchEnable();
    });

	// チャージチケット有効期限切れ
    $("#schChargeTicketsLimit").change(function() {
		changeChargeTicketsSearchEnable();
    });

	// 来店動機グループ or 来店動機 切替
    $('input[name=includeChildBody:hmma01700Form:kyaDoukiCdCondKbn]:radio').change(function() {
		changeKyaDoukiCdCondKbn();
    });

	// 商品グループ or 商品 切替
    $('input[name=includeChildBody:hmma01700Form:schGoodsKbn]:radio').change(function() {
		changeSchGoodsKbn();
    });
});

/**
 * 商品グループ or 商品 切替
 * 未選択の項目を無効にする
 */
function changeSchGoodsKbn() {

	//商品グループ
	if ($('input[name=includeChildBody:hmma01700Form:schGoodsKbn]:checked').val() === '1') {

		$("#schGoodsGroup").removeAttr("disabled");
		$("#schGoodsGroup").removeClass("disabled");

		$("#gdsGoodsLink").attr("disabled", "true");
		$("#gdsGoodsLink").removeClass("btn_9c");
		$("#gdsGoodsLink").addClass("btn_9c_disabled");
		$("#gdsGoodsLinkImg").addClass("disabled");
		$("#cancelGoodsLink").removeClass("btn_9c");
		$("#cancelGoodsLink").addClass("btn_9c_disabled");
		$("#goodsTable").addClass("disabled");

	//商品
	} else {

		$("#gdsGoodsLink").removeAttr("disabled");
		$("#gdsGoodsLink").removeClass("btn_9c_disabled");
		$("#gdsGoodsLink").addClass("btn_9c");
		$("#gdsGoodsLinkImg").removeClass("disabled");
		$("#cancelGoodsLink").addClass("btn_9c");
		$("#cancelGoodsLink").removeClass("btn_9c_disabled");
		$("#goodsTable").removeClass("disabled");

		$("#schGoodsGroup").attr("disabled", "true" );
		$("#schGoodsGroup").addClass("disabled");
	}
}

/**
 * 来店動機グループ or 来店動機 切替
 * 未選択の項目を無効にする
 */
function changeKyaDoukiCdCondKbn() {

	//来店動機グループ
	if ($('input[name=includeChildBody:hmma01700Form:kyaDoukiCdCondKbn]:checked').val() === '1') {

		$("#kyaDoukiGroupCdCond").removeAttr("disabled");
		$("#kyaDoukiGroupCdCond").removeClass("disabled");
		$("#kyaDoukiCdCond").attr("disabled", "true" );
		$("#kyaDoukiCdCond").addClass("disabled");

	//来店動機
	} else {

		$("#kyaDoukiCdCond").removeAttr("disabled");
		$("#kyaDoukiCdCond").removeClass("disabled");
		$("#kyaDoukiGroupCdCond").attr("disabled", "true" );
		$("#kyaDoukiGroupCdCond").addClass("disabled");
	}
}

/**
 * コースチケット検索の有効／無効切替【顧客検索用】
 */
function changeCourceTicketsSearchEnable() {
	var valSchCourseTicketsLimit = $("#schCourseTicketsLimit").val();
	var valSchCourseTicketsRemnantCount = $("#schCourseTicketsRemnantCount").val();
	if( ( "" === valSchCourseTicketsLimit) && ("" === valSchCourseTicketsRemnantCount) ) {
		$("[name=schCourseTicketsMultiLabel]").css("color","silver");
		$("#schCourseTicketsMultiFlg").attr("disabled", "true" );
		$("[name=schCourseTicketsMultiFlgTitle]").addClass("disabled");
	} else {
		$("[name=schCourseTicketsMultiLabel]").css("color","");
		$("#schCourseTicketsMultiFlg").removeAttr("disabled");
		$("[name=schCourseTicketsMultiFlgTitle]").removeClass("disabled");
	}
}

/**
 * チャージチケット検索の有効／無効切替【顧客検索用】
 */
function changeChargeTicketsSearchEnable() {
	var valSchChargeTicketsLimit = $("#schChargeTicketsLimit").val();
	if( "" === valSchChargeTicketsLimit ) {
		$("[name=schChargeTicketsMultiLabel]").css("color","silver");
		$("#schChargeTicketsMultiFlg").attr("disabled", "true" );
		$("[name=schChargeTicketsMultiFlgTitle]").addClass("disabled");

	} else {
		$("[name=schChargeTicketsMultiLabel]").css("color","");
		$("#schChargeTicketsMultiFlg").removeAttr("disabled");
		$("[name=schChargeTicketsMultiFlgTitle]").removeClass("disabled");
	}
}

/**
 * 商品を選択する
 * 検索条件で「商品グループ」が選択されている場合は無効
 */
function openGoods01700() {

	if ($('input[name=includeChildBody:hmma01700Form:schGoodsKbn]:checked').val() === '2') {
		openGoods();
	}
}

/**
 * 商品選択を解除する
 * 検索条件で「商品グループ」が選択されている場合は無効
 */
function cancelGoods01700() {

	if ($('input[name=includeChildBody:hmma01700Form:schGoodsKbn]:checked').val() === '2') {
		cancelGoods();
	}
}
