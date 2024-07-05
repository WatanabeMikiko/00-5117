$(document).ready(function(){

	$("#import_prompt").click( function() {
		showPrompt();
	});

	$(".selchk").click( function() {
		var strVar = $(this).attr("id");
		var strConv = strVar.replace("selectFlg", "kokyakuCd");

		addUpdateTarget01707(document.getElementById(strConv).value, $(this).attr("checked") );
	});

    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

    // コースチケットの検索の有効/無効
    changeCourceTicketsSearchEnable();

    // チャージチケットの検索の有効/無効
    changeChargeTicketsSearchEnable();

    // 顧客グループ複数選択設定
	$JQ_1_11_1("#kokyakuGroupCodeCond").multiselect({
		  selectedList: 5
	});


	//期限切れ間近 期限切れ間近 ラジオの可否設定
	changeSchMemberRankLimitFlg();

	//期限切れ間近 ラジオ 日後に期限切れテキストの可否設定
	changeSchMemberRankLimitNoticeKbn();

	// 会員有効期間（開始）Datepickerの設定
	$('#rankLimitStartDate').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

	// 会員有効期間（終了）Datepickerの設定
	$('#rankLimitEndDate').datepicker({
		  showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"開始日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});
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

//一括項目登録確認
function insConfirm( koumoku ){

return window.confirm( '「' + koumoku + '」に登録します。よろしいですか？');

}

//一括項目登録確認
function delConfirm( koumoku ){

return window.confirm( '「' + koumoku + '」から解除します。よろしいですか？');

}

//一括項目登録確認
function onConfirm( koumoku ){

return window.confirm( '「' + koumoku + '」をＯＮにします。よろしいですか？');

}

//一括項目登録確認
function offConfirm( koumoku ){

return window.confirm( '「' + koumoku + '」をＯＦＦにします。よろしいですか？');

}
function upKyaTantouConfirm(){

 var tanTou =	document.getElementById("kyaTantouCd").value

	if( null == tanTou || '' == tanTou ){
		return window.confirm( '「担当者」を解除します。よろしいですか？');
	}else{
		return window.confirm( '「担当者」を登録します。よろしいですか？');
	}

}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

/*
 * [顧客グループ]を設定のチェックで設定内容を表示する
 */
function dspKokyakuGroupCode() {

	if (document.getElementById("setKokyakuGroupCodeFlg").checked) {
		document.getElementById("kokyakuGroupCode").style.display = "";
	} else {
		document.getElementById("kokyakuGroupCode").style.display = "none";
	}

}

/*
 * [メルマガ/ステップメール配信の対象者とする]を設定のチェックで設定内容を表示する
 */
function dspKyaMgFlg() {

	if (document.getElementById("setKyaMgFlg").checked) {
		document.getElementById("kyaMgFlgDiv").style.display = "";
	} else {
		document.getElementById("kyaMgFlgDiv").style.display = "none";
	}

}
/*
 * [アフターフォローメール配信の対象者とする]を設定のチェックで設定内容を表示する
 */
function dspKyaAfmailFlg() {

	if (document.getElementById("setKyaAfmailFlg").checked) {
		document.getElementById("kyaAfmailFlgDiv").style.display = "";
	} else {
		document.getElementById("kyaAfmailFlgDiv").style.display = "none";
	}

}
/*
 * [ニュースレター配信の対象者とする]を設定のチェックで設定内容を表示する
 */
function dspKyaNlmailFlg() {

	if (document.getElementById("setKyaNlmailFlg").checked) {
		document.getElementById("kyaNlmailFlgDiv").style.display = "";
	} else {
		document.getElementById("kyaNlmailFlgDiv").style.display = "none";
	}

}
/*
 * [アンケート通知の対象者とする]を設定のチェックで設定内容を表示する
 */
function dspKyaEnqFlg() {

	if (document.getElementById("setKyaEnqFlg").checked) {
		document.getElementById("kyaEnqFlgDiv").style.display = "";
	} else {
		document.getElementById("kyaEnqFlgDiv").style.display = "none";
	}

}
/*
 * [担当者]を設定のチェックで設定内容を表示する
 */
function dspKyaTantouCd() {

	if (document.getElementById("setKyaTantouCdFlg").checked) {
		document.getElementById("kyaTantouCd").style.display = "";
	} else {
		document.getElementById("kyaTantouCd").style.display = "none";
	}

}

/*
 * [所属店舗]を設定のチェックで設定内容を表示する
 */
function dspKokyakuOfficeItems() {

	if (document.getElementById("setKokyakuOfficeItemsFlg").checked) {
		document.getElementById("dspKokyakuOffice").style.display = "";
	} else {
		document.getElementById("dspKokyakuOffice").style.display = "none";
	}

}

/*
 * [会員ランク]を設定のチェックで設定内容を表示する
 */
function dspMemberRank() {

	if ($("#customizeMemberRankFlg").val() == "true") {
		if (document.getElementById("setMemberRankFlg").checked) {
			document.getElementById("dspMemberRank").style.display = "";
		} else {
			document.getElementById("dspMemberRank").style.display = "none";
		}

	}

}

function moveDisplayPosition() {
	if (document.getElementById('afterAllChkProc').value == "true") {
		location.href = "#afterAllchk";
	}
}

var addUpdateTarget01707 = function(selCd, blnVal) {
	function hmma_hmma017_hmma01707Page_ajaxAddKokyakuAtonece(res){};

	var selectedKokyakuCd = selCd;
	var blnTarget = blnVal;

	//パラメータ設定
	var p = {"selectedKokyakuCd":selectedKokyakuCd, "blnTarget":blnTarget };
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01707Page_ajaxAddKokyakuAtonece, p);
}

function allcheckId01707(obj)
{
	var wkbool;
	if(obj.checked){
		wkbool = true;
	}else{
		wkbool = false;
	}

	linkSubmit("doItemsAllCheck");
}

function checkKokyakuCnt(){

 var cnt =	document.getElementById("allDataCnt-1").value

	if( cnt == '0' ){
		alert( '対象となる顧客データを検索してください。');
		return false;
	}else{
		return setting2Confirm();
	}

}

//関数のエントリー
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

	//期限切れ間近 期限切れ間近 ラジオの可否設定
    $("#schMemberRankLimitFlg").change(function() {
		changeSchMemberRankLimitFlg();
    });

	//期限切れ間近 ラジオ 日後に期限切れテキストの可否設定
    $("input[name='includeChildBody:hmma01707Form:schMemberRankLimitNoticeKbn']:radio").change(function() {
    	changeSchMemberRankLimitNoticeKbn();
    });

});

/**
 * コースチケット検索の有効／無効切替【顧客検索用】
 */
function changeCourceTicketsSearchEnable() {
	var valSchCourseTicketsLimit = $("#schCourseTicketsLimit").val();
	var valSchCourseTicketsRemnantCount = $("#schCourseTicketsRemnantCount").val();
	if( ( "" === valSchCourseTicketsLimit) && ("" === valSchCourseTicketsRemnantCount) ) {
		$("[name=schCourseTicketsMultiLabel]").css("color","silver");
		$("#schCourseTicketsMultiFlg").attr("disabled", "true" );
	} else {
		$("[name=schCourseTicketsMultiLabel]").css("color","");
		$("#schCourseTicketsMultiFlg").removeAttr("disabled");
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
	} else {
		$("[name=schChargeTicketsMultiLabel]").css("color","");
		$("#schChargeTicketsMultiFlg").removeAttr("disabled");
	}
}


/**
 * 期限切れ間近 チェック
 * 期限切れ間近 ラジオの可否設定
 */
function changeSchMemberRankLimitFlg() {

	//有効
	if ($("#schMemberRankLimitFlg").is(':checked')) {

		$("[name=schMemberRankLimitNoticeKbnTitle]").removeClass("disabled");
		$("[name$='schMemberRankLimitNoticeKbn']").removeAttr("disabled");

		//デフォルト設定
		if ($('input[name="includeChildBody:hmma01707Form:schMemberRankLimitNoticeKbn"]:checked').val() != '1'
			&& $('input[name="includeChildBody:hmma01707Form:schMemberRankLimitNoticeKbn"]:checked').val() != '2' ) {
			$('input[name="includeChildBody:hmma01707Form:schMemberRankLimitNoticeKbn"]').val(["1"]);
		}

		changeSchMemberRankLimitNoticeKbn();

	//無効
	} else {
		$("[name=schMemberRankLimitNoticeKbnTitle]").addClass("disabled");
		$("[name$='schMemberRankLimitNoticeKbn']").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").attr('disabled','disabled');

	}
}

/**
 * 期限切れ間近 ラジオ
 * 日後に期限切れテキストの可否設定
 */
function changeSchMemberRankLimitNoticeKbn() {

	//会員ランクごとに設定した日付で絞込み
	if ($('input[name="includeChildBody:hmma01707Form:schMemberRankLimitNoticeKbn"]:checked').val() === '1') {

		$("#schMemberRankLimitOverDay").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").addClass("disabled");

	//日後に期限切れ
	} else {

		$("#schMemberRankLimitOverDay").removeAttr("disabled");
		$("#schMemberRankLimitOverDay").removeClass("disabled");
	}
}
