var tableId = "selectedList";


/*
 *
 */
function initTableRow()
{

	//Ajaxレスポンス
	function hmma_hmma013_hmma01359IfPage_ajaxInitSelectedList(res){
			if (res == null) {
				return;
			}
   	  var kokyakuList = res;

    	for(j=0; j<kokyakuList.length; j++) {
     		var dto = kokyakuList[j];
    		//一行追加
    		appendTableRow(dto);
    	}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma013_hmma01359IfPage_ajaxInitSelectedList, null);

	document.getElementById("exceptTable").style.width = "100%";
	document.getElementById("exceptTable").style.height = "185px";
	document.getElementById("exceptTable").style.border = "none";
	document.getElementById("exceptTable").style.overflowY = "scroll";
	document.getElementById("exceptTable").style.overflowX = "hidden";
}

/**
 * 個別指定リストへ追加
 */
function addTableRow(companyCd, kokyakuCd)
{

	//Ajaxレスポンス
	function hmma_hmma013_hmma01359IfPage_ajaxAddSelectedList(res){

			if (res == null) {
				return;
			}
			//一行追加
			appendTableRow(res);
	}

	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma013_hmma01359IfPage_ajaxAddSelectedList, p);
  //追加ボタンを使用不可にする
  if (document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd).length > 0) {
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].disabled = true;
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].className = "btn1_on";
  }

}

/**
 * テーブルに一行追加
 */
function appendTableRow(dto) {

	//会社コード
	var coCd = dto.companyCd;
	//顧客コード
	var kyaCd = dto.kokyakuCd;
	//アンケート通知フラグ
	var kyaEnqFlg = dto.enqFlg;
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
	var tableElement = document.getElementById(tableId)
//	tableElement.style.width = "98.35%";
//  var tbodyElement = tableElement.getElementsByTagName("tbody")[0];
  var tbodyElement = document.createElement("tbody");
  tableElement.appendChild(tbodyElement);
  var trElement = document.createElement("tr");
  trElement.id = "expkorow";
	trElement.name = coCd+"_"+kyaCd;
	/*
	var tcnt = tableElement.rows.length;
	if ( tcnt % 2 ) {
	  trElement.className = "even";
	} else {
	  trElement.className = "odd";
	}
	*/
	trElement.className = "even";


	//除外ボタン
  var tdElement1 = document.createElement("td");
  tdElement1.style.width = "5%";
  tdElement1.aligin = "center";
  var btnElement1 = document.createElement("input");
  btnElement1.id = "del:0";
  btnElement1.setAttribute('type', 'button');
  btnElement1.setAttribute('value', '除外');
  btnElement1.className = "btn2";
  btnElement1.onclick = function() {
       delTableRow(coCd, kyaCd);
  };
  tdElement1.appendChild(btnElement1);

 	//フラグ
  var tdElement2 = document.createElement("td");
  tdElement2.style.width = "10%";
  tdElement2.style.textAlign = "center";
  if (kyaEnqFlg == true) {
      var textNode2 = document.createTextNode("希望する");
  } else {
      var textNode2 = document.createTextNode("希望しない");
  }
  tdElement2.appendChild(textNode2);

  //メールアドレス
  var tdElement3 = document.createElement("td");
  tdElement3.style.width = "25%";
  var textNode3 = document.createTextNode(kyaMailAddress);
  tdElement3.appendChild(textNode3);

 	//顧客名
  var tdElement4 = document.createElement("td");
  tdElement4.style.width = "20%";
  var textNode4 = document.createTextNode(kyaName);
  tdElement4.appendChild(textNode4);

  //住所
  var tdElement5 = document.createElement("td");
  tdElement5.style.width = "40%";
  var textNode5 = document.createTextNode(kyaCutAddressDsp);
  tdElement5.appendChild(textNode5);

  trElement.appendChild(tdElement1);
  trElement.appendChild(tdElement2);
  trElement.appendChild(tdElement3);
  trElement.appendChild(tdElement4);
  trElement.appendChild(tdElement5);
  tbodyElement.appendChild(trElement);
}

/**
 * 個別指定リストから削除
 */
function delTableRow(companyCd, kokyakuCd) {

	//Ajaxレスポンス
	function hmma_hmma013_hmma01359IfPage_ajaxDelSelectedList(res){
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
        　　if(tbodyElement.childNodes[ii].name == companyCd+"_"+kokyakuCd) {
        　　	tbodyElement.removeChild(tbodyElement.childNodes[ii]);
        			break;
        　　}
        　}
				}
    　}
	}
	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma013_hmma01359IfPage_ajaxDelSelectedList, p);
 	//追加ボタンを使用可能にする
  if (document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd).length > 0) {
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].disabled = false;
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].className = "btn1";
  }

}

