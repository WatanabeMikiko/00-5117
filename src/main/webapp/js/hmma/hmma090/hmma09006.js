$(document).ready(function(){

	//編集権限無し
	if ($("#lMServiceFuncEdit").val() != "true") {

		$(".delete_func").css('display', 'none');
		$("textarea").attr("disabled", "true" );

		$("#upload_img").css('display', 'none');
		$("#delete_img").css('display', 'none');
	}

	//商品グループのスクロール位置を復元する
	$("#goodsGroupScrollDiv").scrollTop($("#goodsGroupScroll").val());

	//商品のスクロール位置を復元する
	$("#goodsScrollDiv").scrollTop($("#goodsScroll").val());

	//選択済み商品を追加した場合
	if($("#selectedGoodsAddFlg").val() == "true"){
		//最下部へスクロールする
		$("#selectedGoodsScrollDiv").scrollTop($("#selectedGoodsScrollDiv")[0].scrollHeight);
		//再度動作しないようにフラグをfalseにする
		$("#selectedGoodsAddFlg").val("false");
		//選択済み商品のスクロール位置を記録する
		$("#selectedGoodsScroll").val($("#selectedGoodsScrollDiv").scrollTop());
	}else{
		//選択済み商品のスクロール位置を復元する
		$("#selectedGoodsScrollDiv").scrollTop($("#selectedGoodsScroll").val());
	}

	//商品グループのスクロール位置を記録する
	$("#goodsGroupScrollDiv").scroll(function(){
		$("#goodsGroupScroll").val($("#goodsGroupScrollDiv").scrollTop());
	});

	//商品のスクロール位置を記録する
	$("#goodsScrollDiv").scroll(function(){
		$("#goodsScroll").val($("#goodsScrollDiv").scrollTop());
	});

	//選択済み商品のスクロール位置を記録する
	$("#selectedGoodsScrollDiv").scroll(function(){
		$("#selectedGoodsScroll").val($("#selectedGoodsScrollDiv").scrollTop());
	});

});
