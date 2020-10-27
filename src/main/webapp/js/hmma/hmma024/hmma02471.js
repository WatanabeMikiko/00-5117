/*
 * ウインドウオンロード
 */
window.onload = function() {

	var approachGoodsItemsSize = 0;

	if ($('#approachGoodsItemsSize').val()) {
		approachGoodsItemsSize = Number($('#approachGoodsItemsSize').val());
	}

	//アプローチ商品が無い場合の表示
	for (i = 0; i < approachGoodsItemsSize; i++) {
		noApproachGoodsDsp($('[id=includeChildBody:hmma02471Form:approachGoodsItems:' + i + ':approachGoodsName]'));
	}

}
