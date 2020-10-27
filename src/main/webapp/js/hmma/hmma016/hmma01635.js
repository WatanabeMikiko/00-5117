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
	//Ajaxレスポンス
	function hmma_hmma016_hmma01635Page_ajaxGetProgress(res){
		if(null != res){
//			myJsProgressBarHandler.setPercentage('exportProgressBar',res.mailTmpExportPercent);	//プログレスバー設定
			var p = {
				to: res.mailTmpExportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.mailTmpExportPercent - o.get_val();
				o.incr(inc);
			}
			
			document.getElementById('exportStatusName').value = res.mailTmpExportStatusName;			//処理ステータス名称を設定
			document.getElementById('exportResult').value = res.mailTmpExportResult;							//処理結果を設定
			if(res.mailTmpExportPercent != 100){
				//エクスポートボタン、ダウンロードボタンを無効に
				document.getElementById('doExport').disabled = true;
				document.getElementById('doDownload').disabled = true;
				// タイマを設定し再呼び出し
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
			}else{
				//エクスポートボタンを有効に
				document.getElementById('doExport').disabled = false;
				if(res.mailTmpExportExist == true){
					//ダウンロードボタンを有効に
					document.getElementById('doDownload').disabled = false;
					document.getElementById('exportFileName').value = 'mailTemplateDataExport.csv';
					document.getElementById('exportDatetime').value = res.mailTmpExportDatetimeStr;
					
				}
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01635Page_ajaxGetProgress);
}

//エクスポート時の確認
function exportConfirm(){
  return window.confirm('メールテンプレートデータをエクスポートします。よろしいですか？');
}
