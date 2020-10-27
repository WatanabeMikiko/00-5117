/**
 * 売上区分タブ選択時の処理
 */
function selectSalesKbnTabFunction(selectTab){

	document.getElementById("selectSalesKbnTab02113").value = selectTab;

	linkSubmit("doSerchNormal");
//	linkSubmit("changeCondition('hmma02113Form')");


}
