/**
 * 送信元を受取る
 */
function returnSignature(nlsText) {

	parent.callBackSigRefModal(nlsText);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}