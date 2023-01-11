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

// ROBOTPAYMENT 3Dセキュア認証
function execAuth(resultCode, errMsg) {
    if (resultCode != "Success") {
        window.alert(errMsg);
    } else {
        ThreeDSAdapter.authenticate({
            tkn: $("#tkn").val(),
            aid: aid.value,
            am: am.value,
            tx: tx.value,
            sf: sf.value,
        }, execPurchase);
    }
}

// ROBOTPAYMENT 3Dセキュア利用時トークン取得
function doPurchase3ds() {
    CPToken.CardInfo({
        aid: aid.value
    }, execAuth);
}
