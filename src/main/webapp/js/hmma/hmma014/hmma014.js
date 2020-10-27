//送信時の確認
var smgSendConfirm = function() {
  return window.confirm('送信してよろしいですか？');
}

function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}