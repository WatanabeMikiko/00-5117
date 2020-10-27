//メルマガ送信者参照画面
function openMailAddressHistoryRef()
{
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="500px" src="../hmma013/hmma01340.html" frameborder="0"/>';
	$("#mailSenderModal").html( html );

	// 送信元履歴一覧モーダル設定
	$('#mailSenderModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 送信元履歴一覧モーダル処理後のcallback関数
 */
function callBackMailSenderModal(sAddress,sName) {

	$("#senqFromName").val(sName);
	$('#close').click()
}