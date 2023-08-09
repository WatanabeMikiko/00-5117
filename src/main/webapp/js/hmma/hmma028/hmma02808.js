//ページ遷移
function movePage02808(appId, btnId, page, clkPrevFlg, clkNextFlg, clkLastFlg, lastPageNum) {
	document.getElementById('page' + appId).value = page;
	document.getElementById('clkPrevFlg' + appId).value = clkPrevFlg;
	document.getElementById('clkNextFlg' + appId).value = clkNextFlg;
	document.getElementById('clkLastFlg' + appId).value = clkLastFlg;
	document.getElementById('lastPageNum' + appId).value = lastPageNum;
	document.getElementById(btnId).click();
}




$(document).ready(function() {
	function dspErrorDeleteButtonCol() {

		if (document.getElementById("setErrorDeleteFlg").checked) {
			$('.delete-error-col').hide();
		} else {
			$('.delete-error-col').show();
		}
	}

	dspErrorDeleteButtonCol();
});

