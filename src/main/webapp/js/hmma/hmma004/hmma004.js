//購読登録時の確認
function mgRegistConfirm(){
  return window.confirm('購読登録します。よろしいですか？');
}

//購読解除時の確認
function mgCancelConfirm(){
  return window.confirm('購読解除します。よろしいですか？');
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}

//ページ遷移
function movePage004( appId, btnId, page, clkPrevFlg, clkNextFlg ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById(btnId).click();
}
