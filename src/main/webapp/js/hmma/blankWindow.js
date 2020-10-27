/**
 * 2重サブミット防止制御
 */
var submitcount = 0;
function doubleSubmitChk() {
	if (submitcount > 0) {
		alert("処理中です。しばらくお待ちください。");
		return false;
	} else {
		submitcount++;
		return true;
	}
}
window.onunload=function(e){
  submitcount = 0;
}
