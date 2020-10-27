
$(document).ready(function(){

		// 日付時刻の入力オブジェクトの設定
	settingJqueryDatePicker();

	changeMcLimitDate();
	changeMcWariSyu();
	changeMcDiscount();

});

function settingJqueryDatePicker() {

	// 日付入力Datepickerの設定
  $('#mcLimitDate').datepicker({
	  	showOn: 'button',
			buttonImage: '../../../img/jquery/datepicker/calendar.gif',
			buttonImageOnly: true,
			buttonText:"終了日付",
			dateFormat: 'yy/mm/dd',
			showMonthAfterYear: true,
			dayNamesMin : ['日','月','火','水','木','金','土'],
			monthNames:['年1月','年2月','年3月','年4月','年5月','年6月','年7月','年8月','年9月','年10月','年11月','年12月']
	});

}

function changeMcLimitDate(){
	if(document.getElementById("mcLimitFlg1").checked){
		$( "#mcLimitDate" ).datepicker( "enable"  );
	}else{
		$( "#mcLimitDate" ).datepicker( "disable" );
	}
}

function changeMcWariSyu(){
	if(document.getElementById("mcWariSyu1").checked){
		document.getElementById("goodsOpen").style.display = "";
		document.getElementById("goodsOpen2").style.display = "";
		document.getElementById("mcGoodsId").disabled = false;
		document.getElementById("gdsGoodsLink").className = "fleft btn btn_9c";
		document.getElementById("doGoodsSet").disabled = false;
		document.getElementById("goodsDisp").disabled = false;
	}else{

		document.getElementById("mcGoodsId").disabled = true;
		document.getElementById("gdsGoodsLink").className = "fleft btn btn_9c_disabled";
		document.getElementById("doGoodsSet").disabled = true;
		document.getElementById("goodsDisp").disabled = true;
		document.getElementById("goodsOpen").style.display = "none";
		document.getElementById("goodsOpen2").style.display = "none";
	}
}

function changeMcDiscount(){
	if(document.getElementById("mcDiscountKbn1").checked){
		document.getElementById("mcDiscountPrice").disabled = false;
		document.getElementById("mcDiscountPercent").disabled = true;
	}else{
		document.getElementById("mcDiscountPrice").disabled = true;
		document.getElementById("mcDiscountPercent").disabled = false;
	}
}


//商品選択画面
function openGoods(){

	if(document.getElementById("mcGoodsId").disabled) return;
	
	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象のページを参照する。
	html = '<a id="close" style="display:none;">close</a><iframe width="900px" height="600px" src="../hmma026/hmma02615.html" frameborder="0"/>';
	$("#goodsListModal").html( html );

	// 送信先履歴一覧モーダル設定
	$('#goodsListModal').lightbox_me({
        centered : true,
        overlaySpeed : 0,
        lightboxSpeed : 0,
        closeSelector : "#close",
        closeClick : false
    });
}

/**
 * モーダル処理後のcallback関数
 */
function callBackGoodsListModal(gdsGoodsId) {

	$("#mcGoodsId").val(gdsGoodsId);
	$('#doGoodsSet').click()
}

/**
 * 商品金額一覧ウインドウの呼び出し
 */
var callHmma02616 = function(goodsId, tenpoGroup) {

	var w		=900;
	var h		=480;
	var winName = '';
	var Width   = 'width='   + w;
	var Height  = ',height=' + h;
	var Left    = ',left='   + ((screen.width - w) / 2);
	var Top     = ',top='    + ((screen.height- h) / 2);
	var Option = 'status=0,scrollbars=1,resizable=1,toolbar=0,menubar=0,location=0,';
	var features = Option + Width + Height + Left + Top;
	winName =
		window.open('../hmma026/hmma02616.html' +
			'?newwindow=true' +
			'&goodsId=' + goodsId +
			'&schTenpoGroup=' + tenpoGroup,
			winName,features);
	if (window.focus) {
		winName.focus();
	}

}

