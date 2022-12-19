var hmma00222Window;
var hmma00224Window;

//用紙サイズ、印刷の向き、テキストの向き変更時、各項目の位置初期化確認
function initFormConfirm(){
	if (document.getElementById('prePutFormY').value != document.getElementById('putFormY').value
				|| document.getElementById('prePutFormX').value != document.getElementById('putFormX').value) {
  	if (window.confirm('用紙サイズが変更されたため各項目の位置が初期化されます。よろしいですか？')) {
  		document.getElementById('initFormFlg').value = true;;
  		return true;
  	} else {
  		document.getElementById('initFormFlg').value = false;;
  		return false
  	}

	} else if (document.getElementById('prePutPrintDest').value != getRadioValue("putPrintDest")) {
  	if (window.confirm('印刷の向きが変更されたため各項目の位置が初期化されます。よろしいですか？')) {
  		document.getElementById('initFormFlg').value = true;;
  		return true;
  	} else {
  		document.getElementById('initFormFlg').value = false;;
  		return false
  	}

	} else if (document.getElementById('prePutTextDest').value != getRadioValue("putTextDest")) {
		if (window.confirm('テキストの向きが変更されたため各項目の位置が初期化されます。よろしいですか？')) {
			document.getElementById('initFormFlg').value = true;;
  		return true;
  	} else {
  		document.getElementById('initFormFlg').value = false;;
  		return false
  	}

	} else {
  	document.getElementById('initFormFlg').value = false;;
		return true;

	}

}

/**
 * ウインドウクローズ
 */
function closeHmma00222Window(){
	//window.parent.close();
	//window.parent.hmma00206Form.haUserName.focus();
	window.parent.hmma00221DummyForm.submit();
	window.parent.hmma00222Window.remove();
}

/**
 * ウインドウクローズ
 */
function closeHmma00224Window(){
	//window.parent.close();
	//window.parent.hmma00206Form.haUserName.focus();
	window.parent.hmma00221DummyForm.submit();
	window.parent.hmma00224Window.remove();
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//ページ遷移
function movePage002( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

//削除確認ダイアログ表示
function deleteConfirm(){
	return window.confirm('削除します。よろしいですか？\r\n店舗を削除するとその店舗の売上データや予約情報が全て削除されます。\r\n復元することは出来ません。');
}
