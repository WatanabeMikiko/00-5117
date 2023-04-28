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
	function hmma_hmma016_hmma01628Page_ajaxGetProgress(res){
		if(null != res){
//			myJsProgressBarHandler.setPercentage('exportProgressBar',res.mailExportPercent);	//プログレスバー設定
			var p = {
				to: res.mailExportPercent
			};
			if( o == null ) {
				o = new html5jp.progress("progressBar", p);
			}
			if( 0 == first ) {
				o.draw();
				first = 1;
			} else {
				var inc = res.mailExportPercent - o.get_val();
				o.incr(inc);
			}
			document.getElementById('exportStatusName').value = res.mailExportStatusName;			//処理ステータス名称を設定
			document.getElementById('exportResult').value = res.mailExportResult;							//処理結果を設定
			if(res.mailExportPercent == 100 && res.mailExportResult == "" && !infiniteLoopFlag)			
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
			else if(res.mailExportPercent != 100){
				//エクスポートボタン、ダウンロードボタンを無効に
				document.getElementById('doExport').disabled = true;
				document.getElementById('doDownload').disabled = true;
				// タイマを設定し再呼び出し
				clearTimeout(ptimer);
				ptimer = setTimeout('setProgress()', 1000);
			}else{
				//エクスポートボタンを有効に
				document.getElementById('doExport').disabled = false;
				if(res.mailExportExist == true){
					//ダウンロードボタンを有効に
					document.getElementById('doDownload').disabled = false;
					document.getElementById('exportFileName').value = 'mailDataExport.csv';
					document.getElementById('exportDatetime').value = res.mailExportDatetimeStr;
					first = 0;
				}
			}
		}
	}

  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01628Page_ajaxGetProgress);
}

//エクスポート時の確認
function exportConfirm(){
  return window.confirm('メールデータをエクスポートします。よろしいですか？');
}


/**
 *	選択されたアプリに対するフォルダリストの設定
 */
var selRadio;
var createMpfList01628 = function() {
	//Ajaxレスポンス
	function hmma_hmma016_hmma01628Page_ajaxCreateMpfList(res){
    var select = document.getElementById("expMpfNoItems");
    var listcnt = select.length;
    for(var i = listcnt - 1; i >= 0; i--){
    	select.options[i] = null;
    }
    var rescnt = res.length;
    for(var i = 0; i < rescnt; i++){
    	select.options[i] = new Option(res[i].label,res[i].value)
    }
	}
	
	//パラメータ設定
	// 選択されたアプリ番号
	var mpaNoIndex = document.getElementById("expMpaNoItems").selectedIndex;
	var mpaNo = document.getElementById("expMpaNoItems").options[mpaNoIndex].value;
	if( selRadio == null || selRadio == "" ) {
		selRadio = "1"
	}
  var p = {"expMpaNo":mpaNo, "expMailFormat":selRadio };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma016_hmma01628Page_ajaxCreateMpfList, p);

}

var clickRecRadio = function() {
	selRadio = "1";
//	document.getElementById("bccChk").disabled = true;
//	document.getElementById("bccChk").checked = false;
	createMpfList01628();
}

var clickSendRadio = function() {
	selRadio = "2";
//	document.getElementById("bccChk").disabled = false;
//	document.getElementById("bccChk").checked = true;
	createMpfList01628();
}
