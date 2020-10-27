//配信リストのID
var tableId = "selectedList";
//表示ページ
var currentPageNo = 0;
//1ページの顧客表示件数
var dispcnt = 100;
//ページ遷移のリンク表示数
var pagelinkcnt = 10;

/**
 * レコード件数からページ総数を取得
 */
function getAllPageCount(allcnt) {

		var allpage = 0;
		if (allcnt > 0) {
				allpage = allcnt/dispcnt;
				if ((allpage-Math.floor(allpage)) > 0) {
					allpage = Math.floor(allpage)+1;
				} else {
					allpage = Math.floor(allpage);
				}
		}
		return allpage;
}

/**
 * 配信リストのクリア
 */
function clearTable(pageNo) {

	currentPageNo = pageNo;

	document.body.style.cursor = 'wait';

	//配信リストを消して作り直す
	var tableElement = document.getElementById(tableId);
	tableElement.parentNode.removeChild(tableElement);
  tableElement = document.createElement("table");
  tableElement.setAttribute('id', tableId);
  tableElement.setAttribute('width', "100%");
  tableElement.setAttribute('class', "maillist");

	var selectedRange = document.getElementById("selectedRange");
  selectedRange.appendChild(tableElement);
}


/**
 * 配信リストの作成
 */
function initTable(res) {

			if (res == null) {
				document.body.style.cursor = 'auto';
   			document.getElementById("isNotableSelectedKokyakuList").style.display = "";
   			document.getElementById("isableSelectedKokyakuList").style.display = "none";
				return;
			}
   	  var kokyakuList = res.list;

   		//配信リストの表示切り替え
   		if (kokyakuList.length > 0) {
   			document.getElementById("isNotableSelectedKokyakuList").style.display = "none";
   			document.getElementById("isableSelectedKokyakuList").style.display = "";
   		} else {
   			document.getElementById("isNotableSelectedKokyakuList").style.display = "";
   			document.getElementById("isableSelectedKokyakuList").style.display = "none";
   		}

			//追加件数
      document.getElementById("selectedKokyakuCnt").innerHTML = res.allcnt;
			//全ページ数
			allpage = getAllPageCount(res.allcnt);

			//表示したページをサーバから受け取る
			currentPageNo = res.tmpNowPageNum;
			//前リンク
			if (currentPageNo > 1) {
	      document.getElementById("tmpPrevLink").innerHTML =
            	"<a " +
            	"   href='javascript:void(0);'" +
            	"   onclick='initTableRow(" + (currentPageNo-1) + ");'" +
            	"   style='cursor:pointer;text-decoration: none;'>" +
            	"   <img src='../../../img/hmma/buttons/btn_left03_off.gif' style='padding-bottom:5px; _margin-bottom:4px;' />前へ" +
            	"</a>";
			} else {
	      document.getElementById("tmpPrevLink").innerHTML = "";
			}
			//ページ遷移の表示
			//ページは10件単位で表示
    	//終了ページ
    	var endpage;
    	if ((currentPageNo%pagelinkcnt) == 0) {
    		endpage = currentPageNo;
    	} else {
    		endpage = (Math.floor(currentPageNo/pagelinkcnt)+1)*pagelinkcnt;
    	}
    	//開始ページ
    	var startpage = endpage-pagelinkcnt+1;

			//ページリンク
			var tmpPageItems = "";
			for (i = startpage; i<=endpage; i++) {
				if (i > allpage) {
					break;
				}
				if (i == currentPageNo) {
							tmpPageItems += "<span class='stay'>" + i + "</span>";
				} else {
							tmpPageItems +=
                		"<span><a id='pageNumLinksBottom' shape='rect' style='cursor:pointer;' onclick='initTableRow("+i+")'>" +
                			i +
                		"</a></span>";
				}
			}
      document.getElementById("tmpPageItems").innerHTML = tmpPageItems;

			//次へリンク
			if (currentPageNo < allpage) {
	      document.getElementById("tmpNextLink").innerHTML =
            	"<a " +
            	"   href='javascript:void(0);'" +
            	"   onclick='initTableRow(" + (currentPageNo+1) + ");'" +
            	"   style='cursor:pointer;text-decoration: none;'>" +
            	"	次へ</a><img src='../../../img/hmma/buttons/btn_right03_off.gif' style='padding-bottom:5px; _margin-bottom:4px;' />";
			} else {
	      document.getElementById("tmpNextLink").innerHTML = "";
			}

    	for(j=0; j<kokyakuList.length; j++) {
     		var dto = kokyakuList[j];
    		//一行追加
    		appendTableRow(dto);
    	}
			document.body.style.cursor = 'auto';
}

//配信リストの追加
function addTable(res) {

			if (res == null) {
				return;
			}
			//追加後に配信リストの再作成。最後のページを表示
			initTableRow(0);

			//配信リストの表示切り替え
    	document.getElementById("isNotableSelectedKokyakuList").style.display = "none";
    	document.getElementById("isableSelectedKokyakuList").style.display = "";
      //配信件数
      document.getElementById("selectedKokyakuCnt").innerHTML = eval(document.getElementById("selectedKokyakuCnt").innerHTML)+1;
}


function disableAddButton(companyCd, kokyakuCd) {

  //追加ボタンを使用不可にする
  if (document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd).length > 0) {
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].disabled = true;
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].className = "addButtonMG_off";
  }
}


//選択済み顧客テーブルに一行追加
//表示項目を変更する場合は、各ページのjsでオーバーライド
function appendTableRow(dto) {

	//会社コード
	var coCd = dto.companyCd;
	//顧客コード
	var kyaCd = dto.kokyakuCd;
	//メールアドレス
	var kyaMailAddress = dto.kyaMailAddress;
	if (kyaMailAddress == null) {
		kyaMailAddress = "";
	}
	//氏名
	var kyaName = dto.kyaNameCut;
	if (kyaName == null) {
		kyaName = "";
	}


	var tableElement = document.getElementById(tableId);
  //var tbodyElement = tableElement.getElementsByTagName("tbody")[0];
  var tbodyElement = document.createElement("tbody");
  tableElement.appendChild(tbodyElement);

  var trElement = document.createElement("tr");
  trElement.id = "expkorow";
	trElement.name = coCd+"_"+kyaCd;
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
       delTableRow(coCd, kyaCd);
  };
  //var btnElement1Img = document.createElement("img");
  //btnElement1Img.setAttribute('src', '../../../img/hmma/buttons/btn_exclusion_off.jpg');
  //btnElement1.appendChild(btnElement1Img);
  tdElement1.appendChild(btnElement1);

  //メールアドレス
  var tdElementP3 = document.createElement("p");
  var tdElement3 = document.createElement("td");
  tdElement3.align = "left";
  tdElementP3.className = "mgListTh";
  tdElement3.style.width = "140px";
  var textNode3 = document.createTextNode(kyaMailAddress);
  tdElement3.appendChild(tdElementP3);
  tdElementP3.appendChild(textNode3);

 	//顧客名
  var tdElement4 = document.createElement("td");
  var tdElementP4 = document.createElement("p");
  tdElementP4.className = "mgListTd";
  tdElement4.align = "left";
  var textNode4 = document.createTextNode(kyaName);
  tdElement4.appendChild(tdElementP4);
  tdElementP4.appendChild(textNode4);

  trElement.appendChild(tdElement1);
  //trElement.appendChild(tdElement2);
  trElement.appendChild(tdElement3);
  trElement.appendChild(tdElement4);
  //trElement.appendChild(tdElement5);
  tbodyElement.appendChild(trElement);
}

/**
 * その他検索条件の表示切り換え
 */
function dispDetail() {
	if (document.getElementById("step1other").style.display == "none") {
		document.getElementById("step1other").style.display = "";
		document.getElementById("step1otherOpen-30").value = true;
		document.getElementById("detailImg").src = "../../../img/hmma/buttons/close_detail.gif";

	} else {
		document.getElementById("step1other").style.display = "none";
		document.getElementById("step1otherOpen-30").value = false;
		document.getElementById("detailImg").src = "../../../img/hmma/buttons/open_detail.gif";
	}
}

/**
 * 顧客が選択されていない場合にアラートを出力
 */
function selectedCheckSubmit(methodId) {
 	if (eval(document.getElementById("selectedKokyakuCnt").innerHTML) == 0) {
      if (window.confirm('顧客が選択されていません。このまま進めますか？')){
     		linkSubmit(methodId);
      } else {
      	return false;
      }
	}	else {
   		linkSubmit(methodId);
	}
}

/**
 * 配信リストの再作成
 */
function replaceTable(res) {

			if (res == null) {
				return;
			}

			//全ページ数
			var allpage = getAllPageCount(res.allcnt);

			//削除後に配信リストの再作成。現在のページを表示。最後の顧客を除外した場合は前のページを表示
			if (currentPageNo <= allpage) {
				initTableRow(currentPageNo);
			} else {
				initTableRow(currentPageNo-1);
			}
}

/**
 * 追加ボタンを使用可能にする
 */
function ableAddButton(companyCd, kokyakuCd) {

 	//追加ボタンを使用可能にする
  if (document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd).length > 0) {
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].disabled = false;
      document.getElementsByName("addButton"+companyCd+"_"+kokyakuCd)[0].className = "addButtonMG";
  }

  //配信件数
  document.getElementById("selectedKokyakuCnt").innerHTML = eval(document.getElementById("selectedKokyakuCnt").innerHTML)-1;
 	//配信リストの表示切り換え
 	if (eval(document.getElementById("selectedKokyakuCnt").innerHTML) == 0) {
		document.getElementById("isNotableSelectedKokyakuList").style.display = "";
		document.getElementById("isableSelectedKokyakuList").style.display = "none";
 	}
}

