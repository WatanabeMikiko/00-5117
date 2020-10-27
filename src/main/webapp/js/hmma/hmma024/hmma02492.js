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
	function hmma_hmma024_hmma02492Page_ajaxGetProgress(res){
		if(null != res){
			//プログレスバー設定
			var p = {
				to: res.gdtImportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.gdtImportPercent - o.get_val();
				o.incr(inc);
			}
			
			//処理ステータス名称を設定
			if( res.gdtImportStatusName == null ) {
				document.getElementById('importStatusName').value = "";
			} else {
				document.getElementById('importStatusName').value = res.gdtImportStatusName;
			}
			//処理結果を設定
			document.getElementById('importResult').value = res.gdtImportResult;
			if(res.gdtImportPercent != 100){
				//完了ボタンを無効に
				document.getElementById('finishButton').disabled = true;
				// タイマを設定
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
				
				//インポート中メッセージを出す
				document.getElementById("inportMsg").style.display = "";
			}else{
				alert("インポートが完了しました。");
				//インポートボタンを有効に
				//完了ボタンを有効に
				document.getElementById('finishButton').disabled = false;
				//インポート中メッセージを消す
				document.getElementById("inportMsg").style.display = "none";
				
				document.getElementById('importFile').value = res.gdtImportFile;
				
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma024_hmma02492Page_ajaxGetProgress);
}
