//ページ遷移
function movePage000(
	appId, btnId, page, clkPrevBlockFlg, clkPrevFlg,
	clkNextFlg, clkNextBlockFlg, clkLastFlg, lastPageNum ){

	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevBlockFlg' + appId ).value = clkPrevBlockFlg;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkNextBlockFlg' + appId ).value = clkNextBlockFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	document.getElementById(btnId).click();
}

