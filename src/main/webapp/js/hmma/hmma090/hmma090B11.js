
// jQuery拡張(propメソッドがなかったので、必要な機能を有したpropを追加。)
$.fn.prop = function(name, value) {
	if (value == null) {
		return $(this).attr(name) != null && $(this).attr(name) != "";
	}
	if (value == true) {
		$(this).attr(name, "true");
	}
	else {
		$(this).removeAttr(name);
	}
	return $(this);
}

//日付指定追加画面
$(document).ready(function() {

	//ダイアログ（設定済みの日付が選択されてます）
	openHmma09086WorkDayDialog('hmma090B11');

});

function addClick(){
	if (confirm("追加してよろしいですか？")) {
		$("#doInsert").click();
	}
}

/**
 * 休日追加ダイアログ起動
 * @param target
 */
function openHmma09086WorkDayDialog(invoker){

	if($("#overwriteCheckFlg").val() == "true"){

		html = '<a id="close" style="display:none;">close</a><iframe width="400px" height="220px"' +
			' src="../hmma090/hmma09086Dialog08.html?newwindow=true&invoker=' + invoker + '" frameborder="0" />';

		$("#delModal").html( html );

		// 店舗グループ選択モーダル設定
		$('#delModal').lightbox_me({
			centered		: true,
			overlaySpeed	: 0,
			lightboxSpeed	: 0,
			closeSelector	: "#close",
			closeClick		: false
		});
	}
}

/**
 * 日付追加ダイアログcallback関数
 */
function callBackWorkDayDialog(authUserId) {

	linkSubmit( "doInsert" );
	closeTodoModal();
	parent.$('#close').click();
}

