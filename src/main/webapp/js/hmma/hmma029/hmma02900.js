/**
 * 	選択店舗グループを返す
 */
function selectTenpoGroupReturn(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName){

	if( parent.callBackTenpoGroupDialog != null ) {
		parent.callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName);
	} else {
		// parent.callBackTenpoGroupDialog関数が認識できない場合は、従来のIEモーダル処理とみなす。
		returnValue = tenpoGroupNo + "#$%" + tenpoGroupKbn + "#$%" + tenpoGroupClass + "#$%" + tenpoGroupName;
		self.window.close();
	}
}

/**
 * モーダルクローズ処理
 */
function closeModal() {

	if( parent.callBackTenpoGroupDialog != null ) {
		parent.$('#close').click();
	} else {
		// parent.callBackTenpoGroupDialog関数が認識できない場合は、従来のIEモーダル処理とみなす。
		parent.close();
	}
}
