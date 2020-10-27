$(document).ready(function(){
	$("#syohinItems tr").each(function(i){
		if ($("input[id$=':" + i + ":editFlg']").val() == 'true') {
			$("select[id$=':" + i + ":receiptGroupingCd']").css('background', 'yellow');
		}
	});
});

//ページ遷移
function movePage024D1(appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){

	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

function chgReceiptGroupingCd(idx){
	$("select[id$=':" + idx + ":receiptGroupingCd']").css('background', 'yellow');
	$("input[id$=':" + idx + ":editFlg']").val(true);
}
