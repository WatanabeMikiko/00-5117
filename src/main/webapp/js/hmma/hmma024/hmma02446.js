//PDFの表示
window.onload = function() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "goods_list/" + tmpFolder + "/order_list.pdf?t=" + getStrHHMMSS());
	}
}

/**
 * 印刷形式選択ダイアログ起動
 * @param target
 */
function openSelectPrintTypeDialog(idx){
//	var selectTd		= target.parentNode ;
//	var selectTr		= selectTd.parentNode ;
//	var orderNo			= selectTr.firstElementChild.nextElementSibling.nextElementSibling.firstElementChild.innerHTML ;
	var id = "includeChildBody:hmma02446Form:orderListItems:" + idx + ":orderListNo";
	var orderNo			= $("input[id='" + id + "']").val();

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close02905" style="display:none;">close</a><iframe width="400px" height="250px" src="../hmma029/hmma02905.html?invoker=hmma02446&orderNo='+orderNo+'" frameborder="0" />';
	$("#selectPrintTypeModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#selectPrintTypeModal').lightbox_me({
		centered		: true,
		overlaySpeed	: 0,
		lightboxSpeed	: 0,
		closeSelector	: "#close02905",
		closeClick		: false
	});
}

/**
 * 印刷形式選択ダイアログcallback関数
 */
function callBackSelectPrintTypeDialog(orderNo, csvListType, pdfListType) {
	$("#selectOrderNo").val(orderNo) ;
	var printType = "" ;
	if (csvListType) printType = "csvList" ;
	if (pdfListType) printType = "pdfList" ;
	$("#selectPrintType").val(printType) ;

	linkSubmit( "doPrint" );
}
