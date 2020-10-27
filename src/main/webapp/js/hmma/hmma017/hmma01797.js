//メモ確認・編集画面
function openMemoDialog(company_cd, office_cd, term_id, sales_no){


	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて該当のページを参照する。
	src = "../hmma017/hmma017A3.html?pageId=hmma017A4&companyCd=" +
		company_cd + "&officeCd=" + office_cd + "&termId=" + term_id + "&salesNo=" + sales_no +
		"&kokyakuCd=" + $('#kokyakuCd').val();
	html = '<a id="close" style="display:none;">close</a><iframe width="820px" height="590px" src="' + src + '" frameborder="0"/>';
	$("#kokyakuDetailModal").html( html );

	// モーダル設定
	$('#kokyakuDetailModal').lightbox_me({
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
function callBackSalesHistoryDialog() {
	linkSubmit("doMoveSelfPage");
}