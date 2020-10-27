
//ページ遷移
function movePage004( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

/**
 * ready
 */
$( function() {
	
	if( $("#selectedFlg").val() == "true" ) {
		parent.callBackCourponTemplateModal();
		parent.$('#close').click();
	}

} );

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}