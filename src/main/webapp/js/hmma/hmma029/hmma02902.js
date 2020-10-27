/**
 * 初期化
 */
window.onload=function(){
	goodsMoveKindCheck();

	goodsMoveToShop();
}

/**
 * 商品移動先チェック
 */
var goodsMoveKindCheck = function () {

	if(document.getElementById('moveGoodsSalesFlg').checked) {
		// 商品区分間移動の場合
		$("#moveGoodsCheckTr").removeClass("kamehameha");
		$("#moveGoodsCheckTr").addClass("displayRow");
		$("#useGoodsCheckTr").removeClass("displayRow");
		$("#useGoodsCheckTr").addClass("kamehameha");

		$("#moveGoodsSalesCheckTr").removeClass("kamehameha");
		$("#moveGoodsSalesCheckTr").addClass("displayRow");
		$("#moveGoodsShopCheckTr").removeClass("displayRow");
		$("#moveGoodsShopCheckTr").addClass("kamehameha");

		$("#movePlaceFlg").val("1") ;	// 商品区分間移動
		var moveGoodsKbn	= $("#moveGoodsKbn").val() ;
		$("#moveFromPlace").val(moveGoodsKbn) ;	// 移動元商品区分
		if ("2" == moveGoodsKbn) {
			$("#moveToPlace").val("3") ;	// 移動先商品区分＝業務
		} else if ("3" == moveGoodsKbn) {
			$("#moveToPlace").val("2") ;	// 移動先商品区分＝店販
		} else {

		}
	} else if (document.getElementById('moveGoodsShopFlg').checked) {
		// 店舗間間移動の場合
		$("#moveGoodsCheckTr").removeClass("kamehameha");
		$("#moveGoodsCheckTr").addClass("displayRow");
		$("#useGoodsCheckTr").removeClass("displayRow");
		$("#useGoodsCheckTr").addClass("kamehameha");

		$("#moveGoodsShopCheckTr").removeClass("kamehameha");
		$("#moveGoodsShopCheckTr").addClass("displayRow");
		$("#moveGoodsSalesCheckTr").removeClass("displayRow");
		$("#moveGoodsSalesCheckTr").addClass("kamehameha");

		$("#movePlaceFlg").val("2") ;	// 店舗間移動
		var fromTenpoGroupNo	= $("#selfTenpoGroupNo").val() ;
		$("#moveFromPlace").val(fromTenpoGroupNo) ;

		var toTenpoGroupNo	= $("#outShopListSelected").val() ;
		$("#moveToPlace").val(toTenpoGroupNo) ;
	} else if (document.getElementById('useGoodsWorkFlg').checked) {
		// 業務用商品消費の場合
		$("#useGoodsCheckTr").removeClass("kamehameha");
		$("#useGoodsCheckTr").addClass("displayRow");
		$("#moveGoodsCheckTr").removeClass("displayRow");
		$("#moveGoodsCheckTr").addClass("kamehameha");

		$("#moveGoodsSalesCheckTr").removeClass("displayRow");
		$("#moveGoodsSalesCheckTr").addClass("kamehameha");
		$("#moveGoodsShopCheckTr").removeClass("displayRow");
		$("#moveGoodsShopCheckTr").addClass("kamehameha");

		$("#movePlaceFlg").val("3") ;	// 業務用商品消費
		var fromTenpoGroupNo	= $("#selfTenpoGroupNo").val() ;
		$("#moveFromPlace").val(fromTenpoGroupNo) ;
	}
}

/**
 * モーダルクローズ処理
 */
function closeModal0292(mode) {
	if (true == mode) {
		// 通常クローズの場合
		var movingDirection	= $("#movingDirection").val() ;
		var moveGoodsCode	= $("#moveGoodsCode").val() ;
		var moveGoodsKbn	= $("#moveGoodsKbn").val() ;
		var movePlaceFlg	= $("#movePlaceFlg").val() ;
		var moveFromPlace	= $("#moveFromPlace").val() ;
		var moveToPlace		= $("#moveToPlace").val() ;
		var goodsCnt ;

		if(document.getElementById('moveGoodsSalesFlg').checked) {
			var moveGoodsCnt	= $("#moveGoodsCnt").val() ;
			if (moveGoodsCnt <= 0 || "" == moveGoodsCnt) {
				return ;
			}
			goodsCnt = moveGoodsCnt ;
		} else if (document.getElementById('moveGoodsShopFlg').checked) {
			var moveGoodsCnt	= $("#moveGoodsCnt").val() ;
			if (moveGoodsCnt <=0 | "" == moveGoodsCnt) {
				return ;
			}
			if ("" == moveToPlace) {
				return ;
			}
			goodsCnt = moveGoodsCnt ;
		} else if (document.getElementById('useGoodsWorkFlg').checked) {
			var usedGoodsCnt	= $("#usedGoodsCnt").val() ;
			if (usedGoodsCnt <= 0 || "" == usedGoodsCnt) {
				return ;
			}
			goodsCnt = usedGoodsCnt ;
		}
		//セッションストレージへ移動先店舗保持
		if(('sessionStorage' in window) && (window.sessionStorage !== null)) {
			//使用可能
			window.sessionStorage.setItem('to_place_save', moveToPlace);
		}

		parent.callBackMoveGoodsDialog(movingDirection, moveGoodsCode, moveGoodsKbn, movePlaceFlg, moveFromPlace, moveToPlace, goodsCnt) ;
	}

	if( parent.callBackMoveGoodsDialog != null ) {
		parent.$('#close02902').click();
	} else {
		// parent.callBackTenpoGroupDialog関数が認識できない場合は、従来のIEモーダル処理とみなす。
		parent.close();
	}
}

/**
 * 移動先選択時処理
 */
var changeOutShopList = function(){
	document.getElementById("outShopListSelected").value = document.getElementById("outShopList").value;
	var toTenpoGroupNo	= $("#outShopListSelected").val() ;
	$("#moveToPlace").val(toTenpoGroupNo) ;
}

/**
 * セッション中の前回選択した店舗を移動先に設定
 */
var goodsMoveToShop = function() {
	// ストレージ使用可能かどうか
	if(('sessionStorage' in window) && (window.sessionStorage !== null)) {
		//使用可能
		var toPlaceSave = window.sessionStorage.getItem('to_place_save'); //移動先店舗グループNo(closeModal0292にて保存)
		//移動先店舗が空じゃない、もしくは自店舗でないならtrue
		if(!("" == toPlaceSave || null == toPlaceSave || $("#selfTenpoGroupNo").val() == toPlaceSave)) {
			document.getElementById('outShopList').value = toPlaceSave;
			document.getElementById("outShopListSelected").value = toPlaceSave;
			var toTenpoGroupNo	= $("#outShopListSelected").val() ;
			$("#moveToPlace").val(toTenpoGroupNo) ;
		}
	}
}
