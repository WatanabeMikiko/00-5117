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

//削除時の確認
var smgDeleteConfirm = function(methodId) {
  if (window.confirm('削除します。よろしいですか？')){
	  linkSubmit(methodId);
  } else {
  	return false;
  }
}
