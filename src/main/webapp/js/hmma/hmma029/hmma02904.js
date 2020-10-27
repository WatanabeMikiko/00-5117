/**
 * 初期化
 */
window.onload=function(){
}

/**
 * モーダルクローズ処理
 */
function closeModal(mode) {
	parent.callAddGoodsDialog() ;

	if( parent.callAddGoodsDialog != null ) {
		parent.$('#close').click();
	} else {
		// parent.callBackTenpoGroupDialog関数が認識できない場合は、従来のIEモーダル処理とみなす。
		parent.close();
	}
}
