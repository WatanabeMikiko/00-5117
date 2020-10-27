
/**
 * 初期化
 */
window.onload=function(){
}

/**
 * モーダルクローズ処理
 */
function closeModal02906(mode) {
	if (true == mode) {

		// 通常クローズの場合
		var targetYMD = $("#targetYMD").val() ;
		var startNo = $("#startNo").val() ;

		if ("" == targetYMD) {
			window.alert("出力年月日を入力してください。");
			return ;
		}
		if ("" == startNo || startNo.length < 6){
			window.alert("１行目の通し番号には６桁を入力してください。");
			return;
		}

		parent.callBackSetCVSConditionDialog(targetYMD, startNo) ;
	}

	if( parent.callBackSetCVSConditionDialog != null ) {
		parent.$('#close02906').click();
	} else {
		// parent.callBackSetCVSConditionDialog関数が認識できない場合は、従来のIEモーダル処理とみなす。
		parent.close();
	}
}
