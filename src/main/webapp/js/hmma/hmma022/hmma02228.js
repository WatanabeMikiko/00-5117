
/**
 * 注文内容クリック時ダイアログ表示
 */
var process;
function orderDialog(keraIndex){

	var officeCd = document.getElementById("includeChildBody:hmma02228Form:keraItems:" + keraIndex + ":officeCd").value;
	var termId = document.getElementById("includeChildBody:hmma02228Form:keraItems:" + keraIndex + ":salTermId").value;
	var salesNo = document.getElementById("includeChildBody:hmma02228Form:keraItems:" + keraIndex + ":salesNo").value;

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02907を参照する。
	html = "<a id='close' style='display:none;'>close</a><iframe width='924px' height='595px' src='../hmma029/hmma02907.html?officeCd=" + officeCd + "&salTermId=" + termId + "&salesNo=" + salesNo + "' frameborder='0'/>";
	$("#salesModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#salesModal').lightbox_me({
		centered : true,
		overlaySpeed : 0,
		lightboxSpeed : 0,
		closeSelector : "#close",
		closeClick : false
	});

}
