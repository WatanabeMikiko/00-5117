var tableId = "selectedList";


/*
 *
 */
function initTableRow()
{

	document.body.style.cursor = 'wait';
	/** エラー時に再度実行されるので追加
	 * @author shimajiri:2010/10/21
	 */
 	document.getElementById("regOfficeCdList").value = "";


 	//Ajaxレスポンス
	function hmma_hmma001_hmma00115Page_ajaxInitSelectedList(res){
		if (res == null) {
			document.body.style.cursor = 'auto';
			document.getElementById("isNotableSelectedTenpoList").style.display = "";
			document.getElementById("isableSelectedTenpoList").style.display = "none";
			return;
		}
		var kokyakuList = res;

		//配信リストの表示切り替え
		if (kokyakuList.length > 0) {
			document.getElementById("isNotableSelectedTenpoList").style.display = "none";
			document.getElementById("isableSelectedTenpoList").style.display = "";
		} else {
			document.getElementById("isNotableSelectedTenpoList").style.display = "";
			document.getElementById("isableSelectedTenpoList").style.display = "none";
		}
		for(j=0; j<kokyakuList.length; j++) {
			var dto = kokyakuList[j];
			//一行追加
			appendTableRow(dto);
		}
		document.body.style.cursor = 'auto';
	}
	var flg = document.getElementById("allSelectFlg").value;
	var tgNo = document.getElementById("syozokuGroupNo").value;
	var param = {"allSelectFlg":flg,"syozokuGroupNo":tgNo};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma001_hmma00115Page_ajaxInitSelectedList, param);

}


/**
 * 個別指定リストへ追加
 */
function addTableRow(officeCd)
{


	//Ajaxレスポンス
	function hmma_hmma001_hmma00115Page_ajaxAddSelected(res){

		if (res == null) {
			return;
		}
		//一行追加
		appendTableRow(res);

		//配信リストの表示切り替え
		document.getElementById("isNotableSelectedTenpoList").style.display = "none";
		document.getElementById("isableSelectedTenpoList").style.display = "";
		//配信件数
		document.getElementById("selectedTenpoCnt").innerHTML = new Number(document.getElementById("selectedTenpoCnt").innerHTML)+1;
	}

	//パラメータ設定
	var p = {"officeCd":officeCd};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma001_hmma00115Page_ajaxAddSelected, p);
	//追加ボタンを使用不可にする
	if (document.getElementsByName("addButton"+officeCd).length > 0) {
		document.getElementsByName("addButton"+officeCd)[0].disabled = true;
		document.getElementsByName("addButton"+officeCd)[0].className = "addButtonMG_off";
	}

}

/**
 * テーブルに一行追加
 */
function appendTableRow(dto) {

	//顧客コード
	var ofCd = dto.officeCd;
	//店舗名
	var officeName = dto.ofName;
	if (officeName == null) {
		officeName = "";
	}

	var tableElement = document.getElementById(tableId);
	var tbodyElement = document.createElement("tbody");
	tableElement.appendChild(tbodyElement);

	var trElement = document.createElement("tr");
	trElement.id = "expkorow";
	trElement.name = ofCd;
	var tcnt = tableElement.rows.length;
	if (tcnt % 2) {
		trElement.className = "table_alt";
	}


	//除外ボタン
	var tdElement1 = document.createElement("td");
	tdElement1.style.width = "1px";
	tdElement1.className = "mgButtonTd";
	tdElement1.align = "left";
	var btnElement1 = document.createElement("input");
	btnElement1.id = "del:0";
	btnElement1.setAttribute('type', 'button');
	btnElement1.className = "exclusionButtonMG";
	btnElement1.onclick = function() {
		delTableRow(ofCd);
	};
	tdElement1.appendChild(btnElement1);

	//店舗名
	var tdElementP3 = document.createElement("p");
	var tdElement3 = document.createElement("td");
	tdElement3.align = "left";
	tdElementP3.className = "mgListTh";
	tdElement3.style.width = "120px";
	var textNode3 = document.createTextNode(officeName);
	tdElement3.appendChild(tdElementP3);
	tdElementP3.appendChild(textNode3);

	trElement.appendChild(tdElement1);
	trElement.appendChild(tdElement3);
	tbodyElement.appendChild(trElement);
	moveList(ofCd);
}

/**
 * 個別指定リストから削除
 */
function delTableRow(officeCd) {

	var tableElement = document.getElementById(tableId)
	var tbodyElement;
	for (i = 0; i < tableElement.childNodes.length; i = i +1){
		if (tableElement.childNodes[i].tagName == "TBODY") {
			tbodyElement = tableElement.childNodes[i];

			//対象の行を削除
			for (ii = 0; ii < tbodyElement.childNodes.length; ii = ii +1){
				if(tbodyElement.childNodes[ii].name == officeCd) {
					tbodyElement.removeChild(tbodyElement.childNodes[ii]);
					break;
				}
			}
		}
	}
	//追加ボタンを使用可能にする
	if (document.getElementsByName("addButton"+officeCd).length > 0) {
		document.getElementsByName("addButton"+officeCd)[0].disabled = false;
		document.getElementsByName("addButton"+officeCd)[0].className = "addButtonMG";
	}

	//配信件数
	document.getElementById("selectedTenpoCnt").innerHTML = new Number(document.getElementById("selectedTenpoCnt").innerHTML)-1;
	//配信リストの表示切り換え
	if (new Number(document.getElementById("selectedTenpoCnt").innerHTML) == 0) {
		document.getElementById("isNotableSelectedTenpoList").style.display = "";
		document.getElementById("isableSelectedTenpoList").style.display = "none";
	}
	removeList(officeCd);
}

/**
 * 全件選択
 */
function allSelect(){

	document.getElementById("allSelectFlg").value = true;
}

/**
 * 全件削除
 */
function allDelete(){

	document.getElementById("allSelectFlg").value = false;
	document.getElementById("regOfficeCdList").value = "";
}

/**
 * リスト追加
 */
function moveList(officeCd){

	var regOfficeCdList = document.getElementById("regOfficeCdList");

	if(regOfficeCdList.value == null){
		regOfficeCdList.value = "";
	}
	regOfficeCdList.value += officeCd + ",";
}

/**
 * リスト削除
 */
function removeList(officeCd){

	var regOfficeCdList = document.getElementById("regOfficeCdList");

	var regOfficeCd = regOfficeCdList.value.split(",");
	regOfficeCdList.value = "";
	for(var cnt = 0; cnt < regOfficeCd.length; cnt++ ){
		if(regOfficeCd[cnt] != officeCd){
			regOfficeCdList.value += regOfficeCd[cnt] + ",";
		}
	}
}
