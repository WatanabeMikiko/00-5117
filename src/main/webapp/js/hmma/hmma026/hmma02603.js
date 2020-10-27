
//送信元履歴画面
function openSendHistory()
{
    
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象ページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="700px" height="600px" src="../hmma026/hmma02612.html" frameborder="0"/>';
	$("#newsLetterSenderModal").html( html );

	// モーダル設定
	$('#newsLetterSenderModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}


/**
 * モーダル処理後のcallback関数
 * @param sAddress
 * @param sName
 */
function callBackNewsLetterSenderDialog(sAddress, sName) {
	
	$("#nlFromName").val( sName );

	$("#close").click();

}
