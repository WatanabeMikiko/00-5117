 //選択したテンプレートの詳細画面へ
function gotoHmma02249( afmtNo ) {

	$("#afmtNoTemp").val(afmtNo);
	linkSubmit("doHmma02249");
}

//選択したテンプレートを反映
function gotoHmma02236( afmtNo ) {

	$("#afmtNo").val(afmtNo);
	linkSubmit("doHmma02236");
}
