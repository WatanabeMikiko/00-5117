
/**
 * 分析期間変更
 */
var changeAnalyzeDate = function() {

	clearDisp();

}

/**
 * 店舗グループ変更
 */
var changeTenpoGroup = function() {

	clearDisp();

	//Ajaxレスポンス
	function hmma_hmma022_hmma02201Page_ajaxSetBusType(res){
		document.getElementById('itemName').value = res;
		changeCategory('hmma02201From');
	}
	
	//パラメータ設定
	var p = {"schTenpoGroup":document.getElementById('schTenpoGroup-1').value};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma022_hmma02201Page_ajaxSetBusType, p);

}

/**
 * 画面クリア
 */
var clearDisp = function() {
	document.getElementById('sumSales').innerHTML = '';
	document.getElementById('materialsCost').value = '';
	document.getElementById('personnelExpenses').value = '';

	document.getElementById('sumSalesMaterialsCost').innerHTML = '';
	document.getElementById('sumSalesPersonnelExpenses').innerHTML = '';
	document.getElementById('flCost').innerHTML = '';
	
	if(document.getElementById('isflCostAuthFlg') != null){
		document.getElementById('isflCostAuthFlg').innerHTML = '';
	}
	if(document.getElementById('isflCostOUTAuthFlg') != null){
		document.getElementById('isflCostOUTAuthFlg').innerHTML = '';
	}
	if(document.getElementById('isflCostOKAuthFlg') != null){
		document.getElementById('isflCostOKAuthFlg').innerHTML = '';
	}
	if(document.getElementById('isflCostGraphDispFlg') != null){
		document.getElementById('isflCostGraphDispFlg').innerHTML = '';
	}
	if(document.getElementById('isbaseFlCostGraphDispFlg') != null){
		document.getElementById('isbaseFlCostGraphDispFlg').innerHTML = '';
	}
}

