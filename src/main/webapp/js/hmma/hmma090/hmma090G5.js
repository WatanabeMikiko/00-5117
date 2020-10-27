//PDFの表示
window.onload = function() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var workFolder = document.getElementById('workFolder').value;
		window.open(hmDataUrl + "contract/" + workFolder + "/contract_list.pdf?t=" + getStrHHMMSS());
	}
}

/**
 * 印刷形式選択ダイアログ起動
 * @param target
 */
function openSelectPrintTypeDialog(target){
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close02905" style="display:none;">close</a><iframe width="400px" height="250px" src="../hmma029/hmma02905.html?invoker=hmma02442&newwindow=true" frameborder="0" />';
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

function linktitleTypeDelRow( beautyContractTitleDtoIndex ){
 	var str1 = "includeChildBody:hmma090G5Form:beautyContractTitleDtoItems:";
 	var index=beautyContractTitleDtoIndex;

 	document.getElementById(str1+index+":doDelete").click();
}

