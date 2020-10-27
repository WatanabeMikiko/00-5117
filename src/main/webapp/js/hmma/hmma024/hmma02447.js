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

$("#orderListInputTempItems").ready(function(){
	$.each($("#orderListInputTempItems [id$=orderCntTd]"),function(){
		var text = $(this).find("[id$=orderCnt]");
		var shortCnt = $(this).find("[id$=goodsStockShortCnt]");
		var inputFlg = $(this).find("[id$=orderCntInputFlg]");

		if(shortCnt.val() == ""){
			shortCnt.val(0);
		}

		if(inputFlg.val() == "false"){
			text.addClass("noInput");
			text.val(shortCnt.val());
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
				$(this).val(shortCnt.val());
				$(this).addClass("noInput");
				inputFlg.val("false");
			}
		});

		text.bind("keypress",function(e){
			if("0123456789".indexOf(String.fromCharCode(e.which),0) >= 0){
				//数字はOK
				return true;
			}else if(e.which == 0 || e.which == 8){
				//DELやBSもOK
				return true;
			}else {
				return false;
			}
		});

	});
});


$("#orderListInputTempItems").ready(function(){
	$.each($("#orderListInputTempItems [id$=orderGoodsCostTd]"),function(){
		var cost = $(this).find("[id$=orderGoodsCost]");
		var costNum = new Number(cost.val());
		//少数2桁まで、以下切り捨て
		cost.bind("blur",function(){
			if(cost.val() !== "" && cost.val().indexOf(".") >= 0){
				var number = cost.val().split('.');
				if(number[1].length > 2 && !isNaN(number[1])){
					cost.val((Math.floor(cost.val() * 100) / 100));
				}
			}
			if(isNaN(cost.val())){
				cost.val("");
			}
		});
		//注文商品原価入力制限
		cost.bind("keypress",function(e){
			if("0123456789".indexOf(String.fromCharCode(e.which),0) >= 0){
		        return true;
			}else if(e.which == 0 || e.which == 8){
				return true;
			}else if(e.which == 46  && cost.val().indexOf(".") == -1){
				return true;
			}else {
				return false;
			}
		});
		//桁数によって指数表示になってしまうため数値表示
		if(!isNaN(cost.val())){
			cost.val(costNum.toFixed(2));
		}
	});

});

//仕入先ダイアログ
function supplierDialog(orderListInputTempIndex){

	//仕入先名
	document.getElementById("dialogSupplierName").innerHTML = document.getElementById("includeChildBody:hmma02447Form:orderListInputTempItems:" + orderListInputTempIndex + ":supplierName").value;
	//仕入先名フリガナ
	document.getElementById("dialogSupplierNameKana").innerHTML = document.getElementById("includeChildBody:hmma02447Form:orderListInputTempItems:" + orderListInputTempIndex + ":supplierNameKana").value;
	//電話番号
	document.getElementById("dialogSupplierTel").innerHTML = document.getElementById("includeChildBody:hmma02447Form:orderListInputTempItems:" + orderListInputTempIndex + ":supplierTel").value;
	//FAX番号
	document.getElementById("dialogSupplierFax").innerHTML = document.getElementById("includeChildBody:hmma02447Form:orderListInputTempItems:" + orderListInputTempIndex + ":supplierFax").value;
	//メールアドレス
	document.getElementById("dialogSupplierMailAddress").innerHTML = document.getElementById("includeChildBody:hmma02447Form:orderListInputTempItems:" + orderListInputTempIndex + ":supplierMailAddress").value;
	//住所
	document.getElementById("dialogSupplierAddress").innerHTML = document.getElementById("includeChildBody:hmma02447Form:orderListInputTempItems:" + orderListInputTempIndex + ":supplierAddress").value;

	// ダイアログコンテント
	var $dialogContent = $("#supplierDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,												// モーダル型(falseでバック入力可)
		title:"仕入先詳細 ",		// タイトル
		height:300,
		width:400,
		close: function() {								// 右上に閉じるボタン
			$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
		  $dialogContent.hide();						//
		},
		buttons:{
			"閉じる": function(){				// 閉じるボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();						//
			}
		}
	}).show();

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
	linkSubmit( "doAuthReply" );
}
