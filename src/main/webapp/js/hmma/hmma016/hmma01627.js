//インポート状況取得用のタイマ変数
var ptimer;

/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	if('true' == document.getElementById('impProgressDspFlg').value){
		//プログレスバー表示フラグがTRUEならプログレスバー設定
		setProgress();
	}
};

/**
 *	プログレスバー設定（Ajax）
 */
var o;
var first = 0;
var setProgress = function() {
	//Ajaxレスポンス
	function hmma_hmma016_hmma01627Page_ajaxGetProgress(res){
		if(null != res){
			//プログレスバー設定
//			myJsProgressBarHandler.setPercentage('importProgressBar',res.mailImportPercent);
			var p = {
				to: res.mailImportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.mailImportPercent - o.get_val();
				o.incr(inc);
			}
			
			//処理ステータス名称を設定
			if( res.mailImportStatusName == null ) {
				document.getElementById('importStatusName').value = "";
			} else {
				document.getElementById('importStatusName').value = res.mailImportStatusName;
			}
			//処理結果を設定
			document.getElementById('importResult').value = res.mailImportResult;
			if(res.mailImportPercent != 100){
				//インポートボタンを無効に
				document.getElementById('doImport').disabled = true;
				// タイマを設定
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
			}else{
				//インポートボタンを有効に
				document.getElementById('doImport').disabled = false;
				document.getElementById('importFile').value = res.mailImportFile;
				document.getElementById('importDatetime').value = res.mailImportDatetimeStr;
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01627Page_ajaxGetProgress);
}

//インポート時の確認
function importConfirm(){
  return window.confirm('メールデータをインポートします。よろしいですか？');
}


/**
 *	選択されたアプリに対するフォルダリストの設定
 */
var selRadio;
var createMpfList01627 = function() {
	//Ajaxレスポンス
	function hmma_hmma016_hmma01627Page_ajaxCreateMpfList(res){
    var select = document.getElementById("impMpfNo");
    var listcnt = select.length;
    for(var i = listcnt - 1; i >= 0; i--){
    	select.options[i] = null;
    }
    var rescnt = res.length;
    for(var i = 0; i < rescnt; i++){
    	select.options[i] = new Option(res[i].label,res[i].value);
    }
	}
	
	//パラメータ設定
	// 選択されたアプリ番号
	var mpaNoIndex = document.getElementById("impMpaNoItems").selectedIndex;
	var mpaNo = document.getElementById("impMpaNoItems").options[mpaNoIndex].value;
	if( selRadio == null || selRadio == "" ) {
		selRadio = "1"
	}
  var p = {"impMpaNo":mpaNo, "impMailFormat":selRadio };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01627Page_ajaxCreateMpfList, p);

}

/**
 *	選択されたアプリに対する状況リストの設定
 */
var createMpsList01627 = function() {
	//Ajaxレスポンス
	function hmma_hmma016_hmma01627Page_ajaxCreateMpsList(res){
    var select = document.getElementById("impMpsNoItems");
    var listcnt = select.length;
    for(var i = listcnt - 1; i >= 0; i--){
    	select.options[i] = null;
    }
    var rescnt = res.length;
    for(var i = 0; i < rescnt; i++){
    	select.options[i] = new Option(res[i].label,res[i].value);
    }
	}
	
	//パラメータ設定
	// 選択されたアプリ番号
	var mpaNoIndex = document.getElementById("impMpaNoItems").selectedIndex;
	var mpaNo = document.getElementById("impMpaNoItems").options[mpaNoIndex].value;
	if( selRadio == null || selRadio == "" ) {
		selRadio = "1"
	}
  var p = {"impMpaNo":mpaNo, "impMailFormat":selRadio };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01627Page_ajaxCreateMpsList, p);

}

var clickRecRadio = function() {
	selRadio = "1";
	createMpfList01627();
}

var clickSendRadio = function() {
	selRadio = "2";
	createMpfList01627();
}
