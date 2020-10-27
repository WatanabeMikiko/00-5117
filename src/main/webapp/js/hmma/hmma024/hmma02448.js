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

$(document).ready(function(){

	if($("#printAlertFlag").val() == "true"){
		$("#printAlertFlag").val("false");
		// ダイアログコンテント
		var $dialogContent = $("#dialog");

		$dialogContent.html(
				"注文数を保存しました。<br/>" +
				"注文書を続けて発行・作成する場合は、「注文書発行」ボタンを押しファイル出力を行って下さい。");

		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: false,
			title: "【注文数変更】",
			height: 170,
			width:  350,
			close: function() {
				$dialogContent.dialog("destroy");
				$dialogContent.hide();
			},
			buttons:{
				"注文書発行": function(){
					$dialogContent.dialog("destroy");
					$dialogContent.hide();
					linkSubmit('doPrint');
				},
				"キャンセル"  : function(){
					$dialogContent.dialog("destroy");
					$dialogContent.hide();
				}
			},
			resizable:false
		}).show();
	}

});

/**
 * 承認確認ダイアログ起動
 * @param target
 */
function openAuthReplyDialog(){
	// ダイアログコンテント
	var $dialogContent = $("#authDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,
		title: "【注文の承認】",							// タイトル
		height: 150,
		width:  200,
		close: function() {							// 右上に閉じるボタン
			$dialogContent.dialog("destroy");		// ダイアログ壊す(?)
			$dialogContent.hide();					//
		},
		buttons:{
			"承認する"  : function(){					// はいボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//

				linkSubmit('doAuthReply');				// 処理実行
			},
			"キャンセル": function(){					// いいえボタン
				$dialogContent.dialog("destroy");	// ダイアログ壊す(?)
				$dialogContent.hide();				//
			}
		},
		resizable:false
	}).show();
}

/**
 * 注文数チェックとmovePage024
 */
var movePage024OrderCntCheck = function(
		appId, btnId, page, clkPrevBlockFlg, clkPrevFlg,
		clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum ){
	orderCntCheck(function(){
		movePage024(appId, btnId, page, clkPrevBlockFlg, clkPrevFlg,
				clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum );
	});
};

/**
 * 注文数チェックとlinkSubmit
 */
var linkSubmitOrderCntCheck = function(btnId){
	orderCntCheck(function(){
		linkSubmit(btnId);
	});
};

/**
 * 注文数チェック
 *  変更していたらダイアログで保存しなく良いか確認する。
 */
var orderCntCheck = function(okFunction){

	if(orderCntCheckLogic()){
		okFunction();
	}else{
		// ダイアログコンテント
		var $dialogContent = $("#dialog");

		$dialogContent.html("注文数を変更している場合、保存していない注文数は変更前に戻りますのでご注意ください。");

		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: false,
			title: "【警告】",
			height: 150,
			width:  300,
			close: function() {
				$dialogContent.dialog("destroy");
				$dialogContent.hide();
			},
			buttons:{
				"OK"  : function(){
					$dialogContent.dialog("destroy");
					$dialogContent.hide();

					okFunction();
				},
				"キャンセル": function(){
					$dialogContent.dialog("destroy");
					$dialogContent.hide();
				}
			},
			resizable:false
		}).show();
	}

};

/**
 * 注文数チェックロジック
 */
var orderCntCheckLogic = function(){

	var checkFlag = true;
	if($("#editFlag").val() == "true"){
		var $orderCntTdArray = $("input[type='text'][name$='orderCnt']").closest("td");
		var $orderCnt;
		var $beforeOrderCnt;
		for(var i=0;i<$orderCntTdArray.size();i++){
			$orderCnt = $orderCntTdArray.eq(i).find("input[type='text'][name$='orderCnt']");
			$beforeOrderCnt =$orderCntTdArray.eq(i).find("input[type='hidden'][name$='beforeOrderCnt']");
			if($orderCnt.val() != $beforeOrderCnt.val()){
				checkFlag = false;
				break;
			}
		}
	}

	return checkFlag;

};

/**
 * 注文数の保存ダイアログ
 */
var openUpdateOrderCntDialog = function(){

	// ダイアログコンテント
	var $dialogContent = $("#dialog");

	$dialogContent.html(
			"注文数の入力内容を保存する場合は、「保存する」ボタンを押してください。");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,
		title: "【最終確認】",
		height: 150,
		width:  300,
		close: function() {
			$dialogContent.dialog("destroy");
			$dialogContent.hide();
		},
		buttons:{
			"保存する"  : function(){
				$dialogContent.dialog("destroy");
				$dialogContent.hide();
				linkSubmit('doUpdateOrderCnt');
			},
			"キャンセル": function(){
				$dialogContent.dialog("destroy");
				$dialogContent.hide();
			}
		},
		resizable:false
	}).show();

};

/**
 * 注文書発行ボタンクリック処理
 */
var doPrintClick = function(){
	if(orderCntCheckLogic()){
		linkSubmit('doPrint');
	}else{
		// ダイアログコンテント
		var $dialogContent = $("#dialog");

		$dialogContent.html("注文数を変更後、保存されていません。<br/>変更前の内容で注文書発行を行いますか？");

		// モーダル型ダイアログ(仮想)
		$dialogContent.dialog({
			modal: false,
			title: "【警告】",
			height: 150,
			width:  300,
			close: function() {
				$dialogContent.dialog("destroy");
				$dialogContent.hide();
			},
			buttons:{
				"注文書発行"  : function(){
					$dialogContent.dialog("destroy");
					$dialogContent.hide();

					linkSubmit('doPrint');
				},
				"キャンセル": function(){
					$dialogContent.dialog("destroy");
					$dialogContent.hide();
				}
			},
			resizable:false
		}).show();
	}
}
