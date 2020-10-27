/**
 * 注文明細クリック
 */
function orderDetailClick( targetGoodsId, targetGoodsName, ofdIndex ){
	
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
		position: [30,250],								// 表示位置
		width:400,										// 幅
		close: function() {								// 右上に閉じるボタン
			$dialogContent.dialog("destroy");			// ダイアログ壊す(?)
			$dialogContent.hide();						// 
		},
		buttons:{
			"キャンセル": function(){						// キャンセルボタン
				$dialogContent.dialog("close");
			},
			"　削　除　":function(){						// 削除ボタン
				$dialogContent.dialog("close");
				delOrderFormString();
				delOrderFormList( targetGoodsId );
			},
			"　変　更　":function(){						// 変更ボタン
				$dialogContent.dialog("close");
				setOrderFormStringAmount();
				setOrderFormListAmount( ofdIndex );
			}
		}
	}).show();
	window.scrollBy(0, -1);
}

/**
 * 注文明細に数量を設定
 */
function setOrderFormListAmount( ofdIndex ){
	var dlgAmount = document.getElementById("dlgAmount").value;	
	var OrderFormDetailsItems = "includeChildBody:hmmh00103Form:orderFormDetailsItems:";
	var amount = ":amount";
	
	document.getElementById(OrderFormDetailsItems + ofdIndex + amount).innerHTML = dlgAmount;	
}

/**
 * 注文明細を削除
 */
function delOrderFormList( goodsId ){
	var orderFormDetailsItems = document.getElementById("orderFormDetailsItems");
	var orderFormDetailsRow = document.getElementsByName("OrderFormDetailsRow_" + goodsId)[0]
	orderFormDetailsItems.removeChild(orderFormDetailsRow);
}
