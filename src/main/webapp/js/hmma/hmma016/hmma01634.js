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
	function hmma_hmma016_hmma01634Page_ajaxGetProgress(res){
		if(null != res){
			//プログレスバー設定
//			myJsProgressBarHandler.setPercentage('importProgressBar',res.mailTmpImportPercent);
			var p = {
				to: res.mailTmpImportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.mailTmpImportPercent - o.get_val();
				o.incr(inc);
			}
			
			//処理ステータス名称を設定
			if( res.mailTmpImportStatusName == null ) {
				document.getElementById('importStatusName').value = "";
			} else {
				document.getElementById('importStatusName').value = res.mailTmpImportStatusName;
			}
			//処理結果を設定
			document.getElementById('importResult').value = res.mailTmpImportResult;
			if(res.mailTmpImportPercent != 100){
				//インポートボタンを無効に
				document.getElementById('doImport').disabled = true;
				// タイマを設定
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
			}else{
				//インポートボタンを有効に
				document.getElementById('doImport').disabled = false;
				document.getElementById('importFile').value = res.mailTmpImportFile;
				document.getElementById('importDatetime').value = res.mailTmpImportDatetimeStr;
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01634Page_ajaxGetProgress);
}

//インポート時の確認
function importConfirm(){
  return window.confirm('メールテンプレートデータをインポートします。よろしいですか？');
}
