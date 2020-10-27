/**
 * ready
 */
$( function() {
	if($("#closeFlg").val() == "true"){
		parent.parent.callBackRfValuesModal();
	}

} );

/**
 * リンククリックでサブミット動作させる
 */
function linkSettingConfirmSubmit( btnId ) {
  if (window.confirm('設定します。よろしいですか？')) {
	  $("#closeFlg").val(true);
	  document.getElementById( btnId ).click();
  }
}

/**
 * モーダルクローズ処理
 */
function closeModal() {

	parent.parent.$('#close').click();
}