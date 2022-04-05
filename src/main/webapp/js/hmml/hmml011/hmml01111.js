// textarea count
$(function() {
	$("textarea").on('keydown keyup keypress change', function() {
		var limit = 50 - $(this).val().length;
		$(this).next('.count').text(limit);
		if (limit < 0) {
			$(this).parent('.textarea').addClass('over');
		} else {
			$(this).parent('.textarea').removeClass('over');
		}
	});
});

//ページ遷移
function movePage011(appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum) {
	document.getElementById('page' + appId).value = page;
	document.getElementById('clkPrevFlg' + appId).value = clkPrevFlg;
	document.getElementById('clkNextFlg' + appId).value = clkNextFlg;
	document.getElementById('clkLastFlg' + appId).value = clkLastFlg;
	document.getElementById('lastPageNum' + appId).value = lastPageNum;
	document.getElementById(btnId).click();
}

//RF値設定画面
function openRfValuesDialogMaster(varTenpoGrpNo){

	// 初期レンダリング時のパフォーマンスを考慮して、モーダルオープンが操作されてからiframeにて対象ページを参照する。
	src = "../hmma090/hmma09050Pf.html?tenpoGroup=" + varTenpoGrpNo;
	html = '<a id="close" style="display:none;">close</a><iframe width="600px" height="480px" src="' + src + '" frameborder="0"/>';
	$("#rfValuesModal").html( html );

	// 店舗グループ選択モーダル設定
	$('#rfValuesModal').lightbox_me({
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
function callBackRfValuesModal() {
	
	$("#doMoveSelfPage").click();
}
