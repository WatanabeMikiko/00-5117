 //署名内容を受取る
function returnSignature (sigText) {

	parent.callBackSigRefModal(sigText);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}