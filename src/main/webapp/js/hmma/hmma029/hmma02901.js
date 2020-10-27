/**
 * モーダルクローズ処理
 */
function closeTodoModal() {
	if(typeof parent.closeToDoListDialog === "function"){
		parent.closeToDoListDialog();
	}else{
		parent.$('#close').click();
	}
}
