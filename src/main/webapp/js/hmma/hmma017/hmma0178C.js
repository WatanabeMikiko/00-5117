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
	function hmma_hmma017_hmma0178CPage_ajaxGetSalesInportProgress(res){
		if(null != res){
			//プログレスバー設定
//			myJsProgressBarHandler.setPercentage('importProgressBar',res.imPercent);
			var p = {
				to: res.imPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.imPercent - o.get_val();
				o.incr(inc);
			}
			
			//処理ステータス名称を設定
			if( res.salesImportStatusName == null ) {
				document.getElementById('importStatusName').value = "";
			} else {
				document.getElementById('importStatusName').value = res.salesImportStatusName;
			}
			//処理結果を設定
			document.getElementById('importResult').value = res.salesImportResult;
			if(res.imPercent != 100){
				//インポートボタンを無効に
				//document.getElementById('doImportCsv').disabled = true;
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
				//document.getElementById('doImportCsv').disabled = false;
				//完了ボタンを有効に
				document.getElementById('finishButton').disabled = false;
				//インポート中メッセージを消す
				document.getElementById("inportMsg").style.display = "none";
				
				document.getElementById('importFile').value = res.importFile;
				document.getElementById('importDatetime').value = res.inportDatetimeStr;
				
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma0178CPage_ajaxGetSalesInportProgress);
}

//インポート時の確認
function importConfirm(){
  return window.confirm('顧客データをインポートします。よろしいですか？');
}

