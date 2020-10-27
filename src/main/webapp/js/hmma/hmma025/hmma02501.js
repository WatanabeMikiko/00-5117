
/**
 * リンククリックでサブミット動作させる
 */
function linkSubmitNewWindow(formId,btnId) {
	// ボタンがなかったら終了。
	if(!document.getElementById(btnId)){
		return;
	}
	
	formTarget = document.getElementById( formId ).target;
	document.getElementById( formId ).target='_blank';
	document.getElementById( btnId ).click();
	document.getElementById( formId ).target = formTarget;
	submitcount = 0;
}

//ページ遷移
function movePage025( appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum ){
	document.getElementById( 'page' + appId ).value = page;
	document.getElementById( 'clkPrevFlg' + appId ).value = clkPrevFlg;
	document.getElementById( 'clkNextFlg' + appId ).value = clkNextFlg;
	document.getElementById( 'clkLastFlg' + appId ).value = clkLastFlg;
	document.getElementById( 'lastPageNum' + appId ).value = lastPageNum;
	
	document.getElementById(btnId).click();
}

