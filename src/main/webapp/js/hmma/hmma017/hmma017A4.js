/**
 * ready
 */
$( function() {

	if( $('#closeFlg').val() == "true") {
		parent.parent.callBackSalesHistoryDialog();
	}
} );

/**
 * モーダルクローズ処理
 */
function closeModal() {

	parent.parent.$('#close').click();
}