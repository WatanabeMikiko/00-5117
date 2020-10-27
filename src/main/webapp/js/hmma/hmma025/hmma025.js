
//RF値設定画面
function openRfValuesDialog(){
	
	// 他のモーダルの内容を破棄する。
	$("#tenpoGroupModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象ページを参照する。
	src = "hmma02502Pf.html?schTenpoGroup=" + $("#schTenpoGroup").val()  + "&rfvFDays=" + $("#rfvFDays").val() + "&newwindow=true";
	html = '<a id="close" style="display:none;">close</a><iframe width="600px" height="480px" src="' + src + '" frameborder="0"/>';
	$("#rfValuesModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#rfValuesModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackRfValuesModal(rfvFDays) {
	
	$("#rfvFDays").val(rfvFDays);
	if($("#doSerch").size() > 0){
		linkSubmit("doSerch");
	}
	
	$("#close").click();
}

/**
 * 店舗グループ選択ウィンドウを開く
 */
function openTenpoGroupDialog(groupFlg){
	
	// 他のモーダルの内容を破棄する。
	$("#rfValuesModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象ページを参照する。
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
 * モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val( tenpoGroupNo );

	if( $("#doSerch").size() > 0 ) {
		$("#doSerch").click();
	} else {
		$("#close").click();
	}

}