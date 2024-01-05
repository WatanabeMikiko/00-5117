/**
 * ポイント設定ラジオボタン（設定なし）押下時処理
 */
var pk0Click = function(fn, idx){
	var preId = getPreId(fn, idx);
}

/**
 * ポイント設定ラジオボタン（自動）押下時処理
 */
var pk1Click = function(fn, idx){
	var preId = getPreId(fn, idx);
}

/**
 * 商品グループ選択時処理
 */
var changeGoodsGroup = function(){
	document.getElementById('goodsGroupSelected').value = document.getElementById('goodsGroup').value;
}

/**
 * リスト内のIDの先頭部分を生成
 *
 */
var getPreId = function(fn, idx) {

 	var preId = '';

 	if (idx != null) {
 		preId = 'includeChildBody:' + fn + ':goodsDetailsItems:' + idx + ":";
 	}

 	return preId;
}

/**
 * 商品金額、会計時に入力するチェック
 *
 */
 var gddPriceInputFlgCheck =  function (fn, idx) {
 	var preId = getPreId(fn, idx);
	if(document.getElementById(preId + 'gddPriceInputFlg1').checked){
		document.getElementById(preId + 'gddGoodsPrice').disabled = true;
		document.getElementById(preId + 'gddGoodsPrice').value = '';
	}else{
		document.getElementById(preId + 'gddGoodsPrice').disabled = false;
		try {
			//チケットの場合は金額を入力しないのでフォーカス当てない
			if (!(GOODS_SALES_KBN_TECH == $("#goodsSalesKbn").val() && $("#gdsTicketKbn").val() != '0')) {
				document.getElementById(preId + 'gddGoodsPrice').focus();
			}

		} catch (e) {
			//ieだとonloadでエラーになるから無視
		}
	}
}

/**
 * 商品金額、一括・店舗ごとチェック
 */
 var gdsGoodsPriceFlgCheck = function () {
	if(document.getElementById('gdsGoodsPriceFlg0').checked) {
		$("#gdsGoodsPriceCheckTr00").removeClass("kamehameha");
		$("#gdsGoodsPriceCheckTr00").addClass("displayRow");
		$("#gdsGoodsPriceCheckTr01").removeClass("displayRow");
		$("#gdsGoodsPriceCheckTr01").addClass("kamehameha");
		$("#gdsGoodsPriceCheckTr02").removeClass("kamehameha");
		$("#gdsGoodsPriceCheckTr02").addClass("displayRow");

		gddPriceInputFlgCheck();
	}else{
		$("#gdsGoodsPriceCheckTr01").removeClass("kamehameha");
		$("#gdsGoodsPriceCheckTr01").addClass("displayRow");
		$("#gdsGoodsPriceCheckTr00").removeClass("displayRow");
		$("#gdsGoodsPriceCheckTr00").addClass("kamehameha");
		$("#gdsGoodsPriceCheckTr02").removeClass("displayRow");
		$("#gdsGoodsPriceCheckTr02").addClass("kamehameha");
	}

	//商品工程入力不可
	$("#dspMoneyDivision").removeClass("kamehameha");
	$("#dspMoneyDivision").addClass("kamehameha");

	//一般技術
	if(GOODS_SALES_KBN_TECH == $("#goodsSalesKbn").val() && ($('#gdsTicketKbn').val() == '0' || $('#gdsTicketKbn').val() == '1') && document.getElementById("gdsGoodsPriceFlg0").checked){

		//商品工程入力可
		$("#dspMoneyDivision").removeClass("kamehameha");
	}
}

/**
 * アプローチ商品、一括・店舗ごとチェック
 */
 var approachSettingFlgCheck = function () {

	if(document.getElementById('gdsApproachFlg0').checked)
	{
		$("#approachSettingCheckTr00").removeClass("kamehameha");
		$("#approachSettingCheckTr00").addClass("displayRow");
		$("#approachSettingCheckTr01").removeClass("displayRow");
		$("#approachSettingCheckTr01").addClass("kamehameha");

	}else{
		$("#approachSettingCheckTr01").removeClass("kamehameha");
		$("#approachSettingCheckTr01").addClass("displayRow");
		$("#approachSettingCheckTr00").removeClass("displayRow");
		$("#approachSettingCheckTr00").addClass("kamehameha");

	}
}

/**
 * トータル時間算出、一括・店舗ごとチェック
 */
var totalTimeFlgCheck = function () {

	if ($("#totalTimeCheckTr00").length == 0) {
		return;
	}

	if(document.getElementById('totalTimeFlg0').checked){
		$("#totalTimeCheckTr00").removeClass("kamehameha");
		$("#totalTimeCheckTr00").addClass("displayRow");
		$("#totalTimeCheckTr01").removeClass("displayRow");
		$("#totalTimeCheckTr01").addClass("kamehameha");
	}else{
		$("#totalTimeCheckTr01").removeClass("kamehameha");
		$("#totalTimeCheckTr01").addClass("displayRow");
		$("#totalTimeCheckTr00").removeClass("displayRow");
		$("#totalTimeCheckTr00").addClass("kamehameha");
	}
}

/**
 * 業務商品紐付、一括・店舗ごとチェック
 */
var goodsWorkLinkFlgCheck = function () {

	if ($("#goodsWorkLinkCheckTr00").length == 0) {
		return;
	}

	if(document.getElementById('goodsWorkLinkFlg0').checked){
		$("#goodsWorkLinkCheckTr00").removeClass("kamehameha");
		$("#goodsWorkLinkCheckTr00").addClass("displayRow");
		$("#goodsWorkLinkCheckTr01").removeClass("displayRow");
		$("#goodsWorkLinkCheckTr01").addClass("kamehameha");
	}else{
		$("#goodsWorkLinkCheckTr01").removeClass("kamehameha");
		$("#goodsWorkLinkCheckTr01").addClass("displayRow");
		$("#goodsWorkLinkCheckTr00").removeClass("displayRow");
		$("#goodsWorkLinkCheckTr00").addClass("kamehameha");
	}
}

/**
 * ポイント、一括・店舗ごとチェック
 */
 var gdsPointFlgCheck = function () {
	if(document.getElementById('gdsPointFlg0').checked){
		$("#gdsPointCheckTr00").removeClass("kamehameha");
		$("#gdsPointCheckTr00").addClass("displayRow");
		$("#gdsPointCheckTr01").removeClass("displayRow");
		$("#gdsPointCheckTr01").addClass("kamehameha");
	}else{
		$("#gdsPointCheckTr01").removeClass("kamehameha");
		$("#gdsPointCheckTr01").addClass("displayRow");
		$("#gdsPointCheckTr00").removeClass("displayRow");
		$("#gdsPointCheckTr00").addClass("kamehameha");
	}
}

/**
 * 仕入先 一括・店舗ごとチェック
 */
var gdsSupplierFlgCheck = function () {

	//技術以外で呼ばれた場合は存在しない項目なので終了
	if($("#gdsSupplierFlg0").size() == 0){
		return;
	}

	if(document.getElementById("gdsSupplierFlg0").checked) {
		// 一括
		$("#gdsSupplierCheckTr00").removeClass("kamehameha");
		$("#gdsSupplierCheckTr00").addClass("displayRow");
		$("#gdsSupplierCheckTr01").removeClass("displayRow");
		$("#gdsSupplierCheckTr01").addClass("kamehameha");
	} else {
		// 店舗ごと
		$("#gdsSupplierCheckTr01").removeClass("kamehameha");
		$("#gdsSupplierCheckTr01").addClass("displayRow");
		$("#gdsSupplierCheckTr00").removeClass("displayRow");
		$("#gdsSupplierCheckTr00").addClass("kamehameha");
	}
}

/**
 * 仕入先（業務用） 一括・店舗ごとチェック
 */
var gwSupplierFlgCheck = function () {
	if(document.getElementById("gwSupplierFlg0").checked) {
		// 一括
		$("#gwSupplierCheckTr00").removeClass("kamehameha");
		$("#gwSupplierCheckTr00").addClass("displayRow");
		$("#gwSupplierCheckTr01").removeClass("displayRow");
		$("#gwSupplierCheckTr01").addClass("kamehameha");
	} else {
		// 店舗ごと
		$("#gwSupplierCheckTr01").removeClass("kamehameha");
		$("#gwSupplierCheckTr01").addClass("displayRow");
		$("#gwSupplierCheckTr00").removeClass("displayRow");
		$("#gwSupplierCheckTr00").addClass("kamehameha");
	}
}

/**
 * 商品原価（業務用） 一括・店舗ごとチェック
 */
var gwGoodsCostFlgCheck = function () {
	if(document.getElementById("gwGoodsCostFlg0").checked) {
		// 一括
		$("#gwGoodsCostFlgCheckTr00").removeClass("kamehameha");
		$("#gwGoodsCostFlgCheckTr00").addClass("displayRow");
		$("#gwGoodsCostFlgCheckTr01").removeClass("displayRow");
		$("#gwGoodsCostFlgCheckTr01").addClass("kamehameha");
	} else {
		// 店舗ごと
		$("#gwGoodsCostFlgCheckTr01").removeClass("kamehameha");
		$("#gwGoodsCostFlgCheckTr01").addClass("displayRow");
		$("#gwGoodsCostFlgCheckTr00").removeClass("displayRow");
		$("#gwGoodsCostFlgCheckTr00").addClass("kamehameha");
	}
}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02410 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma02410.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * アプローチ商品一覧ウインドウの呼び出し
 */
var callHmma02473 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma02473.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 顧客グループごと商品金額一覧ウインドウの呼び出し
 */
var callHmma02424 = function(goodsId) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;

	winName =
		window.open('../hmma024/hmma02424.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * ポイント一覧ウインドウの呼び出し
 */
var callHmma02411 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = window.open('../hmma024/hmma02411.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup="' + tenpoGroup + '"',
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * セール一覧ウインドウの呼び出し
 */
var callHmma02412 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = window.open('../hmma024/hmma02412.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup="' + tenpoGroup + '"',
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * タイムセール一覧ウインドウの呼び出し
 */
var callHmma02413 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = window.open('../hmma024/hmma02413.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 作業時間ウインドウの呼び出し
 */
var callHmma02415 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma02415.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 仕入先ウインドウの呼び出し
 */
var callHmma02419 = function(goodsId, tenpoGroup, goodsSalesKbn) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;

	var goodsIdParameter;
	if(goodsSalesKbn == GOODS_SALES_KBN_WORK){
		winName =
			window.open('../hmma024/hmma02419.html' +
				'?newwindow=true' +
				'&goodsWorkId=' + goodsId +
				'&tenpoGroup=' + tenpoGroup +
				'&goodsSalesKbn=' + goodsSalesKbn,
				winName,features);
	}else{
		winName =
			window.open('../hmma024/hmma02419.html' +
				'?newwindow=true' +
				'&goodsId=' + goodsId +
				'&tenpoGroup=' + tenpoGroup +
				'&goodsSalesKbn=' + goodsSalesKbn,
				winName,features);
	}
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 工程一覧ウインドウの呼び出し
 */
var callHmma024A7 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma024A7.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}
}

/**
 * SD物販プレビュー
 */
var callHmma02468 = function() {

	$('#sdGoodsTextErrors').html( "" );

	var tiTextInput = $('#sdGoodsText').val();
	if( hm_validator_length( tiTextInput, 80 ) == false ) {
		$('#sdGoodsTextErrors').html( "[お奨め店販商品説明]入力できる文字数（80文字）を超えています。" );
		return;
	}

	var w		=1024;
	var h		=768;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = window.open('../hmma024/hmma02468.html' +
			'?newwindow=true' +
			'&goodsId=' + "aa" +
			'&tenpoGroup=' + "bb",
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * Live Membersへの表示設定ウインドウの呼び出し
 */
var callHmma02428 = function(goodsId) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma02428.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * @param officeCd
 * @param termId
 * @param smmfgNo
 */
var callHmma024F2 = function(officeCd, termId, smmfgNo) {

	var w		=1400;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=yes,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = window.open('../hmma024/hmma024F2.html?newwindow=true&officeCd=' + officeCd + '&termId=' + termId + '&smmfgNo=' + smmfgNo, winName,features);
	if (window.focus) {
		winName.focus();
	}
}
/**
 * @param officeCd
 * @param termId
 * @param smmfgNo
 */
var callHmma024E6A1 = function(officeCd, termId, smmfgNo) {

	var w		=900;
	var h		=555;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=yes,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName = window.open('../hmma024/hmma024E6A1.html?newwindow=true&officeCd=' + officeCd + '&termId=' + termId + '&smmfgNo=' + smmfgNo, winName,features);
	if (window.focus) {
		winName.focus();
	}
}

//ページ遷移
function movePage024(
	appId, btnId, page, clkPrevBlockFlg, clkPrevFlg,
	clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum ){

	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevBlockFlg' + appId ).value = clkPrevBlockFlg;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkNextBlockFlg' + appId ).value = clkNextBlockFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

//定数
//売上区分(技術)
var GOODS_SALES_KBN_TECH = "1";
//売上区分(店販)
var GOODS_SALES_KBN_SELL = "2";
//売上区分(業務)
var GOODS_SALES_KBN_WORK = "3";

/**
 * チケット（回数券）区分の設定
 */
var changeGdsTicketKbn = function(){

	$("#gdsGoodsPriceFlg0").attr("disabled", false);
	$("#gdsGoodsPriceFlg1").attr("disabled", false);

	$("#gddPriceInputFlg0").attr("disabled", false);
	$("#gddPriceInputFlg1").attr("disabled", false);

	$("#gddGoodsPrice").attr("readonly", false);
	$("#gddGoodsPrice").attr("disabled", false);

	//技術以外
	if(GOODS_SALES_KBN_TECH != $("#goodsSalesKbn").val()){
			$("#courseTicketsDisp").css("display", "none");
			$("#chargeTicketsDisp").css("display", "none");
			$("#subscription_block").css("display", "none");
			$("#insuranceStatus").css("display", "none");
			return;
	}

	//店販・業務用フィールドを非表示にする
	$("#sameGoodsSellDisp").css("display", "none");
	$("#sameGoodsWorkDisp").css("display", "none");

	//チケット以外
	if ($('#gdsTicketKbn').val() == '0') {

		$("#courseTicketsDisp").css("display", "none");
		$("#chargeTicketsDisp").css("display", "none");
		$("#subscription_block").css("display", "none");
		$("#tenpanDisp").css("display", "block");		//その他機能の売上管理項目を表示

		$("#tabs").tabs("enable", 2);	//特定機材

	//コースチケット
	} else if ($('#gdsTicketKbn').val() == '1') {

		$("#courseTicketsDisp").css("display", "table-row");
		$("#chargeTicketsDisp").css("display", "none");
		$("#subscription_block").css("display", "none");
		$("#tenpanDisp").css("display", "block");		//その他機能の売上管理項目を非表示

			//商品金額を「一括」入力にする
		$("#gdsGoodsPriceFlg0").attr("checked", true);
		$("#gdsGoodsPriceFlg1").attr("checked", false);
		gdsGoodsPriceFlgCheck();

		if(!$("#ticketAccountInputFlg").attr("checked")) {
			$("#gddPriceInputFlg0").attr("checked", true);
			$("#gddPriceInputFlg1").attr("checked", false);
		}
		gddPriceInputFlgCheck();
		//商品金額を入力不可
		$("#gdsGoodsPriceFlg0").attr("disabled", true);
		$("#gdsGoodsPriceFlg1").attr("disabled", true);

		$("#gddPriceInputFlg0").attr("disabled", true);
		$("#gddPriceInputFlg1").attr("disabled", true);

		$("#gddGoodsPrice").val($("#totalAvailablePrice-30").val());
		$("#gddGoodsPrice").attr("readonly", true);
		$("#gddGoodsPrice").attr("disabled", true);

		if ($("#ticketAccountInputFlg").attr('checked')) {
			$("#tabs").tabs("disable", 2);	//特定機材
		} else {
			$("#tabs").tabs("enable", 2);	//特定機材
		}

	//チャージチケット
	} else if ($('#gdsTicketKbn').val() == '2') {
		$("#courseTicketsDisp").css("display", "none");
		$("#chargeTicketsDisp").css("display", "table-row");
		$("#subscription_block").css("display", "none");
		$("#tenpanDisp").css("display", "none");		//その他機能の売上管理項目を非表示

		//商品金額を「一括」入力にする
		$("#gdsGoodsPriceFlg0").attr("checked", true);
		$("#gdsGoodsPriceFlg1").attr("checked", false);
		gdsGoodsPriceFlgCheck();
		//会計時に入力
		$("#gddPriceInputFlg0").attr("checked", false);
		$("#gddPriceInputFlg1").attr("checked", true);
		gddPriceInputFlgCheck();

		//商品金額を入力不可
		$("#gdsGoodsPriceFlg0").attr("disabled", true);
		$("#gdsGoodsPriceFlg1").attr("disabled", true);

		$("#gddPriceInputFlg0").attr("disabled", true);
		$("#gddPriceInputFlg1").attr("disabled", true);

		$("#gddGoodsPrice").attr("readonly", true);
		$("#gddGoodsPrice").attr("disabled", true);

		$("#tabs").tabs("disable", 2);	//特定機材

	//月会費
	} else if ($('#gdsTicketKbn').val() == '5') {

		$("#courseTicketsDisp").css("display", "none");
		$("#chargeTicketsDisp").css("display", "none");
		$("#subscription_block").css("display", "table-row");
		$("#tenpanDisp").css("display", "none");//その他機能の売上管理項目を非表示

		//商品金額を「一括」入力にする
		$("#gdsGoodsPriceFlg0").attr("checked", true);
		$("#gdsGoodsPriceFlg1").attr("checked", false);
		gdsGoodsPriceFlgCheck();

		gddPriceInputFlgCheck();
		//商品金額を入力不可
		$("#gdsGoodsPriceFlg0").attr("disabled", true);
		$("#gdsGoodsPriceFlg1").attr("disabled", true);

		$("#gddPriceInputFlg0").attr("disabled", true);
		$("#gddPriceInputFlg1").attr("disabled", true);

		$("#gddGoodsPrice").val($("#totalSubscriptionAvailablePrice-30").val());
		$("#gddGoodsPrice").attr("readonly", true);

		$("#tabs").tabs("enable", 2);	//特定機材
	}
}

/**
 * コースチケット利用可能日数チェックによる入力制限
 */
 var limitDaysFlgCheck =  function () {

	if (document.getElementById('limitDaysFlg0').checked) {
		document.getElementById('limitDays').disabled = true;
		document.getElementById('limitDays').value = '';
	} else {
		document.getElementById('limitDays').disabled = false;
		try {
			document.getElementById('limitDays').focus();
		} catch (e) {
			//ieだとonloadでエラーになるから無視
		}
	}
}

/**
 * 月会費
 */
 var subscriptionUsageCountFlagCheck =  function () {

	if (document.getElementById('subscriptionUsageCountFlag0').checked) {
		document.getElementById('usageFrequency').disabled = true;
		document.getElementById('usageFrequency').value = '';
	} else {
		document.getElementById('usageFrequency').disabled = false;
		try {
			document.getElementById('usageFrequency').focus();
		} catch (e) {
			//ieだとonloadでエラーになるから無視
		}
	}
}

/**
 * チャージチケット利用可能日数チェックによる入力制限
 */
 var chargeLimitDaysFlgCheck =  function () {

	if (document.getElementById('chargeLimitDaysFlg0').checked) {
		document.getElementById('chargeLimitDays').disabled = true;
		document.getElementById('chargeLimitDays').value = '';
	} else {
		document.getElementById('chargeLimitDays').disabled = false;
		try {
			document.getElementById('chargeLimitDays').focus();
		} catch (e) {
			//ieだとonloadでエラーになるから無視
		}
	}
}

/**
 * 商品区分の変更
 */
var goodsSalesKbnOnClick = function(goodsSalesKbn,initFlg) {

	//変更なしの場合、下記changeGoodsSalesKbnで確認メッセージが出るのを防ぐ
	if (goodsSalesKbn == $("#goodsSalesKbn").val()) {
		initFlg = true;
	}

	$("#goodsSalesKbn").val(goodsSalesKbn);

	//商品区分の変更による画面項目設定
	changeGoodsSalesKbn(goodsSalesKbn,initFlg);
	//チケット区分の変更による画面項目設定
	changeGdsTicketKbn();

	//技術
	if(GOODS_SALES_KBN_TECH == goodsSalesKbn){

		ticketKbnOnClick($("#gdsTicketKbn").val());
		if($('#gdsTicketKbn').val() == '1'){
			$("#tenpanDisp").css("display", "block");	//その他機能の売上管理項目を非表示

			// 最低施術間隔（日数）を表示
			$("#techItemDisp").css("display", "none");
		} else if($('#gdsTicketKbn').val() == '2'){
			$("#tenpanDisp").css("display", "none");	//その他機能の売上管理項目を非表示


			// 最低施術間隔（日数）を非表示
			$("#techItemDisp").css("display", "none");
		} else if($('#gdsTicketKbn').val() == '5'){
			$("#tenpanDisp").css("display", "none");	//その他機能の売上管理項目を非表示


			// 最低施術間隔（日数）を非表示
			$("#techItemDisp").css("display", "none");
		} else {
			$("#tenpanDisp").css("display", "block");	//その他機能の売上管理項目を表示

			// 最低施術間隔（日数）を非表示
			$("#techItemDisp").css("display", "");
		}
	//店販
	} else if(GOODS_SALES_KBN_SELL == goodsSalesKbn){
		$("#sameGoodsWorkDisp").css("display", "");

		$("#ticket_kbn_other").removeClass("stay");
		$("#ticket_kbn_course").removeClass("stay");
		$("#ticket_kbn_charge").removeClass("stay");
		$("#ticket_kbn_subscription").removeClass("stay");
		$("#genreShop").addClass("stay");

		//業務はあるときだけ
		if(0 < $("#goods_sales_kbn_work").size()){
			$("#genreUses").removeClass("stay");
		}

//		#2209対応のためコメントアウト
//		$("#medicalKbn").val("");
//		$("#medicalKbn").attr("disabled", "disabled");

		document.getElementById("gddGoodsCost").disabled = false;

		$("#receiptGroupingCd").val("－");
		$("#receiptGroupingCd").attr("disabled", "disabled");

		$("#tenpanDisp").css("display", "none");	//その他機能の売上管理項目を非表示

		// 最低施術間隔（日数）を非表示
		$("#techItemDisp").css("display", "none");

	//業務
	} else if(GOODS_SALES_KBN_WORK == goodsSalesKbn){
		$("#sameGoodsSellDisp").css("display", "");

		$("#tenpanDisp").css("display", "block");	//その他機能の売上管理項目を表示
		$("#genreShop").removeClass("stay");
		$("#ticket_kbn_other").removeClass("stay");
		$("#ticket_kbn_course").removeClass("stay");
		$("#ticket_kbn_charge").removeClass("stay");
		$("#ticket_kbn_subscription").removeClass("stay");

		//業務はあるときだけ
		if(0 < $("#goods_sales_kbn_work").size()){
			$("#genreUses").addClass("stay");
		}

		// 最低施術間隔（日数）を非表示
		$("#techItemDisp").css("display", "none");
	}

	//商品工程入力不可
	$("#dspMoneyDivision").removeClass("kamehameha");
	$("#dspMoneyDivision").addClass("kamehameha");

	//一般技術
	if(GOODS_SALES_KBN_TECH == $("#goodsSalesKbn").val() && $('#gdsTicketKbn').val() == '0' && document.getElementById("gdsGoodsPriceFlg0").checked
	|| GOODS_SALES_KBN_TECH == $("#goodsSalesKbn").val() && $('#gdsTicketKbn').val() == '1' && document.getElementById("gdsGoodsPriceFlg0").checked){

    	//商品工程入力可
    	$("#dspMoneyDivision").removeClass("kamehameha");
	}

}

/**
 * 店販：チケット区分の変更
 */
var ticketKbnOnClick = function(ticketKbn) {

	//初期値は「通常」
	if (ticketKbn == '') {
		ticketKbn = '0';
	}

	$("#gdsTicketKbn").val(ticketKbn);

	//チケット区分の変更による画面項目設定
	changeGdsTicketKbn();

	//商品工程入力不可
	$("#dspMoneyDivision").removeClass("kamehameha");
	$("#dspMoneyDivision").addClass("kamehameha");

	//通常
	if (ticketKbn == '0') {
		$("#genreShop").removeClass("stay");
		$("#ticket_kbn_other").addClass("stay");
		$("#ticket_kbn_course").removeClass("stay");
		$("#ticket_kbn_charge").removeClass("stay");
		$("#ticket_kbn_subscription").removeClass("stay");
		$("#insuranceStatus").css("display", "none");
		$("#subscription_block").css("display", "none");
		//業務はあるときだけ
		if(0 < $("#goods_sales_kbn_work").size()){
			$("#genreUses").removeClass("stay");
		}
		//商品工程の入力可
		if (document.getElementById("gdsGoodsPriceFlg0").checked) {
			$("#dspMoneyDivision").removeClass("kamehameha");
		}
		if ($('#gdsServiceDispKbn0:checked').length == 0 && $('#gdsServiceDispKbn1:checked').length == 0) {
			$("#gdsServiceDispKbn0").attr("checked", true);
		}

//		#2209対応のためコメントアウト
//		$("#medicalKbn").removeAttr("disabled");

		$("#receiptGroupingCd").removeAttr("disabled");

		// 最低施術間隔（日数）を表示
		$("#techItemDisp").css("display", "");

	//コースチケット
	} else if (ticketKbn == '1') {
		$("#genreShop").removeClass("stay");
		$("#ticket_kbn_other").removeClass("stay");
		$("#ticket_kbn_course").addClass("stay");
		$("#ticket_kbn_charge").removeClass("stay");
		$("#ticket_kbn_subscription").removeClass("stay");
		$("#insuranceStatus").css("display", "none");
		$("#subscription_block").css("display", "none");
		//業務はあるときだけ
		if(0 < $("#goods_sales_kbn_work").size()){
			$("#genreUses").removeClass("stay");
		}
		if ($('#gdsServiceDispKbn0:checked').length == 0 && $('#gdsServiceDispKbn1:checked').length == 0) {
			$("#gdsServiceDispKbn1").attr("checked", true);
		}

//		#2209対応のためコメントアウト
//		$("#medicalKbn").val("");
//		$("#medicalKbn").attr("disabled", "disabled");

		document.getElementById("gddGoodsCost").disabled = false;

		$("#receiptGroupingCd").val("－");
		$("#receiptGroupingCd").attr("disabled", "disabled");

		// 最低施術間隔（日数）を非表示
		$("#techItemDisp").css("display", "none");

	//チャージチケット
	} else if (ticketKbn == '2') {
		$("#genreShop").removeClass("stay");
		$("#ticket_kbn_other").removeClass("stay");
		$("#ticket_kbn_course").removeClass("stay");
		$("#ticket_kbn_charge").addClass("stay");
		$("#insuranceStatus").css("display", "table-row");
		$("#ticket_kbn_subscription").removeClass("stay");
		$("#subscription_block").css("display", "none");
		//業務はあるときだけ
		if(0 < $("#goods_sales_kbn_work").size()){
			$("#genreUses").removeClass("stay");
		}
		if ($('#gdsServiceDispKbn0:checked').length == 0 && $('#gdsServiceDispKbn1:checked').length == 0) {
			$("#gdsServiceDispKbn1").attr("checked", true);
		}

//		#2209対応のためコメントアウト
//		$("#medicalKbn").val("");
//		$("#medicalKbn").attr("disabled", "disabled");

		document.getElementById("gddGoodsCost").disabled = false;

		$("#receiptGroupingCd").val("－");
		$("#receiptGroupingCd").attr("disabled", "disabled");

		// 最低施術間隔（日数）を非表示
		$("#techItemDisp").css("display", "none");
	}

	//月会費
	else if (ticketKbn == '5') {
		$("#genreShop").removeClass("stay");
		$("#ticket_kbn_other").removeClass("stay");
		$("#ticket_kbn_course").removeClass("stay");
		$("#ticket_kbn_charge").removeClass("stay");
		$("#ticket_kbn_subscription").addClass("stay");
		$("#insuranceStatus").css("display", "none");
		$("#subscription_block").css("display", "");
		$("#courseTicketsDisp").css("display", "none");
		if (0 < $("#goods_sales_kbn_work").size()) {
			$("#genreUses").removeClass("stay");
		}

		if ($('#gdsServiceDispKbn0:checked').length == 0 && $('#gdsServiceDispKbn1:checked').length == 0) {
			$("#gdsServiceDispKbn1").attr("checked", true);
		}
		document.getElementById("gddGoodsCost").disabled = false;

		$("#receiptGroupingCd").val("－");
		$("#receiptGroupingCd").attr("disabled", "disabled");

		// 最低施術間隔（日数）を非表示
		$("#techItemDisp").css("display", "none");
	}

	//通常技術、コースチケットの場合のみ特定機材タブを表示
	//タブの表示
	if (ticketKbn != '2') {
		//通常技術、コースチケット
		//フレキシブルコースチケットの場合は特定技術タブ無効
		if (ticketKbn == 1) {
			if ($("#ticketAccountInputFlg").attr('checked')) {
				$("#tabs").tabs("disable", 2);	//特定機材
			}
		} else {
			$("#tabs").tabs("enable", 2);	//特定機材
		}

		//Monthly Membership
		if (ticketKbn == 5) {
			$("#tabs").tabs("enable", 2);	//特定機材
		}
	} else {
		//チャージチケット
		$("#tabs").tabs("disable", 2);	//特定機材
	}

	//特定機材の設定方法を変える
	//通常
	if (ticketKbn == '0') {
		//商品に対して設定
		$("#hmma024A5Course").addClass("kamehameha");
		$("#hmma024A5Goods").removeClass("kamehameha");
		$("#hmma024A5Monthly").addClass("kamehameha");
		$("#hmma024A6Monthly").addClass("kamehameha");

	//コースチケット
	} else if (ticketKbn == '1') {
		//施術に対して設定
		$("#hmma024A5Goods").addClass("kamehameha");
		$("#hmma024A5Course").removeClass("kamehameha");
		$("#hmma024A5Monthly").addClass("kamehameha");
		$("#hmma024A6Monthly").addClass("kamehameha");

	//月間チケッ
	}
	 else if (ticketKbn == '5') {
		//施術に対して設定
		$("#hmma024A5Goods").addClass("kamehameha");
		$("#hmma024A5Course").addClass("kamehameha");
		$("#hmma024A5Monthly").removeClass("kamehameha");
		$("#hmma024A6Monthly").removeClass("kamehameha");

	}
}

//チケット商品選択画面
function openTicketsGoodsList(gdsTicketKbn){

	// 他のモーダルの内容を破棄する。
	$("#kokyakuListModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="700px" src="../hmma024/hmma02479.html?newwindow=true&initFlg=true&schGdsTicketKbn02479=' + gdsTicketKbn + '" frameborder="0" scrolling="no" />';
	$("#ticketsGoodsListModal").html( html );

	// モーダル設定
	$('#ticketsGoodsListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackTicketsGoodsListModal(gdsGoodsId) {

	$("#ticketGoodsId").val(gdsGoodsId);
	linkSubmit('doSelectGoods');
}

//顧客検索
function openKokyakuList(){

	// 他のモーダルの内容を破棄する。
	$("#ticketsGoodsListModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="../hmma000/hmma00013.html?newwindow=true" frameborder="0" scrolling="no" />';
	$("#kokyakuListModal").html( html );

	// モーダル設定
	$('#kokyakuListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackKokyakuListModal(kokyakuCd, kokyakuName, kaiinNo, publicKaiinNo) {

	if(0 < $("#kokyakuCd-30").size()){
			$("#kokyakuCd-30").val(kokyakuCd);
	}
	if(0 < $("#kokyakuCd").size()){
			$("#kokyakuCd").val(kokyakuCd);
	}
	if(0 < $("#kyaName").size()){
			$("#kyaName").html(kokyakuName);
	}
	if(0 < $("#kyaName-30").size()){
			$("#kyaName-30").val(kokyakuName);
	}
	if(0 < $("#kaiinNo").size()){
			$("#kaiinNo").html(kaiinNo);
	}
	if(0 < $("#kaiinNo-30").size()){
			$("#kaiinNo-30").val(kaiinNo);
	}
	if(0 < $("#publicKaiinNo").size()){
		if (publicKaiinNo != "null") {
			$("#publicKaiinNo").html(publicKaiinNo);
		} else {
			$("#publicKaiinNo").html("");

		}
	}
	if(0 < $("#publicKaiinNo-30").size()){
		$("#publicKaiinNo-30").val(publicKaiinNo);
	}

	//顧客が選択されない場合がある
	if(0 < $("#kokyakuDsp").size()){
		$("#kokyakuDsp").css("display", "block");
	}
	if(0 < $("#noKokyakuDsp").size()){
		$("#noKokyakuDsp").css("display", "none");
	}

	$('#close').click()
}

/**
 * コースチケット会計時入力チェックによる入力制限
 */
 var ticketAccountInputFlgCheck =  function () {

	if (document.getElementById('ticketAccountInputFlg').checked) {
		document.getElementById('limitDaysFlg0').disabled = true;
		document.getElementById('limitDaysFlg1').disabled = true;
		document.getElementById('limitDays').disabled = true;
		document.getElementById('limitDays').value = '';

		document.getElementById('doHmma02470Link').disabled = true;
		document.getElementById('doHmma02470Link')
		$("#doHmma02470Link").addClass("btn_10c_disabled");
		$("#doHmma02470Link").removeClass("btn_10c");
		document.getElementById('doHmma02470').disabled = true;

		document.getElementById('courseGdsHandselMin').disabled = true;
		$("#gdsGoodsPriceFlg0").attr("disabled", false);
		$("#gdsGoodsPriceFlg1").attr("disabled", false);
		document.getElementById('gddPriceInputFlg0').checked = false;
		document.getElementById('gddPriceInputFlg1').checked = true;
		$("#gdsGoodsPriceFlg0").attr("disabled", true);
		$("#gdsGoodsPriceFlg1").attr("disabled", true);

		document.getElementById('doHmma02406cLink').disabled = false;
		$("#doHmma02406cLink").removeClass("btn_10c_disabled");
		$("#doHmma02406cLink").addClass("btn_10c");
		document.getElementById('doHmma02406c').disabled = false;

		$("#tabs").tabs("disable", 2);	//特定機材

	} else {
		document.getElementById('limitDaysFlg0').disabled = false;
		document.getElementById('limitDaysFlg1').disabled = false;
		document.getElementById('limitDays').disabled = false;

		document.getElementById('usageFrequency').disabled = false;

		document.getElementById('doHmma02470Link').disabled = false;
		$("#doHmma02470Link").removeClass("btn_10c_disabled");
		$("#doHmma02470Link").addClass("btn_10c");
		document.getElementById('doHmma02470').disabled = false;
		document.getElementById('courseGdsHandselMin').disabled = false;
		
		$("#gdsGoodsPriceFlg0").attr("disabled", false);
		$("#gdsGoodsPriceFlg1").attr("disabled", false);
		document.getElementById('gddPriceInputFlg0').checked = true;
		document.getElementById('gddPriceInputFlg1').checked = false;
		$("#gdsGoodsPriceFlg0").attr("disabled", true);
		$("#gdsGoodsPriceFlg1").attr("disabled", true);

		document.getElementById('doHmma02406cLink').disabled = true;
		document.getElementById('doHmma02406cLink')
		$("#doHmma02406cLink").addClass("btn_10c_disabled");
		$("#doHmma02406cLink").removeClass("btn_10c");
		document.getElementById('doHmma02406c').disabled = true;

		$("#tabs").tabs("enable", 2);	//特定機材
	}

	gddPriceInputFlgCheck();
}

//削除時の確認
 function deleteGoodsConfirm(){
   return window.confirm("削除します。よろしいですか？\n削除した商品は復元できません。");
 }

//チケット商品選択画面
 function openCourseTicketsGoodsList(gdsTicketKbn){

 	// 他のモーダルの内容を破棄する。
 	$("#kokyakuListModal").html("");

 	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
 	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="700px" src="../hmma024/hmma024E3.html?newwindow=true&initFlg=true&schGdsTicketKbn024E3=' + gdsTicketKbn + '" frameborder="0"/>';
 	$("#ticketsGoodsListModal").html( html );

 	// モーダル設定
 	$('#ticketsGoodsListModal').lightbox_me({
         centered : true,
         overlaySpeed : 0,
         lightboxSpeed : 0,
         closeSelector : "#close",
         closeClick : false
     });
 }

 /**
  * モーダル処理後のcallback関数
  */
 function callBackTicketsGoodsListModal(gdsGoodsId) {

 	$("#ticketGoodsId").val(gdsGoodsId);
 	linkSubmit('doSelectGoods');
 }

//更新時の確認
function cancelConfirm(){
  return window.confirm("取消します。よろしいですか？");
}

/**
 * 使用回数算出一覧ウインドウの呼び出し
 */
var callHmma024D7 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma024D7.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * トータル時間算出一覧ウインドウの呼び出し
 */
var callHmma024D8 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma024D8.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}
/**
 * 月会費入力の有効化
 *
 * @param id
 * @param maxValue
 * @returns
 */
function monthlySubscriptionInputValidate(id, maxValue){

	  if(($('#usageFrequency').val()!="") && ($('#usageFrequency').val()>99 ||  $('#usageFrequency').val()<1)){
	    	 $('#errorMsgusageFrequency').show();
	         $('#usageFrequency').val("");
	    }

	    if(($('#deadLine').val()!="") && ($('#deadLine').val()>31 ||  $('#deadLine').val()<1)){
	            $('#errorMsgdeadLine').show();
	            $('#deadLine').val("");
	                   
	    }
	    else if(($('#deadLine').val()!="") && ($('#deadLine').val()>31 ||  $('#deadLine').val()<30)){
	    	$('#errorMsgdeadError').show();
	    }
	    if(($('#salesPostingDate').val()!="") && ($('#salesPostingDate').val()>31 ||  $('#salesPostingDate').val()<1)){
	    	$('#errorMsgsalesPostingDates').show();
	    	 $('#salesPostingDate').val("");
	    }

}
/**
 * 業務商品紐付一覧ウインドウの呼び出し
 */
var callHmma024D9 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma024/hmma024D9.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&tenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}
