/**
 * ready
 */
$(document).ready(function(){
    // 日付時刻の入力オブジェクトの設定
    settingJqueryDatePicker();

    // コースチケットの検索の有効/無効
    changeCourceTicketsSearchEnable();

    // チャージチケットの検索の有効/無効
    changeChargeTicketsSearchEnable();

	//期限切れ間近 期限切れ間近 ラジオの可否設定
	changeSchMemberRankLimitFlg();

	//期限切れ間近 ラジオ 日後に期限切れテキストの可否設定
	changeSchMemberRankLimitNoticeKbn();

});

/**
 * 日付時刻の入力オブジェクトの設定
 */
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

/*
 * pageNo:表示するページ
 */
function initTableRow(pageNo)
{
	//配信リストのクリア
	clearTable(pageNo);

	//Ajaxレスポンス
	function hmma_hmma090_hmma090M9Page_ajaxInitSelectedList(res){
		initTable(res);
	}

  var p = {"tmpNowPageNum":currentPageNo};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090M9Page_ajaxInitSelectedList, p);

}

/**
 * 個別指定リストへ追加
 */
function addTableRow(companyCd, kokyakuCd)
{
	//Ajaxレスポンス
	function hmma_hmma090_hmma090M9Page_ajaxAddSelectedList(res){
		addTable(res);
	}

	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //テンポラリ配信リストに1件追加
  Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090M9Page_ajaxAddSelectedList, p);

	//追加ボタンを使用不可にする
	disableAddButton(companyCd, kokyakuCd);

}

/**
 * 個別指定リストから削除
 */
function delTableRow(companyCd, kokyakuCd) {

	//Ajaxレスポンス
	function hmma_hmma090_hmma090M9Page_ajaxDelSelectedList(res){
		//配信リストの再作成
		replaceTable(res);
	}
	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //テンポラリ配信リストから1件削除
  Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090M9Page_ajaxDelSelectedList, p);

	//追加ボタンを使用可能にする
	ableAddButton(companyCd, kokyakuCd);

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
    $("input[name='includeChildBody:hmma090M9Form:schMemberRankLimitNoticeKbn']:radio").change(function() {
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

//選択済み顧客テーブルに一行追加
//select_kokyaku.jsのオーバーライド
function appendTableRow(dto) {

	//会社コード
	var coCd = dto.companyCd;
	//顧客コード
	var kyaCd = dto.kokyakuCd;
	//氏名
	var kyaName = dto.kyaName;
	if (kyaName == null) {
		kyaName = "";
	}
	var tableElement = document.getElementById(tableId)
//	tableElement.style.width = "98.35%";
//  var tbodyElement = tableElement.getElementsByTagName("tbody")[0];
	var tbodyElement = document.createElement("tbody");
  tableElement.appendChild(tbodyElement);
  var trElement = document.createElement("tr");
  trElement.id = "expkorow";
	trElement.name = coCd+"_"+kyaCd;

	var tcnt = tableElement.rows.length;
	if (tcnt % 2) {
	  trElement.className = "even";
	} else {
	  trElement.className = "table_alt";
	}

	//trElement.className = "even";


	//除外ボタン
  var tdElement1 = document.createElement("td");
  tdElement1.style.width = "1px";
  //tdElement1.style.background = "#ff0000";
  tdElement1.className = "mgButtonTd";
  tdElement1.align = "left";
  var btnElement1 = document.createElement("input");
  btnElement1.id = "del:0";
  btnElement1.setAttribute('type', 'button');
  //btnElement1.setAttribute('value', '除外');
  btnElement1.className = "exclusionButtonMG";
  btnElement1.onclick = function() {
       delTableRow(coCd, kyaCd);
  };
  tdElement1.appendChild(btnElement1);

 	//顧客名
  var tdElement4 = document.createElement("td");
  var tdElementP4 = document.createElement("p");
  tdElementP4.className = "mgListTd";
  tdElement4.align = "left";
  var textNode4 = document.createTextNode(kyaName);
  tdElement4.appendChild(tdElementP4);
  tdElementP4.appendChild(textNode4);

  trElement.appendChild(tdElement1);
  trElement.appendChild(tdElement4);
  tbodyElement.appendChild(trElement);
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
		if ($('input[name="includeChildBody:hmma090M9Form:schMemberRankLimitNoticeKbn"]:checked').val() != '1'
			&& $('input[name="includeChildBody:hmma090M9Form:schMemberRankLimitNoticeKbn"]:checked').val() != '2' ) {
			$('input[name="includeChildBody:hmma090M9Form:schMemberRankLimitNoticeKbn"]').val(["1"]);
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
	if ($('input[name="includeChildBody:hmma090M9Form:schMemberRankLimitNoticeKbn"]:checked').val() === '1') {

		$("#schMemberRankLimitOverDay").attr("disabled", "true" );
		$("#schMemberRankLimitOverDay").addClass("disabled");

	//日後に期限切れ
	} else {

		$("#schMemberRankLimitOverDay").removeAttr("disabled");
		$("#schMemberRankLimitOverDay").removeClass("disabled");
	}
}