//送信先を受取る
function returnSender (sAddress) {
	parent.callBackNewsLetterMailTestRecieverModal(sAddress);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}