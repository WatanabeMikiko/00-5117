//ページ遷移
function movePage090( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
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

/**
 * 稼動率入力チェック
 */
function chkOperatingRate(){

	var ret = true;
	$("input[id$='OperatingRate']").each(function(i, elem){
		if (!/^[0-1](\.[0-9])?$/.test($(elem).val())) {
			alert($(elem).attr("title") + "を0.0～1.0の範囲内で設定してください。");
			ret = false;
			return false;
		}
	});

	return ret;
}

/**
 * 稼動率入力チェック
 */
function chkOperatingRateIn(){

	if (!/^[0-1](\.[0-9])?$/.test($("#operatingRateIn").val())) {
		alert($("#operatingRateIn").attr("title") + "を0.0～1.0の範囲内で設定してください。");
		return false;
	}

	return true;
}
