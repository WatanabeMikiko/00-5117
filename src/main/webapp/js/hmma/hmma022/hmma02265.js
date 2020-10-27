/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close02265').click();
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmitNewWindow(formId,btnId) {
	// ボタンがなかったら終了。
	if(!document.getElementById(btnId)){
		return;
	}
	
	formTarget = document.getElementById( formId ).target;
	document.getElementById( formId ).target='_blank';
	document.getElementById( btnId ).click();
	document.getElementById( formId ).target = formTarget;
	submitcount = 0;
}
