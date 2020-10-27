var selShiftColIdx;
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
		
	document.getElementById("doAddShiftCol").disabled = false;
	document.getElementById("doDelShiftCol").disabled = false;
	if (document.getElementById("doAddData") != null) {
		document.getElementById("doAddData").disabled = true;
	}
	
};

/**
 * 商品項目の選択ボタンクリック
 */
onShiftColButton = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doAddShiftCol");
	if (ElementsList[idx].disabled) {
		return;	
	}	
	 
	//商品項目のリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 1.0);
	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 0.3);
  ElementsList = document.getElementsByName("doAddShiftCol");
  for (i = 0; i < ElementsList.length; i++) {
	ElementsList[i].disabled=true;
  }
  ElementsList = document.getElementsByName("doDelShiftCol");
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
	
	//選択されている商品項目を保存	
	selShiftColIdx = idx;
	
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行のクラスを保持	
	currentRowClassName = document.getElementsByName("shiftColrow")[idx].className;
	//選択行の設定
	document.getElementsByName("shiftColrow")[idx].className = "select";
}	

/**
 * 商品項目の取消ボタンクリック
 */
onShiftColButtonDel = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doDelShiftCol");
	if (ElementsList[idx].disabled) {
		return;	
	}	
	 
	//Ajaxレスポンス
	function hmma_hmma090_hmma090C6Page_ajaxCancelShiftCol(res){
		
		//CSVデータのリストを使用不可にする
		//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
		YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
	  ElementsList = document.getElementsByName("doAddShiftCol");
	  for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=false;
	  }
	  ElementsList = document.getElementsByName("doDelShiftCol");
	  for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=false;
	  }
	  ElementsList = document.getElementsByName("doAddData");
	  for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=true;
	  }
		
		//項目との関連付け
		document.getElementById("includeChildBody:hmma090C6Form:shiftSelColumnItems:"+idx+":colNum").innerHTML = "";
		document.getElementById("includeChildBody:hmma090C6Form:shiftSelColumnItems:"+idx+":colLab").innerHTML = "";
	}	
	
	//パラメータ設定
  var p = {"shiftColDelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090C6Page_ajaxCancelShiftCol, p);
  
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
	function hmma_hmma090_hmma090C6Page_ajaxSelCsvData(res){
			
		//CSVデータのリストを使用不可にする
		//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
		YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
	  ElementsList = document.getElementsByName("doAddShiftCol");
	  for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=false;
	  }
	  ElementsList = document.getElementsByName("doDelShiftCol");
	  for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=false;
	  }
	  ElementsList = document.getElementsByName("doAddData");
	  for (i = 0; i < ElementsList.length; i++) {
		ElementsList[i].disabled=true;
	  }
		
		document.getElementById("colName").innerHTML = "<br/><br/>"; 
		
		//項目との関連付け
		document.getElementById("includeChildBody:hmma090C6Form:shiftSelColumnItems:"+selShiftColIdx+":colNum").innerHTML = val;
		document.getElementById("includeChildBody:hmma090C6Form:shiftSelColumnItems:"+selShiftColIdx+":colLab").innerHTML = "&nbsp;&nbsp;&nbsp;"+lab;
	
	}
	
	//パラメータ設定
	var p = {"shiftColSelIdx":selShiftColIdx, "csvSelIdx":idx};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090C6Page_ajaxSelCsvData, p);

	document.getElementById("messageDisp").style.display = "none";
	
	//選択行の設定
	document.getElementsByName("shiftColrow")[selShiftColIdx].className = currentRowClassName;
}
