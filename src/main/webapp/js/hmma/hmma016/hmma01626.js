/**
 * 送信元を受取る
 */
function clickDecide(smsNo) {

	parent.callBackSigRefModal(smsNo);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}