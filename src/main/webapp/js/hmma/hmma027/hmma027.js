/**
 * 売上目標が入力されていた場合、保存を確認してから遷移
 */
function linkSubmitSaveAlert( btnId ){
	
	document.getElementById( "objSaveFlag" ).value = false;
	
	if (document.getElementById('moveAlertFlg').value == "true") {
		if(window.confirm("売上目標が入力されています。保存しますか？")){
			//OKが選択された場合
			document.getElementById( "objSaveFlag" ).value = true;
		}
	}	
	document.getElementById( btnId ).click();
}

/**
 * 売上目標が入力されていた場合、保存してから遷移
 */
function linkSubmitSave( btnId ){
	
	document.getElementById( "objSaveFlag" ).value = false;
	
	if (document.getElementById('moveAlertFlg').value == "true") {
		document.getElementById( "objSaveFlag" ).value = true;
	}
	
	document.getElementById( btnId ).click();
}

/**
 * 保存確認
 */
function saveConfirm(obj){
	
	return window.confirm(obj + "を保存します。よろしいですか？");
}
