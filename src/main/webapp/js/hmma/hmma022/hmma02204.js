/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog02204(groupFlg){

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
	$("#selectTenpoGroupKbn").val( tenpoGroupKbn );
	$("#tenpoGroupIcon").removeClass();
	$("#tenpoGroupIcon").addClass( tenpoGroupClass );
	$("#selectTenpoGroupName").html( tenpoGroupName );

	//パラメータ設定
	var p = {"changeTenpoGroupNo":$("#schTenpoGroup").val()};
	//サーバロジックをコール
	Kumu.Ajax.executeTeedaAjax(hmma_hmma022_hmma02204Page_ajaxChangeTenpoGroup, p);

	//Ajaxレスポンス
	function hmma_hmma022_hmma02204Page_ajaxChangeTenpoGroup(res){

		$('#schGoodsGroup-1').empty();
		$('select').append($('<option>').html("選択してください").val(""));
		for(var i = 0; i < res.length; i++) {
			$('select').append($('<option>').html( res[i].label ).val( res[i].value ));
		}

		$("#close").click();

	}

}
