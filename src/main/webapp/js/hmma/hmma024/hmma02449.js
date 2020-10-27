$(function(){
	$('a.disable').click(function(){
		return false;
	})
});

//PDFの表示
window.onload = function() {
	var pdfPrintFlg = document.getElementById('pdfPrintFlg').value;
	if (pdfPrintFlg == "true") {
		document.getElementById('pdfPrintFlg').value = false;
		var hmDataUrl = document.getElementById('hmDataUrl').value;
		var tmpFolder = document.getElementById('tmpFolder').value;
		window.open(hmDataUrl + "goods_list/" + tmpFolder + "/stock_table.pdf?t=" + getStrHHMMSS());
	}

	var authIndex_elements = document.getElementsByName('authIndex') ;
	var authIndex_length = authIndex_elements.length ;
	for(var i=0 ; i < authIndex_length ; i++) {
		check_auth(authIndex_elements[i], false) ;
	}

	var authUserId_element = document.getElementById("authUserId") ;
	if (authUserId_element == null ) {
		readOnly() ;
	}

	var goodsInBackorderCnt_elements = document.getElementsByName('goodsInBackorderCnt') ;
	var goodsInBackorderCnt_length = goodsInBackorderCnt_elements.length
	for(var i=0 ; i < goodsInBackorderCnt_length ; i++) {
		var cnt = goodsInBackorderCnt_elements[i].value ;
	}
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

function openTenpoGroupDialog(groupFlg,formName){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにてhmma02900を参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="944px" height="660px" src="../hmma029/hmma02900.html?groupFlg=' + groupFlg + '&newwindow=true" frameborder="0"/>';
	$("#tenpoGroupModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#tenpoGroupModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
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
	if ( "" != authUserId ) {
		$("#authUserId").val( authUserId );

		linkSubmit( "doAuthRequest" );
	} else {
		$("#close").click();
	}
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
		title: "入庫承認 ",							// タイトル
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
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){

	document.getElementById("selectSalesKbnTab02449").value = selectTab;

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

//「承認対象選択」ボタンのON/OFF制御
function check_auth(terget, mode) {
	var doAuthReply_element = document.getElementById("doAuthReply") ;

	if ( null == doAuthReply_element || mode == false ) {
//		var id = terget.nextElementSibling.id ;		// ON/OFF管理領域のID
		var id = $(terget).next().attr("id") ;		// ON/OFF管理領域のID
		var element = document.getElementById(id) ;	// ON/OFF管理領域

		// ボタン状態の設定
		if (mode) {
			// 現状態より新状態へ変更する
			if ("true" == element.value) {
				terget.className = "btn_s btn_check_3c_s fleft" ;
				element.value = "false" ;
			} else if ("false" == element.value) {
				terget.className = "btn_s btn_checked_3c_s fleft" ;
				element.value = "true" ;
			} else {
			}
		} else {
			// 現状態を設定する
			if ("true" == element.value) {
				terget.className = "btn_s btn_checked_3c_s fleft" ;
			} else if ("false" == element.value) {
				terget.className = "btn_s btn_check_3c_s fleft" ;
			} else {
			}
		}
	}

	// 承認モード時のボタン無効化
	if (false == mode) {
//		id = terget.nextElementSibling.nextElementSibling.id ;		// ボタン無効化管理領域のID
		var id = $(terget).next().next().attr("id") ;		// ON/OFF管理領域のID
		element = document.getElementById(id) ;	// ボタン無効化管理領域
		if ("true" == element.value) {
			terget.className += " disable" ;
		}
	}
}

//「全承認対象選択」ボタンのON/OFF制御
function check_auth_all(terget) {
	// 自すべて承認ボタンの状態変更
//	var id		= terget.nextElementSibling.id ;		// ON/OFF管理領域のID
	var id = $(terget).next().attr("id") ;		// ON/OFF管理領域のID
	var all_btn	= document.getElementById(id) ;	// ON/OFF管理領域
	if ("true" == all_btn.value) {
		terget.className	= "btn_s btn_check_7c_s fleft" ;
		all_btn.value		= "false" ;
	} else if ("false" == all_btn.value) {
		terget.className	= "btn_s btn_checked_7c_s fleft" ;
		all_btn.value		= "true" ;
	} else {
	}

	// 各商品承認ボタンの状態変更
	var elements	= document.getElementsByName('authIndex') ;
	var length		= elements.length ;
	for(var i=0 ; i < length ; i++) {
//		var id		= elements[i].nextElementSibling.id ;		// ON/OFF管理領域のID
		var id		= $(elements[i]).next().attr("id") ;		// ON/OFF管理領域のID
		var each_btn= document.getElementById(id) ;	// ON/OFF管理領域

		if ("true" == all_btn.value) {
			elements[i].className	= "btn_s btn_checked_3c_s fleft" ;
			each_btn.value		= "true" ;
		} else {
			elements[i].className	= "btn_s btn_check_3c_s fleft" ;
			each_btn.value		= "false" ;
		}
	}
}
