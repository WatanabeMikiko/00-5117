/**
 * スクロールバーを一番下にセット
 */
function setScrollPostion() {
	document.getElementById("resGrid").scrollTop = document.getElementById("resGrid").scrollHeight;
}

//管理画面終了確認ダイアログ
function fncDeleteConfirm(){
  return window.confirm('掲示板を削除すると削除した掲示板の投稿も削除されます。\n削除してもよろしいですか？');
}