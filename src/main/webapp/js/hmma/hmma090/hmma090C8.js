//エクスポート状況取得用のタイマ変数
var exptimer;

/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	if('true' == document.getElementById('expProgressDspFlg').value){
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
	function hmma_hmma090_hmma090C8Page_ajaxGetProgress(res){
		if(null != res){
//			myJsProgressBarHandler.setPercentage('exportProgressBar',res.sptExportPercent);	//プログレスバー設定
			var p = {
				to: res.sptExportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.sptExportPercent - o.get_val();
				o.incr(inc);
			}

			document.getElementById('exportStatusName').value = res.sptExportStatusName;		//処理ステータス名称を設定
			document.getElementById('exportResult').value = res.sptExportResult;						//処理結果を設定

			document.getElementById('exportDatetime').value = res.sptExportDatetimeStr;

			if(res.sptExportPercent != 100){
				//エクスポートボタン、ダウンロードボタンを無効に
				document.getElementById('doExportLink').className = "btn btn_7c_disabled centerAuto";
				document.getElementById('doExport').disabled = true;
				document.getElementById('doDownloadLink').className = "btn btn_6c_disabled";
				document.getElementById('doDownload').disabled = true;
				// タイマを設定し再呼び出し
				clearTimeout(exptimer);
				exptimer = setTimeout('setProgress()', 1000);
			}else{
				//エクスポートボタンを有効に
				document.getElementById('doExportLink').className = "btn btn_7c centerAuto";
				document.getElementById('doExport').disabled = false;
				if(res.sptExportExist == true){
					alert("エクスポートが完了しました。ダウンロードボタンをクリックしてファイルを保存してください。");
					//ダウンロードボタンを有効に
					document.getElementById('doDownloadLink').className = "btn btn_6c";
					document.getElementById('doDownload').disabled = false;
				}
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma090_hmma090C8Page_ajaxGetProgress);
}

//エクスポート時の確認
function exportConfirm(){
  return window.confirm('シフト表をエクスポートします。よろしいですか？');
}
