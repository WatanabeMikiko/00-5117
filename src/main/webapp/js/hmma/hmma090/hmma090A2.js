$(function(){

	//縦スクロール位置復元
	$(window).scrollTop($("#scrollWindowTopLast").val());

	//一括固定値の一覧の背景色を設定する（クラスで指定できないから）
	$("#pgnpCompanyFixedValueItems > tr:even > td").css("background", "#ffffff");
	$("#pgnpCompanyFixedValueItems > tr:odd > td").css("background", "#f6f6f3");

	//連番の表示切替
	numberKbnDispChange();

	$("#numberDigit").change(doUpdateLinkSubmit);
	$("#numberKbnCompany").change(doUpdateLinkSubmit);
	$("#numberKbnGoodsGroup").change(doUpdateLinkSubmit);

	$("#sequenceValue").change(updatePreview);
	$("input[id$=pgnpdSequenceValue]").change(updatePreview);
	$("input[id$=pgnpdFixedValue]").change(updatePreview);

	$("#sequenceValue").attr("maxlength",$("#numberDigit").val());
	$("input[id$=pgnpdSequenceValue]").attr("maxlength",$("#numberDigit").val());

	//部品コードの並び順設定
	setPartsCdOrder();

	$("#sortable1, #sortable2").sortable({
		connectWith: ".droptrue",
		placeholder: "ui-state-highlight",
		start: function(event, ui){
			$(".ui-state-highlight").append("<span class='btn_bg_left'/><span class='btn_bg_center'/><span class='btn_bg_right'/><span class='btn_dummy'/>");
			$(".ui-state-highlight").children(".btn_bg_center").width(ui.item.children(".btn_front_center").width());
		},
		update: setPartsCdOrder //並び順が変更されたら部品コードの並び順を再設定
	}).disableSelection();

});

/**
 * 画面の縦スクロール時に動作
 */
$(window).scroll(function(){
	$("#scrollWindowTopThis").val($(window).scrollTop());
});

/**
 * 部品コードの並び順設定
 */
var setPartsCdOrder = function(){
	var unusedPartsCdOrder = "";
	var unusedPartsCdHiddenList = $("#sortable1 > li > input[id$=pgnpPartsCd]");
	for (var i = 0 ; i < unusedPartsCdHiddenList.length ; i++){
		if(i > 0)unusedPartsCdOrder += ",";
		unusedPartsCdOrder += unusedPartsCdHiddenList.eq(i).val();
	}
	var usedPartsCdOrder = "";
	var usedPartsCdHiddenList = $("#sortable2 > li > input[id$=pgnpPartsCd]");
	for (var i = 0 ; i < usedPartsCdHiddenList.length ; i++){
		if(i > 0)usedPartsCdOrder += ",";
		usedPartsCdOrder += usedPartsCdHiddenList.eq(i).val();
	}
	$("#unusedPartsCdOrder").val(unusedPartsCdOrder);
	$("#usedPartsCdOrder").val(usedPartsCdOrder);

	var publicGoodsCdPreview = "";
	var publicGoodsCdDigit = 0;
	var usedPartsList = $("#sortable2 > li");
	for (var i = 0 ; i < usedPartsList.length ; i++){
		publicGoodsCdPreview += usedPartsList.eq(i).children("input[id$=pgnpPartsPreview]").val();
		publicGoodsCdDigit += parseInt(usedPartsList.eq(i).children("input[id$=pgnpDigit]").val());
	}

	$("#publicGoodsCdPreview").html(publicGoodsCdPreview);
	if(publicGoodsCdDigit > 20){
		$("#publicGoodsCdPreviewError").html("文字数の合計が20文字を超えています。");
	}else{
		$("#publicGoodsCdPreviewError").html("");
	}

}

var doUpdateLinkSubmit = function(){
	linkSubmit("doUpdate");
}

/**
 * 一括連番、店舗毎連番、店舗毎固定値の入力チェックを行い、
 * 会員番号プレビュー用の値を更新する
 */
var updatePreview = function(){

	var errorFlg = false;

	/*
	 * 商品グループ固定値の文字数チェック
	 */
	var maxFixedValueLength = 0;//最大文字数
	var maxFixedValueGoodsGroup = 0;//最大文字数の商品グループ
	var maxFixedValue = "";//最大文字数の商品グループの固定値
	for(var i = 0 ; i < $("input[id$=pgnpdFixedValue]").size() ; i++){
		var pgnpdFixedValueJq = $("input[id$=pgnpdFixedValue]").eq(i);
		pgnpdFixedValueJq.siblings("span[id$=pgnpdFixedValueMessage]").html("");
		pgnpdFixedValueJq.siblings("span[id$=pgnpdFixedValueError]").html("");
		//文字数チェック（20文字）
		if(pgnpdFixedValueJq.val().length > 20){
			pgnpdFixedValueJq.siblings("span[id$=pgnpdFixedValueError]").html("値(id=商品グループ固定値)が長すぎます。20桁以下で入力してください。(line : " + (i+1) + ")");
			errorFlg = true;
		}
		//商品グループ固定値の半角英数記号チェック
		else if(pgnpdFixedValueJq.val().length > 0 && !pgnpdFixedValueJq.val().match(/^[!-~]+$/)){
			pgnpdFixedValueJq.siblings("span[id$=pgnpdFixedValueError]").html("半角英数字・半角記号で入力してください。(line : " + (i+1) + ")");
			errorFlg = true;
		}
		else{
			//最大文字数更新
			if(maxFixedValueLength < pgnpdFixedValueJq.val().length){
				maxFixedValueLength = pgnpdFixedValueJq.val().length;
				maxFixedValueGoodsGroup = pgnpdFixedValueJq.siblings("input[id$=goodsGroup]").val();
				maxFixedValue = pgnpdFixedValueJq.val();
			}
		}
	}

	/*
	 * 現在値のエラーチェック
	 */
	var maxSequenceValue = parseInt($("#maxSequenceValue").val());
	var previewSequenceValue = 0;
	//連番の区分によってチェックする項目を変える
	if($("#numberKbnHidden").val() == "1"){
		$("#sequenceValue").siblings("#sequenceValueMessage").html("");
		$("#sequenceValue").siblings("#sequenceValueError").html("");
		//一括の連番の現在値の必須チェック
		if($("#sequenceValue").val() == ""){
			$("#sequenceValue").siblings("#sequenceValueError").html("値を入力してください(連番の現在値)");
			errorFlg = true;
		}
		//一括の連番の現在値の数値チェック
		else if(!$("#sequenceValue").val().match(/^[0-9]+$/)){
			$("#sequenceValue").siblings("#sequenceValueError").html("\"連番の現在値\" : 値(" + $("#sequenceValue").val() + ")は適切な型に変換できません。");
			errorFlg = true;
		//一括の連番の現在値の範囲チェック
		}else if($("#sequenceValue").val() < 1){
			$("#sequenceValue").siblings("#sequenceValueError").html("値(連番の現在値)が最小値(1)よりも小さいです。");
			errorFlg = true;
		}else{
			var sequenceValue = parseInt($("#sequenceValue").val());
			//一括の連番の現在値が最大値以上の場合エラーにする
			if(sequenceValue > maxSequenceValue){
				$("#sequenceValue").siblings("#sequenceValueError").html("連番の現在値が桁数を超えています。");
				errorFlg = true;
			}
			previewSequenceValue = sequenceValue;
		}
	}else if($("#numberKbnHidden").val() == "3"){
		//商品グループ連番のチェック
		for(var i = 0 ; i < $("input[id$=pgnpdSequenceValue]").size() ; i++){
			var pgnpdSequenceValueJq = $("input[id$=pgnpdSequenceValue]").eq(i);
			pgnpdSequenceValueJq.siblings("span[id$=pgnpdSequenceValueMessage]").html("");
			pgnpdSequenceValueJq.siblings("span[id$=pgnpdSequenceValueError]").html("");
			//商品グループ連番の現在値の必須チェック
			if(pgnpdSequenceValueJq.val() == ""){
				pgnpdSequenceValueJq.siblings("span[id$=pgnpdSequenceValueError]").html("値を入力してください(連番の現在値)(line : " + (i+1) + ")");
				errorFlg = true;
			}
			//商品グループ連番の現在値の数値チェック
			else if(!pgnpdSequenceValueJq.val().match(/^[0-9]+$/)){
				pgnpdSequenceValueJq.siblings("span[id$=pgnpdSequenceValueError]").html("\"連番の現在値\" : 値(" + pgnpdSequenceValueJq.val() + ")は適切な型に変換できません。(line : " + (i+1) + ")");
				errorFlg = true;
			//商品グループ連番の現在値の範囲チェック
			}else if(pgnpdSequenceValueJq.val() < 1){
				pgnpdSequenceValueJq.siblings("span[id$=pgnpdSequenceValueError]").html("値(連番の現在値)が最小値(1)よりも小さいです。(line : " + (i+1) + ")");
				errorFlg = true;
			}else{
				var pgnpdSequenceValue = parseInt(pgnpdSequenceValueJq.val());
				//商品グループ連番の現在値が最大値以上の場合エラーにする
				if(pgnpdSequenceValue > maxSequenceValue){
					pgnpdSequenceValueJq.siblings("span[id$=pgnpdSequenceValueError]").html("連番の現在値が桁数を超えています。");
					errorFlg = true;
				}
				if(maxFixedValueGoodsGroup == pgnpdSequenceValueJq.siblings("input[id$=goodsGroup]").val()){
					previewSequenceValue = pgnpdSequenceValue;
				}
			}
		}
	}else{
		//連番区分エラー
		errorFlg = true;
	}

	if(errorFlg)return;

	//連番の0埋めする
	var sequenceValueStr = "000000000" + previewSequenceValue.toString();
	sequenceValueStr =  sequenceValueStr.substring(sequenceValueStr.length - parseInt($("#numberDigit").val()), sequenceValueStr.length);
	//連番のプレビュー用の値を更新する
	$("#sortable1,#sortable2").find("li > input[id$=pgnpPartsKbn][value=1]").siblings("input[id$=pgnpPartsPreview]").val(sequenceValueStr);
	$("#sortable1,#sortable2").find("li > input[id$=pgnpPartsKbn][value=3]").siblings("input[id$=pgnpPartsPreview]").val(sequenceValueStr);

	//使用部品、未使用部品の商品グループ固定値の桁数とプレビュー用の値を更新する
	var goodsGtoupFixedValueJq = $("#sortable1,#sortable2").find("li > input[id$=pgnpPartsKbn][value=4]").parent("li");
	goodsGtoupFixedValueJq.find("input[id$=pgnpDigit]").val(maxFixedValueLength);
	goodsGtoupFixedValueJq.find("input[id$=pgnpPartsPreview]").val(maxFixedValue);

	setPartsCdOrder();

}

/**
 * 連番の表示切替
 */
var numberKbnDispChange = function(){
	//表示を切り替える(hiddenに保存してある区分で表示する)
	if($("#numberKbnHidden").val() == "3"){
		$("#numberKbnGoodsGroup").attr("checked", "checked");
		$("#numberKbnGoodsGroupDiv").removeClass("kamehameha");
		$("#numberKbnGoodsGroupDiv").addClass("displayRow");
		$("#numberKbnCompanyDiv").removeClass("displayRow");
		$("#numberKbnCompanyDiv").addClass("kamehameha");
	}else{
		$("#numberKbnCompany").attr("checked", "checked");
		$("#numberKbnCompanyDiv").removeClass("kamehameha");
		$("#numberKbnCompanyDiv").addClass("displayRow");
		$("#numberKbnGoodsGroupDiv").removeClass("displayRow");
		$("#numberKbnGoodsGroupDiv").addClass("kamehameha");
	}
}

var settingClick = function(){
	if( ($("#sortable2 > li > input[id$=pgnpPartsKbn][value=4]").length > 0)
		&& ($("input[id*=pgnpdGoodsGroupFixedValueItems][id$=pgnpdFixedValue][value=]").length > 0) ){
		if(window.confirm("商品グループ固定値が記入されてません。よろしいですか？")){
			linkSubmit("doSetting");
		}
	}else{
		linkSubmit("doSetting");
	}
}
