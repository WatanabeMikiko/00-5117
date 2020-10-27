/**
 *	サービスに対する初期表示画面リストの作成
 */
var createPageList00300 = function() {
	//Ajaxレスポンス
	function hmma_hmma003_hmma00300Page_ajaxCreatePageList(res){
    var select = document.getElementById("initPartIdItems");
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
	
	var serviceCdIndex = document.getElementById("initServiceCdItems").selectedIndex;
	var initServiceCd = document.getElementById("initServiceCdItems").options[serviceCdIndex].value;
  var p = {"initServiceCd":initServiceCd };
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma003_hmma00300Page_ajaxCreatePageList, p);
	  
}

/**
 * リンククリックでサブミット動作させる
 */
function linkSubmit( btnId ) {
	document.getElementById( btnId ).click();
}
