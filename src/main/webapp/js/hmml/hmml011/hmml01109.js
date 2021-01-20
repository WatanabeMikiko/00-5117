// jquery 及び hm.js の後に本スクリプトの読み込みを行うこと

// 公開会員番号自動採番あり時、linkSubmit()の代わりに本関数を呼び出す
function linkSubmitAutoPublicKaiinNo(btnId) {
	var kyaPublicKaiinNo = $("#kyaPublicKaiinNo").val();
	if (!kyaPublicKaiinNo) {
		if (!window.confirm("会員番号が設定されていません。自動で設定しますか？")) {
			alert("入力内容を確認し登録完了をして下さい。");
			return;
		}
	}
	linkSubmit(btnId);
}
