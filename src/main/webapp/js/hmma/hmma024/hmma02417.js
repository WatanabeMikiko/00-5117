/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	//業務商品グループ設定
	if (document.getElementById('goodsGroupWorkSelectedMessage') != null) {
		changeTenpoGroupWork(true);
	}

	// 仕入先（業務用） 表示設定
	gwSupplierFlgCheck();

	// 商品原価（業務用） 表示設定
	gwGoodsCostFlgCheck();
}


/**
 * 店舗グループ選択時処理（業務商品用）
 */
var changeTenpoGroupWork = function(onloadFlg) {
	//パラメータ設定
	var p = {"changeTenpoGroupNo":document.getElementById("tenpoGroupWork").value};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02417Page_ajaxChangeTenpoGroupWork, p);

	//Ajaxレスポンス
	function hmma_hmma024_hmma02417Page_ajaxChangeTenpoGroupWork(res){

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
	function hmma_hmma024_hmma02417Page_ajaxChangeTenpoGroupSameGoodsSellList(res){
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
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02417Page_ajaxChangeTenpoGroupSameGoodsSellList, p);

	//仕入先設定の設定範囲を一括

	if(!onloadFlg){
		document.getElementById("gwSupplierFlg0").checked = true;
		document.getElementById("gwSupplierFlg1").checked = false;
	}
	gwSupplierFlgCheck();

	//商品原価の設定範囲を一括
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
	$("#tenpoGroupWorkName").val($("#tenpoGroupWork option:selected").text());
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
 * 業務商品名の存在チェック関数【登録画面用】
 */
var chkGoodsWorkName = function() {

	if(("" != document.getElementById("goodsWorkName").value) && (document.getElementById("goodsWorkName").value != document.getElementById("goodsWorkNameOld").value)){
		//パラメータ設定
		var p = {"chkGoodsName":document.getElementById("goodsWorkName").value,"schGoodsGroup":document.getElementById("goodsGroupWorkSelected").value};
		//サーバロジックをコール
		Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02417Page_ajaxChkGoodsWorkName, p);
	}else{
		document.getElementById("chkGoodsWorkNameMessage").innerHTML = "";
	}

	//Ajaxレスポンス
	function hmma_hmma024_hmma02417Page_ajaxChkGoodsWorkName(res){
		if(true == res){
			document.getElementById("chkGoodsWorkNameMessage").innerHTML = "すでに登録されている商品名です。";
		}else{
			document.getElementById("chkGoodsWorkNameMessage").innerHTML = "";
		}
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
