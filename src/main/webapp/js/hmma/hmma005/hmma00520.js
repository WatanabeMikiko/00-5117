/**
 * 送信元を受取る
 */
function returnSender(sAddress, sName) {

	parent.callBackMailSenderModal(sAddress, sName);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}