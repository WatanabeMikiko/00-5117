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
		
	document.getElementById("doAddGoodsCol").disabled = false;
	document.getElementById("doDelGoodsCol").disabled = false;
	if (document.getElementById("doAddData") != null) {
		document.getElementById("doAddData").disabled = true;
	}
	
};

/**
 * 商品項目の選択ボタンクリック
 */
onGoodsColButton = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doAddGoodsCol");
 	if (ElementsList[idx].disabled) {
 		return;	
 	}	
 	 
	//商品項目のリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 1.0);
	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 0.3);
  ElementsList = document.getElementsByName("doAddGoodsCol");
  for (i = 0; i < ElementsList.length; i++) {
  	ElementsList[i].disabled=true;
  }
  ElementsList = document.getElementsByName("doDelGoodsCol");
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
	selGoodsColIdx = idx;
	
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行のクラスを保持	
	currentRowClassName = document.getElementsByName("goodsColrow")[idx].className;
	//選択行の設定
	document.getElementsByName("goodsColrow")[idx].className = "select";
}	

/**
 * 商品項目の取消ボタンクリック
 */
onGoodsColButtonDel = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doDelGoodsCol");
 	if (ElementsList[idx].disabled) {
 		return;	
 	}	
 	 
	//Ajaxレスポンス
	function hmma_hmma024_hmma02491Page_ajaxCancelGoodsCol(res){
		
    	//CSVデータのリストを使用不可にする
    	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
    	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
      ElementsList = document.getElementsByName("doAddGoodsCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doDelGoodsCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doAddData");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=true;
      }
    	
    	//項目との関連付け
    	document.getElementById("includeChildBody:hmma02491Form:goodsSelColumnItems:"+idx+":colNum").innerHTML = "";
    	document.getElementById("includeChildBody:hmma02491Form:goodsSelColumnItems:"+idx+":colLab").innerHTML = "";
	}	
	
	//パラメータ設定
  var p = {"goodsColDelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02491Page_ajaxCancelGoodsCol, p);
  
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
	function hmma_hmma024_hmma02491Page_ajaxSelCsvData(res){
			
    	//CSVデータのリストを使用不可にする
    	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
    	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
      ElementsList = document.getElementsByName("doAddGoodsCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doDelGoodsCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doAddData");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=true;
      }
    	
    	document.getElementById("colName").innerHTML = "<br/><br/>"; 
    	
    	//項目との関連付け
    	document.getElementById("includeChildBody:hmma02491Form:goodsSelColumnItems:"+selGoodsColIdx+":colNum").innerHTML = val;
    	document.getElementById("includeChildBody:hmma02491Form:goodsSelColumnItems:"+selGoodsColIdx+":colLab").innerHTML = "&nbsp;&nbsp;&nbsp;"+lab;
	
	}
	
	//パラメータ設定
  var p = {"goodsColSelIdx":selGoodsColIdx, "csvSelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02491Page_ajaxSelCsvData, p);
  
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行の設定
	document.getElementsByName("goodsColrow")[selGoodsColIdx].className = currentRowClassName;
}	