/**
 * 決定ボタン押下時
 */
function clickDecide() {
	var ret = 
		document.getElementById( 'mtToAddressAdd' ).value +
		',' +
		document.getElementById( 'mtCcAddressAdd' ).value +
		',' +
		document.getElementById( 'mtBccAddressAdd' ).value;
		
	if( navigator.appName == "Microsoft Internet Explorer" || navigator.userAgent.indexOf( "MSIE" ) != -1 ) {
		returnValue = ret;
	} else {
		window.opener.returnValue = ret;
	}
	self.window.close();
}

/**
 * 送信元を受取る
 */
function clickDecide() {
	
	parent.callBackSelAddressModal($("#mtToAddressAdd").val(),$("#mtCcAddressAdd").val(),$("#mtBccAddressAdd").val());

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}