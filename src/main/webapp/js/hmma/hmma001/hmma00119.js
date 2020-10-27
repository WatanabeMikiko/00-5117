var selUsrColIdx;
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
		
	document.getElementById("doAddUsrCol").disabled = false;
	document.getElementById("doDelUsrCol").disabled = false;
	if (document.getElementById("doAddData") != null) {
		document.getElementById("doAddData").disabled = true;
	}
	
};

/**
 * 顧客項目の選択ボタンクリック
 */
onUsrColButton = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doAddUsrCol");
 	if (ElementsList[idx].disabled) {
 		return;	
 	}	
 	 
	//顧客項目のリストを使用不可にする
	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 1.0);
	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 0.3);
  ElementsList = document.getElementsByName("doAddUsrCol");
  for (i = 0; i < ElementsList.length; i++) {
  	ElementsList[i].disabled=true;
  }
  ElementsList = document.getElementsByName("doDelUsrCol");
  for (i = 0; i < ElementsList.length; i++) {
  	ElementsList[i].disabled=true;
  }
  ElementsList = document.getElementsByName("doAddData");
  for (i = 0; i < ElementsList.length; i++) {
  	ElementsList[i].disabled=false;
  }
	
	//CSVデータリストのメッセージ出力
	document.getElementById("colName").innerHTML = "【" + lab + "】に関連付けるデータを選択して下さい。<br/><br/>"; 
	
	//選択されている顧客項目を保存	
	selUsrColIdx = idx;
	
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行のクラスを保持	
	currentRowClassName = document.getElementsByName("usrColrow")[idx].className;
	//選択行の設定
	document.getElementsByName("usrColrow")[idx].className = "select";
}	

/**
 * 顧客項目の取消ボタンクリック
 */
onUsrColButtonDel = function(val, lab, idx) {
	
	//既に選択されている場合は処理しない	
  ElementsList = document.getElementsByName("doDelUsrCol");
 	if (ElementsList[idx].disabled) {
 		return;	
 	}	
 	
	//Ajaxレスポンス
	function hmma_hmma001_hmma00119Page_ajaxCancelUsrCol(res){
		
    	//CSVデータのリストを使用不可にする
    	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
    	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
      ElementsList = document.getElementsByName("doAddUsrCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doDelUsrCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doAddData");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=true;
      }
    	
    	//項目との関連付け
    	document.getElementById("includeChildBody:hmma00119Form:usrSelColumnItems:"+idx+":colNum").innerHTML = "";
    	document.getElementById("includeChildBody:hmma00119Form:usrSelColumnItems:"+idx+":colLab").innerHTML = "";
	}	
	
	//パラメータ設定
  var p = {"usrColDelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma001_hmma00119Page_ajaxCancelUsrCol, p);
  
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
	function hmma_hmma001_hmma00119Page_ajaxSelCsvData(res){
			
    	//CSVデータのリストを使用不可にする
    	//YAHOO.util.Dom.setStyle('colTbl', 'opacity', 1.0);
    	YAHOO.util.Dom.setStyle('dataTbl', 'opacity', 0.3);
      ElementsList = document.getElementsByName("doAddUsrCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doDelUsrCol");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=false;
      }
      ElementsList = document.getElementsByName("doAddData");
      for (i = 0; i < ElementsList.length; i++) {
      	ElementsList[i].disabled=true;
      }
    	
    	document.getElementById("colName").innerHTML = "<br/><br/>"; 
    	
    	//項目との関連付け
    	document.getElementById("includeChildBody:hmma00119Form:usrSelColumnItems:"+selUsrColIdx+":colNum").innerHTML = val;
    	document.getElementById("includeChildBody:hmma00119Form:usrSelColumnItems:"+selUsrColIdx+":colLab").innerHTML = "&nbsp;&nbsp;&nbsp;"+lab;
	
	}
	
	//パラメータ設定
  var p = {"usrColSelIdx":selUsrColIdx, "csvSelIdx":idx};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma001_hmma00119Page_ajaxSelCsvData, p);
  
	document.getElementById("messageDisp").style.display = "none";
	
	//選択行の設定
	document.getElementsByName("usrColrow")[selUsrColIdx].className = currentRowClassName;
	
}	