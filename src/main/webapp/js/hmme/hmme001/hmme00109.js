// ROBOTPAYMENT 決済実行
function execPurchase(resultCode, errMsg) {
    if (resultCode != "Success") {
        window.alert(errMsg);
    } else {
	    linkSubmit('doDecision');
    }
}

// ROBOTPAYMENT トークン取得
function doPurchase() {
	CPToken.CardInfo(
        {
            aid: aid.value
        },
        execPurchase
    );
}
