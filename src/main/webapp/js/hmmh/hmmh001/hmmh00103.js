/*
 * 商品グループクリック
 */
var goodsGroupClick = function( rowIndex, colIndex ) {
	
	var prefRow = "includeChildBody:hmmh00103Form:goodsGroupRowItems:";
	var prefCol = ":goodsGroupColItems:";
	var targetGoodsGroup = document.getElementById(prefRow + rowIndex + prefCol + colIndex + ":goodsGroup").value;
	var targetGoodsGroupName = document.getElementById(prefRow + rowIndex + prefCol + colIndex + ":goodsGroupName").value;
	
	document.getElementById("targetGoodsGroupName").value = targetGoodsGroupName;
	document.getElementById("targetGoodsGroup").value = targetGoodsGroup;
	
	document.getElementById("doGoodsGroupClick").click();
}

/**
 * 日付クリック時ダイアログ表示
 */
function goodsClick( rowIndex, colIndex ){
	
	var prefRow = "includeChildBody:hmmh00103Form:goodsRowItems:";
	var prefCol = ":goodsColItems:";
	var targetGoodsId = document.getElementById(prefRow + rowIndex + prefCol + colIndex + ":gdsGoodsId").value;
	var targetGoodsName = document.getElementById(prefRow + rowIndex + prefCol + colIndex + ":gdsGoodsName").value;
	document.getElementById("dlgGoodsId").value = targetGoodsId;
	document.getElementById("dlgGoodsName").value = targetGoodsName;
	document.getElementById("dlgGoodsNameDisp").innerHTML = targetGoodsName;
	document.getElementById("dlgAmount").value = getOrderFormStringAmount();
	
	// ダイアログコンテント
	var $dialogContent = j$("#goods_edit");
	// ダイアログセット
	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: true,									// モーダル型(falseでバック入力可)
		title:"数量入力" ,								// タイトル
		position: [80,250],								// 表示位置
		close: function() {								// 右上に閉じるボタン
			$dialogContent.dialog("destroy");			// ダイアログ壊す(?)
			$dialogContent.hide();						// 
		},
		buttons:{
			"キャンセル": function(){						// キャンセルボタン
				$dialogContent.dialog("close");
			},
			"　登　録　":function(){						// 登録ボタン
				$dialogContent.dialog("close");
				setOrderFormStringAmount();
			}
		}
	}).show();
	window.scrollBy(0, -1);
}
