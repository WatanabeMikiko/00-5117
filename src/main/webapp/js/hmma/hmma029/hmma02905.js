/**
 * 初期化
 */
window.onload=function(){
}

/**
 * モーダルクローズ処理
 */
function closeModal02905(mode) {
	if (true == mode) {
		// 通常クローズの場合
		var orderNo = $("#orderNo").val() ;
		var csvListType = $("#csvListType").is(':checked') ;
		var pdfListType = $("#pdfListType").is(':checked') ;

		parent.callBackSelectPrintTypeDialog(orderNo, csvListType, pdfListType) ;
	}

	if( parent.callBackSelectPrintTypeDialog != null ) {
		parent.$('#close02905').click();
	} else {
		// parent.callBackTenpoGroupDialog関数が認識できない場合は、従来のIEモーダル処理とみなす。
		parent.close();
	}
}
