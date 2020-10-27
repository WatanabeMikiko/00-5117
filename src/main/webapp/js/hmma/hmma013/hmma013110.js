
/*
 *
 */
function initTableRow(pageNo)
{
	//配信リストのクリア
	clearTable(pageNo);

	//Ajaレスポンス
	function hmma_hmma013_hmma013110Page_ajaxInitSelectedList(res){
		initTable(res);
	}

  var p = {"tmpNowPageNum":currentPageNo};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma013_hmma013110Page_ajaxInitSelectedList, p);

}

/**
 * 個別指定リストへ追加
 */
function addTableRow(companyCd, kokyakuCd)
{

	//Ajaxレスポンス
	function hmma_hmma013_hmma013110Page_ajaxAddSelectedList(res){
		addTable(res);
	}

	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma013_hmma013110Page_ajaxAddSelectedList, p);

	//追加ボタンを使用不可にする
	disableAddButton(companyCd, kokyakuCd);

}

/**
 * 個別指定リストから削除
 */
function delTableRow(companyCd, kokyakuCd) {

	//Ajaxレスポンス
	function hmma_hmma013_hmma013110Page_ajaxDelSelectedList(res){
		//配信リストの再作成
		replaceTable(res);
	}
	//パラメータ設定
  var p = {"companyCd":companyCd, "kokyakuCd":kokyakuCd};
  //サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax(hmma_hmma013_hmma013110Page_ajaxDelSelectedList, p);

	//追加ボタンを使用可能にする
	ableAddButton(companyCd, kokyakuCd);
}
