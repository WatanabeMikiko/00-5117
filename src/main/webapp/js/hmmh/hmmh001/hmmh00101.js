/*
 * 顧客種別選択画面に遷移
 */
var doHmmh00102Submit = function( haUserId, haUserName ) {
	
	document.getElementById("tantouId").value = haUserId;
	document.getElementById("tantouName").value = haUserName;
	
	document.getElementById("doHmmh00102").click();
}
