
/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupSelectDialog(groupFlg){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });

}

/**
 * 店舗グループ選択モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val( tenpoGroupNo );

	var fTenpoName = $("#selectTenpoGroupName").html();
	$("#selectTenpoGroupName").html( tenpoGroupName );

	if(tenpoGroupName != fTenpoName){
		getLastMonth( $("#schTenpoGroup").val());
	}

	$("#close").click();

}

/**
 * ajaxメソッド
 * 選択された店舗の目標最終登録月の取得
 */
function getLastMonth(schTenpoGroup){
	function hmma_hmma027_hmma02700Page_ajaxChangeDate( res ) {
		if(res[0] != null){
			document.getElementById("maxDispTrue").style.display = "";
			document.getElementById("maxDispFalse").style.display = "none";
			document.getElementById("maxMonth").innerHTML = res[0];
			if (res[0] == "") {
				document.getElementById("dispMessageTrue").style.display = "none";
				document.getElementById("dispMessageFalse").style.display = "";
			} else {
				document.getElementById("dispMessageTrue").style.display = "";
				document.getElementById("dispMessageFalse").style.display = "none";
			}
		}else{
			document.getElementById("maxDispTrue").style.display = "none";
			document.getElementById("maxDispFalse").style.display = "";
		}

	}
	// パラメータ設定
	var param = { "tenpoGNo":schTenpoGroup };
  // サーバロジックをコール
  Kumu.Ajax.executeTeedaAjax( hmma_hmma027_hmma02700Page_ajaxChangeDate, param );
}


