//ページ遷移
function movePage001( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;

	document.getElementById(btnId).click();
}

//送信時の確認
function sendConfirmSubmit(btnId){

  if (window.confirm('送信します。よろしいですか？')) {
		document.getElementById( btnId ).click();
  }
}

//配送会社の選択
function cspPostageClick(cspPostageCd){

	document.getElementById('selCspPostageCd').value = cspPostageCd;
}

//配送会社の選択
function csfMethodClick(csfMethodCd){

	document.getElementById('selCsfMethodCd').value = csfMethodCd;
}

//キーワード検索
function clickSearchKeyWord(){

	//newwindow=true付けないと、店舗編集（バックエンド）からプレビューで開いたときにキーワード検索すると
	//店舗編集（バックエンド）の画像が消える
	location.href="../hmme001/hmme00111.html?newwindow=true&layoutSearchFlg=true&allGoodsGroup=false&searchKeyWord=" + encodeURI(document.getElementById('searchKeyWordLayout').value) +
						"&selGoodsGroup=" +
						"&eCompanyCd=" + document.getElementById('eCompanyCd').value +
						"&eOfficeCd=" + document.getElementById('eOfficeCd').value;

}



