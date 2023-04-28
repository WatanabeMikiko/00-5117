//エクスポート状況取得用のタイマ変数
var ptimer;
var infiniteLoopFlag = false;
var loopCnt = 0;

/*
 * ウインドウオンロード
 */
window.onload = function() {

	//接続情報の書き込み
	loadWindow();
	if ('true' == document.getElementById('expProgressDspFlg').value) {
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

	window.location.hash = "expResult";
	//Ajaxレスポンス
	function hmma_hmma021_hmma021P0Page_ajaxGetProgressSales(res) {
		if (null != res) {
			//			myJsProgressBarHandler.setPercentage('exportProgressBar',res.exPercent);	//プログレスバー設定
			var p = {
				to: res.exPercent
			};
			if (o == null) {
				o = new html5jp.progress("progressBar", p);
			}
			if (0 == first) {
				o.draw();
				first = 1;
			} else {
				var inc = res.exPercent - o.get_val();
				o.incr(inc);
			}

			document.getElementById('exportStatusName').value = res.kokyakuExportStatusName;			//処理ステータス名称を設定
			document.getElementById('exportResult').value = res.kokyakuExportResult;							//処理結果を設定

			if(res.exPercent == 100 && res.kokyakuExportResult == "" && !infiniteLoopFlag)			
			{			
				if(loopCnt > 3)
				{
					//this means there is something wrong in the server and that the result txt is empty so no need to keep checking anymore.
					infiniteLoopFlag = true;
					document.getElementById('exportResult').value = "処理結果を読み込めませんでしたが、エクスポートが完了しました。ダウンロードボタンをクリックしてファイルを保存してください。";
				}
				else
				{
					// this means result txt has not been completely written yet. That is why we need to wait a few seconds and load it again.	
					loopCnt++;			
					clearTimeout(ptimer);
					ptimer = setTimeout('setProgress()', 2000); 
				}			
			}
			else if (res.exPercent != 100) {
				//エクスポートボタン、ダウンロードボタンを無効に
				document.getElementById('doExportLink').disabled = true;
				document.getElementById('doDownloadLink').disabled = true;
				// タイマを設定し再呼び出し
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
				//エクスポート中メッセージを出す
				document.getElementById("exportMsg").style.display = "";
			}		 
			else {
				//エクスポートボタンを有効に
				document.getElementById('doExportLink').disabled = false;
				document.getElementById('doDownloadLink').disabled = false;
				if (res.kokyakuExportExist == true) {
					alert("エクスポートが完了しました。ダウンロードボタンをクリックしてファイルを保存してください。");

					//エクスポート中メッセージを消す
					document.getElementById("exportMsg").style.display = "none";
					//ダウンロードボタンを有効に
					document.getElementById('exportFileName').value = 'expdata.csv';
					document.getElementById('exportDatetime').value = res.exportDatetimeStr;
				}
			}
		}
	}

	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma021_hmma021P0Page_ajaxGetProgressSales);
}

//エクスポート時の確認
function exportConfirm() {
	return window.confirm('会計詳細をエクスポートします。よろしいですか？');
}
