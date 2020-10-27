var selSalesDetailColIdx;
var currentRowClassName;

/*
 * 画面の初期化
 */
window.onload = function() {
	/*
  document.getElementById("exceptTable1").style.width = "650";
	document.getElementById("exceptTable1").style.height = "400px";
	document.getElementById("exceptTable1").style.border = "none";
	document.getElementById("exceptTable1").style.overflowY = "scroll";
	document.getElementById("exceptTable1").style.overflowX = "hidden"; 
  document.getElementById("exceptTable2").style.width = "500";
	document.getElementById("exceptTable2").style.height = "400px";
	document.getElementById("exceptTable2").style.border = "none";
	document.getElementById("exceptTable2").style.overflowY = "scroll";
	document.getElementById("exceptTable2").style.overflowX = "hidden"; 
	*/	
	//CSVデータのリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
	document.getElementById("colName").innerHTML = "<br/><br/>"; 
  ElementsList = document.getElementsByName("doAddData");
  for (i = 0; i < ElementsList.length; i++) {
  	ElementsList[i].disabled=true;
  }
		
	document.getElementById("doAddSalesDetailCol").disabled = false;
	document.getElementById("doDelSalesDetailCol").disabled = false;
	if (document.getElementById("doAddData") != null) {
		document.getElementById("doAddData").disabled = true;
	}
	
};

/**
 * 顧客項目の選択ボタンクリック
 */
onSalesDetailColButton = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doAddSalesDetailCol");
 	if (ElementsList[idx].disabled) {
 		return;	
 	}	
 	 
	//顧客項目のリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 1.0);
	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 0.3);
  ElementsList = document.getElementsByName("doAddSalesDetailCol");
  for (i = 0; i < ElementsList.length; i++) {
  	ElementsList[i].disabled=true;
  }
  ElementsList = document.getElementsByName("doDelSalesDetailCol");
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
	
	//選択されている顧客項目を保存	
	selSalesDetailColIdx = idx;
	
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行のクラスを保持	
	currentRowClassName = document.getElementsByName("salesDetailColrow")[idx].className;
	//選択行の設定
	document.getElementsByName("salesDetailColrow")[idx].className = "select";
}	

/**
 * 顧客項目の取消ボタンクリック
 */
onSalesDetailColButtonDel = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doDelSalesDetailCol");
 	if (ElementsList[idx].disabled) {
 		return;	
 	}	
 	 
	//Ajaxレスポンス
	function hmma_hmma017_hmma0178BPage_ajaxCancelSaleCol(res){
		
    	//CSVデータのリストを使用不可にする
    	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
    	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
      ElementsList = document.getElementsByName("doAddSalesDetailCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doDelSalesDetailCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doAddData");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=true;
      }
    	
    	//項目との関連付け
    	document.getElementById("includeChildBody:hmma0178BForm:salesDetailSelColumnItems:"+idx+":colNum").innerHTML = "";
    	document.getElementById("includeChildBody:hmma0178BForm:salesDetailSelColumnItems:"+idx+":colLab").innerHTML = "";
	}	
	
	//パラメータ設定
  var p = {"saleColDelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma0178BPage_ajaxCancelSaleCol, p);
  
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
	function hmma_hmma017_hmma0178BPage_ajaxSelCsvData(res){
			
    	//CSVデータのリストを使用不可にする
    	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
    	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
      ElementsList = document.getElementsByName("doAddSalesDetailCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doDelSalesDetailCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doAddData");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=true;
      }
    	
    	document.getElementById("colName").innerHTML = "<br/><br/>"; 
    	
    	//項目との関連付け
    	document.getElementById("includeChildBody:hmma0178BForm:salesDetailSelColumnItems:"+selSalesDetailColIdx+":colNum").innerHTML = val;
    	document.getElementById("includeChildBody:hmma0178BForm:salesDetailSelColumnItems:"+selSalesDetailColIdx+":colLab").innerHTML = "&nbsp;&nbsp;&nbsp;"+lab;
	
	}
	
	//パラメータ設定
  var p = {"salesDetailColSelIdx":selSalesDetailColIdx, "csvSelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma0178BPage_ajaxSelCsvData, p);
  
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行の設定
	document.getElementsByName("salesDetailColrow")[selSalesDetailColIdx].className = currentRowClassName;
}	