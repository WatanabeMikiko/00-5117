/**
 * 送信元を受取る
 */
function returnSignature(sigText) {

	parent.callBackSigRefModal(sigText);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}