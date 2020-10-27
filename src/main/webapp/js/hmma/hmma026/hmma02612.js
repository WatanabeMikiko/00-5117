/**
 * 送信元を受取る
 */
function returnSender(sAddress, sName) {
	
	parent.callBackNewsLetterSenderDialog(sAddress,sName);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {

	parent.$('#close').click();
}
