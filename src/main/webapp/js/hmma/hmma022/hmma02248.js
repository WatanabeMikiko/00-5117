//送信先を受取る
function returnSender (sAddress) {
	parent.callBackAfterFollowMailTestRecieverModal(sAddress);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}