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
