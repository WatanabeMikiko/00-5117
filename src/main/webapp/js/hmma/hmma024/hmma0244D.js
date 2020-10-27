window.onload=function(){
	goodsKbnEle = document.getElementById('moveGoodsSalesFlg');
	amongShopEle = document.getElementById('moveGoodsShopFlg');

	if(goodsKbnEle.checked){
		goodsMoveKindCheck(goodsKbnEle);
	}else if(amongShopEle.checked){
		goodsMoveKindCheck(amongShopEle);
	}
}

/**
 * 商品移動先チェック
 */
var goodsMoveKindCheck = function(goodsMoveKindElement){
	var goodsMoveKindVal = goodsMoveKindElement.value;
	switch(goodsMoveKindVal){
		case 'amongShop':
			document.getElementById('amongShop').style.display = 'inline-block';
			document.getElementById('goodsKbn').style.display = 'none';
			$("#movePlaceFlg").val("2") ;	// 店舗間移動
			break;
		case 'goodsKbn':
			document.getElementById('goodsKbn').style.display = 'inline';
			document.getElementById('amongShop').style.display = 'none';
			$("#movePlaceFlg").val("1") ;	// 商品区分間移動
			break;
		default:
			break;
	}
}

/**
 * 移動先店舗選択ダイアログ
 */
var openShopSelectDialog = function(){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="650px" src="../hmma024/hmma0244E.html" frameborder="0"/>';
	$("#shopSelectModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#shopSelectModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * 商品リスト選択ダイアログcallback関数
 */
function callBackOpenShopSelectDialog(selectedShopStr) {
	$("#selectedShopStr").val(selectedShopStr);
	linkSubmit('doMoveSelfPage');

}