/**
 * 初期化
 */
window.onload=function(){
}

/**
 * モーダルクローズ処理
 */
function closeModal(mode) {
	if (true == mode) {
		// 通常のクローズ
		var authUserId = $("#authUserListSelected").val();
		parent.callBackAuthRequestDialog(authUserId);
	} else {
		parent.callBackAuthRequestDialog("");
	}
}

/**
 * 承認ユーザ選択時処理
 */
var changeAuthUserList = function(){
	$("#authUserListSelected").val($("#authUserList").val());
}