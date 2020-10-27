
//選択ボタン
function returnNlt( nltNo ){
	parent.returnValue = nltNo;
	parent.close();
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmitNltNo( btnId , nltNo) {
	document.getElementById('nltNo-30').value = nltNo;
	document.getElementById( btnId ).click();
}

