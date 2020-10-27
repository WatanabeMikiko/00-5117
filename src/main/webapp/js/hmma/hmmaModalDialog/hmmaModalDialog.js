/**
 * モーダルダイアログ共通処理
 *
 * モーダルダイアログからの戻り値の取得方法は、
 * ブラウザ毎によるというよりも、
 * 親画面や子画面のそれぞれの状況等により異なるため、
 * 必要な場合は、
 * showModalDialogメソッドの戻り値として受け取る場合と、
 * window.returnValueから取得する方法を2種類実行する。
 * モーダルダイアログを開いたときに呼び元pageクラスのpageScope変数が消える。その場合はURLに?newwindow=trueを付けると解決する
 */
function openModalDialog( page, dialogHeight, dialogWidth, resizable ) {

	//ブラウザのキャッシュで再読み込みされないケースがあるため、URLにダミー変数を付与する
	if(page.indexOf("?") == -1){
		page += "?dummy=" + new Date().getTime();
	}else{
		page += "&dummy=" + new Date().getTime();
	}

	var returnValue = "";

	if( resizable == null || resizable == '' ) {
		resizable = 'no';
	}

	returnValue = showModalDialog(page, '', 'dialogHeight:' + dialogHeight + ';dialogWidth:' + dialogWidth + ';resizable:' + resizable);
	if( null == returnValue || '' == returnValue ) {
		returnValue = window.returnValue;
		window.returnValue = null;
	}

	return returnValue;

}