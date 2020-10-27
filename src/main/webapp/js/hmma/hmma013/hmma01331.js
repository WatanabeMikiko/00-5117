//バッチ集計時の確認
var totalingConfirm = function() {
//  return window.confirm('バッチ集計指示を行ってよろしいですか？');
		document.getElementById("initFlg").value = "1";
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}