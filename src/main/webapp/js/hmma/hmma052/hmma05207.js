/**
 * ページロード時設定・処理
 */
var selectKokyakuData = function( selectedKokyakuCd, selectedKokyakuName ) {
	
	if( navigator.appName == "Microsoft Internet Explorer" || navigator.userAgent.indexOf( "MSIE" ) != -1 ) {
		returnValue = selectedKokyakuCd + "," + selectedKokyakuName;
	} else {
		window.opener.returnValue = selectedKokyakuCd + "," + selectedKokyakuName;
	}
	self.window.close();
}
