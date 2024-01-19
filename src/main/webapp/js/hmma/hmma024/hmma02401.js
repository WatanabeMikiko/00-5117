
/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	//商品グループ設定
	changeTenpoGroup(true);
	//業務商品グループ設定
	changeTenpoGroupWork(true);

	//商品金額設定
	gdsGoodsPriceFlgCheck();
	//ポイント設定
	gdsPointFlgCheck();
	//アプローチ商品設定
	approachSettingFlgCheck();
	//トータル時間算出設定
	totalTimeFlgCheck();
	//業務商品紐付設定
	goodsWorkLinkFlgCheck();
	//商品説明設定
	selectDiscriptionTxtType();

	//ポイント設定
	if(document.getElementById('gddPointKbn0').checked == true){
		pk0Click();
	}else if(document.getElementById('gddPointKbn1').checked == true){
		pk1Click();
//	}else if(document.getElementById('gddPointKbn2').checked == true){
//		pk2Click();
	}
	document.getElementById('insuranceFlag0').checked = true;

//	document.getElementById('gddPriceInputFlg2').checked = true;

	initTextArea("sdGoodsTextHtml", 500, 200);

	initTextArea("goodsText", 790, 600);
	initTextArea("gdsFooterFreeSpace", 790, 120);

//	// 売上区分変更イベント
//	$("#goodsSalesKbn").bind("change", function() {
//		// 売上区分(技術)
//		var GOODS_SALES_KBN_TECH=1;
//		var selVal = $('#goodsSalesKbn :selected').val();
//		if(GOODS_SALES_KBN_TECH == selVal) {
//			$('#workTimeInputTable').css('display', 'block');
//		} else {
//			$('#workTimeInputTable').css('display', 'none');
//		}
//	});

	// 作業時間 表示設定
	workTimeFlgCheck();

	// Live Members 表示設定
	liveMembersDispCheck();

	// 仕入先 表示設定
	gdsSupplierFlgCheck();

	// 仕入先（業務用） 表示設定
	gwSupplierFlgCheck();

	// 商品原価（業務用） 表示設定
	gwGoodsCostFlgCheck();

	// ラジオボタンを金額に設定し金額入力欄を enable ただし focus は 商品名 とする。
	//document.getElementById('gddPriceInputFlg0').checked = true;
	//document.getElementById('gddGoodsPrice').disabled = false;
//上記	document.getElementById('gddPriceInputFlg0').checked = true; を実行すると「会計時入力」にし、他画面から戻った時に「会計時入力」が解除されるのでコメントにした。

	//商品基本情報タブ表示ならばフォーカス移動
	if (selIdx == 0) {
    	document.getElementById('goodsName').focus();
	}

	//商品区分の変更
	goodsSalesKbnOnClick($("#goodsSalesKbn").val());

 	//チケット（回数券）区分の設定
	changeGdsTicketKbn();
  //コースチケット利用可能日数チェックによる入力制限
  limitDaysFlgCheck();
  //チャージチケット利用可能日数チェックによる入力制限
  chargeLimitDaysFlgCheck();
  //月額利用券の利用日数を確認して制限を入力.
　 subscriptionUsageCountFlagCheck();


	//画像と説明タブの初期表示
	var selIdx = 0;
	if (document.getElementById('ecTabDisp').value == 'true') {
			selIdx = document.getElementById('selectedTabIndex').value;
			if (selIdx == null) {
				selIdx = 0;
			} else {
				selIdx = parseInt(selIdx);
			}
			$("#tabs").tabs('select', selIdx);
			document.getElementById('ecTabDisp').value = "false";
	}

	//「特定機材を選択する」画面からの戻りならば特定機材タブを表示
	if (document.getElementById('equipmentTabFlg').value == 'true') {
			selIdx = document.getElementById('selectedTabIndex').value;
			if (selIdx == null) {
				selIdx = 0;
			} else {
				selIdx = parseInt(selIdx);
			}
			$("#tabs").tabs('select', selIdx);
			document.getElementById('equipmentTabFlg').value = 'false';
	}

	//「店舗ごとに設定」画面からの戻りならばその他機能タブを表示
	if (document.getElementById('otherTabFlg').value == 'true') {
			selIdx = document.getElementById('selectedTabIndex').value;
			if (selIdx == null) {
				selIdx = 0;
			} else {
				selIdx = parseInt(selIdx);
			}
			$("#tabs").tabs('select', selIdx);
			document.getElementById('otherTabFlg').value = 'false';
	}
	//コースチケット特定機材の設定範囲
	if ($('#gdsTicketKbn').val() == '1') {
		if (document.getElementById('goodsEquipmentSettingFlg0').checked == true) {
			goodsEquipmentSettingFlgCheck('0');
		} else if (document.getElementById('goodsEquipmentSettingFlg1').checked == true) {
			goodsEquipmentSettingFlgCheck('1');
		}
	}
	//月間チケット特定機材の設定範囲
	if ($('#gdsTicketKbn').val() == '5') {
		if (document.getElementById('mmgoodsEquipmentSettingFlg0').checked == true) {
			mmgoodsEquipmentSettingFlgCheck('0');
		} else if (document.getElementById('mmgoodsEquipmentSettingFlg1').checked == true) {
			mmgoodsEquipmentSettingFlgCheck('1');
		}
	}

	//商品工程入力不可
	$("#dspMoneyDivision").removeClass("kamehameha");
	$("#dspMoneyDivision").addClass("kamehameha");

	//一般技術
	if ((GOODS_SALES_KBN_TECH == $("#goodsSalesKbn").val() && $('#gdsTicketKbn').val() == '0' && document.getElementById("gdsGoodsPriceFlg0").checked)
		|| (GOODS_SALES_KBN_TECH == $("#goodsSalesKbn").val() && $('#gdsTicketKbn').val() == '1' && document.getElementById("gdsGoodsPriceFlg0").checked)) {

		//商品工程入力可
		$("#dspMoneyDivision").removeClass("kamehameha");
	}

	// コースチケット会計時入力チェックによる入力制限
	ticketAccountInputFlgCheck();

	checkOptionGoods();

	$("#goodsName").focus();
	$(window).scrollTop(0);
}

/**
 * 売上区分が変更されたときの処理
 */
var changeGoodsSalesKbn = function(goodsSalesKbn){

	//技術
	if(GOODS_SALES_KBN_TECH == goodsSalesKbn) {

		//予約タイトル表示
		$("#reservation_title").removeClass("kamehameha");

		$('#workTimeInputTable').css('display', 'table-row');
		$('#supplierSelectTable').css('display', 'none');
		//サービス表示区分
		$('#gdsServiceDispKbnSelectTable').css('display', 'table-row');
		//帳票区分
		$('#gdsReportKbnSelectTable').css('display', 'table-row');



	} else {

		//予約タイトル非表示
		$("#reservation_title").addClass("kamehameha");

		$('#workTimeInputTable').css('display', 'none');
		$('#supplierSelectTable').css('display', 'table-row');
		//サービス表示区分
		$('#gdsServiceDispKbnSelectTable').css('display', 'none');
		//帳票区分
		$('#gdsReportKbnSelectTable').css('display', 'none');

	}

	//技術又は店販の場合と業務の場合で処理を分ける
	if(goodsSalesKbn == GOODS_SALES_KBN_TECH || goodsSalesKbn == GOODS_SALES_KBN_SELL){
		//商品基本情報タブの技術・店販商品向け項目の表示
		$("#tab1TechSell").css("display","");
		$("#tab7TechSell").css("display","");
		//商品基本情報タブの業務商品向け項目の非表示
		$("#tab1Work").css("display","none");
		$("#tab7Work").css("display","none");
		//技術・店販商品向け登録ボタン表示
		$("#insertTechSell").css("display","");
		//業務商品向け登録ボタン非表示
		$("#insertWork").css("display","none");
		//商品基本情報タブを選択
		$("#tabs").tabs("select",0);

		//タブの表示
		if (goodsSalesKbn == GOODS_SALES_KBN_TECH) {
			//技術
			$("#tabs").tabs("option","disabled",[]);
		} else {
			//店販売
			$("#tabs").tabs("option","disabled",[2]);	//特定機材
		}
	}else if(goodsSalesKbn == GOODS_SALES_KBN_WORK){
		//商品基本情報タブの技術・店販商品向け項目の非表示
		$("#tab1TechSell").css("display","none");
		$("#tab7TechSell").css("display","none");
		//商品基本情報タブの業務商品向け項目の表示
		$("#tab1Work").css("display","");
		$("#tab7Work").css("display","");
		if($("#authBrowseCost").val() == "true"){
			$("#goodsWorkRowOfCost").css("display","");
		}else{
			$("#goodsWorkRowOfCost").css("display","none");
		}
		//技術・店販商品向け登録ボタン非表示
		$("#insertTechSell").css("display","none");
		//業務商品向け登録ボタン表示
		$("#insertWork").css("display","");
		//商品基本情報タブを選択
		$("#tabs").tabs("select",0);
		//商品基本情報タブ以外を非表示
		$("#tabs").tabs("option","disabled",[1,2,3,5]);
	}
	//店販以外の場合は商品金額を入力可（チケットで入力不可にしているので戻す）
	if(GOODS_SALES_KBN_SELL != goodsSalesKbn){

		$("#gdsGoodsPriceFlg0").attr("disabled", false);
		$("#gdsGoodsPriceFlg1").attr("disabled", false);

		$("#gddPriceInputFlg0").attr("disabled", false);
		$("#gddPriceInputFlg1").attr("disabled", false);

		$("#gddGoodsPrice").attr("readonly", false);
		$("#gddGoodsPrice").attr("disabled", false);

	} else {
		changeGdsTicketKbn();
	}
}

/**
 * 店舗グループ選択時処理
 */
var changeTenpoGroup = function(onloadFlg) {

	if(typeof onloadFlg == "undefined")onloadFlg = false;

	if(!onloadFlg){
	  if (window.confirm('所属店舗グループを変更すると、店舗ごとに設定した\n商品金額、アプローチ商品はクリアされます。よろしいですか？') == false) {
	  	//変更前に戻す
	  	$('#tenpoGroup').val($('#tenpoGroup\\-30').val());
	  	return;
	  }
	}

	//変更前のデータを更新
	$('#tenpoGroup\\-30').val($('#tenpoGroup').val());


	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroup(res){

		var goodsGroup = document.getElementById("goodsGroup");

		for(var i = goodsGroup.length - 1; i >= 0; i--) {
			goodsGroup.options[i] = null;
		}

		if (res.length == 0) {
		  document.getElementById("changeTenpoGroupMessage").innerHTML = "商品グループが登録されていません。";
		} else {
		  document.getElementById("changeTenpoGroupMessage").innerHTML = "";
		}

		for(var i = 0; i < res.length; i++) {
			goodsGroup.options[goodsGroup.length] = new Option(res[i].label, res[i].value);
			//選択中商品グループが存在する場合はその商品グループを選択状態にする
			if(document.getElementById("goodsGroupSelected").value == res[i].value){
				document.getElementById("goodsGroup").selectedIndex = i;
			}
		}

		changeGoodsGroup();
	}

	//パラメータ設定
	var p = {"changeTenpoGroupNo":document.getElementById('tenpoGroup').value};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroup, p);

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupPointSystemGoods(res){

		if (res == true) {
			$("#pointSystemGoodsDisp").css("display", "block");
		} else {
			$("#pointSystemGoodsDisp").css("display", "none");
			$("input[name=includeChildBody:hmma02401Form:gdsPointFlg]").val(["0"]);
			$("input[name=includeChildBody:hmma02401Form:gddPointKbn]").val(["0"]);
			$("#gddManualPoint").val("");
		}
	}
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupPointSystemGoods, p);

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupSameGoodsWorkList(res){
		var length = res.length ;
		var sameGoodsWork_select = document.getElementById("sameGoodsWork") ;

		while(sameGoodsWork_select.lastChild) {
			sameGoodsWork_select.removeChild(sameGoodsWork_select.lastChild);
		}

		for(var i=0 ; i < length ; i++) {
			sameGoodsWork_select.options[i] = new Option(res[i].label, res[i].value);
		}
	}
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupSameGoodsWorkList, p);

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupSetExGoodsId(res){
		$("#excludeGoodsId").val(res);
	}

	if ($("#tenpoGroup option:selected").text() != "全店") {
		//サーバロジックをコール
		Kumu.Ajax.executeTeedaAjax(
				hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupSetExGoodsId,
				{"changeTenpoGroupNo":document.getElementById('tenpoGroup').value, "tenpoGroupNameHid":encodeURI($("#tenpoGroup :selected").text())},
				Kumu.Ajax.RESPONSE_TYPE_TEXT);
	}

	//商品金額の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("gdsGoodsPriceFlg0").checked = true;
		document.getElementById("gdsGoodsPriceFlg1").checked = false;
	}
	gdsGoodsPriceFlgCheck();

	//アプローチ商品の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("gdsApproachFlg0").checked = true;
		document.getElementById("gdsApproachFlg1").checked = false;
	}
	approachSettingFlgCheck();

	//トータル時間算出の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("totalTimeFlg0").checked = true;
		document.getElementById("totalTimeFlg1").checked = false;
	}
	totalTimeFlgCheck();

	//業務商品紐付の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("goodsWorkLinkFlg0").checked = true;
		document.getElementById("goodsWorkLinkFlg1").checked = false;
	}
	goodsWorkLinkFlgCheck();

	//ポイント設定の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("gdsPointFlg0").checked = true;
		document.getElementById("gdsPointFlg1").checked = false;
	}
	gdsPointFlgCheck();

	//仕入先設定の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("gdsSupplierFlg0").checked = true;
		document.getElementById("gdsSupplierFlg1").checked = false;
	}
	gdsSupplierFlgCheck();

	if ($('#optionGoodsEnable').val()=="true") {
		// オプション商品の削除
		if(!onloadFlg){
			$("#schTenpoGroupNo").val($('#tenpoGroup').val());
			document.getElementById("optionCheck").checked = false;

			var Tbe = document.getElementById("taiouGoodsTable");
			Tr = Tbe.getElementsByTagName("tr");
			for(i=0; i<Tr.length; i++){
				Tr[i].style.display = "none";
			}
			checkOptionGoods();

			$("#goodsGroupDeleteFlg").val(true);
		}
	}

	// 「全店」以外は除外店舗選択ボタン非表示
	if ($("#tenpoGroup option:selected").text() == "全店") {
		$("#excludeShopBtn").css("display", "");
		$("#excludeShopList").css("display", "");
	}else{
		$("#excludeShopBtn").css("display", "none");
		$("#excludeShopList").css("display", "none");
	}
	$("#tenpoGroupNameHid").val($("#tenpoGroup option:selected").text());
}

/**
 *	商品名の存在チェック関数【登録画面用】
 */
var chkGoodsName = function() {

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChkGoodsName(res){
		if(true == res){
		  document.getElementById("chkGoodsNameMessage").innerHTML = "すでに登録されている商品名です。";
		}else{
		  document.getElementById("chkGoodsNameMessage").innerHTML = "";
		}
	}
	if('' != document.getElementById('goodsName').value){
		//パラメータ設定
	  var p = {"chkGoodsName":document.getElementById('goodsName').value,"schGoodsGroup":document.getElementById('goodsGroupSelected').value};
	  //サーバロジックをコール
	  Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChkGoodsName, p);
	}else{
		  document.getElementById("chkGoodsNameMessage").innerHTML = "";
	}
}

/**
 * デザイン変更に伴い、入力チェックが引っ掛かるため
 * （変更前はdisabledの制御がされていない、また必須項目の為）
 * 登録処理の前に一時的にdisabledを無効にする
 */
function beforInsertDisabledCtrl () {

	// 商品ごとの作業時間チェック
	if(1 == $('select#goodsSalesKbn :selected').val()) {
		if(document.getElementById('workTimeFlg0').checked) {
			// 一括
			var hhSelected = $('select#workTimeHh :selected').val();
			var mmSelected = $('select#workTimeMm :selected').val();

			if(0 > hhSelected && 0 <= mmSelected) {
				alert("作業時間(時間)を指定してください。");
				$('select#workTimeHh').focus();
				return false;
			}
			if(0 <= hhSelected && 0 > mmSelected) {
				alert("作業時間(分)を指定してください。");
				$('select#workTimeMm').focus();
				return false;
			}

			if(0 == hhSelected && 0 == mmSelected) {
				alert("作業時間を指定してください。");
				$('select#workTimeHh').focus();
				return false;
			}
		}
	}

	// 登録処理
	linkSubmit('doInsert');

	return true;
}

var initTextArea = function(elementsId, argWidth, argHeight) {

		var htmlEditWidth;
		//テキストエディタの生成
    tinyMCE.init({
        theme : "advanced",
        mode : "exact",
//        elements : "goodsText",
        elements : elementsId,
        plugins : "emoji,tellink,telunlink",
        width: argWidth,
        height: argHeight,
        theme_advanced_toolbar_location : "top",
    //    theme_advanced_layout_manager : "SimpleLayout",
        theme_advanced_toolbar_align : "left",
        theme_advanced_buttons1 : "fontsizeselect,separator,bold,italic,underline,forecolor",
        theme_advanced_buttons2 : "cut,copy,paste,undo,redo,separator,link,unlink,justifyleft,justifycenter,justifyright,separator,code,emoji,tellink,telunlink",
        theme_advanced_buttons3 : "",
				theme_advanced_font_sizes : "1,2,3,4,5,6,7",
    		font_size_style_values: "1,2,3,4,5,6,7",
        //nowrap : false,
        nowrap : true,
				force_br_newlines : true,
				popup_scrollbars : true,
        theme_advanced_blockformats : "p,div,h1,h2,h3,h4,h5,h6,pre,blockquote,code",
        theme_advanced_layout_manager : "SimpleLayout",
    		editor_selector : "tinymceEditor",
    		content_css : "../../../css/pop/userComment.css",
    		convert_fonts_to_spans : false,
				handle_event_callback : "myHandleEvent",
				convert_urls : false,
				invalid_elements : "input",
				extended_valid_elements : "marquee[height|width|behavior|direction|scrolldelay|scrollamount|hspace|vspace|loop]",
        language    : "ja"            // 日本語対応
    });
    //myForm.popUserComment.wrap = 'hard';

}

function myHandleEvent(e) {

 	if ((e.type == "click")) {
		tinyMCE.triggerSave();
 	}

	return true; // Continue handling
}

function imageFileDellinkSubmit( btnId, imageUrl ) {

	document.getElementById("delImageFileUrl").value = imageUrl;
	document.getElementById( btnId ).click();
}

/**
 * 作業時間 一括・店舗ごとチェック
 */
var workTimeFlgCheck = function () {
	if(document.getElementById('workTimeFlg0').checked) {
		// 一括
		$("#workTimeCheckTr00").removeClass("kamehameha");
		$("#workTimeCheckTr00").addClass("displayRow");
		$("#workTimeCheckTr01").removeClass("displayRow");
		$("#workTimeCheckTr01").addClass("kamehameha");
		$("#lastReservationTimeCheckTr00").removeClass("kamehameha");
		$("#lastReservationTimeCheckTr00").addClass("displayRow");
	} else {
		// 店舗ごと
		$("#workTimeCheckTr01").removeClass("kamehameha");
		$("#workTimeCheckTr01").addClass("displayRow");
		$("#workTimeCheckTr00").removeClass("displayRow");
		$("#workTimeCheckTr00").addClass("kamehameha");
		$("#lastReservationTimeCheckTr00").removeClass("displayRow");
		$("#lastReservationTimeCheckTr00").addClass("kamehameha");
	}
}

/**
 * Live Members 一括・店舗ごとチェック
 */
var liveMembersDispCheck = function () {
	if($("#gdsServiceDispFlg0").attr('checked')) {
		// 一括
		$("#liveMembersCheck0").removeClass("kamehameha");
		$("#liveMembersCheck0").addClass("displayRow");
		$("#liveMembersCheck1").removeClass("displayRow");
		$("#liveMembersCheck1").addClass("kamehameha");
	} else {
		// 店舗ごと
		$("#liveMembersCheck1").removeClass("kamehameha");
		$("#liveMembersCheck1").addClass("displayRow");
		$("#liveMembersCheck0").removeClass("displayRow");
		$("#liveMembersCheck0").addClass("kamehameha");
	}
}

/**
 * 店舗グループ選択時処理（業務商品用）
 */
var changeTenpoGroupWork = function(onloadFlg) {

	//変更前のデータを更新
	$('#tenpoGroupWork\\-30').val($('#tenpoGroupWork').val());

	//パラメータ設定
	var p = {"changeTenpoGroupNo":document.getElementById("tenpoGroupWork").value};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupWork, p);

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupWork(res){

		var goodsGroupWork = document.getElementById("goodsGroupWork");

		for(var i = goodsGroupWork.length - 1; i >= 0; i--) {
			goodsGroupWork.options[i] = null;
		}

		if (res.length == 0) {
			document.getElementById("changeTenpoGroupWorkMessage").innerHTML = "商品グループが登録されていません。業務用商品グループの登録は<a onclick=\"linkSubmit('doHmma02426');\">こちら</a>";
			document.getElementById("goodsGroupWork").style.display = "none";
			document.getElementById("changeTenpoGroupWorkMessage").style.display = "";
		} else {
			document.getElementById("changeTenpoGroupWorkMessage").innerHTML = "";
			document.getElementById("goodsGroupWork").style.display = "";
			document.getElementById("changeTenpoGroupWorkMessage").style.display = "none";
		}

		for(var i = 0; i < res.length; i++) {
			goodsGroupWork.options[goodsGroupWork.length] = new Option(res[i].label, res[i].value);
			//選択中商品グループが存在する場合はその商品グループを選択状態にする
			if(document.getElementById("goodsGroupWorkSelected").value == res[i].value){
				document.getElementById("goodsGroupWork").selectedIndex = i;
			}
		}

		changeGoodsGroupWork();
	}

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupSameGoodsSellList(res){
		var length = res.length ;
		var sameGoodsSell_select = document.getElementById("sameGoodsSell") ;

		while(sameGoodsSell_select.lastChild) {
			sameGoodsSell_select.removeChild(sameGoodsSell_select.lastChild);
		}

		for(var i=0 ; i < length ; i++) {
			sameGoodsSell_select.options[i] = new Option(res[i].label, res[i].value);
		}
	}
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChangeTenpoGroupSameGoodsSellList, p);

	//仕入先設定の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("gwSupplierFlg0").checked = true;
		document.getElementById("gwSupplierFlg1").checked = false;
	}
	gwSupplierFlgCheck();

	//商品原価設定の設定範囲を一括
	if(!onloadFlg){
		document.getElementById("gwGoodsCostFlg0").checked = true;
		document.getElementById("gwGoodsCostFlg1").checked = false;
	}
	gwGoodsCostFlgCheck();

	// 「全店」以外は除外店舗選択ボタン非表示
	if ($("#tenpoGroupWork option:selected").text() == "全店") {
		$("#excludeBusinessUseShopBtn").css("display", "");
		$("#excludeBusinessUseShopList").css("display", "");
	}else{
		$("#excludeBusinessUseShopBtn").css("display", "none");
		$("#excludeBusinessUseShopList").css("display", "none");
	}
	$("#tenpoGroupWorkNameHid").val($("#tenpoGroupWork option:selected").text());
}

/**
 * 業務商品グループ選択時処理
 */
var changeGoodsGroupWork = function(){
	document.getElementById("goodsGroupWorkSelected").value = document.getElementById("goodsGroupWork").value;
}

/**
 * 同一販売商品選択時処理
 */
var changeSameGoodsSell = function(){
	document.getElementById("sameGoodsSellSelected").value = document.getElementById("sameGoodsSell").value;
}

/**
 * 同一店販商品選択時処理
 */
var changeSameGoodsWork = function(){
	document.getElementById("sameGoodsWorkSelected").value = document.getElementById("sameGoodsWork").value;
}

/**
 * 業務商品名の存在チェック関数【登録画面用】
 */
var chkGoodsWorkName = function() {

	if("" != document.getElementById("goodsWorkName").value){
		//パラメータ設定
		var p = {"chkGoodsName":document.getElementById("goodsWorkName").value,"schGoodsGroup":document.getElementById("goodsGroupWorkSelected").value};
		//サーバロジックをコール
		Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02401Page_ajaxChkGoodsWorkName, p);
	}else{
		document.getElementById("chkGoodsWorkNameMessage").innerHTML = "";
	}

	//Ajaxレスポンス
	function hmma_hmma024_hmma02401Page_ajaxChkGoodsWorkName(res){
		if(true == res){
			document.getElementById("chkGoodsWorkNameMessage").innerHTML = "すでに登録されている商品名です。";
		}else{
			document.getElementById("chkGoodsWorkNameMessage").innerHTML = "";
		}
	}
}

/**
 * コースチケット特定機材の設定範囲クリック
 */
var goodsEquipmentSettingFlgCheck = function(goodsEquipmentSettingFlg){

	//特定機材の設定範囲を変える
	//一括
	if (goodsEquipmentSettingFlg == '0') {
		$("#courseTicketsDetailsDtoItems").addClass("kamehameha");
		$("#hmma024A5CourseSumUp").removeClass("kamehameha");

	//施術ごと
	} else if (goodsEquipmentSettingFlg == '1') {
		$("#hmma024A5CourseSumUp").addClass("kamehameha");
		$("#courseTicketsDetailsDtoItems").removeClass("kamehameha");

	}
}

/**
 * 月間チケット特定機材の設定範囲クリック.
 */
var mmgoodsEquipmentSettingFlgCheck = function(mmgoodsEquipmentSettingFlg){

	//特定機材の設定範囲を変える
	//一括
	if (mmgoodsEquipmentSettingFlg == '0') {
		$("#monthlyMembershipFeeGoodsDetailsDtoItems").addClass("kamehameha");
		$("#hmma024A5MonthlySumUp").removeClass("kamehameha");

	//施術ごと
	} else if (mmgoodsEquipmentSettingFlg == '1') {
		$("#hmma024A5MonthlySumUp").addClass("kamehameha");
		$("#monthlyMembershipFeeGoodsDetailsDtoItems").removeClass("kamehameha");

	}
}

/**
 * 商品コード自動発行ボタンクリック
 */
var gdsPublicGoodsCdClick = function(){
	if(document.getElementById("goodsGroup").value != ""){
		var goodsGroupArray = document.getElementById("goodsGroupFixedValueNotSetList").value.split(",");
		for(var i in goodsGroupArray){
			if(document.getElementById("goodsGroup").value == goodsGroupArray[i]){
				window.alert("商品グループの固定値が商品コード設定ページで記入されていません。\n商品コード設定ページにて商品グループの固定値を記入する事をおすすめします。");
			}
		}
		linkSubmit("doGdsPublicGoodsCd");
	}else{
		window.alert("商品グループが選択されていません。");
	}

}

/**
 * 商品コード自動発行ボタンクリック（業務商品）
 */
var gwPublicGoodsCdClick = function(){
	if(document.getElementById("goodsGroupWork").value != ""){
		var goodsGroupArray = document.getElementById("goodsGroupFixedValueNotSetList").value.split(",");
		for(var i in goodsGroupArray){
			if(document.getElementById("goodsGroupWork").value == goodsGroupArray[i]){
				window.alert("商品グループの固定値が商品コード設定ページで記入されていません。\n商品コード設定ページにて商品グループの固定値を記入する事をおすすめします。");
			}
		}
		linkSubmit("doGwPublicGoodsCd");
	}else{
		window.alert("商品グループが選択されていません。");
	}

}

//商品選択画面
function openGoods(){

	if(document.getElementById("mcGoodsId").disabled) return;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	src = "../hmma026/hmma02615.html?schTenpoGroup=" + $("#schTenpoGroupNo").val()
				+ "&excludeGoodsId=" +  $("#excludeGoodsId").val();
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="' + src + '&newwindow=true"' + ' frameborder="0"/>';
	$("#goodsListModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#goodsListModal').lightbox_me({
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
function callBackGoodsListModal(gdsGoodsId) {

	$("#mcGoodsId").val(gdsGoodsId);
	$('#doGoodsSet').click()
}

function checkOptionGoods(){

	if (document.getElementById("optionCheck") == null) return;

	var dispStr = "none";
	var dispBol = true

	if(document.getElementById("optionCheck").checked==true){
		dispStr = "";
		dispBol = false;
		document.getElementById("taiouGoodsSelectLnk").className = "fleft btn btn_9c";

	}else{
		document.getElementById("taiouGoodsSelectLnk").className = "fleft btn btn_9c_disabled";
	}

	document.getElementById("taiouGoodsOpen").style.display = dispStr;
	document.getElementById("mcGoodsId").disabled = dispBol;
	document.getElementById("doGoodsSet").disabled = dispBol;
	if($("#goodsGroupDeleteFlg").val()=="false") {
		var Tbe = document.getElementById("taiouGoodsTable");
		Tr = Tbe.getElementsByTagName("tr");
		for(i=0; i<Tr.length; i++){
			Tr[i].style.display = dispStr;
		}
	}
}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02616 = function(goodsId, tenpoGroup) {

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
		window.open('../hmma026/hmma02616.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&schTenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

/**
 * 商品説明の入力切替
 */
 var selectDiscriptionTxtType = function () {

	 //テキスト形式
	if(document.getElementById('sdGoodsTextKbn0').checked)
	{
		$("#type_text").removeClass("kamehameha");
		$("#type_text").addClass("displayRow");
		$("#type_html").removeClass("displayRow");
		$("#type_html").addClass("kamehameha");

	//html形式
	}else{
		$("#type_html").removeClass("kamehameha");
		$("#type_html").addClass("displayRow");
		$("#type_text").removeClass("displayRow");
		$("#type_text").addClass("kamehameha");

	}
}

