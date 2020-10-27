/**
 * 送信元を受取る
 */
function returnSender(sAddress) {

	parent.callBackMailReciverModal(sAddress);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}