//エクスポート状況取得用のタイマ変数
var ptimer;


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
	
	window.location.hash = "expResult";
	//Ajaxレスポンス
	function hmma_hmma017_hmma01763Page_ajaxGetProgress(res){
		if(null != res){
//			myJsProgressBarHandler.setPercentage('exportProgressBar',res.exPercent);	//プログレスバー設定
			var p = {
				to: res.exPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.exPercent - o.get_val();
				o.incr(inc);
			}
			
			document.getElementById('exportStatusName').value = res.kokyakuExportStatusName;			//処理ステータス名称を設定
			document.getElementById('exportResult').value = res.kokyakuExportResult;							//処理結果を設定

			if(res.exPercent != 100){
				//エクスポートボタン、ダウンロードボタンを無効に
				document.getElementById('doExportLink').disabled = true;
				document.getElementById('doDownloadLink').disabled = true;
				// タイマを設定し再呼び出し
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
				
				//エクスポート中メッセージを出す
				document.getElementById("exportMsg").style.display = "";
				document.getElementById("initMsg").style.display = "none";
			}else{
				//エクスポートボタンを有効に
				document.getElementById('doExportLink').disabled = false;
				document.getElementById('doDownloadLink').disabled = false;
				if(res.kokyakuExportExist == true){
					alert("エクスポートが完了しました。ダウンロードボタンをクリックしてファイルを保存してください。");
					
    			//エクスポート中メッセージを消す
    			document.getElementById("exportMsg").style.display = "none";
					document.getElementById("initMsg").style.display = "";
    			
					//ダウンロードボタンを有効に
					document.getElementById('exportFileName').value = 'expdata.csv';
					document.getElementById('exportDatetime').value = res.exportDatetimeStr;
					//document.getElementById('exportFileName').value = 'expdata.csv';
				}
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01763Page_ajaxGetProgress);
}

//エクスポート時の確認
function exportConfirm(){
  return window.confirm('顧客データをエクスポートします。よろしいですか？');
}
