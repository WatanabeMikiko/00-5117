var selGoodsColIdx;
var currentRowClassName;

/*
 * 画面の初期化
 */
window.onload = function() {

	//CSVデータのリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
	document.getElementById("colName").innerHTML = "<br/><br/>";
	ElementsList = document.getElementsByName("doAddData");
	for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=true;
	}

	document.getElementById("doAddReceivableCol").disabled = false;
	document.getElementById("doDelReceivableCol").disabled = false;
	if (document.getElementById("doAddData") != null) {
		document.getElementById("doAddData").disabled = true;
	}
};

/**
 * 売掛金項目の選択ボタンクリック
 */
onReceivableColButton = function(val, lab, idx) {

	//既に選択されている場合は処理しない
	ElementsList = document.getElementsByName("doAddReceivableCol");
	if (ElementsList[idx].disabled) {
		return;
	}

	//売掛金項目のリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 1.0);
	ElementsList = document.getElementsByName("doAddReceivableCol");
	for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=true;
	}
	ElementsList = document.getElementsByName("doDelReceivableCol");
	for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=true;
	}
	ElementsList = document.getElementsByName("doAddData");
	for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=false;
	}

	//CSVデータリストのメッセージ出力
	document.getElementById("colName").innerHTML = "【" + lab + "】に関連付けるデータを選択して下さい。";
	document.getElementById("colName2").innerHTML = "【" + lab + "】に";

	//選択されている売掛金項目を保存
	selReceivableColIdx = idx;

	document.getElementById("messageDisp").style.display = "none";

	//選択行のクラスを保持
	currentRowClassName = document.getElementsByName("receivableColrow")[idx].className;
	//選択行の設定
	document.getElementsByName("receivableColrow")[idx].className = "select";
}

/**
 * 商品項目の取消ボタンクリック
 */
onReceivableColButtonDel = function(val, lab, idx) {

	//既に選択されている場合は処理しない
	ElementsList = document.getElementsByName("doDelReceivableCol");
	if (ElementsList[idx].disabled) {
		return;
	}

	//Ajaxレスポンス
	function hmma_hmma024_hmma024C8Page_ajaxCancelReceivableCol(res){
		//CSVデータのリストを使用不可にする
		YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
		ElementsList = document.getElementsByName("doAddReceivableCol");
		for (i = 0; i < ElementsList.length; i++) {
			ElementsList[i].disabled=false;
		}
		ElementsList = document.getElementsByName("doDelReceivableCol");
		for (i = 0; i < ElementsList.length; i++) {
			ElementsList[i].disabled=false;
		}
		ElementsList = document.getElementsByName("doAddData");
		for (i = 0; i < ElementsList.length; i++) {
			ElementsList[i].disabled=true;
		}

		//項目との関連付け
		document.getElementById("includeChildBody:hmma024C8Form:receivableSelColumnItems:"+idx+":colNum").innerHTML = "";
		document.getElementById("includeChildBody:hmma024C8Form:receivableSelColumnItems:"+idx+":colLab").innerHTML = "";
	}

	//パラメータ設定
	var p = {"ReceivableColDelIdx":idx};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma024C8Page_ajaxCancelReceivableCol, p);

	document.getElementById("messageDisp").style.display = "none";

}

/**
 * CSVデータの選択ボタンクリック
 */
onDataButton = function(val, lab, idx) {

	//既に選択されている場合は処理しない
	ElementsList = document.getElementsByName("doAddData");
	if (ElementsList[idx].disabled) {
		return;
	}

	//Ajaxレスポンス
	function hmma_hmma024_hmma024C8Page_ajaxSelCsvData(res){
		//CSVデータのリストを使用不可にする
		YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
		ElementsList = document.getElementsByName("doAddReceivableCol");
		for (i = 0; i < ElementsList.length; i++) {
			ElementsList[i].disabled=false;
		}
		ElementsList = document.getElementsByName("doDelReceivableCol");
		for (i = 0; i < ElementsList.length; i++) {
			ElementsList[i].disabled=false;
		}
		ElementsList = document.getElementsByName("doAddData");
		for (i = 0; i < ElementsList.length; i++) {
			ElementsList[i].disabled=true;
		}

		document.getElementById("colName").innerHTML = "<br/><br/>";

		//項目との関連付け
		document.getElementById("includeChildBody:hmma024C8Form:receivableSelColumnItems:"+selReceivableColIdx+":colNum").innerHTML = val;
		document.getElementById("includeChildBody:hmma024C8Form:receivableSelColumnItems:"+selReceivableColIdx+":colLab").innerHTML = "&nbsp;&nbsp;&nbsp;"+lab;
	}

	//パラメータ設定
	var p = {"receivableColSelIdx":selReceivableColIdx, "csvSelIdx":idx};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma024C8Page_ajaxSelCsvData, p);

	document.getElementById("messageDisp").style.display = "none";

	//選択行の設定
	document.getElementsByName("receivableColrow")[selReceivableColIdx].className = currentRowClassName;
}