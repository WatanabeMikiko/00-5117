/*
 * 注文入力画面に遷移
 */
var saleButtonClick = function() {
	
	if (document.getElementById("saleFlg").value == "true") {
		document.getElementById("saleFlg").value = "false";
		document.getElementById("saleButton").value = "適用する";
		document.getElementById("saleDisp").innerHTML = "セールを適用しない";		
	} else {
		document.getElementById("saleFlg").value = "true";
		document.getElementById("saleButton").value = "適用しない";
		document.getElementById("saleDisp").innerHTML = "現在セール適応中です。";
	}
}

/*
 * 注文入力画面に遷移
 */
var doHmmh00103Submit = function( consumerGroupKbn ) {
	
	document.getElementById("consumerGroupKbn").value = consumerGroupKbn;
	
	document.getElementById("doHmmh00103").click();
}
