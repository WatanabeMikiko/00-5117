/**
 * 顧客を受取る
 * 顧客名が無いときはメールアドレス
 */
function returnKokyaku(kokyakuCd, kokyakuName, kaiinNo, publicKaiinNo) {

	parent.callBackKokyakuListModal(kokyakuCd, kokyakuName, kaiinNo, publicKaiinNo);

}

/**
 * モーダルクローズ処理
 */
function closeModal() {
	parent.$('#close').click();
}

/**
 * 頭文字ボタンのイベント
 */
function kashiramojiSet(kBtn, str) {

	var kashiraMoji = document.getElementById("schKashira00013").value;

	document.getElementById("kashiraA").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraK").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraS").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraT").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraN").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraH").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraM").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraY").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraR").className = "btn btn_1c fleft mr2";
	document.getElementById("kashiraW").className = "btn btn_1c fleft mr2";

	if (kashiraMoji == str) {
		document.getElementById("schKashira00013").value = "";
		kBtn.className = "btn btn_1c fleft mr2";
	} else {
		document.getElementById("schKashira00013").value = str;
		kBtn.className = "btn btn_1c_down fleft mr2";
	}
}

/**
 * 頭文字ボタンの描画
 */
var initKashiraBtn = function() {

	var kashiraMoji = document.getElementById("schKashira00013").value;
	if (kashiraMoji == '' ) {
		return;
	}

	if (document.getElementById("kashiraA").name == kashiraMoji) {
		document.getElementById("kashiraA").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraK").name == kashiraMoji) {
		document.getElementById("kashiraK").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraS").name == kashiraMoji) {
		document.getElementById("kashiraS").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraT").name == kashiraMoji) {
		document.getElementById("kashiraT").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraN").name == kashiraMoji) {
		document.getElementById("kashiraN").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraH").name == kashiraMoji) {
		document.getElementById("kashiraH").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraM").name == kashiraMoji) {
		document.getElementById("kashiraM").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraY").name == kashiraMoji) {
		document.getElementById("kashiraY").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraR").name == kashiraMoji) {
		document.getElementById("kashiraR").className = "btn btn_1c_down fleft mr2";
	}
	if (document.getElementById("kashiraW").name == kashiraMoji) {
		document.getElementById("kashiraW").className = "btn btn_1c_down fleft mr2";
	}
}

