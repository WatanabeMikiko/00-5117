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
	function hmma_hmma017_hmma01764Page_ajaxGetProgress(res){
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
			if( res.kokyakuImportStatusName == null ) {
				document.getElementById('importStatusName').value = "";
			} else {
				document.getElementById('importStatusName').value = res.kokyakuImportStatusName;
			}
			//処理結果を設定
			document.getElementById('importResult').value = res.kokyakuImportResult;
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
  Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01764Page_ajaxGetProgress);
}

//インポート時の確認
function importConfirm(){
  return window.confirm('顧客データをインポートします。よろしいですか？');
}






















//var nextSyori = function(){ 
//	window.location.href = document.getElementById('next').href 
//}
//
//
//var setTime =function delay(fn, tm){
//    var slf = this, arg = arguments;  
//   	setTimeout(function (){fn.apply(slf, arg);}, tm);
//}
//
//myTim = 0;
//resTim = 0;
//
//var setTimeStatus = function(){
//	 myTim = setInterval("importStatus()",1000); //1秒周期にimportStatus()を呼ぶ
//}
//
//var importStatus = function(){
//	// Ajaxレスポンス
//	function hmma_hmma017_hmma01764Page_ajaxStatus(res){
//		if( res == null ){
//			document.getElementById("scSyori").innerHTML = '指示無し';
//			document.getElementById("doImportCsv").disabled = false;//インポートボタン選択可
//			document.getElementById("progressDspFlg").value = false; //プログレスバー表示無しに戻す
//			clearInterval(myTim); // setInterval()を解除する
//		}else{
//			if( res == '1' ){
//				document.getElementById("scSyori").innerHTML = '処理待ち';
//				document.getElementById("doImportCsv").disabled = true;//インポートボタン選択不可
//				if( document.hmma01764Form.progressDspFlg.value == 'false' ){
//					document.getElementById("scProgresBar").innerHTML ='<iframe width="300" height="50" src="./hmma01764If.html" frameborder="0" scrolling="no"/>';
//					document.getElementById("progressDspFlg").value = true;
//				}
//			}else{
//				if( res == '2' ){
//					document.getElementById("scSyori").innerHTML = '処理中';
//					document.getElementById("doImportCsv").disabled = true;//インポートボタン選択不可
//					if( document.hmma01764Form.progressDspFlg.value == 'false' ){
//						document.getElementById("scProgresBar").innerHTML ='<iframe width="300" height="50" src="./hmma01764If.html" frameborder="0" scrolling="no"/>';
//						document.getElementById("progressDspFlg").value = true;
//					}
//				}else{
//					if( res == '3' ){
//						document.getElementById("scSyori").innerHTML = '処理完了';
//						document.getElementById("doImportCsv").disabled = false;//インポートボタン選択可
//						clearInterval(myTim); // setInterval()を解除する
//						clearInterval(resTim); // setInterval()を解除する
//						document.getElementById("scFileName").innerHTML ='<iframe width="510" height="50" src="./hmma01764IfFn.html" frameborder="0" scrolling="no"/>';
//					if( document.hmma01764Form.exButFlg.value == 'true' && document.hmma01764Form.progressDspFlg.value == 'false' ){
//							document.getElementById("scProgresBar").innerHTML ='<iframe width="300" height="50" src="./hmma01764If.html" frameborder="0" scrolling="no"/>';
//							setTime( result, 2000  );//処理完了後２秒後に再表示
//						}else{
//							result();//ページ遷移時はすぐ表示
//						}
//						
//						document.getElementById("progressDspFlg").value = false; //プログレスバー表示無しに戻す
//											
//					}else{
//						if( res == '5' ){
//							document.getElementById("scSyori").innerHTML = '処理完了(エラー)';
//							document.getElementById("doImportCsv").disabled = false;//インポートボタン選択可
//							clearInterval(myTim); // setInterval()を解除する
//							clearInterval(resTim); // setInterval()を解除する
//							document.getElementById("scFileName").innerHTML ='';
//							document.getElementById("scResult").innerHTML ='';
//							document.getElementById("scProgresBar").innerHTML ='';
//							document.getElementById("progressDspFlg").value = false; //プログレスバー表示無しに戻す
//						
//						}else{
//							if( res == '6' ){
//									document.getElementById("scSyori").innerHTML = 'キャンセル（データ無し）';
//									document.getElementById("doImportCsv").disabled = false;//インポートボタン選択可
//									clearInterval(myTim); // setInterval()を解除する
//									clearInterval(resTim); // setInterval()を解除する
//									document.getElementById("scFileName").innerHTML ='';
//									document.getElementById("scResult").innerHTML ='';
//									document.getElementById("scProgresBar").innerHTML ='';
//									document.getElementById("progressDspFlg").value = false; //プログレスバー表示無しに戻す
//							}
//						}
//					}
//				}
//			}
//		}
//	}
////ステータス取得ロールバック
//Kumu.Ajax.executeTeedaAjax(hmma_hmma017_hmma01764Page_ajaxStatus);
//	
//}
//
//var result = function(){
//	//処理結果再表示
//	document.getElementById("scResult").innerHTML ='<iframe width="510" height="110" src="./hmma01764IfRe.html" frameborder="0" scrolling="no"/>';
//}
//
