var tableId = "selectedList";


/*
 * 
 */
function initTableRow()
{
	
	document.body.style.cursor = 'wait';
	
	//Ajaxレスポンス
	function hmma_hmma017_hmma01750IfPage_ajaxInitSelectedList(res){
			if (res == null) {
				document.body.style.cursor = 'auto';
   			document.getElementById("isNotableSelectedKokyakuList").style.display = "";
   			document.getElementById("isableSelectedKokyakuList").style.display = "none";
				return;	
			}
   	  var kokyakuList = res;
   		
   		//配信リストの表示切り替え
   		if (kokyakuList.length > 0) {
   			document.getElementById("isNotableSelectedKokyakuList").style.display = "none";
   			document.getElementById("isableSelectedKokyakuList").style.display = "";
   		} else {
   			document.getElementById("isNotableSelectedKokyakuList").style.display = "";
   			document.getElementById("isableSelectedKokyakuList").style.display = "none";
   		}
   		
    	for(j=0; j<kokyakuList.length; j++) {   
     		var dto = kokyakuList[j];
    		//一行追加	
    		appendTableRow(dto);
    	}   
			document.body.style.cursor = 'auto';
	}
		
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01750IfPage_ajaxInitSelectedList, null);
	
}

/**
 * 個別指定リストへ追加
 */
function addTableRow(companyCd,kokyakuCd)
{
	
	
	//Ajaxレスポンス
	function hmma_hmma017_hmma01750IfPage_ajaxAddSelectedList(res){
			
			if (res == null) {
				return;	
			}
			//一行追加	
			appendTableRow(res);
			
			//配信リストの表示切り替え	
    	document.getElementById("isNotableSelectedKokyakuList").style.display = "none";
    	document.getElementById("isableSelectedKokyakuList").style.display = "";
      //配信件数
      document.getElementById("selectedKigyouCnt").innerHTML = eval(document.getElementById("selectedKigyouCnt").innerHTML)+1;
	}
	
	//パラメータ設定
  var p = {"companyCd":companyCd,"kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01750IfPage_ajaxAddSelectedList, p);
  //追加ボタンを使用不可にする
  if (document.getElementsByName("addButton"+kokyakuCd).length > 0) {
      document.getElementsByName("addButton"+kokyakuCd)[0].disabled = true;
      document.getElementsByName("addButton"+kokyakuCd)[0].className = "addButtonMG_off";
  }
  
}

/**
 * テーブルに一行追加
 */
function appendTableRow(dto) {

	//顧客コード
	var kyaCd = dto.kokyakuCd;
	//メルマガ購読フラグ
	var kyaMgFlg = dto.mgFlg;
	//メールアドレス
	var kyaMailAddress = dto.kyaMailAddress;
	if (kyaMailAddress == null) {
		kyaMailAddress = "";
	}
	//氏名
	var kyaName = dto.kyaName;
	if (kyaName == null) {
		kyaName = "";
	}
	//当社担当者
	var haUserName = dto.haUserName;
	if (haUserName == null) {
		haUserName = "";
	}
	
	
	//住所
	var kyaAddressDsp = dto.kyaAddressDsp;
	if (kyaAddressDsp == null) {
		kyaAddressDsp = "";
	}	
	//住所（短縮）
	var kyaCutAddressDsp = dto.kyaCutAddressDsp;
	if (kyaCutAddressDsp == null) {
		kyaCutAddressDsp = "";
	}	
	var tableElement = document.getElementById(tableId);
  //var tbodyElement = tableElement.getElementsByTagName("tbody")[0];
  var tbodyElement = document.createElement("tbody");
  tableElement.appendChild(tbodyElement);
  
  var trElement = document.createElement("tr");
  trElement.id = "expkorow";
	trElement.name = kyaCd;
	var tcnt = tableElement.rows.length;	
	if (tcnt % 2) {
	  trElement.className = "odd";
	} else {
	  trElement.className = "even";
	}	
  
    	
	//除外ボタン  
  var tdElement1 = document.createElement("td");
  tdElement1.style.width = "1px";
  //tdElement1.style.background = "#ff0000";
  tdElement1.className = "mgButtonTd";
  tdElement1.align = "left";
  var btnElement1 = document.createElement("input");
  //var btnElement1 = document.createElement("a");
  btnElement1.id = "del:0";
  btnElement1.setAttribute('type', 'button');
  //btnElement1.setAttribute('value', '取消');
  btnElement1.className = "exclusionButtonMG";
  btnElement1.onclick = function() {
       delTableRow(kyaCd);
  };
  //var btnElement1Img = document.createElement("img");
  //btnElement1Img.setAttribute('src', '../../../img/hmma/buttons/btn_exclusion_off.jpg');
  //btnElement1.appendChild(btnElement1Img);
  tdElement1.appendChild(btnElement1);
  /*   
 	//フラグ 
  var tdElement2 = document.createElement("td");
  tdElement2.style.width = "10%";
  tdElement2.style.aligin = "center";
  if (kyaMgFlg == true) {
      var textNode2 = document.createTextNode("希望する");
  } else {
      var textNode2 = document.createTextNode("希望しない");
  }
  tdElement2.appendChild(textNode2);
  */
     
 	//顧客名 
  var tdElementP3 = document.createElement("p");
  var tdElement3 = document.createElement("td");
  tdElement3.align = "left";
  tdElementP3.className = "mgListTh";
  tdElement3.style.width = "120px";
  var textNode3 = document.createTextNode(kyaName);
  tdElement3.appendChild(tdElementP3);
  tdElementP3.appendChild(textNode3);
    
  //当社担当者 
  var tdElement4 = document.createElement("td");
  var tdElementP4 = document.createElement("p");
  tdElementP4.className = "mgListTd";
  tdElement4.align = "left";
  var textNode4 = document.createTextNode(haUserName);
  tdElement4.appendChild(tdElementP4);
  tdElementP4.appendChild(textNode4);
  
  
/*     
  //住所
  var tdElement5 = document.createElement("td");
  tdElement5.style.width = "40%";
  var textNode5 = document.createTextNode(kyaCutAddressDsp);
  tdElement5.appendChild(textNode5);
*/      
  trElement.appendChild(tdElement1);
  //trElement.appendChild(tdElement2);
  trElement.appendChild(tdElement3);
  trElement.appendChild(tdElement4);
  //trElement.appendChild(tdElement5);
  tbodyElement.appendChild(trElement);
}

/**
 * 個別指定リストから削除
 */
function delTableRow(kokyakuCd) {
		
	//Ajaxレスポンス
	function hmma_hmma017_hmma01750IfPage_ajaxDelSelectedList(res){
			if (res == null) {
				return;	
			}
    	var tableElement = document.getElementById(tableId)
      //var tbodyElement = tableElement.getElementsByTagName("tbody")[0];
     	var tbodyElement;
			for (i = 0; i < tableElement.childNodes.length; i = i +1){
				if (tableElement.childNodes[i].tagName == "TBODY") {
					tbodyElement = tableElement.childNodes[i];
					
         	//対象の行を削除 
    			for (ii = 0; ii < tbodyElement.childNodes.length; ii = ii +1){
        　　if(tbodyElement.childNodes[ii].name == kokyakuCd) {
        　　	tbodyElement.removeChild(tbodyElement.childNodes[ii]);
        			break;
        　　}
        　}
				}
    　}
	}	
	//パラメータ設定
  var p = {"kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01750IfPage_ajaxDelSelectedList, p);
 	//追加ボタンを使用可能にする 
  if (document.getElementsByName("addButton"+kokyakuCd).length > 0) {
      document.getElementsByName("addButton"+kokyakuCd)[0].disabled = false;
      document.getElementsByName("addButton"+kokyakuCd)[0].className = "addButtonMG";
  }
  
  //配信件数
  document.getElementById("selectedKigyouCnt").innerHTML = eval(document.getElementById("selectedKigyouCnt").innerHTML)-1;
 	//配信リストの表示切り換え 
 	if (eval(document.getElementById("selectedKokyakuCnt").innerHTML) == 0) {
		document.getElementById("isNotableSelectedKokyakuList").style.display = "";
		document.getElementById("isableSelectedKokyakuList").style.display = "none";
 	}
}
	