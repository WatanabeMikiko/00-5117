//PDFの表示
window.onload = function() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "goods_list/" + tmpFolder + "/goods_stocktaking_list.pdf?t=" + getStrHHMMSS());
	}

	var element = document.getElementById("authUserId") ;
	if (element == null ) {
		readOnly() ;
	}

	var mySt = new superTable("goodsStockTable", {
	fixedCols : 0,
	headerRows : 1,
	onStart : function () {
		//高さ設定
		var height;
		//画面の高さ取得
		if(window.innerHeight){
			height = window.innerHeight;
		}else if(document.documentElement && document.documentElement.clientHeight){
			height = document.documentElement.clientHeight;
		}else if(document.body && document.body.clientHeight){
			height = document.body.clientHeight;
		}

		//ヘッダーと表以外の高さを引く（表はデフォルトで高さ0となっているためmainContainerの高さを引けばよい）
		height -= (document.getElementById("mainContainer").offsetHeight - document.getElementById("goodsStockContainer").offsetHeight);

		//500ピクセルを下回る場合、500ピクセルか表の高さ+20の小さい方を指定する
		if(height < 650){
			if(document.getElementById("goodsStockTable").offsetHeight < 480){
				height = document.getElementById("goodsStockTable").offsetHeight + 20;
			}else{
				height = 500;
			}
		}

		//containerの高さをピクセル指定で設定する
		document.getElementById("goodsStockContainer").style.height = height + "px";

		//containerの幅をピクセル指定で設定する（mainContainerの幅を設定）
		document.getElementById("goodsStockContainer").style.width = document.getElementById("mainContainer").offsetWidth + "px";
		}
	});
}


function readOnly(){
	for(i=0;i<document.forms.length;i++){
		for(j=0;j<document.forms[i].elements.length;j++){
			if(document.forms[i].elements[j].type=="text" ||
				document.forms[i].elements[j].type=="textarea"){
				document.forms[i].elements[j].readOnly=true;
			}
		}
	}
}

$("#goodsStocktakingDetailsItems").ready(function(){
	$.each($("#goodsStocktakingDetailsItems [id$=goodsStocktakingDetailsRow]"),function(){
		var text = $(this).find("[id$=goodsStockCnt]");
		var calcCnt = $(this).find("[id$=goodsStockCalcCnt]");
		var inputFlg = $(this).find("[id$=goodsStockCntInputFlg]");
		var deltaCnt = $(this).find("[id$=isDeltaGoodsStockCntDisp]");
		var calcMoney = $(this).find("[id$=goodsStockMoneyCalc]");
		var calcCost = $(this).find("[id$=goodsStockCostCalc]");
		var price = $(this).find("[id$=goodsPrice]");
		var cost = $(this).find("[id$=goodsCost]");
		if(inputFlg.val() == "false"){
			text.addClass("noInput");
			calcMoney.text("\\" + (Number(calcCnt.val()) * Number(price.val())).toLocaleString());
			calcCost.text("\\" + (Number(calcCnt.val()) * Number(cost.val())).toLocaleString());
		}else{
			deltaCnt.text(Number(calcCnt.val()) - Number(text.val()));
			calcMoney.text("\\" + (Number(text.val()) * Number(price.val())).toLocaleString());
			calcCost.text("\\" + (Number(text.val()) * Number(cost.val())).toLocaleString());
		}

		text.bind("focus",function(){
			if(inputFlg.val() == "false"){
				$(this).val("");
				$(this).removeClass("noInput");
				inputFlg.val("true");
			}
		});

		text.bind("blur",function(){
			if($(this).val() == ""){
				$(this).val(calcCnt.val());
				$(this).addClass("noInput");
				inputFlg.val("false");
				deltaCnt.text("0");
				calcMoney.text("\\" + (Number(calcCnt.val()) * Number(price.val())).toLocaleString());
				calcCost.text("\\" + (Number(calcCnt.val()) * Number(cost.val())).toLocaleString());
			}else{
				deltaCnt.text(Number(calcCnt.val()) - Number($(this).val()));
				calcMoney.text("\\" + (Number(text.val()) * Number(price.val())).toLocaleString());
				calcCost.text("\\" + (Number(text.val()) * Number(cost.val())).toLocaleString());
			}
		});

		text.bind("keypress",function(e){
			if("0123456789".indexOf(String.fromCharCode(e.which),0) >= 0){
				//数字はOK
				return true;
			}else if(e.which == 0 || e.which == 8){
				//DELやBSもOK
				return true;
			}else{
				return false;
			}
		});

	});
});

function openCompleteDialog(){

	// ダイアログコンテント
	var $dialogContent = $("#completeDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,								// モーダル型(falseでバック入力可)
		title:"棚卸完了 ",							// タイトル
		height:150,
		width:200,
		close: function() {							// 右上に閉じるボタン
			$dialogContent.dialog("destroy");		// ダイアログ壊す(?)
			$dialogContent.hide();					//
		},
		buttons:{
			"はい": function(){						// はいボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
				linkSubmit('doComplete');
			},
			"いいえ": function(){					// いいえボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
			}
		},
		resizable:false
	}).show();

}

function openSuspensionDialog(){

	// ダイアログコンテント
	var $dialogContent = $("#suspensionDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,								// モーダル型(falseでバック入力可)
		title:"棚卸保存 ",							// タイトル
		height:150,
		width:200,
		close: function() {							// 右上に閉じるボタン
			$dialogContent.dialog("destroy");		// ダイアログ壊す(?)
			$dialogContent.hide();					//
		},
		buttons:{
			"はい": function(){						// はいボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
				linkSubmit('doSuspension');
			},
			"いいえ": function(){					// いいえボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
			}
		},
		resizable:false
	}).show();

}

function openCancelDialog(){

	// ダイアログコンテント
	var $dialogContent = $("#cancelDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,								// モーダル型(falseでバック入力可)
		title:"棚卸中止 ",							// タイトル
		height:160,
		width:250,
		close: function() {							// 右上に閉じるボタン
			$dialogContent.dialog("destroy");		// ダイアログ壊す(?)
			$dialogContent.hide();					//
		},
		buttons:{
			"はい": function(){						// はいボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
				linkSubmit('doCancel');
			},
			"いいえ": function(){					// いいえボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
			}
		},
		open: function() {
			$(this).parents('.ui-dialog-buttonpane button:eq(1)').focus();
    	},
		resizable:false
	}).show();

}

/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){

	document.getElementById("selectSalesKbnTab").value = selectTab;

	linkSubmit('doSelectSalesKbnTab');

}

/**
 * 承認依頼ダイアログ起動
 * @param target
 */
function openAuthRequestDialog(invoker){
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="240px" src="../hmma024/hmma02449Dialog01.html?invoker=' + invoker + '" frameborder="0" />';
	$("#authRequestModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#authRequestModal').lightbox_me({
		centered		: true,
		overlaySpeed	: 0,
		lightboxSpeed	: 0,
		closeSelector	: "#close",
		closeClick		: false
	});
}

/**
 * 承認依頼ダイアログcallback関数
 */
function callBackAuthRequestDialog(authUserId) {
	$("#authUserId").val( authUserId );

	linkSubmit( "doAuthRequest" );
}

/**
 * 承認確認ダイアログ起動
 * @param target
 */
function openAuthReplyDialog(){
	// ダイアログコンテント
	var $dialogContent = $("#authDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,								// モーダル型(falseでバック入力可)
		title: "棚卸承認 ",							// タイトル
		height: 150,
		width:  200,
		close: function() {							// 右上に閉じるボタン
			$dialogContent.dialog("destroy");		// ダイアログ壊す(?)
			$dialogContent.hide();					//
		},
		buttons:{
			"はい"  : function(){					// はいボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//

				linkSubmit('doAuthReply');				// 処理実行
			},
			"いいえ": function(){					// いいえボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
			}
		},
		resizable:false
	}).show();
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

/**
 * 印刷形式選択ダイアログcallback関数
 */
function callBackSelectPrintTypeDialog(orderNo, csvListType, pdfListType) {
	if (csvListType) {
		linkSubmit( "doCsvPrint" );
	} else if (pdfListType) {
		linkSubmit( "doPdfPrint" );
	}
}
