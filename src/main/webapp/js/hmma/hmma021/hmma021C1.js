//チケット売上
function openSellTicketListModal(){


	// 他のモーダルの内容を破棄する。
	$("#tenpoGroupModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="700px" src="../hmma021/hmma02188.html?newwindow=true&schTenpoGroup2188=' + $('#schTenpoGroup').val() + '&startTs2188=' + $('#kijyunDate').val() + '&endTs2188=' + $('#kijyunDate').val() + '&consumptionTaxRate2188=' + $('#consumptionTaxRate-30').val()  + '&totalSales2188=' + $('#salesReportDataTotalSales-30').val() + '" frameborder="0"/>';
	$("#ticketListModal").html( html );

	// モーダル設定
	$('#ticketListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });

}


//チケット利用
function openUsedTicketListModal(){

	// 他のモーダルの内容を破棄する。
	$("#tenpoGroupModal").html("");

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="700px" src="../hmma021/hmma02189.html?newwindow=true&schTenpoGroup2189=' + $('#schTenpoGroup').val() + '&startTs2189=' + $('#kijyunDate').val() + '&endTs2189=' + $('#kijyunDate').val() + '" frameborder="0"/>';
	$("#ticketListModal").html( html );

	// モーダル設定
	$('#ticketListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}