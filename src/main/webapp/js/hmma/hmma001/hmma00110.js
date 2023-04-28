//エクスポート状況取得用のタイマ変数
var exptimer;
var infiniteLoopFlag = false;
var loopCnt = 0;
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
	function hmma_hmma001_hmma00110Page_ajaxGetProgress(res){
		if(null != res){
//			myJsProgressBarHandler.setPercentage('exportProgressBar',res.haExportPercent);	//プログレスバー設定
			var p = {
				to: res.haExportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.haExportPercent - o.get_val();
				o.incr(inc);
			}
			
			document.getElementById('exportStatusName').value = res.haExportStatusName;			//処理ステータス名称を設定
			document.getElementById('exportResult').value = res.haExportResult;							//処理結果を設定
			if(res.haExportPercent == 100 && res.haExportResult == "" && !infiniteLoopFlag)			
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
					clearTimeout(exptimer);
					exptimer = setTimeout('setProgress()', 2000); 
				}			
			}
			else if(res.haExportPercent != 100){
				//エクスポートボタン、ダウンロードボタンを無効に
				document.getElementById('doExportLink').disabled = true;
				document.getElementById('doDownloadLink').disabled = true;
				// タイマを設定し再呼び出し
				clearTimeout(exptimer);
				exptimer = setTimeout('setProgress()', 1000);
				
				//エクスポート中メッセージを出す
				document.getElementById("exportMsg").style.display = "";
				document.getElementById("initMsg").style.display = "none";
			}else{
				//エクスポートボタンを有効に
				document.getElementById('doExportLink').disabled = false;
					document.getElementById('doDownloadLink').disabled = false;
				if(res.haExportExist == true){
					alert("エクスポートが完了しました。ダウンロードボタンをクリックしてファイルを保存してください。");
					
    			//エクスポート中メッセージを消す
    			document.getElementById("exportMsg").style.display = "none";
					document.getElementById("initMsg").style.display = "";
    			
					//ダウンロードボタンを有効に
					document.getElementById('exportFileName').value = 'haUserExport.csv';
					document.getElementById('exportDatetime').value = res.haExportDatetimeStr;
				}
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma001_hmma00110Page_ajaxGetProgress);
}

//エクスポート時の確認
function exportConfirm(){
  return window.confirm('ユーザ情報をエクスポートします。よろしいですか？');
}
