
/**
 * 添付ファイル選択イベントハンドラ
 */
function selectedAttachFile( id ) {
	try{
		document.getElementById( id ).click();
	} catch(e) {
		alert("ファイルアップロードに失敗しました。");
	}
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}
