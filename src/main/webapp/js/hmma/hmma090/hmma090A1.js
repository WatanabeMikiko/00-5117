$(function(){

	//縦スクロール位置復元
	$(window).scrollTop($("#scrollWindowTopLast").val());

	//一括固定値の一覧の背景色を設定する（クラスで指定できないから）
	$("#pknpCompanyFixedValueItems > tr:even > td").css("background", "#ffffff");
	$("#pknpCompanyFixedValueItems > tr:odd > td").css("background", "#f6f6f3");

	//連番の表示切替
	numberKbnDispChange();

	$("#numberDigit").change(doUpdateLinkSubmit);
	$("#numberKbnCompany").change(doUpdateLinkSubmit);
	$("#numberKbnOffice").change(doUpdateLinkSubmit);

	$("#sequenceValue").change(updatePreview);
	$("input[id$=pknpdSequenceValue]").change(updatePreview);
	$("input[id$=pknpdFixedValue]").change(updatePreview);

	$("#sequenceValue").attr("maxlength",$("#numberDigit").val());
	$("input[id$=pknpdSequenceValue]").attr("maxlength",$("#numberDigit").val());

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
	var unusedPartsCdHiddenList = $("#sortable1 > li > input[id$=pknpPartsCd]");
	for (var i = 0 ; i < unusedPartsCdHiddenList.length ; i++){
		if(i > 0)unusedPartsCdOrder += ",";
		unusedPartsCdOrder += unusedPartsCdHiddenList.eq(i).val();
	}
	var usedPartsCdOrder = "";
	var usedPartsCdHiddenList = $("#sortable2 > li > input[id$=pknpPartsCd]");
	for (var i = 0 ; i < usedPartsCdHiddenList.length ; i++){
		if(i > 0)usedPartsCdOrder += ",";
		usedPartsCdOrder += usedPartsCdHiddenList.eq(i).val();
	}
	$("#unusedPartsCdOrder").val(unusedPartsCdOrder);
	$("#usedPartsCdOrder").val(usedPartsCdOrder);

	var publicKaiinNoPreview = "";
	var publicKaiinNoDigit = 0;
	var usedPartsList = $("#sortable2 > li");
	for (var i = 0 ; i < usedPartsList.length ; i++){
		publicKaiinNoPreview += usedPartsList.eq(i).children("input[id$=pknpPartsPreview]").val();
		publicKaiinNoDigit += parseInt(usedPartsList.eq(i).children("input[id$=pknpDigit]").val());
	}

	$("#publicKaiinNoPreview").html(publicKaiinNoPreview);
	if(publicKaiinNoDigit > 20){
		$("#publicKaiinNoPreviewError").html("文字数の合計が20文字を超えています。");
	}else{
		$("#publicKaiinNoPreviewError").html("");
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
	 * 店舗毎固定値の文字数チェック
	 */
	var maxFixedValueLength = 0;//最大文字数
	var maxFixedValueOffice = 0;//最大文字数の店舗
	var maxFixedValue = "";//最大文字数の店舗の固定値
	for(var i = 0 ; i < $("input[id$=pknpdFixedValue]").size() ; i++){
		var pknpdFixedValueJq = $("input[id$=pknpdFixedValue]").eq(i);
		pknpdFixedValueJq.siblings("span[id$=pknpdFixedValueMessage]").html("");
		pknpdFixedValueJq.siblings("span[id$=pknpdFixedValueError]").html("");
		//文字数チェック（20文字）
		if(pknpdFixedValueJq.val().length > 20){
			pknpdFixedValueJq.siblings("span[id$=pknpdFixedValueError]").html("値(id=店舗毎固定値)が長すぎます。20桁以下で入力してください。(line : " + (i+1) + ")");
			errorFlg = true;
		}
		//店舗毎固定値の半角英数記号チェック
		else if(pknpdFixedValueJq.val().length > 0 && !pknpdFixedValueJq.val().match(/^[!-~]+$/)){
			pknpdFixedValueJq.siblings("span[id$=pknpdFixedValueError]").html("半角英数字・半角記号で入力してください。(line : " + (i+1) + ")");
			errorFlg = true;
		}
		else{
			//最大文字数更新
			if(maxFixedValueLength < pknpdFixedValueJq.val().length){
				maxFixedValueLength = pknpdFixedValueJq.val().length;
				maxFixedValueOffice = pknpdFixedValueJq.siblings("input[id$=officeCd]").val();
				maxFixedValue = pknpdFixedValueJq.val();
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
		//店舗毎連番のチェック
		for(var i = 0 ; i < $("input[id$=pknpdSequenceValue]").size() ; i++){
			var pknpdSequenceValueJq = $("input[id$=pknpdSequenceValue]").eq(i);
			pknpdSequenceValueJq.siblings("span[id$=pknpdSequenceValueMessage]").html("");
			pknpdSequenceValueJq.siblings("span[id$=pknpdSequenceValueError]").html("");
			//店舗毎の連番の現在値の必須チェック
			if(pknpdSequenceValueJq.val() == ""){
				pknpdSequenceValueJq.siblings("span[id$=pknpdSequenceValueError]").html("値を入力してください(連番の現在値)(line : " + (i+1) + ")");
				errorFlg = true;
			}
			//店舗毎の連番の現在値の数値チェック
			else if(!pknpdSequenceValueJq.val().match(/^[0-9]+$/)){
				pknpdSequenceValueJq.siblings("span[id$=pknpdSequenceValueError]").html("\"連番の現在値\" : 値(" + pknpdSequenceValueJq.val() + ")は適切な型に変換できません。(line : " + (i+1) + ")");
				errorFlg = true;
			//店舗毎の連番の現在値の範囲チェック
			}else if(pknpdSequenceValueJq.val() < 1){
				pknpdSequenceValueJq.siblings("span[id$=pknpdSequenceValueError]").html("値(連番の現在値)が最小値(1)よりも小さいです。(line : " + (i+1) + ")");
				errorFlg = true;
			}else{
				var pknpdSequenceValue = parseInt(pknpdSequenceValueJq.val());
				//店舗毎の連番の現在値が最大値以上の場合エラーにする
				if(pknpdSequenceValue > maxSequenceValue){
					pknpdSequenceValueJq.siblings("span[id$=pknpdSequenceValueError]").html("連番の現在値が桁数を超えています。");
					errorFlg = true;
				}
				if(maxFixedValueOffice == pknpdSequenceValueJq.siblings("input[id$=officeCd]").val()){
					previewSequenceValue = pknpdSequenceValue;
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
	$("#sortable1,#sortable2").find("li > input[id$=pknpPartsKbn][value=1]").siblings("input[id$=pknpPartsPreview]").val(sequenceValueStr);
	$("#sortable1,#sortable2").find("li > input[id$=pknpPartsKbn][value=3]").siblings("input[id$=pknpPartsPreview]").val(sequenceValueStr);

	//使用部品、未使用部品の店舗毎固定値の桁数とプレビュー用の値を更新する
	var officeFixedValueJq = $("#sortable1,#sortable2").find("li > input[id$=pknpPartsKbn][value=4]").parent("li");
	officeFixedValueJq.find("input[id$=pknpDigit]").val(maxFixedValueLength);
	officeFixedValueJq.find("input[id$=pknpPartsPreview]").val(maxFixedValue);

	setPartsCdOrder();

}

/**
 * 連番の表示切替
 */
var numberKbnDispChange = function(){
	//表示を切り替える(hiddenに保存してある区分で表示する)
	if($("#numberKbnHidden").val() == "3"){
		$("#numberKbnOffice").attr("checked", "checked");
		$("#numberKbnOfficeDiv").removeClass("kamehameha");
		$("#numberKbnOfficeDiv").addClass("displayRow");
		$("#numberKbnCompanyDiv").removeClass("displayRow");
		$("#numberKbnCompanyDiv").addClass("kamehameha");
	}else{
		$("#numberKbnCompany").attr("checked", "checked");
		$("#numberKbnCompanyDiv").removeClass("kamehameha");
		$("#numberKbnCompanyDiv").addClass("displayRow");
		$("#numberKbnOfficeDiv").removeClass("displayRow");
		$("#numberKbnOfficeDiv").addClass("kamehameha");
	}
}

var settingClick = function(){
	if( ($("#sortable2 > li > input[id$=pknpPartsKbn][value=4]").length > 0)
		&& ($("input[id*=pknpdOfficeFixedValueItems][id$=pknpdFixedValue][value=]").length > 0) ){
		if(window.confirm("店舗毎固定値が記入されてません。よろしいですか？")){
			linkSubmit("doSetting");
		}
	}else{
		linkSubmit("doSetting");
	}
}
