/**
 *
 */
 var callConsumerKbn = function(idx, col) {
	var goodsId = document.getElementById('includeChildBody:hmma02203Form:sadGoodsIdItems:' + idx + ':consumerGoodsDtoItems:' + col + ":consumerKbnGoodsId").value;
  document.getElementById('analyzeGoodsIdPara').value = goodsId;
	document.getElementById('doColor').click();
}

/**
 * 客層別詳細リンク
 */
 var linkSubmitHmma02223 = function(customerKbn) {
	document.getElementById('customerKbn').value = customerKbn;
	document.getElementById('doHmma02223').click();
}

/**
 * クーポン作成リンク
 */
 var linkSubmitHmma02614 = function() {
	document.getElementById('doHmma02614').click();
}
