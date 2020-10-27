//PDFの表示
window.onload = function() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "goods_list/" + tmpFolder + "/stock_table.pdf?t=" + getStrHHMMSS());
	}

	var orderIndex_elements = document.getElementsByName('orderIndex') ;
	var length = orderIndex_elements.length ;
	for(var i=0 ; i < length ; i++) {
		check_order(orderIndex_elements[i], false) ;
	}

	var protectGoodsInOut = document.getElementById('protectGoodsInOut').value.toLowerCase() ;
	if ( "true" == protectGoodsInOut ) {
		readOnly() ;
	} else {
		readWrite() ;
	}
}

function readOnly(){
	for(i=0;i<document.forms.length;i++){
		for(j=0;j<document.forms[i].elements.length;j++){
			if(document.forms[i].elements[j].type=="text" ){
				document.forms[i].elements[j].readOnly = true;
			}
		}
	}
	document.getElementById('schGoodsName02440').readOnly	= false ;
	document.getElementById('searchFromDate').readOnly		= false ;
	document.getElementById('searchToDate').readOnly		= false ;
}

function readWrite(){
	for(i=0;i<document.forms.length;i++){
		for(j=0;j<document.forms[i].elements.length;j++){
			if(document.forms[i].elements[j].type=="text" ){
				document.forms[i].elements[j].readOnly = false ;
			}
		}
	}
}

function openTenpoGroupDialog(groupFlg,formName){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&subGroupFlg=0&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
		centered		: true,
		overlaySpeed	: 0,
		lightboxSpeed	: 0,
		closeSelector	: "#close",
		closeClick		: false
	});

}

/**
 * 店舗グループ選択モーダル処理後のcallback関数
 * @param tenpoGroupNo
 * @param tenpoGroupKbn
 * @param tenpoGroupClass
 * @param tenpoGroupName
 */
function callBackTenpoGroupDialog(tenpoGroupNo,tenpoGroupKbn,tenpoGroupClass,tenpoGroupName) {

	$("#schTenpoGroup").val( tenpoGroupNo );

	if( $("#doSelectTenpoGroup").size() > 0 ) {
		$("#doSelectTenpoGroup").click();
	} else {
		$("#close").click();
	}

}


/**
 * 商品移動ダイアログ起動
 * @param target
 */
function openMoveGoodsDialog(idx, move){
	var protectGoodsInOut = $("#protectGoodsInOut").val().toLowerCase() ;
	if ( "true" == protectGoodsInOut ) {
		alert("期間で検索している場合には使用できません。\n期間をクリアして検索してください。");
		return ;
	}

	try{
		var id = "includeChildBody:hmma02440Form:goodsInOutInputTempItems:" + idx + ":" ;
		var goodsId = $("input[id='" + id + "goodsId']").val();			// 商品ID
		var goodsKbn = $("input[id='" + id + "goodsSalesKbn']").val();	// 商品区分
		var goodsStockCnt = $("span[id='" + id + "goodsStockCnt-1']").html();	// 在庫数
		var tenpoGroupNo	= $("#schTenpoGroup").val() ;
	} catch(e) {
	}

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close02902" style="display:none;">close</a><iframe width="428px" height="410px" src="../hmma029/hmma02902.html?move='+move+'&goodsId='+goodsId+'&goodsKbn='+goodsKbn+'&goodsStockCnt='+goodsStockCnt+'&tenpoGroupNo='+tenpoGroupNo+'&newwindow=true" frameborder="0" />';
	$("#moveGoodsModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#moveGoodsModal').lightbox_me({
		centered		: true,
		overlaySpeed	: 0,
		lightboxSpeed	: 0,
		closeSelector	: "#close02902",
		closeClick		: false
	});
}

/**
 * 商品移動出庫ダイアログcallback関数
 * @param movingDirection
 * @param moveGoodsCode
 * @param moveGoodsKbn
 * @param movePlaceFlg
 * @param moveFromPlace
 * @param moveToPlace
 * @param moveGoodsCnt
 */
function callBackMoveGoodsDialog(movingDirection, moveGoodsCode, moveGoodsKbn, movePlaceFlg, moveFromPlace, moveToPlace, moveGoodsCnt) {
	// 移動方向
	$("#movingDirection").val( movingDirection );
	// 商品コード
	$("#moveGoodsCode").val( moveGoodsCode );
	// 商品区分
	$("#moveGoodsKbn").val( moveGoodsKbn );
	// 移動場所種別（商品区分間/店舗間）
	$("#movePlaceFlg").val( movePlaceFlg );
	// 移動元商品識別情報
	$("#moveFromPlace").val( moveFromPlace );
	// 移動元商品識別情報
	$("#moveToPlace").val( moveToPlace );
	// 移動数
	$("#moveGoodsCnt").val( moveGoodsCnt );

	linkSubmit( "doMoveGoods" );
}

function openSaveDialog(){
	// ダイアログコンテント
	var $dialogContent = $("#saveDialog");

	// モーダル型ダイアログ(仮想)
	$dialogContent.dialog({
		modal: false,								// モーダル型(falseでバック入力可)
		title: "在庫保存 ",							// タイトル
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

				linkSubmit('doUpdate');				// 処理実行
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
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){

	document.getElementById("selectSalesKbnTab02440").value = selectTab;

	linkSubmit('doSelectSalesKbnTab');

}

//プラスボタンとマイナスボタンのjQueryプラグイン
(function(jQuery){

	jQuery.fn.incrementDecrementButton = function(options){
		var options = jQuery.extend({
			incrementCount:1,
			decrementCount:1,
			defaultValue:0,
			maxValue:null,
			minValue:null
		},options);

		var textBox = this;
		var incrementCount = parseInt(options.incrementCount);
		var decrementCount = parseInt(options.decrementCount);
		var defaultValue = parseInt(options.defaultValue);

		var incrementButton = jQuery("<a/>").addClass("btnComboPlus");
		incrementButton.bind("click",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			textBox.val(parseInt(textBox.val()) + incrementCount);
			textBox.change();
		});

		var decrementButton = jQuery("<a/>").addClass("btnComboMinus").addClass("pr10").addClass("mr7").addClass("borderRightInCell");
		decrementButton.bind("click",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			textBox.val(parseInt(textBox.val()) - decrementCount);
			textBox.change();
		});

		textBox.closest("div").after(incrementButton);

		incrementButton.after(decrementButton);

		textBox.bind("change",function(){
			if(textBox.val() == null || textBox.val() == "" || isNaN(textBox.val()) ){
				textBox.val(defaultValue);
			}
			var val = parseInt(textBox.val());
			if(options.maxValue != null){
				var maxValue = parseInt(options.maxValue)
				if(maxValue < val){
					textBox.val(maxValue);
				}
			}
			if(options.minValue != null){
				var minValue = parseInt(options.minValue)
				if(minValue > val){
					textBox.val(minValue);
				}
			}
		});

		textBox.bind("keypress",function(e){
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

	}

})(jQuery);

//プラスボタンとマイナスボタンを追加
$("#goodsInOutInputTempItems").ready(function(){
	//入庫
	$.each($("#goodsInOutInputTempItems [id$=nowGoodsInCnt]"),function(){
		$(this).incrementDecrementButton({
			minValue:0,
			maxValue:9999999,
			defaultValue:$(this).nextAll("input[id$=nowGoodsInCntOld]").val()
		});
	});
	//出庫
	$.each($("#goodsInOutInputTempItems [id$=nowGoodsOutCnt]"),function(){
		//var max = $(this).nextAll("input[id$=goodsStockCnt]").val();
		//if(max < 0)max = 0;
		$(this).incrementDecrementButton({
			minValue:0,
			maxValue:999,
			defaultValue:$(this).nextAll("input[id$=nowGoodsOutCntOld]").val()
		});
	});
});

//「注文リストに追加」ボタンのON/OFF制御
function check_order(terget, mode) {
	var doUpdate_element = document.getElementById('doUpdate');
	if (null != doUpdate_element) {
//		var id = terget.nextElementSibling.id ;		// ON/OFF管理領域のID
		var id = $(terget).next().attr("id") ;		// ON/OFF管理領域のID
		var btn = document.getElementById(id) ;	// ON/OFF管理領域

		if (mode) {
			// 現状態より新状態へ変更する
			if ("true" == btn.value) {
				terget.className = "btn_s btn_check_10c_s fleft" ;
				btn.value = "false" ;
			} else if ("false" == btn.value) {
				terget.className = "btn_s btn_checked_10c_s fleft" ;
				btn.value = "true" ;
			} else {
				terget.className = "btn_s btn_checked_10c_s fleft" ;
				btn.value = "true" ;
			}
		} else {
			// 現状態を設定する
			if ("true" == btn.value) {
				terget.className = "btn_s btn_checked_10c_s fleft" ;
				btn.value = "true" ;
			} else if ("false" == btn.value) {
				terget.className = "btn_s btn_check_10c_s fleft" ;
				btn.value = "false" ;
			} else {
				btn.value = "false" ;
			}
		}
	}
}

//「全承認対象選択」ボタンのON/OFF制御
function check_order_all(terget) {
	var doUpdate_element = document.getElementById('doUpdate');
		if (null != doUpdate_element) {
		// 自すべて承認ボタンの状態変更
///		var id		= terget.nextElementSibling.id ;		// ON/OFF管理領域のID
		var id = $(terget).next().attr("id") ;		// ON/OFF管理領域のID
		var all_btn	= document.getElementById(id) ;	// ON/OFF管理領域
		if ("true" == all_btn.value) {
			terget.className	= "btn_s btn_check_13c_s fleft" ;
			all_btn.value		= "false" ;
		} else if ("false" == all_btn.value) {
			terget.className	= "btn_s btn_checked_13c_s fleft" ;
			all_btn.value		= "true" ;
		} else {
		}

		// 各商品承認ボタンの状態変更
		var elements	= document.getElementsByName('orderIndex') ;
		var length		= elements.length ;
		for(var i=0 ; i < length ; i++) {
//			var id		= elements[i].nextElementSibling.id ;		// ON/OFF管理領域のID
			var id		= $(elements[i]).next().attr("id") ;		// ON/OFF管理領域のID
			var each_btn= document.getElementById(id) ;	// ON/OFF管理領域

			if ("true" == all_btn.value) {
				elements[i].className	= "btn_s btn_checked_10c_s fleft" ;
				each_btn.value		= "true" ;
			} else {
				elements[i].className	= "btn_s btn_check_10c_s fleft" ;
				each_btn.value		= "false" ;
			}
		}
	}
}

/**
 * 印刷形式選択ダイアログ起動
 * @param target
 */
function openSelectPrintTypeDialog(target){
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close02905" style="display:none;">close</a><iframe width="400px" height="250px" src="../hmma029/hmma02905.html?invoker=hmma02440" frameborder="0" />';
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
		submitcount = 0;
	} else if (pdfListType) {
		linkSubmit( "doPdfPrint" );
		submitcount = 0;
	}
}

/**
 * 明細出力条件入力ダイアログを開く
 */
function openSetCVSConditionDialog(csvTitle,formName){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close02906" style="display:none;">close</a><iframe width="458px" height="280px" src="../hmma029/hmma02906.html?invoker=hmma02440&newwindow=true" frameborder="0"/>';
	$("#csvConditionModal").html( html );

	// 明細出力条件入力モーダル設定
	$('#csvConditionModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close02906",
        closeClick : false
    });
}

/**
 * 明細出力条件入力モーダル処理後のcallback関数
 * @param targetYMD
 * @param startNo
 */
function callBackSetCVSConditionDialog(targetYMD,startNo) {

	$("#targetYMD").val( targetYMD );
	$("#startNo").val( startNo );
	linkSubmit( "doExport" );
	submitcount=0;
}
function confirmCancelDate(){

	if(window.confirm("取消します。よろしいですか？")){
		linkSubmit('doUpdate');
		return true;
	}

	return false;
}
/**
 * 一括出庫ボタン活性/非活性チェック
 * @returns
 */
function moveGoodsSelectCheck() {
	var moveGoodsFlagList = document.getElementsByClassName("moveGoodsFlag");
	for(var i=0, len=moveGoodsFlagList.length;i<len;i++){
		if(moveGoodsFlagList[i].checked){
			document.getElementById("doMultiMoveGoods").disabled = false;
			disabledLinkButton("doMultiMoveGoodsLink", false);
			return;
		}
	}
	document.getElementById("doMultiMoveGoods").disabled = true;
	disabledLinkButton("doMultiMoveGoodsLink", true);
}

/**
 * リンクボタンの無効、有効
 */
var disabledLinkButton = function(id, flg) {

	//無効
	if (flg) {
		$("#" + id).attr("disabled", "disabled");
		$("#" + id).addClass("disabled");
	} else {
	//有効
		$("#" + id).removeAttr("disabled");
		$("#" + id).removeClass("disabled");
	}
}